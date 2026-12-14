@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ai.machinelearning.directml

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(2)

const val DML_TARGET_VERSION: UInt = 0x6400u

const val DML_TENSOR_DIMENSION_COUNT_MAX: UInt = 0x5u

const val DML_TENSOR_DIMENSION_COUNT_MAX1: UInt = 0x8u

const val DML_TEMPORARY_BUFFER_ALIGNMENT: UInt = 0x100u

const val DML_PERSISTENT_BUFFER_ALIGNMENT: UInt = 0x100u

const val DML_MINIMUM_BUFFER_TENSOR_ALIGNMENT: UInt = 0x10u

fun DMLCreateDevice(d3d12Device: CPointer<*>?, flags: Int, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 0, "DirectML.dll", "DMLCreateDevice").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(d3d12Device), flags, address(riid), address(ppv))

fun DMLCreateDevice(d3d12Device: CValuesRef<*>?, flags: Int, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { DMLCreateDevice(d3d12Device?.getPointer(this), flags, riid?.getPointer(this), ppv?.getPointer(this)) }

fun DMLCreateDevice1(d3d12Device: CPointer<*>?, flags: Int, minimumFeatureLevel: Int, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 1, "DirectML.dll", "DMLCreateDevice1").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(d3d12Device), flags, minimumFeatureLevel, address(riid), address(ppv))

fun DMLCreateDevice1(d3d12Device: CValuesRef<*>?, flags: Int, minimumFeatureLevel: Int, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { DMLCreateDevice1(d3d12Device?.getPointer(this), flags, minimumFeatureLevel, riid?.getPointer(this), ppv?.getPointer(this)) }

class DML_ACTIVATION_CELU_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Alpha: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
}

class DML_ACTIVATION_ELU_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Alpha: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
}

class DML_ACTIVATION_HARDMAX_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DML_ACTIVATION_HARD_SIGMOID_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Alpha: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var Beta: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

class DML_ACTIVATION_IDENTITY_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DML_ACTIVATION_LEAKY_RELU_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Alpha: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
}

class DML_ACTIVATION_LINEAR_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Alpha: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var Beta: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

class DML_ACTIVATION_LOG_SOFTMAX_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DML_ACTIVATION_PARAMETERIZED_RELU_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var SlopeTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ACTIVATION_PARAMETRIC_SOFTPLUS_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Alpha: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var Beta: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

class DML_ACTIVATION_RELU_GRAD_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var InputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ACTIVATION_RELU_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DML_ACTIVATION_SCALED_ELU_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Alpha: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var Gamma: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

class DML_ACTIVATION_SCALED_TANH_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Alpha: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var Beta: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

class DML_ACTIVATION_SHRINK_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Bias: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var Threshold: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

class DML_ACTIVATION_SIGMOID_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DML_ACTIVATION_SOFTMAX_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DML_ACTIVATION_SOFTPLUS_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Steepness: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
}

class DML_ACTIVATION_SOFTSIGN_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DML_ACTIVATION_TANH_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DML_ACTIVATION_THRESHOLDED_RELU_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Alpha: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
}

class DML_ADAM_OPTIMIZER_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var InputParametersTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var InputFirstMomentTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var InputSecondMomentTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var GradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var TrainingStepTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var OutputParametersTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var OutputFirstMomentTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var OutputSecondMomentTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var LearningRate: Float
        get() = memberAt<FloatVar>(64L).value
        set(value) {
            memberAt<FloatVar>(64L).value = value
        }
    var Beta1: Float
        get() = memberAt<FloatVar>(68L).value
        set(value) {
            memberAt<FloatVar>(68L).value = value
        }
    var Beta2: Float
        get() = memberAt<FloatVar>(72L).value
        set(value) {
            memberAt<FloatVar>(72L).value = value
        }
    var Epsilon: Float
        get() = memberAt<FloatVar>(76L).value
        set(value) {
            memberAt<FloatVar>(76L).value = value
        }
}

class DML_ARGMAX_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var AxisCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Axes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var AxisDirection: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class DML_ARGMIN_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var AxisCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Axes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var AxisDirection: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class DML_AVERAGE_POOLING_GRAD_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var InputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DimensionCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Strides: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var WindowSize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var StartPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var EndPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var IncludePadding: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
}

class DML_AVERAGE_POOLING_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DimensionCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Strides: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var WindowSize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var StartPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var EndPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var IncludePadding: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
}

typealias DML_AXIS_DIRECTION = Int

const val DML_AXIS_DIRECTION_INCREASING: Int = 0

const val DML_AXIS_DIRECTION_DECREASING: Int = 1

class DML_BATCH_NORMALIZATION_GRAD_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var InputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var MeanTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var VarianceTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ScaleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var OutputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var OutputScaleGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var OutputBiasGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Epsilon: Float
        get() = memberAt<FloatVar>(64L).value
        set(value) {
            memberAt<FloatVar>(64L).value = value
        }
}

class DML_BATCH_NORMALIZATION_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var MeanTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var VarianceTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ScaleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var BiasTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Spatial: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var Epsilon: Float
        get() = memberAt<FloatVar>(52L).value
        set(value) {
            memberAt<FloatVar>(52L).value = value
        }
    var FusedActivation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class DML_BATCH_NORMALIZATION_TRAINING_GRAD_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var InputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var MeanTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var VarianceTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ScaleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var OutputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var OutputScaleGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var OutputBiasGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Epsilon: Float
        get() = memberAt<FloatVar>(64L).value
        set(value) {
            memberAt<FloatVar>(64L).value = value
        }
}

class DML_BATCH_NORMALIZATION_TRAINING_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ScaleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var BiasTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var FusedAddTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var OutputMeanTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var OutputVarianceTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Epsilon: Float
        get() = memberAt<FloatVar>(56L).value
        set(value) {
            memberAt<FloatVar>(56L).value = value
        }
    var FusedActivation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class DML_BINDING_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Desc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DML_BINDING_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var RequiredDescriptorCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TemporaryResourceSize: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var PersistentResourceSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class DML_BINDING_TABLE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Dispatchable: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val CPUDescriptorHandle: windows.win32.graphics.direct3d12.D3D12_CPU_DESCRIPTOR_HANDLE get() = memberAt(8L)
    val GPUDescriptorHandle: windows.win32.graphics.direct3d12.D3D12_GPU_DESCRIPTOR_HANDLE get() = memberAt(16L)
    var SizeInDescriptors: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias DML_BINDING_TYPE = Int

const val DML_BINDING_TYPE_NONE: Int = 0

const val DML_BINDING_TYPE_BUFFER: Int = 1

const val DML_BINDING_TYPE_BUFFER_ARRAY: Int = 2

class DML_BUFFER_ARRAY_BINDING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var BindingCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Bindings: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DML_BUFFER_BINDING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Offset: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var SizeInBytes: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class DML_BUFFER_TENSOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var DataType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var DimensionCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Sizes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Strides: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var TotalTensorSizeInBytes: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var GuaranteedBaseOffsetAlignment: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

class DML_CAST_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DML_CONVOLUTION_DIRECTION = Int

const val DML_CONVOLUTION_DIRECTION_FORWARD: Int = 0

const val DML_CONVOLUTION_DIRECTION_BACKWARD: Int = 1

class DML_CONVOLUTION_INTEGER_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var InputZeroPointTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var FilterTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var FilterZeroPointTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var DimensionCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Strides: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Dilations: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var StartPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var EndPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var GroupCount: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
}

typealias DML_CONVOLUTION_MODE = Int

const val DML_CONVOLUTION_MODE_CONVOLUTION: Int = 0

const val DML_CONVOLUTION_MODE_CROSS_CORRELATION: Int = 1

class DML_CONVOLUTION_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var FilterTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var BiasTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Mode: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var Direction: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var DimensionCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Strides: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Dilations: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var StartPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var EndPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var OutputPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var GroupCount: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var FusedActivation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

typealias DML_CREATE_DEVICE_FLAGS = Int

const val DML_CREATE_DEVICE_FLAG_NONE: Int = 0

const val DML_CREATE_DEVICE_FLAG_DEBUG: Int = 1

class DML_CUMULATIVE_PRODUCT_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Axis: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var AxisDirection: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var HasExclusiveProduct: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class DML_CUMULATIVE_SUMMATION_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Axis: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var AxisDirection: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var HasExclusiveSum: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

typealias DML_DEPTH_SPACE_ORDER = Int

const val DML_DEPTH_SPACE_ORDER_DEPTH_COLUMN_ROW: Int = 0

const val DML_DEPTH_SPACE_ORDER_COLUMN_ROW_DEPTH: Int = 1

class DML_DEPTH_TO_SPACE1_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var BlockSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Order: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class DML_DEPTH_TO_SPACE_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var BlockSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DML_DIAGONAL_MATRIX_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Offset: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Value: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

class DML_DYNAMIC_QUANTIZE_LINEAR_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputScaleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var OutputZeroPointTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DML_ELEMENT_WISE_ABS_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_ACOSH_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_ACOS_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_ADD1_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var FusedActivation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DML_ELEMENT_WISE_ADD_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_ASINH_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_ASIN_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_ATANH_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_ATAN_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_ATAN_YX_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_BIT_AND_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_BIT_COUNT_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DML_ELEMENT_WISE_BIT_NOT_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DML_ELEMENT_WISE_BIT_OR_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_BIT_SHIFT_LEFT_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_BIT_SHIFT_RIGHT_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_BIT_XOR_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_CEIL_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_CLIP1_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var MinMaxDataType: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val Min: DML_SCALAR_UNION get() = memberAt(32L)
    val Max: DML_SCALAR_UNION get() = memberAt(40L)
}

class DML_ELEMENT_WISE_CLIP_GRAD1_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var InputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var MinMaxDataType: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val Min: DML_SCALAR_UNION get() = memberAt(32L)
    val Max: DML_SCALAR_UNION get() = memberAt(40L)
}

class DML_ELEMENT_WISE_CLIP_GRAD_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var InputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Min: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
    var Max: Float
        get() = memberAt<FloatVar>(28L).value
        set(value) {
            memberAt<FloatVar>(28L).value = value
        }
}

class DML_ELEMENT_WISE_CLIP_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Min: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
    var Max: Float
        get() = memberAt<FloatVar>(28L).value
        set(value) {
            memberAt<FloatVar>(28L).value = value
        }
}

class DML_ELEMENT_WISE_CONSTANT_POW_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Exponent: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
}

class DML_ELEMENT_WISE_COSH_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_COS_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_DEQUANTIZE_LINEAR_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ScaleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ZeroPointTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DML_ELEMENT_WISE_DIFFERENCE_SQUARE_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_DIVIDE_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_ERF_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_EXP_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_FLOOR_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_IDENTITY_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_IF_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ConditionTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DML_ELEMENT_WISE_IS_INFINITY_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var InfinityMode: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_IS_NAN_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DML_ELEMENT_WISE_LOGICAL_AND_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_LOGICAL_EQUALS_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_LOGICAL_GREATER_THAN_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_LOGICAL_GREATER_THAN_OR_EQUAL_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_LOGICAL_LESS_THAN_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_LOGICAL_LESS_THAN_OR_EQUAL_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_LOGICAL_NOT_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DML_ELEMENT_WISE_LOGICAL_OR_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_LOGICAL_XOR_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_LOG_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_MAX_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_MEAN_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_MIN_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_MODULUS_FLOOR_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_MODULUS_TRUNCATE_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_MULTIPLY_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_NEGATE_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DML_ELEMENT_WISE_POW_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ExponentTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DML_ELEMENT_WISE_QUANTIZED_LINEAR_ADD_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var AScaleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var AZeroPointTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var BScaleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var BZeroPointTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var OutputScaleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var OutputZeroPointTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class DML_ELEMENT_WISE_QUANTIZE_LINEAR_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ScaleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ZeroPointTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DML_ELEMENT_WISE_RECIP_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_ROUND_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var RoundingMode: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_SIGN_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DML_ELEMENT_WISE_SINH_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_SIN_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_SQRT_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_SUBTRACT_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_TANH_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_TAN_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ELEMENT_WISE_THRESHOLD_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ScaleBias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Min: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
}

typealias DML_EXECUTION_FLAGS = Int

const val DML_EXECUTION_FLAG_NONE: Int = 0

const val DML_EXECUTION_FLAG_ALLOW_HALF_PRECISION_COMPUTATION: Int = 1

const val DML_EXECUTION_FLAG_DISABLE_META_COMMANDS: Int = 2

const val DML_EXECUTION_FLAG_DESCRIPTORS_VOLATILE: Int = 4

typealias DML_FEATURE = Int

const val DML_FEATURE_TENSOR_DATA_TYPE_SUPPORT: Int = 0

const val DML_FEATURE_FEATURE_LEVELS: Int = 1

class DML_FEATURE_DATA_FEATURE_LEVELS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var MaxSupportedFeatureLevel: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class DML_FEATURE_DATA_TENSOR_DATA_TYPE_SUPPORT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var IsSupported: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias DML_FEATURE_LEVEL = Int

const val DML_FEATURE_LEVEL_1_0: Int = 4096

const val DML_FEATURE_LEVEL_2_0: Int = 8192

const val DML_FEATURE_LEVEL_2_1: Int = 8448

const val DML_FEATURE_LEVEL_3_0: Int = 12288

const val DML_FEATURE_LEVEL_3_1: Int = 12544

const val DML_FEATURE_LEVEL_4_0: Int = 16384

const val DML_FEATURE_LEVEL_4_1: Int = 16640

const val DML_FEATURE_LEVEL_5_0: Int = 20480

const val DML_FEATURE_LEVEL_5_1: Int = 20736

const val DML_FEATURE_LEVEL_5_2: Int = 20992

const val DML_FEATURE_LEVEL_6_0: Int = 24576

const val DML_FEATURE_LEVEL_6_1: Int = 24832

const val DML_FEATURE_LEVEL_6_2: Int = 25088

const val DML_FEATURE_LEVEL_6_3: Int = 25344

const val DML_FEATURE_LEVEL_6_4: Int = 25600

class DML_FEATURE_QUERY_FEATURE_LEVELS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var RequestedFeatureLevelCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var RequestedFeatureLevels: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DML_FEATURE_QUERY_TENSOR_DATA_TYPE_SUPPORT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var DataType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class DML_FILL_VALUE_CONSTANT_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ValueDataType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val Value: DML_SCALAR_UNION get() = memberAt(16L)
}

class DML_FILL_VALUE_SEQUENCE_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ValueDataType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val ValueStart: DML_SCALAR_UNION get() = memberAt(16L)
    val ValueDelta: DML_SCALAR_UNION get() = memberAt(24L)
}

class DML_GATHER_ELEMENTS_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var IndicesTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Axis: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DML_GATHER_ND1_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var IndicesTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var InputDimensionCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var IndicesDimensionCount: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var BatchDimensionCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class DML_GATHER_ND_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var IndicesTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var InputDimensionCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var IndicesDimensionCount: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class DML_GATHER_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var IndicesTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Axis: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var IndexDimensions: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class DML_GEMM_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var CTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var TransA: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var TransB: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var Alpha: Float
        get() = memberAt<FloatVar>(40L).value
        set(value) {
            memberAt<FloatVar>(40L).value = value
        }
    var Beta: Float
        get() = memberAt<FloatVar>(44L).value
        set(value) {
            memberAt<FloatVar>(44L).value = value
        }
    var FusedActivation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class DML_GRAPH_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var InputCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OutputCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NodeCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Nodes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var InputEdgeCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var InputEdges: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var OutputEdgeCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var OutputEdges: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var IntermediateEdgeCount: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var IntermediateEdges: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class DML_GRAPH_EDGE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Desc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DML_GRAPH_EDGE_TYPE = Int

const val DML_GRAPH_EDGE_TYPE_INVALID: Int = 0

const val DML_GRAPH_EDGE_TYPE_INPUT: Int = 1

const val DML_GRAPH_EDGE_TYPE_OUTPUT: Int = 2

const val DML_GRAPH_EDGE_TYPE_INTERMEDIATE: Int = 3

class DML_GRAPH_NODE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Desc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DML_GRAPH_NODE_TYPE = Int

const val DML_GRAPH_NODE_TYPE_INVALID: Int = 0

const val DML_GRAPH_NODE_TYPE_OPERATOR: Int = 1

class DML_GRU_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var WeightTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var RecurrenceTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var BiasTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var HiddenInitTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var SequenceLengthsTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var OutputSequenceTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var OutputSingleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ActivationDescCount: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var ActivationDescs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var Direction: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
    var LinearBeforeReset: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
}

class DML_INPUT_GRAPH_EDGE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var GraphInputIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ToNodeIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ToNodeInputIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_INTERMEDIATE_GRAPH_EDGE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var FromNodeIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FromNodeOutputIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ToNodeIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ToNodeInputIndex: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias DML_INTERPOLATION_MODE = Int

const val DML_INTERPOLATION_MODE_NEAREST_NEIGHBOR: Int = 0

const val DML_INTERPOLATION_MODE_LINEAR: Int = 1

typealias DML_IS_INFINITY_MODE = Int

const val DML_IS_INFINITY_MODE_EITHER: Int = 0

const val DML_IS_INFINITY_MODE_POSITIVE: Int = 1

const val DML_IS_INFINITY_MODE_NEGATIVE: Int = 2

class DML_JOIN_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InputTensors: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Axis: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DML_LOCAL_RESPONSE_NORMALIZATION_GRAD_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var InputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var CrossChannel: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var LocalSize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var Alpha: Float
        get() = memberAt<FloatVar>(32L).value
        set(value) {
            memberAt<FloatVar>(32L).value = value
        }
    var Beta: Float
        get() = memberAt<FloatVar>(36L).value
        set(value) {
            memberAt<FloatVar>(36L).value = value
        }
    var Bias: Float
        get() = memberAt<FloatVar>(40L).value
        set(value) {
            memberAt<FloatVar>(40L).value = value
        }
}

class DML_LOCAL_RESPONSE_NORMALIZATION_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var CrossChannel: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var LocalSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Alpha: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
    var Beta: Float
        get() = memberAt<FloatVar>(28L).value
        set(value) {
            memberAt<FloatVar>(28L).value = value
        }
    var Bias: Float
        get() = memberAt<FloatVar>(32L).value
        set(value) {
            memberAt<FloatVar>(32L).value = value
        }
}

class DML_LP_NORMALIZATION_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Axis: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Epsilon: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var P: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DML_LP_POOLING_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DimensionCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Strides: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var WindowSize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var StartPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var EndPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var P: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class DML_LSTM_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var WeightTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var RecurrenceTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var BiasTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var HiddenInitTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var CellMemInitTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var SequenceLengthsTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var PeepholeTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var OutputSequenceTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var OutputSingleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var OutputCellSingleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var ActivationDescCount: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var ActivationDescs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var Direction: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
    var ClipThreshold: Float
        get() = memberAt<FloatVar>(108L).value
        set(value) {
            memberAt<FloatVar>(108L).value = value
        }
    var UseClipThreshold: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
    var CoupleInputForget: Int
        get() = memberAt<IntVar>(116L).value
        set(value) {
            memberAt<IntVar>(116L).value = value
        }
}

class DML_MATRIX_MULTIPLY_INTEGER_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var AZeroPointTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var BZeroPointTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

typealias DML_MATRIX_TRANSFORM = Int

const val DML_MATRIX_TRANSFORM_NONE: Int = 0

const val DML_MATRIX_TRANSFORM_TRANSPOSE: Int = 1

class DML_MAX_POOLING1_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputIndicesTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var DimensionCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Strides: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var WindowSize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var StartPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var EndPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class DML_MAX_POOLING2_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputIndicesTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var DimensionCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Strides: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var WindowSize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var StartPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var EndPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Dilations: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class DML_MAX_POOLING_GRAD_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var InputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var DimensionCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Strides: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var WindowSize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var StartPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var EndPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var Dilations: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class DML_MAX_POOLING_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DimensionCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Strides: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var WindowSize: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var StartPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var EndPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class DML_MAX_UNPOOLING_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var IndicesTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_MEAN_VARIANCE_NORMALIZATION1_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ScaleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var BiasTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var AxisCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Axes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var NormalizeVariance: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var Epsilon: Float
        get() = memberAt<FloatVar>(52L).value
        set(value) {
            memberAt<FloatVar>(52L).value = value
        }
    var FusedActivation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class DML_MEAN_VARIANCE_NORMALIZATION_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ScaleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var BiasTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var CrossChannel: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var NormalizeVariance: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var Epsilon: Float
        get() = memberAt<FloatVar>(40L).value
        set(value) {
            memberAt<FloatVar>(40L).value = value
        }
    var FusedActivation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class DML_NONZERO_COORDINATES_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputCountTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputCoordinatesTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_ONE_HOT_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var IndicesTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ValuesTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Axis: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DML_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Desc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DML_OPERATOR_GRAPH_NODE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Operator: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DML_OPERATOR_TYPE = Int

const val DML_OPERATOR_INVALID: Int = 0

const val DML_OPERATOR_ELEMENT_WISE_IDENTITY: Int = 1

const val DML_OPERATOR_ELEMENT_WISE_ABS: Int = 2

const val DML_OPERATOR_ELEMENT_WISE_ACOS: Int = 3

const val DML_OPERATOR_ELEMENT_WISE_ADD: Int = 4

const val DML_OPERATOR_ELEMENT_WISE_ASIN: Int = 5

const val DML_OPERATOR_ELEMENT_WISE_ATAN: Int = 6

const val DML_OPERATOR_ELEMENT_WISE_CEIL: Int = 7

const val DML_OPERATOR_ELEMENT_WISE_CLIP: Int = 8

const val DML_OPERATOR_ELEMENT_WISE_COS: Int = 9

const val DML_OPERATOR_ELEMENT_WISE_DIVIDE: Int = 10

const val DML_OPERATOR_ELEMENT_WISE_EXP: Int = 11

const val DML_OPERATOR_ELEMENT_WISE_FLOOR: Int = 12

const val DML_OPERATOR_ELEMENT_WISE_LOG: Int = 13

const val DML_OPERATOR_ELEMENT_WISE_LOGICAL_AND: Int = 14

const val DML_OPERATOR_ELEMENT_WISE_LOGICAL_EQUALS: Int = 15

const val DML_OPERATOR_ELEMENT_WISE_LOGICAL_GREATER_THAN: Int = 16

const val DML_OPERATOR_ELEMENT_WISE_LOGICAL_LESS_THAN: Int = 17

const val DML_OPERATOR_ELEMENT_WISE_LOGICAL_NOT: Int = 18

const val DML_OPERATOR_ELEMENT_WISE_LOGICAL_OR: Int = 19

const val DML_OPERATOR_ELEMENT_WISE_LOGICAL_XOR: Int = 20

const val DML_OPERATOR_ELEMENT_WISE_MAX: Int = 21

const val DML_OPERATOR_ELEMENT_WISE_MEAN: Int = 22

const val DML_OPERATOR_ELEMENT_WISE_MIN: Int = 23

const val DML_OPERATOR_ELEMENT_WISE_MULTIPLY: Int = 24

const val DML_OPERATOR_ELEMENT_WISE_POW: Int = 25

const val DML_OPERATOR_ELEMENT_WISE_CONSTANT_POW: Int = 26

const val DML_OPERATOR_ELEMENT_WISE_RECIP: Int = 27

const val DML_OPERATOR_ELEMENT_WISE_SIN: Int = 28

const val DML_OPERATOR_ELEMENT_WISE_SQRT: Int = 29

const val DML_OPERATOR_ELEMENT_WISE_SUBTRACT: Int = 30

const val DML_OPERATOR_ELEMENT_WISE_TAN: Int = 31

const val DML_OPERATOR_ELEMENT_WISE_THRESHOLD: Int = 32

const val DML_OPERATOR_ELEMENT_WISE_QUANTIZE_LINEAR: Int = 33

const val DML_OPERATOR_ELEMENT_WISE_DEQUANTIZE_LINEAR: Int = 34

const val DML_OPERATOR_ACTIVATION_ELU: Int = 35

const val DML_OPERATOR_ACTIVATION_HARDMAX: Int = 36

const val DML_OPERATOR_ACTIVATION_HARD_SIGMOID: Int = 37

const val DML_OPERATOR_ACTIVATION_IDENTITY: Int = 38

const val DML_OPERATOR_ACTIVATION_LEAKY_RELU: Int = 39

const val DML_OPERATOR_ACTIVATION_LINEAR: Int = 40

const val DML_OPERATOR_ACTIVATION_LOG_SOFTMAX: Int = 41

const val DML_OPERATOR_ACTIVATION_PARAMETERIZED_RELU: Int = 42

const val DML_OPERATOR_ACTIVATION_PARAMETRIC_SOFTPLUS: Int = 43

const val DML_OPERATOR_ACTIVATION_RELU: Int = 44

const val DML_OPERATOR_ACTIVATION_SCALED_ELU: Int = 45

const val DML_OPERATOR_ACTIVATION_SCALED_TANH: Int = 46

const val DML_OPERATOR_ACTIVATION_SIGMOID: Int = 47

const val DML_OPERATOR_ACTIVATION_SOFTMAX: Int = 48

const val DML_OPERATOR_ACTIVATION_SOFTPLUS: Int = 49

const val DML_OPERATOR_ACTIVATION_SOFTSIGN: Int = 50

const val DML_OPERATOR_ACTIVATION_TANH: Int = 51

const val DML_OPERATOR_ACTIVATION_THRESHOLDED_RELU: Int = 52

const val DML_OPERATOR_CONVOLUTION: Int = 53

const val DML_OPERATOR_GEMM: Int = 54

const val DML_OPERATOR_REDUCE: Int = 55

const val DML_OPERATOR_AVERAGE_POOLING: Int = 56

const val DML_OPERATOR_LP_POOLING: Int = 57

const val DML_OPERATOR_MAX_POOLING: Int = 58

const val DML_OPERATOR_ROI_POOLING: Int = 59

const val DML_OPERATOR_SLICE: Int = 60

const val DML_OPERATOR_CAST: Int = 61

const val DML_OPERATOR_SPLIT: Int = 62

const val DML_OPERATOR_JOIN: Int = 63

const val DML_OPERATOR_PADDING: Int = 64

const val DML_OPERATOR_VALUE_SCALE_2D: Int = 65

const val DML_OPERATOR_UPSAMPLE_2D: Int = 66

const val DML_OPERATOR_GATHER: Int = 67

const val DML_OPERATOR_SPACE_TO_DEPTH: Int = 68

const val DML_OPERATOR_DEPTH_TO_SPACE: Int = 69

const val DML_OPERATOR_TILE: Int = 70

const val DML_OPERATOR_TOP_K: Int = 71

const val DML_OPERATOR_BATCH_NORMALIZATION: Int = 72

const val DML_OPERATOR_MEAN_VARIANCE_NORMALIZATION: Int = 73

const val DML_OPERATOR_LOCAL_RESPONSE_NORMALIZATION: Int = 74

const val DML_OPERATOR_LP_NORMALIZATION: Int = 75

const val DML_OPERATOR_RNN: Int = 76

const val DML_OPERATOR_LSTM: Int = 77

const val DML_OPERATOR_GRU: Int = 78

const val DML_OPERATOR_ELEMENT_WISE_SIGN: Int = 79

const val DML_OPERATOR_ELEMENT_WISE_IS_NAN: Int = 80

const val DML_OPERATOR_ELEMENT_WISE_ERF: Int = 81

const val DML_OPERATOR_ELEMENT_WISE_SINH: Int = 82

const val DML_OPERATOR_ELEMENT_WISE_COSH: Int = 83

const val DML_OPERATOR_ELEMENT_WISE_TANH: Int = 84

const val DML_OPERATOR_ELEMENT_WISE_ASINH: Int = 85

const val DML_OPERATOR_ELEMENT_WISE_ACOSH: Int = 86

const val DML_OPERATOR_ELEMENT_WISE_ATANH: Int = 87

const val DML_OPERATOR_ELEMENT_WISE_IF: Int = 88

const val DML_OPERATOR_ELEMENT_WISE_ADD1: Int = 89

const val DML_OPERATOR_ACTIVATION_SHRINK: Int = 90

const val DML_OPERATOR_MAX_POOLING1: Int = 91

const val DML_OPERATOR_MAX_UNPOOLING: Int = 92

const val DML_OPERATOR_DIAGONAL_MATRIX: Int = 93

const val DML_OPERATOR_SCATTER_ELEMENTS: Int = 94

const val DML_OPERATOR_SCATTER: Int = 94

const val DML_OPERATOR_ONE_HOT: Int = 95

const val DML_OPERATOR_RESAMPLE: Int = 96

const val DML_OPERATOR_ELEMENT_WISE_BIT_SHIFT_LEFT: Int = 97

const val DML_OPERATOR_ELEMENT_WISE_BIT_SHIFT_RIGHT: Int = 98

const val DML_OPERATOR_ELEMENT_WISE_ROUND: Int = 99

const val DML_OPERATOR_ELEMENT_WISE_IS_INFINITY: Int = 100

const val DML_OPERATOR_ELEMENT_WISE_MODULUS_TRUNCATE: Int = 101

const val DML_OPERATOR_ELEMENT_WISE_MODULUS_FLOOR: Int = 102

const val DML_OPERATOR_FILL_VALUE_CONSTANT: Int = 103

const val DML_OPERATOR_FILL_VALUE_SEQUENCE: Int = 104

const val DML_OPERATOR_CUMULATIVE_SUMMATION: Int = 105

const val DML_OPERATOR_REVERSE_SUBSEQUENCES: Int = 106

const val DML_OPERATOR_GATHER_ELEMENTS: Int = 107

const val DML_OPERATOR_GATHER_ND: Int = 108

const val DML_OPERATOR_SCATTER_ND: Int = 109

const val DML_OPERATOR_MAX_POOLING2: Int = 110

const val DML_OPERATOR_SLICE1: Int = 111

const val DML_OPERATOR_TOP_K1: Int = 112

const val DML_OPERATOR_DEPTH_TO_SPACE1: Int = 113

const val DML_OPERATOR_SPACE_TO_DEPTH1: Int = 114

const val DML_OPERATOR_MEAN_VARIANCE_NORMALIZATION1: Int = 115

const val DML_OPERATOR_RESAMPLE1: Int = 116

const val DML_OPERATOR_MATRIX_MULTIPLY_INTEGER: Int = 117

const val DML_OPERATOR_QUANTIZED_LINEAR_MATRIX_MULTIPLY: Int = 118

const val DML_OPERATOR_CONVOLUTION_INTEGER: Int = 119

const val DML_OPERATOR_QUANTIZED_LINEAR_CONVOLUTION: Int = 120

const val DML_OPERATOR_ELEMENT_WISE_BIT_AND: Int = 121

const val DML_OPERATOR_ELEMENT_WISE_BIT_OR: Int = 122

const val DML_OPERATOR_ELEMENT_WISE_BIT_XOR: Int = 123

const val DML_OPERATOR_ELEMENT_WISE_BIT_NOT: Int = 124

const val DML_OPERATOR_ELEMENT_WISE_BIT_COUNT: Int = 125

const val DML_OPERATOR_ELEMENT_WISE_LOGICAL_GREATER_THAN_OR_EQUAL: Int = 126

const val DML_OPERATOR_ELEMENT_WISE_LOGICAL_LESS_THAN_OR_EQUAL: Int = 127

const val DML_OPERATOR_ACTIVATION_CELU: Int = 128

const val DML_OPERATOR_ACTIVATION_RELU_GRAD: Int = 129

const val DML_OPERATOR_AVERAGE_POOLING_GRAD: Int = 130

const val DML_OPERATOR_MAX_POOLING_GRAD: Int = 131

const val DML_OPERATOR_RANDOM_GENERATOR: Int = 132

const val DML_OPERATOR_NONZERO_COORDINATES: Int = 133

const val DML_OPERATOR_RESAMPLE_GRAD: Int = 134

const val DML_OPERATOR_SLICE_GRAD: Int = 135

const val DML_OPERATOR_ADAM_OPTIMIZER: Int = 136

const val DML_OPERATOR_ARGMIN: Int = 137

const val DML_OPERATOR_ARGMAX: Int = 138

const val DML_OPERATOR_ROI_ALIGN: Int = 139

const val DML_OPERATOR_GATHER_ND1: Int = 140

const val DML_OPERATOR_ELEMENT_WISE_ATAN_YX: Int = 141

const val DML_OPERATOR_ELEMENT_WISE_CLIP_GRAD: Int = 142

const val DML_OPERATOR_ELEMENT_WISE_DIFFERENCE_SQUARE: Int = 143

const val DML_OPERATOR_LOCAL_RESPONSE_NORMALIZATION_GRAD: Int = 144

const val DML_OPERATOR_CUMULATIVE_PRODUCT: Int = 145

const val DML_OPERATOR_BATCH_NORMALIZATION_GRAD: Int = 146

const val DML_OPERATOR_ELEMENT_WISE_QUANTIZED_LINEAR_ADD: Int = 147

const val DML_OPERATOR_DYNAMIC_QUANTIZE_LINEAR: Int = 148

const val DML_OPERATOR_ROI_ALIGN1: Int = 149

const val DML_OPERATOR_ROI_ALIGN_GRAD: Int = 150

const val DML_OPERATOR_BATCH_NORMALIZATION_TRAINING: Int = 151

const val DML_OPERATOR_BATCH_NORMALIZATION_TRAINING_GRAD: Int = 152

const val DML_OPERATOR_ELEMENT_WISE_CLIP1: Int = 153

const val DML_OPERATOR_ELEMENT_WISE_CLIP_GRAD1: Int = 154

const val DML_OPERATOR_PADDING1: Int = 155

const val DML_OPERATOR_ELEMENT_WISE_NEGATE: Int = 156

class DML_OUTPUT_GRAPH_EDGE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var FromNodeIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FromNodeOutputIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var GraphOutputIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DML_PADDING1_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var PaddingMode: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var PaddingValueDataType: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val PaddingValue: DML_SCALAR_UNION get() = memberAt(24L)
    var DimensionCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var StartPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var EndPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

typealias DML_PADDING_MODE = Int

const val DML_PADDING_MODE_CONSTANT: Int = 0

const val DML_PADDING_MODE_EDGE: Int = 1

const val DML_PADDING_MODE_REFLECTION: Int = 2

const val DML_PADDING_MODE_SYMMETRIC: Int = 3

class DML_PADDING_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var PaddingMode: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var PaddingValue: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var DimensionCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var StartPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var EndPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class DML_QUANTIZED_LINEAR_CONVOLUTION_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var InputScaleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var InputZeroPointTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var FilterTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var FilterScaleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var FilterZeroPointTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var BiasTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var OutputScaleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var OutputZeroPointTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var DimensionCount: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var Strides: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var Dilations: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var StartPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var EndPadding: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var GroupCount: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
}

class DML_QUANTIZED_LINEAR_MATRIX_MULTIPLY_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var ATensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var AScaleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var AZeroPointTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var BTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var BScaleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var BZeroPointTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var OutputScaleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var OutputZeroPointTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class DML_RANDOM_GENERATOR_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputStateTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputStateTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

typealias DML_RANDOM_GENERATOR_TYPE = Int

const val DML_RANDOM_GENERATOR_TYPE_PHILOX_4X32_10: Int = 0

typealias DML_RECURRENT_NETWORK_DIRECTION = Int

const val DML_RECURRENT_NETWORK_DIRECTION_FORWARD: Int = 0

const val DML_RECURRENT_NETWORK_DIRECTION_BACKWARD: Int = 1

const val DML_RECURRENT_NETWORK_DIRECTION_BIDIRECTIONAL: Int = 2

typealias DML_REDUCE_FUNCTION = Int

const val DML_REDUCE_FUNCTION_ARGMAX: Int = 0

const val DML_REDUCE_FUNCTION_ARGMIN: Int = 1

const val DML_REDUCE_FUNCTION_AVERAGE: Int = 2

const val DML_REDUCE_FUNCTION_L1: Int = 3

const val DML_REDUCE_FUNCTION_L2: Int = 4

const val DML_REDUCE_FUNCTION_LOG_SUM: Int = 5

const val DML_REDUCE_FUNCTION_LOG_SUM_EXP: Int = 6

const val DML_REDUCE_FUNCTION_MAX: Int = 7

const val DML_REDUCE_FUNCTION_MIN: Int = 8

const val DML_REDUCE_FUNCTION_MULTIPLY: Int = 9

const val DML_REDUCE_FUNCTION_SUM: Int = 10

const val DML_REDUCE_FUNCTION_SUM_SQUARE: Int = 11

class DML_REDUCE_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Function: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var AxisCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Axes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class DML_RESAMPLE1_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var InterpolationMode: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var DimensionCount: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Scales: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var InputPixelOffsets: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var OutputPixelOffsets: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class DML_RESAMPLE_GRAD_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var InputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var InterpolationMode: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var DimensionCount: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Scales: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var InputPixelOffsets: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var OutputPixelOffsets: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class DML_RESAMPLE_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var InterpolationMode: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var ScaleCount: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Scales: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DML_REVERSE_SUBSEQUENCES_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var SequenceLengthsTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Axis: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DML_RNN_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var WeightTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var RecurrenceTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var BiasTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var HiddenInitTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var SequenceLengthsTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var OutputSequenceTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var OutputSingleTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ActivationDescCount: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var ActivationDescs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var Direction: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
}

class DML_ROI_ALIGN1_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ROITensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var BatchIndicesTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ReductionFunction: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var InterpolationMode: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var SpatialScaleX: Float
        get() = memberAt<FloatVar>(40L).value
        set(value) {
            memberAt<FloatVar>(40L).value = value
        }
    var SpatialScaleY: Float
        get() = memberAt<FloatVar>(44L).value
        set(value) {
            memberAt<FloatVar>(44L).value = value
        }
    var InputPixelOffset: Float
        get() = memberAt<FloatVar>(48L).value
        set(value) {
            memberAt<FloatVar>(48L).value = value
        }
    var OutputPixelOffset: Float
        get() = memberAt<FloatVar>(52L).value
        set(value) {
            memberAt<FloatVar>(52L).value = value
        }
    var OutOfBoundsInputValue: Float
        get() = memberAt<FloatVar>(56L).value
        set(value) {
            memberAt<FloatVar>(56L).value = value
        }
    var MinimumSamplesPerOutput: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var MaximumSamplesPerOutput: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var AlignRegionsToCorners: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
}

class DML_ROI_ALIGN_GRAD_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var InputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ROITensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var BatchIndicesTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var OutputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var OutputROIGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ReductionFunction: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var InterpolationMode: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var SpatialScaleX: Float
        get() = memberAt<FloatVar>(56L).value
        set(value) {
            memberAt<FloatVar>(56L).value = value
        }
    var SpatialScaleY: Float
        get() = memberAt<FloatVar>(60L).value
        set(value) {
            memberAt<FloatVar>(60L).value = value
        }
    var InputPixelOffset: Float
        get() = memberAt<FloatVar>(64L).value
        set(value) {
            memberAt<FloatVar>(64L).value = value
        }
    var OutputPixelOffset: Float
        get() = memberAt<FloatVar>(68L).value
        set(value) {
            memberAt<FloatVar>(68L).value = value
        }
    var MinimumSamplesPerOutput: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var MaximumSamplesPerOutput: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var AlignRegionsToCorners: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
}

class DML_ROI_ALIGN_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ROITensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var BatchIndicesTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ReductionFunction: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var InterpolationMode: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var SpatialScaleX: Float
        get() = memberAt<FloatVar>(40L).value
        set(value) {
            memberAt<FloatVar>(40L).value = value
        }
    var SpatialScaleY: Float
        get() = memberAt<FloatVar>(44L).value
        set(value) {
            memberAt<FloatVar>(44L).value = value
        }
    var OutOfBoundsInputValue: Float
        get() = memberAt<FloatVar>(48L).value
        set(value) {
            memberAt<FloatVar>(48L).value = value
        }
    var MinimumSamplesPerOutput: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var MaximumSamplesPerOutput: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class DML_ROI_POOLING_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ROITensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SpatialScale: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
    val PooledSize: DML_SIZE_2D get() = memberAt(28L)
}

typealias DML_ROUNDING_MODE = Int

const val DML_ROUNDING_MODE_HALVES_TO_NEAREST_EVEN: Int = 0

const val DML_ROUNDING_MODE_TOWARD_ZERO: Int = 1

const val DML_ROUNDING_MODE_TOWARD_INFINITY: Int = 2

class DML_SCALAR_UNION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    val Bytes: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var Int8: Byte
        get() = memberAt<ByteVar>(0L).value
        set(value) {
            memberAt<ByteVar>(0L).value = value
        }
    var UInt8: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Int16: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var UInt16: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Int32: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var UInt32: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Int64: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var UInt64: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Float32: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var Float64: Double
        get() = memberAt<DoubleVar>(0L).value
        set(value) {
            memberAt<DoubleVar>(0L).value = value
        }
}

class DML_SCALE_BIAS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Scale: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var Bias: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

class DML_SCATTER_ND_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var IndicesTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var UpdatesTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var InputDimensionCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var IndicesDimensionCount: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class DML_SCATTER_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var IndicesTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var UpdatesTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Axis: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class DML_SIZE_2D(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Width: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Height: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DML_SLICE1_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DimensionCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var InputWindowOffsets: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var InputWindowSizes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var InputWindowStrides: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class DML_SLICE_GRAD_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var InputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputGradientTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DimensionCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var InputWindowOffsets: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var InputWindowSizes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var InputWindowStrides: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class DML_SLICE_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DimensionCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Offsets: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Sizes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Strides: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class DML_SPACE_TO_DEPTH1_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var BlockSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Order: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class DML_SPACE_TO_DEPTH_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var BlockSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DML_SPLIT_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var OutputTensors: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Axis: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias DML_TENSOR_DATA_TYPE = Int

const val DML_TENSOR_DATA_TYPE_UNKNOWN: Int = 0

const val DML_TENSOR_DATA_TYPE_FLOAT32: Int = 1

const val DML_TENSOR_DATA_TYPE_FLOAT16: Int = 2

const val DML_TENSOR_DATA_TYPE_UINT32: Int = 3

const val DML_TENSOR_DATA_TYPE_UINT16: Int = 4

const val DML_TENSOR_DATA_TYPE_UINT8: Int = 5

const val DML_TENSOR_DATA_TYPE_INT32: Int = 6

const val DML_TENSOR_DATA_TYPE_INT16: Int = 7

const val DML_TENSOR_DATA_TYPE_INT8: Int = 8

const val DML_TENSOR_DATA_TYPE_FLOAT64: Int = 9

const val DML_TENSOR_DATA_TYPE_UINT64: Int = 10

const val DML_TENSOR_DATA_TYPE_INT64: Int = 11

class DML_TENSOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Desc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DML_TENSOR_FLAGS = Int

const val DML_TENSOR_FLAG_NONE: Int = 0

const val DML_TENSOR_FLAG_OWNED_BY_DML: Int = 1

typealias DML_TENSOR_TYPE = Int

const val DML_TENSOR_TYPE_INVALID: Int = 0

const val DML_TENSOR_TYPE_BUFFER: Int = 1

class DML_TILE_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var RepeatsCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Repeats: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DML_TOP_K1_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputValueTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputIndexTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Axis: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var K: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var AxisDirection: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class DML_TOP_K_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputValueTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var OutputIndexTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Axis: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var K: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class DML_UPSAMPLE_2D_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val ScaleSize: DML_SIZE_2D get() = memberAt(16L)
    var InterpolationMode: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class DML_VALUE_SCALE_2D_OPERATOR_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var InputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var OutputTensor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Scale: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var ChannelCount: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Bias: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

private fun abiIDMLBindingTable_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Unit = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDMLBindingTable_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Unit = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDMLBindingTable_10(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 10).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIDMLBindingTable_11(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 11).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIDMLBindingTable_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDMLBindingTable(ptr: COpaquePointer) : IDMLDeviceChild(ptr) {
    fun BindInputs(bindingCount: UInt, bindings: CPointer<*>?): Unit = abiIDMLBindingTable_8(ptr, bindingCount, bindings)
    fun BindInputs(bindingCount: UInt, bindings: CValuesRef<*>?): Unit = memScoped { BindInputs(bindingCount, bindings?.getPointer(this)) }
    fun BindOutputs(bindingCount: UInt, bindings: CPointer<*>?): Unit = abiIDMLBindingTable_9(ptr, bindingCount, bindings)
    fun BindOutputs(bindingCount: UInt, bindings: CValuesRef<*>?): Unit = memScoped { BindOutputs(bindingCount, bindings?.getPointer(this)) }
    fun BindTemporaryResource(binding: CPointer<*>?): Unit = abiIDMLBindingTable_10(ptr, binding)
    fun BindTemporaryResource(binding: CValuesRef<*>?): Unit = memScoped { BindTemporaryResource(binding?.getPointer(this)) }
    fun BindPersistentResource(binding: CPointer<*>?): Unit = abiIDMLBindingTable_11(ptr, binding)
    fun BindPersistentResource(binding: CValuesRef<*>?): Unit = memScoped { BindPersistentResource(binding?.getPointer(this)) }
    fun Reset(desc: CPointer<*>?): Int = checkHresult(abiIDMLBindingTable_12(ptr, desc))
    fun Reset(desc: CValuesRef<*>?): Int = memScoped { Reset(desc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29c687dcu, 0xde74u, 0x4e3bu, 0xab001168f2fc3cfcuL)
    }
}

interface IDMLBindingTableImpl : IDMLDeviceChildImpl {
    fun Reset(desc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29c687dcu, 0xde74u, 0x4e3bu, 0xab001168f2fc3cfcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x29c687dcu, 0xde74u, 0x4e3bu, 0xab001168f2fc3cfcuL), guidOf(0x27e83142u, 0x8165u, 0x49e3u, 0x974e2fd66e4cb69duL), guidOf(0xc8263aacu, 0x9e0cu, 0x4a2du, 0x9b8e007521a3317cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDMLBindingTableImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDMLBindingTableImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLBindingTableImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDMLBindingTableImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLBindingTableImpl).GetDevice(a0, a1) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDMLBindingTableImpl).Reset(a0) } },
            ))
        }
    }
}

private fun abiIDMLCommandRecorder_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Unit = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1), address(a2))

open class IDMLCommandRecorder(ptr: COpaquePointer) : IDMLDeviceChild(ptr) {
    fun RecordDispatch(commandList: CPointer<*>?, dispatchable: CPointer<*>?, bindings: CPointer<*>?): Unit = abiIDMLCommandRecorder_8(ptr, commandList, dispatchable, bindings)
    fun RecordDispatch(commandList: CValuesRef<*>?, dispatchable: CValuesRef<*>?, bindings: CValuesRef<*>?): Unit = memScoped { RecordDispatch(commandList?.getPointer(this), dispatchable?.getPointer(this), bindings?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6857a76u, 0x2e3eu, 0x4fddu, 0xbff45d2ba10fb453uL)
    }
}

interface IDMLCommandRecorderImpl : IDMLDeviceChildImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6857a76u, 0x2e3eu, 0x4fddu, 0xbff45d2ba10fb453uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe6857a76u, 0x2e3eu, 0x4fddu, 0xbff45d2ba10fb453uL), guidOf(0x27e83142u, 0x8165u, 0x49e3u, 0x974e2fd66e4cb69duL), guidOf(0xc8263aacu, 0x9e0cu, 0x4a2du, 0x9b8e007521a3317cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDMLCommandRecorderImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDMLCommandRecorderImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLCommandRecorderImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDMLCommandRecorderImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLCommandRecorderImpl).GetDevice(a0, a1) } },
                null,
            ))
        }
    }
}

open class IDMLCompiledOperator(ptr: COpaquePointer) : IDMLDispatchable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b15e56au, 0xbf5cu, 0x4902u, 0x92d8da3a650afea4uL)
    }
}

interface IDMLCompiledOperatorImpl : IDMLDispatchableImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b15e56au, 0xbf5cu, 0x4902u, 0x92d8da3a650afea4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6b15e56au, 0xbf5cu, 0x4902u, 0x92d8da3a650afea4uL), guidOf(0xdcb821a8u, 0x1039u, 0x441eu, 0x9f1cb1759c2f3cecuL), guidOf(0xb1ab0825u, 0x4542u, 0x4a4bu, 0x86176dde6e8f6201uL), guidOf(0x27e83142u, 0x8165u, 0x49e3u, 0x974e2fd66e4cb69duL), guidOf(0xc8263aacu, 0x9e0cu, 0x4a2du, 0x9b8e007521a3317cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDMLCompiledOperatorImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDMLCompiledOperatorImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLCompiledOperatorImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDMLCompiledOperatorImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLCompiledOperatorImpl).GetDevice(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIDMLDebugDevice_3(self: COpaquePointer?, a0: Int): Unit = method(self, 3).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

open class IDMLDebugDevice(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetMuteDebugOutput(mute: Int): Unit = abiIDMLDebugDevice_3(ptr, mute)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d6f3ac9u, 0x394au, 0x4ac3u, 0x92a7390cc57a8217uL)
    }
}

interface IDMLDebugDeviceImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d6f3ac9u, 0x394au, 0x4ac3u, 0x92a7390cc57a8217uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7d6f3ac9u, 0x394au, 0x4ac3u, 0x92a7390cc57a8217uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIDMLDevice_7(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIDMLDevice_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDMLDevice_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIDMLDevice_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIDMLDevice_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDMLDevice_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDMLDevice_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDMLDevice_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDMLDevice_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDMLDevice_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDMLDevice(ptr: COpaquePointer) : IDMLObject(ptr) {
    fun CheckFeatureSupport(feature: Int, featureQueryDataSize: UInt, featureQueryData: CPointer<*>?, featureSupportDataSize: UInt, featureSupportData: CPointer<*>?): Int = checkHresult(abiIDMLDevice_7(ptr, feature, featureQueryDataSize, featureQueryData, featureSupportDataSize, featureSupportData))
    fun CheckFeatureSupport(feature: Int, featureQueryDataSize: UInt, featureQueryData: CValuesRef<*>?, featureSupportDataSize: UInt, featureSupportData: CValuesRef<*>?): Int = memScoped { CheckFeatureSupport(feature, featureQueryDataSize, featureQueryData?.getPointer(this), featureSupportDataSize, featureSupportData?.getPointer(this)) }
    fun CreateOperator(desc: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIDMLDevice_8(ptr, desc, riid, ppv))
    fun CreateOperator(desc: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateOperator(desc?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun CompileOperator(op0: CPointer<*>?, flags: Int, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIDMLDevice_9(ptr, op0, flags, riid, ppv))
    fun CompileOperator(op0: CValuesRef<*>?, flags: Int, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CompileOperator(op0?.getPointer(this), flags, riid?.getPointer(this), ppv?.getPointer(this)) }
    fun CreateOperatorInitializer(operatorCount: UInt, operators: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIDMLDevice_10(ptr, operatorCount, operators, riid, ppv))
    fun CreateOperatorInitializer(operatorCount: UInt, operators: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateOperatorInitializer(operatorCount, operators?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun CreateCommandRecorder(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIDMLDevice_11(ptr, riid, ppv))
    fun CreateCommandRecorder(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateCommandRecorder(riid?.getPointer(this), ppv?.getPointer(this)) }
    fun CreateBindingTable(desc: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIDMLDevice_12(ptr, desc, riid, ppv))
    fun CreateBindingTable(desc: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateBindingTable(desc?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun Evict(count: UInt, ppObjects: CPointer<*>?): Int = checkHresult(abiIDMLDevice_13(ptr, count, ppObjects))
    fun Evict(count: UInt, ppObjects: CValuesRef<*>?): Int = memScoped { Evict(count, ppObjects?.getPointer(this)) }
    fun MakeResident(count: UInt, ppObjects: CPointer<*>?): Int = checkHresult(abiIDMLDevice_14(ptr, count, ppObjects))
    fun MakeResident(count: UInt, ppObjects: CValuesRef<*>?): Int = memScoped { MakeResident(count, ppObjects?.getPointer(this)) }
    fun GetDeviceRemovedReason(): Int = checkHresult(abiIDMLDevice_15(ptr))
    fun GetParentDevice(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIDMLDevice_16(ptr, riid, ppv))
    fun GetParentDevice(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetParentDevice(riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6dbd6437u, 0x96fdu, 0x423fu, 0xa98cae5e7c2a573fuL)
    }
}

interface IDMLDeviceImpl : IDMLObjectImpl {
    fun CheckFeatureSupport(feature: Int, featureQueryDataSize: UInt, featureQueryData: COpaquePointer?, featureSupportDataSize: UInt, featureSupportData: COpaquePointer?): Int
    fun CreateOperator(desc: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun CompileOperator(op0: COpaquePointer?, flags: Int, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun CreateOperatorInitializer(operatorCount: UInt, operators: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun CreateCommandRecorder(riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun CreateBindingTable(desc: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun Evict(count: UInt, ppObjects: COpaquePointer?): Int
    fun MakeResident(count: UInt, ppObjects: COpaquePointer?): Int
    fun GetDeviceRemovedReason(): Int
    fun GetParentDevice(riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6dbd6437u, 0x96fdu, 0x423fu, 0xa98cae5e7c2a573fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6dbd6437u, 0x96fdu, 0x423fu, 0xa98cae5e7c2a573fuL), guidOf(0xc8263aacu, 0x9e0cu, 0x4a2du, 0x9b8e007521a3317cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDMLDeviceImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDMLDeviceImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLDeviceImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDMLDeviceImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDMLDeviceImpl).CheckFeatureSupport(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDMLDeviceImpl).CreateOperator(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDMLDeviceImpl).CompileOperator(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDMLDeviceImpl).CreateOperatorInitializer(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLDeviceImpl).CreateCommandRecorder(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDMLDeviceImpl).CreateBindingTable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDMLDeviceImpl).Evict(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDMLDeviceImpl).MakeResident(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDMLDeviceImpl).GetDeviceRemovedReason() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLDeviceImpl).GetParentDevice(a0, a1) } },
            ))
        }
    }
}

private fun abiIDMLDevice1_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

open class IDMLDevice1(ptr: COpaquePointer) : IDMLDevice(ptr) {
    fun CompileGraph(desc: CPointer<*>?, flags: Int, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIDMLDevice1_17(ptr, desc, flags, riid, ppv))
    fun CompileGraph(desc: CValuesRef<*>?, flags: Int, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CompileGraph(desc?.getPointer(this), flags, riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0884f9au, 0xd2beu, 0x4355u, 0xaa5d5901281ad1d2uL)
    }
}

interface IDMLDevice1Impl : IDMLDeviceImpl {
    fun CompileGraph(desc: COpaquePointer?, flags: Int, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0884f9au, 0xd2beu, 0x4355u, 0xaa5d5901281ad1d2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa0884f9au, 0xd2beu, 0x4355u, 0xaa5d5901281ad1d2uL), guidOf(0x6dbd6437u, 0x96fdu, 0x423fu, 0xa98cae5e7c2a573fuL), guidOf(0xc8263aacu, 0x9e0cu, 0x4a2du, 0x9b8e007521a3317cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDMLDevice1Impl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDMLDevice1Impl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLDevice1Impl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDMLDevice1Impl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDMLDevice1Impl).CheckFeatureSupport(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDMLDevice1Impl).CreateOperator(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDMLDevice1Impl).CompileOperator(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDMLDevice1Impl).CreateOperatorInitializer(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLDevice1Impl).CreateCommandRecorder(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDMLDevice1Impl).CreateBindingTable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDMLDevice1Impl).Evict(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDMLDevice1Impl).MakeResident(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDMLDevice1Impl).GetDeviceRemovedReason() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLDevice1Impl).GetParentDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDMLDevice1Impl).CompileGraph(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDMLDeviceChild_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDMLDeviceChild(ptr: COpaquePointer) : IDMLObject(ptr) {
    fun GetDevice(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIDMLDeviceChild_7(ptr, riid, ppv))
    fun GetDevice(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetDevice(riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27e83142u, 0x8165u, 0x49e3u, 0x974e2fd66e4cb69duL)
    }
}

interface IDMLDeviceChildImpl : IDMLObjectImpl {
    fun GetDevice(riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27e83142u, 0x8165u, 0x49e3u, 0x974e2fd66e4cb69duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27e83142u, 0x8165u, 0x49e3u, 0x974e2fd66e4cb69duL), guidOf(0xc8263aacu, 0x9e0cu, 0x4a2du, 0x9b8e007521a3317cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDMLDeviceChildImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDMLDeviceChildImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLDeviceChildImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDMLDeviceChildImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLDeviceChildImpl).GetDevice(a0, a1) } },
            ))
        }
    }
}

open class IDMLDispatchable(ptr: COpaquePointer) : IDMLPageable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb821a8u, 0x1039u, 0x441eu, 0x9f1cb1759c2f3cecuL)
    }
}

interface IDMLDispatchableImpl : IDMLPageableImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcb821a8u, 0x1039u, 0x441eu, 0x9f1cb1759c2f3cecuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdcb821a8u, 0x1039u, 0x441eu, 0x9f1cb1759c2f3cecuL), guidOf(0xb1ab0825u, 0x4542u, 0x4a4bu, 0x86176dde6e8f6201uL), guidOf(0x27e83142u, 0x8165u, 0x49e3u, 0x974e2fd66e4cb69duL), guidOf(0xc8263aacu, 0x9e0cu, 0x4a2du, 0x9b8e007521a3317cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDMLDispatchableImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDMLDispatchableImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLDispatchableImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDMLDispatchableImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLDispatchableImpl).GetDevice(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIDMLObject_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDMLObject_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDMLObject_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDMLObject_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDMLObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPrivateData(guid: CPointer<*>?, dataSize: CPointer<*>?, data: CPointer<*>?): Int = checkHresult(abiIDMLObject_3(ptr, guid, dataSize, data))
    fun GetPrivateData(guid: CValuesRef<*>?, dataSize: CValuesRef<*>?, data: CValuesRef<*>?): Int = memScoped { GetPrivateData(guid?.getPointer(this), dataSize?.getPointer(this), data?.getPointer(this)) }
    fun SetPrivateData(guid: CPointer<*>?, dataSize: UInt, data: CPointer<*>?): Int = checkHresult(abiIDMLObject_4(ptr, guid, dataSize, data))
    fun SetPrivateData(guid: CValuesRef<*>?, dataSize: UInt, data: CValuesRef<*>?): Int = memScoped { SetPrivateData(guid?.getPointer(this), dataSize, data?.getPointer(this)) }
    fun SetPrivateDataInterface(guid: CPointer<*>?, data: CPointer<*>?): Int = checkHresult(abiIDMLObject_5(ptr, guid, data))
    fun SetPrivateDataInterface(guid: CValuesRef<*>?, data: CValuesRef<*>?): Int = memScoped { SetPrivateDataInterface(guid?.getPointer(this), data?.getPointer(this)) }
    fun SetName(name: CPointer<*>?): Int = checkHresult(abiIDMLObject_6(ptr, name))
    fun SetName(name: CValuesRef<*>?): Int = memScoped { SetName(name?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8263aacu, 0x9e0cu, 0x4a2du, 0x9b8e007521a3317cuL)
    }
}

interface IDMLObjectImpl {
    fun GetPrivateData(guid: COpaquePointer?, dataSize: COpaquePointer?, data: COpaquePointer?): Int
    fun SetPrivateData(guid: COpaquePointer?, dataSize: UInt, data: COpaquePointer?): Int
    fun SetPrivateDataInterface(guid: COpaquePointer?, data: COpaquePointer?): Int
    fun SetName(name: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8263aacu, 0x9e0cu, 0x4a2du, 0x9b8e007521a3317cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc8263aacu, 0x9e0cu, 0x4a2du, 0x9b8e007521a3317cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDMLObjectImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDMLObjectImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLObjectImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDMLObjectImpl).SetName(a0) } },
            ))
        }
    }
}

open class IDMLOperator(ptr: COpaquePointer) : IDMLDeviceChild(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26caae7au, 0x3081u, 0x4633u, 0x9581226fbe57695duL)
    }
}

interface IDMLOperatorImpl : IDMLDeviceChildImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26caae7au, 0x3081u, 0x4633u, 0x9581226fbe57695duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x26caae7au, 0x3081u, 0x4633u, 0x9581226fbe57695duL), guidOf(0x27e83142u, 0x8165u, 0x49e3u, 0x974e2fd66e4cb69duL), guidOf(0xc8263aacu, 0x9e0cu, 0x4a2du, 0x9b8e007521a3317cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDMLOperatorImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDMLOperatorImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLOperatorImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDMLOperatorImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLOperatorImpl).GetDevice(a0, a1) } },
            ))
        }
    }
}

private fun abiIDMLOperatorInitializer_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IDMLOperatorInitializer(ptr: COpaquePointer) : IDMLDispatchable(ptr) {
    fun Reset(operatorCount: UInt, operators: CPointer<*>?): Int = checkHresult(abiIDMLOperatorInitializer_9(ptr, operatorCount, operators))
    fun Reset(operatorCount: UInt, operators: CValuesRef<*>?): Int = memScoped { Reset(operatorCount, operators?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x427c1113u, 0x435cu, 0x469cu, 0x86764d5dd072f813uL)
    }
}

interface IDMLOperatorInitializerImpl : IDMLDispatchableImpl {
    fun Reset(operatorCount: UInt, operators: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x427c1113u, 0x435cu, 0x469cu, 0x86764d5dd072f813uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x427c1113u, 0x435cu, 0x469cu, 0x86764d5dd072f813uL), guidOf(0xdcb821a8u, 0x1039u, 0x441eu, 0x9f1cb1759c2f3cecuL), guidOf(0xb1ab0825u, 0x4542u, 0x4a4bu, 0x86176dde6e8f6201uL), guidOf(0x27e83142u, 0x8165u, 0x49e3u, 0x974e2fd66e4cb69duL), guidOf(0xc8263aacu, 0x9e0cu, 0x4a2du, 0x9b8e007521a3317cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDMLOperatorInitializerImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDMLOperatorInitializerImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLOperatorInitializerImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDMLOperatorInitializerImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLOperatorInitializerImpl).GetDevice(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDMLOperatorInitializerImpl).Reset(a0, a1) } },
            ))
        }
    }
}

open class IDMLPageable(ptr: COpaquePointer) : IDMLDeviceChild(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1ab0825u, 0x4542u, 0x4a4bu, 0x86176dde6e8f6201uL)
    }
}

interface IDMLPageableImpl : IDMLDeviceChildImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1ab0825u, 0x4542u, 0x4a4bu, 0x86176dde6e8f6201uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb1ab0825u, 0x4542u, 0x4a4bu, 0x86176dde6e8f6201uL), guidOf(0x27e83142u, 0x8165u, 0x49e3u, 0x974e2fd66e4cb69duL), guidOf(0xc8263aacu, 0x9e0cu, 0x4a2du, 0x9b8e007521a3317cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDMLPageableImpl).GetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDMLPageableImpl).SetPrivateData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLPageableImpl).SetPrivateDataInterface(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDMLPageableImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDMLPageableImpl).GetDevice(a0, a1) } },
            ))
        }
    }
}

