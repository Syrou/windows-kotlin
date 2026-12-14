@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.foundation.numerics

import kotlinx.cinterop.*
import windows.runtime.*

data class Matrix3x2(val m11: Float, val m12: Float, val m21: Float, val m22: Float, val m31: Float, val m32: Float) {
    fun write(memory: COpaquePointer) {
        fieldAt<FloatVar>(memory, 0L).value = m11
        fieldAt<FloatVar>(memory, 4L).value = m12
        fieldAt<FloatVar>(memory, 8L).value = m21
        fieldAt<FloatVar>(memory, 12L).value = m22
        fieldAt<FloatVar>(memory, 16L).value = m31
        fieldAt<FloatVar>(memory, 20L).value = m32
    }

    companion object {
        fun read(memory: COpaquePointer): Matrix3x2 = Matrix3x2(fieldAt<FloatVar>(memory, 0L).value, fieldAt<FloatVar>(memory, 4L).value, fieldAt<FloatVar>(memory, 8L).value, fieldAt<FloatVar>(memory, 12L).value, fieldAt<FloatVar>(memory, 16L).value, fieldAt<FloatVar>(memory, 20L).value)
    }
}

data class Matrix4x4(val m11: Float, val m12: Float, val m13: Float, val m14: Float, val m21: Float, val m22: Float, val m23: Float, val m24: Float, val m31: Float, val m32: Float, val m33: Float, val m34: Float, val m41: Float, val m42: Float, val m43: Float, val m44: Float) {
    fun write(memory: COpaquePointer) {
        fieldAt<FloatVar>(memory, 0L).value = m11
        fieldAt<FloatVar>(memory, 4L).value = m12
        fieldAt<FloatVar>(memory, 8L).value = m13
        fieldAt<FloatVar>(memory, 12L).value = m14
        fieldAt<FloatVar>(memory, 16L).value = m21
        fieldAt<FloatVar>(memory, 20L).value = m22
        fieldAt<FloatVar>(memory, 24L).value = m23
        fieldAt<FloatVar>(memory, 28L).value = m24
        fieldAt<FloatVar>(memory, 32L).value = m31
        fieldAt<FloatVar>(memory, 36L).value = m32
        fieldAt<FloatVar>(memory, 40L).value = m33
        fieldAt<FloatVar>(memory, 44L).value = m34
        fieldAt<FloatVar>(memory, 48L).value = m41
        fieldAt<FloatVar>(memory, 52L).value = m42
        fieldAt<FloatVar>(memory, 56L).value = m43
        fieldAt<FloatVar>(memory, 60L).value = m44
    }

    companion object {
        fun read(memory: COpaquePointer): Matrix4x4 = Matrix4x4(fieldAt<FloatVar>(memory, 0L).value, fieldAt<FloatVar>(memory, 4L).value, fieldAt<FloatVar>(memory, 8L).value, fieldAt<FloatVar>(memory, 12L).value, fieldAt<FloatVar>(memory, 16L).value, fieldAt<FloatVar>(memory, 20L).value, fieldAt<FloatVar>(memory, 24L).value, fieldAt<FloatVar>(memory, 28L).value, fieldAt<FloatVar>(memory, 32L).value, fieldAt<FloatVar>(memory, 36L).value, fieldAt<FloatVar>(memory, 40L).value, fieldAt<FloatVar>(memory, 44L).value, fieldAt<FloatVar>(memory, 48L).value, fieldAt<FloatVar>(memory, 52L).value, fieldAt<FloatVar>(memory, 56L).value, fieldAt<FloatVar>(memory, 60L).value)
    }
}

data class Vector3(val x: Float, val y: Float, val z: Float) {
    fun write(memory: COpaquePointer) {
        fieldAt<FloatVar>(memory, 0L).value = x
        fieldAt<FloatVar>(memory, 4L).value = y
        fieldAt<FloatVar>(memory, 8L).value = z
    }

    companion object {
        fun read(memory: COpaquePointer): Vector3 = Vector3(fieldAt<FloatVar>(memory, 0L).value, fieldAt<FloatVar>(memory, 4L).value, fieldAt<FloatVar>(memory, 8L).value)
    }
}

data class Plane(val normal: windows.foundation.numerics.Vector3, val d: Float) {
    fun write(memory: COpaquePointer) {
        normal.write(shifted(memory, 0L))
        fieldAt<FloatVar>(memory, 12L).value = d
    }

    companion object {
        fun read(memory: COpaquePointer): Plane = Plane(windows.foundation.numerics.Vector3.read(shifted(memory, 0L)), fieldAt<FloatVar>(memory, 12L).value)
    }
}

data class Quaternion(val x: Float, val y: Float, val z: Float, val w: Float) {
    fun write(memory: COpaquePointer) {
        fieldAt<FloatVar>(memory, 0L).value = x
        fieldAt<FloatVar>(memory, 4L).value = y
        fieldAt<FloatVar>(memory, 8L).value = z
        fieldAt<FloatVar>(memory, 12L).value = w
    }

    companion object {
        fun read(memory: COpaquePointer): Quaternion = Quaternion(fieldAt<FloatVar>(memory, 0L).value, fieldAt<FloatVar>(memory, 4L).value, fieldAt<FloatVar>(memory, 8L).value, fieldAt<FloatVar>(memory, 12L).value)
    }
}

data class Rational(val numerator: UInt, val denominator: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = numerator
        fieldAt<UIntVar>(memory, 4L).value = denominator
    }

    companion object {
        fun read(memory: COpaquePointer): Rational = Rational(fieldAt<UIntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value)
    }
}

data class Vector2(val x: Float, val y: Float) {
    fun write(memory: COpaquePointer) {
        fieldAt<FloatVar>(memory, 0L).value = x
        fieldAt<FloatVar>(memory, 4L).value = y
    }

    companion object {
        fun read(memory: COpaquePointer): Vector2 = Vector2(fieldAt<FloatVar>(memory, 0L).value, fieldAt<FloatVar>(memory, 4L).value)
    }
}

data class Vector4(val x: Float, val y: Float, val z: Float, val w: Float) {
    fun write(memory: COpaquePointer) {
        fieldAt<FloatVar>(memory, 0L).value = x
        fieldAt<FloatVar>(memory, 4L).value = y
        fieldAt<FloatVar>(memory, 8L).value = z
        fieldAt<FloatVar>(memory, 12L).value = w
    }

    companion object {
        fun read(memory: COpaquePointer): Vector4 = Vector4(fieldAt<FloatVar>(memory, 0L).value, fieldAt<FloatVar>(memory, 4L).value, fieldAt<FloatVar>(memory, 8L).value, fieldAt<FloatVar>(memory, 12L).value)
    }
}

