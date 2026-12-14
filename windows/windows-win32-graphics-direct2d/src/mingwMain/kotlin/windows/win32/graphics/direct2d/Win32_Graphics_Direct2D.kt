@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.direct2d

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(12)

const val D2D1_DEFAULT_FLATTENING_TOLERANCE: Float = 0.25f

val CLSID_D2D12DAffineTransform: CValue<GUID> get() = guidOf(0x6aa97485u, 0x6354u, 0x4cfcu, 0x908ce4a74f62c96cuL)

val CLSID_D2D13DPerspectiveTransform: CValue<GUID> get() = guidOf(0xc2844d0bu, 0x3d86u, 0x46e7u, 0x85ba526c9240f3fbuL)

val CLSID_D2D13DTransform: CValue<GUID> get() = guidOf(0xe8467b04u, 0xec61u, 0x4b8au, 0xb5ded4d73debea5auL)

val CLSID_D2D1ArithmeticComposite: CValue<GUID> get() = guidOf(0xfc151437u, 0x49au, 0x4784u, 0xa24af1c4daf20987uL)

val CLSID_D2D1Atlas: CValue<GUID> get() = guidOf(0x913e2be4u, 0xfdcfu, 0x4fe2u, 0xa5f02454f14ff408uL)

val CLSID_D2D1BitmapSource: CValue<GUID> get() = guidOf(0x5fb6c24du, 0xc6ddu, 0x4231u, 0x940450f4d5c3252duL)

val CLSID_D2D1Blend: CValue<GUID> get() = guidOf(0x81c5b77bu, 0x13f8u, 0x4cddu, 0xad20c890547ac65duL)

val CLSID_D2D1Border: CValue<GUID> get() = guidOf(0x2a2d49c0u, 0x4acfu, 0x43c7u, 0x8c6a7c4a27874d27uL)

val CLSID_D2D1Brightness: CValue<GUID> get() = guidOf(0x8cea8d1eu, 0x77b0u, 0x4986u, 0xb3b92f0c0eae7887uL)

val CLSID_D2D1ColorManagement: CValue<GUID> get() = guidOf(0x1a28524cu, 0xfdd6u, 0x4aa4u, 0xae8f837eb8267b37uL)

val CLSID_D2D1ColorMatrix: CValue<GUID> get() = guidOf(0x921f03d6u, 0x641cu, 0x47dfu, 0x852db4bb6153ae11uL)

val CLSID_D2D1Composite: CValue<GUID> get() = guidOf(0x48fc9f51u, 0xf6acu, 0x48f1u, 0x8b583b28ac46f76duL)

val CLSID_D2D1ConvolveMatrix: CValue<GUID> get() = guidOf(0x407f8c08u, 0x5533u, 0x4331u, 0xa34123cc3877843euL)

val CLSID_D2D1Crop: CValue<GUID> get() = guidOf(0xe23f7110u, 0xe9au, 0x4324u, 0xaf476a2c0c46f35buL)

val CLSID_D2D1DirectionalBlur: CValue<GUID> get() = guidOf(0x174319a6u, 0x58e9u, 0x49b2u, 0xbb63caf2c811a3dbuL)

val CLSID_D2D1DiscreteTransfer: CValue<GUID> get() = guidOf(0x90866fcdu, 0x488eu, 0x454bu, 0xaf06e5041b66c36cuL)

val CLSID_D2D1DisplacementMap: CValue<GUID> get() = guidOf(0xedc48364u, 0x417u, 0x4111u, 0x945043845fa9f890uL)

val CLSID_D2D1DistantDiffuse: CValue<GUID> get() = guidOf(0x3e7efd62u, 0xa32du, 0x46d4u, 0xa83c5278889ac954uL)

val CLSID_D2D1DistantSpecular: CValue<GUID> get() = guidOf(0x428c1ee5u, 0x77b8u, 0x4450u, 0x8ab572219c21abdauL)

val CLSID_D2D1DpiCompensation: CValue<GUID> get() = guidOf(0x6c26c5c7u, 0x34e0u, 0x46fcu, 0x9cfde5823706e228uL)

val CLSID_D2D1Flood: CValue<GUID> get() = guidOf(0x61c23c20u, 0xae69u, 0x4d8eu, 0x94cf50078df638f2uL)

val CLSID_D2D1GammaTransfer: CValue<GUID> get() = guidOf(0x409444c4u, 0xc419u, 0x41a0u, 0xb0c18cd0c0a18e42uL)

val CLSID_D2D1GaussianBlur: CValue<GUID> get() = guidOf(0x1feb6d69u, 0x2fe6u, 0x4ac9u, 0x8c581d7f93e7a6a5uL)

val CLSID_D2D1Scale: CValue<GUID> get() = guidOf(0x9daf9369u, 0x3846u, 0x4d0eu, 0xa44e0c607934a5d7uL)

val CLSID_D2D1Histogram: CValue<GUID> get() = guidOf(0x881db7d0u, 0xf7eeu, 0x4d4du, 0xa6d24697acc66ee8uL)

val CLSID_D2D1HueRotation: CValue<GUID> get() = guidOf(0xf4458ecu, 0x4b32u, 0x491bu, 0x9e85bd73f44d3eb6uL)

val CLSID_D2D1LinearTransfer: CValue<GUID> get() = guidOf(0xad47c8fdu, 0x63efu, 0x4accu, 0x9b5167979c036c06uL)

val CLSID_D2D1LuminanceToAlpha: CValue<GUID> get() = guidOf(0x41251ab7u, 0xbebu, 0x46f8u, 0x9da759e93fcce5deuL)

val CLSID_D2D1Morphology: CValue<GUID> get() = guidOf(0xeae6c40du, 0x626au, 0x4c2du, 0xbfcb391001abe202uL)

val CLSID_D2D1OpacityMetadata: CValue<GUID> get() = guidOf(0x6c53006au, 0x4450u, 0x4199u, 0xaa5bad1656fece5euL)

val CLSID_D2D1PointDiffuse: CValue<GUID> get() = guidOf(0xb9e303c3u, 0xc08cu, 0x4f91u, 0x8b7b38656bc48c20uL)

val CLSID_D2D1PointSpecular: CValue<GUID> get() = guidOf(0x9c3ca26u, 0x3ae2u, 0x4f09u, 0x9ebced3865d53f22uL)

val CLSID_D2D1Premultiply: CValue<GUID> get() = guidOf(0x6eab419u, 0xdeedu, 0x4018u, 0x80d23e1d471adeb2uL)

val CLSID_D2D1Saturation: CValue<GUID> get() = guidOf(0x5cb2d9cfu, 0x327du, 0x459fu, 0xa0ce40c0b2086bf7uL)

val CLSID_D2D1Shadow: CValue<GUID> get() = guidOf(0xc67ea361u, 0x1863u, 0x4e69u, 0x89db695d3e9a5b6buL)

val CLSID_D2D1SpotDiffuse: CValue<GUID> get() = guidOf(0x818a1105u, 0x7932u, 0x44f4u, 0xaa8608ae7b2f2c93uL)

val CLSID_D2D1SpotSpecular: CValue<GUID> get() = guidOf(0xedae421eu, 0x7654u, 0x4a37u, 0x9db871acc1beb3c1uL)

val CLSID_D2D1TableTransfer: CValue<GUID> get() = guidOf(0x5bf818c3u, 0x5e43u, 0x48cbu, 0xb631868396d6a1d4uL)

val CLSID_D2D1Tile: CValue<GUID> get() = guidOf(0xb0784138u, 0x3b76u, 0x4bc5u, 0xb13b0fa2ad02659fuL)

val CLSID_D2D1Turbulence: CValue<GUID> get() = guidOf(0xcf2bb6aeu, 0x889au, 0x4ad7u, 0xba29a2fd732c9fc9uL)

val CLSID_D2D1UnPremultiply: CValue<GUID> get() = guidOf(0xfb9ac489u, 0xad8du, 0x41edu, 0x9999bb6347d110f7uL)

val CLSID_D2D1YCbCr: CValue<GUID> get() = guidOf(0x99503cc1u, 0x66c7u, 0x45c9u, 0xa8758ad8a7914401uL)

val CLSID_D2D1Contrast: CValue<GUID> get() = guidOf(0xb648a78au, 0xed5u, 0x4f80u, 0xa94a8e825aca6b77uL)

val CLSID_D2D1RgbToHue: CValue<GUID> get() = guidOf(0x23f3e5ecu, 0x91e8u, 0x4d3du, 0xad0aafadc1004aa1uL)

val CLSID_D2D1HueToRgb: CValue<GUID> get() = guidOf(0x7b78a6bdu, 0x141u, 0x4defu, 0x8a526356ee0cbdd5uL)

val CLSID_D2D1ChromaKey: CValue<GUID> get() = guidOf(0x74c01f5bu, 0x2a0du, 0x408cu, 0x88e2c7a3c7197742uL)

val CLSID_D2D1Emboss: CValue<GUID> get() = guidOf(0xb1c5eb2bu, 0x348u, 0x43f0u, 0x81074957cacba2aeuL)

val CLSID_D2D1Exposure: CValue<GUID> get() = guidOf(0xb56c8cfau, 0xf634u, 0x41eeu, 0xbee0ffa617106004uL)

val CLSID_D2D1Grayscale: CValue<GUID> get() = guidOf(0x36dde0ebu, 0x3725u, 0x42e0u, 0x836d52fb20aee644uL)

val CLSID_D2D1Invert: CValue<GUID> get() = guidOf(0xe0c3784du, 0xcb39u, 0x4e84u, 0xb6fd6b72f0810263uL)

val CLSID_D2D1Posterize: CValue<GUID> get() = guidOf(0x2188945eu, 0x33a3u, 0x4366u, 0xb7bc086bd02d0884uL)

val CLSID_D2D1Sepia: CValue<GUID> get() = guidOf(0x3a1af410u, 0x5f1du, 0x4dbeu, 0x84df915da79b7153uL)

val CLSID_D2D1Sharpen: CValue<GUID> get() = guidOf(0xc9b887cbu, 0xc5ffu, 0x4dc5u, 0x9779273dcf417c7duL)

val CLSID_D2D1Straighten: CValue<GUID> get() = guidOf(0x4da47b12u, 0x79a3u, 0x4fb0u, 0x8237bbc3b2a4de08uL)

val CLSID_D2D1TemperatureTint: CValue<GUID> get() = guidOf(0x89176087u, 0x8af9u, 0x4a08u, 0xaeb1895f38db1766uL)

val CLSID_D2D1Vignette: CValue<GUID> get() = guidOf(0xc00c40beu, 0x5e67u, 0x4ca3u, 0x95b4f4b02c115135uL)

val CLSID_D2D1EdgeDetection: CValue<GUID> get() = guidOf(0xeff583cau, 0xcb07u, 0x4aa9u, 0xac5d2cc44c76460fuL)

val CLSID_D2D1HighlightsShadows: CValue<GUID> get() = guidOf(0xcadc8384u, 0x323fu, 0x4c7eu, 0xa3612e2b24df6ee4uL)

val CLSID_D2D1LookupTable3D: CValue<GUID> get() = guidOf(0x349e0edau, 0x88u, 0x4a79u, 0x9ca3c7e300202020uL)

val CLSID_D2D1Opacity: CValue<GUID> get() = guidOf(0x811d79a4u, 0xde28u, 0x4454u, 0x8094c64685f8bd4cuL)

val CLSID_D2D1AlphaMask: CValue<GUID> get() = guidOf(0xc80ecff0u, 0x3fd5u, 0x4f05u, 0x8328c5d1724b4f0auL)

val CLSID_D2D1CrossFade: CValue<GUID> get() = guidOf(0x12f575e8u, 0x4db1u, 0x485fu, 0x9a8403a07dd3829fuL)

val CLSID_D2D1Tint: CValue<GUID> get() = guidOf(0x36312b17u, 0xf7ddu, 0x4014u, 0x915dffca768cf211uL)

const val D2D1_SCENE_REFERRED_SDR_WHITE_LEVEL: Float = 80.0f

val CLSID_D2D1WhiteLevelAdjustment: CValue<GUID> get() = guidOf(0x44a1cadbu, 0x6cddu, 0x4818u, 0x8ff426c1cfe95bdbuL)

val CLSID_D2D1HdrToneMap: CValue<GUID> get() = guidOf(0x7b0b748du, 0x4610u, 0x4486u, 0xa90c999d9a2e2b11uL)

const val D2D1_APPEND_ALIGNED_ELEMENT: UInt = 0xffffffffu

const val FACILITY_D2D: UInt = 0x899u

fun D2D1CreateFactory(factoryType: Int, riid: CPointer<*>?, pFactoryOptions: CPointer<*>?, ppIFactory: CPointer<*>?): Int = proc(procs, 0, "d2d1.dll", "D2D1CreateFactory").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(factoryType, address(riid), address(pFactoryOptions), address(ppIFactory))

fun D2D1CreateFactory(factoryType: Int, riid: CValuesRef<*>?, pFactoryOptions: CValuesRef<*>?, ppIFactory: CValuesRef<*>?): Int = memScoped { D2D1CreateFactory(factoryType, riid?.getPointer(this), pFactoryOptions?.getPointer(this), ppIFactory?.getPointer(this)) }

fun D2D1MakeRotateMatrix(angle: Float, center: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, matrix: CPointer<*>?): Unit = memScoped { proc(procs, 1, "d2d1.dll", "D2D1MakeRotateMatrix").toCPointer<CFunction<(Float, Long, Long) -> Unit>>()!!(angle, byValue(center.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(matrix)) }

fun D2D1MakeRotateMatrix(angle: Float, center: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, matrix: CValuesRef<*>?): Unit = memScoped { D2D1MakeRotateMatrix(angle, center, matrix?.getPointer(this)) }

fun D2D1MakeSkewMatrix(angleX: Float, angleY: Float, center: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, matrix: CPointer<*>?): Unit = memScoped { proc(procs, 2, "d2d1.dll", "D2D1MakeSkewMatrix").toCPointer<CFunction<(Float, Float, Long, Long) -> Unit>>()!!(angleX, angleY, byValue(center.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(matrix)) }

fun D2D1MakeSkewMatrix(angleX: Float, angleY: Float, center: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, matrix: CValuesRef<*>?): Unit = memScoped { D2D1MakeSkewMatrix(angleX, angleY, center, matrix?.getPointer(this)) }

fun D2D1IsMatrixInvertible(matrix: CPointer<*>?): Int = proc(procs, 3, "d2d1.dll", "D2D1IsMatrixInvertible").toCPointer<CFunction<(Long) -> Int>>()!!(address(matrix))

fun D2D1IsMatrixInvertible(matrix: CValuesRef<*>?): Int = memScoped { D2D1IsMatrixInvertible(matrix?.getPointer(this)) }

fun D2D1InvertMatrix(matrix: CPointer<*>?): Int = proc(procs, 4, "d2d1.dll", "D2D1InvertMatrix").toCPointer<CFunction<(Long) -> Int>>()!!(address(matrix))

fun D2D1InvertMatrix(matrix: CValuesRef<*>?): Int = memScoped { D2D1InvertMatrix(matrix?.getPointer(this)) }

fun D2D1CreateDevice(dxgiDevice: CPointer<*>?, creationProperties: CPointer<*>?, d2dDevice: CPointer<*>?): Int = proc(procs, 5, "d2d1.dll", "D2D1CreateDevice").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(dxgiDevice), address(creationProperties), address(d2dDevice))

fun D2D1CreateDevice(dxgiDevice: CValuesRef<*>?, creationProperties: CValuesRef<*>?, d2dDevice: CValuesRef<*>?): Int = memScoped { D2D1CreateDevice(dxgiDevice?.getPointer(this), creationProperties?.getPointer(this), d2dDevice?.getPointer(this)) }

fun D2D1CreateDeviceContext(dxgiSurface: CPointer<*>?, creationProperties: CPointer<*>?, d2dDeviceContext: CPointer<*>?): Int = proc(procs, 6, "d2d1.dll", "D2D1CreateDeviceContext").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(dxgiSurface), address(creationProperties), address(d2dDeviceContext))

fun D2D1CreateDeviceContext(dxgiSurface: CValuesRef<*>?, creationProperties: CValuesRef<*>?, d2dDeviceContext: CValuesRef<*>?): Int = memScoped { D2D1CreateDeviceContext(dxgiSurface?.getPointer(this), creationProperties?.getPointer(this), d2dDeviceContext?.getPointer(this)) }

fun D2D1SinCos(angle: Float, s: CPointer<*>?, c: CPointer<*>?): Unit = proc(procs, 7, "d2d1.dll", "D2D1SinCos").toCPointer<CFunction<(Float, Long, Long) -> Unit>>()!!(angle, address(s), address(c))

fun D2D1SinCos(angle: Float, s: CValuesRef<*>?, c: CValuesRef<*>?): Unit = memScoped { D2D1SinCos(angle, s?.getPointer(this), c?.getPointer(this)) }

fun D2D1Tan(angle: Float): Float = proc(procs, 8, "d2d1.dll", "D2D1Tan").toCPointer<CFunction<(Float) -> Float>>()!!(angle)

fun D2D1Vec3Length(x: Float, y: Float, z: Float): Float = proc(procs, 9, "d2d1.dll", "D2D1Vec3Length").toCPointer<CFunction<(Float, Float, Float) -> Float>>()!!(x, y, z)

fun D2D1ComputeMaximumScaleFactor(matrix: CPointer<*>?): Float = proc(procs, 10, "d2d1.dll", "D2D1ComputeMaximumScaleFactor").toCPointer<CFunction<(Long) -> Float>>()!!(address(matrix))

fun D2D1ComputeMaximumScaleFactor(matrix: CValuesRef<*>?): Float = memScoped { D2D1ComputeMaximumScaleFactor(matrix?.getPointer(this)) }

fun D2D1GetGradientMeshInteriorPointsFromCoonsPatch(pPoint0: CPointer<*>?, pPoint1: CPointer<*>?, pPoint2: CPointer<*>?, pPoint3: CPointer<*>?, pPoint4: CPointer<*>?, pPoint5: CPointer<*>?, pPoint6: CPointer<*>?, pPoint7: CPointer<*>?, pPoint8: CPointer<*>?, pPoint9: CPointer<*>?, pPoint10: CPointer<*>?, pPoint11: CPointer<*>?, pTensorPoint11: CPointer<*>?, pTensorPoint12: CPointer<*>?, pTensorPoint21: CPointer<*>?, pTensorPoint22: CPointer<*>?): Unit = proc(procs, 11, "d2d1.dll", "D2D1GetGradientMeshInteriorPointsFromCoonsPatch").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Unit>>()!!(address(pPoint0), address(pPoint1), address(pPoint2), address(pPoint3), address(pPoint4), address(pPoint5), address(pPoint6), address(pPoint7), address(pPoint8), address(pPoint9), address(pPoint10), address(pPoint11), address(pTensorPoint11), address(pTensorPoint12), address(pTensorPoint21), address(pTensorPoint22))

fun D2D1GetGradientMeshInteriorPointsFromCoonsPatch(pPoint0: CValuesRef<*>?, pPoint1: CValuesRef<*>?, pPoint2: CValuesRef<*>?, pPoint3: CValuesRef<*>?, pPoint4: CValuesRef<*>?, pPoint5: CValuesRef<*>?, pPoint6: CValuesRef<*>?, pPoint7: CValuesRef<*>?, pPoint8: CValuesRef<*>?, pPoint9: CValuesRef<*>?, pPoint10: CValuesRef<*>?, pPoint11: CValuesRef<*>?, pTensorPoint11: CValuesRef<*>?, pTensorPoint12: CValuesRef<*>?, pTensorPoint21: CValuesRef<*>?, pTensorPoint22: CValuesRef<*>?): Unit = memScoped { D2D1GetGradientMeshInteriorPointsFromCoonsPatch(pPoint0?.getPointer(this), pPoint1?.getPointer(this), pPoint2?.getPointer(this), pPoint3?.getPointer(this), pPoint4?.getPointer(this), pPoint5?.getPointer(this), pPoint6?.getPointer(this), pPoint7?.getPointer(this), pPoint8?.getPointer(this), pPoint9?.getPointer(this), pPoint10?.getPointer(this), pPoint11?.getPointer(this), pTensorPoint11?.getPointer(this), pTensorPoint12?.getPointer(this), pTensorPoint21?.getPointer(this), pTensorPoint22?.getPointer(this)) }

typealias D2D1_2DAFFINETRANSFORM_PROP = Int

const val D2D1_2DAFFINETRANSFORM_PROP_INTERPOLATION_MODE: Int = 0

const val D2D1_2DAFFINETRANSFORM_PROP_BORDER_MODE: Int = 1

const val D2D1_2DAFFINETRANSFORM_PROP_TRANSFORM_MATRIX: Int = 2

const val D2D1_2DAFFINETRANSFORM_PROP_SHARPNESS: Int = 3

typealias D2D1_3DPERSPECTIVETRANSFORM_INTERPOLATION_MODE = Int

const val D2D1_3DPERSPECTIVETRANSFORM_INTERPOLATION_MODE_NEAREST_NEIGHBOR: Int = 0

const val D2D1_3DPERSPECTIVETRANSFORM_INTERPOLATION_MODE_LINEAR: Int = 1

const val D2D1_3DPERSPECTIVETRANSFORM_INTERPOLATION_MODE_CUBIC: Int = 2

const val D2D1_3DPERSPECTIVETRANSFORM_INTERPOLATION_MODE_MULTI_SAMPLE_LINEAR: Int = 3

const val D2D1_3DPERSPECTIVETRANSFORM_INTERPOLATION_MODE_ANISOTROPIC: Int = 4

typealias D2D1_3DPERSPECTIVETRANSFORM_PROP = Int

const val D2D1_3DPERSPECTIVETRANSFORM_PROP_INTERPOLATION_MODE: Int = 0

const val D2D1_3DPERSPECTIVETRANSFORM_PROP_BORDER_MODE: Int = 1

const val D2D1_3DPERSPECTIVETRANSFORM_PROP_DEPTH: Int = 2

const val D2D1_3DPERSPECTIVETRANSFORM_PROP_PERSPECTIVE_ORIGIN: Int = 3

const val D2D1_3DPERSPECTIVETRANSFORM_PROP_LOCAL_OFFSET: Int = 4

const val D2D1_3DPERSPECTIVETRANSFORM_PROP_GLOBAL_OFFSET: Int = 5

const val D2D1_3DPERSPECTIVETRANSFORM_PROP_ROTATION_ORIGIN: Int = 6

const val D2D1_3DPERSPECTIVETRANSFORM_PROP_ROTATION: Int = 7

typealias D2D1_3DTRANSFORM_INTERPOLATION_MODE = Int

const val D2D1_3DTRANSFORM_INTERPOLATION_MODE_NEAREST_NEIGHBOR: Int = 0

const val D2D1_3DTRANSFORM_INTERPOLATION_MODE_LINEAR: Int = 1

const val D2D1_3DTRANSFORM_INTERPOLATION_MODE_CUBIC: Int = 2

const val D2D1_3DTRANSFORM_INTERPOLATION_MODE_MULTI_SAMPLE_LINEAR: Int = 3

const val D2D1_3DTRANSFORM_INTERPOLATION_MODE_ANISOTROPIC: Int = 4

typealias D2D1_3DTRANSFORM_PROP = Int

const val D2D1_3DTRANSFORM_PROP_INTERPOLATION_MODE: Int = 0

const val D2D1_3DTRANSFORM_PROP_BORDER_MODE: Int = 1

const val D2D1_3DTRANSFORM_PROP_TRANSFORM_MATRIX: Int = 2

typealias D2D1_ANTIALIAS_MODE = Int

const val D2D1_ANTIALIAS_MODE_PER_PRIMITIVE: Int = 0

const val D2D1_ANTIALIAS_MODE_ALIASED: Int = 1

class D2D1_ARC_SEGMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val point: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(0L)
    val size: windows.win32.graphics.direct2d.common.D2D_SIZE_F get() = memberAt(8L)
    var rotationAngle: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var sweepDirection: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var arcSize: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

typealias D2D1_ARC_SIZE = Int

const val D2D1_ARC_SIZE_SMALL: Int = 0

const val D2D1_ARC_SIZE_LARGE: Int = 1

typealias D2D1_ARITHMETICCOMPOSITE_PROP = Int

const val D2D1_ARITHMETICCOMPOSITE_PROP_COEFFICIENTS: Int = 0

const val D2D1_ARITHMETICCOMPOSITE_PROP_CLAMP_OUTPUT: Int = 1

typealias D2D1_ATLAS_PROP = Int

const val D2D1_ATLAS_PROP_INPUT_RECT: Int = 0

const val D2D1_ATLAS_PROP_INPUT_PADDING_RECT: Int = 1

typealias D2D1_BITMAPSOURCE_ALPHA_MODE = Int

const val D2D1_BITMAPSOURCE_ALPHA_MODE_PREMULTIPLIED: Int = 1

const val D2D1_BITMAPSOURCE_ALPHA_MODE_STRAIGHT: Int = 2

typealias D2D1_BITMAPSOURCE_INTERPOLATION_MODE = Int

const val D2D1_BITMAPSOURCE_INTERPOLATION_MODE_NEAREST_NEIGHBOR: Int = 0

const val D2D1_BITMAPSOURCE_INTERPOLATION_MODE_LINEAR: Int = 1

const val D2D1_BITMAPSOURCE_INTERPOLATION_MODE_CUBIC: Int = 2

const val D2D1_BITMAPSOURCE_INTERPOLATION_MODE_FANT: Int = 6

const val D2D1_BITMAPSOURCE_INTERPOLATION_MODE_MIPMAP_LINEAR: Int = 7

typealias D2D1_BITMAPSOURCE_ORIENTATION = Int

const val D2D1_BITMAPSOURCE_ORIENTATION_DEFAULT: Int = 1

const val D2D1_BITMAPSOURCE_ORIENTATION_FLIP_HORIZONTAL: Int = 2

const val D2D1_BITMAPSOURCE_ORIENTATION_ROTATE_CLOCKWISE180: Int = 3

const val D2D1_BITMAPSOURCE_ORIENTATION_ROTATE_CLOCKWISE180_FLIP_HORIZONTAL: Int = 4

const val D2D1_BITMAPSOURCE_ORIENTATION_ROTATE_CLOCKWISE270_FLIP_HORIZONTAL: Int = 5

const val D2D1_BITMAPSOURCE_ORIENTATION_ROTATE_CLOCKWISE90: Int = 6

const val D2D1_BITMAPSOURCE_ORIENTATION_ROTATE_CLOCKWISE90_FLIP_HORIZONTAL: Int = 7

const val D2D1_BITMAPSOURCE_ORIENTATION_ROTATE_CLOCKWISE270: Int = 8

typealias D2D1_BITMAPSOURCE_PROP = Int

const val D2D1_BITMAPSOURCE_PROP_WIC_BITMAP_SOURCE: Int = 0

const val D2D1_BITMAPSOURCE_PROP_SCALE: Int = 1

const val D2D1_BITMAPSOURCE_PROP_INTERPOLATION_MODE: Int = 2

const val D2D1_BITMAPSOURCE_PROP_ENABLE_DPI_CORRECTION: Int = 3

const val D2D1_BITMAPSOURCE_PROP_ALPHA_MODE: Int = 4

const val D2D1_BITMAPSOURCE_PROP_ORIENTATION: Int = 5

class D2D1_BITMAP_BRUSH_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var extendModeX: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var extendModeY: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var interpolationMode: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class D2D1_BITMAP_BRUSH_PROPERTIES1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var extendModeX: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var extendModeY: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var interpolationMode: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias D2D1_BITMAP_INTERPOLATION_MODE = Int

const val D2D1_BITMAP_INTERPOLATION_MODE_NEAREST_NEIGHBOR: Int = 0

const val D2D1_BITMAP_INTERPOLATION_MODE_LINEAR: Int = 1

typealias D2D1_BITMAP_OPTIONS = Int

const val D2D1_BITMAP_OPTIONS_NONE: Int = 0

const val D2D1_BITMAP_OPTIONS_TARGET: Int = 1

const val D2D1_BITMAP_OPTIONS_CANNOT_DRAW: Int = 2

const val D2D1_BITMAP_OPTIONS_CPU_READ: Int = 4

const val D2D1_BITMAP_OPTIONS_GDI_COMPATIBLE: Int = 8

class D2D1_BITMAP_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val pixelFormat: windows.win32.graphics.direct2d.common.D2D1_PIXEL_FORMAT get() = memberAt(0L)
    var dpiX: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var dpiY: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

class D2D1_BITMAP_PROPERTIES1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val pixelFormat: windows.win32.graphics.direct2d.common.D2D1_PIXEL_FORMAT get() = memberAt(0L)
    var dpiX: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var dpiY: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var bitmapOptions: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var colorContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias D2D1_BLEND = Int

const val D2D1_BLEND_ZERO: Int = 1

const val D2D1_BLEND_ONE: Int = 2

const val D2D1_BLEND_SRC_COLOR: Int = 3

const val D2D1_BLEND_INV_SRC_COLOR: Int = 4

const val D2D1_BLEND_SRC_ALPHA: Int = 5

const val D2D1_BLEND_INV_SRC_ALPHA: Int = 6

const val D2D1_BLEND_DEST_ALPHA: Int = 7

const val D2D1_BLEND_INV_DEST_ALPHA: Int = 8

const val D2D1_BLEND_DEST_COLOR: Int = 9

const val D2D1_BLEND_INV_DEST_COLOR: Int = 10

const val D2D1_BLEND_SRC_ALPHA_SAT: Int = 11

const val D2D1_BLEND_BLEND_FACTOR: Int = 14

const val D2D1_BLEND_INV_BLEND_FACTOR: Int = 15

class D2D1_BLEND_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var sourceBlend: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var destinationBlend: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var blendOperation: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var sourceBlendAlpha: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var destinationBlendAlpha: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var blendOperationAlpha: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val blendFactor: CPointer<FloatVar> get() = arrayMemberAt(24L)
}

typealias D2D1_BLEND_OPERATION = Int

const val D2D1_BLEND_OPERATION_ADD: Int = 1

const val D2D1_BLEND_OPERATION_SUBTRACT: Int = 2

const val D2D1_BLEND_OPERATION_REV_SUBTRACT: Int = 3

const val D2D1_BLEND_OPERATION_MIN: Int = 4

const val D2D1_BLEND_OPERATION_MAX: Int = 5

typealias D2D1_BLEND_PROP = Int

const val D2D1_BLEND_PROP_MODE: Int = 0

typealias D2D1_BORDER_EDGE_MODE = Int

const val D2D1_BORDER_EDGE_MODE_CLAMP: Int = 0

const val D2D1_BORDER_EDGE_MODE_WRAP: Int = 1

const val D2D1_BORDER_EDGE_MODE_MIRROR: Int = 2

typealias D2D1_BORDER_PROP = Int

const val D2D1_BORDER_PROP_EDGE_MODE_X: Int = 0

const val D2D1_BORDER_PROP_EDGE_MODE_Y: Int = 1

typealias D2D1_BRIGHTNESS_PROP = Int

const val D2D1_BRIGHTNESS_PROP_WHITE_POINT: Int = 0

const val D2D1_BRIGHTNESS_PROP_BLACK_POINT: Int = 1

class D2D1_BRUSH_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var opacity: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    val transform: windows.win32.graphics.direct2d.common.D2D_MATRIX_3X2_F get() = memberAt(4L)
}

typealias D2D1_BUFFER_PRECISION = Int

const val D2D1_BUFFER_PRECISION_UNKNOWN: Int = 0

const val D2D1_BUFFER_PRECISION_8BPC_UNORM: Int = 1

const val D2D1_BUFFER_PRECISION_8BPC_UNORM_SRGB: Int = 2

const val D2D1_BUFFER_PRECISION_16BPC_UNORM: Int = 3

const val D2D1_BUFFER_PRECISION_16BPC_FLOAT: Int = 4

const val D2D1_BUFFER_PRECISION_32BPC_FLOAT: Int = 5

typealias D2D1_CAP_STYLE = Int

const val D2D1_CAP_STYLE_FLAT: Int = 0

const val D2D1_CAP_STYLE_SQUARE: Int = 1

const val D2D1_CAP_STYLE_ROUND: Int = 2

const val D2D1_CAP_STYLE_TRIANGLE: Int = 3

typealias D2D1_CHANGE_TYPE = Int

const val D2D1_CHANGE_TYPE_NONE: Int = 0

const val D2D1_CHANGE_TYPE_PROPERTIES: Int = 1

const val D2D1_CHANGE_TYPE_CONTEXT: Int = 2

const val D2D1_CHANGE_TYPE_GRAPH: Int = 3

typealias D2D1_CHANNEL_DEPTH = Int

const val D2D1_CHANNEL_DEPTH_DEFAULT: Int = 0

const val D2D1_CHANNEL_DEPTH_1: Int = 1

const val D2D1_CHANNEL_DEPTH_4: Int = 4

typealias D2D1_CHANNEL_SELECTOR = Int

const val D2D1_CHANNEL_SELECTOR_R: Int = 0

const val D2D1_CHANNEL_SELECTOR_G: Int = 1

const val D2D1_CHANNEL_SELECTOR_B: Int = 2

const val D2D1_CHANNEL_SELECTOR_A: Int = 3

typealias D2D1_CHROMAKEY_PROP = Int

const val D2D1_CHROMAKEY_PROP_COLOR: Int = 0

const val D2D1_CHROMAKEY_PROP_TOLERANCE: Int = 1

const val D2D1_CHROMAKEY_PROP_INVERT_ALPHA: Int = 2

const val D2D1_CHROMAKEY_PROP_FEATHER: Int = 3

typealias D2D1_COLORMANAGEMENT_ALPHA_MODE = Int

const val D2D1_COLORMANAGEMENT_ALPHA_MODE_PREMULTIPLIED: Int = 1

const val D2D1_COLORMANAGEMENT_ALPHA_MODE_STRAIGHT: Int = 2

typealias D2D1_COLORMANAGEMENT_PROP = Int

const val D2D1_COLORMANAGEMENT_PROP_SOURCE_COLOR_CONTEXT: Int = 0

const val D2D1_COLORMANAGEMENT_PROP_SOURCE_RENDERING_INTENT: Int = 1

const val D2D1_COLORMANAGEMENT_PROP_DESTINATION_COLOR_CONTEXT: Int = 2

const val D2D1_COLORMANAGEMENT_PROP_DESTINATION_RENDERING_INTENT: Int = 3

const val D2D1_COLORMANAGEMENT_PROP_ALPHA_MODE: Int = 4

const val D2D1_COLORMANAGEMENT_PROP_QUALITY: Int = 5

typealias D2D1_COLORMANAGEMENT_QUALITY = Int

const val D2D1_COLORMANAGEMENT_QUALITY_PROOF: Int = 0

const val D2D1_COLORMANAGEMENT_QUALITY_NORMAL: Int = 1

const val D2D1_COLORMANAGEMENT_QUALITY_BEST: Int = 2

typealias D2D1_COLORMANAGEMENT_RENDERING_INTENT = Int

const val D2D1_COLORMANAGEMENT_RENDERING_INTENT_PERCEPTUAL: Int = 0

const val D2D1_COLORMANAGEMENT_RENDERING_INTENT_RELATIVE_COLORIMETRIC: Int = 1

const val D2D1_COLORMANAGEMENT_RENDERING_INTENT_SATURATION: Int = 2

const val D2D1_COLORMANAGEMENT_RENDERING_INTENT_ABSOLUTE_COLORIMETRIC: Int = 3

typealias D2D1_COLORMATRIX_PROP = Int

const val D2D1_COLORMATRIX_PROP_COLOR_MATRIX: Int = 0

const val D2D1_COLORMATRIX_PROP_ALPHA_MODE: Int = 1

const val D2D1_COLORMATRIX_PROP_CLAMP_OUTPUT: Int = 2

typealias D2D1_COLOR_BITMAP_GLYPH_SNAP_OPTION = Int

const val D2D1_COLOR_BITMAP_GLYPH_SNAP_OPTION_DEFAULT: Int = 0

const val D2D1_COLOR_BITMAP_GLYPH_SNAP_OPTION_DISABLE: Int = 1

typealias D2D1_COLOR_CONTEXT_TYPE = Int

const val D2D1_COLOR_CONTEXT_TYPE_ICC: Int = 0

const val D2D1_COLOR_CONTEXT_TYPE_SIMPLE: Int = 1

const val D2D1_COLOR_CONTEXT_TYPE_DXGI: Int = 2

typealias D2D1_COLOR_INTERPOLATION_MODE = Int

const val D2D1_COLOR_INTERPOLATION_MODE_STRAIGHT: Int = 0

const val D2D1_COLOR_INTERPOLATION_MODE_PREMULTIPLIED: Int = 1

typealias D2D1_COLOR_SPACE = Int

const val D2D1_COLOR_SPACE_CUSTOM: Int = 0

const val D2D1_COLOR_SPACE_SRGB: Int = 1

const val D2D1_COLOR_SPACE_SCRGB: Int = 2

typealias D2D1_COMBINE_MODE = Int

const val D2D1_COMBINE_MODE_UNION: Int = 0

const val D2D1_COMBINE_MODE_INTERSECT: Int = 1

const val D2D1_COMBINE_MODE_XOR: Int = 2

const val D2D1_COMBINE_MODE_EXCLUDE: Int = 3

typealias D2D1_COMPATIBLE_RENDER_TARGET_OPTIONS = Int

const val D2D1_COMPATIBLE_RENDER_TARGET_OPTIONS_NONE: Int = 0

const val D2D1_COMPATIBLE_RENDER_TARGET_OPTIONS_GDI_COMPATIBLE: Int = 1

typealias D2D1_COMPOSITE_PROP = Int

const val D2D1_COMPOSITE_PROP_MODE: Int = 0

typealias D2D1_CONTRAST_PROP = Int

const val D2D1_CONTRAST_PROP_CONTRAST: Int = 0

const val D2D1_CONTRAST_PROP_CLAMP_INPUT: Int = 1

typealias D2D1_CONVOLVEMATRIX_PROP = Int

const val D2D1_CONVOLVEMATRIX_PROP_KERNEL_UNIT_LENGTH: Int = 0

const val D2D1_CONVOLVEMATRIX_PROP_SCALE_MODE: Int = 1

const val D2D1_CONVOLVEMATRIX_PROP_KERNEL_SIZE_X: Int = 2

const val D2D1_CONVOLVEMATRIX_PROP_KERNEL_SIZE_Y: Int = 3

const val D2D1_CONVOLVEMATRIX_PROP_KERNEL_MATRIX: Int = 4

const val D2D1_CONVOLVEMATRIX_PROP_DIVISOR: Int = 5

const val D2D1_CONVOLVEMATRIX_PROP_BIAS: Int = 6

const val D2D1_CONVOLVEMATRIX_PROP_KERNEL_OFFSET: Int = 7

const val D2D1_CONVOLVEMATRIX_PROP_PRESERVE_ALPHA: Int = 8

const val D2D1_CONVOLVEMATRIX_PROP_BORDER_MODE: Int = 9

const val D2D1_CONVOLVEMATRIX_PROP_CLAMP_OUTPUT: Int = 10

typealias D2D1_CONVOLVEMATRIX_SCALE_MODE = Int

const val D2D1_CONVOLVEMATRIX_SCALE_MODE_NEAREST_NEIGHBOR: Int = 0

const val D2D1_CONVOLVEMATRIX_SCALE_MODE_LINEAR: Int = 1

const val D2D1_CONVOLVEMATRIX_SCALE_MODE_CUBIC: Int = 2

const val D2D1_CONVOLVEMATRIX_SCALE_MODE_MULTI_SAMPLE_LINEAR: Int = 3

const val D2D1_CONVOLVEMATRIX_SCALE_MODE_ANISOTROPIC: Int = 4

const val D2D1_CONVOLVEMATRIX_SCALE_MODE_HIGH_QUALITY_CUBIC: Int = 5

class D2D1_CREATION_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var threadingMode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var debugLevel: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var options: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias D2D1_CROP_PROP = Int

const val D2D1_CROP_PROP_RECT: Int = 0

const val D2D1_CROP_PROP_BORDER_MODE: Int = 1

typealias D2D1_CROSSFADE_PROP = Int

const val D2D1_CROSSFADE_PROP_WEIGHT: Int = 0

class D2D1_CUSTOM_VERTEX_BUFFER_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var shaderBufferWithInputSignature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var shaderBufferSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var inputElements: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var elementCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var stride: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

typealias D2D1_DASH_STYLE = Int

const val D2D1_DASH_STYLE_SOLID: Int = 0

const val D2D1_DASH_STYLE_DASH: Int = 1

const val D2D1_DASH_STYLE_DOT: Int = 2

const val D2D1_DASH_STYLE_DASH_DOT: Int = 3

const val D2D1_DASH_STYLE_DASH_DOT_DOT: Int = 4

const val D2D1_DASH_STYLE_CUSTOM: Int = 5

typealias D2D1_DC_INITIALIZE_MODE = Int

const val D2D1_DC_INITIALIZE_MODE_COPY: Int = 0

const val D2D1_DC_INITIALIZE_MODE_CLEAR: Int = 1

typealias D2D1_DEBUG_LEVEL = Int

const val D2D1_DEBUG_LEVEL_NONE: Int = 0

const val D2D1_DEBUG_LEVEL_ERROR: Int = 1

const val D2D1_DEBUG_LEVEL_WARNING: Int = 2

const val D2D1_DEBUG_LEVEL_INFORMATION: Int = 3

typealias D2D1_DEVICE_CONTEXT_OPTIONS = Int

const val D2D1_DEVICE_CONTEXT_OPTIONS_NONE: Int = 0

const val D2D1_DEVICE_CONTEXT_OPTIONS_ENABLE_MULTITHREADED_OPTIMIZATIONS: Int = 1

typealias D2D1_DIRECTIONALBLUR_OPTIMIZATION = Int

const val D2D1_DIRECTIONALBLUR_OPTIMIZATION_SPEED: Int = 0

const val D2D1_DIRECTIONALBLUR_OPTIMIZATION_BALANCED: Int = 1

const val D2D1_DIRECTIONALBLUR_OPTIMIZATION_QUALITY: Int = 2

typealias D2D1_DIRECTIONALBLUR_PROP = Int

const val D2D1_DIRECTIONALBLUR_PROP_STANDARD_DEVIATION: Int = 0

const val D2D1_DIRECTIONALBLUR_PROP_ANGLE: Int = 1

const val D2D1_DIRECTIONALBLUR_PROP_OPTIMIZATION: Int = 2

const val D2D1_DIRECTIONALBLUR_PROP_BORDER_MODE: Int = 3

typealias D2D1_DISCRETETRANSFER_PROP = Int

const val D2D1_DISCRETETRANSFER_PROP_RED_TABLE: Int = 0

const val D2D1_DISCRETETRANSFER_PROP_RED_DISABLE: Int = 1

const val D2D1_DISCRETETRANSFER_PROP_GREEN_TABLE: Int = 2

const val D2D1_DISCRETETRANSFER_PROP_GREEN_DISABLE: Int = 3

const val D2D1_DISCRETETRANSFER_PROP_BLUE_TABLE: Int = 4

const val D2D1_DISCRETETRANSFER_PROP_BLUE_DISABLE: Int = 5

const val D2D1_DISCRETETRANSFER_PROP_ALPHA_TABLE: Int = 6

const val D2D1_DISCRETETRANSFER_PROP_ALPHA_DISABLE: Int = 7

const val D2D1_DISCRETETRANSFER_PROP_CLAMP_OUTPUT: Int = 8

typealias D2D1_DISPLACEMENTMAP_PROP = Int

const val D2D1_DISPLACEMENTMAP_PROP_SCALE: Int = 0

const val D2D1_DISPLACEMENTMAP_PROP_X_CHANNEL_SELECT: Int = 1

const val D2D1_DISPLACEMENTMAP_PROP_Y_CHANNEL_SELECT: Int = 2

typealias D2D1_DISTANTDIFFUSE_PROP = Int

const val D2D1_DISTANTDIFFUSE_PROP_AZIMUTH: Int = 0

const val D2D1_DISTANTDIFFUSE_PROP_ELEVATION: Int = 1

const val D2D1_DISTANTDIFFUSE_PROP_DIFFUSE_CONSTANT: Int = 2

const val D2D1_DISTANTDIFFUSE_PROP_SURFACE_SCALE: Int = 3

const val D2D1_DISTANTDIFFUSE_PROP_COLOR: Int = 4

const val D2D1_DISTANTDIFFUSE_PROP_KERNEL_UNIT_LENGTH: Int = 5

const val D2D1_DISTANTDIFFUSE_PROP_SCALE_MODE: Int = 6

typealias D2D1_DISTANTDIFFUSE_SCALE_MODE = Int

const val D2D1_DISTANTDIFFUSE_SCALE_MODE_NEAREST_NEIGHBOR: Int = 0

const val D2D1_DISTANTDIFFUSE_SCALE_MODE_LINEAR: Int = 1

const val D2D1_DISTANTDIFFUSE_SCALE_MODE_CUBIC: Int = 2

const val D2D1_DISTANTDIFFUSE_SCALE_MODE_MULTI_SAMPLE_LINEAR: Int = 3

const val D2D1_DISTANTDIFFUSE_SCALE_MODE_ANISOTROPIC: Int = 4

const val D2D1_DISTANTDIFFUSE_SCALE_MODE_HIGH_QUALITY_CUBIC: Int = 5

typealias D2D1_DISTANTSPECULAR_PROP = Int

const val D2D1_DISTANTSPECULAR_PROP_AZIMUTH: Int = 0

const val D2D1_DISTANTSPECULAR_PROP_ELEVATION: Int = 1

const val D2D1_DISTANTSPECULAR_PROP_SPECULAR_EXPONENT: Int = 2

const val D2D1_DISTANTSPECULAR_PROP_SPECULAR_CONSTANT: Int = 3

const val D2D1_DISTANTSPECULAR_PROP_SURFACE_SCALE: Int = 4

const val D2D1_DISTANTSPECULAR_PROP_COLOR: Int = 5

const val D2D1_DISTANTSPECULAR_PROP_KERNEL_UNIT_LENGTH: Int = 6

const val D2D1_DISTANTSPECULAR_PROP_SCALE_MODE: Int = 7

typealias D2D1_DISTANTSPECULAR_SCALE_MODE = Int

const val D2D1_DISTANTSPECULAR_SCALE_MODE_NEAREST_NEIGHBOR: Int = 0

const val D2D1_DISTANTSPECULAR_SCALE_MODE_LINEAR: Int = 1

const val D2D1_DISTANTSPECULAR_SCALE_MODE_CUBIC: Int = 2

const val D2D1_DISTANTSPECULAR_SCALE_MODE_MULTI_SAMPLE_LINEAR: Int = 3

const val D2D1_DISTANTSPECULAR_SCALE_MODE_ANISOTROPIC: Int = 4

const val D2D1_DISTANTSPECULAR_SCALE_MODE_HIGH_QUALITY_CUBIC: Int = 5

typealias D2D1_DPICOMPENSATION_INTERPOLATION_MODE = Int

const val D2D1_DPICOMPENSATION_INTERPOLATION_MODE_NEAREST_NEIGHBOR: Int = 0

const val D2D1_DPICOMPENSATION_INTERPOLATION_MODE_LINEAR: Int = 1

const val D2D1_DPICOMPENSATION_INTERPOLATION_MODE_CUBIC: Int = 2

const val D2D1_DPICOMPENSATION_INTERPOLATION_MODE_MULTI_SAMPLE_LINEAR: Int = 3

const val D2D1_DPICOMPENSATION_INTERPOLATION_MODE_ANISOTROPIC: Int = 4

const val D2D1_DPICOMPENSATION_INTERPOLATION_MODE_HIGH_QUALITY_CUBIC: Int = 5

typealias D2D1_DPICOMPENSATION_PROP = Int

const val D2D1_DPICOMPENSATION_PROP_INTERPOLATION_MODE: Int = 0

const val D2D1_DPICOMPENSATION_PROP_BORDER_MODE: Int = 1

const val D2D1_DPICOMPENSATION_PROP_INPUT_DPI: Int = 2

class D2D1_DRAWING_STATE_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var antialiasMode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var textAntialiasMode: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var tag1: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var tag2: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val transform: windows.win32.graphics.direct2d.common.D2D_MATRIX_3X2_F get() = memberAt(24L)
}

class D2D1_DRAWING_STATE_DESCRIPTION1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var antialiasMode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var textAntialiasMode: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var tag1: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var tag2: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val transform: windows.win32.graphics.direct2d.common.D2D_MATRIX_3X2_F get() = memberAt(24L)
    var primitiveBlend: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var unitMode: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
}

typealias D2D1_DRAW_TEXT_OPTIONS = Int

const val D2D1_DRAW_TEXT_OPTIONS_NO_SNAP: Int = 1

const val D2D1_DRAW_TEXT_OPTIONS_CLIP: Int = 2

const val D2D1_DRAW_TEXT_OPTIONS_ENABLE_COLOR_FONT: Int = 4

const val D2D1_DRAW_TEXT_OPTIONS_DISABLE_COLOR_BITMAP_SNAPPING: Int = 8

const val D2D1_DRAW_TEXT_OPTIONS_NONE: Int = 0

typealias D2D1_EDGEDETECTION_MODE = Int

const val D2D1_EDGEDETECTION_MODE_SOBEL: Int = 0

const val D2D1_EDGEDETECTION_MODE_PREWITT: Int = 1

typealias D2D1_EDGEDETECTION_PROP = Int

const val D2D1_EDGEDETECTION_PROP_STRENGTH: Int = 0

const val D2D1_EDGEDETECTION_PROP_BLUR_RADIUS: Int = 1

const val D2D1_EDGEDETECTION_PROP_MODE: Int = 2

const val D2D1_EDGEDETECTION_PROP_OVERLAY_EDGES: Int = 3

const val D2D1_EDGEDETECTION_PROP_ALPHA_MODE: Int = 4

class D2D1_EFFECT_INPUT_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var effect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var inputIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val inputRectangle: windows.win32.graphics.direct2d.common.D2D_RECT_F get() = memberAt(12L)
}

class D2D1_ELLIPSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val point: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(0L)
    var radiusX: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var radiusY: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

typealias D2D1_EMBOSS_PROP = Int

const val D2D1_EMBOSS_PROP_HEIGHT: Int = 0

const val D2D1_EMBOSS_PROP_DIRECTION: Int = 1

typealias D2D1_EXPOSURE_PROP = Int

const val D2D1_EXPOSURE_PROP_EXPOSURE_VALUE: Int = 0

typealias D2D1_EXTEND_MODE = Int

const val D2D1_EXTEND_MODE_CLAMP: Int = 0

const val D2D1_EXTEND_MODE_WRAP: Int = 1

const val D2D1_EXTEND_MODE_MIRROR: Int = 2

class D2D1_FACTORY_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var debugLevel: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias D2D1_FACTORY_TYPE = Int

const val D2D1_FACTORY_TYPE_SINGLE_THREADED: Int = 0

const val D2D1_FACTORY_TYPE_MULTI_THREADED: Int = 1

typealias D2D1_FEATURE = Int

const val D2D1_FEATURE_DOUBLES: Int = 0

const val D2D1_FEATURE_D3D10_X_HARDWARE_OPTIONS: Int = 1

class D2D1_FEATURE_DATA_D3D10_X_HARDWARE_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var computeShaders_Plus_RawAndStructuredBuffers_Via_Shader_4_x: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class D2D1_FEATURE_DATA_DOUBLES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var doublePrecisionFloatShaderOps: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias D2D1_FEATURE_LEVEL = Int

const val D2D1_FEATURE_LEVEL_DEFAULT: Int = 0

const val D2D1_FEATURE_LEVEL_9: Int = 37120

const val D2D1_FEATURE_LEVEL_10: Int = 40960

typealias D2D1_FILTER = Int

const val D2D1_FILTER_MIN_MAG_MIP_POINT: Int = 0

const val D2D1_FILTER_MIN_MAG_POINT_MIP_LINEAR: Int = 1

const val D2D1_FILTER_MIN_POINT_MAG_LINEAR_MIP_POINT: Int = 4

const val D2D1_FILTER_MIN_POINT_MAG_MIP_LINEAR: Int = 5

const val D2D1_FILTER_MIN_LINEAR_MAG_MIP_POINT: Int = 16

const val D2D1_FILTER_MIN_LINEAR_MAG_POINT_MIP_LINEAR: Int = 17

const val D2D1_FILTER_MIN_MAG_LINEAR_MIP_POINT: Int = 20

const val D2D1_FILTER_MIN_MAG_MIP_LINEAR: Int = 21

const val D2D1_FILTER_ANISOTROPIC: Int = 85

typealias D2D1_FLOOD_PROP = Int

const val D2D1_FLOOD_PROP_COLOR: Int = 0

typealias D2D1_GAMMA = Int

const val D2D1_GAMMA_2_2: Int = 0

const val D2D1_GAMMA_1_0: Int = 1

typealias D2D1_GAMMA1 = Int

const val D2D1_GAMMA1_G22: Int = 0

const val D2D1_GAMMA1_G10: Int = 1

const val D2D1_GAMMA1_G2084: Int = 2

typealias D2D1_GAMMATRANSFER_PROP = Int

const val D2D1_GAMMATRANSFER_PROP_RED_AMPLITUDE: Int = 0

const val D2D1_GAMMATRANSFER_PROP_RED_EXPONENT: Int = 1

const val D2D1_GAMMATRANSFER_PROP_RED_OFFSET: Int = 2

const val D2D1_GAMMATRANSFER_PROP_RED_DISABLE: Int = 3

const val D2D1_GAMMATRANSFER_PROP_GREEN_AMPLITUDE: Int = 4

const val D2D1_GAMMATRANSFER_PROP_GREEN_EXPONENT: Int = 5

const val D2D1_GAMMATRANSFER_PROP_GREEN_OFFSET: Int = 6

const val D2D1_GAMMATRANSFER_PROP_GREEN_DISABLE: Int = 7

const val D2D1_GAMMATRANSFER_PROP_BLUE_AMPLITUDE: Int = 8

const val D2D1_GAMMATRANSFER_PROP_BLUE_EXPONENT: Int = 9

const val D2D1_GAMMATRANSFER_PROP_BLUE_OFFSET: Int = 10

const val D2D1_GAMMATRANSFER_PROP_BLUE_DISABLE: Int = 11

const val D2D1_GAMMATRANSFER_PROP_ALPHA_AMPLITUDE: Int = 12

const val D2D1_GAMMATRANSFER_PROP_ALPHA_EXPONENT: Int = 13

const val D2D1_GAMMATRANSFER_PROP_ALPHA_OFFSET: Int = 14

const val D2D1_GAMMATRANSFER_PROP_ALPHA_DISABLE: Int = 15

const val D2D1_GAMMATRANSFER_PROP_CLAMP_OUTPUT: Int = 16

typealias D2D1_GAUSSIANBLUR_OPTIMIZATION = Int

const val D2D1_GAUSSIANBLUR_OPTIMIZATION_SPEED: Int = 0

const val D2D1_GAUSSIANBLUR_OPTIMIZATION_BALANCED: Int = 1

const val D2D1_GAUSSIANBLUR_OPTIMIZATION_QUALITY: Int = 2

typealias D2D1_GAUSSIANBLUR_PROP = Int

const val D2D1_GAUSSIANBLUR_PROP_STANDARD_DEVIATION: Int = 0

const val D2D1_GAUSSIANBLUR_PROP_OPTIMIZATION: Int = 1

const val D2D1_GAUSSIANBLUR_PROP_BORDER_MODE: Int = 2

typealias D2D1_GEOMETRY_RELATION = Int

const val D2D1_GEOMETRY_RELATION_UNKNOWN: Int = 0

const val D2D1_GEOMETRY_RELATION_DISJOINT: Int = 1

const val D2D1_GEOMETRY_RELATION_IS_CONTAINED: Int = 2

const val D2D1_GEOMETRY_RELATION_CONTAINS: Int = 3

const val D2D1_GEOMETRY_RELATION_OVERLAP: Int = 4

typealias D2D1_GEOMETRY_SIMPLIFICATION_OPTION = Int

const val D2D1_GEOMETRY_SIMPLIFICATION_OPTION_CUBICS_AND_LINES: Int = 0

const val D2D1_GEOMETRY_SIMPLIFICATION_OPTION_LINES: Int = 1

class D2D1_GRADIENT_MESH_PATCH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(208, 4)

    val point00: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(0L)
    val point01: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(8L)
    val point02: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(16L)
    val point03: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(24L)
    val point10: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(32L)
    val point11: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(40L)
    val point12: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(48L)
    val point13: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(56L)
    val point20: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(64L)
    val point21: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(72L)
    val point22: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(80L)
    val point23: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(88L)
    val point30: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(96L)
    val point31: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(104L)
    val point32: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(112L)
    val point33: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(120L)
    val color00: windows.win32.graphics.direct2d.common.D2D1_COLOR_F get() = memberAt(128L)
    val color03: windows.win32.graphics.direct2d.common.D2D1_COLOR_F get() = memberAt(144L)
    val color30: windows.win32.graphics.direct2d.common.D2D1_COLOR_F get() = memberAt(160L)
    val color33: windows.win32.graphics.direct2d.common.D2D1_COLOR_F get() = memberAt(176L)
    var topEdgeMode: Int
        get() = memberAt<IntVar>(192L).value
        set(value) {
            memberAt<IntVar>(192L).value = value
        }
    var leftEdgeMode: Int
        get() = memberAt<IntVar>(196L).value
        set(value) {
            memberAt<IntVar>(196L).value = value
        }
    var bottomEdgeMode: Int
        get() = memberAt<IntVar>(200L).value
        set(value) {
            memberAt<IntVar>(200L).value = value
        }
    var rightEdgeMode: Int
        get() = memberAt<IntVar>(204L).value
        set(value) {
            memberAt<IntVar>(204L).value = value
        }
}

typealias D2D1_HDRTONEMAP_DISPLAY_MODE = Int

const val D2D1_HDRTONEMAP_DISPLAY_MODE_SDR: Int = 0

const val D2D1_HDRTONEMAP_DISPLAY_MODE_HDR: Int = 1

typealias D2D1_HDRTONEMAP_PROP = Int

const val D2D1_HDRTONEMAP_PROP_INPUT_MAX_LUMINANCE: Int = 0

const val D2D1_HDRTONEMAP_PROP_OUTPUT_MAX_LUMINANCE: Int = 1

const val D2D1_HDRTONEMAP_PROP_DISPLAY_MODE: Int = 2

typealias D2D1_HIGHLIGHTSANDSHADOWS_INPUT_GAMMA = Int

const val D2D1_HIGHLIGHTSANDSHADOWS_INPUT_GAMMA_LINEAR: Int = 0

const val D2D1_HIGHLIGHTSANDSHADOWS_INPUT_GAMMA_SRGB: Int = 1

typealias D2D1_HIGHLIGHTSANDSHADOWS_PROP = Int

const val D2D1_HIGHLIGHTSANDSHADOWS_PROP_HIGHLIGHTS: Int = 0

const val D2D1_HIGHLIGHTSANDSHADOWS_PROP_SHADOWS: Int = 1

const val D2D1_HIGHLIGHTSANDSHADOWS_PROP_CLARITY: Int = 2

const val D2D1_HIGHLIGHTSANDSHADOWS_PROP_INPUT_GAMMA: Int = 3

const val D2D1_HIGHLIGHTSANDSHADOWS_PROP_MASK_BLUR_RADIUS: Int = 4

typealias D2D1_HISTOGRAM_PROP = Int

const val D2D1_HISTOGRAM_PROP_NUM_BINS: Int = 0

const val D2D1_HISTOGRAM_PROP_CHANNEL_SELECT: Int = 1

const val D2D1_HISTOGRAM_PROP_HISTOGRAM_OUTPUT: Int = 2

typealias D2D1_HUEROTATION_PROP = Int

const val D2D1_HUEROTATION_PROP_ANGLE: Int = 0

typealias D2D1_HUETORGB_INPUT_COLOR_SPACE = Int

const val D2D1_HUETORGB_INPUT_COLOR_SPACE_HUE_SATURATION_VALUE: Int = 0

const val D2D1_HUETORGB_INPUT_COLOR_SPACE_HUE_SATURATION_LIGHTNESS: Int = 1

typealias D2D1_HUETORGB_PROP = Int

const val D2D1_HUETORGB_PROP_INPUT_COLOR_SPACE: Int = 0

class D2D1_HWND_RENDER_TARGET_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val pixelSize: windows.win32.graphics.direct2d.common.D2D_SIZE_U get() = memberAt(8L)
    var presentOptions: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class D2D1_IMAGE_BRUSH_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val sourceRectangle: windows.win32.graphics.direct2d.common.D2D_RECT_F get() = memberAt(0L)
    var extendModeX: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var extendModeY: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var interpolationMode: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

typealias D2D1_IMAGE_SOURCE_FROM_DXGI_OPTIONS = Int

const val D2D1_IMAGE_SOURCE_FROM_DXGI_OPTIONS_NONE: Int = 0

const val D2D1_IMAGE_SOURCE_FROM_DXGI_OPTIONS_LOW_QUALITY_PRIMARY_CONVERSION: Int = 1

typealias D2D1_IMAGE_SOURCE_LOADING_OPTIONS = Int

const val D2D1_IMAGE_SOURCE_LOADING_OPTIONS_NONE: Int = 0

const val D2D1_IMAGE_SOURCE_LOADING_OPTIONS_RELEASE_SOURCE: Int = 1

const val D2D1_IMAGE_SOURCE_LOADING_OPTIONS_CACHE_ON_DEMAND: Int = 2

class D2D1_INK_BEZIER_SEGMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val point1: D2D1_INK_POINT get() = memberAt(0L)
    val point2: D2D1_INK_POINT get() = memberAt(12L)
    val point3: D2D1_INK_POINT get() = memberAt(24L)
}

typealias D2D1_INK_NIB_SHAPE = Int

const val D2D1_INK_NIB_SHAPE_ROUND: Int = 0

const val D2D1_INK_NIB_SHAPE_SQUARE: Int = 1

class D2D1_INK_POINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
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

class D2D1_INK_STYLE_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var nibShape: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val nibTransform: windows.win32.graphics.direct2d.common.D2D_MATRIX_3X2_F get() = memberAt(4L)
}

class D2D1_INPUT_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var filter: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var levelOfDetailCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class D2D1_INPUT_ELEMENT_DESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var semanticName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var semanticIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var format: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var inputSlot: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var alignedByteOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias D2D1_INTERPOLATION_MODE = Int

const val D2D1_INTERPOLATION_MODE_NEAREST_NEIGHBOR: Int = 0

const val D2D1_INTERPOLATION_MODE_LINEAR: Int = 1

const val D2D1_INTERPOLATION_MODE_CUBIC: Int = 2

const val D2D1_INTERPOLATION_MODE_MULTI_SAMPLE_LINEAR: Int = 3

const val D2D1_INTERPOLATION_MODE_ANISOTROPIC: Int = 4

const val D2D1_INTERPOLATION_MODE_HIGH_QUALITY_CUBIC: Int = 5

typealias D2D1_INTERPOLATION_MODE_DEFINITION = Int

const val D2D1_INTERPOLATION_MODE_DEFINITION_NEAREST_NEIGHBOR: Int = 0

const val D2D1_INTERPOLATION_MODE_DEFINITION_LINEAR: Int = 1

const val D2D1_INTERPOLATION_MODE_DEFINITION_CUBIC: Int = 2

const val D2D1_INTERPOLATION_MODE_DEFINITION_MULTI_SAMPLE_LINEAR: Int = 3

const val D2D1_INTERPOLATION_MODE_DEFINITION_ANISOTROPIC: Int = 4

const val D2D1_INTERPOLATION_MODE_DEFINITION_HIGH_QUALITY_CUBIC: Int = 5

const val D2D1_INTERPOLATION_MODE_DEFINITION_FANT: Int = 6

const val D2D1_INTERPOLATION_MODE_DEFINITION_MIPMAP_LINEAR: Int = 7

typealias D2D1_LAYER_OPTIONS = Int

const val D2D1_LAYER_OPTIONS_NONE: Int = 0

const val D2D1_LAYER_OPTIONS_INITIALIZE_FOR_CLEARTYPE: Int = 1

typealias D2D1_LAYER_OPTIONS1 = Int

const val D2D1_LAYER_OPTIONS1_NONE: Int = 0

const val D2D1_LAYER_OPTIONS1_INITIALIZE_FROM_BACKGROUND: Int = 1

const val D2D1_LAYER_OPTIONS1_IGNORE_ALPHA: Int = 2

class D2D1_LAYER_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val contentBounds: windows.win32.graphics.direct2d.common.D2D_RECT_F get() = memberAt(0L)
    var geometricMask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var maskAntialiasMode: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val maskTransform: windows.win32.graphics.direct2d.common.D2D_MATRIX_3X2_F get() = memberAt(28L)
    var opacity: Float
        get() = memberAt<FloatVar>(52L).value
        set(value) {
            memberAt<FloatVar>(52L).value = value
        }
    var opacityBrush: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var layerOptions: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
}

class D2D1_LAYER_PARAMETERS1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val contentBounds: windows.win32.graphics.direct2d.common.D2D_RECT_F get() = memberAt(0L)
    var geometricMask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var maskAntialiasMode: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val maskTransform: windows.win32.graphics.direct2d.common.D2D_MATRIX_3X2_F get() = memberAt(28L)
    var opacity: Float
        get() = memberAt<FloatVar>(52L).value
        set(value) {
            memberAt<FloatVar>(52L).value = value
        }
    var opacityBrush: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var layerOptions: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
}

typealias D2D1_LINEARTRANSFER_PROP = Int

const val D2D1_LINEARTRANSFER_PROP_RED_Y_INTERCEPT: Int = 0

const val D2D1_LINEARTRANSFER_PROP_RED_SLOPE: Int = 1

const val D2D1_LINEARTRANSFER_PROP_RED_DISABLE: Int = 2

const val D2D1_LINEARTRANSFER_PROP_GREEN_Y_INTERCEPT: Int = 3

const val D2D1_LINEARTRANSFER_PROP_GREEN_SLOPE: Int = 4

const val D2D1_LINEARTRANSFER_PROP_GREEN_DISABLE: Int = 5

const val D2D1_LINEARTRANSFER_PROP_BLUE_Y_INTERCEPT: Int = 6

const val D2D1_LINEARTRANSFER_PROP_BLUE_SLOPE: Int = 7

const val D2D1_LINEARTRANSFER_PROP_BLUE_DISABLE: Int = 8

const val D2D1_LINEARTRANSFER_PROP_ALPHA_Y_INTERCEPT: Int = 9

const val D2D1_LINEARTRANSFER_PROP_ALPHA_SLOPE: Int = 10

const val D2D1_LINEARTRANSFER_PROP_ALPHA_DISABLE: Int = 11

const val D2D1_LINEARTRANSFER_PROP_CLAMP_OUTPUT: Int = 12

class D2D1_LINEAR_GRADIENT_BRUSH_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val startPoint: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(0L)
    val endPoint: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(8L)
}

typealias D2D1_LINE_JOIN = Int

const val D2D1_LINE_JOIN_MITER: Int = 0

const val D2D1_LINE_JOIN_BEVEL: Int = 1

const val D2D1_LINE_JOIN_ROUND: Int = 2

const val D2D1_LINE_JOIN_MITER_OR_BEVEL: Int = 3

typealias D2D1_LOOKUPTABLE3D_PROP = Int

const val D2D1_LOOKUPTABLE3D_PROP_LUT: Int = 0

const val D2D1_LOOKUPTABLE3D_PROP_ALPHA_MODE: Int = 1

class D2D1_MAPPED_RECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pitch: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bits: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias D2D1_MAP_OPTIONS = Int

const val D2D1_MAP_OPTIONS_NONE: Int = 0

const val D2D1_MAP_OPTIONS_READ: Int = 1

const val D2D1_MAP_OPTIONS_WRITE: Int = 2

const val D2D1_MAP_OPTIONS_DISCARD: Int = 4

typealias D2D1_MORPHOLOGY_MODE = Int

const val D2D1_MORPHOLOGY_MODE_ERODE: Int = 0

const val D2D1_MORPHOLOGY_MODE_DILATE: Int = 1

typealias D2D1_MORPHOLOGY_PROP = Int

const val D2D1_MORPHOLOGY_PROP_MODE: Int = 0

const val D2D1_MORPHOLOGY_PROP_WIDTH: Int = 1

const val D2D1_MORPHOLOGY_PROP_HEIGHT: Int = 2

typealias D2D1_OPACITYMETADATA_PROP = Int

const val D2D1_OPACITYMETADATA_PROP_INPUT_OPAQUE_RECT: Int = 0

typealias D2D1_OPACITY_MASK_CONTENT = Int

const val D2D1_OPACITY_MASK_CONTENT_GRAPHICS: Int = 0

const val D2D1_OPACITY_MASK_CONTENT_TEXT_NATURAL: Int = 1

const val D2D1_OPACITY_MASK_CONTENT_TEXT_GDI_COMPATIBLE: Int = 2

typealias D2D1_OPACITY_PROP = Int

const val D2D1_OPACITY_PROP_OPACITY: Int = 0

typealias D2D1_ORIENTATION = Int

const val D2D1_ORIENTATION_DEFAULT: Int = 1

const val D2D1_ORIENTATION_FLIP_HORIZONTAL: Int = 2

const val D2D1_ORIENTATION_ROTATE_CLOCKWISE180: Int = 3

const val D2D1_ORIENTATION_ROTATE_CLOCKWISE180_FLIP_HORIZONTAL: Int = 4

const val D2D1_ORIENTATION_ROTATE_CLOCKWISE90_FLIP_HORIZONTAL: Int = 5

const val D2D1_ORIENTATION_ROTATE_CLOCKWISE270: Int = 6

const val D2D1_ORIENTATION_ROTATE_CLOCKWISE270_FLIP_HORIZONTAL: Int = 7

const val D2D1_ORIENTATION_ROTATE_CLOCKWISE90: Int = 8

typealias D2D1_PATCH_EDGE_MODE = Int

const val D2D1_PATCH_EDGE_MODE_ALIASED: Int = 0

const val D2D1_PATCH_EDGE_MODE_ANTIALIASED: Int = 1

const val D2D1_PATCH_EDGE_MODE_ALIASED_INFLATED: Int = 2

typealias D2D1_PIXEL_OPTIONS = Int

const val D2D1_PIXEL_OPTIONS_NONE: Int = 0

const val D2D1_PIXEL_OPTIONS_TRIVIAL_SAMPLING: Int = 1

typealias D2D1_POINTDIFFUSE_PROP = Int

const val D2D1_POINTDIFFUSE_PROP_LIGHT_POSITION: Int = 0

const val D2D1_POINTDIFFUSE_PROP_DIFFUSE_CONSTANT: Int = 1

const val D2D1_POINTDIFFUSE_PROP_SURFACE_SCALE: Int = 2

const val D2D1_POINTDIFFUSE_PROP_COLOR: Int = 3

const val D2D1_POINTDIFFUSE_PROP_KERNEL_UNIT_LENGTH: Int = 4

const val D2D1_POINTDIFFUSE_PROP_SCALE_MODE: Int = 5

typealias D2D1_POINTDIFFUSE_SCALE_MODE = Int

const val D2D1_POINTDIFFUSE_SCALE_MODE_NEAREST_NEIGHBOR: Int = 0

const val D2D1_POINTDIFFUSE_SCALE_MODE_LINEAR: Int = 1

const val D2D1_POINTDIFFUSE_SCALE_MODE_CUBIC: Int = 2

const val D2D1_POINTDIFFUSE_SCALE_MODE_MULTI_SAMPLE_LINEAR: Int = 3

const val D2D1_POINTDIFFUSE_SCALE_MODE_ANISOTROPIC: Int = 4

const val D2D1_POINTDIFFUSE_SCALE_MODE_HIGH_QUALITY_CUBIC: Int = 5

typealias D2D1_POINTSPECULAR_PROP = Int

const val D2D1_POINTSPECULAR_PROP_LIGHT_POSITION: Int = 0

const val D2D1_POINTSPECULAR_PROP_SPECULAR_EXPONENT: Int = 1

const val D2D1_POINTSPECULAR_PROP_SPECULAR_CONSTANT: Int = 2

const val D2D1_POINTSPECULAR_PROP_SURFACE_SCALE: Int = 3

const val D2D1_POINTSPECULAR_PROP_COLOR: Int = 4

const val D2D1_POINTSPECULAR_PROP_KERNEL_UNIT_LENGTH: Int = 5

const val D2D1_POINTSPECULAR_PROP_SCALE_MODE: Int = 6

typealias D2D1_POINTSPECULAR_SCALE_MODE = Int

const val D2D1_POINTSPECULAR_SCALE_MODE_NEAREST_NEIGHBOR: Int = 0

const val D2D1_POINTSPECULAR_SCALE_MODE_LINEAR: Int = 1

const val D2D1_POINTSPECULAR_SCALE_MODE_CUBIC: Int = 2

const val D2D1_POINTSPECULAR_SCALE_MODE_MULTI_SAMPLE_LINEAR: Int = 3

const val D2D1_POINTSPECULAR_SCALE_MODE_ANISOTROPIC: Int = 4

const val D2D1_POINTSPECULAR_SCALE_MODE_HIGH_QUALITY_CUBIC: Int = 5

class D2D1_POINT_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val point: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(0L)
    val unitTangentVector: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(8L)
    var endSegment: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var endFigure: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var lengthToEndSegment: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
}

typealias D2D1_POSTERIZE_PROP = Int

const val D2D1_POSTERIZE_PROP_RED_VALUE_COUNT: Int = 0

const val D2D1_POSTERIZE_PROP_GREEN_VALUE_COUNT: Int = 1

const val D2D1_POSTERIZE_PROP_BLUE_VALUE_COUNT: Int = 2

typealias D2D1_PRESENT_OPTIONS = Int

const val D2D1_PRESENT_OPTIONS_NONE: Int = 0

const val D2D1_PRESENT_OPTIONS_RETAIN_CONTENTS: Int = 1

const val D2D1_PRESENT_OPTIONS_IMMEDIATELY: Int = 2

typealias D2D1_PRIMITIVE_BLEND = Int

const val D2D1_PRIMITIVE_BLEND_SOURCE_OVER: Int = 0

const val D2D1_PRIMITIVE_BLEND_COPY: Int = 1

const val D2D1_PRIMITIVE_BLEND_MIN: Int = 2

const val D2D1_PRIMITIVE_BLEND_ADD: Int = 3

const val D2D1_PRIMITIVE_BLEND_MAX: Int = 4

class D2D1_PRINT_CONTROL_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var fontSubset: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var rasterDPI: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var colorSpace: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias D2D1_PRINT_FONT_SUBSET_MODE = Int

const val D2D1_PRINT_FONT_SUBSET_MODE_DEFAULT: Int = 0

const val D2D1_PRINT_FONT_SUBSET_MODE_EACHPAGE: Int = 1

const val D2D1_PRINT_FONT_SUBSET_MODE_NONE: Int = 2

typealias D2D1_PROPERTY = Int

const val D2D1_PROPERTY_CLSID: Int = -2147483648

const val D2D1_PROPERTY_DISPLAYNAME: Int = -2147483647

const val D2D1_PROPERTY_AUTHOR: Int = -2147483646

const val D2D1_PROPERTY_CATEGORY: Int = -2147483645

const val D2D1_PROPERTY_DESCRIPTION: Int = -2147483644

const val D2D1_PROPERTY_INPUTS: Int = -2147483643

const val D2D1_PROPERTY_CACHED: Int = -2147483642

const val D2D1_PROPERTY_PRECISION: Int = -2147483641

const val D2D1_PROPERTY_MIN_INPUTS: Int = -2147483640

const val D2D1_PROPERTY_MAX_INPUTS: Int = -2147483639

class D2D1_PROPERTY_BINDING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var propertyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var setFunction: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var getFunction: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias D2D1_PROPERTY_TYPE = Int

const val D2D1_PROPERTY_TYPE_UNKNOWN: Int = 0

const val D2D1_PROPERTY_TYPE_STRING: Int = 1

const val D2D1_PROPERTY_TYPE_BOOL: Int = 2

const val D2D1_PROPERTY_TYPE_UINT32: Int = 3

const val D2D1_PROPERTY_TYPE_INT32: Int = 4

const val D2D1_PROPERTY_TYPE_FLOAT: Int = 5

const val D2D1_PROPERTY_TYPE_VECTOR2: Int = 6

const val D2D1_PROPERTY_TYPE_VECTOR3: Int = 7

const val D2D1_PROPERTY_TYPE_VECTOR4: Int = 8

const val D2D1_PROPERTY_TYPE_BLOB: Int = 9

const val D2D1_PROPERTY_TYPE_IUNKNOWN: Int = 10

const val D2D1_PROPERTY_TYPE_ENUM: Int = 11

const val D2D1_PROPERTY_TYPE_ARRAY: Int = 12

const val D2D1_PROPERTY_TYPE_CLSID: Int = 13

const val D2D1_PROPERTY_TYPE_MATRIX_3X2: Int = 14

const val D2D1_PROPERTY_TYPE_MATRIX_4X3: Int = 15

const val D2D1_PROPERTY_TYPE_MATRIX_4X4: Int = 16

const val D2D1_PROPERTY_TYPE_MATRIX_5X4: Int = 17

const val D2D1_PROPERTY_TYPE_COLOR_CONTEXT: Int = 18

class D2D1_QUADRATIC_BEZIER_SEGMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val point1: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(0L)
    val point2: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(8L)
}

class D2D1_RADIAL_GRADIENT_BRUSH_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val center: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(0L)
    val gradientOriginOffset: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(8L)
    var radiusX: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var radiusY: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

class D2D1_RENDERING_CONTROLS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var bufferPrecision: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val tileSize: windows.win32.graphics.direct2d.common.D2D_SIZE_U get() = memberAt(4L)
}

typealias D2D1_RENDERING_PRIORITY = Int

const val D2D1_RENDERING_PRIORITY_NORMAL: Int = 0

const val D2D1_RENDERING_PRIORITY_LOW: Int = 1

class D2D1_RENDER_TARGET_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val pixelFormat: windows.win32.graphics.direct2d.common.D2D1_PIXEL_FORMAT get() = memberAt(4L)
    var dpiX: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var dpiY: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var usage: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var minLevel: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

typealias D2D1_RENDER_TARGET_TYPE = Int

const val D2D1_RENDER_TARGET_TYPE_DEFAULT: Int = 0

const val D2D1_RENDER_TARGET_TYPE_SOFTWARE: Int = 1

const val D2D1_RENDER_TARGET_TYPE_HARDWARE: Int = 2

typealias D2D1_RENDER_TARGET_USAGE = Int

const val D2D1_RENDER_TARGET_USAGE_NONE: Int = 0

const val D2D1_RENDER_TARGET_USAGE_FORCE_BITMAP_REMOTING: Int = 1

const val D2D1_RENDER_TARGET_USAGE_GDI_COMPATIBLE: Int = 2

class D2D1_RESOURCE_TEXTURE_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var extents: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dimensions: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var bufferPrecision: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var channelDepth: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var filter: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var extendModes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias D2D1_RGBTOHUE_OUTPUT_COLOR_SPACE = Int

const val D2D1_RGBTOHUE_OUTPUT_COLOR_SPACE_HUE_SATURATION_VALUE: Int = 0

const val D2D1_RGBTOHUE_OUTPUT_COLOR_SPACE_HUE_SATURATION_LIGHTNESS: Int = 1

typealias D2D1_RGBTOHUE_PROP = Int

const val D2D1_RGBTOHUE_PROP_OUTPUT_COLOR_SPACE: Int = 0

class D2D1_ROUNDED_RECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val rect: windows.win32.graphics.direct2d.common.D2D_RECT_F get() = memberAt(0L)
    var radiusX: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var radiusY: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

typealias D2D1_SATURATION_PROP = Int

const val D2D1_SATURATION_PROP_SATURATION: Int = 0

typealias D2D1_SCALE_INTERPOLATION_MODE = Int

const val D2D1_SCALE_INTERPOLATION_MODE_NEAREST_NEIGHBOR: Int = 0

const val D2D1_SCALE_INTERPOLATION_MODE_LINEAR: Int = 1

const val D2D1_SCALE_INTERPOLATION_MODE_CUBIC: Int = 2

const val D2D1_SCALE_INTERPOLATION_MODE_MULTI_SAMPLE_LINEAR: Int = 3

const val D2D1_SCALE_INTERPOLATION_MODE_ANISOTROPIC: Int = 4

const val D2D1_SCALE_INTERPOLATION_MODE_HIGH_QUALITY_CUBIC: Int = 5

typealias D2D1_SCALE_PROP = Int

const val D2D1_SCALE_PROP_SCALE: Int = 0

const val D2D1_SCALE_PROP_CENTER_POINT: Int = 1

const val D2D1_SCALE_PROP_INTERPOLATION_MODE: Int = 2

const val D2D1_SCALE_PROP_BORDER_MODE: Int = 3

const val D2D1_SCALE_PROP_SHARPNESS: Int = 4

typealias D2D1_SEPIA_PROP = Int

const val D2D1_SEPIA_PROP_INTENSITY: Int = 0

const val D2D1_SEPIA_PROP_ALPHA_MODE: Int = 1

typealias D2D1_SHADOW_OPTIMIZATION = Int

const val D2D1_SHADOW_OPTIMIZATION_SPEED: Int = 0

const val D2D1_SHADOW_OPTIMIZATION_BALANCED: Int = 1

const val D2D1_SHADOW_OPTIMIZATION_QUALITY: Int = 2

typealias D2D1_SHADOW_PROP = Int

const val D2D1_SHADOW_PROP_BLUR_STANDARD_DEVIATION: Int = 0

const val D2D1_SHADOW_PROP_COLOR: Int = 1

const val D2D1_SHADOW_PROP_OPTIMIZATION: Int = 2

typealias D2D1_SHARPEN_PROP = Int

const val D2D1_SHARPEN_PROP_SHARPNESS: Int = 0

const val D2D1_SHARPEN_PROP_THRESHOLD: Int = 1

class D2D1_SIMPLE_COLOR_PROFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val redPrimary: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(0L)
    val greenPrimary: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(8L)
    val bluePrimary: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(16L)
    val whitePointXZ: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(24L)
    var gamma: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

typealias D2D1_SPOTDIFFUSE_PROP = Int

const val D2D1_SPOTDIFFUSE_PROP_LIGHT_POSITION: Int = 0

const val D2D1_SPOTDIFFUSE_PROP_POINTS_AT: Int = 1

const val D2D1_SPOTDIFFUSE_PROP_FOCUS: Int = 2

const val D2D1_SPOTDIFFUSE_PROP_LIMITING_CONE_ANGLE: Int = 3

const val D2D1_SPOTDIFFUSE_PROP_DIFFUSE_CONSTANT: Int = 4

const val D2D1_SPOTDIFFUSE_PROP_SURFACE_SCALE: Int = 5

const val D2D1_SPOTDIFFUSE_PROP_COLOR: Int = 6

const val D2D1_SPOTDIFFUSE_PROP_KERNEL_UNIT_LENGTH: Int = 7

const val D2D1_SPOTDIFFUSE_PROP_SCALE_MODE: Int = 8

typealias D2D1_SPOTDIFFUSE_SCALE_MODE = Int

const val D2D1_SPOTDIFFUSE_SCALE_MODE_NEAREST_NEIGHBOR: Int = 0

const val D2D1_SPOTDIFFUSE_SCALE_MODE_LINEAR: Int = 1

const val D2D1_SPOTDIFFUSE_SCALE_MODE_CUBIC: Int = 2

const val D2D1_SPOTDIFFUSE_SCALE_MODE_MULTI_SAMPLE_LINEAR: Int = 3

const val D2D1_SPOTDIFFUSE_SCALE_MODE_ANISOTROPIC: Int = 4

const val D2D1_SPOTDIFFUSE_SCALE_MODE_HIGH_QUALITY_CUBIC: Int = 5

typealias D2D1_SPOTSPECULAR_PROP = Int

const val D2D1_SPOTSPECULAR_PROP_LIGHT_POSITION: Int = 0

const val D2D1_SPOTSPECULAR_PROP_POINTS_AT: Int = 1

const val D2D1_SPOTSPECULAR_PROP_FOCUS: Int = 2

const val D2D1_SPOTSPECULAR_PROP_LIMITING_CONE_ANGLE: Int = 3

const val D2D1_SPOTSPECULAR_PROP_SPECULAR_EXPONENT: Int = 4

const val D2D1_SPOTSPECULAR_PROP_SPECULAR_CONSTANT: Int = 5

const val D2D1_SPOTSPECULAR_PROP_SURFACE_SCALE: Int = 6

const val D2D1_SPOTSPECULAR_PROP_COLOR: Int = 7

const val D2D1_SPOTSPECULAR_PROP_KERNEL_UNIT_LENGTH: Int = 8

const val D2D1_SPOTSPECULAR_PROP_SCALE_MODE: Int = 9

typealias D2D1_SPOTSPECULAR_SCALE_MODE = Int

const val D2D1_SPOTSPECULAR_SCALE_MODE_NEAREST_NEIGHBOR: Int = 0

const val D2D1_SPOTSPECULAR_SCALE_MODE_LINEAR: Int = 1

const val D2D1_SPOTSPECULAR_SCALE_MODE_CUBIC: Int = 2

const val D2D1_SPOTSPECULAR_SCALE_MODE_MULTI_SAMPLE_LINEAR: Int = 3

const val D2D1_SPOTSPECULAR_SCALE_MODE_ANISOTROPIC: Int = 4

const val D2D1_SPOTSPECULAR_SCALE_MODE_HIGH_QUALITY_CUBIC: Int = 5

typealias D2D1_SPRITE_OPTIONS = Int

const val D2D1_SPRITE_OPTIONS_NONE: Int = 0

const val D2D1_SPRITE_OPTIONS_CLAMP_TO_SOURCE_RECTANGLE: Int = 1

typealias D2D1_STRAIGHTEN_PROP = Int

const val D2D1_STRAIGHTEN_PROP_ANGLE: Int = 0

const val D2D1_STRAIGHTEN_PROP_MAINTAIN_SIZE: Int = 1

const val D2D1_STRAIGHTEN_PROP_SCALE_MODE: Int = 2

typealias D2D1_STRAIGHTEN_SCALE_MODE = Int

const val D2D1_STRAIGHTEN_SCALE_MODE_NEAREST_NEIGHBOR: Int = 0

const val D2D1_STRAIGHTEN_SCALE_MODE_LINEAR: Int = 1

const val D2D1_STRAIGHTEN_SCALE_MODE_CUBIC: Int = 2

const val D2D1_STRAIGHTEN_SCALE_MODE_MULTI_SAMPLE_LINEAR: Int = 3

const val D2D1_STRAIGHTEN_SCALE_MODE_ANISOTROPIC: Int = 4

class D2D1_STROKE_STYLE_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var startCap: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var endCap: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dashCap: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var lineJoin: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var miterLimit: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var dashStyle: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dashOffset: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
}

class D2D1_STROKE_STYLE_PROPERTIES1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var startCap: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var endCap: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dashCap: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var lineJoin: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var miterLimit: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var dashStyle: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dashOffset: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
    var transformType: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

typealias D2D1_STROKE_TRANSFORM_TYPE = Int

const val D2D1_STROKE_TRANSFORM_TYPE_NORMAL: Int = 0

const val D2D1_STROKE_TRANSFORM_TYPE_FIXED: Int = 1

const val D2D1_STROKE_TRANSFORM_TYPE_HAIRLINE: Int = 2

typealias D2D1_SUBPROPERTY = Int

const val D2D1_SUBPROPERTY_DISPLAYNAME: Int = -2147483648

const val D2D1_SUBPROPERTY_ISREADONLY: Int = -2147483647

const val D2D1_SUBPROPERTY_MIN: Int = -2147483646

const val D2D1_SUBPROPERTY_MAX: Int = -2147483645

const val D2D1_SUBPROPERTY_DEFAULT: Int = -2147483644

const val D2D1_SUBPROPERTY_FIELDS: Int = -2147483643

const val D2D1_SUBPROPERTY_INDEX: Int = -2147483642

typealias D2D1_SVG_ASPECT_ALIGN = Int

const val D2D1_SVG_ASPECT_ALIGN_NONE: Int = 0

const val D2D1_SVG_ASPECT_ALIGN_X_MIN_Y_MIN: Int = 1

const val D2D1_SVG_ASPECT_ALIGN_X_MID_Y_MIN: Int = 2

const val D2D1_SVG_ASPECT_ALIGN_X_MAX_Y_MIN: Int = 3

const val D2D1_SVG_ASPECT_ALIGN_X_MIN_Y_MID: Int = 4

const val D2D1_SVG_ASPECT_ALIGN_X_MID_Y_MID: Int = 5

const val D2D1_SVG_ASPECT_ALIGN_X_MAX_Y_MID: Int = 6

const val D2D1_SVG_ASPECT_ALIGN_X_MIN_Y_MAX: Int = 7

const val D2D1_SVG_ASPECT_ALIGN_X_MID_Y_MAX: Int = 8

const val D2D1_SVG_ASPECT_ALIGN_X_MAX_Y_MAX: Int = 9

typealias D2D1_SVG_ASPECT_SCALING = Int

const val D2D1_SVG_ASPECT_SCALING_MEET: Int = 0

const val D2D1_SVG_ASPECT_SCALING_SLICE: Int = 1

typealias D2D1_SVG_ATTRIBUTE_POD_TYPE = Int

const val D2D1_SVG_ATTRIBUTE_POD_TYPE_FLOAT: Int = 0

const val D2D1_SVG_ATTRIBUTE_POD_TYPE_COLOR: Int = 1

const val D2D1_SVG_ATTRIBUTE_POD_TYPE_FILL_MODE: Int = 2

const val D2D1_SVG_ATTRIBUTE_POD_TYPE_DISPLAY: Int = 3

const val D2D1_SVG_ATTRIBUTE_POD_TYPE_OVERFLOW: Int = 4

const val D2D1_SVG_ATTRIBUTE_POD_TYPE_LINE_CAP: Int = 5

const val D2D1_SVG_ATTRIBUTE_POD_TYPE_LINE_JOIN: Int = 6

const val D2D1_SVG_ATTRIBUTE_POD_TYPE_VISIBILITY: Int = 7

const val D2D1_SVG_ATTRIBUTE_POD_TYPE_MATRIX: Int = 8

const val D2D1_SVG_ATTRIBUTE_POD_TYPE_UNIT_TYPE: Int = 9

const val D2D1_SVG_ATTRIBUTE_POD_TYPE_EXTEND_MODE: Int = 10

const val D2D1_SVG_ATTRIBUTE_POD_TYPE_PRESERVE_ASPECT_RATIO: Int = 11

const val D2D1_SVG_ATTRIBUTE_POD_TYPE_VIEWBOX: Int = 12

const val D2D1_SVG_ATTRIBUTE_POD_TYPE_LENGTH: Int = 13

typealias D2D1_SVG_ATTRIBUTE_STRING_TYPE = Int

const val D2D1_SVG_ATTRIBUTE_STRING_TYPE_SVG: Int = 0

const val D2D1_SVG_ATTRIBUTE_STRING_TYPE_ID: Int = 1

typealias D2D1_SVG_DISPLAY = Int

const val D2D1_SVG_DISPLAY_INLINE: Int = 0

const val D2D1_SVG_DISPLAY_NONE: Int = 1

class D2D1_SVG_LENGTH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var value: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var units: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias D2D1_SVG_LENGTH_UNITS = Int

const val D2D1_SVG_LENGTH_UNITS_NUMBER: Int = 0

const val D2D1_SVG_LENGTH_UNITS_PERCENTAGE: Int = 1

typealias D2D1_SVG_LINE_CAP = Int

const val D2D1_SVG_LINE_CAP_BUTT: Int = 0

const val D2D1_SVG_LINE_CAP_SQUARE: Int = 1

const val D2D1_SVG_LINE_CAP_ROUND: Int = 2

typealias D2D1_SVG_LINE_JOIN = Int

const val D2D1_SVG_LINE_JOIN_BEVEL: Int = 1

const val D2D1_SVG_LINE_JOIN_MITER: Int = 3

const val D2D1_SVG_LINE_JOIN_ROUND: Int = 2

typealias D2D1_SVG_OVERFLOW = Int

const val D2D1_SVG_OVERFLOW_VISIBLE: Int = 0

const val D2D1_SVG_OVERFLOW_HIDDEN: Int = 1

typealias D2D1_SVG_PAINT_TYPE = Int

const val D2D1_SVG_PAINT_TYPE_NONE: Int = 0

const val D2D1_SVG_PAINT_TYPE_COLOR: Int = 1

const val D2D1_SVG_PAINT_TYPE_CURRENT_COLOR: Int = 2

const val D2D1_SVG_PAINT_TYPE_URI: Int = 3

const val D2D1_SVG_PAINT_TYPE_URI_NONE: Int = 4

const val D2D1_SVG_PAINT_TYPE_URI_COLOR: Int = 5

const val D2D1_SVG_PAINT_TYPE_URI_CURRENT_COLOR: Int = 6

typealias D2D1_SVG_PATH_COMMAND = Int

const val D2D1_SVG_PATH_COMMAND_CLOSE_PATH: Int = 0

const val D2D1_SVG_PATH_COMMAND_MOVE_ABSOLUTE: Int = 1

const val D2D1_SVG_PATH_COMMAND_MOVE_RELATIVE: Int = 2

const val D2D1_SVG_PATH_COMMAND_LINE_ABSOLUTE: Int = 3

const val D2D1_SVG_PATH_COMMAND_LINE_RELATIVE: Int = 4

const val D2D1_SVG_PATH_COMMAND_CUBIC_ABSOLUTE: Int = 5

const val D2D1_SVG_PATH_COMMAND_CUBIC_RELATIVE: Int = 6

const val D2D1_SVG_PATH_COMMAND_QUADRADIC_ABSOLUTE: Int = 7

const val D2D1_SVG_PATH_COMMAND_QUADRADIC_RELATIVE: Int = 8

const val D2D1_SVG_PATH_COMMAND_ARC_ABSOLUTE: Int = 9

const val D2D1_SVG_PATH_COMMAND_ARC_RELATIVE: Int = 10

const val D2D1_SVG_PATH_COMMAND_HORIZONTAL_ABSOLUTE: Int = 11

const val D2D1_SVG_PATH_COMMAND_HORIZONTAL_RELATIVE: Int = 12

const val D2D1_SVG_PATH_COMMAND_VERTICAL_ABSOLUTE: Int = 13

const val D2D1_SVG_PATH_COMMAND_VERTICAL_RELATIVE: Int = 14

const val D2D1_SVG_PATH_COMMAND_CUBIC_SMOOTH_ABSOLUTE: Int = 15

const val D2D1_SVG_PATH_COMMAND_CUBIC_SMOOTH_RELATIVE: Int = 16

const val D2D1_SVG_PATH_COMMAND_QUADRADIC_SMOOTH_ABSOLUTE: Int = 17

const val D2D1_SVG_PATH_COMMAND_QUADRADIC_SMOOTH_RELATIVE: Int = 18

class D2D1_SVG_PRESERVE_ASPECT_RATIO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var defer: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var align: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var meetOrSlice: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias D2D1_SVG_UNIT_TYPE = Int

const val D2D1_SVG_UNIT_TYPE_USER_SPACE_ON_USE: Int = 0

const val D2D1_SVG_UNIT_TYPE_OBJECT_BOUNDING_BOX: Int = 1

class D2D1_SVG_VIEWBOX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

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
    var width: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var height: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

typealias D2D1_SVG_VISIBILITY = Int

const val D2D1_SVG_VISIBILITY_VISIBLE: Int = 0

const val D2D1_SVG_VISIBILITY_HIDDEN: Int = 1

typealias D2D1_SWEEP_DIRECTION = Int

const val D2D1_SWEEP_DIRECTION_COUNTER_CLOCKWISE: Int = 0

const val D2D1_SWEEP_DIRECTION_CLOCKWISE: Int = 1

typealias D2D1_TABLETRANSFER_PROP = Int

const val D2D1_TABLETRANSFER_PROP_RED_TABLE: Int = 0

const val D2D1_TABLETRANSFER_PROP_RED_DISABLE: Int = 1

const val D2D1_TABLETRANSFER_PROP_GREEN_TABLE: Int = 2

const val D2D1_TABLETRANSFER_PROP_GREEN_DISABLE: Int = 3

const val D2D1_TABLETRANSFER_PROP_BLUE_TABLE: Int = 4

const val D2D1_TABLETRANSFER_PROP_BLUE_DISABLE: Int = 5

const val D2D1_TABLETRANSFER_PROP_ALPHA_TABLE: Int = 6

const val D2D1_TABLETRANSFER_PROP_ALPHA_DISABLE: Int = 7

const val D2D1_TABLETRANSFER_PROP_CLAMP_OUTPUT: Int = 8

typealias D2D1_TEMPERATUREANDTINT_PROP = Int

const val D2D1_TEMPERATUREANDTINT_PROP_TEMPERATURE: Int = 0

const val D2D1_TEMPERATUREANDTINT_PROP_TINT: Int = 1

typealias D2D1_TEXT_ANTIALIAS_MODE = Int

const val D2D1_TEXT_ANTIALIAS_MODE_DEFAULT: Int = 0

const val D2D1_TEXT_ANTIALIAS_MODE_CLEARTYPE: Int = 1

const val D2D1_TEXT_ANTIALIAS_MODE_GRAYSCALE: Int = 2

const val D2D1_TEXT_ANTIALIAS_MODE_ALIASED: Int = 3

typealias D2D1_THREADING_MODE = Int

const val D2D1_THREADING_MODE_SINGLE_THREADED: Int = 0

const val D2D1_THREADING_MODE_MULTI_THREADED: Int = 1

typealias D2D1_TILE_PROP = Int

const val D2D1_TILE_PROP_RECT: Int = 0

typealias D2D1_TINT_PROP = Int

const val D2D1_TINT_PROP_COLOR: Int = 0

const val D2D1_TINT_PROP_CLAMP_OUTPUT: Int = 1

typealias D2D1_TRANSFORMED_IMAGE_SOURCE_OPTIONS = Int

const val D2D1_TRANSFORMED_IMAGE_SOURCE_OPTIONS_NONE: Int = 0

const val D2D1_TRANSFORMED_IMAGE_SOURCE_OPTIONS_DISABLE_DPI_SCALE: Int = 1

class D2D1_TRANSFORMED_IMAGE_SOURCE_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var orientation: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var scaleX: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var scaleY: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var interpolationMode: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var options: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class D2D1_TRIANGLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val point1: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(0L)
    val point2: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(8L)
    val point3: windows.win32.graphics.direct2d.common.D2D_POINT_2F get() = memberAt(16L)
}

typealias D2D1_TURBULENCE_PROP = Int

const val D2D1_TURBULENCE_PROP_OFFSET: Int = 0

const val D2D1_TURBULENCE_PROP_SIZE: Int = 1

const val D2D1_TURBULENCE_PROP_BASE_FREQUENCY: Int = 2

const val D2D1_TURBULENCE_PROP_NUM_OCTAVES: Int = 3

const val D2D1_TURBULENCE_PROP_SEED: Int = 4

const val D2D1_TURBULENCE_PROP_NOISE: Int = 5

const val D2D1_TURBULENCE_PROP_STITCHABLE: Int = 6

typealias D2D1_UNIT_MODE = Int

const val D2D1_UNIT_MODE_DIPS: Int = 0

const val D2D1_UNIT_MODE_PIXELS: Int = 1

class D2D1_VERTEX_BUFFER_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var inputCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var usage: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var byteWidth: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias D2D1_VERTEX_OPTIONS = Int

const val D2D1_VERTEX_OPTIONS_NONE: Int = 0

const val D2D1_VERTEX_OPTIONS_DO_NOT_CLEAR: Int = 1

const val D2D1_VERTEX_OPTIONS_USE_DEPTH_BUFFER: Int = 2

const val D2D1_VERTEX_OPTIONS_ASSUME_NO_OVERLAP: Int = 4

class D2D1_VERTEX_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var startVertex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var vertexCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias D2D1_VERTEX_USAGE = Int

const val D2D1_VERTEX_USAGE_STATIC: Int = 0

const val D2D1_VERTEX_USAGE_DYNAMIC: Int = 1

typealias D2D1_VIGNETTE_PROP = Int

const val D2D1_VIGNETTE_PROP_COLOR: Int = 0

const val D2D1_VIGNETTE_PROP_TRANSITION_SIZE: Int = 1

const val D2D1_VIGNETTE_PROP_STRENGTH: Int = 2

typealias D2D1_WHITELEVELADJUSTMENT_PROP = Int

const val D2D1_WHITELEVELADJUSTMENT_PROP_INPUT_WHITE_LEVEL: Int = 0

const val D2D1_WHITELEVELADJUSTMENT_PROP_OUTPUT_WHITE_LEVEL: Int = 1

typealias D2D1_WINDOW_STATE = Int

const val D2D1_WINDOW_STATE_NONE: Int = 0

const val D2D1_WINDOW_STATE_OCCLUDED: Int = 1

typealias D2D1_YCBCR_CHROMA_SUBSAMPLING = Int

const val D2D1_YCBCR_CHROMA_SUBSAMPLING_AUTO: Int = 0

const val D2D1_YCBCR_CHROMA_SUBSAMPLING_420: Int = 1

const val D2D1_YCBCR_CHROMA_SUBSAMPLING_422: Int = 2

const val D2D1_YCBCR_CHROMA_SUBSAMPLING_444: Int = 3

const val D2D1_YCBCR_CHROMA_SUBSAMPLING_440: Int = 4

typealias D2D1_YCBCR_INTERPOLATION_MODE = Int

const val D2D1_YCBCR_INTERPOLATION_MODE_NEAREST_NEIGHBOR: Int = 0

const val D2D1_YCBCR_INTERPOLATION_MODE_LINEAR: Int = 1

const val D2D1_YCBCR_INTERPOLATION_MODE_CUBIC: Int = 2

const val D2D1_YCBCR_INTERPOLATION_MODE_MULTI_SAMPLE_LINEAR: Int = 3

const val D2D1_YCBCR_INTERPOLATION_MODE_ANISOTROPIC: Int = 4

const val D2D1_YCBCR_INTERPOLATION_MODE_HIGH_QUALITY_CUBIC: Int = 5

typealias D2D1_YCBCR_PROP = Int

const val D2D1_YCBCR_PROP_CHROMA_SUBSAMPLING: Int = 0

const val D2D1_YCBCR_PROP_TRANSFORM_MATRIX: Int = 1

const val D2D1_YCBCR_PROP_INTERPOLATION_MODE: Int = 2

private fun abiID2D1AnalysisTransform_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class ID2D1AnalysisTransform(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ProcessAnalysisResults(analysisData: CPointer<*>?, analysisDataCount: UInt): Int = checkHresult(abiID2D1AnalysisTransform_3(ptr, analysisData, analysisDataCount))
    fun ProcessAnalysisResults(analysisData: CValuesRef<*>?, analysisDataCount: UInt): Int = memScoped { ProcessAnalysisResults(analysisData?.getPointer(this), analysisDataCount) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x359dc30u, 0x95e6u, 0x4568u, 0x905527720d130e93uL)
    }
}

interface ID2D1AnalysisTransformImpl {
    fun ProcessAnalysisResults(analysisData: COpaquePointer?, analysisDataCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x359dc30u, 0x95e6u, 0x4568u, 0x905527720d130e93uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x359dc30u, 0x95e6u, 0x4568u, 0x905527720d130e93uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ID2D1AnalysisTransformImpl).ProcessAnalysisResults(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1Bitmap_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1Bitmap_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID2D1Bitmap_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID2D1Bitmap_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

open class ID2D1Bitmap(ptr: COpaquePointer) : ID2D1Image(ptr) {
    fun GetDpi(dpiX: CPointer<*>?, dpiY: CPointer<*>?): Unit = abiID2D1Bitmap_7(ptr, dpiX, dpiY)
    fun GetDpi(dpiX: CValuesRef<*>?, dpiY: CValuesRef<*>?): Unit = memScoped { GetDpi(dpiX?.getPointer(this), dpiY?.getPointer(this)) }
    fun CopyFromBitmap(destPoint: CPointer<*>?, bitmap: CPointer<*>?, srcRect: CPointer<*>?): Int = checkHresult(abiID2D1Bitmap_8(ptr, destPoint, bitmap, srcRect))
    fun CopyFromBitmap(destPoint: CValuesRef<*>?, bitmap: CValuesRef<*>?, srcRect: CValuesRef<*>?): Int = memScoped { CopyFromBitmap(destPoint?.getPointer(this), bitmap?.getPointer(this), srcRect?.getPointer(this)) }
    fun CopyFromRenderTarget(destPoint: CPointer<*>?, renderTarget: CPointer<*>?, srcRect: CPointer<*>?): Int = checkHresult(abiID2D1Bitmap_9(ptr, destPoint, renderTarget, srcRect))
    fun CopyFromRenderTarget(destPoint: CValuesRef<*>?, renderTarget: CValuesRef<*>?, srcRect: CValuesRef<*>?): Int = memScoped { CopyFromRenderTarget(destPoint?.getPointer(this), renderTarget?.getPointer(this), srcRect?.getPointer(this)) }
    fun CopyFromMemory(dstRect: CPointer<*>?, srcData: CPointer<*>?, pitch: UInt): Int = checkHresult(abiID2D1Bitmap_10(ptr, dstRect, srcData, pitch))
    fun CopyFromMemory(dstRect: CValuesRef<*>?, srcData: CValuesRef<*>?, pitch: UInt): Int = memScoped { CopyFromMemory(dstRect?.getPointer(this), srcData?.getPointer(this), pitch) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2296057u, 0xea42u, 0x4099u, 0x983b539fb6505426uL)
    }
}

interface ID2D1BitmapImpl : ID2D1ImageImpl {
    fun CopyFromBitmap(destPoint: COpaquePointer?, bitmap: COpaquePointer?, srcRect: COpaquePointer?): Int
    fun CopyFromRenderTarget(destPoint: COpaquePointer?, renderTarget: COpaquePointer?, srcRect: COpaquePointer?): Int
    fun CopyFromMemory(dstRect: COpaquePointer?, srcData: COpaquePointer?, pitch: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2296057u, 0xea42u, 0x4099u, 0x983b539fb6505426uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa2296057u, 0xea42u, 0x4099u, 0x983b539fb6505426uL), guidOf(0x65019f75u, 0x8da2u, 0x497cu, 0xb32cdfa34e48ede6uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapImpl).CopyFromBitmap(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapImpl).CopyFromRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1BitmapImpl).CopyFromMemory(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiID2D1Bitmap1_11(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 11).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1Bitmap1_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1Bitmap1_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1Bitmap1_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiID2D1Bitmap1_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID2D1Bitmap1(ptr: COpaquePointer) : ID2D1Bitmap(ptr) {
    fun GetColorContext(colorContext: CPointer<*>?): Unit = abiID2D1Bitmap1_11(ptr, colorContext)
    fun GetColorContext(colorContext: CValuesRef<*>?): Unit = memScoped { GetColorContext(colorContext?.getPointer(this)) }
    fun GetOptions(): Int = abiID2D1Bitmap1_12(ptr)
    fun GetSurface(dxgiSurface: CPointer<*>?): Int = checkHresult(abiID2D1Bitmap1_13(ptr, dxgiSurface))
    fun GetSurface(dxgiSurface: CValuesRef<*>?): Int = memScoped { GetSurface(dxgiSurface?.getPointer(this)) }
    fun Map(options: Int, mappedRect: CPointer<*>?): Int = checkHresult(abiID2D1Bitmap1_14(ptr, options, mappedRect))
    fun Map(options: Int, mappedRect: CValuesRef<*>?): Int = memScoped { Map(options, mappedRect?.getPointer(this)) }
    fun Unmap(): Int = checkHresult(abiID2D1Bitmap1_15(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa898a84cu, 0x3873u, 0x4588u, 0xb08bebbf978df041uL)
    }
}

interface ID2D1Bitmap1Impl : ID2D1BitmapImpl {
    fun GetOptions(): Int
    fun GetSurface(dxgiSurface: COpaquePointer?): Int
    fun Map(options: Int, mappedRect: COpaquePointer?): Int
    fun Unmap(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa898a84cu, 0x3873u, 0x4588u, 0xb08bebbf978df041uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa898a84cu, 0x3873u, 0x4588u, 0xb08bebbf978df041uL), guidOf(0xa2296057u, 0xea42u, 0x4099u, 0x983b539fb6505426uL), guidOf(0x65019f75u, 0x8da2u, 0x497cu, 0xb32cdfa34e48ede6uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Bitmap1Impl).CopyFromBitmap(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Bitmap1Impl).CopyFromRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1Bitmap1Impl).CopyFromMemory(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1Bitmap1Impl).GetOptions() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Bitmap1Impl).GetSurface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Bitmap1Impl).Map(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1Bitmap1Impl).Unmap() } },
            ))
        }
    }
}

private fun abiID2D1BitmapBrush_8(self: COpaquePointer?, a0: Int): Unit = method(self, 8).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1BitmapBrush_9(self: COpaquePointer?, a0: Int): Unit = method(self, 9).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1BitmapBrush_10(self: COpaquePointer?, a0: Int): Unit = method(self, 10).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1BitmapBrush_11(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 11).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1BitmapBrush_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1BitmapBrush_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1BitmapBrush_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1BitmapBrush_15(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 15).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1BitmapBrush(ptr: COpaquePointer) : ID2D1Brush(ptr) {
    fun SetExtendModeX(extendModeX: Int): Unit = abiID2D1BitmapBrush_8(ptr, extendModeX)
    fun SetExtendModeY(extendModeY: Int): Unit = abiID2D1BitmapBrush_9(ptr, extendModeY)
    fun SetInterpolationMode(interpolationMode: Int): Unit = abiID2D1BitmapBrush_10(ptr, interpolationMode)
    fun SetBitmap(bitmap: CPointer<*>?): Unit = abiID2D1BitmapBrush_11(ptr, bitmap)
    fun SetBitmap(bitmap: CValuesRef<*>?): Unit = memScoped { SetBitmap(bitmap?.getPointer(this)) }
    fun GetExtendModeX(): Int = abiID2D1BitmapBrush_12(ptr)
    fun GetExtendModeY(): Int = abiID2D1BitmapBrush_13(ptr)
    fun GetInterpolationMode(): Int = abiID2D1BitmapBrush_14(ptr)
    fun GetBitmap(bitmap: CPointer<*>?): Unit = abiID2D1BitmapBrush_15(ptr, bitmap)
    fun GetBitmap(bitmap: CValuesRef<*>?): Unit = memScoped { GetBitmap(bitmap?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906aau, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1BitmapBrushImpl : ID2D1BrushImpl {
    fun GetExtendModeX(): Int
    fun GetExtendModeY(): Int
    fun GetInterpolationMode(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906aau, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd906aau, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd906a8u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapBrushImpl).GetExtendModeX() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapBrushImpl).GetExtendModeY() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapBrushImpl).GetInterpolationMode() } },
                null,
            ))
        }
    }
}

private fun abiID2D1BitmapBrush1_16(self: COpaquePointer?, a0: Int): Unit = method(self, 16).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1BitmapBrush1_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID2D1BitmapBrush1(ptr: COpaquePointer) : ID2D1BitmapBrush(ptr) {
    fun SetInterpolationMode1(interpolationMode: Int): Unit = abiID2D1BitmapBrush1_16(ptr, interpolationMode)
    fun GetInterpolationMode1(): Int = abiID2D1BitmapBrush1_17(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41343a53u, 0xe41au, 0x49a2u, 0x91cd21793bbb62e5uL)
    }
}

interface ID2D1BitmapBrush1Impl : ID2D1BitmapBrushImpl {
    fun GetInterpolationMode1(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41343a53u, 0xe41au, 0x49a2u, 0x91cd21793bbb62e5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x41343a53u, 0xe41au, 0x49a2u, 0x91cd21793bbb62e5uL), guidOf(0x2cd906aau, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd906a8u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapBrush1Impl).GetExtendModeX() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapBrush1Impl).GetExtendModeY() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapBrush1Impl).GetInterpolationMode() } },
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapBrush1Impl).GetInterpolationMode1() } },
            ))
        }
    }
}

private fun abiID2D1BitmapRenderTarget_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID2D1BitmapRenderTarget(ptr: COpaquePointer) : ID2D1RenderTarget(ptr) {
    fun GetBitmap(bitmap: CPointer<*>?): Int = checkHresult(abiID2D1BitmapRenderTarget_57(ptr, bitmap))
    fun GetBitmap(bitmap: CValuesRef<*>?): Int = memScoped { GetBitmap(bitmap?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd90695u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1BitmapRenderTargetImpl : ID2D1RenderTargetImpl {
    fun GetBitmap(bitmap: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd90695u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd90695u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90694u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapRenderTargetImpl).CreateBitmapFromWicBitmap(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapRenderTargetImpl).CreateSharedBitmap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapRenderTargetImpl).CreateBitmapBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapRenderTargetImpl).CreateSolidColorBrush(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapRenderTargetImpl).CreateGradientStopCollection(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapRenderTargetImpl).CreateLinearGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapRenderTargetImpl).CreateRadialGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapRenderTargetImpl).CreateCompatibleRenderTarget(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapRenderTargetImpl).CreateLayer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapRenderTargetImpl).CreateMesh(a0) } },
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
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapRenderTargetImpl).GetAntialiasMode() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapRenderTargetImpl).GetTextAntialiasMode() } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapRenderTargetImpl).Flush(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapRenderTargetImpl).EndDraw(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapRenderTargetImpl).IsSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1BitmapRenderTargetImpl).GetBitmap(a0) } },
            ))
        }
    }
}

private fun abiID2D1BlendTransform_6(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 6).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1BlendTransform_7(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1BlendTransform(ptr: COpaquePointer) : ID2D1ConcreteTransform(ptr) {
    fun SetDescription(description: CPointer<*>?): Unit = abiID2D1BlendTransform_6(ptr, description)
    fun SetDescription(description: CValuesRef<*>?): Unit = memScoped { SetDescription(description?.getPointer(this)) }
    fun GetDescription(description: CPointer<*>?): Unit = abiID2D1BlendTransform_7(ptr, description)
    fun GetDescription(description: CValuesRef<*>?): Unit = memScoped { GetDescription(description?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63ac0b32u, 0xba44u, 0x450fu, 0x88067f4ca1ff2f1buL)
    }
}

interface ID2D1BlendTransformImpl : ID2D1ConcreteTransformImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63ac0b32u, 0xba44u, 0x450fu, 0x88067f4ca1ff2f1buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x63ac0b32u, 0xba44u, 0x450fu, 0x88067f4ca1ff2f1buL), guidOf(0x1a799d8au, 0x69f7u, 0x4e4cu, 0x9fed437ccc6684ccuL), guidOf(0xb2efe1e7u, 0x729fu, 0x4102u, 0x949f505fa21bf666uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ID2D1BlendTransformImpl).SetOutputBuffer(a0, a1) } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiID2D1BorderTransform_6(self: COpaquePointer?, a0: Int): Unit = method(self, 6).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1BorderTransform_7(self: COpaquePointer?, a0: Int): Unit = method(self, 7).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1BorderTransform_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1BorderTransform_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID2D1BorderTransform(ptr: COpaquePointer) : ID2D1ConcreteTransform(ptr) {
    fun SetExtendModeX(extendMode: Int): Unit = abiID2D1BorderTransform_6(ptr, extendMode)
    fun SetExtendModeY(extendMode: Int): Unit = abiID2D1BorderTransform_7(ptr, extendMode)
    fun GetExtendModeX(): Int = abiID2D1BorderTransform_8(ptr)
    fun GetExtendModeY(): Int = abiID2D1BorderTransform_9(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4998735cu, 0x3a19u, 0x473cu, 0x9781656847e3a347uL)
    }
}

interface ID2D1BorderTransformImpl : ID2D1ConcreteTransformImpl {
    fun GetExtendModeX(): Int
    fun GetExtendModeY(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4998735cu, 0x3a19u, 0x473cu, 0x9781656847e3a347uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4998735cu, 0x3a19u, 0x473cu, 0x9781656847e3a347uL), guidOf(0x1a799d8au, 0x69f7u, 0x4e4cu, 0x9fed437ccc6684ccuL), guidOf(0xb2efe1e7u, 0x729fu, 0x4102u, 0x949f505fa21bf666uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ID2D1BorderTransformImpl).SetOutputBuffer(a0, a1) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1BorderTransformImpl).GetExtendModeX() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1BorderTransformImpl).GetExtendModeY() } },
            ))
        }
    }
}

private fun abiID2D1BoundsAdjustmentTransform_4(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 4).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1BoundsAdjustmentTransform_5(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 5).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1BoundsAdjustmentTransform(ptr: COpaquePointer) : ID2D1TransformNode(ptr) {
    fun SetOutputBounds(outputBounds: CPointer<*>?): Unit = abiID2D1BoundsAdjustmentTransform_4(ptr, outputBounds)
    fun SetOutputBounds(outputBounds: CValuesRef<*>?): Unit = memScoped { SetOutputBounds(outputBounds?.getPointer(this)) }
    fun GetOutputBounds(outputBounds: CPointer<*>?): Unit = abiID2D1BoundsAdjustmentTransform_5(ptr, outputBounds)
    fun GetOutputBounds(outputBounds: CValuesRef<*>?): Unit = memScoped { GetOutputBounds(outputBounds?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90f732e2u, 0x5092u, 0x4606u, 0xa8198651970baccduL)
    }
}

interface ID2D1BoundsAdjustmentTransformImpl : ID2D1TransformNodeImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90f732e2u, 0x5092u, 0x4606u, 0xa8198651970baccduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x90f732e2u, 0x5092u, 0x4606u, 0xa8198651970baccduL), guidOf(0xb2efe1e7u, 0x729fu, 0x4102u, 0x949f505fa21bf666uL)), listOf(
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiID2D1Brush_4(self: COpaquePointer?, a0: Float): Unit = method(self, 4).toCPointer<CFunction<(Long, Float) -> Unit>>()!!(address(self), a0)

private fun abiID2D1Brush_5(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 5).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1Brush_6(self: COpaquePointer?): Float = method(self, 6).toCPointer<CFunction<(Long) -> Float>>()!!(address(self))

private fun abiID2D1Brush_7(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1Brush(ptr: COpaquePointer) : ID2D1Resource(ptr) {
    fun SetOpacity(opacity: Float): Unit = abiID2D1Brush_4(ptr, opacity)
    fun SetTransform(transform: CPointer<*>?): Unit = abiID2D1Brush_5(ptr, transform)
    fun SetTransform(transform: CValuesRef<*>?): Unit = memScoped { SetTransform(transform?.getPointer(this)) }
    fun GetOpacity(): Float = abiID2D1Brush_6(ptr)
    fun GetTransform(transform: CPointer<*>?): Unit = abiID2D1Brush_7(ptr, transform)
    fun GetTransform(transform: CValuesRef<*>?): Unit = memScoped { GetTransform(transform?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906a8u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1BrushImpl : ID2D1ResourceImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906a8u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd906a8u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiID2D1ColorContext_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1ColorContext_5(self: COpaquePointer?): UInt = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID2D1ColorContext_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class ID2D1ColorContext(ptr: COpaquePointer) : ID2D1Resource(ptr) {
    fun GetColorSpace(): Int = abiID2D1ColorContext_4(ptr)
    fun GetProfileSize(): UInt = abiID2D1ColorContext_5(ptr)
    fun GetProfile(profile: CPointer<*>?, profileSize: UInt): Int = checkHresult(abiID2D1ColorContext_6(ptr, profile, profileSize))
    fun GetProfile(profile: CValuesRef<*>?, profileSize: UInt): Int = memScoped { GetProfile(profile?.getPointer(this), profileSize) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c4820bbu, 0x5771u, 0x4518u, 0xa5812fe4dd0ec657uL)
    }
}

interface ID2D1ColorContextImpl : ID2D1ResourceImpl {
    fun GetColorSpace(): Int
    fun GetProfile(profile: COpaquePointer?, profileSize: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c4820bbu, 0x5771u, 0x4518u, 0xa5812fe4dd0ec657uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1c4820bbu, 0x5771u, 0x4518u, 0xa5812fe4dd0ec657uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1ColorContextImpl).GetColorSpace() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ID2D1ColorContextImpl).GetProfile(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1ColorContext1_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1ColorContext1_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1ColorContext1_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID2D1ColorContext1(ptr: COpaquePointer) : ID2D1ColorContext(ptr) {
    fun GetColorContextType(): Int = abiID2D1ColorContext1_7(ptr)
    fun GetDXGIColorSpace(): Int = abiID2D1ColorContext1_8(ptr)
    fun GetSimpleColorProfile(simpleProfile: CPointer<*>?): Int = checkHresult(abiID2D1ColorContext1_9(ptr, simpleProfile))
    fun GetSimpleColorProfile(simpleProfile: CValuesRef<*>?): Int = memScoped { GetSimpleColorProfile(simpleProfile?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ab42875u, 0xc57fu, 0x4be9u, 0xbd859cd78d6f55eeuL)
    }
}

interface ID2D1ColorContext1Impl : ID2D1ColorContextImpl {
    fun GetColorContextType(): Int
    fun GetDXGIColorSpace(): Int
    fun GetSimpleColorProfile(simpleProfile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ab42875u, 0xc57fu, 0x4be9u, 0xbd859cd78d6f55eeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1ab42875u, 0xc57fu, 0x4be9u, 0xbd859cd78d6f55eeuL), guidOf(0x1c4820bbu, 0x5771u, 0x4518u, 0xa5812fe4dd0ec657uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1ColorContext1Impl).GetColorSpace() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ID2D1ColorContext1Impl).GetProfile(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1ColorContext1Impl).GetColorContextType() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1ColorContext1Impl).GetDXGIColorSpace() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1ColorContext1Impl).GetSimpleColorProfile(a0) } },
            ))
        }
    }
}

private fun abiID2D1CommandList_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1CommandList_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID2D1CommandList(ptr: COpaquePointer) : ID2D1Image(ptr) {
    fun Stream(sink: CPointer<*>?): Int = checkHresult(abiID2D1CommandList_4(ptr, sink))
    fun Stream(sink: CValuesRef<*>?): Int = memScoped { Stream(sink?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiID2D1CommandList_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4f34a19u, 0x2383u, 0x4d76u, 0x94f6ec343657c3dcuL)
    }
}

interface ID2D1CommandListImpl : ID2D1ImageImpl {
    fun Stream(sink: COpaquePointer?): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4f34a19u, 0x2383u, 0x4d76u, 0x94f6ec343657c3dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb4f34a19u, 0x2383u, 0x4d76u, 0x94f6ec343657c3dcuL), guidOf(0x65019f75u, 0x8da2u, 0x497cu, 0xb32cdfa34e48ede6uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandListImpl).Stream(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandListImpl).Close() } },
            ))
        }
    }
}

private fun abiID2D1CommandSink_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1CommandSink_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1CommandSink_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiID2D1CommandSink_6(self: COpaquePointer?, a0: ULong, a1: ULong): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong())

private fun abiID2D1CommandSink_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiID2D1CommandSink_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1CommandSink_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1CommandSink_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiID2D1CommandSink_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiID2D1CommandSink_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1CommandSink_13(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a1), address(a2), address(a3), a4) }

private fun abiID2D1CommandSink_14(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a1: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a2: CPointer<*>?, a3: Float, a4: CPointer<*>?): Int = memScoped { method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Float, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), byValue(a1.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a2), a3, address(a4)) }

private fun abiID2D1CommandSink_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Float, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Float, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiID2D1CommandSink_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Float, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Float, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiID2D1CommandSink_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Float, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Float, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, address(a4), address(a5))

private fun abiID2D1CommandSink_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, a4)

private fun abiID2D1CommandSink_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1CommandSink_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1CommandSink_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiID2D1CommandSink_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID2D1CommandSink_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1CommandSink_24(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiID2D1CommandSink_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1CommandSink_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1CommandSink_27(self: COpaquePointer?): Int = method(self, 27).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID2D1CommandSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BeginDraw(): Int = checkHresult(abiID2D1CommandSink_3(ptr))
    fun EndDraw(): Int = checkHresult(abiID2D1CommandSink_4(ptr))
    fun SetAntialiasMode(antialiasMode: Int): Int = checkHresult(abiID2D1CommandSink_5(ptr, antialiasMode))
    fun SetTags(tag1: ULong, tag2: ULong): Int = checkHresult(abiID2D1CommandSink_6(ptr, tag1, tag2))
    fun SetTextAntialiasMode(textAntialiasMode: Int): Int = checkHresult(abiID2D1CommandSink_7(ptr, textAntialiasMode))
    fun SetTextRenderingParams(textRenderingParams: CPointer<*>?): Int = checkHresult(abiID2D1CommandSink_8(ptr, textRenderingParams))
    fun SetTextRenderingParams(textRenderingParams: CValuesRef<*>?): Int = memScoped { SetTextRenderingParams(textRenderingParams?.getPointer(this)) }
    fun SetTransform(transform: CPointer<*>?): Int = checkHresult(abiID2D1CommandSink_9(ptr, transform))
    fun SetTransform(transform: CValuesRef<*>?): Int = memScoped { SetTransform(transform?.getPointer(this)) }
    fun SetPrimitiveBlend(primitiveBlend: Int): Int = checkHresult(abiID2D1CommandSink_10(ptr, primitiveBlend))
    fun SetUnitMode(unitMode: Int): Int = checkHresult(abiID2D1CommandSink_11(ptr, unitMode))
    fun Clear(color: CPointer<*>?): Int = checkHresult(abiID2D1CommandSink_12(ptr, color))
    fun Clear(color: CValuesRef<*>?): Int = memScoped { Clear(color?.getPointer(this)) }
    fun DrawGlyphRun(baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CPointer<*>?, glyphRunDescription: CPointer<*>?, foregroundBrush: CPointer<*>?, measuringMode: Int): Int = checkHresult(abiID2D1CommandSink_13(ptr, baselineOrigin, glyphRun, glyphRunDescription, foregroundBrush, measuringMode))
    fun DrawGlyphRun(baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CValuesRef<*>?, glyphRunDescription: CValuesRef<*>?, foregroundBrush: CValuesRef<*>?, measuringMode: Int): Int = memScoped { DrawGlyphRun(baselineOrigin, glyphRun?.getPointer(this), glyphRunDescription?.getPointer(this), foregroundBrush?.getPointer(this), measuringMode) }
    fun DrawLine(point0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, point1: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, brush: CPointer<*>?, strokeWidth: Float, strokeStyle: CPointer<*>?): Int = checkHresult(abiID2D1CommandSink_14(ptr, point0, point1, brush, strokeWidth, strokeStyle))
    fun DrawLine(point0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, point1: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, brush: CValuesRef<*>?, strokeWidth: Float, strokeStyle: CValuesRef<*>?): Int = memScoped { DrawLine(point0, point1, brush?.getPointer(this), strokeWidth, strokeStyle?.getPointer(this)) }
    fun DrawGeometry(geometry: CPointer<*>?, brush: CPointer<*>?, strokeWidth: Float, strokeStyle: CPointer<*>?): Int = checkHresult(abiID2D1CommandSink_15(ptr, geometry, brush, strokeWidth, strokeStyle))
    fun DrawGeometry(geometry: CValuesRef<*>?, brush: CValuesRef<*>?, strokeWidth: Float, strokeStyle: CValuesRef<*>?): Int = memScoped { DrawGeometry(geometry?.getPointer(this), brush?.getPointer(this), strokeWidth, strokeStyle?.getPointer(this)) }
    fun DrawRectangle(rect: CPointer<*>?, brush: CPointer<*>?, strokeWidth: Float, strokeStyle: CPointer<*>?): Int = checkHresult(abiID2D1CommandSink_16(ptr, rect, brush, strokeWidth, strokeStyle))
    fun DrawRectangle(rect: CValuesRef<*>?, brush: CValuesRef<*>?, strokeWidth: Float, strokeStyle: CValuesRef<*>?): Int = memScoped { DrawRectangle(rect?.getPointer(this), brush?.getPointer(this), strokeWidth, strokeStyle?.getPointer(this)) }
    fun DrawBitmap(bitmap: CPointer<*>?, destinationRectangle: CPointer<*>?, opacity: Float, interpolationMode: Int, sourceRectangle: CPointer<*>?, perspectiveTransform: CPointer<*>?): Int = checkHresult(abiID2D1CommandSink_17(ptr, bitmap, destinationRectangle, opacity, interpolationMode, sourceRectangle, perspectiveTransform))
    fun DrawBitmap(bitmap: CValuesRef<*>?, destinationRectangle: CValuesRef<*>?, opacity: Float, interpolationMode: Int, sourceRectangle: CValuesRef<*>?, perspectiveTransform: CValuesRef<*>?): Int = memScoped { DrawBitmap(bitmap?.getPointer(this), destinationRectangle?.getPointer(this), opacity, interpolationMode, sourceRectangle?.getPointer(this), perspectiveTransform?.getPointer(this)) }
    fun DrawImage(image: CPointer<*>?, targetOffset: CPointer<*>?, imageRectangle: CPointer<*>?, interpolationMode: Int, compositeMode: Int): Int = checkHresult(abiID2D1CommandSink_18(ptr, image, targetOffset, imageRectangle, interpolationMode, compositeMode))
    fun DrawImage(image: CValuesRef<*>?, targetOffset: CValuesRef<*>?, imageRectangle: CValuesRef<*>?, interpolationMode: Int, compositeMode: Int): Int = memScoped { DrawImage(image?.getPointer(this), targetOffset?.getPointer(this), imageRectangle?.getPointer(this), interpolationMode, compositeMode) }
    fun DrawGdiMetafile(gdiMetafile: CPointer<*>?, targetOffset: CPointer<*>?): Int = checkHresult(abiID2D1CommandSink_19(ptr, gdiMetafile, targetOffset))
    fun DrawGdiMetafile(gdiMetafile: CValuesRef<*>?, targetOffset: CValuesRef<*>?): Int = memScoped { DrawGdiMetafile(gdiMetafile?.getPointer(this), targetOffset?.getPointer(this)) }
    fun FillMesh(mesh: CPointer<*>?, brush: CPointer<*>?): Int = checkHresult(abiID2D1CommandSink_20(ptr, mesh, brush))
    fun FillMesh(mesh: CValuesRef<*>?, brush: CValuesRef<*>?): Int = memScoped { FillMesh(mesh?.getPointer(this), brush?.getPointer(this)) }
    fun FillOpacityMask(opacityMask: CPointer<*>?, brush: CPointer<*>?, destinationRectangle: CPointer<*>?, sourceRectangle: CPointer<*>?): Int = checkHresult(abiID2D1CommandSink_21(ptr, opacityMask, brush, destinationRectangle, sourceRectangle))
    fun FillOpacityMask(opacityMask: CValuesRef<*>?, brush: CValuesRef<*>?, destinationRectangle: CValuesRef<*>?, sourceRectangle: CValuesRef<*>?): Int = memScoped { FillOpacityMask(opacityMask?.getPointer(this), brush?.getPointer(this), destinationRectangle?.getPointer(this), sourceRectangle?.getPointer(this)) }
    fun FillGeometry(geometry: CPointer<*>?, brush: CPointer<*>?, opacityBrush: CPointer<*>?): Int = checkHresult(abiID2D1CommandSink_22(ptr, geometry, brush, opacityBrush))
    fun FillGeometry(geometry: CValuesRef<*>?, brush: CValuesRef<*>?, opacityBrush: CValuesRef<*>?): Int = memScoped { FillGeometry(geometry?.getPointer(this), brush?.getPointer(this), opacityBrush?.getPointer(this)) }
    fun FillRectangle(rect: CPointer<*>?, brush: CPointer<*>?): Int = checkHresult(abiID2D1CommandSink_23(ptr, rect, brush))
    fun FillRectangle(rect: CValuesRef<*>?, brush: CValuesRef<*>?): Int = memScoped { FillRectangle(rect?.getPointer(this), brush?.getPointer(this)) }
    fun PushAxisAlignedClip(clipRect: CPointer<*>?, antialiasMode: Int): Int = checkHresult(abiID2D1CommandSink_24(ptr, clipRect, antialiasMode))
    fun PushAxisAlignedClip(clipRect: CValuesRef<*>?, antialiasMode: Int): Int = memScoped { PushAxisAlignedClip(clipRect?.getPointer(this), antialiasMode) }
    fun PushLayer(layerParameters1: CPointer<*>?, layer: CPointer<*>?): Int = checkHresult(abiID2D1CommandSink_25(ptr, layerParameters1, layer))
    fun PushLayer(layerParameters1: CValuesRef<*>?, layer: CValuesRef<*>?): Int = memScoped { PushLayer(layerParameters1?.getPointer(this), layer?.getPointer(this)) }
    fun PopAxisAlignedClip(): Int = checkHresult(abiID2D1CommandSink_26(ptr))
    fun PopLayer(): Int = checkHresult(abiID2D1CommandSink_27(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54d7898au, 0xa061u, 0x40a7u, 0xbec7e465bcba2c4fuL)
    }
}

interface ID2D1CommandSinkImpl {
    fun BeginDraw(): Int
    fun EndDraw(): Int
    fun SetAntialiasMode(antialiasMode: Int): Int
    fun SetTags(tag1: ULong, tag2: ULong): Int
    fun SetTextAntialiasMode(textAntialiasMode: Int): Int
    fun SetTextRenderingParams(textRenderingParams: COpaquePointer?): Int
    fun SetTransform(transform: COpaquePointer?): Int
    fun SetPrimitiveBlend(primitiveBlend: Int): Int
    fun SetUnitMode(unitMode: Int): Int
    fun Clear(color: COpaquePointer?): Int
    fun DrawGeometry(geometry: COpaquePointer?, brush: COpaquePointer?, strokeWidth: Float, strokeStyle: COpaquePointer?): Int
    fun DrawRectangle(rect: COpaquePointer?, brush: COpaquePointer?, strokeWidth: Float, strokeStyle: COpaquePointer?): Int
    fun DrawBitmap(bitmap: COpaquePointer?, destinationRectangle: COpaquePointer?, opacity: Float, interpolationMode: Int, sourceRectangle: COpaquePointer?, perspectiveTransform: COpaquePointer?): Int
    fun DrawImage(image: COpaquePointer?, targetOffset: COpaquePointer?, imageRectangle: COpaquePointer?, interpolationMode: Int, compositeMode: Int): Int
    fun DrawGdiMetafile(gdiMetafile: COpaquePointer?, targetOffset: COpaquePointer?): Int
    fun FillMesh(mesh: COpaquePointer?, brush: COpaquePointer?): Int
    fun FillOpacityMask(opacityMask: COpaquePointer?, brush: COpaquePointer?, destinationRectangle: COpaquePointer?, sourceRectangle: COpaquePointer?): Int
    fun FillGeometry(geometry: COpaquePointer?, brush: COpaquePointer?, opacityBrush: COpaquePointer?): Int
    fun FillRectangle(rect: COpaquePointer?, brush: COpaquePointer?): Int
    fun PushAxisAlignedClip(clipRect: COpaquePointer?, antialiasMode: Int): Int
    fun PushLayer(layerParameters1: COpaquePointer?, layer: COpaquePointer?): Int
    fun PopAxisAlignedClip(): Int
    fun PopLayer(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54d7898au, 0xa061u, 0x40a7u, 0xbec7e465bcba2c4fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x54d7898au, 0xa061u, 0x40a7u, 0xbec7e465bcba2c4fuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSinkImpl).BeginDraw() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSinkImpl).EndDraw() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSinkImpl).SetAntialiasMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ID2D1CommandSinkImpl).SetTags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSinkImpl).SetTextAntialiasMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSinkImpl).SetTextRenderingParams(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSinkImpl).SetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSinkImpl).SetPrimitiveBlend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSinkImpl).SetUnitMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSinkImpl).Clear(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSinkImpl).DrawGeometry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSinkImpl).DrawRectangle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSinkImpl).DrawBitmap(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: Int -> implemented(self) { (it as ID2D1CommandSinkImpl).DrawImage(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSinkImpl).DrawGdiMetafile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSinkImpl).FillMesh(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSinkImpl).FillOpacityMask(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSinkImpl).FillGeometry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSinkImpl).FillRectangle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ID2D1CommandSinkImpl).PushAxisAlignedClip(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSinkImpl).PushLayer(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSinkImpl).PopAxisAlignedClip() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSinkImpl).PopLayer() } },
            ))
        }
    }
}

private fun abiID2D1CommandSink1_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ID2D1CommandSink1(ptr: COpaquePointer) : ID2D1CommandSink(ptr) {
    fun SetPrimitiveBlend1(primitiveBlend: Int): Int = checkHresult(abiID2D1CommandSink1_28(ptr, primitiveBlend))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9eb767fdu, 0x4269u, 0x4467u, 0xb8c2eb30cb305743uL)
    }
}

interface ID2D1CommandSink1Impl : ID2D1CommandSinkImpl {
    fun SetPrimitiveBlend1(primitiveBlend: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9eb767fdu, 0x4269u, 0x4467u, 0xb8c2eb30cb305743uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9eb767fdu, 0x4269u, 0x4467u, 0xb8c2eb30cb305743uL), guidOf(0x54d7898au, 0xa061u, 0x40a7u, 0xbec7e465bcba2c4fuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink1Impl).BeginDraw() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink1Impl).EndDraw() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink1Impl).SetAntialiasMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ID2D1CommandSink1Impl).SetTags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink1Impl).SetTextAntialiasMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink1Impl).SetTextRenderingParams(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink1Impl).SetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink1Impl).SetPrimitiveBlend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink1Impl).SetUnitMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink1Impl).Clear(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink1Impl).DrawGeometry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink1Impl).DrawRectangle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink1Impl).DrawBitmap(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: Int -> implemented(self) { (it as ID2D1CommandSink1Impl).DrawImage(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink1Impl).DrawGdiMetafile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink1Impl).FillMesh(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink1Impl).FillOpacityMask(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink1Impl).FillGeometry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink1Impl).FillRectangle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ID2D1CommandSink1Impl).PushAxisAlignedClip(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink1Impl).PushLayer(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink1Impl).PopAxisAlignedClip() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink1Impl).PopLayer() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink1Impl).SetPrimitiveBlend1(a0) } },
            ))
        }
    }
}

private fun abiID2D1CommandSink2_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID2D1CommandSink2_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1CommandSink2_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ID2D1CommandSink2(ptr: COpaquePointer) : ID2D1CommandSink1(ptr) {
    fun DrawInk(ink: CPointer<*>?, brush: CPointer<*>?, inkStyle: CPointer<*>?): Int = checkHresult(abiID2D1CommandSink2_29(ptr, ink, brush, inkStyle))
    fun DrawInk(ink: CValuesRef<*>?, brush: CValuesRef<*>?, inkStyle: CValuesRef<*>?): Int = memScoped { DrawInk(ink?.getPointer(this), brush?.getPointer(this), inkStyle?.getPointer(this)) }
    fun DrawGradientMesh(gradientMesh: CPointer<*>?): Int = checkHresult(abiID2D1CommandSink2_30(ptr, gradientMesh))
    fun DrawGradientMesh(gradientMesh: CValuesRef<*>?): Int = memScoped { DrawGradientMesh(gradientMesh?.getPointer(this)) }
    fun DrawGdiMetafile_31(gdiMetafile: CPointer<*>?, destinationRectangle: CPointer<*>?, sourceRectangle: CPointer<*>?): Int = checkHresult(abiID2D1CommandSink2_31(ptr, gdiMetafile, destinationRectangle, sourceRectangle))
    fun DrawGdiMetafile_31(gdiMetafile: CValuesRef<*>?, destinationRectangle: CValuesRef<*>?, sourceRectangle: CValuesRef<*>?): Int = memScoped { DrawGdiMetafile_31(gdiMetafile?.getPointer(this), destinationRectangle?.getPointer(this), sourceRectangle?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bab440eu, 0x417eu, 0x47dfu, 0xa2e2bc0be6a00916uL)
    }
}

interface ID2D1CommandSink2Impl : ID2D1CommandSink1Impl {
    fun DrawInk(ink: COpaquePointer?, brush: COpaquePointer?, inkStyle: COpaquePointer?): Int
    fun DrawGradientMesh(gradientMesh: COpaquePointer?): Int
    fun DrawGdiMetafile_31(gdiMetafile: COpaquePointer?, destinationRectangle: COpaquePointer?, sourceRectangle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bab440eu, 0x417eu, 0x47dfu, 0xa2e2bc0be6a00916uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3bab440eu, 0x417eu, 0x47dfu, 0xa2e2bc0be6a00916uL), guidOf(0x9eb767fdu, 0x4269u, 0x4467u, 0xb8c2eb30cb305743uL), guidOf(0x54d7898au, 0xa061u, 0x40a7u, 0xbec7e465bcba2c4fuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).BeginDraw() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).EndDraw() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink2Impl).SetAntialiasMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ID2D1CommandSink2Impl).SetTags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink2Impl).SetTextAntialiasMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).SetTextRenderingParams(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).SetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink2Impl).SetPrimitiveBlend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink2Impl).SetUnitMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).Clear(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).DrawGeometry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).DrawRectangle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).DrawBitmap(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: Int -> implemented(self) { (it as ID2D1CommandSink2Impl).DrawImage(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).DrawGdiMetafile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).FillMesh(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).FillOpacityMask(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).FillGeometry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).FillRectangle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ID2D1CommandSink2Impl).PushAxisAlignedClip(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).PushLayer(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).PopAxisAlignedClip() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).PopLayer() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink2Impl).SetPrimitiveBlend1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).DrawInk(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).DrawGradientMesh(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink2Impl).DrawGdiMetafile_31(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiID2D1CommandSink3_32(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: Int, a5: Int): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), a4, a5)

open class ID2D1CommandSink3(ptr: COpaquePointer) : ID2D1CommandSink2(ptr) {
    fun DrawSpriteBatch(spriteBatch: CPointer<*>?, startIndex: UInt, spriteCount: UInt, bitmap: CPointer<*>?, interpolationMode: Int, spriteOptions: Int): Int = checkHresult(abiID2D1CommandSink3_32(ptr, spriteBatch, startIndex, spriteCount, bitmap, interpolationMode, spriteOptions))
    fun DrawSpriteBatch(spriteBatch: CValuesRef<*>?, startIndex: UInt, spriteCount: UInt, bitmap: CValuesRef<*>?, interpolationMode: Int, spriteOptions: Int): Int = memScoped { DrawSpriteBatch(spriteBatch?.getPointer(this), startIndex, spriteCount, bitmap?.getPointer(this), interpolationMode, spriteOptions) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18079135u, 0x4cf3u, 0x4868u, 0xbc8e06067e6d242duL)
    }
}

interface ID2D1CommandSink3Impl : ID2D1CommandSink2Impl {
    fun DrawSpriteBatch(spriteBatch: COpaquePointer?, startIndex: UInt, spriteCount: UInt, bitmap: COpaquePointer?, interpolationMode: Int, spriteOptions: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18079135u, 0x4cf3u, 0x4868u, 0xbc8e06067e6d242duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x18079135u, 0x4cf3u, 0x4868u, 0xbc8e06067e6d242duL), guidOf(0x3bab440eu, 0x417eu, 0x47dfu, 0xa2e2bc0be6a00916uL), guidOf(0x9eb767fdu, 0x4269u, 0x4467u, 0xb8c2eb30cb305743uL), guidOf(0x54d7898au, 0xa061u, 0x40a7u, 0xbec7e465bcba2c4fuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).BeginDraw() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).EndDraw() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink3Impl).SetAntialiasMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ID2D1CommandSink3Impl).SetTags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink3Impl).SetTextAntialiasMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).SetTextRenderingParams(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).SetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink3Impl).SetPrimitiveBlend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink3Impl).SetUnitMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).Clear(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).DrawGeometry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).DrawRectangle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).DrawBitmap(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: Int -> implemented(self) { (it as ID2D1CommandSink3Impl).DrawImage(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).DrawGdiMetafile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).FillMesh(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).FillOpacityMask(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).FillGeometry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).FillRectangle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ID2D1CommandSink3Impl).PushAxisAlignedClip(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).PushLayer(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).PopAxisAlignedClip() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).PopLayer() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink3Impl).SetPrimitiveBlend1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).DrawInk(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).DrawGradientMesh(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink3Impl).DrawGdiMetafile_31(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: Int, a5: Int -> implemented(self) { (it as ID2D1CommandSink3Impl).DrawSpriteBatch(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiID2D1CommandSink4_33(self: COpaquePointer?, a0: Int): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ID2D1CommandSink4(ptr: COpaquePointer) : ID2D1CommandSink3(ptr) {
    fun SetPrimitiveBlend2(primitiveBlend: Int): Int = checkHresult(abiID2D1CommandSink4_33(ptr, primitiveBlend))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc78a6519u, 0x40d6u, 0x4218u, 0xb2debeeeb744bb3euL)
    }
}

interface ID2D1CommandSink4Impl : ID2D1CommandSink3Impl {
    fun SetPrimitiveBlend2(primitiveBlend: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc78a6519u, 0x40d6u, 0x4218u, 0xb2debeeeb744bb3euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc78a6519u, 0x40d6u, 0x4218u, 0xb2debeeeb744bb3euL), guidOf(0x18079135u, 0x4cf3u, 0x4868u, 0xbc8e06067e6d242duL), guidOf(0x3bab440eu, 0x417eu, 0x47dfu, 0xa2e2bc0be6a00916uL), guidOf(0x9eb767fdu, 0x4269u, 0x4467u, 0xb8c2eb30cb305743uL), guidOf(0x54d7898au, 0xa061u, 0x40a7u, 0xbec7e465bcba2c4fuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).BeginDraw() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).EndDraw() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink4Impl).SetAntialiasMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ID2D1CommandSink4Impl).SetTags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink4Impl).SetTextAntialiasMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).SetTextRenderingParams(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).SetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink4Impl).SetPrimitiveBlend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink4Impl).SetUnitMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).Clear(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).DrawGeometry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).DrawRectangle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).DrawBitmap(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: Int -> implemented(self) { (it as ID2D1CommandSink4Impl).DrawImage(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).DrawGdiMetafile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).FillMesh(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).FillOpacityMask(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).FillGeometry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).FillRectangle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ID2D1CommandSink4Impl).PushAxisAlignedClip(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).PushLayer(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).PopAxisAlignedClip() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).PopLayer() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink4Impl).SetPrimitiveBlend1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).DrawInk(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).DrawGradientMesh(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink4Impl).DrawGdiMetafile_31(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: Int, a5: Int -> implemented(self) { (it as ID2D1CommandSink4Impl).DrawSpriteBatch(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink4Impl).SetPrimitiveBlend2(a0) } },
            ))
        }
    }
}

private fun abiID2D1CommandSink5_34(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), a4)

open class ID2D1CommandSink5(ptr: COpaquePointer) : ID2D1CommandSink4(ptr) {
    fun BlendImage(image: CPointer<*>?, blendMode: Int, targetOffset: CPointer<*>?, imageRectangle: CPointer<*>?, interpolationMode: Int): Int = checkHresult(abiID2D1CommandSink5_34(ptr, image, blendMode, targetOffset, imageRectangle, interpolationMode))
    fun BlendImage(image: CValuesRef<*>?, blendMode: Int, targetOffset: CValuesRef<*>?, imageRectangle: CValuesRef<*>?, interpolationMode: Int): Int = memScoped { BlendImage(image?.getPointer(this), blendMode, targetOffset?.getPointer(this), imageRectangle?.getPointer(this), interpolationMode) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7047dd26u, 0xb1e7u, 0x44a7u, 0x959a8349e2144fa8uL)
    }
}

interface ID2D1CommandSink5Impl : ID2D1CommandSink4Impl {
    fun BlendImage(image: COpaquePointer?, blendMode: Int, targetOffset: COpaquePointer?, imageRectangle: COpaquePointer?, interpolationMode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7047dd26u, 0xb1e7u, 0x44a7u, 0x959a8349e2144fa8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7047dd26u, 0xb1e7u, 0x44a7u, 0x959a8349e2144fa8uL), guidOf(0xc78a6519u, 0x40d6u, 0x4218u, 0xb2debeeeb744bb3euL), guidOf(0x18079135u, 0x4cf3u, 0x4868u, 0xbc8e06067e6d242duL), guidOf(0x3bab440eu, 0x417eu, 0x47dfu, 0xa2e2bc0be6a00916uL), guidOf(0x9eb767fdu, 0x4269u, 0x4467u, 0xb8c2eb30cb305743uL), guidOf(0x54d7898au, 0xa061u, 0x40a7u, 0xbec7e465bcba2c4fuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).BeginDraw() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).EndDraw() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink5Impl).SetAntialiasMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as ID2D1CommandSink5Impl).SetTags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink5Impl).SetTextAntialiasMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).SetTextRenderingParams(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).SetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink5Impl).SetPrimitiveBlend(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink5Impl).SetUnitMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).Clear(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).DrawGeometry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).DrawRectangle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).DrawBitmap(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: Int -> implemented(self) { (it as ID2D1CommandSink5Impl).DrawImage(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).DrawGdiMetafile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).FillMesh(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).FillOpacityMask(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).FillGeometry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).FillRectangle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ID2D1CommandSink5Impl).PushAxisAlignedClip(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).PushLayer(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).PopAxisAlignedClip() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).PopLayer() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink5Impl).SetPrimitiveBlend1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).DrawInk(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).DrawGradientMesh(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1CommandSink5Impl).DrawGdiMetafile_31(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: Int, a5: Int -> implemented(self) { (it as ID2D1CommandSink5Impl).DrawSpriteBatch(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1CommandSink5Impl).SetPrimitiveBlend2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int -> implemented(self) { (it as ID2D1CommandSink5Impl).BlendImage(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiID2D1ComputeInfo_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiID2D1ComputeInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1ComputeInfo_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ID2D1ComputeInfo(ptr: COpaquePointer) : ID2D1RenderInfo(ptr) {
    fun SetComputeShaderConstantBuffer(buffer: CPointer<*>?, bufferCount: UInt): Int = checkHresult(abiID2D1ComputeInfo_7(ptr, buffer, bufferCount))
    fun SetComputeShaderConstantBuffer(buffer: CValuesRef<*>?, bufferCount: UInt): Int = memScoped { SetComputeShaderConstantBuffer(buffer?.getPointer(this), bufferCount) }
    fun SetComputeShader(shaderId: CPointer<*>?): Int = checkHresult(abiID2D1ComputeInfo_8(ptr, shaderId))
    fun SetComputeShader(shaderId: CValuesRef<*>?): Int = memScoped { SetComputeShader(shaderId?.getPointer(this)) }
    fun SetResourceTexture(textureIndex: UInt, resourceTexture: CPointer<*>?): Int = checkHresult(abiID2D1ComputeInfo_9(ptr, textureIndex, resourceTexture))
    fun SetResourceTexture(textureIndex: UInt, resourceTexture: CValuesRef<*>?): Int = memScoped { SetResourceTexture(textureIndex, resourceTexture?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5598b14bu, 0x9fd7u, 0x48b7u, 0x9bdb8f0964eb38bcuL)
    }
}

interface ID2D1ComputeInfoImpl : ID2D1RenderInfoImpl {
    fun SetComputeShaderConstantBuffer(buffer: COpaquePointer?, bufferCount: UInt): Int
    fun SetComputeShader(shaderId: COpaquePointer?): Int
    fun SetResourceTexture(textureIndex: UInt, resourceTexture: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5598b14bu, 0x9fd7u, 0x48b7u, 0x9bdb8f0964eb38bcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5598b14bu, 0x9fd7u, 0x48b7u, 0x9bdb8f0964eb38bcuL), guidOf(0x519ae1bdu, 0xd19au, 0x420du, 0xb849364f594776b7uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ID2D1ComputeInfoImpl).SetOutputBuffer(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ID2D1ComputeInfoImpl).SetComputeShaderConstantBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1ComputeInfoImpl).SetComputeShader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID2D1ComputeInfoImpl).SetResourceTexture(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1ComputeTransform_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1ComputeTransform_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class ID2D1ComputeTransform(ptr: COpaquePointer) : ID2D1Transform(ptr) {
    fun SetComputeInfo(computeInfo: CPointer<*>?): Int = checkHresult(abiID2D1ComputeTransform_7(ptr, computeInfo))
    fun SetComputeInfo(computeInfo: CValuesRef<*>?): Int = memScoped { SetComputeInfo(computeInfo?.getPointer(this)) }
    fun CalculateThreadgroups(outputRect: CPointer<*>?, dimensionX: CPointer<*>?, dimensionY: CPointer<*>?, dimensionZ: CPointer<*>?): Int = checkHresult(abiID2D1ComputeTransform_8(ptr, outputRect, dimensionX, dimensionY, dimensionZ))
    fun CalculateThreadgroups(outputRect: CValuesRef<*>?, dimensionX: CValuesRef<*>?, dimensionY: CValuesRef<*>?, dimensionZ: CValuesRef<*>?): Int = memScoped { CalculateThreadgroups(outputRect?.getPointer(this), dimensionX?.getPointer(this), dimensionY?.getPointer(this), dimensionZ?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd85573cu, 0x1e3u, 0x4f7du, 0xbfd90d60608bf3c3uL)
    }
}

interface ID2D1ComputeTransformImpl : ID2D1TransformImpl {
    fun SetComputeInfo(computeInfo: COpaquePointer?): Int
    fun CalculateThreadgroups(outputRect: COpaquePointer?, dimensionX: COpaquePointer?, dimensionY: COpaquePointer?, dimensionZ: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd85573cu, 0x1e3u, 0x4f7du, 0xbfd90d60608bf3c3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd85573cu, 0x1e3u, 0x4f7du, 0xbfd90d60608bf3c3uL), guidOf(0xef1a287du, 0x342au, 0x4f76u, 0x8fdbda0d6ea9f92buL), guidOf(0xb2efe1e7u, 0x729fu, 0x4102u, 0x949f505fa21bf666uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1ComputeTransformImpl).MapOutputRectToInputRects(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1ComputeTransformImpl).MapInputRectsToOutputRect(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1ComputeTransformImpl).SetComputeInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1ComputeTransformImpl).CalculateThreadgroups(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiID2D1ConcreteTransform_4(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiID2D1ConcreteTransform_5(self: COpaquePointer?, a0: Int): Unit = method(self, 5).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

open class ID2D1ConcreteTransform(ptr: COpaquePointer) : ID2D1TransformNode(ptr) {
    fun SetOutputBuffer(bufferPrecision: Int, channelDepth: Int): Int = checkHresult(abiID2D1ConcreteTransform_4(ptr, bufferPrecision, channelDepth))
    fun SetCached(isCached: Int): Unit = abiID2D1ConcreteTransform_5(ptr, isCached)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a799d8au, 0x69f7u, 0x4e4cu, 0x9fed437ccc6684ccuL)
    }
}

interface ID2D1ConcreteTransformImpl : ID2D1TransformNodeImpl {
    fun SetOutputBuffer(bufferPrecision: Int, channelDepth: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a799d8au, 0x69f7u, 0x4e4cu, 0x9fed437ccc6684ccuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1a799d8au, 0x69f7u, 0x4e4cu, 0x9fed437ccc6684ccuL), guidOf(0xb2efe1e7u, 0x729fu, 0x4102u, 0x949f505fa21bf666uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ID2D1ConcreteTransformImpl).SetOutputBuffer(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiID2D1DCRenderTarget_57(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ID2D1DCRenderTarget(ptr: COpaquePointer) : ID2D1RenderTarget(ptr) {
    fun BindDC(hDC: CPointer<*>?, pSubRect: CPointer<*>?): Int = checkHresult(abiID2D1DCRenderTarget_57(ptr, hDC, pSubRect))
    fun BindDC(hDC: CValuesRef<*>?, pSubRect: CValuesRef<*>?): Int = memScoped { BindDC(hDC?.getPointer(this), pSubRect?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c51bc64u, 0xde61u, 0x46fdu, 0x989963a5d8f03950uL)
    }
}

interface ID2D1DCRenderTargetImpl : ID2D1RenderTargetImpl {
    fun BindDC(hDC: COpaquePointer?, pSubRect: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c51bc64u, 0xde61u, 0x46fdu, 0x989963a5d8f03950uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1c51bc64u, 0xde61u, 0x46fdu, 0x989963a5d8f03950uL), guidOf(0x2cd90694u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DCRenderTargetImpl).CreateBitmapFromWicBitmap(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DCRenderTargetImpl).CreateSharedBitmap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DCRenderTargetImpl).CreateBitmapBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DCRenderTargetImpl).CreateSolidColorBrush(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DCRenderTargetImpl).CreateGradientStopCollection(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DCRenderTargetImpl).CreateLinearGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DCRenderTargetImpl).CreateRadialGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DCRenderTargetImpl).CreateCompatibleRenderTarget(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DCRenderTargetImpl).CreateLayer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DCRenderTargetImpl).CreateMesh(a0) } },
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
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DCRenderTargetImpl).GetAntialiasMode() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DCRenderTargetImpl).GetTextAntialiasMode() } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DCRenderTargetImpl).Flush(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DCRenderTargetImpl).EndDraw(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DCRenderTargetImpl).IsSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DCRenderTargetImpl).BindDC(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1Device_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiID2D1Device_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiID2D1Device_6(self: COpaquePointer?, a0: ULong): Unit = method(self, 6).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), a0.toLong())

private fun abiID2D1Device_7(self: COpaquePointer?): ULong = method(self, 7).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

private fun abiID2D1Device_8(self: COpaquePointer?, a0: UInt): Unit = method(self, 8).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0.toInt())

open class ID2D1Device(ptr: COpaquePointer) : ID2D1Resource(ptr) {
    fun CreateDeviceContext(options: Int, deviceContext: CPointer<*>?): Int = checkHresult(abiID2D1Device_4(ptr, options, deviceContext))
    fun CreateDeviceContext(options: Int, deviceContext: CValuesRef<*>?): Int = memScoped { CreateDeviceContext(options, deviceContext?.getPointer(this)) }
    fun CreatePrintControl(wicFactory: CPointer<*>?, documentTarget: CPointer<*>?, printControlProperties: CPointer<*>?, printControl: CPointer<*>?): Int = checkHresult(abiID2D1Device_5(ptr, wicFactory, documentTarget, printControlProperties, printControl))
    fun CreatePrintControl(wicFactory: CValuesRef<*>?, documentTarget: CValuesRef<*>?, printControlProperties: CValuesRef<*>?, printControl: CValuesRef<*>?): Int = memScoped { CreatePrintControl(wicFactory?.getPointer(this), documentTarget?.getPointer(this), printControlProperties?.getPointer(this), printControl?.getPointer(this)) }
    fun SetMaximumTextureMemory(maximumInBytes: ULong): Unit = abiID2D1Device_6(ptr, maximumInBytes)
    fun GetMaximumTextureMemory(): ULong = abiID2D1Device_7(ptr)
    fun ClearResources(millisecondsSinceUse: UInt): Unit = abiID2D1Device_8(ptr, millisecondsSinceUse)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47dd575du, 0xac05u, 0x4cddu, 0x80499b02cd16f44cuL)
    }
}

interface ID2D1DeviceImpl : ID2D1ResourceImpl {
    fun CreateDeviceContext(options: Int, deviceContext: COpaquePointer?): Int
    fun CreatePrintControl(wicFactory: COpaquePointer?, documentTarget: COpaquePointer?, printControlProperties: COpaquePointer?, printControl: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47dd575du, 0xac05u, 0x4cddu, 0x80499b02cd16f44cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x47dd575du, 0xac05u, 0x4cddu, 0x80499b02cd16f44cuL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceImpl).CreateDeviceContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceImpl).CreatePrintControl(a0, a1, a2, a3) } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiID2D1Device1_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1Device1_10(self: COpaquePointer?, a0: Int): Unit = method(self, 10).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1Device1_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ID2D1Device1(ptr: COpaquePointer) : ID2D1Device(ptr) {
    fun GetRenderingPriority(): Int = abiID2D1Device1_9(ptr)
    fun SetRenderingPriority(renderingPriority: Int): Unit = abiID2D1Device1_10(ptr, renderingPriority)
    fun CreateDeviceContext_11(options: Int, deviceContext1: CPointer<*>?): Int = checkHresult(abiID2D1Device1_11(ptr, options, deviceContext1))
    fun CreateDeviceContext_11(options: Int, deviceContext1: CValuesRef<*>?): Int = memScoped { CreateDeviceContext_11(options, deviceContext1?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd21768e1u, 0x23a4u, 0x4823u, 0xa14b7c3eba85d658uL)
    }
}

interface ID2D1Device1Impl : ID2D1DeviceImpl {
    fun GetRenderingPriority(): Int
    fun CreateDeviceContext_11(options: Int, deviceContext1: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd21768e1u, 0x23a4u, 0x4823u, 0xa14b7c3eba85d658uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd21768e1u, 0x23a4u, 0x4823u, 0xa14b7c3eba85d658uL), guidOf(0x47dd575du, 0xac05u, 0x4cddu, 0x80499b02cd16f44cuL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device1Impl).CreateDeviceContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Device1Impl).CreatePrintControl(a0, a1, a2, a3) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1Device1Impl).GetRenderingPriority() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device1Impl).CreateDeviceContext_11(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1Device2_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiID2D1Device2_13(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 13).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1Device2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID2D1Device2(ptr: COpaquePointer) : ID2D1Device1(ptr) {
    fun CreateDeviceContext_12(options: Int, deviceContext2: CPointer<*>?): Int = checkHresult(abiID2D1Device2_12(ptr, options, deviceContext2))
    fun CreateDeviceContext_12(options: Int, deviceContext2: CValuesRef<*>?): Int = memScoped { CreateDeviceContext_12(options, deviceContext2?.getPointer(this)) }
    fun FlushDeviceContexts(bitmap: CPointer<*>?): Unit = abiID2D1Device2_13(ptr, bitmap)
    fun FlushDeviceContexts(bitmap: CValuesRef<*>?): Unit = memScoped { FlushDeviceContexts(bitmap?.getPointer(this)) }
    fun GetDxgiDevice(dxgiDevice: CPointer<*>?): Int = checkHresult(abiID2D1Device2_14(ptr, dxgiDevice))
    fun GetDxgiDevice(dxgiDevice: CValuesRef<*>?): Int = memScoped { GetDxgiDevice(dxgiDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa44472e1u, 0x8dfbu, 0x4e60u, 0x84926e2861c9ca8buL)
    }
}

interface ID2D1Device2Impl : ID2D1Device1Impl {
    fun CreateDeviceContext_12(options: Int, deviceContext2: COpaquePointer?): Int
    fun GetDxgiDevice(dxgiDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa44472e1u, 0x8dfbu, 0x4e60u, 0x84926e2861c9ca8buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa44472e1u, 0x8dfbu, 0x4e60u, 0x84926e2861c9ca8buL), guidOf(0xd21768e1u, 0x23a4u, 0x4823u, 0xa14b7c3eba85d658uL), guidOf(0x47dd575du, 0xac05u, 0x4cddu, 0x80499b02cd16f44cuL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device2Impl).CreateDeviceContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Device2Impl).CreatePrintControl(a0, a1, a2, a3) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1Device2Impl).GetRenderingPriority() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device2Impl).CreateDeviceContext_11(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device2Impl).CreateDeviceContext_12(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Device2Impl).GetDxgiDevice(a0) } },
            ))
        }
    }
}

private fun abiID2D1Device3_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ID2D1Device3(ptr: COpaquePointer) : ID2D1Device2(ptr) {
    fun CreateDeviceContext_15(options: Int, deviceContext3: CPointer<*>?): Int = checkHresult(abiID2D1Device3_15(ptr, options, deviceContext3))
    fun CreateDeviceContext_15(options: Int, deviceContext3: CValuesRef<*>?): Int = memScoped { CreateDeviceContext_15(options, deviceContext3?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x852f2087u, 0x802cu, 0x4037u, 0xab60ff2e7ee6fc01uL)
    }
}

interface ID2D1Device3Impl : ID2D1Device2Impl {
    fun CreateDeviceContext_15(options: Int, deviceContext3: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x852f2087u, 0x802cu, 0x4037u, 0xab60ff2e7ee6fc01uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x852f2087u, 0x802cu, 0x4037u, 0xab60ff2e7ee6fc01uL), guidOf(0xa44472e1u, 0x8dfbu, 0x4e60u, 0x84926e2861c9ca8buL), guidOf(0xd21768e1u, 0x23a4u, 0x4823u, 0xa14b7c3eba85d658uL), guidOf(0x47dd575du, 0xac05u, 0x4cddu, 0x80499b02cd16f44cuL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device3Impl).CreateDeviceContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Device3Impl).CreatePrintControl(a0, a1, a2, a3) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1Device3Impl).GetRenderingPriority() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device3Impl).CreateDeviceContext_11(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device3Impl).CreateDeviceContext_12(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Device3Impl).GetDxgiDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device3Impl).CreateDeviceContext_15(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1Device4_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiID2D1Device4_17(self: COpaquePointer?, a0: ULong): Unit = method(self, 17).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), a0.toLong())

private fun abiID2D1Device4_18(self: COpaquePointer?): ULong = method(self, 18).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

open class ID2D1Device4(ptr: COpaquePointer) : ID2D1Device3(ptr) {
    fun CreateDeviceContext_16(options: Int, deviceContext4: CPointer<*>?): Int = checkHresult(abiID2D1Device4_16(ptr, options, deviceContext4))
    fun CreateDeviceContext_16(options: Int, deviceContext4: CValuesRef<*>?): Int = memScoped { CreateDeviceContext_16(options, deviceContext4?.getPointer(this)) }
    fun SetMaximumColorGlyphCacheMemory(maximumInBytes: ULong): Unit = abiID2D1Device4_17(ptr, maximumInBytes)
    fun GetMaximumColorGlyphCacheMemory(): ULong = abiID2D1Device4_18(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7bdb159u, 0x5683u, 0x4a46u, 0xbc9c72dc720b858buL)
    }
}

interface ID2D1Device4Impl : ID2D1Device3Impl {
    fun CreateDeviceContext_16(options: Int, deviceContext4: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7bdb159u, 0x5683u, 0x4a46u, 0xbc9c72dc720b858buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7bdb159u, 0x5683u, 0x4a46u, 0xbc9c72dc720b858buL), guidOf(0x852f2087u, 0x802cu, 0x4037u, 0xab60ff2e7ee6fc01uL), guidOf(0xa44472e1u, 0x8dfbu, 0x4e60u, 0x84926e2861c9ca8buL), guidOf(0xd21768e1u, 0x23a4u, 0x4823u, 0xa14b7c3eba85d658uL), guidOf(0x47dd575du, 0xac05u, 0x4cddu, 0x80499b02cd16f44cuL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device4Impl).CreateDeviceContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Device4Impl).CreatePrintControl(a0, a1, a2, a3) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1Device4Impl).GetRenderingPriority() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device4Impl).CreateDeviceContext_11(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device4Impl).CreateDeviceContext_12(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Device4Impl).GetDxgiDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device4Impl).CreateDeviceContext_15(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device4Impl).CreateDeviceContext_16(a0, a1) } },
                null,
                null,
            ))
        }
    }
}

private fun abiID2D1Device5_19(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ID2D1Device5(ptr: COpaquePointer) : ID2D1Device4(ptr) {
    fun CreateDeviceContext_19(options: Int, deviceContext5: CPointer<*>?): Int = checkHresult(abiID2D1Device5_19(ptr, options, deviceContext5))
    fun CreateDeviceContext_19(options: Int, deviceContext5: CValuesRef<*>?): Int = memScoped { CreateDeviceContext_19(options, deviceContext5?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd55ba0a4u, 0x6405u, 0x4694u, 0xaef508ee1a4358b4uL)
    }
}

interface ID2D1Device5Impl : ID2D1Device4Impl {
    fun CreateDeviceContext_19(options: Int, deviceContext5: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd55ba0a4u, 0x6405u, 0x4694u, 0xaef508ee1a4358b4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd55ba0a4u, 0x6405u, 0x4694u, 0xaef508ee1a4358b4uL), guidOf(0xd7bdb159u, 0x5683u, 0x4a46u, 0xbc9c72dc720b858buL), guidOf(0x852f2087u, 0x802cu, 0x4037u, 0xab60ff2e7ee6fc01uL), guidOf(0xa44472e1u, 0x8dfbu, 0x4e60u, 0x84926e2861c9ca8buL), guidOf(0xd21768e1u, 0x23a4u, 0x4823u, 0xa14b7c3eba85d658uL), guidOf(0x47dd575du, 0xac05u, 0x4cddu, 0x80499b02cd16f44cuL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device5Impl).CreateDeviceContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Device5Impl).CreatePrintControl(a0, a1, a2, a3) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1Device5Impl).GetRenderingPriority() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device5Impl).CreateDeviceContext_11(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device5Impl).CreateDeviceContext_12(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Device5Impl).GetDxgiDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device5Impl).CreateDeviceContext_15(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device5Impl).CreateDeviceContext_16(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device5Impl).CreateDeviceContext_19(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1Device6_20(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ID2D1Device6(ptr: COpaquePointer) : ID2D1Device5(ptr) {
    fun CreateDeviceContext_20(options: Int, deviceContext6: CPointer<*>?): Int = checkHresult(abiID2D1Device6_20(ptr, options, deviceContext6))
    fun CreateDeviceContext_20(options: Int, deviceContext6: CValuesRef<*>?): Int = memScoped { CreateDeviceContext_20(options, deviceContext6?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bfef914u, 0x2d75u, 0x4badu, 0xbe87e18ddb077b6duL)
    }
}

interface ID2D1Device6Impl : ID2D1Device5Impl {
    fun CreateDeviceContext_20(options: Int, deviceContext6: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bfef914u, 0x2d75u, 0x4badu, 0xbe87e18ddb077b6duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7bfef914u, 0x2d75u, 0x4badu, 0xbe87e18ddb077b6duL), guidOf(0xd55ba0a4u, 0x6405u, 0x4694u, 0xaef508ee1a4358b4uL), guidOf(0xd7bdb159u, 0x5683u, 0x4a46u, 0xbc9c72dc720b858buL), guidOf(0x852f2087u, 0x802cu, 0x4037u, 0xab60ff2e7ee6fc01uL), guidOf(0xa44472e1u, 0x8dfbu, 0x4e60u, 0x84926e2861c9ca8buL), guidOf(0xd21768e1u, 0x23a4u, 0x4823u, 0xa14b7c3eba85d658uL), guidOf(0x47dd575du, 0xac05u, 0x4cddu, 0x80499b02cd16f44cuL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device6Impl).CreateDeviceContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Device6Impl).CreatePrintControl(a0, a1, a2, a3) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1Device6Impl).GetRenderingPriority() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device6Impl).CreateDeviceContext_11(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device6Impl).CreateDeviceContext_12(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Device6Impl).GetDxgiDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device6Impl).CreateDeviceContext_15(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device6Impl).CreateDeviceContext_16(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device6Impl).CreateDeviceContext_19(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device6Impl).CreateDeviceContext_20(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1Device7_21(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ID2D1Device7(ptr: COpaquePointer) : ID2D1Device6(ptr) {
    fun CreateDeviceContext_21(options: Int, deviceContext: CPointer<*>?): Int = checkHresult(abiID2D1Device7_21(ptr, options, deviceContext))
    fun CreateDeviceContext_21(options: Int, deviceContext: CValuesRef<*>?): Int = memScoped { CreateDeviceContext_21(options, deviceContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf07c8968u, 0xdd4eu, 0x4ba6u, 0x9cbdeb6d3752dcbbuL)
    }
}

interface ID2D1Device7Impl : ID2D1Device6Impl {
    fun CreateDeviceContext_21(options: Int, deviceContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf07c8968u, 0xdd4eu, 0x4ba6u, 0x9cbdeb6d3752dcbbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf07c8968u, 0xdd4eu, 0x4ba6u, 0x9cbdeb6d3752dcbbuL), guidOf(0x7bfef914u, 0x2d75u, 0x4badu, 0xbe87e18ddb077b6duL), guidOf(0xd55ba0a4u, 0x6405u, 0x4694u, 0xaef508ee1a4358b4uL), guidOf(0xd7bdb159u, 0x5683u, 0x4a46u, 0xbc9c72dc720b858buL), guidOf(0x852f2087u, 0x802cu, 0x4037u, 0xab60ff2e7ee6fc01uL), guidOf(0xa44472e1u, 0x8dfbu, 0x4e60u, 0x84926e2861c9ca8buL), guidOf(0xd21768e1u, 0x23a4u, 0x4823u, 0xa14b7c3eba85d658uL), guidOf(0x47dd575du, 0xac05u, 0x4cddu, 0x80499b02cd16f44cuL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device7Impl).CreateDeviceContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Device7Impl).CreatePrintControl(a0, a1, a2, a3) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1Device7Impl).GetRenderingPriority() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device7Impl).CreateDeviceContext_11(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device7Impl).CreateDeviceContext_12(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Device7Impl).GetDxgiDevice(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device7Impl).CreateDeviceContext_15(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device7Impl).CreateDeviceContext_16(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device7Impl).CreateDeviceContext_19(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device7Impl).CreateDeviceContext_20(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Device7Impl).CreateDeviceContext_21(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1DeviceContext_57(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_SIZE_U>, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 57).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_SIZE_U>()), address(a1), a2.toInt(), address(a3), address(a4)) }

private fun abiID2D1DeviceContext_58(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID2D1DeviceContext_59(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), address(a3))

private fun abiID2D1DeviceContext_60(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1DeviceContext_61(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1DeviceContext_62(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID2D1DeviceContext_63(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1DeviceContext_64(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, a3, a4, a5, a6, address(a7))

private fun abiID2D1DeviceContext_65(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiID2D1DeviceContext_66(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiID2D1DeviceContext_67(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1DeviceContext_68(self: COpaquePointer?, a0: Int): Int = method(self, 68).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiID2D1DeviceContext_69(self: COpaquePointer?, a0: Int): Int = method(self, 69).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiID2D1DeviceContext_70(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 70).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1DeviceContext_71(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1DeviceContext_72(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = memScoped { method(self, 72).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a1), a2, address(a3)) }

private fun abiID2D1DeviceContext_73(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 73).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1DeviceContext_74(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 74).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1DeviceContext_75(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 75).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1DeviceContext_76(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 76).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1DeviceContext_77(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 77).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1DeviceContext_78(self: COpaquePointer?, a0: Int): Unit = method(self, 78).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1DeviceContext_79(self: COpaquePointer?): Int = method(self, 79).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1DeviceContext_80(self: COpaquePointer?, a0: Int): Unit = method(self, 80).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1DeviceContext_81(self: COpaquePointer?): Int = method(self, 81).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1DeviceContext_82(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int): Unit = memScoped { method(self, 82).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a1), address(a2), address(a3), a4) }

private fun abiID2D1DeviceContext_83(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: Int): Unit = method(self, 83).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Unit>>()!!(address(self), address(a0), address(a1), address(a2), a3, a4)

private fun abiID2D1DeviceContext_84(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 84).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1DeviceContext_85(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Float, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Unit = method(self, 85).toCPointer<CFunction<(Long, Long, Long, Float, Int, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1), a2, a3, address(a4), address(a5))

private fun abiID2D1DeviceContext_86(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 86).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1DeviceContext_87(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 87).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiID2D1DeviceContext_88(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 88).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1DeviceContext_89(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 89).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiID2D1DeviceContext_90(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 90).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt())

private fun abiID2D1DeviceContext_91(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Unit = method(self, 91).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class ID2D1DeviceContext(ptr: COpaquePointer) : ID2D1RenderTarget(ptr) {
    fun CreateBitmap_57(size: CValue<windows.win32.graphics.direct2d.common.D2D_SIZE_U>, sourceData: CPointer<*>?, pitch: UInt, bitmapProperties: CPointer<*>?, bitmap: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext_57(ptr, size, sourceData, pitch, bitmapProperties, bitmap))
    fun CreateBitmap_57(size: CValue<windows.win32.graphics.direct2d.common.D2D_SIZE_U>, sourceData: CValuesRef<*>?, pitch: UInt, bitmapProperties: CValuesRef<*>?, bitmap: CValuesRef<*>?): Int = memScoped { CreateBitmap_57(size, sourceData?.getPointer(this), pitch, bitmapProperties?.getPointer(this), bitmap?.getPointer(this)) }
    fun CreateBitmapFromWicBitmap_58(wicBitmapSource: CPointer<*>?, bitmapProperties: CPointer<*>?, bitmap: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext_58(ptr, wicBitmapSource, bitmapProperties, bitmap))
    fun CreateBitmapFromWicBitmap_58(wicBitmapSource: CValuesRef<*>?, bitmapProperties: CValuesRef<*>?, bitmap: CValuesRef<*>?): Int = memScoped { CreateBitmapFromWicBitmap_58(wicBitmapSource?.getPointer(this), bitmapProperties?.getPointer(this), bitmap?.getPointer(this)) }
    fun CreateColorContext(space: Int, profile: CPointer<*>?, profileSize: UInt, colorContext: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext_59(ptr, space, profile, profileSize, colorContext))
    fun CreateColorContext(space: Int, profile: CValuesRef<*>?, profileSize: UInt, colorContext: CValuesRef<*>?): Int = memScoped { CreateColorContext(space, profile?.getPointer(this), profileSize, colorContext?.getPointer(this)) }
    fun CreateColorContextFromFilename(filename: CPointer<*>?, colorContext: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext_60(ptr, filename, colorContext))
    fun CreateColorContextFromFilename(filename: CValuesRef<*>?, colorContext: CValuesRef<*>?): Int = memScoped { CreateColorContextFromFilename(filename?.getPointer(this), colorContext?.getPointer(this)) }
    fun CreateColorContextFromWicColorContext(wicColorContext: CPointer<*>?, colorContext: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext_61(ptr, wicColorContext, colorContext))
    fun CreateColorContextFromWicColorContext(wicColorContext: CValuesRef<*>?, colorContext: CValuesRef<*>?): Int = memScoped { CreateColorContextFromWicColorContext(wicColorContext?.getPointer(this), colorContext?.getPointer(this)) }
    fun CreateBitmapFromDxgiSurface(surface: CPointer<*>?, bitmapProperties: CPointer<*>?, bitmap: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext_62(ptr, surface, bitmapProperties, bitmap))
    fun CreateBitmapFromDxgiSurface(surface: CValuesRef<*>?, bitmapProperties: CValuesRef<*>?, bitmap: CValuesRef<*>?): Int = memScoped { CreateBitmapFromDxgiSurface(surface?.getPointer(this), bitmapProperties?.getPointer(this), bitmap?.getPointer(this)) }
    fun CreateEffect(effectId: CPointer<*>?, effect: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext_63(ptr, effectId, effect))
    fun CreateEffect(effectId: CValuesRef<*>?, effect: CValuesRef<*>?): Int = memScoped { CreateEffect(effectId?.getPointer(this), effect?.getPointer(this)) }
    fun CreateGradientStopCollection_64(straightAlphaGradientStops: CPointer<*>?, straightAlphaGradientStopsCount: UInt, preInterpolationSpace: Int, postInterpolationSpace: Int, bufferPrecision: Int, extendMode: Int, colorInterpolationMode: Int, gradientStopCollection1: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext_64(ptr, straightAlphaGradientStops, straightAlphaGradientStopsCount, preInterpolationSpace, postInterpolationSpace, bufferPrecision, extendMode, colorInterpolationMode, gradientStopCollection1))
    fun CreateGradientStopCollection_64(straightAlphaGradientStops: CValuesRef<*>?, straightAlphaGradientStopsCount: UInt, preInterpolationSpace: Int, postInterpolationSpace: Int, bufferPrecision: Int, extendMode: Int, colorInterpolationMode: Int, gradientStopCollection1: CValuesRef<*>?): Int = memScoped { CreateGradientStopCollection_64(straightAlphaGradientStops?.getPointer(this), straightAlphaGradientStopsCount, preInterpolationSpace, postInterpolationSpace, bufferPrecision, extendMode, colorInterpolationMode, gradientStopCollection1?.getPointer(this)) }
    fun CreateImageBrush(image: CPointer<*>?, imageBrushProperties: CPointer<*>?, brushProperties: CPointer<*>?, imageBrush: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext_65(ptr, image, imageBrushProperties, brushProperties, imageBrush))
    fun CreateImageBrush(image: CValuesRef<*>?, imageBrushProperties: CValuesRef<*>?, brushProperties: CValuesRef<*>?, imageBrush: CValuesRef<*>?): Int = memScoped { CreateImageBrush(image?.getPointer(this), imageBrushProperties?.getPointer(this), brushProperties?.getPointer(this), imageBrush?.getPointer(this)) }
    fun CreateBitmapBrush_66(bitmap: CPointer<*>?, bitmapBrushProperties: CPointer<*>?, brushProperties: CPointer<*>?, bitmapBrush: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext_66(ptr, bitmap, bitmapBrushProperties, brushProperties, bitmapBrush))
    fun CreateBitmapBrush_66(bitmap: CValuesRef<*>?, bitmapBrushProperties: CValuesRef<*>?, brushProperties: CValuesRef<*>?, bitmapBrush: CValuesRef<*>?): Int = memScoped { CreateBitmapBrush_66(bitmap?.getPointer(this), bitmapBrushProperties?.getPointer(this), brushProperties?.getPointer(this), bitmapBrush?.getPointer(this)) }
    fun CreateCommandList(commandList: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext_67(ptr, commandList))
    fun CreateCommandList(commandList: CValuesRef<*>?): Int = memScoped { CreateCommandList(commandList?.getPointer(this)) }
    fun IsDxgiFormatSupported(format: Int): Int = abiID2D1DeviceContext_68(ptr, format)
    fun IsBufferPrecisionSupported(bufferPrecision: Int): Int = abiID2D1DeviceContext_69(ptr, bufferPrecision)
    fun GetImageLocalBounds(image: CPointer<*>?, localBounds: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext_70(ptr, image, localBounds))
    fun GetImageLocalBounds(image: CValuesRef<*>?, localBounds: CValuesRef<*>?): Int = memScoped { GetImageLocalBounds(image?.getPointer(this), localBounds?.getPointer(this)) }
    fun GetImageWorldBounds(image: CPointer<*>?, worldBounds: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext_71(ptr, image, worldBounds))
    fun GetImageWorldBounds(image: CValuesRef<*>?, worldBounds: CValuesRef<*>?): Int = memScoped { GetImageWorldBounds(image?.getPointer(this), worldBounds?.getPointer(this)) }
    fun GetGlyphRunWorldBounds(baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CPointer<*>?, measuringMode: Int, bounds: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext_72(ptr, baselineOrigin, glyphRun, measuringMode, bounds))
    fun GetGlyphRunWorldBounds(baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CValuesRef<*>?, measuringMode: Int, bounds: CValuesRef<*>?): Int = memScoped { GetGlyphRunWorldBounds(baselineOrigin, glyphRun?.getPointer(this), measuringMode, bounds?.getPointer(this)) }
    fun GetDevice(device: CPointer<*>?): Unit = abiID2D1DeviceContext_73(ptr, device)
    fun GetDevice(device: CValuesRef<*>?): Unit = memScoped { GetDevice(device?.getPointer(this)) }
    fun SetTarget(image: CPointer<*>?): Unit = abiID2D1DeviceContext_74(ptr, image)
    fun SetTarget(image: CValuesRef<*>?): Unit = memScoped { SetTarget(image?.getPointer(this)) }
    fun GetTarget(image: CPointer<*>?): Unit = abiID2D1DeviceContext_75(ptr, image)
    fun GetTarget(image: CValuesRef<*>?): Unit = memScoped { GetTarget(image?.getPointer(this)) }
    fun SetRenderingControls(renderingControls: CPointer<*>?): Unit = abiID2D1DeviceContext_76(ptr, renderingControls)
    fun SetRenderingControls(renderingControls: CValuesRef<*>?): Unit = memScoped { SetRenderingControls(renderingControls?.getPointer(this)) }
    fun GetRenderingControls(renderingControls: CPointer<*>?): Unit = abiID2D1DeviceContext_77(ptr, renderingControls)
    fun GetRenderingControls(renderingControls: CValuesRef<*>?): Unit = memScoped { GetRenderingControls(renderingControls?.getPointer(this)) }
    fun SetPrimitiveBlend(primitiveBlend: Int): Unit = abiID2D1DeviceContext_78(ptr, primitiveBlend)
    fun GetPrimitiveBlend(): Int = abiID2D1DeviceContext_79(ptr)
    fun SetUnitMode(unitMode: Int): Unit = abiID2D1DeviceContext_80(ptr, unitMode)
    fun GetUnitMode(): Int = abiID2D1DeviceContext_81(ptr)
    fun DrawGlyphRun_82(baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CPointer<*>?, glyphRunDescription: CPointer<*>?, foregroundBrush: CPointer<*>?, measuringMode: Int): Unit = abiID2D1DeviceContext_82(ptr, baselineOrigin, glyphRun, glyphRunDescription, foregroundBrush, measuringMode)
    fun DrawGlyphRun_82(baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CValuesRef<*>?, glyphRunDescription: CValuesRef<*>?, foregroundBrush: CValuesRef<*>?, measuringMode: Int): Unit = memScoped { DrawGlyphRun_82(baselineOrigin, glyphRun?.getPointer(this), glyphRunDescription?.getPointer(this), foregroundBrush?.getPointer(this), measuringMode) }
    fun DrawImage(image: CPointer<*>?, targetOffset: CPointer<*>?, imageRectangle: CPointer<*>?, interpolationMode: Int, compositeMode: Int): Unit = abiID2D1DeviceContext_83(ptr, image, targetOffset, imageRectangle, interpolationMode, compositeMode)
    fun DrawImage(image: CValuesRef<*>?, targetOffset: CValuesRef<*>?, imageRectangle: CValuesRef<*>?, interpolationMode: Int, compositeMode: Int): Unit = memScoped { DrawImage(image?.getPointer(this), targetOffset?.getPointer(this), imageRectangle?.getPointer(this), interpolationMode, compositeMode) }
    fun DrawGdiMetafile(gdiMetafile: CPointer<*>?, targetOffset: CPointer<*>?): Unit = abiID2D1DeviceContext_84(ptr, gdiMetafile, targetOffset)
    fun DrawGdiMetafile(gdiMetafile: CValuesRef<*>?, targetOffset: CValuesRef<*>?): Unit = memScoped { DrawGdiMetafile(gdiMetafile?.getPointer(this), targetOffset?.getPointer(this)) }
    fun DrawBitmap_85(bitmap: CPointer<*>?, destinationRectangle: CPointer<*>?, opacity: Float, interpolationMode: Int, sourceRectangle: CPointer<*>?, perspectiveTransform: CPointer<*>?): Unit = abiID2D1DeviceContext_85(ptr, bitmap, destinationRectangle, opacity, interpolationMode, sourceRectangle, perspectiveTransform)
    fun DrawBitmap_85(bitmap: CValuesRef<*>?, destinationRectangle: CValuesRef<*>?, opacity: Float, interpolationMode: Int, sourceRectangle: CValuesRef<*>?, perspectiveTransform: CValuesRef<*>?): Unit = memScoped { DrawBitmap_85(bitmap?.getPointer(this), destinationRectangle?.getPointer(this), opacity, interpolationMode, sourceRectangle?.getPointer(this), perspectiveTransform?.getPointer(this)) }
    fun PushLayer_86(layerParameters: CPointer<*>?, layer: CPointer<*>?): Unit = abiID2D1DeviceContext_86(ptr, layerParameters, layer)
    fun PushLayer_86(layerParameters: CValuesRef<*>?, layer: CValuesRef<*>?): Unit = memScoped { PushLayer_86(layerParameters?.getPointer(this), layer?.getPointer(this)) }
    fun InvalidateEffectInputRectangle(effect: CPointer<*>?, input: UInt, inputRectangle: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext_87(ptr, effect, input, inputRectangle))
    fun InvalidateEffectInputRectangle(effect: CValuesRef<*>?, input: UInt, inputRectangle: CValuesRef<*>?): Int = memScoped { InvalidateEffectInputRectangle(effect?.getPointer(this), input, inputRectangle?.getPointer(this)) }
    fun GetEffectInvalidRectangleCount(effect: CPointer<*>?, rectangleCount: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext_88(ptr, effect, rectangleCount))
    fun GetEffectInvalidRectangleCount(effect: CValuesRef<*>?, rectangleCount: CValuesRef<*>?): Int = memScoped { GetEffectInvalidRectangleCount(effect?.getPointer(this), rectangleCount?.getPointer(this)) }
    fun GetEffectInvalidRectangles(effect: CPointer<*>?, rectangles: CPointer<*>?, rectanglesCount: UInt): Int = checkHresult(abiID2D1DeviceContext_89(ptr, effect, rectangles, rectanglesCount))
    fun GetEffectInvalidRectangles(effect: CValuesRef<*>?, rectangles: CValuesRef<*>?, rectanglesCount: UInt): Int = memScoped { GetEffectInvalidRectangles(effect?.getPointer(this), rectangles?.getPointer(this), rectanglesCount) }
    fun GetEffectRequiredInputRectangles(renderEffect: CPointer<*>?, renderImageRectangle: CPointer<*>?, inputDescriptions: CPointer<*>?, requiredInputRects: CPointer<*>?, inputCount: UInt): Int = checkHresult(abiID2D1DeviceContext_90(ptr, renderEffect, renderImageRectangle, inputDescriptions, requiredInputRects, inputCount))
    fun GetEffectRequiredInputRectangles(renderEffect: CValuesRef<*>?, renderImageRectangle: CValuesRef<*>?, inputDescriptions: CValuesRef<*>?, requiredInputRects: CValuesRef<*>?, inputCount: UInt): Int = memScoped { GetEffectRequiredInputRectangles(renderEffect?.getPointer(this), renderImageRectangle?.getPointer(this), inputDescriptions?.getPointer(this), requiredInputRects?.getPointer(this), inputCount) }
    fun FillOpacityMask_91(opacityMask: CPointer<*>?, brush: CPointer<*>?, destinationRectangle: CPointer<*>?, sourceRectangle: CPointer<*>?): Unit = abiID2D1DeviceContext_91(ptr, opacityMask, brush, destinationRectangle, sourceRectangle)
    fun FillOpacityMask_91(opacityMask: CValuesRef<*>?, brush: CValuesRef<*>?, destinationRectangle: CValuesRef<*>?, sourceRectangle: CValuesRef<*>?): Unit = memScoped { FillOpacityMask_91(opacityMask?.getPointer(this), brush?.getPointer(this), destinationRectangle?.getPointer(this), sourceRectangle?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8f7fe7au, 0x191cu, 0x466du, 0xad95975678bda998uL)
    }
}

interface ID2D1DeviceContextImpl : ID2D1RenderTargetImpl {
    fun CreateBitmapFromWicBitmap_58(wicBitmapSource: COpaquePointer?, bitmapProperties: COpaquePointer?, bitmap: COpaquePointer?): Int
    fun CreateColorContext(space: Int, profile: COpaquePointer?, profileSize: UInt, colorContext: COpaquePointer?): Int
    fun CreateColorContextFromFilename(filename: COpaquePointer?, colorContext: COpaquePointer?): Int
    fun CreateColorContextFromWicColorContext(wicColorContext: COpaquePointer?, colorContext: COpaquePointer?): Int
    fun CreateBitmapFromDxgiSurface(surface: COpaquePointer?, bitmapProperties: COpaquePointer?, bitmap: COpaquePointer?): Int
    fun CreateEffect(effectId: COpaquePointer?, effect: COpaquePointer?): Int
    fun CreateGradientStopCollection_64(straightAlphaGradientStops: COpaquePointer?, straightAlphaGradientStopsCount: UInt, preInterpolationSpace: Int, postInterpolationSpace: Int, bufferPrecision: Int, extendMode: Int, colorInterpolationMode: Int, gradientStopCollection1: COpaquePointer?): Int
    fun CreateImageBrush(image: COpaquePointer?, imageBrushProperties: COpaquePointer?, brushProperties: COpaquePointer?, imageBrush: COpaquePointer?): Int
    fun CreateBitmapBrush_66(bitmap: COpaquePointer?, bitmapBrushProperties: COpaquePointer?, brushProperties: COpaquePointer?, bitmapBrush: COpaquePointer?): Int
    fun CreateCommandList(commandList: COpaquePointer?): Int
    fun IsDxgiFormatSupported(format: Int): Int
    fun IsBufferPrecisionSupported(bufferPrecision: Int): Int
    fun GetImageLocalBounds(image: COpaquePointer?, localBounds: COpaquePointer?): Int
    fun GetImageWorldBounds(image: COpaquePointer?, worldBounds: COpaquePointer?): Int
    fun GetPrimitiveBlend(): Int
    fun GetUnitMode(): Int
    fun InvalidateEffectInputRectangle(effect: COpaquePointer?, input: UInt, inputRectangle: COpaquePointer?): Int
    fun GetEffectInvalidRectangleCount(effect: COpaquePointer?, rectangleCount: COpaquePointer?): Int
    fun GetEffectInvalidRectangles(effect: COpaquePointer?, rectangles: COpaquePointer?, rectanglesCount: UInt): Int
    fun GetEffectRequiredInputRectangles(renderEffect: COpaquePointer?, renderImageRectangle: COpaquePointer?, inputDescriptions: COpaquePointer?, requiredInputRects: COpaquePointer?, inputCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8f7fe7au, 0x191cu, 0x466du, 0xad95975678bda998uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe8f7fe7au, 0x191cu, 0x466du, 0xad95975678bda998uL), guidOf(0x2cd90694u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateBitmapFromWicBitmap(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateSharedBitmap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateBitmapBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateSolidColorBrush(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateGradientStopCollection(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateLinearGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateRadialGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateCompatibleRenderTarget(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateLayer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateMesh(a0) } },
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
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).GetAntialiasMode() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).GetTextAntialiasMode() } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).Flush(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).EndDraw(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).IsSupported(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateBitmapFromWicBitmap_58(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateColorContext(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateColorContextFromFilename(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateColorContextFromWicColorContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateBitmapFromDxgiSurface(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateEffect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateGradientStopCollection_64(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateImageBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateBitmapBrush_66(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).CreateCommandList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1DeviceContextImpl).IsDxgiFormatSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1DeviceContextImpl).IsBufferPrecisionSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).GetImageLocalBounds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).GetImageWorldBounds(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).GetPrimitiveBlend() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).GetUnitMode() } },
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).InvalidateEffectInputRectangle(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContextImpl).GetEffectInvalidRectangleCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1DeviceContextImpl).GetEffectInvalidRectangles(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as ID2D1DeviceContextImpl).GetEffectRequiredInputRectangles(a0, a1, a2, a3, a4) } },
                null,
            ))
        }
    }
}

private fun abiID2D1DeviceContext1_92(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: CPointer<*>?): Int = method(self, 92).toCPointer<CFunction<(Long, Long, Float, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiID2D1DeviceContext1_93(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: Float, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 93).toCPointer<CFunction<(Long, Long, Float, Float, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), address(a4))

private fun abiID2D1DeviceContext1_94(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 94).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

open class ID2D1DeviceContext1(ptr: COpaquePointer) : ID2D1DeviceContext(ptr) {
    fun CreateFilledGeometryRealization(geometry: CPointer<*>?, flatteningTolerance: Float, geometryRealization: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext1_92(ptr, geometry, flatteningTolerance, geometryRealization))
    fun CreateFilledGeometryRealization(geometry: CValuesRef<*>?, flatteningTolerance: Float, geometryRealization: CValuesRef<*>?): Int = memScoped { CreateFilledGeometryRealization(geometry?.getPointer(this), flatteningTolerance, geometryRealization?.getPointer(this)) }
    fun CreateStrokedGeometryRealization(geometry: CPointer<*>?, flatteningTolerance: Float, strokeWidth: Float, strokeStyle: CPointer<*>?, geometryRealization: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext1_93(ptr, geometry, flatteningTolerance, strokeWidth, strokeStyle, geometryRealization))
    fun CreateStrokedGeometryRealization(geometry: CValuesRef<*>?, flatteningTolerance: Float, strokeWidth: Float, strokeStyle: CValuesRef<*>?, geometryRealization: CValuesRef<*>?): Int = memScoped { CreateStrokedGeometryRealization(geometry?.getPointer(this), flatteningTolerance, strokeWidth, strokeStyle?.getPointer(this), geometryRealization?.getPointer(this)) }
    fun DrawGeometryRealization(geometryRealization: CPointer<*>?, brush: CPointer<*>?): Unit = abiID2D1DeviceContext1_94(ptr, geometryRealization, brush)
    fun DrawGeometryRealization(geometryRealization: CValuesRef<*>?, brush: CValuesRef<*>?): Unit = memScoped { DrawGeometryRealization(geometryRealization?.getPointer(this), brush?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd37f57e4u, 0x6908u, 0x459fu, 0xa199e72f24f79987uL)
    }
}

interface ID2D1DeviceContext1Impl : ID2D1DeviceContextImpl {
    fun CreateFilledGeometryRealization(geometry: COpaquePointer?, flatteningTolerance: Float, geometryRealization: COpaquePointer?): Int
    fun CreateStrokedGeometryRealization(geometry: COpaquePointer?, flatteningTolerance: Float, strokeWidth: Float, strokeStyle: COpaquePointer?, geometryRealization: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd37f57e4u, 0x6908u, 0x459fu, 0xa199e72f24f79987uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd37f57e4u, 0x6908u, 0x459fu, 0xa199e72f24f79987uL), guidOf(0xe8f7fe7au, 0x191cu, 0x466du, 0xad95975678bda998uL), guidOf(0x2cd90694u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateBitmapFromWicBitmap(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateSharedBitmap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateBitmapBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateSolidColorBrush(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateGradientStopCollection(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateLinearGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateRadialGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateCompatibleRenderTarget(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateLayer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateMesh(a0) } },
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
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).GetAntialiasMode() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).GetTextAntialiasMode() } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).Flush(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).EndDraw(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).IsSupported(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateBitmapFromWicBitmap_58(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateColorContext(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateColorContextFromFilename(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateColorContextFromWicColorContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateBitmapFromDxgiSurface(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateEffect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateGradientStopCollection_64(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateImageBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateBitmapBrush_66(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateCommandList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1DeviceContext1Impl).IsDxgiFormatSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1DeviceContext1Impl).IsBufferPrecisionSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).GetImageLocalBounds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).GetImageWorldBounds(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).GetPrimitiveBlend() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).GetUnitMode() } },
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).InvalidateEffectInputRectangle(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).GetEffectInvalidRectangleCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1DeviceContext1Impl).GetEffectInvalidRectangles(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as ID2D1DeviceContext1Impl).GetEffectRequiredInputRectangles(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateFilledGeometryRealization(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext1Impl).CreateStrokedGeometryRealization(a0, a1, a2, a3, a4) } },
                null,
            ))
        }
    }
}

private fun abiID2D1DeviceContext2_95(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 95).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1DeviceContext2_96(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 96).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1DeviceContext2_97(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 97).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiID2D1DeviceContext2_98(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 98).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiID2D1DeviceContext2_99(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 99).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3.toInt(), address(a4), address(a5))

private fun abiID2D1DeviceContext2_100(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 100).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, a3, address(a4))

private fun abiID2D1DeviceContext2_101(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 101).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1DeviceContext2_102(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Unit = method(self, 102).toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID2D1DeviceContext2_103(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 103).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1DeviceContext2_104(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Unit = method(self, 104).toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID2D1DeviceContext2_105(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 105).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ID2D1DeviceContext2(ptr: COpaquePointer) : ID2D1DeviceContext1(ptr) {
    fun CreateInk(startPoint: CPointer<*>?, ink: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext2_95(ptr, startPoint, ink))
    fun CreateInk(startPoint: CValuesRef<*>?, ink: CValuesRef<*>?): Int = memScoped { CreateInk(startPoint?.getPointer(this), ink?.getPointer(this)) }
    fun CreateInkStyle(inkStyleProperties: CPointer<*>?, inkStyle: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext2_96(ptr, inkStyleProperties, inkStyle))
    fun CreateInkStyle(inkStyleProperties: CValuesRef<*>?, inkStyle: CValuesRef<*>?): Int = memScoped { CreateInkStyle(inkStyleProperties?.getPointer(this), inkStyle?.getPointer(this)) }
    fun CreateGradientMesh(patches: CPointer<*>?, patchesCount: UInt, gradientMesh: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext2_97(ptr, patches, patchesCount, gradientMesh))
    fun CreateGradientMesh(patches: CValuesRef<*>?, patchesCount: UInt, gradientMesh: CValuesRef<*>?): Int = memScoped { CreateGradientMesh(patches?.getPointer(this), patchesCount, gradientMesh?.getPointer(this)) }
    fun CreateImageSourceFromWic(wicBitmapSource: CPointer<*>?, loadingOptions: Int, alphaMode: Int, imageSource: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext2_98(ptr, wicBitmapSource, loadingOptions, alphaMode, imageSource))
    fun CreateImageSourceFromWic(wicBitmapSource: CValuesRef<*>?, loadingOptions: Int, alphaMode: Int, imageSource: CValuesRef<*>?): Int = memScoped { CreateImageSourceFromWic(wicBitmapSource?.getPointer(this), loadingOptions, alphaMode, imageSource?.getPointer(this)) }
    fun CreateLookupTable3D(precision: Int, extents: CPointer<*>?, data: CPointer<*>?, dataCount: UInt, strides: CPointer<*>?, lookupTable: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext2_99(ptr, precision, extents, data, dataCount, strides, lookupTable))
    fun CreateLookupTable3D(precision: Int, extents: CValuesRef<*>?, data: CValuesRef<*>?, dataCount: UInt, strides: CValuesRef<*>?, lookupTable: CValuesRef<*>?): Int = memScoped { CreateLookupTable3D(precision, extents?.getPointer(this), data?.getPointer(this), dataCount, strides?.getPointer(this), lookupTable?.getPointer(this)) }
    fun CreateImageSourceFromDxgi(surfaces: CPointer<*>?, surfaceCount: UInt, colorSpace: Int, options: Int, imageSource: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext2_100(ptr, surfaces, surfaceCount, colorSpace, options, imageSource))
    fun CreateImageSourceFromDxgi(surfaces: CValuesRef<*>?, surfaceCount: UInt, colorSpace: Int, options: Int, imageSource: CValuesRef<*>?): Int = memScoped { CreateImageSourceFromDxgi(surfaces?.getPointer(this), surfaceCount, colorSpace, options, imageSource?.getPointer(this)) }
    fun GetGradientMeshWorldBounds(gradientMesh: CPointer<*>?, pBounds: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext2_101(ptr, gradientMesh, pBounds))
    fun GetGradientMeshWorldBounds(gradientMesh: CValuesRef<*>?, pBounds: CValuesRef<*>?): Int = memScoped { GetGradientMeshWorldBounds(gradientMesh?.getPointer(this), pBounds?.getPointer(this)) }
    fun DrawInk(ink: CPointer<*>?, brush: CPointer<*>?, inkStyle: CPointer<*>?): Unit = abiID2D1DeviceContext2_102(ptr, ink, brush, inkStyle)
    fun DrawInk(ink: CValuesRef<*>?, brush: CValuesRef<*>?, inkStyle: CValuesRef<*>?): Unit = memScoped { DrawInk(ink?.getPointer(this), brush?.getPointer(this), inkStyle?.getPointer(this)) }
    fun DrawGradientMesh(gradientMesh: CPointer<*>?): Unit = abiID2D1DeviceContext2_103(ptr, gradientMesh)
    fun DrawGradientMesh(gradientMesh: CValuesRef<*>?): Unit = memScoped { DrawGradientMesh(gradientMesh?.getPointer(this)) }
    fun DrawGdiMetafile_104(gdiMetafile: CPointer<*>?, destinationRectangle: CPointer<*>?, sourceRectangle: CPointer<*>?): Unit = abiID2D1DeviceContext2_104(ptr, gdiMetafile, destinationRectangle, sourceRectangle)
    fun DrawGdiMetafile_104(gdiMetafile: CValuesRef<*>?, destinationRectangle: CValuesRef<*>?, sourceRectangle: CValuesRef<*>?): Unit = memScoped { DrawGdiMetafile_104(gdiMetafile?.getPointer(this), destinationRectangle?.getPointer(this), sourceRectangle?.getPointer(this)) }
    fun CreateTransformedImageSource(imageSource: CPointer<*>?, properties: CPointer<*>?, transformedImageSource: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext2_105(ptr, imageSource, properties, transformedImageSource))
    fun CreateTransformedImageSource(imageSource: CValuesRef<*>?, properties: CValuesRef<*>?, transformedImageSource: CValuesRef<*>?): Int = memScoped { CreateTransformedImageSource(imageSource?.getPointer(this), properties?.getPointer(this), transformedImageSource?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x394ea6a3u, 0xc34u, 0x4321u, 0x950b6ca20f0be6c7uL)
    }
}

interface ID2D1DeviceContext2Impl : ID2D1DeviceContext1Impl {
    fun CreateInk(startPoint: COpaquePointer?, ink: COpaquePointer?): Int
    fun CreateInkStyle(inkStyleProperties: COpaquePointer?, inkStyle: COpaquePointer?): Int
    fun CreateGradientMesh(patches: COpaquePointer?, patchesCount: UInt, gradientMesh: COpaquePointer?): Int
    fun CreateImageSourceFromWic(wicBitmapSource: COpaquePointer?, loadingOptions: Int, alphaMode: Int, imageSource: COpaquePointer?): Int
    fun CreateLookupTable3D(precision: Int, extents: COpaquePointer?, data: COpaquePointer?, dataCount: UInt, strides: COpaquePointer?, lookupTable: COpaquePointer?): Int
    fun CreateImageSourceFromDxgi(surfaces: COpaquePointer?, surfaceCount: UInt, colorSpace: Int, options: Int, imageSource: COpaquePointer?): Int
    fun GetGradientMeshWorldBounds(gradientMesh: COpaquePointer?, pBounds: COpaquePointer?): Int
    fun CreateTransformedImageSource(imageSource: COpaquePointer?, properties: COpaquePointer?, transformedImageSource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x394ea6a3u, 0xc34u, 0x4321u, 0x950b6ca20f0be6c7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x394ea6a3u, 0xc34u, 0x4321u, 0x950b6ca20f0be6c7uL), guidOf(0xd37f57e4u, 0x6908u, 0x459fu, 0xa199e72f24f79987uL), guidOf(0xe8f7fe7au, 0x191cu, 0x466du, 0xad95975678bda998uL), guidOf(0x2cd90694u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateBitmapFromWicBitmap(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateSharedBitmap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateBitmapBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateSolidColorBrush(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateGradientStopCollection(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateLinearGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateRadialGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateCompatibleRenderTarget(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateLayer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateMesh(a0) } },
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
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).GetAntialiasMode() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).GetTextAntialiasMode() } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).Flush(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).EndDraw(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).IsSupported(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateBitmapFromWicBitmap_58(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateColorContext(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateColorContextFromFilename(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateColorContextFromWicColorContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateBitmapFromDxgiSurface(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateEffect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateGradientStopCollection_64(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateImageBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateBitmapBrush_66(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateCommandList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1DeviceContext2Impl).IsDxgiFormatSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1DeviceContext2Impl).IsBufferPrecisionSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).GetImageLocalBounds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).GetImageWorldBounds(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).GetPrimitiveBlend() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).GetUnitMode() } },
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).InvalidateEffectInputRectangle(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).GetEffectInvalidRectangleCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1DeviceContext2Impl).GetEffectInvalidRectangles(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as ID2D1DeviceContext2Impl).GetEffectRequiredInputRectangles(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateFilledGeometryRealization(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateStrokedGeometryRealization(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateInk(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateInkStyle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateGradientMesh(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateImageSourceFromWic(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateLookupTable3D(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateImageSourceFromDxgi(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).GetGradientMeshWorldBounds(a0, a1) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext2Impl).CreateTransformedImageSource(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiID2D1DeviceContext3_106(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 106).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1DeviceContext3_107(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: Int, a5: Int): Unit = method(self, 107).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), a4, a5)

open class ID2D1DeviceContext3(ptr: COpaquePointer) : ID2D1DeviceContext2(ptr) {
    fun CreateSpriteBatch(spriteBatch: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext3_106(ptr, spriteBatch))
    fun CreateSpriteBatch(spriteBatch: CValuesRef<*>?): Int = memScoped { CreateSpriteBatch(spriteBatch?.getPointer(this)) }
    fun DrawSpriteBatch(spriteBatch: CPointer<*>?, startIndex: UInt, spriteCount: UInt, bitmap: CPointer<*>?, interpolationMode: Int, spriteOptions: Int): Unit = abiID2D1DeviceContext3_107(ptr, spriteBatch, startIndex, spriteCount, bitmap, interpolationMode, spriteOptions)
    fun DrawSpriteBatch(spriteBatch: CValuesRef<*>?, startIndex: UInt, spriteCount: UInt, bitmap: CValuesRef<*>?, interpolationMode: Int, spriteOptions: Int): Unit = memScoped { DrawSpriteBatch(spriteBatch?.getPointer(this), startIndex, spriteCount, bitmap?.getPointer(this), interpolationMode, spriteOptions) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x235a7496u, 0x8351u, 0x414cu, 0xbcd46672ab2d8e00uL)
    }
}

interface ID2D1DeviceContext3Impl : ID2D1DeviceContext2Impl {
    fun CreateSpriteBatch(spriteBatch: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x235a7496u, 0x8351u, 0x414cu, 0xbcd46672ab2d8e00uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x235a7496u, 0x8351u, 0x414cu, 0xbcd46672ab2d8e00uL), guidOf(0x394ea6a3u, 0xc34u, 0x4321u, 0x950b6ca20f0be6c7uL), guidOf(0xd37f57e4u, 0x6908u, 0x459fu, 0xa199e72f24f79987uL), guidOf(0xe8f7fe7au, 0x191cu, 0x466du, 0xad95975678bda998uL), guidOf(0x2cd90694u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateBitmapFromWicBitmap(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateSharedBitmap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateBitmapBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateSolidColorBrush(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateGradientStopCollection(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateLinearGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateRadialGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateCompatibleRenderTarget(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateLayer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateMesh(a0) } },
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
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).GetAntialiasMode() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).GetTextAntialiasMode() } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).Flush(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).EndDraw(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).IsSupported(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateBitmapFromWicBitmap_58(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateColorContext(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateColorContextFromFilename(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateColorContextFromWicColorContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateBitmapFromDxgiSurface(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateEffect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateGradientStopCollection_64(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateImageBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateBitmapBrush_66(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateCommandList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1DeviceContext3Impl).IsDxgiFormatSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1DeviceContext3Impl).IsBufferPrecisionSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).GetImageLocalBounds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).GetImageWorldBounds(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).GetPrimitiveBlend() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).GetUnitMode() } },
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).InvalidateEffectInputRectangle(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).GetEffectInvalidRectangleCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1DeviceContext3Impl).GetEffectInvalidRectangles(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as ID2D1DeviceContext3Impl).GetEffectRequiredInputRectangles(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateFilledGeometryRealization(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateStrokedGeometryRealization(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateInk(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateInkStyle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateGradientMesh(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateImageSourceFromWic(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateLookupTable3D(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateImageSourceFromDxgi(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).GetGradientMeshWorldBounds(a0, a1) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateTransformedImageSource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext3Impl).CreateSpriteBatch(a0) } },
                null,
            ))
        }
    }
}

private fun abiID2D1DeviceContext4_108(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 108).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1DeviceContext4_109(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: Int, a8: Int): Unit = method(self, 109).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Int, Int, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5), a6.toInt(), a7, a8)

private fun abiID2D1DeviceContext4_110(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: Int): Unit = memScoped { method(self, 110).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a1), address(a2), address(a3), a4.toInt(), a5) }

private fun abiID2D1DeviceContext4_111(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a2: CPointer<*>?, a3: Int, a4: Int): Unit = memScoped { method(self, 111).toCPointer<CFunction<(Long, Int, Long, Long, Int, Int) -> Unit>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a2), a3, a4) }

private fun abiID2D1DeviceContext4_112(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: Int): Unit = memScoped { method(self, 112).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a1), address(a2), address(a3), a4.toInt(), a5) }

private fun abiID2D1DeviceContext4_113(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a2: CPointer<*>?, a3: Float, a4: UShort, a5: Int, a6: CPointer<*>?, a7: Float, a8: Float, a9: CPointer<*>?, a10: CPointer<*>?): Int = memScoped { method(self, 113).toCPointer<CFunction<(Long, Int, Long, Long, Float, Int, Int, Long, Float, Float, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a2), a3, a4.toInt(), a5, address(a6), a7, a8, address(a9), address(a10)) }

private fun abiID2D1DeviceContext4_114(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a1: CPointer<*>?, a2: Float, a3: UShort, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: UInt, a9: CPointer<*>?, a10: CPointer<*>?): Int = memScoped { method(self, 114).toCPointer<CFunction<(Long, Long, Long, Float, Int, Int, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a1), a2, a3.toInt(), a4, address(a5), address(a6), address(a7), a8.toInt(), address(a9), address(a10)) }

open class ID2D1DeviceContext4(ptr: COpaquePointer) : ID2D1DeviceContext3(ptr) {
    fun CreateSvgGlyphStyle(svgGlyphStyle: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext4_108(ptr, svgGlyphStyle))
    fun CreateSvgGlyphStyle(svgGlyphStyle: CValuesRef<*>?): Int = memScoped { CreateSvgGlyphStyle(svgGlyphStyle?.getPointer(this)) }
    fun DrawText_109(string: CPointer<*>?, stringLength: UInt, textFormat: CPointer<*>?, layoutRect: CPointer<*>?, defaultFillBrush: CPointer<*>?, svgGlyphStyle: CPointer<*>?, colorPaletteIndex: UInt, options: Int, measuringMode: Int): Unit = abiID2D1DeviceContext4_109(ptr, string, stringLength, textFormat, layoutRect, defaultFillBrush, svgGlyphStyle, colorPaletteIndex, options, measuringMode)
    fun DrawText_109(string: CValuesRef<*>?, stringLength: UInt, textFormat: CValuesRef<*>?, layoutRect: CValuesRef<*>?, defaultFillBrush: CValuesRef<*>?, svgGlyphStyle: CValuesRef<*>?, colorPaletteIndex: UInt, options: Int, measuringMode: Int): Unit = memScoped { DrawText_109(string?.getPointer(this), stringLength, textFormat?.getPointer(this), layoutRect?.getPointer(this), defaultFillBrush?.getPointer(this), svgGlyphStyle?.getPointer(this), colorPaletteIndex, options, measuringMode) }
    fun DrawTextLayout_110(origin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, textLayout: CPointer<*>?, defaultFillBrush: CPointer<*>?, svgGlyphStyle: CPointer<*>?, colorPaletteIndex: UInt, options: Int): Unit = abiID2D1DeviceContext4_110(ptr, origin, textLayout, defaultFillBrush, svgGlyphStyle, colorPaletteIndex, options)
    fun DrawTextLayout_110(origin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, textLayout: CValuesRef<*>?, defaultFillBrush: CValuesRef<*>?, svgGlyphStyle: CValuesRef<*>?, colorPaletteIndex: UInt, options: Int): Unit = memScoped { DrawTextLayout_110(origin, textLayout?.getPointer(this), defaultFillBrush?.getPointer(this), svgGlyphStyle?.getPointer(this), colorPaletteIndex, options) }
    fun DrawColorBitmapGlyphRun(glyphImageFormat: Int, baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CPointer<*>?, measuringMode: Int, bitmapSnapOption: Int): Unit = abiID2D1DeviceContext4_111(ptr, glyphImageFormat, baselineOrigin, glyphRun, measuringMode, bitmapSnapOption)
    fun DrawColorBitmapGlyphRun(glyphImageFormat: Int, baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CValuesRef<*>?, measuringMode: Int, bitmapSnapOption: Int): Unit = memScoped { DrawColorBitmapGlyphRun(glyphImageFormat, baselineOrigin, glyphRun?.getPointer(this), measuringMode, bitmapSnapOption) }
    fun DrawSvgGlyphRun(baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CPointer<*>?, defaultFillBrush: CPointer<*>?, svgGlyphStyle: CPointer<*>?, colorPaletteIndex: UInt, measuringMode: Int): Unit = abiID2D1DeviceContext4_112(ptr, baselineOrigin, glyphRun, defaultFillBrush, svgGlyphStyle, colorPaletteIndex, measuringMode)
    fun DrawSvgGlyphRun(baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CValuesRef<*>?, defaultFillBrush: CValuesRef<*>?, svgGlyphStyle: CValuesRef<*>?, colorPaletteIndex: UInt, measuringMode: Int): Unit = memScoped { DrawSvgGlyphRun(baselineOrigin, glyphRun?.getPointer(this), defaultFillBrush?.getPointer(this), svgGlyphStyle?.getPointer(this), colorPaletteIndex, measuringMode) }
    fun GetColorBitmapGlyphImage(glyphImageFormat: Int, glyphOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, fontFace: CPointer<*>?, fontEmSize: Float, glyphIndex: UShort, isSideways: Int, worldTransform: CPointer<*>?, dpiX: Float, dpiY: Float, glyphTransform: CPointer<*>?, glyphImage: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext4_113(ptr, glyphImageFormat, glyphOrigin, fontFace, fontEmSize, glyphIndex, isSideways, worldTransform, dpiX, dpiY, glyphTransform, glyphImage))
    fun GetColorBitmapGlyphImage(glyphImageFormat: Int, glyphOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, fontFace: CValuesRef<*>?, fontEmSize: Float, glyphIndex: UShort, isSideways: Int, worldTransform: CValuesRef<*>?, dpiX: Float, dpiY: Float, glyphTransform: CValuesRef<*>?, glyphImage: CValuesRef<*>?): Int = memScoped { GetColorBitmapGlyphImage(glyphImageFormat, glyphOrigin, fontFace?.getPointer(this), fontEmSize, glyphIndex, isSideways, worldTransform?.getPointer(this), dpiX, dpiY, glyphTransform?.getPointer(this), glyphImage?.getPointer(this)) }
    fun GetSvgGlyphImage(glyphOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, fontFace: CPointer<*>?, fontEmSize: Float, glyphIndex: UShort, isSideways: Int, worldTransform: CPointer<*>?, defaultFillBrush: CPointer<*>?, svgGlyphStyle: CPointer<*>?, colorPaletteIndex: UInt, glyphTransform: CPointer<*>?, glyphImage: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext4_114(ptr, glyphOrigin, fontFace, fontEmSize, glyphIndex, isSideways, worldTransform, defaultFillBrush, svgGlyphStyle, colorPaletteIndex, glyphTransform, glyphImage))
    fun GetSvgGlyphImage(glyphOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, fontFace: CValuesRef<*>?, fontEmSize: Float, glyphIndex: UShort, isSideways: Int, worldTransform: CValuesRef<*>?, defaultFillBrush: CValuesRef<*>?, svgGlyphStyle: CValuesRef<*>?, colorPaletteIndex: UInt, glyphTransform: CValuesRef<*>?, glyphImage: CValuesRef<*>?): Int = memScoped { GetSvgGlyphImage(glyphOrigin, fontFace?.getPointer(this), fontEmSize, glyphIndex, isSideways, worldTransform?.getPointer(this), defaultFillBrush?.getPointer(this), svgGlyphStyle?.getPointer(this), colorPaletteIndex, glyphTransform?.getPointer(this), glyphImage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c427831u, 0x3d90u, 0x4476u, 0xb647c4fae349e4dbuL)
    }
}

interface ID2D1DeviceContext4Impl : ID2D1DeviceContext3Impl {
    fun CreateSvgGlyphStyle(svgGlyphStyle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c427831u, 0x3d90u, 0x4476u, 0xb647c4fae349e4dbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8c427831u, 0x3d90u, 0x4476u, 0xb647c4fae349e4dbuL), guidOf(0x235a7496u, 0x8351u, 0x414cu, 0xbcd46672ab2d8e00uL), guidOf(0x394ea6a3u, 0xc34u, 0x4321u, 0x950b6ca20f0be6c7uL), guidOf(0xd37f57e4u, 0x6908u, 0x459fu, 0xa199e72f24f79987uL), guidOf(0xe8f7fe7au, 0x191cu, 0x466du, 0xad95975678bda998uL), guidOf(0x2cd90694u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateBitmapFromWicBitmap(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateSharedBitmap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateBitmapBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateSolidColorBrush(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateGradientStopCollection(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateLinearGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateRadialGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateCompatibleRenderTarget(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateLayer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateMesh(a0) } },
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
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).GetAntialiasMode() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).GetTextAntialiasMode() } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).Flush(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).EndDraw(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).IsSupported(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateBitmapFromWicBitmap_58(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateColorContext(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateColorContextFromFilename(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateColorContextFromWicColorContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateBitmapFromDxgiSurface(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateEffect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateGradientStopCollection_64(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateImageBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateBitmapBrush_66(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateCommandList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1DeviceContext4Impl).IsDxgiFormatSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1DeviceContext4Impl).IsBufferPrecisionSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).GetImageLocalBounds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).GetImageWorldBounds(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).GetPrimitiveBlend() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).GetUnitMode() } },
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).InvalidateEffectInputRectangle(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).GetEffectInvalidRectangleCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1DeviceContext4Impl).GetEffectInvalidRectangles(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as ID2D1DeviceContext4Impl).GetEffectRequiredInputRectangles(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateFilledGeometryRealization(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateStrokedGeometryRealization(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateInk(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateInkStyle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateGradientMesh(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateImageSourceFromWic(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateLookupTable3D(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateImageSourceFromDxgi(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).GetGradientMeshWorldBounds(a0, a1) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateTransformedImageSource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateSpriteBatch(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext4Impl).CreateSvgGlyphStyle(a0) } },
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

private fun abiID2D1DeviceContext5_115(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.graphics.direct2d.common.D2D_SIZE_F>, a2: CPointer<*>?): Int = memScoped { method(self, 115).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_SIZE_F>()), address(a2)) }

private fun abiID2D1DeviceContext5_116(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 116).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1DeviceContext5_117(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 117).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiID2D1DeviceContext5_118(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 118).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ID2D1DeviceContext5(ptr: COpaquePointer) : ID2D1DeviceContext4(ptr) {
    fun CreateSvgDocument(inputXmlStream: CPointer<*>?, viewportSize: CValue<windows.win32.graphics.direct2d.common.D2D_SIZE_F>, svgDocument: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext5_115(ptr, inputXmlStream, viewportSize, svgDocument))
    fun CreateSvgDocument(inputXmlStream: CValuesRef<*>?, viewportSize: CValue<windows.win32.graphics.direct2d.common.D2D_SIZE_F>, svgDocument: CValuesRef<*>?): Int = memScoped { CreateSvgDocument(inputXmlStream?.getPointer(this), viewportSize, svgDocument?.getPointer(this)) }
    fun DrawSvgDocument(svgDocument: CPointer<*>?): Unit = abiID2D1DeviceContext5_116(ptr, svgDocument)
    fun DrawSvgDocument(svgDocument: CValuesRef<*>?): Unit = memScoped { DrawSvgDocument(svgDocument?.getPointer(this)) }
    fun CreateColorContextFromDxgiColorSpace(colorSpace: Int, colorContext: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext5_117(ptr, colorSpace, colorContext))
    fun CreateColorContextFromDxgiColorSpace(colorSpace: Int, colorContext: CValuesRef<*>?): Int = memScoped { CreateColorContextFromDxgiColorSpace(colorSpace, colorContext?.getPointer(this)) }
    fun CreateColorContextFromSimpleColorProfile(simpleProfile: CPointer<*>?, colorContext: CPointer<*>?): Int = checkHresult(abiID2D1DeviceContext5_118(ptr, simpleProfile, colorContext))
    fun CreateColorContextFromSimpleColorProfile(simpleProfile: CValuesRef<*>?, colorContext: CValuesRef<*>?): Int = memScoped { CreateColorContextFromSimpleColorProfile(simpleProfile?.getPointer(this), colorContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7836d248u, 0x68ccu, 0x4df6u, 0xb9e8de991bf62eb7uL)
    }
}

interface ID2D1DeviceContext5Impl : ID2D1DeviceContext4Impl {
    fun CreateColorContextFromDxgiColorSpace(colorSpace: Int, colorContext: COpaquePointer?): Int
    fun CreateColorContextFromSimpleColorProfile(simpleProfile: COpaquePointer?, colorContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7836d248u, 0x68ccu, 0x4df6u, 0xb9e8de991bf62eb7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7836d248u, 0x68ccu, 0x4df6u, 0xb9e8de991bf62eb7uL), guidOf(0x8c427831u, 0x3d90u, 0x4476u, 0xb647c4fae349e4dbuL), guidOf(0x235a7496u, 0x8351u, 0x414cu, 0xbcd46672ab2d8e00uL), guidOf(0x394ea6a3u, 0xc34u, 0x4321u, 0x950b6ca20f0be6c7uL), guidOf(0xd37f57e4u, 0x6908u, 0x459fu, 0xa199e72f24f79987uL), guidOf(0xe8f7fe7au, 0x191cu, 0x466du, 0xad95975678bda998uL), guidOf(0x2cd90694u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateBitmapFromWicBitmap(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateSharedBitmap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateBitmapBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateSolidColorBrush(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateGradientStopCollection(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateLinearGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateRadialGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateCompatibleRenderTarget(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateLayer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateMesh(a0) } },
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
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).GetAntialiasMode() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).GetTextAntialiasMode() } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).Flush(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).EndDraw(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).IsSupported(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateBitmapFromWicBitmap_58(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateColorContext(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateColorContextFromFilename(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateColorContextFromWicColorContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateBitmapFromDxgiSurface(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateEffect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateGradientStopCollection_64(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateImageBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateBitmapBrush_66(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateCommandList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1DeviceContext5Impl).IsDxgiFormatSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1DeviceContext5Impl).IsBufferPrecisionSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).GetImageLocalBounds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).GetImageWorldBounds(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).GetPrimitiveBlend() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).GetUnitMode() } },
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).InvalidateEffectInputRectangle(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).GetEffectInvalidRectangleCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1DeviceContext5Impl).GetEffectInvalidRectangles(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as ID2D1DeviceContext5Impl).GetEffectRequiredInputRectangles(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateFilledGeometryRealization(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateStrokedGeometryRealization(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateInk(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateInkStyle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateGradientMesh(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateImageSourceFromWic(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateLookupTable3D(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateImageSourceFromDxgi(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).GetGradientMeshWorldBounds(a0, a1) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateTransformedImageSource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateSpriteBatch(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateSvgGlyphStyle(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateColorContextFromDxgiColorSpace(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext5Impl).CreateColorContextFromSimpleColorProfile(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1DeviceContext6_119(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int): Unit = method(self, 119).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1, address(a2), address(a3), a4)

open class ID2D1DeviceContext6(ptr: COpaquePointer) : ID2D1DeviceContext5(ptr) {
    fun BlendImage(image: CPointer<*>?, blendMode: Int, targetOffset: CPointer<*>?, imageRectangle: CPointer<*>?, interpolationMode: Int): Unit = abiID2D1DeviceContext6_119(ptr, image, blendMode, targetOffset, imageRectangle, interpolationMode)
    fun BlendImage(image: CValuesRef<*>?, blendMode: Int, targetOffset: CValuesRef<*>?, imageRectangle: CValuesRef<*>?, interpolationMode: Int): Unit = memScoped { BlendImage(image?.getPointer(this), blendMode, targetOffset?.getPointer(this), imageRectangle?.getPointer(this), interpolationMode) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x985f7e37u, 0x4ed0u, 0x4a19u, 0x98a315b0edfde306uL)
    }
}

interface ID2D1DeviceContext6Impl : ID2D1DeviceContext5Impl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x985f7e37u, 0x4ed0u, 0x4a19u, 0x98a315b0edfde306uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x985f7e37u, 0x4ed0u, 0x4a19u, 0x98a315b0edfde306uL), guidOf(0x7836d248u, 0x68ccu, 0x4df6u, 0xb9e8de991bf62eb7uL), guidOf(0x8c427831u, 0x3d90u, 0x4476u, 0xb647c4fae349e4dbuL), guidOf(0x235a7496u, 0x8351u, 0x414cu, 0xbcd46672ab2d8e00uL), guidOf(0x394ea6a3u, 0xc34u, 0x4321u, 0x950b6ca20f0be6c7uL), guidOf(0xd37f57e4u, 0x6908u, 0x459fu, 0xa199e72f24f79987uL), guidOf(0xe8f7fe7au, 0x191cu, 0x466du, 0xad95975678bda998uL), guidOf(0x2cd90694u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateBitmapFromWicBitmap(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateSharedBitmap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateBitmapBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateSolidColorBrush(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateGradientStopCollection(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateLinearGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateRadialGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateCompatibleRenderTarget(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateLayer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateMesh(a0) } },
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
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).GetAntialiasMode() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).GetTextAntialiasMode() } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).Flush(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).EndDraw(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).IsSupported(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateBitmapFromWicBitmap_58(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateColorContext(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateColorContextFromFilename(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateColorContextFromWicColorContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateBitmapFromDxgiSurface(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateEffect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateGradientStopCollection_64(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateImageBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateBitmapBrush_66(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateCommandList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1DeviceContext6Impl).IsDxgiFormatSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1DeviceContext6Impl).IsBufferPrecisionSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).GetImageLocalBounds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).GetImageWorldBounds(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).GetPrimitiveBlend() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).GetUnitMode() } },
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).InvalidateEffectInputRectangle(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).GetEffectInvalidRectangleCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1DeviceContext6Impl).GetEffectInvalidRectangles(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as ID2D1DeviceContext6Impl).GetEffectRequiredInputRectangles(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateFilledGeometryRealization(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateStrokedGeometryRealization(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateInk(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateInkStyle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateGradientMesh(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateImageSourceFromWic(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateLookupTable3D(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateImageSourceFromDxgi(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).GetGradientMeshWorldBounds(a0, a1) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateTransformedImageSource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateSpriteBatch(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateSvgGlyphStyle(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateColorContextFromDxgiColorSpace(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext6Impl).CreateColorContextFromSimpleColorProfile(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiID2D1DeviceContext7_120(self: COpaquePointer?): Int = method(self, 120).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1DeviceContext7_121(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: Int): Unit = memScoped { method(self, 121).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a1), address(a2), a3.toInt(), a4) }

private fun abiID2D1DeviceContext7_122(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: Int, a7: Int): Unit = memScoped { method(self, 122).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Int) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a1), address(a2), address(a3), address(a4), a5.toInt(), a6, a7) }

open class ID2D1DeviceContext7(ptr: COpaquePointer) : ID2D1DeviceContext6(ptr) {
    fun GetPaintFeatureLevel(): Int = abiID2D1DeviceContext7_120(ptr)
    fun DrawPaintGlyphRun(baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CPointer<*>?, defaultFillBrush: CPointer<*>?, colorPaletteIndex: UInt, measuringMode: Int): Unit = abiID2D1DeviceContext7_121(ptr, baselineOrigin, glyphRun, defaultFillBrush, colorPaletteIndex, measuringMode)
    fun DrawPaintGlyphRun(baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CValuesRef<*>?, defaultFillBrush: CValuesRef<*>?, colorPaletteIndex: UInt, measuringMode: Int): Unit = memScoped { DrawPaintGlyphRun(baselineOrigin, glyphRun?.getPointer(this), defaultFillBrush?.getPointer(this), colorPaletteIndex, measuringMode) }
    fun DrawGlyphRunWithColorSupport(baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CPointer<*>?, glyphRunDescription: CPointer<*>?, foregroundBrush: CPointer<*>?, svgGlyphStyle: CPointer<*>?, colorPaletteIndex: UInt, measuringMode: Int, bitmapSnapOption: Int): Unit = abiID2D1DeviceContext7_122(ptr, baselineOrigin, glyphRun, glyphRunDescription, foregroundBrush, svgGlyphStyle, colorPaletteIndex, measuringMode, bitmapSnapOption)
    fun DrawGlyphRunWithColorSupport(baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CValuesRef<*>?, glyphRunDescription: CValuesRef<*>?, foregroundBrush: CValuesRef<*>?, svgGlyphStyle: CValuesRef<*>?, colorPaletteIndex: UInt, measuringMode: Int, bitmapSnapOption: Int): Unit = memScoped { DrawGlyphRunWithColorSupport(baselineOrigin, glyphRun?.getPointer(this), glyphRunDescription?.getPointer(this), foregroundBrush?.getPointer(this), svgGlyphStyle?.getPointer(this), colorPaletteIndex, measuringMode, bitmapSnapOption) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec891cf7u, 0x9b69u, 0x4851u, 0x9def4e0915771e62uL)
    }
}

interface ID2D1DeviceContext7Impl : ID2D1DeviceContext6Impl {
    fun GetPaintFeatureLevel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec891cf7u, 0x9b69u, 0x4851u, 0x9def4e0915771e62uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xec891cf7u, 0x9b69u, 0x4851u, 0x9def4e0915771e62uL), guidOf(0x985f7e37u, 0x4ed0u, 0x4a19u, 0x98a315b0edfde306uL), guidOf(0x7836d248u, 0x68ccu, 0x4df6u, 0xb9e8de991bf62eb7uL), guidOf(0x8c427831u, 0x3d90u, 0x4476u, 0xb647c4fae349e4dbuL), guidOf(0x235a7496u, 0x8351u, 0x414cu, 0xbcd46672ab2d8e00uL), guidOf(0x394ea6a3u, 0xc34u, 0x4321u, 0x950b6ca20f0be6c7uL), guidOf(0xd37f57e4u, 0x6908u, 0x459fu, 0xa199e72f24f79987uL), guidOf(0xe8f7fe7au, 0x191cu, 0x466du, 0xad95975678bda998uL), guidOf(0x2cd90694u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateBitmapFromWicBitmap(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateSharedBitmap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateBitmapBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateSolidColorBrush(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateGradientStopCollection(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateLinearGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateRadialGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateCompatibleRenderTarget(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateLayer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateMesh(a0) } },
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
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).GetAntialiasMode() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).GetTextAntialiasMode() } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).Flush(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).EndDraw(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).IsSupported(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateBitmapFromWicBitmap_58(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateColorContext(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateColorContextFromFilename(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateColorContextFromWicColorContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateBitmapFromDxgiSurface(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateEffect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateGradientStopCollection_64(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateImageBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateBitmapBrush_66(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateCommandList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1DeviceContext7Impl).IsDxgiFormatSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1DeviceContext7Impl).IsBufferPrecisionSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).GetImageLocalBounds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).GetImageWorldBounds(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).GetPrimitiveBlend() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).GetUnitMode() } },
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).InvalidateEffectInputRectangle(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).GetEffectInvalidRectangleCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1DeviceContext7Impl).GetEffectInvalidRectangles(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as ID2D1DeviceContext7Impl).GetEffectRequiredInputRectangles(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateFilledGeometryRealization(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateStrokedGeometryRealization(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateInk(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateInkStyle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateGradientMesh(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateImageSourceFromWic(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateLookupTable3D(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateImageSourceFromDxgi(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).GetGradientMeshWorldBounds(a0, a1) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateTransformedImageSource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateSpriteBatch(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateSvgGlyphStyle(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateColorContextFromDxgiColorSpace(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).CreateColorContextFromSimpleColorProfile(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1DeviceContext7Impl).GetPaintFeatureLevel() } },
                null,
                null,
            ))
        }
    }
}

private fun abiID2D1DrawInfo_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiID2D1DrawInfo_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiID2D1DrawInfo_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiID2D1DrawInfo_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiID2D1DrawInfo_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4))

open class ID2D1DrawInfo(ptr: COpaquePointer) : ID2D1RenderInfo(ptr) {
    fun SetPixelShaderConstantBuffer(buffer: CPointer<*>?, bufferCount: UInt): Int = checkHresult(abiID2D1DrawInfo_7(ptr, buffer, bufferCount))
    fun SetPixelShaderConstantBuffer(buffer: CValuesRef<*>?, bufferCount: UInt): Int = memScoped { SetPixelShaderConstantBuffer(buffer?.getPointer(this), bufferCount) }
    fun SetResourceTexture(textureIndex: UInt, resourceTexture: CPointer<*>?): Int = checkHresult(abiID2D1DrawInfo_8(ptr, textureIndex, resourceTexture))
    fun SetResourceTexture(textureIndex: UInt, resourceTexture: CValuesRef<*>?): Int = memScoped { SetResourceTexture(textureIndex, resourceTexture?.getPointer(this)) }
    fun SetVertexShaderConstantBuffer(buffer: CPointer<*>?, bufferCount: UInt): Int = checkHresult(abiID2D1DrawInfo_9(ptr, buffer, bufferCount))
    fun SetVertexShaderConstantBuffer(buffer: CValuesRef<*>?, bufferCount: UInt): Int = memScoped { SetVertexShaderConstantBuffer(buffer?.getPointer(this), bufferCount) }
    fun SetPixelShader(shaderId: CPointer<*>?, pixelOptions: Int): Int = checkHresult(abiID2D1DrawInfo_10(ptr, shaderId, pixelOptions))
    fun SetPixelShader(shaderId: CValuesRef<*>?, pixelOptions: Int): Int = memScoped { SetPixelShader(shaderId?.getPointer(this), pixelOptions) }
    fun SetVertexProcessing(vertexBuffer: CPointer<*>?, vertexOptions: Int, blendDescription: CPointer<*>?, vertexRange: CPointer<*>?, vertexShader: CPointer<*>?): Int = checkHresult(abiID2D1DrawInfo_11(ptr, vertexBuffer, vertexOptions, blendDescription, vertexRange, vertexShader))
    fun SetVertexProcessing(vertexBuffer: CValuesRef<*>?, vertexOptions: Int, blendDescription: CValuesRef<*>?, vertexRange: CValuesRef<*>?, vertexShader: CValuesRef<*>?): Int = memScoped { SetVertexProcessing(vertexBuffer?.getPointer(this), vertexOptions, blendDescription?.getPointer(this), vertexRange?.getPointer(this), vertexShader?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x693ce632u, 0x7f2fu, 0x45deu, 0x93fe18d88b37aa21uL)
    }
}

interface ID2D1DrawInfoImpl : ID2D1RenderInfoImpl {
    fun SetPixelShaderConstantBuffer(buffer: COpaquePointer?, bufferCount: UInt): Int
    fun SetResourceTexture(textureIndex: UInt, resourceTexture: COpaquePointer?): Int
    fun SetVertexShaderConstantBuffer(buffer: COpaquePointer?, bufferCount: UInt): Int
    fun SetPixelShader(shaderId: COpaquePointer?, pixelOptions: Int): Int
    fun SetVertexProcessing(vertexBuffer: COpaquePointer?, vertexOptions: Int, blendDescription: COpaquePointer?, vertexRange: COpaquePointer?, vertexShader: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x693ce632u, 0x7f2fu, 0x45deu, 0x93fe18d88b37aa21uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x693ce632u, 0x7f2fu, 0x45deu, 0x93fe18d88b37aa21uL), guidOf(0x519ae1bdu, 0xd19au, 0x420du, 0xb849364f594776b7uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ID2D1DrawInfoImpl).SetOutputBuffer(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ID2D1DrawInfoImpl).SetPixelShaderConstantBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID2D1DrawInfoImpl).SetResourceTexture(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ID2D1DrawInfoImpl).SetVertexShaderConstantBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ID2D1DrawInfoImpl).SetPixelShader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DrawInfoImpl).SetVertexProcessing(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiID2D1DrawTransform_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID2D1DrawTransform(ptr: COpaquePointer) : ID2D1Transform(ptr) {
    fun SetDrawInfo(drawInfo: CPointer<*>?): Int = checkHresult(abiID2D1DrawTransform_7(ptr, drawInfo))
    fun SetDrawInfo(drawInfo: CValuesRef<*>?): Int = memScoped { SetDrawInfo(drawInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36bfdcb6u, 0x9739u, 0x435du, 0xa30da653beff6a6fuL)
    }
}

interface ID2D1DrawTransformImpl : ID2D1TransformImpl {
    fun SetDrawInfo(drawInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36bfdcb6u, 0x9739u, 0x435du, 0xa30da653beff6a6fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x36bfdcb6u, 0x9739u, 0x435du, 0xa30da653beff6a6fuL), guidOf(0xef1a287du, 0x342au, 0x4f76u, 0x8fdbda0d6ea9f92buL), guidOf(0xb2efe1e7u, 0x729fu, 0x4102u, 0x949f505fa21bf666uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1DrawTransformImpl).MapOutputRectToInputRects(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1DrawTransformImpl).MapInputRectsToOutputRect(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1DrawTransformImpl).SetDrawInfo(a0) } },
            ))
        }
    }
}

private fun abiID2D1DrawingStateBlock_4(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 4).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1DrawingStateBlock_5(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 5).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1DrawingStateBlock_6(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 6).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1DrawingStateBlock_7(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1DrawingStateBlock(ptr: COpaquePointer) : ID2D1Resource(ptr) {
    fun GetDescription(stateDescription: CPointer<*>?): Unit = abiID2D1DrawingStateBlock_4(ptr, stateDescription)
    fun GetDescription(stateDescription: CValuesRef<*>?): Unit = memScoped { GetDescription(stateDescription?.getPointer(this)) }
    fun SetDescription(stateDescription: CPointer<*>?): Unit = abiID2D1DrawingStateBlock_5(ptr, stateDescription)
    fun SetDescription(stateDescription: CValuesRef<*>?): Unit = memScoped { SetDescription(stateDescription?.getPointer(this)) }
    fun SetTextRenderingParams(textRenderingParams: CPointer<*>?): Unit = abiID2D1DrawingStateBlock_6(ptr, textRenderingParams)
    fun SetTextRenderingParams(textRenderingParams: CValuesRef<*>?): Unit = memScoped { SetTextRenderingParams(textRenderingParams?.getPointer(this)) }
    fun GetTextRenderingParams(textRenderingParams: CPointer<*>?): Unit = abiID2D1DrawingStateBlock_7(ptr, textRenderingParams)
    fun GetTextRenderingParams(textRenderingParams: CValuesRef<*>?): Unit = memScoped { GetTextRenderingParams(textRenderingParams?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28506e39u, 0xebf6u, 0x46a1u, 0xbb47fd85565ab957uL)
    }
}

interface ID2D1DrawingStateBlockImpl : ID2D1ResourceImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28506e39u, 0xebf6u, 0x46a1u, 0xbb47fd85565ab957uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x28506e39u, 0xebf6u, 0x46a1u, 0xbb47fd85565ab957uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiID2D1DrawingStateBlock1_8(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 8).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1DrawingStateBlock1_9(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 9).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1DrawingStateBlock1(ptr: COpaquePointer) : ID2D1DrawingStateBlock(ptr) {
    fun GetDescription_8(stateDescription: CPointer<*>?): Unit = abiID2D1DrawingStateBlock1_8(ptr, stateDescription)
    fun GetDescription_8(stateDescription: CValuesRef<*>?): Unit = memScoped { GetDescription_8(stateDescription?.getPointer(this)) }
    fun SetDescription_9(stateDescription: CPointer<*>?): Unit = abiID2D1DrawingStateBlock1_9(ptr, stateDescription)
    fun SetDescription_9(stateDescription: CValuesRef<*>?): Unit = memScoped { SetDescription_9(stateDescription?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x689f1f85u, 0xc72eu, 0x4e33u, 0x8f1985754efd5aceuL)
    }
}

interface ID2D1DrawingStateBlock1Impl : ID2D1DrawingStateBlockImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x689f1f85u, 0xc72eu, 0x4e33u, 0x8f1985754efd5aceuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x689f1f85u, 0xc72eu, 0x4e33u, 0x8f1985754efd5aceuL), guidOf(0x28506e39u, 0xebf6u, 0x46a1u, 0xbb47fd85565ab957uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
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

private fun abiID2D1Effect_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Unit = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Int) -> Unit>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiID2D1Effect_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiID2D1Effect_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Unit = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(self), a0.toInt(), address(a1))

private fun abiID2D1Effect_17(self: COpaquePointer?): UInt = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID2D1Effect_18(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 18).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1Effect(ptr: COpaquePointer) : ID2D1Properties(ptr) {
    fun SetInput(index: UInt, input: CPointer<*>?, invalidate: Int): Unit = abiID2D1Effect_14(ptr, index, input, invalidate)
    fun SetInput(index: UInt, input: CValuesRef<*>?, invalidate: Int): Unit = memScoped { SetInput(index, input?.getPointer(this), invalidate) }
    fun SetInputCount(inputCount: UInt): Int = checkHresult(abiID2D1Effect_15(ptr, inputCount))
    fun GetInput(index: UInt, input: CPointer<*>?): Unit = abiID2D1Effect_16(ptr, index, input)
    fun GetInput(index: UInt, input: CValuesRef<*>?): Unit = memScoped { GetInput(index, input?.getPointer(this)) }
    fun GetInputCount(): UInt = abiID2D1Effect_17(ptr)
    fun GetOutput(outputImage: CPointer<*>?): Unit = abiID2D1Effect_18(ptr, outputImage)
    fun GetOutput(outputImage: CValuesRef<*>?): Unit = memScoped { GetOutput(outputImage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28211a43u, 0x7d89u, 0x476fu, 0x81812d6159b220aduL)
    }
}

interface ID2D1EffectImpl : ID2D1PropertiesImpl {
    fun SetInputCount(inputCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28211a43u, 0x7d89u, 0x476fu, 0x81812d6159b220aduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x28211a43u, 0x7d89u, 0x476fu, 0x81812d6159b220aduL), guidOf(0x483473d7u, 0xcd46u, 0x4f9du, 0x9d3a3112aa80159duL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1EffectImpl).GetPropertyName(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ID2D1EffectImpl).GetType(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ID2D1EffectImpl).SetValueByName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ID2D1EffectImpl).SetValue(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ID2D1EffectImpl).GetValueByName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ID2D1EffectImpl).GetValue(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectImpl).GetSubProperties(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ID2D1EffectImpl).SetInputCount(a0) } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiID2D1EffectContext_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1EffectContext_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1EffectContext_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiID2D1EffectContext_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1EffectContext_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiID2D1EffectContext_8(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiID2D1EffectContext_9(self: COpaquePointer?, a0: CValue<platform.windows.POINT>, a1: CPointer<*>?): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.POINT>()), address(a1)) }

private fun abiID2D1EffectContext_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1EffectContext_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiID2D1EffectContext_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiID2D1EffectContext_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiID2D1EffectContext_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1EffectContext_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), address(a5))

private fun abiID2D1EffectContext_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1EffectContext_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiID2D1EffectContext_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1EffectContext_19(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), address(a3))

private fun abiID2D1EffectContext_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1EffectContext_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1EffectContext_22(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

private fun abiID2D1EffectContext_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ID2D1EffectContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDpi(dpiX: CPointer<*>?, dpiY: CPointer<*>?): Unit = abiID2D1EffectContext_3(ptr, dpiX, dpiY)
    fun GetDpi(dpiX: CValuesRef<*>?, dpiY: CValuesRef<*>?): Unit = memScoped { GetDpi(dpiX?.getPointer(this), dpiY?.getPointer(this)) }
    fun CreateEffect(effectId: CPointer<*>?, effect: CPointer<*>?): Int = checkHresult(abiID2D1EffectContext_4(ptr, effectId, effect))
    fun CreateEffect(effectId: CValuesRef<*>?, effect: CValuesRef<*>?): Int = memScoped { CreateEffect(effectId?.getPointer(this), effect?.getPointer(this)) }
    fun GetMaximumSupportedFeatureLevel(featureLevels: CPointer<*>?, featureLevelsCount: UInt, maximumSupportedFeatureLevel: CPointer<*>?): Int = checkHresult(abiID2D1EffectContext_5(ptr, featureLevels, featureLevelsCount, maximumSupportedFeatureLevel))
    fun GetMaximumSupportedFeatureLevel(featureLevels: CValuesRef<*>?, featureLevelsCount: UInt, maximumSupportedFeatureLevel: CValuesRef<*>?): Int = memScoped { GetMaximumSupportedFeatureLevel(featureLevels?.getPointer(this), featureLevelsCount, maximumSupportedFeatureLevel?.getPointer(this)) }
    fun CreateTransformNodeFromEffect(effect: CPointer<*>?, transformNode: CPointer<*>?): Int = checkHresult(abiID2D1EffectContext_6(ptr, effect, transformNode))
    fun CreateTransformNodeFromEffect(effect: CValuesRef<*>?, transformNode: CValuesRef<*>?): Int = memScoped { CreateTransformNodeFromEffect(effect?.getPointer(this), transformNode?.getPointer(this)) }
    fun CreateBlendTransform(numInputs: UInt, blendDescription: CPointer<*>?, transform: CPointer<*>?): Int = checkHresult(abiID2D1EffectContext_7(ptr, numInputs, blendDescription, transform))
    fun CreateBlendTransform(numInputs: UInt, blendDescription: CValuesRef<*>?, transform: CValuesRef<*>?): Int = memScoped { CreateBlendTransform(numInputs, blendDescription?.getPointer(this), transform?.getPointer(this)) }
    fun CreateBorderTransform(extendModeX: Int, extendModeY: Int, transform: CPointer<*>?): Int = checkHresult(abiID2D1EffectContext_8(ptr, extendModeX, extendModeY, transform))
    fun CreateBorderTransform(extendModeX: Int, extendModeY: Int, transform: CValuesRef<*>?): Int = memScoped { CreateBorderTransform(extendModeX, extendModeY, transform?.getPointer(this)) }
    fun CreateOffsetTransform(offset: CValue<platform.windows.POINT>, transform: CPointer<*>?): Int = checkHresult(abiID2D1EffectContext_9(ptr, offset, transform))
    fun CreateOffsetTransform(offset: CValue<platform.windows.POINT>, transform: CValuesRef<*>?): Int = memScoped { CreateOffsetTransform(offset, transform?.getPointer(this)) }
    fun CreateBoundsAdjustmentTransform(outputRectangle: CPointer<*>?, transform: CPointer<*>?): Int = checkHresult(abiID2D1EffectContext_10(ptr, outputRectangle, transform))
    fun CreateBoundsAdjustmentTransform(outputRectangle: CValuesRef<*>?, transform: CValuesRef<*>?): Int = memScoped { CreateBoundsAdjustmentTransform(outputRectangle?.getPointer(this), transform?.getPointer(this)) }
    fun LoadPixelShader(shaderId: CPointer<*>?, shaderBuffer: CPointer<*>?, shaderBufferCount: UInt): Int = checkHresult(abiID2D1EffectContext_11(ptr, shaderId, shaderBuffer, shaderBufferCount))
    fun LoadPixelShader(shaderId: CValuesRef<*>?, shaderBuffer: CValuesRef<*>?, shaderBufferCount: UInt): Int = memScoped { LoadPixelShader(shaderId?.getPointer(this), shaderBuffer?.getPointer(this), shaderBufferCount) }
    fun LoadVertexShader(resourceId: CPointer<*>?, shaderBuffer: CPointer<*>?, shaderBufferCount: UInt): Int = checkHresult(abiID2D1EffectContext_12(ptr, resourceId, shaderBuffer, shaderBufferCount))
    fun LoadVertexShader(resourceId: CValuesRef<*>?, shaderBuffer: CValuesRef<*>?, shaderBufferCount: UInt): Int = memScoped { LoadVertexShader(resourceId?.getPointer(this), shaderBuffer?.getPointer(this), shaderBufferCount) }
    fun LoadComputeShader(resourceId: CPointer<*>?, shaderBuffer: CPointer<*>?, shaderBufferCount: UInt): Int = checkHresult(abiID2D1EffectContext_13(ptr, resourceId, shaderBuffer, shaderBufferCount))
    fun LoadComputeShader(resourceId: CValuesRef<*>?, shaderBuffer: CValuesRef<*>?, shaderBufferCount: UInt): Int = memScoped { LoadComputeShader(resourceId?.getPointer(this), shaderBuffer?.getPointer(this), shaderBufferCount) }
    fun IsShaderLoaded(shaderId: CPointer<*>?): Int = abiID2D1EffectContext_14(ptr, shaderId)
    fun IsShaderLoaded(shaderId: CValuesRef<*>?): Int = memScoped { IsShaderLoaded(shaderId?.getPointer(this)) }
    fun CreateResourceTexture(resourceId: CPointer<*>?, resourceTextureProperties: CPointer<*>?, data: CPointer<*>?, strides: CPointer<*>?, dataSize: UInt, resourceTexture: CPointer<*>?): Int = checkHresult(abiID2D1EffectContext_15(ptr, resourceId, resourceTextureProperties, data, strides, dataSize, resourceTexture))
    fun CreateResourceTexture(resourceId: CValuesRef<*>?, resourceTextureProperties: CValuesRef<*>?, data: CValuesRef<*>?, strides: CValuesRef<*>?, dataSize: UInt, resourceTexture: CValuesRef<*>?): Int = memScoped { CreateResourceTexture(resourceId?.getPointer(this), resourceTextureProperties?.getPointer(this), data?.getPointer(this), strides?.getPointer(this), dataSize, resourceTexture?.getPointer(this)) }
    fun FindResourceTexture(resourceId: CPointer<*>?, resourceTexture: CPointer<*>?): Int = checkHresult(abiID2D1EffectContext_16(ptr, resourceId, resourceTexture))
    fun FindResourceTexture(resourceId: CValuesRef<*>?, resourceTexture: CValuesRef<*>?): Int = memScoped { FindResourceTexture(resourceId?.getPointer(this), resourceTexture?.getPointer(this)) }
    fun CreateVertexBuffer(vertexBufferProperties: CPointer<*>?, resourceId: CPointer<*>?, customVertexBufferProperties: CPointer<*>?, buffer: CPointer<*>?): Int = checkHresult(abiID2D1EffectContext_17(ptr, vertexBufferProperties, resourceId, customVertexBufferProperties, buffer))
    fun CreateVertexBuffer(vertexBufferProperties: CValuesRef<*>?, resourceId: CValuesRef<*>?, customVertexBufferProperties: CValuesRef<*>?, buffer: CValuesRef<*>?): Int = memScoped { CreateVertexBuffer(vertexBufferProperties?.getPointer(this), resourceId?.getPointer(this), customVertexBufferProperties?.getPointer(this), buffer?.getPointer(this)) }
    fun FindVertexBuffer(resourceId: CPointer<*>?, buffer: CPointer<*>?): Int = checkHresult(abiID2D1EffectContext_18(ptr, resourceId, buffer))
    fun FindVertexBuffer(resourceId: CValuesRef<*>?, buffer: CValuesRef<*>?): Int = memScoped { FindVertexBuffer(resourceId?.getPointer(this), buffer?.getPointer(this)) }
    fun CreateColorContext(space: Int, profile: CPointer<*>?, profileSize: UInt, colorContext: CPointer<*>?): Int = checkHresult(abiID2D1EffectContext_19(ptr, space, profile, profileSize, colorContext))
    fun CreateColorContext(space: Int, profile: CValuesRef<*>?, profileSize: UInt, colorContext: CValuesRef<*>?): Int = memScoped { CreateColorContext(space, profile?.getPointer(this), profileSize, colorContext?.getPointer(this)) }
    fun CreateColorContextFromFilename(filename: CPointer<*>?, colorContext: CPointer<*>?): Int = checkHresult(abiID2D1EffectContext_20(ptr, filename, colorContext))
    fun CreateColorContextFromFilename(filename: CValuesRef<*>?, colorContext: CValuesRef<*>?): Int = memScoped { CreateColorContextFromFilename(filename?.getPointer(this), colorContext?.getPointer(this)) }
    fun CreateColorContextFromWicColorContext(wicColorContext: CPointer<*>?, colorContext: CPointer<*>?): Int = checkHresult(abiID2D1EffectContext_21(ptr, wicColorContext, colorContext))
    fun CreateColorContextFromWicColorContext(wicColorContext: CValuesRef<*>?, colorContext: CValuesRef<*>?): Int = memScoped { CreateColorContextFromWicColorContext(wicColorContext?.getPointer(this), colorContext?.getPointer(this)) }
    fun CheckFeatureSupport(feature: Int, featureSupportData: CPointer<*>?, featureSupportDataSize: UInt): Int = checkHresult(abiID2D1EffectContext_22(ptr, feature, featureSupportData, featureSupportDataSize))
    fun CheckFeatureSupport(feature: Int, featureSupportData: CValuesRef<*>?, featureSupportDataSize: UInt): Int = memScoped { CheckFeatureSupport(feature, featureSupportData?.getPointer(this), featureSupportDataSize) }
    fun IsBufferPrecisionSupported(bufferPrecision: Int): Int = abiID2D1EffectContext_23(ptr, bufferPrecision)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d9f916bu, 0x27dcu, 0x4ad7u, 0xb4f164945340f563uL)
    }
}

interface ID2D1EffectContextImpl {
    fun CreateEffect(effectId: COpaquePointer?, effect: COpaquePointer?): Int
    fun GetMaximumSupportedFeatureLevel(featureLevels: COpaquePointer?, featureLevelsCount: UInt, maximumSupportedFeatureLevel: COpaquePointer?): Int
    fun CreateTransformNodeFromEffect(effect: COpaquePointer?, transformNode: COpaquePointer?): Int
    fun CreateBlendTransform(numInputs: UInt, blendDescription: COpaquePointer?, transform: COpaquePointer?): Int
    fun CreateBorderTransform(extendModeX: Int, extendModeY: Int, transform: COpaquePointer?): Int
    fun CreateBoundsAdjustmentTransform(outputRectangle: COpaquePointer?, transform: COpaquePointer?): Int
    fun LoadPixelShader(shaderId: COpaquePointer?, shaderBuffer: COpaquePointer?, shaderBufferCount: UInt): Int
    fun LoadVertexShader(resourceId: COpaquePointer?, shaderBuffer: COpaquePointer?, shaderBufferCount: UInt): Int
    fun LoadComputeShader(resourceId: COpaquePointer?, shaderBuffer: COpaquePointer?, shaderBufferCount: UInt): Int
    fun IsShaderLoaded(shaderId: COpaquePointer?): Int
    fun CreateResourceTexture(resourceId: COpaquePointer?, resourceTextureProperties: COpaquePointer?, data: COpaquePointer?, strides: COpaquePointer?, dataSize: UInt, resourceTexture: COpaquePointer?): Int
    fun FindResourceTexture(resourceId: COpaquePointer?, resourceTexture: COpaquePointer?): Int
    fun CreateVertexBuffer(vertexBufferProperties: COpaquePointer?, resourceId: COpaquePointer?, customVertexBufferProperties: COpaquePointer?, buffer: COpaquePointer?): Int
    fun FindVertexBuffer(resourceId: COpaquePointer?, buffer: COpaquePointer?): Int
    fun CreateColorContext(space: Int, profile: COpaquePointer?, profileSize: UInt, colorContext: COpaquePointer?): Int
    fun CreateColorContextFromFilename(filename: COpaquePointer?, colorContext: COpaquePointer?): Int
    fun CreateColorContextFromWicColorContext(wicColorContext: COpaquePointer?, colorContext: COpaquePointer?): Int
    fun CheckFeatureSupport(feature: Int, featureSupportData: COpaquePointer?, featureSupportDataSize: UInt): Int
    fun IsBufferPrecisionSupported(bufferPrecision: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d9f916bu, 0x27dcu, 0x4ad7u, 0xb4f164945340f563uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3d9f916bu, 0x27dcu, 0x4ad7u, 0xb4f164945340f563uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContextImpl).CreateEffect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContextImpl).GetMaximumSupportedFeatureLevel(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContextImpl).CreateTransformNodeFromEffect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContextImpl).CreateBlendTransform(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContextImpl).CreateBorderTransform(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContextImpl).CreateBoundsAdjustmentTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1EffectContextImpl).LoadPixelShader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1EffectContextImpl).LoadVertexShader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1EffectContextImpl).LoadComputeShader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContextImpl).IsShaderLoaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContextImpl).CreateResourceTexture(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContextImpl).FindResourceTexture(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContextImpl).CreateVertexBuffer(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContextImpl).FindVertexBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContextImpl).CreateColorContext(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContextImpl).CreateColorContextFromFilename(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContextImpl).CreateColorContextFromWicColorContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1EffectContextImpl).CheckFeatureSupport(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1EffectContextImpl).IsBufferPrecisionSupported(a0) } },
            ))
        }
    }
}

private fun abiID2D1EffectContext1_24(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3.toInt(), address(a4), address(a5))

open class ID2D1EffectContext1(ptr: COpaquePointer) : ID2D1EffectContext(ptr) {
    fun CreateLookupTable3D(precision: Int, extents: CPointer<*>?, data: CPointer<*>?, dataCount: UInt, strides: CPointer<*>?, lookupTable: CPointer<*>?): Int = checkHresult(abiID2D1EffectContext1_24(ptr, precision, extents, data, dataCount, strides, lookupTable))
    fun CreateLookupTable3D(precision: Int, extents: CValuesRef<*>?, data: CValuesRef<*>?, dataCount: UInt, strides: CValuesRef<*>?, lookupTable: CValuesRef<*>?): Int = memScoped { CreateLookupTable3D(precision, extents?.getPointer(this), data?.getPointer(this), dataCount, strides?.getPointer(this), lookupTable?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84ab595au, 0xfc81u, 0x4546u, 0xbacde8ef4d8abe7auL)
    }
}

interface ID2D1EffectContext1Impl : ID2D1EffectContextImpl {
    fun CreateLookupTable3D(precision: Int, extents: COpaquePointer?, data: COpaquePointer?, dataCount: UInt, strides: COpaquePointer?, lookupTable: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84ab595au, 0xfc81u, 0x4546u, 0xbacde8ef4d8abe7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x84ab595au, 0xfc81u, 0x4546u, 0xbacde8ef4d8abe7auL), guidOf(0x3d9f916bu, 0x27dcu, 0x4ad7u, 0xb4f164945340f563uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext1Impl).CreateEffect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext1Impl).GetMaximumSupportedFeatureLevel(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext1Impl).CreateTransformNodeFromEffect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext1Impl).CreateBlendTransform(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext1Impl).CreateBorderTransform(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext1Impl).CreateBoundsAdjustmentTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1EffectContext1Impl).LoadPixelShader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1EffectContext1Impl).LoadVertexShader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1EffectContext1Impl).LoadComputeShader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext1Impl).IsShaderLoaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext1Impl).CreateResourceTexture(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext1Impl).FindResourceTexture(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext1Impl).CreateVertexBuffer(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext1Impl).FindVertexBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext1Impl).CreateColorContext(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext1Impl).CreateColorContextFromFilename(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext1Impl).CreateColorContextFromWicColorContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1EffectContext1Impl).CheckFeatureSupport(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1EffectContext1Impl).IsBufferPrecisionSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext1Impl).CreateLookupTable3D(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiID2D1EffectContext2_25(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiID2D1EffectContext2_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ID2D1EffectContext2(ptr: COpaquePointer) : ID2D1EffectContext1(ptr) {
    fun CreateColorContextFromDxgiColorSpace(colorSpace: Int, colorContext: CPointer<*>?): Int = checkHresult(abiID2D1EffectContext2_25(ptr, colorSpace, colorContext))
    fun CreateColorContextFromDxgiColorSpace(colorSpace: Int, colorContext: CValuesRef<*>?): Int = memScoped { CreateColorContextFromDxgiColorSpace(colorSpace, colorContext?.getPointer(this)) }
    fun CreateColorContextFromSimpleColorProfile(simpleProfile: CPointer<*>?, colorContext: CPointer<*>?): Int = checkHresult(abiID2D1EffectContext2_26(ptr, simpleProfile, colorContext))
    fun CreateColorContextFromSimpleColorProfile(simpleProfile: CValuesRef<*>?, colorContext: CValuesRef<*>?): Int = memScoped { CreateColorContextFromSimpleColorProfile(simpleProfile?.getPointer(this), colorContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x577ad2a0u, 0x9fc7u, 0x4ddau, 0x8b18dab810140052uL)
    }
}

interface ID2D1EffectContext2Impl : ID2D1EffectContext1Impl {
    fun CreateColorContextFromDxgiColorSpace(colorSpace: Int, colorContext: COpaquePointer?): Int
    fun CreateColorContextFromSimpleColorProfile(simpleProfile: COpaquePointer?, colorContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x577ad2a0u, 0x9fc7u, 0x4ddau, 0x8b18dab810140052uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x577ad2a0u, 0x9fc7u, 0x4ddau, 0x8b18dab810140052uL), guidOf(0x84ab595au, 0xfc81u, 0x4546u, 0xbacde8ef4d8abe7auL), guidOf(0x3d9f916bu, 0x27dcu, 0x4ad7u, 0xb4f164945340f563uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext2Impl).CreateEffect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext2Impl).GetMaximumSupportedFeatureLevel(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext2Impl).CreateTransformNodeFromEffect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext2Impl).CreateBlendTransform(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext2Impl).CreateBorderTransform(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext2Impl).CreateBoundsAdjustmentTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1EffectContext2Impl).LoadPixelShader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1EffectContext2Impl).LoadVertexShader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1EffectContext2Impl).LoadComputeShader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext2Impl).IsShaderLoaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext2Impl).CreateResourceTexture(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext2Impl).FindResourceTexture(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext2Impl).CreateVertexBuffer(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext2Impl).FindVertexBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext2Impl).CreateColorContext(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext2Impl).CreateColorContextFromFilename(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext2Impl).CreateColorContextFromWicColorContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1EffectContext2Impl).CheckFeatureSupport(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1EffectContext2Impl).IsBufferPrecisionSupported(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext2Impl).CreateLookupTable3D(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext2Impl).CreateColorContextFromDxgiColorSpace(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectContext2Impl).CreateColorContextFromSimpleColorProfile(a0, a1) } },
            ))
        }
    }
}

interface ID2D1EffectImplImpl {
    fun Initialize(effectContext: COpaquePointer?, transformGraph: COpaquePointer?): Int
    fun PrepareForRender(changeType: Int): Int
    fun SetGraph(transformGraph: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa248fd3fu, 0x3e6cu, 0x4e63u, 0x9f037f68ecc91db9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa248fd3fu, 0x3e6cu, 0x4e63u, 0x9f037f68ecc91db9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EffectImplImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1EffectImplImpl).PrepareForRender(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1EffectImplImpl).SetGraph(a0) } },
            ))
        }
    }
}

private fun abiID2D1EllipseGeometry_17(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 17).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1EllipseGeometry(ptr: COpaquePointer) : ID2D1Geometry(ptr) {
    fun GetEllipse(ellipse: CPointer<*>?): Unit = abiID2D1EllipseGeometry_17(ptr, ellipse)
    fun GetEllipse(ellipse: CValuesRef<*>?): Unit = memScoped { GetEllipse(ellipse?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906a4u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1EllipseGeometryImpl : ID2D1GeometryImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906a4u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd906a4u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd906a1u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1EllipseGeometryImpl).GetBounds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1EllipseGeometryImpl).GetWidenedBounds(a0, a1, a2, a3, a4) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1EllipseGeometryImpl).CompareWithGeometry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1EllipseGeometryImpl).Simplify(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1EllipseGeometryImpl).Tessellate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1EllipseGeometryImpl).CombineWithGeometry(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1EllipseGeometryImpl).Outline(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1EllipseGeometryImpl).ComputeArea(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1EllipseGeometryImpl).ComputeLength(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1EllipseGeometryImpl).ComputePointAtLength(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1EllipseGeometryImpl).Widen(a0, a1, a2, a3, a4) } },
                null,
            ))
        }
    }
}

private fun abiID2D1Factory_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1Factory_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1Factory_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1Factory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1Factory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1Factory_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), address(a3))

private fun abiID2D1Factory_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID2D1Factory_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1Factory_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiID2D1Factory_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID2D1Factory_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID2D1Factory_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID2D1Factory_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID2D1Factory_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ID2D1Factory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReloadSystemMetrics(): Int = checkHresult(abiID2D1Factory_3(ptr))
    fun GetDesktopDpi(dpiX: CPointer<*>?, dpiY: CPointer<*>?): Unit = abiID2D1Factory_4(ptr, dpiX, dpiY)
    fun GetDesktopDpi(dpiX: CValuesRef<*>?, dpiY: CValuesRef<*>?): Unit = memScoped { GetDesktopDpi(dpiX?.getPointer(this), dpiY?.getPointer(this)) }
    fun CreateRectangleGeometry(rectangle: CPointer<*>?, rectangleGeometry: CPointer<*>?): Int = checkHresult(abiID2D1Factory_5(ptr, rectangle, rectangleGeometry))
    fun CreateRectangleGeometry(rectangle: CValuesRef<*>?, rectangleGeometry: CValuesRef<*>?): Int = memScoped { CreateRectangleGeometry(rectangle?.getPointer(this), rectangleGeometry?.getPointer(this)) }
    fun CreateRoundedRectangleGeometry(roundedRectangle: CPointer<*>?, roundedRectangleGeometry: CPointer<*>?): Int = checkHresult(abiID2D1Factory_6(ptr, roundedRectangle, roundedRectangleGeometry))
    fun CreateRoundedRectangleGeometry(roundedRectangle: CValuesRef<*>?, roundedRectangleGeometry: CValuesRef<*>?): Int = memScoped { CreateRoundedRectangleGeometry(roundedRectangle?.getPointer(this), roundedRectangleGeometry?.getPointer(this)) }
    fun CreateEllipseGeometry(ellipse: CPointer<*>?, ellipseGeometry: CPointer<*>?): Int = checkHresult(abiID2D1Factory_7(ptr, ellipse, ellipseGeometry))
    fun CreateEllipseGeometry(ellipse: CValuesRef<*>?, ellipseGeometry: CValuesRef<*>?): Int = memScoped { CreateEllipseGeometry(ellipse?.getPointer(this), ellipseGeometry?.getPointer(this)) }
    fun CreateGeometryGroup(fillMode: Int, geometries: CPointer<*>?, geometriesCount: UInt, geometryGroup: CPointer<*>?): Int = checkHresult(abiID2D1Factory_8(ptr, fillMode, geometries, geometriesCount, geometryGroup))
    fun CreateGeometryGroup(fillMode: Int, geometries: CValuesRef<*>?, geometriesCount: UInt, geometryGroup: CValuesRef<*>?): Int = memScoped { CreateGeometryGroup(fillMode, geometries?.getPointer(this), geometriesCount, geometryGroup?.getPointer(this)) }
    fun CreateTransformedGeometry(sourceGeometry: CPointer<*>?, transform: CPointer<*>?, transformedGeometry: CPointer<*>?): Int = checkHresult(abiID2D1Factory_9(ptr, sourceGeometry, transform, transformedGeometry))
    fun CreateTransformedGeometry(sourceGeometry: CValuesRef<*>?, transform: CValuesRef<*>?, transformedGeometry: CValuesRef<*>?): Int = memScoped { CreateTransformedGeometry(sourceGeometry?.getPointer(this), transform?.getPointer(this), transformedGeometry?.getPointer(this)) }
    fun CreatePathGeometry(pathGeometry: CPointer<*>?): Int = checkHresult(abiID2D1Factory_10(ptr, pathGeometry))
    fun CreatePathGeometry(pathGeometry: CValuesRef<*>?): Int = memScoped { CreatePathGeometry(pathGeometry?.getPointer(this)) }
    fun CreateStrokeStyle(strokeStyleProperties: CPointer<*>?, dashes: CPointer<*>?, dashesCount: UInt, strokeStyle: CPointer<*>?): Int = checkHresult(abiID2D1Factory_11(ptr, strokeStyleProperties, dashes, dashesCount, strokeStyle))
    fun CreateStrokeStyle(strokeStyleProperties: CValuesRef<*>?, dashes: CValuesRef<*>?, dashesCount: UInt, strokeStyle: CValuesRef<*>?): Int = memScoped { CreateStrokeStyle(strokeStyleProperties?.getPointer(this), dashes?.getPointer(this), dashesCount, strokeStyle?.getPointer(this)) }
    fun CreateDrawingStateBlock(drawingStateDescription: CPointer<*>?, textRenderingParams: CPointer<*>?, drawingStateBlock: CPointer<*>?): Int = checkHresult(abiID2D1Factory_12(ptr, drawingStateDescription, textRenderingParams, drawingStateBlock))
    fun CreateDrawingStateBlock(drawingStateDescription: CValuesRef<*>?, textRenderingParams: CValuesRef<*>?, drawingStateBlock: CValuesRef<*>?): Int = memScoped { CreateDrawingStateBlock(drawingStateDescription?.getPointer(this), textRenderingParams?.getPointer(this), drawingStateBlock?.getPointer(this)) }
    fun CreateWicBitmapRenderTarget(target: CPointer<*>?, renderTargetProperties: CPointer<*>?, renderTarget: CPointer<*>?): Int = checkHresult(abiID2D1Factory_13(ptr, target, renderTargetProperties, renderTarget))
    fun CreateWicBitmapRenderTarget(target: CValuesRef<*>?, renderTargetProperties: CValuesRef<*>?, renderTarget: CValuesRef<*>?): Int = memScoped { CreateWicBitmapRenderTarget(target?.getPointer(this), renderTargetProperties?.getPointer(this), renderTarget?.getPointer(this)) }
    fun CreateHwndRenderTarget(renderTargetProperties: CPointer<*>?, hwndRenderTargetProperties: CPointer<*>?, hwndRenderTarget: CPointer<*>?): Int = checkHresult(abiID2D1Factory_14(ptr, renderTargetProperties, hwndRenderTargetProperties, hwndRenderTarget))
    fun CreateHwndRenderTarget(renderTargetProperties: CValuesRef<*>?, hwndRenderTargetProperties: CValuesRef<*>?, hwndRenderTarget: CValuesRef<*>?): Int = memScoped { CreateHwndRenderTarget(renderTargetProperties?.getPointer(this), hwndRenderTargetProperties?.getPointer(this), hwndRenderTarget?.getPointer(this)) }
    fun CreateDxgiSurfaceRenderTarget(dxgiSurface: CPointer<*>?, renderTargetProperties: CPointer<*>?, renderTarget: CPointer<*>?): Int = checkHresult(abiID2D1Factory_15(ptr, dxgiSurface, renderTargetProperties, renderTarget))
    fun CreateDxgiSurfaceRenderTarget(dxgiSurface: CValuesRef<*>?, renderTargetProperties: CValuesRef<*>?, renderTarget: CValuesRef<*>?): Int = memScoped { CreateDxgiSurfaceRenderTarget(dxgiSurface?.getPointer(this), renderTargetProperties?.getPointer(this), renderTarget?.getPointer(this)) }
    fun CreateDCRenderTarget(renderTargetProperties: CPointer<*>?, dcRenderTarget: CPointer<*>?): Int = checkHresult(abiID2D1Factory_16(ptr, renderTargetProperties, dcRenderTarget))
    fun CreateDCRenderTarget(renderTargetProperties: CValuesRef<*>?, dcRenderTarget: CValuesRef<*>?): Int = memScoped { CreateDCRenderTarget(renderTargetProperties?.getPointer(this), dcRenderTarget?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6152247u, 0x6f50u, 0x465au, 0x9245118bfd3b6007uL)
    }
}

interface ID2D1FactoryImpl {
    fun ReloadSystemMetrics(): Int
    fun CreateRectangleGeometry(rectangle: COpaquePointer?, rectangleGeometry: COpaquePointer?): Int
    fun CreateRoundedRectangleGeometry(roundedRectangle: COpaquePointer?, roundedRectangleGeometry: COpaquePointer?): Int
    fun CreateEllipseGeometry(ellipse: COpaquePointer?, ellipseGeometry: COpaquePointer?): Int
    fun CreateGeometryGroup(fillMode: Int, geometries: COpaquePointer?, geometriesCount: UInt, geometryGroup: COpaquePointer?): Int
    fun CreateTransformedGeometry(sourceGeometry: COpaquePointer?, transform: COpaquePointer?, transformedGeometry: COpaquePointer?): Int
    fun CreatePathGeometry(pathGeometry: COpaquePointer?): Int
    fun CreateStrokeStyle(strokeStyleProperties: COpaquePointer?, dashes: COpaquePointer?, dashesCount: UInt, strokeStyle: COpaquePointer?): Int
    fun CreateDrawingStateBlock(drawingStateDescription: COpaquePointer?, textRenderingParams: COpaquePointer?, drawingStateBlock: COpaquePointer?): Int
    fun CreateWicBitmapRenderTarget(target: COpaquePointer?, renderTargetProperties: COpaquePointer?, renderTarget: COpaquePointer?): Int
    fun CreateHwndRenderTarget(renderTargetProperties: COpaquePointer?, hwndRenderTargetProperties: COpaquePointer?, hwndRenderTarget: COpaquePointer?): Int
    fun CreateDxgiSurfaceRenderTarget(dxgiSurface: COpaquePointer?, renderTargetProperties: COpaquePointer?, renderTarget: COpaquePointer?): Int
    fun CreateDCRenderTarget(renderTargetProperties: COpaquePointer?, dcRenderTarget: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6152247u, 0x6f50u, 0x465au, 0x9245118bfd3b6007uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6152247u, 0x6f50u, 0x465au, 0x9245118bfd3b6007uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1FactoryImpl).ReloadSystemMetrics() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1FactoryImpl).CreateRectangleGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1FactoryImpl).CreateRoundedRectangleGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1FactoryImpl).CreateEllipseGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1FactoryImpl).CreateGeometryGroup(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1FactoryImpl).CreateTransformedGeometry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1FactoryImpl).CreatePathGeometry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1FactoryImpl).CreateStrokeStyle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1FactoryImpl).CreateDrawingStateBlock(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1FactoryImpl).CreateWicBitmapRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1FactoryImpl).CreateHwndRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1FactoryImpl).CreateDxgiSurfaceRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1FactoryImpl).CreateDCRenderTarget(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1Factory1_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1Factory1_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiID2D1Factory1_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1Factory1_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID2D1Factory1_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1Factory1_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiID2D1Factory1_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiID2D1Factory1_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1Factory1_25(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiID2D1Factory1_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ID2D1Factory1(ptr: COpaquePointer) : ID2D1Factory(ptr) {
    fun CreateDevice(dxgiDevice: CPointer<*>?, d2dDevice: CPointer<*>?): Int = checkHresult(abiID2D1Factory1_17(ptr, dxgiDevice, d2dDevice))
    fun CreateDevice(dxgiDevice: CValuesRef<*>?, d2dDevice: CValuesRef<*>?): Int = memScoped { CreateDevice(dxgiDevice?.getPointer(this), d2dDevice?.getPointer(this)) }
    fun CreateStrokeStyle_18(strokeStyleProperties: CPointer<*>?, dashes: CPointer<*>?, dashesCount: UInt, strokeStyle: CPointer<*>?): Int = checkHresult(abiID2D1Factory1_18(ptr, strokeStyleProperties, dashes, dashesCount, strokeStyle))
    fun CreateStrokeStyle_18(strokeStyleProperties: CValuesRef<*>?, dashes: CValuesRef<*>?, dashesCount: UInt, strokeStyle: CValuesRef<*>?): Int = memScoped { CreateStrokeStyle_18(strokeStyleProperties?.getPointer(this), dashes?.getPointer(this), dashesCount, strokeStyle?.getPointer(this)) }
    fun CreatePathGeometry_19(pathGeometry: CPointer<*>?): Int = checkHresult(abiID2D1Factory1_19(ptr, pathGeometry))
    fun CreatePathGeometry_19(pathGeometry: CValuesRef<*>?): Int = memScoped { CreatePathGeometry_19(pathGeometry?.getPointer(this)) }
    fun CreateDrawingStateBlock_20(drawingStateDescription: CPointer<*>?, textRenderingParams: CPointer<*>?, drawingStateBlock: CPointer<*>?): Int = checkHresult(abiID2D1Factory1_20(ptr, drawingStateDescription, textRenderingParams, drawingStateBlock))
    fun CreateDrawingStateBlock_20(drawingStateDescription: CValuesRef<*>?, textRenderingParams: CValuesRef<*>?, drawingStateBlock: CValuesRef<*>?): Int = memScoped { CreateDrawingStateBlock_20(drawingStateDescription?.getPointer(this), textRenderingParams?.getPointer(this), drawingStateBlock?.getPointer(this)) }
    fun CreateGdiMetafile(metafileStream: CPointer<*>?, metafile: CPointer<*>?): Int = checkHresult(abiID2D1Factory1_21(ptr, metafileStream, metafile))
    fun CreateGdiMetafile(metafileStream: CValuesRef<*>?, metafile: CValuesRef<*>?): Int = memScoped { CreateGdiMetafile(metafileStream?.getPointer(this), metafile?.getPointer(this)) }
    fun RegisterEffectFromStream(classId: CPointer<*>?, propertyXml: CPointer<*>?, bindings: CPointer<*>?, bindingsCount: UInt, effectFactory: CPointer<*>?): Int = checkHresult(abiID2D1Factory1_22(ptr, classId, propertyXml, bindings, bindingsCount, effectFactory))
    fun RegisterEffectFromStream(classId: CValuesRef<*>?, propertyXml: CValuesRef<*>?, bindings: CValuesRef<*>?, bindingsCount: UInt, effectFactory: CValuesRef<*>?): Int = memScoped { RegisterEffectFromStream(classId?.getPointer(this), propertyXml?.getPointer(this), bindings?.getPointer(this), bindingsCount, effectFactory?.getPointer(this)) }
    fun RegisterEffectFromString(classId: CPointer<*>?, propertyXml: CPointer<*>?, bindings: CPointer<*>?, bindingsCount: UInt, effectFactory: CPointer<*>?): Int = checkHresult(abiID2D1Factory1_23(ptr, classId, propertyXml, bindings, bindingsCount, effectFactory))
    fun RegisterEffectFromString(classId: CValuesRef<*>?, propertyXml: CValuesRef<*>?, bindings: CValuesRef<*>?, bindingsCount: UInt, effectFactory: CValuesRef<*>?): Int = memScoped { RegisterEffectFromString(classId?.getPointer(this), propertyXml?.getPointer(this), bindings?.getPointer(this), bindingsCount, effectFactory?.getPointer(this)) }
    fun UnregisterEffect(classId: CPointer<*>?): Int = checkHresult(abiID2D1Factory1_24(ptr, classId))
    fun UnregisterEffect(classId: CValuesRef<*>?): Int = memScoped { UnregisterEffect(classId?.getPointer(this)) }
    fun GetRegisteredEffects(effects: CPointer<*>?, effectsCount: UInt, effectsReturned: CPointer<*>?, effectsRegistered: CPointer<*>?): Int = checkHresult(abiID2D1Factory1_25(ptr, effects, effectsCount, effectsReturned, effectsRegistered))
    fun GetRegisteredEffects(effects: CValuesRef<*>?, effectsCount: UInt, effectsReturned: CValuesRef<*>?, effectsRegistered: CValuesRef<*>?): Int = memScoped { GetRegisteredEffects(effects?.getPointer(this), effectsCount, effectsReturned?.getPointer(this), effectsRegistered?.getPointer(this)) }
    fun GetEffectProperties(effectId: CPointer<*>?, properties: CPointer<*>?): Int = checkHresult(abiID2D1Factory1_26(ptr, effectId, properties))
    fun GetEffectProperties(effectId: CValuesRef<*>?, properties: CValuesRef<*>?): Int = memScoped { GetEffectProperties(effectId?.getPointer(this), properties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb12d362u, 0xdaeeu, 0x4b9au, 0xaa1d14ba401cfa1fuL)
    }
}

interface ID2D1Factory1Impl : ID2D1FactoryImpl {
    fun CreateDevice(dxgiDevice: COpaquePointer?, d2dDevice: COpaquePointer?): Int
    fun CreateStrokeStyle_18(strokeStyleProperties: COpaquePointer?, dashes: COpaquePointer?, dashesCount: UInt, strokeStyle: COpaquePointer?): Int
    fun CreatePathGeometry_19(pathGeometry: COpaquePointer?): Int
    fun CreateDrawingStateBlock_20(drawingStateDescription: COpaquePointer?, textRenderingParams: COpaquePointer?, drawingStateBlock: COpaquePointer?): Int
    fun CreateGdiMetafile(metafileStream: COpaquePointer?, metafile: COpaquePointer?): Int
    fun RegisterEffectFromStream(classId: COpaquePointer?, propertyXml: COpaquePointer?, bindings: COpaquePointer?, bindingsCount: UInt, effectFactory: COpaquePointer?): Int
    fun RegisterEffectFromString(classId: COpaquePointer?, propertyXml: COpaquePointer?, bindings: COpaquePointer?, bindingsCount: UInt, effectFactory: COpaquePointer?): Int
    fun UnregisterEffect(classId: COpaquePointer?): Int
    fun GetRegisteredEffects(effects: COpaquePointer?, effectsCount: UInt, effectsReturned: COpaquePointer?, effectsRegistered: COpaquePointer?): Int
    fun GetEffectProperties(effectId: COpaquePointer?, properties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb12d362u, 0xdaeeu, 0x4b9au, 0xaa1d14ba401cfa1fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb12d362u, 0xdaeeu, 0x4b9au, 0xaa1d14ba401cfa1fuL), guidOf(0x6152247u, 0x6f50u, 0x465au, 0x9245118bfd3b6007uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).ReloadSystemMetrics() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).CreateRectangleGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).CreateRoundedRectangleGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).CreateEllipseGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).CreateGeometryGroup(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).CreateTransformedGeometry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).CreatePathGeometry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).CreateStrokeStyle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).CreateDrawingStateBlock(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).CreateWicBitmapRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).CreateHwndRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).CreateDxgiSurfaceRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).CreateDCRenderTarget(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).CreateDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).CreateStrokeStyle_18(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).CreatePathGeometry_19(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).CreateDrawingStateBlock_20(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).CreateGdiMetafile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).RegisterEffectFromStream(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).RegisterEffectFromString(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).UnregisterEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).GetRegisteredEffects(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory1Impl).GetEffectProperties(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1Factory2_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ID2D1Factory2(ptr: COpaquePointer) : ID2D1Factory1(ptr) {
    fun CreateDevice_27(dxgiDevice: CPointer<*>?, d2dDevice1: CPointer<*>?): Int = checkHresult(abiID2D1Factory2_27(ptr, dxgiDevice, d2dDevice1))
    fun CreateDevice_27(dxgiDevice: CValuesRef<*>?, d2dDevice1: CValuesRef<*>?): Int = memScoped { CreateDevice_27(dxgiDevice?.getPointer(this), d2dDevice1?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94f81a73u, 0x9212u, 0x4376u, 0x9c58b16a3a0d3992uL)
    }
}

interface ID2D1Factory2Impl : ID2D1Factory1Impl {
    fun CreateDevice_27(dxgiDevice: COpaquePointer?, d2dDevice1: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94f81a73u, 0x9212u, 0x4376u, 0x9c58b16a3a0d3992uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x94f81a73u, 0x9212u, 0x4376u, 0x9c58b16a3a0d3992uL), guidOf(0xbb12d362u, 0xdaeeu, 0x4b9au, 0xaa1d14ba401cfa1fuL), guidOf(0x6152247u, 0x6f50u, 0x465au, 0x9245118bfd3b6007uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).ReloadSystemMetrics() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).CreateRectangleGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).CreateRoundedRectangleGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).CreateEllipseGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).CreateGeometryGroup(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).CreateTransformedGeometry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).CreatePathGeometry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).CreateStrokeStyle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).CreateDrawingStateBlock(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).CreateWicBitmapRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).CreateHwndRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).CreateDxgiSurfaceRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).CreateDCRenderTarget(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).CreateDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).CreateStrokeStyle_18(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).CreatePathGeometry_19(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).CreateDrawingStateBlock_20(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).CreateGdiMetafile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).RegisterEffectFromStream(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).RegisterEffectFromString(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).UnregisterEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).GetRegisteredEffects(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).GetEffectProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory2Impl).CreateDevice_27(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1Factory3_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ID2D1Factory3(ptr: COpaquePointer) : ID2D1Factory2(ptr) {
    fun CreateDevice_28(dxgiDevice: CPointer<*>?, d2dDevice2: CPointer<*>?): Int = checkHresult(abiID2D1Factory3_28(ptr, dxgiDevice, d2dDevice2))
    fun CreateDevice_28(dxgiDevice: CValuesRef<*>?, d2dDevice2: CValuesRef<*>?): Int = memScoped { CreateDevice_28(dxgiDevice?.getPointer(this), d2dDevice2?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x869759fu, 0x4f00u, 0x413fu, 0xb03e2bda45404d0fuL)
    }
}

interface ID2D1Factory3Impl : ID2D1Factory2Impl {
    fun CreateDevice_28(dxgiDevice: COpaquePointer?, d2dDevice2: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x869759fu, 0x4f00u, 0x413fu, 0xb03e2bda45404d0fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x869759fu, 0x4f00u, 0x413fu, 0xb03e2bda45404d0fuL), guidOf(0x94f81a73u, 0x9212u, 0x4376u, 0x9c58b16a3a0d3992uL), guidOf(0xbb12d362u, 0xdaeeu, 0x4b9au, 0xaa1d14ba401cfa1fuL), guidOf(0x6152247u, 0x6f50u, 0x465au, 0x9245118bfd3b6007uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).ReloadSystemMetrics() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreateRectangleGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreateRoundedRectangleGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreateEllipseGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreateGeometryGroup(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreateTransformedGeometry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreatePathGeometry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreateStrokeStyle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreateDrawingStateBlock(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreateWicBitmapRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreateHwndRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreateDxgiSurfaceRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreateDCRenderTarget(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreateDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreateStrokeStyle_18(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreatePathGeometry_19(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreateDrawingStateBlock_20(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreateGdiMetafile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).RegisterEffectFromStream(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).RegisterEffectFromString(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).UnregisterEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).GetRegisteredEffects(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).GetEffectProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreateDevice_27(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory3Impl).CreateDevice_28(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1Factory4_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ID2D1Factory4(ptr: COpaquePointer) : ID2D1Factory3(ptr) {
    fun CreateDevice_29(dxgiDevice: CPointer<*>?, d2dDevice3: CPointer<*>?): Int = checkHresult(abiID2D1Factory4_29(ptr, dxgiDevice, d2dDevice3))
    fun CreateDevice_29(dxgiDevice: CValuesRef<*>?, d2dDevice3: CValuesRef<*>?): Int = memScoped { CreateDevice_29(dxgiDevice?.getPointer(this), d2dDevice3?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd4ec2d2u, 0x662u, 0x4beeu, 0xba8e6f29f032e096uL)
    }
}

interface ID2D1Factory4Impl : ID2D1Factory3Impl {
    fun CreateDevice_29(dxgiDevice: COpaquePointer?, d2dDevice3: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd4ec2d2u, 0x662u, 0x4beeu, 0xba8e6f29f032e096uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbd4ec2d2u, 0x662u, 0x4beeu, 0xba8e6f29f032e096uL), guidOf(0x869759fu, 0x4f00u, 0x413fu, 0xb03e2bda45404d0fuL), guidOf(0x94f81a73u, 0x9212u, 0x4376u, 0x9c58b16a3a0d3992uL), guidOf(0xbb12d362u, 0xdaeeu, 0x4b9au, 0xaa1d14ba401cfa1fuL), guidOf(0x6152247u, 0x6f50u, 0x465au, 0x9245118bfd3b6007uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).ReloadSystemMetrics() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreateRectangleGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreateRoundedRectangleGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreateEllipseGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreateGeometryGroup(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreateTransformedGeometry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreatePathGeometry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreateStrokeStyle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreateDrawingStateBlock(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreateWicBitmapRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreateHwndRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreateDxgiSurfaceRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreateDCRenderTarget(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreateDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreateStrokeStyle_18(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreatePathGeometry_19(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreateDrawingStateBlock_20(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreateGdiMetafile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).RegisterEffectFromStream(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).RegisterEffectFromString(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).UnregisterEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).GetRegisteredEffects(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).GetEffectProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreateDevice_27(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreateDevice_28(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory4Impl).CreateDevice_29(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1Factory5_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ID2D1Factory5(ptr: COpaquePointer) : ID2D1Factory4(ptr) {
    fun CreateDevice_30(dxgiDevice: CPointer<*>?, d2dDevice4: CPointer<*>?): Int = checkHresult(abiID2D1Factory5_30(ptr, dxgiDevice, d2dDevice4))
    fun CreateDevice_30(dxgiDevice: CValuesRef<*>?, d2dDevice4: CValuesRef<*>?): Int = memScoped { CreateDevice_30(dxgiDevice?.getPointer(this), d2dDevice4?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4349994u, 0x838eu, 0x4b0fu, 0x8cab44997d9eeaccuL)
    }
}

interface ID2D1Factory5Impl : ID2D1Factory4Impl {
    fun CreateDevice_30(dxgiDevice: COpaquePointer?, d2dDevice4: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4349994u, 0x838eu, 0x4b0fu, 0x8cab44997d9eeaccuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc4349994u, 0x838eu, 0x4b0fu, 0x8cab44997d9eeaccuL), guidOf(0xbd4ec2d2u, 0x662u, 0x4beeu, 0xba8e6f29f032e096uL), guidOf(0x869759fu, 0x4f00u, 0x413fu, 0xb03e2bda45404d0fuL), guidOf(0x94f81a73u, 0x9212u, 0x4376u, 0x9c58b16a3a0d3992uL), guidOf(0xbb12d362u, 0xdaeeu, 0x4b9au, 0xaa1d14ba401cfa1fuL), guidOf(0x6152247u, 0x6f50u, 0x465au, 0x9245118bfd3b6007uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).ReloadSystemMetrics() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateRectangleGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateRoundedRectangleGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateEllipseGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateGeometryGroup(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateTransformedGeometry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreatePathGeometry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateStrokeStyle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateDrawingStateBlock(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateWicBitmapRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateHwndRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateDxgiSurfaceRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateDCRenderTarget(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateStrokeStyle_18(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreatePathGeometry_19(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateDrawingStateBlock_20(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateGdiMetafile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).RegisterEffectFromStream(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).RegisterEffectFromString(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).UnregisterEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).GetRegisteredEffects(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).GetEffectProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateDevice_27(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateDevice_28(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateDevice_29(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory5Impl).CreateDevice_30(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1Factory6_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ID2D1Factory6(ptr: COpaquePointer) : ID2D1Factory5(ptr) {
    fun CreateDevice_31(dxgiDevice: CPointer<*>?, d2dDevice5: CPointer<*>?): Int = checkHresult(abiID2D1Factory6_31(ptr, dxgiDevice, d2dDevice5))
    fun CreateDevice_31(dxgiDevice: CValuesRef<*>?, d2dDevice5: CValuesRef<*>?): Int = memScoped { CreateDevice_31(dxgiDevice?.getPointer(this), d2dDevice5?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9976f46u, 0xf642u, 0x44c1u, 0x97cada32ea2a2635uL)
    }
}

interface ID2D1Factory6Impl : ID2D1Factory5Impl {
    fun CreateDevice_31(dxgiDevice: COpaquePointer?, d2dDevice5: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9976f46u, 0xf642u, 0x44c1u, 0x97cada32ea2a2635uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf9976f46u, 0xf642u, 0x44c1u, 0x97cada32ea2a2635uL), guidOf(0xc4349994u, 0x838eu, 0x4b0fu, 0x8cab44997d9eeaccuL), guidOf(0xbd4ec2d2u, 0x662u, 0x4beeu, 0xba8e6f29f032e096uL), guidOf(0x869759fu, 0x4f00u, 0x413fu, 0xb03e2bda45404d0fuL), guidOf(0x94f81a73u, 0x9212u, 0x4376u, 0x9c58b16a3a0d3992uL), guidOf(0xbb12d362u, 0xdaeeu, 0x4b9au, 0xaa1d14ba401cfa1fuL), guidOf(0x6152247u, 0x6f50u, 0x465au, 0x9245118bfd3b6007uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).ReloadSystemMetrics() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateRectangleGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateRoundedRectangleGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateEllipseGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateGeometryGroup(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateTransformedGeometry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreatePathGeometry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateStrokeStyle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateDrawingStateBlock(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateWicBitmapRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateHwndRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateDxgiSurfaceRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateDCRenderTarget(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateStrokeStyle_18(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreatePathGeometry_19(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateDrawingStateBlock_20(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateGdiMetafile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).RegisterEffectFromStream(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).RegisterEffectFromString(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).UnregisterEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).GetRegisteredEffects(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).GetEffectProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateDevice_27(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateDevice_28(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateDevice_29(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateDevice_30(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory6Impl).CreateDevice_31(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1Factory7_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ID2D1Factory7(ptr: COpaquePointer) : ID2D1Factory6(ptr) {
    fun CreateDevice_32(dxgiDevice: CPointer<*>?, d2dDevice6: CPointer<*>?): Int = checkHresult(abiID2D1Factory7_32(ptr, dxgiDevice, d2dDevice6))
    fun CreateDevice_32(dxgiDevice: CValuesRef<*>?, d2dDevice6: CValuesRef<*>?): Int = memScoped { CreateDevice_32(dxgiDevice?.getPointer(this), d2dDevice6?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbdc2bdd3u, 0xb96cu, 0x4de6u, 0xbdf799d4745454deuL)
    }
}

interface ID2D1Factory7Impl : ID2D1Factory6Impl {
    fun CreateDevice_32(dxgiDevice: COpaquePointer?, d2dDevice6: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbdc2bdd3u, 0xb96cu, 0x4de6u, 0xbdf799d4745454deuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbdc2bdd3u, 0xb96cu, 0x4de6u, 0xbdf799d4745454deuL), guidOf(0xf9976f46u, 0xf642u, 0x44c1u, 0x97cada32ea2a2635uL), guidOf(0xc4349994u, 0x838eu, 0x4b0fu, 0x8cab44997d9eeaccuL), guidOf(0xbd4ec2d2u, 0x662u, 0x4beeu, 0xba8e6f29f032e096uL), guidOf(0x869759fu, 0x4f00u, 0x413fu, 0xb03e2bda45404d0fuL), guidOf(0x94f81a73u, 0x9212u, 0x4376u, 0x9c58b16a3a0d3992uL), guidOf(0xbb12d362u, 0xdaeeu, 0x4b9au, 0xaa1d14ba401cfa1fuL), guidOf(0x6152247u, 0x6f50u, 0x465au, 0x9245118bfd3b6007uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).ReloadSystemMetrics() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateRectangleGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateRoundedRectangleGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateEllipseGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateGeometryGroup(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateTransformedGeometry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreatePathGeometry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateStrokeStyle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateDrawingStateBlock(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateWicBitmapRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateHwndRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateDxgiSurfaceRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateDCRenderTarget(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateStrokeStyle_18(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreatePathGeometry_19(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateDrawingStateBlock_20(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateGdiMetafile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).RegisterEffectFromStream(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).RegisterEffectFromString(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).UnregisterEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).GetRegisteredEffects(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).GetEffectProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateDevice_27(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateDevice_28(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateDevice_29(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateDevice_30(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateDevice_31(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory7Impl).CreateDevice_32(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1Factory8_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ID2D1Factory8(ptr: COpaquePointer) : ID2D1Factory7(ptr) {
    fun CreateDevice_33(dxgiDevice: CPointer<*>?, d2dDevice6: CPointer<*>?): Int = checkHresult(abiID2D1Factory8_33(ptr, dxgiDevice, d2dDevice6))
    fun CreateDevice_33(dxgiDevice: CValuesRef<*>?, d2dDevice6: CValuesRef<*>?): Int = memScoped { CreateDevice_33(dxgiDevice?.getPointer(this), d2dDevice6?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x677c9311u, 0xf36du, 0x4b1fu, 0xae8686d1223ffd3auL)
    }
}

interface ID2D1Factory8Impl : ID2D1Factory7Impl {
    fun CreateDevice_33(dxgiDevice: COpaquePointer?, d2dDevice6: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x677c9311u, 0xf36du, 0x4b1fu, 0xae8686d1223ffd3auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x677c9311u, 0xf36du, 0x4b1fu, 0xae8686d1223ffd3auL), guidOf(0xbdc2bdd3u, 0xb96cu, 0x4de6u, 0xbdf799d4745454deuL), guidOf(0xf9976f46u, 0xf642u, 0x44c1u, 0x97cada32ea2a2635uL), guidOf(0xc4349994u, 0x838eu, 0x4b0fu, 0x8cab44997d9eeaccuL), guidOf(0xbd4ec2d2u, 0x662u, 0x4beeu, 0xba8e6f29f032e096uL), guidOf(0x869759fu, 0x4f00u, 0x413fu, 0xb03e2bda45404d0fuL), guidOf(0x94f81a73u, 0x9212u, 0x4376u, 0x9c58b16a3a0d3992uL), guidOf(0xbb12d362u, 0xdaeeu, 0x4b9au, 0xaa1d14ba401cfa1fuL), guidOf(0x6152247u, 0x6f50u, 0x465au, 0x9245118bfd3b6007uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).ReloadSystemMetrics() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateRectangleGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateRoundedRectangleGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateEllipseGeometry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateGeometryGroup(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateTransformedGeometry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreatePathGeometry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateStrokeStyle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateDrawingStateBlock(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateWicBitmapRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateHwndRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateDxgiSurfaceRenderTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateDCRenderTarget(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateStrokeStyle_18(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreatePathGeometry_19(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateDrawingStateBlock_20(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateGdiMetafile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).RegisterEffectFromStream(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).RegisterEffectFromString(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).UnregisterEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).GetRegisteredEffects(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).GetEffectProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateDevice_27(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateDevice_28(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateDevice_29(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateDevice_30(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateDevice_31(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateDevice_32(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1Factory8Impl).CreateDevice_33(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1GdiInteropRenderTarget_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiID2D1GdiInteropRenderTarget_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID2D1GdiInteropRenderTarget(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDC(mode: Int, hdc: CPointer<*>?): Int = checkHresult(abiID2D1GdiInteropRenderTarget_3(ptr, mode, hdc))
    fun GetDC(mode: Int, hdc: CValuesRef<*>?): Int = memScoped { GetDC(mode, hdc?.getPointer(this)) }
    fun ReleaseDC(update: CPointer<*>?): Int = checkHresult(abiID2D1GdiInteropRenderTarget_4(ptr, update))
    fun ReleaseDC(update: CValuesRef<*>?): Int = memScoped { ReleaseDC(update?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0db51c3u, 0x6f77u, 0x4baeu, 0xb3d5e47509b35838uL)
    }
}

interface ID2D1GdiInteropRenderTargetImpl {
    fun GetDC(mode: Int, hdc: COpaquePointer?): Int
    fun ReleaseDC(update: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0db51c3u, 0x6f77u, 0x4baeu, 0xb3d5e47509b35838uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe0db51c3u, 0x6f77u, 0x4baeu, 0xb3d5e47509b35838uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1GdiInteropRenderTargetImpl).GetDC(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1GdiInteropRenderTargetImpl).ReleaseDC(a0) } },
            ))
        }
    }
}

private fun abiID2D1GdiMetafile_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1GdiMetafile_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID2D1GdiMetafile(ptr: COpaquePointer) : ID2D1Resource(ptr) {
    fun Stream(sink: CPointer<*>?): Int = checkHresult(abiID2D1GdiMetafile_4(ptr, sink))
    fun Stream(sink: CValuesRef<*>?): Int = memScoped { Stream(sink?.getPointer(this)) }
    fun GetBounds(bounds: CPointer<*>?): Int = checkHresult(abiID2D1GdiMetafile_5(ptr, bounds))
    fun GetBounds(bounds: CValuesRef<*>?): Int = memScoped { GetBounds(bounds?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f543dc3u, 0xcfc1u, 0x4211u, 0x864fcfd91c6f3395uL)
    }
}

interface ID2D1GdiMetafileImpl : ID2D1ResourceImpl {
    fun Stream(sink: COpaquePointer?): Int
    fun GetBounds(bounds: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f543dc3u, 0xcfc1u, 0x4211u, 0x864fcfd91c6f3395uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2f543dc3u, 0xcfc1u, 0x4211u, 0x864fcfd91c6f3395uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1GdiMetafileImpl).Stream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1GdiMetafileImpl).GetBounds(a0) } },
            ))
        }
    }
}

private fun abiID2D1GdiMetafile1_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1GdiMetafile1_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID2D1GdiMetafile1(ptr: COpaquePointer) : ID2D1GdiMetafile(ptr) {
    fun GetDpi(dpiX: CPointer<*>?, dpiY: CPointer<*>?): Int = checkHresult(abiID2D1GdiMetafile1_6(ptr, dpiX, dpiY))
    fun GetDpi(dpiX: CValuesRef<*>?, dpiY: CValuesRef<*>?): Int = memScoped { GetDpi(dpiX?.getPointer(this), dpiY?.getPointer(this)) }
    fun GetSourceBounds(bounds: CPointer<*>?): Int = checkHresult(abiID2D1GdiMetafile1_7(ptr, bounds))
    fun GetSourceBounds(bounds: CValuesRef<*>?): Int = memScoped { GetSourceBounds(bounds?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e69f9e8u, 0xdd3fu, 0x4bf9u, 0x95bac04f49d788dfuL)
    }
}

interface ID2D1GdiMetafile1Impl : ID2D1GdiMetafileImpl {
    fun GetDpi(dpiX: COpaquePointer?, dpiY: COpaquePointer?): Int
    fun GetSourceBounds(bounds: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e69f9e8u, 0xdd3fu, 0x4bf9u, 0x95bac04f49d788dfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2e69f9e8u, 0xdd3fu, 0x4bf9u, 0x95bac04f49d788dfuL), guidOf(0x2f543dc3u, 0xcfc1u, 0x4211u, 0x864fcfd91c6f3395uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1GdiMetafile1Impl).Stream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1GdiMetafile1Impl).GetBounds(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1GdiMetafile1Impl).GetDpi(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1GdiMetafile1Impl).GetSourceBounds(a0) } },
            ))
        }
    }
}

private fun abiID2D1GdiMetafileSink_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

open class ID2D1GdiMetafileSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ProcessRecord(recordType: UInt, recordData: CPointer<*>?, recordDataSize: UInt): Int = checkHresult(abiID2D1GdiMetafileSink_3(ptr, recordType, recordData, recordDataSize))
    fun ProcessRecord(recordType: UInt, recordData: CValuesRef<*>?, recordDataSize: UInt): Int = memScoped { ProcessRecord(recordType, recordData?.getPointer(this), recordDataSize) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82237326u, 0x8111u, 0x4f7cu, 0xbcf4b5c1175564feuL)
    }
}

interface ID2D1GdiMetafileSinkImpl {
    fun ProcessRecord(recordType: UInt, recordData: COpaquePointer?, recordDataSize: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82237326u, 0x8111u, 0x4f7cu, 0xbcf4b5c1175564feuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x82237326u, 0x8111u, 0x4f7cu, 0xbcf4b5c1175564feuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1GdiMetafileSinkImpl).ProcessRecord(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiID2D1GdiMetafileSink1_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt())

open class ID2D1GdiMetafileSink1(ptr: COpaquePointer) : ID2D1GdiMetafileSink(ptr) {
    fun ProcessRecord_4(recordType: UInt, recordData: CPointer<*>?, recordDataSize: UInt, flags: UInt): Int = checkHresult(abiID2D1GdiMetafileSink1_4(ptr, recordType, recordData, recordDataSize, flags))
    fun ProcessRecord_4(recordType: UInt, recordData: CValuesRef<*>?, recordDataSize: UInt, flags: UInt): Int = memScoped { ProcessRecord_4(recordType, recordData?.getPointer(this), recordDataSize, flags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd0ecb6bu, 0x91e6u, 0x411eu, 0x8655395e760f91b4uL)
    }
}

interface ID2D1GdiMetafileSink1Impl : ID2D1GdiMetafileSinkImpl {
    fun ProcessRecord_4(recordType: UInt, recordData: COpaquePointer?, recordDataSize: UInt, flags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd0ecb6bu, 0x91e6u, 0x411eu, 0x8655395e760f91b4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfd0ecb6bu, 0x91e6u, 0x411eu, 0x8655395e760f91b4uL), guidOf(0x82237326u, 0x8111u, 0x4f7cu, 0xbcf4b5c1175564feuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1GdiMetafileSink1Impl).ProcessRecord(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt -> implemented(self) { (it as ID2D1GdiMetafileSink1Impl).ProcessRecord_4(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiID2D1Geometry_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1Geometry_5(self: COpaquePointer?, a0: Float, a1: CPointer<*>?, a2: CPointer<*>?, a3: Float, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Float, Long, Long, Float, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3, address(a4))

private fun abiID2D1Geometry_6(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a1: Float, a2: CPointer<*>?, a3: CPointer<*>?, a4: Float, a5: CPointer<*>?): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Float, Long, Long, Float, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), a1, address(a2), address(a3), a4, address(a5)) }

private fun abiID2D1Geometry_7(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a1: CPointer<*>?, a2: Float, a3: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long, Float, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a1), a2, address(a3)) }

private fun abiID2D1Geometry_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Float, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Float, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiID2D1Geometry_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Float, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Float, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3))

private fun abiID2D1Geometry_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Float, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiID2D1Geometry_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Float, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Float, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, address(a4))

private fun abiID2D1Geometry_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Float, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiID2D1Geometry_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Float, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiID2D1Geometry_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Float, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiID2D1Geometry_15(self: COpaquePointer?, a0: Float, a1: CPointer<*>?, a2: Float, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Float, Long, Float, Long, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3), address(a4))

private fun abiID2D1Geometry_16(self: COpaquePointer?, a0: Float, a1: CPointer<*>?, a2: CPointer<*>?, a3: Float, a4: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Float, Long, Long, Float, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3, address(a4))

open class ID2D1Geometry(ptr: COpaquePointer) : ID2D1Resource(ptr) {
    fun GetBounds(worldTransform: CPointer<*>?, bounds: CPointer<*>?): Int = checkHresult(abiID2D1Geometry_4(ptr, worldTransform, bounds))
    fun GetBounds(worldTransform: CValuesRef<*>?, bounds: CValuesRef<*>?): Int = memScoped { GetBounds(worldTransform?.getPointer(this), bounds?.getPointer(this)) }
    fun GetWidenedBounds(strokeWidth: Float, strokeStyle: CPointer<*>?, worldTransform: CPointer<*>?, flatteningTolerance: Float, bounds: CPointer<*>?): Int = checkHresult(abiID2D1Geometry_5(ptr, strokeWidth, strokeStyle, worldTransform, flatteningTolerance, bounds))
    fun GetWidenedBounds(strokeWidth: Float, strokeStyle: CValuesRef<*>?, worldTransform: CValuesRef<*>?, flatteningTolerance: Float, bounds: CValuesRef<*>?): Int = memScoped { GetWidenedBounds(strokeWidth, strokeStyle?.getPointer(this), worldTransform?.getPointer(this), flatteningTolerance, bounds?.getPointer(this)) }
    fun StrokeContainsPoint(point: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, strokeWidth: Float, strokeStyle: CPointer<*>?, worldTransform: CPointer<*>?, flatteningTolerance: Float, contains: CPointer<*>?): Int = checkHresult(abiID2D1Geometry_6(ptr, point, strokeWidth, strokeStyle, worldTransform, flatteningTolerance, contains))
    fun StrokeContainsPoint(point: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, strokeWidth: Float, strokeStyle: CValuesRef<*>?, worldTransform: CValuesRef<*>?, flatteningTolerance: Float, contains: CValuesRef<*>?): Int = memScoped { StrokeContainsPoint(point, strokeWidth, strokeStyle?.getPointer(this), worldTransform?.getPointer(this), flatteningTolerance, contains?.getPointer(this)) }
    fun FillContainsPoint(point: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, worldTransform: CPointer<*>?, flatteningTolerance: Float, contains: CPointer<*>?): Int = checkHresult(abiID2D1Geometry_7(ptr, point, worldTransform, flatteningTolerance, contains))
    fun FillContainsPoint(point: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, worldTransform: CValuesRef<*>?, flatteningTolerance: Float, contains: CValuesRef<*>?): Int = memScoped { FillContainsPoint(point, worldTransform?.getPointer(this), flatteningTolerance, contains?.getPointer(this)) }
    fun CompareWithGeometry(inputGeometry: CPointer<*>?, inputGeometryTransform: CPointer<*>?, flatteningTolerance: Float, relation: CPointer<*>?): Int = checkHresult(abiID2D1Geometry_8(ptr, inputGeometry, inputGeometryTransform, flatteningTolerance, relation))
    fun CompareWithGeometry(inputGeometry: CValuesRef<*>?, inputGeometryTransform: CValuesRef<*>?, flatteningTolerance: Float, relation: CValuesRef<*>?): Int = memScoped { CompareWithGeometry(inputGeometry?.getPointer(this), inputGeometryTransform?.getPointer(this), flatteningTolerance, relation?.getPointer(this)) }
    fun Simplify(simplificationOption: Int, worldTransform: CPointer<*>?, flatteningTolerance: Float, geometrySink: CPointer<*>?): Int = checkHresult(abiID2D1Geometry_9(ptr, simplificationOption, worldTransform, flatteningTolerance, geometrySink))
    fun Simplify(simplificationOption: Int, worldTransform: CValuesRef<*>?, flatteningTolerance: Float, geometrySink: CValuesRef<*>?): Int = memScoped { Simplify(simplificationOption, worldTransform?.getPointer(this), flatteningTolerance, geometrySink?.getPointer(this)) }
    fun Tessellate(worldTransform: CPointer<*>?, flatteningTolerance: Float, tessellationSink: CPointer<*>?): Int = checkHresult(abiID2D1Geometry_10(ptr, worldTransform, flatteningTolerance, tessellationSink))
    fun Tessellate(worldTransform: CValuesRef<*>?, flatteningTolerance: Float, tessellationSink: CValuesRef<*>?): Int = memScoped { Tessellate(worldTransform?.getPointer(this), flatteningTolerance, tessellationSink?.getPointer(this)) }
    fun CombineWithGeometry(inputGeometry: CPointer<*>?, combineMode: Int, inputGeometryTransform: CPointer<*>?, flatteningTolerance: Float, geometrySink: CPointer<*>?): Int = checkHresult(abiID2D1Geometry_11(ptr, inputGeometry, combineMode, inputGeometryTransform, flatteningTolerance, geometrySink))
    fun CombineWithGeometry(inputGeometry: CValuesRef<*>?, combineMode: Int, inputGeometryTransform: CValuesRef<*>?, flatteningTolerance: Float, geometrySink: CValuesRef<*>?): Int = memScoped { CombineWithGeometry(inputGeometry?.getPointer(this), combineMode, inputGeometryTransform?.getPointer(this), flatteningTolerance, geometrySink?.getPointer(this)) }
    fun Outline(worldTransform: CPointer<*>?, flatteningTolerance: Float, geometrySink: CPointer<*>?): Int = checkHresult(abiID2D1Geometry_12(ptr, worldTransform, flatteningTolerance, geometrySink))
    fun Outline(worldTransform: CValuesRef<*>?, flatteningTolerance: Float, geometrySink: CValuesRef<*>?): Int = memScoped { Outline(worldTransform?.getPointer(this), flatteningTolerance, geometrySink?.getPointer(this)) }
    fun ComputeArea(worldTransform: CPointer<*>?, flatteningTolerance: Float, area: CPointer<*>?): Int = checkHresult(abiID2D1Geometry_13(ptr, worldTransform, flatteningTolerance, area))
    fun ComputeArea(worldTransform: CValuesRef<*>?, flatteningTolerance: Float, area: CValuesRef<*>?): Int = memScoped { ComputeArea(worldTransform?.getPointer(this), flatteningTolerance, area?.getPointer(this)) }
    fun ComputeLength(worldTransform: CPointer<*>?, flatteningTolerance: Float, length: CPointer<*>?): Int = checkHresult(abiID2D1Geometry_14(ptr, worldTransform, flatteningTolerance, length))
    fun ComputeLength(worldTransform: CValuesRef<*>?, flatteningTolerance: Float, length: CValuesRef<*>?): Int = memScoped { ComputeLength(worldTransform?.getPointer(this), flatteningTolerance, length?.getPointer(this)) }
    fun ComputePointAtLength(length: Float, worldTransform: CPointer<*>?, flatteningTolerance: Float, point: CPointer<*>?, unitTangentVector: CPointer<*>?): Int = checkHresult(abiID2D1Geometry_15(ptr, length, worldTransform, flatteningTolerance, point, unitTangentVector))
    fun ComputePointAtLength(length: Float, worldTransform: CValuesRef<*>?, flatteningTolerance: Float, point: CValuesRef<*>?, unitTangentVector: CValuesRef<*>?): Int = memScoped { ComputePointAtLength(length, worldTransform?.getPointer(this), flatteningTolerance, point?.getPointer(this), unitTangentVector?.getPointer(this)) }
    fun Widen(strokeWidth: Float, strokeStyle: CPointer<*>?, worldTransform: CPointer<*>?, flatteningTolerance: Float, geometrySink: CPointer<*>?): Int = checkHresult(abiID2D1Geometry_16(ptr, strokeWidth, strokeStyle, worldTransform, flatteningTolerance, geometrySink))
    fun Widen(strokeWidth: Float, strokeStyle: CValuesRef<*>?, worldTransform: CValuesRef<*>?, flatteningTolerance: Float, geometrySink: CValuesRef<*>?): Int = memScoped { Widen(strokeWidth, strokeStyle?.getPointer(this), worldTransform?.getPointer(this), flatteningTolerance, geometrySink?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906a1u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1GeometryImpl : ID2D1ResourceImpl {
    fun GetBounds(worldTransform: COpaquePointer?, bounds: COpaquePointer?): Int
    fun GetWidenedBounds(strokeWidth: Float, strokeStyle: COpaquePointer?, worldTransform: COpaquePointer?, flatteningTolerance: Float, bounds: COpaquePointer?): Int
    fun CompareWithGeometry(inputGeometry: COpaquePointer?, inputGeometryTransform: COpaquePointer?, flatteningTolerance: Float, relation: COpaquePointer?): Int
    fun Simplify(simplificationOption: Int, worldTransform: COpaquePointer?, flatteningTolerance: Float, geometrySink: COpaquePointer?): Int
    fun Tessellate(worldTransform: COpaquePointer?, flatteningTolerance: Float, tessellationSink: COpaquePointer?): Int
    fun CombineWithGeometry(inputGeometry: COpaquePointer?, combineMode: Int, inputGeometryTransform: COpaquePointer?, flatteningTolerance: Float, geometrySink: COpaquePointer?): Int
    fun Outline(worldTransform: COpaquePointer?, flatteningTolerance: Float, geometrySink: COpaquePointer?): Int
    fun ComputeArea(worldTransform: COpaquePointer?, flatteningTolerance: Float, area: COpaquePointer?): Int
    fun ComputeLength(worldTransform: COpaquePointer?, flatteningTolerance: Float, length: COpaquePointer?): Int
    fun ComputePointAtLength(length: Float, worldTransform: COpaquePointer?, flatteningTolerance: Float, point: COpaquePointer?, unitTangentVector: COpaquePointer?): Int
    fun Widen(strokeWidth: Float, strokeStyle: COpaquePointer?, worldTransform: COpaquePointer?, flatteningTolerance: Float, geometrySink: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906a1u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd906a1u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryImpl).GetBounds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryImpl).GetWidenedBounds(a0, a1, a2, a3, a4) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryImpl).CompareWithGeometry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryImpl).Simplify(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryImpl).Tessellate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryImpl).CombineWithGeometry(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryImpl).Outline(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryImpl).ComputeArea(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryImpl).ComputeLength(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryImpl).ComputePointAtLength(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryImpl).Widen(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiID2D1GeometryGroup_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1GeometryGroup_18(self: COpaquePointer?): UInt = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID2D1GeometryGroup_19(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Unit = method(self, 19).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt())

open class ID2D1GeometryGroup(ptr: COpaquePointer) : ID2D1Geometry(ptr) {
    fun GetFillMode(): Int = abiID2D1GeometryGroup_17(ptr)
    fun GetSourceGeometryCount(): UInt = abiID2D1GeometryGroup_18(ptr)
    fun GetSourceGeometries(geometries: CPointer<*>?, geometriesCount: UInt): Unit = abiID2D1GeometryGroup_19(ptr, geometries, geometriesCount)
    fun GetSourceGeometries(geometries: CValuesRef<*>?, geometriesCount: UInt): Unit = memScoped { GetSourceGeometries(geometries?.getPointer(this), geometriesCount) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906a6u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1GeometryGroupImpl : ID2D1GeometryImpl {
    fun GetFillMode(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906a6u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd906a6u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd906a1u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryGroupImpl).GetBounds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryGroupImpl).GetWidenedBounds(a0, a1, a2, a3, a4) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryGroupImpl).CompareWithGeometry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryGroupImpl).Simplify(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryGroupImpl).Tessellate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryGroupImpl).CombineWithGeometry(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryGroupImpl).Outline(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryGroupImpl).ComputeArea(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryGroupImpl).ComputeLength(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryGroupImpl).ComputePointAtLength(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryGroupImpl).Widen(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1GeometryGroupImpl).GetFillMode() } },
                null,
                null,
            ))
        }
    }
}

open class ID2D1GeometryRealization(ptr: COpaquePointer) : ID2D1Resource(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa16907d7u, 0xbc02u, 0x4801u, 0x99e88cf7f485f774uL)
    }
}

interface ID2D1GeometryRealizationImpl : ID2D1ResourceImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa16907d7u, 0xbc02u, 0x4801u, 0x99e88cf7f485f774uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa16907d7u, 0xbc02u, 0x4801u, 0x99e88cf7f485f774uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiID2D1GeometrySink_10(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>): Unit = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>())) }

private fun abiID2D1GeometrySink_11(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 11).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1GeometrySink_12(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 12).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1GeometrySink_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Unit = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt())

private fun abiID2D1GeometrySink_14(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 14).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1GeometrySink(ptr: COpaquePointer) : windows.win32.graphics.direct2d.common.ID2D1SimplifiedGeometrySink(ptr) {
    fun AddLine(point: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>): Unit = abiID2D1GeometrySink_10(ptr, point)
    fun AddBezier(bezier: CPointer<*>?): Unit = abiID2D1GeometrySink_11(ptr, bezier)
    fun AddBezier(bezier: CValuesRef<*>?): Unit = memScoped { AddBezier(bezier?.getPointer(this)) }
    fun AddQuadraticBezier(bezier: CPointer<*>?): Unit = abiID2D1GeometrySink_12(ptr, bezier)
    fun AddQuadraticBezier(bezier: CValuesRef<*>?): Unit = memScoped { AddQuadraticBezier(bezier?.getPointer(this)) }
    fun AddQuadraticBeziers(beziers: CPointer<*>?, beziersCount: UInt): Unit = abiID2D1GeometrySink_13(ptr, beziers, beziersCount)
    fun AddQuadraticBeziers(beziers: CValuesRef<*>?, beziersCount: UInt): Unit = memScoped { AddQuadraticBeziers(beziers?.getPointer(this), beziersCount) }
    fun AddArc(arc: CPointer<*>?): Unit = abiID2D1GeometrySink_14(ptr, arc)
    fun AddArc(arc: CValuesRef<*>?): Unit = memScoped { AddArc(arc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd9069fu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1GeometrySinkImpl : windows.win32.graphics.direct2d.common.ID2D1SimplifiedGeometrySinkImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd9069fu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd9069fu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd9069eu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1GeometrySinkImpl).Close() } },
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiID2D1GradientMesh_4(self: COpaquePointer?): UInt = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID2D1GradientMesh_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

open class ID2D1GradientMesh(ptr: COpaquePointer) : ID2D1Resource(ptr) {
    fun GetPatchCount(): UInt = abiID2D1GradientMesh_4(ptr)
    fun GetPatches(startIndex: UInt, patches: CPointer<*>?, patchesCount: UInt): Int = checkHresult(abiID2D1GradientMesh_5(ptr, startIndex, patches, patchesCount))
    fun GetPatches(startIndex: UInt, patches: CValuesRef<*>?, patchesCount: UInt): Int = memScoped { GetPatches(startIndex, patches?.getPointer(this), patchesCount) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf292e401u, 0xc050u, 0x4cdeu, 0x83d704962d3b23c2uL)
    }
}

interface ID2D1GradientMeshImpl : ID2D1ResourceImpl {
    fun GetPatches(startIndex: UInt, patches: COpaquePointer?, patchesCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf292e401u, 0xc050u, 0x4cdeu, 0x83d704962d3b23c2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf292e401u, 0xc050u, 0x4cdeu, 0x83d704962d3b23c2uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1GradientMeshImpl).GetPatches(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiID2D1GradientStopCollection_4(self: COpaquePointer?): UInt = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID2D1GradientStopCollection_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Unit = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt())

private fun abiID2D1GradientStopCollection_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1GradientStopCollection_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID2D1GradientStopCollection(ptr: COpaquePointer) : ID2D1Resource(ptr) {
    fun GetGradientStopCount(): UInt = abiID2D1GradientStopCollection_4(ptr)
    fun GetGradientStops(gradientStops: CPointer<*>?, gradientStopsCount: UInt): Unit = abiID2D1GradientStopCollection_5(ptr, gradientStops, gradientStopsCount)
    fun GetGradientStops(gradientStops: CValuesRef<*>?, gradientStopsCount: UInt): Unit = memScoped { GetGradientStops(gradientStops?.getPointer(this), gradientStopsCount) }
    fun GetColorInterpolationGamma(): Int = abiID2D1GradientStopCollection_6(ptr)
    fun GetExtendMode(): Int = abiID2D1GradientStopCollection_7(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906a7u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1GradientStopCollectionImpl : ID2D1ResourceImpl {
    fun GetColorInterpolationGamma(): Int
    fun GetExtendMode(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906a7u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd906a7u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1GradientStopCollectionImpl).GetColorInterpolationGamma() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1GradientStopCollectionImpl).GetExtendMode() } },
            ))
        }
    }
}

private fun abiID2D1GradientStopCollection1_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Unit = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt())

private fun abiID2D1GradientStopCollection1_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1GradientStopCollection1_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1GradientStopCollection1_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1GradientStopCollection1_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID2D1GradientStopCollection1(ptr: COpaquePointer) : ID2D1GradientStopCollection(ptr) {
    fun GetGradientStops1(gradientStops: CPointer<*>?, gradientStopsCount: UInt): Unit = abiID2D1GradientStopCollection1_8(ptr, gradientStops, gradientStopsCount)
    fun GetGradientStops1(gradientStops: CValuesRef<*>?, gradientStopsCount: UInt): Unit = memScoped { GetGradientStops1(gradientStops?.getPointer(this), gradientStopsCount) }
    fun GetPreInterpolationSpace(): Int = abiID2D1GradientStopCollection1_9(ptr)
    fun GetPostInterpolationSpace(): Int = abiID2D1GradientStopCollection1_10(ptr)
    fun GetBufferPrecision(): Int = abiID2D1GradientStopCollection1_11(ptr)
    fun GetColorInterpolationMode(): Int = abiID2D1GradientStopCollection1_12(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae1572f4u, 0x5dd0u, 0x4777u, 0x998b9279472ae63buL)
    }
}

interface ID2D1GradientStopCollection1Impl : ID2D1GradientStopCollectionImpl {
    fun GetPreInterpolationSpace(): Int
    fun GetPostInterpolationSpace(): Int
    fun GetBufferPrecision(): Int
    fun GetColorInterpolationMode(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae1572f4u, 0x5dd0u, 0x4777u, 0x998b9279472ae63buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xae1572f4u, 0x5dd0u, 0x4777u, 0x998b9279472ae63buL), guidOf(0x2cd906a7u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1GradientStopCollection1Impl).GetColorInterpolationGamma() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1GradientStopCollection1Impl).GetExtendMode() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1GradientStopCollection1Impl).GetPreInterpolationSpace() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1GradientStopCollection1Impl).GetPostInterpolationSpace() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1GradientStopCollection1Impl).GetBufferPrecision() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1GradientStopCollection1Impl).GetColorInterpolationMode() } },
            ))
        }
    }
}

private fun abiID2D1HwndRenderTarget_57(self: COpaquePointer?): Int = method(self, 57).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1HwndRenderTarget_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1HwndRenderTarget_59(self: COpaquePointer?): COpaquePointer? = method(self, 59).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

open class ID2D1HwndRenderTarget(ptr: COpaquePointer) : ID2D1RenderTarget(ptr) {
    fun CheckWindowState(): Int = abiID2D1HwndRenderTarget_57(ptr)
    fun Resize(pixelSize: CPointer<*>?): Int = checkHresult(abiID2D1HwndRenderTarget_58(ptr, pixelSize))
    fun Resize(pixelSize: CValuesRef<*>?): Int = memScoped { Resize(pixelSize?.getPointer(this)) }
    fun GetHwnd(): COpaquePointer? = abiID2D1HwndRenderTarget_59(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd90698u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1HwndRenderTargetImpl : ID2D1RenderTargetImpl {
    fun CheckWindowState(): Int
    fun Resize(pixelSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd90698u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd90698u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90694u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1HwndRenderTargetImpl).CreateBitmapFromWicBitmap(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1HwndRenderTargetImpl).CreateSharedBitmap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1HwndRenderTargetImpl).CreateBitmapBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1HwndRenderTargetImpl).CreateSolidColorBrush(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1HwndRenderTargetImpl).CreateGradientStopCollection(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1HwndRenderTargetImpl).CreateLinearGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1HwndRenderTargetImpl).CreateRadialGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1HwndRenderTargetImpl).CreateCompatibleRenderTarget(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1HwndRenderTargetImpl).CreateLayer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1HwndRenderTargetImpl).CreateMesh(a0) } },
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
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1HwndRenderTargetImpl).GetAntialiasMode() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1HwndRenderTargetImpl).GetTextAntialiasMode() } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1HwndRenderTargetImpl).Flush(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1HwndRenderTargetImpl).EndDraw(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1HwndRenderTargetImpl).IsSupported(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1HwndRenderTargetImpl).CheckWindowState() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1HwndRenderTargetImpl).Resize(a0) } },
                null,
            ))
        }
    }
}

open class ID2D1Image(ptr: COpaquePointer) : ID2D1Resource(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65019f75u, 0x8da2u, 0x497cu, 0xb32cdfa34e48ede6uL)
    }
}

interface ID2D1ImageImpl : ID2D1ResourceImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65019f75u, 0x8da2u, 0x497cu, 0xb32cdfa34e48ede6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x65019f75u, 0x8da2u, 0x497cu, 0xb32cdfa34e48ede6uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiID2D1ImageBrush_8(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 8).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1ImageBrush_9(self: COpaquePointer?, a0: Int): Unit = method(self, 9).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1ImageBrush_10(self: COpaquePointer?, a0: Int): Unit = method(self, 10).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1ImageBrush_11(self: COpaquePointer?, a0: Int): Unit = method(self, 11).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1ImageBrush_12(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 12).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1ImageBrush_13(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 13).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1ImageBrush_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1ImageBrush_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1ImageBrush_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1ImageBrush_17(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 17).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1ImageBrush(ptr: COpaquePointer) : ID2D1Brush(ptr) {
    fun SetImage(image: CPointer<*>?): Unit = abiID2D1ImageBrush_8(ptr, image)
    fun SetImage(image: CValuesRef<*>?): Unit = memScoped { SetImage(image?.getPointer(this)) }
    fun SetExtendModeX(extendModeX: Int): Unit = abiID2D1ImageBrush_9(ptr, extendModeX)
    fun SetExtendModeY(extendModeY: Int): Unit = abiID2D1ImageBrush_10(ptr, extendModeY)
    fun SetInterpolationMode(interpolationMode: Int): Unit = abiID2D1ImageBrush_11(ptr, interpolationMode)
    fun SetSourceRectangle(sourceRectangle: CPointer<*>?): Unit = abiID2D1ImageBrush_12(ptr, sourceRectangle)
    fun SetSourceRectangle(sourceRectangle: CValuesRef<*>?): Unit = memScoped { SetSourceRectangle(sourceRectangle?.getPointer(this)) }
    fun GetImage(image: CPointer<*>?): Unit = abiID2D1ImageBrush_13(ptr, image)
    fun GetImage(image: CValuesRef<*>?): Unit = memScoped { GetImage(image?.getPointer(this)) }
    fun GetExtendModeX(): Int = abiID2D1ImageBrush_14(ptr)
    fun GetExtendModeY(): Int = abiID2D1ImageBrush_15(ptr)
    fun GetInterpolationMode(): Int = abiID2D1ImageBrush_16(ptr)
    fun GetSourceRectangle(sourceRectangle: CPointer<*>?): Unit = abiID2D1ImageBrush_17(ptr, sourceRectangle)
    fun GetSourceRectangle(sourceRectangle: CValuesRef<*>?): Unit = memScoped { GetSourceRectangle(sourceRectangle?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe9e984du, 0x3f95u, 0x407cu, 0xb5dbcb94d4e8f87cuL)
    }
}

interface ID2D1ImageBrushImpl : ID2D1BrushImpl {
    fun GetExtendModeX(): Int
    fun GetExtendModeY(): Int
    fun GetInterpolationMode(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe9e984du, 0x3f95u, 0x407cu, 0xb5dbcb94d4e8f87cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfe9e984du, 0x3f95u, 0x407cu, 0xb5dbcb94d4e8f87cuL), guidOf(0x2cd906a8u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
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
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1ImageBrushImpl).GetExtendModeX() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1ImageBrushImpl).GetExtendModeY() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1ImageBrushImpl).GetInterpolationMode() } },
                null,
            ))
        }
    }
}

private fun abiID2D1ImageSource_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1ImageSource_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID2D1ImageSource(ptr: COpaquePointer) : ID2D1Image(ptr) {
    fun OfferResources(): Int = checkHresult(abiID2D1ImageSource_4(ptr))
    fun TryReclaimResources(resourcesDiscarded: CPointer<*>?): Int = checkHresult(abiID2D1ImageSource_5(ptr, resourcesDiscarded))
    fun TryReclaimResources(resourcesDiscarded: CValuesRef<*>?): Int = memScoped { TryReclaimResources(resourcesDiscarded?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9b664e5u, 0x74a1u, 0x4378u, 0x9ac2eefc37a3f4d8uL)
    }
}

interface ID2D1ImageSourceImpl : ID2D1ImageImpl {
    fun OfferResources(): Int
    fun TryReclaimResources(resourcesDiscarded: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9b664e5u, 0x74a1u, 0x4378u, 0x9ac2eefc37a3f4d8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc9b664e5u, 0x74a1u, 0x4378u, 0x9ac2eefc37a3f4d8uL), guidOf(0x65019f75u, 0x8da2u, 0x497cu, 0xb32cdfa34e48ede6uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1ImageSourceImpl).OfferResources() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1ImageSourceImpl).TryReclaimResources(a0) } },
            ))
        }
    }
}

private fun abiID2D1ImageSourceFromWic_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1ImageSourceFromWic_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1ImageSourceFromWic_8(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 8).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1ImageSourceFromWic(ptr: COpaquePointer) : ID2D1ImageSource(ptr) {
    fun EnsureCached(rectangleToFill: CPointer<*>?): Int = checkHresult(abiID2D1ImageSourceFromWic_6(ptr, rectangleToFill))
    fun EnsureCached(rectangleToFill: CValuesRef<*>?): Int = memScoped { EnsureCached(rectangleToFill?.getPointer(this)) }
    fun TrimCache(rectangleToPreserve: CPointer<*>?): Int = checkHresult(abiID2D1ImageSourceFromWic_7(ptr, rectangleToPreserve))
    fun TrimCache(rectangleToPreserve: CValuesRef<*>?): Int = memScoped { TrimCache(rectangleToPreserve?.getPointer(this)) }
    fun GetSource(wicBitmapSource: CPointer<*>?): Unit = abiID2D1ImageSourceFromWic_8(ptr, wicBitmapSource)
    fun GetSource(wicBitmapSource: CValuesRef<*>?): Unit = memScoped { GetSource(wicBitmapSource?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77395441u, 0x1c8fu, 0x4555u, 0x8683f50dab0fe792uL)
    }
}

interface ID2D1ImageSourceFromWicImpl : ID2D1ImageSourceImpl {
    fun EnsureCached(rectangleToFill: COpaquePointer?): Int
    fun TrimCache(rectangleToPreserve: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77395441u, 0x1c8fu, 0x4555u, 0x8683f50dab0fe792uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x77395441u, 0x1c8fu, 0x4555u, 0x8683f50dab0fe792uL), guidOf(0xc9b664e5u, 0x74a1u, 0x4378u, 0x9ac2eefc37a3f4d8uL), guidOf(0x65019f75u, 0x8da2u, 0x497cu, 0xb32cdfa34e48ede6uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1ImageSourceFromWicImpl).OfferResources() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1ImageSourceFromWicImpl).TryReclaimResources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1ImageSourceFromWicImpl).EnsureCached(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1ImageSourceFromWicImpl).TrimCache(a0) } },
                null,
            ))
        }
    }
}

private fun abiID2D1Ink_4(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 4).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1Ink_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiID2D1Ink_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiID2D1Ink_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiID2D1Ink_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1Ink_10(self: COpaquePointer?): UInt = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID2D1Ink_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiID2D1Ink_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Float, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Float, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiID2D1Ink_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ID2D1Ink(ptr: COpaquePointer) : ID2D1Resource(ptr) {
    fun SetStartPoint(startPoint: CPointer<*>?): Unit = abiID2D1Ink_4(ptr, startPoint)
    fun SetStartPoint(startPoint: CValuesRef<*>?): Unit = memScoped { SetStartPoint(startPoint?.getPointer(this)) }
    fun AddSegments(segments: CPointer<*>?, segmentsCount: UInt): Int = checkHresult(abiID2D1Ink_6(ptr, segments, segmentsCount))
    fun AddSegments(segments: CValuesRef<*>?, segmentsCount: UInt): Int = memScoped { AddSegments(segments?.getPointer(this), segmentsCount) }
    fun RemoveSegmentsAtEnd(segmentsCount: UInt): Int = checkHresult(abiID2D1Ink_7(ptr, segmentsCount))
    fun SetSegments(startSegment: UInt, segments: CPointer<*>?, segmentsCount: UInt): Int = checkHresult(abiID2D1Ink_8(ptr, startSegment, segments, segmentsCount))
    fun SetSegments(startSegment: UInt, segments: CValuesRef<*>?, segmentsCount: UInt): Int = memScoped { SetSegments(startSegment, segments?.getPointer(this), segmentsCount) }
    fun SetSegmentAtEnd(segment: CPointer<*>?): Int = checkHresult(abiID2D1Ink_9(ptr, segment))
    fun SetSegmentAtEnd(segment: CValuesRef<*>?): Int = memScoped { SetSegmentAtEnd(segment?.getPointer(this)) }
    fun GetSegmentCount(): UInt = abiID2D1Ink_10(ptr)
    fun GetSegments(startSegment: UInt, segments: CPointer<*>?, segmentsCount: UInt): Int = checkHresult(abiID2D1Ink_11(ptr, startSegment, segments, segmentsCount))
    fun GetSegments(startSegment: UInt, segments: CValuesRef<*>?, segmentsCount: UInt): Int = memScoped { GetSegments(startSegment, segments?.getPointer(this), segmentsCount) }
    fun StreamAsGeometry(inkStyle: CPointer<*>?, worldTransform: CPointer<*>?, flatteningTolerance: Float, geometrySink: CPointer<*>?): Int = checkHresult(abiID2D1Ink_12(ptr, inkStyle, worldTransform, flatteningTolerance, geometrySink))
    fun StreamAsGeometry(inkStyle: CValuesRef<*>?, worldTransform: CValuesRef<*>?, flatteningTolerance: Float, geometrySink: CValuesRef<*>?): Int = memScoped { StreamAsGeometry(inkStyle?.getPointer(this), worldTransform?.getPointer(this), flatteningTolerance, geometrySink?.getPointer(this)) }
    fun GetBounds(inkStyle: CPointer<*>?, worldTransform: CPointer<*>?, bounds: CPointer<*>?): Int = checkHresult(abiID2D1Ink_13(ptr, inkStyle, worldTransform, bounds))
    fun GetBounds(inkStyle: CValuesRef<*>?, worldTransform: CValuesRef<*>?, bounds: CValuesRef<*>?): Int = memScoped { GetBounds(inkStyle?.getPointer(this), worldTransform?.getPointer(this), bounds?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb499923bu, 0x7029u, 0x478fu, 0xa8b3432c7c5f5312uL)
    }
}

interface ID2D1InkImpl : ID2D1ResourceImpl {
    fun AddSegments(segments: COpaquePointer?, segmentsCount: UInt): Int
    fun RemoveSegmentsAtEnd(segmentsCount: UInt): Int
    fun SetSegments(startSegment: UInt, segments: COpaquePointer?, segmentsCount: UInt): Int
    fun SetSegmentAtEnd(segment: COpaquePointer?): Int
    fun GetSegments(startSegment: UInt, segments: COpaquePointer?, segmentsCount: UInt): Int
    fun StreamAsGeometry(inkStyle: COpaquePointer?, worldTransform: COpaquePointer?, flatteningTolerance: Float, geometrySink: COpaquePointer?): Int
    fun GetBounds(inkStyle: COpaquePointer?, worldTransform: COpaquePointer?, bounds: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb499923bu, 0x7029u, 0x478fu, 0xa8b3432c7c5f5312uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb499923bu, 0x7029u, 0x478fu, 0xa8b3432c7c5f5312uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ID2D1InkImpl).AddSegments(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ID2D1InkImpl).RemoveSegmentsAtEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1InkImpl).SetSegments(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1InkImpl).SetSegmentAtEnd(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1InkImpl).GetSegments(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1InkImpl).StreamAsGeometry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1InkImpl).GetBounds(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiID2D1InkStyle_4(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 4).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1InkStyle_5(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 5).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1InkStyle_6(self: COpaquePointer?, a0: Int): Unit = method(self, 6).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1InkStyle_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID2D1InkStyle(ptr: COpaquePointer) : ID2D1Resource(ptr) {
    fun SetNibTransform(transform: CPointer<*>?): Unit = abiID2D1InkStyle_4(ptr, transform)
    fun SetNibTransform(transform: CValuesRef<*>?): Unit = memScoped { SetNibTransform(transform?.getPointer(this)) }
    fun GetNibTransform(transform: CPointer<*>?): Unit = abiID2D1InkStyle_5(ptr, transform)
    fun GetNibTransform(transform: CValuesRef<*>?): Unit = memScoped { GetNibTransform(transform?.getPointer(this)) }
    fun SetNibShape(nibShape: Int): Unit = abiID2D1InkStyle_6(ptr, nibShape)
    fun GetNibShape(): Int = abiID2D1InkStyle_7(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbae8b344u, 0x23fcu, 0x4071u, 0x8cb5d05d6f073848uL)
    }
}

interface ID2D1InkStyleImpl : ID2D1ResourceImpl {
    fun GetNibShape(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbae8b344u, 0x23fcu, 0x4071u, 0x8cb5d05d6f073848uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbae8b344u, 0x23fcu, 0x4071u, 0x8cb5d05d6f073848uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1InkStyleImpl).GetNibShape() } },
            ))
        }
    }
}

open class ID2D1Layer(ptr: COpaquePointer) : ID2D1Resource(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd9069bu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1LayerImpl : ID2D1ResourceImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd9069bu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd9069bu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
            ))
        }
    }
}

private fun abiID2D1LinearGradientBrush_8(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>): Unit = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>())) }

private fun abiID2D1LinearGradientBrush_9(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>): Unit = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>())) }

private fun abiID2D1LinearGradientBrush_12(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 12).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1LinearGradientBrush(ptr: COpaquePointer) : ID2D1Brush(ptr) {
    fun SetStartPoint(startPoint: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>): Unit = abiID2D1LinearGradientBrush_8(ptr, startPoint)
    fun SetEndPoint(endPoint: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>): Unit = abiID2D1LinearGradientBrush_9(ptr, endPoint)
    fun GetGradientStopCollection(gradientStopCollection: CPointer<*>?): Unit = abiID2D1LinearGradientBrush_12(ptr, gradientStopCollection)
    fun GetGradientStopCollection(gradientStopCollection: CValuesRef<*>?): Unit = memScoped { GetGradientStopCollection(gradientStopCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906abu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1LinearGradientBrushImpl : ID2D1BrushImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906abu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd906abu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd906a8u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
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

open class ID2D1LookupTable3D(ptr: COpaquePointer) : ID2D1Resource(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53dd9855u, 0xa3b0u, 0x4d5bu, 0x82e126e25c5e5797uL)
    }
}

interface ID2D1LookupTable3DImpl : ID2D1ResourceImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x53dd9855u, 0xa3b0u, 0x4d5bu, 0x82e126e25c5e5797uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x53dd9855u, 0xa3b0u, 0x4d5bu, 0x82e126e25c5e5797uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiID2D1Mesh_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID2D1Mesh(ptr: COpaquePointer) : ID2D1Resource(ptr) {
    fun Open(tessellationSink: CPointer<*>?): Int = checkHresult(abiID2D1Mesh_4(ptr, tessellationSink))
    fun Open(tessellationSink: CValuesRef<*>?): Int = memScoped { Open(tessellationSink?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906c2u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1MeshImpl : ID2D1ResourceImpl {
    fun Open(tessellationSink: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906c2u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd906c2u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1MeshImpl).Open(a0) } },
            ))
        }
    }
}

private fun abiID2D1Multithread_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1Multithread_4(self: COpaquePointer?): Unit = method(self, 4).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiID2D1Multithread_5(self: COpaquePointer?): Unit = method(self, 5).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class ID2D1Multithread(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetMultithreadProtected(): Int = abiID2D1Multithread_3(ptr)
    fun Enter(): Unit = abiID2D1Multithread_4(ptr)
    fun Leave(): Unit = abiID2D1Multithread_5(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31e6e7bcu, 0xe0ffu, 0x4d46u, 0x8c64a0a8c41c15d3uL)
    }
}

interface ID2D1MultithreadImpl {
    fun GetMultithreadProtected(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31e6e7bcu, 0xe0ffu, 0x4d46u, 0x8c64a0a8c41c15d3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x31e6e7bcu, 0xe0ffu, 0x4d46u, 0x8c64a0a8c41c15d3uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1MultithreadImpl).GetMultithreadProtected() } },
                null,
                null,
            ))
        }
    }
}

private fun abiID2D1OffsetTransform_4(self: COpaquePointer?, a0: CValue<platform.windows.POINT>): Unit = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.POINT>())) }

open class ID2D1OffsetTransform(ptr: COpaquePointer) : ID2D1TransformNode(ptr) {
    fun SetOffset(offset: CValue<platform.windows.POINT>): Unit = abiID2D1OffsetTransform_4(ptr, offset)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3fe6adeau, 0x7643u, 0x4f53u, 0xbd14a0ce63f24042uL)
    }
}

interface ID2D1OffsetTransformImpl : ID2D1TransformNodeImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3fe6adeau, 0x7643u, 0x4f53u, 0xbd14a0ce63f24042uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3fe6adeau, 0x7643u, 0x4f53u, 0xbd14a0ce63f24042uL), guidOf(0xb2efe1e7u, 0x729fu, 0x4102u, 0x949f505fa21bf666uL)), listOf(
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiID2D1PathGeometry_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1PathGeometry_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1PathGeometry_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1PathGeometry_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID2D1PathGeometry(ptr: COpaquePointer) : ID2D1Geometry(ptr) {
    fun Open(geometrySink: CPointer<*>?): Int = checkHresult(abiID2D1PathGeometry_17(ptr, geometrySink))
    fun Open(geometrySink: CValuesRef<*>?): Int = memScoped { Open(geometrySink?.getPointer(this)) }
    fun Stream(geometrySink: CPointer<*>?): Int = checkHresult(abiID2D1PathGeometry_18(ptr, geometrySink))
    fun Stream(geometrySink: CValuesRef<*>?): Int = memScoped { Stream(geometrySink?.getPointer(this)) }
    fun GetSegmentCount(count: CPointer<*>?): Int = checkHresult(abiID2D1PathGeometry_19(ptr, count))
    fun GetSegmentCount(count: CValuesRef<*>?): Int = memScoped { GetSegmentCount(count?.getPointer(this)) }
    fun GetFigureCount(count: CPointer<*>?): Int = checkHresult(abiID2D1PathGeometry_20(ptr, count))
    fun GetFigureCount(count: CValuesRef<*>?): Int = memScoped { GetFigureCount(count?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906a5u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1PathGeometryImpl : ID2D1GeometryImpl {
    fun Open(geometrySink: COpaquePointer?): Int
    fun Stream(geometrySink: COpaquePointer?): Int
    fun GetSegmentCount(count: COpaquePointer?): Int
    fun GetFigureCount(count: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906a5u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd906a5u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd906a1u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometryImpl).GetBounds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometryImpl).GetWidenedBounds(a0, a1, a2, a3, a4) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometryImpl).CompareWithGeometry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometryImpl).Simplify(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometryImpl).Tessellate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometryImpl).CombineWithGeometry(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometryImpl).Outline(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometryImpl).ComputeArea(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometryImpl).ComputeLength(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometryImpl).ComputePointAtLength(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometryImpl).Widen(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometryImpl).Open(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometryImpl).Stream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometryImpl).GetSegmentCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometryImpl).GetFigureCount(a0) } },
            ))
        }
    }
}

private fun abiID2D1PathGeometry1_21(self: COpaquePointer?, a0: Float, a1: UInt, a2: CPointer<*>?, a3: Float, a4: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Float, Int, Long, Float, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), a3, address(a4))

open class ID2D1PathGeometry1(ptr: COpaquePointer) : ID2D1PathGeometry(ptr) {
    fun ComputePointAndSegmentAtLength(length: Float, startSegment: UInt, worldTransform: CPointer<*>?, flatteningTolerance: Float, pointDescription: CPointer<*>?): Int = checkHresult(abiID2D1PathGeometry1_21(ptr, length, startSegment, worldTransform, flatteningTolerance, pointDescription))
    fun ComputePointAndSegmentAtLength(length: Float, startSegment: UInt, worldTransform: CValuesRef<*>?, flatteningTolerance: Float, pointDescription: CValuesRef<*>?): Int = memScoped { ComputePointAndSegmentAtLength(length, startSegment, worldTransform?.getPointer(this), flatteningTolerance, pointDescription?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62baa2d2u, 0xab54u, 0x41b7u, 0xb872787e0106a421uL)
    }
}

interface ID2D1PathGeometry1Impl : ID2D1PathGeometryImpl {
    fun ComputePointAndSegmentAtLength(length: Float, startSegment: UInt, worldTransform: COpaquePointer?, flatteningTolerance: Float, pointDescription: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62baa2d2u, 0xab54u, 0x41b7u, 0xb872787e0106a421uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x62baa2d2u, 0xab54u, 0x41b7u, 0xb872787e0106a421uL), guidOf(0x2cd906a5u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd906a1u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometry1Impl).GetBounds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometry1Impl).GetWidenedBounds(a0, a1, a2, a3, a4) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometry1Impl).CompareWithGeometry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometry1Impl).Simplify(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometry1Impl).Tessellate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometry1Impl).CombineWithGeometry(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometry1Impl).Outline(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometry1Impl).ComputeArea(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometry1Impl).ComputeLength(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometry1Impl).ComputePointAtLength(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometry1Impl).Widen(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometry1Impl).Open(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometry1Impl).Stream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometry1Impl).GetSegmentCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometry1Impl).GetFigureCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: UInt, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1PathGeometry1Impl).ComputePointAndSegmentAtLength(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiID2D1PrintControl_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.graphics.direct2d.common.D2D_SIZE_F>, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_SIZE_F>()), address(a2), address(a3), address(a4)) }

private fun abiID2D1PrintControl_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID2D1PrintControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddPage(commandList: CPointer<*>?, pageSize: CValue<windows.win32.graphics.direct2d.common.D2D_SIZE_F>, pagePrintTicketStream: CPointer<*>?, tag1: CPointer<*>?, tag2: CPointer<*>?): Int = checkHresult(abiID2D1PrintControl_3(ptr, commandList, pageSize, pagePrintTicketStream, tag1, tag2))
    fun AddPage(commandList: CValuesRef<*>?, pageSize: CValue<windows.win32.graphics.direct2d.common.D2D_SIZE_F>, pagePrintTicketStream: CValuesRef<*>?, tag1: CValuesRef<*>?, tag2: CValuesRef<*>?): Int = memScoped { AddPage(commandList?.getPointer(this), pageSize, pagePrintTicketStream?.getPointer(this), tag1?.getPointer(this), tag2?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiID2D1PrintControl_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c1d867du, 0xc290u, 0x41c8u, 0xae7e34a98702e9a5uL)
    }
}

interface ID2D1PrintControlImpl {
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c1d867du, 0xc290u, 0x41c8u, 0xae7e34a98702e9a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c1d867du, 0xc290u, 0x41c8u, 0xae7e34a98702e9a5uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1PrintControlImpl).Close() } },
            ))
        }
    }
}

private fun abiID2D1Properties_3(self: COpaquePointer?): UInt = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID2D1Properties_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiID2D1Properties_5(self: COpaquePointer?, a0: UInt): UInt = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUInt()

private fun abiID2D1Properties_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiID2D1Properties_7(self: COpaquePointer?, a0: CPointer<*>?): UInt = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0)).toUInt()

private fun abiID2D1Properties_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3.toInt())

private fun abiID2D1Properties_9(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), a3.toInt())

private fun abiID2D1Properties_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3.toInt())

private fun abiID2D1Properties_11(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), a3.toInt())

private fun abiID2D1Properties_12(self: COpaquePointer?, a0: UInt): UInt = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUInt()

private fun abiID2D1Properties_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ID2D1Properties(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPropertyCount(): UInt = abiID2D1Properties_3(ptr)
    fun GetPropertyName(index: UInt, name: CPointer<*>?, nameCount: UInt): Int = checkHresult(abiID2D1Properties_4(ptr, index, name, nameCount))
    fun GetPropertyName(index: UInt, name: CValuesRef<*>?, nameCount: UInt): Int = memScoped { GetPropertyName(index, name?.getPointer(this), nameCount) }
    fun GetPropertyNameLength(index: UInt): UInt = abiID2D1Properties_5(ptr, index)
    fun GetType(index: UInt): Int = abiID2D1Properties_6(ptr, index)
    fun GetPropertyIndex(name: CPointer<*>?): UInt = abiID2D1Properties_7(ptr, name)
    fun GetPropertyIndex(name: CValuesRef<*>?): UInt = memScoped { GetPropertyIndex(name?.getPointer(this)) }
    fun SetValueByName(name: CPointer<*>?, type: Int, data: CPointer<*>?, dataSize: UInt): Int = checkHresult(abiID2D1Properties_8(ptr, name, type, data, dataSize))
    fun SetValueByName(name: CValuesRef<*>?, type: Int, data: CValuesRef<*>?, dataSize: UInt): Int = memScoped { SetValueByName(name?.getPointer(this), type, data?.getPointer(this), dataSize) }
    fun SetValue(index: UInt, type: Int, data: CPointer<*>?, dataSize: UInt): Int = checkHresult(abiID2D1Properties_9(ptr, index, type, data, dataSize))
    fun SetValue(index: UInt, type: Int, data: CValuesRef<*>?, dataSize: UInt): Int = memScoped { SetValue(index, type, data?.getPointer(this), dataSize) }
    fun GetValueByName(name: CPointer<*>?, type: Int, data: CPointer<*>?, dataSize: UInt): Int = checkHresult(abiID2D1Properties_10(ptr, name, type, data, dataSize))
    fun GetValueByName(name: CValuesRef<*>?, type: Int, data: CValuesRef<*>?, dataSize: UInt): Int = memScoped { GetValueByName(name?.getPointer(this), type, data?.getPointer(this), dataSize) }
    fun GetValue(index: UInt, type: Int, data: CPointer<*>?, dataSize: UInt): Int = checkHresult(abiID2D1Properties_11(ptr, index, type, data, dataSize))
    fun GetValue(index: UInt, type: Int, data: CValuesRef<*>?, dataSize: UInt): Int = memScoped { GetValue(index, type, data?.getPointer(this), dataSize) }
    fun GetValueSize(index: UInt): UInt = abiID2D1Properties_12(ptr, index)
    fun GetSubProperties(index: UInt, subProperties: CPointer<*>?): Int = checkHresult(abiID2D1Properties_13(ptr, index, subProperties))
    fun GetSubProperties(index: UInt, subProperties: CValuesRef<*>?): Int = memScoped { GetSubProperties(index, subProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x483473d7u, 0xcd46u, 0x4f9du, 0x9d3a3112aa80159duL)
    }
}

interface ID2D1PropertiesImpl {
    fun GetPropertyName(index: UInt, name: COpaquePointer?, nameCount: UInt): Int
    fun GetType(index: UInt): Int
    fun SetValueByName(name: COpaquePointer?, type: Int, data: COpaquePointer?, dataSize: UInt): Int
    fun SetValue(index: UInt, type: Int, data: COpaquePointer?, dataSize: UInt): Int
    fun GetValueByName(name: COpaquePointer?, type: Int, data: COpaquePointer?, dataSize: UInt): Int
    fun GetValue(index: UInt, type: Int, data: COpaquePointer?, dataSize: UInt): Int
    fun GetSubProperties(index: UInt, subProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x483473d7u, 0xcd46u, 0x4f9du, 0x9d3a3112aa80159duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x483473d7u, 0xcd46u, 0x4f9du, 0x9d3a3112aa80159duL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1PropertiesImpl).GetPropertyName(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ID2D1PropertiesImpl).GetType(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ID2D1PropertiesImpl).SetValueByName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ID2D1PropertiesImpl).SetValue(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ID2D1PropertiesImpl).GetValueByName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ID2D1PropertiesImpl).GetValue(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ID2D1PropertiesImpl).GetSubProperties(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1RadialGradientBrush_8(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>): Unit = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>())) }

private fun abiID2D1RadialGradientBrush_9(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>): Unit = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>())) }

private fun abiID2D1RadialGradientBrush_10(self: COpaquePointer?, a0: Float): Unit = method(self, 10).toCPointer<CFunction<(Long, Float) -> Unit>>()!!(address(self), a0)

private fun abiID2D1RadialGradientBrush_11(self: COpaquePointer?, a0: Float): Unit = method(self, 11).toCPointer<CFunction<(Long, Float) -> Unit>>()!!(address(self), a0)

private fun abiID2D1RadialGradientBrush_14(self: COpaquePointer?): Float = method(self, 14).toCPointer<CFunction<(Long) -> Float>>()!!(address(self))

private fun abiID2D1RadialGradientBrush_15(self: COpaquePointer?): Float = method(self, 15).toCPointer<CFunction<(Long) -> Float>>()!!(address(self))

private fun abiID2D1RadialGradientBrush_16(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 16).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1RadialGradientBrush(ptr: COpaquePointer) : ID2D1Brush(ptr) {
    fun SetCenter(center: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>): Unit = abiID2D1RadialGradientBrush_8(ptr, center)
    fun SetGradientOriginOffset(gradientOriginOffset: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>): Unit = abiID2D1RadialGradientBrush_9(ptr, gradientOriginOffset)
    fun SetRadiusX(radiusX: Float): Unit = abiID2D1RadialGradientBrush_10(ptr, radiusX)
    fun SetRadiusY(radiusY: Float): Unit = abiID2D1RadialGradientBrush_11(ptr, radiusY)
    fun GetRadiusX(): Float = abiID2D1RadialGradientBrush_14(ptr)
    fun GetRadiusY(): Float = abiID2D1RadialGradientBrush_15(ptr)
    fun GetGradientStopCollection(gradientStopCollection: CPointer<*>?): Unit = abiID2D1RadialGradientBrush_16(ptr, gradientStopCollection)
    fun GetGradientStopCollection(gradientStopCollection: CValuesRef<*>?): Unit = memScoped { GetGradientStopCollection(gradientStopCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906acu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1RadialGradientBrushImpl : ID2D1BrushImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906acu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd906acu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd906a8u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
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

private fun abiID2D1RectangleGeometry_17(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 17).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1RectangleGeometry(ptr: COpaquePointer) : ID2D1Geometry(ptr) {
    fun GetRect(rect: CPointer<*>?): Unit = abiID2D1RectangleGeometry_17(ptr, rect)
    fun GetRect(rect: CValuesRef<*>?): Unit = memScoped { GetRect(rect?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906a2u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1RectangleGeometryImpl : ID2D1GeometryImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906a2u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd906a2u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd906a1u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1RectangleGeometryImpl).GetBounds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1RectangleGeometryImpl).GetWidenedBounds(a0, a1, a2, a3, a4) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1RectangleGeometryImpl).CompareWithGeometry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1RectangleGeometryImpl).Simplify(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1RectangleGeometryImpl).Tessellate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1RectangleGeometryImpl).CombineWithGeometry(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1RectangleGeometryImpl).Outline(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1RectangleGeometryImpl).ComputeArea(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1RectangleGeometryImpl).ComputeLength(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1RectangleGeometryImpl).ComputePointAtLength(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1RectangleGeometryImpl).Widen(a0, a1, a2, a3, a4) } },
                null,
            ))
        }
    }
}

private fun abiID2D1RenderInfo_3(self: COpaquePointer?, a0: UInt, a1: CValue<D2D1_INPUT_DESCRIPTION>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), byValue(a1.getPointer(this), sizeOf<D2D1_INPUT_DESCRIPTION>())) }

private fun abiID2D1RenderInfo_4(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiID2D1RenderInfo_5(self: COpaquePointer?, a0: Int): Unit = method(self, 5).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1RenderInfo_6(self: COpaquePointer?, a0: UInt): Unit = method(self, 6).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0.toInt())

open class ID2D1RenderInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetInputDescription(inputIndex: UInt, inputDescription: CValue<D2D1_INPUT_DESCRIPTION>): Int = checkHresult(abiID2D1RenderInfo_3(ptr, inputIndex, inputDescription))
    fun SetOutputBuffer(bufferPrecision: Int, channelDepth: Int): Int = checkHresult(abiID2D1RenderInfo_4(ptr, bufferPrecision, channelDepth))
    fun SetCached(isCached: Int): Unit = abiID2D1RenderInfo_5(ptr, isCached)
    fun SetInstructionCountHint(instructionCount: UInt): Unit = abiID2D1RenderInfo_6(ptr, instructionCount)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x519ae1bdu, 0xd19au, 0x420du, 0xb849364f594776b7uL)
    }
}

interface ID2D1RenderInfoImpl {
    fun SetOutputBuffer(bufferPrecision: Int, channelDepth: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x519ae1bdu, 0xd19au, 0x420du, 0xb849364f594776b7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x519ae1bdu, 0xd19au, 0x420du, 0xb849364f594776b7uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ID2D1RenderInfoImpl).SetOutputBuffer(a0, a1) } },
                null,
                null,
            ))
        }
    }
}

private fun abiID2D1RenderTarget_4(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_SIZE_U>, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_SIZE_U>()), address(a1), a2.toInt(), address(a3), address(a4)) }

private fun abiID2D1RenderTarget_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID2D1RenderTarget_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiID2D1RenderTarget_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiID2D1RenderTarget_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID2D1RenderTarget_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, a3, address(a4))

private fun abiID2D1RenderTarget_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiID2D1RenderTarget_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiID2D1RenderTarget_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4))

private fun abiID2D1RenderTarget_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1RenderTarget_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1RenderTarget_15(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a1: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a2: CPointer<*>?, a3: Float, a4: CPointer<*>?): Unit = memScoped { method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long, Float, Long) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), byValue(a1.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a2), a3, address(a4)) }

private fun abiID2D1RenderTarget_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Float, a3: CPointer<*>?): Unit = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Float, Long) -> Unit>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiID2D1RenderTarget_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1RenderTarget_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Float, a3: CPointer<*>?): Unit = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Float, Long) -> Unit>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiID2D1RenderTarget_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1RenderTarget_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Float, a3: CPointer<*>?): Unit = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Float, Long) -> Unit>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiID2D1RenderTarget_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1RenderTarget_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Float, a3: CPointer<*>?): Unit = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Float, Long) -> Unit>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiID2D1RenderTarget_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Unit = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID2D1RenderTarget_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1RenderTarget_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Unit = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

private fun abiID2D1RenderTarget_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Float, a3: Int, a4: CPointer<*>?): Unit = method(self, 26).toCPointer<CFunction<(Long, Long, Long, Float, Int, Long) -> Unit>>()!!(address(self), address(a0), address(a1), a2, a3, address(a4))

private fun abiID2D1RenderTarget_27(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: Int, a6: Int): Unit = method(self, 27).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Int, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), a5, a6)

private fun abiID2D1RenderTarget_28(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Unit = memScoped { method(self, 28).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a1), address(a2), a3) }

private fun abiID2D1RenderTarget_29(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Unit = memScoped { method(self, 29).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Unit>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2F>()), address(a1), address(a2), a3) }

private fun abiID2D1RenderTarget_30(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 30).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1RenderTarget_31(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 31).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1RenderTarget_32(self: COpaquePointer?, a0: Int): Unit = method(self, 32).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1RenderTarget_33(self: COpaquePointer?): Int = method(self, 33).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1RenderTarget_34(self: COpaquePointer?, a0: Int): Unit = method(self, 34).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiID2D1RenderTarget_35(self: COpaquePointer?): Int = method(self, 35).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1RenderTarget_36(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 36).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1RenderTarget_37(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 37).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1RenderTarget_38(self: COpaquePointer?, a0: ULong, a1: ULong): Unit = method(self, 38).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), a0.toLong(), a1.toLong())

private fun abiID2D1RenderTarget_39(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 39).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1RenderTarget_40(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 40).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1RenderTarget_41(self: COpaquePointer?): Unit = method(self, 41).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiID2D1RenderTarget_42(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1RenderTarget_43(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 43).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1RenderTarget_44(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 44).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1RenderTarget_45(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Unit = method(self, 45).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1)

private fun abiID2D1RenderTarget_46(self: COpaquePointer?): Unit = method(self, 46).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiID2D1RenderTarget_47(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 47).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1RenderTarget_48(self: COpaquePointer?): Unit = method(self, 48).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiID2D1RenderTarget_49(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1RenderTarget_51(self: COpaquePointer?, a0: Float, a1: Float): Unit = method(self, 51).toCPointer<CFunction<(Long, Float, Float) -> Unit>>()!!(address(self), a0, a1)

private fun abiID2D1RenderTarget_52(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 52).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1RenderTarget_55(self: COpaquePointer?): UInt = method(self, 55).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID2D1RenderTarget_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID2D1RenderTarget(ptr: COpaquePointer) : ID2D1Resource(ptr) {
    fun CreateBitmap(size: CValue<windows.win32.graphics.direct2d.common.D2D_SIZE_U>, srcData: CPointer<*>?, pitch: UInt, bitmapProperties: CPointer<*>?, bitmap: CPointer<*>?): Int = checkHresult(abiID2D1RenderTarget_4(ptr, size, srcData, pitch, bitmapProperties, bitmap))
    fun CreateBitmap(size: CValue<windows.win32.graphics.direct2d.common.D2D_SIZE_U>, srcData: CValuesRef<*>?, pitch: UInt, bitmapProperties: CValuesRef<*>?, bitmap: CValuesRef<*>?): Int = memScoped { CreateBitmap(size, srcData?.getPointer(this), pitch, bitmapProperties?.getPointer(this), bitmap?.getPointer(this)) }
    fun CreateBitmapFromWicBitmap(wicBitmapSource: CPointer<*>?, bitmapProperties: CPointer<*>?, bitmap: CPointer<*>?): Int = checkHresult(abiID2D1RenderTarget_5(ptr, wicBitmapSource, bitmapProperties, bitmap))
    fun CreateBitmapFromWicBitmap(wicBitmapSource: CValuesRef<*>?, bitmapProperties: CValuesRef<*>?, bitmap: CValuesRef<*>?): Int = memScoped { CreateBitmapFromWicBitmap(wicBitmapSource?.getPointer(this), bitmapProperties?.getPointer(this), bitmap?.getPointer(this)) }
    fun CreateSharedBitmap(riid: CPointer<*>?, data: CPointer<*>?, bitmapProperties: CPointer<*>?, bitmap: CPointer<*>?): Int = checkHresult(abiID2D1RenderTarget_6(ptr, riid, data, bitmapProperties, bitmap))
    fun CreateSharedBitmap(riid: CValuesRef<*>?, data: CValuesRef<*>?, bitmapProperties: CValuesRef<*>?, bitmap: CValuesRef<*>?): Int = memScoped { CreateSharedBitmap(riid?.getPointer(this), data?.getPointer(this), bitmapProperties?.getPointer(this), bitmap?.getPointer(this)) }
    fun CreateBitmapBrush(bitmap: CPointer<*>?, bitmapBrushProperties: CPointer<*>?, brushProperties: CPointer<*>?, bitmapBrush: CPointer<*>?): Int = checkHresult(abiID2D1RenderTarget_7(ptr, bitmap, bitmapBrushProperties, brushProperties, bitmapBrush))
    fun CreateBitmapBrush(bitmap: CValuesRef<*>?, bitmapBrushProperties: CValuesRef<*>?, brushProperties: CValuesRef<*>?, bitmapBrush: CValuesRef<*>?): Int = memScoped { CreateBitmapBrush(bitmap?.getPointer(this), bitmapBrushProperties?.getPointer(this), brushProperties?.getPointer(this), bitmapBrush?.getPointer(this)) }
    fun CreateSolidColorBrush(color: CPointer<*>?, brushProperties: CPointer<*>?, solidColorBrush: CPointer<*>?): Int = checkHresult(abiID2D1RenderTarget_8(ptr, color, brushProperties, solidColorBrush))
    fun CreateSolidColorBrush(color: CValuesRef<*>?, brushProperties: CValuesRef<*>?, solidColorBrush: CValuesRef<*>?): Int = memScoped { CreateSolidColorBrush(color?.getPointer(this), brushProperties?.getPointer(this), solidColorBrush?.getPointer(this)) }
    fun CreateGradientStopCollection(gradientStops: CPointer<*>?, gradientStopsCount: UInt, colorInterpolationGamma: Int, extendMode: Int, gradientStopCollection: CPointer<*>?): Int = checkHresult(abiID2D1RenderTarget_9(ptr, gradientStops, gradientStopsCount, colorInterpolationGamma, extendMode, gradientStopCollection))
    fun CreateGradientStopCollection(gradientStops: CValuesRef<*>?, gradientStopsCount: UInt, colorInterpolationGamma: Int, extendMode: Int, gradientStopCollection: CValuesRef<*>?): Int = memScoped { CreateGradientStopCollection(gradientStops?.getPointer(this), gradientStopsCount, colorInterpolationGamma, extendMode, gradientStopCollection?.getPointer(this)) }
    fun CreateLinearGradientBrush(linearGradientBrushProperties: CPointer<*>?, brushProperties: CPointer<*>?, gradientStopCollection: CPointer<*>?, linearGradientBrush: CPointer<*>?): Int = checkHresult(abiID2D1RenderTarget_10(ptr, linearGradientBrushProperties, brushProperties, gradientStopCollection, linearGradientBrush))
    fun CreateLinearGradientBrush(linearGradientBrushProperties: CValuesRef<*>?, brushProperties: CValuesRef<*>?, gradientStopCollection: CValuesRef<*>?, linearGradientBrush: CValuesRef<*>?): Int = memScoped { CreateLinearGradientBrush(linearGradientBrushProperties?.getPointer(this), brushProperties?.getPointer(this), gradientStopCollection?.getPointer(this), linearGradientBrush?.getPointer(this)) }
    fun CreateRadialGradientBrush(radialGradientBrushProperties: CPointer<*>?, brushProperties: CPointer<*>?, gradientStopCollection: CPointer<*>?, radialGradientBrush: CPointer<*>?): Int = checkHresult(abiID2D1RenderTarget_11(ptr, radialGradientBrushProperties, brushProperties, gradientStopCollection, radialGradientBrush))
    fun CreateRadialGradientBrush(radialGradientBrushProperties: CValuesRef<*>?, brushProperties: CValuesRef<*>?, gradientStopCollection: CValuesRef<*>?, radialGradientBrush: CValuesRef<*>?): Int = memScoped { CreateRadialGradientBrush(radialGradientBrushProperties?.getPointer(this), brushProperties?.getPointer(this), gradientStopCollection?.getPointer(this), radialGradientBrush?.getPointer(this)) }
    fun CreateCompatibleRenderTarget(desiredSize: CPointer<*>?, desiredPixelSize: CPointer<*>?, desiredFormat: CPointer<*>?, options: Int, bitmapRenderTarget: CPointer<*>?): Int = checkHresult(abiID2D1RenderTarget_12(ptr, desiredSize, desiredPixelSize, desiredFormat, options, bitmapRenderTarget))
    fun CreateCompatibleRenderTarget(desiredSize: CValuesRef<*>?, desiredPixelSize: CValuesRef<*>?, desiredFormat: CValuesRef<*>?, options: Int, bitmapRenderTarget: CValuesRef<*>?): Int = memScoped { CreateCompatibleRenderTarget(desiredSize?.getPointer(this), desiredPixelSize?.getPointer(this), desiredFormat?.getPointer(this), options, bitmapRenderTarget?.getPointer(this)) }
    fun CreateLayer(size: CPointer<*>?, layer: CPointer<*>?): Int = checkHresult(abiID2D1RenderTarget_13(ptr, size, layer))
    fun CreateLayer(size: CValuesRef<*>?, layer: CValuesRef<*>?): Int = memScoped { CreateLayer(size?.getPointer(this), layer?.getPointer(this)) }
    fun CreateMesh(mesh: CPointer<*>?): Int = checkHresult(abiID2D1RenderTarget_14(ptr, mesh))
    fun CreateMesh(mesh: CValuesRef<*>?): Int = memScoped { CreateMesh(mesh?.getPointer(this)) }
    fun DrawLine(point0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, point1: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, brush: CPointer<*>?, strokeWidth: Float, strokeStyle: CPointer<*>?): Unit = abiID2D1RenderTarget_15(ptr, point0, point1, brush, strokeWidth, strokeStyle)
    fun DrawLine(point0: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, point1: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, brush: CValuesRef<*>?, strokeWidth: Float, strokeStyle: CValuesRef<*>?): Unit = memScoped { DrawLine(point0, point1, brush?.getPointer(this), strokeWidth, strokeStyle?.getPointer(this)) }
    fun DrawRectangle(rect: CPointer<*>?, brush: CPointer<*>?, strokeWidth: Float, strokeStyle: CPointer<*>?): Unit = abiID2D1RenderTarget_16(ptr, rect, brush, strokeWidth, strokeStyle)
    fun DrawRectangle(rect: CValuesRef<*>?, brush: CValuesRef<*>?, strokeWidth: Float, strokeStyle: CValuesRef<*>?): Unit = memScoped { DrawRectangle(rect?.getPointer(this), brush?.getPointer(this), strokeWidth, strokeStyle?.getPointer(this)) }
    fun FillRectangle(rect: CPointer<*>?, brush: CPointer<*>?): Unit = abiID2D1RenderTarget_17(ptr, rect, brush)
    fun FillRectangle(rect: CValuesRef<*>?, brush: CValuesRef<*>?): Unit = memScoped { FillRectangle(rect?.getPointer(this), brush?.getPointer(this)) }
    fun DrawRoundedRectangle(roundedRect: CPointer<*>?, brush: CPointer<*>?, strokeWidth: Float, strokeStyle: CPointer<*>?): Unit = abiID2D1RenderTarget_18(ptr, roundedRect, brush, strokeWidth, strokeStyle)
    fun DrawRoundedRectangle(roundedRect: CValuesRef<*>?, brush: CValuesRef<*>?, strokeWidth: Float, strokeStyle: CValuesRef<*>?): Unit = memScoped { DrawRoundedRectangle(roundedRect?.getPointer(this), brush?.getPointer(this), strokeWidth, strokeStyle?.getPointer(this)) }
    fun FillRoundedRectangle(roundedRect: CPointer<*>?, brush: CPointer<*>?): Unit = abiID2D1RenderTarget_19(ptr, roundedRect, brush)
    fun FillRoundedRectangle(roundedRect: CValuesRef<*>?, brush: CValuesRef<*>?): Unit = memScoped { FillRoundedRectangle(roundedRect?.getPointer(this), brush?.getPointer(this)) }
    fun DrawEllipse(ellipse: CPointer<*>?, brush: CPointer<*>?, strokeWidth: Float, strokeStyle: CPointer<*>?): Unit = abiID2D1RenderTarget_20(ptr, ellipse, brush, strokeWidth, strokeStyle)
    fun DrawEllipse(ellipse: CValuesRef<*>?, brush: CValuesRef<*>?, strokeWidth: Float, strokeStyle: CValuesRef<*>?): Unit = memScoped { DrawEllipse(ellipse?.getPointer(this), brush?.getPointer(this), strokeWidth, strokeStyle?.getPointer(this)) }
    fun FillEllipse(ellipse: CPointer<*>?, brush: CPointer<*>?): Unit = abiID2D1RenderTarget_21(ptr, ellipse, brush)
    fun FillEllipse(ellipse: CValuesRef<*>?, brush: CValuesRef<*>?): Unit = memScoped { FillEllipse(ellipse?.getPointer(this), brush?.getPointer(this)) }
    fun DrawGeometry(geometry: CPointer<*>?, brush: CPointer<*>?, strokeWidth: Float, strokeStyle: CPointer<*>?): Unit = abiID2D1RenderTarget_22(ptr, geometry, brush, strokeWidth, strokeStyle)
    fun DrawGeometry(geometry: CValuesRef<*>?, brush: CValuesRef<*>?, strokeWidth: Float, strokeStyle: CValuesRef<*>?): Unit = memScoped { DrawGeometry(geometry?.getPointer(this), brush?.getPointer(this), strokeWidth, strokeStyle?.getPointer(this)) }
    fun FillGeometry(geometry: CPointer<*>?, brush: CPointer<*>?, opacityBrush: CPointer<*>?): Unit = abiID2D1RenderTarget_23(ptr, geometry, brush, opacityBrush)
    fun FillGeometry(geometry: CValuesRef<*>?, brush: CValuesRef<*>?, opacityBrush: CValuesRef<*>?): Unit = memScoped { FillGeometry(geometry?.getPointer(this), brush?.getPointer(this), opacityBrush?.getPointer(this)) }
    fun FillMesh(mesh: CPointer<*>?, brush: CPointer<*>?): Unit = abiID2D1RenderTarget_24(ptr, mesh, brush)
    fun FillMesh(mesh: CValuesRef<*>?, brush: CValuesRef<*>?): Unit = memScoped { FillMesh(mesh?.getPointer(this), brush?.getPointer(this)) }
    fun FillOpacityMask(opacityMask: CPointer<*>?, brush: CPointer<*>?, content: Int, destinationRectangle: CPointer<*>?, sourceRectangle: CPointer<*>?): Unit = abiID2D1RenderTarget_25(ptr, opacityMask, brush, content, destinationRectangle, sourceRectangle)
    fun FillOpacityMask(opacityMask: CValuesRef<*>?, brush: CValuesRef<*>?, content: Int, destinationRectangle: CValuesRef<*>?, sourceRectangle: CValuesRef<*>?): Unit = memScoped { FillOpacityMask(opacityMask?.getPointer(this), brush?.getPointer(this), content, destinationRectangle?.getPointer(this), sourceRectangle?.getPointer(this)) }
    fun DrawBitmap(bitmap: CPointer<*>?, destinationRectangle: CPointer<*>?, opacity: Float, interpolationMode: Int, sourceRectangle: CPointer<*>?): Unit = abiID2D1RenderTarget_26(ptr, bitmap, destinationRectangle, opacity, interpolationMode, sourceRectangle)
    fun DrawBitmap(bitmap: CValuesRef<*>?, destinationRectangle: CValuesRef<*>?, opacity: Float, interpolationMode: Int, sourceRectangle: CValuesRef<*>?): Unit = memScoped { DrawBitmap(bitmap?.getPointer(this), destinationRectangle?.getPointer(this), opacity, interpolationMode, sourceRectangle?.getPointer(this)) }
    fun DrawText(string: CPointer<*>?, stringLength: UInt, textFormat: CPointer<*>?, layoutRect: CPointer<*>?, defaultFillBrush: CPointer<*>?, options: Int, measuringMode: Int): Unit = abiID2D1RenderTarget_27(ptr, string, stringLength, textFormat, layoutRect, defaultFillBrush, options, measuringMode)
    fun DrawText(string: CValuesRef<*>?, stringLength: UInt, textFormat: CValuesRef<*>?, layoutRect: CValuesRef<*>?, defaultFillBrush: CValuesRef<*>?, options: Int, measuringMode: Int): Unit = memScoped { DrawText(string?.getPointer(this), stringLength, textFormat?.getPointer(this), layoutRect?.getPointer(this), defaultFillBrush?.getPointer(this), options, measuringMode) }
    fun DrawTextLayout(origin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, textLayout: CPointer<*>?, defaultFillBrush: CPointer<*>?, options: Int): Unit = abiID2D1RenderTarget_28(ptr, origin, textLayout, defaultFillBrush, options)
    fun DrawTextLayout(origin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, textLayout: CValuesRef<*>?, defaultFillBrush: CValuesRef<*>?, options: Int): Unit = memScoped { DrawTextLayout(origin, textLayout?.getPointer(this), defaultFillBrush?.getPointer(this), options) }
    fun DrawGlyphRun(baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CPointer<*>?, foregroundBrush: CPointer<*>?, measuringMode: Int): Unit = abiID2D1RenderTarget_29(ptr, baselineOrigin, glyphRun, foregroundBrush, measuringMode)
    fun DrawGlyphRun(baselineOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2F>, glyphRun: CValuesRef<*>?, foregroundBrush: CValuesRef<*>?, measuringMode: Int): Unit = memScoped { DrawGlyphRun(baselineOrigin, glyphRun?.getPointer(this), foregroundBrush?.getPointer(this), measuringMode) }
    fun SetTransform(transform: CPointer<*>?): Unit = abiID2D1RenderTarget_30(ptr, transform)
    fun SetTransform(transform: CValuesRef<*>?): Unit = memScoped { SetTransform(transform?.getPointer(this)) }
    fun GetTransform(transform: CPointer<*>?): Unit = abiID2D1RenderTarget_31(ptr, transform)
    fun GetTransform(transform: CValuesRef<*>?): Unit = memScoped { GetTransform(transform?.getPointer(this)) }
    fun SetAntialiasMode(antialiasMode: Int): Unit = abiID2D1RenderTarget_32(ptr, antialiasMode)
    fun GetAntialiasMode(): Int = abiID2D1RenderTarget_33(ptr)
    fun SetTextAntialiasMode(textAntialiasMode: Int): Unit = abiID2D1RenderTarget_34(ptr, textAntialiasMode)
    fun GetTextAntialiasMode(): Int = abiID2D1RenderTarget_35(ptr)
    fun SetTextRenderingParams(textRenderingParams: CPointer<*>?): Unit = abiID2D1RenderTarget_36(ptr, textRenderingParams)
    fun SetTextRenderingParams(textRenderingParams: CValuesRef<*>?): Unit = memScoped { SetTextRenderingParams(textRenderingParams?.getPointer(this)) }
    fun GetTextRenderingParams(textRenderingParams: CPointer<*>?): Unit = abiID2D1RenderTarget_37(ptr, textRenderingParams)
    fun GetTextRenderingParams(textRenderingParams: CValuesRef<*>?): Unit = memScoped { GetTextRenderingParams(textRenderingParams?.getPointer(this)) }
    fun SetTags(tag1: ULong, tag2: ULong): Unit = abiID2D1RenderTarget_38(ptr, tag1, tag2)
    fun GetTags(tag1: CPointer<*>?, tag2: CPointer<*>?): Unit = abiID2D1RenderTarget_39(ptr, tag1, tag2)
    fun GetTags(tag1: CValuesRef<*>?, tag2: CValuesRef<*>?): Unit = memScoped { GetTags(tag1?.getPointer(this), tag2?.getPointer(this)) }
    fun PushLayer(layerParameters: CPointer<*>?, layer: CPointer<*>?): Unit = abiID2D1RenderTarget_40(ptr, layerParameters, layer)
    fun PushLayer(layerParameters: CValuesRef<*>?, layer: CValuesRef<*>?): Unit = memScoped { PushLayer(layerParameters?.getPointer(this), layer?.getPointer(this)) }
    fun PopLayer(): Unit = abiID2D1RenderTarget_41(ptr)
    fun Flush(tag1: CPointer<*>?, tag2: CPointer<*>?): Int = checkHresult(abiID2D1RenderTarget_42(ptr, tag1, tag2))
    fun Flush(tag1: CValuesRef<*>?, tag2: CValuesRef<*>?): Int = memScoped { Flush(tag1?.getPointer(this), tag2?.getPointer(this)) }
    fun SaveDrawingState(drawingStateBlock: CPointer<*>?): Unit = abiID2D1RenderTarget_43(ptr, drawingStateBlock)
    fun SaveDrawingState(drawingStateBlock: CValuesRef<*>?): Unit = memScoped { SaveDrawingState(drawingStateBlock?.getPointer(this)) }
    fun RestoreDrawingState(drawingStateBlock: CPointer<*>?): Unit = abiID2D1RenderTarget_44(ptr, drawingStateBlock)
    fun RestoreDrawingState(drawingStateBlock: CValuesRef<*>?): Unit = memScoped { RestoreDrawingState(drawingStateBlock?.getPointer(this)) }
    fun PushAxisAlignedClip(clipRect: CPointer<*>?, antialiasMode: Int): Unit = abiID2D1RenderTarget_45(ptr, clipRect, antialiasMode)
    fun PushAxisAlignedClip(clipRect: CValuesRef<*>?, antialiasMode: Int): Unit = memScoped { PushAxisAlignedClip(clipRect?.getPointer(this), antialiasMode) }
    fun PopAxisAlignedClip(): Unit = abiID2D1RenderTarget_46(ptr)
    fun Clear(clearColor: CPointer<*>?): Unit = abiID2D1RenderTarget_47(ptr, clearColor)
    fun Clear(clearColor: CValuesRef<*>?): Unit = memScoped { Clear(clearColor?.getPointer(this)) }
    fun BeginDraw(): Unit = abiID2D1RenderTarget_48(ptr)
    fun EndDraw(tag1: CPointer<*>?, tag2: CPointer<*>?): Int = checkHresult(abiID2D1RenderTarget_49(ptr, tag1, tag2))
    fun EndDraw(tag1: CValuesRef<*>?, tag2: CValuesRef<*>?): Int = memScoped { EndDraw(tag1?.getPointer(this), tag2?.getPointer(this)) }
    fun SetDpi(dpiX: Float, dpiY: Float): Unit = abiID2D1RenderTarget_51(ptr, dpiX, dpiY)
    fun GetDpi(dpiX: CPointer<*>?, dpiY: CPointer<*>?): Unit = abiID2D1RenderTarget_52(ptr, dpiX, dpiY)
    fun GetDpi(dpiX: CValuesRef<*>?, dpiY: CValuesRef<*>?): Unit = memScoped { GetDpi(dpiX?.getPointer(this), dpiY?.getPointer(this)) }
    fun GetMaximumBitmapSize(): UInt = abiID2D1RenderTarget_55(ptr)
    fun IsSupported(renderTargetProperties: CPointer<*>?): Int = abiID2D1RenderTarget_56(ptr, renderTargetProperties)
    fun IsSupported(renderTargetProperties: CValuesRef<*>?): Int = memScoped { IsSupported(renderTargetProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd90694u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1RenderTargetImpl : ID2D1ResourceImpl {
    fun CreateBitmapFromWicBitmap(wicBitmapSource: COpaquePointer?, bitmapProperties: COpaquePointer?, bitmap: COpaquePointer?): Int
    fun CreateSharedBitmap(riid: COpaquePointer?, data: COpaquePointer?, bitmapProperties: COpaquePointer?, bitmap: COpaquePointer?): Int
    fun CreateBitmapBrush(bitmap: COpaquePointer?, bitmapBrushProperties: COpaquePointer?, brushProperties: COpaquePointer?, bitmapBrush: COpaquePointer?): Int
    fun CreateSolidColorBrush(color: COpaquePointer?, brushProperties: COpaquePointer?, solidColorBrush: COpaquePointer?): Int
    fun CreateGradientStopCollection(gradientStops: COpaquePointer?, gradientStopsCount: UInt, colorInterpolationGamma: Int, extendMode: Int, gradientStopCollection: COpaquePointer?): Int
    fun CreateLinearGradientBrush(linearGradientBrushProperties: COpaquePointer?, brushProperties: COpaquePointer?, gradientStopCollection: COpaquePointer?, linearGradientBrush: COpaquePointer?): Int
    fun CreateRadialGradientBrush(radialGradientBrushProperties: COpaquePointer?, brushProperties: COpaquePointer?, gradientStopCollection: COpaquePointer?, radialGradientBrush: COpaquePointer?): Int
    fun CreateCompatibleRenderTarget(desiredSize: COpaquePointer?, desiredPixelSize: COpaquePointer?, desiredFormat: COpaquePointer?, options: Int, bitmapRenderTarget: COpaquePointer?): Int
    fun CreateLayer(size: COpaquePointer?, layer: COpaquePointer?): Int
    fun CreateMesh(mesh: COpaquePointer?): Int
    fun GetAntialiasMode(): Int
    fun GetTextAntialiasMode(): Int
    fun Flush(tag1: COpaquePointer?, tag2: COpaquePointer?): Int
    fun EndDraw(tag1: COpaquePointer?, tag2: COpaquePointer?): Int
    fun IsSupported(renderTargetProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd90694u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd90694u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1RenderTargetImpl).CreateBitmapFromWicBitmap(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1RenderTargetImpl).CreateSharedBitmap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1RenderTargetImpl).CreateBitmapBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1RenderTargetImpl).CreateSolidColorBrush(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1RenderTargetImpl).CreateGradientStopCollection(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1RenderTargetImpl).CreateLinearGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1RenderTargetImpl).CreateRadialGradientBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ID2D1RenderTargetImpl).CreateCompatibleRenderTarget(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1RenderTargetImpl).CreateLayer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1RenderTargetImpl).CreateMesh(a0) } },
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
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1RenderTargetImpl).GetAntialiasMode() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1RenderTargetImpl).GetTextAntialiasMode() } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1RenderTargetImpl).Flush(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1RenderTargetImpl).EndDraw(a0, a1) } },
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1RenderTargetImpl).IsSupported(a0) } },
            ))
        }
    }
}

private fun abiID2D1Resource_3(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1Resource(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFactory(factory: CPointer<*>?): Unit = abiID2D1Resource_3(ptr, factory)
    fun GetFactory(factory: CValuesRef<*>?): Unit = memScoped { GetFactory(factory?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1ResourceImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiID2D1ResourceTexture_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), a5.toInt())

open class ID2D1ResourceTexture(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Update(minimumExtents: CPointer<*>?, maximimumExtents: CPointer<*>?, strides: CPointer<*>?, dimensions: UInt, data: CPointer<*>?, dataCount: UInt): Int = checkHresult(abiID2D1ResourceTexture_3(ptr, minimumExtents, maximimumExtents, strides, dimensions, data, dataCount))
    fun Update(minimumExtents: CValuesRef<*>?, maximimumExtents: CValuesRef<*>?, strides: CValuesRef<*>?, dimensions: UInt, data: CValuesRef<*>?, dataCount: UInt): Int = memScoped { Update(minimumExtents?.getPointer(this), maximimumExtents?.getPointer(this), strides?.getPointer(this), dimensions, data?.getPointer(this), dataCount) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x688d15c3u, 0x2b0u, 0x438du, 0xb13ad1b44c32c39auL)
    }
}

interface ID2D1ResourceTextureImpl {
    fun Update(minimumExtents: COpaquePointer?, maximimumExtents: COpaquePointer?, strides: COpaquePointer?, dimensions: UInt, data: COpaquePointer?, dataCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x688d15c3u, 0x2b0u, 0x438du, 0xb13ad1b44c32c39auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x688d15c3u, 0x2b0u, 0x438du, 0xb13ad1b44c32c39auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ID2D1ResourceTextureImpl).Update(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiID2D1RoundedRectangleGeometry_17(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 17).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1RoundedRectangleGeometry(ptr: COpaquePointer) : ID2D1Geometry(ptr) {
    fun GetRoundedRect(roundedRect: CPointer<*>?): Unit = abiID2D1RoundedRectangleGeometry_17(ptr, roundedRect)
    fun GetRoundedRect(roundedRect: CValuesRef<*>?): Unit = memScoped { GetRoundedRect(roundedRect?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906a3u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1RoundedRectangleGeometryImpl : ID2D1GeometryImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906a3u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd906a3u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd906a1u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1RoundedRectangleGeometryImpl).GetBounds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1RoundedRectangleGeometryImpl).GetWidenedBounds(a0, a1, a2, a3, a4) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1RoundedRectangleGeometryImpl).CompareWithGeometry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1RoundedRectangleGeometryImpl).Simplify(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1RoundedRectangleGeometryImpl).Tessellate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1RoundedRectangleGeometryImpl).CombineWithGeometry(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1RoundedRectangleGeometryImpl).Outline(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1RoundedRectangleGeometryImpl).ComputeArea(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1RoundedRectangleGeometryImpl).ComputeLength(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1RoundedRectangleGeometryImpl).ComputePointAtLength(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1RoundedRectangleGeometryImpl).Widen(a0, a1, a2, a3, a4) } },
                null,
            ))
        }
    }
}

private fun abiID2D1SolidColorBrush_8(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 8).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1SolidColorBrush(ptr: COpaquePointer) : ID2D1Brush(ptr) {
    fun SetColor(color: CPointer<*>?): Unit = abiID2D1SolidColorBrush_8(ptr, color)
    fun SetColor(color: CValuesRef<*>?): Unit = memScoped { SetColor(color?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906a9u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1SolidColorBrushImpl : ID2D1BrushImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906a9u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd906a9u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd906a8u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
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

private fun abiID2D1SourceTransform_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1SourceTransform_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2U>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), byValue(a2.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_POINT_2U>())) }

open class ID2D1SourceTransform(ptr: COpaquePointer) : ID2D1Transform(ptr) {
    fun SetRenderInfo(renderInfo: CPointer<*>?): Int = checkHresult(abiID2D1SourceTransform_7(ptr, renderInfo))
    fun SetRenderInfo(renderInfo: CValuesRef<*>?): Int = memScoped { SetRenderInfo(renderInfo?.getPointer(this)) }
    fun Draw(target: CPointer<*>?, drawRect: CPointer<*>?, targetOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2U>): Int = checkHresult(abiID2D1SourceTransform_8(ptr, target, drawRect, targetOrigin))
    fun Draw(target: CValuesRef<*>?, drawRect: CValuesRef<*>?, targetOrigin: CValue<windows.win32.graphics.direct2d.common.D2D_POINT_2U>): Int = memScoped { Draw(target?.getPointer(this), drawRect?.getPointer(this), targetOrigin) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb1800ddu, 0xc34u, 0x4cf9u, 0xbe9031cc0a5653e1uL)
    }
}

interface ID2D1SourceTransformImpl : ID2D1TransformImpl {
    fun SetRenderInfo(renderInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb1800ddu, 0xc34u, 0x4cf9u, 0xbe9031cc0a5653e1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdb1800ddu, 0xc34u, 0x4cf9u, 0xbe9031cc0a5653e1uL), guidOf(0xef1a287du, 0x342au, 0x4f76u, 0x8fdbda0d6ea9f92buL), guidOf(0xb2efe1e7u, 0x729fu, 0x4102u, 0x949f505fa21bf666uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1SourceTransformImpl).MapOutputRectToInputRects(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1SourceTransformImpl).MapInputRectsToOutputRect(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1SourceTransformImpl).SetRenderInfo(a0) } },
                null,
            ))
        }
    }
}

private fun abiID2D1SpriteBatch_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: UInt, a7: UInt, a8: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), a5.toInt(), a6.toInt(), a7.toInt(), a8.toInt())

private fun abiID2D1SpriteBatch_5(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: UInt, a8: UInt, a9: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4), address(a5), a6.toInt(), a7.toInt(), a8.toInt(), a9.toInt())

private fun abiID2D1SpriteBatch_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4), address(a5))

private fun abiID2D1SpriteBatch_7(self: COpaquePointer?): UInt = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID2D1SpriteBatch_8(self: COpaquePointer?): Unit = method(self, 8).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class ID2D1SpriteBatch(ptr: COpaquePointer) : ID2D1Resource(ptr) {
    fun AddSprites(spriteCount: UInt, destinationRectangles: CPointer<*>?, sourceRectangles: CPointer<*>?, colors: CPointer<*>?, transforms: CPointer<*>?, destinationRectanglesStride: UInt, sourceRectanglesStride: UInt, colorsStride: UInt, transformsStride: UInt): Int = checkHresult(abiID2D1SpriteBatch_4(ptr, spriteCount, destinationRectangles, sourceRectangles, colors, transforms, destinationRectanglesStride, sourceRectanglesStride, colorsStride, transformsStride))
    fun AddSprites(spriteCount: UInt, destinationRectangles: CValuesRef<*>?, sourceRectangles: CValuesRef<*>?, colors: CValuesRef<*>?, transforms: CValuesRef<*>?, destinationRectanglesStride: UInt, sourceRectanglesStride: UInt, colorsStride: UInt, transformsStride: UInt): Int = memScoped { AddSprites(spriteCount, destinationRectangles?.getPointer(this), sourceRectangles?.getPointer(this), colors?.getPointer(this), transforms?.getPointer(this), destinationRectanglesStride, sourceRectanglesStride, colorsStride, transformsStride) }
    fun SetSprites(startIndex: UInt, spriteCount: UInt, destinationRectangles: CPointer<*>?, sourceRectangles: CPointer<*>?, colors: CPointer<*>?, transforms: CPointer<*>?, destinationRectanglesStride: UInt, sourceRectanglesStride: UInt, colorsStride: UInt, transformsStride: UInt): Int = checkHresult(abiID2D1SpriteBatch_5(ptr, startIndex, spriteCount, destinationRectangles, sourceRectangles, colors, transforms, destinationRectanglesStride, sourceRectanglesStride, colorsStride, transformsStride))
    fun SetSprites(startIndex: UInt, spriteCount: UInt, destinationRectangles: CValuesRef<*>?, sourceRectangles: CValuesRef<*>?, colors: CValuesRef<*>?, transforms: CValuesRef<*>?, destinationRectanglesStride: UInt, sourceRectanglesStride: UInt, colorsStride: UInt, transformsStride: UInt): Int = memScoped { SetSprites(startIndex, spriteCount, destinationRectangles?.getPointer(this), sourceRectangles?.getPointer(this), colors?.getPointer(this), transforms?.getPointer(this), destinationRectanglesStride, sourceRectanglesStride, colorsStride, transformsStride) }
    fun GetSprites(startIndex: UInt, spriteCount: UInt, destinationRectangles: CPointer<*>?, sourceRectangles: CPointer<*>?, colors: CPointer<*>?, transforms: CPointer<*>?): Int = checkHresult(abiID2D1SpriteBatch_6(ptr, startIndex, spriteCount, destinationRectangles, sourceRectangles, colors, transforms))
    fun GetSprites(startIndex: UInt, spriteCount: UInt, destinationRectangles: CValuesRef<*>?, sourceRectangles: CValuesRef<*>?, colors: CValuesRef<*>?, transforms: CValuesRef<*>?): Int = memScoped { GetSprites(startIndex, spriteCount, destinationRectangles?.getPointer(this), sourceRectangles?.getPointer(this), colors?.getPointer(this), transforms?.getPointer(this)) }
    fun GetSpriteCount(): UInt = abiID2D1SpriteBatch_7(ptr)
    fun Clear(): Unit = abiID2D1SpriteBatch_8(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4dc583bfu, 0x3a10u, 0x438au, 0x8722e9765224f1f1uL)
    }
}

interface ID2D1SpriteBatchImpl : ID2D1ResourceImpl {
    fun AddSprites(spriteCount: UInt, destinationRectangles: COpaquePointer?, sourceRectangles: COpaquePointer?, colors: COpaquePointer?, transforms: COpaquePointer?, destinationRectanglesStride: UInt, sourceRectanglesStride: UInt, colorsStride: UInt, transformsStride: UInt): Int
    fun SetSprites(startIndex: UInt, spriteCount: UInt, destinationRectangles: COpaquePointer?, sourceRectangles: COpaquePointer?, colors: COpaquePointer?, transforms: COpaquePointer?, destinationRectanglesStride: UInt, sourceRectanglesStride: UInt, colorsStride: UInt, transformsStride: UInt): Int
    fun GetSprites(startIndex: UInt, spriteCount: UInt, destinationRectangles: COpaquePointer?, sourceRectangles: COpaquePointer?, colors: COpaquePointer?, transforms: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4dc583bfu, 0x3a10u, 0x438au, 0x8722e9765224f1f1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4dc583bfu, 0x3a10u, 0x438au, 0x8722e9765224f1f1uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: UInt, a7: UInt, a8: UInt -> implemented(self) { (it as ID2D1SpriteBatchImpl).AddSprites(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: UInt, a8: UInt, a9: UInt -> implemented(self) { (it as ID2D1SpriteBatchImpl).SetSprites(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ID2D1SpriteBatchImpl).GetSprites(a0, a1, a2, a3, a4, a5) } },
                null,
                null,
            ))
        }
    }
}

private fun abiID2D1StrokeStyle_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1StrokeStyle_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1StrokeStyle_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1StrokeStyle_7(self: COpaquePointer?): Float = method(self, 7).toCPointer<CFunction<(Long) -> Float>>()!!(address(self))

private fun abiID2D1StrokeStyle_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1StrokeStyle_9(self: COpaquePointer?): Float = method(self, 9).toCPointer<CFunction<(Long) -> Float>>()!!(address(self))

private fun abiID2D1StrokeStyle_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1StrokeStyle_11(self: COpaquePointer?): UInt = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID2D1StrokeStyle_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Unit = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt())

open class ID2D1StrokeStyle(ptr: COpaquePointer) : ID2D1Resource(ptr) {
    fun GetStartCap(): Int = abiID2D1StrokeStyle_4(ptr)
    fun GetEndCap(): Int = abiID2D1StrokeStyle_5(ptr)
    fun GetDashCap(): Int = abiID2D1StrokeStyle_6(ptr)
    fun GetMiterLimit(): Float = abiID2D1StrokeStyle_7(ptr)
    fun GetLineJoin(): Int = abiID2D1StrokeStyle_8(ptr)
    fun GetDashOffset(): Float = abiID2D1StrokeStyle_9(ptr)
    fun GetDashStyle(): Int = abiID2D1StrokeStyle_10(ptr)
    fun GetDashesCount(): UInt = abiID2D1StrokeStyle_11(ptr)
    fun GetDashes(dashes: CPointer<*>?, dashesCount: UInt): Unit = abiID2D1StrokeStyle_12(ptr, dashes, dashesCount)
    fun GetDashes(dashes: CValuesRef<*>?, dashesCount: UInt): Unit = memScoped { GetDashes(dashes?.getPointer(this), dashesCount) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd9069du, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1StrokeStyleImpl : ID2D1ResourceImpl {
    fun GetStartCap(): Int
    fun GetEndCap(): Int
    fun GetDashCap(): Int
    fun GetLineJoin(): Int
    fun GetDashStyle(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd9069du, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd9069du, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1StrokeStyleImpl).GetStartCap() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1StrokeStyleImpl).GetEndCap() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1StrokeStyleImpl).GetDashCap() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1StrokeStyleImpl).GetLineJoin() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1StrokeStyleImpl).GetDashStyle() } },
                null,
                null,
            ))
        }
    }
}

private fun abiID2D1StrokeStyle1_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID2D1StrokeStyle1(ptr: COpaquePointer) : ID2D1StrokeStyle(ptr) {
    fun GetStrokeTransformType(): Int = abiID2D1StrokeStyle1_13(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10a72a66u, 0xe91cu, 0x43f4u, 0x993fddf4b82b0b4auL)
    }
}

interface ID2D1StrokeStyle1Impl : ID2D1StrokeStyleImpl {
    fun GetStrokeTransformType(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10a72a66u, 0xe91cu, 0x43f4u, 0x993fddf4b82b0b4auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x10a72a66u, 0xe91cu, 0x43f4u, 0x993fddf4b82b0b4auL), guidOf(0x2cd9069du, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1StrokeStyle1Impl).GetStartCap() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1StrokeStyle1Impl).GetEndCap() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1StrokeStyle1Impl).GetDashCap() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1StrokeStyle1Impl).GetLineJoin() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1StrokeStyle1Impl).GetDashStyle() } },
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1StrokeStyle1Impl).GetStrokeTransformType() } },
            ))
        }
    }
}

private fun abiID2D1SvgAttribute_4(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 4).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1SvgAttribute_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ID2D1SvgAttribute(ptr: COpaquePointer) : ID2D1Resource(ptr) {
    fun GetElement(element: CPointer<*>?): Unit = abiID2D1SvgAttribute_4(ptr, element)
    fun GetElement(element: CValuesRef<*>?): Unit = memScoped { GetElement(element?.getPointer(this)) }
    fun Clone(attribute: CPointer<*>?): Int = checkHresult(abiID2D1SvgAttribute_5(ptr, attribute))
    fun Clone(attribute: CValuesRef<*>?): Int = memScoped { Clone(attribute?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9cdb0ddu, 0xf8c9u, 0x4e70u, 0xb7c2301c80292c5euL)
    }
}

interface ID2D1SvgAttributeImpl : ID2D1ResourceImpl {
    fun Clone(attribute: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9cdb0ddu, 0xf8c9u, 0x4e70u, 0xb7c2301c80292c5euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc9cdb0ddu, 0xf8c9u, 0x4e70u, 0xb7c2301c80292c5euL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1SvgAttributeImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiID2D1SvgDocument_4(self: COpaquePointer?, a0: CValue<windows.win32.graphics.direct2d.common.D2D_SIZE_F>): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.graphics.direct2d.common.D2D_SIZE_F>())) }

private fun abiID2D1SvgDocument_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1SvgDocument_7(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 7).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1SvgDocument_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1SvgDocument_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1SvgDocument_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1SvgDocument_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiID2D1SvgDocument_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiID2D1SvgDocument_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiID2D1SvgDocument_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

open class ID2D1SvgDocument(ptr: COpaquePointer) : ID2D1Resource(ptr) {
    fun SetViewportSize(viewportSize: CValue<windows.win32.graphics.direct2d.common.D2D_SIZE_F>): Int = checkHresult(abiID2D1SvgDocument_4(ptr, viewportSize))
    fun SetRoot(root: CPointer<*>?): Int = checkHresult(abiID2D1SvgDocument_6(ptr, root))
    fun SetRoot(root: CValuesRef<*>?): Int = memScoped { SetRoot(root?.getPointer(this)) }
    fun GetRoot(root: CPointer<*>?): Unit = abiID2D1SvgDocument_7(ptr, root)
    fun GetRoot(root: CValuesRef<*>?): Unit = memScoped { GetRoot(root?.getPointer(this)) }
    fun FindElementById(id: CPointer<*>?, svgElement: CPointer<*>?): Int = checkHresult(abiID2D1SvgDocument_8(ptr, id, svgElement))
    fun FindElementById(id: CValuesRef<*>?, svgElement: CValuesRef<*>?): Int = memScoped { FindElementById(id?.getPointer(this), svgElement?.getPointer(this)) }
    fun Serialize(outputXmlStream: CPointer<*>?, subtree: CPointer<*>?): Int = checkHresult(abiID2D1SvgDocument_9(ptr, outputXmlStream, subtree))
    fun Serialize(outputXmlStream: CValuesRef<*>?, subtree: CValuesRef<*>?): Int = memScoped { Serialize(outputXmlStream?.getPointer(this), subtree?.getPointer(this)) }
    fun Deserialize(inputXmlStream: CPointer<*>?, subtree: CPointer<*>?): Int = checkHresult(abiID2D1SvgDocument_10(ptr, inputXmlStream, subtree))
    fun Deserialize(inputXmlStream: CValuesRef<*>?, subtree: CValuesRef<*>?): Int = memScoped { Deserialize(inputXmlStream?.getPointer(this), subtree?.getPointer(this)) }
    fun CreatePaint(paintType: Int, color: CPointer<*>?, id: CPointer<*>?, paint: CPointer<*>?): Int = checkHresult(abiID2D1SvgDocument_11(ptr, paintType, color, id, paint))
    fun CreatePaint(paintType: Int, color: CValuesRef<*>?, id: CValuesRef<*>?, paint: CValuesRef<*>?): Int = memScoped { CreatePaint(paintType, color?.getPointer(this), id?.getPointer(this), paint?.getPointer(this)) }
    fun CreateStrokeDashArray(dashes: CPointer<*>?, dashesCount: UInt, strokeDashArray: CPointer<*>?): Int = checkHresult(abiID2D1SvgDocument_12(ptr, dashes, dashesCount, strokeDashArray))
    fun CreateStrokeDashArray(dashes: CValuesRef<*>?, dashesCount: UInt, strokeDashArray: CValuesRef<*>?): Int = memScoped { CreateStrokeDashArray(dashes?.getPointer(this), dashesCount, strokeDashArray?.getPointer(this)) }
    fun CreatePointCollection(points: CPointer<*>?, pointsCount: UInt, pointCollection: CPointer<*>?): Int = checkHresult(abiID2D1SvgDocument_13(ptr, points, pointsCount, pointCollection))
    fun CreatePointCollection(points: CValuesRef<*>?, pointsCount: UInt, pointCollection: CValuesRef<*>?): Int = memScoped { CreatePointCollection(points?.getPointer(this), pointsCount, pointCollection?.getPointer(this)) }
    fun CreatePathData(segmentData: CPointer<*>?, segmentDataCount: UInt, commands: CPointer<*>?, commandsCount: UInt, pathData: CPointer<*>?): Int = checkHresult(abiID2D1SvgDocument_14(ptr, segmentData, segmentDataCount, commands, commandsCount, pathData))
    fun CreatePathData(segmentData: CValuesRef<*>?, segmentDataCount: UInt, commands: CValuesRef<*>?, commandsCount: UInt, pathData: CValuesRef<*>?): Int = memScoped { CreatePathData(segmentData?.getPointer(this), segmentDataCount, commands?.getPointer(this), commandsCount, pathData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86b88e4du, 0xafa4u, 0x4d7bu, 0x88e468a51c4a0aecuL)
    }
}

interface ID2D1SvgDocumentImpl : ID2D1ResourceImpl {
    fun SetRoot(root: COpaquePointer?): Int
    fun FindElementById(id: COpaquePointer?, svgElement: COpaquePointer?): Int
    fun Serialize(outputXmlStream: COpaquePointer?, subtree: COpaquePointer?): Int
    fun Deserialize(inputXmlStream: COpaquePointer?, subtree: COpaquePointer?): Int
    fun CreatePaint(paintType: Int, color: COpaquePointer?, id: COpaquePointer?, paint: COpaquePointer?): Int
    fun CreateStrokeDashArray(dashes: COpaquePointer?, dashesCount: UInt, strokeDashArray: COpaquePointer?): Int
    fun CreatePointCollection(points: COpaquePointer?, pointsCount: UInt, pointCollection: COpaquePointer?): Int
    fun CreatePathData(segmentData: COpaquePointer?, segmentDataCount: UInt, commands: COpaquePointer?, commandsCount: UInt, pathData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86b88e4du, 0xafa4u, 0x4d7bu, 0x88e468a51c4a0aecuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x86b88e4du, 0xafa4u, 0x4d7bu, 0x88e468a51c4a0aecuL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1SvgDocumentImpl).SetRoot(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1SvgDocumentImpl).FindElementById(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1SvgDocumentImpl).Serialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1SvgDocumentImpl).Deserialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ID2D1SvgDocumentImpl).CreatePaint(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1SvgDocumentImpl).CreateStrokeDashArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ID2D1SvgDocumentImpl).CreatePointCollection(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ID2D1SvgDocumentImpl).CreatePathData(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiID2D1SvgElement_4(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 4).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1SvgElement_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiID2D1SvgElement_6(self: COpaquePointer?): UInt = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID2D1SvgElement_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1SvgElement_8(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 8).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1SvgElement_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1SvgElement_10(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 10).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1SvgElement_11(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 11).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1SvgElement_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1SvgElement_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1SvgElement_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1SvgElement_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1SvgElement_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1SvgElement_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1SvgElement_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1SvgElement_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1SvgElement_20(self: COpaquePointer?): UInt = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID2D1SvgElement_21(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiID2D1SvgElement_22(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiID2D1SvgElement_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1SvgElement_24(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiID2D1SvgElement_25(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiID2D1SvgElement_26(self: COpaquePointer?): UInt = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID2D1SvgElement_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiID2D1SvgElement_28(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: UInt): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3.toInt())

private fun abiID2D1SvgElement_29(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiID2D1SvgElement_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiID2D1SvgElement_31(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: UInt): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3.toInt())

private fun abiID2D1SvgElement_32(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: UInt): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3.toInt())

private fun abiID2D1SvgElement_33(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

open class ID2D1SvgElement(ptr: COpaquePointer) : ID2D1Resource(ptr) {
    fun GetDocument(document: CPointer<*>?): Unit = abiID2D1SvgElement_4(ptr, document)
    fun GetDocument(document: CValuesRef<*>?): Unit = memScoped { GetDocument(document?.getPointer(this)) }
    fun GetTagName(name: CPointer<*>?, nameCount: UInt): Int = checkHresult(abiID2D1SvgElement_5(ptr, name, nameCount))
    fun GetTagName(name: CValuesRef<*>?, nameCount: UInt): Int = memScoped { GetTagName(name?.getPointer(this), nameCount) }
    fun GetTagNameLength(): UInt = abiID2D1SvgElement_6(ptr)
    fun IsTextContent(): Int = abiID2D1SvgElement_7(ptr)
    fun GetParent(parent: CPointer<*>?): Unit = abiID2D1SvgElement_8(ptr, parent)
    fun GetParent(parent: CValuesRef<*>?): Unit = memScoped { GetParent(parent?.getPointer(this)) }
    fun HasChildren(): Int = abiID2D1SvgElement_9(ptr)
    fun GetFirstChild(child: CPointer<*>?): Unit = abiID2D1SvgElement_10(ptr, child)
    fun GetFirstChild(child: CValuesRef<*>?): Unit = memScoped { GetFirstChild(child?.getPointer(this)) }
    fun GetLastChild(child: CPointer<*>?): Unit = abiID2D1SvgElement_11(ptr, child)
    fun GetLastChild(child: CValuesRef<*>?): Unit = memScoped { GetLastChild(child?.getPointer(this)) }
    fun GetPreviousChild(referenceChild: CPointer<*>?, previousChild: CPointer<*>?): Int = checkHresult(abiID2D1SvgElement_12(ptr, referenceChild, previousChild))
    fun GetPreviousChild(referenceChild: CValuesRef<*>?, previousChild: CValuesRef<*>?): Int = memScoped { GetPreviousChild(referenceChild?.getPointer(this), previousChild?.getPointer(this)) }
    fun GetNextChild(referenceChild: CPointer<*>?, nextChild: CPointer<*>?): Int = checkHresult(abiID2D1SvgElement_13(ptr, referenceChild, nextChild))
    fun GetNextChild(referenceChild: CValuesRef<*>?, nextChild: CValuesRef<*>?): Int = memScoped { GetNextChild(referenceChild?.getPointer(this), nextChild?.getPointer(this)) }
    fun InsertChildBefore(newChild: CPointer<*>?, referenceChild: CPointer<*>?): Int = checkHresult(abiID2D1SvgElement_14(ptr, newChild, referenceChild))
    fun InsertChildBefore(newChild: CValuesRef<*>?, referenceChild: CValuesRef<*>?): Int = memScoped { InsertChildBefore(newChild?.getPointer(this), referenceChild?.getPointer(this)) }
    fun AppendChild(newChild: CPointer<*>?): Int = checkHresult(abiID2D1SvgElement_15(ptr, newChild))
    fun AppendChild(newChild: CValuesRef<*>?): Int = memScoped { AppendChild(newChild?.getPointer(this)) }
    fun ReplaceChild(newChild: CPointer<*>?, oldChild: CPointer<*>?): Int = checkHresult(abiID2D1SvgElement_16(ptr, newChild, oldChild))
    fun ReplaceChild(newChild: CValuesRef<*>?, oldChild: CValuesRef<*>?): Int = memScoped { ReplaceChild(newChild?.getPointer(this), oldChild?.getPointer(this)) }
    fun RemoveChild(oldChild: CPointer<*>?): Int = checkHresult(abiID2D1SvgElement_17(ptr, oldChild))
    fun RemoveChild(oldChild: CValuesRef<*>?): Int = memScoped { RemoveChild(oldChild?.getPointer(this)) }
    fun CreateChild(tagName: CPointer<*>?, newChild: CPointer<*>?): Int = checkHresult(abiID2D1SvgElement_18(ptr, tagName, newChild))
    fun CreateChild(tagName: CValuesRef<*>?, newChild: CValuesRef<*>?): Int = memScoped { CreateChild(tagName?.getPointer(this), newChild?.getPointer(this)) }
    fun IsAttributeSpecified(name: CPointer<*>?, inherited: CPointer<*>?): Int = abiID2D1SvgElement_19(ptr, name, inherited)
    fun IsAttributeSpecified(name: CValuesRef<*>?, inherited: CValuesRef<*>?): Int = memScoped { IsAttributeSpecified(name?.getPointer(this), inherited?.getPointer(this)) }
    fun GetSpecifiedAttributeCount(): UInt = abiID2D1SvgElement_20(ptr)
    fun GetSpecifiedAttributeName(index: UInt, name: CPointer<*>?, nameCount: UInt, inherited: CPointer<*>?): Int = checkHresult(abiID2D1SvgElement_21(ptr, index, name, nameCount, inherited))
    fun GetSpecifiedAttributeName(index: UInt, name: CValuesRef<*>?, nameCount: UInt, inherited: CValuesRef<*>?): Int = memScoped { GetSpecifiedAttributeName(index, name?.getPointer(this), nameCount, inherited?.getPointer(this)) }
    fun GetSpecifiedAttributeNameLength(index: UInt, nameLength: CPointer<*>?, inherited: CPointer<*>?): Int = checkHresult(abiID2D1SvgElement_22(ptr, index, nameLength, inherited))
    fun GetSpecifiedAttributeNameLength(index: UInt, nameLength: CValuesRef<*>?, inherited: CValuesRef<*>?): Int = memScoped { GetSpecifiedAttributeNameLength(index, nameLength?.getPointer(this), inherited?.getPointer(this)) }
    fun RemoveAttribute(name: CPointer<*>?): Int = checkHresult(abiID2D1SvgElement_23(ptr, name))
    fun RemoveAttribute(name: CValuesRef<*>?): Int = memScoped { RemoveAttribute(name?.getPointer(this)) }
    fun SetTextValue(name: CPointer<*>?, nameCount: UInt): Int = checkHresult(abiID2D1SvgElement_24(ptr, name, nameCount))
    fun SetTextValue(name: CValuesRef<*>?, nameCount: UInt): Int = memScoped { SetTextValue(name?.getPointer(this), nameCount) }
    fun GetTextValue(name: CPointer<*>?, nameCount: UInt): Int = checkHresult(abiID2D1SvgElement_25(ptr, name, nameCount))
    fun GetTextValue(name: CValuesRef<*>?, nameCount: UInt): Int = memScoped { GetTextValue(name?.getPointer(this), nameCount) }
    fun GetTextValueLength(): UInt = abiID2D1SvgElement_26(ptr)
    fun SetAttributeValue(name: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiID2D1SvgElement_27(ptr, name, value0))
    fun SetAttributeValue(name: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { SetAttributeValue(name?.getPointer(this), value0?.getPointer(this)) }
    fun SetAttributeValue_28(name: CPointer<*>?, type: Int, value0: CPointer<*>?, valueSizeInBytes: UInt): Int = checkHresult(abiID2D1SvgElement_28(ptr, name, type, value0, valueSizeInBytes))
    fun SetAttributeValue_28(name: CValuesRef<*>?, type: Int, value0: CValuesRef<*>?, valueSizeInBytes: UInt): Int = memScoped { SetAttributeValue_28(name?.getPointer(this), type, value0?.getPointer(this), valueSizeInBytes) }
    fun SetAttributeValue_29(name: CPointer<*>?, type: Int, value0: CPointer<*>?): Int = checkHresult(abiID2D1SvgElement_29(ptr, name, type, value0))
    fun SetAttributeValue_29(name: CValuesRef<*>?, type: Int, value0: CValuesRef<*>?): Int = memScoped { SetAttributeValue_29(name?.getPointer(this), type, value0?.getPointer(this)) }
    fun GetAttributeValue(name: CPointer<*>?, riid: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiID2D1SvgElement_30(ptr, name, riid, value0))
    fun GetAttributeValue(name: CValuesRef<*>?, riid: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { GetAttributeValue(name?.getPointer(this), riid?.getPointer(this), value0?.getPointer(this)) }
    fun GetAttributeValue_31(name: CPointer<*>?, type: Int, value0: CPointer<*>?, valueSizeInBytes: UInt): Int = checkHresult(abiID2D1SvgElement_31(ptr, name, type, value0, valueSizeInBytes))
    fun GetAttributeValue_31(name: CValuesRef<*>?, type: Int, value0: CValuesRef<*>?, valueSizeInBytes: UInt): Int = memScoped { GetAttributeValue_31(name?.getPointer(this), type, value0?.getPointer(this), valueSizeInBytes) }
    fun GetAttributeValue_32(name: CPointer<*>?, type: Int, value0: CPointer<*>?, valueCount: UInt): Int = checkHresult(abiID2D1SvgElement_32(ptr, name, type, value0, valueCount))
    fun GetAttributeValue_32(name: CValuesRef<*>?, type: Int, value0: CValuesRef<*>?, valueCount: UInt): Int = memScoped { GetAttributeValue_32(name?.getPointer(this), type, value0?.getPointer(this), valueCount) }
    fun GetAttributeValueLength(name: CPointer<*>?, type: Int, valueLength: CPointer<*>?): Int = checkHresult(abiID2D1SvgElement_33(ptr, name, type, valueLength))
    fun GetAttributeValueLength(name: CValuesRef<*>?, type: Int, valueLength: CValuesRef<*>?): Int = memScoped { GetAttributeValueLength(name?.getPointer(this), type, valueLength?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7b67a6u, 0x183eu, 0x49c1u, 0xa8230ebe40b0db29uL)
    }
}

interface ID2D1SvgElementImpl : ID2D1ResourceImpl {
    fun GetTagName(name: COpaquePointer?, nameCount: UInt): Int
    fun IsTextContent(): Int
    fun HasChildren(): Int
    fun GetPreviousChild(referenceChild: COpaquePointer?, previousChild: COpaquePointer?): Int
    fun GetNextChild(referenceChild: COpaquePointer?, nextChild: COpaquePointer?): Int
    fun InsertChildBefore(newChild: COpaquePointer?, referenceChild: COpaquePointer?): Int
    fun AppendChild(newChild: COpaquePointer?): Int
    fun ReplaceChild(newChild: COpaquePointer?, oldChild: COpaquePointer?): Int
    fun RemoveChild(oldChild: COpaquePointer?): Int
    fun CreateChild(tagName: COpaquePointer?, newChild: COpaquePointer?): Int
    fun IsAttributeSpecified(name: COpaquePointer?, inherited: COpaquePointer?): Int
    fun GetSpecifiedAttributeName(index: UInt, name: COpaquePointer?, nameCount: UInt, inherited: COpaquePointer?): Int
    fun GetSpecifiedAttributeNameLength(index: UInt, nameLength: COpaquePointer?, inherited: COpaquePointer?): Int
    fun RemoveAttribute(name: COpaquePointer?): Int
    fun SetTextValue(name: COpaquePointer?, nameCount: UInt): Int
    fun GetTextValue(name: COpaquePointer?, nameCount: UInt): Int
    fun SetAttributeValue(name: COpaquePointer?, value0: COpaquePointer?): Int
    fun SetAttributeValue_28(name: COpaquePointer?, type: Int, value0: COpaquePointer?, valueSizeInBytes: UInt): Int
    fun SetAttributeValue_29(name: COpaquePointer?, type: Int, value0: COpaquePointer?): Int
    fun GetAttributeValue(name: COpaquePointer?, riid: COpaquePointer?, value0: COpaquePointer?): Int
    fun GetAttributeValue_31(name: COpaquePointer?, type: Int, value0: COpaquePointer?, valueSizeInBytes: UInt): Int
    fun GetAttributeValue_32(name: COpaquePointer?, type: Int, value0: COpaquePointer?, valueCount: UInt): Int
    fun GetAttributeValueLength(name: COpaquePointer?, type: Int, valueLength: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7b67a6u, 0x183eu, 0x49c1u, 0xa8230ebe40b0db29uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xac7b67a6u, 0x183eu, 0x49c1u, 0xa8230ebe40b0db29uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ID2D1SvgElementImpl).GetTagName(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1SvgElementImpl).IsTextContent() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1SvgElementImpl).HasChildren() } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1SvgElementImpl).GetPreviousChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1SvgElementImpl).GetNextChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1SvgElementImpl).InsertChildBefore(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1SvgElementImpl).AppendChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1SvgElementImpl).ReplaceChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1SvgElementImpl).RemoveChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1SvgElementImpl).CreateChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1SvgElementImpl).IsAttributeSpecified(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ID2D1SvgElementImpl).GetSpecifiedAttributeName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1SvgElementImpl).GetSpecifiedAttributeNameLength(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1SvgElementImpl).RemoveAttribute(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ID2D1SvgElementImpl).SetTextValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ID2D1SvgElementImpl).GetTextValue(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1SvgElementImpl).SetAttributeValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ID2D1SvgElementImpl).SetAttributeValue_28(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ID2D1SvgElementImpl).SetAttributeValue_29(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ID2D1SvgElementImpl).GetAttributeValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ID2D1SvgElementImpl).GetAttributeValue_31(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ID2D1SvgElementImpl).GetAttributeValue_32(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ID2D1SvgElementImpl).GetAttributeValueLength(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiID2D1SvgGlyphStyle_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1SvgGlyphStyle_5(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 5).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1SvgGlyphStyle_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: CPointer<*>?, a3: UInt, a4: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Float, Long, Int, Float) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3.toInt(), a4)

private fun abiID2D1SvgGlyphStyle_7(self: COpaquePointer?): UInt = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID2D1SvgGlyphStyle_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Unit = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Unit>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

open class ID2D1SvgGlyphStyle(ptr: COpaquePointer) : ID2D1Resource(ptr) {
    fun SetFill(brush: CPointer<*>?): Int = checkHresult(abiID2D1SvgGlyphStyle_4(ptr, brush))
    fun SetFill(brush: CValuesRef<*>?): Int = memScoped { SetFill(brush?.getPointer(this)) }
    fun GetFill(brush: CPointer<*>?): Unit = abiID2D1SvgGlyphStyle_5(ptr, brush)
    fun GetFill(brush: CValuesRef<*>?): Unit = memScoped { GetFill(brush?.getPointer(this)) }
    fun SetStroke(brush: CPointer<*>?, strokeWidth: Float, dashes: CPointer<*>?, dashesCount: UInt, dashOffset: Float): Int = checkHresult(abiID2D1SvgGlyphStyle_6(ptr, brush, strokeWidth, dashes, dashesCount, dashOffset))
    fun SetStroke(brush: CValuesRef<*>?, strokeWidth: Float, dashes: CValuesRef<*>?, dashesCount: UInt, dashOffset: Float): Int = memScoped { SetStroke(brush?.getPointer(this), strokeWidth, dashes?.getPointer(this), dashesCount, dashOffset) }
    fun GetStrokeDashesCount(): UInt = abiID2D1SvgGlyphStyle_7(ptr)
    fun GetStroke(brush: CPointer<*>?, strokeWidth: CPointer<*>?, dashes: CPointer<*>?, dashesCount: UInt, dashOffset: CPointer<*>?): Unit = abiID2D1SvgGlyphStyle_8(ptr, brush, strokeWidth, dashes, dashesCount, dashOffset)
    fun GetStroke(brush: CValuesRef<*>?, strokeWidth: CValuesRef<*>?, dashes: CValuesRef<*>?, dashesCount: UInt, dashOffset: CValuesRef<*>?): Unit = memScoped { GetStroke(brush?.getPointer(this), strokeWidth?.getPointer(this), dashes?.getPointer(this), dashesCount, dashOffset?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf671749u, 0xd241u, 0x4db8u, 0x8e41dcc2e5c1a438uL)
    }
}

interface ID2D1SvgGlyphStyleImpl : ID2D1ResourceImpl {
    fun SetFill(brush: COpaquePointer?): Int
    fun SetStroke(brush: COpaquePointer?, strokeWidth: Float, dashes: COpaquePointer?, dashesCount: UInt, dashOffset: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf671749u, 0xd241u, 0x4db8u, 0x8e41dcc2e5c1a438uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaf671749u, 0xd241u, 0x4db8u, 0x8e41dcc2e5c1a438uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1SvgGlyphStyleImpl).SetFill(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer?, a3: UInt, a4: Float -> implemented(self) { (it as ID2D1SvgGlyphStyleImpl).SetStroke(a0, a1, a2, a3, a4) } },
                null,
                null,
            ))
        }
    }
}

private fun abiID2D1SvgPaint_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiID2D1SvgPaint_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiID2D1SvgPaint_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1SvgPaint_9(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 9).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1SvgPaint_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1SvgPaint_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiID2D1SvgPaint_12(self: COpaquePointer?): UInt = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

open class ID2D1SvgPaint(ptr: COpaquePointer) : ID2D1SvgAttribute(ptr) {
    fun SetPaintType(paintType: Int): Int = checkHresult(abiID2D1SvgPaint_6(ptr, paintType))
    fun GetPaintType(): Int = abiID2D1SvgPaint_7(ptr)
    fun SetColor(color: CPointer<*>?): Int = checkHresult(abiID2D1SvgPaint_8(ptr, color))
    fun SetColor(color: CValuesRef<*>?): Int = memScoped { SetColor(color?.getPointer(this)) }
    fun GetColor(color: CPointer<*>?): Unit = abiID2D1SvgPaint_9(ptr, color)
    fun GetColor(color: CValuesRef<*>?): Unit = memScoped { GetColor(color?.getPointer(this)) }
    fun SetId(id: CPointer<*>?): Int = checkHresult(abiID2D1SvgPaint_10(ptr, id))
    fun SetId(id: CValuesRef<*>?): Int = memScoped { SetId(id?.getPointer(this)) }
    fun GetId(id: CPointer<*>?, idCount: UInt): Int = checkHresult(abiID2D1SvgPaint_11(ptr, id, idCount))
    fun GetId(id: CValuesRef<*>?, idCount: UInt): Int = memScoped { GetId(id?.getPointer(this), idCount) }
    fun GetIdLength(): UInt = abiID2D1SvgPaint_12(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd59bab0au, 0x68a2u, 0x455bu, 0xa5dc9eb2854e2490uL)
    }
}

interface ID2D1SvgPaintImpl : ID2D1SvgAttributeImpl {
    fun SetPaintType(paintType: Int): Int
    fun GetPaintType(): Int
    fun SetColor(color: COpaquePointer?): Int
    fun SetId(id: COpaquePointer?): Int
    fun GetId(id: COpaquePointer?, idCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd59bab0au, 0x68a2u, 0x455bu, 0xa5dc9eb2854e2490uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd59bab0au, 0x68a2u, 0x455bu, 0xa5dc9eb2854e2490uL), guidOf(0xc9cdb0ddu, 0xf8c9u, 0x4e70u, 0xb7c2301c80292c5euL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1SvgPaintImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ID2D1SvgPaintImpl).SetPaintType(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1SvgPaintImpl).GetPaintType() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1SvgPaintImpl).SetColor(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1SvgPaintImpl).SetId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ID2D1SvgPaintImpl).GetId(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiID2D1SvgPathData_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiID2D1SvgPathData_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID2D1SvgPathData_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID2D1SvgPathData_9(self: COpaquePointer?): UInt = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID2D1SvgPathData_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiID2D1SvgPathData_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID2D1SvgPathData_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID2D1SvgPathData_13(self: COpaquePointer?): UInt = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID2D1SvgPathData_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ID2D1SvgPathData(ptr: COpaquePointer) : ID2D1SvgAttribute(ptr) {
    fun RemoveSegmentDataAtEnd(dataCount: UInt): Int = checkHresult(abiID2D1SvgPathData_6(ptr, dataCount))
    fun UpdateSegmentData(data: CPointer<*>?, dataCount: UInt, startIndex: UInt): Int = checkHresult(abiID2D1SvgPathData_7(ptr, data, dataCount, startIndex))
    fun UpdateSegmentData(data: CValuesRef<*>?, dataCount: UInt, startIndex: UInt): Int = memScoped { UpdateSegmentData(data?.getPointer(this), dataCount, startIndex) }
    fun GetSegmentData(data: CPointer<*>?, dataCount: UInt, startIndex: UInt): Int = checkHresult(abiID2D1SvgPathData_8(ptr, data, dataCount, startIndex))
    fun GetSegmentData(data: CValuesRef<*>?, dataCount: UInt, startIndex: UInt): Int = memScoped { GetSegmentData(data?.getPointer(this), dataCount, startIndex) }
    fun GetSegmentDataCount(): UInt = abiID2D1SvgPathData_9(ptr)
    fun RemoveCommandsAtEnd(commandsCount: UInt): Int = checkHresult(abiID2D1SvgPathData_10(ptr, commandsCount))
    fun UpdateCommands(commands: CPointer<*>?, commandsCount: UInt, startIndex: UInt): Int = checkHresult(abiID2D1SvgPathData_11(ptr, commands, commandsCount, startIndex))
    fun UpdateCommands(commands: CValuesRef<*>?, commandsCount: UInt, startIndex: UInt): Int = memScoped { UpdateCommands(commands?.getPointer(this), commandsCount, startIndex) }
    fun GetCommands(commands: CPointer<*>?, commandsCount: UInt, startIndex: UInt): Int = checkHresult(abiID2D1SvgPathData_12(ptr, commands, commandsCount, startIndex))
    fun GetCommands(commands: CValuesRef<*>?, commandsCount: UInt, startIndex: UInt): Int = memScoped { GetCommands(commands?.getPointer(this), commandsCount, startIndex) }
    fun GetCommandsCount(): UInt = abiID2D1SvgPathData_13(ptr)
    fun CreatePathGeometry(fillMode: Int, pathGeometry: CPointer<*>?): Int = checkHresult(abiID2D1SvgPathData_14(ptr, fillMode, pathGeometry))
    fun CreatePathGeometry(fillMode: Int, pathGeometry: CValuesRef<*>?): Int = memScoped { CreatePathGeometry(fillMode, pathGeometry?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc095e4f4u, 0xbb98u, 0x43d6u, 0x97454d1b84ec9888uL)
    }
}

interface ID2D1SvgPathDataImpl : ID2D1SvgAttributeImpl {
    fun RemoveSegmentDataAtEnd(dataCount: UInt): Int
    fun UpdateSegmentData(data: COpaquePointer?, dataCount: UInt, startIndex: UInt): Int
    fun GetSegmentData(data: COpaquePointer?, dataCount: UInt, startIndex: UInt): Int
    fun RemoveCommandsAtEnd(commandsCount: UInt): Int
    fun UpdateCommands(commands: COpaquePointer?, commandsCount: UInt, startIndex: UInt): Int
    fun GetCommands(commands: COpaquePointer?, commandsCount: UInt, startIndex: UInt): Int
    fun CreatePathGeometry(fillMode: Int, pathGeometry: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc095e4f4u, 0xbb98u, 0x43d6u, 0x97454d1b84ec9888uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc095e4f4u, 0xbb98u, 0x43d6u, 0x97454d1b84ec9888uL), guidOf(0xc9cdb0ddu, 0xf8c9u, 0x4e70u, 0xb7c2301c80292c5euL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1SvgPathDataImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ID2D1SvgPathDataImpl).RemoveSegmentDataAtEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID2D1SvgPathDataImpl).UpdateSegmentData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID2D1SvgPathDataImpl).GetSegmentData(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ID2D1SvgPathDataImpl).RemoveCommandsAtEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID2D1SvgPathDataImpl).UpdateCommands(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID2D1SvgPathDataImpl).GetCommands(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ID2D1SvgPathDataImpl).CreatePathGeometry(a0, a1) } },
            ))
        }
    }
}

private fun abiID2D1SvgPointCollection_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiID2D1SvgPointCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID2D1SvgPointCollection_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID2D1SvgPointCollection_9(self: COpaquePointer?): UInt = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

open class ID2D1SvgPointCollection(ptr: COpaquePointer) : ID2D1SvgAttribute(ptr) {
    fun RemovePointsAtEnd(pointsCount: UInt): Int = checkHresult(abiID2D1SvgPointCollection_6(ptr, pointsCount))
    fun UpdatePoints(points: CPointer<*>?, pointsCount: UInt, startIndex: UInt): Int = checkHresult(abiID2D1SvgPointCollection_7(ptr, points, pointsCount, startIndex))
    fun UpdatePoints(points: CValuesRef<*>?, pointsCount: UInt, startIndex: UInt): Int = memScoped { UpdatePoints(points?.getPointer(this), pointsCount, startIndex) }
    fun GetPoints(points: CPointer<*>?, pointsCount: UInt, startIndex: UInt): Int = checkHresult(abiID2D1SvgPointCollection_8(ptr, points, pointsCount, startIndex))
    fun GetPoints(points: CValuesRef<*>?, pointsCount: UInt, startIndex: UInt): Int = memScoped { GetPoints(points?.getPointer(this), pointsCount, startIndex) }
    fun GetPointsCount(): UInt = abiID2D1SvgPointCollection_9(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9dbe4c0du, 0x3572u, 0x4dd9u, 0x98255530813bb712uL)
    }
}

interface ID2D1SvgPointCollectionImpl : ID2D1SvgAttributeImpl {
    fun RemovePointsAtEnd(pointsCount: UInt): Int
    fun UpdatePoints(points: COpaquePointer?, pointsCount: UInt, startIndex: UInt): Int
    fun GetPoints(points: COpaquePointer?, pointsCount: UInt, startIndex: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9dbe4c0du, 0x3572u, 0x4dd9u, 0x98255530813bb712uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9dbe4c0du, 0x3572u, 0x4dd9u, 0x98255530813bb712uL), guidOf(0xc9cdb0ddu, 0xf8c9u, 0x4e70u, 0xb7c2301c80292c5euL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1SvgPointCollectionImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ID2D1SvgPointCollectionImpl).RemovePointsAtEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID2D1SvgPointCollectionImpl).UpdatePoints(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID2D1SvgPointCollectionImpl).GetPoints(a0, a1, a2) } },
                null,
            ))
        }
    }
}

private fun abiID2D1SvgStrokeDashArray_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiID2D1SvgStrokeDashArray_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID2D1SvgStrokeDashArray_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID2D1SvgStrokeDashArray_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID2D1SvgStrokeDashArray_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiID2D1SvgStrokeDashArray_11(self: COpaquePointer?): UInt = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

open class ID2D1SvgStrokeDashArray(ptr: COpaquePointer) : ID2D1SvgAttribute(ptr) {
    fun RemoveDashesAtEnd(dashesCount: UInt): Int = checkHresult(abiID2D1SvgStrokeDashArray_6(ptr, dashesCount))
    fun UpdateDashes(dashes: CPointer<*>?, dashesCount: UInt, startIndex: UInt): Int = checkHresult(abiID2D1SvgStrokeDashArray_7(ptr, dashes, dashesCount, startIndex))
    fun UpdateDashes(dashes: CValuesRef<*>?, dashesCount: UInt, startIndex: UInt): Int = memScoped { UpdateDashes(dashes?.getPointer(this), dashesCount, startIndex) }
    fun UpdateDashes_8(dashes: CPointer<*>?, dashesCount: UInt, startIndex: UInt): Int = checkHresult(abiID2D1SvgStrokeDashArray_8(ptr, dashes, dashesCount, startIndex))
    fun UpdateDashes_8(dashes: CValuesRef<*>?, dashesCount: UInt, startIndex: UInt): Int = memScoped { UpdateDashes_8(dashes?.getPointer(this), dashesCount, startIndex) }
    fun GetDashes(dashes: CPointer<*>?, dashesCount: UInt, startIndex: UInt): Int = checkHresult(abiID2D1SvgStrokeDashArray_9(ptr, dashes, dashesCount, startIndex))
    fun GetDashes(dashes: CValuesRef<*>?, dashesCount: UInt, startIndex: UInt): Int = memScoped { GetDashes(dashes?.getPointer(this), dashesCount, startIndex) }
    fun GetDashes_10(dashes: CPointer<*>?, dashesCount: UInt, startIndex: UInt): Int = checkHresult(abiID2D1SvgStrokeDashArray_10(ptr, dashes, dashesCount, startIndex))
    fun GetDashes_10(dashes: CValuesRef<*>?, dashesCount: UInt, startIndex: UInt): Int = memScoped { GetDashes_10(dashes?.getPointer(this), dashesCount, startIndex) }
    fun GetDashesCount(): UInt = abiID2D1SvgStrokeDashArray_11(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1c0ca52u, 0x92a3u, 0x4f00u, 0xb4cef35691efd9d9uL)
    }
}

interface ID2D1SvgStrokeDashArrayImpl : ID2D1SvgAttributeImpl {
    fun RemoveDashesAtEnd(dashesCount: UInt): Int
    fun UpdateDashes(dashes: COpaquePointer?, dashesCount: UInt, startIndex: UInt): Int
    fun UpdateDashes_8(dashes: COpaquePointer?, dashesCount: UInt, startIndex: UInt): Int
    fun GetDashes(dashes: COpaquePointer?, dashesCount: UInt, startIndex: UInt): Int
    fun GetDashes_10(dashes: COpaquePointer?, dashesCount: UInt, startIndex: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1c0ca52u, 0x92a3u, 0x4f00u, 0xb4cef35691efd9d9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf1c0ca52u, 0x92a3u, 0x4f00u, 0xb4cef35691efd9d9uL), guidOf(0xc9cdb0ddu, 0xf8c9u, 0x4e70u, 0xb7c2301c80292c5euL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1SvgStrokeDashArrayImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ID2D1SvgStrokeDashArrayImpl).RemoveDashesAtEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID2D1SvgStrokeDashArrayImpl).UpdateDashes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID2D1SvgStrokeDashArrayImpl).UpdateDashes_8(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID2D1SvgStrokeDashArrayImpl).GetDashes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as ID2D1SvgStrokeDashArrayImpl).GetDashes_10(a0, a1, a2) } },
                null,
            ))
        }
    }
}

private fun abiID2D1TessellationSink_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Unit = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1.toInt())

private fun abiID2D1TessellationSink_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID2D1TessellationSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddTriangles(triangles: CPointer<*>?, trianglesCount: UInt): Unit = abiID2D1TessellationSink_3(ptr, triangles, trianglesCount)
    fun AddTriangles(triangles: CValuesRef<*>?, trianglesCount: UInt): Unit = memScoped { AddTriangles(triangles?.getPointer(this), trianglesCount) }
    fun Close(): Int = checkHresult(abiID2D1TessellationSink_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906c1u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1TessellationSinkImpl {
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906c1u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd906c1u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1TessellationSinkImpl).Close() } },
            ))
        }
    }
}

private fun abiID2D1Transform_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiID2D1Transform_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiID2D1Transform_6(self: COpaquePointer?, a0: UInt, a1: CValue<platform.windows.RECT>, a2: CPointer<*>?): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), byValue(a1.getPointer(this), sizeOf<platform.windows.RECT>()), address(a2)) }

open class ID2D1Transform(ptr: COpaquePointer) : ID2D1TransformNode(ptr) {
    fun MapOutputRectToInputRects(outputRect: CPointer<*>?, inputRects: CPointer<*>?, inputRectsCount: UInt): Int = checkHresult(abiID2D1Transform_4(ptr, outputRect, inputRects, inputRectsCount))
    fun MapOutputRectToInputRects(outputRect: CValuesRef<*>?, inputRects: CValuesRef<*>?, inputRectsCount: UInt): Int = memScoped { MapOutputRectToInputRects(outputRect?.getPointer(this), inputRects?.getPointer(this), inputRectsCount) }
    fun MapInputRectsToOutputRect(inputRects: CPointer<*>?, inputOpaqueSubRects: CPointer<*>?, inputRectCount: UInt, outputRect: CPointer<*>?, outputOpaqueSubRect: CPointer<*>?): Int = checkHresult(abiID2D1Transform_5(ptr, inputRects, inputOpaqueSubRects, inputRectCount, outputRect, outputOpaqueSubRect))
    fun MapInputRectsToOutputRect(inputRects: CValuesRef<*>?, inputOpaqueSubRects: CValuesRef<*>?, inputRectCount: UInt, outputRect: CValuesRef<*>?, outputOpaqueSubRect: CValuesRef<*>?): Int = memScoped { MapInputRectsToOutputRect(inputRects?.getPointer(this), inputOpaqueSubRects?.getPointer(this), inputRectCount, outputRect?.getPointer(this), outputOpaqueSubRect?.getPointer(this)) }
    fun MapInvalidRect(inputIndex: UInt, invalidInputRect: CValue<platform.windows.RECT>, invalidOutputRect: CPointer<*>?): Int = checkHresult(abiID2D1Transform_6(ptr, inputIndex, invalidInputRect, invalidOutputRect))
    fun MapInvalidRect(inputIndex: UInt, invalidInputRect: CValue<platform.windows.RECT>, invalidOutputRect: CValuesRef<*>?): Int = memScoped { MapInvalidRect(inputIndex, invalidInputRect, invalidOutputRect?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef1a287du, 0x342au, 0x4f76u, 0x8fdbda0d6ea9f92buL)
    }
}

interface ID2D1TransformImpl : ID2D1TransformNodeImpl {
    fun MapOutputRectToInputRects(outputRect: COpaquePointer?, inputRects: COpaquePointer?, inputRectsCount: UInt): Int
    fun MapInputRectsToOutputRect(inputRects: COpaquePointer?, inputOpaqueSubRects: COpaquePointer?, inputRectCount: UInt, outputRect: COpaquePointer?, outputOpaqueSubRect: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef1a287du, 0x342au, 0x4f76u, 0x8fdbda0d6ea9f92buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xef1a287du, 0x342au, 0x4f76u, 0x8fdbda0d6ea9f92buL), guidOf(0xb2efe1e7u, 0x729fu, 0x4102u, 0x949f505fa21bf666uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1TransformImpl).MapOutputRectToInputRects(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1TransformImpl).MapInputRectsToOutputRect(a0, a1, a2, a3, a4) } },
                null,
            ))
        }
    }
}

private fun abiID2D1TransformGraph_3(self: COpaquePointer?): UInt = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiID2D1TransformGraph_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1TransformGraph_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1TransformGraph_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1TransformGraph_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiID2D1TransformGraph_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiID2D1TransformGraph_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiID2D1TransformGraph_10(self: COpaquePointer?): Unit = method(self, 10).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiID2D1TransformGraph_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ID2D1TransformGraph(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInputCount(): UInt = abiID2D1TransformGraph_3(ptr)
    fun SetSingleTransformNode(node: CPointer<*>?): Int = checkHresult(abiID2D1TransformGraph_4(ptr, node))
    fun SetSingleTransformNode(node: CValuesRef<*>?): Int = memScoped { SetSingleTransformNode(node?.getPointer(this)) }
    fun AddNode(node: CPointer<*>?): Int = checkHresult(abiID2D1TransformGraph_5(ptr, node))
    fun AddNode(node: CValuesRef<*>?): Int = memScoped { AddNode(node?.getPointer(this)) }
    fun RemoveNode(node: CPointer<*>?): Int = checkHresult(abiID2D1TransformGraph_6(ptr, node))
    fun RemoveNode(node: CValuesRef<*>?): Int = memScoped { RemoveNode(node?.getPointer(this)) }
    fun SetOutputNode(node: CPointer<*>?): Int = checkHresult(abiID2D1TransformGraph_7(ptr, node))
    fun SetOutputNode(node: CValuesRef<*>?): Int = memScoped { SetOutputNode(node?.getPointer(this)) }
    fun ConnectNode(fromNode: CPointer<*>?, toNode: CPointer<*>?, toNodeInputIndex: UInt): Int = checkHresult(abiID2D1TransformGraph_8(ptr, fromNode, toNode, toNodeInputIndex))
    fun ConnectNode(fromNode: CValuesRef<*>?, toNode: CValuesRef<*>?, toNodeInputIndex: UInt): Int = memScoped { ConnectNode(fromNode?.getPointer(this), toNode?.getPointer(this), toNodeInputIndex) }
    fun ConnectToEffectInput(toEffectInputIndex: UInt, node: CPointer<*>?, toNodeInputIndex: UInt): Int = checkHresult(abiID2D1TransformGraph_9(ptr, toEffectInputIndex, node, toNodeInputIndex))
    fun ConnectToEffectInput(toEffectInputIndex: UInt, node: CValuesRef<*>?, toNodeInputIndex: UInt): Int = memScoped { ConnectToEffectInput(toEffectInputIndex, node?.getPointer(this), toNodeInputIndex) }
    fun Clear(): Unit = abiID2D1TransformGraph_10(ptr)
    fun SetPassthroughGraph(effectInputIndex: UInt): Int = checkHresult(abiID2D1TransformGraph_11(ptr, effectInputIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13d29038u, 0xc3e6u, 0x4034u, 0x908113b53a417992uL)
    }
}

interface ID2D1TransformGraphImpl {
    fun SetSingleTransformNode(node: COpaquePointer?): Int
    fun AddNode(node: COpaquePointer?): Int
    fun RemoveNode(node: COpaquePointer?): Int
    fun SetOutputNode(node: COpaquePointer?): Int
    fun ConnectNode(fromNode: COpaquePointer?, toNode: COpaquePointer?, toNodeInputIndex: UInt): Int
    fun ConnectToEffectInput(toEffectInputIndex: UInt, node: COpaquePointer?, toNodeInputIndex: UInt): Int
    fun SetPassthroughGraph(effectInputIndex: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x13d29038u, 0xc3e6u, 0x4034u, 0x908113b53a417992uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x13d29038u, 0xc3e6u, 0x4034u, 0x908113b53a417992uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1TransformGraphImpl).SetSingleTransformNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1TransformGraphImpl).AddNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1TransformGraphImpl).RemoveNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ID2D1TransformGraphImpl).SetOutputNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1TransformGraphImpl).ConnectNode(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ID2D1TransformGraphImpl).ConnectToEffectInput(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ID2D1TransformGraphImpl).SetPassthroughGraph(a0) } },
            ))
        }
    }
}

private fun abiID2D1TransformNode_3(self: COpaquePointer?): UInt = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

open class ID2D1TransformNode(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInputCount(): UInt = abiID2D1TransformNode_3(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2efe1e7u, 0x729fu, 0x4102u, 0x949f505fa21bf666uL)
    }
}

interface ID2D1TransformNodeImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2efe1e7u, 0x729fu, 0x4102u, 0x949f505fa21bf666uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb2efe1e7u, 0x729fu, 0x4102u, 0x949f505fa21bf666uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiID2D1TransformedGeometry_17(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 17).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1TransformedGeometry_18(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 18).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1TransformedGeometry(ptr: COpaquePointer) : ID2D1Geometry(ptr) {
    fun GetSourceGeometry(sourceGeometry: CPointer<*>?): Unit = abiID2D1TransformedGeometry_17(ptr, sourceGeometry)
    fun GetSourceGeometry(sourceGeometry: CValuesRef<*>?): Unit = memScoped { GetSourceGeometry(sourceGeometry?.getPointer(this)) }
    fun GetTransform(transform: CPointer<*>?): Unit = abiID2D1TransformedGeometry_18(ptr, transform)
    fun GetTransform(transform: CValuesRef<*>?): Unit = memScoped { GetTransform(transform?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906bbu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)
    }
}

interface ID2D1TransformedGeometryImpl : ID2D1GeometryImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd906bbu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cd906bbu, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd906a1u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ID2D1TransformedGeometryImpl).GetBounds(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1TransformedGeometryImpl).GetWidenedBounds(a0, a1, a2, a3, a4) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1TransformedGeometryImpl).CompareWithGeometry(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as ID2D1TransformedGeometryImpl).Simplify(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1TransformedGeometryImpl).Tessellate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1TransformedGeometryImpl).CombineWithGeometry(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1TransformedGeometryImpl).Outline(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1TransformedGeometryImpl).ComputeArea(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as ID2D1TransformedGeometryImpl).ComputeLength(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: Float, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ID2D1TransformedGeometryImpl).ComputePointAtLength(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: COpaquePointer?, a3: Float, a4: COpaquePointer? -> implemented(self) { (it as ID2D1TransformedGeometryImpl).Widen(a0, a1, a2, a3, a4) } },
                null,
                null,
            ))
        }
    }
}

private fun abiID2D1TransformedImageSource_4(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 4).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiID2D1TransformedImageSource_5(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 5).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class ID2D1TransformedImageSource(ptr: COpaquePointer) : ID2D1Image(ptr) {
    fun GetSource(imageSource: CPointer<*>?): Unit = abiID2D1TransformedImageSource_4(ptr, imageSource)
    fun GetSource(imageSource: CValuesRef<*>?): Unit = memScoped { GetSource(imageSource?.getPointer(this)) }
    fun GetProperties(properties: CPointer<*>?): Unit = abiID2D1TransformedImageSource_5(ptr, properties)
    fun GetProperties(properties: CValuesRef<*>?): Unit = memScoped { GetProperties(properties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f1f79e5u, 0x2796u, 0x416cu, 0x8f55700f911445e5uL)
    }
}

interface ID2D1TransformedImageSourceImpl : ID2D1ImageImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f1f79e5u, 0x2796u, 0x416cu, 0x8f55700f911445e5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7f1f79e5u, 0x2796u, 0x416cu, 0x8f55700f911445e5uL), guidOf(0x65019f75u, 0x8da2u, 0x497cu, 0xb32cdfa34e48ede6uL), guidOf(0x2cd90691u, 0x12e2u, 0x11dcu, 0x9fed001143a055f9uL)), listOf(
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiID2D1VertexBuffer_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiID2D1VertexBuffer_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ID2D1VertexBuffer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Map(data: CPointer<*>?, bufferSize: UInt): Int = checkHresult(abiID2D1VertexBuffer_3(ptr, data, bufferSize))
    fun Map(data: CValuesRef<*>?, bufferSize: UInt): Int = memScoped { Map(data?.getPointer(this), bufferSize) }
    fun Unmap(): Int = checkHresult(abiID2D1VertexBuffer_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b8b1336u, 0xa5u, 0x4668u, 0x92b7ced5d8bf9b7buL)
    }
}

interface ID2D1VertexBufferImpl {
    fun Map(data: COpaquePointer?, bufferSize: UInt): Int
    fun Unmap(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b8b1336u, 0xa5u, 0x4668u, 0x92b7ced5d8bf9b7buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b8b1336u, 0xa5u, 0x4668u, 0x92b7ced5d8bf9b7buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ID2D1VertexBufferImpl).Map(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ID2D1VertexBufferImpl).Unmap() } },
            ))
        }
    }
}

