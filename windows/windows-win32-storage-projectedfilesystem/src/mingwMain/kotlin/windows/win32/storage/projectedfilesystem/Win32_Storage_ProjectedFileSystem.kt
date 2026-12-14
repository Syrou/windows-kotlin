@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.projectedfilesystem

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(19)

fun PrjStartVirtualizing(virtualizationRootPath: CPointer<*>?, callbacks: CPointer<*>?, instanceContext: CPointer<*>?, options: CPointer<*>?, namespaceVirtualizationContext: CPointer<*>?): Int = proc(procs, 0, "PROJECTEDFSLIB.dll", "PrjStartVirtualizing").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(virtualizationRootPath), address(callbacks), address(instanceContext), address(options), address(namespaceVirtualizationContext))

fun PrjStartVirtualizing(virtualizationRootPath: CValuesRef<*>?, callbacks: CValuesRef<*>?, instanceContext: CValuesRef<*>?, options: CValuesRef<*>?, namespaceVirtualizationContext: CValuesRef<*>?): Int = memScoped { PrjStartVirtualizing(virtualizationRootPath?.getPointer(this), callbacks?.getPointer(this), instanceContext?.getPointer(this), options?.getPointer(this), namespaceVirtualizationContext?.getPointer(this)) }

fun PrjStopVirtualizing(namespaceVirtualizationContext: CPointer<*>?): Unit = proc(procs, 1, "PROJECTEDFSLIB.dll", "PrjStopVirtualizing").toCPointer<CFunction<(Long) -> Unit>>()!!(address(namespaceVirtualizationContext))

fun PrjStopVirtualizing(namespaceVirtualizationContext: CValuesRef<*>?): Unit = memScoped { PrjStopVirtualizing(namespaceVirtualizationContext?.getPointer(this)) }

fun PrjClearNegativePathCache(namespaceVirtualizationContext: CPointer<*>?, totalEntryNumber: CPointer<*>?): Int = proc(procs, 2, "PROJECTEDFSLIB.dll", "PrjClearNegativePathCache").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(namespaceVirtualizationContext), address(totalEntryNumber))

fun PrjClearNegativePathCache(namespaceVirtualizationContext: CValuesRef<*>?, totalEntryNumber: CValuesRef<*>?): Int = memScoped { PrjClearNegativePathCache(namespaceVirtualizationContext?.getPointer(this), totalEntryNumber?.getPointer(this)) }

fun PrjGetVirtualizationInstanceInfo(namespaceVirtualizationContext: CPointer<*>?, virtualizationInstanceInfo: CPointer<*>?): Int = proc(procs, 3, "PROJECTEDFSLIB.dll", "PrjGetVirtualizationInstanceInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(namespaceVirtualizationContext), address(virtualizationInstanceInfo))

fun PrjGetVirtualizationInstanceInfo(namespaceVirtualizationContext: CValuesRef<*>?, virtualizationInstanceInfo: CValuesRef<*>?): Int = memScoped { PrjGetVirtualizationInstanceInfo(namespaceVirtualizationContext?.getPointer(this), virtualizationInstanceInfo?.getPointer(this)) }

fun PrjMarkDirectoryAsPlaceholder(rootPathName: CPointer<*>?, targetPathName: CPointer<*>?, versionInfo: CPointer<*>?, virtualizationInstanceID: CPointer<*>?): Int = proc(procs, 4, "PROJECTEDFSLIB.dll", "PrjMarkDirectoryAsPlaceholder").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(rootPathName), address(targetPathName), address(versionInfo), address(virtualizationInstanceID))

fun PrjMarkDirectoryAsPlaceholder(rootPathName: CValuesRef<*>?, targetPathName: CValuesRef<*>?, versionInfo: CValuesRef<*>?, virtualizationInstanceID: CValuesRef<*>?): Int = memScoped { PrjMarkDirectoryAsPlaceholder(rootPathName?.getPointer(this), targetPathName?.getPointer(this), versionInfo?.getPointer(this), virtualizationInstanceID?.getPointer(this)) }

fun PrjWritePlaceholderInfo(namespaceVirtualizationContext: CPointer<*>?, destinationFileName: CPointer<*>?, placeholderInfo: CPointer<*>?, placeholderInfoSize: UInt): Int = proc(procs, 5, "PROJECTEDFSLIB.dll", "PrjWritePlaceholderInfo").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(namespaceVirtualizationContext), address(destinationFileName), address(placeholderInfo), placeholderInfoSize.toInt())

fun PrjWritePlaceholderInfo(namespaceVirtualizationContext: CValuesRef<*>?, destinationFileName: CValuesRef<*>?, placeholderInfo: CValuesRef<*>?, placeholderInfoSize: UInt): Int = memScoped { PrjWritePlaceholderInfo(namespaceVirtualizationContext?.getPointer(this), destinationFileName?.getPointer(this), placeholderInfo?.getPointer(this), placeholderInfoSize) }

fun PrjWritePlaceholderInfo2(namespaceVirtualizationContext: CPointer<*>?, destinationFileName: CPointer<*>?, placeholderInfo: CPointer<*>?, placeholderInfoSize: UInt, ExtendedInfo: CPointer<*>?): Int = proc(procs, 6, "PROJECTEDFSLIB.dll", "PrjWritePlaceholderInfo2").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(namespaceVirtualizationContext), address(destinationFileName), address(placeholderInfo), placeholderInfoSize.toInt(), address(ExtendedInfo))

fun PrjWritePlaceholderInfo2(namespaceVirtualizationContext: CValuesRef<*>?, destinationFileName: CValuesRef<*>?, placeholderInfo: CValuesRef<*>?, placeholderInfoSize: UInt, ExtendedInfo: CValuesRef<*>?): Int = memScoped { PrjWritePlaceholderInfo2(namespaceVirtualizationContext?.getPointer(this), destinationFileName?.getPointer(this), placeholderInfo?.getPointer(this), placeholderInfoSize, ExtendedInfo?.getPointer(this)) }

fun PrjUpdateFileIfNeeded(namespaceVirtualizationContext: CPointer<*>?, destinationFileName: CPointer<*>?, placeholderInfo: CPointer<*>?, placeholderInfoSize: UInt, updateFlags: Int, failureReason: CPointer<*>?): Int = proc(procs, 7, "PROJECTEDFSLIB.dll", "PrjUpdateFileIfNeeded").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(namespaceVirtualizationContext), address(destinationFileName), address(placeholderInfo), placeholderInfoSize.toInt(), updateFlags, address(failureReason))

fun PrjUpdateFileIfNeeded(namespaceVirtualizationContext: CValuesRef<*>?, destinationFileName: CValuesRef<*>?, placeholderInfo: CValuesRef<*>?, placeholderInfoSize: UInt, updateFlags: Int, failureReason: CValuesRef<*>?): Int = memScoped { PrjUpdateFileIfNeeded(namespaceVirtualizationContext?.getPointer(this), destinationFileName?.getPointer(this), placeholderInfo?.getPointer(this), placeholderInfoSize, updateFlags, failureReason?.getPointer(this)) }

fun PrjDeleteFile(namespaceVirtualizationContext: CPointer<*>?, destinationFileName: CPointer<*>?, updateFlags: Int, failureReason: CPointer<*>?): Int = proc(procs, 8, "PROJECTEDFSLIB.dll", "PrjDeleteFile").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(namespaceVirtualizationContext), address(destinationFileName), updateFlags, address(failureReason))

fun PrjDeleteFile(namespaceVirtualizationContext: CValuesRef<*>?, destinationFileName: CValuesRef<*>?, updateFlags: Int, failureReason: CValuesRef<*>?): Int = memScoped { PrjDeleteFile(namespaceVirtualizationContext?.getPointer(this), destinationFileName?.getPointer(this), updateFlags, failureReason?.getPointer(this)) }

fun PrjWriteFileData(namespaceVirtualizationContext: CPointer<*>?, dataStreamId: CPointer<*>?, buffer: CPointer<*>?, byteOffset: ULong, length: UInt): Int = proc(procs, 9, "PROJECTEDFSLIB.dll", "PrjWriteFileData").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(namespaceVirtualizationContext), address(dataStreamId), address(buffer), byteOffset.toLong(), length.toInt())

fun PrjWriteFileData(namespaceVirtualizationContext: CValuesRef<*>?, dataStreamId: CValuesRef<*>?, buffer: CValuesRef<*>?, byteOffset: ULong, length: UInt): Int = memScoped { PrjWriteFileData(namespaceVirtualizationContext?.getPointer(this), dataStreamId?.getPointer(this), buffer?.getPointer(this), byteOffset, length) }

fun PrjGetOnDiskFileState(destinationFileName: CPointer<*>?, fileState: CPointer<*>?): Int = proc(procs, 10, "PROJECTEDFSLIB.dll", "PrjGetOnDiskFileState").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(destinationFileName), address(fileState))

fun PrjGetOnDiskFileState(destinationFileName: CValuesRef<*>?, fileState: CValuesRef<*>?): Int = memScoped { PrjGetOnDiskFileState(destinationFileName?.getPointer(this), fileState?.getPointer(this)) }

fun PrjAllocateAlignedBuffer(namespaceVirtualizationContext: CPointer<*>?, size: ULong): COpaquePointer? = proc(procs, 11, "PROJECTEDFSLIB.dll", "PrjAllocateAlignedBuffer").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(namespaceVirtualizationContext), size.toLong()).toCPointer<COpaque>()

fun PrjAllocateAlignedBuffer(namespaceVirtualizationContext: CValuesRef<*>?, size: ULong): COpaquePointer? = memScoped { PrjAllocateAlignedBuffer(namespaceVirtualizationContext?.getPointer(this), size) }

fun PrjFreeAlignedBuffer(buffer: CPointer<*>?): Unit = proc(procs, 12, "PROJECTEDFSLIB.dll", "PrjFreeAlignedBuffer").toCPointer<CFunction<(Long) -> Unit>>()!!(address(buffer))

fun PrjFreeAlignedBuffer(buffer: CValuesRef<*>?): Unit = memScoped { PrjFreeAlignedBuffer(buffer?.getPointer(this)) }

fun PrjCompleteCommand(namespaceVirtualizationContext: CPointer<*>?, commandId: Int, completionResult: Int, extendedParameters: CPointer<*>?): Int = proc(procs, 13, "PROJECTEDFSLIB.dll", "PrjCompleteCommand").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(namespaceVirtualizationContext), commandId, completionResult, address(extendedParameters))

fun PrjCompleteCommand(namespaceVirtualizationContext: CValuesRef<*>?, commandId: Int, completionResult: Int, extendedParameters: CValuesRef<*>?): Int = memScoped { PrjCompleteCommand(namespaceVirtualizationContext?.getPointer(this), commandId, completionResult, extendedParameters?.getPointer(this)) }

fun PrjFillDirEntryBuffer(fileName: CPointer<*>?, fileBasicInfo: CPointer<*>?, dirEntryBufferHandle: CPointer<*>?): Int = proc(procs, 14, "PROJECTEDFSLIB.dll", "PrjFillDirEntryBuffer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(fileName), address(fileBasicInfo), address(dirEntryBufferHandle))

fun PrjFillDirEntryBuffer(fileName: CValuesRef<*>?, fileBasicInfo: CValuesRef<*>?, dirEntryBufferHandle: CValuesRef<*>?): Int = memScoped { PrjFillDirEntryBuffer(fileName?.getPointer(this), fileBasicInfo?.getPointer(this), dirEntryBufferHandle?.getPointer(this)) }

fun PrjFillDirEntryBuffer2(dirEntryBufferHandle: CPointer<*>?, fileName: CPointer<*>?, fileBasicInfo: CPointer<*>?, extendedInfo: CPointer<*>?): Int = proc(procs, 15, "PROJECTEDFSLIB.dll", "PrjFillDirEntryBuffer2").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(dirEntryBufferHandle), address(fileName), address(fileBasicInfo), address(extendedInfo))

fun PrjFillDirEntryBuffer2(dirEntryBufferHandle: CValuesRef<*>?, fileName: CValuesRef<*>?, fileBasicInfo: CValuesRef<*>?, extendedInfo: CValuesRef<*>?): Int = memScoped { PrjFillDirEntryBuffer2(dirEntryBufferHandle?.getPointer(this), fileName?.getPointer(this), fileBasicInfo?.getPointer(this), extendedInfo?.getPointer(this)) }

fun PrjFileNameMatch(fileNameToCheck: CPointer<*>?, pattern: CPointer<*>?): UByte = proc(procs, 16, "PROJECTEDFSLIB.dll", "PrjFileNameMatch").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(fileNameToCheck), address(pattern)).toUByte()

fun PrjFileNameMatch(fileNameToCheck: CValuesRef<*>?, pattern: CValuesRef<*>?): UByte = memScoped { PrjFileNameMatch(fileNameToCheck?.getPointer(this), pattern?.getPointer(this)) }

fun PrjFileNameCompare(fileName1: CPointer<*>?, fileName2: CPointer<*>?): Int = proc(procs, 17, "PROJECTEDFSLIB.dll", "PrjFileNameCompare").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(fileName1), address(fileName2))

fun PrjFileNameCompare(fileName1: CValuesRef<*>?, fileName2: CValuesRef<*>?): Int = memScoped { PrjFileNameCompare(fileName1?.getPointer(this), fileName2?.getPointer(this)) }

fun PrjDoesNameContainWildCards(fileName: CPointer<*>?): UByte = proc(procs, 18, "PROJECTEDFSLIB.dll", "PrjDoesNameContainWildCards").toCPointer<CFunction<(Long) -> Int>>()!!(address(fileName)).toUByte()

fun PrjDoesNameContainWildCards(fileName: CValuesRef<*>?): UByte = memScoped { PrjDoesNameContainWildCards(fileName?.getPointer(this)) }

class PRJ_CALLBACKS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var StartDirectoryEnumerationCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var EndDirectoryEnumerationCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var GetDirectoryEnumerationCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var GetPlaceholderInfoCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var GetFileDataCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var QueryFileNameCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var NotificationCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var CancelCommandCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class PRJ_CALLBACK_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var NamespaceVirtualizationContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var CommandId: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val FileId: GUID get() = memberAt(20L)
    val DataStreamId: GUID get() = memberAt(36L)
    var FilePathName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var VersionInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var TriggeringProcessId: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var TriggeringProcessImageFileName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var InstanceContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

typealias PRJ_CALLBACK_DATA_FLAGS = Int

const val PRJ_CB_DATA_FLAG_ENUM_RESTART_SCAN: Int = 1

const val PRJ_CB_DATA_FLAG_ENUM_RETURN_SINGLE_ENTRY: Int = 2

class PRJ_COMPLETE_COMMAND_EXTENDED_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Notification_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var NotificationMask: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class _Enumeration_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var DirEntryBufferHandle: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
        }

        val Notification: _Notification_e__Struct get() = memberAt(0L)
        val Enumeration: _Enumeration_e__Struct get() = memberAt(0L)
    }

    var CommandType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias PRJ_COMPLETE_COMMAND_TYPE = Int

const val PRJ_COMPLETE_COMMAND_TYPE_NOTIFICATION: Int = 1

const val PRJ_COMPLETE_COMMAND_TYPE_ENUMERATION: Int = 2

typealias PRJ_DIR_ENTRY_BUFFER_HANDLE = COpaquePointer?

class PRJ_EXTENDED_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Symlink_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var TargetName: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
        }

        val Symlink: _Symlink_e__Struct get() = memberAt(0L)
    }

    var InfoType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var NextInfoOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias PRJ_EXT_INFO_TYPE = Int

const val PRJ_EXT_INFO_TYPE_SYMLINK: Int = 1

class PRJ_FILE_BASIC_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var IsDirectory: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var FileSize: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var CreationTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var LastAccessTime: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var LastWriteTime: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var ChangeTime: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var FileAttributes: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

typealias PRJ_FILE_STATE = Int

const val PRJ_FILE_STATE_PLACEHOLDER: Int = 1

const val PRJ_FILE_STATE_HYDRATED_PLACEHOLDER: Int = 2

const val PRJ_FILE_STATE_DIRTY_PLACEHOLDER: Int = 4

const val PRJ_FILE_STATE_FULL: Int = 8

const val PRJ_FILE_STATE_TOMBSTONE: Int = 16

typealias PRJ_NAMESPACE_VIRTUALIZATION_CONTEXT = COpaquePointer?

typealias PRJ_NOTIFICATION = Int

const val PRJ_NOTIFICATION_FILE_OPENED: Int = 2

const val PRJ_NOTIFICATION_NEW_FILE_CREATED: Int = 4

const val PRJ_NOTIFICATION_FILE_OVERWRITTEN: Int = 8

const val PRJ_NOTIFICATION_PRE_DELETE: Int = 16

const val PRJ_NOTIFICATION_PRE_RENAME: Int = 32

const val PRJ_NOTIFICATION_PRE_SET_HARDLINK: Int = 64

const val PRJ_NOTIFICATION_FILE_RENAMED: Int = 128

const val PRJ_NOTIFICATION_HARDLINK_CREATED: Int = 256

const val PRJ_NOTIFICATION_FILE_HANDLE_CLOSED_NO_MODIFICATION: Int = 512

const val PRJ_NOTIFICATION_FILE_HANDLE_CLOSED_FILE_MODIFIED: Int = 1024

const val PRJ_NOTIFICATION_FILE_HANDLE_CLOSED_FILE_DELETED: Int = 2048

const val PRJ_NOTIFICATION_FILE_PRE_CONVERT_TO_FULL: Int = 4096

class PRJ_NOTIFICATION_MAPPING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NotificationBitMask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NotificationRoot: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class PRJ_NOTIFICATION_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _PostCreate_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var NotificationMask: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _FileRenamed_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var NotificationMask: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _FileDeletedOnHandleClose_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var IsFileModified: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val PostCreate: _PostCreate_e__Struct get() = memberAt(0L)
    val FileRenamed: _FileRenamed_e__Struct get() = memberAt(0L)
    val FileDeletedOnHandleClose: _FileDeletedOnHandleClose_e__Struct get() = memberAt(0L)
}

typealias PRJ_NOTIFY_TYPES = UInt

const val PRJ_NOTIFY_NONE: UInt = 0x0u

const val PRJ_NOTIFY_SUPPRESS_NOTIFICATIONS: UInt = 0x1u

const val PRJ_NOTIFY_FILE_OPENED: UInt = 0x2u

const val PRJ_NOTIFY_NEW_FILE_CREATED: UInt = 0x4u

const val PRJ_NOTIFY_FILE_OVERWRITTEN: UInt = 0x8u

const val PRJ_NOTIFY_PRE_DELETE: UInt = 0x10u

const val PRJ_NOTIFY_PRE_RENAME: UInt = 0x20u

const val PRJ_NOTIFY_PRE_SET_HARDLINK: UInt = 0x40u

const val PRJ_NOTIFY_FILE_RENAMED: UInt = 0x80u

const val PRJ_NOTIFY_HARDLINK_CREATED: UInt = 0x100u

const val PRJ_NOTIFY_FILE_HANDLE_CLOSED_NO_MODIFICATION: UInt = 0x200u

const val PRJ_NOTIFY_FILE_HANDLE_CLOSED_FILE_MODIFIED: UInt = 0x400u

const val PRJ_NOTIFY_FILE_HANDLE_CLOSED_FILE_DELETED: UInt = 0x800u

const val PRJ_NOTIFY_FILE_PRE_CONVERT_TO_FULL: UInt = 0x1000u

const val PRJ_NOTIFY_USE_EXISTING_MASK: UInt = 0xffffffffu

typealias PRJ_PLACEHOLDER_ID = Int

const val PRJ_PLACEHOLDER_ID_LENGTH: Int = 128

class PRJ_PLACEHOLDER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(344, 8)

    class _EaInformation_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        var EaBufferSize: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var OffsetToFirstEa: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
    }

    class _SecurityInformation_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        var SecurityBufferSize: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var OffsetToSecurityDescriptor: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
    }

    class _StreamsInformation_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        var StreamsInfoBufferSize: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var OffsetToFirstStreamInfo: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
    }

    val FileBasicInfo: PRJ_FILE_BASIC_INFO get() = memberAt(0L)
    val EaInformation: _EaInformation_e__Struct get() = memberAt(56L)
    val SecurityInformation: _SecurityInformation_e__Struct get() = memberAt(64L)
    val StreamsInformation: _StreamsInformation_e__Struct get() = memberAt(72L)
    val VersionInfo: PRJ_PLACEHOLDER_VERSION_INFO get() = memberAt(80L)
    val VariableData: CPointer<UByteVar> get() = arrayMemberAt(336L)
}

class PRJ_PLACEHOLDER_VERSION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(256, 1)

    val ProviderID: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val ContentID: CPointer<UByteVar> get() = arrayMemberAt(128L)
}

typealias PRJ_STARTVIRTUALIZING_FLAGS = Int

const val PRJ_FLAG_NONE: Int = 0

const val PRJ_FLAG_USE_NEGATIVE_PATH_CACHE: Int = 1

class PRJ_STARTVIRTUALIZING_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Flags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var PoolThreadCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ConcurrentThreadCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NotificationMappings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var NotificationMappingsCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias PRJ_UPDATE_FAILURE_CAUSES = Int

const val PRJ_UPDATE_FAILURE_CAUSE_NONE: Int = 0

const val PRJ_UPDATE_FAILURE_CAUSE_DIRTY_METADATA: Int = 1

const val PRJ_UPDATE_FAILURE_CAUSE_DIRTY_DATA: Int = 2

const val PRJ_UPDATE_FAILURE_CAUSE_TOMBSTONE: Int = 4

const val PRJ_UPDATE_FAILURE_CAUSE_READ_ONLY: Int = 8

typealias PRJ_UPDATE_TYPES = Int

const val PRJ_UPDATE_NONE: Int = 0

const val PRJ_UPDATE_ALLOW_DIRTY_METADATA: Int = 1

const val PRJ_UPDATE_ALLOW_DIRTY_DATA: Int = 2

const val PRJ_UPDATE_ALLOW_TOMBSTONE: Int = 4

const val PRJ_UPDATE_RESERVED1: Int = 8

const val PRJ_UPDATE_RESERVED2: Int = 16

const val PRJ_UPDATE_ALLOW_READ_ONLY: Int = 32

const val PRJ_UPDATE_MAX_VAL: Int = 64

class PRJ_VIRTUALIZATION_INSTANCE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val InstanceID: GUID get() = memberAt(0L)
    var WriteAlignment: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

