@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.gdiplus

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(629)

const val GDIP_EMFPLUS_RECORD_BASE: UInt = 0x4000u

const val GDIP_WMF_RECORD_BASE: UInt = 0x10000u

val ImageFormatUndefined: CValue<GUID> get() = guidOf(0xb96b3ca9u, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val ImageFormatMemoryBMP: CValue<GUID> get() = guidOf(0xb96b3caau, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val ImageFormatBMP: CValue<GUID> get() = guidOf(0xb96b3cabu, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val ImageFormatEMF: CValue<GUID> get() = guidOf(0xb96b3cacu, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val ImageFormatWMF: CValue<GUID> get() = guidOf(0xb96b3cadu, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val ImageFormatJPEG: CValue<GUID> get() = guidOf(0xb96b3caeu, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val ImageFormatPNG: CValue<GUID> get() = guidOf(0xb96b3cafu, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val ImageFormatGIF: CValue<GUID> get() = guidOf(0xb96b3cb0u, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val ImageFormatTIFF: CValue<GUID> get() = guidOf(0xb96b3cb1u, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val ImageFormatEXIF: CValue<GUID> get() = guidOf(0xb96b3cb2u, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val ImageFormatIcon: CValue<GUID> get() = guidOf(0xb96b3cb5u, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val ImageFormatHEIF: CValue<GUID> get() = guidOf(0xb96b3cb6u, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val ImageFormatWEBP: CValue<GUID> get() = guidOf(0xb96b3cb7u, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val FrameDimensionTime: CValue<GUID> get() = guidOf(0x6aedbd6du, 0x3fb5u, 0x418au, 0x83a67f45229dc872uL)

val FrameDimensionResolution: CValue<GUID> get() = guidOf(0x84236f7bu, 0x3bd3u, 0x428fu, 0x8dab4ea1439ca315uL)

val FrameDimensionPage: CValue<GUID> get() = guidOf(0x7462dc86u, 0x6180u, 0x4c7eu, 0x8e3fee7333a7a483uL)

val FormatIDImageInformation: CValue<GUID> get() = guidOf(0xe5836cbeu, 0x5eefu, 0x4f1du, 0xacdeae4c43b608ceuL)

val FormatIDJpegAppHeaders: CValue<GUID> get() = guidOf(0x1c4afdcdu, 0x6177u, 0x43cfu, 0xabc75f51af39ee85uL)

val EncoderCompression: CValue<GUID> get() = guidOf(0xe09d739du, 0xccd4u, 0x44eeu, 0x8eba3fbf8be4fc58uL)

val EncoderColorDepth: CValue<GUID> get() = guidOf(0x66087055u, 0xad66u, 0x4c7cu, 0x9a1838a2310b8337uL)

val EncoderScanMethod: CValue<GUID> get() = guidOf(0x3a4e2661u, 0x3109u, 0x4e56u, 0x853642c156e7dcfauL)

val EncoderVersion: CValue<GUID> get() = guidOf(0x24d18c76u, 0x814au, 0x41a4u, 0xbf531c219cccf797uL)

val EncoderRenderMethod: CValue<GUID> get() = guidOf(0x6d42c53au, 0x229au, 0x4825u, 0x8bb75c99e2b9a8b8uL)

val EncoderQuality: CValue<GUID> get() = guidOf(0x1d5be4b5u, 0xfa4au, 0x452du, 0x9cdd5db35105e7ebuL)

val EncoderTransformation: CValue<GUID> get() = guidOf(0x8d0eb2d1u, 0xa58eu, 0x4ea8u, 0xaa14108074b7b6f9uL)

val EncoderLuminanceTable: CValue<GUID> get() = guidOf(0xedb33bceu, 0x266u, 0x4a77u, 0xb90427216099e717uL)

val EncoderChrominanceTable: CValue<GUID> get() = guidOf(0xf2e455dcu, 0x9b3u, 0x4316u, 0x8260676ada32481cuL)

val EncoderSaveFlag: CValue<GUID> get() = guidOf(0x292266fcu, 0xac40u, 0x47bfu, 0x8cfca85b89a655deuL)

val EncoderColorSpace: CValue<GUID> get() = guidOf(0xae7a62a0u, 0xee2cu, 0x49d8u, 0x9d071ba8a927596euL)

val EncoderImageItems: CValue<GUID> get() = guidOf(0x63875e13u, 0x1f1du, 0x45abu, 0x9195a29b6066a650uL)

val EncoderSaveAsCMYK: CValue<GUID> get() = guidOf(0xa219bbc9u, 0xa9du, 0x4005u, 0xa3ee3a421b8bb06cuL)

val CodecIImageBytes: CValue<GUID> get() = guidOf(0x25d1823u, 0x6c7du, 0x447bu, 0xbbdba3cbc3dfa2fcuL)

const val PropertyTagTypeByte: UInt = 0x1u

const val PropertyTagTypeASCII: UInt = 0x2u

const val PropertyTagTypeShort: UInt = 0x3u

const val PropertyTagTypeLong: UInt = 0x4u

const val PropertyTagTypeRational: UInt = 0x5u

const val PropertyTagTypeUndefined: UInt = 0x7u

const val PropertyTagTypeSLONG: UInt = 0x9u

const val PropertyTagTypeSRational: UInt = 0xau

const val PropertyTagExifIFD: UInt = 0x8769u

const val PropertyTagGpsIFD: UInt = 0x8825u

const val PropertyTagNewSubfileType: UInt = 0xfeu

const val PropertyTagSubfileType: UInt = 0xffu

const val PropertyTagImageWidth: UInt = 0x100u

const val PropertyTagImageHeight: UInt = 0x101u

const val PropertyTagBitsPerSample: UInt = 0x102u

const val PropertyTagCompression: UInt = 0x103u

const val PropertyTagPhotometricInterp: UInt = 0x106u

const val PropertyTagThreshHolding: UInt = 0x107u

const val PropertyTagCellWidth: UInt = 0x108u

const val PropertyTagCellHeight: UInt = 0x109u

const val PropertyTagFillOrder: UInt = 0x10au

const val PropertyTagDocumentName: UInt = 0x10du

const val PropertyTagImageDescription: UInt = 0x10eu

const val PropertyTagEquipMake: UInt = 0x10fu

const val PropertyTagEquipModel: UInt = 0x110u

const val PropertyTagStripOffsets: UInt = 0x111u

const val PropertyTagOrientation: UInt = 0x112u

const val PropertyTagSamplesPerPixel: UInt = 0x115u

const val PropertyTagRowsPerStrip: UInt = 0x116u

const val PropertyTagStripBytesCount: UInt = 0x117u

const val PropertyTagMinSampleValue: UInt = 0x118u

const val PropertyTagMaxSampleValue: UInt = 0x119u

const val PropertyTagXResolution: UInt = 0x11au

const val PropertyTagYResolution: UInt = 0x11bu

const val PropertyTagPlanarConfig: UInt = 0x11cu

const val PropertyTagPageName: UInt = 0x11du

const val PropertyTagXPosition: UInt = 0x11eu

const val PropertyTagYPosition: UInt = 0x11fu

const val PropertyTagFreeOffset: UInt = 0x120u

const val PropertyTagFreeByteCounts: UInt = 0x121u

const val PropertyTagGrayResponseUnit: UInt = 0x122u

const val PropertyTagGrayResponseCurve: UInt = 0x123u

const val PropertyTagT4Option: UInt = 0x124u

const val PropertyTagT6Option: UInt = 0x125u

const val PropertyTagResolutionUnit: UInt = 0x128u

const val PropertyTagPageNumber: UInt = 0x129u

const val PropertyTagTransferFuncition: UInt = 0x12du

const val PropertyTagSoftwareUsed: UInt = 0x131u

const val PropertyTagDateTime: UInt = 0x132u

const val PropertyTagArtist: UInt = 0x13bu

const val PropertyTagHostComputer: UInt = 0x13cu

const val PropertyTagPredictor: UInt = 0x13du

const val PropertyTagWhitePoint: UInt = 0x13eu

const val PropertyTagPrimaryChromaticities: UInt = 0x13fu

const val PropertyTagColorMap: UInt = 0x140u

const val PropertyTagHalftoneHints: UInt = 0x141u

const val PropertyTagTileWidth: UInt = 0x142u

const val PropertyTagTileLength: UInt = 0x143u

const val PropertyTagTileOffset: UInt = 0x144u

const val PropertyTagTileByteCounts: UInt = 0x145u

const val PropertyTagInkSet: UInt = 0x14cu

const val PropertyTagInkNames: UInt = 0x14du

const val PropertyTagNumberOfInks: UInt = 0x14eu

const val PropertyTagDotRange: UInt = 0x150u

const val PropertyTagTargetPrinter: UInt = 0x151u

const val PropertyTagExtraSamples: UInt = 0x152u

const val PropertyTagSampleFormat: UInt = 0x153u

const val PropertyTagSMinSampleValue: UInt = 0x154u

const val PropertyTagSMaxSampleValue: UInt = 0x155u

const val PropertyTagTransferRange: UInt = 0x156u

const val PropertyTagJPEGProc: UInt = 0x200u

const val PropertyTagJPEGInterFormat: UInt = 0x201u

const val PropertyTagJPEGInterLength: UInt = 0x202u

const val PropertyTagJPEGRestartInterval: UInt = 0x203u

const val PropertyTagJPEGLosslessPredictors: UInt = 0x205u

const val PropertyTagJPEGPointTransforms: UInt = 0x206u

const val PropertyTagJPEGQTables: UInt = 0x207u

const val PropertyTagJPEGDCTables: UInt = 0x208u

const val PropertyTagJPEGACTables: UInt = 0x209u

const val PropertyTagYCbCrCoefficients: UInt = 0x211u

const val PropertyTagYCbCrSubsampling: UInt = 0x212u

const val PropertyTagYCbCrPositioning: UInt = 0x213u

const val PropertyTagREFBlackWhite: UInt = 0x214u

const val PropertyTagICCProfile: UInt = 0x8773u

const val PropertyTagGamma: UInt = 0x301u

const val PropertyTagICCProfileDescriptor: UInt = 0x302u

const val PropertyTagSRGBRenderingIntent: UInt = 0x303u

const val PropertyTagImageTitle: UInt = 0x320u

const val PropertyTagCopyright: UInt = 0x8298u

const val PropertyTagResolutionXUnit: UInt = 0x5001u

const val PropertyTagResolutionYUnit: UInt = 0x5002u

const val PropertyTagResolutionXLengthUnit: UInt = 0x5003u

const val PropertyTagResolutionYLengthUnit: UInt = 0x5004u

const val PropertyTagPrintFlags: UInt = 0x5005u

const val PropertyTagPrintFlagsVersion: UInt = 0x5006u

const val PropertyTagPrintFlagsCrop: UInt = 0x5007u

const val PropertyTagPrintFlagsBleedWidth: UInt = 0x5008u

const val PropertyTagPrintFlagsBleedWidthScale: UInt = 0x5009u

const val PropertyTagHalftoneLPI: UInt = 0x500au

const val PropertyTagHalftoneLPIUnit: UInt = 0x500bu

const val PropertyTagHalftoneDegree: UInt = 0x500cu

const val PropertyTagHalftoneShape: UInt = 0x500du

const val PropertyTagHalftoneMisc: UInt = 0x500eu

const val PropertyTagHalftoneScreen: UInt = 0x500fu

const val PropertyTagJPEGQuality: UInt = 0x5010u

const val PropertyTagGridSize: UInt = 0x5011u

const val PropertyTagThumbnailFormat: UInt = 0x5012u

const val PropertyTagThumbnailWidth: UInt = 0x5013u

const val PropertyTagThumbnailHeight: UInt = 0x5014u

const val PropertyTagThumbnailColorDepth: UInt = 0x5015u

const val PropertyTagThumbnailPlanes: UInt = 0x5016u

const val PropertyTagThumbnailRawBytes: UInt = 0x5017u

const val PropertyTagThumbnailSize: UInt = 0x5018u

const val PropertyTagThumbnailCompressedSize: UInt = 0x5019u

const val PropertyTagColorTransferFunction: UInt = 0x501au

const val PropertyTagThumbnailData: UInt = 0x501bu

const val PropertyTagThumbnailImageWidth: UInt = 0x5020u

const val PropertyTagThumbnailImageHeight: UInt = 0x5021u

const val PropertyTagThumbnailBitsPerSample: UInt = 0x5022u

const val PropertyTagThumbnailCompression: UInt = 0x5023u

const val PropertyTagThumbnailPhotometricInterp: UInt = 0x5024u

const val PropertyTagThumbnailImageDescription: UInt = 0x5025u

const val PropertyTagThumbnailEquipMake: UInt = 0x5026u

const val PropertyTagThumbnailEquipModel: UInt = 0x5027u

const val PropertyTagThumbnailStripOffsets: UInt = 0x5028u

const val PropertyTagThumbnailOrientation: UInt = 0x5029u

const val PropertyTagThumbnailSamplesPerPixel: UInt = 0x502au

const val PropertyTagThumbnailRowsPerStrip: UInt = 0x502bu

const val PropertyTagThumbnailStripBytesCount: UInt = 0x502cu

const val PropertyTagThumbnailResolutionX: UInt = 0x502du

const val PropertyTagThumbnailResolutionY: UInt = 0x502eu

const val PropertyTagThumbnailPlanarConfig: UInt = 0x502fu

const val PropertyTagThumbnailResolutionUnit: UInt = 0x5030u

const val PropertyTagThumbnailTransferFunction: UInt = 0x5031u

const val PropertyTagThumbnailSoftwareUsed: UInt = 0x5032u

const val PropertyTagThumbnailDateTime: UInt = 0x5033u

const val PropertyTagThumbnailArtist: UInt = 0x5034u

const val PropertyTagThumbnailWhitePoint: UInt = 0x5035u

const val PropertyTagThumbnailPrimaryChromaticities: UInt = 0x5036u

const val PropertyTagThumbnailYCbCrCoefficients: UInt = 0x5037u

const val PropertyTagThumbnailYCbCrSubsampling: UInt = 0x5038u

const val PropertyTagThumbnailYCbCrPositioning: UInt = 0x5039u

const val PropertyTagThumbnailRefBlackWhite: UInt = 0x503au

const val PropertyTagThumbnailCopyRight: UInt = 0x503bu

const val PropertyTagLuminanceTable: UInt = 0x5090u

const val PropertyTagChrominanceTable: UInt = 0x5091u

const val PropertyTagFrameDelay: UInt = 0x5100u

const val PropertyTagLoopCount: UInt = 0x5101u

const val PropertyTagGlobalPalette: UInt = 0x5102u

const val PropertyTagIndexBackground: UInt = 0x5103u

const val PropertyTagIndexTransparent: UInt = 0x5104u

const val PropertyTagPixelUnit: UInt = 0x5110u

const val PropertyTagPixelPerUnitX: UInt = 0x5111u

const val PropertyTagPixelPerUnitY: UInt = 0x5112u

const val PropertyTagPaletteHistogram: UInt = 0x5113u

const val PropertyTagExifExposureTime: UInt = 0x829au

const val PropertyTagExifFNumber: UInt = 0x829du

const val PropertyTagExifExposureProg: UInt = 0x8822u

const val PropertyTagExifSpectralSense: UInt = 0x8824u

const val PropertyTagExifISOSpeed: UInt = 0x8827u

const val PropertyTagExifOECF: UInt = 0x8828u

const val PropertyTagExifVer: UInt = 0x9000u

const val PropertyTagExifDTOrig: UInt = 0x9003u

const val PropertyTagExifDTDigitized: UInt = 0x9004u

const val PropertyTagExifCompConfig: UInt = 0x9101u

const val PropertyTagExifCompBPP: UInt = 0x9102u

const val PropertyTagExifShutterSpeed: UInt = 0x9201u

const val PropertyTagExifAperture: UInt = 0x9202u

const val PropertyTagExifBrightness: UInt = 0x9203u

const val PropertyTagExifExposureBias: UInt = 0x9204u

const val PropertyTagExifMaxAperture: UInt = 0x9205u

const val PropertyTagExifSubjectDist: UInt = 0x9206u

const val PropertyTagExifMeteringMode: UInt = 0x9207u

const val PropertyTagExifLightSource: UInt = 0x9208u

const val PropertyTagExifFlash: UInt = 0x9209u

const val PropertyTagExifFocalLength: UInt = 0x920au

const val PropertyTagExifSubjectArea: UInt = 0x9214u

const val PropertyTagExifMakerNote: UInt = 0x927cu

const val PropertyTagExifUserComment: UInt = 0x9286u

const val PropertyTagExifDTSubsec: UInt = 0x9290u

const val PropertyTagExifDTOrigSS: UInt = 0x9291u

const val PropertyTagExifDTDigSS: UInt = 0x9292u

const val PropertyTagExifFPXVer: UInt = 0xa000u

const val PropertyTagExifColorSpace: UInt = 0xa001u

const val PropertyTagExifPixXDim: UInt = 0xa002u

const val PropertyTagExifPixYDim: UInt = 0xa003u

const val PropertyTagExifRelatedWav: UInt = 0xa004u

const val PropertyTagExifInterop: UInt = 0xa005u

const val PropertyTagExifFlashEnergy: UInt = 0xa20bu

const val PropertyTagExifSpatialFR: UInt = 0xa20cu

const val PropertyTagExifFocalXRes: UInt = 0xa20eu

const val PropertyTagExifFocalYRes: UInt = 0xa20fu

const val PropertyTagExifFocalResUnit: UInt = 0xa210u

const val PropertyTagExifSubjectLoc: UInt = 0xa214u

const val PropertyTagExifExposureIndex: UInt = 0xa215u

const val PropertyTagExifSensingMethod: UInt = 0xa217u

const val PropertyTagExifFileSource: UInt = 0xa300u

const val PropertyTagExifSceneType: UInt = 0xa301u

const val PropertyTagExifCfaPattern: UInt = 0xa302u

const val PropertyTagExifCustomRendered: UInt = 0xa401u

const val PropertyTagExifExposureMode: UInt = 0xa402u

const val PropertyTagExifWhiteBalance: UInt = 0xa403u

const val PropertyTagExifDigitalZoomRatio: UInt = 0xa404u

const val PropertyTagExifFocalLengthIn35mmFilm: UInt = 0xa405u

const val PropertyTagExifSceneCaptureType: UInt = 0xa406u

const val PropertyTagExifGainControl: UInt = 0xa407u

const val PropertyTagExifContrast: UInt = 0xa408u

const val PropertyTagExifSaturation: UInt = 0xa409u

const val PropertyTagExifSharpness: UInt = 0xa40au

const val PropertyTagExifDeviceSettingDesc: UInt = 0xa40bu

const val PropertyTagExifSubjectDistanceRange: UInt = 0xa40cu

const val PropertyTagExifUniqueImageID: UInt = 0xa420u

const val PropertyTagGpsVer: UInt = 0x0u

const val PropertyTagGpsLatitudeRef: UInt = 0x1u

const val PropertyTagGpsLatitude: UInt = 0x2u

const val PropertyTagGpsLongitudeRef: UInt = 0x3u

const val PropertyTagGpsLongitude: UInt = 0x4u

const val PropertyTagGpsAltitudeRef: UInt = 0x5u

const val PropertyTagGpsAltitude: UInt = 0x6u

const val PropertyTagGpsGpsTime: UInt = 0x7u

const val PropertyTagGpsGpsSatellites: UInt = 0x8u

const val PropertyTagGpsGpsStatus: UInt = 0x9u

const val PropertyTagGpsGpsMeasureMode: UInt = 0xau

const val PropertyTagGpsGpsDop: UInt = 0xbu

const val PropertyTagGpsSpeedRef: UInt = 0xcu

const val PropertyTagGpsSpeed: UInt = 0xdu

const val PropertyTagGpsTrackRef: UInt = 0xeu

const val PropertyTagGpsTrack: UInt = 0xfu

const val PropertyTagGpsImgDirRef: UInt = 0x10u

const val PropertyTagGpsImgDir: UInt = 0x11u

const val PropertyTagGpsMapDatum: UInt = 0x12u

const val PropertyTagGpsDestLatRef: UInt = 0x13u

const val PropertyTagGpsDestLat: UInt = 0x14u

const val PropertyTagGpsDestLongRef: UInt = 0x15u

const val PropertyTagGpsDestLong: UInt = 0x16u

const val PropertyTagGpsDestBearRef: UInt = 0x17u

const val PropertyTagGpsDestBear: UInt = 0x18u

const val PropertyTagGpsDestDistRef: UInt = 0x19u

const val PropertyTagGpsDestDist: UInt = 0x1au

const val PropertyTagGpsProcessingMethod: UInt = 0x1bu

const val PropertyTagGpsAreaInformation: UInt = 0x1cu

const val PropertyTagGpsDate: UInt = 0x1du

const val PropertyTagGpsDifferential: UInt = 0x1eu

const val GDIP_EMFPLUSFLAGS_DISPLAY: UInt = 0x1u

const val ALPHA_SHIFT: UInt = 0x18u

const val RED_SHIFT: UInt = 0x10u

const val GREEN_SHIFT: UInt = 0x8u

const val BLUE_SHIFT: UInt = 0x0u

const val PixelFormatIndexed: UInt = 0x10000u

const val PixelFormatGDI: UInt = 0x20000u

const val PixelFormatAlpha: UInt = 0x40000u

const val PixelFormatPAlpha: UInt = 0x80000u

const val PixelFormatExtended: UInt = 0x100000u

const val PixelFormatCanonical: UInt = 0x200000u

const val PixelFormatUndefined: UInt = 0x0u

const val PixelFormatDontCare: UInt = 0x0u

const val PixelFormatMax: UInt = 0x10u

const val FlatnessDefault: Float = 0.25f

val BlurEffectGuid: CValue<GUID> get() = guidOf(0x633c80a4u, 0x1843u, 0x482bu, 0x9ef2be2834c5fdd4uL)

val SharpenEffectGuid: CValue<GUID> get() = guidOf(0x63cbf3eeu, 0xc526u, 0x402cu, 0x8f7162c540bf5142uL)

val ColorMatrixEffectGuid: CValue<GUID> get() = guidOf(0x718f2615u, 0x7933u, 0x40e3u, 0xa5115f68fe14dd74uL)

val ColorLUTEffectGuid: CValue<GUID> get() = guidOf(0xa7ce72a9u, 0xf7fu, 0x40d7u, 0xb3ccd0c02d5c3212uL)

val BrightnessContrastEffectGuid: CValue<GUID> get() = guidOf(0xd3a1dbe1u, 0x8ec4u, 0x4c17u, 0x9f4cea97ad1c343duL)

val HueSaturationLightnessEffectGuid: CValue<GUID> get() = guidOf(0x8b2dd6c3u, 0xeb07u, 0x4d87u, 0xa5f07108e26a9c5fuL)

val LevelsEffectGuid: CValue<GUID> get() = guidOf(0x99c354ecu, 0x2a31u, 0x4f3au, 0x8c3417a803b33a25uL)

val TintEffectGuid: CValue<GUID> get() = guidOf(0x1077af00u, 0x2848u, 0x4441u, 0x948944ad4c2d7a2cuL)

val ColorBalanceEffectGuid: CValue<GUID> get() = guidOf(0x537e597du, 0x251eu, 0x48dau, 0x966429ca496b70f8uL)

val RedEyeCorrectionEffectGuid: CValue<GUID> get() = guidOf(0x74d29d05u, 0x69a4u, 0x4266u, 0x95493cc52836b632uL)

val ColorCurveEffectGuid: CValue<GUID> get() = guidOf(0xdd6a0022u, 0x58e4u, 0x4a67u, 0x9d9bd48eb881a53duL)

fun GdipAlloc(size: ULong): COpaquePointer? = proc(procs, 0, "gdiplus.dll", "GdipAlloc").toCPointer<CFunction<(Long) -> Long>>()!!(size.toLong()).toCPointer<COpaque>()

fun GdipFree(ptr0: CPointer<*>?): Unit = proc(procs, 1, "gdiplus.dll", "GdipFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ptr0))

fun GdipFree(ptr0: CValuesRef<*>?): Unit = memScoped { GdipFree(ptr0?.getPointer(this)) }

fun GdiplusStartup(token: CPointer<*>?, input: CPointer<*>?, output: CPointer<*>?): Int = proc(procs, 2, "gdiplus.dll", "GdiplusStartup").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(token), address(input), address(output))

fun GdiplusStartup(token: CValuesRef<*>?, input: CValuesRef<*>?, output: CValuesRef<*>?): Int = memScoped { GdiplusStartup(token?.getPointer(this), input?.getPointer(this), output?.getPointer(this)) }

fun GdiplusShutdown(token: ULong): Unit = proc(procs, 3, "gdiplus.dll", "GdiplusShutdown").toCPointer<CFunction<(Long) -> Unit>>()!!(token.toLong())

fun GdipCreateEffect(guid: CValue<GUID>, effect: CPointer<*>?): Int = memScoped { proc(procs, 4, "gdiplus.dll", "GdipCreateEffect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(guid.getPointer(this), sizeOf<GUID>()), address(effect)) }

fun GdipCreateEffect(guid: CValue<GUID>, effect: CValuesRef<*>?): Int = memScoped { GdipCreateEffect(guid, effect?.getPointer(this)) }

fun GdipDeleteEffect(effect: CPointer<*>?): Int = proc(procs, 5, "gdiplus.dll", "GdipDeleteEffect").toCPointer<CFunction<(Long) -> Int>>()!!(address(effect))

fun GdipDeleteEffect(effect: CValuesRef<*>?): Int = memScoped { GdipDeleteEffect(effect?.getPointer(this)) }

fun GdipGetEffectParameterSize(effect: CPointer<*>?, size: CPointer<*>?): Int = proc(procs, 6, "gdiplus.dll", "GdipGetEffectParameterSize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(effect), address(size))

fun GdipGetEffectParameterSize(effect: CValuesRef<*>?, size: CValuesRef<*>?): Int = memScoped { GdipGetEffectParameterSize(effect?.getPointer(this), size?.getPointer(this)) }

fun GdipSetEffectParameters(effect: CPointer<*>?, params: CPointer<*>?, size: UInt): Int = proc(procs, 7, "gdiplus.dll", "GdipSetEffectParameters").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(effect), address(params), size.toInt())

fun GdipSetEffectParameters(effect: CValuesRef<*>?, params: CValuesRef<*>?, size: UInt): Int = memScoped { GdipSetEffectParameters(effect?.getPointer(this), params?.getPointer(this), size) }

fun GdipGetEffectParameters(effect: CPointer<*>?, size: CPointer<*>?, params: CPointer<*>?): Int = proc(procs, 8, "gdiplus.dll", "GdipGetEffectParameters").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(effect), address(size), address(params))

fun GdipGetEffectParameters(effect: CValuesRef<*>?, size: CValuesRef<*>?, params: CValuesRef<*>?): Int = memScoped { GdipGetEffectParameters(effect?.getPointer(this), size?.getPointer(this), params?.getPointer(this)) }

fun GdipCreatePath(brushMode: Int, path: CPointer<*>?): Int = proc(procs, 9, "gdiplus.dll", "GdipCreatePath").toCPointer<CFunction<(Int, Long) -> Int>>()!!(brushMode, address(path))

fun GdipCreatePath(brushMode: Int, path: CValuesRef<*>?): Int = memScoped { GdipCreatePath(brushMode, path?.getPointer(this)) }

fun GdipCreatePath2(param0: CPointer<*>?, param1: CPointer<*>?, param2: Int, param3: Int, path: CPointer<*>?): Int = proc(procs, 10, "gdiplus.dll", "GdipCreatePath2").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(param0), address(param1), param2, param3, address(path))

fun GdipCreatePath2(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: Int, param3: Int, path: CValuesRef<*>?): Int = memScoped { GdipCreatePath2(param0?.getPointer(this), param1?.getPointer(this), param2, param3, path?.getPointer(this)) }

fun GdipCreatePath2I(param0: CPointer<*>?, param1: CPointer<*>?, param2: Int, param3: Int, path: CPointer<*>?): Int = proc(procs, 11, "gdiplus.dll", "GdipCreatePath2I").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(param0), address(param1), param2, param3, address(path))

fun GdipCreatePath2I(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: Int, param3: Int, path: CValuesRef<*>?): Int = memScoped { GdipCreatePath2I(param0?.getPointer(this), param1?.getPointer(this), param2, param3, path?.getPointer(this)) }

fun GdipClonePath(path: CPointer<*>?, clonePath: CPointer<*>?): Int = proc(procs, 12, "gdiplus.dll", "GdipClonePath").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(path), address(clonePath))

fun GdipClonePath(path: CValuesRef<*>?, clonePath: CValuesRef<*>?): Int = memScoped { GdipClonePath(path?.getPointer(this), clonePath?.getPointer(this)) }

fun GdipDeletePath(path: CPointer<*>?): Int = proc(procs, 13, "gdiplus.dll", "GdipDeletePath").toCPointer<CFunction<(Long) -> Int>>()!!(address(path))

fun GdipDeletePath(path: CValuesRef<*>?): Int = memScoped { GdipDeletePath(path?.getPointer(this)) }

fun GdipResetPath(path: CPointer<*>?): Int = proc(procs, 14, "gdiplus.dll", "GdipResetPath").toCPointer<CFunction<(Long) -> Int>>()!!(address(path))

fun GdipResetPath(path: CValuesRef<*>?): Int = memScoped { GdipResetPath(path?.getPointer(this)) }

fun GdipGetPointCount(path: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 15, "gdiplus.dll", "GdipGetPointCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(path), address(count))

fun GdipGetPointCount(path: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GdipGetPointCount(path?.getPointer(this), count?.getPointer(this)) }

fun GdipGetPathTypes(path: CPointer<*>?, types: CPointer<*>?, count: Int): Int = proc(procs, 16, "gdiplus.dll", "GdipGetPathTypes").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(path), address(types), count)

fun GdipGetPathTypes(path: CValuesRef<*>?, types: CValuesRef<*>?, count: Int): Int = memScoped { GdipGetPathTypes(path?.getPointer(this), types?.getPointer(this), count) }

fun GdipGetPathPoints(param0: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 17, "gdiplus.dll", "GdipGetPathPoints").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(param0), address(points), count)

fun GdipGetPathPoints(param0: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipGetPathPoints(param0?.getPointer(this), points?.getPointer(this), count) }

fun GdipGetPathPointsI(param0: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 18, "gdiplus.dll", "GdipGetPathPointsI").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(param0), address(points), count)

fun GdipGetPathPointsI(param0: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipGetPathPointsI(param0?.getPointer(this), points?.getPointer(this), count) }

fun GdipGetPathFillMode(path: CPointer<*>?, fillmode: CPointer<*>?): Int = proc(procs, 19, "gdiplus.dll", "GdipGetPathFillMode").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(path), address(fillmode))

fun GdipGetPathFillMode(path: CValuesRef<*>?, fillmode: CValuesRef<*>?): Int = memScoped { GdipGetPathFillMode(path?.getPointer(this), fillmode?.getPointer(this)) }

fun GdipSetPathFillMode(path: CPointer<*>?, fillmode: Int): Int = proc(procs, 20, "gdiplus.dll", "GdipSetPathFillMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(path), fillmode)

fun GdipSetPathFillMode(path: CValuesRef<*>?, fillmode: Int): Int = memScoped { GdipSetPathFillMode(path?.getPointer(this), fillmode) }

fun GdipGetPathData(path: CPointer<*>?, pathData: CPointer<*>?): Int = proc(procs, 21, "gdiplus.dll", "GdipGetPathData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(path), address(pathData))

fun GdipGetPathData(path: CValuesRef<*>?, pathData: CValuesRef<*>?): Int = memScoped { GdipGetPathData(path?.getPointer(this), pathData?.getPointer(this)) }

fun GdipStartPathFigure(path: CPointer<*>?): Int = proc(procs, 22, "gdiplus.dll", "GdipStartPathFigure").toCPointer<CFunction<(Long) -> Int>>()!!(address(path))

fun GdipStartPathFigure(path: CValuesRef<*>?): Int = memScoped { GdipStartPathFigure(path?.getPointer(this)) }

fun GdipClosePathFigure(path: CPointer<*>?): Int = proc(procs, 23, "gdiplus.dll", "GdipClosePathFigure").toCPointer<CFunction<(Long) -> Int>>()!!(address(path))

fun GdipClosePathFigure(path: CValuesRef<*>?): Int = memScoped { GdipClosePathFigure(path?.getPointer(this)) }

fun GdipClosePathFigures(path: CPointer<*>?): Int = proc(procs, 24, "gdiplus.dll", "GdipClosePathFigures").toCPointer<CFunction<(Long) -> Int>>()!!(address(path))

fun GdipClosePathFigures(path: CValuesRef<*>?): Int = memScoped { GdipClosePathFigures(path?.getPointer(this)) }

fun GdipSetPathMarker(path: CPointer<*>?): Int = proc(procs, 25, "gdiplus.dll", "GdipSetPathMarker").toCPointer<CFunction<(Long) -> Int>>()!!(address(path))

fun GdipSetPathMarker(path: CValuesRef<*>?): Int = memScoped { GdipSetPathMarker(path?.getPointer(this)) }

fun GdipClearPathMarkers(path: CPointer<*>?): Int = proc(procs, 26, "gdiplus.dll", "GdipClearPathMarkers").toCPointer<CFunction<(Long) -> Int>>()!!(address(path))

fun GdipClearPathMarkers(path: CValuesRef<*>?): Int = memScoped { GdipClearPathMarkers(path?.getPointer(this)) }

fun GdipReversePath(path: CPointer<*>?): Int = proc(procs, 27, "gdiplus.dll", "GdipReversePath").toCPointer<CFunction<(Long) -> Int>>()!!(address(path))

fun GdipReversePath(path: CValuesRef<*>?): Int = memScoped { GdipReversePath(path?.getPointer(this)) }

fun GdipGetPathLastPoint(path: CPointer<*>?, lastPoint: CPointer<*>?): Int = proc(procs, 28, "gdiplus.dll", "GdipGetPathLastPoint").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(path), address(lastPoint))

fun GdipGetPathLastPoint(path: CValuesRef<*>?, lastPoint: CValuesRef<*>?): Int = memScoped { GdipGetPathLastPoint(path?.getPointer(this), lastPoint?.getPointer(this)) }

fun GdipAddPathLine(path: CPointer<*>?, x1: Float, y1: Float, x2: Float, y2: Float): Int = proc(procs, 29, "gdiplus.dll", "GdipAddPathLine").toCPointer<CFunction<(Long, Float, Float, Float, Float) -> Int>>()!!(address(path), x1, y1, x2, y2)

fun GdipAddPathLine(path: CValuesRef<*>?, x1: Float, y1: Float, x2: Float, y2: Float): Int = memScoped { GdipAddPathLine(path?.getPointer(this), x1, y1, x2, y2) }

fun GdipAddPathLine2(path: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 30, "gdiplus.dll", "GdipAddPathLine2").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(path), address(points), count)

fun GdipAddPathLine2(path: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipAddPathLine2(path?.getPointer(this), points?.getPointer(this), count) }

fun GdipAddPathArc(path: CPointer<*>?, x: Float, y: Float, width: Float, height: Float, startAngle: Float, sweepAngle: Float): Int = proc(procs, 31, "gdiplus.dll", "GdipAddPathArc").toCPointer<CFunction<(Long, Float, Float, Float, Float, Float, Float) -> Int>>()!!(address(path), x, y, width, height, startAngle, sweepAngle)

fun GdipAddPathArc(path: CValuesRef<*>?, x: Float, y: Float, width: Float, height: Float, startAngle: Float, sweepAngle: Float): Int = memScoped { GdipAddPathArc(path?.getPointer(this), x, y, width, height, startAngle, sweepAngle) }

fun GdipAddPathBezier(path: CPointer<*>?, x1: Float, y1: Float, x2: Float, y2: Float, x3: Float, y3: Float, x4: Float, y4: Float): Int = proc(procs, 32, "gdiplus.dll", "GdipAddPathBezier").toCPointer<CFunction<(Long, Float, Float, Float, Float, Float, Float, Float, Float) -> Int>>()!!(address(path), x1, y1, x2, y2, x3, y3, x4, y4)

fun GdipAddPathBezier(path: CValuesRef<*>?, x1: Float, y1: Float, x2: Float, y2: Float, x3: Float, y3: Float, x4: Float, y4: Float): Int = memScoped { GdipAddPathBezier(path?.getPointer(this), x1, y1, x2, y2, x3, y3, x4, y4) }

fun GdipAddPathBeziers(path: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 33, "gdiplus.dll", "GdipAddPathBeziers").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(path), address(points), count)

fun GdipAddPathBeziers(path: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipAddPathBeziers(path?.getPointer(this), points?.getPointer(this), count) }

fun GdipAddPathCurve(path: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 34, "gdiplus.dll", "GdipAddPathCurve").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(path), address(points), count)

fun GdipAddPathCurve(path: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipAddPathCurve(path?.getPointer(this), points?.getPointer(this), count) }

fun GdipAddPathCurve2(path: CPointer<*>?, points: CPointer<*>?, count: Int, tension: Float): Int = proc(procs, 35, "gdiplus.dll", "GdipAddPathCurve2").toCPointer<CFunction<(Long, Long, Int, Float) -> Int>>()!!(address(path), address(points), count, tension)

fun GdipAddPathCurve2(path: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, tension: Float): Int = memScoped { GdipAddPathCurve2(path?.getPointer(this), points?.getPointer(this), count, tension) }

fun GdipAddPathCurve3(path: CPointer<*>?, points: CPointer<*>?, count: Int, offset: Int, numberOfSegments: Int, tension: Float): Int = proc(procs, 36, "gdiplus.dll", "GdipAddPathCurve3").toCPointer<CFunction<(Long, Long, Int, Int, Int, Float) -> Int>>()!!(address(path), address(points), count, offset, numberOfSegments, tension)

fun GdipAddPathCurve3(path: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, offset: Int, numberOfSegments: Int, tension: Float): Int = memScoped { GdipAddPathCurve3(path?.getPointer(this), points?.getPointer(this), count, offset, numberOfSegments, tension) }

fun GdipAddPathClosedCurve(path: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 37, "gdiplus.dll", "GdipAddPathClosedCurve").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(path), address(points), count)

fun GdipAddPathClosedCurve(path: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipAddPathClosedCurve(path?.getPointer(this), points?.getPointer(this), count) }

fun GdipAddPathClosedCurve2(path: CPointer<*>?, points: CPointer<*>?, count: Int, tension: Float): Int = proc(procs, 38, "gdiplus.dll", "GdipAddPathClosedCurve2").toCPointer<CFunction<(Long, Long, Int, Float) -> Int>>()!!(address(path), address(points), count, tension)

fun GdipAddPathClosedCurve2(path: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, tension: Float): Int = memScoped { GdipAddPathClosedCurve2(path?.getPointer(this), points?.getPointer(this), count, tension) }

fun GdipAddPathRectangle(path: CPointer<*>?, x: Float, y: Float, width: Float, height: Float): Int = proc(procs, 39, "gdiplus.dll", "GdipAddPathRectangle").toCPointer<CFunction<(Long, Float, Float, Float, Float) -> Int>>()!!(address(path), x, y, width, height)

fun GdipAddPathRectangle(path: CValuesRef<*>?, x: Float, y: Float, width: Float, height: Float): Int = memScoped { GdipAddPathRectangle(path?.getPointer(this), x, y, width, height) }

fun GdipAddPathRectangles(path: CPointer<*>?, rects: CPointer<*>?, count: Int): Int = proc(procs, 40, "gdiplus.dll", "GdipAddPathRectangles").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(path), address(rects), count)

fun GdipAddPathRectangles(path: CValuesRef<*>?, rects: CValuesRef<*>?, count: Int): Int = memScoped { GdipAddPathRectangles(path?.getPointer(this), rects?.getPointer(this), count) }

fun GdipAddPathEllipse(path: CPointer<*>?, x: Float, y: Float, width: Float, height: Float): Int = proc(procs, 41, "gdiplus.dll", "GdipAddPathEllipse").toCPointer<CFunction<(Long, Float, Float, Float, Float) -> Int>>()!!(address(path), x, y, width, height)

fun GdipAddPathEllipse(path: CValuesRef<*>?, x: Float, y: Float, width: Float, height: Float): Int = memScoped { GdipAddPathEllipse(path?.getPointer(this), x, y, width, height) }

fun GdipAddPathPie(path: CPointer<*>?, x: Float, y: Float, width: Float, height: Float, startAngle: Float, sweepAngle: Float): Int = proc(procs, 42, "gdiplus.dll", "GdipAddPathPie").toCPointer<CFunction<(Long, Float, Float, Float, Float, Float, Float) -> Int>>()!!(address(path), x, y, width, height, startAngle, sweepAngle)

fun GdipAddPathPie(path: CValuesRef<*>?, x: Float, y: Float, width: Float, height: Float, startAngle: Float, sweepAngle: Float): Int = memScoped { GdipAddPathPie(path?.getPointer(this), x, y, width, height, startAngle, sweepAngle) }

fun GdipAddPathPolygon(path: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 43, "gdiplus.dll", "GdipAddPathPolygon").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(path), address(points), count)

fun GdipAddPathPolygon(path: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipAddPathPolygon(path?.getPointer(this), points?.getPointer(this), count) }

fun GdipAddPathPath(path: CPointer<*>?, addingPath: CPointer<*>?, connect: Int): Int = proc(procs, 44, "gdiplus.dll", "GdipAddPathPath").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(path), address(addingPath), connect)

fun GdipAddPathPath(path: CValuesRef<*>?, addingPath: CValuesRef<*>?, connect: Int): Int = memScoped { GdipAddPathPath(path?.getPointer(this), addingPath?.getPointer(this), connect) }

fun GdipAddPathString(path: CPointer<*>?, string: CPointer<*>?, length: Int, family: CPointer<*>?, style: Int, emSize: Float, layoutRect: CPointer<*>?, format: CPointer<*>?): Int = proc(procs, 45, "gdiplus.dll", "GdipAddPathString").toCPointer<CFunction<(Long, Long, Int, Long, Int, Float, Long, Long) -> Int>>()!!(address(path), address(string), length, address(family), style, emSize, address(layoutRect), address(format))

fun GdipAddPathString(path: CValuesRef<*>?, string: CValuesRef<*>?, length: Int, family: CValuesRef<*>?, style: Int, emSize: Float, layoutRect: CValuesRef<*>?, format: CValuesRef<*>?): Int = memScoped { GdipAddPathString(path?.getPointer(this), string?.getPointer(this), length, family?.getPointer(this), style, emSize, layoutRect?.getPointer(this), format?.getPointer(this)) }

fun GdipAddPathStringI(path: CPointer<*>?, string: CPointer<*>?, length: Int, family: CPointer<*>?, style: Int, emSize: Float, layoutRect: CPointer<*>?, format: CPointer<*>?): Int = proc(procs, 46, "gdiplus.dll", "GdipAddPathStringI").toCPointer<CFunction<(Long, Long, Int, Long, Int, Float, Long, Long) -> Int>>()!!(address(path), address(string), length, address(family), style, emSize, address(layoutRect), address(format))

fun GdipAddPathStringI(path: CValuesRef<*>?, string: CValuesRef<*>?, length: Int, family: CValuesRef<*>?, style: Int, emSize: Float, layoutRect: CValuesRef<*>?, format: CValuesRef<*>?): Int = memScoped { GdipAddPathStringI(path?.getPointer(this), string?.getPointer(this), length, family?.getPointer(this), style, emSize, layoutRect?.getPointer(this), format?.getPointer(this)) }

fun GdipAddPathLineI(path: CPointer<*>?, x1: Int, y1: Int, x2: Int, y2: Int): Int = proc(procs, 47, "gdiplus.dll", "GdipAddPathLineI").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(path), x1, y1, x2, y2)

fun GdipAddPathLineI(path: CValuesRef<*>?, x1: Int, y1: Int, x2: Int, y2: Int): Int = memScoped { GdipAddPathLineI(path?.getPointer(this), x1, y1, x2, y2) }

fun GdipAddPathLine2I(path: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 48, "gdiplus.dll", "GdipAddPathLine2I").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(path), address(points), count)

fun GdipAddPathLine2I(path: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipAddPathLine2I(path?.getPointer(this), points?.getPointer(this), count) }

fun GdipAddPathArcI(path: CPointer<*>?, x: Int, y: Int, width: Int, height: Int, startAngle: Float, sweepAngle: Float): Int = proc(procs, 49, "gdiplus.dll", "GdipAddPathArcI").toCPointer<CFunction<(Long, Int, Int, Int, Int, Float, Float) -> Int>>()!!(address(path), x, y, width, height, startAngle, sweepAngle)

fun GdipAddPathArcI(path: CValuesRef<*>?, x: Int, y: Int, width: Int, height: Int, startAngle: Float, sweepAngle: Float): Int = memScoped { GdipAddPathArcI(path?.getPointer(this), x, y, width, height, startAngle, sweepAngle) }

fun GdipAddPathBezierI(path: CPointer<*>?, x1: Int, y1: Int, x2: Int, y2: Int, x3: Int, y3: Int, x4: Int, y4: Int): Int = proc(procs, 50, "gdiplus.dll", "GdipAddPathBezierI").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Int, Int) -> Int>>()!!(address(path), x1, y1, x2, y2, x3, y3, x4, y4)

fun GdipAddPathBezierI(path: CValuesRef<*>?, x1: Int, y1: Int, x2: Int, y2: Int, x3: Int, y3: Int, x4: Int, y4: Int): Int = memScoped { GdipAddPathBezierI(path?.getPointer(this), x1, y1, x2, y2, x3, y3, x4, y4) }

fun GdipAddPathBeziersI(path: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 51, "gdiplus.dll", "GdipAddPathBeziersI").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(path), address(points), count)

fun GdipAddPathBeziersI(path: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipAddPathBeziersI(path?.getPointer(this), points?.getPointer(this), count) }

fun GdipAddPathCurveI(path: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 52, "gdiplus.dll", "GdipAddPathCurveI").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(path), address(points), count)

fun GdipAddPathCurveI(path: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipAddPathCurveI(path?.getPointer(this), points?.getPointer(this), count) }

fun GdipAddPathCurve2I(path: CPointer<*>?, points: CPointer<*>?, count: Int, tension: Float): Int = proc(procs, 53, "gdiplus.dll", "GdipAddPathCurve2I").toCPointer<CFunction<(Long, Long, Int, Float) -> Int>>()!!(address(path), address(points), count, tension)

fun GdipAddPathCurve2I(path: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, tension: Float): Int = memScoped { GdipAddPathCurve2I(path?.getPointer(this), points?.getPointer(this), count, tension) }

fun GdipAddPathCurve3I(path: CPointer<*>?, points: CPointer<*>?, count: Int, offset: Int, numberOfSegments: Int, tension: Float): Int = proc(procs, 54, "gdiplus.dll", "GdipAddPathCurve3I").toCPointer<CFunction<(Long, Long, Int, Int, Int, Float) -> Int>>()!!(address(path), address(points), count, offset, numberOfSegments, tension)

fun GdipAddPathCurve3I(path: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, offset: Int, numberOfSegments: Int, tension: Float): Int = memScoped { GdipAddPathCurve3I(path?.getPointer(this), points?.getPointer(this), count, offset, numberOfSegments, tension) }

fun GdipAddPathClosedCurveI(path: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 55, "gdiplus.dll", "GdipAddPathClosedCurveI").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(path), address(points), count)

fun GdipAddPathClosedCurveI(path: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipAddPathClosedCurveI(path?.getPointer(this), points?.getPointer(this), count) }

fun GdipAddPathClosedCurve2I(path: CPointer<*>?, points: CPointer<*>?, count: Int, tension: Float): Int = proc(procs, 56, "gdiplus.dll", "GdipAddPathClosedCurve2I").toCPointer<CFunction<(Long, Long, Int, Float) -> Int>>()!!(address(path), address(points), count, tension)

fun GdipAddPathClosedCurve2I(path: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, tension: Float): Int = memScoped { GdipAddPathClosedCurve2I(path?.getPointer(this), points?.getPointer(this), count, tension) }

fun GdipAddPathRectangleI(path: CPointer<*>?, x: Int, y: Int, width: Int, height: Int): Int = proc(procs, 57, "gdiplus.dll", "GdipAddPathRectangleI").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(path), x, y, width, height)

fun GdipAddPathRectangleI(path: CValuesRef<*>?, x: Int, y: Int, width: Int, height: Int): Int = memScoped { GdipAddPathRectangleI(path?.getPointer(this), x, y, width, height) }

fun GdipAddPathRectanglesI(path: CPointer<*>?, rects: CPointer<*>?, count: Int): Int = proc(procs, 58, "gdiplus.dll", "GdipAddPathRectanglesI").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(path), address(rects), count)

fun GdipAddPathRectanglesI(path: CValuesRef<*>?, rects: CValuesRef<*>?, count: Int): Int = memScoped { GdipAddPathRectanglesI(path?.getPointer(this), rects?.getPointer(this), count) }

fun GdipAddPathEllipseI(path: CPointer<*>?, x: Int, y: Int, width: Int, height: Int): Int = proc(procs, 59, "gdiplus.dll", "GdipAddPathEllipseI").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(path), x, y, width, height)

fun GdipAddPathEllipseI(path: CValuesRef<*>?, x: Int, y: Int, width: Int, height: Int): Int = memScoped { GdipAddPathEllipseI(path?.getPointer(this), x, y, width, height) }

fun GdipAddPathPieI(path: CPointer<*>?, x: Int, y: Int, width: Int, height: Int, startAngle: Float, sweepAngle: Float): Int = proc(procs, 60, "gdiplus.dll", "GdipAddPathPieI").toCPointer<CFunction<(Long, Int, Int, Int, Int, Float, Float) -> Int>>()!!(address(path), x, y, width, height, startAngle, sweepAngle)

fun GdipAddPathPieI(path: CValuesRef<*>?, x: Int, y: Int, width: Int, height: Int, startAngle: Float, sweepAngle: Float): Int = memScoped { GdipAddPathPieI(path?.getPointer(this), x, y, width, height, startAngle, sweepAngle) }

fun GdipAddPathPolygonI(path: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 61, "gdiplus.dll", "GdipAddPathPolygonI").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(path), address(points), count)

fun GdipAddPathPolygonI(path: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipAddPathPolygonI(path?.getPointer(this), points?.getPointer(this), count) }

fun GdipFlattenPath(path: CPointer<*>?, matrix: CPointer<*>?, flatness: Float): Int = proc(procs, 62, "gdiplus.dll", "GdipFlattenPath").toCPointer<CFunction<(Long, Long, Float) -> Int>>()!!(address(path), address(matrix), flatness)

fun GdipFlattenPath(path: CValuesRef<*>?, matrix: CValuesRef<*>?, flatness: Float): Int = memScoped { GdipFlattenPath(path?.getPointer(this), matrix?.getPointer(this), flatness) }

fun GdipWindingModeOutline(path: CPointer<*>?, matrix: CPointer<*>?, flatness: Float): Int = proc(procs, 63, "gdiplus.dll", "GdipWindingModeOutline").toCPointer<CFunction<(Long, Long, Float) -> Int>>()!!(address(path), address(matrix), flatness)

fun GdipWindingModeOutline(path: CValuesRef<*>?, matrix: CValuesRef<*>?, flatness: Float): Int = memScoped { GdipWindingModeOutline(path?.getPointer(this), matrix?.getPointer(this), flatness) }

fun GdipWidenPath(nativePath: CPointer<*>?, pen: CPointer<*>?, matrix: CPointer<*>?, flatness: Float): Int = proc(procs, 64, "gdiplus.dll", "GdipWidenPath").toCPointer<CFunction<(Long, Long, Long, Float) -> Int>>()!!(address(nativePath), address(pen), address(matrix), flatness)

fun GdipWidenPath(nativePath: CValuesRef<*>?, pen: CValuesRef<*>?, matrix: CValuesRef<*>?, flatness: Float): Int = memScoped { GdipWidenPath(nativePath?.getPointer(this), pen?.getPointer(this), matrix?.getPointer(this), flatness) }

fun GdipWarpPath(path: CPointer<*>?, matrix: CPointer<*>?, points: CPointer<*>?, count: Int, srcx: Float, srcy: Float, srcwidth: Float, srcheight: Float, warpMode: Int, flatness: Float): Int = proc(procs, 65, "gdiplus.dll", "GdipWarpPath").toCPointer<CFunction<(Long, Long, Long, Int, Float, Float, Float, Float, Int, Float) -> Int>>()!!(address(path), address(matrix), address(points), count, srcx, srcy, srcwidth, srcheight, warpMode, flatness)

fun GdipWarpPath(path: CValuesRef<*>?, matrix: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, srcx: Float, srcy: Float, srcwidth: Float, srcheight: Float, warpMode: Int, flatness: Float): Int = memScoped { GdipWarpPath(path?.getPointer(this), matrix?.getPointer(this), points?.getPointer(this), count, srcx, srcy, srcwidth, srcheight, warpMode, flatness) }

fun GdipTransformPath(path: CPointer<*>?, matrix: CPointer<*>?): Int = proc(procs, 66, "gdiplus.dll", "GdipTransformPath").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(path), address(matrix))

fun GdipTransformPath(path: CValuesRef<*>?, matrix: CValuesRef<*>?): Int = memScoped { GdipTransformPath(path?.getPointer(this), matrix?.getPointer(this)) }

fun GdipGetPathWorldBounds(path: CPointer<*>?, bounds: CPointer<*>?, matrix: CPointer<*>?, pen: CPointer<*>?): Int = proc(procs, 67, "gdiplus.dll", "GdipGetPathWorldBounds").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(path), address(bounds), address(matrix), address(pen))

fun GdipGetPathWorldBounds(path: CValuesRef<*>?, bounds: CValuesRef<*>?, matrix: CValuesRef<*>?, pen: CValuesRef<*>?): Int = memScoped { GdipGetPathWorldBounds(path?.getPointer(this), bounds?.getPointer(this), matrix?.getPointer(this), pen?.getPointer(this)) }

fun GdipGetPathWorldBoundsI(path: CPointer<*>?, bounds: CPointer<*>?, matrix: CPointer<*>?, pen: CPointer<*>?): Int = proc(procs, 68, "gdiplus.dll", "GdipGetPathWorldBoundsI").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(path), address(bounds), address(matrix), address(pen))

fun GdipGetPathWorldBoundsI(path: CValuesRef<*>?, bounds: CValuesRef<*>?, matrix: CValuesRef<*>?, pen: CValuesRef<*>?): Int = memScoped { GdipGetPathWorldBoundsI(path?.getPointer(this), bounds?.getPointer(this), matrix?.getPointer(this), pen?.getPointer(this)) }

fun GdipIsVisiblePathPoint(path: CPointer<*>?, x: Float, y: Float, graphics: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 69, "gdiplus.dll", "GdipIsVisiblePathPoint").toCPointer<CFunction<(Long, Float, Float, Long, Long) -> Int>>()!!(address(path), x, y, address(graphics), address(result))

fun GdipIsVisiblePathPoint(path: CValuesRef<*>?, x: Float, y: Float, graphics: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { GdipIsVisiblePathPoint(path?.getPointer(this), x, y, graphics?.getPointer(this), result?.getPointer(this)) }

fun GdipIsVisiblePathPointI(path: CPointer<*>?, x: Int, y: Int, graphics: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 70, "gdiplus.dll", "GdipIsVisiblePathPointI").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(path), x, y, address(graphics), address(result))

fun GdipIsVisiblePathPointI(path: CValuesRef<*>?, x: Int, y: Int, graphics: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { GdipIsVisiblePathPointI(path?.getPointer(this), x, y, graphics?.getPointer(this), result?.getPointer(this)) }

fun GdipIsOutlineVisiblePathPoint(path: CPointer<*>?, x: Float, y: Float, pen: CPointer<*>?, graphics: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 71, "gdiplus.dll", "GdipIsOutlineVisiblePathPoint").toCPointer<CFunction<(Long, Float, Float, Long, Long, Long) -> Int>>()!!(address(path), x, y, address(pen), address(graphics), address(result))

fun GdipIsOutlineVisiblePathPoint(path: CValuesRef<*>?, x: Float, y: Float, pen: CValuesRef<*>?, graphics: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { GdipIsOutlineVisiblePathPoint(path?.getPointer(this), x, y, pen?.getPointer(this), graphics?.getPointer(this), result?.getPointer(this)) }

fun GdipIsOutlineVisiblePathPointI(path: CPointer<*>?, x: Int, y: Int, pen: CPointer<*>?, graphics: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 72, "gdiplus.dll", "GdipIsOutlineVisiblePathPointI").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(path), x, y, address(pen), address(graphics), address(result))

fun GdipIsOutlineVisiblePathPointI(path: CValuesRef<*>?, x: Int, y: Int, pen: CValuesRef<*>?, graphics: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { GdipIsOutlineVisiblePathPointI(path?.getPointer(this), x, y, pen?.getPointer(this), graphics?.getPointer(this), result?.getPointer(this)) }

fun GdipCreatePathIter(iterator: CPointer<*>?, path: CPointer<*>?): Int = proc(procs, 73, "gdiplus.dll", "GdipCreatePathIter").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(iterator), address(path))

fun GdipCreatePathIter(iterator: CValuesRef<*>?, path: CValuesRef<*>?): Int = memScoped { GdipCreatePathIter(iterator?.getPointer(this), path?.getPointer(this)) }

fun GdipDeletePathIter(iterator: CPointer<*>?): Int = proc(procs, 74, "gdiplus.dll", "GdipDeletePathIter").toCPointer<CFunction<(Long) -> Int>>()!!(address(iterator))

fun GdipDeletePathIter(iterator: CValuesRef<*>?): Int = memScoped { GdipDeletePathIter(iterator?.getPointer(this)) }

fun GdipPathIterNextSubpath(iterator: CPointer<*>?, resultCount: CPointer<*>?, startIndex: CPointer<*>?, endIndex: CPointer<*>?, isClosed: CPointer<*>?): Int = proc(procs, 75, "gdiplus.dll", "GdipPathIterNextSubpath").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(iterator), address(resultCount), address(startIndex), address(endIndex), address(isClosed))

fun GdipPathIterNextSubpath(iterator: CValuesRef<*>?, resultCount: CValuesRef<*>?, startIndex: CValuesRef<*>?, endIndex: CValuesRef<*>?, isClosed: CValuesRef<*>?): Int = memScoped { GdipPathIterNextSubpath(iterator?.getPointer(this), resultCount?.getPointer(this), startIndex?.getPointer(this), endIndex?.getPointer(this), isClosed?.getPointer(this)) }

fun GdipPathIterNextSubpathPath(iterator: CPointer<*>?, resultCount: CPointer<*>?, path: CPointer<*>?, isClosed: CPointer<*>?): Int = proc(procs, 76, "gdiplus.dll", "GdipPathIterNextSubpathPath").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(iterator), address(resultCount), address(path), address(isClosed))

fun GdipPathIterNextSubpathPath(iterator: CValuesRef<*>?, resultCount: CValuesRef<*>?, path: CValuesRef<*>?, isClosed: CValuesRef<*>?): Int = memScoped { GdipPathIterNextSubpathPath(iterator?.getPointer(this), resultCount?.getPointer(this), path?.getPointer(this), isClosed?.getPointer(this)) }

fun GdipPathIterNextPathType(iterator: CPointer<*>?, resultCount: CPointer<*>?, pathType: CPointer<*>?, startIndex: CPointer<*>?, endIndex: CPointer<*>?): Int = proc(procs, 77, "gdiplus.dll", "GdipPathIterNextPathType").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(iterator), address(resultCount), address(pathType), address(startIndex), address(endIndex))

fun GdipPathIterNextPathType(iterator: CValuesRef<*>?, resultCount: CValuesRef<*>?, pathType: CValuesRef<*>?, startIndex: CValuesRef<*>?, endIndex: CValuesRef<*>?): Int = memScoped { GdipPathIterNextPathType(iterator?.getPointer(this), resultCount?.getPointer(this), pathType?.getPointer(this), startIndex?.getPointer(this), endIndex?.getPointer(this)) }

fun GdipPathIterNextMarker(iterator: CPointer<*>?, resultCount: CPointer<*>?, startIndex: CPointer<*>?, endIndex: CPointer<*>?): Int = proc(procs, 78, "gdiplus.dll", "GdipPathIterNextMarker").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(iterator), address(resultCount), address(startIndex), address(endIndex))

fun GdipPathIterNextMarker(iterator: CValuesRef<*>?, resultCount: CValuesRef<*>?, startIndex: CValuesRef<*>?, endIndex: CValuesRef<*>?): Int = memScoped { GdipPathIterNextMarker(iterator?.getPointer(this), resultCount?.getPointer(this), startIndex?.getPointer(this), endIndex?.getPointer(this)) }

fun GdipPathIterNextMarkerPath(iterator: CPointer<*>?, resultCount: CPointer<*>?, path: CPointer<*>?): Int = proc(procs, 79, "gdiplus.dll", "GdipPathIterNextMarkerPath").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(iterator), address(resultCount), address(path))

fun GdipPathIterNextMarkerPath(iterator: CValuesRef<*>?, resultCount: CValuesRef<*>?, path: CValuesRef<*>?): Int = memScoped { GdipPathIterNextMarkerPath(iterator?.getPointer(this), resultCount?.getPointer(this), path?.getPointer(this)) }

fun GdipPathIterGetCount(iterator: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 80, "gdiplus.dll", "GdipPathIterGetCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(iterator), address(count))

fun GdipPathIterGetCount(iterator: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GdipPathIterGetCount(iterator?.getPointer(this), count?.getPointer(this)) }

fun GdipPathIterGetSubpathCount(iterator: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 81, "gdiplus.dll", "GdipPathIterGetSubpathCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(iterator), address(count))

fun GdipPathIterGetSubpathCount(iterator: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GdipPathIterGetSubpathCount(iterator?.getPointer(this), count?.getPointer(this)) }

fun GdipPathIterIsValid(iterator: CPointer<*>?, valid: CPointer<*>?): Int = proc(procs, 82, "gdiplus.dll", "GdipPathIterIsValid").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(iterator), address(valid))

fun GdipPathIterIsValid(iterator: CValuesRef<*>?, valid: CValuesRef<*>?): Int = memScoped { GdipPathIterIsValid(iterator?.getPointer(this), valid?.getPointer(this)) }

fun GdipPathIterHasCurve(iterator: CPointer<*>?, hasCurve: CPointer<*>?): Int = proc(procs, 83, "gdiplus.dll", "GdipPathIterHasCurve").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(iterator), address(hasCurve))

fun GdipPathIterHasCurve(iterator: CValuesRef<*>?, hasCurve: CValuesRef<*>?): Int = memScoped { GdipPathIterHasCurve(iterator?.getPointer(this), hasCurve?.getPointer(this)) }

fun GdipPathIterRewind(iterator: CPointer<*>?): Int = proc(procs, 84, "gdiplus.dll", "GdipPathIterRewind").toCPointer<CFunction<(Long) -> Int>>()!!(address(iterator))

fun GdipPathIterRewind(iterator: CValuesRef<*>?): Int = memScoped { GdipPathIterRewind(iterator?.getPointer(this)) }

fun GdipPathIterEnumerate(iterator: CPointer<*>?, resultCount: CPointer<*>?, points: CPointer<*>?, types: CPointer<*>?, count: Int): Int = proc(procs, 85, "gdiplus.dll", "GdipPathIterEnumerate").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(iterator), address(resultCount), address(points), address(types), count)

fun GdipPathIterEnumerate(iterator: CValuesRef<*>?, resultCount: CValuesRef<*>?, points: CValuesRef<*>?, types: CValuesRef<*>?, count: Int): Int = memScoped { GdipPathIterEnumerate(iterator?.getPointer(this), resultCount?.getPointer(this), points?.getPointer(this), types?.getPointer(this), count) }

fun GdipPathIterCopyData(iterator: CPointer<*>?, resultCount: CPointer<*>?, points: CPointer<*>?, types: CPointer<*>?, startIndex: Int, endIndex: Int): Int = proc(procs, 86, "gdiplus.dll", "GdipPathIterCopyData").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(iterator), address(resultCount), address(points), address(types), startIndex, endIndex)

fun GdipPathIterCopyData(iterator: CValuesRef<*>?, resultCount: CValuesRef<*>?, points: CValuesRef<*>?, types: CValuesRef<*>?, startIndex: Int, endIndex: Int): Int = memScoped { GdipPathIterCopyData(iterator?.getPointer(this), resultCount?.getPointer(this), points?.getPointer(this), types?.getPointer(this), startIndex, endIndex) }

fun GdipCreateMatrix(matrix: CPointer<*>?): Int = proc(procs, 87, "gdiplus.dll", "GdipCreateMatrix").toCPointer<CFunction<(Long) -> Int>>()!!(address(matrix))

fun GdipCreateMatrix(matrix: CValuesRef<*>?): Int = memScoped { GdipCreateMatrix(matrix?.getPointer(this)) }

fun GdipCreateMatrix2(m11: Float, m12: Float, m21: Float, m22: Float, dx: Float, dy: Float, matrix: CPointer<*>?): Int = proc(procs, 88, "gdiplus.dll", "GdipCreateMatrix2").toCPointer<CFunction<(Float, Float, Float, Float, Float, Float, Long) -> Int>>()!!(m11, m12, m21, m22, dx, dy, address(matrix))

fun GdipCreateMatrix2(m11: Float, m12: Float, m21: Float, m22: Float, dx: Float, dy: Float, matrix: CValuesRef<*>?): Int = memScoped { GdipCreateMatrix2(m11, m12, m21, m22, dx, dy, matrix?.getPointer(this)) }

fun GdipCreateMatrix3(rect: CPointer<*>?, dstplg: CPointer<*>?, matrix: CPointer<*>?): Int = proc(procs, 89, "gdiplus.dll", "GdipCreateMatrix3").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(rect), address(dstplg), address(matrix))

fun GdipCreateMatrix3(rect: CValuesRef<*>?, dstplg: CValuesRef<*>?, matrix: CValuesRef<*>?): Int = memScoped { GdipCreateMatrix3(rect?.getPointer(this), dstplg?.getPointer(this), matrix?.getPointer(this)) }

fun GdipCreateMatrix3I(rect: CPointer<*>?, dstplg: CPointer<*>?, matrix: CPointer<*>?): Int = proc(procs, 90, "gdiplus.dll", "GdipCreateMatrix3I").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(rect), address(dstplg), address(matrix))

fun GdipCreateMatrix3I(rect: CValuesRef<*>?, dstplg: CValuesRef<*>?, matrix: CValuesRef<*>?): Int = memScoped { GdipCreateMatrix3I(rect?.getPointer(this), dstplg?.getPointer(this), matrix?.getPointer(this)) }

fun GdipCloneMatrix(matrix: CPointer<*>?, cloneMatrix: CPointer<*>?): Int = proc(procs, 91, "gdiplus.dll", "GdipCloneMatrix").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(matrix), address(cloneMatrix))

fun GdipCloneMatrix(matrix: CValuesRef<*>?, cloneMatrix: CValuesRef<*>?): Int = memScoped { GdipCloneMatrix(matrix?.getPointer(this), cloneMatrix?.getPointer(this)) }

fun GdipDeleteMatrix(matrix: CPointer<*>?): Int = proc(procs, 92, "gdiplus.dll", "GdipDeleteMatrix").toCPointer<CFunction<(Long) -> Int>>()!!(address(matrix))

fun GdipDeleteMatrix(matrix: CValuesRef<*>?): Int = memScoped { GdipDeleteMatrix(matrix?.getPointer(this)) }

fun GdipSetMatrixElements(matrix: CPointer<*>?, m11: Float, m12: Float, m21: Float, m22: Float, dx: Float, dy: Float): Int = proc(procs, 93, "gdiplus.dll", "GdipSetMatrixElements").toCPointer<CFunction<(Long, Float, Float, Float, Float, Float, Float) -> Int>>()!!(address(matrix), m11, m12, m21, m22, dx, dy)

fun GdipSetMatrixElements(matrix: CValuesRef<*>?, m11: Float, m12: Float, m21: Float, m22: Float, dx: Float, dy: Float): Int = memScoped { GdipSetMatrixElements(matrix?.getPointer(this), m11, m12, m21, m22, dx, dy) }

fun GdipMultiplyMatrix(matrix: CPointer<*>?, matrix2: CPointer<*>?, order: Int): Int = proc(procs, 94, "gdiplus.dll", "GdipMultiplyMatrix").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(matrix), address(matrix2), order)

fun GdipMultiplyMatrix(matrix: CValuesRef<*>?, matrix2: CValuesRef<*>?, order: Int): Int = memScoped { GdipMultiplyMatrix(matrix?.getPointer(this), matrix2?.getPointer(this), order) }

fun GdipTranslateMatrix(matrix: CPointer<*>?, offsetX: Float, offsetY: Float, order: Int): Int = proc(procs, 95, "gdiplus.dll", "GdipTranslateMatrix").toCPointer<CFunction<(Long, Float, Float, Int) -> Int>>()!!(address(matrix), offsetX, offsetY, order)

fun GdipTranslateMatrix(matrix: CValuesRef<*>?, offsetX: Float, offsetY: Float, order: Int): Int = memScoped { GdipTranslateMatrix(matrix?.getPointer(this), offsetX, offsetY, order) }

fun GdipScaleMatrix(matrix: CPointer<*>?, scaleX: Float, scaleY: Float, order: Int): Int = proc(procs, 96, "gdiplus.dll", "GdipScaleMatrix").toCPointer<CFunction<(Long, Float, Float, Int) -> Int>>()!!(address(matrix), scaleX, scaleY, order)

fun GdipScaleMatrix(matrix: CValuesRef<*>?, scaleX: Float, scaleY: Float, order: Int): Int = memScoped { GdipScaleMatrix(matrix?.getPointer(this), scaleX, scaleY, order) }

fun GdipRotateMatrix(matrix: CPointer<*>?, angle: Float, order: Int): Int = proc(procs, 97, "gdiplus.dll", "GdipRotateMatrix").toCPointer<CFunction<(Long, Float, Int) -> Int>>()!!(address(matrix), angle, order)

fun GdipRotateMatrix(matrix: CValuesRef<*>?, angle: Float, order: Int): Int = memScoped { GdipRotateMatrix(matrix?.getPointer(this), angle, order) }

fun GdipShearMatrix(matrix: CPointer<*>?, shearX: Float, shearY: Float, order: Int): Int = proc(procs, 98, "gdiplus.dll", "GdipShearMatrix").toCPointer<CFunction<(Long, Float, Float, Int) -> Int>>()!!(address(matrix), shearX, shearY, order)

fun GdipShearMatrix(matrix: CValuesRef<*>?, shearX: Float, shearY: Float, order: Int): Int = memScoped { GdipShearMatrix(matrix?.getPointer(this), shearX, shearY, order) }

fun GdipInvertMatrix(matrix: CPointer<*>?): Int = proc(procs, 99, "gdiplus.dll", "GdipInvertMatrix").toCPointer<CFunction<(Long) -> Int>>()!!(address(matrix))

fun GdipInvertMatrix(matrix: CValuesRef<*>?): Int = memScoped { GdipInvertMatrix(matrix?.getPointer(this)) }

fun GdipTransformMatrixPoints(matrix: CPointer<*>?, pts: CPointer<*>?, count: Int): Int = proc(procs, 100, "gdiplus.dll", "GdipTransformMatrixPoints").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(matrix), address(pts), count)

fun GdipTransformMatrixPoints(matrix: CValuesRef<*>?, pts: CValuesRef<*>?, count: Int): Int = memScoped { GdipTransformMatrixPoints(matrix?.getPointer(this), pts?.getPointer(this), count) }

fun GdipTransformMatrixPointsI(matrix: CPointer<*>?, pts: CPointer<*>?, count: Int): Int = proc(procs, 101, "gdiplus.dll", "GdipTransformMatrixPointsI").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(matrix), address(pts), count)

fun GdipTransformMatrixPointsI(matrix: CValuesRef<*>?, pts: CValuesRef<*>?, count: Int): Int = memScoped { GdipTransformMatrixPointsI(matrix?.getPointer(this), pts?.getPointer(this), count) }

fun GdipVectorTransformMatrixPoints(matrix: CPointer<*>?, pts: CPointer<*>?, count: Int): Int = proc(procs, 102, "gdiplus.dll", "GdipVectorTransformMatrixPoints").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(matrix), address(pts), count)

fun GdipVectorTransformMatrixPoints(matrix: CValuesRef<*>?, pts: CValuesRef<*>?, count: Int): Int = memScoped { GdipVectorTransformMatrixPoints(matrix?.getPointer(this), pts?.getPointer(this), count) }

fun GdipVectorTransformMatrixPointsI(matrix: CPointer<*>?, pts: CPointer<*>?, count: Int): Int = proc(procs, 103, "gdiplus.dll", "GdipVectorTransformMatrixPointsI").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(matrix), address(pts), count)

fun GdipVectorTransformMatrixPointsI(matrix: CValuesRef<*>?, pts: CValuesRef<*>?, count: Int): Int = memScoped { GdipVectorTransformMatrixPointsI(matrix?.getPointer(this), pts?.getPointer(this), count) }

fun GdipGetMatrixElements(matrix: CPointer<*>?, matrixOut: CPointer<*>?): Int = proc(procs, 104, "gdiplus.dll", "GdipGetMatrixElements").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(matrix), address(matrixOut))

fun GdipGetMatrixElements(matrix: CValuesRef<*>?, matrixOut: CValuesRef<*>?): Int = memScoped { GdipGetMatrixElements(matrix?.getPointer(this), matrixOut?.getPointer(this)) }

fun GdipIsMatrixInvertible(matrix: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 105, "gdiplus.dll", "GdipIsMatrixInvertible").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(matrix), address(result))

fun GdipIsMatrixInvertible(matrix: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { GdipIsMatrixInvertible(matrix?.getPointer(this), result?.getPointer(this)) }

fun GdipIsMatrixIdentity(matrix: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 106, "gdiplus.dll", "GdipIsMatrixIdentity").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(matrix), address(result))

fun GdipIsMatrixIdentity(matrix: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { GdipIsMatrixIdentity(matrix?.getPointer(this), result?.getPointer(this)) }

fun GdipIsMatrixEqual(matrix: CPointer<*>?, matrix2: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 107, "gdiplus.dll", "GdipIsMatrixEqual").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(matrix), address(matrix2), address(result))

fun GdipIsMatrixEqual(matrix: CValuesRef<*>?, matrix2: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { GdipIsMatrixEqual(matrix?.getPointer(this), matrix2?.getPointer(this), result?.getPointer(this)) }

fun GdipCreateRegion(region: CPointer<*>?): Int = proc(procs, 108, "gdiplus.dll", "GdipCreateRegion").toCPointer<CFunction<(Long) -> Int>>()!!(address(region))

fun GdipCreateRegion(region: CValuesRef<*>?): Int = memScoped { GdipCreateRegion(region?.getPointer(this)) }

fun GdipCreateRegionRect(rect: CPointer<*>?, region: CPointer<*>?): Int = proc(procs, 109, "gdiplus.dll", "GdipCreateRegionRect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(rect), address(region))

fun GdipCreateRegionRect(rect: CValuesRef<*>?, region: CValuesRef<*>?): Int = memScoped { GdipCreateRegionRect(rect?.getPointer(this), region?.getPointer(this)) }

fun GdipCreateRegionRectI(rect: CPointer<*>?, region: CPointer<*>?): Int = proc(procs, 110, "gdiplus.dll", "GdipCreateRegionRectI").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(rect), address(region))

fun GdipCreateRegionRectI(rect: CValuesRef<*>?, region: CValuesRef<*>?): Int = memScoped { GdipCreateRegionRectI(rect?.getPointer(this), region?.getPointer(this)) }

fun GdipCreateRegionPath(path: CPointer<*>?, region: CPointer<*>?): Int = proc(procs, 111, "gdiplus.dll", "GdipCreateRegionPath").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(path), address(region))

fun GdipCreateRegionPath(path: CValuesRef<*>?, region: CValuesRef<*>?): Int = memScoped { GdipCreateRegionPath(path?.getPointer(this), region?.getPointer(this)) }

fun GdipCreateRegionRgnData(regionData: CPointer<*>?, size: Int, region: CPointer<*>?): Int = proc(procs, 112, "gdiplus.dll", "GdipCreateRegionRgnData").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(regionData), size, address(region))

fun GdipCreateRegionRgnData(regionData: CValuesRef<*>?, size: Int, region: CValuesRef<*>?): Int = memScoped { GdipCreateRegionRgnData(regionData?.getPointer(this), size, region?.getPointer(this)) }

fun GdipCreateRegionHrgn(hRgn: CPointer<*>?, region: CPointer<*>?): Int = proc(procs, 113, "gdiplus.dll", "GdipCreateRegionHrgn").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hRgn), address(region))

fun GdipCreateRegionHrgn(hRgn: CValuesRef<*>?, region: CValuesRef<*>?): Int = memScoped { GdipCreateRegionHrgn(hRgn?.getPointer(this), region?.getPointer(this)) }

fun GdipCloneRegion(region: CPointer<*>?, cloneRegion: CPointer<*>?): Int = proc(procs, 114, "gdiplus.dll", "GdipCloneRegion").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(region), address(cloneRegion))

fun GdipCloneRegion(region: CValuesRef<*>?, cloneRegion: CValuesRef<*>?): Int = memScoped { GdipCloneRegion(region?.getPointer(this), cloneRegion?.getPointer(this)) }

fun GdipDeleteRegion(region: CPointer<*>?): Int = proc(procs, 115, "gdiplus.dll", "GdipDeleteRegion").toCPointer<CFunction<(Long) -> Int>>()!!(address(region))

fun GdipDeleteRegion(region: CValuesRef<*>?): Int = memScoped { GdipDeleteRegion(region?.getPointer(this)) }

fun GdipSetInfinite(region: CPointer<*>?): Int = proc(procs, 116, "gdiplus.dll", "GdipSetInfinite").toCPointer<CFunction<(Long) -> Int>>()!!(address(region))

fun GdipSetInfinite(region: CValuesRef<*>?): Int = memScoped { GdipSetInfinite(region?.getPointer(this)) }

fun GdipSetEmpty(region: CPointer<*>?): Int = proc(procs, 117, "gdiplus.dll", "GdipSetEmpty").toCPointer<CFunction<(Long) -> Int>>()!!(address(region))

fun GdipSetEmpty(region: CValuesRef<*>?): Int = memScoped { GdipSetEmpty(region?.getPointer(this)) }

fun GdipCombineRegionRect(region: CPointer<*>?, rect: CPointer<*>?, combineMode: Int): Int = proc(procs, 118, "gdiplus.dll", "GdipCombineRegionRect").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(region), address(rect), combineMode)

fun GdipCombineRegionRect(region: CValuesRef<*>?, rect: CValuesRef<*>?, combineMode: Int): Int = memScoped { GdipCombineRegionRect(region?.getPointer(this), rect?.getPointer(this), combineMode) }

fun GdipCombineRegionRectI(region: CPointer<*>?, rect: CPointer<*>?, combineMode: Int): Int = proc(procs, 119, "gdiplus.dll", "GdipCombineRegionRectI").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(region), address(rect), combineMode)

fun GdipCombineRegionRectI(region: CValuesRef<*>?, rect: CValuesRef<*>?, combineMode: Int): Int = memScoped { GdipCombineRegionRectI(region?.getPointer(this), rect?.getPointer(this), combineMode) }

fun GdipCombineRegionPath(region: CPointer<*>?, path: CPointer<*>?, combineMode: Int): Int = proc(procs, 120, "gdiplus.dll", "GdipCombineRegionPath").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(region), address(path), combineMode)

fun GdipCombineRegionPath(region: CValuesRef<*>?, path: CValuesRef<*>?, combineMode: Int): Int = memScoped { GdipCombineRegionPath(region?.getPointer(this), path?.getPointer(this), combineMode) }

fun GdipCombineRegionRegion(region: CPointer<*>?, region2: CPointer<*>?, combineMode: Int): Int = proc(procs, 121, "gdiplus.dll", "GdipCombineRegionRegion").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(region), address(region2), combineMode)

fun GdipCombineRegionRegion(region: CValuesRef<*>?, region2: CValuesRef<*>?, combineMode: Int): Int = memScoped { GdipCombineRegionRegion(region?.getPointer(this), region2?.getPointer(this), combineMode) }

fun GdipTranslateRegion(region: CPointer<*>?, dx: Float, dy: Float): Int = proc(procs, 122, "gdiplus.dll", "GdipTranslateRegion").toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(region), dx, dy)

fun GdipTranslateRegion(region: CValuesRef<*>?, dx: Float, dy: Float): Int = memScoped { GdipTranslateRegion(region?.getPointer(this), dx, dy) }

fun GdipTranslateRegionI(region: CPointer<*>?, dx: Int, dy: Int): Int = proc(procs, 123, "gdiplus.dll", "GdipTranslateRegionI").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(region), dx, dy)

fun GdipTranslateRegionI(region: CValuesRef<*>?, dx: Int, dy: Int): Int = memScoped { GdipTranslateRegionI(region?.getPointer(this), dx, dy) }

fun GdipTransformRegion(region: CPointer<*>?, matrix: CPointer<*>?): Int = proc(procs, 124, "gdiplus.dll", "GdipTransformRegion").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(region), address(matrix))

fun GdipTransformRegion(region: CValuesRef<*>?, matrix: CValuesRef<*>?): Int = memScoped { GdipTransformRegion(region?.getPointer(this), matrix?.getPointer(this)) }

fun GdipGetRegionBounds(region: CPointer<*>?, graphics: CPointer<*>?, rect: CPointer<*>?): Int = proc(procs, 125, "gdiplus.dll", "GdipGetRegionBounds").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(region), address(graphics), address(rect))

fun GdipGetRegionBounds(region: CValuesRef<*>?, graphics: CValuesRef<*>?, rect: CValuesRef<*>?): Int = memScoped { GdipGetRegionBounds(region?.getPointer(this), graphics?.getPointer(this), rect?.getPointer(this)) }

fun GdipGetRegionBoundsI(region: CPointer<*>?, graphics: CPointer<*>?, rect: CPointer<*>?): Int = proc(procs, 126, "gdiplus.dll", "GdipGetRegionBoundsI").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(region), address(graphics), address(rect))

fun GdipGetRegionBoundsI(region: CValuesRef<*>?, graphics: CValuesRef<*>?, rect: CValuesRef<*>?): Int = memScoped { GdipGetRegionBoundsI(region?.getPointer(this), graphics?.getPointer(this), rect?.getPointer(this)) }

fun GdipGetRegionHRgn(region: CPointer<*>?, graphics: CPointer<*>?, hRgn: CPointer<*>?): Int = proc(procs, 127, "gdiplus.dll", "GdipGetRegionHRgn").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(region), address(graphics), address(hRgn))

fun GdipGetRegionHRgn(region: CValuesRef<*>?, graphics: CValuesRef<*>?, hRgn: CValuesRef<*>?): Int = memScoped { GdipGetRegionHRgn(region?.getPointer(this), graphics?.getPointer(this), hRgn?.getPointer(this)) }

fun GdipIsEmptyRegion(region: CPointer<*>?, graphics: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 128, "gdiplus.dll", "GdipIsEmptyRegion").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(region), address(graphics), address(result))

fun GdipIsEmptyRegion(region: CValuesRef<*>?, graphics: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { GdipIsEmptyRegion(region?.getPointer(this), graphics?.getPointer(this), result?.getPointer(this)) }

fun GdipIsInfiniteRegion(region: CPointer<*>?, graphics: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 129, "gdiplus.dll", "GdipIsInfiniteRegion").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(region), address(graphics), address(result))

fun GdipIsInfiniteRegion(region: CValuesRef<*>?, graphics: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { GdipIsInfiniteRegion(region?.getPointer(this), graphics?.getPointer(this), result?.getPointer(this)) }

fun GdipIsEqualRegion(region: CPointer<*>?, region2: CPointer<*>?, graphics: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 130, "gdiplus.dll", "GdipIsEqualRegion").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(region), address(region2), address(graphics), address(result))

fun GdipIsEqualRegion(region: CValuesRef<*>?, region2: CValuesRef<*>?, graphics: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { GdipIsEqualRegion(region?.getPointer(this), region2?.getPointer(this), graphics?.getPointer(this), result?.getPointer(this)) }

fun GdipGetRegionDataSize(region: CPointer<*>?, bufferSize: CPointer<*>?): Int = proc(procs, 131, "gdiplus.dll", "GdipGetRegionDataSize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(region), address(bufferSize))

fun GdipGetRegionDataSize(region: CValuesRef<*>?, bufferSize: CValuesRef<*>?): Int = memScoped { GdipGetRegionDataSize(region?.getPointer(this), bufferSize?.getPointer(this)) }

fun GdipGetRegionData(region: CPointer<*>?, buffer: CPointer<*>?, bufferSize: UInt, sizeFilled: CPointer<*>?): Int = proc(procs, 132, "gdiplus.dll", "GdipGetRegionData").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(region), address(buffer), bufferSize.toInt(), address(sizeFilled))

fun GdipGetRegionData(region: CValuesRef<*>?, buffer: CValuesRef<*>?, bufferSize: UInt, sizeFilled: CValuesRef<*>?): Int = memScoped { GdipGetRegionData(region?.getPointer(this), buffer?.getPointer(this), bufferSize, sizeFilled?.getPointer(this)) }

fun GdipIsVisibleRegionPoint(region: CPointer<*>?, x: Float, y: Float, graphics: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 133, "gdiplus.dll", "GdipIsVisibleRegionPoint").toCPointer<CFunction<(Long, Float, Float, Long, Long) -> Int>>()!!(address(region), x, y, address(graphics), address(result))

fun GdipIsVisibleRegionPoint(region: CValuesRef<*>?, x: Float, y: Float, graphics: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { GdipIsVisibleRegionPoint(region?.getPointer(this), x, y, graphics?.getPointer(this), result?.getPointer(this)) }

fun GdipIsVisibleRegionPointI(region: CPointer<*>?, x: Int, y: Int, graphics: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 134, "gdiplus.dll", "GdipIsVisibleRegionPointI").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(region), x, y, address(graphics), address(result))

fun GdipIsVisibleRegionPointI(region: CValuesRef<*>?, x: Int, y: Int, graphics: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { GdipIsVisibleRegionPointI(region?.getPointer(this), x, y, graphics?.getPointer(this), result?.getPointer(this)) }

fun GdipIsVisibleRegionRect(region: CPointer<*>?, x: Float, y: Float, width: Float, height: Float, graphics: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 135, "gdiplus.dll", "GdipIsVisibleRegionRect").toCPointer<CFunction<(Long, Float, Float, Float, Float, Long, Long) -> Int>>()!!(address(region), x, y, width, height, address(graphics), address(result))

fun GdipIsVisibleRegionRect(region: CValuesRef<*>?, x: Float, y: Float, width: Float, height: Float, graphics: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { GdipIsVisibleRegionRect(region?.getPointer(this), x, y, width, height, graphics?.getPointer(this), result?.getPointer(this)) }

fun GdipIsVisibleRegionRectI(region: CPointer<*>?, x: Int, y: Int, width: Int, height: Int, graphics: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 136, "gdiplus.dll", "GdipIsVisibleRegionRectI").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(region), x, y, width, height, address(graphics), address(result))

fun GdipIsVisibleRegionRectI(region: CValuesRef<*>?, x: Int, y: Int, width: Int, height: Int, graphics: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { GdipIsVisibleRegionRectI(region?.getPointer(this), x, y, width, height, graphics?.getPointer(this), result?.getPointer(this)) }

fun GdipGetRegionScansCount(region: CPointer<*>?, count: CPointer<*>?, matrix: CPointer<*>?): Int = proc(procs, 137, "gdiplus.dll", "GdipGetRegionScansCount").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(region), address(count), address(matrix))

fun GdipGetRegionScansCount(region: CValuesRef<*>?, count: CValuesRef<*>?, matrix: CValuesRef<*>?): Int = memScoped { GdipGetRegionScansCount(region?.getPointer(this), count?.getPointer(this), matrix?.getPointer(this)) }

fun GdipGetRegionScans(region: CPointer<*>?, rects: CPointer<*>?, count: CPointer<*>?, matrix: CPointer<*>?): Int = proc(procs, 138, "gdiplus.dll", "GdipGetRegionScans").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(region), address(rects), address(count), address(matrix))

fun GdipGetRegionScans(region: CValuesRef<*>?, rects: CValuesRef<*>?, count: CValuesRef<*>?, matrix: CValuesRef<*>?): Int = memScoped { GdipGetRegionScans(region?.getPointer(this), rects?.getPointer(this), count?.getPointer(this), matrix?.getPointer(this)) }

fun GdipGetRegionScansI(region: CPointer<*>?, rects: CPointer<*>?, count: CPointer<*>?, matrix: CPointer<*>?): Int = proc(procs, 139, "gdiplus.dll", "GdipGetRegionScansI").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(region), address(rects), address(count), address(matrix))

fun GdipGetRegionScansI(region: CValuesRef<*>?, rects: CValuesRef<*>?, count: CValuesRef<*>?, matrix: CValuesRef<*>?): Int = memScoped { GdipGetRegionScansI(region?.getPointer(this), rects?.getPointer(this), count?.getPointer(this), matrix?.getPointer(this)) }

fun GdipCloneBrush(brush: CPointer<*>?, cloneBrush: CPointer<*>?): Int = proc(procs, 140, "gdiplus.dll", "GdipCloneBrush").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(cloneBrush))

fun GdipCloneBrush(brush: CValuesRef<*>?, cloneBrush: CValuesRef<*>?): Int = memScoped { GdipCloneBrush(brush?.getPointer(this), cloneBrush?.getPointer(this)) }

fun GdipDeleteBrush(brush: CPointer<*>?): Int = proc(procs, 141, "gdiplus.dll", "GdipDeleteBrush").toCPointer<CFunction<(Long) -> Int>>()!!(address(brush))

fun GdipDeleteBrush(brush: CValuesRef<*>?): Int = memScoped { GdipDeleteBrush(brush?.getPointer(this)) }

fun GdipGetBrushType(brush: CPointer<*>?, type: CPointer<*>?): Int = proc(procs, 142, "gdiplus.dll", "GdipGetBrushType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(type))

fun GdipGetBrushType(brush: CValuesRef<*>?, type: CValuesRef<*>?): Int = memScoped { GdipGetBrushType(brush?.getPointer(this), type?.getPointer(this)) }

fun GdipCreateHatchBrush(hatchstyle: Int, forecol: UInt, backcol: UInt, brush: CPointer<*>?): Int = proc(procs, 143, "gdiplus.dll", "GdipCreateHatchBrush").toCPointer<CFunction<(Int, Int, Int, Long) -> Int>>()!!(hatchstyle, forecol.toInt(), backcol.toInt(), address(brush))

fun GdipCreateHatchBrush(hatchstyle: Int, forecol: UInt, backcol: UInt, brush: CValuesRef<*>?): Int = memScoped { GdipCreateHatchBrush(hatchstyle, forecol, backcol, brush?.getPointer(this)) }

fun GdipGetHatchStyle(brush: CPointer<*>?, hatchstyle: CPointer<*>?): Int = proc(procs, 144, "gdiplus.dll", "GdipGetHatchStyle").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(hatchstyle))

fun GdipGetHatchStyle(brush: CValuesRef<*>?, hatchstyle: CValuesRef<*>?): Int = memScoped { GdipGetHatchStyle(brush?.getPointer(this), hatchstyle?.getPointer(this)) }

fun GdipGetHatchForegroundColor(brush: CPointer<*>?, forecol: CPointer<*>?): Int = proc(procs, 145, "gdiplus.dll", "GdipGetHatchForegroundColor").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(forecol))

fun GdipGetHatchForegroundColor(brush: CValuesRef<*>?, forecol: CValuesRef<*>?): Int = memScoped { GdipGetHatchForegroundColor(brush?.getPointer(this), forecol?.getPointer(this)) }

fun GdipGetHatchBackgroundColor(brush: CPointer<*>?, backcol: CPointer<*>?): Int = proc(procs, 146, "gdiplus.dll", "GdipGetHatchBackgroundColor").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(backcol))

fun GdipGetHatchBackgroundColor(brush: CValuesRef<*>?, backcol: CValuesRef<*>?): Int = memScoped { GdipGetHatchBackgroundColor(brush?.getPointer(this), backcol?.getPointer(this)) }

fun GdipCreateTexture(image: CPointer<*>?, wrapmode: Int, texture: CPointer<*>?): Int = proc(procs, 147, "gdiplus.dll", "GdipCreateTexture").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(image), wrapmode, address(texture))

fun GdipCreateTexture(image: CValuesRef<*>?, wrapmode: Int, texture: CValuesRef<*>?): Int = memScoped { GdipCreateTexture(image?.getPointer(this), wrapmode, texture?.getPointer(this)) }

fun GdipCreateTexture2(image: CPointer<*>?, wrapmode: Int, x: Float, y: Float, width: Float, height: Float, texture: CPointer<*>?): Int = proc(procs, 148, "gdiplus.dll", "GdipCreateTexture2").toCPointer<CFunction<(Long, Int, Float, Float, Float, Float, Long) -> Int>>()!!(address(image), wrapmode, x, y, width, height, address(texture))

fun GdipCreateTexture2(image: CValuesRef<*>?, wrapmode: Int, x: Float, y: Float, width: Float, height: Float, texture: CValuesRef<*>?): Int = memScoped { GdipCreateTexture2(image?.getPointer(this), wrapmode, x, y, width, height, texture?.getPointer(this)) }

fun GdipCreateTextureIA(image: CPointer<*>?, imageAttributes: CPointer<*>?, x: Float, y: Float, width: Float, height: Float, texture: CPointer<*>?): Int = proc(procs, 149, "gdiplus.dll", "GdipCreateTextureIA").toCPointer<CFunction<(Long, Long, Float, Float, Float, Float, Long) -> Int>>()!!(address(image), address(imageAttributes), x, y, width, height, address(texture))

fun GdipCreateTextureIA(image: CValuesRef<*>?, imageAttributes: CValuesRef<*>?, x: Float, y: Float, width: Float, height: Float, texture: CValuesRef<*>?): Int = memScoped { GdipCreateTextureIA(image?.getPointer(this), imageAttributes?.getPointer(this), x, y, width, height, texture?.getPointer(this)) }

fun GdipCreateTexture2I(image: CPointer<*>?, wrapmode: Int, x: Int, y: Int, width: Int, height: Int, texture: CPointer<*>?): Int = proc(procs, 150, "gdiplus.dll", "GdipCreateTexture2I").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(image), wrapmode, x, y, width, height, address(texture))

fun GdipCreateTexture2I(image: CValuesRef<*>?, wrapmode: Int, x: Int, y: Int, width: Int, height: Int, texture: CValuesRef<*>?): Int = memScoped { GdipCreateTexture2I(image?.getPointer(this), wrapmode, x, y, width, height, texture?.getPointer(this)) }

fun GdipCreateTextureIAI(image: CPointer<*>?, imageAttributes: CPointer<*>?, x: Int, y: Int, width: Int, height: Int, texture: CPointer<*>?): Int = proc(procs, 151, "gdiplus.dll", "GdipCreateTextureIAI").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(image), address(imageAttributes), x, y, width, height, address(texture))

fun GdipCreateTextureIAI(image: CValuesRef<*>?, imageAttributes: CValuesRef<*>?, x: Int, y: Int, width: Int, height: Int, texture: CValuesRef<*>?): Int = memScoped { GdipCreateTextureIAI(image?.getPointer(this), imageAttributes?.getPointer(this), x, y, width, height, texture?.getPointer(this)) }

fun GdipGetTextureTransform(brush: CPointer<*>?, matrix: CPointer<*>?): Int = proc(procs, 152, "gdiplus.dll", "GdipGetTextureTransform").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(matrix))

fun GdipGetTextureTransform(brush: CValuesRef<*>?, matrix: CValuesRef<*>?): Int = memScoped { GdipGetTextureTransform(brush?.getPointer(this), matrix?.getPointer(this)) }

fun GdipSetTextureTransform(brush: CPointer<*>?, matrix: CPointer<*>?): Int = proc(procs, 153, "gdiplus.dll", "GdipSetTextureTransform").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(matrix))

fun GdipSetTextureTransform(brush: CValuesRef<*>?, matrix: CValuesRef<*>?): Int = memScoped { GdipSetTextureTransform(brush?.getPointer(this), matrix?.getPointer(this)) }

fun GdipResetTextureTransform(brush: CPointer<*>?): Int = proc(procs, 154, "gdiplus.dll", "GdipResetTextureTransform").toCPointer<CFunction<(Long) -> Int>>()!!(address(brush))

fun GdipResetTextureTransform(brush: CValuesRef<*>?): Int = memScoped { GdipResetTextureTransform(brush?.getPointer(this)) }

fun GdipMultiplyTextureTransform(brush: CPointer<*>?, matrix: CPointer<*>?, order: Int): Int = proc(procs, 155, "gdiplus.dll", "GdipMultiplyTextureTransform").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(brush), address(matrix), order)

fun GdipMultiplyTextureTransform(brush: CValuesRef<*>?, matrix: CValuesRef<*>?, order: Int): Int = memScoped { GdipMultiplyTextureTransform(brush?.getPointer(this), matrix?.getPointer(this), order) }

fun GdipTranslateTextureTransform(brush: CPointer<*>?, dx: Float, dy: Float, order: Int): Int = proc(procs, 156, "gdiplus.dll", "GdipTranslateTextureTransform").toCPointer<CFunction<(Long, Float, Float, Int) -> Int>>()!!(address(brush), dx, dy, order)

fun GdipTranslateTextureTransform(brush: CValuesRef<*>?, dx: Float, dy: Float, order: Int): Int = memScoped { GdipTranslateTextureTransform(brush?.getPointer(this), dx, dy, order) }

fun GdipScaleTextureTransform(brush: CPointer<*>?, sx: Float, sy: Float, order: Int): Int = proc(procs, 157, "gdiplus.dll", "GdipScaleTextureTransform").toCPointer<CFunction<(Long, Float, Float, Int) -> Int>>()!!(address(brush), sx, sy, order)

fun GdipScaleTextureTransform(brush: CValuesRef<*>?, sx: Float, sy: Float, order: Int): Int = memScoped { GdipScaleTextureTransform(brush?.getPointer(this), sx, sy, order) }

fun GdipRotateTextureTransform(brush: CPointer<*>?, angle: Float, order: Int): Int = proc(procs, 158, "gdiplus.dll", "GdipRotateTextureTransform").toCPointer<CFunction<(Long, Float, Int) -> Int>>()!!(address(brush), angle, order)

fun GdipRotateTextureTransform(brush: CValuesRef<*>?, angle: Float, order: Int): Int = memScoped { GdipRotateTextureTransform(brush?.getPointer(this), angle, order) }

fun GdipSetTextureWrapMode(brush: CPointer<*>?, wrapmode: Int): Int = proc(procs, 159, "gdiplus.dll", "GdipSetTextureWrapMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(brush), wrapmode)

fun GdipSetTextureWrapMode(brush: CValuesRef<*>?, wrapmode: Int): Int = memScoped { GdipSetTextureWrapMode(brush?.getPointer(this), wrapmode) }

fun GdipGetTextureWrapMode(brush: CPointer<*>?, wrapmode: CPointer<*>?): Int = proc(procs, 160, "gdiplus.dll", "GdipGetTextureWrapMode").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(wrapmode))

fun GdipGetTextureWrapMode(brush: CValuesRef<*>?, wrapmode: CValuesRef<*>?): Int = memScoped { GdipGetTextureWrapMode(brush?.getPointer(this), wrapmode?.getPointer(this)) }

fun GdipGetTextureImage(brush: CPointer<*>?, image: CPointer<*>?): Int = proc(procs, 161, "gdiplus.dll", "GdipGetTextureImage").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(image))

fun GdipGetTextureImage(brush: CValuesRef<*>?, image: CValuesRef<*>?): Int = memScoped { GdipGetTextureImage(brush?.getPointer(this), image?.getPointer(this)) }

fun GdipCreateSolidFill(color: UInt, brush: CPointer<*>?): Int = proc(procs, 162, "gdiplus.dll", "GdipCreateSolidFill").toCPointer<CFunction<(Int, Long) -> Int>>()!!(color.toInt(), address(brush))

fun GdipCreateSolidFill(color: UInt, brush: CValuesRef<*>?): Int = memScoped { GdipCreateSolidFill(color, brush?.getPointer(this)) }

fun GdipSetSolidFillColor(brush: CPointer<*>?, color: UInt): Int = proc(procs, 163, "gdiplus.dll", "GdipSetSolidFillColor").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(brush), color.toInt())

fun GdipSetSolidFillColor(brush: CValuesRef<*>?, color: UInt): Int = memScoped { GdipSetSolidFillColor(brush?.getPointer(this), color) }

fun GdipGetSolidFillColor(brush: CPointer<*>?, color: CPointer<*>?): Int = proc(procs, 164, "gdiplus.dll", "GdipGetSolidFillColor").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(color))

fun GdipGetSolidFillColor(brush: CValuesRef<*>?, color: CValuesRef<*>?): Int = memScoped { GdipGetSolidFillColor(brush?.getPointer(this), color?.getPointer(this)) }

fun GdipCreateLineBrush(point1: CPointer<*>?, point2: CPointer<*>?, color1: UInt, color2: UInt, wrapMode: Int, lineGradient: CPointer<*>?): Int = proc(procs, 165, "gdiplus.dll", "GdipCreateLineBrush").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(point1), address(point2), color1.toInt(), color2.toInt(), wrapMode, address(lineGradient))

fun GdipCreateLineBrush(point1: CValuesRef<*>?, point2: CValuesRef<*>?, color1: UInt, color2: UInt, wrapMode: Int, lineGradient: CValuesRef<*>?): Int = memScoped { GdipCreateLineBrush(point1?.getPointer(this), point2?.getPointer(this), color1, color2, wrapMode, lineGradient?.getPointer(this)) }

fun GdipCreateLineBrushI(point1: CPointer<*>?, point2: CPointer<*>?, color1: UInt, color2: UInt, wrapMode: Int, lineGradient: CPointer<*>?): Int = proc(procs, 166, "gdiplus.dll", "GdipCreateLineBrushI").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(point1), address(point2), color1.toInt(), color2.toInt(), wrapMode, address(lineGradient))

fun GdipCreateLineBrushI(point1: CValuesRef<*>?, point2: CValuesRef<*>?, color1: UInt, color2: UInt, wrapMode: Int, lineGradient: CValuesRef<*>?): Int = memScoped { GdipCreateLineBrushI(point1?.getPointer(this), point2?.getPointer(this), color1, color2, wrapMode, lineGradient?.getPointer(this)) }

fun GdipCreateLineBrushFromRect(rect: CPointer<*>?, color1: UInt, color2: UInt, mode: Int, wrapMode: Int, lineGradient: CPointer<*>?): Int = proc(procs, 167, "gdiplus.dll", "GdipCreateLineBrushFromRect").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(rect), color1.toInt(), color2.toInt(), mode, wrapMode, address(lineGradient))

fun GdipCreateLineBrushFromRect(rect: CValuesRef<*>?, color1: UInt, color2: UInt, mode: Int, wrapMode: Int, lineGradient: CValuesRef<*>?): Int = memScoped { GdipCreateLineBrushFromRect(rect?.getPointer(this), color1, color2, mode, wrapMode, lineGradient?.getPointer(this)) }

fun GdipCreateLineBrushFromRectI(rect: CPointer<*>?, color1: UInt, color2: UInt, mode: Int, wrapMode: Int, lineGradient: CPointer<*>?): Int = proc(procs, 168, "gdiplus.dll", "GdipCreateLineBrushFromRectI").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(rect), color1.toInt(), color2.toInt(), mode, wrapMode, address(lineGradient))

fun GdipCreateLineBrushFromRectI(rect: CValuesRef<*>?, color1: UInt, color2: UInt, mode: Int, wrapMode: Int, lineGradient: CValuesRef<*>?): Int = memScoped { GdipCreateLineBrushFromRectI(rect?.getPointer(this), color1, color2, mode, wrapMode, lineGradient?.getPointer(this)) }

fun GdipCreateLineBrushFromRectWithAngle(rect: CPointer<*>?, color1: UInt, color2: UInt, angle: Float, isAngleScalable: Int, wrapMode: Int, lineGradient: CPointer<*>?): Int = proc(procs, 169, "gdiplus.dll", "GdipCreateLineBrushFromRectWithAngle").toCPointer<CFunction<(Long, Int, Int, Float, Int, Int, Long) -> Int>>()!!(address(rect), color1.toInt(), color2.toInt(), angle, isAngleScalable, wrapMode, address(lineGradient))

fun GdipCreateLineBrushFromRectWithAngle(rect: CValuesRef<*>?, color1: UInt, color2: UInt, angle: Float, isAngleScalable: Int, wrapMode: Int, lineGradient: CValuesRef<*>?): Int = memScoped { GdipCreateLineBrushFromRectWithAngle(rect?.getPointer(this), color1, color2, angle, isAngleScalable, wrapMode, lineGradient?.getPointer(this)) }

fun GdipCreateLineBrushFromRectWithAngleI(rect: CPointer<*>?, color1: UInt, color2: UInt, angle: Float, isAngleScalable: Int, wrapMode: Int, lineGradient: CPointer<*>?): Int = proc(procs, 170, "gdiplus.dll", "GdipCreateLineBrushFromRectWithAngleI").toCPointer<CFunction<(Long, Int, Int, Float, Int, Int, Long) -> Int>>()!!(address(rect), color1.toInt(), color2.toInt(), angle, isAngleScalable, wrapMode, address(lineGradient))

fun GdipCreateLineBrushFromRectWithAngleI(rect: CValuesRef<*>?, color1: UInt, color2: UInt, angle: Float, isAngleScalable: Int, wrapMode: Int, lineGradient: CValuesRef<*>?): Int = memScoped { GdipCreateLineBrushFromRectWithAngleI(rect?.getPointer(this), color1, color2, angle, isAngleScalable, wrapMode, lineGradient?.getPointer(this)) }

fun GdipSetLineColors(brush: CPointer<*>?, color1: UInt, color2: UInt): Int = proc(procs, 171, "gdiplus.dll", "GdipSetLineColors").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(brush), color1.toInt(), color2.toInt())

fun GdipSetLineColors(brush: CValuesRef<*>?, color1: UInt, color2: UInt): Int = memScoped { GdipSetLineColors(brush?.getPointer(this), color1, color2) }

fun GdipGetLineColors(brush: CPointer<*>?, colors: CPointer<*>?): Int = proc(procs, 172, "gdiplus.dll", "GdipGetLineColors").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(colors))

fun GdipGetLineColors(brush: CValuesRef<*>?, colors: CValuesRef<*>?): Int = memScoped { GdipGetLineColors(brush?.getPointer(this), colors?.getPointer(this)) }

fun GdipGetLineRect(brush: CPointer<*>?, rect: CPointer<*>?): Int = proc(procs, 173, "gdiplus.dll", "GdipGetLineRect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(rect))

fun GdipGetLineRect(brush: CValuesRef<*>?, rect: CValuesRef<*>?): Int = memScoped { GdipGetLineRect(brush?.getPointer(this), rect?.getPointer(this)) }

fun GdipGetLineRectI(brush: CPointer<*>?, rect: CPointer<*>?): Int = proc(procs, 174, "gdiplus.dll", "GdipGetLineRectI").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(rect))

fun GdipGetLineRectI(brush: CValuesRef<*>?, rect: CValuesRef<*>?): Int = memScoped { GdipGetLineRectI(brush?.getPointer(this), rect?.getPointer(this)) }

fun GdipSetLineGammaCorrection(brush: CPointer<*>?, useGammaCorrection: Int): Int = proc(procs, 175, "gdiplus.dll", "GdipSetLineGammaCorrection").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(brush), useGammaCorrection)

fun GdipSetLineGammaCorrection(brush: CValuesRef<*>?, useGammaCorrection: Int): Int = memScoped { GdipSetLineGammaCorrection(brush?.getPointer(this), useGammaCorrection) }

fun GdipGetLineGammaCorrection(brush: CPointer<*>?, useGammaCorrection: CPointer<*>?): Int = proc(procs, 176, "gdiplus.dll", "GdipGetLineGammaCorrection").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(useGammaCorrection))

fun GdipGetLineGammaCorrection(brush: CValuesRef<*>?, useGammaCorrection: CValuesRef<*>?): Int = memScoped { GdipGetLineGammaCorrection(brush?.getPointer(this), useGammaCorrection?.getPointer(this)) }

fun GdipGetLineBlendCount(brush: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 177, "gdiplus.dll", "GdipGetLineBlendCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(count))

fun GdipGetLineBlendCount(brush: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GdipGetLineBlendCount(brush?.getPointer(this), count?.getPointer(this)) }

fun GdipGetLineBlend(brush: CPointer<*>?, blend: CPointer<*>?, positions: CPointer<*>?, count: Int): Int = proc(procs, 178, "gdiplus.dll", "GdipGetLineBlend").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(brush), address(blend), address(positions), count)

fun GdipGetLineBlend(brush: CValuesRef<*>?, blend: CValuesRef<*>?, positions: CValuesRef<*>?, count: Int): Int = memScoped { GdipGetLineBlend(brush?.getPointer(this), blend?.getPointer(this), positions?.getPointer(this), count) }

fun GdipSetLineBlend(brush: CPointer<*>?, blend: CPointer<*>?, positions: CPointer<*>?, count: Int): Int = proc(procs, 179, "gdiplus.dll", "GdipSetLineBlend").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(brush), address(blend), address(positions), count)

fun GdipSetLineBlend(brush: CValuesRef<*>?, blend: CValuesRef<*>?, positions: CValuesRef<*>?, count: Int): Int = memScoped { GdipSetLineBlend(brush?.getPointer(this), blend?.getPointer(this), positions?.getPointer(this), count) }

fun GdipGetLinePresetBlendCount(brush: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 180, "gdiplus.dll", "GdipGetLinePresetBlendCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(count))

fun GdipGetLinePresetBlendCount(brush: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GdipGetLinePresetBlendCount(brush?.getPointer(this), count?.getPointer(this)) }

fun GdipGetLinePresetBlend(brush: CPointer<*>?, blend: CPointer<*>?, positions: CPointer<*>?, count: Int): Int = proc(procs, 181, "gdiplus.dll", "GdipGetLinePresetBlend").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(brush), address(blend), address(positions), count)

fun GdipGetLinePresetBlend(brush: CValuesRef<*>?, blend: CValuesRef<*>?, positions: CValuesRef<*>?, count: Int): Int = memScoped { GdipGetLinePresetBlend(brush?.getPointer(this), blend?.getPointer(this), positions?.getPointer(this), count) }

fun GdipSetLinePresetBlend(brush: CPointer<*>?, blend: CPointer<*>?, positions: CPointer<*>?, count: Int): Int = proc(procs, 182, "gdiplus.dll", "GdipSetLinePresetBlend").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(brush), address(blend), address(positions), count)

fun GdipSetLinePresetBlend(brush: CValuesRef<*>?, blend: CValuesRef<*>?, positions: CValuesRef<*>?, count: Int): Int = memScoped { GdipSetLinePresetBlend(brush?.getPointer(this), blend?.getPointer(this), positions?.getPointer(this), count) }

fun GdipSetLineSigmaBlend(brush: CPointer<*>?, focus: Float, scale: Float): Int = proc(procs, 183, "gdiplus.dll", "GdipSetLineSigmaBlend").toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(brush), focus, scale)

fun GdipSetLineSigmaBlend(brush: CValuesRef<*>?, focus: Float, scale: Float): Int = memScoped { GdipSetLineSigmaBlend(brush?.getPointer(this), focus, scale) }

fun GdipSetLineLinearBlend(brush: CPointer<*>?, focus: Float, scale: Float): Int = proc(procs, 184, "gdiplus.dll", "GdipSetLineLinearBlend").toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(brush), focus, scale)

fun GdipSetLineLinearBlend(brush: CValuesRef<*>?, focus: Float, scale: Float): Int = memScoped { GdipSetLineLinearBlend(brush?.getPointer(this), focus, scale) }

fun GdipSetLineWrapMode(brush: CPointer<*>?, wrapmode: Int): Int = proc(procs, 185, "gdiplus.dll", "GdipSetLineWrapMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(brush), wrapmode)

fun GdipSetLineWrapMode(brush: CValuesRef<*>?, wrapmode: Int): Int = memScoped { GdipSetLineWrapMode(brush?.getPointer(this), wrapmode) }

fun GdipGetLineWrapMode(brush: CPointer<*>?, wrapmode: CPointer<*>?): Int = proc(procs, 186, "gdiplus.dll", "GdipGetLineWrapMode").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(wrapmode))

fun GdipGetLineWrapMode(brush: CValuesRef<*>?, wrapmode: CValuesRef<*>?): Int = memScoped { GdipGetLineWrapMode(brush?.getPointer(this), wrapmode?.getPointer(this)) }

fun GdipGetLineTransform(brush: CPointer<*>?, matrix: CPointer<*>?): Int = proc(procs, 187, "gdiplus.dll", "GdipGetLineTransform").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(matrix))

fun GdipGetLineTransform(brush: CValuesRef<*>?, matrix: CValuesRef<*>?): Int = memScoped { GdipGetLineTransform(brush?.getPointer(this), matrix?.getPointer(this)) }

fun GdipSetLineTransform(brush: CPointer<*>?, matrix: CPointer<*>?): Int = proc(procs, 188, "gdiplus.dll", "GdipSetLineTransform").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(matrix))

fun GdipSetLineTransform(brush: CValuesRef<*>?, matrix: CValuesRef<*>?): Int = memScoped { GdipSetLineTransform(brush?.getPointer(this), matrix?.getPointer(this)) }

fun GdipResetLineTransform(brush: CPointer<*>?): Int = proc(procs, 189, "gdiplus.dll", "GdipResetLineTransform").toCPointer<CFunction<(Long) -> Int>>()!!(address(brush))

fun GdipResetLineTransform(brush: CValuesRef<*>?): Int = memScoped { GdipResetLineTransform(brush?.getPointer(this)) }

fun GdipMultiplyLineTransform(brush: CPointer<*>?, matrix: CPointer<*>?, order: Int): Int = proc(procs, 190, "gdiplus.dll", "GdipMultiplyLineTransform").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(brush), address(matrix), order)

fun GdipMultiplyLineTransform(brush: CValuesRef<*>?, matrix: CValuesRef<*>?, order: Int): Int = memScoped { GdipMultiplyLineTransform(brush?.getPointer(this), matrix?.getPointer(this), order) }

fun GdipTranslateLineTransform(brush: CPointer<*>?, dx: Float, dy: Float, order: Int): Int = proc(procs, 191, "gdiplus.dll", "GdipTranslateLineTransform").toCPointer<CFunction<(Long, Float, Float, Int) -> Int>>()!!(address(brush), dx, dy, order)

fun GdipTranslateLineTransform(brush: CValuesRef<*>?, dx: Float, dy: Float, order: Int): Int = memScoped { GdipTranslateLineTransform(brush?.getPointer(this), dx, dy, order) }

fun GdipScaleLineTransform(brush: CPointer<*>?, sx: Float, sy: Float, order: Int): Int = proc(procs, 192, "gdiplus.dll", "GdipScaleLineTransform").toCPointer<CFunction<(Long, Float, Float, Int) -> Int>>()!!(address(brush), sx, sy, order)

fun GdipScaleLineTransform(brush: CValuesRef<*>?, sx: Float, sy: Float, order: Int): Int = memScoped { GdipScaleLineTransform(brush?.getPointer(this), sx, sy, order) }

fun GdipRotateLineTransform(brush: CPointer<*>?, angle: Float, order: Int): Int = proc(procs, 193, "gdiplus.dll", "GdipRotateLineTransform").toCPointer<CFunction<(Long, Float, Int) -> Int>>()!!(address(brush), angle, order)

fun GdipRotateLineTransform(brush: CValuesRef<*>?, angle: Float, order: Int): Int = memScoped { GdipRotateLineTransform(brush?.getPointer(this), angle, order) }

fun GdipCreatePathGradient(points: CPointer<*>?, count: Int, wrapMode: Int, polyGradient: CPointer<*>?): Int = proc(procs, 194, "gdiplus.dll", "GdipCreatePathGradient").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(points), count, wrapMode, address(polyGradient))

fun GdipCreatePathGradient(points: CValuesRef<*>?, count: Int, wrapMode: Int, polyGradient: CValuesRef<*>?): Int = memScoped { GdipCreatePathGradient(points?.getPointer(this), count, wrapMode, polyGradient?.getPointer(this)) }

fun GdipCreatePathGradientI(points: CPointer<*>?, count: Int, wrapMode: Int, polyGradient: CPointer<*>?): Int = proc(procs, 195, "gdiplus.dll", "GdipCreatePathGradientI").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(points), count, wrapMode, address(polyGradient))

fun GdipCreatePathGradientI(points: CValuesRef<*>?, count: Int, wrapMode: Int, polyGradient: CValuesRef<*>?): Int = memScoped { GdipCreatePathGradientI(points?.getPointer(this), count, wrapMode, polyGradient?.getPointer(this)) }

fun GdipCreatePathGradientFromPath(path: CPointer<*>?, polyGradient: CPointer<*>?): Int = proc(procs, 196, "gdiplus.dll", "GdipCreatePathGradientFromPath").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(path), address(polyGradient))

fun GdipCreatePathGradientFromPath(path: CValuesRef<*>?, polyGradient: CValuesRef<*>?): Int = memScoped { GdipCreatePathGradientFromPath(path?.getPointer(this), polyGradient?.getPointer(this)) }

fun GdipGetPathGradientCenterColor(brush: CPointer<*>?, colors: CPointer<*>?): Int = proc(procs, 197, "gdiplus.dll", "GdipGetPathGradientCenterColor").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(colors))

fun GdipGetPathGradientCenterColor(brush: CValuesRef<*>?, colors: CValuesRef<*>?): Int = memScoped { GdipGetPathGradientCenterColor(brush?.getPointer(this), colors?.getPointer(this)) }

fun GdipSetPathGradientCenterColor(brush: CPointer<*>?, colors: UInt): Int = proc(procs, 198, "gdiplus.dll", "GdipSetPathGradientCenterColor").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(brush), colors.toInt())

fun GdipSetPathGradientCenterColor(brush: CValuesRef<*>?, colors: UInt): Int = memScoped { GdipSetPathGradientCenterColor(brush?.getPointer(this), colors) }

fun GdipGetPathGradientSurroundColorsWithCount(brush: CPointer<*>?, color: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 199, "gdiplus.dll", "GdipGetPathGradientSurroundColorsWithCount").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(brush), address(color), address(count))

fun GdipGetPathGradientSurroundColorsWithCount(brush: CValuesRef<*>?, color: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GdipGetPathGradientSurroundColorsWithCount(brush?.getPointer(this), color?.getPointer(this), count?.getPointer(this)) }

fun GdipSetPathGradientSurroundColorsWithCount(brush: CPointer<*>?, color: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 200, "gdiplus.dll", "GdipSetPathGradientSurroundColorsWithCount").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(brush), address(color), address(count))

fun GdipSetPathGradientSurroundColorsWithCount(brush: CValuesRef<*>?, color: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GdipSetPathGradientSurroundColorsWithCount(brush?.getPointer(this), color?.getPointer(this), count?.getPointer(this)) }

fun GdipGetPathGradientPath(brush: CPointer<*>?, path: CPointer<*>?): Int = proc(procs, 201, "gdiplus.dll", "GdipGetPathGradientPath").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(path))

fun GdipGetPathGradientPath(brush: CValuesRef<*>?, path: CValuesRef<*>?): Int = memScoped { GdipGetPathGradientPath(brush?.getPointer(this), path?.getPointer(this)) }

fun GdipSetPathGradientPath(brush: CPointer<*>?, path: CPointer<*>?): Int = proc(procs, 202, "gdiplus.dll", "GdipSetPathGradientPath").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(path))

fun GdipSetPathGradientPath(brush: CValuesRef<*>?, path: CValuesRef<*>?): Int = memScoped { GdipSetPathGradientPath(brush?.getPointer(this), path?.getPointer(this)) }

fun GdipGetPathGradientCenterPoint(brush: CPointer<*>?, points: CPointer<*>?): Int = proc(procs, 203, "gdiplus.dll", "GdipGetPathGradientCenterPoint").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(points))

fun GdipGetPathGradientCenterPoint(brush: CValuesRef<*>?, points: CValuesRef<*>?): Int = memScoped { GdipGetPathGradientCenterPoint(brush?.getPointer(this), points?.getPointer(this)) }

fun GdipGetPathGradientCenterPointI(brush: CPointer<*>?, points: CPointer<*>?): Int = proc(procs, 204, "gdiplus.dll", "GdipGetPathGradientCenterPointI").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(points))

fun GdipGetPathGradientCenterPointI(brush: CValuesRef<*>?, points: CValuesRef<*>?): Int = memScoped { GdipGetPathGradientCenterPointI(brush?.getPointer(this), points?.getPointer(this)) }

fun GdipSetPathGradientCenterPoint(brush: CPointer<*>?, points: CPointer<*>?): Int = proc(procs, 205, "gdiplus.dll", "GdipSetPathGradientCenterPoint").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(points))

fun GdipSetPathGradientCenterPoint(brush: CValuesRef<*>?, points: CValuesRef<*>?): Int = memScoped { GdipSetPathGradientCenterPoint(brush?.getPointer(this), points?.getPointer(this)) }

fun GdipSetPathGradientCenterPointI(brush: CPointer<*>?, points: CPointer<*>?): Int = proc(procs, 206, "gdiplus.dll", "GdipSetPathGradientCenterPointI").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(points))

fun GdipSetPathGradientCenterPointI(brush: CValuesRef<*>?, points: CValuesRef<*>?): Int = memScoped { GdipSetPathGradientCenterPointI(brush?.getPointer(this), points?.getPointer(this)) }

fun GdipGetPathGradientRect(brush: CPointer<*>?, rect: CPointer<*>?): Int = proc(procs, 207, "gdiplus.dll", "GdipGetPathGradientRect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(rect))

fun GdipGetPathGradientRect(brush: CValuesRef<*>?, rect: CValuesRef<*>?): Int = memScoped { GdipGetPathGradientRect(brush?.getPointer(this), rect?.getPointer(this)) }

fun GdipGetPathGradientRectI(brush: CPointer<*>?, rect: CPointer<*>?): Int = proc(procs, 208, "gdiplus.dll", "GdipGetPathGradientRectI").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(rect))

fun GdipGetPathGradientRectI(brush: CValuesRef<*>?, rect: CValuesRef<*>?): Int = memScoped { GdipGetPathGradientRectI(brush?.getPointer(this), rect?.getPointer(this)) }

fun GdipGetPathGradientPointCount(brush: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 209, "gdiplus.dll", "GdipGetPathGradientPointCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(count))

fun GdipGetPathGradientPointCount(brush: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GdipGetPathGradientPointCount(brush?.getPointer(this), count?.getPointer(this)) }

fun GdipGetPathGradientSurroundColorCount(brush: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 210, "gdiplus.dll", "GdipGetPathGradientSurroundColorCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(count))

fun GdipGetPathGradientSurroundColorCount(brush: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GdipGetPathGradientSurroundColorCount(brush?.getPointer(this), count?.getPointer(this)) }

fun GdipSetPathGradientGammaCorrection(brush: CPointer<*>?, useGammaCorrection: Int): Int = proc(procs, 211, "gdiplus.dll", "GdipSetPathGradientGammaCorrection").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(brush), useGammaCorrection)

fun GdipSetPathGradientGammaCorrection(brush: CValuesRef<*>?, useGammaCorrection: Int): Int = memScoped { GdipSetPathGradientGammaCorrection(brush?.getPointer(this), useGammaCorrection) }

fun GdipGetPathGradientGammaCorrection(brush: CPointer<*>?, useGammaCorrection: CPointer<*>?): Int = proc(procs, 212, "gdiplus.dll", "GdipGetPathGradientGammaCorrection").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(useGammaCorrection))

fun GdipGetPathGradientGammaCorrection(brush: CValuesRef<*>?, useGammaCorrection: CValuesRef<*>?): Int = memScoped { GdipGetPathGradientGammaCorrection(brush?.getPointer(this), useGammaCorrection?.getPointer(this)) }

fun GdipGetPathGradientBlendCount(brush: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 213, "gdiplus.dll", "GdipGetPathGradientBlendCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(count))

fun GdipGetPathGradientBlendCount(brush: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GdipGetPathGradientBlendCount(brush?.getPointer(this), count?.getPointer(this)) }

fun GdipGetPathGradientBlend(brush: CPointer<*>?, blend: CPointer<*>?, positions: CPointer<*>?, count: Int): Int = proc(procs, 214, "gdiplus.dll", "GdipGetPathGradientBlend").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(brush), address(blend), address(positions), count)

fun GdipGetPathGradientBlend(brush: CValuesRef<*>?, blend: CValuesRef<*>?, positions: CValuesRef<*>?, count: Int): Int = memScoped { GdipGetPathGradientBlend(brush?.getPointer(this), blend?.getPointer(this), positions?.getPointer(this), count) }

fun GdipSetPathGradientBlend(brush: CPointer<*>?, blend: CPointer<*>?, positions: CPointer<*>?, count: Int): Int = proc(procs, 215, "gdiplus.dll", "GdipSetPathGradientBlend").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(brush), address(blend), address(positions), count)

fun GdipSetPathGradientBlend(brush: CValuesRef<*>?, blend: CValuesRef<*>?, positions: CValuesRef<*>?, count: Int): Int = memScoped { GdipSetPathGradientBlend(brush?.getPointer(this), blend?.getPointer(this), positions?.getPointer(this), count) }

fun GdipGetPathGradientPresetBlendCount(brush: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 216, "gdiplus.dll", "GdipGetPathGradientPresetBlendCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(count))

fun GdipGetPathGradientPresetBlendCount(brush: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GdipGetPathGradientPresetBlendCount(brush?.getPointer(this), count?.getPointer(this)) }

fun GdipGetPathGradientPresetBlend(brush: CPointer<*>?, blend: CPointer<*>?, positions: CPointer<*>?, count: Int): Int = proc(procs, 217, "gdiplus.dll", "GdipGetPathGradientPresetBlend").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(brush), address(blend), address(positions), count)

fun GdipGetPathGradientPresetBlend(brush: CValuesRef<*>?, blend: CValuesRef<*>?, positions: CValuesRef<*>?, count: Int): Int = memScoped { GdipGetPathGradientPresetBlend(brush?.getPointer(this), blend?.getPointer(this), positions?.getPointer(this), count) }

fun GdipSetPathGradientPresetBlend(brush: CPointer<*>?, blend: CPointer<*>?, positions: CPointer<*>?, count: Int): Int = proc(procs, 218, "gdiplus.dll", "GdipSetPathGradientPresetBlend").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(brush), address(blend), address(positions), count)

fun GdipSetPathGradientPresetBlend(brush: CValuesRef<*>?, blend: CValuesRef<*>?, positions: CValuesRef<*>?, count: Int): Int = memScoped { GdipSetPathGradientPresetBlend(brush?.getPointer(this), blend?.getPointer(this), positions?.getPointer(this), count) }

fun GdipSetPathGradientSigmaBlend(brush: CPointer<*>?, focus: Float, scale: Float): Int = proc(procs, 219, "gdiplus.dll", "GdipSetPathGradientSigmaBlend").toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(brush), focus, scale)

fun GdipSetPathGradientSigmaBlend(brush: CValuesRef<*>?, focus: Float, scale: Float): Int = memScoped { GdipSetPathGradientSigmaBlend(brush?.getPointer(this), focus, scale) }

fun GdipSetPathGradientLinearBlend(brush: CPointer<*>?, focus: Float, scale: Float): Int = proc(procs, 220, "gdiplus.dll", "GdipSetPathGradientLinearBlend").toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(brush), focus, scale)

fun GdipSetPathGradientLinearBlend(brush: CValuesRef<*>?, focus: Float, scale: Float): Int = memScoped { GdipSetPathGradientLinearBlend(brush?.getPointer(this), focus, scale) }

fun GdipGetPathGradientWrapMode(brush: CPointer<*>?, wrapmode: CPointer<*>?): Int = proc(procs, 221, "gdiplus.dll", "GdipGetPathGradientWrapMode").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(wrapmode))

fun GdipGetPathGradientWrapMode(brush: CValuesRef<*>?, wrapmode: CValuesRef<*>?): Int = memScoped { GdipGetPathGradientWrapMode(brush?.getPointer(this), wrapmode?.getPointer(this)) }

fun GdipSetPathGradientWrapMode(brush: CPointer<*>?, wrapmode: Int): Int = proc(procs, 222, "gdiplus.dll", "GdipSetPathGradientWrapMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(brush), wrapmode)

fun GdipSetPathGradientWrapMode(brush: CValuesRef<*>?, wrapmode: Int): Int = memScoped { GdipSetPathGradientWrapMode(brush?.getPointer(this), wrapmode) }

fun GdipGetPathGradientTransform(brush: CPointer<*>?, matrix: CPointer<*>?): Int = proc(procs, 223, "gdiplus.dll", "GdipGetPathGradientTransform").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(matrix))

fun GdipGetPathGradientTransform(brush: CValuesRef<*>?, matrix: CValuesRef<*>?): Int = memScoped { GdipGetPathGradientTransform(brush?.getPointer(this), matrix?.getPointer(this)) }

fun GdipSetPathGradientTransform(brush: CPointer<*>?, matrix: CPointer<*>?): Int = proc(procs, 224, "gdiplus.dll", "GdipSetPathGradientTransform").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(brush), address(matrix))

fun GdipSetPathGradientTransform(brush: CValuesRef<*>?, matrix: CValuesRef<*>?): Int = memScoped { GdipSetPathGradientTransform(brush?.getPointer(this), matrix?.getPointer(this)) }

fun GdipResetPathGradientTransform(brush: CPointer<*>?): Int = proc(procs, 225, "gdiplus.dll", "GdipResetPathGradientTransform").toCPointer<CFunction<(Long) -> Int>>()!!(address(brush))

fun GdipResetPathGradientTransform(brush: CValuesRef<*>?): Int = memScoped { GdipResetPathGradientTransform(brush?.getPointer(this)) }

fun GdipMultiplyPathGradientTransform(brush: CPointer<*>?, matrix: CPointer<*>?, order: Int): Int = proc(procs, 226, "gdiplus.dll", "GdipMultiplyPathGradientTransform").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(brush), address(matrix), order)

fun GdipMultiplyPathGradientTransform(brush: CValuesRef<*>?, matrix: CValuesRef<*>?, order: Int): Int = memScoped { GdipMultiplyPathGradientTransform(brush?.getPointer(this), matrix?.getPointer(this), order) }

fun GdipTranslatePathGradientTransform(brush: CPointer<*>?, dx: Float, dy: Float, order: Int): Int = proc(procs, 227, "gdiplus.dll", "GdipTranslatePathGradientTransform").toCPointer<CFunction<(Long, Float, Float, Int) -> Int>>()!!(address(brush), dx, dy, order)

fun GdipTranslatePathGradientTransform(brush: CValuesRef<*>?, dx: Float, dy: Float, order: Int): Int = memScoped { GdipTranslatePathGradientTransform(brush?.getPointer(this), dx, dy, order) }

fun GdipScalePathGradientTransform(brush: CPointer<*>?, sx: Float, sy: Float, order: Int): Int = proc(procs, 228, "gdiplus.dll", "GdipScalePathGradientTransform").toCPointer<CFunction<(Long, Float, Float, Int) -> Int>>()!!(address(brush), sx, sy, order)

fun GdipScalePathGradientTransform(brush: CValuesRef<*>?, sx: Float, sy: Float, order: Int): Int = memScoped { GdipScalePathGradientTransform(brush?.getPointer(this), sx, sy, order) }

fun GdipRotatePathGradientTransform(brush: CPointer<*>?, angle: Float, order: Int): Int = proc(procs, 229, "gdiplus.dll", "GdipRotatePathGradientTransform").toCPointer<CFunction<(Long, Float, Int) -> Int>>()!!(address(brush), angle, order)

fun GdipRotatePathGradientTransform(brush: CValuesRef<*>?, angle: Float, order: Int): Int = memScoped { GdipRotatePathGradientTransform(brush?.getPointer(this), angle, order) }

fun GdipGetPathGradientFocusScales(brush: CPointer<*>?, xScale: CPointer<*>?, yScale: CPointer<*>?): Int = proc(procs, 230, "gdiplus.dll", "GdipGetPathGradientFocusScales").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(brush), address(xScale), address(yScale))

fun GdipGetPathGradientFocusScales(brush: CValuesRef<*>?, xScale: CValuesRef<*>?, yScale: CValuesRef<*>?): Int = memScoped { GdipGetPathGradientFocusScales(brush?.getPointer(this), xScale?.getPointer(this), yScale?.getPointer(this)) }

fun GdipSetPathGradientFocusScales(brush: CPointer<*>?, xScale: Float, yScale: Float): Int = proc(procs, 231, "gdiplus.dll", "GdipSetPathGradientFocusScales").toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(brush), xScale, yScale)

fun GdipSetPathGradientFocusScales(brush: CValuesRef<*>?, xScale: Float, yScale: Float): Int = memScoped { GdipSetPathGradientFocusScales(brush?.getPointer(this), xScale, yScale) }

fun GdipCreatePen1(color: UInt, width: Float, unit: Int, pen: CPointer<*>?): Int = proc(procs, 232, "gdiplus.dll", "GdipCreatePen1").toCPointer<CFunction<(Int, Float, Int, Long) -> Int>>()!!(color.toInt(), width, unit, address(pen))

fun GdipCreatePen1(color: UInt, width: Float, unit: Int, pen: CValuesRef<*>?): Int = memScoped { GdipCreatePen1(color, width, unit, pen?.getPointer(this)) }

fun GdipCreatePen2(brush: CPointer<*>?, width: Float, unit: Int, pen: CPointer<*>?): Int = proc(procs, 233, "gdiplus.dll", "GdipCreatePen2").toCPointer<CFunction<(Long, Float, Int, Long) -> Int>>()!!(address(brush), width, unit, address(pen))

fun GdipCreatePen2(brush: CValuesRef<*>?, width: Float, unit: Int, pen: CValuesRef<*>?): Int = memScoped { GdipCreatePen2(brush?.getPointer(this), width, unit, pen?.getPointer(this)) }

fun GdipClonePen(pen: CPointer<*>?, clonepen: CPointer<*>?): Int = proc(procs, 234, "gdiplus.dll", "GdipClonePen").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(clonepen))

fun GdipClonePen(pen: CValuesRef<*>?, clonepen: CValuesRef<*>?): Int = memScoped { GdipClonePen(pen?.getPointer(this), clonepen?.getPointer(this)) }

fun GdipDeletePen(pen: CPointer<*>?): Int = proc(procs, 235, "gdiplus.dll", "GdipDeletePen").toCPointer<CFunction<(Long) -> Int>>()!!(address(pen))

fun GdipDeletePen(pen: CValuesRef<*>?): Int = memScoped { GdipDeletePen(pen?.getPointer(this)) }

fun GdipSetPenWidth(pen: CPointer<*>?, width: Float): Int = proc(procs, 236, "gdiplus.dll", "GdipSetPenWidth").toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(pen), width)

fun GdipSetPenWidth(pen: CValuesRef<*>?, width: Float): Int = memScoped { GdipSetPenWidth(pen?.getPointer(this), width) }

fun GdipGetPenWidth(pen: CPointer<*>?, width: CPointer<*>?): Int = proc(procs, 237, "gdiplus.dll", "GdipGetPenWidth").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(width))

fun GdipGetPenWidth(pen: CValuesRef<*>?, width: CValuesRef<*>?): Int = memScoped { GdipGetPenWidth(pen?.getPointer(this), width?.getPointer(this)) }

fun GdipSetPenUnit(pen: CPointer<*>?, unit: Int): Int = proc(procs, 238, "gdiplus.dll", "GdipSetPenUnit").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pen), unit)

fun GdipSetPenUnit(pen: CValuesRef<*>?, unit: Int): Int = memScoped { GdipSetPenUnit(pen?.getPointer(this), unit) }

fun GdipGetPenUnit(pen: CPointer<*>?, unit: CPointer<*>?): Int = proc(procs, 239, "gdiplus.dll", "GdipGetPenUnit").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(unit))

fun GdipGetPenUnit(pen: CValuesRef<*>?, unit: CValuesRef<*>?): Int = memScoped { GdipGetPenUnit(pen?.getPointer(this), unit?.getPointer(this)) }

fun GdipSetPenLineCap197819(pen: CPointer<*>?, startCap: Int, endCap: Int, dashCap: Int): Int = proc(procs, 240, "gdiplus.dll", "GdipSetPenLineCap197819").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(pen), startCap, endCap, dashCap)

fun GdipSetPenLineCap197819(pen: CValuesRef<*>?, startCap: Int, endCap: Int, dashCap: Int): Int = memScoped { GdipSetPenLineCap197819(pen?.getPointer(this), startCap, endCap, dashCap) }

fun GdipSetPenStartCap(pen: CPointer<*>?, startCap: Int): Int = proc(procs, 241, "gdiplus.dll", "GdipSetPenStartCap").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pen), startCap)

fun GdipSetPenStartCap(pen: CValuesRef<*>?, startCap: Int): Int = memScoped { GdipSetPenStartCap(pen?.getPointer(this), startCap) }

fun GdipSetPenEndCap(pen: CPointer<*>?, endCap: Int): Int = proc(procs, 242, "gdiplus.dll", "GdipSetPenEndCap").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pen), endCap)

fun GdipSetPenEndCap(pen: CValuesRef<*>?, endCap: Int): Int = memScoped { GdipSetPenEndCap(pen?.getPointer(this), endCap) }

fun GdipSetPenDashCap197819(pen: CPointer<*>?, dashCap: Int): Int = proc(procs, 243, "gdiplus.dll", "GdipSetPenDashCap197819").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pen), dashCap)

fun GdipSetPenDashCap197819(pen: CValuesRef<*>?, dashCap: Int): Int = memScoped { GdipSetPenDashCap197819(pen?.getPointer(this), dashCap) }

fun GdipGetPenStartCap(pen: CPointer<*>?, startCap: CPointer<*>?): Int = proc(procs, 244, "gdiplus.dll", "GdipGetPenStartCap").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(startCap))

fun GdipGetPenStartCap(pen: CValuesRef<*>?, startCap: CValuesRef<*>?): Int = memScoped { GdipGetPenStartCap(pen?.getPointer(this), startCap?.getPointer(this)) }

fun GdipGetPenEndCap(pen: CPointer<*>?, endCap: CPointer<*>?): Int = proc(procs, 245, "gdiplus.dll", "GdipGetPenEndCap").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(endCap))

fun GdipGetPenEndCap(pen: CValuesRef<*>?, endCap: CValuesRef<*>?): Int = memScoped { GdipGetPenEndCap(pen?.getPointer(this), endCap?.getPointer(this)) }

fun GdipGetPenDashCap197819(pen: CPointer<*>?, dashCap: CPointer<*>?): Int = proc(procs, 246, "gdiplus.dll", "GdipGetPenDashCap197819").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(dashCap))

fun GdipGetPenDashCap197819(pen: CValuesRef<*>?, dashCap: CValuesRef<*>?): Int = memScoped { GdipGetPenDashCap197819(pen?.getPointer(this), dashCap?.getPointer(this)) }

fun GdipSetPenLineJoin(pen: CPointer<*>?, lineJoin: Int): Int = proc(procs, 247, "gdiplus.dll", "GdipSetPenLineJoin").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pen), lineJoin)

fun GdipSetPenLineJoin(pen: CValuesRef<*>?, lineJoin: Int): Int = memScoped { GdipSetPenLineJoin(pen?.getPointer(this), lineJoin) }

fun GdipGetPenLineJoin(pen: CPointer<*>?, lineJoin: CPointer<*>?): Int = proc(procs, 248, "gdiplus.dll", "GdipGetPenLineJoin").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(lineJoin))

fun GdipGetPenLineJoin(pen: CValuesRef<*>?, lineJoin: CValuesRef<*>?): Int = memScoped { GdipGetPenLineJoin(pen?.getPointer(this), lineJoin?.getPointer(this)) }

fun GdipSetPenCustomStartCap(pen: CPointer<*>?, customCap: CPointer<*>?): Int = proc(procs, 249, "gdiplus.dll", "GdipSetPenCustomStartCap").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(customCap))

fun GdipSetPenCustomStartCap(pen: CValuesRef<*>?, customCap: CValuesRef<*>?): Int = memScoped { GdipSetPenCustomStartCap(pen?.getPointer(this), customCap?.getPointer(this)) }

fun GdipGetPenCustomStartCap(pen: CPointer<*>?, customCap: CPointer<*>?): Int = proc(procs, 250, "gdiplus.dll", "GdipGetPenCustomStartCap").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(customCap))

fun GdipGetPenCustomStartCap(pen: CValuesRef<*>?, customCap: CValuesRef<*>?): Int = memScoped { GdipGetPenCustomStartCap(pen?.getPointer(this), customCap?.getPointer(this)) }

fun GdipSetPenCustomEndCap(pen: CPointer<*>?, customCap: CPointer<*>?): Int = proc(procs, 251, "gdiplus.dll", "GdipSetPenCustomEndCap").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(customCap))

fun GdipSetPenCustomEndCap(pen: CValuesRef<*>?, customCap: CValuesRef<*>?): Int = memScoped { GdipSetPenCustomEndCap(pen?.getPointer(this), customCap?.getPointer(this)) }

fun GdipGetPenCustomEndCap(pen: CPointer<*>?, customCap: CPointer<*>?): Int = proc(procs, 252, "gdiplus.dll", "GdipGetPenCustomEndCap").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(customCap))

fun GdipGetPenCustomEndCap(pen: CValuesRef<*>?, customCap: CValuesRef<*>?): Int = memScoped { GdipGetPenCustomEndCap(pen?.getPointer(this), customCap?.getPointer(this)) }

fun GdipSetPenMiterLimit(pen: CPointer<*>?, miterLimit: Float): Int = proc(procs, 253, "gdiplus.dll", "GdipSetPenMiterLimit").toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(pen), miterLimit)

fun GdipSetPenMiterLimit(pen: CValuesRef<*>?, miterLimit: Float): Int = memScoped { GdipSetPenMiterLimit(pen?.getPointer(this), miterLimit) }

fun GdipGetPenMiterLimit(pen: CPointer<*>?, miterLimit: CPointer<*>?): Int = proc(procs, 254, "gdiplus.dll", "GdipGetPenMiterLimit").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(miterLimit))

fun GdipGetPenMiterLimit(pen: CValuesRef<*>?, miterLimit: CValuesRef<*>?): Int = memScoped { GdipGetPenMiterLimit(pen?.getPointer(this), miterLimit?.getPointer(this)) }

fun GdipSetPenMode(pen: CPointer<*>?, penMode: Int): Int = proc(procs, 255, "gdiplus.dll", "GdipSetPenMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pen), penMode)

fun GdipSetPenMode(pen: CValuesRef<*>?, penMode: Int): Int = memScoped { GdipSetPenMode(pen?.getPointer(this), penMode) }

fun GdipGetPenMode(pen: CPointer<*>?, penMode: CPointer<*>?): Int = proc(procs, 256, "gdiplus.dll", "GdipGetPenMode").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(penMode))

fun GdipGetPenMode(pen: CValuesRef<*>?, penMode: CValuesRef<*>?): Int = memScoped { GdipGetPenMode(pen?.getPointer(this), penMode?.getPointer(this)) }

fun GdipSetPenTransform(pen: CPointer<*>?, matrix: CPointer<*>?): Int = proc(procs, 257, "gdiplus.dll", "GdipSetPenTransform").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(matrix))

fun GdipSetPenTransform(pen: CValuesRef<*>?, matrix: CValuesRef<*>?): Int = memScoped { GdipSetPenTransform(pen?.getPointer(this), matrix?.getPointer(this)) }

fun GdipGetPenTransform(pen: CPointer<*>?, matrix: CPointer<*>?): Int = proc(procs, 258, "gdiplus.dll", "GdipGetPenTransform").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(matrix))

fun GdipGetPenTransform(pen: CValuesRef<*>?, matrix: CValuesRef<*>?): Int = memScoped { GdipGetPenTransform(pen?.getPointer(this), matrix?.getPointer(this)) }

fun GdipResetPenTransform(pen: CPointer<*>?): Int = proc(procs, 259, "gdiplus.dll", "GdipResetPenTransform").toCPointer<CFunction<(Long) -> Int>>()!!(address(pen))

fun GdipResetPenTransform(pen: CValuesRef<*>?): Int = memScoped { GdipResetPenTransform(pen?.getPointer(this)) }

fun GdipMultiplyPenTransform(pen: CPointer<*>?, matrix: CPointer<*>?, order: Int): Int = proc(procs, 260, "gdiplus.dll", "GdipMultiplyPenTransform").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pen), address(matrix), order)

fun GdipMultiplyPenTransform(pen: CValuesRef<*>?, matrix: CValuesRef<*>?, order: Int): Int = memScoped { GdipMultiplyPenTransform(pen?.getPointer(this), matrix?.getPointer(this), order) }

fun GdipTranslatePenTransform(pen: CPointer<*>?, dx: Float, dy: Float, order: Int): Int = proc(procs, 261, "gdiplus.dll", "GdipTranslatePenTransform").toCPointer<CFunction<(Long, Float, Float, Int) -> Int>>()!!(address(pen), dx, dy, order)

fun GdipTranslatePenTransform(pen: CValuesRef<*>?, dx: Float, dy: Float, order: Int): Int = memScoped { GdipTranslatePenTransform(pen?.getPointer(this), dx, dy, order) }

fun GdipScalePenTransform(pen: CPointer<*>?, sx: Float, sy: Float, order: Int): Int = proc(procs, 262, "gdiplus.dll", "GdipScalePenTransform").toCPointer<CFunction<(Long, Float, Float, Int) -> Int>>()!!(address(pen), sx, sy, order)

fun GdipScalePenTransform(pen: CValuesRef<*>?, sx: Float, sy: Float, order: Int): Int = memScoped { GdipScalePenTransform(pen?.getPointer(this), sx, sy, order) }

fun GdipRotatePenTransform(pen: CPointer<*>?, angle: Float, order: Int): Int = proc(procs, 263, "gdiplus.dll", "GdipRotatePenTransform").toCPointer<CFunction<(Long, Float, Int) -> Int>>()!!(address(pen), angle, order)

fun GdipRotatePenTransform(pen: CValuesRef<*>?, angle: Float, order: Int): Int = memScoped { GdipRotatePenTransform(pen?.getPointer(this), angle, order) }

fun GdipSetPenColor(pen: CPointer<*>?, argb: UInt): Int = proc(procs, 264, "gdiplus.dll", "GdipSetPenColor").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pen), argb.toInt())

fun GdipSetPenColor(pen: CValuesRef<*>?, argb: UInt): Int = memScoped { GdipSetPenColor(pen?.getPointer(this), argb) }

fun GdipGetPenColor(pen: CPointer<*>?, argb: CPointer<*>?): Int = proc(procs, 265, "gdiplus.dll", "GdipGetPenColor").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(argb))

fun GdipGetPenColor(pen: CValuesRef<*>?, argb: CValuesRef<*>?): Int = memScoped { GdipGetPenColor(pen?.getPointer(this), argb?.getPointer(this)) }

fun GdipSetPenBrushFill(pen: CPointer<*>?, brush: CPointer<*>?): Int = proc(procs, 266, "gdiplus.dll", "GdipSetPenBrushFill").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(brush))

fun GdipSetPenBrushFill(pen: CValuesRef<*>?, brush: CValuesRef<*>?): Int = memScoped { GdipSetPenBrushFill(pen?.getPointer(this), brush?.getPointer(this)) }

fun GdipGetPenBrushFill(pen: CPointer<*>?, brush: CPointer<*>?): Int = proc(procs, 267, "gdiplus.dll", "GdipGetPenBrushFill").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(brush))

fun GdipGetPenBrushFill(pen: CValuesRef<*>?, brush: CValuesRef<*>?): Int = memScoped { GdipGetPenBrushFill(pen?.getPointer(this), brush?.getPointer(this)) }

fun GdipGetPenFillType(pen: CPointer<*>?, type: CPointer<*>?): Int = proc(procs, 268, "gdiplus.dll", "GdipGetPenFillType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(type))

fun GdipGetPenFillType(pen: CValuesRef<*>?, type: CValuesRef<*>?): Int = memScoped { GdipGetPenFillType(pen?.getPointer(this), type?.getPointer(this)) }

fun GdipGetPenDashStyle(pen: CPointer<*>?, dashstyle: CPointer<*>?): Int = proc(procs, 269, "gdiplus.dll", "GdipGetPenDashStyle").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(dashstyle))

fun GdipGetPenDashStyle(pen: CValuesRef<*>?, dashstyle: CValuesRef<*>?): Int = memScoped { GdipGetPenDashStyle(pen?.getPointer(this), dashstyle?.getPointer(this)) }

fun GdipSetPenDashStyle(pen: CPointer<*>?, dashstyle: Int): Int = proc(procs, 270, "gdiplus.dll", "GdipSetPenDashStyle").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pen), dashstyle)

fun GdipSetPenDashStyle(pen: CValuesRef<*>?, dashstyle: Int): Int = memScoped { GdipSetPenDashStyle(pen?.getPointer(this), dashstyle) }

fun GdipGetPenDashOffset(pen: CPointer<*>?, offset: CPointer<*>?): Int = proc(procs, 271, "gdiplus.dll", "GdipGetPenDashOffset").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(offset))

fun GdipGetPenDashOffset(pen: CValuesRef<*>?, offset: CValuesRef<*>?): Int = memScoped { GdipGetPenDashOffset(pen?.getPointer(this), offset?.getPointer(this)) }

fun GdipSetPenDashOffset(pen: CPointer<*>?, offset: Float): Int = proc(procs, 272, "gdiplus.dll", "GdipSetPenDashOffset").toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(pen), offset)

fun GdipSetPenDashOffset(pen: CValuesRef<*>?, offset: Float): Int = memScoped { GdipSetPenDashOffset(pen?.getPointer(this), offset) }

fun GdipGetPenDashCount(pen: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 273, "gdiplus.dll", "GdipGetPenDashCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(count))

fun GdipGetPenDashCount(pen: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GdipGetPenDashCount(pen?.getPointer(this), count?.getPointer(this)) }

fun GdipSetPenDashArray(pen: CPointer<*>?, dash: CPointer<*>?, count: Int): Int = proc(procs, 274, "gdiplus.dll", "GdipSetPenDashArray").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pen), address(dash), count)

fun GdipSetPenDashArray(pen: CValuesRef<*>?, dash: CValuesRef<*>?, count: Int): Int = memScoped { GdipSetPenDashArray(pen?.getPointer(this), dash?.getPointer(this), count) }

fun GdipGetPenDashArray(pen: CPointer<*>?, dash: CPointer<*>?, count: Int): Int = proc(procs, 275, "gdiplus.dll", "GdipGetPenDashArray").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pen), address(dash), count)

fun GdipGetPenDashArray(pen: CValuesRef<*>?, dash: CValuesRef<*>?, count: Int): Int = memScoped { GdipGetPenDashArray(pen?.getPointer(this), dash?.getPointer(this), count) }

fun GdipGetPenCompoundCount(pen: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 276, "gdiplus.dll", "GdipGetPenCompoundCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pen), address(count))

fun GdipGetPenCompoundCount(pen: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GdipGetPenCompoundCount(pen?.getPointer(this), count?.getPointer(this)) }

fun GdipSetPenCompoundArray(pen: CPointer<*>?, dash: CPointer<*>?, count: Int): Int = proc(procs, 277, "gdiplus.dll", "GdipSetPenCompoundArray").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pen), address(dash), count)

fun GdipSetPenCompoundArray(pen: CValuesRef<*>?, dash: CValuesRef<*>?, count: Int): Int = memScoped { GdipSetPenCompoundArray(pen?.getPointer(this), dash?.getPointer(this), count) }

fun GdipGetPenCompoundArray(pen: CPointer<*>?, dash: CPointer<*>?, count: Int): Int = proc(procs, 278, "gdiplus.dll", "GdipGetPenCompoundArray").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pen), address(dash), count)

fun GdipGetPenCompoundArray(pen: CValuesRef<*>?, dash: CValuesRef<*>?, count: Int): Int = memScoped { GdipGetPenCompoundArray(pen?.getPointer(this), dash?.getPointer(this), count) }

fun GdipCreateCustomLineCap(fillPath: CPointer<*>?, strokePath: CPointer<*>?, baseCap: Int, baseInset: Float, customCap: CPointer<*>?): Int = proc(procs, 279, "gdiplus.dll", "GdipCreateCustomLineCap").toCPointer<CFunction<(Long, Long, Int, Float, Long) -> Int>>()!!(address(fillPath), address(strokePath), baseCap, baseInset, address(customCap))

fun GdipCreateCustomLineCap(fillPath: CValuesRef<*>?, strokePath: CValuesRef<*>?, baseCap: Int, baseInset: Float, customCap: CValuesRef<*>?): Int = memScoped { GdipCreateCustomLineCap(fillPath?.getPointer(this), strokePath?.getPointer(this), baseCap, baseInset, customCap?.getPointer(this)) }

fun GdipDeleteCustomLineCap(customCap: CPointer<*>?): Int = proc(procs, 280, "gdiplus.dll", "GdipDeleteCustomLineCap").toCPointer<CFunction<(Long) -> Int>>()!!(address(customCap))

fun GdipDeleteCustomLineCap(customCap: CValuesRef<*>?): Int = memScoped { GdipDeleteCustomLineCap(customCap?.getPointer(this)) }

fun GdipCloneCustomLineCap(customCap: CPointer<*>?, clonedCap: CPointer<*>?): Int = proc(procs, 281, "gdiplus.dll", "GdipCloneCustomLineCap").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(customCap), address(clonedCap))

fun GdipCloneCustomLineCap(customCap: CValuesRef<*>?, clonedCap: CValuesRef<*>?): Int = memScoped { GdipCloneCustomLineCap(customCap?.getPointer(this), clonedCap?.getPointer(this)) }

fun GdipGetCustomLineCapType(customCap: CPointer<*>?, capType: CPointer<*>?): Int = proc(procs, 282, "gdiplus.dll", "GdipGetCustomLineCapType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(customCap), address(capType))

fun GdipGetCustomLineCapType(customCap: CValuesRef<*>?, capType: CValuesRef<*>?): Int = memScoped { GdipGetCustomLineCapType(customCap?.getPointer(this), capType?.getPointer(this)) }

fun GdipSetCustomLineCapStrokeCaps(customCap: CPointer<*>?, startCap: Int, endCap: Int): Int = proc(procs, 283, "gdiplus.dll", "GdipSetCustomLineCapStrokeCaps").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(customCap), startCap, endCap)

fun GdipSetCustomLineCapStrokeCaps(customCap: CValuesRef<*>?, startCap: Int, endCap: Int): Int = memScoped { GdipSetCustomLineCapStrokeCaps(customCap?.getPointer(this), startCap, endCap) }

fun GdipGetCustomLineCapStrokeCaps(customCap: CPointer<*>?, startCap: CPointer<*>?, endCap: CPointer<*>?): Int = proc(procs, 284, "gdiplus.dll", "GdipGetCustomLineCapStrokeCaps").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(customCap), address(startCap), address(endCap))

fun GdipGetCustomLineCapStrokeCaps(customCap: CValuesRef<*>?, startCap: CValuesRef<*>?, endCap: CValuesRef<*>?): Int = memScoped { GdipGetCustomLineCapStrokeCaps(customCap?.getPointer(this), startCap?.getPointer(this), endCap?.getPointer(this)) }

fun GdipSetCustomLineCapStrokeJoin(customCap: CPointer<*>?, lineJoin: Int): Int = proc(procs, 285, "gdiplus.dll", "GdipSetCustomLineCapStrokeJoin").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(customCap), lineJoin)

fun GdipSetCustomLineCapStrokeJoin(customCap: CValuesRef<*>?, lineJoin: Int): Int = memScoped { GdipSetCustomLineCapStrokeJoin(customCap?.getPointer(this), lineJoin) }

fun GdipGetCustomLineCapStrokeJoin(customCap: CPointer<*>?, lineJoin: CPointer<*>?): Int = proc(procs, 286, "gdiplus.dll", "GdipGetCustomLineCapStrokeJoin").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(customCap), address(lineJoin))

fun GdipGetCustomLineCapStrokeJoin(customCap: CValuesRef<*>?, lineJoin: CValuesRef<*>?): Int = memScoped { GdipGetCustomLineCapStrokeJoin(customCap?.getPointer(this), lineJoin?.getPointer(this)) }

fun GdipSetCustomLineCapBaseCap(customCap: CPointer<*>?, baseCap: Int): Int = proc(procs, 287, "gdiplus.dll", "GdipSetCustomLineCapBaseCap").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(customCap), baseCap)

fun GdipSetCustomLineCapBaseCap(customCap: CValuesRef<*>?, baseCap: Int): Int = memScoped { GdipSetCustomLineCapBaseCap(customCap?.getPointer(this), baseCap) }

fun GdipGetCustomLineCapBaseCap(customCap: CPointer<*>?, baseCap: CPointer<*>?): Int = proc(procs, 288, "gdiplus.dll", "GdipGetCustomLineCapBaseCap").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(customCap), address(baseCap))

fun GdipGetCustomLineCapBaseCap(customCap: CValuesRef<*>?, baseCap: CValuesRef<*>?): Int = memScoped { GdipGetCustomLineCapBaseCap(customCap?.getPointer(this), baseCap?.getPointer(this)) }

fun GdipSetCustomLineCapBaseInset(customCap: CPointer<*>?, inset: Float): Int = proc(procs, 289, "gdiplus.dll", "GdipSetCustomLineCapBaseInset").toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(customCap), inset)

fun GdipSetCustomLineCapBaseInset(customCap: CValuesRef<*>?, inset: Float): Int = memScoped { GdipSetCustomLineCapBaseInset(customCap?.getPointer(this), inset) }

fun GdipGetCustomLineCapBaseInset(customCap: CPointer<*>?, inset: CPointer<*>?): Int = proc(procs, 290, "gdiplus.dll", "GdipGetCustomLineCapBaseInset").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(customCap), address(inset))

fun GdipGetCustomLineCapBaseInset(customCap: CValuesRef<*>?, inset: CValuesRef<*>?): Int = memScoped { GdipGetCustomLineCapBaseInset(customCap?.getPointer(this), inset?.getPointer(this)) }

fun GdipSetCustomLineCapWidthScale(customCap: CPointer<*>?, widthScale: Float): Int = proc(procs, 291, "gdiplus.dll", "GdipSetCustomLineCapWidthScale").toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(customCap), widthScale)

fun GdipSetCustomLineCapWidthScale(customCap: CValuesRef<*>?, widthScale: Float): Int = memScoped { GdipSetCustomLineCapWidthScale(customCap?.getPointer(this), widthScale) }

fun GdipGetCustomLineCapWidthScale(customCap: CPointer<*>?, widthScale: CPointer<*>?): Int = proc(procs, 292, "gdiplus.dll", "GdipGetCustomLineCapWidthScale").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(customCap), address(widthScale))

fun GdipGetCustomLineCapWidthScale(customCap: CValuesRef<*>?, widthScale: CValuesRef<*>?): Int = memScoped { GdipGetCustomLineCapWidthScale(customCap?.getPointer(this), widthScale?.getPointer(this)) }

fun GdipCreateAdjustableArrowCap(height: Float, width: Float, isFilled: Int, cap: CPointer<*>?): Int = proc(procs, 293, "gdiplus.dll", "GdipCreateAdjustableArrowCap").toCPointer<CFunction<(Float, Float, Int, Long) -> Int>>()!!(height, width, isFilled, address(cap))

fun GdipCreateAdjustableArrowCap(height: Float, width: Float, isFilled: Int, cap: CValuesRef<*>?): Int = memScoped { GdipCreateAdjustableArrowCap(height, width, isFilled, cap?.getPointer(this)) }

fun GdipSetAdjustableArrowCapHeight(cap: CPointer<*>?, height: Float): Int = proc(procs, 294, "gdiplus.dll", "GdipSetAdjustableArrowCapHeight").toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(cap), height)

fun GdipSetAdjustableArrowCapHeight(cap: CValuesRef<*>?, height: Float): Int = memScoped { GdipSetAdjustableArrowCapHeight(cap?.getPointer(this), height) }

fun GdipGetAdjustableArrowCapHeight(cap: CPointer<*>?, height: CPointer<*>?): Int = proc(procs, 295, "gdiplus.dll", "GdipGetAdjustableArrowCapHeight").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(cap), address(height))

fun GdipGetAdjustableArrowCapHeight(cap: CValuesRef<*>?, height: CValuesRef<*>?): Int = memScoped { GdipGetAdjustableArrowCapHeight(cap?.getPointer(this), height?.getPointer(this)) }

fun GdipSetAdjustableArrowCapWidth(cap: CPointer<*>?, width: Float): Int = proc(procs, 296, "gdiplus.dll", "GdipSetAdjustableArrowCapWidth").toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(cap), width)

fun GdipSetAdjustableArrowCapWidth(cap: CValuesRef<*>?, width: Float): Int = memScoped { GdipSetAdjustableArrowCapWidth(cap?.getPointer(this), width) }

fun GdipGetAdjustableArrowCapWidth(cap: CPointer<*>?, width: CPointer<*>?): Int = proc(procs, 297, "gdiplus.dll", "GdipGetAdjustableArrowCapWidth").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(cap), address(width))

fun GdipGetAdjustableArrowCapWidth(cap: CValuesRef<*>?, width: CValuesRef<*>?): Int = memScoped { GdipGetAdjustableArrowCapWidth(cap?.getPointer(this), width?.getPointer(this)) }

fun GdipSetAdjustableArrowCapMiddleInset(cap: CPointer<*>?, middleInset: Float): Int = proc(procs, 298, "gdiplus.dll", "GdipSetAdjustableArrowCapMiddleInset").toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(cap), middleInset)

fun GdipSetAdjustableArrowCapMiddleInset(cap: CValuesRef<*>?, middleInset: Float): Int = memScoped { GdipSetAdjustableArrowCapMiddleInset(cap?.getPointer(this), middleInset) }

fun GdipGetAdjustableArrowCapMiddleInset(cap: CPointer<*>?, middleInset: CPointer<*>?): Int = proc(procs, 299, "gdiplus.dll", "GdipGetAdjustableArrowCapMiddleInset").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(cap), address(middleInset))

fun GdipGetAdjustableArrowCapMiddleInset(cap: CValuesRef<*>?, middleInset: CValuesRef<*>?): Int = memScoped { GdipGetAdjustableArrowCapMiddleInset(cap?.getPointer(this), middleInset?.getPointer(this)) }

fun GdipSetAdjustableArrowCapFillState(cap: CPointer<*>?, fillState: Int): Int = proc(procs, 300, "gdiplus.dll", "GdipSetAdjustableArrowCapFillState").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(cap), fillState)

fun GdipSetAdjustableArrowCapFillState(cap: CValuesRef<*>?, fillState: Int): Int = memScoped { GdipSetAdjustableArrowCapFillState(cap?.getPointer(this), fillState) }

fun GdipGetAdjustableArrowCapFillState(cap: CPointer<*>?, fillState: CPointer<*>?): Int = proc(procs, 301, "gdiplus.dll", "GdipGetAdjustableArrowCapFillState").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(cap), address(fillState))

fun GdipGetAdjustableArrowCapFillState(cap: CValuesRef<*>?, fillState: CValuesRef<*>?): Int = memScoped { GdipGetAdjustableArrowCapFillState(cap?.getPointer(this), fillState?.getPointer(this)) }

fun GdipLoadImageFromStream(stream: CPointer<*>?, image: CPointer<*>?): Int = proc(procs, 302, "gdiplus.dll", "GdipLoadImageFromStream").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(stream), address(image))

fun GdipLoadImageFromStream(stream: CValuesRef<*>?, image: CValuesRef<*>?): Int = memScoped { GdipLoadImageFromStream(stream?.getPointer(this), image?.getPointer(this)) }

fun GdipLoadImageFromFile(filename: CPointer<*>?, image: CPointer<*>?): Int = proc(procs, 303, "gdiplus.dll", "GdipLoadImageFromFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(filename), address(image))

fun GdipLoadImageFromFile(filename: CValuesRef<*>?, image: CValuesRef<*>?): Int = memScoped { GdipLoadImageFromFile(filename?.getPointer(this), image?.getPointer(this)) }

fun GdipLoadImageFromStreamICM(stream: CPointer<*>?, image: CPointer<*>?): Int = proc(procs, 304, "gdiplus.dll", "GdipLoadImageFromStreamICM").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(stream), address(image))

fun GdipLoadImageFromStreamICM(stream: CValuesRef<*>?, image: CValuesRef<*>?): Int = memScoped { GdipLoadImageFromStreamICM(stream?.getPointer(this), image?.getPointer(this)) }

fun GdipLoadImageFromFileICM(filename: CPointer<*>?, image: CPointer<*>?): Int = proc(procs, 305, "gdiplus.dll", "GdipLoadImageFromFileICM").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(filename), address(image))

fun GdipLoadImageFromFileICM(filename: CValuesRef<*>?, image: CValuesRef<*>?): Int = memScoped { GdipLoadImageFromFileICM(filename?.getPointer(this), image?.getPointer(this)) }

fun GdipCloneImage(image: CPointer<*>?, cloneImage: CPointer<*>?): Int = proc(procs, 306, "gdiplus.dll", "GdipCloneImage").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(cloneImage))

fun GdipCloneImage(image: CValuesRef<*>?, cloneImage: CValuesRef<*>?): Int = memScoped { GdipCloneImage(image?.getPointer(this), cloneImage?.getPointer(this)) }

fun GdipDisposeImage(image: CPointer<*>?): Int = proc(procs, 307, "gdiplus.dll", "GdipDisposeImage").toCPointer<CFunction<(Long) -> Int>>()!!(address(image))

fun GdipDisposeImage(image: CValuesRef<*>?): Int = memScoped { GdipDisposeImage(image?.getPointer(this)) }

fun GdipSaveImageToFile(image: CPointer<*>?, filename: CPointer<*>?, clsidEncoder: CPointer<*>?, encoderParams: CPointer<*>?): Int = proc(procs, 308, "gdiplus.dll", "GdipSaveImageToFile").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(image), address(filename), address(clsidEncoder), address(encoderParams))

fun GdipSaveImageToFile(image: CValuesRef<*>?, filename: CValuesRef<*>?, clsidEncoder: CValuesRef<*>?, encoderParams: CValuesRef<*>?): Int = memScoped { GdipSaveImageToFile(image?.getPointer(this), filename?.getPointer(this), clsidEncoder?.getPointer(this), encoderParams?.getPointer(this)) }

fun GdipSaveImageToStream(image: CPointer<*>?, stream: CPointer<*>?, clsidEncoder: CPointer<*>?, encoderParams: CPointer<*>?): Int = proc(procs, 309, "gdiplus.dll", "GdipSaveImageToStream").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(image), address(stream), address(clsidEncoder), address(encoderParams))

fun GdipSaveImageToStream(image: CValuesRef<*>?, stream: CValuesRef<*>?, clsidEncoder: CValuesRef<*>?, encoderParams: CValuesRef<*>?): Int = memScoped { GdipSaveImageToStream(image?.getPointer(this), stream?.getPointer(this), clsidEncoder?.getPointer(this), encoderParams?.getPointer(this)) }

fun GdipSaveAdd(image: CPointer<*>?, encoderParams: CPointer<*>?): Int = proc(procs, 310, "gdiplus.dll", "GdipSaveAdd").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(encoderParams))

fun GdipSaveAdd(image: CValuesRef<*>?, encoderParams: CValuesRef<*>?): Int = memScoped { GdipSaveAdd(image?.getPointer(this), encoderParams?.getPointer(this)) }

fun GdipSaveAddImage(image: CPointer<*>?, newImage: CPointer<*>?, encoderParams: CPointer<*>?): Int = proc(procs, 311, "gdiplus.dll", "GdipSaveAddImage").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(image), address(newImage), address(encoderParams))

fun GdipSaveAddImage(image: CValuesRef<*>?, newImage: CValuesRef<*>?, encoderParams: CValuesRef<*>?): Int = memScoped { GdipSaveAddImage(image?.getPointer(this), newImage?.getPointer(this), encoderParams?.getPointer(this)) }

fun GdipGetImageGraphicsContext(image: CPointer<*>?, graphics: CPointer<*>?): Int = proc(procs, 312, "gdiplus.dll", "GdipGetImageGraphicsContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(graphics))

fun GdipGetImageGraphicsContext(image: CValuesRef<*>?, graphics: CValuesRef<*>?): Int = memScoped { GdipGetImageGraphicsContext(image?.getPointer(this), graphics?.getPointer(this)) }

fun GdipGetImageBounds(image: CPointer<*>?, srcRect: CPointer<*>?, srcUnit: CPointer<*>?): Int = proc(procs, 313, "gdiplus.dll", "GdipGetImageBounds").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(image), address(srcRect), address(srcUnit))

fun GdipGetImageBounds(image: CValuesRef<*>?, srcRect: CValuesRef<*>?, srcUnit: CValuesRef<*>?): Int = memScoped { GdipGetImageBounds(image?.getPointer(this), srcRect?.getPointer(this), srcUnit?.getPointer(this)) }

fun GdipGetImageDimension(image: CPointer<*>?, width: CPointer<*>?, height: CPointer<*>?): Int = proc(procs, 314, "gdiplus.dll", "GdipGetImageDimension").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(image), address(width), address(height))

fun GdipGetImageDimension(image: CValuesRef<*>?, width: CValuesRef<*>?, height: CValuesRef<*>?): Int = memScoped { GdipGetImageDimension(image?.getPointer(this), width?.getPointer(this), height?.getPointer(this)) }

fun GdipGetImageType(image: CPointer<*>?, type: CPointer<*>?): Int = proc(procs, 315, "gdiplus.dll", "GdipGetImageType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(type))

fun GdipGetImageType(image: CValuesRef<*>?, type: CValuesRef<*>?): Int = memScoped { GdipGetImageType(image?.getPointer(this), type?.getPointer(this)) }

fun GdipGetImageWidth(image: CPointer<*>?, width: CPointer<*>?): Int = proc(procs, 316, "gdiplus.dll", "GdipGetImageWidth").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(width))

fun GdipGetImageWidth(image: CValuesRef<*>?, width: CValuesRef<*>?): Int = memScoped { GdipGetImageWidth(image?.getPointer(this), width?.getPointer(this)) }

fun GdipGetImageHeight(image: CPointer<*>?, height: CPointer<*>?): Int = proc(procs, 317, "gdiplus.dll", "GdipGetImageHeight").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(height))

fun GdipGetImageHeight(image: CValuesRef<*>?, height: CValuesRef<*>?): Int = memScoped { GdipGetImageHeight(image?.getPointer(this), height?.getPointer(this)) }

fun GdipGetImageHorizontalResolution(image: CPointer<*>?, resolution: CPointer<*>?): Int = proc(procs, 318, "gdiplus.dll", "GdipGetImageHorizontalResolution").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(resolution))

fun GdipGetImageHorizontalResolution(image: CValuesRef<*>?, resolution: CValuesRef<*>?): Int = memScoped { GdipGetImageHorizontalResolution(image?.getPointer(this), resolution?.getPointer(this)) }

fun GdipGetImageVerticalResolution(image: CPointer<*>?, resolution: CPointer<*>?): Int = proc(procs, 319, "gdiplus.dll", "GdipGetImageVerticalResolution").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(resolution))

fun GdipGetImageVerticalResolution(image: CValuesRef<*>?, resolution: CValuesRef<*>?): Int = memScoped { GdipGetImageVerticalResolution(image?.getPointer(this), resolution?.getPointer(this)) }

fun GdipGetImageFlags(image: CPointer<*>?, flags: CPointer<*>?): Int = proc(procs, 320, "gdiplus.dll", "GdipGetImageFlags").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(flags))

fun GdipGetImageFlags(image: CValuesRef<*>?, flags: CValuesRef<*>?): Int = memScoped { GdipGetImageFlags(image?.getPointer(this), flags?.getPointer(this)) }

fun GdipGetImageRawFormat(image: CPointer<*>?, format: CPointer<*>?): Int = proc(procs, 321, "gdiplus.dll", "GdipGetImageRawFormat").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(format))

fun GdipGetImageRawFormat(image: CValuesRef<*>?, format: CValuesRef<*>?): Int = memScoped { GdipGetImageRawFormat(image?.getPointer(this), format?.getPointer(this)) }

fun GdipGetImagePixelFormat(image: CPointer<*>?, format: CPointer<*>?): Int = proc(procs, 322, "gdiplus.dll", "GdipGetImagePixelFormat").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(format))

fun GdipGetImagePixelFormat(image: CValuesRef<*>?, format: CValuesRef<*>?): Int = memScoped { GdipGetImagePixelFormat(image?.getPointer(this), format?.getPointer(this)) }

fun GdipGetImageThumbnail(image: CPointer<*>?, thumbWidth: UInt, thumbHeight: UInt, thumbImage: CPointer<*>?, callback: Long, callbackData: CPointer<*>?): Int = proc(procs, 323, "gdiplus.dll", "GdipGetImageThumbnail").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(image), thumbWidth.toInt(), thumbHeight.toInt(), address(thumbImage), callback, address(callbackData))

fun GdipGetImageThumbnail(image: CValuesRef<*>?, thumbWidth: UInt, thumbHeight: UInt, thumbImage: CValuesRef<*>?, callback: Long, callbackData: CValuesRef<*>?): Int = memScoped { GdipGetImageThumbnail(image?.getPointer(this), thumbWidth, thumbHeight, thumbImage?.getPointer(this), callback, callbackData?.getPointer(this)) }

fun GdipGetEncoderParameterListSize(image: CPointer<*>?, clsidEncoder: CPointer<*>?, size: CPointer<*>?): Int = proc(procs, 324, "gdiplus.dll", "GdipGetEncoderParameterListSize").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(image), address(clsidEncoder), address(size))

fun GdipGetEncoderParameterListSize(image: CValuesRef<*>?, clsidEncoder: CValuesRef<*>?, size: CValuesRef<*>?): Int = memScoped { GdipGetEncoderParameterListSize(image?.getPointer(this), clsidEncoder?.getPointer(this), size?.getPointer(this)) }

fun GdipGetEncoderParameterList(image: CPointer<*>?, clsidEncoder: CPointer<*>?, size: UInt, buffer: CPointer<*>?): Int = proc(procs, 325, "gdiplus.dll", "GdipGetEncoderParameterList").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(image), address(clsidEncoder), size.toInt(), address(buffer))

fun GdipGetEncoderParameterList(image: CValuesRef<*>?, clsidEncoder: CValuesRef<*>?, size: UInt, buffer: CValuesRef<*>?): Int = memScoped { GdipGetEncoderParameterList(image?.getPointer(this), clsidEncoder?.getPointer(this), size, buffer?.getPointer(this)) }

fun GdipImageGetFrameDimensionsCount(image: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 326, "gdiplus.dll", "GdipImageGetFrameDimensionsCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(count))

fun GdipImageGetFrameDimensionsCount(image: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GdipImageGetFrameDimensionsCount(image?.getPointer(this), count?.getPointer(this)) }

fun GdipImageGetFrameDimensionsList(image: CPointer<*>?, dimensionIDs: CPointer<*>?, count: UInt): Int = proc(procs, 327, "gdiplus.dll", "GdipImageGetFrameDimensionsList").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(image), address(dimensionIDs), count.toInt())

fun GdipImageGetFrameDimensionsList(image: CValuesRef<*>?, dimensionIDs: CValuesRef<*>?, count: UInt): Int = memScoped { GdipImageGetFrameDimensionsList(image?.getPointer(this), dimensionIDs?.getPointer(this), count) }

fun GdipImageGetFrameCount(image: CPointer<*>?, dimensionID: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 328, "gdiplus.dll", "GdipImageGetFrameCount").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(image), address(dimensionID), address(count))

fun GdipImageGetFrameCount(image: CValuesRef<*>?, dimensionID: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GdipImageGetFrameCount(image?.getPointer(this), dimensionID?.getPointer(this), count?.getPointer(this)) }

fun GdipImageSelectActiveFrame(image: CPointer<*>?, dimensionID: CPointer<*>?, frameIndex: UInt): Int = proc(procs, 329, "gdiplus.dll", "GdipImageSelectActiveFrame").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(image), address(dimensionID), frameIndex.toInt())

fun GdipImageSelectActiveFrame(image: CValuesRef<*>?, dimensionID: CValuesRef<*>?, frameIndex: UInt): Int = memScoped { GdipImageSelectActiveFrame(image?.getPointer(this), dimensionID?.getPointer(this), frameIndex) }

fun GdipImageRotateFlip(image: CPointer<*>?, rfType: Int): Int = proc(procs, 330, "gdiplus.dll", "GdipImageRotateFlip").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(image), rfType)

fun GdipImageRotateFlip(image: CValuesRef<*>?, rfType: Int): Int = memScoped { GdipImageRotateFlip(image?.getPointer(this), rfType) }

fun GdipGetImagePalette(image: CPointer<*>?, palette: CPointer<*>?, size: Int): Int = proc(procs, 331, "gdiplus.dll", "GdipGetImagePalette").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(image), address(palette), size)

fun GdipGetImagePalette(image: CValuesRef<*>?, palette: CValuesRef<*>?, size: Int): Int = memScoped { GdipGetImagePalette(image?.getPointer(this), palette?.getPointer(this), size) }

fun GdipSetImagePalette(image: CPointer<*>?, palette: CPointer<*>?): Int = proc(procs, 332, "gdiplus.dll", "GdipSetImagePalette").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(palette))

fun GdipSetImagePalette(image: CValuesRef<*>?, palette: CValuesRef<*>?): Int = memScoped { GdipSetImagePalette(image?.getPointer(this), palette?.getPointer(this)) }

fun GdipGetImagePaletteSize(image: CPointer<*>?, size: CPointer<*>?): Int = proc(procs, 333, "gdiplus.dll", "GdipGetImagePaletteSize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(size))

fun GdipGetImagePaletteSize(image: CValuesRef<*>?, size: CValuesRef<*>?): Int = memScoped { GdipGetImagePaletteSize(image?.getPointer(this), size?.getPointer(this)) }

fun GdipGetPropertyCount(image: CPointer<*>?, numOfProperty: CPointer<*>?): Int = proc(procs, 334, "gdiplus.dll", "GdipGetPropertyCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(numOfProperty))

fun GdipGetPropertyCount(image: CValuesRef<*>?, numOfProperty: CValuesRef<*>?): Int = memScoped { GdipGetPropertyCount(image?.getPointer(this), numOfProperty?.getPointer(this)) }

fun GdipGetPropertyIdList(image: CPointer<*>?, numOfProperty: UInt, list: CPointer<*>?): Int = proc(procs, 335, "gdiplus.dll", "GdipGetPropertyIdList").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(image), numOfProperty.toInt(), address(list))

fun GdipGetPropertyIdList(image: CValuesRef<*>?, numOfProperty: UInt, list: CValuesRef<*>?): Int = memScoped { GdipGetPropertyIdList(image?.getPointer(this), numOfProperty, list?.getPointer(this)) }

fun GdipGetPropertyItemSize(image: CPointer<*>?, propId: UInt, size: CPointer<*>?): Int = proc(procs, 336, "gdiplus.dll", "GdipGetPropertyItemSize").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(image), propId.toInt(), address(size))

fun GdipGetPropertyItemSize(image: CValuesRef<*>?, propId: UInt, size: CValuesRef<*>?): Int = memScoped { GdipGetPropertyItemSize(image?.getPointer(this), propId, size?.getPointer(this)) }

fun GdipGetPropertyItem(image: CPointer<*>?, propId: UInt, propSize: UInt, buffer: CPointer<*>?): Int = proc(procs, 337, "gdiplus.dll", "GdipGetPropertyItem").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(image), propId.toInt(), propSize.toInt(), address(buffer))

fun GdipGetPropertyItem(image: CValuesRef<*>?, propId: UInt, propSize: UInt, buffer: CValuesRef<*>?): Int = memScoped { GdipGetPropertyItem(image?.getPointer(this), propId, propSize, buffer?.getPointer(this)) }

fun GdipGetPropertySize(image: CPointer<*>?, totalBufferSize: CPointer<*>?, numProperties: CPointer<*>?): Int = proc(procs, 338, "gdiplus.dll", "GdipGetPropertySize").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(image), address(totalBufferSize), address(numProperties))

fun GdipGetPropertySize(image: CValuesRef<*>?, totalBufferSize: CValuesRef<*>?, numProperties: CValuesRef<*>?): Int = memScoped { GdipGetPropertySize(image?.getPointer(this), totalBufferSize?.getPointer(this), numProperties?.getPointer(this)) }

fun GdipGetAllPropertyItems(image: CPointer<*>?, totalBufferSize: UInt, numProperties: UInt, allItems: CPointer<*>?): Int = proc(procs, 339, "gdiplus.dll", "GdipGetAllPropertyItems").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(image), totalBufferSize.toInt(), numProperties.toInt(), address(allItems))

fun GdipGetAllPropertyItems(image: CValuesRef<*>?, totalBufferSize: UInt, numProperties: UInt, allItems: CValuesRef<*>?): Int = memScoped { GdipGetAllPropertyItems(image?.getPointer(this), totalBufferSize, numProperties, allItems?.getPointer(this)) }

fun GdipRemovePropertyItem(image: CPointer<*>?, propId: UInt): Int = proc(procs, 340, "gdiplus.dll", "GdipRemovePropertyItem").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(image), propId.toInt())

fun GdipRemovePropertyItem(image: CValuesRef<*>?, propId: UInt): Int = memScoped { GdipRemovePropertyItem(image?.getPointer(this), propId) }

fun GdipSetPropertyItem(image: CPointer<*>?, item: CPointer<*>?): Int = proc(procs, 341, "gdiplus.dll", "GdipSetPropertyItem").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(item))

fun GdipSetPropertyItem(image: CValuesRef<*>?, item: CValuesRef<*>?): Int = memScoped { GdipSetPropertyItem(image?.getPointer(this), item?.getPointer(this)) }

fun GdipFindFirstImageItem(image: CPointer<*>?, item: CPointer<*>?): Int = proc(procs, 342, "gdiplus.dll", "GdipFindFirstImageItem").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(item))

fun GdipFindFirstImageItem(image: CValuesRef<*>?, item: CValuesRef<*>?): Int = memScoped { GdipFindFirstImageItem(image?.getPointer(this), item?.getPointer(this)) }

fun GdipFindNextImageItem(image: CPointer<*>?, item: CPointer<*>?): Int = proc(procs, 343, "gdiplus.dll", "GdipFindNextImageItem").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(item))

fun GdipFindNextImageItem(image: CValuesRef<*>?, item: CValuesRef<*>?): Int = memScoped { GdipFindNextImageItem(image?.getPointer(this), item?.getPointer(this)) }

fun GdipGetImageItemData(image: CPointer<*>?, item: CPointer<*>?): Int = proc(procs, 344, "gdiplus.dll", "GdipGetImageItemData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(image), address(item))

fun GdipGetImageItemData(image: CValuesRef<*>?, item: CValuesRef<*>?): Int = memScoped { GdipGetImageItemData(image?.getPointer(this), item?.getPointer(this)) }

fun GdipImageForceValidation(image: CPointer<*>?): Int = proc(procs, 345, "gdiplus.dll", "GdipImageForceValidation").toCPointer<CFunction<(Long) -> Int>>()!!(address(image))

fun GdipImageForceValidation(image: CValuesRef<*>?): Int = memScoped { GdipImageForceValidation(image?.getPointer(this)) }

fun GdipCreateBitmapFromStream(stream: CPointer<*>?, bitmap: CPointer<*>?): Int = proc(procs, 346, "gdiplus.dll", "GdipCreateBitmapFromStream").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(stream), address(bitmap))

fun GdipCreateBitmapFromStream(stream: CValuesRef<*>?, bitmap: CValuesRef<*>?): Int = memScoped { GdipCreateBitmapFromStream(stream?.getPointer(this), bitmap?.getPointer(this)) }

fun GdipCreateBitmapFromFile(filename: CPointer<*>?, bitmap: CPointer<*>?): Int = proc(procs, 347, "gdiplus.dll", "GdipCreateBitmapFromFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(filename), address(bitmap))

fun GdipCreateBitmapFromFile(filename: CValuesRef<*>?, bitmap: CValuesRef<*>?): Int = memScoped { GdipCreateBitmapFromFile(filename?.getPointer(this), bitmap?.getPointer(this)) }

fun GdipCreateBitmapFromStreamICM(stream: CPointer<*>?, bitmap: CPointer<*>?): Int = proc(procs, 348, "gdiplus.dll", "GdipCreateBitmapFromStreamICM").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(stream), address(bitmap))

fun GdipCreateBitmapFromStreamICM(stream: CValuesRef<*>?, bitmap: CValuesRef<*>?): Int = memScoped { GdipCreateBitmapFromStreamICM(stream?.getPointer(this), bitmap?.getPointer(this)) }

fun GdipCreateBitmapFromFileICM(filename: CPointer<*>?, bitmap: CPointer<*>?): Int = proc(procs, 349, "gdiplus.dll", "GdipCreateBitmapFromFileICM").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(filename), address(bitmap))

fun GdipCreateBitmapFromFileICM(filename: CValuesRef<*>?, bitmap: CValuesRef<*>?): Int = memScoped { GdipCreateBitmapFromFileICM(filename?.getPointer(this), bitmap?.getPointer(this)) }

fun GdipCreateBitmapFromScan0(width: Int, height: Int, stride: Int, format: Int, scan0: CPointer<*>?, bitmap: CPointer<*>?): Int = proc(procs, 350, "gdiplus.dll", "GdipCreateBitmapFromScan0").toCPointer<CFunction<(Int, Int, Int, Int, Long, Long) -> Int>>()!!(width, height, stride, format, address(scan0), address(bitmap))

fun GdipCreateBitmapFromScan0(width: Int, height: Int, stride: Int, format: Int, scan0: CValuesRef<*>?, bitmap: CValuesRef<*>?): Int = memScoped { GdipCreateBitmapFromScan0(width, height, stride, format, scan0?.getPointer(this), bitmap?.getPointer(this)) }

fun GdipCreateBitmapFromGraphics(width: Int, height: Int, target: CPointer<*>?, bitmap: CPointer<*>?): Int = proc(procs, 351, "gdiplus.dll", "GdipCreateBitmapFromGraphics").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(width, height, address(target), address(bitmap))

fun GdipCreateBitmapFromGraphics(width: Int, height: Int, target: CValuesRef<*>?, bitmap: CValuesRef<*>?): Int = memScoped { GdipCreateBitmapFromGraphics(width, height, target?.getPointer(this), bitmap?.getPointer(this)) }

fun GdipCreateBitmapFromDirectDrawSurface(surface: CPointer<*>?, bitmap: CPointer<*>?): Int = proc(procs, 352, "gdiplus.dll", "GdipCreateBitmapFromDirectDrawSurface").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(surface), address(bitmap))

fun GdipCreateBitmapFromDirectDrawSurface(surface: CValuesRef<*>?, bitmap: CValuesRef<*>?): Int = memScoped { GdipCreateBitmapFromDirectDrawSurface(surface?.getPointer(this), bitmap?.getPointer(this)) }

fun GdipCreateBitmapFromGdiDib(gdiBitmapInfo: CPointer<*>?, gdiBitmapData: CPointer<*>?, bitmap: CPointer<*>?): Int = proc(procs, 353, "gdiplus.dll", "GdipCreateBitmapFromGdiDib").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(gdiBitmapInfo), address(gdiBitmapData), address(bitmap))

fun GdipCreateBitmapFromGdiDib(gdiBitmapInfo: CValuesRef<*>?, gdiBitmapData: CValuesRef<*>?, bitmap: CValuesRef<*>?): Int = memScoped { GdipCreateBitmapFromGdiDib(gdiBitmapInfo?.getPointer(this), gdiBitmapData?.getPointer(this), bitmap?.getPointer(this)) }

fun GdipCreateBitmapFromHBITMAP(hbm: CPointer<*>?, hpal: CPointer<*>?, bitmap: CPointer<*>?): Int = proc(procs, 354, "gdiplus.dll", "GdipCreateBitmapFromHBITMAP").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hbm), address(hpal), address(bitmap))

fun GdipCreateBitmapFromHBITMAP(hbm: CValuesRef<*>?, hpal: CValuesRef<*>?, bitmap: CValuesRef<*>?): Int = memScoped { GdipCreateBitmapFromHBITMAP(hbm?.getPointer(this), hpal?.getPointer(this), bitmap?.getPointer(this)) }

fun GdipCreateHBITMAPFromBitmap(bitmap: CPointer<*>?, hbmReturn: CPointer<*>?, background: UInt): Int = proc(procs, 355, "gdiplus.dll", "GdipCreateHBITMAPFromBitmap").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(bitmap), address(hbmReturn), background.toInt())

fun GdipCreateHBITMAPFromBitmap(bitmap: CValuesRef<*>?, hbmReturn: CValuesRef<*>?, background: UInt): Int = memScoped { GdipCreateHBITMAPFromBitmap(bitmap?.getPointer(this), hbmReturn?.getPointer(this), background) }

fun GdipCreateBitmapFromHICON(hicon: CPointer<*>?, bitmap: CPointer<*>?): Int = proc(procs, 356, "gdiplus.dll", "GdipCreateBitmapFromHICON").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hicon), address(bitmap))

fun GdipCreateBitmapFromHICON(hicon: CValuesRef<*>?, bitmap: CValuesRef<*>?): Int = memScoped { GdipCreateBitmapFromHICON(hicon?.getPointer(this), bitmap?.getPointer(this)) }

fun GdipCreateHICONFromBitmap(bitmap: CPointer<*>?, hbmReturn: CPointer<*>?): Int = proc(procs, 357, "gdiplus.dll", "GdipCreateHICONFromBitmap").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(bitmap), address(hbmReturn))

fun GdipCreateHICONFromBitmap(bitmap: CValuesRef<*>?, hbmReturn: CValuesRef<*>?): Int = memScoped { GdipCreateHICONFromBitmap(bitmap?.getPointer(this), hbmReturn?.getPointer(this)) }

fun GdipCreateBitmapFromResource(hInstance: CPointer<*>?, lpBitmapName: CPointer<*>?, bitmap: CPointer<*>?): Int = proc(procs, 358, "gdiplus.dll", "GdipCreateBitmapFromResource").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hInstance), address(lpBitmapName), address(bitmap))

fun GdipCreateBitmapFromResource(hInstance: CValuesRef<*>?, lpBitmapName: CValuesRef<*>?, bitmap: CValuesRef<*>?): Int = memScoped { GdipCreateBitmapFromResource(hInstance?.getPointer(this), lpBitmapName?.getPointer(this), bitmap?.getPointer(this)) }

fun GdipCloneBitmapArea(x: Float, y: Float, width: Float, height: Float, format: Int, srcBitmap: CPointer<*>?, dstBitmap: CPointer<*>?): Int = proc(procs, 359, "gdiplus.dll", "GdipCloneBitmapArea").toCPointer<CFunction<(Float, Float, Float, Float, Int, Long, Long) -> Int>>()!!(x, y, width, height, format, address(srcBitmap), address(dstBitmap))

fun GdipCloneBitmapArea(x: Float, y: Float, width: Float, height: Float, format: Int, srcBitmap: CValuesRef<*>?, dstBitmap: CValuesRef<*>?): Int = memScoped { GdipCloneBitmapArea(x, y, width, height, format, srcBitmap?.getPointer(this), dstBitmap?.getPointer(this)) }

fun GdipCloneBitmapAreaI(x: Int, y: Int, width: Int, height: Int, format: Int, srcBitmap: CPointer<*>?, dstBitmap: CPointer<*>?): Int = proc(procs, 360, "gdiplus.dll", "GdipCloneBitmapAreaI").toCPointer<CFunction<(Int, Int, Int, Int, Int, Long, Long) -> Int>>()!!(x, y, width, height, format, address(srcBitmap), address(dstBitmap))

fun GdipCloneBitmapAreaI(x: Int, y: Int, width: Int, height: Int, format: Int, srcBitmap: CValuesRef<*>?, dstBitmap: CValuesRef<*>?): Int = memScoped { GdipCloneBitmapAreaI(x, y, width, height, format, srcBitmap?.getPointer(this), dstBitmap?.getPointer(this)) }

fun GdipBitmapLockBits(bitmap: CPointer<*>?, rect: CPointer<*>?, flags: UInt, format: Int, lockedBitmapData: CPointer<*>?): Int = proc(procs, 361, "gdiplus.dll", "GdipBitmapLockBits").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(bitmap), address(rect), flags.toInt(), format, address(lockedBitmapData))

fun GdipBitmapLockBits(bitmap: CValuesRef<*>?, rect: CValuesRef<*>?, flags: UInt, format: Int, lockedBitmapData: CValuesRef<*>?): Int = memScoped { GdipBitmapLockBits(bitmap?.getPointer(this), rect?.getPointer(this), flags, format, lockedBitmapData?.getPointer(this)) }

fun GdipBitmapUnlockBits(bitmap: CPointer<*>?, lockedBitmapData: CPointer<*>?): Int = proc(procs, 362, "gdiplus.dll", "GdipBitmapUnlockBits").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(bitmap), address(lockedBitmapData))

fun GdipBitmapUnlockBits(bitmap: CValuesRef<*>?, lockedBitmapData: CValuesRef<*>?): Int = memScoped { GdipBitmapUnlockBits(bitmap?.getPointer(this), lockedBitmapData?.getPointer(this)) }

fun GdipBitmapGetPixel(bitmap: CPointer<*>?, x: Int, y: Int, color: CPointer<*>?): Int = proc(procs, 363, "gdiplus.dll", "GdipBitmapGetPixel").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(bitmap), x, y, address(color))

fun GdipBitmapGetPixel(bitmap: CValuesRef<*>?, x: Int, y: Int, color: CValuesRef<*>?): Int = memScoped { GdipBitmapGetPixel(bitmap?.getPointer(this), x, y, color?.getPointer(this)) }

fun GdipBitmapSetPixel(bitmap: CPointer<*>?, x: Int, y: Int, color: UInt): Int = proc(procs, 364, "gdiplus.dll", "GdipBitmapSetPixel").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(bitmap), x, y, color.toInt())

fun GdipBitmapSetPixel(bitmap: CValuesRef<*>?, x: Int, y: Int, color: UInt): Int = memScoped { GdipBitmapSetPixel(bitmap?.getPointer(this), x, y, color) }

fun GdipImageSetAbort(pImage: CPointer<*>?, pIAbort: CPointer<*>?): Int = proc(procs, 365, "gdiplus.dll", "GdipImageSetAbort").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pImage), address(pIAbort))

fun GdipImageSetAbort(pImage: CValuesRef<*>?, pIAbort: CValuesRef<*>?): Int = memScoped { GdipImageSetAbort(pImage?.getPointer(this), pIAbort?.getPointer(this)) }

fun GdipGraphicsSetAbort(pGraphics: CPointer<*>?, pIAbort: CPointer<*>?): Int = proc(procs, 366, "gdiplus.dll", "GdipGraphicsSetAbort").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pGraphics), address(pIAbort))

fun GdipGraphicsSetAbort(pGraphics: CValuesRef<*>?, pIAbort: CValuesRef<*>?): Int = memScoped { GdipGraphicsSetAbort(pGraphics?.getPointer(this), pIAbort?.getPointer(this)) }

fun GdipBitmapConvertFormat(pInputBitmap: CPointer<*>?, format: Int, dithertype: Int, palettetype: Int, palette: CPointer<*>?, alphaThresholdPercent: Float): Int = proc(procs, 367, "gdiplus.dll", "GdipBitmapConvertFormat").toCPointer<CFunction<(Long, Int, Int, Int, Long, Float) -> Int>>()!!(address(pInputBitmap), format, dithertype, palettetype, address(palette), alphaThresholdPercent)

fun GdipBitmapConvertFormat(pInputBitmap: CValuesRef<*>?, format: Int, dithertype: Int, palettetype: Int, palette: CValuesRef<*>?, alphaThresholdPercent: Float): Int = memScoped { GdipBitmapConvertFormat(pInputBitmap?.getPointer(this), format, dithertype, palettetype, palette?.getPointer(this), alphaThresholdPercent) }

fun GdipInitializePalette(palette: CPointer<*>?, palettetype: Int, optimalColors: Int, useTransparentColor: Int, bitmap: CPointer<*>?): Int = proc(procs, 368, "gdiplus.dll", "GdipInitializePalette").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(palette), palettetype, optimalColors, useTransparentColor, address(bitmap))

fun GdipInitializePalette(palette: CValuesRef<*>?, palettetype: Int, optimalColors: Int, useTransparentColor: Int, bitmap: CValuesRef<*>?): Int = memScoped { GdipInitializePalette(palette?.getPointer(this), palettetype, optimalColors, useTransparentColor, bitmap?.getPointer(this)) }

fun GdipBitmapApplyEffect(bitmap: CPointer<*>?, effect: CPointer<*>?, roi: CPointer<*>?, useAuxData: Int, auxData: CPointer<*>?, auxDataSize: CPointer<*>?): Int = proc(procs, 369, "gdiplus.dll", "GdipBitmapApplyEffect").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(bitmap), address(effect), address(roi), useAuxData, address(auxData), address(auxDataSize))

fun GdipBitmapApplyEffect(bitmap: CValuesRef<*>?, effect: CValuesRef<*>?, roi: CValuesRef<*>?, useAuxData: Int, auxData: CValuesRef<*>?, auxDataSize: CValuesRef<*>?): Int = memScoped { GdipBitmapApplyEffect(bitmap?.getPointer(this), effect?.getPointer(this), roi?.getPointer(this), useAuxData, auxData?.getPointer(this), auxDataSize?.getPointer(this)) }

fun GdipBitmapCreateApplyEffect(inputBitmaps: CPointer<*>?, numInputs: Int, effect: CPointer<*>?, roi: CPointer<*>?, outputRect: CPointer<*>?, outputBitmap: CPointer<*>?, useAuxData: Int, auxData: CPointer<*>?, auxDataSize: CPointer<*>?): Int = proc(procs, 370, "gdiplus.dll", "GdipBitmapCreateApplyEffect").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(inputBitmaps), numInputs, address(effect), address(roi), address(outputRect), address(outputBitmap), useAuxData, address(auxData), address(auxDataSize))

fun GdipBitmapCreateApplyEffect(inputBitmaps: CValuesRef<*>?, numInputs: Int, effect: CValuesRef<*>?, roi: CValuesRef<*>?, outputRect: CValuesRef<*>?, outputBitmap: CValuesRef<*>?, useAuxData: Int, auxData: CValuesRef<*>?, auxDataSize: CValuesRef<*>?): Int = memScoped { GdipBitmapCreateApplyEffect(inputBitmaps?.getPointer(this), numInputs, effect?.getPointer(this), roi?.getPointer(this), outputRect?.getPointer(this), outputBitmap?.getPointer(this), useAuxData, auxData?.getPointer(this), auxDataSize?.getPointer(this)) }

fun GdipBitmapGetHistogram(bitmap: CPointer<*>?, format: Int, NumberOfEntries: UInt, channel0: CPointer<*>?, channel1: CPointer<*>?, channel2: CPointer<*>?, channel3: CPointer<*>?): Int = proc(procs, 371, "gdiplus.dll", "GdipBitmapGetHistogram").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(bitmap), format, NumberOfEntries.toInt(), address(channel0), address(channel1), address(channel2), address(channel3))

fun GdipBitmapGetHistogram(bitmap: CValuesRef<*>?, format: Int, NumberOfEntries: UInt, channel0: CValuesRef<*>?, channel1: CValuesRef<*>?, channel2: CValuesRef<*>?, channel3: CValuesRef<*>?): Int = memScoped { GdipBitmapGetHistogram(bitmap?.getPointer(this), format, NumberOfEntries, channel0?.getPointer(this), channel1?.getPointer(this), channel2?.getPointer(this), channel3?.getPointer(this)) }

fun GdipBitmapGetHistogramSize(format: Int, NumberOfEntries: CPointer<*>?): Int = proc(procs, 372, "gdiplus.dll", "GdipBitmapGetHistogramSize").toCPointer<CFunction<(Int, Long) -> Int>>()!!(format, address(NumberOfEntries))

fun GdipBitmapGetHistogramSize(format: Int, NumberOfEntries: CValuesRef<*>?): Int = memScoped { GdipBitmapGetHistogramSize(format, NumberOfEntries?.getPointer(this)) }

fun GdipBitmapSetResolution(bitmap: CPointer<*>?, xdpi: Float, ydpi: Float): Int = proc(procs, 373, "gdiplus.dll", "GdipBitmapSetResolution").toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(bitmap), xdpi, ydpi)

fun GdipBitmapSetResolution(bitmap: CValuesRef<*>?, xdpi: Float, ydpi: Float): Int = memScoped { GdipBitmapSetResolution(bitmap?.getPointer(this), xdpi, ydpi) }

fun GdipCreateImageAttributes(imageattr: CPointer<*>?): Int = proc(procs, 374, "gdiplus.dll", "GdipCreateImageAttributes").toCPointer<CFunction<(Long) -> Int>>()!!(address(imageattr))

fun GdipCreateImageAttributes(imageattr: CValuesRef<*>?): Int = memScoped { GdipCreateImageAttributes(imageattr?.getPointer(this)) }

fun GdipCloneImageAttributes(imageattr: CPointer<*>?, cloneImageattr: CPointer<*>?): Int = proc(procs, 375, "gdiplus.dll", "GdipCloneImageAttributes").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(imageattr), address(cloneImageattr))

fun GdipCloneImageAttributes(imageattr: CValuesRef<*>?, cloneImageattr: CValuesRef<*>?): Int = memScoped { GdipCloneImageAttributes(imageattr?.getPointer(this), cloneImageattr?.getPointer(this)) }

fun GdipDisposeImageAttributes(imageattr: CPointer<*>?): Int = proc(procs, 376, "gdiplus.dll", "GdipDisposeImageAttributes").toCPointer<CFunction<(Long) -> Int>>()!!(address(imageattr))

fun GdipDisposeImageAttributes(imageattr: CValuesRef<*>?): Int = memScoped { GdipDisposeImageAttributes(imageattr?.getPointer(this)) }

fun GdipSetImageAttributesToIdentity(imageattr: CPointer<*>?, type: Int): Int = proc(procs, 377, "gdiplus.dll", "GdipSetImageAttributesToIdentity").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(imageattr), type)

fun GdipSetImageAttributesToIdentity(imageattr: CValuesRef<*>?, type: Int): Int = memScoped { GdipSetImageAttributesToIdentity(imageattr?.getPointer(this), type) }

fun GdipResetImageAttributes(imageattr: CPointer<*>?, type: Int): Int = proc(procs, 378, "gdiplus.dll", "GdipResetImageAttributes").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(imageattr), type)

fun GdipResetImageAttributes(imageattr: CValuesRef<*>?, type: Int): Int = memScoped { GdipResetImageAttributes(imageattr?.getPointer(this), type) }

fun GdipSetImageAttributesColorMatrix(imageattr: CPointer<*>?, type: Int, enableFlag: Int, colorMatrix: CPointer<*>?, grayMatrix: CPointer<*>?, flags: Int): Int = proc(procs, 379, "gdiplus.dll", "GdipSetImageAttributesColorMatrix").toCPointer<CFunction<(Long, Int, Int, Long, Long, Int) -> Int>>()!!(address(imageattr), type, enableFlag, address(colorMatrix), address(grayMatrix), flags)

fun GdipSetImageAttributesColorMatrix(imageattr: CValuesRef<*>?, type: Int, enableFlag: Int, colorMatrix: CValuesRef<*>?, grayMatrix: CValuesRef<*>?, flags: Int): Int = memScoped { GdipSetImageAttributesColorMatrix(imageattr?.getPointer(this), type, enableFlag, colorMatrix?.getPointer(this), grayMatrix?.getPointer(this), flags) }

fun GdipSetImageAttributesThreshold(imageattr: CPointer<*>?, type: Int, enableFlag: Int, threshold: Float): Int = proc(procs, 380, "gdiplus.dll", "GdipSetImageAttributesThreshold").toCPointer<CFunction<(Long, Int, Int, Float) -> Int>>()!!(address(imageattr), type, enableFlag, threshold)

fun GdipSetImageAttributesThreshold(imageattr: CValuesRef<*>?, type: Int, enableFlag: Int, threshold: Float): Int = memScoped { GdipSetImageAttributesThreshold(imageattr?.getPointer(this), type, enableFlag, threshold) }

fun GdipSetImageAttributesGamma(imageattr: CPointer<*>?, type: Int, enableFlag: Int, gamma: Float): Int = proc(procs, 381, "gdiplus.dll", "GdipSetImageAttributesGamma").toCPointer<CFunction<(Long, Int, Int, Float) -> Int>>()!!(address(imageattr), type, enableFlag, gamma)

fun GdipSetImageAttributesGamma(imageattr: CValuesRef<*>?, type: Int, enableFlag: Int, gamma: Float): Int = memScoped { GdipSetImageAttributesGamma(imageattr?.getPointer(this), type, enableFlag, gamma) }

fun GdipSetImageAttributesNoOp(imageattr: CPointer<*>?, type: Int, enableFlag: Int): Int = proc(procs, 382, "gdiplus.dll", "GdipSetImageAttributesNoOp").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(imageattr), type, enableFlag)

fun GdipSetImageAttributesNoOp(imageattr: CValuesRef<*>?, type: Int, enableFlag: Int): Int = memScoped { GdipSetImageAttributesNoOp(imageattr?.getPointer(this), type, enableFlag) }

fun GdipSetImageAttributesColorKeys(imageattr: CPointer<*>?, type: Int, enableFlag: Int, colorLow: UInt, colorHigh: UInt): Int = proc(procs, 383, "gdiplus.dll", "GdipSetImageAttributesColorKeys").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(imageattr), type, enableFlag, colorLow.toInt(), colorHigh.toInt())

fun GdipSetImageAttributesColorKeys(imageattr: CValuesRef<*>?, type: Int, enableFlag: Int, colorLow: UInt, colorHigh: UInt): Int = memScoped { GdipSetImageAttributesColorKeys(imageattr?.getPointer(this), type, enableFlag, colorLow, colorHigh) }

fun GdipSetImageAttributesOutputChannel(imageattr: CPointer<*>?, type: Int, enableFlag: Int, channelFlags: Int): Int = proc(procs, 384, "gdiplus.dll", "GdipSetImageAttributesOutputChannel").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(imageattr), type, enableFlag, channelFlags)

fun GdipSetImageAttributesOutputChannel(imageattr: CValuesRef<*>?, type: Int, enableFlag: Int, channelFlags: Int): Int = memScoped { GdipSetImageAttributesOutputChannel(imageattr?.getPointer(this), type, enableFlag, channelFlags) }

fun GdipSetImageAttributesOutputChannelColorProfile(imageattr: CPointer<*>?, type: Int, enableFlag: Int, colorProfileFilename: CPointer<*>?): Int = proc(procs, 385, "gdiplus.dll", "GdipSetImageAttributesOutputChannelColorProfile").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(imageattr), type, enableFlag, address(colorProfileFilename))

fun GdipSetImageAttributesOutputChannelColorProfile(imageattr: CValuesRef<*>?, type: Int, enableFlag: Int, colorProfileFilename: CValuesRef<*>?): Int = memScoped { GdipSetImageAttributesOutputChannelColorProfile(imageattr?.getPointer(this), type, enableFlag, colorProfileFilename?.getPointer(this)) }

fun GdipSetImageAttributesRemapTable(imageattr: CPointer<*>?, type: Int, enableFlag: Int, mapSize: UInt, map: CPointer<*>?): Int = proc(procs, 386, "gdiplus.dll", "GdipSetImageAttributesRemapTable").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(imageattr), type, enableFlag, mapSize.toInt(), address(map))

fun GdipSetImageAttributesRemapTable(imageattr: CValuesRef<*>?, type: Int, enableFlag: Int, mapSize: UInt, map: CValuesRef<*>?): Int = memScoped { GdipSetImageAttributesRemapTable(imageattr?.getPointer(this), type, enableFlag, mapSize, map?.getPointer(this)) }

fun GdipSetImageAttributesWrapMode(imageAttr: CPointer<*>?, wrap: Int, argb: UInt, clamp: Int): Int = proc(procs, 387, "gdiplus.dll", "GdipSetImageAttributesWrapMode").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(imageAttr), wrap, argb.toInt(), clamp)

fun GdipSetImageAttributesWrapMode(imageAttr: CValuesRef<*>?, wrap: Int, argb: UInt, clamp: Int): Int = memScoped { GdipSetImageAttributesWrapMode(imageAttr?.getPointer(this), wrap, argb, clamp) }

fun GdipGetImageAttributesAdjustedPalette(imageAttr: CPointer<*>?, colorPalette: CPointer<*>?, colorAdjustType: Int): Int = proc(procs, 388, "gdiplus.dll", "GdipGetImageAttributesAdjustedPalette").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(imageAttr), address(colorPalette), colorAdjustType)

fun GdipGetImageAttributesAdjustedPalette(imageAttr: CValuesRef<*>?, colorPalette: CValuesRef<*>?, colorAdjustType: Int): Int = memScoped { GdipGetImageAttributesAdjustedPalette(imageAttr?.getPointer(this), colorPalette?.getPointer(this), colorAdjustType) }

fun GdipFlush(graphics: CPointer<*>?, intention: Int): Int = proc(procs, 389, "gdiplus.dll", "GdipFlush").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(graphics), intention)

fun GdipFlush(graphics: CValuesRef<*>?, intention: Int): Int = memScoped { GdipFlush(graphics?.getPointer(this), intention) }

fun GdipCreateFromHDC(hdc: CPointer<*>?, graphics: CPointer<*>?): Int = proc(procs, 390, "gdiplus.dll", "GdipCreateFromHDC").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(graphics))

fun GdipCreateFromHDC(hdc: CValuesRef<*>?, graphics: CValuesRef<*>?): Int = memScoped { GdipCreateFromHDC(hdc?.getPointer(this), graphics?.getPointer(this)) }

fun GdipCreateFromHDC2(hdc: CPointer<*>?, hDevice: CPointer<*>?, graphics: CPointer<*>?): Int = proc(procs, 391, "gdiplus.dll", "GdipCreateFromHDC2").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hdc), address(hDevice), address(graphics))

fun GdipCreateFromHDC2(hdc: CValuesRef<*>?, hDevice: CValuesRef<*>?, graphics: CValuesRef<*>?): Int = memScoped { GdipCreateFromHDC2(hdc?.getPointer(this), hDevice?.getPointer(this), graphics?.getPointer(this)) }

fun GdipCreateFromHWND(hwnd: CPointer<*>?, graphics: CPointer<*>?): Int = proc(procs, 392, "gdiplus.dll", "GdipCreateFromHWND").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(graphics))

fun GdipCreateFromHWND(hwnd: CValuesRef<*>?, graphics: CValuesRef<*>?): Int = memScoped { GdipCreateFromHWND(hwnd?.getPointer(this), graphics?.getPointer(this)) }

fun GdipCreateFromHWNDICM(hwnd: CPointer<*>?, graphics: CPointer<*>?): Int = proc(procs, 393, "gdiplus.dll", "GdipCreateFromHWNDICM").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(graphics))

fun GdipCreateFromHWNDICM(hwnd: CValuesRef<*>?, graphics: CValuesRef<*>?): Int = memScoped { GdipCreateFromHWNDICM(hwnd?.getPointer(this), graphics?.getPointer(this)) }

fun GdipDeleteGraphics(graphics: CPointer<*>?): Int = proc(procs, 394, "gdiplus.dll", "GdipDeleteGraphics").toCPointer<CFunction<(Long) -> Int>>()!!(address(graphics))

fun GdipDeleteGraphics(graphics: CValuesRef<*>?): Int = memScoped { GdipDeleteGraphics(graphics?.getPointer(this)) }

fun GdipGetDC(graphics: CPointer<*>?, hdc: CPointer<*>?): Int = proc(procs, 395, "gdiplus.dll", "GdipGetDC").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(hdc))

fun GdipGetDC(graphics: CValuesRef<*>?, hdc: CValuesRef<*>?): Int = memScoped { GdipGetDC(graphics?.getPointer(this), hdc?.getPointer(this)) }

fun GdipReleaseDC(graphics: CPointer<*>?, hdc: CPointer<*>?): Int = proc(procs, 396, "gdiplus.dll", "GdipReleaseDC").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(hdc))

fun GdipReleaseDC(graphics: CValuesRef<*>?, hdc: CValuesRef<*>?): Int = memScoped { GdipReleaseDC(graphics?.getPointer(this), hdc?.getPointer(this)) }

fun GdipSetCompositingMode(graphics: CPointer<*>?, compositingMode: Int): Int = proc(procs, 397, "gdiplus.dll", "GdipSetCompositingMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(graphics), compositingMode)

fun GdipSetCompositingMode(graphics: CValuesRef<*>?, compositingMode: Int): Int = memScoped { GdipSetCompositingMode(graphics?.getPointer(this), compositingMode) }

fun GdipGetCompositingMode(graphics: CPointer<*>?, compositingMode: CPointer<*>?): Int = proc(procs, 398, "gdiplus.dll", "GdipGetCompositingMode").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(compositingMode))

fun GdipGetCompositingMode(graphics: CValuesRef<*>?, compositingMode: CValuesRef<*>?): Int = memScoped { GdipGetCompositingMode(graphics?.getPointer(this), compositingMode?.getPointer(this)) }

fun GdipSetRenderingOrigin(graphics: CPointer<*>?, x: Int, y: Int): Int = proc(procs, 399, "gdiplus.dll", "GdipSetRenderingOrigin").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(graphics), x, y)

fun GdipSetRenderingOrigin(graphics: CValuesRef<*>?, x: Int, y: Int): Int = memScoped { GdipSetRenderingOrigin(graphics?.getPointer(this), x, y) }

fun GdipGetRenderingOrigin(graphics: CPointer<*>?, x: CPointer<*>?, y: CPointer<*>?): Int = proc(procs, 400, "gdiplus.dll", "GdipGetRenderingOrigin").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(graphics), address(x), address(y))

fun GdipGetRenderingOrigin(graphics: CValuesRef<*>?, x: CValuesRef<*>?, y: CValuesRef<*>?): Int = memScoped { GdipGetRenderingOrigin(graphics?.getPointer(this), x?.getPointer(this), y?.getPointer(this)) }

fun GdipSetCompositingQuality(graphics: CPointer<*>?, compositingQuality: Int): Int = proc(procs, 401, "gdiplus.dll", "GdipSetCompositingQuality").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(graphics), compositingQuality)

fun GdipSetCompositingQuality(graphics: CValuesRef<*>?, compositingQuality: Int): Int = memScoped { GdipSetCompositingQuality(graphics?.getPointer(this), compositingQuality) }

fun GdipGetCompositingQuality(graphics: CPointer<*>?, compositingQuality: CPointer<*>?): Int = proc(procs, 402, "gdiplus.dll", "GdipGetCompositingQuality").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(compositingQuality))

fun GdipGetCompositingQuality(graphics: CValuesRef<*>?, compositingQuality: CValuesRef<*>?): Int = memScoped { GdipGetCompositingQuality(graphics?.getPointer(this), compositingQuality?.getPointer(this)) }

fun GdipSetSmoothingMode(graphics: CPointer<*>?, smoothingMode: Int): Int = proc(procs, 403, "gdiplus.dll", "GdipSetSmoothingMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(graphics), smoothingMode)

fun GdipSetSmoothingMode(graphics: CValuesRef<*>?, smoothingMode: Int): Int = memScoped { GdipSetSmoothingMode(graphics?.getPointer(this), smoothingMode) }

fun GdipGetSmoothingMode(graphics: CPointer<*>?, smoothingMode: CPointer<*>?): Int = proc(procs, 404, "gdiplus.dll", "GdipGetSmoothingMode").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(smoothingMode))

fun GdipGetSmoothingMode(graphics: CValuesRef<*>?, smoothingMode: CValuesRef<*>?): Int = memScoped { GdipGetSmoothingMode(graphics?.getPointer(this), smoothingMode?.getPointer(this)) }

fun GdipSetPixelOffsetMode(graphics: CPointer<*>?, pixelOffsetMode: Int): Int = proc(procs, 405, "gdiplus.dll", "GdipSetPixelOffsetMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(graphics), pixelOffsetMode)

fun GdipSetPixelOffsetMode(graphics: CValuesRef<*>?, pixelOffsetMode: Int): Int = memScoped { GdipSetPixelOffsetMode(graphics?.getPointer(this), pixelOffsetMode) }

fun GdipGetPixelOffsetMode(graphics: CPointer<*>?, pixelOffsetMode: CPointer<*>?): Int = proc(procs, 406, "gdiplus.dll", "GdipGetPixelOffsetMode").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(pixelOffsetMode))

fun GdipGetPixelOffsetMode(graphics: CValuesRef<*>?, pixelOffsetMode: CValuesRef<*>?): Int = memScoped { GdipGetPixelOffsetMode(graphics?.getPointer(this), pixelOffsetMode?.getPointer(this)) }

fun GdipSetTextRenderingHint(graphics: CPointer<*>?, mode: Int): Int = proc(procs, 407, "gdiplus.dll", "GdipSetTextRenderingHint").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(graphics), mode)

fun GdipSetTextRenderingHint(graphics: CValuesRef<*>?, mode: Int): Int = memScoped { GdipSetTextRenderingHint(graphics?.getPointer(this), mode) }

fun GdipGetTextRenderingHint(graphics: CPointer<*>?, mode: CPointer<*>?): Int = proc(procs, 408, "gdiplus.dll", "GdipGetTextRenderingHint").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(mode))

fun GdipGetTextRenderingHint(graphics: CValuesRef<*>?, mode: CValuesRef<*>?): Int = memScoped { GdipGetTextRenderingHint(graphics?.getPointer(this), mode?.getPointer(this)) }

fun GdipSetTextContrast(graphics: CPointer<*>?, contrast: UInt): Int = proc(procs, 409, "gdiplus.dll", "GdipSetTextContrast").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(graphics), contrast.toInt())

fun GdipSetTextContrast(graphics: CValuesRef<*>?, contrast: UInt): Int = memScoped { GdipSetTextContrast(graphics?.getPointer(this), contrast) }

fun GdipGetTextContrast(graphics: CPointer<*>?, contrast: CPointer<*>?): Int = proc(procs, 410, "gdiplus.dll", "GdipGetTextContrast").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(contrast))

fun GdipGetTextContrast(graphics: CValuesRef<*>?, contrast: CValuesRef<*>?): Int = memScoped { GdipGetTextContrast(graphics?.getPointer(this), contrast?.getPointer(this)) }

fun GdipSetInterpolationMode(graphics: CPointer<*>?, interpolationMode: Int): Int = proc(procs, 411, "gdiplus.dll", "GdipSetInterpolationMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(graphics), interpolationMode)

fun GdipSetInterpolationMode(graphics: CValuesRef<*>?, interpolationMode: Int): Int = memScoped { GdipSetInterpolationMode(graphics?.getPointer(this), interpolationMode) }

fun GdipGetInterpolationMode(graphics: CPointer<*>?, interpolationMode: CPointer<*>?): Int = proc(procs, 412, "gdiplus.dll", "GdipGetInterpolationMode").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(interpolationMode))

fun GdipGetInterpolationMode(graphics: CValuesRef<*>?, interpolationMode: CValuesRef<*>?): Int = memScoped { GdipGetInterpolationMode(graphics?.getPointer(this), interpolationMode?.getPointer(this)) }

fun GdipSetWorldTransform(graphics: CPointer<*>?, matrix: CPointer<*>?): Int = proc(procs, 413, "gdiplus.dll", "GdipSetWorldTransform").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(matrix))

fun GdipSetWorldTransform(graphics: CValuesRef<*>?, matrix: CValuesRef<*>?): Int = memScoped { GdipSetWorldTransform(graphics?.getPointer(this), matrix?.getPointer(this)) }

fun GdipResetWorldTransform(graphics: CPointer<*>?): Int = proc(procs, 414, "gdiplus.dll", "GdipResetWorldTransform").toCPointer<CFunction<(Long) -> Int>>()!!(address(graphics))

fun GdipResetWorldTransform(graphics: CValuesRef<*>?): Int = memScoped { GdipResetWorldTransform(graphics?.getPointer(this)) }

fun GdipMultiplyWorldTransform(graphics: CPointer<*>?, matrix: CPointer<*>?, order: Int): Int = proc(procs, 415, "gdiplus.dll", "GdipMultiplyWorldTransform").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(graphics), address(matrix), order)

fun GdipMultiplyWorldTransform(graphics: CValuesRef<*>?, matrix: CValuesRef<*>?, order: Int): Int = memScoped { GdipMultiplyWorldTransform(graphics?.getPointer(this), matrix?.getPointer(this), order) }

fun GdipTranslateWorldTransform(graphics: CPointer<*>?, dx: Float, dy: Float, order: Int): Int = proc(procs, 416, "gdiplus.dll", "GdipTranslateWorldTransform").toCPointer<CFunction<(Long, Float, Float, Int) -> Int>>()!!(address(graphics), dx, dy, order)

fun GdipTranslateWorldTransform(graphics: CValuesRef<*>?, dx: Float, dy: Float, order: Int): Int = memScoped { GdipTranslateWorldTransform(graphics?.getPointer(this), dx, dy, order) }

fun GdipScaleWorldTransform(graphics: CPointer<*>?, sx: Float, sy: Float, order: Int): Int = proc(procs, 417, "gdiplus.dll", "GdipScaleWorldTransform").toCPointer<CFunction<(Long, Float, Float, Int) -> Int>>()!!(address(graphics), sx, sy, order)

fun GdipScaleWorldTransform(graphics: CValuesRef<*>?, sx: Float, sy: Float, order: Int): Int = memScoped { GdipScaleWorldTransform(graphics?.getPointer(this), sx, sy, order) }

fun GdipRotateWorldTransform(graphics: CPointer<*>?, angle: Float, order: Int): Int = proc(procs, 418, "gdiplus.dll", "GdipRotateWorldTransform").toCPointer<CFunction<(Long, Float, Int) -> Int>>()!!(address(graphics), angle, order)

fun GdipRotateWorldTransform(graphics: CValuesRef<*>?, angle: Float, order: Int): Int = memScoped { GdipRotateWorldTransform(graphics?.getPointer(this), angle, order) }

fun GdipGetWorldTransform(graphics: CPointer<*>?, matrix: CPointer<*>?): Int = proc(procs, 419, "gdiplus.dll", "GdipGetWorldTransform").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(matrix))

fun GdipGetWorldTransform(graphics: CValuesRef<*>?, matrix: CValuesRef<*>?): Int = memScoped { GdipGetWorldTransform(graphics?.getPointer(this), matrix?.getPointer(this)) }

fun GdipResetPageTransform(graphics: CPointer<*>?): Int = proc(procs, 420, "gdiplus.dll", "GdipResetPageTransform").toCPointer<CFunction<(Long) -> Int>>()!!(address(graphics))

fun GdipResetPageTransform(graphics: CValuesRef<*>?): Int = memScoped { GdipResetPageTransform(graphics?.getPointer(this)) }

fun GdipGetPageUnit(graphics: CPointer<*>?, unit: CPointer<*>?): Int = proc(procs, 421, "gdiplus.dll", "GdipGetPageUnit").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(unit))

fun GdipGetPageUnit(graphics: CValuesRef<*>?, unit: CValuesRef<*>?): Int = memScoped { GdipGetPageUnit(graphics?.getPointer(this), unit?.getPointer(this)) }

fun GdipGetPageScale(graphics: CPointer<*>?, scale: CPointer<*>?): Int = proc(procs, 422, "gdiplus.dll", "GdipGetPageScale").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(scale))

fun GdipGetPageScale(graphics: CValuesRef<*>?, scale: CValuesRef<*>?): Int = memScoped { GdipGetPageScale(graphics?.getPointer(this), scale?.getPointer(this)) }

fun GdipSetPageUnit(graphics: CPointer<*>?, unit: Int): Int = proc(procs, 423, "gdiplus.dll", "GdipSetPageUnit").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(graphics), unit)

fun GdipSetPageUnit(graphics: CValuesRef<*>?, unit: Int): Int = memScoped { GdipSetPageUnit(graphics?.getPointer(this), unit) }

fun GdipSetPageScale(graphics: CPointer<*>?, scale: Float): Int = proc(procs, 424, "gdiplus.dll", "GdipSetPageScale").toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(graphics), scale)

fun GdipSetPageScale(graphics: CValuesRef<*>?, scale: Float): Int = memScoped { GdipSetPageScale(graphics?.getPointer(this), scale) }

fun GdipGetDpiX(graphics: CPointer<*>?, dpi: CPointer<*>?): Int = proc(procs, 425, "gdiplus.dll", "GdipGetDpiX").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(dpi))

fun GdipGetDpiX(graphics: CValuesRef<*>?, dpi: CValuesRef<*>?): Int = memScoped { GdipGetDpiX(graphics?.getPointer(this), dpi?.getPointer(this)) }

fun GdipGetDpiY(graphics: CPointer<*>?, dpi: CPointer<*>?): Int = proc(procs, 426, "gdiplus.dll", "GdipGetDpiY").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(dpi))

fun GdipGetDpiY(graphics: CValuesRef<*>?, dpi: CValuesRef<*>?): Int = memScoped { GdipGetDpiY(graphics?.getPointer(this), dpi?.getPointer(this)) }

fun GdipTransformPoints(graphics: CPointer<*>?, destSpace: Int, srcSpace: Int, points: CPointer<*>?, count: Int): Int = proc(procs, 427, "gdiplus.dll", "GdipTransformPoints").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(graphics), destSpace, srcSpace, address(points), count)

fun GdipTransformPoints(graphics: CValuesRef<*>?, destSpace: Int, srcSpace: Int, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipTransformPoints(graphics?.getPointer(this), destSpace, srcSpace, points?.getPointer(this), count) }

fun GdipTransformPointsI(graphics: CPointer<*>?, destSpace: Int, srcSpace: Int, points: CPointer<*>?, count: Int): Int = proc(procs, 428, "gdiplus.dll", "GdipTransformPointsI").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(graphics), destSpace, srcSpace, address(points), count)

fun GdipTransformPointsI(graphics: CValuesRef<*>?, destSpace: Int, srcSpace: Int, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipTransformPointsI(graphics?.getPointer(this), destSpace, srcSpace, points?.getPointer(this), count) }

fun GdipGetNearestColor(graphics: CPointer<*>?, argb: CPointer<*>?): Int = proc(procs, 429, "gdiplus.dll", "GdipGetNearestColor").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(argb))

fun GdipGetNearestColor(graphics: CValuesRef<*>?, argb: CValuesRef<*>?): Int = memScoped { GdipGetNearestColor(graphics?.getPointer(this), argb?.getPointer(this)) }

fun GdipCreateHalftonePalette(): COpaquePointer? = proc(procs, 430, "gdiplus.dll", "GdipCreateHalftonePalette").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun GdipDrawLine(graphics: CPointer<*>?, pen: CPointer<*>?, x1: Float, y1: Float, x2: Float, y2: Float): Int = proc(procs, 431, "gdiplus.dll", "GdipDrawLine").toCPointer<CFunction<(Long, Long, Float, Float, Float, Float) -> Int>>()!!(address(graphics), address(pen), x1, y1, x2, y2)

fun GdipDrawLine(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, x1: Float, y1: Float, x2: Float, y2: Float): Int = memScoped { GdipDrawLine(graphics?.getPointer(this), pen?.getPointer(this), x1, y1, x2, y2) }

fun GdipDrawLineI(graphics: CPointer<*>?, pen: CPointer<*>?, x1: Int, y1: Int, x2: Int, y2: Int): Int = proc(procs, 432, "gdiplus.dll", "GdipDrawLineI").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int) -> Int>>()!!(address(graphics), address(pen), x1, y1, x2, y2)

fun GdipDrawLineI(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, x1: Int, y1: Int, x2: Int, y2: Int): Int = memScoped { GdipDrawLineI(graphics?.getPointer(this), pen?.getPointer(this), x1, y1, x2, y2) }

fun GdipDrawLines(graphics: CPointer<*>?, pen: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 433, "gdiplus.dll", "GdipDrawLines").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(pen), address(points), count)

fun GdipDrawLines(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipDrawLines(graphics?.getPointer(this), pen?.getPointer(this), points?.getPointer(this), count) }

fun GdipDrawLinesI(graphics: CPointer<*>?, pen: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 434, "gdiplus.dll", "GdipDrawLinesI").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(pen), address(points), count)

fun GdipDrawLinesI(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipDrawLinesI(graphics?.getPointer(this), pen?.getPointer(this), points?.getPointer(this), count) }

fun GdipDrawArc(graphics: CPointer<*>?, pen: CPointer<*>?, x: Float, y: Float, width: Float, height: Float, startAngle: Float, sweepAngle: Float): Int = proc(procs, 435, "gdiplus.dll", "GdipDrawArc").toCPointer<CFunction<(Long, Long, Float, Float, Float, Float, Float, Float) -> Int>>()!!(address(graphics), address(pen), x, y, width, height, startAngle, sweepAngle)

fun GdipDrawArc(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, x: Float, y: Float, width: Float, height: Float, startAngle: Float, sweepAngle: Float): Int = memScoped { GdipDrawArc(graphics?.getPointer(this), pen?.getPointer(this), x, y, width, height, startAngle, sweepAngle) }

fun GdipDrawArcI(graphics: CPointer<*>?, pen: CPointer<*>?, x: Int, y: Int, width: Int, height: Int, startAngle: Float, sweepAngle: Float): Int = proc(procs, 436, "gdiplus.dll", "GdipDrawArcI").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Float, Float) -> Int>>()!!(address(graphics), address(pen), x, y, width, height, startAngle, sweepAngle)

fun GdipDrawArcI(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, x: Int, y: Int, width: Int, height: Int, startAngle: Float, sweepAngle: Float): Int = memScoped { GdipDrawArcI(graphics?.getPointer(this), pen?.getPointer(this), x, y, width, height, startAngle, sweepAngle) }

fun GdipDrawBezier(graphics: CPointer<*>?, pen: CPointer<*>?, x1: Float, y1: Float, x2: Float, y2: Float, x3: Float, y3: Float, x4: Float, y4: Float): Int = proc(procs, 437, "gdiplus.dll", "GdipDrawBezier").toCPointer<CFunction<(Long, Long, Float, Float, Float, Float, Float, Float, Float, Float) -> Int>>()!!(address(graphics), address(pen), x1, y1, x2, y2, x3, y3, x4, y4)

fun GdipDrawBezier(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, x1: Float, y1: Float, x2: Float, y2: Float, x3: Float, y3: Float, x4: Float, y4: Float): Int = memScoped { GdipDrawBezier(graphics?.getPointer(this), pen?.getPointer(this), x1, y1, x2, y2, x3, y3, x4, y4) }

fun GdipDrawBezierI(graphics: CPointer<*>?, pen: CPointer<*>?, x1: Int, y1: Int, x2: Int, y2: Int, x3: Int, y3: Int, x4: Int, y4: Int): Int = proc(procs, 438, "gdiplus.dll", "GdipDrawBezierI").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int, Int, Int, Int) -> Int>>()!!(address(graphics), address(pen), x1, y1, x2, y2, x3, y3, x4, y4)

fun GdipDrawBezierI(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, x1: Int, y1: Int, x2: Int, y2: Int, x3: Int, y3: Int, x4: Int, y4: Int): Int = memScoped { GdipDrawBezierI(graphics?.getPointer(this), pen?.getPointer(this), x1, y1, x2, y2, x3, y3, x4, y4) }

fun GdipDrawBeziers(graphics: CPointer<*>?, pen: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 439, "gdiplus.dll", "GdipDrawBeziers").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(pen), address(points), count)

fun GdipDrawBeziers(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipDrawBeziers(graphics?.getPointer(this), pen?.getPointer(this), points?.getPointer(this), count) }

fun GdipDrawBeziersI(graphics: CPointer<*>?, pen: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 440, "gdiplus.dll", "GdipDrawBeziersI").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(pen), address(points), count)

fun GdipDrawBeziersI(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipDrawBeziersI(graphics?.getPointer(this), pen?.getPointer(this), points?.getPointer(this), count) }

fun GdipDrawRectangle(graphics: CPointer<*>?, pen: CPointer<*>?, x: Float, y: Float, width: Float, height: Float): Int = proc(procs, 441, "gdiplus.dll", "GdipDrawRectangle").toCPointer<CFunction<(Long, Long, Float, Float, Float, Float) -> Int>>()!!(address(graphics), address(pen), x, y, width, height)

fun GdipDrawRectangle(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, x: Float, y: Float, width: Float, height: Float): Int = memScoped { GdipDrawRectangle(graphics?.getPointer(this), pen?.getPointer(this), x, y, width, height) }

fun GdipDrawRectangleI(graphics: CPointer<*>?, pen: CPointer<*>?, x: Int, y: Int, width: Int, height: Int): Int = proc(procs, 442, "gdiplus.dll", "GdipDrawRectangleI").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int) -> Int>>()!!(address(graphics), address(pen), x, y, width, height)

fun GdipDrawRectangleI(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, x: Int, y: Int, width: Int, height: Int): Int = memScoped { GdipDrawRectangleI(graphics?.getPointer(this), pen?.getPointer(this), x, y, width, height) }

fun GdipDrawRectangles(graphics: CPointer<*>?, pen: CPointer<*>?, rects: CPointer<*>?, count: Int): Int = proc(procs, 443, "gdiplus.dll", "GdipDrawRectangles").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(pen), address(rects), count)

fun GdipDrawRectangles(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, rects: CValuesRef<*>?, count: Int): Int = memScoped { GdipDrawRectangles(graphics?.getPointer(this), pen?.getPointer(this), rects?.getPointer(this), count) }

fun GdipDrawRectanglesI(graphics: CPointer<*>?, pen: CPointer<*>?, rects: CPointer<*>?, count: Int): Int = proc(procs, 444, "gdiplus.dll", "GdipDrawRectanglesI").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(pen), address(rects), count)

fun GdipDrawRectanglesI(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, rects: CValuesRef<*>?, count: Int): Int = memScoped { GdipDrawRectanglesI(graphics?.getPointer(this), pen?.getPointer(this), rects?.getPointer(this), count) }

fun GdipDrawEllipse(graphics: CPointer<*>?, pen: CPointer<*>?, x: Float, y: Float, width: Float, height: Float): Int = proc(procs, 445, "gdiplus.dll", "GdipDrawEllipse").toCPointer<CFunction<(Long, Long, Float, Float, Float, Float) -> Int>>()!!(address(graphics), address(pen), x, y, width, height)

fun GdipDrawEllipse(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, x: Float, y: Float, width: Float, height: Float): Int = memScoped { GdipDrawEllipse(graphics?.getPointer(this), pen?.getPointer(this), x, y, width, height) }

fun GdipDrawEllipseI(graphics: CPointer<*>?, pen: CPointer<*>?, x: Int, y: Int, width: Int, height: Int): Int = proc(procs, 446, "gdiplus.dll", "GdipDrawEllipseI").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int) -> Int>>()!!(address(graphics), address(pen), x, y, width, height)

fun GdipDrawEllipseI(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, x: Int, y: Int, width: Int, height: Int): Int = memScoped { GdipDrawEllipseI(graphics?.getPointer(this), pen?.getPointer(this), x, y, width, height) }

fun GdipDrawPie(graphics: CPointer<*>?, pen: CPointer<*>?, x: Float, y: Float, width: Float, height: Float, startAngle: Float, sweepAngle: Float): Int = proc(procs, 447, "gdiplus.dll", "GdipDrawPie").toCPointer<CFunction<(Long, Long, Float, Float, Float, Float, Float, Float) -> Int>>()!!(address(graphics), address(pen), x, y, width, height, startAngle, sweepAngle)

fun GdipDrawPie(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, x: Float, y: Float, width: Float, height: Float, startAngle: Float, sweepAngle: Float): Int = memScoped { GdipDrawPie(graphics?.getPointer(this), pen?.getPointer(this), x, y, width, height, startAngle, sweepAngle) }

fun GdipDrawPieI(graphics: CPointer<*>?, pen: CPointer<*>?, x: Int, y: Int, width: Int, height: Int, startAngle: Float, sweepAngle: Float): Int = proc(procs, 448, "gdiplus.dll", "GdipDrawPieI").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Float, Float) -> Int>>()!!(address(graphics), address(pen), x, y, width, height, startAngle, sweepAngle)

fun GdipDrawPieI(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, x: Int, y: Int, width: Int, height: Int, startAngle: Float, sweepAngle: Float): Int = memScoped { GdipDrawPieI(graphics?.getPointer(this), pen?.getPointer(this), x, y, width, height, startAngle, sweepAngle) }

fun GdipDrawPolygon(graphics: CPointer<*>?, pen: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 449, "gdiplus.dll", "GdipDrawPolygon").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(pen), address(points), count)

fun GdipDrawPolygon(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipDrawPolygon(graphics?.getPointer(this), pen?.getPointer(this), points?.getPointer(this), count) }

fun GdipDrawPolygonI(graphics: CPointer<*>?, pen: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 450, "gdiplus.dll", "GdipDrawPolygonI").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(pen), address(points), count)

fun GdipDrawPolygonI(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipDrawPolygonI(graphics?.getPointer(this), pen?.getPointer(this), points?.getPointer(this), count) }

fun GdipDrawPath(graphics: CPointer<*>?, pen: CPointer<*>?, path: CPointer<*>?): Int = proc(procs, 451, "gdiplus.dll", "GdipDrawPath").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(graphics), address(pen), address(path))

fun GdipDrawPath(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, path: CValuesRef<*>?): Int = memScoped { GdipDrawPath(graphics?.getPointer(this), pen?.getPointer(this), path?.getPointer(this)) }

fun GdipDrawCurve(graphics: CPointer<*>?, pen: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 452, "gdiplus.dll", "GdipDrawCurve").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(pen), address(points), count)

fun GdipDrawCurve(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipDrawCurve(graphics?.getPointer(this), pen?.getPointer(this), points?.getPointer(this), count) }

fun GdipDrawCurveI(graphics: CPointer<*>?, pen: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 453, "gdiplus.dll", "GdipDrawCurveI").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(pen), address(points), count)

fun GdipDrawCurveI(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipDrawCurveI(graphics?.getPointer(this), pen?.getPointer(this), points?.getPointer(this), count) }

fun GdipDrawCurve2(graphics: CPointer<*>?, pen: CPointer<*>?, points: CPointer<*>?, count: Int, tension: Float): Int = proc(procs, 454, "gdiplus.dll", "GdipDrawCurve2").toCPointer<CFunction<(Long, Long, Long, Int, Float) -> Int>>()!!(address(graphics), address(pen), address(points), count, tension)

fun GdipDrawCurve2(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, tension: Float): Int = memScoped { GdipDrawCurve2(graphics?.getPointer(this), pen?.getPointer(this), points?.getPointer(this), count, tension) }

fun GdipDrawCurve2I(graphics: CPointer<*>?, pen: CPointer<*>?, points: CPointer<*>?, count: Int, tension: Float): Int = proc(procs, 455, "gdiplus.dll", "GdipDrawCurve2I").toCPointer<CFunction<(Long, Long, Long, Int, Float) -> Int>>()!!(address(graphics), address(pen), address(points), count, tension)

fun GdipDrawCurve2I(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, tension: Float): Int = memScoped { GdipDrawCurve2I(graphics?.getPointer(this), pen?.getPointer(this), points?.getPointer(this), count, tension) }

fun GdipDrawCurve3(graphics: CPointer<*>?, pen: CPointer<*>?, points: CPointer<*>?, count: Int, offset: Int, numberOfSegments: Int, tension: Float): Int = proc(procs, 456, "gdiplus.dll", "GdipDrawCurve3").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Float) -> Int>>()!!(address(graphics), address(pen), address(points), count, offset, numberOfSegments, tension)

fun GdipDrawCurve3(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, offset: Int, numberOfSegments: Int, tension: Float): Int = memScoped { GdipDrawCurve3(graphics?.getPointer(this), pen?.getPointer(this), points?.getPointer(this), count, offset, numberOfSegments, tension) }

fun GdipDrawCurve3I(graphics: CPointer<*>?, pen: CPointer<*>?, points: CPointer<*>?, count: Int, offset: Int, numberOfSegments: Int, tension: Float): Int = proc(procs, 457, "gdiplus.dll", "GdipDrawCurve3I").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Float) -> Int>>()!!(address(graphics), address(pen), address(points), count, offset, numberOfSegments, tension)

fun GdipDrawCurve3I(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, offset: Int, numberOfSegments: Int, tension: Float): Int = memScoped { GdipDrawCurve3I(graphics?.getPointer(this), pen?.getPointer(this), points?.getPointer(this), count, offset, numberOfSegments, tension) }

fun GdipDrawClosedCurve(graphics: CPointer<*>?, pen: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 458, "gdiplus.dll", "GdipDrawClosedCurve").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(pen), address(points), count)

fun GdipDrawClosedCurve(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipDrawClosedCurve(graphics?.getPointer(this), pen?.getPointer(this), points?.getPointer(this), count) }

fun GdipDrawClosedCurveI(graphics: CPointer<*>?, pen: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 459, "gdiplus.dll", "GdipDrawClosedCurveI").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(pen), address(points), count)

fun GdipDrawClosedCurveI(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipDrawClosedCurveI(graphics?.getPointer(this), pen?.getPointer(this), points?.getPointer(this), count) }

fun GdipDrawClosedCurve2(graphics: CPointer<*>?, pen: CPointer<*>?, points: CPointer<*>?, count: Int, tension: Float): Int = proc(procs, 460, "gdiplus.dll", "GdipDrawClosedCurve2").toCPointer<CFunction<(Long, Long, Long, Int, Float) -> Int>>()!!(address(graphics), address(pen), address(points), count, tension)

fun GdipDrawClosedCurve2(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, tension: Float): Int = memScoped { GdipDrawClosedCurve2(graphics?.getPointer(this), pen?.getPointer(this), points?.getPointer(this), count, tension) }

fun GdipDrawClosedCurve2I(graphics: CPointer<*>?, pen: CPointer<*>?, points: CPointer<*>?, count: Int, tension: Float): Int = proc(procs, 461, "gdiplus.dll", "GdipDrawClosedCurve2I").toCPointer<CFunction<(Long, Long, Long, Int, Float) -> Int>>()!!(address(graphics), address(pen), address(points), count, tension)

fun GdipDrawClosedCurve2I(graphics: CValuesRef<*>?, pen: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, tension: Float): Int = memScoped { GdipDrawClosedCurve2I(graphics?.getPointer(this), pen?.getPointer(this), points?.getPointer(this), count, tension) }

fun GdipGraphicsClear(graphics: CPointer<*>?, color: UInt): Int = proc(procs, 462, "gdiplus.dll", "GdipGraphicsClear").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(graphics), color.toInt())

fun GdipGraphicsClear(graphics: CValuesRef<*>?, color: UInt): Int = memScoped { GdipGraphicsClear(graphics?.getPointer(this), color) }

fun GdipFillRectangle(graphics: CPointer<*>?, brush: CPointer<*>?, x: Float, y: Float, width: Float, height: Float): Int = proc(procs, 463, "gdiplus.dll", "GdipFillRectangle").toCPointer<CFunction<(Long, Long, Float, Float, Float, Float) -> Int>>()!!(address(graphics), address(brush), x, y, width, height)

fun GdipFillRectangle(graphics: CValuesRef<*>?, brush: CValuesRef<*>?, x: Float, y: Float, width: Float, height: Float): Int = memScoped { GdipFillRectangle(graphics?.getPointer(this), brush?.getPointer(this), x, y, width, height) }

fun GdipFillRectangleI(graphics: CPointer<*>?, brush: CPointer<*>?, x: Int, y: Int, width: Int, height: Int): Int = proc(procs, 464, "gdiplus.dll", "GdipFillRectangleI").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int) -> Int>>()!!(address(graphics), address(brush), x, y, width, height)

fun GdipFillRectangleI(graphics: CValuesRef<*>?, brush: CValuesRef<*>?, x: Int, y: Int, width: Int, height: Int): Int = memScoped { GdipFillRectangleI(graphics?.getPointer(this), brush?.getPointer(this), x, y, width, height) }

fun GdipFillRectangles(graphics: CPointer<*>?, brush: CPointer<*>?, rects: CPointer<*>?, count: Int): Int = proc(procs, 465, "gdiplus.dll", "GdipFillRectangles").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(brush), address(rects), count)

fun GdipFillRectangles(graphics: CValuesRef<*>?, brush: CValuesRef<*>?, rects: CValuesRef<*>?, count: Int): Int = memScoped { GdipFillRectangles(graphics?.getPointer(this), brush?.getPointer(this), rects?.getPointer(this), count) }

fun GdipFillRectanglesI(graphics: CPointer<*>?, brush: CPointer<*>?, rects: CPointer<*>?, count: Int): Int = proc(procs, 466, "gdiplus.dll", "GdipFillRectanglesI").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(brush), address(rects), count)

fun GdipFillRectanglesI(graphics: CValuesRef<*>?, brush: CValuesRef<*>?, rects: CValuesRef<*>?, count: Int): Int = memScoped { GdipFillRectanglesI(graphics?.getPointer(this), brush?.getPointer(this), rects?.getPointer(this), count) }

fun GdipFillPolygon(graphics: CPointer<*>?, brush: CPointer<*>?, points: CPointer<*>?, count: Int, fillMode: Int): Int = proc(procs, 467, "gdiplus.dll", "GdipFillPolygon").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(graphics), address(brush), address(points), count, fillMode)

fun GdipFillPolygon(graphics: CValuesRef<*>?, brush: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, fillMode: Int): Int = memScoped { GdipFillPolygon(graphics?.getPointer(this), brush?.getPointer(this), points?.getPointer(this), count, fillMode) }

fun GdipFillPolygonI(graphics: CPointer<*>?, brush: CPointer<*>?, points: CPointer<*>?, count: Int, fillMode: Int): Int = proc(procs, 468, "gdiplus.dll", "GdipFillPolygonI").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(graphics), address(brush), address(points), count, fillMode)

fun GdipFillPolygonI(graphics: CValuesRef<*>?, brush: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, fillMode: Int): Int = memScoped { GdipFillPolygonI(graphics?.getPointer(this), brush?.getPointer(this), points?.getPointer(this), count, fillMode) }

fun GdipFillPolygon2(graphics: CPointer<*>?, brush: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 469, "gdiplus.dll", "GdipFillPolygon2").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(brush), address(points), count)

fun GdipFillPolygon2(graphics: CValuesRef<*>?, brush: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipFillPolygon2(graphics?.getPointer(this), brush?.getPointer(this), points?.getPointer(this), count) }

fun GdipFillPolygon2I(graphics: CPointer<*>?, brush: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 470, "gdiplus.dll", "GdipFillPolygon2I").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(brush), address(points), count)

fun GdipFillPolygon2I(graphics: CValuesRef<*>?, brush: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipFillPolygon2I(graphics?.getPointer(this), brush?.getPointer(this), points?.getPointer(this), count) }

fun GdipFillEllipse(graphics: CPointer<*>?, brush: CPointer<*>?, x: Float, y: Float, width: Float, height: Float): Int = proc(procs, 471, "gdiplus.dll", "GdipFillEllipse").toCPointer<CFunction<(Long, Long, Float, Float, Float, Float) -> Int>>()!!(address(graphics), address(brush), x, y, width, height)

fun GdipFillEllipse(graphics: CValuesRef<*>?, brush: CValuesRef<*>?, x: Float, y: Float, width: Float, height: Float): Int = memScoped { GdipFillEllipse(graphics?.getPointer(this), brush?.getPointer(this), x, y, width, height) }

fun GdipFillEllipseI(graphics: CPointer<*>?, brush: CPointer<*>?, x: Int, y: Int, width: Int, height: Int): Int = proc(procs, 472, "gdiplus.dll", "GdipFillEllipseI").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int) -> Int>>()!!(address(graphics), address(brush), x, y, width, height)

fun GdipFillEllipseI(graphics: CValuesRef<*>?, brush: CValuesRef<*>?, x: Int, y: Int, width: Int, height: Int): Int = memScoped { GdipFillEllipseI(graphics?.getPointer(this), brush?.getPointer(this), x, y, width, height) }

fun GdipFillPie(graphics: CPointer<*>?, brush: CPointer<*>?, x: Float, y: Float, width: Float, height: Float, startAngle: Float, sweepAngle: Float): Int = proc(procs, 473, "gdiplus.dll", "GdipFillPie").toCPointer<CFunction<(Long, Long, Float, Float, Float, Float, Float, Float) -> Int>>()!!(address(graphics), address(brush), x, y, width, height, startAngle, sweepAngle)

fun GdipFillPie(graphics: CValuesRef<*>?, brush: CValuesRef<*>?, x: Float, y: Float, width: Float, height: Float, startAngle: Float, sweepAngle: Float): Int = memScoped { GdipFillPie(graphics?.getPointer(this), brush?.getPointer(this), x, y, width, height, startAngle, sweepAngle) }

fun GdipFillPieI(graphics: CPointer<*>?, brush: CPointer<*>?, x: Int, y: Int, width: Int, height: Int, startAngle: Float, sweepAngle: Float): Int = proc(procs, 474, "gdiplus.dll", "GdipFillPieI").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Float, Float) -> Int>>()!!(address(graphics), address(brush), x, y, width, height, startAngle, sweepAngle)

fun GdipFillPieI(graphics: CValuesRef<*>?, brush: CValuesRef<*>?, x: Int, y: Int, width: Int, height: Int, startAngle: Float, sweepAngle: Float): Int = memScoped { GdipFillPieI(graphics?.getPointer(this), brush?.getPointer(this), x, y, width, height, startAngle, sweepAngle) }

fun GdipFillPath(graphics: CPointer<*>?, brush: CPointer<*>?, path: CPointer<*>?): Int = proc(procs, 475, "gdiplus.dll", "GdipFillPath").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(graphics), address(brush), address(path))

fun GdipFillPath(graphics: CValuesRef<*>?, brush: CValuesRef<*>?, path: CValuesRef<*>?): Int = memScoped { GdipFillPath(graphics?.getPointer(this), brush?.getPointer(this), path?.getPointer(this)) }

fun GdipFillClosedCurve(graphics: CPointer<*>?, brush: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 476, "gdiplus.dll", "GdipFillClosedCurve").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(brush), address(points), count)

fun GdipFillClosedCurve(graphics: CValuesRef<*>?, brush: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipFillClosedCurve(graphics?.getPointer(this), brush?.getPointer(this), points?.getPointer(this), count) }

fun GdipFillClosedCurveI(graphics: CPointer<*>?, brush: CPointer<*>?, points: CPointer<*>?, count: Int): Int = proc(procs, 477, "gdiplus.dll", "GdipFillClosedCurveI").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(brush), address(points), count)

fun GdipFillClosedCurveI(graphics: CValuesRef<*>?, brush: CValuesRef<*>?, points: CValuesRef<*>?, count: Int): Int = memScoped { GdipFillClosedCurveI(graphics?.getPointer(this), brush?.getPointer(this), points?.getPointer(this), count) }

fun GdipFillClosedCurve2(graphics: CPointer<*>?, brush: CPointer<*>?, points: CPointer<*>?, count: Int, tension: Float, fillMode: Int): Int = proc(procs, 478, "gdiplus.dll", "GdipFillClosedCurve2").toCPointer<CFunction<(Long, Long, Long, Int, Float, Int) -> Int>>()!!(address(graphics), address(brush), address(points), count, tension, fillMode)

fun GdipFillClosedCurve2(graphics: CValuesRef<*>?, brush: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, tension: Float, fillMode: Int): Int = memScoped { GdipFillClosedCurve2(graphics?.getPointer(this), brush?.getPointer(this), points?.getPointer(this), count, tension, fillMode) }

fun GdipFillClosedCurve2I(graphics: CPointer<*>?, brush: CPointer<*>?, points: CPointer<*>?, count: Int, tension: Float, fillMode: Int): Int = proc(procs, 479, "gdiplus.dll", "GdipFillClosedCurve2I").toCPointer<CFunction<(Long, Long, Long, Int, Float, Int) -> Int>>()!!(address(graphics), address(brush), address(points), count, tension, fillMode)

fun GdipFillClosedCurve2I(graphics: CValuesRef<*>?, brush: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, tension: Float, fillMode: Int): Int = memScoped { GdipFillClosedCurve2I(graphics?.getPointer(this), brush?.getPointer(this), points?.getPointer(this), count, tension, fillMode) }

fun GdipFillRegion(graphics: CPointer<*>?, brush: CPointer<*>?, region: CPointer<*>?): Int = proc(procs, 480, "gdiplus.dll", "GdipFillRegion").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(graphics), address(brush), address(region))

fun GdipFillRegion(graphics: CValuesRef<*>?, brush: CValuesRef<*>?, region: CValuesRef<*>?): Int = memScoped { GdipFillRegion(graphics?.getPointer(this), brush?.getPointer(this), region?.getPointer(this)) }

fun GdipDrawImageFX(graphics: CPointer<*>?, image: CPointer<*>?, source: CPointer<*>?, xForm: CPointer<*>?, effect: CPointer<*>?, imageAttributes: CPointer<*>?, srcUnit: Int): Int = proc(procs, 481, "gdiplus.dll", "GdipDrawImageFX").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(image), address(source), address(xForm), address(effect), address(imageAttributes), srcUnit)

fun GdipDrawImageFX(graphics: CValuesRef<*>?, image: CValuesRef<*>?, source: CValuesRef<*>?, xForm: CValuesRef<*>?, effect: CValuesRef<*>?, imageAttributes: CValuesRef<*>?, srcUnit: Int): Int = memScoped { GdipDrawImageFX(graphics?.getPointer(this), image?.getPointer(this), source?.getPointer(this), xForm?.getPointer(this), effect?.getPointer(this), imageAttributes?.getPointer(this), srcUnit) }

fun GdipDrawImage(graphics: CPointer<*>?, image: CPointer<*>?, x: Float, y: Float): Int = proc(procs, 482, "gdiplus.dll", "GdipDrawImage").toCPointer<CFunction<(Long, Long, Float, Float) -> Int>>()!!(address(graphics), address(image), x, y)

fun GdipDrawImage(graphics: CValuesRef<*>?, image: CValuesRef<*>?, x: Float, y: Float): Int = memScoped { GdipDrawImage(graphics?.getPointer(this), image?.getPointer(this), x, y) }

fun GdipDrawImageI(graphics: CPointer<*>?, image: CPointer<*>?, x: Int, y: Int): Int = proc(procs, 483, "gdiplus.dll", "GdipDrawImageI").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(graphics), address(image), x, y)

fun GdipDrawImageI(graphics: CValuesRef<*>?, image: CValuesRef<*>?, x: Int, y: Int): Int = memScoped { GdipDrawImageI(graphics?.getPointer(this), image?.getPointer(this), x, y) }

fun GdipDrawImageRect(graphics: CPointer<*>?, image: CPointer<*>?, x: Float, y: Float, width: Float, height: Float): Int = proc(procs, 484, "gdiplus.dll", "GdipDrawImageRect").toCPointer<CFunction<(Long, Long, Float, Float, Float, Float) -> Int>>()!!(address(graphics), address(image), x, y, width, height)

fun GdipDrawImageRect(graphics: CValuesRef<*>?, image: CValuesRef<*>?, x: Float, y: Float, width: Float, height: Float): Int = memScoped { GdipDrawImageRect(graphics?.getPointer(this), image?.getPointer(this), x, y, width, height) }

fun GdipDrawImageRectI(graphics: CPointer<*>?, image: CPointer<*>?, x: Int, y: Int, width: Int, height: Int): Int = proc(procs, 485, "gdiplus.dll", "GdipDrawImageRectI").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int) -> Int>>()!!(address(graphics), address(image), x, y, width, height)

fun GdipDrawImageRectI(graphics: CValuesRef<*>?, image: CValuesRef<*>?, x: Int, y: Int, width: Int, height: Int): Int = memScoped { GdipDrawImageRectI(graphics?.getPointer(this), image?.getPointer(this), x, y, width, height) }

fun GdipDrawImagePoints(graphics: CPointer<*>?, image: CPointer<*>?, dstpoints: CPointer<*>?, count: Int): Int = proc(procs, 486, "gdiplus.dll", "GdipDrawImagePoints").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(image), address(dstpoints), count)

fun GdipDrawImagePoints(graphics: CValuesRef<*>?, image: CValuesRef<*>?, dstpoints: CValuesRef<*>?, count: Int): Int = memScoped { GdipDrawImagePoints(graphics?.getPointer(this), image?.getPointer(this), dstpoints?.getPointer(this), count) }

fun GdipDrawImagePointsI(graphics: CPointer<*>?, image: CPointer<*>?, dstpoints: CPointer<*>?, count: Int): Int = proc(procs, 487, "gdiplus.dll", "GdipDrawImagePointsI").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(graphics), address(image), address(dstpoints), count)

fun GdipDrawImagePointsI(graphics: CValuesRef<*>?, image: CValuesRef<*>?, dstpoints: CValuesRef<*>?, count: Int): Int = memScoped { GdipDrawImagePointsI(graphics?.getPointer(this), image?.getPointer(this), dstpoints?.getPointer(this), count) }

fun GdipDrawImagePointRect(graphics: CPointer<*>?, image: CPointer<*>?, x: Float, y: Float, srcx: Float, srcy: Float, srcwidth: Float, srcheight: Float, srcUnit: Int): Int = proc(procs, 488, "gdiplus.dll", "GdipDrawImagePointRect").toCPointer<CFunction<(Long, Long, Float, Float, Float, Float, Float, Float, Int) -> Int>>()!!(address(graphics), address(image), x, y, srcx, srcy, srcwidth, srcheight, srcUnit)

fun GdipDrawImagePointRect(graphics: CValuesRef<*>?, image: CValuesRef<*>?, x: Float, y: Float, srcx: Float, srcy: Float, srcwidth: Float, srcheight: Float, srcUnit: Int): Int = memScoped { GdipDrawImagePointRect(graphics?.getPointer(this), image?.getPointer(this), x, y, srcx, srcy, srcwidth, srcheight, srcUnit) }

fun GdipDrawImagePointRectI(graphics: CPointer<*>?, image: CPointer<*>?, x: Int, y: Int, srcx: Int, srcy: Int, srcwidth: Int, srcheight: Int, srcUnit: Int): Int = proc(procs, 489, "gdiplus.dll", "GdipDrawImagePointRectI").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int, Int, Int) -> Int>>()!!(address(graphics), address(image), x, y, srcx, srcy, srcwidth, srcheight, srcUnit)

fun GdipDrawImagePointRectI(graphics: CValuesRef<*>?, image: CValuesRef<*>?, x: Int, y: Int, srcx: Int, srcy: Int, srcwidth: Int, srcheight: Int, srcUnit: Int): Int = memScoped { GdipDrawImagePointRectI(graphics?.getPointer(this), image?.getPointer(this), x, y, srcx, srcy, srcwidth, srcheight, srcUnit) }

fun GdipDrawImageRectRect(graphics: CPointer<*>?, image: CPointer<*>?, dstx: Float, dsty: Float, dstwidth: Float, dstheight: Float, srcx: Float, srcy: Float, srcwidth: Float, srcheight: Float, srcUnit: Int, imageAttributes: CPointer<*>?, callback: Long, callbackData: CPointer<*>?): Int = proc(procs, 490, "gdiplus.dll", "GdipDrawImageRectRect").toCPointer<CFunction<(Long, Long, Float, Float, Float, Float, Float, Float, Float, Float, Int, Long, Long, Long) -> Int>>()!!(address(graphics), address(image), dstx, dsty, dstwidth, dstheight, srcx, srcy, srcwidth, srcheight, srcUnit, address(imageAttributes), callback, address(callbackData))

fun GdipDrawImageRectRect(graphics: CValuesRef<*>?, image: CValuesRef<*>?, dstx: Float, dsty: Float, dstwidth: Float, dstheight: Float, srcx: Float, srcy: Float, srcwidth: Float, srcheight: Float, srcUnit: Int, imageAttributes: CValuesRef<*>?, callback: Long, callbackData: CValuesRef<*>?): Int = memScoped { GdipDrawImageRectRect(graphics?.getPointer(this), image?.getPointer(this), dstx, dsty, dstwidth, dstheight, srcx, srcy, srcwidth, srcheight, srcUnit, imageAttributes?.getPointer(this), callback, callbackData?.getPointer(this)) }

fun GdipDrawImageRectRectI(graphics: CPointer<*>?, image: CPointer<*>?, dstx: Int, dsty: Int, dstwidth: Int, dstheight: Int, srcx: Int, srcy: Int, srcwidth: Int, srcheight: Int, srcUnit: Int, imageAttributes: CPointer<*>?, callback: Long, callbackData: CPointer<*>?): Int = proc(procs, 491, "gdiplus.dll", "GdipDrawImageRectRectI").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int, Int, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(graphics), address(image), dstx, dsty, dstwidth, dstheight, srcx, srcy, srcwidth, srcheight, srcUnit, address(imageAttributes), callback, address(callbackData))

fun GdipDrawImageRectRectI(graphics: CValuesRef<*>?, image: CValuesRef<*>?, dstx: Int, dsty: Int, dstwidth: Int, dstheight: Int, srcx: Int, srcy: Int, srcwidth: Int, srcheight: Int, srcUnit: Int, imageAttributes: CValuesRef<*>?, callback: Long, callbackData: CValuesRef<*>?): Int = memScoped { GdipDrawImageRectRectI(graphics?.getPointer(this), image?.getPointer(this), dstx, dsty, dstwidth, dstheight, srcx, srcy, srcwidth, srcheight, srcUnit, imageAttributes?.getPointer(this), callback, callbackData?.getPointer(this)) }

fun GdipDrawImagePointsRect(graphics: CPointer<*>?, image: CPointer<*>?, points: CPointer<*>?, count: Int, srcx: Float, srcy: Float, srcwidth: Float, srcheight: Float, srcUnit: Int, imageAttributes: CPointer<*>?, callback: Long, callbackData: CPointer<*>?): Int = proc(procs, 492, "gdiplus.dll", "GdipDrawImagePointsRect").toCPointer<CFunction<(Long, Long, Long, Int, Float, Float, Float, Float, Int, Long, Long, Long) -> Int>>()!!(address(graphics), address(image), address(points), count, srcx, srcy, srcwidth, srcheight, srcUnit, address(imageAttributes), callback, address(callbackData))

fun GdipDrawImagePointsRect(graphics: CValuesRef<*>?, image: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, srcx: Float, srcy: Float, srcwidth: Float, srcheight: Float, srcUnit: Int, imageAttributes: CValuesRef<*>?, callback: Long, callbackData: CValuesRef<*>?): Int = memScoped { GdipDrawImagePointsRect(graphics?.getPointer(this), image?.getPointer(this), points?.getPointer(this), count, srcx, srcy, srcwidth, srcheight, srcUnit, imageAttributes?.getPointer(this), callback, callbackData?.getPointer(this)) }

fun GdipDrawImagePointsRectI(graphics: CPointer<*>?, image: CPointer<*>?, points: CPointer<*>?, count: Int, srcx: Int, srcy: Int, srcwidth: Int, srcheight: Int, srcUnit: Int, imageAttributes: CPointer<*>?, callback: Long, callbackData: CPointer<*>?): Int = proc(procs, 493, "gdiplus.dll", "GdipDrawImagePointsRectI").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(graphics), address(image), address(points), count, srcx, srcy, srcwidth, srcheight, srcUnit, address(imageAttributes), callback, address(callbackData))

fun GdipDrawImagePointsRectI(graphics: CValuesRef<*>?, image: CValuesRef<*>?, points: CValuesRef<*>?, count: Int, srcx: Int, srcy: Int, srcwidth: Int, srcheight: Int, srcUnit: Int, imageAttributes: CValuesRef<*>?, callback: Long, callbackData: CValuesRef<*>?): Int = memScoped { GdipDrawImagePointsRectI(graphics?.getPointer(this), image?.getPointer(this), points?.getPointer(this), count, srcx, srcy, srcwidth, srcheight, srcUnit, imageAttributes?.getPointer(this), callback, callbackData?.getPointer(this)) }

fun GdipEnumerateMetafileDestPoint(graphics: CPointer<*>?, metafile: CPointer<*>?, destPoint: CPointer<*>?, callback: Long, callbackData: CPointer<*>?, imageAttributes: CPointer<*>?): Int = proc(procs, 494, "gdiplus.dll", "GdipEnumerateMetafileDestPoint").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(graphics), address(metafile), address(destPoint), callback, address(callbackData), address(imageAttributes))

fun GdipEnumerateMetafileDestPoint(graphics: CValuesRef<*>?, metafile: CValuesRef<*>?, destPoint: CValuesRef<*>?, callback: Long, callbackData: CValuesRef<*>?, imageAttributes: CValuesRef<*>?): Int = memScoped { GdipEnumerateMetafileDestPoint(graphics?.getPointer(this), metafile?.getPointer(this), destPoint?.getPointer(this), callback, callbackData?.getPointer(this), imageAttributes?.getPointer(this)) }

fun GdipEnumerateMetafileDestPointI(graphics: CPointer<*>?, metafile: CPointer<*>?, destPoint: CPointer<*>?, callback: Long, callbackData: CPointer<*>?, imageAttributes: CPointer<*>?): Int = proc(procs, 495, "gdiplus.dll", "GdipEnumerateMetafileDestPointI").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(graphics), address(metafile), address(destPoint), callback, address(callbackData), address(imageAttributes))

fun GdipEnumerateMetafileDestPointI(graphics: CValuesRef<*>?, metafile: CValuesRef<*>?, destPoint: CValuesRef<*>?, callback: Long, callbackData: CValuesRef<*>?, imageAttributes: CValuesRef<*>?): Int = memScoped { GdipEnumerateMetafileDestPointI(graphics?.getPointer(this), metafile?.getPointer(this), destPoint?.getPointer(this), callback, callbackData?.getPointer(this), imageAttributes?.getPointer(this)) }

fun GdipEnumerateMetafileDestRect(graphics: CPointer<*>?, metafile: CPointer<*>?, destRect: CPointer<*>?, callback: Long, callbackData: CPointer<*>?, imageAttributes: CPointer<*>?): Int = proc(procs, 496, "gdiplus.dll", "GdipEnumerateMetafileDestRect").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(graphics), address(metafile), address(destRect), callback, address(callbackData), address(imageAttributes))

fun GdipEnumerateMetafileDestRect(graphics: CValuesRef<*>?, metafile: CValuesRef<*>?, destRect: CValuesRef<*>?, callback: Long, callbackData: CValuesRef<*>?, imageAttributes: CValuesRef<*>?): Int = memScoped { GdipEnumerateMetafileDestRect(graphics?.getPointer(this), metafile?.getPointer(this), destRect?.getPointer(this), callback, callbackData?.getPointer(this), imageAttributes?.getPointer(this)) }

fun GdipEnumerateMetafileDestRectI(graphics: CPointer<*>?, metafile: CPointer<*>?, destRect: CPointer<*>?, callback: Long, callbackData: CPointer<*>?, imageAttributes: CPointer<*>?): Int = proc(procs, 497, "gdiplus.dll", "GdipEnumerateMetafileDestRectI").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(graphics), address(metafile), address(destRect), callback, address(callbackData), address(imageAttributes))

fun GdipEnumerateMetafileDestRectI(graphics: CValuesRef<*>?, metafile: CValuesRef<*>?, destRect: CValuesRef<*>?, callback: Long, callbackData: CValuesRef<*>?, imageAttributes: CValuesRef<*>?): Int = memScoped { GdipEnumerateMetafileDestRectI(graphics?.getPointer(this), metafile?.getPointer(this), destRect?.getPointer(this), callback, callbackData?.getPointer(this), imageAttributes?.getPointer(this)) }

fun GdipEnumerateMetafileDestPoints(graphics: CPointer<*>?, metafile: CPointer<*>?, destPoints: CPointer<*>?, count: Int, callback: Long, callbackData: CPointer<*>?, imageAttributes: CPointer<*>?): Int = proc(procs, 498, "gdiplus.dll", "GdipEnumerateMetafileDestPoints").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(graphics), address(metafile), address(destPoints), count, callback, address(callbackData), address(imageAttributes))

fun GdipEnumerateMetafileDestPoints(graphics: CValuesRef<*>?, metafile: CValuesRef<*>?, destPoints: CValuesRef<*>?, count: Int, callback: Long, callbackData: CValuesRef<*>?, imageAttributes: CValuesRef<*>?): Int = memScoped { GdipEnumerateMetafileDestPoints(graphics?.getPointer(this), metafile?.getPointer(this), destPoints?.getPointer(this), count, callback, callbackData?.getPointer(this), imageAttributes?.getPointer(this)) }

fun GdipEnumerateMetafileDestPointsI(graphics: CPointer<*>?, metafile: CPointer<*>?, destPoints: CPointer<*>?, count: Int, callback: Long, callbackData: CPointer<*>?, imageAttributes: CPointer<*>?): Int = proc(procs, 499, "gdiplus.dll", "GdipEnumerateMetafileDestPointsI").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(graphics), address(metafile), address(destPoints), count, callback, address(callbackData), address(imageAttributes))

fun GdipEnumerateMetafileDestPointsI(graphics: CValuesRef<*>?, metafile: CValuesRef<*>?, destPoints: CValuesRef<*>?, count: Int, callback: Long, callbackData: CValuesRef<*>?, imageAttributes: CValuesRef<*>?): Int = memScoped { GdipEnumerateMetafileDestPointsI(graphics?.getPointer(this), metafile?.getPointer(this), destPoints?.getPointer(this), count, callback, callbackData?.getPointer(this), imageAttributes?.getPointer(this)) }

fun GdipEnumerateMetafileSrcRectDestPoint(graphics: CPointer<*>?, metafile: CPointer<*>?, destPoint: CPointer<*>?, srcRect: CPointer<*>?, srcUnit: Int, callback: Long, callbackData: CPointer<*>?, imageAttributes: CPointer<*>?): Int = proc(procs, 500, "gdiplus.dll", "GdipEnumerateMetafileSrcRectDestPoint").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(graphics), address(metafile), address(destPoint), address(srcRect), srcUnit, callback, address(callbackData), address(imageAttributes))

fun GdipEnumerateMetafileSrcRectDestPoint(graphics: CValuesRef<*>?, metafile: CValuesRef<*>?, destPoint: CValuesRef<*>?, srcRect: CValuesRef<*>?, srcUnit: Int, callback: Long, callbackData: CValuesRef<*>?, imageAttributes: CValuesRef<*>?): Int = memScoped { GdipEnumerateMetafileSrcRectDestPoint(graphics?.getPointer(this), metafile?.getPointer(this), destPoint?.getPointer(this), srcRect?.getPointer(this), srcUnit, callback, callbackData?.getPointer(this), imageAttributes?.getPointer(this)) }

fun GdipEnumerateMetafileSrcRectDestPointI(graphics: CPointer<*>?, metafile: CPointer<*>?, destPoint: CPointer<*>?, srcRect: CPointer<*>?, srcUnit: Int, callback: Long, callbackData: CPointer<*>?, imageAttributes: CPointer<*>?): Int = proc(procs, 501, "gdiplus.dll", "GdipEnumerateMetafileSrcRectDestPointI").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(graphics), address(metafile), address(destPoint), address(srcRect), srcUnit, callback, address(callbackData), address(imageAttributes))

fun GdipEnumerateMetafileSrcRectDestPointI(graphics: CValuesRef<*>?, metafile: CValuesRef<*>?, destPoint: CValuesRef<*>?, srcRect: CValuesRef<*>?, srcUnit: Int, callback: Long, callbackData: CValuesRef<*>?, imageAttributes: CValuesRef<*>?): Int = memScoped { GdipEnumerateMetafileSrcRectDestPointI(graphics?.getPointer(this), metafile?.getPointer(this), destPoint?.getPointer(this), srcRect?.getPointer(this), srcUnit, callback, callbackData?.getPointer(this), imageAttributes?.getPointer(this)) }

fun GdipEnumerateMetafileSrcRectDestRect(graphics: CPointer<*>?, metafile: CPointer<*>?, destRect: CPointer<*>?, srcRect: CPointer<*>?, srcUnit: Int, callback: Long, callbackData: CPointer<*>?, imageAttributes: CPointer<*>?): Int = proc(procs, 502, "gdiplus.dll", "GdipEnumerateMetafileSrcRectDestRect").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(graphics), address(metafile), address(destRect), address(srcRect), srcUnit, callback, address(callbackData), address(imageAttributes))

fun GdipEnumerateMetafileSrcRectDestRect(graphics: CValuesRef<*>?, metafile: CValuesRef<*>?, destRect: CValuesRef<*>?, srcRect: CValuesRef<*>?, srcUnit: Int, callback: Long, callbackData: CValuesRef<*>?, imageAttributes: CValuesRef<*>?): Int = memScoped { GdipEnumerateMetafileSrcRectDestRect(graphics?.getPointer(this), metafile?.getPointer(this), destRect?.getPointer(this), srcRect?.getPointer(this), srcUnit, callback, callbackData?.getPointer(this), imageAttributes?.getPointer(this)) }

fun GdipEnumerateMetafileSrcRectDestRectI(graphics: CPointer<*>?, metafile: CPointer<*>?, destRect: CPointer<*>?, srcRect: CPointer<*>?, srcUnit: Int, callback: Long, callbackData: CPointer<*>?, imageAttributes: CPointer<*>?): Int = proc(procs, 503, "gdiplus.dll", "GdipEnumerateMetafileSrcRectDestRectI").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(graphics), address(metafile), address(destRect), address(srcRect), srcUnit, callback, address(callbackData), address(imageAttributes))

fun GdipEnumerateMetafileSrcRectDestRectI(graphics: CValuesRef<*>?, metafile: CValuesRef<*>?, destRect: CValuesRef<*>?, srcRect: CValuesRef<*>?, srcUnit: Int, callback: Long, callbackData: CValuesRef<*>?, imageAttributes: CValuesRef<*>?): Int = memScoped { GdipEnumerateMetafileSrcRectDestRectI(graphics?.getPointer(this), metafile?.getPointer(this), destRect?.getPointer(this), srcRect?.getPointer(this), srcUnit, callback, callbackData?.getPointer(this), imageAttributes?.getPointer(this)) }

fun GdipEnumerateMetafileSrcRectDestPoints(graphics: CPointer<*>?, metafile: CPointer<*>?, destPoints: CPointer<*>?, count: Int, srcRect: CPointer<*>?, srcUnit: Int, callback: Long, callbackData: CPointer<*>?, imageAttributes: CPointer<*>?): Int = proc(procs, 504, "gdiplus.dll", "GdipEnumerateMetafileSrcRectDestPoints").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(graphics), address(metafile), address(destPoints), count, address(srcRect), srcUnit, callback, address(callbackData), address(imageAttributes))

fun GdipEnumerateMetafileSrcRectDestPoints(graphics: CValuesRef<*>?, metafile: CValuesRef<*>?, destPoints: CValuesRef<*>?, count: Int, srcRect: CValuesRef<*>?, srcUnit: Int, callback: Long, callbackData: CValuesRef<*>?, imageAttributes: CValuesRef<*>?): Int = memScoped { GdipEnumerateMetafileSrcRectDestPoints(graphics?.getPointer(this), metafile?.getPointer(this), destPoints?.getPointer(this), count, srcRect?.getPointer(this), srcUnit, callback, callbackData?.getPointer(this), imageAttributes?.getPointer(this)) }

fun GdipEnumerateMetafileSrcRectDestPointsI(graphics: CPointer<*>?, metafile: CPointer<*>?, destPoints: CPointer<*>?, count: Int, srcRect: CPointer<*>?, srcUnit: Int, callback: Long, callbackData: CPointer<*>?, imageAttributes: CPointer<*>?): Int = proc(procs, 505, "gdiplus.dll", "GdipEnumerateMetafileSrcRectDestPointsI").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(graphics), address(metafile), address(destPoints), count, address(srcRect), srcUnit, callback, address(callbackData), address(imageAttributes))

fun GdipEnumerateMetafileSrcRectDestPointsI(graphics: CValuesRef<*>?, metafile: CValuesRef<*>?, destPoints: CValuesRef<*>?, count: Int, srcRect: CValuesRef<*>?, srcUnit: Int, callback: Long, callbackData: CValuesRef<*>?, imageAttributes: CValuesRef<*>?): Int = memScoped { GdipEnumerateMetafileSrcRectDestPointsI(graphics?.getPointer(this), metafile?.getPointer(this), destPoints?.getPointer(this), count, srcRect?.getPointer(this), srcUnit, callback, callbackData?.getPointer(this), imageAttributes?.getPointer(this)) }

fun GdipPlayMetafileRecord(metafile: CPointer<*>?, recordType: Int, flags: UInt, dataSize: UInt, data: CPointer<*>?): Int = proc(procs, 506, "gdiplus.dll", "GdipPlayMetafileRecord").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(metafile), recordType, flags.toInt(), dataSize.toInt(), address(data))

fun GdipPlayMetafileRecord(metafile: CValuesRef<*>?, recordType: Int, flags: UInt, dataSize: UInt, data: CValuesRef<*>?): Int = memScoped { GdipPlayMetafileRecord(metafile?.getPointer(this), recordType, flags, dataSize, data?.getPointer(this)) }

fun GdipSetClipGraphics(graphics: CPointer<*>?, srcgraphics: CPointer<*>?, combineMode: Int): Int = proc(procs, 507, "gdiplus.dll", "GdipSetClipGraphics").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(graphics), address(srcgraphics), combineMode)

fun GdipSetClipGraphics(graphics: CValuesRef<*>?, srcgraphics: CValuesRef<*>?, combineMode: Int): Int = memScoped { GdipSetClipGraphics(graphics?.getPointer(this), srcgraphics?.getPointer(this), combineMode) }

fun GdipSetClipRect(graphics: CPointer<*>?, x: Float, y: Float, width: Float, height: Float, combineMode: Int): Int = proc(procs, 508, "gdiplus.dll", "GdipSetClipRect").toCPointer<CFunction<(Long, Float, Float, Float, Float, Int) -> Int>>()!!(address(graphics), x, y, width, height, combineMode)

fun GdipSetClipRect(graphics: CValuesRef<*>?, x: Float, y: Float, width: Float, height: Float, combineMode: Int): Int = memScoped { GdipSetClipRect(graphics?.getPointer(this), x, y, width, height, combineMode) }

fun GdipSetClipRectI(graphics: CPointer<*>?, x: Int, y: Int, width: Int, height: Int, combineMode: Int): Int = proc(procs, 509, "gdiplus.dll", "GdipSetClipRectI").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(graphics), x, y, width, height, combineMode)

fun GdipSetClipRectI(graphics: CValuesRef<*>?, x: Int, y: Int, width: Int, height: Int, combineMode: Int): Int = memScoped { GdipSetClipRectI(graphics?.getPointer(this), x, y, width, height, combineMode) }

fun GdipSetClipPath(graphics: CPointer<*>?, path: CPointer<*>?, combineMode: Int): Int = proc(procs, 510, "gdiplus.dll", "GdipSetClipPath").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(graphics), address(path), combineMode)

fun GdipSetClipPath(graphics: CValuesRef<*>?, path: CValuesRef<*>?, combineMode: Int): Int = memScoped { GdipSetClipPath(graphics?.getPointer(this), path?.getPointer(this), combineMode) }

fun GdipSetClipRegion(graphics: CPointer<*>?, region: CPointer<*>?, combineMode: Int): Int = proc(procs, 511, "gdiplus.dll", "GdipSetClipRegion").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(graphics), address(region), combineMode)

fun GdipSetClipRegion(graphics: CValuesRef<*>?, region: CValuesRef<*>?, combineMode: Int): Int = memScoped { GdipSetClipRegion(graphics?.getPointer(this), region?.getPointer(this), combineMode) }

fun GdipSetClipHrgn(graphics: CPointer<*>?, hRgn: CPointer<*>?, combineMode: Int): Int = proc(procs, 512, "gdiplus.dll", "GdipSetClipHrgn").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(graphics), address(hRgn), combineMode)

fun GdipSetClipHrgn(graphics: CValuesRef<*>?, hRgn: CValuesRef<*>?, combineMode: Int): Int = memScoped { GdipSetClipHrgn(graphics?.getPointer(this), hRgn?.getPointer(this), combineMode) }

fun GdipResetClip(graphics: CPointer<*>?): Int = proc(procs, 513, "gdiplus.dll", "GdipResetClip").toCPointer<CFunction<(Long) -> Int>>()!!(address(graphics))

fun GdipResetClip(graphics: CValuesRef<*>?): Int = memScoped { GdipResetClip(graphics?.getPointer(this)) }

fun GdipTranslateClip(graphics: CPointer<*>?, dx: Float, dy: Float): Int = proc(procs, 514, "gdiplus.dll", "GdipTranslateClip").toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(graphics), dx, dy)

fun GdipTranslateClip(graphics: CValuesRef<*>?, dx: Float, dy: Float): Int = memScoped { GdipTranslateClip(graphics?.getPointer(this), dx, dy) }

fun GdipTranslateClipI(graphics: CPointer<*>?, dx: Int, dy: Int): Int = proc(procs, 515, "gdiplus.dll", "GdipTranslateClipI").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(graphics), dx, dy)

fun GdipTranslateClipI(graphics: CValuesRef<*>?, dx: Int, dy: Int): Int = memScoped { GdipTranslateClipI(graphics?.getPointer(this), dx, dy) }

fun GdipGetClip(graphics: CPointer<*>?, region: CPointer<*>?): Int = proc(procs, 516, "gdiplus.dll", "GdipGetClip").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(region))

fun GdipGetClip(graphics: CValuesRef<*>?, region: CValuesRef<*>?): Int = memScoped { GdipGetClip(graphics?.getPointer(this), region?.getPointer(this)) }

fun GdipGetClipBounds(graphics: CPointer<*>?, rect: CPointer<*>?): Int = proc(procs, 517, "gdiplus.dll", "GdipGetClipBounds").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(rect))

fun GdipGetClipBounds(graphics: CValuesRef<*>?, rect: CValuesRef<*>?): Int = memScoped { GdipGetClipBounds(graphics?.getPointer(this), rect?.getPointer(this)) }

fun GdipGetClipBoundsI(graphics: CPointer<*>?, rect: CPointer<*>?): Int = proc(procs, 518, "gdiplus.dll", "GdipGetClipBoundsI").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(rect))

fun GdipGetClipBoundsI(graphics: CValuesRef<*>?, rect: CValuesRef<*>?): Int = memScoped { GdipGetClipBoundsI(graphics?.getPointer(this), rect?.getPointer(this)) }

fun GdipIsClipEmpty(graphics: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 519, "gdiplus.dll", "GdipIsClipEmpty").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(result))

fun GdipIsClipEmpty(graphics: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { GdipIsClipEmpty(graphics?.getPointer(this), result?.getPointer(this)) }

fun GdipGetVisibleClipBounds(graphics: CPointer<*>?, rect: CPointer<*>?): Int = proc(procs, 520, "gdiplus.dll", "GdipGetVisibleClipBounds").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(rect))

fun GdipGetVisibleClipBounds(graphics: CValuesRef<*>?, rect: CValuesRef<*>?): Int = memScoped { GdipGetVisibleClipBounds(graphics?.getPointer(this), rect?.getPointer(this)) }

fun GdipGetVisibleClipBoundsI(graphics: CPointer<*>?, rect: CPointer<*>?): Int = proc(procs, 521, "gdiplus.dll", "GdipGetVisibleClipBoundsI").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(rect))

fun GdipGetVisibleClipBoundsI(graphics: CValuesRef<*>?, rect: CValuesRef<*>?): Int = memScoped { GdipGetVisibleClipBoundsI(graphics?.getPointer(this), rect?.getPointer(this)) }

fun GdipIsVisibleClipEmpty(graphics: CPointer<*>?, result: CPointer<*>?): Int = proc(procs, 522, "gdiplus.dll", "GdipIsVisibleClipEmpty").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(result))

fun GdipIsVisibleClipEmpty(graphics: CValuesRef<*>?, result: CValuesRef<*>?): Int = memScoped { GdipIsVisibleClipEmpty(graphics?.getPointer(this), result?.getPointer(this)) }

fun GdipIsVisiblePoint(graphics: CPointer<*>?, x: Float, y: Float, result: CPointer<*>?): Int = proc(procs, 523, "gdiplus.dll", "GdipIsVisiblePoint").toCPointer<CFunction<(Long, Float, Float, Long) -> Int>>()!!(address(graphics), x, y, address(result))

fun GdipIsVisiblePoint(graphics: CValuesRef<*>?, x: Float, y: Float, result: CValuesRef<*>?): Int = memScoped { GdipIsVisiblePoint(graphics?.getPointer(this), x, y, result?.getPointer(this)) }

fun GdipIsVisiblePointI(graphics: CPointer<*>?, x: Int, y: Int, result: CPointer<*>?): Int = proc(procs, 524, "gdiplus.dll", "GdipIsVisiblePointI").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(graphics), x, y, address(result))

fun GdipIsVisiblePointI(graphics: CValuesRef<*>?, x: Int, y: Int, result: CValuesRef<*>?): Int = memScoped { GdipIsVisiblePointI(graphics?.getPointer(this), x, y, result?.getPointer(this)) }

fun GdipIsVisibleRect(graphics: CPointer<*>?, x: Float, y: Float, width: Float, height: Float, result: CPointer<*>?): Int = proc(procs, 525, "gdiplus.dll", "GdipIsVisibleRect").toCPointer<CFunction<(Long, Float, Float, Float, Float, Long) -> Int>>()!!(address(graphics), x, y, width, height, address(result))

fun GdipIsVisibleRect(graphics: CValuesRef<*>?, x: Float, y: Float, width: Float, height: Float, result: CValuesRef<*>?): Int = memScoped { GdipIsVisibleRect(graphics?.getPointer(this), x, y, width, height, result?.getPointer(this)) }

fun GdipIsVisibleRectI(graphics: CPointer<*>?, x: Int, y: Int, width: Int, height: Int, result: CPointer<*>?): Int = proc(procs, 526, "gdiplus.dll", "GdipIsVisibleRectI").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(graphics), x, y, width, height, address(result))

fun GdipIsVisibleRectI(graphics: CValuesRef<*>?, x: Int, y: Int, width: Int, height: Int, result: CValuesRef<*>?): Int = memScoped { GdipIsVisibleRectI(graphics?.getPointer(this), x, y, width, height, result?.getPointer(this)) }

fun GdipSaveGraphics(graphics: CPointer<*>?, state: CPointer<*>?): Int = proc(procs, 527, "gdiplus.dll", "GdipSaveGraphics").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(state))

fun GdipSaveGraphics(graphics: CValuesRef<*>?, state: CValuesRef<*>?): Int = memScoped { GdipSaveGraphics(graphics?.getPointer(this), state?.getPointer(this)) }

fun GdipRestoreGraphics(graphics: CPointer<*>?, state: UInt): Int = proc(procs, 528, "gdiplus.dll", "GdipRestoreGraphics").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(graphics), state.toInt())

fun GdipRestoreGraphics(graphics: CValuesRef<*>?, state: UInt): Int = memScoped { GdipRestoreGraphics(graphics?.getPointer(this), state) }

fun GdipBeginContainer(graphics: CPointer<*>?, dstrect: CPointer<*>?, srcrect: CPointer<*>?, unit: Int, state: CPointer<*>?): Int = proc(procs, 529, "gdiplus.dll", "GdipBeginContainer").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(graphics), address(dstrect), address(srcrect), unit, address(state))

fun GdipBeginContainer(graphics: CValuesRef<*>?, dstrect: CValuesRef<*>?, srcrect: CValuesRef<*>?, unit: Int, state: CValuesRef<*>?): Int = memScoped { GdipBeginContainer(graphics?.getPointer(this), dstrect?.getPointer(this), srcrect?.getPointer(this), unit, state?.getPointer(this)) }

fun GdipBeginContainerI(graphics: CPointer<*>?, dstrect: CPointer<*>?, srcrect: CPointer<*>?, unit: Int, state: CPointer<*>?): Int = proc(procs, 530, "gdiplus.dll", "GdipBeginContainerI").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(graphics), address(dstrect), address(srcrect), unit, address(state))

fun GdipBeginContainerI(graphics: CValuesRef<*>?, dstrect: CValuesRef<*>?, srcrect: CValuesRef<*>?, unit: Int, state: CValuesRef<*>?): Int = memScoped { GdipBeginContainerI(graphics?.getPointer(this), dstrect?.getPointer(this), srcrect?.getPointer(this), unit, state?.getPointer(this)) }

fun GdipBeginContainer2(graphics: CPointer<*>?, state: CPointer<*>?): Int = proc(procs, 531, "gdiplus.dll", "GdipBeginContainer2").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(graphics), address(state))

fun GdipBeginContainer2(graphics: CValuesRef<*>?, state: CValuesRef<*>?): Int = memScoped { GdipBeginContainer2(graphics?.getPointer(this), state?.getPointer(this)) }

fun GdipEndContainer(graphics: CPointer<*>?, state: UInt): Int = proc(procs, 532, "gdiplus.dll", "GdipEndContainer").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(graphics), state.toInt())

fun GdipEndContainer(graphics: CValuesRef<*>?, state: UInt): Int = memScoped { GdipEndContainer(graphics?.getPointer(this), state) }

fun GdipGetMetafileHeaderFromWmf(hWmf: CPointer<*>?, wmfPlaceableFileHeader: CPointer<*>?, header: CPointer<*>?): Int = proc(procs, 533, "gdiplus.dll", "GdipGetMetafileHeaderFromWmf").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hWmf), address(wmfPlaceableFileHeader), address(header))

fun GdipGetMetafileHeaderFromWmf(hWmf: CValuesRef<*>?, wmfPlaceableFileHeader: CValuesRef<*>?, header: CValuesRef<*>?): Int = memScoped { GdipGetMetafileHeaderFromWmf(hWmf?.getPointer(this), wmfPlaceableFileHeader?.getPointer(this), header?.getPointer(this)) }

fun GdipGetMetafileHeaderFromEmf(hEmf: CPointer<*>?, header: CPointer<*>?): Int = proc(procs, 534, "gdiplus.dll", "GdipGetMetafileHeaderFromEmf").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hEmf), address(header))

fun GdipGetMetafileHeaderFromEmf(hEmf: CValuesRef<*>?, header: CValuesRef<*>?): Int = memScoped { GdipGetMetafileHeaderFromEmf(hEmf?.getPointer(this), header?.getPointer(this)) }

fun GdipGetMetafileHeaderFromFile(filename: CPointer<*>?, header: CPointer<*>?): Int = proc(procs, 535, "gdiplus.dll", "GdipGetMetafileHeaderFromFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(filename), address(header))

fun GdipGetMetafileHeaderFromFile(filename: CValuesRef<*>?, header: CValuesRef<*>?): Int = memScoped { GdipGetMetafileHeaderFromFile(filename?.getPointer(this), header?.getPointer(this)) }

fun GdipGetMetafileHeaderFromStream(stream: CPointer<*>?, header: CPointer<*>?): Int = proc(procs, 536, "gdiplus.dll", "GdipGetMetafileHeaderFromStream").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(stream), address(header))

fun GdipGetMetafileHeaderFromStream(stream: CValuesRef<*>?, header: CValuesRef<*>?): Int = memScoped { GdipGetMetafileHeaderFromStream(stream?.getPointer(this), header?.getPointer(this)) }

fun GdipGetMetafileHeaderFromMetafile(metafile: CPointer<*>?, header: CPointer<*>?): Int = proc(procs, 537, "gdiplus.dll", "GdipGetMetafileHeaderFromMetafile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(metafile), address(header))

fun GdipGetMetafileHeaderFromMetafile(metafile: CValuesRef<*>?, header: CValuesRef<*>?): Int = memScoped { GdipGetMetafileHeaderFromMetafile(metafile?.getPointer(this), header?.getPointer(this)) }

fun GdipGetHemfFromMetafile(metafile: CPointer<*>?, hEmf: CPointer<*>?): Int = proc(procs, 538, "gdiplus.dll", "GdipGetHemfFromMetafile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(metafile), address(hEmf))

fun GdipGetHemfFromMetafile(metafile: CValuesRef<*>?, hEmf: CValuesRef<*>?): Int = memScoped { GdipGetHemfFromMetafile(metafile?.getPointer(this), hEmf?.getPointer(this)) }

fun GdipCreateStreamOnFile(filename: CPointer<*>?, access: UInt, stream: CPointer<*>?): Int = proc(procs, 539, "gdiplus.dll", "GdipCreateStreamOnFile").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(filename), access.toInt(), address(stream))

fun GdipCreateStreamOnFile(filename: CValuesRef<*>?, access: UInt, stream: CValuesRef<*>?): Int = memScoped { GdipCreateStreamOnFile(filename?.getPointer(this), access, stream?.getPointer(this)) }

fun GdipCreateMetafileFromWmf(hWmf: CPointer<*>?, deleteWmf: Int, wmfPlaceableFileHeader: CPointer<*>?, metafile: CPointer<*>?): Int = proc(procs, 540, "gdiplus.dll", "GdipCreateMetafileFromWmf").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hWmf), deleteWmf, address(wmfPlaceableFileHeader), address(metafile))

fun GdipCreateMetafileFromWmf(hWmf: CValuesRef<*>?, deleteWmf: Int, wmfPlaceableFileHeader: CValuesRef<*>?, metafile: CValuesRef<*>?): Int = memScoped { GdipCreateMetafileFromWmf(hWmf?.getPointer(this), deleteWmf, wmfPlaceableFileHeader?.getPointer(this), metafile?.getPointer(this)) }

fun GdipCreateMetafileFromEmf(hEmf: CPointer<*>?, deleteEmf: Int, metafile: CPointer<*>?): Int = proc(procs, 541, "gdiplus.dll", "GdipCreateMetafileFromEmf").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hEmf), deleteEmf, address(metafile))

fun GdipCreateMetafileFromEmf(hEmf: CValuesRef<*>?, deleteEmf: Int, metafile: CValuesRef<*>?): Int = memScoped { GdipCreateMetafileFromEmf(hEmf?.getPointer(this), deleteEmf, metafile?.getPointer(this)) }

fun GdipCreateMetafileFromFile(file: CPointer<*>?, metafile: CPointer<*>?): Int = proc(procs, 542, "gdiplus.dll", "GdipCreateMetafileFromFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(file), address(metafile))

fun GdipCreateMetafileFromFile(file: CValuesRef<*>?, metafile: CValuesRef<*>?): Int = memScoped { GdipCreateMetafileFromFile(file?.getPointer(this), metafile?.getPointer(this)) }

fun GdipCreateMetafileFromWmfFile(file: CPointer<*>?, wmfPlaceableFileHeader: CPointer<*>?, metafile: CPointer<*>?): Int = proc(procs, 543, "gdiplus.dll", "GdipCreateMetafileFromWmfFile").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(file), address(wmfPlaceableFileHeader), address(metafile))

fun GdipCreateMetafileFromWmfFile(file: CValuesRef<*>?, wmfPlaceableFileHeader: CValuesRef<*>?, metafile: CValuesRef<*>?): Int = memScoped { GdipCreateMetafileFromWmfFile(file?.getPointer(this), wmfPlaceableFileHeader?.getPointer(this), metafile?.getPointer(this)) }

fun GdipCreateMetafileFromStream(stream: CPointer<*>?, metafile: CPointer<*>?): Int = proc(procs, 544, "gdiplus.dll", "GdipCreateMetafileFromStream").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(stream), address(metafile))

fun GdipCreateMetafileFromStream(stream: CValuesRef<*>?, metafile: CValuesRef<*>?): Int = memScoped { GdipCreateMetafileFromStream(stream?.getPointer(this), metafile?.getPointer(this)) }

fun GdipRecordMetafile(referenceHdc: CPointer<*>?, type: Int, frameRect: CPointer<*>?, frameUnit: Int, description: CPointer<*>?, metafile: CPointer<*>?): Int = proc(procs, 545, "gdiplus.dll", "GdipRecordMetafile").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(referenceHdc), type, address(frameRect), frameUnit, address(description), address(metafile))

fun GdipRecordMetafile(referenceHdc: CValuesRef<*>?, type: Int, frameRect: CValuesRef<*>?, frameUnit: Int, description: CValuesRef<*>?, metafile: CValuesRef<*>?): Int = memScoped { GdipRecordMetafile(referenceHdc?.getPointer(this), type, frameRect?.getPointer(this), frameUnit, description?.getPointer(this), metafile?.getPointer(this)) }

fun GdipRecordMetafileI(referenceHdc: CPointer<*>?, type: Int, frameRect: CPointer<*>?, frameUnit: Int, description: CPointer<*>?, metafile: CPointer<*>?): Int = proc(procs, 546, "gdiplus.dll", "GdipRecordMetafileI").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(referenceHdc), type, address(frameRect), frameUnit, address(description), address(metafile))

fun GdipRecordMetafileI(referenceHdc: CValuesRef<*>?, type: Int, frameRect: CValuesRef<*>?, frameUnit: Int, description: CValuesRef<*>?, metafile: CValuesRef<*>?): Int = memScoped { GdipRecordMetafileI(referenceHdc?.getPointer(this), type, frameRect?.getPointer(this), frameUnit, description?.getPointer(this), metafile?.getPointer(this)) }

fun GdipRecordMetafileFileName(fileName: CPointer<*>?, referenceHdc: CPointer<*>?, type: Int, frameRect: CPointer<*>?, frameUnit: Int, description: CPointer<*>?, metafile: CPointer<*>?): Int = proc(procs, 547, "gdiplus.dll", "GdipRecordMetafileFileName").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(fileName), address(referenceHdc), type, address(frameRect), frameUnit, address(description), address(metafile))

fun GdipRecordMetafileFileName(fileName: CValuesRef<*>?, referenceHdc: CValuesRef<*>?, type: Int, frameRect: CValuesRef<*>?, frameUnit: Int, description: CValuesRef<*>?, metafile: CValuesRef<*>?): Int = memScoped { GdipRecordMetafileFileName(fileName?.getPointer(this), referenceHdc?.getPointer(this), type, frameRect?.getPointer(this), frameUnit, description?.getPointer(this), metafile?.getPointer(this)) }

fun GdipRecordMetafileFileNameI(fileName: CPointer<*>?, referenceHdc: CPointer<*>?, type: Int, frameRect: CPointer<*>?, frameUnit: Int, description: CPointer<*>?, metafile: CPointer<*>?): Int = proc(procs, 548, "gdiplus.dll", "GdipRecordMetafileFileNameI").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(fileName), address(referenceHdc), type, address(frameRect), frameUnit, address(description), address(metafile))

fun GdipRecordMetafileFileNameI(fileName: CValuesRef<*>?, referenceHdc: CValuesRef<*>?, type: Int, frameRect: CValuesRef<*>?, frameUnit: Int, description: CValuesRef<*>?, metafile: CValuesRef<*>?): Int = memScoped { GdipRecordMetafileFileNameI(fileName?.getPointer(this), referenceHdc?.getPointer(this), type, frameRect?.getPointer(this), frameUnit, description?.getPointer(this), metafile?.getPointer(this)) }

fun GdipRecordMetafileStream(stream: CPointer<*>?, referenceHdc: CPointer<*>?, type: Int, frameRect: CPointer<*>?, frameUnit: Int, description: CPointer<*>?, metafile: CPointer<*>?): Int = proc(procs, 549, "gdiplus.dll", "GdipRecordMetafileStream").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(stream), address(referenceHdc), type, address(frameRect), frameUnit, address(description), address(metafile))

fun GdipRecordMetafileStream(stream: CValuesRef<*>?, referenceHdc: CValuesRef<*>?, type: Int, frameRect: CValuesRef<*>?, frameUnit: Int, description: CValuesRef<*>?, metafile: CValuesRef<*>?): Int = memScoped { GdipRecordMetafileStream(stream?.getPointer(this), referenceHdc?.getPointer(this), type, frameRect?.getPointer(this), frameUnit, description?.getPointer(this), metafile?.getPointer(this)) }

fun GdipRecordMetafileStreamI(stream: CPointer<*>?, referenceHdc: CPointer<*>?, type: Int, frameRect: CPointer<*>?, frameUnit: Int, description: CPointer<*>?, metafile: CPointer<*>?): Int = proc(procs, 550, "gdiplus.dll", "GdipRecordMetafileStreamI").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(stream), address(referenceHdc), type, address(frameRect), frameUnit, address(description), address(metafile))

fun GdipRecordMetafileStreamI(stream: CValuesRef<*>?, referenceHdc: CValuesRef<*>?, type: Int, frameRect: CValuesRef<*>?, frameUnit: Int, description: CValuesRef<*>?, metafile: CValuesRef<*>?): Int = memScoped { GdipRecordMetafileStreamI(stream?.getPointer(this), referenceHdc?.getPointer(this), type, frameRect?.getPointer(this), frameUnit, description?.getPointer(this), metafile?.getPointer(this)) }

fun GdipSetMetafileDownLevelRasterizationLimit(metafile: CPointer<*>?, metafileRasterizationLimitDpi: UInt): Int = proc(procs, 551, "gdiplus.dll", "GdipSetMetafileDownLevelRasterizationLimit").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(metafile), metafileRasterizationLimitDpi.toInt())

fun GdipSetMetafileDownLevelRasterizationLimit(metafile: CValuesRef<*>?, metafileRasterizationLimitDpi: UInt): Int = memScoped { GdipSetMetafileDownLevelRasterizationLimit(metafile?.getPointer(this), metafileRasterizationLimitDpi) }

fun GdipGetMetafileDownLevelRasterizationLimit(metafile: CPointer<*>?, metafileRasterizationLimitDpi: CPointer<*>?): Int = proc(procs, 552, "gdiplus.dll", "GdipGetMetafileDownLevelRasterizationLimit").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(metafile), address(metafileRasterizationLimitDpi))

fun GdipGetMetafileDownLevelRasterizationLimit(metafile: CValuesRef<*>?, metafileRasterizationLimitDpi: CValuesRef<*>?): Int = memScoped { GdipGetMetafileDownLevelRasterizationLimit(metafile?.getPointer(this), metafileRasterizationLimitDpi?.getPointer(this)) }

fun GdipGetImageDecodersSize(numDecoders: CPointer<*>?, size: CPointer<*>?): Int = proc(procs, 553, "gdiplus.dll", "GdipGetImageDecodersSize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(numDecoders), address(size))

fun GdipGetImageDecodersSize(numDecoders: CValuesRef<*>?, size: CValuesRef<*>?): Int = memScoped { GdipGetImageDecodersSize(numDecoders?.getPointer(this), size?.getPointer(this)) }

fun GdipGetImageDecoders(numDecoders: UInt, size: UInt, decoders: CPointer<*>?): Int = proc(procs, 554, "gdiplus.dll", "GdipGetImageDecoders").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(numDecoders.toInt(), size.toInt(), address(decoders))

fun GdipGetImageDecoders(numDecoders: UInt, size: UInt, decoders: CValuesRef<*>?): Int = memScoped { GdipGetImageDecoders(numDecoders, size, decoders?.getPointer(this)) }

fun GdipGetImageEncodersSize(numEncoders: CPointer<*>?, size: CPointer<*>?): Int = proc(procs, 555, "gdiplus.dll", "GdipGetImageEncodersSize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(numEncoders), address(size))

fun GdipGetImageEncodersSize(numEncoders: CValuesRef<*>?, size: CValuesRef<*>?): Int = memScoped { GdipGetImageEncodersSize(numEncoders?.getPointer(this), size?.getPointer(this)) }

fun GdipGetImageEncoders(numEncoders: UInt, size: UInt, encoders: CPointer<*>?): Int = proc(procs, 556, "gdiplus.dll", "GdipGetImageEncoders").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(numEncoders.toInt(), size.toInt(), address(encoders))

fun GdipGetImageEncoders(numEncoders: UInt, size: UInt, encoders: CValuesRef<*>?): Int = memScoped { GdipGetImageEncoders(numEncoders, size, encoders?.getPointer(this)) }

fun GdipComment(graphics: CPointer<*>?, sizeData: UInt, data: CPointer<*>?): Int = proc(procs, 557, "gdiplus.dll", "GdipComment").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(graphics), sizeData.toInt(), address(data))

fun GdipComment(graphics: CValuesRef<*>?, sizeData: UInt, data: CValuesRef<*>?): Int = memScoped { GdipComment(graphics?.getPointer(this), sizeData, data?.getPointer(this)) }

fun GdipCreateFontFamilyFromName(name: CPointer<*>?, fontCollection: CPointer<*>?, fontFamily: CPointer<*>?): Int = proc(procs, 558, "gdiplus.dll", "GdipCreateFontFamilyFromName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(name), address(fontCollection), address(fontFamily))

fun GdipCreateFontFamilyFromName(name: CValuesRef<*>?, fontCollection: CValuesRef<*>?, fontFamily: CValuesRef<*>?): Int = memScoped { GdipCreateFontFamilyFromName(name?.getPointer(this), fontCollection?.getPointer(this), fontFamily?.getPointer(this)) }

fun GdipDeleteFontFamily(fontFamily: CPointer<*>?): Int = proc(procs, 559, "gdiplus.dll", "GdipDeleteFontFamily").toCPointer<CFunction<(Long) -> Int>>()!!(address(fontFamily))

fun GdipDeleteFontFamily(fontFamily: CValuesRef<*>?): Int = memScoped { GdipDeleteFontFamily(fontFamily?.getPointer(this)) }

fun GdipCloneFontFamily(fontFamily: CPointer<*>?, clonedFontFamily: CPointer<*>?): Int = proc(procs, 560, "gdiplus.dll", "GdipCloneFontFamily").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(fontFamily), address(clonedFontFamily))

fun GdipCloneFontFamily(fontFamily: CValuesRef<*>?, clonedFontFamily: CValuesRef<*>?): Int = memScoped { GdipCloneFontFamily(fontFamily?.getPointer(this), clonedFontFamily?.getPointer(this)) }

fun GdipGetGenericFontFamilySansSerif(nativeFamily: CPointer<*>?): Int = proc(procs, 561, "gdiplus.dll", "GdipGetGenericFontFamilySansSerif").toCPointer<CFunction<(Long) -> Int>>()!!(address(nativeFamily))

fun GdipGetGenericFontFamilySansSerif(nativeFamily: CValuesRef<*>?): Int = memScoped { GdipGetGenericFontFamilySansSerif(nativeFamily?.getPointer(this)) }

fun GdipGetGenericFontFamilySerif(nativeFamily: CPointer<*>?): Int = proc(procs, 562, "gdiplus.dll", "GdipGetGenericFontFamilySerif").toCPointer<CFunction<(Long) -> Int>>()!!(address(nativeFamily))

fun GdipGetGenericFontFamilySerif(nativeFamily: CValuesRef<*>?): Int = memScoped { GdipGetGenericFontFamilySerif(nativeFamily?.getPointer(this)) }

fun GdipGetGenericFontFamilyMonospace(nativeFamily: CPointer<*>?): Int = proc(procs, 563, "gdiplus.dll", "GdipGetGenericFontFamilyMonospace").toCPointer<CFunction<(Long) -> Int>>()!!(address(nativeFamily))

fun GdipGetGenericFontFamilyMonospace(nativeFamily: CValuesRef<*>?): Int = memScoped { GdipGetGenericFontFamilyMonospace(nativeFamily?.getPointer(this)) }

fun GdipGetFamilyName(family: CPointer<*>?, name: CPointer<*>?, language: UShort): Int = proc(procs, 564, "gdiplus.dll", "GdipGetFamilyName").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(family), address(name), language.toInt())

fun GdipGetFamilyName(family: CValuesRef<*>?, name: CValuesRef<*>?, language: UShort): Int = memScoped { GdipGetFamilyName(family?.getPointer(this), name?.getPointer(this), language) }

fun GdipIsStyleAvailable(family: CPointer<*>?, style: Int, IsStyleAvailable: CPointer<*>?): Int = proc(procs, 565, "gdiplus.dll", "GdipIsStyleAvailable").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(family), style, address(IsStyleAvailable))

fun GdipIsStyleAvailable(family: CValuesRef<*>?, style: Int, IsStyleAvailable: CValuesRef<*>?): Int = memScoped { GdipIsStyleAvailable(family?.getPointer(this), style, IsStyleAvailable?.getPointer(this)) }

fun GdipGetEmHeight(family: CPointer<*>?, style: Int, EmHeight: CPointer<*>?): Int = proc(procs, 566, "gdiplus.dll", "GdipGetEmHeight").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(family), style, address(EmHeight))

fun GdipGetEmHeight(family: CValuesRef<*>?, style: Int, EmHeight: CValuesRef<*>?): Int = memScoped { GdipGetEmHeight(family?.getPointer(this), style, EmHeight?.getPointer(this)) }

fun GdipGetCellAscent(family: CPointer<*>?, style: Int, CellAscent: CPointer<*>?): Int = proc(procs, 567, "gdiplus.dll", "GdipGetCellAscent").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(family), style, address(CellAscent))

fun GdipGetCellAscent(family: CValuesRef<*>?, style: Int, CellAscent: CValuesRef<*>?): Int = memScoped { GdipGetCellAscent(family?.getPointer(this), style, CellAscent?.getPointer(this)) }

fun GdipGetCellDescent(family: CPointer<*>?, style: Int, CellDescent: CPointer<*>?): Int = proc(procs, 568, "gdiplus.dll", "GdipGetCellDescent").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(family), style, address(CellDescent))

fun GdipGetCellDescent(family: CValuesRef<*>?, style: Int, CellDescent: CValuesRef<*>?): Int = memScoped { GdipGetCellDescent(family?.getPointer(this), style, CellDescent?.getPointer(this)) }

fun GdipGetLineSpacing(family: CPointer<*>?, style: Int, LineSpacing: CPointer<*>?): Int = proc(procs, 569, "gdiplus.dll", "GdipGetLineSpacing").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(family), style, address(LineSpacing))

fun GdipGetLineSpacing(family: CValuesRef<*>?, style: Int, LineSpacing: CValuesRef<*>?): Int = memScoped { GdipGetLineSpacing(family?.getPointer(this), style, LineSpacing?.getPointer(this)) }

fun GdipCreateFontFromDC(hdc: CPointer<*>?, font: CPointer<*>?): Int = proc(procs, 570, "gdiplus.dll", "GdipCreateFontFromDC").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(font))

fun GdipCreateFontFromDC(hdc: CValuesRef<*>?, font: CValuesRef<*>?): Int = memScoped { GdipCreateFontFromDC(hdc?.getPointer(this), font?.getPointer(this)) }

fun GdipCreateFontFromLogfontA(hdc: CPointer<*>?, logfont: CPointer<*>?, font: CPointer<*>?): Int = proc(procs, 571, "gdiplus.dll", "GdipCreateFontFromLogfontA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hdc), address(logfont), address(font))

fun GdipCreateFontFromLogfontA(hdc: CValuesRef<*>?, logfont: CValuesRef<*>?, font: CValuesRef<*>?): Int = memScoped { GdipCreateFontFromLogfontA(hdc?.getPointer(this), logfont?.getPointer(this), font?.getPointer(this)) }

fun GdipCreateFontFromLogfontW(hdc: CPointer<*>?, logfont: CPointer<*>?, font: CPointer<*>?): Int = proc(procs, 572, "gdiplus.dll", "GdipCreateFontFromLogfontW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hdc), address(logfont), address(font))

fun GdipCreateFontFromLogfontW(hdc: CValuesRef<*>?, logfont: CValuesRef<*>?, font: CValuesRef<*>?): Int = memScoped { GdipCreateFontFromLogfontW(hdc?.getPointer(this), logfont?.getPointer(this), font?.getPointer(this)) }

fun GdipCreateFont(fontFamily: CPointer<*>?, emSize: Float, style: Int, unit: Int, font: CPointer<*>?): Int = proc(procs, 573, "gdiplus.dll", "GdipCreateFont").toCPointer<CFunction<(Long, Float, Int, Int, Long) -> Int>>()!!(address(fontFamily), emSize, style, unit, address(font))

fun GdipCreateFont(fontFamily: CValuesRef<*>?, emSize: Float, style: Int, unit: Int, font: CValuesRef<*>?): Int = memScoped { GdipCreateFont(fontFamily?.getPointer(this), emSize, style, unit, font?.getPointer(this)) }

fun GdipCloneFont(font: CPointer<*>?, cloneFont: CPointer<*>?): Int = proc(procs, 574, "gdiplus.dll", "GdipCloneFont").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(font), address(cloneFont))

fun GdipCloneFont(font: CValuesRef<*>?, cloneFont: CValuesRef<*>?): Int = memScoped { GdipCloneFont(font?.getPointer(this), cloneFont?.getPointer(this)) }

fun GdipDeleteFont(font: CPointer<*>?): Int = proc(procs, 575, "gdiplus.dll", "GdipDeleteFont").toCPointer<CFunction<(Long) -> Int>>()!!(address(font))

fun GdipDeleteFont(font: CValuesRef<*>?): Int = memScoped { GdipDeleteFont(font?.getPointer(this)) }

fun GdipGetFamily(font: CPointer<*>?, family: CPointer<*>?): Int = proc(procs, 576, "gdiplus.dll", "GdipGetFamily").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(font), address(family))

fun GdipGetFamily(font: CValuesRef<*>?, family: CValuesRef<*>?): Int = memScoped { GdipGetFamily(font?.getPointer(this), family?.getPointer(this)) }

fun GdipGetFontStyle(font: CPointer<*>?, style: CPointer<*>?): Int = proc(procs, 577, "gdiplus.dll", "GdipGetFontStyle").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(font), address(style))

fun GdipGetFontStyle(font: CValuesRef<*>?, style: CValuesRef<*>?): Int = memScoped { GdipGetFontStyle(font?.getPointer(this), style?.getPointer(this)) }

fun GdipGetFontSize(font: CPointer<*>?, size: CPointer<*>?): Int = proc(procs, 578, "gdiplus.dll", "GdipGetFontSize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(font), address(size))

fun GdipGetFontSize(font: CValuesRef<*>?, size: CValuesRef<*>?): Int = memScoped { GdipGetFontSize(font?.getPointer(this), size?.getPointer(this)) }

fun GdipGetFontUnit(font: CPointer<*>?, unit: CPointer<*>?): Int = proc(procs, 579, "gdiplus.dll", "GdipGetFontUnit").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(font), address(unit))

fun GdipGetFontUnit(font: CValuesRef<*>?, unit: CValuesRef<*>?): Int = memScoped { GdipGetFontUnit(font?.getPointer(this), unit?.getPointer(this)) }

fun GdipGetFontHeight(font: CPointer<*>?, graphics: CPointer<*>?, height: CPointer<*>?): Int = proc(procs, 580, "gdiplus.dll", "GdipGetFontHeight").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(font), address(graphics), address(height))

fun GdipGetFontHeight(font: CValuesRef<*>?, graphics: CValuesRef<*>?, height: CValuesRef<*>?): Int = memScoped { GdipGetFontHeight(font?.getPointer(this), graphics?.getPointer(this), height?.getPointer(this)) }

fun GdipGetFontHeightGivenDPI(font: CPointer<*>?, dpi: Float, height: CPointer<*>?): Int = proc(procs, 581, "gdiplus.dll", "GdipGetFontHeightGivenDPI").toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(font), dpi, address(height))

fun GdipGetFontHeightGivenDPI(font: CValuesRef<*>?, dpi: Float, height: CValuesRef<*>?): Int = memScoped { GdipGetFontHeightGivenDPI(font?.getPointer(this), dpi, height?.getPointer(this)) }

fun GdipGetLogFontA(font: CPointer<*>?, graphics: CPointer<*>?, logfontA: CPointer<*>?): Int = proc(procs, 582, "gdiplus.dll", "GdipGetLogFontA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(font), address(graphics), address(logfontA))

fun GdipGetLogFontA(font: CValuesRef<*>?, graphics: CValuesRef<*>?, logfontA: CValuesRef<*>?): Int = memScoped { GdipGetLogFontA(font?.getPointer(this), graphics?.getPointer(this), logfontA?.getPointer(this)) }

fun GdipGetLogFontW(font: CPointer<*>?, graphics: CPointer<*>?, logfontW: CPointer<*>?): Int = proc(procs, 583, "gdiplus.dll", "GdipGetLogFontW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(font), address(graphics), address(logfontW))

fun GdipGetLogFontW(font: CValuesRef<*>?, graphics: CValuesRef<*>?, logfontW: CValuesRef<*>?): Int = memScoped { GdipGetLogFontW(font?.getPointer(this), graphics?.getPointer(this), logfontW?.getPointer(this)) }

fun GdipNewInstalledFontCollection(fontCollection: CPointer<*>?): Int = proc(procs, 584, "gdiplus.dll", "GdipNewInstalledFontCollection").toCPointer<CFunction<(Long) -> Int>>()!!(address(fontCollection))

fun GdipNewInstalledFontCollection(fontCollection: CValuesRef<*>?): Int = memScoped { GdipNewInstalledFontCollection(fontCollection?.getPointer(this)) }

fun GdipNewPrivateFontCollection(fontCollection: CPointer<*>?): Int = proc(procs, 585, "gdiplus.dll", "GdipNewPrivateFontCollection").toCPointer<CFunction<(Long) -> Int>>()!!(address(fontCollection))

fun GdipNewPrivateFontCollection(fontCollection: CValuesRef<*>?): Int = memScoped { GdipNewPrivateFontCollection(fontCollection?.getPointer(this)) }

fun GdipDeletePrivateFontCollection(fontCollection: CPointer<*>?): Int = proc(procs, 586, "gdiplus.dll", "GdipDeletePrivateFontCollection").toCPointer<CFunction<(Long) -> Int>>()!!(address(fontCollection))

fun GdipDeletePrivateFontCollection(fontCollection: CValuesRef<*>?): Int = memScoped { GdipDeletePrivateFontCollection(fontCollection?.getPointer(this)) }

fun GdipGetFontCollectionFamilyCount(fontCollection: CPointer<*>?, numFound: CPointer<*>?): Int = proc(procs, 587, "gdiplus.dll", "GdipGetFontCollectionFamilyCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(fontCollection), address(numFound))

fun GdipGetFontCollectionFamilyCount(fontCollection: CValuesRef<*>?, numFound: CValuesRef<*>?): Int = memScoped { GdipGetFontCollectionFamilyCount(fontCollection?.getPointer(this), numFound?.getPointer(this)) }

fun GdipGetFontCollectionFamilyList(fontCollection: CPointer<*>?, numSought: Int, gpfamilies: CPointer<*>?, numFound: CPointer<*>?): Int = proc(procs, 588, "gdiplus.dll", "GdipGetFontCollectionFamilyList").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(fontCollection), numSought, address(gpfamilies), address(numFound))

fun GdipGetFontCollectionFamilyList(fontCollection: CValuesRef<*>?, numSought: Int, gpfamilies: CValuesRef<*>?, numFound: CValuesRef<*>?): Int = memScoped { GdipGetFontCollectionFamilyList(fontCollection?.getPointer(this), numSought, gpfamilies?.getPointer(this), numFound?.getPointer(this)) }

fun GdipPrivateAddFontFile(fontCollection: CPointer<*>?, filename: CPointer<*>?): Int = proc(procs, 589, "gdiplus.dll", "GdipPrivateAddFontFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(fontCollection), address(filename))

fun GdipPrivateAddFontFile(fontCollection: CValuesRef<*>?, filename: CValuesRef<*>?): Int = memScoped { GdipPrivateAddFontFile(fontCollection?.getPointer(this), filename?.getPointer(this)) }

fun GdipPrivateAddMemoryFont(fontCollection: CPointer<*>?, memory0: CPointer<*>?, length: Int): Int = proc(procs, 590, "gdiplus.dll", "GdipPrivateAddMemoryFont").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(fontCollection), address(memory0), length)

fun GdipPrivateAddMemoryFont(fontCollection: CValuesRef<*>?, memory0: CValuesRef<*>?, length: Int): Int = memScoped { GdipPrivateAddMemoryFont(fontCollection?.getPointer(this), memory0?.getPointer(this), length) }

fun GdipDrawString(graphics: CPointer<*>?, string: CPointer<*>?, length: Int, font: CPointer<*>?, layoutRect: CPointer<*>?, stringFormat: CPointer<*>?, brush: CPointer<*>?): Int = proc(procs, 591, "gdiplus.dll", "GdipDrawString").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(graphics), address(string), length, address(font), address(layoutRect), address(stringFormat), address(brush))

fun GdipDrawString(graphics: CValuesRef<*>?, string: CValuesRef<*>?, length: Int, font: CValuesRef<*>?, layoutRect: CValuesRef<*>?, stringFormat: CValuesRef<*>?, brush: CValuesRef<*>?): Int = memScoped { GdipDrawString(graphics?.getPointer(this), string?.getPointer(this), length, font?.getPointer(this), layoutRect?.getPointer(this), stringFormat?.getPointer(this), brush?.getPointer(this)) }

fun GdipMeasureString(graphics: CPointer<*>?, string: CPointer<*>?, length: Int, font: CPointer<*>?, layoutRect: CPointer<*>?, stringFormat: CPointer<*>?, boundingBox: CPointer<*>?, codepointsFitted: CPointer<*>?, linesFilled: CPointer<*>?): Int = proc(procs, 592, "gdiplus.dll", "GdipMeasureString").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(graphics), address(string), length, address(font), address(layoutRect), address(stringFormat), address(boundingBox), address(codepointsFitted), address(linesFilled))

fun GdipMeasureString(graphics: CValuesRef<*>?, string: CValuesRef<*>?, length: Int, font: CValuesRef<*>?, layoutRect: CValuesRef<*>?, stringFormat: CValuesRef<*>?, boundingBox: CValuesRef<*>?, codepointsFitted: CValuesRef<*>?, linesFilled: CValuesRef<*>?): Int = memScoped { GdipMeasureString(graphics?.getPointer(this), string?.getPointer(this), length, font?.getPointer(this), layoutRect?.getPointer(this), stringFormat?.getPointer(this), boundingBox?.getPointer(this), codepointsFitted?.getPointer(this), linesFilled?.getPointer(this)) }

fun GdipMeasureCharacterRanges(graphics: CPointer<*>?, string: CPointer<*>?, length: Int, font: CPointer<*>?, layoutRect: CPointer<*>?, stringFormat: CPointer<*>?, regionCount: Int, regions: CPointer<*>?): Int = proc(procs, 593, "gdiplus.dll", "GdipMeasureCharacterRanges").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(graphics), address(string), length, address(font), address(layoutRect), address(stringFormat), regionCount, address(regions))

fun GdipMeasureCharacterRanges(graphics: CValuesRef<*>?, string: CValuesRef<*>?, length: Int, font: CValuesRef<*>?, layoutRect: CValuesRef<*>?, stringFormat: CValuesRef<*>?, regionCount: Int, regions: CValuesRef<*>?): Int = memScoped { GdipMeasureCharacterRanges(graphics?.getPointer(this), string?.getPointer(this), length, font?.getPointer(this), layoutRect?.getPointer(this), stringFormat?.getPointer(this), regionCount, regions?.getPointer(this)) }

fun GdipDrawDriverString(graphics: CPointer<*>?, text: CPointer<*>?, length: Int, font: CPointer<*>?, brush: CPointer<*>?, positions: CPointer<*>?, flags: Int, matrix: CPointer<*>?): Int = proc(procs, 594, "gdiplus.dll", "GdipDrawDriverString").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(graphics), address(text), length, address(font), address(brush), address(positions), flags, address(matrix))

fun GdipDrawDriverString(graphics: CValuesRef<*>?, text: CValuesRef<*>?, length: Int, font: CValuesRef<*>?, brush: CValuesRef<*>?, positions: CValuesRef<*>?, flags: Int, matrix: CValuesRef<*>?): Int = memScoped { GdipDrawDriverString(graphics?.getPointer(this), text?.getPointer(this), length, font?.getPointer(this), brush?.getPointer(this), positions?.getPointer(this), flags, matrix?.getPointer(this)) }

fun GdipMeasureDriverString(graphics: CPointer<*>?, text: CPointer<*>?, length: Int, font: CPointer<*>?, positions: CPointer<*>?, flags: Int, matrix: CPointer<*>?, boundingBox: CPointer<*>?): Int = proc(procs, 595, "gdiplus.dll", "GdipMeasureDriverString").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(graphics), address(text), length, address(font), address(positions), flags, address(matrix), address(boundingBox))

fun GdipMeasureDriverString(graphics: CValuesRef<*>?, text: CValuesRef<*>?, length: Int, font: CValuesRef<*>?, positions: CValuesRef<*>?, flags: Int, matrix: CValuesRef<*>?, boundingBox: CValuesRef<*>?): Int = memScoped { GdipMeasureDriverString(graphics?.getPointer(this), text?.getPointer(this), length, font?.getPointer(this), positions?.getPointer(this), flags, matrix?.getPointer(this), boundingBox?.getPointer(this)) }

fun GdipCreateStringFormat(formatAttributes: Int, language: UShort, format: CPointer<*>?): Int = proc(procs, 596, "gdiplus.dll", "GdipCreateStringFormat").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(formatAttributes, language.toInt(), address(format))

fun GdipCreateStringFormat(formatAttributes: Int, language: UShort, format: CValuesRef<*>?): Int = memScoped { GdipCreateStringFormat(formatAttributes, language, format?.getPointer(this)) }

fun GdipStringFormatGetGenericDefault(format: CPointer<*>?): Int = proc(procs, 597, "gdiplus.dll", "GdipStringFormatGetGenericDefault").toCPointer<CFunction<(Long) -> Int>>()!!(address(format))

fun GdipStringFormatGetGenericDefault(format: CValuesRef<*>?): Int = memScoped { GdipStringFormatGetGenericDefault(format?.getPointer(this)) }

fun GdipStringFormatGetGenericTypographic(format: CPointer<*>?): Int = proc(procs, 598, "gdiplus.dll", "GdipStringFormatGetGenericTypographic").toCPointer<CFunction<(Long) -> Int>>()!!(address(format))

fun GdipStringFormatGetGenericTypographic(format: CValuesRef<*>?): Int = memScoped { GdipStringFormatGetGenericTypographic(format?.getPointer(this)) }

fun GdipDeleteStringFormat(format: CPointer<*>?): Int = proc(procs, 599, "gdiplus.dll", "GdipDeleteStringFormat").toCPointer<CFunction<(Long) -> Int>>()!!(address(format))

fun GdipDeleteStringFormat(format: CValuesRef<*>?): Int = memScoped { GdipDeleteStringFormat(format?.getPointer(this)) }

fun GdipCloneStringFormat(format: CPointer<*>?, newFormat: CPointer<*>?): Int = proc(procs, 600, "gdiplus.dll", "GdipCloneStringFormat").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(format), address(newFormat))

fun GdipCloneStringFormat(format: CValuesRef<*>?, newFormat: CValuesRef<*>?): Int = memScoped { GdipCloneStringFormat(format?.getPointer(this), newFormat?.getPointer(this)) }

fun GdipSetStringFormatFlags(format: CPointer<*>?, flags: Int): Int = proc(procs, 601, "gdiplus.dll", "GdipSetStringFormatFlags").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(format), flags)

fun GdipSetStringFormatFlags(format: CValuesRef<*>?, flags: Int): Int = memScoped { GdipSetStringFormatFlags(format?.getPointer(this), flags) }

fun GdipGetStringFormatFlags(format: CPointer<*>?, flags: CPointer<*>?): Int = proc(procs, 602, "gdiplus.dll", "GdipGetStringFormatFlags").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(format), address(flags))

fun GdipGetStringFormatFlags(format: CValuesRef<*>?, flags: CValuesRef<*>?): Int = memScoped { GdipGetStringFormatFlags(format?.getPointer(this), flags?.getPointer(this)) }

fun GdipSetStringFormatAlign(format: CPointer<*>?, align: Int): Int = proc(procs, 603, "gdiplus.dll", "GdipSetStringFormatAlign").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(format), align)

fun GdipSetStringFormatAlign(format: CValuesRef<*>?, align: Int): Int = memScoped { GdipSetStringFormatAlign(format?.getPointer(this), align) }

fun GdipGetStringFormatAlign(format: CPointer<*>?, align: CPointer<*>?): Int = proc(procs, 604, "gdiplus.dll", "GdipGetStringFormatAlign").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(format), address(align))

fun GdipGetStringFormatAlign(format: CValuesRef<*>?, align: CValuesRef<*>?): Int = memScoped { GdipGetStringFormatAlign(format?.getPointer(this), align?.getPointer(this)) }

fun GdipSetStringFormatLineAlign(format: CPointer<*>?, align: Int): Int = proc(procs, 605, "gdiplus.dll", "GdipSetStringFormatLineAlign").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(format), align)

fun GdipSetStringFormatLineAlign(format: CValuesRef<*>?, align: Int): Int = memScoped { GdipSetStringFormatLineAlign(format?.getPointer(this), align) }

fun GdipGetStringFormatLineAlign(format: CPointer<*>?, align: CPointer<*>?): Int = proc(procs, 606, "gdiplus.dll", "GdipGetStringFormatLineAlign").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(format), address(align))

fun GdipGetStringFormatLineAlign(format: CValuesRef<*>?, align: CValuesRef<*>?): Int = memScoped { GdipGetStringFormatLineAlign(format?.getPointer(this), align?.getPointer(this)) }

fun GdipSetStringFormatTrimming(format: CPointer<*>?, trimming: Int): Int = proc(procs, 607, "gdiplus.dll", "GdipSetStringFormatTrimming").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(format), trimming)

fun GdipSetStringFormatTrimming(format: CValuesRef<*>?, trimming: Int): Int = memScoped { GdipSetStringFormatTrimming(format?.getPointer(this), trimming) }

fun GdipGetStringFormatTrimming(format: CPointer<*>?, trimming: CPointer<*>?): Int = proc(procs, 608, "gdiplus.dll", "GdipGetStringFormatTrimming").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(format), address(trimming))

fun GdipGetStringFormatTrimming(format: CValuesRef<*>?, trimming: CValuesRef<*>?): Int = memScoped { GdipGetStringFormatTrimming(format?.getPointer(this), trimming?.getPointer(this)) }

fun GdipSetStringFormatHotkeyPrefix(format: CPointer<*>?, hotkeyPrefix: Int): Int = proc(procs, 609, "gdiplus.dll", "GdipSetStringFormatHotkeyPrefix").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(format), hotkeyPrefix)

fun GdipSetStringFormatHotkeyPrefix(format: CValuesRef<*>?, hotkeyPrefix: Int): Int = memScoped { GdipSetStringFormatHotkeyPrefix(format?.getPointer(this), hotkeyPrefix) }

fun GdipGetStringFormatHotkeyPrefix(format: CPointer<*>?, hotkeyPrefix: CPointer<*>?): Int = proc(procs, 610, "gdiplus.dll", "GdipGetStringFormatHotkeyPrefix").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(format), address(hotkeyPrefix))

fun GdipGetStringFormatHotkeyPrefix(format: CValuesRef<*>?, hotkeyPrefix: CValuesRef<*>?): Int = memScoped { GdipGetStringFormatHotkeyPrefix(format?.getPointer(this), hotkeyPrefix?.getPointer(this)) }

fun GdipSetStringFormatTabStops(format: CPointer<*>?, firstTabOffset: Float, count: Int, tabStops: CPointer<*>?): Int = proc(procs, 611, "gdiplus.dll", "GdipSetStringFormatTabStops").toCPointer<CFunction<(Long, Float, Int, Long) -> Int>>()!!(address(format), firstTabOffset, count, address(tabStops))

fun GdipSetStringFormatTabStops(format: CValuesRef<*>?, firstTabOffset: Float, count: Int, tabStops: CValuesRef<*>?): Int = memScoped { GdipSetStringFormatTabStops(format?.getPointer(this), firstTabOffset, count, tabStops?.getPointer(this)) }

fun GdipGetStringFormatTabStops(format: CPointer<*>?, count: Int, firstTabOffset: CPointer<*>?, tabStops: CPointer<*>?): Int = proc(procs, 612, "gdiplus.dll", "GdipGetStringFormatTabStops").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(format), count, address(firstTabOffset), address(tabStops))

fun GdipGetStringFormatTabStops(format: CValuesRef<*>?, count: Int, firstTabOffset: CValuesRef<*>?, tabStops: CValuesRef<*>?): Int = memScoped { GdipGetStringFormatTabStops(format?.getPointer(this), count, firstTabOffset?.getPointer(this), tabStops?.getPointer(this)) }

fun GdipGetStringFormatTabStopCount(format: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 613, "gdiplus.dll", "GdipGetStringFormatTabStopCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(format), address(count))

fun GdipGetStringFormatTabStopCount(format: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GdipGetStringFormatTabStopCount(format?.getPointer(this), count?.getPointer(this)) }

fun GdipSetStringFormatDigitSubstitution(format: CPointer<*>?, language: UShort, substitute: Int): Int = proc(procs, 614, "gdiplus.dll", "GdipSetStringFormatDigitSubstitution").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(format), language.toInt(), substitute)

fun GdipSetStringFormatDigitSubstitution(format: CValuesRef<*>?, language: UShort, substitute: Int): Int = memScoped { GdipSetStringFormatDigitSubstitution(format?.getPointer(this), language, substitute) }

fun GdipGetStringFormatDigitSubstitution(format: CPointer<*>?, language: CPointer<*>?, substitute: CPointer<*>?): Int = proc(procs, 615, "gdiplus.dll", "GdipGetStringFormatDigitSubstitution").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(format), address(language), address(substitute))

fun GdipGetStringFormatDigitSubstitution(format: CValuesRef<*>?, language: CValuesRef<*>?, substitute: CValuesRef<*>?): Int = memScoped { GdipGetStringFormatDigitSubstitution(format?.getPointer(this), language?.getPointer(this), substitute?.getPointer(this)) }

fun GdipGetStringFormatMeasurableCharacterRangeCount(format: CPointer<*>?, count: CPointer<*>?): Int = proc(procs, 616, "gdiplus.dll", "GdipGetStringFormatMeasurableCharacterRangeCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(format), address(count))

fun GdipGetStringFormatMeasurableCharacterRangeCount(format: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GdipGetStringFormatMeasurableCharacterRangeCount(format?.getPointer(this), count?.getPointer(this)) }

fun GdipSetStringFormatMeasurableCharacterRanges(format: CPointer<*>?, rangeCount: Int, ranges: CPointer<*>?): Int = proc(procs, 617, "gdiplus.dll", "GdipSetStringFormatMeasurableCharacterRanges").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(format), rangeCount, address(ranges))

fun GdipSetStringFormatMeasurableCharacterRanges(format: CValuesRef<*>?, rangeCount: Int, ranges: CValuesRef<*>?): Int = memScoped { GdipSetStringFormatMeasurableCharacterRanges(format?.getPointer(this), rangeCount, ranges?.getPointer(this)) }

fun GdipCreateCachedBitmap(bitmap: CPointer<*>?, graphics: CPointer<*>?, cachedBitmap: CPointer<*>?): Int = proc(procs, 618, "gdiplus.dll", "GdipCreateCachedBitmap").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(bitmap), address(graphics), address(cachedBitmap))

fun GdipCreateCachedBitmap(bitmap: CValuesRef<*>?, graphics: CValuesRef<*>?, cachedBitmap: CValuesRef<*>?): Int = memScoped { GdipCreateCachedBitmap(bitmap?.getPointer(this), graphics?.getPointer(this), cachedBitmap?.getPointer(this)) }

fun GdipDeleteCachedBitmap(cachedBitmap: CPointer<*>?): Int = proc(procs, 619, "gdiplus.dll", "GdipDeleteCachedBitmap").toCPointer<CFunction<(Long) -> Int>>()!!(address(cachedBitmap))

fun GdipDeleteCachedBitmap(cachedBitmap: CValuesRef<*>?): Int = memScoped { GdipDeleteCachedBitmap(cachedBitmap?.getPointer(this)) }

fun GdipDrawCachedBitmap(graphics: CPointer<*>?, cachedBitmap: CPointer<*>?, x: Int, y: Int): Int = proc(procs, 620, "gdiplus.dll", "GdipDrawCachedBitmap").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(graphics), address(cachedBitmap), x, y)

fun GdipDrawCachedBitmap(graphics: CValuesRef<*>?, cachedBitmap: CValuesRef<*>?, x: Int, y: Int): Int = memScoped { GdipDrawCachedBitmap(graphics?.getPointer(this), cachedBitmap?.getPointer(this), x, y) }

fun GdipEmfToWmfBits(hemf: CPointer<*>?, cbData16: UInt, pData16: CPointer<*>?, iMapMode: Int, eFlags: Int): UInt = proc(procs, 621, "gdiplus.dll", "GdipEmfToWmfBits").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(hemf), cbData16.toInt(), address(pData16), iMapMode, eFlags).toUInt()

fun GdipEmfToWmfBits(hemf: CValuesRef<*>?, cbData16: UInt, pData16: CValuesRef<*>?, iMapMode: Int, eFlags: Int): UInt = memScoped { GdipEmfToWmfBits(hemf?.getPointer(this), cbData16, pData16?.getPointer(this), iMapMode, eFlags) }

fun GdipSetImageAttributesCachedBackground(imageattr: CPointer<*>?, enableFlag: Int): Int = proc(procs, 622, "gdiplus.dll", "GdipSetImageAttributesCachedBackground").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(imageattr), enableFlag)

fun GdipSetImageAttributesCachedBackground(imageattr: CValuesRef<*>?, enableFlag: Int): Int = memScoped { GdipSetImageAttributesCachedBackground(imageattr?.getPointer(this), enableFlag) }

fun GdipTestControl(control: Int, param1: CPointer<*>?): Int = proc(procs, 623, "gdiplus.dll", "GdipTestControl").toCPointer<CFunction<(Int, Long) -> Int>>()!!(control, address(param1))

fun GdipTestControl(control: Int, param1: CValuesRef<*>?): Int = memScoped { GdipTestControl(control, param1?.getPointer(this)) }

fun GdiplusNotificationHook(token: CPointer<*>?): Int = proc(procs, 624, "gdiplus.dll", "GdiplusNotificationHook").toCPointer<CFunction<(Long) -> Int>>()!!(address(token))

fun GdiplusNotificationHook(token: CValuesRef<*>?): Int = memScoped { GdiplusNotificationHook(token?.getPointer(this)) }

fun GdiplusNotificationUnhook(token: ULong): Unit = proc(procs, 625, "gdiplus.dll", "GdiplusNotificationUnhook").toCPointer<CFunction<(Long) -> Unit>>()!!(token.toLong())

fun GdipConvertToEmfPlus(refGraphics: CPointer<*>?, metafile: CPointer<*>?, conversionFailureFlag: CPointer<*>?, emfType: Int, description: CPointer<*>?, out_metafile: CPointer<*>?): Int = proc(procs, 626, "gdiplus.dll", "GdipConvertToEmfPlus").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(refGraphics), address(metafile), address(conversionFailureFlag), emfType, address(description), address(out_metafile))

fun GdipConvertToEmfPlus(refGraphics: CValuesRef<*>?, metafile: CValuesRef<*>?, conversionFailureFlag: CValuesRef<*>?, emfType: Int, description: CValuesRef<*>?, out_metafile: CValuesRef<*>?): Int = memScoped { GdipConvertToEmfPlus(refGraphics?.getPointer(this), metafile?.getPointer(this), conversionFailureFlag?.getPointer(this), emfType, description?.getPointer(this), out_metafile?.getPointer(this)) }

fun GdipConvertToEmfPlusToFile(refGraphics: CPointer<*>?, metafile: CPointer<*>?, conversionFailureFlag: CPointer<*>?, filename: CPointer<*>?, emfType: Int, description: CPointer<*>?, out_metafile: CPointer<*>?): Int = proc(procs, 627, "gdiplus.dll", "GdipConvertToEmfPlusToFile").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(refGraphics), address(metafile), address(conversionFailureFlag), address(filename), emfType, address(description), address(out_metafile))

fun GdipConvertToEmfPlusToFile(refGraphics: CValuesRef<*>?, metafile: CValuesRef<*>?, conversionFailureFlag: CValuesRef<*>?, filename: CValuesRef<*>?, emfType: Int, description: CValuesRef<*>?, out_metafile: CValuesRef<*>?): Int = memScoped { GdipConvertToEmfPlusToFile(refGraphics?.getPointer(this), metafile?.getPointer(this), conversionFailureFlag?.getPointer(this), filename?.getPointer(this), emfType, description?.getPointer(this), out_metafile?.getPointer(this)) }

fun GdipConvertToEmfPlusToStream(refGraphics: CPointer<*>?, metafile: CPointer<*>?, conversionFailureFlag: CPointer<*>?, stream: CPointer<*>?, emfType: Int, description: CPointer<*>?, out_metafile: CPointer<*>?): Int = proc(procs, 628, "gdiplus.dll", "GdipConvertToEmfPlusToStream").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(refGraphics), address(metafile), address(conversionFailureFlag), address(stream), emfType, address(description), address(out_metafile))

fun GdipConvertToEmfPlusToStream(refGraphics: CValuesRef<*>?, metafile: CValuesRef<*>?, conversionFailureFlag: CValuesRef<*>?, stream: CValuesRef<*>?, emfType: Int, description: CValuesRef<*>?, out_metafile: CValuesRef<*>?): Int = memScoped { GdipConvertToEmfPlusToStream(refGraphics?.getPointer(this), metafile?.getPointer(this), conversionFailureFlag?.getPointer(this), stream?.getPointer(this), emfType, description?.getPointer(this), out_metafile?.getPointer(this)) }

typealias Bitmap = Long

class BitmapData(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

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
    var Stride: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var PixelFormat: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var Scan0: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Reserved: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class Blur(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Base: Effect get() = memberAt(0L)
}

class BlurParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var radius: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var expandEdge: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class BrightnessContrast(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Base: Effect get() = memberAt(0L)
}

class BrightnessContrastParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var brightnessLevel: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var contrastLevel: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias BrushType = Int

const val BrushTypeSolidColor: Int = 0

const val BrushTypeHatchFill: Int = 1

const val BrushTypeTextureFill: Int = 2

const val BrushTypePathGradient: Int = 3

const val BrushTypeLinearGradient: Int = 4

typealias CGpEffect = Long

typealias CachedBitmap = Long

class CharacterRange(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var First: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Length: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class Color(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Argb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias ColorAdjustType = Int

const val ColorAdjustTypeDefault: Int = 0

const val ColorAdjustTypeBitmap: Int = 1

const val ColorAdjustTypeBrush: Int = 2

const val ColorAdjustTypePen: Int = 3

const val ColorAdjustTypeText: Int = 4

const val ColorAdjustTypeCount: Int = 5

const val ColorAdjustTypeAny: Int = 6

class ColorBalance(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Base: Effect get() = memberAt(0L)
}

class ColorBalanceParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var cyanRed: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var magentaGreen: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var yellowBlue: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias ColorChannelFlags = Int

const val ColorChannelFlagsC: Int = 0

const val ColorChannelFlagsM: Int = 1

const val ColorChannelFlagsY: Int = 2

const val ColorChannelFlagsK: Int = 3

const val ColorChannelFlagsLast: Int = 4

class ColorCurve(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Base: Effect get() = memberAt(0L)
}

class ColorCurveParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var adjustment: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var channel: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var adjustValue: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class ColorLUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Base: Effect get() = memberAt(0L)
}

class ColorLUTParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1024, 1)

    val lutB: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val lutG: CPointer<UByteVar> get() = arrayMemberAt(256L)
    val lutR: CPointer<UByteVar> get() = arrayMemberAt(512L)
    val lutA: CPointer<UByteVar> get() = arrayMemberAt(768L)
}

class ColorMap(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val oldColor: Color get() = memberAt(0L)
    val newColor: Color get() = memberAt(4L)
}

class ColorMatrix(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(100, 4)

    val m: CPointer<FloatVar> get() = arrayMemberAt(0L)
}

class ColorMatrixEffect(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Base: Effect get() = memberAt(0L)
}

typealias ColorMatrixFlags = Int

const val ColorMatrixFlagsDefault: Int = 0

const val ColorMatrixFlagsSkipGrays: Int = 1

const val ColorMatrixFlagsAltGray: Int = 2

typealias ColorMode = Int

const val ColorModeARGB32: Int = 0

const val ColorModeARGB64: Int = 1

class ColorPalette(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Entries: CPointer<UIntVar> get() = arrayMemberAt(8L)
}

typealias CombineMode = Int

const val CombineModeReplace: Int = 0

const val CombineModeIntersect: Int = 1

const val CombineModeUnion: Int = 2

const val CombineModeXor: Int = 3

const val CombineModeExclude: Int = 4

const val CombineModeComplement: Int = 5

typealias CompositingMode = Int

const val CompositingModeSourceOver: Int = 0

const val CompositingModeSourceCopy: Int = 1

typealias CompositingQuality = Int

const val CompositingQualityInvalid: Int = -1

const val CompositingQualityDefault: Int = 0

const val CompositingQualityHighSpeed: Int = 1

const val CompositingQualityHighQuality: Int = 2

const val CompositingQualityGammaCorrected: Int = 3

const val CompositingQualityAssumeLinear: Int = 4

typealias ConvertToEmfPlusFlags = Int

const val ConvertToEmfPlusFlagsDefault: Int = 0

const val ConvertToEmfPlusFlagsRopUsed: Int = 1

const val ConvertToEmfPlusFlagsText: Int = 2

const val ConvertToEmfPlusFlagsInvalidRecord: Int = 4

typealias CoordinateSpace = Int

const val CoordinateSpaceWorld: Int = 0

const val CoordinateSpacePage: Int = 1

const val CoordinateSpaceDevice: Int = 2

typealias CurveAdjustments = Int

const val AdjustExposure: Int = 0

const val AdjustDensity: Int = 1

const val AdjustContrast: Int = 2

const val AdjustHighlight: Int = 3

const val AdjustShadow: Int = 4

const val AdjustMidtone: Int = 5

const val AdjustWhiteSaturation: Int = 6

const val AdjustBlackSaturation: Int = 7

typealias CurveChannel = Int

const val CurveChannelAll: Int = 0

const val CurveChannelRed: Int = 1

const val CurveChannelGreen: Int = 2

const val CurveChannelBlue: Int = 3

typealias CustomLineCap = Long

typealias CustomLineCapType = Int

const val CustomLineCapTypeDefault: Int = 0

const val CustomLineCapTypeAdjustableArrow: Int = 1

typealias DashCap = Int

const val DashCapFlat: Int = 0

const val DashCapRound: Int = 2

const val DashCapTriangle: Int = 3

typealias DashStyle = Int

const val DashStyleSolid: Int = 0

const val DashStyleDash: Int = 1

const val DashStyleDot: Int = 2

const val DashStyleDashDot: Int = 3

const val DashStyleDashDotDot: Int = 4

const val DashStyleCustom: Int = 5

typealias DebugEventLevel = Int

const val DebugEventLevelFatal: Int = 0

const val DebugEventLevelWarning: Int = 1

typealias DitherType = Int

const val DitherTypeNone: Int = 0

const val DitherTypeSolid: Int = 1

const val DitherTypeOrdered4x4: Int = 2

const val DitherTypeOrdered8x8: Int = 3

const val DitherTypeOrdered16x16: Int = 4

const val DitherTypeSpiral4x4: Int = 5

const val DitherTypeSpiral8x8: Int = 6

const val DitherTypeDualSpiral4x4: Int = 7

const val DitherTypeDualSpiral8x8: Int = 8

const val DitherTypeErrorDiffusion: Int = 9

const val DitherTypeMax: Int = 10

typealias DriverStringOptions = Int

const val DriverStringOptionsCmapLookup: Int = 1

const val DriverStringOptionsVertical: Int = 2

const val DriverStringOptionsRealizedAdvance: Int = 4

const val DriverStringOptionsLimitSubpixel: Int = 8

class ENHMETAHEADER3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 4)

    var iType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var nSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    val rclFrame: platform.windows.RECTL get() = memberAt(24L)
    var dSignature: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var nVersion: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var nBytes: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var nRecords: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var nHandles: UShort
        get() = memberAt<UShortVar>(56L).value
        set(value) {
            memberAt<UShortVar>(56L).value = value
        }
    var sReserved: UShort
        get() = memberAt<UShortVar>(58L).value
        set(value) {
            memberAt<UShortVar>(58L).value = value
        }
    var nDescription: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var offDescription: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var nPalEntries: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    val szlDevice: platform.windows.SIZE get() = memberAt(72L)
    val szlMillimeters: platform.windows.SIZE get() = memberAt(80L)
}

class Effect(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var lpVtbl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var nativeEffect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var auxDataSize: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var auxData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var useAuxData: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

typealias EmfPlusRecordType = Int

const val WmfRecordTypeSetBkColor: Int = 66049

const val WmfRecordTypeSetBkMode: Int = 65794

const val WmfRecordTypeSetMapMode: Int = 65795

const val WmfRecordTypeSetROP2: Int = 65796

const val WmfRecordTypeSetRelAbs: Int = 65797

const val WmfRecordTypeSetPolyFillMode: Int = 65798

const val WmfRecordTypeSetStretchBltMode: Int = 65799

const val WmfRecordTypeSetTextCharExtra: Int = 65800

const val WmfRecordTypeSetTextColor: Int = 66057

const val WmfRecordTypeSetTextJustification: Int = 66058

const val WmfRecordTypeSetWindowOrg: Int = 66059

const val WmfRecordTypeSetWindowExt: Int = 66060

const val WmfRecordTypeSetViewportOrg: Int = 66061

const val WmfRecordTypeSetViewportExt: Int = 66062

const val WmfRecordTypeOffsetWindowOrg: Int = 66063

const val WmfRecordTypeScaleWindowExt: Int = 66576

const val WmfRecordTypeOffsetViewportOrg: Int = 66065

const val WmfRecordTypeScaleViewportExt: Int = 66578

const val WmfRecordTypeLineTo: Int = 66067

const val WmfRecordTypeMoveTo: Int = 66068

const val WmfRecordTypeExcludeClipRect: Int = 66581

const val WmfRecordTypeIntersectClipRect: Int = 66582

const val WmfRecordTypeArc: Int = 67607

const val WmfRecordTypeEllipse: Int = 66584

const val WmfRecordTypeFloodFill: Int = 66585

const val WmfRecordTypePie: Int = 67610

const val WmfRecordTypeRectangle: Int = 66587

const val WmfRecordTypeRoundRect: Int = 67100

const val WmfRecordTypePatBlt: Int = 67101

const val WmfRecordTypeSaveDC: Int = 65566

const val WmfRecordTypeSetPixel: Int = 66591

const val WmfRecordTypeOffsetClipRgn: Int = 66080

const val WmfRecordTypeTextOut: Int = 66849

const val WmfRecordTypeBitBlt: Int = 67874

const val WmfRecordTypeStretchBlt: Int = 68387

const val WmfRecordTypePolygon: Int = 66340

const val WmfRecordTypePolyline: Int = 66341

const val WmfRecordTypeEscape: Int = 67110

const val WmfRecordTypeRestoreDC: Int = 65831

const val WmfRecordTypeFillRegion: Int = 66088

const val WmfRecordTypeFrameRegion: Int = 66601

const val WmfRecordTypeInvertRegion: Int = 65834

const val WmfRecordTypePaintRegion: Int = 65835

const val WmfRecordTypeSelectClipRegion: Int = 65836

const val WmfRecordTypeSelectObject: Int = 65837

const val WmfRecordTypeSetTextAlign: Int = 65838

const val WmfRecordTypeDrawText: Int = 67119

const val WmfRecordTypeChord: Int = 67632

const val WmfRecordTypeSetMapperFlags: Int = 66097

const val WmfRecordTypeExtTextOut: Int = 68146

const val WmfRecordTypeSetDIBToDev: Int = 68915

const val WmfRecordTypeSelectPalette: Int = 66100

const val WmfRecordTypeRealizePalette: Int = 65589

const val WmfRecordTypeAnimatePalette: Int = 66614

const val WmfRecordTypeSetPalEntries: Int = 65591

const val WmfRecordTypePolyPolygon: Int = 66872

const val WmfRecordTypeResizePalette: Int = 65849

const val WmfRecordTypeDIBBitBlt: Int = 67904

const val WmfRecordTypeDIBStretchBlt: Int = 68417

const val WmfRecordTypeDIBCreatePatternBrush: Int = 65858

const val WmfRecordTypeStretchDIB: Int = 69443

const val WmfRecordTypeExtFloodFill: Int = 66888

const val WmfRecordTypeSetLayout: Int = 65865

const val WmfRecordTypeResetDC: Int = 65868

const val WmfRecordTypeStartDoc: Int = 65869

const val WmfRecordTypeStartPage: Int = 65615

const val WmfRecordTypeEndPage: Int = 65616

const val WmfRecordTypeAbortDoc: Int = 65618

const val WmfRecordTypeEndDoc: Int = 65630

const val WmfRecordTypeDeleteObject: Int = 66032

const val WmfRecordTypeCreatePalette: Int = 65783

const val WmfRecordTypeCreateBrush: Int = 65784

const val WmfRecordTypeCreatePatternBrush: Int = 66041

const val WmfRecordTypeCreatePenIndirect: Int = 66298

const val WmfRecordTypeCreateFontIndirect: Int = 66299

const val WmfRecordTypeCreateBrushIndirect: Int = 66300

const val WmfRecordTypeCreateBitmapIndirect: Int = 66301

const val WmfRecordTypeCreateBitmap: Int = 67326

const val WmfRecordTypeCreateRegion: Int = 67327

const val EmfRecordTypeHeader: Int = 1

const val EmfRecordTypePolyBezier: Int = 2

const val EmfRecordTypePolygon: Int = 3

const val EmfRecordTypePolyline: Int = 4

const val EmfRecordTypePolyBezierTo: Int = 5

const val EmfRecordTypePolyLineTo: Int = 6

const val EmfRecordTypePolyPolyline: Int = 7

const val EmfRecordTypePolyPolygon: Int = 8

const val EmfRecordTypeSetWindowExtEx: Int = 9

const val EmfRecordTypeSetWindowOrgEx: Int = 10

const val EmfRecordTypeSetViewportExtEx: Int = 11

const val EmfRecordTypeSetViewportOrgEx: Int = 12

const val EmfRecordTypeSetBrushOrgEx: Int = 13

const val EmfRecordTypeEOF: Int = 14

const val EmfRecordTypeSetPixelV: Int = 15

const val EmfRecordTypeSetMapperFlags: Int = 16

const val EmfRecordTypeSetMapMode: Int = 17

const val EmfRecordTypeSetBkMode: Int = 18

const val EmfRecordTypeSetPolyFillMode: Int = 19

const val EmfRecordTypeSetROP2: Int = 20

const val EmfRecordTypeSetStretchBltMode: Int = 21

const val EmfRecordTypeSetTextAlign: Int = 22

const val EmfRecordTypeSetColorAdjustment: Int = 23

const val EmfRecordTypeSetTextColor: Int = 24

const val EmfRecordTypeSetBkColor: Int = 25

const val EmfRecordTypeOffsetClipRgn: Int = 26

const val EmfRecordTypeMoveToEx: Int = 27

const val EmfRecordTypeSetMetaRgn: Int = 28

const val EmfRecordTypeExcludeClipRect: Int = 29

const val EmfRecordTypeIntersectClipRect: Int = 30

const val EmfRecordTypeScaleViewportExtEx: Int = 31

const val EmfRecordTypeScaleWindowExtEx: Int = 32

const val EmfRecordTypeSaveDC: Int = 33

const val EmfRecordTypeRestoreDC: Int = 34

const val EmfRecordTypeSetWorldTransform: Int = 35

const val EmfRecordTypeModifyWorldTransform: Int = 36

const val EmfRecordTypeSelectObject: Int = 37

const val EmfRecordTypeCreatePen: Int = 38

const val EmfRecordTypeCreateBrushIndirect: Int = 39

const val EmfRecordTypeDeleteObject: Int = 40

const val EmfRecordTypeAngleArc: Int = 41

const val EmfRecordTypeEllipse: Int = 42

const val EmfRecordTypeRectangle: Int = 43

const val EmfRecordTypeRoundRect: Int = 44

const val EmfRecordTypeArc: Int = 45

const val EmfRecordTypeChord: Int = 46

const val EmfRecordTypePie: Int = 47

const val EmfRecordTypeSelectPalette: Int = 48

const val EmfRecordTypeCreatePalette: Int = 49

const val EmfRecordTypeSetPaletteEntries: Int = 50

const val EmfRecordTypeResizePalette: Int = 51

const val EmfRecordTypeRealizePalette: Int = 52

const val EmfRecordTypeExtFloodFill: Int = 53

const val EmfRecordTypeLineTo: Int = 54

const val EmfRecordTypeArcTo: Int = 55

const val EmfRecordTypePolyDraw: Int = 56

const val EmfRecordTypeSetArcDirection: Int = 57

const val EmfRecordTypeSetMiterLimit: Int = 58

const val EmfRecordTypeBeginPath: Int = 59

const val EmfRecordTypeEndPath: Int = 60

const val EmfRecordTypeCloseFigure: Int = 61

const val EmfRecordTypeFillPath: Int = 62

const val EmfRecordTypeStrokeAndFillPath: Int = 63

const val EmfRecordTypeStrokePath: Int = 64

const val EmfRecordTypeFlattenPath: Int = 65

const val EmfRecordTypeWidenPath: Int = 66

const val EmfRecordTypeSelectClipPath: Int = 67

const val EmfRecordTypeAbortPath: Int = 68

const val EmfRecordTypeReserved_069: Int = 69

const val EmfRecordTypeGdiComment: Int = 70

const val EmfRecordTypeFillRgn: Int = 71

const val EmfRecordTypeFrameRgn: Int = 72

const val EmfRecordTypeInvertRgn: Int = 73

const val EmfRecordTypePaintRgn: Int = 74

const val EmfRecordTypeExtSelectClipRgn: Int = 75

const val EmfRecordTypeBitBlt: Int = 76

const val EmfRecordTypeStretchBlt: Int = 77

const val EmfRecordTypeMaskBlt: Int = 78

const val EmfRecordTypePlgBlt: Int = 79

const val EmfRecordTypeSetDIBitsToDevice: Int = 80

const val EmfRecordTypeStretchDIBits: Int = 81

const val EmfRecordTypeExtCreateFontIndirect: Int = 82

const val EmfRecordTypeExtTextOutA: Int = 83

const val EmfRecordTypeExtTextOutW: Int = 84

const val EmfRecordTypePolyBezier16: Int = 85

const val EmfRecordTypePolygon16: Int = 86

const val EmfRecordTypePolyline16: Int = 87

const val EmfRecordTypePolyBezierTo16: Int = 88

const val EmfRecordTypePolylineTo16: Int = 89

const val EmfRecordTypePolyPolyline16: Int = 90

const val EmfRecordTypePolyPolygon16: Int = 91

const val EmfRecordTypePolyDraw16: Int = 92

const val EmfRecordTypeCreateMonoBrush: Int = 93

const val EmfRecordTypeCreateDIBPatternBrushPt: Int = 94

const val EmfRecordTypeExtCreatePen: Int = 95

const val EmfRecordTypePolyTextOutA: Int = 96

const val EmfRecordTypePolyTextOutW: Int = 97

const val EmfRecordTypeSetICMMode: Int = 98

const val EmfRecordTypeCreateColorSpace: Int = 99

const val EmfRecordTypeSetColorSpace: Int = 100

const val EmfRecordTypeDeleteColorSpace: Int = 101

const val EmfRecordTypeGLSRecord: Int = 102

const val EmfRecordTypeGLSBoundedRecord: Int = 103

const val EmfRecordTypePixelFormat: Int = 104

const val EmfRecordTypeDrawEscape: Int = 105

const val EmfRecordTypeExtEscape: Int = 106

const val EmfRecordTypeStartDoc: Int = 107

const val EmfRecordTypeSmallTextOut: Int = 108

const val EmfRecordTypeForceUFIMapping: Int = 109

const val EmfRecordTypeNamedEscape: Int = 110

const val EmfRecordTypeColorCorrectPalette: Int = 111

const val EmfRecordTypeSetICMProfileA: Int = 112

const val EmfRecordTypeSetICMProfileW: Int = 113

const val EmfRecordTypeAlphaBlend: Int = 114

const val EmfRecordTypeSetLayout: Int = 115

const val EmfRecordTypeTransparentBlt: Int = 116

const val EmfRecordTypeReserved_117: Int = 117

const val EmfRecordTypeGradientFill: Int = 118

const val EmfRecordTypeSetLinkedUFIs: Int = 119

const val EmfRecordTypeSetTextJustification: Int = 120

const val EmfRecordTypeColorMatchToTargetW: Int = 121

const val EmfRecordTypeCreateColorSpaceW: Int = 122

const val EmfRecordTypeMax: Int = 122

const val EmfRecordTypeMin: Int = 1

const val EmfPlusRecordTypeInvalid: Int = 16384

const val EmfPlusRecordTypeHeader: Int = 16385

const val EmfPlusRecordTypeEndOfFile: Int = 16386

const val EmfPlusRecordTypeComment: Int = 16387

const val EmfPlusRecordTypeGetDC: Int = 16388

const val EmfPlusRecordTypeMultiFormatStart: Int = 16389

const val EmfPlusRecordTypeMultiFormatSection: Int = 16390

const val EmfPlusRecordTypeMultiFormatEnd: Int = 16391

const val EmfPlusRecordTypeObject: Int = 16392

const val EmfPlusRecordTypeClear: Int = 16393

const val EmfPlusRecordTypeFillRects: Int = 16394

const val EmfPlusRecordTypeDrawRects: Int = 16395

const val EmfPlusRecordTypeFillPolygon: Int = 16396

const val EmfPlusRecordTypeDrawLines: Int = 16397

const val EmfPlusRecordTypeFillEllipse: Int = 16398

const val EmfPlusRecordTypeDrawEllipse: Int = 16399

const val EmfPlusRecordTypeFillPie: Int = 16400

const val EmfPlusRecordTypeDrawPie: Int = 16401

const val EmfPlusRecordTypeDrawArc: Int = 16402

const val EmfPlusRecordTypeFillRegion: Int = 16403

const val EmfPlusRecordTypeFillPath: Int = 16404

const val EmfPlusRecordTypeDrawPath: Int = 16405

const val EmfPlusRecordTypeFillClosedCurve: Int = 16406

const val EmfPlusRecordTypeDrawClosedCurve: Int = 16407

const val EmfPlusRecordTypeDrawCurve: Int = 16408

const val EmfPlusRecordTypeDrawBeziers: Int = 16409

const val EmfPlusRecordTypeDrawImage: Int = 16410

const val EmfPlusRecordTypeDrawImagePoints: Int = 16411

const val EmfPlusRecordTypeDrawString: Int = 16412

const val EmfPlusRecordTypeSetRenderingOrigin: Int = 16413

const val EmfPlusRecordTypeSetAntiAliasMode: Int = 16414

const val EmfPlusRecordTypeSetTextRenderingHint: Int = 16415

const val EmfPlusRecordTypeSetTextContrast: Int = 16416

const val EmfPlusRecordTypeSetInterpolationMode: Int = 16417

const val EmfPlusRecordTypeSetPixelOffsetMode: Int = 16418

const val EmfPlusRecordTypeSetCompositingMode: Int = 16419

const val EmfPlusRecordTypeSetCompositingQuality: Int = 16420

const val EmfPlusRecordTypeSave: Int = 16421

const val EmfPlusRecordTypeRestore: Int = 16422

const val EmfPlusRecordTypeBeginContainer: Int = 16423

const val EmfPlusRecordTypeBeginContainerNoParams: Int = 16424

const val EmfPlusRecordTypeEndContainer: Int = 16425

const val EmfPlusRecordTypeSetWorldTransform: Int = 16426

const val EmfPlusRecordTypeResetWorldTransform: Int = 16427

const val EmfPlusRecordTypeMultiplyWorldTransform: Int = 16428

const val EmfPlusRecordTypeTranslateWorldTransform: Int = 16429

const val EmfPlusRecordTypeScaleWorldTransform: Int = 16430

const val EmfPlusRecordTypeRotateWorldTransform: Int = 16431

const val EmfPlusRecordTypeSetPageTransform: Int = 16432

const val EmfPlusRecordTypeResetClip: Int = 16433

const val EmfPlusRecordTypeSetClipRect: Int = 16434

const val EmfPlusRecordTypeSetClipPath: Int = 16435

const val EmfPlusRecordTypeSetClipRegion: Int = 16436

const val EmfPlusRecordTypeOffsetClip: Int = 16437

const val EmfPlusRecordTypeDrawDriverString: Int = 16438

const val EmfPlusRecordTypeStrokeFillPath: Int = 16439

const val EmfPlusRecordTypeSerializableObject: Int = 16440

const val EmfPlusRecordTypeSetTSGraphics: Int = 16441

const val EmfPlusRecordTypeSetTSClip: Int = 16442

const val EmfPlusRecordTotal: Int = 16443

const val EmfPlusRecordTypeMax: Int = 16442

const val EmfPlusRecordTypeMin: Int = 16385

typealias EmfToWmfBitsFlags = Int

const val EmfToWmfBitsFlagsDefault: Int = 0

const val EmfToWmfBitsFlagsEmbedEmf: Int = 1

const val EmfToWmfBitsFlagsIncludePlaceable: Int = 2

const val EmfToWmfBitsFlagsNoXORClip: Int = 4

typealias EmfType = Int

const val EmfTypeEmfOnly: Int = 3

const val EmfTypeEmfPlusOnly: Int = 4

const val EmfTypeEmfPlusDual: Int = 5

class EncoderParameter(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Guid: GUID get() = memberAt(0L)
    var NumberOfValues: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias EncoderParameterValueType = Int

const val EncoderParameterValueTypeByte: Int = 1

const val EncoderParameterValueTypeASCII: Int = 2

const val EncoderParameterValueTypeShort: Int = 3

const val EncoderParameterValueTypeLong: Int = 4

const val EncoderParameterValueTypeRational: Int = 5

const val EncoderParameterValueTypeLongRange: Int = 6

const val EncoderParameterValueTypeUndefined: Int = 7

const val EncoderParameterValueTypeRationalRange: Int = 8

const val EncoderParameterValueTypePointer: Int = 9

class EncoderParameters(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Parameter: CPointer<EncoderParameter> get() = arrayMemberAt(8L)
}

typealias EncoderValue = Int

const val EncoderValueColorTypeCMYK: Int = 0

const val EncoderValueColorTypeYCCK: Int = 1

const val EncoderValueCompressionLZW: Int = 2

const val EncoderValueCompressionCCITT3: Int = 3

const val EncoderValueCompressionCCITT4: Int = 4

const val EncoderValueCompressionRle: Int = 5

const val EncoderValueCompressionNone: Int = 6

const val EncoderValueScanMethodInterlaced: Int = 7

const val EncoderValueScanMethodNonInterlaced: Int = 8

const val EncoderValueVersionGif87: Int = 9

const val EncoderValueVersionGif89: Int = 10

const val EncoderValueRenderProgressive: Int = 11

const val EncoderValueRenderNonProgressive: Int = 12

const val EncoderValueTransformRotate90: Int = 13

const val EncoderValueTransformRotate180: Int = 14

const val EncoderValueTransformRotate270: Int = 15

const val EncoderValueTransformFlipHorizontal: Int = 16

const val EncoderValueTransformFlipVertical: Int = 17

const val EncoderValueMultiFrame: Int = 18

const val EncoderValueLastFrame: Int = 19

const val EncoderValueFlush: Int = 20

const val EncoderValueFrameDimensionTime: Int = 21

const val EncoderValueFrameDimensionResolution: Int = 22

const val EncoderValueFrameDimensionPage: Int = 23

const val EncoderValueColorTypeGray: Int = 24

const val EncoderValueColorTypeRGB: Int = 25

typealias FillMode = Int

const val FillModeAlternate: Int = 0

const val FillModeWinding: Int = 1

typealias FlushIntention = Int

const val FlushIntentionFlush: Int = 0

const val FlushIntentionSync: Int = 1

typealias Font = Long

typealias FontCollection = Long

typealias FontFamily = Long

typealias FontStyle = Int

const val FontStyleRegular: Int = 0

const val FontStyleBold: Int = 1

const val FontStyleItalic: Int = 2

const val FontStyleBoldItalic: Int = 3

const val FontStyleUnderline: Int = 4

const val FontStyleStrikeout: Int = 8

private fun abiGdiplusAbort_0(self: COpaquePointer?): Int = method(self, 0).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class GdiplusAbort(ptr: COpaquePointer) : ComObject(ptr) {
    fun Abort(): Int = checkHresult(abiGdiplusAbort_0(ptr))
}

class GdiplusStartupInput(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var GdiplusVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DebugEventCallback: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var SuppressBackgroundThread: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var SuppressExternalCodecs: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class GdiplusStartupInputEx(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Base: GdiplusStartupInput get() = memberAt(0L)
    var StartupParameters: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class GdiplusStartupOutput(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NotificationHook: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var NotificationUnhook: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

typealias GdiplusStartupParams = Int

const val GdiplusStartupDefault: Int = 0

const val GdiplusStartupNoSetRound: Int = 1

const val GdiplusStartupSetPSValue: Int = 2

const val GdiplusStartupReserved0: Int = 4

const val GdiplusStartupReserved1: Int = 8

const val GdiplusStartupReserved2: Int = 16

const val GdiplusStartupTransparencyMask: Int = -16777216

typealias GenericFontFamily = Int

const val GenericFontFamilySerif: Int = 0

const val GenericFontFamilySansSerif: Int = 1

const val GenericFontFamilyMonospace: Int = 2

class GpAdjustableArrowCap(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpBitmap(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpBrush(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpCachedBitmap(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpCustomLineCap(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpFont(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpFontCollection(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpFontFamily(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpGraphics(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpHatch(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpImage(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpImageAttributes(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpInstalledFontCollection(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpLineGradient(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpMetafile(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpPath(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpPathGradient(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpPathIterator(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpPen(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpPrivateFontCollection(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpRegion(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpSolidFill(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

class GpStringFormat(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

typealias GpTestControlEnum = Int

const val TestControlForceBilinear: Int = 0

const val TestControlNoICM: Int = 1

const val TestControlGetBuildNumber: Int = 2

class GpTexture(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)
}

typealias HatchStyle = Int

const val HatchStyleHorizontal: Int = 0

const val HatchStyleVertical: Int = 1

const val HatchStyleForwardDiagonal: Int = 2

const val HatchStyleBackwardDiagonal: Int = 3

const val HatchStyleCross: Int = 4

const val HatchStyleDiagonalCross: Int = 5

const val HatchStyle05Percent: Int = 6

const val HatchStyle10Percent: Int = 7

const val HatchStyle20Percent: Int = 8

const val HatchStyle25Percent: Int = 9

const val HatchStyle30Percent: Int = 10

const val HatchStyle40Percent: Int = 11

const val HatchStyle50Percent: Int = 12

const val HatchStyle60Percent: Int = 13

const val HatchStyle70Percent: Int = 14

const val HatchStyle75Percent: Int = 15

const val HatchStyle80Percent: Int = 16

const val HatchStyle90Percent: Int = 17

const val HatchStyleLightDownwardDiagonal: Int = 18

const val HatchStyleLightUpwardDiagonal: Int = 19

const val HatchStyleDarkDownwardDiagonal: Int = 20

const val HatchStyleDarkUpwardDiagonal: Int = 21

const val HatchStyleWideDownwardDiagonal: Int = 22

const val HatchStyleWideUpwardDiagonal: Int = 23

const val HatchStyleLightVertical: Int = 24

const val HatchStyleLightHorizontal: Int = 25

const val HatchStyleNarrowVertical: Int = 26

const val HatchStyleNarrowHorizontal: Int = 27

const val HatchStyleDarkVertical: Int = 28

const val HatchStyleDarkHorizontal: Int = 29

const val HatchStyleDashedDownwardDiagonal: Int = 30

const val HatchStyleDashedUpwardDiagonal: Int = 31

const val HatchStyleDashedHorizontal: Int = 32

const val HatchStyleDashedVertical: Int = 33

const val HatchStyleSmallConfetti: Int = 34

const val HatchStyleLargeConfetti: Int = 35

const val HatchStyleZigZag: Int = 36

const val HatchStyleWave: Int = 37

const val HatchStyleDiagonalBrick: Int = 38

const val HatchStyleHorizontalBrick: Int = 39

const val HatchStyleWeave: Int = 40

const val HatchStylePlaid: Int = 41

const val HatchStyleDivot: Int = 42

const val HatchStyleDottedGrid: Int = 43

const val HatchStyleDottedDiamond: Int = 44

const val HatchStyleShingle: Int = 45

const val HatchStyleTrellis: Int = 46

const val HatchStyleSphere: Int = 47

const val HatchStyleSmallGrid: Int = 48

const val HatchStyleSmallCheckerBoard: Int = 49

const val HatchStyleLargeCheckerBoard: Int = 50

const val HatchStyleOutlinedDiamond: Int = 51

const val HatchStyleSolidDiamond: Int = 52

const val HatchStyleTotal: Int = 53

const val HatchStyleLargeGrid: Int = 4

const val HatchStyleMin: Int = 0

const val HatchStyleMax: Int = 52

typealias HistogramFormat = Int

const val HistogramFormatARGB: Int = 0

const val HistogramFormatPARGB: Int = 1

const val HistogramFormatRGB: Int = 2

const val HistogramFormatGray: Int = 3

const val HistogramFormatB: Int = 4

const val HistogramFormatG: Int = 5

const val HistogramFormatR: Int = 6

const val HistogramFormatA: Int = 7

typealias HotkeyPrefix = Int

const val HotkeyPrefixNone: Int = 0

const val HotkeyPrefixShow: Int = 1

const val HotkeyPrefixHide: Int = 2

class HueSaturationLightness(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Base: Effect get() = memberAt(0L)
}

class HueSaturationLightnessParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var hueLevel: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var saturationLevel: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var lightnessLevel: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

private fun abiIImageBytes_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageBytes_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIImageBytes_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

open class IImageBytes(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CountBytes(pcb: CPointer<*>?): Int = checkHresult(abiIImageBytes_3(ptr, pcb))
    fun CountBytes(pcb: CValuesRef<*>?): Int = memScoped { CountBytes(pcb?.getPointer(this)) }
    fun LockBytes(cb: UInt, ulOffset: UInt, ppvBytes: CPointer<*>?): Int = checkHresult(abiIImageBytes_4(ptr, cb, ulOffset, ppvBytes))
    fun LockBytes(cb: UInt, ulOffset: UInt, ppvBytes: CValuesRef<*>?): Int = memScoped { LockBytes(cb, ulOffset, ppvBytes?.getPointer(this)) }
    fun UnlockBytes(pvBytes: CPointer<*>?, cb: UInt, ulOffset: UInt): Int = checkHresult(abiIImageBytes_5(ptr, pvBytes, cb, ulOffset))
    fun UnlockBytes(pvBytes: CValuesRef<*>?, cb: UInt, ulOffset: UInt): Int = memScoped { UnlockBytes(pvBytes?.getPointer(this), cb, ulOffset) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25d1823u, 0x6c7du, 0x447bu, 0xbbdba3cbc3dfa2fcuL)
    }
}

interface IImageBytesImpl {
    fun CountBytes(pcb: COpaquePointer?): Int
    fun LockBytes(cb: UInt, ulOffset: UInt, ppvBytes: COpaquePointer?): Int
    fun UnlockBytes(pvBytes: COpaquePointer?, cb: UInt, ulOffset: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25d1823u, 0x6c7du, 0x447bu, 0xbbdba3cbc3dfa2fcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x25d1823u, 0x6c7du, 0x447bu, 0xbbdba3cbc3dfa2fcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageBytesImpl).CountBytes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IImageBytesImpl).LockBytes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IImageBytesImpl).UnlockBytes(a0, a1, a2) } },
            ))
        }
    }
}

typealias Image = Long

typealias ImageCodecFlags = Int

const val ImageCodecFlagsEncoder: Int = 1

const val ImageCodecFlagsDecoder: Int = 2

const val ImageCodecFlagsSupportBitmap: Int = 4

const val ImageCodecFlagsSupportVector: Int = 8

const val ImageCodecFlagsSeekableEncode: Int = 16

const val ImageCodecFlagsBlockingDecode: Int = 32

const val ImageCodecFlagsBuiltin: Int = 65536

const val ImageCodecFlagsSystem: Int = 131072

const val ImageCodecFlagsUser: Int = 262144

class ImageCodecInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    val Clsid: GUID get() = memberAt(0L)
    val FormatID: GUID get() = memberAt(16L)
    var CodecName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var DllName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var FormatDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var FilenameExtension: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var MimeType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var SigCount: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var SigSize: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var SigPattern: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var SigMask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

typealias ImageFlags = Int

const val ImageFlagsNone: Int = 0

const val ImageFlagsScalable: Int = 1

const val ImageFlagsHasAlpha: Int = 2

const val ImageFlagsHasTranslucent: Int = 4

const val ImageFlagsPartiallyScalable: Int = 8

const val ImageFlagsColorSpaceRGB: Int = 16

const val ImageFlagsColorSpaceCMYK: Int = 32

const val ImageFlagsColorSpaceGRAY: Int = 64

const val ImageFlagsColorSpaceYCBCR: Int = 128

const val ImageFlagsColorSpaceYCCK: Int = 256

const val ImageFlagsHasRealDPI: Int = 4096

const val ImageFlagsHasRealPixelSize: Int = 8192

const val ImageFlagsReadOnly: Int = 65536

const val ImageFlagsCaching: Int = 131072

class ImageItemData(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Position: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Desc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DescSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var DataSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Cookie: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

typealias ImageLockMode = Int

const val ImageLockModeRead: Int = 1

const val ImageLockModeWrite: Int = 2

const val ImageLockModeUserInputBuf: Int = 4

typealias ImageType = Int

const val ImageTypeUnknown: Int = 0

const val ImageTypeBitmap: Int = 1

const val ImageTypeMetafile: Int = 2

typealias InstalledFontCollection = Long

typealias InterpolationMode = Int

const val InterpolationModeInvalid: Int = -1

const val InterpolationModeDefault: Int = 0

const val InterpolationModeLowQuality: Int = 1

const val InterpolationModeHighQuality: Int = 2

const val InterpolationModeBilinear: Int = 3

const val InterpolationModeBicubic: Int = 4

const val InterpolationModeNearestNeighbor: Int = 5

const val InterpolationModeHighQualityBilinear: Int = 6

const val InterpolationModeHighQualityBicubic: Int = 7

typealias ItemDataPosition = Int

const val ItemDataPositionAfterHeader: Int = 0

const val ItemDataPositionAfterPalette: Int = 1

const val ItemDataPositionAfterBits: Int = 2

class Levels(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Base: Effect get() = memberAt(0L)
}

class LevelsParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var highlight: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var midtone: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var shadow: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias LineCap = Int

const val LineCapFlat: Int = 0

const val LineCapSquare: Int = 1

const val LineCapRound: Int = 2

const val LineCapTriangle: Int = 3

const val LineCapNoAnchor: Int = 16

const val LineCapSquareAnchor: Int = 17

const val LineCapRoundAnchor: Int = 18

const val LineCapDiamondAnchor: Int = 19

const val LineCapArrowAnchor: Int = 20

const val LineCapCustom: Int = 255

const val LineCapAnchorMask: Int = 240

typealias LineJoin = Int

const val LineJoinMiter: Int = 0

const val LineJoinBevel: Int = 1

const val LineJoinRound: Int = 2

const val LineJoinMiterClipped: Int = 3

typealias LinearGradientMode = Int

const val LinearGradientModeHorizontal: Int = 0

const val LinearGradientModeVertical: Int = 1

const val LinearGradientModeForwardDiagonal: Int = 2

const val LinearGradientModeBackwardDiagonal: Int = 3

typealias Matrix = Long

typealias MatrixOrder = Int

const val MatrixOrderPrepend: Int = 0

const val MatrixOrderAppend: Int = 1

typealias Metafile = Long

typealias MetafileFrameUnit = Int

const val MetafileFrameUnitPixel: Int = 2

const val MetafileFrameUnitPoint: Int = 3

const val MetafileFrameUnitInch: Int = 4

const val MetafileFrameUnitDocument: Int = 5

const val MetafileFrameUnitMillimeter: Int = 6

const val MetafileFrameUnitGdi: Int = 7

class MetafileHeader(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(140, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(88, 4)

        val WmfHeader: windows.win32.graphics.gdi.METAHEADER get() = memberAt(0L)
        val EmfHeader: ENHMETAHEADER3 get() = memberAt(0L)
    }

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var EmfPlusFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var DpiX: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var DpiY: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var X: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var Y: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var Width: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var Height: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(40L)
    var EmfPlusHeaderSize: Int
        get() = memberAt<IntVar>(128L).value
        set(value) {
            memberAt<IntVar>(128L).value = value
        }
    var LogicalDpiX: Int
        get() = memberAt<IntVar>(132L).value
        set(value) {
            memberAt<IntVar>(132L).value = value
        }
    var LogicalDpiY: Int
        get() = memberAt<IntVar>(136L).value
        set(value) {
            memberAt<IntVar>(136L).value = value
        }
}

typealias MetafileType = Int

const val MetafileTypeInvalid: Int = 0

const val MetafileTypeWmf: Int = 1

const val MetafileTypeWmfPlaceable: Int = 2

const val MetafileTypeEmf: Int = 3

const val MetafileTypeEmfPlusOnly: Int = 4

const val MetafileTypeEmfPlusDual: Int = 5

typealias ObjectType = Int

const val ObjectTypeInvalid: Int = 0

const val ObjectTypeBrush: Int = 1

const val ObjectTypePen: Int = 2

const val ObjectTypePath: Int = 3

const val ObjectTypeRegion: Int = 4

const val ObjectTypeImage: Int = 5

const val ObjectTypeFont: Int = 6

const val ObjectTypeStringFormat: Int = 7

const val ObjectTypeImageAttributes: Int = 8

const val ObjectTypeCustomLineCap: Int = 9

const val ObjectTypeGraphics: Int = 10

const val ObjectTypeMax: Int = 10

const val ObjectTypeMin: Int = 1

class PWMFRect16(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var Left: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var Top: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
    var Right: Short
        get() = memberAt<ShortVar>(4L).value
        set(value) {
            memberAt<ShortVar>(4L).value = value
        }
    var Bottom: Short
        get() = memberAt<ShortVar>(6L).value
        set(value) {
            memberAt<ShortVar>(6L).value = value
        }
}

typealias PaletteFlags = Int

const val PaletteFlagsHasAlpha: Int = 1

const val PaletteFlagsGrayScale: Int = 2

const val PaletteFlagsHalftone: Int = 4

typealias PaletteType = Int

const val PaletteTypeCustom: Int = 0

const val PaletteTypeOptimal: Int = 1

const val PaletteTypeFixedBW: Int = 2

const val PaletteTypeFixedHalftone8: Int = 3

const val PaletteTypeFixedHalftone27: Int = 4

const val PaletteTypeFixedHalftone64: Int = 5

const val PaletteTypeFixedHalftone125: Int = 6

const val PaletteTypeFixedHalftone216: Int = 7

const val PaletteTypeFixedHalftone252: Int = 8

const val PaletteTypeFixedHalftone256: Int = 9

typealias PathData = Long

typealias PathPointType = Int

const val PathPointTypeStart: Int = 0

const val PathPointTypeLine: Int = 1

const val PathPointTypeBezier: Int = 3

const val PathPointTypePathTypeMask: Int = 7

const val PathPointTypeDashMode: Int = 16

const val PathPointTypePathMarker: Int = 32

const val PathPointTypeCloseSubpath: Int = 128

const val PathPointTypeBezier3: Int = 3

typealias PenAlignment = Int

const val PenAlignmentCenter: Int = 0

const val PenAlignmentInset: Int = 1

typealias PenType = Int

const val PenTypeSolidColor: Int = 0

const val PenTypeHatchFill: Int = 1

const val PenTypeTextureFill: Int = 2

const val PenTypePathGradient: Int = 3

const val PenTypeLinearGradient: Int = 4

const val PenTypeUnknown: Int = -1

typealias PixelOffsetMode = Int

const val PixelOffsetModeInvalid: Int = -1

const val PixelOffsetModeDefault: Int = 0

const val PixelOffsetModeHighSpeed: Int = 1

const val PixelOffsetModeHighQuality: Int = 2

const val PixelOffsetModeNone: Int = 3

const val PixelOffsetModeHalf: Int = 4

class Point(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var X: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Y: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class PointF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var X: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var Y: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

typealias PrivateFontCollection = Long

class PropertyItem(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var id: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var length: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var type: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias QualityMode = Int

const val QualityModeInvalid: Int = -1

const val QualityModeDefault: Int = 0

const val QualityModeLow: Int = 1

const val QualityModeHigh: Int = 2

class Rect(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var X: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Y: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Width: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Height: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class RectF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var X: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var Y: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var Width: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var Height: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

class RedEyeCorrection(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Base: Effect get() = memberAt(0L)
}

class RedEyeCorrectionParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var numberOfAreas: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var areas: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias Region = Long

typealias RotateFlipType = Int

const val RotateNoneFlipNone: Int = 0

const val Rotate90FlipNone: Int = 1

const val Rotate180FlipNone: Int = 2

const val Rotate270FlipNone: Int = 3

const val RotateNoneFlipX: Int = 4

const val Rotate90FlipX: Int = 5

const val Rotate180FlipX: Int = 6

const val Rotate270FlipX: Int = 7

const val RotateNoneFlipY: Int = 6

const val Rotate90FlipY: Int = 7

const val Rotate180FlipY: Int = 4

const val Rotate270FlipY: Int = 5

const val RotateNoneFlipXY: Int = 2

const val Rotate90FlipXY: Int = 3

const val Rotate180FlipXY: Int = 0

const val Rotate270FlipXY: Int = 1

class Sharpen(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Base: Effect get() = memberAt(0L)
}

class SharpenParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var radius: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var amount: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

class Size(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Width: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Height: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class SizeF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Width: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var Height: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

typealias SmoothingMode = Int

const val SmoothingModeInvalid: Int = -1

const val SmoothingModeDefault: Int = 0

const val SmoothingModeHighSpeed: Int = 1

const val SmoothingModeHighQuality: Int = 2

const val SmoothingModeNone: Int = 3

const val SmoothingModeAntiAlias: Int = 4

const val SmoothingModeAntiAlias8x4: Int = 4

const val SmoothingModeAntiAlias8x8: Int = 5

typealias Status = Int

const val Ok: Int = 0

const val GenericError: Int = 1

const val InvalidParameter: Int = 2

const val OutOfMemory: Int = 3

const val ObjectBusy: Int = 4

const val InsufficientBuffer: Int = 5

const val NotImplemented: Int = 6

const val Win32Error: Int = 7

const val WrongState: Int = 8

const val Aborted: Int = 9

const val FileNotFound: Int = 10

const val ValueOverflow: Int = 11

const val AccessDenied: Int = 12

const val UnknownImageFormat: Int = 13

const val FontFamilyNotFound: Int = 14

const val FontStyleNotFound: Int = 15

const val NotTrueTypeFont: Int = 16

const val UnsupportedGdiplusVersion: Int = 17

const val GdiplusNotInitialized: Int = 18

const val PropertyNotFound: Int = 19

const val PropertyNotSupported: Int = 20

const val ProfileNotFound: Int = 21

typealias StringAlignment = Int

const val StringAlignmentNear: Int = 0

const val StringAlignmentCenter: Int = 1

const val StringAlignmentFar: Int = 2

typealias StringDigitSubstitute = Int

const val StringDigitSubstituteUser: Int = 0

const val StringDigitSubstituteNone: Int = 1

const val StringDigitSubstituteNational: Int = 2

const val StringDigitSubstituteTraditional: Int = 3

typealias StringFormatFlags = Int

const val StringFormatFlagsDirectionRightToLeft: Int = 1

const val StringFormatFlagsDirectionVertical: Int = 2

const val StringFormatFlagsNoFitBlackBox: Int = 4

const val StringFormatFlagsDisplayFormatControl: Int = 32

const val StringFormatFlagsNoFontFallback: Int = 1024

const val StringFormatFlagsMeasureTrailingSpaces: Int = 2048

const val StringFormatFlagsNoWrap: Int = 4096

const val StringFormatFlagsLineLimit: Int = 8192

const val StringFormatFlagsNoClip: Int = 16384

const val StringFormatFlagsBypassGDI: Int = -2147483648

typealias StringTrimming = Int

const val StringTrimmingNone: Int = 0

const val StringTrimmingCharacter: Int = 1

const val StringTrimmingWord: Int = 2

const val StringTrimmingEllipsisCharacter: Int = 3

const val StringTrimmingEllipsisWord: Int = 4

const val StringTrimmingEllipsisPath: Int = 5

typealias TextRenderingHint = Int

const val TextRenderingHintSystemDefault: Int = 0

const val TextRenderingHintSingleBitPerPixelGridFit: Int = 1

const val TextRenderingHintSingleBitPerPixel: Int = 2

const val TextRenderingHintAntiAliasGridFit: Int = 3

const val TextRenderingHintAntiAlias: Int = 4

const val TextRenderingHintClearTypeGridFit: Int = 5

class Tint(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val Base: Effect get() = memberAt(0L)
}

class TintParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var hue: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var amount: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias Unit = Int

const val UnitWorld: Int = 0

const val UnitDisplay: Int = 1

const val UnitPixel: Int = 2

const val UnitPoint: Int = 3

const val UnitInch: Int = 4

const val UnitDocument: Int = 5

const val UnitMillimeter: Int = 6

typealias WarpMode = Int

const val WarpModePerspective: Int = 0

const val WarpModeBilinear: Int = 1

class WmfPlaceableFileHeader(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(22, 2)

    var Key: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Hmf: Short
        get() = memberAt<ShortVar>(4L).value
        set(value) {
            memberAt<ShortVar>(4L).value = value
        }
    val BoundingBox: PWMFRect16 get() = memberAt(6L)
    var Inch: Short
        get() = memberAt<ShortVar>(14L).value
        set(value) {
            memberAt<ShortVar>(14L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Checksum: Short
        get() = memberAt<ShortVar>(20L).value
        set(value) {
            memberAt<ShortVar>(20L).value = value
        }
}

typealias WrapMode = Int

const val WrapModeTile: Int = 0

const val WrapModeTileFlipX: Int = 1

const val WrapModeTileFlipY: Int = 2

const val WrapModeTileFlipXY: Int = 3

const val WrapModeClamp: Int = 4

