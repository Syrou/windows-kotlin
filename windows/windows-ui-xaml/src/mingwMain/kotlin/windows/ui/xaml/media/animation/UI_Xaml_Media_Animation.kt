@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.media.animation

import kotlinx.cinterop.*
import windows.runtime.*

class AddDeleteThemeTransition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.AddDeleteThemeTransition"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadec852eu, 0x4424u, 0x4dabu, 0x99c13a04e36a3c48uL)
    }
}

private fun abiIBackEase_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackEase_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIBackEaseStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BackEase(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.BackEase"))
    var amplitude: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBackEase_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBackEase_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe47796e7u, 0xf805u, 0x4a8fu, 0x81c938e6472caa94uL)
        val amplitudeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBackEaseStatics_6(factory("Windows.UI.Xaml.Media.Animation.BackEase", guidOf(0x3c70a2ffu, 0xa0a0u, 0x4786u, 0x926c22321f8f25b7uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

class BasicConnectedAnimationConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe675f9b5u, 0xa4d6u, 0x5353u, 0x83e6c89e7cf8d456uL)
    }
}

private fun abiIBeginStoryboard_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBeginStoryboard_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBeginStoryboardStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BeginStoryboard(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.BeginStoryboard"))
    var storyboard: windows.ui.xaml.media.animation.Storyboard?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBeginStoryboard_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.Storyboard(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBeginStoryboard_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64189fcdu, 0x49ecu, 0x4e52u, 0xa6f655324c921053uL)
        val storyboardProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBeginStoryboardStatics_6(factory("Windows.UI.Xaml.Media.Animation.BeginStoryboard", guidOf(0x12cff18cu, 0xaa91u, 0x4c4au, 0xb82fdf34fc57f94buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIBounceEase_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBounceEase_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBounceEase_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBounceEase_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIBounceEaseStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBounceEaseStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BounceEase(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.BounceEase"))
    var bounces: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBounceEase_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBounceEase_7(ptr, value))
        }
    var bounciness: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIBounceEase_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBounceEase_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2bf1464eu, 0xfc71u, 0x47edu, 0x85a13ba9577718b4uL)
        val bouncesProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBounceEaseStatics_6(factory("Windows.UI.Xaml.Media.Animation.BounceEase", guidOf(0xc0701da2u, 0x4f73u, 0x41c9u, 0xb2cb2ea3105107ffuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val bouncinessProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBounceEaseStatics_7(factory("Windows.UI.Xaml.Media.Animation.BounceEase", guidOf(0xc0701da2u, 0x4f73u, 0x41c9u, 0xb2cb2ea3105107ffuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

class CircleEase(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.CircleEase"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53a3bdb2u, 0x9177u, 0x4e6eu, 0xa0435082d889ab1fuL)
    }
}

object ClockState {
    const val Active: Int = 0
    const val Filling: Int = 1
    const val Stopped: Int = 2
}

val IID_IReference_Color: CValue<GUID> get() = guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)

private fun abiIReference_1_6_31198(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Color(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.ui.Color get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_31198(ptr, out))
        windows.ui.Color.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)
    }
}

private fun abiIColorAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorAnimation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorAnimation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorAnimation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorAnimation_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorAnimation_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorAnimation_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIColorAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorAnimationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorAnimationStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorAnimationStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorAnimationStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ColorAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.ColorAnimation"))
    var from: windows.ui.xaml.media.animation.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorAnimation_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorAnimation_7(ptr, q0))
        }
    var to: windows.ui.xaml.media.animation.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorAnimation_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorAnimation_9(ptr, q0))
        }
    var by: windows.ui.xaml.media.animation.IReference_Color?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorAnimation_10(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IReference_Color(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)) }
            checkHresult(abiIColorAnimation_11(ptr, q0))
        }
    var easingFunction: windows.ui.xaml.media.animation.EasingFunctionBase?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorAnimation_12(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.EasingFunctionBase(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIColorAnimation_13(ptr, value?.ptr))
        }
    var enableDependentAnimation: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIColorAnimation_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIColorAnimation_15(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8ae8a15u, 0xf63u, 0x4694u, 0x9467bdafac1253eauL)
        val fromProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.ColorAnimation", guidOf(0x55eaf6e2u, 0x87e3u, 0x4f48u, 0x958f855b2f9ea9ecuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val toProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorAnimationStatics_7(factory("Windows.UI.Xaml.Media.Animation.ColorAnimation", guidOf(0x55eaf6e2u, 0x87e3u, 0x4f48u, 0x958f855b2f9ea9ecuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val byProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorAnimationStatics_8(factory("Windows.UI.Xaml.Media.Animation.ColorAnimation", guidOf(0x55eaf6e2u, 0x87e3u, 0x4f48u, 0x958f855b2f9ea9ecuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val easingFunctionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorAnimationStatics_9(factory("Windows.UI.Xaml.Media.Animation.ColorAnimation", guidOf(0x55eaf6e2u, 0x87e3u, 0x4f48u, 0x958f855b2f9ea9ecuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val enableDependentAnimationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorAnimationStatics_10(factory("Windows.UI.Xaml.Media.Animation.ColorAnimation", guidOf(0x55eaf6e2u, 0x87e3u, 0x4f48u, 0x958f855b2f9ea9ecuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIColorAnimationUsingKeyFrames_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorAnimationUsingKeyFrames_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorAnimationUsingKeyFrames_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIColorAnimationUsingKeyFramesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ColorAnimationUsingKeyFrames(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.ColorAnimationUsingKeyFrames"))
    val keyFrames: windows.ui.xaml.media.animation.ColorKeyFrameCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIColorAnimationUsingKeyFrames_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.ColorKeyFrameCollection(it) }
    }
    var enableDependentAnimation: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIColorAnimationUsingKeyFrames_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIColorAnimationUsingKeyFrames_8(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5c82640u, 0x13c3u, 0x42aau, 0x9ae27e6b51c92f95uL)
        val enableDependentAnimationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorAnimationUsingKeyFramesStatics_6(factory("Windows.UI.Xaml.Media.Animation.ColorAnimationUsingKeyFrames", guidOf(0xb4723cdcu, 0x96e9u, 0x48f9u, 0x8d929b648b2f1cc6uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIColorKeyFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorKeyFrame_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIColorKeyFrame_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class KeyTime(val timeSpan: windows.foundation.TimeSpan) {
    fun write(memory: COpaquePointer) {
        timeSpan.write(shifted(memory, 0L))
    }

    companion object {
        fun read(memory: COpaquePointer): KeyTime = KeyTime(windows.foundation.TimeSpan.read(shifted(memory, 0L)))
    }
}

private fun abiIColorKeyFrame_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIColorKeyFrameStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorKeyFrameStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ColorKeyFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    var value: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIColorKeyFrame_6(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIColorKeyFrame_7(ptr, byValue(s0, 4L)))
        }
    var keyTime: windows.ui.xaml.media.animation.KeyTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIColorKeyFrame_8(ptr, out))
        windows.ui.xaml.media.animation.KeyTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIColorKeyFrame_9(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb51d82d9u, 0x910u, 0x4589u, 0xa284b0c9205858e9uL)
        val valueProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorKeyFrameStatics_6(factory("Windows.UI.Xaml.Media.Animation.ColorKeyFrame", guidOf(0xc043ae99u, 0x210cu, 0x430fu, 0x9da5df1082692055uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val keyTimeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIColorKeyFrameStatics_7(factory("Windows.UI.Xaml.Media.Animation.ColorKeyFrame", guidOf(0xc043ae99u, 0x210cu, 0x430fu, 0x9da5df1082692055uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIVector_1_6_31224(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_31225(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ColorKeyFrame: CValue<GUID> get() = guidOf(0x8d66a3cau, 0x480cu, 0x5a76u, 0x98a29036c03ed7bduL)

private fun abiIVectorView_1_6_31226(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_31227(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ColorKeyFrame(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.animation.ColorKeyFrame?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.media.animation.ColorKeyFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_31226(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.ColorKeyFrame(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_31227(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d66a3cau, 0x480cu, 0x5a76u, 0x98a29036c03ed7bduL)
    }
}

private fun abiIVector_1_8_31228(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_31229(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_31230(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_31231(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_31232(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_31233(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_31234(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_ColorKeyFrame: CValue<GUID> get() = guidOf(0x36a6440du, 0xaa86u, 0x5bceu, 0x8df25de99206f151uL)

private fun abiIIterator_1_6_31235(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_31236(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_31237(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_ColorKeyFrame(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.media.animation.ColorKeyFrame?>(ptr) {
    override val current: windows.ui.xaml.media.animation.ColorKeyFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_31235(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.ColorKeyFrame(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_31236(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_31237(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36a6440du, 0xaa86u, 0x5bceu, 0x8df25de99206f151uL)
    }
}

private fun abiIIterable_1_6_31238(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ColorKeyFrameCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.animation.ColorKeyFrame?>(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.ColorKeyFrameCollection"))
    override operator fun get(index: UInt): windows.ui.xaml.media.animation.ColorKeyFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_31224(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.ColorKeyFrame(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_31225(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.media.animation.IVectorView_ColorKeyFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_31228(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IVectorView_ColorKeyFrame(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.media.animation.ColorKeyFrame?): Unit = memScoped {
        checkHresult(abiIVector_1_10_31229(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.media.animation.ColorKeyFrame?): Unit = memScoped {
        checkHresult(abiIVector_1_11_31230(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_31231(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.media.animation.ColorKeyFrame?): Unit = memScoped {
        checkHresult(abiIVector_1_13_31232(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_31233(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_31234(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.media.animation.IIterator_ColorKeyFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_31238(query(this@ColorKeyFrameCollection.ptr, guidOf(0x1859dd08u, 0x582du, 0x51dcu, 0x82a1466111caf944uL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IIterator_ColorKeyFrame(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92d24fb8u, 0xaf54u, 0x5180u, 0x98885756566a13ffuL)
    }
}

private fun abiICommonNavigationTransitionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonNavigationTransitionInfo_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICommonNavigationTransitionInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonNavigationTransitionInfoStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonNavigationTransitionInfoStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICommonNavigationTransitionInfoStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

class CommonNavigationTransitionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.CommonNavigationTransitionInfo"))
    var isStaggeringEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonNavigationTransitionInfo_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICommonNavigationTransitionInfo_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50345692u, 0xa555u, 0x4624u, 0xa3610a91c1706473uL)
        val isStaggeringEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICommonNavigationTransitionInfoStatics_6(factory("Windows.UI.Xaml.Media.Animation.CommonNavigationTransitionInfo", guidOf(0x1e3efe33u, 0x50beu, 0x4443u, 0x883ce5627201c2e5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isStaggerElementProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICommonNavigationTransitionInfoStatics_7(factory("Windows.UI.Xaml.Media.Animation.CommonNavigationTransitionInfo", guidOf(0x1e3efe33u, 0x50beu, 0x4443u, 0x883ce5627201c2e5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getIsStaggerElement(element: windows.ui.xaml.UIElement?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiICommonNavigationTransitionInfoStatics_8(factory("Windows.UI.Xaml.Media.Animation.CommonNavigationTransitionInfo", guidOf(0x1e3efe33u, 0x50beu, 0x4443u, 0x883ce5627201c2e5uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setIsStaggerElement(element: windows.ui.xaml.UIElement?, value0: Boolean): Unit = memScoped {
            checkHresult(abiICommonNavigationTransitionInfoStatics_9(factory("Windows.UI.Xaml.Media.Animation.CommonNavigationTransitionInfo", guidOf(0x1e3efe33u, 0x50beu, 0x4443u, 0x883ce5627201c2e5uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
    }
}

private fun abiIConnectedAnimation_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIConnectedAnimation_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIConnectedAnimation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectedAnimation2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IIterable_UIElement: CValue<GUID> get() = guidOf(0x42e26ae1u, 0xd357u, 0x57e8u, 0xbb48f75c9ff69d91uL)

val IID_IIterator_UIElement: CValue<GUID> get() = guidOf(0x1d1f9d60u, 0xd53bu, 0x57f7u, 0xb1448f7c487846e8uL)

class IIterator_UIElement(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.UIElement?>(ptr) {
    override val current: windows.ui.xaml.UIElement? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_31235(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_31236(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_31237(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d1f9d60u, 0xd53bu, 0x57f7u, 0xb1448f7c487846e8uL)
    }
}

class IIterable_UIElement(ptr: COpaquePointer) : ComIterable<windows.ui.xaml.UIElement?>(ptr) {
    override fun first(): windows.ui.xaml.media.animation.IIterator_UIElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_31238(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IIterator_UIElement(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42e26ae1u, 0xd357u, 0x57e8u, 0xbb48f75c9ff69d91uL)
    }
}

private fun abiIConnectedAnimation2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIConnectedAnimation2_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIConnectedAnimation3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectedAnimation3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ConnectedAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onCompleted(handler: (windows.ui.xaml.media.animation.ConnectedAnimation?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x44caa9eau, 0x7598u, 0x517au, 0xb78eabd20d93d587uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.xaml.media.animation.ConnectedAnimation(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun tryStart(destination: windows.ui.xaml.UIElement?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConnectedAnimation_8(ptr, destination?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun cancel(): Unit = memScoped {
        checkHresult(abiIConnectedAnimation_9(ptr))
        Unit
    }
    var isScaleAnimationEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIConnectedAnimation2_6(query(this@ConnectedAnimation.ptr, guidOf(0x5d2f8e5cu, 0x584bu, 0x4dddu, 0xb668973891431459uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIConnectedAnimation2_7(query(this@ConnectedAnimation.ptr, guidOf(0x5d2f8e5cu, 0x584bu, 0x4dddu, 0xb668973891431459uL)), (if (value) 1 else 0).toUByte()))
        }
    fun tryStart(destination: windows.ui.xaml.UIElement?, coordinatedElements: Inspectable?): Boolean = memScoped {
        val q1 = coordinatedElements?.let { query(it.ptr, guidOf(0x42e26ae1u, 0xd357u, 0x57e8u, 0xbb48f75c9ff69d91uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiIConnectedAnimation2_8(query(this@ConnectedAnimation.ptr, guidOf(0x5d2f8e5cu, 0x584bu, 0x4dddu, 0xb668973891431459uL)), destination?.ptr, q1, out.ptr))
        out.value.toInt() != 0
    }
    fun setAnimationComponent(component: Int, animation: Inspectable?): Unit = memScoped {
        val q1 = animation?.let { query(it.ptr, guidOf(0x1c2c2999u, 0xe818u, 0x48d3u, 0xa6ddd78c82f8ace9uL)) }
        checkHresult(abiIConnectedAnimation2_9(query(this@ConnectedAnimation.ptr, guidOf(0x5d2f8e5cu, 0x584bu, 0x4dddu, 0xb668973891431459uL)), component, q1))
        Unit
    }
    var configuration: windows.ui.xaml.media.animation.ConnectedAnimationConfiguration?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectedAnimation3_6(query(this@ConnectedAnimation.ptr, guidOf(0x6e3040c6u, 0x430u, 0x59c0u, 0xa80ccceed2e778dduL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.ConnectedAnimationConfiguration(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIConnectedAnimation3_7(query(this@ConnectedAnimation.ptr, guidOf(0x6e3040c6u, 0x430u, 0x59c0u, 0xa80ccceed2e778dduL)), value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3518628cu, 0xf387u, 0x4c25u, 0xac9844e86c3cadf0uL)
    }
}

object ConnectedAnimationComponent {
    const val OffsetX: Int = 0
    const val OffsetY: Int = 1
    const val CrossFade: Int = 2
    const val Scale: Int = 3
}

class ConnectedAnimationConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x218aaeu, 0xcd8cu, 0x5651u, 0x92a0c1db95c03998uL)
    }
}

private fun abiIConnectedAnimationService_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectedAnimationService_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIConnectedAnimationService_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectedAnimationService_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConnectedAnimationService_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIConnectedAnimationService_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIConnectedAnimationServiceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ConnectedAnimationService(ptr: COpaquePointer) : Inspectable(ptr) {
    var defaultDuration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIConnectedAnimationService_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIConnectedAnimationService_7(ptr, byValue(s0, 8L)))
        }
    var defaultEasingFunction: windows.ui.composition.CompositionEasingFunction?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectedAnimationService_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionEasingFunction(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIConnectedAnimationService_9(ptr, value?.ptr))
        }
    fun prepareToAnimate(key: String, source: windows.ui.xaml.UIElement?): windows.ui.xaml.media.animation.ConnectedAnimation? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectedAnimationService_10(ptr, h0, source?.ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.ConnectedAnimation(it) }
    }
    fun getAnimation(key: String): windows.ui.xaml.media.animation.ConnectedAnimation? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIConnectedAnimationService_11(ptr, h0, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.ConnectedAnimation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c6875c9u, 0x19bbu, 0x4d47u, 0xb9aa66c802dcb9ffuL)
        fun getForCurrentView(): windows.ui.xaml.media.animation.ConnectedAnimationService? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIConnectedAnimationServiceStatics_6(factory("Windows.UI.Xaml.Media.Animation.ConnectedAnimationService", guidOf(0xc7078ea5u, 0xd688u, 0x40e8u, 0x8f9096a6279273d2uL)), out.ptr))
            out.value?.let { windows.ui.xaml.media.animation.ConnectedAnimationService(it) }
        }
    
    }
}

private fun abiIContentThemeTransition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentThemeTransition_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIContentThemeTransition_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentThemeTransition_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIContentThemeTransitionStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentThemeTransitionStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContentThemeTransition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.ContentThemeTransition"))
    var horizontalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIContentThemeTransition_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContentThemeTransition_7(ptr, value))
        }
    var verticalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIContentThemeTransition_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIContentThemeTransition_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf66fc5c3u, 0x5915u, 0x437du, 0x8e3badf8e7f0ab57uL)
        val horizontalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentThemeTransitionStatics_6(factory("Windows.UI.Xaml.Media.Animation.ContentThemeTransition", guidOf(0xe8ee385u, 0x9a42u, 0x4459u, 0xafa9337dc41e1587uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val verticalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentThemeTransitionStatics_7(factory("Windows.UI.Xaml.Media.Animation.ContentThemeTransition", guidOf(0xe8ee385u, 0x9a42u, 0x4459u, 0xafa9337dc41e1587uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIContinuumNavigationTransitionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContinuumNavigationTransitionInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContinuumNavigationTransitionInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContinuumNavigationTransitionInfoStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContinuumNavigationTransitionInfoStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContinuumNavigationTransitionInfoStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIContinuumNavigationTransitionInfoStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContinuumNavigationTransitionInfoStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContinuumNavigationTransitionInfoStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIContinuumNavigationTransitionInfoStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContinuumNavigationTransitionInfoStatics_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContinuumNavigationTransitionInfoStatics_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

class ContinuumNavigationTransitionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.ContinuumNavigationTransitionInfo"))
    var exitElement: windows.ui.xaml.UIElement?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContinuumNavigationTransitionInfo_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.UIElement(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIContinuumNavigationTransitionInfo_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4be1dbadu, 0x8ba6u, 0x4004u, 0x84388a9017978543uL)
        val exitElementProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContinuumNavigationTransitionInfoStatics_6(factory("Windows.UI.Xaml.Media.Animation.ContinuumNavigationTransitionInfo", guidOf(0x3e25dd53u, 0xb18fu, 0x4bf1u, 0xb3bc92f516f29903uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isEntranceElementProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContinuumNavigationTransitionInfoStatics_7(factory("Windows.UI.Xaml.Media.Animation.ContinuumNavigationTransitionInfo", guidOf(0x3e25dd53u, 0xb18fu, 0x4bf1u, 0xb3bc92f516f29903uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getIsEntranceElement(element: windows.ui.xaml.UIElement?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIContinuumNavigationTransitionInfoStatics_8(factory("Windows.UI.Xaml.Media.Animation.ContinuumNavigationTransitionInfo", guidOf(0x3e25dd53u, 0xb18fu, 0x4bf1u, 0xb3bc92f516f29903uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setIsEntranceElement(element: windows.ui.xaml.UIElement?, value0: Boolean): Unit = memScoped {
            checkHresult(abiIContinuumNavigationTransitionInfoStatics_9(factory("Windows.UI.Xaml.Media.Animation.ContinuumNavigationTransitionInfo", guidOf(0x3e25dd53u, 0xb18fu, 0x4bf1u, 0xb3bc92f516f29903uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val isExitElementProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContinuumNavigationTransitionInfoStatics_10(factory("Windows.UI.Xaml.Media.Animation.ContinuumNavigationTransitionInfo", guidOf(0x3e25dd53u, 0xb18fu, 0x4bf1u, 0xb3bc92f516f29903uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getIsExitElement(element: windows.ui.xaml.UIElement?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIContinuumNavigationTransitionInfoStatics_11(factory("Windows.UI.Xaml.Media.Animation.ContinuumNavigationTransitionInfo", guidOf(0x3e25dd53u, 0xb18fu, 0x4bf1u, 0xb3bc92f516f29903uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setIsExitElement(element: windows.ui.xaml.UIElement?, value0: Boolean): Unit = memScoped {
            checkHresult(abiIContinuumNavigationTransitionInfoStatics_12(factory("Windows.UI.Xaml.Media.Animation.ContinuumNavigationTransitionInfo", guidOf(0x3e25dd53u, 0xb18fu, 0x4bf1u, 0xb3bc92f516f29903uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        val exitElementContainerProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContinuumNavigationTransitionInfoStatics_13(factory("Windows.UI.Xaml.Media.Animation.ContinuumNavigationTransitionInfo", guidOf(0x3e25dd53u, 0xb18fu, 0x4bf1u, 0xb3bc92f516f29903uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getExitElementContainer(element: windows.ui.xaml.controls.ListViewBase?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIContinuumNavigationTransitionInfoStatics_14(factory("Windows.UI.Xaml.Media.Animation.ContinuumNavigationTransitionInfo", guidOf(0x3e25dd53u, 0xb18fu, 0x4bf1u, 0xb3bc92f516f29903uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setExitElementContainer(element: windows.ui.xaml.controls.ListViewBase?, value0: Boolean): Unit = memScoped {
            checkHresult(abiIContinuumNavigationTransitionInfoStatics_15(factory("Windows.UI.Xaml.Media.Animation.ContinuumNavigationTransitionInfo", guidOf(0x3e25dd53u, 0xb18fu, 0x4bf1u, 0xb3bc92f516f29903uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
    }
}

class CubicEase(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.CubicEase"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b94fc76u, 0xdad7u, 0x4354u, 0xb1a27969fbf6a70duL)
    }
}

class DirectConnectedAnimationConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee5d736fu, 0x5738u, 0x5d86u, 0xb770151948cf365euL)
    }
}

class DiscreteColorKeyFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.DiscreteColorKeyFrame"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x230c08f4u, 0xe062u, 0x4cb1u, 0x8e2a14093d73ed8cuL)
    }
}

class DiscreteDoubleKeyFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.DiscreteDoubleKeyFrame"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5f51f3au, 0xad11u, 0x49ceu, 0x8e1c08fdf1447446uL)
    }
}

class DiscreteObjectKeyFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.DiscreteObjectKeyFrame"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7dcde89u, 0xf12du, 0x4a9cu, 0x8199e7a9ece3a473uL)
    }
}

class DiscretePointKeyFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.DiscretePointKeyFrame"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0a9070du, 0x4c42u, 0x4a90u, 0x983a75f5a83a2fbeuL)
    }
}

val IID_IReference_Double: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)

class IReference_Double(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReference_1_6_31198(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)
    }
}

private fun abiIDoubleAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleAnimation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleAnimation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleAnimation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleAnimation_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleAnimation_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleAnimation_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDoubleAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleAnimationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleAnimationStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleAnimationStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleAnimationStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DoubleAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.DoubleAnimation"))
    var from: windows.ui.xaml.media.animation.IReference_Double?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDoubleAnimation_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IReference_Double(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)) }
            checkHresult(abiIDoubleAnimation_7(ptr, q0))
        }
    var to: windows.ui.xaml.media.animation.IReference_Double?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDoubleAnimation_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IReference_Double(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)) }
            checkHresult(abiIDoubleAnimation_9(ptr, q0))
        }
    var by: windows.ui.xaml.media.animation.IReference_Double?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDoubleAnimation_10(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IReference_Double(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)) }
            checkHresult(abiIDoubleAnimation_11(ptr, q0))
        }
    var easingFunction: windows.ui.xaml.media.animation.EasingFunctionBase?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDoubleAnimation_12(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.EasingFunctionBase(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDoubleAnimation_13(ptr, value?.ptr))
        }
    var enableDependentAnimation: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDoubleAnimation_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDoubleAnimation_15(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e9f3d59u, 0xf07u, 0x4bc9u, 0x977d03763ff8154fuL)
        val fromProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDoubleAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.DoubleAnimation", guidOf(0xe27a935du, 0xf111u, 0x43b7u, 0xb824832b58d7786buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val toProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDoubleAnimationStatics_7(factory("Windows.UI.Xaml.Media.Animation.DoubleAnimation", guidOf(0xe27a935du, 0xf111u, 0x43b7u, 0xb824832b58d7786buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val byProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDoubleAnimationStatics_8(factory("Windows.UI.Xaml.Media.Animation.DoubleAnimation", guidOf(0xe27a935du, 0xf111u, 0x43b7u, 0xb824832b58d7786buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val easingFunctionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDoubleAnimationStatics_9(factory("Windows.UI.Xaml.Media.Animation.DoubleAnimation", guidOf(0xe27a935du, 0xf111u, 0x43b7u, 0xb824832b58d7786buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val enableDependentAnimationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDoubleAnimationStatics_10(factory("Windows.UI.Xaml.Media.Animation.DoubleAnimation", guidOf(0xe27a935du, 0xf111u, 0x43b7u, 0xb824832b58d7786buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIDoubleAnimationUsingKeyFrames_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleAnimationUsingKeyFrames_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleAnimationUsingKeyFrames_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDoubleAnimationUsingKeyFramesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DoubleAnimationUsingKeyFrames(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.DoubleAnimationUsingKeyFrames"))
    val keyFrames: windows.ui.xaml.media.animation.DoubleKeyFrameCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDoubleAnimationUsingKeyFrames_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.DoubleKeyFrameCollection(it) }
    }
    var enableDependentAnimation: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDoubleAnimationUsingKeyFrames_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDoubleAnimationUsingKeyFrames_8(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4fee628fu, 0xbfeeu, 0x4f75u, 0x83c2a93b39488473uL)
        val enableDependentAnimationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDoubleAnimationUsingKeyFramesStatics_6(factory("Windows.UI.Xaml.Media.Animation.DoubleAnimationUsingKeyFrames", guidOf(0x109bf2f6u, 0xc60fu, 0x49aau, 0xabf6f696d492116buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIDoubleKeyFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleKeyFrame_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIDoubleKeyFrame_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleKeyFrame_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDoubleKeyFrameStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDoubleKeyFrameStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DoubleKeyFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    var value: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIDoubleKeyFrame_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDoubleKeyFrame_7(ptr, value))
        }
    var keyTime: windows.ui.xaml.media.animation.KeyTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDoubleKeyFrame_8(ptr, out))
        windows.ui.xaml.media.animation.KeyTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIDoubleKeyFrame_9(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x674456fdu, 0xe81eu, 0x4f4eu, 0xb4ad0acfed9ecd68uL)
        val valueProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDoubleKeyFrameStatics_6(factory("Windows.UI.Xaml.Media.Animation.DoubleKeyFrame", guidOf(0x324641b0u, 0x7d37u, 0x427au, 0xadeb43f38bb61a4duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val keyTimeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDoubleKeyFrameStatics_7(factory("Windows.UI.Xaml.Media.Animation.DoubleKeyFrame", guidOf(0x324641b0u, 0x7d37u, 0x427au, 0xadeb43f38bb61a4duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

val IID_IVectorView_DoubleKeyFrame: CValue<GUID> get() = guidOf(0xc12407b6u, 0x145fu, 0x5420u, 0x9e16d0a20bf13176uL)

class IVectorView_DoubleKeyFrame(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.animation.DoubleKeyFrame?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.media.animation.DoubleKeyFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_31226(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.DoubleKeyFrame(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_31227(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc12407b6u, 0x145fu, 0x5420u, 0x9e16d0a20bf13176uL)
    }
}

val IID_IIterator_DoubleKeyFrame: CValue<GUID> get() = guidOf(0xca007bbdu, 0x84a1u, 0x512fu, 0x977f9bd728e1e73fuL)

class IIterator_DoubleKeyFrame(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.media.animation.DoubleKeyFrame?>(ptr) {
    override val current: windows.ui.xaml.media.animation.DoubleKeyFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_31235(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.DoubleKeyFrame(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_31236(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_31237(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca007bbdu, 0x84a1u, 0x512fu, 0x977f9bd728e1e73fuL)
    }
}

class DoubleKeyFrameCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.animation.DoubleKeyFrame?>(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.DoubleKeyFrameCollection"))
    override operator fun get(index: UInt): windows.ui.xaml.media.animation.DoubleKeyFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_31224(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.DoubleKeyFrame(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_31225(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.media.animation.IVectorView_DoubleKeyFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_31228(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IVectorView_DoubleKeyFrame(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.media.animation.DoubleKeyFrame?): Unit = memScoped {
        checkHresult(abiIVector_1_10_31229(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.media.animation.DoubleKeyFrame?): Unit = memScoped {
        checkHresult(abiIVector_1_11_31230(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_31231(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.media.animation.DoubleKeyFrame?): Unit = memScoped {
        checkHresult(abiIVector_1_13_31232(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_31233(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_31234(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.media.animation.IIterator_DoubleKeyFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_31238(query(this@DoubleKeyFrameCollection.ptr, guidOf(0x5f1676dau, 0xa405u, 0x5b7au, 0xbaf1968de4391fb7uL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IIterator_DoubleKeyFrame(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7cbde22u, 0x86bfu, 0x572fu, 0x8473079d15076c3euL)
    }
}

private fun abiIDragItemThemeAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragItemThemeAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragItemThemeAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DragItemThemeAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.DragItemThemeAnimation"))
    var targetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDragItemThemeAnimation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDragItemThemeAnimation_7(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7d5db5u, 0x7ed6u, 0x4949u, 0xb4e6a78c9f4f978duL)
        val targetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDragItemThemeAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.DragItemThemeAnimation", guidOf(0x6218b9f5u, 0x13au, 0x4fb1u, 0x86fc92bc4e8d0241uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIDragOverThemeAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragOverThemeAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragOverThemeAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragOverThemeAnimation_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIDragOverThemeAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragOverThemeAnimation_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDragOverThemeAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragOverThemeAnimationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragOverThemeAnimationStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DragOverThemeAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.DragOverThemeAnimation"))
    var targetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDragOverThemeAnimation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDragOverThemeAnimation_7(ptr, h0))
        }
    var toOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIDragOverThemeAnimation_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDragOverThemeAnimation_9(ptr, value))
        }
    var direction: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDragOverThemeAnimation_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDragOverThemeAnimation_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72f762f7u, 0x7e51u, 0x4a6bu, 0xb937dc4b4c1c5458uL)
        val targetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDragOverThemeAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.DragOverThemeAnimation", guidOf(0x146ffe57u, 0x3c9du, 0x41d9u, 0xa5ff8d7239516810uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val toOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDragOverThemeAnimationStatics_7(factory("Windows.UI.Xaml.Media.Animation.DragOverThemeAnimation", guidOf(0x146ffe57u, 0x3c9du, 0x41d9u, 0xa5ff8d7239516810uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val directionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDragOverThemeAnimationStatics_8(factory("Windows.UI.Xaml.Media.Animation.DragOverThemeAnimation", guidOf(0x146ffe57u, 0x3c9du, 0x41d9u, 0xa5ff8d7239516810uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

class DrillInNavigationTransitionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.DrillInNavigationTransitionInfo"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b86201au, 0x45d3u, 0x463bu, 0x939ec8595f439bccuL)
    }
}

private fun abiIDrillInThemeAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillInThemeAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillInThemeAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillInThemeAnimation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillInThemeAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillInThemeAnimation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillInThemeAnimation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillInThemeAnimation_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillInThemeAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillInThemeAnimationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillInThemeAnimationStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillInThemeAnimationStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DrillInThemeAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.DrillInThemeAnimation"))
    var entranceTargetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDrillInThemeAnimation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDrillInThemeAnimation_7(ptr, h0))
        }
    var entranceTarget: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDrillInThemeAnimation_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDrillInThemeAnimation_9(ptr, value?.ptr))
        }
    var exitTargetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDrillInThemeAnimation_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDrillInThemeAnimation_11(ptr, h0))
        }
    var exitTarget: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDrillInThemeAnimation_12(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDrillInThemeAnimation_13(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb090b824u, 0xf1d2u, 0x41b8u, 0x87ba78034126594cuL)
        val entranceTargetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDrillInThemeAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.DrillInThemeAnimation", guidOf(0xc61fe488u, 0xa17au, 0x4b11u, 0xb53ba4f1a07d4ba9uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val entranceTargetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDrillInThemeAnimationStatics_7(factory("Windows.UI.Xaml.Media.Animation.DrillInThemeAnimation", guidOf(0xc61fe488u, 0xa17au, 0x4b11u, 0xb53ba4f1a07d4ba9uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val exitTargetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDrillInThemeAnimationStatics_8(factory("Windows.UI.Xaml.Media.Animation.DrillInThemeAnimation", guidOf(0xc61fe488u, 0xa17au, 0x4b11u, 0xb53ba4f1a07d4ba9uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val exitTargetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDrillInThemeAnimationStatics_9(factory("Windows.UI.Xaml.Media.Animation.DrillInThemeAnimation", guidOf(0xc61fe488u, 0xa17au, 0x4b11u, 0xb53ba4f1a07d4ba9uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIDrillOutThemeAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillOutThemeAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillOutThemeAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillOutThemeAnimation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillOutThemeAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillOutThemeAnimation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillOutThemeAnimation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillOutThemeAnimation_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillOutThemeAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillOutThemeAnimationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillOutThemeAnimationStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDrillOutThemeAnimationStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DrillOutThemeAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.DrillOutThemeAnimation"))
    var entranceTargetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDrillOutThemeAnimation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDrillOutThemeAnimation_7(ptr, h0))
        }
    var entranceTarget: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDrillOutThemeAnimation_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDrillOutThemeAnimation_9(ptr, value?.ptr))
        }
    var exitTargetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDrillOutThemeAnimation_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDrillOutThemeAnimation_11(ptr, h0))
        }
    var exitTarget: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDrillOutThemeAnimation_12(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDrillOutThemeAnimation_13(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd890ccdfu, 0x6d3u, 0x4f7eu, 0x8e4a4fb76e256139uL)
        val entranceTargetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDrillOutThemeAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.DrillOutThemeAnimation", guidOf(0xbeb5db9bu, 0x2617u, 0x4888u, 0x80dd72fa7bb6fac3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val entranceTargetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDrillOutThemeAnimationStatics_7(factory("Windows.UI.Xaml.Media.Animation.DrillOutThemeAnimation", guidOf(0xbeb5db9bu, 0x2617u, 0x4888u, 0x80dd72fa7bb6fac3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val exitTargetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDrillOutThemeAnimationStatics_8(factory("Windows.UI.Xaml.Media.Animation.DrillOutThemeAnimation", guidOf(0xbeb5db9bu, 0x2617u, 0x4888u, 0x80dd72fa7bb6fac3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val exitTargetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDrillOutThemeAnimationStatics_9(factory("Windows.UI.Xaml.Media.Animation.DrillOutThemeAnimation", guidOf(0xbeb5db9bu, 0x2617u, 0x4888u, 0x80dd72fa7bb6fac3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIDropTargetItemThemeAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDropTargetItemThemeAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDropTargetItemThemeAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DropTargetItemThemeAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.DropTargetItemThemeAnimation"))
    var targetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDropTargetItemThemeAnimation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIDropTargetItemThemeAnimation_7(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1881c968u, 0x1824u, 0x462bu, 0x87e8c357212b977buL)
        val targetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDropTargetItemThemeAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.DropTargetItemThemeAnimation", guidOf(0xae80f486u, 0x2e56u, 0x4513u, 0xbf18d77470164ae5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIEasingColorKeyFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasingColorKeyFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasingColorKeyFrameStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EasingColorKeyFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.EasingColorKeyFrame"))
    var easingFunction: windows.ui.xaml.media.animation.EasingFunctionBase?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEasingColorKeyFrame_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.EasingFunctionBase(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIEasingColorKeyFrame_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc733d630u, 0xf4b9u, 0x4934u, 0x9bdd27ac5ed1cfd8uL)
        val easingFunctionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEasingColorKeyFrameStatics_6(factory("Windows.UI.Xaml.Media.Animation.EasingColorKeyFrame", guidOf(0x6f3837fcu, 0x8e3du, 0x4522u, 0x9b0f003db8609851uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIEasingDoubleKeyFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasingDoubleKeyFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasingDoubleKeyFrameStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EasingDoubleKeyFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.EasingDoubleKeyFrame"))
    var easingFunction: windows.ui.xaml.media.animation.EasingFunctionBase?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEasingDoubleKeyFrame_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.EasingFunctionBase(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIEasingDoubleKeyFrame_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x965adb8du, 0x9a54u, 0x4108u, 0xb4ffb5a5212cb338uL)
        val easingFunctionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEasingDoubleKeyFrameStatics_6(factory("Windows.UI.Xaml.Media.Animation.EasingDoubleKeyFrame", guidOf(0xc8d3d845u, 0xdbaeu, 0x4e5bu, 0x8b84d9537398e5b1uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIEasingFunctionBase_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasingFunctionBase_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEasingFunctionBase_8(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIEasingFunctionBaseStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EasingFunctionBase(ptr: COpaquePointer) : Inspectable(ptr) {
    var easingMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEasingFunctionBase_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEasingFunctionBase_7(ptr, value))
        }
    fun ease(normalizedTime: Double): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIEasingFunctionBase_8(ptr, normalizedTime, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc108383fu, 0x2c02u, 0x4151u, 0x8ecd68ddaa3f0d9buL)
        val easingModeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEasingFunctionBaseStatics_6(factory("Windows.UI.Xaml.Media.Animation.EasingFunctionBase", guidOf(0x2a5031aau, 0x2c50u, 0x4a1du, 0xbb04d75e07b71548uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

object EasingMode {
    const val EaseOut: Int = 0
    const val EaseIn: Int = 1
    const val EaseInOut: Int = 2
}

private fun abiIEasingPointKeyFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasingPointKeyFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEasingPointKeyFrameStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EasingPointKeyFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.EasingPointKeyFrame"))
    var easingFunction: windows.ui.xaml.media.animation.EasingFunctionBase?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEasingPointKeyFrame_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.EasingFunctionBase(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIEasingPointKeyFrame_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3c91380u, 0x6868u, 0x4225u, 0xa70b3981cc0b2947uL)
        val easingFunctionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEasingPointKeyFrameStatics_6(factory("Windows.UI.Xaml.Media.Animation.EasingPointKeyFrame", guidOf(0xe22dbfc4u, 0x80cu, 0x402cu, 0xa6b5f48d0a98116buL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIEdgeUIThemeTransition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEdgeUIThemeTransition_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIEdgeUIThemeTransitionStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EdgeUIThemeTransition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.EdgeUIThemeTransition"))
    var edge: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEdgeUIThemeTransition_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEdgeUIThemeTransition_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c86c19bu, 0x49d7u, 0x19ecu, 0xcf1983a73c6de75euL)
        val edgeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEdgeUIThemeTransitionStatics_6(factory("Windows.UI.Xaml.Media.Animation.EdgeUIThemeTransition", guidOf(0x16a2b13bu, 0x4705u, 0x302bu, 0x27c62aac92f645acuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIElasticEase_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIElasticEase_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIElasticEase_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIElasticEase_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIElasticEaseStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIElasticEaseStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ElasticEase(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.ElasticEase"))
    var oscillations: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIElasticEase_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIElasticEase_7(ptr, value))
        }
    var springiness: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIElasticEase_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIElasticEase_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef5ba58cu, 0xb0b6u, 0x4a6cu, 0x9ca8fb4233f12459uL)
        val oscillationsProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIElasticEaseStatics_6(factory("Windows.UI.Xaml.Media.Animation.ElasticEase", guidOf(0xa9f566ecu, 0xfe9cu, 0x4b2bu, 0x8e52bb785d562185uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val springinessProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIElasticEaseStatics_7(factory("Windows.UI.Xaml.Media.Animation.ElasticEase", guidOf(0xa9f566ecu, 0xfe9cu, 0x4b2bu, 0x8e52bb785d562185uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIEntranceNavigationTransitionInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEntranceNavigationTransitionInfoStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEntranceNavigationTransitionInfoStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

class EntranceNavigationTransitionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.EntranceNavigationTransitionInfo"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x720a256bu, 0x1c8au, 0x41eeu, 0x82ec8a87c0cf47dauL)
        val isTargetElementProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEntranceNavigationTransitionInfoStatics_6(factory("Windows.UI.Xaml.Media.Animation.EntranceNavigationTransitionInfo", guidOf(0xf948c27au, 0x40c9u, 0x469fu, 0x8f33bf45c8811f21uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getIsTargetElement(element: windows.ui.xaml.UIElement?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIEntranceNavigationTransitionInfoStatics_7(factory("Windows.UI.Xaml.Media.Animation.EntranceNavigationTransitionInfo", guidOf(0xf948c27au, 0x40c9u, 0x469fu, 0x8f33bf45c8811f21uL)), element?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun setIsTargetElement(element: windows.ui.xaml.UIElement?, value0: Boolean): Unit = memScoped {
            checkHresult(abiIEntranceNavigationTransitionInfoStatics_8(factory("Windows.UI.Xaml.Media.Animation.EntranceNavigationTransitionInfo", guidOf(0xf948c27au, 0x40c9u, 0x469fu, 0x8f33bf45c8811f21uL)), element?.ptr, (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
    }
}

private fun abiIEntranceThemeTransition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEntranceThemeTransition_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIEntranceThemeTransition_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEntranceThemeTransition_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIEntranceThemeTransition_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEntranceThemeTransition_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEntranceThemeTransitionStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEntranceThemeTransitionStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEntranceThemeTransitionStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EntranceThemeTransition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.EntranceThemeTransition"))
    var fromHorizontalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIEntranceThemeTransition_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEntranceThemeTransition_7(ptr, value))
        }
    var fromVerticalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIEntranceThemeTransition_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEntranceThemeTransition_9(ptr, value))
        }
    var isStaggeringEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIEntranceThemeTransition_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIEntranceThemeTransition_11(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7698c09u, 0xa8e3u, 0x419au, 0xa01d7410a0ae8ec8uL)
        val fromHorizontalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEntranceThemeTransitionStatics_6(factory("Windows.UI.Xaml.Media.Animation.EntranceThemeTransition", guidOf(0x37cc0577u, 0xff98u, 0x4aedu, 0xb86e5ec23702f877uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val fromVerticalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEntranceThemeTransitionStatics_7(factory("Windows.UI.Xaml.Media.Animation.EntranceThemeTransition", guidOf(0x37cc0577u, 0xff98u, 0x4aedu, 0xb86e5ec23702f877uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val isStaggeringEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIEntranceThemeTransitionStatics_8(factory("Windows.UI.Xaml.Media.Animation.EntranceThemeTransition", guidOf(0x37cc0577u, 0xff98u, 0x4aedu, 0xb86e5ec23702f877uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIExponentialEase_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExponentialEase_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIExponentialEaseStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ExponentialEase(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.ExponentialEase"))
    var exponent: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIExponentialEase_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIExponentialEase_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cb9e41du, 0xf0bbu, 0x4bcau, 0x9da59ba3a11734c4uL)
        val exponentProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIExponentialEaseStatics_6(factory("Windows.UI.Xaml.Media.Animation.ExponentialEase", guidOf(0xf37ee7e3u, 0xa761u, 0x4352u, 0x9ad670794567581auL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIFadeInThemeAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFadeInThemeAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFadeInThemeAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FadeInThemeAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.FadeInThemeAnimation"))
    var targetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFadeInThemeAnimation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIFadeInThemeAnimation_7(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d4bc8f5u, 0xa918u, 0x4477u, 0x8078554c68812ab8uL)
        val targetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFadeInThemeAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.FadeInThemeAnimation", guidOf(0x7f0117e1u, 0xbea9u, 0x4923u, 0xb23a0ddf4d7b8737uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIFadeOutThemeAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFadeOutThemeAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFadeOutThemeAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FadeOutThemeAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.FadeOutThemeAnimation"))
    var targetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFadeOutThemeAnimation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIFadeOutThemeAnimation_7(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89276ba9u, 0xffd4u, 0x45b6u, 0x9b9aced48951e712uL)
        val targetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFadeOutThemeAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.FadeOutThemeAnimation", guidOf(0xfe17a81au, 0x4168u, 0x4f68u, 0xa28ce5dd98cf680fuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

object FillBehavior {
    const val HoldEnd: Int = 0
    const val Stop: Int = 1
}

private fun abiIGravityConnectedAnimationConfiguration2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGravityConnectedAnimationConfiguration2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class GravityConnectedAnimationConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    var isShadowEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGravityConnectedAnimationConfiguration2_6(query(this@GravityConnectedAnimationConfiguration.ptr, guidOf(0x62333addu, 0xaed4u, 0x5fedu, 0x95ffd128acce8be4uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGravityConnectedAnimationConfiguration2_7(query(this@GravityConnectedAnimationConfiguration.ptr, guidOf(0x62333addu, 0xaed4u, 0x5fedu, 0x95ffd128acce8be4uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc751a4b7u, 0x459u, 0x5142u, 0xb891aeaac1d41822uL)
    }
}

private fun abiIKeySpline_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeySpline_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIKeySpline_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeySpline_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class KeySpline(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.KeySpline"))
    var controlPoint1: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIKeySpline_6(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIKeySpline_7(ptr, byValue(s0, 8L)))
        }
    var controlPoint2: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIKeySpline_8(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIKeySpline_9(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77a163bbu, 0xd5cau, 0x4a32u, 0xba0b7dff988e58a0uL)
    }
}

private fun abiIKeyTimeHelperStatics_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class KeyTimeHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3643e480u, 0x4823u, 0x466au, 0xabe55e79c8ed77eduL)
        fun fromTimeSpan(timeSpan: windows.foundation.TimeSpan): windows.ui.xaml.media.animation.KeyTime = memScoped {
            val s0 = allocArray<LongVar>(1)
            timeSpan.write(s0)
            val out = allocArray<LongVar>(1)
            checkHresult(abiIKeyTimeHelperStatics_6(factory("Windows.UI.Xaml.Media.Animation.KeyTimeHelper", guidOf(0x7fa2612cu, 0x22a9u, 0x45e9u, 0x9af7c7416efff7a5uL)), byValue(s0, 8L), out))
            windows.ui.xaml.media.animation.KeyTime.read(out)
        }
    
    }
}

class LinearColorKeyFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.LinearColorKeyFrame"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66fdb6efu, 0xac81u, 0x4611u, 0xb1d261f545983f03uL)
    }
}

class LinearDoubleKeyFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.LinearDoubleKeyFrame"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8efdf265u, 0x9a7bu, 0x431du, 0x8f0c14c56b5ea4d9uL)
    }
}

class LinearPointKeyFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.LinearPointKeyFrame"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7c9b8efu, 0xaf24u, 0x49eeu, 0x84f1a86600a4e319uL)
    }
}

private fun abiINavigationThemeTransition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINavigationThemeTransition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINavigationThemeTransitionStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NavigationThemeTransition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.NavigationThemeTransition"))
    var defaultNavigationTransitionInfo: windows.ui.xaml.media.animation.NavigationTransitionInfo?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINavigationThemeTransition_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.NavigationTransitionInfo(it) }
    }
        set(value) = memScoped {
            checkHresult(abiINavigationThemeTransition_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8833848cu, 0x4eb7u, 0x41f2u, 0x87999eef0a213b73uL)
        val defaultNavigationTransitionInfoProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiINavigationThemeTransitionStatics_6(factory("Windows.UI.Xaml.Media.Animation.NavigationThemeTransition", guidOf(0xea2f06e0u, 0x5e60u, 0x4f8eu, 0xbcaf431487a294abuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiINavigationTransitionInfoOverrides_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINavigationTransitionInfoOverrides_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NavigationTransitionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getNavigationStateCore(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINavigationTransitionInfoOverrides_6(query(this@NavigationTransitionInfo.ptr, guidOf(0xd9517e6au, 0xa9d0u, 0x4bf7u, 0x9db04633a69daff2uL)), out.ptr))
        takeHstring(out.value)
    }
    fun setNavigationStateCore(navigationState: String): Unit = memScoped {
        val h0 = hstringOf(navigationState)
        checkHresult(abiINavigationTransitionInfoOverrides_7(query(this@NavigationTransitionInfo.ptr, guidOf(0xd9517e6au, 0xa9d0u, 0x4bf7u, 0x9db04633a69daff2uL)), h0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9b05091u, 0xae4au, 0x4372u, 0x862521b7a8b98ca4uL)
    }
}

private fun abiIObjectAnimationUsingKeyFrames_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIObjectAnimationUsingKeyFrames_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIObjectAnimationUsingKeyFrames_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIObjectAnimationUsingKeyFramesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ObjectAnimationUsingKeyFrames(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.ObjectAnimationUsingKeyFrames"))
    val keyFrames: windows.ui.xaml.media.animation.ObjectKeyFrameCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIObjectAnimationUsingKeyFrames_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.ObjectKeyFrameCollection(it) }
    }
    var enableDependentAnimation: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIObjectAnimationUsingKeyFrames_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIObjectAnimationUsingKeyFrames_8(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x334a2d92u, 0xb74au, 0x4c64u, 0xb9a658bcfa314f22uL)
        val enableDependentAnimationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIObjectAnimationUsingKeyFramesStatics_6(factory("Windows.UI.Xaml.Media.Animation.ObjectAnimationUsingKeyFrames", guidOf(0xeb736182u, 0x6af1u, 0x49a3u, 0x97b6783ed97400feuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIObjectKeyFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIObjectKeyFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIObjectKeyFrame_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIObjectKeyFrame_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIObjectKeyFrameStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIObjectKeyFrameStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ObjectKeyFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    var value: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIObjectKeyFrame_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIObjectKeyFrame_7(ptr, value?.ptr))
        }
    var keyTime: windows.ui.xaml.media.animation.KeyTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIObjectKeyFrame_8(ptr, out))
        windows.ui.xaml.media.animation.KeyTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIObjectKeyFrame_9(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9852a851u, 0x8593u, 0x48eeu, 0xa6a4d5d4720f029auL)
        val valueProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIObjectKeyFrameStatics_6(factory("Windows.UI.Xaml.Media.Animation.ObjectKeyFrame", guidOf(0x2cd6ab00u, 0x5319u, 0x4286u, 0x8eed4e755ea0cf9cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val keyTimeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIObjectKeyFrameStatics_7(factory("Windows.UI.Xaml.Media.Animation.ObjectKeyFrame", guidOf(0x2cd6ab00u, 0x5319u, 0x4286u, 0x8eed4e755ea0cf9cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

val IID_IVectorView_ObjectKeyFrame: CValue<GUID> get() = guidOf(0x19130523u, 0x862u, 0x5631u, 0xbc2e097614b38b6duL)

class IVectorView_ObjectKeyFrame(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.animation.ObjectKeyFrame?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.media.animation.ObjectKeyFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_31226(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.ObjectKeyFrame(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_31227(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19130523u, 0x862u, 0x5631u, 0xbc2e097614b38b6duL)
    }
}

val IID_IIterator_ObjectKeyFrame: CValue<GUID> get() = guidOf(0x69c69834u, 0x8951u, 0x54a7u, 0xa2ca922bacf9fc70uL)

class IIterator_ObjectKeyFrame(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.media.animation.ObjectKeyFrame?>(ptr) {
    override val current: windows.ui.xaml.media.animation.ObjectKeyFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_31235(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.ObjectKeyFrame(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_31236(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_31237(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69c69834u, 0x8951u, 0x54a7u, 0xa2ca922bacf9fc70uL)
    }
}

class ObjectKeyFrameCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.animation.ObjectKeyFrame?>(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.ObjectKeyFrameCollection"))
    override operator fun get(index: UInt): windows.ui.xaml.media.animation.ObjectKeyFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_31224(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.ObjectKeyFrame(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_31225(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.media.animation.IVectorView_ObjectKeyFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_31228(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IVectorView_ObjectKeyFrame(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.media.animation.ObjectKeyFrame?): Unit = memScoped {
        checkHresult(abiIVector_1_10_31229(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.media.animation.ObjectKeyFrame?): Unit = memScoped {
        checkHresult(abiIVector_1_11_31230(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_31231(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.media.animation.ObjectKeyFrame?): Unit = memScoped {
        checkHresult(abiIVector_1_13_31232(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_31233(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_31234(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.media.animation.IIterator_ObjectKeyFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_31238(query(this@ObjectKeyFrameCollection.ptr, guidOf(0x9084a8e1u, 0x8f4du, 0x5de3u, 0xb1c6e5f05724caeduL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IIterator_ObjectKeyFrame(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f733d3fu, 0x72a6u, 0x5303u, 0x97272b03eae7dd4cuL)
    }
}

private fun abiIPaneThemeTransition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPaneThemeTransition_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPaneThemeTransitionStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PaneThemeTransition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.PaneThemeTransition"))
    var edge: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPaneThemeTransition_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPaneThemeTransition_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4708eb8eu, 0x4bfcu, 0xee46u, 0xd4f9708def3fbb2buL)
        val edgeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPaneThemeTransitionStatics_6(factory("Windows.UI.Xaml.Media.Animation.PaneThemeTransition", guidOf(0x316b382fu, 0x4be4u, 0x1797u, 0xb45ccd900bbe0caauL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

val IID_IReference_Point: CValue<GUID> get() = guidOf(0x84f14c22u, 0xa00au, 0x5272u, 0x8d3d82112e66df00uL)

class IReference_Point(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_31198(ptr, out))
        windows.foundation.Point.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84f14c22u, 0xa00au, 0x5272u, 0x8d3d82112e66df00uL)
    }
}

private fun abiIPointAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointAnimation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointAnimation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointAnimation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointAnimation_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointAnimation_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointAnimation_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPointAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointAnimationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointAnimationStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointAnimationStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointAnimationStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PointAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.PointAnimation"))
    var from: windows.ui.xaml.media.animation.IReference_Point?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPointAnimation_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IReference_Point(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x84f14c22u, 0xa00au, 0x5272u, 0x8d3d82112e66df00uL)) }
            checkHresult(abiIPointAnimation_7(ptr, q0))
        }
    var to: windows.ui.xaml.media.animation.IReference_Point?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPointAnimation_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IReference_Point(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x84f14c22u, 0xa00au, 0x5272u, 0x8d3d82112e66df00uL)) }
            checkHresult(abiIPointAnimation_9(ptr, q0))
        }
    var by: windows.ui.xaml.media.animation.IReference_Point?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPointAnimation_10(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IReference_Point(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x84f14c22u, 0xa00au, 0x5272u, 0x8d3d82112e66df00uL)) }
            checkHresult(abiIPointAnimation_11(ptr, q0))
        }
    var easingFunction: windows.ui.xaml.media.animation.EasingFunctionBase?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPointAnimation_12(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.EasingFunctionBase(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPointAnimation_13(ptr, value?.ptr))
        }
    var enableDependentAnimation: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointAnimation_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPointAnimation_15(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30f04312u, 0x7726u, 0x4f88u, 0xb8e22fa54518963buL)
        val fromProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPointAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.PointAnimation", guidOf(0x2f99b356u, 0xe737u, 0x408bu, 0xa0fd327826d32255uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val toProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPointAnimationStatics_7(factory("Windows.UI.Xaml.Media.Animation.PointAnimation", guidOf(0x2f99b356u, 0xe737u, 0x408bu, 0xa0fd327826d32255uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val byProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPointAnimationStatics_8(factory("Windows.UI.Xaml.Media.Animation.PointAnimation", guidOf(0x2f99b356u, 0xe737u, 0x408bu, 0xa0fd327826d32255uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val easingFunctionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPointAnimationStatics_9(factory("Windows.UI.Xaml.Media.Animation.PointAnimation", guidOf(0x2f99b356u, 0xe737u, 0x408bu, 0xa0fd327826d32255uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val enableDependentAnimationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPointAnimationStatics_10(factory("Windows.UI.Xaml.Media.Animation.PointAnimation", guidOf(0x2f99b356u, 0xe737u, 0x408bu, 0xa0fd327826d32255uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIPointAnimationUsingKeyFrames_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointAnimationUsingKeyFrames_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointAnimationUsingKeyFrames_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPointAnimationUsingKeyFramesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PointAnimationUsingKeyFrames(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.PointAnimationUsingKeyFrames"))
    val keyFrames: windows.ui.xaml.media.animation.PointKeyFrameCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPointAnimationUsingKeyFrames_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.PointKeyFrameCollection(it) }
    }
    var enableDependentAnimation: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPointAnimationUsingKeyFrames_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPointAnimationUsingKeyFrames_8(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b944f72u, 0x446au, 0x41d0u, 0xa12941a620f4595duL)
        val enableDependentAnimationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPointAnimationUsingKeyFramesStatics_6(factory("Windows.UI.Xaml.Media.Animation.PointAnimationUsingKeyFrames", guidOf(0x5f454c87u, 0x2390u, 0x46eau, 0xbaa7762f4bc30d04uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIPointKeyFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointKeyFrame_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPointKeyFrame_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointKeyFrame_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPointKeyFrameStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointKeyFrameStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PointKeyFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    var value: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPointKeyFrame_6(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIPointKeyFrame_7(ptr, byValue(s0, 8L)))
        }
    var keyTime: windows.ui.xaml.media.animation.KeyTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPointKeyFrame_8(ptr, out))
        windows.ui.xaml.media.animation.KeyTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIPointKeyFrame_9(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcc88d01u, 0x7f82u, 0x4daeu, 0x80267b7e086878b3uL)
        val valueProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPointKeyFrameStatics_6(factory("Windows.UI.Xaml.Media.Animation.PointKeyFrame", guidOf(0x95cf1b27u, 0x7965u, 0x4becu, 0xb9fbfbe94b65518euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val keyTimeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPointKeyFrameStatics_7(factory("Windows.UI.Xaml.Media.Animation.PointKeyFrame", guidOf(0x95cf1b27u, 0x7965u, 0x4becu, 0xb9fbfbe94b65518euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

val IID_IVectorView_PointKeyFrame: CValue<GUID> get() = guidOf(0xb366e321u, 0xdf42u, 0x500bu, 0x8ada99854f6406ffuL)

class IVectorView_PointKeyFrame(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.animation.PointKeyFrame?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.media.animation.PointKeyFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_31226(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.PointKeyFrame(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_31227(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb366e321u, 0xdf42u, 0x500bu, 0x8ada99854f6406ffuL)
    }
}

val IID_IIterator_PointKeyFrame: CValue<GUID> get() = guidOf(0xe55a65adu, 0xe742u, 0x5f78u, 0x876b64d1681fc9e2uL)

class IIterator_PointKeyFrame(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.media.animation.PointKeyFrame?>(ptr) {
    override val current: windows.ui.xaml.media.animation.PointKeyFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_31235(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.PointKeyFrame(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_31236(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_31237(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe55a65adu, 0xe742u, 0x5f78u, 0x876b64d1681fc9e2uL)
    }
}

class PointKeyFrameCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.animation.PointKeyFrame?>(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.PointKeyFrameCollection"))
    override operator fun get(index: UInt): windows.ui.xaml.media.animation.PointKeyFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_31224(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.PointKeyFrame(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_31225(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.media.animation.IVectorView_PointKeyFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_31228(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IVectorView_PointKeyFrame(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.media.animation.PointKeyFrame?): Unit = memScoped {
        checkHresult(abiIVector_1_10_31229(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.media.animation.PointKeyFrame?): Unit = memScoped {
        checkHresult(abiIVector_1_11_31230(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_31231(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.media.animation.PointKeyFrame?): Unit = memScoped {
        checkHresult(abiIVector_1_13_31232(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_31233(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_31234(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.media.animation.IIterator_PointKeyFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_31238(query(this@PointKeyFrameCollection.ptr, guidOf(0xb8de4dc9u, 0x8c69u, 0x55f3u, 0xaf58040f1319649cuL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IIterator_PointKeyFrame(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb17e26deu, 0x9cd7u, 0x5456u, 0xbee049882a87f945uL)
    }
}

private fun abiIPointerDownThemeAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerDownThemeAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerDownThemeAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PointerDownThemeAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.PointerDownThemeAnimation"))
    var targetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPointerDownThemeAnimation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPointerDownThemeAnimation_7(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb58e714eu, 0xc49du, 0x4788u, 0xa2330ae85d99dd5auL)
        val targetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPointerDownThemeAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.PointerDownThemeAnimation", guidOf(0x63a7cb7bu, 0x6d46u, 0x4494u, 0xb94ae72f3b492a61uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIPointerUpThemeAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerUpThemeAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerUpThemeAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PointerUpThemeAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.PointerUpThemeAnimation"))
    var targetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPointerUpThemeAnimation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPointerUpThemeAnimation_7(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9e9d07du, 0x6340u, 0x4828u, 0xad12690694b9910buL)
        val targetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPointerUpThemeAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.PointerUpThemeAnimation", guidOf(0x7c618f9cu, 0x7992u, 0x4139u, 0x8bfc0883b9727a7euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIPopInThemeAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopInThemeAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopInThemeAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopInThemeAnimation_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPopInThemeAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopInThemeAnimation_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPopInThemeAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopInThemeAnimationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopInThemeAnimationStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PopInThemeAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.PopInThemeAnimation"))
    var targetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPopInThemeAnimation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPopInThemeAnimation_7(ptr, h0))
        }
    var fromHorizontalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPopInThemeAnimation_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPopInThemeAnimation_9(ptr, value))
        }
    var fromVerticalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPopInThemeAnimation_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPopInThemeAnimation_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x196938c1u, 0x1c07u, 0x4c28u, 0x8847f9f055b32855uL)
        val targetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopInThemeAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.PopInThemeAnimation", guidOf(0xefaa99d3u, 0x218au, 0x4701u, 0x977ff1bfae8ba649uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val fromHorizontalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopInThemeAnimationStatics_7(factory("Windows.UI.Xaml.Media.Animation.PopInThemeAnimation", guidOf(0xefaa99d3u, 0x218au, 0x4701u, 0x977ff1bfae8ba649uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val fromVerticalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopInThemeAnimationStatics_8(factory("Windows.UI.Xaml.Media.Animation.PopInThemeAnimation", guidOf(0xefaa99d3u, 0x218au, 0x4701u, 0x977ff1bfae8ba649uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIPopOutThemeAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopOutThemeAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopOutThemeAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PopOutThemeAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.PopOutThemeAnimation"))
    var targetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPopOutThemeAnimation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPopOutThemeAnimation_7(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4786ab49u, 0xe48u, 0x4e81u, 0xa2e5cc5aa19e48d3uL)
        val targetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopOutThemeAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.PopOutThemeAnimation", guidOf(0x1d492c09u, 0x3c1u, 0x4490u, 0x99dc909feab357fbuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIPopupThemeTransition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopupThemeTransition_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPopupThemeTransition_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopupThemeTransition_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPopupThemeTransitionStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPopupThemeTransitionStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PopupThemeTransition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.PopupThemeTransition"))
    var fromHorizontalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPopupThemeTransition_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPopupThemeTransition_7(ptr, value))
        }
    var fromVerticalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPopupThemeTransition_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPopupThemeTransition_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47843552u, 0x4283u, 0x545eu, 0xc791268dca22ce4buL)
        val fromHorizontalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopupThemeTransitionStatics_6(factory("Windows.UI.Xaml.Media.Animation.PopupThemeTransition", guidOf(0xe5a1640eu, 0x490du, 0x1505u, 0x9f6b8fafc044dec5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val fromVerticalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPopupThemeTransitionStatics_7(factory("Windows.UI.Xaml.Media.Animation.PopupThemeTransition", guidOf(0xe5a1640eu, 0x490du, 0x1505u, 0x9f6b8fafc044dec5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIPowerEase_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPowerEase_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPowerEaseStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PowerEase(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.PowerEase"))
    var power: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPowerEase_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPowerEase_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69c80579u, 0xeedfu, 0x405bu, 0x8680d9606880c937uL)
        val powerProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPowerEaseStatics_6(factory("Windows.UI.Xaml.Media.Animation.PowerEase", guidOf(0xa5955103u, 0x91a2u, 0x460cu, 0x9c41d28f6a939bdauL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

class QuadraticEase(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.QuadraticEase"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1510e91u, 0xef6du, 0x44f0u, 0x803d68d16de0ddfcuL)
    }
}

class QuarticEase(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.QuarticEase"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8698814u, 0xfe42u, 0x4a05u, 0xb5b8081f41157815uL)
    }
}

class QuinticEase(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.QuinticEase"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92ee793bu, 0x3c49u, 0x4108u, 0xaa11ab786603da21uL)
    }
}

class ReorderThemeTransition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.ReorderThemeTransition"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2065c6cu, 0xd052u, 0x4ad1u, 0x8362b71b36df7497uL)
    }
}

data class RepeatBehavior(val count: Double, val duration: windows.foundation.TimeSpan, val type: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<DoubleVar>(memory, 0L).value = count
        duration.write(shifted(memory, 8L))
        fieldAt<IntVar>(memory, 16L).value = type
    }

    companion object {
        fun read(memory: COpaquePointer): RepeatBehavior = RepeatBehavior(fieldAt<DoubleVar>(memory, 0L).value, windows.foundation.TimeSpan.read(shifted(memory, 8L)), fieldAt<IntVar>(memory, 16L).value)
    }
}

private fun abiIRepeatBehaviorHelperStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRepeatBehaviorHelperStatics_7(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRepeatBehaviorHelperStatics_8(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRepeatBehaviorHelperStatics_9(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRepeatBehaviorHelperStatics_10(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRepeatBehaviorHelperStatics_11(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class RepeatBehaviorHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6863ab72u, 0x4997u, 0x47f9u, 0x87ad37efb75993eauL)
        val forever: windows.ui.xaml.media.animation.RepeatBehavior get() = memScoped {
            val out = allocArray<LongVar>(3)
            checkHresult(abiIRepeatBehaviorHelperStatics_6(factory("Windows.UI.Xaml.Media.Animation.RepeatBehaviorHelper", guidOf(0x7a795033u, 0x79f3u, 0x4dd9u, 0xb2679cf50fb51f84uL)), out))
            windows.ui.xaml.media.animation.RepeatBehavior.read(out)
        }
    
        fun fromCount(count: Double): windows.ui.xaml.media.animation.RepeatBehavior = memScoped {
            val out = allocArray<LongVar>(3)
            checkHresult(abiIRepeatBehaviorHelperStatics_7(factory("Windows.UI.Xaml.Media.Animation.RepeatBehaviorHelper", guidOf(0x7a795033u, 0x79f3u, 0x4dd9u, 0xb2679cf50fb51f84uL)), count, out))
            windows.ui.xaml.media.animation.RepeatBehavior.read(out)
        }
    
        fun fromDuration(duration: windows.foundation.TimeSpan): windows.ui.xaml.media.animation.RepeatBehavior = memScoped {
            val s0 = allocArray<LongVar>(1)
            duration.write(s0)
            val out = allocArray<LongVar>(3)
            checkHresult(abiIRepeatBehaviorHelperStatics_8(factory("Windows.UI.Xaml.Media.Animation.RepeatBehaviorHelper", guidOf(0x7a795033u, 0x79f3u, 0x4dd9u, 0xb2679cf50fb51f84uL)), byValue(s0, 8L), out))
            windows.ui.xaml.media.animation.RepeatBehavior.read(out)
        }
    
        fun getHasCount(target: windows.ui.xaml.media.animation.RepeatBehavior): Boolean = memScoped {
            val s0 = allocArray<LongVar>(3)
            target.write(s0)
            val out = alloc<UByteVar>()
            checkHresult(abiIRepeatBehaviorHelperStatics_9(factory("Windows.UI.Xaml.Media.Animation.RepeatBehaviorHelper", guidOf(0x7a795033u, 0x79f3u, 0x4dd9u, 0xb2679cf50fb51f84uL)), byValue(s0, 24L), out.ptr))
            out.value.toInt() != 0
        }
    
        fun getHasDuration(target: windows.ui.xaml.media.animation.RepeatBehavior): Boolean = memScoped {
            val s0 = allocArray<LongVar>(3)
            target.write(s0)
            val out = alloc<UByteVar>()
            checkHresult(abiIRepeatBehaviorHelperStatics_10(factory("Windows.UI.Xaml.Media.Animation.RepeatBehaviorHelper", guidOf(0x7a795033u, 0x79f3u, 0x4dd9u, 0xb2679cf50fb51f84uL)), byValue(s0, 24L), out.ptr))
            out.value.toInt() != 0
        }
    
        fun equals(target: windows.ui.xaml.media.animation.RepeatBehavior, value0: windows.ui.xaml.media.animation.RepeatBehavior): Boolean = memScoped {
            val s0 = allocArray<LongVar>(3)
            target.write(s0)
            val s1 = allocArray<LongVar>(3)
            value0.write(s1)
            val out = alloc<UByteVar>()
            checkHresult(abiIRepeatBehaviorHelperStatics_11(factory("Windows.UI.Xaml.Media.Animation.RepeatBehaviorHelper", guidOf(0x7a795033u, 0x79f3u, 0x4dd9u, 0xb2679cf50fb51f84uL)), byValue(s0, 24L), byValue(s1, 24L), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

object RepeatBehaviorType {
    const val Count: Int = 0
    const val Duration: Int = 1
    const val Forever: Int = 2
}

private fun abiIRepositionThemeAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRepositionThemeAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRepositionThemeAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRepositionThemeAnimation_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIRepositionThemeAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRepositionThemeAnimation_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIRepositionThemeAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRepositionThemeAnimationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRepositionThemeAnimationStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RepositionThemeAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.RepositionThemeAnimation"))
    var targetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRepositionThemeAnimation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIRepositionThemeAnimation_7(ptr, h0))
        }
    var fromHorizontalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRepositionThemeAnimation_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRepositionThemeAnimation_9(ptr, value))
        }
    var fromVerticalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRepositionThemeAnimation_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRepositionThemeAnimation_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xecda24e8u, 0x8945u, 0x4949u, 0xa1bf62109965a7e9uL)
        val targetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRepositionThemeAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.RepositionThemeAnimation", guidOf(0x4d92b1b1u, 0x860bu, 0x4bf9u, 0xa59d1eb1ccbe8fe0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val fromHorizontalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRepositionThemeAnimationStatics_7(factory("Windows.UI.Xaml.Media.Animation.RepositionThemeAnimation", guidOf(0x4d92b1b1u, 0x860bu, 0x4bf9u, 0xa59d1eb1ccbe8fe0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val fromVerticalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRepositionThemeAnimationStatics_8(factory("Windows.UI.Xaml.Media.Animation.RepositionThemeAnimation", guidOf(0x4d92b1b1u, 0x860bu, 0x4bf9u, 0xa59d1eb1ccbe8fe0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIRepositionThemeTransition2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRepositionThemeTransition2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRepositionThemeTransitionStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RepositionThemeTransition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.RepositionThemeTransition"))
    var isStaggeringEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRepositionThemeTransition2_6(query(this@RepositionThemeTransition.ptr, guidOf(0xcebfe864u, 0xdbeau, 0x4404u, 0x8e6ede55ada75239uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIRepositionThemeTransition2_7(query(this@RepositionThemeTransition.ptr, guidOf(0xcebfe864u, 0xdbeau, 0x4404u, 0x8e6ede55ada75239uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88329b82u, 0x98f3u, 0x455au, 0xac532e7083b6e22cuL)
        val isStaggeringEnabledProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRepositionThemeTransitionStatics2_6(factory("Windows.UI.Xaml.Media.Animation.RepositionThemeTransition", guidOf(0x9240e930u, 0xa19u, 0x468bu, 0x8c2a68fab4500027uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

class SineEase(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.SineEase"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9382962u, 0x230bu, 0x49dau, 0x9e0d664987892343uL)
    }
}

object SlideNavigationTransitionEffect {
    const val FromBottom: Int = 0
    const val FromLeft: Int = 1
    const val FromRight: Int = 2
}

private fun abiISlideNavigationTransitionInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISlideNavigationTransitionInfo2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISlideNavigationTransitionInfoStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SlideNavigationTransitionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.SlideNavigationTransitionInfo"))
    var effect: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISlideNavigationTransitionInfo2_6(query(this@SlideNavigationTransitionInfo.ptr, guidOf(0x90e2d9c0u, 0x5c81u, 0x5001u, 0x80134fbfea4bf139uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISlideNavigationTransitionInfo2_7(query(this@SlideNavigationTransitionInfo.ptr, guidOf(0x90e2d9c0u, 0x5c81u, 0x5001u, 0x80134fbfea4bf139uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6ac9d77u, 0x2e03u, 0x405fu, 0x80ede62beef3668fuL)
        val effectProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISlideNavigationTransitionInfoStatics2_6(factory("Windows.UI.Xaml.Media.Animation.SlideNavigationTransitionInfo", guidOf(0x8a861baau, 0x981au, 0x5aceu, 0x9f85cb7fde648a67uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiISplineColorKeyFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplineColorKeyFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplineColorKeyFrameStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SplineColorKeyFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.SplineColorKeyFrame"))
    var keySpline: windows.ui.xaml.media.animation.KeySpline?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISplineColorKeyFrame_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.KeySpline(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISplineColorKeyFrame_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a4a5941u, 0x1fe0u, 0x473au, 0x8efe4316d8c86229uL)
        val keySplineProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplineColorKeyFrameStatics_6(factory("Windows.UI.Xaml.Media.Animation.SplineColorKeyFrame", guidOf(0x61d1d997u, 0x8589u, 0x4f2fu, 0x8fbb7d03edc98dd3uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiISplineDoubleKeyFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplineDoubleKeyFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplineDoubleKeyFrameStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SplineDoubleKeyFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.SplineDoubleKeyFrame"))
    var keySpline: windows.ui.xaml.media.animation.KeySpline?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISplineDoubleKeyFrame_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.KeySpline(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISplineDoubleKeyFrame_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd72d38u, 0x6b2bu, 0x4843u, 0x838ec8b115eec801uL)
        val keySplineProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplineDoubleKeyFrameStatics_6(factory("Windows.UI.Xaml.Media.Animation.SplineDoubleKeyFrame", guidOf(0x60a8ffcu, 0x975fu, 0x4e4eu, 0x9ec713c5aee02062uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiISplinePointKeyFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplinePointKeyFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplinePointKeyFrameStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SplinePointKeyFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.SplinePointKeyFrame"))
    var keySpline: windows.ui.xaml.media.animation.KeySpline?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISplinePointKeyFrame_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.KeySpline(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISplinePointKeyFrame_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf19f306u, 0x7036u, 0x494fu, 0xbc3c780df0cc524auL)
        val keySplineProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplinePointKeyFrameStatics_6(factory("Windows.UI.Xaml.Media.Animation.SplinePointKeyFrame", guidOf(0xe97a32c2u, 0xa7au, 0x4766u, 0x95cb0d692611cb4cuL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiISplitCloseThemeAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimation_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimation_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimation_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimation_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimation_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimation_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimation_19(self: COpaquePointer?, a0: Double): Int = method(self, 19).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISplitCloseThemeAnimation_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimation_21(self: COpaquePointer?, a0: Double): Int = method(self, 21).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISplitCloseThemeAnimation_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimation_23(self: COpaquePointer?, a0: Double): Int = method(self, 23).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISplitCloseThemeAnimation_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimation_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISplitCloseThemeAnimation_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimation_27(self: COpaquePointer?, a0: Double): Int = method(self, 27).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISplitCloseThemeAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimationStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimationStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimationStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimationStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimationStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimationStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimationStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimationStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitCloseThemeAnimationStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SplitCloseThemeAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.SplitCloseThemeAnimation"))
    var openedTargetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISplitCloseThemeAnimation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISplitCloseThemeAnimation_7(ptr, h0))
        }
    var openedTarget: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISplitCloseThemeAnimation_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISplitCloseThemeAnimation_9(ptr, value?.ptr))
        }
    var closedTargetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISplitCloseThemeAnimation_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISplitCloseThemeAnimation_11(ptr, h0))
        }
    var closedTarget: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISplitCloseThemeAnimation_12(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISplitCloseThemeAnimation_13(ptr, value?.ptr))
        }
    var contentTargetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISplitCloseThemeAnimation_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISplitCloseThemeAnimation_15(ptr, h0))
        }
    var contentTarget: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISplitCloseThemeAnimation_16(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISplitCloseThemeAnimation_17(ptr, value?.ptr))
        }
    var openedLength: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISplitCloseThemeAnimation_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISplitCloseThemeAnimation_19(ptr, value))
        }
    var closedLength: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISplitCloseThemeAnimation_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISplitCloseThemeAnimation_21(ptr, value))
        }
    var offsetFromCenter: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISplitCloseThemeAnimation_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISplitCloseThemeAnimation_23(ptr, value))
        }
    var contentTranslationDirection: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISplitCloseThemeAnimation_24(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISplitCloseThemeAnimation_25(ptr, value))
        }
    var contentTranslationOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISplitCloseThemeAnimation_26(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISplitCloseThemeAnimation_27(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f799518u, 0xff39u, 0x4e90u, 0xbb742abd56027402uL)
        val openedTargetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitCloseThemeAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.SplitCloseThemeAnimation", guidOf(0x7aa94de9u, 0xcc9bu, 0x4e90u, 0xa11a0050a2216a9euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val openedTargetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitCloseThemeAnimationStatics_7(factory("Windows.UI.Xaml.Media.Animation.SplitCloseThemeAnimation", guidOf(0x7aa94de9u, 0xcc9bu, 0x4e90u, 0xa11a0050a2216a9euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val closedTargetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitCloseThemeAnimationStatics_8(factory("Windows.UI.Xaml.Media.Animation.SplitCloseThemeAnimation", guidOf(0x7aa94de9u, 0xcc9bu, 0x4e90u, 0xa11a0050a2216a9euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val closedTargetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitCloseThemeAnimationStatics_9(factory("Windows.UI.Xaml.Media.Animation.SplitCloseThemeAnimation", guidOf(0x7aa94de9u, 0xcc9bu, 0x4e90u, 0xa11a0050a2216a9euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val contentTargetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitCloseThemeAnimationStatics_10(factory("Windows.UI.Xaml.Media.Animation.SplitCloseThemeAnimation", guidOf(0x7aa94de9u, 0xcc9bu, 0x4e90u, 0xa11a0050a2216a9euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val contentTargetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitCloseThemeAnimationStatics_11(factory("Windows.UI.Xaml.Media.Animation.SplitCloseThemeAnimation", guidOf(0x7aa94de9u, 0xcc9bu, 0x4e90u, 0xa11a0050a2216a9euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val openedLengthProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitCloseThemeAnimationStatics_12(factory("Windows.UI.Xaml.Media.Animation.SplitCloseThemeAnimation", guidOf(0x7aa94de9u, 0xcc9bu, 0x4e90u, 0xa11a0050a2216a9euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val closedLengthProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitCloseThemeAnimationStatics_13(factory("Windows.UI.Xaml.Media.Animation.SplitCloseThemeAnimation", guidOf(0x7aa94de9u, 0xcc9bu, 0x4e90u, 0xa11a0050a2216a9euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val offsetFromCenterProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitCloseThemeAnimationStatics_14(factory("Windows.UI.Xaml.Media.Animation.SplitCloseThemeAnimation", guidOf(0x7aa94de9u, 0xcc9bu, 0x4e90u, 0xa11a0050a2216a9euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val contentTranslationDirectionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitCloseThemeAnimationStatics_15(factory("Windows.UI.Xaml.Media.Animation.SplitCloseThemeAnimation", guidOf(0x7aa94de9u, 0xcc9bu, 0x4e90u, 0xa11a0050a2216a9euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val contentTranslationOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitCloseThemeAnimationStatics_16(factory("Windows.UI.Xaml.Media.Animation.SplitCloseThemeAnimation", guidOf(0x7aa94de9u, 0xcc9bu, 0x4e90u, 0xa11a0050a2216a9euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiISplitOpenThemeAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimation_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimation_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimation_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimation_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimation_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimation_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimation_19(self: COpaquePointer?, a0: Double): Int = method(self, 19).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISplitOpenThemeAnimation_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimation_21(self: COpaquePointer?, a0: Double): Int = method(self, 21).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISplitOpenThemeAnimation_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimation_23(self: COpaquePointer?, a0: Double): Int = method(self, 23).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISplitOpenThemeAnimation_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimation_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISplitOpenThemeAnimation_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimation_27(self: COpaquePointer?, a0: Double): Int = method(self, 27).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISplitOpenThemeAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimationStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimationStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimationStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimationStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimationStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimationStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimationStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimationStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISplitOpenThemeAnimationStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SplitOpenThemeAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.SplitOpenThemeAnimation"))
    var openedTargetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISplitOpenThemeAnimation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISplitOpenThemeAnimation_7(ptr, h0))
        }
    var openedTarget: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISplitOpenThemeAnimation_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISplitOpenThemeAnimation_9(ptr, value?.ptr))
        }
    var closedTargetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISplitOpenThemeAnimation_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISplitOpenThemeAnimation_11(ptr, h0))
        }
    var closedTarget: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISplitOpenThemeAnimation_12(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISplitOpenThemeAnimation_13(ptr, value?.ptr))
        }
    var contentTargetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISplitOpenThemeAnimation_14(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISplitOpenThemeAnimation_15(ptr, h0))
        }
    var contentTarget: windows.ui.xaml.DependencyObject?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISplitOpenThemeAnimation_16(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.DependencyObject(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISplitOpenThemeAnimation_17(ptr, value?.ptr))
        }
    var openedLength: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISplitOpenThemeAnimation_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISplitOpenThemeAnimation_19(ptr, value))
        }
    var closedLength: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISplitOpenThemeAnimation_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISplitOpenThemeAnimation_21(ptr, value))
        }
    var offsetFromCenter: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISplitOpenThemeAnimation_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISplitOpenThemeAnimation_23(ptr, value))
        }
    var contentTranslationDirection: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISplitOpenThemeAnimation_24(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISplitOpenThemeAnimation_25(ptr, value))
        }
    var contentTranslationOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISplitOpenThemeAnimation_26(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISplitOpenThemeAnimation_27(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x785fd7aau, 0x5456u, 0x4639u, 0x8fd226bae6a5ffe4uL)
        val openedTargetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitOpenThemeAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.SplitOpenThemeAnimation", guidOf(0x8d4cfa89u, 0x3a91u, 0x458du, 0xb0fb4cad625cbf8duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val openedTargetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitOpenThemeAnimationStatics_7(factory("Windows.UI.Xaml.Media.Animation.SplitOpenThemeAnimation", guidOf(0x8d4cfa89u, 0x3a91u, 0x458du, 0xb0fb4cad625cbf8duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val closedTargetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitOpenThemeAnimationStatics_8(factory("Windows.UI.Xaml.Media.Animation.SplitOpenThemeAnimation", guidOf(0x8d4cfa89u, 0x3a91u, 0x458du, 0xb0fb4cad625cbf8duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val closedTargetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitOpenThemeAnimationStatics_9(factory("Windows.UI.Xaml.Media.Animation.SplitOpenThemeAnimation", guidOf(0x8d4cfa89u, 0x3a91u, 0x458du, 0xb0fb4cad625cbf8duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val contentTargetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitOpenThemeAnimationStatics_10(factory("Windows.UI.Xaml.Media.Animation.SplitOpenThemeAnimation", guidOf(0x8d4cfa89u, 0x3a91u, 0x458du, 0xb0fb4cad625cbf8duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val contentTargetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitOpenThemeAnimationStatics_11(factory("Windows.UI.Xaml.Media.Animation.SplitOpenThemeAnimation", guidOf(0x8d4cfa89u, 0x3a91u, 0x458du, 0xb0fb4cad625cbf8duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val openedLengthProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitOpenThemeAnimationStatics_12(factory("Windows.UI.Xaml.Media.Animation.SplitOpenThemeAnimation", guidOf(0x8d4cfa89u, 0x3a91u, 0x458du, 0xb0fb4cad625cbf8duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val closedLengthProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitOpenThemeAnimationStatics_13(factory("Windows.UI.Xaml.Media.Animation.SplitOpenThemeAnimation", guidOf(0x8d4cfa89u, 0x3a91u, 0x458du, 0xb0fb4cad625cbf8duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val offsetFromCenterProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitOpenThemeAnimationStatics_14(factory("Windows.UI.Xaml.Media.Animation.SplitOpenThemeAnimation", guidOf(0x8d4cfa89u, 0x3a91u, 0x458du, 0xb0fb4cad625cbf8duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val contentTranslationDirectionProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitOpenThemeAnimationStatics_15(factory("Windows.UI.Xaml.Media.Animation.SplitOpenThemeAnimation", guidOf(0x8d4cfa89u, 0x3a91u, 0x458du, 0xb0fb4cad625cbf8duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val contentTranslationOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISplitOpenThemeAnimationStatics_16(factory("Windows.UI.Xaml.Media.Animation.SplitOpenThemeAnimation", guidOf(0x8d4cfa89u, 0x3a91u, 0x458du, 0xb0fb4cad625cbf8duL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiIStoryboard_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoryboard_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIStoryboard_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStoryboard_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStoryboard_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStoryboard_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStoryboard_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoryboard_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoryboard_14(self: COpaquePointer?, a0: Long): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIStoryboard_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStoryboardStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoryboardStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoryboardStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoryboardStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoryboardStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoryboardStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoryboardStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class Storyboard(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.Storyboard"))
    val children: windows.ui.xaml.media.animation.TimelineCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoryboard_6(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.TimelineCollection(it) }
    }
    fun seek(offset: windows.foundation.TimeSpan): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        offset.write(s0)
        checkHresult(abiIStoryboard_7(ptr, byValue(s0, 8L)))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIStoryboard_8(ptr))
        Unit
    }
    fun begin(): Unit = memScoped {
        checkHresult(abiIStoryboard_9(ptr))
        Unit
    }
    fun pause(): Unit = memScoped {
        checkHresult(abiIStoryboard_10(ptr))
        Unit
    }
    fun resume(): Unit = memScoped {
        checkHresult(abiIStoryboard_11(ptr))
        Unit
    }
    fun getCurrentState(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStoryboard_12(ptr, out.ptr))
        out.value
    }
    fun getCurrentTime(): windows.foundation.TimeSpan = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIStoryboard_13(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    fun seekAlignedToLastTick(offset: windows.foundation.TimeSpan): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        offset.write(s0)
        checkHresult(abiIStoryboard_14(ptr, byValue(s0, 8L)))
        Unit
    }
    fun skipToFill(): Unit = memScoped {
        checkHresult(abiIStoryboard_15(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd45c1e6eu, 0x3594u, 0x460eu, 0x981a32271bd3aa06uL)
        val targetPropertyProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoryboardStatics_6(factory("Windows.UI.Xaml.Media.Animation.Storyboard", guidOf(0xd82f07d8u, 0x73d5u, 0x4379u, 0xbd487e05184a8baduL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getTargetProperty(element: windows.ui.xaml.media.animation.Timeline?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoryboardStatics_7(factory("Windows.UI.Xaml.Media.Animation.Storyboard", guidOf(0xd82f07d8u, 0x73d5u, 0x4379u, 0xbd487e05184a8baduL)), element?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun setTargetProperty(element: windows.ui.xaml.media.animation.Timeline?, path: String): Unit = memScoped {
            val h1 = hstringOf(path)
            checkHresult(abiIStoryboardStatics_8(factory("Windows.UI.Xaml.Media.Animation.Storyboard", guidOf(0xd82f07d8u, 0x73d5u, 0x4379u, 0xbd487e05184a8baduL)), element?.ptr, h1))
            Unit
        }
    
        val targetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoryboardStatics_9(factory("Windows.UI.Xaml.Media.Animation.Storyboard", guidOf(0xd82f07d8u, 0x73d5u, 0x4379u, 0xbd487e05184a8baduL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        fun getTargetName(element: windows.ui.xaml.media.animation.Timeline?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoryboardStatics_10(factory("Windows.UI.Xaml.Media.Animation.Storyboard", guidOf(0xd82f07d8u, 0x73d5u, 0x4379u, 0xbd487e05184a8baduL)), element?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun setTargetName(element: windows.ui.xaml.media.animation.Timeline?, name: String): Unit = memScoped {
            val h1 = hstringOf(name)
            checkHresult(abiIStoryboardStatics_11(factory("Windows.UI.Xaml.Media.Animation.Storyboard", guidOf(0xd82f07d8u, 0x73d5u, 0x4379u, 0xbd487e05184a8baduL)), element?.ptr, h1))
            Unit
        }
    
        fun setTarget(timeline: windows.ui.xaml.media.animation.Timeline?, target: windows.ui.xaml.DependencyObject?): Unit = memScoped {
            checkHresult(abiIStoryboardStatics_12(factory("Windows.UI.Xaml.Media.Animation.Storyboard", guidOf(0xd82f07d8u, 0x73d5u, 0x4379u, 0xbd487e05184a8baduL)), timeline?.ptr, target?.ptr))
            Unit
        }
    
    }
}

class SuppressNavigationTransitionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.SuppressNavigationTransitionInfo"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x244d7b0cu, 0xb1b7u, 0x4871u, 0x9d3ed56203a3a5b4uL)
    }
}

private fun abiISwipeBackThemeAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISwipeBackThemeAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISwipeBackThemeAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISwipeBackThemeAnimation_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISwipeBackThemeAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISwipeBackThemeAnimation_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISwipeBackThemeAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISwipeBackThemeAnimationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISwipeBackThemeAnimationStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SwipeBackThemeAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.SwipeBackThemeAnimation"))
    var targetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISwipeBackThemeAnimation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISwipeBackThemeAnimation_7(ptr, h0))
        }
    var fromHorizontalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISwipeBackThemeAnimation_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISwipeBackThemeAnimation_9(ptr, value))
        }
    var fromVerticalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISwipeBackThemeAnimation_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISwipeBackThemeAnimation_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa38a4214u, 0xbcau, 0x4d2du, 0x95f7ceba57fbaf60uL)
        val targetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISwipeBackThemeAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.SwipeBackThemeAnimation", guidOf(0x693f31bfu, 0x4da6u, 0x468au, 0x8ce0996c9aad42e0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val fromHorizontalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISwipeBackThemeAnimationStatics_7(factory("Windows.UI.Xaml.Media.Animation.SwipeBackThemeAnimation", guidOf(0x693f31bfu, 0x4da6u, 0x468au, 0x8ce0996c9aad42e0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val fromVerticalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISwipeBackThemeAnimationStatics_8(factory("Windows.UI.Xaml.Media.Animation.SwipeBackThemeAnimation", guidOf(0x693f31bfu, 0x4da6u, 0x468au, 0x8ce0996c9aad42e0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiISwipeHintThemeAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISwipeHintThemeAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISwipeHintThemeAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISwipeHintThemeAnimation_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISwipeHintThemeAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISwipeHintThemeAnimation_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISwipeHintThemeAnimationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISwipeHintThemeAnimationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISwipeHintThemeAnimationStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SwipeHintThemeAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.SwipeHintThemeAnimation"))
    var targetName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISwipeHintThemeAnimation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISwipeHintThemeAnimation_7(ptr, h0))
        }
    var toHorizontalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISwipeHintThemeAnimation_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISwipeHintThemeAnimation_9(ptr, value))
        }
    var toVerticalOffset: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISwipeHintThemeAnimation_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISwipeHintThemeAnimation_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcdd067c0u, 0x580eu, 0x4e40u, 0xbe98f202d3d84365uL)
        val targetNameProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISwipeHintThemeAnimationStatics_6(factory("Windows.UI.Xaml.Media.Animation.SwipeHintThemeAnimation", guidOf(0x23d61a57u, 0x9115u, 0x4d63u, 0xb04ab89f1c744dc0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val toHorizontalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISwipeHintThemeAnimationStatics_7(factory("Windows.UI.Xaml.Media.Animation.SwipeHintThemeAnimation", guidOf(0x23d61a57u, 0x9115u, 0x4d63u, 0xb04ab89f1c744dc0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val toVerticalOffsetProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISwipeHintThemeAnimationStatics_8(factory("Windows.UI.Xaml.Media.Animation.SwipeHintThemeAnimation", guidOf(0x23d61a57u, 0x9115u, 0x4d63u, 0xb04ab89f1c744dc0uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

private fun abiITimeline_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimeline_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_31198(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiITimeline_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimeline_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimeline_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimeline_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITimeline_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimeline_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiITimeline_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimeline_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITimeline_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimeline_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITimelineStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimelineStatics_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITimelineStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimelineStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimelineStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimelineStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimelineStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimelineStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Timeline(ptr: COpaquePointer) : Inspectable(ptr) {
    var autoReverse: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITimeline_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiITimeline_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var beginTime: windows.ui.xaml.media.animation.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITimeline_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiITimeline_9(ptr, q0))
        }
    var duration: windows.ui.xaml.Duration
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiITimeline_10(ptr, out))
        windows.ui.xaml.Duration.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiITimeline_11(ptr, byValue(s0, 16L)))
        }
    var speedRatio: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiITimeline_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimeline_13(ptr, value))
        }
    var fillBehavior: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITimeline_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITimeline_15(ptr, value))
        }
    var repeatBehavior: windows.ui.xaml.media.animation.RepeatBehavior
        get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiITimeline_16(ptr, out))
        windows.ui.xaml.media.animation.RepeatBehavior.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(3)
            value.write(s0)
            checkHresult(abiITimeline_17(ptr, byValue(s0, 24L)))
        }
    fun onCompleted(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc465dcu, 0xbe4du, 0x4d0du, 0x95492208b715f40duL)
        var allowDependentAnimations: Boolean
            get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITimelineStatics_6(factory("Windows.UI.Xaml.Media.Animation.Timeline", guidOf(0xa902ed4eu, 0xef10u, 0x4d6fu, 0x9a4093cb8895f4e5uL)), out.ptr))
            out.value.toInt() != 0
        }
            set(value) = memScoped {
                checkHresult(abiITimelineStatics_7(factory("Windows.UI.Xaml.Media.Animation.Timeline", guidOf(0xa902ed4eu, 0xef10u, 0x4d6fu, 0x9a4093cb8895f4e5uL)), (if (value) 1 else 0).toUByte()))
            }
    
        val autoReverseProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimelineStatics_8(factory("Windows.UI.Xaml.Media.Animation.Timeline", guidOf(0xa902ed4eu, 0xef10u, 0x4d6fu, 0x9a4093cb8895f4e5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val beginTimeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimelineStatics_9(factory("Windows.UI.Xaml.Media.Animation.Timeline", guidOf(0xa902ed4eu, 0xef10u, 0x4d6fu, 0x9a4093cb8895f4e5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val durationProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimelineStatics_10(factory("Windows.UI.Xaml.Media.Animation.Timeline", guidOf(0xa902ed4eu, 0xef10u, 0x4d6fu, 0x9a4093cb8895f4e5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val speedRatioProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimelineStatics_11(factory("Windows.UI.Xaml.Media.Animation.Timeline", guidOf(0xa902ed4eu, 0xef10u, 0x4d6fu, 0x9a4093cb8895f4e5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val fillBehaviorProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimelineStatics_12(factory("Windows.UI.Xaml.Media.Animation.Timeline", guidOf(0xa902ed4eu, 0xef10u, 0x4d6fu, 0x9a4093cb8895f4e5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
        val repeatBehaviorProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimelineStatics_13(factory("Windows.UI.Xaml.Media.Animation.Timeline", guidOf(0xa902ed4eu, 0xef10u, 0x4d6fu, 0x9a4093cb8895f4e5uL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

val IID_IVectorView_Timeline: CValue<GUID> get() = guidOf(0x541af22bu, 0x280bu, 0x5276u, 0xbfcb3e60a157d62cuL)

class IVectorView_Timeline(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.animation.Timeline?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.media.animation.Timeline? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_31226(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.Timeline(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_31227(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x541af22bu, 0x280bu, 0x5276u, 0xbfcb3e60a157d62cuL)
    }
}

val IID_IIterator_Timeline: CValue<GUID> get() = guidOf(0xb0c22c25u, 0xae1au, 0x5326u, 0xbf81394246cc3076uL)

class IIterator_Timeline(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.media.animation.Timeline?>(ptr) {
    override val current: windows.ui.xaml.media.animation.Timeline? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_31235(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.Timeline(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_31236(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_31237(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0c22c25u, 0xae1au, 0x5326u, 0xbf81394246cc3076uL)
    }
}

class TimelineCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.animation.Timeline?>(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.TimelineCollection"))
    override operator fun get(index: UInt): windows.ui.xaml.media.animation.Timeline? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_31224(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.Timeline(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_31225(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.media.animation.IVectorView_Timeline? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_31228(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IVectorView_Timeline(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.media.animation.Timeline?): Unit = memScoped {
        checkHresult(abiIVector_1_10_31229(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.media.animation.Timeline?): Unit = memScoped {
        checkHresult(abiIVector_1_11_31230(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_31231(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.media.animation.Timeline?): Unit = memScoped {
        checkHresult(abiIVector_1_13_31232(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_31233(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_31234(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.media.animation.IIterator_Timeline? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_31238(query(this@TimelineCollection.ptr, guidOf(0xa122a346u, 0xe6d5u, 0x5c54u, 0x857d038e60f5d9c1uL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IIterator_Timeline(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2005c7f9u, 0xc7d7u, 0x521bu, 0xa81c2c9dad77a9e8uL)
    }
}

class Transition(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c677c7cu, 0x1d0u, 0x4dceu, 0xb333976f93312b08uL)
    }
}

val IID_IVectorView_Transition: CValue<GUID> get() = guidOf(0x43b475a1u, 0x3811u, 0x5992u, 0xbe44ab41a825d355uL)

class IVectorView_Transition(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.animation.Transition?>(ptr) {
    override operator fun get(index: UInt): windows.ui.xaml.media.animation.Transition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_31226(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.Transition(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_31227(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43b475a1u, 0x3811u, 0x5992u, 0xbe44ab41a825d355uL)
    }
}

val IID_IIterator_Transition: CValue<GUID> get() = guidOf(0xf149913u, 0xd622u, 0x5ddeu, 0xb6e37835c2ab54b7uL)

class IIterator_Transition(ptr: COpaquePointer) : ComIterator<windows.ui.xaml.media.animation.Transition?>(ptr) {
    override val current: windows.ui.xaml.media.animation.Transition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_31235(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.Transition(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_31236(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_31237(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf149913u, 0xd622u, 0x5ddeu, 0xb6e37835c2ab54b7uL)
    }
}

class TransitionCollection(ptr: COpaquePointer) : ComVector<windows.ui.xaml.media.animation.Transition?>(ptr) {
    constructor() : this(activate("Windows.UI.Xaml.Media.Animation.TransitionCollection"))
    override operator fun get(index: UInt): windows.ui.xaml.media.animation.Transition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_31224(ptr, index, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.Transition(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_31225(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.xaml.media.animation.IVectorView_Transition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_31228(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IVectorView_Transition(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.xaml.media.animation.Transition?): Unit = memScoped {
        checkHresult(abiIVector_1_10_31229(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.xaml.media.animation.Transition?): Unit = memScoped {
        checkHresult(abiIVector_1_11_31230(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_31231(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.xaml.media.animation.Transition?): Unit = memScoped {
        checkHresult(abiIVector_1_13_31232(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_31233(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_31234(ptr))
        Unit
    }
    fun first(): windows.ui.xaml.media.animation.IIterator_Transition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_31238(query(this@TransitionCollection.ptr, guidOf(0xfeb51398u, 0x4fdbu, 0x5112u, 0x8a9b6a8786ca01ceuL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.IIterator_Transition(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe798571fu, 0x7e3eu, 0x5e1au, 0xaa55cbc93b83f821uL)
    }
}

