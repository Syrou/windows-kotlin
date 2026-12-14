@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.direct2d.common

import kotlinx.cinterop.*
import windows.runtime.*

typealias D2D1_2DAFFINETRANSFORM_INTERPOLATION_MODE = Int

const val D2D1_2DAFFINETRANSFORM_INTERPOLATION_MODE_NEAREST_NEIGHBOR: Int = 0

const val D2D1_2DAFFINETRANSFORM_INTERPOLATION_MODE_LINEAR: Int = 1

const val D2D1_2DAFFINETRANSFORM_INTERPOLATION_MODE_CUBIC: Int = 2

const val D2D1_2DAFFINETRANSFORM_INTERPOLATION_MODE_MULTI_SAMPLE_LINEAR: Int = 3

const val D2D1_2DAFFINETRANSFORM_INTERPOLATION_MODE_ANISOTROPIC: Int = 4

const val D2D1_2DAFFINETRANSFORM_INTERPOLATION_MODE_HIGH_QUALITY_CUBIC: Int = 5

typealias D2D1_ALPHA_MODE = Int

const val D2D1_ALPHA_MODE_UNKNOWN: Int = 0

const val D2D1_ALPHA_MODE_PREMULTIPLIED: Int = 1

const val D2D1_ALPHA_MODE_STRAIGHT: Int = 2

const val D2D1_ALPHA_MODE_IGNORE: Int = 3

class D2D1_BEZIER_SEGMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val point1: D2D_POINT_2F get() = memberAt(0L)
    val point2: D2D_POINT_2F get() = memberAt(8L)
    val point3: D2D_POINT_2F get() = memberAt(16L)
}

typealias D2D1_BLEND_MODE = Int

const val D2D1_BLEND_MODE_MULTIPLY: Int = 0

const val D2D1_BLEND_MODE_SCREEN: Int = 1

const val D2D1_BLEND_MODE_DARKEN: Int = 2

const val D2D1_BLEND_MODE_LIGHTEN: Int = 3

const val D2D1_BLEND_MODE_DISSOLVE: Int = 4

const val D2D1_BLEND_MODE_COLOR_BURN: Int = 5

const val D2D1_BLEND_MODE_LINEAR_BURN: Int = 6

const val D2D1_BLEND_MODE_DARKER_COLOR: Int = 7

const val D2D1_BLEND_MODE_LIGHTER_COLOR: Int = 8

const val D2D1_BLEND_MODE_COLOR_DODGE: Int = 9

const val D2D1_BLEND_MODE_LINEAR_DODGE: Int = 10

const val D2D1_BLEND_MODE_OVERLAY: Int = 11

const val D2D1_BLEND_MODE_SOFT_LIGHT: Int = 12

const val D2D1_BLEND_MODE_HARD_LIGHT: Int = 13

const val D2D1_BLEND_MODE_VIVID_LIGHT: Int = 14

const val D2D1_BLEND_MODE_LINEAR_LIGHT: Int = 15

const val D2D1_BLEND_MODE_PIN_LIGHT: Int = 16

const val D2D1_BLEND_MODE_HARD_MIX: Int = 17

const val D2D1_BLEND_MODE_DIFFERENCE: Int = 18

const val D2D1_BLEND_MODE_EXCLUSION: Int = 19

const val D2D1_BLEND_MODE_HUE: Int = 20

const val D2D1_BLEND_MODE_SATURATION: Int = 21

const val D2D1_BLEND_MODE_COLOR: Int = 22

const val D2D1_BLEND_MODE_LUMINOSITY: Int = 23

const val D2D1_BLEND_MODE_SUBTRACT: Int = 24

const val D2D1_BLEND_MODE_DIVISION: Int = 25

typealias D2D1_BORDER_MODE = Int

const val D2D1_BORDER_MODE_SOFT: Int = 0

const val D2D1_BORDER_MODE_HARD: Int = 1

typealias D2D1_COLORMATRIX_ALPHA_MODE = Int

const val D2D1_COLORMATRIX_ALPHA_MODE_PREMULTIPLIED: Int = 1

const val D2D1_COLORMATRIX_ALPHA_MODE_STRAIGHT: Int = 2

class D2D1_COLOR_F(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var r: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var g: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var b: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var a: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

typealias D2D1_COMPOSITE_MODE = Int

const val D2D1_COMPOSITE_MODE_SOURCE_OVER: Int = 0

const val D2D1_COMPOSITE_MODE_DESTINATION_OVER: Int = 1

const val D2D1_COMPOSITE_MODE_SOURCE_IN: Int = 2

const val D2D1_COMPOSITE_MODE_DESTINATION_IN: Int = 3

const val D2D1_COMPOSITE_MODE_SOURCE_OUT: Int = 4

const val D2D1_COMPOSITE_MODE_DESTINATION_OUT: Int = 5

const val D2D1_COMPOSITE_MODE_SOURCE_ATOP: Int = 6

const val D2D1_COMPOSITE_MODE_DESTINATION_ATOP: Int = 7

const val D2D1_COMPOSITE_MODE_XOR: Int = 8

const val D2D1_COMPOSITE_MODE_PLUS: Int = 9

const val D2D1_COMPOSITE_MODE_SOURCE_COPY: Int = 10

const val D2D1_COMPOSITE_MODE_BOUNDED_SOURCE_COPY: Int = 11

const val D2D1_COMPOSITE_MODE_MASK_INVERT: Int = 12

typealias D2D1_FIGURE_BEGIN = Int

const val D2D1_FIGURE_BEGIN_FILLED: Int = 0

const val D2D1_FIGURE_BEGIN_HOLLOW: Int = 1

typealias D2D1_FIGURE_END = Int

const val D2D1_FIGURE_END_OPEN: Int = 0

const val D2D1_FIGURE_END_CLOSED: Int = 1

typealias D2D1_FILL_MODE = Int

const val D2D1_FILL_MODE_ALTERNATE: Int = 0

const val D2D1_FILL_MODE_WINDING: Int = 1

class D2D1_GRADIENT_STOP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var position: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    val color: D2D1_COLOR_F get() = memberAt(4L)
}

typealias D2D1_PATH_SEGMENT = Int

const val D2D1_PATH_SEGMENT_NONE: Int = 0

const val D2D1_PATH_SEGMENT_FORCE_UNSTROKED: Int = 1

const val D2D1_PATH_SEGMENT_FORCE_ROUND_LINE_JOIN: Int = 2

class D2D1_PIXEL_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var format: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var alphaMode: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias D2D1_TURBULENCE_NOISE = Int

const val D2D1_TURBULENCE_NOISE_FRACTAL_SUM: Int = 0

const val D2D1_TURBULENCE_NOISE_TURBULENCE: Int = 1

class D2D_COLOR_F(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var r: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var g: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var b: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var a: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

class D2D_MATRIX_3X2_F(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 4)

        class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            var m11: Float
                get() = memberAt<FloatVar>(0L).value
                set(value) {
                    memberAt<FloatVar>(0L).value = value
                }
            var m12: Float
                get() = memberAt<FloatVar>(4L).value
                set(value) {
                    memberAt<FloatVar>(4L).value = value
                }
            var m21: Float
                get() = memberAt<FloatVar>(8L).value
                set(value) {
                    memberAt<FloatVar>(8L).value = value
                }
            var m22: Float
                get() = memberAt<FloatVar>(12L).value
                set(value) {
                    memberAt<FloatVar>(12L).value = value
                }
            var dx: Float
                get() = memberAt<FloatVar>(16L).value
                set(value) {
                    memberAt<FloatVar>(16L).value = value
                }
            var dy: Float
                get() = memberAt<FloatVar>(20L).value
                set(value) {
                    memberAt<FloatVar>(20L).value = value
                }
        }

        class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 4)

            var _11: Float
                get() = memberAt<FloatVar>(0L).value
                set(value) {
                    memberAt<FloatVar>(0L).value = value
                }
            var _12: Float
                get() = memberAt<FloatVar>(4L).value
                set(value) {
                    memberAt<FloatVar>(4L).value = value
                }
            var _21: Float
                get() = memberAt<FloatVar>(8L).value
                set(value) {
                    memberAt<FloatVar>(8L).value = value
                }
            var _22: Float
                get() = memberAt<FloatVar>(12L).value
                set(value) {
                    memberAt<FloatVar>(12L).value = value
                }
            var _31: Float
                get() = memberAt<FloatVar>(16L).value
                set(value) {
                    memberAt<FloatVar>(16L).value = value
                }
            var _32: Float
                get() = memberAt<FloatVar>(20L).value
                set(value) {
                    memberAt<FloatVar>(20L).value = value
                }
        }

        val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
        val Anonymous2: _Anonymous2_e__Struct get() = memberAt(0L)
        val m: CPointer<FloatVar> get() = arrayMemberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class D2D_MATRIX_4X3_F(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(48, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(48, 4)

            var _11: Float
                get() = memberAt<FloatVar>(0L).value
                set(value) {
                    memberAt<FloatVar>(0L).value = value
                }
            var _12: Float
                get() = memberAt<FloatVar>(4L).value
                set(value) {
                    memberAt<FloatVar>(4L).value = value
                }
            var _13: Float
                get() = memberAt<FloatVar>(8L).value
                set(value) {
                    memberAt<FloatVar>(8L).value = value
                }
            var _21: Float
                get() = memberAt<FloatVar>(12L).value
                set(value) {
                    memberAt<FloatVar>(12L).value = value
                }
            var _22: Float
                get() = memberAt<FloatVar>(16L).value
                set(value) {
                    memberAt<FloatVar>(16L).value = value
                }
            var _23: Float
                get() = memberAt<FloatVar>(20L).value
                set(value) {
                    memberAt<FloatVar>(20L).value = value
                }
            var _31: Float
                get() = memberAt<FloatVar>(24L).value
                set(value) {
                    memberAt<FloatVar>(24L).value = value
                }
            var _32: Float
                get() = memberAt<FloatVar>(28L).value
                set(value) {
                    memberAt<FloatVar>(28L).value = value
                }
            var _33: Float
                get() = memberAt<FloatVar>(32L).value
                set(value) {
                    memberAt<FloatVar>(32L).value = value
                }
            var _41: Float
                get() = memberAt<FloatVar>(36L).value
                set(value) {
                    memberAt<FloatVar>(36L).value = value
                }
            var _42: Float
                get() = memberAt<FloatVar>(40L).value
                set(value) {
                    memberAt<FloatVar>(40L).value = value
                }
            var _43: Float
                get() = memberAt<FloatVar>(44L).value
                set(value) {
                    memberAt<FloatVar>(44L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        val m: CPointer<FloatVar> get() = arrayMemberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class D2D_MATRIX_4X4_F(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(64, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(64, 4)

            var _11: Float
                get() = memberAt<FloatVar>(0L).value
                set(value) {
                    memberAt<FloatVar>(0L).value = value
                }
            var _12: Float
                get() = memberAt<FloatVar>(4L).value
                set(value) {
                    memberAt<FloatVar>(4L).value = value
                }
            var _13: Float
                get() = memberAt<FloatVar>(8L).value
                set(value) {
                    memberAt<FloatVar>(8L).value = value
                }
            var _14: Float
                get() = memberAt<FloatVar>(12L).value
                set(value) {
                    memberAt<FloatVar>(12L).value = value
                }
            var _21: Float
                get() = memberAt<FloatVar>(16L).value
                set(value) {
                    memberAt<FloatVar>(16L).value = value
                }
            var _22: Float
                get() = memberAt<FloatVar>(20L).value
                set(value) {
                    memberAt<FloatVar>(20L).value = value
                }
            var _23: Float
                get() = memberAt<FloatVar>(24L).value
                set(value) {
                    memberAt<FloatVar>(24L).value = value
                }
            var _24: Float
                get() = memberAt<FloatVar>(28L).value
                set(value) {
                    memberAt<FloatVar>(28L).value = value
                }
            var _31: Float
                get() = memberAt<FloatVar>(32L).value
                set(value) {
                    memberAt<FloatVar>(32L).value = value
                }
            var _32: Float
                get() = memberAt<FloatVar>(36L).value
                set(value) {
                    memberAt<FloatVar>(36L).value = value
                }
            var _33: Float
                get() = memberAt<FloatVar>(40L).value
                set(value) {
                    memberAt<FloatVar>(40L).value = value
                }
            var _34: Float
                get() = memberAt<FloatVar>(44L).value
                set(value) {
                    memberAt<FloatVar>(44L).value = value
                }
            var _41: Float
                get() = memberAt<FloatVar>(48L).value
                set(value) {
                    memberAt<FloatVar>(48L).value = value
                }
            var _42: Float
                get() = memberAt<FloatVar>(52L).value
                set(value) {
                    memberAt<FloatVar>(52L).value = value
                }
            var _43: Float
                get() = memberAt<FloatVar>(56L).value
                set(value) {
                    memberAt<FloatVar>(56L).value = value
                }
            var _44: Float
                get() = memberAt<FloatVar>(60L).value
                set(value) {
                    memberAt<FloatVar>(60L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        val m: CPointer<FloatVar> get() = arrayMemberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class D2D_MATRIX_5X4_F(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(80, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(80, 4)

            var _11: Float
                get() = memberAt<FloatVar>(0L).value
                set(value) {
                    memberAt<FloatVar>(0L).value = value
                }
            var _12: Float
                get() = memberAt<FloatVar>(4L).value
                set(value) {
                    memberAt<FloatVar>(4L).value = value
                }
            var _13: Float
                get() = memberAt<FloatVar>(8L).value
                set(value) {
                    memberAt<FloatVar>(8L).value = value
                }
            var _14: Float
                get() = memberAt<FloatVar>(12L).value
                set(value) {
                    memberAt<FloatVar>(12L).value = value
                }
            var _21: Float
                get() = memberAt<FloatVar>(16L).value
                set(value) {
                    memberAt<FloatVar>(16L).value = value
                }
            var _22: Float
                get() = memberAt<FloatVar>(20L).value
                set(value) {
                    memberAt<FloatVar>(20L).value = value
                }
            var _23: Float
                get() = memberAt<FloatVar>(24L).value
                set(value) {
                    memberAt<FloatVar>(24L).value = value
                }
            var _24: Float
                get() = memberAt<FloatVar>(28L).value
                set(value) {
                    memberAt<FloatVar>(28L).value = value
                }
            var _31: Float
                get() = memberAt<FloatVar>(32L).value
                set(value) {
                    memberAt<FloatVar>(32L).value = value
                }
            var _32: Float
                get() = memberAt<FloatVar>(36L).value
                set(value) {
                    memberAt<FloatVar>(36L).value = value
                }
            var _33: Float
                get() = memberAt<FloatVar>(40L).value
                set(value) {
                    memberAt<FloatVar>(40L).value = value
                }
            var _34: Float
                get() = memberAt<FloatVar>(44L).value
                set(value) {
                    memberAt<FloatVar>(44L).value = value
                }
            var _41: Float
                get() = memberAt<FloatVar>(48L).value
                set(value) {
                    memberAt<FloatVar>(48L).value = value
                }
            var _42: Float
                get() = memberAt<FloatVar>(52L).value
                set(value) {
                    memberAt<FloatVar>(52L).value = value
                }
            var _43: Float
                get() = memberAt<FloatVar>(56L).value
                set(value) {
                    memberAt<FloatVar>(56L).value = value
                }
            var _44: Float
                get() = memberAt<FloatVar>(60L).value
                set(value) {
                    memberAt<FloatVar>(60L).value = value
                }
            var _51: Float
                get() = memberAt<FloatVar>(64L).value
                set(value) {
                    memberAt<FloatVar>(64L).value = value
                }
            var _52: Float
                get() = memberAt<FloatVar>(68L).value
                set(value) {
                    memberAt<FloatVar>(68L).value = value
                }
            var _53: Float
                get() = memberAt<FloatVar>(72L).value
                set(value) {
                    memberAt<FloatVar>(72L).value = value
                }
            var _54: Float
                get() = memberAt<FloatVar>(76L).value
                set(value) {
                    memberAt<FloatVar>(76L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        val m: CPointer<FloatVar> get() = arrayMemberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class D2D_POINT_2F(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var x: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var y: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

class D2D_POINT_2U(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var x: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var y: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class D2D_RECT_F(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var left: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var top: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var right: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var bottom: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

class D2D_RECT_U(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var left: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var top: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var right: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var bottom: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class D2D_SIZE_F(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var width: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var height: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

class D2D_SIZE_U(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var width: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var height: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class D2D_VECTOR_2F(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var x: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var y: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

class D2D_VECTOR_3F(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var x: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var y: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var z: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

class D2D_VECTOR_4F(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var x: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var y: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var z: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var w: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

private fun abiID2D1SimplifiedGeometrySink_3(self: COpaquePointer?, a0: Int): Unit = method(self, 3).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1SimplifiedGeometrySink_4(self: COpaquePointer?, a0: Int): Unit = method(self, 4).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1SimplifiedGeometrySink_5(self: COpaquePointer?, a0: CValue<D2D_POINT_2F>, a1: Int): Unit = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<D2D_POINT_2F>()), a1) }

private fun abiID2D1SimplifiedGeometrySink_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Unit = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt())

private fun abiID2D1SimplifiedGeometrySink_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Unit = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt())

private fun abiID2D1SimplifiedGeometrySink_8(self: COpaquePointer?, a0: Int): Unit = method(self, 8).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1SimplifiedGeometrySink_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID2D1SimplifiedGeometrySink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetFillMode(fillMode: Int): Unit = abiID2D1SimplifiedGeometrySink_3(ptr, fillMode)
    fun SetSegmentFlags(vertexFlags: Int): Unit = abiID2D1SimplifiedGeometrySink_4(ptr, vertexFlags)
    fun BeginFigure(startPoint: CValue<D2D_POINT_2F>, figureBegin: Int): Unit = abiID2D1SimplifiedGeometrySink_5(ptr, startPoint, figureBegin)
    fun AddLines(points: CPointer<*>?, pointsCount: UInt): Unit = abiID2D1SimplifiedGeometrySink_6(ptr, points, pointsCount)
    fun AddLines(points: CValuesRef<*>?, pointsCount: UInt): Unit = memScoped { AddLines(points?.getPointer(this), pointsCount) }
    fun AddBeziers(beziers: CPointer<*>?, beziersCount: UInt): Unit = abiID2D1SimplifiedGeometrySink_7(ptr, beziers, beziersCount)
    fun AddBeziers(beziers: CValuesRef<*>?, beziersCount: UInt): Unit = memScoped { AddBeziers(beziers?.getPointer(this), beziersCount) }
    fun EndFigure(figureEnd: Int): Unit = abiID2D1SimplifiedGeometrySink_8(ptr, figureEnd)
    fun Close(): Int = checkHresult(abiID2D1SimplifiedGeometrySink_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd9069eu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1SimplifiedGeometrySinkImpl {
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd9069eu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd9069eu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1SimplifiedGeometrySinkImpl).Close() } },
            ))
        }
    }
}

