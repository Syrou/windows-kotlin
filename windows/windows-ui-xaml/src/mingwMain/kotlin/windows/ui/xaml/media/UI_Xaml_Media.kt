@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.media

import kotlinx.cinterop.*
import windows.runtime.*

object AcrylicBackgroundSource {
    const val HostBackdrop: Int = 0
    const val Backdrop: Int = 1
}

private fun abiIAcrylicBrush_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcrylicBrush_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAcrylicBrush_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcrylicBrush_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIAcrylicBrush_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcrylicBrush_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAcrylicBrush_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcrylicBrush_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIAcrylicBrush_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcrylicBrush_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IReference_Double: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)

private fun abiIReference_1_6_30824(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Double(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReference_1_6_30824(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)
    }
}

private fun abiIAcrylicBrush2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcrylicBrush2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcrylicBrushStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcrylicBrushStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcrylicBrushStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcrylicBrushStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcrylicBrushStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAcrylicBrushStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AcrylicBrush(ptr: COpaquePointer) : Inspectable(ptr) {
    var backgroundSource: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAcrylicBrush_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAcrylicBrush_7(ptr, value))
        }
    var tintColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAcrylicBrush_8(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIAcrylicBrush_9(ptr, byValue(s0, 4L)))
        }
    var tintOpacity: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAcrylicBrush_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAcrylicBrush_11(ptr, value))
        }
    var tintTransitionDuration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAcrylicBrush_12(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIAcrylicBrush_13(ptr, byValue(s0, 8L)))
        }
    var alwaysUseFallback: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAcrylicBrush_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAcrylicBrush_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var tintLuminosityOpacity: windows.ui.xaml.media.IReference_Double?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAcrylicBrush2_6(query(this@AcrylicBrush.ptr, guidOf(0xc9645383u, 0xb19eu, 0x5ac0u, 0x86ff3d90506dbcdauL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.IReference_Double(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)) }
            checkHresult(abiIAcrylicBrush2_7(query(this@AcrylicBrush.ptr, guidOf(0xc9645383u, 0xb19eu, 0x5ac0u, 0x86ff3d90506dbcdauL)), q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79bbcf4eu, 0xcd66u, 0x4f1bu, 0xa8b6cd6d2977c18duL)
        val tintLuminosityOpacityProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAcrylicBrushStatics2_6(factory("Windows.UI.Xaml.Media.AcrylicBrush", guidOf(0x129188a8u, 0xbf11u, 0x5bbcu, 0x84458c510e5926c0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val backgroundSourceProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAcrylicBrushStatics_6(factory("Windows.UI.Xaml.Media.AcrylicBrush", guidOf(0x2787fd79u, 0xa3dau, 0x423fu, 0xb81a599147971523uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val tintColorProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAcrylicBrushStatics_7(factory("Windows.UI.Xaml.Media.AcrylicBrush", guidOf(0x2787fd79u, 0xa3dau, 0x423fu, 0xb81a599147971523uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val tintOpacityProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAcrylicBrushStatics_8(factory("Windows.UI.Xaml.Media.AcrylicBrush", guidOf(0x2787fd79u, 0xa3dau, 0x423fu, 0xb81a599147971523uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val tintTransitionDurationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAcrylicBrushStatics_9(factory("Windows.UI.Xaml.Media.AcrylicBrush", guidOf(0x2787fd79u, 0xa3dau, 0x423fu, 0xb81a599147971523uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val alwaysUseFallbackProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAcrylicBrushStatics_10(factory("Windows.UI.Xaml.Media.AcrylicBrush", guidOf(0x2787fd79u, 0xa3dau, 0x423fu, 0xb81a599147971523uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

object AlignmentX {
    const val Left: Int = 0
    const val Center: Int = 1
    const val Right: Int = 2
}

object AlignmentY {
    const val Top: Int = 0
    const val Center: Int = 1
    const val Bottom: Int = 2
}

private fun abiIArcSegment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIArcSegment_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIArcSegment_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIArcSegment_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIArcSegment_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIArcSegment_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIArcSegment_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIArcSegment_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIArcSegment_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIArcSegment_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIArcSegmentStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIArcSegmentStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIArcSegmentStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIArcSegmentStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIArcSegmentStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ArcSegment(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.ArcSegment"))
    var point: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIArcSegment_6(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIArcSegment_7(ptr, byValue(s0, 8L)))
        }
    var size: windows.foundation.Size
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIArcSegment_8(ptr, out))
        windows.foundation.Size.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIArcSegment_9(ptr, byValue(s0, 8L)))
        }
    var rotationAngle: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIArcSegment_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIArcSegment_11(ptr, value))
        }
    var isLargeArc: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIArcSegment_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIArcSegment_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var sweepDirection: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIArcSegment_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIArcSegment_15(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7940c5fu, 0x63fbu, 0x4469u, 0x91bef1097c168052uL)
        val pointProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIArcSegmentStatics_6(factory("Windows.UI.Xaml.Media.ArcSegment", guidOf(0x82348f6eu, 0x8a69u, 0x4204u, 0x9c127207df317643uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val sizeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIArcSegmentStatics_7(factory("Windows.UI.Xaml.Media.ArcSegment", guidOf(0x82348f6eu, 0x8a69u, 0x4204u, 0x9c127207df317643uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val rotationAngleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIArcSegmentStatics_8(factory("Windows.UI.Xaml.Media.ArcSegment", guidOf(0x82348f6eu, 0x8a69u, 0x4204u, 0x9c127207df317643uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isLargeArcProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIArcSegmentStatics_9(factory("Windows.UI.Xaml.Media.ArcSegment", guidOf(0x82348f6eu, 0x8a69u, 0x4204u, 0x9c127207df317643uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val sweepDirectionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIArcSegmentStatics_10(factory("Windows.UI.Xaml.Media.ArcSegment", guidOf(0x82348f6eu, 0x8a69u, 0x4204u, 0x9c127207df317643uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

object AudioCategory {
    const val Other: Int = 0
    const val ForegroundOnlyMedia: Int = 1
    const val BackgroundCapableMedia: Int = 2
    const val Communications: Int = 3
    const val Alerts: Int = 4
    const val SoundEffects: Int = 5
    const val GameEffects: Int = 6
    const val GameMedia: Int = 7
    const val GameChat: Int = 8
    const val Speech: Int = 9
    const val Movie: Int = 10
    const val Media: Int = 11
}

object AudioDeviceType {
    const val Console: Int = 0
    const val Multimedia: Int = 1
    const val Communications: Int = 2
}

private fun abiIBezierSegment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBezierSegment_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIBezierSegment_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBezierSegment_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIBezierSegment_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBezierSegment_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIBezierSegmentStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBezierSegmentStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBezierSegmentStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BezierSegment(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.BezierSegment"))
    var point1: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBezierSegment_6(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIBezierSegment_7(ptr, byValue(s0, 8L)))
        }
    var point2: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBezierSegment_8(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIBezierSegment_9(ptr, byValue(s0, 8L)))
        }
    var point3: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIBezierSegment_10(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIBezierSegment_11(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf4bb9eeu, 0x8984u, 0x49b7u, 0x81df3f35994b95ebuL)
        val point1Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBezierSegmentStatics_6(factory("Windows.UI.Xaml.Media.BezierSegment", guidOf(0xc0287bacu, 0x1410u, 0x4530u, 0x84521c9d0ad1f341uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val point2Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBezierSegmentStatics_7(factory("Windows.UI.Xaml.Media.BezierSegment", guidOf(0xc0287bacu, 0x1410u, 0x4530u, 0x84521c9d0ad1f341uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val point3Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBezierSegmentStatics_8(factory("Windows.UI.Xaml.Media.BezierSegment", guidOf(0xc0287bacu, 0x1410u, 0x4530u, 0x84521c9d0ad1f341uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

class BitmapCache(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.BitmapCache"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79c2219eu, 0x44d2u, 0x4610u, 0x97359bec83809ecfuL)
    }
}

private fun abiIBrush_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBrush_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIBrush_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBrush_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBrush_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBrush_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBrushOverrides2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAnimationObject_6_30864(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBrushStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBrushStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBrushStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Brush(ptr: COpaquePointer) : Inspectable(ptr) {
    var opacity: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBrush_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBrush_7(ptr, value))
        }
    var transform: windows.ui.xaml.media.Transform?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBrush_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Transform(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBrush_9(ptr, value?.ptr))
        }
    var relativeTransform: windows.ui.xaml.media.Transform?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBrush_10(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Transform(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBrush_11(ptr, value?.ptr))
        }
    fun populatePropertyInfoOverride(propertyName: String, animationPropertyInfo: windows.ui.composition.AnimationPropertyInfo?): Unit = memScoped {
        val h0 = hstringOf(propertyName)
        checkHresult(abiIBrushOverrides2_6(query(this@Brush.ptr, guidOf(0xd092b151u, 0xd83bu, 0x5a81u, 0xa71ea1c7f8ad6963uL)), h0, animationPropertyInfo?.ptr))
        Unit
    }
    fun populatePropertyInfo(propertyName: String, propertyInfo: windows.ui.composition.AnimationPropertyInfo?): Unit = memScoped {
        val h0 = hstringOf(propertyName)
        checkHresult(abiIAnimationObject_6_30864(query(this@Brush.ptr, guidOf(0xe7141e0au, 0x4b8u, 0x4fc5u, 0xa4dc195392e57807uL)), h0, propertyInfo?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8806a321u, 0x1e06u, 0x422cu, 0xa1cc01696559e021uL)
        val opacityProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBrushStatics_6(factory("Windows.UI.Xaml.Media.Brush", guidOf(0xe70c3102u, 0x225u, 0x47f5u, 0xb22e0467619f6a22uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val transformProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBrushStatics_7(factory("Windows.UI.Xaml.Media.Brush", guidOf(0xe70c3102u, 0x225u, 0x47f5u, 0xb22e0467619f6a22uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val relativeTransformProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBrushStatics_8(factory("Windows.UI.Xaml.Media.Brush", guidOf(0xe70c3102u, 0x225u, 0x47f5u, 0xb22e0467619f6a22uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIVector_1_6_30868(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_30869(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Brush: CValue<GUID> get() = guidOf(0x2c463363u, 0xef52u, 0x5dd5u, 0xba90415d8933bec9uL)

private fun abiIVectorView_1_6_30870(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_30871(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_Brush(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.Brush?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.media.Brush? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_30870(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30871(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c463363u, 0xef52u, 0x5dd5u, 0xba90415d8933bec9uL)
    }
}

private fun abiIVector_1_8_30872(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_30873(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_30874(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_30875(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_30876(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_30877(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_30878(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_Brush: CValue<GUID> get() = guidOf(0x5d4853d4u, 0x3f43u, 0x5abau, 0xa074f21b30927bf6uL)

private fun abiIIterator_1_6_30879(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_30880(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_30881(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_Brush(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.media.Brush?>(ptr) {
    override val current: windows.ui.xaml.media.Brush? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_30879(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_30880(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_30881(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d4853d4u, 0x3f43u, 0x5abau, 0xa074f21b30927bf6uL)
    }
}

private fun abiIIterable_1_6_30882(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BrushCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.Brush?>(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.BrushCollection"))
    override operator fun get(index: UInt): windows.ui.xaml.media.Brush? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_30868(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.Brush(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_30869(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.media.IVectorView_Brush? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_30872(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.IVectorView_Brush(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.media.Brush?): Unit = memScoped {
        checkHresult(abiIVector_1_10_30873(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.media.Brush?): Unit = memScoped {
        checkHresult(abiIVector_1_11_30874(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_30875(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.media.Brush?): Unit = memScoped {
        checkHresult(abiIVector_1_13_30876(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_30877(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_30878(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.media.IIterator_Brush? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_30882(query(this@BrushCollection.ptr, guidOf(0xb07e92d5u, 0x6b3u, 0x5dd2u, 0x8d49349ffbd84634uL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.IIterator_Brush(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8cd84e4u, 0x3edfu, 0x5172u, 0x8f7710e910e5dc5duL)
    }
}

object BrushMappingMode {
    const val Absolute: Int = 0
    const val RelativeToBoundingBox: Int = 1
}

class CacheMode(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98dc8b11u, 0xc6f9u, 0x4dabu, 0xb8385fd5ec8c7350uL)
    }
}

object ColorInterpolationMode {
    const val ScRgbLinearInterpolation: Int = 0
    const val SRgbLinearInterpolation: Int = 1
}

private fun abiICompositeTransform_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeTransform_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiICompositeTransform_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeTransform_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiICompositeTransform_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeTransform_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiICompositeTransform_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeTransform_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiICompositeTransform_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeTransform_15(self: COpaquePointer?, a0: Double): Int = method(self, 15).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiICompositeTransform_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeTransform_17(self: COpaquePointer?, a0: Double): Int = method(self, 17).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiICompositeTransform_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeTransform_19(self: COpaquePointer?, a0: Double): Int = method(self, 19).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiICompositeTransform_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeTransform_21(self: COpaquePointer?, a0: Double): Int = method(self, 21).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiICompositeTransform_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeTransform_23(self: COpaquePointer?, a0: Double): Int = method(self, 23).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiICompositeTransformStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeTransformStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeTransformStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeTransformStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeTransformStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeTransformStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeTransformStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeTransformStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeTransformStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompositeTransform(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.CompositeTransform"))
    var centerX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICompositeTransform_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositeTransform_7(ptr, value))
        }
    var centerY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICompositeTransform_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositeTransform_9(ptr, value))
        }
    var scaleX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICompositeTransform_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositeTransform_11(ptr, value))
        }
    var scaleY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICompositeTransform_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositeTransform_13(ptr, value))
        }
    var skewX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICompositeTransform_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositeTransform_15(ptr, value))
        }
    var skewY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICompositeTransform_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositeTransform_17(ptr, value))
        }
    var rotation: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICompositeTransform_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositeTransform_19(ptr, value))
        }
    var translateX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICompositeTransform_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositeTransform_21(ptr, value))
        }
    var translateY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICompositeTransform_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositeTransform_23(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8a4385bu, 0xf24au, 0x4701u, 0xa265a78846f142b9uL)
        val centerXProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositeTransformStatics_6(factory("Windows.UI.Xaml.Media.CompositeTransform", guidOf(0x2f190c08u, 0x8266u, 0x496fu, 0x9653a18bd4f836aauL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val centerYProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositeTransformStatics_7(factory("Windows.UI.Xaml.Media.CompositeTransform", guidOf(0x2f190c08u, 0x8266u, 0x496fu, 0x9653a18bd4f836aauL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val scaleXProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositeTransformStatics_8(factory("Windows.UI.Xaml.Media.CompositeTransform", guidOf(0x2f190c08u, 0x8266u, 0x496fu, 0x9653a18bd4f836aauL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val scaleYProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositeTransformStatics_9(factory("Windows.UI.Xaml.Media.CompositeTransform", guidOf(0x2f190c08u, 0x8266u, 0x496fu, 0x9653a18bd4f836aauL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val skewXProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositeTransformStatics_10(factory("Windows.UI.Xaml.Media.CompositeTransform", guidOf(0x2f190c08u, 0x8266u, 0x496fu, 0x9653a18bd4f836aauL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val skewYProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositeTransformStatics_11(factory("Windows.UI.Xaml.Media.CompositeTransform", guidOf(0x2f190c08u, 0x8266u, 0x496fu, 0x9653a18bd4f836aauL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val rotationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositeTransformStatics_12(factory("Windows.UI.Xaml.Media.CompositeTransform", guidOf(0x2f190c08u, 0x8266u, 0x496fu, 0x9653a18bd4f836aauL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val translateXProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositeTransformStatics_13(factory("Windows.UI.Xaml.Media.CompositeTransform", guidOf(0x2f190c08u, 0x8266u, 0x496fu, 0x9653a18bd4f836aauL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val translateYProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositeTransformStatics_14(factory("Windows.UI.Xaml.Media.CompositeTransform", guidOf(0x2f190c08u, 0x8266u, 0x496fu, 0x9653a18bd4f836aauL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

class CompositionTarget(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26cfbff0u, 0x713cu, 0x4becu, 0x8803e101f7b14ed3uL)
        fun onRendering(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.UI.Xaml.Media.CompositionTarget", guidOf(0x2b1af03du, 0x1ed2u, 0x4b59u, 0xbd007594ee92832buL)), 6, 7, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onSurfaceContentsLost(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.UI.Xaml.Media.CompositionTarget", guidOf(0x2b1af03du, 0x1ed2u, 0x4b59u, 0xbd007594ee92832buL)), 8, 9, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onRendered(handler: (Inspectable?, windows.ui.xaml.media.RenderedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.UI.Xaml.Media.CompositionTarget", guidOf(0xbc0a7cd9u, 0x6750u, 0x4708u, 0x994c2028e0312ac8uL)), 6, 7, delegate2(guidOf(0xd1780676u, 0x8ac2u, 0x5aeeu, 0xab9910422db51c29uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.ui.xaml.media.RenderedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

val IID_IVectorView_Double: CValue<GUID> get() = guidOf(0xaf7586a8u, 0x6b21u, 0x5f61u, 0xbff11b682293ad96uL)

class IVectorView_Double(ptr: COpaquePointer) : ComVector<Double>(ptr) {
    override operator fun get(index: UInt): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIVectorView_1_6_30870(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30871(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf7586a8u, 0x6b21u, 0x5f61u, 0xbff11b682293ad96uL)
    }
}

private fun abiIVector_1_10_30910(self: COpaquePointer?, a0: UInt, a1: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Double) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_30911(self: COpaquePointer?, a0: UInt, a1: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Double) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_13_30912(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

val IID_IIterator_Double: CValue<GUID> get() = guidOf(0x638a2cf4u, 0xf474u, 0x5318u, 0x9055141cb909ac4buL)

class IIterator_Double(ptr: COpaquePointer) : ComIterator<Double>(ptr) {
    override val current: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIIterator_1_6_30879(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_30880(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_30881(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x638a2cf4u, 0xf474u, 0x5318u, 0x9055141cb909ac4buL)
    }
}

class DoubleCollection(ptr: COpaquePointer) : ComVector<Double>(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.DoubleCollection"))
    override operator fun get(index: UInt): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIVector_1_6_30868(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_30869(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.media.IVectorView_Double? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_30872(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.IVectorView_Double(it) }
    }
    operator fun set(index: UInt, value0: Double): Unit = memScoped {
        checkHresult(abiIVector_1_10_30910(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: Double): Unit = memScoped {
        checkHresult(abiIVector_1_11_30911(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_30875(ptr, index))
        Unit
    }
    fun append(value0: Double): Unit = memScoped {
        checkHresult(abiIVector_1_13_30912(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_30877(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_30878(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.media.IIterator_Double? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_30882(query(this@DoubleCollection.ptr, guidOf(0xc738964eu, 0x9c64u, 0x5bceu, 0xb5ce61e9a282ec4auL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.IIterator_Double(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf452d23cu, 0xbf05u, 0x5f3eu, 0x88e7d17a6716b911uL)
    }
}

object ElementCompositeMode {
    const val Inherit: Int = 0
    const val SourceOver: Int = 1
    const val MinBlend: Int = 2
}

private fun abiIEllipseGeometry_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEllipseGeometry_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIEllipseGeometry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEllipseGeometry_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIEllipseGeometry_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEllipseGeometry_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIEllipseGeometryStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEllipseGeometryStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEllipseGeometryStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EllipseGeometry(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.EllipseGeometry"))
    var center: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIEllipseGeometry_6(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIEllipseGeometry_7(ptr, byValue(s0, 8L)))
        }
    var radiusX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIEllipseGeometry_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEllipseGeometry_9(ptr, value))
        }
    var radiusY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIEllipseGeometry_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEllipseGeometry_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4f61bbau, 0x4ea2u, 0x40d6u, 0xaa6c8d38aa87651fuL)
        val centerProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEllipseGeometryStatics_6(factory("Windows.UI.Xaml.Media.EllipseGeometry", guidOf(0x1744db47u, 0xf635u, 0x4b16u, 0xaee6e052a65defb2uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val radiusXProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEllipseGeometryStatics_7(factory("Windows.UI.Xaml.Media.EllipseGeometry", guidOf(0x1744db47u, 0xf635u, 0x4b16u, 0xaee6e052a65defb2uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val radiusYProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEllipseGeometryStatics_8(factory("Windows.UI.Xaml.Media.EllipseGeometry", guidOf(0x1744db47u, 0xf635u, 0x4b16u, 0xaee6e052a65defb2uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

object FastPlayFallbackBehaviour {
    const val Skip: Int = 0
    const val Hide: Int = 1
    const val Disable: Int = 2
}

object FillRule {
    const val EvenOdd: Int = 0
    const val Nonzero: Int = 1
}

private fun abiIFontFamily_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFontFamilyStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FontFamily(ptr: COpaquePointer) : Inspectable(ptr) {
    val source: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFontFamily_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92467e64u, 0xd66au, 0x4cf4u, 0x93223d23b3c0c361uL)
        val xamlAutoFontFamily: windows.ui.xaml.media.FontFamily? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFontFamilyStatics2_6(factory("Windows.UI.Xaml.Media.FontFamily", guidOf(0x52ad7af9u, 0x37e6u, 0x4297u, 0xa23897fb6a408d9euL)), out.ptr))
            out.value?.let { windows.ui.xaml.media.FontFamily(it) }
        }
    
    }
}

private fun abiIGeneralTransform_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeneralTransform_7(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGeneralTransform_9(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGeneralTransformOverrides_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeneralTransformOverrides_8(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class GeneralTransform(ptr: COpaquePointer) : Inspectable(ptr) {
    val inverse: windows.ui.xaml.media.GeneralTransform? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeneralTransform_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.GeneralTransform(it) }
    }
    fun transformPoint(point: windows.foundation.Point): windows.foundation.Point = memScoped {
        val s0 = allocArray<LongVar>(1)
        point.write(s0)
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGeneralTransform_7(ptr, byValue(s0, 8L), out))
        windows.foundation.Point.read(out)
    }
    fun transformBounds(rect: windows.foundation.Rect): windows.foundation.Rect = memScoped {
        val s0 = allocArray<LongVar>(2)
        rect.write(s0)
        val out = allocArray<LongVar>(2)
        checkHresult(abiIGeneralTransform_9(ptr, byValue(s0, 16L), out))
        windows.foundation.Rect.read(out)
    }
    val inverseCore: windows.ui.xaml.media.GeneralTransform? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeneralTransformOverrides_6(query(this@GeneralTransform.ptr, guidOf(0x4f121083u, 0x24cfu, 0x4524u, 0x90ad8a42b1c12783uL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.GeneralTransform(it) }
    }
    fun transformBoundsCore(rect: windows.foundation.Rect): windows.foundation.Rect = memScoped {
        val s0 = allocArray<LongVar>(2)
        rect.write(s0)
        val out = allocArray<LongVar>(2)
        checkHresult(abiIGeneralTransformOverrides_8(query(this@GeneralTransform.ptr, guidOf(0x4f121083u, 0x24cfu, 0x4524u, 0x90ad8a42b1c12783uL)), byValue(s0, 16L), out))
        windows.foundation.Rect.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa06798b7u, 0xa2ecu, 0x415fu, 0xade2eade9333f2c7uL)
    }
}

private fun abiIGeometry_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeometry_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeometry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeometryStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeometryStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeometryStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Geometry(ptr: COpaquePointer) : Inspectable(ptr) {
    var transform: windows.ui.xaml.media.Transform?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeometry_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Transform(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGeometry_7(ptr, value?.ptr))
        }
    val bounds: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIGeometry_8(ptr, out))
        windows.foundation.Rect.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa123889u, 0xacdu, 0x417bu, 0xb62d5ca1bf4dfc0euL)
        val empty: windows.ui.xaml.media.Geometry? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGeometryStatics_6(factory("Windows.UI.Xaml.Media.Geometry", guidOf(0x7a70aa8cu, 0xb06u, 0x465fu, 0xb6379a47e5a70111uL)), out.ptr))
            out.value?.let { windows.ui.xaml.media.Geometry(it) }
        }
    
        val standardFlatteningTolerance: Double get() = memScoped {
            val out = alloc<DoubleVar>()
            checkHresult(abiIGeometryStatics_7(factory("Windows.UI.Xaml.Media.Geometry", guidOf(0x7a70aa8cu, 0xb06u, 0x465fu, 0xb6379a47e5a70111uL)), out.ptr))
            out.value
        }
    
        val transformProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGeometryStatics_8(factory("Windows.UI.Xaml.Media.Geometry", guidOf(0x7a70aa8cu, 0xb06u, 0x465fu, 0xb6379a47e5a70111uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

val IID_IVectorView_Geometry: CValue<GUID> get() = guidOf(0x1905e02cu, 0xde78u, 0x5136u, 0xb7617b7a33402583uL)

class IVectorView_Geometry(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.Geometry?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.media.Geometry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_30870(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.Geometry(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30871(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1905e02cu, 0xde78u, 0x5136u, 0xb7617b7a33402583uL)
    }
}

val IID_IIterator_Geometry: CValue<GUID> get() = guidOf(0x8726dcbfu, 0x961du, 0x527au, 0xa7cb2db47e1c9092uL)

class IIterator_Geometry(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.media.Geometry?>(ptr) {
    override val current: windows.ui.xaml.media.Geometry? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_30879(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Geometry(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_30880(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_30881(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8726dcbfu, 0x961du, 0x527au, 0xa7cb2db47e1c9092uL)
    }
}

class GeometryCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.Geometry?>(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.GeometryCollection"))
    override operator fun get(index: UInt): windows.ui.xaml.media.Geometry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_30868(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.Geometry(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_30869(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.media.IVectorView_Geometry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_30872(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.IVectorView_Geometry(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.media.Geometry?): Unit = memScoped {
        checkHresult(abiIVector_1_10_30873(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.media.Geometry?): Unit = memScoped {
        checkHresult(abiIVector_1_11_30874(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_30875(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.media.Geometry?): Unit = memScoped {
        checkHresult(abiIVector_1_13_30876(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_30877(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_30878(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.media.IIterator_Geometry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_30882(query(this@GeometryCollection.ptr, guidOf(0x35340039u, 0xdfcu, 0x52b4u, 0x87480d9a755db8a8uL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.IIterator_Geometry(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84c6ac3au, 0x8207u, 0x5599u, 0x9583606ac2139ddduL)
    }
}

private fun abiIGeometryGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeometryGroup_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGeometryGroup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeometryGroup_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeometryGroupStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeometryGroupStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GeometryGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.GeometryGroup"))
    var fillRule: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeometryGroup_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGeometryGroup_7(ptr, value))
        }
    var children: windows.ui.xaml.media.GeometryCollection?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeometryGroup_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.GeometryCollection(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGeometryGroup_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55225a61u, 0x8677u, 0x4c8cu, 0x8e46ee3dc355114buL)
        val fillRuleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGeometryGroupStatics_6(factory("Windows.UI.Xaml.Media.GeometryGroup", guidOf(0x56c955f4u, 0x8496u, 0x4bb6u, 0xabf0617b1fe78b45uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val childrenProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGeometryGroupStatics_7(factory("Windows.UI.Xaml.Media.GeometryGroup", guidOf(0x56c955f4u, 0x8496u, 0x4bb6u, 0xabf0617b1fe78b45uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIGradientBrush_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGradientBrush_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGradientBrush_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGradientBrush_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGradientBrush_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGradientBrush_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGradientBrush_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGradientBrush_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGradientBrushStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGradientBrushStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGradientBrushStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGradientBrushStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GradientBrush(ptr: COpaquePointer) : Inspectable(ptr) {
    var spreadMethod: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGradientBrush_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGradientBrush_7(ptr, value))
        }
    var mappingMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGradientBrush_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGradientBrush_9(ptr, value))
        }
    var colorInterpolationMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGradientBrush_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGradientBrush_11(ptr, value))
        }
    var gradientStops: windows.ui.xaml.media.GradientStopCollection?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGradientBrush_12(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.GradientStopCollection(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIGradientBrush_13(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2166e69fu, 0x935au, 0x4191u, 0x8e3c1c8dfdfcdc78uL)
        val spreadMethodProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGradientBrushStatics_6(factory("Windows.UI.Xaml.Media.GradientBrush", guidOf(0x961661f9u, 0x8bb4u, 0x4e6cu, 0xb923b5d787e0f1a9uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val mappingModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGradientBrushStatics_7(factory("Windows.UI.Xaml.Media.GradientBrush", guidOf(0x961661f9u, 0x8bb4u, 0x4e6cu, 0xb923b5d787e0f1a9uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val colorInterpolationModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGradientBrushStatics_8(factory("Windows.UI.Xaml.Media.GradientBrush", guidOf(0x961661f9u, 0x8bb4u, 0x4e6cu, 0xb923b5d787e0f1a9uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val gradientStopsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGradientBrushStatics_9(factory("Windows.UI.Xaml.Media.GradientBrush", guidOf(0x961661f9u, 0x8bb4u, 0x4e6cu, 0xb923b5d787e0f1a9uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

object GradientSpreadMethod {
    const val Pad: Int = 0
    const val Reflect: Int = 1
    const val Repeat: Int = 2
}

private fun abiIGradientStop_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGradientStop_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIGradientStop_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGradientStop_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIGradientStopStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGradientStopStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GradientStop(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.GradientStop"))
    var color: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGradientStop_6(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIGradientStop_7(ptr, byValue(s0, 4L)))
        }
    var offset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGradientStop_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGradientStop_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x665f44feu, 0x2e59u, 0x4c4au, 0xab53076a100ccd81uL)
        val colorProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGradientStopStatics_6(factory("Windows.UI.Xaml.Media.GradientStop", guidOf(0x602a6d75u, 0x6193u, 0x4fe5u, 0x8e82c7c6f6febafduL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val offsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGradientStopStatics_7(factory("Windows.UI.Xaml.Media.GradientStop", guidOf(0x602a6d75u, 0x6193u, 0x4fe5u, 0x8e82c7c6f6febafduL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

val IID_IVectorView_GradientStop: CValue<GUID> get() = guidOf(0x4c4a7b50u, 0x4bc3u, 0x52cbu, 0x8c812ea77702b566uL)

class IVectorView_GradientStop(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.GradientStop?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.media.GradientStop? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_30870(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.GradientStop(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30871(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c4a7b50u, 0x4bc3u, 0x52cbu, 0x8c812ea77702b566uL)
    }
}

val IID_IIterator_GradientStop: CValue<GUID> get() = guidOf(0x1dca32bu, 0x938u, 0x5e4au, 0x94adbb4906f651eduL)

class IIterator_GradientStop(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.media.GradientStop?>(ptr) {
    override val current: windows.ui.xaml.media.GradientStop? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_30879(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.GradientStop(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_30880(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_30881(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dca32bu, 0x938u, 0x5e4au, 0x94adbb4906f651eduL)
    }
}

class GradientStopCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.GradientStop?>(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.GradientStopCollection"))
    override operator fun get(index: UInt): windows.ui.xaml.media.GradientStop? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_30868(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.GradientStop(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_30869(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.media.IVectorView_GradientStop? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_30872(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.IVectorView_GradientStop(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.media.GradientStop?): Unit = memScoped {
        checkHresult(abiIVector_1_10_30873(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.media.GradientStop?): Unit = memScoped {
        checkHresult(abiIVector_1_11_30874(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_30875(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.media.GradientStop?): Unit = memScoped {
        checkHresult(abiIVector_1_13_30876(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_30877(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_30878(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.media.IIterator_GradientStop? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_30882(query(this@GradientStopCollection.ptr, guidOf(0x9105bb93u, 0xac26u, 0x5baeu, 0x8c1edf8ecf00dee6uL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.IIterator_GradientStop(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33422da4u, 0x24f3u, 0x5b52u, 0x9e8d11dd71f08bb1uL)
    }
}

private fun abiIImageBrush_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageBrush_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageBrushStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ImageBrush(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.ImageBrush"))
    var imageSource: windows.ui.xaml.media.ImageSource?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIImageBrush_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.ImageSource(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIImageBrush_7(ptr, value?.ptr))
        }
    fun onImageFailed(handler: (Inspectable?, windows.ui.xaml.ExceptionRoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x68e0e810u, 0xf6eau, 0x42bcu, 0x855b5d9b67e6a262uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.ExceptionRoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onImageOpened(handler: (Inspectable?, windows.ui.xaml.RoutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xa856e674u, 0xb0b6u, 0x4bc3u, 0xbba81ba06e40d4b5uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.xaml.RoutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9fd11377u, 0xc12au, 0x4493u, 0xbf7df3a8ad74b554uL)
        val imageSourceProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIImageBrushStatics_6(factory("Windows.UI.Xaml.Media.ImageBrush", guidOf(0x1255b1b2u, 0xdd18u, 0x42e5u, 0x892ceae30c305b8cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

class ImageSource(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x737ef309u, 0xea41u, 0x4d96u, 0xa71c98e98efcab07uL)
    }
}

private fun abiILineGeometry_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineGeometry_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILineGeometry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineGeometry_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILineGeometryStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineGeometryStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LineGeometry(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.LineGeometry"))
    var startPoint: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILineGeometry_6(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILineGeometry_7(ptr, byValue(s0, 8L)))
        }
    var endPoint: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILineGeometry_8(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILineGeometry_9(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30edd4a2u, 0x8fc5u, 0x40afu, 0xa7a2c27fe7aa1363uL)
        val startPointProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineGeometryStatics_6(factory("Windows.UI.Xaml.Media.LineGeometry", guidOf(0x578ae763u, 0x5562u, 0x4ee4u, 0x8703ea4036d891e3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val endPointProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineGeometryStatics_7(factory("Windows.UI.Xaml.Media.LineGeometry", guidOf(0x578ae763u, 0x5562u, 0x4ee4u, 0x8703ea4036d891e3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiILineSegment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineSegment_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILineSegmentStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LineSegment(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.LineSegment"))
    var point: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILineSegment_6(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILineSegment_7(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef6a2e25u, 0x3ff0u, 0x4420u, 0xa4117182a4cecb15uL)
        val pointProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineSegmentStatics_6(factory("Windows.UI.Xaml.Media.LineSegment", guidOf(0x9fcab141u, 0x4c0u, 0x4afbu, 0x87b3e800b969b894uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiILinearGradientBrush_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILinearGradientBrush_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILinearGradientBrush_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILinearGradientBrush_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILinearGradientBrushFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Double, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiILinearGradientBrushStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILinearGradientBrushStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LinearGradientBrush(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(gradientStopCollection: windows.ui.xaml.media.GradientStopCollection?, angle: Double) : this(newLinearGradientBrush0(gradientStopCollection, angle))
    constructor() : this(activate("Windows.UI.Xaml.Media.LinearGradientBrush"))
    var startPoint: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILinearGradientBrush_6(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILinearGradientBrush_7(ptr, byValue(s0, 8L)))
        }
    var endPoint: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILinearGradientBrush_8(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILinearGradientBrush_9(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e96d16bu, 0xbb84u, 0x4c6fu, 0x9dbf9d6c5c6d9c39uL)
        val startPointProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILinearGradientBrushStatics_6(factory("Windows.UI.Xaml.Media.LinearGradientBrush", guidOf(0x7af6e504u, 0x2dc3u, 0x40e3u, 0xbe0bb314c13cb991uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val endPointProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILinearGradientBrushStatics_7(factory("Windows.UI.Xaml.Media.LinearGradientBrush", guidOf(0x7af6e504u, 0x2dc3u, 0x40e3u, 0xbe0bb314c13cb991uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun newLinearGradientBrush0(gradientStopCollection: windows.ui.xaml.media.GradientStopCollection?, angle: Double): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiILinearGradientBrushFactory_6(factory("Windows.UI.Xaml.Media.LinearGradientBrush", guidOf(0xae0861cu, 0x1e7au, 0x4fedu, 0x9857ea8caa798490uL)), gradientStopCollection?.ptr, angle, out.ptr))
    out.value!!
}

private fun abiILoadedImageSourceLoadCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LoadedImageSourceLoadCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILoadedImageSourceLoadCompletedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ac60b1eu, 0x7837u, 0x4489u, 0xb3e5d0d5ad0a56c4uL)
    }
}

object LoadedImageSourceLoadStatus {
    const val Success: Int = 0
    const val NetworkError: Int = 1
    const val InvalidFormat: Int = 2
    const val Other: Int = 3
}

private fun abiILoadedImageSurface_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoadedImageSurface_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILoadedImageSurface_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_30982(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiILoadedImageSurfaceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiILoadedImageSurfaceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILoadedImageSurfaceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiILoadedImageSurfaceStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class LoadedImageSurface(ptr: COpaquePointer) : Inspectable(ptr) {
    val decodedPhysicalSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILoadedImageSurface_6(ptr, out))
        windows.foundation.Size.read(out)
    }
    val decodedSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILoadedImageSurface_7(ptr, out))
        windows.foundation.Size.read(out)
    }
    val naturalSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILoadedImageSurface_8(ptr, out))
        windows.foundation.Size.read(out)
    }
    fun onLoadCompleted(handler: (windows.ui.xaml.media.LoadedImageSurface?, windows.ui.xaml.media.LoadedImageSourceLoadCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xaa0c46eu, 0x1db6u, 0x5850u, 0xae17ec310ea3fd2duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.media.LoadedImageSurface(it) }
            val p1 = lent(a1) { windows.ui.xaml.media.LoadedImageSourceLoadCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_30982(query(this@LoadedImageSurface.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50c8313u, 0x6737u, 0x45bau, 0x853133094febef55uL)
        fun startLoadFromUri(uri: windows.foundation.Uri?, desiredMaxSize: windows.foundation.Size): windows.ui.xaml.media.LoadedImageSurface? = memScoped {
            val s1 = allocArray<LongVar>(1)
            desiredMaxSize.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILoadedImageSurfaceStatics_6(factory("Windows.UI.Xaml.Media.LoadedImageSurface", guidOf(0x22b8edf6u, 0x84adu, 0x40abu, 0x937d4871613e765duL)), uri?.ptr, byValue(s1, 8L), out.ptr))
            out.value?.let { windows.ui.xaml.media.LoadedImageSurface(it) }
        }
    
        fun startLoadFromUri(uri: windows.foundation.Uri?): windows.ui.xaml.media.LoadedImageSurface? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILoadedImageSurfaceStatics_7(factory("Windows.UI.Xaml.Media.LoadedImageSurface", guidOf(0x22b8edf6u, 0x84adu, 0x40abu, 0x937d4871613e765duL)), uri?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.media.LoadedImageSurface(it) }
        }
    
        fun startLoadFromStream(stream: Inspectable?, desiredMaxSize: windows.foundation.Size): windows.ui.xaml.media.LoadedImageSurface? = memScoped {
            val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val s1 = allocArray<LongVar>(1)
            desiredMaxSize.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILoadedImageSurfaceStatics_8(factory("Windows.UI.Xaml.Media.LoadedImageSurface", guidOf(0x22b8edf6u, 0x84adu, 0x40abu, 0x937d4871613e765duL)), q0, byValue(s1, 8L), out.ptr))
            out.value?.let { windows.ui.xaml.media.LoadedImageSurface(it) }
        }
    
        fun startLoadFromStream(stream: Inspectable?): windows.ui.xaml.media.LoadedImageSurface? = memScoped {
            val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILoadedImageSurfaceStatics_9(factory("Windows.UI.Xaml.Media.LoadedImageSurface", guidOf(0x22b8edf6u, 0x84adu, 0x40abu, 0x937d4871613e765duL)), q0, out.ptr))
            out.value?.let { windows.ui.xaml.media.LoadedImageSurface(it) }
        }
    
    }
}

data class Matrix(val m11: Double, val m12: Double, val m21: Double, val m22: Double, val offsetX: Double, val offsetY: Double) {
    fun write(memory: COpaquePointer) {
        fieldAt<DoubleVar>(memory, 0L).value = m11
        fieldAt<DoubleVar>(memory, 8L).value = m12
        fieldAt<DoubleVar>(memory, 16L).value = m21
        fieldAt<DoubleVar>(memory, 24L).value = m22
        fieldAt<DoubleVar>(memory, 32L).value = offsetX
        fieldAt<DoubleVar>(memory, 40L).value = offsetY
    }

    companion object {
        fun read(memory: COpaquePointer): Matrix = Matrix(fieldAt<DoubleVar>(memory, 0L).value, fieldAt<DoubleVar>(memory, 8L).value, fieldAt<DoubleVar>(memory, 16L).value, fieldAt<DoubleVar>(memory, 24L).value, fieldAt<DoubleVar>(memory, 32L).value, fieldAt<DoubleVar>(memory, 40L).value)
    }
}

private fun abiIMatrix3DProjection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMatrix3DProjection_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMatrix3DProjectionStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Matrix3DProjection(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Matrix3DProjection"))
    var projectionMatrix: windows.ui.xaml.media.media3d.Matrix3D
        get() = memScoped {
        val out = allocArray<LongVar>(16)
        checkHresult(abiIMatrix3DProjection_6(ptr, out))
        windows.ui.xaml.media.media3d.Matrix3D.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(16)
            value.write(s0)
            checkHresult(abiIMatrix3DProjection_7(ptr, byValue(s0, 128L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f03e149u, 0xbfc9u, 0x4c01u, 0xb57850338cec97fcuL)
        val projectionMatrixProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMatrix3DProjectionStatics_6(factory("Windows.UI.Xaml.Media.Matrix3DProjection", guidOf(0xae9d5895u, 0x41ecu, 0x4e37u, 0xabaa69f41d2f876buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIMatrixHelperStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMatrixHelperStatics_7(self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: Double, a4: Double, a5: Double, a6: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Double, Double, Double, Double, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5, address(a6))

private fun abiIMatrixHelperStatics_8(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMatrixHelperStatics_9(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class MatrixHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3cf4882u, 0x6b5u, 0x48c8u, 0x9eb21763e9364038uL)
        val identity: windows.ui.xaml.media.Matrix get() = memScoped {
            val out = allocArray<LongVar>(6)
            checkHresult(abiIMatrixHelperStatics_6(factory("Windows.UI.Xaml.Media.MatrixHelper", guidOf(0xc18606a6u, 0x39f4u, 0x4b8au, 0x840328e5e5f033b4uL)), out))
            windows.ui.xaml.media.Matrix.read(out)
        }
    
        fun fromElements(m11: Double, m12: Double, m21: Double, m22: Double, offsetX: Double, offsetY: Double): windows.ui.xaml.media.Matrix = memScoped {
            val out = allocArray<LongVar>(6)
            checkHresult(abiIMatrixHelperStatics_7(factory("Windows.UI.Xaml.Media.MatrixHelper", guidOf(0xc18606a6u, 0x39f4u, 0x4b8au, 0x840328e5e5f033b4uL)), m11, m12, m21, m22, offsetX, offsetY, out))
            windows.ui.xaml.media.Matrix.read(out)
        }
    
        fun getIsIdentity(target: windows.ui.xaml.media.Matrix): Boolean = memScoped {
            val s0 = allocArray<LongVar>(6)
            target.write(s0)
            val out = alloc<UByteVar>()
            checkHresult(abiIMatrixHelperStatics_8(factory("Windows.UI.Xaml.Media.MatrixHelper", guidOf(0xc18606a6u, 0x39f4u, 0x4b8au, 0x840328e5e5f033b4uL)), byValue(s0, 48L), out.ptr))
            out.value.toInt() != 0
        }
    
        fun transform(target: windows.ui.xaml.media.Matrix, point: windows.foundation.Point): windows.foundation.Point = memScoped {
            val s0 = allocArray<LongVar>(6)
            target.write(s0)
            val s1 = allocArray<LongVar>(1)
            point.write(s1)
            val out = allocArray<LongVar>(1)
            checkHresult(abiIMatrixHelperStatics_9(factory("Windows.UI.Xaml.Media.MatrixHelper", guidOf(0xc18606a6u, 0x39f4u, 0x4b8au, 0x840328e5e5f033b4uL)), byValue(s0, 48L), byValue(s1, 8L), out))
            windows.foundation.Point.read(out)
        }
    
    }
}

private fun abiIMatrixTransform_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMatrixTransform_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMatrixTransformStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MatrixTransform(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.MatrixTransform"))
    var matrix: windows.ui.xaml.media.Matrix
        get() = memScoped {
        val out = allocArray<LongVar>(6)
        checkHresult(abiIMatrixTransform_6(ptr, out))
        windows.ui.xaml.media.Matrix.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(6)
            value.write(s0)
            checkHresult(abiIMatrixTransform_7(ptr, byValue(s0, 48L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xedfdd551u, 0x5fedu, 0x45fcu, 0xae6292a4b6cf9707uL)
        val matrixProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMatrixTransformStatics_6(factory("Windows.UI.Xaml.Media.MatrixTransform", guidOf(0x43e02e47u, 0x15b8u, 0x4758u, 0xbb977d52420acc5buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

object MediaCanPlayResponse {
    const val NotSupported: Int = 0
    const val Maybe: Int = 1
    const val Probably: Int = 2
}

object MediaElementState {
    const val Closed: Int = 0
    const val Opening: Int = 1
    const val Buffering: Int = 2
    const val Playing: Int = 3
    const val Paused: Int = 4
    const val Stopped: Int = 5
}

private fun abiIMediaTransportControlsThumbnailRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaTransportControlsThumbnailRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaTransportControlsThumbnailRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setThumbnailImage(source: Inspectable?): Unit = memScoped {
        val q0 = source?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIMediaTransportControlsThumbnailRequestedEventArgs_6(ptr, q0))
        Unit
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaTransportControlsThumbnailRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4a8b21cu, 0xe3c2u, 0x485cu, 0xae69f1537b76755auL)
    }
}

private fun abiIPartialMediaFailureDetectedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPartialMediaFailureDetectedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PartialMediaFailureDetectedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.PartialMediaFailureDetectedEventArgs"))
    val streamKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPartialMediaFailureDetectedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPartialMediaFailureDetectedEventArgs2_6(query(this@PartialMediaFailureDetectedEventArgs.ptr, guidOf(0x73074875u, 0x890du, 0x416bu, 0xb9aee84dfd9c4b1buL)), out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b65a91u, 0xe5a1u, 0x442bu, 0x88d32dc127bfc59buL)
    }
}

private fun abiIPathFigure_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPathFigure_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPathFigure_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPathFigure_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPathFigure_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPathFigure_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPathFigure_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPathFigure_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPathFigureStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPathFigureStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPathFigureStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPathFigureStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PathFigure(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.PathFigure"))
    var segments: windows.ui.xaml.media.PathSegmentCollection?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPathFigure_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.PathSegmentCollection(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPathFigure_7(ptr, value?.ptr))
        }
    var startPoint: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPathFigure_8(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIPathFigure_9(ptr, byValue(s0, 8L)))
        }
    var isClosed: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPathFigure_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPathFigure_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isFilled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPathFigure_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPathFigure_13(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d955c8cu, 0x5fa9u, 0x4ddau, 0xa3cc10fcdcaa20d7uL)
        val segmentsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPathFigureStatics_6(factory("Windows.UI.Xaml.Media.PathFigure", guidOf(0xb60591d9u, 0x2395u, 0x4317u, 0x95523a58526f8c7buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val startPointProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPathFigureStatics_7(factory("Windows.UI.Xaml.Media.PathFigure", guidOf(0xb60591d9u, 0x2395u, 0x4317u, 0x95523a58526f8c7buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isClosedProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPathFigureStatics_8(factory("Windows.UI.Xaml.Media.PathFigure", guidOf(0xb60591d9u, 0x2395u, 0x4317u, 0x95523a58526f8c7buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isFilledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPathFigureStatics_9(factory("Windows.UI.Xaml.Media.PathFigure", guidOf(0xb60591d9u, 0x2395u, 0x4317u, 0x95523a58526f8c7buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

val IID_IVectorView_PathFigure: CValue<GUID> get() = guidOf(0xbfe78700u, 0x1265u, 0x548cu, 0xa06b259cc2bd032buL)

class IVectorView_PathFigure(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.PathFigure?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.media.PathFigure? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_30870(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.PathFigure(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30871(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbfe78700u, 0x1265u, 0x548cu, 0xa06b259cc2bd032buL)
    }
}

val IID_IIterator_PathFigure: CValue<GUID> get() = guidOf(0x71bd579bu, 0x88eu, 0x5e59u, 0x887680613dcff83euL)

class IIterator_PathFigure(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.media.PathFigure?>(ptr) {
    override val current: windows.ui.xaml.media.PathFigure? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_30879(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.PathFigure(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_30880(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_30881(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71bd579bu, 0x88eu, 0x5e59u, 0x887680613dcff83euL)
    }
}

class PathFigureCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.PathFigure?>(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.PathFigureCollection"))
    override operator fun get(index: UInt): windows.ui.xaml.media.PathFigure? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_30868(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.PathFigure(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_30869(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.media.IVectorView_PathFigure? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_30872(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.IVectorView_PathFigure(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.media.PathFigure?): Unit = memScoped {
        checkHresult(abiIVector_1_10_30873(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.media.PathFigure?): Unit = memScoped {
        checkHresult(abiIVector_1_11_30874(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_30875(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.media.PathFigure?): Unit = memScoped {
        checkHresult(abiIVector_1_13_30876(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_30877(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_30878(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.media.IIterator_PathFigure? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_30882(query(this@PathFigureCollection.ptr, guidOf(0xcd1dc421u, 0xd6e5u, 0x5b3fu, 0xa8c79938f28b2995uL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.IIterator_PathFigure(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde29d405u, 0x26ddu, 0x5e72u, 0x8bcb495199d4e5b5uL)
    }
}

private fun abiIPathGeometry_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPathGeometry_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPathGeometry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPathGeometry_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPathGeometryStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPathGeometryStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PathGeometry(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.PathGeometry"))
    var fillRule: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPathGeometry_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPathGeometry_7(ptr, value))
        }
    var figures: windows.ui.xaml.media.PathFigureCollection?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPathGeometry_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.PathFigureCollection(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPathGeometry_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81b9df8u, 0xbae6u, 0x4bcbu, 0x813cbde0e46dc8b7uL)
        val fillRuleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPathGeometryStatics_6(factory("Windows.UI.Xaml.Media.PathGeometry", guidOf(0xd9e58bbau, 0x2cbau, 0x4741u, 0x8f8d3198cf5186b9uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val figuresProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPathGeometryStatics_7(factory("Windows.UI.Xaml.Media.PathGeometry", guidOf(0xd9e58bbau, 0x2cbau, 0x4741u, 0x8f8d3198cf5186b9uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

class PathSegment(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcfa71cfu, 0x9ce3u, 0x474fu, 0x815710b6435a616buL)
    }
}

val IID_IVectorView_PathSegment: CValue<GUID> get() = guidOf(0x54735271u, 0xa3dbu, 0x5e42u, 0x85be4ff85432364buL)

class IVectorView_PathSegment(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.PathSegment?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.media.PathSegment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_30870(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.PathSegment(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30871(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54735271u, 0xa3dbu, 0x5e42u, 0x85be4ff85432364buL)
    }
}

val IID_IIterator_PathSegment: CValue<GUID> get() = guidOf(0x3cfedcfbu, 0x7a75u, 0x5bc7u, 0xa7e295ee9bc6dd32uL)

class IIterator_PathSegment(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.media.PathSegment?>(ptr) {
    override val current: windows.ui.xaml.media.PathSegment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_30879(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.PathSegment(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_30880(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_30881(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3cfedcfbu, 0x7a75u, 0x5bc7u, 0xa7e295ee9bc6dd32uL)
    }
}

class PathSegmentCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.PathSegment?>(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.PathSegmentCollection"))
    override operator fun get(index: UInt): windows.ui.xaml.media.PathSegment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_30868(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.PathSegment(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_30869(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.media.IVectorView_PathSegment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_30872(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.IVectorView_PathSegment(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.media.PathSegment?): Unit = memScoped {
        checkHresult(abiIVector_1_10_30873(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.media.PathSegment?): Unit = memScoped {
        checkHresult(abiIVector_1_11_30874(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_30875(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.media.PathSegment?): Unit = memScoped {
        checkHresult(abiIVector_1_13_30876(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_30877(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_30878(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.media.IIterator_PathSegment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_30882(query(this@PathSegmentCollection.ptr, guidOf(0x37e2cb21u, 0xb9c9u, 0x5006u, 0xbed74c328981b551uL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.IIterator_PathSegment(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11fdd506u, 0xb21du, 0x564du, 0xb6a8ff991057b8f3uL)
    }
}

object PenLineCap {
    const val Flat: Int = 0
    const val Square: Int = 1
    const val Round: Int = 2
    const val Triangle: Int = 3
}

object PenLineJoin {
    const val Miter: Int = 0
    const val Bevel: Int = 1
    const val Round: Int = 2
}

private fun abiIPlaneProjection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjection_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPlaneProjection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjection_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPlaneProjection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjection_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPlaneProjection_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjection_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPlaneProjection_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjection_15(self: COpaquePointer?, a0: Double): Int = method(self, 15).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPlaneProjection_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjection_17(self: COpaquePointer?, a0: Double): Int = method(self, 17).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPlaneProjection_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjection_19(self: COpaquePointer?, a0: Double): Int = method(self, 19).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPlaneProjection_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjection_21(self: COpaquePointer?, a0: Double): Int = method(self, 21).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPlaneProjection_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjection_23(self: COpaquePointer?, a0: Double): Int = method(self, 23).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPlaneProjection_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjection_25(self: COpaquePointer?, a0: Double): Int = method(self, 25).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPlaneProjection_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjection_27(self: COpaquePointer?, a0: Double): Int = method(self, 27).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPlaneProjection_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjection_29(self: COpaquePointer?, a0: Double): Int = method(self, 29).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPlaneProjection_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjectionStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjectionStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjectionStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjectionStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjectionStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjectionStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjectionStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjectionStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjectionStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjectionStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjectionStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjectionStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaneProjectionStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlaneProjection(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.PlaneProjection"))
    var localOffsetX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPlaneProjection_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPlaneProjection_7(ptr, value))
        }
    var localOffsetY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPlaneProjection_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPlaneProjection_9(ptr, value))
        }
    var localOffsetZ: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPlaneProjection_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPlaneProjection_11(ptr, value))
        }
    var rotationX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPlaneProjection_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPlaneProjection_13(ptr, value))
        }
    var rotationY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPlaneProjection_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPlaneProjection_15(ptr, value))
        }
    var rotationZ: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPlaneProjection_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPlaneProjection_17(ptr, value))
        }
    var centerOfRotationX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPlaneProjection_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPlaneProjection_19(ptr, value))
        }
    var centerOfRotationY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPlaneProjection_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPlaneProjection_21(ptr, value))
        }
    var centerOfRotationZ: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPlaneProjection_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPlaneProjection_23(ptr, value))
        }
    var globalOffsetX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPlaneProjection_24(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPlaneProjection_25(ptr, value))
        }
    var globalOffsetY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPlaneProjection_26(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPlaneProjection_27(ptr, value))
        }
    var globalOffsetZ: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPlaneProjection_28(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPlaneProjection_29(ptr, value))
        }
    val projectionMatrix: windows.ui.xaml.media.media3d.Matrix3D get() = memScoped {
        val out = allocArray<LongVar>(16)
        checkHresult(abiIPlaneProjection_30(ptr, out))
        windows.ui.xaml.media.media3d.Matrix3D.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6f82bfau, 0x6726u, 0x469au, 0xb259a5188347ca8fuL)
        val localOffsetXProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaneProjectionStatics_6(factory("Windows.UI.Xaml.Media.PlaneProjection", guidOf(0xad919c67u, 0x3bdcu, 0x4855u, 0x8969d1f9a3adc27duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val localOffsetYProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaneProjectionStatics_7(factory("Windows.UI.Xaml.Media.PlaneProjection", guidOf(0xad919c67u, 0x3bdcu, 0x4855u, 0x8969d1f9a3adc27duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val localOffsetZProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaneProjectionStatics_8(factory("Windows.UI.Xaml.Media.PlaneProjection", guidOf(0xad919c67u, 0x3bdcu, 0x4855u, 0x8969d1f9a3adc27duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val rotationXProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaneProjectionStatics_9(factory("Windows.UI.Xaml.Media.PlaneProjection", guidOf(0xad919c67u, 0x3bdcu, 0x4855u, 0x8969d1f9a3adc27duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val rotationYProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaneProjectionStatics_10(factory("Windows.UI.Xaml.Media.PlaneProjection", guidOf(0xad919c67u, 0x3bdcu, 0x4855u, 0x8969d1f9a3adc27duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val rotationZProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaneProjectionStatics_11(factory("Windows.UI.Xaml.Media.PlaneProjection", guidOf(0xad919c67u, 0x3bdcu, 0x4855u, 0x8969d1f9a3adc27duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val centerOfRotationXProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaneProjectionStatics_12(factory("Windows.UI.Xaml.Media.PlaneProjection", guidOf(0xad919c67u, 0x3bdcu, 0x4855u, 0x8969d1f9a3adc27duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val centerOfRotationYProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaneProjectionStatics_13(factory("Windows.UI.Xaml.Media.PlaneProjection", guidOf(0xad919c67u, 0x3bdcu, 0x4855u, 0x8969d1f9a3adc27duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val centerOfRotationZProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaneProjectionStatics_14(factory("Windows.UI.Xaml.Media.PlaneProjection", guidOf(0xad919c67u, 0x3bdcu, 0x4855u, 0x8969d1f9a3adc27duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val globalOffsetXProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaneProjectionStatics_15(factory("Windows.UI.Xaml.Media.PlaneProjection", guidOf(0xad919c67u, 0x3bdcu, 0x4855u, 0x8969d1f9a3adc27duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val globalOffsetYProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaneProjectionStatics_16(factory("Windows.UI.Xaml.Media.PlaneProjection", guidOf(0xad919c67u, 0x3bdcu, 0x4855u, 0x8969d1f9a3adc27duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val globalOffsetZProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaneProjectionStatics_17(factory("Windows.UI.Xaml.Media.PlaneProjection", guidOf(0xad919c67u, 0x3bdcu, 0x4855u, 0x8969d1f9a3adc27duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val projectionMatrixProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaneProjectionStatics_18(factory("Windows.UI.Xaml.Media.PlaneProjection", guidOf(0xad919c67u, 0x3bdcu, 0x4855u, 0x8969d1f9a3adc27duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

val IID_IVectorView_Point: CValue<GUID> get() = guidOf(0xb7b4c9du, 0x182fu, 0x582au, 0xbddb42b1aac30caduL)

class IVectorView_Point(ptr: COpaquePointer) : ComVector<windows.foundation.Point>(ptr) {
    override operator fun get(index: UInt): windows.foundation.Point = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVectorView_1_6_30870(ptr, index, out))
        windows.foundation.Point.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30871(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7b4c9du, 0x182fu, 0x582au, 0xbddb42b1aac30caduL)
    }
}

private fun abiIVector_1_10_31057(self: COpaquePointer?, a0: UInt, a1: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_31058(self: COpaquePointer?, a0: UInt, a1: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_13_31059(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

val IID_IIterator_Point: CValue<GUID> get() = guidOf(0xc602b59eu, 0xa8eu, 0x5e99u, 0xb4782b564585278duL)

class IIterator_Point(ptr: COpaquePointer) : ComIterator<windows.foundation.Point>(ptr) {
    override val current: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIIterator_1_6_30879(ptr, out))
        windows.foundation.Point.read(out)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_30880(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_30881(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc602b59eu, 0xa8eu, 0x5e99u, 0xb4782b564585278duL)
    }
}

class PointCollection(ptr: COpaquePointer) : ComVector<windows.foundation.Point>(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.PointCollection"))
    override operator fun get(index: UInt): windows.foundation.Point = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVector_1_6_30868(ptr, index, out))
        windows.foundation.Point.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_30869(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.media.IVectorView_Point? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_30872(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.IVectorView_Point(it) }
    }
    operator fun set(index: UInt, value0: windows.foundation.Point): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiIVector_1_10_31057(ptr, index, byValue(s1, 8L)))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.foundation.Point): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiIVector_1_11_31058(ptr, index, byValue(s1, 8L)))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_30875(ptr, index))
        Unit
    }
    fun append(value0: windows.foundation.Point): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        value0.write(s0)
        checkHresult(abiIVector_1_13_31059(ptr, byValue(s0, 8L)))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_30877(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_30878(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.media.IIterator_Point? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_30882(query(this@PointCollection.ptr, guidOf(0xc192280du, 0x3a09u, 0x5423u, 0x9dc567b83ebde41duL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.IIterator_Point(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0d513a9u, 0xec4au, 0x5a5du, 0xb6d5b707defdb9f7uL)
    }
}

private fun abiIPolyBezierSegment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPolyBezierSegment_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPolyBezierSegmentStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PolyBezierSegment(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.PolyBezierSegment"))
    var points: windows.ui.xaml.media.PointCollection?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPolyBezierSegment_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.PointCollection(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPolyBezierSegment_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36805271u, 0x38c4u, 0x4bcfu, 0x96cd028a6d38af25uL)
        val pointsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPolyBezierSegmentStatics_6(factory("Windows.UI.Xaml.Media.PolyBezierSegment", guidOf(0x1d91a6dau, 0x1492u, 0x4accu, 0xbd66a496f3d829d6uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIPolyLineSegment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPolyLineSegment_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPolyLineSegmentStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PolyLineSegment(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.PolyLineSegment"))
    var points: windows.ui.xaml.media.PointCollection?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPolyLineSegment_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.PointCollection(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPolyLineSegment_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b397f87u, 0xa2e6u, 0x479du, 0xbdc86f4464646887uL)
        val pointsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPolyLineSegmentStatics_6(factory("Windows.UI.Xaml.Media.PolyLineSegment", guidOf(0xd64a2c87u, 0x33f1u, 0x4e70u, 0xa47fb4981ef648a2uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIPolyQuadraticBezierSegment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPolyQuadraticBezierSegment_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPolyQuadraticBezierSegmentStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PolyQuadraticBezierSegment(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.PolyQuadraticBezierSegment"))
    var points: windows.ui.xaml.media.PointCollection?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPolyQuadraticBezierSegment_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.PointCollection(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPolyQuadraticBezierSegment_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd5ced7du, 0xe6dbu, 0x4c96u, 0xb6a13fce96e987a6uL)
        val pointsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPolyQuadraticBezierSegmentStatics_6(factory("Windows.UI.Xaml.Media.PolyQuadraticBezierSegment", guidOf(0xfdf5eb75u, 0x7ad5u, 0x4c89u, 0x81698c9786abd9ebuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

class Projection(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3443557u, 0x7f39u, 0x4d04u, 0xa89c844338cac897uL)
    }
}

private fun abiIQuadraticBezierSegment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQuadraticBezierSegment_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIQuadraticBezierSegment_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQuadraticBezierSegment_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIQuadraticBezierSegmentStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQuadraticBezierSegmentStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class QuadraticBezierSegment(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.QuadraticBezierSegment"))
    var point1: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIQuadraticBezierSegment_6(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIQuadraticBezierSegment_7(ptr, byValue(s0, 8L)))
        }
    var point2: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIQuadraticBezierSegment_8(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIQuadraticBezierSegment_9(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c509a5bu, 0xbf18u, 0x455au, 0xa078914b5232d8afuL)
        val point1Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIQuadraticBezierSegmentStatics_6(factory("Windows.UI.Xaml.Media.QuadraticBezierSegment", guidOf(0x69c78278u, 0x3c0bu, 0x4b4fu, 0xb7a2f003ded41bb0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val point2Property: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIQuadraticBezierSegmentStatics_7(factory("Windows.UI.Xaml.Media.QuadraticBezierSegment", guidOf(0x69c78278u, 0x3c0bu, 0x4b4fu, 0xb7a2f003ded41bb0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

class RateChangedRoutedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.RateChangedRoutedEventArgs"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9016aa6fu, 0x3ca8u, 0x4c80u, 0x8e2f8851a68f131fuL)
    }
}

private fun abiIRectangleGeometry_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRectangleGeometry_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIRectangleGeometryStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RectangleGeometry(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.RectangleGeometry"))
    var rect: windows.foundation.Rect
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIRectangleGeometry_6(ptr, out))
        windows.foundation.Rect.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIRectangleGeometry_7(ptr, byValue(s0, 16L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa25a1f58u, 0xc575u, 0x4196u, 0x91cf9fdfb10445c3uL)
        val rectProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRectangleGeometryStatics_6(factory("Windows.UI.Xaml.Media.RectangleGeometry", guidOf(0x377f8dbau, 0x7902u, 0x48e3u, 0x83be7c8002a6653cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIRenderedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RenderedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val frameDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIRenderedEventArgs_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe349817du, 0x81c7u, 0x4938u, 0x828ca7e2797b35a6uL)
    }
}

private fun abiIRenderingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RenderingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val renderingTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIRenderingEventArgs_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5bf7d30du, 0x9748u, 0x4aedu, 0x8380d7890eb776a0uL)
    }
}

class RevealBackgroundBrush(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x261dcc0eu, 0x1991u, 0x4cdfu, 0xaee06350a3f90bb9uL)
    }
}

class RevealBorderBrush(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60ba115u, 0xc542u, 0x483cu, 0x82025f03331866c9uL)
    }
}

private fun abiIRevealBrush_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRevealBrush_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIRevealBrush_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRevealBrush_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRevealBrush_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRevealBrush_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRevealBrushStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRevealBrushStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRevealBrushStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRevealBrushStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRevealBrushStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIRevealBrushStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class RevealBrush(ptr: COpaquePointer) : Inspectable(ptr) {
    var color: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIRevealBrush_6(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIRevealBrush_7(ptr, byValue(s0, 4L)))
        }
    var targetTheme: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRevealBrush_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRevealBrush_9(ptr, value))
        }
    var alwaysUseFallback: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRevealBrush_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRevealBrush_11(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2036a0edu, 0x8271u, 0x4398u, 0x901925872093f13fuL)
        val colorProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRevealBrushStatics_6(factory("Windows.UI.Xaml.Media.RevealBrush", guidOf(0x190f2625u, 0x7209u, 0x4d42u, 0xa8471ac4bbbb3499uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val targetThemeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRevealBrushStatics_7(factory("Windows.UI.Xaml.Media.RevealBrush", guidOf(0x190f2625u, 0x7209u, 0x4d42u, 0xa8471ac4bbbb3499uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val alwaysUseFallbackProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRevealBrushStatics_8(factory("Windows.UI.Xaml.Media.RevealBrush", guidOf(0x190f2625u, 0x7209u, 0x4d42u, 0xa8471ac4bbbb3499uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val stateProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRevealBrushStatics_9(factory("Windows.UI.Xaml.Media.RevealBrush", guidOf(0x190f2625u, 0x7209u, 0x4d42u, 0xa8471ac4bbbb3499uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun setState(element: windows.ui.xaml.UIElement?, value0: Int): Unit = memScoped {
            checkHresult(abiIRevealBrushStatics_10(factory("Windows.UI.Xaml.Media.RevealBrush", guidOf(0x190f2625u, 0x7209u, 0x4d42u, 0xa8471ac4bbbb3499uL)), element?.ptr, value0))
            Unit
        }
    
        fun getState(element: windows.ui.xaml.UIElement?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIRevealBrushStatics_11(factory("Windows.UI.Xaml.Media.RevealBrush", guidOf(0x190f2625u, 0x7209u, 0x4d42u, 0xa8471ac4bbbb3499uL)), element?.ptr, out.ptr))
            out.value
        }
    
    }
}

object RevealBrushState {
    const val Normal: Int = 0
    const val PointerOver: Int = 1
    const val Pressed: Int = 2
}

private fun abiIRotateTransform_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRotateTransform_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIRotateTransform_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRotateTransform_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIRotateTransform_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRotateTransform_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIRotateTransformStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRotateTransformStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRotateTransformStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RotateTransform(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.RotateTransform"))
    var centerX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRotateTransform_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRotateTransform_7(ptr, value))
        }
    var centerY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRotateTransform_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRotateTransform_9(ptr, value))
        }
    var angle: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRotateTransform_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRotateTransform_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x688ea9b9u, 0x1e4eu, 0x4596u, 0x86e3428b27334fafuL)
        val centerXProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRotateTransformStatics_6(factory("Windows.UI.Xaml.Media.RotateTransform", guidOf(0xa131eb8au, 0x51a3u, 0x41b6u, 0xb9d3a10e429054abuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val centerYProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRotateTransformStatics_7(factory("Windows.UI.Xaml.Media.RotateTransform", guidOf(0xa131eb8au, 0x51a3u, 0x41b6u, 0xb9d3a10e429054abuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val angleProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRotateTransformStatics_8(factory("Windows.UI.Xaml.Media.RotateTransform", guidOf(0xa131eb8au, 0x51a3u, 0x41b6u, 0xb9d3a10e429054abuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIScaleTransform_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScaleTransform_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIScaleTransform_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScaleTransform_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIScaleTransform_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScaleTransform_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIScaleTransform_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScaleTransform_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIScaleTransformStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScaleTransformStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScaleTransformStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScaleTransformStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ScaleTransform(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.ScaleTransform"))
    var centerX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScaleTransform_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIScaleTransform_7(ptr, value))
        }
    var centerY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScaleTransform_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIScaleTransform_9(ptr, value))
        }
    var scaleX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScaleTransform_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIScaleTransform_11(ptr, value))
        }
    var scaleY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIScaleTransform_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIScaleTransform_13(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed67f18du, 0x936eu, 0x43abu, 0x929ae9cd0a511e52uL)
        val centerXProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIScaleTransformStatics_6(factory("Windows.UI.Xaml.Media.ScaleTransform", guidOf(0x9d9436f4u, 0x40a7u, 0x46ddu, 0x975a07d337cd852euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val centerYProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIScaleTransformStatics_7(factory("Windows.UI.Xaml.Media.ScaleTransform", guidOf(0x9d9436f4u, 0x40a7u, 0x46ddu, 0x975a07d337cd852euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val scaleXProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIScaleTransformStatics_8(factory("Windows.UI.Xaml.Media.ScaleTransform", guidOf(0x9d9436f4u, 0x40a7u, 0x46ddu, 0x975a07d337cd852euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val scaleYProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIScaleTransformStatics_9(factory("Windows.UI.Xaml.Media.ScaleTransform", guidOf(0x9d9436f4u, 0x40a7u, 0x46ddu, 0x975a07d337cd852euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

class Shadow(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6813a583u, 0xf3b4u, 0x5fcfu, 0x86942cd0aefc2faduL)
    }
}

private fun abiISkewTransform_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISkewTransform_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISkewTransform_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISkewTransform_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISkewTransform_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISkewTransform_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISkewTransform_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISkewTransform_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISkewTransformStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISkewTransformStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISkewTransformStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISkewTransformStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SkewTransform(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.SkewTransform"))
    var centerX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISkewTransform_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISkewTransform_7(ptr, value))
        }
    var centerY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISkewTransform_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISkewTransform_9(ptr, value))
        }
    var angleX: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISkewTransform_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISkewTransform_11(ptr, value))
        }
    var angleY: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISkewTransform_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISkewTransform_13(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e8a3b15u, 0x7a0fu, 0x4617u, 0x9e981e65bdc92115uL)
        val centerXProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISkewTransformStatics_6(factory("Windows.UI.Xaml.Media.SkewTransform", guidOf(0xecd11d73u, 0x5614u, 0x4b31u, 0xb6afbeae10105624uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val centerYProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISkewTransformStatics_7(factory("Windows.UI.Xaml.Media.SkewTransform", guidOf(0xecd11d73u, 0x5614u, 0x4b31u, 0xb6afbeae10105624uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val angleXProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISkewTransformStatics_8(factory("Windows.UI.Xaml.Media.SkewTransform", guidOf(0xecd11d73u, 0x5614u, 0x4b31u, 0xb6afbeae10105624uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val angleYProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISkewTransformStatics_9(factory("Windows.UI.Xaml.Media.SkewTransform", guidOf(0xecd11d73u, 0x5614u, 0x4b31u, 0xb6afbeae10105624uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiISolidColorBrush_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISolidColorBrush_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISolidColorBrushStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISolidColorBrushFactory_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class SolidColorBrush(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.SolidColorBrush"))
    constructor(color: windows.ui.Color) : this(newSolidColorBrush0(color))
    var color: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISolidColorBrush_6(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISolidColorBrush_7(ptr, byValue(s0, 4L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9d850850u, 0x66f3u, 0x48dfu, 0x9a8f824bd5e070afuL)
        val colorProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISolidColorBrushStatics_6(factory("Windows.UI.Xaml.Media.SolidColorBrush", guidOf(0xe1a65efau, 0x2b23u, 0x41bau, 0xb9ba7094ec8e4e9fuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun newSolidColorBrush0(color: windows.ui.Color): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(1)
    color.write(s0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISolidColorBrushFactory_6(factory("Windows.UI.Xaml.Media.SolidColorBrush", guidOf(0xd935ce0cu, 0x86f5u, 0x4da6u, 0x8a27b1619ef7f92buL)), byValue(s0, 4L), out.ptr))
    out.value!!
}

object Stereo3DVideoPackingMode {
    const val None: Int = 0
    const val SideBySide: Int = 1
    const val TopBottom: Int = 2
}

object Stereo3DVideoRenderMode {
    const val Mono: Int = 0
    const val Stereo: Int = 1
}

object Stretch {
    const val None: Int = 0
    const val Fill: Int = 1
    const val Uniform: Int = 2
    const val UniformToFill: Int = 3
}

object StyleSimulations {
    const val None: Int = 0
    const val BoldSimulation: Int = 1
    const val ItalicSimulation: Int = 2
    const val BoldItalicSimulation: Int = 3
}

object SweepDirection {
    const val Counterclockwise: Int = 0
    const val Clockwise: Int = 1
}

private fun abiIThemeShadow_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ThemeShadow(ptr: COpaquePointer) : Inspectable(ptr) {
    val receivers: windows.ui.xaml.UIElementWeakCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIThemeShadow_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElementWeakCollection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3eccad09u, 0x7985u, 0x5f39u, 0x8b626c10696dca6fuL)
    }
}

private fun abiITileBrush_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileBrush_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITileBrush_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileBrush_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITileBrush_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileBrush_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITileBrushStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileBrushStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileBrushStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TileBrush(ptr: COpaquePointer) : Inspectable(ptr) {
    var alignmentX: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITileBrush_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITileBrush_7(ptr, value))
        }
    var alignmentY: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITileBrush_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITileBrush_9(ptr, value))
        }
    var stretch: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITileBrush_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITileBrush_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc201cf06u, 0xcd84u, 0x48a5u, 0x9607664d7361cd61uL)
        val alignmentXProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITileBrushStatics_6(factory("Windows.UI.Xaml.Media.TileBrush", guidOf(0x3497c25bu, 0xb562u, 0x4e68u, 0x84352399f6eb94d5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val alignmentYProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITileBrushStatics_7(factory("Windows.UI.Xaml.Media.TileBrush", guidOf(0x3497c25bu, 0xb562u, 0x4e68u, 0x84352399f6eb94d5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val stretchProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITileBrushStatics_8(factory("Windows.UI.Xaml.Media.TileBrush", guidOf(0x3497c25bu, 0xb562u, 0x4e68u, 0x84352399f6eb94d5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiITimelineMarker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimelineMarker_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITimelineMarker_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimelineMarker_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimelineMarker_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimelineMarker_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimelineMarkerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimelineMarkerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimelineMarkerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TimelineMarker(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.TimelineMarker"))
    var time: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITimelineMarker_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiITimelineMarker_7(ptr, byValue(s0, 8L)))
        }
    var type: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimelineMarker_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITimelineMarker_9(ptr, h0))
        }
    var text: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimelineMarker_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITimelineMarker_11(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa68ef02du, 0x45bau, 0x4e50u, 0x8cadaaea3a227af5uL)
        val timeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimelineMarkerStatics_6(factory("Windows.UI.Xaml.Media.TimelineMarker", guidOf(0xc4aef0c6u, 0x16a3u, 0x484bu, 0x87f56528b8f04a47uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val typeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimelineMarkerStatics_7(factory("Windows.UI.Xaml.Media.TimelineMarker", guidOf(0xc4aef0c6u, 0x16a3u, 0x484bu, 0x87f56528b8f04a47uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val textProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimelineMarkerStatics_8(factory("Windows.UI.Xaml.Media.TimelineMarker", guidOf(0xc4aef0c6u, 0x16a3u, 0x484bu, 0x87f56528b8f04a47uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

val IID_IVectorView_TimelineMarker: CValue<GUID> get() = guidOf(0xfef8133fu, 0x98e9u, 0x5ca3u, 0xa6670d234c5d1d96uL)

class IVectorView_TimelineMarker(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.TimelineMarker?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.media.TimelineMarker? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_30870(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.TimelineMarker(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30871(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfef8133fu, 0x98e9u, 0x5ca3u, 0xa6670d234c5d1d96uL)
    }
}

val IID_IIterator_TimelineMarker: CValue<GUID> get() = guidOf(0x63e1e513u, 0xfca3u, 0x51c0u, 0x8c2b09db5f8f4c40uL)

class IIterator_TimelineMarker(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.media.TimelineMarker?>(ptr) {
    override val current: windows.ui.xaml.media.TimelineMarker? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_30879(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.TimelineMarker(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_30880(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_30881(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63e1e513u, 0xfca3u, 0x51c0u, 0x8c2b09db5f8f4c40uL)
    }
}

class TimelineMarkerCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.TimelineMarker?>(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.TimelineMarkerCollection"))
    override operator fun get(index: UInt): windows.ui.xaml.media.TimelineMarker? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_30868(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.TimelineMarker(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_30869(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.media.IVectorView_TimelineMarker? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_30872(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.IVectorView_TimelineMarker(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.media.TimelineMarker?): Unit = memScoped {
        checkHresult(abiIVector_1_10_30873(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.media.TimelineMarker?): Unit = memScoped {
        checkHresult(abiIVector_1_11_30874(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_30875(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.media.TimelineMarker?): Unit = memScoped {
        checkHresult(abiIVector_1_13_30876(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_30877(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_30878(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.media.IIterator_TimelineMarker? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_30882(query(this@TimelineMarkerCollection.ptr, guidOf(0x946c5af5u, 0x4c09u, 0x5784u, 0x9cf2506947378e8euL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.IIterator_TimelineMarker(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2d8ddb4u, 0xd2b8u, 0x5930u, 0x942d26118756bd46uL)
    }
}

private fun abiITimelineMarkerRoutedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimelineMarkerRoutedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TimelineMarkerRoutedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.TimelineMarkerRoutedEventArgs"))
    var marker: windows.ui.xaml.media.TimelineMarker?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimelineMarkerRoutedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.TimelineMarker(it) }
    }
        set(value) = memScoped {
            checkHresult(abiITimelineMarkerRoutedEventArgs_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c3b3ef3u, 0x2c88u, 0x4d9cu, 0x99b646cdbd48d4c1uL)
    }
}

class Transform(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4df74078u, 0xbfd6u, 0x4ed1u, 0x9682d2fd8bf2fe6fuL)
    }
}

val IID_IVectorView_Transform: CValue<GUID> get() = guidOf(0xb3a869c7u, 0x9c78u, 0x525bu, 0x943e16a2c8979b03uL)

class IVectorView_Transform(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.Transform?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.media.Transform? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_30870(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.Transform(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30871(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3a869c7u, 0x9c78u, 0x525bu, 0x943e16a2c8979b03uL)
    }
}

val IID_IIterator_Transform: CValue<GUID> get() = guidOf(0x2cdbd536u, 0x4598u, 0x5f0fu, 0xa23611ec053c8e4buL)

class IIterator_Transform(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.media.Transform?>(ptr) {
    override val current: windows.ui.xaml.media.Transform? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_30879(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.Transform(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_30880(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_30881(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cdbd536u, 0x4598u, 0x5f0fu, 0xa23611ec053c8e4buL)
    }
}

class TransformCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.Transform?>(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.TransformCollection"))
    override operator fun get(index: UInt): windows.ui.xaml.media.Transform? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_30868(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.Transform(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_30869(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.media.IVectorView_Transform? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_30872(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.IVectorView_Transform(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.media.Transform?): Unit = memScoped {
        checkHresult(abiIVector_1_10_30873(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.media.Transform?): Unit = memScoped {
        checkHresult(abiIVector_1_11_30874(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_30875(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.media.Transform?): Unit = memScoped {
        checkHresult(abiIVector_1_13_30876(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_30877(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_30878(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.media.IIterator_Transform? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_30882(query(this@TransformCollection.ptr, guidOf(0xfb8cacbcu, 0xd3ecu, 0x51b8u, 0x977899ede8463611uL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.IIterator_Transform(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62d7bbc1u, 0x71f5u, 0x5611u, 0xa984e571c2de7baauL)
    }
}

private fun abiITransformGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformGroup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformGroupStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TransformGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.TransformGroup"))
    var children: windows.ui.xaml.media.TransformCollection?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITransformGroup_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.TransformCollection(it) }
    }
        set(value) = memScoped {
            checkHresult(abiITransformGroup_7(ptr, value?.ptr))
        }
    val value: windows.ui.xaml.media.Matrix get() = memScoped {
        val out = allocArray<LongVar>(6)
        checkHresult(abiITransformGroup_8(ptr, out))
        windows.ui.xaml.media.Matrix.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63418cccu, 0x8d2du, 0x4737u, 0xb9512afce1ddc4c4uL)
        val childrenProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITransformGroupStatics_6(factory("Windows.UI.Xaml.Media.TransformGroup", guidOf(0x25312f2au, 0xcfabu, 0x4b24u, 0x97135bdead1929c0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiITranslateTransform_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITranslateTransform_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiITranslateTransform_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITranslateTransform_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiITranslateTransformStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITranslateTransformStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TranslateTransform(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.TranslateTransform"))
    var x: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiITranslateTransform_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITranslateTransform_7(ptr, value))
        }
    var y: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiITranslateTransform_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITranslateTransform_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc975905cu, 0x3c36u, 0x4229u, 0x817b178f64c0e113uL)
        val xProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITranslateTransformStatics_6(factory("Windows.UI.Xaml.Media.TranslateTransform", guidOf(0xf419aa91u, 0xe042u, 0x4111u, 0x9c2fd201304123dduL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val yProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITranslateTransformStatics_7(factory("Windows.UI.Xaml.Media.TranslateTransform", guidOf(0xf419aa91u, 0xe042u, 0x4111u, 0x9c2fd201304123dduL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

val IID_IIterable_UIElement: CValue<GUID> get() = guidOf(0x42e26ae1u, 0xd357u, 0x57e8u, 0xbb48f75c9ff69d91uL)

val IID_IIterator_UIElement: CValue<GUID> get() = guidOf(0x1d1f9d60u, 0xd53bu, 0x57f7u, 0xb1448f7c487846e8uL)

class IIterator_UIElement(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.UIElement?>(ptr) {
    override val current: windows.ui.xaml.UIElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_30879(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_30880(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_30881(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d1f9d60u, 0xd53bu, 0x57f7u, 0xb1448f7c487846e8uL)
    }
}

class IIterable_UIElement(ptr: COpaquePointer) : ComIterable<windows.ui.xaml.UIElement?>(ptr) {
    override fun first(): windows.ui.xaml.media.IIterator_UIElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_30882(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.IIterator_UIElement(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42e26ae1u, 0xd357u, 0x57e8u, 0xbb48f75c9ff69d91uL)
    }
}

private fun abiIVisualTreeHelperStatics_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIVisualTreeHelperStatics_7(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIVisualTreeHelperStatics_8(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: UByte, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), address(a3))

private fun abiIVisualTreeHelperStatics_9(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: UByte, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), address(a3))

private fun abiIVisualTreeHelperStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIVisualTreeHelperStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVisualTreeHelperStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVisualTreeHelperStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Popup: CValue<GUID> get() = guidOf(0x7d899fb2u, 0x4666u, 0x5a3eu, 0xb36c9886bcbc4663uL)

class IVectorView_Popup(ptr: COpaquePointer) : ComVector<windows.ui.xaml.controls.primitives.Popup?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.controls.primitives.Popup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_30870(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.controls.primitives.Popup(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_30871(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d899fb2u, 0x4666u, 0x5a3eu, 0xb36c9886bcbc4663uL)
    }
}

private fun abiIVisualTreeHelperStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVisualTreeHelperStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class VisualTreeHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24b935e3u, 0x52c7u, 0x4141u, 0x8baca73d06130569uL)
        fun findElementsInHostCoordinates(intersectingPoint: windows.foundation.Point, subtree: windows.ui.xaml.UIElement?): windows.ui.xaml.media.IIterable_UIElement? = memScoped {
            val s0 = allocArray<LongVar>(1)
            intersectingPoint.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVisualTreeHelperStatics_6(factory("Windows.UI.Xaml.Media.VisualTreeHelper", guidOf(0xe75758c4u, 0xd25du, 0x4b1du, 0x971f596f17f12baauL)), byValue(s0, 8L), subtree?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.media.IIterable_UIElement(it) }
        }
    
        fun findElementsInHostCoordinates(intersectingRect: windows.foundation.Rect, subtree: windows.ui.xaml.UIElement?): windows.ui.xaml.media.IIterable_UIElement? = memScoped {
            val s0 = allocArray<LongVar>(2)
            intersectingRect.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVisualTreeHelperStatics_7(factory("Windows.UI.Xaml.Media.VisualTreeHelper", guidOf(0xe75758c4u, 0xd25du, 0x4b1du, 0x971f596f17f12baauL)), byValue(s0, 16L), subtree?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.media.IIterable_UIElement(it) }
        }
    
        fun findElementsInHostCoordinates(intersectingPoint: windows.foundation.Point, subtree: windows.ui.xaml.UIElement?, includeAllElements: Boolean): windows.ui.xaml.media.IIterable_UIElement? = memScoped {
            val s0 = allocArray<LongVar>(1)
            intersectingPoint.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVisualTreeHelperStatics_8(factory("Windows.UI.Xaml.Media.VisualTreeHelper", guidOf(0xe75758c4u, 0xd25du, 0x4b1du, 0x971f596f17f12baauL)), byValue(s0, 8L), subtree?.ptr, (if (includeAllElements) 1 else 0).toUByte(), out.ptr))
            out.value?.let { windows.ui.xaml.media.IIterable_UIElement(it) }
        }
    
        fun findElementsInHostCoordinates(intersectingRect: windows.foundation.Rect, subtree: windows.ui.xaml.UIElement?, includeAllElements: Boolean): windows.ui.xaml.media.IIterable_UIElement? = memScoped {
            val s0 = allocArray<LongVar>(2)
            intersectingRect.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVisualTreeHelperStatics_9(factory("Windows.UI.Xaml.Media.VisualTreeHelper", guidOf(0xe75758c4u, 0xd25du, 0x4b1du, 0x971f596f17f12baauL)), byValue(s0, 16L), subtree?.ptr, (if (includeAllElements) 1 else 0).toUByte(), out.ptr))
            out.value?.let { windows.ui.xaml.media.IIterable_UIElement(it) }
        }
    
        fun getChild(reference: windows.ui.xaml.DependencyObject?, childIndex: Int): windows.ui.xaml.DependencyObject? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVisualTreeHelperStatics_10(factory("Windows.UI.Xaml.Media.VisualTreeHelper", guidOf(0xe75758c4u, 0xd25du, 0x4b1du, 0x971f596f17f12baauL)), reference?.ptr, childIndex, out.ptr))
            out.value?.let { windows.ui.xaml.DependencyObject(it) }
        }
    
        fun getChildrenCount(reference: windows.ui.xaml.DependencyObject?): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIVisualTreeHelperStatics_11(factory("Windows.UI.Xaml.Media.VisualTreeHelper", guidOf(0xe75758c4u, 0xd25du, 0x4b1du, 0x971f596f17f12baauL)), reference?.ptr, out.ptr))
            out.value
        }
    
        fun getParent(reference: windows.ui.xaml.DependencyObject?): windows.ui.xaml.DependencyObject? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVisualTreeHelperStatics_12(factory("Windows.UI.Xaml.Media.VisualTreeHelper", guidOf(0xe75758c4u, 0xd25du, 0x4b1du, 0x971f596f17f12baauL)), reference?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.DependencyObject(it) }
        }
    
        fun disconnectChildrenRecursive(element: windows.ui.xaml.UIElement?): Unit = memScoped {
            checkHresult(abiIVisualTreeHelperStatics_13(factory("Windows.UI.Xaml.Media.VisualTreeHelper", guidOf(0xe75758c4u, 0xd25du, 0x4b1du, 0x971f596f17f12baauL)), element?.ptr))
            Unit
        }
    
        fun getOpenPopupsForXamlRoot(xamlRoot: windows.ui.xaml.XamlRoot?): windows.ui.xaml.media.IVectorView_Popup? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVisualTreeHelperStatics3_6(factory("Windows.UI.Xaml.Media.VisualTreeHelper", guidOf(0x40420d50u, 0xca16u, 0x57dau, 0x8aac944c8af577fduL)), xamlRoot?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.media.IVectorView_Popup(it) }
        }
    
        fun getOpenPopups(window: windows.ui.xaml.Window?): windows.ui.xaml.media.IVectorView_Popup? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVisualTreeHelperStatics2_6(factory("Windows.UI.Xaml.Media.VisualTreeHelper", guidOf(0x7bcd176u, 0x869fu, 0x44a7u, 0x87972103a4c3e47auL)), window?.ptr, out.ptr))
            out.value?.let { windows.ui.xaml.media.IVectorView_Popup(it) }
        }
    
    }
}

private fun abiIXamlCompositionBrushBase_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlCompositionBrushBase_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIXamlCompositionBrushBaseProtected_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlCompositionBrushBaseProtected_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlCompositionBrushBaseOverrides_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXamlCompositionBrushBaseOverrides_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXamlCompositionBrushBaseStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class XamlCompositionBrushBase(ptr: COpaquePointer) : Inspectable(ptr) {
    var fallbackColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIXamlCompositionBrushBase_6(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIXamlCompositionBrushBase_7(ptr, byValue(s0, 4L)))
        }
    var compositionBrush: windows.ui.composition.CompositionBrush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlCompositionBrushBaseProtected_6(query(this@XamlCompositionBrushBase.ptr, guidOf(0x1513f3d8u, 0x457u, 0x4e1cu, 0xad7711c1d9879743uL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionBrush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIXamlCompositionBrushBaseProtected_7(query(this@XamlCompositionBrushBase.ptr, guidOf(0x1513f3d8u, 0x457u, 0x4e1cu, 0xad7711c1d9879743uL)), value?.ptr))
        }
    fun onConnected(): Unit = memScoped {
        checkHresult(abiIXamlCompositionBrushBaseOverrides_6(query(this@XamlCompositionBrushBase.ptr, guidOf(0xd19127f1u, 0x38b4u, 0x4ea1u, 0x8f33849629a4c9c1uL))))
        Unit
    }
    fun onDisconnected(): Unit = memScoped {
        checkHresult(abiIXamlCompositionBrushBaseOverrides_7(query(this@XamlCompositionBrushBase.ptr, guidOf(0xd19127f1u, 0x38b4u, 0x4ea1u, 0x8f33849629a4c9c1uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e432d9u, 0xb35cu, 0x4a79u, 0x811cc5652004da0euL)
        val fallbackColorProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIXamlCompositionBrushBaseStatics_6(factory("Windows.UI.Xaml.Media.XamlCompositionBrushBase", guidOf(0x4fd49b06u, 0x61au, 0x441fu, 0xb97aadfbd41ae681uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIXamlLightProtected_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlLightProtected_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlLightOverrides_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlLightOverrides_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlLightOverrides_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXamlLightStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXamlLightStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXamlLightStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXamlLightStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class XamlLight(ptr: COpaquePointer) : Inspectable(ptr) {
    var compositionLight: windows.ui.composition.CompositionLight?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlLightProtected_6(query(this@XamlLight.ptr, guidOf(0x5ecf220bu, 0x1252u, 0x43d0u, 0x97296ea692046838uL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionLight(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIXamlLightProtected_7(query(this@XamlLight.ptr, guidOf(0x5ecf220bu, 0x1252u, 0x43d0u, 0x97296ea692046838uL)), value?.ptr))
        }
    fun getId(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIXamlLightOverrides_6(query(this@XamlLight.ptr, guidOf(0x7c6296c7u, 0x173u, 0x48e1u, 0xb73d7fa216a9ac28uL)), out.ptr))
        takeHstring(out.value)
    }
    fun onConnected(newElement: windows.ui.xaml.UIElement?): Unit = memScoped {
        checkHresult(abiIXamlLightOverrides_7(query(this@XamlLight.ptr, guidOf(0x7c6296c7u, 0x173u, 0x48e1u, 0xb73d7fa216a9ac28uL)), newElement?.ptr))
        Unit
    }
    fun onDisconnected(oldElement: windows.ui.xaml.UIElement?): Unit = memScoped {
        checkHresult(abiIXamlLightOverrides_8(query(this@XamlLight.ptr, guidOf(0x7c6296c7u, 0x173u, 0x48e1u, 0xb73d7fa216a9ac28uL)), oldElement?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc3fc1fu, 0xb327u, 0x4a18u, 0x96487c84db26ce22uL)
        fun addTargetElement(lightId: String, element: windows.ui.xaml.UIElement?): Unit = memScoped {
            val h0 = hstringOf(lightId)
            checkHresult(abiIXamlLightStatics_6(factory("Windows.UI.Xaml.Media.XamlLight", guidOf(0xb5ea9d69u, 0xb508u, 0x4e9cu, 0xbd276b044b5f78a0uL)), h0, element?.ptr))
            Unit
        }
    
        fun removeTargetElement(lightId: String, element: windows.ui.xaml.UIElement?): Unit = memScoped {
            val h0 = hstringOf(lightId)
            checkHresult(abiIXamlLightStatics_7(factory("Windows.UI.Xaml.Media.XamlLight", guidOf(0xb5ea9d69u, 0xb508u, 0x4e9cu, 0xbd276b044b5f78a0uL)), h0, element?.ptr))
            Unit
        }
    
        fun addTargetBrush(lightId: String, brush: windows.ui.xaml.media.Brush?): Unit = memScoped {
            val h0 = hstringOf(lightId)
            checkHresult(abiIXamlLightStatics_8(factory("Windows.UI.Xaml.Media.XamlLight", guidOf(0xb5ea9d69u, 0xb508u, 0x4e9cu, 0xbd276b044b5f78a0uL)), h0, brush?.ptr))
            Unit
        }
    
        fun removeTargetBrush(lightId: String, brush: windows.ui.xaml.media.Brush?): Unit = memScoped {
            val h0 = hstringOf(lightId)
            checkHresult(abiIXamlLightStatics_9(factory("Windows.UI.Xaml.Media.XamlLight", guidOf(0xb5ea9d69u, 0xb508u, 0x4e9cu, 0xbd276b044b5f78a0uL)), h0, brush?.ptr))
            Unit
        }
    
    }
}

