@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.jet

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(229)

const val JET_VERSION: UInt = 0x500u

const val JET_wszConfigStoreReadControl: String = "CsReadControl"

const val JET_bitConfigStoreReadControlInhibitRead: UInt = 0x1u

const val JET_bitConfigStoreReadControlDisableAll: UInt = 0x2u

const val JET_bitConfigStoreReadControlDefault: UInt = 0x0u

const val JET_wszConfigStoreRelPathSysParamDefault: String = "SysParamDefault"

const val JET_wszConfigStoreRelPathSysParamOverride: String = "SysParamOverride"

const val JET_efvUseEngineDefault: UInt = 0x40000001u

const val JET_efvUsePersistedFormat: UInt = 0x40000002u

const val JET_efvAllowHigherPersistedFormat: UInt = 0x41000000u

const val JET_efvWindows19H1Rtm: UInt = 0x22d8u

const val JET_efvWindows10v2004: UInt = 0x23dcu

const val JET_efvWindowsServer2022: UInt = 0x2490u

const val JET_efvWindows11v21H2: UInt = 0x24b8u

const val JET_efvWindows11v22H2: UInt = 0x2508u

const val JET_efvWindowsServer2025: UInt = 0x2594u

const val JET_bitDefragmentBatchStart: UInt = 0x1u

const val JET_bitDefragmentBatchStop: UInt = 0x2u

const val JET_bitDefragmentAvailSpaceTreesOnly: UInt = 0x40u

const val JET_bitDefragmentNoPartialMerges: UInt = 0x80u

const val JET_bitDefragmentBTree: UInt = 0x100u

const val JET_cbtypNull: UInt = 0x0u

const val JET_cbtypFinalize: UInt = 0x1u

const val JET_cbtypBeforeInsert: UInt = 0x2u

const val JET_cbtypAfterInsert: UInt = 0x4u

const val JET_cbtypBeforeReplace: UInt = 0x8u

const val JET_cbtypAfterReplace: UInt = 0x10u

const val JET_cbtypBeforeDelete: UInt = 0x20u

const val JET_cbtypAfterDelete: UInt = 0x40u

const val JET_cbtypUserDefinedDefaultValue: UInt = 0x80u

const val JET_cbtypOnlineDefragCompleted: UInt = 0x100u

const val JET_cbtypFreeCursorLS: UInt = 0x200u

const val JET_cbtypFreeTableLS: UInt = 0x400u

const val JET_bitTableInfoUpdatable: UInt = 0x1u

const val JET_bitTableInfoBookmark: UInt = 0x2u

const val JET_bitTableInfoRollback: UInt = 0x4u

const val JET_bitObjectSystem: UInt = 0x80000000u

const val JET_bitObjectTableFixedDDL: UInt = 0x40000000u

const val JET_bitObjectTableTemplate: UInt = 0x20000000u

const val JET_bitObjectTableDerived: UInt = 0x10000000u

const val JET_bitObjectTableNoFixedVarColumnsInDerivedTables: UInt = 0x4000000u

const val cObjectInfoCols: UInt = 0x9u

const val cColumnInfoCols: UInt = 0xeu

const val cIndexInfoCols: UInt = 0xfu

const val JET_MAX_COMPUTERNAME_LENGTH: UInt = 0xfu

const val JET_bitDurableCommitCallbackLogUnavailable: UInt = 0x1u

const val JET_cbBookmarkMost: UInt = 0x100u

const val JET_cbNameMost: UInt = 0x40u

const val JET_cbFullNameMost: UInt = 0xffu

const val JET_cbColumnLVPageOverhead: UInt = 0x52u

const val JET_cbLVDefaultValueMost: UInt = 0xffu

const val JET_cbColumnMost: UInt = 0xffu

const val JET_cbLVColumnMost: UInt = 0x7fffffffu

const val JET_cbKeyMost8KBytePage: UInt = 0x7d0u

const val JET_cbKeyMost4KBytePage: UInt = 0x3e8u

const val JET_cbKeyMost2KBytePage: UInt = 0x1f4u

const val JET_cbKeyMostMin: UInt = 0xffu

const val JET_cbKeyMost: UInt = 0xffu

const val JET_cbLimitKeyMost: UInt = 0x100u

const val JET_cbPrimaryKeyMost: UInt = 0xffu

const val JET_cbSecondaryKeyMost: UInt = 0xffu

const val JET_ccolKeyMost: UInt = 0x10u

const val JET_ccolMost: UInt = 0xfee0u

const val JET_ccolFixedMost: UInt = 0x7fu

const val JET_ccolVarMost: UInt = 0x80u

const val JET_ccolTaggedMost: UInt = 0xfde1u

const val JET_EventLoggingDisable: UInt = 0x0u

const val JET_EventLoggingLevelMin: UInt = 0x1u

const val JET_EventLoggingLevelLow: UInt = 0x19u

const val JET_EventLoggingLevelMedium: UInt = 0x32u

const val JET_EventLoggingLevelHigh: UInt = 0x4bu

const val JET_EventLoggingLevelMax: UInt = 0x64u

const val JET_IOPriorityNormal: UInt = 0x0u

const val JET_IOPriorityLow: UInt = 0x1u

const val JET_configDefault: UInt = 0x1u

const val JET_configRemoveQuotas: UInt = 0x2u

const val JET_configLowDiskFootprint: UInt = 0x4u

const val JET_configMediumDiskFootprint: UInt = 0x8u

const val JET_configLowMemory: UInt = 0x10u

const val JET_configDynamicMediumMemory: UInt = 0x20u

const val JET_configLowPower: UInt = 0x40u

const val JET_configSSDProfileIO: UInt = 0x80u

const val JET_configRunSilent: UInt = 0x100u

const val JET_configUnthrottledMemory: UInt = 0x200u

const val JET_configHighConcurrencyScaling: UInt = 0x400u

const val JET_paramSystemPath: UInt = 0x0u

const val JET_paramTempPath: UInt = 0x1u

const val JET_paramLogFilePath: UInt = 0x2u

const val JET_paramBaseName: UInt = 0x3u

const val JET_paramEventSource: UInt = 0x4u

const val JET_paramMaxSessions: UInt = 0x5u

const val JET_paramMaxOpenTables: UInt = 0x6u

const val JET_paramPreferredMaxOpenTables: UInt = 0x7u

const val JET_paramCachedClosedTables: UInt = 0x7du

const val JET_paramMaxCursors: UInt = 0x8u

const val JET_paramMaxVerPages: UInt = 0x9u

const val JET_paramPreferredVerPages: UInt = 0x3fu

const val JET_paramGlobalMinVerPages: UInt = 0x51u

const val JET_paramVersionStoreTaskQueueMax: UInt = 0x69u

const val JET_paramMaxTemporaryTables: UInt = 0xau

const val JET_paramLogFileSize: UInt = 0xbu

const val JET_paramLogBuffers: UInt = 0xcu

const val JET_paramWaitLogFlush: UInt = 0xdu

const val JET_paramLogCheckpointPeriod: UInt = 0xeu

const val JET_paramLogWaitingUserMax: UInt = 0xfu

const val JET_paramCommitDefault: UInt = 0x10u

const val JET_paramCircularLog: UInt = 0x11u

const val JET_paramDbExtensionSize: UInt = 0x12u

const val JET_paramPageTempDBMin: UInt = 0x13u

const val JET_paramPageFragment: UInt = 0x14u

const val JET_paramEnableFileCache: UInt = 0x7eu

const val JET_paramVerPageSize: UInt = 0x80u

const val JET_paramConfiguration: UInt = 0x81u

const val JET_paramEnableAdvanced: UInt = 0x82u

const val JET_paramMaxColtyp: UInt = 0x83u

const val JET_paramBatchIOBufferMax: UInt = 0x16u

const val JET_paramCacheSize: UInt = 0x29u

const val JET_paramCacheSizeMin: UInt = 0x3cu

const val JET_paramCacheSizeMax: UInt = 0x17u

const val JET_paramCheckpointDepthMax: UInt = 0x18u

const val JET_paramLRUKCorrInterval: UInt = 0x19u

const val JET_paramLRUKHistoryMax: UInt = 0x1au

const val JET_paramLRUKPolicy: UInt = 0x1bu

const val JET_paramLRUKTimeout: UInt = 0x1cu

const val JET_paramLRUKTrxCorrInterval: UInt = 0x1du

const val JET_paramOutstandingIOMax: UInt = 0x1eu

const val JET_paramStartFlushThreshold: UInt = 0x1fu

const val JET_paramStopFlushThreshold: UInt = 0x20u

const val JET_paramEnableViewCache: UInt = 0x7fu

const val JET_paramCheckpointIOMax: UInt = 0x87u

const val JET_paramTableClass1Name: UInt = 0x89u

const val JET_paramTableClass2Name: UInt = 0x8au

const val JET_paramTableClass3Name: UInt = 0x8bu

const val JET_paramTableClass4Name: UInt = 0x8cu

const val JET_paramTableClass5Name: UInt = 0x8du

const val JET_paramTableClass6Name: UInt = 0x8eu

const val JET_paramTableClass7Name: UInt = 0x8fu

const val JET_paramTableClass8Name: UInt = 0x90u

const val JET_paramTableClass9Name: UInt = 0x91u

const val JET_paramTableClass10Name: UInt = 0x92u

const val JET_paramTableClass11Name: UInt = 0x93u

const val JET_paramTableClass12Name: UInt = 0x94u

const val JET_paramTableClass13Name: UInt = 0x95u

const val JET_paramTableClass14Name: UInt = 0x96u

const val JET_paramTableClass15Name: UInt = 0x97u

const val JET_paramIOPriority: UInt = 0x98u

const val JET_paramRecovery: UInt = 0x22u

const val JET_paramEnableOnlineDefrag: UInt = 0x23u

const val JET_paramCheckFormatWhenOpenFail: UInt = 0x2cu

const val JET_paramEnableTempTableVersioning: UInt = 0x2eu

const val JET_paramIgnoreLogVersion: UInt = 0x2fu

const val JET_paramDeleteOldLogs: UInt = 0x30u

const val JET_paramEventSourceKey: UInt = 0x31u

const val JET_paramNoInformationEvent: UInt = 0x32u

const val JET_paramEventLoggingLevel: UInt = 0x33u

const val JET_paramDeleteOutOfRangeLogs: UInt = 0x34u

const val JET_paramAccessDeniedRetryPeriod: UInt = 0x35u

const val JET_paramEnableIndexChecking: UInt = 0x2du

const val JET_paramEnableIndexCleanup: UInt = 0x36u

const val JET_paramDatabasePageSize: UInt = 0x40u

const val JET_paramDisableCallbacks: UInt = 0x41u

const val JET_paramLogFileCreateAsynch: UInt = 0x45u

const val JET_paramErrorToString: UInt = 0x46u

const val JET_paramZeroDatabaseDuringBackup: UInt = 0x47u

const val JET_paramUnicodeIndexDefault: UInt = 0x48u

const val JET_paramRuntimeCallback: UInt = 0x49u

const val JET_paramCleanupMismatchedLogFiles: UInt = 0x4du

const val JET_paramRecordUpgradeDirtyLevel: UInt = 0x4eu

const val JET_paramOSSnapshotTimeout: UInt = 0x52u

const val JET_paramExceptionAction: UInt = 0x62u

const val JET_paramEventLogCache: UInt = 0x63u

const val JET_paramCreatePathIfNotExist: UInt = 0x64u

const val JET_paramPageHintCacheSize: UInt = 0x65u

const val JET_paramOneDatabasePerSession: UInt = 0x66u

const val JET_paramMaxInstances: UInt = 0x68u

const val JET_paramDisablePerfmon: UInt = 0x6bu

const val JET_paramIndexTuplesLengthMin: UInt = 0x6eu

const val JET_paramIndexTuplesLengthMax: UInt = 0x6fu

const val JET_paramIndexTuplesToIndexMax: UInt = 0x70u

const val JET_paramAlternateDatabaseRecoveryPath: UInt = 0x71u

const val JET_paramIndexTupleIncrement: UInt = 0x84u

const val JET_paramIndexTupleStart: UInt = 0x85u

const val JET_paramKeyMost: UInt = 0x86u

const val JET_paramLegacyFileNames: UInt = 0x88u

const val JET_paramEnablePersistedCallbacks: UInt = 0x9cu

const val JET_paramWaypointLatency: UInt = 0x99u

const val JET_paramDefragmentSequentialBTrees: UInt = 0xa0u

const val JET_paramDefragmentSequentialBTreesDensityCheckFrequency: UInt = 0xa1u

const val JET_paramIOThrottlingTimeQuanta: UInt = 0xa2u

const val JET_paramLVChunkSizeMost: UInt = 0xa3u

const val JET_paramMaxCoalesceReadSize: UInt = 0xa4u

const val JET_paramMaxCoalesceWriteSize: UInt = 0xa5u

const val JET_paramMaxCoalesceReadGapSize: UInt = 0xa6u

const val JET_paramMaxCoalesceWriteGapSize: UInt = 0xa7u

const val JET_paramEnableDBScanInRecovery: UInt = 0xa9u

const val JET_paramDbScanThrottle: UInt = 0xaau

const val JET_paramDbScanIntervalMinSec: UInt = 0xabu

const val JET_paramDbScanIntervalMaxSec: UInt = 0xacu

const val JET_paramCachePriority: UInt = 0xb1u

const val JET_paramMaxTransactionSize: UInt = 0xb2u

const val JET_paramPrereadIOMax: UInt = 0xb3u

const val JET_paramEnableDBScanSerialization: UInt = 0xb4u

const val JET_paramHungIOThreshold: UInt = 0xb5u

const val JET_paramHungIOActions: UInt = 0xb6u

const val JET_paramMinDataForXpress: UInt = 0xb7u

const val JET_paramEnableShrinkDatabase: UInt = 0xb8u

const val JET_paramProcessFriendlyName: UInt = 0xbau

const val JET_paramDurableCommitCallback: UInt = 0xbbu

const val JET_paramEnableSqm: UInt = 0xbcu

const val JET_paramConfigStoreSpec: UInt = 0xbdu

const val JET_paramEngineFormatVersion: UInt = 0xc2u

const val JET_paramUseFlushForWriteDurability: UInt = 0xd6u

const val JET_paramEnableRBS: UInt = 0xd7u

const val JET_paramRBSFilePath: UInt = 0xd8u

const val JET_paramPerfmonRefreshInterval: UInt = 0xd9u

const val JET_paramEnableBlockCache: UInt = 0xdau

const val JET_paramTraceFlags: UInt = 0xdfu

const val JET_paramMaxValueInvalid: UInt = 0xf9u

const val JET_sesparamCommitDefault: UInt = 0x1001u

const val JET_sesparamTransactionLevel: UInt = 0x1003u

const val JET_sesparamOperationContext: UInt = 0x1004u

const val JET_sesparamCorrelationID: UInt = 0x1005u

const val JET_sesparamMaxValueInvalid: UInt = 0x100fu

const val JET_bitESE98FileNames: UInt = 0x1u

const val JET_bitEightDotThreeSoftCompat: UInt = 0x2u

const val JET_bitHungIOEvent: UInt = 0x1u

const val JET_bitShrinkDatabaseOff: UInt = 0x0u

const val JET_bitShrinkDatabaseOn: UInt = 0x1u

const val JET_bitShrinkDatabaseRealtime: UInt = 0x2u

const val JET_bitShrinkDatabaseTrim: UInt = 0x1u

const val JET_bitReplayIgnoreMissingDB: UInt = 0x4u

const val JET_bitRecoveryWithoutUndo: UInt = 0x8u

const val JET_bitTruncateLogsAfterRecovery: UInt = 0x10u

const val JET_bitReplayMissingMapEntryDB: UInt = 0x20u

const val JET_bitLogStreamMustExist: UInt = 0x40u

const val JET_bitReplayIgnoreLostLogs: UInt = 0x80u

const val JET_bitKeepDbAttachedAtEndOfRecovery: UInt = 0x1000u

const val JET_bitTermComplete: UInt = 0x1u

const val JET_bitTermAbrupt: UInt = 0x2u

const val JET_bitTermStopBackup: UInt = 0x4u

const val JET_bitTermDirty: UInt = 0x8u

const val JET_bitIdleFlushBuffers: UInt = 0x1u

const val JET_bitIdleCompact: UInt = 0x2u

const val JET_bitIdleStatus: UInt = 0x4u

const val JET_bitDbReadOnly: UInt = 0x1u

const val JET_bitDbExclusive: UInt = 0x2u

const val JET_bitDbDeleteCorruptIndexes: UInt = 0x10u

const val JET_bitDbDeleteUnicodeIndexes: UInt = 0x400u

const val JET_bitDbUpgrade: UInt = 0x200u

const val JET_bitDbEnableBackgroundMaintenance: UInt = 0x800u

const val JET_bitDbPurgeCacheOnAttach: UInt = 0x1000u

const val JET_bitForceDetach: UInt = 0x1u

const val JET_bitDbRecoveryOff: UInt = 0x8u

const val JET_bitDbShadowingOff: UInt = 0x80u

const val JET_bitDbOverwriteExisting: UInt = 0x200u

const val JET_bitBackupIncremental: UInt = 0x1u

const val JET_bitBackupAtomic: UInt = 0x4u

const val JET_bitBackupSnapshot: UInt = 0x10u

const val JET_bitBackupEndNormal: UInt = 0x1u

const val JET_bitBackupEndAbort: UInt = 0x2u

const val JET_bitBackupTruncateDone: UInt = 0x100u

const val JET_bitTableCreateFixedDDL: UInt = 0x1u

const val JET_bitTableCreateTemplateTable: UInt = 0x2u

const val JET_bitTableCreateNoFixedVarColumnsInDerivedTables: UInt = 0x4u

const val JET_bitTableCreateImmutableStructure: UInt = 0x8u

const val JET_bitColumnFixed: UInt = 0x1u

const val JET_bitColumnTagged: UInt = 0x2u

const val JET_bitColumnNotNULL: UInt = 0x4u

const val JET_bitColumnVersion: UInt = 0x8u

const val JET_bitColumnAutoincrement: UInt = 0x10u

const val JET_bitColumnUpdatable: UInt = 0x20u

const val JET_bitColumnTTKey: UInt = 0x40u

const val JET_bitColumnTTDescending: UInt = 0x80u

const val JET_bitColumnMultiValued: UInt = 0x400u

const val JET_bitColumnEscrowUpdate: UInt = 0x800u

const val JET_bitColumnUnversioned: UInt = 0x1000u

const val JET_bitColumnMaybeNull: UInt = 0x2000u

const val JET_bitColumnFinalize: UInt = 0x4000u

const val JET_bitColumnUserDefinedDefault: UInt = 0x8000u

const val JET_bitColumnDeleteOnZero: UInt = 0x20000u

const val JET_bitColumnCompressed: UInt = 0x80000u

const val JET_bitDeleteColumnIgnoreTemplateColumns: UInt = 0x1u

const val JET_bitMoveFirst: UInt = 0x0u

const val JET_bitNoMove: UInt = 0x2u

const val JET_bitNewKey: UInt = 0x1u

const val JET_bitStrLimit: UInt = 0x2u

const val JET_bitSubStrLimit: UInt = 0x4u

const val JET_bitNormalizedKey: UInt = 0x8u

const val JET_bitKeyDataZeroLength: UInt = 0x10u

const val JET_bitFullColumnStartLimit: UInt = 0x100u

const val JET_bitFullColumnEndLimit: UInt = 0x200u

const val JET_bitPartialColumnStartLimit: UInt = 0x400u

const val JET_bitPartialColumnEndLimit: UInt = 0x800u

const val JET_bitRangeInclusive: UInt = 0x1u

const val JET_bitRangeUpperLimit: UInt = 0x2u

const val JET_bitRangeInstantDuration: UInt = 0x4u

const val JET_bitRangeRemove: UInt = 0x8u

const val JET_bitReadLock: UInt = 0x1u

const val JET_bitWriteLock: UInt = 0x2u

const val JET_MoveFirst: UInt = 0x80000000u

const val JET_MovePrevious: Int = -1

const val JET_MoveLast: UInt = 0x7fffffffu

const val JET_bitMoveKeyNE: UInt = 0x1u

const val JET_bitSeekEQ: UInt = 0x1u

const val JET_bitSeekLT: UInt = 0x2u

const val JET_bitSeekLE: UInt = 0x4u

const val JET_bitSeekGE: UInt = 0x8u

const val JET_bitSeekGT: UInt = 0x10u

const val JET_bitSetIndexRange: UInt = 0x20u

const val JET_bitCheckUniqueness: UInt = 0x40u

const val JET_bitBookmarkPermitVirtualCurrency: UInt = 0x1u

const val JET_bitIndexColumnMustBeNull: UInt = 0x1u

const val JET_bitIndexColumnMustBeNonNull: UInt = 0x2u

const val JET_bitRecordInIndex: UInt = 0x1u

const val JET_bitRecordNotInIndex: UInt = 0x2u

const val JET_bitIndexUnique: UInt = 0x1u

const val JET_bitIndexPrimary: UInt = 0x2u

const val JET_bitIndexDisallowNull: UInt = 0x4u

const val JET_bitIndexIgnoreNull: UInt = 0x8u

const val JET_bitIndexIgnoreAnyNull: UInt = 0x20u

const val JET_bitIndexIgnoreFirstNull: UInt = 0x40u

const val JET_bitIndexLazyFlush: UInt = 0x80u

const val JET_bitIndexEmpty: UInt = 0x100u

const val JET_bitIndexUnversioned: UInt = 0x200u

const val JET_bitIndexSortNullsHigh: UInt = 0x400u

const val JET_bitIndexUnicode: UInt = 0x800u

const val JET_bitIndexTuples: UInt = 0x1000u

const val JET_bitIndexTupleLimits: UInt = 0x2000u

const val JET_bitIndexCrossProduct: UInt = 0x4000u

const val JET_bitIndexKeyMost: UInt = 0x8000u

const val JET_bitIndexDisallowTruncation: UInt = 0x10000u

const val JET_bitIndexNestedTable: UInt = 0x20000u

const val JET_bitIndexDotNetGuid: UInt = 0x40000u

const val JET_bitIndexImmutableStructure: UInt = 0x80000u

const val JET_bitKeyAscending: UInt = 0x0u

const val JET_bitKeyDescending: UInt = 0x1u

const val JET_bitTableDenyWrite: UInt = 0x1u

const val JET_bitTableDenyRead: UInt = 0x2u

const val JET_bitTableReadOnly: UInt = 0x4u

const val JET_bitTableUpdatable: UInt = 0x8u

const val JET_bitTablePermitDDL: UInt = 0x10u

const val JET_bitTableNoCache: UInt = 0x20u

const val JET_bitTablePreread: UInt = 0x40u

const val JET_bitTableOpportuneRead: UInt = 0x80u

const val JET_bitTableSequential: UInt = 0x8000u

const val JET_bitTableClassMask: UInt = 0x1f0000u

const val JET_bitTableClassNone: UInt = 0x0u

const val JET_bitTableClass1: UInt = 0x10000u

const val JET_bitTableClass2: UInt = 0x20000u

const val JET_bitTableClass3: UInt = 0x30000u

const val JET_bitTableClass4: UInt = 0x40000u

const val JET_bitTableClass5: UInt = 0x50000u

const val JET_bitTableClass6: UInt = 0x60000u

const val JET_bitTableClass7: UInt = 0x70000u

const val JET_bitTableClass8: UInt = 0x80000u

const val JET_bitTableClass9: UInt = 0x90000u

const val JET_bitTableClass10: UInt = 0xa0000u

const val JET_bitTableClass11: UInt = 0xb0000u

const val JET_bitTableClass12: UInt = 0xc0000u

const val JET_bitTableClass13: UInt = 0xd0000u

const val JET_bitTableClass14: UInt = 0xe0000u

const val JET_bitTableClass15: UInt = 0xf0000u

const val JET_bitLSReset: UInt = 0x1u

const val JET_bitLSCursor: UInt = 0x2u

const val JET_bitLSTable: UInt = 0x4u

const val JET_bitPrereadForward: UInt = 0x1u

const val JET_bitPrereadBackward: UInt = 0x2u

const val JET_bitPrereadFirstPage: UInt = 0x4u

const val JET_bitPrereadNormalizedKey: UInt = 0x8u

const val JET_bitTTIndexed: UInt = 0x1u

const val JET_bitTTUnique: UInt = 0x2u

const val JET_bitTTUpdatable: UInt = 0x4u

const val JET_bitTTScrollable: UInt = 0x8u

const val JET_bitTTSortNullsHigh: UInt = 0x10u

const val JET_bitTTForceMaterialization: UInt = 0x20u

const val JET_bitTTErrorOnDuplicateInsertion: UInt = 0x20u

const val JET_bitTTForwardOnly: UInt = 0x40u

const val JET_bitTTIntrinsicLVsOnly: UInt = 0x80u

const val JET_bitTTDotNetGuid: UInt = 0x100u

const val JET_bitTTMaterializeBBT: UInt = 0x200u

const val JET_bitSetAppendLV: UInt = 0x1u

const val JET_bitSetOverwriteLV: UInt = 0x4u

const val JET_bitSetSizeLV: UInt = 0x8u

const val JET_bitSetZeroLength: UInt = 0x20u

const val JET_bitSetSeparateLV: UInt = 0x40u

const val JET_bitSetUniqueMultiValues: UInt = 0x80u

const val JET_bitSetUniqueNormalizedMultiValues: UInt = 0x100u

const val JET_bitSetRevertToDefaultValue: UInt = 0x200u

const val JET_bitSetIntrinsicLV: UInt = 0x400u

const val JET_bitSetUncompressed: UInt = 0x10000u

const val JET_bitSetCompressed: UInt = 0x20000u

const val JET_bitSetContiguousLV: UInt = 0x40000u

const val JET_bitSpaceHintsUtilizeParentSpace: UInt = 0x1u

const val JET_bitCreateHintAppendSequential: UInt = 0x2u

const val JET_bitCreateHintHotpointSequential: UInt = 0x4u

const val JET_bitRetrieveHintReserve1: UInt = 0x8u

const val JET_bitRetrieveHintTableScanForward: UInt = 0x10u

const val JET_bitRetrieveHintTableScanBackward: UInt = 0x20u

const val JET_bitRetrieveHintReserve2: UInt = 0x40u

const val JET_bitRetrieveHintReserve3: UInt = 0x80u

const val JET_bitDeleteHintTableSequential: UInt = 0x100u

const val JET_prepInsert: UInt = 0x0u

const val JET_prepReplace: UInt = 0x2u

const val JET_prepCancel: UInt = 0x3u

const val JET_prepReplaceNoLock: UInt = 0x4u

const val JET_prepInsertCopy: UInt = 0x5u

const val JET_prepInsertCopyDeleteOriginal: UInt = 0x7u

const val JET_prepInsertCopyReplaceOriginal: UInt = 0x9u

const val JET_sqmDisable: UInt = 0x0u

const val JET_sqmEnable: UInt = 0x1u

const val JET_sqmFromCEIP: UInt = 0x2u

const val JET_bitUpdateCheckESE97Compatibility: UInt = 0x1u

const val JET_bitEscrowNoRollback: UInt = 0x1u

const val JET_bitRetrieveCopy: UInt = 0x1u

const val JET_bitRetrieveFromIndex: UInt = 0x2u

const val JET_bitRetrieveFromPrimaryBookmark: UInt = 0x4u

const val JET_bitRetrieveTag: UInt = 0x8u

const val JET_bitRetrieveNull: UInt = 0x10u

const val JET_bitRetrieveIgnoreDefault: UInt = 0x20u

const val JET_bitRetrieveTuple: UInt = 0x800u

const val JET_bitZeroLength: UInt = 0x1u

const val JET_bitEnumerateCopy: UInt = 0x1u

const val JET_bitEnumerateIgnoreDefault: UInt = 0x20u

const val JET_bitEnumeratePresenceOnly: UInt = 0x20000u

const val JET_bitEnumerateTaggedOnly: UInt = 0x40000u

const val JET_bitEnumerateCompressOutput: UInt = 0x80000u

const val JET_bitEnumerateIgnoreUserDefinedDefault: UInt = 0x100000u

const val JET_bitEnumerateInRecordOnly: UInt = 0x200000u

const val JET_bitRecordSizeInCopyBuffer: UInt = 0x1u

const val JET_bitRecordSizeRunningTotal: UInt = 0x2u

const val JET_bitRecordSizeLocal: UInt = 0x4u

const val JET_bitTransactionReadOnly: UInt = 0x1u

const val JET_bitCommitLazyFlush: UInt = 0x1u

const val JET_bitWaitLastLevel0Commit: UInt = 0x2u

const val JET_bitWaitAllLevel0Commit: UInt = 0x8u

const val JET_bitForceNewLog: UInt = 0x10u

const val JET_bitRollbackAll: UInt = 0x1u

const val JET_bitIncrementalSnapshot: UInt = 0x1u

const val JET_bitCopySnapshot: UInt = 0x2u

const val JET_bitContinueAfterThaw: UInt = 0x4u

const val JET_bitExplicitPrepare: UInt = 0x8u

const val JET_bitAllDatabasesSnapshot: UInt = 0x1u

const val JET_bitAbortSnapshot: UInt = 0x1u

const val JET_DbInfoFilename: UInt = 0x0u

const val JET_DbInfoConnect: UInt = 0x1u

const val JET_DbInfoCountry: UInt = 0x2u

const val JET_DbInfoLCID: UInt = 0x3u

const val JET_DbInfoLangid: UInt = 0x3u

const val JET_DbInfoCp: UInt = 0x4u

const val JET_DbInfoCollate: UInt = 0x5u

const val JET_DbInfoOptions: UInt = 0x6u

const val JET_DbInfoTransactions: UInt = 0x7u

const val JET_DbInfoVersion: UInt = 0x8u

const val JET_DbInfoIsam: UInt = 0x9u

const val JET_DbInfoFilesize: UInt = 0xau

const val JET_DbInfoSpaceOwned: UInt = 0xbu

const val JET_DbInfoSpaceAvailable: UInt = 0xcu

const val JET_DbInfoUpgrade: UInt = 0xdu

const val JET_DbInfoMisc: UInt = 0xeu

const val JET_DbInfoDBInUse: UInt = 0xfu

const val JET_DbInfoPageSize: UInt = 0x11u

const val JET_DbInfoFileType: UInt = 0x13u

const val JET_DbInfoFilesizeOnDisk: UInt = 0x15u

const val JET_dbstateJustCreated: UInt = 0x1u

const val JET_dbstateDirtyShutdown: UInt = 0x2u

const val JET_dbstateCleanShutdown: UInt = 0x3u

const val JET_dbstateBeingConverted: UInt = 0x4u

const val JET_dbstateForceDetach: UInt = 0x5u

const val JET_filetypeUnknown: UInt = 0x0u

const val JET_filetypeDatabase: UInt = 0x1u

const val JET_filetypeLog: UInt = 0x3u

const val JET_filetypeCheckpoint: UInt = 0x4u

const val JET_filetypeTempDatabase: UInt = 0x5u

const val JET_filetypeFlushMap: UInt = 0x7u

const val JET_coltypNil: UInt = 0x0u

const val JET_coltypBit: UInt = 0x1u

const val JET_coltypUnsignedByte: UInt = 0x2u

const val JET_coltypShort: UInt = 0x3u

const val JET_coltypLong: UInt = 0x4u

const val JET_coltypCurrency: UInt = 0x5u

const val JET_coltypIEEESingle: UInt = 0x6u

const val JET_coltypIEEEDouble: UInt = 0x7u

const val JET_coltypDateTime: UInt = 0x8u

const val JET_coltypBinary: UInt = 0x9u

const val JET_coltypText: UInt = 0xau

const val JET_coltypLongBinary: UInt = 0xbu

const val JET_coltypLongText: UInt = 0xcu

const val JET_coltypMax: UInt = 0xdu

const val JET_coltypSLV: UInt = 0xdu

const val JET_coltypUnsignedLong: UInt = 0xeu

const val JET_coltypLongLong: UInt = 0xfu

const val JET_coltypGUID: UInt = 0x10u

const val JET_coltypUnsignedShort: UInt = 0x11u

const val JET_coltypUnsignedLongLong: UInt = 0x12u

const val JET_ColInfoGrbitNonDerivedColumnsOnly: UInt = 0x80000000u

const val JET_ColInfoGrbitMinimalInfo: UInt = 0x40000000u

const val JET_ColInfoGrbitSortByColumnid: UInt = 0x20000000u

const val JET_objtypNil: UInt = 0x0u

const val JET_objtypTable: UInt = 0x1u

const val JET_bitCompactStats: UInt = 0x20u

const val JET_bitCompactRepair: UInt = 0x40u

const val JET_snpRepair: UInt = 0x2u

const val JET_snpCompact: UInt = 0x4u

const val JET_snpRestore: UInt = 0x8u

const val JET_snpBackup: UInt = 0x9u

const val JET_snpUpgrade: UInt = 0xau

const val JET_snpScrub: UInt = 0xbu

const val JET_snpUpgradeRecordFormat: UInt = 0xcu

const val JET_sntBegin: UInt = 0x5u

const val JET_sntRequirements: UInt = 0x7u

const val JET_sntProgress: UInt = 0x0u

const val JET_sntComplete: UInt = 0x6u

const val JET_sntFail: UInt = 0x3u

const val JET_ExceptionMsgBox: UInt = 0x1u

const val JET_ExceptionNone: UInt = 0x2u

const val JET_ExceptionFailFast: UInt = 0x4u

const val JET_OnlineDefragDisable: UInt = 0x0u

const val JET_OnlineDefragAllOBSOLETE: UInt = 0x1u

const val JET_OnlineDefragDatabases: UInt = 0x2u

const val JET_OnlineDefragSpaceTrees: UInt = 0x4u

const val JET_OnlineDefragAll: UInt = 0xffffu

const val JET_bitResizeDatabaseOnlyGrow: UInt = 0x1u

const val JET_bitResizeDatabaseOnlyShrink: UInt = 0x2u

const val JET_bitStopServiceAll: UInt = 0x0u

const val JET_bitStopServiceBackgroundUserTasks: UInt = 0x2u

const val JET_bitStopServiceQuiesceCaches: UInt = 0x4u

const val JET_bitStopServiceResume: UInt = 0x80000000u

const val JET_errSuccess: Int = 0

const val JET_wrnNyi: Int = -1

const val JET_errRfsFailure: Int = -100

const val JET_errRfsNotArmed: Int = -101

const val JET_errFileClose: Int = -102

const val JET_errOutOfThreads: Int = -103

const val JET_errTooManyIO: Int = -105

const val JET_errTaskDropped: Int = -106

const val JET_errInternalError: Int = -107

const val JET_errDisabledFunctionality: Int = -112

const val JET_errUnloadableOSFunctionality: Int = -113

const val JET_errDatabaseBufferDependenciesCorrupted: Int = -255

const val JET_wrnRemainingVersions: UInt = 0x141u

const val JET_errPreviousVersion: Int = -322

const val JET_errPageBoundary: Int = -323

const val JET_errKeyBoundary: Int = -324

const val JET_errBadPageLink: Int = -327

const val JET_errBadBookmark: Int = -328

const val JET_errNTSystemCallFailed: Int = -334

const val JET_errBadParentPageLink: Int = -338

const val JET_errSPAvailExtCacheOutOfSync: Int = -340

const val JET_errSPAvailExtCorrupted: Int = -341

const val JET_errSPAvailExtCacheOutOfMemory: Int = -342

const val JET_errSPOwnExtCorrupted: Int = -343

const val JET_errDbTimeCorrupted: Int = -344

const val JET_wrnUniqueKey: UInt = 0x159u

const val JET_errKeyTruncated: Int = -346

const val JET_errDatabaseLeakInSpace: Int = -348

const val JET_errBadEmptyPage: Int = -351

const val wrnBTNotVisibleRejected: UInt = 0x160u

const val wrnBTNotVisibleAccumulated: UInt = 0x161u

const val JET_errBadLineCount: Int = -354

const val JET_errPageTagCorrupted: Int = -357

const val JET_errNodeCorrupted: Int = -358

const val JET_errBBTNodeCorrupted: Int = -364

const val JET_errBBTBuffCorrupted: Int = -365

const val JET_errBadRootPageLink: Int = -366

const val JET_wrnSeparateLongValue: UInt = 0x196u

const val JET_errKeyTooBig: Int = -408

const val JET_errCannotSeparateIntrinsicLV: Int = -416

const val JET_errSeparatedLongValue: Int = -421

const val JET_errMustBeSeparateLongValue: Int = -423

const val JET_errInvalidPreread: Int = -424

const val JET_errInvalidLoggedOperation: Int = -500

const val JET_errLogFileCorrupt: Int = -501

const val JET_errNoBackupDirectory: Int = -503

const val JET_errBackupDirectoryNotEmpty: Int = -504

const val JET_errBackupInProgress: Int = -505

const val JET_errRestoreInProgress: Int = -506

const val JET_errMissingPreviousLogFile: Int = -509

const val JET_errLogWriteFail: Int = -510

const val JET_errLogDisabledDueToRecoveryFailure: Int = -511

const val JET_errCannotLogDuringRecoveryRedo: Int = -512

const val JET_errLogGenerationMismatch: Int = -513

const val JET_errBadLogVersion: Int = -514

const val JET_errInvalidLogSequence: Int = -515

const val JET_errLoggingDisabled: Int = -516

const val JET_errLogBufferTooSmall: Int = -517

const val JET_errLogSequenceEnd: Int = -519

const val JET_errNoBackup: Int = -520

const val JET_errInvalidBackupSequence: Int = -521

const val JET_errBackupNotAllowedYet: Int = -523

const val JET_errDeleteBackupFileFail: Int = -524

const val JET_errMakeBackupDirectoryFail: Int = -525

const val JET_errInvalidBackup: Int = -526

const val JET_errRecoveredWithErrors: Int = -527

const val JET_errMissingLogFile: Int = -528

const val JET_errLogDiskFull: Int = -529

const val JET_errBadLogSignature: Int = -530

const val JET_errBadDbSignature: Int = -531

const val JET_errBadCheckpointSignature: Int = -532

const val JET_errCheckpointCorrupt: Int = -533

const val JET_errMissingPatchPage: Int = -534

const val JET_errBadPatchPage: Int = -535

const val JET_errRedoAbruptEnded: Int = -536

const val JET_errPatchFileMissing: Int = -538

const val JET_errDatabaseLogSetMismatch: Int = -539

const val JET_errDatabaseStreamingFileMismatch: Int = -540

const val JET_errLogFileSizeMismatch: Int = -541

const val JET_errCheckpointFileNotFound: Int = -542

const val JET_errRequiredLogFilesMissing: Int = -543

const val JET_errSoftRecoveryOnBackupDatabase: Int = -544

const val JET_errLogFileSizeMismatchDatabasesConsistent: Int = -545

const val JET_errLogSectorSizeMismatch: Int = -546

const val JET_errLogSectorSizeMismatchDatabasesConsistent: Int = -547

const val JET_errLogSequenceEndDatabasesConsistent: Int = -548

const val JET_errStreamingDataNotLogged: Int = -549

const val JET_errDatabaseDirtyShutdown: Int = -550

const val JET_errDatabaseInconsistent: Int = -550

const val JET_errConsistentTimeMismatch: Int = -551

const val JET_errDatabasePatchFileMismatch: Int = -552

const val JET_errEndingRestoreLogTooLow: Int = -553

const val JET_errStartingRestoreLogTooHigh: Int = -554

const val JET_errGivenLogFileHasBadSignature: Int = -555

const val JET_errGivenLogFileIsNotContiguous: Int = -556

const val JET_errMissingRestoreLogFiles: Int = -557

const val JET_wrnExistingLogFileHasBadSignature: UInt = 0x22eu

const val JET_wrnExistingLogFileIsNotContiguous: UInt = 0x22fu

const val JET_errMissingFullBackup: Int = -560

const val JET_errBadBackupDatabaseSize: Int = -561

const val JET_errDatabaseAlreadyUpgraded: Int = -562

const val JET_errDatabaseIncompleteUpgrade: Int = -563

const val JET_wrnSkipThisRecord: UInt = 0x234u

const val JET_errMissingCurrentLogFiles: Int = -565

const val JET_errDbTimeTooOld: Int = -566

const val JET_errDbTimeTooNew: Int = -567

const val JET_errMissingFileToBackup: Int = -569

const val JET_errLogTornWriteDuringHardRestore: Int = -570

const val JET_errLogTornWriteDuringHardRecovery: Int = -571

const val JET_errLogCorruptDuringHardRestore: Int = -573

const val JET_errLogCorruptDuringHardRecovery: Int = -574

const val JET_errMustDisableLoggingForDbUpgrade: Int = -575

const val JET_errBadRestoreTargetInstance: Int = -577

const val JET_wrnTargetInstanceRunning: UInt = 0x242u

const val JET_errRecoveredWithoutUndo: Int = -579

const val JET_errDatabasesNotFromSameSnapshot: Int = -580

const val JET_errSoftRecoveryOnSnapshot: Int = -581

const val JET_errCommittedLogFilesMissing: Int = -582

const val JET_errSectorSizeNotSupported: Int = -583

const val JET_errRecoveredWithoutUndoDatabasesConsistent: Int = -584

const val JET_wrnCommittedLogFilesLost: UInt = 0x249u

const val JET_errCommittedLogFileCorrupt: Int = -586

const val JET_wrnCommittedLogFilesRemoved: UInt = 0x24bu

const val JET_wrnFinishWithUndo: UInt = 0x24cu

const val JET_errLogSequenceChecksumMismatch: Int = -590

const val JET_wrnDatabaseRepaired: UInt = 0x253u

const val JET_errPageInitializedMismatchUninitRemote: Int = -596

const val JET_errPageInitializedMismatch: Int = -596

const val JET_errPageInitializedMismatchUninitLocal: Int = -597

const val JET_errUnicodeTranslationBufferTooSmall: Int = -601

const val JET_errUnicodeTranslationFail: Int = -602

const val JET_errUnicodeNormalizationNotSupported: Int = -603

const val JET_errUnicodeLanguageValidationFailure: Int = -604

const val JET_errExistingLogFileHasBadSignature: Int = -610

const val JET_errExistingLogFileIsNotContiguous: Int = -611

const val JET_errLogReadVerifyFailure: Int = -612

const val JET_errCheckpointDepthTooDeep: Int = -614

const val JET_errRestoreOfNonBackupDatabase: Int = -615

const val JET_errLogFileNotCopied: Int = -616

const val JET_errTransactionTooLong: Int = -618

const val JET_errEngineFormatVersionNoLongerSupportedTooLow: Int = -619

const val JET_errEngineFormatVersionNotYetImplementedTooHigh: Int = -620

const val JET_errEngineFormatVersionParamTooLowForRequestedFeature: Int = -621

const val JET_errEngineFormatVersionSpecifiedTooLowForLogVersion: Int = -622

const val JET_errEngineFormatVersionSpecifiedTooLowForDatabaseVersion: Int = -623

const val JET_errDbTimeBeyondMaxRequired: Int = -625

const val JET_errLogOperationInconsistentWithDatabase: Int = -626

const val JET_errInsertKeyOutOfOrder: Int = -627

const val JET_errBackupAbortByServer: Int = -801

const val JET_errInvalidGrbit: Int = -900

const val JET_errTermInProgress: Int = -1000

const val JET_errFeatureNotAvailable: Int = -1001

const val JET_errInvalidName: Int = -1002

const val JET_errInvalidParameter: Int = -1003

const val JET_wrnColumnNull: UInt = 0x3ecu

const val JET_wrnBufferTruncated: UInt = 0x3eeu

const val JET_wrnDatabaseAttached: UInt = 0x3efu

const val JET_errDatabaseFileReadOnly: Int = -1008

const val JET_wrnSortOverflow: UInt = 0x3f1u

const val JET_errInvalidDatabaseId: Int = -1010

const val JET_errOutOfMemory: Int = -1011

const val JET_errOutOfDatabaseSpace: Int = -1012

const val JET_errOutOfCursors: Int = -1013

const val JET_errOutOfBuffers: Int = -1014

const val JET_errTooManyIndexes: Int = -1015

const val JET_errTooManyKeys: Int = -1016

const val JET_errRecordDeleted: Int = -1017

const val JET_errReadVerifyFailure: Int = -1018

const val JET_errPageNotInitialized: Int = -1019

const val JET_errOutOfFileHandles: Int = -1020

const val JET_errDiskReadVerificationFailure: Int = -1021

const val JET_errDiskIO: Int = -1022

const val JET_errInvalidPath: Int = -1023

const val JET_errInvalidSystemPath: Int = -1024

const val JET_errInvalidLogDirectory: Int = -1025

const val JET_errRecordTooBig: Int = -1026

const val JET_errTooManyOpenDatabases: Int = -1027

const val JET_errInvalidDatabase: Int = -1028

const val JET_errNotInitialized: Int = -1029

const val JET_errAlreadyInitialized: Int = -1030

const val JET_errInitInProgress: Int = -1031

const val JET_errFileAccessDenied: Int = -1032

const val JET_errBufferTooSmall: Int = -1038

const val JET_wrnSeekNotEqual: UInt = 0x40fu

const val JET_errTooManyColumns: Int = -1040

const val JET_errContainerNotEmpty: Int = -1043

const val JET_errInvalidFilename: Int = -1044

const val JET_errInvalidBookmark: Int = -1045

const val JET_errColumnInUse: Int = -1046

const val JET_errInvalidBufferSize: Int = -1047

const val JET_errColumnNotUpdatable: Int = -1048

const val JET_errIndexInUse: Int = -1051

const val JET_errLinkNotSupported: Int = -1052

const val JET_errNullKeyDisallowed: Int = -1053

const val JET_errNotInTransaction: Int = -1054

const val JET_wrnNoErrorInfo: UInt = 0x41fu

const val JET_errMustRollback: Int = -1057

const val JET_wrnNoIdleActivity: UInt = 0x422u

const val JET_errTooManyActiveUsers: Int = -1059

const val JET_errInvalidCountry: Int = -1061

const val JET_errInvalidLanguageId: Int = -1062

const val JET_errInvalidCodePage: Int = -1063

const val JET_errInvalidLCMapStringFlags: Int = -1064

const val JET_errVersionStoreEntryTooBig: Int = -1065

const val JET_errVersionStoreOutOfMemoryAndCleanupTimedOut: Int = -1066

const val JET_wrnNoWriteLock: UInt = 0x42bu

const val JET_wrnColumnSetNull: UInt = 0x42cu

const val JET_errVersionStoreOutOfMemory: Int = -1069

const val JET_errCannotIndex: Int = -1071

const val JET_errRecordNotDeleted: Int = -1072

const val JET_errTooManyMempoolEntries: Int = -1073

const val JET_errOutOfObjectIDs: Int = -1074

const val JET_errOutOfLongValueIDs: Int = -1075

const val JET_errOutOfAutoincrementValues: Int = -1076

const val JET_errOutOfDbtimeValues: Int = -1077

const val JET_errOutOfSequentialIndexValues: Int = -1078

const val JET_errRunningInOneInstanceMode: Int = -1080

const val JET_errRunningInMultiInstanceMode: Int = -1081

const val JET_errSystemParamsAlreadySet: Int = -1082

const val JET_errSystemPathInUse: Int = -1083

const val JET_errLogFilePathInUse: Int = -1084

const val JET_errTempPathInUse: Int = -1085

const val JET_errInstanceNameInUse: Int = -1086

const val JET_errSystemParameterConflict: Int = -1087

const val JET_errInstanceUnavailable: Int = -1090

const val JET_errDatabaseUnavailable: Int = -1091

const val JET_errInstanceUnavailableDueToFatalLogDiskFull: Int = -1092

const val JET_errInvalidSesparamId: Int = -1093

const val JET_errTooManyRecords: Int = -1094

const val JET_errInvalidDbparamId: Int = -1095

const val JET_errOutOfSessions: Int = -1101

const val JET_errWriteConflict: Int = -1102

const val JET_errTransTooDeep: Int = -1103

const val JET_errInvalidSesid: Int = -1104

const val JET_errWriteConflictPrimaryIndex: Int = -1105

const val JET_errInTransaction: Int = -1108

const val JET_errRollbackRequired: Int = -1109

const val JET_errTransReadOnly: Int = -1110

const val JET_errSessionWriteConflict: Int = -1111

const val JET_errRecordTooBigForBackwardCompatibility: Int = -1112

const val JET_errCannotMaterializeForwardOnlySort: Int = -1113

const val JET_errSesidTableIdMismatch: Int = -1114

const val JET_errInvalidInstance: Int = -1115

const val JET_errDirtyShutdown: Int = -1116

const val JET_errReadPgnoVerifyFailure: Int = -1118

const val JET_errReadLostFlushVerifyFailure: Int = -1119

const val JET_errFileSystemCorruption: Int = -1121

const val JET_wrnShrinkNotPossible: UInt = 0x462u

const val JET_errRecoveryVerifyFailure: Int = -1123

const val JET_errFilteredMoveNotSupported: Int = -1124

const val JET_errDatabaseDuplicate: Int = -1201

const val JET_errDatabaseInUse: Int = -1202

const val JET_errDatabaseNotFound: Int = -1203

const val JET_errDatabaseInvalidName: Int = -1204

const val JET_errDatabaseInvalidPages: Int = -1205

const val JET_errDatabaseCorrupted: Int = -1206

const val JET_errDatabaseLocked: Int = -1207

const val JET_errCannotDisableVersioning: Int = -1208

const val JET_errInvalidDatabaseVersion: Int = -1209

const val JET_errDatabase200Format: Int = -1210

const val JET_errDatabase400Format: Int = -1211

const val JET_errDatabase500Format: Int = -1212

const val JET_errPageSizeMismatch: Int = -1213

const val JET_errTooManyInstances: Int = -1214

const val JET_errDatabaseSharingViolation: Int = -1215

const val JET_errAttachedDatabaseMismatch: Int = -1216

const val JET_errDatabaseInvalidPath: Int = -1217

const val JET_errDatabaseIdInUse: Int = -1218

const val JET_errForceDetachNotAllowed: Int = -1219

const val JET_errCatalogCorrupted: Int = -1220

const val JET_errPartiallyAttachedDB: Int = -1221

const val JET_errDatabaseSignInUse: Int = -1222

const val JET_errDatabaseCorruptedNoRepair: Int = -1224

const val JET_errInvalidCreateDbVersion: Int = -1225

const val JET_errDatabaseNotReady: Int = -1230

const val JET_errDatabaseAttachedForRecovery: Int = -1231

const val JET_errTransactionsNotReadyDuringRecovery: Int = -1232

const val JET_errBlockedByCorruptionMark: Int = -1233

const val JET_wrnTableEmpty: UInt = 0x515u

const val JET_errTableLocked: Int = -1302

const val JET_errTableDuplicate: Int = -1303

const val JET_errTableInUse: Int = -1304

const val JET_errObjectNotFound: Int = -1305

const val JET_errDensityInvalid: Int = -1307

const val JET_errTableNotEmpty: Int = -1308

const val JET_errInvalidTableId: Int = -1310

const val JET_errTooManyOpenTables: Int = -1311

const val JET_errIllegalOperation: Int = -1312

const val JET_errTooManyOpenTablesAndCleanupTimedOut: Int = -1313

const val JET_errObjectDuplicate: Int = -1314

const val JET_errInvalidObject: Int = -1316

const val JET_errCannotDeleteTempTable: Int = -1317

const val JET_errCannotDeleteSystemTable: Int = -1318

const val JET_errCannotDeleteTemplateTable: Int = -1319

const val JET_errExclusiveTableLockRequired: Int = -1322

const val JET_errFixedDDL: Int = -1323

const val JET_errFixedInheritedDDL: Int = -1324

const val JET_errCannotNestDDL: Int = -1325

const val JET_errDDLNotInheritable: Int = -1326

const val JET_wrnTableInUseBySystem: UInt = 0x52fu

const val JET_errInvalidSettings: Int = -1328

const val JET_errClientRequestToStopJetService: Int = -1329

const val JET_errCannotAddFixedVarColumnToDerivedTable: Int = -1330

const val JET_errIndexCantBuild: Int = -1401

const val JET_errIndexHasPrimary: Int = -1402

const val JET_errIndexDuplicate: Int = -1403

const val JET_errIndexNotFound: Int = -1404

const val JET_errIndexMustStay: Int = -1405

const val JET_errIndexInvalidDef: Int = -1406

const val JET_errInvalidCreateIndex: Int = -1409

const val JET_errTooManyOpenIndexes: Int = -1410

const val JET_errMultiValuedIndexViolation: Int = -1411

const val JET_errIndexBuildCorrupted: Int = -1412

const val JET_errPrimaryIndexCorrupted: Int = -1413

const val JET_errSecondaryIndexCorrupted: Int = -1414

const val JET_wrnCorruptIndexDeleted: UInt = 0x587u

const val JET_errInvalidIndexId: Int = -1416

const val JET_wrnPrimaryIndexOutOfDate: UInt = 0x589u

const val JET_wrnSecondaryIndexOutOfDate: UInt = 0x58au

const val JET_errIndexTuplesSecondaryIndexOnly: Int = -1430

const val JET_errIndexTuplesTooManyColumns: Int = -1431

const val JET_errIndexTuplesOneColumnOnly: Int = -1431

const val JET_errIndexTuplesNonUniqueOnly: Int = -1432

const val JET_errIndexTuplesTextBinaryColumnsOnly: Int = -1433

const val JET_errIndexTuplesTextColumnsOnly: Int = -1433

const val JET_errIndexTuplesVarSegMacNotAllowed: Int = -1434

const val JET_errIndexTuplesInvalidLimits: Int = -1435

const val JET_errIndexTuplesCannotRetrieveFromIndex: Int = -1436

const val JET_errIndexTuplesKeyTooSmall: Int = -1437

const val JET_errInvalidLVChunkSize: Int = -1438

const val JET_errColumnCannotBeEncrypted: Int = -1439

const val JET_errCannotIndexOnEncryptedColumn: Int = -1440

const val JET_errColumnLong: Int = -1501

const val JET_errColumnNoChunk: Int = -1502

const val JET_errColumnDoesNotFit: Int = -1503

const val JET_errNullInvalid: Int = -1504

const val JET_errColumnIndexed: Int = -1505

const val JET_errColumnTooBig: Int = -1506

const val JET_errColumnNotFound: Int = -1507

const val JET_errColumnDuplicate: Int = -1508

const val JET_errMultiValuedColumnMustBeTagged: Int = -1509

const val JET_errColumnRedundant: Int = -1510

const val JET_errInvalidColumnType: Int = -1511

const val JET_wrnColumnMaxTruncated: UInt = 0x5e8u

const val JET_errTaggedNotNULL: Int = -1514

const val JET_errNoCurrentIndex: Int = -1515

const val JET_errKeyIsMade: Int = -1516

const val JET_errBadColumnId: Int = -1517

const val JET_errBadItagSequence: Int = -1518

const val JET_errColumnInRelationship: Int = -1519

const val JET_wrnCopyLongValue: UInt = 0x5f0u

const val JET_errCannotBeTagged: Int = -1521

const val JET_errDefaultValueTooBig: Int = -1524

const val JET_errMultiValuedDuplicate: Int = -1525

const val JET_errLVCorrupted: Int = -1526

const val JET_errMultiValuedDuplicateAfterTruncation: Int = -1528

const val JET_errDerivedColumnCorruption: Int = -1529

const val JET_errInvalidPlaceholderColumn: Int = -1530

const val JET_wrnColumnSkipped: UInt = 0x5fbu

const val JET_wrnColumnNotLocal: UInt = 0x5fcu

const val JET_wrnColumnMoreTags: UInt = 0x5fdu

const val JET_wrnColumnTruncated: UInt = 0x5feu

const val JET_wrnColumnPresent: UInt = 0x5ffu

const val JET_wrnColumnSingleValue: UInt = 0x600u

const val JET_wrnColumnDefault: UInt = 0x601u

const val JET_errColumnCannotBeCompressed: Int = -1538

const val JET_wrnColumnNotInRecord: UInt = 0x603u

const val JET_errColumnNoEncryptionKey: Int = -1540

const val JET_wrnColumnReference: UInt = 0x605u

const val JET_errRecordNotFound: Int = -1601

const val JET_errRecordNoCopy: Int = -1602

const val JET_errNoCurrentRecord: Int = -1603

const val JET_errRecordPrimaryChanged: Int = -1604

const val JET_errKeyDuplicate: Int = -1605

const val JET_errAlreadyPrepared: Int = -1607

const val JET_errKeyNotMade: Int = -1608

const val JET_errUpdateNotPrepared: Int = -1609

const val JET_wrnDataHasChanged: UInt = 0x64au

const val JET_errDataHasChanged: Int = -1611

const val JET_wrnKeyChanged: UInt = 0x652u

const val JET_errLanguageNotSupported: Int = -1619

const val JET_errDecompressionFailed: Int = -1620

const val JET_errUpdateMustVersion: Int = -1621

const val JET_errDecryptionFailed: Int = -1622

const val JET_errEncryptionBadItag: Int = -1623

const val JET_errSetAutoIncrementTooHigh: Int = -1624

const val JET_errAutoIncrementNotSet: Int = -1625

const val JET_errTooManySorts: Int = -1701

const val JET_errInvalidOnSort: Int = -1702

const val JET_errTempFileOpenError: Int = -1803

const val JET_errTooManyAttachedDatabases: Int = -1805

const val JET_errDiskFull: Int = -1808

const val JET_errPermissionDenied: Int = -1809

const val JET_errFileNotFound: Int = -1811

const val JET_errFileInvalidType: Int = -1812

const val JET_wrnFileOpenReadOnly: UInt = 0x715u

const val JET_errFileAlreadyExists: Int = -1814

const val JET_errAfterInitialization: Int = -1850

const val JET_errLogCorrupted: Int = -1852

const val JET_errInvalidOperation: Int = -1906

const val JET_errAccessDenied: Int = -1907

const val JET_wrnIdleFull: UInt = 0x774u

const val JET_errTooManySplits: Int = -1909

const val JET_errSessionSharingViolation: Int = -1910

const val JET_errEntryPointNotFound: Int = -1911

const val JET_errSessionContextAlreadySet: Int = -1912

const val JET_errSessionContextNotSetByThisThread: Int = -1913

const val JET_errSessionInUse: Int = -1914

const val JET_errRecordFormatConversionFailed: Int = -1915

const val JET_errOneDatabasePerSession: Int = -1916

const val JET_errRollbackError: Int = -1917

const val JET_errFlushMapVersionUnsupported: Int = -1918

const val JET_errFlushMapDatabaseMismatch: Int = -1919

const val JET_errFlushMapUnrecoverable: Int = -1920

const val JET_wrnDefragAlreadyRunning: UInt = 0x7d0u

const val JET_wrnDefragNotRunning: UInt = 0x7d1u

const val JET_errDatabaseAlreadyRunningMaintenance: Int = -2004

const val JET_wrnCallbackNotRegistered: UInt = 0x834u

const val JET_errCallbackFailed: Int = -2101

const val JET_errCallbackNotResolved: Int = -2102

const val JET_errSpaceHintsInvalid: Int = -2103

const val JET_errOSSnapshotInvalidSequence: Int = -2401

const val JET_errOSSnapshotTimeOut: Int = -2402

const val JET_errOSSnapshotNotAllowed: Int = -2403

const val JET_errOSSnapshotInvalidSnapId: Int = -2404

const val JET_errLSCallbackNotSpecified: Int = -3000

const val JET_errLSAlreadySet: Int = -3001

const val JET_errLSNotSet: Int = -3002

const val JET_errFileIOSparse: Int = -4000

const val JET_errFileIOBeyondEOF: Int = -4001

const val JET_errFileIOAbort: Int = -4002

const val JET_errFileIORetry: Int = -4003

const val JET_errFileIOFail: Int = -4004

const val JET_errFileCompressed: Int = -4005

const val JET_wrnCopyCompletedAlready: UInt = 0x1f42u

const val JET_errCopySignatureMismatchCannotRestart: Int = -8003

const val JET_errClientSpaceBegin: Int = -10000

const val JET_errClientSpaceEnd: Int = -11999

const val JET_BASE_NAME_LENGTH: UInt = 0x3u

const val JET_bitDumpMinimum: UInt = 0x1u

const val JET_bitDumpMaximum: UInt = 0x2u

const val JET_bitDumpCacheMinimum: UInt = 0x4u

const val JET_bitDumpCacheMaximum: UInt = 0x8u

const val JET_bitDumpCacheIncludeDirtyPages: UInt = 0x10u

const val JET_bitDumpCacheIncludeCachedPages: UInt = 0x20u

const val JET_bitDumpCacheIncludeCorruptedPages: UInt = 0x40u

const val JET_bitDumpCacheNoDecommit: UInt = 0x80u

fun JetInit(pinstance: CPointer<*>?): Int = proc(procs, 0, "ESENT.dll", "JetInit").toCPointer<CFunction<(Long) -> Int>>()!!(address(pinstance))

fun JetInit(pinstance: CValuesRef<*>?): Int = memScoped { JetInit(pinstance?.getPointer(this)) }

fun JetInit2(pinstance: CPointer<*>?, grbit: UInt): Int = proc(procs, 1, "ESENT.dll", "JetInit2").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pinstance), grbit.toInt())

fun JetInit2(pinstance: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetInit2(pinstance?.getPointer(this), grbit) }

fun JetInit3A(pinstance: CPointer<*>?, prstInfo: CPointer<*>?, grbit: UInt): Int = proc(procs, 2, "ESENT.dll", "JetInit3A").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pinstance), address(prstInfo), grbit.toInt())

fun JetInit3A(pinstance: CValuesRef<*>?, prstInfo: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetInit3A(pinstance?.getPointer(this), prstInfo?.getPointer(this), grbit) }

fun JetInit3W(pinstance: CPointer<*>?, prstInfo: CPointer<*>?, grbit: UInt): Int = proc(procs, 3, "ESENT.dll", "JetInit3W").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pinstance), address(prstInfo), grbit.toInt())

fun JetInit3W(pinstance: CValuesRef<*>?, prstInfo: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetInit3W(pinstance?.getPointer(this), prstInfo?.getPointer(this), grbit) }

fun JetCreateInstanceA(pinstance: CPointer<*>?, szInstanceName: CPointer<*>?): Int = proc(procs, 4, "ESENT.dll", "JetCreateInstanceA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pinstance), address(szInstanceName))

fun JetCreateInstanceA(pinstance: CValuesRef<*>?, szInstanceName: CValuesRef<*>?): Int = memScoped { JetCreateInstanceA(pinstance?.getPointer(this), szInstanceName?.getPointer(this)) }

fun JetCreateInstanceW(pinstance: CPointer<*>?, szInstanceName: CPointer<*>?): Int = proc(procs, 5, "ESENT.dll", "JetCreateInstanceW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pinstance), address(szInstanceName))

fun JetCreateInstanceW(pinstance: CValuesRef<*>?, szInstanceName: CValuesRef<*>?): Int = memScoped { JetCreateInstanceW(pinstance?.getPointer(this), szInstanceName?.getPointer(this)) }

fun JetCreateInstance2A(pinstance: CPointer<*>?, szInstanceName: CPointer<*>?, szDisplayName: CPointer<*>?, grbit: UInt): Int = proc(procs, 6, "ESENT.dll", "JetCreateInstance2A").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pinstance), address(szInstanceName), address(szDisplayName), grbit.toInt())

fun JetCreateInstance2A(pinstance: CValuesRef<*>?, szInstanceName: CValuesRef<*>?, szDisplayName: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetCreateInstance2A(pinstance?.getPointer(this), szInstanceName?.getPointer(this), szDisplayName?.getPointer(this), grbit) }

fun JetCreateInstance2W(pinstance: CPointer<*>?, szInstanceName: CPointer<*>?, szDisplayName: CPointer<*>?, grbit: UInt): Int = proc(procs, 7, "ESENT.dll", "JetCreateInstance2W").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pinstance), address(szInstanceName), address(szDisplayName), grbit.toInt())

fun JetCreateInstance2W(pinstance: CValuesRef<*>?, szInstanceName: CValuesRef<*>?, szDisplayName: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetCreateInstance2W(pinstance?.getPointer(this), szInstanceName?.getPointer(this), szDisplayName?.getPointer(this), grbit) }

fun JetGetInstanceMiscInfo(instance: ULong, pvResult: CPointer<*>?, cbMax: UInt, InfoLevel: UInt): Int = proc(procs, 8, "ESENT.dll", "JetGetInstanceMiscInfo").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(instance.toLong(), address(pvResult), cbMax.toInt(), InfoLevel.toInt())

fun JetGetInstanceMiscInfo(instance: ULong, pvResult: CValuesRef<*>?, cbMax: UInt, InfoLevel: UInt): Int = memScoped { JetGetInstanceMiscInfo(instance, pvResult?.getPointer(this), cbMax, InfoLevel) }

fun JetTerm(instance: ULong): Int = proc(procs, 9, "ESENT.dll", "JetTerm").toCPointer<CFunction<(Long) -> Int>>()!!(instance.toLong())

fun JetTerm2(instance: ULong, grbit: UInt): Int = proc(procs, 10, "ESENT.dll", "JetTerm2").toCPointer<CFunction<(Long, Int) -> Int>>()!!(instance.toLong(), grbit.toInt())

fun JetStopService(): Int = proc(procs, 11, "ESENT.dll", "JetStopService").toCPointer<CFunction<() -> Int>>()!!()

fun JetStopServiceInstance(instance: ULong): Int = proc(procs, 12, "ESENT.dll", "JetStopServiceInstance").toCPointer<CFunction<(Long) -> Int>>()!!(instance.toLong())

fun JetStopServiceInstance2(instance: ULong, grbit: UInt): Int = proc(procs, 13, "ESENT.dll", "JetStopServiceInstance2").toCPointer<CFunction<(Long, Int) -> Int>>()!!(instance.toLong(), grbit.toInt())

fun JetStopBackup(): Int = proc(procs, 14, "ESENT.dll", "JetStopBackup").toCPointer<CFunction<() -> Int>>()!!()

fun JetStopBackupInstance(instance: ULong): Int = proc(procs, 15, "ESENT.dll", "JetStopBackupInstance").toCPointer<CFunction<(Long) -> Int>>()!!(instance.toLong())

fun JetSetSystemParameterA(pinstance: CPointer<*>?, sesid: ULong, paramid: UInt, lParam: ULong, szParam: CPointer<*>?): Int = proc(procs, 16, "ESENT.dll", "JetSetSystemParameterA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pinstance), sesid.toLong(), paramid.toInt(), lParam.toLong(), address(szParam))

fun JetSetSystemParameterA(pinstance: CValuesRef<*>?, sesid: ULong, paramid: UInt, lParam: ULong, szParam: CValuesRef<*>?): Int = memScoped { JetSetSystemParameterA(pinstance?.getPointer(this), sesid, paramid, lParam, szParam?.getPointer(this)) }

fun JetSetSystemParameterW(pinstance: CPointer<*>?, sesid: ULong, paramid: UInt, lParam: ULong, szParam: CPointer<*>?): Int = proc(procs, 17, "ESENT.dll", "JetSetSystemParameterW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pinstance), sesid.toLong(), paramid.toInt(), lParam.toLong(), address(szParam))

fun JetSetSystemParameterW(pinstance: CValuesRef<*>?, sesid: ULong, paramid: UInt, lParam: ULong, szParam: CValuesRef<*>?): Int = memScoped { JetSetSystemParameterW(pinstance?.getPointer(this), sesid, paramid, lParam, szParam?.getPointer(this)) }

fun JetGetSystemParameterA(instance: ULong, sesid: ULong, paramid: UInt, plParam: CPointer<*>?, szParam: CPointer<*>?, cbMax: UInt): Int = proc(procs, 18, "ESENT.dll", "JetGetSystemParameterA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(instance.toLong(), sesid.toLong(), paramid.toInt(), address(plParam), address(szParam), cbMax.toInt())

fun JetGetSystemParameterA(instance: ULong, sesid: ULong, paramid: UInt, plParam: CValuesRef<*>?, szParam: CValuesRef<*>?, cbMax: UInt): Int = memScoped { JetGetSystemParameterA(instance, sesid, paramid, plParam?.getPointer(this), szParam?.getPointer(this), cbMax) }

fun JetGetSystemParameterW(instance: ULong, sesid: ULong, paramid: UInt, plParam: CPointer<*>?, szParam: CPointer<*>?, cbMax: UInt): Int = proc(procs, 19, "ESENT.dll", "JetGetSystemParameterW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(instance.toLong(), sesid.toLong(), paramid.toInt(), address(plParam), address(szParam), cbMax.toInt())

fun JetGetSystemParameterW(instance: ULong, sesid: ULong, paramid: UInt, plParam: CValuesRef<*>?, szParam: CValuesRef<*>?, cbMax: UInt): Int = memScoped { JetGetSystemParameterW(instance, sesid, paramid, plParam?.getPointer(this), szParam?.getPointer(this), cbMax) }

fun JetEnableMultiInstanceA(psetsysparam: CPointer<*>?, csetsysparam: UInt, pcsetsucceed: CPointer<*>?): Int = proc(procs, 20, "ESENT.dll", "JetEnableMultiInstanceA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(psetsysparam), csetsysparam.toInt(), address(pcsetsucceed))

fun JetEnableMultiInstanceA(psetsysparam: CValuesRef<*>?, csetsysparam: UInt, pcsetsucceed: CValuesRef<*>?): Int = memScoped { JetEnableMultiInstanceA(psetsysparam?.getPointer(this), csetsysparam, pcsetsucceed?.getPointer(this)) }

fun JetEnableMultiInstanceW(psetsysparam: CPointer<*>?, csetsysparam: UInt, pcsetsucceed: CPointer<*>?): Int = proc(procs, 21, "ESENT.dll", "JetEnableMultiInstanceW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(psetsysparam), csetsysparam.toInt(), address(pcsetsucceed))

fun JetEnableMultiInstanceW(psetsysparam: CValuesRef<*>?, csetsysparam: UInt, pcsetsucceed: CValuesRef<*>?): Int = memScoped { JetEnableMultiInstanceW(psetsysparam?.getPointer(this), csetsysparam, pcsetsucceed?.getPointer(this)) }

fun JetGetThreadStats(pvResult: CPointer<*>?, cbMax: UInt): Int = proc(procs, 22, "ESENT.dll", "JetGetThreadStats").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pvResult), cbMax.toInt())

fun JetGetThreadStats(pvResult: CValuesRef<*>?, cbMax: UInt): Int = memScoped { JetGetThreadStats(pvResult?.getPointer(this), cbMax) }

fun JetBeginSessionA(instance: ULong, psesid: CPointer<*>?, szUserName: CPointer<*>?, szPassword: CPointer<*>?): Int = proc(procs, 23, "ESENT.dll", "JetBeginSessionA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(instance.toLong(), address(psesid), address(szUserName), address(szPassword))

fun JetBeginSessionA(instance: ULong, psesid: CValuesRef<*>?, szUserName: CValuesRef<*>?, szPassword: CValuesRef<*>?): Int = memScoped { JetBeginSessionA(instance, psesid?.getPointer(this), szUserName?.getPointer(this), szPassword?.getPointer(this)) }

fun JetBeginSessionW(instance: ULong, psesid: CPointer<*>?, szUserName: CPointer<*>?, szPassword: CPointer<*>?): Int = proc(procs, 24, "ESENT.dll", "JetBeginSessionW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(instance.toLong(), address(psesid), address(szUserName), address(szPassword))

fun JetBeginSessionW(instance: ULong, psesid: CValuesRef<*>?, szUserName: CValuesRef<*>?, szPassword: CValuesRef<*>?): Int = memScoped { JetBeginSessionW(instance, psesid?.getPointer(this), szUserName?.getPointer(this), szPassword?.getPointer(this)) }

fun JetDupSession(sesid: ULong, psesid: CPointer<*>?): Int = proc(procs, 25, "ESENT.dll", "JetDupSession").toCPointer<CFunction<(Long, Long) -> Int>>()!!(sesid.toLong(), address(psesid))

fun JetDupSession(sesid: ULong, psesid: CValuesRef<*>?): Int = memScoped { JetDupSession(sesid, psesid?.getPointer(this)) }

fun JetEndSession(sesid: ULong, grbit: UInt): Int = proc(procs, 26, "ESENT.dll", "JetEndSession").toCPointer<CFunction<(Long, Int) -> Int>>()!!(sesid.toLong(), grbit.toInt())

fun JetGetVersion(sesid: ULong, pwVersion: CPointer<*>?): Int = proc(procs, 27, "ESENT.dll", "JetGetVersion").toCPointer<CFunction<(Long, Long) -> Int>>()!!(sesid.toLong(), address(pwVersion))

fun JetGetVersion(sesid: ULong, pwVersion: CValuesRef<*>?): Int = memScoped { JetGetVersion(sesid, pwVersion?.getPointer(this)) }

fun JetIdle(sesid: ULong, grbit: UInt): Int = proc(procs, 28, "ESENT.dll", "JetIdle").toCPointer<CFunction<(Long, Int) -> Int>>()!!(sesid.toLong(), grbit.toInt())

fun JetCreateDatabaseA(sesid: ULong, szFilename: CPointer<*>?, szConnect: CPointer<*>?, pdbid: CPointer<*>?, grbit: UInt): Int = proc(procs, 29, "ESENT.dll", "JetCreateDatabaseA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), address(szFilename), address(szConnect), address(pdbid), grbit.toInt())

fun JetCreateDatabaseA(sesid: ULong, szFilename: CValuesRef<*>?, szConnect: CValuesRef<*>?, pdbid: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetCreateDatabaseA(sesid, szFilename?.getPointer(this), szConnect?.getPointer(this), pdbid?.getPointer(this), grbit) }

fun JetCreateDatabaseW(sesid: ULong, szFilename: CPointer<*>?, szConnect: CPointer<*>?, pdbid: CPointer<*>?, grbit: UInt): Int = proc(procs, 30, "ESENT.dll", "JetCreateDatabaseW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), address(szFilename), address(szConnect), address(pdbid), grbit.toInt())

fun JetCreateDatabaseW(sesid: ULong, szFilename: CValuesRef<*>?, szConnect: CValuesRef<*>?, pdbid: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetCreateDatabaseW(sesid, szFilename?.getPointer(this), szConnect?.getPointer(this), pdbid?.getPointer(this), grbit) }

fun JetCreateDatabase2A(sesid: ULong, szFilename: CPointer<*>?, cpgDatabaseSizeMax: UInt, pdbid: CPointer<*>?, grbit: UInt): Int = proc(procs, 31, "ESENT.dll", "JetCreateDatabase2A").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(sesid.toLong(), address(szFilename), cpgDatabaseSizeMax.toInt(), address(pdbid), grbit.toInt())

fun JetCreateDatabase2A(sesid: ULong, szFilename: CValuesRef<*>?, cpgDatabaseSizeMax: UInt, pdbid: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetCreateDatabase2A(sesid, szFilename?.getPointer(this), cpgDatabaseSizeMax, pdbid?.getPointer(this), grbit) }

fun JetCreateDatabase2W(sesid: ULong, szFilename: CPointer<*>?, cpgDatabaseSizeMax: UInt, pdbid: CPointer<*>?, grbit: UInt): Int = proc(procs, 32, "ESENT.dll", "JetCreateDatabase2W").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(sesid.toLong(), address(szFilename), cpgDatabaseSizeMax.toInt(), address(pdbid), grbit.toInt())

fun JetCreateDatabase2W(sesid: ULong, szFilename: CValuesRef<*>?, cpgDatabaseSizeMax: UInt, pdbid: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetCreateDatabase2W(sesid, szFilename?.getPointer(this), cpgDatabaseSizeMax, pdbid?.getPointer(this), grbit) }

fun JetAttachDatabaseA(sesid: ULong, szFilename: CPointer<*>?, grbit: UInt): Int = proc(procs, 33, "ESENT.dll", "JetAttachDatabaseA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(sesid.toLong(), address(szFilename), grbit.toInt())

fun JetAttachDatabaseA(sesid: ULong, szFilename: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetAttachDatabaseA(sesid, szFilename?.getPointer(this), grbit) }

fun JetAttachDatabaseW(sesid: ULong, szFilename: CPointer<*>?, grbit: UInt): Int = proc(procs, 34, "ESENT.dll", "JetAttachDatabaseW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(sesid.toLong(), address(szFilename), grbit.toInt())

fun JetAttachDatabaseW(sesid: ULong, szFilename: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetAttachDatabaseW(sesid, szFilename?.getPointer(this), grbit) }

fun JetAttachDatabase2A(sesid: ULong, szFilename: CPointer<*>?, cpgDatabaseSizeMax: UInt, grbit: UInt): Int = proc(procs, 35, "ESENT.dll", "JetAttachDatabase2A").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), address(szFilename), cpgDatabaseSizeMax.toInt(), grbit.toInt())

fun JetAttachDatabase2A(sesid: ULong, szFilename: CValuesRef<*>?, cpgDatabaseSizeMax: UInt, grbit: UInt): Int = memScoped { JetAttachDatabase2A(sesid, szFilename?.getPointer(this), cpgDatabaseSizeMax, grbit) }

fun JetAttachDatabase2W(sesid: ULong, szFilename: CPointer<*>?, cpgDatabaseSizeMax: UInt, grbit: UInt): Int = proc(procs, 36, "ESENT.dll", "JetAttachDatabase2W").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), address(szFilename), cpgDatabaseSizeMax.toInt(), grbit.toInt())

fun JetAttachDatabase2W(sesid: ULong, szFilename: CValuesRef<*>?, cpgDatabaseSizeMax: UInt, grbit: UInt): Int = memScoped { JetAttachDatabase2W(sesid, szFilename?.getPointer(this), cpgDatabaseSizeMax, grbit) }

fun JetDetachDatabaseA(sesid: ULong, szFilename: CPointer<*>?): Int = proc(procs, 37, "ESENT.dll", "JetDetachDatabaseA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(sesid.toLong(), address(szFilename))

fun JetDetachDatabaseA(sesid: ULong, szFilename: CValuesRef<*>?): Int = memScoped { JetDetachDatabaseA(sesid, szFilename?.getPointer(this)) }

fun JetDetachDatabaseW(sesid: ULong, szFilename: CPointer<*>?): Int = proc(procs, 38, "ESENT.dll", "JetDetachDatabaseW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(sesid.toLong(), address(szFilename))

fun JetDetachDatabaseW(sesid: ULong, szFilename: CValuesRef<*>?): Int = memScoped { JetDetachDatabaseW(sesid, szFilename?.getPointer(this)) }

fun JetDetachDatabase2A(sesid: ULong, szFilename: CPointer<*>?, grbit: UInt): Int = proc(procs, 39, "ESENT.dll", "JetDetachDatabase2A").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(sesid.toLong(), address(szFilename), grbit.toInt())

fun JetDetachDatabase2A(sesid: ULong, szFilename: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetDetachDatabase2A(sesid, szFilename?.getPointer(this), grbit) }

fun JetDetachDatabase2W(sesid: ULong, szFilename: CPointer<*>?, grbit: UInt): Int = proc(procs, 40, "ESENT.dll", "JetDetachDatabase2W").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(sesid.toLong(), address(szFilename), grbit.toInt())

fun JetDetachDatabase2W(sesid: ULong, szFilename: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetDetachDatabase2W(sesid, szFilename?.getPointer(this), grbit) }

fun JetGetObjectInfoA(sesid: ULong, dbid: UInt, objtyp: UInt, szContainerName: CPointer<*>?, szObjectName: CPointer<*>?, pvResult: CPointer<*>?, cbMax: UInt, InfoLevel: UInt): Int = proc(procs, 41, "ESENT.dll", "JetGetObjectInfoA").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), dbid.toInt(), objtyp.toInt(), address(szContainerName), address(szObjectName), address(pvResult), cbMax.toInt(), InfoLevel.toInt())

fun JetGetObjectInfoA(sesid: ULong, dbid: UInt, objtyp: UInt, szContainerName: CValuesRef<*>?, szObjectName: CValuesRef<*>?, pvResult: CValuesRef<*>?, cbMax: UInt, InfoLevel: UInt): Int = memScoped { JetGetObjectInfoA(sesid, dbid, objtyp, szContainerName?.getPointer(this), szObjectName?.getPointer(this), pvResult?.getPointer(this), cbMax, InfoLevel) }

fun JetGetObjectInfoW(sesid: ULong, dbid: UInt, objtyp: UInt, szContainerName: CPointer<*>?, szObjectName: CPointer<*>?, pvResult: CPointer<*>?, cbMax: UInt, InfoLevel: UInt): Int = proc(procs, 42, "ESENT.dll", "JetGetObjectInfoW").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), dbid.toInt(), objtyp.toInt(), address(szContainerName), address(szObjectName), address(pvResult), cbMax.toInt(), InfoLevel.toInt())

fun JetGetObjectInfoW(sesid: ULong, dbid: UInt, objtyp: UInt, szContainerName: CValuesRef<*>?, szObjectName: CValuesRef<*>?, pvResult: CValuesRef<*>?, cbMax: UInt, InfoLevel: UInt): Int = memScoped { JetGetObjectInfoW(sesid, dbid, objtyp, szContainerName?.getPointer(this), szObjectName?.getPointer(this), pvResult?.getPointer(this), cbMax, InfoLevel) }

fun JetGetTableInfoA(sesid: ULong, tableid: ULong, pvResult: CPointer<*>?, cbMax: UInt, InfoLevel: UInt): Int = proc(procs, 43, "ESENT.dll", "JetGetTableInfoA").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pvResult), cbMax.toInt(), InfoLevel.toInt())

fun JetGetTableInfoA(sesid: ULong, tableid: ULong, pvResult: CValuesRef<*>?, cbMax: UInt, InfoLevel: UInt): Int = memScoped { JetGetTableInfoA(sesid, tableid, pvResult?.getPointer(this), cbMax, InfoLevel) }

fun JetGetTableInfoW(sesid: ULong, tableid: ULong, pvResult: CPointer<*>?, cbMax: UInt, InfoLevel: UInt): Int = proc(procs, 44, "ESENT.dll", "JetGetTableInfoW").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pvResult), cbMax.toInt(), InfoLevel.toInt())

fun JetGetTableInfoW(sesid: ULong, tableid: ULong, pvResult: CValuesRef<*>?, cbMax: UInt, InfoLevel: UInt): Int = memScoped { JetGetTableInfoW(sesid, tableid, pvResult?.getPointer(this), cbMax, InfoLevel) }

fun JetCreateTableA(sesid: ULong, dbid: UInt, szTableName: CPointer<*>?, lPages: UInt, lDensity: UInt, ptableid: CPointer<*>?): Int = proc(procs, 45, "ESENT.dll", "JetCreateTableA").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(szTableName), lPages.toInt(), lDensity.toInt(), address(ptableid))

fun JetCreateTableA(sesid: ULong, dbid: UInt, szTableName: CValuesRef<*>?, lPages: UInt, lDensity: UInt, ptableid: CValuesRef<*>?): Int = memScoped { JetCreateTableA(sesid, dbid, szTableName?.getPointer(this), lPages, lDensity, ptableid?.getPointer(this)) }

fun JetCreateTableW(sesid: ULong, dbid: UInt, szTableName: CPointer<*>?, lPages: UInt, lDensity: UInt, ptableid: CPointer<*>?): Int = proc(procs, 46, "ESENT.dll", "JetCreateTableW").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(szTableName), lPages.toInt(), lDensity.toInt(), address(ptableid))

fun JetCreateTableW(sesid: ULong, dbid: UInt, szTableName: CValuesRef<*>?, lPages: UInt, lDensity: UInt, ptableid: CValuesRef<*>?): Int = memScoped { JetCreateTableW(sesid, dbid, szTableName?.getPointer(this), lPages, lDensity, ptableid?.getPointer(this)) }

fun JetCreateTableColumnIndexA(sesid: ULong, dbid: UInt, ptablecreate: CPointer<*>?): Int = proc(procs, 47, "ESENT.dll", "JetCreateTableColumnIndexA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(ptablecreate))

fun JetCreateTableColumnIndexA(sesid: ULong, dbid: UInt, ptablecreate: CValuesRef<*>?): Int = memScoped { JetCreateTableColumnIndexA(sesid, dbid, ptablecreate?.getPointer(this)) }

fun JetCreateTableColumnIndexW(sesid: ULong, dbid: UInt, ptablecreate: CPointer<*>?): Int = proc(procs, 48, "ESENT.dll", "JetCreateTableColumnIndexW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(ptablecreate))

fun JetCreateTableColumnIndexW(sesid: ULong, dbid: UInt, ptablecreate: CValuesRef<*>?): Int = memScoped { JetCreateTableColumnIndexW(sesid, dbid, ptablecreate?.getPointer(this)) }

fun JetCreateTableColumnIndex2A(sesid: ULong, dbid: UInt, ptablecreate: CPointer<*>?): Int = proc(procs, 49, "ESENT.dll", "JetCreateTableColumnIndex2A").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(ptablecreate))

fun JetCreateTableColumnIndex2A(sesid: ULong, dbid: UInt, ptablecreate: CValuesRef<*>?): Int = memScoped { JetCreateTableColumnIndex2A(sesid, dbid, ptablecreate?.getPointer(this)) }

fun JetCreateTableColumnIndex2W(sesid: ULong, dbid: UInt, ptablecreate: CPointer<*>?): Int = proc(procs, 50, "ESENT.dll", "JetCreateTableColumnIndex2W").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(ptablecreate))

fun JetCreateTableColumnIndex2W(sesid: ULong, dbid: UInt, ptablecreate: CValuesRef<*>?): Int = memScoped { JetCreateTableColumnIndex2W(sesid, dbid, ptablecreate?.getPointer(this)) }

fun JetCreateTableColumnIndex3A(sesid: ULong, dbid: UInt, ptablecreate: CPointer<*>?): Int = proc(procs, 51, "ESENT.dll", "JetCreateTableColumnIndex3A").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(ptablecreate))

fun JetCreateTableColumnIndex3A(sesid: ULong, dbid: UInt, ptablecreate: CValuesRef<*>?): Int = memScoped { JetCreateTableColumnIndex3A(sesid, dbid, ptablecreate?.getPointer(this)) }

fun JetCreateTableColumnIndex3W(sesid: ULong, dbid: UInt, ptablecreate: CPointer<*>?): Int = proc(procs, 52, "ESENT.dll", "JetCreateTableColumnIndex3W").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(ptablecreate))

fun JetCreateTableColumnIndex3W(sesid: ULong, dbid: UInt, ptablecreate: CValuesRef<*>?): Int = memScoped { JetCreateTableColumnIndex3W(sesid, dbid, ptablecreate?.getPointer(this)) }

fun JetCreateTableColumnIndex4A(sesid: ULong, dbid: UInt, ptablecreate: CPointer<*>?): Int = proc(procs, 53, "ESENT.dll", "JetCreateTableColumnIndex4A").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(ptablecreate))

fun JetCreateTableColumnIndex4A(sesid: ULong, dbid: UInt, ptablecreate: CValuesRef<*>?): Int = memScoped { JetCreateTableColumnIndex4A(sesid, dbid, ptablecreate?.getPointer(this)) }

fun JetCreateTableColumnIndex4W(sesid: ULong, dbid: UInt, ptablecreate: CPointer<*>?): Int = proc(procs, 54, "ESENT.dll", "JetCreateTableColumnIndex4W").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(ptablecreate))

fun JetCreateTableColumnIndex4W(sesid: ULong, dbid: UInt, ptablecreate: CValuesRef<*>?): Int = memScoped { JetCreateTableColumnIndex4W(sesid, dbid, ptablecreate?.getPointer(this)) }

fun JetDeleteTableA(sesid: ULong, dbid: UInt, szTableName: CPointer<*>?): Int = proc(procs, 55, "ESENT.dll", "JetDeleteTableA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(szTableName))

fun JetDeleteTableA(sesid: ULong, dbid: UInt, szTableName: CValuesRef<*>?): Int = memScoped { JetDeleteTableA(sesid, dbid, szTableName?.getPointer(this)) }

fun JetDeleteTableW(sesid: ULong, dbid: UInt, szTableName: CPointer<*>?): Int = proc(procs, 56, "ESENT.dll", "JetDeleteTableW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(szTableName))

fun JetDeleteTableW(sesid: ULong, dbid: UInt, szTableName: CValuesRef<*>?): Int = memScoped { JetDeleteTableW(sesid, dbid, szTableName?.getPointer(this)) }

fun JetRenameTableA(sesid: ULong, dbid: UInt, szName: CPointer<*>?, szNameNew: CPointer<*>?): Int = proc(procs, 57, "ESENT.dll", "JetRenameTableA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(szName), address(szNameNew))

fun JetRenameTableA(sesid: ULong, dbid: UInt, szName: CValuesRef<*>?, szNameNew: CValuesRef<*>?): Int = memScoped { JetRenameTableA(sesid, dbid, szName?.getPointer(this), szNameNew?.getPointer(this)) }

fun JetRenameTableW(sesid: ULong, dbid: UInt, szName: CPointer<*>?, szNameNew: CPointer<*>?): Int = proc(procs, 58, "ESENT.dll", "JetRenameTableW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(szName), address(szNameNew))

fun JetRenameTableW(sesid: ULong, dbid: UInt, szName: CValuesRef<*>?, szNameNew: CValuesRef<*>?): Int = memScoped { JetRenameTableW(sesid, dbid, szName?.getPointer(this), szNameNew?.getPointer(this)) }

fun JetGetTableColumnInfoA(sesid: ULong, tableid: ULong, szColumnName: CPointer<*>?, pvResult: CPointer<*>?, cbMax: UInt, InfoLevel: UInt): Int = proc(procs, 59, "ESENT.dll", "JetGetTableColumnInfoA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szColumnName), address(pvResult), cbMax.toInt(), InfoLevel.toInt())

fun JetGetTableColumnInfoA(sesid: ULong, tableid: ULong, szColumnName: CValuesRef<*>?, pvResult: CValuesRef<*>?, cbMax: UInt, InfoLevel: UInt): Int = memScoped { JetGetTableColumnInfoA(sesid, tableid, szColumnName?.getPointer(this), pvResult?.getPointer(this), cbMax, InfoLevel) }

fun JetGetTableColumnInfoW(sesid: ULong, tableid: ULong, szColumnName: CPointer<*>?, pvResult: CPointer<*>?, cbMax: UInt, InfoLevel: UInt): Int = proc(procs, 60, "ESENT.dll", "JetGetTableColumnInfoW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szColumnName), address(pvResult), cbMax.toInt(), InfoLevel.toInt())

fun JetGetTableColumnInfoW(sesid: ULong, tableid: ULong, szColumnName: CValuesRef<*>?, pvResult: CValuesRef<*>?, cbMax: UInt, InfoLevel: UInt): Int = memScoped { JetGetTableColumnInfoW(sesid, tableid, szColumnName?.getPointer(this), pvResult?.getPointer(this), cbMax, InfoLevel) }

fun JetGetColumnInfoA(sesid: ULong, dbid: UInt, szTableName: CPointer<*>?, pColumnNameOrId: CPointer<*>?, pvResult: CPointer<*>?, cbMax: UInt, InfoLevel: UInt): Int = proc(procs, 61, "ESENT.dll", "JetGetColumnInfoA").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(szTableName), address(pColumnNameOrId), address(pvResult), cbMax.toInt(), InfoLevel.toInt())

fun JetGetColumnInfoA(sesid: ULong, dbid: UInt, szTableName: CValuesRef<*>?, pColumnNameOrId: CValuesRef<*>?, pvResult: CValuesRef<*>?, cbMax: UInt, InfoLevel: UInt): Int = memScoped { JetGetColumnInfoA(sesid, dbid, szTableName?.getPointer(this), pColumnNameOrId?.getPointer(this), pvResult?.getPointer(this), cbMax, InfoLevel) }

fun JetGetColumnInfoW(sesid: ULong, dbid: UInt, szTableName: CPointer<*>?, pwColumnNameOrId: CPointer<*>?, pvResult: CPointer<*>?, cbMax: UInt, InfoLevel: UInt): Int = proc(procs, 62, "ESENT.dll", "JetGetColumnInfoW").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(szTableName), address(pwColumnNameOrId), address(pvResult), cbMax.toInt(), InfoLevel.toInt())

fun JetGetColumnInfoW(sesid: ULong, dbid: UInt, szTableName: CValuesRef<*>?, pwColumnNameOrId: CValuesRef<*>?, pvResult: CValuesRef<*>?, cbMax: UInt, InfoLevel: UInt): Int = memScoped { JetGetColumnInfoW(sesid, dbid, szTableName?.getPointer(this), pwColumnNameOrId?.getPointer(this), pvResult?.getPointer(this), cbMax, InfoLevel) }

fun JetAddColumnA(sesid: ULong, tableid: ULong, szColumnName: CPointer<*>?, pcolumndef: CPointer<*>?, pvDefault: CPointer<*>?, cbDefault: UInt, pcolumnid: CPointer<*>?): Int = proc(procs, 63, "ESENT.dll", "JetAddColumnA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szColumnName), address(pcolumndef), address(pvDefault), cbDefault.toInt(), address(pcolumnid))

fun JetAddColumnA(sesid: ULong, tableid: ULong, szColumnName: CValuesRef<*>?, pcolumndef: CValuesRef<*>?, pvDefault: CValuesRef<*>?, cbDefault: UInt, pcolumnid: CValuesRef<*>?): Int = memScoped { JetAddColumnA(sesid, tableid, szColumnName?.getPointer(this), pcolumndef?.getPointer(this), pvDefault?.getPointer(this), cbDefault, pcolumnid?.getPointer(this)) }

fun JetAddColumnW(sesid: ULong, tableid: ULong, szColumnName: CPointer<*>?, pcolumndef: CPointer<*>?, pvDefault: CPointer<*>?, cbDefault: UInt, pcolumnid: CPointer<*>?): Int = proc(procs, 64, "ESENT.dll", "JetAddColumnW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szColumnName), address(pcolumndef), address(pvDefault), cbDefault.toInt(), address(pcolumnid))

fun JetAddColumnW(sesid: ULong, tableid: ULong, szColumnName: CValuesRef<*>?, pcolumndef: CValuesRef<*>?, pvDefault: CValuesRef<*>?, cbDefault: UInt, pcolumnid: CValuesRef<*>?): Int = memScoped { JetAddColumnW(sesid, tableid, szColumnName?.getPointer(this), pcolumndef?.getPointer(this), pvDefault?.getPointer(this), cbDefault, pcolumnid?.getPointer(this)) }

fun JetDeleteColumnA(sesid: ULong, tableid: ULong, szColumnName: CPointer<*>?): Int = proc(procs, 65, "ESENT.dll", "JetDeleteColumnA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szColumnName))

fun JetDeleteColumnA(sesid: ULong, tableid: ULong, szColumnName: CValuesRef<*>?): Int = memScoped { JetDeleteColumnA(sesid, tableid, szColumnName?.getPointer(this)) }

fun JetDeleteColumnW(sesid: ULong, tableid: ULong, szColumnName: CPointer<*>?): Int = proc(procs, 66, "ESENT.dll", "JetDeleteColumnW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szColumnName))

fun JetDeleteColumnW(sesid: ULong, tableid: ULong, szColumnName: CValuesRef<*>?): Int = memScoped { JetDeleteColumnW(sesid, tableid, szColumnName?.getPointer(this)) }

fun JetDeleteColumn2A(sesid: ULong, tableid: ULong, szColumnName: CPointer<*>?, grbit: UInt): Int = proc(procs, 67, "ESENT.dll", "JetDeleteColumn2A").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szColumnName), grbit.toInt())

fun JetDeleteColumn2A(sesid: ULong, tableid: ULong, szColumnName: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetDeleteColumn2A(sesid, tableid, szColumnName?.getPointer(this), grbit) }

fun JetDeleteColumn2W(sesid: ULong, tableid: ULong, szColumnName: CPointer<*>?, grbit: UInt): Int = proc(procs, 68, "ESENT.dll", "JetDeleteColumn2W").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szColumnName), grbit.toInt())

fun JetDeleteColumn2W(sesid: ULong, tableid: ULong, szColumnName: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetDeleteColumn2W(sesid, tableid, szColumnName?.getPointer(this), grbit) }

fun JetRenameColumnA(sesid: ULong, tableid: ULong, szName: CPointer<*>?, szNameNew: CPointer<*>?, grbit: UInt): Int = proc(procs, 69, "ESENT.dll", "JetRenameColumnA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szName), address(szNameNew), grbit.toInt())

fun JetRenameColumnA(sesid: ULong, tableid: ULong, szName: CValuesRef<*>?, szNameNew: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetRenameColumnA(sesid, tableid, szName?.getPointer(this), szNameNew?.getPointer(this), grbit) }

fun JetRenameColumnW(sesid: ULong, tableid: ULong, szName: CPointer<*>?, szNameNew: CPointer<*>?, grbit: UInt): Int = proc(procs, 70, "ESENT.dll", "JetRenameColumnW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szName), address(szNameNew), grbit.toInt())

fun JetRenameColumnW(sesid: ULong, tableid: ULong, szName: CValuesRef<*>?, szNameNew: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetRenameColumnW(sesid, tableid, szName?.getPointer(this), szNameNew?.getPointer(this), grbit) }

fun JetSetColumnDefaultValueA(sesid: ULong, dbid: UInt, szTableName: CPointer<*>?, szColumnName: CPointer<*>?, pvData: CPointer<*>?, cbData: UInt, grbit: UInt): Int = proc(procs, 71, "ESENT.dll", "JetSetColumnDefaultValueA").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(szTableName), address(szColumnName), address(pvData), cbData.toInt(), grbit.toInt())

fun JetSetColumnDefaultValueA(sesid: ULong, dbid: UInt, szTableName: CValuesRef<*>?, szColumnName: CValuesRef<*>?, pvData: CValuesRef<*>?, cbData: UInt, grbit: UInt): Int = memScoped { JetSetColumnDefaultValueA(sesid, dbid, szTableName?.getPointer(this), szColumnName?.getPointer(this), pvData?.getPointer(this), cbData, grbit) }

fun JetSetColumnDefaultValueW(sesid: ULong, dbid: UInt, szTableName: CPointer<*>?, szColumnName: CPointer<*>?, pvData: CPointer<*>?, cbData: UInt, grbit: UInt): Int = proc(procs, 72, "ESENT.dll", "JetSetColumnDefaultValueW").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(szTableName), address(szColumnName), address(pvData), cbData.toInt(), grbit.toInt())

fun JetSetColumnDefaultValueW(sesid: ULong, dbid: UInt, szTableName: CValuesRef<*>?, szColumnName: CValuesRef<*>?, pvData: CValuesRef<*>?, cbData: UInt, grbit: UInt): Int = memScoped { JetSetColumnDefaultValueW(sesid, dbid, szTableName?.getPointer(this), szColumnName?.getPointer(this), pvData?.getPointer(this), cbData, grbit) }

fun JetGetTableIndexInfoA(sesid: ULong, tableid: ULong, szIndexName: CPointer<*>?, pvResult: CPointer<*>?, cbResult: UInt, InfoLevel: UInt): Int = proc(procs, 73, "ESENT.dll", "JetGetTableIndexInfoA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szIndexName), address(pvResult), cbResult.toInt(), InfoLevel.toInt())

fun JetGetTableIndexInfoA(sesid: ULong, tableid: ULong, szIndexName: CValuesRef<*>?, pvResult: CValuesRef<*>?, cbResult: UInt, InfoLevel: UInt): Int = memScoped { JetGetTableIndexInfoA(sesid, tableid, szIndexName?.getPointer(this), pvResult?.getPointer(this), cbResult, InfoLevel) }

fun JetGetTableIndexInfoW(sesid: ULong, tableid: ULong, szIndexName: CPointer<*>?, pvResult: CPointer<*>?, cbResult: UInt, InfoLevel: UInt): Int = proc(procs, 74, "ESENT.dll", "JetGetTableIndexInfoW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szIndexName), address(pvResult), cbResult.toInt(), InfoLevel.toInt())

fun JetGetTableIndexInfoW(sesid: ULong, tableid: ULong, szIndexName: CValuesRef<*>?, pvResult: CValuesRef<*>?, cbResult: UInt, InfoLevel: UInt): Int = memScoped { JetGetTableIndexInfoW(sesid, tableid, szIndexName?.getPointer(this), pvResult?.getPointer(this), cbResult, InfoLevel) }

fun JetGetIndexInfoA(sesid: ULong, dbid: UInt, szTableName: CPointer<*>?, szIndexName: CPointer<*>?, pvResult: CPointer<*>?, cbResult: UInt, InfoLevel: UInt): Int = proc(procs, 75, "ESENT.dll", "JetGetIndexInfoA").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(szTableName), address(szIndexName), address(pvResult), cbResult.toInt(), InfoLevel.toInt())

fun JetGetIndexInfoA(sesid: ULong, dbid: UInt, szTableName: CValuesRef<*>?, szIndexName: CValuesRef<*>?, pvResult: CValuesRef<*>?, cbResult: UInt, InfoLevel: UInt): Int = memScoped { JetGetIndexInfoA(sesid, dbid, szTableName?.getPointer(this), szIndexName?.getPointer(this), pvResult?.getPointer(this), cbResult, InfoLevel) }

fun JetGetIndexInfoW(sesid: ULong, dbid: UInt, szTableName: CPointer<*>?, szIndexName: CPointer<*>?, pvResult: CPointer<*>?, cbResult: UInt, InfoLevel: UInt): Int = proc(procs, 76, "ESENT.dll", "JetGetIndexInfoW").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(szTableName), address(szIndexName), address(pvResult), cbResult.toInt(), InfoLevel.toInt())

fun JetGetIndexInfoW(sesid: ULong, dbid: UInt, szTableName: CValuesRef<*>?, szIndexName: CValuesRef<*>?, pvResult: CValuesRef<*>?, cbResult: UInt, InfoLevel: UInt): Int = memScoped { JetGetIndexInfoW(sesid, dbid, szTableName?.getPointer(this), szIndexName?.getPointer(this), pvResult?.getPointer(this), cbResult, InfoLevel) }

fun JetCreateIndexA(sesid: ULong, tableid: ULong, szIndexName: CPointer<*>?, grbit: UInt, szKey: CPointer<*>?, cbKey: UInt, lDensity: UInt): Int = proc(procs, 77, "ESENT.dll", "JetCreateIndexA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szIndexName), grbit.toInt(), address(szKey), cbKey.toInt(), lDensity.toInt())

fun JetCreateIndexA(sesid: ULong, tableid: ULong, szIndexName: CValuesRef<*>?, grbit: UInt, szKey: CValuesRef<*>?, cbKey: UInt, lDensity: UInt): Int = memScoped { JetCreateIndexA(sesid, tableid, szIndexName?.getPointer(this), grbit, szKey?.getPointer(this), cbKey, lDensity) }

fun JetCreateIndexW(sesid: ULong, tableid: ULong, szIndexName: CPointer<*>?, grbit: UInt, szKey: CPointer<*>?, cbKey: UInt, lDensity: UInt): Int = proc(procs, 78, "ESENT.dll", "JetCreateIndexW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szIndexName), grbit.toInt(), address(szKey), cbKey.toInt(), lDensity.toInt())

fun JetCreateIndexW(sesid: ULong, tableid: ULong, szIndexName: CValuesRef<*>?, grbit: UInt, szKey: CValuesRef<*>?, cbKey: UInt, lDensity: UInt): Int = memScoped { JetCreateIndexW(sesid, tableid, szIndexName?.getPointer(this), grbit, szKey?.getPointer(this), cbKey, lDensity) }

fun JetCreateIndex2A(sesid: ULong, tableid: ULong, pindexcreate: CPointer<*>?, cIndexCreate: UInt): Int = proc(procs, 79, "ESENT.dll", "JetCreateIndex2A").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pindexcreate), cIndexCreate.toInt())

fun JetCreateIndex2A(sesid: ULong, tableid: ULong, pindexcreate: CValuesRef<*>?, cIndexCreate: UInt): Int = memScoped { JetCreateIndex2A(sesid, tableid, pindexcreate?.getPointer(this), cIndexCreate) }

fun JetCreateIndex2W(sesid: ULong, tableid: ULong, pindexcreate: CPointer<*>?, cIndexCreate: UInt): Int = proc(procs, 80, "ESENT.dll", "JetCreateIndex2W").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pindexcreate), cIndexCreate.toInt())

fun JetCreateIndex2W(sesid: ULong, tableid: ULong, pindexcreate: CValuesRef<*>?, cIndexCreate: UInt): Int = memScoped { JetCreateIndex2W(sesid, tableid, pindexcreate?.getPointer(this), cIndexCreate) }

fun JetCreateIndex3A(sesid: ULong, tableid: ULong, pindexcreate: CPointer<*>?, cIndexCreate: UInt): Int = proc(procs, 81, "ESENT.dll", "JetCreateIndex3A").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pindexcreate), cIndexCreate.toInt())

fun JetCreateIndex3A(sesid: ULong, tableid: ULong, pindexcreate: CValuesRef<*>?, cIndexCreate: UInt): Int = memScoped { JetCreateIndex3A(sesid, tableid, pindexcreate?.getPointer(this), cIndexCreate) }

fun JetCreateIndex3W(sesid: ULong, tableid: ULong, pindexcreate: CPointer<*>?, cIndexCreate: UInt): Int = proc(procs, 82, "ESENT.dll", "JetCreateIndex3W").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pindexcreate), cIndexCreate.toInt())

fun JetCreateIndex3W(sesid: ULong, tableid: ULong, pindexcreate: CValuesRef<*>?, cIndexCreate: UInt): Int = memScoped { JetCreateIndex3W(sesid, tableid, pindexcreate?.getPointer(this), cIndexCreate) }

fun JetCreateIndex4A(sesid: ULong, tableid: ULong, pindexcreate: CPointer<*>?, cIndexCreate: UInt): Int = proc(procs, 83, "ESENT.dll", "JetCreateIndex4A").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pindexcreate), cIndexCreate.toInt())

fun JetCreateIndex4A(sesid: ULong, tableid: ULong, pindexcreate: CValuesRef<*>?, cIndexCreate: UInt): Int = memScoped { JetCreateIndex4A(sesid, tableid, pindexcreate?.getPointer(this), cIndexCreate) }

fun JetCreateIndex4W(sesid: ULong, tableid: ULong, pindexcreate: CPointer<*>?, cIndexCreate: UInt): Int = proc(procs, 84, "ESENT.dll", "JetCreateIndex4W").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pindexcreate), cIndexCreate.toInt())

fun JetCreateIndex4W(sesid: ULong, tableid: ULong, pindexcreate: CValuesRef<*>?, cIndexCreate: UInt): Int = memScoped { JetCreateIndex4W(sesid, tableid, pindexcreate?.getPointer(this), cIndexCreate) }

fun JetDeleteIndexA(sesid: ULong, tableid: ULong, szIndexName: CPointer<*>?): Int = proc(procs, 85, "ESENT.dll", "JetDeleteIndexA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szIndexName))

fun JetDeleteIndexA(sesid: ULong, tableid: ULong, szIndexName: CValuesRef<*>?): Int = memScoped { JetDeleteIndexA(sesid, tableid, szIndexName?.getPointer(this)) }

fun JetDeleteIndexW(sesid: ULong, tableid: ULong, szIndexName: CPointer<*>?): Int = proc(procs, 86, "ESENT.dll", "JetDeleteIndexW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szIndexName))

fun JetDeleteIndexW(sesid: ULong, tableid: ULong, szIndexName: CValuesRef<*>?): Int = memScoped { JetDeleteIndexW(sesid, tableid, szIndexName?.getPointer(this)) }

fun JetBeginTransaction(sesid: ULong): Int = proc(procs, 87, "ESENT.dll", "JetBeginTransaction").toCPointer<CFunction<(Long) -> Int>>()!!(sesid.toLong())

fun JetBeginTransaction2(sesid: ULong, grbit: UInt): Int = proc(procs, 88, "ESENT.dll", "JetBeginTransaction2").toCPointer<CFunction<(Long, Int) -> Int>>()!!(sesid.toLong(), grbit.toInt())

fun JetBeginTransaction3(sesid: ULong, trxid: Long, grbit: UInt): Int = proc(procs, 89, "ESENT.dll", "JetBeginTransaction3").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(sesid.toLong(), trxid, grbit.toInt())

fun JetCommitTransaction(sesid: ULong, grbit: UInt): Int = proc(procs, 90, "ESENT.dll", "JetCommitTransaction").toCPointer<CFunction<(Long, Int) -> Int>>()!!(sesid.toLong(), grbit.toInt())

fun JetCommitTransaction2(sesid: ULong, grbit: UInt, cmsecDurableCommit: UInt, pCommitId: CPointer<*>?): Int = proc(procs, 91, "ESENT.dll", "JetCommitTransaction2").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(sesid.toLong(), grbit.toInt(), cmsecDurableCommit.toInt(), address(pCommitId))

fun JetCommitTransaction2(sesid: ULong, grbit: UInt, cmsecDurableCommit: UInt, pCommitId: CValuesRef<*>?): Int = memScoped { JetCommitTransaction2(sesid, grbit, cmsecDurableCommit, pCommitId?.getPointer(this)) }

fun JetRollback(sesid: ULong, grbit: UInt): Int = proc(procs, 92, "ESENT.dll", "JetRollback").toCPointer<CFunction<(Long, Int) -> Int>>()!!(sesid.toLong(), grbit.toInt())

fun JetGetDatabaseInfoA(sesid: ULong, dbid: UInt, pvResult: CPointer<*>?, cbMax: UInt, InfoLevel: UInt): Int = proc(procs, 93, "ESENT.dll", "JetGetDatabaseInfoA").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(pvResult), cbMax.toInt(), InfoLevel.toInt())

fun JetGetDatabaseInfoA(sesid: ULong, dbid: UInt, pvResult: CValuesRef<*>?, cbMax: UInt, InfoLevel: UInt): Int = memScoped { JetGetDatabaseInfoA(sesid, dbid, pvResult?.getPointer(this), cbMax, InfoLevel) }

fun JetGetDatabaseInfoW(sesid: ULong, dbid: UInt, pvResult: CPointer<*>?, cbMax: UInt, InfoLevel: UInt): Int = proc(procs, 94, "ESENT.dll", "JetGetDatabaseInfoW").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(pvResult), cbMax.toInt(), InfoLevel.toInt())

fun JetGetDatabaseInfoW(sesid: ULong, dbid: UInt, pvResult: CValuesRef<*>?, cbMax: UInt, InfoLevel: UInt): Int = memScoped { JetGetDatabaseInfoW(sesid, dbid, pvResult?.getPointer(this), cbMax, InfoLevel) }

fun JetGetDatabaseFileInfoA(szDatabaseName: CPointer<*>?, pvResult: CPointer<*>?, cbMax: UInt, InfoLevel: UInt): Int = proc(procs, 95, "ESENT.dll", "JetGetDatabaseFileInfoA").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(szDatabaseName), address(pvResult), cbMax.toInt(), InfoLevel.toInt())

fun JetGetDatabaseFileInfoA(szDatabaseName: CValuesRef<*>?, pvResult: CValuesRef<*>?, cbMax: UInt, InfoLevel: UInt): Int = memScoped { JetGetDatabaseFileInfoA(szDatabaseName?.getPointer(this), pvResult?.getPointer(this), cbMax, InfoLevel) }

fun JetGetDatabaseFileInfoW(szDatabaseName: CPointer<*>?, pvResult: CPointer<*>?, cbMax: UInt, InfoLevel: UInt): Int = proc(procs, 96, "ESENT.dll", "JetGetDatabaseFileInfoW").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(szDatabaseName), address(pvResult), cbMax.toInt(), InfoLevel.toInt())

fun JetGetDatabaseFileInfoW(szDatabaseName: CValuesRef<*>?, pvResult: CValuesRef<*>?, cbMax: UInt, InfoLevel: UInt): Int = memScoped { JetGetDatabaseFileInfoW(szDatabaseName?.getPointer(this), pvResult?.getPointer(this), cbMax, InfoLevel) }

fun JetOpenDatabaseA(sesid: ULong, szFilename: CPointer<*>?, szConnect: CPointer<*>?, pdbid: CPointer<*>?, grbit: UInt): Int = proc(procs, 97, "ESENT.dll", "JetOpenDatabaseA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), address(szFilename), address(szConnect), address(pdbid), grbit.toInt())

fun JetOpenDatabaseA(sesid: ULong, szFilename: CValuesRef<*>?, szConnect: CValuesRef<*>?, pdbid: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetOpenDatabaseA(sesid, szFilename?.getPointer(this), szConnect?.getPointer(this), pdbid?.getPointer(this), grbit) }

fun JetOpenDatabaseW(sesid: ULong, szFilename: CPointer<*>?, szConnect: CPointer<*>?, pdbid: CPointer<*>?, grbit: UInt): Int = proc(procs, 98, "ESENT.dll", "JetOpenDatabaseW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), address(szFilename), address(szConnect), address(pdbid), grbit.toInt())

fun JetOpenDatabaseW(sesid: ULong, szFilename: CValuesRef<*>?, szConnect: CValuesRef<*>?, pdbid: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetOpenDatabaseW(sesid, szFilename?.getPointer(this), szConnect?.getPointer(this), pdbid?.getPointer(this), grbit) }

fun JetCloseDatabase(sesid: ULong, dbid: UInt, grbit: UInt): Int = proc(procs, 99, "ESENT.dll", "JetCloseDatabase").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(sesid.toLong(), dbid.toInt(), grbit.toInt())

fun JetOpenTableA(sesid: ULong, dbid: UInt, szTableName: CPointer<*>?, pvParameters: CPointer<*>?, cbParameters: UInt, grbit: UInt, ptableid: CPointer<*>?): Int = proc(procs, 100, "ESENT.dll", "JetOpenTableA").toCPointer<CFunction<(Long, Int, Long, Long, Int, Int, Long) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(szTableName), address(pvParameters), cbParameters.toInt(), grbit.toInt(), address(ptableid))

fun JetOpenTableA(sesid: ULong, dbid: UInt, szTableName: CValuesRef<*>?, pvParameters: CValuesRef<*>?, cbParameters: UInt, grbit: UInt, ptableid: CValuesRef<*>?): Int = memScoped { JetOpenTableA(sesid, dbid, szTableName?.getPointer(this), pvParameters?.getPointer(this), cbParameters, grbit, ptableid?.getPointer(this)) }

fun JetOpenTableW(sesid: ULong, dbid: UInt, szTableName: CPointer<*>?, pvParameters: CPointer<*>?, cbParameters: UInt, grbit: UInt, ptableid: CPointer<*>?): Int = proc(procs, 101, "ESENT.dll", "JetOpenTableW").toCPointer<CFunction<(Long, Int, Long, Long, Int, Int, Long) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(szTableName), address(pvParameters), cbParameters.toInt(), grbit.toInt(), address(ptableid))

fun JetOpenTableW(sesid: ULong, dbid: UInt, szTableName: CValuesRef<*>?, pvParameters: CValuesRef<*>?, cbParameters: UInt, grbit: UInt, ptableid: CValuesRef<*>?): Int = memScoped { JetOpenTableW(sesid, dbid, szTableName?.getPointer(this), pvParameters?.getPointer(this), cbParameters, grbit, ptableid?.getPointer(this)) }

fun JetSetTableSequential(sesid: ULong, tableid: ULong, grbit: UInt): Int = proc(procs, 102, "ESENT.dll", "JetSetTableSequential").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), grbit.toInt())

fun JetResetTableSequential(sesid: ULong, tableid: ULong, grbit: UInt): Int = proc(procs, 103, "ESENT.dll", "JetResetTableSequential").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), grbit.toInt())

fun JetCloseTable(sesid: ULong, tableid: ULong): Int = proc(procs, 104, "ESENT.dll", "JetCloseTable").toCPointer<CFunction<(Long, Long) -> Int>>()!!(sesid.toLong(), tableid.toLong())

fun JetDelete(sesid: ULong, tableid: ULong): Int = proc(procs, 105, "ESENT.dll", "JetDelete").toCPointer<CFunction<(Long, Long) -> Int>>()!!(sesid.toLong(), tableid.toLong())

fun JetUpdate(sesid: ULong, tableid: ULong, pvBookmark: CPointer<*>?, cbBookmark: UInt, pcbActual: CPointer<*>?): Int = proc(procs, 106, "ESENT.dll", "JetUpdate").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pvBookmark), cbBookmark.toInt(), address(pcbActual))

fun JetUpdate(sesid: ULong, tableid: ULong, pvBookmark: CValuesRef<*>?, cbBookmark: UInt, pcbActual: CValuesRef<*>?): Int = memScoped { JetUpdate(sesid, tableid, pvBookmark?.getPointer(this), cbBookmark, pcbActual?.getPointer(this)) }

fun JetUpdate2(sesid: ULong, tableid: ULong, pvBookmark: CPointer<*>?, cbBookmark: UInt, pcbActual: CPointer<*>?, grbit: UInt): Int = proc(procs, 107, "ESENT.dll", "JetUpdate2").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pvBookmark), cbBookmark.toInt(), address(pcbActual), grbit.toInt())

fun JetUpdate2(sesid: ULong, tableid: ULong, pvBookmark: CValuesRef<*>?, cbBookmark: UInt, pcbActual: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetUpdate2(sesid, tableid, pvBookmark?.getPointer(this), cbBookmark, pcbActual?.getPointer(this), grbit) }

fun JetEscrowUpdate(sesid: ULong, tableid: ULong, columnid: UInt, pv: CPointer<*>?, cbMax: UInt, pvOld: CPointer<*>?, cbOldMax: UInt, pcbOldActual: CPointer<*>?, grbit: UInt): Int = proc(procs, 108, "ESENT.dll", "JetEscrowUpdate").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), columnid.toInt(), address(pv), cbMax.toInt(), address(pvOld), cbOldMax.toInt(), address(pcbOldActual), grbit.toInt())

fun JetEscrowUpdate(sesid: ULong, tableid: ULong, columnid: UInt, pv: CValuesRef<*>?, cbMax: UInt, pvOld: CValuesRef<*>?, cbOldMax: UInt, pcbOldActual: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetEscrowUpdate(sesid, tableid, columnid, pv?.getPointer(this), cbMax, pvOld?.getPointer(this), cbOldMax, pcbOldActual?.getPointer(this), grbit) }

fun JetRetrieveColumn(sesid: ULong, tableid: ULong, columnid: UInt, pvData: CPointer<*>?, cbData: UInt, pcbActual: CPointer<*>?, grbit: UInt, pretinfo: CPointer<*>?): Int = proc(procs, 109, "ESENT.dll", "JetRetrieveColumn").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(sesid.toLong(), tableid.toLong(), columnid.toInt(), address(pvData), cbData.toInt(), address(pcbActual), grbit.toInt(), address(pretinfo))

fun JetRetrieveColumn(sesid: ULong, tableid: ULong, columnid: UInt, pvData: CValuesRef<*>?, cbData: UInt, pcbActual: CValuesRef<*>?, grbit: UInt, pretinfo: CValuesRef<*>?): Int = memScoped { JetRetrieveColumn(sesid, tableid, columnid, pvData?.getPointer(this), cbData, pcbActual?.getPointer(this), grbit, pretinfo?.getPointer(this)) }

fun JetRetrieveColumns(sesid: ULong, tableid: ULong, pretrievecolumn: CPointer<*>?, cretrievecolumn: UInt): Int = proc(procs, 110, "ESENT.dll", "JetRetrieveColumns").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pretrievecolumn), cretrievecolumn.toInt())

fun JetRetrieveColumns(sesid: ULong, tableid: ULong, pretrievecolumn: CValuesRef<*>?, cretrievecolumn: UInt): Int = memScoped { JetRetrieveColumns(sesid, tableid, pretrievecolumn?.getPointer(this), cretrievecolumn) }

fun JetEnumerateColumns(sesid: ULong, tableid: ULong, cEnumColumnId: UInt, rgEnumColumnId: CPointer<*>?, pcEnumColumn: CPointer<*>?, prgEnumColumn: CPointer<*>?, pfnRealloc: CPointer<*>?, pvReallocContext: CPointer<*>?, cbDataMost: UInt, grbit: UInt): Int = proc(procs, 111, "ESENT.dll", "JetEnumerateColumns").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), cEnumColumnId.toInt(), address(rgEnumColumnId), address(pcEnumColumn), address(prgEnumColumn), address(pfnRealloc), address(pvReallocContext), cbDataMost.toInt(), grbit.toInt())

fun JetEnumerateColumns(sesid: ULong, tableid: ULong, cEnumColumnId: UInt, rgEnumColumnId: CValuesRef<*>?, pcEnumColumn: CValuesRef<*>?, prgEnumColumn: CValuesRef<*>?, pfnRealloc: CValuesRef<*>?, pvReallocContext: CValuesRef<*>?, cbDataMost: UInt, grbit: UInt): Int = memScoped { JetEnumerateColumns(sesid, tableid, cEnumColumnId, rgEnumColumnId?.getPointer(this), pcEnumColumn?.getPointer(this), prgEnumColumn?.getPointer(this), pfnRealloc?.getPointer(this), pvReallocContext?.getPointer(this), cbDataMost, grbit) }

fun JetGetRecordSize(sesid: ULong, tableid: ULong, precsize: CPointer<*>?, grbit: UInt): Int = proc(procs, 112, "ESENT.dll", "JetGetRecordSize").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(precsize), grbit.toInt())

fun JetGetRecordSize(sesid: ULong, tableid: ULong, precsize: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetGetRecordSize(sesid, tableid, precsize?.getPointer(this), grbit) }

fun JetGetRecordSize2(sesid: ULong, tableid: ULong, precsize: CPointer<*>?, grbit: UInt): Int = proc(procs, 113, "ESENT.dll", "JetGetRecordSize2").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(precsize), grbit.toInt())

fun JetGetRecordSize2(sesid: ULong, tableid: ULong, precsize: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetGetRecordSize2(sesid, tableid, precsize?.getPointer(this), grbit) }

fun JetSetColumn(sesid: ULong, tableid: ULong, columnid: UInt, pvData: CPointer<*>?, cbData: UInt, grbit: UInt, psetinfo: CPointer<*>?): Int = proc(procs, 114, "ESENT.dll", "JetSetColumn").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long) -> Int>>()!!(sesid.toLong(), tableid.toLong(), columnid.toInt(), address(pvData), cbData.toInt(), grbit.toInt(), address(psetinfo))

fun JetSetColumn(sesid: ULong, tableid: ULong, columnid: UInt, pvData: CValuesRef<*>?, cbData: UInt, grbit: UInt, psetinfo: CValuesRef<*>?): Int = memScoped { JetSetColumn(sesid, tableid, columnid, pvData?.getPointer(this), cbData, grbit, psetinfo?.getPointer(this)) }

fun JetSetColumns(sesid: ULong, tableid: ULong, psetcolumn: CPointer<*>?, csetcolumn: UInt): Int = proc(procs, 115, "ESENT.dll", "JetSetColumns").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(psetcolumn), csetcolumn.toInt())

fun JetSetColumns(sesid: ULong, tableid: ULong, psetcolumn: CValuesRef<*>?, csetcolumn: UInt): Int = memScoped { JetSetColumns(sesid, tableid, psetcolumn?.getPointer(this), csetcolumn) }

fun JetPrepareUpdate(sesid: ULong, tableid: ULong, prep: UInt): Int = proc(procs, 116, "ESENT.dll", "JetPrepareUpdate").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), prep.toInt())

fun JetGetRecordPosition(sesid: ULong, tableid: ULong, precpos: CPointer<*>?, cbRecpos: UInt): Int = proc(procs, 117, "ESENT.dll", "JetGetRecordPosition").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(precpos), cbRecpos.toInt())

fun JetGetRecordPosition(sesid: ULong, tableid: ULong, precpos: CValuesRef<*>?, cbRecpos: UInt): Int = memScoped { JetGetRecordPosition(sesid, tableid, precpos?.getPointer(this), cbRecpos) }

fun JetGotoPosition(sesid: ULong, tableid: ULong, precpos: CPointer<*>?): Int = proc(procs, 118, "ESENT.dll", "JetGotoPosition").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(precpos))

fun JetGotoPosition(sesid: ULong, tableid: ULong, precpos: CValuesRef<*>?): Int = memScoped { JetGotoPosition(sesid, tableid, precpos?.getPointer(this)) }

fun JetGetCursorInfo(sesid: ULong, tableid: ULong, pvResult: CPointer<*>?, cbMax: UInt, InfoLevel: UInt): Int = proc(procs, 119, "ESENT.dll", "JetGetCursorInfo").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pvResult), cbMax.toInt(), InfoLevel.toInt())

fun JetGetCursorInfo(sesid: ULong, tableid: ULong, pvResult: CValuesRef<*>?, cbMax: UInt, InfoLevel: UInt): Int = memScoped { JetGetCursorInfo(sesid, tableid, pvResult?.getPointer(this), cbMax, InfoLevel) }

fun JetDupCursor(sesid: ULong, tableid: ULong, ptableid: CPointer<*>?, grbit: UInt): Int = proc(procs, 120, "ESENT.dll", "JetDupCursor").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(ptableid), grbit.toInt())

fun JetDupCursor(sesid: ULong, tableid: ULong, ptableid: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetDupCursor(sesid, tableid, ptableid?.getPointer(this), grbit) }

fun JetGetCurrentIndexA(sesid: ULong, tableid: ULong, szIndexName: CPointer<*>?, cbIndexName: UInt): Int = proc(procs, 121, "ESENT.dll", "JetGetCurrentIndexA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szIndexName), cbIndexName.toInt())

fun JetGetCurrentIndexA(sesid: ULong, tableid: ULong, szIndexName: CValuesRef<*>?, cbIndexName: UInt): Int = memScoped { JetGetCurrentIndexA(sesid, tableid, szIndexName?.getPointer(this), cbIndexName) }

fun JetGetCurrentIndexW(sesid: ULong, tableid: ULong, szIndexName: CPointer<*>?, cbIndexName: UInt): Int = proc(procs, 122, "ESENT.dll", "JetGetCurrentIndexW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szIndexName), cbIndexName.toInt())

fun JetGetCurrentIndexW(sesid: ULong, tableid: ULong, szIndexName: CValuesRef<*>?, cbIndexName: UInt): Int = memScoped { JetGetCurrentIndexW(sesid, tableid, szIndexName?.getPointer(this), cbIndexName) }

fun JetSetCurrentIndexA(sesid: ULong, tableid: ULong, szIndexName: CPointer<*>?): Int = proc(procs, 123, "ESENT.dll", "JetSetCurrentIndexA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szIndexName))

fun JetSetCurrentIndexA(sesid: ULong, tableid: ULong, szIndexName: CValuesRef<*>?): Int = memScoped { JetSetCurrentIndexA(sesid, tableid, szIndexName?.getPointer(this)) }

fun JetSetCurrentIndexW(sesid: ULong, tableid: ULong, szIndexName: CPointer<*>?): Int = proc(procs, 124, "ESENT.dll", "JetSetCurrentIndexW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szIndexName))

fun JetSetCurrentIndexW(sesid: ULong, tableid: ULong, szIndexName: CValuesRef<*>?): Int = memScoped { JetSetCurrentIndexW(sesid, tableid, szIndexName?.getPointer(this)) }

fun JetSetCurrentIndex2A(sesid: ULong, tableid: ULong, szIndexName: CPointer<*>?, grbit: UInt): Int = proc(procs, 125, "ESENT.dll", "JetSetCurrentIndex2A").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szIndexName), grbit.toInt())

fun JetSetCurrentIndex2A(sesid: ULong, tableid: ULong, szIndexName: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetSetCurrentIndex2A(sesid, tableid, szIndexName?.getPointer(this), grbit) }

fun JetSetCurrentIndex2W(sesid: ULong, tableid: ULong, szIndexName: CPointer<*>?, grbit: UInt): Int = proc(procs, 126, "ESENT.dll", "JetSetCurrentIndex2W").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szIndexName), grbit.toInt())

fun JetSetCurrentIndex2W(sesid: ULong, tableid: ULong, szIndexName: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetSetCurrentIndex2W(sesid, tableid, szIndexName?.getPointer(this), grbit) }

fun JetSetCurrentIndex3A(sesid: ULong, tableid: ULong, szIndexName: CPointer<*>?, grbit: UInt, itagSequence: UInt): Int = proc(procs, 127, "ESENT.dll", "JetSetCurrentIndex3A").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szIndexName), grbit.toInt(), itagSequence.toInt())

fun JetSetCurrentIndex3A(sesid: ULong, tableid: ULong, szIndexName: CValuesRef<*>?, grbit: UInt, itagSequence: UInt): Int = memScoped { JetSetCurrentIndex3A(sesid, tableid, szIndexName?.getPointer(this), grbit, itagSequence) }

fun JetSetCurrentIndex3W(sesid: ULong, tableid: ULong, szIndexName: CPointer<*>?, grbit: UInt, itagSequence: UInt): Int = proc(procs, 128, "ESENT.dll", "JetSetCurrentIndex3W").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szIndexName), grbit.toInt(), itagSequence.toInt())

fun JetSetCurrentIndex3W(sesid: ULong, tableid: ULong, szIndexName: CValuesRef<*>?, grbit: UInt, itagSequence: UInt): Int = memScoped { JetSetCurrentIndex3W(sesid, tableid, szIndexName?.getPointer(this), grbit, itagSequence) }

fun JetSetCurrentIndex4A(sesid: ULong, tableid: ULong, szIndexName: CPointer<*>?, pindexid: CPointer<*>?, grbit: UInt, itagSequence: UInt): Int = proc(procs, 129, "ESENT.dll", "JetSetCurrentIndex4A").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szIndexName), address(pindexid), grbit.toInt(), itagSequence.toInt())

fun JetSetCurrentIndex4A(sesid: ULong, tableid: ULong, szIndexName: CValuesRef<*>?, pindexid: CValuesRef<*>?, grbit: UInt, itagSequence: UInt): Int = memScoped { JetSetCurrentIndex4A(sesid, tableid, szIndexName?.getPointer(this), pindexid?.getPointer(this), grbit, itagSequence) }

fun JetSetCurrentIndex4W(sesid: ULong, tableid: ULong, szIndexName: CPointer<*>?, pindexid: CPointer<*>?, grbit: UInt, itagSequence: UInt): Int = proc(procs, 130, "ESENT.dll", "JetSetCurrentIndex4W").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(szIndexName), address(pindexid), grbit.toInt(), itagSequence.toInt())

fun JetSetCurrentIndex4W(sesid: ULong, tableid: ULong, szIndexName: CValuesRef<*>?, pindexid: CValuesRef<*>?, grbit: UInt, itagSequence: UInt): Int = memScoped { JetSetCurrentIndex4W(sesid, tableid, szIndexName?.getPointer(this), pindexid?.getPointer(this), grbit, itagSequence) }

fun JetMove(sesid: ULong, tableid: ULong, cRow: Int, grbit: UInt): Int = proc(procs, 131, "ESENT.dll", "JetMove").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), cRow, grbit.toInt())

fun JetSetCursorFilter(sesid: ULong, tableid: ULong, rgColumnFilters: CPointer<*>?, cColumnFilters: UInt, grbit: UInt): Int = proc(procs, 132, "ESENT.dll", "JetSetCursorFilter").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(rgColumnFilters), cColumnFilters.toInt(), grbit.toInt())

fun JetSetCursorFilter(sesid: ULong, tableid: ULong, rgColumnFilters: CValuesRef<*>?, cColumnFilters: UInt, grbit: UInt): Int = memScoped { JetSetCursorFilter(sesid, tableid, rgColumnFilters?.getPointer(this), cColumnFilters, grbit) }

fun JetGetLock(sesid: ULong, tableid: ULong, grbit: UInt): Int = proc(procs, 133, "ESENT.dll", "JetGetLock").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), grbit.toInt())

fun JetMakeKey(sesid: ULong, tableid: ULong, pvData: CPointer<*>?, cbData: UInt, grbit: UInt): Int = proc(procs, 134, "ESENT.dll", "JetMakeKey").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pvData), cbData.toInt(), grbit.toInt())

fun JetMakeKey(sesid: ULong, tableid: ULong, pvData: CValuesRef<*>?, cbData: UInt, grbit: UInt): Int = memScoped { JetMakeKey(sesid, tableid, pvData?.getPointer(this), cbData, grbit) }

fun JetSeek(sesid: ULong, tableid: ULong, grbit: UInt): Int = proc(procs, 135, "ESENT.dll", "JetSeek").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), grbit.toInt())

fun JetPrereadKeys(sesid: ULong, tableid: ULong, rgpvKeys: CPointer<*>?, rgcbKeys: CPointer<*>?, ckeys: Int, pckeysPreread: CPointer<*>?, grbit: UInt): Int = proc(procs, 136, "ESENT.dll", "JetPrereadKeys").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(rgpvKeys), address(rgcbKeys), ckeys, address(pckeysPreread), grbit.toInt())

fun JetPrereadKeys(sesid: ULong, tableid: ULong, rgpvKeys: CValuesRef<*>?, rgcbKeys: CValuesRef<*>?, ckeys: Int, pckeysPreread: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetPrereadKeys(sesid, tableid, rgpvKeys?.getPointer(this), rgcbKeys?.getPointer(this), ckeys, pckeysPreread?.getPointer(this), grbit) }

fun JetPrereadIndexRanges(sesid: ULong, tableid: ULong, rgIndexRanges: CPointer<*>?, cIndexRanges: UInt, pcRangesPreread: CPointer<*>?, rgcolumnidPreread: CPointer<*>?, ccolumnidPreread: UInt, grbit: UInt): Int = proc(procs, 137, "ESENT.dll", "JetPrereadIndexRanges").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(rgIndexRanges), cIndexRanges.toInt(), address(pcRangesPreread), address(rgcolumnidPreread), ccolumnidPreread.toInt(), grbit.toInt())

fun JetPrereadIndexRanges(sesid: ULong, tableid: ULong, rgIndexRanges: CValuesRef<*>?, cIndexRanges: UInt, pcRangesPreread: CValuesRef<*>?, rgcolumnidPreread: CValuesRef<*>?, ccolumnidPreread: UInt, grbit: UInt): Int = memScoped { JetPrereadIndexRanges(sesid, tableid, rgIndexRanges?.getPointer(this), cIndexRanges, pcRangesPreread?.getPointer(this), rgcolumnidPreread?.getPointer(this), ccolumnidPreread, grbit) }

fun JetGetBookmark(sesid: ULong, tableid: ULong, pvBookmark: CPointer<*>?, cbMax: UInt, pcbActual: CPointer<*>?): Int = proc(procs, 138, "ESENT.dll", "JetGetBookmark").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pvBookmark), cbMax.toInt(), address(pcbActual))

fun JetGetBookmark(sesid: ULong, tableid: ULong, pvBookmark: CValuesRef<*>?, cbMax: UInt, pcbActual: CValuesRef<*>?): Int = memScoped { JetGetBookmark(sesid, tableid, pvBookmark?.getPointer(this), cbMax, pcbActual?.getPointer(this)) }

fun JetGetSecondaryIndexBookmark(sesid: ULong, tableid: ULong, pvSecondaryKey: CPointer<*>?, cbSecondaryKeyMax: UInt, pcbSecondaryKeyActual: CPointer<*>?, pvPrimaryBookmark: CPointer<*>?, cbPrimaryBookmarkMax: UInt, pcbPrimaryBookmarkActual: CPointer<*>?, grbit: UInt): Int = proc(procs, 139, "ESENT.dll", "JetGetSecondaryIndexBookmark").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pvSecondaryKey), cbSecondaryKeyMax.toInt(), address(pcbSecondaryKeyActual), address(pvPrimaryBookmark), cbPrimaryBookmarkMax.toInt(), address(pcbPrimaryBookmarkActual), grbit.toInt())

fun JetGetSecondaryIndexBookmark(sesid: ULong, tableid: ULong, pvSecondaryKey: CValuesRef<*>?, cbSecondaryKeyMax: UInt, pcbSecondaryKeyActual: CValuesRef<*>?, pvPrimaryBookmark: CValuesRef<*>?, cbPrimaryBookmarkMax: UInt, pcbPrimaryBookmarkActual: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetGetSecondaryIndexBookmark(sesid, tableid, pvSecondaryKey?.getPointer(this), cbSecondaryKeyMax, pcbSecondaryKeyActual?.getPointer(this), pvPrimaryBookmark?.getPointer(this), cbPrimaryBookmarkMax, pcbPrimaryBookmarkActual?.getPointer(this), grbit) }

fun JetCompactA(sesid: ULong, szDatabaseSrc: CPointer<*>?, szDatabaseDest: CPointer<*>?, pfnStatus: CPointer<*>?, pconvert: CPointer<*>?, grbit: UInt): Int = proc(procs, 140, "ESENT.dll", "JetCompactA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), address(szDatabaseSrc), address(szDatabaseDest), address(pfnStatus), address(pconvert), grbit.toInt())

fun JetCompactA(sesid: ULong, szDatabaseSrc: CValuesRef<*>?, szDatabaseDest: CValuesRef<*>?, pfnStatus: CValuesRef<*>?, pconvert: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetCompactA(sesid, szDatabaseSrc?.getPointer(this), szDatabaseDest?.getPointer(this), pfnStatus?.getPointer(this), pconvert?.getPointer(this), grbit) }

fun JetCompactW(sesid: ULong, szDatabaseSrc: CPointer<*>?, szDatabaseDest: CPointer<*>?, pfnStatus: CPointer<*>?, pconvert: CPointer<*>?, grbit: UInt): Int = proc(procs, 141, "ESENT.dll", "JetCompactW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), address(szDatabaseSrc), address(szDatabaseDest), address(pfnStatus), address(pconvert), grbit.toInt())

fun JetCompactW(sesid: ULong, szDatabaseSrc: CValuesRef<*>?, szDatabaseDest: CValuesRef<*>?, pfnStatus: CValuesRef<*>?, pconvert: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetCompactW(sesid, szDatabaseSrc?.getPointer(this), szDatabaseDest?.getPointer(this), pfnStatus?.getPointer(this), pconvert?.getPointer(this), grbit) }

fun JetDefragmentA(sesid: ULong, dbid: UInt, szTableName: CPointer<*>?, pcPasses: CPointer<*>?, pcSeconds: CPointer<*>?, grbit: UInt): Int = proc(procs, 142, "ESENT.dll", "JetDefragmentA").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(szTableName), address(pcPasses), address(pcSeconds), grbit.toInt())

fun JetDefragmentA(sesid: ULong, dbid: UInt, szTableName: CValuesRef<*>?, pcPasses: CValuesRef<*>?, pcSeconds: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetDefragmentA(sesid, dbid, szTableName?.getPointer(this), pcPasses?.getPointer(this), pcSeconds?.getPointer(this), grbit) }

fun JetDefragmentW(sesid: ULong, dbid: UInt, szTableName: CPointer<*>?, pcPasses: CPointer<*>?, pcSeconds: CPointer<*>?, grbit: UInt): Int = proc(procs, 143, "ESENT.dll", "JetDefragmentW").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(szTableName), address(pcPasses), address(pcSeconds), grbit.toInt())

fun JetDefragmentW(sesid: ULong, dbid: UInt, szTableName: CValuesRef<*>?, pcPasses: CValuesRef<*>?, pcSeconds: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetDefragmentW(sesid, dbid, szTableName?.getPointer(this), pcPasses?.getPointer(this), pcSeconds?.getPointer(this), grbit) }

fun JetDefragment2A(sesid: ULong, dbid: UInt, szTableName: CPointer<*>?, pcPasses: CPointer<*>?, pcSeconds: CPointer<*>?, callback: CPointer<*>?, grbit: UInt): Int = proc(procs, 144, "ESENT.dll", "JetDefragment2A").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(szTableName), address(pcPasses), address(pcSeconds), address(callback), grbit.toInt())

fun JetDefragment2A(sesid: ULong, dbid: UInt, szTableName: CValuesRef<*>?, pcPasses: CValuesRef<*>?, pcSeconds: CValuesRef<*>?, callback: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetDefragment2A(sesid, dbid, szTableName?.getPointer(this), pcPasses?.getPointer(this), pcSeconds?.getPointer(this), callback?.getPointer(this), grbit) }

fun JetDefragment2W(sesid: ULong, dbid: UInt, szTableName: CPointer<*>?, pcPasses: CPointer<*>?, pcSeconds: CPointer<*>?, callback: CPointer<*>?, grbit: UInt): Int = proc(procs, 145, "ESENT.dll", "JetDefragment2W").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), dbid.toInt(), address(szTableName), address(pcPasses), address(pcSeconds), address(callback), grbit.toInt())

fun JetDefragment2W(sesid: ULong, dbid: UInt, szTableName: CValuesRef<*>?, pcPasses: CValuesRef<*>?, pcSeconds: CValuesRef<*>?, callback: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetDefragment2W(sesid, dbid, szTableName?.getPointer(this), pcPasses?.getPointer(this), pcSeconds?.getPointer(this), callback?.getPointer(this), grbit) }

fun JetDefragment3A(sesid: ULong, szDatabaseName: CPointer<*>?, szTableName: CPointer<*>?, pcPasses: CPointer<*>?, pcSeconds: CPointer<*>?, callback: CPointer<*>?, pvContext: CPointer<*>?, grbit: UInt): Int = proc(procs, 146, "ESENT.dll", "JetDefragment3A").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), address(szDatabaseName), address(szTableName), address(pcPasses), address(pcSeconds), address(callback), address(pvContext), grbit.toInt())

fun JetDefragment3A(sesid: ULong, szDatabaseName: CValuesRef<*>?, szTableName: CValuesRef<*>?, pcPasses: CValuesRef<*>?, pcSeconds: CValuesRef<*>?, callback: CValuesRef<*>?, pvContext: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetDefragment3A(sesid, szDatabaseName?.getPointer(this), szTableName?.getPointer(this), pcPasses?.getPointer(this), pcSeconds?.getPointer(this), callback?.getPointer(this), pvContext?.getPointer(this), grbit) }

fun JetDefragment3W(sesid: ULong, szDatabaseName: CPointer<*>?, szTableName: CPointer<*>?, pcPasses: CPointer<*>?, pcSeconds: CPointer<*>?, callback: CPointer<*>?, pvContext: CPointer<*>?, grbit: UInt): Int = proc(procs, 147, "ESENT.dll", "JetDefragment3W").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), address(szDatabaseName), address(szTableName), address(pcPasses), address(pcSeconds), address(callback), address(pvContext), grbit.toInt())

fun JetDefragment3W(sesid: ULong, szDatabaseName: CValuesRef<*>?, szTableName: CValuesRef<*>?, pcPasses: CValuesRef<*>?, pcSeconds: CValuesRef<*>?, callback: CValuesRef<*>?, pvContext: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetDefragment3W(sesid, szDatabaseName?.getPointer(this), szTableName?.getPointer(this), pcPasses?.getPointer(this), pcSeconds?.getPointer(this), callback?.getPointer(this), pvContext?.getPointer(this), grbit) }

fun JetSetDatabaseSizeA(sesid: ULong, szDatabaseName: CPointer<*>?, cpg: UInt, pcpgReal: CPointer<*>?): Int = proc(procs, 148, "ESENT.dll", "JetSetDatabaseSizeA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(sesid.toLong(), address(szDatabaseName), cpg.toInt(), address(pcpgReal))

fun JetSetDatabaseSizeA(sesid: ULong, szDatabaseName: CValuesRef<*>?, cpg: UInt, pcpgReal: CValuesRef<*>?): Int = memScoped { JetSetDatabaseSizeA(sesid, szDatabaseName?.getPointer(this), cpg, pcpgReal?.getPointer(this)) }

fun JetSetDatabaseSizeW(sesid: ULong, szDatabaseName: CPointer<*>?, cpg: UInt, pcpgReal: CPointer<*>?): Int = proc(procs, 149, "ESENT.dll", "JetSetDatabaseSizeW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(sesid.toLong(), address(szDatabaseName), cpg.toInt(), address(pcpgReal))

fun JetSetDatabaseSizeW(sesid: ULong, szDatabaseName: CValuesRef<*>?, cpg: UInt, pcpgReal: CValuesRef<*>?): Int = memScoped { JetSetDatabaseSizeW(sesid, szDatabaseName?.getPointer(this), cpg, pcpgReal?.getPointer(this)) }

fun JetGrowDatabase(sesid: ULong, dbid: UInt, cpg: UInt, pcpgReal: CPointer<*>?): Int = proc(procs, 150, "ESENT.dll", "JetGrowDatabase").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(sesid.toLong(), dbid.toInt(), cpg.toInt(), address(pcpgReal))

fun JetGrowDatabase(sesid: ULong, dbid: UInt, cpg: UInt, pcpgReal: CValuesRef<*>?): Int = memScoped { JetGrowDatabase(sesid, dbid, cpg, pcpgReal?.getPointer(this)) }

fun JetResizeDatabase(sesid: ULong, dbid: UInt, cpgTarget: UInt, pcpgActual: CPointer<*>?, grbit: UInt): Int = proc(procs, 151, "ESENT.dll", "JetResizeDatabase").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(sesid.toLong(), dbid.toInt(), cpgTarget.toInt(), address(pcpgActual), grbit.toInt())

fun JetResizeDatabase(sesid: ULong, dbid: UInt, cpgTarget: UInt, pcpgActual: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetResizeDatabase(sesid, dbid, cpgTarget, pcpgActual?.getPointer(this), grbit) }

fun JetSetSessionContext(sesid: ULong, ulContext: ULong): Int = proc(procs, 152, "ESENT.dll", "JetSetSessionContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(sesid.toLong(), ulContext.toLong())

fun JetResetSessionContext(sesid: ULong): Int = proc(procs, 153, "ESENT.dll", "JetResetSessionContext").toCPointer<CFunction<(Long) -> Int>>()!!(sesid.toLong())

fun JetGotoBookmark(sesid: ULong, tableid: ULong, pvBookmark: CPointer<*>?, cbBookmark: UInt): Int = proc(procs, 154, "ESENT.dll", "JetGotoBookmark").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pvBookmark), cbBookmark.toInt())

fun JetGotoBookmark(sesid: ULong, tableid: ULong, pvBookmark: CValuesRef<*>?, cbBookmark: UInt): Int = memScoped { JetGotoBookmark(sesid, tableid, pvBookmark?.getPointer(this), cbBookmark) }

fun JetGotoSecondaryIndexBookmark(sesid: ULong, tableid: ULong, pvSecondaryKey: CPointer<*>?, cbSecondaryKey: UInt, pvPrimaryBookmark: CPointer<*>?, cbPrimaryBookmark: UInt, grbit: UInt): Int = proc(procs, 155, "ESENT.dll", "JetGotoSecondaryIndexBookmark").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pvSecondaryKey), cbSecondaryKey.toInt(), address(pvPrimaryBookmark), cbPrimaryBookmark.toInt(), grbit.toInt())

fun JetGotoSecondaryIndexBookmark(sesid: ULong, tableid: ULong, pvSecondaryKey: CValuesRef<*>?, cbSecondaryKey: UInt, pvPrimaryBookmark: CValuesRef<*>?, cbPrimaryBookmark: UInt, grbit: UInt): Int = memScoped { JetGotoSecondaryIndexBookmark(sesid, tableid, pvSecondaryKey?.getPointer(this), cbSecondaryKey, pvPrimaryBookmark?.getPointer(this), cbPrimaryBookmark, grbit) }

fun JetIntersectIndexes(sesid: ULong, rgindexrange: CPointer<*>?, cindexrange: UInt, precordlist: CPointer<*>?, grbit: UInt): Int = proc(procs, 156, "ESENT.dll", "JetIntersectIndexes").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(sesid.toLong(), address(rgindexrange), cindexrange.toInt(), address(precordlist), grbit.toInt())

fun JetIntersectIndexes(sesid: ULong, rgindexrange: CValuesRef<*>?, cindexrange: UInt, precordlist: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetIntersectIndexes(sesid, rgindexrange?.getPointer(this), cindexrange, precordlist?.getPointer(this), grbit) }

fun JetComputeStats(sesid: ULong, tableid: ULong): Int = proc(procs, 157, "ESENT.dll", "JetComputeStats").toCPointer<CFunction<(Long, Long) -> Int>>()!!(sesid.toLong(), tableid.toLong())

fun JetOpenTempTable(sesid: ULong, prgcolumndef: CPointer<*>?, ccolumn: UInt, grbit: UInt, ptableid: CPointer<*>?, prgcolumnid: CPointer<*>?): Int = proc(procs, 158, "ESENT.dll", "JetOpenTempTable").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(sesid.toLong(), address(prgcolumndef), ccolumn.toInt(), grbit.toInt(), address(ptableid), address(prgcolumnid))

fun JetOpenTempTable(sesid: ULong, prgcolumndef: CValuesRef<*>?, ccolumn: UInt, grbit: UInt, ptableid: CValuesRef<*>?, prgcolumnid: CValuesRef<*>?): Int = memScoped { JetOpenTempTable(sesid, prgcolumndef?.getPointer(this), ccolumn, grbit, ptableid?.getPointer(this), prgcolumnid?.getPointer(this)) }

fun JetOpenTempTable2(sesid: ULong, prgcolumndef: CPointer<*>?, ccolumn: UInt, lcid: UInt, grbit: UInt, ptableid: CPointer<*>?, prgcolumnid: CPointer<*>?): Int = proc(procs, 159, "ESENT.dll", "JetOpenTempTable2").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(sesid.toLong(), address(prgcolumndef), ccolumn.toInt(), lcid.toInt(), grbit.toInt(), address(ptableid), address(prgcolumnid))

fun JetOpenTempTable2(sesid: ULong, prgcolumndef: CValuesRef<*>?, ccolumn: UInt, lcid: UInt, grbit: UInt, ptableid: CValuesRef<*>?, prgcolumnid: CValuesRef<*>?): Int = memScoped { JetOpenTempTable2(sesid, prgcolumndef?.getPointer(this), ccolumn, lcid, grbit, ptableid?.getPointer(this), prgcolumnid?.getPointer(this)) }

fun JetOpenTempTable3(sesid: ULong, prgcolumndef: CPointer<*>?, ccolumn: UInt, pidxunicode: CPointer<*>?, grbit: UInt, ptableid: CPointer<*>?, prgcolumnid: CPointer<*>?): Int = proc(procs, 160, "ESENT.dll", "JetOpenTempTable3").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(sesid.toLong(), address(prgcolumndef), ccolumn.toInt(), address(pidxunicode), grbit.toInt(), address(ptableid), address(prgcolumnid))

fun JetOpenTempTable3(sesid: ULong, prgcolumndef: CValuesRef<*>?, ccolumn: UInt, pidxunicode: CValuesRef<*>?, grbit: UInt, ptableid: CValuesRef<*>?, prgcolumnid: CValuesRef<*>?): Int = memScoped { JetOpenTempTable3(sesid, prgcolumndef?.getPointer(this), ccolumn, pidxunicode?.getPointer(this), grbit, ptableid?.getPointer(this), prgcolumnid?.getPointer(this)) }

fun JetOpenTemporaryTable(sesid: ULong, popentemporarytable: CPointer<*>?): Int = proc(procs, 161, "ESENT.dll", "JetOpenTemporaryTable").toCPointer<CFunction<(Long, Long) -> Int>>()!!(sesid.toLong(), address(popentemporarytable))

fun JetOpenTemporaryTable(sesid: ULong, popentemporarytable: CValuesRef<*>?): Int = memScoped { JetOpenTemporaryTable(sesid, popentemporarytable?.getPointer(this)) }

fun JetOpenTemporaryTable2(sesid: ULong, popentemporarytable: CPointer<*>?): Int = proc(procs, 162, "ESENT.dll", "JetOpenTemporaryTable2").toCPointer<CFunction<(Long, Long) -> Int>>()!!(sesid.toLong(), address(popentemporarytable))

fun JetOpenTemporaryTable2(sesid: ULong, popentemporarytable: CValuesRef<*>?): Int = memScoped { JetOpenTemporaryTable2(sesid, popentemporarytable?.getPointer(this)) }

fun JetBackupA(szBackupPath: CPointer<*>?, grbit: UInt, pfnStatus: CPointer<*>?): Int = proc(procs, 163, "ESENT.dll", "JetBackupA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(szBackupPath), grbit.toInt(), address(pfnStatus))

fun JetBackupA(szBackupPath: CValuesRef<*>?, grbit: UInt, pfnStatus: CValuesRef<*>?): Int = memScoped { JetBackupA(szBackupPath?.getPointer(this), grbit, pfnStatus?.getPointer(this)) }

fun JetBackupW(szBackupPath: CPointer<*>?, grbit: UInt, pfnStatus: CPointer<*>?): Int = proc(procs, 164, "ESENT.dll", "JetBackupW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(szBackupPath), grbit.toInt(), address(pfnStatus))

fun JetBackupW(szBackupPath: CValuesRef<*>?, grbit: UInt, pfnStatus: CValuesRef<*>?): Int = memScoped { JetBackupW(szBackupPath?.getPointer(this), grbit, pfnStatus?.getPointer(this)) }

fun JetBackupInstanceA(instance: ULong, szBackupPath: CPointer<*>?, grbit: UInt, pfnStatus: CPointer<*>?): Int = proc(procs, 165, "ESENT.dll", "JetBackupInstanceA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(instance.toLong(), address(szBackupPath), grbit.toInt(), address(pfnStatus))

fun JetBackupInstanceA(instance: ULong, szBackupPath: CValuesRef<*>?, grbit: UInt, pfnStatus: CValuesRef<*>?): Int = memScoped { JetBackupInstanceA(instance, szBackupPath?.getPointer(this), grbit, pfnStatus?.getPointer(this)) }

fun JetBackupInstanceW(instance: ULong, szBackupPath: CPointer<*>?, grbit: UInt, pfnStatus: CPointer<*>?): Int = proc(procs, 166, "ESENT.dll", "JetBackupInstanceW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(instance.toLong(), address(szBackupPath), grbit.toInt(), address(pfnStatus))

fun JetBackupInstanceW(instance: ULong, szBackupPath: CValuesRef<*>?, grbit: UInt, pfnStatus: CValuesRef<*>?): Int = memScoped { JetBackupInstanceW(instance, szBackupPath?.getPointer(this), grbit, pfnStatus?.getPointer(this)) }

fun JetRestoreA(szSource: CPointer<*>?, pfn: CPointer<*>?): Int = proc(procs, 167, "ESENT.dll", "JetRestoreA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szSource), address(pfn))

fun JetRestoreA(szSource: CValuesRef<*>?, pfn: CValuesRef<*>?): Int = memScoped { JetRestoreA(szSource?.getPointer(this), pfn?.getPointer(this)) }

fun JetRestoreW(szSource: CPointer<*>?, pfn: CPointer<*>?): Int = proc(procs, 168, "ESENT.dll", "JetRestoreW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szSource), address(pfn))

fun JetRestoreW(szSource: CValuesRef<*>?, pfn: CValuesRef<*>?): Int = memScoped { JetRestoreW(szSource?.getPointer(this), pfn?.getPointer(this)) }

fun JetRestore2A(sz: CPointer<*>?, szDest: CPointer<*>?, pfn: CPointer<*>?): Int = proc(procs, 169, "ESENT.dll", "JetRestore2A").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(sz), address(szDest), address(pfn))

fun JetRestore2A(sz: CValuesRef<*>?, szDest: CValuesRef<*>?, pfn: CValuesRef<*>?): Int = memScoped { JetRestore2A(sz?.getPointer(this), szDest?.getPointer(this), pfn?.getPointer(this)) }

fun JetRestore2W(sz: CPointer<*>?, szDest: CPointer<*>?, pfn: CPointer<*>?): Int = proc(procs, 170, "ESENT.dll", "JetRestore2W").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(sz), address(szDest), address(pfn))

fun JetRestore2W(sz: CValuesRef<*>?, szDest: CValuesRef<*>?, pfn: CValuesRef<*>?): Int = memScoped { JetRestore2W(sz?.getPointer(this), szDest?.getPointer(this), pfn?.getPointer(this)) }

fun JetRestoreInstanceA(instance: ULong, sz: CPointer<*>?, szDest: CPointer<*>?, pfn: CPointer<*>?): Int = proc(procs, 171, "ESENT.dll", "JetRestoreInstanceA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(instance.toLong(), address(sz), address(szDest), address(pfn))

fun JetRestoreInstanceA(instance: ULong, sz: CValuesRef<*>?, szDest: CValuesRef<*>?, pfn: CValuesRef<*>?): Int = memScoped { JetRestoreInstanceA(instance, sz?.getPointer(this), szDest?.getPointer(this), pfn?.getPointer(this)) }

fun JetRestoreInstanceW(instance: ULong, sz: CPointer<*>?, szDest: CPointer<*>?, pfn: CPointer<*>?): Int = proc(procs, 172, "ESENT.dll", "JetRestoreInstanceW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(instance.toLong(), address(sz), address(szDest), address(pfn))

fun JetRestoreInstanceW(instance: ULong, sz: CValuesRef<*>?, szDest: CValuesRef<*>?, pfn: CValuesRef<*>?): Int = memScoped { JetRestoreInstanceW(instance, sz?.getPointer(this), szDest?.getPointer(this), pfn?.getPointer(this)) }

fun JetSetIndexRange(sesid: ULong, tableidSrc: ULong, grbit: UInt): Int = proc(procs, 173, "ESENT.dll", "JetSetIndexRange").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableidSrc.toLong(), grbit.toInt())

fun JetIndexRecordCount(sesid: ULong, tableid: ULong, pcrec: CPointer<*>?, crecMax: UInt): Int = proc(procs, 174, "ESENT.dll", "JetIndexRecordCount").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pcrec), crecMax.toInt())

fun JetIndexRecordCount(sesid: ULong, tableid: ULong, pcrec: CValuesRef<*>?, crecMax: UInt): Int = memScoped { JetIndexRecordCount(sesid, tableid, pcrec?.getPointer(this), crecMax) }

fun JetRetrieveKey(sesid: ULong, tableid: ULong, pvKey: CPointer<*>?, cbMax: UInt, pcbActual: CPointer<*>?, grbit: UInt): Int = proc(procs, 175, "ESENT.dll", "JetRetrieveKey").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pvKey), cbMax.toInt(), address(pcbActual), grbit.toInt())

fun JetRetrieveKey(sesid: ULong, tableid: ULong, pvKey: CValuesRef<*>?, cbMax: UInt, pcbActual: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetRetrieveKey(sesid, tableid, pvKey?.getPointer(this), cbMax, pcbActual?.getPointer(this), grbit) }

fun JetBeginExternalBackup(grbit: UInt): Int = proc(procs, 176, "ESENT.dll", "JetBeginExternalBackup").toCPointer<CFunction<(Int) -> Int>>()!!(grbit.toInt())

fun JetBeginExternalBackupInstance(instance: ULong, grbit: UInt): Int = proc(procs, 177, "ESENT.dll", "JetBeginExternalBackupInstance").toCPointer<CFunction<(Long, Int) -> Int>>()!!(instance.toLong(), grbit.toInt())

fun JetGetAttachInfoA(szzDatabases: CPointer<*>?, cbMax: UInt, pcbActual: CPointer<*>?): Int = proc(procs, 178, "ESENT.dll", "JetGetAttachInfoA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(szzDatabases), cbMax.toInt(), address(pcbActual))

fun JetGetAttachInfoA(szzDatabases: CValuesRef<*>?, cbMax: UInt, pcbActual: CValuesRef<*>?): Int = memScoped { JetGetAttachInfoA(szzDatabases?.getPointer(this), cbMax, pcbActual?.getPointer(this)) }

fun JetGetAttachInfoW(wszzDatabases: CPointer<*>?, cbMax: UInt, pcbActual: CPointer<*>?): Int = proc(procs, 179, "ESENT.dll", "JetGetAttachInfoW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(wszzDatabases), cbMax.toInt(), address(pcbActual))

fun JetGetAttachInfoW(wszzDatabases: CValuesRef<*>?, cbMax: UInt, pcbActual: CValuesRef<*>?): Int = memScoped { JetGetAttachInfoW(wszzDatabases?.getPointer(this), cbMax, pcbActual?.getPointer(this)) }

fun JetGetAttachInfoInstanceA(instance: ULong, szzDatabases: CPointer<*>?, cbMax: UInt, pcbActual: CPointer<*>?): Int = proc(procs, 180, "ESENT.dll", "JetGetAttachInfoInstanceA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(instance.toLong(), address(szzDatabases), cbMax.toInt(), address(pcbActual))

fun JetGetAttachInfoInstanceA(instance: ULong, szzDatabases: CValuesRef<*>?, cbMax: UInt, pcbActual: CValuesRef<*>?): Int = memScoped { JetGetAttachInfoInstanceA(instance, szzDatabases?.getPointer(this), cbMax, pcbActual?.getPointer(this)) }

fun JetGetAttachInfoInstanceW(instance: ULong, szzDatabases: CPointer<*>?, cbMax: UInt, pcbActual: CPointer<*>?): Int = proc(procs, 181, "ESENT.dll", "JetGetAttachInfoInstanceW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(instance.toLong(), address(szzDatabases), cbMax.toInt(), address(pcbActual))

fun JetGetAttachInfoInstanceW(instance: ULong, szzDatabases: CValuesRef<*>?, cbMax: UInt, pcbActual: CValuesRef<*>?): Int = memScoped { JetGetAttachInfoInstanceW(instance, szzDatabases?.getPointer(this), cbMax, pcbActual?.getPointer(this)) }

fun JetOpenFileA(szFileName: CPointer<*>?, phfFile: CPointer<*>?, pulFileSizeLow: CPointer<*>?, pulFileSizeHigh: CPointer<*>?): Int = proc(procs, 182, "ESENT.dll", "JetOpenFileA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szFileName), address(phfFile), address(pulFileSizeLow), address(pulFileSizeHigh))

fun JetOpenFileA(szFileName: CValuesRef<*>?, phfFile: CValuesRef<*>?, pulFileSizeLow: CValuesRef<*>?, pulFileSizeHigh: CValuesRef<*>?): Int = memScoped { JetOpenFileA(szFileName?.getPointer(this), phfFile?.getPointer(this), pulFileSizeLow?.getPointer(this), pulFileSizeHigh?.getPointer(this)) }

fun JetOpenFileW(szFileName: CPointer<*>?, phfFile: CPointer<*>?, pulFileSizeLow: CPointer<*>?, pulFileSizeHigh: CPointer<*>?): Int = proc(procs, 183, "ESENT.dll", "JetOpenFileW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(szFileName), address(phfFile), address(pulFileSizeLow), address(pulFileSizeHigh))

fun JetOpenFileW(szFileName: CValuesRef<*>?, phfFile: CValuesRef<*>?, pulFileSizeLow: CValuesRef<*>?, pulFileSizeHigh: CValuesRef<*>?): Int = memScoped { JetOpenFileW(szFileName?.getPointer(this), phfFile?.getPointer(this), pulFileSizeLow?.getPointer(this), pulFileSizeHigh?.getPointer(this)) }

fun JetOpenFileInstanceA(instance: ULong, szFileName: CPointer<*>?, phfFile: CPointer<*>?, pulFileSizeLow: CPointer<*>?, pulFileSizeHigh: CPointer<*>?): Int = proc(procs, 184, "ESENT.dll", "JetOpenFileInstanceA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(instance.toLong(), address(szFileName), address(phfFile), address(pulFileSizeLow), address(pulFileSizeHigh))

fun JetOpenFileInstanceA(instance: ULong, szFileName: CValuesRef<*>?, phfFile: CValuesRef<*>?, pulFileSizeLow: CValuesRef<*>?, pulFileSizeHigh: CValuesRef<*>?): Int = memScoped { JetOpenFileInstanceA(instance, szFileName?.getPointer(this), phfFile?.getPointer(this), pulFileSizeLow?.getPointer(this), pulFileSizeHigh?.getPointer(this)) }

fun JetOpenFileInstanceW(instance: ULong, szFileName: CPointer<*>?, phfFile: CPointer<*>?, pulFileSizeLow: CPointer<*>?, pulFileSizeHigh: CPointer<*>?): Int = proc(procs, 185, "ESENT.dll", "JetOpenFileInstanceW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(instance.toLong(), address(szFileName), address(phfFile), address(pulFileSizeLow), address(pulFileSizeHigh))

fun JetOpenFileInstanceW(instance: ULong, szFileName: CValuesRef<*>?, phfFile: CValuesRef<*>?, pulFileSizeLow: CValuesRef<*>?, pulFileSizeHigh: CValuesRef<*>?): Int = memScoped { JetOpenFileInstanceW(instance, szFileName?.getPointer(this), phfFile?.getPointer(this), pulFileSizeLow?.getPointer(this), pulFileSizeHigh?.getPointer(this)) }

fun JetReadFile(hfFile: ULong, pv: CPointer<*>?, cb: UInt, pcbActual: CPointer<*>?): Int = proc(procs, 186, "ESENT.dll", "JetReadFile").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(hfFile.toLong(), address(pv), cb.toInt(), address(pcbActual))

fun JetReadFile(hfFile: ULong, pv: CValuesRef<*>?, cb: UInt, pcbActual: CValuesRef<*>?): Int = memScoped { JetReadFile(hfFile, pv?.getPointer(this), cb, pcbActual?.getPointer(this)) }

fun JetReadFileInstance(instance: ULong, hfFile: ULong, pv: CPointer<*>?, cb: UInt, pcbActual: CPointer<*>?): Int = proc(procs, 187, "ESENT.dll", "JetReadFileInstance").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(instance.toLong(), hfFile.toLong(), address(pv), cb.toInt(), address(pcbActual))

fun JetReadFileInstance(instance: ULong, hfFile: ULong, pv: CValuesRef<*>?, cb: UInt, pcbActual: CValuesRef<*>?): Int = memScoped { JetReadFileInstance(instance, hfFile, pv?.getPointer(this), cb, pcbActual?.getPointer(this)) }

fun JetCloseFile(hfFile: ULong): Int = proc(procs, 188, "ESENT.dll", "JetCloseFile").toCPointer<CFunction<(Long) -> Int>>()!!(hfFile.toLong())

fun JetCloseFileInstance(instance: ULong, hfFile: ULong): Int = proc(procs, 189, "ESENT.dll", "JetCloseFileInstance").toCPointer<CFunction<(Long, Long) -> Int>>()!!(instance.toLong(), hfFile.toLong())

fun JetGetLogInfoA(szzLogs: CPointer<*>?, cbMax: UInt, pcbActual: CPointer<*>?): Int = proc(procs, 190, "ESENT.dll", "JetGetLogInfoA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(szzLogs), cbMax.toInt(), address(pcbActual))

fun JetGetLogInfoA(szzLogs: CValuesRef<*>?, cbMax: UInt, pcbActual: CValuesRef<*>?): Int = memScoped { JetGetLogInfoA(szzLogs?.getPointer(this), cbMax, pcbActual?.getPointer(this)) }

fun JetGetLogInfoW(szzLogs: CPointer<*>?, cbMax: UInt, pcbActual: CPointer<*>?): Int = proc(procs, 191, "ESENT.dll", "JetGetLogInfoW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(szzLogs), cbMax.toInt(), address(pcbActual))

fun JetGetLogInfoW(szzLogs: CValuesRef<*>?, cbMax: UInt, pcbActual: CValuesRef<*>?): Int = memScoped { JetGetLogInfoW(szzLogs?.getPointer(this), cbMax, pcbActual?.getPointer(this)) }

fun JetGetLogInfoInstanceA(instance: ULong, szzLogs: CPointer<*>?, cbMax: UInt, pcbActual: CPointer<*>?): Int = proc(procs, 192, "ESENT.dll", "JetGetLogInfoInstanceA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(instance.toLong(), address(szzLogs), cbMax.toInt(), address(pcbActual))

fun JetGetLogInfoInstanceA(instance: ULong, szzLogs: CValuesRef<*>?, cbMax: UInt, pcbActual: CValuesRef<*>?): Int = memScoped { JetGetLogInfoInstanceA(instance, szzLogs?.getPointer(this), cbMax, pcbActual?.getPointer(this)) }

fun JetGetLogInfoInstanceW(instance: ULong, wszzLogs: CPointer<*>?, cbMax: UInt, pcbActual: CPointer<*>?): Int = proc(procs, 193, "ESENT.dll", "JetGetLogInfoInstanceW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(instance.toLong(), address(wszzLogs), cbMax.toInt(), address(pcbActual))

fun JetGetLogInfoInstanceW(instance: ULong, wszzLogs: CValuesRef<*>?, cbMax: UInt, pcbActual: CValuesRef<*>?): Int = memScoped { JetGetLogInfoInstanceW(instance, wszzLogs?.getPointer(this), cbMax, pcbActual?.getPointer(this)) }

fun JetGetLogInfoInstance2A(instance: ULong, szzLogs: CPointer<*>?, cbMax: UInt, pcbActual: CPointer<*>?, pLogInfo: CPointer<*>?): Int = proc(procs, 194, "ESENT.dll", "JetGetLogInfoInstance2A").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(instance.toLong(), address(szzLogs), cbMax.toInt(), address(pcbActual), address(pLogInfo))

fun JetGetLogInfoInstance2A(instance: ULong, szzLogs: CValuesRef<*>?, cbMax: UInt, pcbActual: CValuesRef<*>?, pLogInfo: CValuesRef<*>?): Int = memScoped { JetGetLogInfoInstance2A(instance, szzLogs?.getPointer(this), cbMax, pcbActual?.getPointer(this), pLogInfo?.getPointer(this)) }

fun JetGetLogInfoInstance2W(instance: ULong, wszzLogs: CPointer<*>?, cbMax: UInt, pcbActual: CPointer<*>?, pLogInfo: CPointer<*>?): Int = proc(procs, 195, "ESENT.dll", "JetGetLogInfoInstance2W").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(instance.toLong(), address(wszzLogs), cbMax.toInt(), address(pcbActual), address(pLogInfo))

fun JetGetLogInfoInstance2W(instance: ULong, wszzLogs: CValuesRef<*>?, cbMax: UInt, pcbActual: CValuesRef<*>?, pLogInfo: CValuesRef<*>?): Int = memScoped { JetGetLogInfoInstance2W(instance, wszzLogs?.getPointer(this), cbMax, pcbActual?.getPointer(this), pLogInfo?.getPointer(this)) }

fun JetGetTruncateLogInfoInstanceA(instance: ULong, szzLogs: CPointer<*>?, cbMax: UInt, pcbActual: CPointer<*>?): Int = proc(procs, 196, "ESENT.dll", "JetGetTruncateLogInfoInstanceA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(instance.toLong(), address(szzLogs), cbMax.toInt(), address(pcbActual))

fun JetGetTruncateLogInfoInstanceA(instance: ULong, szzLogs: CValuesRef<*>?, cbMax: UInt, pcbActual: CValuesRef<*>?): Int = memScoped { JetGetTruncateLogInfoInstanceA(instance, szzLogs?.getPointer(this), cbMax, pcbActual?.getPointer(this)) }

fun JetGetTruncateLogInfoInstanceW(instance: ULong, wszzLogs: CPointer<*>?, cbMax: UInt, pcbActual: CPointer<*>?): Int = proc(procs, 197, "ESENT.dll", "JetGetTruncateLogInfoInstanceW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(instance.toLong(), address(wszzLogs), cbMax.toInt(), address(pcbActual))

fun JetGetTruncateLogInfoInstanceW(instance: ULong, wszzLogs: CValuesRef<*>?, cbMax: UInt, pcbActual: CValuesRef<*>?): Int = memScoped { JetGetTruncateLogInfoInstanceW(instance, wszzLogs?.getPointer(this), cbMax, pcbActual?.getPointer(this)) }

fun JetTruncateLog(): Int = proc(procs, 198, "ESENT.dll", "JetTruncateLog").toCPointer<CFunction<() -> Int>>()!!()

fun JetTruncateLogInstance(instance: ULong): Int = proc(procs, 199, "ESENT.dll", "JetTruncateLogInstance").toCPointer<CFunction<(Long) -> Int>>()!!(instance.toLong())

fun JetEndExternalBackup(): Int = proc(procs, 200, "ESENT.dll", "JetEndExternalBackup").toCPointer<CFunction<() -> Int>>()!!()

fun JetEndExternalBackupInstance(instance: ULong): Int = proc(procs, 201, "ESENT.dll", "JetEndExternalBackupInstance").toCPointer<CFunction<(Long) -> Int>>()!!(instance.toLong())

fun JetEndExternalBackupInstance2(instance: ULong, grbit: UInt): Int = proc(procs, 202, "ESENT.dll", "JetEndExternalBackupInstance2").toCPointer<CFunction<(Long, Int) -> Int>>()!!(instance.toLong(), grbit.toInt())

fun JetExternalRestoreA(szCheckpointFilePath: CPointer<*>?, szLogPath: CPointer<*>?, rgrstmap: CPointer<*>?, crstfilemap: Int, szBackupLogPath: CPointer<*>?, genLow: Int, genHigh: Int, pfn: CPointer<*>?): Int = proc(procs, 203, "ESENT.dll", "JetExternalRestoreA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(szCheckpointFilePath), address(szLogPath), address(rgrstmap), crstfilemap, address(szBackupLogPath), genLow, genHigh, address(pfn))

fun JetExternalRestoreA(szCheckpointFilePath: CValuesRef<*>?, szLogPath: CValuesRef<*>?, rgrstmap: CValuesRef<*>?, crstfilemap: Int, szBackupLogPath: CValuesRef<*>?, genLow: Int, genHigh: Int, pfn: CValuesRef<*>?): Int = memScoped { JetExternalRestoreA(szCheckpointFilePath?.getPointer(this), szLogPath?.getPointer(this), rgrstmap?.getPointer(this), crstfilemap, szBackupLogPath?.getPointer(this), genLow, genHigh, pfn?.getPointer(this)) }

fun JetExternalRestoreW(szCheckpointFilePath: CPointer<*>?, szLogPath: CPointer<*>?, rgrstmap: CPointer<*>?, crstfilemap: Int, szBackupLogPath: CPointer<*>?, genLow: Int, genHigh: Int, pfn: CPointer<*>?): Int = proc(procs, 204, "ESENT.dll", "JetExternalRestoreW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(szCheckpointFilePath), address(szLogPath), address(rgrstmap), crstfilemap, address(szBackupLogPath), genLow, genHigh, address(pfn))

fun JetExternalRestoreW(szCheckpointFilePath: CValuesRef<*>?, szLogPath: CValuesRef<*>?, rgrstmap: CValuesRef<*>?, crstfilemap: Int, szBackupLogPath: CValuesRef<*>?, genLow: Int, genHigh: Int, pfn: CValuesRef<*>?): Int = memScoped { JetExternalRestoreW(szCheckpointFilePath?.getPointer(this), szLogPath?.getPointer(this), rgrstmap?.getPointer(this), crstfilemap, szBackupLogPath?.getPointer(this), genLow, genHigh, pfn?.getPointer(this)) }

fun JetExternalRestore2A(szCheckpointFilePath: CPointer<*>?, szLogPath: CPointer<*>?, rgrstmap: CPointer<*>?, crstfilemap: Int, szBackupLogPath: CPointer<*>?, pLogInfo: CPointer<*>?, szTargetInstanceName: CPointer<*>?, szTargetInstanceLogPath: CPointer<*>?, szTargetInstanceCheckpointPath: CPointer<*>?, pfn: CPointer<*>?): Int = proc(procs, 205, "ESENT.dll", "JetExternalRestore2A").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(szCheckpointFilePath), address(szLogPath), address(rgrstmap), crstfilemap, address(szBackupLogPath), address(pLogInfo), address(szTargetInstanceName), address(szTargetInstanceLogPath), address(szTargetInstanceCheckpointPath), address(pfn))

fun JetExternalRestore2A(szCheckpointFilePath: CValuesRef<*>?, szLogPath: CValuesRef<*>?, rgrstmap: CValuesRef<*>?, crstfilemap: Int, szBackupLogPath: CValuesRef<*>?, pLogInfo: CValuesRef<*>?, szTargetInstanceName: CValuesRef<*>?, szTargetInstanceLogPath: CValuesRef<*>?, szTargetInstanceCheckpointPath: CValuesRef<*>?, pfn: CValuesRef<*>?): Int = memScoped { JetExternalRestore2A(szCheckpointFilePath?.getPointer(this), szLogPath?.getPointer(this), rgrstmap?.getPointer(this), crstfilemap, szBackupLogPath?.getPointer(this), pLogInfo?.getPointer(this), szTargetInstanceName?.getPointer(this), szTargetInstanceLogPath?.getPointer(this), szTargetInstanceCheckpointPath?.getPointer(this), pfn?.getPointer(this)) }

fun JetExternalRestore2W(szCheckpointFilePath: CPointer<*>?, szLogPath: CPointer<*>?, rgrstmap: CPointer<*>?, crstfilemap: Int, szBackupLogPath: CPointer<*>?, pLogInfo: CPointer<*>?, szTargetInstanceName: CPointer<*>?, szTargetInstanceLogPath: CPointer<*>?, szTargetInstanceCheckpointPath: CPointer<*>?, pfn: CPointer<*>?): Int = proc(procs, 206, "ESENT.dll", "JetExternalRestore2W").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(szCheckpointFilePath), address(szLogPath), address(rgrstmap), crstfilemap, address(szBackupLogPath), address(pLogInfo), address(szTargetInstanceName), address(szTargetInstanceLogPath), address(szTargetInstanceCheckpointPath), address(pfn))

fun JetExternalRestore2W(szCheckpointFilePath: CValuesRef<*>?, szLogPath: CValuesRef<*>?, rgrstmap: CValuesRef<*>?, crstfilemap: Int, szBackupLogPath: CValuesRef<*>?, pLogInfo: CValuesRef<*>?, szTargetInstanceName: CValuesRef<*>?, szTargetInstanceLogPath: CValuesRef<*>?, szTargetInstanceCheckpointPath: CValuesRef<*>?, pfn: CValuesRef<*>?): Int = memScoped { JetExternalRestore2W(szCheckpointFilePath?.getPointer(this), szLogPath?.getPointer(this), rgrstmap?.getPointer(this), crstfilemap, szBackupLogPath?.getPointer(this), pLogInfo?.getPointer(this), szTargetInstanceName?.getPointer(this), szTargetInstanceLogPath?.getPointer(this), szTargetInstanceCheckpointPath?.getPointer(this), pfn?.getPointer(this)) }

fun JetRegisterCallback(sesid: ULong, tableid: ULong, cbtyp: UInt, pCallback: CPointer<*>?, pvContext: CPointer<*>?, phCallbackId: CPointer<*>?): Int = proc(procs, 207, "ESENT.dll", "JetRegisterCallback").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(sesid.toLong(), tableid.toLong(), cbtyp.toInt(), address(pCallback), address(pvContext), address(phCallbackId))

fun JetRegisterCallback(sesid: ULong, tableid: ULong, cbtyp: UInt, pCallback: CValuesRef<*>?, pvContext: CValuesRef<*>?, phCallbackId: CValuesRef<*>?): Int = memScoped { JetRegisterCallback(sesid, tableid, cbtyp, pCallback?.getPointer(this), pvContext?.getPointer(this), phCallbackId?.getPointer(this)) }

fun JetUnregisterCallback(sesid: ULong, tableid: ULong, cbtyp: UInt, hCallbackId: ULong): Int = proc(procs, 208, "ESENT.dll", "JetUnregisterCallback").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(sesid.toLong(), tableid.toLong(), cbtyp.toInt(), hCallbackId.toLong())

fun JetGetInstanceInfoA(pcInstanceInfo: CPointer<*>?, paInstanceInfo: CPointer<*>?): Int = proc(procs, 209, "ESENT.dll", "JetGetInstanceInfoA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pcInstanceInfo), address(paInstanceInfo))

fun JetGetInstanceInfoA(pcInstanceInfo: CValuesRef<*>?, paInstanceInfo: CValuesRef<*>?): Int = memScoped { JetGetInstanceInfoA(pcInstanceInfo?.getPointer(this), paInstanceInfo?.getPointer(this)) }

fun JetGetInstanceInfoW(pcInstanceInfo: CPointer<*>?, paInstanceInfo: CPointer<*>?): Int = proc(procs, 210, "ESENT.dll", "JetGetInstanceInfoW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pcInstanceInfo), address(paInstanceInfo))

fun JetGetInstanceInfoW(pcInstanceInfo: CValuesRef<*>?, paInstanceInfo: CValuesRef<*>?): Int = memScoped { JetGetInstanceInfoW(pcInstanceInfo?.getPointer(this), paInstanceInfo?.getPointer(this)) }

fun JetFreeBuffer(pbBuf: CPointer<*>?): Int = proc(procs, 211, "ESENT.dll", "JetFreeBuffer").toCPointer<CFunction<(Long) -> Int>>()!!(address(pbBuf))

fun JetFreeBuffer(pbBuf: CValuesRef<*>?): Int = memScoped { JetFreeBuffer(pbBuf?.getPointer(this)) }

fun JetSetLS(sesid: ULong, tableid: ULong, ls: ULong, grbit: UInt): Int = proc(procs, 212, "ESENT.dll", "JetSetLS").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), ls.toLong(), grbit.toInt())

fun JetGetLS(sesid: ULong, tableid: ULong, pls: CPointer<*>?, grbit: UInt): Int = proc(procs, 213, "ESENT.dll", "JetGetLS").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(sesid.toLong(), tableid.toLong(), address(pls), grbit.toInt())

fun JetGetLS(sesid: ULong, tableid: ULong, pls: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetGetLS(sesid, tableid, pls?.getPointer(this), grbit) }

fun JetOSSnapshotPrepare(psnapId: CPointer<*>?, grbit: UInt): Int = proc(procs, 214, "ESENT.dll", "JetOSSnapshotPrepare").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(psnapId), grbit.toInt())

fun JetOSSnapshotPrepare(psnapId: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetOSSnapshotPrepare(psnapId?.getPointer(this), grbit) }

fun JetOSSnapshotPrepareInstance(snapId: ULong, instance: ULong, grbit: UInt): Int = proc(procs, 215, "ESENT.dll", "JetOSSnapshotPrepareInstance").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(snapId.toLong(), instance.toLong(), grbit.toInt())

fun JetOSSnapshotFreezeA(snapId: ULong, pcInstanceInfo: CPointer<*>?, paInstanceInfo: CPointer<*>?, grbit: UInt): Int = proc(procs, 216, "ESENT.dll", "JetOSSnapshotFreezeA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(snapId.toLong(), address(pcInstanceInfo), address(paInstanceInfo), grbit.toInt())

fun JetOSSnapshotFreezeA(snapId: ULong, pcInstanceInfo: CValuesRef<*>?, paInstanceInfo: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetOSSnapshotFreezeA(snapId, pcInstanceInfo?.getPointer(this), paInstanceInfo?.getPointer(this), grbit) }

fun JetOSSnapshotFreezeW(snapId: ULong, pcInstanceInfo: CPointer<*>?, paInstanceInfo: CPointer<*>?, grbit: UInt): Int = proc(procs, 217, "ESENT.dll", "JetOSSnapshotFreezeW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(snapId.toLong(), address(pcInstanceInfo), address(paInstanceInfo), grbit.toInt())

fun JetOSSnapshotFreezeW(snapId: ULong, pcInstanceInfo: CValuesRef<*>?, paInstanceInfo: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetOSSnapshotFreezeW(snapId, pcInstanceInfo?.getPointer(this), paInstanceInfo?.getPointer(this), grbit) }

fun JetOSSnapshotThaw(snapId: ULong, grbit: UInt): Int = proc(procs, 218, "ESENT.dll", "JetOSSnapshotThaw").toCPointer<CFunction<(Long, Int) -> Int>>()!!(snapId.toLong(), grbit.toInt())

fun JetOSSnapshotAbort(snapId: ULong, grbit: UInt): Int = proc(procs, 219, "ESENT.dll", "JetOSSnapshotAbort").toCPointer<CFunction<(Long, Int) -> Int>>()!!(snapId.toLong(), grbit.toInt())

fun JetOSSnapshotTruncateLog(snapId: ULong, grbit: UInt): Int = proc(procs, 220, "ESENT.dll", "JetOSSnapshotTruncateLog").toCPointer<CFunction<(Long, Int) -> Int>>()!!(snapId.toLong(), grbit.toInt())

fun JetOSSnapshotTruncateLogInstance(snapId: ULong, instance: ULong, grbit: UInt): Int = proc(procs, 221, "ESENT.dll", "JetOSSnapshotTruncateLogInstance").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(snapId.toLong(), instance.toLong(), grbit.toInt())

fun JetOSSnapshotGetFreezeInfoA(snapId: ULong, pcInstanceInfo: CPointer<*>?, paInstanceInfo: CPointer<*>?, grbit: UInt): Int = proc(procs, 222, "ESENT.dll", "JetOSSnapshotGetFreezeInfoA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(snapId.toLong(), address(pcInstanceInfo), address(paInstanceInfo), grbit.toInt())

fun JetOSSnapshotGetFreezeInfoA(snapId: ULong, pcInstanceInfo: CValuesRef<*>?, paInstanceInfo: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetOSSnapshotGetFreezeInfoA(snapId, pcInstanceInfo?.getPointer(this), paInstanceInfo?.getPointer(this), grbit) }

fun JetOSSnapshotGetFreezeInfoW(snapId: ULong, pcInstanceInfo: CPointer<*>?, paInstanceInfo: CPointer<*>?, grbit: UInt): Int = proc(procs, 223, "ESENT.dll", "JetOSSnapshotGetFreezeInfoW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(snapId.toLong(), address(pcInstanceInfo), address(paInstanceInfo), grbit.toInt())

fun JetOSSnapshotGetFreezeInfoW(snapId: ULong, pcInstanceInfo: CValuesRef<*>?, paInstanceInfo: CValuesRef<*>?, grbit: UInt): Int = memScoped { JetOSSnapshotGetFreezeInfoW(snapId, pcInstanceInfo?.getPointer(this), paInstanceInfo?.getPointer(this), grbit) }

fun JetOSSnapshotEnd(snapId: ULong, grbit: UInt): Int = proc(procs, 224, "ESENT.dll", "JetOSSnapshotEnd").toCPointer<CFunction<(Long, Int) -> Int>>()!!(snapId.toLong(), grbit.toInt())

fun JetConfigureProcessForCrashDump(grbit: UInt): Int = proc(procs, 225, "ESENT.dll", "JetConfigureProcessForCrashDump").toCPointer<CFunction<(Int) -> Int>>()!!(grbit.toInt())

fun JetGetErrorInfoW(pvContext: CPointer<*>?, pvResult: CPointer<*>?, cbMax: UInt, InfoLevel: UInt, grbit: UInt): Int = proc(procs, 226, "ESENT.dll", "JetGetErrorInfoW").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(pvContext), address(pvResult), cbMax.toInt(), InfoLevel.toInt(), grbit.toInt())

fun JetGetErrorInfoW(pvContext: CValuesRef<*>?, pvResult: CValuesRef<*>?, cbMax: UInt, InfoLevel: UInt, grbit: UInt): Int = memScoped { JetGetErrorInfoW(pvContext?.getPointer(this), pvResult?.getPointer(this), cbMax, InfoLevel, grbit) }

fun JetSetSessionParameter(sesid: ULong, sesparamid: UInt, pvParam: CPointer<*>?, cbParam: UInt): Int = proc(procs, 227, "ESENT.dll", "JetSetSessionParameter").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(sesid.toLong(), sesparamid.toInt(), address(pvParam), cbParam.toInt())

fun JetSetSessionParameter(sesid: ULong, sesparamid: UInt, pvParam: CValuesRef<*>?, cbParam: UInt): Int = memScoped { JetSetSessionParameter(sesid, sesparamid, pvParam?.getPointer(this), cbParam) }

fun JetGetSessionParameter(sesid: ULong, sesparamid: UInt, pvParam: CPointer<*>?, cbParamMax: UInt, pcbParamActual: CPointer<*>?): Int = proc(procs, 228, "ESENT.dll", "JetGetSessionParameter").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(sesid.toLong(), sesparamid.toInt(), address(pvParam), cbParamMax.toInt(), address(pcbParamActual))

fun JetGetSessionParameter(sesid: ULong, sesparamid: UInt, pvParam: CValuesRef<*>?, cbParamMax: UInt, pcbParamActual: CValuesRef<*>?): Int = memScoped { JetGetSessionParameter(sesid, sesparamid, pvParam?.getPointer(this), cbParamMax, pcbParamActual?.getPointer(this)) }

class JET_BKINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        val logtimeMark: JET_LOGTIME get() = memberAt(0L)
        val bklogtimeMark: JET_BKLOGTIME get() = memberAt(0L)
    }

    val lgposMark: JET_LGPOS get() = memberAt(0L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    var genLow: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var genHigh: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class JET_BKLOGTIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        var bFiller1: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        var bFiller2: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var bSeconds: Byte
        get() = memberAt<ByteVar>(0L).value
        set(value) {
            memberAt<ByteVar>(0L).value = value
        }
    var bMinutes: Byte
        get() = memberAt<ByteVar>(1L).value
        set(value) {
            memberAt<ByteVar>(1L).value = value
        }
    var bHours: Byte
        get() = memberAt<ByteVar>(2L).value
        set(value) {
            memberAt<ByteVar>(2L).value = value
        }
    var bDay: Byte
        get() = memberAt<ByteVar>(3L).value
        set(value) {
            memberAt<ByteVar>(3L).value = value
        }
    var bMonth: Byte
        get() = memberAt<ByteVar>(4L).value
        set(value) {
            memberAt<ByteVar>(4L).value = value
        }
    var bYear: Byte
        get() = memberAt<ByteVar>(5L).value
        set(value) {
            memberAt<ByteVar>(5L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(6L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(7L)
}

class JET_COLUMNBASE_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(540, 4)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var columnid: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var coltyp: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var wCountry: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var langid: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var cp: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var wFiller: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var cbMax: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val szBaseTableName: CPointer<ByteVar> get() = arrayMemberAt(28L)
    val szBaseColumnName: CPointer<ByteVar> get() = arrayMemberAt(284L)
}

class JET_COLUMNBASE_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1052, 4)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var columnid: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var coltyp: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var wCountry: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var langid: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var cp: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var wFiller: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var cbMax: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val szBaseTableName: CPointer<UShortVar> get() = arrayMemberAt(28L)
    val szBaseColumnName: CPointer<UShortVar> get() = arrayMemberAt(540L)
}

class JET_COLUMNCREATE_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szColumnName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var coltyp: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbMax: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pvDefault: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cbDefault: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var cp: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var columnid: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var err: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
}

class JET_COLUMNCREATE_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szColumnName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var coltyp: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbMax: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pvDefault: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cbDefault: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var cp: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var columnid: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var err: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
}

class JET_COLUMNDEF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var columnid: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var coltyp: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var wCountry: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var langid: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var cp: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var wCollate: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var cbMax: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class JET_COLUMNLIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var tableid: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var cRecord: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var columnidPresentationOrder: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var columnidcolumnname: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var columnidcolumnid: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var columnidcoltyp: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var columnidCountry: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var columnidLangid: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var columnidCp: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var columnidCollate: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var columnidcbMax: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var columnidgrbit: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var columnidDefault: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var columnidBaseTableName: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var columnidBaseColumnName: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var columnidDefinitionName: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class JET_COMMIT_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val signLog: JET_SIGNATURE get() = memberAt(0L)
    var reserved: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var commitId: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
}

class JET_CONDITIONALCOLUMN_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szColumnName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class JET_CONDITIONALCOLUMN_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szColumnName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class JET_CONVERT_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var fFlags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var szOldDll: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class JET_CONVERT_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var fFlags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var szOldDll: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class JET_DBINFOMISC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(216, 4)

    var ulVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulUpdate: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val signDb: JET_SIGNATURE get() = memberAt(8L)
    var dbstate: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val lgposConsistent: JET_LGPOS get() = memberAt(40L)
    val logtimeConsistent: JET_LOGTIME get() = memberAt(48L)
    val logtimeAttach: JET_LOGTIME get() = memberAt(56L)
    val lgposAttach: JET_LGPOS get() = memberAt(64L)
    val logtimeDetach: JET_LOGTIME get() = memberAt(72L)
    val lgposDetach: JET_LGPOS get() = memberAt(80L)
    val signLog: JET_SIGNATURE get() = memberAt(88L)
    val bkinfoFullPrev: JET_BKINFO get() = memberAt(116L)
    val bkinfoIncPrev: JET_BKINFO get() = memberAt(140L)
    val bkinfoFullCur: JET_BKINFO get() = memberAt(164L)
    var fShadowingDisabled: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
    var fUpgradeDb: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
    var dwMajorVersion: UInt
        get() = memberAt<UIntVar>(196L).value
        set(value) {
            memberAt<UIntVar>(196L).value = value
        }
    var dwMinorVersion: UInt
        get() = memberAt<UIntVar>(200L).value
        set(value) {
            memberAt<UIntVar>(200L).value = value
        }
    var dwBuildNumber: UInt
        get() = memberAt<UIntVar>(204L).value
        set(value) {
            memberAt<UIntVar>(204L).value = value
        }
    var lSPNumber: Int
        get() = memberAt<IntVar>(208L).value
        set(value) {
            memberAt<IntVar>(208L).value = value
        }
    var cbPageSize: UInt
        get() = memberAt<UIntVar>(212L).value
        set(value) {
            memberAt<UIntVar>(212L).value = value
        }
}

class JET_DBINFOMISC2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(296, 4)

    var ulVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulUpdate: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val signDb: JET_SIGNATURE get() = memberAt(8L)
    var dbstate: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val lgposConsistent: JET_LGPOS get() = memberAt(40L)
    val logtimeConsistent: JET_LOGTIME get() = memberAt(48L)
    val logtimeAttach: JET_LOGTIME get() = memberAt(56L)
    val lgposAttach: JET_LGPOS get() = memberAt(64L)
    val logtimeDetach: JET_LOGTIME get() = memberAt(72L)
    val lgposDetach: JET_LGPOS get() = memberAt(80L)
    val signLog: JET_SIGNATURE get() = memberAt(88L)
    val bkinfoFullPrev: JET_BKINFO get() = memberAt(116L)
    val bkinfoIncPrev: JET_BKINFO get() = memberAt(140L)
    val bkinfoFullCur: JET_BKINFO get() = memberAt(164L)
    var fShadowingDisabled: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
    var fUpgradeDb: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
    var dwMajorVersion: UInt
        get() = memberAt<UIntVar>(196L).value
        set(value) {
            memberAt<UIntVar>(196L).value = value
        }
    var dwMinorVersion: UInt
        get() = memberAt<UIntVar>(200L).value
        set(value) {
            memberAt<UIntVar>(200L).value = value
        }
    var dwBuildNumber: UInt
        get() = memberAt<UIntVar>(204L).value
        set(value) {
            memberAt<UIntVar>(204L).value = value
        }
    var lSPNumber: Int
        get() = memberAt<IntVar>(208L).value
        set(value) {
            memberAt<IntVar>(208L).value = value
        }
    var cbPageSize: UInt
        get() = memberAt<UIntVar>(212L).value
        set(value) {
            memberAt<UIntVar>(212L).value = value
        }
    var genMinRequired: UInt
        get() = memberAt<UIntVar>(216L).value
        set(value) {
            memberAt<UIntVar>(216L).value = value
        }
    var genMaxRequired: UInt
        get() = memberAt<UIntVar>(220L).value
        set(value) {
            memberAt<UIntVar>(220L).value = value
        }
    val logtimeGenMaxCreate: JET_LOGTIME get() = memberAt(224L)
    var ulRepairCount: UInt
        get() = memberAt<UIntVar>(232L).value
        set(value) {
            memberAt<UIntVar>(232L).value = value
        }
    val logtimeRepair: JET_LOGTIME get() = memberAt(236L)
    var ulRepairCountOld: UInt
        get() = memberAt<UIntVar>(244L).value
        set(value) {
            memberAt<UIntVar>(244L).value = value
        }
    var ulECCFixSuccess: UInt
        get() = memberAt<UIntVar>(248L).value
        set(value) {
            memberAt<UIntVar>(248L).value = value
        }
    val logtimeECCFixSuccess: JET_LOGTIME get() = memberAt(252L)
    var ulECCFixSuccessOld: UInt
        get() = memberAt<UIntVar>(260L).value
        set(value) {
            memberAt<UIntVar>(260L).value = value
        }
    var ulECCFixFail: UInt
        get() = memberAt<UIntVar>(264L).value
        set(value) {
            memberAt<UIntVar>(264L).value = value
        }
    val logtimeECCFixFail: JET_LOGTIME get() = memberAt(268L)
    var ulECCFixFailOld: UInt
        get() = memberAt<UIntVar>(276L).value
        set(value) {
            memberAt<UIntVar>(276L).value = value
        }
    var ulBadChecksum: UInt
        get() = memberAt<UIntVar>(280L).value
        set(value) {
            memberAt<UIntVar>(280L).value = value
        }
    val logtimeBadChecksum: JET_LOGTIME get() = memberAt(284L)
    var ulBadChecksumOld: UInt
        get() = memberAt<UIntVar>(292L).value
        set(value) {
            memberAt<UIntVar>(292L).value = value
        }
}

class JET_DBINFOMISC3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(300, 4)

    var ulVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulUpdate: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val signDb: JET_SIGNATURE get() = memberAt(8L)
    var dbstate: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val lgposConsistent: JET_LGPOS get() = memberAt(40L)
    val logtimeConsistent: JET_LOGTIME get() = memberAt(48L)
    val logtimeAttach: JET_LOGTIME get() = memberAt(56L)
    val lgposAttach: JET_LGPOS get() = memberAt(64L)
    val logtimeDetach: JET_LOGTIME get() = memberAt(72L)
    val lgposDetach: JET_LGPOS get() = memberAt(80L)
    val signLog: JET_SIGNATURE get() = memberAt(88L)
    val bkinfoFullPrev: JET_BKINFO get() = memberAt(116L)
    val bkinfoIncPrev: JET_BKINFO get() = memberAt(140L)
    val bkinfoFullCur: JET_BKINFO get() = memberAt(164L)
    var fShadowingDisabled: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
    var fUpgradeDb: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
    var dwMajorVersion: UInt
        get() = memberAt<UIntVar>(196L).value
        set(value) {
            memberAt<UIntVar>(196L).value = value
        }
    var dwMinorVersion: UInt
        get() = memberAt<UIntVar>(200L).value
        set(value) {
            memberAt<UIntVar>(200L).value = value
        }
    var dwBuildNumber: UInt
        get() = memberAt<UIntVar>(204L).value
        set(value) {
            memberAt<UIntVar>(204L).value = value
        }
    var lSPNumber: Int
        get() = memberAt<IntVar>(208L).value
        set(value) {
            memberAt<IntVar>(208L).value = value
        }
    var cbPageSize: UInt
        get() = memberAt<UIntVar>(212L).value
        set(value) {
            memberAt<UIntVar>(212L).value = value
        }
    var genMinRequired: UInt
        get() = memberAt<UIntVar>(216L).value
        set(value) {
            memberAt<UIntVar>(216L).value = value
        }
    var genMaxRequired: UInt
        get() = memberAt<UIntVar>(220L).value
        set(value) {
            memberAt<UIntVar>(220L).value = value
        }
    val logtimeGenMaxCreate: JET_LOGTIME get() = memberAt(224L)
    var ulRepairCount: UInt
        get() = memberAt<UIntVar>(232L).value
        set(value) {
            memberAt<UIntVar>(232L).value = value
        }
    val logtimeRepair: JET_LOGTIME get() = memberAt(236L)
    var ulRepairCountOld: UInt
        get() = memberAt<UIntVar>(244L).value
        set(value) {
            memberAt<UIntVar>(244L).value = value
        }
    var ulECCFixSuccess: UInt
        get() = memberAt<UIntVar>(248L).value
        set(value) {
            memberAt<UIntVar>(248L).value = value
        }
    val logtimeECCFixSuccess: JET_LOGTIME get() = memberAt(252L)
    var ulECCFixSuccessOld: UInt
        get() = memberAt<UIntVar>(260L).value
        set(value) {
            memberAt<UIntVar>(260L).value = value
        }
    var ulECCFixFail: UInt
        get() = memberAt<UIntVar>(264L).value
        set(value) {
            memberAt<UIntVar>(264L).value = value
        }
    val logtimeECCFixFail: JET_LOGTIME get() = memberAt(268L)
    var ulECCFixFailOld: UInt
        get() = memberAt<UIntVar>(276L).value
        set(value) {
            memberAt<UIntVar>(276L).value = value
        }
    var ulBadChecksum: UInt
        get() = memberAt<UIntVar>(280L).value
        set(value) {
            memberAt<UIntVar>(280L).value = value
        }
    val logtimeBadChecksum: JET_LOGTIME get() = memberAt(284L)
    var ulBadChecksumOld: UInt
        get() = memberAt<UIntVar>(292L).value
        set(value) {
            memberAt<UIntVar>(292L).value = value
        }
    var genCommitted: UInt
        get() = memberAt<UIntVar>(296L).value
        set(value) {
            memberAt<UIntVar>(296L).value = value
        }
}

class JET_DBINFOMISC4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(348, 4)

    var ulVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulUpdate: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val signDb: JET_SIGNATURE get() = memberAt(8L)
    var dbstate: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val lgposConsistent: JET_LGPOS get() = memberAt(40L)
    val logtimeConsistent: JET_LOGTIME get() = memberAt(48L)
    val logtimeAttach: JET_LOGTIME get() = memberAt(56L)
    val lgposAttach: JET_LGPOS get() = memberAt(64L)
    val logtimeDetach: JET_LOGTIME get() = memberAt(72L)
    val lgposDetach: JET_LGPOS get() = memberAt(80L)
    val signLog: JET_SIGNATURE get() = memberAt(88L)
    val bkinfoFullPrev: JET_BKINFO get() = memberAt(116L)
    val bkinfoIncPrev: JET_BKINFO get() = memberAt(140L)
    val bkinfoFullCur: JET_BKINFO get() = memberAt(164L)
    var fShadowingDisabled: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
    var fUpgradeDb: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
    var dwMajorVersion: UInt
        get() = memberAt<UIntVar>(196L).value
        set(value) {
            memberAt<UIntVar>(196L).value = value
        }
    var dwMinorVersion: UInt
        get() = memberAt<UIntVar>(200L).value
        set(value) {
            memberAt<UIntVar>(200L).value = value
        }
    var dwBuildNumber: UInt
        get() = memberAt<UIntVar>(204L).value
        set(value) {
            memberAt<UIntVar>(204L).value = value
        }
    var lSPNumber: Int
        get() = memberAt<IntVar>(208L).value
        set(value) {
            memberAt<IntVar>(208L).value = value
        }
    var cbPageSize: UInt
        get() = memberAt<UIntVar>(212L).value
        set(value) {
            memberAt<UIntVar>(212L).value = value
        }
    var genMinRequired: UInt
        get() = memberAt<UIntVar>(216L).value
        set(value) {
            memberAt<UIntVar>(216L).value = value
        }
    var genMaxRequired: UInt
        get() = memberAt<UIntVar>(220L).value
        set(value) {
            memberAt<UIntVar>(220L).value = value
        }
    val logtimeGenMaxCreate: JET_LOGTIME get() = memberAt(224L)
    var ulRepairCount: UInt
        get() = memberAt<UIntVar>(232L).value
        set(value) {
            memberAt<UIntVar>(232L).value = value
        }
    val logtimeRepair: JET_LOGTIME get() = memberAt(236L)
    var ulRepairCountOld: UInt
        get() = memberAt<UIntVar>(244L).value
        set(value) {
            memberAt<UIntVar>(244L).value = value
        }
    var ulECCFixSuccess: UInt
        get() = memberAt<UIntVar>(248L).value
        set(value) {
            memberAt<UIntVar>(248L).value = value
        }
    val logtimeECCFixSuccess: JET_LOGTIME get() = memberAt(252L)
    var ulECCFixSuccessOld: UInt
        get() = memberAt<UIntVar>(260L).value
        set(value) {
            memberAt<UIntVar>(260L).value = value
        }
    var ulECCFixFail: UInt
        get() = memberAt<UIntVar>(264L).value
        set(value) {
            memberAt<UIntVar>(264L).value = value
        }
    val logtimeECCFixFail: JET_LOGTIME get() = memberAt(268L)
    var ulECCFixFailOld: UInt
        get() = memberAt<UIntVar>(276L).value
        set(value) {
            memberAt<UIntVar>(276L).value = value
        }
    var ulBadChecksum: UInt
        get() = memberAt<UIntVar>(280L).value
        set(value) {
            memberAt<UIntVar>(280L).value = value
        }
    val logtimeBadChecksum: JET_LOGTIME get() = memberAt(284L)
    var ulBadChecksumOld: UInt
        get() = memberAt<UIntVar>(292L).value
        set(value) {
            memberAt<UIntVar>(292L).value = value
        }
    var genCommitted: UInt
        get() = memberAt<UIntVar>(296L).value
        set(value) {
            memberAt<UIntVar>(296L).value = value
        }
    val bkinfoCopyPrev: JET_BKINFO get() = memberAt(300L)
    val bkinfoDiffPrev: JET_BKINFO get() = memberAt(324L)
}

class JET_DBINFOUPGRADE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var ulFlags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbFilesizeLow: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbFilesizeHigh: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbFreeSpaceRequiredLow: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbFreeSpaceRequiredHigh: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var csecToUpgrade: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(24L)
}

class JET_ENUMCOLUMN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var cEnumColumnValue: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var rgEnumColumnValue: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var cbData: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var pvData: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
        val Anonymous2: _Anonymous2_e__Struct get() = memberAt(0L)
    }

    var columnid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var err: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class JET_ENUMCOLUMNID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var columnid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ctagSequence: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var rgtagSequence: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class JET_ENUMCOLUMNVALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var itagSequence: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var err: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pvData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias JET_ERRCAT = Int

const val JET_errcatUnknown: Int = 0

const val JET_errcatError: Int = 1

const val JET_errcatOperation: Int = 2

const val JET_errcatFatal: Int = 3

const val JET_errcatIO: Int = 4

const val JET_errcatResource: Int = 5

const val JET_errcatMemory: Int = 6

const val JET_errcatQuota: Int = 7

const val JET_errcatDisk: Int = 8

const val JET_errcatData: Int = 9

const val JET_errcatCorruption: Int = 10

const val JET_errcatInconsistent: Int = 11

const val JET_errcatFragmentation: Int = 12

const val JET_errcatApi: Int = 13

const val JET_errcatUsage: Int = 14

const val JET_errcatState: Int = 15

const val JET_errcatObsolete: Int = 16

const val JET_errcatMax: Int = 17

class JET_ERRINFOBASIC_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 4)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var errValue: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var errcatMostSpecific: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val rgCategoricalHierarchy: CPointer<UByteVar> get() = arrayMemberAt(12L)
    var lSourceLine: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val rgszSourceFile: CPointer<UShortVar> get() = arrayMemberAt(24L)
}

typealias JET_INDEXCHECKING = Int

const val JET_IndexCheckingOff: Int = 0

const val JET_IndexCheckingOn: Int = 1

const val JET_IndexCheckingDeferToOpenTable: Int = 2

const val JET_IndexCheckingMax: Int = 3

class JET_INDEXCREATE2_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var lcid: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var pidxunicode: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var cbVarSegMac: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ptuplelimits: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szIndexName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbKey: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ulDensity: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(40L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(48L)
    var rgconditionalcolumn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cConditionalColumn: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var err: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var cbKeyMost: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var pSpacehints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class JET_INDEXCREATE2_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var lcid: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var pidxunicode: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var cbVarSegMac: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ptuplelimits: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szIndexName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbKey: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ulDensity: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(40L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(48L)
    var rgconditionalcolumn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cConditionalColumn: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var err: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var cbKeyMost: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var pSpacehints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class JET_INDEXCREATE3_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var cbVarSegMac: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ptuplelimits: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szIndexName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbKey: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ulDensity: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pidxunicode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(48L)
    var rgconditionalcolumn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cConditionalColumn: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var err: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var cbKeyMost: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var pSpacehints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class JET_INDEXCREATE3_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var cbVarSegMac: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ptuplelimits: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szIndexName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbKey: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ulDensity: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pidxunicode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(48L)
    var rgconditionalcolumn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cConditionalColumn: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var err: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var cbKeyMost: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var pSpacehints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class JET_INDEXCREATE_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var lcid: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var pidxunicode: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var cbVarSegMac: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ptuplelimits: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szIndexName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbKey: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ulDensity: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(40L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(48L)
    var rgconditionalcolumn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cConditionalColumn: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var err: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var cbKeyMost: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class JET_INDEXCREATE_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var lcid: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var pidxunicode: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var cbVarSegMac: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ptuplelimits: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szIndexName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbKey: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ulDensity: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(40L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(48L)
    var rgconditionalcolumn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cConditionalColumn: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var err: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var cbKeyMost: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class JET_INDEXID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val rgbIndexId: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class JET_INDEXLIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var tableid: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var cRecord: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var columnidindexname: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var columnidgrbitIndex: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var columnidcKey: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var columnidcEntry: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var columnidcPage: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var columnidcColumn: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var columnidiColumn: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var columnidcolumnid: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var columnidcoltyp: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var columnidCountry: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var columnidLangid: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var columnidCp: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var columnidCollate: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var columnidgrbitColumn: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var columnidcolumnname: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var columnidLCMapFlags: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
}

class JET_INDEXRANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var tableid: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class JET_INDEX_COLUMN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var columnid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var relop: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pv: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cb: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class JET_INDEX_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var rgStartColumns: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cStartColumns: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var rgEndColumns: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cEndColumns: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias JET_INSTANCE = ULong

class JET_INSTANCE_INFO_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var hInstanceId: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var szInstanceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cDatabases: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var szDatabaseFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var szDatabaseDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var szDatabaseSLVFileName_Obsolete: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class JET_INSTANCE_INFO_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var hInstanceId: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var szInstanceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cDatabases: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var szDatabaseFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var szDatabaseDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var szDatabaseSLVFileName_Obsolete: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class JET_LGPOS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var ib: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var isec: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var lGeneration: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class JET_LOGINFO_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulGenLow: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulGenHigh: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val szBaseName: CPointer<ByteVar> get() = arrayMemberAt(12L)
}

class JET_LOGINFO_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulGenLow: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulGenHigh: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val szBaseName: CPointer<UShortVar> get() = arrayMemberAt(12L)
}

class JET_LOGTIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        var bFiller1: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        var bFiller2: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var bSeconds: Byte
        get() = memberAt<ByteVar>(0L).value
        set(value) {
            memberAt<ByteVar>(0L).value = value
        }
    var bMinutes: Byte
        get() = memberAt<ByteVar>(1L).value
        set(value) {
            memberAt<ByteVar>(1L).value = value
        }
    var bHours: Byte
        get() = memberAt<ByteVar>(2L).value
        set(value) {
            memberAt<ByteVar>(2L).value = value
        }
    var bDay: Byte
        get() = memberAt<ByteVar>(3L).value
        set(value) {
            memberAt<ByteVar>(3L).value = value
        }
    var bMonth: Byte
        get() = memberAt<ByteVar>(4L).value
        set(value) {
            memberAt<ByteVar>(4L).value = value
        }
    var bYear: Byte
        get() = memberAt<ByteVar>(5L).value
        set(value) {
            memberAt<ByteVar>(5L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(6L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(7L)
}

typealias JET_LS = ULong

class JET_OBJECTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var objtyp: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dtCreate: Double
        get() = memberAt<DoubleVar>(8L).value
        set(value) {
            memberAt<DoubleVar>(8L).value = value
        }
    var dtUpdate: Double
        get() = memberAt<DoubleVar>(16L).value
        set(value) {
            memberAt<DoubleVar>(16L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var cRecord: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var cPage: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class JET_OBJECTLIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var tableid: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var cRecord: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var columnidcontainername: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var columnidobjectname: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var columnidobjtyp: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var columniddtCreate: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var columniddtUpdate: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var columnidgrbit: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var columnidflags: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var columnidcRecord: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var columnidcPage: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
}

class JET_OPENTEMPORARYTABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var prgcolumndef: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ccolumn: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pidxunicode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var prgcolumnid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cbKeyMost: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var cbVarSegMac: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var tableid: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
}

class JET_OPENTEMPORARYTABLE2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var prgcolumndef: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ccolumn: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pidxunicode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var prgcolumnid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cbKeyMost: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var cbVarSegMac: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var tableid: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
}

class JET_OPERATIONCONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ulUserID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var nOperationID: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var nOperationType: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var nClientType: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var fFlags: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
}

typealias JET_OSSNAPID = ULong

class JET_RECORDLIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var tableid: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var cRecord: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var columnidBookmark: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class JET_RECPOS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var centriesLT: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var centriesInRange: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var centriesTotal: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class JET_RECPOS2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var centriesLTDeprecated: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var centriesInRangeDeprecated: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var centriesTotalDeprecated: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var centriesLT: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var centriesTotal: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class JET_RECSIZE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cbData: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var cbLongValueData: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var cbOverhead: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var cbLongValueOverhead: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var cNonTaggedColumns: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var cTaggedColumns: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var cLongValues: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var cMultiValues: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
}

class JET_RECSIZE2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var cbData: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var cbLongValueData: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var cbOverhead: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var cbLongValueOverhead: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var cNonTaggedColumns: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var cTaggedColumns: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var cLongValues: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var cMultiValues: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var cCompressedColumns: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var cbDataCompressed: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var cbLongValueDataCompressed: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
}

typealias JET_RELOP = Int

const val JET_relopEquals: Int = 0

const val JET_relopPrefixEquals: Int = 1

const val JET_relopNotEquals: Int = 2

const val JET_relopLessThanOrEqual: Int = 3

const val JET_relopLessThan: Int = 4

const val JET_relopGreaterThanOrEqual: Int = 5

const val JET_relopGreaterThan: Int = 6

const val JET_relopBitmaskEqualsZero: Int = 7

const val JET_relopBitmaskNotEqualsZero: Int = 8

class JET_RETINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ibLongValue: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var itagSequence: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var columnidNextTagged: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class JET_RETRIEVECOLUMN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var columnid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pvData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbActual: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ibLongValue: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var itagSequence: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var columnidNextTagged: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var err: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
}

class JET_RSTINFO_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgrstmap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var crstmap: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val lgposStop: JET_LGPOS get() = memberAt(20L)
    val logtimeStop: JET_LOGTIME get() = memberAt(28L)
    var pfnStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class JET_RSTINFO_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rgrstmap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var crstmap: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val lgposStop: JET_LGPOS get() = memberAt(20L)
    val logtimeStop: JET_LOGTIME get() = memberAt(28L)
    var pfnStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class JET_RSTMAP_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var szDatabaseName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var szNewDatabaseName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class JET_RSTMAP_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var szDatabaseName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var szNewDatabaseName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias JET_SESID = ULong

class JET_SETCOLUMN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var columnid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pvData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ibLongValue: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var itagSequence: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var err: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class JET_SETINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ibLongValue: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var itagSequence: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class JET_SETSYSPARAM_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var paramid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lParam: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var sz: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var err: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class JET_SETSYSPARAM_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var paramid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lParam: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var sz: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var err: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class JET_SIGNATURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    var ulRandom: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val logtimeCreate: JET_LOGTIME get() = memberAt(4L)
    val szComputerName: CPointer<ByteVar> get() = arrayMemberAt(12L)
}

class JET_SNPROG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cunitDone: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cunitTotal: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class JET_SPACEHINTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulInitialDensity: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbInitial: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ulMaintDensity: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ulGrowth: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cbMinExtent: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cbMaxExtent: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class JET_TABLECREATE2_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szTableName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szTemplateTableName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ulPages: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulDensity: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var rgcolumncreate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cColumns: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var rgindexcreate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cIndexes: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var szCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var cbtyp: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var tableid: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var cCreated: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
}

class JET_TABLECREATE2_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szTableName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szTemplateTableName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ulPages: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulDensity: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var rgcolumncreate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cColumns: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var rgindexcreate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cIndexes: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var szCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var cbtyp: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var tableid: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var cCreated: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
}

class JET_TABLECREATE3_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szTableName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szTemplateTableName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ulPages: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulDensity: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var rgcolumncreate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cColumns: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var rgindexcreate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cIndexes: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var szCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var cbtyp: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var pSeqSpacehints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pLVSpacehints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var cbSeparateLV: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var tableid: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var cCreated: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
}

class JET_TABLECREATE3_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szTableName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szTemplateTableName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ulPages: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulDensity: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var rgcolumncreate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cColumns: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var rgindexcreate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cIndexes: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var szCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var cbtyp: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var pSeqSpacehints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pLVSpacehints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var cbSeparateLV: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var tableid: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var cCreated: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
}

class JET_TABLECREATE4_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szTableName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szTemplateTableName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ulPages: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulDensity: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var rgcolumncreate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cColumns: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var rgindexcreate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cIndexes: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var szCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var cbtyp: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var pSeqSpacehints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pLVSpacehints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var cbSeparateLV: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var tableid: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var cCreated: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
}

class JET_TABLECREATE4_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szTableName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szTemplateTableName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ulPages: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulDensity: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var rgcolumncreate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cColumns: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var rgindexcreate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cIndexes: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var szCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var cbtyp: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var pSeqSpacehints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pLVSpacehints: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var cbSeparateLV: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var tableid: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var cCreated: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
}

class JET_TABLECREATE_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szTableName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szTemplateTableName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ulPages: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulDensity: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var rgcolumncreate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cColumns: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var rgindexcreate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cIndexes: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var tableid: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var cCreated: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class JET_TABLECREATE_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szTableName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szTemplateTableName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ulPages: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulDensity: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var rgcolumncreate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cColumns: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var rgindexcreate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cIndexes: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var grbit: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var tableid: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var cCreated: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class JET_THREADSTATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cPageReferenced: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cPageRead: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cPagePreread: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cPageDirtied: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cPageRedirtied: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cLogRecord: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cbLogRecord: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class JET_THREADSTATS2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cPageReferenced: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cPageRead: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cPagePreread: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cPageDirtied: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cPageRedirtied: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cLogRecord: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cbLogRecord: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var cusecPageCacheMiss: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var cPageCacheMiss: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class JET_TUPLELIMITS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var chLengthMin: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var chLengthMax: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var chToIndexMax: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cchIncrement: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ichStart: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class JET_UNICODEINDEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var lcid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMapFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class JET_UNICODEINDEX2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var szLocaleName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwMapFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class JET_USERDEFINEDDEFAULT_A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var szCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pbUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbUserData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var szDependantColumns: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class JET_USERDEFINEDDEFAULT_W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var szCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pbUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbUserData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var szDependantColumns: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

