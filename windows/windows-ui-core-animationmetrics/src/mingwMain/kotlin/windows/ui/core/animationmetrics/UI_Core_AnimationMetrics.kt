@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.core.animationmetrics

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IVectorView_IPropertyAnimation: CValue<GUID> get() = guidOf(0x3a6ed95du, 0x6a50u, 0x5eadu, 0xa4c609f8babc632cuL)

private fun abiIVectorView_1_6_21762(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_21763(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IPropertyAnimation(ptr: COpaquePointer) : ComVector<windows.ui.core.animationmetrics.IPropertyAnimation?>(ptr) {
    override operator fun get(index: UInt): windows.ui.core.animationmetrics.IPropertyAnimation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_21762(ptr, index, out.ptr))
        out.value?.let { windows.ui.core.animationmetrics.IPropertyAnimation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_21763(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a6ed95du, 0x6a50u, 0x5eadu, 0xa4c609f8babc632cuL)
    }
}

private fun abiIAnimationDescription_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnimationDescription_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnimationDescription_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnimationDescription_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnimationDescription_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnimationDescriptionFactory_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class AnimationDescription(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(effect: Int, target: Int) : this(newAnimationDescription0(effect, target))
    val animations: windows.ui.core.animationmetrics.IVectorView_IPropertyAnimation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAnimationDescription_6(ptr, out.ptr))
        out.value?.let { windows.ui.core.animationmetrics.IVectorView_IPropertyAnimation(it) }
    }
    val staggerDelay: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAnimationDescription_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val staggerDelayFactor: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIAnimationDescription_8(ptr, out.ptr))
        out.value
    }
    val delayLimit: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAnimationDescription_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val zOrder: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAnimationDescription_10(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d11a549u, 0xbe3du, 0x41deu, 0xb08105c149962f9buL)
    }
}

private fun newAnimationDescription0(effect: Int, target: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAnimationDescriptionFactory_6(factory("Windows.UI.Core.AnimationMetrics.AnimationDescription", guidOf(0xc6e27abeu, 0xc1fbu, 0x48b5u, 0x9271ecc70ac86ef0uL)), effect, target, out.ptr))
    out.value!!
}

object AnimationEffect {
    const val Expand: Int = 0
    const val Collapse: Int = 1
    const val Reposition: Int = 2
    const val FadeIn: Int = 3
    const val FadeOut: Int = 4
    const val AddToList: Int = 5
    const val DeleteFromList: Int = 6
    const val AddToGrid: Int = 7
    const val DeleteFromGrid: Int = 8
    const val AddToSearchGrid: Int = 9
    const val DeleteFromSearchGrid: Int = 10
    const val AddToSearchList: Int = 11
    const val DeleteFromSearchList: Int = 12
    const val ShowEdgeUI: Int = 13
    const val ShowPanel: Int = 14
    const val HideEdgeUI: Int = 15
    const val HidePanel: Int = 16
    const val ShowPopup: Int = 17
    const val HidePopup: Int = 18
    const val PointerDown: Int = 19
    const val PointerUp: Int = 20
    const val DragSourceStart: Int = 21
    const val DragSourceEnd: Int = 22
    const val TransitionContent: Int = 23
    const val Reveal: Int = 24
    const val Hide: Int = 25
    const val DragBetweenEnter: Int = 26
    const val DragBetweenLeave: Int = 27
    const val SwipeSelect: Int = 28
    const val SwipeDeselect: Int = 29
    const val SwipeReveal: Int = 30
    const val EnterPage: Int = 31
    const val TransitionPage: Int = 32
    const val CrossFade: Int = 33
    const val Peek: Int = 34
    const val UpdateBadge: Int = 35
}

object AnimationEffectTarget {
    const val Primary: Int = 0
    const val Added: Int = 1
    const val Affected: Int = 2
    const val Background: Int = 3
    const val Content: Int = 4
    const val Deleted: Int = 5
    const val Deselected: Int = 6
    const val DragSource: Int = 7
    const val Hidden: Int = 8
    const val Incoming: Int = 9
    const val Outgoing: Int = 10
    const val Outline: Int = 11
    const val Remaining: Int = 12
    const val Revealed: Int = 13
    const val RowIn: Int = 14
    const val RowOut: Int = 15
    const val Selected: Int = 16
    const val Selection: Int = 17
    const val Shown: Int = 18
    const val Tapped: Int = 19
}

private fun abiIPropertyAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyAnimation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPropertyAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPropertyAnimation_6(ptr, out.ptr))
        out.value
    }
    val delay: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val control1: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_9(ptr, out))
        windows.foundation.Point.read(out)
    }
    val control2: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_10(ptr, out))
        windows.foundation.Point.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a01b4dau, 0x4d8cu, 0x411eu, 0xb6151ade683a9903uL)
    }
}

val IID_IReference_Single: CValue<GUID> get() = guidOf(0x719cc2bau, 0x3e76u, 0x5defu, 0x9f1a38d85a145ea8uL)

private fun abiIReference_1_6_21775(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Single(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIReference_1_6_21775(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x719cc2bau, 0x3e76u, 0x5defu, 0x9f1a38d85a145ea8uL)
    }
}

private fun abiIOpacityAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOpacityAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class OpacityAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    val initialOpacity: windows.ui.core.animationmetrics.IReference_Single? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIOpacityAnimation_6(ptr, out.ptr))
        out.value?.let { windows.ui.core.animationmetrics.IReference_Single(it) }
    }
    val finalOpacity: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIOpacityAnimation_7(ptr, out.ptr))
        out.value
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPropertyAnimation_6(query(this@OpacityAnimation.ptr, guidOf(0x3a01b4dau, 0x4d8cu, 0x411eu, 0xb6151ade683a9903uL)), out.ptr))
        out.value
    }
    val delay: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_7(query(this@OpacityAnimation.ptr, guidOf(0x3a01b4dau, 0x4d8cu, 0x411eu, 0xb6151ade683a9903uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_8(query(this@OpacityAnimation.ptr, guidOf(0x3a01b4dau, 0x4d8cu, 0x411eu, 0xb6151ade683a9903uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    val control1: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_9(query(this@OpacityAnimation.ptr, guidOf(0x3a01b4dau, 0x4d8cu, 0x411eu, 0xb6151ade683a9903uL)), out))
        windows.foundation.Point.read(out)
    }
    val control2: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_10(query(this@OpacityAnimation.ptr, guidOf(0x3a01b4dau, 0x4d8cu, 0x411eu, 0xb6151ade683a9903uL)), out))
        windows.foundation.Point.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x803aabe5u, 0xee7eu, 0x455fu, 0x84e92506afb8d2b4uL)
    }
}

class PropertyAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPropertyAnimation_6(ptr, out.ptr))
        out.value
    }
    val delay: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val control1: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_9(ptr, out))
        windows.foundation.Point.read(out)
    }
    val control2: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_10(ptr, out))
        windows.foundation.Point.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a01b4dau, 0x4d8cu, 0x411eu, 0xb6151ade683a9903uL)
    }
}

object PropertyAnimationType {
    const val Scale: Int = 0
    const val Translation: Int = 1
    const val Opacity: Int = 2
}

private fun abiIScaleAnimation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScaleAnimation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScaleAnimation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScaleAnimation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScaleAnimation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ScaleAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    val initialScaleX: windows.ui.core.animationmetrics.IReference_Single? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScaleAnimation_6(ptr, out.ptr))
        out.value?.let { windows.ui.core.animationmetrics.IReference_Single(it) }
    }
    val initialScaleY: windows.ui.core.animationmetrics.IReference_Single? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScaleAnimation_7(ptr, out.ptr))
        out.value?.let { windows.ui.core.animationmetrics.IReference_Single(it) }
    }
    val finalScaleX: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIScaleAnimation_8(ptr, out.ptr))
        out.value
    }
    val finalScaleY: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIScaleAnimation_9(ptr, out.ptr))
        out.value
    }
    val normalizedOrigin: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIScaleAnimation_10(ptr, out))
        windows.foundation.Point.read(out)
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPropertyAnimation_6(query(this@ScaleAnimation.ptr, guidOf(0x3a01b4dau, 0x4d8cu, 0x411eu, 0xb6151ade683a9903uL)), out.ptr))
        out.value
    }
    val delay: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_7(query(this@ScaleAnimation.ptr, guidOf(0x3a01b4dau, 0x4d8cu, 0x411eu, 0xb6151ade683a9903uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_8(query(this@ScaleAnimation.ptr, guidOf(0x3a01b4dau, 0x4d8cu, 0x411eu, 0xb6151ade683a9903uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    val control1: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_9(query(this@ScaleAnimation.ptr, guidOf(0x3a01b4dau, 0x4d8cu, 0x411eu, 0xb6151ade683a9903uL)), out))
        windows.foundation.Point.read(out)
    }
    val control2: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_10(query(this@ScaleAnimation.ptr, guidOf(0x3a01b4dau, 0x4d8cu, 0x411eu, 0xb6151ade683a9903uL)), out))
        windows.foundation.Point.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23552c7u, 0x71abu, 0x428cu, 0x9c9fd31780964995uL)
    }
}

class TranslationAnimation(ptr: COpaquePointer) : Inspectable(ptr) {
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPropertyAnimation_6(ptr, out.ptr))
        out.value
    }
    val delay: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val control1: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_9(ptr, out))
        windows.foundation.Point.read(out)
    }
    val control2: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPropertyAnimation_10(ptr, out))
        windows.foundation.Point.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a01b4dau, 0x4d8cu, 0x411eu, 0xb6151ade683a9903uL)
    }
}

