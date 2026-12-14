@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.dvd

import kotlinx.cinterop.*
import windows.runtime.*

class AACS_BINDING_NONCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    val BindingNonce: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val MAC: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class AACS_CERTIFICATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 1)

    val Nonce: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val Certificate: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

class AACS_CHALLENGE_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 1)

    val EllipticCurvePoint: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val Signature: CPointer<UByteVar> get() = arrayMemberAt(40L)
}

class AACS_MEDIA_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    val MediaID: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val MAC: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class AACS_READ_BINDING_NONCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var Handle: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ForceStructureLengthToMatch64bit: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var SessionId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumberOfSectors: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var StartLba: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

class AACS_SEND_CERTIFICATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(116, 4)

    var SessionId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Certificate: AACS_CERTIFICATE get() = memberAt(4L)
}

class AACS_SEND_CHALLENGE_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(84, 4)

    var SessionId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ChallengeKey: AACS_CHALLENGE_KEY get() = memberAt(4L)
}

class AACS_SERIAL_NUMBER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    val PrerecordedSerialNumber: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val MAC: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class AACS_VOLUME_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    val VolumeID: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val MAC: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

const val IOCTL_DVD_BASE: Int = 51

const val IOCTL_DVD_START_SESSION: UInt = 0x335000u

const val IOCTL_DVD_READ_KEY: UInt = 0x335004u

const val IOCTL_DVD_SEND_KEY: UInt = 0x335008u

const val IOCTL_DVD_END_SESSION: UInt = 0x33500cu

const val IOCTL_DVD_SET_READ_AHEAD: UInt = 0x335010u

const val IOCTL_DVD_GET_REGION: UInt = 0x335014u

const val IOCTL_DVD_SEND_KEY2: UInt = 0x33d018u

const val IOCTL_AACS_READ_MEDIA_KEY_BLOCK_SIZE: UInt = 0x3350c0u

const val IOCTL_AACS_READ_MEDIA_KEY_BLOCK: UInt = 0x3350c4u

const val IOCTL_AACS_START_SESSION: UInt = 0x3350c8u

const val IOCTL_AACS_END_SESSION: UInt = 0x3350ccu

const val IOCTL_AACS_SEND_CERTIFICATE: UInt = 0x3350d0u

const val IOCTL_AACS_GET_CERTIFICATE: UInt = 0x3350d4u

const val IOCTL_AACS_GET_CHALLENGE_KEY: UInt = 0x3350d8u

const val IOCTL_AACS_SEND_CHALLENGE_KEY: UInt = 0x3350dcu

const val IOCTL_AACS_READ_VOLUME_ID: UInt = 0x3350e0u

const val IOCTL_AACS_READ_SERIAL_NUMBER: UInt = 0x3350e4u

const val IOCTL_AACS_READ_MEDIA_ID: UInt = 0x3350e8u

const val IOCTL_AACS_READ_BINDING_NONCE: UInt = 0x3350ecu

const val IOCTL_AACS_GENERATE_BINDING_NONCE: UInt = 0x33d0f0u

const val IOCTL_DVD_READ_STRUCTURE: UInt = 0x335140u

const val IOCTL_STORAGE_SET_READ_AHEAD: UInt = 0x2d4400u

const val DVD_CGMS_RESERVED_MASK: UInt = 0x78u

const val DVD_CGMS_COPY_PROTECT_MASK: UInt = 0x18u

const val DVD_CGMS_COPY_PERMITTED: UInt = 0x0u

const val DVD_CGMS_COPY_ONCE: UInt = 0x10u

const val DVD_CGMS_NO_COPY: UInt = 0x18u

const val DVD_COPYRIGHT_MASK: UInt = 0x40u

const val DVD_NOT_COPYRIGHTED: UInt = 0x0u

const val DVD_COPYRIGHTED: UInt = 0x40u

const val DVD_SECTOR_PROTECT_MASK: UInt = 0x20u

const val DVD_SECTOR_NOT_PROTECTED: UInt = 0x0u

const val DVD_SECTOR_PROTECTED: UInt = 0x20u

class BD_DISC_WRITE_PROTECT_PAC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(428, 1)

    val Header: BD_PAC_HEADER get() = memberAt(0L)
    var KnownPACEntireDiscFlags: UByte
        get() = memberAt<UByteVar>(384L).value
        set(value) {
            memberAt<UByteVar>(384L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(385L)
    var WriteProtectControlByte: UByte
        get() = memberAt<UByteVar>(388L).value
        set(value) {
            memberAt<UByteVar>(388L).value = value
        }
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(389L)
    val WriteProtectPassword: CPointer<UByteVar> get() = arrayMemberAt(396L)
}

class BD_PAC_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(384, 1)

    val PACId: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var PACFormatNumber: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val PACUpdateCount: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val UnknownPACRules: CPointer<UByteVar> get() = arrayMemberAt(8L)
    var UnkownPACEntireDiscFlag: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(13L)
    var NumberOfSegments: UByte
        get() = memberAt<UByteVar>(15L).value
        set(value) {
            memberAt<UByteVar>(15L).value = value
        }
    val Segments: CPointer<UByteVar> get() = arrayMemberAt(16L)
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(272L)
}

typealias DISC_CONTROL_BLOCK_TYPE = Int

const val FormattingDiscControlBlock: Int = 1178878720

const val WriteInhibitDiscControlBlock: Int = 1464091392

const val SessionInfoDiscControlBlock: Int = 1396982528

const val DiscControlBlockList: Int = -1

class DVD_ASF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var _bitfield: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class DVD_BCA_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    val BCAInformation: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class DVD_BD_SPARE_AREA_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val NumberOfFreeSpareBlocks: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val NumberOfAllocatedSpareBlocks: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class DVD_COPYRIGHT_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var CopyrightProtectionType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var RegionManagementInformation: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class DVD_COPYRIGHT_MANAGEMENT_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Dvdrom_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        class _DvdRecordable_Version1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        class _Dvdram_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var Reserved0003: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        class _DvdRecordable_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Dvdrom: _Dvdrom_e__Struct get() = memberAt(0L)
        val DvdRecordable_Version1: _DvdRecordable_Version1_e__Struct get() = memberAt(0L)
        val Dvdram: _Dvdram_e__Struct get() = memberAt(0L)
        val DvdRecordable: _DvdRecordable_e__Struct get() = memberAt(0L)
        var CPR_MAI: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(1L)
}

class DVD_COPY_PROTECT_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(25, 1)

    class _Parameters_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        var FileHandle: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var TitleOffset: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
    }

    var KeyLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SessionId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var KeyType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var KeyFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Parameters: _Parameters_e__Union get() = memberAt(16L)
    val KeyData: CPointer<UByteVar> get() = arrayMemberAt(24L)
}

class DVD_DESCRIPTOR_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5, 1)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(2L)
    val Data: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DVD_DISC_CONTROL_BLOCK_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    class _ProhibitedActions_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            val ReservedDoNotUse_UseAsByteInstead_0: CPointer<UByteVar> get() = arrayMemberAt(0L)
            var _bitfield: UByte
                get() = memberAt<UByteVar>(3L).value
                set(value) {
                    memberAt<UByteVar>(3L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        val AsByte: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    val ContentDescriptor: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val ProhibitedActions: _ProhibitedActions_e__Union get() = memberAt(4L)
    val VendorId: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class DVD_DISC_CONTROL_BLOCK_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    val header: DVD_DISC_CONTROL_BLOCK_HEADER get() = memberAt(0L)
    var Reserved0: UByte
        get() = memberAt<UByteVar>(40L).value
        set(value) {
            memberAt<UByteVar>(40L).value = value
        }
    var ReadabldDCBs: UByte
        get() = memberAt<UByteVar>(41L).value
        set(value) {
            memberAt<UByteVar>(41L).value = value
        }
    var Reserved1: UByte
        get() = memberAt<UByteVar>(42L).value
        set(value) {
            memberAt<UByteVar>(42L).value = value
        }
    var WritableDCBs: UByte
        get() = memberAt<UByteVar>(43L).value
        set(value) {
            memberAt<UByteVar>(43L).value = value
        }
    val Dcbs: CPointer<DVD_DISC_CONTROL_BLOCK_LIST_DCB> get() = arrayMemberAt(44L)
}

class DVD_DISC_CONTROL_BLOCK_LIST_DCB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    val DcbIdentifier: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class DVD_DISC_CONTROL_BLOCK_SESSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32768, 1)

    val header: DVD_DISC_CONTROL_BLOCK_HEADER get() = memberAt(0L)
    val SessionNumber: CPointer<UByteVar> get() = arrayMemberAt(40L)
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(42L)
    val DiscID: CPointer<UByteVar> get() = arrayMemberAt(64L)
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(96L)
    val SessionItem: CPointer<DVD_DISC_CONTROL_BLOCK_SESSION_ITEM> get() = arrayMemberAt(128L)
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(8192L)
}

class DVD_DISC_CONTROL_BLOCK_SESSION_ITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val AsByte: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class DVD_DISC_CONTROL_BLOCK_WRITE_INHIBIT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32768, 1)

    class _WriteProtectActions_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            val ReservedDoNotUse_UseAsByteInstead_0: CPointer<UByteVar> get() = arrayMemberAt(0L)
            var _bitfield: UByte
                get() = memberAt<UByteVar>(3L).value
                set(value) {
                    memberAt<UByteVar>(3L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        val AsByte: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    val header: DVD_DISC_CONTROL_BLOCK_HEADER get() = memberAt(0L)
    val UpdateCount: CPointer<UByteVar> get() = arrayMemberAt(40L)
    val WriteProtectActions: _WriteProtectActions_e__Union get() = memberAt(44L)
    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(48L)
    val UpdatePassword: CPointer<UByteVar> get() = arrayMemberAt(64L)
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(96L)
}

class DVD_DISK_KEY_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2048, 1)

    val DiskKeyData: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class DVD_DUAL_LAYER_JUMP_INTERVAL_SIZE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val JumpIntervalSize: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DVD_DUAL_LAYER_MANUAL_LAYER_JUMP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val ManualJumpLayerAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DVD_DUAL_LAYER_MIDDLE_ZONE_START_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(1L)
    val ShiftedMiddleAreaStartAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DVD_DUAL_LAYER_RECORDING_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(1L)
    val Layer0Sectors: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DVD_DUAL_LAYER_REMAPPING_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val RemappingAddress: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DVD_FULL_LAYER_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2048, 1)

    val commonHeader: DVD_LAYER_DESCRIPTOR get() = memberAt(0L)
    val MediaSpecific: CPointer<UByteVar> get() = arrayMemberAt(17L)
}

typealias DVD_KEY_TYPE = Int

const val DvdChallengeKey: Int = 1

const val DvdBusKey1: Int = 2

const val DvdBusKey2: Int = 3

const val DvdTitleKey: Int = 4

const val DvdAsf: Int = 5

const val DvdSetRpcKey: Int = 6

const val DvdGetRpcKey: Int = 8

const val DvdDiskKey: Int = 128

const val DvdInvalidateAGID: Int = 63

class DVD_LAYER_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(17, 1)

    var _bitfield1: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var _bitfield2: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var _bitfield3: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var _bitfield4: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var StartingDataSector: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var EndDataSector: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var EndLayerZeroSector: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var _bitfield5: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

class DVD_LIST_OF_RECOGNIZED_FORMAT_LAYERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    val TypeCodeOfFormatLayer: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class DVD_LIST_OF_RECOGNIZED_FORMAT_LAYERS_TYPE_CODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var NumberOfRecognizedFormatLayers: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var _bitfield: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class DVD_MANUFACTURER_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2048, 1)

    val ManufacturingInformation: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class DVD_PRERECORDED_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 1)

    var FieldID_1: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var DiscApplicationCode: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var DiscPhysicalCode: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    val LastAddressOfDataRecordableArea: CPointer<UByteVar> get() = arrayMemberAt(3L)
    var _bitfield: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var Reserved0: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var FieldID_2: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var OpcSuggestedCode: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var WavelengthCode: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    val WriteStrategyCode: CPointer<UByteVar> get() = arrayMemberAt(11L)
    var Reserved2: UByte
        get() = memberAt<UByteVar>(15L).value
        set(value) {
            memberAt<UByteVar>(15L).value = value
        }
    var FieldID_3: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    val ManufacturerId_3: CPointer<UByteVar> get() = arrayMemberAt(17L)
    var Reserved3: UByte
        get() = memberAt<UByteVar>(23L).value
        set(value) {
            memberAt<UByteVar>(23L).value = value
        }
    var FieldID_4: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    val ManufacturerId_4: CPointer<UByteVar> get() = arrayMemberAt(25L)
    var Reserved4: UByte
        get() = memberAt<UByteVar>(31L).value
        set(value) {
            memberAt<UByteVar>(31L).value = value
        }
    var FieldID_5: UByte
        get() = memberAt<UByteVar>(32L).value
        set(value) {
            memberAt<UByteVar>(32L).value = value
        }
    val ManufacturerId_5: CPointer<UByteVar> get() = arrayMemberAt(33L)
    var Reserved5: UByte
        get() = memberAt<UByteVar>(39L).value
        set(value) {
            memberAt<UByteVar>(39L).value = value
        }
    val Reserved99: CPointer<UByteVar> get() = arrayMemberAt(40L)
}

class DVD_RAM_MEDIUM_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var DiscTypeIdentification: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Reserved2: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var MediaSpecificWriteInhibitInformation: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class DVD_RAM_RECORDING_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(1L)
}

class DVD_RAM_SPARE_AREA_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    val FreePrimarySpareSectors: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val FreeSupplementalSpareSectors: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val AllocatedSupplementalSpareSectors: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class DVD_READ_STRUCTURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(17, 1)

    var BlockByteOffset: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var Format: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var SessionId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var LayerNumber: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

class DVD_RECORDING_MANAGEMENT_AREA_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5, 1)

    val LastRecordedRMASectorNumber: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val RMDBytes: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class DVD_REGION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var CopySystem: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var RegionData: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var SystemRegion: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var ResetCount: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class DVD_RPC_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var RegionMask: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var RpcScheme: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved02: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class DVD_SET_RPC_KEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var PreferredDriveRegionCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(1L)
}

typealias DVD_STRUCTURE_FORMAT = Int

const val DvdPhysicalDescriptor: Int = 0

const val DvdCopyrightDescriptor: Int = 1

const val DvdDiskKeyDescriptor: Int = 2

const val DvdBCADescriptor: Int = 3

const val DvdManufacturerDescriptor: Int = 4

const val DvdMaxDescriptor: Int = 5

class DVD_STRUCTURE_LIST_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var FormatCode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var _bitfield: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val FormatLength: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class DVD_UNIQUE_DISC_IDENTIFIER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 1)

    val Reserved0: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val RandomNumber: CPointer<UByteVar> get() = arrayMemberAt(2L)
    val Year: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val Month: CPointer<UByteVar> get() = arrayMemberAt(8L)
    val Day: CPointer<UByteVar> get() = arrayMemberAt(10L)
    val Hour: CPointer<UByteVar> get() = arrayMemberAt(12L)
    val Minute: CPointer<UByteVar> get() = arrayMemberAt(14L)
    val Second: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class DVD_WRITE_PROTECTION_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(1L)
}

class HD_DVD_R_MEDIUM_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var NumberOfRemainingRMDsInRDZ: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val NumberOfRemainingRMDsInCurrentRMZ: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class STORAGE_SET_READ_AHEAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var TriggerAddress: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var TargetAddress: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

