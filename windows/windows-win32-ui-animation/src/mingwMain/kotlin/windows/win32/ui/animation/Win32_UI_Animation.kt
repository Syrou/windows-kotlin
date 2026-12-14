@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.animation

import kotlinx.cinterop.*
import windows.runtime.*

const val UI_ANIMATION_SECONDS_EVENTUALLY: Int = -1

const val UI_ANIMATION_REPEAT_INDEFINITELY: Int = -1

const val UI_ANIMATION_REPEAT_INDEFINITELY_CONCLUDE_AT_END: Int = -1

const val UI_ANIMATION_REPEAT_INDEFINITELY_CONCLUDE_AT_START: Int = -2

const val UI_ANIMATION_SECONDS_INFINITE: Int = -1

private fun abiIUIAnimationInterpolator_3(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 3).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiIUIAnimationInterpolator_4(self: COpaquePointer?, a0: Double): Int = method(self, 4).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationInterpolator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationInterpolator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationInterpolator_7(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAnimationInterpolator_8(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAnimationInterpolator_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IUIAnimationInterpolator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetInitialValueAndVelocity(initialValue: Double, initialVelocity: Double): Int = checkHresult(abiIUIAnimationInterpolator_3(ptr, initialValue, initialVelocity))
    fun SetDuration(duration: Double): Int = checkHresult(abiIUIAnimationInterpolator_4(ptr, duration))
    fun GetDuration(duration: CPointer<*>?): Int = checkHresult(abiIUIAnimationInterpolator_5(ptr, duration))
    fun GetDuration(duration: CValuesRef<*>?): Int = memScoped { GetDuration(duration?.getPointer(this)) }
    fun GetFinalValue(value0: CPointer<*>?): Int = checkHresult(abiIUIAnimationInterpolator_6(ptr, value0))
    fun GetFinalValue(value0: CValuesRef<*>?): Int = memScoped { GetFinalValue(value0?.getPointer(this)) }
    fun InterpolateValue(offset: Double, value0: CPointer<*>?): Int = checkHresult(abiIUIAnimationInterpolator_7(ptr, offset, value0))
    fun InterpolateValue(offset: Double, value0: CValuesRef<*>?): Int = memScoped { InterpolateValue(offset, value0?.getPointer(this)) }
    fun InterpolateVelocity(offset: Double, velocity: CPointer<*>?): Int = checkHresult(abiIUIAnimationInterpolator_8(ptr, offset, velocity))
    fun InterpolateVelocity(offset: Double, velocity: CValuesRef<*>?): Int = memScoped { InterpolateVelocity(offset, velocity?.getPointer(this)) }
    fun GetDependencies(initialValueDependencies: CPointer<*>?, initialVelocityDependencies: CPointer<*>?, durationDependencies: CPointer<*>?): Int = checkHresult(abiIUIAnimationInterpolator_9(ptr, initialValueDependencies, initialVelocityDependencies, durationDependencies))
    fun GetDependencies(initialValueDependencies: CValuesRef<*>?, initialVelocityDependencies: CValuesRef<*>?, durationDependencies: CValuesRef<*>?): Int = memScoped { GetDependencies(initialValueDependencies?.getPointer(this), initialVelocityDependencies?.getPointer(this), durationDependencies?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7815cbbau, 0xddf7u, 0x478cu, 0xa46c7b6c738b7978uL)
    }
}

interface IUIAnimationInterpolatorImpl {
    fun SetInitialValueAndVelocity(initialValue: Double, initialVelocity: Double): Int
    fun SetDuration(duration: Double): Int
    fun GetDuration(duration: COpaquePointer?): Int
    fun GetFinalValue(value0: COpaquePointer?): Int
    fun InterpolateValue(offset: Double, value0: COpaquePointer?): Int
    fun InterpolateVelocity(offset: Double, velocity: COpaquePointer?): Int
    fun GetDependencies(initialValueDependencies: COpaquePointer?, initialVelocityDependencies: COpaquePointer?, durationDependencies: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7815cbbau, 0xddf7u, 0x478cu, 0xa46c7b6c738b7978uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7815cbbau, 0xddf7u, 0x478cu, 0xa46c7b6c738b7978uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double -> implemented(self) { (it as IUIAnimationInterpolatorImpl).SetInitialValueAndVelocity(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationInterpolatorImpl).SetDuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationInterpolatorImpl).GetDuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationInterpolatorImpl).GetFinalValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationInterpolatorImpl).InterpolateValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationInterpolatorImpl).InterpolateVelocity(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAnimationInterpolatorImpl).GetDependencies(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUIAnimationInterpolator2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationInterpolator2_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIUIAnimationInterpolator2_5(self: COpaquePointer?, a0: Double): Int = method(self, 5).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationInterpolator2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationInterpolator2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUIAnimationInterpolator2_8(self: COpaquePointer?, a0: Double, a1: CPointer<*>?, a2: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Double, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

private fun abiIUIAnimationInterpolator2_9(self: COpaquePointer?, a0: Double, a1: CPointer<*>?, a2: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Double, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

private fun abiIUIAnimationInterpolator2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUIAnimationInterpolator2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IUIAnimationInterpolator2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDimension(dimension: CPointer<*>?): Int = checkHresult(abiIUIAnimationInterpolator2_3(ptr, dimension))
    fun GetDimension(dimension: CValuesRef<*>?): Int = memScoped { GetDimension(dimension?.getPointer(this)) }
    fun SetInitialValueAndVelocity(initialValue: CPointer<*>?, initialVelocity: CPointer<*>?, cDimension: UInt): Int = checkHresult(abiIUIAnimationInterpolator2_4(ptr, initialValue, initialVelocity, cDimension))
    fun SetInitialValueAndVelocity(initialValue: CValuesRef<*>?, initialVelocity: CValuesRef<*>?, cDimension: UInt): Int = memScoped { SetInitialValueAndVelocity(initialValue?.getPointer(this), initialVelocity?.getPointer(this), cDimension) }
    fun SetDuration(duration: Double): Int = checkHresult(abiIUIAnimationInterpolator2_5(ptr, duration))
    fun GetDuration(duration: CPointer<*>?): Int = checkHresult(abiIUIAnimationInterpolator2_6(ptr, duration))
    fun GetDuration(duration: CValuesRef<*>?): Int = memScoped { GetDuration(duration?.getPointer(this)) }
    fun GetFinalValue(value0: CPointer<*>?, cDimension: UInt): Int = checkHresult(abiIUIAnimationInterpolator2_7(ptr, value0, cDimension))
    fun GetFinalValue(value0: CValuesRef<*>?, cDimension: UInt): Int = memScoped { GetFinalValue(value0?.getPointer(this), cDimension) }
    fun InterpolateValue(offset: Double, value0: CPointer<*>?, cDimension: UInt): Int = checkHresult(abiIUIAnimationInterpolator2_8(ptr, offset, value0, cDimension))
    fun InterpolateValue(offset: Double, value0: CValuesRef<*>?, cDimension: UInt): Int = memScoped { InterpolateValue(offset, value0?.getPointer(this), cDimension) }
    fun InterpolateVelocity(offset: Double, velocity: CPointer<*>?, cDimension: UInt): Int = checkHresult(abiIUIAnimationInterpolator2_9(ptr, offset, velocity, cDimension))
    fun InterpolateVelocity(offset: Double, velocity: CValuesRef<*>?, cDimension: UInt): Int = memScoped { InterpolateVelocity(offset, velocity?.getPointer(this), cDimension) }
    fun GetPrimitiveInterpolation(interpolation: CPointer<*>?, cDimension: UInt): Int = checkHresult(abiIUIAnimationInterpolator2_10(ptr, interpolation, cDimension))
    fun GetPrimitiveInterpolation(interpolation: CValuesRef<*>?, cDimension: UInt): Int = memScoped { GetPrimitiveInterpolation(interpolation?.getPointer(this), cDimension) }
    fun GetDependencies(initialValueDependencies: CPointer<*>?, initialVelocityDependencies: CPointer<*>?, durationDependencies: CPointer<*>?): Int = checkHresult(abiIUIAnimationInterpolator2_11(ptr, initialValueDependencies, initialVelocityDependencies, durationDependencies))
    fun GetDependencies(initialValueDependencies: CValuesRef<*>?, initialVelocityDependencies: CValuesRef<*>?, durationDependencies: CValuesRef<*>?): Int = memScoped { GetDependencies(initialValueDependencies?.getPointer(this), initialVelocityDependencies?.getPointer(this), durationDependencies?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea76aff8u, 0xea22u, 0x4a23u, 0xa0efa6a966703518uL)
    }
}

interface IUIAnimationInterpolator2Impl {
    fun GetDimension(dimension: COpaquePointer?): Int
    fun SetInitialValueAndVelocity(initialValue: COpaquePointer?, initialVelocity: COpaquePointer?, cDimension: UInt): Int
    fun SetDuration(duration: Double): Int
    fun GetDuration(duration: COpaquePointer?): Int
    fun GetFinalValue(value0: COpaquePointer?, cDimension: UInt): Int
    fun InterpolateValue(offset: Double, value0: COpaquePointer?, cDimension: UInt): Int
    fun InterpolateVelocity(offset: Double, velocity: COpaquePointer?, cDimension: UInt): Int
    fun GetPrimitiveInterpolation(interpolation: COpaquePointer?, cDimension: UInt): Int
    fun GetDependencies(initialValueDependencies: COpaquePointer?, initialVelocityDependencies: COpaquePointer?, durationDependencies: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea76aff8u, 0xea22u, 0x4a23u, 0xa0efa6a966703518uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xea76aff8u, 0xea22u, 0x4a23u, 0xa0efa6a966703518uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationInterpolator2Impl).GetDimension(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IUIAnimationInterpolator2Impl).SetInitialValueAndVelocity(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationInterpolator2Impl).SetDuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationInterpolator2Impl).GetDuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUIAnimationInterpolator2Impl).GetFinalValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IUIAnimationInterpolator2Impl).InterpolateValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IUIAnimationInterpolator2Impl).InterpolateVelocity(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUIAnimationInterpolator2Impl).GetPrimitiveInterpolation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAnimationInterpolator2Impl).GetDependencies(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUIAnimationLoopIterationChangeHandler2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: UInt, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toInt(), a3.toInt())

open class IUIAnimationLoopIterationChangeHandler2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnLoopIterationChanged(storyboard: CPointer<*>?, id: ULong, newIterationCount: UInt, oldIterationCount: UInt): Int = checkHresult(abiIUIAnimationLoopIterationChangeHandler2_3(ptr, storyboard, id, newIterationCount, oldIterationCount))
    fun OnLoopIterationChanged(storyboard: CValuesRef<*>?, id: ULong, newIterationCount: UInt, oldIterationCount: UInt): Int = memScoped { OnLoopIterationChanged(storyboard?.getPointer(this), id, newIterationCount, oldIterationCount) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d3b15a4u, 0x4762u, 0x47abu, 0xa030b23221df3ae0uL)
    }
}

interface IUIAnimationLoopIterationChangeHandler2Impl {
    fun OnLoopIterationChanged(storyboard: COpaquePointer?, id: ULong, newIterationCount: UInt, oldIterationCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d3b15a4u, 0x4762u, 0x47abu, 0xa030b23221df3ae0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2d3b15a4u, 0x4762u, 0x47abu, 0xa030b23221df3ae0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: UInt, a3: UInt -> implemented(self) { (it as IUIAnimationLoopIterationChangeHandler2Impl).OnLoopIterationChanged(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIUIAnimationManager_3(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAnimationManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Double): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Double) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIUIAnimationManager_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationManager_6(self: COpaquePointer?, a0: Double): Int = method(self, 6).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationManager_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAnimationManager_8(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAnimationManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIUIAnimationManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIUIAnimationManager_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationManager_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationManager_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAnimationManager_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAnimationManager_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationManager_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationManager_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationManager_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationManager_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationManager_20(self: COpaquePointer?, a0: Double): Int = method(self, 20).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationManager_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IUIAnimationManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateAnimationVariable(initialValue: Double, variable: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager_3(ptr, initialValue, variable))
    fun CreateAnimationVariable(initialValue: Double, variable: CValuesRef<*>?): Int = memScoped { CreateAnimationVariable(initialValue, variable?.getPointer(this)) }
    fun ScheduleTransition(variable: CPointer<*>?, transition: CPointer<*>?, timeNow: Double): Int = checkHresult(abiIUIAnimationManager_4(ptr, variable, transition, timeNow))
    fun ScheduleTransition(variable: CValuesRef<*>?, transition: CValuesRef<*>?, timeNow: Double): Int = memScoped { ScheduleTransition(variable?.getPointer(this), transition?.getPointer(this), timeNow) }
    fun CreateStoryboard(storyboard: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager_5(ptr, storyboard))
    fun CreateStoryboard(storyboard: CValuesRef<*>?): Int = memScoped { CreateStoryboard(storyboard?.getPointer(this)) }
    fun FinishAllStoryboards(completionDeadline: Double): Int = checkHresult(abiIUIAnimationManager_6(ptr, completionDeadline))
    fun AbandonAllStoryboards(): Int = checkHresult(abiIUIAnimationManager_7(ptr))
    fun Update(timeNow: Double, updateResult: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager_8(ptr, timeNow, updateResult))
    fun Update(timeNow: Double, updateResult: CValuesRef<*>?): Int = memScoped { Update(timeNow, updateResult?.getPointer(this)) }
    fun GetVariableFromTag(`object`: CPointer<*>?, id: UInt, variable: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager_9(ptr, `object`, id, variable))
    fun GetVariableFromTag(`object`: CValuesRef<*>?, id: UInt, variable: CValuesRef<*>?): Int = memScoped { GetVariableFromTag(`object`?.getPointer(this), id, variable?.getPointer(this)) }
    fun GetStoryboardFromTag(`object`: CPointer<*>?, id: UInt, storyboard: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager_10(ptr, `object`, id, storyboard))
    fun GetStoryboardFromTag(`object`: CValuesRef<*>?, id: UInt, storyboard: CValuesRef<*>?): Int = memScoped { GetStoryboardFromTag(`object`?.getPointer(this), id, storyboard?.getPointer(this)) }
    fun GetStatus(status: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager_11(ptr, status))
    fun GetStatus(status: CValuesRef<*>?): Int = memScoped { GetStatus(status?.getPointer(this)) }
    fun SetAnimationMode(mode: Int): Int = checkHresult(abiIUIAnimationManager_12(ptr, mode))
    fun Pause(): Int = checkHresult(abiIUIAnimationManager_13(ptr))
    fun Resume(): Int = checkHresult(abiIUIAnimationManager_14(ptr))
    fun SetManagerEventHandler(handler0: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager_15(ptr, handler0))
    fun SetManagerEventHandler(handler0: CValuesRef<*>?): Int = memScoped { SetManagerEventHandler(handler0?.getPointer(this)) }
    fun SetCancelPriorityComparison(comparison: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager_16(ptr, comparison))
    fun SetCancelPriorityComparison(comparison: CValuesRef<*>?): Int = memScoped { SetCancelPriorityComparison(comparison?.getPointer(this)) }
    fun SetTrimPriorityComparison(comparison: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager_17(ptr, comparison))
    fun SetTrimPriorityComparison(comparison: CValuesRef<*>?): Int = memScoped { SetTrimPriorityComparison(comparison?.getPointer(this)) }
    fun SetCompressPriorityComparison(comparison: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager_18(ptr, comparison))
    fun SetCompressPriorityComparison(comparison: CValuesRef<*>?): Int = memScoped { SetCompressPriorityComparison(comparison?.getPointer(this)) }
    fun SetConcludePriorityComparison(comparison: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager_19(ptr, comparison))
    fun SetConcludePriorityComparison(comparison: CValuesRef<*>?): Int = memScoped { SetConcludePriorityComparison(comparison?.getPointer(this)) }
    fun SetDefaultLongestAcceptableDelay(delay: Double): Int = checkHresult(abiIUIAnimationManager_20(ptr, delay))
    fun Shutdown(): Int = checkHresult(abiIUIAnimationManager_21(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9169896cu, 0xac8du, 0x4e7du, 0x94e567fa4dc2f2e8uL)
    }
}

interface IUIAnimationManagerImpl {
    fun CreateAnimationVariable(initialValue: Double, variable: COpaquePointer?): Int
    fun ScheduleTransition(variable: COpaquePointer?, transition: COpaquePointer?, timeNow: Double): Int
    fun CreateStoryboard(storyboard: COpaquePointer?): Int
    fun FinishAllStoryboards(completionDeadline: Double): Int
    fun AbandonAllStoryboards(): Int
    fun Update(timeNow: Double, updateResult: COpaquePointer?): Int
    fun GetVariableFromTag(`object`: COpaquePointer?, id: UInt, variable: COpaquePointer?): Int
    fun GetStoryboardFromTag(`object`: COpaquePointer?, id: UInt, storyboard: COpaquePointer?): Int
    fun GetStatus(status: COpaquePointer?): Int
    fun SetAnimationMode(mode: Int): Int
    fun Pause(): Int
    fun Resume(): Int
    fun SetManagerEventHandler(handler0: COpaquePointer?): Int
    fun SetCancelPriorityComparison(comparison: COpaquePointer?): Int
    fun SetTrimPriorityComparison(comparison: COpaquePointer?): Int
    fun SetCompressPriorityComparison(comparison: COpaquePointer?): Int
    fun SetConcludePriorityComparison(comparison: COpaquePointer?): Int
    fun SetDefaultLongestAcceptableDelay(delay: Double): Int
    fun Shutdown(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9169896cu, 0xac8du, 0x4e7du, 0x94e567fa4dc2f2e8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9169896cu, 0xac8du, 0x4e7du, 0x94e567fa4dc2f2e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationManagerImpl).CreateAnimationVariable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Double -> implemented(self) { (it as IUIAnimationManagerImpl).ScheduleTransition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationManagerImpl).CreateStoryboard(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationManagerImpl).FinishAllStoryboards(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationManagerImpl).AbandonAllStoryboards() } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationManagerImpl).Update(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUIAnimationManagerImpl).GetVariableFromTag(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUIAnimationManagerImpl).GetStoryboardFromTag(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationManagerImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAnimationManagerImpl).SetAnimationMode(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationManagerImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationManagerImpl).Resume() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationManagerImpl).SetManagerEventHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationManagerImpl).SetCancelPriorityComparison(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationManagerImpl).SetTrimPriorityComparison(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationManagerImpl).SetCompressPriorityComparison(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationManagerImpl).SetConcludePriorityComparison(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationManagerImpl).SetDefaultLongestAcceptableDelay(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationManagerImpl).Shutdown() } },
            ))
        }
    }
}

private fun abiIUIAnimationManager2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIUIAnimationManager2_4(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAnimationManager2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Double): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Double) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIUIAnimationManager2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationManager2_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationManager2_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAnimationManager2_9(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAnimationManager2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIUIAnimationManager2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIUIAnimationManager2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationManager2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationManager2_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationManager2_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAnimationManager2_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAnimationManager2_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIUIAnimationManager2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationManager2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationManager2_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationManager2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationManager2_22(self: COpaquePointer?, a0: Double): Int = method(self, 22).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationManager2_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IUIAnimationManager2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateAnimationVectorVariable(initialValue: CPointer<*>?, cDimension: UInt, variable: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager2_3(ptr, initialValue, cDimension, variable))
    fun CreateAnimationVectorVariable(initialValue: CValuesRef<*>?, cDimension: UInt, variable: CValuesRef<*>?): Int = memScoped { CreateAnimationVectorVariable(initialValue?.getPointer(this), cDimension, variable?.getPointer(this)) }
    fun CreateAnimationVariable(initialValue: Double, variable: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager2_4(ptr, initialValue, variable))
    fun CreateAnimationVariable(initialValue: Double, variable: CValuesRef<*>?): Int = memScoped { CreateAnimationVariable(initialValue, variable?.getPointer(this)) }
    fun ScheduleTransition(variable: CPointer<*>?, transition: CPointer<*>?, timeNow: Double): Int = checkHresult(abiIUIAnimationManager2_5(ptr, variable, transition, timeNow))
    fun ScheduleTransition(variable: CValuesRef<*>?, transition: CValuesRef<*>?, timeNow: Double): Int = memScoped { ScheduleTransition(variable?.getPointer(this), transition?.getPointer(this), timeNow) }
    fun CreateStoryboard(storyboard: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager2_6(ptr, storyboard))
    fun CreateStoryboard(storyboard: CValuesRef<*>?): Int = memScoped { CreateStoryboard(storyboard?.getPointer(this)) }
    fun FinishAllStoryboards(completionDeadline: Double): Int = checkHresult(abiIUIAnimationManager2_7(ptr, completionDeadline))
    fun AbandonAllStoryboards(): Int = checkHresult(abiIUIAnimationManager2_8(ptr))
    fun Update(timeNow: Double, updateResult: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager2_9(ptr, timeNow, updateResult))
    fun Update(timeNow: Double, updateResult: CValuesRef<*>?): Int = memScoped { Update(timeNow, updateResult?.getPointer(this)) }
    fun GetVariableFromTag(`object`: CPointer<*>?, id: UInt, variable: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager2_10(ptr, `object`, id, variable))
    fun GetVariableFromTag(`object`: CValuesRef<*>?, id: UInt, variable: CValuesRef<*>?): Int = memScoped { GetVariableFromTag(`object`?.getPointer(this), id, variable?.getPointer(this)) }
    fun GetStoryboardFromTag(`object`: CPointer<*>?, id: UInt, storyboard: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager2_11(ptr, `object`, id, storyboard))
    fun GetStoryboardFromTag(`object`: CValuesRef<*>?, id: UInt, storyboard: CValuesRef<*>?): Int = memScoped { GetStoryboardFromTag(`object`?.getPointer(this), id, storyboard?.getPointer(this)) }
    fun EstimateNextEventTime(seconds: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager2_12(ptr, seconds))
    fun EstimateNextEventTime(seconds: CValuesRef<*>?): Int = memScoped { EstimateNextEventTime(seconds?.getPointer(this)) }
    fun GetStatus(status: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager2_13(ptr, status))
    fun GetStatus(status: CValuesRef<*>?): Int = memScoped { GetStatus(status?.getPointer(this)) }
    fun SetAnimationMode(mode: Int): Int = checkHresult(abiIUIAnimationManager2_14(ptr, mode))
    fun Pause(): Int = checkHresult(abiIUIAnimationManager2_15(ptr))
    fun Resume(): Int = checkHresult(abiIUIAnimationManager2_16(ptr))
    fun SetManagerEventHandler(handler0: CPointer<*>?, fRegisterForNextAnimationEvent: Int): Int = checkHresult(abiIUIAnimationManager2_17(ptr, handler0, fRegisterForNextAnimationEvent))
    fun SetManagerEventHandler(handler0: CValuesRef<*>?, fRegisterForNextAnimationEvent: Int): Int = memScoped { SetManagerEventHandler(handler0?.getPointer(this), fRegisterForNextAnimationEvent) }
    fun SetCancelPriorityComparison(comparison: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager2_18(ptr, comparison))
    fun SetCancelPriorityComparison(comparison: CValuesRef<*>?): Int = memScoped { SetCancelPriorityComparison(comparison?.getPointer(this)) }
    fun SetTrimPriorityComparison(comparison: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager2_19(ptr, comparison))
    fun SetTrimPriorityComparison(comparison: CValuesRef<*>?): Int = memScoped { SetTrimPriorityComparison(comparison?.getPointer(this)) }
    fun SetCompressPriorityComparison(comparison: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager2_20(ptr, comparison))
    fun SetCompressPriorityComparison(comparison: CValuesRef<*>?): Int = memScoped { SetCompressPriorityComparison(comparison?.getPointer(this)) }
    fun SetConcludePriorityComparison(comparison: CPointer<*>?): Int = checkHresult(abiIUIAnimationManager2_21(ptr, comparison))
    fun SetConcludePriorityComparison(comparison: CValuesRef<*>?): Int = memScoped { SetConcludePriorityComparison(comparison?.getPointer(this)) }
    fun SetDefaultLongestAcceptableDelay(delay: Double): Int = checkHresult(abiIUIAnimationManager2_22(ptr, delay))
    fun Shutdown(): Int = checkHresult(abiIUIAnimationManager2_23(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8b6f7d4u, 0x4109u, 0x4d3fu, 0xacee879926968cb1uL)
    }
}

interface IUIAnimationManager2Impl {
    fun CreateAnimationVectorVariable(initialValue: COpaquePointer?, cDimension: UInt, variable: COpaquePointer?): Int
    fun CreateAnimationVariable(initialValue: Double, variable: COpaquePointer?): Int
    fun ScheduleTransition(variable: COpaquePointer?, transition: COpaquePointer?, timeNow: Double): Int
    fun CreateStoryboard(storyboard: COpaquePointer?): Int
    fun FinishAllStoryboards(completionDeadline: Double): Int
    fun AbandonAllStoryboards(): Int
    fun Update(timeNow: Double, updateResult: COpaquePointer?): Int
    fun GetVariableFromTag(`object`: COpaquePointer?, id: UInt, variable: COpaquePointer?): Int
    fun GetStoryboardFromTag(`object`: COpaquePointer?, id: UInt, storyboard: COpaquePointer?): Int
    fun EstimateNextEventTime(seconds: COpaquePointer?): Int
    fun GetStatus(status: COpaquePointer?): Int
    fun SetAnimationMode(mode: Int): Int
    fun Pause(): Int
    fun Resume(): Int
    fun SetManagerEventHandler(handler0: COpaquePointer?, fRegisterForNextAnimationEvent: Int): Int
    fun SetCancelPriorityComparison(comparison: COpaquePointer?): Int
    fun SetTrimPriorityComparison(comparison: COpaquePointer?): Int
    fun SetCompressPriorityComparison(comparison: COpaquePointer?): Int
    fun SetConcludePriorityComparison(comparison: COpaquePointer?): Int
    fun SetDefaultLongestAcceptableDelay(delay: Double): Int
    fun Shutdown(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8b6f7d4u, 0x4109u, 0x4d3fu, 0xacee879926968cb1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd8b6f7d4u, 0x4109u, 0x4d3fu, 0xacee879926968cb1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUIAnimationManager2Impl).CreateAnimationVectorVariable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationManager2Impl).CreateAnimationVariable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Double -> implemented(self) { (it as IUIAnimationManager2Impl).ScheduleTransition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationManager2Impl).CreateStoryboard(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationManager2Impl).FinishAllStoryboards(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationManager2Impl).AbandonAllStoryboards() } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationManager2Impl).Update(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUIAnimationManager2Impl).GetVariableFromTag(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUIAnimationManager2Impl).GetStoryboardFromTag(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationManager2Impl).EstimateNextEventTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationManager2Impl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAnimationManager2Impl).SetAnimationMode(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationManager2Impl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationManager2Impl).Resume() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IUIAnimationManager2Impl).SetManagerEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationManager2Impl).SetCancelPriorityComparison(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationManager2Impl).SetTrimPriorityComparison(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationManager2Impl).SetCompressPriorityComparison(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationManager2Impl).SetConcludePriorityComparison(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationManager2Impl).SetDefaultLongestAcceptableDelay(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationManager2Impl).Shutdown() } },
            ))
        }
    }
}

private fun abiIUIAnimationManagerEventHandler_3(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class IUIAnimationManagerEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnManagerStatusChanged(newStatus: Int, previousStatus: Int): Int = checkHresult(abiIUIAnimationManagerEventHandler_3(ptr, newStatus, previousStatus))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x783321edu, 0x78a3u, 0x4366u, 0xb5746af607a64788uL)
    }
}

interface IUIAnimationManagerEventHandlerImpl {
    fun OnManagerStatusChanged(newStatus: Int, previousStatus: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x783321edu, 0x78a3u, 0x4366u, 0xb5746af607a64788uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x783321edu, 0x78a3u, 0x4366u, 0xb5746af607a64788uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IUIAnimationManagerEventHandlerImpl).OnManagerStatusChanged(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIAnimationManagerEventHandler2_3(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class IUIAnimationManagerEventHandler2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnManagerStatusChanged(newStatus: Int, previousStatus: Int): Int = checkHresult(abiIUIAnimationManagerEventHandler2_3(ptr, newStatus, previousStatus))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6e022bau, 0xbff3u, 0x42ecu, 0x9033e073f33e83c3uL)
    }
}

interface IUIAnimationManagerEventHandler2Impl {
    fun OnManagerStatusChanged(newStatus: Int, previousStatus: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6e022bau, 0xbff3u, 0x42ecu, 0x9033e073f33e83c3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf6e022bau, 0xbff3u, 0x42ecu, 0x9033e073f33e83c3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IUIAnimationManagerEventHandler2Impl).OnManagerStatusChanged(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIAnimationPrimitiveInterpolation_3(self: COpaquePointer?, a0: UInt, a1: Double, a2: Float, a3: Float, a4: Float, a5: Float): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Double, Float, Float, Float, Float) -> Int>>()!!(address(self), a0.toInt(), a1, a2, a3, a4, a5)

private fun abiIUIAnimationPrimitiveInterpolation_4(self: COpaquePointer?, a0: UInt, a1: Double, a2: Float, a3: Float, a4: Float, a5: Float): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Double, Float, Float, Float, Float) -> Int>>()!!(address(self), a0.toInt(), a1, a2, a3, a4, a5)

open class IUIAnimationPrimitiveInterpolation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddCubic(dimension: UInt, beginOffset: Double, constantCoefficient: Float, linearCoefficient: Float, quadraticCoefficient: Float, cubicCoefficient: Float): Int = checkHresult(abiIUIAnimationPrimitiveInterpolation_3(ptr, dimension, beginOffset, constantCoefficient, linearCoefficient, quadraticCoefficient, cubicCoefficient))
    fun AddSinusoidal(dimension: UInt, beginOffset: Double, bias: Float, amplitude: Float, frequency: Float, phase: Float): Int = checkHresult(abiIUIAnimationPrimitiveInterpolation_4(ptr, dimension, beginOffset, bias, amplitude, frequency, phase))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbab20d63u, 0x4361u, 0x45dau, 0xa24fab8508846b5buL)
    }
}

interface IUIAnimationPrimitiveInterpolationImpl {
    fun AddCubic(dimension: UInt, beginOffset: Double, constantCoefficient: Float, linearCoefficient: Float, quadraticCoefficient: Float, cubicCoefficient: Float): Int
    fun AddSinusoidal(dimension: UInt, beginOffset: Double, bias: Float, amplitude: Float, frequency: Float, phase: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbab20d63u, 0x4361u, 0x45dau, 0xa24fab8508846b5buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbab20d63u, 0x4361u, 0x45dau, 0xa24fab8508846b5buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Double, a2: Float, a3: Float, a4: Float, a5: Float -> implemented(self) { (it as IUIAnimationPrimitiveInterpolationImpl).AddCubic(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Double, a2: Float, a3: Float, a4: Float, a5: Float -> implemented(self) { (it as IUIAnimationPrimitiveInterpolationImpl).AddSinusoidal(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIUIAnimationPriorityComparison_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class IUIAnimationPriorityComparison(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HasPriority(scheduledStoryboard: CPointer<*>?, newStoryboard: CPointer<*>?, priorityEffect: Int): Int = checkHresult(abiIUIAnimationPriorityComparison_3(ptr, scheduledStoryboard, newStoryboard, priorityEffect))
    fun HasPriority(scheduledStoryboard: CValuesRef<*>?, newStoryboard: CValuesRef<*>?, priorityEffect: Int): Int = memScoped { HasPriority(scheduledStoryboard?.getPointer(this), newStoryboard?.getPointer(this), priorityEffect) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83fa9b74u, 0x5f86u, 0x4618u, 0xbc6aa2fac19b3f44uL)
    }
}

interface IUIAnimationPriorityComparisonImpl {
    fun HasPriority(scheduledStoryboard: COpaquePointer?, newStoryboard: COpaquePointer?, priorityEffect: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83fa9b74u, 0x5f86u, 0x4618u, 0xbc6aa2fac19b3f44uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x83fa9b74u, 0x5f86u, 0x4618u, 0xbc6aa2fac19b3f44uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IUIAnimationPriorityComparisonImpl).HasPriority(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUIAnimationPriorityComparison2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class IUIAnimationPriorityComparison2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HasPriority(scheduledStoryboard: CPointer<*>?, newStoryboard: CPointer<*>?, priorityEffect: Int): Int = checkHresult(abiIUIAnimationPriorityComparison2_3(ptr, scheduledStoryboard, newStoryboard, priorityEffect))
    fun HasPriority(scheduledStoryboard: CValuesRef<*>?, newStoryboard: CValuesRef<*>?, priorityEffect: Int): Int = memScoped { HasPriority(scheduledStoryboard?.getPointer(this), newStoryboard?.getPointer(this), priorityEffect) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b6d7a37u, 0x4621u, 0x467cu, 0x8b0570131de62ddbuL)
    }
}

interface IUIAnimationPriorityComparison2Impl {
    fun HasPriority(scheduledStoryboard: COpaquePointer?, newStoryboard: COpaquePointer?, priorityEffect: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b6d7a37u, 0x4621u, 0x467cu, 0x8b0570131de62ddbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5b6d7a37u, 0x4621u, 0x467cu, 0x8b0570131de62ddbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IUIAnimationPriorityComparison2Impl).HasPriority(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUIAnimationStoryboard_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAnimationStoryboard_4(self: COpaquePointer?, a0: Long, a1: Double, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Double, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIUIAnimationStoryboard_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAnimationStoryboard_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIUIAnimationStoryboard_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long, a3: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3)

private fun abiIUIAnimationStoryboard_8(self: COpaquePointer?, a0: Long, a1: Long, a2: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiIUIAnimationStoryboard_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationStoryboard_10(self: COpaquePointer?, a0: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationStoryboard_11(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAnimationStoryboard_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAnimationStoryboard_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationStoryboard_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAnimationStoryboard_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUIAnimationStoryboard_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAnimationStoryboard_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationStoryboard_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationStoryboard_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAnimationStoryboard(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddTransition(variable: CPointer<*>?, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboard_3(ptr, variable, transition))
    fun AddTransition(variable: CValuesRef<*>?, transition: CValuesRef<*>?): Int = memScoped { AddTransition(variable?.getPointer(this), transition?.getPointer(this)) }
    fun AddKeyframeAtOffset(existingKeyframe: Long, offset: Double, keyframe: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboard_4(ptr, existingKeyframe, offset, keyframe))
    fun AddKeyframeAtOffset(existingKeyframe: Long, offset: Double, keyframe: CValuesRef<*>?): Int = memScoped { AddKeyframeAtOffset(existingKeyframe, offset, keyframe?.getPointer(this)) }
    fun AddKeyframeAfterTransition(transition: CPointer<*>?, keyframe: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboard_5(ptr, transition, keyframe))
    fun AddKeyframeAfterTransition(transition: CValuesRef<*>?, keyframe: CValuesRef<*>?): Int = memScoped { AddKeyframeAfterTransition(transition?.getPointer(this), keyframe?.getPointer(this)) }
    fun AddTransitionAtKeyframe(variable: CPointer<*>?, transition: CPointer<*>?, startKeyframe: Long): Int = checkHresult(abiIUIAnimationStoryboard_6(ptr, variable, transition, startKeyframe))
    fun AddTransitionAtKeyframe(variable: CValuesRef<*>?, transition: CValuesRef<*>?, startKeyframe: Long): Int = memScoped { AddTransitionAtKeyframe(variable?.getPointer(this), transition?.getPointer(this), startKeyframe) }
    fun AddTransitionBetweenKeyframes(variable: CPointer<*>?, transition: CPointer<*>?, startKeyframe: Long, endKeyframe: Long): Int = checkHresult(abiIUIAnimationStoryboard_7(ptr, variable, transition, startKeyframe, endKeyframe))
    fun AddTransitionBetweenKeyframes(variable: CValuesRef<*>?, transition: CValuesRef<*>?, startKeyframe: Long, endKeyframe: Long): Int = memScoped { AddTransitionBetweenKeyframes(variable?.getPointer(this), transition?.getPointer(this), startKeyframe, endKeyframe) }
    fun RepeatBetweenKeyframes(startKeyframe: Long, endKeyframe: Long, repetitionCount: Int): Int = checkHresult(abiIUIAnimationStoryboard_8(ptr, startKeyframe, endKeyframe, repetitionCount))
    fun HoldVariable(variable: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboard_9(ptr, variable))
    fun HoldVariable(variable: CValuesRef<*>?): Int = memScoped { HoldVariable(variable?.getPointer(this)) }
    fun SetLongestAcceptableDelay(delay: Double): Int = checkHresult(abiIUIAnimationStoryboard_10(ptr, delay))
    fun Schedule(timeNow: Double, schedulingResult: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboard_11(ptr, timeNow, schedulingResult))
    fun Schedule(timeNow: Double, schedulingResult: CValuesRef<*>?): Int = memScoped { Schedule(timeNow, schedulingResult?.getPointer(this)) }
    fun Conclude(): Int = checkHresult(abiIUIAnimationStoryboard_12(ptr))
    fun Finish(completionDeadline: Double): Int = checkHresult(abiIUIAnimationStoryboard_13(ptr, completionDeadline))
    fun Abandon(): Int = checkHresult(abiIUIAnimationStoryboard_14(ptr))
    fun SetTag(`object`: CPointer<*>?, id: UInt): Int = checkHresult(abiIUIAnimationStoryboard_15(ptr, `object`, id))
    fun SetTag(`object`: CValuesRef<*>?, id: UInt): Int = memScoped { SetTag(`object`?.getPointer(this), id) }
    fun GetTag(`object`: CPointer<*>?, id: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboard_16(ptr, `object`, id))
    fun GetTag(`object`: CValuesRef<*>?, id: CValuesRef<*>?): Int = memScoped { GetTag(`object`?.getPointer(this), id?.getPointer(this)) }
    fun GetStatus(status: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboard_17(ptr, status))
    fun GetStatus(status: CValuesRef<*>?): Int = memScoped { GetStatus(status?.getPointer(this)) }
    fun GetElapsedTime(elapsedTime: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboard_18(ptr, elapsedTime))
    fun GetElapsedTime(elapsedTime: CValuesRef<*>?): Int = memScoped { GetElapsedTime(elapsedTime?.getPointer(this)) }
    fun SetStoryboardEventHandler(handler0: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboard_19(ptr, handler0))
    fun SetStoryboardEventHandler(handler0: CValuesRef<*>?): Int = memScoped { SetStoryboardEventHandler(handler0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8ff128fu, 0x9bf9u, 0x4af1u, 0x9e67e5e410defb84uL)
    }
}

interface IUIAnimationStoryboardImpl {
    fun AddTransition(variable: COpaquePointer?, transition: COpaquePointer?): Int
    fun AddKeyframeAtOffset(existingKeyframe: Long, offset: Double, keyframe: COpaquePointer?): Int
    fun AddKeyframeAfterTransition(transition: COpaquePointer?, keyframe: COpaquePointer?): Int
    fun AddTransitionAtKeyframe(variable: COpaquePointer?, transition: COpaquePointer?, startKeyframe: Long): Int
    fun AddTransitionBetweenKeyframes(variable: COpaquePointer?, transition: COpaquePointer?, startKeyframe: Long, endKeyframe: Long): Int
    fun RepeatBetweenKeyframes(startKeyframe: Long, endKeyframe: Long, repetitionCount: Int): Int
    fun HoldVariable(variable: COpaquePointer?): Int
    fun SetLongestAcceptableDelay(delay: Double): Int
    fun Schedule(timeNow: Double, schedulingResult: COpaquePointer?): Int
    fun Conclude(): Int
    fun Finish(completionDeadline: Double): Int
    fun Abandon(): Int
    fun SetTag(`object`: COpaquePointer?, id: UInt): Int
    fun GetTag(`object`: COpaquePointer?, id: COpaquePointer?): Int
    fun GetStatus(status: COpaquePointer?): Int
    fun GetElapsedTime(elapsedTime: COpaquePointer?): Int
    fun SetStoryboardEventHandler(handler0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8ff128fu, 0x9bf9u, 0x4af1u, 0x9e67e5e410defb84uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa8ff128fu, 0x9bf9u, 0x4af1u, 0x9e67e5e410defb84uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboardImpl).AddTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Double, a2: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboardImpl).AddKeyframeAtOffset(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboardImpl).AddKeyframeAfterTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long -> implemented(self) { (it as IUIAnimationStoryboardImpl).AddTransitionAtKeyframe(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long, a3: Long -> implemented(self) { (it as IUIAnimationStoryboardImpl).AddTransitionBetweenKeyframes(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Long, a2: Int -> implemented(self) { (it as IUIAnimationStoryboardImpl).RepeatBetweenKeyframes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboardImpl).HoldVariable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationStoryboardImpl).SetLongestAcceptableDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboardImpl).Schedule(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboardImpl).Conclude() } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationStoryboardImpl).Finish(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboardImpl).Abandon() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUIAnimationStoryboardImpl).SetTag(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboardImpl).GetTag(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboardImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboardImpl).GetElapsedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboardImpl).SetStoryboardEventHandler(a0) } },
            ))
        }
    }
}

private fun abiIUIAnimationStoryboard2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAnimationStoryboard2_4(self: COpaquePointer?, a0: Long, a1: Double, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Double, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIUIAnimationStoryboard2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAnimationStoryboard2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIUIAnimationStoryboard2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long, a3: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3)

private fun abiIUIAnimationStoryboard2_8(self: COpaquePointer?, a0: Long, a1: Long, a2: Double, a3: Int, a4: CPointer<*>?, a5: ULong, a6: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Double, Int, Long, Long, Int) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4), a5.toLong(), a6)

private fun abiIUIAnimationStoryboard2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationStoryboard2_10(self: COpaquePointer?, a0: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationStoryboard2_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationStoryboard2_12(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAnimationStoryboard2_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAnimationStoryboard2_14(self: COpaquePointer?, a0: Double): Int = method(self, 14).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationStoryboard2_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAnimationStoryboard2_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUIAnimationStoryboard2_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAnimationStoryboard2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationStoryboard2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationStoryboard2_20(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

open class IUIAnimationStoryboard2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddTransition(variable: CPointer<*>?, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboard2_3(ptr, variable, transition))
    fun AddTransition(variable: CValuesRef<*>?, transition: CValuesRef<*>?): Int = memScoped { AddTransition(variable?.getPointer(this), transition?.getPointer(this)) }
    fun AddKeyframeAtOffset(existingKeyframe: Long, offset: Double, keyframe: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboard2_4(ptr, existingKeyframe, offset, keyframe))
    fun AddKeyframeAtOffset(existingKeyframe: Long, offset: Double, keyframe: CValuesRef<*>?): Int = memScoped { AddKeyframeAtOffset(existingKeyframe, offset, keyframe?.getPointer(this)) }
    fun AddKeyframeAfterTransition(transition: CPointer<*>?, keyframe: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboard2_5(ptr, transition, keyframe))
    fun AddKeyframeAfterTransition(transition: CValuesRef<*>?, keyframe: CValuesRef<*>?): Int = memScoped { AddKeyframeAfterTransition(transition?.getPointer(this), keyframe?.getPointer(this)) }
    fun AddTransitionAtKeyframe(variable: CPointer<*>?, transition: CPointer<*>?, startKeyframe: Long): Int = checkHresult(abiIUIAnimationStoryboard2_6(ptr, variable, transition, startKeyframe))
    fun AddTransitionAtKeyframe(variable: CValuesRef<*>?, transition: CValuesRef<*>?, startKeyframe: Long): Int = memScoped { AddTransitionAtKeyframe(variable?.getPointer(this), transition?.getPointer(this), startKeyframe) }
    fun AddTransitionBetweenKeyframes(variable: CPointer<*>?, transition: CPointer<*>?, startKeyframe: Long, endKeyframe: Long): Int = checkHresult(abiIUIAnimationStoryboard2_7(ptr, variable, transition, startKeyframe, endKeyframe))
    fun AddTransitionBetweenKeyframes(variable: CValuesRef<*>?, transition: CValuesRef<*>?, startKeyframe: Long, endKeyframe: Long): Int = memScoped { AddTransitionBetweenKeyframes(variable?.getPointer(this), transition?.getPointer(this), startKeyframe, endKeyframe) }
    fun RepeatBetweenKeyframes(startKeyframe: Long, endKeyframe: Long, cRepetition: Double, repeatMode: Int, pIterationChangeHandler: CPointer<*>?, id: ULong, fRegisterForNextAnimationEvent: Int): Int = checkHresult(abiIUIAnimationStoryboard2_8(ptr, startKeyframe, endKeyframe, cRepetition, repeatMode, pIterationChangeHandler, id, fRegisterForNextAnimationEvent))
    fun RepeatBetweenKeyframes(startKeyframe: Long, endKeyframe: Long, cRepetition: Double, repeatMode: Int, pIterationChangeHandler: CValuesRef<*>?, id: ULong, fRegisterForNextAnimationEvent: Int): Int = memScoped { RepeatBetweenKeyframes(startKeyframe, endKeyframe, cRepetition, repeatMode, pIterationChangeHandler?.getPointer(this), id, fRegisterForNextAnimationEvent) }
    fun HoldVariable(variable: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboard2_9(ptr, variable))
    fun HoldVariable(variable: CValuesRef<*>?): Int = memScoped { HoldVariable(variable?.getPointer(this)) }
    fun SetLongestAcceptableDelay(delay: Double): Int = checkHresult(abiIUIAnimationStoryboard2_10(ptr, delay))
    fun SetSkipDuration(secondsDuration: Double): Int = checkHresult(abiIUIAnimationStoryboard2_11(ptr, secondsDuration))
    fun Schedule(timeNow: Double, schedulingResult: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboard2_12(ptr, timeNow, schedulingResult))
    fun Schedule(timeNow: Double, schedulingResult: CValuesRef<*>?): Int = memScoped { Schedule(timeNow, schedulingResult?.getPointer(this)) }
    fun Conclude(): Int = checkHresult(abiIUIAnimationStoryboard2_13(ptr))
    fun Finish(completionDeadline: Double): Int = checkHresult(abiIUIAnimationStoryboard2_14(ptr, completionDeadline))
    fun Abandon(): Int = checkHresult(abiIUIAnimationStoryboard2_15(ptr))
    fun SetTag(`object`: CPointer<*>?, id: UInt): Int = checkHresult(abiIUIAnimationStoryboard2_16(ptr, `object`, id))
    fun SetTag(`object`: CValuesRef<*>?, id: UInt): Int = memScoped { SetTag(`object`?.getPointer(this), id) }
    fun GetTag(`object`: CPointer<*>?, id: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboard2_17(ptr, `object`, id))
    fun GetTag(`object`: CValuesRef<*>?, id: CValuesRef<*>?): Int = memScoped { GetTag(`object`?.getPointer(this), id?.getPointer(this)) }
    fun GetStatus(status: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboard2_18(ptr, status))
    fun GetStatus(status: CValuesRef<*>?): Int = memScoped { GetStatus(status?.getPointer(this)) }
    fun GetElapsedTime(elapsedTime: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboard2_19(ptr, elapsedTime))
    fun GetElapsedTime(elapsedTime: CValuesRef<*>?): Int = memScoped { GetElapsedTime(elapsedTime?.getPointer(this)) }
    fun SetStoryboardEventHandler(handler0: CPointer<*>?, fRegisterStatusChangeForNextAnimationEvent: Int, fRegisterUpdateForNextAnimationEvent: Int): Int = checkHresult(abiIUIAnimationStoryboard2_20(ptr, handler0, fRegisterStatusChangeForNextAnimationEvent, fRegisterUpdateForNextAnimationEvent))
    fun SetStoryboardEventHandler(handler0: CValuesRef<*>?, fRegisterStatusChangeForNextAnimationEvent: Int, fRegisterUpdateForNextAnimationEvent: Int): Int = memScoped { SetStoryboardEventHandler(handler0?.getPointer(this), fRegisterStatusChangeForNextAnimationEvent, fRegisterUpdateForNextAnimationEvent) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae289cd2u, 0x12d4u, 0x4945u, 0x94199e41be034df2uL)
    }
}

interface IUIAnimationStoryboard2Impl {
    fun AddTransition(variable: COpaquePointer?, transition: COpaquePointer?): Int
    fun AddKeyframeAtOffset(existingKeyframe: Long, offset: Double, keyframe: COpaquePointer?): Int
    fun AddKeyframeAfterTransition(transition: COpaquePointer?, keyframe: COpaquePointer?): Int
    fun AddTransitionAtKeyframe(variable: COpaquePointer?, transition: COpaquePointer?, startKeyframe: Long): Int
    fun AddTransitionBetweenKeyframes(variable: COpaquePointer?, transition: COpaquePointer?, startKeyframe: Long, endKeyframe: Long): Int
    fun RepeatBetweenKeyframes(startKeyframe: Long, endKeyframe: Long, cRepetition: Double, repeatMode: Int, pIterationChangeHandler: COpaquePointer?, id: ULong, fRegisterForNextAnimationEvent: Int): Int
    fun HoldVariable(variable: COpaquePointer?): Int
    fun SetLongestAcceptableDelay(delay: Double): Int
    fun SetSkipDuration(secondsDuration: Double): Int
    fun Schedule(timeNow: Double, schedulingResult: COpaquePointer?): Int
    fun Conclude(): Int
    fun Finish(completionDeadline: Double): Int
    fun Abandon(): Int
    fun SetTag(`object`: COpaquePointer?, id: UInt): Int
    fun GetTag(`object`: COpaquePointer?, id: COpaquePointer?): Int
    fun GetStatus(status: COpaquePointer?): Int
    fun GetElapsedTime(elapsedTime: COpaquePointer?): Int
    fun SetStoryboardEventHandler(handler0: COpaquePointer?, fRegisterStatusChangeForNextAnimationEvent: Int, fRegisterUpdateForNextAnimationEvent: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae289cd2u, 0x12d4u, 0x4945u, 0x94199e41be034df2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xae289cd2u, 0x12d4u, 0x4945u, 0x94199e41be034df2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboard2Impl).AddTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Double, a2: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboard2Impl).AddKeyframeAtOffset(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboard2Impl).AddKeyframeAfterTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long -> implemented(self) { (it as IUIAnimationStoryboard2Impl).AddTransitionAtKeyframe(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long, a3: Long -> implemented(self) { (it as IUIAnimationStoryboard2Impl).AddTransitionBetweenKeyframes(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Long, a2: Double, a3: Int, a4: COpaquePointer?, a5: ULong, a6: Int -> implemented(self) { (it as IUIAnimationStoryboard2Impl).RepeatBetweenKeyframes(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboard2Impl).HoldVariable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationStoryboard2Impl).SetLongestAcceptableDelay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationStoryboard2Impl).SetSkipDuration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboard2Impl).Schedule(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboard2Impl).Conclude() } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationStoryboard2Impl).Finish(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboard2Impl).Abandon() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUIAnimationStoryboard2Impl).SetTag(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboard2Impl).GetTag(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboard2Impl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboard2Impl).GetElapsedTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IUIAnimationStoryboard2Impl).SetStoryboardEventHandler(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUIAnimationStoryboardEventHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIUIAnimationStoryboardEventHandler_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAnimationStoryboardEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnStoryboardStatusChanged(storyboard: CPointer<*>?, newStatus: Int, previousStatus: Int): Int = checkHresult(abiIUIAnimationStoryboardEventHandler_3(ptr, storyboard, newStatus, previousStatus))
    fun OnStoryboardStatusChanged(storyboard: CValuesRef<*>?, newStatus: Int, previousStatus: Int): Int = memScoped { OnStoryboardStatusChanged(storyboard?.getPointer(this), newStatus, previousStatus) }
    fun OnStoryboardUpdated(storyboard: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboardEventHandler_4(ptr, storyboard))
    fun OnStoryboardUpdated(storyboard: CValuesRef<*>?): Int = memScoped { OnStoryboardUpdated(storyboard?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d5c9008u, 0xec7cu, 0x4364u, 0x9f8a9af3c58cbae6uL)
    }
}

interface IUIAnimationStoryboardEventHandlerImpl {
    fun OnStoryboardStatusChanged(storyboard: COpaquePointer?, newStatus: Int, previousStatus: Int): Int
    fun OnStoryboardUpdated(storyboard: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d5c9008u, 0xec7cu, 0x4364u, 0x9f8a9af3c58cbae6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3d5c9008u, 0xec7cu, 0x4364u, 0x9f8a9af3c58cbae6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IUIAnimationStoryboardEventHandlerImpl).OnStoryboardStatusChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboardEventHandlerImpl).OnStoryboardUpdated(a0) } },
            ))
        }
    }
}

private fun abiIUIAnimationStoryboardEventHandler2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIUIAnimationStoryboardEventHandler2_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAnimationStoryboardEventHandler2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnStoryboardStatusChanged(storyboard: CPointer<*>?, newStatus: Int, previousStatus: Int): Int = checkHresult(abiIUIAnimationStoryboardEventHandler2_3(ptr, storyboard, newStatus, previousStatus))
    fun OnStoryboardStatusChanged(storyboard: CValuesRef<*>?, newStatus: Int, previousStatus: Int): Int = memScoped { OnStoryboardStatusChanged(storyboard?.getPointer(this), newStatus, previousStatus) }
    fun OnStoryboardUpdated(storyboard: CPointer<*>?): Int = checkHresult(abiIUIAnimationStoryboardEventHandler2_4(ptr, storyboard))
    fun OnStoryboardUpdated(storyboard: CValuesRef<*>?): Int = memScoped { OnStoryboardUpdated(storyboard?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbac5f55au, 0xba7cu, 0x414cu, 0xb599fbf850f553c6uL)
    }
}

interface IUIAnimationStoryboardEventHandler2Impl {
    fun OnStoryboardStatusChanged(storyboard: COpaquePointer?, newStatus: Int, previousStatus: Int): Int
    fun OnStoryboardUpdated(storyboard: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbac5f55au, 0xba7cu, 0x414cu, 0xb599fbf850f553c6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbac5f55au, 0xba7cu, 0x414cu, 0xb599fbf850f553c6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IUIAnimationStoryboardEventHandler2Impl).OnStoryboardStatusChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationStoryboardEventHandler2Impl).OnStoryboardUpdated(a0) } },
            ))
        }
    }
}

private fun abiIUIAnimationTimer_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIUIAnimationTimer_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationTimer_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAnimationTimer_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAnimationTimer_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAnimationTimer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationTimer_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IUIAnimationTimer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetTimerUpdateHandler(updateHandler: CPointer<*>?, idleBehavior: Int): Int = checkHresult(abiIUIAnimationTimer_3(ptr, updateHandler, idleBehavior))
    fun SetTimerUpdateHandler(updateHandler: CValuesRef<*>?, idleBehavior: Int): Int = memScoped { SetTimerUpdateHandler(updateHandler?.getPointer(this), idleBehavior) }
    fun SetTimerEventHandler(handler0: CPointer<*>?): Int = checkHresult(abiIUIAnimationTimer_4(ptr, handler0))
    fun SetTimerEventHandler(handler0: CValuesRef<*>?): Int = memScoped { SetTimerEventHandler(handler0?.getPointer(this)) }
    fun Enable(): Int = checkHresult(abiIUIAnimationTimer_5(ptr))
    fun Disable(): Int = checkHresult(abiIUIAnimationTimer_6(ptr))
    fun IsEnabled(): Int = checkHresult(abiIUIAnimationTimer_7(ptr))
    fun GetTime(seconds: CPointer<*>?): Int = checkHresult(abiIUIAnimationTimer_8(ptr, seconds))
    fun GetTime(seconds: CValuesRef<*>?): Int = memScoped { GetTime(seconds?.getPointer(this)) }
    fun SetFrameRateThreshold(framesPerSecond: UInt): Int = checkHresult(abiIUIAnimationTimer_9(ptr, framesPerSecond))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b0efad1u, 0xa053u, 0x41d6u, 0x908533a689144665uL)
    }
}

interface IUIAnimationTimerImpl {
    fun SetTimerUpdateHandler(updateHandler: COpaquePointer?, idleBehavior: Int): Int
    fun SetTimerEventHandler(handler0: COpaquePointer?): Int
    fun Enable(): Int
    fun Disable(): Int
    fun IsEnabled(): Int
    fun GetTime(seconds: COpaquePointer?): Int
    fun SetFrameRateThreshold(framesPerSecond: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b0efad1u, 0xa053u, 0x41d6u, 0x908533a689144665uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6b0efad1u, 0xa053u, 0x41d6u, 0x908533a689144665uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IUIAnimationTimerImpl).SetTimerUpdateHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationTimerImpl).SetTimerEventHandler(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationTimerImpl).Enable() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationTimerImpl).Disable() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationTimerImpl).IsEnabled() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationTimerImpl).GetTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUIAnimationTimerImpl).SetFrameRateThreshold(a0) } },
            ))
        }
    }
}

private fun abiIUIAnimationTimerClientEventHandler_3(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class IUIAnimationTimerClientEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnTimerClientStatusChanged(newStatus: Int, previousStatus: Int): Int = checkHresult(abiIUIAnimationTimerClientEventHandler_3(ptr, newStatus, previousStatus))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbedb4db6u, 0x94fau, 0x4bfbu, 0xa47fef2d9e408c25uL)
    }
}

interface IUIAnimationTimerClientEventHandlerImpl {
    fun OnTimerClientStatusChanged(newStatus: Int, previousStatus: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbedb4db6u, 0x94fau, 0x4bfbu, 0xa47fef2d9e408c25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbedb4db6u, 0x94fau, 0x4bfbu, 0xa47fef2d9e408c25uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IUIAnimationTimerClientEventHandlerImpl).OnTimerClientStatusChanged(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIAnimationTimerEventHandler_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAnimationTimerEventHandler_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAnimationTimerEventHandler_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IUIAnimationTimerEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnPreUpdate(): Int = checkHresult(abiIUIAnimationTimerEventHandler_3(ptr))
    fun OnPostUpdate(): Int = checkHresult(abiIUIAnimationTimerEventHandler_4(ptr))
    fun OnRenderingTooSlow(framesPerSecond: UInt): Int = checkHresult(abiIUIAnimationTimerEventHandler_5(ptr, framesPerSecond))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x274a7deau, 0xd771u, 0x4095u, 0xabbd8df7abd23ce3uL)
    }
}

interface IUIAnimationTimerEventHandlerImpl {
    fun OnPreUpdate(): Int
    fun OnPostUpdate(): Int
    fun OnRenderingTooSlow(framesPerSecond: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x274a7deau, 0xd771u, 0x4095u, 0xabbd8df7abd23ce3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x274a7deau, 0xd771u, 0x4095u, 0xabbd8df7abd23ce3uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationTimerEventHandlerImpl).OnPreUpdate() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationTimerEventHandlerImpl).OnPostUpdate() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUIAnimationTimerEventHandlerImpl).OnRenderingTooSlow(a0) } },
            ))
        }
    }
}

private fun abiIUIAnimationTimerUpdateHandler_3(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAnimationTimerUpdateHandler_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationTimerUpdateHandler_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IUIAnimationTimerUpdateHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnUpdate(timeNow: Double, result: CPointer<*>?): Int = checkHresult(abiIUIAnimationTimerUpdateHandler_3(ptr, timeNow, result))
    fun OnUpdate(timeNow: Double, result: CValuesRef<*>?): Int = memScoped { OnUpdate(timeNow, result?.getPointer(this)) }
    fun SetTimerClientEventHandler(handler0: CPointer<*>?): Int = checkHresult(abiIUIAnimationTimerUpdateHandler_4(ptr, handler0))
    fun SetTimerClientEventHandler(handler0: CValuesRef<*>?): Int = memScoped { SetTimerClientEventHandler(handler0?.getPointer(this)) }
    fun ClearTimerClientEventHandler(): Int = checkHresult(abiIUIAnimationTimerUpdateHandler_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x195509b7u, 0x5d5eu, 0x4e3eu, 0xb278ee3759b367aduL)
    }
}

interface IUIAnimationTimerUpdateHandlerImpl {
    fun OnUpdate(timeNow: Double, result: COpaquePointer?): Int
    fun SetTimerClientEventHandler(handler0: COpaquePointer?): Int
    fun ClearTimerClientEventHandler(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x195509b7u, 0x5d5eu, 0x4e3eu, 0xb278ee3759b367aduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x195509b7u, 0x5d5eu, 0x4e3eu, 0xb278ee3759b367aduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationTimerUpdateHandlerImpl).OnUpdate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationTimerUpdateHandlerImpl).SetTimerClientEventHandler(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationTimerUpdateHandlerImpl).ClearTimerClientEventHandler() } },
            ))
        }
    }
}

private fun abiIUIAnimationTransition_3(self: COpaquePointer?, a0: Double): Int = method(self, 3).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationTransition_4(self: COpaquePointer?, a0: Double): Int = method(self, 4).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationTransition_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAnimationTransition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAnimationTransition(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetInitialValue(value0: Double): Int = checkHresult(abiIUIAnimationTransition_3(ptr, value0))
    fun SetInitialVelocity(velocity: Double): Int = checkHresult(abiIUIAnimationTransition_4(ptr, velocity))
    fun IsDurationKnown(): Int = checkHresult(abiIUIAnimationTransition_5(ptr))
    fun GetDuration(duration: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransition_6(ptr, duration))
    fun GetDuration(duration: CValuesRef<*>?): Int = memScoped { GetDuration(duration?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc6ce252u, 0xf731u, 0x41cfu, 0xb610614b6ca049aduL)
    }
}

interface IUIAnimationTransitionImpl {
    fun SetInitialValue(value0: Double): Int
    fun SetInitialVelocity(velocity: Double): Int
    fun IsDurationKnown(): Int
    fun GetDuration(duration: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc6ce252u, 0xf731u, 0x41cfu, 0xb610614b6ca049aduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdc6ce252u, 0xf731u, 0x41cfu, 0xb610614b6ca049aduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationTransitionImpl).SetInitialValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationTransitionImpl).SetInitialVelocity(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionImpl).IsDurationKnown() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionImpl).GetDuration(a0) } },
            ))
        }
    }
}

private fun abiIUIAnimationTransition2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationTransition2_4(self: COpaquePointer?, a0: Double): Int = method(self, 4).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationTransition2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUIAnimationTransition2_6(self: COpaquePointer?, a0: Double): Int = method(self, 6).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationTransition2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUIAnimationTransition2_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAnimationTransition2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAnimationTransition2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDimension(dimension: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransition2_3(ptr, dimension))
    fun GetDimension(dimension: CValuesRef<*>?): Int = memScoped { GetDimension(dimension?.getPointer(this)) }
    fun SetInitialValue(value0: Double): Int = checkHresult(abiIUIAnimationTransition2_4(ptr, value0))
    fun SetInitialVectorValue(value0: CPointer<*>?, cDimension: UInt): Int = checkHresult(abiIUIAnimationTransition2_5(ptr, value0, cDimension))
    fun SetInitialVectorValue(value0: CValuesRef<*>?, cDimension: UInt): Int = memScoped { SetInitialVectorValue(value0?.getPointer(this), cDimension) }
    fun SetInitialVelocity(velocity: Double): Int = checkHresult(abiIUIAnimationTransition2_6(ptr, velocity))
    fun SetInitialVectorVelocity(velocity: CPointer<*>?, cDimension: UInt): Int = checkHresult(abiIUIAnimationTransition2_7(ptr, velocity, cDimension))
    fun SetInitialVectorVelocity(velocity: CValuesRef<*>?, cDimension: UInt): Int = memScoped { SetInitialVectorVelocity(velocity?.getPointer(this), cDimension) }
    fun IsDurationKnown(): Int = checkHresult(abiIUIAnimationTransition2_8(ptr))
    fun GetDuration(duration: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransition2_9(ptr, duration))
    fun GetDuration(duration: CValuesRef<*>?): Int = memScoped { GetDuration(duration?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62ff9123u, 0xa85au, 0x4e9bu, 0xa218435a93e268fduL)
    }
}

interface IUIAnimationTransition2Impl {
    fun GetDimension(dimension: COpaquePointer?): Int
    fun SetInitialValue(value0: Double): Int
    fun SetInitialVectorValue(value0: COpaquePointer?, cDimension: UInt): Int
    fun SetInitialVelocity(velocity: Double): Int
    fun SetInitialVectorVelocity(velocity: COpaquePointer?, cDimension: UInt): Int
    fun IsDurationKnown(): Int
    fun GetDuration(duration: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62ff9123u, 0xa85au, 0x4e9bu, 0xa218435a93e268fduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x62ff9123u, 0xa85au, 0x4e9bu, 0xa218435a93e268fduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransition2Impl).GetDimension(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationTransition2Impl).SetInitialValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUIAnimationTransition2Impl).SetInitialVectorValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationTransition2Impl).SetInitialVelocity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUIAnimationTransition2Impl).SetInitialVectorVelocity(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransition2Impl).IsDurationKnown() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransition2Impl).GetDuration(a0) } },
            ))
        }
    }
}

private fun abiIUIAnimationTransitionFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUIAnimationTransitionFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateTransition(interpolator: CPointer<*>?, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionFactory_3(ptr, interpolator, transition))
    fun CreateTransition(interpolator: CValuesRef<*>?, transition: CValuesRef<*>?): Int = memScoped { CreateTransition(interpolator?.getPointer(this), transition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcd91e03u, 0x3e3bu, 0x45adu, 0xbbb16dfc8153743duL)
    }
}

interface IUIAnimationTransitionFactoryImpl {
    fun CreateTransition(interpolator: COpaquePointer?, transition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcd91e03u, 0x3e3bu, 0x45adu, 0xbbb16dfc8153743duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfcd91e03u, 0x3e3bu, 0x45adu, 0xbbb16dfc8153743duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionFactoryImpl).CreateTransition(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIAnimationTransitionFactory2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUIAnimationTransitionFactory2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateTransition(interpolator: CPointer<*>?, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionFactory2_3(ptr, interpolator, transition))
    fun CreateTransition(interpolator: CValuesRef<*>?, transition: CValuesRef<*>?): Int = memScoped { CreateTransition(interpolator?.getPointer(this), transition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x937d4916u, 0xc1a6u, 0x42d5u, 0x88d830344d6efe31uL)
    }
}

interface IUIAnimationTransitionFactory2Impl {
    fun CreateTransition(interpolator: COpaquePointer?, transition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x937d4916u, 0xc1a6u, 0x42d5u, 0x88d830344d6efe31uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x937d4916u, 0xc1a6u, 0x42d5u, 0x88d830344d6efe31uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionFactory2Impl).CreateTransition(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIAnimationTransitionLibrary_3(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAnimationTransitionLibrary_4(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAnimationTransitionLibrary_5(self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Double, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIUIAnimationTransitionLibrary_6(self: COpaquePointer?, a0: Double, a1: Double, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIUIAnimationTransitionLibrary_7(self: COpaquePointer?, a0: Double, a1: Double, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIUIAnimationTransitionLibrary_8(self: COpaquePointer?, a0: Double, a1: Double, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIUIAnimationTransitionLibrary_9(self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: Double, a4: Int, a5: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Double, Double, Double, Double, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, address(a5))

private fun abiIUIAnimationTransitionLibrary_10(self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: Double, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Double, Double, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4))

private fun abiIUIAnimationTransitionLibrary_11(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAnimationTransitionLibrary_12(self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Double, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIUIAnimationTransitionLibrary_13(self: COpaquePointer?, a0: Double, a1: Double, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIUIAnimationTransitionLibrary_14(self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Double, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

open class IUIAnimationTransitionLibrary(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateInstantaneousTransition(finalValue: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary_3(ptr, finalValue, transition))
    fun CreateInstantaneousTransition(finalValue: Double, transition: CValuesRef<*>?): Int = memScoped { CreateInstantaneousTransition(finalValue, transition?.getPointer(this)) }
    fun CreateConstantTransition(duration: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary_4(ptr, duration, transition))
    fun CreateConstantTransition(duration: Double, transition: CValuesRef<*>?): Int = memScoped { CreateConstantTransition(duration, transition?.getPointer(this)) }
    fun CreateDiscreteTransition(delay: Double, finalValue: Double, hold: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary_5(ptr, delay, finalValue, hold, transition))
    fun CreateDiscreteTransition(delay: Double, finalValue: Double, hold: Double, transition: CValuesRef<*>?): Int = memScoped { CreateDiscreteTransition(delay, finalValue, hold, transition?.getPointer(this)) }
    fun CreateLinearTransition(duration: Double, finalValue: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary_6(ptr, duration, finalValue, transition))
    fun CreateLinearTransition(duration: Double, finalValue: Double, transition: CValuesRef<*>?): Int = memScoped { CreateLinearTransition(duration, finalValue, transition?.getPointer(this)) }
    fun CreateLinearTransitionFromSpeed(speed: Double, finalValue: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary_7(ptr, speed, finalValue, transition))
    fun CreateLinearTransitionFromSpeed(speed: Double, finalValue: Double, transition: CValuesRef<*>?): Int = memScoped { CreateLinearTransitionFromSpeed(speed, finalValue, transition?.getPointer(this)) }
    fun CreateSinusoidalTransitionFromVelocity(duration: Double, period: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary_8(ptr, duration, period, transition))
    fun CreateSinusoidalTransitionFromVelocity(duration: Double, period: Double, transition: CValuesRef<*>?): Int = memScoped { CreateSinusoidalTransitionFromVelocity(duration, period, transition?.getPointer(this)) }
    fun CreateSinusoidalTransitionFromRange(duration: Double, minimumValue: Double, maximumValue: Double, period: Double, slope: Int, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary_9(ptr, duration, minimumValue, maximumValue, period, slope, transition))
    fun CreateSinusoidalTransitionFromRange(duration: Double, minimumValue: Double, maximumValue: Double, period: Double, slope: Int, transition: CValuesRef<*>?): Int = memScoped { CreateSinusoidalTransitionFromRange(duration, minimumValue, maximumValue, period, slope, transition?.getPointer(this)) }
    fun CreateAccelerateDecelerateTransition(duration: Double, finalValue: Double, accelerationRatio: Double, decelerationRatio: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary_10(ptr, duration, finalValue, accelerationRatio, decelerationRatio, transition))
    fun CreateAccelerateDecelerateTransition(duration: Double, finalValue: Double, accelerationRatio: Double, decelerationRatio: Double, transition: CValuesRef<*>?): Int = memScoped { CreateAccelerateDecelerateTransition(duration, finalValue, accelerationRatio, decelerationRatio, transition?.getPointer(this)) }
    fun CreateReversalTransition(duration: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary_11(ptr, duration, transition))
    fun CreateReversalTransition(duration: Double, transition: CValuesRef<*>?): Int = memScoped { CreateReversalTransition(duration, transition?.getPointer(this)) }
    fun CreateCubicTransition(duration: Double, finalValue: Double, finalVelocity: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary_12(ptr, duration, finalValue, finalVelocity, transition))
    fun CreateCubicTransition(duration: Double, finalValue: Double, finalVelocity: Double, transition: CValuesRef<*>?): Int = memScoped { CreateCubicTransition(duration, finalValue, finalVelocity, transition?.getPointer(this)) }
    fun CreateSmoothStopTransition(maximumDuration: Double, finalValue: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary_13(ptr, maximumDuration, finalValue, transition))
    fun CreateSmoothStopTransition(maximumDuration: Double, finalValue: Double, transition: CValuesRef<*>?): Int = memScoped { CreateSmoothStopTransition(maximumDuration, finalValue, transition?.getPointer(this)) }
    fun CreateParabolicTransitionFromAcceleration(finalValue: Double, finalVelocity: Double, acceleration: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary_14(ptr, finalValue, finalVelocity, acceleration, transition))
    fun CreateParabolicTransitionFromAcceleration(finalValue: Double, finalVelocity: Double, acceleration: Double, transition: CValuesRef<*>?): Int = memScoped { CreateParabolicTransitionFromAcceleration(finalValue, finalVelocity, acceleration, transition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca5a14b1u, 0xd24fu, 0x48b8u, 0x8fe4c78169ba954euL)
    }
}

interface IUIAnimationTransitionLibraryImpl {
    fun CreateInstantaneousTransition(finalValue: Double, transition: COpaquePointer?): Int
    fun CreateConstantTransition(duration: Double, transition: COpaquePointer?): Int
    fun CreateDiscreteTransition(delay: Double, finalValue: Double, hold: Double, transition: COpaquePointer?): Int
    fun CreateLinearTransition(duration: Double, finalValue: Double, transition: COpaquePointer?): Int
    fun CreateLinearTransitionFromSpeed(speed: Double, finalValue: Double, transition: COpaquePointer?): Int
    fun CreateSinusoidalTransitionFromVelocity(duration: Double, period: Double, transition: COpaquePointer?): Int
    fun CreateSinusoidalTransitionFromRange(duration: Double, minimumValue: Double, maximumValue: Double, period: Double, slope: Int, transition: COpaquePointer?): Int
    fun CreateAccelerateDecelerateTransition(duration: Double, finalValue: Double, accelerationRatio: Double, decelerationRatio: Double, transition: COpaquePointer?): Int
    fun CreateReversalTransition(duration: Double, transition: COpaquePointer?): Int
    fun CreateCubicTransition(duration: Double, finalValue: Double, finalVelocity: Double, transition: COpaquePointer?): Int
    fun CreateSmoothStopTransition(maximumDuration: Double, finalValue: Double, transition: COpaquePointer?): Int
    fun CreateParabolicTransitionFromAcceleration(finalValue: Double, finalVelocity: Double, acceleration: Double, transition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca5a14b1u, 0xd24fu, 0x48b8u, 0x8fe4c78169ba954euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xca5a14b1u, 0xd24fu, 0x48b8u, 0x8fe4c78169ba954euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibraryImpl).CreateInstantaneousTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibraryImpl).CreateConstantTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibraryImpl).CreateDiscreteTransition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibraryImpl).CreateLinearTransition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibraryImpl).CreateLinearTransitionFromSpeed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibraryImpl).CreateSinusoidalTransitionFromVelocity(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: Double, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibraryImpl).CreateSinusoidalTransitionFromRange(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: Double, a4: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibraryImpl).CreateAccelerateDecelerateTransition(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibraryImpl).CreateReversalTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibraryImpl).CreateCubicTransition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibraryImpl).CreateSmoothStopTransition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibraryImpl).CreateParabolicTransitionFromAcceleration(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIUIAnimationTransitionLibrary2_3(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAnimationTransitionLibrary2_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIUIAnimationTransitionLibrary2_5(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAnimationTransitionLibrary2_6(self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Double, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIUIAnimationTransitionLibrary2_7(self: COpaquePointer?, a0: Double, a1: CPointer<*>?, a2: UInt, a3: Double, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Double, Long, Int, Double, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), a3, address(a4))

private fun abiIUIAnimationTransitionLibrary2_8(self: COpaquePointer?, a0: Double, a1: Double, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIUIAnimationTransitionLibrary2_9(self: COpaquePointer?, a0: Double, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Double, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), address(a3))

private fun abiIUIAnimationTransitionLibrary2_10(self: COpaquePointer?, a0: Double, a1: Double, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIUIAnimationTransitionLibrary2_11(self: COpaquePointer?, a0: Double, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Double, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), address(a3))

private fun abiIUIAnimationTransitionLibrary2_12(self: COpaquePointer?, a0: Double, a1: Double, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIUIAnimationTransitionLibrary2_13(self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: Double, a4: Int, a5: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Double, Double, Double, Double, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, address(a5))

private fun abiIUIAnimationTransitionLibrary2_14(self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: Double, a4: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Double, Double, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4))

private fun abiIUIAnimationTransitionLibrary2_15(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAnimationTransitionLibrary2_16(self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Double, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIUIAnimationTransitionLibrary2_17(self: COpaquePointer?, a0: Double, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Double, Long, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3.toInt(), address(a4))

private fun abiIUIAnimationTransitionLibrary2_18(self: COpaquePointer?, a0: Double, a1: Double, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIUIAnimationTransitionLibrary2_19(self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Double, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIUIAnimationTransitionLibrary2_20(self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: Double, a4: Double, a5: Double, a6: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Double, Double, Double, Double, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5, address(a6))

private fun abiIUIAnimationTransitionLibrary2_21(self: COpaquePointer?, a0: Double, a1: CPointer<*>?, a2: UInt, a3: Double, a4: Double, a5: Double, a6: Double, a7: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Double, Long, Int, Double, Double, Double, Double, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), a3, a4, a5, a6, address(a7))

open class IUIAnimationTransitionLibrary2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateInstantaneousTransition(finalValue: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_3(ptr, finalValue, transition))
    fun CreateInstantaneousTransition(finalValue: Double, transition: CValuesRef<*>?): Int = memScoped { CreateInstantaneousTransition(finalValue, transition?.getPointer(this)) }
    fun CreateInstantaneousVectorTransition(finalValue: CPointer<*>?, cDimension: UInt, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_4(ptr, finalValue, cDimension, transition))
    fun CreateInstantaneousVectorTransition(finalValue: CValuesRef<*>?, cDimension: UInt, transition: CValuesRef<*>?): Int = memScoped { CreateInstantaneousVectorTransition(finalValue?.getPointer(this), cDimension, transition?.getPointer(this)) }
    fun CreateConstantTransition(duration: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_5(ptr, duration, transition))
    fun CreateConstantTransition(duration: Double, transition: CValuesRef<*>?): Int = memScoped { CreateConstantTransition(duration, transition?.getPointer(this)) }
    fun CreateDiscreteTransition(delay: Double, finalValue: Double, hold: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_6(ptr, delay, finalValue, hold, transition))
    fun CreateDiscreteTransition(delay: Double, finalValue: Double, hold: Double, transition: CValuesRef<*>?): Int = memScoped { CreateDiscreteTransition(delay, finalValue, hold, transition?.getPointer(this)) }
    fun CreateDiscreteVectorTransition(delay: Double, finalValue: CPointer<*>?, cDimension: UInt, hold: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_7(ptr, delay, finalValue, cDimension, hold, transition))
    fun CreateDiscreteVectorTransition(delay: Double, finalValue: CValuesRef<*>?, cDimension: UInt, hold: Double, transition: CValuesRef<*>?): Int = memScoped { CreateDiscreteVectorTransition(delay, finalValue?.getPointer(this), cDimension, hold, transition?.getPointer(this)) }
    fun CreateLinearTransition(duration: Double, finalValue: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_8(ptr, duration, finalValue, transition))
    fun CreateLinearTransition(duration: Double, finalValue: Double, transition: CValuesRef<*>?): Int = memScoped { CreateLinearTransition(duration, finalValue, transition?.getPointer(this)) }
    fun CreateLinearVectorTransition(duration: Double, finalValue: CPointer<*>?, cDimension: UInt, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_9(ptr, duration, finalValue, cDimension, transition))
    fun CreateLinearVectorTransition(duration: Double, finalValue: CValuesRef<*>?, cDimension: UInt, transition: CValuesRef<*>?): Int = memScoped { CreateLinearVectorTransition(duration, finalValue?.getPointer(this), cDimension, transition?.getPointer(this)) }
    fun CreateLinearTransitionFromSpeed(speed: Double, finalValue: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_10(ptr, speed, finalValue, transition))
    fun CreateLinearTransitionFromSpeed(speed: Double, finalValue: Double, transition: CValuesRef<*>?): Int = memScoped { CreateLinearTransitionFromSpeed(speed, finalValue, transition?.getPointer(this)) }
    fun CreateLinearVectorTransitionFromSpeed(speed: Double, finalValue: CPointer<*>?, cDimension: UInt, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_11(ptr, speed, finalValue, cDimension, transition))
    fun CreateLinearVectorTransitionFromSpeed(speed: Double, finalValue: CValuesRef<*>?, cDimension: UInt, transition: CValuesRef<*>?): Int = memScoped { CreateLinearVectorTransitionFromSpeed(speed, finalValue?.getPointer(this), cDimension, transition?.getPointer(this)) }
    fun CreateSinusoidalTransitionFromVelocity(duration: Double, period: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_12(ptr, duration, period, transition))
    fun CreateSinusoidalTransitionFromVelocity(duration: Double, period: Double, transition: CValuesRef<*>?): Int = memScoped { CreateSinusoidalTransitionFromVelocity(duration, period, transition?.getPointer(this)) }
    fun CreateSinusoidalTransitionFromRange(duration: Double, minimumValue: Double, maximumValue: Double, period: Double, slope: Int, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_13(ptr, duration, minimumValue, maximumValue, period, slope, transition))
    fun CreateSinusoidalTransitionFromRange(duration: Double, minimumValue: Double, maximumValue: Double, period: Double, slope: Int, transition: CValuesRef<*>?): Int = memScoped { CreateSinusoidalTransitionFromRange(duration, minimumValue, maximumValue, period, slope, transition?.getPointer(this)) }
    fun CreateAccelerateDecelerateTransition(duration: Double, finalValue: Double, accelerationRatio: Double, decelerationRatio: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_14(ptr, duration, finalValue, accelerationRatio, decelerationRatio, transition))
    fun CreateAccelerateDecelerateTransition(duration: Double, finalValue: Double, accelerationRatio: Double, decelerationRatio: Double, transition: CValuesRef<*>?): Int = memScoped { CreateAccelerateDecelerateTransition(duration, finalValue, accelerationRatio, decelerationRatio, transition?.getPointer(this)) }
    fun CreateReversalTransition(duration: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_15(ptr, duration, transition))
    fun CreateReversalTransition(duration: Double, transition: CValuesRef<*>?): Int = memScoped { CreateReversalTransition(duration, transition?.getPointer(this)) }
    fun CreateCubicTransition(duration: Double, finalValue: Double, finalVelocity: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_16(ptr, duration, finalValue, finalVelocity, transition))
    fun CreateCubicTransition(duration: Double, finalValue: Double, finalVelocity: Double, transition: CValuesRef<*>?): Int = memScoped { CreateCubicTransition(duration, finalValue, finalVelocity, transition?.getPointer(this)) }
    fun CreateCubicVectorTransition(duration: Double, finalValue: CPointer<*>?, finalVelocity: CPointer<*>?, cDimension: UInt, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_17(ptr, duration, finalValue, finalVelocity, cDimension, transition))
    fun CreateCubicVectorTransition(duration: Double, finalValue: CValuesRef<*>?, finalVelocity: CValuesRef<*>?, cDimension: UInt, transition: CValuesRef<*>?): Int = memScoped { CreateCubicVectorTransition(duration, finalValue?.getPointer(this), finalVelocity?.getPointer(this), cDimension, transition?.getPointer(this)) }
    fun CreateSmoothStopTransition(maximumDuration: Double, finalValue: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_18(ptr, maximumDuration, finalValue, transition))
    fun CreateSmoothStopTransition(maximumDuration: Double, finalValue: Double, transition: CValuesRef<*>?): Int = memScoped { CreateSmoothStopTransition(maximumDuration, finalValue, transition?.getPointer(this)) }
    fun CreateParabolicTransitionFromAcceleration(finalValue: Double, finalVelocity: Double, acceleration: Double, transition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_19(ptr, finalValue, finalVelocity, acceleration, transition))
    fun CreateParabolicTransitionFromAcceleration(finalValue: Double, finalVelocity: Double, acceleration: Double, transition: CValuesRef<*>?): Int = memScoped { CreateParabolicTransitionFromAcceleration(finalValue, finalVelocity, acceleration, transition?.getPointer(this)) }
    fun CreateCubicBezierLinearTransition(duration: Double, finalValue: Double, x1: Double, y1: Double, x2: Double, y2: Double, ppTransition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_20(ptr, duration, finalValue, x1, y1, x2, y2, ppTransition))
    fun CreateCubicBezierLinearTransition(duration: Double, finalValue: Double, x1: Double, y1: Double, x2: Double, y2: Double, ppTransition: CValuesRef<*>?): Int = memScoped { CreateCubicBezierLinearTransition(duration, finalValue, x1, y1, x2, y2, ppTransition?.getPointer(this)) }
    fun CreateCubicBezierLinearVectorTransition(duration: Double, finalValue: CPointer<*>?, cDimension: UInt, x1: Double, y1: Double, x2: Double, y2: Double, ppTransition: CPointer<*>?): Int = checkHresult(abiIUIAnimationTransitionLibrary2_21(ptr, duration, finalValue, cDimension, x1, y1, x2, y2, ppTransition))
    fun CreateCubicBezierLinearVectorTransition(duration: Double, finalValue: CValuesRef<*>?, cDimension: UInt, x1: Double, y1: Double, x2: Double, y2: Double, ppTransition: CValuesRef<*>?): Int = memScoped { CreateCubicBezierLinearVectorTransition(duration, finalValue?.getPointer(this), cDimension, x1, y1, x2, y2, ppTransition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3cfae53u, 0x9580u, 0x4ee3u, 0xb3632ece51b4af6auL)
    }
}

interface IUIAnimationTransitionLibrary2Impl {
    fun CreateInstantaneousTransition(finalValue: Double, transition: COpaquePointer?): Int
    fun CreateInstantaneousVectorTransition(finalValue: COpaquePointer?, cDimension: UInt, transition: COpaquePointer?): Int
    fun CreateConstantTransition(duration: Double, transition: COpaquePointer?): Int
    fun CreateDiscreteTransition(delay: Double, finalValue: Double, hold: Double, transition: COpaquePointer?): Int
    fun CreateDiscreteVectorTransition(delay: Double, finalValue: COpaquePointer?, cDimension: UInt, hold: Double, transition: COpaquePointer?): Int
    fun CreateLinearTransition(duration: Double, finalValue: Double, transition: COpaquePointer?): Int
    fun CreateLinearVectorTransition(duration: Double, finalValue: COpaquePointer?, cDimension: UInt, transition: COpaquePointer?): Int
    fun CreateLinearTransitionFromSpeed(speed: Double, finalValue: Double, transition: COpaquePointer?): Int
    fun CreateLinearVectorTransitionFromSpeed(speed: Double, finalValue: COpaquePointer?, cDimension: UInt, transition: COpaquePointer?): Int
    fun CreateSinusoidalTransitionFromVelocity(duration: Double, period: Double, transition: COpaquePointer?): Int
    fun CreateSinusoidalTransitionFromRange(duration: Double, minimumValue: Double, maximumValue: Double, period: Double, slope: Int, transition: COpaquePointer?): Int
    fun CreateAccelerateDecelerateTransition(duration: Double, finalValue: Double, accelerationRatio: Double, decelerationRatio: Double, transition: COpaquePointer?): Int
    fun CreateReversalTransition(duration: Double, transition: COpaquePointer?): Int
    fun CreateCubicTransition(duration: Double, finalValue: Double, finalVelocity: Double, transition: COpaquePointer?): Int
    fun CreateCubicVectorTransition(duration: Double, finalValue: COpaquePointer?, finalVelocity: COpaquePointer?, cDimension: UInt, transition: COpaquePointer?): Int
    fun CreateSmoothStopTransition(maximumDuration: Double, finalValue: Double, transition: COpaquePointer?): Int
    fun CreateParabolicTransitionFromAcceleration(finalValue: Double, finalVelocity: Double, acceleration: Double, transition: COpaquePointer?): Int
    fun CreateCubicBezierLinearTransition(duration: Double, finalValue: Double, x1: Double, y1: Double, x2: Double, y2: Double, ppTransition: COpaquePointer?): Int
    fun CreateCubicBezierLinearVectorTransition(duration: Double, finalValue: COpaquePointer?, cDimension: UInt, x1: Double, y1: Double, x2: Double, y2: Double, ppTransition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3cfae53u, 0x9580u, 0x4ee3u, 0xb3632ece51b4af6auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3cfae53u, 0x9580u, 0x4ee3u, 0xb3632ece51b4af6auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateInstantaneousTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateInstantaneousVectorTransition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateConstantTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateDiscreteTransition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer?, a2: UInt, a3: Double, a4: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateDiscreteVectorTransition(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateLinearTransition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateLinearVectorTransition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateLinearTransitionFromSpeed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateLinearVectorTransitionFromSpeed(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateSinusoidalTransitionFromVelocity(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: Double, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateSinusoidalTransitionFromRange(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: Double, a4: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateAccelerateDecelerateTransition(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateReversalTransition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateCubicTransition(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateCubicVectorTransition(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateSmoothStopTransition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateParabolicTransitionFromAcceleration(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: Double, a4: Double, a5: Double, a6: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateCubicBezierLinearTransition(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer?, a2: UInt, a3: Double, a4: Double, a5: Double, a6: Double, a7: COpaquePointer? -> implemented(self) { (it as IUIAnimationTransitionLibrary2Impl).CreateCubicBezierLinearVectorTransition(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIUIAnimationVariable_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationVariable_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationVariable_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationVariable_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationVariable_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationVariable_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationVariable_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationVariable_10(self: COpaquePointer?, a0: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationVariable_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationVariable_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationVariable_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUIAnimationVariable_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAnimationVariable_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationVariable_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAnimationVariable(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetValue(value0: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable_3(ptr, value0))
    fun GetValue(value0: CValuesRef<*>?): Int = memScoped { GetValue(value0?.getPointer(this)) }
    fun GetFinalValue(finalValue: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable_4(ptr, finalValue))
    fun GetFinalValue(finalValue: CValuesRef<*>?): Int = memScoped { GetFinalValue(finalValue?.getPointer(this)) }
    fun GetPreviousValue(previousValue: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable_5(ptr, previousValue))
    fun GetPreviousValue(previousValue: CValuesRef<*>?): Int = memScoped { GetPreviousValue(previousValue?.getPointer(this)) }
    fun GetIntegerValue(value0: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable_6(ptr, value0))
    fun GetIntegerValue(value0: CValuesRef<*>?): Int = memScoped { GetIntegerValue(value0?.getPointer(this)) }
    fun GetFinalIntegerValue(finalValue: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable_7(ptr, finalValue))
    fun GetFinalIntegerValue(finalValue: CValuesRef<*>?): Int = memScoped { GetFinalIntegerValue(finalValue?.getPointer(this)) }
    fun GetPreviousIntegerValue(previousValue: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable_8(ptr, previousValue))
    fun GetPreviousIntegerValue(previousValue: CValuesRef<*>?): Int = memScoped { GetPreviousIntegerValue(previousValue?.getPointer(this)) }
    fun GetCurrentStoryboard(storyboard: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable_9(ptr, storyboard))
    fun GetCurrentStoryboard(storyboard: CValuesRef<*>?): Int = memScoped { GetCurrentStoryboard(storyboard?.getPointer(this)) }
    fun SetLowerBound(bound: Double): Int = checkHresult(abiIUIAnimationVariable_10(ptr, bound))
    fun SetUpperBound(bound: Double): Int = checkHresult(abiIUIAnimationVariable_11(ptr, bound))
    fun SetRoundingMode(mode: Int): Int = checkHresult(abiIUIAnimationVariable_12(ptr, mode))
    fun SetTag(`object`: CPointer<*>?, id: UInt): Int = checkHresult(abiIUIAnimationVariable_13(ptr, `object`, id))
    fun SetTag(`object`: CValuesRef<*>?, id: UInt): Int = memScoped { SetTag(`object`?.getPointer(this), id) }
    fun GetTag(`object`: CPointer<*>?, id: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable_14(ptr, `object`, id))
    fun GetTag(`object`: CValuesRef<*>?, id: CValuesRef<*>?): Int = memScoped { GetTag(`object`?.getPointer(this), id?.getPointer(this)) }
    fun SetVariableChangeHandler(handler0: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable_15(ptr, handler0))
    fun SetVariableChangeHandler(handler0: CValuesRef<*>?): Int = memScoped { SetVariableChangeHandler(handler0?.getPointer(this)) }
    fun SetVariableIntegerChangeHandler(handler0: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable_16(ptr, handler0))
    fun SetVariableIntegerChangeHandler(handler0: CValuesRef<*>?): Int = memScoped { SetVariableIntegerChangeHandler(handler0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ceeb155u, 0x2849u, 0x4ce5u, 0x944891ff70e1e4d9uL)
    }
}

interface IUIAnimationVariableImpl {
    fun GetValue(value0: COpaquePointer?): Int
    fun GetFinalValue(finalValue: COpaquePointer?): Int
    fun GetPreviousValue(previousValue: COpaquePointer?): Int
    fun GetIntegerValue(value0: COpaquePointer?): Int
    fun GetFinalIntegerValue(finalValue: COpaquePointer?): Int
    fun GetPreviousIntegerValue(previousValue: COpaquePointer?): Int
    fun GetCurrentStoryboard(storyboard: COpaquePointer?): Int
    fun SetLowerBound(bound: Double): Int
    fun SetUpperBound(bound: Double): Int
    fun SetRoundingMode(mode: Int): Int
    fun SetTag(`object`: COpaquePointer?, id: UInt): Int
    fun GetTag(`object`: COpaquePointer?, id: COpaquePointer?): Int
    fun SetVariableChangeHandler(handler0: COpaquePointer?): Int
    fun SetVariableIntegerChangeHandler(handler0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ceeb155u, 0x2849u, 0x4ce5u, 0x944891ff70e1e4d9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8ceeb155u, 0x2849u, 0x4ce5u, 0x944891ff70e1e4d9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariableImpl).GetValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariableImpl).GetFinalValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariableImpl).GetPreviousValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariableImpl).GetIntegerValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariableImpl).GetFinalIntegerValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariableImpl).GetPreviousIntegerValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariableImpl).GetCurrentStoryboard(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationVariableImpl).SetLowerBound(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationVariableImpl).SetUpperBound(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAnimationVariableImpl).SetRoundingMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUIAnimationVariableImpl).SetTag(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariableImpl).GetTag(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariableImpl).SetVariableChangeHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariableImpl).SetVariableIntegerChangeHandler(a0) } },
            ))
        }
    }
}

private fun abiIUIAnimationVariable2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationVariable2_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationVariable2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUIAnimationVariable2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationVariable2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUIAnimationVariable2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationVariable2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUIAnimationVariable2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationVariable2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUIAnimationVariable2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationVariable2_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUIAnimationVariable2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationVariable2_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUIAnimationVariable2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationVariable2_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUIAnimationVariable2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAnimationVariable2_19(self: COpaquePointer?, a0: Double): Int = method(self, 19).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationVariable2_20(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUIAnimationVariable2_21(self: COpaquePointer?, a0: Double): Int = method(self, 21).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationVariable2_22(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUIAnimationVariable2_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAnimationVariable2_24(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIUIAnimationVariable2_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAnimationVariable2_26(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIUIAnimationVariable2_27(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIUIAnimationVariable2_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAnimationVariable2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDimension(dimension: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable2_3(ptr, dimension))
    fun GetDimension(dimension: CValuesRef<*>?): Int = memScoped { GetDimension(dimension?.getPointer(this)) }
    fun GetValue(value0: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable2_4(ptr, value0))
    fun GetValue(value0: CValuesRef<*>?): Int = memScoped { GetValue(value0?.getPointer(this)) }
    fun GetVectorValue(value0: CPointer<*>?, cDimension: UInt): Int = checkHresult(abiIUIAnimationVariable2_5(ptr, value0, cDimension))
    fun GetVectorValue(value0: CValuesRef<*>?, cDimension: UInt): Int = memScoped { GetVectorValue(value0?.getPointer(this), cDimension) }
    fun GetCurve(animation: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable2_6(ptr, animation))
    fun GetCurve(animation: CValuesRef<*>?): Int = memScoped { GetCurve(animation?.getPointer(this)) }
    fun GetVectorCurve(animation: CPointer<*>?, cDimension: UInt): Int = checkHresult(abiIUIAnimationVariable2_7(ptr, animation, cDimension))
    fun GetVectorCurve(animation: CValuesRef<*>?, cDimension: UInt): Int = memScoped { GetVectorCurve(animation?.getPointer(this), cDimension) }
    fun GetFinalValue(finalValue: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable2_8(ptr, finalValue))
    fun GetFinalValue(finalValue: CValuesRef<*>?): Int = memScoped { GetFinalValue(finalValue?.getPointer(this)) }
    fun GetFinalVectorValue(finalValue: CPointer<*>?, cDimension: UInt): Int = checkHresult(abiIUIAnimationVariable2_9(ptr, finalValue, cDimension))
    fun GetFinalVectorValue(finalValue: CValuesRef<*>?, cDimension: UInt): Int = memScoped { GetFinalVectorValue(finalValue?.getPointer(this), cDimension) }
    fun GetPreviousValue(previousValue: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable2_10(ptr, previousValue))
    fun GetPreviousValue(previousValue: CValuesRef<*>?): Int = memScoped { GetPreviousValue(previousValue?.getPointer(this)) }
    fun GetPreviousVectorValue(previousValue: CPointer<*>?, cDimension: UInt): Int = checkHresult(abiIUIAnimationVariable2_11(ptr, previousValue, cDimension))
    fun GetPreviousVectorValue(previousValue: CValuesRef<*>?, cDimension: UInt): Int = memScoped { GetPreviousVectorValue(previousValue?.getPointer(this), cDimension) }
    fun GetIntegerValue(value0: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable2_12(ptr, value0))
    fun GetIntegerValue(value0: CValuesRef<*>?): Int = memScoped { GetIntegerValue(value0?.getPointer(this)) }
    fun GetIntegerVectorValue(value0: CPointer<*>?, cDimension: UInt): Int = checkHresult(abiIUIAnimationVariable2_13(ptr, value0, cDimension))
    fun GetIntegerVectorValue(value0: CValuesRef<*>?, cDimension: UInt): Int = memScoped { GetIntegerVectorValue(value0?.getPointer(this), cDimension) }
    fun GetFinalIntegerValue(finalValue: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable2_14(ptr, finalValue))
    fun GetFinalIntegerValue(finalValue: CValuesRef<*>?): Int = memScoped { GetFinalIntegerValue(finalValue?.getPointer(this)) }
    fun GetFinalIntegerVectorValue(finalValue: CPointer<*>?, cDimension: UInt): Int = checkHresult(abiIUIAnimationVariable2_15(ptr, finalValue, cDimension))
    fun GetFinalIntegerVectorValue(finalValue: CValuesRef<*>?, cDimension: UInt): Int = memScoped { GetFinalIntegerVectorValue(finalValue?.getPointer(this), cDimension) }
    fun GetPreviousIntegerValue(previousValue: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable2_16(ptr, previousValue))
    fun GetPreviousIntegerValue(previousValue: CValuesRef<*>?): Int = memScoped { GetPreviousIntegerValue(previousValue?.getPointer(this)) }
    fun GetPreviousIntegerVectorValue(previousValue: CPointer<*>?, cDimension: UInt): Int = checkHresult(abiIUIAnimationVariable2_17(ptr, previousValue, cDimension))
    fun GetPreviousIntegerVectorValue(previousValue: CValuesRef<*>?, cDimension: UInt): Int = memScoped { GetPreviousIntegerVectorValue(previousValue?.getPointer(this), cDimension) }
    fun GetCurrentStoryboard(storyboard: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable2_18(ptr, storyboard))
    fun GetCurrentStoryboard(storyboard: CValuesRef<*>?): Int = memScoped { GetCurrentStoryboard(storyboard?.getPointer(this)) }
    fun SetLowerBound(bound: Double): Int = checkHresult(abiIUIAnimationVariable2_19(ptr, bound))
    fun SetLowerBoundVector(bound: CPointer<*>?, cDimension: UInt): Int = checkHresult(abiIUIAnimationVariable2_20(ptr, bound, cDimension))
    fun SetLowerBoundVector(bound: CValuesRef<*>?, cDimension: UInt): Int = memScoped { SetLowerBoundVector(bound?.getPointer(this), cDimension) }
    fun SetUpperBound(bound: Double): Int = checkHresult(abiIUIAnimationVariable2_21(ptr, bound))
    fun SetUpperBoundVector(bound: CPointer<*>?, cDimension: UInt): Int = checkHresult(abiIUIAnimationVariable2_22(ptr, bound, cDimension))
    fun SetUpperBoundVector(bound: CValuesRef<*>?, cDimension: UInt): Int = memScoped { SetUpperBoundVector(bound?.getPointer(this), cDimension) }
    fun SetRoundingMode(mode: Int): Int = checkHresult(abiIUIAnimationVariable2_23(ptr, mode))
    fun SetTag(`object`: CPointer<*>?, id: UInt): Int = checkHresult(abiIUIAnimationVariable2_24(ptr, `object`, id))
    fun SetTag(`object`: CValuesRef<*>?, id: UInt): Int = memScoped { SetTag(`object`?.getPointer(this), id) }
    fun GetTag(`object`: CPointer<*>?, id: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable2_25(ptr, `object`, id))
    fun GetTag(`object`: CValuesRef<*>?, id: CValuesRef<*>?): Int = memScoped { GetTag(`object`?.getPointer(this), id?.getPointer(this)) }
    fun SetVariableChangeHandler(handler0: CPointer<*>?, fRegisterForNextAnimationEvent: Int): Int = checkHresult(abiIUIAnimationVariable2_26(ptr, handler0, fRegisterForNextAnimationEvent))
    fun SetVariableChangeHandler(handler0: CValuesRef<*>?, fRegisterForNextAnimationEvent: Int): Int = memScoped { SetVariableChangeHandler(handler0?.getPointer(this), fRegisterForNextAnimationEvent) }
    fun SetVariableIntegerChangeHandler(handler0: CPointer<*>?, fRegisterForNextAnimationEvent: Int): Int = checkHresult(abiIUIAnimationVariable2_27(ptr, handler0, fRegisterForNextAnimationEvent))
    fun SetVariableIntegerChangeHandler(handler0: CValuesRef<*>?, fRegisterForNextAnimationEvent: Int): Int = memScoped { SetVariableIntegerChangeHandler(handler0?.getPointer(this), fRegisterForNextAnimationEvent) }
    fun SetVariableCurveChangeHandler(handler0: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariable2_28(ptr, handler0))
    fun SetVariableCurveChangeHandler(handler0: CValuesRef<*>?): Int = memScoped { SetVariableCurveChangeHandler(handler0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4914b304u, 0x96abu, 0x44d9u, 0x9e77d5109b7e7466uL)
    }
}

interface IUIAnimationVariable2Impl {
    fun GetDimension(dimension: COpaquePointer?): Int
    fun GetValue(value0: COpaquePointer?): Int
    fun GetVectorValue(value0: COpaquePointer?, cDimension: UInt): Int
    fun GetCurve(animation: COpaquePointer?): Int
    fun GetVectorCurve(animation: COpaquePointer?, cDimension: UInt): Int
    fun GetFinalValue(finalValue: COpaquePointer?): Int
    fun GetFinalVectorValue(finalValue: COpaquePointer?, cDimension: UInt): Int
    fun GetPreviousValue(previousValue: COpaquePointer?): Int
    fun GetPreviousVectorValue(previousValue: COpaquePointer?, cDimension: UInt): Int
    fun GetIntegerValue(value0: COpaquePointer?): Int
    fun GetIntegerVectorValue(value0: COpaquePointer?, cDimension: UInt): Int
    fun GetFinalIntegerValue(finalValue: COpaquePointer?): Int
    fun GetFinalIntegerVectorValue(finalValue: COpaquePointer?, cDimension: UInt): Int
    fun GetPreviousIntegerValue(previousValue: COpaquePointer?): Int
    fun GetPreviousIntegerVectorValue(previousValue: COpaquePointer?, cDimension: UInt): Int
    fun GetCurrentStoryboard(storyboard: COpaquePointer?): Int
    fun SetLowerBound(bound: Double): Int
    fun SetLowerBoundVector(bound: COpaquePointer?, cDimension: UInt): Int
    fun SetUpperBound(bound: Double): Int
    fun SetUpperBoundVector(bound: COpaquePointer?, cDimension: UInt): Int
    fun SetRoundingMode(mode: Int): Int
    fun SetTag(`object`: COpaquePointer?, id: UInt): Int
    fun GetTag(`object`: COpaquePointer?, id: COpaquePointer?): Int
    fun SetVariableChangeHandler(handler0: COpaquePointer?, fRegisterForNextAnimationEvent: Int): Int
    fun SetVariableIntegerChangeHandler(handler0: COpaquePointer?, fRegisterForNextAnimationEvent: Int): Int
    fun SetVariableCurveChangeHandler(handler0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4914b304u, 0x96abu, 0x44d9u, 0x9e77d5109b7e7466uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4914b304u, 0x96abu, 0x44d9u, 0x9e77d5109b7e7466uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariable2Impl).GetDimension(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariable2Impl).GetValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUIAnimationVariable2Impl).GetVectorValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariable2Impl).GetCurve(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUIAnimationVariable2Impl).GetVectorCurve(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariable2Impl).GetFinalValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUIAnimationVariable2Impl).GetFinalVectorValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariable2Impl).GetPreviousValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUIAnimationVariable2Impl).GetPreviousVectorValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariable2Impl).GetIntegerValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUIAnimationVariable2Impl).GetIntegerVectorValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariable2Impl).GetFinalIntegerValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUIAnimationVariable2Impl).GetFinalIntegerVectorValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariable2Impl).GetPreviousIntegerValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUIAnimationVariable2Impl).GetPreviousIntegerVectorValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariable2Impl).GetCurrentStoryboard(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationVariable2Impl).SetLowerBound(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUIAnimationVariable2Impl).SetLowerBoundVector(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAnimationVariable2Impl).SetUpperBound(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUIAnimationVariable2Impl).SetUpperBoundVector(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAnimationVariable2Impl).SetRoundingMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IUIAnimationVariable2Impl).SetTag(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariable2Impl).GetTag(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IUIAnimationVariable2Impl).SetVariableChangeHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IUIAnimationVariable2Impl).SetVariableIntegerChangeHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariable2Impl).SetVariableCurveChangeHandler(a0) } },
            ))
        }
    }
}

private fun abiIUIAnimationVariableChangeHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Double, a3: Double): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Double, Double) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3)

open class IUIAnimationVariableChangeHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnValueChanged(storyboard: CPointer<*>?, variable: CPointer<*>?, newValue: Double, previousValue: Double): Int = checkHresult(abiIUIAnimationVariableChangeHandler_3(ptr, storyboard, variable, newValue, previousValue))
    fun OnValueChanged(storyboard: CValuesRef<*>?, variable: CValuesRef<*>?, newValue: Double, previousValue: Double): Int = memScoped { OnValueChanged(storyboard?.getPointer(this), variable?.getPointer(this), newValue, previousValue) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6358b7bau, 0x87d2u, 0x42d5u, 0xbf7182e919dd5862uL)
    }
}

interface IUIAnimationVariableChangeHandlerImpl {
    fun OnValueChanged(storyboard: COpaquePointer?, variable: COpaquePointer?, newValue: Double, previousValue: Double): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6358b7bau, 0x87d2u, 0x42d5u, 0xbf7182e919dd5862uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6358b7bau, 0x87d2u, 0x42d5u, 0xbf7182e919dd5862uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Double, a3: Double -> implemented(self) { (it as IUIAnimationVariableChangeHandlerImpl).OnValueChanged(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIUIAnimationVariableChangeHandler2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt())

open class IUIAnimationVariableChangeHandler2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnValueChanged(storyboard: CPointer<*>?, variable: CPointer<*>?, newValue: CPointer<*>?, previousValue: CPointer<*>?, cDimension: UInt): Int = checkHresult(abiIUIAnimationVariableChangeHandler2_3(ptr, storyboard, variable, newValue, previousValue, cDimension))
    fun OnValueChanged(storyboard: CValuesRef<*>?, variable: CValuesRef<*>?, newValue: CValuesRef<*>?, previousValue: CValuesRef<*>?, cDimension: UInt): Int = memScoped { OnValueChanged(storyboard?.getPointer(this), variable?.getPointer(this), newValue?.getPointer(this), previousValue?.getPointer(this), cDimension) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63acc8d2u, 0x6eaeu, 0x4bb0u, 0xb879586dd8cfbe42uL)
    }
}

interface IUIAnimationVariableChangeHandler2Impl {
    fun OnValueChanged(storyboard: COpaquePointer?, variable: COpaquePointer?, newValue: COpaquePointer?, previousValue: COpaquePointer?, cDimension: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63acc8d2u, 0x6eaeu, 0x4bb0u, 0xb879586dd8cfbe42uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x63acc8d2u, 0x6eaeu, 0x4bb0u, 0xb879586dd8cfbe42uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IUIAnimationVariableChangeHandler2Impl).OnValueChanged(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIUIAnimationVariableCurveChangeHandler2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAnimationVariableCurveChangeHandler2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnCurveChanged(variable: CPointer<*>?): Int = checkHresult(abiIUIAnimationVariableCurveChangeHandler2_3(ptr, variable))
    fun OnCurveChanged(variable: CValuesRef<*>?): Int = memScoped { OnCurveChanged(variable?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72895e91u, 0x145u, 0x4c21u, 0x91925aab40eddf80uL)
    }
}

interface IUIAnimationVariableCurveChangeHandler2Impl {
    fun OnCurveChanged(variable: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72895e91u, 0x145u, 0x4c21u, 0x91925aab40eddf80uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x72895e91u, 0x145u, 0x4c21u, 0x91925aab40eddf80uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAnimationVariableCurveChangeHandler2Impl).OnCurveChanged(a0) } },
            ))
        }
    }
}

private fun abiIUIAnimationVariableIntegerChangeHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3)

open class IUIAnimationVariableIntegerChangeHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnIntegerValueChanged(storyboard: CPointer<*>?, variable: CPointer<*>?, newValue: Int, previousValue: Int): Int = checkHresult(abiIUIAnimationVariableIntegerChangeHandler_3(ptr, storyboard, variable, newValue, previousValue))
    fun OnIntegerValueChanged(storyboard: CValuesRef<*>?, variable: CValuesRef<*>?, newValue: Int, previousValue: Int): Int = memScoped { OnIntegerValueChanged(storyboard?.getPointer(this), variable?.getPointer(this), newValue, previousValue) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb3e1550u, 0x356eu, 0x44b0u, 0x99da85ac6017865euL)
    }
}

interface IUIAnimationVariableIntegerChangeHandlerImpl {
    fun OnIntegerValueChanged(storyboard: COpaquePointer?, variable: COpaquePointer?, newValue: Int, previousValue: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb3e1550u, 0x356eu, 0x44b0u, 0x99da85ac6017865euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb3e1550u, 0x356eu, 0x44b0u, 0x99da85ac6017865euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int -> implemented(self) { (it as IUIAnimationVariableIntegerChangeHandlerImpl).OnIntegerValueChanged(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIUIAnimationVariableIntegerChangeHandler2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt())

open class IUIAnimationVariableIntegerChangeHandler2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnIntegerValueChanged(storyboard: CPointer<*>?, variable: CPointer<*>?, newValue: CPointer<*>?, previousValue: CPointer<*>?, cDimension: UInt): Int = checkHresult(abiIUIAnimationVariableIntegerChangeHandler2_3(ptr, storyboard, variable, newValue, previousValue, cDimension))
    fun OnIntegerValueChanged(storyboard: CValuesRef<*>?, variable: CValuesRef<*>?, newValue: CValuesRef<*>?, previousValue: CValuesRef<*>?, cDimension: UInt): Int = memScoped { OnIntegerValueChanged(storyboard?.getPointer(this), variable?.getPointer(this), newValue?.getPointer(this), previousValue?.getPointer(this), cDimension) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x829b6cf1u, 0x4f3au, 0x4412u, 0xae09b243eb4c6b58uL)
    }
}

interface IUIAnimationVariableIntegerChangeHandler2Impl {
    fun OnIntegerValueChanged(storyboard: COpaquePointer?, variable: COpaquePointer?, newValue: COpaquePointer?, previousValue: COpaquePointer?, cDimension: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x829b6cf1u, 0x4f3au, 0x4412u, 0xae09b243eb4c6b58uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x829b6cf1u, 0x4f3au, 0x4412u, 0xae09b243eb4c6b58uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IUIAnimationVariableIntegerChangeHandler2Impl).OnIntegerValueChanged(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

val UIAnimationManager: CValue<GUID> get() = guidOf(0x4c1fc63au, 0x695cu, 0x47e8u, 0xa3391a194be3d0b8uL)

val UIAnimationManager2: CValue<GUID> get() = guidOf(0xd25d8842u, 0x8884u, 0x4a4au, 0xb321091314379bdduL)

val UIAnimationTimer: CValue<GUID> get() = guidOf(0xbfcd4a0cu, 0x6b6u, 0x4384u, 0xb7680daa792c380euL)

val UIAnimationTransitionFactory: CValue<GUID> get() = guidOf(0x8a9b1cddu, 0xfcd7u, 0x419cu, 0x8b4442fd17db1887uL)

val UIAnimationTransitionFactory2: CValue<GUID> get() = guidOf(0x84302f97u, 0x7f7bu, 0x4040u, 0xb19072ac9d18e420uL)

val UIAnimationTransitionLibrary: CValue<GUID> get() = guidOf(0x1d6322adu, 0xaa85u, 0x4ef5u, 0xa82886d71067d145uL)

val UIAnimationTransitionLibrary2: CValue<GUID> get() = guidOf(0x812f944au, 0xc5c8u, 0x4cd9u, 0xb0a6b3da802f228duL)

typealias UI_ANIMATION_DEPENDENCIES = Int

const val UI_ANIMATION_DEPENDENCY_NONE: Int = 0

const val UI_ANIMATION_DEPENDENCY_INTERMEDIATE_VALUES: Int = 1

const val UI_ANIMATION_DEPENDENCY_FINAL_VALUE: Int = 2

const val UI_ANIMATION_DEPENDENCY_FINAL_VELOCITY: Int = 4

const val UI_ANIMATION_DEPENDENCY_DURATION: Int = 8

typealias UI_ANIMATION_IDLE_BEHAVIOR = Int

const val UI_ANIMATION_IDLE_BEHAVIOR_CONTINUE: Int = 0

const val UI_ANIMATION_IDLE_BEHAVIOR_DISABLE: Int = 1

typealias UI_ANIMATION_KEYFRAME = Long

typealias UI_ANIMATION_MANAGER_STATUS = Int

const val UI_ANIMATION_MANAGER_IDLE: Int = 0

const val UI_ANIMATION_MANAGER_BUSY: Int = 1

typealias UI_ANIMATION_MODE = Int

const val UI_ANIMATION_MODE_DISABLED: Int = 0

const val UI_ANIMATION_MODE_SYSTEM_DEFAULT: Int = 1

const val UI_ANIMATION_MODE_ENABLED: Int = 2

typealias UI_ANIMATION_PRIORITY_EFFECT = Int

const val UI_ANIMATION_PRIORITY_EFFECT_FAILURE: Int = 0

const val UI_ANIMATION_PRIORITY_EFFECT_DELAY: Int = 1

typealias UI_ANIMATION_REPEAT_MODE = Int

const val UI_ANIMATION_REPEAT_MODE_NORMAL: Int = 0

const val UI_ANIMATION_REPEAT_MODE_ALTERNATE: Int = 1

typealias UI_ANIMATION_ROUNDING_MODE = Int

const val UI_ANIMATION_ROUNDING_NEAREST: Int = 0

const val UI_ANIMATION_ROUNDING_FLOOR: Int = 1

const val UI_ANIMATION_ROUNDING_CEILING: Int = 2

typealias UI_ANIMATION_SCHEDULING_RESULT = Int

const val UI_ANIMATION_SCHEDULING_UNEXPECTED_FAILURE: Int = 0

const val UI_ANIMATION_SCHEDULING_INSUFFICIENT_PRIORITY: Int = 1

const val UI_ANIMATION_SCHEDULING_ALREADY_SCHEDULED: Int = 2

const val UI_ANIMATION_SCHEDULING_SUCCEEDED: Int = 3

const val UI_ANIMATION_SCHEDULING_DEFERRED: Int = 4

typealias UI_ANIMATION_SLOPE = Int

const val UI_ANIMATION_SLOPE_INCREASING: Int = 0

const val UI_ANIMATION_SLOPE_DECREASING: Int = 1

typealias UI_ANIMATION_STORYBOARD_STATUS = Int

const val UI_ANIMATION_STORYBOARD_BUILDING: Int = 0

const val UI_ANIMATION_STORYBOARD_SCHEDULED: Int = 1

const val UI_ANIMATION_STORYBOARD_CANCELLED: Int = 2

const val UI_ANIMATION_STORYBOARD_PLAYING: Int = 3

const val UI_ANIMATION_STORYBOARD_TRUNCATED: Int = 4

const val UI_ANIMATION_STORYBOARD_FINISHED: Int = 5

const val UI_ANIMATION_STORYBOARD_READY: Int = 6

const val UI_ANIMATION_STORYBOARD_INSUFFICIENT_PRIORITY: Int = 7

typealias UI_ANIMATION_TIMER_CLIENT_STATUS = Int

const val UI_ANIMATION_TIMER_CLIENT_IDLE: Int = 0

const val UI_ANIMATION_TIMER_CLIENT_BUSY: Int = 1

typealias UI_ANIMATION_UPDATE_RESULT = Int

const val UI_ANIMATION_UPDATE_NO_CHANGE: Int = 0

const val UI_ANIMATION_UPDATE_VARIABLES_CHANGED: Int = 1

