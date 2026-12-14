@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.controls.dialogs

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(21)

const val OFN_SHAREFALLTHROUGH: UInt = 0x2u

const val OFN_SHARENOWARN: UInt = 0x1u

const val OFN_SHAREWARN: UInt = 0x0u

const val CDN_INITDONE: UInt = 0xfffffda7u

const val CDN_SELCHANGE: UInt = 0xfffffda6u

const val CDN_FOLDERCHANGE: UInt = 0xfffffda5u

const val CDN_SHAREVIOLATION: UInt = 0xfffffda4u

const val CDN_HELP: UInt = 0xfffffda3u

const val CDN_FILEOK: UInt = 0xfffffda2u

const val CDN_TYPECHANGE: UInt = 0xfffffda1u

const val CDN_INCLUDEITEM: UInt = 0xfffffda0u

const val CDM_FIRST: UInt = 0x464u

const val CDM_LAST: UInt = 0x4c8u

const val CDM_GETSPEC: UInt = 0x464u

const val CDM_GETFILEPATH: UInt = 0x465u

const val CDM_GETFOLDERPATH: UInt = 0x466u

const val CDM_GETFOLDERIDLIST: UInt = 0x467u

const val CDM_SETCONTROLTEXT: UInt = 0x468u

const val CDM_HIDECONTROL: UInt = 0x469u

const val CDM_SETDEFEXT: UInt = 0x46au

const val FRM_FIRST: UInt = 0x464u

const val FRM_LAST: UInt = 0x4c8u

const val FRM_SETOPERATIONRESULT: UInt = 0x464u

const val FRM_SETOPERATIONRESULTTEXT: UInt = 0x465u

const val PS_OPENTYPE_FONTTYPE: UInt = 0x10000u

const val TT_OPENTYPE_FONTTYPE: UInt = 0x20000u

const val TYPE1_FONTTYPE: UInt = 0x40000u

const val SYMBOL_FONTTYPE: UInt = 0x80000u

const val WM_CHOOSEFONT_GETLOGFONT: UInt = 0x401u

const val WM_CHOOSEFONT_SETLOGFONT: UInt = 0x465u

const val WM_CHOOSEFONT_SETFLAGS: UInt = 0x466u

const val LBSELCHSTRINGA: String = "commdlg_LBSelChangedNotify"

const val SHAREVISTRINGA: String = "commdlg_ShareViolation"

const val FILEOKSTRINGA: String = "commdlg_FileNameOK"

const val COLOROKSTRINGA: String = "commdlg_ColorOK"

const val SETRGBSTRINGA: String = "commdlg_SetRGBColor"

const val HELPMSGSTRINGA: String = "commdlg_help"

const val FINDMSGSTRINGA: String = "commdlg_FindReplace"

const val LBSELCHSTRINGW: String = "commdlg_LBSelChangedNotify"

const val SHAREVISTRINGW: String = "commdlg_ShareViolation"

const val FILEOKSTRINGW: String = "commdlg_FileNameOK"

const val COLOROKSTRINGW: String = "commdlg_ColorOK"

const val SETRGBSTRINGW: String = "commdlg_SetRGBColor"

const val HELPMSGSTRINGW: String = "commdlg_help"

const val FINDMSGSTRINGW: String = "commdlg_FindReplace"

const val LBSELCHSTRING: String = "commdlg_LBSelChangedNotify"

const val SHAREVISTRING: String = "commdlg_ShareViolation"

const val FILEOKSTRING: String = "commdlg_FileNameOK"

const val COLOROKSTRING: String = "commdlg_ColorOK"

const val SETRGBSTRING: String = "commdlg_SetRGBColor"

const val HELPMSGSTRING: String = "commdlg_help"

const val FINDMSGSTRING: String = "commdlg_FindReplace"

const val CD_LBSELNOITEMS: Int = -1

const val CD_LBSELCHANGE: UInt = 0x0u

const val CD_LBSELSUB: UInt = 0x1u

const val CD_LBSELADD: UInt = 0x2u

const val START_PAGE_GENERAL: UInt = 0xffffffffu

const val PD_RESULT_CANCEL: UInt = 0x0u

const val PD_RESULT_PRINT: UInt = 0x1u

const val PD_RESULT_APPLY: UInt = 0x2u

const val DN_DEFAULTPRN: UInt = 0x1u

const val WM_PSD_FULLPAGERECT: UInt = 0x401u

const val WM_PSD_MINMARGINRECT: UInt = 0x402u

const val WM_PSD_MARGINRECT: UInt = 0x403u

const val WM_PSD_GREEKTEXTRECT: UInt = 0x404u

const val WM_PSD_ENVSTAMPRECT: UInt = 0x405u

const val WM_PSD_YAFULLPAGERECT: UInt = 0x406u

const val DLG_COLOR: UInt = 0xau

const val COLOR_HUESCROLL: UInt = 0x2bcu

const val COLOR_SATSCROLL: UInt = 0x2bdu

const val COLOR_LUMSCROLL: UInt = 0x2beu

const val COLOR_HUE: UInt = 0x2bfu

const val COLOR_SAT: UInt = 0x2c0u

const val COLOR_LUM: UInt = 0x2c1u

const val COLOR_RED: UInt = 0x2c2u

const val COLOR_GREEN: UInt = 0x2c3u

const val COLOR_BLUE: UInt = 0x2c4u

const val COLOR_CURRENT: UInt = 0x2c5u

const val COLOR_RAINBOW: UInt = 0x2c6u

const val COLOR_SAVE: UInt = 0x2c7u

const val COLOR_ADD: UInt = 0x2c8u

const val COLOR_SOLID: UInt = 0x2c9u

const val COLOR_TUNE: UInt = 0x2cau

const val COLOR_SCHEMES: UInt = 0x2cbu

const val COLOR_ELEMENT: UInt = 0x2ccu

const val COLOR_SAMPLES: UInt = 0x2cdu

const val COLOR_PALETTE: UInt = 0x2ceu

const val COLOR_MIX: UInt = 0x2cfu

const val COLOR_BOX1: UInt = 0x2d0u

const val COLOR_CUSTOM1: UInt = 0x2d1u

const val COLOR_HUEACCEL: UInt = 0x2d3u

const val COLOR_SATACCEL: UInt = 0x2d4u

const val COLOR_LUMACCEL: UInt = 0x2d5u

const val COLOR_REDACCEL: UInt = 0x2d6u

const val COLOR_GREENACCEL: UInt = 0x2d7u

const val COLOR_BLUEACCEL: UInt = 0x2d8u

const val COLOR_SOLID_LEFT: UInt = 0x2dau

const val COLOR_SOLID_RIGHT: UInt = 0x2dbu

const val NUM_BASIC_COLORS: UInt = 0x30u

const val NUM_CUSTOM_COLORS: UInt = 0x10u

fun GetOpenFileNameA(param0: CPointer<*>?): Int = proc(procs, 0, "COMDLG32.dll", "GetOpenFileNameA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun GetOpenFileNameA(param0: CValuesRef<*>?): Int = memScoped { GetOpenFileNameA(param0?.getPointer(this)) }

fun GetOpenFileNameW(param0: CPointer<*>?): Int = proc(procs, 1, "COMDLG32.dll", "GetOpenFileNameW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun GetOpenFileNameW(param0: CValuesRef<*>?): Int = memScoped { GetOpenFileNameW(param0?.getPointer(this)) }

fun GetSaveFileNameA(param0: CPointer<*>?): Int = proc(procs, 2, "COMDLG32.dll", "GetSaveFileNameA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun GetSaveFileNameA(param0: CValuesRef<*>?): Int = memScoped { GetSaveFileNameA(param0?.getPointer(this)) }

fun GetSaveFileNameW(param0: CPointer<*>?): Int = proc(procs, 3, "COMDLG32.dll", "GetSaveFileNameW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun GetSaveFileNameW(param0: CValuesRef<*>?): Int = memScoped { GetSaveFileNameW(param0?.getPointer(this)) }

fun GetFileTitleA(param0: CPointer<*>?, Buf: CPointer<*>?, cchSize: UShort): Short = proc(procs, 4, "COMDLG32.dll", "GetFileTitleA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(param0), address(Buf), cchSize.toInt()).toShort()

fun GetFileTitleA(param0: CValuesRef<*>?, Buf: CValuesRef<*>?, cchSize: UShort): Short = memScoped { GetFileTitleA(param0?.getPointer(this), Buf?.getPointer(this), cchSize) }

fun GetFileTitleW(param0: CPointer<*>?, Buf: CPointer<*>?, cchSize: UShort): Short = proc(procs, 5, "COMDLG32.dll", "GetFileTitleW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(param0), address(Buf), cchSize.toInt()).toShort()

fun GetFileTitleW(param0: CValuesRef<*>?, Buf: CValuesRef<*>?, cchSize: UShort): Short = memScoped { GetFileTitleW(param0?.getPointer(this), Buf?.getPointer(this), cchSize) }

fun ChooseColorA(param0: CPointer<*>?): Int = proc(procs, 6, "COMDLG32.dll", "ChooseColorA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun ChooseColorA(param0: CValuesRef<*>?): Int = memScoped { ChooseColorA(param0?.getPointer(this)) }

fun ChooseColorW(param0: CPointer<*>?): Int = proc(procs, 7, "COMDLG32.dll", "ChooseColorW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun ChooseColorW(param0: CValuesRef<*>?): Int = memScoped { ChooseColorW(param0?.getPointer(this)) }

fun FindTextA(param0: CPointer<*>?): COpaquePointer? = proc(procs, 8, "COMDLG32.dll", "FindTextA").toCPointer<CFunction<(Long) -> Long>>()!!(address(param0)).toCPointer<COpaque>()

fun FindTextA(param0: CValuesRef<*>?): COpaquePointer? = memScoped { FindTextA(param0?.getPointer(this)) }

fun FindTextW(param0: CPointer<*>?): COpaquePointer? = proc(procs, 9, "COMDLG32.dll", "FindTextW").toCPointer<CFunction<(Long) -> Long>>()!!(address(param0)).toCPointer<COpaque>()

fun FindTextW(param0: CValuesRef<*>?): COpaquePointer? = memScoped { FindTextW(param0?.getPointer(this)) }

fun ReplaceTextA(param0: CPointer<*>?): COpaquePointer? = proc(procs, 10, "COMDLG32.dll", "ReplaceTextA").toCPointer<CFunction<(Long) -> Long>>()!!(address(param0)).toCPointer<COpaque>()

fun ReplaceTextA(param0: CValuesRef<*>?): COpaquePointer? = memScoped { ReplaceTextA(param0?.getPointer(this)) }

fun ReplaceTextW(param0: CPointer<*>?): COpaquePointer? = proc(procs, 11, "COMDLG32.dll", "ReplaceTextW").toCPointer<CFunction<(Long) -> Long>>()!!(address(param0)).toCPointer<COpaque>()

fun ReplaceTextW(param0: CValuesRef<*>?): COpaquePointer? = memScoped { ReplaceTextW(param0?.getPointer(this)) }

fun ChooseFontA(param0: CPointer<*>?): Int = proc(procs, 12, "COMDLG32.dll", "ChooseFontA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun ChooseFontA(param0: CValuesRef<*>?): Int = memScoped { ChooseFontA(param0?.getPointer(this)) }

fun ChooseFontW(param0: CPointer<*>?): Int = proc(procs, 13, "COMDLG32.dll", "ChooseFontW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun ChooseFontW(param0: CValuesRef<*>?): Int = memScoped { ChooseFontW(param0?.getPointer(this)) }

fun PrintDlgA(pPD: CPointer<*>?): Int = proc(procs, 14, "COMDLG32.dll", "PrintDlgA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pPD))

fun PrintDlgA(pPD: CValuesRef<*>?): Int = memScoped { PrintDlgA(pPD?.getPointer(this)) }

fun PrintDlgW(pPD: CPointer<*>?): Int = proc(procs, 15, "COMDLG32.dll", "PrintDlgW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pPD))

fun PrintDlgW(pPD: CValuesRef<*>?): Int = memScoped { PrintDlgW(pPD?.getPointer(this)) }

fun PrintDlgExA(pPD: CPointer<*>?): Int = proc(procs, 16, "COMDLG32.dll", "PrintDlgExA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pPD))

fun PrintDlgExA(pPD: CValuesRef<*>?): Int = memScoped { PrintDlgExA(pPD?.getPointer(this)) }

fun PrintDlgExW(pPD: CPointer<*>?): Int = proc(procs, 17, "COMDLG32.dll", "PrintDlgExW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pPD))

fun PrintDlgExW(pPD: CValuesRef<*>?): Int = memScoped { PrintDlgExW(pPD?.getPointer(this)) }

fun CommDlgExtendedError(): UInt = proc(procs, 18, "COMDLG32.dll", "CommDlgExtendedError").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun PageSetupDlgA(param0: CPointer<*>?): Int = proc(procs, 19, "COMDLG32.dll", "PageSetupDlgA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun PageSetupDlgA(param0: CValuesRef<*>?): Int = memScoped { PageSetupDlgA(param0?.getPointer(this)) }

fun PageSetupDlgW(param0: CPointer<*>?): Int = proc(procs, 20, "COMDLG32.dll", "PageSetupDlgW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun PageSetupDlgW(param0: CValuesRef<*>?): Int = memScoped { PageSetupDlgW(param0?.getPointer(this)) }

class CHOOSECOLORA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var lStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var rgbResult: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpCustColors: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class CHOOSECOLORW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var lStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var rgbResult: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpCustColors: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

typealias CHOOSECOLOR_FLAGS = UInt

const val CC_RGBINIT: UInt = 0x1u

const val CC_FULLOPEN: UInt = 0x2u

const val CC_PREVENTFULLOPEN: UInt = 0x4u

const val CC_SHOWHELP: UInt = 0x8u

const val CC_ENABLEHOOK: UInt = 0x10u

const val CC_ENABLETEMPLATE: UInt = 0x20u

const val CC_ENABLETEMPLATEHANDLE: UInt = 0x40u

const val CC_SOLIDCOLOR: UInt = 0x80u

const val CC_ANYCOLOR: UInt = 0x100u

class CHOOSEFONTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var lStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hDC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpLogFont: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var iPointSize: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var rgbColors: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var lpszStyle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var nFontType: UShort
        get() = memberAt<UShortVar>(88L).value
        set(value) {
            memberAt<UShortVar>(88L).value = value
        }
    var ___MISSING_ALIGNMENT__: UShort
        get() = memberAt<UShortVar>(90L).value
        set(value) {
            memberAt<UShortVar>(90L).value = value
        }
    var nSizeMin: Int
        get() = memberAt<IntVar>(92L).value
        set(value) {
            memberAt<IntVar>(92L).value = value
        }
    var nSizeMax: Int
        get() = memberAt<IntVar>(96L).value
        set(value) {
            memberAt<IntVar>(96L).value = value
        }
}

class CHOOSEFONTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var lStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hDC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpLogFont: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var iPointSize: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var rgbColors: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var lpszStyle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var nFontType: UShort
        get() = memberAt<UShortVar>(88L).value
        set(value) {
            memberAt<UShortVar>(88L).value = value
        }
    var ___MISSING_ALIGNMENT__: UShort
        get() = memberAt<UShortVar>(90L).value
        set(value) {
            memberAt<UShortVar>(90L).value = value
        }
    var nSizeMin: Int
        get() = memberAt<IntVar>(92L).value
        set(value) {
            memberAt<IntVar>(92L).value = value
        }
    var nSizeMax: Int
        get() = memberAt<IntVar>(96L).value
        set(value) {
            memberAt<IntVar>(96L).value = value
        }
}

typealias CHOOSEFONT_FLAGS = UInt

const val CF_APPLY: UInt = 0x200u

const val CF_ANSIONLY: UInt = 0x400u

const val CF_BOTH: UInt = 0x3u

const val CF_EFFECTS: UInt = 0x100u

const val CF_ENABLEHOOK: UInt = 0x8u

const val CF_ENABLETEMPLATE: UInt = 0x10u

const val CF_ENABLETEMPLATEHANDLE: UInt = 0x20u

const val CF_FIXEDPITCHONLY: UInt = 0x4000u

const val CF_FORCEFONTEXIST: UInt = 0x10000u

const val CF_INACTIVEFONTS: UInt = 0x2000000u

const val CF_INITTOLOGFONTSTRUCT: UInt = 0x40u

const val CF_LIMITSIZE: UInt = 0x2000u

const val CF_NOOEMFONTS: UInt = 0x800u

const val CF_NOFACESEL: UInt = 0x80000u

const val CF_NOSCRIPTSEL: UInt = 0x800000u

const val CF_NOSIMULATIONS: UInt = 0x1000u

const val CF_NOSIZESEL: UInt = 0x200000u

const val CF_NOSTYLESEL: UInt = 0x100000u

const val CF_NOVECTORFONTS: UInt = 0x800u

const val CF_NOVERTFONTS: UInt = 0x1000000u

const val CF_PRINTERFONTS: UInt = 0x2u

const val CF_SCALABLEONLY: UInt = 0x20000u

const val CF_SCREENFONTS: UInt = 0x1u

const val CF_SCRIPTSONLY: UInt = 0x400u

const val CF_SELECTSCRIPT: UInt = 0x400000u

const val CF_SHOWHELP: UInt = 0x4u

const val CF_TTONLY: UInt = 0x40000u

const val CF_USESTYLE: UInt = 0x80u

const val CF_WYSIWYG: UInt = 0x8000u

typealias CHOOSEFONT_FONT_TYPE = UShort

const val BOLD_FONTTYPE: UShort = 256u

const val ITALIC_FONTTYPE: UShort = 512u

const val PRINTER_FONTTYPE: UShort = 16384u

const val REGULAR_FONTTYPE: UShort = 1024u

const val SCREEN_FONTTYPE: UShort = 8192u

const val SIMULATED_FONTTYPE: UShort = 32768u

typealias COMMON_DLG_ERRORS = UInt

const val CDERR_DIALOGFAILURE: UInt = 0xffffu

const val CDERR_GENERALCODES: UInt = 0x0u

const val CDERR_STRUCTSIZE: UInt = 0x1u

const val CDERR_INITIALIZATION: UInt = 0x2u

const val CDERR_NOTEMPLATE: UInt = 0x3u

const val CDERR_NOHINSTANCE: UInt = 0x4u

const val CDERR_LOADSTRFAILURE: UInt = 0x5u

const val CDERR_FINDRESFAILURE: UInt = 0x6u

const val CDERR_LOADRESFAILURE: UInt = 0x7u

const val CDERR_LOCKRESFAILURE: UInt = 0x8u

const val CDERR_MEMALLOCFAILURE: UInt = 0x9u

const val CDERR_MEMLOCKFAILURE: UInt = 0xau

const val CDERR_NOHOOK: UInt = 0xbu

const val CDERR_REGISTERMSGFAIL: UInt = 0xcu

const val PDERR_PRINTERCODES: UInt = 0x1000u

const val PDERR_SETUPFAILURE: UInt = 0x1001u

const val PDERR_PARSEFAILURE: UInt = 0x1002u

const val PDERR_RETDEFFAILURE: UInt = 0x1003u

const val PDERR_LOADDRVFAILURE: UInt = 0x1004u

const val PDERR_GETDEVMODEFAIL: UInt = 0x1005u

const val PDERR_INITFAILURE: UInt = 0x1006u

const val PDERR_NODEVICES: UInt = 0x1007u

const val PDERR_NODEFAULTPRN: UInt = 0x1008u

const val PDERR_DNDMMISMATCH: UInt = 0x1009u

const val PDERR_CREATEICFAILURE: UInt = 0x100au

const val PDERR_PRINTERNOTFOUND: UInt = 0x100bu

const val PDERR_DEFAULTDIFFERENT: UInt = 0x100cu

const val CFERR_CHOOSEFONTCODES: UInt = 0x2000u

const val CFERR_NOFONTS: UInt = 0x2001u

const val CFERR_MAXLESSTHANMIN: UInt = 0x2002u

const val FNERR_FILENAMECODES: UInt = 0x3000u

const val FNERR_SUBCLASSFAILURE: UInt = 0x3001u

const val FNERR_INVALIDFILENAME: UInt = 0x3002u

const val FNERR_BUFFERTOOSMALL: UInt = 0x3003u

const val FRERR_FINDREPLACECODES: UInt = 0x4000u

const val FRERR_BUFFERLENGTHZERO: UInt = 0x4001u

const val CCERR_CHOOSECOLORCODES: UInt = 0x5000u

class DEVNAMES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var wDriverOffset: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wDeviceOffset: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var wOutputOffset: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wDefault: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class FINDREPLACEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var lStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpstrFindWhat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpstrReplaceWith: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var wFindWhatLen: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var wReplaceWithLen: UShort
        get() = memberAt<UShortVar>(50L).value
        set(value) {
            memberAt<UShortVar>(50L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var lpTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class FINDREPLACEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var lStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpstrFindWhat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpstrReplaceWith: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var wFindWhatLen: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var wReplaceWithLen: UShort
        get() = memberAt<UShortVar>(50L).value
        set(value) {
            memberAt<UShortVar>(50L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var lpTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

typealias FINDREPLACE_FLAGS = UInt

const val FR_DOWN: UInt = 0x1u

const val FR_WHOLEWORD: UInt = 0x2u

const val FR_MATCHCASE: UInt = 0x4u

const val FR_FINDNEXT: UInt = 0x8u

const val FR_REPLACE: UInt = 0x10u

const val FR_REPLACEALL: UInt = 0x20u

const val FR_DIALOGTERM: UInt = 0x40u

const val FR_SHOWHELP: UInt = 0x80u

const val FR_ENABLEHOOK: UInt = 0x100u

const val FR_ENABLETEMPLATE: UInt = 0x200u

const val FR_NOUPDOWN: UInt = 0x400u

const val FR_NOMATCHCASE: UInt = 0x800u

const val FR_NOWHOLEWORD: UInt = 0x1000u

const val FR_ENABLETEMPLATEHANDLE: UInt = 0x2000u

const val FR_HIDEUPDOWN: UInt = 0x4000u

const val FR_HIDEMATCHCASE: UInt = 0x8000u

const val FR_HIDEWHOLEWORD: UInt = 0x10000u

const val FR_RAW: UInt = 0x20000u

const val FR_SHOWWRAPAROUND: UInt = 0x40000u

const val FR_NOWRAPAROUND: UInt = 0x80000u

const val FR_WRAPAROUND: UInt = 0x100000u

const val FR_MATCHDIAC: UInt = 0x20000000u

const val FR_MATCHKASHIDA: UInt = 0x40000000u

const val FR_MATCHALEFHAMZA: UInt = 0x80000000u

private fun abiIPrintDialogCallback_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPrintDialogCallback_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPrintDialogCallback_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: ULong, a3: Long, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toLong(), a3, address(a4))

open class IPrintDialogCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InitDone(): Int = checkHresult(abiIPrintDialogCallback_3(ptr))
    fun SelectionChange(): Int = checkHresult(abiIPrintDialogCallback_4(ptr))
    fun HandleMessage(hDlg: CPointer<*>?, uMsg: UInt, wParam: ULong, lParam: Long, pResult: CPointer<*>?): Int = checkHresult(abiIPrintDialogCallback_5(ptr, hDlg, uMsg, wParam, lParam, pResult))
    fun HandleMessage(hDlg: CValuesRef<*>?, uMsg: UInt, wParam: ULong, lParam: Long, pResult: CValuesRef<*>?): Int = memScoped { HandleMessage(hDlg?.getPointer(this), uMsg, wParam, lParam, pResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5852a2c3u, 0x6530u, 0x11d1u, 0xb6a30000f8757bf9uL)
    }
}

interface IPrintDialogCallbackImpl {
    fun InitDone(): Int
    fun SelectionChange(): Int
    fun HandleMessage(hDlg: COpaquePointer?, uMsg: UInt, wParam: ULong, lParam: Long, pResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5852a2c3u, 0x6530u, 0x11d1u, 0xb6a30000f8757bf9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5852a2c3u, 0x6530u, 0x11d1u, 0xb6a30000f8757bf9uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrintDialogCallbackImpl).InitDone() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrintDialogCallbackImpl).SelectionChange() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: Long, a4: COpaquePointer? -> implemented(self) { (it as IPrintDialogCallbackImpl).HandleMessage(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIPrintDialogServices_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintDialogServices_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintDialogServices_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPrintDialogServices(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrentDevMode(pDevMode: CPointer<*>?, pcbSize: CPointer<*>?): Int = checkHresult(abiIPrintDialogServices_3(ptr, pDevMode, pcbSize))
    fun GetCurrentDevMode(pDevMode: CValuesRef<*>?, pcbSize: CValuesRef<*>?): Int = memScoped { GetCurrentDevMode(pDevMode?.getPointer(this), pcbSize?.getPointer(this)) }
    fun GetCurrentPrinterName(pPrinterName: CPointer<*>?, pcchSize: CPointer<*>?): Int = checkHresult(abiIPrintDialogServices_4(ptr, pPrinterName, pcchSize))
    fun GetCurrentPrinterName(pPrinterName: CValuesRef<*>?, pcchSize: CValuesRef<*>?): Int = memScoped { GetCurrentPrinterName(pPrinterName?.getPointer(this), pcchSize?.getPointer(this)) }
    fun GetCurrentPortName(pPortName: CPointer<*>?, pcchSize: CPointer<*>?): Int = checkHresult(abiIPrintDialogServices_5(ptr, pPortName, pcchSize))
    fun GetCurrentPortName(pPortName: CValuesRef<*>?, pcchSize: CValuesRef<*>?): Int = memScoped { GetCurrentPortName(pPortName?.getPointer(this), pcchSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x509aaedau, 0x5639u, 0x11d1u, 0xb6a10000f8757bf9uL)
    }
}

interface IPrintDialogServicesImpl {
    fun GetCurrentDevMode(pDevMode: COpaquePointer?, pcbSize: COpaquePointer?): Int
    fun GetCurrentPrinterName(pPrinterName: COpaquePointer?, pcchSize: COpaquePointer?): Int
    fun GetCurrentPortName(pPortName: COpaquePointer?, pcchSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x509aaedau, 0x5639u, 0x11d1u, 0xb6a10000f8757bf9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x509aaedau, 0x5639u, 0x11d1u, 0xb6a10000f8757bf9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintDialogServicesImpl).GetCurrentDevMode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintDialogServicesImpl).GetCurrentPrinterName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintDialogServicesImpl).GetCurrentPortName(a0, a1) } },
            ))
        }
    }
}

class OFNOTIFYA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val hdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var lpOFN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class OFNOTIFYEXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val hdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var lpOFN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var psf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pidl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class OFNOTIFYEXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val hdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var lpOFN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var psf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pidl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class OFNOTIFYW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val hdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var lpOFN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class OPENFILENAMEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var lStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpstrFilter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpstrCustomFilter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var nMaxCustFilter: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var nFilterIndex: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var lpstrFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var nMaxFile: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var lpstrFileTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var nMaxFileTitle: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var lpstrInitialDir: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var lpstrTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var nFileOffset: UShort
        get() = memberAt<UShortVar>(100L).value
        set(value) {
            memberAt<UShortVar>(100L).value = value
        }
    var nFileExtension: UShort
        get() = memberAt<UShortVar>(102L).value
        set(value) {
            memberAt<UShortVar>(102L).value = value
        }
    var lpstrDefExt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var lpTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var pvReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var FlagsEx: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
}

class OPENFILENAMEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var lStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpstrFilter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpstrCustomFilter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var nMaxCustFilter: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var nFilterIndex: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var lpstrFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var nMaxFile: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var lpstrFileTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var nMaxFileTitle: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var lpstrInitialDir: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var lpstrTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var nFileOffset: UShort
        get() = memberAt<UShortVar>(100L).value
        set(value) {
            memberAt<UShortVar>(100L).value = value
        }
    var nFileExtension: UShort
        get() = memberAt<UShortVar>(102L).value
        set(value) {
            memberAt<UShortVar>(102L).value = value
        }
    var lpstrDefExt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var lpTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var pvReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var FlagsEx: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
}

class OPENFILENAME_NT4A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var lStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpstrFilter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpstrCustomFilter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var nMaxCustFilter: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var nFilterIndex: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var lpstrFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var nMaxFile: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var lpstrFileTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var nMaxFileTitle: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var lpstrInitialDir: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var lpstrTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var nFileOffset: UShort
        get() = memberAt<UShortVar>(100L).value
        set(value) {
            memberAt<UShortVar>(100L).value = value
        }
    var nFileExtension: UShort
        get() = memberAt<UShortVar>(102L).value
        set(value) {
            memberAt<UShortVar>(102L).value = value
        }
    var lpstrDefExt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var lpTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
}

class OPENFILENAME_NT4W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var lStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpstrFilter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpstrCustomFilter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var nMaxCustFilter: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var nFilterIndex: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var lpstrFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var nMaxFile: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var lpstrFileTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var nMaxFileTitle: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var lpstrInitialDir: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var lpstrTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var nFileOffset: UShort
        get() = memberAt<UShortVar>(100L).value
        set(value) {
            memberAt<UShortVar>(100L).value = value
        }
    var nFileExtension: UShort
        get() = memberAt<UShortVar>(102L).value
        set(value) {
            memberAt<UShortVar>(102L).value = value
        }
    var lpstrDefExt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var lpTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
}

typealias OPEN_FILENAME_FLAGS = UInt

const val OFN_READONLY: UInt = 0x1u

const val OFN_OVERWRITEPROMPT: UInt = 0x2u

const val OFN_HIDEREADONLY: UInt = 0x4u

const val OFN_NOCHANGEDIR: UInt = 0x8u

const val OFN_SHOWHELP: UInt = 0x10u

const val OFN_ENABLEHOOK: UInt = 0x20u

const val OFN_ENABLETEMPLATE: UInt = 0x40u

const val OFN_ENABLETEMPLATEHANDLE: UInt = 0x80u

const val OFN_NOVALIDATE: UInt = 0x100u

const val OFN_ALLOWMULTISELECT: UInt = 0x200u

const val OFN_EXTENSIONDIFFERENT: UInt = 0x400u

const val OFN_PATHMUSTEXIST: UInt = 0x800u

const val OFN_FILEMUSTEXIST: UInt = 0x1000u

const val OFN_CREATEPROMPT: UInt = 0x2000u

const val OFN_SHAREAWARE: UInt = 0x4000u

const val OFN_NOREADONLYRETURN: UInt = 0x8000u

const val OFN_NOTESTFILECREATE: UInt = 0x10000u

const val OFN_NONETWORKBUTTON: UInt = 0x20000u

const val OFN_NOLONGNAMES: UInt = 0x40000u

const val OFN_EXPLORER: UInt = 0x80000u

const val OFN_NODEREFERENCELINKS: UInt = 0x100000u

const val OFN_LONGNAMES: UInt = 0x200000u

const val OFN_ENABLEINCLUDENOTIFY: UInt = 0x400000u

const val OFN_ENABLESIZING: UInt = 0x800000u

const val OFN_DONTADDTORECENT: UInt = 0x2000000u

const val OFN_FORCESHOWHIDDEN: UInt = 0x10000000u

typealias OPEN_FILENAME_FLAGS_EX = UInt

const val OFN_EX_NONE: UInt = 0x0u

const val OFN_EX_NOPLACESBAR: UInt = 0x1u

class PAGESETUPDLGA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var lStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hDevNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val ptPaperSize: platform.windows.POINT get() = memberAt(36L)
    val rtMinMargin: platform.windows.RECT get() = memberAt(44L)
    val rtMargin: platform.windows.RECT get() = memberAt(60L)
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var lpfnPageSetupHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var lpfnPagePaintHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var lpPageSetupTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var hPageSetupTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
}

class PAGESETUPDLGW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var lStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hDevNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val ptPaperSize: platform.windows.POINT get() = memberAt(36L)
    val rtMinMargin: platform.windows.RECT get() = memberAt(44L)
    val rtMargin: platform.windows.RECT get() = memberAt(60L)
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var lpfnPageSetupHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var lpfnPagePaintHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var lpPageSetupTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var hPageSetupTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
}

typealias PAGESETUPDLG_FLAGS = UInt

const val PSD_DEFAULTMINMARGINS: UInt = 0x0u

const val PSD_DISABLEMARGINS: UInt = 0x10u

const val PSD_DISABLEORIENTATION: UInt = 0x100u

const val PSD_DISABLEPAGEPAINTING: UInt = 0x80000u

const val PSD_DISABLEPAPER: UInt = 0x200u

const val PSD_DISABLEPRINTER: UInt = 0x20u

const val PSD_ENABLEPAGEPAINTHOOK: UInt = 0x40000u

const val PSD_ENABLEPAGESETUPHOOK: UInt = 0x2000u

const val PSD_ENABLEPAGESETUPTEMPLATE: UInt = 0x8000u

const val PSD_ENABLEPAGESETUPTEMPLATEHANDLE: UInt = 0x20000u

const val PSD_INHUNDREDTHSOFMILLIMETERS: UInt = 0x8u

const val PSD_INTHOUSANDTHSOFINCHES: UInt = 0x4u

const val PSD_INWININIINTLMEASURE: UInt = 0x0u

const val PSD_MARGINS: UInt = 0x2u

const val PSD_MINMARGINS: UInt = 0x1u

const val PSD_NONETWORKBUTTON: UInt = 0x200000u

const val PSD_NOWARNING: UInt = 0x80u

const val PSD_RETURNDEFAULT: UInt = 0x400u

const val PSD_SHOWHELP: UInt = 0x800u

class PRINTDLGA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var lStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hDevNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hDC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var nFromPage: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var nToPage: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    var nMinPage: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var nMaxPage: UShort
        get() = memberAt<UShortVar>(50L).value
        set(value) {
            memberAt<UShortVar>(50L).value = value
        }
    var nCopies: UShort
        get() = memberAt<UShortVar>(52L).value
        set(value) {
            memberAt<UShortVar>(52L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var lpfnPrintHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var lpfnSetupHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var lpPrintTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var lpSetupTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var hPrintTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var hSetupTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
}

class PRINTDLGEXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var lStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hDevNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hDC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Flags2: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var ExclusionFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var nPageRanges: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var nMaxPageRanges: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var lpPageRanges: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var nMinPage: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var nMaxPage: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var nCopies: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var lpPrintTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var lpCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var nPropertyPages: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var lphPropertyPages: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var nStartPage: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var dwResultAction: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
}

class PRINTDLGEXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var lStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hDevNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hDC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Flags2: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var ExclusionFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var nPageRanges: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var nMaxPageRanges: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var lpPageRanges: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var nMinPage: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var nMaxPage: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var nCopies: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var lpPrintTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var lpCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var nPropertyPages: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var lphPropertyPages: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var nStartPage: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var dwResultAction: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
}

typealias PRINTDLGEX_FLAGS = UInt

const val PD_ALLPAGES: UInt = 0x0u

const val PD_COLLATE: UInt = 0x10u

const val PD_CURRENTPAGE: UInt = 0x400000u

const val PD_DISABLEPRINTTOFILE: UInt = 0x80000u

const val PD_ENABLEPRINTTEMPLATE: UInt = 0x4000u

const val PD_ENABLEPRINTTEMPLATEHANDLE: UInt = 0x10000u

const val PD_EXCLUSIONFLAGS: UInt = 0x1000000u

const val PD_HIDEPRINTTOFILE: UInt = 0x100000u

const val PD_NOCURRENTPAGE: UInt = 0x800000u

const val PD_NOPAGENUMS: UInt = 0x8u

const val PD_NOSELECTION: UInt = 0x4u

const val PD_NOWARNING: UInt = 0x80u

const val PD_PAGENUMS: UInt = 0x2u

const val PD_PRINTTOFILE: UInt = 0x20u

const val PD_RETURNDC: UInt = 0x100u

const val PD_RETURNDEFAULT: UInt = 0x400u

const val PD_RETURNIC: UInt = 0x200u

const val PD_SELECTION: UInt = 0x1u

const val PD_USEDEVMODECOPIES: UInt = 0x40000u

const val PD_USEDEVMODECOPIESANDCOLLATE: UInt = 0x40000u

const val PD_USELARGETEMPLATE: UInt = 0x10000000u

const val PD_ENABLEPRINTHOOK: UInt = 0x1000u

const val PD_ENABLESETUPHOOK: UInt = 0x2000u

const val PD_ENABLESETUPTEMPLATE: UInt = 0x8000u

const val PD_ENABLESETUPTEMPLATEHANDLE: UInt = 0x20000u

const val PD_NONETWORKBUTTON: UInt = 0x200000u

const val PD_PRINTSETUP: UInt = 0x40u

const val PD_SHOWHELP: UInt = 0x800u

class PRINTDLGW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var lStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hDevNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hDC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var nFromPage: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var nToPage: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    var nMinPage: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var nMaxPage: UShort
        get() = memberAt<UShortVar>(50L).value
        set(value) {
            memberAt<UShortVar>(50L).value = value
        }
    var nCopies: UShort
        get() = memberAt<UShortVar>(52L).value
        set(value) {
            memberAt<UShortVar>(52L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var lpfnPrintHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var lpfnSetupHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var lpPrintTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var lpSetupTemplateName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var hPrintTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var hSetupTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
}

class PRINTPAGERANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var nFromPage: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var nToPage: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

