@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.directcomposition

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(11)

const val COMPOSITIONOBJECT_READ: Int = 1

const val COMPOSITIONOBJECT_WRITE: Int = 2

const val DCOMPOSITION_MAX_WAITFORCOMPOSITORCLOCK_OBJECTS: UInt = 0x20u

const val COMPOSITION_STATS_MAX_TARGETS: UInt = 0x100u

fun DCompositionCreateDevice(dxgiDevice: CPointer<*>?, iid: CPointer<*>?, dcompositionDevice: CPointer<*>?): Int = proc(procs, 0, "dcomp.dll", "DCompositionCreateDevice").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(dxgiDevice), address(iid), address(dcompositionDevice))

fun DCompositionCreateDevice(dxgiDevice: CValuesRef<*>?, iid: CValuesRef<*>?, dcompositionDevice: CValuesRef<*>?): Int = memScoped { DCompositionCreateDevice(dxgiDevice?.getPointer(this), iid?.getPointer(this), dcompositionDevice?.getPointer(this)) }

fun DCompositionCreateDevice2(renderingDevice: CPointer<*>?, iid: CPointer<*>?, dcompositionDevice: CPointer<*>?): Int = proc(procs, 1, "dcomp.dll", "DCompositionCreateDevice2").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(renderingDevice), address(iid), address(dcompositionDevice))

fun DCompositionCreateDevice2(renderingDevice: CValuesRef<*>?, iid: CValuesRef<*>?, dcompositionDevice: CValuesRef<*>?): Int = memScoped { DCompositionCreateDevice2(renderingDevice?.getPointer(this), iid?.getPointer(this), dcompositionDevice?.getPointer(this)) }

fun DCompositionCreateDevice3(renderingDevice: CPointer<*>?, iid: CPointer<*>?, dcompositionDevice: CPointer<*>?): Int = proc(procs, 2, "dcomp.dll", "DCompositionCreateDevice3").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(renderingDevice), address(iid), address(dcompositionDevice))

fun DCompositionCreateDevice3(renderingDevice: CValuesRef<*>?, iid: CValuesRef<*>?, dcompositionDevice: CValuesRef<*>?): Int = memScoped { DCompositionCreateDevice3(renderingDevice?.getPointer(this), iid?.getPointer(this), dcompositionDevice?.getPointer(this)) }

fun DCompositionCreateSurfaceHandle(desiredAccess: UInt, securityAttributes: CPointer<*>?, surfaceHandle: CPointer<*>?): Int = proc(procs, 3, "dcomp.dll", "DCompositionCreateSurfaceHandle").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(desiredAccess.toInt(), address(securityAttributes), address(surfaceHandle))

fun DCompositionCreateSurfaceHandle(desiredAccess: UInt, securityAttributes: CValuesRef<*>?, surfaceHandle: CValuesRef<*>?): Int = memScoped { DCompositionCreateSurfaceHandle(desiredAccess, securityAttributes?.getPointer(this), surfaceHandle?.getPointer(this)) }

fun DCompositionAttachMouseWheelToHwnd(visual: CPointer<*>?, hwnd: CPointer<*>?, enable: Int): Int = proc(procs, 4, "dcomp.dll", "DCompositionAttachMouseWheelToHwnd").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(visual), address(hwnd), enable)

fun DCompositionAttachMouseWheelToHwnd(visual: CValuesRef<*>?, hwnd: CValuesRef<*>?, enable: Int): Int = memScoped { DCompositionAttachMouseWheelToHwnd(visual?.getPointer(this), hwnd?.getPointer(this), enable) }

fun DCompositionAttachMouseDragToHwnd(visual: CPointer<*>?, hwnd: CPointer<*>?, enable: Int): Int = proc(procs, 5, "dcomp.dll", "DCompositionAttachMouseDragToHwnd").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(visual), address(hwnd), enable)

fun DCompositionAttachMouseDragToHwnd(visual: CValuesRef<*>?, hwnd: CValuesRef<*>?, enable: Int): Int = memScoped { DCompositionAttachMouseDragToHwnd(visual?.getPointer(this), hwnd?.getPointer(this), enable) }

fun DCompositionGetFrameId(frameIdType: Int, frameId: CPointer<*>?): Int = proc(procs, 6, "dcomp.dll", "DCompositionGetFrameId").toCPointer<CFunction<(Int, Long) -> Int>>()!!(frameIdType, address(frameId))

fun DCompositionGetFrameId(frameIdType: Int, frameId: CValuesRef<*>?): Int = memScoped { DCompositionGetFrameId(frameIdType, frameId?.getPointer(this)) }

fun DCompositionGetStatistics(frameId: ULong, frameStats: CPointer<*>?, targetIdCount: UInt, targetIds: CPointer<*>?, actualTargetIdCount: CPointer<*>?): Int = proc(procs, 7, "dcomp.dll", "DCompositionGetStatistics").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(frameId.toLong(), address(frameStats), targetIdCount.toInt(), address(targetIds), address(actualTargetIdCount))

fun DCompositionGetStatistics(frameId: ULong, frameStats: CValuesRef<*>?, targetIdCount: UInt, targetIds: CValuesRef<*>?, actualTargetIdCount: CValuesRef<*>?): Int = memScoped { DCompositionGetStatistics(frameId, frameStats?.getPointer(this), targetIdCount, targetIds?.getPointer(this), actualTargetIdCount?.getPointer(this)) }

fun DCompositionGetTargetStatistics(frameId: ULong, targetId: CPointer<*>?, targetStats: CPointer<*>?): Int = proc(procs, 8, "dcomp.dll", "DCompositionGetTargetStatistics").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(frameId.toLong(), address(targetId), address(targetStats))

fun DCompositionGetTargetStatistics(frameId: ULong, targetId: CValuesRef<*>?, targetStats: CValuesRef<*>?): Int = memScoped { DCompositionGetTargetStatistics(frameId, targetId?.getPointer(this), targetStats?.getPointer(this)) }

fun DCompositionBoostCompositorClock(enable: Int): Int = proc(procs, 9, "dcomp.dll", "DCompositionBoostCompositorClock").toCPointer<CFunction<(Int) -> Int>>()!!(enable)

fun DCompositionWaitForCompositorClock(count: UInt, handles: CPointer<*>?, timeoutInMs: UInt): UInt = proc(procs, 10, "dcomp.dll", "DCompositionWaitForCompositorClock").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(count.toInt(), address(handles), timeoutInMs.toInt()).toUInt()

fun DCompositionWaitForCompositorClock(count: UInt, handles: CValuesRef<*>?, timeoutInMs: UInt): UInt = memScoped { DCompositionWaitForCompositorClock(count, handles?.getPointer(this), timeoutInMs) }

typealias COMPOSITION_FRAME_ID_TYPE = Int

const val COMPOSITION_FRAME_ID_CREATED: Int = 0

const val COMPOSITION_FRAME_ID_CONFIRMED: Int = 1

const val COMPOSITION_FRAME_ID_COMPLETED: Int = 2

class COMPOSITION_FRAME_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var startTime: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var targetTime: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var framePeriod: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class COMPOSITION_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var presentCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var refreshCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var virtualRefreshCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var time: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class COMPOSITION_TARGET_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val displayAdapterLuid: platform.windows.LUID get() = memberAt(0L)
    val renderAdapterLuid: platform.windows.LUID get() = memberAt(8L)
    var vidPnSourceId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var vidPnTargetId: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var uniqueId: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class COMPOSITION_TARGET_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var outstandingPresents: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var presentTime: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var vblankDuration: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val presentedStats: COMPOSITION_STATS get() = memberAt(24L)
    val completedStats: COMPOSITION_STATS get() = memberAt(48L)
}

typealias DCOMPOSITION_BACKFACE_VISIBILITY = Int

const val DCOMPOSITION_BACKFACE_VISIBILITY_VISIBLE: Int = 0

const val DCOMPOSITION_BACKFACE_VISIBILITY_HIDDEN: Int = 1

const val DCOMPOSITION_BACKFACE_VISIBILITY_INHERIT: Int = -1

typealias DCOMPOSITION_BITMAP_INTERPOLATION_MODE = Int

const val DCOMPOSITION_BITMAP_INTERPOLATION_MODE_NEAREST_NEIGHBOR: Int = 0

const val DCOMPOSITION_BITMAP_INTERPOLATION_MODE_LINEAR: Int = 1

const val DCOMPOSITION_BITMAP_INTERPOLATION_MODE_INHERIT: Int = -1

typealias DCOMPOSITION_BORDER_MODE = Int

const val DCOMPOSITION_BORDER_MODE_SOFT: Int = 0

const val DCOMPOSITION_BORDER_MODE_HARD: Int = 1

const val DCOMPOSITION_BORDER_MODE_INHERIT: Int = -1

typealias DCOMPOSITION_COMPOSITE_MODE = Int

const val DCOMPOSITION_COMPOSITE_MODE_SOURCE_OVER: Int = 0

const val DCOMPOSITION_COMPOSITE_MODE_DESTINATION_INVERT: Int = 1

const val DCOMPOSITION_COMPOSITE_MODE_MIN_BLEND: Int = 2

const val DCOMPOSITION_COMPOSITE_MODE_INHERIT: Int = -1

typealias DCOMPOSITION_DEPTH_MODE = Int

const val DCOMPOSITION_DEPTH_MODE_TREE: Int = 0

const val DCOMPOSITION_DEPTH_MODE_SPATIAL: Int = 1

const val DCOMPOSITION_DEPTH_MODE_SORTED: Int = 3

const val DCOMPOSITION_DEPTH_MODE_INHERIT: Int = -1

class DCOMPOSITION_FRAME_STATISTICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var lastFrameTime: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    val currentCompositionRate: windows.win32.graphics.dxgi.common.DXGI_RATIONAL get() = memberAt(8L)
    var currentTime: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var timeFrequency: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var nextEstimatedFrameTime: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
}

typealias DCOMPOSITION_OPACITY_MODE = Int

const val DCOMPOSITION_OPACITY_MODE_LAYER: Int = 0

const val DCOMPOSITION_OPACITY_MODE_MULTIPLY: Int = 1

const val DCOMPOSITION_OPACITY_MODE_INHERIT: Int = -1

class DCompositionInkTrailPoint(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
    var radius: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

private fun abiIDCompositionAffineTransform2DEffect_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionAffineTransform2DEffect_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionAffineTransform2DEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionAffineTransform2DEffect_7(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIDCompositionAffineTransform2DEffect_8(self: COpaquePointer?, a0: Int, a1: Int, a2: Float): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Float) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiIDCompositionAffineTransform2DEffect_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionAffineTransform2DEffect_10(self: COpaquePointer?, a0: Float): Int = method(self, 10).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

open class IDCompositionAffineTransform2DEffect(ptr: COpaquePointer) : IDCompositionFilterEffect(ptr) {
    fun SetInterpolationMode(interpolationMode: Int): Int = checkHresult(abiIDCompositionAffineTransform2DEffect_4(ptr, interpolationMode))
    fun SetBorderMode(borderMode: Int): Int = checkHresult(abiIDCompositionAffineTransform2DEffect_5(ptr, borderMode))
    fun SetTransformMatrix(transformMatrix: CPointer<*>?): Int = checkHresult(abiIDCompositionAffineTransform2DEffect_6(ptr, transformMatrix))
    fun SetTransformMatrix(transformMatrix: CValuesRef<*>?): Int = memScoped { SetTransformMatrix(transformMatrix?.getPointer(this)) }
    fun SetTransformMatrixElement(row: Int, column: Int, animation: CPointer<*>?): Int = checkHresult(abiIDCompositionAffineTransform2DEffect_7(ptr, row, column, animation))
    fun SetTransformMatrixElement(row: Int, column: Int, animation: CValuesRef<*>?): Int = memScoped { SetTransformMatrixElement(row, column, animation?.getPointer(this)) }
    fun SetTransformMatrixElement_8(row: Int, column: Int, value0: Float): Int = checkHresult(abiIDCompositionAffineTransform2DEffect_8(ptr, row, column, value0))
    fun SetSharpness(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionAffineTransform2DEffect_9(ptr, animation))
    fun SetSharpness(animation: CValuesRef<*>?): Int = memScoped { SetSharpness(animation?.getPointer(this)) }
    fun SetSharpness_10(sharpness: Float): Int = checkHresult(abiIDCompositionAffineTransform2DEffect_10(ptr, sharpness))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb74b9e8u, 0xcdd6u, 0x492fu, 0xbbbc5ed32157026duL)
    }
}

interface IDCompositionAffineTransform2DEffectImpl : IDCompositionFilterEffectImpl {
    fun SetInterpolationMode(interpolationMode: Int): Int
    fun SetBorderMode(borderMode: Int): Int
    fun SetTransformMatrix(transformMatrix: COpaquePointer?): Int
    fun SetTransformMatrixElement(row: Int, column: Int, animation: COpaquePointer?): Int
    fun SetTransformMatrixElement_8(row: Int, column: Int, value0: Float): Int
    fun SetSharpness(animation: COpaquePointer?): Int
    fun SetSharpness_10(sharpness: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb74b9e8u, 0xcdd6u, 0x492fu, 0xbbbc5ed32157026duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb74b9e8u, 0xcdd6u, 0x492fu, 0xbbbc5ed32157026duL), guidOf(0x30c421d5u, 0x8cb2u, 0x4e9fu, 0xb13337be270d4ac2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDCompositionAffineTransform2DEffectImpl).SetInput(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionAffineTransform2DEffectImpl).SetInterpolationMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionAffineTransform2DEffectImpl).SetBorderMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionAffineTransform2DEffectImpl).SetTransformMatrix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionAffineTransform2DEffectImpl).SetTransformMatrixElement(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Float -> implemented(self) { (it as IDCompositionAffineTransform2DEffectImpl).SetTransformMatrixElement_8(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionAffineTransform2DEffectImpl).SetSharpness(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionAffineTransform2DEffectImpl).SetSharpness_10(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionAnimation_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDCompositionAnimation_4(self: COpaquePointer?, a0: Long): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionAnimation_5(self: COpaquePointer?, a0: Double, a1: Float, a2: Float, a3: Float, a4: Float): Int = method(self, 5).toCPointer<CFunction<(Long, Double, Float, Float, Float, Float) -> Int>>()!!(address(self), a0, a1, a2, a3, a4)

private fun abiIDCompositionAnimation_6(self: COpaquePointer?, a0: Double, a1: Float, a2: Float, a3: Float, a4: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Double, Float, Float, Float, Float) -> Int>>()!!(address(self), a0, a1, a2, a3, a4)

private fun abiIDCompositionAnimation_7(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiIDCompositionAnimation_8(self: COpaquePointer?, a0: Double, a1: Float): Int = method(self, 8).toCPointer<CFunction<(Long, Double, Float) -> Int>>()!!(address(self), a0, a1)

open class IDCompositionAnimation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Reset(): Int = checkHresult(abiIDCompositionAnimation_3(ptr))
    fun SetAbsoluteBeginTime(beginTime: Long): Int = checkHresult(abiIDCompositionAnimation_4(ptr, beginTime))
    fun AddCubic(beginOffset: Double, constantCoefficient: Float, linearCoefficient: Float, quadraticCoefficient: Float, cubicCoefficient: Float): Int = checkHresult(abiIDCompositionAnimation_5(ptr, beginOffset, constantCoefficient, linearCoefficient, quadraticCoefficient, cubicCoefficient))
    fun AddSinusoidal(beginOffset: Double, bias: Float, amplitude: Float, frequency: Float, phase: Float): Int = checkHresult(abiIDCompositionAnimation_6(ptr, beginOffset, bias, amplitude, frequency, phase))
    fun AddRepeat(beginOffset: Double, durationToRepeat: Double): Int = checkHresult(abiIDCompositionAnimation_7(ptr, beginOffset, durationToRepeat))
    fun End(endOffset: Double, endValue: Float): Int = checkHresult(abiIDCompositionAnimation_8(ptr, endOffset, endValue))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcbfd91d9u, 0x51b2u, 0x45e4u, 0xb3ded19ccfb863c5uL)
    }
}

interface IDCompositionAnimationImpl {
    fun Reset(): Int
    fun SetAbsoluteBeginTime(beginTime: Long): Int
    fun AddCubic(beginOffset: Double, constantCoefficient: Float, linearCoefficient: Float, quadraticCoefficient: Float, cubicCoefficient: Float): Int
    fun AddSinusoidal(beginOffset: Double, bias: Float, amplitude: Float, frequency: Float, phase: Float): Int
    fun AddRepeat(beginOffset: Double, durationToRepeat: Double): Int
    fun End(endOffset: Double, endValue: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcbfd91d9u, 0x51b2u, 0x45e4u, 0xb3ded19ccfb863c5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcbfd91d9u, 0x51b2u, 0x45e4u, 0xb3ded19ccfb863c5uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionAnimationImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IDCompositionAnimationImpl).SetAbsoluteBeginTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Float, a2: Float, a3: Float, a4: Float -> implemented(self) { (it as IDCompositionAnimationImpl).AddCubic(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Float, a2: Float, a3: Float, a4: Float -> implemented(self) { (it as IDCompositionAnimationImpl).AddSinusoidal(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double -> implemented(self) { (it as IDCompositionAnimationImpl).AddRepeat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Float -> implemented(self) { (it as IDCompositionAnimationImpl).End(a0, a1) } },
            ))
        }
    }
}

private fun abiIDCompositionArithmeticCompositeEffect_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionArithmeticCompositeEffect_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionArithmeticCompositeEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionArithmeticCompositeEffect_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionArithmeticCompositeEffect_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionArithmeticCompositeEffect_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionArithmeticCompositeEffect_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionArithmeticCompositeEffect_11(self: COpaquePointer?, a0: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionArithmeticCompositeEffect_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionArithmeticCompositeEffect_13(self: COpaquePointer?, a0: Float): Int = method(self, 13).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

open class IDCompositionArithmeticCompositeEffect(ptr: COpaquePointer) : IDCompositionFilterEffect(ptr) {
    fun SetCoefficients(coefficients: CPointer<*>?): Int = checkHresult(abiIDCompositionArithmeticCompositeEffect_4(ptr, coefficients))
    fun SetCoefficients(coefficients: CValuesRef<*>?): Int = memScoped { SetCoefficients(coefficients?.getPointer(this)) }
    fun SetClampOutput(clampoutput: Int): Int = checkHresult(abiIDCompositionArithmeticCompositeEffect_5(ptr, clampoutput))
    fun SetCoefficient1(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionArithmeticCompositeEffect_6(ptr, animation))
    fun SetCoefficient1(animation: CValuesRef<*>?): Int = memScoped { SetCoefficient1(animation?.getPointer(this)) }
    fun SetCoefficient1_7(Coeffcient1: Float): Int = checkHresult(abiIDCompositionArithmeticCompositeEffect_7(ptr, Coeffcient1))
    fun SetCoefficient2(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionArithmeticCompositeEffect_8(ptr, animation))
    fun SetCoefficient2(animation: CValuesRef<*>?): Int = memScoped { SetCoefficient2(animation?.getPointer(this)) }
    fun SetCoefficient2_9(Coefficient2: Float): Int = checkHresult(abiIDCompositionArithmeticCompositeEffect_9(ptr, Coefficient2))
    fun SetCoefficient3(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionArithmeticCompositeEffect_10(ptr, animation))
    fun SetCoefficient3(animation: CValuesRef<*>?): Int = memScoped { SetCoefficient3(animation?.getPointer(this)) }
    fun SetCoefficient3_11(Coefficient3: Float): Int = checkHresult(abiIDCompositionArithmeticCompositeEffect_11(ptr, Coefficient3))
    fun SetCoefficient4(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionArithmeticCompositeEffect_12(ptr, animation))
    fun SetCoefficient4(animation: CValuesRef<*>?): Int = memScoped { SetCoefficient4(animation?.getPointer(this)) }
    fun SetCoefficient4_13(Coefficient4: Float): Int = checkHresult(abiIDCompositionArithmeticCompositeEffect_13(ptr, Coefficient4))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b67dfa8u, 0xe3ddu, 0x4e61u, 0xb64046c2f3d739dcuL)
    }
}

interface IDCompositionArithmeticCompositeEffectImpl : IDCompositionFilterEffectImpl {
    fun SetCoefficients(coefficients: COpaquePointer?): Int
    fun SetClampOutput(clampoutput: Int): Int
    fun SetCoefficient1(animation: COpaquePointer?): Int
    fun SetCoefficient1_7(Coeffcient1: Float): Int
    fun SetCoefficient2(animation: COpaquePointer?): Int
    fun SetCoefficient2_9(Coefficient2: Float): Int
    fun SetCoefficient3(animation: COpaquePointer?): Int
    fun SetCoefficient3_11(Coefficient3: Float): Int
    fun SetCoefficient4(animation: COpaquePointer?): Int
    fun SetCoefficient4_13(Coefficient4: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b67dfa8u, 0xe3ddu, 0x4e61u, 0xb64046c2f3d739dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3b67dfa8u, 0xe3ddu, 0x4e61u, 0xb64046c2f3d739dcuL), guidOf(0x30c421d5u, 0x8cb2u, 0x4e9fu, 0xb13337be270d4ac2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDCompositionArithmeticCompositeEffectImpl).SetInput(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionArithmeticCompositeEffectImpl).SetCoefficients(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionArithmeticCompositeEffectImpl).SetClampOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionArithmeticCompositeEffectImpl).SetCoefficient1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionArithmeticCompositeEffectImpl).SetCoefficient1_7(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionArithmeticCompositeEffectImpl).SetCoefficient2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionArithmeticCompositeEffectImpl).SetCoefficient2_9(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionArithmeticCompositeEffectImpl).SetCoefficient3(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionArithmeticCompositeEffectImpl).SetCoefficient3_11(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionArithmeticCompositeEffectImpl).SetCoefficient4(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionArithmeticCompositeEffectImpl).SetCoefficient4_13(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionBlendEffect_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDCompositionBlendEffect(ptr: COpaquePointer) : IDCompositionFilterEffect(ptr) {
    fun SetMode(mode: Int): Int = checkHresult(abiIDCompositionBlendEffect_4(ptr, mode))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33ecdc0au, 0x578au, 0x4a11u, 0x9c140cb90517f9c5uL)
    }
}

interface IDCompositionBlendEffectImpl : IDCompositionFilterEffectImpl {
    fun SetMode(mode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33ecdc0au, 0x578au, 0x4a11u, 0x9c140cb90517f9c5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x33ecdc0au, 0x578au, 0x4a11u, 0x9c140cb90517f9c5uL), guidOf(0x30c421d5u, 0x8cb2u, 0x4e9fu, 0xb13337be270d4ac2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDCompositionBlendEffectImpl).SetInput(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionBlendEffectImpl).SetMode(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionBrightnessEffect_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionBrightnessEffect_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionBrightnessEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionBrightnessEffect_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionBrightnessEffect_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionBrightnessEffect_9(self: COpaquePointer?, a0: Float): Int = method(self, 9).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionBrightnessEffect_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionBrightnessEffect_11(self: COpaquePointer?, a0: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionBrightnessEffect_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionBrightnessEffect_13(self: COpaquePointer?, a0: Float): Int = method(self, 13).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

open class IDCompositionBrightnessEffect(ptr: COpaquePointer) : IDCompositionFilterEffect(ptr) {
    fun SetWhitePoint(whitePoint: CPointer<*>?): Int = checkHresult(abiIDCompositionBrightnessEffect_4(ptr, whitePoint))
    fun SetWhitePoint(whitePoint: CValuesRef<*>?): Int = memScoped { SetWhitePoint(whitePoint?.getPointer(this)) }
    fun SetBlackPoint(blackPoint: CPointer<*>?): Int = checkHresult(abiIDCompositionBrightnessEffect_5(ptr, blackPoint))
    fun SetBlackPoint(blackPoint: CValuesRef<*>?): Int = memScoped { SetBlackPoint(blackPoint?.getPointer(this)) }
    fun SetWhitePointX(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionBrightnessEffect_6(ptr, animation))
    fun SetWhitePointX(animation: CValuesRef<*>?): Int = memScoped { SetWhitePointX(animation?.getPointer(this)) }
    fun SetWhitePointX_7(whitePointX: Float): Int = checkHresult(abiIDCompositionBrightnessEffect_7(ptr, whitePointX))
    fun SetWhitePointY(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionBrightnessEffect_8(ptr, animation))
    fun SetWhitePointY(animation: CValuesRef<*>?): Int = memScoped { SetWhitePointY(animation?.getPointer(this)) }
    fun SetWhitePointY_9(whitePointY: Float): Int = checkHresult(abiIDCompositionBrightnessEffect_9(ptr, whitePointY))
    fun SetBlackPointX(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionBrightnessEffect_10(ptr, animation))
    fun SetBlackPointX(animation: CValuesRef<*>?): Int = memScoped { SetBlackPointX(animation?.getPointer(this)) }
    fun SetBlackPointX_11(blackPointX: Float): Int = checkHresult(abiIDCompositionBrightnessEffect_11(ptr, blackPointX))
    fun SetBlackPointY(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionBrightnessEffect_12(ptr, animation))
    fun SetBlackPointY(animation: CValuesRef<*>?): Int = memScoped { SetBlackPointY(animation?.getPointer(this)) }
    fun SetBlackPointY_13(blackPointY: Float): Int = checkHresult(abiIDCompositionBrightnessEffect_13(ptr, blackPointY))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6027496eu, 0xcb3au, 0x49abu, 0x934fd798da4f7da6uL)
    }
}

interface IDCompositionBrightnessEffectImpl : IDCompositionFilterEffectImpl {
    fun SetWhitePoint(whitePoint: COpaquePointer?): Int
    fun SetBlackPoint(blackPoint: COpaquePointer?): Int
    fun SetWhitePointX(animation: COpaquePointer?): Int
    fun SetWhitePointX_7(whitePointX: Float): Int
    fun SetWhitePointY(animation: COpaquePointer?): Int
    fun SetWhitePointY_9(whitePointY: Float): Int
    fun SetBlackPointX(animation: COpaquePointer?): Int
    fun SetBlackPointX_11(blackPointX: Float): Int
    fun SetBlackPointY(animation: COpaquePointer?): Int
    fun SetBlackPointY_13(blackPointY: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6027496eu, 0xcb3au, 0x49abu, 0x934fd798da4f7da6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6027496eu, 0xcb3au, 0x49abu, 0x934fd798da4f7da6uL), guidOf(0x30c421d5u, 0x8cb2u, 0x4e9fu, 0xb13337be270d4ac2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDCompositionBrightnessEffectImpl).SetInput(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionBrightnessEffectImpl).SetWhitePoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionBrightnessEffectImpl).SetBlackPoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionBrightnessEffectImpl).SetWhitePointX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionBrightnessEffectImpl).SetWhitePointX_7(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionBrightnessEffectImpl).SetWhitePointY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionBrightnessEffectImpl).SetWhitePointY_9(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionBrightnessEffectImpl).SetBlackPointX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionBrightnessEffectImpl).SetBlackPointX_11(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionBrightnessEffectImpl).SetBlackPointY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionBrightnessEffectImpl).SetBlackPointY_13(a0) } },
            ))
        }
    }
}

open class IDCompositionClip(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64ac3703u, 0x9d3fu, 0x45ecu, 0xa1097cac0e7a13a7uL)
    }
}

interface IDCompositionClipImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64ac3703u, 0x9d3fu, 0x45ecu, 0xa1097cac0e7a13a7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x64ac3703u, 0x9d3fu, 0x45ecu, 0xa1097cac0e7a13a7uL)), listOf(
            ))
        }
    }
}

private fun abiIDCompositionColorMatrixEffect_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionColorMatrixEffect_5(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIDCompositionColorMatrixEffect_6(self: COpaquePointer?, a0: Int, a1: Int, a2: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Float) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiIDCompositionColorMatrixEffect_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionColorMatrixEffect_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDCompositionColorMatrixEffect(ptr: COpaquePointer) : IDCompositionFilterEffect(ptr) {
    fun SetMatrix(matrix: CPointer<*>?): Int = checkHresult(abiIDCompositionColorMatrixEffect_4(ptr, matrix))
    fun SetMatrix(matrix: CValuesRef<*>?): Int = memScoped { SetMatrix(matrix?.getPointer(this)) }
    fun SetMatrixElement(row: Int, column: Int, animation: CPointer<*>?): Int = checkHresult(abiIDCompositionColorMatrixEffect_5(ptr, row, column, animation))
    fun SetMatrixElement(row: Int, column: Int, animation: CValuesRef<*>?): Int = memScoped { SetMatrixElement(row, column, animation?.getPointer(this)) }
    fun SetMatrixElement_6(row: Int, column: Int, value0: Float): Int = checkHresult(abiIDCompositionColorMatrixEffect_6(ptr, row, column, value0))
    fun SetAlphaMode(mode: Int): Int = checkHresult(abiIDCompositionColorMatrixEffect_7(ptr, mode))
    fun SetClampOutput(clamp: Int): Int = checkHresult(abiIDCompositionColorMatrixEffect_8(ptr, clamp))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1170a22u, 0x3ce2u, 0x4966u, 0x90d455408bfc84c4uL)
    }
}

interface IDCompositionColorMatrixEffectImpl : IDCompositionFilterEffectImpl {
    fun SetMatrix(matrix: COpaquePointer?): Int
    fun SetMatrixElement(row: Int, column: Int, animation: COpaquePointer?): Int
    fun SetMatrixElement_6(row: Int, column: Int, value0: Float): Int
    fun SetAlphaMode(mode: Int): Int
    fun SetClampOutput(clamp: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1170a22u, 0x3ce2u, 0x4966u, 0x90d455408bfc84c4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc1170a22u, 0x3ce2u, 0x4966u, 0x90d455408bfc84c4uL), guidOf(0x30c421d5u, 0x8cb2u, 0x4e9fu, 0xb13337be270d4ac2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDCompositionColorMatrixEffectImpl).SetInput(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionColorMatrixEffectImpl).SetMatrix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionColorMatrixEffectImpl).SetMatrixElement(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Float -> implemented(self) { (it as IDCompositionColorMatrixEffectImpl).SetMatrixElement_6(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionColorMatrixEffectImpl).SetAlphaMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionColorMatrixEffectImpl).SetClampOutput(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionCompositeEffect_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDCompositionCompositeEffect(ptr: COpaquePointer) : IDCompositionFilterEffect(ptr) {
    fun SetMode(mode: Int): Int = checkHresult(abiIDCompositionCompositeEffect_4(ptr, mode))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x576616c0u, 0xa231u, 0x494du, 0xa38d00fd5ec4db46uL)
    }
}

interface IDCompositionCompositeEffectImpl : IDCompositionFilterEffectImpl {
    fun SetMode(mode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x576616c0u, 0xa231u, 0x494du, 0xa38d00fd5ec4db46uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x576616c0u, 0xa231u, 0x494du, 0xa38d00fd5ec4db46uL), guidOf(0x30c421d5u, 0x8cb2u, 0x4e9fu, 0xb13337be270d4ac2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDCompositionCompositeEffectImpl).SetInput(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionCompositeEffectImpl).SetMode(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionDelegatedInkTrail_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDCompositionDelegatedInkTrail_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIDCompositionDelegatedInkTrail_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDCompositionDelegatedInkTrail_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDCompositionDelegatedInkTrail(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddTrailPoints(inkPoints: CPointer<*>?, inkPointsCount: UInt, generationId: CPointer<*>?): Int = checkHresult(abiIDCompositionDelegatedInkTrail_3(ptr, inkPoints, inkPointsCount, generationId))
    fun AddTrailPoints(inkPoints: CValuesRef<*>?, inkPointsCount: UInt, generationId: CValuesRef<*>?): Int = memScoped { AddTrailPoints(inkPoints?.getPointer(this), inkPointsCount, generationId?.getPointer(this)) }
    fun AddTrailPointsWithPrediction(inkPoints: CPointer<*>?, inkPointsCount: UInt, predictedInkPoints: CPointer<*>?, predictedInkPointsCount: UInt, generationId: CPointer<*>?): Int = checkHresult(abiIDCompositionDelegatedInkTrail_4(ptr, inkPoints, inkPointsCount, predictedInkPoints, predictedInkPointsCount, generationId))
    fun AddTrailPointsWithPrediction(inkPoints: CValuesRef<*>?, inkPointsCount: UInt, predictedInkPoints: CValuesRef<*>?, predictedInkPointsCount: UInt, generationId: CValuesRef<*>?): Int = memScoped { AddTrailPointsWithPrediction(inkPoints?.getPointer(this), inkPointsCount, predictedInkPoints?.getPointer(this), predictedInkPointsCount, generationId?.getPointer(this)) }
    fun RemoveTrailPoints(generationId: UInt): Int = checkHresult(abiIDCompositionDelegatedInkTrail_5(ptr, generationId))
    fun StartNewTrail(color: CPointer<*>?): Int = checkHresult(abiIDCompositionDelegatedInkTrail_6(ptr, color))
    fun StartNewTrail(color: CValuesRef<*>?): Int = memScoped { StartNewTrail(color?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2448e9bu, 0x547du, 0x4057u, 0x8cf58144ede1c2dauL)
    }
}

interface IDCompositionDelegatedInkTrailImpl {
    fun AddTrailPoints(inkPoints: COpaquePointer?, inkPointsCount: UInt, generationId: COpaquePointer?): Int
    fun AddTrailPointsWithPrediction(inkPoints: COpaquePointer?, inkPointsCount: UInt, predictedInkPoints: COpaquePointer?, predictedInkPointsCount: UInt, generationId: COpaquePointer?): Int
    fun RemoveTrailPoints(generationId: UInt): Int
    fun StartNewTrail(color: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2448e9bu, 0x547du, 0x4057u, 0x8cf58144ede1c2dauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc2448e9bu, 0x547du, 0x4057u, 0x8cf58144ede1c2dauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionDelegatedInkTrailImpl).AddTrailPoints(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDCompositionDelegatedInkTrailImpl).AddTrailPointsWithPrediction(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDCompositionDelegatedInkTrailImpl).RemoveTrailPoints(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDelegatedInkTrailImpl).StartNewTrail(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionDesktopDevice_24(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIDCompositionDesktopDevice_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDCompositionDesktopDevice_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDCompositionDesktopDevice(ptr: COpaquePointer) : IDCompositionDevice2(ptr) {
    fun CreateTargetForHwnd(hwnd: CPointer<*>?, topmost: Int, target: CPointer<*>?): Int = checkHresult(abiIDCompositionDesktopDevice_24(ptr, hwnd, topmost, target))
    fun CreateTargetForHwnd(hwnd: CValuesRef<*>?, topmost: Int, target: CValuesRef<*>?): Int = memScoped { CreateTargetForHwnd(hwnd?.getPointer(this), topmost, target?.getPointer(this)) }
    fun CreateSurfaceFromHandle(handle: CPointer<*>?, surface: CPointer<*>?): Int = checkHresult(abiIDCompositionDesktopDevice_25(ptr, handle, surface))
    fun CreateSurfaceFromHandle(handle: CValuesRef<*>?, surface: CValuesRef<*>?): Int = memScoped { CreateSurfaceFromHandle(handle?.getPointer(this), surface?.getPointer(this)) }
    fun CreateSurfaceFromHwnd(hwnd: CPointer<*>?, surface: CPointer<*>?): Int = checkHresult(abiIDCompositionDesktopDevice_26(ptr, hwnd, surface))
    fun CreateSurfaceFromHwnd(hwnd: CValuesRef<*>?, surface: CValuesRef<*>?): Int = memScoped { CreateSurfaceFromHwnd(hwnd?.getPointer(this), surface?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f4633feu, 0x1e08u, 0x4cb8u, 0x8c75ce24333f5602uL)
    }
}

interface IDCompositionDesktopDeviceImpl : IDCompositionDevice2Impl {
    fun CreateTargetForHwnd(hwnd: COpaquePointer?, topmost: Int, target: COpaquePointer?): Int
    fun CreateSurfaceFromHandle(handle: COpaquePointer?, surface: COpaquePointer?): Int
    fun CreateSurfaceFromHwnd(hwnd: COpaquePointer?, surface: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f4633feu, 0x1e08u, 0x4cb8u, 0x8c75ce24333f5602uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5f4633feu, 0x1e08u, 0x4cb8u, 0x8c75ce24333f5602uL), guidOf(0x75f6468du, 0x1b8eu, 0x447cu, 0x9bc675fea80b5b25uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).Commit() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).WaitForCommitCompletion() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).GetFrameStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateVisual(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateSurfaceFactory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateSurface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateVirtualSurface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateTranslateTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateScaleTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateRotateTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateSkewTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateMatrixTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateTransformGroup(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateTranslateTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateScaleTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateRotateTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateMatrixTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateTransform3DGroup(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateEffectGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateRectangleClip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateAnimation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateTargetForHwnd(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateSurfaceFromHandle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDCompositionDesktopDeviceImpl).CreateSurfaceFromHwnd(a0, a1) } },
            ))
        }
    }
}

private fun abiIDCompositionDevice_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDCompositionDevice_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDCompositionDevice_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIDCompositionDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3, address(a4))

private fun abiIDCompositionDevice_9(self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3, address(a4))

private fun abiIDCompositionDevice_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDCompositionDevice_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDCompositionDevice_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDCompositionDevice_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice_22(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDCompositionDevice_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDCompositionDevice(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Commit(): Int = checkHresult(abiIDCompositionDevice_3(ptr))
    fun WaitForCommitCompletion(): Int = checkHresult(abiIDCompositionDevice_4(ptr))
    fun GetFrameStatistics(statistics: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_5(ptr, statistics))
    fun GetFrameStatistics(statistics: CValuesRef<*>?): Int = memScoped { GetFrameStatistics(statistics?.getPointer(this)) }
    fun CreateTargetForHwnd(hwnd: CPointer<*>?, topmost: Int, target: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_6(ptr, hwnd, topmost, target))
    fun CreateTargetForHwnd(hwnd: CValuesRef<*>?, topmost: Int, target: CValuesRef<*>?): Int = memScoped { CreateTargetForHwnd(hwnd?.getPointer(this), topmost, target?.getPointer(this)) }
    fun CreateVisual(visual: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_7(ptr, visual))
    fun CreateVisual(visual: CValuesRef<*>?): Int = memScoped { CreateVisual(visual?.getPointer(this)) }
    fun CreateSurface(width: UInt, height: UInt, pixelFormat: Int, alphaMode: Int, surface: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_8(ptr, width, height, pixelFormat, alphaMode, surface))
    fun CreateSurface(width: UInt, height: UInt, pixelFormat: Int, alphaMode: Int, surface: CValuesRef<*>?): Int = memScoped { CreateSurface(width, height, pixelFormat, alphaMode, surface?.getPointer(this)) }
    fun CreateVirtualSurface(initialWidth: UInt, initialHeight: UInt, pixelFormat: Int, alphaMode: Int, virtualSurface: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_9(ptr, initialWidth, initialHeight, pixelFormat, alphaMode, virtualSurface))
    fun CreateVirtualSurface(initialWidth: UInt, initialHeight: UInt, pixelFormat: Int, alphaMode: Int, virtualSurface: CValuesRef<*>?): Int = memScoped { CreateVirtualSurface(initialWidth, initialHeight, pixelFormat, alphaMode, virtualSurface?.getPointer(this)) }
    fun CreateSurfaceFromHandle(handle: CPointer<*>?, surface: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_10(ptr, handle, surface))
    fun CreateSurfaceFromHandle(handle: CValuesRef<*>?, surface: CValuesRef<*>?): Int = memScoped { CreateSurfaceFromHandle(handle?.getPointer(this), surface?.getPointer(this)) }
    fun CreateSurfaceFromHwnd(hwnd: CPointer<*>?, surface: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_11(ptr, hwnd, surface))
    fun CreateSurfaceFromHwnd(hwnd: CValuesRef<*>?, surface: CValuesRef<*>?): Int = memScoped { CreateSurfaceFromHwnd(hwnd?.getPointer(this), surface?.getPointer(this)) }
    fun CreateTranslateTransform(translateTransform: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_12(ptr, translateTransform))
    fun CreateTranslateTransform(translateTransform: CValuesRef<*>?): Int = memScoped { CreateTranslateTransform(translateTransform?.getPointer(this)) }
    fun CreateScaleTransform(scaleTransform: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_13(ptr, scaleTransform))
    fun CreateScaleTransform(scaleTransform: CValuesRef<*>?): Int = memScoped { CreateScaleTransform(scaleTransform?.getPointer(this)) }
    fun CreateRotateTransform(rotateTransform: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_14(ptr, rotateTransform))
    fun CreateRotateTransform(rotateTransform: CValuesRef<*>?): Int = memScoped { CreateRotateTransform(rotateTransform?.getPointer(this)) }
    fun CreateSkewTransform(skewTransform: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_15(ptr, skewTransform))
    fun CreateSkewTransform(skewTransform: CValuesRef<*>?): Int = memScoped { CreateSkewTransform(skewTransform?.getPointer(this)) }
    fun CreateMatrixTransform(matrixTransform: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_16(ptr, matrixTransform))
    fun CreateMatrixTransform(matrixTransform: CValuesRef<*>?): Int = memScoped { CreateMatrixTransform(matrixTransform?.getPointer(this)) }
    fun CreateTransformGroup(transforms: CPointer<*>?, elements: UInt, transformGroup: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_17(ptr, transforms, elements, transformGroup))
    fun CreateTransformGroup(transforms: CValuesRef<*>?, elements: UInt, transformGroup: CValuesRef<*>?): Int = memScoped { CreateTransformGroup(transforms?.getPointer(this), elements, transformGroup?.getPointer(this)) }
    fun CreateTranslateTransform3D(translateTransform3D: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_18(ptr, translateTransform3D))
    fun CreateTranslateTransform3D(translateTransform3D: CValuesRef<*>?): Int = memScoped { CreateTranslateTransform3D(translateTransform3D?.getPointer(this)) }
    fun CreateScaleTransform3D(scaleTransform3D: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_19(ptr, scaleTransform3D))
    fun CreateScaleTransform3D(scaleTransform3D: CValuesRef<*>?): Int = memScoped { CreateScaleTransform3D(scaleTransform3D?.getPointer(this)) }
    fun CreateRotateTransform3D(rotateTransform3D: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_20(ptr, rotateTransform3D))
    fun CreateRotateTransform3D(rotateTransform3D: CValuesRef<*>?): Int = memScoped { CreateRotateTransform3D(rotateTransform3D?.getPointer(this)) }
    fun CreateMatrixTransform3D(matrixTransform3D: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_21(ptr, matrixTransform3D))
    fun CreateMatrixTransform3D(matrixTransform3D: CValuesRef<*>?): Int = memScoped { CreateMatrixTransform3D(matrixTransform3D?.getPointer(this)) }
    fun CreateTransform3DGroup(transforms3D: CPointer<*>?, elements: UInt, transform3DGroup: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_22(ptr, transforms3D, elements, transform3DGroup))
    fun CreateTransform3DGroup(transforms3D: CValuesRef<*>?, elements: UInt, transform3DGroup: CValuesRef<*>?): Int = memScoped { CreateTransform3DGroup(transforms3D?.getPointer(this), elements, transform3DGroup?.getPointer(this)) }
    fun CreateEffectGroup(effectGroup: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_23(ptr, effectGroup))
    fun CreateEffectGroup(effectGroup: CValuesRef<*>?): Int = memScoped { CreateEffectGroup(effectGroup?.getPointer(this)) }
    fun CreateRectangleClip(clip: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_24(ptr, clip))
    fun CreateRectangleClip(clip: CValuesRef<*>?): Int = memScoped { CreateRectangleClip(clip?.getPointer(this)) }
    fun CreateAnimation(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_25(ptr, animation))
    fun CreateAnimation(animation: CValuesRef<*>?): Int = memScoped { CreateAnimation(animation?.getPointer(this)) }
    fun CheckDeviceState(pfValid: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice_26(ptr, pfValid))
    fun CheckDeviceState(pfValid: CValuesRef<*>?): Int = memScoped { CheckDeviceState(pfValid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc37ea93au, 0xe7aau, 0x450du, 0xb16f9746cb0407f3uL)
    }
}

interface IDCompositionDeviceImpl {
    fun Commit(): Int
    fun WaitForCommitCompletion(): Int
    fun GetFrameStatistics(statistics: COpaquePointer?): Int
    fun CreateTargetForHwnd(hwnd: COpaquePointer?, topmost: Int, target: COpaquePointer?): Int
    fun CreateVisual(visual: COpaquePointer?): Int
    fun CreateSurface(width: UInt, height: UInt, pixelFormat: Int, alphaMode: Int, surface: COpaquePointer?): Int
    fun CreateVirtualSurface(initialWidth: UInt, initialHeight: UInt, pixelFormat: Int, alphaMode: Int, virtualSurface: COpaquePointer?): Int
    fun CreateSurfaceFromHandle(handle: COpaquePointer?, surface: COpaquePointer?): Int
    fun CreateSurfaceFromHwnd(hwnd: COpaquePointer?, surface: COpaquePointer?): Int
    fun CreateTranslateTransform(translateTransform: COpaquePointer?): Int
    fun CreateScaleTransform(scaleTransform: COpaquePointer?): Int
    fun CreateRotateTransform(rotateTransform: COpaquePointer?): Int
    fun CreateSkewTransform(skewTransform: COpaquePointer?): Int
    fun CreateMatrixTransform(matrixTransform: COpaquePointer?): Int
    fun CreateTransformGroup(transforms: COpaquePointer?, elements: UInt, transformGroup: COpaquePointer?): Int
    fun CreateTranslateTransform3D(translateTransform3D: COpaquePointer?): Int
    fun CreateScaleTransform3D(scaleTransform3D: COpaquePointer?): Int
    fun CreateRotateTransform3D(rotateTransform3D: COpaquePointer?): Int
    fun CreateMatrixTransform3D(matrixTransform3D: COpaquePointer?): Int
    fun CreateTransform3DGroup(transforms3D: COpaquePointer?, elements: UInt, transform3DGroup: COpaquePointer?): Int
    fun CreateEffectGroup(effectGroup: COpaquePointer?): Int
    fun CreateRectangleClip(clip: COpaquePointer?): Int
    fun CreateAnimation(animation: COpaquePointer?): Int
    fun CheckDeviceState(pfValid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc37ea93au, 0xe7aau, 0x450du, 0xb16f9746cb0407f3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc37ea93au, 0xe7aau, 0x450du, 0xb16f9746cb0407f3uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).Commit() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).WaitForCommitCompletion() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).GetFrameStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateTargetForHwnd(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateVisual(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateSurface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateVirtualSurface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateSurfaceFromHandle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateSurfaceFromHwnd(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateTranslateTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateScaleTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateRotateTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateSkewTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateMatrixTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateTransformGroup(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateTranslateTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateScaleTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateRotateTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateMatrixTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateTransform3DGroup(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateEffectGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateRectangleClip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CreateAnimation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceImpl).CheckDeviceState(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionDevice2_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDCompositionDevice2_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDCompositionDevice2_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDCompositionDevice2_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3, address(a4))

private fun abiIDCompositionDevice2_9(self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3, address(a4))

private fun abiIDCompositionDevice2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice2_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDCompositionDevice2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice2_20(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDCompositionDevice2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice2_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice2_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDCompositionDevice2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Commit(): Int = checkHresult(abiIDCompositionDevice2_3(ptr))
    fun WaitForCommitCompletion(): Int = checkHresult(abiIDCompositionDevice2_4(ptr))
    fun GetFrameStatistics(statistics: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_5(ptr, statistics))
    fun GetFrameStatistics(statistics: CValuesRef<*>?): Int = memScoped { GetFrameStatistics(statistics?.getPointer(this)) }
    fun CreateVisual(visual: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_6(ptr, visual))
    fun CreateVisual(visual: CValuesRef<*>?): Int = memScoped { CreateVisual(visual?.getPointer(this)) }
    fun CreateSurfaceFactory(renderingDevice: CPointer<*>?, surfaceFactory: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_7(ptr, renderingDevice, surfaceFactory))
    fun CreateSurfaceFactory(renderingDevice: CValuesRef<*>?, surfaceFactory: CValuesRef<*>?): Int = memScoped { CreateSurfaceFactory(renderingDevice?.getPointer(this), surfaceFactory?.getPointer(this)) }
    fun CreateSurface(width: UInt, height: UInt, pixelFormat: Int, alphaMode: Int, surface: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_8(ptr, width, height, pixelFormat, alphaMode, surface))
    fun CreateSurface(width: UInt, height: UInt, pixelFormat: Int, alphaMode: Int, surface: CValuesRef<*>?): Int = memScoped { CreateSurface(width, height, pixelFormat, alphaMode, surface?.getPointer(this)) }
    fun CreateVirtualSurface(initialWidth: UInt, initialHeight: UInt, pixelFormat: Int, alphaMode: Int, virtualSurface: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_9(ptr, initialWidth, initialHeight, pixelFormat, alphaMode, virtualSurface))
    fun CreateVirtualSurface(initialWidth: UInt, initialHeight: UInt, pixelFormat: Int, alphaMode: Int, virtualSurface: CValuesRef<*>?): Int = memScoped { CreateVirtualSurface(initialWidth, initialHeight, pixelFormat, alphaMode, virtualSurface?.getPointer(this)) }
    fun CreateTranslateTransform(translateTransform: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_10(ptr, translateTransform))
    fun CreateTranslateTransform(translateTransform: CValuesRef<*>?): Int = memScoped { CreateTranslateTransform(translateTransform?.getPointer(this)) }
    fun CreateScaleTransform(scaleTransform: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_11(ptr, scaleTransform))
    fun CreateScaleTransform(scaleTransform: CValuesRef<*>?): Int = memScoped { CreateScaleTransform(scaleTransform?.getPointer(this)) }
    fun CreateRotateTransform(rotateTransform: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_12(ptr, rotateTransform))
    fun CreateRotateTransform(rotateTransform: CValuesRef<*>?): Int = memScoped { CreateRotateTransform(rotateTransform?.getPointer(this)) }
    fun CreateSkewTransform(skewTransform: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_13(ptr, skewTransform))
    fun CreateSkewTransform(skewTransform: CValuesRef<*>?): Int = memScoped { CreateSkewTransform(skewTransform?.getPointer(this)) }
    fun CreateMatrixTransform(matrixTransform: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_14(ptr, matrixTransform))
    fun CreateMatrixTransform(matrixTransform: CValuesRef<*>?): Int = memScoped { CreateMatrixTransform(matrixTransform?.getPointer(this)) }
    fun CreateTransformGroup(transforms: CPointer<*>?, elements: UInt, transformGroup: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_15(ptr, transforms, elements, transformGroup))
    fun CreateTransformGroup(transforms: CValuesRef<*>?, elements: UInt, transformGroup: CValuesRef<*>?): Int = memScoped { CreateTransformGroup(transforms?.getPointer(this), elements, transformGroup?.getPointer(this)) }
    fun CreateTranslateTransform3D(translateTransform3D: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_16(ptr, translateTransform3D))
    fun CreateTranslateTransform3D(translateTransform3D: CValuesRef<*>?): Int = memScoped { CreateTranslateTransform3D(translateTransform3D?.getPointer(this)) }
    fun CreateScaleTransform3D(scaleTransform3D: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_17(ptr, scaleTransform3D))
    fun CreateScaleTransform3D(scaleTransform3D: CValuesRef<*>?): Int = memScoped { CreateScaleTransform3D(scaleTransform3D?.getPointer(this)) }
    fun CreateRotateTransform3D(rotateTransform3D: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_18(ptr, rotateTransform3D))
    fun CreateRotateTransform3D(rotateTransform3D: CValuesRef<*>?): Int = memScoped { CreateRotateTransform3D(rotateTransform3D?.getPointer(this)) }
    fun CreateMatrixTransform3D(matrixTransform3D: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_19(ptr, matrixTransform3D))
    fun CreateMatrixTransform3D(matrixTransform3D: CValuesRef<*>?): Int = memScoped { CreateMatrixTransform3D(matrixTransform3D?.getPointer(this)) }
    fun CreateTransform3DGroup(transforms3D: CPointer<*>?, elements: UInt, transform3DGroup: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_20(ptr, transforms3D, elements, transform3DGroup))
    fun CreateTransform3DGroup(transforms3D: CValuesRef<*>?, elements: UInt, transform3DGroup: CValuesRef<*>?): Int = memScoped { CreateTransform3DGroup(transforms3D?.getPointer(this), elements, transform3DGroup?.getPointer(this)) }
    fun CreateEffectGroup(effectGroup: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_21(ptr, effectGroup))
    fun CreateEffectGroup(effectGroup: CValuesRef<*>?): Int = memScoped { CreateEffectGroup(effectGroup?.getPointer(this)) }
    fun CreateRectangleClip(clip: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_22(ptr, clip))
    fun CreateRectangleClip(clip: CValuesRef<*>?): Int = memScoped { CreateRectangleClip(clip?.getPointer(this)) }
    fun CreateAnimation(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice2_23(ptr, animation))
    fun CreateAnimation(animation: CValuesRef<*>?): Int = memScoped { CreateAnimation(animation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75f6468du, 0x1b8eu, 0x447cu, 0x9bc675fea80b5b25uL)
    }
}

interface IDCompositionDevice2Impl {
    fun Commit(): Int
    fun WaitForCommitCompletion(): Int
    fun GetFrameStatistics(statistics: COpaquePointer?): Int
    fun CreateVisual(visual: COpaquePointer?): Int
    fun CreateSurfaceFactory(renderingDevice: COpaquePointer?, surfaceFactory: COpaquePointer?): Int
    fun CreateSurface(width: UInt, height: UInt, pixelFormat: Int, alphaMode: Int, surface: COpaquePointer?): Int
    fun CreateVirtualSurface(initialWidth: UInt, initialHeight: UInt, pixelFormat: Int, alphaMode: Int, virtualSurface: COpaquePointer?): Int
    fun CreateTranslateTransform(translateTransform: COpaquePointer?): Int
    fun CreateScaleTransform(scaleTransform: COpaquePointer?): Int
    fun CreateRotateTransform(rotateTransform: COpaquePointer?): Int
    fun CreateSkewTransform(skewTransform: COpaquePointer?): Int
    fun CreateMatrixTransform(matrixTransform: COpaquePointer?): Int
    fun CreateTransformGroup(transforms: COpaquePointer?, elements: UInt, transformGroup: COpaquePointer?): Int
    fun CreateTranslateTransform3D(translateTransform3D: COpaquePointer?): Int
    fun CreateScaleTransform3D(scaleTransform3D: COpaquePointer?): Int
    fun CreateRotateTransform3D(rotateTransform3D: COpaquePointer?): Int
    fun CreateMatrixTransform3D(matrixTransform3D: COpaquePointer?): Int
    fun CreateTransform3DGroup(transforms3D: COpaquePointer?, elements: UInt, transform3DGroup: COpaquePointer?): Int
    fun CreateEffectGroup(effectGroup: COpaquePointer?): Int
    fun CreateRectangleClip(clip: COpaquePointer?): Int
    fun CreateAnimation(animation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75f6468du, 0x1b8eu, 0x447cu, 0x9bc675fea80b5b25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x75f6468du, 0x1b8eu, 0x447cu, 0x9bc675fea80b5b25uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).Commit() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).WaitForCommitCompletion() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).GetFrameStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).CreateVisual(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).CreateSurfaceFactory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).CreateSurface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).CreateVirtualSurface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).CreateTranslateTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).CreateScaleTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).CreateRotateTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).CreateSkewTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).CreateMatrixTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).CreateTransformGroup(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).CreateTranslateTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).CreateScaleTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).CreateRotateTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).CreateMatrixTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).CreateTransform3DGroup(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).CreateEffectGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).CreateRectangleClip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice2Impl).CreateAnimation(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionDevice3_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice3_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice3_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice3_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice3_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice3_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice3_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice3_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice3_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice3_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice3_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice3_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionDevice3_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDCompositionDevice3(ptr: COpaquePointer) : IDCompositionDevice2(ptr) {
    fun CreateGaussianBlurEffect(gaussianBlurEffect: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice3_24(ptr, gaussianBlurEffect))
    fun CreateGaussianBlurEffect(gaussianBlurEffect: CValuesRef<*>?): Int = memScoped { CreateGaussianBlurEffect(gaussianBlurEffect?.getPointer(this)) }
    fun CreateBrightnessEffect(brightnessEffect: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice3_25(ptr, brightnessEffect))
    fun CreateBrightnessEffect(brightnessEffect: CValuesRef<*>?): Int = memScoped { CreateBrightnessEffect(brightnessEffect?.getPointer(this)) }
    fun CreateColorMatrixEffect(colorMatrixEffect: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice3_26(ptr, colorMatrixEffect))
    fun CreateColorMatrixEffect(colorMatrixEffect: CValuesRef<*>?): Int = memScoped { CreateColorMatrixEffect(colorMatrixEffect?.getPointer(this)) }
    fun CreateShadowEffect(shadowEffect: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice3_27(ptr, shadowEffect))
    fun CreateShadowEffect(shadowEffect: CValuesRef<*>?): Int = memScoped { CreateShadowEffect(shadowEffect?.getPointer(this)) }
    fun CreateHueRotationEffect(hueRotationEffect: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice3_28(ptr, hueRotationEffect))
    fun CreateHueRotationEffect(hueRotationEffect: CValuesRef<*>?): Int = memScoped { CreateHueRotationEffect(hueRotationEffect?.getPointer(this)) }
    fun CreateSaturationEffect(saturationEffect: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice3_29(ptr, saturationEffect))
    fun CreateSaturationEffect(saturationEffect: CValuesRef<*>?): Int = memScoped { CreateSaturationEffect(saturationEffect?.getPointer(this)) }
    fun CreateTurbulenceEffect(turbulenceEffect: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice3_30(ptr, turbulenceEffect))
    fun CreateTurbulenceEffect(turbulenceEffect: CValuesRef<*>?): Int = memScoped { CreateTurbulenceEffect(turbulenceEffect?.getPointer(this)) }
    fun CreateLinearTransferEffect(linearTransferEffect: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice3_31(ptr, linearTransferEffect))
    fun CreateLinearTransferEffect(linearTransferEffect: CValuesRef<*>?): Int = memScoped { CreateLinearTransferEffect(linearTransferEffect?.getPointer(this)) }
    fun CreateTableTransferEffect(tableTransferEffect: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice3_32(ptr, tableTransferEffect))
    fun CreateTableTransferEffect(tableTransferEffect: CValuesRef<*>?): Int = memScoped { CreateTableTransferEffect(tableTransferEffect?.getPointer(this)) }
    fun CreateCompositeEffect(compositeEffect: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice3_33(ptr, compositeEffect))
    fun CreateCompositeEffect(compositeEffect: CValuesRef<*>?): Int = memScoped { CreateCompositeEffect(compositeEffect?.getPointer(this)) }
    fun CreateBlendEffect(blendEffect: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice3_34(ptr, blendEffect))
    fun CreateBlendEffect(blendEffect: CValuesRef<*>?): Int = memScoped { CreateBlendEffect(blendEffect?.getPointer(this)) }
    fun CreateArithmeticCompositeEffect(arithmeticCompositeEffect: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice3_35(ptr, arithmeticCompositeEffect))
    fun CreateArithmeticCompositeEffect(arithmeticCompositeEffect: CValuesRef<*>?): Int = memScoped { CreateArithmeticCompositeEffect(arithmeticCompositeEffect?.getPointer(this)) }
    fun CreateAffineTransform2DEffect(affineTransform2dEffect: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice3_36(ptr, affineTransform2dEffect))
    fun CreateAffineTransform2DEffect(affineTransform2dEffect: CValuesRef<*>?): Int = memScoped { CreateAffineTransform2DEffect(affineTransform2dEffect?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x987cb06u, 0xf916u, 0x48bfu, 0x8d35ce7641781bd9uL)
    }
}

interface IDCompositionDevice3Impl : IDCompositionDevice2Impl {
    fun CreateGaussianBlurEffect(gaussianBlurEffect: COpaquePointer?): Int
    fun CreateBrightnessEffect(brightnessEffect: COpaquePointer?): Int
    fun CreateColorMatrixEffect(colorMatrixEffect: COpaquePointer?): Int
    fun CreateShadowEffect(shadowEffect: COpaquePointer?): Int
    fun CreateHueRotationEffect(hueRotationEffect: COpaquePointer?): Int
    fun CreateSaturationEffect(saturationEffect: COpaquePointer?): Int
    fun CreateTurbulenceEffect(turbulenceEffect: COpaquePointer?): Int
    fun CreateLinearTransferEffect(linearTransferEffect: COpaquePointer?): Int
    fun CreateTableTransferEffect(tableTransferEffect: COpaquePointer?): Int
    fun CreateCompositeEffect(compositeEffect: COpaquePointer?): Int
    fun CreateBlendEffect(blendEffect: COpaquePointer?): Int
    fun CreateArithmeticCompositeEffect(arithmeticCompositeEffect: COpaquePointer?): Int
    fun CreateAffineTransform2DEffect(affineTransform2dEffect: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x987cb06u, 0xf916u, 0x48bfu, 0x8d35ce7641781bd9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x987cb06u, 0xf916u, 0x48bfu, 0x8d35ce7641781bd9uL), guidOf(0x75f6468du, 0x1b8eu, 0x447cu, 0x9bc675fea80b5b25uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).Commit() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).WaitForCommitCompletion() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).GetFrameStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateVisual(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateSurfaceFactory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateSurface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateVirtualSurface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateTranslateTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateScaleTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateRotateTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateSkewTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateMatrixTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateTransformGroup(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateTranslateTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateScaleTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateRotateTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateMatrixTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateTransform3DGroup(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateEffectGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateRectangleClip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateAnimation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateGaussianBlurEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateBrightnessEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateColorMatrixEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateShadowEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateHueRotationEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateSaturationEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateTurbulenceEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateLinearTransferEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateTableTransferEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateCompositeEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateBlendEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateArithmeticCompositeEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice3Impl).CreateAffineTransform2DEffect(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionDevice4_37(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDCompositionDevice4_38(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDCompositionDevice4(ptr: COpaquePointer) : IDCompositionDevice3(ptr) {
    fun CheckCompositionTextureSupport(renderingDevice: CPointer<*>?, supportsCompositionTextures: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice4_37(ptr, renderingDevice, supportsCompositionTextures))
    fun CheckCompositionTextureSupport(renderingDevice: CValuesRef<*>?, supportsCompositionTextures: CValuesRef<*>?): Int = memScoped { CheckCompositionTextureSupport(renderingDevice?.getPointer(this), supportsCompositionTextures?.getPointer(this)) }
    fun CreateCompositionTexture(d3dTexture: CPointer<*>?, compositionTexture: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice4_38(ptr, d3dTexture, compositionTexture))
    fun CreateCompositionTexture(d3dTexture: CValuesRef<*>?, compositionTexture: CValuesRef<*>?): Int = memScoped { CreateCompositionTexture(d3dTexture?.getPointer(this), compositionTexture?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85fc5ccau, 0x2da6u, 0x494cu, 0x86b64a775c049b8auL)
    }
}

interface IDCompositionDevice4Impl : IDCompositionDevice3Impl {
    fun CheckCompositionTextureSupport(renderingDevice: COpaquePointer?, supportsCompositionTextures: COpaquePointer?): Int
    fun CreateCompositionTexture(d3dTexture: COpaquePointer?, compositionTexture: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85fc5ccau, 0x2da6u, 0x494cu, 0x86b64a775c049b8auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85fc5ccau, 0x2da6u, 0x494cu, 0x86b64a775c049b8auL), guidOf(0x987cb06u, 0xf916u, 0x48bfu, 0x8d35ce7641781bd9uL), guidOf(0x75f6468du, 0x1b8eu, 0x447cu, 0x9bc675fea80b5b25uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).Commit() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).WaitForCommitCompletion() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).GetFrameStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateVisual(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateSurfaceFactory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateSurface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateVirtualSurface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateTranslateTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateScaleTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateRotateTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateSkewTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateMatrixTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateTransformGroup(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateTranslateTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateScaleTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateRotateTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateMatrixTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateTransform3DGroup(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateEffectGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateRectangleClip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateAnimation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateGaussianBlurEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateBrightnessEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateColorMatrixEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateShadowEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateHueRotationEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateSaturationEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateTurbulenceEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateLinearTransferEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateTableTransferEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateCompositeEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateBlendEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateArithmeticCompositeEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateAffineTransform2DEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CheckCompositionTextureSupport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice4Impl).CreateCompositionTexture(a0, a1) } },
            ))
        }
    }
}

private fun abiIDCompositionDevice5_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDCompositionDevice5(ptr: COpaquePointer) : IDCompositionDevice4(ptr) {
    fun CreateDynamicTexture(compositionDynamicTexture: CPointer<*>?): Int = checkHresult(abiIDCompositionDevice5_39(ptr, compositionDynamicTexture))
    fun CreateDynamicTexture(compositionDynamicTexture: CValuesRef<*>?): Int = memScoped { CreateDynamicTexture(compositionDynamicTexture?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c6bebfeu, 0xa603u, 0x472fu, 0xaf34d2443356e61buL)
    }
}

interface IDCompositionDevice5Impl : IDCompositionDevice4Impl {
    fun CreateDynamicTexture(compositionDynamicTexture: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c6bebfeu, 0xa603u, 0x472fu, 0xaf34d2443356e61buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c6bebfeu, 0xa603u, 0x472fu, 0xaf34d2443356e61buL), guidOf(0x85fc5ccau, 0x2da6u, 0x494cu, 0x86b64a775c049b8auL), guidOf(0x987cb06u, 0xf916u, 0x48bfu, 0x8d35ce7641781bd9uL), guidOf(0x75f6468du, 0x1b8eu, 0x447cu, 0x9bc675fea80b5b25uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).Commit() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).WaitForCommitCompletion() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).GetFrameStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateVisual(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateSurfaceFactory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateSurface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateVirtualSurface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateTranslateTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateScaleTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateRotateTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateSkewTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateMatrixTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateTransformGroup(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateTranslateTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateScaleTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateRotateTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateMatrixTransform3D(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateTransform3DGroup(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateEffectGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateRectangleClip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateAnimation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateGaussianBlurEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateBrightnessEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateColorMatrixEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateShadowEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateHueRotationEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateSaturationEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateTurbulenceEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateLinearTransferEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateTableTransferEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateCompositeEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateBlendEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateArithmeticCompositeEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateAffineTransform2DEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CheckCompositionTextureSupport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateCompositionTexture(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDevice5Impl).CreateDynamicTexture(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionDeviceDebug_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDCompositionDeviceDebug_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDCompositionDeviceDebug(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnableDebugCounters(): Int = checkHresult(abiIDCompositionDeviceDebug_3(ptr))
    fun DisableDebugCounters(): Int = checkHresult(abiIDCompositionDeviceDebug_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1a3c64au, 0x224fu, 0x4a81u, 0x97734f03a89d3c6cuL)
    }
}

interface IDCompositionDeviceDebugImpl {
    fun EnableDebugCounters(): Int
    fun DisableDebugCounters(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1a3c64au, 0x224fu, 0x4a81u, 0x97734f03a89d3c6cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa1a3c64au, 0x224fu, 0x4a81u, 0x97734f03a89d3c6cuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceDebugImpl).EnableDebugCounters() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionDeviceDebugImpl).DisableDebugCounters() } },
            ))
        }
    }
}

private fun abiIDCompositionDynamicTexture_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toLong())

private fun abiIDCompositionDynamicTexture_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDCompositionDynamicTexture(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetTexture(pTexture: CPointer<*>?, pRects: CPointer<*>?, rectCount: ULong): Int = checkHresult(abiIDCompositionDynamicTexture_3(ptr, pTexture, pRects, rectCount))
    fun SetTexture(pTexture: CValuesRef<*>?, pRects: CValuesRef<*>?, rectCount: ULong): Int = memScoped { SetTexture(pTexture?.getPointer(this), pRects?.getPointer(this), rectCount) }
    fun SetTexture_4(pTexture: CPointer<*>?): Int = checkHresult(abiIDCompositionDynamicTexture_4(ptr, pTexture))
    fun SetTexture_4(pTexture: CValuesRef<*>?): Int = memScoped { SetTexture_4(pTexture?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1de1d3fu, 0x6405u, 0x447fu, 0x8e951383a34b0277uL)
    }
}

interface IDCompositionDynamicTextureImpl {
    fun SetTexture(pTexture: COpaquePointer?, pRects: COpaquePointer?, rectCount: ULong): Int
    fun SetTexture_4(pTexture: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1de1d3fu, 0x6405u, 0x447fu, 0x8e951383a34b0277uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa1de1d3fu, 0x6405u, 0x447fu, 0x8e951383a34b0277uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: ULong -> implemented(self) { (it as IDCompositionDynamicTextureImpl).SetTexture(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionDynamicTextureImpl).SetTexture_4(a0) } },
            ))
        }
    }
}

open class IDCompositionEffect(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)
    }
}

interface IDCompositionEffectImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
            ))
        }
    }
}

private fun abiIDCompositionEffectGroup_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionEffectGroup_4(self: COpaquePointer?, a0: Float): Int = method(self, 4).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionEffectGroup_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDCompositionEffectGroup(ptr: COpaquePointer) : IDCompositionEffect(ptr) {
    fun SetOpacity(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionEffectGroup_3(ptr, animation))
    fun SetOpacity(animation: CValuesRef<*>?): Int = memScoped { SetOpacity(animation?.getPointer(this)) }
    fun SetOpacity_4(opacity: Float): Int = checkHresult(abiIDCompositionEffectGroup_4(ptr, opacity))
    fun SetTransform3D(transform3D: CPointer<*>?): Int = checkHresult(abiIDCompositionEffectGroup_5(ptr, transform3D))
    fun SetTransform3D(transform3D: CValuesRef<*>?): Int = memScoped { SetTransform3D(transform3D?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7929a74u, 0xe6b2u, 0x4bd6u, 0x8b954040119ca34duL)
    }
}

interface IDCompositionEffectGroupImpl : IDCompositionEffectImpl {
    fun SetOpacity(animation: COpaquePointer?): Int
    fun SetOpacity_4(opacity: Float): Int
    fun SetTransform3D(transform3D: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7929a74u, 0xe6b2u, 0x4bd6u, 0x8b954040119ca34duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa7929a74u, 0xe6b2u, 0x4bd6u, 0x8b954040119ca34duL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionEffectGroupImpl).SetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionEffectGroupImpl).SetOpacity_4(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionEffectGroupImpl).SetTransform3D(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionFilterEffect_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

open class IDCompositionFilterEffect(ptr: COpaquePointer) : IDCompositionEffect(ptr) {
    fun SetInput(index: UInt, input: CPointer<*>?, flags: UInt): Int = checkHresult(abiIDCompositionFilterEffect_3(ptr, index, input, flags))
    fun SetInput(index: UInt, input: CValuesRef<*>?, flags: UInt): Int = memScoped { SetInput(index, input?.getPointer(this), flags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30c421d5u, 0x8cb2u, 0x4e9fu, 0xb13337be270d4ac2uL)
    }
}

interface IDCompositionFilterEffectImpl : IDCompositionEffectImpl {
    fun SetInput(index: UInt, input: COpaquePointer?, flags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30c421d5u, 0x8cb2u, 0x4e9fu, 0xb13337be270d4ac2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30c421d5u, 0x8cb2u, 0x4e9fu, 0xb13337be270d4ac2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDCompositionFilterEffectImpl).SetInput(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDCompositionGaussianBlurEffect_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionGaussianBlurEffect_5(self: COpaquePointer?, a0: Float): Int = method(self, 5).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionGaussianBlurEffect_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDCompositionGaussianBlurEffect(ptr: COpaquePointer) : IDCompositionFilterEffect(ptr) {
    fun SetStandardDeviation(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionGaussianBlurEffect_4(ptr, animation))
    fun SetStandardDeviation(animation: CValuesRef<*>?): Int = memScoped { SetStandardDeviation(animation?.getPointer(this)) }
    fun SetStandardDeviation_5(amount: Float): Int = checkHresult(abiIDCompositionGaussianBlurEffect_5(ptr, amount))
    fun SetBorderMode(mode: Int): Int = checkHresult(abiIDCompositionGaussianBlurEffect_6(ptr, mode))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45d4d0b7u, 0x1bd4u, 0x454eu, 0x88942bfa68443033uL)
    }
}

interface IDCompositionGaussianBlurEffectImpl : IDCompositionFilterEffectImpl {
    fun SetStandardDeviation(animation: COpaquePointer?): Int
    fun SetStandardDeviation_5(amount: Float): Int
    fun SetBorderMode(mode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45d4d0b7u, 0x1bd4u, 0x454eu, 0x88942bfa68443033uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x45d4d0b7u, 0x1bd4u, 0x454eu, 0x88942bfa68443033uL), guidOf(0x30c421d5u, 0x8cb2u, 0x4e9fu, 0xb13337be270d4ac2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDCompositionGaussianBlurEffectImpl).SetInput(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionGaussianBlurEffectImpl).SetStandardDeviation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionGaussianBlurEffectImpl).SetStandardDeviation_5(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionGaussianBlurEffectImpl).SetBorderMode(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionHueRotationEffect_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionHueRotationEffect_5(self: COpaquePointer?, a0: Float): Int = method(self, 5).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

open class IDCompositionHueRotationEffect(ptr: COpaquePointer) : IDCompositionFilterEffect(ptr) {
    fun SetAngle(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionHueRotationEffect_4(ptr, animation))
    fun SetAngle(animation: CValuesRef<*>?): Int = memScoped { SetAngle(animation?.getPointer(this)) }
    fun SetAngle_5(amountDegrees: Float): Int = checkHresult(abiIDCompositionHueRotationEffect_5(ptr, amountDegrees))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6db9f920u, 0x770u, 0x4781u, 0xb0c6381912f9d167uL)
    }
}

interface IDCompositionHueRotationEffectImpl : IDCompositionFilterEffectImpl {
    fun SetAngle(animation: COpaquePointer?): Int
    fun SetAngle_5(amountDegrees: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6db9f920u, 0x770u, 0x4781u, 0xb0c6381912f9d167uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6db9f920u, 0x770u, 0x4781u, 0xb0c6381912f9d167uL), guidOf(0x30c421d5u, 0x8cb2u, 0x4e9fu, 0xb13337be270d4ac2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDCompositionHueRotationEffectImpl).SetInput(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionHueRotationEffectImpl).SetAngle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionHueRotationEffectImpl).SetAngle_5(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionInkTrailDevice_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionInkTrailDevice_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDCompositionInkTrailDevice(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateDelegatedInkTrail(inkTrail: CPointer<*>?): Int = checkHresult(abiIDCompositionInkTrailDevice_3(ptr, inkTrail))
    fun CreateDelegatedInkTrail(inkTrail: CValuesRef<*>?): Int = memScoped { CreateDelegatedInkTrail(inkTrail?.getPointer(this)) }
    fun CreateDelegatedInkTrailForSwapChain(swapChain: CPointer<*>?, inkTrail: CPointer<*>?): Int = checkHresult(abiIDCompositionInkTrailDevice_4(ptr, swapChain, inkTrail))
    fun CreateDelegatedInkTrailForSwapChain(swapChain: CValuesRef<*>?, inkTrail: CValuesRef<*>?): Int = memScoped { CreateDelegatedInkTrailForSwapChain(swapChain?.getPointer(this), inkTrail?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf0c7cecu, 0xcdebu, 0x4d4au, 0xb91c721bf22f4e6cuL)
    }
}

interface IDCompositionInkTrailDeviceImpl {
    fun CreateDelegatedInkTrail(inkTrail: COpaquePointer?): Int
    fun CreateDelegatedInkTrailForSwapChain(swapChain: COpaquePointer?, inkTrail: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf0c7cecu, 0xcdebu, 0x4d4au, 0xb91c721bf22f4e6cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdf0c7cecu, 0xcdebu, 0x4d4au, 0xb91c721bf22f4e6cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionInkTrailDeviceImpl).CreateDelegatedInkTrail(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDCompositionInkTrailDeviceImpl).CreateDelegatedInkTrailForSwapChain(a0, a1) } },
            ))
        }
    }
}

private fun abiIDCompositionLinearTransferEffect_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionLinearTransferEffect_5(self: COpaquePointer?, a0: Float): Int = method(self, 5).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionLinearTransferEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionLinearTransferEffect_7(self: COpaquePointer?, a0: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionLinearTransferEffect_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionLinearTransferEffect_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionLinearTransferEffect_10(self: COpaquePointer?, a0: Float): Int = method(self, 10).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionLinearTransferEffect_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionLinearTransferEffect_12(self: COpaquePointer?, a0: Float): Int = method(self, 12).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionLinearTransferEffect_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionLinearTransferEffect_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionLinearTransferEffect_15(self: COpaquePointer?, a0: Float): Int = method(self, 15).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionLinearTransferEffect_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionLinearTransferEffect_17(self: COpaquePointer?, a0: Float): Int = method(self, 17).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionLinearTransferEffect_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionLinearTransferEffect_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionLinearTransferEffect_20(self: COpaquePointer?, a0: Float): Int = method(self, 20).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionLinearTransferEffect_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionLinearTransferEffect_22(self: COpaquePointer?, a0: Float): Int = method(self, 22).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionLinearTransferEffect_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionLinearTransferEffect_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDCompositionLinearTransferEffect(ptr: COpaquePointer) : IDCompositionFilterEffect(ptr) {
    fun SetRedYIntercept(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionLinearTransferEffect_4(ptr, animation))
    fun SetRedYIntercept(animation: CValuesRef<*>?): Int = memScoped { SetRedYIntercept(animation?.getPointer(this)) }
    fun SetRedYIntercept_5(redYIntercept: Float): Int = checkHresult(abiIDCompositionLinearTransferEffect_5(ptr, redYIntercept))
    fun SetRedSlope(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionLinearTransferEffect_6(ptr, animation))
    fun SetRedSlope(animation: CValuesRef<*>?): Int = memScoped { SetRedSlope(animation?.getPointer(this)) }
    fun SetRedSlope_7(redSlope: Float): Int = checkHresult(abiIDCompositionLinearTransferEffect_7(ptr, redSlope))
    fun SetRedDisable(redDisable: Int): Int = checkHresult(abiIDCompositionLinearTransferEffect_8(ptr, redDisable))
    fun SetGreenYIntercept(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionLinearTransferEffect_9(ptr, animation))
    fun SetGreenYIntercept(animation: CValuesRef<*>?): Int = memScoped { SetGreenYIntercept(animation?.getPointer(this)) }
    fun SetGreenYIntercept_10(greenYIntercept: Float): Int = checkHresult(abiIDCompositionLinearTransferEffect_10(ptr, greenYIntercept))
    fun SetGreenSlope(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionLinearTransferEffect_11(ptr, animation))
    fun SetGreenSlope(animation: CValuesRef<*>?): Int = memScoped { SetGreenSlope(animation?.getPointer(this)) }
    fun SetGreenSlope_12(greenSlope: Float): Int = checkHresult(abiIDCompositionLinearTransferEffect_12(ptr, greenSlope))
    fun SetGreenDisable(greenDisable: Int): Int = checkHresult(abiIDCompositionLinearTransferEffect_13(ptr, greenDisable))
    fun SetBlueYIntercept(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionLinearTransferEffect_14(ptr, animation))
    fun SetBlueYIntercept(animation: CValuesRef<*>?): Int = memScoped { SetBlueYIntercept(animation?.getPointer(this)) }
    fun SetBlueYIntercept_15(blueYIntercept: Float): Int = checkHresult(abiIDCompositionLinearTransferEffect_15(ptr, blueYIntercept))
    fun SetBlueSlope(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionLinearTransferEffect_16(ptr, animation))
    fun SetBlueSlope(animation: CValuesRef<*>?): Int = memScoped { SetBlueSlope(animation?.getPointer(this)) }
    fun SetBlueSlope_17(blueSlope: Float): Int = checkHresult(abiIDCompositionLinearTransferEffect_17(ptr, blueSlope))
    fun SetBlueDisable(blueDisable: Int): Int = checkHresult(abiIDCompositionLinearTransferEffect_18(ptr, blueDisable))
    fun SetAlphaYIntercept(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionLinearTransferEffect_19(ptr, animation))
    fun SetAlphaYIntercept(animation: CValuesRef<*>?): Int = memScoped { SetAlphaYIntercept(animation?.getPointer(this)) }
    fun SetAlphaYIntercept_20(alphaYIntercept: Float): Int = checkHresult(abiIDCompositionLinearTransferEffect_20(ptr, alphaYIntercept))
    fun SetAlphaSlope(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionLinearTransferEffect_21(ptr, animation))
    fun SetAlphaSlope(animation: CValuesRef<*>?): Int = memScoped { SetAlphaSlope(animation?.getPointer(this)) }
    fun SetAlphaSlope_22(alphaSlope: Float): Int = checkHresult(abiIDCompositionLinearTransferEffect_22(ptr, alphaSlope))
    fun SetAlphaDisable(alphaDisable: Int): Int = checkHresult(abiIDCompositionLinearTransferEffect_23(ptr, alphaDisable))
    fun SetClampOutput(clampOutput: Int): Int = checkHresult(abiIDCompositionLinearTransferEffect_24(ptr, clampOutput))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4305ee5bu, 0xc4a0u, 0x4c88u, 0x938567124e017683uL)
    }
}

interface IDCompositionLinearTransferEffectImpl : IDCompositionFilterEffectImpl {
    fun SetRedYIntercept(animation: COpaquePointer?): Int
    fun SetRedYIntercept_5(redYIntercept: Float): Int
    fun SetRedSlope(animation: COpaquePointer?): Int
    fun SetRedSlope_7(redSlope: Float): Int
    fun SetRedDisable(redDisable: Int): Int
    fun SetGreenYIntercept(animation: COpaquePointer?): Int
    fun SetGreenYIntercept_10(greenYIntercept: Float): Int
    fun SetGreenSlope(animation: COpaquePointer?): Int
    fun SetGreenSlope_12(greenSlope: Float): Int
    fun SetGreenDisable(greenDisable: Int): Int
    fun SetBlueYIntercept(animation: COpaquePointer?): Int
    fun SetBlueYIntercept_15(blueYIntercept: Float): Int
    fun SetBlueSlope(animation: COpaquePointer?): Int
    fun SetBlueSlope_17(blueSlope: Float): Int
    fun SetBlueDisable(blueDisable: Int): Int
    fun SetAlphaYIntercept(animation: COpaquePointer?): Int
    fun SetAlphaYIntercept_20(alphaYIntercept: Float): Int
    fun SetAlphaSlope(animation: COpaquePointer?): Int
    fun SetAlphaSlope_22(alphaSlope: Float): Int
    fun SetAlphaDisable(alphaDisable: Int): Int
    fun SetClampOutput(clampOutput: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4305ee5bu, 0xc4a0u, 0x4c88u, 0x938567124e017683uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4305ee5bu, 0xc4a0u, 0x4c88u, 0x938567124e017683uL), guidOf(0x30c421d5u, 0x8cb2u, 0x4e9fu, 0xb13337be270d4ac2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetInput(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetRedYIntercept(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetRedYIntercept_5(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetRedSlope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetRedSlope_7(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetRedDisable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetGreenYIntercept(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetGreenYIntercept_10(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetGreenSlope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetGreenSlope_12(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetGreenDisable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetBlueYIntercept(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetBlueYIntercept_15(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetBlueSlope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetBlueSlope_17(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetBlueDisable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetAlphaYIntercept(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetAlphaYIntercept_20(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetAlphaSlope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetAlphaSlope_22(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetAlphaDisable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionLinearTransferEffectImpl).SetClampOutput(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionMatrixTransform_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionMatrixTransform_4(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIDCompositionMatrixTransform_5(self: COpaquePointer?, a0: Int, a1: Int, a2: Float): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Float) -> Int>>()!!(address(self), a0, a1, a2)

open class IDCompositionMatrixTransform(ptr: COpaquePointer) : IDCompositionTransform(ptr) {
    fun SetMatrix(matrix: CPointer<*>?): Int = checkHresult(abiIDCompositionMatrixTransform_3(ptr, matrix))
    fun SetMatrix(matrix: CValuesRef<*>?): Int = memScoped { SetMatrix(matrix?.getPointer(this)) }
    fun SetMatrixElement(row: Int, column: Int, animation: CPointer<*>?): Int = checkHresult(abiIDCompositionMatrixTransform_4(ptr, row, column, animation))
    fun SetMatrixElement(row: Int, column: Int, animation: CValuesRef<*>?): Int = memScoped { SetMatrixElement(row, column, animation?.getPointer(this)) }
    fun SetMatrixElement_5(row: Int, column: Int, value0: Float): Int = checkHresult(abiIDCompositionMatrixTransform_5(ptr, row, column, value0))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16cdff07u, 0xc503u, 0x419cu, 0x83f20965c7af1fa6uL)
    }
}

interface IDCompositionMatrixTransformImpl : IDCompositionTransformImpl {
    fun SetMatrix(matrix: COpaquePointer?): Int
    fun SetMatrixElement(row: Int, column: Int, animation: COpaquePointer?): Int
    fun SetMatrixElement_5(row: Int, column: Int, value0: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16cdff07u, 0xc503u, 0x419cu, 0x83f20965c7af1fa6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x16cdff07u, 0xc503u, 0x419cu, 0x83f20965c7af1fa6uL), guidOf(0xfd55faa7u, 0x37e0u, 0x4c20u, 0x95d29be45bc33f55uL), guidOf(0x71185722u, 0x246bu, 0x41f2u, 0xaad10443f7f4bfc2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionMatrixTransformImpl).SetMatrix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionMatrixTransformImpl).SetMatrixElement(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Float -> implemented(self) { (it as IDCompositionMatrixTransformImpl).SetMatrixElement_5(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDCompositionMatrixTransform3D_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionMatrixTransform3D_4(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIDCompositionMatrixTransform3D_5(self: COpaquePointer?, a0: Int, a1: Int, a2: Float): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Float) -> Int>>()!!(address(self), a0, a1, a2)

open class IDCompositionMatrixTransform3D(ptr: COpaquePointer) : IDCompositionTransform3D(ptr) {
    fun SetMatrix(matrix: CPointer<*>?): Int = checkHresult(abiIDCompositionMatrixTransform3D_3(ptr, matrix))
    fun SetMatrix(matrix: CValuesRef<*>?): Int = memScoped { SetMatrix(matrix?.getPointer(this)) }
    fun SetMatrixElement(row: Int, column: Int, animation: CPointer<*>?): Int = checkHresult(abiIDCompositionMatrixTransform3D_4(ptr, row, column, animation))
    fun SetMatrixElement(row: Int, column: Int, animation: CValuesRef<*>?): Int = memScoped { SetMatrixElement(row, column, animation?.getPointer(this)) }
    fun SetMatrixElement_5(row: Int, column: Int, value0: Float): Int = checkHresult(abiIDCompositionMatrixTransform3D_5(ptr, row, column, value0))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b3363f0u, 0x643bu, 0x41b7u, 0xb6e0ccf22d34467cuL)
    }
}

interface IDCompositionMatrixTransform3DImpl : IDCompositionTransform3DImpl {
    fun SetMatrix(matrix: COpaquePointer?): Int
    fun SetMatrixElement(row: Int, column: Int, animation: COpaquePointer?): Int
    fun SetMatrixElement_5(row: Int, column: Int, value0: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b3363f0u, 0x643bu, 0x41b7u, 0xb6e0ccf22d34467cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4b3363f0u, 0x643bu, 0x41b7u, 0xb6e0ccf22d34467cuL), guidOf(0x71185722u, 0x246bu, 0x41f2u, 0xaad10443f7f4bfc2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionMatrixTransform3DImpl).SetMatrix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionMatrixTransform3DImpl).SetMatrixElement(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Float -> implemented(self) { (it as IDCompositionMatrixTransform3DImpl).SetMatrixElement_5(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDCompositionRectangleClip_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRectangleClip_4(self: COpaquePointer?, a0: Float): Int = method(self, 4).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRectangleClip_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRectangleClip_6(self: COpaquePointer?, a0: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRectangleClip_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRectangleClip_8(self: COpaquePointer?, a0: Float): Int = method(self, 8).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRectangleClip_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRectangleClip_10(self: COpaquePointer?, a0: Float): Int = method(self, 10).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRectangleClip_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRectangleClip_12(self: COpaquePointer?, a0: Float): Int = method(self, 12).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRectangleClip_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRectangleClip_14(self: COpaquePointer?, a0: Float): Int = method(self, 14).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRectangleClip_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRectangleClip_16(self: COpaquePointer?, a0: Float): Int = method(self, 16).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRectangleClip_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRectangleClip_18(self: COpaquePointer?, a0: Float): Int = method(self, 18).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRectangleClip_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRectangleClip_20(self: COpaquePointer?, a0: Float): Int = method(self, 20).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRectangleClip_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRectangleClip_22(self: COpaquePointer?, a0: Float): Int = method(self, 22).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRectangleClip_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRectangleClip_24(self: COpaquePointer?, a0: Float): Int = method(self, 24).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRectangleClip_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRectangleClip_26(self: COpaquePointer?, a0: Float): Int = method(self, 26).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

open class IDCompositionRectangleClip(ptr: COpaquePointer) : IDCompositionClip(ptr) {
    fun SetLeft(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRectangleClip_3(ptr, animation))
    fun SetLeft(animation: CValuesRef<*>?): Int = memScoped { SetLeft(animation?.getPointer(this)) }
    fun SetLeft_4(left: Float): Int = checkHresult(abiIDCompositionRectangleClip_4(ptr, left))
    fun SetTop(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRectangleClip_5(ptr, animation))
    fun SetTop(animation: CValuesRef<*>?): Int = memScoped { SetTop(animation?.getPointer(this)) }
    fun SetTop_6(top: Float): Int = checkHresult(abiIDCompositionRectangleClip_6(ptr, top))
    fun SetRight(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRectangleClip_7(ptr, animation))
    fun SetRight(animation: CValuesRef<*>?): Int = memScoped { SetRight(animation?.getPointer(this)) }
    fun SetRight_8(right: Float): Int = checkHresult(abiIDCompositionRectangleClip_8(ptr, right))
    fun SetBottom(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRectangleClip_9(ptr, animation))
    fun SetBottom(animation: CValuesRef<*>?): Int = memScoped { SetBottom(animation?.getPointer(this)) }
    fun SetBottom_10(bottom: Float): Int = checkHresult(abiIDCompositionRectangleClip_10(ptr, bottom))
    fun SetTopLeftRadiusX(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRectangleClip_11(ptr, animation))
    fun SetTopLeftRadiusX(animation: CValuesRef<*>?): Int = memScoped { SetTopLeftRadiusX(animation?.getPointer(this)) }
    fun SetTopLeftRadiusX_12(radius: Float): Int = checkHresult(abiIDCompositionRectangleClip_12(ptr, radius))
    fun SetTopLeftRadiusY(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRectangleClip_13(ptr, animation))
    fun SetTopLeftRadiusY(animation: CValuesRef<*>?): Int = memScoped { SetTopLeftRadiusY(animation?.getPointer(this)) }
    fun SetTopLeftRadiusY_14(radius: Float): Int = checkHresult(abiIDCompositionRectangleClip_14(ptr, radius))
    fun SetTopRightRadiusX(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRectangleClip_15(ptr, animation))
    fun SetTopRightRadiusX(animation: CValuesRef<*>?): Int = memScoped { SetTopRightRadiusX(animation?.getPointer(this)) }
    fun SetTopRightRadiusX_16(radius: Float): Int = checkHresult(abiIDCompositionRectangleClip_16(ptr, radius))
    fun SetTopRightRadiusY(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRectangleClip_17(ptr, animation))
    fun SetTopRightRadiusY(animation: CValuesRef<*>?): Int = memScoped { SetTopRightRadiusY(animation?.getPointer(this)) }
    fun SetTopRightRadiusY_18(radius: Float): Int = checkHresult(abiIDCompositionRectangleClip_18(ptr, radius))
    fun SetBottomLeftRadiusX(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRectangleClip_19(ptr, animation))
    fun SetBottomLeftRadiusX(animation: CValuesRef<*>?): Int = memScoped { SetBottomLeftRadiusX(animation?.getPointer(this)) }
    fun SetBottomLeftRadiusX_20(radius: Float): Int = checkHresult(abiIDCompositionRectangleClip_20(ptr, radius))
    fun SetBottomLeftRadiusY(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRectangleClip_21(ptr, animation))
    fun SetBottomLeftRadiusY(animation: CValuesRef<*>?): Int = memScoped { SetBottomLeftRadiusY(animation?.getPointer(this)) }
    fun SetBottomLeftRadiusY_22(radius: Float): Int = checkHresult(abiIDCompositionRectangleClip_22(ptr, radius))
    fun SetBottomRightRadiusX(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRectangleClip_23(ptr, animation))
    fun SetBottomRightRadiusX(animation: CValuesRef<*>?): Int = memScoped { SetBottomRightRadiusX(animation?.getPointer(this)) }
    fun SetBottomRightRadiusX_24(radius: Float): Int = checkHresult(abiIDCompositionRectangleClip_24(ptr, radius))
    fun SetBottomRightRadiusY(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRectangleClip_25(ptr, animation))
    fun SetBottomRightRadiusY(animation: CValuesRef<*>?): Int = memScoped { SetBottomRightRadiusY(animation?.getPointer(this)) }
    fun SetBottomRightRadiusY_26(radius: Float): Int = checkHresult(abiIDCompositionRectangleClip_26(ptr, radius))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9842ad7du, 0xd9cfu, 0x4908u, 0xaed748b51da5e7c2uL)
    }
}

interface IDCompositionRectangleClipImpl : IDCompositionClipImpl {
    fun SetLeft(animation: COpaquePointer?): Int
    fun SetLeft_4(left: Float): Int
    fun SetTop(animation: COpaquePointer?): Int
    fun SetTop_6(top: Float): Int
    fun SetRight(animation: COpaquePointer?): Int
    fun SetRight_8(right: Float): Int
    fun SetBottom(animation: COpaquePointer?): Int
    fun SetBottom_10(bottom: Float): Int
    fun SetTopLeftRadiusX(animation: COpaquePointer?): Int
    fun SetTopLeftRadiusX_12(radius: Float): Int
    fun SetTopLeftRadiusY(animation: COpaquePointer?): Int
    fun SetTopLeftRadiusY_14(radius: Float): Int
    fun SetTopRightRadiusX(animation: COpaquePointer?): Int
    fun SetTopRightRadiusX_16(radius: Float): Int
    fun SetTopRightRadiusY(animation: COpaquePointer?): Int
    fun SetTopRightRadiusY_18(radius: Float): Int
    fun SetBottomLeftRadiusX(animation: COpaquePointer?): Int
    fun SetBottomLeftRadiusX_20(radius: Float): Int
    fun SetBottomLeftRadiusY(animation: COpaquePointer?): Int
    fun SetBottomLeftRadiusY_22(radius: Float): Int
    fun SetBottomRightRadiusX(animation: COpaquePointer?): Int
    fun SetBottomRightRadiusX_24(radius: Float): Int
    fun SetBottomRightRadiusY(animation: COpaquePointer?): Int
    fun SetBottomRightRadiusY_26(radius: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9842ad7du, 0xd9cfu, 0x4908u, 0xaed748b51da5e7c2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9842ad7du, 0xd9cfu, 0x4908u, 0xaed748b51da5e7c2uL), guidOf(0x64ac3703u, 0x9d3fu, 0x45ecu, 0xa1097cac0e7a13a7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetLeft(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetLeft_4(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetTop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetTop_6(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetRight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetRight_8(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetBottom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetBottom_10(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetTopLeftRadiusX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetTopLeftRadiusX_12(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetTopLeftRadiusY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetTopLeftRadiusY_14(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetTopRightRadiusX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetTopRightRadiusX_16(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetTopRightRadiusY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetTopRightRadiusY_18(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetBottomLeftRadiusX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetBottomLeftRadiusX_20(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetBottomLeftRadiusY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetBottomLeftRadiusY_22(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetBottomRightRadiusX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetBottomRightRadiusX_24(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetBottomRightRadiusY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRectangleClipImpl).SetBottomRightRadiusY_26(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionRotateTransform_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRotateTransform_4(self: COpaquePointer?, a0: Float): Int = method(self, 4).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRotateTransform_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRotateTransform_6(self: COpaquePointer?, a0: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRotateTransform_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRotateTransform_8(self: COpaquePointer?, a0: Float): Int = method(self, 8).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

open class IDCompositionRotateTransform(ptr: COpaquePointer) : IDCompositionTransform(ptr) {
    fun SetAngle(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRotateTransform_3(ptr, animation))
    fun SetAngle(animation: CValuesRef<*>?): Int = memScoped { SetAngle(animation?.getPointer(this)) }
    fun SetAngle_4(angle: Float): Int = checkHresult(abiIDCompositionRotateTransform_4(ptr, angle))
    fun SetCenterX(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRotateTransform_5(ptr, animation))
    fun SetCenterX(animation: CValuesRef<*>?): Int = memScoped { SetCenterX(animation?.getPointer(this)) }
    fun SetCenterX_6(centerX: Float): Int = checkHresult(abiIDCompositionRotateTransform_6(ptr, centerX))
    fun SetCenterY(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRotateTransform_7(ptr, animation))
    fun SetCenterY(animation: CValuesRef<*>?): Int = memScoped { SetCenterY(animation?.getPointer(this)) }
    fun SetCenterY_8(centerY: Float): Int = checkHresult(abiIDCompositionRotateTransform_8(ptr, centerY))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x641ed83cu, 0xae96u, 0x46c5u, 0x90dc32774cc5c6d5uL)
    }
}

interface IDCompositionRotateTransformImpl : IDCompositionTransformImpl {
    fun SetAngle(animation: COpaquePointer?): Int
    fun SetAngle_4(angle: Float): Int
    fun SetCenterX(animation: COpaquePointer?): Int
    fun SetCenterX_6(centerX: Float): Int
    fun SetCenterY(animation: COpaquePointer?): Int
    fun SetCenterY_8(centerY: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x641ed83cu, 0xae96u, 0x46c5u, 0x90dc32774cc5c6d5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x641ed83cu, 0xae96u, 0x46c5u, 0x90dc32774cc5c6d5uL), guidOf(0xfd55faa7u, 0x37e0u, 0x4c20u, 0x95d29be45bc33f55uL), guidOf(0x71185722u, 0x246bu, 0x41f2u, 0xaad10443f7f4bfc2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRotateTransformImpl).SetAngle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRotateTransformImpl).SetAngle_4(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRotateTransformImpl).SetCenterX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRotateTransformImpl).SetCenterX_6(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRotateTransformImpl).SetCenterY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRotateTransformImpl).SetCenterY_8(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionRotateTransform3D_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRotateTransform3D_4(self: COpaquePointer?, a0: Float): Int = method(self, 4).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRotateTransform3D_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRotateTransform3D_6(self: COpaquePointer?, a0: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRotateTransform3D_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRotateTransform3D_8(self: COpaquePointer?, a0: Float): Int = method(self, 8).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRotateTransform3D_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRotateTransform3D_10(self: COpaquePointer?, a0: Float): Int = method(self, 10).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRotateTransform3D_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRotateTransform3D_12(self: COpaquePointer?, a0: Float): Int = method(self, 12).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRotateTransform3D_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRotateTransform3D_14(self: COpaquePointer?, a0: Float): Int = method(self, 14).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionRotateTransform3D_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionRotateTransform3D_16(self: COpaquePointer?, a0: Float): Int = method(self, 16).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

open class IDCompositionRotateTransform3D(ptr: COpaquePointer) : IDCompositionTransform3D(ptr) {
    fun SetAngle(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRotateTransform3D_3(ptr, animation))
    fun SetAngle(animation: CValuesRef<*>?): Int = memScoped { SetAngle(animation?.getPointer(this)) }
    fun SetAngle_4(angle: Float): Int = checkHresult(abiIDCompositionRotateTransform3D_4(ptr, angle))
    fun SetAxisX(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRotateTransform3D_5(ptr, animation))
    fun SetAxisX(animation: CValuesRef<*>?): Int = memScoped { SetAxisX(animation?.getPointer(this)) }
    fun SetAxisX_6(axisX: Float): Int = checkHresult(abiIDCompositionRotateTransform3D_6(ptr, axisX))
    fun SetAxisY(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRotateTransform3D_7(ptr, animation))
    fun SetAxisY(animation: CValuesRef<*>?): Int = memScoped { SetAxisY(animation?.getPointer(this)) }
    fun SetAxisY_8(axisY: Float): Int = checkHresult(abiIDCompositionRotateTransform3D_8(ptr, axisY))
    fun SetAxisZ(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRotateTransform3D_9(ptr, animation))
    fun SetAxisZ(animation: CValuesRef<*>?): Int = memScoped { SetAxisZ(animation?.getPointer(this)) }
    fun SetAxisZ_10(axisZ: Float): Int = checkHresult(abiIDCompositionRotateTransform3D_10(ptr, axisZ))
    fun SetCenterX(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRotateTransform3D_11(ptr, animation))
    fun SetCenterX(animation: CValuesRef<*>?): Int = memScoped { SetCenterX(animation?.getPointer(this)) }
    fun SetCenterX_12(centerX: Float): Int = checkHresult(abiIDCompositionRotateTransform3D_12(ptr, centerX))
    fun SetCenterY(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRotateTransform3D_13(ptr, animation))
    fun SetCenterY(animation: CValuesRef<*>?): Int = memScoped { SetCenterY(animation?.getPointer(this)) }
    fun SetCenterY_14(centerY: Float): Int = checkHresult(abiIDCompositionRotateTransform3D_14(ptr, centerY))
    fun SetCenterZ(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionRotateTransform3D_15(ptr, animation))
    fun SetCenterZ(animation: CValuesRef<*>?): Int = memScoped { SetCenterZ(animation?.getPointer(this)) }
    fun SetCenterZ_16(centerZ: Float): Int = checkHresult(abiIDCompositionRotateTransform3D_16(ptr, centerZ))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8f5b23fu, 0xd429u, 0x4a91u, 0xb55ad2f45fd75b18uL)
    }
}

interface IDCompositionRotateTransform3DImpl : IDCompositionTransform3DImpl {
    fun SetAngle(animation: COpaquePointer?): Int
    fun SetAngle_4(angle: Float): Int
    fun SetAxisX(animation: COpaquePointer?): Int
    fun SetAxisX_6(axisX: Float): Int
    fun SetAxisY(animation: COpaquePointer?): Int
    fun SetAxisY_8(axisY: Float): Int
    fun SetAxisZ(animation: COpaquePointer?): Int
    fun SetAxisZ_10(axisZ: Float): Int
    fun SetCenterX(animation: COpaquePointer?): Int
    fun SetCenterX_12(centerX: Float): Int
    fun SetCenterY(animation: COpaquePointer?): Int
    fun SetCenterY_14(centerY: Float): Int
    fun SetCenterZ(animation: COpaquePointer?): Int
    fun SetCenterZ_16(centerZ: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8f5b23fu, 0xd429u, 0x4a91u, 0xb55ad2f45fd75b18uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd8f5b23fu, 0xd429u, 0x4a91u, 0xb55ad2f45fd75b18uL), guidOf(0x71185722u, 0x246bu, 0x41f2u, 0xaad10443f7f4bfc2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRotateTransform3DImpl).SetAngle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRotateTransform3DImpl).SetAngle_4(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRotateTransform3DImpl).SetAxisX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRotateTransform3DImpl).SetAxisX_6(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRotateTransform3DImpl).SetAxisY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRotateTransform3DImpl).SetAxisY_8(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRotateTransform3DImpl).SetAxisZ(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRotateTransform3DImpl).SetAxisZ_10(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRotateTransform3DImpl).SetCenterX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRotateTransform3DImpl).SetCenterX_12(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRotateTransform3DImpl).SetCenterY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRotateTransform3DImpl).SetCenterY_14(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionRotateTransform3DImpl).SetCenterZ(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionRotateTransform3DImpl).SetCenterZ_16(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionSaturationEffect_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionSaturationEffect_5(self: COpaquePointer?, a0: Float): Int = method(self, 5).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

open class IDCompositionSaturationEffect(ptr: COpaquePointer) : IDCompositionFilterEffect(ptr) {
    fun SetSaturation(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionSaturationEffect_4(ptr, animation))
    fun SetSaturation(animation: CValuesRef<*>?): Int = memScoped { SetSaturation(animation?.getPointer(this)) }
    fun SetSaturation_5(ratio: Float): Int = checkHresult(abiIDCompositionSaturationEffect_5(ptr, ratio))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa08debdau, 0x3258u, 0x4fa4u, 0x9f169174d3fe93b1uL)
    }
}

interface IDCompositionSaturationEffectImpl : IDCompositionFilterEffectImpl {
    fun SetSaturation(animation: COpaquePointer?): Int
    fun SetSaturation_5(ratio: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa08debdau, 0x3258u, 0x4fa4u, 0x9f169174d3fe93b1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa08debdau, 0x3258u, 0x4fa4u, 0x9f169174d3fe93b1uL), guidOf(0x30c421d5u, 0x8cb2u, 0x4e9fu, 0xb13337be270d4ac2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDCompositionSaturationEffectImpl).SetInput(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionSaturationEffectImpl).SetSaturation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionSaturationEffectImpl).SetSaturation_5(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionScaleTransform_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionScaleTransform_4(self: COpaquePointer?, a0: Float): Int = method(self, 4).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionScaleTransform_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionScaleTransform_6(self: COpaquePointer?, a0: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionScaleTransform_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionScaleTransform_8(self: COpaquePointer?, a0: Float): Int = method(self, 8).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionScaleTransform_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionScaleTransform_10(self: COpaquePointer?, a0: Float): Int = method(self, 10).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

open class IDCompositionScaleTransform(ptr: COpaquePointer) : IDCompositionTransform(ptr) {
    fun SetScaleX(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionScaleTransform_3(ptr, animation))
    fun SetScaleX(animation: CValuesRef<*>?): Int = memScoped { SetScaleX(animation?.getPointer(this)) }
    fun SetScaleX_4(scaleX: Float): Int = checkHresult(abiIDCompositionScaleTransform_4(ptr, scaleX))
    fun SetScaleY(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionScaleTransform_5(ptr, animation))
    fun SetScaleY(animation: CValuesRef<*>?): Int = memScoped { SetScaleY(animation?.getPointer(this)) }
    fun SetScaleY_6(scaleY: Float): Int = checkHresult(abiIDCompositionScaleTransform_6(ptr, scaleY))
    fun SetCenterX(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionScaleTransform_7(ptr, animation))
    fun SetCenterX(animation: CValuesRef<*>?): Int = memScoped { SetCenterX(animation?.getPointer(this)) }
    fun SetCenterX_8(centerX: Float): Int = checkHresult(abiIDCompositionScaleTransform_8(ptr, centerX))
    fun SetCenterY(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionScaleTransform_9(ptr, animation))
    fun SetCenterY(animation: CValuesRef<*>?): Int = memScoped { SetCenterY(animation?.getPointer(this)) }
    fun SetCenterY_10(centerY: Float): Int = checkHresult(abiIDCompositionScaleTransform_10(ptr, centerY))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71fde914u, 0x40efu, 0x45efu, 0xbd5168b037c339f9uL)
    }
}

interface IDCompositionScaleTransformImpl : IDCompositionTransformImpl {
    fun SetScaleX(animation: COpaquePointer?): Int
    fun SetScaleX_4(scaleX: Float): Int
    fun SetScaleY(animation: COpaquePointer?): Int
    fun SetScaleY_6(scaleY: Float): Int
    fun SetCenterX(animation: COpaquePointer?): Int
    fun SetCenterX_8(centerX: Float): Int
    fun SetCenterY(animation: COpaquePointer?): Int
    fun SetCenterY_10(centerY: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71fde914u, 0x40efu, 0x45efu, 0xbd5168b037c339f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x71fde914u, 0x40efu, 0x45efu, 0xbd5168b037c339f9uL), guidOf(0xfd55faa7u, 0x37e0u, 0x4c20u, 0x95d29be45bc33f55uL), guidOf(0x71185722u, 0x246bu, 0x41f2u, 0xaad10443f7f4bfc2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionScaleTransformImpl).SetScaleX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionScaleTransformImpl).SetScaleX_4(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionScaleTransformImpl).SetScaleY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionScaleTransformImpl).SetScaleY_6(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionScaleTransformImpl).SetCenterX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionScaleTransformImpl).SetCenterX_8(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionScaleTransformImpl).SetCenterY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionScaleTransformImpl).SetCenterY_10(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionScaleTransform3D_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionScaleTransform3D_4(self: COpaquePointer?, a0: Float): Int = method(self, 4).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionScaleTransform3D_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionScaleTransform3D_6(self: COpaquePointer?, a0: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionScaleTransform3D_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionScaleTransform3D_8(self: COpaquePointer?, a0: Float): Int = method(self, 8).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionScaleTransform3D_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionScaleTransform3D_10(self: COpaquePointer?, a0: Float): Int = method(self, 10).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionScaleTransform3D_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionScaleTransform3D_12(self: COpaquePointer?, a0: Float): Int = method(self, 12).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionScaleTransform3D_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionScaleTransform3D_14(self: COpaquePointer?, a0: Float): Int = method(self, 14).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

open class IDCompositionScaleTransform3D(ptr: COpaquePointer) : IDCompositionTransform3D(ptr) {
    fun SetScaleX(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionScaleTransform3D_3(ptr, animation))
    fun SetScaleX(animation: CValuesRef<*>?): Int = memScoped { SetScaleX(animation?.getPointer(this)) }
    fun SetScaleX_4(scaleX: Float): Int = checkHresult(abiIDCompositionScaleTransform3D_4(ptr, scaleX))
    fun SetScaleY(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionScaleTransform3D_5(ptr, animation))
    fun SetScaleY(animation: CValuesRef<*>?): Int = memScoped { SetScaleY(animation?.getPointer(this)) }
    fun SetScaleY_6(scaleY: Float): Int = checkHresult(abiIDCompositionScaleTransform3D_6(ptr, scaleY))
    fun SetScaleZ(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionScaleTransform3D_7(ptr, animation))
    fun SetScaleZ(animation: CValuesRef<*>?): Int = memScoped { SetScaleZ(animation?.getPointer(this)) }
    fun SetScaleZ_8(scaleZ: Float): Int = checkHresult(abiIDCompositionScaleTransform3D_8(ptr, scaleZ))
    fun SetCenterX(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionScaleTransform3D_9(ptr, animation))
    fun SetCenterX(animation: CValuesRef<*>?): Int = memScoped { SetCenterX(animation?.getPointer(this)) }
    fun SetCenterX_10(centerX: Float): Int = checkHresult(abiIDCompositionScaleTransform3D_10(ptr, centerX))
    fun SetCenterY(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionScaleTransform3D_11(ptr, animation))
    fun SetCenterY(animation: CValuesRef<*>?): Int = memScoped { SetCenterY(animation?.getPointer(this)) }
    fun SetCenterY_12(centerY: Float): Int = checkHresult(abiIDCompositionScaleTransform3D_12(ptr, centerY))
    fun SetCenterZ(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionScaleTransform3D_13(ptr, animation))
    fun SetCenterZ(animation: CValuesRef<*>?): Int = memScoped { SetCenterZ(animation?.getPointer(this)) }
    fun SetCenterZ_14(centerZ: Float): Int = checkHresult(abiIDCompositionScaleTransform3D_14(ptr, centerZ))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a9e9eadu, 0x364bu, 0x4b15u, 0xa7c4a1997f78b389uL)
    }
}

interface IDCompositionScaleTransform3DImpl : IDCompositionTransform3DImpl {
    fun SetScaleX(animation: COpaquePointer?): Int
    fun SetScaleX_4(scaleX: Float): Int
    fun SetScaleY(animation: COpaquePointer?): Int
    fun SetScaleY_6(scaleY: Float): Int
    fun SetScaleZ(animation: COpaquePointer?): Int
    fun SetScaleZ_8(scaleZ: Float): Int
    fun SetCenterX(animation: COpaquePointer?): Int
    fun SetCenterX_10(centerX: Float): Int
    fun SetCenterY(animation: COpaquePointer?): Int
    fun SetCenterY_12(centerY: Float): Int
    fun SetCenterZ(animation: COpaquePointer?): Int
    fun SetCenterZ_14(centerZ: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a9e9eadu, 0x364bu, 0x4b15u, 0xa7c4a1997f78b389uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2a9e9eadu, 0x364bu, 0x4b15u, 0xa7c4a1997f78b389uL), guidOf(0x71185722u, 0x246bu, 0x41f2u, 0xaad10443f7f4bfc2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionScaleTransform3DImpl).SetScaleX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionScaleTransform3DImpl).SetScaleX_4(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionScaleTransform3DImpl).SetScaleY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionScaleTransform3DImpl).SetScaleY_6(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionScaleTransform3DImpl).SetScaleZ(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionScaleTransform3DImpl).SetScaleZ_8(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionScaleTransform3DImpl).SetCenterX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionScaleTransform3DImpl).SetCenterX_10(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionScaleTransform3DImpl).SetCenterY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionScaleTransform3DImpl).SetCenterY_12(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionScaleTransform3DImpl).SetCenterZ(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionScaleTransform3DImpl).SetCenterZ_14(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionShadowEffect_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionShadowEffect_5(self: COpaquePointer?, a0: Float): Int = method(self, 5).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionShadowEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionShadowEffect_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionShadowEffect_8(self: COpaquePointer?, a0: Float): Int = method(self, 8).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionShadowEffect_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionShadowEffect_10(self: COpaquePointer?, a0: Float): Int = method(self, 10).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionShadowEffect_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionShadowEffect_12(self: COpaquePointer?, a0: Float): Int = method(self, 12).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionShadowEffect_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionShadowEffect_14(self: COpaquePointer?, a0: Float): Int = method(self, 14).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

open class IDCompositionShadowEffect(ptr: COpaquePointer) : IDCompositionFilterEffect(ptr) {
    fun SetStandardDeviation(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionShadowEffect_4(ptr, animation))
    fun SetStandardDeviation(animation: CValuesRef<*>?): Int = memScoped { SetStandardDeviation(animation?.getPointer(this)) }
    fun SetStandardDeviation_5(amount: Float): Int = checkHresult(abiIDCompositionShadowEffect_5(ptr, amount))
    fun SetColor(color: CPointer<*>?): Int = checkHresult(abiIDCompositionShadowEffect_6(ptr, color))
    fun SetColor(color: CValuesRef<*>?): Int = memScoped { SetColor(color?.getPointer(this)) }
    fun SetRed(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionShadowEffect_7(ptr, animation))
    fun SetRed(animation: CValuesRef<*>?): Int = memScoped { SetRed(animation?.getPointer(this)) }
    fun SetRed_8(amount: Float): Int = checkHresult(abiIDCompositionShadowEffect_8(ptr, amount))
    fun SetGreen(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionShadowEffect_9(ptr, animation))
    fun SetGreen(animation: CValuesRef<*>?): Int = memScoped { SetGreen(animation?.getPointer(this)) }
    fun SetGreen_10(amount: Float): Int = checkHresult(abiIDCompositionShadowEffect_10(ptr, amount))
    fun SetBlue(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionShadowEffect_11(ptr, animation))
    fun SetBlue(animation: CValuesRef<*>?): Int = memScoped { SetBlue(animation?.getPointer(this)) }
    fun SetBlue_12(amount: Float): Int = checkHresult(abiIDCompositionShadowEffect_12(ptr, amount))
    fun SetAlpha(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionShadowEffect_13(ptr, animation))
    fun SetAlpha(animation: CValuesRef<*>?): Int = memScoped { SetAlpha(animation?.getPointer(this)) }
    fun SetAlpha_14(amount: Float): Int = checkHresult(abiIDCompositionShadowEffect_14(ptr, amount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ad18ac0u, 0xcfd2u, 0x4c2fu, 0xbb6296e54fdb6879uL)
    }
}

interface IDCompositionShadowEffectImpl : IDCompositionFilterEffectImpl {
    fun SetStandardDeviation(animation: COpaquePointer?): Int
    fun SetStandardDeviation_5(amount: Float): Int
    fun SetColor(color: COpaquePointer?): Int
    fun SetRed(animation: COpaquePointer?): Int
    fun SetRed_8(amount: Float): Int
    fun SetGreen(animation: COpaquePointer?): Int
    fun SetGreen_10(amount: Float): Int
    fun SetBlue(animation: COpaquePointer?): Int
    fun SetBlue_12(amount: Float): Int
    fun SetAlpha(animation: COpaquePointer?): Int
    fun SetAlpha_14(amount: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ad18ac0u, 0xcfd2u, 0x4c2fu, 0xbb6296e54fdb6879uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4ad18ac0u, 0xcfd2u, 0x4c2fu, 0xbb6296e54fdb6879uL), guidOf(0x30c421d5u, 0x8cb2u, 0x4e9fu, 0xb13337be270d4ac2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDCompositionShadowEffectImpl).SetInput(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionShadowEffectImpl).SetStandardDeviation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionShadowEffectImpl).SetStandardDeviation_5(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionShadowEffectImpl).SetColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionShadowEffectImpl).SetRed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionShadowEffectImpl).SetRed_8(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionShadowEffectImpl).SetGreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionShadowEffectImpl).SetGreen_10(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionShadowEffectImpl).SetBlue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionShadowEffectImpl).SetBlue_12(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionShadowEffectImpl).SetAlpha(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionShadowEffectImpl).SetAlpha_14(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionSkewTransform_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionSkewTransform_4(self: COpaquePointer?, a0: Float): Int = method(self, 4).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionSkewTransform_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionSkewTransform_6(self: COpaquePointer?, a0: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionSkewTransform_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionSkewTransform_8(self: COpaquePointer?, a0: Float): Int = method(self, 8).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionSkewTransform_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionSkewTransform_10(self: COpaquePointer?, a0: Float): Int = method(self, 10).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

open class IDCompositionSkewTransform(ptr: COpaquePointer) : IDCompositionTransform(ptr) {
    fun SetAngleX(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionSkewTransform_3(ptr, animation))
    fun SetAngleX(animation: CValuesRef<*>?): Int = memScoped { SetAngleX(animation?.getPointer(this)) }
    fun SetAngleX_4(angleX: Float): Int = checkHresult(abiIDCompositionSkewTransform_4(ptr, angleX))
    fun SetAngleY(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionSkewTransform_5(ptr, animation))
    fun SetAngleY(animation: CValuesRef<*>?): Int = memScoped { SetAngleY(animation?.getPointer(this)) }
    fun SetAngleY_6(angleY: Float): Int = checkHresult(abiIDCompositionSkewTransform_6(ptr, angleY))
    fun SetCenterX(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionSkewTransform_7(ptr, animation))
    fun SetCenterX(animation: CValuesRef<*>?): Int = memScoped { SetCenterX(animation?.getPointer(this)) }
    fun SetCenterX_8(centerX: Float): Int = checkHresult(abiIDCompositionSkewTransform_8(ptr, centerX))
    fun SetCenterY(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionSkewTransform_9(ptr, animation))
    fun SetCenterY(animation: CValuesRef<*>?): Int = memScoped { SetCenterY(animation?.getPointer(this)) }
    fun SetCenterY_10(centerY: Float): Int = checkHresult(abiIDCompositionSkewTransform_10(ptr, centerY))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe57aa735u, 0xdcdbu, 0x4c72u, 0x9c610591f58889eeuL)
    }
}

interface IDCompositionSkewTransformImpl : IDCompositionTransformImpl {
    fun SetAngleX(animation: COpaquePointer?): Int
    fun SetAngleX_4(angleX: Float): Int
    fun SetAngleY(animation: COpaquePointer?): Int
    fun SetAngleY_6(angleY: Float): Int
    fun SetCenterX(animation: COpaquePointer?): Int
    fun SetCenterX_8(centerX: Float): Int
    fun SetCenterY(animation: COpaquePointer?): Int
    fun SetCenterY_10(centerY: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe57aa735u, 0xdcdbu, 0x4c72u, 0x9c610591f58889eeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe57aa735u, 0xdcdbu, 0x4c72u, 0x9c610591f58889eeuL), guidOf(0xfd55faa7u, 0x37e0u, 0x4c20u, 0x95d29be45bc33f55uL), guidOf(0x71185722u, 0x246bu, 0x41f2u, 0xaad10443f7f4bfc2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionSkewTransformImpl).SetAngleX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionSkewTransformImpl).SetAngleX_4(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionSkewTransformImpl).SetAngleY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionSkewTransformImpl).SetAngleY_6(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionSkewTransformImpl).SetCenterX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionSkewTransformImpl).SetCenterX_8(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionSkewTransformImpl).SetCenterY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionSkewTransformImpl).SetCenterY_10(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionSurface_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIDCompositionSurface_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDCompositionSurface_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDCompositionSurface_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDCompositionSurface_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3)

open class IDCompositionSurface(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BeginDraw(updateRect: CPointer<*>?, iid: CPointer<*>?, updateObject: CPointer<*>?, updateOffset: CPointer<*>?): Int = checkHresult(abiIDCompositionSurface_3(ptr, updateRect, iid, updateObject, updateOffset))
    fun BeginDraw(updateRect: CValuesRef<*>?, iid: CValuesRef<*>?, updateObject: CValuesRef<*>?, updateOffset: CValuesRef<*>?): Int = memScoped { BeginDraw(updateRect?.getPointer(this), iid?.getPointer(this), updateObject?.getPointer(this), updateOffset?.getPointer(this)) }
    fun EndDraw(): Int = checkHresult(abiIDCompositionSurface_4(ptr))
    fun SuspendDraw(): Int = checkHresult(abiIDCompositionSurface_5(ptr))
    fun ResumeDraw(): Int = checkHresult(abiIDCompositionSurface_6(ptr))
    fun Scroll(scrollRect: CPointer<*>?, clipRect: CPointer<*>?, offsetX: Int, offsetY: Int): Int = checkHresult(abiIDCompositionSurface_7(ptr, scrollRect, clipRect, offsetX, offsetY))
    fun Scroll(scrollRect: CValuesRef<*>?, clipRect: CValuesRef<*>?, offsetX: Int, offsetY: Int): Int = memScoped { Scroll(scrollRect?.getPointer(this), clipRect?.getPointer(this), offsetX, offsetY) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb8a4953u, 0x2c99u, 0x4f5au, 0x96f54819027fa3acuL)
    }
}

interface IDCompositionSurfaceImpl {
    fun BeginDraw(updateRect: COpaquePointer?, iid: COpaquePointer?, updateObject: COpaquePointer?, updateOffset: COpaquePointer?): Int
    fun EndDraw(): Int
    fun SuspendDraw(): Int
    fun ResumeDraw(): Int
    fun Scroll(scrollRect: COpaquePointer?, clipRect: COpaquePointer?, offsetX: Int, offsetY: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb8a4953u, 0x2c99u, 0x4f5au, 0x96f54819027fa3acuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb8a4953u, 0x2c99u, 0x4f5au, 0x96f54819027fa3acuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDCompositionSurfaceImpl).BeginDraw(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionSurfaceImpl).EndDraw() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionSurfaceImpl).SuspendDraw() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionSurfaceImpl).ResumeDraw() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int -> implemented(self) { (it as IDCompositionSurfaceImpl).Scroll(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDCompositionSurfaceFactory_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3, address(a4))

private fun abiIDCompositionSurfaceFactory_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3, address(a4))

open class IDCompositionSurfaceFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateSurface(width: UInt, height: UInt, pixelFormat: Int, alphaMode: Int, surface: CPointer<*>?): Int = checkHresult(abiIDCompositionSurfaceFactory_3(ptr, width, height, pixelFormat, alphaMode, surface))
    fun CreateSurface(width: UInt, height: UInt, pixelFormat: Int, alphaMode: Int, surface: CValuesRef<*>?): Int = memScoped { CreateSurface(width, height, pixelFormat, alphaMode, surface?.getPointer(this)) }
    fun CreateVirtualSurface(initialWidth: UInt, initialHeight: UInt, pixelFormat: Int, alphaMode: Int, virtualSurface: CPointer<*>?): Int = checkHresult(abiIDCompositionSurfaceFactory_4(ptr, initialWidth, initialHeight, pixelFormat, alphaMode, virtualSurface))
    fun CreateVirtualSurface(initialWidth: UInt, initialHeight: UInt, pixelFormat: Int, alphaMode: Int, virtualSurface: CValuesRef<*>?): Int = memScoped { CreateVirtualSurface(initialWidth, initialHeight, pixelFormat, alphaMode, virtualSurface?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe334bc12u, 0x3937u, 0x4e02u, 0x85ebfcf4eb30d2c8uL)
    }
}

interface IDCompositionSurfaceFactoryImpl {
    fun CreateSurface(width: UInt, height: UInt, pixelFormat: Int, alphaMode: Int, surface: COpaquePointer?): Int
    fun CreateVirtualSurface(initialWidth: UInt, initialHeight: UInt, pixelFormat: Int, alphaMode: Int, virtualSurface: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe334bc12u, 0x3937u, 0x4e02u, 0x85ebfcf4eb30d2c8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe334bc12u, 0x3937u, 0x4e02u, 0x85ebfcf4eb30d2c8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDCompositionSurfaceFactoryImpl).CreateSurface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IDCompositionSurfaceFactoryImpl).CreateVirtualSurface(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIDCompositionTableTransferEffect_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDCompositionTableTransferEffect_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDCompositionTableTransferEffect_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDCompositionTableTransferEffect_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDCompositionTableTransferEffect_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionTableTransferEffect_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionTableTransferEffect_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionTableTransferEffect_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionTableTransferEffect_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionTableTransferEffect_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDCompositionTableTransferEffect_14(self: COpaquePointer?, a0: UInt, a1: Float): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Float) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIDCompositionTableTransferEffect_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDCompositionTableTransferEffect_16(self: COpaquePointer?, a0: UInt, a1: Float): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Float) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIDCompositionTableTransferEffect_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDCompositionTableTransferEffect_18(self: COpaquePointer?, a0: UInt, a1: Float): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Float) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIDCompositionTableTransferEffect_19(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDCompositionTableTransferEffect_20(self: COpaquePointer?, a0: UInt, a1: Float): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Float) -> Int>>()!!(address(self), a0.toInt(), a1)

open class IDCompositionTableTransferEffect(ptr: COpaquePointer) : IDCompositionFilterEffect(ptr) {
    fun SetRedTable(tableValues: CPointer<*>?, count: UInt): Int = checkHresult(abiIDCompositionTableTransferEffect_4(ptr, tableValues, count))
    fun SetRedTable(tableValues: CValuesRef<*>?, count: UInt): Int = memScoped { SetRedTable(tableValues?.getPointer(this), count) }
    fun SetGreenTable(tableValues: CPointer<*>?, count: UInt): Int = checkHresult(abiIDCompositionTableTransferEffect_5(ptr, tableValues, count))
    fun SetGreenTable(tableValues: CValuesRef<*>?, count: UInt): Int = memScoped { SetGreenTable(tableValues?.getPointer(this), count) }
    fun SetBlueTable(tableValues: CPointer<*>?, count: UInt): Int = checkHresult(abiIDCompositionTableTransferEffect_6(ptr, tableValues, count))
    fun SetBlueTable(tableValues: CValuesRef<*>?, count: UInt): Int = memScoped { SetBlueTable(tableValues?.getPointer(this), count) }
    fun SetAlphaTable(tableValues: CPointer<*>?, count: UInt): Int = checkHresult(abiIDCompositionTableTransferEffect_7(ptr, tableValues, count))
    fun SetAlphaTable(tableValues: CValuesRef<*>?, count: UInt): Int = memScoped { SetAlphaTable(tableValues?.getPointer(this), count) }
    fun SetRedDisable(redDisable: Int): Int = checkHresult(abiIDCompositionTableTransferEffect_8(ptr, redDisable))
    fun SetGreenDisable(greenDisable: Int): Int = checkHresult(abiIDCompositionTableTransferEffect_9(ptr, greenDisable))
    fun SetBlueDisable(blueDisable: Int): Int = checkHresult(abiIDCompositionTableTransferEffect_10(ptr, blueDisable))
    fun SetAlphaDisable(alphaDisable: Int): Int = checkHresult(abiIDCompositionTableTransferEffect_11(ptr, alphaDisable))
    fun SetClampOutput(clampOutput: Int): Int = checkHresult(abiIDCompositionTableTransferEffect_12(ptr, clampOutput))
    fun SetRedTableValue(index: UInt, animation: CPointer<*>?): Int = checkHresult(abiIDCompositionTableTransferEffect_13(ptr, index, animation))
    fun SetRedTableValue(index: UInt, animation: CValuesRef<*>?): Int = memScoped { SetRedTableValue(index, animation?.getPointer(this)) }
    fun SetRedTableValue_14(index: UInt, value0: Float): Int = checkHresult(abiIDCompositionTableTransferEffect_14(ptr, index, value0))
    fun SetGreenTableValue(index: UInt, animation: CPointer<*>?): Int = checkHresult(abiIDCompositionTableTransferEffect_15(ptr, index, animation))
    fun SetGreenTableValue(index: UInt, animation: CValuesRef<*>?): Int = memScoped { SetGreenTableValue(index, animation?.getPointer(this)) }
    fun SetGreenTableValue_16(index: UInt, value0: Float): Int = checkHresult(abiIDCompositionTableTransferEffect_16(ptr, index, value0))
    fun SetBlueTableValue(index: UInt, animation: CPointer<*>?): Int = checkHresult(abiIDCompositionTableTransferEffect_17(ptr, index, animation))
    fun SetBlueTableValue(index: UInt, animation: CValuesRef<*>?): Int = memScoped { SetBlueTableValue(index, animation?.getPointer(this)) }
    fun SetBlueTableValue_18(index: UInt, value0: Float): Int = checkHresult(abiIDCompositionTableTransferEffect_18(ptr, index, value0))
    fun SetAlphaTableValue(index: UInt, animation: CPointer<*>?): Int = checkHresult(abiIDCompositionTableTransferEffect_19(ptr, index, animation))
    fun SetAlphaTableValue(index: UInt, animation: CValuesRef<*>?): Int = memScoped { SetAlphaTableValue(index, animation?.getPointer(this)) }
    fun SetAlphaTableValue_20(index: UInt, value0: Float): Int = checkHresult(abiIDCompositionTableTransferEffect_20(ptr, index, value0))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e82e2u, 0x69c5u, 0x4eb4u, 0xa5f5a7033f5132cduL)
    }
}

interface IDCompositionTableTransferEffectImpl : IDCompositionFilterEffectImpl {
    fun SetRedTable(tableValues: COpaquePointer?, count: UInt): Int
    fun SetGreenTable(tableValues: COpaquePointer?, count: UInt): Int
    fun SetBlueTable(tableValues: COpaquePointer?, count: UInt): Int
    fun SetAlphaTable(tableValues: COpaquePointer?, count: UInt): Int
    fun SetRedDisable(redDisable: Int): Int
    fun SetGreenDisable(greenDisable: Int): Int
    fun SetBlueDisable(blueDisable: Int): Int
    fun SetAlphaDisable(alphaDisable: Int): Int
    fun SetClampOutput(clampOutput: Int): Int
    fun SetRedTableValue(index: UInt, animation: COpaquePointer?): Int
    fun SetRedTableValue_14(index: UInt, value0: Float): Int
    fun SetGreenTableValue(index: UInt, animation: COpaquePointer?): Int
    fun SetGreenTableValue_16(index: UInt, value0: Float): Int
    fun SetBlueTableValue(index: UInt, animation: COpaquePointer?): Int
    fun SetBlueTableValue_18(index: UInt, value0: Float): Int
    fun SetAlphaTableValue(index: UInt, animation: COpaquePointer?): Int
    fun SetAlphaTableValue_20(index: UInt, value0: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e82e2u, 0x69c5u, 0x4eb4u, 0xa5f5a7033f5132cduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e82e2u, 0x69c5u, 0x4eb4u, 0xa5f5a7033f5132cduL), guidOf(0x30c421d5u, 0x8cb2u, 0x4e9fu, 0xb13337be270d4ac2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDCompositionTableTransferEffectImpl).SetInput(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDCompositionTableTransferEffectImpl).SetRedTable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDCompositionTableTransferEffectImpl).SetGreenTable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDCompositionTableTransferEffectImpl).SetBlueTable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDCompositionTableTransferEffectImpl).SetAlphaTable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionTableTransferEffectImpl).SetRedDisable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionTableTransferEffectImpl).SetGreenDisable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionTableTransferEffectImpl).SetBlueDisable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionTableTransferEffectImpl).SetAlphaDisable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionTableTransferEffectImpl).SetClampOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDCompositionTableTransferEffectImpl).SetRedTableValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float -> implemented(self) { (it as IDCompositionTableTransferEffectImpl).SetRedTableValue_14(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDCompositionTableTransferEffectImpl).SetGreenTableValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float -> implemented(self) { (it as IDCompositionTableTransferEffectImpl).SetGreenTableValue_16(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDCompositionTableTransferEffectImpl).SetBlueTableValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float -> implemented(self) { (it as IDCompositionTableTransferEffectImpl).SetBlueTableValue_18(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDCompositionTableTransferEffectImpl).SetAlphaTableValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float -> implemented(self) { (it as IDCompositionTableTransferEffectImpl).SetAlphaTableValue_20(a0, a1) } },
            ))
        }
    }
}

private fun abiIDCompositionTarget_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDCompositionTarget(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetRoot(visual: CPointer<*>?): Int = checkHresult(abiIDCompositionTarget_3(ptr, visual))
    fun SetRoot(visual: CValuesRef<*>?): Int = memScoped { SetRoot(visual?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeacdd04cu, 0x117eu, 0x4e17u, 0x88f4d1b12b0e3d89uL)
    }
}

interface IDCompositionTargetImpl {
    fun SetRoot(visual: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeacdd04cu, 0x117eu, 0x4e17u, 0x88f4d1b12b0e3d89uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeacdd04cu, 0x117eu, 0x4e17u, 0x88f4d1b12b0e3d89uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionTargetImpl).SetRoot(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionTexture_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionTexture_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionTexture_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionTexture_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IDCompositionTexture(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetSourceRect(sourceRect: CPointer<*>?): Int = checkHresult(abiIDCompositionTexture_3(ptr, sourceRect))
    fun SetSourceRect(sourceRect: CValuesRef<*>?): Int = memScoped { SetSourceRect(sourceRect?.getPointer(this)) }
    fun SetColorSpace(colorSpace: Int): Int = checkHresult(abiIDCompositionTexture_4(ptr, colorSpace))
    fun SetAlphaMode(alphaMode: Int): Int = checkHresult(abiIDCompositionTexture_5(ptr, alphaMode))
    fun GetAvailableFence(fenceValue: CPointer<*>?, iid: CPointer<*>?, availableFence: CPointer<*>?): Int = checkHresult(abiIDCompositionTexture_6(ptr, fenceValue, iid, availableFence))
    fun GetAvailableFence(fenceValue: CValuesRef<*>?, iid: CValuesRef<*>?, availableFence: CValuesRef<*>?): Int = memScoped { GetAvailableFence(fenceValue?.getPointer(this), iid?.getPointer(this), availableFence?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x929bb1aau, 0x725fu, 0x433bu, 0xabd7273075a835f2uL)
    }
}

interface IDCompositionTextureImpl {
    fun SetSourceRect(sourceRect: COpaquePointer?): Int
    fun SetColorSpace(colorSpace: Int): Int
    fun SetAlphaMode(alphaMode: Int): Int
    fun GetAvailableFence(fenceValue: COpaquePointer?, iid: COpaquePointer?, availableFence: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x929bb1aau, 0x725fu, 0x433bu, 0xabd7273075a835f2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x929bb1aau, 0x725fu, 0x433bu, 0xabd7273075a835f2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionTextureImpl).SetSourceRect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionTextureImpl).SetColorSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionTextureImpl).SetAlphaMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionTextureImpl).GetAvailableFence(a0, a1, a2) } },
            ))
        }
    }
}

open class IDCompositionTransform(ptr: COpaquePointer) : IDCompositionTransform3D(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd55faa7u, 0x37e0u, 0x4c20u, 0x95d29be45bc33f55uL)
    }
}

interface IDCompositionTransformImpl : IDCompositionTransform3DImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd55faa7u, 0x37e0u, 0x4c20u, 0x95d29be45bc33f55uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfd55faa7u, 0x37e0u, 0x4c20u, 0x95d29be45bc33f55uL), guidOf(0x71185722u, 0x246bu, 0x41f2u, 0xaad10443f7f4bfc2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
            ))
        }
    }
}

open class IDCompositionTransform3D(ptr: COpaquePointer) : IDCompositionEffect(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71185722u, 0x246bu, 0x41f2u, 0xaad10443f7f4bfc2uL)
    }
}

interface IDCompositionTransform3DImpl : IDCompositionEffectImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71185722u, 0x246bu, 0x41f2u, 0xaad10443f7f4bfc2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x71185722u, 0x246bu, 0x41f2u, 0xaad10443f7f4bfc2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
            ))
        }
    }
}

private fun abiIDCompositionTranslateTransform_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionTranslateTransform_4(self: COpaquePointer?, a0: Float): Int = method(self, 4).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionTranslateTransform_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionTranslateTransform_6(self: COpaquePointer?, a0: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

open class IDCompositionTranslateTransform(ptr: COpaquePointer) : IDCompositionTransform(ptr) {
    fun SetOffsetX(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionTranslateTransform_3(ptr, animation))
    fun SetOffsetX(animation: CValuesRef<*>?): Int = memScoped { SetOffsetX(animation?.getPointer(this)) }
    fun SetOffsetX_4(offsetX: Float): Int = checkHresult(abiIDCompositionTranslateTransform_4(ptr, offsetX))
    fun SetOffsetY(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionTranslateTransform_5(ptr, animation))
    fun SetOffsetY(animation: CValuesRef<*>?): Int = memScoped { SetOffsetY(animation?.getPointer(this)) }
    fun SetOffsetY_6(offsetY: Float): Int = checkHresult(abiIDCompositionTranslateTransform_6(ptr, offsetY))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6791122u, 0xc6f0u, 0x417du, 0x8323269e987f5954uL)
    }
}

interface IDCompositionTranslateTransformImpl : IDCompositionTransformImpl {
    fun SetOffsetX(animation: COpaquePointer?): Int
    fun SetOffsetX_4(offsetX: Float): Int
    fun SetOffsetY(animation: COpaquePointer?): Int
    fun SetOffsetY_6(offsetY: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6791122u, 0xc6f0u, 0x417du, 0x8323269e987f5954uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6791122u, 0xc6f0u, 0x417du, 0x8323269e987f5954uL), guidOf(0xfd55faa7u, 0x37e0u, 0x4c20u, 0x95d29be45bc33f55uL), guidOf(0x71185722u, 0x246bu, 0x41f2u, 0xaad10443f7f4bfc2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionTranslateTransformImpl).SetOffsetX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionTranslateTransformImpl).SetOffsetX_4(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionTranslateTransformImpl).SetOffsetY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionTranslateTransformImpl).SetOffsetY_6(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionTranslateTransform3D_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionTranslateTransform3D_4(self: COpaquePointer?, a0: Float): Int = method(self, 4).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionTranslateTransform3D_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionTranslateTransform3D_6(self: COpaquePointer?, a0: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionTranslateTransform3D_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionTranslateTransform3D_8(self: COpaquePointer?, a0: Float): Int = method(self, 8).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

open class IDCompositionTranslateTransform3D(ptr: COpaquePointer) : IDCompositionTransform3D(ptr) {
    fun SetOffsetX(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionTranslateTransform3D_3(ptr, animation))
    fun SetOffsetX(animation: CValuesRef<*>?): Int = memScoped { SetOffsetX(animation?.getPointer(this)) }
    fun SetOffsetX_4(offsetX: Float): Int = checkHresult(abiIDCompositionTranslateTransform3D_4(ptr, offsetX))
    fun SetOffsetY(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionTranslateTransform3D_5(ptr, animation))
    fun SetOffsetY(animation: CValuesRef<*>?): Int = memScoped { SetOffsetY(animation?.getPointer(this)) }
    fun SetOffsetY_6(offsetY: Float): Int = checkHresult(abiIDCompositionTranslateTransform3D_6(ptr, offsetY))
    fun SetOffsetZ(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionTranslateTransform3D_7(ptr, animation))
    fun SetOffsetZ(animation: CValuesRef<*>?): Int = memScoped { SetOffsetZ(animation?.getPointer(this)) }
    fun SetOffsetZ_8(offsetZ: Float): Int = checkHresult(abiIDCompositionTranslateTransform3D_8(ptr, offsetZ))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91636d4bu, 0x9ba1u, 0x4532u, 0xaaf7e3344994d788uL)
    }
}

interface IDCompositionTranslateTransform3DImpl : IDCompositionTransform3DImpl {
    fun SetOffsetX(animation: COpaquePointer?): Int
    fun SetOffsetX_4(offsetX: Float): Int
    fun SetOffsetY(animation: COpaquePointer?): Int
    fun SetOffsetY_6(offsetY: Float): Int
    fun SetOffsetZ(animation: COpaquePointer?): Int
    fun SetOffsetZ_8(offsetZ: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91636d4bu, 0x9ba1u, 0x4532u, 0xaaf7e3344994d788uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x91636d4bu, 0x9ba1u, 0x4532u, 0xaaf7e3344994d788uL), guidOf(0x71185722u, 0x246bu, 0x41f2u, 0xaad10443f7f4bfc2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionTranslateTransform3DImpl).SetOffsetX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionTranslateTransform3DImpl).SetOffsetX_4(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionTranslateTransform3DImpl).SetOffsetY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionTranslateTransform3DImpl).SetOffsetY_6(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionTranslateTransform3DImpl).SetOffsetZ(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionTranslateTransform3DImpl).SetOffsetZ_8(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionTurbulenceEffect_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionTurbulenceEffect_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionTurbulenceEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionTurbulenceEffect_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDCompositionTurbulenceEffect_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDCompositionTurbulenceEffect_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionTurbulenceEffect_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDCompositionTurbulenceEffect(ptr: COpaquePointer) : IDCompositionFilterEffect(ptr) {
    fun SetOffset(offset: CPointer<*>?): Int = checkHresult(abiIDCompositionTurbulenceEffect_4(ptr, offset))
    fun SetOffset(offset: CValuesRef<*>?): Int = memScoped { SetOffset(offset?.getPointer(this)) }
    fun SetBaseFrequency(frequency: CPointer<*>?): Int = checkHresult(abiIDCompositionTurbulenceEffect_5(ptr, frequency))
    fun SetBaseFrequency(frequency: CValuesRef<*>?): Int = memScoped { SetBaseFrequency(frequency?.getPointer(this)) }
    fun SetSize(size: CPointer<*>?): Int = checkHresult(abiIDCompositionTurbulenceEffect_6(ptr, size))
    fun SetSize(size: CValuesRef<*>?): Int = memScoped { SetSize(size?.getPointer(this)) }
    fun SetNumOctaves(numOctaves: UInt): Int = checkHresult(abiIDCompositionTurbulenceEffect_7(ptr, numOctaves))
    fun SetSeed(seed: UInt): Int = checkHresult(abiIDCompositionTurbulenceEffect_8(ptr, seed))
    fun SetNoise(noise: Int): Int = checkHresult(abiIDCompositionTurbulenceEffect_9(ptr, noise))
    fun SetStitchable(stitchable: Int): Int = checkHresult(abiIDCompositionTurbulenceEffect_10(ptr, stitchable))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6a55bdau, 0xc09cu, 0x49f3u, 0x9193a41922c89715uL)
    }
}

interface IDCompositionTurbulenceEffectImpl : IDCompositionFilterEffectImpl {
    fun SetOffset(offset: COpaquePointer?): Int
    fun SetBaseFrequency(frequency: COpaquePointer?): Int
    fun SetSize(size: COpaquePointer?): Int
    fun SetNumOctaves(numOctaves: UInt): Int
    fun SetSeed(seed: UInt): Int
    fun SetNoise(noise: Int): Int
    fun SetStitchable(stitchable: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6a55bdau, 0xc09cu, 0x49f3u, 0x9193a41922c89715uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa6a55bdau, 0xc09cu, 0x49f3u, 0x9193a41922c89715uL), guidOf(0x30c421d5u, 0x8cb2u, 0x4e9fu, 0xb13337be270d4ac2uL), guidOf(0xec81b08fu, 0xbfcbu, 0x4e8du, 0xb193a915587999e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDCompositionTurbulenceEffectImpl).SetInput(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionTurbulenceEffectImpl).SetOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionTurbulenceEffectImpl).SetBaseFrequency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionTurbulenceEffectImpl).SetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDCompositionTurbulenceEffectImpl).SetNumOctaves(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDCompositionTurbulenceEffectImpl).SetSeed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionTurbulenceEffectImpl).SetNoise(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionTurbulenceEffectImpl).SetStitchable(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionVirtualSurface_8(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIDCompositionVirtualSurface_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IDCompositionVirtualSurface(ptr: COpaquePointer) : IDCompositionSurface(ptr) {
    fun Resize(width: UInt, height: UInt): Int = checkHresult(abiIDCompositionVirtualSurface_8(ptr, width, height))
    fun Trim(rectangles: CPointer<*>?, count: UInt): Int = checkHresult(abiIDCompositionVirtualSurface_9(ptr, rectangles, count))
    fun Trim(rectangles: CValuesRef<*>?, count: UInt): Int = memScoped { Trim(rectangles?.getPointer(this), count) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae471c51u, 0x5f53u, 0x4a24u, 0x8d3ed0c39c30b3f0uL)
    }
}

interface IDCompositionVirtualSurfaceImpl : IDCompositionSurfaceImpl {
    fun Resize(width: UInt, height: UInt): Int
    fun Trim(rectangles: COpaquePointer?, count: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae471c51u, 0x5f53u, 0x4a24u, 0x8d3ed0c39c30b3f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xae471c51u, 0x5f53u, 0x4a24u, 0x8d3ed0c39c30b3f0uL), guidOf(0xbb8a4953u, 0x2c99u, 0x4f5au, 0x96f54819027fa3acuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDCompositionVirtualSurfaceImpl).BeginDraw(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionVirtualSurfaceImpl).EndDraw() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionVirtualSurfaceImpl).SuspendDraw() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionVirtualSurfaceImpl).ResumeDraw() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int -> implemented(self) { (it as IDCompositionVirtualSurfaceImpl).Scroll(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDCompositionVirtualSurfaceImpl).Resize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDCompositionVirtualSurfaceImpl).Trim(a0, a1) } },
            ))
        }
    }
}

private fun abiIDCompositionVisual_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionVisual_4(self: COpaquePointer?, a0: Float): Int = method(self, 4).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionVisual_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionVisual_6(self: COpaquePointer?, a0: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionVisual_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionVisual_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionVisual_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionVisual_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionVisual_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionVisual_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionVisual_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionVisual_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionVisual_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionVisual_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIDCompositionVisual_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionVisual_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDCompositionVisual_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDCompositionVisual(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetOffsetX(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionVisual_3(ptr, animation))
    fun SetOffsetX(animation: CValuesRef<*>?): Int = memScoped { SetOffsetX(animation?.getPointer(this)) }
    fun SetOffsetX_4(offsetX: Float): Int = checkHresult(abiIDCompositionVisual_4(ptr, offsetX))
    fun SetOffsetY(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionVisual_5(ptr, animation))
    fun SetOffsetY(animation: CValuesRef<*>?): Int = memScoped { SetOffsetY(animation?.getPointer(this)) }
    fun SetOffsetY_6(offsetY: Float): Int = checkHresult(abiIDCompositionVisual_6(ptr, offsetY))
    fun SetTransform(transform: CPointer<*>?): Int = checkHresult(abiIDCompositionVisual_7(ptr, transform))
    fun SetTransform(transform: CValuesRef<*>?): Int = memScoped { SetTransform(transform?.getPointer(this)) }
    fun SetTransform_8(matrix: CPointer<*>?): Int = checkHresult(abiIDCompositionVisual_8(ptr, matrix))
    fun SetTransform_8(matrix: CValuesRef<*>?): Int = memScoped { SetTransform_8(matrix?.getPointer(this)) }
    fun SetTransformParent(visual: CPointer<*>?): Int = checkHresult(abiIDCompositionVisual_9(ptr, visual))
    fun SetTransformParent(visual: CValuesRef<*>?): Int = memScoped { SetTransformParent(visual?.getPointer(this)) }
    fun SetEffect(effect: CPointer<*>?): Int = checkHresult(abiIDCompositionVisual_10(ptr, effect))
    fun SetEffect(effect: CValuesRef<*>?): Int = memScoped { SetEffect(effect?.getPointer(this)) }
    fun SetBitmapInterpolationMode(interpolationMode: Int): Int = checkHresult(abiIDCompositionVisual_11(ptr, interpolationMode))
    fun SetBorderMode(borderMode: Int): Int = checkHresult(abiIDCompositionVisual_12(ptr, borderMode))
    fun SetClip(clip: CPointer<*>?): Int = checkHresult(abiIDCompositionVisual_13(ptr, clip))
    fun SetClip(clip: CValuesRef<*>?): Int = memScoped { SetClip(clip?.getPointer(this)) }
    fun SetClip_14(rect: CPointer<*>?): Int = checkHresult(abiIDCompositionVisual_14(ptr, rect))
    fun SetClip_14(rect: CValuesRef<*>?): Int = memScoped { SetClip_14(rect?.getPointer(this)) }
    fun SetContent(content: CPointer<*>?): Int = checkHresult(abiIDCompositionVisual_15(ptr, content))
    fun SetContent(content: CValuesRef<*>?): Int = memScoped { SetContent(content?.getPointer(this)) }
    fun AddVisual(visual: CPointer<*>?, insertAbove: Int, referenceVisual: CPointer<*>?): Int = checkHresult(abiIDCompositionVisual_16(ptr, visual, insertAbove, referenceVisual))
    fun AddVisual(visual: CValuesRef<*>?, insertAbove: Int, referenceVisual: CValuesRef<*>?): Int = memScoped { AddVisual(visual?.getPointer(this), insertAbove, referenceVisual?.getPointer(this)) }
    fun RemoveVisual(visual: CPointer<*>?): Int = checkHresult(abiIDCompositionVisual_17(ptr, visual))
    fun RemoveVisual(visual: CValuesRef<*>?): Int = memScoped { RemoveVisual(visual?.getPointer(this)) }
    fun RemoveAllVisuals(): Int = checkHresult(abiIDCompositionVisual_18(ptr))
    fun SetCompositeMode(compositeMode: Int): Int = checkHresult(abiIDCompositionVisual_19(ptr, compositeMode))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d93059du, 0x97bu, 0x4651u, 0x9a60f0f25116e2f3uL)
    }
}

interface IDCompositionVisualImpl {
    fun SetOffsetX(animation: COpaquePointer?): Int
    fun SetOffsetX_4(offsetX: Float): Int
    fun SetOffsetY(animation: COpaquePointer?): Int
    fun SetOffsetY_6(offsetY: Float): Int
    fun SetTransform(transform: COpaquePointer?): Int
    fun SetTransform_8(matrix: COpaquePointer?): Int
    fun SetTransformParent(visual: COpaquePointer?): Int
    fun SetEffect(effect: COpaquePointer?): Int
    fun SetBitmapInterpolationMode(interpolationMode: Int): Int
    fun SetBorderMode(borderMode: Int): Int
    fun SetClip(clip: COpaquePointer?): Int
    fun SetClip_14(rect: COpaquePointer?): Int
    fun SetContent(content: COpaquePointer?): Int
    fun AddVisual(visual: COpaquePointer?, insertAbove: Int, referenceVisual: COpaquePointer?): Int
    fun RemoveVisual(visual: COpaquePointer?): Int
    fun RemoveAllVisuals(): Int
    fun SetCompositeMode(compositeMode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d93059du, 0x97bu, 0x4651u, 0x9a60f0f25116e2f3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4d93059du, 0x97bu, 0x4651u, 0x9a60f0f25116e2f3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualImpl).SetOffsetX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionVisualImpl).SetOffsetX_4(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualImpl).SetOffsetY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionVisualImpl).SetOffsetY_6(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualImpl).SetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualImpl).SetTransform_8(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualImpl).SetTransformParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualImpl).SetEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisualImpl).SetBitmapInterpolationMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisualImpl).SetBorderMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualImpl).SetClip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualImpl).SetClip_14(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualImpl).SetContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualImpl).AddVisual(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualImpl).RemoveVisual(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualImpl).RemoveAllVisuals() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisualImpl).SetCompositeMode(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionVisual2_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionVisual2_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDCompositionVisual2(ptr: COpaquePointer) : IDCompositionVisual(ptr) {
    fun SetOpacityMode(mode: Int): Int = checkHresult(abiIDCompositionVisual2_20(ptr, mode))
    fun SetBackFaceVisibility(visibility: Int): Int = checkHresult(abiIDCompositionVisual2_21(ptr, visibility))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8de1639u, 0x4331u, 0x4b26u, 0xbc5f6a321d347a85uL)
    }
}

interface IDCompositionVisual2Impl : IDCompositionVisualImpl {
    fun SetOpacityMode(mode: Int): Int
    fun SetBackFaceVisibility(visibility: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8de1639u, 0x4331u, 0x4b26u, 0xbc5f6a321d347a85uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe8de1639u, 0x4331u, 0x4b26u, 0xbc5f6a321d347a85uL), guidOf(0x4d93059du, 0x97bu, 0x4651u, 0x9a60f0f25116e2f3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual2Impl).SetOffsetX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionVisual2Impl).SetOffsetX_4(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual2Impl).SetOffsetY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionVisual2Impl).SetOffsetY_6(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual2Impl).SetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual2Impl).SetTransform_8(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual2Impl).SetTransformParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual2Impl).SetEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisual2Impl).SetBitmapInterpolationMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisual2Impl).SetBorderMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual2Impl).SetClip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual2Impl).SetClip_14(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual2Impl).SetContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual2Impl).AddVisual(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual2Impl).RemoveVisual(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual2Impl).RemoveAllVisuals() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisual2Impl).SetCompositeMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisual2Impl).SetOpacityMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisual2Impl).SetBackFaceVisibility(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionVisual3_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionVisual3_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionVisual3_28(self: COpaquePointer?, a0: Float): Int = method(self, 28).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionVisual3_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionVisual3_30(self: COpaquePointer?, a0: Float): Int = method(self, 30).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIDCompositionVisual3_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionVisual3_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionVisual3_33(self: COpaquePointer?, a0: Int): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IDCompositionVisual3(ptr: COpaquePointer) : IDCompositionVisualDebug(ptr) {
    fun SetDepthMode(mode: Int): Int = checkHresult(abiIDCompositionVisual3_26(ptr, mode))
    fun SetOffsetZ(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionVisual3_27(ptr, animation))
    fun SetOffsetZ(animation: CValuesRef<*>?): Int = memScoped { SetOffsetZ(animation?.getPointer(this)) }
    fun SetOffsetZ_28(offsetZ: Float): Int = checkHresult(abiIDCompositionVisual3_28(ptr, offsetZ))
    fun SetOpacity(animation: CPointer<*>?): Int = checkHresult(abiIDCompositionVisual3_29(ptr, animation))
    fun SetOpacity(animation: CValuesRef<*>?): Int = memScoped { SetOpacity(animation?.getPointer(this)) }
    fun SetOpacity_30(opacity: Float): Int = checkHresult(abiIDCompositionVisual3_30(ptr, opacity))
    fun SetTransform_31(transform: CPointer<*>?): Int = checkHresult(abiIDCompositionVisual3_31(ptr, transform))
    fun SetTransform_31(transform: CValuesRef<*>?): Int = memScoped { SetTransform_31(transform?.getPointer(this)) }
    fun SetTransform_32(matrix: CPointer<*>?): Int = checkHresult(abiIDCompositionVisual3_32(ptr, matrix))
    fun SetTransform_32(matrix: CValuesRef<*>?): Int = memScoped { SetTransform_32(matrix?.getPointer(this)) }
    fun SetVisible(visible: Int): Int = checkHresult(abiIDCompositionVisual3_33(ptr, visible))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2775f462u, 0xb6c1u, 0x4015u, 0xb0beb3e7d6a4976duL)
    }
}

interface IDCompositionVisual3Impl : IDCompositionVisualDebugImpl {
    fun SetDepthMode(mode: Int): Int
    fun SetOffsetZ(animation: COpaquePointer?): Int
    fun SetOffsetZ_28(offsetZ: Float): Int
    fun SetOpacity(animation: COpaquePointer?): Int
    fun SetOpacity_30(opacity: Float): Int
    fun SetTransform_31(transform: COpaquePointer?): Int
    fun SetTransform_32(matrix: COpaquePointer?): Int
    fun SetVisible(visible: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2775f462u, 0xb6c1u, 0x4015u, 0xb0beb3e7d6a4976duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2775f462u, 0xb6c1u, 0x4015u, 0xb0beb3e7d6a4976duL), guidOf(0xfed2b808u, 0x5eb4u, 0x43a0u, 0xaea335f65280f91buL), guidOf(0xe8de1639u, 0x4331u, 0x4b26u, 0xbc5f6a321d347a85uL), guidOf(0x4d93059du, 0x97bu, 0x4651u, 0x9a60f0f25116e2f3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).SetOffsetX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionVisual3Impl).SetOffsetX_4(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).SetOffsetY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionVisual3Impl).SetOffsetY_6(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).SetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).SetTransform_8(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).SetTransformParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).SetEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisual3Impl).SetBitmapInterpolationMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisual3Impl).SetBorderMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).SetClip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).SetClip_14(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).SetContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).AddVisual(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).RemoveVisual(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).RemoveAllVisuals() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisual3Impl).SetCompositeMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisual3Impl).SetOpacityMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisual3Impl).SetBackFaceVisibility(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).EnableHeatMap(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).DisableHeatMap() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).EnableRedrawRegions() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).DisableRedrawRegions() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisual3Impl).SetDepthMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).SetOffsetZ(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionVisual3Impl).SetOffsetZ_28(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).SetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionVisual3Impl).SetOpacity_30(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).SetTransform_31(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisual3Impl).SetTransform_32(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisual3Impl).SetVisible(a0) } },
            ))
        }
    }
}

private fun abiIDCompositionVisualDebug_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDCompositionVisualDebug_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDCompositionVisualDebug_24(self: COpaquePointer?): Int = method(self, 24).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDCompositionVisualDebug_25(self: COpaquePointer?): Int = method(self, 25).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDCompositionVisualDebug(ptr: COpaquePointer) : IDCompositionVisual2(ptr) {
    fun EnableHeatMap(color: CPointer<*>?): Int = checkHresult(abiIDCompositionVisualDebug_22(ptr, color))
    fun EnableHeatMap(color: CValuesRef<*>?): Int = memScoped { EnableHeatMap(color?.getPointer(this)) }
    fun DisableHeatMap(): Int = checkHresult(abiIDCompositionVisualDebug_23(ptr))
    fun EnableRedrawRegions(): Int = checkHresult(abiIDCompositionVisualDebug_24(ptr))
    fun DisableRedrawRegions(): Int = checkHresult(abiIDCompositionVisualDebug_25(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfed2b808u, 0x5eb4u, 0x43a0u, 0xaea335f65280f91buL)
    }
}

interface IDCompositionVisualDebugImpl : IDCompositionVisual2Impl {
    fun EnableHeatMap(color: COpaquePointer?): Int
    fun DisableHeatMap(): Int
    fun EnableRedrawRegions(): Int
    fun DisableRedrawRegions(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfed2b808u, 0x5eb4u, 0x43a0u, 0xaea335f65280f91buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfed2b808u, 0x5eb4u, 0x43a0u, 0xaea335f65280f91buL), guidOf(0xe8de1639u, 0x4331u, 0x4b26u, 0xbc5f6a321d347a85uL), guidOf(0x4d93059du, 0x97bu, 0x4651u, 0x9a60f0f25116e2f3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualDebugImpl).SetOffsetX(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionVisualDebugImpl).SetOffsetX_4(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualDebugImpl).SetOffsetY(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IDCompositionVisualDebugImpl).SetOffsetY_6(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualDebugImpl).SetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualDebugImpl).SetTransform_8(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualDebugImpl).SetTransformParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualDebugImpl).SetEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisualDebugImpl).SetBitmapInterpolationMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisualDebugImpl).SetBorderMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualDebugImpl).SetClip(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualDebugImpl).SetClip_14(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualDebugImpl).SetContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualDebugImpl).AddVisual(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualDebugImpl).RemoveVisual(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualDebugImpl).RemoveAllVisuals() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisualDebugImpl).SetCompositeMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisualDebugImpl).SetOpacityMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDCompositionVisualDebugImpl).SetBackFaceVisibility(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualDebugImpl).EnableHeatMap(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualDebugImpl).DisableHeatMap() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualDebugImpl).EnableRedrawRegions() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDCompositionVisualDebugImpl).DisableRedrawRegions() } },
            ))
        }
    }
}

