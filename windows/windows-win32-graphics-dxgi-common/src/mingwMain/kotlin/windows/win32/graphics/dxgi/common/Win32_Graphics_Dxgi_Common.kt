@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.dxgi.common

import kotlinx.cinterop.*
import windows.runtime.*

const val _FACDXGI: UInt = 0x87au

const val DXGI_CPU_ACCESS_NONE: UInt = 0x0u

const val DXGI_CPU_ACCESS_DYNAMIC: UInt = 0x1u

const val DXGI_CPU_ACCESS_READ_WRITE: UInt = 0x2u

const val DXGI_CPU_ACCESS_SCRATCH: UInt = 0x3u

const val DXGI_CPU_ACCESS_FIELD: UInt = 0xfu

const val DXGI_FORMAT_DEFINED: UInt = 0x1u

const val DXGI_STANDARD_MULTISAMPLE_QUALITY_PATTERN: UInt = 0xffffffffu

const val DXGI_CENTER_MULTISAMPLE_QUALITY_PATTERN: UInt = 0xfffffffeu

typealias DXGI_ALPHA_MODE = Int

const val DXGI_ALPHA_MODE_UNSPECIFIED: Int = 0

const val DXGI_ALPHA_MODE_PREMULTIPLIED: Int = 1

const val DXGI_ALPHA_MODE_STRAIGHT: Int = 2

const val DXGI_ALPHA_MODE_IGNORE: Int = 3

typealias DXGI_COLOR_SPACE_TYPE = Int

const val DXGI_COLOR_SPACE_RGB_FULL_G22_NONE_P709: Int = 0

const val DXGI_COLOR_SPACE_RGB_FULL_G10_NONE_P709: Int = 1

const val DXGI_COLOR_SPACE_RGB_STUDIO_G22_NONE_P709: Int = 2

const val DXGI_COLOR_SPACE_RGB_STUDIO_G22_NONE_P2020: Int = 3

const val DXGI_COLOR_SPACE_RESERVED: Int = 4

const val DXGI_COLOR_SPACE_YCBCR_FULL_G22_NONE_P709_X601: Int = 5

const val DXGI_COLOR_SPACE_YCBCR_STUDIO_G22_LEFT_P601: Int = 6

const val DXGI_COLOR_SPACE_YCBCR_FULL_G22_LEFT_P601: Int = 7

const val DXGI_COLOR_SPACE_YCBCR_STUDIO_G22_LEFT_P709: Int = 8

const val DXGI_COLOR_SPACE_YCBCR_FULL_G22_LEFT_P709: Int = 9

const val DXGI_COLOR_SPACE_YCBCR_STUDIO_G22_LEFT_P2020: Int = 10

const val DXGI_COLOR_SPACE_YCBCR_FULL_G22_LEFT_P2020: Int = 11

const val DXGI_COLOR_SPACE_RGB_FULL_G2084_NONE_P2020: Int = 12

const val DXGI_COLOR_SPACE_YCBCR_STUDIO_G2084_LEFT_P2020: Int = 13

const val DXGI_COLOR_SPACE_RGB_STUDIO_G2084_NONE_P2020: Int = 14

const val DXGI_COLOR_SPACE_YCBCR_STUDIO_G22_TOPLEFT_P2020: Int = 15

const val DXGI_COLOR_SPACE_YCBCR_STUDIO_G2084_TOPLEFT_P2020: Int = 16

const val DXGI_COLOR_SPACE_RGB_FULL_G22_NONE_P2020: Int = 17

const val DXGI_COLOR_SPACE_YCBCR_STUDIO_GHLG_TOPLEFT_P2020: Int = 18

const val DXGI_COLOR_SPACE_YCBCR_FULL_GHLG_TOPLEFT_P2020: Int = 19

const val DXGI_COLOR_SPACE_RGB_STUDIO_G24_NONE_P709: Int = 20

const val DXGI_COLOR_SPACE_RGB_STUDIO_G24_NONE_P2020: Int = 21

const val DXGI_COLOR_SPACE_YCBCR_STUDIO_G24_LEFT_P709: Int = 22

const val DXGI_COLOR_SPACE_YCBCR_STUDIO_G24_LEFT_P2020: Int = 23

const val DXGI_COLOR_SPACE_YCBCR_STUDIO_G24_TOPLEFT_P2020: Int = 24

const val DXGI_COLOR_SPACE_RGB_FULL_G10_NONE_P2020: Int = 25

const val DXGI_COLOR_SPACE_CUSTOM: Int = -1

typealias DXGI_FORMAT = Int

const val DXGI_FORMAT_UNKNOWN: Int = 0

const val DXGI_FORMAT_R32G32B32A32_TYPELESS: Int = 1

const val DXGI_FORMAT_R32G32B32A32_FLOAT: Int = 2

const val DXGI_FORMAT_R32G32B32A32_UINT: Int = 3

const val DXGI_FORMAT_R32G32B32A32_SINT: Int = 4

const val DXGI_FORMAT_R32G32B32_TYPELESS: Int = 5

const val DXGI_FORMAT_R32G32B32_FLOAT: Int = 6

const val DXGI_FORMAT_R32G32B32_UINT: Int = 7

const val DXGI_FORMAT_R32G32B32_SINT: Int = 8

const val DXGI_FORMAT_R16G16B16A16_TYPELESS: Int = 9

const val DXGI_FORMAT_R16G16B16A16_FLOAT: Int = 10

const val DXGI_FORMAT_R16G16B16A16_UNORM: Int = 11

const val DXGI_FORMAT_R16G16B16A16_UINT: Int = 12

const val DXGI_FORMAT_R16G16B16A16_SNORM: Int = 13

const val DXGI_FORMAT_R16G16B16A16_SINT: Int = 14

const val DXGI_FORMAT_R32G32_TYPELESS: Int = 15

const val DXGI_FORMAT_R32G32_FLOAT: Int = 16

const val DXGI_FORMAT_R32G32_UINT: Int = 17

const val DXGI_FORMAT_R32G32_SINT: Int = 18

const val DXGI_FORMAT_R32G8X24_TYPELESS: Int = 19

const val DXGI_FORMAT_D32_FLOAT_S8X24_UINT: Int = 20

const val DXGI_FORMAT_R32_FLOAT_X8X24_TYPELESS: Int = 21

const val DXGI_FORMAT_X32_TYPELESS_G8X24_UINT: Int = 22

const val DXGI_FORMAT_R10G10B10A2_TYPELESS: Int = 23

const val DXGI_FORMAT_R10G10B10A2_UNORM: Int = 24

const val DXGI_FORMAT_R10G10B10A2_UINT: Int = 25

const val DXGI_FORMAT_R11G11B10_FLOAT: Int = 26

const val DXGI_FORMAT_R8G8B8A8_TYPELESS: Int = 27

const val DXGI_FORMAT_R8G8B8A8_UNORM: Int = 28

const val DXGI_FORMAT_R8G8B8A8_UNORM_SRGB: Int = 29

const val DXGI_FORMAT_R8G8B8A8_UINT: Int = 30

const val DXGI_FORMAT_R8G8B8A8_SNORM: Int = 31

const val DXGI_FORMAT_R8G8B8A8_SINT: Int = 32

const val DXGI_FORMAT_R16G16_TYPELESS: Int = 33

const val DXGI_FORMAT_R16G16_FLOAT: Int = 34

const val DXGI_FORMAT_R16G16_UNORM: Int = 35

const val DXGI_FORMAT_R16G16_UINT: Int = 36

const val DXGI_FORMAT_R16G16_SNORM: Int = 37

const val DXGI_FORMAT_R16G16_SINT: Int = 38

const val DXGI_FORMAT_R32_TYPELESS: Int = 39

const val DXGI_FORMAT_D32_FLOAT: Int = 40

const val DXGI_FORMAT_R32_FLOAT: Int = 41

const val DXGI_FORMAT_R32_UINT: Int = 42

const val DXGI_FORMAT_R32_SINT: Int = 43

const val DXGI_FORMAT_R24G8_TYPELESS: Int = 44

const val DXGI_FORMAT_D24_UNORM_S8_UINT: Int = 45

const val DXGI_FORMAT_R24_UNORM_X8_TYPELESS: Int = 46

const val DXGI_FORMAT_X24_TYPELESS_G8_UINT: Int = 47

const val DXGI_FORMAT_R8G8_TYPELESS: Int = 48

const val DXGI_FORMAT_R8G8_UNORM: Int = 49

const val DXGI_FORMAT_R8G8_UINT: Int = 50

const val DXGI_FORMAT_R8G8_SNORM: Int = 51

const val DXGI_FORMAT_R8G8_SINT: Int = 52

const val DXGI_FORMAT_R16_TYPELESS: Int = 53

const val DXGI_FORMAT_R16_FLOAT: Int = 54

const val DXGI_FORMAT_D16_UNORM: Int = 55

const val DXGI_FORMAT_R16_UNORM: Int = 56

const val DXGI_FORMAT_R16_UINT: Int = 57

const val DXGI_FORMAT_R16_SNORM: Int = 58

const val DXGI_FORMAT_R16_SINT: Int = 59

const val DXGI_FORMAT_R8_TYPELESS: Int = 60

const val DXGI_FORMAT_R8_UNORM: Int = 61

const val DXGI_FORMAT_R8_UINT: Int = 62

const val DXGI_FORMAT_R8_SNORM: Int = 63

const val DXGI_FORMAT_R8_SINT: Int = 64

const val DXGI_FORMAT_A8_UNORM: Int = 65

const val DXGI_FORMAT_R1_UNORM: Int = 66

const val DXGI_FORMAT_R9G9B9E5_SHAREDEXP: Int = 67

const val DXGI_FORMAT_R8G8_B8G8_UNORM: Int = 68

const val DXGI_FORMAT_G8R8_G8B8_UNORM: Int = 69

const val DXGI_FORMAT_BC1_TYPELESS: Int = 70

const val DXGI_FORMAT_BC1_UNORM: Int = 71

const val DXGI_FORMAT_BC1_UNORM_SRGB: Int = 72

const val DXGI_FORMAT_BC2_TYPELESS: Int = 73

const val DXGI_FORMAT_BC2_UNORM: Int = 74

const val DXGI_FORMAT_BC2_UNORM_SRGB: Int = 75

const val DXGI_FORMAT_BC3_TYPELESS: Int = 76

const val DXGI_FORMAT_BC3_UNORM: Int = 77

const val DXGI_FORMAT_BC3_UNORM_SRGB: Int = 78

const val DXGI_FORMAT_BC4_TYPELESS: Int = 79

const val DXGI_FORMAT_BC4_UNORM: Int = 80

const val DXGI_FORMAT_BC4_SNORM: Int = 81

const val DXGI_FORMAT_BC5_TYPELESS: Int = 82

const val DXGI_FORMAT_BC5_UNORM: Int = 83

const val DXGI_FORMAT_BC5_SNORM: Int = 84

const val DXGI_FORMAT_B5G6R5_UNORM: Int = 85

const val DXGI_FORMAT_B5G5R5A1_UNORM: Int = 86

const val DXGI_FORMAT_B8G8R8A8_UNORM: Int = 87

const val DXGI_FORMAT_B8G8R8X8_UNORM: Int = 88

const val DXGI_FORMAT_R10G10B10_XR_BIAS_A2_UNORM: Int = 89

const val DXGI_FORMAT_B8G8R8A8_TYPELESS: Int = 90

const val DXGI_FORMAT_B8G8R8A8_UNORM_SRGB: Int = 91

const val DXGI_FORMAT_B8G8R8X8_TYPELESS: Int = 92

const val DXGI_FORMAT_B8G8R8X8_UNORM_SRGB: Int = 93

const val DXGI_FORMAT_BC6H_TYPELESS: Int = 94

const val DXGI_FORMAT_BC6H_UF16: Int = 95

const val DXGI_FORMAT_BC6H_SF16: Int = 96

const val DXGI_FORMAT_BC7_TYPELESS: Int = 97

const val DXGI_FORMAT_BC7_UNORM: Int = 98

const val DXGI_FORMAT_BC7_UNORM_SRGB: Int = 99

const val DXGI_FORMAT_AYUV: Int = 100

const val DXGI_FORMAT_Y410: Int = 101

const val DXGI_FORMAT_Y416: Int = 102

const val DXGI_FORMAT_NV12: Int = 103

const val DXGI_FORMAT_P010: Int = 104

const val DXGI_FORMAT_P016: Int = 105

const val DXGI_FORMAT_420_OPAQUE: Int = 106

const val DXGI_FORMAT_YUY2: Int = 107

const val DXGI_FORMAT_Y210: Int = 108

const val DXGI_FORMAT_Y216: Int = 109

const val DXGI_FORMAT_NV11: Int = 110

const val DXGI_FORMAT_AI44: Int = 111

const val DXGI_FORMAT_IA44: Int = 112

const val DXGI_FORMAT_P8: Int = 113

const val DXGI_FORMAT_A8P8: Int = 114

const val DXGI_FORMAT_B4G4R4A4_UNORM: Int = 115

const val DXGI_FORMAT_P208: Int = 130

const val DXGI_FORMAT_V208: Int = 131

const val DXGI_FORMAT_V408: Int = 132

const val DXGI_FORMAT_SAMPLER_FEEDBACK_MIN_MIP_OPAQUE: Int = 189

const val DXGI_FORMAT_SAMPLER_FEEDBACK_MIP_REGION_USED_OPAQUE: Int = 190

const val DXGI_FORMAT_A4B4G4R4_UNORM: Int = 191

class DXGI_GAMMA_CONTROL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12324, 4)

    val Scale: DXGI_RGB get() = memberAt(0L)
    val Offset: DXGI_RGB get() = memberAt(12L)
    val GammaCurve: CPointer<DXGI_RGB> get() = arrayMemberAt(24L)
}

class DXGI_GAMMA_CONTROL_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4116, 4)

    var ScaleAndOffsetSupported: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var MaxConvertedValue: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var MinConvertedValue: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var NumGammaControlPoints: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val ControlPointPositions: CPointer<FloatVar> get() = arrayMemberAt(16L)
}

class DXGI_JPEG_AC_HUFFMAN_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(178, 1)

    val CodeCounts: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val CodeValues: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class DXGI_JPEG_DC_HUFFMAN_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    val CodeCounts: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val CodeValues: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class DXGI_JPEG_QUANTIZATION_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 1)

    val Elements: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class DXGI_MODE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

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
    val RefreshRate: DXGI_RATIONAL get() = memberAt(8L)
    var Format: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var ScanlineOrdering: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var Scaling: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

typealias DXGI_MODE_ROTATION = Int

const val DXGI_MODE_ROTATION_UNSPECIFIED: Int = 0

const val DXGI_MODE_ROTATION_IDENTITY: Int = 1

const val DXGI_MODE_ROTATION_ROTATE90: Int = 2

const val DXGI_MODE_ROTATION_ROTATE180: Int = 3

const val DXGI_MODE_ROTATION_ROTATE270: Int = 4

typealias DXGI_MODE_SCALING = Int

const val DXGI_MODE_SCALING_UNSPECIFIED: Int = 0

const val DXGI_MODE_SCALING_CENTERED: Int = 1

const val DXGI_MODE_SCALING_STRETCHED: Int = 2

typealias DXGI_MODE_SCANLINE_ORDER = Int

const val DXGI_MODE_SCANLINE_ORDER_UNSPECIFIED: Int = 0

const val DXGI_MODE_SCANLINE_ORDER_PROGRESSIVE: Int = 1

const val DXGI_MODE_SCANLINE_ORDER_UPPER_FIELD_FIRST: Int = 2

const val DXGI_MODE_SCANLINE_ORDER_LOWER_FIELD_FIRST: Int = 3

class DXGI_RATIONAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Numerator: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Denominator: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DXGI_RGB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Red: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var Green: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var Blue: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

class DXGI_SAMPLE_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Quality: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

