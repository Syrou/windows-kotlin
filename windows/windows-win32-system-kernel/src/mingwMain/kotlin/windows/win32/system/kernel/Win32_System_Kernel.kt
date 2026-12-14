@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.kernel

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(7)

const val OBJ_HANDLE_TAGBITS: Int = 3

const val RTL_BALANCED_NODE_RESERVED_PARENT_MASK: UInt = 0x3u

const val NULL64: UInt = 0x0u

const val MAXUCHAR: UInt = 0xffu

const val MAXUSHORT: UInt = 0xffffu

const val MAXULONG: UInt = 0xffffffffu

fun RtlInitializeSListHead(ListHead: CPointer<*>?): Unit = proc(procs, 0, "ntdll.dll", "RtlInitializeSListHead").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ListHead))

fun RtlInitializeSListHead(ListHead: CValuesRef<*>?): Unit = memScoped { RtlInitializeSListHead(ListHead?.getPointer(this)) }

fun RtlFirstEntrySList(ListHead: CPointer<*>?): COpaquePointer? = proc(procs, 1, "ntdll.dll", "RtlFirstEntrySList").toCPointer<CFunction<(Long) -> Long>>()!!(address(ListHead)).toCPointer<COpaque>()

fun RtlFirstEntrySList(ListHead: CValuesRef<*>?): COpaquePointer? = memScoped { RtlFirstEntrySList(ListHead?.getPointer(this)) }

fun RtlInterlockedPopEntrySList(ListHead: CPointer<*>?): COpaquePointer? = proc(procs, 2, "ntdll.dll", "RtlInterlockedPopEntrySList").toCPointer<CFunction<(Long) -> Long>>()!!(address(ListHead)).toCPointer<COpaque>()

fun RtlInterlockedPopEntrySList(ListHead: CValuesRef<*>?): COpaquePointer? = memScoped { RtlInterlockedPopEntrySList(ListHead?.getPointer(this)) }

fun RtlInterlockedPushEntrySList(ListHead: CPointer<*>?, ListEntry: CPointer<*>?): COpaquePointer? = proc(procs, 3, "ntdll.dll", "RtlInterlockedPushEntrySList").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(ListHead), address(ListEntry)).toCPointer<COpaque>()

fun RtlInterlockedPushEntrySList(ListHead: CValuesRef<*>?, ListEntry: CValuesRef<*>?): COpaquePointer? = memScoped { RtlInterlockedPushEntrySList(ListHead?.getPointer(this), ListEntry?.getPointer(this)) }

fun RtlInterlockedPushListSListEx(ListHead: CPointer<*>?, List: CPointer<*>?, ListEnd: CPointer<*>?, Count: UInt): COpaquePointer? = proc(procs, 4, "ntdll.dll", "RtlInterlockedPushListSListEx").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(ListHead), address(List), address(ListEnd), Count.toInt()).toCPointer<COpaque>()

fun RtlInterlockedPushListSListEx(ListHead: CValuesRef<*>?, List: CValuesRef<*>?, ListEnd: CValuesRef<*>?, Count: UInt): COpaquePointer? = memScoped { RtlInterlockedPushListSListEx(ListHead?.getPointer(this), List?.getPointer(this), ListEnd?.getPointer(this), Count) }

fun RtlInterlockedFlushSList(ListHead: CPointer<*>?): COpaquePointer? = proc(procs, 5, "ntdll.dll", "RtlInterlockedFlushSList").toCPointer<CFunction<(Long) -> Long>>()!!(address(ListHead)).toCPointer<COpaque>()

fun RtlInterlockedFlushSList(ListHead: CValuesRef<*>?): COpaquePointer? = memScoped { RtlInterlockedFlushSList(ListHead?.getPointer(this)) }

fun RtlQueryDepthSList(ListHead: CPointer<*>?): UShort = proc(procs, 6, "ntdll.dll", "RtlQueryDepthSList").toCPointer<CFunction<(Long) -> Int>>()!!(address(ListHead)).toUShort()

fun RtlQueryDepthSList(ListHead: CValuesRef<*>?): UShort = memScoped { RtlQueryDepthSList(ListHead?.getPointer(this)) }

typealias COMPARTMENT_ID = Int

const val UNSPECIFIED_COMPARTMENT_ID: Int = 0

const val DEFAULT_COMPARTMENT_ID: Int = 1

class CSTRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var MaximumLength: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias EVENT_TYPE = Int

const val NotificationEvent: Int = 0

const val SynchronizationEvent: Int = 1

typealias EXCEPTION_DISPOSITION = Int

const val ExceptionContinueExecution: Int = 0

const val ExceptionContinueSearch: Int = 1

const val ExceptionNestedException: Int = 2

const val ExceptionCollidedUnwind: Int = 3

class EXCEPTION_REGISTRATION_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Handler: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class FLOATING_SAVE_AREA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 4)

    var ControlWord: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var StatusWord: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TagWord: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ErrorOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ErrorSelector: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DataOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var DataSelector: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val RegisterArea: CPointer<UByteVar> get() = arrayMemberAt(28L)
    var Cr0NpxState: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
}

class LIST_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Flink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Blink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class LIST_ENTRY32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Flink: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Blink: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class LIST_ENTRY64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Flink: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Blink: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias NT_PRODUCT_TYPE = Int

const val NtProductWinNt: Int = 1

const val NtProductLanManNt: Int = 2

const val NtProductServer: Int = 3

class NT_TIB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var FiberData: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var Version: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var ExceptionList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var StackBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var StackLimit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SubSystemTib: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(32L)
    var ArbitraryUserPointer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Self: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class OBJECTID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Lineage: GUID get() = memberAt(0L)
    var Uniquifier: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class PROCESSOR_NUMBER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var Group: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Number: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class QUAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var UseThisFieldToCopy: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
        var DoNotUseThisField: Double
            get() = memberAt<DoubleVar>(0L).value
            set(value) {
                memberAt<DoubleVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class RTL_BALANCED_NODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var Left: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var Right: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        val Children: CPointer<COpaquePointerVar> get() = arrayMemberAt(0L)
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var ParentValue: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    val Anonymous1: _Anonymous1_e__Union get() = memberAt(0L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(16L)
}

class SINGLE_LIST_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SINGLE_LIST_ENTRY32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Next: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class SLIST_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class SLIST_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        val Next: SINGLE_LIST_ENTRY get() = memberAt(0L)
        var Depth: UShort
            get() = memberAt<UShortVar>(8L).value
            set(value) {
                memberAt<UShortVar>(8L).value = value
            }
        var CpuId: UShort
            get() = memberAt<UShortVar>(10L).value
            set(value) {
                memberAt<UShortVar>(10L).value = value
            }
    }

    class _HeaderX64_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var _bitfield1: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var _bitfield2: ULong
            get() = memberAt<ULongVar>(8L).value
            set(value) {
                memberAt<ULongVar>(8L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    val HeaderX64: _HeaderX64_e__Struct get() = memberAt(0L)
}

class STRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var MaximumLength: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class STRING32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var MaximumLength: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Buffer: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class STRING64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var MaximumLength: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Buffer: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias SUITE_TYPE = Int

const val SmallBusiness: Int = 0

const val Enterprise: Int = 1

const val BackOffice: Int = 2

const val CommunicationServer: Int = 3

const val TerminalServer: Int = 4

const val SmallBusinessRestricted: Int = 5

const val EmbeddedNT: Int = 6

const val DataCenter: Int = 7

const val SingleUserTS: Int = 8

const val Personal: Int = 9

const val Blade: Int = 10

const val EmbeddedRestricted: Int = 11

const val SecurityAppliance: Int = 12

const val StorageServer: Int = 13

const val ComputeServer: Int = 14

const val WHServer: Int = 15

const val PhoneNT: Int = 16

const val MultiUserTS: Int = 17

const val MaxSuiteType: Int = 18

typealias TIMER_TYPE = Int

const val NotificationTimer: Int = 0

const val SynchronizationTimer: Int = 1

typealias WAIT_TYPE = Int

const val WaitAll: Int = 0

const val WaitAny: Int = 1

const val WaitNotification: Int = 2

const val WaitDequeue: Int = 3

const val WaitDpc: Int = 4

class WNF_STATE_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Data: CPointer<UIntVar> get() = arrayMemberAt(0L)
}

