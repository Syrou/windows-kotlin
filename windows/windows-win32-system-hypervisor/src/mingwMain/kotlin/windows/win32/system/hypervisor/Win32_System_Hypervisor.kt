@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.hypervisor

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(126)

const val HVSOCKET_CONNECT_TIMEOUT: UInt = 0x1u

const val HVSOCKET_CONNECT_TIMEOUT_MAX: UInt = 0x493e0u

const val HVSOCKET_CONNECTED_SUSPEND: UInt = 0x4u

const val HVSOCKET_HIGH_VTL: UInt = 0x8u

const val HV_PROTOCOL_RAW: UInt = 0x1u

const val HVSOCKET_ADDRESS_FLAG_PASSTHRU: UInt = 0x1u

const val WHV_EXTENDED_VM_EXITS_RESERVED_BITFIELD_COUNT: UInt = 0x31u

const val WHV_PROCESSOR_FEATURES_BANKS_COUNT: UInt = 0x2u

const val WHV_SYNTHETIC_PROCESSOR_FEATURES_RESERVED_BITFIELD_COUNT: UInt = 0x11u

const val WHV_SYNTHETIC_PROCESSOR_FEATURES_BANKS_COUNT: UInt = 0x1u

const val WHV_VTL_ALL: UInt = 0xfu

const val WHV_READ_WRITE_GPA_RANGE_MAX_SIZE: UInt = 0x10u

const val WHV_HYPERCALL_CONTEXT_MAX_XMM_REGISTERS: UInt = 0x6u

const val WHV_ARM64_GLOBAL_INTERRUPT_CONTROLLER_STATE_VERSION_CURRENT: UInt = 0x1u

const val WHV_ARM64_INTERRUPT_CONTROLLER_STATE_VERSION_CURRENT: UInt = 0x1u

const val WHV_MAX_DEVICE_ID_SIZE_IN_CHARS: UInt = 0xc8u

const val WHV_VPCI_TYPE0_BAR_COUNT: UInt = 0x6u

const val WHV_ANY_VP: UInt = 0xffffffffu

const val WHV_SYNIC_MESSAGE_SIZE: UInt = 0x100u

const val VM_GENCOUNTER_SYMBOLIC_LINK_NAME: String = "\\VmGenerationCounter"

const val IOCTL_VMGENCOUNTER_READ: UInt = 0x32c004u

const val HDV_PCI_BAR_COUNT: UInt = 0x6u

val HV_GUID_ZERO: CValue<GUID> get() = guidOf(0x0u, 0x0u, 0x0u, 0x0uL)

val HV_GUID_BROADCAST: CValue<GUID> get() = guidOf(0xffffffffu, 0xffffu, 0xffffu, 0xffffffffffffffffuL)

val HV_GUID_CHILDREN: CValue<GUID> get() = guidOf(0x90db8b89u, 0xd35u, 0x4f79u, 0x8ce949ea0ac8b7cduL)

val HV_GUID_LOOPBACK: CValue<GUID> get() = guidOf(0xe0e16197u, 0xdd56u, 0x4a10u, 0x91955ee7a155a838uL)

val HV_GUID_PARENT: CValue<GUID> get() = guidOf(0xa42e7cdau, 0xd03fu, 0x480cu, 0x9cc2a4de20abb878uL)

val HV_GUID_SILOHOST: CValue<GUID> get() = guidOf(0x36bd0c5cu, 0x7276u, 0x4223u, 0x88ba7d03b654c568uL)

val HV_GUID_VSOCK_TEMPLATE: CValue<GUID> get() = guidOf(0x0u, 0xfacbu, 0x11e6u, 0xbd5864006a7986d3uL)

val GUID_DEVINTERFACE_VM_GENCOUNTER: CValue<GUID> get() = guidOf(0x3ff2c92bu, 0x6598u, 0x4e60u, 0x8e1c0ccf4927e319uL)

fun WHvGetCapability(CapabilityCode: Int, CapabilityBuffer: CPointer<*>?, CapabilityBufferSizeInBytes: UInt, WrittenSizeInBytes: CPointer<*>?): Int = proc(procs, 0, "WinHvPlatform.dll", "WHvGetCapability").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(CapabilityCode, address(CapabilityBuffer), CapabilityBufferSizeInBytes.toInt(), address(WrittenSizeInBytes))

fun WHvGetCapability(CapabilityCode: Int, CapabilityBuffer: CValuesRef<*>?, CapabilityBufferSizeInBytes: UInt, WrittenSizeInBytes: CValuesRef<*>?): Int = memScoped { WHvGetCapability(CapabilityCode, CapabilityBuffer?.getPointer(this), CapabilityBufferSizeInBytes, WrittenSizeInBytes?.getPointer(this)) }

fun WHvCreatePartition(Partition: CPointer<*>?): Int = proc(procs, 1, "WinHvPlatform.dll", "WHvCreatePartition").toCPointer<CFunction<(Long) -> Int>>()!!(address(Partition))

fun WHvCreatePartition(Partition: CValuesRef<*>?): Int = memScoped { WHvCreatePartition(Partition?.getPointer(this)) }

fun WHvSetupPartition(Partition: Long): Int = proc(procs, 2, "WinHvPlatform.dll", "WHvSetupPartition").toCPointer<CFunction<(Long) -> Int>>()!!(Partition)

fun WHvResetPartition(Partition: Long): Int = proc(procs, 3, "WinHvPlatform.dll", "WHvResetPartition").toCPointer<CFunction<(Long) -> Int>>()!!(Partition)

fun WHvDeletePartition(Partition: Long): Int = proc(procs, 4, "WinHvPlatform.dll", "WHvDeletePartition").toCPointer<CFunction<(Long) -> Int>>()!!(Partition)

fun WHvGetPartitionProperty(Partition: Long, PropertyCode: Int, PropertyBuffer: CPointer<*>?, PropertyBufferSizeInBytes: UInt, WrittenSizeInBytes: CPointer<*>?): Int = proc(procs, 5, "WinHvPlatform.dll", "WHvGetPartitionProperty").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(Partition, PropertyCode, address(PropertyBuffer), PropertyBufferSizeInBytes.toInt(), address(WrittenSizeInBytes))

fun WHvGetPartitionProperty(Partition: Long, PropertyCode: Int, PropertyBuffer: CValuesRef<*>?, PropertyBufferSizeInBytes: UInt, WrittenSizeInBytes: CValuesRef<*>?): Int = memScoped { WHvGetPartitionProperty(Partition, PropertyCode, PropertyBuffer?.getPointer(this), PropertyBufferSizeInBytes, WrittenSizeInBytes?.getPointer(this)) }

fun WHvSetPartitionProperty(Partition: Long, PropertyCode: Int, PropertyBuffer: CPointer<*>?, PropertyBufferSizeInBytes: UInt): Int = proc(procs, 6, "WinHvPlatform.dll", "WHvSetPartitionProperty").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(Partition, PropertyCode, address(PropertyBuffer), PropertyBufferSizeInBytes.toInt())

fun WHvSetPartitionProperty(Partition: Long, PropertyCode: Int, PropertyBuffer: CValuesRef<*>?, PropertyBufferSizeInBytes: UInt): Int = memScoped { WHvSetPartitionProperty(Partition, PropertyCode, PropertyBuffer?.getPointer(this), PropertyBufferSizeInBytes) }

fun WHvSuspendPartitionTime(Partition: Long): Int = proc(procs, 7, "WinHvPlatform.dll", "WHvSuspendPartitionTime").toCPointer<CFunction<(Long) -> Int>>()!!(Partition)

fun WHvResumePartitionTime(Partition: Long): Int = proc(procs, 8, "WinHvPlatform.dll", "WHvResumePartitionTime").toCPointer<CFunction<(Long) -> Int>>()!!(Partition)

fun WHvMapGpaRange(Partition: Long, SourceAddress: CPointer<*>?, GuestAddress: ULong, SizeInBytes: ULong, Flags: Int): Int = proc(procs, 9, "WinHvPlatform.dll", "WHvMapGpaRange").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(Partition, address(SourceAddress), GuestAddress.toLong(), SizeInBytes.toLong(), Flags)

fun WHvMapGpaRange(Partition: Long, SourceAddress: CValuesRef<*>?, GuestAddress: ULong, SizeInBytes: ULong, Flags: Int): Int = memScoped { WHvMapGpaRange(Partition, SourceAddress?.getPointer(this), GuestAddress, SizeInBytes, Flags) }

fun WHvMapGpaRange2(Partition: Long, Process: CPointer<*>?, SourceAddress: CPointer<*>?, GuestAddress: ULong, SizeInBytes: ULong, Flags: Int): Int = proc(procs, 10, "WinHvPlatform.dll", "WHvMapGpaRange2").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(Partition, address(Process), address(SourceAddress), GuestAddress.toLong(), SizeInBytes.toLong(), Flags)

fun WHvMapGpaRange2(Partition: Long, Process: CValuesRef<*>?, SourceAddress: CValuesRef<*>?, GuestAddress: ULong, SizeInBytes: ULong, Flags: Int): Int = memScoped { WHvMapGpaRange2(Partition, Process?.getPointer(this), SourceAddress?.getPointer(this), GuestAddress, SizeInBytes, Flags) }

fun WHvUnmapGpaRange(Partition: Long, GuestAddress: ULong, SizeInBytes: ULong): Int = proc(procs, 11, "WinHvPlatform.dll", "WHvUnmapGpaRange").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(Partition, GuestAddress.toLong(), SizeInBytes.toLong())

fun WHvTranslateGva(Partition: Long, VpIndex: UInt, Gva: ULong, TranslateFlags: Int, TranslationResult: CPointer<*>?, Gpa: CPointer<*>?): Int = proc(procs, 12, "WinHvPlatform.dll", "WHvTranslateGva").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(Partition, VpIndex.toInt(), Gva.toLong(), TranslateFlags, address(TranslationResult), address(Gpa))

fun WHvTranslateGva(Partition: Long, VpIndex: UInt, Gva: ULong, TranslateFlags: Int, TranslationResult: CValuesRef<*>?, Gpa: CValuesRef<*>?): Int = memScoped { WHvTranslateGva(Partition, VpIndex, Gva, TranslateFlags, TranslationResult?.getPointer(this), Gpa?.getPointer(this)) }

fun WHvCreateVirtualProcessor(Partition: Long, VpIndex: UInt, Flags: UInt): Int = proc(procs, 13, "WinHvPlatform.dll", "WHvCreateVirtualProcessor").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(Partition, VpIndex.toInt(), Flags.toInt())

fun WHvCreateVirtualProcessor2(Partition: Long, VpIndex: UInt, Properties: CPointer<*>?, PropertyCount: UInt): Int = proc(procs, 14, "WinHvPlatform.dll", "WHvCreateVirtualProcessor2").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(Partition, VpIndex.toInt(), address(Properties), PropertyCount.toInt())

fun WHvCreateVirtualProcessor2(Partition: Long, VpIndex: UInt, Properties: CValuesRef<*>?, PropertyCount: UInt): Int = memScoped { WHvCreateVirtualProcessor2(Partition, VpIndex, Properties?.getPointer(this), PropertyCount) }

fun WHvDeleteVirtualProcessor(Partition: Long, VpIndex: UInt): Int = proc(procs, 15, "WinHvPlatform.dll", "WHvDeleteVirtualProcessor").toCPointer<CFunction<(Long, Int) -> Int>>()!!(Partition, VpIndex.toInt())

fun WHvRunVirtualProcessor(Partition: Long, VpIndex: UInt, ExitContext: CPointer<*>?, ExitContextSizeInBytes: UInt): Int = proc(procs, 16, "WinHvPlatform.dll", "WHvRunVirtualProcessor").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(Partition, VpIndex.toInt(), address(ExitContext), ExitContextSizeInBytes.toInt())

fun WHvRunVirtualProcessor(Partition: Long, VpIndex: UInt, ExitContext: CValuesRef<*>?, ExitContextSizeInBytes: UInt): Int = memScoped { WHvRunVirtualProcessor(Partition, VpIndex, ExitContext?.getPointer(this), ExitContextSizeInBytes) }

fun WHvCancelRunVirtualProcessor(Partition: Long, VpIndex: UInt, Flags: UInt): Int = proc(procs, 17, "WinHvPlatform.dll", "WHvCancelRunVirtualProcessor").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(Partition, VpIndex.toInt(), Flags.toInt())

fun WHvGetVirtualProcessorRegisters(Partition: Long, VpIndex: UInt, RegisterNames: CPointer<*>?, RegisterCount: UInt, RegisterValues: CPointer<*>?): Int = proc(procs, 18, "WinHvPlatform.dll", "WHvGetVirtualProcessorRegisters").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(Partition, VpIndex.toInt(), address(RegisterNames), RegisterCount.toInt(), address(RegisterValues))

fun WHvGetVirtualProcessorRegisters(Partition: Long, VpIndex: UInt, RegisterNames: CValuesRef<*>?, RegisterCount: UInt, RegisterValues: CValuesRef<*>?): Int = memScoped { WHvGetVirtualProcessorRegisters(Partition, VpIndex, RegisterNames?.getPointer(this), RegisterCount, RegisterValues?.getPointer(this)) }

fun WHvSetVirtualProcessorRegisters(Partition: Long, VpIndex: UInt, RegisterNames: CPointer<*>?, RegisterCount: UInt, RegisterValues: CPointer<*>?): Int = proc(procs, 19, "WinHvPlatform.dll", "WHvSetVirtualProcessorRegisters").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(Partition, VpIndex.toInt(), address(RegisterNames), RegisterCount.toInt(), address(RegisterValues))

fun WHvSetVirtualProcessorRegisters(Partition: Long, VpIndex: UInt, RegisterNames: CValuesRef<*>?, RegisterCount: UInt, RegisterValues: CValuesRef<*>?): Int = memScoped { WHvSetVirtualProcessorRegisters(Partition, VpIndex, RegisterNames?.getPointer(this), RegisterCount, RegisterValues?.getPointer(this)) }

fun WHvGetVirtualProcessorInterruptControllerState(Partition: Long, VpIndex: UInt, State: CPointer<*>?, StateSize: UInt, WrittenSize: CPointer<*>?): Int = proc(procs, 20, "WinHvPlatform.dll", "WHvGetVirtualProcessorInterruptControllerState").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(Partition, VpIndex.toInt(), address(State), StateSize.toInt(), address(WrittenSize))

fun WHvGetVirtualProcessorInterruptControllerState(Partition: Long, VpIndex: UInt, State: CValuesRef<*>?, StateSize: UInt, WrittenSize: CValuesRef<*>?): Int = memScoped { WHvGetVirtualProcessorInterruptControllerState(Partition, VpIndex, State?.getPointer(this), StateSize, WrittenSize?.getPointer(this)) }

fun WHvSetVirtualProcessorInterruptControllerState(Partition: Long, VpIndex: UInt, State: CPointer<*>?, StateSize: UInt): Int = proc(procs, 21, "WinHvPlatform.dll", "WHvSetVirtualProcessorInterruptControllerState").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(Partition, VpIndex.toInt(), address(State), StateSize.toInt())

fun WHvSetVirtualProcessorInterruptControllerState(Partition: Long, VpIndex: UInt, State: CValuesRef<*>?, StateSize: UInt): Int = memScoped { WHvSetVirtualProcessorInterruptControllerState(Partition, VpIndex, State?.getPointer(this), StateSize) }

fun WHvRequestInterrupt(Partition: Long, Interrupt: CPointer<*>?, InterruptControlSize: UInt): Int = proc(procs, 22, "WinHvPlatform.dll", "WHvRequestInterrupt").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(Partition, address(Interrupt), InterruptControlSize.toInt())

fun WHvRequestInterrupt(Partition: Long, Interrupt: CValuesRef<*>?, InterruptControlSize: UInt): Int = memScoped { WHvRequestInterrupt(Partition, Interrupt?.getPointer(this), InterruptControlSize) }

fun WHvGetVirtualProcessorXsaveState(Partition: Long, VpIndex: UInt, Buffer: CPointer<*>?, BufferSizeInBytes: UInt, BytesWritten: CPointer<*>?): Int = proc(procs, 23, "WinHvPlatform.dll", "WHvGetVirtualProcessorXsaveState").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(Partition, VpIndex.toInt(), address(Buffer), BufferSizeInBytes.toInt(), address(BytesWritten))

fun WHvGetVirtualProcessorXsaveState(Partition: Long, VpIndex: UInt, Buffer: CValuesRef<*>?, BufferSizeInBytes: UInt, BytesWritten: CValuesRef<*>?): Int = memScoped { WHvGetVirtualProcessorXsaveState(Partition, VpIndex, Buffer?.getPointer(this), BufferSizeInBytes, BytesWritten?.getPointer(this)) }

fun WHvSetVirtualProcessorXsaveState(Partition: Long, VpIndex: UInt, Buffer: CPointer<*>?, BufferSizeInBytes: UInt): Int = proc(procs, 24, "WinHvPlatform.dll", "WHvSetVirtualProcessorXsaveState").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(Partition, VpIndex.toInt(), address(Buffer), BufferSizeInBytes.toInt())

fun WHvSetVirtualProcessorXsaveState(Partition: Long, VpIndex: UInt, Buffer: CValuesRef<*>?, BufferSizeInBytes: UInt): Int = memScoped { WHvSetVirtualProcessorXsaveState(Partition, VpIndex, Buffer?.getPointer(this), BufferSizeInBytes) }

fun WHvQueryGpaRangeDirtyBitmap(Partition: Long, GuestAddress: ULong, RangeSizeInBytes: ULong, Bitmap: CPointer<*>?, BitmapSizeInBytes: UInt): Int = proc(procs, 25, "WinHvPlatform.dll", "WHvQueryGpaRangeDirtyBitmap").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(Partition, GuestAddress.toLong(), RangeSizeInBytes.toLong(), address(Bitmap), BitmapSizeInBytes.toInt())

fun WHvQueryGpaRangeDirtyBitmap(Partition: Long, GuestAddress: ULong, RangeSizeInBytes: ULong, Bitmap: CValuesRef<*>?, BitmapSizeInBytes: UInt): Int = memScoped { WHvQueryGpaRangeDirtyBitmap(Partition, GuestAddress, RangeSizeInBytes, Bitmap?.getPointer(this), BitmapSizeInBytes) }

fun WHvGetPartitionCounters(Partition: Long, CounterSet: Int, Buffer: CPointer<*>?, BufferSizeInBytes: UInt, BytesWritten: CPointer<*>?): Int = proc(procs, 26, "WinHvPlatform.dll", "WHvGetPartitionCounters").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(Partition, CounterSet, address(Buffer), BufferSizeInBytes.toInt(), address(BytesWritten))

fun WHvGetPartitionCounters(Partition: Long, CounterSet: Int, Buffer: CValuesRef<*>?, BufferSizeInBytes: UInt, BytesWritten: CValuesRef<*>?): Int = memScoped { WHvGetPartitionCounters(Partition, CounterSet, Buffer?.getPointer(this), BufferSizeInBytes, BytesWritten?.getPointer(this)) }

fun WHvGetVirtualProcessorCounters(Partition: Long, VpIndex: UInt, CounterSet: Int, Buffer: CPointer<*>?, BufferSizeInBytes: UInt, BytesWritten: CPointer<*>?): Int = proc(procs, 27, "WinHvPlatform.dll", "WHvGetVirtualProcessorCounters").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(Partition, VpIndex.toInt(), CounterSet, address(Buffer), BufferSizeInBytes.toInt(), address(BytesWritten))

fun WHvGetVirtualProcessorCounters(Partition: Long, VpIndex: UInt, CounterSet: Int, Buffer: CValuesRef<*>?, BufferSizeInBytes: UInt, BytesWritten: CValuesRef<*>?): Int = memScoped { WHvGetVirtualProcessorCounters(Partition, VpIndex, CounterSet, Buffer?.getPointer(this), BufferSizeInBytes, BytesWritten?.getPointer(this)) }

fun WHvGetVirtualProcessorInterruptControllerState2(Partition: Long, VpIndex: UInt, State: CPointer<*>?, StateSize: UInt, WrittenSize: CPointer<*>?): Int = proc(procs, 28, "WinHvPlatform.dll", "WHvGetVirtualProcessorInterruptControllerState2").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(Partition, VpIndex.toInt(), address(State), StateSize.toInt(), address(WrittenSize))

fun WHvGetVirtualProcessorInterruptControllerState2(Partition: Long, VpIndex: UInt, State: CValuesRef<*>?, StateSize: UInt, WrittenSize: CValuesRef<*>?): Int = memScoped { WHvGetVirtualProcessorInterruptControllerState2(Partition, VpIndex, State?.getPointer(this), StateSize, WrittenSize?.getPointer(this)) }

fun WHvSetVirtualProcessorInterruptControllerState2(Partition: Long, VpIndex: UInt, State: CPointer<*>?, StateSize: UInt): Int = proc(procs, 29, "WinHvPlatform.dll", "WHvSetVirtualProcessorInterruptControllerState2").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(Partition, VpIndex.toInt(), address(State), StateSize.toInt())

fun WHvSetVirtualProcessorInterruptControllerState2(Partition: Long, VpIndex: UInt, State: CValuesRef<*>?, StateSize: UInt): Int = memScoped { WHvSetVirtualProcessorInterruptControllerState2(Partition, VpIndex, State?.getPointer(this), StateSize) }

fun WHvRegisterPartitionDoorbellEvent(Partition: Long, MatchData: CPointer<*>?, EventHandle: CPointer<*>?): Int = proc(procs, 30, "WinHvPlatform.dll", "WHvRegisterPartitionDoorbellEvent").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(Partition, address(MatchData), address(EventHandle))

fun WHvRegisterPartitionDoorbellEvent(Partition: Long, MatchData: CValuesRef<*>?, EventHandle: CValuesRef<*>?): Int = memScoped { WHvRegisterPartitionDoorbellEvent(Partition, MatchData?.getPointer(this), EventHandle?.getPointer(this)) }

fun WHvUnregisterPartitionDoorbellEvent(Partition: Long, MatchData: CPointer<*>?): Int = proc(procs, 31, "WinHvPlatform.dll", "WHvUnregisterPartitionDoorbellEvent").toCPointer<CFunction<(Long, Long) -> Int>>()!!(Partition, address(MatchData))

fun WHvUnregisterPartitionDoorbellEvent(Partition: Long, MatchData: CValuesRef<*>?): Int = memScoped { WHvUnregisterPartitionDoorbellEvent(Partition, MatchData?.getPointer(this)) }

fun WHvAdviseGpaRange(Partition: Long, GpaRanges: CPointer<*>?, GpaRangesCount: UInt, Advice: Int, AdviceBuffer: CPointer<*>?, AdviceBufferSizeInBytes: UInt): Int = proc(procs, 32, "WinHvPlatform.dll", "WHvAdviseGpaRange").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(Partition, address(GpaRanges), GpaRangesCount.toInt(), Advice, address(AdviceBuffer), AdviceBufferSizeInBytes.toInt())

fun WHvAdviseGpaRange(Partition: Long, GpaRanges: CValuesRef<*>?, GpaRangesCount: UInt, Advice: Int, AdviceBuffer: CValuesRef<*>?, AdviceBufferSizeInBytes: UInt): Int = memScoped { WHvAdviseGpaRange(Partition, GpaRanges?.getPointer(this), GpaRangesCount, Advice, AdviceBuffer?.getPointer(this), AdviceBufferSizeInBytes) }

fun WHvReadGpaRange(Partition: Long, VpIndex: UInt, GuestAddress: ULong, Controls: CValue<WHV_ACCESS_GPA_CONTROLS>, Data: CPointer<*>?, DataSizeInBytes: UInt): Int = memScoped { proc(procs, 33, "WinHvPlatform.dll", "WHvReadGpaRange").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(Partition, VpIndex.toInt(), GuestAddress.toLong(), byValue(Controls.getPointer(this), sizeOf<WHV_ACCESS_GPA_CONTROLS>()), address(Data), DataSizeInBytes.toInt()) }

fun WHvReadGpaRange(Partition: Long, VpIndex: UInt, GuestAddress: ULong, Controls: CValue<WHV_ACCESS_GPA_CONTROLS>, Data: CValuesRef<*>?, DataSizeInBytes: UInt): Int = memScoped { WHvReadGpaRange(Partition, VpIndex, GuestAddress, Controls, Data?.getPointer(this), DataSizeInBytes) }

fun WHvWriteGpaRange(Partition: Long, VpIndex: UInt, GuestAddress: ULong, Controls: CValue<WHV_ACCESS_GPA_CONTROLS>, Data: CPointer<*>?, DataSizeInBytes: UInt): Int = memScoped { proc(procs, 34, "WinHvPlatform.dll", "WHvWriteGpaRange").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(Partition, VpIndex.toInt(), GuestAddress.toLong(), byValue(Controls.getPointer(this), sizeOf<WHV_ACCESS_GPA_CONTROLS>()), address(Data), DataSizeInBytes.toInt()) }

fun WHvWriteGpaRange(Partition: Long, VpIndex: UInt, GuestAddress: ULong, Controls: CValue<WHV_ACCESS_GPA_CONTROLS>, Data: CValuesRef<*>?, DataSizeInBytes: UInt): Int = memScoped { WHvWriteGpaRange(Partition, VpIndex, GuestAddress, Controls, Data?.getPointer(this), DataSizeInBytes) }

fun WHvSignalVirtualProcessorSynicEvent(Partition: Long, SynicEvent: CValue<WHV_SYNIC_EVENT_PARAMETERS>, NewlySignaled: CPointer<*>?): Int = memScoped { proc(procs, 35, "WinHvPlatform.dll", "WHvSignalVirtualProcessorSynicEvent").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(Partition, byValue(SynicEvent.getPointer(this), sizeOf<WHV_SYNIC_EVENT_PARAMETERS>()), address(NewlySignaled)) }

fun WHvSignalVirtualProcessorSynicEvent(Partition: Long, SynicEvent: CValue<WHV_SYNIC_EVENT_PARAMETERS>, NewlySignaled: CValuesRef<*>?): Int = memScoped { WHvSignalVirtualProcessorSynicEvent(Partition, SynicEvent, NewlySignaled?.getPointer(this)) }

fun WHvGetVirtualProcessorState(Partition: Long, VpIndex: UInt, StateType: Int, Buffer: CPointer<*>?, BufferSizeInBytes: UInt, BytesWritten: CPointer<*>?): Int = proc(procs, 36, "WinHvPlatform.dll", "WHvGetVirtualProcessorState").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(Partition, VpIndex.toInt(), StateType, address(Buffer), BufferSizeInBytes.toInt(), address(BytesWritten))

fun WHvGetVirtualProcessorState(Partition: Long, VpIndex: UInt, StateType: Int, Buffer: CValuesRef<*>?, BufferSizeInBytes: UInt, BytesWritten: CValuesRef<*>?): Int = memScoped { WHvGetVirtualProcessorState(Partition, VpIndex, StateType, Buffer?.getPointer(this), BufferSizeInBytes, BytesWritten?.getPointer(this)) }

fun WHvSetVirtualProcessorState(Partition: Long, VpIndex: UInt, StateType: Int, Buffer: CPointer<*>?, BufferSizeInBytes: UInt): Int = proc(procs, 37, "WinHvPlatform.dll", "WHvSetVirtualProcessorState").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(Partition, VpIndex.toInt(), StateType, address(Buffer), BufferSizeInBytes.toInt())

fun WHvSetVirtualProcessorState(Partition: Long, VpIndex: UInt, StateType: Int, Buffer: CValuesRef<*>?, BufferSizeInBytes: UInt): Int = memScoped { WHvSetVirtualProcessorState(Partition, VpIndex, StateType, Buffer?.getPointer(this), BufferSizeInBytes) }

fun WHvAllocateVpciResource(ProviderId: CPointer<*>?, Flags: Int, ResourceDescriptor: CPointer<*>?, ResourceDescriptorSizeInBytes: UInt, VpciResource: CPointer<*>?): Int = proc(procs, 38, "WinHvPlatform.dll", "WHvAllocateVpciResource").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(ProviderId), Flags, address(ResourceDescriptor), ResourceDescriptorSizeInBytes.toInt(), address(VpciResource))

fun WHvAllocateVpciResource(ProviderId: CValuesRef<*>?, Flags: Int, ResourceDescriptor: CValuesRef<*>?, ResourceDescriptorSizeInBytes: UInt, VpciResource: CValuesRef<*>?): Int = memScoped { WHvAllocateVpciResource(ProviderId?.getPointer(this), Flags, ResourceDescriptor?.getPointer(this), ResourceDescriptorSizeInBytes, VpciResource?.getPointer(this)) }

fun WHvCreateVpciDevice(Partition: Long, LogicalDeviceId: ULong, VpciResource: CPointer<*>?, Flags: Int, NotificationEventHandle: CPointer<*>?): Int = proc(procs, 39, "WinHvPlatform.dll", "WHvCreateVpciDevice").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(Partition, LogicalDeviceId.toLong(), address(VpciResource), Flags, address(NotificationEventHandle))

fun WHvCreateVpciDevice(Partition: Long, LogicalDeviceId: ULong, VpciResource: CValuesRef<*>?, Flags: Int, NotificationEventHandle: CValuesRef<*>?): Int = memScoped { WHvCreateVpciDevice(Partition, LogicalDeviceId, VpciResource?.getPointer(this), Flags, NotificationEventHandle?.getPointer(this)) }

fun WHvDeleteVpciDevice(Partition: Long, LogicalDeviceId: ULong): Int = proc(procs, 40, "WinHvPlatform.dll", "WHvDeleteVpciDevice").toCPointer<CFunction<(Long, Long) -> Int>>()!!(Partition, LogicalDeviceId.toLong())

fun WHvGetVpciDeviceProperty(Partition: Long, LogicalDeviceId: ULong, PropertyCode: Int, PropertyBuffer: CPointer<*>?, PropertyBufferSizeInBytes: UInt, WrittenSizeInBytes: CPointer<*>?): Int = proc(procs, 41, "WinHvPlatform.dll", "WHvGetVpciDeviceProperty").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(Partition, LogicalDeviceId.toLong(), PropertyCode, address(PropertyBuffer), PropertyBufferSizeInBytes.toInt(), address(WrittenSizeInBytes))

fun WHvGetVpciDeviceProperty(Partition: Long, LogicalDeviceId: ULong, PropertyCode: Int, PropertyBuffer: CValuesRef<*>?, PropertyBufferSizeInBytes: UInt, WrittenSizeInBytes: CValuesRef<*>?): Int = memScoped { WHvGetVpciDeviceProperty(Partition, LogicalDeviceId, PropertyCode, PropertyBuffer?.getPointer(this), PropertyBufferSizeInBytes, WrittenSizeInBytes?.getPointer(this)) }

fun WHvGetVpciDeviceNotification(Partition: Long, LogicalDeviceId: ULong, Notification: CPointer<*>?, NotificationSizeInBytes: UInt): Int = proc(procs, 42, "WinHvPlatform.dll", "WHvGetVpciDeviceNotification").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(Partition, LogicalDeviceId.toLong(), address(Notification), NotificationSizeInBytes.toInt())

fun WHvGetVpciDeviceNotification(Partition: Long, LogicalDeviceId: ULong, Notification: CValuesRef<*>?, NotificationSizeInBytes: UInt): Int = memScoped { WHvGetVpciDeviceNotification(Partition, LogicalDeviceId, Notification?.getPointer(this), NotificationSizeInBytes) }

fun WHvMapVpciDeviceMmioRanges(Partition: Long, LogicalDeviceId: ULong, MappingCount: CPointer<*>?, Mappings: CPointer<*>?): Int = proc(procs, 43, "WinHvPlatform.dll", "WHvMapVpciDeviceMmioRanges").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(Partition, LogicalDeviceId.toLong(), address(MappingCount), address(Mappings))

fun WHvMapVpciDeviceMmioRanges(Partition: Long, LogicalDeviceId: ULong, MappingCount: CValuesRef<*>?, Mappings: CValuesRef<*>?): Int = memScoped { WHvMapVpciDeviceMmioRanges(Partition, LogicalDeviceId, MappingCount?.getPointer(this), Mappings?.getPointer(this)) }

fun WHvUnmapVpciDeviceMmioRanges(Partition: Long, LogicalDeviceId: ULong): Int = proc(procs, 44, "WinHvPlatform.dll", "WHvUnmapVpciDeviceMmioRanges").toCPointer<CFunction<(Long, Long) -> Int>>()!!(Partition, LogicalDeviceId.toLong())

fun WHvSetVpciDevicePowerState(Partition: Long, LogicalDeviceId: ULong, PowerState: Int): Int = proc(procs, 45, "WinHvPlatform.dll", "WHvSetVpciDevicePowerState").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(Partition, LogicalDeviceId.toLong(), PowerState)

fun WHvReadVpciDeviceRegister(Partition: Long, LogicalDeviceId: ULong, Register: CPointer<*>?, Data: CPointer<*>?): Int = proc(procs, 46, "WinHvPlatform.dll", "WHvReadVpciDeviceRegister").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(Partition, LogicalDeviceId.toLong(), address(Register), address(Data))

fun WHvReadVpciDeviceRegister(Partition: Long, LogicalDeviceId: ULong, Register: CValuesRef<*>?, Data: CValuesRef<*>?): Int = memScoped { WHvReadVpciDeviceRegister(Partition, LogicalDeviceId, Register?.getPointer(this), Data?.getPointer(this)) }

fun WHvWriteVpciDeviceRegister(Partition: Long, LogicalDeviceId: ULong, Register: CPointer<*>?, Data: CPointer<*>?): Int = proc(procs, 47, "WinHvPlatform.dll", "WHvWriteVpciDeviceRegister").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(Partition, LogicalDeviceId.toLong(), address(Register), address(Data))

fun WHvWriteVpciDeviceRegister(Partition: Long, LogicalDeviceId: ULong, Register: CValuesRef<*>?, Data: CValuesRef<*>?): Int = memScoped { WHvWriteVpciDeviceRegister(Partition, LogicalDeviceId, Register?.getPointer(this), Data?.getPointer(this)) }

fun WHvMapVpciDeviceInterrupt(Partition: Long, LogicalDeviceId: ULong, Index: UInt, MessageCount: UInt, Target: CPointer<*>?, MsiAddress: CPointer<*>?, MsiData: CPointer<*>?): Int = proc(procs, 48, "WinHvPlatform.dll", "WHvMapVpciDeviceInterrupt").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(Partition, LogicalDeviceId.toLong(), Index.toInt(), MessageCount.toInt(), address(Target), address(MsiAddress), address(MsiData))

fun WHvMapVpciDeviceInterrupt(Partition: Long, LogicalDeviceId: ULong, Index: UInt, MessageCount: UInt, Target: CValuesRef<*>?, MsiAddress: CValuesRef<*>?, MsiData: CValuesRef<*>?): Int = memScoped { WHvMapVpciDeviceInterrupt(Partition, LogicalDeviceId, Index, MessageCount, Target?.getPointer(this), MsiAddress?.getPointer(this), MsiData?.getPointer(this)) }

fun WHvUnmapVpciDeviceInterrupt(Partition: Long, LogicalDeviceId: ULong, Index: UInt): Int = proc(procs, 49, "WinHvPlatform.dll", "WHvUnmapVpciDeviceInterrupt").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(Partition, LogicalDeviceId.toLong(), Index.toInt())

fun WHvRetargetVpciDeviceInterrupt(Partition: Long, LogicalDeviceId: ULong, MsiAddress: ULong, MsiData: UInt, Target: CPointer<*>?): Int = proc(procs, 50, "WinHvPlatform.dll", "WHvRetargetVpciDeviceInterrupt").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(Partition, LogicalDeviceId.toLong(), MsiAddress.toLong(), MsiData.toInt(), address(Target))

fun WHvRetargetVpciDeviceInterrupt(Partition: Long, LogicalDeviceId: ULong, MsiAddress: ULong, MsiData: UInt, Target: CValuesRef<*>?): Int = memScoped { WHvRetargetVpciDeviceInterrupt(Partition, LogicalDeviceId, MsiAddress, MsiData, Target?.getPointer(this)) }

fun WHvRequestVpciDeviceInterrupt(Partition: Long, LogicalDeviceId: ULong, MsiAddress: ULong, MsiData: UInt): Int = proc(procs, 51, "WinHvPlatform.dll", "WHvRequestVpciDeviceInterrupt").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(Partition, LogicalDeviceId.toLong(), MsiAddress.toLong(), MsiData.toInt())

fun WHvGetVpciDeviceInterruptTarget(Partition: Long, LogicalDeviceId: ULong, Index: UInt, MultiMessageNumber: UInt, Target: CPointer<*>?, TargetSizeInBytes: UInt, BytesWritten: CPointer<*>?): Int = proc(procs, 52, "WinHvPlatform.dll", "WHvGetVpciDeviceInterruptTarget").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(Partition, LogicalDeviceId.toLong(), Index.toInt(), MultiMessageNumber.toInt(), address(Target), TargetSizeInBytes.toInt(), address(BytesWritten))

fun WHvGetVpciDeviceInterruptTarget(Partition: Long, LogicalDeviceId: ULong, Index: UInt, MultiMessageNumber: UInt, Target: CValuesRef<*>?, TargetSizeInBytes: UInt, BytesWritten: CValuesRef<*>?): Int = memScoped { WHvGetVpciDeviceInterruptTarget(Partition, LogicalDeviceId, Index, MultiMessageNumber, Target?.getPointer(this), TargetSizeInBytes, BytesWritten?.getPointer(this)) }

fun WHvCreateTrigger(Partition: Long, Parameters: CPointer<*>?, TriggerHandle: CPointer<*>?, EventHandle: CPointer<*>?): Int = proc(procs, 53, "WinHvPlatform.dll", "WHvCreateTrigger").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(Partition, address(Parameters), address(TriggerHandle), address(EventHandle))

fun WHvCreateTrigger(Partition: Long, Parameters: CValuesRef<*>?, TriggerHandle: CValuesRef<*>?, EventHandle: CValuesRef<*>?): Int = memScoped { WHvCreateTrigger(Partition, Parameters?.getPointer(this), TriggerHandle?.getPointer(this), EventHandle?.getPointer(this)) }

fun WHvUpdateTriggerParameters(Partition: Long, Parameters: CPointer<*>?, TriggerHandle: CPointer<*>?): Int = proc(procs, 54, "WinHvPlatform.dll", "WHvUpdateTriggerParameters").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(Partition, address(Parameters), address(TriggerHandle))

fun WHvUpdateTriggerParameters(Partition: Long, Parameters: CValuesRef<*>?, TriggerHandle: CValuesRef<*>?): Int = memScoped { WHvUpdateTriggerParameters(Partition, Parameters?.getPointer(this), TriggerHandle?.getPointer(this)) }

fun WHvDeleteTrigger(Partition: Long, TriggerHandle: CPointer<*>?): Int = proc(procs, 55, "WinHvPlatform.dll", "WHvDeleteTrigger").toCPointer<CFunction<(Long, Long) -> Int>>()!!(Partition, address(TriggerHandle))

fun WHvDeleteTrigger(Partition: Long, TriggerHandle: CValuesRef<*>?): Int = memScoped { WHvDeleteTrigger(Partition, TriggerHandle?.getPointer(this)) }

fun WHvCreateNotificationPort(Partition: Long, Parameters: CPointer<*>?, EventHandle: CPointer<*>?, PortHandle: CPointer<*>?): Int = proc(procs, 56, "WinHvPlatform.dll", "WHvCreateNotificationPort").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(Partition, address(Parameters), address(EventHandle), address(PortHandle))

fun WHvCreateNotificationPort(Partition: Long, Parameters: CValuesRef<*>?, EventHandle: CValuesRef<*>?, PortHandle: CValuesRef<*>?): Int = memScoped { WHvCreateNotificationPort(Partition, Parameters?.getPointer(this), EventHandle?.getPointer(this), PortHandle?.getPointer(this)) }

fun WHvSetNotificationPortProperty(Partition: Long, PortHandle: CPointer<*>?, PropertyCode: Int, PropertyValue: ULong): Int = proc(procs, 57, "WinHvPlatform.dll", "WHvSetNotificationPortProperty").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(Partition, address(PortHandle), PropertyCode, PropertyValue.toLong())

fun WHvSetNotificationPortProperty(Partition: Long, PortHandle: CValuesRef<*>?, PropertyCode: Int, PropertyValue: ULong): Int = memScoped { WHvSetNotificationPortProperty(Partition, PortHandle?.getPointer(this), PropertyCode, PropertyValue) }

fun WHvDeleteNotificationPort(Partition: Long, PortHandle: CPointer<*>?): Int = proc(procs, 58, "WinHvPlatform.dll", "WHvDeleteNotificationPort").toCPointer<CFunction<(Long, Long) -> Int>>()!!(Partition, address(PortHandle))

fun WHvDeleteNotificationPort(Partition: Long, PortHandle: CValuesRef<*>?): Int = memScoped { WHvDeleteNotificationPort(Partition, PortHandle?.getPointer(this)) }

fun WHvPostVirtualProcessorSynicMessage(Partition: Long, VpIndex: UInt, SintIndex: UInt, Message: CPointer<*>?, MessageSizeInBytes: UInt): Int = proc(procs, 59, "WinHvPlatform.dll", "WHvPostVirtualProcessorSynicMessage").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(Partition, VpIndex.toInt(), SintIndex.toInt(), address(Message), MessageSizeInBytes.toInt())

fun WHvPostVirtualProcessorSynicMessage(Partition: Long, VpIndex: UInt, SintIndex: UInt, Message: CValuesRef<*>?, MessageSizeInBytes: UInt): Int = memScoped { WHvPostVirtualProcessorSynicMessage(Partition, VpIndex, SintIndex, Message?.getPointer(this), MessageSizeInBytes) }

fun WHvGetVirtualProcessorCpuidOutput(Partition: Long, VpIndex: UInt, Eax: UInt, Ecx: UInt, CpuidOutput: CPointer<*>?): Int = proc(procs, 60, "WinHvPlatform.dll", "WHvGetVirtualProcessorCpuidOutput").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(Partition, VpIndex.toInt(), Eax.toInt(), Ecx.toInt(), address(CpuidOutput))

fun WHvGetVirtualProcessorCpuidOutput(Partition: Long, VpIndex: UInt, Eax: UInt, Ecx: UInt, CpuidOutput: CValuesRef<*>?): Int = memScoped { WHvGetVirtualProcessorCpuidOutput(Partition, VpIndex, Eax, Ecx, CpuidOutput?.getPointer(this)) }

fun WHvGetInterruptTargetVpSet(Partition: Long, Destination: ULong, DestinationMode: Int, TargetVps: CPointer<*>?, VpCount: UInt, TargetVpCount: CPointer<*>?): Int = proc(procs, 61, "WinHvPlatform.dll", "WHvGetInterruptTargetVpSet").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(Partition, Destination.toLong(), DestinationMode, address(TargetVps), VpCount.toInt(), address(TargetVpCount))

fun WHvGetInterruptTargetVpSet(Partition: Long, Destination: ULong, DestinationMode: Int, TargetVps: CValuesRef<*>?, VpCount: UInt, TargetVpCount: CValuesRef<*>?): Int = memScoped { WHvGetInterruptTargetVpSet(Partition, Destination, DestinationMode, TargetVps?.getPointer(this), VpCount, TargetVpCount?.getPointer(this)) }

fun WHvStartPartitionMigration(Partition: Long, MigrationHandle: CPointer<*>?): Int = proc(procs, 62, "WinHvPlatform.dll", "WHvStartPartitionMigration").toCPointer<CFunction<(Long, Long) -> Int>>()!!(Partition, address(MigrationHandle))

fun WHvStartPartitionMigration(Partition: Long, MigrationHandle: CValuesRef<*>?): Int = memScoped { WHvStartPartitionMigration(Partition, MigrationHandle?.getPointer(this)) }

fun WHvCancelPartitionMigration(Partition: Long): Int = proc(procs, 63, "WinHvPlatform.dll", "WHvCancelPartitionMigration").toCPointer<CFunction<(Long) -> Int>>()!!(Partition)

fun WHvCompletePartitionMigration(Partition: Long): Int = proc(procs, 64, "WinHvPlatform.dll", "WHvCompletePartitionMigration").toCPointer<CFunction<(Long) -> Int>>()!!(Partition)

fun WHvAcceptPartitionMigration(MigrationHandle: CPointer<*>?, Partition: CPointer<*>?): Int = proc(procs, 65, "WinHvPlatform.dll", "WHvAcceptPartitionMigration").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(MigrationHandle), address(Partition))

fun WHvAcceptPartitionMigration(MigrationHandle: CValuesRef<*>?, Partition: CValuesRef<*>?): Int = memScoped { WHvAcceptPartitionMigration(MigrationHandle?.getPointer(this), Partition?.getPointer(this)) }

fun WHvEmulatorCreateEmulator(Callbacks: CPointer<*>?, Emulator: CPointer<*>?): Int = proc(procs, 66, "WinHvEmulation.dll", "WHvEmulatorCreateEmulator").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Callbacks), address(Emulator))

fun WHvEmulatorCreateEmulator(Callbacks: CValuesRef<*>?, Emulator: CValuesRef<*>?): Int = memScoped { WHvEmulatorCreateEmulator(Callbacks?.getPointer(this), Emulator?.getPointer(this)) }

fun WHvEmulatorDestroyEmulator(Emulator: CPointer<*>?): Int = proc(procs, 67, "WinHvEmulation.dll", "WHvEmulatorDestroyEmulator").toCPointer<CFunction<(Long) -> Int>>()!!(address(Emulator))

fun WHvEmulatorDestroyEmulator(Emulator: CValuesRef<*>?): Int = memScoped { WHvEmulatorDestroyEmulator(Emulator?.getPointer(this)) }

fun WHvEmulatorTryIoEmulation(Emulator: CPointer<*>?, Context: CPointer<*>?, VpContext: CPointer<*>?, IoInstructionContext: CPointer<*>?, EmulatorReturnStatus: CPointer<*>?): Int = proc(procs, 68, "WinHvEmulation.dll", "WHvEmulatorTryIoEmulation").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(Emulator), address(Context), address(VpContext), address(IoInstructionContext), address(EmulatorReturnStatus))

fun WHvEmulatorTryIoEmulation(Emulator: CValuesRef<*>?, Context: CValuesRef<*>?, VpContext: CValuesRef<*>?, IoInstructionContext: CValuesRef<*>?, EmulatorReturnStatus: CValuesRef<*>?): Int = memScoped { WHvEmulatorTryIoEmulation(Emulator?.getPointer(this), Context?.getPointer(this), VpContext?.getPointer(this), IoInstructionContext?.getPointer(this), EmulatorReturnStatus?.getPointer(this)) }

fun WHvEmulatorTryMmioEmulation(Emulator: CPointer<*>?, Context: CPointer<*>?, VpContext: CPointer<*>?, MmioInstructionContext: CPointer<*>?, EmulatorReturnStatus: CPointer<*>?): Int = proc(procs, 69, "WinHvEmulation.dll", "WHvEmulatorTryMmioEmulation").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(Emulator), address(Context), address(VpContext), address(MmioInstructionContext), address(EmulatorReturnStatus))

fun WHvEmulatorTryMmioEmulation(Emulator: CValuesRef<*>?, Context: CValuesRef<*>?, VpContext: CValuesRef<*>?, MmioInstructionContext: CValuesRef<*>?, EmulatorReturnStatus: CValuesRef<*>?): Int = memScoped { WHvEmulatorTryMmioEmulation(Emulator?.getPointer(this), Context?.getPointer(this), VpContext?.getPointer(this), MmioInstructionContext?.getPointer(this), EmulatorReturnStatus?.getPointer(this)) }

fun HdvInitializeDeviceHost(computeSystem: CPointer<*>?, deviceHostHandle: CPointer<*>?): Int = proc(procs, 70, "vmdevicehost.dll", "HdvInitializeDeviceHost").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(computeSystem), address(deviceHostHandle))

fun HdvInitializeDeviceHost(computeSystem: CValuesRef<*>?, deviceHostHandle: CValuesRef<*>?): Int = memScoped { HdvInitializeDeviceHost(computeSystem?.getPointer(this), deviceHostHandle?.getPointer(this)) }

fun HdvInitializeDeviceHostEx(computeSystem: CPointer<*>?, flags: Int, deviceHostHandle: CPointer<*>?): Int = proc(procs, 71, "vmdevicehost.dll", "HdvInitializeDeviceHostEx").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(computeSystem), flags, address(deviceHostHandle))

fun HdvInitializeDeviceHostEx(computeSystem: CValuesRef<*>?, flags: Int, deviceHostHandle: CValuesRef<*>?): Int = memScoped { HdvInitializeDeviceHostEx(computeSystem?.getPointer(this), flags, deviceHostHandle?.getPointer(this)) }

fun HdvTeardownDeviceHost(deviceHostHandle: CPointer<*>?): Int = proc(procs, 72, "vmdevicehost.dll", "HdvTeardownDeviceHost").toCPointer<CFunction<(Long) -> Int>>()!!(address(deviceHostHandle))

fun HdvTeardownDeviceHost(deviceHostHandle: CValuesRef<*>?): Int = memScoped { HdvTeardownDeviceHost(deviceHostHandle?.getPointer(this)) }

fun HdvCreateDeviceInstance(deviceHostHandle: CPointer<*>?, deviceType: Int, deviceClassId: CPointer<*>?, deviceInstanceId: CPointer<*>?, deviceInterface: CPointer<*>?, deviceContext: CPointer<*>?, deviceHandle: CPointer<*>?): Int = proc(procs, 73, "vmdevicehost.dll", "HdvCreateDeviceInstance").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(deviceHostHandle), deviceType, address(deviceClassId), address(deviceInstanceId), address(deviceInterface), address(deviceContext), address(deviceHandle))

fun HdvCreateDeviceInstance(deviceHostHandle: CValuesRef<*>?, deviceType: Int, deviceClassId: CValuesRef<*>?, deviceInstanceId: CValuesRef<*>?, deviceInterface: CValuesRef<*>?, deviceContext: CValuesRef<*>?, deviceHandle: CValuesRef<*>?): Int = memScoped { HdvCreateDeviceInstance(deviceHostHandle?.getPointer(this), deviceType, deviceClassId?.getPointer(this), deviceInstanceId?.getPointer(this), deviceInterface?.getPointer(this), deviceContext?.getPointer(this), deviceHandle?.getPointer(this)) }

fun HdvReadGuestMemory(requestor: CPointer<*>?, guestPhysicalAddress: ULong, byteCount: UInt, buffer: CPointer<*>?): Int = proc(procs, 74, "vmdevicehost.dll", "HdvReadGuestMemory").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(requestor), guestPhysicalAddress.toLong(), byteCount.toInt(), address(buffer))

fun HdvReadGuestMemory(requestor: CValuesRef<*>?, guestPhysicalAddress: ULong, byteCount: UInt, buffer: CValuesRef<*>?): Int = memScoped { HdvReadGuestMemory(requestor?.getPointer(this), guestPhysicalAddress, byteCount, buffer?.getPointer(this)) }

fun HdvWriteGuestMemory(requestor: CPointer<*>?, guestPhysicalAddress: ULong, byteCount: UInt, buffer: CPointer<*>?): Int = proc(procs, 75, "vmdevicehost.dll", "HdvWriteGuestMemory").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(requestor), guestPhysicalAddress.toLong(), byteCount.toInt(), address(buffer))

fun HdvWriteGuestMemory(requestor: CValuesRef<*>?, guestPhysicalAddress: ULong, byteCount: UInt, buffer: CValuesRef<*>?): Int = memScoped { HdvWriteGuestMemory(requestor?.getPointer(this), guestPhysicalAddress, byteCount, buffer?.getPointer(this)) }

fun HdvCreateGuestMemoryAperture(requestor: CPointer<*>?, guestPhysicalAddress: ULong, byteCount: UInt, writeProtected: Int, mappedAddress: CPointer<*>?): Int = proc(procs, 76, "vmdevicehost.dll", "HdvCreateGuestMemoryAperture").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(requestor), guestPhysicalAddress.toLong(), byteCount.toInt(), writeProtected, address(mappedAddress))

fun HdvCreateGuestMemoryAperture(requestor: CValuesRef<*>?, guestPhysicalAddress: ULong, byteCount: UInt, writeProtected: Int, mappedAddress: CValuesRef<*>?): Int = memScoped { HdvCreateGuestMemoryAperture(requestor?.getPointer(this), guestPhysicalAddress, byteCount, writeProtected, mappedAddress?.getPointer(this)) }

fun HdvDestroyGuestMemoryAperture(requestor: CPointer<*>?, mappedAddress: CPointer<*>?): Int = proc(procs, 77, "vmdevicehost.dll", "HdvDestroyGuestMemoryAperture").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(requestor), address(mappedAddress))

fun HdvDestroyGuestMemoryAperture(requestor: CValuesRef<*>?, mappedAddress: CValuesRef<*>?): Int = memScoped { HdvDestroyGuestMemoryAperture(requestor?.getPointer(this), mappedAddress?.getPointer(this)) }

fun HdvDeliverGuestInterrupt(requestor: CPointer<*>?, msiAddress: ULong, msiData: UInt): Int = proc(procs, 78, "vmdevicehost.dll", "HdvDeliverGuestInterrupt").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(requestor), msiAddress.toLong(), msiData.toInt())

fun HdvDeliverGuestInterrupt(requestor: CValuesRef<*>?, msiAddress: ULong, msiData: UInt): Int = memScoped { HdvDeliverGuestInterrupt(requestor?.getPointer(this), msiAddress, msiData) }

fun HdvRegisterDoorbell(requestor: CPointer<*>?, BarIndex: Int, BarOffset: ULong, TriggerValue: ULong, Flags: ULong, DoorbellEvent: CPointer<*>?): Int = proc(procs, 79, "vmdevicehost.dll", "HdvRegisterDoorbell").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(requestor), BarIndex, BarOffset.toLong(), TriggerValue.toLong(), Flags.toLong(), address(DoorbellEvent))

fun HdvRegisterDoorbell(requestor: CValuesRef<*>?, BarIndex: Int, BarOffset: ULong, TriggerValue: ULong, Flags: ULong, DoorbellEvent: CValuesRef<*>?): Int = memScoped { HdvRegisterDoorbell(requestor?.getPointer(this), BarIndex, BarOffset, TriggerValue, Flags, DoorbellEvent?.getPointer(this)) }

fun HdvUnregisterDoorbell(requestor: CPointer<*>?, BarIndex: Int, BarOffset: ULong, TriggerValue: ULong, Flags: ULong): Int = proc(procs, 80, "vmdevicehost.dll", "HdvUnregisterDoorbell").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(requestor), BarIndex, BarOffset.toLong(), TriggerValue.toLong(), Flags.toLong())

fun HdvUnregisterDoorbell(requestor: CValuesRef<*>?, BarIndex: Int, BarOffset: ULong, TriggerValue: ULong, Flags: ULong): Int = memScoped { HdvUnregisterDoorbell(requestor?.getPointer(this), BarIndex, BarOffset, TriggerValue, Flags) }

fun HdvCreateSectionBackedMmioRange(requestor: CPointer<*>?, barIndex: Int, offsetInPages: ULong, lengthInPages: ULong, MappingFlags: Int, sectionHandle: CPointer<*>?, sectionOffsetInPages: ULong): Int = proc(procs, 81, "vmdevicehost.dll", "HdvCreateSectionBackedMmioRange").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(requestor), barIndex, offsetInPages.toLong(), lengthInPages.toLong(), MappingFlags, address(sectionHandle), sectionOffsetInPages.toLong())

fun HdvCreateSectionBackedMmioRange(requestor: CValuesRef<*>?, barIndex: Int, offsetInPages: ULong, lengthInPages: ULong, MappingFlags: Int, sectionHandle: CValuesRef<*>?, sectionOffsetInPages: ULong): Int = memScoped { HdvCreateSectionBackedMmioRange(requestor?.getPointer(this), barIndex, offsetInPages, lengthInPages, MappingFlags, sectionHandle?.getPointer(this), sectionOffsetInPages) }

fun HdvDestroySectionBackedMmioRange(requestor: CPointer<*>?, barIndex: Int, offsetInPages: ULong): Int = proc(procs, 82, "vmdevicehost.dll", "HdvDestroySectionBackedMmioRange").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(requestor), barIndex, offsetInPages.toLong())

fun HdvDestroySectionBackedMmioRange(requestor: CValuesRef<*>?, barIndex: Int, offsetInPages: ULong): Int = memScoped { HdvDestroySectionBackedMmioRange(requestor?.getPointer(this), barIndex, offsetInPages) }

fun LocateSavedStateFiles(vmName: CPointer<*>?, snapshotName: CPointer<*>?, binPath: CPointer<*>?, vsvPath: CPointer<*>?, vmrsPath: CPointer<*>?): Int = proc(procs, 83, "VmSavedStateDumpProvider.dll", "LocateSavedStateFiles").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(vmName), address(snapshotName), address(binPath), address(vsvPath), address(vmrsPath))

fun LocateSavedStateFiles(vmName: CValuesRef<*>?, snapshotName: CValuesRef<*>?, binPath: CValuesRef<*>?, vsvPath: CValuesRef<*>?, vmrsPath: CValuesRef<*>?): Int = memScoped { LocateSavedStateFiles(vmName?.getPointer(this), snapshotName?.getPointer(this), binPath?.getPointer(this), vsvPath?.getPointer(this), vmrsPath?.getPointer(this)) }

fun LoadSavedStateFile(vmrsFile: CPointer<*>?, vmSavedStateDumpHandle: CPointer<*>?): Int = proc(procs, 84, "VmSavedStateDumpProvider.dll", "LoadSavedStateFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(vmrsFile), address(vmSavedStateDumpHandle))

fun LoadSavedStateFile(vmrsFile: CValuesRef<*>?, vmSavedStateDumpHandle: CValuesRef<*>?): Int = memScoped { LoadSavedStateFile(vmrsFile?.getPointer(this), vmSavedStateDumpHandle?.getPointer(this)) }

fun ApplyPendingSavedStateFileReplayLog(vmrsFile: CPointer<*>?): Int = proc(procs, 85, "VmSavedStateDumpProvider.dll", "ApplyPendingSavedStateFileReplayLog").toCPointer<CFunction<(Long) -> Int>>()!!(address(vmrsFile))

fun ApplyPendingSavedStateFileReplayLog(vmrsFile: CValuesRef<*>?): Int = memScoped { ApplyPendingSavedStateFileReplayLog(vmrsFile?.getPointer(this)) }

fun LoadSavedStateFiles(binFile: CPointer<*>?, vsvFile: CPointer<*>?, vmSavedStateDumpHandle: CPointer<*>?): Int = proc(procs, 86, "VmSavedStateDumpProvider.dll", "LoadSavedStateFiles").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(binFile), address(vsvFile), address(vmSavedStateDumpHandle))

fun LoadSavedStateFiles(binFile: CValuesRef<*>?, vsvFile: CValuesRef<*>?, vmSavedStateDumpHandle: CValuesRef<*>?): Int = memScoped { LoadSavedStateFiles(binFile?.getPointer(this), vsvFile?.getPointer(this), vmSavedStateDumpHandle?.getPointer(this)) }

fun ReleaseSavedStateFiles(vmSavedStateDumpHandle: CPointer<*>?): Int = proc(procs, 87, "VmSavedStateDumpProvider.dll", "ReleaseSavedStateFiles").toCPointer<CFunction<(Long) -> Int>>()!!(address(vmSavedStateDumpHandle))

fun ReleaseSavedStateFiles(vmSavedStateDumpHandle: CValuesRef<*>?): Int = memScoped { ReleaseSavedStateFiles(vmSavedStateDumpHandle?.getPointer(this)) }

fun GetGuestEnabledVirtualTrustLevels(vmSavedStateDumpHandle: CPointer<*>?, virtualTrustLevels: CPointer<*>?): Int = proc(procs, 88, "VmSavedStateDumpProvider.dll", "GetGuestEnabledVirtualTrustLevels").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), address(virtualTrustLevels))

fun GetGuestEnabledVirtualTrustLevels(vmSavedStateDumpHandle: CValuesRef<*>?, virtualTrustLevels: CValuesRef<*>?): Int = memScoped { GetGuestEnabledVirtualTrustLevels(vmSavedStateDumpHandle?.getPointer(this), virtualTrustLevels?.getPointer(this)) }

fun GetGuestOsInfo(vmSavedStateDumpHandle: CPointer<*>?, virtualTrustLevel: UByte, guestOsInfo: CPointer<*>?): Int = proc(procs, 89, "VmSavedStateDumpProvider.dll", "GetGuestOsInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), virtualTrustLevel.toInt(), address(guestOsInfo))

fun GetGuestOsInfo(vmSavedStateDumpHandle: CValuesRef<*>?, virtualTrustLevel: UByte, guestOsInfo: CValuesRef<*>?): Int = memScoped { GetGuestOsInfo(vmSavedStateDumpHandle?.getPointer(this), virtualTrustLevel, guestOsInfo?.getPointer(this)) }

fun GetVpCount(vmSavedStateDumpHandle: CPointer<*>?, vpCount: CPointer<*>?): Int = proc(procs, 90, "VmSavedStateDumpProvider.dll", "GetVpCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), address(vpCount))

fun GetVpCount(vmSavedStateDumpHandle: CValuesRef<*>?, vpCount: CValuesRef<*>?): Int = memScoped { GetVpCount(vmSavedStateDumpHandle?.getPointer(this), vpCount?.getPointer(this)) }

fun GetArchitecture(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, architecture: CPointer<*>?): Int = proc(procs, 91, "VmSavedStateDumpProvider.dll", "GetArchitecture").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), address(architecture))

fun GetArchitecture(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, architecture: CValuesRef<*>?): Int = memScoped { GetArchitecture(vmSavedStateDumpHandle?.getPointer(this), vpId, architecture?.getPointer(this)) }

fun ForceArchitecture(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, architecture: Int): Int = proc(procs, 92, "VmSavedStateDumpProvider.dll", "ForceArchitecture").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), architecture)

fun ForceArchitecture(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, architecture: Int): Int = memScoped { ForceArchitecture(vmSavedStateDumpHandle?.getPointer(this), vpId, architecture) }

fun GetActiveVirtualTrustLevel(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, virtualTrustLevel: CPointer<*>?): Int = proc(procs, 93, "VmSavedStateDumpProvider.dll", "GetActiveVirtualTrustLevel").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), address(virtualTrustLevel))

fun GetActiveVirtualTrustLevel(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, virtualTrustLevel: CValuesRef<*>?): Int = memScoped { GetActiveVirtualTrustLevel(vmSavedStateDumpHandle?.getPointer(this), vpId, virtualTrustLevel?.getPointer(this)) }

fun GetEnabledVirtualTrustLevels(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, virtualTrustLevels: CPointer<*>?): Int = proc(procs, 94, "VmSavedStateDumpProvider.dll", "GetEnabledVirtualTrustLevels").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), address(virtualTrustLevels))

fun GetEnabledVirtualTrustLevels(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, virtualTrustLevels: CValuesRef<*>?): Int = memScoped { GetEnabledVirtualTrustLevels(vmSavedStateDumpHandle?.getPointer(this), vpId, virtualTrustLevels?.getPointer(this)) }

fun ForceActiveVirtualTrustLevel(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, virtualTrustLevel: UByte): Int = proc(procs, 95, "VmSavedStateDumpProvider.dll", "ForceActiveVirtualTrustLevel").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), virtualTrustLevel.toInt())

fun ForceActiveVirtualTrustLevel(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, virtualTrustLevel: UByte): Int = memScoped { ForceActiveVirtualTrustLevel(vmSavedStateDumpHandle?.getPointer(this), vpId, virtualTrustLevel) }

fun IsActiveVirtualTrustLevelEnabled(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, activeVirtualTrustLevelEnabled: CPointer<*>?): Int = proc(procs, 96, "VmSavedStateDumpProvider.dll", "IsActiveVirtualTrustLevelEnabled").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), address(activeVirtualTrustLevelEnabled))

fun IsActiveVirtualTrustLevelEnabled(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, activeVirtualTrustLevelEnabled: CValuesRef<*>?): Int = memScoped { IsActiveVirtualTrustLevelEnabled(vmSavedStateDumpHandle?.getPointer(this), vpId, activeVirtualTrustLevelEnabled?.getPointer(this)) }

fun IsNestedVirtualizationEnabled(vmSavedStateDumpHandle: CPointer<*>?, enabled: CPointer<*>?): Int = proc(procs, 97, "VmSavedStateDumpProvider.dll", "IsNestedVirtualizationEnabled").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), address(enabled))

fun IsNestedVirtualizationEnabled(vmSavedStateDumpHandle: CValuesRef<*>?, enabled: CValuesRef<*>?): Int = memScoped { IsNestedVirtualizationEnabled(vmSavedStateDumpHandle?.getPointer(this), enabled?.getPointer(this)) }

fun GetNestedVirtualizationMode(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, enabled: CPointer<*>?): Int = proc(procs, 98, "VmSavedStateDumpProvider.dll", "GetNestedVirtualizationMode").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), address(enabled))

fun GetNestedVirtualizationMode(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, enabled: CValuesRef<*>?): Int = memScoped { GetNestedVirtualizationMode(vmSavedStateDumpHandle?.getPointer(this), vpId, enabled?.getPointer(this)) }

fun ForceNestedHostMode(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, hostMode: Int, oldMode: CPointer<*>?): Int = proc(procs, 99, "VmSavedStateDumpProvider.dll", "ForceNestedHostMode").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), hostMode, address(oldMode))

fun ForceNestedHostMode(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, hostMode: Int, oldMode: CValuesRef<*>?): Int = memScoped { ForceNestedHostMode(vmSavedStateDumpHandle?.getPointer(this), vpId, hostMode, oldMode?.getPointer(this)) }

fun InKernelSpace(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, inKernelSpace: CPointer<*>?): Int = proc(procs, 100, "VmSavedStateDumpProvider.dll", "InKernelSpace").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), address(inKernelSpace))

fun InKernelSpace(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, inKernelSpace: CValuesRef<*>?): Int = memScoped { InKernelSpace(vmSavedStateDumpHandle?.getPointer(this), vpId, inKernelSpace?.getPointer(this)) }

fun GetRegisterValue(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, registerId: UInt, registerValue: CPointer<*>?): Int = proc(procs, 101, "VmSavedStateDumpProvider.dll", "GetRegisterValue").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), registerId.toInt(), address(registerValue))

fun GetRegisterValue(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, registerId: UInt, registerValue: CValuesRef<*>?): Int = memScoped { GetRegisterValue(vmSavedStateDumpHandle?.getPointer(this), vpId, registerId, registerValue?.getPointer(this)) }

fun GetPagingMode(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, pagingMode: CPointer<*>?): Int = proc(procs, 102, "VmSavedStateDumpProvider.dll", "GetPagingMode").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), address(pagingMode))

fun GetPagingMode(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, pagingMode: CValuesRef<*>?): Int = memScoped { GetPagingMode(vmSavedStateDumpHandle?.getPointer(this), vpId, pagingMode?.getPointer(this)) }

fun ForcePagingMode(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, pagingMode: Int): Int = proc(procs, 103, "VmSavedStateDumpProvider.dll", "ForcePagingMode").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), pagingMode)

fun ForcePagingMode(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, pagingMode: Int): Int = memScoped { ForcePagingMode(vmSavedStateDumpHandle?.getPointer(this), vpId, pagingMode) }

fun ReadGuestPhysicalAddress(vmSavedStateDumpHandle: CPointer<*>?, physicalAddress: ULong, buffer: CPointer<*>?, bufferSize: UInt, bytesRead: CPointer<*>?): Int = proc(procs, 104, "VmSavedStateDumpProvider.dll", "ReadGuestPhysicalAddress").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), physicalAddress.toLong(), address(buffer), bufferSize.toInt(), address(bytesRead))

fun ReadGuestPhysicalAddress(vmSavedStateDumpHandle: CValuesRef<*>?, physicalAddress: ULong, buffer: CValuesRef<*>?, bufferSize: UInt, bytesRead: CValuesRef<*>?): Int = memScoped { ReadGuestPhysicalAddress(vmSavedStateDumpHandle?.getPointer(this), physicalAddress, buffer?.getPointer(this), bufferSize, bytesRead?.getPointer(this)) }

fun GuestVirtualAddressToPhysicalAddress(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, virtualAddress: ULong, physicalAddress: CPointer<*>?, unmappedRegionSize: CPointer<*>?): Int = proc(procs, 105, "VmSavedStateDumpProvider.dll", "GuestVirtualAddressToPhysicalAddress").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), virtualAddress.toLong(), address(physicalAddress), address(unmappedRegionSize))

fun GuestVirtualAddressToPhysicalAddress(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, virtualAddress: ULong, physicalAddress: CValuesRef<*>?, unmappedRegionSize: CValuesRef<*>?): Int = memScoped { GuestVirtualAddressToPhysicalAddress(vmSavedStateDumpHandle?.getPointer(this), vpId, virtualAddress, physicalAddress?.getPointer(this), unmappedRegionSize?.getPointer(this)) }

fun GetGuestPhysicalMemoryChunks(vmSavedStateDumpHandle: CPointer<*>?, memoryChunkPageSize: CPointer<*>?, memoryChunks: CPointer<*>?, memoryChunkCount: CPointer<*>?): Int = proc(procs, 106, "VmSavedStateDumpProvider.dll", "GetGuestPhysicalMemoryChunks").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), address(memoryChunkPageSize), address(memoryChunks), address(memoryChunkCount))

fun GetGuestPhysicalMemoryChunks(vmSavedStateDumpHandle: CValuesRef<*>?, memoryChunkPageSize: CValuesRef<*>?, memoryChunks: CValuesRef<*>?, memoryChunkCount: CValuesRef<*>?): Int = memScoped { GetGuestPhysicalMemoryChunks(vmSavedStateDumpHandle?.getPointer(this), memoryChunkPageSize?.getPointer(this), memoryChunks?.getPointer(this), memoryChunkCount?.getPointer(this)) }

fun GuestPhysicalAddressToRawSavedMemoryOffset(vmSavedStateDumpHandle: CPointer<*>?, physicalAddress: ULong, rawSavedMemoryOffset: CPointer<*>?): Int = proc(procs, 107, "VmSavedStateDumpProvider.dll", "GuestPhysicalAddressToRawSavedMemoryOffset").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), physicalAddress.toLong(), address(rawSavedMemoryOffset))

fun GuestPhysicalAddressToRawSavedMemoryOffset(vmSavedStateDumpHandle: CValuesRef<*>?, physicalAddress: ULong, rawSavedMemoryOffset: CValuesRef<*>?): Int = memScoped { GuestPhysicalAddressToRawSavedMemoryOffset(vmSavedStateDumpHandle?.getPointer(this), physicalAddress, rawSavedMemoryOffset?.getPointer(this)) }

fun ReadGuestRawSavedMemory(vmSavedStateDumpHandle: CPointer<*>?, rawSavedMemoryOffset: ULong, buffer: CPointer<*>?, bufferSize: UInt, bytesRead: CPointer<*>?): Int = proc(procs, 108, "VmSavedStateDumpProvider.dll", "ReadGuestRawSavedMemory").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), rawSavedMemoryOffset.toLong(), address(buffer), bufferSize.toInt(), address(bytesRead))

fun ReadGuestRawSavedMemory(vmSavedStateDumpHandle: CValuesRef<*>?, rawSavedMemoryOffset: ULong, buffer: CValuesRef<*>?, bufferSize: UInt, bytesRead: CValuesRef<*>?): Int = memScoped { ReadGuestRawSavedMemory(vmSavedStateDumpHandle?.getPointer(this), rawSavedMemoryOffset, buffer?.getPointer(this), bufferSize, bytesRead?.getPointer(this)) }

fun GetGuestRawSavedMemorySize(vmSavedStateDumpHandle: CPointer<*>?, guestRawSavedMemorySize: CPointer<*>?): Int = proc(procs, 109, "VmSavedStateDumpProvider.dll", "GetGuestRawSavedMemorySize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), address(guestRawSavedMemorySize))

fun GetGuestRawSavedMemorySize(vmSavedStateDumpHandle: CValuesRef<*>?, guestRawSavedMemorySize: CValuesRef<*>?): Int = memScoped { GetGuestRawSavedMemorySize(vmSavedStateDumpHandle?.getPointer(this), guestRawSavedMemorySize?.getPointer(this)) }

fun SetMemoryBlockCacheLimit(vmSavedStateDumpHandle: CPointer<*>?, memoryBlockCacheLimit: ULong): Int = proc(procs, 110, "VmSavedStateDumpProvider.dll", "SetMemoryBlockCacheLimit").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), memoryBlockCacheLimit.toLong())

fun SetMemoryBlockCacheLimit(vmSavedStateDumpHandle: CValuesRef<*>?, memoryBlockCacheLimit: ULong): Int = memScoped { SetMemoryBlockCacheLimit(vmSavedStateDumpHandle?.getPointer(this), memoryBlockCacheLimit) }

fun GetMemoryBlockCacheLimit(vmSavedStateDumpHandle: CPointer<*>?, memoryBlockCacheLimit: CPointer<*>?): Int = proc(procs, 111, "VmSavedStateDumpProvider.dll", "GetMemoryBlockCacheLimit").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), address(memoryBlockCacheLimit))

fun GetMemoryBlockCacheLimit(vmSavedStateDumpHandle: CValuesRef<*>?, memoryBlockCacheLimit: CValuesRef<*>?): Int = memScoped { GetMemoryBlockCacheLimit(vmSavedStateDumpHandle?.getPointer(this), memoryBlockCacheLimit?.getPointer(this)) }

fun ApplyGuestMemoryFix(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, virtualAddress: ULong, fixBuffer: CPointer<*>?, fixBufferSize: UInt): Int = proc(procs, 112, "VmSavedStateDumpProvider.dll", "ApplyGuestMemoryFix").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), virtualAddress.toLong(), address(fixBuffer), fixBufferSize.toInt())

fun ApplyGuestMemoryFix(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, virtualAddress: ULong, fixBuffer: CValuesRef<*>?, fixBufferSize: UInt): Int = memScoped { ApplyGuestMemoryFix(vmSavedStateDumpHandle?.getPointer(this), vpId, virtualAddress, fixBuffer?.getPointer(this), fixBufferSize) }

fun LoadSavedStateSymbolProvider(vmSavedStateDumpHandle: CPointer<*>?, userSymbols: CPointer<*>?, force: Int): Int = proc(procs, 113, "VmSavedStateDumpProvider.dll", "LoadSavedStateSymbolProvider").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(vmSavedStateDumpHandle), address(userSymbols), force)

fun LoadSavedStateSymbolProvider(vmSavedStateDumpHandle: CValuesRef<*>?, userSymbols: CValuesRef<*>?, force: Int): Int = memScoped { LoadSavedStateSymbolProvider(vmSavedStateDumpHandle?.getPointer(this), userSymbols?.getPointer(this), force) }

fun ReleaseSavedStateSymbolProvider(vmSavedStateDumpHandle: CPointer<*>?): Int = proc(procs, 114, "VmSavedStateDumpProvider.dll", "ReleaseSavedStateSymbolProvider").toCPointer<CFunction<(Long) -> Int>>()!!(address(vmSavedStateDumpHandle))

fun ReleaseSavedStateSymbolProvider(vmSavedStateDumpHandle: CValuesRef<*>?): Int = memScoped { ReleaseSavedStateSymbolProvider(vmSavedStateDumpHandle?.getPointer(this)) }

fun GetSavedStateSymbolProviderHandle(vmSavedStateDumpHandle: CPointer<*>?): COpaquePointer? = proc(procs, 115, "VmSavedStateDumpProvider.dll", "GetSavedStateSymbolProviderHandle").toCPointer<CFunction<(Long) -> Long>>()!!(address(vmSavedStateDumpHandle)).toCPointer<COpaque>()

fun GetSavedStateSymbolProviderHandle(vmSavedStateDumpHandle: CValuesRef<*>?): COpaquePointer? = memScoped { GetSavedStateSymbolProviderHandle(vmSavedStateDumpHandle?.getPointer(this)) }

fun SetSavedStateSymbolProviderDebugInfoCallback(vmSavedStateDumpHandle: CPointer<*>?, Callback: CPointer<*>?): Int = proc(procs, 116, "VmSavedStateDumpProvider.dll", "SetSavedStateSymbolProviderDebugInfoCallback").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), address(Callback))

fun SetSavedStateSymbolProviderDebugInfoCallback(vmSavedStateDumpHandle: CValuesRef<*>?, Callback: CValuesRef<*>?): Int = memScoped { SetSavedStateSymbolProviderDebugInfoCallback(vmSavedStateDumpHandle?.getPointer(this), Callback?.getPointer(this)) }

fun LoadSavedStateModuleSymbols(vmSavedStateDumpHandle: CPointer<*>?, imageName: CPointer<*>?, moduleName: CPointer<*>?, baseAddress: ULong, sizeOfBase: UInt): Int = proc(procs, 117, "VmSavedStateDumpProvider.dll", "LoadSavedStateModuleSymbols").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(vmSavedStateDumpHandle), address(imageName), address(moduleName), baseAddress.toLong(), sizeOfBase.toInt())

fun LoadSavedStateModuleSymbols(vmSavedStateDumpHandle: CValuesRef<*>?, imageName: CValuesRef<*>?, moduleName: CValuesRef<*>?, baseAddress: ULong, sizeOfBase: UInt): Int = memScoped { LoadSavedStateModuleSymbols(vmSavedStateDumpHandle?.getPointer(this), imageName?.getPointer(this), moduleName?.getPointer(this), baseAddress, sizeOfBase) }

fun LoadSavedStateModuleSymbolsEx(vmSavedStateDumpHandle: CPointer<*>?, imageName: CPointer<*>?, imageTimestamp: UInt, moduleName: CPointer<*>?, baseAddress: ULong, sizeOfBase: UInt): Int = proc(procs, 118, "VmSavedStateDumpProvider.dll", "LoadSavedStateModuleSymbolsEx").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(vmSavedStateDumpHandle), address(imageName), imageTimestamp.toInt(), address(moduleName), baseAddress.toLong(), sizeOfBase.toInt())

fun LoadSavedStateModuleSymbolsEx(vmSavedStateDumpHandle: CValuesRef<*>?, imageName: CValuesRef<*>?, imageTimestamp: UInt, moduleName: CValuesRef<*>?, baseAddress: ULong, sizeOfBase: UInt): Int = memScoped { LoadSavedStateModuleSymbolsEx(vmSavedStateDumpHandle?.getPointer(this), imageName?.getPointer(this), imageTimestamp, moduleName?.getPointer(this), baseAddress, sizeOfBase) }

fun ResolveSavedStateGlobalVariableAddress(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, globalName: CPointer<*>?, virtualAddress: CPointer<*>?, size: CPointer<*>?): Int = proc(procs, 119, "VmSavedStateDumpProvider.dll", "ResolveSavedStateGlobalVariableAddress").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), address(globalName), address(virtualAddress), address(size))

fun ResolveSavedStateGlobalVariableAddress(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, globalName: CValuesRef<*>?, virtualAddress: CValuesRef<*>?, size: CValuesRef<*>?): Int = memScoped { ResolveSavedStateGlobalVariableAddress(vmSavedStateDumpHandle?.getPointer(this), vpId, globalName?.getPointer(this), virtualAddress?.getPointer(this), size?.getPointer(this)) }

fun ReadSavedStateGlobalVariable(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, globalName: CPointer<*>?, buffer: CPointer<*>?, bufferSize: UInt): Int = proc(procs, 120, "VmSavedStateDumpProvider.dll", "ReadSavedStateGlobalVariable").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), address(globalName), address(buffer), bufferSize.toInt())

fun ReadSavedStateGlobalVariable(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, globalName: CValuesRef<*>?, buffer: CValuesRef<*>?, bufferSize: UInt): Int = memScoped { ReadSavedStateGlobalVariable(vmSavedStateDumpHandle?.getPointer(this), vpId, globalName?.getPointer(this), buffer?.getPointer(this), bufferSize) }

fun GetSavedStateSymbolTypeSize(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, typeName: CPointer<*>?, size: CPointer<*>?): Int = proc(procs, 121, "VmSavedStateDumpProvider.dll", "GetSavedStateSymbolTypeSize").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), address(typeName), address(size))

fun GetSavedStateSymbolTypeSize(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, typeName: CValuesRef<*>?, size: CValuesRef<*>?): Int = memScoped { GetSavedStateSymbolTypeSize(vmSavedStateDumpHandle?.getPointer(this), vpId, typeName?.getPointer(this), size?.getPointer(this)) }

fun FindSavedStateSymbolFieldInType(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, typeName: CPointer<*>?, fieldName: CPointer<*>?, offset: CPointer<*>?, found: CPointer<*>?): Int = proc(procs, 122, "VmSavedStateDumpProvider.dll", "FindSavedStateSymbolFieldInType").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), address(typeName), address(fieldName), address(offset), address(found))

fun FindSavedStateSymbolFieldInType(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, typeName: CValuesRef<*>?, fieldName: CValuesRef<*>?, offset: CValuesRef<*>?, found: CValuesRef<*>?): Int = memScoped { FindSavedStateSymbolFieldInType(vmSavedStateDumpHandle?.getPointer(this), vpId, typeName?.getPointer(this), fieldName?.getPointer(this), offset?.getPointer(this), found?.getPointer(this)) }

fun GetSavedStateSymbolFieldInfo(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, typeName: CPointer<*>?, typeFieldInfoMap: CPointer<*>?): Int = proc(procs, 123, "VmSavedStateDumpProvider.dll", "GetSavedStateSymbolFieldInfo").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), address(typeName), address(typeFieldInfoMap))

fun GetSavedStateSymbolFieldInfo(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, typeName: CValuesRef<*>?, typeFieldInfoMap: CValuesRef<*>?): Int = memScoped { GetSavedStateSymbolFieldInfo(vmSavedStateDumpHandle?.getPointer(this), vpId, typeName?.getPointer(this), typeFieldInfoMap?.getPointer(this)) }

fun ScanMemoryForDosImages(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, startAddress: ULong, endAddress: ULong, callbackContext: CPointer<*>?, foundImageCallback: CPointer<*>?, standaloneAddress: CPointer<*>?, standaloneAddressCount: UInt): Int = proc(procs, 124, "VmSavedStateDumpProvider.dll", "ScanMemoryForDosImages").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), startAddress.toLong(), endAddress.toLong(), address(callbackContext), address(foundImageCallback), address(standaloneAddress), standaloneAddressCount.toInt())

fun ScanMemoryForDosImages(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, startAddress: ULong, endAddress: ULong, callbackContext: CValuesRef<*>?, foundImageCallback: CValuesRef<*>?, standaloneAddress: CValuesRef<*>?, standaloneAddressCount: UInt): Int = memScoped { ScanMemoryForDosImages(vmSavedStateDumpHandle?.getPointer(this), vpId, startAddress, endAddress, callbackContext?.getPointer(this), foundImageCallback?.getPointer(this), standaloneAddress?.getPointer(this), standaloneAddressCount) }

fun CallStackUnwind(vmSavedStateDumpHandle: CPointer<*>?, vpId: UInt, imageInfo: CPointer<*>?, imageInfoCount: UInt, frameCount: UInt, callStack: CPointer<*>?): Int = proc(procs, 125, "VmSavedStateDumpProvider.dll", "CallStackUnwind").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(vmSavedStateDumpHandle), vpId.toInt(), address(imageInfo), imageInfoCount.toInt(), frameCount.toInt(), address(callStack))

fun CallStackUnwind(vmSavedStateDumpHandle: CValuesRef<*>?, vpId: UInt, imageInfo: CValuesRef<*>?, imageInfoCount: UInt, frameCount: UInt, callStack: CValuesRef<*>?): Int = memScoped { CallStackUnwind(vmSavedStateDumpHandle?.getPointer(this), vpId, imageInfo?.getPointer(this), imageInfoCount, frameCount, callStack?.getPointer(this)) }

class DOS_IMAGE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var PdbName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ImageBaseAddress: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ImageSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Timestamp: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class GPA_MEMORY_CHUNK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var GuestPhysicalStartPageIndex: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var PageCount: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class GUEST_OS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _ClosedSource_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    class _OpenSource_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val ClosedSource: _ClosedSource_e__Struct get() = memberAt(0L)
    val OpenSource: _OpenSource_e__Struct get() = memberAt(0L)
}

typealias GUEST_OS_MICROSOFT_IDS = Int

const val GuestOsMicrosoftUndefined: Int = 0

const val GuestOsMicrosoftMSDOS: Int = 1

const val GuestOsMicrosoftWindows3x: Int = 2

const val GuestOsMicrosoftWindows9x: Int = 3

const val GuestOsMicrosoftWindowsNT: Int = 4

const val GuestOsMicrosoftWindowsCE: Int = 5

typealias GUEST_OS_OPENSOURCE_IDS = Int

const val GuestOsOpenSourceUndefined: Int = 0

const val GuestOsOpenSourceLinux: Int = 1

const val GuestOsOpenSourceFreeBSD: Int = 2

const val GuestOsOpenSourceXen: Int = 3

const val GuestOsOpenSourceIllumos: Int = 4

typealias GUEST_OS_VENDOR = Int

const val GuestOsVendorUndefined: Int = 0

const val GuestOsVendorMicrosoft: Int = 1

const val GuestOsVendorHPE: Int = 2

const val GuestOsVendorLANCOM: Int = 512

typealias HDV_DEVICE_HOST_FLAGS = Int

const val HdvDeviceHostFlagNone: Int = 0

const val HdvDeviceHostFlagInitializeComSecurity: Int = 1

typealias HDV_DEVICE_TYPE = Int

const val HdvDeviceTypeUndefined: Int = 0

const val HdvDeviceTypePCI: Int = 1

typealias HDV_DOORBELL_FLAGS = Int

const val HDV_DOORBELL_FLAG_TRIGGER_SIZE_ANY: Int = 0

const val HDV_DOORBELL_FLAG_TRIGGER_SIZE_BYTE: Int = 1

const val HDV_DOORBELL_FLAG_TRIGGER_SIZE_WORD: Int = 2

const val HDV_DOORBELL_FLAG_TRIGGER_SIZE_DWORD: Int = 3

const val HDV_DOORBELL_FLAG_TRIGGER_SIZE_QWORD: Int = 4

const val HDV_DOORBELL_FLAG_TRIGGER_ANY_VALUE: Int = -2147483648

typealias HDV_MMIO_MAPPING_FLAGS = Int

const val HdvMmioMappingFlagNone: Int = 0

const val HdvMmioMappingFlagWriteable: Int = 1

const val HdvMmioMappingFlagExecutable: Int = 2

typealias HDV_PCI_BAR_SELECTOR = Int

const val HDV_PCI_BAR0: Int = 0

const val HDV_PCI_BAR1: Int = 1

const val HDV_PCI_BAR2: Int = 2

const val HDV_PCI_BAR3: Int = 3

const val HDV_PCI_BAR4: Int = 4

const val HDV_PCI_BAR5: Int = 5

class HDV_PCI_DEVICE_INTERFACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Initialize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Teardown: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SetConfiguration: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var GetDetails: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Start: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Stop: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var ReadConfigSpace: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var WriteConfigSpace: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ReadInterceptedMemory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var WriteInterceptedMemory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

typealias HDV_PCI_INTERFACE_VERSION = Int

const val HdvPciDeviceInterfaceVersionInvalid: Int = 0

const val HdvPciDeviceInterfaceVersion1: Int = 1

class HDV_PCI_PNP_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 2)

    var VendorID: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var DeviceID: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var RevisionID: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var ProgIf: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var SubClass: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var BaseClass: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var SubVendorID: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var SubSystemID: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
}

class HVSOCKET_ADDRESS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    val SystemId: GUID get() = memberAt(0L)
    val VirtualMachineId: GUID get() = memberAt(16L)
    val SiloId: GUID get() = memberAt(32L)
    var Flags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class MODULE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ProcessImageName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val Image: DOS_IMAGE_INFO get() = memberAt(8L)
}

typealias PAGING_MODE = Int

const val Paging_Invalid: Int = 0

const val Paging_NonPaged: Int = 1

const val Paging_32Bit: Int = 2

const val Paging_Pae: Int = 3

const val Paging_Long: Int = 4

const val Paging_Armv8: Int = 5

typealias REGISTER_ID = Int

const val X64_RegisterRax: Int = 0

const val X64_RegisterRcx: Int = 1

const val X64_RegisterRdx: Int = 2

const val X64_RegisterRbx: Int = 3

const val X64_RegisterRsp: Int = 4

const val X64_RegisterRbp: Int = 5

const val X64_RegisterRsi: Int = 6

const val X64_RegisterRdi: Int = 7

const val X64_RegisterR8: Int = 8

const val X64_RegisterR9: Int = 9

const val X64_RegisterR10: Int = 10

const val X64_RegisterR11: Int = 11

const val X64_RegisterR12: Int = 12

const val X64_RegisterR13: Int = 13

const val X64_RegisterR14: Int = 14

const val X64_RegisterR15: Int = 15

const val X64_RegisterRip: Int = 16

const val X64_RegisterRFlags: Int = 17

const val X64_RegisterXmm0: Int = 18

const val X64_RegisterXmm1: Int = 19

const val X64_RegisterXmm2: Int = 20

const val X64_RegisterXmm3: Int = 21

const val X64_RegisterXmm4: Int = 22

const val X64_RegisterXmm5: Int = 23

const val X64_RegisterXmm6: Int = 24

const val X64_RegisterXmm7: Int = 25

const val X64_RegisterXmm8: Int = 26

const val X64_RegisterXmm9: Int = 27

const val X64_RegisterXmm10: Int = 28

const val X64_RegisterXmm11: Int = 29

const val X64_RegisterXmm12: Int = 30

const val X64_RegisterXmm13: Int = 31

const val X64_RegisterXmm14: Int = 32

const val X64_RegisterXmm15: Int = 33

const val X64_RegisterFpMmx0: Int = 34

const val X64_RegisterFpMmx1: Int = 35

const val X64_RegisterFpMmx2: Int = 36

const val X64_RegisterFpMmx3: Int = 37

const val X64_RegisterFpMmx4: Int = 38

const val X64_RegisterFpMmx5: Int = 39

const val X64_RegisterFpMmx6: Int = 40

const val X64_RegisterFpMmx7: Int = 41

const val X64_RegisterFpControlStatus: Int = 42

const val X64_RegisterXmmControlStatus: Int = 43

const val X64_RegisterCr0: Int = 44

const val X64_RegisterCr2: Int = 45

const val X64_RegisterCr3: Int = 46

const val X64_RegisterCr4: Int = 47

const val X64_RegisterCr8: Int = 48

const val X64_RegisterEfer: Int = 49

const val X64_RegisterDr0: Int = 50

const val X64_RegisterDr1: Int = 51

const val X64_RegisterDr2: Int = 52

const val X64_RegisterDr3: Int = 53

const val X64_RegisterDr6: Int = 54

const val X64_RegisterDr7: Int = 55

const val X64_RegisterEs: Int = 56

const val X64_RegisterCs: Int = 57

const val X64_RegisterSs: Int = 58

const val X64_RegisterDs: Int = 59

const val X64_RegisterFs: Int = 60

const val X64_RegisterGs: Int = 61

const val X64_RegisterLdtr: Int = 62

const val X64_RegisterTr: Int = 63

const val X64_RegisterIdtr: Int = 64

const val X64_RegisterGdtr: Int = 65

const val X64_RegisterMax: Int = 66

const val ARM64_RegisterX0: Int = 67

const val ARM64_RegisterX1: Int = 68

const val ARM64_RegisterX2: Int = 69

const val ARM64_RegisterX3: Int = 70

const val ARM64_RegisterX4: Int = 71

const val ARM64_RegisterX5: Int = 72

const val ARM64_RegisterX6: Int = 73

const val ARM64_RegisterX7: Int = 74

const val ARM64_RegisterX8: Int = 75

const val ARM64_RegisterX9: Int = 76

const val ARM64_RegisterX10: Int = 77

const val ARM64_RegisterX11: Int = 78

const val ARM64_RegisterX12: Int = 79

const val ARM64_RegisterX13: Int = 80

const val ARM64_RegisterX14: Int = 81

const val ARM64_RegisterX15: Int = 82

const val ARM64_RegisterX16: Int = 83

const val ARM64_RegisterX17: Int = 84

const val ARM64_RegisterX18: Int = 85

const val ARM64_RegisterX19: Int = 86

const val ARM64_RegisterX20: Int = 87

const val ARM64_RegisterX21: Int = 88

const val ARM64_RegisterX22: Int = 89

const val ARM64_RegisterX23: Int = 90

const val ARM64_RegisterX24: Int = 91

const val ARM64_RegisterX25: Int = 92

const val ARM64_RegisterX26: Int = 93

const val ARM64_RegisterX27: Int = 94

const val ARM64_RegisterX28: Int = 95

const val ARM64_RegisterXFp: Int = 96

const val ARM64_RegisterXLr: Int = 97

const val ARM64_RegisterPc: Int = 98

const val ARM64_RegisterSpEl0: Int = 99

const val ARM64_RegisterSpEl1: Int = 100

const val ARM64_RegisterCpsr: Int = 101

const val ARM64_RegisterQ0: Int = 102

const val ARM64_RegisterQ1: Int = 103

const val ARM64_RegisterQ2: Int = 104

const val ARM64_RegisterQ3: Int = 105

const val ARM64_RegisterQ4: Int = 106

const val ARM64_RegisterQ5: Int = 107

const val ARM64_RegisterQ6: Int = 108

const val ARM64_RegisterQ7: Int = 109

const val ARM64_RegisterQ8: Int = 110

const val ARM64_RegisterQ9: Int = 111

const val ARM64_RegisterQ10: Int = 112

const val ARM64_RegisterQ11: Int = 113

const val ARM64_RegisterQ12: Int = 114

const val ARM64_RegisterQ13: Int = 115

const val ARM64_RegisterQ14: Int = 116

const val ARM64_RegisterQ15: Int = 117

const val ARM64_RegisterQ16: Int = 118

const val ARM64_RegisterQ17: Int = 119

const val ARM64_RegisterQ18: Int = 120

const val ARM64_RegisterQ19: Int = 121

const val ARM64_RegisterQ20: Int = 122

const val ARM64_RegisterQ21: Int = 123

const val ARM64_RegisterQ22: Int = 124

const val ARM64_RegisterQ23: Int = 125

const val ARM64_RegisterQ24: Int = 126

const val ARM64_RegisterQ25: Int = 127

const val ARM64_RegisterQ26: Int = 128

const val ARM64_RegisterQ27: Int = 129

const val ARM64_RegisterQ28: Int = 130

const val ARM64_RegisterQ29: Int = 131

const val ARM64_RegisterQ30: Int = 132

const val ARM64_RegisterQ31: Int = 133

const val ARM64_RegisterFpStatus: Int = 134

const val ARM64_RegisterFpControl: Int = 135

const val ARM64_RegisterEsrEl1: Int = 136

const val ARM64_RegisterSpsrEl1: Int = 137

const val ARM64_RegisterFarEl1: Int = 138

const val ARM64_RegisterParEl1: Int = 139

const val ARM64_RegisterElrEl1: Int = 140

const val ARM64_RegisterTtbr0El1: Int = 141

const val ARM64_RegisterTtbr1El1: Int = 142

const val ARM64_RegisterVbarEl1: Int = 143

const val ARM64_RegisterSctlrEl1: Int = 144

const val ARM64_RegisterActlrEl1: Int = 145

const val ARM64_RegisterTcrEl1: Int = 146

const val ARM64_RegisterMairEl1: Int = 147

const val ARM64_RegisterAmairEl1: Int = 148

const val ARM64_RegisterTpidrEl0: Int = 149

const val ARM64_RegisterTpidrroEl0: Int = 150

const val ARM64_RegisterTpidrEl1: Int = 151

const val ARM64_RegisterContextIdrEl1: Int = 152

const val ARM64_RegisterCpacrEl1: Int = 153

const val ARM64_RegisterCsselrEl1: Int = 154

const val ARM64_RegisterCntkctlEl1: Int = 155

const val ARM64_RegisterCntvCvalEl0: Int = 156

const val ARM64_RegisterCntvCtlEl0: Int = 157

const val ARM64_RegisterMax: Int = 158

class SOCKADDR_HV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var Family: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val VmId: GUID get() = memberAt(4L)
    val ServiceId: GUID get() = memberAt(20L)
}

typealias VIRTUAL_PROCESSOR_ARCH = Int

const val Arch_Unknown: Int = 0

const val Arch_x86: Int = 1

const val Arch_x64: Int = 2

const val Arch_Armv8: Int = 3

class VIRTUAL_PROCESSOR_REGISTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Reg128_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var Low64: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var High64: ULong
            get() = memberAt<ULongVar>(8L).value
            set(value) {
                memberAt<ULongVar>(8L).value = value
            }
    }

    class _X64_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        class _Segment_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(2, 2)

                class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                    companion object : CStructVar.Type(2, 2)

                    var _bitfield: UShort
                        get() = memberAt<UShortVar>(0L).value
                        set(value) {
                            memberAt<UShortVar>(0L).value = value
                        }
                }

                var Attributes: UShort
                    get() = memberAt<UShortVar>(0L).value
                    set(value) {
                        memberAt<UShortVar>(0L).value = value
                    }
                val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
            }

            var Base: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
            var Limit: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var Selector: UShort
                get() = memberAt<UShortVar>(12L).value
                set(value) {
                    memberAt<UShortVar>(12L).value = value
                }
            val Anonymous: _Anonymous_e__Union get() = memberAt(14L)
        }

        class _Table_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var Limit: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var Base: ULong
                get() = memberAt<ULongVar>(8L).value
                set(value) {
                    memberAt<ULongVar>(8L).value = value
                }
        }

        class _FpControlStatus_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(8, 8)

                class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                    companion object : CStructVar.Type(8, 4)

                    var LastFpEip: UInt
                        get() = memberAt<UIntVar>(0L).value
                        set(value) {
                            memberAt<UIntVar>(0L).value = value
                        }
                    var LastFpCs: UShort
                        get() = memberAt<UShortVar>(4L).value
                        set(value) {
                            memberAt<UShortVar>(4L).value = value
                        }
                }

                var LastFpRip: ULong
                    get() = memberAt<ULongVar>(0L).value
                    set(value) {
                        memberAt<ULongVar>(0L).value = value
                    }
                val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
            }

            var FpControl: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var FpStatus: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
            var FpTag: UByte
                get() = memberAt<UByteVar>(4L).value
                set(value) {
                    memberAt<UByteVar>(4L).value = value
                }
            var Reserved: UByte
                get() = memberAt<UByteVar>(5L).value
                set(value) {
                    memberAt<UByteVar>(5L).value = value
                }
            var LastFpOp: UShort
                get() = memberAt<UShortVar>(6L).value
                set(value) {
                    memberAt<UShortVar>(6L).value = value
                }
            val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
        }

        class _XmmControlStatus_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(8, 8)

                class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                    companion object : CStructVar.Type(8, 4)

                    var LastFpDp: UInt
                        get() = memberAt<UIntVar>(0L).value
                        set(value) {
                            memberAt<UIntVar>(0L).value = value
                        }
                    var LastFpDs: UShort
                        get() = memberAt<UShortVar>(4L).value
                        set(value) {
                            memberAt<UShortVar>(4L).value = value
                        }
                }

                var LastFpRdp: ULong
                    get() = memberAt<ULongVar>(0L).value
                    set(value) {
                        memberAt<ULongVar>(0L).value = value
                    }
                val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
            }

            val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
            var XmmStatusControl: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var XmmStatusControlMask: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
        }

        val Segment: _Segment_e__Struct get() = memberAt(0L)
        val Table: _Table_e__Struct get() = memberAt(0L)
        val FpControlStatus: _FpControlStatus_e__Struct get() = memberAt(0L)
        val XmmControlStatus: _XmmControlStatus_e__Struct get() = memberAt(0L)
    }

    var Reg64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Reg32: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reg16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reg8: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reg128: _Reg128_e__Struct get() = memberAt(0L)
    val X64: _X64_e__Union get() = memberAt(0L)
}

typealias VIRTUAL_PROCESSOR_VENDOR = Int

const val ProcessorVendor_Unknown: Int = 0

const val ProcessorVendor_Amd: Int = 1

const val ProcessorVendor_Intel: Int = 2

const val ProcessorVendor_Hygon: Int = 3

const val ProcessorVendor_Arm: Int = 4

class VM_GENCOUNTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var GenerationCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var GenerationCountHigh: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class WHV_ACCESS_GPA_CONTROLS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        var CacheType: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        val InputVtl: WHV_INPUT_VTL get() = memberAt(4L)
        var Reserved: UByte
            get() = memberAt<UByteVar>(5L).value
            set(value) {
                memberAt<UByteVar>(5L).value = value
            }
        var Reserved1: UShort
            get() = memberAt<UShortVar>(6L).value
            set(value) {
                memberAt<UShortVar>(6L).value = value
            }
    }

    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class WHV_ADVISE_GPA_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Populate: WHV_ADVISE_GPA_RANGE_POPULATE get() = memberAt(0L)
}

typealias WHV_ADVISE_GPA_RANGE_CODE = Int

const val WHvAdviseGpaRangeCodePopulate: Int = 0

const val WHvAdviseGpaRangeCodePin: Int = 1

const val WHvAdviseGpaRangeCodeUnpin: Int = 2

class WHV_ADVISE_GPA_RANGE_POPULATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Flags: WHV_ADVISE_GPA_RANGE_POPULATE_FLAGS get() = memberAt(0L)
    var AccessType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class WHV_ADVISE_GPA_RANGE_POPULATE_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var AsUINT32: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

typealias WHV_ALLOCATE_VPCI_RESOURCE_FLAGS = Int

const val WHvAllocateVpciResourceFlagNone: Int = 0

const val WHvAllocateVpciResourceFlagAllowDirectP2P: Int = 1

class WHV_ARM64_GLOBAL_INTERRUPT_CONTROLLER_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Version: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var GicVersion: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(2L)
    var NumInterrupts: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var GicdCtlrEnableGrp1A: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val Interrupts: CPointer<WHV_ARM64_GLOBAL_INTERRUPT_STATE> get() = arrayMemberAt(16L)
}

class WHV_ARM64_GLOBAL_INTERRUPT_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var TargetMpidr: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var TargetVpIndex: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var InterruptId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ActiveVpIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    val InterruptState: WHV_ARM64_INTERRUPT_STATE get() = memberAt(12L)
}

class WHV_ARM64_HYPERCALL_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    val Header: WHV_INTERCEPT_MESSAGE_HEADER get() = memberAt(0L)
    var Immediate: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var Reserved1: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val X: CPointer<ULongVar> get() = arrayMemberAt(32L)
}

typealias WHV_ARM64_IC_EMULATION_MODE = Int

const val WHvArm64IcEmulationModeNone: Int = 0

const val WHvArm64IcEmulationModeGicV3: Int = 1

class WHV_ARM64_IC_GIC_V3_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var GicdBaseAddress: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var GitsTranslaterBaseAddress: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var GicLpiIntIdBits: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var GicPpiOverflowInterruptFromCntv: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var GicPpiPerformanceMonitorsInterrupt: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val Reserved1: CPointer<UIntVar> get() = arrayMemberAt(32L)
}

class WHV_ARM64_IC_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(56, 8)

        val GicV3Parameters: WHV_ARM64_IC_GIC_V3_PARAMETERS get() = memberAt(0L)
    }

    var EmulationMode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class WHV_ARM64_INTERRUPT_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var GicrIpriorityrConfigured: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var GicrIpriorityrActive: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved1: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class WHV_ARM64_LOCAL_INTERRUPT_CONTROLLER_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(200, 8)

    var Version: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var GicVersion: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(2L)
    var IccIgrpen1El1: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var GicrCtlrEnableLpis: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var IccBpr1El1: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var IccPmrEl1: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var GicrPropbaser: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var GicrPendbaser: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    val IchAp1REl2: CPointer<UIntVar> get() = arrayMemberAt(56L)
    val BankedInterruptState: CPointer<WHV_ARM64_INTERRUPT_STATE> get() = arrayMemberAt(72L)
}

class WHV_ARM64_PENDING_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 8)

        val Reg0: WHV_UINT128 get() = memberAt(0L)
        val Reg1: WHV_UINT128 get() = memberAt(16L)
    }

    class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val EventData: CPointer<UByteVar> get() = arrayMemberAt(1L)
    }

    val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
    val Anonymous2: _Anonymous2_e__Struct get() = memberAt(0L)
    val Exception: WHV_ARM64_PENDING_EXCEPTION_EVENT get() = memberAt(0L)
    val SyntheticException: WHV_ARM64_PENDING_SYNTHETIC_EXCEPTION_EVENT get() = memberAt(0L)
}

typealias WHV_ARM64_PENDING_EVENT_TYPE = Int

const val WHvArm64PendingEventException: Int = 0

const val WHvArm64PendingEventSyntheticException: Int = 1

class WHV_ARM64_PENDING_EXCEPTION_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        var _bitfield: UByte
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
        var Reserved3: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
        var EsrElx: ULong
            get() = memberAt<ULongVar>(8L).value
            set(value) {
                memberAt<ULongVar>(8L).value = value
            }
        var FarElx: ULong
            get() = memberAt<ULongVar>(16L).value
            set(value) {
                memberAt<ULongVar>(16L).value = value
            }
    }

    val AsUINT64: CPointer<ULongVar> get() = arrayMemberAt(0L)
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class WHV_ARM64_PENDING_SYNTHETIC_EXCEPTION_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var _bitfield: UByte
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
        var ExceptionType: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
        var Context: ULong
            get() = memberAt<ULongVar>(8L).value
            set(value) {
                memberAt<ULongVar>(8L).value = value
            }
    }

    val AsUINT64: CPointer<ULongVar> get() = arrayMemberAt(0L)
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class WHV_ARM64_PROCESSOR_FEATURES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class WHV_ARM64_PROCESSOR_FEATURES1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class WHV_ARM64_RESET_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Header: WHV_INTERCEPT_MESSAGE_HEADER get() = memberAt(0L)
    var ResetType: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

typealias WHV_ARM64_RESET_TYPE = Int

const val WHvArm64ResetTypePowerOff: Int = 0

const val WHvArm64ResetTypeReboot: Int = 1

typealias WHV_ARM64_SYNTHETIC_EXCEPTION_TYPE = Int

const val WHvArm64SyntheticExceptionTypeSmc: Int = 0

const val WHvArm64SyntheticExceptionTypeSecure: Int = 1

const val WHvArm64SyntheticExceptionTypeCrashdump: Int = 2

const val WHvArm64SyntheticExceptionTypeVirtualizationFault: Int = 3

const val WHvArm64SyntheticExceptionTypeMax: Int = 64

class WHV_ARM64_VP_STATE_SME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Version: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var RegisterDataOffset: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var StreamingVectorLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Reserved0: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class WHV_ARM64_VP_STATE_SVE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Version: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var RegisterDataOffset: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var VectorLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Reserved0: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias WHV_CACHE_TYPE = Int

const val WHvCacheTypeUncached: Int = 0

const val WHvCacheTypeWriteCombining: Int = 1

const val WHvCacheTypeWriteThrough: Int = 4

const val WHvCacheTypeWriteProtected: Int = 5

const val WHvCacheTypeWriteBack: Int = 6

class WHV_CAPABILITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var HypervisorPresent: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Features: WHV_CAPABILITY_FEATURES get() = memberAt(0L)
    val ExtendedVmExits: WHV_EXTENDED_VM_EXITS get() = memberAt(0L)
    var ProcessorVendor: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val ProcessorFeatures: WHV_X64_PROCESSOR_FEATURES get() = memberAt(0L)
    val SyntheticProcessorFeaturesBanks: WHV_SYNTHETIC_PROCESSOR_FEATURES_BANKS get() = memberAt(0L)
    var ProcessorClFlushSize: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ProcessorClockFrequency: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val ProcessorFeaturesBanks: WHV_PROCESSOR_FEATURES_BANKS get() = memberAt(0L)
    val GpaRangePopulateFlags: WHV_ADVISE_GPA_RANGE_POPULATE_FLAGS get() = memberAt(0L)
    val ProcessorFrequencyCap: WHV_CAPABILITY_PROCESSOR_FREQUENCY_CAP get() = memberAt(0L)
    val SchedulerFeatures: WHV_SCHEDULER_FEATURES get() = memberAt(0L)
    var PhysicalAddressWidth: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NestedFeatureRegister: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val ProcessorXsaveFeatures: WHV_PROCESSOR_XSAVE_FEATURES get() = memberAt(0L)
    var InterruptClockFrequency: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val ProcessorPerfmonFeatures: WHV_PROCESSOR_PERFMON_FEATURES get() = memberAt(0L)
    val X64MsrExitBitmap: WHV_X64_MSR_EXIT_BITMAP get() = memberAt(0L)
    var ExceptionExitBitmap: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

typealias WHV_CAPABILITY_CODE = Int

const val WHvCapabilityCodeHypervisorPresent: Int = 0

const val WHvCapabilityCodeFeatures: Int = 1

const val WHvCapabilityCodeExtendedVmExits: Int = 2

const val WHvCapabilityCodeExceptionExitBitmap: Int = 3

const val WHvCapabilityCodeX64MsrExitBitmap: Int = 4

const val WHvCapabilityCodeGpaRangePopulateFlags: Int = 5

const val WHvCapabilityCodeSchedulerFeatures: Int = 6

const val WHvCapabilityCodeProcessorVendor: Int = 4096

const val WHvCapabilityCodeProcessorFeatures: Int = 4097

const val WHvCapabilityCodeProcessorClFlushSize: Int = 4098

const val WHvCapabilityCodeProcessorXsaveFeatures: Int = 4099

const val WHvCapabilityCodeProcessorClockFrequency: Int = 4100

const val WHvCapabilityCodeInterruptClockFrequency: Int = 4101

const val WHvCapabilityCodeProcessorFeaturesBanks: Int = 4102

const val WHvCapabilityCodeProcessorFrequencyCap: Int = 4103

const val WHvCapabilityCodeSyntheticProcessorFeaturesBanks: Int = 4104

const val WHvCapabilityCodeProcessorPerfmonFeatures: Int = 4105

const val WHvCapabilityCodePhysicalAddressWidth: Int = 4106

const val WHvCapabilityCodeVmxBasic: Int = 8192

const val WHvCapabilityCodeVmxPinbasedCtls: Int = 8193

const val WHvCapabilityCodeVmxProcbasedCtls: Int = 8194

const val WHvCapabilityCodeVmxExitCtls: Int = 8195

const val WHvCapabilityCodeVmxEntryCtls: Int = 8196

const val WHvCapabilityCodeVmxMisc: Int = 8197

const val WHvCapabilityCodeVmxCr0Fixed0: Int = 8198

const val WHvCapabilityCodeVmxCr0Fixed1: Int = 8199

const val WHvCapabilityCodeVmxCr4Fixed0: Int = 8200

const val WHvCapabilityCodeVmxCr4Fixed1: Int = 8201

const val WHvCapabilityCodeVmxVmcsEnum: Int = 8202

const val WHvCapabilityCodeVmxProcbasedCtls2: Int = 8203

const val WHvCapabilityCodeVmxEptVpidCap: Int = 8204

const val WHvCapabilityCodeVmxTruePinbasedCtls: Int = 8205

const val WHvCapabilityCodeVmxTrueProcbasedCtls: Int = 8206

const val WHvCapabilityCodeVmxTrueExitCtls: Int = 8207

const val WHvCapabilityCodeVmxTrueEntryCtls: Int = 8208

class WHV_CAPABILITY_FEATURES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class WHV_CAPABILITY_PROCESSOR_FREQUENCY_CAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var HighestFrequencyMhz: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NominalFrequencyMhz: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var LowestFrequencyMhz: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var FrequencyStepMhz: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class WHV_CPUID_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Eax: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Ebx: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Ecx: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Edx: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias WHV_CREATE_VPCI_DEVICE_FLAGS = Int

const val WHvCreateVpciDeviceFlagNone: Int = 0

const val WHvCreateVpciDeviceFlagPhysicallyBacked: Int = 1

const val WHvCreateVpciDeviceFlagUseLogicalInterrupts: Int = 2

class WHV_DELIVERABILITY_NOTIFICATIONS_REGISTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class WHV_DISABLE_PARTITION_VTL_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var AsUINT8: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class WHV_DISABLE_VP_VTL_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var AsUINT8: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class WHV_DOORBELL_MATCH_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var GuestAddress: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Value: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var _bitfield: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class WHV_EMULATOR_CALLBACKS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var WHvEmulatorIoPortCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var WHvEmulatorMemoryCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var WHvEmulatorGetVirtualProcessorRegisters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var WHvEmulatorSetVirtualProcessorRegisters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var WHvEmulatorTranslateGvaPage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class WHV_EMULATOR_IO_ACCESS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Direction: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Port: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var AccessSize: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Data: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class WHV_EMULATOR_MEMORY_ACCESS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var GpaAddress: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Direction: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var AccessSize: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(10L)
}

class WHV_EMULATOR_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUINT32: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WHV_ENABLE_PARTITION_VTL_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var AsUINT8: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

typealias WHV_EXCEPTION_TYPE = Int

const val WHvX64ExceptionTypeDivideErrorFault: Int = 0

const val WHvX64ExceptionTypeDebugTrapOrFault: Int = 1

const val WHvX64ExceptionTypeBreakpointTrap: Int = 3

const val WHvX64ExceptionTypeOverflowTrap: Int = 4

const val WHvX64ExceptionTypeBoundRangeFault: Int = 5

const val WHvX64ExceptionTypeInvalidOpcodeFault: Int = 6

const val WHvX64ExceptionTypeDeviceNotAvailableFault: Int = 7

const val WHvX64ExceptionTypeDoubleFaultAbort: Int = 8

const val WHvX64ExceptionTypeInvalidTaskStateSegmentFault: Int = 10

const val WHvX64ExceptionTypeSegmentNotPresentFault: Int = 11

const val WHvX64ExceptionTypeStackFault: Int = 12

const val WHvX64ExceptionTypeGeneralProtectionFault: Int = 13

const val WHvX64ExceptionTypePageFault: Int = 14

const val WHvX64ExceptionTypeFloatingPointErrorFault: Int = 16

const val WHvX64ExceptionTypeAlignmentCheckFault: Int = 17

const val WHvX64ExceptionTypeMachineCheckAbort: Int = 18

const val WHvX64ExceptionTypeSimdFloatingPointFault: Int = 19

const val WHvX64ExceptionTypeControlProtectionFault: Int = 21

class WHV_EXTENDED_VM_EXITS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class WHV_INITIAL_VP_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(224, 8)

    var Rip: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Rsp: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Rflags: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val Cs: WHV_X64_SEGMENT_REGISTER get() = memberAt(24L)
    val Ds: WHV_X64_SEGMENT_REGISTER get() = memberAt(40L)
    val Es: WHV_X64_SEGMENT_REGISTER get() = memberAt(56L)
    val Fs: WHV_X64_SEGMENT_REGISTER get() = memberAt(72L)
    val Gs: WHV_X64_SEGMENT_REGISTER get() = memberAt(88L)
    val Ss: WHV_X64_SEGMENT_REGISTER get() = memberAt(104L)
    val Tr: WHV_X64_SEGMENT_REGISTER get() = memberAt(120L)
    val Ldtr: WHV_X64_SEGMENT_REGISTER get() = memberAt(136L)
    val Idtr: WHV_X64_TABLE_REGISTER get() = memberAt(152L)
    val Gdtr: WHV_X64_TABLE_REGISTER get() = memberAt(168L)
    var Efer: ULong
        get() = memberAt<ULongVar>(184L).value
        set(value) {
            memberAt<ULongVar>(184L).value = value
        }
    var Cr0: ULong
        get() = memberAt<ULongVar>(192L).value
        set(value) {
            memberAt<ULongVar>(192L).value = value
        }
    var Cr3: ULong
        get() = memberAt<ULongVar>(200L).value
        set(value) {
            memberAt<ULongVar>(200L).value = value
        }
    var Cr4: ULong
        get() = memberAt<ULongVar>(208L).value
        set(value) {
            memberAt<ULongVar>(208L).value = value
        }
    var MsrCrPat: ULong
        get() = memberAt<ULongVar>(216L).value
        set(value) {
            memberAt<ULongVar>(216L).value = value
        }
}

class WHV_INPUT_VTL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var AsUINT8: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class WHV_INTERCEPT_MESSAGE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var VpIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InstructionLength: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var InterceptAccessType: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    val ExecutionState: WHV_VP_EXECUTION_STATE get() = memberAt(6L)
    var Pc: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Cpsr: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class WHV_INTERNAL_ACTIVITY_REGISTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class WHV_INTERRUPT_CONTROL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var _bitfield: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Destination: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Vector: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class WHV_INTERRUPT_CONTROL2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        var InterruptType: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var _bitfield: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
    }

    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

typealias WHV_INTERRUPT_DESTINATION_MODE = Int

const val WHvX64InterruptDestinationModePhysical: Int = 0

const val WHvX64InterruptDestinationModeLogical: Int = 1

typealias WHV_INTERRUPT_TRIGGER_MODE = Int

const val WHvX64InterruptTriggerModeEdge: Int = 0

const val WHvX64InterruptTriggerModeLevel: Int = 1

typealias WHV_INTERRUPT_TYPE = Int

const val WHvX64InterruptTypeFixed: Int = 0

const val WHvX64InterruptTypeLowestPriority: Int = 1

const val WHvX64InterruptTypeNmi: Int = 4

const val WHvX64InterruptTypeInit: Int = 5

const val WHvX64InterruptTypeSipi: Int = 6

const val WHvX64InterruptTypeLocalInt1: Int = 9

class WHV_INVALID_VP_REGISTER_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var VpIndex: UInt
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

typealias WHV_MAP_GPA_RANGE_FLAGS = Int

const val WHvMapGpaRangeFlagNone: Int = 0

const val WHvMapGpaRangeFlagRead: Int = 1

const val WHvMapGpaRangeFlagWrite: Int = 2

const val WHvMapGpaRangeFlagExecute: Int = 4

const val WHvMapGpaRangeFlagTrackDirtyPages: Int = 8

class WHV_MEMORY_ACCESS_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var InstructionByteCount: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(1L)
    val InstructionBytes: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val AccessInfo: WHV_MEMORY_ACCESS_INFO get() = memberAt(20L)
    var Gpa: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var Gva: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

class WHV_MEMORY_ACCESS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUINT32: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias WHV_MEMORY_ACCESS_TYPE = Int

const val WHvMemoryAccessRead: Int = 0

const val WHvMemoryAccessWrite: Int = 1

const val WHvMemoryAccessExecute: Int = 2

class WHV_MEMORY_RANGE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var GuestAddress: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var SizeInBytes: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias WHV_MSR_ACTION = Int

const val WHvMsrActionArchitectureDefault: Int = 0

const val WHvMsrActionIgnoreWriteReadZero: Int = 1

const val WHvMsrActionExit: Int = 2

class WHV_MSR_ACTION_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Index: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ReadAction: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var WriteAction: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class WHV_NESTED_ENLIGHTENMENTS_CONTROL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Features_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var AsUINT32: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    class _HypercallControls_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var AsUINT32: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Features: _Features_e__Union get() = memberAt(0L)
    val HypercallControls: _HypercallControls_e__Union get() = memberAt(4L)
}

typealias WHV_NESTED_STATE_TYPE = Int

const val WHvNestedStateTypeVmx: Int = 0

const val WHvNestedStateTypeSvm: Int = 1

class WHV_NOTIFICATION_PORT_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        class _Event_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var ConnectionId: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Doorbell: WHV_DOORBELL_MATCH_DATA get() = memberAt(0L)
        val Event: _Event_e__Struct get() = memberAt(0L)
    }

    var NotificationPortType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Reserved1: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var ConnectionVtl: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias WHV_NOTIFICATION_PORT_PROPERTY_CODE = Int

const val WHvNotificationPortPropertyPreferredTargetVp: Int = 1

const val WHvNotificationPortPropertyPreferredTargetDuration: Int = 5

typealias WHV_NOTIFICATION_PORT_TYPE = Int

const val WHvNotificationPortTypeEvent: Int = 2

const val WHvNotificationPortTypeDoorbell: Int = 4

typealias WHV_PARTITION_COUNTER_SET = Int

const val WHvPartitionCounterSetMemory: Int = 0

typealias WHV_PARTITION_HANDLE = Long

class WHV_PARTITION_MEMORY_COUNTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Mapped4KPageCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Mapped2MPageCount: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Mapped1GPageCount: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class WHV_PARTITION_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val ExtendedVmExits: WHV_EXTENDED_VM_EXITS get() = memberAt(0L)
    val ProcessorFeatures: WHV_X64_PROCESSOR_FEATURES get() = memberAt(0L)
    val SyntheticProcessorFeaturesBanks: WHV_SYNTHETIC_PROCESSOR_FEATURES_BANKS get() = memberAt(0L)
    var ProcessorClFlushSize: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ProcessorCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SeparateSecurityDomain: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var NestedVirtualization: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ProcessorClockFrequency: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val ProcessorFeaturesBanks: WHV_PROCESSOR_FEATURES_BANKS get() = memberAt(0L)
    var ReferenceTime: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var PrimaryNumaNode: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var CpuReserve: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CpuCap: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CpuWeight: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CpuGroupId: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ProcessorFrequencyCap: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var AllowDeviceAssignment: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var DisableSmt: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var PhysicalAddressWidth: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ProcessorXsaveFeatures: WHV_PROCESSOR_XSAVE_FEATURES get() = memberAt(0L)
    val CpuidExitList: CPointer<UIntVar> get() = arrayMemberAt(0L)
    var ExceptionExitBitmap: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ApicRemoteRead: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val X64MsrExitBitmap: WHV_X64_MSR_EXIT_BITMAP get() = memberAt(0L)
    val ProcessorPerfmonFeatures: WHV_PROCESSOR_PERFMON_FEATURES get() = memberAt(0L)
    var InterruptClockFrequency: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val CpuidResultList: CPointer<WHV_X64_CPUID_RESULT> get() = arrayMemberAt(0L)
    val CpuidResultList2: CPointer<WHV_X64_CPUID_RESULT2> get() = arrayMemberAt(0L)
    val MsrActionList: CPointer<WHV_MSR_ACTION_ENTRY> get() = arrayMemberAt(0L)
    var UnimplementedMsrAction: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var LocalApicEmulationMode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias WHV_PARTITION_PROPERTY_CODE = Int

const val WHvPartitionPropertyCodeExtendedVmExits: Int = 1

const val WHvPartitionPropertyCodeExceptionExitBitmap: Int = 2

const val WHvPartitionPropertyCodeSeparateSecurityDomain: Int = 3

const val WHvPartitionPropertyCodeNestedVirtualization: Int = 4

const val WHvPartitionPropertyCodeX64MsrExitBitmap: Int = 5

const val WHvPartitionPropertyCodePrimaryNumaNode: Int = 6

const val WHvPartitionPropertyCodeCpuReserve: Int = 7

const val WHvPartitionPropertyCodeCpuCap: Int = 8

const val WHvPartitionPropertyCodeCpuWeight: Int = 9

const val WHvPartitionPropertyCodeCpuGroupId: Int = 10

const val WHvPartitionPropertyCodeProcessorFrequencyCap: Int = 11

const val WHvPartitionPropertyCodeAllowDeviceAssignment: Int = 12

const val WHvPartitionPropertyCodeDisableSmt: Int = 13

const val WHvPartitionPropertyCodeProcessorFeatures: Int = 4097

const val WHvPartitionPropertyCodeProcessorClFlushSize: Int = 4098

const val WHvPartitionPropertyCodeCpuidExitList: Int = 4099

const val WHvPartitionPropertyCodeCpuidResultList: Int = 4100

const val WHvPartitionPropertyCodeLocalApicEmulationMode: Int = 4101

const val WHvPartitionPropertyCodeProcessorXsaveFeatures: Int = 4102

const val WHvPartitionPropertyCodeProcessorClockFrequency: Int = 4103

const val WHvPartitionPropertyCodeInterruptClockFrequency: Int = 4104

const val WHvPartitionPropertyCodeApicRemoteReadSupport: Int = 4105

const val WHvPartitionPropertyCodeProcessorFeaturesBanks: Int = 4106

const val WHvPartitionPropertyCodeReferenceTime: Int = 4107

const val WHvPartitionPropertyCodeSyntheticProcessorFeaturesBanks: Int = 4108

const val WHvPartitionPropertyCodeCpuidResultList2: Int = 4109

const val WHvPartitionPropertyCodeProcessorPerfmonFeatures: Int = 4110

const val WHvPartitionPropertyCodeMsrActionList: Int = 4111

const val WHvPartitionPropertyCodeUnimplementedMsrAction: Int = 4112

const val WHvPartitionPropertyCodePhysicalAddressWidth: Int = 4113

const val WHvPartitionPropertyCodeProcessorCount: Int = 8191

class WHV_PROCESSOR_APIC_COUNTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var MmioAccessCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var EoiAccessCount: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var TprAccessCount: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var SentIpiCount: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var SelfIpiCount: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

typealias WHV_PROCESSOR_COUNTER_SET = Int

const val WHvProcessorCounterSetRuntime: Int = 0

const val WHvProcessorCounterSetIntercepts: Int = 1

const val WHvProcessorCounterSetEvents: Int = 2

const val WHvProcessorCounterSetApic: Int = 3

const val WHvProcessorCounterSetSyntheticFeatures: Int = 4

class WHV_PROCESSOR_EVENT_COUNTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var PageFaultCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ExceptionCount: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var InterruptCount: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class WHV_PROCESSOR_FEATURES_BANKS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            val Bank0: WHV_X64_PROCESSOR_FEATURES get() = memberAt(0L)
            val Bank1: WHV_X64_PROCESSOR_FEATURES1 get() = memberAt(8L)
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        val AsUINT64: CPointer<ULongVar> get() = arrayMemberAt(0L)
    }

    var BanksCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved0: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class WHV_PROCESSOR_INTERCEPT_COUNTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Count: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Time100ns: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class WHV_PROCESSOR_INTERCEPT_COUNTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(224, 8)

    val PageInvalidations: WHV_PROCESSOR_INTERCEPT_COUNTER get() = memberAt(0L)
    val ControlRegisterAccesses: WHV_PROCESSOR_INTERCEPT_COUNTER get() = memberAt(16L)
    val IoInstructions: WHV_PROCESSOR_INTERCEPT_COUNTER get() = memberAt(32L)
    val HaltInstructions: WHV_PROCESSOR_INTERCEPT_COUNTER get() = memberAt(48L)
    val CpuidInstructions: WHV_PROCESSOR_INTERCEPT_COUNTER get() = memberAt(64L)
    val MsrAccesses: WHV_PROCESSOR_INTERCEPT_COUNTER get() = memberAt(80L)
    val OtherIntercepts: WHV_PROCESSOR_INTERCEPT_COUNTER get() = memberAt(96L)
    val PendingInterrupts: WHV_PROCESSOR_INTERCEPT_COUNTER get() = memberAt(112L)
    val EmulatedInstructions: WHV_PROCESSOR_INTERCEPT_COUNTER get() = memberAt(128L)
    val DebugRegisterAccesses: WHV_PROCESSOR_INTERCEPT_COUNTER get() = memberAt(144L)
    val PageFaultIntercepts: WHV_PROCESSOR_INTERCEPT_COUNTER get() = memberAt(160L)
    val NestedPageFaultIntercepts: WHV_PROCESSOR_INTERCEPT_COUNTER get() = memberAt(176L)
    val Hypercalls: WHV_PROCESSOR_INTERCEPT_COUNTER get() = memberAt(192L)
    val RdpmcInstructions: WHV_PROCESSOR_INTERCEPT_COUNTER get() = memberAt(208L)
}

class WHV_PROCESSOR_PERFMON_FEATURES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class WHV_PROCESSOR_RUNTIME_COUNTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var TotalRuntime100ns: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var HypervisorRuntime100ns: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class WHV_PROCESSOR_SYNTHETIC_FEATURES_COUNTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var SyntheticInterruptsCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var LongSpinWaitHypercallsCount: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var OtherHypercallsCount: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var SyntheticInterruptHypercallsCount: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var VirtualInterruptHypercallsCount: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var VirtualMmuHypercallsCount: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
}

typealias WHV_PROCESSOR_VENDOR = Int

const val WHvProcessorVendorAmd: Int = 0

const val WHvProcessorVendorIntel: Int = 1

const val WHvProcessorVendorHygon: Int = 2

const val WHvProcessorVendorArm: Int = 16

class WHV_PROCESSOR_XSAVE_FEATURES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class WHV_REGISTER_ACCESS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val SourceValue: WHV_REGISTER_VALUE get() = memberAt(0L)
    var DestinationRegister: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WHV_REGISTER_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val Header: WHV_INTERCEPT_MESSAGE_HEADER get() = memberAt(0L)
    val Anonymous: _Anonymous_e__Struct get() = memberAt(24L)
    var Reserved8: UByte
        get() = memberAt<UByteVar>(25L).value
        set(value) {
            memberAt<UByteVar>(25L).value = value
        }
    var Reserved16: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
    var RegisterName: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    val AccessInfo: WHV_REGISTER_ACCESS_INFO get() = memberAt(32L)
}

typealias WHV_REGISTER_NAME = Int

const val WHvX64RegisterRax: Int = 0

const val WHvX64RegisterRcx: Int = 1

const val WHvX64RegisterRdx: Int = 2

const val WHvX64RegisterRbx: Int = 3

const val WHvX64RegisterRsp: Int = 4

const val WHvX64RegisterRbp: Int = 5

const val WHvX64RegisterRsi: Int = 6

const val WHvX64RegisterRdi: Int = 7

const val WHvX64RegisterR8: Int = 8

const val WHvX64RegisterR9: Int = 9

const val WHvX64RegisterR10: Int = 10

const val WHvX64RegisterR11: Int = 11

const val WHvX64RegisterR12: Int = 12

const val WHvX64RegisterR13: Int = 13

const val WHvX64RegisterR14: Int = 14

const val WHvX64RegisterR15: Int = 15

const val WHvX64RegisterRip: Int = 16

const val WHvX64RegisterRflags: Int = 17

const val WHvX64RegisterEs: Int = 18

const val WHvX64RegisterCs: Int = 19

const val WHvX64RegisterSs: Int = 20

const val WHvX64RegisterDs: Int = 21

const val WHvX64RegisterFs: Int = 22

const val WHvX64RegisterGs: Int = 23

const val WHvX64RegisterLdtr: Int = 24

const val WHvX64RegisterTr: Int = 25

const val WHvX64RegisterIdtr: Int = 26

const val WHvX64RegisterGdtr: Int = 27

const val WHvX64RegisterCr0: Int = 28

const val WHvX64RegisterCr2: Int = 29

const val WHvX64RegisterCr3: Int = 30

const val WHvX64RegisterCr4: Int = 31

const val WHvX64RegisterCr8: Int = 32

const val WHvX64RegisterDr0: Int = 33

const val WHvX64RegisterDr1: Int = 34

const val WHvX64RegisterDr2: Int = 35

const val WHvX64RegisterDr3: Int = 36

const val WHvX64RegisterDr6: Int = 37

const val WHvX64RegisterDr7: Int = 38

const val WHvX64RegisterXCr0: Int = 39

const val WHvX64RegisterVirtualCr0: Int = 40

const val WHvX64RegisterVirtualCr3: Int = 41

const val WHvX64RegisterVirtualCr4: Int = 42

const val WHvX64RegisterVirtualCr8: Int = 43

const val WHvX64RegisterXmm0: Int = 4096

const val WHvX64RegisterXmm1: Int = 4097

const val WHvX64RegisterXmm2: Int = 4098

const val WHvX64RegisterXmm3: Int = 4099

const val WHvX64RegisterXmm4: Int = 4100

const val WHvX64RegisterXmm5: Int = 4101

const val WHvX64RegisterXmm6: Int = 4102

const val WHvX64RegisterXmm7: Int = 4103

const val WHvX64RegisterXmm8: Int = 4104

const val WHvX64RegisterXmm9: Int = 4105

const val WHvX64RegisterXmm10: Int = 4106

const val WHvX64RegisterXmm11: Int = 4107

const val WHvX64RegisterXmm12: Int = 4108

const val WHvX64RegisterXmm13: Int = 4109

const val WHvX64RegisterXmm14: Int = 4110

const val WHvX64RegisterXmm15: Int = 4111

const val WHvX64RegisterFpMmx0: Int = 4112

const val WHvX64RegisterFpMmx1: Int = 4113

const val WHvX64RegisterFpMmx2: Int = 4114

const val WHvX64RegisterFpMmx3: Int = 4115

const val WHvX64RegisterFpMmx4: Int = 4116

const val WHvX64RegisterFpMmx5: Int = 4117

const val WHvX64RegisterFpMmx6: Int = 4118

const val WHvX64RegisterFpMmx7: Int = 4119

const val WHvX64RegisterFpControlStatus: Int = 4120

const val WHvX64RegisterXmmControlStatus: Int = 4121

const val WHvX64RegisterTsc: Int = 8192

const val WHvX64RegisterEfer: Int = 8193

const val WHvX64RegisterKernelGsBase: Int = 8194

const val WHvX64RegisterApicBase: Int = 8195

const val WHvX64RegisterPat: Int = 8196

const val WHvX64RegisterSysenterCs: Int = 8197

const val WHvX64RegisterSysenterEip: Int = 8198

const val WHvX64RegisterSysenterEsp: Int = 8199

const val WHvX64RegisterStar: Int = 8200

const val WHvX64RegisterLstar: Int = 8201

const val WHvX64RegisterCstar: Int = 8202

const val WHvX64RegisterSfmask: Int = 8203

const val WHvX64RegisterInitialApicId: Int = 8204

const val WHvX64RegisterMsrMtrrCap: Int = 8205

const val WHvX64RegisterMsrMtrrDefType: Int = 8206

const val WHvX64RegisterMsrMtrrPhysBase0: Int = 8208

const val WHvX64RegisterMsrMtrrPhysBase1: Int = 8209

const val WHvX64RegisterMsrMtrrPhysBase2: Int = 8210

const val WHvX64RegisterMsrMtrrPhysBase3: Int = 8211

const val WHvX64RegisterMsrMtrrPhysBase4: Int = 8212

const val WHvX64RegisterMsrMtrrPhysBase5: Int = 8213

const val WHvX64RegisterMsrMtrrPhysBase6: Int = 8214

const val WHvX64RegisterMsrMtrrPhysBase7: Int = 8215

const val WHvX64RegisterMsrMtrrPhysBase8: Int = 8216

const val WHvX64RegisterMsrMtrrPhysBase9: Int = 8217

const val WHvX64RegisterMsrMtrrPhysBaseA: Int = 8218

const val WHvX64RegisterMsrMtrrPhysBaseB: Int = 8219

const val WHvX64RegisterMsrMtrrPhysBaseC: Int = 8220

const val WHvX64RegisterMsrMtrrPhysBaseD: Int = 8221

const val WHvX64RegisterMsrMtrrPhysBaseE: Int = 8222

const val WHvX64RegisterMsrMtrrPhysBaseF: Int = 8223

const val WHvX64RegisterMsrMtrrPhysMask0: Int = 8256

const val WHvX64RegisterMsrMtrrPhysMask1: Int = 8257

const val WHvX64RegisterMsrMtrrPhysMask2: Int = 8258

const val WHvX64RegisterMsrMtrrPhysMask3: Int = 8259

const val WHvX64RegisterMsrMtrrPhysMask4: Int = 8260

const val WHvX64RegisterMsrMtrrPhysMask5: Int = 8261

const val WHvX64RegisterMsrMtrrPhysMask6: Int = 8262

const val WHvX64RegisterMsrMtrrPhysMask7: Int = 8263

const val WHvX64RegisterMsrMtrrPhysMask8: Int = 8264

const val WHvX64RegisterMsrMtrrPhysMask9: Int = 8265

const val WHvX64RegisterMsrMtrrPhysMaskA: Int = 8266

const val WHvX64RegisterMsrMtrrPhysMaskB: Int = 8267

const val WHvX64RegisterMsrMtrrPhysMaskC: Int = 8268

const val WHvX64RegisterMsrMtrrPhysMaskD: Int = 8269

const val WHvX64RegisterMsrMtrrPhysMaskE: Int = 8270

const val WHvX64RegisterMsrMtrrPhysMaskF: Int = 8271

const val WHvX64RegisterMsrMtrrFix64k00000: Int = 8304

const val WHvX64RegisterMsrMtrrFix16k80000: Int = 8305

const val WHvX64RegisterMsrMtrrFix16kA0000: Int = 8306

const val WHvX64RegisterMsrMtrrFix4kC0000: Int = 8307

const val WHvX64RegisterMsrMtrrFix4kC8000: Int = 8308

const val WHvX64RegisterMsrMtrrFix4kD0000: Int = 8309

const val WHvX64RegisterMsrMtrrFix4kD8000: Int = 8310

const val WHvX64RegisterMsrMtrrFix4kE0000: Int = 8311

const val WHvX64RegisterMsrMtrrFix4kE8000: Int = 8312

const val WHvX64RegisterMsrMtrrFix4kF0000: Int = 8313

const val WHvX64RegisterMsrMtrrFix4kF8000: Int = 8314

const val WHvX64RegisterTscAux: Int = 8315

const val WHvX64RegisterBndcfgs: Int = 8316

const val WHvX64RegisterMCount: Int = 8318

const val WHvX64RegisterACount: Int = 8319

const val WHvX64RegisterSpecCtrl: Int = 8324

const val WHvX64RegisterPredCmd: Int = 8325

const val WHvX64RegisterTscVirtualOffset: Int = 8327

const val WHvX64RegisterTsxCtrl: Int = 8328

const val WHvX64RegisterXss: Int = 8331

const val WHvX64RegisterUCet: Int = 8332

const val WHvX64RegisterSCet: Int = 8333

const val WHvX64RegisterSsp: Int = 8334

const val WHvX64RegisterPl0Ssp: Int = 8335

const val WHvX64RegisterPl1Ssp: Int = 8336

const val WHvX64RegisterPl2Ssp: Int = 8337

const val WHvX64RegisterPl3Ssp: Int = 8338

const val WHvX64RegisterInterruptSspTableAddr: Int = 8339

const val WHvX64RegisterTscDeadline: Int = 8341

const val WHvX64RegisterTscAdjust: Int = 8342

const val WHvX64RegisterUmwaitControl: Int = 8344

const val WHvX64RegisterXfd: Int = 8345

const val WHvX64RegisterXfdErr: Int = 8346

const val WHvX64RegisterMsrIa32MiscEnable: Int = 8352

const val WHvX64RegisterIa32FeatureControl: Int = 8353

const val WHvX64RegisterIa32VmxBasic: Int = 8354

const val WHvX64RegisterIa32VmxPinbasedCtls: Int = 8355

const val WHvX64RegisterIa32VmxProcbasedCtls: Int = 8356

const val WHvX64RegisterIa32VmxExitCtls: Int = 8357

const val WHvX64RegisterIa32VmxEntryCtls: Int = 8358

const val WHvX64RegisterIa32VmxMisc: Int = 8359

const val WHvX64RegisterIa32VmxCr0Fixed0: Int = 8360

const val WHvX64RegisterIa32VmxCr0Fixed1: Int = 8361

const val WHvX64RegisterIa32VmxCr4Fixed0: Int = 8362

const val WHvX64RegisterIa32VmxCr4Fixed1: Int = 8363

const val WHvX64RegisterIa32VmxVmcsEnum: Int = 8364

const val WHvX64RegisterIa32VmxProcbasedCtls2: Int = 8365

const val WHvX64RegisterIa32VmxEptVpidCap: Int = 8366

const val WHvX64RegisterIa32VmxTruePinbasedCtls: Int = 8367

const val WHvX64RegisterIa32VmxTrueProcbasedCtls: Int = 8368

const val WHvX64RegisterIa32VmxTrueExitCtls: Int = 8369

const val WHvX64RegisterIa32VmxTrueEntryCtls: Int = 8370

const val WHvX64RegisterAmdVmHsavePa: Int = 8371

const val WHvX64RegisterAmdVmCr: Int = 8372

const val WHvX64RegisterApicId: Int = 12290

const val WHvX64RegisterApicVersion: Int = 12291

const val WHvX64RegisterApicTpr: Int = 12296

const val WHvX64RegisterApicPpr: Int = 12298

const val WHvX64RegisterApicEoi: Int = 12299

const val WHvX64RegisterApicLdr: Int = 12301

const val WHvX64RegisterApicSpurious: Int = 12303

const val WHvX64RegisterApicIsr0: Int = 12304

const val WHvX64RegisterApicIsr1: Int = 12305

const val WHvX64RegisterApicIsr2: Int = 12306

const val WHvX64RegisterApicIsr3: Int = 12307

const val WHvX64RegisterApicIsr4: Int = 12308

const val WHvX64RegisterApicIsr5: Int = 12309

const val WHvX64RegisterApicIsr6: Int = 12310

const val WHvX64RegisterApicIsr7: Int = 12311

const val WHvX64RegisterApicTmr0: Int = 12312

const val WHvX64RegisterApicTmr1: Int = 12313

const val WHvX64RegisterApicTmr2: Int = 12314

const val WHvX64RegisterApicTmr3: Int = 12315

const val WHvX64RegisterApicTmr4: Int = 12316

const val WHvX64RegisterApicTmr5: Int = 12317

const val WHvX64RegisterApicTmr6: Int = 12318

const val WHvX64RegisterApicTmr7: Int = 12319

const val WHvX64RegisterApicIrr0: Int = 12320

const val WHvX64RegisterApicIrr1: Int = 12321

const val WHvX64RegisterApicIrr2: Int = 12322

const val WHvX64RegisterApicIrr3: Int = 12323

const val WHvX64RegisterApicIrr4: Int = 12324

const val WHvX64RegisterApicIrr5: Int = 12325

const val WHvX64RegisterApicIrr6: Int = 12326

const val WHvX64RegisterApicIrr7: Int = 12327

const val WHvX64RegisterApicEse: Int = 12328

const val WHvX64RegisterApicIcr: Int = 12336

const val WHvX64RegisterApicLvtTimer: Int = 12338

const val WHvX64RegisterApicLvtThermal: Int = 12339

const val WHvX64RegisterApicLvtPerfmon: Int = 12340

const val WHvX64RegisterApicLvtLint0: Int = 12341

const val WHvX64RegisterApicLvtLint1: Int = 12342

const val WHvX64RegisterApicLvtError: Int = 12343

const val WHvX64RegisterApicInitCount: Int = 12344

const val WHvX64RegisterApicCurrentCount: Int = 12345

const val WHvX64RegisterApicDivide: Int = 12350

const val WHvX64RegisterApicSelfIpi: Int = 12351

const val WHvRegisterSint0: Int = 16384

const val WHvRegisterSint1: Int = 16385

const val WHvRegisterSint2: Int = 16386

const val WHvRegisterSint3: Int = 16387

const val WHvRegisterSint4: Int = 16388

const val WHvRegisterSint5: Int = 16389

const val WHvRegisterSint6: Int = 16390

const val WHvRegisterSint7: Int = 16391

const val WHvRegisterSint8: Int = 16392

const val WHvRegisterSint9: Int = 16393

const val WHvRegisterSint10: Int = 16394

const val WHvRegisterSint11: Int = 16395

const val WHvRegisterSint12: Int = 16396

const val WHvRegisterSint13: Int = 16397

const val WHvRegisterSint14: Int = 16398

const val WHvRegisterSint15: Int = 16399

const val WHvRegisterScontrol: Int = 16400

const val WHvRegisterSversion: Int = 16401

const val WHvRegisterSiefp: Int = 16402

const val WHvRegisterSimp: Int = 16403

const val WHvRegisterEom: Int = 16404

const val WHvRegisterVpRuntime: Int = 20480

const val WHvX64RegisterHypercall: Int = 20481

const val WHvRegisterGuestOsId: Int = 20482

const val WHvRegisterVpAssistPage: Int = 20499

const val WHvRegisterReferenceTsc: Int = 20503

const val WHvRegisterReferenceTscSequence: Int = 20506

const val WHvX64RegisterNestedGuestState: Int = 20560

const val WHvX64RegisterNestedCurrentVmGpa: Int = 20561

const val WHvX64RegisterNestedVmxInvEpt: Int = 20562

const val WHvX64RegisterNestedVmxInvVpid: Int = 20563

const val WHvRegisterPendingInterruption: Int = -2147483648

const val WHvRegisterInterruptState: Int = -2147483647

const val WHvRegisterPendingEvent: Int = -2147483646

const val WHvRegisterPendingEvent1: Int = -2147483645

const val WHvX64RegisterDeliverabilityNotifications: Int = -2147483644

const val WHvRegisterDeliverabilityNotifications: Int = -2147483644

const val WHvRegisterInternalActivityState: Int = -2147483643

const val WHvX64RegisterPendingDebugException: Int = -2147483642

const val WHvRegisterPendingEvent2: Int = -2147483641

const val WHvRegisterPendingEvent3: Int = -2147483640

class WHV_REGISTER_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val Reg128: WHV_UINT128 get() = memberAt(0L)
    var Reg64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Reg32: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reg16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reg8: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val InternalActivity: WHV_INTERNAL_ACTIVITY_REGISTER get() = memberAt(0L)
    val DeliverabilityNotifications: WHV_DELIVERABILITY_NOTIFICATIONS_REGISTER get() = memberAt(0L)
    val Fp: WHV_X64_FP_REGISTER get() = memberAt(0L)
    val FpControlStatus: WHV_X64_FP_CONTROL_STATUS_REGISTER get() = memberAt(0L)
    val XmmControlStatus: WHV_X64_XMM_CONTROL_STATUS_REGISTER get() = memberAt(0L)
    val Segment: WHV_X64_SEGMENT_REGISTER get() = memberAt(0L)
    val Table: WHV_X64_TABLE_REGISTER get() = memberAt(0L)
    val InterruptState: WHV_X64_INTERRUPT_STATE_REGISTER get() = memberAt(0L)
    val PendingInterruption: WHV_X64_PENDING_INTERRUPTION_REGISTER get() = memberAt(0L)
    val ExceptionEvent: WHV_X64_PENDING_EXCEPTION_EVENT get() = memberAt(0L)
    val ExtIntEvent: WHV_X64_PENDING_EXT_INT_EVENT get() = memberAt(0L)
    val PendingDebugException: WHV_X64_PENDING_DEBUG_EXCEPTION get() = memberAt(0L)
    val NestedState: WHV_X64_NESTED_GUEST_STATE get() = memberAt(0L)
    val InvEpt: WHV_X64_NESTED_INVEPT_REGISTER get() = memberAt(0L)
    val InvVpid: WHV_X64_NESTED_INVVPID_REGISTER get() = memberAt(0L)
    val SvmNestedExit0: WHV_X64_PENDING_SVM_NESTED_EXIT_EVENT0 get() = memberAt(0L)
    val SvmNestedExit1: WHV_X64_PENDING_SVM_NESTED_EXIT_EVENT1 get() = memberAt(0L)
    val SvmNestedExit2: WHV_X64_PENDING_SVM_NESTED_EXIT_EVENT2 get() = memberAt(0L)
    val SvmNestedExit3: WHV_X64_PENDING_SVM_NESTED_EXIT_EVENT3 get() = memberAt(0L)
    val VmxNestedExit0: WHV_X64_PENDING_VMX_NESTED_EXIT_EVENT0 get() = memberAt(0L)
    val VmxNestedExit1: WHV_X64_PENDING_VMX_NESTED_EXIT_EVENT1 get() = memberAt(0L)
    val VmxNestedExit2: WHV_X64_PENDING_VMX_NESTED_EXIT_EVENT2 get() = memberAt(0L)
    val VmxNestedExit3: WHV_X64_PENDING_VMX_NESTED_EXIT_EVENT3 get() = memberAt(0L)
}

class WHV_RUN_VP_CANCELED_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var CancelReason: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias WHV_RUN_VP_CANCEL_REASON = Int

const val WHvRunVpCancelReasonUser: Int = 0

class WHV_RUN_VP_EXIT_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(224, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(176, 8)

        val MemoryAccess: WHV_MEMORY_ACCESS_CONTEXT get() = memberAt(0L)
        val CancelReason: WHV_RUN_VP_CANCELED_CONTEXT get() = memberAt(0L)
        val Hypercall: WHV_X64_HYPERCALL_CONTEXT get() = memberAt(0L)
        val SynicSintDeliverable: WHV_SYNIC_SINT_DELIVERABLE_CONTEXT get() = memberAt(0L)
        val IoPortAccess: WHV_X64_IO_PORT_ACCESS_CONTEXT get() = memberAt(0L)
        val MsrAccess: WHV_X64_MSR_ACCESS_CONTEXT get() = memberAt(0L)
        val CpuidAccess: WHV_X64_CPUID_ACCESS_CONTEXT get() = memberAt(0L)
        val VpException: WHV_VP_EXCEPTION_CONTEXT get() = memberAt(0L)
        val InterruptWindow: WHV_X64_INTERRUPTION_DELIVERABLE_CONTEXT get() = memberAt(0L)
        val UnsupportedFeature: WHV_X64_UNSUPPORTED_FEATURE_CONTEXT get() = memberAt(0L)
        val ApicEoi: WHV_X64_APIC_EOI_CONTEXT get() = memberAt(0L)
        val ReadTsc: WHV_X64_RDTSC_CONTEXT get() = memberAt(0L)
        val ApicSmi: WHV_X64_APIC_SMI_CONTEXT get() = memberAt(0L)
        val ApicInitSipi: WHV_X64_APIC_INIT_SIPI_CONTEXT get() = memberAt(0L)
        val ApicWrite: WHV_X64_APIC_WRITE_CONTEXT get() = memberAt(0L)
        val AsUINT64: CPointer<ULongVar> get() = arrayMemberAt(0L)
    }

    var ExitReason: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val VpContext: WHV_X64_VP_EXIT_CONTEXT get() = memberAt(8L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(48L)
}

typealias WHV_RUN_VP_EXIT_REASON = Int

const val WHvRunVpExitReasonNone: Int = 0

const val WHvRunVpExitReasonMemoryAccess: Int = 1

const val WHvRunVpExitReasonX64IoPortAccess: Int = 2

const val WHvRunVpExitReasonUnrecoverableException: Int = 4

const val WHvRunVpExitReasonInvalidVpRegisterValue: Int = 5

const val WHvRunVpExitReasonUnsupportedFeature: Int = 6

const val WHvRunVpExitReasonX64InterruptWindow: Int = 7

const val WHvRunVpExitReasonX64Halt: Int = 8

const val WHvRunVpExitReasonX64ApicEoi: Int = 9

const val WHvRunVpExitReasonSynicSintDeliverable: Int = 10

const val WHvRunVpExitReasonX64MsrAccess: Int = 4096

const val WHvRunVpExitReasonX64Cpuid: Int = 4097

const val WHvRunVpExitReasonException: Int = 4098

const val WHvRunVpExitReasonX64Rdtsc: Int = 4099

const val WHvRunVpExitReasonX64ApicSmiTrap: Int = 4100

const val WHvRunVpExitReasonHypercall: Int = 4101

const val WHvRunVpExitReasonX64ApicInitSipiTrap: Int = 4102

const val WHvRunVpExitReasonX64ApicWriteTrap: Int = 4103

const val WHvRunVpExitReasonCanceled: Int = 8193

class WHV_SCHEDULER_FEATURES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class WHV_SRIOV_RESOURCE_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(412, 4)

    val PnpInstanceId: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val VirtualFunctionId: platform.windows.LUID get() = memberAt(400L)
    var VirtualFunctionIndex: UShort
        get() = memberAt<UShortVar>(408L).value
        set(value) {
            memberAt<UShortVar>(408L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(410L).value
        set(value) {
            memberAt<UShortVar>(410L).value = value
        }
}

class WHV_SVM_NESTED_HOST_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(216, 8)

    var Rip: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Rsp: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Rflags: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var Rax: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val Es: WHV_SVM_VMCB_SELECTOR get() = memberAt(32L)
    val Cs: WHV_SVM_VMCB_SELECTOR get() = memberAt(48L)
    val Ss: WHV_SVM_VMCB_SELECTOR get() = memberAt(64L)
    val Ds: WHV_SVM_VMCB_SELECTOR get() = memberAt(80L)
    val Gdtr: WHV_SVM_VMCB_SELECTOR get() = memberAt(96L)
    val Idtr: WHV_SVM_VMCB_SELECTOR get() = memberAt(112L)
    var Efer: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
    var Cr0: ULong
        get() = memberAt<ULongVar>(136L).value
        set(value) {
            memberAt<ULongVar>(136L).value = value
        }
    var Cr3: ULong
        get() = memberAt<ULongVar>(144L).value
        set(value) {
            memberAt<ULongVar>(144L).value = value
        }
    var Cr4: ULong
        get() = memberAt<ULongVar>(152L).value
        set(value) {
            memberAt<ULongVar>(152L).value = value
        }
    var VirtualTpr: ULong
        get() = memberAt<ULongVar>(160L).value
        set(value) {
            memberAt<ULongVar>(160L).value = value
        }
    val Reserved: CPointer<ULongVar> get() = arrayMemberAt(168L)
}

class WHV_SVM_VMCB_SELECTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var Selector: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Attrib: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Limit: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Base: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class WHV_SYNIC_EVENT_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var VpIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TargetSint: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var TargetVtl: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var FlagNumber: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class WHV_SYNIC_SINT_DELIVERABLE_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var DeliverableSints: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reserved1: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class WHV_SYNTHETIC_PROCESSOR_FEATURES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class WHV_SYNTHETIC_PROCESSOR_FEATURES_BANKS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            val Bank0: WHV_SYNTHETIC_PROCESSOR_FEATURES get() = memberAt(0L)
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        val AsUINT64: CPointer<ULongVar> get() = arrayMemberAt(0L)
    }

    var BanksCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved0: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class WHV_TRANSLATE_GVA_2_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

typealias WHV_TRANSLATE_GVA_FLAGS = Int

const val WHvTranslateGvaFlagNone: Int = 0

const val WHvTranslateGvaFlagValidateRead: Int = 1

const val WHvTranslateGvaFlagValidateWrite: Int = 2

const val WHvTranslateGvaFlagValidateExecute: Int = 4

const val WHvTranslateGvaFlagPrivilegeExempt: Int = 8

const val WHvTranslateGvaFlagSetPageTableBits: Int = 16

const val WHvTranslateGvaFlagEnforceSmap: Int = 256

const val WHvTranslateGvaFlagOverrideSmap: Int = 512

class WHV_TRANSLATE_GVA_RESULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ResultCode: Int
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

typealias WHV_TRANSLATE_GVA_RESULT_CODE = Int

const val WHvTranslateGvaResultSuccess: Int = 0

const val WHvTranslateGvaResultPageNotPresent: Int = 1

const val WHvTranslateGvaResultPrivilegeViolation: Int = 2

const val WHvTranslateGvaResultInvalidPageTableFlags: Int = 3

const val WHvTranslateGvaResultGpaUnmapped: Int = 4

const val WHvTranslateGvaResultGpaNoReadAccess: Int = 5

const val WHvTranslateGvaResultGpaNoWriteAccess: Int = 6

const val WHvTranslateGvaResultGpaIllegalOverlayAccess: Int = 7

const val WHvTranslateGvaResultIntercept: Int = 8

class WHV_TRIGGER_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        class _DeviceInterrupt_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var LogicalDeviceId: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
            var MsiAddress: ULong
                get() = memberAt<ULongVar>(8L).value
                set(value) {
                    memberAt<ULongVar>(8L).value = value
                }
            var MsiData: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var Reserved: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        val Interrupt: WHV_INTERRUPT_CONTROL get() = memberAt(0L)
        val SynicEvent: WHV_SYNIC_EVENT_PARAMETERS get() = memberAt(0L)
        val DeviceInterrupt: _DeviceInterrupt_e__Struct get() = memberAt(0L)
    }

    var TriggerType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias WHV_TRIGGER_TYPE = Int

const val WHvTriggerTypeInterrupt: Int = 0

const val WHvTriggerTypeSynicEvent: Int = 1

const val WHvTriggerTypeDeviceInterrupt: Int = 2

class WHV_UINT128(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var Low64: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var High64: ULong
            get() = memberAt<ULongVar>(8L).value
            set(value) {
                memberAt<ULongVar>(8L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val Dword: CPointer<UIntVar> get() = arrayMemberAt(0L)
}

class WHV_UNRECOVERABLE_EXCEPTION_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val Header: WHV_INTERCEPT_MESSAGE_HEADER get() = memberAt(0L)
}

class WHV_VIRTUAL_PROCESSOR_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var NumaNode: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var Padding: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var PropertyCode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias WHV_VIRTUAL_PROCESSOR_PROPERTY_CODE = Int

const val WHvVirtualProcessorPropertyCodeNumaNode: Int = 0

typealias WHV_VIRTUAL_PROCESSOR_STATE_TYPE = Int

const val WHvVirtualProcessorStateTypeSynicMessagePage: Int = 0

const val WHvVirtualProcessorStateTypeSynicEventFlagPage: Int = 1

const val WHvVirtualProcessorStateTypeSynicTimerState: Int = 2

const val WHvVirtualProcessorStateTypeInterruptControllerState2: Int = 4096

const val WHvVirtualProcessorStateTypeXsaveState: Int = 4097

const val WHvVirtualProcessorStateTypeNestedState: Int = 4098

class WHV_VPCI_DEVICE_NOTIFICATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var Reserved2: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var NotificationType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias WHV_VPCI_DEVICE_NOTIFICATION_TYPE = Int

const val WHvVpciDeviceNotificationUndefined: Int = 0

const val WHvVpciDeviceNotificationMmioRemapping: Int = 1

const val WHvVpciDeviceNotificationSurpriseRemoval: Int = 2

typealias WHV_VPCI_DEVICE_PROPERTY_CODE = Int

const val WHvVpciDevicePropertyCodeUndefined: Int = 0

const val WHvVpciDevicePropertyCodeHardwareIDs: Int = 1

const val WHvVpciDevicePropertyCodeProbedBARs: Int = 2

class WHV_VPCI_DEVICE_REGISTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Location: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var SizeInBytes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var OffsetInBytes: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias WHV_VPCI_DEVICE_REGISTER_SPACE = Int

const val WHvVpciConfigSpace: Int = -1

const val WHvVpciBar0: Int = 0

const val WHvVpciBar1: Int = 1

const val WHvVpciBar2: Int = 2

const val WHvVpciBar3: Int = 3

const val WHvVpciBar4: Int = 4

const val WHvVpciBar5: Int = 5

class WHV_VPCI_HARDWARE_IDS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 2)

    var VendorID: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var DeviceID: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var RevisionID: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var ProgIf: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var SubClass: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var BaseClass: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var SubVendorID: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var SubSystemID: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
}

class WHV_VPCI_INTERRUPT_TARGET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Vector: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ProcessorCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Processors: CPointer<UIntVar> get() = arrayMemberAt(12L)
}

typealias WHV_VPCI_INTERRUPT_TARGET_FLAGS = Int

const val WHvVpciInterruptTargetFlagNone: Int = 0

const val WHvVpciInterruptTargetFlagMulticast: Int = 1

class WHV_VPCI_MMIO_MAPPING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Location: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var SizeInBytes: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var OffsetInBytes: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var VirtualAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias WHV_VPCI_MMIO_RANGE_FLAGS = Int

const val WHvVpciMmioRangeFlagReadAccess: Int = 1

const val WHvVpciMmioRangeFlagWriteAccess: Int = 2

class WHV_VPCI_PROBED_BARS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val Value: CPointer<UIntVar> get() = arrayMemberAt(0L)
}

class WHV_VP_EXCEPTION_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var InstructionByteCount: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(1L)
    val InstructionBytes: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val ExceptionInfo: WHV_VP_EXCEPTION_INFO get() = memberAt(20L)
    var ExceptionType: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(25L)
    var ErrorCode: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ExceptionParameter: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

class WHV_VP_EXCEPTION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUINT32: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WHV_VP_EXECUTION_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var AsUINT16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class WHV_VTL_PERMISSION_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 2)

        val VtlPermissionFrom1: CPointer<UShortVar> get() = arrayMemberAt(0L)
    }

    var AsUINT32: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class WHV_X64_APIC_EOI_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var InterruptVector: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WHV_X64_APIC_INIT_SIPI_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var ApicIcr: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class WHV_X64_APIC_SMI_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var ApicIcr: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class WHV_X64_APIC_WRITE_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var WriteValue: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias WHV_X64_APIC_WRITE_TYPE = Int

const val WHvX64ApicWriteTypeLdr: Int = 208

const val WHvX64ApicWriteTypeDfr: Int = 224

const val WHvX64ApicWriteTypeSvr: Int = 240

const val WHvX64ApicWriteTypeLint0: Int = 848

const val WHvX64ApicWriteTypeLint1: Int = 864

class WHV_X64_CPUID_ACCESS_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Rax: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Rcx: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Rdx: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var Rbx: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var DefaultResultRax: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var DefaultResultRcx: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var DefaultResultRdx: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var DefaultResultRbx: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
}

class WHV_X64_CPUID_RESULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var Function: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(4L)
    var Eax: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Ebx: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Ecx: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Edx: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class WHV_X64_CPUID_RESULT2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var Function: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Index: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var VpIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Flags: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    val Output: WHV_CPUID_OUTPUT get() = memberAt(16L)
    val Mask: WHV_CPUID_OUTPUT get() = memberAt(32L)
}

typealias WHV_X64_CPUID_RESULT2_FLAGS = Int

const val WHvX64CpuidResult2FlagSubleafSpecific: Int = 1

const val WHvX64CpuidResult2FlagVpSpecific: Int = 2

class WHV_X64_FP_CONTROL_STATUS_REGISTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(8, 4)

                var LastFpEip: UInt
                    get() = memberAt<UIntVar>(0L).value
                    set(value) {
                        memberAt<UIntVar>(0L).value = value
                    }
                var LastFpCs: UShort
                    get() = memberAt<UShortVar>(4L).value
                    set(value) {
                        memberAt<UShortVar>(4L).value = value
                    }
                var Reserved2: UShort
                    get() = memberAt<UShortVar>(6L).value
                    set(value) {
                        memberAt<UShortVar>(6L).value = value
                    }
            }

            var LastFpRip: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
            val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        }

        var FpControl: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var FpStatus: UShort
            get() = memberAt<UShortVar>(2L).value
            set(value) {
                memberAt<UShortVar>(2L).value = value
            }
        var FpTag: UByte
            get() = memberAt<UByteVar>(4L).value
            set(value) {
                memberAt<UByteVar>(4L).value = value
            }
        var Reserved: UByte
            get() = memberAt<UByteVar>(5L).value
            set(value) {
                memberAt<UByteVar>(5L).value = value
            }
        var LastFpOp: UShort
            get() = memberAt<UShortVar>(6L).value
            set(value) {
                memberAt<UShortVar>(6L).value = value
            }
        val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val AsUINT128: WHV_UINT128 get() = memberAt(0L)
}

class WHV_X64_FP_REGISTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var Mantissa: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var _bitfield: ULong
            get() = memberAt<ULongVar>(8L).value
            set(value) {
                memberAt<ULongVar>(8L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val AsUINT128: WHV_UINT128 get() = memberAt(0L)
}

class WHV_X64_HYPERCALL_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    var Rax: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Rbx: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Rcx: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var Rdx: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var R8: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var Rsi: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var Rdi: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var Reserved0: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    val XmmRegisters: CPointer<WHV_UINT128> get() = arrayMemberAt(64L)
    val Reserved1: CPointer<ULongVar> get() = arrayMemberAt(160L)
}

class WHV_X64_INTERRUPTION_DELIVERABLE_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var DeliverableType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class WHV_X64_INTERRUPT_STATE_REGISTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class WHV_X64_IO_PORT_ACCESS_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var InstructionByteCount: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(1L)
    val InstructionBytes: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val AccessInfo: WHV_X64_IO_PORT_ACCESS_INFO get() = memberAt(20L)
    var PortNumber: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    val Reserved2: CPointer<UShortVar> get() = arrayMemberAt(26L)
    var Rax: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var Rcx: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var Rsi: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var Rdi: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    val Ds: WHV_X64_SEGMENT_REGISTER get() = memberAt(64L)
    val Es: WHV_X64_SEGMENT_REGISTER get() = memberAt(80L)
}

class WHV_X64_IO_PORT_ACCESS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUINT32: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias WHV_X64_LOCAL_APIC_EMULATION_MODE = Int

const val WHvX64LocalApicEmulationModeNone: Int = 0

const val WHvX64LocalApicEmulationModeXApic: Int = 1

const val WHvX64LocalApicEmulationModeX2Apic: Int = 2

class WHV_X64_MSR_ACCESS_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val AccessInfo: WHV_X64_MSR_ACCESS_INFO get() = memberAt(0L)
    var MsrNumber: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Rax: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Rdx: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class WHV_X64_MSR_ACCESS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUINT32: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WHV_X64_MSR_EXIT_BITMAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class WHV_X64_NESTED_GUEST_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var Reserved1: ULong
            get() = memberAt<ULongVar>(8L).value
            set(value) {
                memberAt<ULongVar>(8L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val AsUINT128: WHV_UINT128 get() = memberAt(0L)
}

class WHV_X64_NESTED_INVEPT_REGISTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var Type: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Reserved: CPointer<UByteVar> get() = arrayMemberAt(1L)
        var Eptp: ULong
            get() = memberAt<ULongVar>(8L).value
            set(value) {
                memberAt<ULongVar>(8L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val AsUINT128: WHV_UINT128 get() = memberAt(0L)
}

class WHV_X64_NESTED_INVVPID_REGISTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var Type: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Reserved: CPointer<UByteVar> get() = arrayMemberAt(1L)
        var Vpid: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
        var LinearAddress: ULong
            get() = memberAt<ULongVar>(8L).value
            set(value) {
                memberAt<ULongVar>(8L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val AsUINT128: WHV_UINT128 get() = memberAt(0L)
}

class WHV_X64_NESTED_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8192, 8)

    val Vmx: WHV_X64_VMX_NESTED_STATE get() = memberAt(0L)
    val Svm: WHV_X64_SVM_NESTED_STATE get() = memberAt(0L)
}

class WHV_X64_PENDING_DEBUG_EXCEPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

typealias WHV_X64_PENDING_EVENT_TYPE = Int

const val WHvX64PendingEventException: Int = 0

const val WHvX64PendingEventExtInt: Int = 5

const val WHvX64PendingEventSvmNestedExit: Int = 7

const val WHvX64PendingEventVmxNestedExit: Int = 8

class WHV_X64_PENDING_EXCEPTION_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ErrorCode: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
        var ExceptionParameter: ULong
            get() = memberAt<ULongVar>(8L).value
            set(value) {
                memberAt<ULongVar>(8L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val AsUINT128: WHV_UINT128 get() = memberAt(0L)
}

class WHV_X64_PENDING_EXT_INT_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var Reserved2: ULong
            get() = memberAt<ULongVar>(8L).value
            set(value) {
                memberAt<ULongVar>(8L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val AsUINT128: WHV_UINT128 get() = memberAt(0L)
}

class WHV_X64_PENDING_INTERRUPTION_REGISTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ErrorCode: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

typealias WHV_X64_PENDING_INTERRUPTION_TYPE = Int

const val WHvX64PendingInterrupt: Int = 0

const val WHvX64PendingNmi: Int = 2

const val WHvX64PendingException: Int = 3

class WHV_X64_PENDING_SVM_NESTED_EXIT_EVENT0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var ExitCode: ULong
            get() = memberAt<ULongVar>(8L).value
            set(value) {
                memberAt<ULongVar>(8L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val AsUINT128: WHV_UINT128 get() = memberAt(0L)
}

class WHV_X64_PENDING_SVM_NESTED_EXIT_EVENT1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var ExitInfo1: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var ExitInfo2: ULong
            get() = memberAt<ULongVar>(8L).value
            set(value) {
                memberAt<ULongVar>(8L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val AsUINT128: WHV_UINT128 get() = memberAt(0L)
}

class WHV_X64_PENDING_SVM_NESTED_EXIT_EVENT2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var NextRip: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var InstructionBytesFetchedCount: UByte
            get() = memberAt<UByteVar>(8L).value
            set(value) {
                memberAt<UByteVar>(8L).value = value
            }
        val InstructionBytes: CPointer<UByteVar> get() = arrayMemberAt(9L)
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val AsUINT128: WHV_UINT128 get() = memberAt(0L)
}

class WHV_X64_PENDING_SVM_NESTED_EXIT_EVENT3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        val InstructionBytes: CPointer<UByteVar> get() = arrayMemberAt(0L)
        var Reserved2: ULong
            get() = memberAt<ULongVar>(8L).value
            set(value) {
                memberAt<ULongVar>(8L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val AsUINT128: WHV_UINT128 get() = memberAt(0L)
}

class WHV_X64_PENDING_VMX_NESTED_EXIT_EVENT0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ExitReason: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
        var ExitQualification: ULong
            get() = memberAt<ULongVar>(8L).value
            set(value) {
                memberAt<ULongVar>(8L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val AsUINT128: WHV_UINT128 get() = memberAt(0L)
}

class WHV_X64_PENDING_VMX_NESTED_EXIT_EVENT1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        var InstructionLength: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var InstructionInfo: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
        var ExitInterruptionInfo: UInt
            get() = memberAt<UIntVar>(8L).value
            set(value) {
                memberAt<UIntVar>(8L).value = value
            }
        var ExitExceptionErrorCode: UInt
            get() = memberAt<UIntVar>(12L).value
            set(value) {
                memberAt<UIntVar>(12L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val AsUINT128: WHV_UINT128 get() = memberAt(0L)
}

class WHV_X64_PENDING_VMX_NESTED_EXIT_EVENT2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var GuestLinearAddress: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var GuestPhysicalAddress: ULong
            get() = memberAt<ULongVar>(8L).value
            set(value) {
                memberAt<ULongVar>(8L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val AsUINT128: WHV_UINT128 get() = memberAt(0L)
}

class WHV_X64_PENDING_VMX_NESTED_EXIT_EVENT3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var MsrData: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val AsUINT128: WHV_UINT128 get() = memberAt(0L)
}

class WHV_X64_PROCESSOR_FEATURES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class WHV_X64_PROCESSOR_FEATURES1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class WHV_X64_RDTSC_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var TscAux: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var VirtualOffset: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Tsc: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ReferenceTime: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val RdtscInfo: WHV_X64_RDTSC_INFO get() = memberAt(32L)
}

class WHV_X64_RDTSC_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class WHV_X64_SEGMENT_REGISTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 2)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var Attributes: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var Base: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Limit: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Selector: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(14L)
}

class WHV_X64_SVM_NESTED_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8192, 8)

    class _Flags_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var Vendor: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Flags: _Flags_e__Struct get() = memberAt(4L)
    val NestedEnlightenmentsControl: WHV_NESTED_ENLIGHTENMENTS_CONTROL get() = memberAt(8L)
    var HostSaveGpa: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var VmControlMsr: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var VirtualTscRatioMsr: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var VmcbGpa: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    val HostState: WHV_SVM_NESTED_HOST_STATE get() = memberAt(48L)
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(264L)
    val VmcbBytes: CPointer<UByteVar> get() = arrayMemberAt(4096L)
}

class WHV_X64_TABLE_REGISTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val Pad: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var Limit: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var Base: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias WHV_X64_UNSUPPORTED_FEATURE_CODE = Int

const val WHvUnsupportedFeatureIntercept: Int = 1

const val WHvUnsupportedFeatureTaskSwitchTss: Int = 2

class WHV_X64_UNSUPPORTED_FEATURE_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var FeatureCode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FeatureParameter: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class WHV_X64_VMX_NESTED_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8192, 8)

    class _Flags_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _VirtualApicRegs_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(80, 4)

        var Tpr: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Ppr: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
        val Isr: CPointer<UIntVar> get() = arrayMemberAt(8L)
        val Irr: CPointer<UIntVar> get() = arrayMemberAt(40L)
        var IcrLow: UInt
            get() = memberAt<UIntVar>(72L).value
            set(value) {
                memberAt<UIntVar>(72L).value = value
            }
        var IcrHigh: UInt
            get() = memberAt<UIntVar>(76L).value
            set(value) {
                memberAt<UIntVar>(76L).value = value
            }
    }

    var Vendor: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Flags: _Flags_e__Struct get() = memberAt(4L)
    val NestedEnlightenmentsControl: WHV_NESTED_ENLIGHTENMENTS_CONTROL get() = memberAt(8L)
    val Pdpt: CPointer<ULongVar> get() = arrayMemberAt(16L)
    var VmxonRegionGpa: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var VmcsGpa: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var CurrentEnlightenedVmcs: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    val VirtualApicRegs: _VirtualApicRegs_e__Struct get() = memberAt(72L)
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(152L)
    val VmcsBytes: CPointer<UByteVar> get() = arrayMemberAt(4096L)
}

class WHV_X64_VP_EXECUTION_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUINT16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class WHV_X64_VP_EXIT_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val ExecutionState: WHV_X64_VP_EXECUTION_STATE get() = memberAt(0L)
    var _bitfield: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Cs: WHV_X64_SEGMENT_REGISTER get() = memberAt(8L)
    var Rip: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var Rflags: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

class WHV_X64_XMM_CONTROL_STATUS_REGISTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(8, 4)

                var LastFpDp: UInt
                    get() = memberAt<UIntVar>(0L).value
                    set(value) {
                        memberAt<UIntVar>(0L).value = value
                    }
                var LastFpDs: UShort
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

            var LastFpRdp: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
            val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        }

        val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
        var XmmStatusControl: UInt
            get() = memberAt<UIntVar>(8L).value
            set(value) {
                memberAt<UIntVar>(8L).value = value
            }
        var XmmStatusControlMask: UInt
            get() = memberAt<UIntVar>(12L).value
            set(value) {
                memberAt<UIntVar>(12L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val AsUINT128: WHV_UINT128 get() = memberAt(0L)
}

