@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.colorsystem

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(122)

val CATID_WcsPlugin: CValue<GUID> get() = guidOf(0xa0b402e0u, 0x8240u, 0x405fu, 0x8a168a5b4df2f0dduL)

const val MAX_COLOR_CHANNELS: UInt = 0x8u

const val INTENT_PERCEPTUAL: UInt = 0x0u

const val INTENT_RELATIVE_COLORIMETRIC: UInt = 0x1u

const val INTENT_SATURATION: UInt = 0x2u

const val INTENT_ABSOLUTE_COLORIMETRIC: UInt = 0x3u

const val FLAG_EMBEDDEDPROFILE: UInt = 0x1u

const val FLAG_DEPENDENTONDATA: UInt = 0x2u

const val FLAG_ENABLE_CHROMATIC_ADAPTATION: UInt = 0x2000000u

const val ATTRIB_TRANSPARENCY: UInt = 0x1u

const val ATTRIB_MATTE: UInt = 0x2u

const val PROFILE_FILENAME: UInt = 0x1u

const val PROFILE_MEMBUFFER: UInt = 0x2u

const val PROFILE_READ: UInt = 0x1u

const val PROFILE_READWRITE: UInt = 0x2u

const val INDEX_DONT_CARE: UInt = 0x0u

const val CMM_FROM_PROFILE: UInt = 0x0u

const val ENUM_TYPE_VERSION: UInt = 0x300u

const val ET_DEVICENAME: UInt = 0x1u

const val ET_MEDIATYPE: UInt = 0x2u

const val ET_DITHERMODE: UInt = 0x4u

const val ET_RESOLUTION: UInt = 0x8u

const val ET_CMMTYPE: UInt = 0x10u

const val ET_CLASS: UInt = 0x20u

const val ET_DATACOLORSPACE: UInt = 0x40u

const val ET_CONNECTIONSPACE: UInt = 0x80u

const val ET_SIGNATURE: UInt = 0x100u

const val ET_PLATFORM: UInt = 0x200u

const val ET_PROFILEFLAGS: UInt = 0x400u

const val ET_MANUFACTURER: UInt = 0x800u

const val ET_MODEL: UInt = 0x1000u

const val ET_ATTRIBUTES: UInt = 0x2000u

const val ET_RENDERINGINTENT: UInt = 0x4000u

const val ET_CREATOR: UInt = 0x8000u

const val ET_DEVICECLASS: UInt = 0x10000u

const val ET_STANDARDDISPLAYCOLOR: UInt = 0x20000u

const val ET_EXTENDEDDISPLAYCOLOR: UInt = 0x40000u

const val PROOF_MODE: UInt = 0x1u

const val NORMAL_MODE: UInt = 0x2u

const val BEST_MODE: UInt = 0x3u

const val ENABLE_GAMUT_CHECKING: UInt = 0x10000u

const val USE_RELATIVE_COLORIMETRIC: UInt = 0x20000u

const val FAST_TRANSLATE: UInt = 0x40000u

const val PRESERVEBLACK: UInt = 0x100000u

const val WCS_ALWAYS: UInt = 0x200000u

const val SEQUENTIAL_TRANSFORM: UInt = 0x80800000u

const val RESERVED: UInt = 0x80000000u

const val CSA_A: UInt = 0x1u

const val CSA_ABC: UInt = 0x2u

const val CSA_DEF: UInt = 0x3u

const val CSA_DEFG: UInt = 0x4u

const val CSA_GRAY: UInt = 0x5u

const val CSA_RGB: UInt = 0x6u

const val CSA_CMYK: UInt = 0x7u

const val CSA_Lab: UInt = 0x8u

const val CMM_WIN_VERSION: UInt = 0x0u

const val CMM_IDENT: UInt = 0x1u

const val CMM_DRIVER_VERSION: UInt = 0x2u

const val CMM_DLL_VERSION: UInt = 0x3u

const val CMM_VERSION: UInt = 0x4u

const val CMM_DESCRIPTION: UInt = 0x5u

const val CMM_LOGOICON: UInt = 0x6u

const val CMS_FORWARD: UInt = 0x0u

const val CMS_BACKWARD: UInt = 0x1u

const val COLOR_MATCH_VERSION: UInt = 0x200u

const val CMS_DISABLEICM: UInt = 0x1u

const val CMS_ENABLEPROOFING: UInt = 0x2u

const val CMS_SETRENDERINTENT: UInt = 0x4u

const val CMS_SETPROOFINTENT: UInt = 0x8u

const val CMS_SETMONITORPROFILE: UInt = 0x10u

const val CMS_SETPRINTERPROFILE: UInt = 0x20u

const val CMS_SETTARGETPROFILE: UInt = 0x40u

const val CMS_USEHOOK: UInt = 0x80u

const val CMS_USEAPPLYCALLBACK: UInt = 0x100u

const val CMS_USEDESCRIPTION: UInt = 0x200u

const val CMS_DISABLEINTENT: UInt = 0x400u

const val CMS_DISABLERENDERINTENT: UInt = 0x800u

const val CMS_MONITOROVERFLOW: Int = -2147483648

const val CMS_PRINTEROVERFLOW: Int = 1073741824

const val CMS_TARGETOVERFLOW: Int = 536870912

const val DONT_USE_EMBEDDED_WCS_PROFILES: Int = 1

const val WCS_DEFAULT: Int = 0

const val WCS_ICCONLY: Int = 65536

fun SetICMMode(hdc: CPointer<*>?, mode: Int): Int = proc(procs, 0, "GDI32.dll", "SetICMMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), mode)

fun SetICMMode(hdc: CValuesRef<*>?, mode: Int): Int = memScoped { SetICMMode(hdc?.getPointer(this), mode) }

fun CheckColorsInGamut(hdc: CPointer<*>?, lpRGBTriple: CPointer<*>?, dlpBuffer: CPointer<*>?, nCount: UInt): Int = proc(procs, 1, "GDI32.dll", "CheckColorsInGamut").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hdc), address(lpRGBTriple), address(dlpBuffer), nCount.toInt())

fun CheckColorsInGamut(hdc: CValuesRef<*>?, lpRGBTriple: CValuesRef<*>?, dlpBuffer: CValuesRef<*>?, nCount: UInt): Int = memScoped { CheckColorsInGamut(hdc?.getPointer(this), lpRGBTriple?.getPointer(this), dlpBuffer?.getPointer(this), nCount) }

fun GetColorSpace(hdc: CPointer<*>?): COpaquePointer? = proc(procs, 2, "GDI32.dll", "GetColorSpace").toCPointer<CFunction<(Long) -> Long>>()!!(address(hdc)).toCPointer<COpaque>()

fun GetColorSpace(hdc: CValuesRef<*>?): COpaquePointer? = memScoped { GetColorSpace(hdc?.getPointer(this)) }

fun GetLogColorSpaceA(hColorSpace: CPointer<*>?, lpBuffer: CPointer<*>?, nSize: UInt): Int = proc(procs, 3, "GDI32.dll", "GetLogColorSpaceA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hColorSpace), address(lpBuffer), nSize.toInt())

fun GetLogColorSpaceA(hColorSpace: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nSize: UInt): Int = memScoped { GetLogColorSpaceA(hColorSpace?.getPointer(this), lpBuffer?.getPointer(this), nSize) }

fun GetLogColorSpaceW(hColorSpace: CPointer<*>?, lpBuffer: CPointer<*>?, nSize: UInt): Int = proc(procs, 4, "GDI32.dll", "GetLogColorSpaceW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hColorSpace), address(lpBuffer), nSize.toInt())

fun GetLogColorSpaceW(hColorSpace: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, nSize: UInt): Int = memScoped { GetLogColorSpaceW(hColorSpace?.getPointer(this), lpBuffer?.getPointer(this), nSize) }

fun CreateColorSpaceA(lplcs: CPointer<*>?): COpaquePointer? = proc(procs, 5, "GDI32.dll", "CreateColorSpaceA").toCPointer<CFunction<(Long) -> Long>>()!!(address(lplcs)).toCPointer<COpaque>()

fun CreateColorSpaceA(lplcs: CValuesRef<*>?): COpaquePointer? = memScoped { CreateColorSpaceA(lplcs?.getPointer(this)) }

fun CreateColorSpaceW(lplcs: CPointer<*>?): COpaquePointer? = proc(procs, 6, "GDI32.dll", "CreateColorSpaceW").toCPointer<CFunction<(Long) -> Long>>()!!(address(lplcs)).toCPointer<COpaque>()

fun CreateColorSpaceW(lplcs: CValuesRef<*>?): COpaquePointer? = memScoped { CreateColorSpaceW(lplcs?.getPointer(this)) }

fun SetColorSpace(hdc: CPointer<*>?, hcs: CPointer<*>?): COpaquePointer? = proc(procs, 7, "GDI32.dll", "SetColorSpace").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hdc), address(hcs)).toCPointer<COpaque>()

fun SetColorSpace(hdc: CValuesRef<*>?, hcs: CValuesRef<*>?): COpaquePointer? = memScoped { SetColorSpace(hdc?.getPointer(this), hcs?.getPointer(this)) }

fun DeleteColorSpace(hcs: CPointer<*>?): Int = proc(procs, 8, "GDI32.dll", "DeleteColorSpace").toCPointer<CFunction<(Long) -> Int>>()!!(address(hcs))

fun DeleteColorSpace(hcs: CValuesRef<*>?): Int = memScoped { DeleteColorSpace(hcs?.getPointer(this)) }

fun GetICMProfileA(hdc: CPointer<*>?, pBufSize: CPointer<*>?, pszFilename: CPointer<*>?): Int = proc(procs, 9, "GDI32.dll", "GetICMProfileA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hdc), address(pBufSize), address(pszFilename))

fun GetICMProfileA(hdc: CValuesRef<*>?, pBufSize: CValuesRef<*>?, pszFilename: CValuesRef<*>?): Int = memScoped { GetICMProfileA(hdc?.getPointer(this), pBufSize?.getPointer(this), pszFilename?.getPointer(this)) }

fun GetICMProfileW(hdc: CPointer<*>?, pBufSize: CPointer<*>?, pszFilename: CPointer<*>?): Int = proc(procs, 10, "GDI32.dll", "GetICMProfileW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hdc), address(pBufSize), address(pszFilename))

fun GetICMProfileW(hdc: CValuesRef<*>?, pBufSize: CValuesRef<*>?, pszFilename: CValuesRef<*>?): Int = memScoped { GetICMProfileW(hdc?.getPointer(this), pBufSize?.getPointer(this), pszFilename?.getPointer(this)) }

fun SetICMProfileA(hdc: CPointer<*>?, lpFileName: CPointer<*>?): Int = proc(procs, 11, "GDI32.dll", "SetICMProfileA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lpFileName))

fun SetICMProfileA(hdc: CValuesRef<*>?, lpFileName: CValuesRef<*>?): Int = memScoped { SetICMProfileA(hdc?.getPointer(this), lpFileName?.getPointer(this)) }

fun SetICMProfileW(hdc: CPointer<*>?, lpFileName: CPointer<*>?): Int = proc(procs, 12, "GDI32.dll", "SetICMProfileW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lpFileName))

fun SetICMProfileW(hdc: CValuesRef<*>?, lpFileName: CValuesRef<*>?): Int = memScoped { SetICMProfileW(hdc?.getPointer(this), lpFileName?.getPointer(this)) }

fun GetDeviceGammaRamp(hdc: CPointer<*>?, lpRamp: CPointer<*>?): Int = proc(procs, 13, "GDI32.dll", "GetDeviceGammaRamp").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lpRamp))

fun GetDeviceGammaRamp(hdc: CValuesRef<*>?, lpRamp: CValuesRef<*>?): Int = memScoped { GetDeviceGammaRamp(hdc?.getPointer(this), lpRamp?.getPointer(this)) }

fun SetDeviceGammaRamp(hdc: CPointer<*>?, lpRamp: CPointer<*>?): Int = proc(procs, 14, "GDI32.dll", "SetDeviceGammaRamp").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lpRamp))

fun SetDeviceGammaRamp(hdc: CValuesRef<*>?, lpRamp: CValuesRef<*>?): Int = memScoped { SetDeviceGammaRamp(hdc?.getPointer(this), lpRamp?.getPointer(this)) }

fun ColorMatchToTarget(hdc: CPointer<*>?, hdcTarget: CPointer<*>?, action: UInt): Int = proc(procs, 15, "GDI32.dll", "ColorMatchToTarget").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hdc), address(hdcTarget), action.toInt())

fun ColorMatchToTarget(hdc: CValuesRef<*>?, hdcTarget: CValuesRef<*>?, action: UInt): Int = memScoped { ColorMatchToTarget(hdc?.getPointer(this), hdcTarget?.getPointer(this), action) }

fun EnumICMProfilesA(hdc: CPointer<*>?, proc0: CPointer<*>?, param2: Long): Int = proc(procs, 16, "GDI32.dll", "EnumICMProfilesA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hdc), address(proc0), param2)

fun EnumICMProfilesA(hdc: CValuesRef<*>?, proc0: CValuesRef<*>?, param2: Long): Int = memScoped { EnumICMProfilesA(hdc?.getPointer(this), proc0?.getPointer(this), param2) }

fun EnumICMProfilesW(hdc: CPointer<*>?, proc0: CPointer<*>?, param2: Long): Int = proc(procs, 17, "GDI32.dll", "EnumICMProfilesW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hdc), address(proc0), param2)

fun EnumICMProfilesW(hdc: CValuesRef<*>?, proc0: CValuesRef<*>?, param2: Long): Int = memScoped { EnumICMProfilesW(hdc?.getPointer(this), proc0?.getPointer(this), param2) }

fun UpdateICMRegKeyA(reserved: UInt, lpszCMID: CPointer<*>?, lpszFileName: CPointer<*>?, command: UInt): Int = proc(procs, 18, "GDI32.dll", "UpdateICMRegKeyA").toCPointer<CFunction<(Int, Long, Long, Int) -> Int>>()!!(reserved.toInt(), address(lpszCMID), address(lpszFileName), command.toInt())

fun UpdateICMRegKeyA(reserved: UInt, lpszCMID: CValuesRef<*>?, lpszFileName: CValuesRef<*>?, command: UInt): Int = memScoped { UpdateICMRegKeyA(reserved, lpszCMID?.getPointer(this), lpszFileName?.getPointer(this), command) }

fun UpdateICMRegKeyW(reserved: UInt, lpszCMID: CPointer<*>?, lpszFileName: CPointer<*>?, command: UInt): Int = proc(procs, 19, "GDI32.dll", "UpdateICMRegKeyW").toCPointer<CFunction<(Int, Long, Long, Int) -> Int>>()!!(reserved.toInt(), address(lpszCMID), address(lpszFileName), command.toInt())

fun UpdateICMRegKeyW(reserved: UInt, lpszCMID: CValuesRef<*>?, lpszFileName: CValuesRef<*>?, command: UInt): Int = memScoped { UpdateICMRegKeyW(reserved, lpszCMID?.getPointer(this), lpszFileName?.getPointer(this), command) }

fun ColorCorrectPalette(hdc: CPointer<*>?, hPal: CPointer<*>?, deFirst: UInt, num: UInt): Int = proc(procs, 20, "GDI32.dll", "ColorCorrectPalette").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hdc), address(hPal), deFirst.toInt(), num.toInt())

fun ColorCorrectPalette(hdc: CValuesRef<*>?, hPal: CValuesRef<*>?, deFirst: UInt, num: UInt): Int = memScoped { ColorCorrectPalette(hdc?.getPointer(this), hPal?.getPointer(this), deFirst, num) }

fun OpenColorProfileA(pProfile: CPointer<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, dwCreationMode: UInt): Long = proc(procs, 21, "mscms.dll", "OpenColorProfileA").toCPointer<CFunction<(Long, Int, Int, Int) -> Long>>()!!(address(pProfile), dwDesiredAccess.toInt(), dwShareMode.toInt(), dwCreationMode.toInt())

fun OpenColorProfileA(pProfile: CValuesRef<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, dwCreationMode: UInt): Long = memScoped { OpenColorProfileA(pProfile?.getPointer(this), dwDesiredAccess, dwShareMode, dwCreationMode) }

fun OpenColorProfileW(pProfile: CPointer<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, dwCreationMode: UInt): Long = proc(procs, 22, "mscms.dll", "OpenColorProfileW").toCPointer<CFunction<(Long, Int, Int, Int) -> Long>>()!!(address(pProfile), dwDesiredAccess.toInt(), dwShareMode.toInt(), dwCreationMode.toInt())

fun OpenColorProfileW(pProfile: CValuesRef<*>?, dwDesiredAccess: UInt, dwShareMode: UInt, dwCreationMode: UInt): Long = memScoped { OpenColorProfileW(pProfile?.getPointer(this), dwDesiredAccess, dwShareMode, dwCreationMode) }

fun CloseColorProfile(hProfile: Long): Int = proc(procs, 23, "mscms.dll", "CloseColorProfile").toCPointer<CFunction<(Long) -> Int>>()!!(hProfile)

fun GetColorProfileFromHandle(hProfile: Long, pProfile: CPointer<*>?, pcbProfile: CPointer<*>?): Int = proc(procs, 24, "mscms.dll", "GetColorProfileFromHandle").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hProfile, address(pProfile), address(pcbProfile))

fun GetColorProfileFromHandle(hProfile: Long, pProfile: CValuesRef<*>?, pcbProfile: CValuesRef<*>?): Int = memScoped { GetColorProfileFromHandle(hProfile, pProfile?.getPointer(this), pcbProfile?.getPointer(this)) }

fun IsColorProfileValid(hProfile: Long, pbValid: CPointer<*>?): Int = proc(procs, 25, "mscms.dll", "IsColorProfileValid").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hProfile, address(pbValid))

fun IsColorProfileValid(hProfile: Long, pbValid: CValuesRef<*>?): Int = memScoped { IsColorProfileValid(hProfile, pbValid?.getPointer(this)) }

fun CreateProfileFromLogColorSpaceA(pLogColorSpace: CPointer<*>?, pProfile: CPointer<*>?): Int = proc(procs, 26, "mscms.dll", "CreateProfileFromLogColorSpaceA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pLogColorSpace), address(pProfile))

fun CreateProfileFromLogColorSpaceA(pLogColorSpace: CValuesRef<*>?, pProfile: CValuesRef<*>?): Int = memScoped { CreateProfileFromLogColorSpaceA(pLogColorSpace?.getPointer(this), pProfile?.getPointer(this)) }

fun CreateProfileFromLogColorSpaceW(pLogColorSpace: CPointer<*>?, pProfile: CPointer<*>?): Int = proc(procs, 27, "mscms.dll", "CreateProfileFromLogColorSpaceW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pLogColorSpace), address(pProfile))

fun CreateProfileFromLogColorSpaceW(pLogColorSpace: CValuesRef<*>?, pProfile: CValuesRef<*>?): Int = memScoped { CreateProfileFromLogColorSpaceW(pLogColorSpace?.getPointer(this), pProfile?.getPointer(this)) }

fun GetCountColorProfileElements(hProfile: Long, pnElementCount: CPointer<*>?): Int = proc(procs, 28, "mscms.dll", "GetCountColorProfileElements").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hProfile, address(pnElementCount))

fun GetCountColorProfileElements(hProfile: Long, pnElementCount: CValuesRef<*>?): Int = memScoped { GetCountColorProfileElements(hProfile, pnElementCount?.getPointer(this)) }

fun GetColorProfileHeader(hProfile: Long, pHeader: CPointer<*>?): Int = proc(procs, 29, "mscms.dll", "GetColorProfileHeader").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hProfile, address(pHeader))

fun GetColorProfileHeader(hProfile: Long, pHeader: CValuesRef<*>?): Int = memScoped { GetColorProfileHeader(hProfile, pHeader?.getPointer(this)) }

fun GetColorProfileElementTag(hProfile: Long, dwIndex: UInt, pTag: CPointer<*>?): Int = proc(procs, 30, "mscms.dll", "GetColorProfileElementTag").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hProfile, dwIndex.toInt(), address(pTag))

fun GetColorProfileElementTag(hProfile: Long, dwIndex: UInt, pTag: CValuesRef<*>?): Int = memScoped { GetColorProfileElementTag(hProfile, dwIndex, pTag?.getPointer(this)) }

fun IsColorProfileTagPresent(hProfile: Long, tag: UInt, pbPresent: CPointer<*>?): Int = proc(procs, 31, "mscms.dll", "IsColorProfileTagPresent").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hProfile, tag.toInt(), address(pbPresent))

fun IsColorProfileTagPresent(hProfile: Long, tag: UInt, pbPresent: CValuesRef<*>?): Int = memScoped { IsColorProfileTagPresent(hProfile, tag, pbPresent?.getPointer(this)) }

fun GetColorProfileElement(hProfile: Long, tag: UInt, dwOffset: UInt, pcbElement: CPointer<*>?, pElement: CPointer<*>?, pbReference: CPointer<*>?): Int = proc(procs, 32, "mscms.dll", "GetColorProfileElement").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(hProfile, tag.toInt(), dwOffset.toInt(), address(pcbElement), address(pElement), address(pbReference))

fun GetColorProfileElement(hProfile: Long, tag: UInt, dwOffset: UInt, pcbElement: CValuesRef<*>?, pElement: CValuesRef<*>?, pbReference: CValuesRef<*>?): Int = memScoped { GetColorProfileElement(hProfile, tag, dwOffset, pcbElement?.getPointer(this), pElement?.getPointer(this), pbReference?.getPointer(this)) }

fun SetColorProfileHeader(hProfile: Long, pHeader: CPointer<*>?): Int = proc(procs, 33, "mscms.dll", "SetColorProfileHeader").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hProfile, address(pHeader))

fun SetColorProfileHeader(hProfile: Long, pHeader: CValuesRef<*>?): Int = memScoped { SetColorProfileHeader(hProfile, pHeader?.getPointer(this)) }

fun SetColorProfileElementSize(hProfile: Long, tagType: UInt, pcbElement: UInt): Int = proc(procs, 34, "mscms.dll", "SetColorProfileElementSize").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(hProfile, tagType.toInt(), pcbElement.toInt())

fun SetColorProfileElement(hProfile: Long, tag: UInt, dwOffset: UInt, pcbElement: CPointer<*>?, pElement: CPointer<*>?): Int = proc(procs, 35, "mscms.dll", "SetColorProfileElement").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(hProfile, tag.toInt(), dwOffset.toInt(), address(pcbElement), address(pElement))

fun SetColorProfileElement(hProfile: Long, tag: UInt, dwOffset: UInt, pcbElement: CValuesRef<*>?, pElement: CValuesRef<*>?): Int = memScoped { SetColorProfileElement(hProfile, tag, dwOffset, pcbElement?.getPointer(this), pElement?.getPointer(this)) }

fun SetColorProfileElementReference(hProfile: Long, newTag: UInt, refTag: UInt): Int = proc(procs, 36, "mscms.dll", "SetColorProfileElementReference").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(hProfile, newTag.toInt(), refTag.toInt())

fun GetPS2ColorSpaceArray(hProfile: Long, dwIntent: UInt, dwCSAType: UInt, pPS2ColorSpaceArray: CPointer<*>?, pcbPS2ColorSpaceArray: CPointer<*>?, pbBinary: CPointer<*>?): Int = proc(procs, 37, "mscms.dll", "GetPS2ColorSpaceArray").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(hProfile, dwIntent.toInt(), dwCSAType.toInt(), address(pPS2ColorSpaceArray), address(pcbPS2ColorSpaceArray), address(pbBinary))

fun GetPS2ColorSpaceArray(hProfile: Long, dwIntent: UInt, dwCSAType: UInt, pPS2ColorSpaceArray: CValuesRef<*>?, pcbPS2ColorSpaceArray: CValuesRef<*>?, pbBinary: CValuesRef<*>?): Int = memScoped { GetPS2ColorSpaceArray(hProfile, dwIntent, dwCSAType, pPS2ColorSpaceArray?.getPointer(this), pcbPS2ColorSpaceArray?.getPointer(this), pbBinary?.getPointer(this)) }

fun GetPS2ColorRenderingIntent(hProfile: Long, dwIntent: UInt, pBuffer: CPointer<*>?, pcbPS2ColorRenderingIntent: CPointer<*>?): Int = proc(procs, 38, "mscms.dll", "GetPS2ColorRenderingIntent").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(hProfile, dwIntent.toInt(), address(pBuffer), address(pcbPS2ColorRenderingIntent))

fun GetPS2ColorRenderingIntent(hProfile: Long, dwIntent: UInt, pBuffer: CValuesRef<*>?, pcbPS2ColorRenderingIntent: CValuesRef<*>?): Int = memScoped { GetPS2ColorRenderingIntent(hProfile, dwIntent, pBuffer?.getPointer(this), pcbPS2ColorRenderingIntent?.getPointer(this)) }

fun GetPS2ColorRenderingDictionary(hProfile: Long, dwIntent: UInt, pPS2ColorRenderingDictionary: CPointer<*>?, pcbPS2ColorRenderingDictionary: CPointer<*>?, pbBinary: CPointer<*>?): Int = proc(procs, 39, "mscms.dll", "GetPS2ColorRenderingDictionary").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(hProfile, dwIntent.toInt(), address(pPS2ColorRenderingDictionary), address(pcbPS2ColorRenderingDictionary), address(pbBinary))

fun GetPS2ColorRenderingDictionary(hProfile: Long, dwIntent: UInt, pPS2ColorRenderingDictionary: CValuesRef<*>?, pcbPS2ColorRenderingDictionary: CValuesRef<*>?, pbBinary: CValuesRef<*>?): Int = memScoped { GetPS2ColorRenderingDictionary(hProfile, dwIntent, pPS2ColorRenderingDictionary?.getPointer(this), pcbPS2ColorRenderingDictionary?.getPointer(this), pbBinary?.getPointer(this)) }

fun GetNamedProfileInfo(hProfile: Long, pNamedProfileInfo: CPointer<*>?): Int = proc(procs, 40, "mscms.dll", "GetNamedProfileInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hProfile, address(pNamedProfileInfo))

fun GetNamedProfileInfo(hProfile: Long, pNamedProfileInfo: CValuesRef<*>?): Int = memScoped { GetNamedProfileInfo(hProfile, pNamedProfileInfo?.getPointer(this)) }

fun ConvertColorNameToIndex(hProfile: Long, paColorName: CPointer<*>?, paIndex: CPointer<*>?, dwCount: UInt): Int = proc(procs, 41, "mscms.dll", "ConvertColorNameToIndex").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(hProfile, address(paColorName), address(paIndex), dwCount.toInt())

fun ConvertColorNameToIndex(hProfile: Long, paColorName: CValuesRef<*>?, paIndex: CValuesRef<*>?, dwCount: UInt): Int = memScoped { ConvertColorNameToIndex(hProfile, paColorName?.getPointer(this), paIndex?.getPointer(this), dwCount) }

fun ConvertIndexToColorName(hProfile: Long, paIndex: CPointer<*>?, paColorName: CPointer<*>?, dwCount: UInt): Int = proc(procs, 42, "mscms.dll", "ConvertIndexToColorName").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(hProfile, address(paIndex), address(paColorName), dwCount.toInt())

fun ConvertIndexToColorName(hProfile: Long, paIndex: CValuesRef<*>?, paColorName: CValuesRef<*>?, dwCount: UInt): Int = memScoped { ConvertIndexToColorName(hProfile, paIndex?.getPointer(this), paColorName?.getPointer(this), dwCount) }

fun CreateDeviceLinkProfile(hProfile: CPointer<*>?, nProfiles: UInt, padwIntent: CPointer<*>?, nIntents: UInt, dwFlags: UInt, pProfileData: CPointer<*>?, indexPreferredCMM: UInt): Int = proc(procs, 43, "mscms.dll", "CreateDeviceLinkProfile").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Int) -> Int>>()!!(address(hProfile), nProfiles.toInt(), address(padwIntent), nIntents.toInt(), dwFlags.toInt(), address(pProfileData), indexPreferredCMM.toInt())

fun CreateDeviceLinkProfile(hProfile: CValuesRef<*>?, nProfiles: UInt, padwIntent: CValuesRef<*>?, nIntents: UInt, dwFlags: UInt, pProfileData: CValuesRef<*>?, indexPreferredCMM: UInt): Int = memScoped { CreateDeviceLinkProfile(hProfile?.getPointer(this), nProfiles, padwIntent?.getPointer(this), nIntents, dwFlags, pProfileData?.getPointer(this), indexPreferredCMM) }

fun CreateColorTransformA(pLogColorSpace: CPointer<*>?, hDestProfile: Long, hTargetProfile: Long, dwFlags: UInt): Long = proc(procs, 44, "mscms.dll", "CreateColorTransformA").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pLogColorSpace), hDestProfile, hTargetProfile, dwFlags.toInt())

fun CreateColorTransformA(pLogColorSpace: CValuesRef<*>?, hDestProfile: Long, hTargetProfile: Long, dwFlags: UInt): Long = memScoped { CreateColorTransformA(pLogColorSpace?.getPointer(this), hDestProfile, hTargetProfile, dwFlags) }

fun CreateColorTransformW(pLogColorSpace: CPointer<*>?, hDestProfile: Long, hTargetProfile: Long, dwFlags: UInt): Long = proc(procs, 45, "mscms.dll", "CreateColorTransformW").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(pLogColorSpace), hDestProfile, hTargetProfile, dwFlags.toInt())

fun CreateColorTransformW(pLogColorSpace: CValuesRef<*>?, hDestProfile: Long, hTargetProfile: Long, dwFlags: UInt): Long = memScoped { CreateColorTransformW(pLogColorSpace?.getPointer(this), hDestProfile, hTargetProfile, dwFlags) }

fun CreateMultiProfileTransform(pahProfiles: CPointer<*>?, nProfiles: UInt, padwIntent: CPointer<*>?, nIntents: UInt, dwFlags: UInt, indexPreferredCMM: UInt): Long = proc(procs, 46, "mscms.dll", "CreateMultiProfileTransform").toCPointer<CFunction<(Long, Int, Long, Int, Int, Int) -> Long>>()!!(address(pahProfiles), nProfiles.toInt(), address(padwIntent), nIntents.toInt(), dwFlags.toInt(), indexPreferredCMM.toInt())

fun CreateMultiProfileTransform(pahProfiles: CValuesRef<*>?, nProfiles: UInt, padwIntent: CValuesRef<*>?, nIntents: UInt, dwFlags: UInt, indexPreferredCMM: UInt): Long = memScoped { CreateMultiProfileTransform(pahProfiles?.getPointer(this), nProfiles, padwIntent?.getPointer(this), nIntents, dwFlags, indexPreferredCMM) }

fun DeleteColorTransform(hxform: Long): Int = proc(procs, 47, "mscms.dll", "DeleteColorTransform").toCPointer<CFunction<(Long) -> Int>>()!!(hxform)

fun TranslateBitmapBits(hColorTransform: Long, pSrcBits: CPointer<*>?, bmInput: Int, dwWidth: UInt, dwHeight: UInt, dwInputStride: UInt, pDestBits: CPointer<*>?, bmOutput: Int, dwOutputStride: UInt, pfnCallBack: CPointer<*>?, ulCallbackData: Long): Int = proc(procs, 48, "mscms.dll", "TranslateBitmapBits").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long, Int, Int, Long, Long) -> Int>>()!!(hColorTransform, address(pSrcBits), bmInput, dwWidth.toInt(), dwHeight.toInt(), dwInputStride.toInt(), address(pDestBits), bmOutput, dwOutputStride.toInt(), address(pfnCallBack), ulCallbackData)

fun TranslateBitmapBits(hColorTransform: Long, pSrcBits: CValuesRef<*>?, bmInput: Int, dwWidth: UInt, dwHeight: UInt, dwInputStride: UInt, pDestBits: CValuesRef<*>?, bmOutput: Int, dwOutputStride: UInt, pfnCallBack: CValuesRef<*>?, ulCallbackData: Long): Int = memScoped { TranslateBitmapBits(hColorTransform, pSrcBits?.getPointer(this), bmInput, dwWidth, dwHeight, dwInputStride, pDestBits?.getPointer(this), bmOutput, dwOutputStride, pfnCallBack?.getPointer(this), ulCallbackData) }

fun CheckBitmapBits(hColorTransform: Long, pSrcBits: CPointer<*>?, bmInput: Int, dwWidth: UInt, dwHeight: UInt, dwStride: UInt, paResult: CPointer<*>?, pfnCallback: CPointer<*>?, lpCallbackData: Long): Int = proc(procs, 49, "mscms.dll", "CheckBitmapBits").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long, Long, Long) -> Int>>()!!(hColorTransform, address(pSrcBits), bmInput, dwWidth.toInt(), dwHeight.toInt(), dwStride.toInt(), address(paResult), address(pfnCallback), lpCallbackData)

fun CheckBitmapBits(hColorTransform: Long, pSrcBits: CValuesRef<*>?, bmInput: Int, dwWidth: UInt, dwHeight: UInt, dwStride: UInt, paResult: CValuesRef<*>?, pfnCallback: CValuesRef<*>?, lpCallbackData: Long): Int = memScoped { CheckBitmapBits(hColorTransform, pSrcBits?.getPointer(this), bmInput, dwWidth, dwHeight, dwStride, paResult?.getPointer(this), pfnCallback?.getPointer(this), lpCallbackData) }

fun TranslateColors(hColorTransform: Long, paInputColors: CPointer<*>?, nColors: UInt, ctInput: Int, paOutputColors: CPointer<*>?, ctOutput: Int): Int = proc(procs, 50, "mscms.dll", "TranslateColors").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(hColorTransform, address(paInputColors), nColors.toInt(), ctInput, address(paOutputColors), ctOutput)

fun TranslateColors(hColorTransform: Long, paInputColors: CValuesRef<*>?, nColors: UInt, ctInput: Int, paOutputColors: CValuesRef<*>?, ctOutput: Int): Int = memScoped { TranslateColors(hColorTransform, paInputColors?.getPointer(this), nColors, ctInput, paOutputColors?.getPointer(this), ctOutput) }

fun CheckColors(hColorTransform: Long, paInputColors: CPointer<*>?, nColors: UInt, ctInput: Int, paResult: CPointer<*>?): Int = proc(procs, 51, "mscms.dll", "CheckColors").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(hColorTransform, address(paInputColors), nColors.toInt(), ctInput, address(paResult))

fun CheckColors(hColorTransform: Long, paInputColors: CValuesRef<*>?, nColors: UInt, ctInput: Int, paResult: CValuesRef<*>?): Int = memScoped { CheckColors(hColorTransform, paInputColors?.getPointer(this), nColors, ctInput, paResult?.getPointer(this)) }

fun GetCMMInfo(hColorTransform: Long, param1: UInt): UInt = proc(procs, 52, "mscms.dll", "GetCMMInfo").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hColorTransform, param1.toInt()).toUInt()

fun RegisterCMMA(pMachineName: CPointer<*>?, cmmID: UInt, pCMMdll: CPointer<*>?): Int = proc(procs, 53, "mscms.dll", "RegisterCMMA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pMachineName), cmmID.toInt(), address(pCMMdll))

fun RegisterCMMA(pMachineName: CValuesRef<*>?, cmmID: UInt, pCMMdll: CValuesRef<*>?): Int = memScoped { RegisterCMMA(pMachineName?.getPointer(this), cmmID, pCMMdll?.getPointer(this)) }

fun RegisterCMMW(pMachineName: CPointer<*>?, cmmID: UInt, pCMMdll: CPointer<*>?): Int = proc(procs, 54, "mscms.dll", "RegisterCMMW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pMachineName), cmmID.toInt(), address(pCMMdll))

fun RegisterCMMW(pMachineName: CValuesRef<*>?, cmmID: UInt, pCMMdll: CValuesRef<*>?): Int = memScoped { RegisterCMMW(pMachineName?.getPointer(this), cmmID, pCMMdll?.getPointer(this)) }

fun UnregisterCMMA(pMachineName: CPointer<*>?, cmmID: UInt): Int = proc(procs, 55, "mscms.dll", "UnregisterCMMA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pMachineName), cmmID.toInt())

fun UnregisterCMMA(pMachineName: CValuesRef<*>?, cmmID: UInt): Int = memScoped { UnregisterCMMA(pMachineName?.getPointer(this), cmmID) }

fun UnregisterCMMW(pMachineName: CPointer<*>?, cmmID: UInt): Int = proc(procs, 56, "mscms.dll", "UnregisterCMMW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pMachineName), cmmID.toInt())

fun UnregisterCMMW(pMachineName: CValuesRef<*>?, cmmID: UInt): Int = memScoped { UnregisterCMMW(pMachineName?.getPointer(this), cmmID) }

fun SelectCMM(dwCMMType: UInt): Int = proc(procs, 57, "mscms.dll", "SelectCMM").toCPointer<CFunction<(Int) -> Int>>()!!(dwCMMType.toInt())

fun GetColorDirectoryA(pMachineName: CPointer<*>?, pBuffer: CPointer<*>?, pdwSize: CPointer<*>?): Int = proc(procs, 58, "mscms.dll", "GetColorDirectoryA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pMachineName), address(pBuffer), address(pdwSize))

fun GetColorDirectoryA(pMachineName: CValuesRef<*>?, pBuffer: CValuesRef<*>?, pdwSize: CValuesRef<*>?): Int = memScoped { GetColorDirectoryA(pMachineName?.getPointer(this), pBuffer?.getPointer(this), pdwSize?.getPointer(this)) }

fun GetColorDirectoryW(pMachineName: CPointer<*>?, pBuffer: CPointer<*>?, pdwSize: CPointer<*>?): Int = proc(procs, 59, "mscms.dll", "GetColorDirectoryW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pMachineName), address(pBuffer), address(pdwSize))

fun GetColorDirectoryW(pMachineName: CValuesRef<*>?, pBuffer: CValuesRef<*>?, pdwSize: CValuesRef<*>?): Int = memScoped { GetColorDirectoryW(pMachineName?.getPointer(this), pBuffer?.getPointer(this), pdwSize?.getPointer(this)) }

fun InstallColorProfileA(pMachineName: CPointer<*>?, pProfileName: CPointer<*>?): Int = proc(procs, 60, "mscms.dll", "InstallColorProfileA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pMachineName), address(pProfileName))

fun InstallColorProfileA(pMachineName: CValuesRef<*>?, pProfileName: CValuesRef<*>?): Int = memScoped { InstallColorProfileA(pMachineName?.getPointer(this), pProfileName?.getPointer(this)) }

fun InstallColorProfileW(pMachineName: CPointer<*>?, pProfileName: CPointer<*>?): Int = proc(procs, 61, "mscms.dll", "InstallColorProfileW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pMachineName), address(pProfileName))

fun InstallColorProfileW(pMachineName: CValuesRef<*>?, pProfileName: CValuesRef<*>?): Int = memScoped { InstallColorProfileW(pMachineName?.getPointer(this), pProfileName?.getPointer(this)) }

fun UninstallColorProfileA(pMachineName: CPointer<*>?, pProfileName: CPointer<*>?, bDelete: Int): Int = proc(procs, 62, "mscms.dll", "UninstallColorProfileA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pMachineName), address(pProfileName), bDelete)

fun UninstallColorProfileA(pMachineName: CValuesRef<*>?, pProfileName: CValuesRef<*>?, bDelete: Int): Int = memScoped { UninstallColorProfileA(pMachineName?.getPointer(this), pProfileName?.getPointer(this), bDelete) }

fun UninstallColorProfileW(pMachineName: CPointer<*>?, pProfileName: CPointer<*>?, bDelete: Int): Int = proc(procs, 63, "mscms.dll", "UninstallColorProfileW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pMachineName), address(pProfileName), bDelete)

fun UninstallColorProfileW(pMachineName: CValuesRef<*>?, pProfileName: CValuesRef<*>?, bDelete: Int): Int = memScoped { UninstallColorProfileW(pMachineName?.getPointer(this), pProfileName?.getPointer(this), bDelete) }

fun EnumColorProfilesA(pMachineName: CPointer<*>?, pEnumRecord: CPointer<*>?, pEnumerationBuffer: CPointer<*>?, pdwSizeOfEnumerationBuffer: CPointer<*>?, pnProfiles: CPointer<*>?): Int = proc(procs, 64, "mscms.dll", "EnumColorProfilesA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(pMachineName), address(pEnumRecord), address(pEnumerationBuffer), address(pdwSizeOfEnumerationBuffer), address(pnProfiles))

fun EnumColorProfilesA(pMachineName: CValuesRef<*>?, pEnumRecord: CValuesRef<*>?, pEnumerationBuffer: CValuesRef<*>?, pdwSizeOfEnumerationBuffer: CValuesRef<*>?, pnProfiles: CValuesRef<*>?): Int = memScoped { EnumColorProfilesA(pMachineName?.getPointer(this), pEnumRecord?.getPointer(this), pEnumerationBuffer?.getPointer(this), pdwSizeOfEnumerationBuffer?.getPointer(this), pnProfiles?.getPointer(this)) }

fun EnumColorProfilesW(pMachineName: CPointer<*>?, pEnumRecord: CPointer<*>?, pEnumerationBuffer: CPointer<*>?, pdwSizeOfEnumerationBuffer: CPointer<*>?, pnProfiles: CPointer<*>?): Int = proc(procs, 65, "mscms.dll", "EnumColorProfilesW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(pMachineName), address(pEnumRecord), address(pEnumerationBuffer), address(pdwSizeOfEnumerationBuffer), address(pnProfiles))

fun EnumColorProfilesW(pMachineName: CValuesRef<*>?, pEnumRecord: CValuesRef<*>?, pEnumerationBuffer: CValuesRef<*>?, pdwSizeOfEnumerationBuffer: CValuesRef<*>?, pnProfiles: CValuesRef<*>?): Int = memScoped { EnumColorProfilesW(pMachineName?.getPointer(this), pEnumRecord?.getPointer(this), pEnumerationBuffer?.getPointer(this), pdwSizeOfEnumerationBuffer?.getPointer(this), pnProfiles?.getPointer(this)) }

fun SetStandardColorSpaceProfileA(pMachineName: CPointer<*>?, dwProfileID: UInt, pProfilename: CPointer<*>?): Int = proc(procs, 66, "mscms.dll", "SetStandardColorSpaceProfileA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pMachineName), dwProfileID.toInt(), address(pProfilename))

fun SetStandardColorSpaceProfileA(pMachineName: CValuesRef<*>?, dwProfileID: UInt, pProfilename: CValuesRef<*>?): Int = memScoped { SetStandardColorSpaceProfileA(pMachineName?.getPointer(this), dwProfileID, pProfilename?.getPointer(this)) }

fun SetStandardColorSpaceProfileW(pMachineName: CPointer<*>?, dwProfileID: UInt, pProfileName: CPointer<*>?): Int = proc(procs, 67, "mscms.dll", "SetStandardColorSpaceProfileW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pMachineName), dwProfileID.toInt(), address(pProfileName))

fun SetStandardColorSpaceProfileW(pMachineName: CValuesRef<*>?, dwProfileID: UInt, pProfileName: CValuesRef<*>?): Int = memScoped { SetStandardColorSpaceProfileW(pMachineName?.getPointer(this), dwProfileID, pProfileName?.getPointer(this)) }

fun GetStandardColorSpaceProfileA(pMachineName: CPointer<*>?, dwSCS: UInt, pBuffer: CPointer<*>?, pcbSize: CPointer<*>?): Int = proc(procs, 68, "mscms.dll", "GetStandardColorSpaceProfileA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pMachineName), dwSCS.toInt(), address(pBuffer), address(pcbSize))

fun GetStandardColorSpaceProfileA(pMachineName: CValuesRef<*>?, dwSCS: UInt, pBuffer: CValuesRef<*>?, pcbSize: CValuesRef<*>?): Int = memScoped { GetStandardColorSpaceProfileA(pMachineName?.getPointer(this), dwSCS, pBuffer?.getPointer(this), pcbSize?.getPointer(this)) }

fun GetStandardColorSpaceProfileW(pMachineName: CPointer<*>?, dwSCS: UInt, pBuffer: CPointer<*>?, pcbSize: CPointer<*>?): Int = proc(procs, 69, "mscms.dll", "GetStandardColorSpaceProfileW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pMachineName), dwSCS.toInt(), address(pBuffer), address(pcbSize))

fun GetStandardColorSpaceProfileW(pMachineName: CValuesRef<*>?, dwSCS: UInt, pBuffer: CValuesRef<*>?, pcbSize: CValuesRef<*>?): Int = memScoped { GetStandardColorSpaceProfileW(pMachineName?.getPointer(this), dwSCS, pBuffer?.getPointer(this), pcbSize?.getPointer(this)) }

fun AssociateColorProfileWithDeviceA(pMachineName: CPointer<*>?, pProfileName: CPointer<*>?, pDeviceName: CPointer<*>?): Int = proc(procs, 70, "mscms.dll", "AssociateColorProfileWithDeviceA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pMachineName), address(pProfileName), address(pDeviceName))

fun AssociateColorProfileWithDeviceA(pMachineName: CValuesRef<*>?, pProfileName: CValuesRef<*>?, pDeviceName: CValuesRef<*>?): Int = memScoped { AssociateColorProfileWithDeviceA(pMachineName?.getPointer(this), pProfileName?.getPointer(this), pDeviceName?.getPointer(this)) }

fun AssociateColorProfileWithDeviceW(pMachineName: CPointer<*>?, pProfileName: CPointer<*>?, pDeviceName: CPointer<*>?): Int = proc(procs, 71, "mscms.dll", "AssociateColorProfileWithDeviceW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pMachineName), address(pProfileName), address(pDeviceName))

fun AssociateColorProfileWithDeviceW(pMachineName: CValuesRef<*>?, pProfileName: CValuesRef<*>?, pDeviceName: CValuesRef<*>?): Int = memScoped { AssociateColorProfileWithDeviceW(pMachineName?.getPointer(this), pProfileName?.getPointer(this), pDeviceName?.getPointer(this)) }

fun DisassociateColorProfileFromDeviceA(pMachineName: CPointer<*>?, pProfileName: CPointer<*>?, pDeviceName: CPointer<*>?): Int = proc(procs, 72, "mscms.dll", "DisassociateColorProfileFromDeviceA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pMachineName), address(pProfileName), address(pDeviceName))

fun DisassociateColorProfileFromDeviceA(pMachineName: CValuesRef<*>?, pProfileName: CValuesRef<*>?, pDeviceName: CValuesRef<*>?): Int = memScoped { DisassociateColorProfileFromDeviceA(pMachineName?.getPointer(this), pProfileName?.getPointer(this), pDeviceName?.getPointer(this)) }

fun DisassociateColorProfileFromDeviceW(pMachineName: CPointer<*>?, pProfileName: CPointer<*>?, pDeviceName: CPointer<*>?): Int = proc(procs, 73, "mscms.dll", "DisassociateColorProfileFromDeviceW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pMachineName), address(pProfileName), address(pDeviceName))

fun DisassociateColorProfileFromDeviceW(pMachineName: CValuesRef<*>?, pProfileName: CValuesRef<*>?, pDeviceName: CValuesRef<*>?): Int = memScoped { DisassociateColorProfileFromDeviceW(pMachineName?.getPointer(this), pProfileName?.getPointer(this), pDeviceName?.getPointer(this)) }

fun SetupColorMatchingW(pcms: CPointer<*>?): Int = proc(procs, 74, "ICMUI.dll", "SetupColorMatchingW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pcms))

fun SetupColorMatchingW(pcms: CValuesRef<*>?): Int = memScoped { SetupColorMatchingW(pcms?.getPointer(this)) }

fun SetupColorMatchingA(pcms: CPointer<*>?): Int = proc(procs, 75, "ICMUI.dll", "SetupColorMatchingA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pcms))

fun SetupColorMatchingA(pcms: CValuesRef<*>?): Int = memScoped { SetupColorMatchingA(pcms?.getPointer(this)) }

fun WcsAssociateColorProfileWithDevice(scope: Int, pProfileName: CPointer<*>?, pDeviceName: CPointer<*>?): Int = proc(procs, 76, "mscms.dll", "WcsAssociateColorProfileWithDevice").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(scope, address(pProfileName), address(pDeviceName))

fun WcsAssociateColorProfileWithDevice(scope: Int, pProfileName: CValuesRef<*>?, pDeviceName: CValuesRef<*>?): Int = memScoped { WcsAssociateColorProfileWithDevice(scope, pProfileName?.getPointer(this), pDeviceName?.getPointer(this)) }

fun WcsDisassociateColorProfileFromDevice(scope: Int, pProfileName: CPointer<*>?, pDeviceName: CPointer<*>?): Int = proc(procs, 77, "mscms.dll", "WcsDisassociateColorProfileFromDevice").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(scope, address(pProfileName), address(pDeviceName))

fun WcsDisassociateColorProfileFromDevice(scope: Int, pProfileName: CValuesRef<*>?, pDeviceName: CValuesRef<*>?): Int = memScoped { WcsDisassociateColorProfileFromDevice(scope, pProfileName?.getPointer(this), pDeviceName?.getPointer(this)) }

fun WcsEnumColorProfilesSize(scope: Int, pEnumRecord: CPointer<*>?, pdwSize: CPointer<*>?): Int = proc(procs, 78, "mscms.dll", "WcsEnumColorProfilesSize").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(scope, address(pEnumRecord), address(pdwSize))

fun WcsEnumColorProfilesSize(scope: Int, pEnumRecord: CValuesRef<*>?, pdwSize: CValuesRef<*>?): Int = memScoped { WcsEnumColorProfilesSize(scope, pEnumRecord?.getPointer(this), pdwSize?.getPointer(this)) }

fun WcsEnumColorProfiles(scope: Int, pEnumRecord: CPointer<*>?, pBuffer: CPointer<*>?, dwSize: UInt, pnProfiles: CPointer<*>?): Int = proc(procs, 79, "mscms.dll", "WcsEnumColorProfiles").toCPointer<CFunction<(Int, Long, Long, Int, Long) -> Int>>()!!(scope, address(pEnumRecord), address(pBuffer), dwSize.toInt(), address(pnProfiles))

fun WcsEnumColorProfiles(scope: Int, pEnumRecord: CValuesRef<*>?, pBuffer: CValuesRef<*>?, dwSize: UInt, pnProfiles: CValuesRef<*>?): Int = memScoped { WcsEnumColorProfiles(scope, pEnumRecord?.getPointer(this), pBuffer?.getPointer(this), dwSize, pnProfiles?.getPointer(this)) }

fun WcsGetDefaultColorProfileSize(scope: Int, pDeviceName: CPointer<*>?, cptColorProfileType: Int, cpstColorProfileSubType: Int, dwProfileID: UInt, pcbProfileName: CPointer<*>?): Int = proc(procs, 80, "mscms.dll", "WcsGetDefaultColorProfileSize").toCPointer<CFunction<(Int, Long, Int, Int, Int, Long) -> Int>>()!!(scope, address(pDeviceName), cptColorProfileType, cpstColorProfileSubType, dwProfileID.toInt(), address(pcbProfileName))

fun WcsGetDefaultColorProfileSize(scope: Int, pDeviceName: CValuesRef<*>?, cptColorProfileType: Int, cpstColorProfileSubType: Int, dwProfileID: UInt, pcbProfileName: CValuesRef<*>?): Int = memScoped { WcsGetDefaultColorProfileSize(scope, pDeviceName?.getPointer(this), cptColorProfileType, cpstColorProfileSubType, dwProfileID, pcbProfileName?.getPointer(this)) }

fun WcsGetDefaultColorProfile(scope: Int, pDeviceName: CPointer<*>?, cptColorProfileType: Int, cpstColorProfileSubType: Int, dwProfileID: UInt, cbProfileName: UInt, pProfileName: CPointer<*>?): Int = proc(procs, 81, "mscms.dll", "WcsGetDefaultColorProfile").toCPointer<CFunction<(Int, Long, Int, Int, Int, Int, Long) -> Int>>()!!(scope, address(pDeviceName), cptColorProfileType, cpstColorProfileSubType, dwProfileID.toInt(), cbProfileName.toInt(), address(pProfileName))

fun WcsGetDefaultColorProfile(scope: Int, pDeviceName: CValuesRef<*>?, cptColorProfileType: Int, cpstColorProfileSubType: Int, dwProfileID: UInt, cbProfileName: UInt, pProfileName: CValuesRef<*>?): Int = memScoped { WcsGetDefaultColorProfile(scope, pDeviceName?.getPointer(this), cptColorProfileType, cpstColorProfileSubType, dwProfileID, cbProfileName, pProfileName?.getPointer(this)) }

fun WcsSetDefaultColorProfile(scope: Int, pDeviceName: CPointer<*>?, cptColorProfileType: Int, cpstColorProfileSubType: Int, dwProfileID: UInt, pProfileName: CPointer<*>?): Int = proc(procs, 82, "mscms.dll", "WcsSetDefaultColorProfile").toCPointer<CFunction<(Int, Long, Int, Int, Int, Long) -> Int>>()!!(scope, address(pDeviceName), cptColorProfileType, cpstColorProfileSubType, dwProfileID.toInt(), address(pProfileName))

fun WcsSetDefaultColorProfile(scope: Int, pDeviceName: CValuesRef<*>?, cptColorProfileType: Int, cpstColorProfileSubType: Int, dwProfileID: UInt, pProfileName: CValuesRef<*>?): Int = memScoped { WcsSetDefaultColorProfile(scope, pDeviceName?.getPointer(this), cptColorProfileType, cpstColorProfileSubType, dwProfileID, pProfileName?.getPointer(this)) }

fun WcsSetDefaultRenderingIntent(scope: Int, dwRenderingIntent: UInt): Int = proc(procs, 83, "mscms.dll", "WcsSetDefaultRenderingIntent").toCPointer<CFunction<(Int, Int) -> Int>>()!!(scope, dwRenderingIntent.toInt())

fun WcsGetDefaultRenderingIntent(scope: Int, pdwRenderingIntent: CPointer<*>?): Int = proc(procs, 84, "mscms.dll", "WcsGetDefaultRenderingIntent").toCPointer<CFunction<(Int, Long) -> Int>>()!!(scope, address(pdwRenderingIntent))

fun WcsGetDefaultRenderingIntent(scope: Int, pdwRenderingIntent: CValuesRef<*>?): Int = memScoped { WcsGetDefaultRenderingIntent(scope, pdwRenderingIntent?.getPointer(this)) }

fun WcsGetUsePerUserProfiles(pDeviceName: CPointer<*>?, dwDeviceClass: UInt, pUsePerUserProfiles: CPointer<*>?): Int = proc(procs, 85, "mscms.dll", "WcsGetUsePerUserProfiles").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pDeviceName), dwDeviceClass.toInt(), address(pUsePerUserProfiles))

fun WcsGetUsePerUserProfiles(pDeviceName: CValuesRef<*>?, dwDeviceClass: UInt, pUsePerUserProfiles: CValuesRef<*>?): Int = memScoped { WcsGetUsePerUserProfiles(pDeviceName?.getPointer(this), dwDeviceClass, pUsePerUserProfiles?.getPointer(this)) }

fun WcsSetUsePerUserProfiles(pDeviceName: CPointer<*>?, dwDeviceClass: UInt, usePerUserProfiles: Int): Int = proc(procs, 86, "mscms.dll", "WcsSetUsePerUserProfiles").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pDeviceName), dwDeviceClass.toInt(), usePerUserProfiles)

fun WcsSetUsePerUserProfiles(pDeviceName: CValuesRef<*>?, dwDeviceClass: UInt, usePerUserProfiles: Int): Int = memScoped { WcsSetUsePerUserProfiles(pDeviceName?.getPointer(this), dwDeviceClass, usePerUserProfiles) }

fun WcsTranslateColors(hColorTransform: Long, nColors: UInt, nInputChannels: UInt, cdtInput: Int, cbInput: UInt, pInputData: CPointer<*>?, nOutputChannels: UInt, cdtOutput: Int, cbOutput: UInt, pOutputData: CPointer<*>?): Int = proc(procs, 87, "mscms.dll", "WcsTranslateColors").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Int, Int, Int, Long) -> Int>>()!!(hColorTransform, nColors.toInt(), nInputChannels.toInt(), cdtInput, cbInput.toInt(), address(pInputData), nOutputChannels.toInt(), cdtOutput, cbOutput.toInt(), address(pOutputData))

fun WcsTranslateColors(hColorTransform: Long, nColors: UInt, nInputChannels: UInt, cdtInput: Int, cbInput: UInt, pInputData: CValuesRef<*>?, nOutputChannels: UInt, cdtOutput: Int, cbOutput: UInt, pOutputData: CValuesRef<*>?): Int = memScoped { WcsTranslateColors(hColorTransform, nColors, nInputChannels, cdtInput, cbInput, pInputData?.getPointer(this), nOutputChannels, cdtOutput, cbOutput, pOutputData?.getPointer(this)) }

fun WcsCheckColors(hColorTransform: Long, nColors: UInt, nInputChannels: UInt, cdtInput: Int, cbInput: UInt, pInputData: CPointer<*>?, paResult: CPointer<*>?): Int = proc(procs, 88, "mscms.dll", "WcsCheckColors").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(hColorTransform, nColors.toInt(), nInputChannels.toInt(), cdtInput, cbInput.toInt(), address(pInputData), address(paResult))

fun WcsCheckColors(hColorTransform: Long, nColors: UInt, nInputChannels: UInt, cdtInput: Int, cbInput: UInt, pInputData: CValuesRef<*>?, paResult: CValuesRef<*>?): Int = memScoped { WcsCheckColors(hColorTransform, nColors, nInputChannels, cdtInput, cbInput, pInputData?.getPointer(this), paResult?.getPointer(this)) }

fun CMCheckColors(hcmTransform: Long, lpaInputColors: CPointer<*>?, nColors: UInt, ctInput: Int, lpaResult: CPointer<*>?): Int = proc(procs, 89, "ICM32.dll", "CMCheckColors").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(hcmTransform, address(lpaInputColors), nColors.toInt(), ctInput, address(lpaResult))

fun CMCheckColors(hcmTransform: Long, lpaInputColors: CValuesRef<*>?, nColors: UInt, ctInput: Int, lpaResult: CValuesRef<*>?): Int = memScoped { CMCheckColors(hcmTransform, lpaInputColors?.getPointer(this), nColors, ctInput, lpaResult?.getPointer(this)) }

fun CMCheckRGBs(hcmTransform: Long, lpSrcBits: CPointer<*>?, bmInput: Int, dwWidth: UInt, dwHeight: UInt, dwStride: UInt, lpaResult: CPointer<*>?, pfnCallback: CPointer<*>?, ulCallbackData: Long): Int = proc(procs, 90, "ICM32.dll", "CMCheckRGBs").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long, Long, Long) -> Int>>()!!(hcmTransform, address(lpSrcBits), bmInput, dwWidth.toInt(), dwHeight.toInt(), dwStride.toInt(), address(lpaResult), address(pfnCallback), ulCallbackData)

fun CMCheckRGBs(hcmTransform: Long, lpSrcBits: CValuesRef<*>?, bmInput: Int, dwWidth: UInt, dwHeight: UInt, dwStride: UInt, lpaResult: CValuesRef<*>?, pfnCallback: CValuesRef<*>?, ulCallbackData: Long): Int = memScoped { CMCheckRGBs(hcmTransform, lpSrcBits?.getPointer(this), bmInput, dwWidth, dwHeight, dwStride, lpaResult?.getPointer(this), pfnCallback?.getPointer(this), ulCallbackData) }

fun CMConvertColorNameToIndex(hProfile: Long, paColorName: CPointer<*>?, paIndex: CPointer<*>?, dwCount: UInt): Int = proc(procs, 91, "ICM32.dll", "CMConvertColorNameToIndex").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(hProfile, address(paColorName), address(paIndex), dwCount.toInt())

fun CMConvertColorNameToIndex(hProfile: Long, paColorName: CValuesRef<*>?, paIndex: CValuesRef<*>?, dwCount: UInt): Int = memScoped { CMConvertColorNameToIndex(hProfile, paColorName?.getPointer(this), paIndex?.getPointer(this), dwCount) }

fun CMConvertIndexToColorName(hProfile: Long, paIndex: CPointer<*>?, paColorName: CPointer<*>?, dwCount: UInt): Int = proc(procs, 92, "ICM32.dll", "CMConvertIndexToColorName").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(hProfile, address(paIndex), address(paColorName), dwCount.toInt())

fun CMConvertIndexToColorName(hProfile: Long, paIndex: CValuesRef<*>?, paColorName: CValuesRef<*>?, dwCount: UInt): Int = memScoped { CMConvertIndexToColorName(hProfile, paIndex?.getPointer(this), paColorName?.getPointer(this), dwCount) }

fun CMCreateDeviceLinkProfile(pahProfiles: CPointer<*>?, nProfiles: UInt, padwIntents: CPointer<*>?, nIntents: UInt, dwFlags: UInt, lpProfileData: CPointer<*>?): Int = proc(procs, 93, "ICM32.dll", "CMCreateDeviceLinkProfile").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(pahProfiles), nProfiles.toInt(), address(padwIntents), nIntents.toInt(), dwFlags.toInt(), address(lpProfileData))

fun CMCreateDeviceLinkProfile(pahProfiles: CValuesRef<*>?, nProfiles: UInt, padwIntents: CValuesRef<*>?, nIntents: UInt, dwFlags: UInt, lpProfileData: CValuesRef<*>?): Int = memScoped { CMCreateDeviceLinkProfile(pahProfiles?.getPointer(this), nProfiles, padwIntents?.getPointer(this), nIntents, dwFlags, lpProfileData?.getPointer(this)) }

fun CMCreateMultiProfileTransform(pahProfiles: CPointer<*>?, nProfiles: UInt, padwIntents: CPointer<*>?, nIntents: UInt, dwFlags: UInt): Long = proc(procs, 94, "ICM32.dll", "CMCreateMultiProfileTransform").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Long>>()!!(address(pahProfiles), nProfiles.toInt(), address(padwIntents), nIntents.toInt(), dwFlags.toInt())

fun CMCreateMultiProfileTransform(pahProfiles: CValuesRef<*>?, nProfiles: UInt, padwIntents: CValuesRef<*>?, nIntents: UInt, dwFlags: UInt): Long = memScoped { CMCreateMultiProfileTransform(pahProfiles?.getPointer(this), nProfiles, padwIntents?.getPointer(this), nIntents, dwFlags) }

fun CMCreateProfileW(lpColorSpace: CPointer<*>?, lpProfileData: CPointer<*>?): Int = proc(procs, 95, "ICM32.dll", "CMCreateProfileW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpColorSpace), address(lpProfileData))

fun CMCreateProfileW(lpColorSpace: CValuesRef<*>?, lpProfileData: CValuesRef<*>?): Int = memScoped { CMCreateProfileW(lpColorSpace?.getPointer(this), lpProfileData?.getPointer(this)) }

fun CMCreateTransform(lpColorSpace: CPointer<*>?, lpDevCharacter: CPointer<*>?, lpTargetDevCharacter: CPointer<*>?): Long = proc(procs, 96, "ICM32.dll", "CMCreateTransform").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(lpColorSpace), address(lpDevCharacter), address(lpTargetDevCharacter))

fun CMCreateTransform(lpColorSpace: CValuesRef<*>?, lpDevCharacter: CValuesRef<*>?, lpTargetDevCharacter: CValuesRef<*>?): Long = memScoped { CMCreateTransform(lpColorSpace?.getPointer(this), lpDevCharacter?.getPointer(this), lpTargetDevCharacter?.getPointer(this)) }

fun CMCreateTransformW(lpColorSpace: CPointer<*>?, lpDevCharacter: CPointer<*>?, lpTargetDevCharacter: CPointer<*>?): Long = proc(procs, 97, "ICM32.dll", "CMCreateTransformW").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(lpColorSpace), address(lpDevCharacter), address(lpTargetDevCharacter))

fun CMCreateTransformW(lpColorSpace: CValuesRef<*>?, lpDevCharacter: CValuesRef<*>?, lpTargetDevCharacter: CValuesRef<*>?): Long = memScoped { CMCreateTransformW(lpColorSpace?.getPointer(this), lpDevCharacter?.getPointer(this), lpTargetDevCharacter?.getPointer(this)) }

fun CMCreateTransformExt(lpColorSpace: CPointer<*>?, lpDevCharacter: CPointer<*>?, lpTargetDevCharacter: CPointer<*>?, dwFlags: UInt): Long = proc(procs, 98, "ICM32.dll", "CMCreateTransformExt").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(lpColorSpace), address(lpDevCharacter), address(lpTargetDevCharacter), dwFlags.toInt())

fun CMCreateTransformExt(lpColorSpace: CValuesRef<*>?, lpDevCharacter: CValuesRef<*>?, lpTargetDevCharacter: CValuesRef<*>?, dwFlags: UInt): Long = memScoped { CMCreateTransformExt(lpColorSpace?.getPointer(this), lpDevCharacter?.getPointer(this), lpTargetDevCharacter?.getPointer(this), dwFlags) }

fun CMCheckColorsInGamut(hcmTransform: Long, lpaRGBTriple: CPointer<*>?, lpaResult: CPointer<*>?, nCount: UInt): Int = proc(procs, 99, "ICM32.dll", "CMCheckColorsInGamut").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(hcmTransform, address(lpaRGBTriple), address(lpaResult), nCount.toInt())

fun CMCheckColorsInGamut(hcmTransform: Long, lpaRGBTriple: CValuesRef<*>?, lpaResult: CValuesRef<*>?, nCount: UInt): Int = memScoped { CMCheckColorsInGamut(hcmTransform, lpaRGBTriple?.getPointer(this), lpaResult?.getPointer(this), nCount) }

fun CMCreateProfile(lpColorSpace: CPointer<*>?, lpProfileData: CPointer<*>?): Int = proc(procs, 100, "ICM32.dll", "CMCreateProfile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpColorSpace), address(lpProfileData))

fun CMCreateProfile(lpColorSpace: CValuesRef<*>?, lpProfileData: CValuesRef<*>?): Int = memScoped { CMCreateProfile(lpColorSpace?.getPointer(this), lpProfileData?.getPointer(this)) }

fun CMTranslateRGB(hcmTransform: Long, ColorRef: UInt, lpColorRef: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 101, "ICM32.dll", "CMTranslateRGB").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(hcmTransform, ColorRef.toInt(), address(lpColorRef), dwFlags.toInt())

fun CMTranslateRGB(hcmTransform: Long, ColorRef: UInt, lpColorRef: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { CMTranslateRGB(hcmTransform, ColorRef, lpColorRef?.getPointer(this), dwFlags) }

fun CMTranslateRGBs(hcmTransform: Long, lpSrcBits: CPointer<*>?, bmInput: Int, dwWidth: UInt, dwHeight: UInt, dwStride: UInt, lpDestBits: CPointer<*>?, bmOutput: Int, dwTranslateDirection: UInt): Int = proc(procs, 102, "ICM32.dll", "CMTranslateRGBs").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long, Int, Int) -> Int>>()!!(hcmTransform, address(lpSrcBits), bmInput, dwWidth.toInt(), dwHeight.toInt(), dwStride.toInt(), address(lpDestBits), bmOutput, dwTranslateDirection.toInt())

fun CMTranslateRGBs(hcmTransform: Long, lpSrcBits: CValuesRef<*>?, bmInput: Int, dwWidth: UInt, dwHeight: UInt, dwStride: UInt, lpDestBits: CValuesRef<*>?, bmOutput: Int, dwTranslateDirection: UInt): Int = memScoped { CMTranslateRGBs(hcmTransform, lpSrcBits?.getPointer(this), bmInput, dwWidth, dwHeight, dwStride, lpDestBits?.getPointer(this), bmOutput, dwTranslateDirection) }

fun CMCreateTransformExtW(lpColorSpace: CPointer<*>?, lpDevCharacter: CPointer<*>?, lpTargetDevCharacter: CPointer<*>?, dwFlags: UInt): Long = proc(procs, 103, "ICM32.dll", "CMCreateTransformExtW").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(lpColorSpace), address(lpDevCharacter), address(lpTargetDevCharacter), dwFlags.toInt())

fun CMCreateTransformExtW(lpColorSpace: CValuesRef<*>?, lpDevCharacter: CValuesRef<*>?, lpTargetDevCharacter: CValuesRef<*>?, dwFlags: UInt): Long = memScoped { CMCreateTransformExtW(lpColorSpace?.getPointer(this), lpDevCharacter?.getPointer(this), lpTargetDevCharacter?.getPointer(this), dwFlags) }

fun CMDeleteTransform(hcmTransform: Long): Int = proc(procs, 104, "ICM32.dll", "CMDeleteTransform").toCPointer<CFunction<(Long) -> Int>>()!!(hcmTransform)

fun CMGetInfo(dwInfo: UInt): UInt = proc(procs, 105, "ICM32.dll", "CMGetInfo").toCPointer<CFunction<(Int) -> Int>>()!!(dwInfo.toInt()).toUInt()

fun CMGetNamedProfileInfo(hProfile: Long, pNamedProfileInfo: CPointer<*>?): Int = proc(procs, 106, "ICM32.dll", "CMGetNamedProfileInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hProfile, address(pNamedProfileInfo))

fun CMGetNamedProfileInfo(hProfile: Long, pNamedProfileInfo: CValuesRef<*>?): Int = memScoped { CMGetNamedProfileInfo(hProfile, pNamedProfileInfo?.getPointer(this)) }

fun CMIsProfileValid(hProfile: Long, lpbValid: CPointer<*>?): Int = proc(procs, 107, "ICM32.dll", "CMIsProfileValid").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hProfile, address(lpbValid))

fun CMIsProfileValid(hProfile: Long, lpbValid: CValuesRef<*>?): Int = memScoped { CMIsProfileValid(hProfile, lpbValid?.getPointer(this)) }

fun CMTranslateColors(hcmTransform: Long, lpaInputColors: CPointer<*>?, nColors: UInt, ctInput: Int, lpaOutputColors: CPointer<*>?, ctOutput: Int): Int = proc(procs, 108, "ICM32.dll", "CMTranslateColors").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(hcmTransform, address(lpaInputColors), nColors.toInt(), ctInput, address(lpaOutputColors), ctOutput)

fun CMTranslateColors(hcmTransform: Long, lpaInputColors: CValuesRef<*>?, nColors: UInt, ctInput: Int, lpaOutputColors: CValuesRef<*>?, ctOutput: Int): Int = memScoped { CMTranslateColors(hcmTransform, lpaInputColors?.getPointer(this), nColors, ctInput, lpaOutputColors?.getPointer(this), ctOutput) }

fun CMTranslateRGBsExt(hcmTransform: Long, lpSrcBits: CPointer<*>?, bmInput: Int, dwWidth: UInt, dwHeight: UInt, dwInputStride: UInt, lpDestBits: CPointer<*>?, bmOutput: Int, dwOutputStride: UInt, lpfnCallback: CPointer<*>?, ulCallbackData: Long): Int = proc(procs, 109, "ICM32.dll", "CMTranslateRGBsExt").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long, Int, Int, Long, Long) -> Int>>()!!(hcmTransform, address(lpSrcBits), bmInput, dwWidth.toInt(), dwHeight.toInt(), dwInputStride.toInt(), address(lpDestBits), bmOutput, dwOutputStride.toInt(), address(lpfnCallback), ulCallbackData)

fun CMTranslateRGBsExt(hcmTransform: Long, lpSrcBits: CValuesRef<*>?, bmInput: Int, dwWidth: UInt, dwHeight: UInt, dwInputStride: UInt, lpDestBits: CValuesRef<*>?, bmOutput: Int, dwOutputStride: UInt, lpfnCallback: CValuesRef<*>?, ulCallbackData: Long): Int = memScoped { CMTranslateRGBsExt(hcmTransform, lpSrcBits?.getPointer(this), bmInput, dwWidth, dwHeight, dwInputStride, lpDestBits?.getPointer(this), bmOutput, dwOutputStride, lpfnCallback?.getPointer(this), ulCallbackData) }

fun WcsOpenColorProfileA(pCDMPProfile: CPointer<*>?, pCAMPProfile: CPointer<*>?, pGMMPProfile: CPointer<*>?, dwDesireAccess: UInt, dwShareMode: UInt, dwCreationMode: UInt, dwFlags: UInt): Long = proc(procs, 110, "mscms.dll", "WcsOpenColorProfileA").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int) -> Long>>()!!(address(pCDMPProfile), address(pCAMPProfile), address(pGMMPProfile), dwDesireAccess.toInt(), dwShareMode.toInt(), dwCreationMode.toInt(), dwFlags.toInt())

fun WcsOpenColorProfileA(pCDMPProfile: CValuesRef<*>?, pCAMPProfile: CValuesRef<*>?, pGMMPProfile: CValuesRef<*>?, dwDesireAccess: UInt, dwShareMode: UInt, dwCreationMode: UInt, dwFlags: UInt): Long = memScoped { WcsOpenColorProfileA(pCDMPProfile?.getPointer(this), pCAMPProfile?.getPointer(this), pGMMPProfile?.getPointer(this), dwDesireAccess, dwShareMode, dwCreationMode, dwFlags) }

fun WcsOpenColorProfileW(pCDMPProfile: CPointer<*>?, pCAMPProfile: CPointer<*>?, pGMMPProfile: CPointer<*>?, dwDesireAccess: UInt, dwShareMode: UInt, dwCreationMode: UInt, dwFlags: UInt): Long = proc(procs, 111, "mscms.dll", "WcsOpenColorProfileW").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int) -> Long>>()!!(address(pCDMPProfile), address(pCAMPProfile), address(pGMMPProfile), dwDesireAccess.toInt(), dwShareMode.toInt(), dwCreationMode.toInt(), dwFlags.toInt())

fun WcsOpenColorProfileW(pCDMPProfile: CValuesRef<*>?, pCAMPProfile: CValuesRef<*>?, pGMMPProfile: CValuesRef<*>?, dwDesireAccess: UInt, dwShareMode: UInt, dwCreationMode: UInt, dwFlags: UInt): Long = memScoped { WcsOpenColorProfileW(pCDMPProfile?.getPointer(this), pCAMPProfile?.getPointer(this), pGMMPProfile?.getPointer(this), dwDesireAccess, dwShareMode, dwCreationMode, dwFlags) }

fun WcsCreateIccProfile(hWcsProfile: Long, dwOptions: UInt): Long = proc(procs, 112, "mscms.dll", "WcsCreateIccProfile").toCPointer<CFunction<(Long, Int) -> Long>>()!!(hWcsProfile, dwOptions.toInt())

fun WcsGetCalibrationManagementState(pbIsEnabled: CPointer<*>?): Int = proc(procs, 113, "mscms.dll", "WcsGetCalibrationManagementState").toCPointer<CFunction<(Long) -> Int>>()!!(address(pbIsEnabled))

fun WcsGetCalibrationManagementState(pbIsEnabled: CValuesRef<*>?): Int = memScoped { WcsGetCalibrationManagementState(pbIsEnabled?.getPointer(this)) }

fun WcsSetCalibrationManagementState(bIsEnabled: Int): Int = proc(procs, 114, "mscms.dll", "WcsSetCalibrationManagementState").toCPointer<CFunction<(Int) -> Int>>()!!(bIsEnabled)

fun ColorProfileAddDisplayAssociation(scope: Int, profileName: CPointer<*>?, targetAdapterID: CValue<platform.windows.LUID>, sourceID: UInt, setAsDefault: Int, associateAsAdvancedColor: Int): Int = memScoped { proc(procs, 115, "mscms.dll", "ColorProfileAddDisplayAssociation").toCPointer<CFunction<(Int, Long, Long, Int, Int, Int) -> Int>>()!!(scope, address(profileName), byValue(targetAdapterID.getPointer(this), sizeOf<platform.windows.LUID>()), sourceID.toInt(), setAsDefault, associateAsAdvancedColor) }

fun ColorProfileAddDisplayAssociation(scope: Int, profileName: CValuesRef<*>?, targetAdapterID: CValue<platform.windows.LUID>, sourceID: UInt, setAsDefault: Int, associateAsAdvancedColor: Int): Int = memScoped { ColorProfileAddDisplayAssociation(scope, profileName?.getPointer(this), targetAdapterID, sourceID, setAsDefault, associateAsAdvancedColor) }

fun ColorProfileRemoveDisplayAssociation(scope: Int, profileName: CPointer<*>?, targetAdapterID: CValue<platform.windows.LUID>, sourceID: UInt, dissociateAdvancedColor: Int): Int = memScoped { proc(procs, 116, "mscms.dll", "ColorProfileRemoveDisplayAssociation").toCPointer<CFunction<(Int, Long, Long, Int, Int) -> Int>>()!!(scope, address(profileName), byValue(targetAdapterID.getPointer(this), sizeOf<platform.windows.LUID>()), sourceID.toInt(), dissociateAdvancedColor) }

fun ColorProfileRemoveDisplayAssociation(scope: Int, profileName: CValuesRef<*>?, targetAdapterID: CValue<platform.windows.LUID>, sourceID: UInt, dissociateAdvancedColor: Int): Int = memScoped { ColorProfileRemoveDisplayAssociation(scope, profileName?.getPointer(this), targetAdapterID, sourceID, dissociateAdvancedColor) }

fun ColorProfileSetDisplayDefaultAssociation(scope: Int, profileName: CPointer<*>?, profileType: Int, profileSubType: Int, targetAdapterID: CValue<platform.windows.LUID>, sourceID: UInt): Int = memScoped { proc(procs, 117, "mscms.dll", "ColorProfileSetDisplayDefaultAssociation").toCPointer<CFunction<(Int, Long, Int, Int, Long, Int) -> Int>>()!!(scope, address(profileName), profileType, profileSubType, byValue(targetAdapterID.getPointer(this), sizeOf<platform.windows.LUID>()), sourceID.toInt()) }

fun ColorProfileSetDisplayDefaultAssociation(scope: Int, profileName: CValuesRef<*>?, profileType: Int, profileSubType: Int, targetAdapterID: CValue<platform.windows.LUID>, sourceID: UInt): Int = memScoped { ColorProfileSetDisplayDefaultAssociation(scope, profileName?.getPointer(this), profileType, profileSubType, targetAdapterID, sourceID) }

fun ColorProfileGetDisplayList(scope: Int, targetAdapterID: CValue<platform.windows.LUID>, sourceID: UInt, profileList: CPointer<*>?, profileCount: CPointer<*>?): Int = memScoped { proc(procs, 118, "mscms.dll", "ColorProfileGetDisplayList").toCPointer<CFunction<(Int, Long, Int, Long, Long) -> Int>>()!!(scope, byValue(targetAdapterID.getPointer(this), sizeOf<platform.windows.LUID>()), sourceID.toInt(), address(profileList), address(profileCount)) }

fun ColorProfileGetDisplayList(scope: Int, targetAdapterID: CValue<platform.windows.LUID>, sourceID: UInt, profileList: CValuesRef<*>?, profileCount: CValuesRef<*>?): Int = memScoped { ColorProfileGetDisplayList(scope, targetAdapterID, sourceID, profileList?.getPointer(this), profileCount?.getPointer(this)) }

fun ColorProfileGetDisplayDefault(scope: Int, targetAdapterID: CValue<platform.windows.LUID>, sourceID: UInt, profileType: Int, profileSubType: Int, profileName: CPointer<*>?): Int = memScoped { proc(procs, 119, "mscms.dll", "ColorProfileGetDisplayDefault").toCPointer<CFunction<(Int, Long, Int, Int, Int, Long) -> Int>>()!!(scope, byValue(targetAdapterID.getPointer(this), sizeOf<platform.windows.LUID>()), sourceID.toInt(), profileType, profileSubType, address(profileName)) }

fun ColorProfileGetDisplayDefault(scope: Int, targetAdapterID: CValue<platform.windows.LUID>, sourceID: UInt, profileType: Int, profileSubType: Int, profileName: CValuesRef<*>?): Int = memScoped { ColorProfileGetDisplayDefault(scope, targetAdapterID, sourceID, profileType, profileSubType, profileName?.getPointer(this)) }

fun ColorProfileGetDisplayUserScope(targetAdapterID: CValue<platform.windows.LUID>, sourceID: UInt, scope: CPointer<*>?): Int = memScoped { proc(procs, 120, "mscms.dll", "ColorProfileGetDisplayUserScope").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(byValue(targetAdapterID.getPointer(this), sizeOf<platform.windows.LUID>()), sourceID.toInt(), address(scope)) }

fun ColorProfileGetDisplayUserScope(targetAdapterID: CValue<platform.windows.LUID>, sourceID: UInt, scope: CValuesRef<*>?): Int = memScoped { ColorProfileGetDisplayUserScope(targetAdapterID, sourceID, scope?.getPointer(this)) }

fun ColorProfileGetDeviceCapabilities(scope: Int, targetAdapterID: CValue<platform.windows.LUID>, sourceID: UInt, capsType: Int, outputCapabilities: CPointer<*>?): Int = memScoped { proc(procs, 121, "mscms.dll", "ColorProfileGetDeviceCapabilities").toCPointer<CFunction<(Int, Long, Int, Int, Long) -> Int>>()!!(scope, byValue(targetAdapterID.getPointer(this), sizeOf<platform.windows.LUID>()), sourceID.toInt(), capsType, address(outputCapabilities)) }

fun ColorProfileGetDeviceCapabilities(scope: Int, targetAdapterID: CValue<platform.windows.LUID>, sourceID: UInt, capsType: Int, outputCapabilities: CValuesRef<*>?): Int = memScoped { ColorProfileGetDeviceCapabilities(scope, targetAdapterID, sourceID, capsType, outputCapabilities?.getPointer(this)) }

typealias BMFORMAT = Int

const val BM_x555RGB: Int = 0

const val BM_x555XYZ: Int = 257

const val BM_x555Yxy: Int = 258

const val BM_x555Lab: Int = 259

const val BM_x555G3CH: Int = 260

const val BM_RGBTRIPLETS: Int = 2

const val BM_BGRTRIPLETS: Int = 4

const val BM_XYZTRIPLETS: Int = 513

const val BM_YxyTRIPLETS: Int = 514

const val BM_LabTRIPLETS: Int = 515

const val BM_G3CHTRIPLETS: Int = 516

const val BM_5CHANNEL: Int = 517

const val BM_6CHANNEL: Int = 518

const val BM_7CHANNEL: Int = 519

const val BM_8CHANNEL: Int = 520

const val BM_GRAY: Int = 521

const val BM_xRGBQUADS: Int = 8

const val BM_xBGRQUADS: Int = 16

const val BM_xG3CHQUADS: Int = 772

const val BM_KYMCQUADS: Int = 773

const val BM_CMYKQUADS: Int = 32

const val BM_10b_RGB: Int = 9

const val BM_10b_XYZ: Int = 1025

const val BM_10b_Yxy: Int = 1026

const val BM_10b_Lab: Int = 1027

const val BM_10b_G3CH: Int = 1028

const val BM_NAMED_INDEX: Int = 1029

const val BM_16b_RGB: Int = 10

const val BM_16b_XYZ: Int = 1281

const val BM_16b_Yxy: Int = 1282

const val BM_16b_Lab: Int = 1283

const val BM_16b_G3CH: Int = 1284

const val BM_16b_GRAY: Int = 1285

const val BM_565RGB: Int = 1

const val BM_32b_scRGB: Int = 1537

const val BM_32b_scARGB: Int = 1538

const val BM_S2DOT13FIXED_scRGB: Int = 1539

const val BM_S2DOT13FIXED_scARGB: Int = 1540

const val BM_R10G10B10A2: Int = 1793

const val BM_R10G10B10A2_XR: Int = 1794

const val BM_R16G16B16A16_FLOAT: Int = 1795

class BlackInformation(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var fBlackOnly: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var blackWeight: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

class CMYKCOLOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var cyan: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var magenta: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var yellow: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var black: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class COLOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var reserved1: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var reserved2: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(8L).value
            set(value) {
                memberAt<COpaquePointerVar>(8L).value = value
            }
    }

    val gray: GRAYCOLOR get() = memberAt(0L)
    val rgb: RGBCOLOR get() = memberAt(0L)
    val cmyk: CMYKCOLOR get() = memberAt(0L)
    val XYZ: XYZCOLOR get() = memberAt(0L)
    val Yxy: YxyCOLOR get() = memberAt(0L)
    val Lab: LabCOLOR get() = memberAt(0L)
    val gen3ch: GENERIC3CHANNEL get() = memberAt(0L)
    val named: NAMEDCOLOR get() = memberAt(0L)
    val hifi: HiFiCOLOR get() = memberAt(0L)
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

typealias COLORDATATYPE = Int

const val COLOR_BYTE: Int = 1

const val COLOR_WORD: Int = 2

const val COLOR_FLOAT: Int = 3

const val COLOR_S2DOT13FIXED: Int = 4

const val COLOR_10b_R10G10B10A2: Int = 5

const val COLOR_10b_R10G10B10A2_XR: Int = 6

const val COLOR_FLOAT16: Int = 7

class COLORMATCHSETUPA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pSourceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwRenderIntent: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwProofingIntent: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var pMonitorProfile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ccMonitorProfile: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var pPrinterProfile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var ccPrinterProfile: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var pTargetProfile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var ccTargetProfile: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var lpfnApplyCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var lParamApplyCallback: Long
        get() = memberAt<LongVar>(128L).value
        set(value) {
            memberAt<LongVar>(128L).value = value
        }
}

class COLORMATCHSETUPW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pSourceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwRenderIntent: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwProofingIntent: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var pMonitorProfile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ccMonitorProfile: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var pPrinterProfile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var ccPrinterProfile: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var pTargetProfile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var ccTargetProfile: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var lpfnApplyCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var lParamApplyCallback: Long
        get() = memberAt<LongVar>(128L).value
        set(value) {
            memberAt<LongVar>(128L).value = value
        }
}

typealias COLORPROFILESUBTYPE = Int

const val CPST_PERCEPTUAL: Int = 0

const val CPST_RELATIVE_COLORIMETRIC: Int = 1

const val CPST_SATURATION: Int = 2

const val CPST_ABSOLUTE_COLORIMETRIC: Int = 3

const val CPST_NONE: Int = 4

const val CPST_RGB_WORKING_SPACE: Int = 5

const val CPST_CUSTOM_WORKING_SPACE: Int = 6

const val CPST_STANDARD_DISPLAY_COLOR_MODE: Int = 7

const val CPST_EXTENDED_DISPLAY_COLOR_MODE: Int = 8

typealias COLORPROFILETYPE = Int

const val CPT_ICC: Int = 0

const val CPT_DMP: Int = 1

const val CPT_CAMP: Int = 2

const val CPT_GMMP: Int = 3

typealias COLORTYPE = Int

const val COLOR_GRAY: Int = 1

const val COLOR_RGB: Int = 2

const val COLOR_XYZ: Int = 3

const val COLOR_Yxy: Int = 4

const val COLOR_Lab: Int = 5

const val COLOR_3_CHANNEL: Int = 6

const val COLOR_CMYK: Int = 7

const val COLOR_5_CHANNEL: Int = 8

const val COLOR_6_CHANNEL: Int = 9

const val COLOR_7_CHANNEL: Int = 10

const val COLOR_8_CHANNEL: Int = 11

const val COLOR_NAMED: Int = 12

typealias COLOR_MATCH_TO_TARGET_ACTION = UInt

const val CS_ENABLE: UInt = 0x1u

const val CS_DISABLE: UInt = 0x2u

const val CS_DELETE_TRANSFORM: UInt = 0x3u

class EMRCREATECOLORSPACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(340, 4)

    val emr: windows.win32.graphics.gdi.EMR get() = memberAt(0L)
    var ihCS: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val lcs: LOGCOLORSPACEA get() = memberAt(12L)
}

class EMRCREATECOLORSPACEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(612, 4)

    val emr: windows.win32.graphics.gdi.EMR get() = memberAt(0L)
    var ihCS: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val lcs: LOGCOLORSPACEW get() = memberAt(12L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(600L).value
        set(value) {
            memberAt<UIntVar>(600L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(604L).value
        set(value) {
            memberAt<UIntVar>(604L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(608L)
}

class ENUMTYPEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFields: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pDeviceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwMediaType: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwDitheringMode: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val dwResolution: CPointer<UIntVar> get() = arrayMemberAt(32L)
    var dwCMMType: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwClass: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwDataColorSpace: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwConnectionSpace: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwSignature: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwPlatform: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwProfileFlags: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwManufacturer: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwModel: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val dwAttributes: CPointer<UIntVar> get() = arrayMemberAt(76L)
    var dwRenderingIntent: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var dwCreator: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var dwDeviceClass: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
}

class ENUMTYPEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFields: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pDeviceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwMediaType: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwDitheringMode: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val dwResolution: CPointer<UIntVar> get() = arrayMemberAt(32L)
    var dwCMMType: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwClass: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwDataColorSpace: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwConnectionSpace: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwSignature: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwPlatform: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwProfileFlags: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwManufacturer: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwModel: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val dwAttributes: CPointer<UIntVar> get() = arrayMemberAt(76L)
    var dwRenderingIntent: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var dwCreator: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var dwDeviceClass: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
}

class GENERIC3CHANNEL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var ch1: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ch2: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var ch3: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class GRAYCOLOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    var gray: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class GamutBoundaryDescription(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pPrimaries: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cNeutralSamples: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pNeutralSamples: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pReferenceShell: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pPlausibleShell: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pPossibleShell: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class GamutShell(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var JMin: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var JMax: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var cVertices: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cTriangles: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pVertices: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pTriangles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class GamutShellTriangle(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val aVertexIndex: CPointer<UIntVar> get() = arrayMemberAt(0L)
}

typealias HCOLORSPACE = COpaquePointer?

class HiFiCOLOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    val channel: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

typealias ICM_COMMAND = UInt

const val ICM_ADDPROFILE: UInt = 0x1u

const val ICM_DELETEPROFILE: UInt = 0x2u

const val ICM_QUERYPROFILE: UInt = 0x3u

const val ICM_SETDEFAULTPROFILE: UInt = 0x4u

const val ICM_REGISTERICMATCHER: UInt = 0x5u

const val ICM_UNREGISTERICMATCHER: UInt = 0x6u

const val ICM_QUERYMATCH: UInt = 0x7u

typealias ICM_MODE = Int

const val ICM_OFF: Int = 1

const val ICM_ON: Int = 2

const val ICM_QUERY: Int = 3

const val ICM_DONE_OUTSIDEDC: Int = 4

private fun abiIDeviceModelPlugIn_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiIDeviceModelPlugIn_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceModelPlugIn_5(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIDeviceModelPlugIn_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIDeviceModelPlugIn_7(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIDeviceModelPlugIn_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDeviceModelPlugIn_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceModelPlugIn_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDeviceModelPlugIn_11(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiIDeviceModelPlugIn_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeviceModelPlugIn_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IDeviceModelPlugIn(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(bstrXml: CPointer<*>?, cNumModels: UInt, iModelPosition: UInt): Int = checkHresult(abiIDeviceModelPlugIn_3(ptr, bstrXml, cNumModels, iModelPosition))
    fun Initialize(bstrXml: CValuesRef<*>?, cNumModels: UInt, iModelPosition: UInt): Int = memScoped { Initialize(bstrXml?.getPointer(this), cNumModels, iModelPosition) }
    fun GetNumChannels(pNumChannels: CPointer<*>?): Int = checkHresult(abiIDeviceModelPlugIn_4(ptr, pNumChannels))
    fun GetNumChannels(pNumChannels: CValuesRef<*>?): Int = memScoped { GetNumChannels(pNumChannels?.getPointer(this)) }
    fun DeviceToColorimetricColors(cColors: UInt, cChannels: UInt, pDeviceValues: CPointer<*>?, pXYZColors: CPointer<*>?): Int = checkHresult(abiIDeviceModelPlugIn_5(ptr, cColors, cChannels, pDeviceValues, pXYZColors))
    fun DeviceToColorimetricColors(cColors: UInt, cChannels: UInt, pDeviceValues: CValuesRef<*>?, pXYZColors: CValuesRef<*>?): Int = memScoped { DeviceToColorimetricColors(cColors, cChannels, pDeviceValues?.getPointer(this), pXYZColors?.getPointer(this)) }
    fun ColorimetricToDeviceColors(cColors: UInt, cChannels: UInt, pXYZColors: CPointer<*>?, pDeviceValues: CPointer<*>?): Int = checkHresult(abiIDeviceModelPlugIn_6(ptr, cColors, cChannels, pXYZColors, pDeviceValues))
    fun ColorimetricToDeviceColors(cColors: UInt, cChannels: UInt, pXYZColors: CValuesRef<*>?, pDeviceValues: CValuesRef<*>?): Int = memScoped { ColorimetricToDeviceColors(cColors, cChannels, pXYZColors?.getPointer(this), pDeviceValues?.getPointer(this)) }
    fun ColorimetricToDeviceColorsWithBlack(cColors: UInt, cChannels: UInt, pXYZColors: CPointer<*>?, pBlackInformation: CPointer<*>?, pDeviceValues: CPointer<*>?): Int = checkHresult(abiIDeviceModelPlugIn_7(ptr, cColors, cChannels, pXYZColors, pBlackInformation, pDeviceValues))
    fun ColorimetricToDeviceColorsWithBlack(cColors: UInt, cChannels: UInt, pXYZColors: CValuesRef<*>?, pBlackInformation: CValuesRef<*>?, pDeviceValues: CValuesRef<*>?): Int = memScoped { ColorimetricToDeviceColorsWithBlack(cColors, cChannels, pXYZColors?.getPointer(this), pBlackInformation?.getPointer(this), pDeviceValues?.getPointer(this)) }
    fun SetTransformDeviceModelInfo(iModelPosition: UInt, pIDeviceModelOther: CPointer<*>?): Int = checkHresult(abiIDeviceModelPlugIn_8(ptr, iModelPosition, pIDeviceModelOther))
    fun SetTransformDeviceModelInfo(iModelPosition: UInt, pIDeviceModelOther: CValuesRef<*>?): Int = memScoped { SetTransformDeviceModelInfo(iModelPosition, pIDeviceModelOther?.getPointer(this)) }
    fun GetPrimarySamples(pPrimaryColor: CPointer<*>?): Int = checkHresult(abiIDeviceModelPlugIn_9(ptr, pPrimaryColor))
    fun GetPrimarySamples(pPrimaryColor: CValuesRef<*>?): Int = memScoped { GetPrimarySamples(pPrimaryColor?.getPointer(this)) }
    fun GetGamutBoundaryMeshSize(pNumVertices: CPointer<*>?, pNumTriangles: CPointer<*>?): Int = checkHresult(abiIDeviceModelPlugIn_10(ptr, pNumVertices, pNumTriangles))
    fun GetGamutBoundaryMeshSize(pNumVertices: CValuesRef<*>?, pNumTriangles: CValuesRef<*>?): Int = memScoped { GetGamutBoundaryMeshSize(pNumVertices?.getPointer(this), pNumTriangles?.getPointer(this)) }
    fun GetGamutBoundaryMesh(cChannels: UInt, cVertices: UInt, cTriangles: UInt, pVertices: CPointer<*>?, pTriangles: CPointer<*>?): Int = checkHresult(abiIDeviceModelPlugIn_11(ptr, cChannels, cVertices, cTriangles, pVertices, pTriangles))
    fun GetGamutBoundaryMesh(cChannels: UInt, cVertices: UInt, cTriangles: UInt, pVertices: CValuesRef<*>?, pTriangles: CValuesRef<*>?): Int = memScoped { GetGamutBoundaryMesh(cChannels, cVertices, cTriangles, pVertices?.getPointer(this), pTriangles?.getPointer(this)) }
    fun GetNeutralAxisSize(pcColors: CPointer<*>?): Int = checkHresult(abiIDeviceModelPlugIn_12(ptr, pcColors))
    fun GetNeutralAxisSize(pcColors: CValuesRef<*>?): Int = memScoped { GetNeutralAxisSize(pcColors?.getPointer(this)) }
    fun GetNeutralAxis(cColors: UInt, pXYZColors: CPointer<*>?): Int = checkHresult(abiIDeviceModelPlugIn_13(ptr, cColors, pXYZColors))
    fun GetNeutralAxis(cColors: UInt, pXYZColors: CValuesRef<*>?): Int = memScoped { GetNeutralAxis(cColors, pXYZColors?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cd63475u, 0x7c4u, 0x46feu, 0xa903d655316d11fduL)
    }
}

interface IDeviceModelPlugInImpl {
    fun Initialize(bstrXml: COpaquePointer?, cNumModels: UInt, iModelPosition: UInt): Int
    fun GetNumChannels(pNumChannels: COpaquePointer?): Int
    fun DeviceToColorimetricColors(cColors: UInt, cChannels: UInt, pDeviceValues: COpaquePointer?, pXYZColors: COpaquePointer?): Int
    fun ColorimetricToDeviceColors(cColors: UInt, cChannels: UInt, pXYZColors: COpaquePointer?, pDeviceValues: COpaquePointer?): Int
    fun ColorimetricToDeviceColorsWithBlack(cColors: UInt, cChannels: UInt, pXYZColors: COpaquePointer?, pBlackInformation: COpaquePointer?, pDeviceValues: COpaquePointer?): Int
    fun SetTransformDeviceModelInfo(iModelPosition: UInt, pIDeviceModelOther: COpaquePointer?): Int
    fun GetPrimarySamples(pPrimaryColor: COpaquePointer?): Int
    fun GetGamutBoundaryMeshSize(pNumVertices: COpaquePointer?, pNumTriangles: COpaquePointer?): Int
    fun GetGamutBoundaryMesh(cChannels: UInt, cVertices: UInt, cTriangles: UInt, pVertices: COpaquePointer?, pTriangles: COpaquePointer?): Int
    fun GetNeutralAxisSize(pcColors: COpaquePointer?): Int
    fun GetNeutralAxis(cColors: UInt, pXYZColors: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cd63475u, 0x7c4u, 0x46feu, 0xa903d655316d11fduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1cd63475u, 0x7c4u, 0x46feu, 0xa903d655316d11fduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IDeviceModelPlugInImpl).Initialize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDeviceModelPlugInImpl).GetNumChannels(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDeviceModelPlugInImpl).DeviceToColorimetricColors(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDeviceModelPlugInImpl).ColorimetricToDeviceColors(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDeviceModelPlugInImpl).ColorimetricToDeviceColorsWithBlack(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDeviceModelPlugInImpl).SetTransformDeviceModelInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDeviceModelPlugInImpl).GetPrimarySamples(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDeviceModelPlugInImpl).GetGamutBoundaryMeshSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDeviceModelPlugInImpl).GetGamutBoundaryMesh(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDeviceModelPlugInImpl).GetNeutralAxisSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDeviceModelPlugInImpl).GetNeutralAxis(a0, a1) } },
            ))
        }
    }
}

private fun abiIGamutMapModelPlugIn_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIGamutMapModelPlugIn_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IGamutMapModelPlugIn(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(bstrXml: CPointer<*>?, pSrcPlugIn: CPointer<*>?, pDestPlugIn: CPointer<*>?, pSrcGBD: CPointer<*>?, pDestGBD: CPointer<*>?): Int = checkHresult(abiIGamutMapModelPlugIn_3(ptr, bstrXml, pSrcPlugIn, pDestPlugIn, pSrcGBD, pDestGBD))
    fun Initialize(bstrXml: CValuesRef<*>?, pSrcPlugIn: CValuesRef<*>?, pDestPlugIn: CValuesRef<*>?, pSrcGBD: CValuesRef<*>?, pDestGBD: CValuesRef<*>?): Int = memScoped { Initialize(bstrXml?.getPointer(this), pSrcPlugIn?.getPointer(this), pDestPlugIn?.getPointer(this), pSrcGBD?.getPointer(this), pDestGBD?.getPointer(this)) }
    fun SourceToDestinationAppearanceColors(cColors: UInt, pInputColors: CPointer<*>?, pOutputColors: CPointer<*>?): Int = checkHresult(abiIGamutMapModelPlugIn_4(ptr, cColors, pInputColors, pOutputColors))
    fun SourceToDestinationAppearanceColors(cColors: UInt, pInputColors: CValuesRef<*>?, pOutputColors: CValuesRef<*>?): Int = memScoped { SourceToDestinationAppearanceColors(cColors, pInputColors?.getPointer(this), pOutputColors?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2dd80115u, 0xad1eu, 0x41f6u, 0xa219a4f4b583d1f9uL)
    }
}

interface IGamutMapModelPlugInImpl {
    fun Initialize(bstrXml: COpaquePointer?, pSrcPlugIn: COpaquePointer?, pDestPlugIn: COpaquePointer?, pSrcGBD: COpaquePointer?, pDestGBD: COpaquePointer?): Int
    fun SourceToDestinationAppearanceColors(cColors: UInt, pInputColors: COpaquePointer?, pOutputColors: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2dd80115u, 0xad1eu, 0x41f6u, 0xa219a4f4b583d1f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2dd80115u, 0xad1eu, 0x41f6u, 0xa219a4f4b583d1f9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IGamutMapModelPlugInImpl).Initialize(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IGamutMapModelPlugInImpl).SourceToDestinationAppearanceColors(a0, a1, a2) } },
            ))
        }
    }
}

class JChColorF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var J: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var C: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var h: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

class JabColorF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var J: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var a: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var b: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

typealias LCSCSTYPE = Int

const val LCS_CALIBRATED_RGB: Int = 0

const val LCS_sRGB: Int = 1934772034

const val LCS_WINDOWS_COLOR_SPACE: Int = 1466527264

class LOGCOLORSPACEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(328, 4)

    var lcsSignature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lcsVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lcsSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lcsCSType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var lcsIntent: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val lcsEndpoints: windows.win32.graphics.gdi.CIEXYZTRIPLE get() = memberAt(20L)
    var lcsGammaRed: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var lcsGammaGreen: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var lcsGammaBlue: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    val lcsFilename: CPointer<ByteVar> get() = arrayMemberAt(68L)
}

class LOGCOLORSPACEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(588, 4)

    var lcsSignature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lcsVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lcsSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lcsCSType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var lcsIntent: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val lcsEndpoints: windows.win32.graphics.gdi.CIEXYZTRIPLE get() = memberAt(20L)
    var lcsGammaRed: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var lcsGammaGreen: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var lcsGammaBlue: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    val lcsFilename: CPointer<UShortVar> get() = arrayMemberAt(68L)
}

class LabCOLOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var L: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var a: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var b: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class NAMEDCOLOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var dwIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class NAMED_PROFILE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCountDevCoordinates: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val szPrefix: CPointer<ByteVar> get() = arrayMemberAt(12L)
    val szSuffix: CPointer<ByteVar> get() = arrayMemberAt(44L)
}

class PROFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pProfileData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbDataSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class PROFILEHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 4)

    var phSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var phCMMType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var phVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var phClass: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var phDataColorSpace: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var phConnectionSpace: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val phDateTime: CPointer<UIntVar> get() = arrayMemberAt(24L)
    var phSignature: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var phPlatform: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var phProfileFlags: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var phManufacturer: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var phModel: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    val phAttributes: CPointer<UIntVar> get() = arrayMemberAt(56L)
    var phRenderingIntent: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    val phIlluminant: windows.win32.graphics.gdi.CIEXYZ get() = memberAt(68L)
    var phCreator: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    val phReserved: CPointer<UByteVar> get() = arrayMemberAt(84L)
}

class PrimaryJabColors(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 4)

    val red: JabColorF get() = memberAt(0L)
    val yellow: JabColorF get() = memberAt(12L)
    val green: JabColorF get() = memberAt(24L)
    val cyan: JabColorF get() = memberAt(36L)
    val blue: JabColorF get() = memberAt(48L)
    val magenta: JabColorF get() = memberAt(60L)
    val black: JabColorF get() = memberAt(72L)
    val white: JabColorF get() = memberAt(84L)
}

class PrimaryXYZColors(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 4)

    val red: XYZColorF get() = memberAt(0L)
    val yellow: XYZColorF get() = memberAt(12L)
    val green: XYZColorF get() = memberAt(24L)
    val cyan: XYZColorF get() = memberAt(36L)
    val blue: XYZColorF get() = memberAt(48L)
    val magenta: XYZColorF get() = memberAt(60L)
    val black: XYZColorF get() = memberAt(72L)
    val white: XYZColorF get() = memberAt(84L)
}

class RGBCOLOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var red: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var green: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var blue: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

typealias WCS_DEVICE_CAPABILITIES_TYPE = Int

const val VideoCardGammaTable: Int = 1

const val MicrosoftHardwareColorV2: Int = 2

class WCS_DEVICE_MHC2_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SupportsMhc2: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var RegammaLutEntryCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var CscXyzMatrixRows: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var CscXyzMatrixColumns: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class WCS_DEVICE_VCGT_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SupportsVcgt: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias WCS_PROFILE_MANAGEMENT_SCOPE = Int

const val WCS_PROFILE_MANAGEMENT_SCOPE_SYSTEM_WIDE: Int = 0

const val WCS_PROFILE_MANAGEMENT_SCOPE_CURRENT_USER: Int = 1

class XYZCOLOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var X: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Y: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Z: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class XYZColorF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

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
    var Z: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

class YxyCOLOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var Y: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var x: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var y: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

