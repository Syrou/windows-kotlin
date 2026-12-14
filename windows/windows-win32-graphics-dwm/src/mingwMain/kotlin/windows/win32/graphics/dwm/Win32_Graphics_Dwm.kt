@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.dwm

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(31)

const val DWM_BB_ENABLE: UInt = 0x1u

const val DWM_BB_BLURREGION: UInt = 0x2u

const val DWM_BB_TRANSITIONONMAXIMIZED: UInt = 0x4u

const val DWMWA_COLOR_DEFAULT: UInt = 0xffffffffu

const val DWMWA_COLOR_NONE: UInt = 0xfffffffeu

const val DWM_CLOAKED_APP: UInt = 0x1u

const val DWM_CLOAKED_SHELL: UInt = 0x2u

const val DWM_CLOAKED_INHERITED: UInt = 0x4u

const val DWM_TNP_RECTDESTINATION: UInt = 0x1u

const val DWM_TNP_RECTSOURCE: UInt = 0x2u

const val DWM_TNP_OPACITY: UInt = 0x4u

const val DWM_TNP_VISIBLE: UInt = 0x8u

const val DWM_TNP_SOURCECLIENTAREAONLY: UInt = 0x10u

const val DWM_FRAME_DURATION_DEFAULT: Int = -1

const val DWM_EC_DISABLECOMPOSITION: UInt = 0x0u

const val DWM_EC_ENABLECOMPOSITION: UInt = 0x1u

const val DWM_SIT_DISPLAYFRAME: UInt = 0x1u

const val c_DwmMaxQueuedBuffers: UInt = 0x8u

const val c_DwmMaxMonitors: UInt = 0x10u

const val c_DwmMaxAdapters: UInt = 0x10u

fun DwmDefWindowProc(hWnd: CPointer<*>?, msg: UInt, wParam: ULong, lParam: Long, plResult: CPointer<*>?): Int = proc(procs, 0, "dwmapi.dll", "DwmDefWindowProc").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hWnd), msg.toInt(), wParam.toLong(), lParam, address(plResult))

fun DwmDefWindowProc(hWnd: CValuesRef<*>?, msg: UInt, wParam: ULong, lParam: Long, plResult: CValuesRef<*>?): Int = memScoped { DwmDefWindowProc(hWnd?.getPointer(this), msg, wParam, lParam, plResult?.getPointer(this)) }

fun DwmEnableBlurBehindWindow(hWnd: CPointer<*>?, pBlurBehind: CPointer<*>?): Int = proc(procs, 1, "dwmapi.dll", "DwmEnableBlurBehindWindow").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(pBlurBehind))

fun DwmEnableBlurBehindWindow(hWnd: CValuesRef<*>?, pBlurBehind: CValuesRef<*>?): Int = memScoped { DwmEnableBlurBehindWindow(hWnd?.getPointer(this), pBlurBehind?.getPointer(this)) }

fun DwmEnableComposition(uCompositionAction: UInt): Int = proc(procs, 2, "dwmapi.dll", "DwmEnableComposition").toCPointer<CFunction<(Int) -> Int>>()!!(uCompositionAction.toInt())

fun DwmEnableMMCSS(fEnableMMCSS: Int): Int = proc(procs, 3, "dwmapi.dll", "DwmEnableMMCSS").toCPointer<CFunction<(Int) -> Int>>()!!(fEnableMMCSS)

fun DwmExtendFrameIntoClientArea(hWnd: CPointer<*>?, pMarInset: CPointer<*>?): Int = proc(procs, 4, "dwmapi.dll", "DwmExtendFrameIntoClientArea").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(pMarInset))

fun DwmExtendFrameIntoClientArea(hWnd: CValuesRef<*>?, pMarInset: CValuesRef<*>?): Int = memScoped { DwmExtendFrameIntoClientArea(hWnd?.getPointer(this), pMarInset?.getPointer(this)) }

fun DwmGetColorizationColor(pcrColorization: CPointer<*>?, pfOpaqueBlend: CPointer<*>?): Int = proc(procs, 5, "dwmapi.dll", "DwmGetColorizationColor").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pcrColorization), address(pfOpaqueBlend))

fun DwmGetColorizationColor(pcrColorization: CValuesRef<*>?, pfOpaqueBlend: CValuesRef<*>?): Int = memScoped { DwmGetColorizationColor(pcrColorization?.getPointer(this), pfOpaqueBlend?.getPointer(this)) }

fun DwmGetCompositionTimingInfo(hwnd: CPointer<*>?, pTimingInfo: CPointer<*>?): Int = proc(procs, 6, "dwmapi.dll", "DwmGetCompositionTimingInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(pTimingInfo))

fun DwmGetCompositionTimingInfo(hwnd: CValuesRef<*>?, pTimingInfo: CValuesRef<*>?): Int = memScoped { DwmGetCompositionTimingInfo(hwnd?.getPointer(this), pTimingInfo?.getPointer(this)) }

fun DwmGetWindowAttribute(hwnd: CPointer<*>?, dwAttribute: UInt, pvAttribute: CPointer<*>?, cbAttribute: UInt): Int = proc(procs, 7, "dwmapi.dll", "DwmGetWindowAttribute").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hwnd), dwAttribute.toInt(), address(pvAttribute), cbAttribute.toInt())

fun DwmGetWindowAttribute(hwnd: CValuesRef<*>?, dwAttribute: UInt, pvAttribute: CValuesRef<*>?, cbAttribute: UInt): Int = memScoped { DwmGetWindowAttribute(hwnd?.getPointer(this), dwAttribute, pvAttribute?.getPointer(this), cbAttribute) }

fun DwmIsCompositionEnabled(pfEnabled: CPointer<*>?): Int = proc(procs, 8, "dwmapi.dll", "DwmIsCompositionEnabled").toCPointer<CFunction<(Long) -> Int>>()!!(address(pfEnabled))

fun DwmIsCompositionEnabled(pfEnabled: CValuesRef<*>?): Int = memScoped { DwmIsCompositionEnabled(pfEnabled?.getPointer(this)) }

fun DwmModifyPreviousDxFrameDuration(hwnd: CPointer<*>?, cRefreshes: Int, fRelative: Int): Int = proc(procs, 9, "dwmapi.dll", "DwmModifyPreviousDxFrameDuration").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hwnd), cRefreshes, fRelative)

fun DwmModifyPreviousDxFrameDuration(hwnd: CValuesRef<*>?, cRefreshes: Int, fRelative: Int): Int = memScoped { DwmModifyPreviousDxFrameDuration(hwnd?.getPointer(this), cRefreshes, fRelative) }

fun DwmQueryThumbnailSourceSize(hThumbnail: Long, pSize: CPointer<*>?): Int = proc(procs, 10, "dwmapi.dll", "DwmQueryThumbnailSourceSize").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hThumbnail, address(pSize))

fun DwmQueryThumbnailSourceSize(hThumbnail: Long, pSize: CValuesRef<*>?): Int = memScoped { DwmQueryThumbnailSourceSize(hThumbnail, pSize?.getPointer(this)) }

fun DwmRegisterThumbnail(hwndDestination: CPointer<*>?, hwndSource: CPointer<*>?, phThumbnailId: CPointer<*>?): Int = proc(procs, 11, "dwmapi.dll", "DwmRegisterThumbnail").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hwndDestination), address(hwndSource), address(phThumbnailId))

fun DwmRegisterThumbnail(hwndDestination: CValuesRef<*>?, hwndSource: CValuesRef<*>?, phThumbnailId: CValuesRef<*>?): Int = memScoped { DwmRegisterThumbnail(hwndDestination?.getPointer(this), hwndSource?.getPointer(this), phThumbnailId?.getPointer(this)) }

fun DwmSetDxFrameDuration(hwnd: CPointer<*>?, cRefreshes: Int): Int = proc(procs, 12, "dwmapi.dll", "DwmSetDxFrameDuration").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hwnd), cRefreshes)

fun DwmSetDxFrameDuration(hwnd: CValuesRef<*>?, cRefreshes: Int): Int = memScoped { DwmSetDxFrameDuration(hwnd?.getPointer(this), cRefreshes) }

fun DwmSetPresentParameters(hwnd: CPointer<*>?, pPresentParams: CPointer<*>?): Int = proc(procs, 13, "dwmapi.dll", "DwmSetPresentParameters").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(pPresentParams))

fun DwmSetPresentParameters(hwnd: CValuesRef<*>?, pPresentParams: CValuesRef<*>?): Int = memScoped { DwmSetPresentParameters(hwnd?.getPointer(this), pPresentParams?.getPointer(this)) }

fun DwmSetWindowAttribute(hwnd: CPointer<*>?, dwAttribute: UInt, pvAttribute: CPointer<*>?, cbAttribute: UInt): Int = proc(procs, 14, "dwmapi.dll", "DwmSetWindowAttribute").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hwnd), dwAttribute.toInt(), address(pvAttribute), cbAttribute.toInt())

fun DwmSetWindowAttribute(hwnd: CValuesRef<*>?, dwAttribute: UInt, pvAttribute: CValuesRef<*>?, cbAttribute: UInt): Int = memScoped { DwmSetWindowAttribute(hwnd?.getPointer(this), dwAttribute, pvAttribute?.getPointer(this), cbAttribute) }

fun DwmUnregisterThumbnail(hThumbnailId: Long): Int = proc(procs, 15, "dwmapi.dll", "DwmUnregisterThumbnail").toCPointer<CFunction<(Long) -> Int>>()!!(hThumbnailId)

fun DwmUpdateThumbnailProperties(hThumbnailId: Long, ptnProperties: CPointer<*>?): Int = proc(procs, 16, "dwmapi.dll", "DwmUpdateThumbnailProperties").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hThumbnailId, address(ptnProperties))

fun DwmUpdateThumbnailProperties(hThumbnailId: Long, ptnProperties: CValuesRef<*>?): Int = memScoped { DwmUpdateThumbnailProperties(hThumbnailId, ptnProperties?.getPointer(this)) }

fun DwmSetIconicThumbnail(hwnd: CPointer<*>?, hbmp: CPointer<*>?, dwSITFlags: UInt): Int = proc(procs, 17, "dwmapi.dll", "DwmSetIconicThumbnail").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hwnd), address(hbmp), dwSITFlags.toInt())

fun DwmSetIconicThumbnail(hwnd: CValuesRef<*>?, hbmp: CValuesRef<*>?, dwSITFlags: UInt): Int = memScoped { DwmSetIconicThumbnail(hwnd?.getPointer(this), hbmp?.getPointer(this), dwSITFlags) }

fun DwmSetIconicLivePreviewBitmap(hwnd: CPointer<*>?, hbmp: CPointer<*>?, pptClient: CPointer<*>?, dwSITFlags: UInt): Int = proc(procs, 18, "dwmapi.dll", "DwmSetIconicLivePreviewBitmap").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hwnd), address(hbmp), address(pptClient), dwSITFlags.toInt())

fun DwmSetIconicLivePreviewBitmap(hwnd: CValuesRef<*>?, hbmp: CValuesRef<*>?, pptClient: CValuesRef<*>?, dwSITFlags: UInt): Int = memScoped { DwmSetIconicLivePreviewBitmap(hwnd?.getPointer(this), hbmp?.getPointer(this), pptClient?.getPointer(this), dwSITFlags) }

fun DwmInvalidateIconicBitmaps(hwnd: CPointer<*>?): Int = proc(procs, 19, "dwmapi.dll", "DwmInvalidateIconicBitmaps").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd))

fun DwmInvalidateIconicBitmaps(hwnd: CValuesRef<*>?): Int = memScoped { DwmInvalidateIconicBitmaps(hwnd?.getPointer(this)) }

fun DwmAttachMilContent(hwnd: CPointer<*>?): Int = proc(procs, 20, "dwmapi.dll", "DwmAttachMilContent").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd))

fun DwmAttachMilContent(hwnd: CValuesRef<*>?): Int = memScoped { DwmAttachMilContent(hwnd?.getPointer(this)) }

fun DwmDetachMilContent(hwnd: CPointer<*>?): Int = proc(procs, 21, "dwmapi.dll", "DwmDetachMilContent").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd))

fun DwmDetachMilContent(hwnd: CValuesRef<*>?): Int = memScoped { DwmDetachMilContent(hwnd?.getPointer(this)) }

fun DwmFlush(): Int = proc(procs, 22, "dwmapi.dll", "DwmFlush").toCPointer<CFunction<() -> Int>>()!!()

fun DwmGetGraphicsStreamTransformHint(uIndex: UInt, pTransform: CPointer<*>?): Int = proc(procs, 23, "dwmapi.dll", "DwmGetGraphicsStreamTransformHint").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uIndex.toInt(), address(pTransform))

fun DwmGetGraphicsStreamTransformHint(uIndex: UInt, pTransform: CValuesRef<*>?): Int = memScoped { DwmGetGraphicsStreamTransformHint(uIndex, pTransform?.getPointer(this)) }

fun DwmGetGraphicsStreamClient(uIndex: UInt, pClientUuid: CPointer<*>?): Int = proc(procs, 24, "dwmapi.dll", "DwmGetGraphicsStreamClient").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uIndex.toInt(), address(pClientUuid))

fun DwmGetGraphicsStreamClient(uIndex: UInt, pClientUuid: CValuesRef<*>?): Int = memScoped { DwmGetGraphicsStreamClient(uIndex, pClientUuid?.getPointer(this)) }

fun DwmGetTransportAttributes(pfIsRemoting: CPointer<*>?, pfIsConnected: CPointer<*>?, pDwGeneration: CPointer<*>?): Int = proc(procs, 25, "dwmapi.dll", "DwmGetTransportAttributes").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pfIsRemoting), address(pfIsConnected), address(pDwGeneration))

fun DwmGetTransportAttributes(pfIsRemoting: CValuesRef<*>?, pfIsConnected: CValuesRef<*>?, pDwGeneration: CValuesRef<*>?): Int = memScoped { DwmGetTransportAttributes(pfIsRemoting?.getPointer(this), pfIsConnected?.getPointer(this), pDwGeneration?.getPointer(this)) }

fun DwmTransitionOwnedWindow(hwnd: CPointer<*>?, target: Int): Int = proc(procs, 26, "dwmapi.dll", "DwmTransitionOwnedWindow").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hwnd), target)

fun DwmTransitionOwnedWindow(hwnd: CValuesRef<*>?, target: Int): Int = memScoped { DwmTransitionOwnedWindow(hwnd?.getPointer(this), target) }

fun DwmRenderGesture(gt: Int, cContacts: UInt, pdwPointerID: CPointer<*>?, pPoints: CPointer<*>?): Int = proc(procs, 27, "dwmapi.dll", "DwmRenderGesture").toCPointer<CFunction<(Int, Int, Long, Long) -> Int>>()!!(gt, cContacts.toInt(), address(pdwPointerID), address(pPoints))

fun DwmRenderGesture(gt: Int, cContacts: UInt, pdwPointerID: CValuesRef<*>?, pPoints: CValuesRef<*>?): Int = memScoped { DwmRenderGesture(gt, cContacts, pdwPointerID?.getPointer(this), pPoints?.getPointer(this)) }

fun DwmTetherContact(dwPointerID: UInt, fEnable: Int, ptTether: CValue<platform.windows.POINT>): Int = memScoped { proc(procs, 28, "dwmapi.dll", "DwmTetherContact").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dwPointerID.toInt(), fEnable, byValue(ptTether.getPointer(this), sizeOf<platform.windows.POINT>())) }

fun DwmShowContact(dwPointerID: UInt, eShowContact: UInt): Int = proc(procs, 29, "dwmapi.dll", "DwmShowContact").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dwPointerID.toInt(), eShowContact.toInt())

fun DwmGetUnmetTabRequirements(appWindow: CPointer<*>?, value0: CPointer<*>?): Int = proc(procs, 30, "dwmapi.dll", "DwmGetUnmetTabRequirements").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(appWindow), address(value0))

fun DwmGetUnmetTabRequirements(appWindow: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { DwmGetUnmetTabRequirements(appWindow?.getPointer(this), value0?.getPointer(this)) }

typealias DWMFLIP3DWINDOWPOLICY = Int

const val DWMFLIP3D_DEFAULT: Int = 0

const val DWMFLIP3D_EXCLUDEBELOW: Int = 1

const val DWMFLIP3D_EXCLUDEABOVE: Int = 2

const val DWMFLIP3D_LAST: Int = 3

typealias DWMNCRENDERINGPOLICY = Int

const val DWMNCRP_USEWINDOWSTYLE: Int = 0

const val DWMNCRP_DISABLED: Int = 1

const val DWMNCRP_ENABLED: Int = 2

const val DWMNCRP_LAST: Int = 3

typealias DWMTRANSITION_OWNEDWINDOW_TARGET = Int

const val DWMTRANSITION_OWNEDWINDOW_NULL: Int = -1

const val DWMTRANSITION_OWNEDWINDOW_REPOSITION: Int = 0

typealias DWMWINDOWATTRIBUTE = Int

const val DWMWA_NCRENDERING_ENABLED: Int = 1

const val DWMWA_NCRENDERING_POLICY: Int = 2

const val DWMWA_TRANSITIONS_FORCEDISABLED: Int = 3

const val DWMWA_ALLOW_NCPAINT: Int = 4

const val DWMWA_CAPTION_BUTTON_BOUNDS: Int = 5

const val DWMWA_NONCLIENT_RTL_LAYOUT: Int = 6

const val DWMWA_FORCE_ICONIC_REPRESENTATION: Int = 7

const val DWMWA_FLIP3D_POLICY: Int = 8

const val DWMWA_EXTENDED_FRAME_BOUNDS: Int = 9

const val DWMWA_HAS_ICONIC_BITMAP: Int = 10

const val DWMWA_DISALLOW_PEEK: Int = 11

const val DWMWA_EXCLUDED_FROM_PEEK: Int = 12

const val DWMWA_CLOAK: Int = 13

const val DWMWA_CLOAKED: Int = 14

const val DWMWA_FREEZE_REPRESENTATION: Int = 15

const val DWMWA_PASSIVE_UPDATE_MODE: Int = 16

const val DWMWA_USE_HOSTBACKDROPBRUSH: Int = 17

const val DWMWA_USE_IMMERSIVE_DARK_MODE: Int = 20

const val DWMWA_WINDOW_CORNER_PREFERENCE: Int = 33

const val DWMWA_BORDER_COLOR: Int = 34

const val DWMWA_CAPTION_COLOR: Int = 35

const val DWMWA_TEXT_COLOR: Int = 36

const val DWMWA_VISIBLE_FRAME_BORDER_THICKNESS: Int = 37

const val DWMWA_SYSTEMBACKDROP_TYPE: Int = 38

const val DWMWA_REDIRECTIONBITMAP_ALPHA: Int = 39

const val DWMWA_BORDER_MARGINS: Int = 40

const val DWMWA_LAST: Int = 41

class DWM_BLURBEHIND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fEnable: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var hRgnBlur: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var fTransitionOnMaximized: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class DWM_PRESENT_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fQueue: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var cRefreshStart: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var cBuffer: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var fUseSourceRate: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val rateSource: UNSIGNED_RATIO get() = memberAt(24L)
    var cRefreshesPerFrame: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var eSampling: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
}

typealias DWM_SHOWCONTACT = UInt

const val DWMSC_DOWN: UInt = 0x1u

const val DWMSC_UP: UInt = 0x2u

const val DWMSC_DRAG: UInt = 0x4u

const val DWMSC_HOLD: UInt = 0x8u

const val DWMSC_PENBARREL: UInt = 0x10u

const val DWMSC_NONE: UInt = 0x0u

const val DWMSC_ALL: UInt = 0xffffffffu

typealias DWM_SOURCE_FRAME_SAMPLING = Int

const val DWM_SOURCE_FRAME_SAMPLING_POINT: Int = 0

const val DWM_SOURCE_FRAME_SAMPLING_COVERAGE: Int = 1

const val DWM_SOURCE_FRAME_SAMPLING_LAST: Int = 2

typealias DWM_SYSTEMBACKDROP_TYPE = Int

const val DWMSBT_AUTO: Int = 0

const val DWMSBT_NONE: Int = 1

const val DWMSBT_MAINWINDOW: Int = 2

const val DWMSBT_TRANSIENTWINDOW: Int = 3

const val DWMSBT_TABBEDWINDOW: Int = 4

typealias DWM_TAB_WINDOW_REQUIREMENTS = Int

const val DWMTWR_NONE: Int = 0

const val DWMTWR_IMPLEMENTED_BY_SYSTEM: Int = 1

const val DWMTWR_WINDOW_RELATIONSHIP: Int = 2

const val DWMTWR_WINDOW_STYLES: Int = 4

const val DWMTWR_WINDOW_REGION: Int = 8

const val DWMTWR_WINDOW_DWM_ATTRIBUTES: Int = 16

const val DWMTWR_WINDOW_MARGINS: Int = 32

const val DWMTWR_TABBING_ENABLED: Int = 64

const val DWMTWR_USER_POLICY: Int = 128

const val DWMTWR_GROUP_POLICY: Int = 256

const val DWMTWR_APP_COMPAT: Int = 512

class DWM_THUMBNAIL_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(45, 1)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val rcDestination: platform.windows.RECT get() = memberAt(4L)
    val rcSource: platform.windows.RECT get() = memberAt(20L)
    var opacity: UByte
        get() = memberAt<UByteVar>(36L).value
        set(value) {
            memberAt<UByteVar>(36L).value = value
        }
    var fVisible: Int
        get() = memberAt<IntVar>(37L).value
        set(value) {
            memberAt<IntVar>(37L).value = value
        }
    var fSourceClientAreaOnly: Int
        get() = memberAt<IntVar>(41L).value
        set(value) {
            memberAt<IntVar>(41L).value = value
        }
}

class DWM_TIMING_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(292, 1)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val rateRefresh: UNSIGNED_RATIO get() = memberAt(4L)
    var qpcRefreshPeriod: ULong
        get() = memberAt<ULongVar>(12L).value
        set(value) {
            memberAt<ULongVar>(12L).value = value
        }
    val rateCompose: UNSIGNED_RATIO get() = memberAt(20L)
    var qpcVBlank: ULong
        get() = memberAt<ULongVar>(28L).value
        set(value) {
            memberAt<ULongVar>(28L).value = value
        }
    var cRefresh: ULong
        get() = memberAt<ULongVar>(36L).value
        set(value) {
            memberAt<ULongVar>(36L).value = value
        }
    var cDXRefresh: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var qpcCompose: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var cFrame: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var cDXPresent: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var cRefreshFrame: ULong
        get() = memberAt<ULongVar>(68L).value
        set(value) {
            memberAt<ULongVar>(68L).value = value
        }
    var cFrameSubmitted: ULong
        get() = memberAt<ULongVar>(76L).value
        set(value) {
            memberAt<ULongVar>(76L).value = value
        }
    var cDXPresentSubmitted: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var cFrameConfirmed: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
    var cDXPresentConfirmed: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var cRefreshConfirmed: ULong
        get() = memberAt<ULongVar>(100L).value
        set(value) {
            memberAt<ULongVar>(100L).value = value
        }
    var cDXRefreshConfirmed: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var cFramesLate: ULong
        get() = memberAt<ULongVar>(112L).value
        set(value) {
            memberAt<ULongVar>(112L).value = value
        }
    var cFramesOutstanding: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var cFrameDisplayed: ULong
        get() = memberAt<ULongVar>(124L).value
        set(value) {
            memberAt<ULongVar>(124L).value = value
        }
    var qpcFrameDisplayed: ULong
        get() = memberAt<ULongVar>(132L).value
        set(value) {
            memberAt<ULongVar>(132L).value = value
        }
    var cRefreshFrameDisplayed: ULong
        get() = memberAt<ULongVar>(140L).value
        set(value) {
            memberAt<ULongVar>(140L).value = value
        }
    var cFrameComplete: ULong
        get() = memberAt<ULongVar>(148L).value
        set(value) {
            memberAt<ULongVar>(148L).value = value
        }
    var qpcFrameComplete: ULong
        get() = memberAt<ULongVar>(156L).value
        set(value) {
            memberAt<ULongVar>(156L).value = value
        }
    var cFramePending: ULong
        get() = memberAt<ULongVar>(164L).value
        set(value) {
            memberAt<ULongVar>(164L).value = value
        }
    var qpcFramePending: ULong
        get() = memberAt<ULongVar>(172L).value
        set(value) {
            memberAt<ULongVar>(172L).value = value
        }
    var cFramesDisplayed: ULong
        get() = memberAt<ULongVar>(180L).value
        set(value) {
            memberAt<ULongVar>(180L).value = value
        }
    var cFramesComplete: ULong
        get() = memberAt<ULongVar>(188L).value
        set(value) {
            memberAt<ULongVar>(188L).value = value
        }
    var cFramesPending: ULong
        get() = memberAt<ULongVar>(196L).value
        set(value) {
            memberAt<ULongVar>(196L).value = value
        }
    var cFramesAvailable: ULong
        get() = memberAt<ULongVar>(204L).value
        set(value) {
            memberAt<ULongVar>(204L).value = value
        }
    var cFramesDropped: ULong
        get() = memberAt<ULongVar>(212L).value
        set(value) {
            memberAt<ULongVar>(212L).value = value
        }
    var cFramesMissed: ULong
        get() = memberAt<ULongVar>(220L).value
        set(value) {
            memberAt<ULongVar>(220L).value = value
        }
    var cRefreshNextDisplayed: ULong
        get() = memberAt<ULongVar>(228L).value
        set(value) {
            memberAt<ULongVar>(228L).value = value
        }
    var cRefreshNextPresented: ULong
        get() = memberAt<ULongVar>(236L).value
        set(value) {
            memberAt<ULongVar>(236L).value = value
        }
    var cRefreshesDisplayed: ULong
        get() = memberAt<ULongVar>(244L).value
        set(value) {
            memberAt<ULongVar>(244L).value = value
        }
    var cRefreshesPresented: ULong
        get() = memberAt<ULongVar>(252L).value
        set(value) {
            memberAt<ULongVar>(252L).value = value
        }
    var cRefreshStarted: ULong
        get() = memberAt<ULongVar>(260L).value
        set(value) {
            memberAt<ULongVar>(260L).value = value
        }
    var cPixelsReceived: ULong
        get() = memberAt<ULongVar>(268L).value
        set(value) {
            memberAt<ULongVar>(268L).value = value
        }
    var cPixelsDrawn: ULong
        get() = memberAt<ULongVar>(276L).value
        set(value) {
            memberAt<ULongVar>(276L).value = value
        }
    var cBuffersEmpty: ULong
        get() = memberAt<ULongVar>(284L).value
        set(value) {
            memberAt<ULongVar>(284L).value = value
        }
}

typealias DWM_WINDOW_CORNER_PREFERENCE = Int

const val DWMWCP_DEFAULT: Int = 0

const val DWMWCP_DONOTROUND: Int = 1

const val DWMWCP_ROUND: Int = 2

const val DWMWCP_ROUNDSMALL: Int = 3

typealias GESTURE_TYPE = Int

const val GT_PEN_TAP: Int = 0

const val GT_PEN_DOUBLETAP: Int = 1

const val GT_PEN_RIGHTTAP: Int = 2

const val GT_PEN_PRESSANDHOLD: Int = 3

const val GT_PEN_PRESSANDHOLDABORT: Int = 4

const val GT_TOUCH_TAP: Int = 5

const val GT_TOUCH_DOUBLETAP: Int = 6

const val GT_TOUCH_RIGHTTAP: Int = 7

const val GT_TOUCH_PRESSANDHOLD: Int = 8

const val GT_TOUCH_PRESSANDHOLDABORT: Int = 9

const val GT_TOUCH_PRESSANDTAP: Int = 10

class MilMatrix3x2D(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 1)

    var S_11: Double
        get() = memberAt<DoubleVar>(0L).value
        set(value) {
            memberAt<DoubleVar>(0L).value = value
        }
    var S_12: Double
        get() = memberAt<DoubleVar>(8L).value
        set(value) {
            memberAt<DoubleVar>(8L).value = value
        }
    var S_21: Double
        get() = memberAt<DoubleVar>(16L).value
        set(value) {
            memberAt<DoubleVar>(16L).value = value
        }
    var S_22: Double
        get() = memberAt<DoubleVar>(24L).value
        set(value) {
            memberAt<DoubleVar>(24L).value = value
        }
    var DX: Double
        get() = memberAt<DoubleVar>(32L).value
        set(value) {
            memberAt<DoubleVar>(32L).value = value
        }
    var DY: Double
        get() = memberAt<DoubleVar>(40L).value
        set(value) {
            memberAt<DoubleVar>(40L).value = value
        }
}

class UNSIGNED_RATIO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var uiNumerator: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uiDenominator: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

