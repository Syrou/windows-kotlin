@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.magnification

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(19)

const val WC_MAGNIFIERA: String = "Magnifier"

const val WC_MAGNIFIERW: String = "Magnifier"

const val WC_MAGNIFIER: String = "Magnifier"

const val MS_SHOWMAGNIFIEDCURSOR: Int = 1

const val MS_CLIPAROUNDCURSOR: Int = 2

const val MS_INVERTCOLORS: Int = 4

fun MagInitialize(): Int = proc(procs, 0, "MAGNIFICATION.dll", "MagInitialize").toCPointer<CFunction<() -> Int>>()!!()

fun MagUninitialize(): Int = proc(procs, 1, "MAGNIFICATION.dll", "MagUninitialize").toCPointer<CFunction<() -> Int>>()!!()

fun MagSetWindowSource(hwnd: CPointer<*>?, rect: CValue<platform.windows.RECT>): Int = memScoped { proc(procs, 2, "MAGNIFICATION.dll", "MagSetWindowSource").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), byValue(rect.getPointer(this), sizeOf<platform.windows.RECT>())) }

fun MagSetWindowSource(hwnd: CValuesRef<*>?, rect: CValue<platform.windows.RECT>): Int = memScoped { MagSetWindowSource(hwnd?.getPointer(this), rect) }

fun MagGetWindowSource(hwnd: CPointer<*>?, pRect: CPointer<*>?): Int = proc(procs, 3, "MAGNIFICATION.dll", "MagGetWindowSource").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(pRect))

fun MagGetWindowSource(hwnd: CValuesRef<*>?, pRect: CValuesRef<*>?): Int = memScoped { MagGetWindowSource(hwnd?.getPointer(this), pRect?.getPointer(this)) }

fun MagSetWindowTransform(hwnd: CPointer<*>?, pTransform: CPointer<*>?): Int = proc(procs, 4, "MAGNIFICATION.dll", "MagSetWindowTransform").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(pTransform))

fun MagSetWindowTransform(hwnd: CValuesRef<*>?, pTransform: CValuesRef<*>?): Int = memScoped { MagSetWindowTransform(hwnd?.getPointer(this), pTransform?.getPointer(this)) }

fun MagGetWindowTransform(hwnd: CPointer<*>?, pTransform: CPointer<*>?): Int = proc(procs, 5, "MAGNIFICATION.dll", "MagGetWindowTransform").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(pTransform))

fun MagGetWindowTransform(hwnd: CValuesRef<*>?, pTransform: CValuesRef<*>?): Int = memScoped { MagGetWindowTransform(hwnd?.getPointer(this), pTransform?.getPointer(this)) }

fun MagSetWindowFilterList(hwnd: CPointer<*>?, dwFilterMode: UInt, count: Int, pHWND: CPointer<*>?): Int = proc(procs, 6, "MAGNIFICATION.dll", "MagSetWindowFilterList").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hwnd), dwFilterMode.toInt(), count, address(pHWND))

fun MagSetWindowFilterList(hwnd: CValuesRef<*>?, dwFilterMode: UInt, count: Int, pHWND: CValuesRef<*>?): Int = memScoped { MagSetWindowFilterList(hwnd?.getPointer(this), dwFilterMode, count, pHWND?.getPointer(this)) }

fun MagGetWindowFilterList(hwnd: CPointer<*>?, pdwFilterMode: CPointer<*>?, count: Int, pHWND: CPointer<*>?): Int = proc(procs, 7, "MAGNIFICATION.dll", "MagGetWindowFilterList").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hwnd), address(pdwFilterMode), count, address(pHWND))

fun MagGetWindowFilterList(hwnd: CValuesRef<*>?, pdwFilterMode: CValuesRef<*>?, count: Int, pHWND: CValuesRef<*>?): Int = memScoped { MagGetWindowFilterList(hwnd?.getPointer(this), pdwFilterMode?.getPointer(this), count, pHWND?.getPointer(this)) }

fun MagSetImageScalingCallback(hwnd: CPointer<*>?, callback: CPointer<*>?): Int = proc(procs, 8, "MAGNIFICATION.dll", "MagSetImageScalingCallback").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(callback))

fun MagSetImageScalingCallback(hwnd: CValuesRef<*>?, callback: CValuesRef<*>?): Int = memScoped { MagSetImageScalingCallback(hwnd?.getPointer(this), callback?.getPointer(this)) }

fun MagGetImageScalingCallback(hwnd: CPointer<*>?): COpaquePointer? = proc(procs, 9, "MAGNIFICATION.dll", "MagGetImageScalingCallback").toCPointer<CFunction<(Long) -> Long>>()!!(address(hwnd)).toCPointer<COpaque>()

fun MagGetImageScalingCallback(hwnd: CValuesRef<*>?): COpaquePointer? = memScoped { MagGetImageScalingCallback(hwnd?.getPointer(this)) }

fun MagSetColorEffect(hwnd: CPointer<*>?, pEffect: CPointer<*>?): Int = proc(procs, 10, "MAGNIFICATION.dll", "MagSetColorEffect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(pEffect))

fun MagSetColorEffect(hwnd: CValuesRef<*>?, pEffect: CValuesRef<*>?): Int = memScoped { MagSetColorEffect(hwnd?.getPointer(this), pEffect?.getPointer(this)) }

fun MagGetColorEffect(hwnd: CPointer<*>?, pEffect: CPointer<*>?): Int = proc(procs, 11, "MAGNIFICATION.dll", "MagGetColorEffect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(pEffect))

fun MagGetColorEffect(hwnd: CValuesRef<*>?, pEffect: CValuesRef<*>?): Int = memScoped { MagGetColorEffect(hwnd?.getPointer(this), pEffect?.getPointer(this)) }

fun MagSetFullscreenTransform(magLevel: Float, xOffset: Int, yOffset: Int): Int = proc(procs, 12, "MAGNIFICATION.dll", "MagSetFullscreenTransform").toCPointer<CFunction<(Float, Int, Int) -> Int>>()!!(magLevel, xOffset, yOffset)

fun MagGetFullscreenTransform(pMagLevel: CPointer<*>?, pxOffset: CPointer<*>?, pyOffset: CPointer<*>?): Int = proc(procs, 13, "MAGNIFICATION.dll", "MagGetFullscreenTransform").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pMagLevel), address(pxOffset), address(pyOffset))

fun MagGetFullscreenTransform(pMagLevel: CValuesRef<*>?, pxOffset: CValuesRef<*>?, pyOffset: CValuesRef<*>?): Int = memScoped { MagGetFullscreenTransform(pMagLevel?.getPointer(this), pxOffset?.getPointer(this), pyOffset?.getPointer(this)) }

fun MagSetFullscreenColorEffect(pEffect: CPointer<*>?): Int = proc(procs, 14, "MAGNIFICATION.dll", "MagSetFullscreenColorEffect").toCPointer<CFunction<(Long) -> Int>>()!!(address(pEffect))

fun MagSetFullscreenColorEffect(pEffect: CValuesRef<*>?): Int = memScoped { MagSetFullscreenColorEffect(pEffect?.getPointer(this)) }

fun MagGetFullscreenColorEffect(pEffect: CPointer<*>?): Int = proc(procs, 15, "MAGNIFICATION.dll", "MagGetFullscreenColorEffect").toCPointer<CFunction<(Long) -> Int>>()!!(address(pEffect))

fun MagGetFullscreenColorEffect(pEffect: CValuesRef<*>?): Int = memScoped { MagGetFullscreenColorEffect(pEffect?.getPointer(this)) }

fun MagSetInputTransform(fEnabled: Int, pRectSource: CPointer<*>?, pRectDest: CPointer<*>?): Int = proc(procs, 16, "MAGNIFICATION.dll", "MagSetInputTransform").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(fEnabled, address(pRectSource), address(pRectDest))

fun MagSetInputTransform(fEnabled: Int, pRectSource: CValuesRef<*>?, pRectDest: CValuesRef<*>?): Int = memScoped { MagSetInputTransform(fEnabled, pRectSource?.getPointer(this), pRectDest?.getPointer(this)) }

fun MagGetInputTransform(pfEnabled: CPointer<*>?, pRectSource: CPointer<*>?, pRectDest: CPointer<*>?): Int = proc(procs, 17, "MAGNIFICATION.dll", "MagGetInputTransform").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pfEnabled), address(pRectSource), address(pRectDest))

fun MagGetInputTransform(pfEnabled: CValuesRef<*>?, pRectSource: CValuesRef<*>?, pRectDest: CValuesRef<*>?): Int = memScoped { MagGetInputTransform(pfEnabled?.getPointer(this), pRectSource?.getPointer(this), pRectDest?.getPointer(this)) }

fun MagShowSystemCursor(fShowCursor: Int): Int = proc(procs, 18, "MAGNIFICATION.dll", "MagShowSystemCursor").toCPointer<CFunction<(Int) -> Int>>()!!(fShowCursor)

class MAGCOLOREFFECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(100, 4)

    val transform: CPointer<FloatVar> get() = arrayMemberAt(0L)
}

class MAGIMAGEHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var width: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var height: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val format: GUID get() = memberAt(8L)
    var stride: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var offset: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var cbSize: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

class MAGTRANSFORM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val v: CPointer<FloatVar> get() = arrayMemberAt(0L)
}

typealias MW_FILTERMODE = UInt

const val MW_FILTERMODE_EXCLUDE: UInt = 0x0u

const val MW_FILTERMODE_INCLUDE: UInt = 0x1u

