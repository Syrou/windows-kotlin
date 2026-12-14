@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.composition

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAmbientLight_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAmbientLight_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIAmbientLight2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAmbientLight2_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class AmbientLight(ptr: COpaquePointer) : Inspectable(ptr) {
    var color: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAmbientLight_6(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIAmbientLight_7(ptr, byValue(s0, 4L)))
        }
    var intensity: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIAmbientLight2_6(query(this@AmbientLight.ptr, guidOf(0x3b64a6bfu, 0x5f97u, 0x4c94u, 0x86e5042dd386b27duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAmbientLight2_7(query(this@AmbientLight.ptr, guidOf(0x3b64a6bfu, 0x5f97u, 0x4c94u, 0x86e5042dd386b27duL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa48130a1u, 0xb7c4u, 0x46f7u, 0xb9bfdaf43a44e6eeuL)
    }
}

private fun abiIAnimationController_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnimationController_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIAnimationController_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnimationController_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIAnimationController_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnimationController_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAnimationController_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAnimationController_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAnimationControllerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnimationControllerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AnimationController(ptr: COpaquePointer) : Inspectable(ptr) {
    var playbackRate: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIAnimationController_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAnimationController_7(ptr, value))
        }
    var progress: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIAnimationController_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAnimationController_9(ptr, value))
        }
    var progressBehavior: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAnimationController_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAnimationController_11(ptr, value))
        }
    fun pause(): Unit = memScoped {
        checkHresult(abiIAnimationController_12(ptr))
        Unit
    }
    fun resume(): Unit = memScoped {
        checkHresult(abiIAnimationController_13(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc934efd2u, 0x722u, 0x4f5fu, 0xa4e29510f3d43bf7uL)
        val maxPlaybackRate: Float get() = memScoped {
            val out = alloc<FloatVar>()
            checkHresult(abiIAnimationControllerStatics_6(factory("Windows.UI.Composition.AnimationController", guidOf(0xe71164dfu, 0x651bu, 0x4800u, 0xb9e56a3bcfed3365uL)), out.ptr))
            out.value
        }
    
        val minPlaybackRate: Float get() = memScoped {
            val out = alloc<FloatVar>()
            checkHresult(abiIAnimationControllerStatics_7(factory("Windows.UI.Composition.AnimationController", guidOf(0xe71164dfu, 0x651bu, 0x4800u, 0xb9e56a3bcfed3365uL)), out.ptr))
            out.value
        }
    
    }
}

object AnimationControllerProgressBehavior {
    const val Default: Int = 0
    const val IncludesDelayTime: Int = 1
}

object AnimationDelayBehavior {
    const val SetInitialValueAfterDelay: Int = 0
    const val SetInitialValueBeforeDelay: Int = 1
}

object AnimationDirection {
    const val Normal: Int = 0
    const val Reverse: Int = 1
    const val Alternate: Int = 2
    const val AlternateReverse: Int = 3
}

object AnimationIterationBehavior {
    const val Count: Int = 0
    const val Forever: Int = 1
}

object AnimationPropertyAccessMode {
    const val None: Int = 0
    const val ReadOnly: Int = 1
    const val WriteOnly: Int = 2
    const val ReadWrite: Int = 3
}

private fun abiIAnimationPropertyInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnimationPropertyInfo_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAnimationPropertyInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnimationPropertyInfo2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AnimationPropertyInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    var accessMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAnimationPropertyInfo_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAnimationPropertyInfo_7(ptr, value))
        }
    fun getResolvedCompositionObject(): windows.ui.composition.CompositionObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAnimationPropertyInfo2_6(query(this@AnimationPropertyInfo.ptr, guidOf(0x591720b4u, 0x7472u, 0x5218u, 0x8b39dffe615ae6dauL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionObject(it) }
    }
    fun getResolvedCompositionObjectProperty(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAnimationPropertyInfo2_7(query(this@AnimationPropertyInfo.ptr, guidOf(0x591720b4u, 0x7472u, 0x5218u, 0x8b39dffe615ae6dauL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4716f05u, 0xed77u, 0x4e3cu, 0xb3285c3985b3738fuL)
    }
}

object AnimationStopBehavior {
    const val LeaveCurrentValue: Int = 0
    const val SetToInitialValue: Int = 1
    const val SetToFinalValue: Int = 2
}

private fun abiIBackEasingFunction_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackEasingFunction_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BackEasingFunction(ptr: COpaquePointer) : Inspectable(ptr) {
    val mode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBackEasingFunction_6(ptr, out.ptr))
        out.value
    }
    val amplitude: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIBackEasingFunction_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8560da4u, 0x5e3cu, 0x545du, 0xb2637987a2bd27cbuL)
    }
}

private fun abiIBooleanKeyFrameAnimation_6(self: COpaquePointer?, a0: Float, a1: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Float, Int) -> Int>>()!!(address(self), a0, a1.toInt())

class BooleanKeyFrameAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun insertKeyFrame(normalizedProgressKey: Float, value0: Boolean): Unit = memScoped {
        checkHresult(abiIBooleanKeyFrameAnimation_6(ptr, normalizedProgressKey, (if (value0) 1 else 0).toUByte()))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95e23a08u, 0xd1f4u, 0x4972u, 0x97703efe68d82e14uL)
    }
}

private fun abiIBounceEasingFunction_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBounceEasingFunction_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBounceEasingFunction_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BounceEasingFunction(ptr: COpaquePointer) : Inspectable(ptr) {
    val mode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBounceEasingFunction_6(ptr, out.ptr))
        out.value
    }
    val bounces: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBounceEasingFunction_7(ptr, out.ptr))
        out.value
    }
    val bounciness: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIBounceEasingFunction_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7fdb44bu, 0xaad5u, 0x5174u, 0x9421eef8b75a6a43uL)
    }
}

private fun abiIBounceScalarNaturalMotionAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBounceScalarNaturalMotionAnimation_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIBounceScalarNaturalMotionAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBounceScalarNaturalMotionAnimation_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class BounceScalarNaturalMotionAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    var acceleration: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIBounceScalarNaturalMotionAnimation_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBounceScalarNaturalMotionAnimation_7(ptr, value))
        }
    var restitution: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIBounceScalarNaturalMotionAnimation_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBounceScalarNaturalMotionAnimation_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbaa30dccu, 0xa633u, 0x4618u, 0x9b067f7c72c87cffuL)
    }
}

private fun abiIBounceVector2NaturalMotionAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBounceVector2NaturalMotionAnimation_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIBounceVector2NaturalMotionAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBounceVector2NaturalMotionAnimation_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class BounceVector2NaturalMotionAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    var acceleration: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIBounceVector2NaturalMotionAnimation_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBounceVector2NaturalMotionAnimation_7(ptr, value))
        }
    var restitution: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIBounceVector2NaturalMotionAnimation_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBounceVector2NaturalMotionAnimation_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda344196u, 0x2154u, 0x4b3cu, 0x88aa47361204eccduL)
    }
}

private fun abiIBounceVector3NaturalMotionAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBounceVector3NaturalMotionAnimation_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIBounceVector3NaturalMotionAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBounceVector3NaturalMotionAnimation_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class BounceVector3NaturalMotionAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    var acceleration: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIBounceVector3NaturalMotionAnimation_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBounceVector3NaturalMotionAnimation_7(ptr, value))
        }
    var restitution: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIBounceVector3NaturalMotionAnimation_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBounceVector3NaturalMotionAnimation_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47dabc31u, 0x10d3u, 0x4518u, 0x86f109caf742d113uL)
    }
}

private fun abiICircleEasingFunction_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CircleEasingFunction(ptr: COpaquePointer) : Inspectable(ptr) {
    val mode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICircleEasingFunction_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e07222au, 0x6f82u, 0x5a28u, 0x87482e92fc46ee2buL)
    }
}

private fun abiIColorKeyFrameAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIColorKeyFrameAnimation_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIColorKeyFrameAnimation_8(self: COpaquePointer?, a0: Float, a1: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(self), a0, a1)

private fun abiIColorKeyFrameAnimation_9(self: COpaquePointer?, a0: Float, a1: Long, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Float, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class ColorKeyFrameAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    var interpolationColorSpace: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIColorKeyFrameAnimation_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIColorKeyFrameAnimation_7(ptr, value))
        }
    fun insertKeyFrame(normalizedProgressKey: Float, value0: windows.ui.Color): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiIColorKeyFrameAnimation_8(ptr, normalizedProgressKey, byValue(s1, 4L)))
        Unit
    }
    fun insertKeyFrame(normalizedProgressKey: Float, value0: windows.ui.Color, easingFunction: windows.ui.composition.CompositionEasingFunction?): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiIColorKeyFrameAnimation_9(ptr, normalizedProgressKey, byValue(s1, 4L), easingFunction?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93adb5e9u, 0x8e05u, 0x4593u, 0x84a3dca152781e56uL)
    }
}

private fun abiICompositionAnimation_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICompositionAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionAnimation_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICompositionAnimation_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICompositionAnimation_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICompositionAnimation_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICompositionAnimation_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompositionAnimation_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Float): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Float) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICompositionAnimation_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICompositionAnimation_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICompositionAnimation_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICompositionAnimation2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiICompositionAnimation2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionAnimation2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionAnimation3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionAnimation4_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CompositionAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun clearAllParameters(): Unit = memScoped {
        checkHresult(abiICompositionAnimation_6(ptr))
        Unit
    }
    fun clearParameter(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiICompositionAnimation_7(ptr, h0))
        Unit
    }
    fun setColorParameter(key: String, value0: windows.ui.Color): Unit = memScoped {
        val h0 = hstringOf(key)
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiICompositionAnimation_8(ptr, h0, byValue(s1, 4L)))
        Unit
    }
    fun setMatrix3x2Parameter(key: String, value0: windows.foundation.numerics.Matrix3x2): Unit = memScoped {
        val h0 = hstringOf(key)
        val s1 = allocArray<LongVar>(3)
        value0.write(s1)
        checkHresult(abiICompositionAnimation_9(ptr, h0, byValue(s1, 24L)))
        Unit
    }
    fun setMatrix4x4Parameter(key: String, value0: windows.foundation.numerics.Matrix4x4): Unit = memScoped {
        val h0 = hstringOf(key)
        val s1 = allocArray<LongVar>(8)
        value0.write(s1)
        checkHresult(abiICompositionAnimation_10(ptr, h0, byValue(s1, 64L)))
        Unit
    }
    fun setQuaternionParameter(key: String, value0: windows.foundation.numerics.Quaternion): Unit = memScoped {
        val h0 = hstringOf(key)
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiICompositionAnimation_11(ptr, h0, byValue(s1, 16L)))
        Unit
    }
    fun setReferenceParameter(key: String, compositionObject: windows.ui.composition.CompositionObject?): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiICompositionAnimation_12(ptr, h0, compositionObject?.ptr))
        Unit
    }
    fun setScalarParameter(key: String, value0: Float): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiICompositionAnimation_13(ptr, h0, value0))
        Unit
    }
    fun setVector2Parameter(key: String, value0: windows.foundation.numerics.Vector2): Unit = memScoped {
        val h0 = hstringOf(key)
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiICompositionAnimation_14(ptr, h0, byValue(s1, 8L)))
        Unit
    }
    fun setVector3Parameter(key: String, value0: windows.foundation.numerics.Vector3): Unit = memScoped {
        val h0 = hstringOf(key)
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiICompositionAnimation_15(ptr, h0, byValue(s1, 12L)))
        Unit
    }
    fun setVector4Parameter(key: String, value0: windows.foundation.numerics.Vector4): Unit = memScoped {
        val h0 = hstringOf(key)
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiICompositionAnimation_16(ptr, h0, byValue(s1, 16L)))
        Unit
    }
    fun setBooleanParameter(key: String, value0: Boolean): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiICompositionAnimation2_6(query(this@CompositionAnimation.ptr, guidOf(0x369b603eu, 0xa80fu, 0x4948u, 0x93e3ed23fb38c6cbuL)), h0, (if (value0) 1 else 0).toUByte()))
        Unit
    }
    var target: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionAnimation2_7(query(this@CompositionAnimation.ptr, guidOf(0x369b603eu, 0xa80fu, 0x4948u, 0x93e3ed23fb38c6cbuL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICompositionAnimation2_8(query(this@CompositionAnimation.ptr, guidOf(0x369b603eu, 0xa80fu, 0x4948u, 0x93e3ed23fb38c6cbuL)), h0))
        }
    val initialValueExpressions: windows.ui.composition.InitialValueExpressionCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionAnimation3_6(query(this@CompositionAnimation.ptr, guidOf(0xd51e030du, 0x7da4u, 0x4bd7u, 0xbc2df4517529f43auL)), out.ptr))
        out.value?.let { windows.ui.composition.InitialValueExpressionCollection(it) }
    }
    fun setExpressionReferenceParameter(parameterName: String, source: Inspectable?): Unit = memScoped {
        val h0 = hstringOf(parameterName)
        val q1 = source?.let { query(it.ptr, guidOf(0xe7141e0au, 0x4b8u, 0x4fc5u, 0xa4dc195392e57807uL)) }
        checkHresult(abiICompositionAnimation4_6(query(this@CompositionAnimation.ptr, guidOf(0x770137beu, 0x76bcu, 0x4e23u, 0xbfedfe9cc20f6ec9uL)), h0, q1))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x464c4c2cu, 0x1caau, 0x4061u, 0x9b40e13fde1503cauL)
    }
}

private fun abiICompositionAnimationGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionAnimationGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionAnimationGroup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionAnimationGroup_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_CompositionAnimation: CValue<GUID> get() = guidOf(0x98efbe55u, 0xa66u, 0x556au, 0x9adc4ab59c696846uL)

private fun abiIIterator_1_6_20679(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_20680(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_20681(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_CompositionAnimation(ptr: COpaquePointer) : ComIterator<windows.ui.composition.CompositionAnimation?>(ptr) {
    override val current: windows.ui.composition.CompositionAnimation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_20679(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionAnimation(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_20680(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_20681(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98efbe55u, 0xa66u, 0x556au, 0x9adc4ab59c696846uL)
    }
}

private fun abiIIterable_1_6_20682(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompositionAnimationGroup(ptr: COpaquePointer) : ComIterable<windows.ui.composition.CompositionAnimation?>(ptr) {
    val count: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionAnimationGroup_6(ptr, out.ptr))
        out.value
    }
    fun add(value0: windows.ui.composition.CompositionAnimation?): Unit = memScoped {
        checkHresult(abiICompositionAnimationGroup_7(ptr, value0?.ptr))
        Unit
    }
    fun remove(value0: windows.ui.composition.CompositionAnimation?): Unit = memScoped {
        checkHresult(abiICompositionAnimationGroup_8(ptr, value0?.ptr))
        Unit
    }
    fun removeAll(): Unit = memScoped {
        checkHresult(abiICompositionAnimationGroup_9(ptr))
        Unit
    }
    override fun first(): windows.ui.composition.IIterator_CompositionAnimation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_20682(query(this@CompositionAnimationGroup.ptr, guidOf(0xcb59942u, 0xc6f3u, 0x585fu, 0x9a92b47e8dd38ebfuL)), out.ptr))
        out.value?.let { windows.ui.composition.IIterator_CompositionAnimation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e7cc90cu, 0xcd14u, 0x4e07u, 0x8a55c72527aabdacuL)
    }
}

class CompositionBackdropBrush(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5acae58u, 0x3898u, 0x499eu, 0x8d7f224e91286a5duL)
    }
}

object CompositionBackfaceVisibility {
    const val Inherit: Int = 0
    const val Visible: Int = 1
    const val Hidden: Int = 2
}

class CompositionBatchCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd00dad0u, 0x9464u, 0x450au, 0xa5622e2698b0a812uL)
    }
}

object CompositionBatchTypes {
    const val None: Int = 0
    const val Animation: Int = 1
    const val Effect: Int = 2
    const val InfiniteAnimation: Int = 4
    const val AllAnimations: Int = 5
}

object CompositionBitmapInterpolationMode {
    const val NearestNeighbor: Int = 0
    const val Linear: Int = 1
    const val MagLinearMinLinearMipLinear: Int = 2
    const val MagLinearMinLinearMipNearest: Int = 3
    const val MagLinearMinNearestMipLinear: Int = 4
    const val MagLinearMinNearestMipNearest: Int = 5
    const val MagNearestMinLinearMipLinear: Int = 6
    const val MagNearestMinLinearMipNearest: Int = 7
    const val MagNearestMinNearestMipLinear: Int = 8
    const val MagNearestMinNearestMipNearest: Int = 9
}

object CompositionBorderMode {
    const val Inherit: Int = 0
    const val Soft: Int = 1
    const val Hard: Int = 2
}

class CompositionBrush(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab0d7608u, 0x30c0u, 0x40e9u, 0xb568b60a6bd1fb46uL)
    }
}

private fun abiICompositionCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionCapabilitiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompositionCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    fun areEffectsSupported(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICompositionCapabilities_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun areEffectsFast(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICompositionCapabilities_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun onChanged(handler: (windows.ui.composition.CompositionCapabilities?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x6e8cc6f4u, 0x6cf5u, 0x5994u, 0x9447726171236ea8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.composition.CompositionCapabilities(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8253353eu, 0xb517u, 0x48bcu, 0xb1e84b3561a2e181uL)
        fun getForCurrentView(): windows.ui.composition.CompositionCapabilities? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositionCapabilitiesStatics_6(factory("Windows.UI.Composition.CompositionCapabilities", guidOf(0xf7b7a86eu, 0x6416u, 0x49e5u, 0x8ddfafe949e20562uL)), out.ptr))
            out.value?.let { windows.ui.composition.CompositionCapabilities(it) }
        }
    
    }
}

private fun abiICompositionClip2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionClip2_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionClip2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionClip2_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionClip2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionClip2_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionClip2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionClip2_13(self: COpaquePointer?, a0: Float): Int = method(self, 13).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionClip2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionClip2_15(self: COpaquePointer?, a0: Float): Int = method(self, 15).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionClip2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionClip2_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionClip2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionClip2_19(self: COpaquePointer?, a0: Long): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class CompositionClip(ptr: COpaquePointer) : Inspectable(ptr) {
    var anchorPoint: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionClip2_6(query(this@CompositionClip.ptr, guidOf(0x5893e069u, 0x3516u, 0x40e1u, 0x89e05ba924927235uL)), out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionClip2_7(query(this@CompositionClip.ptr, guidOf(0x5893e069u, 0x3516u, 0x40e1u, 0x89e05ba924927235uL)), byValue(s0, 8L)))
        }
    var centerPoint: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionClip2_8(query(this@CompositionClip.ptr, guidOf(0x5893e069u, 0x3516u, 0x40e1u, 0x89e05ba924927235uL)), out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionClip2_9(query(this@CompositionClip.ptr, guidOf(0x5893e069u, 0x3516u, 0x40e1u, 0x89e05ba924927235uL)), byValue(s0, 8L)))
        }
    var offset: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionClip2_10(query(this@CompositionClip.ptr, guidOf(0x5893e069u, 0x3516u, 0x40e1u, 0x89e05ba924927235uL)), out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionClip2_11(query(this@CompositionClip.ptr, guidOf(0x5893e069u, 0x3516u, 0x40e1u, 0x89e05ba924927235uL)), byValue(s0, 8L)))
        }
    var rotationAngle: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionClip2_12(query(this@CompositionClip.ptr, guidOf(0x5893e069u, 0x3516u, 0x40e1u, 0x89e05ba924927235uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionClip2_13(query(this@CompositionClip.ptr, guidOf(0x5893e069u, 0x3516u, 0x40e1u, 0x89e05ba924927235uL)), value))
        }
    var rotationAngleInDegrees: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionClip2_14(query(this@CompositionClip.ptr, guidOf(0x5893e069u, 0x3516u, 0x40e1u, 0x89e05ba924927235uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionClip2_15(query(this@CompositionClip.ptr, guidOf(0x5893e069u, 0x3516u, 0x40e1u, 0x89e05ba924927235uL)), value))
        }
    var scale: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionClip2_16(query(this@CompositionClip.ptr, guidOf(0x5893e069u, 0x3516u, 0x40e1u, 0x89e05ba924927235uL)), out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionClip2_17(query(this@CompositionClip.ptr, guidOf(0x5893e069u, 0x3516u, 0x40e1u, 0x89e05ba924927235uL)), byValue(s0, 8L)))
        }
    var transformMatrix: windows.foundation.numerics.Matrix3x2
        get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiICompositionClip2_18(query(this@CompositionClip.ptr, guidOf(0x5893e069u, 0x3516u, 0x40e1u, 0x89e05ba924927235uL)), out))
        windows.foundation.numerics.Matrix3x2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(3)
            value.write(s0)
            checkHresult(abiICompositionClip2_19(query(this@CompositionClip.ptr, guidOf(0x5893e069u, 0x3516u, 0x40e1u, 0x89e05ba924927235uL)), byValue(s0, 24L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ccd2a52u, 0xcfc7u, 0x4aceu, 0x9983146bb8eb6a3cuL)
    }
}

private fun abiICompositionColorBrush_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionColorBrush_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class CompositionColorBrush(ptr: COpaquePointer) : Inspectable(ptr) {
    var color: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionColorBrush_6(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionColorBrush_7(ptr, byValue(s0, 4L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b264c5eu, 0xbf35u, 0x4831u, 0x8642cf70c20fff2fuL)
    }
}

private fun abiICompositionColorGradientStop_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionColorGradientStop_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionColorGradientStop_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionColorGradientStop_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class CompositionColorGradientStop(ptr: COpaquePointer) : Inspectable(ptr) {
    var color: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionColorGradientStop_6(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionColorGradientStop_7(ptr, byValue(s0, 4L)))
        }
    var offset: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionColorGradientStop_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionColorGradientStop_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f00ca92u, 0xc801u, 0x4e41u, 0x9a8fa53e20f57778uL)
    }
}

val IID_IIterator_CompositionColorGradientStop: CValue<GUID> get() = guidOf(0x746a0f51u, 0x47f4u, 0x5395u, 0x8edd8ae1e93a8183uL)

class IIterator_CompositionColorGradientStop(ptr: COpaquePointer) : ComIterator<windows.ui.composition.CompositionColorGradientStop?>(ptr) {
    override val current: windows.ui.composition.CompositionColorGradientStop? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_20679(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionColorGradientStop(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_20680(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_20681(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x746a0f51u, 0x47f4u, 0x5395u, 0x8edd8ae1e93a8183uL)
    }
}

private fun abiIVector_1_6_20706(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_20707(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_CompositionColorGradientStop: CValue<GUID> get() = guidOf(0x801d95c7u, 0x7ce2u, 0x55d7u, 0xa62f2ff94c544034uL)

private fun abiIVectorView_1_6_20708(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_20709(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_CompositionColorGradientStop(ptr: COpaquePointer) : ComVector<windows.ui.composition.CompositionColorGradientStop?>(ptr) {
    override operator fun get(index: UInt): windows.ui.composition.CompositionColorGradientStop? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_20708(ptr, index, out.ptr))
        out.value?.let { windows.ui.composition.CompositionColorGradientStop(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_20709(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x801d95c7u, 0x7ce2u, 0x55d7u, 0xa62f2ff94c544034uL)
    }
}

private fun abiIVector_1_8_20710(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_20711(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_20712(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_20713(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_20714(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_20715(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_20716(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class CompositionColorGradientStopCollection(ptr: COpaquePointer) : ComVector<windows.ui.composition.CompositionColorGradientStop?>(ptr) {
    fun first(): windows.ui.composition.IIterator_CompositionColorGradientStop? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_20682(query(this@CompositionColorGradientStopCollection.ptr, guidOf(0xf2cfac1u, 0xcdbcu, 0x5c4eu, 0xa7d2a3914fb63426uL)), out.ptr))
        out.value?.let { windows.ui.composition.IIterator_CompositionColorGradientStop(it) }
    }
    override operator fun get(index: UInt): windows.ui.composition.CompositionColorGradientStop? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_20706(query(this@CompositionColorGradientStopCollection.ptr, guidOf(0xbf2e107eu, 0xf3dbu, 0x56cdu, 0x91edc1129406d552uL)), index, out.ptr))
        out.value?.let { windows.ui.composition.CompositionColorGradientStop(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_20707(query(this@CompositionColorGradientStopCollection.ptr, guidOf(0xbf2e107eu, 0xf3dbu, 0x56cdu, 0x91edc1129406d552uL)), out.ptr))
        out.value
    }
    fun getView(): windows.ui.composition.IVectorView_CompositionColorGradientStop? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_20710(query(this@CompositionColorGradientStopCollection.ptr, guidOf(0xbf2e107eu, 0xf3dbu, 0x56cdu, 0x91edc1129406d552uL)), out.ptr))
        out.value?.let { windows.ui.composition.IVectorView_CompositionColorGradientStop(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.composition.CompositionColorGradientStop?): Unit = memScoped {
        checkHresult(abiIVector_1_10_20711(query(this@CompositionColorGradientStopCollection.ptr, guidOf(0xbf2e107eu, 0xf3dbu, 0x56cdu, 0x91edc1129406d552uL)), index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.composition.CompositionColorGradientStop?): Unit = memScoped {
        checkHresult(abiIVector_1_11_20712(query(this@CompositionColorGradientStopCollection.ptr, guidOf(0xbf2e107eu, 0xf3dbu, 0x56cdu, 0x91edc1129406d552uL)), index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_20713(query(this@CompositionColorGradientStopCollection.ptr, guidOf(0xbf2e107eu, 0xf3dbu, 0x56cdu, 0x91edc1129406d552uL)), index))
        Unit
    }
    fun append(value0: windows.ui.composition.CompositionColorGradientStop?): Unit = memScoped {
        checkHresult(abiIVector_1_13_20714(query(this@CompositionColorGradientStopCollection.ptr, guidOf(0xbf2e107eu, 0xf3dbu, 0x56cdu, 0x91edc1129406d552uL)), value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_20715(query(this@CompositionColorGradientStopCollection.ptr, guidOf(0xbf2e107eu, 0xf3dbu, 0x56cdu, 0x91edc1129406d552uL))))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_20716(query(this@CompositionColorGradientStopCollection.ptr, guidOf(0xbf2e107eu, 0xf3dbu, 0x56cdu, 0x91edc1129406d552uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f1d20ecu, 0x7b04u, 0x4b1du, 0x90bc9fa32c0cfd26uL)
    }
}

object CompositionColorSpace {
    const val Auto: Int = 0
    const val Hsl: Int = 1
    const val Rgb: Int = 2
    const val HslLinear: Int = 3
    const val RgbLinear: Int = 4
}

private fun abiICompositionCommitBatch_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionCommitBatch_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompositionCommitBatch(ptr: COpaquePointer) : Inspectable(ptr) {
    val isActive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICompositionCommitBatch_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isEnded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICompositionCommitBatch_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun onCompleted(handler: (Inspectable?, windows.ui.composition.CompositionBatchCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x9df03456u, 0x3383u, 0x508bu, 0x9c75ee840a7e1a39uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.composition.CompositionBatchCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd00dad0u, 0xca07u, 0x4400u, 0x8c8ecb5db08559ccuL)
    }
}

object CompositionCompositeMode {
    const val Inherit: Int = 0
    const val SourceOver: Int = 1
    const val DestinationInvert: Int = 2
    const val MinBlend: Int = 3
}

private fun abiICompositionContainerShape_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompositionContainerShape(ptr: COpaquePointer) : Inspectable(ptr) {
    val shapes: windows.ui.composition.CompositionShapeCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionContainerShape_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionShapeCollection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f5e859bu, 0x2e5bu, 0x44a8u, 0x982caa0f69c16059uL)
    }
}

private fun abiICompositionDrawingSurface_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionDrawingSurface_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionDrawingSurface_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionDrawingSurface2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionDrawingSurface2_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionDrawingSurface2_8(self: COpaquePointer?, a0: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionDrawingSurface2_9(self: COpaquePointer?, a0: Long, a1: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, a1)

private fun abiICompositionDrawingSurface2_10(self: COpaquePointer?, a0: Long, a1: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, a1)

private fun abiICompositionDrawingSurface2_11(self: COpaquePointer?, a0: Long, a1: Long, a2: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, a2)

class CompositionDrawingSurface(ptr: COpaquePointer) : Inspectable(ptr) {
    val alphaMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionDrawingSurface_6(ptr, out.ptr))
        out.value
    }
    val pixelFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionDrawingSurface_7(ptr, out.ptr))
        out.value
    }
    val size: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionDrawingSurface_8(ptr, out))
        windows.foundation.Size.read(out)
    }
    val sizeInt32: windows.graphics.SizeInt32 get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionDrawingSurface2_6(query(this@CompositionDrawingSurface.ptr, guidOf(0xfad0e88bu, 0xe354u, 0x44e8u, 0x8e3dc4880d5a213fuL)), out))
        windows.graphics.SizeInt32.read(out)
    }
    fun resize(sizePixels: windows.graphics.SizeInt32): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        sizePixels.write(s0)
        checkHresult(abiICompositionDrawingSurface2_7(query(this@CompositionDrawingSurface.ptr, guidOf(0xfad0e88bu, 0xe354u, 0x44e8u, 0x8e3dc4880d5a213fuL)), byValue(s0, 8L)))
        Unit
    }
    fun scroll(offset: windows.graphics.PointInt32): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        offset.write(s0)
        checkHresult(abiICompositionDrawingSurface2_8(query(this@CompositionDrawingSurface.ptr, guidOf(0xfad0e88bu, 0xe354u, 0x44e8u, 0x8e3dc4880d5a213fuL)), byValue(s0, 8L)))
        Unit
    }
    fun scroll(offset: windows.graphics.PointInt32, scrollRect: windows.graphics.RectInt32): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        offset.write(s0)
        val s1 = allocArray<LongVar>(2)
        scrollRect.write(s1)
        checkHresult(abiICompositionDrawingSurface2_9(query(this@CompositionDrawingSurface.ptr, guidOf(0xfad0e88bu, 0xe354u, 0x44e8u, 0x8e3dc4880d5a213fuL)), byValue(s0, 8L), byValue(s1, 16L)))
        Unit
    }
    fun scrollWithClip(offset: windows.graphics.PointInt32, clipRect: windows.graphics.RectInt32): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        offset.write(s0)
        val s1 = allocArray<LongVar>(2)
        clipRect.write(s1)
        checkHresult(abiICompositionDrawingSurface2_10(query(this@CompositionDrawingSurface.ptr, guidOf(0xfad0e88bu, 0xe354u, 0x44e8u, 0x8e3dc4880d5a213fuL)), byValue(s0, 8L), byValue(s1, 16L)))
        Unit
    }
    fun scrollWithClip(offset: windows.graphics.PointInt32, clipRect: windows.graphics.RectInt32, scrollRect: windows.graphics.RectInt32): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        offset.write(s0)
        val s1 = allocArray<LongVar>(2)
        clipRect.write(s1)
        val s2 = allocArray<LongVar>(2)
        scrollRect.write(s2)
        checkHresult(abiICompositionDrawingSurface2_11(query(this@CompositionDrawingSurface.ptr, guidOf(0xfad0e88bu, 0xe354u, 0x44e8u, 0x8e3dc4880d5a213fuL)), byValue(s0, 8L), byValue(s1, 16L), byValue(s2, 16L)))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa166c300u, 0xfad0u, 0x4d11u, 0x9e67e433162ff49euL)
    }
}

object CompositionDropShadowSourcePolicy {
    const val Default: Int = 0
    const val InheritFromVisualContent: Int = 1
}

private fun abiICompositionEasingFunctionStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiICompositionEasingFunctionStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompositionEasingFunctionStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompositionEasingFunctionStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiICompositionEasingFunctionStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Float, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Float, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiICompositionEasingFunctionStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Float, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Int, Float, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4))

private fun abiICompositionEasingFunctionStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiICompositionEasingFunctionStatics_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Float, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Int, Float, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4))

private fun abiICompositionEasingFunctionStatics_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Float, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Float, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiICompositionEasingFunctionStatics_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Float, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Float, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiICompositionEasingFunctionStatics_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class CompositionEasingFunction(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5145e356u, 0xbf79u, 0x4ea8u, 0x8cc26b5b472e6c9auL)
        fun createCubicBezierEasingFunction(owner: windows.ui.composition.Compositor?, controlPoint1: windows.foundation.numerics.Vector2, controlPoint2: windows.foundation.numerics.Vector2): windows.ui.composition.CubicBezierEasingFunction? = memScoped {
            val s1 = allocArray<LongVar>(1)
            controlPoint1.write(s1)
            val s2 = allocArray<LongVar>(1)
            controlPoint2.write(s2)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositionEasingFunctionStatics_6(factory("Windows.UI.Composition.CompositionEasingFunction", guidOf(0x17a766b6u, 0x2936u, 0x53eau, 0xb5afc642f4a61083uL)), owner?.ptr, byValue(s1, 8L), byValue(s2, 8L), out.ptr))
            out.value?.let { windows.ui.composition.CubicBezierEasingFunction(it) }
        }
    
        fun createLinearEasingFunction(owner: windows.ui.composition.Compositor?): windows.ui.composition.LinearEasingFunction? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositionEasingFunctionStatics_7(factory("Windows.UI.Composition.CompositionEasingFunction", guidOf(0x17a766b6u, 0x2936u, 0x53eau, 0xb5afc642f4a61083uL)), owner?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.LinearEasingFunction(it) }
        }
    
        fun createStepEasingFunction(owner: windows.ui.composition.Compositor?): windows.ui.composition.StepEasingFunction? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositionEasingFunctionStatics_8(factory("Windows.UI.Composition.CompositionEasingFunction", guidOf(0x17a766b6u, 0x2936u, 0x53eau, 0xb5afc642f4a61083uL)), owner?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.StepEasingFunction(it) }
        }
    
        fun createStepEasingFunction(owner: windows.ui.composition.Compositor?, stepCount: Int): windows.ui.composition.StepEasingFunction? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositionEasingFunctionStatics_9(factory("Windows.UI.Composition.CompositionEasingFunction", guidOf(0x17a766b6u, 0x2936u, 0x53eau, 0xb5afc642f4a61083uL)), owner?.ptr, stepCount, out.ptr))
            out.value?.let { windows.ui.composition.StepEasingFunction(it) }
        }
    
        fun createBackEasingFunction(owner: windows.ui.composition.Compositor?, mode: Int, amplitude: Float): windows.ui.composition.BackEasingFunction? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositionEasingFunctionStatics_10(factory("Windows.UI.Composition.CompositionEasingFunction", guidOf(0x17a766b6u, 0x2936u, 0x53eau, 0xb5afc642f4a61083uL)), owner?.ptr, mode, amplitude, out.ptr))
            out.value?.let { windows.ui.composition.BackEasingFunction(it) }
        }
    
        fun createBounceEasingFunction(owner: windows.ui.composition.Compositor?, mode: Int, bounces: Int, bounciness: Float): windows.ui.composition.BounceEasingFunction? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositionEasingFunctionStatics_11(factory("Windows.UI.Composition.CompositionEasingFunction", guidOf(0x17a766b6u, 0x2936u, 0x53eau, 0xb5afc642f4a61083uL)), owner?.ptr, mode, bounces, bounciness, out.ptr))
            out.value?.let { windows.ui.composition.BounceEasingFunction(it) }
        }
    
        fun createCircleEasingFunction(owner: windows.ui.composition.Compositor?, mode: Int): windows.ui.composition.CircleEasingFunction? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositionEasingFunctionStatics_12(factory("Windows.UI.Composition.CompositionEasingFunction", guidOf(0x17a766b6u, 0x2936u, 0x53eau, 0xb5afc642f4a61083uL)), owner?.ptr, mode, out.ptr))
            out.value?.let { windows.ui.composition.CircleEasingFunction(it) }
        }
    
        fun createElasticEasingFunction(owner: windows.ui.composition.Compositor?, mode: Int, oscillations: Int, springiness: Float): windows.ui.composition.ElasticEasingFunction? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositionEasingFunctionStatics_13(factory("Windows.UI.Composition.CompositionEasingFunction", guidOf(0x17a766b6u, 0x2936u, 0x53eau, 0xb5afc642f4a61083uL)), owner?.ptr, mode, oscillations, springiness, out.ptr))
            out.value?.let { windows.ui.composition.ElasticEasingFunction(it) }
        }
    
        fun createExponentialEasingFunction(owner: windows.ui.composition.Compositor?, mode: Int, exponent: Float): windows.ui.composition.ExponentialEasingFunction? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositionEasingFunctionStatics_14(factory("Windows.UI.Composition.CompositionEasingFunction", guidOf(0x17a766b6u, 0x2936u, 0x53eau, 0xb5afc642f4a61083uL)), owner?.ptr, mode, exponent, out.ptr))
            out.value?.let { windows.ui.composition.ExponentialEasingFunction(it) }
        }
    
        fun createPowerEasingFunction(owner: windows.ui.composition.Compositor?, mode: Int, power: Float): windows.ui.composition.PowerEasingFunction? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositionEasingFunctionStatics_15(factory("Windows.UI.Composition.CompositionEasingFunction", guidOf(0x17a766b6u, 0x2936u, 0x53eau, 0xb5afc642f4a61083uL)), owner?.ptr, mode, power, out.ptr))
            out.value?.let { windows.ui.composition.PowerEasingFunction(it) }
        }
    
        fun createSineEasingFunction(owner: windows.ui.composition.Compositor?, mode: Int): windows.ui.composition.SineEasingFunction? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositionEasingFunctionStatics_16(factory("Windows.UI.Composition.CompositionEasingFunction", guidOf(0x17a766b6u, 0x2936u, 0x53eau, 0xb5afc642f4a61083uL)), owner?.ptr, mode, out.ptr))
            out.value?.let { windows.ui.composition.SineEasingFunction(it) }
        }
    
    }
}

object CompositionEasingFunctionMode {
    const val In: Int = 0
    const val Out: Int = 1
    const val InOut: Int = 2
}

private fun abiICompositionEffectBrush_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompositionEffectBrush_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CompositionEffectBrush(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getSourceParameter(name: String): windows.ui.composition.CompositionBrush? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionEffectBrush_6(ptr, h0, out.ptr))
        out.value?.let { windows.ui.composition.CompositionBrush(it) }
    }
    fun setSourceParameter(name: String, source: windows.ui.composition.CompositionBrush?): Unit = memScoped {
        val h0 = hstringOf(name)
        checkHresult(abiICompositionEffectBrush_7(ptr, h0, source?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf7f795eu, 0x83ccu, 0x44bfu, 0xa4473e3c071789ecuL)
    }
}

private fun abiICompositionEffectFactory_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionEffectFactory_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionEffectFactory_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompositionEffectFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createBrush(): windows.ui.composition.CompositionEffectBrush? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionEffectFactory_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionEffectBrush(it) }
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionEffectFactory_7(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val loadStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionEffectFactory_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe5624afu, 0xba7eu, 0x4510u, 0x985041c0b4ff74dfuL)
    }
}

object CompositionEffectFactoryLoadStatus {
    const val Success: Int = 0
    const val EffectTooComplex: Int = 1
    const val Pending: Int = 2
    const val Other: Int = -1
}

private fun abiICompositionEffectSourceParameter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionEffectSourceParameterFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CompositionEffectSourceParameter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(name: String) : this(newCompositionEffectSourceParameter0(name))
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionEffectSourceParameter_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x858ab13au, 0x3292u, 0x4e4eu, 0xb3bb2b6c6544a6eeuL)
    }
}

private fun newCompositionEffectSourceParameter0(name: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICompositionEffectSourceParameterFactory_6(factory("Windows.UI.Composition.CompositionEffectSourceParameter", guidOf(0xb3d9f276u, 0xaba3u, 0x4724u, 0xacf3d0397464db1cuL)), h0, out.ptr))
    out.value!!
}

private fun abiICompositionEllipseGeometry_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionEllipseGeometry_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionEllipseGeometry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionEllipseGeometry_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class CompositionEllipseGeometry(ptr: COpaquePointer) : Inspectable(ptr) {
    var center: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionEllipseGeometry_6(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionEllipseGeometry_7(ptr, byValue(s0, 8L)))
        }
    var radius: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionEllipseGeometry_8(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionEllipseGeometry_9(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4801f884u, 0xf6adu, 0x4b93u, 0xafa9897b64e57b1fuL)
    }
}

private fun abiICompositionGeometricClip_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionGeometricClip_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionGeometricClip_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionGeometricClip_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompositionGeometricClip(ptr: COpaquePointer) : Inspectable(ptr) {
    var geometry: windows.ui.composition.CompositionGeometry?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionGeometricClip_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionGeometry(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionGeometricClip_7(ptr, value?.ptr))
        }
    var viewBox: windows.ui.composition.CompositionViewBox?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionGeometricClip_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionViewBox(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionGeometricClip_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc840b581u, 0x81c9u, 0x4444u, 0xa2c1ccaece3a50e5uL)
    }
}

private fun abiICompositionGeometry_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionGeometry_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionGeometry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionGeometry_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionGeometry_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionGeometry_11(self: COpaquePointer?, a0: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class CompositionGeometry(ptr: COpaquePointer) : Inspectable(ptr) {
    var trimEnd: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionGeometry_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionGeometry_7(ptr, value))
        }
    var trimOffset: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionGeometry_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionGeometry_9(ptr, value))
        }
    var trimStart: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionGeometry_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionGeometry_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe985217cu, 0x6a17u, 0x4207u, 0xabd85fd3dd612a9duL)
    }
}

object CompositionGetValueStatus {
    const val Succeeded: Int = 0
    const val TypeMismatch: Int = 1
    const val NotFound: Int = 2
}

private fun abiICompositionGradientBrush_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionGradientBrush_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionGradientBrush_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionGradientBrush_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionGradientBrush_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionGradientBrush_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionGradientBrush_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICompositionGradientBrush_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionGradientBrush_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICompositionGradientBrush_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionGradientBrush_16(self: COpaquePointer?, a0: Long): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionGradientBrush_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionGradientBrush_18(self: COpaquePointer?, a0: Float): Int = method(self, 18).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionGradientBrush_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionGradientBrush_20(self: COpaquePointer?, a0: Float): Int = method(self, 20).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionGradientBrush_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionGradientBrush_22(self: COpaquePointer?, a0: Long): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionGradientBrush_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionGradientBrush_24(self: COpaquePointer?, a0: Long): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionGradientBrush2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionGradientBrush2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class CompositionGradientBrush(ptr: COpaquePointer) : Inspectable(ptr) {
    var anchorPoint: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionGradientBrush_6(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionGradientBrush_7(ptr, byValue(s0, 8L)))
        }
    var centerPoint: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionGradientBrush_8(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionGradientBrush_9(ptr, byValue(s0, 8L)))
        }
    val colorStops: windows.ui.composition.CompositionColorGradientStopCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionGradientBrush_10(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionColorGradientStopCollection(it) }
    }
    var extendMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionGradientBrush_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionGradientBrush_12(ptr, value))
        }
    var interpolationSpace: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionGradientBrush_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionGradientBrush_14(ptr, value))
        }
    var offset: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionGradientBrush_15(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionGradientBrush_16(ptr, byValue(s0, 8L)))
        }
    var rotationAngle: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionGradientBrush_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionGradientBrush_18(ptr, value))
        }
    var rotationAngleInDegrees: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionGradientBrush_19(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionGradientBrush_20(ptr, value))
        }
    var scale: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionGradientBrush_21(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionGradientBrush_22(ptr, byValue(s0, 8L)))
        }
    var transformMatrix: windows.foundation.numerics.Matrix3x2
        get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiICompositionGradientBrush_23(ptr, out))
        windows.foundation.numerics.Matrix3x2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(3)
            value.write(s0)
            checkHresult(abiICompositionGradientBrush_24(ptr, byValue(s0, 24L)))
        }
    var mappingMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionGradientBrush2_6(query(this@CompositionGradientBrush.ptr, guidOf(0x899dd5a1u, 0xb4c7u, 0x4b33u, 0xa1b6264addc26d10uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionGradientBrush2_7(query(this@CompositionGradientBrush.ptr, guidOf(0x899dd5a1u, 0xb4c7u, 0x4b33u, 0xa1b6264addc26d10uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d9709e0u, 0xffc6u, 0x4c0eu, 0xa9ab34144d4c9098uL)
    }
}

object CompositionGradientExtendMode {
    const val Clamp: Int = 0
    const val Wrap: Int = 1
    const val Mirror: Int = 2
}

private fun abiICompositionGraphicsDevice_6(self: COpaquePointer?, a0: Long, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiICompositionGraphicsDevice2_6(self: COpaquePointer?, a0: Long, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiICompositionGraphicsDevice2_7(self: COpaquePointer?, a0: Long, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiICompositionGraphicsDevice3_6(self: COpaquePointer?, a0: Long, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiICompositionGraphicsDevice3_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperation_ICompositionSurface: CValue<GUID> get() = guidOf(0x66613cddu, 0x5076u, 0x50d6u, 0xab32ba76df49c410uL)

private fun abiICompositionGraphicsDevice4_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int, a3: Int, a4: Float, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Int, Float, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, a4, address(a5))

class CompositionGraphicsDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createDrawingSurface(sizePixels: windows.foundation.Size, pixelFormat: Int, alphaMode: Int): windows.ui.composition.CompositionDrawingSurface? = memScoped {
        val s0 = allocArray<LongVar>(1)
        sizePixels.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionGraphicsDevice_6(ptr, byValue(s0, 8L), pixelFormat, alphaMode, out.ptr))
        out.value?.let { windows.ui.composition.CompositionDrawingSurface(it) }
    }
    fun onRenderingDeviceReplaced(handler: (windows.ui.composition.CompositionGraphicsDevice?, windows.ui.composition.RenderingDeviceReplacedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x259b32beu, 0xbd06u, 0x53c2u, 0xbd5189e8e0f9e239uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.composition.CompositionGraphicsDevice(it) }
            val p1 = lent(a1) { windows.ui.composition.RenderingDeviceReplacedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun createDrawingSurface2(sizePixels: windows.graphics.SizeInt32, pixelFormat: Int, alphaMode: Int): windows.ui.composition.CompositionDrawingSurface? = memScoped {
        val s0 = allocArray<LongVar>(1)
        sizePixels.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionGraphicsDevice2_6(query(this@CompositionGraphicsDevice.ptr, guidOf(0xfb8bdf6u, 0xc0f0u, 0x4bccu, 0x9fb8084982490d7duL)), byValue(s0, 8L), pixelFormat, alphaMode, out.ptr))
        out.value?.let { windows.ui.composition.CompositionDrawingSurface(it) }
    }
    fun createVirtualDrawingSurface(sizePixels: windows.graphics.SizeInt32, pixelFormat: Int, alphaMode: Int): windows.ui.composition.CompositionVirtualDrawingSurface? = memScoped {
        val s0 = allocArray<LongVar>(1)
        sizePixels.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionGraphicsDevice2_7(query(this@CompositionGraphicsDevice.ptr, guidOf(0xfb8bdf6u, 0xc0f0u, 0x4bccu, 0x9fb8084982490d7duL)), byValue(s0, 8L), pixelFormat, alphaMode, out.ptr))
        out.value?.let { windows.ui.composition.CompositionVirtualDrawingSurface(it) }
    }
    fun createMipmapSurface(sizePixels: windows.graphics.SizeInt32, pixelFormat: Int, alphaMode: Int): windows.ui.composition.CompositionMipmapSurface? = memScoped {
        val s0 = allocArray<LongVar>(1)
        sizePixels.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionGraphicsDevice3_6(query(this@CompositionGraphicsDevice.ptr, guidOf(0x37f67514u, 0xd3efu, 0x49d1u, 0xb69d0d8eabeb3626uL)), byValue(s0, 8L), pixelFormat, alphaMode, out.ptr))
        out.value?.let { windows.ui.composition.CompositionMipmapSurface(it) }
    }
    fun trim(): Unit = memScoped {
        checkHresult(abiICompositionGraphicsDevice3_7(query(this@CompositionGraphicsDevice.ptr, guidOf(0x37f67514u, 0xd3efu, 0x49d1u, 0xb69d0d8eabeb3626uL))))
        Unit
    }
    suspend fun captureAsync(captureVisual: windows.ui.composition.Visual?, size: windows.graphics.SizeInt32, pixelFormat: Int, alphaMode: Int, sdrBoost: Float): windows.ui.composition.ICompositionSurface? {
        val operation = memScoped {
            val s1 = allocArray<LongVar>(1)
            size.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositionGraphicsDevice4_6(query(this@CompositionGraphicsDevice.ptr, guidOf(0x5a73bff9u, 0xa97fu, 0x4cf5u, 0xba4698ef358e71b1uL)), captureVisual?.ptr, byValue(s1, 8L), pixelFormat, alphaMode, sdrBoost, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdaf572eeu, 0x35au, 0x594cu, 0xb01384bd618853ccuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.composition.ICompositionSurface(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb22c6e1u, 0x80a2u, 0x4667u, 0x9936dbeaf6eefe95uL)
    }
}

private fun abiICompositionLight_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionLight2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionLight3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionLight3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class CompositionLight(ptr: COpaquePointer) : Inspectable(ptr) {
    val targets: windows.ui.composition.VisualUnorderedCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionLight_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.VisualUnorderedCollection(it) }
    }
    val exclusionsFromTargets: windows.ui.composition.VisualUnorderedCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionLight2_6(query(this@CompositionLight.ptr, guidOf(0xa7bcda72u, 0xf35du, 0x425du, 0x9b9823f4205f6669uL)), out.ptr))
        out.value?.let { windows.ui.composition.VisualUnorderedCollection(it) }
    }
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICompositionLight3_6(query(this@CompositionLight.ptr, guidOf(0x4b0b00e4u, 0xdf07u, 0x4959u, 0xb7a44f7e4233f838uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICompositionLight3_7(query(this@CompositionLight.ptr, guidOf(0x4b0b00e4u, 0xdf07u, 0x4959u, 0xb7a44f7e4233f838uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41a6d7c2u, 0x2e5du, 0x4bc1u, 0xb09e8f0a03e3d8d3uL)
    }
}

private fun abiICompositionLineGeometry_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionLineGeometry_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionLineGeometry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionLineGeometry_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class CompositionLineGeometry(ptr: COpaquePointer) : Inspectable(ptr) {
    var start: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionLineGeometry_6(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionLineGeometry_7(ptr, byValue(s0, 8L)))
        }
    var end: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionLineGeometry_8(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionLineGeometry_9(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdd7615a4u, 0xc9au, 0x4b67u, 0x8dce440a5bf9cdecuL)
    }
}

private fun abiICompositionLinearGradientBrush_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionLinearGradientBrush_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionLinearGradientBrush_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionLinearGradientBrush_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class CompositionLinearGradientBrush(ptr: COpaquePointer) : Inspectable(ptr) {
    var endPoint: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionLinearGradientBrush_6(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionLinearGradientBrush_7(ptr, byValue(s0, 8L)))
        }
    var startPoint: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionLinearGradientBrush_8(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionLinearGradientBrush_9(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x983bc519u, 0xa9dbu, 0x413cu, 0xa2d82a9056fc525euL)
    }
}

object CompositionMappingMode {
    const val Absolute: Int = 0
    const val Relative: Int = 1
}

private fun abiICompositionMaskBrush_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionMaskBrush_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionMaskBrush_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionMaskBrush_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompositionMaskBrush(ptr: COpaquePointer) : Inspectable(ptr) {
    var mask: windows.ui.composition.CompositionBrush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionMaskBrush_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionBrush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionMaskBrush_7(ptr, value?.ptr))
        }
    var source: windows.ui.composition.CompositionBrush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionMaskBrush_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionBrush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionMaskBrush_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x522cf09eu, 0xbe6bu, 0x4f41u, 0xbe49f9226d471b4auL)
    }
}

private fun abiICompositionMipmapSurface_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionMipmapSurface_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionMipmapSurface_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionMipmapSurface_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionMipmapSurface_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class CompositionMipmapSurface(ptr: COpaquePointer) : Inspectable(ptr) {
    val levelCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICompositionMipmapSurface_6(ptr, out.ptr))
        out.value
    }
    val alphaMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionMipmapSurface_7(ptr, out.ptr))
        out.value
    }
    val pixelFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionMipmapSurface_8(ptr, out.ptr))
        out.value
    }
    val sizeInt32: windows.graphics.SizeInt32 get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionMipmapSurface_9(ptr, out))
        windows.graphics.SizeInt32.read(out)
    }
    fun getDrawingSurfaceForLevel(level: UInt): windows.ui.composition.CompositionDrawingSurface? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionMipmapSurface_10(ptr, level, out.ptr))
        out.value?.let { windows.ui.composition.CompositionDrawingSurface(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4863675cu, 0xcf4au, 0x4b1cu, 0x9ecec5ec0c2b2fe6uL)
    }
}

private fun abiICompositionNineGridBrush_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionNineGridBrush_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionNineGridBrush_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionNineGridBrush_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionNineGridBrush_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionNineGridBrush_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICompositionNineGridBrush_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionNineGridBrush_13(self: COpaquePointer?, a0: Float): Int = method(self, 13).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionNineGridBrush_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionNineGridBrush_15(self: COpaquePointer?, a0: Float): Int = method(self, 15).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionNineGridBrush_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionNineGridBrush_17(self: COpaquePointer?, a0: Float): Int = method(self, 17).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionNineGridBrush_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionNineGridBrush_19(self: COpaquePointer?, a0: Float): Int = method(self, 19).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionNineGridBrush_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionNineGridBrush_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionNineGridBrush_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionNineGridBrush_23(self: COpaquePointer?, a0: Float): Int = method(self, 23).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionNineGridBrush_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionNineGridBrush_25(self: COpaquePointer?, a0: Float): Int = method(self, 25).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionNineGridBrush_26(self: COpaquePointer?, a0: Float): Int = method(self, 26).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionNineGridBrush_27(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float): Int = method(self, 27).toCPointer<CFunction<(Long, Float, Float, Float, Float) -> Int>>()!!(address(self), a0, a1, a2, a3)

private fun abiICompositionNineGridBrush_28(self: COpaquePointer?, a0: Float): Int = method(self, 28).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionNineGridBrush_29(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float): Int = method(self, 29).toCPointer<CFunction<(Long, Float, Float, Float, Float) -> Int>>()!!(address(self), a0, a1, a2, a3)

class CompositionNineGridBrush(ptr: COpaquePointer) : Inspectable(ptr) {
    var bottomInset: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionNineGridBrush_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionNineGridBrush_7(ptr, value))
        }
    var bottomInsetScale: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionNineGridBrush_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionNineGridBrush_9(ptr, value))
        }
    var isCenterHollow: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICompositionNineGridBrush_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICompositionNineGridBrush_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var leftInset: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionNineGridBrush_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionNineGridBrush_13(ptr, value))
        }
    var leftInsetScale: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionNineGridBrush_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionNineGridBrush_15(ptr, value))
        }
    var rightInset: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionNineGridBrush_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionNineGridBrush_17(ptr, value))
        }
    var rightInsetScale: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionNineGridBrush_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionNineGridBrush_19(ptr, value))
        }
    var source: windows.ui.composition.CompositionBrush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionNineGridBrush_20(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionBrush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionNineGridBrush_21(ptr, value?.ptr))
        }
    var topInset: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionNineGridBrush_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionNineGridBrush_23(ptr, value))
        }
    var topInsetScale: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionNineGridBrush_24(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionNineGridBrush_25(ptr, value))
        }
    fun setInsets(inset: Float): Unit = memScoped {
        checkHresult(abiICompositionNineGridBrush_26(ptr, inset))
        Unit
    }
    fun setInsets(left: Float, top: Float, right: Float, bottom: Float): Unit = memScoped {
        checkHresult(abiICompositionNineGridBrush_27(ptr, left, top, right, bottom))
        Unit
    }
    fun setInsetScales(scale: Float): Unit = memScoped {
        checkHresult(abiICompositionNineGridBrush_28(ptr, scale))
        Unit
    }
    fun setInsetScales(left: Float, top: Float, right: Float, bottom: Float): Unit = memScoped {
        checkHresult(abiICompositionNineGridBrush_29(ptr, left, top, right, bottom))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf25154e4u, 0xbc8cu, 0x4be7u, 0xb80f8685b83c0186uL)
    }
}

private fun abiICompositionObject_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionObject_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionObject_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionObject_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompositionObject_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionObject2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionObject2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionObject2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionObject2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionObject2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionObject2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionObject3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionObject4_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompositionObject5_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIClosable_6_20847(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAnimationObject_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompositionObjectStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICompositionObjectStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CompositionObject(ptr: COpaquePointer) : Inspectable(ptr) {
    val compositor: windows.ui.composition.Compositor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionObject_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.Compositor(it) }
    }
    val dispatcher: windows.ui.core.CoreDispatcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionObject_7(ptr, out.ptr))
        out.value?.let { windows.ui.core.CoreDispatcher(it) }
    }
    val properties: windows.ui.composition.CompositionPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionObject_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionPropertySet(it) }
    }
    fun startAnimation(propertyName: String, animation: windows.ui.composition.CompositionAnimation?): Unit = memScoped {
        val h0 = hstringOf(propertyName)
        checkHresult(abiICompositionObject_9(ptr, h0, animation?.ptr))
        Unit
    }
    fun stopAnimation(propertyName: String): Unit = memScoped {
        val h0 = hstringOf(propertyName)
        checkHresult(abiICompositionObject_10(ptr, h0))
        Unit
    }
    var comment: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionObject2_6(query(this@CompositionObject.ptr, guidOf(0xef874ea1u, 0x5cffu, 0x4b68u, 0x9e30a1519d08ba03uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICompositionObject2_7(query(this@CompositionObject.ptr, guidOf(0xef874ea1u, 0x5cffu, 0x4b68u, 0x9e30a1519d08ba03uL)), h0))
        }
    var implicitAnimations: windows.ui.composition.ImplicitAnimationCollection?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionObject2_8(query(this@CompositionObject.ptr, guidOf(0xef874ea1u, 0x5cffu, 0x4b68u, 0x9e30a1519d08ba03uL)), out.ptr))
        out.value?.let { windows.ui.composition.ImplicitAnimationCollection(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionObject2_9(query(this@CompositionObject.ptr, guidOf(0xef874ea1u, 0x5cffu, 0x4b68u, 0x9e30a1519d08ba03uL)), value?.ptr))
        }
    fun startAnimationGroup(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x1c2c2999u, 0xe818u, 0x48d3u, 0xa6ddd78c82f8ace9uL)) }
        checkHresult(abiICompositionObject2_10(query(this@CompositionObject.ptr, guidOf(0xef874ea1u, 0x5cffu, 0x4b68u, 0x9e30a1519d08ba03uL)), q0))
        Unit
    }
    fun stopAnimationGroup(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x1c2c2999u, 0xe818u, 0x48d3u, 0xa6ddd78c82f8ace9uL)) }
        checkHresult(abiICompositionObject2_11(query(this@CompositionObject.ptr, guidOf(0xef874ea1u, 0x5cffu, 0x4b68u, 0x9e30a1519d08ba03uL)), q0))
        Unit
    }
    val dispatcherQueue: windows.system.DispatcherQueue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionObject3_6(query(this@CompositionObject.ptr, guidOf(0x4bc27925u, 0xdacdu, 0x4cf2u, 0x98b1986b76e7ebe6uL)), out.ptr))
        out.value?.let { windows.system.DispatcherQueue(it) }
    }
    fun tryGetAnimationController(propertyName: String): windows.ui.composition.AnimationController? = memScoped {
        val h0 = hstringOf(propertyName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionObject4_6(query(this@CompositionObject.ptr, guidOf(0xbb3784cu, 0x346bu, 0x4a7cu, 0x966b7310966553d5uL)), h0, out.ptr))
        out.value?.let { windows.ui.composition.AnimationController(it) }
    }
    fun startAnimation(propertyName: String, animation: windows.ui.composition.CompositionAnimation?, animationController: windows.ui.composition.AnimationController?): Unit = memScoped {
        val h0 = hstringOf(propertyName)
        checkHresult(abiICompositionObject5_6(query(this@CompositionObject.ptr, guidOf(0x1d7f391bu, 0xa130u, 0x5265u, 0xa62b60b8e668965auL)), h0, animation?.ptr, animationController?.ptr))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_20847(query(this@CompositionObject.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    fun populatePropertyInfo(propertyName: String, propertyInfo: windows.ui.composition.AnimationPropertyInfo?): Unit = memScoped {
        val h0 = hstringOf(propertyName)
        checkHresult(abiIAnimationObject_6(query(this@CompositionObject.ptr, guidOf(0xe7141e0au, 0x4b8u, 0x4fc5u, 0xa4dc195392e57807uL)), h0, propertyInfo?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbcb4ad45u, 0x7609u, 0x4550u, 0x934f16002a68fdeduL)
        fun startAnimationWithIAnimationObject(target: Inspectable?, propertyName: String, animation: windows.ui.composition.CompositionAnimation?): Unit = memScoped {
            val q0 = target?.let { query(it.ptr, guidOf(0xe7141e0au, 0x4b8u, 0x4fc5u, 0xa4dc195392e57807uL)) }
            val h1 = hstringOf(propertyName)
            checkHresult(abiICompositionObjectStatics_6(factory("Windows.UI.Composition.CompositionObject", guidOf(0xc1ed052fu, 0x1ba2u, 0x44bau, 0xa9046a882a0a5adbuL)), q0, h1, animation?.ptr))
            Unit
        }
    
        fun startAnimationGroupWithIAnimationObject(target: Inspectable?, animation: Inspectable?): Unit = memScoped {
            val q0 = target?.let { query(it.ptr, guidOf(0xe7141e0au, 0x4b8u, 0x4fc5u, 0xa4dc195392e57807uL)) }
            val q1 = animation?.let { query(it.ptr, guidOf(0x1c2c2999u, 0xe818u, 0x48d3u, 0xa6ddd78c82f8ace9uL)) }
            checkHresult(abiICompositionObjectStatics_7(factory("Windows.UI.Composition.CompositionObject", guidOf(0xc1ed052fu, 0x1ba2u, 0x44bau, 0xa9046a882a0a5adbuL)), q0, q1))
            Unit
        }
    
    }
}

private fun abiICompositionPathFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CompositionPath(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(source: Inspectable?) : this(newCompositionPath0(source))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66da1d5fu, 0x2e10u, 0x4f22u, 0x8a060a8151919e60uL)
    }
}

private fun newCompositionPath0(source: Inspectable?): COpaquePointer = memScoped {
    val q0 = source?.let { query(it.ptr, guidOf(0xcaff7902u, 0x670cu, 0x4181u, 0xa624da977203b845uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiICompositionPathFactory_6(factory("Windows.UI.Composition.CompositionPath", guidOf(0x9c1e8c6au, 0xf33u, 0x4751u, 0x9437eb3fb9d3ab07uL)), q0, out.ptr))
    out.value!!
}

private fun abiICompositionPathGeometry_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionPathGeometry_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompositionPathGeometry(ptr: COpaquePointer) : Inspectable(ptr) {
    var path: windows.ui.composition.CompositionPath?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionPathGeometry_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionPath(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionPathGeometry_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6a417eu, 0x2c77u, 0x4c23u, 0xaf5e6304c147bb61uL)
    }
}

private fun abiICompositionProjectedShadow_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionProjectedShadow_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionProjectedShadow_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionProjectedShadow_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionProjectedShadow_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionProjectedShadow_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionProjectedShadow_12(self: COpaquePointer?, a0: Float): Int = method(self, 12).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionProjectedShadow_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionProjectedShadow_14(self: COpaquePointer?, a0: Float): Int = method(self, 14).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionProjectedShadow_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompositionProjectedShadow(ptr: COpaquePointer) : Inspectable(ptr) {
    var blurRadiusMultiplier: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionProjectedShadow_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionProjectedShadow_7(ptr, value))
        }
    val casters: windows.ui.composition.CompositionProjectedShadowCasterCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionProjectedShadow_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionProjectedShadowCasterCollection(it) }
    }
    var lightSource: windows.ui.composition.CompositionLight?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionProjectedShadow_9(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionLight(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionProjectedShadow_10(ptr, value?.ptr))
        }
    var maxBlurRadius: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionProjectedShadow_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionProjectedShadow_12(ptr, value))
        }
    var minBlurRadius: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionProjectedShadow_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionProjectedShadow_14(ptr, value))
        }
    val receivers: windows.ui.composition.CompositionProjectedShadowReceiverUnorderedCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionProjectedShadow_15(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionProjectedShadowReceiverUnorderedCollection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x285b8e72u, 0x4328u, 0x523fu, 0xbcf25557c52c3b25uL)
    }
}

private fun abiICompositionProjectedShadowCaster_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionProjectedShadowCaster_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionProjectedShadowCaster_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionProjectedShadowCaster_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompositionProjectedShadowCaster(ptr: COpaquePointer) : Inspectable(ptr) {
    var brush: windows.ui.composition.CompositionBrush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionProjectedShadowCaster_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionBrush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionProjectedShadowCaster_7(ptr, value?.ptr))
        }
    var castingVisual: windows.ui.composition.Visual?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionProjectedShadowCaster_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.Visual(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionProjectedShadowCaster_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1d7d426u, 0x1e36u, 0x5a62u, 0xbe56a16112fdd148uL)
    }
}

private fun abiICompositionProjectedShadowCasterCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionProjectedShadowCasterCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompositionProjectedShadowCasterCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionProjectedShadowCasterCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionProjectedShadowCasterCollection_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompositionProjectedShadowCasterCollection_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionProjectedShadowCasterCollection_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_CompositionProjectedShadowCaster: CValue<GUID> get() = guidOf(0x6563b1b1u, 0x4b53u, 0x53dfu, 0xa0c0d3ca1dbbfe59uL)

class IIterator_CompositionProjectedShadowCaster(ptr: COpaquePointer) : ComIterator<windows.ui.composition.CompositionProjectedShadowCaster?>(ptr) {
    override val current: windows.ui.composition.CompositionProjectedShadowCaster? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_20679(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionProjectedShadowCaster(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_20680(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_20681(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6563b1b1u, 0x4b53u, 0x53dfu, 0xa0c0d3ca1dbbfe59uL)
    }
}

private fun abiICompositionProjectedShadowCasterCollectionStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompositionProjectedShadowCasterCollection(ptr: COpaquePointer) : ComIterable<windows.ui.composition.CompositionProjectedShadowCaster?>(ptr) {
    val count: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionProjectedShadowCasterCollection_6(ptr, out.ptr))
        out.value
    }
    fun insertAbove(newCaster: windows.ui.composition.CompositionProjectedShadowCaster?, reference: windows.ui.composition.CompositionProjectedShadowCaster?): Unit = memScoped {
        checkHresult(abiICompositionProjectedShadowCasterCollection_7(ptr, newCaster?.ptr, reference?.ptr))
        Unit
    }
    fun insertAtBottom(newCaster: windows.ui.composition.CompositionProjectedShadowCaster?): Unit = memScoped {
        checkHresult(abiICompositionProjectedShadowCasterCollection_8(ptr, newCaster?.ptr))
        Unit
    }
    fun insertAtTop(newCaster: windows.ui.composition.CompositionProjectedShadowCaster?): Unit = memScoped {
        checkHresult(abiICompositionProjectedShadowCasterCollection_9(ptr, newCaster?.ptr))
        Unit
    }
    fun insertBelow(newCaster: windows.ui.composition.CompositionProjectedShadowCaster?, reference: windows.ui.composition.CompositionProjectedShadowCaster?): Unit = memScoped {
        checkHresult(abiICompositionProjectedShadowCasterCollection_10(ptr, newCaster?.ptr, reference?.ptr))
        Unit
    }
    fun remove(caster: windows.ui.composition.CompositionProjectedShadowCaster?): Unit = memScoped {
        checkHresult(abiICompositionProjectedShadowCasterCollection_11(ptr, caster?.ptr))
        Unit
    }
    fun removeAll(): Unit = memScoped {
        checkHresult(abiICompositionProjectedShadowCasterCollection_12(ptr))
        Unit
    }
    override fun first(): windows.ui.composition.IIterator_CompositionProjectedShadowCaster? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_20682(query(this@CompositionProjectedShadowCasterCollection.ptr, guidOf(0xb8301b02u, 0x429bu, 0x5d71u, 0xab0c8d1141b12ac3uL)), out.ptr))
        out.value?.let { windows.ui.composition.IIterator_CompositionProjectedShadowCaster(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2525c0cu, 0xe07fu, 0x58a3u, 0xac9137f73ee91740uL)
        val maxRespectedCasters: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiICompositionProjectedShadowCasterCollectionStatics_6(factory("Windows.UI.Composition.CompositionProjectedShadowCasterCollection", guidOf(0x56fbb136u, 0xe94fu, 0x5299u, 0xab5b6e15e38bd899uL)), out.ptr))
            out.value
        }
    
    }
}

private fun abiICompositionProjectedShadowReceiver_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionProjectedShadowReceiver_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompositionProjectedShadowReceiver(ptr: COpaquePointer) : Inspectable(ptr) {
    var receivingVisual: windows.ui.composition.Visual?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionProjectedShadowReceiver_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.Visual(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionProjectedShadowReceiver_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1377985au, 0x6a49u, 0x536au, 0x9be4a96a8e5298a9uL)
    }
}

private fun abiICompositionProjectedShadowReceiverUnorderedCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionProjectedShadowReceiverUnorderedCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionProjectedShadowReceiverUnorderedCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionProjectedShadowReceiverUnorderedCollection_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_CompositionProjectedShadowReceiver: CValue<GUID> get() = guidOf(0xd2452315u, 0x9a6eu, 0x5033u, 0x9e8fc25941adbe71uL)

class IIterator_CompositionProjectedShadowReceiver(ptr: COpaquePointer) : ComIterator<windows.ui.composition.CompositionProjectedShadowReceiver?>(ptr) {
    override val current: windows.ui.composition.CompositionProjectedShadowReceiver? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_20679(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionProjectedShadowReceiver(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_20680(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_20681(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2452315u, 0x9a6eu, 0x5033u, 0x9e8fc25941adbe71uL)
    }
}

class CompositionProjectedShadowReceiverUnorderedCollection(ptr: COpaquePointer) : ComIterable<windows.ui.composition.CompositionProjectedShadowReceiver?>(ptr) {
    fun add(value0: windows.ui.composition.CompositionProjectedShadowReceiver?): Unit = memScoped {
        checkHresult(abiICompositionProjectedShadowReceiverUnorderedCollection_6(ptr, value0?.ptr))
        Unit
    }
    val count: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionProjectedShadowReceiverUnorderedCollection_7(ptr, out.ptr))
        out.value
    }
    fun remove(value0: windows.ui.composition.CompositionProjectedShadowReceiver?): Unit = memScoped {
        checkHresult(abiICompositionProjectedShadowReceiverUnorderedCollection_8(ptr, value0?.ptr))
        Unit
    }
    fun removeAll(): Unit = memScoped {
        checkHresult(abiICompositionProjectedShadowReceiverUnorderedCollection_9(ptr))
        Unit
    }
    override fun first(): windows.ui.composition.IIterator_CompositionProjectedShadowReceiver? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_20682(query(this@CompositionProjectedShadowReceiverUnorderedCollection.ptr, guidOf(0xe2775a28u, 0xec48u, 0x5cb8u, 0xb35276f7f981d7a4uL)), out.ptr))
        out.value?.let { windows.ui.composition.IIterator_CompositionProjectedShadowReceiver(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b3e3b7u, 0x27d2u, 0x599fu, 0xac4bab787cdde6fduL)
    }
}

private fun abiICompositionPropertySet_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICompositionPropertySet_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICompositionPropertySet_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICompositionPropertySet_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICompositionPropertySet_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Float): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Float) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICompositionPropertySet_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICompositionPropertySet_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICompositionPropertySet_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiICompositionPropertySet2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

class CompositionPropertySet(ptr: COpaquePointer) : Inspectable(ptr) {
    fun insertColor(propertyName: String, value0: windows.ui.Color): Unit = memScoped {
        val h0 = hstringOf(propertyName)
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiICompositionPropertySet_6(ptr, h0, byValue(s1, 4L)))
        Unit
    }
    fun insertMatrix3x2(propertyName: String, value0: windows.foundation.numerics.Matrix3x2): Unit = memScoped {
        val h0 = hstringOf(propertyName)
        val s1 = allocArray<LongVar>(3)
        value0.write(s1)
        checkHresult(abiICompositionPropertySet_7(ptr, h0, byValue(s1, 24L)))
        Unit
    }
    fun insertMatrix4x4(propertyName: String, value0: windows.foundation.numerics.Matrix4x4): Unit = memScoped {
        val h0 = hstringOf(propertyName)
        val s1 = allocArray<LongVar>(8)
        value0.write(s1)
        checkHresult(abiICompositionPropertySet_8(ptr, h0, byValue(s1, 64L)))
        Unit
    }
    fun insertQuaternion(propertyName: String, value0: windows.foundation.numerics.Quaternion): Unit = memScoped {
        val h0 = hstringOf(propertyName)
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiICompositionPropertySet_9(ptr, h0, byValue(s1, 16L)))
        Unit
    }
    fun insertScalar(propertyName: String, value0: Float): Unit = memScoped {
        val h0 = hstringOf(propertyName)
        checkHresult(abiICompositionPropertySet_10(ptr, h0, value0))
        Unit
    }
    fun insertVector2(propertyName: String, value0: windows.foundation.numerics.Vector2): Unit = memScoped {
        val h0 = hstringOf(propertyName)
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiICompositionPropertySet_11(ptr, h0, byValue(s1, 8L)))
        Unit
    }
    fun insertVector3(propertyName: String, value0: windows.foundation.numerics.Vector3): Unit = memScoped {
        val h0 = hstringOf(propertyName)
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiICompositionPropertySet_12(ptr, h0, byValue(s1, 12L)))
        Unit
    }
    fun insertVector4(propertyName: String, value0: windows.foundation.numerics.Vector4): Unit = memScoped {
        val h0 = hstringOf(propertyName)
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiICompositionPropertySet_13(ptr, h0, byValue(s1, 16L)))
        Unit
    }
    fun insertBoolean(propertyName: String, value0: Boolean): Unit = memScoped {
        val h0 = hstringOf(propertyName)
        checkHresult(abiICompositionPropertySet2_6(query(this@CompositionPropertySet.ptr, guidOf(0xde80731eu, 0xa211u, 0x4455u, 0x88807d0f3f6a44fduL)), h0, (if (value0) 1 else 0).toUByte()))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9d6d202u, 0x5f67u, 0x4453u, 0x91179eadd430d3c2uL)
    }
}

private fun abiICompositionRadialGradientBrush_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionRadialGradientBrush_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionRadialGradientBrush_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionRadialGradientBrush_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionRadialGradientBrush_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionRadialGradientBrush_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class CompositionRadialGradientBrush(ptr: COpaquePointer) : Inspectable(ptr) {
    var ellipseCenter: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionRadialGradientBrush_6(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionRadialGradientBrush_7(ptr, byValue(s0, 8L)))
        }
    var ellipseRadius: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionRadialGradientBrush_8(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionRadialGradientBrush_9(ptr, byValue(s0, 8L)))
        }
    var gradientOriginOffset: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionRadialGradientBrush_10(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionRadialGradientBrush_11(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d3b50c5u, 0xe3fau, 0x4ce2u, 0xb9fc3ee12561788fuL)
    }
}

private fun abiICompositionRectangleGeometry_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionRectangleGeometry_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionRectangleGeometry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionRectangleGeometry_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class CompositionRectangleGeometry(ptr: COpaquePointer) : Inspectable(ptr) {
    var offset: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionRectangleGeometry_6(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionRectangleGeometry_7(ptr, byValue(s0, 8L)))
        }
    var size: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionRectangleGeometry_8(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionRectangleGeometry_9(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd51428u, 0x5356u, 0x4246u, 0xaecf7a0b76975400uL)
    }
}

private fun abiICompositionRoundedRectangleGeometry_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionRoundedRectangleGeometry_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionRoundedRectangleGeometry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionRoundedRectangleGeometry_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionRoundedRectangleGeometry_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionRoundedRectangleGeometry_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class CompositionRoundedRectangleGeometry(ptr: COpaquePointer) : Inspectable(ptr) {
    var cornerRadius: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionRoundedRectangleGeometry_6(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionRoundedRectangleGeometry_7(ptr, byValue(s0, 8L)))
        }
    var offset: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionRoundedRectangleGeometry_8(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionRoundedRectangleGeometry_9(ptr, byValue(s0, 8L)))
        }
    var size: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionRoundedRectangleGeometry_10(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionRoundedRectangleGeometry_11(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8770c822u, 0x1d50u, 0x4b8bu, 0xb0137c9a0e46935fuL)
    }
}

private fun abiICompositionScopedBatch_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionScopedBatch_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionScopedBatch_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICompositionScopedBatch_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICompositionScopedBatch_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class CompositionScopedBatch(ptr: COpaquePointer) : Inspectable(ptr) {
    val isActive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICompositionScopedBatch_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isEnded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICompositionScopedBatch_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun end(): Unit = memScoped {
        checkHresult(abiICompositionScopedBatch_8(ptr))
        Unit
    }
    fun resume(): Unit = memScoped {
        checkHresult(abiICompositionScopedBatch_9(ptr))
        Unit
    }
    fun suspend(): Unit = memScoped {
        checkHresult(abiICompositionScopedBatch_10(ptr))
        Unit
    }
    fun onCompleted(handler: (Inspectable?, windows.ui.composition.CompositionBatchCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x9df03456u, 0x3383u, 0x508bu, 0x9c75ee840a7e1a39uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.ui.composition.CompositionBatchCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd00dad0u, 0xfb07u, 0x46fdu, 0x8c726280d1a3d1dduL)
    }
}

class CompositionShadow(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x329e52e2u, 0x4335u, 0x49ccu, 0xb14a37782d10f0c4uL)
    }
}

private fun abiICompositionShape_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionShape_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionShape_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionShape_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionShape_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionShape_11(self: COpaquePointer?, a0: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionShape_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionShape_13(self: COpaquePointer?, a0: Float): Int = method(self, 13).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionShape_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionShape_15(self: COpaquePointer?, a0: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionShape_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionShape_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class CompositionShape(ptr: COpaquePointer) : Inspectable(ptr) {
    var centerPoint: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionShape_6(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionShape_7(ptr, byValue(s0, 8L)))
        }
    var offset: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionShape_8(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionShape_9(ptr, byValue(s0, 8L)))
        }
    var rotationAngle: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionShape_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionShape_11(ptr, value))
        }
    var rotationAngleInDegrees: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionShape_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionShape_13(ptr, value))
        }
    var scale: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionShape_14(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionShape_15(ptr, byValue(s0, 8L)))
        }
    var transformMatrix: windows.foundation.numerics.Matrix3x2
        get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiICompositionShape_16(ptr, out))
        windows.foundation.numerics.Matrix3x2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(3)
            value.write(s0)
            checkHresult(abiICompositionShape_17(ptr, byValue(s0, 24L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb47ce2f7u, 0x9a88u, 0x42c4u, 0x9e872e500ca8688cuL)
    }
}

val IID_IVectorView_CompositionShape: CValue<GUID> get() = guidOf(0xe7e27ef4u, 0x4ec6u, 0x5b8au, 0xa858561b9534a885uL)

class IVectorView_CompositionShape(ptr: COpaquePointer) : ComVector<windows.ui.composition.CompositionShape?>(ptr) {
    override operator fun get(index: UInt): windows.ui.composition.CompositionShape? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_20708(ptr, index, out.ptr))
        out.value?.let { windows.ui.composition.CompositionShape(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_20709(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7e27ef4u, 0x4ec6u, 0x5b8au, 0xa858561b9534a885uL)
    }
}

val IID_IIterator_CompositionShape: CValue<GUID> get() = guidOf(0xff8d5b3bu, 0xab18u, 0x5307u, 0x9ffee3b5d63452a4uL)

class IIterator_CompositionShape(ptr: COpaquePointer) : ComIterator<windows.ui.composition.CompositionShape?>(ptr) {
    override val current: windows.ui.composition.CompositionShape? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_20679(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionShape(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_20680(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_20681(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xff8d5b3bu, 0xab18u, 0x5307u, 0x9ffee3b5d63452a4uL)
    }
}

class CompositionShapeCollection(ptr: COpaquePointer) : ComVector<windows.ui.composition.CompositionShape?>(ptr) {
    override operator fun get(index: UInt): windows.ui.composition.CompositionShape? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_20706(ptr, index, out.ptr))
        out.value?.let { windows.ui.composition.CompositionShape(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_20707(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.composition.IVectorView_CompositionShape? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_20710(ptr, out.ptr))
        out.value?.let { windows.ui.composition.IVectorView_CompositionShape(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.composition.CompositionShape?): Unit = memScoped {
        checkHresult(abiIVector_1_10_20711(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.composition.CompositionShape?): Unit = memScoped {
        checkHresult(abiIVector_1_11_20712(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_20713(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.composition.CompositionShape?): Unit = memScoped {
        checkHresult(abiIVector_1_13_20714(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_20715(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_20716(ptr))
        Unit
    }
    fun first(): windows.ui.composition.IIterator_CompositionShape? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_20682(query(this@CompositionShapeCollection.ptr, guidOf(0x1135adf5u, 0xdb12u, 0x55e8u, 0xae0fbd8d914bd399uL)), out.ptr))
        out.value?.let { windows.ui.composition.IIterator_CompositionShape(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42d4219au, 0xbe1bu, 0x5091u, 0x8f1e90270840fc2duL)
    }
}

private fun abiICompositionSpriteShape_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSpriteShape_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSpriteShape_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSpriteShape_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSpriteShape_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSpriteShape_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICompositionSpriteShape_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSpriteShape_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSpriteShape_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSpriteShape_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSpriteShape_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICompositionSpriteShape_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSpriteShape_18(self: COpaquePointer?, a0: Float): Int = method(self, 18).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionSpriteShape_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSpriteShape_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICompositionSpriteShape_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSpriteShape_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICompositionSpriteShape_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSpriteShape_24(self: COpaquePointer?, a0: Float): Int = method(self, 24).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionSpriteShape_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSpriteShape_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICompositionSpriteShape_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSpriteShape_28(self: COpaquePointer?, a0: Float): Int = method(self, 28).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class CompositionSpriteShape(ptr: COpaquePointer) : Inspectable(ptr) {
    var fillBrush: windows.ui.composition.CompositionBrush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionSpriteShape_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionBrush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSpriteShape_7(ptr, value?.ptr))
        }
    var geometry: windows.ui.composition.CompositionGeometry?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionSpriteShape_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionGeometry(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSpriteShape_9(ptr, value?.ptr))
        }
    var isStrokeNonScaling: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICompositionSpriteShape_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSpriteShape_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var strokeBrush: windows.ui.composition.CompositionBrush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionSpriteShape_12(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionBrush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSpriteShape_13(ptr, value?.ptr))
        }
    val strokeDashArray: windows.ui.composition.CompositionStrokeDashArray? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionSpriteShape_14(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionStrokeDashArray(it) }
    }
    var strokeDashCap: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionSpriteShape_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSpriteShape_16(ptr, value))
        }
    var strokeDashOffset: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionSpriteShape_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSpriteShape_18(ptr, value))
        }
    var strokeEndCap: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionSpriteShape_19(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSpriteShape_20(ptr, value))
        }
    var strokeLineJoin: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionSpriteShape_21(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSpriteShape_22(ptr, value))
        }
    var strokeMiterLimit: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionSpriteShape_23(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSpriteShape_24(ptr, value))
        }
    var strokeStartCap: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionSpriteShape_25(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSpriteShape_26(ptr, value))
        }
    var strokeThickness: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionSpriteShape_27(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSpriteShape_28(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x401b61bbu, 0x7u, 0x4363u, 0xb1f36bcc003fb83euL)
    }
}

object CompositionStretch {
    const val None: Int = 0
    const val Fill: Int = 1
    const val Uniform: Int = 2
    const val UniformToFill: Int = 3
}

object CompositionStrokeCap {
    const val Flat: Int = 0
    const val Square: Int = 1
    const val Round: Int = 2
    const val Triangle: Int = 3
}

val IID_IVectorView_Single: CValue<GUID> get() = guidOf(0x7bca64fdu, 0x150cu, 0x5d50u, 0xb56b9f4f474c5930uL)

class IVectorView_Single(ptr: COpaquePointer) : ComVector<Float>(ptr) {
    override operator fun get(index: UInt): Float = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIVectorView_1_6_20708(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_20709(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bca64fdu, 0x150cu, 0x5d50u, 0xb56b9f4f474c5930uL)
    }
}

private fun abiIVector_1_10_20947(self: COpaquePointer?, a0: UInt, a1: Float): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Float) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_20948(self: COpaquePointer?, a0: UInt, a1: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Float) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_13_20949(self: COpaquePointer?, a0: Float): Int = method(self, 13).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

val IID_IIterator_Single: CValue<GUID> get() = guidOf(0x42614e61u, 0xb0aau, 0x5e72u, 0x93542771db20b7a8uL)

class IIterator_Single(ptr: COpaquePointer) : ComIterator<Float>(ptr) {
    override val current: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIIterator_1_6_20679(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_20680(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_20681(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42614e61u, 0xb0aau, 0x5e72u, 0x93542771db20b7a8uL)
    }
}

class CompositionStrokeDashArray(ptr: COpaquePointer) : ComVector<Float>(ptr) {
    override operator fun get(index: UInt): Float = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIVector_1_6_20706(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_20707(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.composition.IVectorView_Single? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_20710(ptr, out.ptr))
        out.value?.let { windows.ui.composition.IVectorView_Single(it) }
    }
    operator fun set(index: UInt, value0: Float): Unit = memScoped {
        checkHresult(abiIVector_1_10_20947(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: Float): Unit = memScoped {
        checkHresult(abiIVector_1_11_20948(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_20713(ptr, index))
        Unit
    }
    fun append(value0: Float): Unit = memScoped {
        checkHresult(abiIVector_1_13_20949(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_20715(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_20716(ptr))
        Unit
    }
    fun first(): windows.ui.composition.IIterator_Single? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_20682(query(this@CompositionStrokeDashArray.ptr, guidOf(0xb01bee51u, 0x63au, 0x5fdau, 0xbd72d76637bb8cb8uL)), out.ptr))
        out.value?.let { windows.ui.composition.IIterator_Single(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61cf693fu, 0xdb4cu, 0x579fu, 0xb9055dd3d23cfd4duL)
    }
}

object CompositionStrokeLineJoin {
    const val Miter: Int = 0
    const val Bevel: Int = 1
    const val Round: Int = 2
    const val MiterOrBevel: Int = 3
}

private fun abiICompositionSurfaceBrush_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSurfaceBrush_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICompositionSurfaceBrush_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSurfaceBrush_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionSurfaceBrush_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSurfaceBrush_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICompositionSurfaceBrush_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSurfaceBrush_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSurfaceBrush_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSurfaceBrush_15(self: COpaquePointer?, a0: Float): Int = method(self, 15).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionSurfaceBrush2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSurfaceBrush2_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionSurfaceBrush2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSurfaceBrush2_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionSurfaceBrush2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSurfaceBrush2_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionSurfaceBrush2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSurfaceBrush2_13(self: COpaquePointer?, a0: Float): Int = method(self, 13).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionSurfaceBrush2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSurfaceBrush2_15(self: COpaquePointer?, a0: Float): Int = method(self, 15).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionSurfaceBrush2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSurfaceBrush2_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionSurfaceBrush2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSurfaceBrush2_19(self: COpaquePointer?, a0: Long): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionSurfaceBrush3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSurfaceBrush3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class CompositionSurfaceBrush(ptr: COpaquePointer) : Inspectable(ptr) {
    var bitmapInterpolationMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionSurfaceBrush_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSurfaceBrush_7(ptr, value))
        }
    var horizontalAlignmentRatio: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionSurfaceBrush_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSurfaceBrush_9(ptr, value))
        }
    var stretch: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionSurfaceBrush_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSurfaceBrush_11(ptr, value))
        }
    var surface: windows.ui.composition.ICompositionSurface?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionSurfaceBrush_12(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ICompositionSurface(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x1527540du, 0x42c7u, 0x47a6u, 0xa408668f79a90dfbuL)) }
            checkHresult(abiICompositionSurfaceBrush_13(ptr, q0))
        }
    var verticalAlignmentRatio: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionSurfaceBrush_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSurfaceBrush_15(ptr, value))
        }
    var anchorPoint: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionSurfaceBrush2_6(query(this@CompositionSurfaceBrush.ptr, guidOf(0xd27174d5u, 0x64f5u, 0x4692u, 0x9dc771b61d7e5880uL)), out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionSurfaceBrush2_7(query(this@CompositionSurfaceBrush.ptr, guidOf(0xd27174d5u, 0x64f5u, 0x4692u, 0x9dc771b61d7e5880uL)), byValue(s0, 8L)))
        }
    var centerPoint: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionSurfaceBrush2_8(query(this@CompositionSurfaceBrush.ptr, guidOf(0xd27174d5u, 0x64f5u, 0x4692u, 0x9dc771b61d7e5880uL)), out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionSurfaceBrush2_9(query(this@CompositionSurfaceBrush.ptr, guidOf(0xd27174d5u, 0x64f5u, 0x4692u, 0x9dc771b61d7e5880uL)), byValue(s0, 8L)))
        }
    var offset: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionSurfaceBrush2_10(query(this@CompositionSurfaceBrush.ptr, guidOf(0xd27174d5u, 0x64f5u, 0x4692u, 0x9dc771b61d7e5880uL)), out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionSurfaceBrush2_11(query(this@CompositionSurfaceBrush.ptr, guidOf(0xd27174d5u, 0x64f5u, 0x4692u, 0x9dc771b61d7e5880uL)), byValue(s0, 8L)))
        }
    var rotationAngle: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionSurfaceBrush2_12(query(this@CompositionSurfaceBrush.ptr, guidOf(0xd27174d5u, 0x64f5u, 0x4692u, 0x9dc771b61d7e5880uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSurfaceBrush2_13(query(this@CompositionSurfaceBrush.ptr, guidOf(0xd27174d5u, 0x64f5u, 0x4692u, 0x9dc771b61d7e5880uL)), value))
        }
    var rotationAngleInDegrees: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionSurfaceBrush2_14(query(this@CompositionSurfaceBrush.ptr, guidOf(0xd27174d5u, 0x64f5u, 0x4692u, 0x9dc771b61d7e5880uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSurfaceBrush2_15(query(this@CompositionSurfaceBrush.ptr, guidOf(0xd27174d5u, 0x64f5u, 0x4692u, 0x9dc771b61d7e5880uL)), value))
        }
    var scale: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionSurfaceBrush2_16(query(this@CompositionSurfaceBrush.ptr, guidOf(0xd27174d5u, 0x64f5u, 0x4692u, 0x9dc771b61d7e5880uL)), out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionSurfaceBrush2_17(query(this@CompositionSurfaceBrush.ptr, guidOf(0xd27174d5u, 0x64f5u, 0x4692u, 0x9dc771b61d7e5880uL)), byValue(s0, 8L)))
        }
    var transformMatrix: windows.foundation.numerics.Matrix3x2
        get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiICompositionSurfaceBrush2_18(query(this@CompositionSurfaceBrush.ptr, guidOf(0xd27174d5u, 0x64f5u, 0x4692u, 0x9dc771b61d7e5880uL)), out))
        windows.foundation.numerics.Matrix3x2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(3)
            value.write(s0)
            checkHresult(abiICompositionSurfaceBrush2_19(query(this@CompositionSurfaceBrush.ptr, guidOf(0xd27174d5u, 0x64f5u, 0x4692u, 0x9dc771b61d7e5880uL)), byValue(s0, 24L)))
        }
    var snapToPixels: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICompositionSurfaceBrush3_6(query(this@CompositionSurfaceBrush.ptr, guidOf(0x550bb289u, 0x1fe0u, 0x42e5u, 0x81951eefa87ff08euL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSurfaceBrush3_7(query(this@CompositionSurfaceBrush.ptr, guidOf(0x550bb289u, 0x1fe0u, 0x42e5u, 0x81951eefa87ff08euL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad016d79u, 0x1e4cu, 0x4c0du, 0x9c2983338c87c162uL)
    }
}

private fun abiICompositionTarget_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionTarget_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompositionTarget(ptr: COpaquePointer) : Inspectable(ptr) {
    var root: windows.ui.composition.Visual?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionTarget_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.Visual(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionTarget_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1bea8bau, 0xd726u, 0x4663u, 0x81296b5e7927ffa6uL)
    }
}

private fun abiICompositionTexture_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionTexture_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionTexture_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionTexture_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICompositionTexture_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionTexture_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class CompositionTexture(ptr: COpaquePointer) : Inspectable(ptr) {
    var sourceRect: windows.graphics.RectInt32
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiICompositionTexture_6(ptr, out))
        windows.graphics.RectInt32.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiICompositionTexture_7(ptr, byValue(s0, 16L)))
        }
    var alphaMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionTexture_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionTexture_9(ptr, value))
        }
    var colorSpace: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionTexture_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionTexture_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x347d03a0u, 0x1c0au, 0x4c0bu, 0xb2328570b2b1a4eauL)
    }
}

class CompositionTransform(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cd54529u, 0xfbedu, 0x4112u, 0xabc5185906dd927cuL)
    }
}

private fun abiICompositionViewBox_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionViewBox_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositionViewBox_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionViewBox_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionViewBox_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionViewBox_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionViewBox_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionViewBox_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICompositionViewBox_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionViewBox_15(self: COpaquePointer?, a0: Float): Int = method(self, 15).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class CompositionViewBox(ptr: COpaquePointer) : Inspectable(ptr) {
    var horizontalAlignmentRatio: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionViewBox_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionViewBox_7(ptr, value))
        }
    var offset: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionViewBox_8(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionViewBox_9(ptr, byValue(s0, 8L)))
        }
    var size: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionViewBox_10(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionViewBox_11(ptr, byValue(s0, 8L)))
        }
    var stretch: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionViewBox_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionViewBox_13(ptr, value))
        }
    var verticalAlignmentRatio: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositionViewBox_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositionViewBox_15(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb440bf07u, 0x68fu, 0x4537u, 0x84c64ecbe019e1f4uL)
    }
}

class CompositionVirtualDrawingSurface(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9c384dbu, 0x8740u, 0x4f94u, 0x8b9db68521e7863duL)
    }
}

private fun abiICompositionVisualSurface_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionVisualSurface_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionVisualSurface_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionVisualSurface_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICompositionVisualSurface_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionVisualSurface_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class CompositionVisualSurface(ptr: COpaquePointer) : Inspectable(ptr) {
    var sourceVisual: windows.ui.composition.Visual?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionVisualSurface_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.Visual(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionVisualSurface_7(ptr, value?.ptr))
        }
    var sourceOffset: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionVisualSurface_8(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionVisualSurface_9(ptr, byValue(s0, 8L)))
        }
    var sourceSize: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICompositionVisualSurface_10(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICompositionVisualSurface_11(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb224d803u, 0x4f6eu, 0x4a3fu, 0x8cae3dc1cda74fc6uL)
    }
}

private fun abiICompositor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor_8(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICompositor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor_10(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiICompositor_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_20679(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_20680(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_20681(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.ui.composition.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_20682(ptr, out.ptr))
        out.value?.let { windows.ui.composition.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiICompositor_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICompositor_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompositor_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor_16(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Float, Float, Float, Float, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4))

private fun abiICompositor_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor_21(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICompositor_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompositor_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor_29(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICompositor2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor2_18(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICompositor3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor4_7(self: COpaquePointer?, a0: Float, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Float, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiICompositor4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor4_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor4_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor5_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor5_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiICompositor5_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor5_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor5_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor5_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor5_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor5_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor5_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor5_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompositor5_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor5_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor5_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor5_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor5_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor5_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompositor5_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor5_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor6_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompositor6_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor6_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICompositor6_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositorWithProjectedShadow_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositorWithProjectedShadow_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositorWithProjectedShadow_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositorWithRadialGradient_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositorWithVisualSurface_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor7_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor7_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor7_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor7_9(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Float, Float, Float, Float, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4))

private fun abiICompositor7_10(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Long, a5: Long, a6: Long, a7: Long, a8: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Float, Float, Float, Float, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5, a6, a7, address(a8))

private fun abiICompositorWithBlurredWallpaperBackdropBrush_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositor8_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositorStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Compositor(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Composition.Compositor"))
    fun createColorKeyFrameAnimation(): windows.ui.composition.ColorKeyFrameAnimation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ColorKeyFrameAnimation(it) }
    }
    fun createColorBrush(): windows.ui.composition.CompositionColorBrush? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_7(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionColorBrush(it) }
    }
    fun createColorBrush(color: windows.ui.Color): windows.ui.composition.CompositionColorBrush? = memScoped {
        val s0 = allocArray<LongVar>(1)
        color.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_8(ptr, byValue(s0, 4L), out.ptr))
        out.value?.let { windows.ui.composition.CompositionColorBrush(it) }
    }
    fun createContainerVisual(): windows.ui.composition.ContainerVisual? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_9(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ContainerVisual(it) }
    }
    fun createCubicBezierEasingFunction(controlPoint1: windows.foundation.numerics.Vector2, controlPoint2: windows.foundation.numerics.Vector2): windows.ui.composition.CubicBezierEasingFunction? = memScoped {
        val s0 = allocArray<LongVar>(1)
        controlPoint1.write(s0)
        val s1 = allocArray<LongVar>(1)
        controlPoint2.write(s1)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_10(ptr, byValue(s0, 8L), byValue(s1, 8L), out.ptr))
        out.value?.let { windows.ui.composition.CubicBezierEasingFunction(it) }
    }
    fun createEffectFactory(graphicsEffect: Inspectable?): windows.ui.composition.CompositionEffectFactory? = memScoped {
        val q0 = graphicsEffect?.let { query(it.ptr, guidOf(0xcb51c0ceu, 0x8fe6u, 0x4636u, 0xb202861faa07d8f3uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_11(ptr, q0, out.ptr))
        out.value?.let { windows.ui.composition.CompositionEffectFactory(it) }
    }
    fun createEffectFactory(graphicsEffect: Inspectable?, animatableProperties: Inspectable?): windows.ui.composition.CompositionEffectFactory? = memScoped {
        val q0 = graphicsEffect?.let { query(it.ptr, guidOf(0xcb51c0ceu, 0x8fe6u, 0x4636u, 0xb202861faa07d8f3uL)) }
        val q1 = animatableProperties?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_12(ptr, q0, q1, out.ptr))
        out.value?.let { windows.ui.composition.CompositionEffectFactory(it) }
    }
    fun createExpressionAnimation(): windows.ui.composition.ExpressionAnimation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_13(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ExpressionAnimation(it) }
    }
    fun createExpressionAnimation(expression: String): windows.ui.composition.ExpressionAnimation? = memScoped {
        val h0 = hstringOf(expression)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_14(ptr, h0, out.ptr))
        out.value?.let { windows.ui.composition.ExpressionAnimation(it) }
    }
    fun createInsetClip(): windows.ui.composition.InsetClip? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_15(ptr, out.ptr))
        out.value?.let { windows.ui.composition.InsetClip(it) }
    }
    fun createInsetClip(leftInset: Float, topInset: Float, rightInset: Float, bottomInset: Float): windows.ui.composition.InsetClip? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_16(ptr, leftInset, topInset, rightInset, bottomInset, out.ptr))
        out.value?.let { windows.ui.composition.InsetClip(it) }
    }
    fun createLinearEasingFunction(): windows.ui.composition.LinearEasingFunction? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_17(ptr, out.ptr))
        out.value?.let { windows.ui.composition.LinearEasingFunction(it) }
    }
    fun createPropertySet(): windows.ui.composition.CompositionPropertySet? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_18(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionPropertySet(it) }
    }
    fun createQuaternionKeyFrameAnimation(): windows.ui.composition.QuaternionKeyFrameAnimation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_19(ptr, out.ptr))
        out.value?.let { windows.ui.composition.QuaternionKeyFrameAnimation(it) }
    }
    fun createScalarKeyFrameAnimation(): windows.ui.composition.ScalarKeyFrameAnimation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_20(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ScalarKeyFrameAnimation(it) }
    }
    fun createScopedBatch(batchType: UInt): windows.ui.composition.CompositionScopedBatch? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_21(ptr, batchType, out.ptr))
        out.value?.let { windows.ui.composition.CompositionScopedBatch(it) }
    }
    fun createSpriteVisual(): windows.ui.composition.SpriteVisual? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_22(ptr, out.ptr))
        out.value?.let { windows.ui.composition.SpriteVisual(it) }
    }
    fun createSurfaceBrush(): windows.ui.composition.CompositionSurfaceBrush? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_23(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionSurfaceBrush(it) }
    }
    fun createSurfaceBrush(surface: Inspectable?): windows.ui.composition.CompositionSurfaceBrush? = memScoped {
        val q0 = surface?.let { query(it.ptr, guidOf(0x1527540du, 0x42c7u, 0x47a6u, 0xa408668f79a90dfbuL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_24(ptr, q0, out.ptr))
        out.value?.let { windows.ui.composition.CompositionSurfaceBrush(it) }
    }
    fun createTargetForCurrentView(): windows.ui.composition.CompositionTarget? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_25(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionTarget(it) }
    }
    fun createVector2KeyFrameAnimation(): windows.ui.composition.Vector2KeyFrameAnimation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_26(ptr, out.ptr))
        out.value?.let { windows.ui.composition.Vector2KeyFrameAnimation(it) }
    }
    fun createVector3KeyFrameAnimation(): windows.ui.composition.Vector3KeyFrameAnimation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_27(ptr, out.ptr))
        out.value?.let { windows.ui.composition.Vector3KeyFrameAnimation(it) }
    }
    fun createVector4KeyFrameAnimation(): windows.ui.composition.Vector4KeyFrameAnimation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_28(ptr, out.ptr))
        out.value?.let { windows.ui.composition.Vector4KeyFrameAnimation(it) }
    }
    fun getCommitBatch(batchType: UInt): windows.ui.composition.CompositionCommitBatch? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor_29(ptr, batchType, out.ptr))
        out.value?.let { windows.ui.composition.CompositionCommitBatch(it) }
    }
    fun createAmbientLight(): windows.ui.composition.AmbientLight? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor2_6(query(this@Compositor.ptr, guidOf(0x735081dcu, 0x5e24u, 0x45dau, 0xa38fe32cc349a9a0uL)), out.ptr))
        out.value?.let { windows.ui.composition.AmbientLight(it) }
    }
    fun createAnimationGroup(): windows.ui.composition.CompositionAnimationGroup? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor2_7(query(this@Compositor.ptr, guidOf(0x735081dcu, 0x5e24u, 0x45dau, 0xa38fe32cc349a9a0uL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionAnimationGroup(it) }
    }
    fun createBackdropBrush(): windows.ui.composition.CompositionBackdropBrush? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor2_8(query(this@Compositor.ptr, guidOf(0x735081dcu, 0x5e24u, 0x45dau, 0xa38fe32cc349a9a0uL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionBackdropBrush(it) }
    }
    fun createDistantLight(): windows.ui.composition.DistantLight? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor2_9(query(this@Compositor.ptr, guidOf(0x735081dcu, 0x5e24u, 0x45dau, 0xa38fe32cc349a9a0uL)), out.ptr))
        out.value?.let { windows.ui.composition.DistantLight(it) }
    }
    fun createDropShadow(): windows.ui.composition.DropShadow? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor2_10(query(this@Compositor.ptr, guidOf(0x735081dcu, 0x5e24u, 0x45dau, 0xa38fe32cc349a9a0uL)), out.ptr))
        out.value?.let { windows.ui.composition.DropShadow(it) }
    }
    fun createImplicitAnimationCollection(): windows.ui.composition.ImplicitAnimationCollection? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor2_11(query(this@Compositor.ptr, guidOf(0x735081dcu, 0x5e24u, 0x45dau, 0xa38fe32cc349a9a0uL)), out.ptr))
        out.value?.let { windows.ui.composition.ImplicitAnimationCollection(it) }
    }
    fun createLayerVisual(): windows.ui.composition.LayerVisual? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor2_12(query(this@Compositor.ptr, guidOf(0x735081dcu, 0x5e24u, 0x45dau, 0xa38fe32cc349a9a0uL)), out.ptr))
        out.value?.let { windows.ui.composition.LayerVisual(it) }
    }
    fun createMaskBrush(): windows.ui.composition.CompositionMaskBrush? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor2_13(query(this@Compositor.ptr, guidOf(0x735081dcu, 0x5e24u, 0x45dau, 0xa38fe32cc349a9a0uL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionMaskBrush(it) }
    }
    fun createNineGridBrush(): windows.ui.composition.CompositionNineGridBrush? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor2_14(query(this@Compositor.ptr, guidOf(0x735081dcu, 0x5e24u, 0x45dau, 0xa38fe32cc349a9a0uL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionNineGridBrush(it) }
    }
    fun createPointLight(): windows.ui.composition.PointLight? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor2_15(query(this@Compositor.ptr, guidOf(0x735081dcu, 0x5e24u, 0x45dau, 0xa38fe32cc349a9a0uL)), out.ptr))
        out.value?.let { windows.ui.composition.PointLight(it) }
    }
    fun createSpotLight(): windows.ui.composition.SpotLight? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor2_16(query(this@Compositor.ptr, guidOf(0x735081dcu, 0x5e24u, 0x45dau, 0xa38fe32cc349a9a0uL)), out.ptr))
        out.value?.let { windows.ui.composition.SpotLight(it) }
    }
    fun createStepEasingFunction(): windows.ui.composition.StepEasingFunction? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor2_17(query(this@Compositor.ptr, guidOf(0x735081dcu, 0x5e24u, 0x45dau, 0xa38fe32cc349a9a0uL)), out.ptr))
        out.value?.let { windows.ui.composition.StepEasingFunction(it) }
    }
    fun createStepEasingFunction(stepCount: Int): windows.ui.composition.StepEasingFunction? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor2_18(query(this@Compositor.ptr, guidOf(0x735081dcu, 0x5e24u, 0x45dau, 0xa38fe32cc349a9a0uL)), stepCount, out.ptr))
        out.value?.let { windows.ui.composition.StepEasingFunction(it) }
    }
    fun createHostBackdropBrush(): windows.ui.composition.CompositionBackdropBrush? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor3_6(query(this@Compositor.ptr, guidOf(0xc9dd8ef0u, 0x6eb1u, 0x4e3cu, 0xa658675d9c64d4abuL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionBackdropBrush(it) }
    }
    fun createColorGradientStop(): windows.ui.composition.CompositionColorGradientStop? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor4_6(query(this@Compositor.ptr, guidOf(0xae47e78au, 0x7910u, 0x4425u, 0xa482a05b758adce9uL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionColorGradientStop(it) }
    }
    fun createColorGradientStop(offset: Float, color: windows.ui.Color): windows.ui.composition.CompositionColorGradientStop? = memScoped {
        val s1 = allocArray<LongVar>(1)
        color.write(s1)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor4_7(query(this@Compositor.ptr, guidOf(0xae47e78au, 0x7910u, 0x4425u, 0xa482a05b758adce9uL)), offset, byValue(s1, 4L), out.ptr))
        out.value?.let { windows.ui.composition.CompositionColorGradientStop(it) }
    }
    fun createLinearGradientBrush(): windows.ui.composition.CompositionLinearGradientBrush? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor4_8(query(this@Compositor.ptr, guidOf(0xae47e78au, 0x7910u, 0x4425u, 0xa482a05b758adce9uL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionLinearGradientBrush(it) }
    }
    fun createSpringScalarAnimation(): windows.ui.composition.SpringScalarNaturalMotionAnimation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor4_9(query(this@Compositor.ptr, guidOf(0xae47e78au, 0x7910u, 0x4425u, 0xa482a05b758adce9uL)), out.ptr))
        out.value?.let { windows.ui.composition.SpringScalarNaturalMotionAnimation(it) }
    }
    fun createSpringVector2Animation(): windows.ui.composition.SpringVector2NaturalMotionAnimation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor4_10(query(this@Compositor.ptr, guidOf(0xae47e78au, 0x7910u, 0x4425u, 0xa482a05b758adce9uL)), out.ptr))
        out.value?.let { windows.ui.composition.SpringVector2NaturalMotionAnimation(it) }
    }
    fun createSpringVector3Animation(): windows.ui.composition.SpringVector3NaturalMotionAnimation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor4_11(query(this@Compositor.ptr, guidOf(0xae47e78au, 0x7910u, 0x4425u, 0xa482a05b758adce9uL)), out.ptr))
        out.value?.let { windows.ui.composition.SpringVector3NaturalMotionAnimation(it) }
    }
    var comment: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor5_6(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiICompositor5_7(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), h0))
        }
    var globalPlaybackRate: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiICompositor5_8(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICompositor5_9(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), value))
        }
    fun createBounceScalarAnimation(): windows.ui.composition.BounceScalarNaturalMotionAnimation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor5_10(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), out.ptr))
        out.value?.let { windows.ui.composition.BounceScalarNaturalMotionAnimation(it) }
    }
    fun createBounceVector2Animation(): windows.ui.composition.BounceVector2NaturalMotionAnimation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor5_11(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), out.ptr))
        out.value?.let { windows.ui.composition.BounceVector2NaturalMotionAnimation(it) }
    }
    fun createBounceVector3Animation(): windows.ui.composition.BounceVector3NaturalMotionAnimation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor5_12(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), out.ptr))
        out.value?.let { windows.ui.composition.BounceVector3NaturalMotionAnimation(it) }
    }
    fun createContainerShape(): windows.ui.composition.CompositionContainerShape? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor5_13(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionContainerShape(it) }
    }
    fun createEllipseGeometry(): windows.ui.composition.CompositionEllipseGeometry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor5_14(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionEllipseGeometry(it) }
    }
    fun createLineGeometry(): windows.ui.composition.CompositionLineGeometry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor5_15(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionLineGeometry(it) }
    }
    fun createPathGeometry(): windows.ui.composition.CompositionPathGeometry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor5_16(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionPathGeometry(it) }
    }
    fun createPathGeometry(path: windows.ui.composition.CompositionPath?): windows.ui.composition.CompositionPathGeometry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor5_17(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), path?.ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionPathGeometry(it) }
    }
    fun createPathKeyFrameAnimation(): windows.ui.composition.PathKeyFrameAnimation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor5_18(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), out.ptr))
        out.value?.let { windows.ui.composition.PathKeyFrameAnimation(it) }
    }
    fun createRectangleGeometry(): windows.ui.composition.CompositionRectangleGeometry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor5_19(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionRectangleGeometry(it) }
    }
    fun createRoundedRectangleGeometry(): windows.ui.composition.CompositionRoundedRectangleGeometry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor5_20(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionRoundedRectangleGeometry(it) }
    }
    fun createShapeVisual(): windows.ui.composition.ShapeVisual? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor5_21(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), out.ptr))
        out.value?.let { windows.ui.composition.ShapeVisual(it) }
    }
    fun createSpriteShape(): windows.ui.composition.CompositionSpriteShape? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor5_22(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionSpriteShape(it) }
    }
    fun createSpriteShape(geometry: windows.ui.composition.CompositionGeometry?): windows.ui.composition.CompositionSpriteShape? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor5_23(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), geometry?.ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionSpriteShape(it) }
    }
    fun createViewBox(): windows.ui.composition.CompositionViewBox? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor5_24(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionViewBox(it) }
    }
    suspend fun requestCommitAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositor5_25(query(this@Compositor.ptr, guidOf(0x48ea31adu, 0x7fcdu, 0x4076u, 0xa79c90cc4b852c9buL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun createGeometricClip(): windows.ui.composition.CompositionGeometricClip? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor6_6(query(this@Compositor.ptr, guidOf(0x7a38b2bdu, 0xcec8u, 0x4eebu, 0x830fd8d07aedebc3uL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionGeometricClip(it) }
    }
    fun createGeometricClip(geometry: windows.ui.composition.CompositionGeometry?): windows.ui.composition.CompositionGeometricClip? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor6_7(query(this@Compositor.ptr, guidOf(0x7a38b2bdu, 0xcec8u, 0x4eebu, 0x830fd8d07aedebc3uL)), geometry?.ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionGeometricClip(it) }
    }
    fun createRedirectVisual(): windows.ui.composition.RedirectVisual? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor6_8(query(this@Compositor.ptr, guidOf(0x7a38b2bdu, 0xcec8u, 0x4eebu, 0x830fd8d07aedebc3uL)), out.ptr))
        out.value?.let { windows.ui.composition.RedirectVisual(it) }
    }
    fun createRedirectVisual(source: windows.ui.composition.Visual?): windows.ui.composition.RedirectVisual? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor6_9(query(this@Compositor.ptr, guidOf(0x7a38b2bdu, 0xcec8u, 0x4eebu, 0x830fd8d07aedebc3uL)), source?.ptr, out.ptr))
        out.value?.let { windows.ui.composition.RedirectVisual(it) }
    }
    fun createBooleanKeyFrameAnimation(): windows.ui.composition.BooleanKeyFrameAnimation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor6_10(query(this@Compositor.ptr, guidOf(0x7a38b2bdu, 0xcec8u, 0x4eebu, 0x830fd8d07aedebc3uL)), out.ptr))
        out.value?.let { windows.ui.composition.BooleanKeyFrameAnimation(it) }
    }
    fun createProjectedShadowCaster(): windows.ui.composition.CompositionProjectedShadowCaster? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositorWithProjectedShadow_6(query(this@Compositor.ptr, guidOf(0xa2e6330eu, 0x8a60u, 0x5a38u, 0xbb85b44ea901677cuL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionProjectedShadowCaster(it) }
    }
    fun createProjectedShadow(): windows.ui.composition.CompositionProjectedShadow? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositorWithProjectedShadow_7(query(this@Compositor.ptr, guidOf(0xa2e6330eu, 0x8a60u, 0x5a38u, 0xbb85b44ea901677cuL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionProjectedShadow(it) }
    }
    fun createProjectedShadowReceiver(): windows.ui.composition.CompositionProjectedShadowReceiver? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositorWithProjectedShadow_8(query(this@Compositor.ptr, guidOf(0xa2e6330eu, 0x8a60u, 0x5a38u, 0xbb85b44ea901677cuL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionProjectedShadowReceiver(it) }
    }
    fun createRadialGradientBrush(): windows.ui.composition.CompositionRadialGradientBrush? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositorWithRadialGradient_6(query(this@Compositor.ptr, guidOf(0x98b9c1a7u, 0x8e71u, 0x4b53u, 0xb4a869ba5d19dc5buL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionRadialGradientBrush(it) }
    }
    fun createVisualSurface(): windows.ui.composition.CompositionVisualSurface? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositorWithVisualSurface_6(query(this@Compositor.ptr, guidOf(0xcfa1658bu, 0x123u, 0x4551u, 0x889189bdcc40322buL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionVisualSurface(it) }
    }
    val dispatcherQueue: windows.system.DispatcherQueue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor7_6(query(this@Compositor.ptr, guidOf(0xd3483fadu, 0x9a12u, 0x53bau, 0xbfc888b7ff7977c6uL)), out.ptr))
        out.value?.let { windows.system.DispatcherQueue(it) }
    }
    fun createAnimationPropertyInfo(): windows.ui.composition.AnimationPropertyInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor7_7(query(this@Compositor.ptr, guidOf(0xd3483fadu, 0x9a12u, 0x53bau, 0xbfc888b7ff7977c6uL)), out.ptr))
        out.value?.let { windows.ui.composition.AnimationPropertyInfo(it) }
    }
    fun createRectangleClip(): windows.ui.composition.RectangleClip? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor7_8(query(this@Compositor.ptr, guidOf(0xd3483fadu, 0x9a12u, 0x53bau, 0xbfc888b7ff7977c6uL)), out.ptr))
        out.value?.let { windows.ui.composition.RectangleClip(it) }
    }
    fun createRectangleClip(left: Float, top: Float, right: Float, bottom: Float): windows.ui.composition.RectangleClip? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor7_9(query(this@Compositor.ptr, guidOf(0xd3483fadu, 0x9a12u, 0x53bau, 0xbfc888b7ff7977c6uL)), left, top, right, bottom, out.ptr))
        out.value?.let { windows.ui.composition.RectangleClip(it) }
    }
    fun createRectangleClip(left: Float, top: Float, right: Float, bottom: Float, topLeftRadius: windows.foundation.numerics.Vector2, topRightRadius: windows.foundation.numerics.Vector2, bottomRightRadius: windows.foundation.numerics.Vector2, bottomLeftRadius: windows.foundation.numerics.Vector2): windows.ui.composition.RectangleClip? = memScoped {
        val s4 = allocArray<LongVar>(1)
        topLeftRadius.write(s4)
        val s5 = allocArray<LongVar>(1)
        topRightRadius.write(s5)
        val s6 = allocArray<LongVar>(1)
        bottomRightRadius.write(s6)
        val s7 = allocArray<LongVar>(1)
        bottomLeftRadius.write(s7)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor7_10(query(this@Compositor.ptr, guidOf(0xd3483fadu, 0x9a12u, 0x53bau, 0xbfc888b7ff7977c6uL)), left, top, right, bottom, byValue(s4, 8L), byValue(s5, 8L), byValue(s6, 8L), byValue(s7, 8L), out.ptr))
        out.value?.let { windows.ui.composition.RectangleClip(it) }
    }
    fun tryCreateBlurredWallpaperBackdropBrush(): windows.ui.composition.CompositionBackdropBrush? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositorWithBlurredWallpaperBackdropBrush_6(query(this@Compositor.ptr, guidOf(0xd8fb190u, 0xf122u, 0x5b8du, 0x9fdd543b0d8eb7f3uL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionBackdropBrush(it) }
    }
    fun createAnimationController(): windows.ui.composition.AnimationController? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositor8_6(query(this@Compositor.ptr, guidOf(0x9a0bdee2u, 0xfe7bu, 0x5f62u, 0xa3669cf8effe2112uL)), out.ptr))
        out.value?.let { windows.ui.composition.AnimationController(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_20847(query(this@Compositor.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb403ca50u, 0x7f8cu, 0x4e83u, 0x985fcc45060036d8uL)
        val maxGlobalPlaybackRate: Float get() = memScoped {
            val out = alloc<FloatVar>()
            checkHresult(abiICompositorStatics_6(factory("Windows.UI.Composition.Compositor", guidOf(0x80db93eu, 0x121eu, 0x4d97u, 0x8b741dfcf91987eauL)), out.ptr))
            out.value
        }
    
        val minGlobalPlaybackRate: Float get() = memScoped {
            val out = alloc<FloatVar>()
            checkHresult(abiICompositorStatics_7(factory("Windows.UI.Composition.Compositor", guidOf(0x80db93eu, 0x121eu, 0x4d97u, 0x8b741dfcf91987eauL)), out.ptr))
            out.value
        }
    
    }
}

private fun abiIContainerVisual_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContainerVisual(ptr: COpaquePointer) : Inspectable(ptr) {
    val children: windows.ui.composition.VisualCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContainerVisual_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.VisualCollection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f6bc74u, 0xed20u, 0x4773u, 0xafe6d49b4a93db32uL)
    }
}

private fun abiICubicBezierEasingFunction_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICubicBezierEasingFunction_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CubicBezierEasingFunction(ptr: COpaquePointer) : Inspectable(ptr) {
    val controlPoint1: windows.foundation.numerics.Vector2 get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICubicBezierEasingFunction_6(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
    val controlPoint2: windows.foundation.numerics.Vector2 get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICubicBezierEasingFunction_7(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32350666u, 0xc1e8u, 0x44f9u, 0x96b8c98acf0ae698uL)
    }
}

private fun abiIDelegatedInkTrailVisual_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDelegatedInkTrailVisual_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDelegatedInkTrailVisualStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDelegatedInkTrailVisualStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class DelegatedInkTrailVisual(ptr: COpaquePointer) : Inspectable(ptr) {
    fun removeTrailPoints(generationId: UInt): Unit = memScoped {
        checkHresult(abiIDelegatedInkTrailVisual_8(ptr, generationId))
        Unit
    }
    fun startNewTrail(color: windows.ui.Color): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        color.write(s0)
        checkHresult(abiIDelegatedInkTrailVisual_9(ptr, byValue(s0, 4L)))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x856e60b1u, 0xe1abu, 0x5b23u, 0x8e3dd513f221c998uL)
        fun create(compositor: windows.ui.composition.Compositor?): windows.ui.composition.DelegatedInkTrailVisual? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDelegatedInkTrailVisualStatics_6(factory("Windows.UI.Composition.DelegatedInkTrailVisual", guidOf(0xdaf6bd5u, 0x42c6u, 0x555cu, 0x9267e0ac663af836uL)), compositor?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.DelegatedInkTrailVisual(it) }
        }
    
        fun createForSwapChain(compositor: windows.ui.composition.Compositor?, swapChain: Inspectable?): windows.ui.composition.DelegatedInkTrailVisual? = memScoped {
            val q1 = swapChain?.let { query(it.ptr, guidOf(0x1527540du, 0x42c7u, 0x47a6u, 0xa408668f79a90dfbuL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDelegatedInkTrailVisualStatics_7(factory("Windows.UI.Composition.DelegatedInkTrailVisual", guidOf(0xdaf6bd5u, 0x42c6u, 0x555cu, 0x9267e0ac663af836uL)), compositor?.ptr, q1, out.ptr))
            out.value?.let { windows.ui.composition.DelegatedInkTrailVisual(it) }
        }
    
    }
}

private fun abiIDistantLight_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDistantLight_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDistantLight_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDistantLight_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDistantLight_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDistantLight_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDistantLight2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDistantLight2_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class DistantLight(ptr: COpaquePointer) : Inspectable(ptr) {
    var color: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDistantLight_6(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIDistantLight_7(ptr, byValue(s0, 4L)))
        }
    var coordinateSpace: windows.ui.composition.Visual?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDistantLight_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.Visual(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDistantLight_9(ptr, value?.ptr))
        }
    var direction: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIDistantLight_10(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIDistantLight_11(ptr, byValue(s0, 12L)))
        }
    var intensity: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIDistantLight2_6(query(this@DistantLight.ptr, guidOf(0xdbcdaa1cu, 0x294bu, 0x48d7u, 0xb60e76df64aa392buL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDistantLight2_7(query(this@DistantLight.ptr, guidOf(0xdbcdaa1cu, 0x294bu, 0x48d7u, 0xb60e76df64aa392buL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x318cfafcu, 0x5ce3u, 0x4b55u, 0xab5d07a00353ac99uL)
    }
}

private fun abiIDropShadow_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDropShadow_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDropShadow_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDropShadow_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDropShadow_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDropShadow_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDropShadow_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDropShadow_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDropShadow_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDropShadow_15(self: COpaquePointer?, a0: Float): Int = method(self, 15).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDropShadow2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDropShadow2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class DropShadow(ptr: COpaquePointer) : Inspectable(ptr) {
    var blurRadius: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIDropShadow_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDropShadow_7(ptr, value))
        }
    var color: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDropShadow_8(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIDropShadow_9(ptr, byValue(s0, 4L)))
        }
    var mask: windows.ui.composition.CompositionBrush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDropShadow_10(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionBrush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIDropShadow_11(ptr, value?.ptr))
        }
    var offset: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIDropShadow_12(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIDropShadow_13(ptr, byValue(s0, 12L)))
        }
    var opacity: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIDropShadow_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDropShadow_15(ptr, value))
        }
    var sourcePolicy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDropShadow2_6(query(this@DropShadow.ptr, guidOf(0x6c4218bcu, 0x15b9u, 0x4c2du, 0x8d4a0767df11977auL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIDropShadow2_7(query(this@DropShadow.ptr, guidOf(0x6c4218bcu, 0x15b9u, 0x4c2du, 0x8d4a0767df11977auL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb977c07u, 0xa154u, 0x4851u, 0x85e7a8924c84fad8uL)
    }
}

private fun abiIElasticEasingFunction_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIElasticEasingFunction_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIElasticEasingFunction_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ElasticEasingFunction(ptr: COpaquePointer) : Inspectable(ptr) {
    val mode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIElasticEasingFunction_6(ptr, out.ptr))
        out.value
    }
    val oscillations: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIElasticEasingFunction_7(ptr, out.ptr))
        out.value
    }
    val springiness: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIElasticEasingFunction_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66de6285u, 0x54eu, 0x5594u, 0x8475c22cb51f1bd5uL)
    }
}

private fun abiIExponentialEasingFunction_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExponentialEasingFunction_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ExponentialEasingFunction(ptr: COpaquePointer) : Inspectable(ptr) {
    val mode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIExponentialEasingFunction_6(ptr, out.ptr))
        out.value
    }
    val exponent: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIExponentialEasingFunction_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f7d1a51u, 0x98d2u, 0x5638u, 0xa34a00486554c750uL)
    }
}

private fun abiIExpressionAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExpressionAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ExpressionAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    var expression: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIExpressionAnimation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIExpressionAnimation_7(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6acc5431u, 0x7d3du, 0x4bf3u, 0xabb6f44bdc4888c1uL)
    }
}

class IAnimationObject(ptr: COpaquePointer) : Inspectable(ptr) {
    fun populatePropertyInfo(propertyName: String, propertyInfo: windows.ui.composition.AnimationPropertyInfo?): Unit = memScoped {
        val h0 = hstringOf(propertyName)
        checkHresult(abiIAnimationObject_6(ptr, h0, propertyInfo?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7141e0au, 0x4b8u, 0x4fc5u, 0xa4dc195392e57807uL)
    }
}

class ICompositionAnimationBase(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c2c2999u, 0xe818u, 0x48d3u, 0xa6ddd78c82f8ace9uL)
    }
}

private fun abiICompositionSupportsSystemBackdrop_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionSupportsSystemBackdrop_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ICompositionSupportsSystemBackdrop(ptr: COpaquePointer) : Inspectable(ptr) {
    var systemBackdrop: windows.ui.composition.CompositionBrush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionSupportsSystemBackdrop_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionBrush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionSupportsSystemBackdrop_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x397dafe4u, 0xb6c2u, 0x5bb9u, 0x951df5707de8b7bcuL)
    }
}

class ICompositionSurface(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1527540du, 0x42c7u, 0x47a6u, 0xa408668f79a90dfbuL)
    }
}

private fun abiICompositionSurfaceFacade_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ICompositionSurfaceFacade(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getRealSurface(): windows.ui.composition.ICompositionSurface? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionSurfaceFacade_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ICompositionSurface(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe01622c8u, 0x2332u, 0x55c7u, 0x8868a7312c5c229duL)
    }
}

class IVisualElement(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e64612u, 0x1d82u, 0x42f4u, 0x8e3fa722ded33fc7uL)
    }
}

private fun abiIVisualElement2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVisualElement2(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getVisualInternal(): windows.ui.composition.Visual? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualElement2_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.Visual(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x993ae8a0u, 0x6057u, 0x5e40u, 0x918ce06e0b7e7c64uL)
    }
}

val IID_IIterator_IKeyValuePair_String_ICompositionAnimationBase: CValue<GUID> get() = guidOf(0x85924e77u, 0xfc46u, 0x5a0du, 0xbdaf463c4f86c172uL)

val IID_IKeyValuePair_String_ICompositionAnimationBase: CValue<GUID> get() = guidOf(0x3b9a274fu, 0x891du, 0x5208u, 0x96bbe3f40c809e9buL)

private fun abiIKeyValuePair_2_6_21121(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_21122(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_ICompositionAnimationBase(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_21121(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: windows.ui.composition.ICompositionAnimationBase? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_21122(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ICompositionAnimationBase(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b9a274fu, 0x891du, 0x5208u, 0x96bbe3f40c809e9buL)
    }
}

class IIterator_IKeyValuePair_String_ICompositionAnimationBase(ptr: COpaquePointer) : ComIterator<windows.ui.composition.IKeyValuePair_String_ICompositionAnimationBase?>(ptr) {
    override val current: windows.ui.composition.IKeyValuePair_String_ICompositionAnimationBase? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_20679(ptr, out.ptr))
        out.value?.let { windows.ui.composition.IKeyValuePair_String_ICompositionAnimationBase(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_20680(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_20681(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85924e77u, 0xfc46u, 0x5a0du, 0xbdaf463c4f86c172uL)
    }
}

private fun abiIMap_2_6_21123(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_21124(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_21125(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_ICompositionAnimationBase: CValue<GUID> get() = guidOf(0xb65e6eceu, 0xd9afu, 0x5d4au, 0xabaac08e34a5f815uL)

private fun abiIMapView_2_6_21126(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_21127(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_21128(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_ICompositionAnimationBase(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.ui.composition.ICompositionAnimationBase? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_21126(ptr, h0, out.ptr))
        out.value?.let { windows.ui.composition.ICompositionAnimationBase(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_21127(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_21128(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb65e6eceu, 0xd9afu, 0x5d4au, 0xabaac08e34a5f815uL)
    }
}

private fun abiIMap_2_9_21129(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_21130(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_21131(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_21132(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ImplicitAnimationCollection(ptr: COpaquePointer) : ComIterable<windows.ui.composition.IKeyValuePair_String_ICompositionAnimationBase?>(ptr) {
    override fun first(): windows.ui.composition.IIterator_IKeyValuePair_String_ICompositionAnimationBase? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_20682(query(this@ImplicitAnimationCollection.ptr, guidOf(0xc739c420u, 0x64b2u, 0x53f2u, 0x89b905906aba7cb0uL)), out.ptr))
        out.value?.let { windows.ui.composition.IIterator_IKeyValuePair_String_ICompositionAnimationBase(it) }
    }
    fun lookup(key: String): windows.ui.composition.ICompositionAnimationBase? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_21123(query(this@ImplicitAnimationCollection.ptr, guidOf(0x4ba9aa1du, 0x57acu, 0x54deu, 0xa807b52e689bfc04uL)), h0, out.ptr))
        out.value?.let { windows.ui.composition.ICompositionAnimationBase(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_21124(query(this@ImplicitAnimationCollection.ptr, guidOf(0x4ba9aa1du, 0x57acu, 0x54deu, 0xa807b52e689bfc04uL)), out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_21125(query(this@ImplicitAnimationCollection.ptr, guidOf(0x4ba9aa1du, 0x57acu, 0x54deu, 0xa807b52e689bfc04uL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.ui.composition.IMapView_String_ICompositionAnimationBase? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_21129(query(this@ImplicitAnimationCollection.ptr, guidOf(0x4ba9aa1du, 0x57acu, 0x54deu, 0xa807b52e689bfc04uL)), out.ptr))
        out.value?.let { windows.ui.composition.IMapView_String_ICompositionAnimationBase(it) }
    }
    fun insert(key: String, value0: Inspectable?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val q1 = value0?.let { query(it.ptr, guidOf(0x1c2c2999u, 0xe818u, 0x48d3u, 0xa6ddd78c82f8ace9uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_21130(query(this@ImplicitAnimationCollection.ptr, guidOf(0x4ba9aa1du, 0x57acu, 0x54deu, 0xa807b52e689bfc04uL)), h0, q1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_21131(query(this@ImplicitAnimationCollection.ptr, guidOf(0x4ba9aa1du, 0x57acu, 0x54deu, 0xa807b52e689bfc04uL)), h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_21132(query(this@ImplicitAnimationCollection.ptr, guidOf(0x4ba9aa1du, 0x57acu, 0x54deu, 0xa807b52e689bfc04uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x598a3ffu, 0xa92u, 0x4c9du, 0xa427b25519250dbfuL)
    }
}

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_21126(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_21127(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_21128(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

val IID_IIterator_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0x5eb86f1u, 0x7140u, 0x5517u, 0xb88dcbaebe57e6b1uL)

val IID_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0x60310303u, 0x49c5u, 0x52e6u, 0xabc6a9b36eccc716uL)

class IKeyValuePair_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_21121(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_21122(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60310303u, 0x49c5u, 0x52e6u, 0xabc6a9b36eccc716uL)
    }
}

class IIterator_IKeyValuePair_String_String(ptr: COpaquePointer) : ComIterator<windows.ui.composition.IKeyValuePair_String_String?>(ptr) {
    override val current: windows.ui.composition.IKeyValuePair_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_20679(ptr, out.ptr))
        out.value?.let { windows.ui.composition.IKeyValuePair_String_String(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_20680(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_20681(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5eb86f1u, 0x7140u, 0x5517u, 0xb88dcbaebe57e6b1uL)
    }
}

class InitialValueExpressionCollection(ptr: COpaquePointer) : ComIterable<windows.ui.composition.IKeyValuePair_String_String?>(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_21123(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_21124(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_21125(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.ui.composition.IMapView_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_21129(ptr, out.ptr))
        out.value?.let { windows.ui.composition.IMapView_String_String(it) }
    }
    fun insert(key: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_21130(ptr, h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_21131(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_21132(ptr))
        Unit
    }
    override fun first(): windows.ui.composition.IIterator_IKeyValuePair_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_20682(query(this@InitialValueExpressionCollection.ptr, guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)), out.ptr))
        out.value?.let { windows.ui.composition.IIterator_IKeyValuePair_String_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)
    }
}

data class InkTrailPoint(val point: windows.foundation.Point, val radius: Float) {
    fun write(memory: COpaquePointer) {
        point.write(shifted(memory, 0L))
        fieldAt<FloatVar>(memory, 8L).value = radius
    }

    companion object {
        fun read(memory: COpaquePointer): InkTrailPoint = InkTrailPoint(windows.foundation.Point.read(shifted(memory, 0L)), fieldAt<FloatVar>(memory, 8L).value)
    }
}

private fun abiIInsetClip_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInsetClip_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInsetClip_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInsetClip_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInsetClip_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInsetClip_11(self: COpaquePointer?, a0: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInsetClip_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInsetClip_13(self: COpaquePointer?, a0: Float): Int = method(self, 13).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class InsetClip(ptr: COpaquePointer) : Inspectable(ptr) {
    var bottomInset: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInsetClip_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInsetClip_7(ptr, value))
        }
    var leftInset: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInsetClip_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInsetClip_9(ptr, value))
        }
    var rightInset: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInsetClip_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInsetClip_11(ptr, value))
        }
    var topInset: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInsetClip_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInsetClip_13(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e73e647u, 0x84c7u, 0x477au, 0xb4745880e0442e15uL)
    }
}

private fun abiIKeyFrameAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyFrameAnimation_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIKeyFrameAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyFrameAnimation_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIKeyFrameAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyFrameAnimation_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIKeyFrameAnimation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyFrameAnimation_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIKeyFrameAnimation_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyFrameAnimation_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyFrameAnimation_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIKeyFrameAnimation_17(self: COpaquePointer?, a0: Float, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIKeyFrameAnimation_18(self: COpaquePointer?, a0: Float, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Float, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIKeyFrameAnimation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyFrameAnimation2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIKeyFrameAnimation3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyFrameAnimation3_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class KeyFrameAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    var delayTime: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIKeyFrameAnimation_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIKeyFrameAnimation_7(ptr, byValue(s0, 8L)))
        }
    var duration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIKeyFrameAnimation_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIKeyFrameAnimation_9(ptr, byValue(s0, 8L)))
        }
    var iterationBehavior: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyFrameAnimation_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIKeyFrameAnimation_11(ptr, value))
        }
    var iterationCount: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyFrameAnimation_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIKeyFrameAnimation_13(ptr, value))
        }
    val keyFrameCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyFrameAnimation_14(ptr, out.ptr))
        out.value
    }
    var stopBehavior: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyFrameAnimation_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIKeyFrameAnimation_16(ptr, value))
        }
    fun insertExpressionKeyFrame(normalizedProgressKey: Float, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIKeyFrameAnimation_17(ptr, normalizedProgressKey, h1))
        Unit
    }
    fun insertExpressionKeyFrame(normalizedProgressKey: Float, value0: String, easingFunction: windows.ui.composition.CompositionEasingFunction?): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIKeyFrameAnimation_18(ptr, normalizedProgressKey, h1, easingFunction?.ptr))
        Unit
    }
    var direction: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyFrameAnimation2_6(query(this@KeyFrameAnimation.ptr, guidOf(0xf4b488bbu, 0x2940u, 0x4ec0u, 0xa41aeb6d801a2f18uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIKeyFrameAnimation2_7(query(this@KeyFrameAnimation.ptr, guidOf(0xf4b488bbu, 0x2940u, 0x4ec0u, 0xa41aeb6d801a2f18uL)), value))
        }
    var delayBehavior: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIKeyFrameAnimation3_6(query(this@KeyFrameAnimation.ptr, guidOf(0x845bf0b4u, 0xd8deu, 0x462fu, 0x8753c80d43c6ff5auL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIKeyFrameAnimation3_7(query(this@KeyFrameAnimation.ptr, guidOf(0x845bf0b4u, 0xd8deu, 0x462fu, 0x8753c80d43c6ff5auL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x126e7f22u, 0x3ae9u, 0x4540u, 0x9a8adeae8a4a4a84uL)
    }
}

private fun abiILayerVisual_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILayerVisual_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILayerVisual2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILayerVisual2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LayerVisual(ptr: COpaquePointer) : Inspectable(ptr) {
    var effect: windows.ui.composition.CompositionEffectBrush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILayerVisual_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionEffectBrush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiILayerVisual_7(ptr, value?.ptr))
        }
    var shadow: windows.ui.composition.CompositionShadow?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILayerVisual2_6(query(this@LayerVisual.ptr, guidOf(0x98f9aeebu, 0x6f23u, 0x49f1u, 0x90b11f59a14fbce3uL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionShadow(it) }
    }
        set(value) = memScoped {
            checkHresult(abiILayerVisual2_7(query(this@LayerVisual.ptr, guidOf(0x98f9aeebu, 0x6f23u, 0x49f1u, 0x90b11f59a14fbce3uL)), value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf843985u, 0x444u, 0x4887u, 0x8e83b40b253f822cuL)
    }
}

class LinearEasingFunction(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9400975au, 0xc7a6u, 0x46b3u, 0xacf71a268a0a117duL)
    }
}

private fun abiINaturalMotionAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINaturalMotionAnimation_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiINaturalMotionAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINaturalMotionAnimation_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiINaturalMotionAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINaturalMotionAnimation_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class NaturalMotionAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    var delayBehavior: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINaturalMotionAnimation_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiINaturalMotionAnimation_7(ptr, value))
        }
    var delayTime: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiINaturalMotionAnimation_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiINaturalMotionAnimation_9(ptr, byValue(s0, 8L)))
        }
    var stopBehavior: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINaturalMotionAnimation_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiINaturalMotionAnimation_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x438de12du, 0x769bu, 0x4821u, 0xa949284a6547e873uL)
    }
}

private fun abiIPathKeyFrameAnimation_6(self: COpaquePointer?, a0: Float, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPathKeyFrameAnimation_7(self: COpaquePointer?, a0: Float, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Float, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class PathKeyFrameAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun insertKeyFrame(normalizedProgressKey: Float, path: windows.ui.composition.CompositionPath?): Unit = memScoped {
        checkHresult(abiIPathKeyFrameAnimation_6(ptr, normalizedProgressKey, path?.ptr))
        Unit
    }
    fun insertKeyFrame(normalizedProgressKey: Float, path: windows.ui.composition.CompositionPath?, easingFunction: windows.ui.composition.CompositionEasingFunction?): Unit = memScoped {
        checkHresult(abiIPathKeyFrameAnimation_7(ptr, normalizedProgressKey, path?.ptr, easingFunction?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9d0d18c9u, 0x1576u, 0x4b3fu, 0xbe601d5031f5e71buL)
    }
}

private fun abiIPointLight_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointLight_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPointLight_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointLight_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIPointLight_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointLight_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointLight_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointLight_13(self: COpaquePointer?, a0: Float): Int = method(self, 13).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIPointLight_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointLight_15(self: COpaquePointer?, a0: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPointLight_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointLight_17(self: COpaquePointer?, a0: Float): Int = method(self, 17).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIPointLight2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointLight2_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIPointLight3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointLight3_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIPointLight3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointLight3_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class PointLight(ptr: COpaquePointer) : Inspectable(ptr) {
    var color: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPointLight_6(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIPointLight_7(ptr, byValue(s0, 4L)))
        }
    var constantAttenuation: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIPointLight_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPointLight_9(ptr, value))
        }
    var coordinateSpace: windows.ui.composition.Visual?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPointLight_10(ptr, out.ptr))
        out.value?.let { windows.ui.composition.Visual(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIPointLight_11(ptr, value?.ptr))
        }
    var linearAttenuation: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIPointLight_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPointLight_13(ptr, value))
        }
    var offset: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIPointLight_14(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIPointLight_15(ptr, byValue(s0, 12L)))
        }
    var quadraticAttenuation: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIPointLight_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPointLight_17(ptr, value))
        }
    var intensity: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIPointLight2_6(query(this@PointLight.ptr, guidOf(0xefe98f2cu, 0x678u, 0x4f69u, 0xb164a810d995bcb7uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPointLight2_7(query(this@PointLight.ptr, guidOf(0xefe98f2cu, 0x678u, 0x4f69u, 0xb164a810d995bcb7uL)), value))
        }
    var minAttenuationCutoff: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIPointLight3_6(query(this@PointLight.ptr, guidOf(0x4c0a8367u, 0xd4e9u, 0x468au, 0x87ae7ba43ab29485uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPointLight3_7(query(this@PointLight.ptr, guidOf(0x4c0a8367u, 0xd4e9u, 0x468au, 0x87ae7ba43ab29485uL)), value))
        }
    var maxAttenuationCutoff: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIPointLight3_8(query(this@PointLight.ptr, guidOf(0x4c0a8367u, 0xd4e9u, 0x468au, 0x87ae7ba43ab29485uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPointLight3_9(query(this@PointLight.ptr, guidOf(0x4c0a8367u, 0xd4e9u, 0x468au, 0x87ae7ba43ab29485uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb18545b3u, 0xc5au, 0x4ab0u, 0xbedc4f3546948272uL)
    }
}

private fun abiIPowerEasingFunction_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPowerEasingFunction_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PowerEasingFunction(ptr: COpaquePointer) : Inspectable(ptr) {
    val mode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPowerEasingFunction_6(ptr, out.ptr))
        out.value
    }
    val power: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIPowerEasingFunction_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3ff53d6u, 0x138bu, 0x5815u, 0x891ab7f615ccc563uL)
    }
}

private fun abiIQuaternionKeyFrameAnimation_6(self: COpaquePointer?, a0: Float, a1: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(self), a0, a1)

private fun abiIQuaternionKeyFrameAnimation_7(self: COpaquePointer?, a0: Float, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Float, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class QuaternionKeyFrameAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun insertKeyFrame(normalizedProgressKey: Float, value0: windows.foundation.numerics.Quaternion): Unit = memScoped {
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiIQuaternionKeyFrameAnimation_6(ptr, normalizedProgressKey, byValue(s1, 16L)))
        Unit
    }
    fun insertKeyFrame(normalizedProgressKey: Float, value0: windows.foundation.numerics.Quaternion, easingFunction: windows.ui.composition.CompositionEasingFunction?): Unit = memScoped {
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiIQuaternionKeyFrameAnimation_7(ptr, normalizedProgressKey, byValue(s1, 16L), easingFunction?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x404e5835u, 0xecf6u, 0x4240u, 0x8520671279cf36bcuL)
    }
}

private fun abiIRectangleClip_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRectangleClip_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIRectangleClip_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRectangleClip_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIRectangleClip_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRectangleClip_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIRectangleClip_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRectangleClip_13(self: COpaquePointer?, a0: Float): Int = method(self, 13).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIRectangleClip_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRectangleClip_15(self: COpaquePointer?, a0: Float): Int = method(self, 15).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIRectangleClip_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRectangleClip_17(self: COpaquePointer?, a0: Float): Int = method(self, 17).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIRectangleClip_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRectangleClip_19(self: COpaquePointer?, a0: Long): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIRectangleClip_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRectangleClip_21(self: COpaquePointer?, a0: Long): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class RectangleClip(ptr: COpaquePointer) : Inspectable(ptr) {
    var bottom: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIRectangleClip_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRectangleClip_7(ptr, value))
        }
    var bottomLeftRadius: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIRectangleClip_8(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIRectangleClip_9(ptr, byValue(s0, 8L)))
        }
    var bottomRightRadius: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIRectangleClip_10(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIRectangleClip_11(ptr, byValue(s0, 8L)))
        }
    var left: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIRectangleClip_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRectangleClip_13(ptr, value))
        }
    var right: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIRectangleClip_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRectangleClip_15(ptr, value))
        }
    var top: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIRectangleClip_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIRectangleClip_17(ptr, value))
        }
    var topLeftRadius: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIRectangleClip_18(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIRectangleClip_19(ptr, byValue(s0, 8L)))
        }
    var topRightRadius: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIRectangleClip_20(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIRectangleClip_21(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3e7549eu, 0xb4u, 0x5b53u, 0x8be8353f6c433101uL)
    }
}

private fun abiIRedirectVisual_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRedirectVisual_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RedirectVisual(ptr: COpaquePointer) : Inspectable(ptr) {
    var source: windows.ui.composition.Visual?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRedirectVisual_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.Visual(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIRedirectVisual_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cc6e340u, 0x8b75u, 0x5422u, 0xb06f09ffe9f8617euL)
    }
}

private fun abiIRenderingDeviceReplacedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RenderingDeviceReplacedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val graphicsDevice: windows.ui.composition.CompositionGraphicsDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRenderingDeviceReplacedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionGraphicsDevice(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a31ac7du, 0x28bfu, 0x4e7au, 0x852471679d480f38uL)
    }
}

private fun abiIScalarKeyFrameAnimation_6(self: COpaquePointer?, a0: Float, a1: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(self), a0, a1)

private fun abiIScalarKeyFrameAnimation_7(self: COpaquePointer?, a0: Float, a1: Float, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Float, Float, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class ScalarKeyFrameAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun insertKeyFrame(normalizedProgressKey: Float, value0: Float): Unit = memScoped {
        checkHresult(abiIScalarKeyFrameAnimation_6(ptr, normalizedProgressKey, value0))
        Unit
    }
    fun insertKeyFrame(normalizedProgressKey: Float, value0: Float, easingFunction: windows.ui.composition.CompositionEasingFunction?): Unit = memScoped {
        checkHresult(abiIScalarKeyFrameAnimation_7(ptr, normalizedProgressKey, value0, easingFunction?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae288fa9u, 0x252cu, 0x4b95u, 0xa725bf85e38000a1uL)
    }
}

val IID_IReference_Single: CValue<GUID> get() = guidOf(0x719cc2bau, 0x3e76u, 0x5defu, 0x9f1a38d85a145ea8uL)

private fun abiIReference_1_6_21213(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Single(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIReference_1_6_21213(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x719cc2bau, 0x3e76u, 0x5defu, 0x9f1a38d85a145ea8uL)
    }
}

private fun abiIScalarNaturalMotionAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScalarNaturalMotionAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScalarNaturalMotionAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScalarNaturalMotionAnimation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScalarNaturalMotionAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScalarNaturalMotionAnimation_11(self: COpaquePointer?, a0: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class ScalarNaturalMotionAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    var finalValue: windows.ui.composition.IReference_Single?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScalarNaturalMotionAnimation_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.IReference_Single(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x719cc2bau, 0x3e76u, 0x5defu, 0x9f1a38d85a145ea8uL)) }
            checkHresult(abiIScalarNaturalMotionAnimation_7(ptr, q0))
        }
    var initialValue: windows.ui.composition.IReference_Single?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScalarNaturalMotionAnimation_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.IReference_Single(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x719cc2bau, 0x3e76u, 0x5defu, 0x9f1a38d85a145ea8uL)) }
            checkHresult(abiIScalarNaturalMotionAnimation_9(ptr, q0))
        }
    var initialVelocity: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIScalarNaturalMotionAnimation_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIScalarNaturalMotionAnimation_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94a94581u, 0xbf92u, 0x495bu, 0xb5bdd2c659430737uL)
    }
}

private fun abiIShapeVisual_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShapeVisual_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIShapeVisual_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ShapeVisual(ptr: COpaquePointer) : Inspectable(ptr) {
    val shapes: windows.ui.composition.CompositionShapeCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShapeVisual_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionShapeCollection(it) }
    }
    var viewBox: windows.ui.composition.CompositionViewBox?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShapeVisual_7(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionViewBox(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIShapeVisual_8(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2bd13c3u, 0xba7eu, 0x4b0fu, 0x9126ffb7536b8176uL)
    }
}

private fun abiISineEasingFunction_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SineEasingFunction(ptr: COpaquePointer) : Inspectable(ptr) {
    val mode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISineEasingFunction_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1b518bfu, 0x9563u, 0x5474u, 0xbd1344b2df4b1d58uL)
    }
}

private fun abiISpotLight_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpotLight_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISpotLight_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpotLight_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpotLight_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpotLight_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISpotLight_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpotLight_13(self: COpaquePointer?, a0: Float): Int = method(self, 13).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISpotLight_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpotLight_15(self: COpaquePointer?, a0: Float): Int = method(self, 15).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISpotLight_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpotLight_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISpotLight_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpotLight_19(self: COpaquePointer?, a0: Float): Int = method(self, 19).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISpotLight_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpotLight_21(self: COpaquePointer?, a0: Long): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISpotLight_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpotLight_23(self: COpaquePointer?, a0: Float): Int = method(self, 23).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISpotLight_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpotLight_25(self: COpaquePointer?, a0: Float): Int = method(self, 25).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISpotLight_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpotLight_27(self: COpaquePointer?, a0: Long): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISpotLight_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpotLight_29(self: COpaquePointer?, a0: Float): Int = method(self, 29).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISpotLight2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpotLight2_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISpotLight2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpotLight2_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISpotLight3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpotLight3_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISpotLight3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpotLight3_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

class SpotLight(ptr: COpaquePointer) : Inspectable(ptr) {
    var constantAttenuation: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISpotLight_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpotLight_7(ptr, value))
        }
    var coordinateSpace: windows.ui.composition.Visual?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpotLight_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.Visual(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISpotLight_9(ptr, value?.ptr))
        }
    var direction: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpotLight_10(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiISpotLight_11(ptr, byValue(s0, 12L)))
        }
    var innerConeAngle: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISpotLight_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpotLight_13(ptr, value))
        }
    var innerConeAngleInDegrees: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISpotLight_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpotLight_15(ptr, value))
        }
    var innerConeColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISpotLight_16(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISpotLight_17(ptr, byValue(s0, 4L)))
        }
    var linearAttenuation: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISpotLight_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpotLight_19(ptr, value))
        }
    var offset: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpotLight_20(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiISpotLight_21(ptr, byValue(s0, 12L)))
        }
    var outerConeAngle: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISpotLight_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpotLight_23(ptr, value))
        }
    var outerConeAngleInDegrees: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISpotLight_24(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpotLight_25(ptr, value))
        }
    var outerConeColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISpotLight_26(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISpotLight_27(ptr, byValue(s0, 4L)))
        }
    var quadraticAttenuation: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISpotLight_28(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpotLight_29(ptr, value))
        }
    var innerConeIntensity: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISpotLight2_6(query(this@SpotLight.ptr, guidOf(0x64ee615eu, 0x686u, 0x4deau, 0xa9e8bc3a8c701459uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpotLight2_7(query(this@SpotLight.ptr, guidOf(0x64ee615eu, 0x686u, 0x4deau, 0xa9e8bc3a8c701459uL)), value))
        }
    var outerConeIntensity: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISpotLight2_8(query(this@SpotLight.ptr, guidOf(0x64ee615eu, 0x686u, 0x4deau, 0xa9e8bc3a8c701459uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpotLight2_9(query(this@SpotLight.ptr, guidOf(0x64ee615eu, 0x686u, 0x4deau, 0xa9e8bc3a8c701459uL)), value))
        }
    var minAttenuationCutoff: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISpotLight3_6(query(this@SpotLight.ptr, guidOf(0xe4d03eeau, 0x131fu, 0x480eu, 0x859eb82705b74360uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpotLight3_7(query(this@SpotLight.ptr, guidOf(0xe4d03eeau, 0x131fu, 0x480eu, 0x859eb82705b74360uL)), value))
        }
    var maxAttenuationCutoff: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISpotLight3_8(query(this@SpotLight.ptr, guidOf(0xe4d03eeau, 0x131fu, 0x480eu, 0x859eb82705b74360uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpotLight3_9(query(this@SpotLight.ptr, guidOf(0xe4d03eeau, 0x131fu, 0x480eu, 0x859eb82705b74360uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5a9fe273u, 0x44a1u, 0x4f95u, 0xa4228fa5116bdb44uL)
    }
}

private fun abiISpringScalarNaturalMotionAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpringScalarNaturalMotionAnimation_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISpringScalarNaturalMotionAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpringScalarNaturalMotionAnimation_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class SpringScalarNaturalMotionAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    var dampingRatio: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISpringScalarNaturalMotionAnimation_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpringScalarNaturalMotionAnimation_7(ptr, value))
        }
    var period: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISpringScalarNaturalMotionAnimation_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISpringScalarNaturalMotionAnimation_9(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x572a95fu, 0x37f9u, 0x4fbeu, 0xb87b5cd03a89501cuL)
    }
}

private fun abiISpringVector2NaturalMotionAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpringVector2NaturalMotionAnimation_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISpringVector2NaturalMotionAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpringVector2NaturalMotionAnimation_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class SpringVector2NaturalMotionAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    var dampingRatio: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISpringVector2NaturalMotionAnimation_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpringVector2NaturalMotionAnimation_7(ptr, value))
        }
    var period: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISpringVector2NaturalMotionAnimation_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISpringVector2NaturalMotionAnimation_9(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23f494b5u, 0xee73u, 0x4f0fu, 0xa423402b946df4b3uL)
    }
}

private fun abiISpringVector3NaturalMotionAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpringVector3NaturalMotionAnimation_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiISpringVector3NaturalMotionAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpringVector3NaturalMotionAnimation_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class SpringVector3NaturalMotionAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    var dampingRatio: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiISpringVector3NaturalMotionAnimation_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpringVector3NaturalMotionAnimation_7(ptr, value))
        }
    var period: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISpringVector3NaturalMotionAnimation_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISpringVector3NaturalMotionAnimation_9(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c8749dfu, 0xd57bu, 0x4794u, 0x8e2dcecb11e194e5uL)
    }
}

private fun abiISpriteVisual_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpriteVisual_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpriteVisual2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpriteVisual2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpriteVisual(ptr: COpaquePointer) : Inspectable(ptr) {
    var brush: windows.ui.composition.CompositionBrush?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpriteVisual_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionBrush(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISpriteVisual_7(ptr, value?.ptr))
        }
    var shadow: windows.ui.composition.CompositionShadow?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpriteVisual2_6(query(this@SpriteVisual.ptr, guidOf(0x588c9664u, 0x997au, 0x4850u, 0x91fe53cb58f81ce9uL)), out.ptr))
        out.value?.let { windows.ui.composition.CompositionShadow(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISpriteVisual2_7(query(this@SpriteVisual.ptr, guidOf(0x588c9664u, 0x997au, 0x4850u, 0x91fe53cb58f81ce9uL)), value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e05581u, 0x1ad1u, 0x4f97u, 0x9757402d76e4233buL)
    }
}

private fun abiIStepEasingFunction_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStepEasingFunction_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIStepEasingFunction_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStepEasingFunction_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIStepEasingFunction_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStepEasingFunction_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStepEasingFunction_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStepEasingFunction_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStepEasingFunction_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStepEasingFunction_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class StepEasingFunction(ptr: COpaquePointer) : Inspectable(ptr) {
    var finalStep: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStepEasingFunction_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStepEasingFunction_7(ptr, value))
        }
    var initialStep: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStepEasingFunction_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStepEasingFunction_9(ptr, value))
        }
    var isFinalStepSingleFrame: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStepEasingFunction_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStepEasingFunction_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isInitialStepSingleFrame: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStepEasingFunction_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIStepEasingFunction_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var stepCount: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStepEasingFunction_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIStepEasingFunction_15(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0caa74bu, 0x560cu, 0x4a0bu, 0xa5f6206ca8c3ecd6uL)
    }
}

private fun abiIVector2KeyFrameAnimation_6(self: COpaquePointer?, a0: Float, a1: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(self), a0, a1)

private fun abiIVector2KeyFrameAnimation_7(self: COpaquePointer?, a0: Float, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Float, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class Vector2KeyFrameAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun insertKeyFrame(normalizedProgressKey: Float, value0: windows.foundation.numerics.Vector2): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiIVector2KeyFrameAnimation_6(ptr, normalizedProgressKey, byValue(s1, 8L)))
        Unit
    }
    fun insertKeyFrame(normalizedProgressKey: Float, value0: windows.foundation.numerics.Vector2, easingFunction: windows.ui.composition.CompositionEasingFunction?): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        value0.write(s1)
        checkHresult(abiIVector2KeyFrameAnimation_7(ptr, normalizedProgressKey, byValue(s1, 8L), easingFunction?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf414515u, 0x4e29u, 0x4f11u, 0xb55ebf2a6eb36294uL)
    }
}

val IID_IReference_Vector2: CValue<GUID> get() = guidOf(0x48f6a69eu, 0x8465u, 0x57aeu, 0x94009764087f65aduL)

class IReference_Vector2(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.numerics.Vector2 get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_21213(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x48f6a69eu, 0x8465u, 0x57aeu, 0x94009764087f65aduL)
    }
}

private fun abiIVector2NaturalMotionAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector2NaturalMotionAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector2NaturalMotionAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector2NaturalMotionAnimation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector2NaturalMotionAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector2NaturalMotionAnimation_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class Vector2NaturalMotionAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    var finalValue: windows.ui.composition.IReference_Vector2?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector2NaturalMotionAnimation_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.IReference_Vector2(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x48f6a69eu, 0x8465u, 0x57aeu, 0x94009764087f65aduL)) }
            checkHresult(abiIVector2NaturalMotionAnimation_7(ptr, q0))
        }
    var initialValue: windows.ui.composition.IReference_Vector2?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector2NaturalMotionAnimation_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.IReference_Vector2(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x48f6a69eu, 0x8465u, 0x57aeu, 0x94009764087f65aduL)) }
            checkHresult(abiIVector2NaturalMotionAnimation_9(ptr, q0))
        }
    var initialVelocity: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVector2NaturalMotionAnimation_10(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIVector2NaturalMotionAnimation_11(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3e0b7du, 0xe512u, 0x479du, 0xa00c77c93a30a395uL)
    }
}

private fun abiIVector3KeyFrameAnimation_6(self: COpaquePointer?, a0: Float, a1: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(self), a0, a1)

private fun abiIVector3KeyFrameAnimation_7(self: COpaquePointer?, a0: Float, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Float, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class Vector3KeyFrameAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun insertKeyFrame(normalizedProgressKey: Float, value0: windows.foundation.numerics.Vector3): Unit = memScoped {
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiIVector3KeyFrameAnimation_6(ptr, normalizedProgressKey, byValue(s1, 12L)))
        Unit
    }
    fun insertKeyFrame(normalizedProgressKey: Float, value0: windows.foundation.numerics.Vector3, easingFunction: windows.ui.composition.CompositionEasingFunction?): Unit = memScoped {
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiIVector3KeyFrameAnimation_7(ptr, normalizedProgressKey, byValue(s1, 12L), easingFunction?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8039daau, 0xa281u, 0x43c2u, 0xa73db68e3c533c40uL)
    }
}

val IID_IReference_Vector3: CValue<GUID> get() = guidOf(0x1ee770ffu, 0xc954u, 0x59cau, 0xa7546199a9be282cuL)

class IReference_Vector3(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIReference_1_6_21213(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ee770ffu, 0xc954u, 0x59cau, 0xa7546199a9be282cuL)
    }
}

private fun abiIVector3NaturalMotionAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector3NaturalMotionAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector3NaturalMotionAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector3NaturalMotionAnimation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector3NaturalMotionAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector3NaturalMotionAnimation_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class Vector3NaturalMotionAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    var finalValue: windows.ui.composition.IReference_Vector3?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector3NaturalMotionAnimation_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.IReference_Vector3(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x1ee770ffu, 0xc954u, 0x59cau, 0xa7546199a9be282cuL)) }
            checkHresult(abiIVector3NaturalMotionAnimation_7(ptr, q0))
        }
    var initialValue: windows.ui.composition.IReference_Vector3?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector3NaturalMotionAnimation_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.IReference_Vector3(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x1ee770ffu, 0xc954u, 0x59cau, 0xa7546199a9be282cuL)) }
            checkHresult(abiIVector3NaturalMotionAnimation_9(ptr, q0))
        }
    var initialVelocity: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVector3NaturalMotionAnimation_10(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIVector3NaturalMotionAnimation_11(ptr, byValue(s0, 12L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c17042cu, 0xe2cau, 0x45adu, 0x969e4e78b7b9ad41uL)
    }
}

private fun abiIVector4KeyFrameAnimation_6(self: COpaquePointer?, a0: Float, a1: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(self), a0, a1)

private fun abiIVector4KeyFrameAnimation_7(self: COpaquePointer?, a0: Float, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Float, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class Vector4KeyFrameAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun insertKeyFrame(normalizedProgressKey: Float, value0: windows.foundation.numerics.Vector4): Unit = memScoped {
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiIVector4KeyFrameAnimation_6(ptr, normalizedProgressKey, byValue(s1, 16L)))
        Unit
    }
    fun insertKeyFrame(normalizedProgressKey: Float, value0: windows.foundation.numerics.Vector4, easingFunction: windows.ui.composition.CompositionEasingFunction?): Unit = memScoped {
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiIVector4KeyFrameAnimation_7(ptr, normalizedProgressKey, byValue(s1, 16L), easingFunction?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2457945bu, 0xadddu, 0x4385u, 0x9606b6a3d5e4e1b9uL)
    }
}

private fun abiIVisual_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIVisual_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVisual_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVisual_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIVisual_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVisual_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVisual_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual_21(self: COpaquePointer?, a0: Long): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIVisual_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual_23(self: COpaquePointer?, a0: Float): Int = method(self, 23).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIVisual_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual_25(self: COpaquePointer?, a0: Long): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIVisual_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual_28(self: COpaquePointer?, a0: Float): Int = method(self, 28).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIVisual_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual_30(self: COpaquePointer?, a0: Float): Int = method(self, 30).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIVisual_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual_32(self: COpaquePointer?, a0: Long): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIVisual_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual_34(self: COpaquePointer?, a0: Long): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIVisual_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual_36(self: COpaquePointer?, a0: Long): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIVisual_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual_38(self: COpaquePointer?, a0: Long): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIVisual2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual2_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIVisual2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual2_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIVisual3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVisual4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisual4_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class Visual(ptr: COpaquePointer) : Inspectable(ptr) {
    var anchorPoint: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVisual_6(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIVisual_7(ptr, byValue(s0, 8L)))
        }
    var backfaceVisibility: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVisual_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVisual_9(ptr, value))
        }
    var borderMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVisual_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVisual_11(ptr, value))
        }
    var centerPoint: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVisual_12(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIVisual_13(ptr, byValue(s0, 12L)))
        }
    var clip: windows.ui.composition.CompositionClip?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisual_14(ptr, out.ptr))
        out.value?.let { windows.ui.composition.CompositionClip(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVisual_15(ptr, value?.ptr))
        }
    var compositeMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVisual_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVisual_17(ptr, value))
        }
    var isVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVisual_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVisual_19(ptr, (if (value) 1 else 0).toUByte()))
        }
    var offset: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVisual_20(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIVisual_21(ptr, byValue(s0, 12L)))
        }
    var opacity: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIVisual_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVisual_23(ptr, value))
        }
    var orientation: windows.foundation.numerics.Quaternion
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVisual_24(ptr, out))
        windows.foundation.numerics.Quaternion.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIVisual_25(ptr, byValue(s0, 16L)))
        }
    val parent: windows.ui.composition.ContainerVisual? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisual_26(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ContainerVisual(it) }
    }
    var rotationAngle: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIVisual_27(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVisual_28(ptr, value))
        }
    var rotationAngleInDegrees: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIVisual_29(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVisual_30(ptr, value))
        }
    var rotationAxis: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVisual_31(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIVisual_32(ptr, byValue(s0, 12L)))
        }
    var scale: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVisual_33(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIVisual_34(ptr, byValue(s0, 12L)))
        }
    var size: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVisual_35(ptr, out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIVisual_36(ptr, byValue(s0, 8L)))
        }
    var transformMatrix: windows.foundation.numerics.Matrix4x4
        get() = memScoped {
        val out = allocArray<LongVar>(8)
        checkHresult(abiIVisual_37(ptr, out))
        windows.foundation.numerics.Matrix4x4.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(8)
            value.write(s0)
            checkHresult(abiIVisual_38(ptr, byValue(s0, 64L)))
        }
    var parentForTransform: windows.ui.composition.Visual?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisual2_6(query(this@Visual.ptr, guidOf(0x3052b611u, 0x56c3u, 0x4c3eu, 0x8bf3f6e1ad473f06uL)), out.ptr))
        out.value?.let { windows.ui.composition.Visual(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVisual2_7(query(this@Visual.ptr, guidOf(0x3052b611u, 0x56c3u, 0x4c3eu, 0x8bf3f6e1ad473f06uL)), value?.ptr))
        }
    var relativeOffsetAdjustment: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVisual2_8(query(this@Visual.ptr, guidOf(0x3052b611u, 0x56c3u, 0x4c3eu, 0x8bf3f6e1ad473f06uL)), out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIVisual2_9(query(this@Visual.ptr, guidOf(0x3052b611u, 0x56c3u, 0x4c3eu, 0x8bf3f6e1ad473f06uL)), byValue(s0, 12L)))
        }
    var relativeSizeAdjustment: windows.foundation.numerics.Vector2
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVisual2_10(query(this@Visual.ptr, guidOf(0x3052b611u, 0x56c3u, 0x4c3eu, 0x8bf3f6e1ad473f06uL)), out))
        windows.foundation.numerics.Vector2.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIVisual2_11(query(this@Visual.ptr, guidOf(0x3052b611u, 0x56c3u, 0x4c3eu, 0x8bf3f6e1ad473f06uL)), byValue(s0, 8L)))
        }
    var isHitTestVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVisual3_6(query(this@Visual.ptr, guidOf(0x30be580du, 0xf4b6u, 0x4ab7u, 0x80dd3738cbac9f2cuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVisual3_7(query(this@Visual.ptr, guidOf(0x30be580du, 0xf4b6u, 0x4ab7u, 0x80dd3738cbac9f2cuL)), (if (value) 1 else 0).toUByte()))
        }
    var isPixelSnappingEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVisual4_6(query(this@Visual.ptr, guidOf(0x9476bf11u, 0xe24bu, 0x5bf9u, 0x9ebe6274109b2711uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVisual4_7(query(this@Visual.ptr, guidOf(0x9476bf11u, 0xe24bu, 0x5bf9u, 0x9ebe6274109b2711uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x117e202du, 0xa859u, 0x4c89u, 0x873bc2aa566788e3uL)
    }
}

private fun abiIVisualCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVisualCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualCollection_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVisualCollection_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualCollection_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_Visual: CValue<GUID> get() = guidOf(0xeca15496u, 0xdcaau, 0x5095u, 0xa898f8602a40e10auL)

class IIterator_Visual(ptr: COpaquePointer) : ComIterator<windows.ui.composition.Visual?>(ptr) {
    override val current: windows.ui.composition.Visual? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_20679(ptr, out.ptr))
        out.value?.let { windows.ui.composition.Visual(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_20680(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_20681(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeca15496u, 0xdcaau, 0x5095u, 0xa898f8602a40e10auL)
    }
}

class VisualCollection(ptr: COpaquePointer) : ComIterable<windows.ui.composition.Visual?>(ptr) {
    val count: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVisualCollection_6(ptr, out.ptr))
        out.value
    }
    fun insertAbove(newChild: windows.ui.composition.Visual?, sibling: windows.ui.composition.Visual?): Unit = memScoped {
        checkHresult(abiIVisualCollection_7(ptr, newChild?.ptr, sibling?.ptr))
        Unit
    }
    fun insertAtBottom(newChild: windows.ui.composition.Visual?): Unit = memScoped {
        checkHresult(abiIVisualCollection_8(ptr, newChild?.ptr))
        Unit
    }
    fun insertAtTop(newChild: windows.ui.composition.Visual?): Unit = memScoped {
        checkHresult(abiIVisualCollection_9(ptr, newChild?.ptr))
        Unit
    }
    fun insertBelow(newChild: windows.ui.composition.Visual?, sibling: windows.ui.composition.Visual?): Unit = memScoped {
        checkHresult(abiIVisualCollection_10(ptr, newChild?.ptr, sibling?.ptr))
        Unit
    }
    fun remove(child: windows.ui.composition.Visual?): Unit = memScoped {
        checkHresult(abiIVisualCollection_11(ptr, child?.ptr))
        Unit
    }
    fun removeAll(): Unit = memScoped {
        checkHresult(abiIVisualCollection_12(ptr))
        Unit
    }
    override fun first(): windows.ui.composition.IIterator_Visual? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_20682(query(this@VisualCollection.ptr, guidOf(0x4eed7dceu, 0xe4acu, 0x5891u, 0x9b52799d70df47feuL)), out.ptr))
        out.value?.let { windows.ui.composition.IIterator_Visual(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b745505u, 0xfd3eu, 0x4a98u, 0x84a8e949468c6bcbuL)
    }
}

private fun abiIVisualUnorderedCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualUnorderedCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualUnorderedCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualUnorderedCollection_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class VisualUnorderedCollection(ptr: COpaquePointer) : ComIterable<windows.ui.composition.Visual?>(ptr) {
    val count: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVisualUnorderedCollection_6(ptr, out.ptr))
        out.value
    }
    fun add(newVisual: windows.ui.composition.Visual?): Unit = memScoped {
        checkHresult(abiIVisualUnorderedCollection_7(ptr, newVisual?.ptr))
        Unit
    }
    fun remove(visual: windows.ui.composition.Visual?): Unit = memScoped {
        checkHresult(abiIVisualUnorderedCollection_8(ptr, visual?.ptr))
        Unit
    }
    fun removeAll(): Unit = memScoped {
        checkHresult(abiIVisualUnorderedCollection_9(ptr))
        Unit
    }
    override fun first(): windows.ui.composition.IIterator_Visual? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_20682(query(this@VisualUnorderedCollection.ptr, guidOf(0x4eed7dceu, 0xe4acu, 0x5891u, 0x9b52799d70df47feuL)), out.ptr))
        out.value?.let { windows.ui.composition.IIterator_Visual(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x338faa70u, 0x54c8u, 0x40a7u, 0x8029c9ceeb0aa250uL)
    }
}

