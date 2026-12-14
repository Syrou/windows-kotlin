@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.graphics

import kotlinx.cinterop.*
import windows.runtime.*

data class DisplayAdapterId(val lowPart: UInt, val highPart: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = lowPart
        fieldAt<IntVar>(memory, 4L).value = highPart
    }

    companion object {
        fun read(memory: COpaquePointer): DisplayAdapterId = DisplayAdapterId(fieldAt<UIntVar>(memory, 0L).value, fieldAt<IntVar>(memory, 4L).value)
    }
}

data class DisplayId(val value: ULong) {
    fun write(memory: COpaquePointer) {
        fieldAt<ULongVar>(memory, 0L).value = value
    }

    companion object {
        fun read(memory: COpaquePointer): DisplayId = DisplayId(fieldAt<ULongVar>(memory, 0L).value)
    }
}

class IGeometrySource2D(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcaff7902u, 0x670cu, 0x4181u, 0xa624da977203b845uL)
    }
}

data class PointInt32(val x: Int, val y: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = x
        fieldAt<IntVar>(memory, 4L).value = y
    }

    companion object {
        fun read(memory: COpaquePointer): PointInt32 = PointInt32(fieldAt<IntVar>(memory, 0L).value, fieldAt<IntVar>(memory, 4L).value)
    }
}

data class RectInt32(val x: Int, val y: Int, val width: Int, val height: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = x
        fieldAt<IntVar>(memory, 4L).value = y
        fieldAt<IntVar>(memory, 8L).value = width
        fieldAt<IntVar>(memory, 12L).value = height
    }

    companion object {
        fun read(memory: COpaquePointer): RectInt32 = RectInt32(fieldAt<IntVar>(memory, 0L).value, fieldAt<IntVar>(memory, 4L).value, fieldAt<IntVar>(memory, 8L).value, fieldAt<IntVar>(memory, 12L).value)
    }
}

data class SizeInt32(val width: Int, val height: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = width
        fieldAt<IntVar>(memory, 4L).value = height
    }

    companion object {
        fun read(memory: COpaquePointer): SizeInt32 = SizeInt32(fieldAt<IntVar>(memory, 0L).value, fieldAt<IntVar>(memory, 4L).value)
    }
}

