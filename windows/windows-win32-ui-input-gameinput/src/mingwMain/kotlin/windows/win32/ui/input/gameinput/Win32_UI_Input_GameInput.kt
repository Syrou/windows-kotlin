@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.input.gameinput

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(1)

const val FACILITY_GAMEINPUT: UInt = 0x38au

const val GAMEINPUT_E_DEVICE_DISCONNECTED: Int = -2088108031

const val GAMEINPUT_E_DEVICE_NOT_FOUND: Int = -2088108030

const val GAMEINPUT_E_READING_NOT_FOUND: Int = -2088108029

const val GAMEINPUT_E_REFERENCE_READING_TOO_OLD: Int = -2088108028

const val GAMEINPUT_E_TIMESTAMP_OUT_OF_RANGE: Int = -2088108027

const val GAMEINPUT_E_INSUFFICIENT_FORCE_FEEDBACK_RESOURCES: Int = -2088108026

fun GameInputCreate(gameInput: CPointer<*>?): Int = proc(procs, 0, "GameInput.dll", "GameInputCreate").toCPointer<CFunction<(Long) -> Int>>()!!(address(gameInput))

fun GameInputCreate(gameInput: CValuesRef<*>?): Int = memScoped { GameInputCreate(gameInput?.getPointer(this)) }

typealias GameInputArcadeStickButtons = Int

const val GameInputArcadeStickNone: Int = 0

const val GameInputArcadeStickMenu: Int = 1

const val GameInputArcadeStickView: Int = 2

const val GameInputArcadeStickUp: Int = 4

const val GameInputArcadeStickDown: Int = 8

const val GameInputArcadeStickLeft: Int = 16

const val GameInputArcadeStickRight: Int = 32

const val GameInputArcadeStickAction1: Int = 64

const val GameInputArcadeStickAction2: Int = 128

const val GameInputArcadeStickAction3: Int = 256

const val GameInputArcadeStickAction4: Int = 512

const val GameInputArcadeStickAction5: Int = 1024

const val GameInputArcadeStickAction6: Int = 2048

const val GameInputArcadeStickSpecial1: Int = 4096

const val GameInputArcadeStickSpecial2: Int = 8192

class GameInputArcadeStickInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    var menuButtonLabel: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var viewButtonLabel: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var stickUpLabel: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var stickDownLabel: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var stickLeftLabel: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var stickRightLabel: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var actionButton1Label: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var actionButton2Label: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var actionButton3Label: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var actionButton4Label: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var actionButton5Label: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var actionButton6Label: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var specialButton1Label: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var specialButton2Label: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
}

class GameInputArcadeStickState(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var buttons: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class GameInputBatteryState(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var chargeRate: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var maxChargeRate: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var remainingCapacity: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var fullChargeCapacity: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var status: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

typealias GameInputBatteryStatus = Int

const val GameInputBatteryUnknown: Int = -1

const val GameInputBatteryNotPresent: Int = 0

const val GameInputBatteryDischarging: Int = 1

const val GameInputBatteryIdle: Int = 2

const val GameInputBatteryCharging: Int = 3

class GameInputControllerAxisInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var mappedInputKinds: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var label: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var isContinuous: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var isNonlinear: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var isQuantized: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var hasRestValue: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var restValue: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var resolution: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var legacyDInputIndex: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var legacyHidIndex: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
    var rawReportIndex: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var inputReport: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var inputReportItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class GameInputControllerButtonInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var mappedInputKinds: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var label: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var legacyDInputIndex: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var legacyHidIndex: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var rawReportIndex: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var inputReport: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var inputReportItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class GameInputControllerSwitchInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var mappedInputKinds: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var label: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val positionLabels: CPointer<IntVar> get() = arrayMemberAt(8L)
    var kind: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var legacyDInputIndex: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var legacyHidIndex: UShort
        get() = memberAt<UShortVar>(50L).value
        set(value) {
            memberAt<UShortVar>(50L).value = value
        }
    var rawReportIndex: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var inputReport: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var inputReportItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

typealias GameInputDeviceCapabilities = Int

const val GameInputDeviceCapabilityNone: Int = 0

const val GameInputDeviceCapabilityAudio: Int = 1

const val GameInputDeviceCapabilityPluginModule: Int = 2

const val GameInputDeviceCapabilityPowerOff: Int = 4

const val GameInputDeviceCapabilitySynchronization: Int = 8

const val GameInputDeviceCapabilityWireless: Int = 16

typealias GameInputDeviceFamily = Int

const val GameInputFamilyVirtual: Int = -1

const val GameInputFamilyAggregate: Int = 0

const val GameInputFamilyXboxOne: Int = 1

const val GameInputFamilyXbox360: Int = 2

const val GameInputFamilyHid: Int = 3

const val GameInputFamilyI8042: Int = 4

class GameInputDeviceInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(328, 8)

    var infoSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var vendorId: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var productId: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var revisionNumber: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var interfaceNumber: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var collectionNumber: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    val usage: GameInputUsage get() = memberAt(12L)
    val hardwareVersion: GameInputVersion get() = memberAt(16L)
    val firmwareVersion: GameInputVersion get() = memberAt(24L)
    val deviceId: windows.win32.foundation.APP_LOCAL_DEVICE_ID get() = memberAt(32L)
    val deviceRootId: windows.win32.foundation.APP_LOCAL_DEVICE_ID get() = memberAt(64L)
    var deviceFamily: Int
        get() = memberAt<IntVar>(96L).value
        set(value) {
            memberAt<IntVar>(96L).value = value
        }
    var capabilities: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
    var supportedInput: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
    var supportedRumbleMotors: Int
        get() = memberAt<IntVar>(108L).value
        set(value) {
            memberAt<IntVar>(108L).value = value
        }
    var inputReportCount: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var outputReportCount: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var featureReportCount: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var controllerAxisCount: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var controllerButtonCount: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var controllerSwitchCount: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var touchPointCount: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var touchSensorCount: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var forceFeedbackMotorCount: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var hapticFeedbackMotorCount: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var deviceStringCount: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var deviceDescriptorSize: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
    var inputReportInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var outputReportInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var featureReportInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var controllerAxisInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
    var controllerButtonInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var controllerSwitchInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var keyboardInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var mouseInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(216L).value
        set(value) {
            memberAt<COpaquePointerVar>(216L).value = value
        }
    var touchSensorInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(224L).value
        set(value) {
            memberAt<COpaquePointerVar>(224L).value = value
        }
    var motionInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(232L).value
        set(value) {
            memberAt<COpaquePointerVar>(232L).value = value
        }
    var arcadeStickInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(240L).value
        set(value) {
            memberAt<COpaquePointerVar>(240L).value = value
        }
    var flightStickInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(248L).value
        set(value) {
            memberAt<COpaquePointerVar>(248L).value = value
        }
    var gamepadInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(256L).value
        set(value) {
            memberAt<COpaquePointerVar>(256L).value = value
        }
    var racingWheelInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(264L).value
        set(value) {
            memberAt<COpaquePointerVar>(264L).value = value
        }
    var uiNavigationInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(272L).value
        set(value) {
            memberAt<COpaquePointerVar>(272L).value = value
        }
    var forceFeedbackMotorInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(280L).value
        set(value) {
            memberAt<COpaquePointerVar>(280L).value = value
        }
    var hapticFeedbackMotorInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(288L).value
        set(value) {
            memberAt<COpaquePointerVar>(288L).value = value
        }
    var displayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(296L).value
        set(value) {
            memberAt<COpaquePointerVar>(296L).value = value
        }
    var deviceStrings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(304L).value
        set(value) {
            memberAt<COpaquePointerVar>(304L).value = value
        }
    var deviceDescriptorData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(312L).value
        set(value) {
            memberAt<COpaquePointerVar>(312L).value = value
        }
    var supportedSystemButtons: Int
        get() = memberAt<IntVar>(320L).value
        set(value) {
            memberAt<IntVar>(320L).value = value
        }
}

typealias GameInputDeviceStatus = Int

const val GameInputDeviceNoStatus: Int = 0

const val GameInputDeviceConnected: Int = 1

const val GameInputDeviceInputEnabled: Int = 2

const val GameInputDeviceOutputEnabled: Int = 4

const val GameInputDeviceRawIoEnabled: Int = 8

const val GameInputDeviceAudioCapture: Int = 16

const val GameInputDeviceAudioRender: Int = 32

const val GameInputDeviceSynchronized: Int = 64

const val GameInputDeviceWireless: Int = 128

const val GameInputDeviceUserIdle: Int = 1048576

const val GameInputDeviceAnyStatus: Int = 16777215

typealias GameInputEnumerationKind = Int

const val GameInputNoEnumeration: Int = 0

const val GameInputAsyncEnumeration: Int = 1

const val GameInputBlockingEnumeration: Int = 2

typealias GameInputFeedbackAxes = Int

const val GameInputFeedbackAxisNone: Int = 0

const val GameInputFeedbackAxisLinearX: Int = 1

const val GameInputFeedbackAxisLinearY: Int = 2

const val GameInputFeedbackAxisLinearZ: Int = 4

const val GameInputFeedbackAxisAngularX: Int = 8

const val GameInputFeedbackAxisAngularY: Int = 16

const val GameInputFeedbackAxisAngularZ: Int = 32

const val GameInputFeedbackAxisNormal: Int = 64

typealias GameInputFeedbackEffectState = Int

const val GameInputFeedbackStopped: Int = 0

const val GameInputFeedbackRunning: Int = 1

const val GameInputFeedbackPaused: Int = 2

typealias GameInputFlightStickButtons = Int

const val GameInputFlightStickNone: Int = 0

const val GameInputFlightStickMenu: Int = 1

const val GameInputFlightStickView: Int = 2

const val GameInputFlightStickFirePrimary: Int = 4

const val GameInputFlightStickFireSecondary: Int = 8

class GameInputFlightStickInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var menuButtonLabel: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var viewButtonLabel: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var firePrimaryButtonLabel: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var fireSecondaryButtonLabel: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var hatSwitchKind: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class GameInputFlightStickState(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var buttons: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var hatSwitch: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var roll: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var pitch: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var yaw: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var throttle: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

typealias GameInputFocusPolicy = Int

const val GameInputDefaultFocusPolicy: Int = 0

const val GameInputDisableBackgroundInput: Int = 1

const val GameInputExclusiveForegroundInput: Int = 2

const val GameInputDisableBackgroundGuideButton: Int = 4

const val GameInputExclusiveForegroundGuideButton: Int = 8

const val GameInputDisableBackgroundShareButton: Int = 16

const val GameInputExclusiveForegroundShareButton: Int = 32

class GameInputForceFeedbackConditionParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    val magnitude: GameInputForceFeedbackMagnitude get() = memberAt(0L)
    var positiveCoefficient: Float
        get() = memberAt<FloatVar>(28L).value
        set(value) {
            memberAt<FloatVar>(28L).value = value
        }
    var negativeCoefficient: Float
        get() = memberAt<FloatVar>(32L).value
        set(value) {
            memberAt<FloatVar>(32L).value = value
        }
    var maxPositiveMagnitude: Float
        get() = memberAt<FloatVar>(36L).value
        set(value) {
            memberAt<FloatVar>(36L).value = value
        }
    var maxNegativeMagnitude: Float
        get() = memberAt<FloatVar>(40L).value
        set(value) {
            memberAt<FloatVar>(40L).value = value
        }
    var deadZone: Float
        get() = memberAt<FloatVar>(44L).value
        set(value) {
            memberAt<FloatVar>(44L).value = value
        }
    var bias: Float
        get() = memberAt<FloatVar>(48L).value
        set(value) {
            memberAt<FloatVar>(48L).value = value
        }
}

class GameInputForceFeedbackConstantParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val envelope: GameInputForceFeedbackEnvelope get() = memberAt(0L)
    val magnitude: GameInputForceFeedbackMagnitude get() = memberAt(48L)
}

typealias GameInputForceFeedbackEffectKind = Int

const val GameInputForceFeedbackConstant: Int = 0

const val GameInputForceFeedbackRamp: Int = 1

const val GameInputForceFeedbackSineWave: Int = 2

const val GameInputForceFeedbackSquareWave: Int = 3

const val GameInputForceFeedbackTriangleWave: Int = 4

const val GameInputForceFeedbackSawtoothUpWave: Int = 5

const val GameInputForceFeedbackSawtoothDownWave: Int = 6

const val GameInputForceFeedbackSpring: Int = 7

const val GameInputForceFeedbackFriction: Int = 8

const val GameInputForceFeedbackDamper: Int = 9

const val GameInputForceFeedbackInertia: Int = 10

class GameInputForceFeedbackEnvelope(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var attackDuration: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var sustainDuration: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var releaseDuration: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var attackGain: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
    var sustainGain: Float
        get() = memberAt<FloatVar>(28L).value
        set(value) {
            memberAt<FloatVar>(28L).value = value
        }
    var releaseGain: Float
        get() = memberAt<FloatVar>(32L).value
        set(value) {
            memberAt<FloatVar>(32L).value = value
        }
    var playCount: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var repeatDelay: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
}

class GameInputForceFeedbackMagnitude(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var linearX: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var linearY: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var linearZ: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var angularX: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var angularY: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var angularZ: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var normal: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
}

class GameInputForceFeedbackMotorInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var supportedAxes: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var location: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var locationId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var maxSimultaneousEffects: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var isConstantEffectSupported: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var isRampEffectSupported: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var isSineWaveEffectSupported: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var isSquareWaveEffectSupported: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var isTriangleWaveEffectSupported: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var isSawtoothUpWaveEffectSupported: UByte
        get() = memberAt<UByteVar>(21L).value
        set(value) {
            memberAt<UByteVar>(21L).value = value
        }
    var isSawtoothDownWaveEffectSupported: UByte
        get() = memberAt<UByteVar>(22L).value
        set(value) {
            memberAt<UByteVar>(22L).value = value
        }
    var isSpringEffectSupported: UByte
        get() = memberAt<UByteVar>(23L).value
        set(value) {
            memberAt<UByteVar>(23L).value = value
        }
    var isFrictionEffectSupported: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    var isDamperEffectSupported: UByte
        get() = memberAt<UByteVar>(25L).value
        set(value) {
            memberAt<UByteVar>(25L).value = value
        }
    var isInertiaEffectSupported: UByte
        get() = memberAt<UByteVar>(26L).value
        set(value) {
            memberAt<UByteVar>(26L).value = value
        }
}

class GameInputForceFeedbackParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    class _data_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(104, 8)

        val constant: GameInputForceFeedbackConstantParams get() = memberAt(0L)
        val ramp: GameInputForceFeedbackRampParams get() = memberAt(0L)
        val sineWave: GameInputForceFeedbackPeriodicParams get() = memberAt(0L)
        val squareWave: GameInputForceFeedbackPeriodicParams get() = memberAt(0L)
        val triangleWave: GameInputForceFeedbackPeriodicParams get() = memberAt(0L)
        val sawtoothUpWave: GameInputForceFeedbackPeriodicParams get() = memberAt(0L)
        val sawtoothDownWave: GameInputForceFeedbackPeriodicParams get() = memberAt(0L)
        val spring: GameInputForceFeedbackConditionParams get() = memberAt(0L)
        val friction: GameInputForceFeedbackConditionParams get() = memberAt(0L)
        val damper: GameInputForceFeedbackConditionParams get() = memberAt(0L)
        val inertia: GameInputForceFeedbackConditionParams get() = memberAt(0L)
    }

    var kind: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val data: _data_e__Union get() = memberAt(8L)
}

class GameInputForceFeedbackPeriodicParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val envelope: GameInputForceFeedbackEnvelope get() = memberAt(0L)
    val magnitude: GameInputForceFeedbackMagnitude get() = memberAt(48L)
    var frequency: Float
        get() = memberAt<FloatVar>(76L).value
        set(value) {
            memberAt<FloatVar>(76L).value = value
        }
    var phase: Float
        get() = memberAt<FloatVar>(80L).value
        set(value) {
            memberAt<FloatVar>(80L).value = value
        }
    var bias: Float
        get() = memberAt<FloatVar>(84L).value
        set(value) {
            memberAt<FloatVar>(84L).value = value
        }
}

class GameInputForceFeedbackRampParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    val envelope: GameInputForceFeedbackEnvelope get() = memberAt(0L)
    val startMagnitude: GameInputForceFeedbackMagnitude get() = memberAt(48L)
    val endMagnitude: GameInputForceFeedbackMagnitude get() = memberAt(76L)
}

typealias GameInputGamepadButtons = Int

const val GameInputGamepadNone: Int = 0

const val GameInputGamepadMenu: Int = 1

const val GameInputGamepadView: Int = 2

const val GameInputGamepadA: Int = 4

const val GameInputGamepadB: Int = 8

const val GameInputGamepadX: Int = 16

const val GameInputGamepadY: Int = 32

const val GameInputGamepadDPadUp: Int = 64

const val GameInputGamepadDPadDown: Int = 128

const val GameInputGamepadDPadLeft: Int = 256

const val GameInputGamepadDPadRight: Int = 512

const val GameInputGamepadLeftShoulder: Int = 1024

const val GameInputGamepadRightShoulder: Int = 2048

const val GameInputGamepadLeftThumbstick: Int = 4096

const val GameInputGamepadRightThumbstick: Int = 8192

class GameInputGamepadInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    var menuButtonLabel: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var viewButtonLabel: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var aButtonLabel: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var bButtonLabel: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var xButtonLabel: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var yButtonLabel: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dpadUpLabel: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var dpadDownLabel: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var dpadLeftLabel: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var dpadRightLabel: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var leftShoulderButtonLabel: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var rightShoulderButtonLabel: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var leftThumbstickButtonLabel: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var rightThumbstickButtonLabel: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
}

class GameInputGamepadState(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var buttons: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var leftTrigger: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var rightTrigger: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var leftThumbstickX: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var leftThumbstickY: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var rightThumbstickX: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var rightThumbstickY: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
}

class GameInputHapticFeedbackMotorInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var mappedRumbleMotors: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var location: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var locationId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var waveformCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var waveformInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class GameInputHapticFeedbackParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var waveformIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var duration: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var intensity: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var playCount: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var repeatDelay: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class GameInputHapticWaveformInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val usage: GameInputUsage get() = memberAt(0L)
    var isDurationSupported: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var isIntensitySupported: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var isRepeatSupported: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var isRepeatDelaySupported: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var defaultDuration: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class GameInputKeyState(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var scanCode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var codePoint: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var virtualKey: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var isDeadKey: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class GameInputKeyboardInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var kind: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var layout: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var keyCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var functionKeyCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var maxSimultaneousKeys: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var platformType: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var platformSubtype: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var nativeLanguage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias GameInputKeyboardKind = Int

const val GameInputUnknownKeyboard: Int = -1

const val GameInputAnsiKeyboard: Int = 0

const val GameInputIsoKeyboard: Int = 1

const val GameInputKsKeyboard: Int = 2

const val GameInputAbntKeyboard: Int = 3

const val GameInputJisKeyboard: Int = 4

typealias GameInputKind = Int

const val GameInputKindUnknown: Int = 0

const val GameInputKindRawDeviceReport: Int = 1

const val GameInputKindControllerAxis: Int = 2

const val GameInputKindControllerButton: Int = 4

const val GameInputKindControllerSwitch: Int = 8

const val GameInputKindController: Int = 14

const val GameInputKindKeyboard: Int = 16

const val GameInputKindMouse: Int = 32

const val GameInputKindTouch: Int = 256

const val GameInputKindMotion: Int = 4096

const val GameInputKindArcadeStick: Int = 65536

const val GameInputKindFlightStick: Int = 131072

const val GameInputKindGamepad: Int = 262144

const val GameInputKindRacingWheel: Int = 524288

const val GameInputKindUiNavigation: Int = 16777216

typealias GameInputLabel = Int

const val GameInputLabelUnknown: Int = -1

const val GameInputLabelNone: Int = 0

const val GameInputLabelXboxGuide: Int = 1

const val GameInputLabelXboxBack: Int = 2

const val GameInputLabelXboxStart: Int = 3

const val GameInputLabelXboxMenu: Int = 4

const val GameInputLabelXboxView: Int = 5

const val GameInputLabelXboxA: Int = 7

const val GameInputLabelXboxB: Int = 8

const val GameInputLabelXboxX: Int = 9

const val GameInputLabelXboxY: Int = 10

const val GameInputLabelXboxDPadUp: Int = 11

const val GameInputLabelXboxDPadDown: Int = 12

const val GameInputLabelXboxDPadLeft: Int = 13

const val GameInputLabelXboxDPadRight: Int = 14

const val GameInputLabelXboxLeftShoulder: Int = 15

const val GameInputLabelXboxLeftTrigger: Int = 16

const val GameInputLabelXboxLeftStickButton: Int = 17

const val GameInputLabelXboxRightShoulder: Int = 18

const val GameInputLabelXboxRightTrigger: Int = 19

const val GameInputLabelXboxRightStickButton: Int = 20

const val GameInputLabelXboxPaddle1: Int = 21

const val GameInputLabelXboxPaddle2: Int = 22

const val GameInputLabelXboxPaddle3: Int = 23

const val GameInputLabelXboxPaddle4: Int = 24

const val GameInputLabelLetterA: Int = 25

const val GameInputLabelLetterB: Int = 26

const val GameInputLabelLetterC: Int = 27

const val GameInputLabelLetterD: Int = 28

const val GameInputLabelLetterE: Int = 29

const val GameInputLabelLetterF: Int = 30

const val GameInputLabelLetterG: Int = 31

const val GameInputLabelLetterH: Int = 32

const val GameInputLabelLetterI: Int = 33

const val GameInputLabelLetterJ: Int = 34

const val GameInputLabelLetterK: Int = 35

const val GameInputLabelLetterL: Int = 36

const val GameInputLabelLetterM: Int = 37

const val GameInputLabelLetterN: Int = 38

const val GameInputLabelLetterO: Int = 39

const val GameInputLabelLetterP: Int = 40

const val GameInputLabelLetterQ: Int = 41

const val GameInputLabelLetterR: Int = 42

const val GameInputLabelLetterS: Int = 43

const val GameInputLabelLetterT: Int = 44

const val GameInputLabelLetterU: Int = 45

const val GameInputLabelLetterV: Int = 46

const val GameInputLabelLetterW: Int = 47

const val GameInputLabelLetterX: Int = 48

const val GameInputLabelLetterY: Int = 49

const val GameInputLabelLetterZ: Int = 50

const val GameInputLabelNumber0: Int = 51

const val GameInputLabelNumber1: Int = 52

const val GameInputLabelNumber2: Int = 53

const val GameInputLabelNumber3: Int = 54

const val GameInputLabelNumber4: Int = 55

const val GameInputLabelNumber5: Int = 56

const val GameInputLabelNumber6: Int = 57

const val GameInputLabelNumber7: Int = 58

const val GameInputLabelNumber8: Int = 59

const val GameInputLabelNumber9: Int = 60

const val GameInputLabelArrowUp: Int = 61

const val GameInputLabelArrowUpRight: Int = 62

const val GameInputLabelArrowRight: Int = 63

const val GameInputLabelArrowDownRight: Int = 64

const val GameInputLabelArrowDown: Int = 65

const val GameInputLabelArrowDownLLeft: Int = 66

const val GameInputLabelArrowLeft: Int = 67

const val GameInputLabelArrowUpLeft: Int = 68

const val GameInputLabelArrowUpDown: Int = 69

const val GameInputLabelArrowLeftRight: Int = 70

const val GameInputLabelArrowUpDownLeftRight: Int = 71

const val GameInputLabelArrowClockwise: Int = 72

const val GameInputLabelArrowCounterClockwise: Int = 73

const val GameInputLabelArrowReturn: Int = 74

const val GameInputLabelIconBranding: Int = 75

const val GameInputLabelIconHome: Int = 76

const val GameInputLabelIconMenu: Int = 77

const val GameInputLabelIconCross: Int = 78

const val GameInputLabelIconCircle: Int = 79

const val GameInputLabelIconSquare: Int = 80

const val GameInputLabelIconTriangle: Int = 81

const val GameInputLabelIconStar: Int = 82

const val GameInputLabelIconDPadUp: Int = 83

const val GameInputLabelIconDPadDown: Int = 84

const val GameInputLabelIconDPadLeft: Int = 85

const val GameInputLabelIconDPadRight: Int = 86

const val GameInputLabelIconDialClockwise: Int = 87

const val GameInputLabelIconDialCounterClockwise: Int = 88

const val GameInputLabelIconSliderLeftRight: Int = 89

const val GameInputLabelIconSliderUpDown: Int = 90

const val GameInputLabelIconWheelUpDown: Int = 91

const val GameInputLabelIconPlus: Int = 92

const val GameInputLabelIconMinus: Int = 93

const val GameInputLabelIconSuspension: Int = 94

const val GameInputLabelHome: Int = 95

const val GameInputLabelGuide: Int = 96

const val GameInputLabelMode: Int = 97

const val GameInputLabelSelect: Int = 98

const val GameInputLabelMenu: Int = 99

const val GameInputLabelView: Int = 100

const val GameInputLabelBack: Int = 101

const val GameInputLabelStart: Int = 102

const val GameInputLabelOptions: Int = 103

const val GameInputLabelShare: Int = 104

const val GameInputLabelUp: Int = 105

const val GameInputLabelDown: Int = 106

const val GameInputLabelLeft: Int = 107

const val GameInputLabelRight: Int = 108

const val GameInputLabelLB: Int = 109

const val GameInputLabelLT: Int = 110

const val GameInputLabelLSB: Int = 111

const val GameInputLabelL1: Int = 112

const val GameInputLabelL2: Int = 113

const val GameInputLabelL3: Int = 114

const val GameInputLabelRB: Int = 115

const val GameInputLabelRT: Int = 116

const val GameInputLabelRSB: Int = 117

const val GameInputLabelR1: Int = 118

const val GameInputLabelR2: Int = 119

const val GameInputLabelR3: Int = 120

const val GameInputLabelP1: Int = 121

const val GameInputLabelP2: Int = 122

const val GameInputLabelP3: Int = 123

const val GameInputLabelP4: Int = 124

typealias GameInputLocation = Int

const val GameInputLocationUnknown: Int = -1

const val GameInputLocationChassis: Int = 0

const val GameInputLocationDisplay: Int = 1

const val GameInputLocationAxis: Int = 2

const val GameInputLocationButton: Int = 3

const val GameInputLocationSwitch: Int = 4

const val GameInputLocationKey: Int = 5

const val GameInputLocationTouchPad: Int = 6

typealias GameInputMotionAccuracy = Int

const val GameInputMotionAccuracyUnknown: Int = -1

const val GameInputMotionUnavailable: Int = 0

const val GameInputMotionUnreliable: Int = 1

const val GameInputMotionApproximate: Int = 2

const val GameInputMotionAccurate: Int = 3

class GameInputMotionInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var maxAcceleration: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var maxAngularVelocity: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var maxMagneticFieldStrength: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

class GameInputMotionState(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 4)

    var accelerationX: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var accelerationY: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var accelerationZ: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var angularVelocityX: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var angularVelocityY: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var angularVelocityZ: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var magneticFieldX: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
    var magneticFieldY: Float
        get() = memberAt<FloatVar>(28L).value
        set(value) {
            memberAt<FloatVar>(28L).value = value
        }
    var magneticFieldZ: Float
        get() = memberAt<FloatVar>(32L).value
        set(value) {
            memberAt<FloatVar>(32L).value = value
        }
    var orientationW: Float
        get() = memberAt<FloatVar>(36L).value
        set(value) {
            memberAt<FloatVar>(36L).value = value
        }
    var orientationX: Float
        get() = memberAt<FloatVar>(40L).value
        set(value) {
            memberAt<FloatVar>(40L).value = value
        }
    var orientationY: Float
        get() = memberAt<FloatVar>(44L).value
        set(value) {
            memberAt<FloatVar>(44L).value = value
        }
    var orientationZ: Float
        get() = memberAt<FloatVar>(48L).value
        set(value) {
            memberAt<FloatVar>(48L).value = value
        }
    var accelerometerAccuracy: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var gyroscopeAccuracy: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var magnetometerAccuracy: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var orientationAccuracy: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
}

typealias GameInputMouseButtons = Int

const val GameInputMouseNone: Int = 0

const val GameInputMouseLeftButton: Int = 1

const val GameInputMouseRightButton: Int = 2

const val GameInputMouseMiddleButton: Int = 4

const val GameInputMouseButton4: Int = 8

const val GameInputMouseButton5: Int = 16

const val GameInputMouseWheelTiltLeft: Int = 32

const val GameInputMouseWheelTiltRight: Int = 64

class GameInputMouseInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var supportedButtons: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var sampleRate: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var sensorDpi: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hasWheelX: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var hasWheelY: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
}

class GameInputMouseState(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var buttons: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var positionX: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var positionY: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var wheelX: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var wheelY: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
}

typealias GameInputRacingWheelButtons = Int

const val GameInputRacingWheelNone: Int = 0

const val GameInputRacingWheelMenu: Int = 1

const val GameInputRacingWheelView: Int = 2

const val GameInputRacingWheelPreviousGear: Int = 4

const val GameInputRacingWheelNextGear: Int = 8

const val GameInputRacingWheelDpadUp: Int = 16

const val GameInputRacingWheelDpadDown: Int = 32

const val GameInputRacingWheelDpadLeft: Int = 64

const val GameInputRacingWheelDpadRight: Int = 128

class GameInputRacingWheelInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var menuButtonLabel: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var viewButtonLabel: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var previousGearButtonLabel: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var nextGearButtonLabel: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var dpadUpLabel: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var dpadDownLabel: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dpadLeftLabel: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var dpadRightLabel: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var hasClutch: UByte
        get() = memberAt<UByteVar>(32L).value
        set(value) {
            memberAt<UByteVar>(32L).value = value
        }
    var hasHandbrake: UByte
        get() = memberAt<UByteVar>(33L).value
        set(value) {
            memberAt<UByteVar>(33L).value = value
        }
    var hasPatternShifter: UByte
        get() = memberAt<UByteVar>(34L).value
        set(value) {
            memberAt<UByteVar>(34L).value = value
        }
    var minPatternShifterGear: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var maxPatternShifterGear: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var maxWheelAngle: Float
        get() = memberAt<FloatVar>(44L).value
        set(value) {
            memberAt<FloatVar>(44L).value = value
        }
}

class GameInputRacingWheelState(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var buttons: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var patternShifterGear: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var wheel: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var throttle: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var brake: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var clutch: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var handbrake: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
}

class GameInputRawDeviceItemCollectionInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var kind: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var childCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var siblingCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var usageCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var usages: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var parent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var firstSibling: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var previousSibling: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var nextSibling: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lastSibling: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var firstChild: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var lastChild: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

typealias GameInputRawDeviceItemCollectionKind = Int

const val GameInputUnknownItemCollection: Int = -1

const val GameInputPhysicalItemCollection: Int = 0

const val GameInputApplicationItemCollection: Int = 1

const val GameInputLogicalItemCollection: Int = 2

const val GameInputReportItemCollection: Int = 3

const val GameInputNamedArrayItemCollection: Int = 4

const val GameInputUsageSwitchItemCollection: Int = 5

const val GameInputUsageModifierItemCollection: Int = 6

typealias GameInputRawDevicePhysicalUnitKind = Int

const val GameInputPhysicalUnitUnknown: Int = -1

const val GameInputPhysicalUnitNone: Int = 0

const val GameInputPhysicalUnitTime: Int = 1

const val GameInputPhysicalUnitFrequency: Int = 2

const val GameInputPhysicalUnitLength: Int = 3

const val GameInputPhysicalUnitVelocity: Int = 4

const val GameInputPhysicalUnitAcceleration: Int = 5

const val GameInputPhysicalUnitMass: Int = 6

const val GameInputPhysicalUnitMomentum: Int = 7

const val GameInputPhysicalUnitForce: Int = 8

const val GameInputPhysicalUnitPressure: Int = 9

const val GameInputPhysicalUnitAngle: Int = 10

const val GameInputPhysicalUnitAngularVelocity: Int = 11

const val GameInputPhysicalUnitAngularAcceleration: Int = 12

const val GameInputPhysicalUnitAngularMass: Int = 13

const val GameInputPhysicalUnitAngularMomentum: Int = 14

const val GameInputPhysicalUnitAngularTorque: Int = 15

const val GameInputPhysicalUnitElectricCurrent: Int = 16

const val GameInputPhysicalUnitElectricCharge: Int = 17

const val GameInputPhysicalUnitElectricPotential: Int = 18

const val GameInputPhysicalUnitEnergy: Int = 19

const val GameInputPhysicalUnitPower: Int = 20

const val GameInputPhysicalUnitTemperature: Int = 21

const val GameInputPhysicalUnitLuminousIntensity: Int = 22

const val GameInputPhysicalUnitLuminousFlux: Int = 23

const val GameInputPhysicalUnitIlluminance: Int = 24

class GameInputRawDeviceReportInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var kind: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var id: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var itemCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var items: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias GameInputRawDeviceReportItemFlags = Int

const val GameInputDefaultItem: Int = 0

const val GameInputConstantItem: Int = 1

const val GameInputArrayItem: Int = 2

const val GameInputRelativeItem: Int = 4

const val GameInputWraparoundItem: Int = 8

const val GameInputNonlinearItem: Int = 16

const val GameInputStableItem: Int = 32

const val GameInputNullableItem: Int = 64

const val GameInputVolatileItem: Int = 128

const val GameInputBufferedItem: Int = 256

class GameInputRawDeviceReportItemInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var bitOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bitSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var logicalMin: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var logicalMax: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var physicalMin: Double
        get() = memberAt<DoubleVar>(24L).value
        set(value) {
            memberAt<DoubleVar>(24L).value = value
        }
    var physicalMax: Double
        get() = memberAt<DoubleVar>(32L).value
        set(value) {
            memberAt<DoubleVar>(32L).value = value
        }
    var physicalUnits: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var rawPhysicalUnits: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var rawPhysicalUnitsExponent: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var flags: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var usageCount: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var usages: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var collection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var itemString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

typealias GameInputRawDeviceReportKind = Int

const val GameInputRawInputReport: Int = 0

const val GameInputRawOutputReport: Int = 1

const val GameInputRawFeatureReport: Int = 2

typealias GameInputRumbleMotors = Int

const val GameInputRumbleNone: Int = 0

const val GameInputRumbleLowFrequency: Int = 1

const val GameInputRumbleHighFrequency: Int = 2

const val GameInputRumbleLeftTrigger: Int = 4

const val GameInputRumbleRightTrigger: Int = 8

class GameInputRumbleParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var lowFrequency: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var highFrequency: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var leftTrigger: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var rightTrigger: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

class GameInputString(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var sizeInBytes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var codePointCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias GameInputSwitchKind = Int

const val GameInputUnknownSwitchKind: Int = -1

const val GameInput2WaySwitch: Int = 0

const val GameInput4WaySwitch: Int = 1

const val GameInput8WaySwitch: Int = 2

typealias GameInputSwitchPosition = Int

const val GameInputSwitchCenter: Int = 0

const val GameInputSwitchUp: Int = 1

const val GameInputSwitchUpRight: Int = 2

const val GameInputSwitchRight: Int = 3

const val GameInputSwitchDownRight: Int = 4

const val GameInputSwitchDown: Int = 5

const val GameInputSwitchDownLeft: Int = 6

const val GameInputSwitchLeft: Int = 7

const val GameInputSwitchUpLeft: Int = 8

typealias GameInputSystemButtons = Int

const val GameInputSystemButtonNone: Int = 0

const val GameInputSystemButtonGuide: Int = 1

const val GameInputSystemButtonShare: Int = 2

class GameInputTouchSensorInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var mappedInputKinds: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var label: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var location: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var locationId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var resolutionX: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var resolutionY: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var shape: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var aspectRatio: Float
        get() = memberAt<FloatVar>(36L).value
        set(value) {
            memberAt<FloatVar>(36L).value = value
        }
    var orientation: Float
        get() = memberAt<FloatVar>(40L).value
        set(value) {
            memberAt<FloatVar>(40L).value = value
        }
    var physicalWidth: Float
        get() = memberAt<FloatVar>(44L).value
        set(value) {
            memberAt<FloatVar>(44L).value = value
        }
    var physicalHeight: Float
        get() = memberAt<FloatVar>(48L).value
        set(value) {
            memberAt<FloatVar>(48L).value = value
        }
    var maxPressure: Float
        get() = memberAt<FloatVar>(52L).value
        set(value) {
            memberAt<FloatVar>(52L).value = value
        }
    var maxProximity: Float
        get() = memberAt<FloatVar>(56L).value
        set(value) {
            memberAt<FloatVar>(56L).value = value
        }
    var maxTouchPoints: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
}

typealias GameInputTouchShape = Int

const val GameInputTouchShapeUnknown: Int = -1

const val GameInputTouchShapePoint: Int = 0

const val GameInputTouchShape1DLinear: Int = 1

const val GameInputTouchShape1DRadial: Int = 2

const val GameInputTouchShape1DIrregular: Int = 3

const val GameInputTouchShape2DRectangular: Int = 4

const val GameInputTouchShape2DElliptical: Int = 5

const val GameInputTouchShape2DIrregular: Int = 6

class GameInputTouchState(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var touchId: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var sensorIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var positionX: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var positionY: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var pressure: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var proximity: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
    var contactRectTop: Float
        get() = memberAt<FloatVar>(28L).value
        set(value) {
            memberAt<FloatVar>(28L).value = value
        }
    var contactRectLeft: Float
        get() = memberAt<FloatVar>(32L).value
        set(value) {
            memberAt<FloatVar>(32L).value = value
        }
    var contactRectRight: Float
        get() = memberAt<FloatVar>(36L).value
        set(value) {
            memberAt<FloatVar>(36L).value = value
        }
    var contactRectBottom: Float
        get() = memberAt<FloatVar>(40L).value
        set(value) {
            memberAt<FloatVar>(40L).value = value
        }
}

typealias GameInputUiNavigationButtons = Int

const val GameInputUiNavigationNone: Int = 0

const val GameInputUiNavigationMenu: Int = 1

const val GameInputUiNavigationView: Int = 2

const val GameInputUiNavigationAccept: Int = 4

const val GameInputUiNavigationCancel: Int = 8

const val GameInputUiNavigationUp: Int = 16

const val GameInputUiNavigationDown: Int = 32

const val GameInputUiNavigationLeft: Int = 64

const val GameInputUiNavigationRight: Int = 128

const val GameInputUiNavigationContext1: Int = 256

const val GameInputUiNavigationContext2: Int = 512

const val GameInputUiNavigationContext3: Int = 1024

const val GameInputUiNavigationContext4: Int = 2048

const val GameInputUiNavigationPageUp: Int = 4096

const val GameInputUiNavigationPageDown: Int = 8192

const val GameInputUiNavigationPageLeft: Int = 16384

const val GameInputUiNavigationPageRight: Int = 32768

const val GameInputUiNavigationScrollUp: Int = 65536

const val GameInputUiNavigationScrollDown: Int = 131072

const val GameInputUiNavigationScrollLeft: Int = 262144

const val GameInputUiNavigationScrollRight: Int = 524288

class GameInputUiNavigationInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(84, 4)

    var menuButtonLabel: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var viewButtonLabel: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var acceptButtonLabel: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var cancelButtonLabel: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var upButtonLabel: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var downButtonLabel: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var leftButtonLabel: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var rightButtonLabel: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var contextButton1Label: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var contextButton2Label: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var contextButton3Label: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var contextButton4Label: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var pageUpButtonLabel: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var pageDownButtonLabel: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var pageLeftButtonLabel: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var pageRightButtonLabel: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var scrollUpButtonLabel: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var scrollDownButtonLabel: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var scrollLeftButtonLabel: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var scrollRightButtonLabel: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var guideButtonLabel: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
}

class GameInputUiNavigationState(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var buttons: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class GameInputUsage(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var page: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var id: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class GameInputVersion(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var major: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var minor: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var build: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var revision: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

private fun abiIGameInput_3(self: COpaquePointer?): ULong = method(self, 3).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

private fun abiIGameInput_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIGameInput_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIGameInput_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIGameInput_7(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2))

private fun abiIGameInput_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Float, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Float, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), address(a4), address(a5))

private fun abiIGameInput_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4), address(a5), address(a6))

private fun abiIGameInput_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4))

private fun abiIGameInput_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIGameInput_12(self: COpaquePointer?, a0: ULong): Unit = method(self, 12).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), a0.toLong())

private fun abiIGameInput_13(self: COpaquePointer?, a0: ULong, a1: ULong): UByte = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong()).toUByte()

private fun abiIGameInput_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameInput_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGameInput_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGameInput_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGameInput_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGameInput_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGameInput_20(self: COpaquePointer?, a0: UShort, a1: UShort, a2: UByte, a3: UByte): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3.toInt())

private fun abiIGameInput_21(self: COpaquePointer?, a0: Int): Unit = method(self, 21).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

open class IGameInput(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrentTimestamp(): ULong = abiIGameInput_3(ptr)
    fun GetCurrentReading(inputKind: Int, device: CPointer<*>?, reading: CPointer<*>?): Int = checkHresult(abiIGameInput_4(ptr, inputKind, device, reading))
    fun GetCurrentReading(inputKind: Int, device: CValuesRef<*>?, reading: CValuesRef<*>?): Int = memScoped { GetCurrentReading(inputKind, device?.getPointer(this), reading?.getPointer(this)) }
    fun GetNextReading(referenceReading: CPointer<*>?, inputKind: Int, device: CPointer<*>?, reading: CPointer<*>?): Int = checkHresult(abiIGameInput_5(ptr, referenceReading, inputKind, device, reading))
    fun GetNextReading(referenceReading: CValuesRef<*>?, inputKind: Int, device: CValuesRef<*>?, reading: CValuesRef<*>?): Int = memScoped { GetNextReading(referenceReading?.getPointer(this), inputKind, device?.getPointer(this), reading?.getPointer(this)) }
    fun GetPreviousReading(referenceReading: CPointer<*>?, inputKind: Int, device: CPointer<*>?, reading: CPointer<*>?): Int = checkHresult(abiIGameInput_6(ptr, referenceReading, inputKind, device, reading))
    fun GetPreviousReading(referenceReading: CValuesRef<*>?, inputKind: Int, device: CValuesRef<*>?, reading: CValuesRef<*>?): Int = memScoped { GetPreviousReading(referenceReading?.getPointer(this), inputKind, device?.getPointer(this), reading?.getPointer(this)) }
    fun GetTemporalReading(timestamp: ULong, device: CPointer<*>?, reading: CPointer<*>?): Int = checkHresult(abiIGameInput_7(ptr, timestamp, device, reading))
    fun GetTemporalReading(timestamp: ULong, device: CValuesRef<*>?, reading: CValuesRef<*>?): Int = memScoped { GetTemporalReading(timestamp, device?.getPointer(this), reading?.getPointer(this)) }
    fun RegisterReadingCallback(device: CPointer<*>?, inputKind: Int, analogThreshold: Float, context: CPointer<*>?, callbackFunc: CPointer<*>?, callbackToken: CPointer<*>?): Int = checkHresult(abiIGameInput_8(ptr, device, inputKind, analogThreshold, context, callbackFunc, callbackToken))
    fun RegisterReadingCallback(device: CValuesRef<*>?, inputKind: Int, analogThreshold: Float, context: CValuesRef<*>?, callbackFunc: CValuesRef<*>?, callbackToken: CValuesRef<*>?): Int = memScoped { RegisterReadingCallback(device?.getPointer(this), inputKind, analogThreshold, context?.getPointer(this), callbackFunc?.getPointer(this), callbackToken?.getPointer(this)) }
    fun RegisterDeviceCallback(device: CPointer<*>?, inputKind: Int, statusFilter: Int, enumerationKind: Int, context: CPointer<*>?, callbackFunc: CPointer<*>?, callbackToken: CPointer<*>?): Int = checkHresult(abiIGameInput_9(ptr, device, inputKind, statusFilter, enumerationKind, context, callbackFunc, callbackToken))
    fun RegisterDeviceCallback(device: CValuesRef<*>?, inputKind: Int, statusFilter: Int, enumerationKind: Int, context: CValuesRef<*>?, callbackFunc: CValuesRef<*>?, callbackToken: CValuesRef<*>?): Int = memScoped { RegisterDeviceCallback(device?.getPointer(this), inputKind, statusFilter, enumerationKind, context?.getPointer(this), callbackFunc?.getPointer(this), callbackToken?.getPointer(this)) }
    fun RegisterSystemButtonCallback(device: CPointer<*>?, buttonFilter: Int, context: CPointer<*>?, callbackFunc: CPointer<*>?, callbackToken: CPointer<*>?): Int = checkHresult(abiIGameInput_10(ptr, device, buttonFilter, context, callbackFunc, callbackToken))
    fun RegisterSystemButtonCallback(device: CValuesRef<*>?, buttonFilter: Int, context: CValuesRef<*>?, callbackFunc: CValuesRef<*>?, callbackToken: CValuesRef<*>?): Int = memScoped { RegisterSystemButtonCallback(device?.getPointer(this), buttonFilter, context?.getPointer(this), callbackFunc?.getPointer(this), callbackToken?.getPointer(this)) }
    fun RegisterKeyboardLayoutCallback(device: CPointer<*>?, context: CPointer<*>?, callbackFunc: CPointer<*>?, callbackToken: CPointer<*>?): Int = checkHresult(abiIGameInput_11(ptr, device, context, callbackFunc, callbackToken))
    fun RegisterKeyboardLayoutCallback(device: CValuesRef<*>?, context: CValuesRef<*>?, callbackFunc: CValuesRef<*>?, callbackToken: CValuesRef<*>?): Int = memScoped { RegisterKeyboardLayoutCallback(device?.getPointer(this), context?.getPointer(this), callbackFunc?.getPointer(this), callbackToken?.getPointer(this)) }
    fun StopCallback(callbackToken: ULong): Unit = abiIGameInput_12(ptr, callbackToken)
    fun UnregisterCallback(callbackToken: ULong, timeoutInMicroseconds: ULong): UByte = abiIGameInput_13(ptr, callbackToken, timeoutInMicroseconds)
    fun CreateDispatcher(dispatcher: CPointer<*>?): Int = checkHresult(abiIGameInput_14(ptr, dispatcher))
    fun CreateDispatcher(dispatcher: CValuesRef<*>?): Int = memScoped { CreateDispatcher(dispatcher?.getPointer(this)) }
    fun CreateAggregateDevice(inputKind: Int, device: CPointer<*>?): Int = checkHresult(abiIGameInput_15(ptr, inputKind, device))
    fun CreateAggregateDevice(inputKind: Int, device: CValuesRef<*>?): Int = memScoped { CreateAggregateDevice(inputKind, device?.getPointer(this)) }
    fun FindDeviceFromId(value0: CPointer<*>?, device: CPointer<*>?): Int = checkHresult(abiIGameInput_16(ptr, value0, device))
    fun FindDeviceFromId(value0: CValuesRef<*>?, device: CValuesRef<*>?): Int = memScoped { FindDeviceFromId(value0?.getPointer(this), device?.getPointer(this)) }
    fun FindDeviceFromObject(value0: CPointer<*>?, device: CPointer<*>?): Int = checkHresult(abiIGameInput_17(ptr, value0, device))
    fun FindDeviceFromObject(value0: CValuesRef<*>?, device: CValuesRef<*>?): Int = memScoped { FindDeviceFromObject(value0?.getPointer(this), device?.getPointer(this)) }
    fun FindDeviceFromPlatformHandle(value0: CPointer<*>?, device: CPointer<*>?): Int = checkHresult(abiIGameInput_18(ptr, value0, device))
    fun FindDeviceFromPlatformHandle(value0: CValuesRef<*>?, device: CValuesRef<*>?): Int = memScoped { FindDeviceFromPlatformHandle(value0?.getPointer(this), device?.getPointer(this)) }
    fun FindDeviceFromPlatformString(value0: CPointer<*>?, device: CPointer<*>?): Int = checkHresult(abiIGameInput_19(ptr, value0, device))
    fun FindDeviceFromPlatformString(value0: CValuesRef<*>?, device: CValuesRef<*>?): Int = memScoped { FindDeviceFromPlatformString(value0?.getPointer(this), device?.getPointer(this)) }
    fun EnableOemDeviceSupport(vendorId: UShort, productId: UShort, interfaceNumber: UByte, collectionNumber: UByte): Int = checkHresult(abiIGameInput_20(ptr, vendorId, productId, interfaceNumber, collectionNumber))
    fun SetFocusPolicy(policy: Int): Unit = abiIGameInput_21(ptr, policy)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11be2a7eu, 0x4254u, 0x445au, 0x9c09ffc40f006918uL)
    }
}

interface IGameInputImpl {
    fun GetCurrentReading(inputKind: Int, device: COpaquePointer?, reading: COpaquePointer?): Int
    fun GetNextReading(referenceReading: COpaquePointer?, inputKind: Int, device: COpaquePointer?, reading: COpaquePointer?): Int
    fun GetPreviousReading(referenceReading: COpaquePointer?, inputKind: Int, device: COpaquePointer?, reading: COpaquePointer?): Int
    fun GetTemporalReading(timestamp: ULong, device: COpaquePointer?, reading: COpaquePointer?): Int
    fun RegisterReadingCallback(device: COpaquePointer?, inputKind: Int, analogThreshold: Float, context: COpaquePointer?, callbackFunc: COpaquePointer?, callbackToken: COpaquePointer?): Int
    fun RegisterDeviceCallback(device: COpaquePointer?, inputKind: Int, statusFilter: Int, enumerationKind: Int, context: COpaquePointer?, callbackFunc: COpaquePointer?, callbackToken: COpaquePointer?): Int
    fun RegisterSystemButtonCallback(device: COpaquePointer?, buttonFilter: Int, context: COpaquePointer?, callbackFunc: COpaquePointer?, callbackToken: COpaquePointer?): Int
    fun RegisterKeyboardLayoutCallback(device: COpaquePointer?, context: COpaquePointer?, callbackFunc: COpaquePointer?, callbackToken: COpaquePointer?): Int
    fun CreateDispatcher(dispatcher: COpaquePointer?): Int
    fun CreateAggregateDevice(inputKind: Int, device: COpaquePointer?): Int
    fun FindDeviceFromId(value0: COpaquePointer?, device: COpaquePointer?): Int
    fun FindDeviceFromObject(value0: COpaquePointer?, device: COpaquePointer?): Int
    fun FindDeviceFromPlatformHandle(value0: COpaquePointer?, device: COpaquePointer?): Int
    fun FindDeviceFromPlatformString(value0: COpaquePointer?, device: COpaquePointer?): Int
    fun EnableOemDeviceSupport(vendorId: UShort, productId: UShort, interfaceNumber: UByte, collectionNumber: UByte): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11be2a7eu, 0x4254u, 0x445au, 0x9c09ffc40f006918uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11be2a7eu, 0x4254u, 0x445au, 0x9c09ffc40f006918uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGameInputImpl).GetCurrentReading(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGameInputImpl).GetNextReading(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGameInputImpl).GetPreviousReading(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGameInputImpl).GetTemporalReading(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Float, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IGameInputImpl).RegisterReadingCallback(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IGameInputImpl).RegisterDeviceCallback(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IGameInputImpl).RegisterSystemButtonCallback(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IGameInputImpl).RegisterKeyboardLayoutCallback(a0, a1, a2, a3) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGameInputImpl).CreateDispatcher(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IGameInputImpl).CreateAggregateDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGameInputImpl).FindDeviceFromId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGameInputImpl).FindDeviceFromObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGameInputImpl).FindDeviceFromPlatformHandle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGameInputImpl).FindDeviceFromPlatformString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UShort, a2: UByte, a3: UByte -> implemented(self) { (it as IGameInputImpl).EnableOemDeviceSupport(a0, a1, a2, a3) } },
                null,
            ))
        }
    }
}

private fun abiIGameInputDevice_3(self: COpaquePointer?): COpaquePointer? = method(self, 3).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiIGameInputDevice_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGameInputDevice_5(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 5).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIGameInputDevice_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIGameInputDevice_7(self: COpaquePointer?, a0: UInt): UByte = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUByte()

private fun abiIGameInputDevice_8(self: COpaquePointer?, a0: UInt, a1: Float): Unit = method(self, 8).toCPointer<CFunction<(Long, Int, Float) -> Unit>>()!!(address(self), a0.toInt(), a1)

private fun abiIGameInputDevice_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIGameInputDevice_10(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 10).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIGameInputDevice_11(self: COpaquePointer?, a0: UByte): Unit = method(self, 11).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0.toInt())

private fun abiIGameInputDevice_12(self: COpaquePointer?): Unit = method(self, 12).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIGameInputDevice_13(self: COpaquePointer?): Unit = method(self, 13).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIGameInputDevice_14(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiIGameInputDevice_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIGameInputDevice_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameInputDevice_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameInputDevice_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGameInputDevice_19(self: COpaquePointer?, a0: UInt, a1: ULong, a2: CPointer<*>?, a3: ULong, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), address(a2), a3.toLong(), address(a4), address(a5))

private fun abiIGameInputDevice_20(self: COpaquePointer?, a0: ULong): UByte = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong()).toUByte()

private fun abiIGameInputDevice_21(self: COpaquePointer?): Unit = method(self, 21).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class IGameInputDevice(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDeviceInfo(): COpaquePointer? = abiIGameInputDevice_3(ptr)
    fun GetDeviceStatus(): Int = abiIGameInputDevice_4(ptr)
    fun GetBatteryState(state: CPointer<*>?): Unit = abiIGameInputDevice_5(ptr, state)
    fun GetBatteryState(state: CValuesRef<*>?): Unit = memScoped { GetBatteryState(state?.getPointer(this)) }
    fun CreateForceFeedbackEffect(motorIndex: UInt, params: CPointer<*>?, effect: CPointer<*>?): Int = checkHresult(abiIGameInputDevice_6(ptr, motorIndex, params, effect))
    fun CreateForceFeedbackEffect(motorIndex: UInt, params: CValuesRef<*>?, effect: CValuesRef<*>?): Int = memScoped { CreateForceFeedbackEffect(motorIndex, params?.getPointer(this), effect?.getPointer(this)) }
    fun IsForceFeedbackMotorPoweredOn(motorIndex: UInt): UByte = abiIGameInputDevice_7(ptr, motorIndex)
    fun SetForceFeedbackMotorGain(motorIndex: UInt, masterGain: Float): Unit = abiIGameInputDevice_8(ptr, motorIndex, masterGain)
    fun SetHapticMotorState(motorIndex: UInt, params: CPointer<*>?): Int = checkHresult(abiIGameInputDevice_9(ptr, motorIndex, params))
    fun SetHapticMotorState(motorIndex: UInt, params: CValuesRef<*>?): Int = memScoped { SetHapticMotorState(motorIndex, params?.getPointer(this)) }
    fun SetRumbleState(params: CPointer<*>?): Unit = abiIGameInputDevice_10(ptr, params)
    fun SetRumbleState(params: CValuesRef<*>?): Unit = memScoped { SetRumbleState(params?.getPointer(this)) }
    fun SetInputSynchronizationState(enabled: UByte): Unit = abiIGameInputDevice_11(ptr, enabled)
    fun SendInputSynchronizationHint(): Unit = abiIGameInputDevice_12(ptr)
    fun PowerOff(): Unit = abiIGameInputDevice_13(ptr)
    fun CreateRawDeviceReport(reportId: UInt, reportKind: Int, report: CPointer<*>?): Int = checkHresult(abiIGameInputDevice_14(ptr, reportId, reportKind, report))
    fun CreateRawDeviceReport(reportId: UInt, reportKind: Int, report: CValuesRef<*>?): Int = memScoped { CreateRawDeviceReport(reportId, reportKind, report?.getPointer(this)) }
    fun GetRawDeviceFeature(reportId: UInt, report: CPointer<*>?): Int = checkHresult(abiIGameInputDevice_15(ptr, reportId, report))
    fun GetRawDeviceFeature(reportId: UInt, report: CValuesRef<*>?): Int = memScoped { GetRawDeviceFeature(reportId, report?.getPointer(this)) }
    fun SetRawDeviceFeature(report: CPointer<*>?): Int = checkHresult(abiIGameInputDevice_16(ptr, report))
    fun SetRawDeviceFeature(report: CValuesRef<*>?): Int = memScoped { SetRawDeviceFeature(report?.getPointer(this)) }
    fun SendRawDeviceOutput(report: CPointer<*>?): Int = checkHresult(abiIGameInputDevice_17(ptr, report))
    fun SendRawDeviceOutput(report: CValuesRef<*>?): Int = memScoped { SendRawDeviceOutput(report?.getPointer(this)) }
    fun SendRawDeviceOutputWithResponse(requestReport: CPointer<*>?, responseReport: CPointer<*>?): Int = checkHresult(abiIGameInputDevice_18(ptr, requestReport, responseReport))
    fun SendRawDeviceOutputWithResponse(requestReport: CValuesRef<*>?, responseReport: CValuesRef<*>?): Int = memScoped { SendRawDeviceOutputWithResponse(requestReport?.getPointer(this), responseReport?.getPointer(this)) }
    fun ExecuteRawDeviceIoControl(controlCode: UInt, inputBufferSize: ULong, inputBuffer: CPointer<*>?, outputBufferSize: ULong, outputBuffer: CPointer<*>?, outputSize: CPointer<*>?): Int = checkHresult(abiIGameInputDevice_19(ptr, controlCode, inputBufferSize, inputBuffer, outputBufferSize, outputBuffer, outputSize))
    fun ExecuteRawDeviceIoControl(controlCode: UInt, inputBufferSize: ULong, inputBuffer: CValuesRef<*>?, outputBufferSize: ULong, outputBuffer: CValuesRef<*>?, outputSize: CValuesRef<*>?): Int = memScoped { ExecuteRawDeviceIoControl(controlCode, inputBufferSize, inputBuffer?.getPointer(this), outputBufferSize, outputBuffer?.getPointer(this), outputSize?.getPointer(this)) }
    fun AcquireExclusiveRawDeviceAccess(timeoutInMicroseconds: ULong): UByte = abiIGameInputDevice_20(ptr, timeoutInMicroseconds)
    fun ReleaseExclusiveRawDeviceAccess(): Unit = abiIGameInputDevice_21(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31dd86fbu, 0x4c1bu, 0x408au, 0x868f439b3cd47125uL)
    }
}

interface IGameInputDeviceImpl {
    fun GetDeviceStatus(): Int
    fun CreateForceFeedbackEffect(motorIndex: UInt, params: COpaquePointer?, effect: COpaquePointer?): Int
    fun SetHapticMotorState(motorIndex: UInt, params: COpaquePointer?): Int
    fun CreateRawDeviceReport(reportId: UInt, reportKind: Int, report: COpaquePointer?): Int
    fun GetRawDeviceFeature(reportId: UInt, report: COpaquePointer?): Int
    fun SetRawDeviceFeature(report: COpaquePointer?): Int
    fun SendRawDeviceOutput(report: COpaquePointer?): Int
    fun SendRawDeviceOutputWithResponse(requestReport: COpaquePointer?, responseReport: COpaquePointer?): Int
    fun ExecuteRawDeviceIoControl(controlCode: UInt, inputBufferSize: ULong, inputBuffer: COpaquePointer?, outputBufferSize: ULong, outputBuffer: COpaquePointer?, outputSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31dd86fbu, 0x4c1bu, 0x408au, 0x868f439b3cd47125uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x31dd86fbu, 0x4c1bu, 0x408au, 0x868f439b3cd47125uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGameInputDeviceImpl).GetDeviceStatus() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGameInputDeviceImpl).CreateForceFeedbackEffect(a0, a1, a2) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IGameInputDeviceImpl).SetHapticMotorState(a0, a1) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IGameInputDeviceImpl).CreateRawDeviceReport(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IGameInputDeviceImpl).GetRawDeviceFeature(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGameInputDeviceImpl).SetRawDeviceFeature(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGameInputDeviceImpl).SendRawDeviceOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGameInputDeviceImpl).SendRawDeviceOutputWithResponse(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: COpaquePointer?, a3: ULong, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IGameInputDeviceImpl).ExecuteRawDeviceIoControl(a0, a1, a2, a3, a4, a5) } },
                null,
                null,
            ))
        }
    }
}

private fun abiIGameInputDispatcher_3(self: COpaquePointer?, a0: ULong): UByte = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong()).toUByte()

private fun abiIGameInputDispatcher_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGameInputDispatcher(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Dispatch(quotaInMicroseconds: ULong): UByte = abiIGameInputDispatcher_3(ptr, quotaInMicroseconds)
    fun OpenWaitHandle(waitHandle: CPointer<*>?): Int = checkHresult(abiIGameInputDispatcher_4(ptr, waitHandle))
    fun OpenWaitHandle(waitHandle: CValuesRef<*>?): Int = memScoped { OpenWaitHandle(waitHandle?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x415eed2eu, 0x98cbu, 0x42c2u, 0x8f28b94601074e31uL)
    }
}

interface IGameInputDispatcherImpl {
    fun OpenWaitHandle(waitHandle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x415eed2eu, 0x98cbu, 0x42c2u, 0x8f28b94601074e31uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x415eed2eu, 0x98cbu, 0x42c2u, 0x8f28b94601074e31uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGameInputDispatcherImpl).OpenWaitHandle(a0) } },
            ))
        }
    }
}

private fun abiIGameInputForceFeedbackEffect_3(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIGameInputForceFeedbackEffect_4(self: COpaquePointer?): UInt = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIGameInputForceFeedbackEffect_5(self: COpaquePointer?): Float = method(self, 5).toCPointer<CFunction<(Long) -> Float>>()!!(address(self))

private fun abiIGameInputForceFeedbackEffect_6(self: COpaquePointer?, a0: Float): Unit = method(self, 6).toCPointer<CFunction<(Long, Float) -> Unit>>()!!(address(self), a0)

private fun abiIGameInputForceFeedbackEffect_7(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIGameInputForceFeedbackEffect_8(self: COpaquePointer?, a0: CPointer<*>?): UByte = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0)).toUByte()

private fun abiIGameInputForceFeedbackEffect_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGameInputForceFeedbackEffect_10(self: COpaquePointer?, a0: Int): Unit = method(self, 10).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

open class IGameInputForceFeedbackEffect(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDevice(device: CPointer<*>?): Unit = abiIGameInputForceFeedbackEffect_3(ptr, device)
    fun GetDevice(device: CValuesRef<*>?): Unit = memScoped { GetDevice(device?.getPointer(this)) }
    fun GetMotorIndex(): UInt = abiIGameInputForceFeedbackEffect_4(ptr)
    fun GetGain(): Float = abiIGameInputForceFeedbackEffect_5(ptr)
    fun SetGain(gain: Float): Unit = abiIGameInputForceFeedbackEffect_6(ptr, gain)
    fun GetParams(params: CPointer<*>?): Unit = abiIGameInputForceFeedbackEffect_7(ptr, params)
    fun GetParams(params: CValuesRef<*>?): Unit = memScoped { GetParams(params?.getPointer(this)) }
    fun SetParams(params: CPointer<*>?): UByte = abiIGameInputForceFeedbackEffect_8(ptr, params)
    fun SetParams(params: CValuesRef<*>?): UByte = memScoped { SetParams(params?.getPointer(this)) }
    fun GetState(): Int = abiIGameInputForceFeedbackEffect_9(ptr)
    fun SetState(state: Int): Unit = abiIGameInputForceFeedbackEffect_10(ptr, state)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51bda05eu, 0xf742u, 0x45d9u, 0xb0859444ae48381duL)
    }
}

interface IGameInputForceFeedbackEffectImpl {
    fun GetState(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51bda05eu, 0xf742u, 0x45d9u, 0xb0859444ae48381duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x51bda05eu, 0xf742u, 0x45d9u, 0xb0859444ae48381duL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGameInputForceFeedbackEffectImpl).GetState() } },
                null,
            ))
        }
    }
}

private fun abiIGameInputRawDeviceReport_3(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIGameInputRawDeviceReport_4(self: COpaquePointer?): COpaquePointer? = method(self, 4).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiIGameInputRawDeviceReport_5(self: COpaquePointer?): ULong = method(self, 5).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

private fun abiIGameInputRawDeviceReport_6(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): ULong = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(self), a0.toLong(), address(a1)).toULong()

private fun abiIGameInputRawDeviceReport_7(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): UByte = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1)).toUByte()

private fun abiIGameInputRawDeviceReport_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): UByte = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1)).toUByte()

private fun abiIGameInputRawDeviceReport_9(self: COpaquePointer?, a0: UInt, a1: Long): UByte = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1).toUByte()

private fun abiIGameInputRawDeviceReport_10(self: COpaquePointer?, a0: UInt): UByte = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUByte()

private fun abiIGameInputRawDeviceReport_11(self: COpaquePointer?): UByte = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUByte()

open class IGameInputRawDeviceReport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDevice(device: CPointer<*>?): Unit = abiIGameInputRawDeviceReport_3(ptr, device)
    fun GetDevice(device: CValuesRef<*>?): Unit = memScoped { GetDevice(device?.getPointer(this)) }
    fun GetReportInfo(): COpaquePointer? = abiIGameInputRawDeviceReport_4(ptr)
    fun GetRawDataSize(): ULong = abiIGameInputRawDeviceReport_5(ptr)
    fun GetRawData(bufferSize: ULong, buffer: CPointer<*>?): ULong = abiIGameInputRawDeviceReport_6(ptr, bufferSize, buffer)
    fun GetRawData(bufferSize: ULong, buffer: CValuesRef<*>?): ULong = memScoped { GetRawData(bufferSize, buffer?.getPointer(this)) }
    fun SetRawData(bufferSize: ULong, buffer: CPointer<*>?): UByte = abiIGameInputRawDeviceReport_7(ptr, bufferSize, buffer)
    fun SetRawData(bufferSize: ULong, buffer: CValuesRef<*>?): UByte = memScoped { SetRawData(bufferSize, buffer?.getPointer(this)) }
    fun GetItemValue(itemIndex: UInt, value0: CPointer<*>?): UByte = abiIGameInputRawDeviceReport_8(ptr, itemIndex, value0)
    fun GetItemValue(itemIndex: UInt, value0: CValuesRef<*>?): UByte = memScoped { GetItemValue(itemIndex, value0?.getPointer(this)) }
    fun SetItemValue(itemIndex: UInt, value0: Long): UByte = abiIGameInputRawDeviceReport_9(ptr, itemIndex, value0)
    fun ResetItemValue(itemIndex: UInt): UByte = abiIGameInputRawDeviceReport_10(ptr, itemIndex)
    fun ResetAllItems(): UByte = abiIGameInputRawDeviceReport_11(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61f08cf1u, 0x1ffcu, 0x40cau, 0xa2b8e1ab8bc5b6dcuL)
    }
}

interface IGameInputRawDeviceReportImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61f08cf1u, 0x1ffcu, 0x40cau, 0xa2b8e1ab8bc5b6dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x61f08cf1u, 0x1ffcu, 0x40cau, 0xa2b8e1ab8bc5b6dcuL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIGameInputReading_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGameInputReading_4(self: COpaquePointer?, a0: Int): ULong = method(self, 4).toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(self), a0).toULong()

private fun abiIGameInputReading_5(self: COpaquePointer?): ULong = method(self, 5).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

private fun abiIGameInputReading_6(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 6).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIGameInputReading_7(self: COpaquePointer?, a0: CPointer<*>?): UByte = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0)).toUByte()

private fun abiIGameInputReading_8(self: COpaquePointer?): UInt = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIGameInputReading_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): UInt = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1)).toUInt()

private fun abiIGameInputReading_10(self: COpaquePointer?): UInt = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIGameInputReading_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): UInt = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1)).toUInt()

private fun abiIGameInputReading_12(self: COpaquePointer?): UInt = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIGameInputReading_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): UInt = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1)).toUInt()

private fun abiIGameInputReading_14(self: COpaquePointer?): UInt = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIGameInputReading_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): UInt = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1)).toUInt()

private fun abiIGameInputReading_16(self: COpaquePointer?, a0: CPointer<*>?): UByte = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0)).toUByte()

private fun abiIGameInputReading_17(self: COpaquePointer?): UInt = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIGameInputReading_18(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): UInt = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1)).toUInt()

private fun abiIGameInputReading_19(self: COpaquePointer?, a0: CPointer<*>?): UByte = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0)).toUByte()

private fun abiIGameInputReading_20(self: COpaquePointer?, a0: CPointer<*>?): UByte = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0)).toUByte()

private fun abiIGameInputReading_21(self: COpaquePointer?, a0: CPointer<*>?): UByte = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0)).toUByte()

private fun abiIGameInputReading_22(self: COpaquePointer?, a0: CPointer<*>?): UByte = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0)).toUByte()

private fun abiIGameInputReading_23(self: COpaquePointer?, a0: CPointer<*>?): UByte = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0)).toUByte()

private fun abiIGameInputReading_24(self: COpaquePointer?, a0: CPointer<*>?): UByte = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0)).toUByte()

open class IGameInputReading(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInputKind(): Int = abiIGameInputReading_3(ptr)
    fun GetSequenceNumber(inputKind: Int): ULong = abiIGameInputReading_4(ptr, inputKind)
    fun GetTimestamp(): ULong = abiIGameInputReading_5(ptr)
    fun GetDevice(device: CPointer<*>?): Unit = abiIGameInputReading_6(ptr, device)
    fun GetDevice(device: CValuesRef<*>?): Unit = memScoped { GetDevice(device?.getPointer(this)) }
    fun GetRawReport(report: CPointer<*>?): UByte = abiIGameInputReading_7(ptr, report)
    fun GetRawReport(report: CValuesRef<*>?): UByte = memScoped { GetRawReport(report?.getPointer(this)) }
    fun GetControllerAxisCount(): UInt = abiIGameInputReading_8(ptr)
    fun GetControllerAxisState(stateArrayCount: UInt, stateArray: CPointer<*>?): UInt = abiIGameInputReading_9(ptr, stateArrayCount, stateArray)
    fun GetControllerAxisState(stateArrayCount: UInt, stateArray: CValuesRef<*>?): UInt = memScoped { GetControllerAxisState(stateArrayCount, stateArray?.getPointer(this)) }
    fun GetControllerButtonCount(): UInt = abiIGameInputReading_10(ptr)
    fun GetControllerButtonState(stateArrayCount: UInt, stateArray: CPointer<*>?): UInt = abiIGameInputReading_11(ptr, stateArrayCount, stateArray)
    fun GetControllerButtonState(stateArrayCount: UInt, stateArray: CValuesRef<*>?): UInt = memScoped { GetControllerButtonState(stateArrayCount, stateArray?.getPointer(this)) }
    fun GetControllerSwitchCount(): UInt = abiIGameInputReading_12(ptr)
    fun GetControllerSwitchState(stateArrayCount: UInt, stateArray: CPointer<*>?): UInt = abiIGameInputReading_13(ptr, stateArrayCount, stateArray)
    fun GetControllerSwitchState(stateArrayCount: UInt, stateArray: CValuesRef<*>?): UInt = memScoped { GetControllerSwitchState(stateArrayCount, stateArray?.getPointer(this)) }
    fun GetKeyCount(): UInt = abiIGameInputReading_14(ptr)
    fun GetKeyState(stateArrayCount: UInt, stateArray: CPointer<*>?): UInt = abiIGameInputReading_15(ptr, stateArrayCount, stateArray)
    fun GetKeyState(stateArrayCount: UInt, stateArray: CValuesRef<*>?): UInt = memScoped { GetKeyState(stateArrayCount, stateArray?.getPointer(this)) }
    fun GetMouseState(state: CPointer<*>?): UByte = abiIGameInputReading_16(ptr, state)
    fun GetMouseState(state: CValuesRef<*>?): UByte = memScoped { GetMouseState(state?.getPointer(this)) }
    fun GetTouchCount(): UInt = abiIGameInputReading_17(ptr)
    fun GetTouchState(stateArrayCount: UInt, stateArray: CPointer<*>?): UInt = abiIGameInputReading_18(ptr, stateArrayCount, stateArray)
    fun GetTouchState(stateArrayCount: UInt, stateArray: CValuesRef<*>?): UInt = memScoped { GetTouchState(stateArrayCount, stateArray?.getPointer(this)) }
    fun GetMotionState(state: CPointer<*>?): UByte = abiIGameInputReading_19(ptr, state)
    fun GetMotionState(state: CValuesRef<*>?): UByte = memScoped { GetMotionState(state?.getPointer(this)) }
    fun GetArcadeStickState(state: CPointer<*>?): UByte = abiIGameInputReading_20(ptr, state)
    fun GetArcadeStickState(state: CValuesRef<*>?): UByte = memScoped { GetArcadeStickState(state?.getPointer(this)) }
    fun GetFlightStickState(state: CPointer<*>?): UByte = abiIGameInputReading_21(ptr, state)
    fun GetFlightStickState(state: CValuesRef<*>?): UByte = memScoped { GetFlightStickState(state?.getPointer(this)) }
    fun GetGamepadState(state: CPointer<*>?): UByte = abiIGameInputReading_22(ptr, state)
    fun GetGamepadState(state: CValuesRef<*>?): UByte = memScoped { GetGamepadState(state?.getPointer(this)) }
    fun GetRacingWheelState(state: CPointer<*>?): UByte = abiIGameInputReading_23(ptr, state)
    fun GetRacingWheelState(state: CValuesRef<*>?): UByte = memScoped { GetRacingWheelState(state?.getPointer(this)) }
    fun GetUiNavigationState(state: CPointer<*>?): UByte = abiIGameInputReading_24(ptr, state)
    fun GetUiNavigationState(state: CValuesRef<*>?): UByte = memScoped { GetUiNavigationState(state?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2156947au, 0xe1fau, 0x4de0u, 0xa30bd812931dbd8duL)
    }
}

interface IGameInputReadingImpl {
    fun GetInputKind(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2156947au, 0xe1fau, 0x4de0u, 0xa30bd812931dbd8duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2156947au, 0xe1fau, 0x4de0u, 0xa30bd812931dbd8duL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IGameInputReadingImpl).GetInputKind() } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

