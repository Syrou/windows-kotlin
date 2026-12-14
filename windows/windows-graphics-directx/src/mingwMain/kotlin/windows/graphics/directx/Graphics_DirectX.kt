@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.graphics.directx

import kotlinx.cinterop.*
import windows.runtime.*

object DirectXAlphaMode {
    const val Unspecified: Int = 0
    const val Premultiplied: Int = 1
    const val Straight: Int = 2
    const val Ignore: Int = 3
}

object DirectXColorSpace {
    const val RgbFullG22NoneP709: Int = 0
    const val RgbFullG10NoneP709: Int = 1
    const val RgbStudioG22NoneP709: Int = 2
    const val RgbStudioG22NoneP2020: Int = 3
    const val Reserved: Int = 4
    const val YccFullG22NoneP709X601: Int = 5
    const val YccStudioG22LeftP601: Int = 6
    const val YccFullG22LeftP601: Int = 7
    const val YccStudioG22LeftP709: Int = 8
    const val YccFullG22LeftP709: Int = 9
    const val YccStudioG22LeftP2020: Int = 10
    const val YccFullG22LeftP2020: Int = 11
    const val RgbFullG2084NoneP2020: Int = 12
    const val YccStudioG2084LeftP2020: Int = 13
    const val RgbStudioG2084NoneP2020: Int = 14
    const val YccStudioG22TopLeftP2020: Int = 15
    const val YccStudioG2084TopLeftP2020: Int = 16
    const val RgbFullG22NoneP2020: Int = 17
    const val YccStudioGHlgTopLeftP2020: Int = 18
    const val YccFullGHlgTopLeftP2020: Int = 19
    const val RgbStudioG24NoneP709: Int = 20
    const val RgbStudioG24NoneP2020: Int = 21
    const val YccStudioG24LeftP709: Int = 22
    const val YccStudioG24LeftP2020: Int = 23
    const val YccStudioG24TopLeftP2020: Int = 24
}

object DirectXPixelFormat {
    const val Unknown: Int = 0
    const val R32G32B32A32Typeless: Int = 1
    const val R32G32B32A32Float: Int = 2
    const val R32G32B32A32UInt: Int = 3
    const val R32G32B32A32Int: Int = 4
    const val R32G32B32Typeless: Int = 5
    const val R32G32B32Float: Int = 6
    const val R32G32B32UInt: Int = 7
    const val R32G32B32Int: Int = 8
    const val R16G16B16A16Typeless: Int = 9
    const val R16G16B16A16Float: Int = 10
    const val R16G16B16A16UIntNormalized: Int = 11
    const val R16G16B16A16UInt: Int = 12
    const val R16G16B16A16IntNormalized: Int = 13
    const val R16G16B16A16Int: Int = 14
    const val R32G32Typeless: Int = 15
    const val R32G32Float: Int = 16
    const val R32G32UInt: Int = 17
    const val R32G32Int: Int = 18
    const val R32G8X24Typeless: Int = 19
    const val D32FloatS8X24UInt: Int = 20
    const val R32FloatX8X24Typeless: Int = 21
    const val X32TypelessG8X24UInt: Int = 22
    const val R10G10B10A2Typeless: Int = 23
    const val R10G10B10A2UIntNormalized: Int = 24
    const val R10G10B10A2UInt: Int = 25
    const val R11G11B10Float: Int = 26
    const val R8G8B8A8Typeless: Int = 27
    const val R8G8B8A8UIntNormalized: Int = 28
    const val R8G8B8A8UIntNormalizedSrgb: Int = 29
    const val R8G8B8A8UInt: Int = 30
    const val R8G8B8A8IntNormalized: Int = 31
    const val R8G8B8A8Int: Int = 32
    const val R16G16Typeless: Int = 33
    const val R16G16Float: Int = 34
    const val R16G16UIntNormalized: Int = 35
    const val R16G16UInt: Int = 36
    const val R16G16IntNormalized: Int = 37
    const val R16G16Int: Int = 38
    const val R32Typeless: Int = 39
    const val D32Float: Int = 40
    const val R32Float: Int = 41
    const val R32UInt: Int = 42
    const val R32Int: Int = 43
    const val R24G8Typeless: Int = 44
    const val D24UIntNormalizedS8UInt: Int = 45
    const val R24UIntNormalizedX8Typeless: Int = 46
    const val X24TypelessG8UInt: Int = 47
    const val R8G8Typeless: Int = 48
    const val R8G8UIntNormalized: Int = 49
    const val R8G8UInt: Int = 50
    const val R8G8IntNormalized: Int = 51
    const val R8G8Int: Int = 52
    const val R16Typeless: Int = 53
    const val R16Float: Int = 54
    const val D16UIntNormalized: Int = 55
    const val R16UIntNormalized: Int = 56
    const val R16UInt: Int = 57
    const val R16IntNormalized: Int = 58
    const val R16Int: Int = 59
    const val R8Typeless: Int = 60
    const val R8UIntNormalized: Int = 61
    const val R8UInt: Int = 62
    const val R8IntNormalized: Int = 63
    const val R8Int: Int = 64
    const val A8UIntNormalized: Int = 65
    const val R1UIntNormalized: Int = 66
    const val R9G9B9E5SharedExponent: Int = 67
    const val R8G8B8G8UIntNormalized: Int = 68
    const val G8R8G8B8UIntNormalized: Int = 69
    const val BC1Typeless: Int = 70
    const val BC1UIntNormalized: Int = 71
    const val BC1UIntNormalizedSrgb: Int = 72
    const val BC2Typeless: Int = 73
    const val BC2UIntNormalized: Int = 74
    const val BC2UIntNormalizedSrgb: Int = 75
    const val BC3Typeless: Int = 76
    const val BC3UIntNormalized: Int = 77
    const val BC3UIntNormalizedSrgb: Int = 78
    const val BC4Typeless: Int = 79
    const val BC4UIntNormalized: Int = 80
    const val BC4IntNormalized: Int = 81
    const val BC5Typeless: Int = 82
    const val BC5UIntNormalized: Int = 83
    const val BC5IntNormalized: Int = 84
    const val B5G6R5UIntNormalized: Int = 85
    const val B5G5R5A1UIntNormalized: Int = 86
    const val B8G8R8A8UIntNormalized: Int = 87
    const val B8G8R8X8UIntNormalized: Int = 88
    const val R10G10B10XRBiasA2UIntNormalized: Int = 89
    const val B8G8R8A8Typeless: Int = 90
    const val B8G8R8A8UIntNormalizedSrgb: Int = 91
    const val B8G8R8X8Typeless: Int = 92
    const val B8G8R8X8UIntNormalizedSrgb: Int = 93
    const val BC6HTypeless: Int = 94
    const val BC6H16UnsignedFloat: Int = 95
    const val BC6H16Float: Int = 96
    const val BC7Typeless: Int = 97
    const val BC7UIntNormalized: Int = 98
    const val BC7UIntNormalizedSrgb: Int = 99
    const val Ayuv: Int = 100
    const val Y410: Int = 101
    const val Y416: Int = 102
    const val NV12: Int = 103
    const val P010: Int = 104
    const val P016: Int = 105
    const val Opaque420: Int = 106
    const val Yuy2: Int = 107
    const val Y210: Int = 108
    const val Y216: Int = 109
    const val NV11: Int = 110
    const val AI44: Int = 111
    const val IA44: Int = 112
    const val P8: Int = 113
    const val A8P8: Int = 114
    const val B4G4R4A4UIntNormalized: Int = 115
    const val P208: Int = 130
    const val V208: Int = 131
    const val V408: Int = 132
    const val SamplerFeedbackMinMipOpaque: Int = 189
    const val SamplerFeedbackMipRegionUsedOpaque: Int = 190
    const val A4B4G4R4: Int = 191
}

object DirectXPrimitiveTopology {
    const val Undefined: Int = 0
    const val PointList: Int = 1
    const val LineList: Int = 2
    const val LineStrip: Int = 3
    const val TriangleList: Int = 4
    const val TriangleStrip: Int = 5
}

