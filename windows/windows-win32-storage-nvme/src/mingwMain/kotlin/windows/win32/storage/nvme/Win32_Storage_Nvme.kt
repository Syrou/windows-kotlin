@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.nvme

import kotlinx.cinterop.*
import windows.runtime.*

class ACTIVE_LATENCY_CONFIGURATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUshort: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

const val NVME_ADMINQ_ID: UInt = 0x0u

const val NVME_NQN_MAX_LEN: UInt = 0x100u

const val NVME_NQN_NAME_MAX_LEN: UInt = 0xdfu

const val NVME_CONTROLLER_ID_MIN: UInt = 0x0u

const val NVME_CONTROLLER_ID_MAX: UInt = 0xffefu

const val NVME_CONTROLLER_ID_STAT_PERSIST: UInt = 0xfffeu

const val NVME_CONTROLLER_ID_DYN: UInt = 0xffffu

const val NVM_SUBSYSTEM_SHUTDOWN_NORMAL: UInt = 0x4e726d6cu

const val NVM_SUBSYSTEM_SHUTDOWN_ABRUPT: UInt = 0x41627074u

const val NVME_IDENTIFY_CNS_DESCRIPTOR_NAMESPACE_SIZE: UInt = 0x1000u

const val NVME_UUID_ASSOCIATION_NONE: UInt = 0x0u

const val NVME_UUID_ASSOCIATION_PCI_VID: UInt = 0x1u

const val NVME_UUID_ASSOCIATION_PCI_SUBSYSTEM_VID: UInt = 0x2u

const val NVME_UUID_ASSOCIATION_RESERVED: UInt = 0x3u

const val NVME_NUM_UUID_LIST_ENTRIES: UInt = 0x80u

const val NVME_MAX_UUID_INDEX: UInt = 0x7fu

const val NVME_VENDOR_SPECIFIC_LOG_PAGE_MIN_IDENTIFIER: UInt = 0xc0u

const val NVME_VENDOR_SPECIFIC_LOG_PAGE_MAX_IDENTIFIER: UInt = 0xffu

val GUID_OCP_DEVICE_SMART_INFORMATIONGuid: CValue<GUID> get() = guidOf(0x2810afc5u, 0xbfeau, 0xa4f2u, 0x9c4f6f7cc914d5afuL)

val GUID_OCP_DEVICE_SMART_INFORMATION: CValue<GUID> get() = guidOf(0x2810afc5u, 0xbfeau, 0xa4f2u, 0x9c4f6f7cc914d5afuL)

val GUID_WCS_DEVICE_SMART_ATTRIBUTESGuid: CValue<GUID> get() = guidOf(0x2810afc5u, 0xbfeau, 0xa4f2u, 0x9c4f6f7cc914d5afuL)

val GUID_WCS_DEVICE_SMART_ATTRIBUTES: CValue<GUID> get() = guidOf(0x2810afc5u, 0xbfeau, 0xa4f2u, 0x9c4f6f7cc914d5afuL)

val GUID_OCP_DEVICE_ERROR_RECOVERYGuid: CValue<GUID> get() = guidOf(0x2131d944u, 0x30feu, 0xae34u, 0xab4dfd3dba83195auL)

val GUID_OCP_DEVICE_ERROR_RECOVERY: CValue<GUID> get() = guidOf(0x2131d944u, 0x30feu, 0xae34u, 0xab4dfd3dba83195auL)

val GUID_WCS_DEVICE_ERROR_RECOVERYGuid: CValue<GUID> get() = guidOf(0x2131d944u, 0x30feu, 0xae34u, 0xab4dfd3dba83195auL)

val GUID_WCS_DEVICE_ERROR_RECOVERY: CValue<GUID> get() = guidOf(0x2131d944u, 0x30feu, 0xae34u, 0xab4dfd3dba83195auL)

val GUID_OCP_DEVICE_FIRMWARE_ACTIVATION_HISTORYGuid: CValue<GUID> get() = guidOf(0x769a796du, 0xdab4u, 0xa3f6u, 0xe24db28aacf31cd1uL)

val GUID_OCP_DEVICE_FIRMWARE_ACTIVATION_HISTORY: CValue<GUID> get() = guidOf(0x769a796du, 0xdab4u, 0xa3f6u, 0xe24db28aacf31cd1uL)

val GUID_OCP_DEVICE_LATENCY_MONITORGuid: CValue<GUID> get() = guidOf(0x8cc07a92u, 0x84d0u, 0x9c6cu, 0x7043e6d4585ed485uL)

val GUID_OCP_DEVICE_LATENCY_MONITOR: CValue<GUID> get() = guidOf(0x8cc07a92u, 0x84d0u, 0x9c6cu, 0x7043e6d4585ed485uL)

val GUID_OCP_DEVICE_DEVICE_CAPABILITIESGuid: CValue<GUID> get() = guidOf(0xd054297u, 0xe1d1u, 0x98c9u, 0x5d49584b913c05b7uL)

val GUID_OCP_DEVICE_DEVICE_CAPABILITIES: CValue<GUID> get() = guidOf(0xd054297u, 0xe1d1u, 0x98c9u, 0x5d49584b913c05b7uL)

val GUID_OCP_DEVICE_UNSUPPORTED_REQUIREMENTSGuid: CValue<GUID> get() = guidOf(0xe9c722fu, 0x2399u, 0xbb2cu, 0x634832d0b798bbc7uL)

val GUID_OCP_DEVICE_UNSUPPORTED_REQUIREMENTS: CValue<GUID> get() = guidOf(0xe9c722fu, 0x2399u, 0xbb2cu, 0x634832d0b798bbc7uL)

val GUID_OCP_DEVICE_TCG_CONFIGURATIONGuid: CValue<GUID> get() = guidOf(0xbd244006u, 0xe07eu, 0x83e6u, 0xc04754fa9d2ae054uL)

val GUID_OCP_DEVICE_TCG_CONFIGURATION: CValue<GUID> get() = guidOf(0xbd244006u, 0xe07eu, 0x83e6u, 0xc04754fa9d2ae054uL)

val GUID_OCP_DEVICE_TCG_HISTORYGuid: CValue<GUID> get() = guidOf(0x704b513eu, 0x9c6u, 0x9490u, 0x274ed0969690d788uL)

val GUID_OCP_DEVICE_TCG_HISTORY: CValue<GUID> get() = guidOf(0x704b513eu, 0x9c6u, 0x9490u, 0x274ed0969690d788uL)

val GUID_OCP_DSSD_SPECIFIC_INFORMATIONGuid: CValue<GUID> get() = guidOf(0x5bd594c1u, 0x94e0u, 0x9447u, 0xa21d29998f56be6fuL)

val GUID_OCP_DSSD_SPECIFIC_INFORMATION: CValue<GUID> get() = guidOf(0x5bd594c1u, 0x94e0u, 0x9447u, 0xa21d29998f56be6fuL)

val GUID_MFND_CHILD_CONTROLLER_EVENT_LOG_PAGEGuid: CValue<GUID> get() = guidOf(0x98bcce18u, 0xa5f0u, 0xbf35u, 0xa544d97f259d669cuL)

val GUID_MFND_CHILD_CONTROLLER_EVENT_LOG_PAGE: CValue<GUID> get() = guidOf(0x98bcce18u, 0xa5f0u, 0xbf35u, 0xa544d97f259d669cuL)

val GUID_MFND_CHILD_CONTROLLER_QOS_STAT_LOG_PAGEGuid: CValue<GUID> get() = guidOf(0x9cb5fa26u, 0x652u, 0x4644u, 0x873e400084575f0fuL)

val GUID_MFND_CHILD_CONTROLLER_QOS_STAT_LOG_PAGE: CValue<GUID> get() = guidOf(0x9cb5fa26u, 0x652u, 0x4644u, 0x873e400084575f0fuL)

const val NVME_WCS_DEVICE_SMART_ATTRIBUTES_LOG_VERSION_2: UInt = 0x2u

const val NVME_OCP_DEVICE_SMART_INFORMATION_LOG_VERSION_3: UInt = 0x3u

const val NVME_OCP_DEVICE_DSSD_SPEC_MAJOR_VERSION_0: UInt = 0x0u

const val NVME_OCP_DEVICE_DSSD_SPEC_MAJOR_VERSION_2: UInt = 0x2u

const val NVME_WCS_DEVICE_ERROR_RECOVERY_LOG_VERSION_1: UInt = 0x1u

const val NVME_OCP_DEVICE_ERROR_RECOVERY_LOG_VERSION_2: UInt = 0x2u

const val FIRMWARE_ACTIVATION_HISTORY_ENTRY_VERSION_1: UInt = 0x1u

const val NVME_OCP_DEVICE_FIRMWARE_ACTIVATION_HISTORY_LOG_VERSION_1: UInt = 0x1u

const val NVME_OCP_DEVICE_LATENCY_MONITOR_LOG_VERSION_1: UInt = 0x1u

const val NVME_OCP_DEVICE_CAPABILITIES_LOG_VERSION_1: UInt = 0x1u

const val NVME_OCP_DEVICE_UNSUPPORTED_REQUIREMENTS_LOG_VERSION_1: UInt = 0x1u

const val NVME_OCP_DEVICE_TCG_CONFIGURATION_LOG_VERSION_1: UInt = 0x1u

const val TCG_HISTORY_ENTRY_VERSION_1: UInt = 0x1u

const val NVME_OCP_DEVICE_TCG_HISTORY_LOG_VERSION_1: UInt = 0x1u

const val NVME_MAX_HOST_IDENTIFIER_SIZE: UInt = 0x10u

const val NVME_HOST_IDENTIFIER_SIZE: UInt = 0x8u

const val NVME_EXTENDED_HOST_IDENTIFIER_SIZE: UInt = 0x10u

const val NVME_MAX_LOG_SIZE: UInt = 0x1000u

const val NVME_CDW10_LSP_ACTION_READ_LOG_DATA: UInt = 0x0u

const val NVME_CDW10_LSP_ACTION_ESTABLISH_CONTEXT_AND_READ_LOG_DATA: UInt = 0x1u

const val NVME_CDW10_LSP_ACTION_RELEASE_CONTEXT: UInt = 0x2u

const val NVME_CDW10_LSP_ACTION_ESTABLISH_CONTEXT_AND_READ_512_BYTES_OF_HEADER: UInt = 0x3u

const val NVME_CDW10_LSP_BOOT_PARTITION_0: UInt = 0x0u

const val NVME_CDW10_LSP_BOOT_PARTITION_1: UInt = 0x1u

const val NVME_NUM_LOG_PAGE_IDENTIFIERS: UInt = 0x100u

const val NVME_MAX_LOG_PAGE_IDENTIFIER: UInt = 0xffu

const val NVME_TELEMETRY_DATA_BLOCK_SIZE: UInt = 0x200u

const val NVME_VENDOR_SPECIFIC_ADMIN_COMMAND_MIN_OPCODE: UInt = 0xc0u

const val NVME_VENDOR_SPECIFIC_ADMIN_COMMAND_MAX_OPCODE: UInt = 0xffu

const val NVME_VENDOR_SPECIFIC_NVM_COMMAND_MIN_OPCODE: UInt = 0x80u

const val NVME_VENDOR_SPECIFIC_NVM_COMMAND_MAX_OPCODE: UInt = 0xffu

const val NVME_NUM_FID_SUPPORTED: UInt = 0x100u

const val NVME_VENDOR_SPECIFIC_FEATURE_MIN_IDENTIFIER: UInt = 0xc0u

const val NVME_VENDOR_SPECIFIC_FEATURE_MAX_IDENTIFIER: UInt = 0xffu

const val NVME_NUM_NVME_MI_COMMANDS_SUPPORTED: UInt = 0x100u

const val NVME_STREAMS_ID_MIN: UInt = 0x1u

const val NVME_STREAMS_ID_MAX: UInt = 0xffffu

const val NVME_STREAMS_GET_STATUS_MAX_IDS: UInt = 0xffffu

const val ZDES_SIZE_MULTIPLIER_IN_BYTES: UInt = 0x40u

const val NVME_PSDT_XFER_PRP: UInt = 0x0u

const val NVME_PSDT_XFER_SGL_BYTE: UInt = 0x1u

const val NVME_PSDT_XFER_SGL_QWORD: UInt = 0x2u

const val NVME_PSDT_XFER_RESERVED: UInt = 0x3u

const val NVME_NAMESPACE_ALL: UInt = 0xffffffffu

const val NVMEOF_TRANSPORT_ADDR_MAX_LEN: UInt = 0x100u

const val NVMEOF_TRANSPORT_SERVID_MAX_LEN: UInt = 0x20u

const val NVMEOF_TRANSPORT_SAS_MAX_LEN: UInt = 0x100u

const val NVMEOF_DISCOVERY_NQN: String = "nqn.2014-08.org.nvmexpress.discovery"

const val NVMEOF_DISCOVERY_LOG_VERSION_0: UInt = 0x0u

const val NVMEOF_ADMINQ_MIN_DEPTH: UInt = 0x20u

const val NVMEOF_ADMINQ_MAX_DEPTH: UInt = 0x1000u

const val NVMEOF_IOQ_MIN_DEPTH: UInt = 0x2u

const val NVMEOF_IOQ_MAX_DEPTH: UInt = 0x10000u

const val NVMEOF_PROPERTY_SIZE_4Bytes: UInt = 0x0u

const val NVMEOF_PROPERTY_SIZE_8Bytes: UInt = 0x1u

const val NVME_DISCOVERY_INFO_MGMT_EKTYPE_PORTID: UInt = 0x3fu

const val NVME_DISCOVERY_INFO_MGMT_EKTYPE_TRADDR: UInt = 0x5fu

const val NVMEOF_DHCHAP_PROTOCOL_ID: UInt = 0x1u

const val NVMEOF_DHCHAP_PREFIX_V1: String = "DHHC-1:"

const val NVMEOF_DHCHAP_REPLY_CVAL_NOTVALID: UInt = 0x0u

const val NVMEOF_DHCHAP_REPLY_CVAL_VALID: UInt = 0x1u

const val NVMEOF_DHCHAP_SUCCESS1_RVAL_NOTVALID: UInt = 0x0u

const val NVMEOF_DHCHAP_SUCCESS1_RVAL_VALID: UInt = 0x1u

class BUCKET_COUNTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var Reserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Trim: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Write: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Read: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DEBUG_BIT_FIELD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class DSSD_POWER_STATE_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class FIRMWARE_ACTIVATION_HISTORY_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 1)

    var VersionNumber: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Length: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved0: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var ActivationCount: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Timestamp: ULong
        get() = memberAt<ULongVar>(6L).value
        set(value) {
            memberAt<ULongVar>(6L).value = value
        }
    var Reserved1: ULong
        get() = memberAt<ULongVar>(14L).value
        set(value) {
            memberAt<ULongVar>(14L).value = value
        }
    var PowerCycleCount: ULong
        get() = memberAt<ULongVar>(22L).value
        set(value) {
            memberAt<ULongVar>(22L).value = value
        }
    var PreviousFirmware: ULong
        get() = memberAt<ULongVar>(30L).value
        set(value) {
            memberAt<ULongVar>(30L).value = value
        }
    var NewFirmware: ULong
        get() = memberAt<ULongVar>(38L).value
        set(value) {
            memberAt<ULongVar>(38L).value = value
        }
    var SlotNumber: UByte
        get() = memberAt<UByteVar>(46L).value
        set(value) {
            memberAt<UByteVar>(46L).value = value
        }
    var CommitActionType: UByte
        get() = memberAt<UByteVar>(47L).value
        set(value) {
            memberAt<UByteVar>(47L).value = value
        }
    var Result: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(50L)
}

class IO_COMMAND_SET_VECTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var _bitfield: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class LATENCY_MONITOR_FEATURE_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUchar: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class LATENCY_STAMP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 1)

    var Trim3: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Write3: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Read3: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var Trim2: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var Write2: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var Read2: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var Trim1: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var Write1: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var Read1: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var Trim0: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var Write0: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var Read0: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
}

class LATENCY_STAMP_UNITS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class MEASURED_LATENCY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var Trim3: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Write3: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Read3: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Trim2: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var Write2: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Read2: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var Trim1: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var Write1: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var Read1: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var Trim0: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var Write0: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var Read0: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
}

typealias NVMEOF_ADDRESS_FAMILY = Int

const val NvmeofAddressUnknown: Int = 0

const val NvmeofAddressIPv4: Int = 1

const val NvmeofAddressIPv6: Int = 2

const val NvmeofAddressIB: Int = 3

const val NvmeofAddressFC: Int = 4

const val NvmeofAddressLoopback: Int = 254

const val NvmeofAddressMax: Int = 255

class NVMEOF_AUTH_DHCHAP_CHALLENGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var AUTH_TYPE: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var AUTH_ID: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved0: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var T_ID: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var HL: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var Reserved1: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var HashID: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var DHgID: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var DHVLEN: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var SEQNUM: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class NVMEOF_AUTH_DHCHAP_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 1)

    var AuthId: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Reserved0: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var HALEN: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var DHLEN: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val IdList: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

typealias NVMEOF_AUTH_DHCHAP_GROUP_ID = Int

const val NvmeofAuthDHCHAPGroupNull: Int = 0

const val NvmeofAuthDHCHAPGroup2048: Int = 1

const val NvmeofAuthDHCHAPGroup3072: Int = 2

const val NvmeofAuthDHCHAPGroup4096: Int = 3

const val NvmeofAuthDHCHAPGroup6144: Int = 4

const val NvmeofAuthDHCHAPGroup8192: Int = 5

const val NvmeofAuthDHCHAPGroupMax: Int = 255

typealias NVMEOF_AUTH_DHCHAP_HASH_ID = Int

const val NvmeofAuthDHCHAPHashReserved: Int = 0

const val NvmeofAuthDHCHAPHashSha256: Int = 1

const val NvmeofAuthDHCHAPHashSha384: Int = 2

const val NvmeofAuthDHCHAPHashSha512: Int = 3

const val NvmeofAuthDHCHAPHashMax: Int = 255

class NVMEOF_AUTH_DHCHAP_REPLY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var AUTH_TYPE: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var AUTH_ID: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved0: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var T_ID: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var HL: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var Reserved1: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var CVALID: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var Reserved2: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var DHVLEN: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var SEQNUM: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class NVMEOF_AUTH_DHCHAP_SUCCESS1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 2)

    var AUTH_TYPE: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var AUTH_ID: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved0: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var T_ID: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var HL: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var Reserved1: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var RVALID: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(9L)
}

class NVMEOF_AUTH_DHCHAP_SUCCESS2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 2)

    var AUTH_TYPE: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var AUTH_ID: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved0: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var T_ID: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(6L)
}

class NVMEOF_AUTH_FAILURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var AUTH_TYPE: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var AUTH_ID: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved0: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var T_ID: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var ReasonCode: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var ReasonExplanation: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
}

typealias NVMEOF_AUTH_FAIL_REASON_CODE = Int

const val NvmeofAuthFailureReasonFailed: Int = 1

typealias NVMEOF_AUTH_FAIL_REASON_EXPLANATION = Int

const val NvmeofAuthFailed: Int = 1

const val NvmeofAuthProtocolNotUsable: Int = 2

const val NvmeofAuthSecureChannelConcatMismatch: Int = 3

const val NvmeofAuthHashFunctionNotUsable: Int = 4

const val NvmeofAuthDHGroupNotUsable: Int = 5

const val NvmeofAuthIncorrectPayload: Int = 6

const val NvmeofAuthIncorrectProtocolMessage: Int = 7

typealias NVMEOF_AUTH_ID = Int

const val NvmeofAuthIdNegotiate: Int = 0

const val NvmeofAuthIdChallenge: Int = 1

const val NvmeofAuthIdReply: Int = 2

const val NvmeofAuthIdSuccess1: Int = 3

const val NvmeofAuthIdSuccess2: Int = 4

const val NvmeofAuthIdFailure2: Int = 240

const val NvmeofAuthIdFailure1: Int = 241

class NVMEOF_AUTH_NEGOTIATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var AUTH_TYPE: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var AUTH_ID: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved0: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var T_ID: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var SC_C: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var NAPD: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
}

typealias NVMEOF_AUTH_PROTOCOL = Int

const val NvmeofAuthProtocolDHCHAP: Int = 233

class NVMEOF_AUTH_RECEIVE_COMMAND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    var OPC: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Reserved0: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var CID: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var FCTYPE: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(5L)
    val SGL1: NVME_SGL_DESC get() = memberAt(24L)
    var Reserved2: UByte
        get() = memberAt<UByteVar>(40L).value
        set(value) {
            memberAt<UByteVar>(40L).value = value
        }
    var SPSP0: UByte
        get() = memberAt<UByteVar>(41L).value
        set(value) {
            memberAt<UByteVar>(41L).value = value
        }
    var SPSP1: UByte
        get() = memberAt<UByteVar>(42L).value
        set(value) {
            memberAt<UByteVar>(42L).value = value
        }
    var SECP: UByte
        get() = memberAt<UByteVar>(43L).value
        set(value) {
            memberAt<UByteVar>(43L).value = value
        }
    var AL: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val Reserved3: CPointer<UByteVar> get() = arrayMemberAt(48L)
}

class NVMEOF_AUTH_RECEIVE_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Reserved0: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var SQHD: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Reserved1: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var CID: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var STS: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

typealias NVMEOF_AUTH_SECURE_CHANNEL = Int

const val NvmeofAuthSCUnspecified: Int = 0

const val NvmeofAuthSCAuthRequired: Int = 1

const val NvmeofAuthSCAuthConcatSCRequired: Int = 2

const val NvmeofAuthSCReserved: Int = 3

class NVMEOF_AUTH_SEND_COMMAND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    var OPC: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Reserved0: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var CID: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var FCTYPE: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(5L)
    val SGL1: NVME_SGL_DESC get() = memberAt(24L)
    var Reserved2: UByte
        get() = memberAt<UByteVar>(40L).value
        set(value) {
            memberAt<UByteVar>(40L).value = value
        }
    var SPSP0: UByte
        get() = memberAt<UByteVar>(41L).value
        set(value) {
            memberAt<UByteVar>(41L).value = value
        }
    var SPSP1: UByte
        get() = memberAt<UByteVar>(42L).value
        set(value) {
            memberAt<UByteVar>(42L).value = value
        }
    var SECP: UByte
        get() = memberAt<UByteVar>(43L).value
        set(value) {
            memberAt<UByteVar>(43L).value = value
        }
    var TL: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val Reserved3: CPointer<UByteVar> get() = arrayMemberAt(48L)
}

class NVMEOF_AUTH_SEND_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Reserved0: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var SQHD: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Reserved1: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var CID: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var STS: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

typealias NVMEOF_AUTH_TYPE = Int

const val NvmeofAuthTypeCommonMessages: Int = 0

const val NvmeofAuthTypeDHCHAPMessages: Int = 1

class NVMEOF_CONNECT_COMMAND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    class _CATTR_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUchar: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var OPC: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Reserved0: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var CID: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var FCTYPE: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(5L)
    val SGL1: NVME_SGL_DESC get() = memberAt(24L)
    var RECFMT: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var QID: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var SQSIZE: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    val CATTR: _CATTR_e__Union get() = memberAt(46L)
    var Reserved2: UByte
        get() = memberAt<UByteVar>(47L).value
        set(value) {
            memberAt<UByteVar>(47L).value = value
        }
    var KATO: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    val Reserved3: CPointer<UByteVar> get() = arrayMemberAt(52L)
}

class NVMEOF_CONNECT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1024, 2)

    val HOSTID: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var CNTLID: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(18L)
    val SUBNQN: CPointer<UByteVar> get() = arrayMemberAt(256L)
    val HOSTNQN: CPointer<UByteVar> get() = arrayMemberAt(512L)
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(768L)
}

class NVMEOF_CONNECT_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    class _SCSpecific_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Success_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 2)

            class _AUTHREQ_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
                var AsUshort: UShort
                    get() = memberAt<UShortVar>(0L).value
                    set(value) {
                        memberAt<UShortVar>(0L).value = value
                    }
            }

            var CNTLID: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            val AUTHREQ: _AUTHREQ_e__Union get() = memberAt(2L)
        }

        val Success: _Success_e__Struct get() = memberAt(0L)
        var AsUlong: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val SCSpecific: _SCSpecific_e__Union get() = memberAt(0L)
    var Reserved0: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SQHD: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Reserved1: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var CID: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var STS: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

class NVMEOF_DISCONNECT_COMMAND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var OPC: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Reserved0: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var CID: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var FCTYPE: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(5L)
    val SGL1: NVME_SGL_DATABLOCK_DESC get() = memberAt(24L)
    var RECFMT: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(42L)
}

class NVMEOF_DISCONNECT_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Reserved0: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var SQHD: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Reserved1: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var CID: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var STS: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

class NVMEOF_FABRICS_COMMAND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 2)

    var OPC: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var PSDT: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var CID: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var FCTYPE: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(5L)
    val Specific: CPointer<UByteVar> get() = arrayMemberAt(40L)
}

class NVMEOF_FABRICS_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 2)

    val Specific: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var SQHD: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var CID: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var STS: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

class NVMEOF_PROPERTY_GET_COMMAND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    class _ATTRIB_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var OPC: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Reserved0: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var CID: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var FCTYPE: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(5L)
    val ATTRIB: _ATTRIB_e__Struct get() = memberAt(40L)
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(41L)
    var OFST: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val Reserved3: CPointer<UByteVar> get() = arrayMemberAt(48L)
}

class NVMEOF_PROPERTY_GET_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _VALUE_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _FourBytes_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Value: UInt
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

        val FourBytes: _FourBytes_e__Struct get() = memberAt(0L)
        var EightBytes: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val VALUE: _VALUE_e__Union get() = memberAt(0L)
    var SQHD: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Reserved0: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var CID: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var STS: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

class NVMEOF_PROPERTY_SET_COMMAND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _ATTRIB_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _VALUE_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        class _FourBytes_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Value: UInt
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

        val FourBytes: _FourBytes_e__Struct get() = memberAt(0L)
        var EightBytes: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var OPC: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Reserved0: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var CID: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var FCTYPE: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(5L)
    val ATTRIB: _ATTRIB_e__Struct get() = memberAt(40L)
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(41L)
    var OFST: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val VALUE: _VALUE_e__Union get() = memberAt(48L)
    val Reserved3: CPointer<UByteVar> get() = arrayMemberAt(56L)
}

class NVMEOF_PROPERTY_SET_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Reserved0: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var SQHD: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Reserved1: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var CID: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var STS: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

typealias NVMEOF_SECURE_CHANNEL = Int

const val NvmeofSCUnspecified: Int = 0

const val NvmeofSCRequired: Int = 1

const val NvmeofSCNotRequired: Int = 2

const val NvmeofSCReserved: Int = 3

typealias NVMEOF_SECURE_CHANNEL_PROTOCOL = Int

const val NvmeofSecureChannelConcatNone: Int = 0

const val NvmeofSecureChannelConcatWithTLS: Int = 1

const val NvmeofSecureChannelNewTLSPSK: Int = 2

const val NvmeofSecureChannelReplaceTLSPSK: Int = 2

typealias NVMEOF_SUBSYSTEM_TYPE = Int

const val NvmeofSubsysTypeUnknown: Int = 0

const val NvmeofSubsysTypeDiscReferral: Int = 1

const val NvmeofSubsysTypeIo: Int = 2

const val NvmeofSubsysTypeDiscCurrent: Int = 3

const val NvmeofSubsysTypeMax: Int = 255

typealias NVMEOF_TRANSPORT_TYPE = Int

const val NvmeofTransportUnknown: Int = 0

const val NvmeofTransportRdma: Int = 1

const val NvmeofTransportFC: Int = 2

const val NvmeofTransportTcp: Int = 3

const val NvmeofTransportLoopback: Int = 254

const val NvmeofTransportMax: Int = 255

typealias NVME_ACCESS_FREQUENCIES = Int

const val NVME_ACCESS_FREQUENCY_NONE: Int = 0

const val NVME_ACCESS_FREQUENCY_TYPICAL: Int = 1

const val NVME_ACCESS_FREQUENCY_INFR_WRITE_INFR_READ: Int = 2

const val NVME_ACCESS_FREQUENCY_INFR_WRITE_FR_READ: Int = 3

const val NVME_ACCESS_FREQUENCY_FR_WRITE_INFR_READ: Int = 4

const val NVME_ACCESS_FREQUENCY_FR_WRITE_FR_READ: Int = 5

const val NVME_ACCESS_FREQUENCY_ONE_TIME_READ: Int = 6

const val NVME_ACCESS_FREQUENCY_SPECULATIVE_READ: Int = 7

const val NVME_ACCESS_FREQUENCY_WILL_BE_OVERWRITTEN: Int = 8

typealias NVME_ACCESS_LATENCIES = Int

const val NVME_ACCESS_LATENCY_NONE: Int = 0

const val NVME_ACCESS_LATENCY_IDLE: Int = 1

const val NVME_ACCESS_LATENCY_NORMAL: Int = 2

const val NVME_ACCESS_LATENCY_LOW: Int = 3

class NVME_ACTIVE_NAMESPACE_ID_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 4)

    val NSID: CPointer<UIntVar> get() = arrayMemberAt(0L)
}

typealias NVME_ADMIN_COMMANDS = Int

const val NVME_ADMIN_COMMAND_DELETE_IO_SQ: Int = 0

const val NVME_ADMIN_COMMAND_CREATE_IO_SQ: Int = 1

const val NVME_ADMIN_COMMAND_GET_LOG_PAGE: Int = 2

const val NVME_ADMIN_COMMAND_DELETE_IO_CQ: Int = 4

const val NVME_ADMIN_COMMAND_CREATE_IO_CQ: Int = 5

const val NVME_ADMIN_COMMAND_IDENTIFY: Int = 6

const val NVME_ADMIN_COMMAND_ABORT: Int = 8

const val NVME_ADMIN_COMMAND_SET_FEATURES: Int = 9

const val NVME_ADMIN_COMMAND_GET_FEATURES: Int = 10

const val NVME_ADMIN_COMMAND_ASYNC_EVENT_REQUEST: Int = 12

const val NVME_ADMIN_COMMAND_NAMESPACE_MANAGEMENT: Int = 13

const val NVME_ADMIN_COMMAND_FIRMWARE_ACTIVATE: Int = 16

const val NVME_ADMIN_COMMAND_FIRMWARE_COMMIT: Int = 16

const val NVME_ADMIN_COMMAND_FIRMWARE_IMAGE_DOWNLOAD: Int = 17

const val NVME_ADMIN_COMMAND_DEVICE_SELF_TEST: Int = 20

const val NVME_ADMIN_COMMAND_NAMESPACE_ATTACHMENT: Int = 21

const val NVME_ADMIN_COMMAND_KEEP_ALIVE: Int = 24

const val NVME_ADMIN_COMMAND_DIRECTIVE_SEND: Int = 25

const val NVME_ADMIN_COMMAND_DIRECTIVE_RECEIVE: Int = 26

const val NVME_ADMIN_COMMAND_VIRTUALIZATION_MANAGEMENT: Int = 28

const val NVME_ADMIN_COMMAND_NVME_MI_SEND: Int = 29

const val NVME_ADMIN_COMMAND_NVME_MI_RECEIVE: Int = 30

const val NVME_ADMIN_COMMAND_DISCOVERY_INFO_MGMT: Int = 33

const val NVME_ADMIN_COMMAND_DOORBELL_BUFFER_CONFIG: Int = 124

const val NVME_ADMIN_COMMAND_FABRICS: Int = 127

const val NVME_ADMIN_COMMAND_FORMAT_NVM: Int = 128

const val NVME_ADMIN_COMMAND_SECURITY_SEND: Int = 129

const val NVME_ADMIN_COMMAND_SECURITY_RECEIVE: Int = 130

const val NVME_ADMIN_COMMAND_SANITIZE: Int = 132

const val NVME_ADMIN_COMMAND_GET_LBA_STATUS: Int = 134

class NVME_ADMIN_COMPLETION_QUEUE_BASE_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlonglong: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class NVME_ADMIN_QUEUE_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_ADMIN_SUBMISSION_QUEUE_BASE_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlonglong: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

typealias NVME_AMS_OPTION = Int

const val NVME_AMS_ROUND_ROBIN: Int = 0

const val NVME_AMS_WEIGHTED_ROUND_ROBIN_URGENT: Int = 1

typealias NVME_ASYNC_EVENT_ERROR_STATUS_CODES = Int

const val NVME_ASYNC_ERROR_WRITE_TO_INVALID_DOORBELL_REGISTER: Int = 0

const val NVME_ASYNC_ERROR_INVALID_DOORBELL_WRITE_VALUE: Int = 1

const val NVME_ASYNC_ERROR_DIAG_FAILURE: Int = 2

const val NVME_ASYNC_ERROR_PERSISTENT_INTERNAL_DEVICE_ERROR: Int = 3

const val NVME_ASYNC_ERROR_TRANSIENT_INTERNAL_DEVICE_ERROR: Int = 4

const val NVME_ASYNC_ERROR_FIRMWARE_IMAGE_LOAD_ERROR: Int = 5

typealias NVME_ASYNC_EVENT_HEALTH_STATUS_CODES = Int

const val NVME_ASYNC_HEALTH_NVM_SUBSYSTEM_RELIABILITY: Int = 0

const val NVME_ASYNC_HEALTH_TEMPERATURE_THRESHOLD: Int = 1

const val NVME_ASYNC_HEALTH_SPARE_BELOW_THRESHOLD: Int = 2

typealias NVME_ASYNC_EVENT_IMMEDIATE_STATUS_CODES = Int

const val NVME_ASYNC_IMMEDIATE_NVM_SUBSYSTEM_NORMAL_SHUTDOWN: Int = 0

typealias NVME_ASYNC_EVENT_IO_COMMAND_SET_STATUS_CODES = Int

const val NVME_ASYNC_IO_CMD_SET_RESERVATION_LOG_PAGE_AVAILABLE: Int = 0

const val NVME_ASYNC_IO_CMD_SANITIZE_OPERATION_COMPLETED: Int = 1

const val NVME_ASYNC_IO_CMD_SANITIZE_OPERATION_COMPLETED_WITH_UNEXPECTED_DEALLOCATION: Int = 2

typealias NVME_ASYNC_EVENT_NOTICE_CODES = Int

const val NVME_ASYNC_NOTICE_NAMESPACE_ATTRIBUTE_CHANGED: Int = 0

const val NVME_ASYNC_NOTICE_FIRMWARE_ACTIVATION_STARTING: Int = 1

const val NVME_ASYNC_NOTICE_TELEMETRY_LOG_CHANGED: Int = 2

const val NVME_ASYNC_NOTICE_ASYMMETRIC_ACCESS_CHANGE: Int = 3

const val NVME_ASYNC_NOTICE_PREDICTABLE_LATENCY_EVENT_AGGREGATE_LOG_CHANGE: Int = 4

const val NVME_ASYNC_NOTICE_LBA_STATUS_INFORMATION_ALERT: Int = 5

const val NVME_ASYNC_NOTICE_ENDURANCE_GROUP_EVENT_AGGREGATE_LOG_CHANGE: Int = 6

const val NVME_ASYNC_NOTICE_ZONE_DESCRIPTOR_CHANGED: Int = 239

const val NVME_ASYNC_NOTICE_DISCOVERY_LOG_PAGE_CHANGED: Int = 240

typealias NVME_ASYNC_EVENT_TYPES = Int

const val NVME_ASYNC_EVENT_TYPE_ERROR_STATUS: Int = 0

const val NVME_ASYNC_EVENT_TYPE_HEALTH_STATUS: Int = 1

const val NVME_ASYNC_EVENT_TYPE_NOTICE: Int = 2

const val NVME_ASYNC_EVENT_TYPE_IMMEDIATE: Int = 3

const val NVME_ASYNC_EVENT_TYPE_IO_COMMAND_SET_STATUS: Int = 6

const val NVME_ASYNC_EVENT_TYPE_VENDOR_SPECIFIC: Int = 7

typealias NVME_ASYNC_EVENT_TYPE_VENDOR_SPECIFIC_CODES = Int

const val NVME_ASYNC_EVENT_TYPE_VENDOR_SPECIFIC_RESERVED: Int = 0

const val NVME_ASYNC_EVENT_TYPE_VENDOR_SPECIFIC_DEVICE_PANIC: Int = 1

class NVME_AUTO_POWER_STATE_TRANSITION_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class NVME_BOOT_PARTITION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_BOOT_PARTITION_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var LogIdentifier: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(1L)
    val BpInfo: NVME_BOOT_PARTITION_INFORMATION get() = memberAt(4L)
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(8L)
    val BootPartitionData: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

typealias NVME_CC_SHN_SHUTDOWN_NOTIFICATIONS = Int

const val NVME_CC_SHN_NO_NOTIFICATION: Int = 0

const val NVME_CC_SHN_NORMAL_SHUTDOWN: Int = 1

const val NVME_CC_SHN_ABRUPT_SHUTDOWN: Int = 2

class NVME_CDW0_FEATURE_DSSD_POWER_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW0_FEATURE_ENABLE_IEEE1667_SILO(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW0_FEATURE_ERROR_INJECTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW0_FEATURE_READONLY_WRITETHROUGH_MODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW0_RESERVATION_PERSISTENCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_ABORT(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_CREATE_IO_QUEUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_DATASET_MANAGEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_DELETE_IO_QUEUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_DEVICE_SELF_TEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_DIRECTIVE_RECEIVE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var NUMD: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_DIRECTIVE_SEND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var NUMD: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_DISCOVERY_INFO_MGMT(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_FIRMWARE_ACTIVATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_FIRMWARE_DOWNLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var NUMD: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_FORMAT_NVM(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_GET_FEATURES(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_GET_LOG_PAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_GET_LOG_PAGE_V121(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_GET_LOG_PAGE_V13(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_GET_LOG_PAGE_V20(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_IDENTIFY(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_RESERVATION_ACQUIRE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_RESERVATION_REGISTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_RESERVATION_RELEASE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_RESERVATION_REPORT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var NUMD: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_SANITIZE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_SECURITY_SEND_RECEIVE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_SET_FEATURES(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW10_ZONE_APPEND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var SLBA: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class NVME_CDW10_ZONE_MANAGEMENT_RECEIVE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var SLBA: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class NVME_CDW10_ZONE_MANAGEMENT_SEND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var SLBA: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class NVME_CDW11_CREATE_IO_CQ(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_CREATE_IO_SQ(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_DATASET_MANAGEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_DIRECTIVE_RECEIVE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_DIRECTIVE_SEND(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    val NumberOfQueues: NVME_CDW11_FEATURE_NUMBER_OF_QUEUES get() = memberAt(0L)
    val InterruptCoalescing: NVME_CDW11_FEATURE_INTERRUPT_COALESCING get() = memberAt(0L)
    val InterruptVectorConfig: NVME_CDW11_FEATURE_INTERRUPT_VECTOR_CONFIG get() = memberAt(0L)
    val LbaRangeType: NVME_CDW11_FEATURE_LBA_RANGE_TYPE get() = memberAt(0L)
    val Arbitration: NVME_CDW11_FEATURE_ARBITRATION get() = memberAt(0L)
    val VolatileWriteCache: NVME_CDW11_FEATURE_VOLATILE_WRITE_CACHE get() = memberAt(0L)
    val AsyncEventConfig: NVME_CDW11_FEATURE_ASYNC_EVENT_CONFIG get() = memberAt(0L)
    val PowerManagement: NVME_CDW11_FEATURE_POWER_MANAGEMENT get() = memberAt(0L)
    val AutoPowerStateTransition: NVME_CDW11_FEATURE_AUTO_POWER_STATE_TRANSITION get() = memberAt(0L)
    val TemperatureThreshold: NVME_CDW11_FEATURE_TEMPERATURE_THRESHOLD get() = memberAt(0L)
    val ErrorRecovery: NVME_CDW11_FEATURE_ERROR_RECOVERY get() = memberAt(0L)
    val HostMemoryBuffer: NVME_CDW11_FEATURE_HOST_MEMORY_BUFFER get() = memberAt(0L)
    val WriteAtomicityNormal: NVME_CDW11_FEATURE_WRITE_ATOMICITY_NORMAL get() = memberAt(0L)
    val NonOperationalPowerState: NVME_CDW11_FEATURE_NON_OPERATIONAL_POWER_STATE get() = memberAt(0L)
    val IoCommandSetProfile: NVME_CDW11_FEATURE_IO_COMMAND_SET_PROFILE get() = memberAt(0L)
    val ErrorInjection: NVME_CDW0_FEATURE_ERROR_INJECTION get() = memberAt(0L)
    val HostIdentifier: NVME_CDW11_FEATURE_HOST_IDENTIFIER get() = memberAt(0L)
    val ReservationPersistence: NVME_CDW11_FEATURE_RESERVATION_PERSISTENCE get() = memberAt(0L)
    val ReservationNotificationMask: NVME_CDW11_FEATURE_RESERVATION_NOTIFICATION_MASK get() = memberAt(0L)
    val GetHostMetadata: NVME_CDW11_FEATURE_GET_HOST_METADATA get() = memberAt(0L)
    val SetHostMetadata: NVME_CDW11_FEATURE_SET_HOST_METADATA get() = memberAt(0L)
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_ARBITRATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_ASYNC_EVENT_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_AUTO_POWER_STATE_TRANSITION(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_CLEAR_FW_UPDATE_HISTORY(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_CLEAR_PCIE_CORRECTABLE_ERROR_COUNTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_ENABLE_IEEE1667_SILO(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_ERROR_RECOVERY(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_GET_HOST_METADATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_HOST_IDENTIFIER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_HOST_MEMORY_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_INTERRUPT_COALESCING(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_INTERRUPT_VECTOR_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_IO_COMMAND_SET_PROFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_LBA_RANGE_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_NON_OPERATIONAL_POWER_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_NUMBER_OF_QUEUES(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_POWER_MANAGEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_READONLY_WRITETHROUGH_MODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_RESERVATION_NOTIFICATION_MASK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_RESERVATION_PERSISTENCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_SET_HOST_METADATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_SUPPORTED_CAPABILITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_TEMPERATURE_THRESHOLD(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_VOLATILE_WRITE_CACHE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FEATURE_WRITE_ATOMICITY_NORMAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_FIRMWARE_DOWNLOAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var OFST: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_GET_LOG_PAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_IDENTIFY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 2)

        var NVMSETID: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var Reserved: UShort
            get() = memberAt<UShortVar>(2L).value
            set(value) {
                memberAt<UShortVar>(2L).value = value
            }
    }

    class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
    val Anonymous2: _Anonymous2_e__Struct get() = memberAt(0L)
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_RESERVATION_REPORT(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_SANITIZE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var OVRPAT: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_SECURITY_RECEIVE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var AL: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW11_SECURITY_SEND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var TL: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW12_DIRECTIVE_RECEIVE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    val AllocateResources: NVME_CDW12_DIRECTIVE_RECEIVE_STREAMS_ALLOCATE_RESOURCES get() = memberAt(0L)
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW12_DIRECTIVE_RECEIVE_STREAMS_ALLOCATE_RESOURCES(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW12_DIRECTIVE_SEND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    val EnableDirective: NVME_CDW12_DIRECTIVE_SEND_IDENTIFY_ENABLE_DIRECTIVE get() = memberAt(0L)
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW12_DIRECTIVE_SEND_IDENTIFY_ENABLE_DIRECTIVE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW12_FEATURES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    val HostMemoryBuffer: NVME_CDW12_FEATURE_HOST_MEMORY_BUFFER get() = memberAt(0L)
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW12_FEATURE_HOST_MEMORY_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var HSIZE: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW12_GET_LOG_PAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var LPOL: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW12_READ_WRITE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW12_VERIFYCOMMAND(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW12_ZONE_APPEND(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW13_FEATURES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    val HostMemoryBuffer: NVME_CDW13_FEATURE_HOST_MEMORY_BUFFER get() = memberAt(0L)
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW13_FEATURE_HOST_MEMORY_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW13_GET_LOG_PAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var LPOU: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW13_READ_WRITE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 2)

        class _DSM_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val DSM: _DSM_e__Struct get() = memberAt(0L)
        var Reserved: UByte
            get() = memberAt<UByteVar>(1L).value
            set(value) {
                memberAt<UByteVar>(1L).value = value
            }
        var DSPEC: UShort
            get() = memberAt<UShortVar>(2L).value
            set(value) {
                memberAt<UShortVar>(2L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW13_ZONE_MANAGEMENT_RECEIVE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW13_ZONE_MANAGEMENT_SEND(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW14_FEATURES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    val HostMemoryBuffer: NVME_CDW14_FEATURE_HOST_MEMORY_BUFFER get() = memberAt(0L)
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW14_FEATURE_HOST_MEMORY_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var HMDLUA: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW14_GET_LOG_PAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW14_GET_LOG_PAGE_V20(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW14_IDENTIFY(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW15_FEATURES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    val HostMemoryBuffer: NVME_CDW15_FEATURE_HOST_MEMORY_BUFFER get() = memberAt(0L)
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW15_FEATURE_HOST_MEMORY_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var HMDLEC: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW15_READ_WRITE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW15_VERIFY_COMMAND(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CDW15_ZONE_APPEND(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CHANGED_NAMESPACE_LIST_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 4)

    val NSID: CPointer<UIntVar> get() = arrayMemberAt(0L)
}

class NVME_CHANGED_ZONE_LIST_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 8)

    var ZoneIdentifiersCount: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(2L)
    val ZoneIdentifier: CPointer<ULongVar> get() = arrayMemberAt(8L)
}

typealias NVME_CMBSZ_SIZE_UNITS = Int

const val NVME_CMBSZ_SIZE_UNITS_4KB: Int = 0

const val NVME_CMBSZ_SIZE_UNITS_64KB: Int = 1

const val NVME_CMBSZ_SIZE_UNITS_1MB: Int = 2

const val NVME_CMBSZ_SIZE_UNITS_16MB: Int = 3

const val NVME_CMBSZ_SIZE_UNITS_256MB: Int = 4

const val NVME_CMBSZ_SIZE_UNITS_4GB: Int = 5

const val NVME_CMBSZ_SIZE_UNITS_64GB: Int = 6

class NVME_COMMAND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var PRP1: ULong
                get() = memberAt<ULongVar>(0L).value
                set(value) {
                    memberAt<ULongVar>(0L).value = value
                }
            var PRP2: ULong
                get() = memberAt<ULongVar>(8L).value
                set(value) {
                    memberAt<ULongVar>(8L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        val SGL1: CPointer<ULongVar> get() = arrayMemberAt(0L)
    }

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        class _GENERAL_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            var CDW10: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var CDW11: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _IDENTIFY_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(4, 4)

                var CDW14: UInt
                    get() = memberAt<UIntVar>(0L).value
                    set(value) {
                        memberAt<UIntVar>(0L).value = value
                    }
                val CDW14_V20: NVME_CDW14_IDENTIFY get() = memberAt(0L)
            }

            val CDW10: NVME_CDW10_IDENTIFY get() = memberAt(0L)
            val CDW11: NVME_CDW11_IDENTIFY get() = memberAt(4L)
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _ABORT_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_ABORT get() = memberAt(0L)
            var CDW11: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _GETFEATURES_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_GET_FEATURES get() = memberAt(0L)
            val CDW11: NVME_CDW11_FEATURES get() = memberAt(4L)
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _SETFEATURES_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_SET_FEATURES get() = memberAt(0L)
            val CDW11: NVME_CDW11_FEATURES get() = memberAt(4L)
            val CDW12: NVME_CDW12_FEATURES get() = memberAt(8L)
            val CDW13: NVME_CDW13_FEATURES get() = memberAt(12L)
            val CDW14: NVME_CDW14_FEATURES get() = memberAt(16L)
            val CDW15: NVME_CDW15_FEATURES get() = memberAt(20L)
        }

        class _GETLOGPAGE_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(4, 4)

                val CDW10: NVME_CDW10_GET_LOG_PAGE get() = memberAt(0L)
                val CDW10_V121: NVME_CDW10_GET_LOG_PAGE_V121 get() = memberAt(0L)
                val CDW10_V13: NVME_CDW10_GET_LOG_PAGE_V13 get() = memberAt(0L)
                val CDW10_V20: NVME_CDW10_GET_LOG_PAGE_V20 get() = memberAt(0L)
            }

            class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(4, 4)

                val CDW14: NVME_CDW14_GET_LOG_PAGE get() = memberAt(0L)
                val CDW14_V20: NVME_CDW14_GET_LOG_PAGE_V20 get() = memberAt(0L)
            }

            val Anonymous1: _Anonymous1_e__Union get() = memberAt(0L)
            val CDW11: NVME_CDW11_GET_LOG_PAGE get() = memberAt(4L)
            val CDW12: NVME_CDW12_GET_LOG_PAGE get() = memberAt(8L)
            val CDW13: NVME_CDW13_GET_LOG_PAGE get() = memberAt(12L)
            val Anonymous2: _Anonymous2_e__Union get() = memberAt(16L)
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _CREATEIOCQ_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_CREATE_IO_QUEUE get() = memberAt(0L)
            val CDW11: NVME_CDW11_CREATE_IO_CQ get() = memberAt(4L)
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _CREATEIOSQ_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_CREATE_IO_QUEUE get() = memberAt(0L)
            val CDW11: NVME_CDW11_CREATE_IO_SQ get() = memberAt(4L)
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _DELETEIOQUEUE_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            val CDW10: NVME_CDW10_DELETE_IO_QUEUE get() = memberAt(0L)
        }

        class _DATASETMANAGEMENT_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_DATASET_MANAGEMENT get() = memberAt(0L)
            val CDW11: NVME_CDW11_DATASET_MANAGEMENT get() = memberAt(4L)
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _SECURITYSEND_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_SECURITY_SEND_RECEIVE get() = memberAt(0L)
            val CDW11: NVME_CDW11_SECURITY_SEND get() = memberAt(4L)
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _SECURITYRECEIVE_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_SECURITY_SEND_RECEIVE get() = memberAt(0L)
            val CDW11: NVME_CDW11_SECURITY_RECEIVE get() = memberAt(4L)
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _FIRMWAREDOWNLOAD_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_FIRMWARE_DOWNLOAD get() = memberAt(0L)
            val CDW11: NVME_CDW11_FIRMWARE_DOWNLOAD get() = memberAt(4L)
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _FIRMWAREACTIVATE_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_FIRMWARE_ACTIVATE get() = memberAt(0L)
            var CDW11: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _FORMATNVM_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_FORMAT_NVM get() = memberAt(0L)
            var CDW11: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _DIRECTIVERECEIVE_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_DIRECTIVE_RECEIVE get() = memberAt(0L)
            val CDW11: NVME_CDW11_DIRECTIVE_RECEIVE get() = memberAt(4L)
            val CDW12: NVME_CDW12_DIRECTIVE_RECEIVE get() = memberAt(8L)
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _DIRECTIVESEND_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_DIRECTIVE_SEND get() = memberAt(0L)
            val CDW11: NVME_CDW11_DIRECTIVE_SEND get() = memberAt(4L)
            val CDW12: NVME_CDW12_DIRECTIVE_SEND get() = memberAt(8L)
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _SANITIZE_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_SANITIZE get() = memberAt(0L)
            val CDW11: NVME_CDW11_SANITIZE get() = memberAt(4L)
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _READWRITE_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            var LBALOW: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var LBAHIGH: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            val CDW12: NVME_CDW12_READ_WRITE get() = memberAt(8L)
            val CDW13: NVME_CDW13_READ_WRITE get() = memberAt(12L)
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            val CDW15: NVME_CDW15_READ_WRITE get() = memberAt(20L)
        }

        class _RESERVATIONACQUIRE_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_RESERVATION_ACQUIRE get() = memberAt(0L)
            var CDW11: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _RESERVATIONREGISTER_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_RESERVATION_REGISTER get() = memberAt(0L)
            var CDW11: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _RESERVATIONRELEASE_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_RESERVATION_RELEASE get() = memberAt(0L)
            var CDW11: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _RESERVATIONREPORT_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_RESERVATION_REPORT get() = memberAt(0L)
            val CDW11: NVME_CDW11_RESERVATION_REPORT get() = memberAt(4L)
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _ZONEMANAGEMENTSEND_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            val CDW1011: NVME_CDW10_ZONE_MANAGEMENT_SEND get() = memberAt(0L)
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            val CDW13: NVME_CDW13_ZONE_MANAGEMENT_SEND get() = memberAt(12L)
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _ZONEMANAGEMENTRECEIVE_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            val CDW1011: NVME_CDW10_ZONE_MANAGEMENT_RECEIVE get() = memberAt(0L)
            var DWORDCOUNT: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            val CDW13: NVME_CDW13_ZONE_MANAGEMENT_RECEIVE get() = memberAt(12L)
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _ZONEAPPEND_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            val CDW1011: NVME_CDW10_ZONE_APPEND get() = memberAt(0L)
            val CDW12: NVME_CDW12_ZONE_APPEND get() = memberAt(8L)
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var ILBRT: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            val CDW15: NVME_CDW15_ZONE_APPEND get() = memberAt(20L)
        }

        class _DEVICESELFTEST_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_DEVICE_SELF_TEST get() = memberAt(0L)
            var CDW11: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _DISCOVERYINFOMGMT_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            val CDW10: NVME_CDW10_DISCOVERY_INFO_MGMT get() = memberAt(0L)
            var CDW11: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _VENDORSPECIFIC_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            var NDT: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var NDM: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            var CDW12: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var CDW14: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            var CDW15: UInt
                get() = memberAt<UIntVar>(20L).value
                set(value) {
                    memberAt<UIntVar>(20L).value = value
                }
        }

        class _VERIFYCOMMAND_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            var LBALOW: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var LBAHIGH: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            val CDW12: NVME_CDW12_VERIFYCOMMAND get() = memberAt(8L)
            var CDW13: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var EILBRT: UInt
                get() = memberAt<UIntVar>(16L).value
                set(value) {
                    memberAt<UIntVar>(16L).value = value
                }
            val CDW15: NVME_CDW15_VERIFY_COMMAND get() = memberAt(20L)
        }

        val GENERAL: _GENERAL_e__Struct get() = memberAt(0L)
        val IDENTIFY: _IDENTIFY_e__Struct get() = memberAt(0L)
        val ABORT: _ABORT_e__Struct get() = memberAt(0L)
        val GETFEATURES: _GETFEATURES_e__Struct get() = memberAt(0L)
        val SETFEATURES: _SETFEATURES_e__Struct get() = memberAt(0L)
        val GETLOGPAGE: _GETLOGPAGE_e__Struct get() = memberAt(0L)
        val CREATEIOCQ: _CREATEIOCQ_e__Struct get() = memberAt(0L)
        val CREATEIOSQ: _CREATEIOSQ_e__Struct get() = memberAt(0L)
        val DELETEIOQUEUE: _DELETEIOQUEUE_e__Struct get() = memberAt(0L)
        val DATASETMANAGEMENT: _DATASETMANAGEMENT_e__Struct get() = memberAt(0L)
        val SECURITYSEND: _SECURITYSEND_e__Struct get() = memberAt(0L)
        val SECURITYRECEIVE: _SECURITYRECEIVE_e__Struct get() = memberAt(0L)
        val FIRMWAREDOWNLOAD: _FIRMWAREDOWNLOAD_e__Struct get() = memberAt(0L)
        val FIRMWAREACTIVATE: _FIRMWAREACTIVATE_e__Struct get() = memberAt(0L)
        val FORMATNVM: _FORMATNVM_e__Struct get() = memberAt(0L)
        val DIRECTIVERECEIVE: _DIRECTIVERECEIVE_e__Struct get() = memberAt(0L)
        val DIRECTIVESEND: _DIRECTIVESEND_e__Struct get() = memberAt(0L)
        val SANITIZE: _SANITIZE_e__Struct get() = memberAt(0L)
        val READWRITE: _READWRITE_e__Struct get() = memberAt(0L)
        val RESERVATIONACQUIRE: _RESERVATIONACQUIRE_e__Struct get() = memberAt(0L)
        val RESERVATIONREGISTER: _RESERVATIONREGISTER_e__Struct get() = memberAt(0L)
        val RESERVATIONRELEASE: _RESERVATIONRELEASE_e__Struct get() = memberAt(0L)
        val RESERVATIONREPORT: _RESERVATIONREPORT_e__Struct get() = memberAt(0L)
        val ZONEMANAGEMENTSEND: _ZONEMANAGEMENTSEND_e__Struct get() = memberAt(0L)
        val ZONEMANAGEMENTRECEIVE: _ZONEMANAGEMENTRECEIVE_e__Struct get() = memberAt(0L)
        val ZONEAPPEND: _ZONEAPPEND_e__Struct get() = memberAt(0L)
        val DEVICESELFTEST: _DEVICESELFTEST_e__Struct get() = memberAt(0L)
        val DISCOVERYINFOMGMT: _DISCOVERYINFOMGMT_e__Struct get() = memberAt(0L)
        val VENDORSPECIFIC: _VENDORSPECIFIC_e__Struct get() = memberAt(0L)
        val VERIFYCOMMAND: _VERIFYCOMMAND_e__Struct get() = memberAt(0L)
    }

    val CDW0: NVME_COMMAND_DWORD0 get() = memberAt(0L)
    var NSID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Reserved0: CPointer<UIntVar> get() = arrayMemberAt(8L)
    var MPTR: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(24L)
    val u: _u_e__Union get() = memberAt(40L)
}

class NVME_COMMAND_DWORD0(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_COMMAND_EFFECTS_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_COMMAND_EFFECTS_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 4)

    val ACS: CPointer<NVME_COMMAND_EFFECTS_DATA> get() = arrayMemberAt(0L)
    val IOCS: CPointer<NVME_COMMAND_EFFECTS_DATA> get() = arrayMemberAt(1024L)
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(2048L)
}

typealias NVME_COMMAND_EFFECT_SBUMISSION_EXECUTION_LIMITS = Int

const val NVME_COMMAND_EFFECT_SBUMISSION_EXECUTION_LIMIT_NONE: Int = 0

const val NVME_COMMAND_EFFECT_SBUMISSION_EXECUTION_LIMIT_SINGLE_PER_NAMESPACE: Int = 1

const val NVME_COMMAND_EFFECT_SBUMISSION_EXECUTION_LIMIT_SINGLE_PER_CONTROLLER: Int = 2

typealias NVME_COMMAND_SET_IDENTIFIERS = Int

const val NVME_COMMAND_SET_NVM: Int = 0

const val NVME_COMMAND_SET_KEY_VALUE: Int = 1

const val NVME_COMMAND_SET_ZONED_NAMESPACE: Int = 2

class NVME_COMMAND_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUshort: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class NVME_COMPLETION_DW0_ASYNC_EVENT_REQUEST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_COMPLETION_DW0_DIRECTIVE_RECEIVE_STREAMS_ALLOCATE_RESOURCES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUlong: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class NVME_COMPLETION_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    class _DW2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 2)

            var SQHD: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var SQID: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUlong: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _DW3_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 2)

            var CID: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            val Status: NVME_COMMAND_STATUS get() = memberAt(2L)
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUlong: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var DW0: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DW1: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val DW2: _DW2_e__Union get() = memberAt(8L)
    val DW3: _DW3_e__Union get() = memberAt(12L)
}

class NVME_COMPLETION_QUEUE_HEAD_DOORBELL(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CONTEXT_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CONTROLLER_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlonglong: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class NVME_CONTROLLER_CONFIGURATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CONTROLLER_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 2)

    var NumberOfIdentifiers: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val ControllerID: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

class NVME_CONTROLLER_MEMORY_BUFFER_LOCATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CONTROLLER_MEMORY_BUFFER_SIZE(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias NVME_CONTROLLER_METADATA_ELEMENT_TYPES = Int

const val NVME_CONTROLLER_METADATA_OPERATING_SYSTEM_CONTROLLER_NAME: Int = 1

const val NVME_CONTROLLER_METADATA_OPERATING_SYSTEM_DRIVER_NAME: Int = 2

const val NVME_CONTROLLER_METADATA_OPERATING_SYSTEM_DRIVER_VERSION: Int = 3

const val NVME_CONTROLLER_METADATA_PREBOOT_CONTROLLER_NAME: Int = 4

const val NVME_CONTROLLER_METADATA_PREBOOT_DRIVER_NAME: Int = 5

const val NVME_CONTROLLER_METADATA_PREBOOT_DRIVER_VERSION: Int = 6

const val NVME_CONTROLLER_METADATA_SYSTEM_PROCESSOR_MODEL: Int = 7

const val NVME_CONTROLLER_METADATA_CHIPSET_DRIVER_NAME: Int = 8

const val NVME_CONTROLLER_METADATA_CHIPSET_DRIVER_VERSION: Int = 9

const val NVME_CONTROLLER_METADATA_OPERATING_SYSTEM_NAME_AND_BUILD: Int = 10

const val NVME_CONTROLLER_METADATA_SYSTEM_PRODUCT_NAME: Int = 11

const val NVME_CONTROLLER_METADATA_FIRMWARE_VERSION: Int = 12

const val NVME_CONTROLLER_METADATA_OPERATING_SYSTEM_DRIVER_FILENAME: Int = 13

const val NVME_CONTROLLER_METADATA_DISPLAY_DRIVER_NAME: Int = 14

const val NVME_CONTROLLER_METADATA_DISPLAY_DRIVER_VERSION: Int = 15

const val NVME_CONTROLLER_METADATA_HOST_DETERMINED_FAILURE_RECORD: Int = 16

class NVME_CONTROLLER_READY_TIMEOUTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 2)

        var CRWMT: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var CRIMT: UShort
            get() = memberAt<UShortVar>(2L).value
            set(value) {
                memberAt<UShortVar>(2L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_CONTROLLER_REGISTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4104, 8)

    val CAP: NVME_CONTROLLER_CAPABILITIES get() = memberAt(0L)
    val VS: NVME_VERSION get() = memberAt(8L)
    var INTMS: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var INTMC: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val CC: NVME_CONTROLLER_CONFIGURATION get() = memberAt(20L)
    var Reserved0: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val CSTS: NVME_CONTROLLER_STATUS get() = memberAt(28L)
    val NSSR: NVME_NVM_SUBSYSTEM_RESET get() = memberAt(32L)
    val AQA: NVME_ADMIN_QUEUE_ATTRIBUTES get() = memberAt(36L)
    val ASQ: NVME_ADMIN_SUBMISSION_QUEUE_BASE_ADDRESS get() = memberAt(40L)
    val ACQ: NVME_ADMIN_COMPLETION_QUEUE_BASE_ADDRESS get() = memberAt(48L)
    val CMBLOC: NVME_CONTROLLER_MEMORY_BUFFER_LOCATION get() = memberAt(56L)
    val CMBSZ: NVME_CONTROLLER_MEMORY_BUFFER_SIZE get() = memberAt(60L)
    val BPINFO: NVME_BOOT_PARTITION_INFORMATION get() = memberAt(64L)
    val Reserved1: CPointer<UIntVar> get() = arrayMemberAt(68L)
    val NSSD: NVME_NVM_SUBSYSTEM_SHUTDOWN get() = memberAt(100L)
    val CRTO: NVME_CONTROLLER_READY_TIMEOUTS get() = memberAt(104L)
    val Reserved2: CPointer<UIntVar> get() = arrayMemberAt(108L)
    val Reserved3: CPointer<UIntVar> get() = arrayMemberAt(3840L)
    val Doorbells: CPointer<UIntVar> get() = arrayMemberAt(4096L)
}

class NVME_CONTROLLER_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias NVME_CONTROLLER_TYPE = Int

const val NvmeCtrlNotReported: Int = 0

const val NvmeCtrlIO: Int = 1

const val NvmeCtrlDiscovery: Int = 2

const val NvmeCtrlAdmin: Int = 3

const val NvmeCtrlReservedMin: Int = 4

const val NvmeCtrlReservedMax: Int = 255

typealias NVME_CPS_VALUE = Int

const val NVME_CPS_NOT_REPORTED: Int = 0

const val NVME_CPS_CONTROLLER_SCOPE: Int = 1

const val NVME_CPS_DOMAIN_SCOPE: Int = 2

const val NVME_CPS_SUBSYSTEM_SCOPE: Int = 3

typealias NVME_CSS_COMMAND_SETS = Int

const val NVME_CSS_NVM_COMMAND_SET: Int = 0

const val NVME_CSS_ALL_SUPPORTED_IO_COMMAND_SET: Int = 6

const val NVME_CSS_ADMIN_COMMAND_SET_ONLY: Int = 7

typealias NVME_CSTS_SHST_SHUTDOWN_STATUS = Int

const val NVME_CSTS_SHST_NO_SHUTDOWN: Int = 0

const val NVME_CSTS_SHST_SHUTDOWN_IN_PROCESS: Int = 1

const val NVME_CSTS_SHST_SHUTDOWN_COMPLETED: Int = 2

typealias NVME_DEALLOCATE_READ_BEHAVIOR = Int

const val NVME_READ_BEHAVIOR_NOT_REPORTED: Int = 0

const val NVME_READ_BEHAVIOR_RETURN_ZERO: Int = 1

const val NVME_READ_BEHAVIOR_RETURN_ONES: Int = 2

class NVME_DEVICE_SELF_TEST_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(564, 1)

    class _CurrentOperation_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _CurrentCompletion_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val CurrentOperation: _CurrentOperation_e__Struct get() = memberAt(0L)
    val CurrentCompletion: _CurrentCompletion_e__Struct get() = memberAt(1L)
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(2L)
    val ResultData: CPointer<NVME_DEVICE_SELF_TEST_RESULT_DATA> get() = arrayMemberAt(4L)
}

class NVME_DEVICE_SELF_TEST_RESULT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    class _Status_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _ValidDiagnostics_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _StatusCodeType_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val Status: _Status_e__Struct get() = memberAt(0L)
    var SegmentNumber: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val ValidDiagnostics: _ValidDiagnostics_e__Struct get() = memberAt(2L)
    var Reserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var POH: ULong
        get() = memberAt<ULongVar>(4L).value
        set(value) {
            memberAt<ULongVar>(4L).value = value
        }
    var NSID: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var FailingLBA: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val StatusCodeType: _StatusCodeType_e__Struct get() = memberAt(24L)
    var StatusCode: UByte
        get() = memberAt<UByteVar>(25L).value
        set(value) {
            memberAt<UByteVar>(25L).value = value
        }
    var VendorSpecific: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
}

class NVME_DIRECTIVE_IDENTIFY_RETURN_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 1)

    val DirectivesSupported: NVME_DIRECTIVE_IDENTIFY_RETURN_PARAMETERS_DESCRIPTOR get() = memberAt(0L)
    val DirectivesEnabled: NVME_DIRECTIVE_IDENTIFY_RETURN_PARAMETERS_DESCRIPTOR get() = memberAt(32L)
}

class NVME_DIRECTIVE_IDENTIFY_RETURN_PARAMETERS_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(1L)
}

typealias NVME_DIRECTIVE_RECEIVE_IDENTIFY_OPERATIONS = Int

const val NVME_DIRECTIVE_RECEIVE_IDENTIFY_OPERATION_RETURN_PARAMETERS: Int = 1

typealias NVME_DIRECTIVE_RECEIVE_STREAMS_OPERATIONS = Int

const val NVME_DIRECTIVE_RECEIVE_STREAMS_OPERATION_RETURN_PARAMETERS: Int = 1

const val NVME_DIRECTIVE_RECEIVE_STREAMS_OPERATION_GET_STATUS: Int = 2

const val NVME_DIRECTIVE_RECEIVE_STREAMS_OPERATION_ALLOCATE_RESOURCES: Int = 3

typealias NVME_DIRECTIVE_SEND_IDENTIFY_OPERATIONS = Int

const val NVME_DIRECTIVE_SEND_IDENTIFY_OPERATION_ENABLE_DIRECTIVE: Int = 1

typealias NVME_DIRECTIVE_SEND_STREAMS_OPERATIONS = Int

const val NVME_DIRECTIVE_SEND_STREAMS_OPERATION_RELEASE_IDENTIFIER: Int = 1

const val NVME_DIRECTIVE_SEND_STREAMS_OPERATION_RELEASE_RESOURCES: Int = 2

class NVME_DIRECTIVE_STREAMS_GET_STATUS_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(131072, 2)

    var OpenStreamCount: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val StreamIdentifiers: CPointer<UShortVar> get() = arrayMemberAt(2L)
}

class NVME_DIRECTIVE_STREAMS_RETURN_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var MSL: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var NSSA: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var NSSO: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(6L)
    var SWS: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var SGS: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var NSA: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
    var NSO: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(26L)
}

typealias NVME_DIRECTIVE_TYPES = Int

const val NVME_DIRECTIVE_TYPE_IDENTIFY: Int = 0

const val NVME_DIRECTIVE_TYPE_STREAMS: Int = 1

class NVME_DISCOVERY_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1024, 2)

    class _TREQ_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUchar: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _EFLAGS_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
        var AsUshort: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var TRTYPE: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ADRFAM: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var SUBTYPE: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    val TREQ: _TREQ_e__Union get() = memberAt(3L)
    var PORTID: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var CNTLID: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var ASQSZ: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val EFLAGS: _EFLAGS_e__Union get() = memberAt(10L)
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(12L)
    val TRSVCID: CPointer<UByteVar> get() = arrayMemberAt(32L)
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(64L)
    val NQN: CPointer<UByteVar> get() = arrayMemberAt(256L)
    val TRADDR: CPointer<UByteVar> get() = arrayMemberAt(512L)
    val TSAS: CPointer<UByteVar> get() = arrayMemberAt(768L)
}

class NVME_DISCOVERY_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1024, 8)

    class _DLPF_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUchar: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var GENCTR: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var NUMREC: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var RECFMT: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    val DLPF: _DLPF_e__Union get() = memberAt(18L)
    var Reserved0: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var TDLPL: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(24L)
}

typealias NVME_DISCOVERY_INFO_ENTITY_TYPES = Int

const val NVME_DISCOVERY_INFO_ENTITY_TYPE_RESERVED: Int = 0

const val NVME_DISCOVERY_INFO_ENTITY_TYPE_HOST: Int = 1

const val NVME_DISCOVERY_INFO_ENTITY_TYPE_DDC: Int = 2

const val NVME_DISCOVERY_INFO_ENTITY_TYPE_CDC: Int = 3

typealias NVME_DISCOVERY_INFO_ENTRY_FORMATS = Int

const val NVME_DISCOVERY_INFO_ENTRY_FORMAT_RESERVED: Int = 0

const val NVME_DISCOVERY_INFO_ENTRY_FORMAT_BASIC: Int = 1

const val NVME_DISCOVERY_INFO_ENTRY_FORMAT_EXTENDED: Int = 2

class NVME_DISCOVERY_INFO_MGMT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1024, 8)

    class _EKTYPE_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
        var AsUshort: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var TDL: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved0: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NUMENT: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ENTFMT: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var ETYPE: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var PORTLCL: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var Reserved1: UByte
        get() = memberAt<UByteVar>(21L).value
        set(value) {
            memberAt<UByteVar>(21L).value = value
        }
    val EKTYPE: _EKTYPE_e__Union get() = memberAt(22L)
    val EID: CPointer<UByteVar> get() = arrayMemberAt(24L)
    val ENAME: CPointer<UByteVar> get() = arrayMemberAt(280L)
    val EVER: CPointer<UByteVar> get() = arrayMemberAt(536L)
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(600L)
}

typealias NVME_DISCOVERY_INFO_MGMT_TASK = Int

const val NVME_DISCOVERY_INFO_MGMT_TASK_REGISTER: Int = 0

const val NVME_DISCOVERY_INFO_MGMT_TASK_DEREGISTER: Int = 1

const val NVME_DISCOVERY_INFO_MGMT_TASK_UPDATE: Int = 2

typealias NVME_DISC_CTRL_TYPE = Int

const val NvmeDiscCtrlTypeUnspecified: Int = 0

const val NvmeDiscCtrlTypeDDC: Int = 1

const val NvmeDiscCtrlTypeCDC: Int = 2

const val NvmeDiscCtrlTypeReserved1: Int = 3

const val NvmeDiscCtrlTypeReservedMax: Int = 255

class NVME_ENDURANCE_GROUP_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 1)

    var Reserved0: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var AvailableSpareThreshold: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var PercentageUsed: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(6L)
    val EnduranceEstimate: CPointer<UByteVar> get() = arrayMemberAt(32L)
    val DataUnitsRead: CPointer<UByteVar> get() = arrayMemberAt(48L)
    val DataUnitsWritten: CPointer<UByteVar> get() = arrayMemberAt(64L)
    val MediaUnitsWritten: CPointer<UByteVar> get() = arrayMemberAt(80L)
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(96L)
}

class NVME_ERROR_INFO_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _ParameterErrorLocation_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var ErrorCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var SQID: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var CMDID: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    val Status: NVME_COMMAND_STATUS get() = memberAt(12L)
    val ParameterErrorLocation: _ParameterErrorLocation_e__Struct get() = memberAt(14L)
    var Lba: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var NameSpace: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var VendorInfoAvailable: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    var TRTYPE: UByte
        get() = memberAt<UByteVar>(29L).value
        set(value) {
            memberAt<UByteVar>(29L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(30L)
    var CommandSpecificInfo: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var TransportTypeSpecificInfo: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(42L)
}

class NVME_ERROR_INJECTION_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 2)

    class _Flags_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUchar: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val Flags: _Flags_e__Union get() = memberAt(0L)
    var Reserved1: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var ErrorInjectionType: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val ErrorInjectionTypeSpecific: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

typealias NVME_ERROR_INJECTION_TYPES = Int

const val NVME_ERROR_INJECTION_TYPE_RESERVED0: Int = 0

const val NVME_ERROR_INJECTION_TYPE_DEVICE_PANIC_CPU_CONTROLLER_HANG: Int = 1

const val NVME_ERROR_INJECTION_TYPE_DEVICE_PANIC_NAND_HANG: Int = 2

const val NVME_ERROR_INJECTION_TYPE_DEVICE_PANIC_PLP_DEFECT: Int = 3

const val NVME_ERROR_INJECTION_TYPE_DEVICE_PANIC_LOGICAL_FW_ERROR: Int = 4

const val NVME_ERROR_INJECTION_TYPE_DEVICE_PANIC_DRAM_CORRUPTION_CRITICAL: Int = 5

const val NVME_ERROR_INJECTION_TYPE_DEVICE_PANIC_DRAM_CORRUPTION_NONCRITICAL: Int = 6

const val NVME_ERROR_INJECTION_TYPE_DEVICE_PANIC_NAND_CORRUPTION: Int = 7

const val NVME_ERROR_INJECTION_TYPE_DEVICE_PANIC_SRAM_CORRUPTION: Int = 8

const val NVME_ERROR_INJECTION_TYPE_DEVICE_PANIC_HW_MALFUNCTION: Int = 9

const val NVME_ERROR_INJECTION_TYPE_RESERVED1: Int = 10

const val NVME_ERROR_INJECTION_TYPE_MAX: Int = 65535

class NVME_EXTENDED_ATTR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var EXATTYPE: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var EXATLEN: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val EXATVAL: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

typealias NVME_EXTENDED_ATTR_TYPE = Int

const val NvmeExtAttrReserved0: Int = 0

const val NvmeExtAttrHostId: Int = 1

const val NvmeExtAttrAdminLabelAscii: Int = 2

const val NvmeExtAttrAdminLabelUtf8: Int = 3

const val NvmeExtAttrReservedStart: Int = 4

const val NvmeExtAttrReservedEnd: Int = 65279

const val NvmeExtAttrVendorStart: Int = 65280

const val NvmeExtAttrVendorEnd: Int = 65535

class NVME_EXTENDED_DISCOVERY_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1032, 4)

    class _TREQ_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUchar: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _EFLAGS_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
        var AsUshort: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var TRTYPE: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ADRFAM: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var SUBTYPE: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    val TREQ: _TREQ_e__Union get() = memberAt(3L)
    var PORTID: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var CNTLID: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var ASQSZ: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val EFLAGS: _EFLAGS_e__Union get() = memberAt(10L)
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(12L)
    val TRSVCID: CPointer<UByteVar> get() = arrayMemberAt(32L)
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(64L)
    val NQN: CPointer<UByteVar> get() = arrayMemberAt(256L)
    val TRADDR: CPointer<UByteVar> get() = arrayMemberAt(512L)
    val TSAS: CPointer<UByteVar> get() = arrayMemberAt(768L)
    var TEL: UInt
        get() = memberAt<UIntVar>(1024L).value
        set(value) {
            memberAt<UIntVar>(1024L).value = value
        }
    var NUMEXAT: UShort
        get() = memberAt<UShortVar>(1028L).value
        set(value) {
            memberAt<UShortVar>(1028L).value = value
        }
    var Reserved2: UShort
        get() = memberAt<UShortVar>(1030L).value
        set(value) {
            memberAt<UShortVar>(1030L).value = value
        }
}

class NVME_EXTENDED_REPORT_ZONE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 8)

    var ZoneCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val Reserved: CPointer<ULongVar> get() = arrayMemberAt(8L)
    val Desc: CPointer<NVME_ZONE_EXTENDED_REPORT_ZONE_DESC> get() = arrayMemberAt(64L)
}

typealias NVME_FABRICS_COMMAND_TYPE = Int

const val NVME_FABRICS_COMMAND_PROPERTY_SET: Int = 0

const val NVME_FABRICS_COMMAND_CONNECT: Int = 1

const val NVME_FABRICS_COMMAND_PROPERTY_GET: Int = 4

const val NVME_FABRICS_COMMAND_AUTH_SEND: Int = 5

const val NVME_FABRICS_COMMAND_AUTH_RECV: Int = 6

const val NVME_FABRICS_COMMAND_DISCONNECT: Int = 8

typealias NVME_FEATURES = Int

const val NVME_FEATURE_ARBITRATION: Int = 1

const val NVME_FEATURE_POWER_MANAGEMENT: Int = 2

const val NVME_FEATURE_LBA_RANGE_TYPE: Int = 3

const val NVME_FEATURE_TEMPERATURE_THRESHOLD: Int = 4

const val NVME_FEATURE_ERROR_RECOVERY: Int = 5

const val NVME_FEATURE_VOLATILE_WRITE_CACHE: Int = 6

const val NVME_FEATURE_NUMBER_OF_QUEUES: Int = 7

const val NVME_FEATURE_INTERRUPT_COALESCING: Int = 8

const val NVME_FEATURE_INTERRUPT_VECTOR_CONFIG: Int = 9

const val NVME_FEATURE_WRITE_ATOMICITY: Int = 10

const val NVME_FEATURE_ASYNC_EVENT_CONFIG: Int = 11

const val NVME_FEATURE_AUTONOMOUS_POWER_STATE_TRANSITION: Int = 12

const val NVME_FEATURE_HOST_MEMORY_BUFFER: Int = 13

const val NVME_FEATURE_TIMESTAMP: Int = 14

const val NVME_FEATURE_KEEP_ALIVE: Int = 15

const val NVME_FEATURE_HOST_CONTROLLED_THERMAL_MANAGEMENT: Int = 16

const val NVME_FEATURE_NONOPERATIONAL_POWER_STATE: Int = 17

const val NVME_FEATURE_READ_RECOVERY_LEVEL_CONFIG: Int = 18

const val NVME_FEATURE_PREDICTABLE_LATENCY_MODE_CONFIG: Int = 19

const val NVME_FEATURE_PREDICTABLE_LATENCY_MODE_WINDOW: Int = 20

const val NVME_FEATURE_LBA_STATUS_INFORMATION_REPORT_INTERVAL: Int = 21

const val NVME_FEATURE_HOST_BEHAVIOR_SUPPORT: Int = 22

const val NVME_FEATURE_SANITIZE_CONFIG: Int = 23

const val NVME_FEATURE_ENDURANCE_GROUP_EVENT_CONFIG: Int = 24

const val NVME_FEATURE_IO_COMMAND_SET_PROFILE: Int = 25

const val NVME_FEATURE_ENHANCED_CONTROLLER_METADATA: Int = 125

const val NVME_FEATURE_CONTROLLER_METADATA: Int = 126

const val NVME_FEATURE_NAMESPACE_METADATA: Int = 127

const val NVME_FEATURE_NVM_SOFTWARE_PROGRESS_MARKER: Int = 128

const val NVME_FEATURE_NVM_HOST_IDENTIFIER: Int = 129

const val NVME_FEATURE_NVM_RESERVATION_NOTIFICATION_MASK: Int = 130

const val NVME_FEATURE_NVM_RESERVATION_PERSISTANCE: Int = 131

const val NVME_FEATURE_NVM_NAMESPACE_WRITE_PROTECTION_CONFIG: Int = 132

const val NVME_FEATURE_ERROR_INJECTION: Int = 192

const val NVME_FEATURE_CLEAR_FW_UPDATE_HISTORY: Int = 193

const val NVME_FEATURE_READONLY_WRITETHROUGH_MODE: Int = 194

const val NVME_FEATURE_CLEAR_PCIE_CORRECTABLE_ERROR_COUNTERS: Int = 195

const val NVME_FEATURE_ENABLE_IEEE1667_SILO: Int = 196

const val NVME_FEATURE_LATENCY_MONITOR: Int = 197

const val NVME_FEATURE_PLP_HEALTH_CHECK_INTERVAL: Int = 198

const val NVME_FEATURE_DSSD_POWER_STATE: Int = 199

class NVME_FEATURE_HOST_IDENTIFIER_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val HOSTID: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class NVME_FEATURE_HOST_METADATA_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 1)

    var NumberOfMetadataElementDescriptors: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Reserved0: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val MetadataElementDescriptors: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class NVME_FEATURE_IDENTIFIERS_EFFECTS_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1024, 4)

    val FeatureIdentifierSupported: CPointer<NVME_FID_SUPPORTED_AND_EFFECTS> get() = arrayMemberAt(0L)
}

typealias NVME_FEATURE_VALUE_CODES = Int

const val NVME_FEATURE_VALUE_CURRENT: Int = 0

const val NVME_FEATURE_VALUE_DEFAULT: Int = 1

const val NVME_FEATURE_VALUE_SAVED: Int = 2

const val NVME_FEATURE_VALUE_SUPPORTED_CAPABILITIES: Int = 3

class NVME_FID_SUPPORTED_AND_EFFECTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias NVME_FIRMWARE_ACTIVATE_ACTIONS = Int

const val NVME_FIRMWARE_ACTIVATE_ACTION_DOWNLOAD_TO_SLOT: Int = 0

const val NVME_FIRMWARE_ACTIVATE_ACTION_DOWNLOAD_TO_SLOT_AND_ACTIVATE: Int = 1

const val NVME_FIRMWARE_ACTIVATE_ACTION_ACTIVATE: Int = 2

const val NVME_FIRMWARE_ACTIVATE_ACTION_DOWNLOAD_TO_SLOT_AND_ACTIVATE_IMMEDIATE: Int = 3

const val NVME_FIRMWARE_ACTIVATE_ACTION_REPLACE_BOOT_PARTITION: Int = 6

const val NVME_FIRMWARE_ACTIVATE_ACTION_ACTIVATE_BOOT_PARTITION: Int = 7

class NVME_FIRMWARE_SLOT_INFO_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 8)

    class _AFI_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val AFI: _AFI_e__Struct get() = memberAt(0L)
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(1L)
    val FRS: CPointer<ULongVar> get() = arrayMemberAt(8L)
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(64L)
}

typealias NVME_FUSED_OPERATION_CODES = Int

const val NVME_FUSED_OPERATION_NORMAL: Int = 0

const val NVME_FUSED_OPERATION_FIRST_CMD: Int = 1

const val NVME_FUSED_OPERATION_SECOND_CMD: Int = 2

class NVME_GET_FEATURE_TIMESTAMP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUlonglong: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class NVME_HEALTH_INFO_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 4)

    class _CriticalWarning_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUchar: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val CriticalWarning: _CriticalWarning_e__Union get() = memberAt(0L)
    val Temperature: CPointer<UByteVar> get() = arrayMemberAt(1L)
    var AvailableSpare: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var AvailableSpareThreshold: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var PercentageUsed: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(6L)
    val DataUnitRead: CPointer<UByteVar> get() = arrayMemberAt(32L)
    val DataUnitWritten: CPointer<UByteVar> get() = arrayMemberAt(48L)
    val HostReadCommands: CPointer<UByteVar> get() = arrayMemberAt(64L)
    val HostWrittenCommands: CPointer<UByteVar> get() = arrayMemberAt(80L)
    val ControllerBusyTime: CPointer<UByteVar> get() = arrayMemberAt(96L)
    val PowerCycle: CPointer<UByteVar> get() = arrayMemberAt(112L)
    val PowerOnHours: CPointer<UByteVar> get() = arrayMemberAt(128L)
    val UnsafeShutdowns: CPointer<UByteVar> get() = arrayMemberAt(144L)
    val MediaErrors: CPointer<UByteVar> get() = arrayMemberAt(160L)
    val ErrorInfoLogEntryCount: CPointer<UByteVar> get() = arrayMemberAt(176L)
    var WarningCompositeTemperatureTime: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
    var CriticalCompositeTemperatureTime: UInt
        get() = memberAt<UIntVar>(196L).value
        set(value) {
            memberAt<UIntVar>(196L).value = value
        }
    var TemperatureSensor1: UShort
        get() = memberAt<UShortVar>(200L).value
        set(value) {
            memberAt<UShortVar>(200L).value = value
        }
    var TemperatureSensor2: UShort
        get() = memberAt<UShortVar>(202L).value
        set(value) {
            memberAt<UShortVar>(202L).value = value
        }
    var TemperatureSensor3: UShort
        get() = memberAt<UShortVar>(204L).value
        set(value) {
            memberAt<UShortVar>(204L).value = value
        }
    var TemperatureSensor4: UShort
        get() = memberAt<UShortVar>(206L).value
        set(value) {
            memberAt<UShortVar>(206L).value = value
        }
    var TemperatureSensor5: UShort
        get() = memberAt<UShortVar>(208L).value
        set(value) {
            memberAt<UShortVar>(208L).value = value
        }
    var TemperatureSensor6: UShort
        get() = memberAt<UShortVar>(210L).value
        set(value) {
            memberAt<UShortVar>(210L).value = value
        }
    var TemperatureSensor7: UShort
        get() = memberAt<UShortVar>(212L).value
        set(value) {
            memberAt<UShortVar>(212L).value = value
        }
    var TemperatureSensor8: UShort
        get() = memberAt<UShortVar>(214L).value
        set(value) {
            memberAt<UShortVar>(214L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(216L)
}

class NVME_HOST_BEHAVIOR_SUPPORT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 1)

    var ACRE: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ETDAS: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var LBAFEE: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(3L)
}

class NVME_HOST_MEMORY_BUFFER_DESCRIPTOR_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var BADD: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var BSIZE: UInt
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

typealias NVME_HOST_METADATA_ELEMENT_ACTIONS = Int

const val NVME_HOST_METADATA_ADD_REPLACE_ENTRY: Int = 0

const val NVME_HOST_METADATA_DELETE_ENTRY_MULTIPLE: Int = 1

const val NVME_HOST_METADATA_ADD_ENTRY_MULTIPLE: Int = 2

class NVME_HOST_METADATA_ELEMENT_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val EVAL: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

typealias NVME_IDENTIFIER_TYPE = Int

const val NVME_IDENTIFIER_TYPE_EUI64: Int = 1

const val NVME_IDENTIFIER_TYPE_NGUID: Int = 2

const val NVME_IDENTIFIER_TYPE_UUID: Int = 3

const val NVME_IDENTIFIER_TYPE_CSI: Int = 4

typealias NVME_IDENTIFIER_TYPE_LENGTH = Int

const val NVME_IDENTIFIER_TYPE_EUI64_LENGTH: Int = 8

const val NVME_IDENTIFIER_TYPE_NGUID_LENGTH: Int = 16

const val NVME_IDENTIFIER_TYPE_UUID_LENGTH: Int = 16

const val NVME_IDENTIFIER_TYPE_CSI_LENGTH: Int = 1

typealias NVME_IDENTIFY_CNS_CODES = Int

const val NVME_IDENTIFY_CNS_SPECIFIC_NAMESPACE: Int = 0

const val NVME_IDENTIFY_CNS_CONTROLLER: Int = 1

const val NVME_IDENTIFY_CNS_ACTIVE_NAMESPACES: Int = 2

const val NVME_IDENTIFY_CNS_DESCRIPTOR_NAMESPACE: Int = 3

const val NVME_IDENTIFY_CNS_NVM_SET: Int = 4

const val NVME_IDENTIFY_CNS_SPECIFIC_NAMESPACE_IO_COMMAND_SET: Int = 5

const val NVME_IDENTIFY_CNS_SPECIFIC_CONTROLLER_IO_COMMAND_SET: Int = 6

const val NVME_IDENTIFY_CNS_ACTIVE_NAMESPACE_LIST_IO_COMMAND_SET: Int = 7

const val NVME_IDENTIFY_CNS_ALLOCATED_NAMESPACE_LIST: Int = 16

const val NVME_IDENTIFY_CNS_ALLOCATED_NAMESPACE: Int = 17

const val NVME_IDENTIFY_CNS_CONTROLLER_LIST_OF_NSID: Int = 18

const val NVME_IDENTIFY_CNS_CONTROLLER_LIST_OF_NVM_SUBSYSTEM: Int = 19

const val NVME_IDENTIFY_CNS_PRIMARY_CONTROLLER_CAPABILITIES: Int = 20

const val NVME_IDENTIFY_CNS_SECONDARY_CONTROLLER_LIST: Int = 21

const val NVME_IDENTIFY_CNS_NAMESPACE_GRANULARITY_LIST: Int = 22

const val NVME_IDENTIFY_CNS_UUID_LIST: Int = 23

const val NVME_IDENTIFY_CNS_DOMAIN_LIST: Int = 24

const val NVME_IDENTIFY_CNS_ENDURANCE_GROUP_LIST: Int = 25

const val NVME_IDENTIFY_CNS_ALLOCATED_NAMSPACE_LIST_IO_COMMAND_SET: Int = 26

const val NVME_IDENTIFY_CNS_ALLOCATED_NAMESPACE_IO_COMMAND_SET: Int = 27

const val NVME_IDENTIFY_CNS_IO_COMMAND_SET: Int = 28

class NVME_IDENTIFY_CONTROLLER_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 4)

    class _CMIC_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _OAES_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _CTRATT_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _RRLS_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    class _OACS_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    class _FRMW_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _LPA_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _AVSCC_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _APSTA_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _RPMBS_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _HCTMA_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    class _SANICAP_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _ANACAP_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _SQES_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _CQES_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _ONCS_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    class _FUSES_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    class _FNA_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _VWC_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _NVSCC_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _NWPC_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _SGLS_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _FCATT_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _OFCS_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var VID: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var SSVID: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val SN: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val MN: CPointer<UByteVar> get() = arrayMemberAt(24L)
    val FR: CPointer<UByteVar> get() = arrayMemberAt(64L)
    var RAB: UByte
        get() = memberAt<UByteVar>(72L).value
        set(value) {
            memberAt<UByteVar>(72L).value = value
        }
    val IEEE: CPointer<UByteVar> get() = arrayMemberAt(73L)
    val CMIC: _CMIC_e__Struct get() = memberAt(76L)
    var MDTS: UByte
        get() = memberAt<UByteVar>(77L).value
        set(value) {
            memberAt<UByteVar>(77L).value = value
        }
    var CNTLID: UShort
        get() = memberAt<UShortVar>(78L).value
        set(value) {
            memberAt<UShortVar>(78L).value = value
        }
    var VER: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var RTD3R: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var RTD3E: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    val OAES: _OAES_e__Struct get() = memberAt(92L)
    val CTRATT: _CTRATT_e__Struct get() = memberAt(96L)
    val RRLS: _RRLS_e__Struct get() = memberAt(100L)
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(102L)
    var CNTRLTYPE: UByte
        get() = memberAt<UByteVar>(111L).value
        set(value) {
            memberAt<UByteVar>(111L).value = value
        }
    val FGUID: CPointer<UByteVar> get() = arrayMemberAt(112L)
    var CRDT1: UShort
        get() = memberAt<UShortVar>(128L).value
        set(value) {
            memberAt<UShortVar>(128L).value = value
        }
    var CRDT2: UShort
        get() = memberAt<UShortVar>(130L).value
        set(value) {
            memberAt<UShortVar>(130L).value = value
        }
    var CRDT3: UShort
        get() = memberAt<UShortVar>(132L).value
        set(value) {
            memberAt<UShortVar>(132L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(134L)
    val ReservedForManagement: CPointer<UByteVar> get() = arrayMemberAt(240L)
    var NVMSR: UByte
        get() = memberAt<UByteVar>(253L).value
        set(value) {
            memberAt<UByteVar>(253L).value = value
        }
    var VWCI: UByte
        get() = memberAt<UByteVar>(254L).value
        set(value) {
            memberAt<UByteVar>(254L).value = value
        }
    var MEC: UByte
        get() = memberAt<UByteVar>(255L).value
        set(value) {
            memberAt<UByteVar>(255L).value = value
        }
    val OACS: _OACS_e__Struct get() = memberAt(256L)
    var ACL: UByte
        get() = memberAt<UByteVar>(258L).value
        set(value) {
            memberAt<UByteVar>(258L).value = value
        }
    var AERL: UByte
        get() = memberAt<UByteVar>(259L).value
        set(value) {
            memberAt<UByteVar>(259L).value = value
        }
    val FRMW: _FRMW_e__Struct get() = memberAt(260L)
    val LPA: _LPA_e__Struct get() = memberAt(261L)
    var ELPE: UByte
        get() = memberAt<UByteVar>(262L).value
        set(value) {
            memberAt<UByteVar>(262L).value = value
        }
    var NPSS: UByte
        get() = memberAt<UByteVar>(263L).value
        set(value) {
            memberAt<UByteVar>(263L).value = value
        }
    val AVSCC: _AVSCC_e__Struct get() = memberAt(264L)
    val APSTA: _APSTA_e__Struct get() = memberAt(265L)
    var WCTEMP: UShort
        get() = memberAt<UShortVar>(266L).value
        set(value) {
            memberAt<UShortVar>(266L).value = value
        }
    var CCTEMP: UShort
        get() = memberAt<UShortVar>(268L).value
        set(value) {
            memberAt<UShortVar>(268L).value = value
        }
    var MTFA: UShort
        get() = memberAt<UShortVar>(270L).value
        set(value) {
            memberAt<UShortVar>(270L).value = value
        }
    var HMPRE: UInt
        get() = memberAt<UIntVar>(272L).value
        set(value) {
            memberAt<UIntVar>(272L).value = value
        }
    var HMMIN: UInt
        get() = memberAt<UIntVar>(276L).value
        set(value) {
            memberAt<UIntVar>(276L).value = value
        }
    val TNVMCAP: CPointer<UByteVar> get() = arrayMemberAt(280L)
    val UNVMCAP: CPointer<UByteVar> get() = arrayMemberAt(296L)
    val RPMBS: _RPMBS_e__Struct get() = memberAt(312L)
    var EDSTT: UShort
        get() = memberAt<UShortVar>(316L).value
        set(value) {
            memberAt<UShortVar>(316L).value = value
        }
    var DSTO: UByte
        get() = memberAt<UByteVar>(318L).value
        set(value) {
            memberAt<UByteVar>(318L).value = value
        }
    var FWUG: UByte
        get() = memberAt<UByteVar>(319L).value
        set(value) {
            memberAt<UByteVar>(319L).value = value
        }
    var KAS: UShort
        get() = memberAt<UShortVar>(320L).value
        set(value) {
            memberAt<UShortVar>(320L).value = value
        }
    val HCTMA: _HCTMA_e__Struct get() = memberAt(322L)
    var MNTMT: UShort
        get() = memberAt<UShortVar>(324L).value
        set(value) {
            memberAt<UShortVar>(324L).value = value
        }
    var MXTMT: UShort
        get() = memberAt<UShortVar>(326L).value
        set(value) {
            memberAt<UShortVar>(326L).value = value
        }
    val SANICAP: _SANICAP_e__Struct get() = memberAt(328L)
    var HMMINDS: UInt
        get() = memberAt<UIntVar>(332L).value
        set(value) {
            memberAt<UIntVar>(332L).value = value
        }
    var HMMAXD: UShort
        get() = memberAt<UShortVar>(336L).value
        set(value) {
            memberAt<UShortVar>(336L).value = value
        }
    var NSETIDMAX: UShort
        get() = memberAt<UShortVar>(338L).value
        set(value) {
            memberAt<UShortVar>(338L).value = value
        }
    var ENDGIDMAX: UShort
        get() = memberAt<UShortVar>(340L).value
        set(value) {
            memberAt<UShortVar>(340L).value = value
        }
    var ANATT: UByte
        get() = memberAt<UByteVar>(342L).value
        set(value) {
            memberAt<UByteVar>(342L).value = value
        }
    val ANACAP: _ANACAP_e__Struct get() = memberAt(343L)
    var ANAGRPMAX: UInt
        get() = memberAt<UIntVar>(344L).value
        set(value) {
            memberAt<UIntVar>(344L).value = value
        }
    var NANAGRPID: UInt
        get() = memberAt<UIntVar>(348L).value
        set(value) {
            memberAt<UIntVar>(348L).value = value
        }
    var PELS: UInt
        get() = memberAt<UIntVar>(352L).value
        set(value) {
            memberAt<UIntVar>(352L).value = value
        }
    var DomainId: UShort
        get() = memberAt<UShortVar>(356L).value
        set(value) {
            memberAt<UShortVar>(356L).value = value
        }
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(358L)
    val MEGCAP: CPointer<UByteVar> get() = arrayMemberAt(368L)
    var TMPTHHA: UByte
        get() = memberAt<UByteVar>(384L).value
        set(value) {
            memberAt<UByteVar>(384L).value = value
        }
    var Reserved3: UByte
        get() = memberAt<UByteVar>(385L).value
        set(value) {
            memberAt<UByteVar>(385L).value = value
        }
    var CQT: UShort
        get() = memberAt<UShortVar>(386L).value
        set(value) {
            memberAt<UShortVar>(386L).value = value
        }
    val Reserved4: CPointer<UByteVar> get() = arrayMemberAt(388L)
    val SQES: _SQES_e__Struct get() = memberAt(512L)
    val CQES: _CQES_e__Struct get() = memberAt(513L)
    var MAXCMD: UShort
        get() = memberAt<UShortVar>(514L).value
        set(value) {
            memberAt<UShortVar>(514L).value = value
        }
    var NN: UInt
        get() = memberAt<UIntVar>(516L).value
        set(value) {
            memberAt<UIntVar>(516L).value = value
        }
    val ONCS: _ONCS_e__Struct get() = memberAt(520L)
    val FUSES: _FUSES_e__Struct get() = memberAt(522L)
    val FNA: _FNA_e__Struct get() = memberAt(524L)
    val VWC: _VWC_e__Struct get() = memberAt(525L)
    var AWUN: UShort
        get() = memberAt<UShortVar>(526L).value
        set(value) {
            memberAt<UShortVar>(526L).value = value
        }
    var AWUPF: UShort
        get() = memberAt<UShortVar>(528L).value
        set(value) {
            memberAt<UShortVar>(528L).value = value
        }
    val NVSCC: _NVSCC_e__Struct get() = memberAt(530L)
    val NWPC: _NWPC_e__Struct get() = memberAt(531L)
    var ACWU: UShort
        get() = memberAt<UShortVar>(532L).value
        set(value) {
            memberAt<UShortVar>(532L).value = value
        }
    var CopyDescFormats: UShort
        get() = memberAt<UShortVar>(534L).value
        set(value) {
            memberAt<UShortVar>(534L).value = value
        }
    val SGLS: _SGLS_e__Struct get() = memberAt(536L)
    var MNAN: UInt
        get() = memberAt<UIntVar>(540L).value
        set(value) {
            memberAt<UIntVar>(540L).value = value
        }
    val MAXDNA: CPointer<UByteVar> get() = arrayMemberAt(544L)
    var MAXCNA: UInt
        get() = memberAt<UIntVar>(560L).value
        set(value) {
            memberAt<UIntVar>(560L).value = value
        }
    val Reserved6: CPointer<UByteVar> get() = arrayMemberAt(564L)
    val SUBNQN: CPointer<UByteVar> get() = arrayMemberAt(768L)
    val Reserved7: CPointer<UByteVar> get() = arrayMemberAt(1024L)
    var IOCCSZ: UInt
        get() = memberAt<UIntVar>(1792L).value
        set(value) {
            memberAt<UIntVar>(1792L).value = value
        }
    var IORCSZ: UInt
        get() = memberAt<UIntVar>(1796L).value
        set(value) {
            memberAt<UIntVar>(1796L).value = value
        }
    var ICDOFF: UShort
        get() = memberAt<UShortVar>(1800L).value
        set(value) {
            memberAt<UShortVar>(1800L).value = value
        }
    val FCATT: _FCATT_e__Struct get() = memberAt(1802L)
    var MSDBD: UByte
        get() = memberAt<UByteVar>(1803L).value
        set(value) {
            memberAt<UByteVar>(1803L).value = value
        }
    val OFCS: _OFCS_e__Struct get() = memberAt(1804L)
    var DCTYPE: UByte
        get() = memberAt<UByteVar>(1806L).value
        set(value) {
            memberAt<UByteVar>(1806L).value = value
        }
    val Reserved8: CPointer<UByteVar> get() = arrayMemberAt(1807L)
    val PDS: CPointer<NVME_POWER_STATE_DESC> get() = arrayMemberAt(2048L)
    val VS: CPointer<UByteVar> get() = arrayMemberAt(3072L)
}

class NVME_IDENTIFY_IO_COMMAND_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 8)

    val IOCommandSetVector: CPointer<IO_COMMAND_SET_VECTOR> get() = arrayMemberAt(0L)
}

class NVME_IDENTIFY_NAMESPACE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 8)

    class _NSFEAT_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _FLBAS_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _MC_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _DPC_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _DPS_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _NMIC_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _FPI_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _DLFEAT_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _NSATTR_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var NSZE: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var NCAP: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var NUSE: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val NSFEAT: _NSFEAT_e__Struct get() = memberAt(24L)
    var NLBAF: UByte
        get() = memberAt<UByteVar>(25L).value
        set(value) {
            memberAt<UByteVar>(25L).value = value
        }
    val FLBAS: _FLBAS_e__Struct get() = memberAt(26L)
    val MC: _MC_e__Struct get() = memberAt(27L)
    val DPC: _DPC_e__Struct get() = memberAt(28L)
    val DPS: _DPS_e__Struct get() = memberAt(29L)
    val NMIC: _NMIC_e__Struct get() = memberAt(30L)
    val RESCAP: NVM_RESERVATION_CAPABILITIES get() = memberAt(31L)
    val FPI: _FPI_e__Struct get() = memberAt(32L)
    val DLFEAT: _DLFEAT_e__Struct get() = memberAt(33L)
    var NAWUN: UShort
        get() = memberAt<UShortVar>(34L).value
        set(value) {
            memberAt<UShortVar>(34L).value = value
        }
    var NAWUPF: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
    var NACWU: UShort
        get() = memberAt<UShortVar>(38L).value
        set(value) {
            memberAt<UShortVar>(38L).value = value
        }
    var NABSN: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var NABO: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
    var NABSPF: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var NOIOB: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    val NVMCAP: CPointer<UByteVar> get() = arrayMemberAt(48L)
    var NPWG: UShort
        get() = memberAt<UShortVar>(64L).value
        set(value) {
            memberAt<UShortVar>(64L).value = value
        }
    var NPWA: UShort
        get() = memberAt<UShortVar>(66L).value
        set(value) {
            memberAt<UShortVar>(66L).value = value
        }
    var NPDG: UShort
        get() = memberAt<UShortVar>(68L).value
        set(value) {
            memberAt<UShortVar>(68L).value = value
        }
    var NPDA: UShort
        get() = memberAt<UShortVar>(70L).value
        set(value) {
            memberAt<UShortVar>(70L).value = value
        }
    var NOWS: UShort
        get() = memberAt<UShortVar>(72L).value
        set(value) {
            memberAt<UShortVar>(72L).value = value
        }
    var MSSRL: UShort
        get() = memberAt<UShortVar>(74L).value
        set(value) {
            memberAt<UShortVar>(74L).value = value
        }
    var MCL: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var MSRC: UByte
        get() = memberAt<UByteVar>(80L).value
        set(value) {
            memberAt<UByteVar>(80L).value = value
        }
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(81L)
    var ANAGRPID: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    val Reserved3: CPointer<UByteVar> get() = arrayMemberAt(96L)
    val NSATTR: _NSATTR_e__Struct get() = memberAt(99L)
    var NVMSETID: UShort
        get() = memberAt<UShortVar>(100L).value
        set(value) {
            memberAt<UShortVar>(100L).value = value
        }
    var ENDGID: UShort
        get() = memberAt<UShortVar>(102L).value
        set(value) {
            memberAt<UShortVar>(102L).value = value
        }
    val NGUID: CPointer<UByteVar> get() = arrayMemberAt(104L)
    val EUI64: CPointer<UByteVar> get() = arrayMemberAt(120L)
    val LBAF: CPointer<NVME_LBA_FORMAT> get() = arrayMemberAt(128L)
    val VS: CPointer<UByteVar> get() = arrayMemberAt(384L)
}

class NVME_IDENTIFY_NAMESPACE_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5, 1)

    var NIDT: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var NIDL: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(2L)
    val NID: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class NVME_IDENTIFY_NVM_SPECIFIC_CONTROLLER_IO_COMMAND_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 8)

    var VSL: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var WZSL: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var WUSL: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var DMRL: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var DMRSL: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var DMSL: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class NVME_IDENTIFY_SPECIFIC_NAMESPACE_IO_COMMAND_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 8)

    class _ZOC_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    class _OZCS_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    val ZOC: _ZOC_e__Struct get() = memberAt(0L)
    val OZCS: _OZCS_e__Struct get() = memberAt(2L)
    var MAR: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MOR: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var RRL: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var FRL: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(20L)
    val LBAEF: CPointer<NVME_LBA_ZONE_FORMAT> get() = arrayMemberAt(2816L)
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(3072L)
    val VS: CPointer<UByteVar> get() = arrayMemberAt(3840L)
}

class NVME_IDENTIFY_ZNS_SPECIFIC_CONTROLLER_IO_COMMAND_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 1)

    var ZASL: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(1L)
}

class NVME_LATENCY_MONITORING_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 1)

    var ActiveBucketTimerThreshold: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ActiveThresholdA: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var ActiveThresholdB: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var ActiveThresholdC: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var ActiveThresholdD: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var ActiveLatencyConfig: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var ActiveLatencyMinimumWindow: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var DebugLogTriggerEnable: UShort
        get() = memberAt<UShortVar>(9L).value
        set(value) {
            memberAt<UShortVar>(9L).value = value
        }
    var DiscardDebugLog: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var LatencyMonitorFeatureEnable: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(13L)
}

class NVME_LBA_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 2)

        var MS: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var LBADS: UByte
            get() = memberAt<UByteVar>(2L).value
            set(value) {
                memberAt<UByteVar>(2L).value = value
            }
        var _bitfield: UByte
            get() = memberAt<UByteVar>(3L).value
            set(value) {
                memberAt<UByteVar>(3L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_LBA_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val Attributes: NVME_CONTEXT_ATTRIBUTES get() = memberAt(0L)
    var LogicalBlockCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var StartingLBA: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class NVME_LBA_RANGET_TYPE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _Attributes_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var Type: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Attributes: _Attributes_e__Struct get() = memberAt(1L)
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(2L)
    var SLBA: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var NLB: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val GUID: CPointer<UByteVar> get() = arrayMemberAt(32L)
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(48L)
}

typealias NVME_LBA_RANGE_TYPES = Int

const val NVME_LBA_RANGE_TYPE_RESERVED: Int = 0

const val NVME_LBA_RANGE_TYPE_FILESYSTEM: Int = 1

const val NVME_LBA_RANGE_TYPE_RAID: Int = 2

const val NVME_LBA_RANGE_TYPE_CACHE: Int = 3

const val NVME_LBA_RANGE_TYPE_PAGE_SWAP_FILE: Int = 4

class NVME_LBA_ZONE_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ZoneSize: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var ZDES: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(9L)
}

class NVME_LID_SPECIFIC_PERSISTENT_EVENT_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class NVME_LID_SUPPORTED_AND_EFFECTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias NVME_LOG_PAGES = Int

const val NVME_LOG_PAGE_SUPPORTED_LOG_PAGES: Int = 0

const val NVME_LOG_PAGE_ERROR_INFO: Int = 1

const val NVME_LOG_PAGE_HEALTH_INFO: Int = 2

const val NVME_LOG_PAGE_FIRMWARE_SLOT_INFO: Int = 3

const val NVME_LOG_PAGE_CHANGED_NAMESPACE_LIST: Int = 4

const val NVME_LOG_PAGE_COMMAND_EFFECTS: Int = 5

const val NVME_LOG_PAGE_DEVICE_SELF_TEST: Int = 6

const val NVME_LOG_PAGE_TELEMETRY_HOST_INITIATED: Int = 7

const val NVME_LOG_PAGE_TELEMETRY_CTLR_INITIATED: Int = 8

const val NVME_LOG_PAGE_ENDURANCE_GROUP_INFORMATION: Int = 9

const val NVME_LOG_PAGE_PREDICTABLE_LATENCY_NVM_SET: Int = 10

const val NVME_LOG_PAGE_PREDICTABLE_LATENCY_EVENT_AGGREGATE: Int = 11

const val NVME_LOG_PAGE_ASYMMETRIC_NAMESPACE_ACCESS: Int = 12

const val NVME_LOG_PAGE_PERSISTENT_EVENT_LOG: Int = 13

const val NVME_LOG_PAGE_LBA_STATUS_INFORMATION: Int = 14

const val NVME_LOG_PAGE_ENDURANCE_GROUP_EVENT_AGGREGATE: Int = 15

const val NVME_LOG_PAGE_MEDIA_UNIT_STATUS: Int = 16

const val NVME_LOG_PAGE_SUPPORTED_CAPACITY_CONFIGURATION_LIST: Int = 17

const val NVME_LOG_PAGE_FEATURE_IDENTIFIERS_SUPPORTED_AND_EFFECTS: Int = 18

const val NVME_LOG_PAGE_NVME_MI_COMMANDS_SUPPORTED_AND_EFFECTS: Int = 19

const val NVME_LOG_PAGE_COMMAND_AND_FEATURE_LOCKDOWN: Int = 20

const val NVME_LOG_PAGE_BOOT_PARTITION: Int = 21

const val NVME_LOG_PAGE_ROTATIONAL_MEDIA_INFORMATION: Int = 22

const val NVME_LOG_PAGE_DISCOVERY: Int = 112

const val NVME_LOG_PAGE_RESERVATION_NOTIFICATION: Int = 128

const val NVME_LOG_PAGE_SANITIZE_STATUS: Int = 129

const val NVME_LOG_PAGE_CHANGED_ZONE_LIST: Int = 191

typealias NVME_NAMESPACE_METADATA_ELEMENT_TYPES = Int

const val NVME_NAMESPACE_METADATA_OPERATING_SYSTEM_NAMESPACE_NAME: Int = 1

const val NVME_NAMESPACE_METADATA_PREBOOT_NAMESPACE_NAME: Int = 2

const val NVME_NAMESPACE_METADATA_OPERATING_SYSTEM_NAMESPACE_NAME_QUALIFIER_1: Int = 3

const val NVME_NAMESPACE_METADATA_OPERATING_SYSTEM_NAMESPACE_NAME_QUALIFIER_2: Int = 4

typealias NVME_NO_DEALLOCATE_MODIFIES_MEDIA_AFTER_SANITIZE = Int

const val NVME_MEDIA_ADDITIONALLY_MODIFIED_AFTER_SANITIZE_NOT_DEFINED: Int = 0

const val NVME_MEDIA_NOT_ADDITIONALLY_MODIFIED_AFTER_SANITIZE: Int = 1

const val NVME_MEDIA_ADDITIONALLY_MOFIDIED_AFTER_SANITIZE: Int = 2

class NVME_NVME_MI_COMMANDS_SUPPORTED_AND_EFFECTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_NVME_MI_COMMANDS_SUPPORTED_AND_EFFECTS_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 4)

    val ManagementInterfaceCommandSupported: CPointer<NVME_NVME_MI_COMMANDS_SUPPORTED_AND_EFFECTS> get() = arrayMemberAt(0L)
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(1024L)
}

typealias NVME_NVM_COMMANDS = Int

const val NVME_NVM_COMMAND_FLUSH: Int = 0

const val NVME_NVM_COMMAND_WRITE: Int = 1

const val NVME_NVM_COMMAND_READ: Int = 2

const val NVME_NVM_COMMAND_WRITE_UNCORRECTABLE: Int = 4

const val NVME_NVM_COMMAND_COMPARE: Int = 5

const val NVME_NVM_COMMAND_WRITE_ZEROES: Int = 8

const val NVME_NVM_COMMAND_DATASET_MANAGEMENT: Int = 9

const val NVME_NVM_COMMAND_VERIFY: Int = 12

const val NVME_NVM_COMMAND_RESERVATION_REGISTER: Int = 13

const val NVME_NVM_COMMAND_RESERVATION_REPORT: Int = 14

const val NVME_NVM_COMMAND_RESERVATION_ACQUIRE: Int = 17

const val NVME_NVM_COMMAND_RESERVATION_RELEASE: Int = 21

const val NVME_NVM_COMMAND_COPY: Int = 25

const val NVME_NVM_COMMAND_ZONE_MANAGEMENT_SEND: Int = 121

const val NVME_NVM_COMMAND_ZONE_MANAGEMENT_RECEIVE: Int = 122

const val NVME_NVM_COMMAND_ZONE_APPEND: Int = 125

typealias NVME_NVM_QUEUE_PRIORITIES = Int

const val NVME_NVM_QUEUE_PRIORITY_URGENT: Int = 0

const val NVME_NVM_QUEUE_PRIORITY_HIGH: Int = 1

const val NVME_NVM_QUEUE_PRIORITY_MEDIUM: Int = 2

const val NVME_NVM_QUEUE_PRIORITY_LOW: Int = 3

class NVME_NVM_SUBSYSTEM_RESET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var NSSRC: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_NVM_SUBSYSTEM_SHUTDOWN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var NSSC: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_OCP_DEVICE_CAPABILITIES_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 1)

    class _OobMgmtSupport_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUshort: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    class _WriteZeroesCommand_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUshort: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    class _SanitizeCommand_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUshort: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    class _DatasetMgmtCommand_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUshort: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    class _WriteUncorrectableCommand_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUshort: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    class _FusedCommand_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUshort: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var PciePorts: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val OobMgmtSupport: _OobMgmtSupport_e__Union get() = memberAt(2L)
    val WriteZeroesCommand: _WriteZeroesCommand_e__Union get() = memberAt(4L)
    val SanitizeCommand: _SanitizeCommand_e__Union get() = memberAt(6L)
    val DatasetMgmtCommand: _DatasetMgmtCommand_e__Union get() = memberAt(8L)
    val WriteUncorrectableCommand: _WriteUncorrectableCommand_e__Union get() = memberAt(10L)
    val FusedCommand: _FusedCommand_e__Union get() = memberAt(12L)
    var MinimumValidDSSDPowerState: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var Reserved0: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    val DssdDescriptors: CPointer<DSSD_POWER_STATE_DESCRIPTOR> get() = arrayMemberAt(17L)
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(144L)
    var LogPageVersionNumber: UShort
        get() = memberAt<UShortVar>(4078L).value
        set(value) {
            memberAt<UShortVar>(4078L).value = value
        }
    val LogPageGUID: GUID get() = memberAt(4080L)
}

class NVME_OCP_DEVICE_ERROR_RECOVERY_LOG_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 1)

    var PanicResetWaitTime: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val PanicResetAction: NVME_WCS_DEVICE_RESET_ACTION get() = memberAt(2L)
    var DeviceRecoveryAction1: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var PanicId: ULong
        get() = memberAt<ULongVar>(4L).value
        set(value) {
            memberAt<ULongVar>(4L).value = value
        }
    val DeviceCapabilitiesA: NVME_WCS_DEVICE_CAPABILITIES get() = memberAt(12L)
    var VendorSpecificRecoveryCode: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(17L)
    var VendorSpecificCommandCDW12: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var VendorSpecificCommandCDW13: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var VendorSpecificCommandTimeout: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    var DeviceRecoveryAction2: UByte
        get() = memberAt<UByteVar>(29L).value
        set(value) {
            memberAt<UByteVar>(29L).value = value
        }
    var DeviceRecoveryAction2Timeout: UByte
        get() = memberAt<UByteVar>(30L).value
        set(value) {
            memberAt<UByteVar>(30L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(31L)
    var LogPageVersionNumber: UShort
        get() = memberAt<UShortVar>(494L).value
        set(value) {
            memberAt<UShortVar>(494L).value = value
        }
    val LogPageGUID: GUID get() = memberAt(496L)
}

class NVME_OCP_DEVICE_FIRMWARE_ACTIVATION_HISTORY_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 1)

    var LID: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(1L)
    var ValidNumberOfEntries: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Entries: CPointer<FIRMWARE_ACTIVATION_HISTORY_ENTRY> get() = arrayMemberAt(8L)
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(1288L)
    var LogPageVersionNumber: UShort
        get() = memberAt<UShortVar>(4078L).value
        set(value) {
            memberAt<UShortVar>(4078L).value = value
        }
    val LogPageGUID: GUID get() = memberAt(4080L)
}

class NVME_OCP_DEVICE_LATENCY_MONITOR_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 1)

    class _DebugLogStampUnits_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUchar: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val FeatureStatus: LATENCY_MONITOR_FEATURE_STATUS get() = memberAt(0L)
    var Reserved0: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var ActiveBucketTimer: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var ActiveBucketTimerThreshold: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var ActiveThresholdA: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var ActiveThresholdB: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var ActiveThresholdC: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var ActiveThresholdD: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    val ActiveLatencyConfig: ACTIVE_LATENCY_CONFIGURATION get() = memberAt(10L)
    var ActiveLatencyMinimumWindow: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(13L)
    val ActiveBucketCounter0: BUCKET_COUNTER get() = memberAt(32L)
    val ActiveBucketCounter1: BUCKET_COUNTER get() = memberAt(48L)
    val ActiveBucketCounter2: BUCKET_COUNTER get() = memberAt(64L)
    val ActiveBucketCounter3: BUCKET_COUNTER get() = memberAt(80L)
    val ActiveLatencyStamp: LATENCY_STAMP get() = memberAt(96L)
    val ActiveMeasuredLatency: MEASURED_LATENCY get() = memberAt(192L)
    val ActiveLatencyStampUnits: LATENCY_STAMP_UNITS get() = memberAt(216L)
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(218L)
    val StaticBucketCounter0: BUCKET_COUNTER get() = memberAt(240L)
    val StaticBucketCounter1: BUCKET_COUNTER get() = memberAt(256L)
    val StaticBucketCounter2: BUCKET_COUNTER get() = memberAt(272L)
    val StaticBucketCounter3: BUCKET_COUNTER get() = memberAt(288L)
    val StaticLatencyStamp: LATENCY_STAMP get() = memberAt(304L)
    val StaticMeasuredLatency: MEASURED_LATENCY get() = memberAt(400L)
    val StaticLatencyStampUnits: LATENCY_STAMP_UNITS get() = memberAt(424L)
    val Reserved3: CPointer<UByteVar> get() = arrayMemberAt(426L)
    val DebugLogTriggerEnable: DEBUG_BIT_FIELD get() = memberAt(448L)
    var DebugLogMeasuredLatency: UShort
        get() = memberAt<UShortVar>(450L).value
        set(value) {
            memberAt<UShortVar>(450L).value = value
        }
    var DebugLogLatencyStamp: ULong
        get() = memberAt<ULongVar>(452L).value
        set(value) {
            memberAt<ULongVar>(452L).value = value
        }
    var DebugLogPointer: UShort
        get() = memberAt<UShortVar>(460L).value
        set(value) {
            memberAt<UShortVar>(460L).value = value
        }
    val DebugCounterTriggerSource: DEBUG_BIT_FIELD get() = memberAt(462L)
    val DebugLogStampUnits: _DebugLogStampUnits_e__Union get() = memberAt(464L)
    val Reserved4: CPointer<UByteVar> get() = arrayMemberAt(465L)
    var LogPageVersionNumber: UShort
        get() = memberAt<UShortVar>(494L).value
        set(value) {
            memberAt<UShortVar>(494L).value = value
        }
    val LogPageGUID: GUID get() = memberAt(496L)
}

class NVME_OCP_DEVICE_SMART_INFORMATION_LOG_V3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 1)

    class _BadUserNANDBlockCount_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        val RawCount: CPointer<UByteVar> get() = arrayMemberAt(0L)
        val Normalized: CPointer<UByteVar> get() = arrayMemberAt(6L)
    }

    class _BadSystemNANDBlockCount_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        val RawCount: CPointer<UByteVar> get() = arrayMemberAt(0L)
        val Normalized: CPointer<UByteVar> get() = arrayMemberAt(6L)
    }

    class _EndToEndCorrectionCounts_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        var DetectedCounts: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var CorrectedCounts: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
    }

    class _UserDataEraseCounts_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        var MaximumCount: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var MinimumCount: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
    }

    class _ThermalThrottling_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var EventCount: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var Status: UByte
            get() = memberAt<UByteVar>(1L).value
            set(value) {
                memberAt<UByteVar>(1L).value = value
            }
    }

    class _DSSDSpecVersion_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(6, 1)

        var Errata: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var PointVersion: UShort
            get() = memberAt<UShortVar>(1L).value
            set(value) {
                memberAt<UShortVar>(1L).value = value
            }
        var MinorVersion: UShort
            get() = memberAt<UShortVar>(3L).value
            set(value) {
                memberAt<UShortVar>(3L).value = value
            }
        var MajorVersion: UByte
            get() = memberAt<UByteVar>(5L).value
            set(value) {
                memberAt<UByteVar>(5L).value = value
            }
    }

    val MediaUnitsWritten: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val MediaUnitsRead: CPointer<UByteVar> get() = arrayMemberAt(16L)
    val BadUserNANDBlockCount: _BadUserNANDBlockCount_e__Struct get() = memberAt(32L)
    val BadSystemNANDBlockCount: _BadSystemNANDBlockCount_e__Struct get() = memberAt(40L)
    var XORRecoveryCount: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var UnrecoverableReadErrorCount: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var SoftECCErrorCount: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    val EndToEndCorrectionCounts: _EndToEndCorrectionCounts_e__Struct get() = memberAt(72L)
    var PercentageSystemDataUsed: UByte
        get() = memberAt<UByteVar>(80L).value
        set(value) {
            memberAt<UByteVar>(80L).value = value
        }
    val RefreshCount: CPointer<UByteVar> get() = arrayMemberAt(81L)
    val UserDataEraseCounts: _UserDataEraseCounts_e__Struct get() = memberAt(88L)
    val ThermalThrottling: _ThermalThrottling_e__Struct get() = memberAt(96L)
    val DSSDSpecVersion: _DSSDSpecVersion_e__Struct get() = memberAt(98L)
    var PCIeCorrectableErrorCount: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var IncompleteShutdownCount: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var PercentageFreeBlocks: UByte
        get() = memberAt<UByteVar>(120L).value
        set(value) {
            memberAt<UByteVar>(120L).value = value
        }
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(121L)
    var CapacitorHealth: UShort
        get() = memberAt<UShortVar>(128L).value
        set(value) {
            memberAt<UShortVar>(128L).value = value
        }
    var NvmeErrata: UByte
        get() = memberAt<UByteVar>(130L).value
        set(value) {
            memberAt<UByteVar>(130L).value = value
        }
    val Reserved3: CPointer<UByteVar> get() = arrayMemberAt(131L)
    var UnalignedIOCount: ULong
        get() = memberAt<ULongVar>(136L).value
        set(value) {
            memberAt<ULongVar>(136L).value = value
        }
    var SecurityVersionNumber: ULong
        get() = memberAt<ULongVar>(144L).value
        set(value) {
            memberAt<ULongVar>(144L).value = value
        }
    var NUSE: ULong
        get() = memberAt<ULongVar>(152L).value
        set(value) {
            memberAt<ULongVar>(152L).value = value
        }
    val PLPStartCount: CPointer<UByteVar> get() = arrayMemberAt(160L)
    val EnduranceEstimate: CPointer<UByteVar> get() = arrayMemberAt(176L)
    var PCIeLinkRetrainingCount: ULong
        get() = memberAt<ULongVar>(192L).value
        set(value) {
            memberAt<ULongVar>(192L).value = value
        }
    var PowerStateChangeCount: ULong
        get() = memberAt<ULongVar>(200L).value
        set(value) {
            memberAt<ULongVar>(200L).value = value
        }
    val Reserved4: CPointer<UByteVar> get() = arrayMemberAt(208L)
    var LogPageVersionNumber: UShort
        get() = memberAt<UShortVar>(494L).value
        set(value) {
            memberAt<UShortVar>(494L).value = value
        }
    val LogPageGUID: GUID get() = memberAt(496L)
}

class NVME_OCP_DEVICE_TCG_CONFIGURATION_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 1)

    class _State_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUchar: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val State: _State_e__Union get() = memberAt(0L)
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(1L)
    var LSPActivationCount: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var TPRevertCount: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var LSPRevertCount: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var LOCount: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var SUMLOCount: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var RPLOCount: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var NPLOCount: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var RLLOCount: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var WLLOCount: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var RULOCount: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var WULOCount: UByte
        get() = memberAt<UByteVar>(14L).value
        set(value) {
            memberAt<UByteVar>(14L).value = value
        }
    var Reserved1: UByte
        get() = memberAt<UByteVar>(15L).value
        set(value) {
            memberAt<UByteVar>(15L).value = value
        }
    var SIDAuthTryCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var SIDAuthTryLimit: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ResetCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ResetLockCount: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(32L)
    var LogPageVersionNumber: UShort
        get() = memberAt<UShortVar>(494L).value
        set(value) {
            memberAt<UShortVar>(494L).value = value
        }
    val LogPageGUID: GUID get() = memberAt(496L)
}

class NVME_OCP_DEVICE_TCG_HISTORY_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 1)

    var LID: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(1L)
    var HistoryEntryCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val HistoryEntries: CPointer<TCG_HISTORY_ENTRY> get() = arrayMemberAt(8L)
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(4040L)
    var LogPageVersionNumber: UShort
        get() = memberAt<UShortVar>(4078L).value
        set(value) {
            memberAt<UShortVar>(4078L).value = value
        }
    val LogPageGUID: GUID get() = memberAt(4080L)
}

class NVME_OCP_DEVICE_UNSUPPORTED_REQUIREMENTS_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 1)

    var UnsupportedCount: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(2L)
    val UnsupportedReqList: CPointer<UNSUPPORTED_REQUIREMENT> get() = arrayMemberAt(16L)
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(4064L)
    var LogPageVersionNumber: UShort
        get() = memberAt<UShortVar>(4078L).value
        set(value) {
            memberAt<UShortVar>(4078L).value = value
        }
    val LogPageGUID: GUID get() = memberAt(4080L)
}

class NVME_PERSISTENT_EVENT_LOG_EVENT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var EventType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var EventTypeRevision: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var EventHeaderLength: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved0: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var ControllerIdentifier: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var EventTimestamp: ULong
        get() = memberAt<ULongVar>(6L).value
        set(value) {
            memberAt<ULongVar>(6L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(14L)
    var VendorSpecificInformationLength: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var EventLength: UShort
        get() = memberAt<UShortVar>(22L).value
        set(value) {
            memberAt<UShortVar>(22L).value = value
        }
}

typealias NVME_PERSISTENT_EVENT_LOG_EVENT_TYPES = Int

const val NVME_PERSISTENT_EVENT_TYPE_RESERVED0: Int = 0

const val NVME_PERSISTENT_EVENT_TYPE_SMART_HEALTH_LOG_SNAPSHOT: Int = 1

const val NVME_PERSISTENT_EVENT_TYPE_FIRMWARE_COMMIT: Int = 2

const val NVME_PERSISTENT_EVENT_TYPE_TIMESTAMP_CHANGE: Int = 3

const val NVME_PERSISTENT_EVENT_TYPE_POWER_ON_OR_RESET: Int = 4

const val NVME_PERSISTENT_EVENT_TYPE_NVM_SUBSYSTEM_HARDWARE_ERROR: Int = 5

const val NVME_PERSISTENT_EVENT_TYPE_CHANGE_NAMESPACE: Int = 6

const val NVME_PERSISTENT_EVENT_TYPE_FORMAT_NVM_START: Int = 7

const val NVME_PERSISTENT_EVENT_TYPE_FORMAT_NVM_COMPLETION: Int = 8

const val NVME_PERSISTENT_EVENT_TYPE_SANITIZE_START: Int = 9

const val NVME_PERSISTENT_EVENT_TYPE_SANITIZE_COMPLETION: Int = 10

const val NVME_PERSISTENT_EVENT_TYPE_SET_FEATURE: Int = 11

const val NVME_PERSISTENT_EVENT_TYPE_TELEMETRY_LOG_CREATED: Int = 12

const val NVME_PERSISTENT_EVENT_TYPE_THERMAL_EXCURSION: Int = 13

const val NVME_PERSISTENT_EVENT_TYPE_RESERVED1_BEGIN: Int = 14

const val NVME_PERSISTENT_EVENT_TYPE_RESERVED1_END: Int = 221

const val NVME_PERSISTENT_EVENT_TYPE_VENDOR_SPECIFIC_EVENT: Int = 222

const val NVME_PERSISTENT_EVENT_TYPE_TCG_DEFINED: Int = 223

const val NVME_PERSISTENT_EVENT_TYPE_RESERVED2_BEGIN: Int = 224

const val NVME_PERSISTENT_EVENT_TYPE_RESERVED2_END: Int = 255

const val NVME_PERSISTENT_EVENT_TYPE_MAX: Int = 255

class NVME_PERSISTENT_EVENT_LOG_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 1)

    var LogIdentifier: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(1L)
    var TotalNumberOfEvents: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TotalLogLength: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var LogRevision: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var Reserved1: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var LogHeaderLength: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var Timestamp: ULong
        get() = memberAt<ULongVar>(20L).value
        set(value) {
            memberAt<ULongVar>(20L).value = value
        }
    val PowerOnHours: CPointer<UByteVar> get() = arrayMemberAt(28L)
    var PowerCycleCount: ULong
        get() = memberAt<ULongVar>(44L).value
        set(value) {
            memberAt<ULongVar>(44L).value = value
        }
    var PciVendorId: UShort
        get() = memberAt<UShortVar>(52L).value
        set(value) {
            memberAt<UShortVar>(52L).value = value
        }
    var PciSubsystemVendorId: UShort
        get() = memberAt<UShortVar>(54L).value
        set(value) {
            memberAt<UShortVar>(54L).value = value
        }
    val SerialNumber: CPointer<UByteVar> get() = arrayMemberAt(56L)
    val ModelNumber: CPointer<UByteVar> get() = arrayMemberAt(76L)
    val NVMSubsystemNVMeQualifiedName: CPointer<UByteVar> get() = arrayMemberAt(116L)
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(372L)
    val SupportedEventsBitmap: CPointer<UByteVar> get() = arrayMemberAt(480L)
}

class NVME_POWER_STATE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var MP: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reserved0: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var _bitfield1: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var ENLAT: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var EXLAT: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var _bitfield2: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var _bitfield3: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var _bitfield4: UByte
        get() = memberAt<UByteVar>(14L).value
        set(value) {
            memberAt<UByteVar>(14L).value = value
        }
    var _bitfield5: UByte
        get() = memberAt<UByteVar>(15L).value
        set(value) {
            memberAt<UByteVar>(15L).value = value
        }
    var IDLP: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var _bitfield6: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var Reserved7: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var ACTP: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var _bitfield7: UByte
        get() = memberAt<UByteVar>(22L).value
        set(value) {
            memberAt<UByteVar>(22L).value = value
        }
    val Reserved9: CPointer<UByteVar> get() = arrayMemberAt(23L)
}

typealias NVME_PROPERTY_OFFSET = Int

const val NvmePropCAP: Int = 0

const val NvmePropVS: Int = 8

const val NvmePropINTMS: Int = 12

const val NvmePropINTMC: Int = 16

const val NvmePropCC: Int = 20

const val NvmePropCSTS: Int = 28

const val NvmePropNSSR: Int = 32

const val NvmePropAQA: Int = 36

const val NvmePropASQ: Int = 40

const val NvmePropACQ: Int = 48

const val NvmePropCMBLOC: Int = 56

const val NvmePropCMBSZ: Int = 60

const val NvmePropBPINFO: Int = 64

const val NvmePropBPRSEL: Int = 68

const val NvmePropBPMBL: Int = 72

const val NvmePropCMBMSC: Int = 80

const val NvmePropCMBSTS: Int = 88

const val NvmePropCMBEBS: Int = 92

const val NvmePropCMBSWTP: Int = 96

const val NvmePropNSSD: Int = 100

const val NvmePropCRTO: Int = 104

const val NvmePropPMRCAP: Int = 3584

const val NvmePropPMRCTL: Int = 3588

const val NvmePropPMRSTS: Int = 3592

const val NvmePropPMREBS: Int = 3596

const val NvmePropPMRSWTP: Int = 3600

const val NvmePropPMRMSCL: Int = 3604

const val NvmePropPMRMSCU: Int = 3608

typealias NVME_PROTECTION_INFORMATION_TYPES = Int

const val NVME_PROTECTION_INFORMATION_NOT_ENABLED: Int = 0

const val NVME_PROTECTION_INFORMATION_TYPE1: Int = 1

const val NVME_PROTECTION_INFORMATION_TYPE2: Int = 2

const val NVME_PROTECTION_INFORMATION_TYPE3: Int = 3

class NVME_PRP_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlonglong: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

typealias NVME_RDMA_KEYED_SGL_DESC_SUBTYPE = Int

const val NvmeRdmaKeyedSglDescSubtypeInvalidate: Int = 15

class NVME_REGISTERED_CONTROLLER_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _RCSTS_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var CNTLID: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val RCSTS: _RCSTS_e__Struct get() = memberAt(2L)
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(3L)
    val HOSTID: CPointer<UByteVar> get() = arrayMemberAt(8L)
    var RKEY: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class NVME_REGISTERED_CONTROLLER_EXTENDED_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _RCSTS_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var CNTLID: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val RCSTS: _RCSTS_e__Struct get() = memberAt(2L)
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(3L)
    var RKEY: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val HOSTID: CPointer<UByteVar> get() = arrayMemberAt(16L)
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class NVME_REPORT_ZONE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var ZoneCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val Reserved: CPointer<ULongVar> get() = arrayMemberAt(8L)
    val ZoneDescriptor: CPointer<NVME_ZONE_DESCRIPTOR> get() = arrayMemberAt(64L)
}

typealias NVME_RESERVATION_ACQUIRE_ACTIONS = Int

const val NVME_RESERVATION_ACQUIRE_ACTION_ACQUIRE: Int = 0

const val NVME_RESERVATION_ACQUIRE_ACTION_PREEMPT: Int = 1

const val NVME_RESERVATION_ACQUIRE_ACTION_PREEMPT_AND_ABORT: Int = 2

class NVME_RESERVATION_ACQUIRE_DATA_STRUCTURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var CRKEY: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var PRKEY: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class NVME_RESERVATION_NOTIFICATION_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var LogPageCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var LogPageType: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var AvailableLogPageCount: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(10L)
    var NameSpaceId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

typealias NVME_RESERVATION_NOTIFICATION_TYPES = Int

const val NVME_RESERVATION_NOTIFICATION_TYPE_EMPTY_LOG_PAGE: Int = 0

const val NVME_RESERVATION_NOTIFICATION_TYPE_REGISTRATION_PREEMPTED: Int = 1

const val NVME_RESERVATION_NOTIFICATION_TYPE_REGISTRATION_RELEASED: Int = 2

const val NVME_RESERVATION_NOTIFICATION_TYPE_RESERVATION_PREEPMPTED: Int = 3

typealias NVME_RESERVATION_REGISTER_ACTIONS = Int

const val NVME_RESERVATION_REGISTER_ACTION_REGISTER: Int = 0

const val NVME_RESERVATION_REGISTER_ACTION_UNREGISTER: Int = 1

const val NVME_RESERVATION_REGISTER_ACTION_REPLACE: Int = 2

class NVME_RESERVATION_REGISTER_DATA_STRUCTURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var CRKEY: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var NRKEY: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias NVME_RESERVATION_REGISTER_PTPL_STATE_CHANGES = Int

const val NVME_RESERVATION_REGISTER_PTPL_STATE_NO_CHANGE: Int = 0

const val NVME_RESERVATION_REGISTER_PTPL_STATE_RESERVED: Int = 1

const val NVME_RESERVATION_REGISTER_PTPL_STATE_SET_TO_0: Int = 2

const val NVME_RESERVATION_REGISTER_PTPL_STATE_SET_TO_1: Int = 3

typealias NVME_RESERVATION_RELEASE_ACTIONS = Int

const val NVME_RESERVATION_RELEASE_ACTION_RELEASE: Int = 0

const val NVME_RESERVATION_RELEASE_ACTION_CLEAR: Int = 1

class NVME_RESERVATION_RELEASE_DATA_STRUCTURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var CRKEY: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class NVME_RESERVATION_REPORT_STATUS_DATA_STRUCTURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val Header: NVME_RESERVATION_REPORT_STATUS_HEADER get() = memberAt(0L)
    val RegisteredControllersData: CPointer<NVME_REGISTERED_CONTROLLER_DATA> get() = arrayMemberAt(24L)
}

class NVME_RESERVATION_REPORT_STATUS_EXTENDED_DATA_STRUCTURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    val Header: NVME_RESERVATION_REPORT_STATUS_HEADER get() = memberAt(0L)
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(24L)
    val RegisteredControllersExtendedData: CPointer<NVME_REGISTERED_CONTROLLER_EXTENDED_DATA> get() = arrayMemberAt(64L)
}

class NVME_RESERVATION_REPORT_STATUS_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var GEN: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var RTYPE: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var REGCTL: UShort
        get() = memberAt<UShortVar>(5L).value
        set(value) {
            memberAt<UShortVar>(5L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(7L)
    var PTPLS: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(10L)
}

typealias NVME_RESERVATION_TYPES = Int

const val NVME_RESERVATION_TYPE_RESERVED: Int = 0

const val NVME_RESERVATION_TYPE_WRITE_EXCLUSIVE: Int = 1

const val NVME_RESERVATION_TYPE_EXCLUSIVE_ACCESS: Int = 2

const val NVME_RESERVATION_TYPE_WRITE_EXCLUSIVE_REGISTRANTS_ONLY: Int = 3

const val NVME_RESERVATION_TYPE_EXCLUSIVE_ACCESS_REGISTRANTS_ONLY: Int = 4

const val NVME_RESERVATION_TYPE_WRITE_EXCLUSIVE_ALL_REGISTRANTS: Int = 5

const val NVME_RESERVATION_TYPE_EXCLUSIVE_ACCESS_ALL_REGISTRANTS: Int = 6

typealias NVME_SANITIZE_ACTION = Int

const val NVME_SANITIZE_ACTION_RESERVED: Int = 0

const val NVME_SANITIZE_ACTION_EXIT_FAILURE_MODE: Int = 1

const val NVME_SANITIZE_ACTION_START_BLOCK_ERASE_SANITIZE: Int = 2

const val NVME_SANITIZE_ACTION_START_OVERWRITE_SANITIZE: Int = 3

const val NVME_SANITIZE_ACTION_START_CRYPTO_ERASE_SANITIZE: Int = 4

typealias NVME_SANITIZE_OPERATION_STATUS = Int

const val NVME_SANITIZE_OPERATION_NONE: Int = 0

const val NVME_SANITIZE_OPERATION_SUCCEEDED: Int = 1

const val NVME_SANITIZE_OPERATION_IN_PROGRESS: Int = 2

const val NVME_SANITIZE_OPERATION_FAILED: Int = 3

const val NVME_SANITIZE_OPERATION_SUCCEEDED_WITH_FORCED_DEALLOCATION: Int = 4

class NVME_SANITIZE_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    var _bitfield: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class NVME_SANITIZE_STATUS_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 4)

    var SPROG: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val SSTAT: NVME_SANITIZE_STATUS get() = memberAt(2L)
    var SCDW10: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var EstimatedTimeForOverwrite: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var EstimatedTimeForBlockErase: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var EstimatedTimeForCryptoErase: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var EstimatedTimeForOverwriteWithNoDeallocateMediaModification: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var EstimatedTimeForBlockEraseWithNoDeallocateMediaModification: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var EstimatedTimeForCryptoEraseWithNoDeallocateMediaModification: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class NVME_SCSI_NAME_STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 1)

    val PCIVendorID: CPointer<ByteVar> get() = arrayMemberAt(0L)
    val ModelNumber: CPointer<ByteVar> get() = arrayMemberAt(4L)
    val NamespaceID: CPointer<ByteVar> get() = arrayMemberAt(44L)
    val SerialNumber: CPointer<ByteVar> get() = arrayMemberAt(48L)
}

typealias NVME_SECURE_ERASE_SETTINGS = Int

const val NVME_SECURE_ERASE_NONE: Int = 0

const val NVME_SECURE_ERASE_USER_DATA: Int = 1

const val NVME_SECURE_ERASE_CRYPTOGRAPHIC: Int = 2

class NVME_SET_ATTRIBUTES_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 4)

    var Identifier: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ENDGID: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Random4KBReadTypical: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var OptimalWriteSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val TotalCapacity: CPointer<UByteVar> get() = arrayMemberAt(16L)
    val UnallocatedCapacity: CPointer<UByteVar> get() = arrayMemberAt(32L)
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(48L)
}

class NVME_SGL_BITBUCKET_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Identifier_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUchar: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var Reserved0: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(12L)
    val Identifier: _Identifier_e__Union get() = memberAt(15L)
}

class NVME_SGL_DATABLOCK_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Identifier_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUchar: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var Address: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(12L)
    val Identifier: _Identifier_e__Union get() = memberAt(15L)
}

class NVME_SGL_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    class _Identifier_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUchar: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val Identifier: _Identifier_e__Union get() = memberAt(15L)
}

typealias NVME_SGL_DESC_SUBTYPE = Int

const val NvmeSglDescSubtypeAddress: Int = 0

const val NvmeSglDescSubtypeOffset: Int = 1

const val NvmeSglDescSubtypeTransportA: Int = 10

const val NvmeSglDescSubtypeTransportB: Int = 11

const val NvmeSglDescSubtypeTransportC: Int = 12

const val NvmeSglDescSubtypeTransportD: Int = 13

const val NvmeSglDescSubtypeTransportE: Int = 14

const val NvmeSglDescSubtypeTransportF: Int = 15

typealias NVME_SGL_DESC_TYPE = Int

const val NvmeSglDescTypeDataBlock: Int = 0

const val NvmeSglDescTypeBitBucket: Int = 1

const val NvmeSglDescTypeSegment: Int = 2

const val NvmeSglDescTypeLastSegment: Int = 3

const val NvmeSglDescTypeKeyedDataBlock: Int = 4

const val NvmeSglDescTypeTransportDataBlock: Int = 5

const val NvmeSglDescTypeMax: Int = 15

class NVME_SGL_KEYDATABLOCK_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Identifier_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUchar: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var Address: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val Length: CPointer<UByteVar> get() = arrayMemberAt(8L)
    val Key: CPointer<UByteVar> get() = arrayMemberAt(11L)
    val Identifier: _Identifier_e__Union get() = memberAt(15L)
}

class NVME_SGL_LASTSEG_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Identifier_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUchar: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var Address: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(12L)
    val Identifier: _Identifier_e__Union get() = memberAt(15L)
}

class NVME_SGL_SEGMENT_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Identifier_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUchar: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var Address: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(12L)
    val Identifier: _Identifier_e__Union get() = memberAt(15L)
}

class NVME_SGL_TRANSPORTDATA_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Identifier_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUchar: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    var Reserved0: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(12L)
    val Identifier: _Identifier_e__Union get() = memberAt(15L)
}

typealias NVME_STATUS_COMMAND_SPECIFIC_CODES = Int

const val NVME_STATUS_COMPLETION_QUEUE_INVALID: Int = 0

const val NVME_STATUS_INVALID_QUEUE_IDENTIFIER: Int = 1

const val NVME_STATUS_MAX_QUEUE_SIZE_EXCEEDED: Int = 2

const val NVME_STATUS_ABORT_COMMAND_LIMIT_EXCEEDED: Int = 3

const val NVME_STATUS_ASYNC_EVENT_REQUEST_LIMIT_EXCEEDED: Int = 5

const val NVME_STATUS_INVALID_FIRMWARE_SLOT: Int = 6

const val NVME_STATUS_INVALID_FIRMWARE_IMAGE: Int = 7

const val NVME_STATUS_INVALID_INTERRUPT_VECTOR: Int = 8

const val NVME_STATUS_INVALID_LOG_PAGE: Int = 9

const val NVME_STATUS_INVALID_FORMAT: Int = 10

const val NVME_STATUS_FIRMWARE_ACTIVATION_REQUIRES_CONVENTIONAL_RESET: Int = 11

const val NVME_STATUS_INVALID_QUEUE_DELETION: Int = 12

const val NVME_STATUS_FEATURE_ID_NOT_SAVEABLE: Int = 13

const val NVME_STATUS_FEATURE_NOT_CHANGEABLE: Int = 14

const val NVME_STATUS_FEATURE_NOT_NAMESPACE_SPECIFIC: Int = 15

const val NVME_STATUS_FIRMWARE_ACTIVATION_REQUIRES_NVM_SUBSYSTEM_RESET: Int = 16

const val NVME_STATUS_FIRMWARE_ACTIVATION_REQUIRES_RESET: Int = 17

const val NVME_STATUS_FIRMWARE_ACTIVATION_REQUIRES_MAX_TIME_VIOLATION: Int = 18

const val NVME_STATUS_FIRMWARE_ACTIVATION_PROHIBITED: Int = 19

const val NVME_STATUS_OVERLAPPING_RANGE: Int = 20

const val NVME_STATUS_NAMESPACE_INSUFFICIENT_CAPACITY: Int = 21

const val NVME_STATUS_NAMESPACE_IDENTIFIER_UNAVAILABLE: Int = 22

const val NVME_STATUS_NAMESPACE_ALREADY_ATTACHED: Int = 24

const val NVME_STATUS_NAMESPACE_IS_PRIVATE: Int = 25

const val NVME_STATUS_NAMESPACE_NOT_ATTACHED: Int = 26

const val NVME_STATUS_NAMESPACE_THIN_PROVISIONING_NOT_SUPPORTED: Int = 27

const val NVME_STATUS_CONTROLLER_LIST_INVALID: Int = 28

const val NVME_STATUS_DEVICE_SELF_TEST_IN_PROGRESS: Int = 29

const val NVME_STATUS_BOOT_PARTITION_WRITE_PROHIBITED: Int = 30

const val NVME_STATUS_INVALID_CONTROLLER_IDENTIFIER: Int = 31

const val NVME_STATUS_INVALID_SECONDARY_CONTROLLER_STATE: Int = 32

const val NVME_STATUS_INVALID_NUMBER_OF_CONTROLLER_RESOURCES: Int = 33

const val NVME_STATUS_INVALID_RESOURCE_IDENTIFIER: Int = 34

const val NVME_STATUS_SANITIZE_PROHIBITED_ON_PERSISTENT_MEMORY: Int = 35

const val NVME_STATUS_INVALID_ANA_GROUP_IDENTIFIER: Int = 36

const val NVME_STATUS_ANA_ATTACH_FAILED: Int = 37

const val NVME_STATUS_INSUFFICIENT_CAPACITY: Int = 38

const val NVME_STATUS_NAMESPACE_ATTACHMENT_LIMIT_EXCEEDED: Int = 39

const val NVME_STATUS_PROHIBITION_NOT_SUPPORTED: Int = 40

const val NVME_IO_COMMAND_SET_NOT_SUPPORTED: Int = 41

const val NVME_IO_COMMAND_SET_NOT_ENABLED: Int = 42

const val NVME_IO_COMMAND_SET_COMBINATION_REJECTED: Int = 43

const val NVME_IO_COMMAND_SET_INVALID: Int = 44

const val NVME_STATUS_INVALID_DISCOVERY_INFORMATION: Int = 47

const val NVME_STATUS_INSUFFICIENT_DISCOVERY_RESOURCES: Int = 50

const val NVME_STATUS_STREAM_RESOURCE_ALLOCATION_FAILED: Int = 127

const val NVME_STATUS_ZONE_INVALID_FORMAT: Int = 127

const val NVME_STATUS_NVM_CONFLICTING_ATTRIBUTES: Int = 128

const val NVME_STATUS_NVM_INVALID_PROTECTION_INFORMATION: Int = 129

const val NVME_STATUS_NVM_ATTEMPTED_WRITE_TO_READ_ONLY_RANGE: Int = 130

const val NVME_STATUS_NVM_COMMAND_SIZE_LIMIT_EXCEEDED: Int = 131

const val NVME_STATUS_ZONE_BOUNDARY_ERROR: Int = 184

const val NVME_STATUS_ZONE_FULL: Int = 185

const val NVME_STATUS_ZONE_READ_ONLY: Int = 186

const val NVME_STATUS_ZONE_OFFLINE: Int = 187

const val NVME_STATUS_ZONE_INVALID_WRITE: Int = 188

const val NVME_STATUS_ZONE_TOO_MANY_ACTIVE: Int = 189

const val NVME_STATUS_ZONE_TOO_MANY_OPEN: Int = 190

const val NVME_STATUS_ZONE_INVALID_STATE_TRANSITION: Int = 191

typealias NVME_STATUS_FABRIC_COMMAND_CODES = Int

const val NVME_STATUS_INCOMPATIBLE_FORMAT: Int = 128

const val NVME_STATUS_CONTROLLER_BUSY: Int = 129

const val NVME_STATUS_CONNECT_INVALID_PARAMETERS: Int = 130

const val NVME_STATUS_CONNECT_RESTART_DISCOVERY: Int = 131

const val NVME_STATUS_CONNECT_INVALID_HOST: Int = 132

const val NVME_STATUS_INVALID_QUEUE_TYPE: Int = 133

const val NVME_STATUS_DISCOVER_RESTART: Int = 144

const val NVME_STATUS_AUTHENTICATION_REQUIRED: Int = 145

typealias NVME_STATUS_GENERIC_COMMAND_CODES = Int

const val NVME_STATUS_SUCCESS_COMPLETION: Int = 0

const val NVME_STATUS_INVALID_COMMAND_OPCODE: Int = 1

const val NVME_STATUS_INVALID_FIELD_IN_COMMAND: Int = 2

const val NVME_STATUS_COMMAND_ID_CONFLICT: Int = 3

const val NVME_STATUS_DATA_TRANSFER_ERROR: Int = 4

const val NVME_STATUS_COMMAND_ABORTED_DUE_TO_POWER_LOSS_NOTIFICATION: Int = 5

const val NVME_STATUS_INTERNAL_DEVICE_ERROR: Int = 6

const val NVME_STATUS_COMMAND_ABORT_REQUESTED: Int = 7

const val NVME_STATUS_COMMAND_ABORTED_DUE_TO_SQ_DELETION: Int = 8

const val NVME_STATUS_COMMAND_ABORTED_DUE_TO_FAILED_FUSED_COMMAND: Int = 9

const val NVME_STATUS_COMMAND_ABORTED_DUE_TO_FAILED_MISSING_COMMAND: Int = 10

const val NVME_STATUS_INVALID_NAMESPACE_OR_FORMAT: Int = 11

const val NVME_STATUS_COMMAND_SEQUENCE_ERROR: Int = 12

const val NVME_STATUS_INVALID_SGL_LAST_SEGMENT_DESCR: Int = 13

const val NVME_STATUS_INVALID_NUMBER_OF_SGL_DESCR: Int = 14

const val NVME_STATUS_DATA_SGL_LENGTH_INVALID: Int = 15

const val NVME_STATUS_METADATA_SGL_LENGTH_INVALID: Int = 16

const val NVME_STATUS_SGL_DESCR_TYPE_INVALID: Int = 17

const val NVME_STATUS_INVALID_USE_OF_CONTROLLER_MEMORY_BUFFER: Int = 18

const val NVME_STATUS_PRP_OFFSET_INVALID: Int = 19

const val NVME_STATUS_ATOMIC_WRITE_UNIT_EXCEEDED: Int = 20

const val NVME_STATUS_OPERATION_DENIED: Int = 21

const val NVME_STATUS_SGL_OFFSET_INVALID: Int = 22

const val NVME_STATUS_RESERVED: Int = 23

const val NVME_STATUS_HOST_IDENTIFIER_INCONSISTENT_FORMAT: Int = 24

const val NVME_STATUS_KEEP_ALIVE_TIMEOUT_EXPIRED: Int = 25

const val NVME_STATUS_KEEP_ALIVE_TIMEOUT_INVALID: Int = 26

const val NVME_STATUS_COMMAND_ABORTED_DUE_TO_PREEMPT_ABORT: Int = 27

const val NVME_STATUS_SANITIZE_FAILED: Int = 28

const val NVME_STATUS_SANITIZE_IN_PROGRESS: Int = 29

const val NVME_STATUS_SGL_DATA_BLOCK_GRANULARITY_INVALID: Int = 30

const val NVME_STATUS_COMMAND_NOT_SUPPORTED_FOR_QUEUE_IN_CMB: Int = 31

const val NVME_STATUS_NAMESPACE_IS_WRITE_PROTECTED: Int = 32

const val NVME_STATUS_COMMAND_INTERRUPTED: Int = 33

const val NVME_STATUS_TRANSIENT_TRANSPORT_ERROR: Int = 34

const val NVME_STATUS_COMMAND_PROHIBITED_BY_LOCKDOWN: Int = 35

const val NVME_STATUS_ADMIN_COMMAND_MEDIA_NOT_READY: Int = 36

const val NVME_STATUS_DIRECTIVE_TYPE_INVALID: Int = 112

const val NVME_STATUS_DIRECTIVE_ID_INVALID: Int = 113

const val NVME_STATUS_NVM_LBA_OUT_OF_RANGE: Int = 128

const val NVME_STATUS_NVM_CAPACITY_EXCEEDED: Int = 129

const val NVME_STATUS_NVM_NAMESPACE_NOT_READY: Int = 130

const val NVME_STATUS_NVM_RESERVATION_CONFLICT: Int = 131

const val NVME_STATUS_FORMAT_IN_PROGRESS: Int = 132

typealias NVME_STATUS_MEDIA_ERROR_CODES = Int

const val NVME_STATUS_NVM_WRITE_FAULT: Int = 128

const val NVME_STATUS_NVM_UNRECOVERED_READ_ERROR: Int = 129

const val NVME_STATUS_NVM_END_TO_END_GUARD_CHECK_ERROR: Int = 130

const val NVME_STATUS_NVM_END_TO_END_APPLICATION_TAG_CHECK_ERROR: Int = 131

const val NVME_STATUS_NVM_END_TO_END_REFERENCE_TAG_CHECK_ERROR: Int = 132

const val NVME_STATUS_NVM_COMPARE_FAILURE: Int = 133

const val NVME_STATUS_NVM_ACCESS_DENIED: Int = 134

const val NVME_STATUS_NVM_DEALLOCATED_OR_UNWRITTEN_LOGICAL_BLOCK: Int = 135

typealias NVME_STATUS_PATH_ERROR_CODES = Int

const val NVME_STATUS_INTERNAL_PATH_ERROR: Int = 0

const val NVME_STATUS_ASYMMETRIC_ACCESS_PERSISTENT_LOSS: Int = 1

const val NVME_STATUS_ASYMMETRIC_ACCESS_INACCESSIBLE: Int = 2

const val NVME_STATUS_ASYMMETRIC_ACCESS_TRANSITION: Int = 3

const val NVME_STATUS_CONTROLLER_PATHING_ERROR: Int = 96

const val NVME_STATUS_HOST_PATHING_ERROR: Int = 112

const val NVME_STATUS_COMMAND_ABORTED_BY_HOST: Int = 113

typealias NVME_STATUS_TYPES = Int

const val NVME_STATUS_TYPE_GENERIC_COMMAND: Int = 0

const val NVME_STATUS_TYPE_COMMAND_SPECIFIC: Int = 1

const val NVME_STATUS_TYPE_MEDIA_ERROR: Int = 2

const val NVME_STATUS_TYPE_PATH_RELATED: Int = 3

const val NVME_STATUS_TYPE_VENDOR_SPECIFIC: Int = 7

class NVME_SUBMISSION_QUEUE_TAIL_DOORBELL(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_SUPPORTED_LOG_PAGES_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1024, 4)

    val LogPageIdentifierSupported: CPointer<NVME_LID_SUPPORTED_AND_EFFECTS> get() = arrayMemberAt(0L)
}

class NVME_TELEMETRY_CONTROLLER_INITIATED_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 4)

    var LogIdentifier: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(1L)
    val OrganizationID: CPointer<UByteVar> get() = arrayMemberAt(5L)
    var Area1LastBlock: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Area2LastBlock: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var Area3LastBlock: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(14L)
    var Area4LastBlock: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(20L)
    var ControllerInitiatedDataAvailable: UByte
        get() = memberAt<UByteVar>(382L).value
        set(value) {
            memberAt<UByteVar>(382L).value = value
        }
    var ControllerInitiatedDataGenerationNumber: UByte
        get() = memberAt<UByteVar>(383L).value
        set(value) {
            memberAt<UByteVar>(383L).value = value
        }
    val ReasonIdentifier: CPointer<UByteVar> get() = arrayMemberAt(384L)
}

class NVME_TELEMETRY_HOST_INITIATED_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 4)

    var LogIdentifier: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(1L)
    val OrganizationID: CPointer<UByteVar> get() = arrayMemberAt(5L)
    var Area1LastBlock: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Area2LastBlock: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var Area3LastBlock: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(14L)
    var Area4LastBlock: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(20L)
    var HostInitiatedDataGenerationNumber: UByte
        get() = memberAt<UByteVar>(381L).value
        set(value) {
            memberAt<UByteVar>(381L).value = value
        }
    var ControllerInitiatedDataAvailable: UByte
        get() = memberAt<UByteVar>(382L).value
        set(value) {
            memberAt<UByteVar>(382L).value = value
        }
    var ControllerInitiatedDataGenerationNumber: UByte
        get() = memberAt<UByteVar>(383L).value
        set(value) {
            memberAt<UByteVar>(383L).value = value
        }
    val ReasonIdentifier: CPointer<UByteVar> get() = arrayMemberAt(384L)
}

typealias NVME_TEMPERATURE_THRESHOLD_TYPES = Int

const val NVME_TEMPERATURE_OVER_THRESHOLD: Int = 0

const val NVME_TEMPERATURE_UNDER_THRESHOLD: Int = 1

class NVME_UUID_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4096, 1)

    val UUID: CPointer<NVME_UUID_LIST_ENTRY> get() = arrayMemberAt(0L)
}

class NVME_UUID_LIST_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(1L)
    val UUID: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

typealias NVME_VENDOR_LOG_PAGES = Int

const val NVME_LOG_PAGE_OCP_DEVICE_SMART_INFORMATION: Int = 192

const val NVME_LOG_PAGE_OCP_DEVICE_ERROR_RECOVERY: Int = 193

const val NVME_LOG_PAGE_OCP_FIRMWARE_ACTIVATION_HISTORY: Int = 194

const val NVME_LOG_PAGE_OCP_LATENCY_MONITOR: Int = 195

const val NVME_LOG_PAGE_OCP_DEVICE_CAPABILITIES: Int = 196

const val NVME_LOG_PAGE_OCP_UNSUPPORTED_REQUIREMENTS: Int = 197

const val NVME_LOG_PAGE_OCP_TCG_CONFIGURATION: Int = 200

const val NVME_LOG_PAGE_OCP_TCG_HISTORY: Int = 201

class NVME_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NVME_WCS_DEVICE_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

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

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsULONG: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class NVME_WCS_DEVICE_ERROR_RECOVERY_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 1)

    var PanicResetWaitTime: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val PanicResetAction: NVME_WCS_DEVICE_RESET_ACTION get() = memberAt(2L)
    var DriveRecoveryAction: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var PanicId: ULong
        get() = memberAt<ULongVar>(4L).value
        set(value) {
            memberAt<ULongVar>(4L).value = value
        }
    val DeviceCapabilitiesA: NVME_WCS_DEVICE_CAPABILITIES get() = memberAt(12L)
    var VendorSpecificRecoveryCode: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(17L)
    var VendorSpecificCommandCDW12: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var VendorSpecificCommandCDW13: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(28L)
    var LogPageVersionNumber: UShort
        get() = memberAt<UShortVar>(494L).value
        set(value) {
            memberAt<UShortVar>(494L).value = value
        }
    val LogPageGUID: GUID get() = memberAt(496L)
}

typealias NVME_WCS_DEVICE_RECOVERY_ACTION1 = Int

const val NVMeDeviceRecoveryNoAction: Int = 0

const val NVMeDeviceRecoveryFormatNVM: Int = 1

const val NVMeDeviceRecoveryVendorSpecificCommand: Int = 2

const val NVMeDeviceRecoveryVendorAnalysis: Int = 3

const val NVMeDeviceRecoveryDeviceReplacement: Int = 4

const val NVMeDeviceRecoverySanitize: Int = 5

const val NVMeDeviceRecovery1Max: Int = 15

typealias NVME_WCS_DEVICE_RECOVERY_ACTION2 = Int

const val NVMeDeviceRecoveryControllerReset: Int = 0

const val NVMeDeviceRecoverySubsystemReset: Int = 1

const val NVMeDeviceRecoveryPcieFunctionReset: Int = 2

const val NVMeDeviceRecoveryPERST: Int = 3

const val NVMeDeviceRecoveryPowerCycle: Int = 4

const val NVMeDeviceRecoveryPcieHotReset: Int = 5

const val NVMeDeviceRecovery2Max: Int = 15

class NVME_WCS_DEVICE_RESET_ACTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var AsUCHAR: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class NVME_WCS_DEVICE_SMART_ATTRIBUTES_LOG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 1)

    val VersionSpecificData: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var LogPageVersionNumber: UShort
        get() = memberAt<UShortVar>(494L).value
        set(value) {
            memberAt<UShortVar>(494L).value = value
        }
    val LogPageGUID: GUID get() = memberAt(496L)
}

class NVME_WCS_DEVICE_SMART_ATTRIBUTES_LOG_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(512, 1)

    class _BadUserNANDBlockCount_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        val RawCount: CPointer<UByteVar> get() = arrayMemberAt(0L)
        val Normalized: CPointer<UByteVar> get() = arrayMemberAt(6L)
    }

    class _BadSystemNANDBlockCount_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        val RawCount: CPointer<UByteVar> get() = arrayMemberAt(0L)
        val Normalized: CPointer<UByteVar> get() = arrayMemberAt(6L)
    }

    class _EndToEndCorrectionCounts_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        var DetectedCounts: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var CorrectedCounts: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
    }

    class _UserDataEraseCounts_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        var MaximumCount: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var MinimumCount: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
    }

    class _ThermalThrottling_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var EventCount: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var Status: UByte
            get() = memberAt<UByteVar>(1L).value
            set(value) {
                memberAt<UByteVar>(1L).value = value
            }
    }

    val MediaUnitsWritten: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val MediaUnitsRead: CPointer<UByteVar> get() = arrayMemberAt(16L)
    val BadUserNANDBlockCount: _BadUserNANDBlockCount_e__Struct get() = memberAt(32L)
    val BadSystemNANDBlockCount: _BadSystemNANDBlockCount_e__Struct get() = memberAt(40L)
    var XORRecoveryCount: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var UnrecoverableReadErrorCount: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var SoftECCErrorCount: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    val EndToEndCorrectionCounts: _EndToEndCorrectionCounts_e__Struct get() = memberAt(72L)
    var PercentageSystemDataUsed: UByte
        get() = memberAt<UByteVar>(80L).value
        set(value) {
            memberAt<UByteVar>(80L).value = value
        }
    val RefreshCount: CPointer<UByteVar> get() = arrayMemberAt(81L)
    val UserDataEraseCounts: _UserDataEraseCounts_e__Struct get() = memberAt(88L)
    val ThermalThrottling: _ThermalThrottling_e__Struct get() = memberAt(96L)
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(98L)
    var PCIeCorrectableErrorCount: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var IncompleteShutdownCount: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var PercentageFreeBlocks: UByte
        get() = memberAt<UByteVar>(120L).value
        set(value) {
            memberAt<UByteVar>(120L).value = value
        }
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(121L)
    var CapacitorHealth: UShort
        get() = memberAt<UShortVar>(128L).value
        set(value) {
            memberAt<UShortVar>(128L).value = value
        }
    val Reserved3: CPointer<UByteVar> get() = arrayMemberAt(130L)
    var UnalignedIOCount: ULong
        get() = memberAt<ULongVar>(136L).value
        set(value) {
            memberAt<ULongVar>(136L).value = value
        }
    var SecurityVersionNumber: ULong
        get() = memberAt<ULongVar>(144L).value
        set(value) {
            memberAt<ULongVar>(144L).value = value
        }
    var NUSE: ULong
        get() = memberAt<ULongVar>(152L).value
        set(value) {
            memberAt<ULongVar>(152L).value = value
        }
    val PLPStartCount: CPointer<UByteVar> get() = arrayMemberAt(160L)
    val EnduranceEstimate: CPointer<UByteVar> get() = arrayMemberAt(176L)
    val Reserved4: CPointer<UByteVar> get() = arrayMemberAt(192L)
    var LogPageVersionNumber: UShort
        get() = memberAt<UShortVar>(494L).value
        set(value) {
            memberAt<UShortVar>(494L).value = value
        }
    val LogPageGUID: GUID get() = memberAt(496L)
}

class NVME_ZONE_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _ZA_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
    val Anonymous2: _Anonymous2_e__Struct get() = memberAt(1L)
    val ZA: _ZA_e__Struct get() = memberAt(2L)
    val Reserved3: CPointer<UByteVar> get() = arrayMemberAt(3L)
    var ZCAP: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ZSLBA: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var WritePointer: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val Reserved4: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class NVME_ZONE_DESCRIPTOR_EXTENSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 1)

    val ZoneDescriptorExtensionInfo: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class NVME_ZONE_EXTENDED_REPORT_ZONE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    val ZoneDescriptor: NVME_ZONE_DESCRIPTOR get() = memberAt(0L)
    val ZoneDescriptorExtension: CPointer<NVME_ZONE_DESCRIPTOR_EXTENSION> get() = arrayMemberAt(64L)
}

typealias NVME_ZONE_RECEIVE_ACTION = Int

const val NVME_ZONE_RECEIVE_REPORT_ZONES: Int = 0

const val NVME_ZONE_RECEIVE_EXTENDED_REPORT_ZONES: Int = 1

typealias NVME_ZONE_RECEIVE_ACTION_SPECIFIC = Int

const val NVME_ZRA_ALL_ZONES: Int = 0

const val NVME_ZRA_EMPTY_STATE_ZONES: Int = 1

const val NVME_ZRA_IO_STATE_ZONES: Int = 2

const val NVME_ZRA_EO_STATE_ZONES: Int = 3

const val NVME_ZRA_CLOSED_STATE_ZONES: Int = 4

const val NVME_ZRA_FULL_STATE_ZONES: Int = 5

const val NVME_ZRA_RO_STATE_ZONES: Int = 6

const val NVME_ZRA_OFFLINE_STATE_ZONES: Int = 7

typealias NVME_ZONE_SEND_ACTION = Int

const val NVME_ZONE_SEND_CLOSE: Int = 1

const val NVME_ZONE_SEND_FINISH: Int = 2

const val NVME_ZONE_SEND_OPEN: Int = 3

const val NVME_ZONE_SEND_RESET: Int = 4

const val NVME_ZONE_SEND_OFFLINE: Int = 5

const val NVME_ZONE_SEND_SET_ZONE_DESCRIPTOR: Int = 16

class NVM_RESERVATION_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var AsUchar: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class NVM_SET_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(256, 4)

    var IdentifierCount: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(1L)
    val Entry: CPointer<NVME_SET_ATTRIBUTES_ENTRY> get() = arrayMemberAt(128L)
}

class TCG_ACTIVATE_METHOD_SPECIFIC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var RangeStartLengthPolicy: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class TCG_ASSIGN_METHOD_SPECIFIC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var NamespaceId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class TCG_AUTH_METHOD_SPECIFIC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(9, 1)

    var AuthorityId: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var TriesCount: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
}

class TCG_BLOCKSID_METHOD_SPECIFIC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var ClearEvents: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class TCG_HISTORY_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    var VersionNumber: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var EntryLength: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var PowerCycleCount: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var TcgCommandCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TcgCommandCompletionTS: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var InvokingId: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var MethodId: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var ComId: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var ProtocolId: UByte
        get() = memberAt<UByteVar>(34L).value
        set(value) {
            memberAt<UByteVar>(34L).value = value
        }
    var TcgStatus: UByte
        get() = memberAt<UByteVar>(35L).value
        set(value) {
            memberAt<UByteVar>(35L).value = value
        }
    var ProcessTime: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
    val CommandSpecific: CPointer<UByteVar> get() = arrayMemberAt(38L)
}

class TCG_REACTIVATE_METHOD_SPECIFIC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var RangeStartLengthPolicy: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class UNSUPPORTED_REQUIREMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val ReqId: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

typealias ZONE_STATE = Int

const val NVME_STATE_ZSE: Int = 1

const val NVME_STATE_ZSIO: Int = 2

const val NVME_STATE_ZSEO: Int = 3

const val NVME_STATE_ZSC: Int = 4

const val NVME_STATE_ZSRO: Int = 13

const val NVME_STATE_ZSF: Int = 14

const val NVME_STATE_ZSO: Int = 15

