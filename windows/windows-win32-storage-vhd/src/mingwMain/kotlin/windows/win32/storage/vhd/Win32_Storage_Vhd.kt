@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.vhd

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(29)

typealias APPLY_SNAPSHOT_VHDSET_FLAG = Int

const val APPLY_SNAPSHOT_VHDSET_FLAG_NONE: Int = 0

const val APPLY_SNAPSHOT_VHDSET_FLAG_WRITEABLE: Int = 1

class APPLY_SNAPSHOT_VHDSET_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 4)

        class _Version1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(32, 4)

            val SnapshotId: GUID get() = memberAt(0L)
            val LeafSnapshotId: GUID get() = memberAt(16L)
        }

        val Version1: _Version1_e__Struct get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

typealias APPLY_SNAPSHOT_VHDSET_VERSION = Int

const val APPLY_SNAPSHOT_VHDSET_VERSION_UNSPECIFIED: Int = 0

const val APPLY_SNAPSHOT_VHDSET_VERSION_1: Int = 1

typealias ATTACH_VIRTUAL_DISK_FLAG = Int

const val ATTACH_VIRTUAL_DISK_FLAG_NONE: Int = 0

const val ATTACH_VIRTUAL_DISK_FLAG_READ_ONLY: Int = 1

const val ATTACH_VIRTUAL_DISK_FLAG_NO_DRIVE_LETTER: Int = 2

const val ATTACH_VIRTUAL_DISK_FLAG_PERMANENT_LIFETIME: Int = 4

const val ATTACH_VIRTUAL_DISK_FLAG_NO_LOCAL_HOST: Int = 8

const val ATTACH_VIRTUAL_DISK_FLAG_NO_SECURITY_DESCRIPTOR: Int = 16

const val ATTACH_VIRTUAL_DISK_FLAG_BYPASS_DEFAULT_ENCRYPTION_POLICY: Int = 32

const val ATTACH_VIRTUAL_DISK_FLAG_NON_PNP: Int = 64

const val ATTACH_VIRTUAL_DISK_FLAG_RESTRICTED_RANGE: Int = 128

const val ATTACH_VIRTUAL_DISK_FLAG_SINGLE_PARTITION: Int = 256

const val ATTACH_VIRTUAL_DISK_FLAG_REGISTER_VOLUME: Int = 512

const val ATTACH_VIRTUAL_DISK_FLAG_AT_BOOT: Int = 1024

class ATTACH_VIRTUAL_DISK_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        class _Version1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var Reserved: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class _Version2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var RestrictedOffset: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
            var RestrictedLength: ULong
                get() = memberAt<ULongVar>(8L).value
                set(value) {
                    memberAt<ULongVar>(8L).value = value
                }
        }

        val Version1: _Version1_e__Struct get() = memberAt(0L)
        val Version2: _Version2_e__Struct get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias ATTACH_VIRTUAL_DISK_VERSION = Int

const val ATTACH_VIRTUAL_DISK_VERSION_UNSPECIFIED: Int = 0

const val ATTACH_VIRTUAL_DISK_VERSION_1: Int = 1

const val ATTACH_VIRTUAL_DISK_VERSION_2: Int = 2

val VIRTUAL_STORAGE_TYPE_VENDOR_UNKNOWN: CValue<GUID> get() = guidOf(0x0u, 0x0u, 0x0u, 0x0uL)

val VIRTUAL_STORAGE_TYPE_VENDOR_MICROSOFT: CValue<GUID> get() = guidOf(0xec984aecu, 0xa0f9u, 0x47e9u, 0x901f71415a66345buL)

const val VIRTUAL_STORAGE_TYPE_DEVICE_UNKNOWN: UInt = 0x0u

const val VIRTUAL_STORAGE_TYPE_DEVICE_ISO: UInt = 0x1u

const val VIRTUAL_STORAGE_TYPE_DEVICE_VHD: UInt = 0x2u

const val VIRTUAL_STORAGE_TYPE_DEVICE_VHDX: UInt = 0x3u

const val VIRTUAL_STORAGE_TYPE_DEVICE_VHDSET: UInt = 0x4u

const val OPEN_VIRTUAL_DISK_RW_DEPTH_DEFAULT: UInt = 0x1u

const val CREATE_VIRTUAL_DISK_PARAMETERS_DEFAULT_BLOCK_SIZE: UInt = 0x0u

const val CREATE_VIRTUAL_DISK_PARAMETERS_DEFAULT_SECTOR_SIZE: UInt = 0x0u

const val VIRTUAL_DISK_MAXIMUM_CHANGE_TRACKING_ID_LENGTH: UInt = 0x100u

const val MERGE_VIRTUAL_DISK_DEFAULT_MERGE_DEPTH: UInt = 0x1u

fun OpenVirtualDisk(VirtualStorageType: CPointer<*>?, Path: CPointer<*>?, VirtualDiskAccessMask: Int, Flags: Int, Parameters: CPointer<*>?, Handle: CPointer<*>?): UInt = proc(procs, 0, "VirtDisk.dll", "OpenVirtualDisk").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(VirtualStorageType), address(Path), VirtualDiskAccessMask, Flags, address(Parameters), address(Handle)).toUInt()

fun OpenVirtualDisk(VirtualStorageType: CValuesRef<*>?, Path: CValuesRef<*>?, VirtualDiskAccessMask: Int, Flags: Int, Parameters: CValuesRef<*>?, Handle: CValuesRef<*>?): UInt = memScoped { OpenVirtualDisk(VirtualStorageType?.getPointer(this), Path?.getPointer(this), VirtualDiskAccessMask, Flags, Parameters?.getPointer(this), Handle?.getPointer(this)) }

fun CreateVirtualDisk(VirtualStorageType: CPointer<*>?, Path: CPointer<*>?, VirtualDiskAccessMask: Int, SecurityDescriptor: CPointer<*>?, Flags: Int, ProviderSpecificFlags: UInt, Parameters: CPointer<*>?, Overlapped: CPointer<*>?, Handle: CPointer<*>?): UInt = proc(procs, 1, "VirtDisk.dll", "CreateVirtualDisk").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(VirtualStorageType), address(Path), VirtualDiskAccessMask, address(SecurityDescriptor), Flags, ProviderSpecificFlags.toInt(), address(Parameters), address(Overlapped), address(Handle)).toUInt()

fun CreateVirtualDisk(VirtualStorageType: CValuesRef<*>?, Path: CValuesRef<*>?, VirtualDiskAccessMask: Int, SecurityDescriptor: CValuesRef<*>?, Flags: Int, ProviderSpecificFlags: UInt, Parameters: CValuesRef<*>?, Overlapped: CValuesRef<*>?, Handle: CValuesRef<*>?): UInt = memScoped { CreateVirtualDisk(VirtualStorageType?.getPointer(this), Path?.getPointer(this), VirtualDiskAccessMask, SecurityDescriptor?.getPointer(this), Flags, ProviderSpecificFlags, Parameters?.getPointer(this), Overlapped?.getPointer(this), Handle?.getPointer(this)) }

fun AttachVirtualDisk(VirtualDiskHandle: CPointer<*>?, SecurityDescriptor: CPointer<*>?, Flags: Int, ProviderSpecificFlags: UInt, Parameters: CPointer<*>?, Overlapped: CPointer<*>?): UInt = proc(procs, 2, "VirtDisk.dll", "AttachVirtualDisk").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(VirtualDiskHandle), address(SecurityDescriptor), Flags, ProviderSpecificFlags.toInt(), address(Parameters), address(Overlapped)).toUInt()

fun AttachVirtualDisk(VirtualDiskHandle: CValuesRef<*>?, SecurityDescriptor: CValuesRef<*>?, Flags: Int, ProviderSpecificFlags: UInt, Parameters: CValuesRef<*>?, Overlapped: CValuesRef<*>?): UInt = memScoped { AttachVirtualDisk(VirtualDiskHandle?.getPointer(this), SecurityDescriptor?.getPointer(this), Flags, ProviderSpecificFlags, Parameters?.getPointer(this), Overlapped?.getPointer(this)) }

fun DetachVirtualDisk(VirtualDiskHandle: CPointer<*>?, Flags: Int, ProviderSpecificFlags: UInt): UInt = proc(procs, 3, "VirtDisk.dll", "DetachVirtualDisk").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(VirtualDiskHandle), Flags, ProviderSpecificFlags.toInt()).toUInt()

fun DetachVirtualDisk(VirtualDiskHandle: CValuesRef<*>?, Flags: Int, ProviderSpecificFlags: UInt): UInt = memScoped { DetachVirtualDisk(VirtualDiskHandle?.getPointer(this), Flags, ProviderSpecificFlags) }

fun GetVirtualDiskPhysicalPath(VirtualDiskHandle: CPointer<*>?, DiskPathSizeInBytes: CPointer<*>?, DiskPath: CPointer<*>?): UInt = proc(procs, 4, "VirtDisk.dll", "GetVirtualDiskPhysicalPath").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(VirtualDiskHandle), address(DiskPathSizeInBytes), address(DiskPath)).toUInt()

fun GetVirtualDiskPhysicalPath(VirtualDiskHandle: CValuesRef<*>?, DiskPathSizeInBytes: CValuesRef<*>?, DiskPath: CValuesRef<*>?): UInt = memScoped { GetVirtualDiskPhysicalPath(VirtualDiskHandle?.getPointer(this), DiskPathSizeInBytes?.getPointer(this), DiskPath?.getPointer(this)) }

fun GetAllAttachedVirtualDiskPhysicalPaths(PathsBufferSizeInBytes: CPointer<*>?, PathsBuffer: CPointer<*>?): UInt = proc(procs, 5, "VirtDisk.dll", "GetAllAttachedVirtualDiskPhysicalPaths").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(PathsBufferSizeInBytes), address(PathsBuffer)).toUInt()

fun GetAllAttachedVirtualDiskPhysicalPaths(PathsBufferSizeInBytes: CValuesRef<*>?, PathsBuffer: CValuesRef<*>?): UInt = memScoped { GetAllAttachedVirtualDiskPhysicalPaths(PathsBufferSizeInBytes?.getPointer(this), PathsBuffer?.getPointer(this)) }

fun GetStorageDependencyInformation(ObjectHandle: CPointer<*>?, Flags: Int, StorageDependencyInfoSize: UInt, StorageDependencyInfo: CPointer<*>?, SizeUsed: CPointer<*>?): UInt = proc(procs, 6, "VirtDisk.dll", "GetStorageDependencyInformation").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(ObjectHandle), Flags, StorageDependencyInfoSize.toInt(), address(StorageDependencyInfo), address(SizeUsed)).toUInt()

fun GetStorageDependencyInformation(ObjectHandle: CValuesRef<*>?, Flags: Int, StorageDependencyInfoSize: UInt, StorageDependencyInfo: CValuesRef<*>?, SizeUsed: CValuesRef<*>?): UInt = memScoped { GetStorageDependencyInformation(ObjectHandle?.getPointer(this), Flags, StorageDependencyInfoSize, StorageDependencyInfo?.getPointer(this), SizeUsed?.getPointer(this)) }

fun GetVirtualDiskInformation(VirtualDiskHandle: CPointer<*>?, VirtualDiskInfoSize: CPointer<*>?, VirtualDiskInfo: CPointer<*>?, SizeUsed: CPointer<*>?): UInt = proc(procs, 7, "VirtDisk.dll", "GetVirtualDiskInformation").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(VirtualDiskHandle), address(VirtualDiskInfoSize), address(VirtualDiskInfo), address(SizeUsed)).toUInt()

fun GetVirtualDiskInformation(VirtualDiskHandle: CValuesRef<*>?, VirtualDiskInfoSize: CValuesRef<*>?, VirtualDiskInfo: CValuesRef<*>?, SizeUsed: CValuesRef<*>?): UInt = memScoped { GetVirtualDiskInformation(VirtualDiskHandle?.getPointer(this), VirtualDiskInfoSize?.getPointer(this), VirtualDiskInfo?.getPointer(this), SizeUsed?.getPointer(this)) }

fun SetVirtualDiskInformation(VirtualDiskHandle: CPointer<*>?, VirtualDiskInfo: CPointer<*>?): UInt = proc(procs, 8, "VirtDisk.dll", "SetVirtualDiskInformation").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(VirtualDiskHandle), address(VirtualDiskInfo)).toUInt()

fun SetVirtualDiskInformation(VirtualDiskHandle: CValuesRef<*>?, VirtualDiskInfo: CValuesRef<*>?): UInt = memScoped { SetVirtualDiskInformation(VirtualDiskHandle?.getPointer(this), VirtualDiskInfo?.getPointer(this)) }

fun EnumerateVirtualDiskMetadata(VirtualDiskHandle: CPointer<*>?, NumberOfItems: CPointer<*>?, Items: CPointer<*>?): UInt = proc(procs, 9, "VirtDisk.dll", "EnumerateVirtualDiskMetadata").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(VirtualDiskHandle), address(NumberOfItems), address(Items)).toUInt()

fun EnumerateVirtualDiskMetadata(VirtualDiskHandle: CValuesRef<*>?, NumberOfItems: CValuesRef<*>?, Items: CValuesRef<*>?): UInt = memScoped { EnumerateVirtualDiskMetadata(VirtualDiskHandle?.getPointer(this), NumberOfItems?.getPointer(this), Items?.getPointer(this)) }

fun GetVirtualDiskMetadata(VirtualDiskHandle: CPointer<*>?, Item: CPointer<*>?, MetaDataSize: CPointer<*>?, MetaData: CPointer<*>?): UInt = proc(procs, 10, "VirtDisk.dll", "GetVirtualDiskMetadata").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(VirtualDiskHandle), address(Item), address(MetaDataSize), address(MetaData)).toUInt()

fun GetVirtualDiskMetadata(VirtualDiskHandle: CValuesRef<*>?, Item: CValuesRef<*>?, MetaDataSize: CValuesRef<*>?, MetaData: CValuesRef<*>?): UInt = memScoped { GetVirtualDiskMetadata(VirtualDiskHandle?.getPointer(this), Item?.getPointer(this), MetaDataSize?.getPointer(this), MetaData?.getPointer(this)) }

fun SetVirtualDiskMetadata(VirtualDiskHandle: CPointer<*>?, Item: CPointer<*>?, MetaDataSize: UInt, MetaData: CPointer<*>?): UInt = proc(procs, 11, "VirtDisk.dll", "SetVirtualDiskMetadata").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(VirtualDiskHandle), address(Item), MetaDataSize.toInt(), address(MetaData)).toUInt()

fun SetVirtualDiskMetadata(VirtualDiskHandle: CValuesRef<*>?, Item: CValuesRef<*>?, MetaDataSize: UInt, MetaData: CValuesRef<*>?): UInt = memScoped { SetVirtualDiskMetadata(VirtualDiskHandle?.getPointer(this), Item?.getPointer(this), MetaDataSize, MetaData?.getPointer(this)) }

fun DeleteVirtualDiskMetadata(VirtualDiskHandle: CPointer<*>?, Item: CPointer<*>?): UInt = proc(procs, 12, "VirtDisk.dll", "DeleteVirtualDiskMetadata").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(VirtualDiskHandle), address(Item)).toUInt()

fun DeleteVirtualDiskMetadata(VirtualDiskHandle: CValuesRef<*>?, Item: CValuesRef<*>?): UInt = memScoped { DeleteVirtualDiskMetadata(VirtualDiskHandle?.getPointer(this), Item?.getPointer(this)) }

fun GetVirtualDiskOperationProgress(VirtualDiskHandle: CPointer<*>?, Overlapped: CPointer<*>?, Progress: CPointer<*>?): UInt = proc(procs, 13, "VirtDisk.dll", "GetVirtualDiskOperationProgress").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(VirtualDiskHandle), address(Overlapped), address(Progress)).toUInt()

fun GetVirtualDiskOperationProgress(VirtualDiskHandle: CValuesRef<*>?, Overlapped: CValuesRef<*>?, Progress: CValuesRef<*>?): UInt = memScoped { GetVirtualDiskOperationProgress(VirtualDiskHandle?.getPointer(this), Overlapped?.getPointer(this), Progress?.getPointer(this)) }

fun CompactVirtualDisk(VirtualDiskHandle: CPointer<*>?, Flags: Int, Parameters: CPointer<*>?, Overlapped: CPointer<*>?): UInt = proc(procs, 14, "VirtDisk.dll", "CompactVirtualDisk").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(VirtualDiskHandle), Flags, address(Parameters), address(Overlapped)).toUInt()

fun CompactVirtualDisk(VirtualDiskHandle: CValuesRef<*>?, Flags: Int, Parameters: CValuesRef<*>?, Overlapped: CValuesRef<*>?): UInt = memScoped { CompactVirtualDisk(VirtualDiskHandle?.getPointer(this), Flags, Parameters?.getPointer(this), Overlapped?.getPointer(this)) }

fun MergeVirtualDisk(VirtualDiskHandle: CPointer<*>?, Flags: Int, Parameters: CPointer<*>?, Overlapped: CPointer<*>?): UInt = proc(procs, 15, "VirtDisk.dll", "MergeVirtualDisk").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(VirtualDiskHandle), Flags, address(Parameters), address(Overlapped)).toUInt()

fun MergeVirtualDisk(VirtualDiskHandle: CValuesRef<*>?, Flags: Int, Parameters: CValuesRef<*>?, Overlapped: CValuesRef<*>?): UInt = memScoped { MergeVirtualDisk(VirtualDiskHandle?.getPointer(this), Flags, Parameters?.getPointer(this), Overlapped?.getPointer(this)) }

fun ExpandVirtualDisk(VirtualDiskHandle: CPointer<*>?, Flags: Int, Parameters: CPointer<*>?, Overlapped: CPointer<*>?): UInt = proc(procs, 16, "VirtDisk.dll", "ExpandVirtualDisk").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(VirtualDiskHandle), Flags, address(Parameters), address(Overlapped)).toUInt()

fun ExpandVirtualDisk(VirtualDiskHandle: CValuesRef<*>?, Flags: Int, Parameters: CValuesRef<*>?, Overlapped: CValuesRef<*>?): UInt = memScoped { ExpandVirtualDisk(VirtualDiskHandle?.getPointer(this), Flags, Parameters?.getPointer(this), Overlapped?.getPointer(this)) }

fun ResizeVirtualDisk(VirtualDiskHandle: CPointer<*>?, Flags: Int, Parameters: CPointer<*>?, Overlapped: CPointer<*>?): UInt = proc(procs, 17, "VirtDisk.dll", "ResizeVirtualDisk").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(VirtualDiskHandle), Flags, address(Parameters), address(Overlapped)).toUInt()

fun ResizeVirtualDisk(VirtualDiskHandle: CValuesRef<*>?, Flags: Int, Parameters: CValuesRef<*>?, Overlapped: CValuesRef<*>?): UInt = memScoped { ResizeVirtualDisk(VirtualDiskHandle?.getPointer(this), Flags, Parameters?.getPointer(this), Overlapped?.getPointer(this)) }

fun MirrorVirtualDisk(VirtualDiskHandle: CPointer<*>?, Flags: Int, Parameters: CPointer<*>?, Overlapped: CPointer<*>?): UInt = proc(procs, 18, "VirtDisk.dll", "MirrorVirtualDisk").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(VirtualDiskHandle), Flags, address(Parameters), address(Overlapped)).toUInt()

fun MirrorVirtualDisk(VirtualDiskHandle: CValuesRef<*>?, Flags: Int, Parameters: CValuesRef<*>?, Overlapped: CValuesRef<*>?): UInt = memScoped { MirrorVirtualDisk(VirtualDiskHandle?.getPointer(this), Flags, Parameters?.getPointer(this), Overlapped?.getPointer(this)) }

fun BreakMirrorVirtualDisk(VirtualDiskHandle: CPointer<*>?): UInt = proc(procs, 19, "VirtDisk.dll", "BreakMirrorVirtualDisk").toCPointer<CFunction<(Long) -> Int>>()!!(address(VirtualDiskHandle)).toUInt()

fun BreakMirrorVirtualDisk(VirtualDiskHandle: CValuesRef<*>?): UInt = memScoped { BreakMirrorVirtualDisk(VirtualDiskHandle?.getPointer(this)) }

fun AddVirtualDiskParent(VirtualDiskHandle: CPointer<*>?, ParentPath: CPointer<*>?): UInt = proc(procs, 20, "VirtDisk.dll", "AddVirtualDiskParent").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(VirtualDiskHandle), address(ParentPath)).toUInt()

fun AddVirtualDiskParent(VirtualDiskHandle: CValuesRef<*>?, ParentPath: CValuesRef<*>?): UInt = memScoped { AddVirtualDiskParent(VirtualDiskHandle?.getPointer(this), ParentPath?.getPointer(this)) }

fun QueryChangesVirtualDisk(VirtualDiskHandle: CPointer<*>?, ChangeTrackingId: CPointer<*>?, ByteOffset: ULong, ByteLength: ULong, Flags: Int, Ranges: CPointer<*>?, RangeCount: CPointer<*>?, ProcessedLength: CPointer<*>?): UInt = proc(procs, 21, "VirtDisk.dll", "QueryChangesVirtualDisk").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(VirtualDiskHandle), address(ChangeTrackingId), ByteOffset.toLong(), ByteLength.toLong(), Flags, address(Ranges), address(RangeCount), address(ProcessedLength)).toUInt()

fun QueryChangesVirtualDisk(VirtualDiskHandle: CValuesRef<*>?, ChangeTrackingId: CValuesRef<*>?, ByteOffset: ULong, ByteLength: ULong, Flags: Int, Ranges: CValuesRef<*>?, RangeCount: CValuesRef<*>?, ProcessedLength: CValuesRef<*>?): UInt = memScoped { QueryChangesVirtualDisk(VirtualDiskHandle?.getPointer(this), ChangeTrackingId?.getPointer(this), ByteOffset, ByteLength, Flags, Ranges?.getPointer(this), RangeCount?.getPointer(this), ProcessedLength?.getPointer(this)) }

fun TakeSnapshotVhdSet(VirtualDiskHandle: CPointer<*>?, Parameters: CPointer<*>?, Flags: Int): UInt = proc(procs, 22, "VirtDisk.dll", "TakeSnapshotVhdSet").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(VirtualDiskHandle), address(Parameters), Flags).toUInt()

fun TakeSnapshotVhdSet(VirtualDiskHandle: CValuesRef<*>?, Parameters: CValuesRef<*>?, Flags: Int): UInt = memScoped { TakeSnapshotVhdSet(VirtualDiskHandle?.getPointer(this), Parameters?.getPointer(this), Flags) }

fun DeleteSnapshotVhdSet(VirtualDiskHandle: CPointer<*>?, Parameters: CPointer<*>?, Flags: Int): UInt = proc(procs, 23, "VirtDisk.dll", "DeleteSnapshotVhdSet").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(VirtualDiskHandle), address(Parameters), Flags).toUInt()

fun DeleteSnapshotVhdSet(VirtualDiskHandle: CValuesRef<*>?, Parameters: CValuesRef<*>?, Flags: Int): UInt = memScoped { DeleteSnapshotVhdSet(VirtualDiskHandle?.getPointer(this), Parameters?.getPointer(this), Flags) }

fun ModifyVhdSet(VirtualDiskHandle: CPointer<*>?, Parameters: CPointer<*>?, Flags: Int): UInt = proc(procs, 24, "VirtDisk.dll", "ModifyVhdSet").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(VirtualDiskHandle), address(Parameters), Flags).toUInt()

fun ModifyVhdSet(VirtualDiskHandle: CValuesRef<*>?, Parameters: CValuesRef<*>?, Flags: Int): UInt = memScoped { ModifyVhdSet(VirtualDiskHandle?.getPointer(this), Parameters?.getPointer(this), Flags) }

fun ApplySnapshotVhdSet(VirtualDiskHandle: CPointer<*>?, Parameters: CPointer<*>?, Flags: Int): UInt = proc(procs, 25, "VirtDisk.dll", "ApplySnapshotVhdSet").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(VirtualDiskHandle), address(Parameters), Flags).toUInt()

fun ApplySnapshotVhdSet(VirtualDiskHandle: CValuesRef<*>?, Parameters: CValuesRef<*>?, Flags: Int): UInt = memScoped { ApplySnapshotVhdSet(VirtualDiskHandle?.getPointer(this), Parameters?.getPointer(this), Flags) }

fun RawSCSIVirtualDisk(VirtualDiskHandle: CPointer<*>?, Parameters: CPointer<*>?, Flags: Int, Response: CPointer<*>?): UInt = proc(procs, 26, "VirtDisk.dll", "RawSCSIVirtualDisk").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(VirtualDiskHandle), address(Parameters), Flags, address(Response)).toUInt()

fun RawSCSIVirtualDisk(VirtualDiskHandle: CValuesRef<*>?, Parameters: CValuesRef<*>?, Flags: Int, Response: CValuesRef<*>?): UInt = memScoped { RawSCSIVirtualDisk(VirtualDiskHandle?.getPointer(this), Parameters?.getPointer(this), Flags, Response?.getPointer(this)) }

fun ForkVirtualDisk(VirtualDiskHandle: CPointer<*>?, Flags: Int, Parameters: CPointer<*>?, Overlapped: CPointer<*>?): UInt = proc(procs, 27, "VirtDisk.dll", "ForkVirtualDisk").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(VirtualDiskHandle), Flags, address(Parameters), address(Overlapped)).toUInt()

fun ForkVirtualDisk(VirtualDiskHandle: CValuesRef<*>?, Flags: Int, Parameters: CValuesRef<*>?, Overlapped: CValuesRef<*>?): UInt = memScoped { ForkVirtualDisk(VirtualDiskHandle?.getPointer(this), Flags, Parameters?.getPointer(this), Overlapped?.getPointer(this)) }

fun CompleteForkVirtualDisk(VirtualDiskHandle: CPointer<*>?): UInt = proc(procs, 28, "VirtDisk.dll", "CompleteForkVirtualDisk").toCPointer<CFunction<(Long) -> Int>>()!!(address(VirtualDiskHandle)).toUInt()

fun CompleteForkVirtualDisk(VirtualDiskHandle: CValuesRef<*>?): UInt = memScoped { CompleteForkVirtualDisk(VirtualDiskHandle?.getPointer(this)) }

typealias COMPACT_VIRTUAL_DISK_FLAG = Int

const val COMPACT_VIRTUAL_DISK_FLAG_NONE: Int = 0

const val COMPACT_VIRTUAL_DISK_FLAG_NO_ZERO_SCAN: Int = 1

const val COMPACT_VIRTUAL_DISK_FLAG_NO_BLOCK_MOVES: Int = 2

class COMPACT_VIRTUAL_DISK_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Version1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var Reserved: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Version1: _Version1_e__Struct get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

typealias COMPACT_VIRTUAL_DISK_VERSION = Int

const val COMPACT_VIRTUAL_DISK_VERSION_UNSPECIFIED: Int = 0

const val COMPACT_VIRTUAL_DISK_VERSION_1: Int = 1

typealias CREATE_VIRTUAL_DISK_FLAG = Int

const val CREATE_VIRTUAL_DISK_FLAG_NONE: Int = 0

const val CREATE_VIRTUAL_DISK_FLAG_FULL_PHYSICAL_ALLOCATION: Int = 1

const val CREATE_VIRTUAL_DISK_FLAG_PREVENT_WRITES_TO_SOURCE_DISK: Int = 2

const val CREATE_VIRTUAL_DISK_FLAG_DO_NOT_COPY_METADATA_FROM_PARENT: Int = 4

const val CREATE_VIRTUAL_DISK_FLAG_CREATE_BACKING_STORAGE: Int = 8

const val CREATE_VIRTUAL_DISK_FLAG_USE_CHANGE_TRACKING_SOURCE_LIMIT: Int = 16

const val CREATE_VIRTUAL_DISK_FLAG_PRESERVE_PARENT_CHANGE_TRACKING_STATE: Int = 32

const val CREATE_VIRTUAL_DISK_FLAG_VHD_SET_USE_ORIGINAL_BACKING_STORAGE: Int = 64

const val CREATE_VIRTUAL_DISK_FLAG_SPARSE_FILE: Int = 128

const val CREATE_VIRTUAL_DISK_FLAG_PMEM_COMPATIBLE: Int = 256

const val CREATE_VIRTUAL_DISK_FLAG_SUPPORT_COMPRESSED_VOLUMES: Int = 512

const val CREATE_VIRTUAL_DISK_FLAG_SUPPORT_SPARSE_FILES_ANY_FS: Int = 1024

class CREATE_VIRTUAL_DISK_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(184, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(176, 8)

        class _Version1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
            var ParentPath: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(32L).value
                set(value) {
                    memberAt<COpaquePointerVar>(32L).value = value
                }
            var SourcePath: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(40L).value
                set(value) {
                    memberAt<COpaquePointerVar>(40L).value = value
                }
        }

        class _Version2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(120, 8)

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
            var PhysicalSectorSizeInBytes: UInt
                get() = memberAt<UIntVar>(32L).value
                set(value) {
                    memberAt<UIntVar>(32L).value = value
                }
            var ParentPath: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(40L).value
                set(value) {
                    memberAt<COpaquePointerVar>(40L).value = value
                }
            var SourcePath: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(48L).value
                set(value) {
                    memberAt<COpaquePointerVar>(48L).value = value
                }
            var OpenFlags: Int
                get() = memberAt<IntVar>(56L).value
                set(value) {
                    memberAt<IntVar>(56L).value = value
                }
            val ParentVirtualStorageType: VIRTUAL_STORAGE_TYPE get() = memberAt(60L)
            val SourceVirtualStorageType: VIRTUAL_STORAGE_TYPE get() = memberAt(80L)
            val ResiliencyGuid: GUID get() = memberAt(100L)
        }

        class _Version3_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(152, 8)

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
            var PhysicalSectorSizeInBytes: UInt
                get() = memberAt<UIntVar>(32L).value
                set(value) {
                    memberAt<UIntVar>(32L).value = value
                }
            var ParentPath: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(40L).value
                set(value) {
                    memberAt<COpaquePointerVar>(40L).value = value
                }
            var SourcePath: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(48L).value
                set(value) {
                    memberAt<COpaquePointerVar>(48L).value = value
                }
            var OpenFlags: Int
                get() = memberAt<IntVar>(56L).value
                set(value) {
                    memberAt<IntVar>(56L).value = value
                }
            val ParentVirtualStorageType: VIRTUAL_STORAGE_TYPE get() = memberAt(60L)
            val SourceVirtualStorageType: VIRTUAL_STORAGE_TYPE get() = memberAt(80L)
            val ResiliencyGuid: GUID get() = memberAt(100L)
            var SourceLimitPath: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(120L).value
                set(value) {
                    memberAt<COpaquePointerVar>(120L).value = value
                }
            val BackingStorageType: VIRTUAL_STORAGE_TYPE get() = memberAt(128L)
        }

        class _Version4_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(176, 8)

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
            var PhysicalSectorSizeInBytes: UInt
                get() = memberAt<UIntVar>(32L).value
                set(value) {
                    memberAt<UIntVar>(32L).value = value
                }
            var ParentPath: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(40L).value
                set(value) {
                    memberAt<COpaquePointerVar>(40L).value = value
                }
            var SourcePath: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(48L).value
                set(value) {
                    memberAt<COpaquePointerVar>(48L).value = value
                }
            var OpenFlags: Int
                get() = memberAt<IntVar>(56L).value
                set(value) {
                    memberAt<IntVar>(56L).value = value
                }
            val ParentVirtualStorageType: VIRTUAL_STORAGE_TYPE get() = memberAt(60L)
            val SourceVirtualStorageType: VIRTUAL_STORAGE_TYPE get() = memberAt(80L)
            val ResiliencyGuid: GUID get() = memberAt(100L)
            var SourceLimitPath: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(120L).value
                set(value) {
                    memberAt<COpaquePointerVar>(120L).value = value
                }
            val BackingStorageType: VIRTUAL_STORAGE_TYPE get() = memberAt(128L)
            val PmemAddressAbstractionType: GUID get() = memberAt(148L)
            var DataAlignment: ULong
                get() = memberAt<ULongVar>(168L).value
                set(value) {
                    memberAt<ULongVar>(168L).value = value
                }
        }

        val Version1: _Version1_e__Struct get() = memberAt(0L)
        val Version2: _Version2_e__Struct get() = memberAt(0L)
        val Version3: _Version3_e__Struct get() = memberAt(0L)
        val Version4: _Version4_e__Struct get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias CREATE_VIRTUAL_DISK_VERSION = Int

const val CREATE_VIRTUAL_DISK_VERSION_UNSPECIFIED: Int = 0

const val CREATE_VIRTUAL_DISK_VERSION_1: Int = 1

const val CREATE_VIRTUAL_DISK_VERSION_2: Int = 2

const val CREATE_VIRTUAL_DISK_VERSION_3: Int = 3

const val CREATE_VIRTUAL_DISK_VERSION_4: Int = 4

typealias DELETE_SNAPSHOT_VHDSET_FLAG = Int

const val DELETE_SNAPSHOT_VHDSET_FLAG_NONE: Int = 0

const val DELETE_SNAPSHOT_VHDSET_FLAG_PERSIST_RCT: Int = 1

class DELETE_SNAPSHOT_VHDSET_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        class _Version1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 4)

            val SnapshotId: GUID get() = memberAt(0L)
        }

        val Version1: _Version1_e__Struct get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

typealias DELETE_SNAPSHOT_VHDSET_VERSION = Int

const val DELETE_SNAPSHOT_VHDSET_VERSION_UNSPECIFIED: Int = 0

const val DELETE_SNAPSHOT_VHDSET_VERSION_1: Int = 1

typealias DEPENDENT_DISK_FLAG = Int

const val DEPENDENT_DISK_FLAG_NONE: Int = 0

const val DEPENDENT_DISK_FLAG_MULT_BACKING_FILES: Int = 1

const val DEPENDENT_DISK_FLAG_FULLY_ALLOCATED: Int = 2

const val DEPENDENT_DISK_FLAG_READ_ONLY: Int = 4

const val DEPENDENT_DISK_FLAG_REMOTE: Int = 8

const val DEPENDENT_DISK_FLAG_SYSTEM_VOLUME: Int = 16

const val DEPENDENT_DISK_FLAG_SYSTEM_VOLUME_PARENT: Int = 32

const val DEPENDENT_DISK_FLAG_REMOVABLE: Int = 64

const val DEPENDENT_DISK_FLAG_NO_DRIVE_LETTER: Int = 128

const val DEPENDENT_DISK_FLAG_PARENT: Int = 256

const val DEPENDENT_DISK_FLAG_NO_HOST_DISK: Int = 512

const val DEPENDENT_DISK_FLAG_PERMANENT_LIFETIME: Int = 1024

const val DEPENDENT_DISK_FLAG_SUPPORT_COMPRESSED_VOLUMES: Int = 2048

const val DEPENDENT_DISK_FLAG_ALWAYS_ALLOW_SPARSE: Int = 4096

const val DEPENDENT_DISK_FLAG_SUPPORT_ENCRYPTED_FILES: Int = 8192

typealias DETACH_VIRTUAL_DISK_FLAG = Int

const val DETACH_VIRTUAL_DISK_FLAG_NONE: Int = 0

typealias EXPAND_VIRTUAL_DISK_FLAG = Int

const val EXPAND_VIRTUAL_DISK_FLAG_NONE: Int = 0

const val EXPAND_VIRTUAL_DISK_FLAG_NOTIFY_CHANGE: Int = 1

class EXPAND_VIRTUAL_DISK_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Version1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var NewSize: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
        }

        val Version1: _Version1_e__Struct get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias EXPAND_VIRTUAL_DISK_VERSION = Int

const val EXPAND_VIRTUAL_DISK_VERSION_UNSPECIFIED: Int = 0

const val EXPAND_VIRTUAL_DISK_VERSION_1: Int = 1

typealias FORK_VIRTUAL_DISK_FLAG = Int

const val FORK_VIRTUAL_DISK_FLAG_NONE: Int = 0

const val FORK_VIRTUAL_DISK_FLAG_EXISTING_FILE: Int = 1

class FORK_VIRTUAL_DISK_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Version1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var ForkedVirtualDiskPath: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
        }

        val Version1: _Version1_e__Struct get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias FORK_VIRTUAL_DISK_VERSION = Int

const val FORK_VIRTUAL_DISK_VERSION_UNSPECIFIED: Int = 0

const val FORK_VIRTUAL_DISK_VERSION_1: Int = 1

typealias GET_STORAGE_DEPENDENCY_FLAG = Int

const val GET_STORAGE_DEPENDENCY_FLAG_NONE: Int = 0

const val GET_STORAGE_DEPENDENCY_FLAG_HOST_VOLUMES: Int = 1

const val GET_STORAGE_DEPENDENCY_FLAG_DISK_HANDLE: Int = 2

class GET_VIRTUAL_DISK_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        class _Size_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var VirtualSize: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
            var PhysicalSize: ULong
                get() = memberAt<ULongVar>(8L).value
                set(value) {
                    memberAt<ULongVar>(8L).value = value
                }
            var BlockSize: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var SectorSize: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _ParentLocation_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var ParentResolved: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            val ParentLocationBuffer: CPointer<UShortVar> get() = arrayMemberAt(4L)
        }

        class _PhysicalDisk_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(12, 4)

            var LogicalSectorSize: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var PhysicalSectorSize: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var IsRemote: Int
                get() = memberAt<IntVar>(8L).value
                set(value) {
                    memberAt<IntVar>(8L).value = value
                }
        }

        class _ChangeTrackingState_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(12, 4)

            var Enabled: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var NewerChanges: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
            val MostRecentId: CPointer<UShortVar> get() = arrayMemberAt(8L)
        }

        val Size: _Size_e__Struct get() = memberAt(0L)
        val Identifier: GUID get() = memberAt(0L)
        val ParentLocation: _ParentLocation_e__Struct get() = memberAt(0L)
        val ParentIdentifier: GUID get() = memberAt(0L)
        var ParentTimestamp: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val VirtualStorageType: VIRTUAL_STORAGE_TYPE get() = memberAt(0L)
        var ProviderSubtype: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Is4kAligned: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var IsLoaded: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        val PhysicalDisk: _PhysicalDisk_e__Struct get() = memberAt(0L)
        var VhdPhysicalSectorSize: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var SmallestSafeVirtualSize: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var FragmentationPercentage: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val VirtualDiskId: GUID get() = memberAt(0L)
        val ChangeTrackingState: _ChangeTrackingState_e__Struct get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias GET_VIRTUAL_DISK_INFO_VERSION = Int

const val GET_VIRTUAL_DISK_INFO_UNSPECIFIED: Int = 0

const val GET_VIRTUAL_DISK_INFO_SIZE: Int = 1

const val GET_VIRTUAL_DISK_INFO_IDENTIFIER: Int = 2

const val GET_VIRTUAL_DISK_INFO_PARENT_LOCATION: Int = 3

const val GET_VIRTUAL_DISK_INFO_PARENT_IDENTIFIER: Int = 4

const val GET_VIRTUAL_DISK_INFO_PARENT_TIMESTAMP: Int = 5

const val GET_VIRTUAL_DISK_INFO_VIRTUAL_STORAGE_TYPE: Int = 6

const val GET_VIRTUAL_DISK_INFO_PROVIDER_SUBTYPE: Int = 7

const val GET_VIRTUAL_DISK_INFO_IS_4K_ALIGNED: Int = 8

const val GET_VIRTUAL_DISK_INFO_PHYSICAL_DISK: Int = 9

const val GET_VIRTUAL_DISK_INFO_VHD_PHYSICAL_SECTOR_SIZE: Int = 10

const val GET_VIRTUAL_DISK_INFO_SMALLEST_SAFE_VIRTUAL_SIZE: Int = 11

const val GET_VIRTUAL_DISK_INFO_FRAGMENTATION: Int = 12

const val GET_VIRTUAL_DISK_INFO_IS_LOADED: Int = 13

const val GET_VIRTUAL_DISK_INFO_VIRTUAL_DISK_ID: Int = 14

const val GET_VIRTUAL_DISK_INFO_CHANGE_TRACKING_STATE: Int = 15

typealias MERGE_VIRTUAL_DISK_FLAG = Int

const val MERGE_VIRTUAL_DISK_FLAG_NONE: Int = 0

class MERGE_VIRTUAL_DISK_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        class _Version1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var MergeDepth: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class _Version2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var MergeSourceDepth: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var MergeTargetDepth: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        val Version1: _Version1_e__Struct get() = memberAt(0L)
        val Version2: _Version2_e__Struct get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

typealias MERGE_VIRTUAL_DISK_VERSION = Int

const val MERGE_VIRTUAL_DISK_VERSION_UNSPECIFIED: Int = 0

const val MERGE_VIRTUAL_DISK_VERSION_1: Int = 1

const val MERGE_VIRTUAL_DISK_VERSION_2: Int = 2

typealias MIRROR_VIRTUAL_DISK_FLAG = Int

const val MIRROR_VIRTUAL_DISK_FLAG_NONE: Int = 0

const val MIRROR_VIRTUAL_DISK_FLAG_EXISTING_FILE: Int = 1

const val MIRROR_VIRTUAL_DISK_FLAG_SKIP_MIRROR_ACTIVATION: Int = 2

const val MIRROR_VIRTUAL_DISK_FLAG_ENABLE_SMB_COMPRESSION: Int = 4

const val MIRROR_VIRTUAL_DISK_FLAG_IS_LIVE_MIGRATION: Int = 8

class MIRROR_VIRTUAL_DISK_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Version1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var MirrorVirtualDiskPath: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
        }

        val Version1: _Version1_e__Struct get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias MIRROR_VIRTUAL_DISK_VERSION = Int

const val MIRROR_VIRTUAL_DISK_VERSION_UNSPECIFIED: Int = 0

const val MIRROR_VIRTUAL_DISK_VERSION_1: Int = 1

typealias MODIFY_VHDSET_FLAG = Int

const val MODIFY_VHDSET_FLAG_NONE: Int = 0

const val MODIFY_VHDSET_FLAG_WRITEABLE_SNAPSHOT: Int = 1

class MODIFY_VHDSET_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        class _SnapshotPath_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            val SnapshotId: GUID get() = memberAt(0L)
            var SnapshotFilePath: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
        }

        val SnapshotPath: _SnapshotPath_e__Struct get() = memberAt(0L)
        val SnapshotId: GUID get() = memberAt(0L)
        var DefaultFilePath: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias MODIFY_VHDSET_VERSION = Int

const val MODIFY_VHDSET_UNSPECIFIED: Int = 0

const val MODIFY_VHDSET_SNAPSHOT_PATH: Int = 1

const val MODIFY_VHDSET_REMOVE_SNAPSHOT: Int = 2

const val MODIFY_VHDSET_DEFAULT_SNAPSHOT_PATH: Int = 3

typealias OPEN_VIRTUAL_DISK_FLAG = Int

const val OPEN_VIRTUAL_DISK_FLAG_NONE: Int = 0

const val OPEN_VIRTUAL_DISK_FLAG_NO_PARENTS: Int = 1

const val OPEN_VIRTUAL_DISK_FLAG_BLANK_FILE: Int = 2

const val OPEN_VIRTUAL_DISK_FLAG_BOOT_DRIVE: Int = 4

const val OPEN_VIRTUAL_DISK_FLAG_CACHED_IO: Int = 8

const val OPEN_VIRTUAL_DISK_FLAG_CUSTOM_DIFF_CHAIN: Int = 16

const val OPEN_VIRTUAL_DISK_FLAG_PARENT_CACHED_IO: Int = 32

const val OPEN_VIRTUAL_DISK_FLAG_VHDSET_FILE_ONLY: Int = 64

const val OPEN_VIRTUAL_DISK_FLAG_IGNORE_RELATIVE_PARENT_LOCATOR: Int = 128

const val OPEN_VIRTUAL_DISK_FLAG_NO_WRITE_HARDENING: Int = 256

const val OPEN_VIRTUAL_DISK_FLAG_SUPPORT_COMPRESSED_VOLUMES: Int = 512

const val OPEN_VIRTUAL_DISK_FLAG_SUPPORT_SPARSE_FILES_ANY_FS: Int = 1024

const val OPEN_VIRTUAL_DISK_FLAG_SUPPORT_ENCRYPTED_FILES: Int = 2048

class OPEN_VIRTUAL_DISK_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(40, 4)

        class _Version1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var RWDepth: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class _Version2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            var GetInfoOnly: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var ReadOnly: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
            val ResiliencyGuid: GUID get() = memberAt(8L)
        }

        class _Version3_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(40, 4)

            var GetInfoOnly: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var ReadOnly: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
            val ResiliencyGuid: GUID get() = memberAt(8L)
            val SnapshotId: GUID get() = memberAt(24L)
        }

        val Version1: _Version1_e__Struct get() = memberAt(0L)
        val Version2: _Version2_e__Struct get() = memberAt(0L)
        val Version3: _Version3_e__Struct get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

typealias OPEN_VIRTUAL_DISK_VERSION = Int

const val OPEN_VIRTUAL_DISK_VERSION_UNSPECIFIED: Int = 0

const val OPEN_VIRTUAL_DISK_VERSION_1: Int = 1

const val OPEN_VIRTUAL_DISK_VERSION_2: Int = 2

const val OPEN_VIRTUAL_DISK_VERSION_3: Int = 3

typealias QUERY_CHANGES_VIRTUAL_DISK_FLAG = Int

const val QUERY_CHANGES_VIRTUAL_DISK_FLAG_NONE: Int = 0

class QUERY_CHANGES_VIRTUAL_DISK_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ByteOffset: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ByteLength: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Reserved: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

typealias RAW_SCSI_VIRTUAL_DISK_FLAG = Int

const val RAW_SCSI_VIRTUAL_DISK_FLAG_NONE: Int = 0

class RAW_SCSI_VIRTUAL_DISK_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(40, 8)

        class _Version1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(40, 8)

            var RSVDHandle: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var DataIn: UByte
                get() = memberAt<UByteVar>(4L).value
                set(value) {
                    memberAt<UByteVar>(4L).value = value
                }
            var CdbLength: UByte
                get() = memberAt<UByteVar>(5L).value
                set(value) {
                    memberAt<UByteVar>(5L).value = value
                }
            var SenseInfoLength: UByte
                get() = memberAt<UByteVar>(6L).value
                set(value) {
                    memberAt<UByteVar>(6L).value = value
                }
            var SrbFlags: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var DataTransferLength: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var DataBuffer: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
            var SenseInfo: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(24L).value
                set(value) {
                    memberAt<COpaquePointerVar>(24L).value = value
                }
            var Cdb: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(32L).value
                set(value) {
                    memberAt<COpaquePointerVar>(32L).value = value
                }
        }

        val Version1: _Version1_e__Struct get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class RAW_SCSI_VIRTUAL_DISK_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        class _Version1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var ScsiStatus: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var SenseInfoLength: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
            var DataTransferLength: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        val Version1: _Version1_e__Struct get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

typealias RAW_SCSI_VIRTUAL_DISK_VERSION = Int

const val RAW_SCSI_VIRTUAL_DISK_VERSION_UNSPECIFIED: Int = 0

const val RAW_SCSI_VIRTUAL_DISK_VERSION_1: Int = 1

typealias RESIZE_VIRTUAL_DISK_FLAG = Int

const val RESIZE_VIRTUAL_DISK_FLAG_NONE: Int = 0

const val RESIZE_VIRTUAL_DISK_FLAG_ALLOW_UNSAFE_VIRTUAL_SIZE: Int = 1

const val RESIZE_VIRTUAL_DISK_FLAG_RESIZE_TO_SMALLEST_SAFE_VIRTUAL_SIZE: Int = 2

class RESIZE_VIRTUAL_DISK_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Version1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var NewSize: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
        }

        val Version1: _Version1_e__Struct get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias RESIZE_VIRTUAL_DISK_VERSION = Int

const val RESIZE_VIRTUAL_DISK_VERSION_UNSPECIFIED: Int = 0

const val RESIZE_VIRTUAL_DISK_VERSION_1: Int = 1

class SET_VIRTUAL_DISK_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        class _ParentPathWithDepthInfo_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var ChildDepth: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var ParentFilePath: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        class _ParentLocator_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            val LinkageId: GUID get() = memberAt(0L)
            var ParentFilePath: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
        }

        var ParentFilePath: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val UniqueIdentifier: GUID get() = memberAt(0L)
        val ParentPathWithDepthInfo: _ParentPathWithDepthInfo_e__Struct get() = memberAt(0L)
        var VhdPhysicalSectorSize: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val VirtualDiskId: GUID get() = memberAt(0L)
        var ChangeTrackingEnabled: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        val ParentLocator: _ParentLocator_e__Struct get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias SET_VIRTUAL_DISK_INFO_VERSION = Int

const val SET_VIRTUAL_DISK_INFO_UNSPECIFIED: Int = 0

const val SET_VIRTUAL_DISK_INFO_PARENT_PATH: Int = 1

const val SET_VIRTUAL_DISK_INFO_IDENTIFIER: Int = 2

const val SET_VIRTUAL_DISK_INFO_PARENT_PATH_WITH_DEPTH: Int = 3

const val SET_VIRTUAL_DISK_INFO_PHYSICAL_SECTOR_SIZE: Int = 4

const val SET_VIRTUAL_DISK_INFO_VIRTUAL_DISK_ID: Int = 5

const val SET_VIRTUAL_DISK_INFO_CHANGE_TRACKING_STATE: Int = 6

const val SET_VIRTUAL_DISK_INFO_PARENT_LOCATOR: Int = 7

class STORAGE_DEPENDENCY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(64, 8)

        val Version1Entries: CPointer<STORAGE_DEPENDENCY_INFO_TYPE_1> get() = arrayMemberAt(0L)
        val Version2Entries: CPointer<STORAGE_DEPENDENCY_INFO_TYPE_2> get() = arrayMemberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var NumberEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class STORAGE_DEPENDENCY_INFO_TYPE_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var DependencyTypeFlags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ProviderSpecificFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val VirtualStorageType: VIRTUAL_STORAGE_TYPE get() = memberAt(8L)
}

class STORAGE_DEPENDENCY_INFO_TYPE_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var DependencyTypeFlags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ProviderSpecificFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val VirtualStorageType: VIRTUAL_STORAGE_TYPE get() = memberAt(8L)
    var AncestorLevel: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var DependencyDeviceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var HostVolumeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var DependentVolumeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var DependentVolumeRelativePath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

typealias STORAGE_DEPENDENCY_INFO_VERSION = Int

const val STORAGE_DEPENDENCY_INFO_VERSION_UNSPECIFIED: Int = 0

const val STORAGE_DEPENDENCY_INFO_VERSION_1: Int = 1

const val STORAGE_DEPENDENCY_INFO_VERSION_2: Int = 2

typealias TAKE_SNAPSHOT_VHDSET_FLAG = Int

const val TAKE_SNAPSHOT_VHDSET_FLAG_NONE: Int = 0

const val TAKE_SNAPSHOT_VHDSET_FLAG_WRITEABLE: Int = 1

class TAKE_SNAPSHOT_VHDSET_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        class _Version1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 4)

            val SnapshotId: GUID get() = memberAt(0L)
        }

        val Version1: _Version1_e__Struct get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

typealias TAKE_SNAPSHOT_VHDSET_VERSION = Int

const val TAKE_SNAPSHOT_VHDSET_VERSION_UNSPECIFIED: Int = 0

const val TAKE_SNAPSHOT_VHDSET_VERSION_1: Int = 1

typealias VIRTUAL_DISK_ACCESS_MASK = Int

const val VIRTUAL_DISK_ACCESS_NONE: Int = 0

const val VIRTUAL_DISK_ACCESS_ATTACH_RO: Int = 65536

const val VIRTUAL_DISK_ACCESS_ATTACH_RW: Int = 131072

const val VIRTUAL_DISK_ACCESS_DETACH: Int = 262144

const val VIRTUAL_DISK_ACCESS_GET_INFO: Int = 524288

const val VIRTUAL_DISK_ACCESS_CREATE: Int = 1048576

const val VIRTUAL_DISK_ACCESS_METAOPS: Int = 2097152

const val VIRTUAL_DISK_ACCESS_READ: Int = 851968

const val VIRTUAL_DISK_ACCESS_ALL: Int = 4128768

const val VIRTUAL_DISK_ACCESS_WRITABLE: Int = 3276800

class VIRTUAL_DISK_PROGRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var OperationStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CurrentValue: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var CompletionValue: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class VIRTUAL_STORAGE_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var DeviceId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val VendorId: GUID get() = memberAt(4L)
}

