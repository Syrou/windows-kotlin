@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.imaging

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(9)

const val WINCODEC_SDK_VERSION1: UInt = 0x236u

const val WINCODEC_SDK_VERSION2: UInt = 0x237u

val CLSID_WICImagingFactory: CValue<GUID> get() = guidOf(0xcacaf262u, 0x9370u, 0x4615u, 0xa13b9f5539da4c0auL)

val CLSID_WICImagingFactory1: CValue<GUID> get() = guidOf(0xcacaf262u, 0x9370u, 0x4615u, 0xa13b9f5539da4c0auL)

val CLSID_WICImagingFactory2: CValue<GUID> get() = guidOf(0x317d06e8u, 0x5f24u, 0x433du, 0xbdf779ce68d8abc2uL)

const val WINCODEC_SDK_VERSION: UInt = 0x237u

val GUID_VendorMicrosoft: CValue<GUID> get() = guidOf(0xf0e749cau, 0xedefu, 0x4589u, 0xa73aee0e626a2a2buL)

val GUID_VendorMicrosoftBuiltIn: CValue<GUID> get() = guidOf(0x257a30fdu, 0x6b6u, 0x462bu, 0xaea463f70b86e533uL)

val CLSID_WICPngDecoder: CValue<GUID> get() = guidOf(0x389ea17bu, 0x5078u, 0x4cdeu, 0xb6ef25c15175c751uL)

val CLSID_WICPngDecoder1: CValue<GUID> get() = guidOf(0x389ea17bu, 0x5078u, 0x4cdeu, 0xb6ef25c15175c751uL)

val CLSID_WICPngDecoder2: CValue<GUID> get() = guidOf(0xe018945bu, 0xaa86u, 0x4008u, 0x9bd46777a1e40c11uL)

val CLSID_WICBmpDecoder: CValue<GUID> get() = guidOf(0x6b462062u, 0x7cbfu, 0x400du, 0x9fdb813dd10f2778uL)

val CLSID_WICIcoDecoder: CValue<GUID> get() = guidOf(0xc61bfcdfu, 0x2e0fu, 0x4aadu, 0xa8d7e06bafebcdfeuL)

val CLSID_WICJpegDecoder: CValue<GUID> get() = guidOf(0x9456a480u, 0xe88bu, 0x43eau, 0x9e730b2d9b71b1cauL)

val CLSID_WICGifDecoder: CValue<GUID> get() = guidOf(0x381dda3cu, 0x9ce9u, 0x4834u, 0xa23e1f98f8fc52beuL)

val CLSID_WICTiffDecoder: CValue<GUID> get() = guidOf(0xb54e85d9u, 0xfe23u, 0x499fu, 0x8b886acea713752buL)

val CLSID_WICWmpDecoder: CValue<GUID> get() = guidOf(0xa26cec36u, 0x234cu, 0x4950u, 0xae16e34aace71d0duL)

val CLSID_WICDdsDecoder: CValue<GUID> get() = guidOf(0x9053699fu, 0xa341u, 0x429du, 0x9e90ee437cf80c73uL)

val CLSID_WICBmpEncoder: CValue<GUID> get() = guidOf(0x69be8bb4u, 0xd66du, 0x47c8u, 0x865aed1589433782uL)

val CLSID_WICPngEncoder: CValue<GUID> get() = guidOf(0x27949969u, 0x876au, 0x41d7u, 0x9447568f6a35a4dcuL)

val CLSID_WICJpegEncoder: CValue<GUID> get() = guidOf(0x1a34f5c1u, 0x4a5au, 0x46dcu, 0xb6441f4567e7a676uL)

val CLSID_WICGifEncoder: CValue<GUID> get() = guidOf(0x114f5598u, 0xb22u, 0x40a0u, 0x86a1c83ea495adbduL)

val CLSID_WICTiffEncoder: CValue<GUID> get() = guidOf(0x131be10u, 0x2001u, 0x4c5fu, 0xa9b0cc88fab64ce8uL)

val CLSID_WICWmpEncoder: CValue<GUID> get() = guidOf(0xac4ce3cbu, 0xe1c1u, 0x44cdu, 0x82155a1665509ec2uL)

val CLSID_WICDdsEncoder: CValue<GUID> get() = guidOf(0xa61dde94u, 0x66ceu, 0x4ac1u, 0x881b71680588895euL)

val CLSID_WICAdngDecoder: CValue<GUID> get() = guidOf(0x981d9411u, 0x909eu, 0x42a7u, 0x8f5da747ff052edbuL)

val CLSID_WICJpegQualcommPhoneEncoder: CValue<GUID> get() = guidOf(0x68ed5c62u, 0xf534u, 0x4979u, 0xb2b3686a12b2b34cuL)

val CLSID_WICHeifDecoder: CValue<GUID> get() = guidOf(0xe9a4a80au, 0x44feu, 0x4de4u, 0x89717150b10a5199uL)

val CLSID_WICHeifEncoder: CValue<GUID> get() = guidOf(0xdbecec1u, 0x9eb3u, 0x4860u, 0x9c6fddbe86634575uL)

val CLSID_WICWebpDecoder: CValue<GUID> get() = guidOf(0x7693e886u, 0x51c9u, 0x4070u, 0x84199f70738ec8fauL)

val CLSID_WICRAWDecoder: CValue<GUID> get() = guidOf(0x41945702u, 0x8302u, 0x44a6u, 0x9445ac98e8afa086uL)

val CLSID_WICJpegXLDecoder: CValue<GUID> get() = guidOf(0xfc6ceeceu, 0xaef5u, 0x4a23u, 0x96ec5984ffb486d9uL)

val CLSID_WICJpegXLEncoder: CValue<GUID> get() = guidOf(0xe4ecd3bu, 0x1ba6u, 0x4636u, 0x819856c73040964auL)

val GUID_ContainerFormatBmp: CValue<GUID> get() = guidOf(0xaf1d87eu, 0xfcfeu, 0x4188u, 0xbdeba7906471cbe3uL)

val GUID_ContainerFormatPng: CValue<GUID> get() = guidOf(0x1b7cfaf4u, 0x713fu, 0x473cu, 0xbbcd6137425faeafuL)

val GUID_ContainerFormatIco: CValue<GUID> get() = guidOf(0xa3a860c4u, 0x338fu, 0x4c17u, 0x919afba4b5628f21uL)

val GUID_ContainerFormatJpeg: CValue<GUID> get() = guidOf(0x19e4a5aau, 0x5662u, 0x4fc5u, 0xa0c01758028e1057uL)

val GUID_ContainerFormatTiff: CValue<GUID> get() = guidOf(0x163bcc30u, 0xe2e9u, 0x4f0bu, 0x961da3e9fdb788a3uL)

val GUID_ContainerFormatGif: CValue<GUID> get() = guidOf(0x1f8a5601u, 0x7d4du, 0x4cbdu, 0x9c821bc8d4eeb9a5uL)

val GUID_ContainerFormatWmp: CValue<GUID> get() = guidOf(0x57a37caau, 0x367au, 0x4540u, 0x916bf183c5093a4buL)

val GUID_ContainerFormatDds: CValue<GUID> get() = guidOf(0x9967cb95u, 0x2e85u, 0x4ac8u, 0x8ca283d7ccd425c9uL)

val GUID_ContainerFormatAdng: CValue<GUID> get() = guidOf(0xf3ff6d0du, 0x38c0u, 0x41c4u, 0xb1fe1f3824f17b84uL)

val GUID_ContainerFormatHeif: CValue<GUID> get() = guidOf(0xe1e62521u, 0x6787u, 0x405bu, 0xa339500715b5763fuL)

val GUID_ContainerFormatWebp: CValue<GUID> get() = guidOf(0xe094b0e2u, 0x67f2u, 0x45b3u, 0xb0ea115337ca7cf3uL)

val GUID_ContainerFormatRaw: CValue<GUID> get() = guidOf(0xfe99ce60u, 0xf19cu, 0x433cu, 0xa3ae00acefa9ca21uL)

val GUID_ContainerFormatJpegXL: CValue<GUID> get() = guidOf(0xfec14e3fu, 0x427au, 0x4736u, 0xaae627ed84f69322uL)

val CLSID_WICImagingCategories: CValue<GUID> get() = guidOf(0xfae3d380u, 0xfea4u, 0x4623u, 0x8c75c6b61110b681uL)

val CATID_WICBitmapDecoders: CValue<GUID> get() = guidOf(0x7ed96837u, 0x96f0u, 0x4812u, 0xb211f13c24117ed3uL)

val CATID_WICBitmapEncoders: CValue<GUID> get() = guidOf(0xac757296u, 0x3522u, 0x4e11u, 0x9862c17be5a1767euL)

val CATID_WICPixelFormats: CValue<GUID> get() = guidOf(0x2b46e70fu, 0xcda7u, 0x473eu, 0x89f6dc9630a2390buL)

val CATID_WICFormatConverters: CValue<GUID> get() = guidOf(0x7835eae8u, 0xbf14u, 0x49d1u, 0x93ce533a407b2248uL)

val CATID_WICMetadataReader: CValue<GUID> get() = guidOf(0x5af94d8u, 0x7174u, 0x4cd2u, 0xbe4a4124b80ee4b8uL)

val CATID_WICMetadataWriter: CValue<GUID> get() = guidOf(0xabe3b9a4u, 0x257du, 0x4b97u, 0xbd1a294af496222euL)

val CLSID_WICDefaultFormatConverter: CValue<GUID> get() = guidOf(0x1a3f11dcu, 0xb514u, 0x4b17u, 0x8c5f2154513852f1uL)

val CLSID_WICFormatConverterHighColor: CValue<GUID> get() = guidOf(0xac75d454u, 0x9f37u, 0x48f8u, 0xb9724e19bc856011uL)

val CLSID_WICFormatConverterNChannel: CValue<GUID> get() = guidOf(0xc17cabb2u, 0xd4a3u, 0x47d7u, 0xa557339b2efbd4f1uL)

val CLSID_WICFormatConverterWMPhoto: CValue<GUID> get() = guidOf(0x9cb5172bu, 0xd600u, 0x46bau, 0xab7777bb7e3a00d9uL)

val CLSID_WICPlanarFormatConverter: CValue<GUID> get() = guidOf(0x184132b8u, 0x32f8u, 0x4784u, 0x9131dd7224b23438uL)

const val WIC_JPEG_MAX_COMPONENT_COUNT: UInt = 0x4u

const val WIC_JPEG_MAX_TABLE_INDEX: UInt = 0x3u

const val WIC_JPEG_SAMPLE_FACTORS_ONE: UInt = 0x11u

const val WIC_JPEG_SAMPLE_FACTORS_THREE_420: UInt = 0x111122u

const val WIC_JPEG_SAMPLE_FACTORS_THREE_422: UInt = 0x111121u

const val WIC_JPEG_SAMPLE_FACTORS_THREE_440: UInt = 0x111112u

const val WIC_JPEG_SAMPLE_FACTORS_THREE_444: UInt = 0x111111u

const val WIC_JPEG_QUANTIZATION_BASELINE_ONE: UInt = 0x0u

const val WIC_JPEG_QUANTIZATION_BASELINE_THREE: UInt = 0x10100u

const val WIC_JPEG_HUFFMAN_BASELINE_ONE: UInt = 0x0u

const val WIC_JPEG_HUFFMAN_BASELINE_THREE: UInt = 0x111100u

val GUID_WICPixelFormatDontCare: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc900uL)

val GUID_WICPixelFormat1bppIndexed: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc901uL)

val GUID_WICPixelFormat2bppIndexed: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc902uL)

val GUID_WICPixelFormat4bppIndexed: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc903uL)

val GUID_WICPixelFormat8bppIndexed: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc904uL)

val GUID_WICPixelFormatBlackWhite: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc905uL)

val GUID_WICPixelFormat2bppGray: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc906uL)

val GUID_WICPixelFormat4bppGray: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc907uL)

val GUID_WICPixelFormat8bppGray: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc908uL)

val GUID_WICPixelFormat8bppAlpha: CValue<GUID> get() = guidOf(0xe6cd0116u, 0xeebau, 0x4161u, 0xaa8527dd9fb3a895uL)

val GUID_WICPixelFormat8bppDepth: CValue<GUID> get() = guidOf(0x4c9c9f45u, 0x1d89u, 0x4e31u, 0x9bc769343a0dca69uL)

val GUID_WICPixelFormat8bppGain: CValue<GUID> get() = guidOf(0xa884022au, 0xaf13u, 0x4c16u, 0xb746619bf618b878uL)

val GUID_WICPixelFormat24bppRGBGain: CValue<GUID> get() = guidOf(0xa5022b24u, 0x7109u, 0x443bu, 0x994825b6ed8f39fduL)

val GUID_WICPixelFormat32bppBGRGain: CValue<GUID> get() = guidOf(0x837d6738u, 0x208au, 0x43e0u, 0x899579ab74407402uL)

val GUID_WICPixelFormat16bppBGR555: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc909uL)

val GUID_WICPixelFormat16bppBGR565: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc90auL)

val GUID_WICPixelFormat16bppBGRA5551: CValue<GUID> get() = guidOf(0x5ec7c2bu, 0xf1e6u, 0x4961u, 0xad46e1cc810a87d2uL)

val GUID_WICPixelFormat16bppGray: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc90buL)

val GUID_WICPixelFormat24bppBGR: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc90cuL)

val GUID_WICPixelFormat24bppRGB: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc90duL)

val GUID_WICPixelFormat32bppBGR: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc90euL)

val GUID_WICPixelFormat32bppBGRA: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc90fuL)

val GUID_WICPixelFormat32bppPBGRA: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc910uL)

val GUID_WICPixelFormat32bppGrayFloat: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc911uL)

val GUID_WICPixelFormat32bppRGB: CValue<GUID> get() = guidOf(0xd98c6b95u, 0x3efeu, 0x47d6u, 0xbb25eb1748ab0cf1uL)

val GUID_WICPixelFormat32bppRGBA: CValue<GUID> get() = guidOf(0xf5c7ad2du, 0x6a8du, 0x43ddu, 0xa7a8a29935261ae9uL)

val GUID_WICPixelFormat32bppPRGBA: CValue<GUID> get() = guidOf(0x3cc4a650u, 0xa527u, 0x4d37u, 0xa9163142c7ebedbauL)

val GUID_WICPixelFormat48bppRGB: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc915uL)

val GUID_WICPixelFormat48bppBGR: CValue<GUID> get() = guidOf(0xe605a384u, 0xb468u, 0x46ceu, 0xbb2e36f180e64313uL)

val GUID_WICPixelFormat64bppRGB: CValue<GUID> get() = guidOf(0xa1182111u, 0x186du, 0x4d42u, 0xbc6a9c8303a8dff9uL)

val GUID_WICPixelFormat64bppRGBA: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc916uL)

val GUID_WICPixelFormat64bppBGRA: CValue<GUID> get() = guidOf(0x1562ff7cu, 0xd352u, 0x46f9u, 0x979e42976b792246uL)

val GUID_WICPixelFormat64bppPRGBA: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc917uL)

val GUID_WICPixelFormat64bppPBGRA: CValue<GUID> get() = guidOf(0x8c518e8eu, 0xa4ecu, 0x468bu, 0xae70c9a35a9c5530uL)

val GUID_WICPixelFormat16bppGrayFixedPoint: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc913uL)

val GUID_WICPixelFormat32bppBGR101010: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc914uL)

val GUID_WICPixelFormat48bppRGBFixedPoint: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc912uL)

val GUID_WICPixelFormat48bppBGRFixedPoint: CValue<GUID> get() = guidOf(0x49ca140eu, 0xcab6u, 0x493bu, 0x9ddf60187c37532auL)

val GUID_WICPixelFormat96bppRGBFixedPoint: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc918uL)

val GUID_WICPixelFormat96bppRGBFloat: CValue<GUID> get() = guidOf(0xe3fed78fu, 0xe8dbu, 0x4acfu, 0x84c1e97f6136b327uL)

val GUID_WICPixelFormat128bppRGBAFloat: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc919uL)

val GUID_WICPixelFormat128bppPRGBAFloat: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc91auL)

val GUID_WICPixelFormat128bppRGBFloat: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc91buL)

val GUID_WICPixelFormat32bppCMYK: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc91cuL)

val GUID_WICPixelFormat64bppRGBAFixedPoint: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc91duL)

val GUID_WICPixelFormat64bppBGRAFixedPoint: CValue<GUID> get() = guidOf(0x356de33cu, 0x54d2u, 0x4a23u, 0xbb049b7bf9b1d42duL)

val GUID_WICPixelFormat64bppRGBFixedPoint: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc940uL)

val GUID_WICPixelFormat128bppRGBAFixedPoint: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc91euL)

val GUID_WICPixelFormat128bppRGBFixedPoint: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc941uL)

val GUID_WICPixelFormat64bppRGBAHalf: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc93auL)

val GUID_WICPixelFormat64bppPRGBAHalf: CValue<GUID> get() = guidOf(0x58ad26c2u, 0xc623u, 0x4d9du, 0xb320387e49f8c442uL)

val GUID_WICPixelFormat64bppRGBHalf: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc942uL)

val GUID_WICPixelFormat48bppRGBHalf: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc93buL)

val GUID_WICPixelFormat32bppRGBE: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc93duL)

val GUID_WICPixelFormat16bppGrayHalf: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc93euL)

val GUID_WICPixelFormat32bppGrayFixedPoint: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc93fuL)

val GUID_WICPixelFormat32bppRGBA1010102: CValue<GUID> get() = guidOf(0x25238d72u, 0xfcf9u, 0x4522u, 0xb5145578e5ad55e0uL)

val GUID_WICPixelFormat32bppRGBA1010102XR: CValue<GUID> get() = guidOf(0xde6b9au, 0xc101u, 0x434bu, 0xb502d0165ee1122cuL)

val GUID_WICPixelFormat32bppR10G10B10A2: CValue<GUID> get() = guidOf(0x604e1bb5u, 0x8a3cu, 0x4b65u, 0xb11cbc0b8dd75b7fuL)

val GUID_WICPixelFormat32bppR10G10B10A2HDR10: CValue<GUID> get() = guidOf(0x9c215c5du, 0x1accu, 0x4f0eu, 0xa4bc70fb3ae8fd28uL)

val GUID_WICPixelFormat64bppCMYK: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc91fuL)

val GUID_WICPixelFormat24bpp3Channels: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc920uL)

val GUID_WICPixelFormat32bpp4Channels: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc921uL)

val GUID_WICPixelFormat40bpp5Channels: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc922uL)

val GUID_WICPixelFormat48bpp6Channels: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc923uL)

val GUID_WICPixelFormat56bpp7Channels: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc924uL)

val GUID_WICPixelFormat64bpp8Channels: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc925uL)

val GUID_WICPixelFormat48bpp3Channels: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc926uL)

val GUID_WICPixelFormat64bpp4Channels: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc927uL)

val GUID_WICPixelFormat80bpp5Channels: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc928uL)

val GUID_WICPixelFormat96bpp6Channels: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc929uL)

val GUID_WICPixelFormat112bpp7Channels: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc92auL)

val GUID_WICPixelFormat128bpp8Channels: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc92buL)

val GUID_WICPixelFormat40bppCMYKAlpha: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc92cuL)

val GUID_WICPixelFormat80bppCMYKAlpha: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc92duL)

val GUID_WICPixelFormat32bpp3ChannelsAlpha: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc92euL)

val GUID_WICPixelFormat40bpp4ChannelsAlpha: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc92fuL)

val GUID_WICPixelFormat48bpp5ChannelsAlpha: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc930uL)

val GUID_WICPixelFormat56bpp6ChannelsAlpha: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc931uL)

val GUID_WICPixelFormat64bpp7ChannelsAlpha: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc932uL)

val GUID_WICPixelFormat72bpp8ChannelsAlpha: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc933uL)

val GUID_WICPixelFormat64bpp3ChannelsAlpha: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc934uL)

val GUID_WICPixelFormat80bpp4ChannelsAlpha: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc935uL)

val GUID_WICPixelFormat96bpp5ChannelsAlpha: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc936uL)

val GUID_WICPixelFormat112bpp6ChannelsAlpha: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc937uL)

val GUID_WICPixelFormat128bpp7ChannelsAlpha: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc938uL)

val GUID_WICPixelFormat144bpp8ChannelsAlpha: CValue<GUID> get() = guidOf(0x6fddc324u, 0x4e03u, 0x4bfeu, 0xb1853d77768dc939uL)

val GUID_WICPixelFormat8bppY: CValue<GUID> get() = guidOf(0x91b4db54u, 0x2df9u, 0x42f0u, 0xb4492909bb3df88euL)

val GUID_WICPixelFormat8bppCb: CValue<GUID> get() = guidOf(0x1339f224u, 0x6bfeu, 0x4c3eu, 0x9302e4f3a6d0ca2auL)

val GUID_WICPixelFormat8bppCr: CValue<GUID> get() = guidOf(0xb8145053u, 0x2116u, 0x49f0u, 0x8835ed844b205c51uL)

val GUID_WICPixelFormat16bppCbCr: CValue<GUID> get() = guidOf(0xff95ba6eu, 0x11e0u, 0x4263u, 0xbb4501721f3460a4uL)

val GUID_WICPixelFormat16bppYQuantizedDctCoefficients: CValue<GUID> get() = guidOf(0xa355f433u, 0x48e8u, 0x4a42u, 0x84d8e2aa26ca80a4uL)

val GUID_WICPixelFormat16bppCbQuantizedDctCoefficients: CValue<GUID> get() = guidOf(0xd2c4ff61u, 0x56a5u, 0x49c2u, 0x8b5c4c1925964837uL)

val GUID_WICPixelFormat16bppCrQuantizedDctCoefficients: CValue<GUID> get() = guidOf(0x2fe354f0u, 0x1680u, 0x42d8u, 0x9231e73c0565bfc1uL)

const val FACILITY_WINCODEC_ERR: UInt = 0x898u

const val WINCODEC_ERR_BASE: UInt = 0x2000u

const val WINCODEC_ERR_GENERIC_ERROR: Int = -2147467259

const val WINCODEC_ERR_INVALIDPARAMETER: Int = -2147024809

const val WINCODEC_ERR_OUTOFMEMORY: Int = -2147024882

const val WINCODEC_ERR_NOTIMPLEMENTED: Int = -2147467263

const val WINCODEC_ERR_ABORTED: Int = -2147467260

const val WINCODEC_ERR_ACCESSDENIED: Int = -2147024891

const val WICRawChangeNotification_ExposureCompensation: UInt = 0x1u

const val WICRawChangeNotification_NamedWhitePoint: UInt = 0x2u

const val WICRawChangeNotification_KelvinWhitePoint: UInt = 0x4u

const val WICRawChangeNotification_RGBWhitePoint: UInt = 0x8u

const val WICRawChangeNotification_Contrast: UInt = 0x10u

const val WICRawChangeNotification_Gamma: UInt = 0x20u

const val WICRawChangeNotification_Sharpness: UInt = 0x40u

const val WICRawChangeNotification_Saturation: UInt = 0x80u

const val WICRawChangeNotification_Tint: UInt = 0x100u

const val WICRawChangeNotification_NoiseReduction: UInt = 0x200u

const val WICRawChangeNotification_DestinationColorContext: UInt = 0x400u

const val WICRawChangeNotification_ToneCurve: UInt = 0x800u

const val WICRawChangeNotification_Rotation: UInt = 0x1000u

const val WICRawChangeNotification_RenderMode: UInt = 0x2000u

val GUID_MetadataFormatUnknown: CValue<GUID> get() = guidOf(0xa45e592fu, 0x9078u, 0x4a7cu, 0xadb54edc4fd61b1fuL)

val GUID_MetadataFormatIfd: CValue<GUID> get() = guidOf(0x537396c6u, 0x2d8au, 0x4bb6u, 0x9bf82f0a8e2a3adfuL)

val GUID_MetadataFormatSubIfd: CValue<GUID> get() = guidOf(0x58a2e128u, 0x2db9u, 0x4e57u, 0xbb145177891ed331uL)

val GUID_MetadataFormatExif: CValue<GUID> get() = guidOf(0x1c3c4f9du, 0xb84au, 0x467du, 0x949336cfbd59ea57uL)

val GUID_MetadataFormatGps: CValue<GUID> get() = guidOf(0x7134ab8au, 0x9351u, 0x44adu, 0xaf62448db6b502ecuL)

val GUID_MetadataFormatInterop: CValue<GUID> get() = guidOf(0xed686f8eu, 0x681fu, 0x4c8bu, 0xbd41a8addbf6b3fcuL)

val GUID_MetadataFormatApp0: CValue<GUID> get() = guidOf(0x79007028u, 0x268du, 0x45d6u, 0xa3c2354e6a504bc9uL)

val GUID_MetadataFormatApp1: CValue<GUID> get() = guidOf(0x8fd3dfc3u, 0xf951u, 0x492bu, 0x817f69c2e6d9a5b0uL)

val GUID_MetadataFormatApp13: CValue<GUID> get() = guidOf(0x326556a2u, 0xf502u, 0x4354u, 0x9cc08e3f48eaf6b5uL)

val GUID_MetadataFormatIPTC: CValue<GUID> get() = guidOf(0x4fab0914u, 0xe129u, 0x4087u, 0xa1d1bc812d45a7b5uL)

val GUID_MetadataFormatIRB: CValue<GUID> get() = guidOf(0x16100d66u, 0x8570u, 0x4bb9u, 0xb92dfda4b23ece67uL)

val GUID_MetadataFormat8BIMIPTC: CValue<GUID> get() = guidOf(0x10568cu, 0x852u, 0x4e6au, 0xb1915c33ac5b0430uL)

val GUID_MetadataFormat8BIMResolutionInfo: CValue<GUID> get() = guidOf(0x739f305du, 0x81dbu, 0x43cbu, 0xac5e55013ef9f003uL)

val GUID_MetadataFormat8BIMIPTCDigest: CValue<GUID> get() = guidOf(0x1ca32285u, 0x9ccdu, 0x4786u, 0x8bd879539db6a006uL)

val GUID_MetadataFormatXMP: CValue<GUID> get() = guidOf(0xbb5acc38u, 0xf216u, 0x4cecu, 0xa6c55f6e739763a9uL)

val GUID_MetadataFormatThumbnail: CValue<GUID> get() = guidOf(0x243dcee9u, 0x8703u, 0x40eeu, 0x8ef022a600b8058cuL)

val GUID_MetadataFormatChunktEXt: CValue<GUID> get() = guidOf(0x568d8936u, 0xc0a9u, 0x4923u, 0x905ddf2b38238fbcuL)

val GUID_MetadataFormatXMPStruct: CValue<GUID> get() = guidOf(0x22383cf1u, 0xed17u, 0x4e2eu, 0xaf17d85b8f6b30d0uL)

val GUID_MetadataFormatXMPBag: CValue<GUID> get() = guidOf(0x833cca5fu, 0xdcb7u, 0x4516u, 0x806f6596ab26dce4uL)

val GUID_MetadataFormatXMPSeq: CValue<GUID> get() = guidOf(0x63e8df02u, 0xeb6cu, 0x456cu, 0xa224b25e794fd648uL)

val GUID_MetadataFormatXMPAlt: CValue<GUID> get() = guidOf(0x7b08a675u, 0x91aau, 0x481bu, 0xa7984da94908613buL)

val GUID_MetadataFormatLSD: CValue<GUID> get() = guidOf(0xe256031eu, 0x6299u, 0x4929u, 0xb98d5ac884afba92uL)

val GUID_MetadataFormatIMD: CValue<GUID> get() = guidOf(0xbd2bb086u, 0x4d52u, 0x48ddu, 0x9677db483e85ae8fuL)

val GUID_MetadataFormatGCE: CValue<GUID> get() = guidOf(0x2a25cad8u, 0xdeebu, 0x4c69u, 0xa7880ec2266dcafduL)

val GUID_MetadataFormatAPE: CValue<GUID> get() = guidOf(0x2e043dc2u, 0xc967u, 0x4e05u, 0x875e618bf67e85c3uL)

val GUID_MetadataFormatJpegChrominance: CValue<GUID> get() = guidOf(0xf73d0dcfu, 0xcec6u, 0x4f85u, 0x9b0e1c3956b1bef7uL)

val GUID_MetadataFormatJpegLuminance: CValue<GUID> get() = guidOf(0x86908007u, 0xedfcu, 0x4860u, 0x8d4b4ee6e83e6058uL)

val GUID_MetadataFormatJpegComment: CValue<GUID> get() = guidOf(0x220e5f33u, 0xafd3u, 0x474eu, 0x9d317d4fe730f557uL)

val GUID_MetadataFormatGifComment: CValue<GUID> get() = guidOf(0xc4b6e0e0u, 0xcfb4u, 0x4ad3u, 0xab339aad2355a34auL)

val GUID_MetadataFormatChunkgAMA: CValue<GUID> get() = guidOf(0xf00935a5u, 0x1d5du, 0x4cd1u, 0x81b29324d7eca781uL)

val GUID_MetadataFormatChunkbKGD: CValue<GUID> get() = guidOf(0xe14d3571u, 0x6b47u, 0x4deau, 0xb60a87ce0a78dfb7uL)

val GUID_MetadataFormatChunkiTXt: CValue<GUID> get() = guidOf(0xc2bec729u, 0xb68u, 0x4b77u, 0xaa0e6295a6ac1814uL)

val GUID_MetadataFormatChunkcHRM: CValue<GUID> get() = guidOf(0x9db3655bu, 0x2842u, 0x44b3u, 0x806712e9b375556auL)

val GUID_MetadataFormatChunkhIST: CValue<GUID> get() = guidOf(0xc59a82dau, 0xdb74u, 0x48a4u, 0xbd6ab69c4931ef95uL)

val GUID_MetadataFormatChunkiCCP: CValue<GUID> get() = guidOf(0xeb4349abu, 0xb685u, 0x450fu, 0x91b5e802e892536cuL)

val GUID_MetadataFormatChunksRGB: CValue<GUID> get() = guidOf(0xc115fd36u, 0xcc6fu, 0x4e3fu, 0x8363524b87c6b0d9uL)

val GUID_MetadataFormatChunktIME: CValue<GUID> get() = guidOf(0x6b00ae2du, 0xe24bu, 0x460au, 0x98b6878bd03072fduL)

val GUID_MetadataFormatDds: CValue<GUID> get() = guidOf(0x4a064603u, 0x8c33u, 0x4e60u, 0x9c29136231702d08uL)

val GUID_MetadataFormatHeif: CValue<GUID> get() = guidOf(0x817ef3e1u, 0x1288u, 0x45f4u, 0xa852260d9e7cce83uL)

val GUID_MetadataFormatHeifHDR: CValue<GUID> get() = guidOf(0x568b8d8au, 0x1e65u, 0x438cu, 0x8968d60e1012beb9uL)

val GUID_MetadataFormatWebpANIM: CValue<GUID> get() = guidOf(0x6dc4fda6u, 0x78e6u, 0x4102u, 0xae35bcfa1edcc78buL)

val GUID_MetadataFormatWebpANMF: CValue<GUID> get() = guidOf(0x43c105eeu, 0xb93bu, 0x4abbu, 0xb003a08c0d870471uL)

val GUID_MetadataFormatJpegXLAnim: CValue<GUID> get() = guidOf(0x501c2e24u, 0x7a7du, 0x42b2u, 0x93c7b4f45bcc92f7uL)

val GUID_MetadataFormatJpegXLAnimFrame: CValue<GUID> get() = guidOf(0x958ecc2cu, 0x36cbu, 0x4af9u, 0x9ea80b74baccfd3euL)

val GUID_MetadataFormatGainMap: CValue<GUID> get() = guidOf(0x568d3138u, 0xc446u, 0x4ec2u, 0xa7a859abb16d21e3uL)

val CLSID_WICUnknownMetadataReader: CValue<GUID> get() = guidOf(0x699745c2u, 0x5066u, 0x4b82u, 0xa8e3d40478dbec8cuL)

val CLSID_WICUnknownMetadataWriter: CValue<GUID> get() = guidOf(0xa09cca86u, 0x27bau, 0x4f39u, 0x9053121fa4dc08fcuL)

val CLSID_WICApp0MetadataWriter: CValue<GUID> get() = guidOf(0xf3c633a2u, 0x46c8u, 0x498eu, 0x8fbbcc6f721bbcdeuL)

val CLSID_WICApp0MetadataReader: CValue<GUID> get() = guidOf(0x43324b33u, 0xa78fu, 0x480fu, 0x91119638aaccc832uL)

val CLSID_WICApp1MetadataWriter: CValue<GUID> get() = guidOf(0xee366069u, 0x1832u, 0x420fu, 0xb3810479ad066f19uL)

val CLSID_WICApp1MetadataReader: CValue<GUID> get() = guidOf(0xdde33513u, 0x774eu, 0x4bcdu, 0xae7902f4adfe62fcuL)

val CLSID_WICApp13MetadataWriter: CValue<GUID> get() = guidOf(0x7b19a919u, 0xa9d6u, 0x49e5u, 0xbd4502c34e4e4cd5uL)

val CLSID_WICApp13MetadataReader: CValue<GUID> get() = guidOf(0xaa7e3c50u, 0x864cu, 0x4604u, 0xbc048b0b76e637f6uL)

val CLSID_WICIfdMetadataReader: CValue<GUID> get() = guidOf(0x8f914656u, 0x9d0au, 0x4eb2u, 0x90190bf96d8a9ee6uL)

val CLSID_WICIfdMetadataWriter: CValue<GUID> get() = guidOf(0xb1ebfc28u, 0xc9bdu, 0x47a2u, 0x8d33b948769777a7uL)

val CLSID_WICSubIfdMetadataReader: CValue<GUID> get() = guidOf(0x50d42f09u, 0xecd1u, 0x4b41u, 0xb65dda1fdaa75663uL)

val CLSID_WICSubIfdMetadataWriter: CValue<GUID> get() = guidOf(0x8ade5386u, 0x8e9bu, 0x4f4cu, 0xacf2f0008706b238uL)

val CLSID_WICExifMetadataReader: CValue<GUID> get() = guidOf(0xd9403860u, 0x297fu, 0x4a49u, 0xbf9b77898150a442uL)

val CLSID_WICExifMetadataWriter: CValue<GUID> get() = guidOf(0xc9a14cdau, 0xc339u, 0x460bu, 0x9078d4debcfabe91uL)

val CLSID_WICGpsMetadataReader: CValue<GUID> get() = guidOf(0x3697790bu, 0x223bu, 0x484eu, 0x9925c4869218f17auL)

val CLSID_WICGpsMetadataWriter: CValue<GUID> get() = guidOf(0xcb8c13e4u, 0x62b5u, 0x4c96u, 0xa48b6ba6ace39c76uL)

val CLSID_WICInteropMetadataReader: CValue<GUID> get() = guidOf(0xb5c8b898u, 0x74u, 0x459fu, 0xb700860d4651ea14uL)

val CLSID_WICInteropMetadataWriter: CValue<GUID> get() = guidOf(0x122ec645u, 0xcd7eu, 0x44d8u, 0xb1862c8c20c3b50fuL)

val CLSID_WICThumbnailMetadataReader: CValue<GUID> get() = guidOf(0xfb012959u, 0xf4f6u, 0x44d7u, 0x9d09daa087a9db57uL)

val CLSID_WICThumbnailMetadataWriter: CValue<GUID> get() = guidOf(0xd049b20cu, 0x5dd0u, 0x44feu, 0xb0b38f92c8e6d080uL)

val CLSID_WICIPTCMetadataReader: CValue<GUID> get() = guidOf(0x3012959u, 0xf4f6u, 0x44d7u, 0x9d09daa087a9db57uL)

val CLSID_WICIPTCMetadataWriter: CValue<GUID> get() = guidOf(0x1249b20cu, 0x5dd0u, 0x44feu, 0xb0b38f92c8e6d080uL)

val CLSID_WICIRBMetadataReader: CValue<GUID> get() = guidOf(0xd4dcd3d7u, 0xb4c2u, 0x47d9u, 0xa6bfb89ba396a4a3uL)

val CLSID_WICIRBMetadataWriter: CValue<GUID> get() = guidOf(0x5c5c1935u, 0x235u, 0x4434u, 0x80bc251bc1ec39c6uL)

val CLSID_WIC8BIMIPTCMetadataReader: CValue<GUID> get() = guidOf(0x10668cu, 0x801u, 0x4da6u, 0xa4a4826522b6d28fuL)

val CLSID_WIC8BIMIPTCMetadataWriter: CValue<GUID> get() = guidOf(0x108226u, 0xee41u, 0x44a2u, 0x9e9c4be4d5b1d2cduL)

val CLSID_WIC8BIMResolutionInfoMetadataReader: CValue<GUID> get() = guidOf(0x5805137au, 0xe348u, 0x4f7cu, 0xb3cc6db9965a0599uL)

val CLSID_WIC8BIMResolutionInfoMetadataWriter: CValue<GUID> get() = guidOf(0x4ff2fe0eu, 0xe74au, 0x4b71u, 0x98c4ab7dc16707bauL)

val CLSID_WIC8BIMIPTCDigestMetadataReader: CValue<GUID> get() = guidOf(0x2805f1eu, 0xd5aau, 0x415bu, 0x82c561c033a988a6uL)

val CLSID_WIC8BIMIPTCDigestMetadataWriter: CValue<GUID> get() = guidOf(0x2db5e62bu, 0xd67u, 0x495fu, 0x8f9dc2f0188647acuL)

val CLSID_WICPngTextMetadataReader: CValue<GUID> get() = guidOf(0x4b59afccu, 0xb8c3u, 0x408au, 0xb67089e5fab6fda7uL)

val CLSID_WICPngTextMetadataWriter: CValue<GUID> get() = guidOf(0xb5ebafb9u, 0x253eu, 0x4a72u, 0xa7440762d2685683uL)

val CLSID_WICXMPMetadataReader: CValue<GUID> get() = guidOf(0x72b624dfu, 0xae11u, 0x4948u, 0xa65c351eb0829419uL)

val CLSID_WICXMPMetadataWriter: CValue<GUID> get() = guidOf(0x1765e14eu, 0x1bd4u, 0x462eu, 0xb6b1590bf1262ac6uL)

val CLSID_WICXMPStructMetadataReader: CValue<GUID> get() = guidOf(0x1b90d9au, 0x8209u, 0x47f7u, 0x9c52e1244bf50ceduL)

val CLSID_WICXMPStructMetadataWriter: CValue<GUID> get() = guidOf(0x22c21f93u, 0x7ddbu, 0x411cu, 0x9b17c5b7bd064abcuL)

val CLSID_WICXMPBagMetadataReader: CValue<GUID> get() = guidOf(0xe7e79a30u, 0x4f2cu, 0x4fabu, 0x8d00394f2d6bbebeuL)

val CLSID_WICXMPBagMetadataWriter: CValue<GUID> get() = guidOf(0xed822c8cu, 0xd6beu, 0x4301u, 0xa6310e1416bad28fuL)

val CLSID_WICXMPSeqMetadataReader: CValue<GUID> get() = guidOf(0x7f12e753u, 0xfc71u, 0x43d7u, 0xa51d92f35977abb5uL)

val CLSID_WICXMPSeqMetadataWriter: CValue<GUID> get() = guidOf(0x6d68d1deu, 0xd432u, 0x4b0fu, 0x923a091183a9bda7uL)

val CLSID_WICXMPAltMetadataReader: CValue<GUID> get() = guidOf(0xaa94dcc2u, 0xb8b0u, 0x4898u, 0xb835000aabd74393uL)

val CLSID_WICXMPAltMetadataWriter: CValue<GUID> get() = guidOf(0x76c2a6cu, 0xf78fu, 0x4c46u, 0xa7233583e70876eauL)

val CLSID_WICLSDMetadataReader: CValue<GUID> get() = guidOf(0x41070793u, 0x59e4u, 0x479au, 0xa1f7954adc2ef5fcuL)

val CLSID_WICLSDMetadataWriter: CValue<GUID> get() = guidOf(0x73c037e7u, 0xe5d9u, 0x4954u, 0x876a6da81d6e5768uL)

val CLSID_WICGCEMetadataReader: CValue<GUID> get() = guidOf(0xb92e345du, 0xf52du, 0x41f3u, 0xb562081bc772e3b9uL)

val CLSID_WICGCEMetadataWriter: CValue<GUID> get() = guidOf(0xaf95dc76u, 0x16b2u, 0x47f4u, 0xb3ea3c31796693e7uL)

val CLSID_WICIMDMetadataReader: CValue<GUID> get() = guidOf(0x7447a267u, 0x15u, 0x42c8u, 0xa8f1fb3b94c68361uL)

val CLSID_WICIMDMetadataWriter: CValue<GUID> get() = guidOf(0x8c89071fu, 0x452eu, 0x4e95u, 0x96829d1024627172uL)

val CLSID_WICAPEMetadataReader: CValue<GUID> get() = guidOf(0x1767b93au, 0xb021u, 0x44eau, 0x920f863c11f4f768uL)

val CLSID_WICAPEMetadataWriter: CValue<GUID> get() = guidOf(0xbd6edfcau, 0x2890u, 0x482fu, 0xb2338d7339a1cf8duL)

val CLSID_WICJpegChrominanceMetadataReader: CValue<GUID> get() = guidOf(0x50b1904bu, 0xf28fu, 0x4574u, 0x93f40bade82c69e9uL)

val CLSID_WICJpegChrominanceMetadataWriter: CValue<GUID> get() = guidOf(0x3ff566f0u, 0x6e6bu, 0x49d4u, 0x96e6b78886692c62uL)

val CLSID_WICJpegLuminanceMetadataReader: CValue<GUID> get() = guidOf(0x356f2f88u, 0x5a6u, 0x4728u, 0xb9a41bfbce04d838uL)

val CLSID_WICJpegLuminanceMetadataWriter: CValue<GUID> get() = guidOf(0x1d583abcu, 0x8a0eu, 0x4657u, 0x9982a380ca58fb4buL)

val CLSID_WICJpegCommentMetadataReader: CValue<GUID> get() = guidOf(0x9f66347cu, 0x60c4u, 0x4c4du, 0xab58d2358685f607uL)

val CLSID_WICJpegCommentMetadataWriter: CValue<GUID> get() = guidOf(0xe573236fu, 0x55b1u, 0x4edau, 0x81ea9f65db0290d3uL)

val CLSID_WICGifCommentMetadataReader: CValue<GUID> get() = guidOf(0x32557d3bu, 0x69dcu, 0x4f95u, 0x836ef5972b2f6159uL)

val CLSID_WICGifCommentMetadataWriter: CValue<GUID> get() = guidOf(0xa02797fcu, 0xc4aeu, 0x418cu, 0xaf95e637c7ead2a1uL)

val CLSID_WICPngGamaMetadataReader: CValue<GUID> get() = guidOf(0x3692ca39u, 0xe082u, 0x4350u, 0x9e1f3704cb083cd5uL)

val CLSID_WICPngGamaMetadataWriter: CValue<GUID> get() = guidOf(0xff036d13u, 0x5d4bu, 0x46ddu, 0xb10f106693d9fe4fuL)

val CLSID_WICPngBkgdMetadataReader: CValue<GUID> get() = guidOf(0xce7a4a6u, 0x3e8u, 0x4a60u, 0x9d15282ef32ee7dauL)

val CLSID_WICPngBkgdMetadataWriter: CValue<GUID> get() = guidOf(0x68e3f2fdu, 0x31aeu, 0x4441u, 0xbb6afd7047525f90uL)

val CLSID_WICPngItxtMetadataReader: CValue<GUID> get() = guidOf(0xaabfb2fau, 0x3e1eu, 0x4a8fu, 0x89775556fb94ea23uL)

val CLSID_WICPngItxtMetadataWriter: CValue<GUID> get() = guidOf(0x31879719u, 0xe751u, 0x4df8u, 0x981d68dff67704eduL)

val CLSID_WICPngChrmMetadataReader: CValue<GUID> get() = guidOf(0xf90b5f36u, 0x367bu, 0x402au, 0x9dd1bc0fd59d8f62uL)

val CLSID_WICPngChrmMetadataWriter: CValue<GUID> get() = guidOf(0xe23ce3ebu, 0x5608u, 0x4e83u, 0xbcef27b1987e51d7uL)

val CLSID_WICPngHistMetadataReader: CValue<GUID> get() = guidOf(0x877a0bb7u, 0xa313u, 0x4491u, 0x87b52e6d0594f520uL)

val CLSID_WICPngHistMetadataWriter: CValue<GUID> get() = guidOf(0x8a03e749u, 0x672eu, 0x446eu, 0xbf1f2c11d233b6ffuL)

val CLSID_WICPngIccpMetadataReader: CValue<GUID> get() = guidOf(0xf5d3e63bu, 0xcb0fu, 0x4628u, 0xa4786d8244be36b1uL)

val CLSID_WICPngIccpMetadataWriter: CValue<GUID> get() = guidOf(0x16671e5fu, 0xce6u, 0x4cc4u, 0x9768e89fe5018adeuL)

val CLSID_WICPngSrgbMetadataReader: CValue<GUID> get() = guidOf(0xfb40360cu, 0x547eu, 0x4956u, 0xa3b9d4418859ba66uL)

val CLSID_WICPngSrgbMetadataWriter: CValue<GUID> get() = guidOf(0xa6ee35c6u, 0x87ecu, 0x47dfu, 0x9f221d5aad840c82uL)

val CLSID_WICPngTimeMetadataReader: CValue<GUID> get() = guidOf(0xd94edf02u, 0xefe5u, 0x4f0du, 0x85c8f5a68b3000b1uL)

val CLSID_WICPngTimeMetadataWriter: CValue<GUID> get() = guidOf(0x1ab78400u, 0xb5a3u, 0x4d91u, 0x8ace33fcd1499be6uL)

val CLSID_WICDdsMetadataReader: CValue<GUID> get() = guidOf(0x276c88cau, 0x7533u, 0x4a86u, 0xb67666b36080d484uL)

val CLSID_WICDdsMetadataWriter: CValue<GUID> get() = guidOf(0xfd688bbdu, 0x31edu, 0x4db7u, 0xa723934927d38367uL)

val CLSID_WICHeifMetadataReader: CValue<GUID> get() = guidOf(0xacddfc3fu, 0x85ecu, 0x41bcu, 0xbdef1bc262e4db05uL)

val CLSID_WICHeifMetadataWriter: CValue<GUID> get() = guidOf(0x3ae45e79u, 0x40bcu, 0x4401u, 0xace5dd3cb16e6afeuL)

val CLSID_WICHeifHDRMetadataReader: CValue<GUID> get() = guidOf(0x2438de3du, 0x94d9u, 0x4be8u, 0x84a84de95a575e75uL)

val CLSID_WICHeifHDRMetadataWriter: CValue<GUID> get() = guidOf(0xb83135a2u, 0x8e7eu, 0x485eu, 0xa533f93621dd93c8uL)

val CLSID_WICWebpAnimMetadataReader: CValue<GUID> get() = guidOf(0x76f9911u, 0xa348u, 0x465cu, 0xa807a252f3f2d3deuL)

val CLSID_WICWebpAnmfMetadataReader: CValue<GUID> get() = guidOf(0x85a10b03u, 0xc9f6u, 0x439fu, 0xbe5ec0fbef67807cuL)

val CLSID_WICJpegXLAnimMetadataReader: CValue<GUID> get() = guidOf(0xbf8b6eb0u, 0x37e2u, 0x4ed8u, 0x8289be9ae31d9f03uL)

val CLSID_WICJpegXLAnimMetadataWriter: CValue<GUID> get() = guidOf(0x39d01345u, 0x432bu, 0x44e6u, 0xafd6f606d20a5571uL)

val CLSID_WICJpegXLAnimFrameMetadataReader: CValue<GUID> get() = guidOf(0x9cdf50a8u, 0x8770u, 0x4fe6u, 0xaef2d06e2c01744fuL)

val CLSID_WICJpegXLAnimFrameMetadataWriter: CValue<GUID> get() = guidOf(0xd1ce58a8u, 0x6e0u, 0x4b6fu, 0x8fc1577560bd5ad9uL)

val CLSID_WICGainMapMetadataReader: CValue<GUID> get() = guidOf(0x3ac32dafu, 0x27b9u, 0x4af5u, 0xb0abd1189dcf34b3uL)

val CLSID_WICGainMapMetadataWriter: CValue<GUID> get() = guidOf(0x6f845268u, 0xa92eu, 0x4a02u, 0xb002a67c362800b2uL)

fun WICConvertBitmapSource(dstFormat: CPointer<*>?, pISrc: CPointer<*>?, ppIDst: CPointer<*>?): Int = proc(procs, 0, "WindowsCodecs.dll", "WICConvertBitmapSource").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(dstFormat), address(pISrc), address(ppIDst))

fun WICConvertBitmapSource(dstFormat: CValuesRef<*>?, pISrc: CValuesRef<*>?, ppIDst: CValuesRef<*>?): Int = memScoped { WICConvertBitmapSource(dstFormat?.getPointer(this), pISrc?.getPointer(this), ppIDst?.getPointer(this)) }

fun WICCreateBitmapFromSection(width: UInt, height: UInt, pixelFormat: CPointer<*>?, hSection: CPointer<*>?, stride: UInt, offset: UInt, ppIBitmap: CPointer<*>?): Int = proc(procs, 1, "WindowsCodecs.dll", "WICCreateBitmapFromSection").toCPointer<CFunction<(Int, Int, Long, Long, Int, Int, Long) -> Int>>()!!(width.toInt(), height.toInt(), address(pixelFormat), address(hSection), stride.toInt(), offset.toInt(), address(ppIBitmap))

fun WICCreateBitmapFromSection(width: UInt, height: UInt, pixelFormat: CValuesRef<*>?, hSection: CValuesRef<*>?, stride: UInt, offset: UInt, ppIBitmap: CValuesRef<*>?): Int = memScoped { WICCreateBitmapFromSection(width, height, pixelFormat?.getPointer(this), hSection?.getPointer(this), stride, offset, ppIBitmap?.getPointer(this)) }

fun WICCreateBitmapFromSectionEx(width: UInt, height: UInt, pixelFormat: CPointer<*>?, hSection: CPointer<*>?, stride: UInt, offset: UInt, desiredAccessLevel: Int, ppIBitmap: CPointer<*>?): Int = proc(procs, 2, "WindowsCodecs.dll", "WICCreateBitmapFromSectionEx").toCPointer<CFunction<(Int, Int, Long, Long, Int, Int, Int, Long) -> Int>>()!!(width.toInt(), height.toInt(), address(pixelFormat), address(hSection), stride.toInt(), offset.toInt(), desiredAccessLevel, address(ppIBitmap))

fun WICCreateBitmapFromSectionEx(width: UInt, height: UInt, pixelFormat: CValuesRef<*>?, hSection: CValuesRef<*>?, stride: UInt, offset: UInt, desiredAccessLevel: Int, ppIBitmap: CValuesRef<*>?): Int = memScoped { WICCreateBitmapFromSectionEx(width, height, pixelFormat?.getPointer(this), hSection?.getPointer(this), stride, offset, desiredAccessLevel, ppIBitmap?.getPointer(this)) }

fun WICMapGuidToShortName(guid: CPointer<*>?, cchName: UInt, wzName: CPointer<*>?, pcchActual: CPointer<*>?): Int = proc(procs, 3, "WindowsCodecs.dll", "WICMapGuidToShortName").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(guid), cchName.toInt(), address(wzName), address(pcchActual))

fun WICMapGuidToShortName(guid: CValuesRef<*>?, cchName: UInt, wzName: CValuesRef<*>?, pcchActual: CValuesRef<*>?): Int = memScoped { WICMapGuidToShortName(guid?.getPointer(this), cchName, wzName?.getPointer(this), pcchActual?.getPointer(this)) }

fun WICMapShortNameToGuid(wzName: CPointer<*>?, pguid: CPointer<*>?): Int = proc(procs, 4, "WindowsCodecs.dll", "WICMapShortNameToGuid").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(wzName), address(pguid))

fun WICMapShortNameToGuid(wzName: CValuesRef<*>?, pguid: CValuesRef<*>?): Int = memScoped { WICMapShortNameToGuid(wzName?.getPointer(this), pguid?.getPointer(this)) }

fun WICMapSchemaToName(guidMetadataFormat: CPointer<*>?, pwzSchema: CPointer<*>?, cchName: UInt, wzName: CPointer<*>?, pcchActual: CPointer<*>?): Int = proc(procs, 5, "WindowsCodecs.dll", "WICMapSchemaToName").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(guidMetadataFormat), address(pwzSchema), cchName.toInt(), address(wzName), address(pcchActual))

fun WICMapSchemaToName(guidMetadataFormat: CValuesRef<*>?, pwzSchema: CValuesRef<*>?, cchName: UInt, wzName: CValuesRef<*>?, pcchActual: CValuesRef<*>?): Int = memScoped { WICMapSchemaToName(guidMetadataFormat?.getPointer(this), pwzSchema?.getPointer(this), cchName, wzName?.getPointer(this), pcchActual?.getPointer(this)) }

fun WICMatchMetadataContent(guidContainerFormat: CPointer<*>?, pguidVendor: CPointer<*>?, pIStream: CPointer<*>?, pguidMetadataFormat: CPointer<*>?): Int = proc(procs, 6, "WindowsCodecs.dll", "WICMatchMetadataContent").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(guidContainerFormat), address(pguidVendor), address(pIStream), address(pguidMetadataFormat))

fun WICMatchMetadataContent(guidContainerFormat: CValuesRef<*>?, pguidVendor: CValuesRef<*>?, pIStream: CValuesRef<*>?, pguidMetadataFormat: CValuesRef<*>?): Int = memScoped { WICMatchMetadataContent(guidContainerFormat?.getPointer(this), pguidVendor?.getPointer(this), pIStream?.getPointer(this), pguidMetadataFormat?.getPointer(this)) }

fun WICSerializeMetadataContent(guidContainerFormat: CPointer<*>?, pIWriter: CPointer<*>?, dwPersistOptions: UInt, pIStream: CPointer<*>?): Int = proc(procs, 7, "WindowsCodecs.dll", "WICSerializeMetadataContent").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(guidContainerFormat), address(pIWriter), dwPersistOptions.toInt(), address(pIStream))

fun WICSerializeMetadataContent(guidContainerFormat: CValuesRef<*>?, pIWriter: CValuesRef<*>?, dwPersistOptions: UInt, pIStream: CValuesRef<*>?): Int = memScoped { WICSerializeMetadataContent(guidContainerFormat?.getPointer(this), pIWriter?.getPointer(this), dwPersistOptions, pIStream?.getPointer(this)) }

fun WICGetMetadataContentSize(guidContainerFormat: CPointer<*>?, pIWriter: CPointer<*>?, pcbSize: CPointer<*>?): Int = proc(procs, 8, "WindowsCodecs.dll", "WICGetMetadataContentSize").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(guidContainerFormat), address(pIWriter), address(pcbSize))

fun WICGetMetadataContentSize(guidContainerFormat: CValuesRef<*>?, pIWriter: CValuesRef<*>?, pcbSize: CValuesRef<*>?): Int = memScoped { WICGetMetadataContentSize(guidContainerFormat?.getPointer(this), pIWriter?.getPointer(this), pcbSize?.getPointer(this)) }

private fun abiIWICBitmap_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIWICBitmap_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmap_10(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

open class IWICBitmap(ptr: COpaquePointer) : IWICBitmapSource(ptr) {
    fun Lock(prcLock: CPointer<*>?, flags: UInt, ppILock: CPointer<*>?): Int = checkHresult(abiIWICBitmap_8(ptr, prcLock, flags, ppILock))
    fun Lock(prcLock: CValuesRef<*>?, flags: UInt, ppILock: CValuesRef<*>?): Int = memScoped { Lock(prcLock?.getPointer(this), flags, ppILock?.getPointer(this)) }
    fun SetPalette(pIPalette: CPointer<*>?): Int = checkHresult(abiIWICBitmap_9(ptr, pIPalette))
    fun SetPalette(pIPalette: CValuesRef<*>?): Int = memScoped { SetPalette(pIPalette?.getPointer(this)) }
    fun SetResolution(dpiX: Double, dpiY: Double): Int = checkHresult(abiIWICBitmap_10(ptr, dpiX, dpiY))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x121u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)
    }
}

interface IWICBitmapImpl : IWICBitmapSourceImpl {
    fun Lock(prcLock: COpaquePointer?, flags: UInt, ppILock: COpaquePointer?): Int
    fun SetPalette(pIPalette: COpaquePointer?): Int
    fun SetResolution(dpiX: Double, dpiY: Double): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x121u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x121u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL), guidOf(0x120u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapImpl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapImpl).GetPixelFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapImpl).GetResolution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapImpl).CopyPalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWICBitmapImpl).CopyPixels(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapImpl).Lock(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapImpl).SetPalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double -> implemented(self) { (it as IWICBitmapImpl).SetResolution(a0, a1) } },
            ))
        }
    }
}

private fun abiIWICBitmapClipper_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWICBitmapClipper(ptr: COpaquePointer) : IWICBitmapSource(ptr) {
    fun Initialize(pISource: CPointer<*>?, prc: CPointer<*>?): Int = checkHresult(abiIWICBitmapClipper_8(ptr, pISource, prc))
    fun Initialize(pISource: CValuesRef<*>?, prc: CValuesRef<*>?): Int = memScoped { Initialize(pISource?.getPointer(this), prc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4fbcf03u, 0x223du, 0x4e81u, 0x9333d635556dd1b5uL)
    }
}

interface IWICBitmapClipperImpl : IWICBitmapSourceImpl {
    fun Initialize(pISource: COpaquePointer?, prc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4fbcf03u, 0x223du, 0x4e81u, 0x9333d635556dd1b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe4fbcf03u, 0x223du, 0x4e81u, 0x9333d635556dd1b5uL), guidOf(0x120u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapClipperImpl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapClipperImpl).GetPixelFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapClipperImpl).GetResolution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapClipperImpl).CopyPalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWICBitmapClipperImpl).CopyPixels(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapClipperImpl).Initialize(a0, a1) } },
            ))
        }
    }
}

private fun abiIWICBitmapCodecInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapCodecInfo_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICBitmapCodecInfo_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICBitmapCodecInfo_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICBitmapCodecInfo_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICBitmapCodecInfo_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICBitmapCodecInfo_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICBitmapCodecInfo_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapCodecInfo_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapCodecInfo_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapCodecInfo_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapCodecInfo_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWICBitmapCodecInfo(ptr: COpaquePointer) : IWICComponentInfo(ptr) {
    fun GetContainerFormat(pguidContainerFormat: CPointer<*>?): Int = checkHresult(abiIWICBitmapCodecInfo_11(ptr, pguidContainerFormat))
    fun GetContainerFormat(pguidContainerFormat: CValuesRef<*>?): Int = memScoped { GetContainerFormat(pguidContainerFormat?.getPointer(this)) }
    fun GetPixelFormats(cFormats: UInt, pguidPixelFormats: CPointer<*>?, pcActual: CPointer<*>?): Int = checkHresult(abiIWICBitmapCodecInfo_12(ptr, cFormats, pguidPixelFormats, pcActual))
    fun GetPixelFormats(cFormats: UInt, pguidPixelFormats: CValuesRef<*>?, pcActual: CValuesRef<*>?): Int = memScoped { GetPixelFormats(cFormats, pguidPixelFormats?.getPointer(this), pcActual?.getPointer(this)) }
    fun GetColorManagementVersion(cchColorManagementVersion: UInt, wzColorManagementVersion: CPointer<*>?, pcchActual: CPointer<*>?): Int = checkHresult(abiIWICBitmapCodecInfo_13(ptr, cchColorManagementVersion, wzColorManagementVersion, pcchActual))
    fun GetColorManagementVersion(cchColorManagementVersion: UInt, wzColorManagementVersion: CValuesRef<*>?, pcchActual: CValuesRef<*>?): Int = memScoped { GetColorManagementVersion(cchColorManagementVersion, wzColorManagementVersion?.getPointer(this), pcchActual?.getPointer(this)) }
    fun GetDeviceManufacturer(cchDeviceManufacturer: UInt, wzDeviceManufacturer: CPointer<*>?, pcchActual: CPointer<*>?): Int = checkHresult(abiIWICBitmapCodecInfo_14(ptr, cchDeviceManufacturer, wzDeviceManufacturer, pcchActual))
    fun GetDeviceManufacturer(cchDeviceManufacturer: UInt, wzDeviceManufacturer: CValuesRef<*>?, pcchActual: CValuesRef<*>?): Int = memScoped { GetDeviceManufacturer(cchDeviceManufacturer, wzDeviceManufacturer?.getPointer(this), pcchActual?.getPointer(this)) }
    fun GetDeviceModels(cchDeviceModels: UInt, wzDeviceModels: CPointer<*>?, pcchActual: CPointer<*>?): Int = checkHresult(abiIWICBitmapCodecInfo_15(ptr, cchDeviceModels, wzDeviceModels, pcchActual))
    fun GetDeviceModels(cchDeviceModels: UInt, wzDeviceModels: CValuesRef<*>?, pcchActual: CValuesRef<*>?): Int = memScoped { GetDeviceModels(cchDeviceModels, wzDeviceModels?.getPointer(this), pcchActual?.getPointer(this)) }
    fun GetMimeTypes(cchMimeTypes: UInt, wzMimeTypes: CPointer<*>?, pcchActual: CPointer<*>?): Int = checkHresult(abiIWICBitmapCodecInfo_16(ptr, cchMimeTypes, wzMimeTypes, pcchActual))
    fun GetMimeTypes(cchMimeTypes: UInt, wzMimeTypes: CValuesRef<*>?, pcchActual: CValuesRef<*>?): Int = memScoped { GetMimeTypes(cchMimeTypes, wzMimeTypes?.getPointer(this), pcchActual?.getPointer(this)) }
    fun GetFileExtensions(cchFileExtensions: UInt, wzFileExtensions: CPointer<*>?, pcchActual: CPointer<*>?): Int = checkHresult(abiIWICBitmapCodecInfo_17(ptr, cchFileExtensions, wzFileExtensions, pcchActual))
    fun GetFileExtensions(cchFileExtensions: UInt, wzFileExtensions: CValuesRef<*>?, pcchActual: CValuesRef<*>?): Int = memScoped { GetFileExtensions(cchFileExtensions, wzFileExtensions?.getPointer(this), pcchActual?.getPointer(this)) }
    fun DoesSupportAnimation(pfSupportAnimation: CPointer<*>?): Int = checkHresult(abiIWICBitmapCodecInfo_18(ptr, pfSupportAnimation))
    fun DoesSupportAnimation(pfSupportAnimation: CValuesRef<*>?): Int = memScoped { DoesSupportAnimation(pfSupportAnimation?.getPointer(this)) }
    fun DoesSupportChromakey(pfSupportChromakey: CPointer<*>?): Int = checkHresult(abiIWICBitmapCodecInfo_19(ptr, pfSupportChromakey))
    fun DoesSupportChromakey(pfSupportChromakey: CValuesRef<*>?): Int = memScoped { DoesSupportChromakey(pfSupportChromakey?.getPointer(this)) }
    fun DoesSupportLossless(pfSupportLossless: CPointer<*>?): Int = checkHresult(abiIWICBitmapCodecInfo_20(ptr, pfSupportLossless))
    fun DoesSupportLossless(pfSupportLossless: CValuesRef<*>?): Int = memScoped { DoesSupportLossless(pfSupportLossless?.getPointer(this)) }
    fun DoesSupportMultiframe(pfSupportMultiframe: CPointer<*>?): Int = checkHresult(abiIWICBitmapCodecInfo_21(ptr, pfSupportMultiframe))
    fun DoesSupportMultiframe(pfSupportMultiframe: CValuesRef<*>?): Int = memScoped { DoesSupportMultiframe(pfSupportMultiframe?.getPointer(this)) }
    fun MatchesMimeType(wzMimeType: CPointer<*>?, pfMatches: CPointer<*>?): Int = checkHresult(abiIWICBitmapCodecInfo_22(ptr, wzMimeType, pfMatches))
    fun MatchesMimeType(wzMimeType: CValuesRef<*>?, pfMatches: CValuesRef<*>?): Int = memScoped { MatchesMimeType(wzMimeType?.getPointer(this), pfMatches?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe87a44c4u, 0xb76eu, 0x4c47u, 0x8b09298eb12a2714uL)
    }
}

interface IWICBitmapCodecInfoImpl : IWICComponentInfoImpl {
    fun GetContainerFormat(pguidContainerFormat: COpaquePointer?): Int
    fun GetPixelFormats(cFormats: UInt, pguidPixelFormats: COpaquePointer?, pcActual: COpaquePointer?): Int
    fun GetColorManagementVersion(cchColorManagementVersion: UInt, wzColorManagementVersion: COpaquePointer?, pcchActual: COpaquePointer?): Int
    fun GetDeviceManufacturer(cchDeviceManufacturer: UInt, wzDeviceManufacturer: COpaquePointer?, pcchActual: COpaquePointer?): Int
    fun GetDeviceModels(cchDeviceModels: UInt, wzDeviceModels: COpaquePointer?, pcchActual: COpaquePointer?): Int
    fun GetMimeTypes(cchMimeTypes: UInt, wzMimeTypes: COpaquePointer?, pcchActual: COpaquePointer?): Int
    fun GetFileExtensions(cchFileExtensions: UInt, wzFileExtensions: COpaquePointer?, pcchActual: COpaquePointer?): Int
    fun DoesSupportAnimation(pfSupportAnimation: COpaquePointer?): Int
    fun DoesSupportChromakey(pfSupportChromakey: COpaquePointer?): Int
    fun DoesSupportLossless(pfSupportLossless: COpaquePointer?): Int
    fun DoesSupportMultiframe(pfSupportMultiframe: COpaquePointer?): Int
    fun MatchesMimeType(wzMimeType: COpaquePointer?, pfMatches: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe87a44c4u, 0xb76eu, 0x4c47u, 0x8b09298eb12a2714uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe87a44c4u, 0xb76eu, 0x4c47u, 0x8b09298eb12a2714uL), guidOf(0x23bc3f0au, 0x698bu, 0x4357u, 0x886bf24d50671334uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).GetComponentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).GetCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).GetSigningStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).GetAuthor(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).GetVendorGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).GetVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).GetSpecVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).GetFriendlyName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).GetContainerFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).GetPixelFormats(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).GetColorManagementVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).GetDeviceManufacturer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).GetDeviceModels(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).GetMimeTypes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).GetFileExtensions(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).DoesSupportAnimation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).DoesSupportChromakey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).DoesSupportLossless(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).DoesSupportMultiframe(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapCodecInfoImpl).MatchesMimeType(a0, a1) } },
            ))
        }
    }
}

private fun abiIWICBitmapCodecProgressNotification_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

open class IWICBitmapCodecProgressNotification(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterProgressNotification(pfnProgressNotification: CPointer<*>?, pvData: CPointer<*>?, dwProgressFlags: UInt): Int = checkHresult(abiIWICBitmapCodecProgressNotification_3(ptr, pfnProgressNotification, pvData, dwProgressFlags))
    fun RegisterProgressNotification(pfnProgressNotification: CValuesRef<*>?, pvData: CValuesRef<*>?, dwProgressFlags: UInt): Int = memScoped { RegisterProgressNotification(pfnProgressNotification?.getPointer(this), pvData?.getPointer(this), dwProgressFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64c1024eu, 0xc3cfu, 0x4462u, 0x807888c2b11c46d9uL)
    }
}

interface IWICBitmapCodecProgressNotificationImpl {
    fun RegisterProgressNotification(pfnProgressNotification: COpaquePointer?, pvData: COpaquePointer?, dwProgressFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64c1024eu, 0xc3cfu, 0x4462u, 0x807888c2b11c46d9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x64c1024eu, 0xc3cfu, 0x4462u, 0x807888c2b11c46d9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IWICBitmapCodecProgressNotificationImpl).RegisterProgressNotification(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWICBitmapDecoder_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICBitmapDecoder_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIWICBitmapDecoder_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapDecoder_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapDecoder_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapDecoder_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapDecoder_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapDecoder_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICBitmapDecoder_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapDecoder_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapDecoder_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWICBitmapDecoder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryCapability(pIStream: CPointer<*>?, pdwCapability: CPointer<*>?): Int = checkHresult(abiIWICBitmapDecoder_3(ptr, pIStream, pdwCapability))
    fun QueryCapability(pIStream: CValuesRef<*>?, pdwCapability: CValuesRef<*>?): Int = memScoped { QueryCapability(pIStream?.getPointer(this), pdwCapability?.getPointer(this)) }
    fun Initialize(pIStream: CPointer<*>?, cacheOptions: Int): Int = checkHresult(abiIWICBitmapDecoder_4(ptr, pIStream, cacheOptions))
    fun Initialize(pIStream: CValuesRef<*>?, cacheOptions: Int): Int = memScoped { Initialize(pIStream?.getPointer(this), cacheOptions) }
    fun GetContainerFormat(pguidContainerFormat: CPointer<*>?): Int = checkHresult(abiIWICBitmapDecoder_5(ptr, pguidContainerFormat))
    fun GetContainerFormat(pguidContainerFormat: CValuesRef<*>?): Int = memScoped { GetContainerFormat(pguidContainerFormat?.getPointer(this)) }
    fun GetDecoderInfo(ppIDecoderInfo: CPointer<*>?): Int = checkHresult(abiIWICBitmapDecoder_6(ptr, ppIDecoderInfo))
    fun GetDecoderInfo(ppIDecoderInfo: CValuesRef<*>?): Int = memScoped { GetDecoderInfo(ppIDecoderInfo?.getPointer(this)) }
    fun CopyPalette(pIPalette: CPointer<*>?): Int = checkHresult(abiIWICBitmapDecoder_7(ptr, pIPalette))
    fun CopyPalette(pIPalette: CValuesRef<*>?): Int = memScoped { CopyPalette(pIPalette?.getPointer(this)) }
    fun GetMetadataQueryReader(ppIMetadataQueryReader: CPointer<*>?): Int = checkHresult(abiIWICBitmapDecoder_8(ptr, ppIMetadataQueryReader))
    fun GetMetadataQueryReader(ppIMetadataQueryReader: CValuesRef<*>?): Int = memScoped { GetMetadataQueryReader(ppIMetadataQueryReader?.getPointer(this)) }
    fun GetPreview(ppIBitmapSource: CPointer<*>?): Int = checkHresult(abiIWICBitmapDecoder_9(ptr, ppIBitmapSource))
    fun GetPreview(ppIBitmapSource: CValuesRef<*>?): Int = memScoped { GetPreview(ppIBitmapSource?.getPointer(this)) }
    fun GetColorContexts(cCount: UInt, ppIColorContexts: CPointer<*>?, pcActualCount: CPointer<*>?): Int = checkHresult(abiIWICBitmapDecoder_10(ptr, cCount, ppIColorContexts, pcActualCount))
    fun GetColorContexts(cCount: UInt, ppIColorContexts: CValuesRef<*>?, pcActualCount: CValuesRef<*>?): Int = memScoped { GetColorContexts(cCount, ppIColorContexts?.getPointer(this), pcActualCount?.getPointer(this)) }
    fun GetThumbnail(ppIThumbnail: CPointer<*>?): Int = checkHresult(abiIWICBitmapDecoder_11(ptr, ppIThumbnail))
    fun GetThumbnail(ppIThumbnail: CValuesRef<*>?): Int = memScoped { GetThumbnail(ppIThumbnail?.getPointer(this)) }
    fun GetFrameCount(pCount: CPointer<*>?): Int = checkHresult(abiIWICBitmapDecoder_12(ptr, pCount))
    fun GetFrameCount(pCount: CValuesRef<*>?): Int = memScoped { GetFrameCount(pCount?.getPointer(this)) }
    fun GetFrame(index: UInt, ppIBitmapFrame: CPointer<*>?): Int = checkHresult(abiIWICBitmapDecoder_13(ptr, index, ppIBitmapFrame))
    fun GetFrame(index: UInt, ppIBitmapFrame: CValuesRef<*>?): Int = memScoped { GetFrame(index, ppIBitmapFrame?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9edde9e7u, 0x8deeu, 0x47eau, 0x99dfe6faf2ed44bfuL)
    }
}

interface IWICBitmapDecoderImpl {
    fun QueryCapability(pIStream: COpaquePointer?, pdwCapability: COpaquePointer?): Int
    fun Initialize(pIStream: COpaquePointer?, cacheOptions: Int): Int
    fun GetContainerFormat(pguidContainerFormat: COpaquePointer?): Int
    fun GetDecoderInfo(ppIDecoderInfo: COpaquePointer?): Int
    fun CopyPalette(pIPalette: COpaquePointer?): Int
    fun GetMetadataQueryReader(ppIMetadataQueryReader: COpaquePointer?): Int
    fun GetPreview(ppIBitmapSource: COpaquePointer?): Int
    fun GetColorContexts(cCount: UInt, ppIColorContexts: COpaquePointer?, pcActualCount: COpaquePointer?): Int
    fun GetThumbnail(ppIThumbnail: COpaquePointer?): Int
    fun GetFrameCount(pCount: COpaquePointer?): Int
    fun GetFrame(index: UInt, ppIBitmapFrame: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9edde9e7u, 0x8deeu, 0x47eau, 0x99dfe6faf2ed44bfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9edde9e7u, 0x8deeu, 0x47eau, 0x99dfe6faf2ed44bfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderImpl).QueryCapability(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWICBitmapDecoderImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderImpl).GetContainerFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderImpl).GetDecoderInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderImpl).CopyPalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderImpl).GetMetadataQueryReader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderImpl).GetPreview(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderImpl).GetColorContexts(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderImpl).GetThumbnail(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderImpl).GetFrameCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderImpl).GetFrame(a0, a1) } },
            ))
        }
    }
}

private fun abiIWICBitmapDecoderInfo_23(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIWICBitmapDecoderInfo_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICBitmapDecoderInfo_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICBitmapDecoderInfo(ptr: COpaquePointer) : IWICBitmapCodecInfo(ptr) {
    fun GetPatterns(cbSizePatterns: UInt, pPatterns: CPointer<*>?, pcPatterns: CPointer<*>?, pcbPatternsActual: CPointer<*>?): Int = checkHresult(abiIWICBitmapDecoderInfo_23(ptr, cbSizePatterns, pPatterns, pcPatterns, pcbPatternsActual))
    fun GetPatterns(cbSizePatterns: UInt, pPatterns: CValuesRef<*>?, pcPatterns: CValuesRef<*>?, pcbPatternsActual: CValuesRef<*>?): Int = memScoped { GetPatterns(cbSizePatterns, pPatterns?.getPointer(this), pcPatterns?.getPointer(this), pcbPatternsActual?.getPointer(this)) }
    fun MatchesPattern(pIStream: CPointer<*>?, pfMatches: CPointer<*>?): Int = checkHresult(abiIWICBitmapDecoderInfo_24(ptr, pIStream, pfMatches))
    fun MatchesPattern(pIStream: CValuesRef<*>?, pfMatches: CValuesRef<*>?): Int = memScoped { MatchesPattern(pIStream?.getPointer(this), pfMatches?.getPointer(this)) }
    fun CreateInstance(ppIBitmapDecoder: CPointer<*>?): Int = checkHresult(abiIWICBitmapDecoderInfo_25(ptr, ppIBitmapDecoder))
    fun CreateInstance(ppIBitmapDecoder: CValuesRef<*>?): Int = memScoped { CreateInstance(ppIBitmapDecoder?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8cd007fu, 0xd08fu, 0x4191u, 0x9bfc236ea7f0e4b5uL)
    }
}

interface IWICBitmapDecoderInfoImpl : IWICBitmapCodecInfoImpl {
    fun GetPatterns(cbSizePatterns: UInt, pPatterns: COpaquePointer?, pcPatterns: COpaquePointer?, pcbPatternsActual: COpaquePointer?): Int
    fun MatchesPattern(pIStream: COpaquePointer?, pfMatches: COpaquePointer?): Int
    fun CreateInstance(ppIBitmapDecoder: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8cd007fu, 0xd08fu, 0x4191u, 0x9bfc236ea7f0e4b5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd8cd007fu, 0xd08fu, 0x4191u, 0x9bfc236ea7f0e4b5uL), guidOf(0xe87a44c4u, 0xb76eu, 0x4c47u, 0x8b09298eb12a2714uL), guidOf(0x23bc3f0au, 0x698bu, 0x4357u, 0x886bf24d50671334uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).GetComponentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).GetCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).GetSigningStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).GetAuthor(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).GetVendorGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).GetVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).GetSpecVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).GetFriendlyName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).GetContainerFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).GetPixelFormats(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).GetColorManagementVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).GetDeviceManufacturer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).GetDeviceModels(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).GetMimeTypes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).GetFileExtensions(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).DoesSupportAnimation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).DoesSupportChromakey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).DoesSupportLossless(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).DoesSupportMultiframe(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).MatchesMimeType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).GetPatterns(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).MatchesPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapDecoderInfoImpl).CreateInstance(a0) } },
            ))
        }
    }
}

private fun abiIWICBitmapEncoder_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIWICBitmapEncoder_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapEncoder_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapEncoder_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWICBitmapEncoder_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapEncoder_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapEncoder_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapEncoder_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICBitmapEncoder_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWICBitmapEncoder_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICBitmapEncoder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pIStream: CPointer<*>?, cacheOption: Int): Int = checkHresult(abiIWICBitmapEncoder_3(ptr, pIStream, cacheOption))
    fun Initialize(pIStream: CValuesRef<*>?, cacheOption: Int): Int = memScoped { Initialize(pIStream?.getPointer(this), cacheOption) }
    fun GetContainerFormat(pguidContainerFormat: CPointer<*>?): Int = checkHresult(abiIWICBitmapEncoder_4(ptr, pguidContainerFormat))
    fun GetContainerFormat(pguidContainerFormat: CValuesRef<*>?): Int = memScoped { GetContainerFormat(pguidContainerFormat?.getPointer(this)) }
    fun GetEncoderInfo(ppIEncoderInfo: CPointer<*>?): Int = checkHresult(abiIWICBitmapEncoder_5(ptr, ppIEncoderInfo))
    fun GetEncoderInfo(ppIEncoderInfo: CValuesRef<*>?): Int = memScoped { GetEncoderInfo(ppIEncoderInfo?.getPointer(this)) }
    fun SetColorContexts(cCount: UInt, ppIColorContext: CPointer<*>?): Int = checkHresult(abiIWICBitmapEncoder_6(ptr, cCount, ppIColorContext))
    fun SetColorContexts(cCount: UInt, ppIColorContext: CValuesRef<*>?): Int = memScoped { SetColorContexts(cCount, ppIColorContext?.getPointer(this)) }
    fun SetPalette(pIPalette: CPointer<*>?): Int = checkHresult(abiIWICBitmapEncoder_7(ptr, pIPalette))
    fun SetPalette(pIPalette: CValuesRef<*>?): Int = memScoped { SetPalette(pIPalette?.getPointer(this)) }
    fun SetThumbnail(pIThumbnail: CPointer<*>?): Int = checkHresult(abiIWICBitmapEncoder_8(ptr, pIThumbnail))
    fun SetThumbnail(pIThumbnail: CValuesRef<*>?): Int = memScoped { SetThumbnail(pIThumbnail?.getPointer(this)) }
    fun SetPreview(pIPreview: CPointer<*>?): Int = checkHresult(abiIWICBitmapEncoder_9(ptr, pIPreview))
    fun SetPreview(pIPreview: CValuesRef<*>?): Int = memScoped { SetPreview(pIPreview?.getPointer(this)) }
    fun CreateNewFrame(ppIFrameEncode: CPointer<*>?, ppIEncoderOptions: CPointer<*>?): Int = checkHresult(abiIWICBitmapEncoder_10(ptr, ppIFrameEncode, ppIEncoderOptions))
    fun CreateNewFrame(ppIFrameEncode: CValuesRef<*>?, ppIEncoderOptions: CValuesRef<*>?): Int = memScoped { CreateNewFrame(ppIFrameEncode?.getPointer(this), ppIEncoderOptions?.getPointer(this)) }
    fun Commit(): Int = checkHresult(abiIWICBitmapEncoder_11(ptr))
    fun GetMetadataQueryWriter(ppIMetadataQueryWriter: CPointer<*>?): Int = checkHresult(abiIWICBitmapEncoder_12(ptr, ppIMetadataQueryWriter))
    fun GetMetadataQueryWriter(ppIMetadataQueryWriter: CValuesRef<*>?): Int = memScoped { GetMetadataQueryWriter(ppIMetadataQueryWriter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x103u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)
    }
}

interface IWICBitmapEncoderImpl {
    fun Initialize(pIStream: COpaquePointer?, cacheOption: Int): Int
    fun GetContainerFormat(pguidContainerFormat: COpaquePointer?): Int
    fun GetEncoderInfo(ppIEncoderInfo: COpaquePointer?): Int
    fun SetColorContexts(cCount: UInt, ppIColorContext: COpaquePointer?): Int
    fun SetPalette(pIPalette: COpaquePointer?): Int
    fun SetThumbnail(pIThumbnail: COpaquePointer?): Int
    fun SetPreview(pIPreview: COpaquePointer?): Int
    fun CreateNewFrame(ppIFrameEncode: COpaquePointer?, ppIEncoderOptions: COpaquePointer?): Int
    fun Commit(): Int
    fun GetMetadataQueryWriter(ppIMetadataQueryWriter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x103u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x103u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWICBitmapEncoderImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderImpl).GetContainerFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderImpl).GetEncoderInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderImpl).SetColorContexts(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderImpl).SetPalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderImpl).SetThumbnail(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderImpl).SetPreview(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderImpl).CreateNewFrame(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderImpl).GetMetadataQueryWriter(a0) } },
            ))
        }
    }
}

private fun abiIWICBitmapEncoderInfo_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICBitmapEncoderInfo(ptr: COpaquePointer) : IWICBitmapCodecInfo(ptr) {
    fun CreateInstance(ppIBitmapEncoder: CPointer<*>?): Int = checkHresult(abiIWICBitmapEncoderInfo_23(ptr, ppIBitmapEncoder))
    fun CreateInstance(ppIBitmapEncoder: CValuesRef<*>?): Int = memScoped { CreateInstance(ppIBitmapEncoder?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94c9b4eeu, 0xa09fu, 0x4f92u, 0x8a1e4a9bce7e76fbuL)
    }
}

interface IWICBitmapEncoderInfoImpl : IWICBitmapCodecInfoImpl {
    fun CreateInstance(ppIBitmapEncoder: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94c9b4eeu, 0xa09fu, 0x4f92u, 0x8a1e4a9bce7e76fbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x94c9b4eeu, 0xa09fu, 0x4f92u, 0x8a1e4a9bce7e76fbuL), guidOf(0xe87a44c4u, 0xb76eu, 0x4c47u, 0x8b09298eb12a2714uL), guidOf(0x23bc3f0au, 0x698bu, 0x4357u, 0x886bf24d50671334uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).GetComponentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).GetCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).GetSigningStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).GetAuthor(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).GetVendorGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).GetVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).GetSpecVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).GetFriendlyName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).GetContainerFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).GetPixelFormats(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).GetColorManagementVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).GetDeviceManufacturer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).GetDeviceModels(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).GetMimeTypes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).GetFileExtensions(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).DoesSupportAnimation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).DoesSupportChromakey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).DoesSupportLossless(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).DoesSupportMultiframe(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).MatchesMimeType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapEncoderInfoImpl).CreateInstance(a0) } },
            ))
        }
    }
}

private fun abiIWICBitmapFlipRotator_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IWICBitmapFlipRotator(ptr: COpaquePointer) : IWICBitmapSource(ptr) {
    fun Initialize(pISource: CPointer<*>?, options: Int): Int = checkHresult(abiIWICBitmapFlipRotator_8(ptr, pISource, options))
    fun Initialize(pISource: CValuesRef<*>?, options: Int): Int = memScoped { Initialize(pISource?.getPointer(this), options) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5009834fu, 0x2d6au, 0x41ceu, 0x9e1b17c5aff7a782uL)
    }
}

interface IWICBitmapFlipRotatorImpl : IWICBitmapSourceImpl {
    fun Initialize(pISource: COpaquePointer?, options: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5009834fu, 0x2d6au, 0x41ceu, 0x9e1b17c5aff7a782uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5009834fu, 0x2d6au, 0x41ceu, 0x9e1b17c5aff7a782uL), guidOf(0x120u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapFlipRotatorImpl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapFlipRotatorImpl).GetPixelFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapFlipRotatorImpl).GetResolution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapFlipRotatorImpl).CopyPalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWICBitmapFlipRotatorImpl).CopyPixels(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWICBitmapFlipRotatorImpl).Initialize(a0, a1) } },
            ))
        }
    }
}

private fun abiIWICBitmapFrameChainReader_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWICBitmapFrameChainReader_4(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

open class IWICBitmapFrameChainReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetChainedFrameCount(chainType: Int, pCount: CPointer<*>?): Int = checkHresult(abiIWICBitmapFrameChainReader_3(ptr, chainType, pCount))
    fun GetChainedFrameCount(chainType: Int, pCount: CValuesRef<*>?): Int = memScoped { GetChainedFrameCount(chainType, pCount?.getPointer(this)) }
    fun GetChainedFrame(chainType: Int, index: UInt, ppIBitmapFrame: CPointer<*>?): Int = checkHresult(abiIWICBitmapFrameChainReader_4(ptr, chainType, index, ppIBitmapFrame))
    fun GetChainedFrame(chainType: Int, index: UInt, ppIBitmapFrame: CValuesRef<*>?): Int = memScoped { GetChainedFrame(chainType, index, ppIBitmapFrame?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc599495u, 0xa120u, 0x4222u, 0x9130a8c29410bd0buL)
    }
}

interface IWICBitmapFrameChainReaderImpl {
    fun GetChainedFrameCount(chainType: Int, pCount: COpaquePointer?): Int
    fun GetChainedFrame(chainType: Int, index: UInt, ppIBitmapFrame: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc599495u, 0xa120u, 0x4222u, 0x9130a8c29410bd0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc599495u, 0xa120u, 0x4222u, 0x9130a8c29410bd0buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameChainReaderImpl).GetChainedFrameCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameChainReaderImpl).GetChainedFrame(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWICBitmapFrameChainWriter_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWICBitmapFrameChainWriter_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IWICBitmapFrameChainWriter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AppendFrameToChain(chainType: Int, ppIFrameEncode: CPointer<*>?, ppIEncoderOptions: CPointer<*>?): Int = checkHresult(abiIWICBitmapFrameChainWriter_3(ptr, chainType, ppIFrameEncode, ppIEncoderOptions))
    fun AppendFrameToChain(chainType: Int, ppIFrameEncode: CValuesRef<*>?, ppIEncoderOptions: CValuesRef<*>?): Int = memScoped { AppendFrameToChain(chainType, ppIFrameEncode?.getPointer(this), ppIEncoderOptions?.getPointer(this)) }
    fun DoesSupportChainType(chainType: Int, pfIsSupported: CPointer<*>?): Int = checkHresult(abiIWICBitmapFrameChainWriter_4(ptr, chainType, pfIsSupported))
    fun DoesSupportChainType(chainType: Int, pfIsSupported: CValuesRef<*>?): Int = memScoped { DoesSupportChainType(chainType, pfIsSupported?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40d9ea28u, 0x4768u, 0x47b3u, 0x8c12558a48e98e38uL)
    }
}

interface IWICBitmapFrameChainWriterImpl {
    fun AppendFrameToChain(chainType: Int, ppIFrameEncode: COpaquePointer?, ppIEncoderOptions: COpaquePointer?): Int
    fun DoesSupportChainType(chainType: Int, pfIsSupported: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40d9ea28u, 0x4768u, 0x47b3u, 0x8c12558a48e98e38uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x40d9ea28u, 0x4768u, 0x47b3u, 0x8c12558a48e98e38uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameChainWriterImpl).AppendFrameToChain(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameChainWriterImpl).DoesSupportChainType(a0, a1) } },
            ))
        }
    }
}

private fun abiIWICBitmapFrameDecode_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapFrameDecode_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICBitmapFrameDecode_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICBitmapFrameDecode(ptr: COpaquePointer) : IWICBitmapSource(ptr) {
    fun GetMetadataQueryReader(ppIMetadataQueryReader: CPointer<*>?): Int = checkHresult(abiIWICBitmapFrameDecode_8(ptr, ppIMetadataQueryReader))
    fun GetMetadataQueryReader(ppIMetadataQueryReader: CValuesRef<*>?): Int = memScoped { GetMetadataQueryReader(ppIMetadataQueryReader?.getPointer(this)) }
    fun GetColorContexts(cCount: UInt, ppIColorContexts: CPointer<*>?, pcActualCount: CPointer<*>?): Int = checkHresult(abiIWICBitmapFrameDecode_9(ptr, cCount, ppIColorContexts, pcActualCount))
    fun GetColorContexts(cCount: UInt, ppIColorContexts: CValuesRef<*>?, pcActualCount: CValuesRef<*>?): Int = memScoped { GetColorContexts(cCount, ppIColorContexts?.getPointer(this), pcActualCount?.getPointer(this)) }
    fun GetThumbnail(ppIThumbnail: CPointer<*>?): Int = checkHresult(abiIWICBitmapFrameDecode_10(ptr, ppIThumbnail))
    fun GetThumbnail(ppIThumbnail: CValuesRef<*>?): Int = memScoped { GetThumbnail(ppIThumbnail?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b16811bu, 0x6a43u, 0x4ec9u, 0xa8133d930c13b940uL)
    }
}

interface IWICBitmapFrameDecodeImpl : IWICBitmapSourceImpl {
    fun GetMetadataQueryReader(ppIMetadataQueryReader: COpaquePointer?): Int
    fun GetColorContexts(cCount: UInt, ppIColorContexts: COpaquePointer?, pcActualCount: COpaquePointer?): Int
    fun GetThumbnail(ppIThumbnail: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b16811bu, 0x6a43u, 0x4ec9u, 0xa8133d930c13b940uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3b16811bu, 0x6a43u, 0x4ec9u, 0xa8133d930c13b940uL), guidOf(0x120u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameDecodeImpl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameDecodeImpl).GetPixelFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameDecodeImpl).GetResolution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameDecodeImpl).CopyPalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameDecodeImpl).CopyPixels(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameDecodeImpl).GetMetadataQueryReader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameDecodeImpl).GetColorContexts(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameDecodeImpl).GetThumbnail(a0) } },
            ))
        }
    }
}

private fun abiIWICBitmapFrameEncode_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapFrameEncode_4(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIWICBitmapFrameEncode_5(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 5).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiIWICBitmapFrameEncode_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapFrameEncode_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWICBitmapFrameEncode_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapFrameEncode_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapFrameEncode_10(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIWICBitmapFrameEncode_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICBitmapFrameEncode_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWICBitmapFrameEncode_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICBitmapFrameEncode(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pIEncoderOptions: CPointer<*>?): Int = checkHresult(abiIWICBitmapFrameEncode_3(ptr, pIEncoderOptions))
    fun Initialize(pIEncoderOptions: CValuesRef<*>?): Int = memScoped { Initialize(pIEncoderOptions?.getPointer(this)) }
    fun SetSize(uiWidth: UInt, uiHeight: UInt): Int = checkHresult(abiIWICBitmapFrameEncode_4(ptr, uiWidth, uiHeight))
    fun SetResolution(dpiX: Double, dpiY: Double): Int = checkHresult(abiIWICBitmapFrameEncode_5(ptr, dpiX, dpiY))
    fun SetPixelFormat(pPixelFormat: CPointer<*>?): Int = checkHresult(abiIWICBitmapFrameEncode_6(ptr, pPixelFormat))
    fun SetPixelFormat(pPixelFormat: CValuesRef<*>?): Int = memScoped { SetPixelFormat(pPixelFormat?.getPointer(this)) }
    fun SetColorContexts(cCount: UInt, ppIColorContext: CPointer<*>?): Int = checkHresult(abiIWICBitmapFrameEncode_7(ptr, cCount, ppIColorContext))
    fun SetColorContexts(cCount: UInt, ppIColorContext: CValuesRef<*>?): Int = memScoped { SetColorContexts(cCount, ppIColorContext?.getPointer(this)) }
    fun SetPalette(pIPalette: CPointer<*>?): Int = checkHresult(abiIWICBitmapFrameEncode_8(ptr, pIPalette))
    fun SetPalette(pIPalette: CValuesRef<*>?): Int = memScoped { SetPalette(pIPalette?.getPointer(this)) }
    fun SetThumbnail(pIThumbnail: CPointer<*>?): Int = checkHresult(abiIWICBitmapFrameEncode_9(ptr, pIThumbnail))
    fun SetThumbnail(pIThumbnail: CValuesRef<*>?): Int = memScoped { SetThumbnail(pIThumbnail?.getPointer(this)) }
    fun WritePixels(lineCount: UInt, cbStride: UInt, cbBufferSize: UInt, pbPixels: CPointer<*>?): Int = checkHresult(abiIWICBitmapFrameEncode_10(ptr, lineCount, cbStride, cbBufferSize, pbPixels))
    fun WritePixels(lineCount: UInt, cbStride: UInt, cbBufferSize: UInt, pbPixels: CValuesRef<*>?): Int = memScoped { WritePixels(lineCount, cbStride, cbBufferSize, pbPixels?.getPointer(this)) }
    fun WriteSource(pIBitmapSource: CPointer<*>?, prc: CPointer<*>?): Int = checkHresult(abiIWICBitmapFrameEncode_11(ptr, pIBitmapSource, prc))
    fun WriteSource(pIBitmapSource: CValuesRef<*>?, prc: CValuesRef<*>?): Int = memScoped { WriteSource(pIBitmapSource?.getPointer(this), prc?.getPointer(this)) }
    fun Commit(): Int = checkHresult(abiIWICBitmapFrameEncode_12(ptr))
    fun GetMetadataQueryWriter(ppIMetadataQueryWriter: CPointer<*>?): Int = checkHresult(abiIWICBitmapFrameEncode_13(ptr, ppIMetadataQueryWriter))
    fun GetMetadataQueryWriter(ppIMetadataQueryWriter: CValuesRef<*>?): Int = memScoped { GetMetadataQueryWriter(ppIMetadataQueryWriter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x105u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)
    }
}

interface IWICBitmapFrameEncodeImpl {
    fun Initialize(pIEncoderOptions: COpaquePointer?): Int
    fun SetSize(uiWidth: UInt, uiHeight: UInt): Int
    fun SetResolution(dpiX: Double, dpiY: Double): Int
    fun SetPixelFormat(pPixelFormat: COpaquePointer?): Int
    fun SetColorContexts(cCount: UInt, ppIColorContext: COpaquePointer?): Int
    fun SetPalette(pIPalette: COpaquePointer?): Int
    fun SetThumbnail(pIThumbnail: COpaquePointer?): Int
    fun WritePixels(lineCount: UInt, cbStride: UInt, cbBufferSize: UInt, pbPixels: COpaquePointer?): Int
    fun WriteSource(pIBitmapSource: COpaquePointer?, prc: COpaquePointer?): Int
    fun Commit(): Int
    fun GetMetadataQueryWriter(ppIMetadataQueryWriter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x105u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x105u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameEncodeImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IWICBitmapFrameEncodeImpl).SetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double -> implemented(self) { (it as IWICBitmapFrameEncodeImpl).SetResolution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameEncodeImpl).SetPixelFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameEncodeImpl).SetColorContexts(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameEncodeImpl).SetPalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameEncodeImpl).SetThumbnail(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameEncodeImpl).WritePixels(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameEncodeImpl).WriteSource(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameEncodeImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapFrameEncodeImpl).GetMetadataQueryWriter(a0) } },
            ))
        }
    }
}

private fun abiIWICBitmapLock_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICBitmapLock_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapLock_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICBitmapLock_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICBitmapLock(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSize(puiWidth: CPointer<*>?, puiHeight: CPointer<*>?): Int = checkHresult(abiIWICBitmapLock_3(ptr, puiWidth, puiHeight))
    fun GetSize(puiWidth: CValuesRef<*>?, puiHeight: CValuesRef<*>?): Int = memScoped { GetSize(puiWidth?.getPointer(this), puiHeight?.getPointer(this)) }
    fun GetStride(pcbStride: CPointer<*>?): Int = checkHresult(abiIWICBitmapLock_4(ptr, pcbStride))
    fun GetStride(pcbStride: CValuesRef<*>?): Int = memScoped { GetStride(pcbStride?.getPointer(this)) }
    fun GetDataPointer(pcbBufferSize: CPointer<*>?, ppbData: CPointer<*>?): Int = checkHresult(abiIWICBitmapLock_5(ptr, pcbBufferSize, ppbData))
    fun GetDataPointer(pcbBufferSize: CValuesRef<*>?, ppbData: CValuesRef<*>?): Int = memScoped { GetDataPointer(pcbBufferSize?.getPointer(this), ppbData?.getPointer(this)) }
    fun GetPixelFormat(pPixelFormat: CPointer<*>?): Int = checkHresult(abiIWICBitmapLock_6(ptr, pPixelFormat))
    fun GetPixelFormat(pPixelFormat: CValuesRef<*>?): Int = memScoped { GetPixelFormat(pPixelFormat?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x123u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)
    }
}

interface IWICBitmapLockImpl {
    fun GetSize(puiWidth: COpaquePointer?, puiHeight: COpaquePointer?): Int
    fun GetStride(pcbStride: COpaquePointer?): Int
    fun GetDataPointer(pcbBufferSize: COpaquePointer?, ppbData: COpaquePointer?): Int
    fun GetPixelFormat(pPixelFormat: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x123u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x123u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapLockImpl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapLockImpl).GetStride(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapLockImpl).GetDataPointer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapLockImpl).GetPixelFormat(a0) } },
            ))
        }
    }
}

private fun abiIWICBitmapScaler_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3)

open class IWICBitmapScaler(ptr: COpaquePointer) : IWICBitmapSource(ptr) {
    fun Initialize(pISource: CPointer<*>?, uiWidth: UInt, uiHeight: UInt, mode: Int): Int = checkHresult(abiIWICBitmapScaler_8(ptr, pISource, uiWidth, uiHeight, mode))
    fun Initialize(pISource: CValuesRef<*>?, uiWidth: UInt, uiHeight: UInt, mode: Int): Int = memScoped { Initialize(pISource?.getPointer(this), uiWidth, uiHeight, mode) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x302u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)
    }
}

interface IWICBitmapScalerImpl : IWICBitmapSourceImpl {
    fun Initialize(pISource: COpaquePointer?, uiWidth: UInt, uiHeight: UInt, mode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x302u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x302u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL), guidOf(0x120u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapScalerImpl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapScalerImpl).GetPixelFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapScalerImpl).GetResolution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapScalerImpl).CopyPalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWICBitmapScalerImpl).CopyPixels(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: Int -> implemented(self) { (it as IWICBitmapScalerImpl).Initialize(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWICBitmapSource_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICBitmapSource_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapSource_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICBitmapSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapSource_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

open class IWICBitmapSource(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSize(puiWidth: CPointer<*>?, puiHeight: CPointer<*>?): Int = checkHresult(abiIWICBitmapSource_3(ptr, puiWidth, puiHeight))
    fun GetSize(puiWidth: CValuesRef<*>?, puiHeight: CValuesRef<*>?): Int = memScoped { GetSize(puiWidth?.getPointer(this), puiHeight?.getPointer(this)) }
    fun GetPixelFormat(pPixelFormat: CPointer<*>?): Int = checkHresult(abiIWICBitmapSource_4(ptr, pPixelFormat))
    fun GetPixelFormat(pPixelFormat: CValuesRef<*>?): Int = memScoped { GetPixelFormat(pPixelFormat?.getPointer(this)) }
    fun GetResolution(pDpiX: CPointer<*>?, pDpiY: CPointer<*>?): Int = checkHresult(abiIWICBitmapSource_5(ptr, pDpiX, pDpiY))
    fun GetResolution(pDpiX: CValuesRef<*>?, pDpiY: CValuesRef<*>?): Int = memScoped { GetResolution(pDpiX?.getPointer(this), pDpiY?.getPointer(this)) }
    fun CopyPalette(pIPalette: CPointer<*>?): Int = checkHresult(abiIWICBitmapSource_6(ptr, pIPalette))
    fun CopyPalette(pIPalette: CValuesRef<*>?): Int = memScoped { CopyPalette(pIPalette?.getPointer(this)) }
    fun CopyPixels(prc: CPointer<*>?, cbStride: UInt, cbBufferSize: UInt, pbBuffer: CPointer<*>?): Int = checkHresult(abiIWICBitmapSource_7(ptr, prc, cbStride, cbBufferSize, pbBuffer))
    fun CopyPixels(prc: CValuesRef<*>?, cbStride: UInt, cbBufferSize: UInt, pbBuffer: CValuesRef<*>?): Int = memScoped { CopyPixels(prc?.getPointer(this), cbStride, cbBufferSize, pbBuffer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x120u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)
    }
}

interface IWICBitmapSourceImpl {
    fun GetSize(puiWidth: COpaquePointer?, puiHeight: COpaquePointer?): Int
    fun GetPixelFormat(pPixelFormat: COpaquePointer?): Int
    fun GetResolution(pDpiX: COpaquePointer?, pDpiY: COpaquePointer?): Int
    fun CopyPalette(pIPalette: COpaquePointer?): Int
    fun CopyPixels(prc: COpaquePointer?, cbStride: UInt, cbBufferSize: UInt, pbBuffer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x120u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x120u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapSourceImpl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapSourceImpl).GetPixelFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapSourceImpl).GetResolution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapSourceImpl).CopyPalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWICBitmapSourceImpl).CopyPixels(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWICBitmapSourceTransform_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: Int, a5: UInt, a6: UInt, a7: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), a4, a5.toInt(), a6.toInt(), address(a7))

private fun abiIWICBitmapSourceTransform_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICBitmapSourceTransform_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICBitmapSourceTransform_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IWICBitmapSourceTransform(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CopyPixels(prc: CPointer<*>?, uiWidth: UInt, uiHeight: UInt, pguidDstFormat: CPointer<*>?, dstTransform: Int, nStride: UInt, cbBufferSize: UInt, pbBuffer: CPointer<*>?): Int = checkHresult(abiIWICBitmapSourceTransform_3(ptr, prc, uiWidth, uiHeight, pguidDstFormat, dstTransform, nStride, cbBufferSize, pbBuffer))
    fun CopyPixels(prc: CValuesRef<*>?, uiWidth: UInt, uiHeight: UInt, pguidDstFormat: CValuesRef<*>?, dstTransform: Int, nStride: UInt, cbBufferSize: UInt, pbBuffer: CValuesRef<*>?): Int = memScoped { CopyPixels(prc?.getPointer(this), uiWidth, uiHeight, pguidDstFormat?.getPointer(this), dstTransform, nStride, cbBufferSize, pbBuffer?.getPointer(this)) }
    fun GetClosestSize(puiWidth: CPointer<*>?, puiHeight: CPointer<*>?): Int = checkHresult(abiIWICBitmapSourceTransform_4(ptr, puiWidth, puiHeight))
    fun GetClosestSize(puiWidth: CValuesRef<*>?, puiHeight: CValuesRef<*>?): Int = memScoped { GetClosestSize(puiWidth?.getPointer(this), puiHeight?.getPointer(this)) }
    fun GetClosestPixelFormat(pguidDstFormat: CPointer<*>?): Int = checkHresult(abiIWICBitmapSourceTransform_5(ptr, pguidDstFormat))
    fun GetClosestPixelFormat(pguidDstFormat: CValuesRef<*>?): Int = memScoped { GetClosestPixelFormat(pguidDstFormat?.getPointer(this)) }
    fun DoesSupportTransform(dstTransform: Int, pfIsSupported: CPointer<*>?): Int = checkHresult(abiIWICBitmapSourceTransform_6(ptr, dstTransform, pfIsSupported))
    fun DoesSupportTransform(dstTransform: Int, pfIsSupported: CValuesRef<*>?): Int = memScoped { DoesSupportTransform(dstTransform, pfIsSupported?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b16811bu, 0x6a43u, 0x4ec9u, 0xb7133d5a0c13b940uL)
    }
}

interface IWICBitmapSourceTransformImpl {
    fun CopyPixels(prc: COpaquePointer?, uiWidth: UInt, uiHeight: UInt, pguidDstFormat: COpaquePointer?, dstTransform: Int, nStride: UInt, cbBufferSize: UInt, pbBuffer: COpaquePointer?): Int
    fun GetClosestSize(puiWidth: COpaquePointer?, puiHeight: COpaquePointer?): Int
    fun GetClosestPixelFormat(pguidDstFormat: COpaquePointer?): Int
    fun DoesSupportTransform(dstTransform: Int, pfIsSupported: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b16811bu, 0x6a43u, 0x4ec9u, 0xb7133d5a0c13b940uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3b16811bu, 0x6a43u, 0x4ec9u, 0xb7133d5a0c13b940uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: Int, a5: UInt, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IWICBitmapSourceTransformImpl).CopyPixels(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapSourceTransformImpl).GetClosestSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapSourceTransformImpl).GetClosestPixelFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapSourceTransformImpl).DoesSupportTransform(a0, a1) } },
            ))
        }
    }
}

private fun abiIWICBitmapSourceTransform2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class IWICBitmapSourceTransform2(ptr: COpaquePointer) : IWICBitmapSourceTransform(ptr) {
    fun GetColorContextsForPixelFormat(pPixelFormat: CPointer<*>?, cCount: UInt, ppIColorContexts: CPointer<*>?, pcActualCount: CPointer<*>?): Int = checkHresult(abiIWICBitmapSourceTransform2_7(ptr, pPixelFormat, cCount, ppIColorContexts, pcActualCount))
    fun GetColorContextsForPixelFormat(pPixelFormat: CValuesRef<*>?, cCount: UInt, ppIColorContexts: CValuesRef<*>?, pcActualCount: CValuesRef<*>?): Int = memScoped { GetColorContextsForPixelFormat(pPixelFormat?.getPointer(this), cCount, ppIColorContexts?.getPointer(this), pcActualCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3373fdfu, 0x6d39u, 0x4e5fu, 0x8e79bf40c0b7ed77uL)
    }
}

interface IWICBitmapSourceTransform2Impl : IWICBitmapSourceTransformImpl {
    fun GetColorContextsForPixelFormat(pPixelFormat: COpaquePointer?, cCount: UInt, ppIColorContexts: COpaquePointer?, pcActualCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3373fdfu, 0x6d39u, 0x4e5fu, 0x8e79bf40c0b7ed77uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc3373fdfu, 0x6d39u, 0x4e5fu, 0x8e79bf40c0b7ed77uL), guidOf(0x3b16811bu, 0x6a43u, 0x4ec9u, 0xb7133d5a0c13b940uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: Int, a5: UInt, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IWICBitmapSourceTransform2Impl).CopyPixels(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapSourceTransform2Impl).GetClosestSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapSourceTransform2Impl).GetClosestPixelFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapSourceTransform2Impl).DoesSupportTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWICBitmapSourceTransform2Impl).GetColorContextsForPixelFormat(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWICBitmapToneMapper_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Float, a3: Float, a4: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Float, Float, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, a4)

private fun abiIWICBitmapToneMapper_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class IWICBitmapToneMapper(ptr: COpaquePointer) : IWICBitmapSource(ptr) {
    fun InitializeForHdrTarget(pISource: CPointer<*>?, guidDstFormat: CPointer<*>?, fLuminanceInNits: Float, fWhiteLevelInNits: Float, mode: Int): Int = checkHresult(abiIWICBitmapToneMapper_8(ptr, pISource, guidDstFormat, fLuminanceInNits, fWhiteLevelInNits, mode))
    fun InitializeForHdrTarget(pISource: CValuesRef<*>?, guidDstFormat: CValuesRef<*>?, fLuminanceInNits: Float, fWhiteLevelInNits: Float, mode: Int): Int = memScoped { InitializeForHdrTarget(pISource?.getPointer(this), guidDstFormat?.getPointer(this), fLuminanceInNits, fWhiteLevelInNits, mode) }
    fun InitializeForSdrTarget(pISource: CPointer<*>?, guidDstFormat: CPointer<*>?, mode: Int): Int = checkHresult(abiIWICBitmapToneMapper_9(ptr, pISource, guidDstFormat, mode))
    fun InitializeForSdrTarget(pISource: CValuesRef<*>?, guidDstFormat: CValuesRef<*>?, mode: Int): Int = memScoped { InitializeForSdrTarget(pISource?.getPointer(this), guidDstFormat?.getPointer(this), mode) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44728dedu, 0x1edfu, 0x4fe9u, 0xb50bc89a264c9439uL)
    }
}

interface IWICBitmapToneMapperImpl : IWICBitmapSourceImpl {
    fun InitializeForHdrTarget(pISource: COpaquePointer?, guidDstFormat: COpaquePointer?, fLuminanceInNits: Float, fWhiteLevelInNits: Float, mode: Int): Int
    fun InitializeForSdrTarget(pISource: COpaquePointer?, guidDstFormat: COpaquePointer?, mode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44728dedu, 0x1edfu, 0x4fe9u, 0xb50bc89a264c9439uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x44728dedu, 0x1edfu, 0x4fe9u, 0xb50bc89a264c9439uL), guidOf(0x120u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapToneMapperImpl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapToneMapperImpl).GetPixelFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICBitmapToneMapperImpl).GetResolution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICBitmapToneMapperImpl).CopyPalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWICBitmapToneMapperImpl).CopyPixels(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: Float, a4: Int -> implemented(self) { (it as IWICBitmapToneMapperImpl).InitializeForHdrTarget(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IWICBitmapToneMapperImpl).InitializeForSdrTarget(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWICColorContext_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICColorContext_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWICColorContext_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWICColorContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICColorContext_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICColorContext_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICColorContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InitializeFromFilename(wzFilename: CPointer<*>?): Int = checkHresult(abiIWICColorContext_3(ptr, wzFilename))
    fun InitializeFromFilename(wzFilename: CValuesRef<*>?): Int = memScoped { InitializeFromFilename(wzFilename?.getPointer(this)) }
    fun InitializeFromMemory(pbBuffer: CPointer<*>?, cbBufferSize: UInt): Int = checkHresult(abiIWICColorContext_4(ptr, pbBuffer, cbBufferSize))
    fun InitializeFromMemory(pbBuffer: CValuesRef<*>?, cbBufferSize: UInt): Int = memScoped { InitializeFromMemory(pbBuffer?.getPointer(this), cbBufferSize) }
    fun InitializeFromExifColorSpace(value0: UInt): Int = checkHresult(abiIWICColorContext_5(ptr, value0))
    fun GetType(pType: CPointer<*>?): Int = checkHresult(abiIWICColorContext_6(ptr, pType))
    fun GetType(pType: CValuesRef<*>?): Int = memScoped { GetType(pType?.getPointer(this)) }
    fun GetProfileBytes(cbBuffer: UInt, pbBuffer: CPointer<*>?, pcbActual: CPointer<*>?): Int = checkHresult(abiIWICColorContext_7(ptr, cbBuffer, pbBuffer, pcbActual))
    fun GetProfileBytes(cbBuffer: UInt, pbBuffer: CValuesRef<*>?, pcbActual: CValuesRef<*>?): Int = memScoped { GetProfileBytes(cbBuffer, pbBuffer?.getPointer(this), pcbActual?.getPointer(this)) }
    fun GetExifColorSpace(pValue: CPointer<*>?): Int = checkHresult(abiIWICColorContext_8(ptr, pValue))
    fun GetExifColorSpace(pValue: CValuesRef<*>?): Int = memScoped { GetExifColorSpace(pValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c613a02u, 0x34b2u, 0x44eau, 0x9a7c45aea9c6fd6duL)
    }
}

interface IWICColorContextImpl {
    fun InitializeFromFilename(wzFilename: COpaquePointer?): Int
    fun InitializeFromMemory(pbBuffer: COpaquePointer?, cbBufferSize: UInt): Int
    fun InitializeFromExifColorSpace(value0: UInt): Int
    fun GetType(pType: COpaquePointer?): Int
    fun GetProfileBytes(cbBuffer: UInt, pbBuffer: COpaquePointer?, pcbActual: COpaquePointer?): Int
    fun GetExifColorSpace(pValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c613a02u, 0x34b2u, 0x44eau, 0x9a7c45aea9c6fd6duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3c613a02u, 0x34b2u, 0x44eau, 0x9a7c45aea9c6fd6duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICColorContextImpl).InitializeFromFilename(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWICColorContextImpl).InitializeFromMemory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWICColorContextImpl).InitializeFromExifColorSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICColorContextImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICColorContextImpl).GetProfileBytes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICColorContextImpl).GetExifColorSpace(a0) } },
            ))
        }
    }
}

private fun abiIWICColorTransform_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IWICColorTransform(ptr: COpaquePointer) : IWICBitmapSource(ptr) {
    fun Initialize(pIBitmapSource: CPointer<*>?, pIContextSource: CPointer<*>?, pIContextDest: CPointer<*>?, pixelFmtDest: CPointer<*>?): Int = checkHresult(abiIWICColorTransform_8(ptr, pIBitmapSource, pIContextSource, pIContextDest, pixelFmtDest))
    fun Initialize(pIBitmapSource: CValuesRef<*>?, pIContextSource: CValuesRef<*>?, pIContextDest: CValuesRef<*>?, pixelFmtDest: CValuesRef<*>?): Int = memScoped { Initialize(pIBitmapSource?.getPointer(this), pIContextSource?.getPointer(this), pIContextDest?.getPointer(this), pixelFmtDest?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb66f034fu, 0xd0e2u, 0x40abu, 0xb4366de39e321a94uL)
    }
}

interface IWICColorTransformImpl : IWICBitmapSourceImpl {
    fun Initialize(pIBitmapSource: COpaquePointer?, pIContextSource: COpaquePointer?, pIContextDest: COpaquePointer?, pixelFmtDest: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb66f034fu, 0xd0e2u, 0x40abu, 0xb4366de39e321a94uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb66f034fu, 0xd0e2u, 0x40abu, 0xb4366de39e321a94uL), guidOf(0x120u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICColorTransformImpl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICColorTransformImpl).GetPixelFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICColorTransformImpl).GetResolution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICColorTransformImpl).CopyPalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWICColorTransformImpl).CopyPixels(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWICColorTransformImpl).Initialize(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWICComponentFactory_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIWICComponentFactory_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIWICComponentFactory_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIWICComponentFactory_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWICComponentFactory_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICComponentFactory_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICComponentFactory_34(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IWICComponentFactory(ptr: COpaquePointer) : IWICImagingFactory(ptr) {
    fun CreateMetadataReader(guidMetadataFormat: CPointer<*>?, pguidVendor: CPointer<*>?, dwOptions: UInt, pIStream: CPointer<*>?, ppIReader: CPointer<*>?): Int = checkHresult(abiIWICComponentFactory_28(ptr, guidMetadataFormat, pguidVendor, dwOptions, pIStream, ppIReader))
    fun CreateMetadataReader(guidMetadataFormat: CValuesRef<*>?, pguidVendor: CValuesRef<*>?, dwOptions: UInt, pIStream: CValuesRef<*>?, ppIReader: CValuesRef<*>?): Int = memScoped { CreateMetadataReader(guidMetadataFormat?.getPointer(this), pguidVendor?.getPointer(this), dwOptions, pIStream?.getPointer(this), ppIReader?.getPointer(this)) }
    fun CreateMetadataReaderFromContainer(guidContainerFormat: CPointer<*>?, pguidVendor: CPointer<*>?, dwOptions: UInt, pIStream: CPointer<*>?, ppIReader: CPointer<*>?): Int = checkHresult(abiIWICComponentFactory_29(ptr, guidContainerFormat, pguidVendor, dwOptions, pIStream, ppIReader))
    fun CreateMetadataReaderFromContainer(guidContainerFormat: CValuesRef<*>?, pguidVendor: CValuesRef<*>?, dwOptions: UInt, pIStream: CValuesRef<*>?, ppIReader: CValuesRef<*>?): Int = memScoped { CreateMetadataReaderFromContainer(guidContainerFormat?.getPointer(this), pguidVendor?.getPointer(this), dwOptions, pIStream?.getPointer(this), ppIReader?.getPointer(this)) }
    fun CreateMetadataWriter(guidMetadataFormat: CPointer<*>?, pguidVendor: CPointer<*>?, dwMetadataOptions: UInt, ppIWriter: CPointer<*>?): Int = checkHresult(abiIWICComponentFactory_30(ptr, guidMetadataFormat, pguidVendor, dwMetadataOptions, ppIWriter))
    fun CreateMetadataWriter(guidMetadataFormat: CValuesRef<*>?, pguidVendor: CValuesRef<*>?, dwMetadataOptions: UInt, ppIWriter: CValuesRef<*>?): Int = memScoped { CreateMetadataWriter(guidMetadataFormat?.getPointer(this), pguidVendor?.getPointer(this), dwMetadataOptions, ppIWriter?.getPointer(this)) }
    fun CreateMetadataWriterFromReader(pIReader: CPointer<*>?, pguidVendor: CPointer<*>?, ppIWriter: CPointer<*>?): Int = checkHresult(abiIWICComponentFactory_31(ptr, pIReader, pguidVendor, ppIWriter))
    fun CreateMetadataWriterFromReader(pIReader: CValuesRef<*>?, pguidVendor: CValuesRef<*>?, ppIWriter: CValuesRef<*>?): Int = memScoped { CreateMetadataWriterFromReader(pIReader?.getPointer(this), pguidVendor?.getPointer(this), ppIWriter?.getPointer(this)) }
    fun CreateQueryReaderFromBlockReader(pIBlockReader: CPointer<*>?, ppIQueryReader: CPointer<*>?): Int = checkHresult(abiIWICComponentFactory_32(ptr, pIBlockReader, ppIQueryReader))
    fun CreateQueryReaderFromBlockReader(pIBlockReader: CValuesRef<*>?, ppIQueryReader: CValuesRef<*>?): Int = memScoped { CreateQueryReaderFromBlockReader(pIBlockReader?.getPointer(this), ppIQueryReader?.getPointer(this)) }
    fun CreateQueryWriterFromBlockWriter(pIBlockWriter: CPointer<*>?, ppIQueryWriter: CPointer<*>?): Int = checkHresult(abiIWICComponentFactory_33(ptr, pIBlockWriter, ppIQueryWriter))
    fun CreateQueryWriterFromBlockWriter(pIBlockWriter: CValuesRef<*>?, ppIQueryWriter: CValuesRef<*>?): Int = memScoped { CreateQueryWriterFromBlockWriter(pIBlockWriter?.getPointer(this), ppIQueryWriter?.getPointer(this)) }
    fun CreateEncoderPropertyBag(ppropOptions: CPointer<*>?, cCount: UInt, ppIPropertyBag: CPointer<*>?): Int = checkHresult(abiIWICComponentFactory_34(ptr, ppropOptions, cCount, ppIPropertyBag))
    fun CreateEncoderPropertyBag(ppropOptions: CValuesRef<*>?, cCount: UInt, ppIPropertyBag: CValuesRef<*>?): Int = memScoped { CreateEncoderPropertyBag(ppropOptions?.getPointer(this), cCount, ppIPropertyBag?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x412d0c3au, 0x9650u, 0x44fau, 0xaf5bdd2a06c8e8fbuL)
    }
}

interface IWICComponentFactoryImpl : IWICImagingFactoryImpl {
    fun CreateMetadataReader(guidMetadataFormat: COpaquePointer?, pguidVendor: COpaquePointer?, dwOptions: UInt, pIStream: COpaquePointer?, ppIReader: COpaquePointer?): Int
    fun CreateMetadataReaderFromContainer(guidContainerFormat: COpaquePointer?, pguidVendor: COpaquePointer?, dwOptions: UInt, pIStream: COpaquePointer?, ppIReader: COpaquePointer?): Int
    fun CreateMetadataWriter(guidMetadataFormat: COpaquePointer?, pguidVendor: COpaquePointer?, dwMetadataOptions: UInt, ppIWriter: COpaquePointer?): Int
    fun CreateMetadataWriterFromReader(pIReader: COpaquePointer?, pguidVendor: COpaquePointer?, ppIWriter: COpaquePointer?): Int
    fun CreateQueryReaderFromBlockReader(pIBlockReader: COpaquePointer?, ppIQueryReader: COpaquePointer?): Int
    fun CreateQueryWriterFromBlockWriter(pIBlockWriter: COpaquePointer?, ppIQueryWriter: COpaquePointer?): Int
    fun CreateEncoderPropertyBag(ppropOptions: COpaquePointer?, cCount: UInt, ppIPropertyBag: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x412d0c3au, 0x9650u, 0x44fau, 0xaf5bdd2a06c8e8fbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x412d0c3au, 0x9650u, 0x44fau, 0xaf5bdd2a06c8e8fbuL), guidOf(0xec5ec8a9u, 0xc395u, 0x4314u, 0x9c7754d7a935ff70uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateDecoderFromFilename(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateDecoderFromStream(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateDecoderFromFileHandle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateComponentInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateDecoder(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateEncoder(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreatePalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateFormatConverter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateBitmapScaler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateBitmapClipper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateBitmapFlipRotator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateColorContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateColorTransformer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateBitmap(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateBitmapFromSource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateBitmapFromSourceRect(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateBitmapFromMemory(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateBitmapFromHBITMAP(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateBitmapFromHICON(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateComponentEnumerator(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateFastMetadataEncoderFromDecoder(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateFastMetadataEncoderFromFrameDecode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateQueryWriter(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateQueryWriterFromReader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateMetadataReader(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateMetadataReaderFromContainer(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateMetadataWriter(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateMetadataWriterFromReader(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateQueryReaderFromBlockReader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateQueryWriterFromBlockWriter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWICComponentFactoryImpl).CreateEncoderPropertyBag(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWICComponentInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICComponentInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICComponentInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICComponentInfo_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICComponentInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICComponentInfo_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICComponentInfo_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICComponentInfo_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IWICComponentInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetComponentType(pType: CPointer<*>?): Int = checkHresult(abiIWICComponentInfo_3(ptr, pType))
    fun GetComponentType(pType: CValuesRef<*>?): Int = memScoped { GetComponentType(pType?.getPointer(this)) }
    fun GetCLSID(pclsid: CPointer<*>?): Int = checkHresult(abiIWICComponentInfo_4(ptr, pclsid))
    fun GetCLSID(pclsid: CValuesRef<*>?): Int = memScoped { GetCLSID(pclsid?.getPointer(this)) }
    fun GetSigningStatus(pStatus: CPointer<*>?): Int = checkHresult(abiIWICComponentInfo_5(ptr, pStatus))
    fun GetSigningStatus(pStatus: CValuesRef<*>?): Int = memScoped { GetSigningStatus(pStatus?.getPointer(this)) }
    fun GetAuthor(cchAuthor: UInt, wzAuthor: CPointer<*>?, pcchActual: CPointer<*>?): Int = checkHresult(abiIWICComponentInfo_6(ptr, cchAuthor, wzAuthor, pcchActual))
    fun GetAuthor(cchAuthor: UInt, wzAuthor: CValuesRef<*>?, pcchActual: CValuesRef<*>?): Int = memScoped { GetAuthor(cchAuthor, wzAuthor?.getPointer(this), pcchActual?.getPointer(this)) }
    fun GetVendorGUID(pguidVendor: CPointer<*>?): Int = checkHresult(abiIWICComponentInfo_7(ptr, pguidVendor))
    fun GetVendorGUID(pguidVendor: CValuesRef<*>?): Int = memScoped { GetVendorGUID(pguidVendor?.getPointer(this)) }
    fun GetVersion(cchVersion: UInt, wzVersion: CPointer<*>?, pcchActual: CPointer<*>?): Int = checkHresult(abiIWICComponentInfo_8(ptr, cchVersion, wzVersion, pcchActual))
    fun GetVersion(cchVersion: UInt, wzVersion: CValuesRef<*>?, pcchActual: CValuesRef<*>?): Int = memScoped { GetVersion(cchVersion, wzVersion?.getPointer(this), pcchActual?.getPointer(this)) }
    fun GetSpecVersion(cchSpecVersion: UInt, wzSpecVersion: CPointer<*>?, pcchActual: CPointer<*>?): Int = checkHresult(abiIWICComponentInfo_9(ptr, cchSpecVersion, wzSpecVersion, pcchActual))
    fun GetSpecVersion(cchSpecVersion: UInt, wzSpecVersion: CValuesRef<*>?, pcchActual: CValuesRef<*>?): Int = memScoped { GetSpecVersion(cchSpecVersion, wzSpecVersion?.getPointer(this), pcchActual?.getPointer(this)) }
    fun GetFriendlyName(cchFriendlyName: UInt, wzFriendlyName: CPointer<*>?, pcchActual: CPointer<*>?): Int = checkHresult(abiIWICComponentInfo_10(ptr, cchFriendlyName, wzFriendlyName, pcchActual))
    fun GetFriendlyName(cchFriendlyName: UInt, wzFriendlyName: CValuesRef<*>?, pcchActual: CValuesRef<*>?): Int = memScoped { GetFriendlyName(cchFriendlyName, wzFriendlyName?.getPointer(this), pcchActual?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23bc3f0au, 0x698bu, 0x4357u, 0x886bf24d50671334uL)
    }
}

interface IWICComponentInfoImpl {
    fun GetComponentType(pType: COpaquePointer?): Int
    fun GetCLSID(pclsid: COpaquePointer?): Int
    fun GetSigningStatus(pStatus: COpaquePointer?): Int
    fun GetAuthor(cchAuthor: UInt, wzAuthor: COpaquePointer?, pcchActual: COpaquePointer?): Int
    fun GetVendorGUID(pguidVendor: COpaquePointer?): Int
    fun GetVersion(cchVersion: UInt, wzVersion: COpaquePointer?, pcchActual: COpaquePointer?): Int
    fun GetSpecVersion(cchSpecVersion: UInt, wzSpecVersion: COpaquePointer?, pcchActual: COpaquePointer?): Int
    fun GetFriendlyName(cchFriendlyName: UInt, wzFriendlyName: COpaquePointer?, pcchActual: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23bc3f0au, 0x698bu, 0x4357u, 0x886bf24d50671334uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x23bc3f0au, 0x698bu, 0x4357u, 0x886bf24d50671334uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICComponentInfoImpl).GetComponentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICComponentInfoImpl).GetCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICComponentInfoImpl).GetSigningStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICComponentInfoImpl).GetAuthor(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICComponentInfoImpl).GetVendorGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICComponentInfoImpl).GetVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICComponentInfoImpl).GetSpecVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICComponentInfoImpl).GetFriendlyName(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWICD3DTextureSource_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIWICD3DTextureSource_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), a4, address(a5), address(a6), address(a7), address(a8))

private fun abiIWICD3DTextureSource_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICD3DTextureSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICD3DTextureSource(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetTexture(pD3DDevice: CPointer<*>?, pID3DTextureOptions: CPointer<*>?, riid: CPointer<*>?, ppTexture: CPointer<*>?): Int = checkHresult(abiIWICD3DTextureSource_3(ptr, pD3DDevice, pID3DTextureOptions, riid, ppTexture))
    fun GetTexture(pD3DDevice: CValuesRef<*>?, pID3DTextureOptions: CValuesRef<*>?, riid: CValuesRef<*>?, ppTexture: CValuesRef<*>?): Int = memScoped { GetTexture(pD3DDevice?.getPointer(this), pID3DTextureOptions?.getPointer(this), riid?.getPointer(this), ppTexture?.getPointer(this)) }
    fun GetTransformedTexture(prc: CPointer<*>?, uiWidth: UInt, uiHeight: UInt, pguidDstFormat: CPointer<*>?, dstTransform: Int, pD3DDevice: CPointer<*>?, pID3DTextureOptions: CPointer<*>?, riid: CPointer<*>?, ppTexture: CPointer<*>?): Int = checkHresult(abiIWICD3DTextureSource_4(ptr, prc, uiWidth, uiHeight, pguidDstFormat, dstTransform, pD3DDevice, pID3DTextureOptions, riid, ppTexture))
    fun GetTransformedTexture(prc: CValuesRef<*>?, uiWidth: UInt, uiHeight: UInt, pguidDstFormat: CValuesRef<*>?, dstTransform: Int, pD3DDevice: CValuesRef<*>?, pID3DTextureOptions: CValuesRef<*>?, riid: CValuesRef<*>?, ppTexture: CValuesRef<*>?): Int = memScoped { GetTransformedTexture(prc?.getPointer(this), uiWidth, uiHeight, pguidDstFormat?.getPointer(this), dstTransform, pD3DDevice?.getPointer(this), pID3DTextureOptions?.getPointer(this), riid?.getPointer(this), ppTexture?.getPointer(this)) }
    fun DoesSupportD3DDeviceType(riid: CPointer<*>?, pfIsSupported: CPointer<*>?): Int = checkHresult(abiIWICD3DTextureSource_5(ptr, riid, pfIsSupported))
    fun DoesSupportD3DDeviceType(riid: CValuesRef<*>?, pfIsSupported: CValuesRef<*>?): Int = memScoped { DoesSupportD3DDeviceType(riid?.getPointer(this), pfIsSupported?.getPointer(this)) }
    fun GetD3DTextureOptions(ppID3DTextureOptions: CPointer<*>?): Int = checkHresult(abiIWICD3DTextureSource_6(ptr, ppID3DTextureOptions))
    fun GetD3DTextureOptions(ppID3DTextureOptions: CValuesRef<*>?): Int = memScoped { GetD3DTextureOptions(ppID3DTextureOptions?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcaf65cc4u, 0x8ebeu, 0x4718u, 0xa21f8dbf40bb7e25uL)
    }
}

interface IWICD3DTextureSourceImpl {
    fun GetTexture(pD3DDevice: COpaquePointer?, pID3DTextureOptions: COpaquePointer?, riid: COpaquePointer?, ppTexture: COpaquePointer?): Int
    fun GetTransformedTexture(prc: COpaquePointer?, uiWidth: UInt, uiHeight: UInt, pguidDstFormat: COpaquePointer?, dstTransform: Int, pD3DDevice: COpaquePointer?, pID3DTextureOptions: COpaquePointer?, riid: COpaquePointer?, ppTexture: COpaquePointer?): Int
    fun DoesSupportD3DDeviceType(riid: COpaquePointer?, pfIsSupported: COpaquePointer?): Int
    fun GetD3DTextureOptions(ppID3DTextureOptions: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcaf65cc4u, 0x8ebeu, 0x4718u, 0xa21f8dbf40bb7e25uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcaf65cc4u, 0x8ebeu, 0x4718u, 0xa21f8dbf40bb7e25uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWICD3DTextureSourceImpl).GetTexture(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: Int, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as IWICD3DTextureSourceImpl).GetTransformedTexture(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICD3DTextureSourceImpl).DoesSupportD3DDeviceType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICD3DTextureSourceImpl).GetD3DTextureOptions(a0) } },
            ))
        }
    }
}

private fun abiIWICDdsDecoder_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDdsDecoder_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

open class IWICDdsDecoder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetParameters(pParameters: CPointer<*>?): Int = checkHresult(abiIWICDdsDecoder_3(ptr, pParameters))
    fun GetParameters(pParameters: CValuesRef<*>?): Int = memScoped { GetParameters(pParameters?.getPointer(this)) }
    fun GetFrame(arrayIndex: UInt, mipLevel: UInt, sliceIndex: UInt, ppIBitmapFrame: CPointer<*>?): Int = checkHresult(abiIWICDdsDecoder_4(ptr, arrayIndex, mipLevel, sliceIndex, ppIBitmapFrame))
    fun GetFrame(arrayIndex: UInt, mipLevel: UInt, sliceIndex: UInt, ppIBitmapFrame: CValuesRef<*>?): Int = memScoped { GetFrame(arrayIndex, mipLevel, sliceIndex, ppIBitmapFrame?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x409cd537u, 0x8532u, 0x40cbu, 0x9774e2feb2df4e9cuL)
    }
}

interface IWICDdsDecoderImpl {
    fun GetParameters(pParameters: COpaquePointer?): Int
    fun GetFrame(arrayIndex: UInt, mipLevel: UInt, sliceIndex: UInt, ppIBitmapFrame: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x409cd537u, 0x8532u, 0x40cbu, 0x9774e2feb2df4e9cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x409cd537u, 0x8532u, 0x40cbu, 0x9774e2feb2df4e9cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDdsDecoderImpl).GetParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWICDdsDecoderImpl).GetFrame(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWICDdsEncoder_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDdsEncoder_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDdsEncoder_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IWICDdsEncoder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetParameters(pParameters: CPointer<*>?): Int = checkHresult(abiIWICDdsEncoder_3(ptr, pParameters))
    fun SetParameters(pParameters: CValuesRef<*>?): Int = memScoped { SetParameters(pParameters?.getPointer(this)) }
    fun GetParameters(pParameters: CPointer<*>?): Int = checkHresult(abiIWICDdsEncoder_4(ptr, pParameters))
    fun GetParameters(pParameters: CValuesRef<*>?): Int = memScoped { GetParameters(pParameters?.getPointer(this)) }
    fun CreateNewFrame(ppIFrameEncode: CPointer<*>?, pArrayIndex: CPointer<*>?, pMipLevel: CPointer<*>?, pSliceIndex: CPointer<*>?): Int = checkHresult(abiIWICDdsEncoder_5(ptr, ppIFrameEncode, pArrayIndex, pMipLevel, pSliceIndex))
    fun CreateNewFrame(ppIFrameEncode: CValuesRef<*>?, pArrayIndex: CValuesRef<*>?, pMipLevel: CValuesRef<*>?, pSliceIndex: CValuesRef<*>?): Int = memScoped { CreateNewFrame(ppIFrameEncode?.getPointer(this), pArrayIndex?.getPointer(this), pMipLevel?.getPointer(this), pSliceIndex?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5cacdb4cu, 0x407eu, 0x41b3u, 0xb936d0f010cd6732uL)
    }
}

interface IWICDdsEncoderImpl {
    fun SetParameters(pParameters: COpaquePointer?): Int
    fun GetParameters(pParameters: COpaquePointer?): Int
    fun CreateNewFrame(ppIFrameEncode: COpaquePointer?, pArrayIndex: COpaquePointer?, pMipLevel: COpaquePointer?, pSliceIndex: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5cacdb4cu, 0x407eu, 0x41b3u, 0xb936d0f010cd6732uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5cacdb4cu, 0x407eu, 0x41b3u, 0xb936d0f010cd6732uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDdsEncoderImpl).SetParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDdsEncoderImpl).GetParameters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWICDdsEncoderImpl).CreateNewFrame(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWICDdsFrameDecode_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICDdsFrameDecode_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDdsFrameDecode_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

open class IWICDdsFrameDecode(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSizeInBlocks(pWidthInBlocks: CPointer<*>?, pHeightInBlocks: CPointer<*>?): Int = checkHresult(abiIWICDdsFrameDecode_3(ptr, pWidthInBlocks, pHeightInBlocks))
    fun GetSizeInBlocks(pWidthInBlocks: CValuesRef<*>?, pHeightInBlocks: CValuesRef<*>?): Int = memScoped { GetSizeInBlocks(pWidthInBlocks?.getPointer(this), pHeightInBlocks?.getPointer(this)) }
    fun GetFormatInfo(pFormatInfo: CPointer<*>?): Int = checkHresult(abiIWICDdsFrameDecode_4(ptr, pFormatInfo))
    fun GetFormatInfo(pFormatInfo: CValuesRef<*>?): Int = memScoped { GetFormatInfo(pFormatInfo?.getPointer(this)) }
    fun CopyBlocks(prcBoundsInBlocks: CPointer<*>?, cbStride: UInt, cbBufferSize: UInt, pbBuffer: CPointer<*>?): Int = checkHresult(abiIWICDdsFrameDecode_5(ptr, prcBoundsInBlocks, cbStride, cbBufferSize, pbBuffer))
    fun CopyBlocks(prcBoundsInBlocks: CValuesRef<*>?, cbStride: UInt, cbBufferSize: UInt, pbBuffer: CValuesRef<*>?): Int = memScoped { CopyBlocks(prcBoundsInBlocks?.getPointer(this), cbStride, cbBufferSize, pbBuffer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d4c0c61u, 0x18a4u, 0x41e4u, 0xbd80481a4fc9f464uL)
    }
}

interface IWICDdsFrameDecodeImpl {
    fun GetSizeInBlocks(pWidthInBlocks: COpaquePointer?, pHeightInBlocks: COpaquePointer?): Int
    fun GetFormatInfo(pFormatInfo: COpaquePointer?): Int
    fun CopyBlocks(prcBoundsInBlocks: COpaquePointer?, cbStride: UInt, cbBufferSize: UInt, pbBuffer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d4c0c61u, 0x18a4u, 0x41e4u, 0xbd80481a4fc9f464uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3d4c0c61u, 0x18a4u, 0x41e4u, 0xbd80481a4fc9f464uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICDdsFrameDecodeImpl).GetSizeInBlocks(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDdsFrameDecodeImpl).GetFormatInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWICDdsFrameDecodeImpl).CopyBlocks(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWICDevelopRaw_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDevelopRaw_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWICDevelopRaw_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDevelopRaw_14(self: COpaquePointer?, a0: Double): Int = method(self, 14).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIWICDevelopRaw_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDevelopRaw_16(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt())

private fun abiIWICDevelopRaw_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWICDevelopRaw_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWICDevelopRaw_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDevelopRaw_20(self: COpaquePointer?, a0: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWICDevelopRaw_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDevelopRaw_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWICDevelopRaw_23(self: COpaquePointer?, a0: Double): Int = method(self, 23).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIWICDevelopRaw_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDevelopRaw_25(self: COpaquePointer?, a0: Double): Int = method(self, 25).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIWICDevelopRaw_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDevelopRaw_27(self: COpaquePointer?, a0: Double): Int = method(self, 27).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIWICDevelopRaw_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDevelopRaw_29(self: COpaquePointer?, a0: Double): Int = method(self, 29).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIWICDevelopRaw_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDevelopRaw_31(self: COpaquePointer?, a0: Double): Int = method(self, 31).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIWICDevelopRaw_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDevelopRaw_33(self: COpaquePointer?, a0: Double): Int = method(self, 33).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIWICDevelopRaw_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDevelopRaw_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDevelopRaw_36(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWICDevelopRaw_37(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICDevelopRaw_38(self: COpaquePointer?, a0: Double): Int = method(self, 38).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIWICDevelopRaw_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDevelopRaw_40(self: COpaquePointer?, a0: Int): Int = method(self, 40).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWICDevelopRaw_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDevelopRaw_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICDevelopRaw(ptr: COpaquePointer) : IWICBitmapFrameDecode(ptr) {
    fun QueryRawCapabilitiesInfo(pInfo: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_11(ptr, pInfo))
    fun QueryRawCapabilitiesInfo(pInfo: CValuesRef<*>?): Int = memScoped { QueryRawCapabilitiesInfo(pInfo?.getPointer(this)) }
    fun LoadParameterSet(ParameterSet: Int): Int = checkHresult(abiIWICDevelopRaw_12(ptr, ParameterSet))
    fun GetCurrentParameterSet(ppCurrentParameterSet: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_13(ptr, ppCurrentParameterSet))
    fun GetCurrentParameterSet(ppCurrentParameterSet: CValuesRef<*>?): Int = memScoped { GetCurrentParameterSet(ppCurrentParameterSet?.getPointer(this)) }
    fun SetExposureCompensation(ev: Double): Int = checkHresult(abiIWICDevelopRaw_14(ptr, ev))
    fun GetExposureCompensation(pEV: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_15(ptr, pEV))
    fun GetExposureCompensation(pEV: CValuesRef<*>?): Int = memScoped { GetExposureCompensation(pEV?.getPointer(this)) }
    fun SetWhitePointRGB(Red: UInt, Green: UInt, Blue: UInt): Int = checkHresult(abiIWICDevelopRaw_16(ptr, Red, Green, Blue))
    fun GetWhitePointRGB(pRed: CPointer<*>?, pGreen: CPointer<*>?, pBlue: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_17(ptr, pRed, pGreen, pBlue))
    fun GetWhitePointRGB(pRed: CValuesRef<*>?, pGreen: CValuesRef<*>?, pBlue: CValuesRef<*>?): Int = memScoped { GetWhitePointRGB(pRed?.getPointer(this), pGreen?.getPointer(this), pBlue?.getPointer(this)) }
    fun SetNamedWhitePoint(WhitePoint: Int): Int = checkHresult(abiIWICDevelopRaw_18(ptr, WhitePoint))
    fun GetNamedWhitePoint(pWhitePoint: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_19(ptr, pWhitePoint))
    fun GetNamedWhitePoint(pWhitePoint: CValuesRef<*>?): Int = memScoped { GetNamedWhitePoint(pWhitePoint?.getPointer(this)) }
    fun SetWhitePointKelvin(WhitePointKelvin: UInt): Int = checkHresult(abiIWICDevelopRaw_20(ptr, WhitePointKelvin))
    fun GetWhitePointKelvin(pWhitePointKelvin: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_21(ptr, pWhitePointKelvin))
    fun GetWhitePointKelvin(pWhitePointKelvin: CValuesRef<*>?): Int = memScoped { GetWhitePointKelvin(pWhitePointKelvin?.getPointer(this)) }
    fun GetKelvinRangeInfo(pMinKelvinTemp: CPointer<*>?, pMaxKelvinTemp: CPointer<*>?, pKelvinTempStepValue: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_22(ptr, pMinKelvinTemp, pMaxKelvinTemp, pKelvinTempStepValue))
    fun GetKelvinRangeInfo(pMinKelvinTemp: CValuesRef<*>?, pMaxKelvinTemp: CValuesRef<*>?, pKelvinTempStepValue: CValuesRef<*>?): Int = memScoped { GetKelvinRangeInfo(pMinKelvinTemp?.getPointer(this), pMaxKelvinTemp?.getPointer(this), pKelvinTempStepValue?.getPointer(this)) }
    fun SetContrast(Contrast: Double): Int = checkHresult(abiIWICDevelopRaw_23(ptr, Contrast))
    fun GetContrast(pContrast: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_24(ptr, pContrast))
    fun GetContrast(pContrast: CValuesRef<*>?): Int = memScoped { GetContrast(pContrast?.getPointer(this)) }
    fun SetGamma(Gamma: Double): Int = checkHresult(abiIWICDevelopRaw_25(ptr, Gamma))
    fun GetGamma(pGamma: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_26(ptr, pGamma))
    fun GetGamma(pGamma: CValuesRef<*>?): Int = memScoped { GetGamma(pGamma?.getPointer(this)) }
    fun SetSharpness(Sharpness: Double): Int = checkHresult(abiIWICDevelopRaw_27(ptr, Sharpness))
    fun GetSharpness(pSharpness: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_28(ptr, pSharpness))
    fun GetSharpness(pSharpness: CValuesRef<*>?): Int = memScoped { GetSharpness(pSharpness?.getPointer(this)) }
    fun SetSaturation(Saturation: Double): Int = checkHresult(abiIWICDevelopRaw_29(ptr, Saturation))
    fun GetSaturation(pSaturation: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_30(ptr, pSaturation))
    fun GetSaturation(pSaturation: CValuesRef<*>?): Int = memScoped { GetSaturation(pSaturation?.getPointer(this)) }
    fun SetTint(Tint: Double): Int = checkHresult(abiIWICDevelopRaw_31(ptr, Tint))
    fun GetTint(pTint: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_32(ptr, pTint))
    fun GetTint(pTint: CValuesRef<*>?): Int = memScoped { GetTint(pTint?.getPointer(this)) }
    fun SetNoiseReduction(NoiseReduction: Double): Int = checkHresult(abiIWICDevelopRaw_33(ptr, NoiseReduction))
    fun GetNoiseReduction(pNoiseReduction: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_34(ptr, pNoiseReduction))
    fun GetNoiseReduction(pNoiseReduction: CValuesRef<*>?): Int = memScoped { GetNoiseReduction(pNoiseReduction?.getPointer(this)) }
    fun SetDestinationColorContext(pColorContext: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_35(ptr, pColorContext))
    fun SetDestinationColorContext(pColorContext: CValuesRef<*>?): Int = memScoped { SetDestinationColorContext(pColorContext?.getPointer(this)) }
    fun SetToneCurve(cbToneCurveSize: UInt, pToneCurve: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_36(ptr, cbToneCurveSize, pToneCurve))
    fun SetToneCurve(cbToneCurveSize: UInt, pToneCurve: CValuesRef<*>?): Int = memScoped { SetToneCurve(cbToneCurveSize, pToneCurve?.getPointer(this)) }
    fun GetToneCurve(cbToneCurveBufferSize: UInt, pToneCurve: CPointer<*>?, pcbActualToneCurveBufferSize: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_37(ptr, cbToneCurveBufferSize, pToneCurve, pcbActualToneCurveBufferSize))
    fun GetToneCurve(cbToneCurveBufferSize: UInt, pToneCurve: CValuesRef<*>?, pcbActualToneCurveBufferSize: CValuesRef<*>?): Int = memScoped { GetToneCurve(cbToneCurveBufferSize, pToneCurve?.getPointer(this), pcbActualToneCurveBufferSize?.getPointer(this)) }
    fun SetRotation(Rotation: Double): Int = checkHresult(abiIWICDevelopRaw_38(ptr, Rotation))
    fun GetRotation(pRotation: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_39(ptr, pRotation))
    fun GetRotation(pRotation: CValuesRef<*>?): Int = memScoped { GetRotation(pRotation?.getPointer(this)) }
    fun SetRenderMode(RenderMode: Int): Int = checkHresult(abiIWICDevelopRaw_40(ptr, RenderMode))
    fun GetRenderMode(pRenderMode: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_41(ptr, pRenderMode))
    fun GetRenderMode(pRenderMode: CValuesRef<*>?): Int = memScoped { GetRenderMode(pRenderMode?.getPointer(this)) }
    fun SetNotificationCallback(pCallback: CPointer<*>?): Int = checkHresult(abiIWICDevelopRaw_42(ptr, pCallback))
    fun SetNotificationCallback(pCallback: CValuesRef<*>?): Int = memScoped { SetNotificationCallback(pCallback?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbec5e44u, 0xf7beu, 0x4b65u, 0xb7f8c0c81fef026duL)
    }
}

interface IWICDevelopRawImpl : IWICBitmapFrameDecodeImpl {
    fun QueryRawCapabilitiesInfo(pInfo: COpaquePointer?): Int
    fun LoadParameterSet(ParameterSet: Int): Int
    fun GetCurrentParameterSet(ppCurrentParameterSet: COpaquePointer?): Int
    fun SetExposureCompensation(ev: Double): Int
    fun GetExposureCompensation(pEV: COpaquePointer?): Int
    fun SetWhitePointRGB(Red: UInt, Green: UInt, Blue: UInt): Int
    fun GetWhitePointRGB(pRed: COpaquePointer?, pGreen: COpaquePointer?, pBlue: COpaquePointer?): Int
    fun SetNamedWhitePoint(WhitePoint: Int): Int
    fun GetNamedWhitePoint(pWhitePoint: COpaquePointer?): Int
    fun SetWhitePointKelvin(WhitePointKelvin: UInt): Int
    fun GetWhitePointKelvin(pWhitePointKelvin: COpaquePointer?): Int
    fun GetKelvinRangeInfo(pMinKelvinTemp: COpaquePointer?, pMaxKelvinTemp: COpaquePointer?, pKelvinTempStepValue: COpaquePointer?): Int
    fun SetContrast(Contrast: Double): Int
    fun GetContrast(pContrast: COpaquePointer?): Int
    fun SetGamma(Gamma: Double): Int
    fun GetGamma(pGamma: COpaquePointer?): Int
    fun SetSharpness(Sharpness: Double): Int
    fun GetSharpness(pSharpness: COpaquePointer?): Int
    fun SetSaturation(Saturation: Double): Int
    fun GetSaturation(pSaturation: COpaquePointer?): Int
    fun SetTint(Tint: Double): Int
    fun GetTint(pTint: COpaquePointer?): Int
    fun SetNoiseReduction(NoiseReduction: Double): Int
    fun GetNoiseReduction(pNoiseReduction: COpaquePointer?): Int
    fun SetDestinationColorContext(pColorContext: COpaquePointer?): Int
    fun SetToneCurve(cbToneCurveSize: UInt, pToneCurve: COpaquePointer?): Int
    fun GetToneCurve(cbToneCurveBufferSize: UInt, pToneCurve: COpaquePointer?, pcbActualToneCurveBufferSize: COpaquePointer?): Int
    fun SetRotation(Rotation: Double): Int
    fun GetRotation(pRotation: COpaquePointer?): Int
    fun SetRenderMode(RenderMode: Int): Int
    fun GetRenderMode(pRenderMode: COpaquePointer?): Int
    fun SetNotificationCallback(pCallback: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbec5e44u, 0xf7beu, 0x4b65u, 0xb7f8c0c81fef026duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfbec5e44u, 0xf7beu, 0x4b65u, 0xb7f8c0c81fef026duL), guidOf(0x3b16811bu, 0x6a43u, 0x4ec9u, 0xa8133d930c13b940uL), guidOf(0x120u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetPixelFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetResolution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).CopyPalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).CopyPixels(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetMetadataQueryReader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetColorContexts(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetThumbnail(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).QueryRawCapabilitiesInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWICDevelopRawImpl).LoadParameterSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetCurrentParameterSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IWICDevelopRawImpl).SetExposureCompensation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetExposureCompensation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IWICDevelopRawImpl).SetWhitePointRGB(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetWhitePointRGB(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWICDevelopRawImpl).SetNamedWhitePoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetNamedWhitePoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWICDevelopRawImpl).SetWhitePointKelvin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetWhitePointKelvin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetKelvinRangeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IWICDevelopRawImpl).SetContrast(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetContrast(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IWICDevelopRawImpl).SetGamma(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetGamma(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IWICDevelopRawImpl).SetSharpness(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetSharpness(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IWICDevelopRawImpl).SetSaturation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetSaturation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IWICDevelopRawImpl).SetTint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetTint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IWICDevelopRawImpl).SetNoiseReduction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetNoiseReduction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).SetDestinationColorContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).SetToneCurve(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetToneCurve(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IWICDevelopRawImpl).SetRotation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetRotation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWICDevelopRawImpl).SetRenderMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).GetRenderMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDevelopRawImpl).SetNotificationCallback(a0) } },
            ))
        }
    }
}

private fun abiIWICDevelopRawNotificationCallback_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWICDevelopRawNotificationCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Notify(NotificationMask: UInt): Int = checkHresult(abiIWICDevelopRawNotificationCallback_3(ptr, NotificationMask))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95c75a6eu, 0x3e8cu, 0x4ec2u, 0x85a8aebcc551e59buL)
    }
}

interface IWICDevelopRawNotificationCallbackImpl {
    fun Notify(NotificationMask: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95c75a6eu, 0x3e8cu, 0x4ec2u, 0x85a8aebcc551e59buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x95c75a6eu, 0x3e8cu, 0x4ec2u, 0x85a8aebcc551e59buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWICDevelopRawNotificationCallbackImpl).Notify(a0) } },
            ))
        }
    }
}

private fun abiIWICDisplayAdaptationControl_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICDisplayAdaptationControl_4(self: COpaquePointer?, a0: Float): Int = method(self, 4).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIWICDisplayAdaptationControl_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICDisplayAdaptationControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DoesSupportChangingMaxLuminance(pguidDstFormat: CPointer<*>?, pfIsSupported: CPointer<*>?): Int = checkHresult(abiIWICDisplayAdaptationControl_3(ptr, pguidDstFormat, pfIsSupported))
    fun DoesSupportChangingMaxLuminance(pguidDstFormat: CValuesRef<*>?, pfIsSupported: CValuesRef<*>?): Int = memScoped { DoesSupportChangingMaxLuminance(pguidDstFormat?.getPointer(this), pfIsSupported?.getPointer(this)) }
    fun SetDisplayMaxLuminance(fLuminanceInNits: Float): Int = checkHresult(abiIWICDisplayAdaptationControl_4(ptr, fLuminanceInNits))
    fun GetDisplayMaxLuminance(pfLuminanceInNits: CPointer<*>?): Int = checkHresult(abiIWICDisplayAdaptationControl_5(ptr, pfLuminanceInNits))
    fun GetDisplayMaxLuminance(pfLuminanceInNits: CValuesRef<*>?): Int = memScoped { GetDisplayMaxLuminance(pfLuminanceInNits?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde9d91d2u, 0x70b4u, 0x4f41u, 0x836c25fcd39626d3uL)
    }
}

interface IWICDisplayAdaptationControlImpl {
    fun DoesSupportChangingMaxLuminance(pguidDstFormat: COpaquePointer?, pfIsSupported: COpaquePointer?): Int
    fun SetDisplayMaxLuminance(fLuminanceInNits: Float): Int
    fun GetDisplayMaxLuminance(pfLuminanceInNits: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde9d91d2u, 0x70b4u, 0x4f41u, 0x836c25fcd39626d3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xde9d91d2u, 0x70b4u, 0x4f41u, 0x836c25fcd39626d3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICDisplayAdaptationControlImpl).DoesSupportChangingMaxLuminance(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IWICDisplayAdaptationControlImpl).SetDisplayMaxLuminance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDisplayAdaptationControlImpl).GetDisplayMaxLuminance(a0) } },
            ))
        }
    }
}

private fun abiIWICDisplayAdaptationControl2_6(self: COpaquePointer?, a0: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIWICDisplayAdaptationControl2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDisplayAdaptationControl2_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWICDisplayAdaptationControl2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICDisplayAdaptationControl2_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IWICDisplayAdaptationControl2(ptr: COpaquePointer) : IWICDisplayAdaptationControl(ptr) {
    fun SetSdrWhiteLevel(fWhiteLevelInNits: Float): Int = checkHresult(abiIWICDisplayAdaptationControl2_6(ptr, fWhiteLevelInNits))
    fun GetSdrWhiteLevel(pfWhiteLevelInNits: CPointer<*>?): Int = checkHresult(abiIWICDisplayAdaptationControl2_7(ptr, pfWhiteLevelInNits))
    fun GetSdrWhiteLevel(pfWhiteLevelInNits: CValuesRef<*>?): Int = memScoped { GetSdrWhiteLevel(pfWhiteLevelInNits?.getPointer(this)) }
    fun SetToneMappingMode(mode: Int): Int = checkHresult(abiIWICDisplayAdaptationControl2_8(ptr, mode))
    fun GetToneMappingMode(mode: CPointer<*>?): Int = checkHresult(abiIWICDisplayAdaptationControl2_9(ptr, mode))
    fun GetToneMappingMode(mode: CValuesRef<*>?): Int = memScoped { GetToneMappingMode(mode?.getPointer(this)) }
    fun DoesSupportToneMappingMode(mode: Int, pfIsSupported: CPointer<*>?): Int = checkHresult(abiIWICDisplayAdaptationControl2_10(ptr, mode, pfIsSupported))
    fun DoesSupportToneMappingMode(mode: Int, pfIsSupported: CValuesRef<*>?): Int = memScoped { DoesSupportToneMappingMode(mode, pfIsSupported?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7508d29u, 0x3ab7u, 0x447eu, 0xa6764d80d7de726buL)
    }
}

interface IWICDisplayAdaptationControl2Impl : IWICDisplayAdaptationControlImpl {
    fun SetSdrWhiteLevel(fWhiteLevelInNits: Float): Int
    fun GetSdrWhiteLevel(pfWhiteLevelInNits: COpaquePointer?): Int
    fun SetToneMappingMode(mode: Int): Int
    fun GetToneMappingMode(mode: COpaquePointer?): Int
    fun DoesSupportToneMappingMode(mode: Int, pfIsSupported: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7508d29u, 0x3ab7u, 0x447eu, 0xa6764d80d7de726buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd7508d29u, 0x3ab7u, 0x447eu, 0xa6764d80d7de726buL), guidOf(0xde9d91d2u, 0x70b4u, 0x4f41u, 0x836c25fcd39626d3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICDisplayAdaptationControl2Impl).DoesSupportChangingMaxLuminance(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IWICDisplayAdaptationControl2Impl).SetDisplayMaxLuminance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDisplayAdaptationControl2Impl).GetDisplayMaxLuminance(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IWICDisplayAdaptationControl2Impl).SetSdrWhiteLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDisplayAdaptationControl2Impl).GetSdrWhiteLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWICDisplayAdaptationControl2Impl).SetToneMappingMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICDisplayAdaptationControl2Impl).GetToneMappingMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWICDisplayAdaptationControl2Impl).DoesSupportToneMappingMode(a0, a1) } },
            ))
        }
    }
}

private fun abiIWICEnumMetadataItem_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiIWICEnumMetadataItem_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWICEnumMetadataItem_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWICEnumMetadataItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICEnumMetadataItem(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgeltSchema: CPointer<*>?, rgeltId: CPointer<*>?, rgeltValue: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIWICEnumMetadataItem_3(ptr, celt, rgeltSchema, rgeltId, rgeltValue, pceltFetched))
    fun Next(celt: UInt, rgeltSchema: CValuesRef<*>?, rgeltId: CValuesRef<*>?, rgeltValue: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgeltSchema?.getPointer(this), rgeltId?.getPointer(this), rgeltValue?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIWICEnumMetadataItem_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIWICEnumMetadataItem_5(ptr))
    fun Clone(ppIEnumMetadataItem: CPointer<*>?): Int = checkHresult(abiIWICEnumMetadataItem_6(ptr, ppIEnumMetadataItem))
    fun Clone(ppIEnumMetadataItem: CValuesRef<*>?): Int = memScoped { Clone(ppIEnumMetadataItem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc2bb46du, 0x3f07u, 0x481eu, 0x8625220c4aedbb33uL)
    }
}

interface IWICEnumMetadataItemImpl {
    fun Next(celt: UInt, rgeltSchema: COpaquePointer?, rgeltId: COpaquePointer?, rgeltValue: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppIEnumMetadataItem: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc2bb46du, 0x3f07u, 0x481eu, 0x8625220c4aedbb33uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdc2bb46du, 0x3f07u, 0x481eu, 0x8625220c4aedbb33uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWICEnumMetadataItemImpl).Next(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWICEnumMetadataItemImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWICEnumMetadataItemImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICEnumMetadataItemImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIWICFastMetadataEncoder_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWICFastMetadataEncoder_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICFastMetadataEncoder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Commit(): Int = checkHresult(abiIWICFastMetadataEncoder_3(ptr))
    fun GetMetadataQueryWriter(ppIMetadataQueryWriter: CPointer<*>?): Int = checkHresult(abiIWICFastMetadataEncoder_4(ptr, ppIMetadataQueryWriter))
    fun GetMetadataQueryWriter(ppIMetadataQueryWriter: CValuesRef<*>?): Int = memScoped { GetMetadataQueryWriter(ppIMetadataQueryWriter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb84e2c09u, 0x78c9u, 0x4ac4u, 0x8bd3524ae1663a2fuL)
    }
}

interface IWICFastMetadataEncoderImpl {
    fun Commit(): Int
    fun GetMetadataQueryWriter(ppIMetadataQueryWriter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb84e2c09u, 0x78c9u, 0x4ac4u, 0x8bd3524ae1663a2fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb84e2c09u, 0x78c9u, 0x4ac4u, 0x8bd3524ae1663a2fuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWICFastMetadataEncoderImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICFastMetadataEncoderImpl).GetMetadataQueryWriter(a0) } },
            ))
        }
    }
}

private fun abiIWICFormatConverter_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: Double, a5: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long, Double, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), a4, a5)

private fun abiIWICFormatConverter_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IWICFormatConverter(ptr: COpaquePointer) : IWICBitmapSource(ptr) {
    fun Initialize(pISource: CPointer<*>?, dstFormat: CPointer<*>?, dither: Int, pIPalette: CPointer<*>?, alphaThresholdPercent: Double, paletteTranslate: Int): Int = checkHresult(abiIWICFormatConverter_8(ptr, pISource, dstFormat, dither, pIPalette, alphaThresholdPercent, paletteTranslate))
    fun Initialize(pISource: CValuesRef<*>?, dstFormat: CValuesRef<*>?, dither: Int, pIPalette: CValuesRef<*>?, alphaThresholdPercent: Double, paletteTranslate: Int): Int = memScoped { Initialize(pISource?.getPointer(this), dstFormat?.getPointer(this), dither, pIPalette?.getPointer(this), alphaThresholdPercent, paletteTranslate) }
    fun CanConvert(srcPixelFormat: CPointer<*>?, dstPixelFormat: CPointer<*>?, pfCanConvert: CPointer<*>?): Int = checkHresult(abiIWICFormatConverter_9(ptr, srcPixelFormat, dstPixelFormat, pfCanConvert))
    fun CanConvert(srcPixelFormat: CValuesRef<*>?, dstPixelFormat: CValuesRef<*>?, pfCanConvert: CValuesRef<*>?): Int = memScoped { CanConvert(srcPixelFormat?.getPointer(this), dstPixelFormat?.getPointer(this), pfCanConvert?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x301u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)
    }
}

interface IWICFormatConverterImpl : IWICBitmapSourceImpl {
    fun Initialize(pISource: COpaquePointer?, dstFormat: COpaquePointer?, dither: Int, pIPalette: COpaquePointer?, alphaThresholdPercent: Double, paletteTranslate: Int): Int
    fun CanConvert(srcPixelFormat: COpaquePointer?, dstPixelFormat: COpaquePointer?, pfCanConvert: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x301u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x301u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL), guidOf(0x120u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICFormatConverterImpl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICFormatConverterImpl).GetPixelFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICFormatConverterImpl).GetResolution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICFormatConverterImpl).CopyPalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWICFormatConverterImpl).CopyPixels(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: Double, a5: Int -> implemented(self) { (it as IWICFormatConverterImpl).Initialize(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICFormatConverterImpl).CanConvert(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWICFormatConverterInfo_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICFormatConverterInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICFormatConverterInfo(ptr: COpaquePointer) : IWICComponentInfo(ptr) {
    fun GetPixelFormats(cFormats: UInt, pPixelFormatGUIDs: CPointer<*>?, pcActual: CPointer<*>?): Int = checkHresult(abiIWICFormatConverterInfo_11(ptr, cFormats, pPixelFormatGUIDs, pcActual))
    fun GetPixelFormats(cFormats: UInt, pPixelFormatGUIDs: CValuesRef<*>?, pcActual: CValuesRef<*>?): Int = memScoped { GetPixelFormats(cFormats, pPixelFormatGUIDs?.getPointer(this), pcActual?.getPointer(this)) }
    fun CreateInstance(ppIConverter: CPointer<*>?): Int = checkHresult(abiIWICFormatConverterInfo_12(ptr, ppIConverter))
    fun CreateInstance(ppIConverter: CValuesRef<*>?): Int = memScoped { CreateInstance(ppIConverter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f34fb65u, 0x13f4u, 0x4f15u, 0xbc573726b5e53d9fuL)
    }
}

interface IWICFormatConverterInfoImpl : IWICComponentInfoImpl {
    fun GetPixelFormats(cFormats: UInt, pPixelFormatGUIDs: COpaquePointer?, pcActual: COpaquePointer?): Int
    fun CreateInstance(ppIConverter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f34fb65u, 0x13f4u, 0x4f15u, 0xbc573726b5e53d9fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9f34fb65u, 0x13f4u, 0x4f15u, 0xbc573726b5e53d9fuL), guidOf(0x23bc3f0au, 0x698bu, 0x4357u, 0x886bf24d50671334uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICFormatConverterInfoImpl).GetComponentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICFormatConverterInfoImpl).GetCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICFormatConverterInfoImpl).GetSigningStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICFormatConverterInfoImpl).GetAuthor(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICFormatConverterInfoImpl).GetVendorGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICFormatConverterInfoImpl).GetVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICFormatConverterInfoImpl).GetSpecVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICFormatConverterInfoImpl).GetFriendlyName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICFormatConverterInfoImpl).GetPixelFormats(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICFormatConverterInfoImpl).CreateInstance(a0) } },
            ))
        }
    }
}

private fun abiIWICImagingFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3, address(a4))

private fun abiIWICImagingFactory_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIWICImagingFactory_5(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), a2, address(a3))

private fun abiIWICImagingFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICImagingFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWICImagingFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWICImagingFactory_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICImagingFactory_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICImagingFactory_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICImagingFactory_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICImagingFactory_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICImagingFactory_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICImagingFactory_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICImagingFactory_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICImagingFactory_17(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3, address(a4))

private fun abiIWICImagingFactory_18(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIWICImagingFactory_19(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt, a4: UInt, a5: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), a4.toInt(), address(a5))

private fun abiIWICImagingFactory_20(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt(), a4.toInt(), address(a5), address(a6))

private fun abiIWICImagingFactory_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIWICImagingFactory_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICImagingFactory_23(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIWICImagingFactory_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICImagingFactory_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICImagingFactory_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWICImagingFactory_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IWICImagingFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateDecoderFromFilename(wzFilename: CPointer<*>?, pguidVendor: CPointer<*>?, dwDesiredAccess: UInt, metadataOptions: Int, ppIDecoder: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_3(ptr, wzFilename, pguidVendor, dwDesiredAccess, metadataOptions, ppIDecoder))
    fun CreateDecoderFromFilename(wzFilename: CValuesRef<*>?, pguidVendor: CValuesRef<*>?, dwDesiredAccess: UInt, metadataOptions: Int, ppIDecoder: CValuesRef<*>?): Int = memScoped { CreateDecoderFromFilename(wzFilename?.getPointer(this), pguidVendor?.getPointer(this), dwDesiredAccess, metadataOptions, ppIDecoder?.getPointer(this)) }
    fun CreateDecoderFromStream(pIStream: CPointer<*>?, pguidVendor: CPointer<*>?, metadataOptions: Int, ppIDecoder: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_4(ptr, pIStream, pguidVendor, metadataOptions, ppIDecoder))
    fun CreateDecoderFromStream(pIStream: CValuesRef<*>?, pguidVendor: CValuesRef<*>?, metadataOptions: Int, ppIDecoder: CValuesRef<*>?): Int = memScoped { CreateDecoderFromStream(pIStream?.getPointer(this), pguidVendor?.getPointer(this), metadataOptions, ppIDecoder?.getPointer(this)) }
    fun CreateDecoderFromFileHandle(hFile: ULong, pguidVendor: CPointer<*>?, metadataOptions: Int, ppIDecoder: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_5(ptr, hFile, pguidVendor, metadataOptions, ppIDecoder))
    fun CreateDecoderFromFileHandle(hFile: ULong, pguidVendor: CValuesRef<*>?, metadataOptions: Int, ppIDecoder: CValuesRef<*>?): Int = memScoped { CreateDecoderFromFileHandle(hFile, pguidVendor?.getPointer(this), metadataOptions, ppIDecoder?.getPointer(this)) }
    fun CreateComponentInfo(clsidComponent: CPointer<*>?, ppIInfo: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_6(ptr, clsidComponent, ppIInfo))
    fun CreateComponentInfo(clsidComponent: CValuesRef<*>?, ppIInfo: CValuesRef<*>?): Int = memScoped { CreateComponentInfo(clsidComponent?.getPointer(this), ppIInfo?.getPointer(this)) }
    fun CreateDecoder(guidContainerFormat: CPointer<*>?, pguidVendor: CPointer<*>?, ppIDecoder: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_7(ptr, guidContainerFormat, pguidVendor, ppIDecoder))
    fun CreateDecoder(guidContainerFormat: CValuesRef<*>?, pguidVendor: CValuesRef<*>?, ppIDecoder: CValuesRef<*>?): Int = memScoped { CreateDecoder(guidContainerFormat?.getPointer(this), pguidVendor?.getPointer(this), ppIDecoder?.getPointer(this)) }
    fun CreateEncoder(guidContainerFormat: CPointer<*>?, pguidVendor: CPointer<*>?, ppIEncoder: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_8(ptr, guidContainerFormat, pguidVendor, ppIEncoder))
    fun CreateEncoder(guidContainerFormat: CValuesRef<*>?, pguidVendor: CValuesRef<*>?, ppIEncoder: CValuesRef<*>?): Int = memScoped { CreateEncoder(guidContainerFormat?.getPointer(this), pguidVendor?.getPointer(this), ppIEncoder?.getPointer(this)) }
    fun CreatePalette(ppIPalette: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_9(ptr, ppIPalette))
    fun CreatePalette(ppIPalette: CValuesRef<*>?): Int = memScoped { CreatePalette(ppIPalette?.getPointer(this)) }
    fun CreateFormatConverter(ppIFormatConverter: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_10(ptr, ppIFormatConverter))
    fun CreateFormatConverter(ppIFormatConverter: CValuesRef<*>?): Int = memScoped { CreateFormatConverter(ppIFormatConverter?.getPointer(this)) }
    fun CreateBitmapScaler(ppIBitmapScaler: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_11(ptr, ppIBitmapScaler))
    fun CreateBitmapScaler(ppIBitmapScaler: CValuesRef<*>?): Int = memScoped { CreateBitmapScaler(ppIBitmapScaler?.getPointer(this)) }
    fun CreateBitmapClipper(ppIBitmapClipper: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_12(ptr, ppIBitmapClipper))
    fun CreateBitmapClipper(ppIBitmapClipper: CValuesRef<*>?): Int = memScoped { CreateBitmapClipper(ppIBitmapClipper?.getPointer(this)) }
    fun CreateBitmapFlipRotator(ppIBitmapFlipRotator: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_13(ptr, ppIBitmapFlipRotator))
    fun CreateBitmapFlipRotator(ppIBitmapFlipRotator: CValuesRef<*>?): Int = memScoped { CreateBitmapFlipRotator(ppIBitmapFlipRotator?.getPointer(this)) }
    fun CreateStream(ppIWICStream: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_14(ptr, ppIWICStream))
    fun CreateStream(ppIWICStream: CValuesRef<*>?): Int = memScoped { CreateStream(ppIWICStream?.getPointer(this)) }
    fun CreateColorContext(ppIWICColorContext: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_15(ptr, ppIWICColorContext))
    fun CreateColorContext(ppIWICColorContext: CValuesRef<*>?): Int = memScoped { CreateColorContext(ppIWICColorContext?.getPointer(this)) }
    fun CreateColorTransformer(ppIWICColorTransform: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_16(ptr, ppIWICColorTransform))
    fun CreateColorTransformer(ppIWICColorTransform: CValuesRef<*>?): Int = memScoped { CreateColorTransformer(ppIWICColorTransform?.getPointer(this)) }
    fun CreateBitmap(uiWidth: UInt, uiHeight: UInt, pixelFormat: CPointer<*>?, option: Int, ppIBitmap: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_17(ptr, uiWidth, uiHeight, pixelFormat, option, ppIBitmap))
    fun CreateBitmap(uiWidth: UInt, uiHeight: UInt, pixelFormat: CValuesRef<*>?, option: Int, ppIBitmap: CValuesRef<*>?): Int = memScoped { CreateBitmap(uiWidth, uiHeight, pixelFormat?.getPointer(this), option, ppIBitmap?.getPointer(this)) }
    fun CreateBitmapFromSource(pIBitmapSource: CPointer<*>?, option: Int, ppIBitmap: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_18(ptr, pIBitmapSource, option, ppIBitmap))
    fun CreateBitmapFromSource(pIBitmapSource: CValuesRef<*>?, option: Int, ppIBitmap: CValuesRef<*>?): Int = memScoped { CreateBitmapFromSource(pIBitmapSource?.getPointer(this), option, ppIBitmap?.getPointer(this)) }
    fun CreateBitmapFromSourceRect(pIBitmapSource: CPointer<*>?, x: UInt, y: UInt, width: UInt, height: UInt, ppIBitmap: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_19(ptr, pIBitmapSource, x, y, width, height, ppIBitmap))
    fun CreateBitmapFromSourceRect(pIBitmapSource: CValuesRef<*>?, x: UInt, y: UInt, width: UInt, height: UInt, ppIBitmap: CValuesRef<*>?): Int = memScoped { CreateBitmapFromSourceRect(pIBitmapSource?.getPointer(this), x, y, width, height, ppIBitmap?.getPointer(this)) }
    fun CreateBitmapFromMemory(uiWidth: UInt, uiHeight: UInt, pixelFormat: CPointer<*>?, cbStride: UInt, cbBufferSize: UInt, pbBuffer: CPointer<*>?, ppIBitmap: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_20(ptr, uiWidth, uiHeight, pixelFormat, cbStride, cbBufferSize, pbBuffer, ppIBitmap))
    fun CreateBitmapFromMemory(uiWidth: UInt, uiHeight: UInt, pixelFormat: CValuesRef<*>?, cbStride: UInt, cbBufferSize: UInt, pbBuffer: CValuesRef<*>?, ppIBitmap: CValuesRef<*>?): Int = memScoped { CreateBitmapFromMemory(uiWidth, uiHeight, pixelFormat?.getPointer(this), cbStride, cbBufferSize, pbBuffer?.getPointer(this), ppIBitmap?.getPointer(this)) }
    fun CreateBitmapFromHBITMAP(hBitmap: CPointer<*>?, hPalette: CPointer<*>?, options: Int, ppIBitmap: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_21(ptr, hBitmap, hPalette, options, ppIBitmap))
    fun CreateBitmapFromHBITMAP(hBitmap: CValuesRef<*>?, hPalette: CValuesRef<*>?, options: Int, ppIBitmap: CValuesRef<*>?): Int = memScoped { CreateBitmapFromHBITMAP(hBitmap?.getPointer(this), hPalette?.getPointer(this), options, ppIBitmap?.getPointer(this)) }
    fun CreateBitmapFromHICON(hIcon: CPointer<*>?, ppIBitmap: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_22(ptr, hIcon, ppIBitmap))
    fun CreateBitmapFromHICON(hIcon: CValuesRef<*>?, ppIBitmap: CValuesRef<*>?): Int = memScoped { CreateBitmapFromHICON(hIcon?.getPointer(this), ppIBitmap?.getPointer(this)) }
    fun CreateComponentEnumerator(componentTypes: UInt, options: UInt, ppIEnumUnknown: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_23(ptr, componentTypes, options, ppIEnumUnknown))
    fun CreateComponentEnumerator(componentTypes: UInt, options: UInt, ppIEnumUnknown: CValuesRef<*>?): Int = memScoped { CreateComponentEnumerator(componentTypes, options, ppIEnumUnknown?.getPointer(this)) }
    fun CreateFastMetadataEncoderFromDecoder(pIDecoder: CPointer<*>?, ppIFastEncoder: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_24(ptr, pIDecoder, ppIFastEncoder))
    fun CreateFastMetadataEncoderFromDecoder(pIDecoder: CValuesRef<*>?, ppIFastEncoder: CValuesRef<*>?): Int = memScoped { CreateFastMetadataEncoderFromDecoder(pIDecoder?.getPointer(this), ppIFastEncoder?.getPointer(this)) }
    fun CreateFastMetadataEncoderFromFrameDecode(pIFrameDecoder: CPointer<*>?, ppIFastEncoder: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_25(ptr, pIFrameDecoder, ppIFastEncoder))
    fun CreateFastMetadataEncoderFromFrameDecode(pIFrameDecoder: CValuesRef<*>?, ppIFastEncoder: CValuesRef<*>?): Int = memScoped { CreateFastMetadataEncoderFromFrameDecode(pIFrameDecoder?.getPointer(this), ppIFastEncoder?.getPointer(this)) }
    fun CreateQueryWriter(guidMetadataFormat: CPointer<*>?, pguidVendor: CPointer<*>?, ppIQueryWriter: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_26(ptr, guidMetadataFormat, pguidVendor, ppIQueryWriter))
    fun CreateQueryWriter(guidMetadataFormat: CValuesRef<*>?, pguidVendor: CValuesRef<*>?, ppIQueryWriter: CValuesRef<*>?): Int = memScoped { CreateQueryWriter(guidMetadataFormat?.getPointer(this), pguidVendor?.getPointer(this), ppIQueryWriter?.getPointer(this)) }
    fun CreateQueryWriterFromReader(pIQueryReader: CPointer<*>?, pguidVendor: CPointer<*>?, ppIQueryWriter: CPointer<*>?): Int = checkHresult(abiIWICImagingFactory_27(ptr, pIQueryReader, pguidVendor, ppIQueryWriter))
    fun CreateQueryWriterFromReader(pIQueryReader: CValuesRef<*>?, pguidVendor: CValuesRef<*>?, ppIQueryWriter: CValuesRef<*>?): Int = memScoped { CreateQueryWriterFromReader(pIQueryReader?.getPointer(this), pguidVendor?.getPointer(this), ppIQueryWriter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec5ec8a9u, 0xc395u, 0x4314u, 0x9c7754d7a935ff70uL)
    }
}

interface IWICImagingFactoryImpl {
    fun CreateDecoderFromFilename(wzFilename: COpaquePointer?, pguidVendor: COpaquePointer?, dwDesiredAccess: UInt, metadataOptions: Int, ppIDecoder: COpaquePointer?): Int
    fun CreateDecoderFromStream(pIStream: COpaquePointer?, pguidVendor: COpaquePointer?, metadataOptions: Int, ppIDecoder: COpaquePointer?): Int
    fun CreateDecoderFromFileHandle(hFile: ULong, pguidVendor: COpaquePointer?, metadataOptions: Int, ppIDecoder: COpaquePointer?): Int
    fun CreateComponentInfo(clsidComponent: COpaquePointer?, ppIInfo: COpaquePointer?): Int
    fun CreateDecoder(guidContainerFormat: COpaquePointer?, pguidVendor: COpaquePointer?, ppIDecoder: COpaquePointer?): Int
    fun CreateEncoder(guidContainerFormat: COpaquePointer?, pguidVendor: COpaquePointer?, ppIEncoder: COpaquePointer?): Int
    fun CreatePalette(ppIPalette: COpaquePointer?): Int
    fun CreateFormatConverter(ppIFormatConverter: COpaquePointer?): Int
    fun CreateBitmapScaler(ppIBitmapScaler: COpaquePointer?): Int
    fun CreateBitmapClipper(ppIBitmapClipper: COpaquePointer?): Int
    fun CreateBitmapFlipRotator(ppIBitmapFlipRotator: COpaquePointer?): Int
    fun CreateStream(ppIWICStream: COpaquePointer?): Int
    fun CreateColorContext(ppIWICColorContext: COpaquePointer?): Int
    fun CreateColorTransformer(ppIWICColorTransform: COpaquePointer?): Int
    fun CreateBitmap(uiWidth: UInt, uiHeight: UInt, pixelFormat: COpaquePointer?, option: Int, ppIBitmap: COpaquePointer?): Int
    fun CreateBitmapFromSource(pIBitmapSource: COpaquePointer?, option: Int, ppIBitmap: COpaquePointer?): Int
    fun CreateBitmapFromSourceRect(pIBitmapSource: COpaquePointer?, x: UInt, y: UInt, width: UInt, height: UInt, ppIBitmap: COpaquePointer?): Int
    fun CreateBitmapFromMemory(uiWidth: UInt, uiHeight: UInt, pixelFormat: COpaquePointer?, cbStride: UInt, cbBufferSize: UInt, pbBuffer: COpaquePointer?, ppIBitmap: COpaquePointer?): Int
    fun CreateBitmapFromHBITMAP(hBitmap: COpaquePointer?, hPalette: COpaquePointer?, options: Int, ppIBitmap: COpaquePointer?): Int
    fun CreateBitmapFromHICON(hIcon: COpaquePointer?, ppIBitmap: COpaquePointer?): Int
    fun CreateComponentEnumerator(componentTypes: UInt, options: UInt, ppIEnumUnknown: COpaquePointer?): Int
    fun CreateFastMetadataEncoderFromDecoder(pIDecoder: COpaquePointer?, ppIFastEncoder: COpaquePointer?): Int
    fun CreateFastMetadataEncoderFromFrameDecode(pIFrameDecoder: COpaquePointer?, ppIFastEncoder: COpaquePointer?): Int
    fun CreateQueryWriter(guidMetadataFormat: COpaquePointer?, pguidVendor: COpaquePointer?, ppIQueryWriter: COpaquePointer?): Int
    fun CreateQueryWriterFromReader(pIQueryReader: COpaquePointer?, pguidVendor: COpaquePointer?, ppIQueryWriter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec5ec8a9u, 0xc395u, 0x4314u, 0x9c7754d7a935ff70uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xec5ec8a9u, 0xc395u, 0x4314u, 0x9c7754d7a935ff70uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateDecoderFromFilename(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateDecoderFromStream(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateDecoderFromFileHandle(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateComponentInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateDecoder(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateEncoder(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreatePalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateFormatConverter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateBitmapScaler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateBitmapClipper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateBitmapFlipRotator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateColorContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateColorTransformer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateBitmap(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateBitmapFromSource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateBitmapFromSourceRect(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateBitmapFromMemory(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateBitmapFromHBITMAP(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateBitmapFromHICON(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateComponentEnumerator(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateFastMetadataEncoderFromDecoder(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateFastMetadataEncoderFromFrameDecode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateQueryWriter(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICImagingFactoryImpl).CreateQueryWriterFromReader(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWICJpegFrameDecode_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICJpegFrameDecode_4(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIWICJpegFrameDecode_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWICJpegFrameDecode_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIWICJpegFrameDecode_7(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIWICJpegFrameDecode_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIWICJpegFrameDecode_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICJpegFrameDecode_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWICJpegFrameDecode_11(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiIWICJpegFrameDecode_12(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

open class IWICJpegFrameDecode(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DoesSupportIndexing(pfIndexingSupported: CPointer<*>?): Int = checkHresult(abiIWICJpegFrameDecode_3(ptr, pfIndexingSupported))
    fun DoesSupportIndexing(pfIndexingSupported: CValuesRef<*>?): Int = memScoped { DoesSupportIndexing(pfIndexingSupported?.getPointer(this)) }
    fun SetIndexing(options: Int, horizontalIntervalSize: UInt): Int = checkHresult(abiIWICJpegFrameDecode_4(ptr, options, horizontalIntervalSize))
    fun ClearIndexing(): Int = checkHresult(abiIWICJpegFrameDecode_5(ptr))
    fun GetAcHuffmanTable(scanIndex: UInt, tableIndex: UInt, pAcHuffmanTable: CPointer<*>?): Int = checkHresult(abiIWICJpegFrameDecode_6(ptr, scanIndex, tableIndex, pAcHuffmanTable))
    fun GetAcHuffmanTable(scanIndex: UInt, tableIndex: UInt, pAcHuffmanTable: CValuesRef<*>?): Int = memScoped { GetAcHuffmanTable(scanIndex, tableIndex, pAcHuffmanTable?.getPointer(this)) }
    fun GetDcHuffmanTable(scanIndex: UInt, tableIndex: UInt, pDcHuffmanTable: CPointer<*>?): Int = checkHresult(abiIWICJpegFrameDecode_7(ptr, scanIndex, tableIndex, pDcHuffmanTable))
    fun GetDcHuffmanTable(scanIndex: UInt, tableIndex: UInt, pDcHuffmanTable: CValuesRef<*>?): Int = memScoped { GetDcHuffmanTable(scanIndex, tableIndex, pDcHuffmanTable?.getPointer(this)) }
    fun GetQuantizationTable(scanIndex: UInt, tableIndex: UInt, pQuantizationTable: CPointer<*>?): Int = checkHresult(abiIWICJpegFrameDecode_8(ptr, scanIndex, tableIndex, pQuantizationTable))
    fun GetQuantizationTable(scanIndex: UInt, tableIndex: UInt, pQuantizationTable: CValuesRef<*>?): Int = memScoped { GetQuantizationTable(scanIndex, tableIndex, pQuantizationTable?.getPointer(this)) }
    fun GetFrameHeader(pFrameHeader: CPointer<*>?): Int = checkHresult(abiIWICJpegFrameDecode_9(ptr, pFrameHeader))
    fun GetFrameHeader(pFrameHeader: CValuesRef<*>?): Int = memScoped { GetFrameHeader(pFrameHeader?.getPointer(this)) }
    fun GetScanHeader(scanIndex: UInt, pScanHeader: CPointer<*>?): Int = checkHresult(abiIWICJpegFrameDecode_10(ptr, scanIndex, pScanHeader))
    fun GetScanHeader(scanIndex: UInt, pScanHeader: CValuesRef<*>?): Int = memScoped { GetScanHeader(scanIndex, pScanHeader?.getPointer(this)) }
    fun CopyScan(scanIndex: UInt, scanOffset: UInt, cbScanData: UInt, pbScanData: CPointer<*>?, pcbScanDataActual: CPointer<*>?): Int = checkHresult(abiIWICJpegFrameDecode_11(ptr, scanIndex, scanOffset, cbScanData, pbScanData, pcbScanDataActual))
    fun CopyScan(scanIndex: UInt, scanOffset: UInt, cbScanData: UInt, pbScanData: CValuesRef<*>?, pcbScanDataActual: CValuesRef<*>?): Int = memScoped { CopyScan(scanIndex, scanOffset, cbScanData, pbScanData?.getPointer(this), pcbScanDataActual?.getPointer(this)) }
    fun CopyMinimalStream(streamOffset: UInt, cbStreamData: UInt, pbStreamData: CPointer<*>?, pcbStreamDataActual: CPointer<*>?): Int = checkHresult(abiIWICJpegFrameDecode_12(ptr, streamOffset, cbStreamData, pbStreamData, pcbStreamDataActual))
    fun CopyMinimalStream(streamOffset: UInt, cbStreamData: UInt, pbStreamData: CValuesRef<*>?, pcbStreamDataActual: CValuesRef<*>?): Int = memScoped { CopyMinimalStream(streamOffset, cbStreamData, pbStreamData?.getPointer(this), pcbStreamDataActual?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8939f66eu, 0xc46au, 0x4c21u, 0xa9d198b327ce1679uL)
    }
}

interface IWICJpegFrameDecodeImpl {
    fun DoesSupportIndexing(pfIndexingSupported: COpaquePointer?): Int
    fun SetIndexing(options: Int, horizontalIntervalSize: UInt): Int
    fun ClearIndexing(): Int
    fun GetAcHuffmanTable(scanIndex: UInt, tableIndex: UInt, pAcHuffmanTable: COpaquePointer?): Int
    fun GetDcHuffmanTable(scanIndex: UInt, tableIndex: UInt, pDcHuffmanTable: COpaquePointer?): Int
    fun GetQuantizationTable(scanIndex: UInt, tableIndex: UInt, pQuantizationTable: COpaquePointer?): Int
    fun GetFrameHeader(pFrameHeader: COpaquePointer?): Int
    fun GetScanHeader(scanIndex: UInt, pScanHeader: COpaquePointer?): Int
    fun CopyScan(scanIndex: UInt, scanOffset: UInt, cbScanData: UInt, pbScanData: COpaquePointer?, pcbScanDataActual: COpaquePointer?): Int
    fun CopyMinimalStream(streamOffset: UInt, cbStreamData: UInt, pbStreamData: COpaquePointer?, pcbStreamDataActual: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8939f66eu, 0xc46au, 0x4c21u, 0xa9d198b327ce1679uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8939f66eu, 0xc46au, 0x4c21u, 0xa9d198b327ce1679uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICJpegFrameDecodeImpl).DoesSupportIndexing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IWICJpegFrameDecodeImpl).SetIndexing(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWICJpegFrameDecodeImpl).ClearIndexing() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWICJpegFrameDecodeImpl).GetAcHuffmanTable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWICJpegFrameDecodeImpl).GetDcHuffmanTable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWICJpegFrameDecodeImpl).GetQuantizationTable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICJpegFrameDecodeImpl).GetFrameHeader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWICJpegFrameDecodeImpl).GetScanHeader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWICJpegFrameDecodeImpl).CopyScan(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWICJpegFrameDecodeImpl).CopyMinimalStream(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWICJpegFrameEncode_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIWICJpegFrameEncode_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIWICJpegFrameEncode_5(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIWICJpegFrameEncode_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWICJpegFrameEncode(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAcHuffmanTable(scanIndex: UInt, tableIndex: UInt, pAcHuffmanTable: CPointer<*>?): Int = checkHresult(abiIWICJpegFrameEncode_3(ptr, scanIndex, tableIndex, pAcHuffmanTable))
    fun GetAcHuffmanTable(scanIndex: UInt, tableIndex: UInt, pAcHuffmanTable: CValuesRef<*>?): Int = memScoped { GetAcHuffmanTable(scanIndex, tableIndex, pAcHuffmanTable?.getPointer(this)) }
    fun GetDcHuffmanTable(scanIndex: UInt, tableIndex: UInt, pDcHuffmanTable: CPointer<*>?): Int = checkHresult(abiIWICJpegFrameEncode_4(ptr, scanIndex, tableIndex, pDcHuffmanTable))
    fun GetDcHuffmanTable(scanIndex: UInt, tableIndex: UInt, pDcHuffmanTable: CValuesRef<*>?): Int = memScoped { GetDcHuffmanTable(scanIndex, tableIndex, pDcHuffmanTable?.getPointer(this)) }
    fun GetQuantizationTable(scanIndex: UInt, tableIndex: UInt, pQuantizationTable: CPointer<*>?): Int = checkHresult(abiIWICJpegFrameEncode_5(ptr, scanIndex, tableIndex, pQuantizationTable))
    fun GetQuantizationTable(scanIndex: UInt, tableIndex: UInt, pQuantizationTable: CValuesRef<*>?): Int = memScoped { GetQuantizationTable(scanIndex, tableIndex, pQuantizationTable?.getPointer(this)) }
    fun WriteScan(cbScanData: UInt, pbScanData: CPointer<*>?): Int = checkHresult(abiIWICJpegFrameEncode_6(ptr, cbScanData, pbScanData))
    fun WriteScan(cbScanData: UInt, pbScanData: CValuesRef<*>?): Int = memScoped { WriteScan(cbScanData, pbScanData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f0c601fu, 0xd2c6u, 0x468cu, 0xabfa49495d983ed1uL)
    }
}

interface IWICJpegFrameEncodeImpl {
    fun GetAcHuffmanTable(scanIndex: UInt, tableIndex: UInt, pAcHuffmanTable: COpaquePointer?): Int
    fun GetDcHuffmanTable(scanIndex: UInt, tableIndex: UInt, pDcHuffmanTable: COpaquePointer?): Int
    fun GetQuantizationTable(scanIndex: UInt, tableIndex: UInt, pQuantizationTable: COpaquePointer?): Int
    fun WriteScan(cbScanData: UInt, pbScanData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f0c601fu, 0xd2c6u, 0x468cu, 0xabfa49495d983ed1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2f0c601fu, 0xd2c6u, 0x468cu, 0xabfa49495d983ed1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWICJpegFrameEncodeImpl).GetAcHuffmanTable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWICJpegFrameEncodeImpl).GetDcHuffmanTable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWICJpegFrameEncodeImpl).GetQuantizationTable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWICJpegFrameEncodeImpl).WriteScan(a0, a1) } },
            ))
        }
    }
}

private fun abiIWICMetadataBlockReader_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICMetadataBlockReader_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICMetadataBlockReader_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWICMetadataBlockReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICMetadataBlockReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetContainerFormat(pguidContainerFormat: CPointer<*>?): Int = checkHresult(abiIWICMetadataBlockReader_3(ptr, pguidContainerFormat))
    fun GetContainerFormat(pguidContainerFormat: CValuesRef<*>?): Int = memScoped { GetContainerFormat(pguidContainerFormat?.getPointer(this)) }
    fun GetCount(pcCount: CPointer<*>?): Int = checkHresult(abiIWICMetadataBlockReader_4(ptr, pcCount))
    fun GetCount(pcCount: CValuesRef<*>?): Int = memScoped { GetCount(pcCount?.getPointer(this)) }
    fun GetReaderByIndex(nIndex: UInt, ppIMetadataReader: CPointer<*>?): Int = checkHresult(abiIWICMetadataBlockReader_5(ptr, nIndex, ppIMetadataReader))
    fun GetReaderByIndex(nIndex: UInt, ppIMetadataReader: CValuesRef<*>?): Int = memScoped { GetReaderByIndex(nIndex, ppIMetadataReader?.getPointer(this)) }
    fun GetEnumerator(ppIEnumMetadata: CPointer<*>?): Int = checkHresult(abiIWICMetadataBlockReader_6(ptr, ppIEnumMetadata))
    fun GetEnumerator(ppIEnumMetadata: CValuesRef<*>?): Int = memScoped { GetEnumerator(ppIEnumMetadata?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfeaa2a8du, 0xb3f3u, 0x43e4u, 0xb25cd1de990a1ae1uL)
    }
}

interface IWICMetadataBlockReaderImpl {
    fun GetContainerFormat(pguidContainerFormat: COpaquePointer?): Int
    fun GetCount(pcCount: COpaquePointer?): Int
    fun GetReaderByIndex(nIndex: UInt, ppIMetadataReader: COpaquePointer?): Int
    fun GetEnumerator(ppIEnumMetadata: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfeaa2a8du, 0xb3f3u, 0x43e4u, 0xb25cd1de990a1ae1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfeaa2a8du, 0xb3f3u, 0x43e4u, 0xb25cd1de990a1ae1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataBlockReaderImpl).GetContainerFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataBlockReaderImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWICMetadataBlockReaderImpl).GetReaderByIndex(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataBlockReaderImpl).GetEnumerator(a0) } },
            ))
        }
    }
}

private fun abiIWICMetadataBlockWriter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICMetadataBlockWriter_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWICMetadataBlockWriter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICMetadataBlockWriter_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWICMetadataBlockWriter_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWICMetadataBlockWriter(ptr: COpaquePointer) : IWICMetadataBlockReader(ptr) {
    fun InitializeFromBlockReader(pIMDBlockReader: CPointer<*>?): Int = checkHresult(abiIWICMetadataBlockWriter_7(ptr, pIMDBlockReader))
    fun InitializeFromBlockReader(pIMDBlockReader: CValuesRef<*>?): Int = memScoped { InitializeFromBlockReader(pIMDBlockReader?.getPointer(this)) }
    fun GetWriterByIndex(nIndex: UInt, ppIMetadataWriter: CPointer<*>?): Int = checkHresult(abiIWICMetadataBlockWriter_8(ptr, nIndex, ppIMetadataWriter))
    fun GetWriterByIndex(nIndex: UInt, ppIMetadataWriter: CValuesRef<*>?): Int = memScoped { GetWriterByIndex(nIndex, ppIMetadataWriter?.getPointer(this)) }
    fun AddWriter(pIMetadataWriter: CPointer<*>?): Int = checkHresult(abiIWICMetadataBlockWriter_9(ptr, pIMetadataWriter))
    fun AddWriter(pIMetadataWriter: CValuesRef<*>?): Int = memScoped { AddWriter(pIMetadataWriter?.getPointer(this)) }
    fun SetWriterByIndex(nIndex: UInt, pIMetadataWriter: CPointer<*>?): Int = checkHresult(abiIWICMetadataBlockWriter_10(ptr, nIndex, pIMetadataWriter))
    fun SetWriterByIndex(nIndex: UInt, pIMetadataWriter: CValuesRef<*>?): Int = memScoped { SetWriterByIndex(nIndex, pIMetadataWriter?.getPointer(this)) }
    fun RemoveWriterByIndex(nIndex: UInt): Int = checkHresult(abiIWICMetadataBlockWriter_11(ptr, nIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fb9676u, 0xb444u, 0x41e8u, 0x8dbe6a53a542bff1uL)
    }
}

interface IWICMetadataBlockWriterImpl : IWICMetadataBlockReaderImpl {
    fun InitializeFromBlockReader(pIMDBlockReader: COpaquePointer?): Int
    fun GetWriterByIndex(nIndex: UInt, ppIMetadataWriter: COpaquePointer?): Int
    fun AddWriter(pIMetadataWriter: COpaquePointer?): Int
    fun SetWriterByIndex(nIndex: UInt, pIMetadataWriter: COpaquePointer?): Int
    fun RemoveWriterByIndex(nIndex: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fb9676u, 0xb444u, 0x41e8u, 0x8dbe6a53a542bff1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8fb9676u, 0xb444u, 0x41e8u, 0x8dbe6a53a542bff1uL), guidOf(0xfeaa2a8du, 0xb3f3u, 0x43e4u, 0xb25cd1de990a1ae1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataBlockWriterImpl).GetContainerFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataBlockWriterImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWICMetadataBlockWriterImpl).GetReaderByIndex(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataBlockWriterImpl).GetEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataBlockWriterImpl).InitializeFromBlockReader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWICMetadataBlockWriterImpl).GetWriterByIndex(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataBlockWriterImpl).AddWriter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWICMetadataBlockWriterImpl).SetWriterByIndex(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWICMetadataBlockWriterImpl).RemoveWriterByIndex(a0) } },
            ))
        }
    }
}

private fun abiIWICMetadataHandlerInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICMetadataHandlerInfo_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICMetadataHandlerInfo_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICMetadataHandlerInfo_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICMetadataHandlerInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICMetadataHandlerInfo_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICMetadataHandlerInfo_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICMetadataHandlerInfo(ptr: COpaquePointer) : IWICComponentInfo(ptr) {
    fun GetMetadataFormat(pguidMetadataFormat: CPointer<*>?): Int = checkHresult(abiIWICMetadataHandlerInfo_11(ptr, pguidMetadataFormat))
    fun GetMetadataFormat(pguidMetadataFormat: CValuesRef<*>?): Int = memScoped { GetMetadataFormat(pguidMetadataFormat?.getPointer(this)) }
    fun GetContainerFormats(cContainerFormats: UInt, pguidContainerFormats: CPointer<*>?, pcchActual: CPointer<*>?): Int = checkHresult(abiIWICMetadataHandlerInfo_12(ptr, cContainerFormats, pguidContainerFormats, pcchActual))
    fun GetContainerFormats(cContainerFormats: UInt, pguidContainerFormats: CValuesRef<*>?, pcchActual: CValuesRef<*>?): Int = memScoped { GetContainerFormats(cContainerFormats, pguidContainerFormats?.getPointer(this), pcchActual?.getPointer(this)) }
    fun GetDeviceManufacturer(cchDeviceManufacturer: UInt, wzDeviceManufacturer: CPointer<*>?, pcchActual: CPointer<*>?): Int = checkHresult(abiIWICMetadataHandlerInfo_13(ptr, cchDeviceManufacturer, wzDeviceManufacturer, pcchActual))
    fun GetDeviceManufacturer(cchDeviceManufacturer: UInt, wzDeviceManufacturer: CValuesRef<*>?, pcchActual: CValuesRef<*>?): Int = memScoped { GetDeviceManufacturer(cchDeviceManufacturer, wzDeviceManufacturer?.getPointer(this), pcchActual?.getPointer(this)) }
    fun GetDeviceModels(cchDeviceModels: UInt, wzDeviceModels: CPointer<*>?, pcchActual: CPointer<*>?): Int = checkHresult(abiIWICMetadataHandlerInfo_14(ptr, cchDeviceModels, wzDeviceModels, pcchActual))
    fun GetDeviceModels(cchDeviceModels: UInt, wzDeviceModels: CValuesRef<*>?, pcchActual: CValuesRef<*>?): Int = memScoped { GetDeviceModels(cchDeviceModels, wzDeviceModels?.getPointer(this), pcchActual?.getPointer(this)) }
    fun DoesRequireFullStream(pfRequiresFullStream: CPointer<*>?): Int = checkHresult(abiIWICMetadataHandlerInfo_15(ptr, pfRequiresFullStream))
    fun DoesRequireFullStream(pfRequiresFullStream: CValuesRef<*>?): Int = memScoped { DoesRequireFullStream(pfRequiresFullStream?.getPointer(this)) }
    fun DoesSupportPadding(pfSupportsPadding: CPointer<*>?): Int = checkHresult(abiIWICMetadataHandlerInfo_16(ptr, pfSupportsPadding))
    fun DoesSupportPadding(pfSupportsPadding: CValuesRef<*>?): Int = memScoped { DoesSupportPadding(pfSupportsPadding?.getPointer(this)) }
    fun DoesRequireFixedSize(pfFixedSize: CPointer<*>?): Int = checkHresult(abiIWICMetadataHandlerInfo_17(ptr, pfFixedSize))
    fun DoesRequireFixedSize(pfFixedSize: CValuesRef<*>?): Int = memScoped { DoesRequireFixedSize(pfFixedSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaba958bfu, 0xc672u, 0x44d1u, 0x8d61ce6df2e682c2uL)
    }
}

interface IWICMetadataHandlerInfoImpl : IWICComponentInfoImpl {
    fun GetMetadataFormat(pguidMetadataFormat: COpaquePointer?): Int
    fun GetContainerFormats(cContainerFormats: UInt, pguidContainerFormats: COpaquePointer?, pcchActual: COpaquePointer?): Int
    fun GetDeviceManufacturer(cchDeviceManufacturer: UInt, wzDeviceManufacturer: COpaquePointer?, pcchActual: COpaquePointer?): Int
    fun GetDeviceModels(cchDeviceModels: UInt, wzDeviceModels: COpaquePointer?, pcchActual: COpaquePointer?): Int
    fun DoesRequireFullStream(pfRequiresFullStream: COpaquePointer?): Int
    fun DoesSupportPadding(pfSupportsPadding: COpaquePointer?): Int
    fun DoesRequireFixedSize(pfFixedSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaba958bfu, 0xc672u, 0x44d1u, 0x8d61ce6df2e682c2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaba958bfu, 0xc672u, 0x44d1u, 0x8d61ce6df2e682c2uL), guidOf(0x23bc3f0au, 0x698bu, 0x4357u, 0x886bf24d50671334uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataHandlerInfoImpl).GetComponentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataHandlerInfoImpl).GetCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataHandlerInfoImpl).GetSigningStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataHandlerInfoImpl).GetAuthor(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataHandlerInfoImpl).GetVendorGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataHandlerInfoImpl).GetVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataHandlerInfoImpl).GetSpecVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataHandlerInfoImpl).GetFriendlyName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataHandlerInfoImpl).GetMetadataFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataHandlerInfoImpl).GetContainerFormats(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataHandlerInfoImpl).GetDeviceManufacturer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataHandlerInfoImpl).GetDeviceModels(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataHandlerInfoImpl).DoesRequireFullStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataHandlerInfoImpl).DoesSupportPadding(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataHandlerInfoImpl).DoesRequireFixedSize(a0) } },
            ))
        }
    }
}

private fun abiIWICMetadataQueryReader_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICMetadataQueryReader_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICMetadataQueryReader_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICMetadataQueryReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICMetadataQueryReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetContainerFormat(pguidContainerFormat: CPointer<*>?): Int = checkHresult(abiIWICMetadataQueryReader_3(ptr, pguidContainerFormat))
    fun GetContainerFormat(pguidContainerFormat: CValuesRef<*>?): Int = memScoped { GetContainerFormat(pguidContainerFormat?.getPointer(this)) }
    fun GetLocation(cchMaxLength: UInt, wzNamespace: CPointer<*>?, pcchActualLength: CPointer<*>?): Int = checkHresult(abiIWICMetadataQueryReader_4(ptr, cchMaxLength, wzNamespace, pcchActualLength))
    fun GetLocation(cchMaxLength: UInt, wzNamespace: CValuesRef<*>?, pcchActualLength: CValuesRef<*>?): Int = memScoped { GetLocation(cchMaxLength, wzNamespace?.getPointer(this), pcchActualLength?.getPointer(this)) }
    fun GetMetadataByName(wzName: CPointer<*>?, pvarValue: CPointer<*>?): Int = checkHresult(abiIWICMetadataQueryReader_5(ptr, wzName, pvarValue))
    fun GetMetadataByName(wzName: CValuesRef<*>?, pvarValue: CValuesRef<*>?): Int = memScoped { GetMetadataByName(wzName?.getPointer(this), pvarValue?.getPointer(this)) }
    fun GetEnumerator(ppIEnumString: CPointer<*>?): Int = checkHresult(abiIWICMetadataQueryReader_6(ptr, ppIEnumString))
    fun GetEnumerator(ppIEnumString: CValuesRef<*>?): Int = memScoped { GetEnumerator(ppIEnumString?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30989668u, 0xe1c9u, 0x4597u, 0xb395458eedb808dfuL)
    }
}

interface IWICMetadataQueryReaderImpl {
    fun GetContainerFormat(pguidContainerFormat: COpaquePointer?): Int
    fun GetLocation(cchMaxLength: UInt, wzNamespace: COpaquePointer?, pcchActualLength: COpaquePointer?): Int
    fun GetMetadataByName(wzName: COpaquePointer?, pvarValue: COpaquePointer?): Int
    fun GetEnumerator(ppIEnumString: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30989668u, 0xe1c9u, 0x4597u, 0xb395458eedb808dfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30989668u, 0xe1c9u, 0x4597u, 0xb395458eedb808dfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataQueryReaderImpl).GetContainerFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataQueryReaderImpl).GetLocation(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICMetadataQueryReaderImpl).GetMetadataByName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataQueryReaderImpl).GetEnumerator(a0) } },
            ))
        }
    }
}

private fun abiIWICMetadataQueryWriter_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICMetadataQueryWriter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICMetadataQueryWriter(ptr: COpaquePointer) : IWICMetadataQueryReader(ptr) {
    fun SetMetadataByName(wzName: CPointer<*>?, pvarValue: CPointer<*>?): Int = checkHresult(abiIWICMetadataQueryWriter_7(ptr, wzName, pvarValue))
    fun SetMetadataByName(wzName: CValuesRef<*>?, pvarValue: CValuesRef<*>?): Int = memScoped { SetMetadataByName(wzName?.getPointer(this), pvarValue?.getPointer(this)) }
    fun RemoveMetadataByName(wzName: CPointer<*>?): Int = checkHresult(abiIWICMetadataQueryWriter_8(ptr, wzName))
    fun RemoveMetadataByName(wzName: CValuesRef<*>?): Int = memScoped { RemoveMetadataByName(wzName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa721791au, 0xdefu, 0x4d06u, 0xbd912118bf1db10buL)
    }
}

interface IWICMetadataQueryWriterImpl : IWICMetadataQueryReaderImpl {
    fun SetMetadataByName(wzName: COpaquePointer?, pvarValue: COpaquePointer?): Int
    fun RemoveMetadataByName(wzName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa721791au, 0xdefu, 0x4d06u, 0xbd912118bf1db10buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa721791au, 0xdefu, 0x4d06u, 0xbd912118bf1db10buL), guidOf(0x30989668u, 0xe1c9u, 0x4597u, 0xb395458eedb808dfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataQueryWriterImpl).GetContainerFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataQueryWriterImpl).GetLocation(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICMetadataQueryWriterImpl).GetMetadataByName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataQueryWriterImpl).GetEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICMetadataQueryWriterImpl).SetMetadataByName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataQueryWriterImpl).RemoveMetadataByName(a0) } },
            ))
        }
    }
}

private fun abiIWICMetadataReader_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICMetadataReader_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICMetadataReader_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICMetadataReader_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIWICMetadataReader_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWICMetadataReader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICMetadataReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetMetadataFormat(pguidMetadataFormat: CPointer<*>?): Int = checkHresult(abiIWICMetadataReader_3(ptr, pguidMetadataFormat))
    fun GetMetadataFormat(pguidMetadataFormat: CValuesRef<*>?): Int = memScoped { GetMetadataFormat(pguidMetadataFormat?.getPointer(this)) }
    fun GetMetadataHandlerInfo(ppIHandler: CPointer<*>?): Int = checkHresult(abiIWICMetadataReader_4(ptr, ppIHandler))
    fun GetMetadataHandlerInfo(ppIHandler: CValuesRef<*>?): Int = memScoped { GetMetadataHandlerInfo(ppIHandler?.getPointer(this)) }
    fun GetCount(pcCount: CPointer<*>?): Int = checkHresult(abiIWICMetadataReader_5(ptr, pcCount))
    fun GetCount(pcCount: CValuesRef<*>?): Int = memScoped { GetCount(pcCount?.getPointer(this)) }
    fun GetValueByIndex(nIndex: UInt, pvarSchema: CPointer<*>?, pvarId: CPointer<*>?, pvarValue: CPointer<*>?): Int = checkHresult(abiIWICMetadataReader_6(ptr, nIndex, pvarSchema, pvarId, pvarValue))
    fun GetValueByIndex(nIndex: UInt, pvarSchema: CValuesRef<*>?, pvarId: CValuesRef<*>?, pvarValue: CValuesRef<*>?): Int = memScoped { GetValueByIndex(nIndex, pvarSchema?.getPointer(this), pvarId?.getPointer(this), pvarValue?.getPointer(this)) }
    fun GetValue(pvarSchema: CPointer<*>?, pvarId: CPointer<*>?, pvarValue: CPointer<*>?): Int = checkHresult(abiIWICMetadataReader_7(ptr, pvarSchema, pvarId, pvarValue))
    fun GetValue(pvarSchema: CValuesRef<*>?, pvarId: CValuesRef<*>?, pvarValue: CValuesRef<*>?): Int = memScoped { GetValue(pvarSchema?.getPointer(this), pvarId?.getPointer(this), pvarValue?.getPointer(this)) }
    fun GetEnumerator(ppIEnumMetadata: CPointer<*>?): Int = checkHresult(abiIWICMetadataReader_8(ptr, ppIEnumMetadata))
    fun GetEnumerator(ppIEnumMetadata: CValuesRef<*>?): Int = memScoped { GetEnumerator(ppIEnumMetadata?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9204fe99u, 0xd8fcu, 0x4fd5u, 0xa0019536b067a899uL)
    }
}

interface IWICMetadataReaderImpl {
    fun GetMetadataFormat(pguidMetadataFormat: COpaquePointer?): Int
    fun GetMetadataHandlerInfo(ppIHandler: COpaquePointer?): Int
    fun GetCount(pcCount: COpaquePointer?): Int
    fun GetValueByIndex(nIndex: UInt, pvarSchema: COpaquePointer?, pvarId: COpaquePointer?, pvarValue: COpaquePointer?): Int
    fun GetValue(pvarSchema: COpaquePointer?, pvarId: COpaquePointer?, pvarValue: COpaquePointer?): Int
    fun GetEnumerator(ppIEnumMetadata: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9204fe99u, 0xd8fcu, 0x4fd5u, 0xa0019536b067a899uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9204fe99u, 0xd8fcu, 0x4fd5u, 0xa0019536b067a899uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderImpl).GetMetadataFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderImpl).GetMetadataHandlerInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderImpl).GetValueByIndex(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderImpl).GetValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderImpl).GetEnumerator(a0) } },
            ))
        }
    }
}

private fun abiIWICMetadataReaderInfo_18(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIWICMetadataReaderInfo_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWICMetadataReaderInfo_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICMetadataReaderInfo(ptr: COpaquePointer) : IWICMetadataHandlerInfo(ptr) {
    fun GetPatterns(guidContainerFormat: CPointer<*>?, cbSize: UInt, pPattern: CPointer<*>?, pcCount: CPointer<*>?, pcbActual: CPointer<*>?): Int = checkHresult(abiIWICMetadataReaderInfo_18(ptr, guidContainerFormat, cbSize, pPattern, pcCount, pcbActual))
    fun GetPatterns(guidContainerFormat: CValuesRef<*>?, cbSize: UInt, pPattern: CValuesRef<*>?, pcCount: CValuesRef<*>?, pcbActual: CValuesRef<*>?): Int = memScoped { GetPatterns(guidContainerFormat?.getPointer(this), cbSize, pPattern?.getPointer(this), pcCount?.getPointer(this), pcbActual?.getPointer(this)) }
    fun MatchesPattern(guidContainerFormat: CPointer<*>?, pIStream: CPointer<*>?, pfMatches: CPointer<*>?): Int = checkHresult(abiIWICMetadataReaderInfo_19(ptr, guidContainerFormat, pIStream, pfMatches))
    fun MatchesPattern(guidContainerFormat: CValuesRef<*>?, pIStream: CValuesRef<*>?, pfMatches: CValuesRef<*>?): Int = memScoped { MatchesPattern(guidContainerFormat?.getPointer(this), pIStream?.getPointer(this), pfMatches?.getPointer(this)) }
    fun CreateInstance(ppIReader: CPointer<*>?): Int = checkHresult(abiIWICMetadataReaderInfo_20(ptr, ppIReader))
    fun CreateInstance(ppIReader: CValuesRef<*>?): Int = memScoped { CreateInstance(ppIReader?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeebf1f5bu, 0x7c1u, 0x4447u, 0xa3ab22acaf78a804uL)
    }
}

interface IWICMetadataReaderInfoImpl : IWICMetadataHandlerInfoImpl {
    fun GetPatterns(guidContainerFormat: COpaquePointer?, cbSize: UInt, pPattern: COpaquePointer?, pcCount: COpaquePointer?, pcbActual: COpaquePointer?): Int
    fun MatchesPattern(guidContainerFormat: COpaquePointer?, pIStream: COpaquePointer?, pfMatches: COpaquePointer?): Int
    fun CreateInstance(ppIReader: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeebf1f5bu, 0x7c1u, 0x4447u, 0xa3ab22acaf78a804uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeebf1f5bu, 0x7c1u, 0x4447u, 0xa3ab22acaf78a804uL), guidOf(0xaba958bfu, 0xc672u, 0x44d1u, 0x8d61ce6df2e682c2uL), guidOf(0x23bc3f0au, 0x698bu, 0x4357u, 0x886bf24d50671334uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderInfoImpl).GetComponentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderInfoImpl).GetCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderInfoImpl).GetSigningStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderInfoImpl).GetAuthor(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderInfoImpl).GetVendorGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderInfoImpl).GetVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderInfoImpl).GetSpecVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderInfoImpl).GetFriendlyName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderInfoImpl).GetMetadataFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderInfoImpl).GetContainerFormats(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderInfoImpl).GetDeviceManufacturer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderInfoImpl).GetDeviceModels(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderInfoImpl).DoesRequireFullStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderInfoImpl).DoesSupportPadding(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderInfoImpl).DoesRequireFixedSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderInfoImpl).GetPatterns(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderInfoImpl).MatchesPattern(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataReaderInfoImpl).CreateInstance(a0) } },
            ))
        }
    }
}

private fun abiIWICMetadataWriter_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWICMetadataWriter_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIWICMetadataWriter_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWICMetadataWriter_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWICMetadataWriter(ptr: COpaquePointer) : IWICMetadataReader(ptr) {
    fun SetValue(pvarSchema: CPointer<*>?, pvarId: CPointer<*>?, pvarValue: CPointer<*>?): Int = checkHresult(abiIWICMetadataWriter_9(ptr, pvarSchema, pvarId, pvarValue))
    fun SetValue(pvarSchema: CValuesRef<*>?, pvarId: CValuesRef<*>?, pvarValue: CValuesRef<*>?): Int = memScoped { SetValue(pvarSchema?.getPointer(this), pvarId?.getPointer(this), pvarValue?.getPointer(this)) }
    fun SetValueByIndex(nIndex: UInt, pvarSchema: CPointer<*>?, pvarId: CPointer<*>?, pvarValue: CPointer<*>?): Int = checkHresult(abiIWICMetadataWriter_10(ptr, nIndex, pvarSchema, pvarId, pvarValue))
    fun SetValueByIndex(nIndex: UInt, pvarSchema: CValuesRef<*>?, pvarId: CValuesRef<*>?, pvarValue: CValuesRef<*>?): Int = memScoped { SetValueByIndex(nIndex, pvarSchema?.getPointer(this), pvarId?.getPointer(this), pvarValue?.getPointer(this)) }
    fun RemoveValue(pvarSchema: CPointer<*>?, pvarId: CPointer<*>?): Int = checkHresult(abiIWICMetadataWriter_11(ptr, pvarSchema, pvarId))
    fun RemoveValue(pvarSchema: CValuesRef<*>?, pvarId: CValuesRef<*>?): Int = memScoped { RemoveValue(pvarSchema?.getPointer(this), pvarId?.getPointer(this)) }
    fun RemoveValueByIndex(nIndex: UInt): Int = checkHresult(abiIWICMetadataWriter_12(ptr, nIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7836e16u, 0x3be0u, 0x470bu, 0x86bb160d0aecd7deuL)
    }
}

interface IWICMetadataWriterImpl : IWICMetadataReaderImpl {
    fun SetValue(pvarSchema: COpaquePointer?, pvarId: COpaquePointer?, pvarValue: COpaquePointer?): Int
    fun SetValueByIndex(nIndex: UInt, pvarSchema: COpaquePointer?, pvarId: COpaquePointer?, pvarValue: COpaquePointer?): Int
    fun RemoveValue(pvarSchema: COpaquePointer?, pvarId: COpaquePointer?): Int
    fun RemoveValueByIndex(nIndex: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7836e16u, 0x3be0u, 0x470bu, 0x86bb160d0aecd7deuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf7836e16u, 0x3be0u, 0x470bu, 0x86bb160d0aecd7deuL), guidOf(0x9204fe99u, 0xd8fcu, 0x4fd5u, 0xa0019536b067a899uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterImpl).GetMetadataFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterImpl).GetMetadataHandlerInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterImpl).GetValueByIndex(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterImpl).GetValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterImpl).GetEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterImpl).SetValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterImpl).SetValueByIndex(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterImpl).RemoveValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWICMetadataWriterImpl).RemoveValueByIndex(a0) } },
            ))
        }
    }
}

private fun abiIWICMetadataWriterInfo_18(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIWICMetadataWriterInfo_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICMetadataWriterInfo(ptr: COpaquePointer) : IWICMetadataHandlerInfo(ptr) {
    fun GetHeader(guidContainerFormat: CPointer<*>?, cbSize: UInt, pHeader: CPointer<*>?, pcbActual: CPointer<*>?): Int = checkHresult(abiIWICMetadataWriterInfo_18(ptr, guidContainerFormat, cbSize, pHeader, pcbActual))
    fun GetHeader(guidContainerFormat: CValuesRef<*>?, cbSize: UInt, pHeader: CValuesRef<*>?, pcbActual: CValuesRef<*>?): Int = memScoped { GetHeader(guidContainerFormat?.getPointer(this), cbSize, pHeader?.getPointer(this), pcbActual?.getPointer(this)) }
    fun CreateInstance(ppIWriter: CPointer<*>?): Int = checkHresult(abiIWICMetadataWriterInfo_19(ptr, ppIWriter))
    fun CreateInstance(ppIWriter: CValuesRef<*>?): Int = memScoped { CreateInstance(ppIWriter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb22e3fbau, 0x3925u, 0x4323u, 0xb5c19ebfc430f236uL)
    }
}

interface IWICMetadataWriterInfoImpl : IWICMetadataHandlerInfoImpl {
    fun GetHeader(guidContainerFormat: COpaquePointer?, cbSize: UInt, pHeader: COpaquePointer?, pcbActual: COpaquePointer?): Int
    fun CreateInstance(ppIWriter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb22e3fbau, 0x3925u, 0x4323u, 0xb5c19ebfc430f236uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb22e3fbau, 0x3925u, 0x4323u, 0xb5c19ebfc430f236uL), guidOf(0xaba958bfu, 0xc672u, 0x44d1u, 0x8d61ce6df2e682c2uL), guidOf(0x23bc3f0au, 0x698bu, 0x4357u, 0x886bf24d50671334uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterInfoImpl).GetComponentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterInfoImpl).GetCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterInfoImpl).GetSigningStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterInfoImpl).GetAuthor(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterInfoImpl).GetVendorGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterInfoImpl).GetVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterInfoImpl).GetSpecVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterInfoImpl).GetFriendlyName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterInfoImpl).GetMetadataFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterInfoImpl).GetContainerFormats(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterInfoImpl).GetDeviceManufacturer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterInfoImpl).GetDeviceModels(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterInfoImpl).DoesRequireFullStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterInfoImpl).DoesSupportPadding(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterInfoImpl).DoesRequireFixedSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterInfoImpl).GetHeader(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICMetadataWriterInfoImpl).CreateInstance(a0) } },
            ))
        }
    }
}

private fun abiIWICPalette_3(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIWICPalette_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWICPalette_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiIWICPalette_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICPalette_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICPalette_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICPalette_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWICPalette_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICPalette_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICPalette_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICPalette(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InitializePredefined(ePaletteType: Int, fAddTransparentColor: Int): Int = checkHresult(abiIWICPalette_3(ptr, ePaletteType, fAddTransparentColor))
    fun InitializeCustom(pColors: CPointer<*>?, cCount: UInt): Int = checkHresult(abiIWICPalette_4(ptr, pColors, cCount))
    fun InitializeCustom(pColors: CValuesRef<*>?, cCount: UInt): Int = memScoped { InitializeCustom(pColors?.getPointer(this), cCount) }
    fun InitializeFromBitmap(pISurface: CPointer<*>?, cCount: UInt, fAddTransparentColor: Int): Int = checkHresult(abiIWICPalette_5(ptr, pISurface, cCount, fAddTransparentColor))
    fun InitializeFromBitmap(pISurface: CValuesRef<*>?, cCount: UInt, fAddTransparentColor: Int): Int = memScoped { InitializeFromBitmap(pISurface?.getPointer(this), cCount, fAddTransparentColor) }
    fun InitializeFromPalette(pIPalette: CPointer<*>?): Int = checkHresult(abiIWICPalette_6(ptr, pIPalette))
    fun InitializeFromPalette(pIPalette: CValuesRef<*>?): Int = memScoped { InitializeFromPalette(pIPalette?.getPointer(this)) }
    fun GetType(pePaletteType: CPointer<*>?): Int = checkHresult(abiIWICPalette_7(ptr, pePaletteType))
    fun GetType(pePaletteType: CValuesRef<*>?): Int = memScoped { GetType(pePaletteType?.getPointer(this)) }
    fun GetColorCount(pcCount: CPointer<*>?): Int = checkHresult(abiIWICPalette_8(ptr, pcCount))
    fun GetColorCount(pcCount: CValuesRef<*>?): Int = memScoped { GetColorCount(pcCount?.getPointer(this)) }
    fun GetColors(cCount: UInt, pColors: CPointer<*>?, pcActualColors: CPointer<*>?): Int = checkHresult(abiIWICPalette_9(ptr, cCount, pColors, pcActualColors))
    fun GetColors(cCount: UInt, pColors: CValuesRef<*>?, pcActualColors: CValuesRef<*>?): Int = memScoped { GetColors(cCount, pColors?.getPointer(this), pcActualColors?.getPointer(this)) }
    fun IsBlackWhite(pfIsBlackWhite: CPointer<*>?): Int = checkHresult(abiIWICPalette_10(ptr, pfIsBlackWhite))
    fun IsBlackWhite(pfIsBlackWhite: CValuesRef<*>?): Int = memScoped { IsBlackWhite(pfIsBlackWhite?.getPointer(this)) }
    fun IsGrayscale(pfIsGrayscale: CPointer<*>?): Int = checkHresult(abiIWICPalette_11(ptr, pfIsGrayscale))
    fun IsGrayscale(pfIsGrayscale: CValuesRef<*>?): Int = memScoped { IsGrayscale(pfIsGrayscale?.getPointer(this)) }
    fun HasAlpha(pfHasAlpha: CPointer<*>?): Int = checkHresult(abiIWICPalette_12(ptr, pfHasAlpha))
    fun HasAlpha(pfHasAlpha: CValuesRef<*>?): Int = memScoped { HasAlpha(pfHasAlpha?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)
    }
}

interface IWICPaletteImpl {
    fun InitializePredefined(ePaletteType: Int, fAddTransparentColor: Int): Int
    fun InitializeCustom(pColors: COpaquePointer?, cCount: UInt): Int
    fun InitializeFromBitmap(pISurface: COpaquePointer?, cCount: UInt, fAddTransparentColor: Int): Int
    fun InitializeFromPalette(pIPalette: COpaquePointer?): Int
    fun GetType(pePaletteType: COpaquePointer?): Int
    fun GetColorCount(pcCount: COpaquePointer?): Int
    fun GetColors(cCount: UInt, pColors: COpaquePointer?, pcActualColors: COpaquePointer?): Int
    fun IsBlackWhite(pfIsBlackWhite: COpaquePointer?): Int
    fun IsGrayscale(pfIsGrayscale: COpaquePointer?): Int
    fun HasAlpha(pfHasAlpha: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x40u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IWICPaletteImpl).InitializePredefined(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWICPaletteImpl).InitializeCustom(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IWICPaletteImpl).InitializeFromBitmap(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPaletteImpl).InitializeFromPalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPaletteImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPaletteImpl).GetColorCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICPaletteImpl).GetColors(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPaletteImpl).IsBlackWhite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPaletteImpl).IsGrayscale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPaletteImpl).HasAlpha(a0) } },
            ))
        }
    }
}

private fun abiIWICPersistStream_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIWICPersistStream_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

open class IWICPersistStream(ptr: COpaquePointer) : windows.win32.system.com.IPersistStream(ptr) {
    fun LoadEx(pIStream: CPointer<*>?, pguidPreferredVendor: CPointer<*>?, dwPersistOptions: UInt): Int = checkHresult(abiIWICPersistStream_8(ptr, pIStream, pguidPreferredVendor, dwPersistOptions))
    fun LoadEx(pIStream: CValuesRef<*>?, pguidPreferredVendor: CValuesRef<*>?, dwPersistOptions: UInt): Int = memScoped { LoadEx(pIStream?.getPointer(this), pguidPreferredVendor?.getPointer(this), dwPersistOptions) }
    fun SaveEx(pIStream: CPointer<*>?, dwPersistOptions: UInt, fClearDirty: Int): Int = checkHresult(abiIWICPersistStream_9(ptr, pIStream, dwPersistOptions, fClearDirty))
    fun SaveEx(pIStream: CValuesRef<*>?, dwPersistOptions: UInt, fClearDirty: Int): Int = memScoped { SaveEx(pIStream?.getPointer(this), dwPersistOptions, fClearDirty) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x675040u, 0x6908u, 0x45f8u, 0x86a349c7dfd6d9aduL)
    }
}

interface IWICPersistStreamImpl : windows.win32.system.com.IPersistStreamImpl {
    fun LoadEx(pIStream: COpaquePointer?, pguidPreferredVendor: COpaquePointer?, dwPersistOptions: UInt): Int
    fun SaveEx(pIStream: COpaquePointer?, dwPersistOptions: UInt, fClearDirty: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x675040u, 0x6908u, 0x45f8u, 0x86a349c7dfd6d9aduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x675040u, 0x6908u, 0x45f8u, 0x86a349c7dfd6d9aduL), guidOf(0x109u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x10cu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPersistStreamImpl).GetClassID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWICPersistStreamImpl).IsDirty() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPersistStreamImpl).Load(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWICPersistStreamImpl).Save(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPersistStreamImpl).GetSizeMax(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IWICPersistStreamImpl).LoadEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IWICPersistStreamImpl).SaveEx(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWICPixelFormatInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICPixelFormatInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICPixelFormatInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICPixelFormatInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICPixelFormatInfo_15(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

open class IWICPixelFormatInfo(ptr: COpaquePointer) : IWICComponentInfo(ptr) {
    fun GetFormatGUID(pFormat: CPointer<*>?): Int = checkHresult(abiIWICPixelFormatInfo_11(ptr, pFormat))
    fun GetFormatGUID(pFormat: CValuesRef<*>?): Int = memScoped { GetFormatGUID(pFormat?.getPointer(this)) }
    fun GetColorContext(ppIColorContext: CPointer<*>?): Int = checkHresult(abiIWICPixelFormatInfo_12(ptr, ppIColorContext))
    fun GetColorContext(ppIColorContext: CValuesRef<*>?): Int = memScoped { GetColorContext(ppIColorContext?.getPointer(this)) }
    fun GetBitsPerPixel(puiBitsPerPixel: CPointer<*>?): Int = checkHresult(abiIWICPixelFormatInfo_13(ptr, puiBitsPerPixel))
    fun GetBitsPerPixel(puiBitsPerPixel: CValuesRef<*>?): Int = memScoped { GetBitsPerPixel(puiBitsPerPixel?.getPointer(this)) }
    fun GetChannelCount(puiChannelCount: CPointer<*>?): Int = checkHresult(abiIWICPixelFormatInfo_14(ptr, puiChannelCount))
    fun GetChannelCount(puiChannelCount: CValuesRef<*>?): Int = memScoped { GetChannelCount(puiChannelCount?.getPointer(this)) }
    fun GetChannelMask(uiChannelIndex: UInt, cbMaskBuffer: UInt, pbMaskBuffer: CPointer<*>?, pcbActual: CPointer<*>?): Int = checkHresult(abiIWICPixelFormatInfo_15(ptr, uiChannelIndex, cbMaskBuffer, pbMaskBuffer, pcbActual))
    fun GetChannelMask(uiChannelIndex: UInt, cbMaskBuffer: UInt, pbMaskBuffer: CValuesRef<*>?, pcbActual: CValuesRef<*>?): Int = memScoped { GetChannelMask(uiChannelIndex, cbMaskBuffer, pbMaskBuffer?.getPointer(this), pcbActual?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8eda601u, 0x3d48u, 0x431au, 0xab4469059be88bbeuL)
    }
}

interface IWICPixelFormatInfoImpl : IWICComponentInfoImpl {
    fun GetFormatGUID(pFormat: COpaquePointer?): Int
    fun GetColorContext(ppIColorContext: COpaquePointer?): Int
    fun GetBitsPerPixel(puiBitsPerPixel: COpaquePointer?): Int
    fun GetChannelCount(puiChannelCount: COpaquePointer?): Int
    fun GetChannelMask(uiChannelIndex: UInt, cbMaskBuffer: UInt, pbMaskBuffer: COpaquePointer?, pcbActual: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8eda601u, 0x3d48u, 0x431au, 0xab4469059be88bbeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe8eda601u, 0x3d48u, 0x431au, 0xab4469059be88bbeuL), guidOf(0x23bc3f0au, 0x698bu, 0x4357u, 0x886bf24d50671334uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfoImpl).GetComponentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfoImpl).GetCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfoImpl).GetSigningStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfoImpl).GetAuthor(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfoImpl).GetVendorGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfoImpl).GetVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfoImpl).GetSpecVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfoImpl).GetFriendlyName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfoImpl).GetFormatGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfoImpl).GetColorContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfoImpl).GetBitsPerPixel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfoImpl).GetChannelCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfoImpl).GetChannelMask(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWICPixelFormatInfo2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICPixelFormatInfo2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWICPixelFormatInfo2(ptr: COpaquePointer) : IWICPixelFormatInfo(ptr) {
    fun SupportsTransparency(pfSupportsTransparency: CPointer<*>?): Int = checkHresult(abiIWICPixelFormatInfo2_16(ptr, pfSupportsTransparency))
    fun SupportsTransparency(pfSupportsTransparency: CValuesRef<*>?): Int = memScoped { SupportsTransparency(pfSupportsTransparency?.getPointer(this)) }
    fun GetNumericRepresentation(pNumericRepresentation: CPointer<*>?): Int = checkHresult(abiIWICPixelFormatInfo2_17(ptr, pNumericRepresentation))
    fun GetNumericRepresentation(pNumericRepresentation: CValuesRef<*>?): Int = memScoped { GetNumericRepresentation(pNumericRepresentation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9db33a2u, 0xaf5fu, 0x43c7u, 0xb67974f5984b5aa4uL)
    }
}

interface IWICPixelFormatInfo2Impl : IWICPixelFormatInfoImpl {
    fun SupportsTransparency(pfSupportsTransparency: COpaquePointer?): Int
    fun GetNumericRepresentation(pNumericRepresentation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9db33a2u, 0xaf5fu, 0x43c7u, 0xb67974f5984b5aa4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa9db33a2u, 0xaf5fu, 0x43c7u, 0xb67974f5984b5aa4uL), guidOf(0xe8eda601u, 0x3d48u, 0x431au, 0xab4469059be88bbeuL), guidOf(0x23bc3f0au, 0x698bu, 0x4357u, 0x886bf24d50671334uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfo2Impl).GetComponentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfo2Impl).GetCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfo2Impl).GetSigningStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfo2Impl).GetAuthor(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfo2Impl).GetVendorGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfo2Impl).GetVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfo2Impl).GetSpecVersion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfo2Impl).GetFriendlyName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfo2Impl).GetFormatGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfo2Impl).GetColorContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfo2Impl).GetBitsPerPixel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfo2Impl).GetChannelCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfo2Impl).GetChannelMask(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfo2Impl).SupportsTransparency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPixelFormatInfo2Impl).GetNumericRepresentation(a0) } },
            ))
        }
    }
}

private fun abiIWICPlanarBitmapFrameEncode_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiIWICPlanarBitmapFrameEncode_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IWICPlanarBitmapFrameEncode(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun WritePixels(lineCount: UInt, pPlanes: CPointer<*>?, cPlanes: UInt): Int = checkHresult(abiIWICPlanarBitmapFrameEncode_3(ptr, lineCount, pPlanes, cPlanes))
    fun WritePixels(lineCount: UInt, pPlanes: CValuesRef<*>?, cPlanes: UInt): Int = memScoped { WritePixels(lineCount, pPlanes?.getPointer(this), cPlanes) }
    fun WriteSource(ppPlanes: CPointer<*>?, cPlanes: UInt, prcSource: CPointer<*>?): Int = checkHresult(abiIWICPlanarBitmapFrameEncode_4(ptr, ppPlanes, cPlanes, prcSource))
    fun WriteSource(ppPlanes: CValuesRef<*>?, cPlanes: UInt, prcSource: CValuesRef<*>?): Int = memScoped { WriteSource(ppPlanes?.getPointer(this), cPlanes, prcSource?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf928b7b8u, 0x2221u, 0x40c1u, 0xb72e7e82f1974d1auL)
    }
}

interface IWICPlanarBitmapFrameEncodeImpl {
    fun WritePixels(lineCount: UInt, pPlanes: COpaquePointer?, cPlanes: UInt): Int
    fun WriteSource(ppPlanes: COpaquePointer?, cPlanes: UInt, prcSource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf928b7b8u, 0x2221u, 0x40c1u, 0xb72e7e82f1974d1auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf928b7b8u, 0x2221u, 0x40c1u, 0xb72e7e82f1974d1auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IWICPlanarBitmapFrameEncodeImpl).WritePixels(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWICPlanarBitmapFrameEncodeImpl).WriteSource(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWICPlanarBitmapSourceTransform_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, address(a4), address(a5), a6.toInt(), address(a7))

private fun abiIWICPlanarBitmapSourceTransform_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: Int, a4: Int, a5: CPointer<*>?, a6: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3, a4, address(a5), a6.toInt())

open class IWICPlanarBitmapSourceTransform(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DoesSupportTransform(puiWidth: CPointer<*>?, puiHeight: CPointer<*>?, dstTransform: Int, dstPlanarOptions: Int, pguidDstFormats: CPointer<*>?, pPlaneDescriptions: CPointer<*>?, cPlanes: UInt, pfIsSupported: CPointer<*>?): Int = checkHresult(abiIWICPlanarBitmapSourceTransform_3(ptr, puiWidth, puiHeight, dstTransform, dstPlanarOptions, pguidDstFormats, pPlaneDescriptions, cPlanes, pfIsSupported))
    fun DoesSupportTransform(puiWidth: CValuesRef<*>?, puiHeight: CValuesRef<*>?, dstTransform: Int, dstPlanarOptions: Int, pguidDstFormats: CValuesRef<*>?, pPlaneDescriptions: CValuesRef<*>?, cPlanes: UInt, pfIsSupported: CValuesRef<*>?): Int = memScoped { DoesSupportTransform(puiWidth?.getPointer(this), puiHeight?.getPointer(this), dstTransform, dstPlanarOptions, pguidDstFormats?.getPointer(this), pPlaneDescriptions?.getPointer(this), cPlanes, pfIsSupported?.getPointer(this)) }
    fun CopyPixels(prcSource: CPointer<*>?, uiWidth: UInt, uiHeight: UInt, dstTransform: Int, dstPlanarOptions: Int, pDstPlanes: CPointer<*>?, cPlanes: UInt): Int = checkHresult(abiIWICPlanarBitmapSourceTransform_4(ptr, prcSource, uiWidth, uiHeight, dstTransform, dstPlanarOptions, pDstPlanes, cPlanes))
    fun CopyPixels(prcSource: CValuesRef<*>?, uiWidth: UInt, uiHeight: UInt, dstTransform: Int, dstPlanarOptions: Int, pDstPlanes: CValuesRef<*>?, cPlanes: UInt): Int = memScoped { CopyPixels(prcSource?.getPointer(this), uiWidth, uiHeight, dstTransform, dstPlanarOptions, pDstPlanes?.getPointer(this), cPlanes) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3aff9cceu, 0xbe95u, 0x4303u, 0xb927e7d16ff4a613uL)
    }
}

interface IWICPlanarBitmapSourceTransformImpl {
    fun DoesSupportTransform(puiWidth: COpaquePointer?, puiHeight: COpaquePointer?, dstTransform: Int, dstPlanarOptions: Int, pguidDstFormats: COpaquePointer?, pPlaneDescriptions: COpaquePointer?, cPlanes: UInt, pfIsSupported: COpaquePointer?): Int
    fun CopyPixels(prcSource: COpaquePointer?, uiWidth: UInt, uiHeight: UInt, dstTransform: Int, dstPlanarOptions: Int, pDstPlanes: COpaquePointer?, cPlanes: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3aff9cceu, 0xbe95u, 0x4303u, 0xb927e7d16ff4a613uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3aff9cceu, 0xbe95u, 0x4303u, 0xb927e7d16ff4a613uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IWICPlanarBitmapSourceTransformImpl).DoesSupportTransform(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: Int, a4: Int, a5: COpaquePointer?, a6: UInt -> implemented(self) { (it as IWICPlanarBitmapSourceTransformImpl).CopyPixels(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIWICPlanarFormatConverter_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: Double, a6: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Double, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3, address(a4), a5, a6)

private fun abiIWICPlanarFormatConverter_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class IWICPlanarFormatConverter(ptr: COpaquePointer) : IWICBitmapSource(ptr) {
    fun Initialize(ppPlanes: CPointer<*>?, cPlanes: UInt, dstFormat: CPointer<*>?, dither: Int, pIPalette: CPointer<*>?, alphaThresholdPercent: Double, paletteTranslate: Int): Int = checkHresult(abiIWICPlanarFormatConverter_8(ptr, ppPlanes, cPlanes, dstFormat, dither, pIPalette, alphaThresholdPercent, paletteTranslate))
    fun Initialize(ppPlanes: CValuesRef<*>?, cPlanes: UInt, dstFormat: CValuesRef<*>?, dither: Int, pIPalette: CValuesRef<*>?, alphaThresholdPercent: Double, paletteTranslate: Int): Int = memScoped { Initialize(ppPlanes?.getPointer(this), cPlanes, dstFormat?.getPointer(this), dither, pIPalette?.getPointer(this), alphaThresholdPercent, paletteTranslate) }
    fun CanConvert(pSrcPixelFormats: CPointer<*>?, cSrcPlanes: UInt, dstPixelFormat: CPointer<*>?, pfCanConvert: CPointer<*>?): Int = checkHresult(abiIWICPlanarFormatConverter_9(ptr, pSrcPixelFormats, cSrcPlanes, dstPixelFormat, pfCanConvert))
    fun CanConvert(pSrcPixelFormats: CValuesRef<*>?, cSrcPlanes: UInt, dstPixelFormat: CValuesRef<*>?, pfCanConvert: CValuesRef<*>?): Int = memScoped { CanConvert(pSrcPixelFormats?.getPointer(this), cSrcPlanes, dstPixelFormat?.getPointer(this), pfCanConvert?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbebee9cbu, 0x83b0u, 0x4dccu, 0x8132b0aaa55eac96uL)
    }
}

interface IWICPlanarFormatConverterImpl : IWICBitmapSourceImpl {
    fun Initialize(ppPlanes: COpaquePointer?, cPlanes: UInt, dstFormat: COpaquePointer?, dither: Int, pIPalette: COpaquePointer?, alphaThresholdPercent: Double, paletteTranslate: Int): Int
    fun CanConvert(pSrcPixelFormats: COpaquePointer?, cSrcPlanes: UInt, dstPixelFormat: COpaquePointer?, pfCanConvert: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbebee9cbu, 0x83b0u, 0x4dccu, 0x8132b0aaa55eac96uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbebee9cbu, 0x83b0u, 0x4dccu, 0x8132b0aaa55eac96uL), guidOf(0x120u, 0xa8f2u, 0x4877u, 0xba0afd2b6645fb94uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICPlanarFormatConverterImpl).GetSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPlanarFormatConverterImpl).GetPixelFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWICPlanarFormatConverterImpl).GetResolution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICPlanarFormatConverterImpl).CopyPalette(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IWICPlanarFormatConverterImpl).CopyPixels(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: Double, a6: Int -> implemented(self) { (it as IWICPlanarFormatConverterImpl).Initialize(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWICPlanarFormatConverterImpl).CanConvert(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWICProgressCallback_3(self: COpaquePointer?, a0: UInt, a1: Int, a2: Double): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Double) -> Int>>()!!(address(self), a0.toInt(), a1, a2)

open class IWICProgressCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Notify(uFrameNum: UInt, operation0: Int, dblProgress: Double): Int = checkHresult(abiIWICProgressCallback_3(ptr, uFrameNum, operation0, dblProgress))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4776f9cdu, 0x9517u, 0x45fau, 0xbf24e89c5ec5c60cuL)
    }
}

interface IWICProgressCallbackImpl {
    fun Notify(uFrameNum: UInt, operation0: Int, dblProgress: Double): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4776f9cdu, 0x9517u, 0x45fau, 0xbf24e89c5ec5c60cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4776f9cdu, 0x9517u, 0x45fau, 0xbf24e89c5ec5c60cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: Double -> implemented(self) { (it as IWICProgressCallbackImpl).Notify(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWICProgressiveLevelControl_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICProgressiveLevelControl_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICProgressiveLevelControl_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IWICProgressiveLevelControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetLevelCount(pcLevels: CPointer<*>?): Int = checkHresult(abiIWICProgressiveLevelControl_3(ptr, pcLevels))
    fun GetLevelCount(pcLevels: CValuesRef<*>?): Int = memScoped { GetLevelCount(pcLevels?.getPointer(this)) }
    fun GetCurrentLevel(pnLevel: CPointer<*>?): Int = checkHresult(abiIWICProgressiveLevelControl_4(ptr, pnLevel))
    fun GetCurrentLevel(pnLevel: CValuesRef<*>?): Int = memScoped { GetCurrentLevel(pnLevel?.getPointer(this)) }
    fun SetCurrentLevel(nLevel: UInt): Int = checkHresult(abiIWICProgressiveLevelControl_5(ptr, nLevel))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdaac296fu, 0x7aa5u, 0x4dbfu, 0x8d15225c5976f891uL)
    }
}

interface IWICProgressiveLevelControlImpl {
    fun GetLevelCount(pcLevels: COpaquePointer?): Int
    fun GetCurrentLevel(pnLevel: COpaquePointer?): Int
    fun SetCurrentLevel(nLevel: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdaac296fu, 0x7aa5u, 0x4dbfu, 0x8d15225c5976f891uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdaac296fu, 0x7aa5u, 0x4dbfu, 0x8d15225c5976f891uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICProgressiveLevelControlImpl).GetLevelCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICProgressiveLevelControlImpl).GetCurrentLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWICProgressiveLevelControlImpl).SetCurrentLevel(a0) } },
            ))
        }
    }
}

private fun abiIWICStream_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICStream_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWICStream_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWICStream_17(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: ULong): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2.toLong())

open class IWICStream(ptr: COpaquePointer) : windows.win32.system.com.IStream(ptr) {
    fun InitializeFromIStream(pIStream: CPointer<*>?): Int = checkHresult(abiIWICStream_14(ptr, pIStream))
    fun InitializeFromIStream(pIStream: CValuesRef<*>?): Int = memScoped { InitializeFromIStream(pIStream?.getPointer(this)) }
    fun InitializeFromFilename(wzFileName: CPointer<*>?, dwDesiredAccess: UInt): Int = checkHresult(abiIWICStream_15(ptr, wzFileName, dwDesiredAccess))
    fun InitializeFromFilename(wzFileName: CValuesRef<*>?, dwDesiredAccess: UInt): Int = memScoped { InitializeFromFilename(wzFileName?.getPointer(this), dwDesiredAccess) }
    fun InitializeFromMemory(pbBuffer: CPointer<*>?, cbBufferSize: UInt): Int = checkHresult(abiIWICStream_16(ptr, pbBuffer, cbBufferSize))
    fun InitializeFromMemory(pbBuffer: CValuesRef<*>?, cbBufferSize: UInt): Int = memScoped { InitializeFromMemory(pbBuffer?.getPointer(this), cbBufferSize) }
    fun InitializeFromIStreamRegion(pIStream: CPointer<*>?, ulOffset: ULong, ulMaxSize: ULong): Int = checkHresult(abiIWICStream_17(ptr, pIStream, ulOffset, ulMaxSize))
    fun InitializeFromIStreamRegion(pIStream: CValuesRef<*>?, ulOffset: ULong, ulMaxSize: ULong): Int = memScoped { InitializeFromIStreamRegion(pIStream?.getPointer(this), ulOffset, ulMaxSize) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x135ff860u, 0x22b7u, 0x4ddfu, 0xb0f6218f4f299a43uL)
    }
}

interface IWICStreamImpl : windows.win32.system.com.IStreamImpl {
    fun InitializeFromIStream(pIStream: COpaquePointer?): Int
    fun InitializeFromFilename(wzFileName: COpaquePointer?, dwDesiredAccess: UInt): Int
    fun InitializeFromMemory(pbBuffer: COpaquePointer?, cbBufferSize: UInt): Int
    fun InitializeFromIStreamRegion(pIStream: COpaquePointer?, ulOffset: ULong, ulMaxSize: ULong): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x135ff860u, 0x22b7u, 0x4ddfu, 0xb0f6218f4f299a43uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x135ff860u, 0x22b7u, 0x4ddfu, 0xb0f6218f4f299a43uL), guidOf(0xcu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0xc733a30u, 0x2a1cu, 0x11ceu, 0xade500aa0044773duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWICStreamImpl).Read(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWICStreamImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWICStreamImpl).Seek(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IWICStreamImpl).SetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWICStreamImpl).CopyTo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWICStreamImpl).Commit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWICStreamImpl).Revert() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IWICStreamImpl).LockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt -> implemented(self) { (it as IWICStreamImpl).UnlockRegion(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWICStreamImpl).Stat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICStreamImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICStreamImpl).InitializeFromIStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWICStreamImpl).InitializeFromFilename(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWICStreamImpl).InitializeFromMemory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: ULong -> implemented(self) { (it as IWICStreamImpl).InitializeFromIStreamRegion(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWICStreamProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICStreamProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICStreamProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWICStreamProvider_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWICStreamProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStream(ppIStream: CPointer<*>?): Int = checkHresult(abiIWICStreamProvider_3(ptr, ppIStream))
    fun GetStream(ppIStream: CValuesRef<*>?): Int = memScoped { GetStream(ppIStream?.getPointer(this)) }
    fun GetPersistOptions(pdwPersistOptions: CPointer<*>?): Int = checkHresult(abiIWICStreamProvider_4(ptr, pdwPersistOptions))
    fun GetPersistOptions(pdwPersistOptions: CValuesRef<*>?): Int = memScoped { GetPersistOptions(pdwPersistOptions?.getPointer(this)) }
    fun GetPreferredVendorGUID(pguidPreferredVendor: CPointer<*>?): Int = checkHresult(abiIWICStreamProvider_5(ptr, pguidPreferredVendor))
    fun GetPreferredVendorGUID(pguidPreferredVendor: CValuesRef<*>?): Int = memScoped { GetPreferredVendorGUID(pguidPreferredVendor?.getPointer(this)) }
    fun RefreshStream(): Int = checkHresult(abiIWICStreamProvider_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x449494bcu, 0xb468u, 0x4927u, 0x96d7ba90d31ab505uL)
    }
}

interface IWICStreamProviderImpl {
    fun GetStream(ppIStream: COpaquePointer?): Int
    fun GetPersistOptions(pdwPersistOptions: COpaquePointer?): Int
    fun GetPreferredVendorGUID(pguidPreferredVendor: COpaquePointer?): Int
    fun RefreshStream(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x449494bcu, 0xb468u, 0x4927u, 0x96d7ba90d31ab505uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x449494bcu, 0xb468u, 0x4927u, 0x96d7ba90d31ab505uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICStreamProviderImpl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICStreamProviderImpl).GetPersistOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWICStreamProviderImpl).GetPreferredVendorGUID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWICStreamProviderImpl).RefreshStream() } },
            ))
        }
    }
}

typealias WIC8BIMIptcDigestProperties = Int

const val WIC8BIMIptcDigestPString: Int = 1

const val WIC8BIMIptcDigestIptcDigest: Int = 2

typealias WIC8BIMIptcProperties = Int

const val WIC8BIMIptcPString: Int = 0

const val WIC8BIMIptcEmbeddedIPTC: Int = 1

typealias WIC8BIMResolutionInfoProperties = Int

const val WIC8BIMResolutionInfoPString: Int = 1

const val WIC8BIMResolutionInfoHResolution: Int = 2

const val WIC8BIMResolutionInfoHResolutionUnit: Int = 3

const val WIC8BIMResolutionInfoWidthUnit: Int = 4

const val WIC8BIMResolutionInfoVResolution: Int = 5

const val WIC8BIMResolutionInfoVResolutionUnit: Int = 6

const val WIC8BIMResolutionInfoHeightUnit: Int = 7

typealias WICBitmapAlphaChannelOption = Int

const val WICBitmapUseAlpha: Int = 0

const val WICBitmapUsePremultipliedAlpha: Int = 1

const val WICBitmapIgnoreAlpha: Int = 2

typealias WICBitmapChainType = Int

const val WICBitmapChainType_Alternate: Int = 1

const val WICBitmapChainType_Layer: Int = 2

const val WICBitmapChainType_Preview: Int = 3

const val WICBitmapChainType_Thumbnail: Int = 4

const val WICBitmapChainType_AlphaMap: Int = 5

const val WICBitmapChainType_DepthMap: Int = 6

const val WICBitmapChainType_GainMap: Int = 7

typealias WICBitmapCreateCacheOption = Int

const val WICBitmapNoCache: Int = 0

const val WICBitmapCacheOnDemand: Int = 1

const val WICBitmapCacheOnLoad: Int = 2

typealias WICBitmapDecoderCapabilities = Int

const val WICBitmapDecoderCapabilitySameEncoder: Int = 1

const val WICBitmapDecoderCapabilityCanDecodeAllImages: Int = 2

const val WICBitmapDecoderCapabilityCanDecodeSomeImages: Int = 4

const val WICBitmapDecoderCapabilityCanEnumerateMetadata: Int = 8

const val WICBitmapDecoderCapabilityCanDecodeThumbnail: Int = 16

typealias WICBitmapDitherType = Int

const val WICBitmapDitherTypeNone: Int = 0

const val WICBitmapDitherTypeSolid: Int = 0

const val WICBitmapDitherTypeOrdered4x4: Int = 1

const val WICBitmapDitherTypeOrdered8x8: Int = 2

const val WICBitmapDitherTypeOrdered16x16: Int = 3

const val WICBitmapDitherTypeSpiral4x4: Int = 4

const val WICBitmapDitherTypeSpiral8x8: Int = 5

const val WICBitmapDitherTypeDualSpiral4x4: Int = 6

const val WICBitmapDitherTypeDualSpiral8x8: Int = 7

const val WICBitmapDitherTypeErrorDiffusion: Int = 8

typealias WICBitmapEncoderCacheOption = Int

const val WICBitmapEncoderCacheInMemory: Int = 0

const val WICBitmapEncoderCacheTempFile: Int = 1

const val WICBitmapEncoderNoCache: Int = 2

typealias WICBitmapInterpolationMode = Int

const val WICBitmapInterpolationModeNearestNeighbor: Int = 0

const val WICBitmapInterpolationModeLinear: Int = 1

const val WICBitmapInterpolationModeCubic: Int = 2

const val WICBitmapInterpolationModeFant: Int = 3

const val WICBitmapInterpolationModeHighQualityCubic: Int = 4

typealias WICBitmapLockFlags = Int

const val WICBitmapLockRead: Int = 1

const val WICBitmapLockWrite: Int = 2

typealias WICBitmapPaletteType = Int

const val WICBitmapPaletteTypeCustom: Int = 0

const val WICBitmapPaletteTypeMedianCut: Int = 1

const val WICBitmapPaletteTypeFixedBW: Int = 2

const val WICBitmapPaletteTypeFixedHalftone8: Int = 3

const val WICBitmapPaletteTypeFixedHalftone27: Int = 4

const val WICBitmapPaletteTypeFixedHalftone64: Int = 5

const val WICBitmapPaletteTypeFixedHalftone125: Int = 6

const val WICBitmapPaletteTypeFixedHalftone216: Int = 7

const val WICBitmapPaletteTypeFixedWebPalette: Int = 7

const val WICBitmapPaletteTypeFixedHalftone252: Int = 8

const val WICBitmapPaletteTypeFixedHalftone256: Int = 9

const val WICBitmapPaletteTypeFixedGray4: Int = 10

const val WICBitmapPaletteTypeFixedGray16: Int = 11

const val WICBitmapPaletteTypeFixedGray256: Int = 12

class WICBitmapPattern(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Position: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Pattern: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Mask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var EndOfStream: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class WICBitmapPlane(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Format: GUID get() = memberAt(0L)
    var pbBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbStride: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cbBufferSize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class WICBitmapPlaneDescription(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val Format: GUID get() = memberAt(0L)
    var Width: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Height: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias WICBitmapToneMappingMode = Int

const val WICBitmapToneMappingMode_None: Int = 0

const val WICBitmapToneMappingMode_Default: Int = 1

const val WICBitmapToneMappingMode_D2D: Int = 2

const val WICBitmapToneMappingMode_GainMap: Int = 3

typealias WICBitmapTransformOptions = Int

const val WICBitmapTransformRotate0: Int = 0

const val WICBitmapTransformRotate90: Int = 1

const val WICBitmapTransformRotate180: Int = 2

const val WICBitmapTransformRotate270: Int = 3

const val WICBitmapTransformFlipHorizontal: Int = 8

const val WICBitmapTransformFlipVertical: Int = 16

typealias WICColorContextType = Int

const val WICColorContextUninitialized: Int = 0

const val WICColorContextProfile: Int = 1

const val WICColorContextExifColorSpace: Int = 2

typealias WICComponentEnumerateOptions = Int

const val WICComponentEnumerateDefault: Int = 0

const val WICComponentEnumerateRefresh: Int = 1

const val WICComponentEnumerateDisabled: Int = -2147483648

const val WICComponentEnumerateUnsigned: Int = 1073741824

const val WICComponentEnumerateBuiltInOnly: Int = 536870912

typealias WICComponentSigning = Int

const val WICComponentSigned: Int = 1

const val WICComponentUnsigned: Int = 2

const val WICComponentSafe: Int = 4

const val WICComponentDisabled: Int = -2147483648

typealias WICComponentType = Int

const val WICDecoder: Int = 1

const val WICEncoder: Int = 2

const val WICPixelFormatConverter: Int = 4

const val WICMetadataReader: Int = 8

const val WICMetadataWriter: Int = 16

const val WICPixelFormat: Int = 32

const val WICAllComponents: Int = 63

typealias WICDdsAlphaMode = Int

const val WICDdsAlphaModeUnknown: Int = 0

const val WICDdsAlphaModeStraight: Int = 1

const val WICDdsAlphaModePremultiplied: Int = 2

const val WICDdsAlphaModeOpaque: Int = 3

const val WICDdsAlphaModeCustom: Int = 4

typealias WICDdsDimension = Int

const val WICDdsTexture1D: Int = 0

const val WICDdsTexture2D: Int = 1

const val WICDdsTexture3D: Int = 2

const val WICDdsTextureCube: Int = 3

class WICDdsFormatInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var DxgiFormat: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var BytesPerBlock: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var BlockWidth: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var BlockHeight: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class WICDdsParameters(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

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
    var Depth: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MipLevels: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ArraySize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DxgiFormat: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var Dimension: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var AlphaMode: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

typealias WICDecodeOptions = Int

const val WICDecodeMetadataCacheOnDemand: Int = 0

const val WICDecodeMetadataCacheOnLoad: Int = 1

typealias WICGainMapProperties = Int

const val WICGainMapMetadata: Int = 1

typealias WICGifApplicationExtensionProperties = Int

const val WICGifApplicationExtensionApplication: Int = 1

const val WICGifApplicationExtensionData: Int = 2

typealias WICGifCommentExtensionProperties = Int

const val WICGifCommentExtensionText: Int = 1

typealias WICGifGraphicControlExtensionProperties = Int

const val WICGifGraphicControlExtensionDisposal: Int = 1

const val WICGifGraphicControlExtensionUserInputFlag: Int = 2

const val WICGifGraphicControlExtensionTransparencyFlag: Int = 3

const val WICGifGraphicControlExtensionDelay: Int = 4

const val WICGifGraphicControlExtensionTransparentColorIndex: Int = 5

typealias WICGifImageDescriptorProperties = Int

const val WICGifImageDescriptorLeft: Int = 1

const val WICGifImageDescriptorTop: Int = 2

const val WICGifImageDescriptorWidth: Int = 3

const val WICGifImageDescriptorHeight: Int = 4

const val WICGifImageDescriptorLocalColorTableFlag: Int = 5

const val WICGifImageDescriptorInterlaceFlag: Int = 6

const val WICGifImageDescriptorSortFlag: Int = 7

const val WICGifImageDescriptorLocalColorTableSize: Int = 8

typealias WICGifLogicalScreenDescriptorProperties = Int

const val WICGifLogicalScreenSignature: Int = 1

const val WICGifLogicalScreenDescriptorWidth: Int = 2

const val WICGifLogicalScreenDescriptorHeight: Int = 3

const val WICGifLogicalScreenDescriptorGlobalColorTableFlag: Int = 4

const val WICGifLogicalScreenDescriptorColorResolution: Int = 5

const val WICGifLogicalScreenDescriptorSortFlag: Int = 6

const val WICGifLogicalScreenDescriptorGlobalColorTableSize: Int = 7

const val WICGifLogicalScreenDescriptorBackgroundColorIndex: Int = 8

const val WICGifLogicalScreenDescriptorPixelAspectRatio: Int = 9

typealias WICHeifCompressionOption = Int

const val WICHeifCompressionDontCare: Int = 0

const val WICHeifCompressionNone: Int = 1

const val WICHeifCompressionHEVC: Int = 2

const val WICHeifCompressionAV1: Int = 3

const val WICHeifCompressionJpegXL: Int = 4

const val WICHeifCompressionBrotli: Int = 5

const val WICHeifCompressionDeflate: Int = 6

typealias WICHeifHdrProperties = Int

const val WICHeifHdrMaximumLuminanceLevel: Int = 1

const val WICHeifHdrMaximumFrameAverageLuminanceLevel: Int = 2

const val WICHeifHdrMinimumMasteringDisplayLuminanceLevel: Int = 3

const val WICHeifHdrMaximumMasteringDisplayLuminanceLevel: Int = 4

const val WICHeifHdrCustomVideoPrimaries: Int = 5

typealias WICHeifProperties = Int

const val WICHeifOrientation: Int = 1

const val WICHeifLayeredImageCanvasColor: Int = 2

const val WICHeifLayeredImageLayerPositions: Int = 3

class WICImageParameters(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val PixelFormat: windows.win32.graphics.direct2d.common.D2D1_PIXEL_FORMAT get() = memberAt(0L)
    var DpiX: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var DpiY: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var Top: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var Left: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var PixelWidth: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var PixelHeight: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

typealias WICJpegChrominanceProperties = Int

const val WICJpegChrominanceTable: Int = 1

typealias WICJpegCommentProperties = Int

const val WICJpegCommentText: Int = 1

class WICJpegFrameHeader(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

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
    var TransferMatrix: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ScanType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var cComponents: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ComponentIdentifiers: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var SampleFactors: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var QuantizationTableIndices: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

typealias WICJpegIndexingOptions = Int

const val WICJpegIndexingOptionsGenerateOnDemand: Int = 0

const val WICJpegIndexingOptionsGenerateOnLoad: Int = 1

typealias WICJpegLuminanceProperties = Int

const val WICJpegLuminanceTable: Int = 1

class WICJpegScanHeader(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var cComponents: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var RestartInterval: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ComponentSelectors: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var HuffmanTableIndices: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var StartSpectralSelection: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var EndSpectralSelection: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var SuccessiveApproximationHigh: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var SuccessiveApproximationLow: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
}

typealias WICJpegScanType = Int

const val WICJpegScanTypeInterleaved: Int = 0

const val WICJpegScanTypePlanarComponents: Int = 1

const val WICJpegScanTypeProgressive: Int = 2

typealias WICJpegTransferMatrix = Int

const val WICJpegTransferMatrixIdentity: Int = 0

const val WICJpegTransferMatrixBT601: Int = 1

typealias WICJpegXLAnimFrameProperties = Int

const val WICJpegXLAnimFrameDurationInTicks: Int = 1

const val WICJpegXLAnimFrameName: Int = 2

typealias WICJpegXLAnimProperties = Int

const val WICJpegXLAnimLoopCount: Int = 1

const val WICJpegXLAnimFrameTicksPerSecondNumerator: Int = 2

const val WICJpegXLAnimFrameTicksPerSecondDenominator: Int = 3

typealias WICJpegYCrCbSubsamplingOption = Int

const val WICJpegYCrCbSubsamplingDefault: Int = 0

const val WICJpegYCrCbSubsampling420: Int = 1

const val WICJpegYCrCbSubsampling422: Int = 2

const val WICJpegYCrCbSubsampling444: Int = 3

const val WICJpegYCrCbSubsampling440: Int = 4

typealias WICMetadataCreationOptions = Int

const val WICMetadataCreationDefault: Int = 0

const val WICMetadataCreationAllowUnknown: Int = 0

const val WICMetadataCreationFailUnknown: Int = 65536

const val WICMetadataCreationMask: Int = -65536

class WICMetadataHeader(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Position: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Header: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var DataOffset: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class WICMetadataPattern(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Position: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Pattern: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Mask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var DataOffset: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

typealias WICNamedWhitePoint = Int

const val WICWhitePointDefault: Int = 1

const val WICWhitePointDaylight: Int = 2

const val WICWhitePointCloudy: Int = 4

const val WICWhitePointShade: Int = 8

const val WICWhitePointTungsten: Int = 16

const val WICWhitePointFluorescent: Int = 32

const val WICWhitePointFlash: Int = 64

const val WICWhitePointUnderwater: Int = 128

const val WICWhitePointCustom: Int = 256

const val WICWhitePointAutoWhiteBalance: Int = 512

const val WICWhitePointAsShot: Int = 1

typealias WICPersistOptions = Int

const val WICPersistOptionDefault: Int = 0

const val WICPersistOptionLittleEndian: Int = 0

const val WICPersistOptionBigEndian: Int = 1

const val WICPersistOptionStrictFormat: Int = 2

const val WICPersistOptionNoCacheStream: Int = 4

const val WICPersistOptionPreferUTF8: Int = 8

const val WICPersistOptionMask: Int = 65535

typealias WICPixelFormatNumericRepresentation = Int

const val WICPixelFormatNumericRepresentationUnspecified: Int = 0

const val WICPixelFormatNumericRepresentationIndexed: Int = 1

const val WICPixelFormatNumericRepresentationUnsignedInteger: Int = 2

const val WICPixelFormatNumericRepresentationSignedInteger: Int = 3

const val WICPixelFormatNumericRepresentationFixed: Int = 4

const val WICPixelFormatNumericRepresentationFloat: Int = 5

typealias WICPlanarOptions = Int

const val WICPlanarOptionsDefault: Int = 0

const val WICPlanarOptionsPreserveSubsampling: Int = 1

typealias WICPngBkgdProperties = Int

const val WICPngBkgdBackgroundColor: Int = 1

typealias WICPngChrmProperties = Int

const val WICPngChrmWhitePointX: Int = 1

const val WICPngChrmWhitePointY: Int = 2

const val WICPngChrmRedX: Int = 3

const val WICPngChrmRedY: Int = 4

const val WICPngChrmGreenX: Int = 5

const val WICPngChrmGreenY: Int = 6

const val WICPngChrmBlueX: Int = 7

const val WICPngChrmBlueY: Int = 8

typealias WICPngFilterOption = Int

const val WICPngFilterUnspecified: Int = 0

const val WICPngFilterNone: Int = 1

const val WICPngFilterSub: Int = 2

const val WICPngFilterUp: Int = 3

const val WICPngFilterAverage: Int = 4

const val WICPngFilterPaeth: Int = 5

const val WICPngFilterAdaptive: Int = 6

typealias WICPngGamaProperties = Int

const val WICPngGamaGamma: Int = 1

typealias WICPngHistProperties = Int

const val WICPngHistFrequencies: Int = 1

typealias WICPngIccpProperties = Int

const val WICPngIccpProfileName: Int = 1

const val WICPngIccpProfileData: Int = 2

typealias WICPngItxtProperties = Int

const val WICPngItxtKeyword: Int = 1

const val WICPngItxtCompressionFlag: Int = 2

const val WICPngItxtLanguageTag: Int = 3

const val WICPngItxtTranslatedKeyword: Int = 4

const val WICPngItxtText: Int = 5

typealias WICPngSrgbProperties = Int

const val WICPngSrgbRenderingIntent: Int = 1

typealias WICPngTimeProperties = Int

const val WICPngTimeYear: Int = 1

const val WICPngTimeMonth: Int = 2

const val WICPngTimeDay: Int = 3

const val WICPngTimeHour: Int = 4

const val WICPngTimeMinute: Int = 5

const val WICPngTimeSecond: Int = 6

typealias WICProgressNotification = Int

const val WICProgressNotificationBegin: Int = 65536

const val WICProgressNotificationEnd: Int = 131072

const val WICProgressNotificationFrequent: Int = 262144

const val WICProgressNotificationAll: Int = -65536

typealias WICProgressOperation = Int

const val WICProgressOperationCopyPixels: Int = 1

const val WICProgressOperationWritePixels: Int = 2

const val WICProgressOperationAll: Int = 65535

typealias WICRawCapabilities = Int

const val WICRawCapabilityNotSupported: Int = 0

const val WICRawCapabilityGetSupported: Int = 1

const val WICRawCapabilityFullySupported: Int = 2

class WICRawCapabilitiesInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CodecMajorVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CodecMinorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ExposureCompensationSupport: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var ContrastSupport: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var RGBWhitePointSupport: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var NamedWhitePointSupport: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var NamedWhitePointSupportMask: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var KelvinWhitePointSupport: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var GammaSupport: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var TintSupport: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var SaturationSupport: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var SharpnessSupport: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var NoiseReductionSupport: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var DestinationColorProfileSupport: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var ToneCurveSupport: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var RotationSupport: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var RenderModeSupport: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
}

typealias WICRawParameterSet = Int

const val WICAsShotParameterSet: Int = 1

const val WICUserAdjustedParameterSet: Int = 2

const val WICAutoAdjustedParameterSet: Int = 3

typealias WICRawRenderMode = Int

const val WICRawRenderModeDraft: Int = 1

const val WICRawRenderModeNormal: Int = 2

const val WICRawRenderModeBestQuality: Int = 3

typealias WICRawRotationCapabilities = Int

const val WICRawRotationCapabilityNotSupported: Int = 0

const val WICRawRotationCapabilityGetSupported: Int = 1

const val WICRawRotationCapabilityNinetyDegreesSupported: Int = 2

const val WICRawRotationCapabilityFullySupported: Int = 3

class WICRawToneCurve(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cPoints: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val aPoints: CPointer<WICRawToneCurvePoint> get() = arrayMemberAt(8L)
}

class WICRawToneCurvePoint(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Input: Double
        get() = memberAt<DoubleVar>(0L).value
        set(value) {
            memberAt<DoubleVar>(0L).value = value
        }
    var Output: Double
        get() = memberAt<DoubleVar>(8L).value
        set(value) {
            memberAt<DoubleVar>(8L).value = value
        }
}

class WICRect(rawPtr: NativePtr) : CStructVar(rawPtr) {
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

typealias WICSectionAccessLevel = Int

const val WICSectionAccessLevelRead: Int = 1

const val WICSectionAccessLevelReadWrite: Int = 3

typealias WICTiffCompressionOption = Int

const val WICTiffCompressionDontCare: Int = 0

const val WICTiffCompressionNone: Int = 1

const val WICTiffCompressionCCITT3: Int = 2

const val WICTiffCompressionCCITT4: Int = 3

const val WICTiffCompressionLZW: Int = 4

const val WICTiffCompressionRLE: Int = 5

const val WICTiffCompressionZIP: Int = 6

const val WICTiffCompressionLZWHDifferencing: Int = 7

typealias WICWebpAnimProperties = Int

const val WICWebpAnimLoopCount: Int = 1

typealias WICWebpAnmfProperties = Int

const val WICWebpAnmfFrameDuration: Int = 1

