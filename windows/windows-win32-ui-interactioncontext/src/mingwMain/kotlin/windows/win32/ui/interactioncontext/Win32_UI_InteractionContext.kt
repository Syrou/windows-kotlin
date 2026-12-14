@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.interactioncontext

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(30)

fun CreateInteractionContext(interactionContext: CPointer<*>?): Int = proc(procs, 0, "NInput.dll", "CreateInteractionContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(interactionContext))

fun CreateInteractionContext(interactionContext: CValuesRef<*>?): Int = memScoped { CreateInteractionContext(interactionContext?.getPointer(this)) }

fun DestroyInteractionContext(interactionContext: CPointer<*>?): Int = proc(procs, 1, "NInput.dll", "DestroyInteractionContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(interactionContext))

fun DestroyInteractionContext(interactionContext: CValuesRef<*>?): Int = memScoped { DestroyInteractionContext(interactionContext?.getPointer(this)) }

fun RegisterOutputCallbackInteractionContext(interactionContext: CPointer<*>?, outputCallback: CPointer<*>?, clientData: CPointer<*>?): Int = proc(procs, 2, "NInput.dll", "RegisterOutputCallbackInteractionContext").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(interactionContext), address(outputCallback), address(clientData))

fun RegisterOutputCallbackInteractionContext(interactionContext: CValuesRef<*>?, outputCallback: CValuesRef<*>?, clientData: CValuesRef<*>?): Int = memScoped { RegisterOutputCallbackInteractionContext(interactionContext?.getPointer(this), outputCallback?.getPointer(this), clientData?.getPointer(this)) }

fun RegisterOutputCallbackInteractionContext2(interactionContext: CPointer<*>?, outputCallback: CPointer<*>?, clientData: CPointer<*>?): Int = proc(procs, 3, "NInput.dll", "RegisterOutputCallbackInteractionContext2").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(interactionContext), address(outputCallback), address(clientData))

fun RegisterOutputCallbackInteractionContext2(interactionContext: CValuesRef<*>?, outputCallback: CValuesRef<*>?, clientData: CValuesRef<*>?): Int = memScoped { RegisterOutputCallbackInteractionContext2(interactionContext?.getPointer(this), outputCallback?.getPointer(this), clientData?.getPointer(this)) }

fun SetInteractionConfigurationInteractionContext(interactionContext: CPointer<*>?, configurationCount: UInt, configuration: CPointer<*>?): Int = proc(procs, 4, "NInput.dll", "SetInteractionConfigurationInteractionContext").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(interactionContext), configurationCount.toInt(), address(configuration))

fun SetInteractionConfigurationInteractionContext(interactionContext: CValuesRef<*>?, configurationCount: UInt, configuration: CValuesRef<*>?): Int = memScoped { SetInteractionConfigurationInteractionContext(interactionContext?.getPointer(this), configurationCount, configuration?.getPointer(this)) }

fun GetInteractionConfigurationInteractionContext(interactionContext: CPointer<*>?, configurationCount: UInt, configuration: CPointer<*>?): Int = proc(procs, 5, "NInput.dll", "GetInteractionConfigurationInteractionContext").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(interactionContext), configurationCount.toInt(), address(configuration))

fun GetInteractionConfigurationInteractionContext(interactionContext: CValuesRef<*>?, configurationCount: UInt, configuration: CValuesRef<*>?): Int = memScoped { GetInteractionConfigurationInteractionContext(interactionContext?.getPointer(this), configurationCount, configuration?.getPointer(this)) }

fun SetPropertyInteractionContext(interactionContext: CPointer<*>?, contextProperty: Int, value0: UInt): Int = proc(procs, 6, "NInput.dll", "SetPropertyInteractionContext").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(interactionContext), contextProperty, value0.toInt())

fun SetPropertyInteractionContext(interactionContext: CValuesRef<*>?, contextProperty: Int, value0: UInt): Int = memScoped { SetPropertyInteractionContext(interactionContext?.getPointer(this), contextProperty, value0) }

fun GetPropertyInteractionContext(interactionContext: CPointer<*>?, contextProperty: Int, value0: CPointer<*>?): Int = proc(procs, 7, "NInput.dll", "GetPropertyInteractionContext").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(interactionContext), contextProperty, address(value0))

fun GetPropertyInteractionContext(interactionContext: CValuesRef<*>?, contextProperty: Int, value0: CValuesRef<*>?): Int = memScoped { GetPropertyInteractionContext(interactionContext?.getPointer(this), contextProperty, value0?.getPointer(this)) }

fun SetInertiaParameterInteractionContext(interactionContext: CPointer<*>?, inertiaParameter: Int, value0: Float): Int = proc(procs, 8, "NInput.dll", "SetInertiaParameterInteractionContext").toCPointer<CFunction<(Long, Int, Float) -> Int>>()!!(address(interactionContext), inertiaParameter, value0)

fun SetInertiaParameterInteractionContext(interactionContext: CValuesRef<*>?, inertiaParameter: Int, value0: Float): Int = memScoped { SetInertiaParameterInteractionContext(interactionContext?.getPointer(this), inertiaParameter, value0) }

fun GetInertiaParameterInteractionContext(interactionContext: CPointer<*>?, inertiaParameter: Int, value0: CPointer<*>?): Int = proc(procs, 9, "NInput.dll", "GetInertiaParameterInteractionContext").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(interactionContext), inertiaParameter, address(value0))

fun GetInertiaParameterInteractionContext(interactionContext: CValuesRef<*>?, inertiaParameter: Int, value0: CValuesRef<*>?): Int = memScoped { GetInertiaParameterInteractionContext(interactionContext?.getPointer(this), inertiaParameter, value0?.getPointer(this)) }

fun SetCrossSlideParametersInteractionContext(interactionContext: CPointer<*>?, parameterCount: UInt, crossSlideParameters: CPointer<*>?): Int = proc(procs, 10, "NInput.dll", "SetCrossSlideParametersInteractionContext").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(interactionContext), parameterCount.toInt(), address(crossSlideParameters))

fun SetCrossSlideParametersInteractionContext(interactionContext: CValuesRef<*>?, parameterCount: UInt, crossSlideParameters: CValuesRef<*>?): Int = memScoped { SetCrossSlideParametersInteractionContext(interactionContext?.getPointer(this), parameterCount, crossSlideParameters?.getPointer(this)) }

fun GetCrossSlideParameterInteractionContext(interactionContext: CPointer<*>?, threshold: Int, distance: CPointer<*>?): Int = proc(procs, 11, "NInput.dll", "GetCrossSlideParameterInteractionContext").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(interactionContext), threshold, address(distance))

fun GetCrossSlideParameterInteractionContext(interactionContext: CValuesRef<*>?, threshold: Int, distance: CValuesRef<*>?): Int = memScoped { GetCrossSlideParameterInteractionContext(interactionContext?.getPointer(this), threshold, distance?.getPointer(this)) }

fun SetTapParameterInteractionContext(interactionContext: CPointer<*>?, parameter: Int, value0: Float): Int = proc(procs, 12, "NInput.dll", "SetTapParameterInteractionContext").toCPointer<CFunction<(Long, Int, Float) -> Int>>()!!(address(interactionContext), parameter, value0)

fun SetTapParameterInteractionContext(interactionContext: CValuesRef<*>?, parameter: Int, value0: Float): Int = memScoped { SetTapParameterInteractionContext(interactionContext?.getPointer(this), parameter, value0) }

fun GetTapParameterInteractionContext(interactionContext: CPointer<*>?, parameter: Int, value0: CPointer<*>?): Int = proc(procs, 13, "NInput.dll", "GetTapParameterInteractionContext").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(interactionContext), parameter, address(value0))

fun GetTapParameterInteractionContext(interactionContext: CValuesRef<*>?, parameter: Int, value0: CValuesRef<*>?): Int = memScoped { GetTapParameterInteractionContext(interactionContext?.getPointer(this), parameter, value0?.getPointer(this)) }

fun SetHoldParameterInteractionContext(interactionContext: CPointer<*>?, parameter: Int, value0: Float): Int = proc(procs, 14, "NInput.dll", "SetHoldParameterInteractionContext").toCPointer<CFunction<(Long, Int, Float) -> Int>>()!!(address(interactionContext), parameter, value0)

fun SetHoldParameterInteractionContext(interactionContext: CValuesRef<*>?, parameter: Int, value0: Float): Int = memScoped { SetHoldParameterInteractionContext(interactionContext?.getPointer(this), parameter, value0) }

fun GetHoldParameterInteractionContext(interactionContext: CPointer<*>?, parameter: Int, value0: CPointer<*>?): Int = proc(procs, 15, "NInput.dll", "GetHoldParameterInteractionContext").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(interactionContext), parameter, address(value0))

fun GetHoldParameterInteractionContext(interactionContext: CValuesRef<*>?, parameter: Int, value0: CValuesRef<*>?): Int = memScoped { GetHoldParameterInteractionContext(interactionContext?.getPointer(this), parameter, value0?.getPointer(this)) }

fun SetTranslationParameterInteractionContext(interactionContext: CPointer<*>?, parameter: Int, value0: Float): Int = proc(procs, 16, "NInput.dll", "SetTranslationParameterInteractionContext").toCPointer<CFunction<(Long, Int, Float) -> Int>>()!!(address(interactionContext), parameter, value0)

fun SetTranslationParameterInteractionContext(interactionContext: CValuesRef<*>?, parameter: Int, value0: Float): Int = memScoped { SetTranslationParameterInteractionContext(interactionContext?.getPointer(this), parameter, value0) }

fun GetTranslationParameterInteractionContext(interactionContext: CPointer<*>?, parameter: Int, value0: CPointer<*>?): Int = proc(procs, 17, "NInput.dll", "GetTranslationParameterInteractionContext").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(interactionContext), parameter, address(value0))

fun GetTranslationParameterInteractionContext(interactionContext: CValuesRef<*>?, parameter: Int, value0: CValuesRef<*>?): Int = memScoped { GetTranslationParameterInteractionContext(interactionContext?.getPointer(this), parameter, value0?.getPointer(this)) }

fun SetMouseWheelParameterInteractionContext(interactionContext: CPointer<*>?, parameter: Int, value0: Float): Int = proc(procs, 18, "NInput.dll", "SetMouseWheelParameterInteractionContext").toCPointer<CFunction<(Long, Int, Float) -> Int>>()!!(address(interactionContext), parameter, value0)

fun SetMouseWheelParameterInteractionContext(interactionContext: CValuesRef<*>?, parameter: Int, value0: Float): Int = memScoped { SetMouseWheelParameterInteractionContext(interactionContext?.getPointer(this), parameter, value0) }

fun GetMouseWheelParameterInteractionContext(interactionContext: CPointer<*>?, parameter: Int, value0: CPointer<*>?): Int = proc(procs, 19, "NInput.dll", "GetMouseWheelParameterInteractionContext").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(interactionContext), parameter, address(value0))

fun GetMouseWheelParameterInteractionContext(interactionContext: CValuesRef<*>?, parameter: Int, value0: CValuesRef<*>?): Int = memScoped { GetMouseWheelParameterInteractionContext(interactionContext?.getPointer(this), parameter, value0?.getPointer(this)) }

fun ResetInteractionContext(interactionContext: CPointer<*>?): Int = proc(procs, 20, "NInput.dll", "ResetInteractionContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(interactionContext))

fun ResetInteractionContext(interactionContext: CValuesRef<*>?): Int = memScoped { ResetInteractionContext(interactionContext?.getPointer(this)) }

fun GetStateInteractionContext(interactionContext: CPointer<*>?, pointerInfo: CPointer<*>?, state: CPointer<*>?): Int = proc(procs, 21, "NInput.dll", "GetStateInteractionContext").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(interactionContext), address(pointerInfo), address(state))

fun GetStateInteractionContext(interactionContext: CValuesRef<*>?, pointerInfo: CValuesRef<*>?, state: CValuesRef<*>?): Int = memScoped { GetStateInteractionContext(interactionContext?.getPointer(this), pointerInfo?.getPointer(this), state?.getPointer(this)) }

fun AddPointerInteractionContext(interactionContext: CPointer<*>?, pointerId: UInt): Int = proc(procs, 22, "NInput.dll", "AddPointerInteractionContext").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(interactionContext), pointerId.toInt())

fun AddPointerInteractionContext(interactionContext: CValuesRef<*>?, pointerId: UInt): Int = memScoped { AddPointerInteractionContext(interactionContext?.getPointer(this), pointerId) }

fun RemovePointerInteractionContext(interactionContext: CPointer<*>?, pointerId: UInt): Int = proc(procs, 23, "NInput.dll", "RemovePointerInteractionContext").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(interactionContext), pointerId.toInt())

fun RemovePointerInteractionContext(interactionContext: CValuesRef<*>?, pointerId: UInt): Int = memScoped { RemovePointerInteractionContext(interactionContext?.getPointer(this), pointerId) }

fun ProcessPointerFramesInteractionContext(interactionContext: CPointer<*>?, entriesCount: UInt, pointerCount: UInt, pointerInfo: CPointer<*>?): Int = proc(procs, 24, "NInput.dll", "ProcessPointerFramesInteractionContext").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(interactionContext), entriesCount.toInt(), pointerCount.toInt(), address(pointerInfo))

fun ProcessPointerFramesInteractionContext(interactionContext: CValuesRef<*>?, entriesCount: UInt, pointerCount: UInt, pointerInfo: CValuesRef<*>?): Int = memScoped { ProcessPointerFramesInteractionContext(interactionContext?.getPointer(this), entriesCount, pointerCount, pointerInfo?.getPointer(this)) }

fun BufferPointerPacketsInteractionContext(interactionContext: CPointer<*>?, entriesCount: UInt, pointerInfo: CPointer<*>?): Int = proc(procs, 25, "NInput.dll", "BufferPointerPacketsInteractionContext").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(interactionContext), entriesCount.toInt(), address(pointerInfo))

fun BufferPointerPacketsInteractionContext(interactionContext: CValuesRef<*>?, entriesCount: UInt, pointerInfo: CValuesRef<*>?): Int = memScoped { BufferPointerPacketsInteractionContext(interactionContext?.getPointer(this), entriesCount, pointerInfo?.getPointer(this)) }

fun ProcessBufferedPacketsInteractionContext(interactionContext: CPointer<*>?): Int = proc(procs, 26, "NInput.dll", "ProcessBufferedPacketsInteractionContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(interactionContext))

fun ProcessBufferedPacketsInteractionContext(interactionContext: CValuesRef<*>?): Int = memScoped { ProcessBufferedPacketsInteractionContext(interactionContext?.getPointer(this)) }

fun ProcessInertiaInteractionContext(interactionContext: CPointer<*>?): Int = proc(procs, 27, "NInput.dll", "ProcessInertiaInteractionContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(interactionContext))

fun ProcessInertiaInteractionContext(interactionContext: CValuesRef<*>?): Int = memScoped { ProcessInertiaInteractionContext(interactionContext?.getPointer(this)) }

fun StopInteractionContext(interactionContext: CPointer<*>?): Int = proc(procs, 28, "NInput.dll", "StopInteractionContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(interactionContext))

fun StopInteractionContext(interactionContext: CValuesRef<*>?): Int = memScoped { StopInteractionContext(interactionContext?.getPointer(this)) }

fun SetPivotInteractionContext(interactionContext: CPointer<*>?, x: Float, y: Float, radius: Float): Int = proc(procs, 29, "NInput.dll", "SetPivotInteractionContext").toCPointer<CFunction<(Long, Float, Float, Float) -> Int>>()!!(address(interactionContext), x, y, radius)

fun SetPivotInteractionContext(interactionContext: CValuesRef<*>?, x: Float, y: Float, radius: Float): Int = memScoped { SetPivotInteractionContext(interactionContext?.getPointer(this), x, y, radius) }

typealias CROSS_SLIDE_FLAGS = UInt

const val CROSS_SLIDE_FLAGS_NONE: UInt = 0x0u

const val CROSS_SLIDE_FLAGS_SELECT: UInt = 0x1u

const val CROSS_SLIDE_FLAGS_SPEED_BUMP: UInt = 0x2u

const val CROSS_SLIDE_FLAGS_REARRANGE: UInt = 0x4u

const val CROSS_SLIDE_FLAGS_MAX: UInt = 0xffffffffu

class CROSS_SLIDE_PARAMETER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var threshold: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var distance: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

typealias CROSS_SLIDE_THRESHOLD = Int

const val CROSS_SLIDE_THRESHOLD_SELECT_START: Int = 0

const val CROSS_SLIDE_THRESHOLD_SPEED_BUMP_START: Int = 1

const val CROSS_SLIDE_THRESHOLD_SPEED_BUMP_END: Int = 2

const val CROSS_SLIDE_THRESHOLD_REARRANGE_START: Int = 3

const val CROSS_SLIDE_THRESHOLD_COUNT: Int = 4

const val CROSS_SLIDE_THRESHOLD_MAX: Int = -1

typealias HINTERACTIONCONTEXT = COpaquePointer?

typealias HOLD_PARAMETER = Int

const val HOLD_PARAMETER_MIN_CONTACT_COUNT: Int = 0

const val HOLD_PARAMETER_MAX_CONTACT_COUNT: Int = 1

const val HOLD_PARAMETER_THRESHOLD_RADIUS: Int = 2

const val HOLD_PARAMETER_THRESHOLD_START_DELAY: Int = 3

const val HOLD_PARAMETER_MAX: Int = -1

typealias INERTIA_PARAMETER = Int

const val INERTIA_PARAMETER_TRANSLATION_DECELERATION: Int = 1

const val INERTIA_PARAMETER_TRANSLATION_DISPLACEMENT: Int = 2

const val INERTIA_PARAMETER_ROTATION_DECELERATION: Int = 3

const val INERTIA_PARAMETER_ROTATION_ANGLE: Int = 4

const val INERTIA_PARAMETER_EXPANSION_DECELERATION: Int = 5

const val INERTIA_PARAMETER_EXPANSION_EXPANSION: Int = 6

const val INERTIA_PARAMETER_MAX: Int = -1

class INTERACTION_ARGUMENTS_CROSS_SLIDE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class INTERACTION_ARGUMENTS_MANIPULATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    val delta: MANIPULATION_TRANSFORM get() = memberAt(0L)
    val cumulative: MANIPULATION_TRANSFORM get() = memberAt(20L)
    val velocity: MANIPULATION_VELOCITY get() = memberAt(40L)
    var railsState: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
}

class INTERACTION_ARGUMENTS_TAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias INTERACTION_CONFIGURATION_FLAGS = UInt

const val INTERACTION_CONFIGURATION_FLAG_NONE: UInt = 0x0u

const val INTERACTION_CONFIGURATION_FLAG_MANIPULATION: UInt = 0x1u

const val INTERACTION_CONFIGURATION_FLAG_MANIPULATION_TRANSLATION_X: UInt = 0x2u

const val INTERACTION_CONFIGURATION_FLAG_MANIPULATION_TRANSLATION_Y: UInt = 0x4u

const val INTERACTION_CONFIGURATION_FLAG_MANIPULATION_ROTATION: UInt = 0x8u

const val INTERACTION_CONFIGURATION_FLAG_MANIPULATION_SCALING: UInt = 0x10u

const val INTERACTION_CONFIGURATION_FLAG_MANIPULATION_TRANSLATION_INERTIA: UInt = 0x20u

const val INTERACTION_CONFIGURATION_FLAG_MANIPULATION_ROTATION_INERTIA: UInt = 0x40u

const val INTERACTION_CONFIGURATION_FLAG_MANIPULATION_SCALING_INERTIA: UInt = 0x80u

const val INTERACTION_CONFIGURATION_FLAG_MANIPULATION_RAILS_X: UInt = 0x100u

const val INTERACTION_CONFIGURATION_FLAG_MANIPULATION_RAILS_Y: UInt = 0x200u

const val INTERACTION_CONFIGURATION_FLAG_MANIPULATION_EXACT: UInt = 0x400u

const val INTERACTION_CONFIGURATION_FLAG_MANIPULATION_MULTIPLE_FINGER_PANNING: UInt = 0x800u

const val INTERACTION_CONFIGURATION_FLAG_CROSS_SLIDE: UInt = 0x1u

const val INTERACTION_CONFIGURATION_FLAG_CROSS_SLIDE_HORIZONTAL: UInt = 0x2u

const val INTERACTION_CONFIGURATION_FLAG_CROSS_SLIDE_SELECT: UInt = 0x4u

const val INTERACTION_CONFIGURATION_FLAG_CROSS_SLIDE_SPEED_BUMP: UInt = 0x8u

const val INTERACTION_CONFIGURATION_FLAG_CROSS_SLIDE_REARRANGE: UInt = 0x10u

const val INTERACTION_CONFIGURATION_FLAG_CROSS_SLIDE_EXACT: UInt = 0x20u

const val INTERACTION_CONFIGURATION_FLAG_TAP: UInt = 0x1u

const val INTERACTION_CONFIGURATION_FLAG_TAP_DOUBLE: UInt = 0x2u

const val INTERACTION_CONFIGURATION_FLAG_TAP_MULTIPLE_FINGER: UInt = 0x4u

const val INTERACTION_CONFIGURATION_FLAG_SECONDARY_TAP: UInt = 0x1u

const val INTERACTION_CONFIGURATION_FLAG_HOLD: UInt = 0x1u

const val INTERACTION_CONFIGURATION_FLAG_HOLD_MOUSE: UInt = 0x2u

const val INTERACTION_CONFIGURATION_FLAG_HOLD_MULTIPLE_FINGER: UInt = 0x4u

const val INTERACTION_CONFIGURATION_FLAG_DRAG: UInt = 0x1u

const val INTERACTION_CONFIGURATION_FLAG_MAX: UInt = 0xffffffffu

class INTERACTION_CONTEXT_CONFIGURATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var interactionId: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var enable: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class INTERACTION_CONTEXT_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    class _arguments_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(60, 4)

        val manipulation: INTERACTION_ARGUMENTS_MANIPULATION get() = memberAt(0L)
        val tap: INTERACTION_ARGUMENTS_TAP get() = memberAt(0L)
        val crossSlide: INTERACTION_ARGUMENTS_CROSS_SLIDE get() = memberAt(0L)
    }

    var interactionId: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var interactionFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var inputType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var x: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var y: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    val arguments: _arguments_e__Union get() = memberAt(20L)
}

class INTERACTION_CONTEXT_OUTPUT2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 4)

    class _arguments_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(60, 4)

        val manipulation: INTERACTION_ARGUMENTS_MANIPULATION get() = memberAt(0L)
        val tap: INTERACTION_ARGUMENTS_TAP get() = memberAt(0L)
        val crossSlide: INTERACTION_ARGUMENTS_CROSS_SLIDE get() = memberAt(0L)
    }

    var interactionId: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var interactionFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var inputType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var contactCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var currentContactCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var x: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var y: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
    val arguments: _arguments_e__Union get() = memberAt(28L)
}

typealias INTERACTION_CONTEXT_PROPERTY = Int

const val INTERACTION_CONTEXT_PROPERTY_MEASUREMENT_UNITS: Int = 1

const val INTERACTION_CONTEXT_PROPERTY_INTERACTION_UI_FEEDBACK: Int = 2

const val INTERACTION_CONTEXT_PROPERTY_FILTER_POINTERS: Int = 3

const val INTERACTION_CONTEXT_PROPERTY_MAX: Int = -1

typealias INTERACTION_FLAGS = UInt

const val INTERACTION_FLAG_NONE: UInt = 0x0u

const val INTERACTION_FLAG_BEGIN: UInt = 0x1u

const val INTERACTION_FLAG_END: UInt = 0x2u

const val INTERACTION_FLAG_CANCEL: UInt = 0x4u

const val INTERACTION_FLAG_INERTIA: UInt = 0x8u

const val INTERACTION_FLAG_MAX: UInt = 0xffffffffu

typealias INTERACTION_ID = Int

const val INTERACTION_ID_NONE: Int = 0

const val INTERACTION_ID_MANIPULATION: Int = 1

const val INTERACTION_ID_TAP: Int = 2

const val INTERACTION_ID_SECONDARY_TAP: Int = 3

const val INTERACTION_ID_HOLD: Int = 4

const val INTERACTION_ID_DRAG: Int = 5

const val INTERACTION_ID_CROSS_SLIDE: Int = 6

const val INTERACTION_ID_MAX: Int = -1

typealias INTERACTION_STATE = Int

const val INTERACTION_STATE_IDLE: Int = 0

const val INTERACTION_STATE_IN_INTERACTION: Int = 1

const val INTERACTION_STATE_POSSIBLE_DOUBLE_TAP: Int = 2

const val INTERACTION_STATE_MAX: Int = -1

typealias MANIPULATION_RAILS_STATE = Int

const val MANIPULATION_RAILS_STATE_UNDECIDED: Int = 0

const val MANIPULATION_RAILS_STATE_FREE: Int = 1

const val MANIPULATION_RAILS_STATE_RAILED: Int = 2

const val MANIPULATION_RAILS_STATE_MAX: Int = -1

class MANIPULATION_TRANSFORM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var translationX: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var translationY: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var scale: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var expansion: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var rotation: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
}

class MANIPULATION_VELOCITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var velocityX: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var velocityY: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var velocityExpansion: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var velocityAngular: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

typealias MOUSE_WHEEL_PARAMETER = Int

const val MOUSE_WHEEL_PARAMETER_CHAR_TRANSLATION_X: Int = 1

const val MOUSE_WHEEL_PARAMETER_CHAR_TRANSLATION_Y: Int = 2

const val MOUSE_WHEEL_PARAMETER_DELTA_SCALE: Int = 3

const val MOUSE_WHEEL_PARAMETER_DELTA_ROTATION: Int = 4

const val MOUSE_WHEEL_PARAMETER_PAGE_TRANSLATION_X: Int = 5

const val MOUSE_WHEEL_PARAMETER_PAGE_TRANSLATION_Y: Int = 6

const val MOUSE_WHEEL_PARAMETER_MAX: Int = -1

typealias TAP_PARAMETER = Int

const val TAP_PARAMETER_MIN_CONTACT_COUNT: Int = 0

const val TAP_PARAMETER_MAX_CONTACT_COUNT: Int = 1

const val TAP_PARAMETER_MAX: Int = -1

typealias TRANSLATION_PARAMETER = Int

const val TRANSLATION_PARAMETER_MIN_CONTACT_COUNT: Int = 0

const val TRANSLATION_PARAMETER_MAX_CONTACT_COUNT: Int = 1

const val TRANSLATION_PARAMETER_MAX: Int = -1

