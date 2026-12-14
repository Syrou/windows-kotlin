@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.mixedreality

import kotlinx.cinterop.*
import windows.runtime.*

val PERCEPTIONFIELD_StateStream_TimeStamps: CValue<GUID> get() = guidOf(0xaa886119u, 0xf32fu, 0x49bfu, 0x92caf9ddf784d297uL)

class PERCEPTION_PAYLOAD_FIELD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val FieldId: GUID get() = memberAt(0L)
    var OffsetInBytes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var SizeInBytes: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class PERCEPTION_STATE_STREAM_TIMESTAMPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InputTimestampInQpcCounts: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var AvailableTimestampInQpcCounts: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

