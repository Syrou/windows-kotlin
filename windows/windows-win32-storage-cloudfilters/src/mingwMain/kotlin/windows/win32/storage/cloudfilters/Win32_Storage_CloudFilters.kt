@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.cloudfilters

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(36)

const val CF_REQUEST_KEY_DEFAULT: UInt = 0x0u

const val CF_PLACEHOLDER_MAX_FILE_IDENTITY_LENGTH: UInt = 0x1000u

const val CF_MAX_PRIORITY_HINT: UInt = 0xfu

const val CF_MAX_PROVIDER_NAME_LENGTH: UInt = 0xffu

const val CF_MAX_PROVIDER_VERSION_LENGTH: UInt = 0xffu

fun CfGetPlatformInfo(PlatformVersion: CPointer<*>?): Int = proc(procs, 0, "cldapi.dll", "CfGetPlatformInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(PlatformVersion))

fun CfGetPlatformInfo(PlatformVersion: CValuesRef<*>?): Int = memScoped { CfGetPlatformInfo(PlatformVersion?.getPointer(this)) }

fun CfRegisterSyncRoot(SyncRootPath: CPointer<*>?, Registration: CPointer<*>?, Policies: CPointer<*>?, RegisterFlags: Int): Int = proc(procs, 1, "cldapi.dll", "CfRegisterSyncRoot").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(SyncRootPath), address(Registration), address(Policies), RegisterFlags)

fun CfRegisterSyncRoot(SyncRootPath: CValuesRef<*>?, Registration: CValuesRef<*>?, Policies: CValuesRef<*>?, RegisterFlags: Int): Int = memScoped { CfRegisterSyncRoot(SyncRootPath?.getPointer(this), Registration?.getPointer(this), Policies?.getPointer(this), RegisterFlags) }

fun CfUnregisterSyncRoot(SyncRootPath: CPointer<*>?): Int = proc(procs, 2, "cldapi.dll", "CfUnregisterSyncRoot").toCPointer<CFunction<(Long) -> Int>>()!!(address(SyncRootPath))

fun CfUnregisterSyncRoot(SyncRootPath: CValuesRef<*>?): Int = memScoped { CfUnregisterSyncRoot(SyncRootPath?.getPointer(this)) }

fun CfConnectSyncRoot(SyncRootPath: CPointer<*>?, CallbackTable: CPointer<*>?, CallbackContext: CPointer<*>?, ConnectFlags: Int, ConnectionKey: CPointer<*>?): Int = proc(procs, 3, "cldapi.dll", "CfConnectSyncRoot").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(SyncRootPath), address(CallbackTable), address(CallbackContext), ConnectFlags, address(ConnectionKey))

fun CfConnectSyncRoot(SyncRootPath: CValuesRef<*>?, CallbackTable: CValuesRef<*>?, CallbackContext: CValuesRef<*>?, ConnectFlags: Int, ConnectionKey: CValuesRef<*>?): Int = memScoped { CfConnectSyncRoot(SyncRootPath?.getPointer(this), CallbackTable?.getPointer(this), CallbackContext?.getPointer(this), ConnectFlags, ConnectionKey?.getPointer(this)) }

fun CfDisconnectSyncRoot(ConnectionKey: Long): Int = proc(procs, 4, "cldapi.dll", "CfDisconnectSyncRoot").toCPointer<CFunction<(Long) -> Int>>()!!(ConnectionKey)

fun CfGetTransferKey(FileHandle: CPointer<*>?, TransferKey: CPointer<*>?): Int = proc(procs, 5, "cldapi.dll", "CfGetTransferKey").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FileHandle), address(TransferKey))

fun CfGetTransferKey(FileHandle: CValuesRef<*>?, TransferKey: CValuesRef<*>?): Int = memScoped { CfGetTransferKey(FileHandle?.getPointer(this), TransferKey?.getPointer(this)) }

fun CfReleaseTransferKey(FileHandle: CPointer<*>?, TransferKey: CPointer<*>?): Unit = proc(procs, 6, "cldapi.dll", "CfReleaseTransferKey").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(FileHandle), address(TransferKey))

fun CfReleaseTransferKey(FileHandle: CValuesRef<*>?, TransferKey: CValuesRef<*>?): Unit = memScoped { CfReleaseTransferKey(FileHandle?.getPointer(this), TransferKey?.getPointer(this)) }

fun CfExecute(OpInfo: CPointer<*>?, OpParams: CPointer<*>?): Int = proc(procs, 7, "cldapi.dll", "CfExecute").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(OpInfo), address(OpParams))

fun CfExecute(OpInfo: CValuesRef<*>?, OpParams: CValuesRef<*>?): Int = memScoped { CfExecute(OpInfo?.getPointer(this), OpParams?.getPointer(this)) }

fun CfUpdateSyncProviderStatus(ConnectionKey: Long, ProviderStatus: UInt): Int = proc(procs, 8, "cldapi.dll", "CfUpdateSyncProviderStatus").toCPointer<CFunction<(Long, Int) -> Int>>()!!(ConnectionKey, ProviderStatus.toInt())

fun CfQuerySyncProviderStatus(ConnectionKey: Long, ProviderStatus: CPointer<*>?): Int = proc(procs, 9, "cldapi.dll", "CfQuerySyncProviderStatus").toCPointer<CFunction<(Long, Long) -> Int>>()!!(ConnectionKey, address(ProviderStatus))

fun CfQuerySyncProviderStatus(ConnectionKey: Long, ProviderStatus: CValuesRef<*>?): Int = memScoped { CfQuerySyncProviderStatus(ConnectionKey, ProviderStatus?.getPointer(this)) }

fun CfReportSyncStatus(SyncRootPath: CPointer<*>?, SyncStatus: CPointer<*>?): Int = proc(procs, 10, "cldapi.dll", "CfReportSyncStatus").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(SyncRootPath), address(SyncStatus))

fun CfReportSyncStatus(SyncRootPath: CValuesRef<*>?, SyncStatus: CValuesRef<*>?): Int = memScoped { CfReportSyncStatus(SyncRootPath?.getPointer(this), SyncStatus?.getPointer(this)) }

fun CfCreatePlaceholders(BaseDirectoryPath: CPointer<*>?, PlaceholderArray: CPointer<*>?, PlaceholderCount: UInt, CreateFlags: Int, EntriesProcessed: CPointer<*>?): Int = proc(procs, 11, "cldapi.dll", "CfCreatePlaceholders").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(BaseDirectoryPath), address(PlaceholderArray), PlaceholderCount.toInt(), CreateFlags, address(EntriesProcessed))

fun CfCreatePlaceholders(BaseDirectoryPath: CValuesRef<*>?, PlaceholderArray: CValuesRef<*>?, PlaceholderCount: UInt, CreateFlags: Int, EntriesProcessed: CValuesRef<*>?): Int = memScoped { CfCreatePlaceholders(BaseDirectoryPath?.getPointer(this), PlaceholderArray?.getPointer(this), PlaceholderCount, CreateFlags, EntriesProcessed?.getPointer(this)) }

fun CfOpenFileWithOplock(FilePath: CPointer<*>?, Flags: Int, ProtectedHandle: CPointer<*>?): Int = proc(procs, 12, "cldapi.dll", "CfOpenFileWithOplock").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(FilePath), Flags, address(ProtectedHandle))

fun CfOpenFileWithOplock(FilePath: CValuesRef<*>?, Flags: Int, ProtectedHandle: CValuesRef<*>?): Int = memScoped { CfOpenFileWithOplock(FilePath?.getPointer(this), Flags, ProtectedHandle?.getPointer(this)) }

fun CfReferenceProtectedHandle(ProtectedHandle: CPointer<*>?): UByte = proc(procs, 13, "cldapi.dll", "CfReferenceProtectedHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(ProtectedHandle)).toUByte()

fun CfReferenceProtectedHandle(ProtectedHandle: CValuesRef<*>?): UByte = memScoped { CfReferenceProtectedHandle(ProtectedHandle?.getPointer(this)) }

fun CfGetWin32HandleFromProtectedHandle(ProtectedHandle: CPointer<*>?): COpaquePointer? = proc(procs, 14, "cldapi.dll", "CfGetWin32HandleFromProtectedHandle").toCPointer<CFunction<(Long) -> Long>>()!!(address(ProtectedHandle)).toCPointer<COpaque>()

fun CfGetWin32HandleFromProtectedHandle(ProtectedHandle: CValuesRef<*>?): COpaquePointer? = memScoped { CfGetWin32HandleFromProtectedHandle(ProtectedHandle?.getPointer(this)) }

fun CfReleaseProtectedHandle(ProtectedHandle: CPointer<*>?): Unit = proc(procs, 15, "cldapi.dll", "CfReleaseProtectedHandle").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ProtectedHandle))

fun CfReleaseProtectedHandle(ProtectedHandle: CValuesRef<*>?): Unit = memScoped { CfReleaseProtectedHandle(ProtectedHandle?.getPointer(this)) }

fun CfCloseHandle(FileHandle: CPointer<*>?): Unit = proc(procs, 16, "cldapi.dll", "CfCloseHandle").toCPointer<CFunction<(Long) -> Unit>>()!!(address(FileHandle))

fun CfCloseHandle(FileHandle: CValuesRef<*>?): Unit = memScoped { CfCloseHandle(FileHandle?.getPointer(this)) }

fun CfConvertToPlaceholder(FileHandle: CPointer<*>?, FileIdentity: CPointer<*>?, FileIdentityLength: UInt, ConvertFlags: Int, ConvertUsn: CPointer<*>?, Overlapped: CPointer<*>?): Int = proc(procs, 17, "cldapi.dll", "CfConvertToPlaceholder").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(FileHandle), address(FileIdentity), FileIdentityLength.toInt(), ConvertFlags, address(ConvertUsn), address(Overlapped))

fun CfConvertToPlaceholder(FileHandle: CValuesRef<*>?, FileIdentity: CValuesRef<*>?, FileIdentityLength: UInt, ConvertFlags: Int, ConvertUsn: CValuesRef<*>?, Overlapped: CValuesRef<*>?): Int = memScoped { CfConvertToPlaceholder(FileHandle?.getPointer(this), FileIdentity?.getPointer(this), FileIdentityLength, ConvertFlags, ConvertUsn?.getPointer(this), Overlapped?.getPointer(this)) }

fun CfUpdatePlaceholder(FileHandle: CPointer<*>?, FsMetadata: CPointer<*>?, FileIdentity: CPointer<*>?, FileIdentityLength: UInt, DehydrateRangeArray: CPointer<*>?, DehydrateRangeCount: UInt, UpdateFlags: Int, UpdateUsn: CPointer<*>?, Overlapped: CPointer<*>?): Int = proc(procs, 18, "cldapi.dll", "CfUpdatePlaceholder").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(FileHandle), address(FsMetadata), address(FileIdentity), FileIdentityLength.toInt(), address(DehydrateRangeArray), DehydrateRangeCount.toInt(), UpdateFlags, address(UpdateUsn), address(Overlapped))

fun CfUpdatePlaceholder(FileHandle: CValuesRef<*>?, FsMetadata: CValuesRef<*>?, FileIdentity: CValuesRef<*>?, FileIdentityLength: UInt, DehydrateRangeArray: CValuesRef<*>?, DehydrateRangeCount: UInt, UpdateFlags: Int, UpdateUsn: CValuesRef<*>?, Overlapped: CValuesRef<*>?): Int = memScoped { CfUpdatePlaceholder(FileHandle?.getPointer(this), FsMetadata?.getPointer(this), FileIdentity?.getPointer(this), FileIdentityLength, DehydrateRangeArray?.getPointer(this), DehydrateRangeCount, UpdateFlags, UpdateUsn?.getPointer(this), Overlapped?.getPointer(this)) }

fun CfRevertPlaceholder(FileHandle: CPointer<*>?, RevertFlags: Int, Overlapped: CPointer<*>?): Int = proc(procs, 19, "cldapi.dll", "CfRevertPlaceholder").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(FileHandle), RevertFlags, address(Overlapped))

fun CfRevertPlaceholder(FileHandle: CValuesRef<*>?, RevertFlags: Int, Overlapped: CValuesRef<*>?): Int = memScoped { CfRevertPlaceholder(FileHandle?.getPointer(this), RevertFlags, Overlapped?.getPointer(this)) }

fun CfHydratePlaceholder(FileHandle: CPointer<*>?, StartingOffset: Long, Length: Long, HydrateFlags: Int, Overlapped: CPointer<*>?): Int = proc(procs, 20, "cldapi.dll", "CfHydratePlaceholder").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(FileHandle), StartingOffset, Length, HydrateFlags, address(Overlapped))

fun CfHydratePlaceholder(FileHandle: CValuesRef<*>?, StartingOffset: Long, Length: Long, HydrateFlags: Int, Overlapped: CValuesRef<*>?): Int = memScoped { CfHydratePlaceholder(FileHandle?.getPointer(this), StartingOffset, Length, HydrateFlags, Overlapped?.getPointer(this)) }

fun CfDehydratePlaceholder(FileHandle: CPointer<*>?, StartingOffset: Long, Length: Long, DehydrateFlags: Int, Overlapped: CPointer<*>?): Int = proc(procs, 21, "cldapi.dll", "CfDehydratePlaceholder").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(FileHandle), StartingOffset, Length, DehydrateFlags, address(Overlapped))

fun CfDehydratePlaceholder(FileHandle: CValuesRef<*>?, StartingOffset: Long, Length: Long, DehydrateFlags: Int, Overlapped: CValuesRef<*>?): Int = memScoped { CfDehydratePlaceholder(FileHandle?.getPointer(this), StartingOffset, Length, DehydrateFlags, Overlapped?.getPointer(this)) }

fun CfSetPinState(FileHandle: CPointer<*>?, PinState: Int, PinFlags: Int, Overlapped: CPointer<*>?): Int = proc(procs, 22, "cldapi.dll", "CfSetPinState").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(FileHandle), PinState, PinFlags, address(Overlapped))

fun CfSetPinState(FileHandle: CValuesRef<*>?, PinState: Int, PinFlags: Int, Overlapped: CValuesRef<*>?): Int = memScoped { CfSetPinState(FileHandle?.getPointer(this), PinState, PinFlags, Overlapped?.getPointer(this)) }

fun CfSetInSyncState(FileHandle: CPointer<*>?, InSyncState: Int, InSyncFlags: Int, InSyncUsn: CPointer<*>?): Int = proc(procs, 23, "cldapi.dll", "CfSetInSyncState").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(FileHandle), InSyncState, InSyncFlags, address(InSyncUsn))

fun CfSetInSyncState(FileHandle: CValuesRef<*>?, InSyncState: Int, InSyncFlags: Int, InSyncUsn: CValuesRef<*>?): Int = memScoped { CfSetInSyncState(FileHandle?.getPointer(this), InSyncState, InSyncFlags, InSyncUsn?.getPointer(this)) }

fun CfSetCorrelationVector(FileHandle: CPointer<*>?, CorrelationVector: CPointer<*>?): Int = proc(procs, 24, "cldapi.dll", "CfSetCorrelationVector").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FileHandle), address(CorrelationVector))

fun CfSetCorrelationVector(FileHandle: CValuesRef<*>?, CorrelationVector: CValuesRef<*>?): Int = memScoped { CfSetCorrelationVector(FileHandle?.getPointer(this), CorrelationVector?.getPointer(this)) }

fun CfGetCorrelationVector(FileHandle: CPointer<*>?, CorrelationVector: CPointer<*>?): Int = proc(procs, 25, "cldapi.dll", "CfGetCorrelationVector").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(FileHandle), address(CorrelationVector))

fun CfGetCorrelationVector(FileHandle: CValuesRef<*>?, CorrelationVector: CValuesRef<*>?): Int = memScoped { CfGetCorrelationVector(FileHandle?.getPointer(this), CorrelationVector?.getPointer(this)) }

fun CfGetPlaceholderStateFromAttributeTag(FileAttributes: UInt, ReparseTag: UInt): UInt = proc(procs, 26, "cldapi.dll", "CfGetPlaceholderStateFromAttributeTag").toCPointer<CFunction<(Int, Int) -> Int>>()!!(FileAttributes.toInt(), ReparseTag.toInt()).toUInt()

fun CfGetPlaceholderStateFromFileInfo(InfoBuffer: CPointer<*>?, InfoClass: Int): UInt = proc(procs, 27, "cldapi.dll", "CfGetPlaceholderStateFromFileInfo").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(InfoBuffer), InfoClass).toUInt()

fun CfGetPlaceholderStateFromFileInfo(InfoBuffer: CValuesRef<*>?, InfoClass: Int): UInt = memScoped { CfGetPlaceholderStateFromFileInfo(InfoBuffer?.getPointer(this), InfoClass) }

fun CfGetPlaceholderStateFromFindData(FindData: CPointer<*>?): UInt = proc(procs, 28, "cldapi.dll", "CfGetPlaceholderStateFromFindData").toCPointer<CFunction<(Long) -> Int>>()!!(address(FindData)).toUInt()

fun CfGetPlaceholderStateFromFindData(FindData: CValuesRef<*>?): UInt = memScoped { CfGetPlaceholderStateFromFindData(FindData?.getPointer(this)) }

fun CfGetPlaceholderInfo(FileHandle: CPointer<*>?, InfoClass: Int, InfoBuffer: CPointer<*>?, InfoBufferLength: UInt, ReturnedLength: CPointer<*>?): Int = proc(procs, 29, "cldapi.dll", "CfGetPlaceholderInfo").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(FileHandle), InfoClass, address(InfoBuffer), InfoBufferLength.toInt(), address(ReturnedLength))

fun CfGetPlaceholderInfo(FileHandle: CValuesRef<*>?, InfoClass: Int, InfoBuffer: CValuesRef<*>?, InfoBufferLength: UInt, ReturnedLength: CValuesRef<*>?): Int = memScoped { CfGetPlaceholderInfo(FileHandle?.getPointer(this), InfoClass, InfoBuffer?.getPointer(this), InfoBufferLength, ReturnedLength?.getPointer(this)) }

fun CfGetSyncRootInfoByPath(FilePath: CPointer<*>?, InfoClass: Int, InfoBuffer: CPointer<*>?, InfoBufferLength: UInt, ReturnedLength: CPointer<*>?): Int = proc(procs, 30, "cldapi.dll", "CfGetSyncRootInfoByPath").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(FilePath), InfoClass, address(InfoBuffer), InfoBufferLength.toInt(), address(ReturnedLength))

fun CfGetSyncRootInfoByPath(FilePath: CValuesRef<*>?, InfoClass: Int, InfoBuffer: CValuesRef<*>?, InfoBufferLength: UInt, ReturnedLength: CValuesRef<*>?): Int = memScoped { CfGetSyncRootInfoByPath(FilePath?.getPointer(this), InfoClass, InfoBuffer?.getPointer(this), InfoBufferLength, ReturnedLength?.getPointer(this)) }

fun CfGetSyncRootInfoByHandle(FileHandle: CPointer<*>?, InfoClass: Int, InfoBuffer: CPointer<*>?, InfoBufferLength: UInt, ReturnedLength: CPointer<*>?): Int = proc(procs, 31, "cldapi.dll", "CfGetSyncRootInfoByHandle").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(FileHandle), InfoClass, address(InfoBuffer), InfoBufferLength.toInt(), address(ReturnedLength))

fun CfGetSyncRootInfoByHandle(FileHandle: CValuesRef<*>?, InfoClass: Int, InfoBuffer: CValuesRef<*>?, InfoBufferLength: UInt, ReturnedLength: CValuesRef<*>?): Int = memScoped { CfGetSyncRootInfoByHandle(FileHandle?.getPointer(this), InfoClass, InfoBuffer?.getPointer(this), InfoBufferLength, ReturnedLength?.getPointer(this)) }

fun CfGetPlaceholderRangeInfo(FileHandle: CPointer<*>?, InfoClass: Int, StartingOffset: Long, Length: Long, InfoBuffer: CPointer<*>?, InfoBufferLength: UInt, ReturnedLength: CPointer<*>?): Int = proc(procs, 32, "cldapi.dll", "CfGetPlaceholderRangeInfo").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(FileHandle), InfoClass, StartingOffset, Length, address(InfoBuffer), InfoBufferLength.toInt(), address(ReturnedLength))

fun CfGetPlaceholderRangeInfo(FileHandle: CValuesRef<*>?, InfoClass: Int, StartingOffset: Long, Length: Long, InfoBuffer: CValuesRef<*>?, InfoBufferLength: UInt, ReturnedLength: CValuesRef<*>?): Int = memScoped { CfGetPlaceholderRangeInfo(FileHandle?.getPointer(this), InfoClass, StartingOffset, Length, InfoBuffer?.getPointer(this), InfoBufferLength, ReturnedLength?.getPointer(this)) }

fun CfGetPlaceholderRangeInfoForHydration(ConnectionKey: Long, TransferKey: Long, FileId: Long, InfoClass: Int, StartingOffset: Long, RangeLength: Long, InfoBuffer: CPointer<*>?, InfoBufferSize: UInt, InfoBufferWritten: CPointer<*>?): Int = proc(procs, 33, "cldapi.dll", "CfGetPlaceholderRangeInfoForHydration").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(ConnectionKey, TransferKey, FileId, InfoClass, StartingOffset, RangeLength, address(InfoBuffer), InfoBufferSize.toInt(), address(InfoBufferWritten))

fun CfGetPlaceholderRangeInfoForHydration(ConnectionKey: Long, TransferKey: Long, FileId: Long, InfoClass: Int, StartingOffset: Long, RangeLength: Long, InfoBuffer: CValuesRef<*>?, InfoBufferSize: UInt, InfoBufferWritten: CValuesRef<*>?): Int = memScoped { CfGetPlaceholderRangeInfoForHydration(ConnectionKey, TransferKey, FileId, InfoClass, StartingOffset, RangeLength, InfoBuffer?.getPointer(this), InfoBufferSize, InfoBufferWritten?.getPointer(this)) }

fun CfReportProviderProgress(ConnectionKey: Long, TransferKey: Long, ProviderProgressTotal: Long, ProviderProgressCompleted: Long): Int = proc(procs, 34, "cldapi.dll", "CfReportProviderProgress").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(ConnectionKey, TransferKey, ProviderProgressTotal, ProviderProgressCompleted)

fun CfReportProviderProgress2(ConnectionKey: Long, TransferKey: Long, RequestKey: Long, ProviderProgressTotal: Long, ProviderProgressCompleted: Long, TargetSessionId: UInt): Int = proc(procs, 35, "cldapi.dll", "CfReportProviderProgress2").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(ConnectionKey, TransferKey, RequestKey, ProviderProgressTotal, ProviderProgressCompleted, TargetSessionId.toInt())

typealias CF_CALLBACK_CANCEL_FLAGS = Int

const val CF_CALLBACK_CANCEL_FLAG_NONE: Int = 0

const val CF_CALLBACK_CANCEL_FLAG_IO_TIMEOUT: Int = 1

const val CF_CALLBACK_CANCEL_FLAG_IO_ABORTED: Int = 2

typealias CF_CALLBACK_CLOSE_COMPLETION_FLAGS = Int

const val CF_CALLBACK_CLOSE_COMPLETION_FLAG_NONE: Int = 0

const val CF_CALLBACK_CLOSE_COMPLETION_FLAG_DELETED: Int = 1

typealias CF_CALLBACK_DEHYDRATE_COMPLETION_FLAGS = Int

const val CF_CALLBACK_DEHYDRATE_COMPLETION_FLAG_NONE: Int = 0

const val CF_CALLBACK_DEHYDRATE_COMPLETION_FLAG_BACKGROUND: Int = 1

const val CF_CALLBACK_DEHYDRATE_COMPLETION_FLAG_DEHYDRATED: Int = 2

typealias CF_CALLBACK_DEHYDRATE_FLAGS = Int

const val CF_CALLBACK_DEHYDRATE_FLAG_NONE: Int = 0

const val CF_CALLBACK_DEHYDRATE_FLAG_BACKGROUND: Int = 1

typealias CF_CALLBACK_DEHYDRATION_REASON = Int

const val CF_CALLBACK_DEHYDRATION_REASON_NONE: Int = 0

const val CF_CALLBACK_DEHYDRATION_REASON_USER_MANUAL: Int = 1

const val CF_CALLBACK_DEHYDRATION_REASON_SYSTEM_LOW_SPACE: Int = 2

const val CF_CALLBACK_DEHYDRATION_REASON_SYSTEM_INACTIVITY: Int = 3

const val CF_CALLBACK_DEHYDRATION_REASON_SYSTEM_OS_UPGRADE: Int = 4

typealias CF_CALLBACK_DELETE_COMPLETION_FLAGS = Int

const val CF_CALLBACK_DELETE_COMPLETION_FLAG_NONE: Int = 0

typealias CF_CALLBACK_DELETE_FLAGS = Int

const val CF_CALLBACK_DELETE_FLAG_NONE: Int = 0

const val CF_CALLBACK_DELETE_FLAG_IS_DIRECTORY: Int = 1

const val CF_CALLBACK_DELETE_FLAG_IS_UNDELETE: Int = 2

typealias CF_CALLBACK_FETCH_DATA_FLAGS = Int

const val CF_CALLBACK_FETCH_DATA_FLAG_NONE: Int = 0

const val CF_CALLBACK_FETCH_DATA_FLAG_RECOVERY: Int = 1

const val CF_CALLBACK_FETCH_DATA_FLAG_EXPLICIT_HYDRATION: Int = 2

typealias CF_CALLBACK_FETCH_PLACEHOLDERS_FLAGS = Int

const val CF_CALLBACK_FETCH_PLACEHOLDERS_FLAG_NONE: Int = 0

class CF_CALLBACK_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var StructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ConnectionKey: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var CallbackContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var VolumeGuidName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var VolumeDosName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var VolumeSerialNumber: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var SyncRootFileId: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var SyncRootIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var SyncRootIdentityLength: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var FileId: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var FileSize: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var FileIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var FileIdentityLength: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var NormalizedPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var TransferKey: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var PriorityHint: UByte
        get() = memberAt<UByteVar>(120L).value
        set(value) {
            memberAt<UByteVar>(120L).value = value
        }
    var CorrelationVector: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var ProcessInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var RequestKey: Long
        get() = memberAt<LongVar>(144L).value
        set(value) {
            memberAt<LongVar>(144L).value = value
        }
}

typealias CF_CALLBACK_OPEN_COMPLETION_FLAGS = Int

const val CF_CALLBACK_OPEN_COMPLETION_FLAG_NONE: Int = 0

const val CF_CALLBACK_OPEN_COMPLETION_FLAG_PLACEHOLDER_UNKNOWN: Int = 1

const val CF_CALLBACK_OPEN_COMPLETION_FLAG_PLACEHOLDER_UNSUPPORTED: Int = 2

class CF_CALLBACK_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(56, 8)

        class _Cancel_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(16, 8)

                class _FetchData_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                    companion object : CStructVar.Type(16, 8)

                    var FileOffset: Long
                        get() = memberAt<LongVar>(0L).value
                        set(value) {
                            memberAt<LongVar>(0L).value = value
                        }
                    var Length: Long
                        get() = memberAt<LongVar>(8L).value
                        set(value) {
                            memberAt<LongVar>(8L).value = value
                        }
                }

                val FetchData: _FetchData_e__Struct get() = memberAt(0L)
            }

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
        }

        class _FetchData_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(56, 8)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var RequiredFileOffset: Long
                get() = memberAt<LongVar>(8L).value
                set(value) {
                    memberAt<LongVar>(8L).value = value
                }
            var RequiredLength: Long
                get() = memberAt<LongVar>(16L).value
                set(value) {
                    memberAt<LongVar>(16L).value = value
                }
            var OptionalFileOffset: Long
                get() = memberAt<LongVar>(24L).value
                set(value) {
                    memberAt<LongVar>(24L).value = value
                }
            var OptionalLength: Long
                get() = memberAt<LongVar>(32L).value
                set(value) {
                    memberAt<LongVar>(32L).value = value
                }
            var LastDehydrationTime: Long
                get() = memberAt<LongVar>(40L).value
                set(value) {
                    memberAt<LongVar>(40L).value = value
                }
            var LastDehydrationReason: Int
                get() = memberAt<IntVar>(48L).value
                set(value) {
                    memberAt<IntVar>(48L).value = value
                }
        }

        class _ValidateData_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var RequiredFileOffset: Long
                get() = memberAt<LongVar>(8L).value
                set(value) {
                    memberAt<LongVar>(8L).value = value
                }
            var RequiredLength: Long
                get() = memberAt<LongVar>(16L).value
                set(value) {
                    memberAt<LongVar>(16L).value = value
                }
        }

        class _FetchPlaceholders_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var Pattern: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        class _OpenCompletion_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
        }

        class _CloseCompletion_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
        }

        class _Dehydrate_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var Reason: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
        }

        class _DehydrateCompletion_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var Reason: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
        }

        class _Delete_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
        }

        class _DeleteCompletion_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
        }

        class _Rename_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var TargetPath: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        class _RenameCompletion_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var SourcePath: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        val Cancel: _Cancel_e__Struct get() = memberAt(0L)
        val FetchData: _FetchData_e__Struct get() = memberAt(0L)
        val ValidateData: _ValidateData_e__Struct get() = memberAt(0L)
        val FetchPlaceholders: _FetchPlaceholders_e__Struct get() = memberAt(0L)
        val OpenCompletion: _OpenCompletion_e__Struct get() = memberAt(0L)
        val CloseCompletion: _CloseCompletion_e__Struct get() = memberAt(0L)
        val Dehydrate: _Dehydrate_e__Struct get() = memberAt(0L)
        val DehydrateCompletion: _DehydrateCompletion_e__Struct get() = memberAt(0L)
        val Delete: _Delete_e__Struct get() = memberAt(0L)
        val DeleteCompletion: _DeleteCompletion_e__Struct get() = memberAt(0L)
        val Rename: _Rename_e__Struct get() = memberAt(0L)
        val RenameCompletion: _RenameCompletion_e__Struct get() = memberAt(0L)
    }

    var ParamSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class CF_CALLBACK_REGISTRATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Callback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias CF_CALLBACK_RENAME_COMPLETION_FLAGS = Int

const val CF_CALLBACK_RENAME_COMPLETION_FLAG_NONE: Int = 0

typealias CF_CALLBACK_RENAME_FLAGS = Int

const val CF_CALLBACK_RENAME_FLAG_NONE: Int = 0

const val CF_CALLBACK_RENAME_FLAG_IS_DIRECTORY: Int = 1

const val CF_CALLBACK_RENAME_FLAG_SOURCE_IN_SCOPE: Int = 2

const val CF_CALLBACK_RENAME_FLAG_TARGET_IN_SCOPE: Int = 4

typealias CF_CALLBACK_TYPE = Int

const val CF_CALLBACK_TYPE_FETCH_DATA: Int = 0

const val CF_CALLBACK_TYPE_VALIDATE_DATA: Int = 1

const val CF_CALLBACK_TYPE_CANCEL_FETCH_DATA: Int = 2

const val CF_CALLBACK_TYPE_FETCH_PLACEHOLDERS: Int = 3

const val CF_CALLBACK_TYPE_CANCEL_FETCH_PLACEHOLDERS: Int = 4

const val CF_CALLBACK_TYPE_NOTIFY_FILE_OPEN_COMPLETION: Int = 5

const val CF_CALLBACK_TYPE_NOTIFY_FILE_CLOSE_COMPLETION: Int = 6

const val CF_CALLBACK_TYPE_NOTIFY_DEHYDRATE: Int = 7

const val CF_CALLBACK_TYPE_NOTIFY_DEHYDRATE_COMPLETION: Int = 8

const val CF_CALLBACK_TYPE_NOTIFY_DELETE: Int = 9

const val CF_CALLBACK_TYPE_NOTIFY_DELETE_COMPLETION: Int = 10

const val CF_CALLBACK_TYPE_NOTIFY_RENAME: Int = 11

const val CF_CALLBACK_TYPE_NOTIFY_RENAME_COMPLETION: Int = 12

const val CF_CALLBACK_TYPE_NONE: Int = -1

typealias CF_CALLBACK_VALIDATE_DATA_FLAGS = Int

const val CF_CALLBACK_VALIDATE_DATA_FLAG_NONE: Int = 0

const val CF_CALLBACK_VALIDATE_DATA_FLAG_EXPLICIT_HYDRATION: Int = 2

typealias CF_CONNECTION_KEY = Long

typealias CF_CONNECT_FLAGS = Int

const val CF_CONNECT_FLAG_NONE: Int = 0

const val CF_CONNECT_FLAG_REQUIRE_PROCESS_INFO: Int = 2

const val CF_CONNECT_FLAG_REQUIRE_FULL_FILE_PATH: Int = 4

const val CF_CONNECT_FLAG_BLOCK_SELF_IMPLICIT_HYDRATION: Int = 8

typealias CF_CONVERT_FLAGS = Int

const val CF_CONVERT_FLAG_NONE: Int = 0

const val CF_CONVERT_FLAG_MARK_IN_SYNC: Int = 1

const val CF_CONVERT_FLAG_DEHYDRATE: Int = 2

const val CF_CONVERT_FLAG_ENABLE_ON_DEMAND_POPULATION: Int = 4

const val CF_CONVERT_FLAG_ALWAYS_FULL: Int = 8

const val CF_CONVERT_FLAG_FORCE_CONVERT_TO_CLOUD_FILE: Int = 16

typealias CF_CREATE_FLAGS = Int

const val CF_CREATE_FLAG_NONE: Int = 0

const val CF_CREATE_FLAG_STOP_ON_ERROR: Int = 1

typealias CF_DEHYDRATE_FLAGS = Int

const val CF_DEHYDRATE_FLAG_NONE: Int = 0

const val CF_DEHYDRATE_FLAG_BACKGROUND: Int = 1

class CF_FILE_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var StartingOffset: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var Length: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

class CF_FS_METADATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val BasicInfo: windows.win32.storage.filesystem.FILE_BASIC_INFO get() = memberAt(0L)
    var FileSize: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
}

typealias CF_HARDLINK_POLICY = Int

const val CF_HARDLINK_POLICY_NONE: Int = 0

const val CF_HARDLINK_POLICY_ALLOWED: Int = 1

typealias CF_HYDRATE_FLAGS = Int

const val CF_HYDRATE_FLAG_NONE: Int = 0

class CF_HYDRATION_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var Primary: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Modifier: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

typealias CF_HYDRATION_POLICY_MODIFIER = UShort

const val CF_HYDRATION_POLICY_MODIFIER_NONE: UShort = 0u

const val CF_HYDRATION_POLICY_MODIFIER_VALIDATION_REQUIRED: UShort = 1u

const val CF_HYDRATION_POLICY_MODIFIER_STREAMING_ALLOWED: UShort = 2u

const val CF_HYDRATION_POLICY_MODIFIER_AUTO_DEHYDRATION_ALLOWED: UShort = 4u

const val CF_HYDRATION_POLICY_MODIFIER_ALLOW_FULL_RESTART_HYDRATION: UShort = 8u

typealias CF_HYDRATION_POLICY_PRIMARY = UShort

const val CF_HYDRATION_POLICY_PARTIAL: UShort = 0u

const val CF_HYDRATION_POLICY_PROGRESSIVE: UShort = 1u

const val CF_HYDRATION_POLICY_FULL: UShort = 2u

const val CF_HYDRATION_POLICY_ALWAYS_FULL: UShort = 3u

typealias CF_INSYNC_POLICY = UInt

const val CF_INSYNC_POLICY_NONE: UInt = 0x0u

const val CF_INSYNC_POLICY_TRACK_FILE_CREATION_TIME: UInt = 0x1u

const val CF_INSYNC_POLICY_TRACK_FILE_READONLY_ATTRIBUTE: UInt = 0x2u

const val CF_INSYNC_POLICY_TRACK_FILE_HIDDEN_ATTRIBUTE: UInt = 0x4u

const val CF_INSYNC_POLICY_TRACK_FILE_SYSTEM_ATTRIBUTE: UInt = 0x8u

const val CF_INSYNC_POLICY_TRACK_DIRECTORY_CREATION_TIME: UInt = 0x10u

const val CF_INSYNC_POLICY_TRACK_DIRECTORY_READONLY_ATTRIBUTE: UInt = 0x20u

const val CF_INSYNC_POLICY_TRACK_DIRECTORY_HIDDEN_ATTRIBUTE: UInt = 0x40u

const val CF_INSYNC_POLICY_TRACK_DIRECTORY_SYSTEM_ATTRIBUTE: UInt = 0x80u

const val CF_INSYNC_POLICY_TRACK_FILE_LAST_WRITE_TIME: UInt = 0x100u

const val CF_INSYNC_POLICY_TRACK_DIRECTORY_LAST_WRITE_TIME: UInt = 0x200u

const val CF_INSYNC_POLICY_TRACK_FILE_ALL: UInt = 0x55550fu

const val CF_INSYNC_POLICY_TRACK_DIRECTORY_ALL: UInt = 0xaaaaf0u

const val CF_INSYNC_POLICY_TRACK_ALL: UInt = 0xffffffu

const val CF_INSYNC_POLICY_PRESERVE_INSYNC_FOR_SYNC_ENGINE: UInt = 0x80000000u

typealias CF_IN_SYNC_STATE = Int

const val CF_IN_SYNC_STATE_NOT_IN_SYNC: Int = 0

const val CF_IN_SYNC_STATE_IN_SYNC: Int = 1

typealias CF_OPEN_FILE_FLAGS = Int

const val CF_OPEN_FILE_FLAG_NONE: Int = 0

const val CF_OPEN_FILE_FLAG_EXCLUSIVE: Int = 1

const val CF_OPEN_FILE_FLAG_WRITE_ACCESS: Int = 2

const val CF_OPEN_FILE_FLAG_DELETE_ACCESS: Int = 4

const val CF_OPEN_FILE_FLAG_FOREGROUND: Int = 8

typealias CF_OPERATION_ACK_DATA_FLAGS = Int

const val CF_OPERATION_ACK_DATA_FLAG_NONE: Int = 0

typealias CF_OPERATION_ACK_DEHYDRATE_FLAGS = Int

const val CF_OPERATION_ACK_DEHYDRATE_FLAG_NONE: Int = 0

typealias CF_OPERATION_ACK_DELETE_FLAGS = Int

const val CF_OPERATION_ACK_DELETE_FLAG_NONE: Int = 0

typealias CF_OPERATION_ACK_RENAME_FLAGS = Int

const val CF_OPERATION_ACK_RENAME_FLAG_NONE: Int = 0

class CF_OPERATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var StructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ConnectionKey: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var TransferKey: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var CorrelationVector: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SyncStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var RequestKey: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
}

class CF_OPERATION_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(40, 8)

        class _TransferData_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(32, 8)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var CompletionStatus: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
            var Buffer: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var Offset: Long
                get() = memberAt<LongVar>(16L).value
                set(value) {
                    memberAt<LongVar>(16L).value = value
                }
            var Length: Long
                get() = memberAt<LongVar>(24L).value
                set(value) {
                    memberAt<LongVar>(24L).value = value
                }
        }

        class _RetrieveData_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(40, 8)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var Buffer: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var Offset: Long
                get() = memberAt<LongVar>(16L).value
                set(value) {
                    memberAt<LongVar>(16L).value = value
                }
            var Length: Long
                get() = memberAt<LongVar>(24L).value
                set(value) {
                    memberAt<LongVar>(24L).value = value
                }
            var ReturnedLength: Long
                get() = memberAt<LongVar>(32L).value
                set(value) {
                    memberAt<LongVar>(32L).value = value
                }
        }

        class _AckData_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var CompletionStatus: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
            var Offset: Long
                get() = memberAt<LongVar>(8L).value
                set(value) {
                    memberAt<LongVar>(8L).value = value
                }
            var Length: Long
                get() = memberAt<LongVar>(16L).value
                set(value) {
                    memberAt<LongVar>(16L).value = value
                }
        }

        class _RestartHydration_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(32, 8)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var FsMetadata: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var FileIdentity: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
            var FileIdentityLength: UInt
                get() = memberAt<UIntVar>(24L).value
                set(value) {
                    memberAt<UIntVar>(24L).value = value
                }
        }

        class _TransferPlaceholders_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(32, 8)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var CompletionStatus: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
            var PlaceholderTotalCount: Long
                get() = memberAt<LongVar>(8L).value
                set(value) {
                    memberAt<LongVar>(8L).value = value
                }
            var PlaceholderArray: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
            var PlaceholderCount: UInt
                get() = memberAt<UIntVar>(24L).value
                set(value) {
                    memberAt<UIntVar>(24L).value = value
                }
            var EntriesProcessed: UInt
                get() = memberAt<UIntVar>(28L).value
                set(value) {
                    memberAt<UIntVar>(28L).value = value
                }
        }

        class _AckDehydrate_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var CompletionStatus: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
            var FileIdentity: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var FileIdentityLength: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
        }

        class _AckRename_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var CompletionStatus: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
        }

        class _AckDelete_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Flags: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var CompletionStatus: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
        }

        val TransferData: _TransferData_e__Struct get() = memberAt(0L)
        val RetrieveData: _RetrieveData_e__Struct get() = memberAt(0L)
        val AckData: _AckData_e__Struct get() = memberAt(0L)
        val RestartHydration: _RestartHydration_e__Struct get() = memberAt(0L)
        val TransferPlaceholders: _TransferPlaceholders_e__Struct get() = memberAt(0L)
        val AckDehydrate: _AckDehydrate_e__Struct get() = memberAt(0L)
        val AckRename: _AckRename_e__Struct get() = memberAt(0L)
        val AckDelete: _AckDelete_e__Struct get() = memberAt(0L)
    }

    var ParamSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias CF_OPERATION_RESTART_HYDRATION_FLAGS = Int

const val CF_OPERATION_RESTART_HYDRATION_FLAG_NONE: Int = 0

const val CF_OPERATION_RESTART_HYDRATION_FLAG_MARK_IN_SYNC: Int = 1

typealias CF_OPERATION_RETRIEVE_DATA_FLAGS = Int

const val CF_OPERATION_RETRIEVE_DATA_FLAG_NONE: Int = 0

typealias CF_OPERATION_TRANSFER_DATA_FLAGS = Int

const val CF_OPERATION_TRANSFER_DATA_FLAG_NONE: Int = 0

typealias CF_OPERATION_TRANSFER_PLACEHOLDERS_FLAGS = Int

const val CF_OPERATION_TRANSFER_PLACEHOLDERS_FLAG_NONE: Int = 0

const val CF_OPERATION_TRANSFER_PLACEHOLDERS_FLAG_STOP_ON_ERROR: Int = 1

const val CF_OPERATION_TRANSFER_PLACEHOLDERS_FLAG_DISABLE_ON_DEMAND_POPULATION: Int = 2

typealias CF_OPERATION_TYPE = Int

const val CF_OPERATION_TYPE_TRANSFER_DATA: Int = 0

const val CF_OPERATION_TYPE_RETRIEVE_DATA: Int = 1

const val CF_OPERATION_TYPE_ACK_DATA: Int = 2

const val CF_OPERATION_TYPE_RESTART_HYDRATION: Int = 3

const val CF_OPERATION_TYPE_TRANSFER_PLACEHOLDERS: Int = 4

const val CF_OPERATION_TYPE_ACK_DEHYDRATE: Int = 5

const val CF_OPERATION_TYPE_ACK_DELETE: Int = 6

const val CF_OPERATION_TYPE_ACK_RENAME: Int = 7

typealias CF_PIN_STATE = Int

const val CF_PIN_STATE_UNSPECIFIED: Int = 0

const val CF_PIN_STATE_PINNED: Int = 1

const val CF_PIN_STATE_UNPINNED: Int = 2

const val CF_PIN_STATE_EXCLUDED: Int = 3

const val CF_PIN_STATE_INHERIT: Int = 4

class CF_PLACEHOLDER_BASIC_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var PinState: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var InSyncState: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var FileId: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var SyncRootFileId: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var FileIdentityLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val FileIdentity: CPointer<UByteVar> get() = arrayMemberAt(28L)
}

typealias CF_PLACEHOLDER_CREATE_FLAGS = Int

const val CF_PLACEHOLDER_CREATE_FLAG_NONE: Int = 0

const val CF_PLACEHOLDER_CREATE_FLAG_DISABLE_ON_DEMAND_POPULATION: Int = 1

const val CF_PLACEHOLDER_CREATE_FLAG_MARK_IN_SYNC: Int = 2

const val CF_PLACEHOLDER_CREATE_FLAG_SUPERSEDE: Int = 4

const val CF_PLACEHOLDER_CREATE_FLAG_ALWAYS_FULL: Int = 8

class CF_PLACEHOLDER_CREATE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var RelativeFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val FsMetadata: CF_FS_METADATA get() = memberAt(8L)
    var FileIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var FileIdentityLength: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var Flags: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var Result: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var CreateUsn: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
}

typealias CF_PLACEHOLDER_INFO_CLASS = Int

const val CF_PLACEHOLDER_INFO_BASIC: Int = 0

const val CF_PLACEHOLDER_INFO_STANDARD: Int = 1

typealias CF_PLACEHOLDER_MANAGEMENT_POLICY = Int

const val CF_PLACEHOLDER_MANAGEMENT_POLICY_DEFAULT: Int = 0

const val CF_PLACEHOLDER_MANAGEMENT_POLICY_CREATE_UNRESTRICTED: Int = 1

const val CF_PLACEHOLDER_MANAGEMENT_POLICY_CONVERT_TO_UNRESTRICTED: Int = 2

const val CF_PLACEHOLDER_MANAGEMENT_POLICY_UPDATE_UNRESTRICTED: Int = 4

typealias CF_PLACEHOLDER_RANGE_INFO_CLASS = Int

const val CF_PLACEHOLDER_RANGE_INFO_ONDISK: Int = 1

const val CF_PLACEHOLDER_RANGE_INFO_VALIDATED: Int = 2

const val CF_PLACEHOLDER_RANGE_INFO_MODIFIED: Int = 3

class CF_PLACEHOLDER_STANDARD_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var OnDiskDataSize: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var ValidatedDataSize: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var ModifiedDataSize: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var PropertiesSize: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var PinState: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var InSyncState: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var FileId: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var SyncRootFileId: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var FileIdentityLength: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val FileIdentity: CPointer<UByteVar> get() = arrayMemberAt(60L)
}

typealias CF_PLACEHOLDER_STATE = UInt

const val CF_PLACEHOLDER_STATE_NO_STATES: UInt = 0x0u

const val CF_PLACEHOLDER_STATE_PLACEHOLDER: UInt = 0x1u

const val CF_PLACEHOLDER_STATE_SYNC_ROOT: UInt = 0x2u

const val CF_PLACEHOLDER_STATE_ESSENTIAL_PROP_PRESENT: UInt = 0x4u

const val CF_PLACEHOLDER_STATE_IN_SYNC: UInt = 0x8u

const val CF_PLACEHOLDER_STATE_PARTIAL: UInt = 0x10u

const val CF_PLACEHOLDER_STATE_PARTIALLY_ON_DISK: UInt = 0x20u

const val CF_PLACEHOLDER_STATE_INVALID: UInt = 0xffffffffu

class CF_PLATFORM_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var BuildNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var RevisionNumber: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IntegrationNumber: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class CF_POPULATION_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var Primary: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Modifier: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

typealias CF_POPULATION_POLICY_MODIFIER = UShort

const val CF_POPULATION_POLICY_MODIFIER_NONE: UShort = 0u

typealias CF_POPULATION_POLICY_PRIMARY = UShort

const val CF_POPULATION_POLICY_PARTIAL: UShort = 0u

const val CF_POPULATION_POLICY_FULL: UShort = 2u

const val CF_POPULATION_POLICY_ALWAYS_FULL: UShort = 3u

class CF_PROCESS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var StructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ProcessId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ImagePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var PackageName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ApplicationId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var CommandLine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var SessionId: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

typealias CF_REGISTER_FLAGS = Int

const val CF_REGISTER_FLAG_NONE: Int = 0

const val CF_REGISTER_FLAG_UPDATE: Int = 1

const val CF_REGISTER_FLAG_DISABLE_ON_DEMAND_POPULATION_ON_ROOT: Int = 2

const val CF_REGISTER_FLAG_MARK_IN_SYNC_ON_ROOT: Int = 4

typealias CF_REVERT_FLAGS = Int

const val CF_REVERT_FLAG_NONE: Int = 0

typealias CF_SET_IN_SYNC_FLAGS = Int

const val CF_SET_IN_SYNC_FLAG_NONE: Int = 0

typealias CF_SET_PIN_FLAGS = Int

const val CF_SET_PIN_FLAG_NONE: Int = 0

const val CF_SET_PIN_FLAG_RECURSE: Int = 1

const val CF_SET_PIN_FLAG_RECURSE_ONLY: Int = 2

const val CF_SET_PIN_FLAG_RECURSE_STOP_ON_ERROR: Int = 4

class CF_SYNC_POLICIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var StructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Hydration: CF_HYDRATION_POLICY get() = memberAt(4L)
    val Population: CF_POPULATION_POLICY get() = memberAt(8L)
    var InSync: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var HardLink: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var PlaceholderManagement: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

typealias CF_SYNC_PROVIDER_STATUS = UInt

const val CF_PROVIDER_STATUS_DISCONNECTED: UInt = 0x0u

const val CF_PROVIDER_STATUS_IDLE: UInt = 0x1u

const val CF_PROVIDER_STATUS_POPULATE_NAMESPACE: UInt = 0x2u

const val CF_PROVIDER_STATUS_POPULATE_METADATA: UInt = 0x4u

const val CF_PROVIDER_STATUS_POPULATE_CONTENT: UInt = 0x8u

const val CF_PROVIDER_STATUS_SYNC_INCREMENTAL: UInt = 0x10u

const val CF_PROVIDER_STATUS_SYNC_FULL: UInt = 0x20u

const val CF_PROVIDER_STATUS_CONNECTIVITY_LOST: UInt = 0x40u

const val CF_PROVIDER_STATUS_CLEAR_FLAGS: UInt = 0x80000000u

const val CF_PROVIDER_STATUS_TERMINATED: UInt = 0xc0000001u

const val CF_PROVIDER_STATUS_ERROR: UInt = 0xc0000002u

class CF_SYNC_REGISTRATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var StructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ProviderName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ProviderVersion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SyncRootIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SyncRootIdentityLength: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var FileIdentity: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var FileIdentityLength: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val ProviderId: GUID get() = memberAt(52L)
}

class CF_SYNC_ROOT_BASIC_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var SyncRootFileId: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
}

typealias CF_SYNC_ROOT_INFO_CLASS = Int

const val CF_SYNC_ROOT_INFO_BASIC: Int = 0

const val CF_SYNC_ROOT_INFO_STANDARD: Int = 1

const val CF_SYNC_ROOT_INFO_PROVIDER: Int = 2

class CF_SYNC_ROOT_PROVIDER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1028, 4)

    var ProviderStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ProviderName: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val ProviderVersion: CPointer<UShortVar> get() = arrayMemberAt(516L)
}

class CF_SYNC_ROOT_STANDARD_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1064, 8)

    var SyncRootFileId: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    val HydrationPolicy: CF_HYDRATION_POLICY get() = memberAt(8L)
    val PopulationPolicy: CF_POPULATION_POLICY get() = memberAt(12L)
    var InSyncPolicy: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var HardLinkPolicy: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var ProviderStatus: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val ProviderName: CPointer<UShortVar> get() = arrayMemberAt(28L)
    val ProviderVersion: CPointer<UShortVar> get() = arrayMemberAt(540L)
    var SyncRootIdentityLength: UInt
        get() = memberAt<UIntVar>(1052L).value
        set(value) {
            memberAt<UIntVar>(1052L).value = value
        }
    val SyncRootIdentity: CPointer<UByteVar> get() = arrayMemberAt(1056L)
}

class CF_SYNC_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var StructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Code: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var DescriptionOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DescriptionLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var DeviceIdOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DeviceIdLength: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias CF_UPDATE_FLAGS = Int

const val CF_UPDATE_FLAG_NONE: Int = 0

const val CF_UPDATE_FLAG_VERIFY_IN_SYNC: Int = 1

const val CF_UPDATE_FLAG_MARK_IN_SYNC: Int = 2

const val CF_UPDATE_FLAG_DEHYDRATE: Int = 4

const val CF_UPDATE_FLAG_ENABLE_ON_DEMAND_POPULATION: Int = 8

const val CF_UPDATE_FLAG_DISABLE_ON_DEMAND_POPULATION: Int = 16

const val CF_UPDATE_FLAG_REMOVE_FILE_IDENTITY: Int = 32

const val CF_UPDATE_FLAG_CLEAR_IN_SYNC: Int = 64

const val CF_UPDATE_FLAG_REMOVE_PROPERTY: Int = 128

const val CF_UPDATE_FLAG_PASSTHROUGH_FS_METADATA: Int = 256

const val CF_UPDATE_FLAG_ALWAYS_FULL: Int = 512

const val CF_UPDATE_FLAG_ALLOW_PARTIAL: Int = 1024

