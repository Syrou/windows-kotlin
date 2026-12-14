@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.gdi

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(396)

class ABC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var abcA: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var abcB: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var abcC: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class ABCFLOAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var abcfA: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var abcfB: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var abcfC: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

class ABORTPATH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val emr: EMR get() = memberAt(0L)
}

typealias ARC_DIRECTION = Int

const val AD_COUNTERCLOCKWISE: Int = 1

const val AD_CLOCKWISE: Int = 2

class AXESLISTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(392, 4)

    var axlReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var axlNumAxes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val axlAxisInfo: CPointer<AXISINFOA> get() = arrayMemberAt(8L)
}

class AXESLISTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(648, 4)

    var axlReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var axlNumAxes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val axlAxisInfo: CPointer<AXISINFOW> get() = arrayMemberAt(8L)
}

class AXISINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var axMinValue: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var axMaxValue: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val axAxisName: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class AXISINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var axMinValue: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var axMaxValue: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val axAxisName: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

const val GDI_ERROR: Int = -1

const val ERROR: Int = 0

const val MAXSTRETCHBLTMODE: UInt = 0x4u

const val POLYFILL_LAST: UInt = 0x2u

const val LAYOUT_BTT: UInt = 0x2u

const val LAYOUT_VBH: UInt = 0x4u

const val ASPECT_FILTERING: UInt = 0x1u

const val META_SETBKCOLOR: UInt = 0x201u

const val META_SETBKMODE: UInt = 0x102u

const val META_SETMAPMODE: UInt = 0x103u

const val META_SETROP2: UInt = 0x104u

const val META_SETRELABS: UInt = 0x105u

const val META_SETPOLYFILLMODE: UInt = 0x106u

const val META_SETSTRETCHBLTMODE: UInt = 0x107u

const val META_SETTEXTCHAREXTRA: UInt = 0x108u

const val META_SETTEXTCOLOR: UInt = 0x209u

const val META_SETTEXTJUSTIFICATION: UInt = 0x20au

const val META_SETWINDOWORG: UInt = 0x20bu

const val META_SETWINDOWEXT: UInt = 0x20cu

const val META_SETVIEWPORTORG: UInt = 0x20du

const val META_SETVIEWPORTEXT: UInt = 0x20eu

const val META_OFFSETWINDOWORG: UInt = 0x20fu

const val META_SCALEWINDOWEXT: UInt = 0x410u

const val META_OFFSETVIEWPORTORG: UInt = 0x211u

const val META_SCALEVIEWPORTEXT: UInt = 0x412u

const val META_LINETO: UInt = 0x213u

const val META_MOVETO: UInt = 0x214u

const val META_EXCLUDECLIPRECT: UInt = 0x415u

const val META_INTERSECTCLIPRECT: UInt = 0x416u

const val META_ARC: UInt = 0x817u

const val META_ELLIPSE: UInt = 0x418u

const val META_FLOODFILL: UInt = 0x419u

const val META_PIE: UInt = 0x81au

const val META_RECTANGLE: UInt = 0x41bu

const val META_ROUNDRECT: UInt = 0x61cu

const val META_PATBLT: UInt = 0x61du

const val META_SAVEDC: UInt = 0x1eu

const val META_SETPIXEL: UInt = 0x41fu

const val META_OFFSETCLIPRGN: UInt = 0x220u

const val META_TEXTOUT: UInt = 0x521u

const val META_BITBLT: UInt = 0x922u

const val META_STRETCHBLT: UInt = 0xb23u

const val META_POLYGON: UInt = 0x324u

const val META_POLYLINE: UInt = 0x325u

const val META_ESCAPE: UInt = 0x626u

const val META_RESTOREDC: UInt = 0x127u

const val META_FILLREGION: UInt = 0x228u

const val META_FRAMEREGION: UInt = 0x429u

const val META_INVERTREGION: UInt = 0x12au

const val META_PAINTREGION: UInt = 0x12bu

const val META_SELECTCLIPREGION: UInt = 0x12cu

const val META_SELECTOBJECT: UInt = 0x12du

const val META_SETTEXTALIGN: UInt = 0x12eu

const val META_CHORD: UInt = 0x830u

const val META_SETMAPPERFLAGS: UInt = 0x231u

const val META_EXTTEXTOUT: UInt = 0xa32u

const val META_SETDIBTODEV: UInt = 0xd33u

const val META_SELECTPALETTE: UInt = 0x234u

const val META_REALIZEPALETTE: UInt = 0x35u

const val META_ANIMATEPALETTE: UInt = 0x436u

const val META_SETPALENTRIES: UInt = 0x37u

const val META_POLYPOLYGON: UInt = 0x538u

const val META_RESIZEPALETTE: UInt = 0x139u

const val META_DIBBITBLT: UInt = 0x940u

const val META_DIBSTRETCHBLT: UInt = 0xb41u

const val META_DIBCREATEPATTERNBRUSH: UInt = 0x142u

const val META_STRETCHDIB: UInt = 0xf43u

const val META_EXTFLOODFILL: UInt = 0x548u

const val META_SETLAYOUT: UInt = 0x149u

const val META_DELETEOBJECT: UInt = 0x1f0u

const val META_CREATEPALETTE: UInt = 0xf7u

const val META_CREATEPATTERNBRUSH: UInt = 0x1f9u

const val META_CREATEPENINDIRECT: UInt = 0x2fau

const val META_CREATEFONTINDIRECT: UInt = 0x2fbu

const val META_CREATEBRUSHINDIRECT: UInt = 0x2fcu

const val META_CREATEREGION: UInt = 0x6ffu

const val NEWFRAME: UInt = 0x1u

const val ABORTDOC: UInt = 0x2u

const val NEXTBAND: UInt = 0x3u

const val SETCOLORTABLE: UInt = 0x4u

const val GETCOLORTABLE: UInt = 0x5u

const val FLUSHOUTPUT: UInt = 0x6u

const val DRAFTMODE: UInt = 0x7u

const val QUERYESCSUPPORT: UInt = 0x8u

const val SETABORTPROC: UInt = 0x9u

const val STARTDOC: UInt = 0xau

const val ENDDOC: UInt = 0xbu

const val GETPHYSPAGESIZE: UInt = 0xcu

const val GETPRINTINGOFFSET: UInt = 0xdu

const val GETSCALINGFACTOR: UInt = 0xeu

const val MFCOMMENT: UInt = 0xfu

const val GETPENWIDTH: UInt = 0x10u

const val SETCOPYCOUNT: UInt = 0x11u

const val SELECTPAPERSOURCE: UInt = 0x12u

const val DEVICEDATA: UInt = 0x13u

const val PASSTHROUGH: UInt = 0x13u

const val GETTECHNOLGY: UInt = 0x14u

const val GETTECHNOLOGY: UInt = 0x14u

const val SETLINECAP: UInt = 0x15u

const val SETLINEJOIN: UInt = 0x16u

const val SETMITERLIMIT: UInt = 0x17u

const val BANDINFO: UInt = 0x18u

const val DRAWPATTERNRECT: UInt = 0x19u

const val GETVECTORPENSIZE: UInt = 0x1au

const val GETVECTORBRUSHSIZE: UInt = 0x1bu

const val ENABLEDUPLEX: UInt = 0x1cu

const val GETSETPAPERBINS: UInt = 0x1du

const val GETSETPRINTORIENT: UInt = 0x1eu

const val ENUMPAPERBINS: UInt = 0x1fu

const val SETDIBSCALING: UInt = 0x20u

const val EPSPRINTING: UInt = 0x21u

const val ENUMPAPERMETRICS: UInt = 0x22u

const val GETSETPAPERMETRICS: UInt = 0x23u

const val POSTSCRIPT_DATA: UInt = 0x25u

const val POSTSCRIPT_IGNORE: UInt = 0x26u

const val MOUSETRAILS: UInt = 0x27u

const val GETDEVICEUNITS: UInt = 0x2au

const val GETEXTENDEDTEXTMETRICS: UInt = 0x100u

const val GETEXTENTTABLE: UInt = 0x101u

const val GETPAIRKERNTABLE: UInt = 0x102u

const val GETTRACKKERNTABLE: UInt = 0x103u

const val EXTTEXTOUT: UInt = 0x200u

const val GETFACENAME: UInt = 0x201u

const val DOWNLOADFACE: UInt = 0x202u

const val ENABLERELATIVEWIDTHS: UInt = 0x300u

const val ENABLEPAIRKERNING: UInt = 0x301u

const val SETKERNTRACK: UInt = 0x302u

const val SETALLJUSTVALUES: UInt = 0x303u

const val SETCHARSET: UInt = 0x304u

const val STRETCHBLT: UInt = 0x800u

const val METAFILE_DRIVER: UInt = 0x801u

const val GETSETSCREENPARAMS: UInt = 0xc00u

const val QUERYDIBSUPPORT: UInt = 0xc01u

const val BEGIN_PATH: UInt = 0x1000u

const val CLIP_TO_PATH: UInt = 0x1001u

const val END_PATH: UInt = 0x1002u

const val EXT_DEVICE_CAPS: UInt = 0x1003u

const val RESTORE_CTM: UInt = 0x1004u

const val SAVE_CTM: UInt = 0x1005u

const val SET_ARC_DIRECTION: UInt = 0x1006u

const val SET_BACKGROUND_COLOR: UInt = 0x1007u

const val SET_POLY_MODE: UInt = 0x1008u

const val SET_SCREEN_ANGLE: UInt = 0x1009u

const val SET_SPREAD: UInt = 0x100au

const val TRANSFORM_CTM: UInt = 0x100bu

const val SET_CLIP_BOX: UInt = 0x100cu

const val SET_BOUNDS: UInt = 0x100du

const val SET_MIRROR_MODE: UInt = 0x100eu

const val OPENCHANNEL: UInt = 0x100eu

const val DOWNLOADHEADER: UInt = 0x100fu

const val CLOSECHANNEL: UInt = 0x1010u

const val POSTSCRIPT_PASSTHROUGH: UInt = 0x1013u

const val ENCAPSULATED_POSTSCRIPT: UInt = 0x1014u

const val POSTSCRIPT_IDENTIFY: UInt = 0x1015u

const val POSTSCRIPT_INJECTION: UInt = 0x1016u

const val CHECKJPEGFORMAT: UInt = 0x1017u

const val CHECKPNGFORMAT: UInt = 0x1018u

const val GET_PS_FEATURESETTING: UInt = 0x1019u

const val GDIPLUS_TS_QUERYVER: UInt = 0x101au

const val GDIPLUS_TS_RECORD: UInt = 0x101bu

const val MILCORE_TS_QUERYVER_RESULT_FALSE: UInt = 0x0u

const val MILCORE_TS_QUERYVER_RESULT_TRUE: UInt = 0x7fffffffu

const val SPCLPASSTHROUGH2: UInt = 0x11d8u

const val PSIDENT_GDICENTRIC: UInt = 0x0u

const val PSIDENT_PSCENTRIC: UInt = 0x1u

const val PSINJECT_DLFONT: UInt = 0xddddddddu

const val FEATURESETTING_NUP: UInt = 0x0u

const val FEATURESETTING_OUTPUT: UInt = 0x1u

const val FEATURESETTING_PSLEVEL: UInt = 0x2u

const val FEATURESETTING_CUSTPAPER: UInt = 0x3u

const val FEATURESETTING_MIRROR: UInt = 0x4u

const val FEATURESETTING_NEGATIVE: UInt = 0x5u

const val FEATURESETTING_PROTOCOL: UInt = 0x6u

const val FEATURESETTING_PRIVATE_BEGIN: UInt = 0x1000u

const val FEATURESETTING_PRIVATE_END: UInt = 0x1fffu

const val PSPROTOCOL_ASCII: UInt = 0x0u

const val PSPROTOCOL_BCP: UInt = 0x1u

const val PSPROTOCOL_TBCP: UInt = 0x2u

const val PSPROTOCOL_BINARY: UInt = 0x3u

const val QDI_SETDIBITS: UInt = 0x1u

const val QDI_GETDIBITS: UInt = 0x2u

const val QDI_DIBTOSCREEN: UInt = 0x4u

const val QDI_STRETCHDIB: UInt = 0x8u

const val SP_NOTREPORTED: UInt = 0x4000u

const val SP_ERROR: Int = -1

const val SP_APPABORT: Int = -2

const val SP_USERABORT: Int = -3

const val SP_OUTOFDISK: Int = -4

const val SP_OUTOFMEMORY: Int = -5

const val PR_JOBSTATUS: UInt = 0x0u

const val LCS_GM_BUSINESS: Int = 1

const val LCS_GM_GRAPHICS: Int = 2

const val LCS_GM_IMAGES: Int = 4

const val LCS_GM_ABS_COLORIMETRIC: Int = 8

const val CM_OUT_OF_GAMUT: UInt = 0xffu

const val CM_IN_GAMUT: UInt = 0x0u

const val NTM_REGULAR: Int = 64

const val NTM_BOLD: Int = 32

const val NTM_ITALIC: Int = 1

const val NTM_NONNEGATIVE_AC: UInt = 0x10000u

const val NTM_PS_OPENTYPE: UInt = 0x20000u

const val NTM_TT_OPENTYPE: UInt = 0x40000u

const val NTM_MULTIPLEMASTER: UInt = 0x80000u

const val NTM_TYPE1: UInt = 0x100000u

const val NTM_DSIG: UInt = 0x200000u

const val LF_FACESIZE: UInt = 0x20u

const val LF_FULLFACESIZE: UInt = 0x40u

const val CLEARTYPE_NATURAL_QUALITY: UInt = 0x6u

const val MONO_FONT: UInt = 0x8u

const val FS_LATIN1: Int = 1

const val FS_LATIN2: Int = 2

const val FS_CYRILLIC: Int = 4

const val FS_GREEK: Int = 8

const val FS_TURKISH: Int = 16

const val FS_HEBREW: Int = 32

const val FS_ARABIC: Int = 64

const val FS_BALTIC: Int = 128

const val FS_VIETNAMESE: Int = 256

const val FS_THAI: Int = 65536

const val FS_JISJAPAN: Int = 131072

const val FS_CHINESESIMP: Int = 262144

const val FS_WANSUNG: Int = 524288

const val FS_CHINESETRAD: Int = 1048576

const val FS_JOHAB: Int = 2097152

const val FS_SYMBOL: Int = -2147483648

const val PANOSE_COUNT: UInt = 0xau

const val PAN_FAMILYTYPE_INDEX: UInt = 0x0u

const val PAN_SERIFSTYLE_INDEX: UInt = 0x1u

const val PAN_PROPORTION_INDEX: UInt = 0x3u

const val PAN_STROKEVARIATION_INDEX: UInt = 0x5u

const val PAN_ARMSTYLE_INDEX: UInt = 0x6u

const val PAN_LETTERFORM_INDEX: UInt = 0x7u

const val PAN_CULTURE_LATIN: UInt = 0x0u

const val PAN_ANY: UInt = 0x0u

const val PAN_NO_FIT: UInt = 0x1u

const val ELF_VENDOR_SIZE: UInt = 0x4u

const val ELF_VERSION: UInt = 0x0u

const val ELF_CULTURE_LATIN: UInt = 0x0u

const val RASTER_FONTTYPE: UInt = 0x1u

const val DEVICE_FONTTYPE: UInt = 0x2u

const val TRUETYPE_FONTTYPE: UInt = 0x4u

const val PC_RESERVED: UInt = 0x1u

const val PC_EXPLICIT: UInt = 0x2u

const val PC_NOCOLLAPSE: UInt = 0x4u

const val BKMODE_LAST: UInt = 0x2u

const val GM_LAST: UInt = 0x2u

const val PT_CLOSEFIGURE: UInt = 0x1u

const val PT_LINETO: UInt = 0x2u

const val PT_BEZIERTO: UInt = 0x4u

const val PT_MOVETO: UInt = 0x6u

const val ABSOLUTE: UInt = 0x1u

const val RELATIVE: UInt = 0x2u

const val STOCK_LAST: UInt = 0x13u

const val CLR_INVALID: UInt = 0xffffffffu

const val HS_API_MAX: UInt = 0xcu

const val DT_PLOTTER: UInt = 0x0u

const val DT_RASDISPLAY: UInt = 0x1u

const val DT_RASPRINTER: UInt = 0x2u

const val DT_RASCAMERA: UInt = 0x3u

const val DT_CHARSTREAM: UInt = 0x4u

const val DT_METAFILE: UInt = 0x5u

const val DT_DISPFILE: UInt = 0x6u

const val CC_NONE: UInt = 0x0u

const val CC_CIRCLES: UInt = 0x1u

const val CC_PIE: UInt = 0x2u

const val CC_CHORD: UInt = 0x4u

const val CC_ELLIPSES: UInt = 0x8u

const val CC_WIDE: UInt = 0x10u

const val CC_STYLED: UInt = 0x20u

const val CC_WIDESTYLED: UInt = 0x40u

const val CC_INTERIORS: UInt = 0x80u

const val CC_ROUNDRECT: UInt = 0x100u

const val LC_NONE: UInt = 0x0u

const val LC_POLYLINE: UInt = 0x2u

const val LC_MARKER: UInt = 0x4u

const val LC_POLYMARKER: UInt = 0x8u

const val LC_WIDE: UInt = 0x10u

const val LC_STYLED: UInt = 0x20u

const val LC_WIDESTYLED: UInt = 0x40u

const val LC_INTERIORS: UInt = 0x80u

const val PC_NONE: UInt = 0x0u

const val PC_POLYGON: UInt = 0x1u

const val PC_RECTANGLE: UInt = 0x2u

const val PC_WINDPOLYGON: UInt = 0x4u

const val PC_TRAPEZOID: UInt = 0x4u

const val PC_SCANLINE: UInt = 0x8u

const val PC_WIDE: UInt = 0x10u

const val PC_STYLED: UInt = 0x20u

const val PC_WIDESTYLED: UInt = 0x40u

const val PC_INTERIORS: UInt = 0x80u

const val PC_POLYPOLYGON: UInt = 0x100u

const val PC_PATHS: UInt = 0x200u

const val CP_NONE: UInt = 0x0u

const val CP_RECTANGLE: UInt = 0x1u

const val CP_REGION: UInt = 0x2u

const val TC_OP_CHARACTER: UInt = 0x1u

const val TC_OP_STROKE: UInt = 0x2u

const val TC_CP_STROKE: UInt = 0x4u

const val TC_CR_90: UInt = 0x8u

const val TC_CR_ANY: UInt = 0x10u

const val TC_SF_X_YINDEP: UInt = 0x20u

const val TC_SA_DOUBLE: UInt = 0x40u

const val TC_SA_INTEGER: UInt = 0x80u

const val TC_SA_CONTIN: UInt = 0x100u

const val TC_EA_DOUBLE: UInt = 0x200u

const val TC_IA_ABLE: UInt = 0x400u

const val TC_UA_ABLE: UInt = 0x800u

const val TC_SO_ABLE: UInt = 0x1000u

const val TC_RA_ABLE: UInt = 0x2000u

const val TC_VA_ABLE: UInt = 0x4000u

const val TC_RESERVED: UInt = 0x8000u

const val TC_SCROLLBLT: UInt = 0x10000u

const val RC_BITBLT: UInt = 0x1u

const val RC_BANDING: UInt = 0x2u

const val RC_SCALING: UInt = 0x4u

const val RC_BITMAP64: UInt = 0x8u

const val RC_GDI20_OUTPUT: UInt = 0x10u

const val RC_GDI20_STATE: UInt = 0x20u

const val RC_SAVEBITMAP: UInt = 0x40u

const val RC_DI_BITMAP: UInt = 0x80u

const val RC_PALETTE: UInt = 0x100u

const val RC_DIBTODEV: UInt = 0x200u

const val RC_BIGFONT: UInt = 0x400u

const val RC_STRETCHBLT: UInt = 0x800u

const val RC_FLOODFILL: UInt = 0x1000u

const val RC_STRETCHDIB: UInt = 0x2000u

const val RC_OP_DX_OUTPUT: UInt = 0x4000u

const val RC_DEVBITS: UInt = 0x8000u

const val SB_NONE: UInt = 0x0u

const val SB_CONST_ALPHA: UInt = 0x1u

const val SB_PIXEL_ALPHA: UInt = 0x2u

const val SB_PREMULT_ALPHA: UInt = 0x4u

const val SB_GRAD_RECT: UInt = 0x10u

const val SB_GRAD_TRI: UInt = 0x20u

const val CM_NONE: UInt = 0x0u

const val CM_DEVICE_ICM: UInt = 0x1u

const val CM_GAMMA_RAMP: UInt = 0x2u

const val CM_CMYK_COLOR: UInt = 0x4u

const val SYSPAL_ERROR: UInt = 0x0u

const val CBM_INIT: Int = 4

const val CCHFORMNAME: UInt = 0x20u

const val DMORIENT_PORTRAIT: UInt = 0x1u

const val DMORIENT_LANDSCAPE: UInt = 0x2u

const val DMPAPER_LETTER: UInt = 0x1u

const val DMPAPER_LETTERSMALL: UInt = 0x2u

const val DMPAPER_TABLOID: UInt = 0x3u

const val DMPAPER_LEDGER: UInt = 0x4u

const val DMPAPER_LEGAL: UInt = 0x5u

const val DMPAPER_STATEMENT: UInt = 0x6u

const val DMPAPER_EXECUTIVE: UInt = 0x7u

const val DMPAPER_A3: UInt = 0x8u

const val DMPAPER_A4: UInt = 0x9u

const val DMPAPER_A4SMALL: UInt = 0xau

const val DMPAPER_A5: UInt = 0xbu

const val DMPAPER_B4: UInt = 0xcu

const val DMPAPER_B5: UInt = 0xdu

const val DMPAPER_FOLIO: UInt = 0xeu

const val DMPAPER_QUARTO: UInt = 0xfu

const val DMPAPER_10X14: UInt = 0x10u

const val DMPAPER_11X17: UInt = 0x11u

const val DMPAPER_NOTE: UInt = 0x12u

const val DMPAPER_ENV_9: UInt = 0x13u

const val DMPAPER_ENV_10: UInt = 0x14u

const val DMPAPER_ENV_11: UInt = 0x15u

const val DMPAPER_ENV_12: UInt = 0x16u

const val DMPAPER_ENV_14: UInt = 0x17u

const val DMPAPER_CSHEET: UInt = 0x18u

const val DMPAPER_DSHEET: UInt = 0x19u

const val DMPAPER_ESHEET: UInt = 0x1au

const val DMPAPER_ENV_DL: UInt = 0x1bu

const val DMPAPER_ENV_C5: UInt = 0x1cu

const val DMPAPER_ENV_C3: UInt = 0x1du

const val DMPAPER_ENV_C4: UInt = 0x1eu

const val DMPAPER_ENV_C6: UInt = 0x1fu

const val DMPAPER_ENV_C65: UInt = 0x20u

const val DMPAPER_ENV_B4: UInt = 0x21u

const val DMPAPER_ENV_B5: UInt = 0x22u

const val DMPAPER_ENV_B6: UInt = 0x23u

const val DMPAPER_ENV_ITALY: UInt = 0x24u

const val DMPAPER_ENV_MONARCH: UInt = 0x25u

const val DMPAPER_ENV_PERSONAL: UInt = 0x26u

const val DMPAPER_FANFOLD_US: UInt = 0x27u

const val DMPAPER_FANFOLD_STD_GERMAN: UInt = 0x28u

const val DMPAPER_FANFOLD_LGL_GERMAN: UInt = 0x29u

const val DMPAPER_ISO_B4: UInt = 0x2au

const val DMPAPER_JAPANESE_POSTCARD: UInt = 0x2bu

const val DMPAPER_9X11: UInt = 0x2cu

const val DMPAPER_10X11: UInt = 0x2du

const val DMPAPER_15X11: UInt = 0x2eu

const val DMPAPER_ENV_INVITE: UInt = 0x2fu

const val DMPAPER_RESERVED_48: UInt = 0x30u

const val DMPAPER_RESERVED_49: UInt = 0x31u

const val DMPAPER_LETTER_EXTRA: UInt = 0x32u

const val DMPAPER_LEGAL_EXTRA: UInt = 0x33u

const val DMPAPER_TABLOID_EXTRA: UInt = 0x34u

const val DMPAPER_A4_EXTRA: UInt = 0x35u

const val DMPAPER_LETTER_TRANSVERSE: UInt = 0x36u

const val DMPAPER_A4_TRANSVERSE: UInt = 0x37u

const val DMPAPER_LETTER_EXTRA_TRANSVERSE: UInt = 0x38u

const val DMPAPER_A_PLUS: UInt = 0x39u

const val DMPAPER_B_PLUS: UInt = 0x3au

const val DMPAPER_LETTER_PLUS: UInt = 0x3bu

const val DMPAPER_A4_PLUS: UInt = 0x3cu

const val DMPAPER_A5_TRANSVERSE: UInt = 0x3du

const val DMPAPER_B5_TRANSVERSE: UInt = 0x3eu

const val DMPAPER_A3_EXTRA: UInt = 0x3fu

const val DMPAPER_A5_EXTRA: UInt = 0x40u

const val DMPAPER_B5_EXTRA: UInt = 0x41u

const val DMPAPER_A2: UInt = 0x42u

const val DMPAPER_A3_TRANSVERSE: UInt = 0x43u

const val DMPAPER_A3_EXTRA_TRANSVERSE: UInt = 0x44u

const val DMPAPER_DBL_JAPANESE_POSTCARD: UInt = 0x45u

const val DMPAPER_A6: UInt = 0x46u

const val DMPAPER_JENV_KAKU2: UInt = 0x47u

const val DMPAPER_JENV_KAKU3: UInt = 0x48u

const val DMPAPER_JENV_CHOU3: UInt = 0x49u

const val DMPAPER_JENV_CHOU4: UInt = 0x4au

const val DMPAPER_LETTER_ROTATED: UInt = 0x4bu

const val DMPAPER_A3_ROTATED: UInt = 0x4cu

const val DMPAPER_A4_ROTATED: UInt = 0x4du

const val DMPAPER_A5_ROTATED: UInt = 0x4eu

const val DMPAPER_B4_JIS_ROTATED: UInt = 0x4fu

const val DMPAPER_B5_JIS_ROTATED: UInt = 0x50u

const val DMPAPER_JAPANESE_POSTCARD_ROTATED: UInt = 0x51u

const val DMPAPER_DBL_JAPANESE_POSTCARD_ROTATED: UInt = 0x52u

const val DMPAPER_A6_ROTATED: UInt = 0x53u

const val DMPAPER_JENV_KAKU2_ROTATED: UInt = 0x54u

const val DMPAPER_JENV_KAKU3_ROTATED: UInt = 0x55u

const val DMPAPER_JENV_CHOU3_ROTATED: UInt = 0x56u

const val DMPAPER_JENV_CHOU4_ROTATED: UInt = 0x57u

const val DMPAPER_B6_JIS: UInt = 0x58u

const val DMPAPER_B6_JIS_ROTATED: UInt = 0x59u

const val DMPAPER_12X11: UInt = 0x5au

const val DMPAPER_JENV_YOU4: UInt = 0x5bu

const val DMPAPER_JENV_YOU4_ROTATED: UInt = 0x5cu

const val DMPAPER_P16K: UInt = 0x5du

const val DMPAPER_P32K: UInt = 0x5eu

const val DMPAPER_P32KBIG: UInt = 0x5fu

const val DMPAPER_PENV_1: UInt = 0x60u

const val DMPAPER_PENV_2: UInt = 0x61u

const val DMPAPER_PENV_3: UInt = 0x62u

const val DMPAPER_PENV_4: UInt = 0x63u

const val DMPAPER_PENV_5: UInt = 0x64u

const val DMPAPER_PENV_6: UInt = 0x65u

const val DMPAPER_PENV_7: UInt = 0x66u

const val DMPAPER_PENV_8: UInt = 0x67u

const val DMPAPER_PENV_9: UInt = 0x68u

const val DMPAPER_PENV_10: UInt = 0x69u

const val DMPAPER_P16K_ROTATED: UInt = 0x6au

const val DMPAPER_P32K_ROTATED: UInt = 0x6bu

const val DMPAPER_P32KBIG_ROTATED: UInt = 0x6cu

const val DMPAPER_PENV_1_ROTATED: UInt = 0x6du

const val DMPAPER_PENV_2_ROTATED: UInt = 0x6eu

const val DMPAPER_PENV_3_ROTATED: UInt = 0x6fu

const val DMPAPER_PENV_4_ROTATED: UInt = 0x70u

const val DMPAPER_PENV_5_ROTATED: UInt = 0x71u

const val DMPAPER_PENV_6_ROTATED: UInt = 0x72u

const val DMPAPER_PENV_7_ROTATED: UInt = 0x73u

const val DMPAPER_PENV_8_ROTATED: UInt = 0x74u

const val DMPAPER_PENV_9_ROTATED: UInt = 0x75u

const val DMPAPER_PENV_10_ROTATED: UInt = 0x76u

const val DMPAPER_LAST: UInt = 0x76u

const val DMPAPER_USER: UInt = 0x100u

const val DMBIN_UPPER: UInt = 0x1u

const val DMBIN_ONLYONE: UInt = 0x1u

const val DMBIN_LOWER: UInt = 0x2u

const val DMBIN_MIDDLE: UInt = 0x3u

const val DMBIN_MANUAL: UInt = 0x4u

const val DMBIN_ENVELOPE: UInt = 0x5u

const val DMBIN_ENVMANUAL: UInt = 0x6u

const val DMBIN_AUTO: UInt = 0x7u

const val DMBIN_TRACTOR: UInt = 0x8u

const val DMBIN_SMALLFMT: UInt = 0x9u

const val DMBIN_LARGEFMT: UInt = 0xau

const val DMBIN_LARGECAPACITY: UInt = 0xbu

const val DMBIN_CASSETTE: UInt = 0xeu

const val DMBIN_FORMSOURCE: UInt = 0xfu

const val DMBIN_LAST: UInt = 0xfu

const val DMBIN_USER: UInt = 0x100u

const val DMRES_DRAFT: Int = -1

const val DMRES_LOW: Int = -2

const val DMRES_MEDIUM: Int = -3

const val DMRES_HIGH: Int = -4

const val DMDISPLAYFLAGS_TEXTMODE: UInt = 0x4u

const val DMNUP_SYSTEM: UInt = 0x1u

const val DMNUP_ONEUP: UInt = 0x2u

const val DMICMMETHOD_NONE: UInt = 0x1u

const val DMICMMETHOD_SYSTEM: UInt = 0x2u

const val DMICMMETHOD_DRIVER: UInt = 0x3u

const val DMICMMETHOD_DEVICE: UInt = 0x4u

const val DMICMMETHOD_USER: UInt = 0x100u

const val DMICM_SATURATE: UInt = 0x1u

const val DMICM_CONTRAST: UInt = 0x2u

const val DMICM_COLORIMETRIC: UInt = 0x3u

const val DMICM_ABS_COLORIMETRIC: UInt = 0x4u

const val DMICM_USER: UInt = 0x100u

const val DMMEDIA_STANDARD: UInt = 0x1u

const val DMMEDIA_TRANSPARENCY: UInt = 0x2u

const val DMMEDIA_GLOSSY: UInt = 0x3u

const val DMMEDIA_USER: UInt = 0x100u

const val DMDITHER_NONE: UInt = 0x1u

const val DMDITHER_COARSE: UInt = 0x2u

const val DMDITHER_FINE: UInt = 0x3u

const val DMDITHER_LINEART: UInt = 0x4u

const val DMDITHER_ERRORDIFFUSION: UInt = 0x5u

const val DMDITHER_RESERVED6: UInt = 0x6u

const val DMDITHER_RESERVED7: UInt = 0x7u

const val DMDITHER_RESERVED8: UInt = 0x8u

const val DMDITHER_RESERVED9: UInt = 0x9u

const val DMDITHER_GRAYSCALE: UInt = 0xau

const val DMDITHER_USER: UInt = 0x100u

const val DISPLAYCONFIG_MAXPATH: UInt = 0x400u

const val DISPLAYCONFIG_PATH_MODE_IDX_INVALID: UInt = 0xffffffffu

const val DISPLAYCONFIG_PATH_TARGET_MODE_IDX_INVALID: UInt = 0xffffu

const val DISPLAYCONFIG_PATH_DESKTOP_IMAGE_IDX_INVALID: UInt = 0xffffu

const val DISPLAYCONFIG_PATH_SOURCE_MODE_IDX_INVALID: UInt = 0xffffu

const val DISPLAYCONFIG_PATH_CLONE_GROUP_INVALID: UInt = 0xffffu

const val DISPLAYCONFIG_SOURCE_IN_USE: UInt = 0x1u

const val DISPLAYCONFIG_TARGET_IN_USE: UInt = 0x1u

const val DISPLAYCONFIG_TARGET_FORCIBLE: UInt = 0x2u

const val DISPLAYCONFIG_TARGET_FORCED_AVAILABILITY_BOOT: UInt = 0x4u

const val DISPLAYCONFIG_TARGET_FORCED_AVAILABILITY_PATH: UInt = 0x8u

const val DISPLAYCONFIG_TARGET_FORCED_AVAILABILITY_SYSTEM: UInt = 0x10u

const val DISPLAYCONFIG_TARGET_IS_HMD: UInt = 0x20u

const val DISPLAYCONFIG_PATH_ACTIVE: UInt = 0x1u

const val DISPLAYCONFIG_PATH_PREFERRED_UNSCALED: UInt = 0x4u

const val DISPLAYCONFIG_PATH_SUPPORT_VIRTUAL_MODE: UInt = 0x8u

const val DISPLAYCONFIG_PATH_BOOST_REFRESH_RATE: UInt = 0x10u

const val DISPLAYCONFIG_PATH_VALID_FLAGS: UInt = 0x1du

const val RDH_RECTANGLES: UInt = 0x1u

const val SYSRGN: UInt = 0x4u

const val TT_POLYGON_TYPE: UInt = 0x18u

const val TT_PRIM_LINE: UInt = 0x1u

const val TT_PRIM_QSPLINE: UInt = 0x2u

const val TT_PRIM_CSPLINE: UInt = 0x3u

const val GCP_DBCS: UInt = 0x1u

const val GCP_ERROR: UInt = 0x8000u

const val FLI_MASK: UInt = 0x103bu

const val FLI_GLYPHS: Int = 262144

const val GCP_JUSTIFYIN: Int = 2097152

const val GCPCLASS_LATIN: UInt = 0x1u

const val GCPCLASS_HEBREW: UInt = 0x2u

const val GCPCLASS_ARABIC: UInt = 0x2u

const val GCPCLASS_NEUTRAL: UInt = 0x3u

const val GCPCLASS_LOCALNUMBER: UInt = 0x4u

const val GCPCLASS_LATINNUMBER: UInt = 0x5u

const val GCPCLASS_LATINNUMERICTERMINATOR: UInt = 0x6u

const val GCPCLASS_LATINNUMERICSEPARATOR: UInt = 0x7u

const val GCPCLASS_NUMERICSEPARATOR: UInt = 0x8u

const val GCPCLASS_PREBOUNDLTR: UInt = 0x80u

const val GCPCLASS_PREBOUNDRTL: UInt = 0x40u

const val GCPCLASS_POSTBOUNDLTR: UInt = 0x20u

const val GCPCLASS_POSTBOUNDRTL: UInt = 0x10u

const val GCPGLYPH_LINKBEFORE: UInt = 0x8000u

const val GCPGLYPH_LINKAFTER: UInt = 0x4000u

const val TT_AVAILABLE: UInt = 0x1u

const val TT_ENABLED: UInt = 0x2u

const val DC_BINADJUST: UInt = 0x13u

const val DC_EMF_COMPLIANT: UInt = 0x14u

const val DC_DATATYPE_PRODUCED: UInt = 0x15u

const val DC_MANUFACTURER: UInt = 0x17u

const val DC_MODEL: UInt = 0x18u

const val PRINTRATEUNIT_PPM: UInt = 0x1u

const val PRINTRATEUNIT_CPS: UInt = 0x2u

const val PRINTRATEUNIT_LPM: UInt = 0x3u

const val PRINTRATEUNIT_IPM: UInt = 0x4u

const val DCTT_BITMAP: Int = 1

const val DCTT_DOWNLOAD: Int = 2

const val DCTT_SUBDEV: Int = 4

const val DCTT_DOWNLOAD_OUTLINE: Int = 8

const val DCBA_FACEUPNONE: UInt = 0x0u

const val DCBA_FACEUPCENTER: UInt = 0x1u

const val DCBA_FACEUPLEFT: UInt = 0x2u

const val DCBA_FACEUPRIGHT: UInt = 0x3u

const val DCBA_FACEDOWNNONE: UInt = 0x100u

const val DCBA_FACEDOWNCENTER: UInt = 0x101u

const val DCBA_FACEDOWNLEFT: UInt = 0x102u

const val DCBA_FACEDOWNRIGHT: UInt = 0x103u

const val GS_8BIT_INDICES: UInt = 0x1u

const val GGI_MARK_NONEXISTING_GLYPHS: UInt = 0x1u

const val MM_MAX_NUMAXES: UInt = 0x10u

const val MM_MAX_AXES_NAMELEN: UInt = 0x10u

const val GDIREGISTERDDRAWPACKETVERSION: UInt = 0x1u

const val AC_SRC_OVER: UInt = 0x0u

const val AC_SRC_ALPHA: UInt = 0x1u

const val GRADIENT_FILL_OP_FLAG: UInt = 0xffu

const val CA_NEGATIVE: UInt = 0x1u

const val CA_LOG_FILTER: UInt = 0x2u

const val ILLUMINANT_DEVICE_DEFAULT: UInt = 0x0u

const val ILLUMINANT_A: UInt = 0x1u

const val ILLUMINANT_B: UInt = 0x2u

const val ILLUMINANT_C: UInt = 0x3u

const val ILLUMINANT_D50: UInt = 0x4u

const val ILLUMINANT_D55: UInt = 0x5u

const val ILLUMINANT_D65: UInt = 0x6u

const val ILLUMINANT_D75: UInt = 0x7u

const val ILLUMINANT_F2: UInt = 0x8u

const val ILLUMINANT_MAX_INDEX: UInt = 0x8u

const val ILLUMINANT_TUNGSTEN: UInt = 0x1u

const val ILLUMINANT_DAYLIGHT: UInt = 0x3u

const val ILLUMINANT_FLUORESCENT: UInt = 0x8u

const val ILLUMINANT_NTSC: UInt = 0x3u

const val DI_APPBANDING: UInt = 0x1u

const val DI_ROPS_READ_DESTINATION: UInt = 0x2u

const val FONTMAPPER_MAX: UInt = 0xau

const val ENHMETA_SIGNATURE: UInt = 0x464d4520u

const val ENHMETA_STOCK_OBJECT: UInt = 0x80000000u

const val SETICMPROFILE_EMBEDED: UInt = 0x1u

const val CREATECOLORSPACE_EMBEDED: UInt = 0x1u

const val COLORMATCHTOTARGET_EMBEDED: UInt = 0x1u

const val GDICOMMENT_IDENTIFIER: UInt = 0x43494447u

const val GDICOMMENT_WINDOWS_METAFILE: UInt = 0x80000001u

const val GDICOMMENT_BEGINGROUP: UInt = 0x2u

const val GDICOMMENT_ENDGROUP: UInt = 0x3u

const val GDICOMMENT_MULTIFORMATS: UInt = 0x40000004u

const val EPS_SIGNATURE: UInt = 0x46535045u

const val GDICOMMENT_UNICODE_STRING: UInt = 0x40u

const val GDICOMMENT_UNICODE_END: UInt = 0x80u

const val WGL_FONT_LINES: UInt = 0x0u

const val WGL_FONT_POLYGONS: UInt = 0x1u

const val LPD_DOUBLEBUFFER: UInt = 0x1u

const val LPD_STEREO: UInt = 0x2u

const val LPD_SUPPORT_GDI: UInt = 0x10u

const val LPD_SUPPORT_OPENGL: UInt = 0x20u

const val LPD_SHARE_DEPTH: UInt = 0x40u

const val LPD_SHARE_STENCIL: UInt = 0x80u

const val LPD_SHARE_ACCUM: UInt = 0x100u

const val LPD_SWAP_EXCHANGE: UInt = 0x200u

const val LPD_SWAP_COPY: UInt = 0x400u

const val LPD_TRANSPARENT: UInt = 0x1000u

const val LPD_TYPE_RGBA: UInt = 0x0u

const val LPD_TYPE_COLORINDEX: UInt = 0x1u

const val WGL_SWAP_MAIN_PLANE: UInt = 0x1u

const val WGL_SWAP_OVERLAY1: UInt = 0x2u

const val WGL_SWAP_OVERLAY2: UInt = 0x4u

const val WGL_SWAP_OVERLAY3: UInt = 0x8u

const val WGL_SWAP_OVERLAY4: UInt = 0x10u

const val WGL_SWAP_OVERLAY5: UInt = 0x20u

const val WGL_SWAP_OVERLAY6: UInt = 0x40u

const val WGL_SWAP_OVERLAY7: UInt = 0x80u

const val WGL_SWAP_OVERLAY8: UInt = 0x100u

const val WGL_SWAP_OVERLAY9: UInt = 0x200u

const val WGL_SWAP_OVERLAY10: UInt = 0x400u

const val WGL_SWAP_OVERLAY11: UInt = 0x800u

const val WGL_SWAP_OVERLAY12: UInt = 0x1000u

const val WGL_SWAP_OVERLAY13: UInt = 0x2000u

const val WGL_SWAP_OVERLAY14: UInt = 0x4000u

const val WGL_SWAP_OVERLAY15: UInt = 0x8000u

const val WGL_SWAP_UNDERLAY1: UInt = 0x10000u

const val WGL_SWAP_UNDERLAY2: UInt = 0x20000u

const val WGL_SWAP_UNDERLAY3: UInt = 0x40000u

const val WGL_SWAP_UNDERLAY4: UInt = 0x80000u

const val WGL_SWAP_UNDERLAY5: UInt = 0x100000u

const val WGL_SWAP_UNDERLAY6: UInt = 0x200000u

const val WGL_SWAP_UNDERLAY7: UInt = 0x400000u

const val WGL_SWAP_UNDERLAY8: UInt = 0x800000u

const val WGL_SWAP_UNDERLAY9: UInt = 0x1000000u

const val WGL_SWAP_UNDERLAY10: UInt = 0x2000000u

const val WGL_SWAP_UNDERLAY11: UInt = 0x4000000u

const val WGL_SWAP_UNDERLAY12: UInt = 0x8000000u

const val WGL_SWAP_UNDERLAY13: UInt = 0x10000000u

const val WGL_SWAP_UNDERLAY14: UInt = 0x20000000u

const val WGL_SWAP_UNDERLAY15: UInt = 0x40000000u

const val WGL_SWAPMULTIPLE_MAX: UInt = 0x10u

const val NEWTRANSPARENT: UInt = 0x3u

const val QUERYROPSUPPORT: UInt = 0x28u

const val SELECTDIB: UInt = 0x29u

const val SC_SCREENSAVE: UInt = 0xf140u

const val TTFCFP_SUBSET: UInt = 0x0u

const val TTFCFP_SUBSET1: UInt = 0x1u

const val TTFCFP_DELTA: UInt = 0x2u

const val TTFCFP_APPLE_PLATFORMID: UInt = 0x1u

const val TTFCFP_MS_PLATFORMID: UInt = 0x3u

const val TTFCFP_DONT_CARE: UInt = 0xffffu

const val TTFCFP_LANG_KEEP_ALL: UInt = 0x0u

const val TTFCFP_FLAGS_SUBSET: UInt = 0x1u

const val TTFCFP_FLAGS_COMPRESS: UInt = 0x2u

const val TTFCFP_FLAGS_TTC: UInt = 0x4u

const val TTFCFP_FLAGS_GLYPHLIST: UInt = 0x8u

const val TTFMFP_SUBSET: UInt = 0x0u

const val TTFMFP_SUBSET1: UInt = 0x1u

const val TTFMFP_DELTA: UInt = 0x2u

const val ERR_GENERIC: UInt = 0x3e8u

const val ERR_READOUTOFBOUNDS: UInt = 0x3e9u

const val ERR_WRITEOUTOFBOUNDS: UInt = 0x3eau

const val ERR_READCONTROL: UInt = 0x3ebu

const val ERR_WRITECONTROL: UInt = 0x3ecu

const val ERR_MEM: UInt = 0x3edu

const val ERR_FORMAT: UInt = 0x3eeu

const val ERR_WOULD_GROW: UInt = 0x3efu

const val ERR_VERSION: UInt = 0x3f0u

const val ERR_NO_GLYPHS: UInt = 0x3f1u

const val ERR_INVALID_MERGE_FORMATS: UInt = 0x3f2u

const val ERR_INVALID_MERGE_CHECKSUMS: UInt = 0x3f3u

const val ERR_INVALID_MERGE_NUMGLYPHS: UInt = 0x3f4u

const val ERR_INVALID_DELTA_FORMAT: UInt = 0x3f5u

const val ERR_NOT_TTC: UInt = 0x3f6u

const val ERR_INVALID_TTC_INDEX: UInt = 0x3f7u

const val ERR_MISSING_CMAP: UInt = 0x406u

const val ERR_MISSING_GLYF: UInt = 0x407u

const val ERR_MISSING_HEAD: UInt = 0x408u

const val ERR_MISSING_HHEA: UInt = 0x409u

const val ERR_MISSING_HMTX: UInt = 0x40au

const val ERR_MISSING_LOCA: UInt = 0x40bu

const val ERR_MISSING_MAXP: UInt = 0x40cu

const val ERR_MISSING_NAME: UInt = 0x40du

const val ERR_MISSING_POST: UInt = 0x40eu

const val ERR_MISSING_OS2: UInt = 0x40fu

const val ERR_MISSING_VHEA: UInt = 0x410u

const val ERR_MISSING_VMTX: UInt = 0x411u

const val ERR_MISSING_HHEA_OR_VHEA: UInt = 0x412u

const val ERR_MISSING_HMTX_OR_VMTX: UInt = 0x413u

const val ERR_MISSING_EBDT: UInt = 0x414u

const val ERR_INVALID_CMAP: UInt = 0x424u

const val ERR_INVALID_GLYF: UInt = 0x425u

const val ERR_INVALID_HEAD: UInt = 0x426u

const val ERR_INVALID_HHEA: UInt = 0x427u

const val ERR_INVALID_HMTX: UInt = 0x428u

const val ERR_INVALID_LOCA: UInt = 0x429u

const val ERR_INVALID_MAXP: UInt = 0x42au

const val ERR_INVALID_NAME: UInt = 0x42bu

const val ERR_INVALID_POST: UInt = 0x42cu

const val ERR_INVALID_OS2: UInt = 0x42du

const val ERR_INVALID_VHEA: UInt = 0x42eu

const val ERR_INVALID_VMTX: UInt = 0x42fu

const val ERR_INVALID_HHEA_OR_VHEA: UInt = 0x430u

const val ERR_INVALID_HMTX_OR_VMTX: UInt = 0x431u

const val ERR_INVALID_TTO: UInt = 0x438u

const val ERR_INVALID_GSUB: UInt = 0x439u

const val ERR_INVALID_GPOS: UInt = 0x43au

const val ERR_INVALID_GDEF: UInt = 0x43bu

const val ERR_INVALID_JSTF: UInt = 0x43cu

const val ERR_INVALID_BASE: UInt = 0x43du

const val ERR_INVALID_EBLC: UInt = 0x43eu

const val ERR_INVALID_LTSH: UInt = 0x43fu

const val ERR_INVALID_VDMX: UInt = 0x440u

const val ERR_INVALID_HDMX: UInt = 0x441u

const val ERR_PARAMETER0: UInt = 0x44cu

const val ERR_PARAMETER1: UInt = 0x44du

const val ERR_PARAMETER2: UInt = 0x44eu

const val ERR_PARAMETER3: UInt = 0x44fu

const val ERR_PARAMETER4: UInt = 0x450u

const val ERR_PARAMETER5: UInt = 0x451u

const val ERR_PARAMETER6: UInt = 0x452u

const val ERR_PARAMETER7: UInt = 0x453u

const val ERR_PARAMETER8: UInt = 0x454u

const val ERR_PARAMETER9: UInt = 0x455u

const val ERR_PARAMETER10: UInt = 0x456u

const val ERR_PARAMETER11: UInt = 0x457u

const val ERR_PARAMETER12: UInt = 0x458u

const val ERR_PARAMETER13: UInt = 0x459u

const val ERR_PARAMETER14: UInt = 0x45au

const val ERR_PARAMETER15: UInt = 0x45bu

const val ERR_PARAMETER16: UInt = 0x45cu

const val CHARSET_DEFAULT: UInt = 0x1u

const val CHARSET_GLYPHIDX: UInt = 0x3u

const val TTEMBED_FAILIFVARIATIONSIMULATED: UInt = 0x10u

const val TTEMBED_WEBOBJECT: UInt = 0x80u

const val TTEMBED_XORENCRYPTDATA: UInt = 0x10000000u

const val TTEMBED_VARIATIONSIMULATED: UInt = 0x1u

const val TTEMBED_EUDCEMBEDDED: UInt = 0x2u

const val TTEMBED_SUBSETCANCEL: UInt = 0x4u

const val TTLOAD_PRIVATE: UInt = 0x1u

const val TTLOAD_EUDC_OVERWRITE: UInt = 0x2u

const val TTLOAD_EUDC_SET: UInt = 0x4u

const val TTDELETE_DONTREMOVEFONT: UInt = 0x1u

const val E_NONE: Int = 0

const val E_API_NOTIMPL: Int = 1

const val E_CHARCODECOUNTINVALID: Int = 2

const val E_CHARCODESETINVALID: Int = 3

const val E_DEVICETRUETYPEFONT: Int = 4

const val E_HDCINVALID: Int = 6

const val E_NOFREEMEMORY: Int = 7

const val E_FONTREFERENCEINVALID: Int = 8

const val E_NOTATRUETYPEFONT: Int = 10

const val E_ERRORACCESSINGFONTDATA: Int = 12

const val E_ERRORACCESSINGFACENAME: Int = 13

const val E_ERRORUNICODECONVERSION: Int = 17

const val E_ERRORCONVERTINGCHARS: Int = 18

const val E_EXCEPTION: Int = 19

const val E_RESERVEDPARAMNOTNULL: Int = 20

const val E_CHARSETINVALID: Int = 21

const val E_FILE_NOT_FOUND: Int = 23

const val E_TTC_INDEX_OUT_OF_RANGE: Int = 24

const val E_INPUTPARAMINVALID: Int = 25

const val E_ERRORCOMPRESSINGFONTDATA: Int = 256

const val E_FONTDATAINVALID: Int = 258

const val E_NAMECHANGEFAILED: Int = 259

const val E_FONTNOTEMBEDDABLE: Int = 260

const val E_PRIVSINVALID: Int = 261

const val E_SUBSETTINGFAILED: Int = 262

const val E_READFROMSTREAMFAILED: Int = 263

const val E_SAVETOSTREAMFAILED: Int = 264

const val E_NOOS2: Int = 265

const val E_T2NOFREEMEMORY: Int = 266

const val E_ERRORREADINGFONTDATA: Int = 267

const val E_FLAGSINVALID: Int = 268

const val E_ERRORCREATINGFONTFILE: Int = 269

const val E_FONTALREADYEXISTS: Int = 270

const val E_FONTNAMEALREADYEXISTS: Int = 271

const val E_FONTINSTALLFAILED: Int = 272

const val E_ERRORDECOMPRESSINGFONTDATA: Int = 273

const val E_ERRORACCESSINGEXCLUDELIST: Int = 274

const val E_FACENAMEINVALID: Int = 275

const val E_STREAMINVALID: Int = 276

const val E_STATUSINVALID: Int = 277

const val E_PRIVSTATUSINVALID: Int = 278

const val E_PERMISSIONSINVALID: Int = 279

const val E_PBENABLEDINVALID: Int = 280

const val E_SUBSETTINGEXCEPTION: Int = 281

const val E_SUBSTRING_TEST_FAIL: Int = 282

const val E_FONTVARIATIONSIMULATED: Int = 283

const val E_FONTFAMILYNAMENOTINFULL: Int = 285

const val E_ADDFONTFAILED: Int = 512

const val E_COULDNTCREATETEMPFILE: Int = 513

const val E_FONTFILECREATEFAILED: Int = 515

const val E_WINDOWSAPI: Int = 516

const val E_FONTFILENOTFOUND: Int = 517

const val E_RESOURCEFILECREATEFAILED: Int = 518

const val E_ERROREXPANDINGFONTDATA: Int = 519

const val E_ERRORGETTINGDC: Int = 520

const val E_EXCEPTIONINDECOMPRESSION: Int = 521

const val E_EXCEPTIONINCOMPRESSION: Int = 522

fun GetObjectA(h: CPointer<*>?, c: Int, pv: CPointer<*>?): Int = proc(procs, 0, "GDI32.dll", "GetObjectA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(h), c, address(pv))

fun GetObjectA(h: CValuesRef<*>?, c: Int, pv: CValuesRef<*>?): Int = memScoped { GetObjectA(h?.getPointer(this), c, pv?.getPointer(this)) }

fun AddFontResourceA(param0: CPointer<*>?): Int = proc(procs, 1, "GDI32.dll", "AddFontResourceA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun AddFontResourceA(param0: CValuesRef<*>?): Int = memScoped { AddFontResourceA(param0?.getPointer(this)) }

fun AddFontResourceW(param0: CPointer<*>?): Int = proc(procs, 2, "GDI32.dll", "AddFontResourceW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun AddFontResourceW(param0: CValuesRef<*>?): Int = memScoped { AddFontResourceW(param0?.getPointer(this)) }

fun AnimatePalette(hPal: CPointer<*>?, iStartIndex: UInt, cEntries: UInt, ppe: CPointer<*>?): Int = proc(procs, 3, "GDI32.dll", "AnimatePalette").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hPal), iStartIndex.toInt(), cEntries.toInt(), address(ppe))

fun AnimatePalette(hPal: CValuesRef<*>?, iStartIndex: UInt, cEntries: UInt, ppe: CValuesRef<*>?): Int = memScoped { AnimatePalette(hPal?.getPointer(this), iStartIndex, cEntries, ppe?.getPointer(this)) }

fun Arc(hdc: CPointer<*>?, x1: Int, y1: Int, x2: Int, y2: Int, x3: Int, y3: Int, x4: Int, y4: Int): Int = proc(procs, 4, "GDI32.dll", "Arc").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Int, Int) -> Int>>()!!(address(hdc), x1, y1, x2, y2, x3, y3, x4, y4)

fun Arc(hdc: CValuesRef<*>?, x1: Int, y1: Int, x2: Int, y2: Int, x3: Int, y3: Int, x4: Int, y4: Int): Int = memScoped { Arc(hdc?.getPointer(this), x1, y1, x2, y2, x3, y3, x4, y4) }

fun BitBlt(hdc: CPointer<*>?, x: Int, y: Int, cx: Int, cy: Int, hdcSrc: CPointer<*>?, x1: Int, y1: Int, rop: UInt): Int = proc(procs, 5, "GDI32.dll", "BitBlt").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Int, Int, Int) -> Int>>()!!(address(hdc), x, y, cx, cy, address(hdcSrc), x1, y1, rop.toInt())

fun BitBlt(hdc: CValuesRef<*>?, x: Int, y: Int, cx: Int, cy: Int, hdcSrc: CValuesRef<*>?, x1: Int, y1: Int, rop: UInt): Int = memScoped { BitBlt(hdc?.getPointer(this), x, y, cx, cy, hdcSrc?.getPointer(this), x1, y1, rop) }

fun CancelDC(hdc: CPointer<*>?): Int = proc(procs, 6, "GDI32.dll", "CancelDC").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun CancelDC(hdc: CValuesRef<*>?): Int = memScoped { CancelDC(hdc?.getPointer(this)) }

fun Chord(hdc: CPointer<*>?, x1: Int, y1: Int, x2: Int, y2: Int, x3: Int, y3: Int, x4: Int, y4: Int): Int = proc(procs, 7, "GDI32.dll", "Chord").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Int, Int) -> Int>>()!!(address(hdc), x1, y1, x2, y2, x3, y3, x4, y4)

fun Chord(hdc: CValuesRef<*>?, x1: Int, y1: Int, x2: Int, y2: Int, x3: Int, y3: Int, x4: Int, y4: Int): Int = memScoped { Chord(hdc?.getPointer(this), x1, y1, x2, y2, x3, y3, x4, y4) }

fun CloseMetaFile(hdc: CPointer<*>?): COpaquePointer? = proc(procs, 8, "GDI32.dll", "CloseMetaFile").toCPointer<CFunction<(Long) -> Long>>()!!(address(hdc)).toCPointer<COpaque>()

fun CloseMetaFile(hdc: CValuesRef<*>?): COpaquePointer? = memScoped { CloseMetaFile(hdc?.getPointer(this)) }

fun CombineRgn(hrgnDst: CPointer<*>?, hrgnSrc1: CPointer<*>?, hrgnSrc2: CPointer<*>?, iMode: Int): Int = proc(procs, 9, "GDI32.dll", "CombineRgn").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hrgnDst), address(hrgnSrc1), address(hrgnSrc2), iMode)

fun CombineRgn(hrgnDst: CValuesRef<*>?, hrgnSrc1: CValuesRef<*>?, hrgnSrc2: CValuesRef<*>?, iMode: Int): Int = memScoped { CombineRgn(hrgnDst?.getPointer(this), hrgnSrc1?.getPointer(this), hrgnSrc2?.getPointer(this), iMode) }

fun CopyMetaFileA(param0: CPointer<*>?, param1: CPointer<*>?): COpaquePointer? = proc(procs, 10, "GDI32.dll", "CopyMetaFileA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(param0), address(param1)).toCPointer<COpaque>()

fun CopyMetaFileA(param0: CValuesRef<*>?, param1: CValuesRef<*>?): COpaquePointer? = memScoped { CopyMetaFileA(param0?.getPointer(this), param1?.getPointer(this)) }

fun CopyMetaFileW(param0: CPointer<*>?, param1: CPointer<*>?): COpaquePointer? = proc(procs, 11, "GDI32.dll", "CopyMetaFileW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(param0), address(param1)).toCPointer<COpaque>()

fun CopyMetaFileW(param0: CValuesRef<*>?, param1: CValuesRef<*>?): COpaquePointer? = memScoped { CopyMetaFileW(param0?.getPointer(this), param1?.getPointer(this)) }

fun CreateBitmap(nWidth: Int, nHeight: Int, nPlanes: UInt, nBitCount: UInt, lpBits: CPointer<*>?): COpaquePointer? = proc(procs, 12, "GDI32.dll", "CreateBitmap").toCPointer<CFunction<(Int, Int, Int, Int, Long) -> Long>>()!!(nWidth, nHeight, nPlanes.toInt(), nBitCount.toInt(), address(lpBits)).toCPointer<COpaque>()

fun CreateBitmap(nWidth: Int, nHeight: Int, nPlanes: UInt, nBitCount: UInt, lpBits: CValuesRef<*>?): COpaquePointer? = memScoped { CreateBitmap(nWidth, nHeight, nPlanes, nBitCount, lpBits?.getPointer(this)) }

fun CreateBitmapIndirect(pbm: CPointer<*>?): COpaquePointer? = proc(procs, 13, "GDI32.dll", "CreateBitmapIndirect").toCPointer<CFunction<(Long) -> Long>>()!!(address(pbm)).toCPointer<COpaque>()

fun CreateBitmapIndirect(pbm: CValuesRef<*>?): COpaquePointer? = memScoped { CreateBitmapIndirect(pbm?.getPointer(this)) }

fun CreateBrushIndirect(plbrush: CPointer<*>?): COpaquePointer? = proc(procs, 14, "GDI32.dll", "CreateBrushIndirect").toCPointer<CFunction<(Long) -> Long>>()!!(address(plbrush)).toCPointer<COpaque>()

fun CreateBrushIndirect(plbrush: CValuesRef<*>?): COpaquePointer? = memScoped { CreateBrushIndirect(plbrush?.getPointer(this)) }

fun CreateCompatibleBitmap(hdc: CPointer<*>?, cx: Int, cy: Int): COpaquePointer? = proc(procs, 15, "GDI32.dll", "CreateCompatibleBitmap").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(hdc), cx, cy).toCPointer<COpaque>()

fun CreateCompatibleBitmap(hdc: CValuesRef<*>?, cx: Int, cy: Int): COpaquePointer? = memScoped { CreateCompatibleBitmap(hdc?.getPointer(this), cx, cy) }

fun CreateDiscardableBitmap(hdc: CPointer<*>?, cx: Int, cy: Int): COpaquePointer? = proc(procs, 16, "GDI32.dll", "CreateDiscardableBitmap").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(hdc), cx, cy).toCPointer<COpaque>()

fun CreateDiscardableBitmap(hdc: CValuesRef<*>?, cx: Int, cy: Int): COpaquePointer? = memScoped { CreateDiscardableBitmap(hdc?.getPointer(this), cx, cy) }

fun CreateCompatibleDC(hdc: CPointer<*>?): COpaquePointer? = proc(procs, 17, "GDI32.dll", "CreateCompatibleDC").toCPointer<CFunction<(Long) -> Long>>()!!(address(hdc)).toCPointer<COpaque>()

fun CreateCompatibleDC(hdc: CValuesRef<*>?): COpaquePointer? = memScoped { CreateCompatibleDC(hdc?.getPointer(this)) }

fun CreateDCA(pwszDriver: CPointer<*>?, pwszDevice: CPointer<*>?, pszPort: CPointer<*>?, pdm: CPointer<*>?): COpaquePointer? = proc(procs, 18, "GDI32.dll", "CreateDCA").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(pwszDriver), address(pwszDevice), address(pszPort), address(pdm)).toCPointer<COpaque>()

fun CreateDCA(pwszDriver: CValuesRef<*>?, pwszDevice: CValuesRef<*>?, pszPort: CValuesRef<*>?, pdm: CValuesRef<*>?): COpaquePointer? = memScoped { CreateDCA(pwszDriver?.getPointer(this), pwszDevice?.getPointer(this), pszPort?.getPointer(this), pdm?.getPointer(this)) }

fun CreateDCW(pwszDriver: CPointer<*>?, pwszDevice: CPointer<*>?, pszPort: CPointer<*>?, pdm: CPointer<*>?): COpaquePointer? = proc(procs, 19, "GDI32.dll", "CreateDCW").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(pwszDriver), address(pwszDevice), address(pszPort), address(pdm)).toCPointer<COpaque>()

fun CreateDCW(pwszDriver: CValuesRef<*>?, pwszDevice: CValuesRef<*>?, pszPort: CValuesRef<*>?, pdm: CValuesRef<*>?): COpaquePointer? = memScoped { CreateDCW(pwszDriver?.getPointer(this), pwszDevice?.getPointer(this), pszPort?.getPointer(this), pdm?.getPointer(this)) }

fun CreateDIBitmap(hdc: CPointer<*>?, pbmih: CPointer<*>?, flInit: UInt, pjBits: CPointer<*>?, pbmi: CPointer<*>?, iUsage: UInt): COpaquePointer? = proc(procs, 20, "GDI32.dll", "CreateDIBitmap").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Long>>()!!(address(hdc), address(pbmih), flInit.toInt(), address(pjBits), address(pbmi), iUsage.toInt()).toCPointer<COpaque>()

fun CreateDIBitmap(hdc: CValuesRef<*>?, pbmih: CValuesRef<*>?, flInit: UInt, pjBits: CValuesRef<*>?, pbmi: CValuesRef<*>?, iUsage: UInt): COpaquePointer? = memScoped { CreateDIBitmap(hdc?.getPointer(this), pbmih?.getPointer(this), flInit, pjBits?.getPointer(this), pbmi?.getPointer(this), iUsage) }

fun CreateDIBPatternBrush(h: CPointer<*>?, iUsage: UInt): COpaquePointer? = proc(procs, 21, "GDI32.dll", "CreateDIBPatternBrush").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(h), iUsage.toInt()).toCPointer<COpaque>()

fun CreateDIBPatternBrush(h: CValuesRef<*>?, iUsage: UInt): COpaquePointer? = memScoped { CreateDIBPatternBrush(h?.getPointer(this), iUsage) }

fun CreateDIBPatternBrushPt(lpPackedDIB: CPointer<*>?, iUsage: UInt): COpaquePointer? = proc(procs, 22, "GDI32.dll", "CreateDIBPatternBrushPt").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(lpPackedDIB), iUsage.toInt()).toCPointer<COpaque>()

fun CreateDIBPatternBrushPt(lpPackedDIB: CValuesRef<*>?, iUsage: UInt): COpaquePointer? = memScoped { CreateDIBPatternBrushPt(lpPackedDIB?.getPointer(this), iUsage) }

fun CreateEllipticRgn(x1: Int, y1: Int, x2: Int, y2: Int): COpaquePointer? = proc(procs, 23, "GDI32.dll", "CreateEllipticRgn").toCPointer<CFunction<(Int, Int, Int, Int) -> Long>>()!!(x1, y1, x2, y2).toCPointer<COpaque>()

fun CreateEllipticRgnIndirect(lprect: CPointer<*>?): COpaquePointer? = proc(procs, 24, "GDI32.dll", "CreateEllipticRgnIndirect").toCPointer<CFunction<(Long) -> Long>>()!!(address(lprect)).toCPointer<COpaque>()

fun CreateEllipticRgnIndirect(lprect: CValuesRef<*>?): COpaquePointer? = memScoped { CreateEllipticRgnIndirect(lprect?.getPointer(this)) }

fun CreateFontIndirectA(lplf: CPointer<*>?): COpaquePointer? = proc(procs, 25, "GDI32.dll", "CreateFontIndirectA").toCPointer<CFunction<(Long) -> Long>>()!!(address(lplf)).toCPointer<COpaque>()

fun CreateFontIndirectA(lplf: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFontIndirectA(lplf?.getPointer(this)) }

fun CreateFontIndirectW(lplf: CPointer<*>?): COpaquePointer? = proc(procs, 26, "GDI32.dll", "CreateFontIndirectW").toCPointer<CFunction<(Long) -> Long>>()!!(address(lplf)).toCPointer<COpaque>()

fun CreateFontIndirectW(lplf: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFontIndirectW(lplf?.getPointer(this)) }

fun CreateFontA(cHeight: Int, cWidth: Int, cEscapement: Int, cOrientation: Int, cWeight: Int, bItalic: UInt, bUnderline: UInt, bStrikeOut: UInt, iCharSet: UInt, iOutPrecision: UInt, iClipPrecision: UInt, iQuality: UInt, iPitchAndFamily: UInt, pszFaceName: CPointer<*>?): COpaquePointer? = proc(procs, 27, "GDI32.dll", "CreateFontA").toCPointer<CFunction<(Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Long) -> Long>>()!!(cHeight, cWidth, cEscapement, cOrientation, cWeight, bItalic.toInt(), bUnderline.toInt(), bStrikeOut.toInt(), iCharSet.toInt(), iOutPrecision.toInt(), iClipPrecision.toInt(), iQuality.toInt(), iPitchAndFamily.toInt(), address(pszFaceName)).toCPointer<COpaque>()

fun CreateFontA(cHeight: Int, cWidth: Int, cEscapement: Int, cOrientation: Int, cWeight: Int, bItalic: UInt, bUnderline: UInt, bStrikeOut: UInt, iCharSet: UInt, iOutPrecision: UInt, iClipPrecision: UInt, iQuality: UInt, iPitchAndFamily: UInt, pszFaceName: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFontA(cHeight, cWidth, cEscapement, cOrientation, cWeight, bItalic, bUnderline, bStrikeOut, iCharSet, iOutPrecision, iClipPrecision, iQuality, iPitchAndFamily, pszFaceName?.getPointer(this)) }

fun CreateFontW(cHeight: Int, cWidth: Int, cEscapement: Int, cOrientation: Int, cWeight: Int, bItalic: UInt, bUnderline: UInt, bStrikeOut: UInt, iCharSet: UInt, iOutPrecision: UInt, iClipPrecision: UInt, iQuality: UInt, iPitchAndFamily: UInt, pszFaceName: CPointer<*>?): COpaquePointer? = proc(procs, 28, "GDI32.dll", "CreateFontW").toCPointer<CFunction<(Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Int, Long) -> Long>>()!!(cHeight, cWidth, cEscapement, cOrientation, cWeight, bItalic.toInt(), bUnderline.toInt(), bStrikeOut.toInt(), iCharSet.toInt(), iOutPrecision.toInt(), iClipPrecision.toInt(), iQuality.toInt(), iPitchAndFamily.toInt(), address(pszFaceName)).toCPointer<COpaque>()

fun CreateFontW(cHeight: Int, cWidth: Int, cEscapement: Int, cOrientation: Int, cWeight: Int, bItalic: UInt, bUnderline: UInt, bStrikeOut: UInt, iCharSet: UInt, iOutPrecision: UInt, iClipPrecision: UInt, iQuality: UInt, iPitchAndFamily: UInt, pszFaceName: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFontW(cHeight, cWidth, cEscapement, cOrientation, cWeight, bItalic, bUnderline, bStrikeOut, iCharSet, iOutPrecision, iClipPrecision, iQuality, iPitchAndFamily, pszFaceName?.getPointer(this)) }

fun CreateHatchBrush(iHatch: Int, color: UInt): COpaquePointer? = proc(procs, 29, "GDI32.dll", "CreateHatchBrush").toCPointer<CFunction<(Int, Int) -> Long>>()!!(iHatch, color.toInt()).toCPointer<COpaque>()

fun CreateICA(pszDriver: CPointer<*>?, pszDevice: CPointer<*>?, pszPort: CPointer<*>?, pdm: CPointer<*>?): COpaquePointer? = proc(procs, 30, "GDI32.dll", "CreateICA").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(pszDriver), address(pszDevice), address(pszPort), address(pdm)).toCPointer<COpaque>()

fun CreateICA(pszDriver: CValuesRef<*>?, pszDevice: CValuesRef<*>?, pszPort: CValuesRef<*>?, pdm: CValuesRef<*>?): COpaquePointer? = memScoped { CreateICA(pszDriver?.getPointer(this), pszDevice?.getPointer(this), pszPort?.getPointer(this), pdm?.getPointer(this)) }

fun CreateICW(pszDriver: CPointer<*>?, pszDevice: CPointer<*>?, pszPort: CPointer<*>?, pdm: CPointer<*>?): COpaquePointer? = proc(procs, 31, "GDI32.dll", "CreateICW").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(pszDriver), address(pszDevice), address(pszPort), address(pdm)).toCPointer<COpaque>()

fun CreateICW(pszDriver: CValuesRef<*>?, pszDevice: CValuesRef<*>?, pszPort: CValuesRef<*>?, pdm: CValuesRef<*>?): COpaquePointer? = memScoped { CreateICW(pszDriver?.getPointer(this), pszDevice?.getPointer(this), pszPort?.getPointer(this), pdm?.getPointer(this)) }

fun CreateMetaFileA(pszFile: CPointer<*>?): COpaquePointer? = proc(procs, 32, "GDI32.dll", "CreateMetaFileA").toCPointer<CFunction<(Long) -> Long>>()!!(address(pszFile)).toCPointer<COpaque>()

fun CreateMetaFileA(pszFile: CValuesRef<*>?): COpaquePointer? = memScoped { CreateMetaFileA(pszFile?.getPointer(this)) }

fun CreateMetaFileW(pszFile: CPointer<*>?): COpaquePointer? = proc(procs, 33, "GDI32.dll", "CreateMetaFileW").toCPointer<CFunction<(Long) -> Long>>()!!(address(pszFile)).toCPointer<COpaque>()

fun CreateMetaFileW(pszFile: CValuesRef<*>?): COpaquePointer? = memScoped { CreateMetaFileW(pszFile?.getPointer(this)) }

fun CreatePalette(plpal: CPointer<*>?): COpaquePointer? = proc(procs, 34, "GDI32.dll", "CreatePalette").toCPointer<CFunction<(Long) -> Long>>()!!(address(plpal)).toCPointer<COpaque>()

fun CreatePalette(plpal: CValuesRef<*>?): COpaquePointer? = memScoped { CreatePalette(plpal?.getPointer(this)) }

fun CreatePen(iStyle: Int, cWidth: Int, color: UInt): COpaquePointer? = proc(procs, 35, "GDI32.dll", "CreatePen").toCPointer<CFunction<(Int, Int, Int) -> Long>>()!!(iStyle, cWidth, color.toInt()).toCPointer<COpaque>()

fun CreatePenIndirect(plpen: CPointer<*>?): COpaquePointer? = proc(procs, 36, "GDI32.dll", "CreatePenIndirect").toCPointer<CFunction<(Long) -> Long>>()!!(address(plpen)).toCPointer<COpaque>()

fun CreatePenIndirect(plpen: CValuesRef<*>?): COpaquePointer? = memScoped { CreatePenIndirect(plpen?.getPointer(this)) }

fun CreatePolyPolygonRgn(pptl: CPointer<*>?, pc: CPointer<*>?, cPoly: Int, iMode: Int): COpaquePointer? = proc(procs, 37, "GDI32.dll", "CreatePolyPolygonRgn").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(address(pptl), address(pc), cPoly, iMode).toCPointer<COpaque>()

fun CreatePolyPolygonRgn(pptl: CValuesRef<*>?, pc: CValuesRef<*>?, cPoly: Int, iMode: Int): COpaquePointer? = memScoped { CreatePolyPolygonRgn(pptl?.getPointer(this), pc?.getPointer(this), cPoly, iMode) }

fun CreatePatternBrush(hbm: CPointer<*>?): COpaquePointer? = proc(procs, 38, "GDI32.dll", "CreatePatternBrush").toCPointer<CFunction<(Long) -> Long>>()!!(address(hbm)).toCPointer<COpaque>()

fun CreatePatternBrush(hbm: CValuesRef<*>?): COpaquePointer? = memScoped { CreatePatternBrush(hbm?.getPointer(this)) }

fun CreateRectRgn(x1: Int, y1: Int, x2: Int, y2: Int): COpaquePointer? = proc(procs, 39, "GDI32.dll", "CreateRectRgn").toCPointer<CFunction<(Int, Int, Int, Int) -> Long>>()!!(x1, y1, x2, y2).toCPointer<COpaque>()

fun CreateRectRgnIndirect(lprect: CPointer<*>?): COpaquePointer? = proc(procs, 40, "GDI32.dll", "CreateRectRgnIndirect").toCPointer<CFunction<(Long) -> Long>>()!!(address(lprect)).toCPointer<COpaque>()

fun CreateRectRgnIndirect(lprect: CValuesRef<*>?): COpaquePointer? = memScoped { CreateRectRgnIndirect(lprect?.getPointer(this)) }

fun CreateRoundRectRgn(x1: Int, y1: Int, x2: Int, y2: Int, w: Int, h: Int): COpaquePointer? = proc(procs, 41, "GDI32.dll", "CreateRoundRectRgn").toCPointer<CFunction<(Int, Int, Int, Int, Int, Int) -> Long>>()!!(x1, y1, x2, y2, w, h).toCPointer<COpaque>()

fun CreateScalableFontResourceA(fdwHidden: UInt, lpszFont: CPointer<*>?, lpszFile: CPointer<*>?, lpszPath: CPointer<*>?): Int = proc(procs, 42, "GDI32.dll", "CreateScalableFontResourceA").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(fdwHidden.toInt(), address(lpszFont), address(lpszFile), address(lpszPath))

fun CreateScalableFontResourceA(fdwHidden: UInt, lpszFont: CValuesRef<*>?, lpszFile: CValuesRef<*>?, lpszPath: CValuesRef<*>?): Int = memScoped { CreateScalableFontResourceA(fdwHidden, lpszFont?.getPointer(this), lpszFile?.getPointer(this), lpszPath?.getPointer(this)) }

fun CreateScalableFontResourceW(fdwHidden: UInt, lpszFont: CPointer<*>?, lpszFile: CPointer<*>?, lpszPath: CPointer<*>?): Int = proc(procs, 43, "GDI32.dll", "CreateScalableFontResourceW").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(fdwHidden.toInt(), address(lpszFont), address(lpszFile), address(lpszPath))

fun CreateScalableFontResourceW(fdwHidden: UInt, lpszFont: CValuesRef<*>?, lpszFile: CValuesRef<*>?, lpszPath: CValuesRef<*>?): Int = memScoped { CreateScalableFontResourceW(fdwHidden, lpszFont?.getPointer(this), lpszFile?.getPointer(this), lpszPath?.getPointer(this)) }

fun CreateSolidBrush(color: UInt): COpaquePointer? = proc(procs, 44, "GDI32.dll", "CreateSolidBrush").toCPointer<CFunction<(Int) -> Long>>()!!(color.toInt()).toCPointer<COpaque>()

fun DeleteDC(hdc: CPointer<*>?): Int = proc(procs, 45, "GDI32.dll", "DeleteDC").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun DeleteDC(hdc: CValuesRef<*>?): Int = memScoped { DeleteDC(hdc?.getPointer(this)) }

fun DeleteMetaFile(hmf: CPointer<*>?): Int = proc(procs, 46, "GDI32.dll", "DeleteMetaFile").toCPointer<CFunction<(Long) -> Int>>()!!(address(hmf))

fun DeleteMetaFile(hmf: CValuesRef<*>?): Int = memScoped { DeleteMetaFile(hmf?.getPointer(this)) }

fun DeleteObject(ho: CPointer<*>?): Int = proc(procs, 47, "GDI32.dll", "DeleteObject").toCPointer<CFunction<(Long) -> Int>>()!!(address(ho))

fun DeleteObject(ho: CValuesRef<*>?): Int = memScoped { DeleteObject(ho?.getPointer(this)) }

fun DrawEscape(hdc: CPointer<*>?, iEscape: Int, cjIn: Int, lpIn: CPointer<*>?): Int = proc(procs, 48, "GDI32.dll", "DrawEscape").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), iEscape, cjIn, address(lpIn))

fun DrawEscape(hdc: CValuesRef<*>?, iEscape: Int, cjIn: Int, lpIn: CValuesRef<*>?): Int = memScoped { DrawEscape(hdc?.getPointer(this), iEscape, cjIn, lpIn?.getPointer(this)) }

fun Ellipse(hdc: CPointer<*>?, left: Int, top: Int, right: Int, bottom: Int): Int = proc(procs, 49, "GDI32.dll", "Ellipse").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(hdc), left, top, right, bottom)

fun Ellipse(hdc: CValuesRef<*>?, left: Int, top: Int, right: Int, bottom: Int): Int = memScoped { Ellipse(hdc?.getPointer(this), left, top, right, bottom) }

fun EnumFontFamiliesExA(hdc: CPointer<*>?, lpLogfont: CPointer<*>?, lpProc: CPointer<*>?, lParam: Long, dwFlags: UInt): Int = proc(procs, 50, "GDI32.dll", "EnumFontFamiliesExA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hdc), address(lpLogfont), address(lpProc), lParam, dwFlags.toInt())

fun EnumFontFamiliesExA(hdc: CValuesRef<*>?, lpLogfont: CValuesRef<*>?, lpProc: CValuesRef<*>?, lParam: Long, dwFlags: UInt): Int = memScoped { EnumFontFamiliesExA(hdc?.getPointer(this), lpLogfont?.getPointer(this), lpProc?.getPointer(this), lParam, dwFlags) }

fun EnumFontFamiliesExW(hdc: CPointer<*>?, lpLogfont: CPointer<*>?, lpProc: CPointer<*>?, lParam: Long, dwFlags: UInt): Int = proc(procs, 51, "GDI32.dll", "EnumFontFamiliesExW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(hdc), address(lpLogfont), address(lpProc), lParam, dwFlags.toInt())

fun EnumFontFamiliesExW(hdc: CValuesRef<*>?, lpLogfont: CValuesRef<*>?, lpProc: CValuesRef<*>?, lParam: Long, dwFlags: UInt): Int = memScoped { EnumFontFamiliesExW(hdc?.getPointer(this), lpLogfont?.getPointer(this), lpProc?.getPointer(this), lParam, dwFlags) }

fun EnumFontFamiliesA(hdc: CPointer<*>?, lpLogfont: CPointer<*>?, lpProc: CPointer<*>?, lParam: Long): Int = proc(procs, 52, "GDI32.dll", "EnumFontFamiliesA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hdc), address(lpLogfont), address(lpProc), lParam)

fun EnumFontFamiliesA(hdc: CValuesRef<*>?, lpLogfont: CValuesRef<*>?, lpProc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumFontFamiliesA(hdc?.getPointer(this), lpLogfont?.getPointer(this), lpProc?.getPointer(this), lParam) }

fun EnumFontFamiliesW(hdc: CPointer<*>?, lpLogfont: CPointer<*>?, lpProc: CPointer<*>?, lParam: Long): Int = proc(procs, 53, "GDI32.dll", "EnumFontFamiliesW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hdc), address(lpLogfont), address(lpProc), lParam)

fun EnumFontFamiliesW(hdc: CValuesRef<*>?, lpLogfont: CValuesRef<*>?, lpProc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumFontFamiliesW(hdc?.getPointer(this), lpLogfont?.getPointer(this), lpProc?.getPointer(this), lParam) }

fun EnumFontsA(hdc: CPointer<*>?, lpLogfont: CPointer<*>?, lpProc: CPointer<*>?, lParam: Long): Int = proc(procs, 54, "GDI32.dll", "EnumFontsA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hdc), address(lpLogfont), address(lpProc), lParam)

fun EnumFontsA(hdc: CValuesRef<*>?, lpLogfont: CValuesRef<*>?, lpProc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumFontsA(hdc?.getPointer(this), lpLogfont?.getPointer(this), lpProc?.getPointer(this), lParam) }

fun EnumFontsW(hdc: CPointer<*>?, lpLogfont: CPointer<*>?, lpProc: CPointer<*>?, lParam: Long): Int = proc(procs, 55, "GDI32.dll", "EnumFontsW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hdc), address(lpLogfont), address(lpProc), lParam)

fun EnumFontsW(hdc: CValuesRef<*>?, lpLogfont: CValuesRef<*>?, lpProc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumFontsW(hdc?.getPointer(this), lpLogfont?.getPointer(this), lpProc?.getPointer(this), lParam) }

fun EnumObjects(hdc: CPointer<*>?, nType: Int, lpFunc: CPointer<*>?, lParam: Long): Int = proc(procs, 56, "GDI32.dll", "EnumObjects").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hdc), nType, address(lpFunc), lParam)

fun EnumObjects(hdc: CValuesRef<*>?, nType: Int, lpFunc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumObjects(hdc?.getPointer(this), nType, lpFunc?.getPointer(this), lParam) }

fun EqualRgn(hrgn1: CPointer<*>?, hrgn2: CPointer<*>?): Int = proc(procs, 57, "GDI32.dll", "EqualRgn").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hrgn1), address(hrgn2))

fun EqualRgn(hrgn1: CValuesRef<*>?, hrgn2: CValuesRef<*>?): Int = memScoped { EqualRgn(hrgn1?.getPointer(this), hrgn2?.getPointer(this)) }

fun ExcludeClipRect(hdc: CPointer<*>?, left: Int, top: Int, right: Int, bottom: Int): Int = proc(procs, 58, "GDI32.dll", "ExcludeClipRect").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(hdc), left, top, right, bottom)

fun ExcludeClipRect(hdc: CValuesRef<*>?, left: Int, top: Int, right: Int, bottom: Int): Int = memScoped { ExcludeClipRect(hdc?.getPointer(this), left, top, right, bottom) }

fun ExtCreateRegion(lpx: CPointer<*>?, nCount: UInt, lpData: CPointer<*>?): COpaquePointer? = proc(procs, 59, "GDI32.dll", "ExtCreateRegion").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(lpx), nCount.toInt(), address(lpData)).toCPointer<COpaque>()

fun ExtCreateRegion(lpx: CValuesRef<*>?, nCount: UInt, lpData: CValuesRef<*>?): COpaquePointer? = memScoped { ExtCreateRegion(lpx?.getPointer(this), nCount, lpData?.getPointer(this)) }

fun ExtFloodFill(hdc: CPointer<*>?, x: Int, y: Int, color: UInt, type: UInt): Int = proc(procs, 60, "GDI32.dll", "ExtFloodFill").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(hdc), x, y, color.toInt(), type.toInt())

fun ExtFloodFill(hdc: CValuesRef<*>?, x: Int, y: Int, color: UInt, type: UInt): Int = memScoped { ExtFloodFill(hdc?.getPointer(this), x, y, color, type) }

fun FillRgn(hdc: CPointer<*>?, hrgn: CPointer<*>?, hbr: CPointer<*>?): Int = proc(procs, 61, "GDI32.dll", "FillRgn").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hdc), address(hrgn), address(hbr))

fun FillRgn(hdc: CValuesRef<*>?, hrgn: CValuesRef<*>?, hbr: CValuesRef<*>?): Int = memScoped { FillRgn(hdc?.getPointer(this), hrgn?.getPointer(this), hbr?.getPointer(this)) }

fun FloodFill(hdc: CPointer<*>?, x: Int, y: Int, color: UInt): Int = proc(procs, 62, "GDI32.dll", "FloodFill").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(hdc), x, y, color.toInt())

fun FloodFill(hdc: CValuesRef<*>?, x: Int, y: Int, color: UInt): Int = memScoped { FloodFill(hdc?.getPointer(this), x, y, color) }

fun FrameRgn(hdc: CPointer<*>?, hrgn: CPointer<*>?, hbr: CPointer<*>?, w: Int, h: Int): Int = proc(procs, 63, "GDI32.dll", "FrameRgn").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(hdc), address(hrgn), address(hbr), w, h)

fun FrameRgn(hdc: CValuesRef<*>?, hrgn: CValuesRef<*>?, hbr: CValuesRef<*>?, w: Int, h: Int): Int = memScoped { FrameRgn(hdc?.getPointer(this), hrgn?.getPointer(this), hbr?.getPointer(this), w, h) }

fun GetROP2(hdc: CPointer<*>?): Int = proc(procs, 64, "GDI32.dll", "GetROP2").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun GetROP2(hdc: CValuesRef<*>?): Int = memScoped { GetROP2(hdc?.getPointer(this)) }

fun GetAspectRatioFilterEx(hdc: CPointer<*>?, lpsize: CPointer<*>?): Int = proc(procs, 65, "GDI32.dll", "GetAspectRatioFilterEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lpsize))

fun GetAspectRatioFilterEx(hdc: CValuesRef<*>?, lpsize: CValuesRef<*>?): Int = memScoped { GetAspectRatioFilterEx(hdc?.getPointer(this), lpsize?.getPointer(this)) }

fun GetBkColor(hdc: CPointer<*>?): UInt = proc(procs, 66, "GDI32.dll", "GetBkColor").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc)).toUInt()

fun GetBkColor(hdc: CValuesRef<*>?): UInt = memScoped { GetBkColor(hdc?.getPointer(this)) }

fun GetDCBrushColor(hdc: CPointer<*>?): UInt = proc(procs, 67, "GDI32.dll", "GetDCBrushColor").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc)).toUInt()

fun GetDCBrushColor(hdc: CValuesRef<*>?): UInt = memScoped { GetDCBrushColor(hdc?.getPointer(this)) }

fun GetDCPenColor(hdc: CPointer<*>?): UInt = proc(procs, 68, "GDI32.dll", "GetDCPenColor").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc)).toUInt()

fun GetDCPenColor(hdc: CValuesRef<*>?): UInt = memScoped { GetDCPenColor(hdc?.getPointer(this)) }

fun GetBkMode(hdc: CPointer<*>?): Int = proc(procs, 69, "GDI32.dll", "GetBkMode").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun GetBkMode(hdc: CValuesRef<*>?): Int = memScoped { GetBkMode(hdc?.getPointer(this)) }

fun GetBitmapBits(hbit: CPointer<*>?, cb: Int, lpvBits: CPointer<*>?): Int = proc(procs, 70, "GDI32.dll", "GetBitmapBits").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hbit), cb, address(lpvBits))

fun GetBitmapBits(hbit: CValuesRef<*>?, cb: Int, lpvBits: CValuesRef<*>?): Int = memScoped { GetBitmapBits(hbit?.getPointer(this), cb, lpvBits?.getPointer(this)) }

fun GetBitmapDimensionEx(hbit: CPointer<*>?, lpsize: CPointer<*>?): Int = proc(procs, 71, "GDI32.dll", "GetBitmapDimensionEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hbit), address(lpsize))

fun GetBitmapDimensionEx(hbit: CValuesRef<*>?, lpsize: CValuesRef<*>?): Int = memScoped { GetBitmapDimensionEx(hbit?.getPointer(this), lpsize?.getPointer(this)) }

fun GetBoundsRect(hdc: CPointer<*>?, lprect: CPointer<*>?, flags: UInt): UInt = proc(procs, 72, "GDI32.dll", "GetBoundsRect").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hdc), address(lprect), flags.toInt()).toUInt()

fun GetBoundsRect(hdc: CValuesRef<*>?, lprect: CValuesRef<*>?, flags: UInt): UInt = memScoped { GetBoundsRect(hdc?.getPointer(this), lprect?.getPointer(this), flags) }

fun GetBrushOrgEx(hdc: CPointer<*>?, lppt: CPointer<*>?): Int = proc(procs, 73, "GDI32.dll", "GetBrushOrgEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lppt))

fun GetBrushOrgEx(hdc: CValuesRef<*>?, lppt: CValuesRef<*>?): Int = memScoped { GetBrushOrgEx(hdc?.getPointer(this), lppt?.getPointer(this)) }

fun GetCharWidthA(hdc: CPointer<*>?, iFirst: UInt, iLast: UInt, lpBuffer: CPointer<*>?): Int = proc(procs, 74, "GDI32.dll", "GetCharWidthA").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), iFirst.toInt(), iLast.toInt(), address(lpBuffer))

fun GetCharWidthA(hdc: CValuesRef<*>?, iFirst: UInt, iLast: UInt, lpBuffer: CValuesRef<*>?): Int = memScoped { GetCharWidthA(hdc?.getPointer(this), iFirst, iLast, lpBuffer?.getPointer(this)) }

fun GetCharWidthW(hdc: CPointer<*>?, iFirst: UInt, iLast: UInt, lpBuffer: CPointer<*>?): Int = proc(procs, 75, "GDI32.dll", "GetCharWidthW").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), iFirst.toInt(), iLast.toInt(), address(lpBuffer))

fun GetCharWidthW(hdc: CValuesRef<*>?, iFirst: UInt, iLast: UInt, lpBuffer: CValuesRef<*>?): Int = memScoped { GetCharWidthW(hdc?.getPointer(this), iFirst, iLast, lpBuffer?.getPointer(this)) }

fun GetCharWidth32A(hdc: CPointer<*>?, iFirst: UInt, iLast: UInt, lpBuffer: CPointer<*>?): Int = proc(procs, 76, "GDI32.dll", "GetCharWidth32A").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), iFirst.toInt(), iLast.toInt(), address(lpBuffer))

fun GetCharWidth32A(hdc: CValuesRef<*>?, iFirst: UInt, iLast: UInt, lpBuffer: CValuesRef<*>?): Int = memScoped { GetCharWidth32A(hdc?.getPointer(this), iFirst, iLast, lpBuffer?.getPointer(this)) }

fun GetCharWidth32W(hdc: CPointer<*>?, iFirst: UInt, iLast: UInt, lpBuffer: CPointer<*>?): Int = proc(procs, 77, "GDI32.dll", "GetCharWidth32W").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), iFirst.toInt(), iLast.toInt(), address(lpBuffer))

fun GetCharWidth32W(hdc: CValuesRef<*>?, iFirst: UInt, iLast: UInt, lpBuffer: CValuesRef<*>?): Int = memScoped { GetCharWidth32W(hdc?.getPointer(this), iFirst, iLast, lpBuffer?.getPointer(this)) }

fun GetCharWidthFloatA(hdc: CPointer<*>?, iFirst: UInt, iLast: UInt, lpBuffer: CPointer<*>?): Int = proc(procs, 78, "GDI32.dll", "GetCharWidthFloatA").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), iFirst.toInt(), iLast.toInt(), address(lpBuffer))

fun GetCharWidthFloatA(hdc: CValuesRef<*>?, iFirst: UInt, iLast: UInt, lpBuffer: CValuesRef<*>?): Int = memScoped { GetCharWidthFloatA(hdc?.getPointer(this), iFirst, iLast, lpBuffer?.getPointer(this)) }

fun GetCharWidthFloatW(hdc: CPointer<*>?, iFirst: UInt, iLast: UInt, lpBuffer: CPointer<*>?): Int = proc(procs, 79, "GDI32.dll", "GetCharWidthFloatW").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), iFirst.toInt(), iLast.toInt(), address(lpBuffer))

fun GetCharWidthFloatW(hdc: CValuesRef<*>?, iFirst: UInt, iLast: UInt, lpBuffer: CValuesRef<*>?): Int = memScoped { GetCharWidthFloatW(hdc?.getPointer(this), iFirst, iLast, lpBuffer?.getPointer(this)) }

fun GetCharABCWidthsA(hdc: CPointer<*>?, wFirst: UInt, wLast: UInt, lpABC: CPointer<*>?): Int = proc(procs, 80, "GDI32.dll", "GetCharABCWidthsA").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), wFirst.toInt(), wLast.toInt(), address(lpABC))

fun GetCharABCWidthsA(hdc: CValuesRef<*>?, wFirst: UInt, wLast: UInt, lpABC: CValuesRef<*>?): Int = memScoped { GetCharABCWidthsA(hdc?.getPointer(this), wFirst, wLast, lpABC?.getPointer(this)) }

fun GetCharABCWidthsW(hdc: CPointer<*>?, wFirst: UInt, wLast: UInt, lpABC: CPointer<*>?): Int = proc(procs, 81, "GDI32.dll", "GetCharABCWidthsW").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), wFirst.toInt(), wLast.toInt(), address(lpABC))

fun GetCharABCWidthsW(hdc: CValuesRef<*>?, wFirst: UInt, wLast: UInt, lpABC: CValuesRef<*>?): Int = memScoped { GetCharABCWidthsW(hdc?.getPointer(this), wFirst, wLast, lpABC?.getPointer(this)) }

fun GetCharABCWidthsFloatA(hdc: CPointer<*>?, iFirst: UInt, iLast: UInt, lpABC: CPointer<*>?): Int = proc(procs, 82, "GDI32.dll", "GetCharABCWidthsFloatA").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), iFirst.toInt(), iLast.toInt(), address(lpABC))

fun GetCharABCWidthsFloatA(hdc: CValuesRef<*>?, iFirst: UInt, iLast: UInt, lpABC: CValuesRef<*>?): Int = memScoped { GetCharABCWidthsFloatA(hdc?.getPointer(this), iFirst, iLast, lpABC?.getPointer(this)) }

fun GetCharABCWidthsFloatW(hdc: CPointer<*>?, iFirst: UInt, iLast: UInt, lpABC: CPointer<*>?): Int = proc(procs, 83, "GDI32.dll", "GetCharABCWidthsFloatW").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), iFirst.toInt(), iLast.toInt(), address(lpABC))

fun GetCharABCWidthsFloatW(hdc: CValuesRef<*>?, iFirst: UInt, iLast: UInt, lpABC: CValuesRef<*>?): Int = memScoped { GetCharABCWidthsFloatW(hdc?.getPointer(this), iFirst, iLast, lpABC?.getPointer(this)) }

fun GetClipBox(hdc: CPointer<*>?, lprect: CPointer<*>?): Int = proc(procs, 84, "GDI32.dll", "GetClipBox").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lprect))

fun GetClipBox(hdc: CValuesRef<*>?, lprect: CValuesRef<*>?): Int = memScoped { GetClipBox(hdc?.getPointer(this), lprect?.getPointer(this)) }

fun GetClipRgn(hdc: CPointer<*>?, hrgn: CPointer<*>?): Int = proc(procs, 85, "GDI32.dll", "GetClipRgn").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(hrgn))

fun GetClipRgn(hdc: CValuesRef<*>?, hrgn: CValuesRef<*>?): Int = memScoped { GetClipRgn(hdc?.getPointer(this), hrgn?.getPointer(this)) }

fun GetMetaRgn(hdc: CPointer<*>?, hrgn: CPointer<*>?): Int = proc(procs, 86, "GDI32.dll", "GetMetaRgn").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(hrgn))

fun GetMetaRgn(hdc: CValuesRef<*>?, hrgn: CValuesRef<*>?): Int = memScoped { GetMetaRgn(hdc?.getPointer(this), hrgn?.getPointer(this)) }

fun GetCurrentObject(hdc: CPointer<*>?, type: UInt): COpaquePointer? = proc(procs, 87, "GDI32.dll", "GetCurrentObject").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hdc), type.toInt()).toCPointer<COpaque>()

fun GetCurrentObject(hdc: CValuesRef<*>?, type: UInt): COpaquePointer? = memScoped { GetCurrentObject(hdc?.getPointer(this), type) }

fun GetCurrentPositionEx(hdc: CPointer<*>?, lppt: CPointer<*>?): Int = proc(procs, 88, "GDI32.dll", "GetCurrentPositionEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lppt))

fun GetCurrentPositionEx(hdc: CValuesRef<*>?, lppt: CValuesRef<*>?): Int = memScoped { GetCurrentPositionEx(hdc?.getPointer(this), lppt?.getPointer(this)) }

fun GetDeviceCaps(hdc: CPointer<*>?, index: Int): Int = proc(procs, 89, "GDI32.dll", "GetDeviceCaps").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), index)

fun GetDeviceCaps(hdc: CValuesRef<*>?, index: Int): Int = memScoped { GetDeviceCaps(hdc?.getPointer(this), index) }

fun GetDIBits(hdc: CPointer<*>?, hbm: CPointer<*>?, start: UInt, cLines: UInt, lpvBits: CPointer<*>?, lpbmi: CPointer<*>?, usage: UInt): Int = proc(procs, 90, "GDI32.dll", "GetDIBits").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Int) -> Int>>()!!(address(hdc), address(hbm), start.toInt(), cLines.toInt(), address(lpvBits), address(lpbmi), usage.toInt())

fun GetDIBits(hdc: CValuesRef<*>?, hbm: CValuesRef<*>?, start: UInt, cLines: UInt, lpvBits: CValuesRef<*>?, lpbmi: CValuesRef<*>?, usage: UInt): Int = memScoped { GetDIBits(hdc?.getPointer(this), hbm?.getPointer(this), start, cLines, lpvBits?.getPointer(this), lpbmi?.getPointer(this), usage) }

fun GetFontData(hdc: CPointer<*>?, dwTable: UInt, dwOffset: UInt, pvBuffer: CPointer<*>?, cjBuffer: UInt): UInt = proc(procs, 91, "GDI32.dll", "GetFontData").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(hdc), dwTable.toInt(), dwOffset.toInt(), address(pvBuffer), cjBuffer.toInt()).toUInt()

fun GetFontData(hdc: CValuesRef<*>?, dwTable: UInt, dwOffset: UInt, pvBuffer: CValuesRef<*>?, cjBuffer: UInt): UInt = memScoped { GetFontData(hdc?.getPointer(this), dwTable, dwOffset, pvBuffer?.getPointer(this), cjBuffer) }

fun GetGlyphOutlineA(hdc: CPointer<*>?, uChar: UInt, fuFormat: UInt, lpgm: CPointer<*>?, cjBuffer: UInt, pvBuffer: CPointer<*>?, lpmat2: CPointer<*>?): UInt = proc(procs, 92, "GDI32.dll", "GetGlyphOutlineA").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(hdc), uChar.toInt(), fuFormat.toInt(), address(lpgm), cjBuffer.toInt(), address(pvBuffer), address(lpmat2)).toUInt()

fun GetGlyphOutlineA(hdc: CValuesRef<*>?, uChar: UInt, fuFormat: UInt, lpgm: CValuesRef<*>?, cjBuffer: UInt, pvBuffer: CValuesRef<*>?, lpmat2: CValuesRef<*>?): UInt = memScoped { GetGlyphOutlineA(hdc?.getPointer(this), uChar, fuFormat, lpgm?.getPointer(this), cjBuffer, pvBuffer?.getPointer(this), lpmat2?.getPointer(this)) }

fun GetGlyphOutlineW(hdc: CPointer<*>?, uChar: UInt, fuFormat: UInt, lpgm: CPointer<*>?, cjBuffer: UInt, pvBuffer: CPointer<*>?, lpmat2: CPointer<*>?): UInt = proc(procs, 93, "GDI32.dll", "GetGlyphOutlineW").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(hdc), uChar.toInt(), fuFormat.toInt(), address(lpgm), cjBuffer.toInt(), address(pvBuffer), address(lpmat2)).toUInt()

fun GetGlyphOutlineW(hdc: CValuesRef<*>?, uChar: UInt, fuFormat: UInt, lpgm: CValuesRef<*>?, cjBuffer: UInt, pvBuffer: CValuesRef<*>?, lpmat2: CValuesRef<*>?): UInt = memScoped { GetGlyphOutlineW(hdc?.getPointer(this), uChar, fuFormat, lpgm?.getPointer(this), cjBuffer, pvBuffer?.getPointer(this), lpmat2?.getPointer(this)) }

fun GetGraphicsMode(hdc: CPointer<*>?): Int = proc(procs, 94, "GDI32.dll", "GetGraphicsMode").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun GetGraphicsMode(hdc: CValuesRef<*>?): Int = memScoped { GetGraphicsMode(hdc?.getPointer(this)) }

fun GetMapMode(hdc: CPointer<*>?): Int = proc(procs, 95, "GDI32.dll", "GetMapMode").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun GetMapMode(hdc: CValuesRef<*>?): Int = memScoped { GetMapMode(hdc?.getPointer(this)) }

fun GetMetaFileBitsEx(hMF: CPointer<*>?, cbBuffer: UInt, lpData: CPointer<*>?): UInt = proc(procs, 96, "GDI32.dll", "GetMetaFileBitsEx").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hMF), cbBuffer.toInt(), address(lpData)).toUInt()

fun GetMetaFileBitsEx(hMF: CValuesRef<*>?, cbBuffer: UInt, lpData: CValuesRef<*>?): UInt = memScoped { GetMetaFileBitsEx(hMF?.getPointer(this), cbBuffer, lpData?.getPointer(this)) }

fun GetMetaFileA(lpName: CPointer<*>?): COpaquePointer? = proc(procs, 97, "GDI32.dll", "GetMetaFileA").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpName)).toCPointer<COpaque>()

fun GetMetaFileA(lpName: CValuesRef<*>?): COpaquePointer? = memScoped { GetMetaFileA(lpName?.getPointer(this)) }

fun GetMetaFileW(lpName: CPointer<*>?): COpaquePointer? = proc(procs, 98, "GDI32.dll", "GetMetaFileW").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpName)).toCPointer<COpaque>()

fun GetMetaFileW(lpName: CValuesRef<*>?): COpaquePointer? = memScoped { GetMetaFileW(lpName?.getPointer(this)) }

fun GetNearestColor(hdc: CPointer<*>?, color: UInt): UInt = proc(procs, 99, "GDI32.dll", "GetNearestColor").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), color.toInt()).toUInt()

fun GetNearestColor(hdc: CValuesRef<*>?, color: UInt): UInt = memScoped { GetNearestColor(hdc?.getPointer(this), color) }

fun GetNearestPaletteIndex(h: CPointer<*>?, color: UInt): UInt = proc(procs, 100, "GDI32.dll", "GetNearestPaletteIndex").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(h), color.toInt()).toUInt()

fun GetNearestPaletteIndex(h: CValuesRef<*>?, color: UInt): UInt = memScoped { GetNearestPaletteIndex(h?.getPointer(this), color) }

fun GetObjectType(h: CPointer<*>?): UInt = proc(procs, 101, "GDI32.dll", "GetObjectType").toCPointer<CFunction<(Long) -> Int>>()!!(address(h)).toUInt()

fun GetObjectType(h: CValuesRef<*>?): UInt = memScoped { GetObjectType(h?.getPointer(this)) }

fun GetOutlineTextMetricsA(hdc: CPointer<*>?, cjCopy: UInt, potm: CPointer<*>?): UInt = proc(procs, 102, "GDI32.dll", "GetOutlineTextMetricsA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hdc), cjCopy.toInt(), address(potm)).toUInt()

fun GetOutlineTextMetricsA(hdc: CValuesRef<*>?, cjCopy: UInt, potm: CValuesRef<*>?): UInt = memScoped { GetOutlineTextMetricsA(hdc?.getPointer(this), cjCopy, potm?.getPointer(this)) }

fun GetOutlineTextMetricsW(hdc: CPointer<*>?, cjCopy: UInt, potm: CPointer<*>?): UInt = proc(procs, 103, "GDI32.dll", "GetOutlineTextMetricsW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hdc), cjCopy.toInt(), address(potm)).toUInt()

fun GetOutlineTextMetricsW(hdc: CValuesRef<*>?, cjCopy: UInt, potm: CValuesRef<*>?): UInt = memScoped { GetOutlineTextMetricsW(hdc?.getPointer(this), cjCopy, potm?.getPointer(this)) }

fun GetPaletteEntries(hpal: CPointer<*>?, iStart: UInt, cEntries: UInt, pPalEntries: CPointer<*>?): UInt = proc(procs, 104, "GDI32.dll", "GetPaletteEntries").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hpal), iStart.toInt(), cEntries.toInt(), address(pPalEntries)).toUInt()

fun GetPaletteEntries(hpal: CValuesRef<*>?, iStart: UInt, cEntries: UInt, pPalEntries: CValuesRef<*>?): UInt = memScoped { GetPaletteEntries(hpal?.getPointer(this), iStart, cEntries, pPalEntries?.getPointer(this)) }

fun GetPixel(hdc: CPointer<*>?, x: Int, y: Int): UInt = proc(procs, 105, "GDI32.dll", "GetPixel").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hdc), x, y).toUInt()

fun GetPixel(hdc: CValuesRef<*>?, x: Int, y: Int): UInt = memScoped { GetPixel(hdc?.getPointer(this), x, y) }

fun GetPolyFillMode(hdc: CPointer<*>?): Int = proc(procs, 106, "GDI32.dll", "GetPolyFillMode").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun GetPolyFillMode(hdc: CValuesRef<*>?): Int = memScoped { GetPolyFillMode(hdc?.getPointer(this)) }

fun GetRasterizerCaps(lpraststat: CPointer<*>?, cjBytes: UInt): Int = proc(procs, 107, "GDI32.dll", "GetRasterizerCaps").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpraststat), cjBytes.toInt())

fun GetRasterizerCaps(lpraststat: CValuesRef<*>?, cjBytes: UInt): Int = memScoped { GetRasterizerCaps(lpraststat?.getPointer(this), cjBytes) }

fun GetRandomRgn(hdc: CPointer<*>?, hrgn: CPointer<*>?, i: Int): Int = proc(procs, 108, "GDI32.dll", "GetRandomRgn").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hdc), address(hrgn), i)

fun GetRandomRgn(hdc: CValuesRef<*>?, hrgn: CValuesRef<*>?, i: Int): Int = memScoped { GetRandomRgn(hdc?.getPointer(this), hrgn?.getPointer(this), i) }

fun GetRegionData(hrgn: CPointer<*>?, nCount: UInt, lpRgnData: CPointer<*>?): UInt = proc(procs, 109, "GDI32.dll", "GetRegionData").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hrgn), nCount.toInt(), address(lpRgnData)).toUInt()

fun GetRegionData(hrgn: CValuesRef<*>?, nCount: UInt, lpRgnData: CValuesRef<*>?): UInt = memScoped { GetRegionData(hrgn?.getPointer(this), nCount, lpRgnData?.getPointer(this)) }

fun GetRgnBox(hrgn: CPointer<*>?, lprc: CPointer<*>?): Int = proc(procs, 110, "GDI32.dll", "GetRgnBox").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hrgn), address(lprc))

fun GetRgnBox(hrgn: CValuesRef<*>?, lprc: CValuesRef<*>?): Int = memScoped { GetRgnBox(hrgn?.getPointer(this), lprc?.getPointer(this)) }

fun GetStockObject(i: Int): COpaquePointer? = proc(procs, 111, "GDI32.dll", "GetStockObject").toCPointer<CFunction<(Int) -> Long>>()!!(i).toCPointer<COpaque>()

fun GetStretchBltMode(hdc: CPointer<*>?): Int = proc(procs, 112, "GDI32.dll", "GetStretchBltMode").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun GetStretchBltMode(hdc: CValuesRef<*>?): Int = memScoped { GetStretchBltMode(hdc?.getPointer(this)) }

fun GetSystemPaletteEntries(hdc: CPointer<*>?, iStart: UInt, cEntries: UInt, pPalEntries: CPointer<*>?): UInt = proc(procs, 113, "GDI32.dll", "GetSystemPaletteEntries").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), iStart.toInt(), cEntries.toInt(), address(pPalEntries)).toUInt()

fun GetSystemPaletteEntries(hdc: CValuesRef<*>?, iStart: UInt, cEntries: UInt, pPalEntries: CValuesRef<*>?): UInt = memScoped { GetSystemPaletteEntries(hdc?.getPointer(this), iStart, cEntries, pPalEntries?.getPointer(this)) }

fun GetSystemPaletteUse(hdc: CPointer<*>?): UInt = proc(procs, 114, "GDI32.dll", "GetSystemPaletteUse").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc)).toUInt()

fun GetSystemPaletteUse(hdc: CValuesRef<*>?): UInt = memScoped { GetSystemPaletteUse(hdc?.getPointer(this)) }

fun GetTextCharacterExtra(hdc: CPointer<*>?): Int = proc(procs, 115, "GDI32.dll", "GetTextCharacterExtra").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun GetTextCharacterExtra(hdc: CValuesRef<*>?): Int = memScoped { GetTextCharacterExtra(hdc?.getPointer(this)) }

fun GetTextAlign(hdc: CPointer<*>?): UInt = proc(procs, 116, "GDI32.dll", "GetTextAlign").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc)).toUInt()

fun GetTextAlign(hdc: CValuesRef<*>?): UInt = memScoped { GetTextAlign(hdc?.getPointer(this)) }

fun GetTextColor(hdc: CPointer<*>?): UInt = proc(procs, 117, "GDI32.dll", "GetTextColor").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc)).toUInt()

fun GetTextColor(hdc: CValuesRef<*>?): UInt = memScoped { GetTextColor(hdc?.getPointer(this)) }

fun GetTextExtentPointA(hdc: CPointer<*>?, lpString: CPointer<*>?, c: Int, lpsz: CPointer<*>?): Int = proc(procs, 118, "GDI32.dll", "GetTextExtentPointA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hdc), address(lpString), c, address(lpsz))

fun GetTextExtentPointA(hdc: CValuesRef<*>?, lpString: CValuesRef<*>?, c: Int, lpsz: CValuesRef<*>?): Int = memScoped { GetTextExtentPointA(hdc?.getPointer(this), lpString?.getPointer(this), c, lpsz?.getPointer(this)) }

fun GetTextExtentPointW(hdc: CPointer<*>?, lpString: CPointer<*>?, c: Int, lpsz: CPointer<*>?): Int = proc(procs, 119, "GDI32.dll", "GetTextExtentPointW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hdc), address(lpString), c, address(lpsz))

fun GetTextExtentPointW(hdc: CValuesRef<*>?, lpString: CValuesRef<*>?, c: Int, lpsz: CValuesRef<*>?): Int = memScoped { GetTextExtentPointW(hdc?.getPointer(this), lpString?.getPointer(this), c, lpsz?.getPointer(this)) }

fun GetTextExtentPoint32A(hdc: CPointer<*>?, lpString: CPointer<*>?, c: Int, psizl: CPointer<*>?): Int = proc(procs, 120, "GDI32.dll", "GetTextExtentPoint32A").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hdc), address(lpString), c, address(psizl))

fun GetTextExtentPoint32A(hdc: CValuesRef<*>?, lpString: CValuesRef<*>?, c: Int, psizl: CValuesRef<*>?): Int = memScoped { GetTextExtentPoint32A(hdc?.getPointer(this), lpString?.getPointer(this), c, psizl?.getPointer(this)) }

fun GetTextExtentPoint32W(hdc: CPointer<*>?, lpString: CPointer<*>?, c: Int, psizl: CPointer<*>?): Int = proc(procs, 121, "GDI32.dll", "GetTextExtentPoint32W").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hdc), address(lpString), c, address(psizl))

fun GetTextExtentPoint32W(hdc: CValuesRef<*>?, lpString: CValuesRef<*>?, c: Int, psizl: CValuesRef<*>?): Int = memScoped { GetTextExtentPoint32W(hdc?.getPointer(this), lpString?.getPointer(this), c, psizl?.getPointer(this)) }

fun GetTextExtentExPointA(hdc: CPointer<*>?, lpszString: CPointer<*>?, cchString: Int, nMaxExtent: Int, lpnFit: CPointer<*>?, lpnDx: CPointer<*>?, lpSize: CPointer<*>?): Int = proc(procs, 122, "GDI32.dll", "GetTextExtentExPointA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(hdc), address(lpszString), cchString, nMaxExtent, address(lpnFit), address(lpnDx), address(lpSize))

fun GetTextExtentExPointA(hdc: CValuesRef<*>?, lpszString: CValuesRef<*>?, cchString: Int, nMaxExtent: Int, lpnFit: CValuesRef<*>?, lpnDx: CValuesRef<*>?, lpSize: CValuesRef<*>?): Int = memScoped { GetTextExtentExPointA(hdc?.getPointer(this), lpszString?.getPointer(this), cchString, nMaxExtent, lpnFit?.getPointer(this), lpnDx?.getPointer(this), lpSize?.getPointer(this)) }

fun GetTextExtentExPointW(hdc: CPointer<*>?, lpszString: CPointer<*>?, cchString: Int, nMaxExtent: Int, lpnFit: CPointer<*>?, lpnDx: CPointer<*>?, lpSize: CPointer<*>?): Int = proc(procs, 123, "GDI32.dll", "GetTextExtentExPointW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(hdc), address(lpszString), cchString, nMaxExtent, address(lpnFit), address(lpnDx), address(lpSize))

fun GetTextExtentExPointW(hdc: CValuesRef<*>?, lpszString: CValuesRef<*>?, cchString: Int, nMaxExtent: Int, lpnFit: CValuesRef<*>?, lpnDx: CValuesRef<*>?, lpSize: CValuesRef<*>?): Int = memScoped { GetTextExtentExPointW(hdc?.getPointer(this), lpszString?.getPointer(this), cchString, nMaxExtent, lpnFit?.getPointer(this), lpnDx?.getPointer(this), lpSize?.getPointer(this)) }

fun GetFontLanguageInfo(hdc: CPointer<*>?): UInt = proc(procs, 124, "GDI32.dll", "GetFontLanguageInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc)).toUInt()

fun GetFontLanguageInfo(hdc: CValuesRef<*>?): UInt = memScoped { GetFontLanguageInfo(hdc?.getPointer(this)) }

fun GetCharacterPlacementA(hdc: CPointer<*>?, lpString: CPointer<*>?, nCount: Int, nMexExtent: Int, lpResults: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 125, "GDI32.dll", "GetCharacterPlacementA").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(hdc), address(lpString), nCount, nMexExtent, address(lpResults), dwFlags.toInt()).toUInt()

fun GetCharacterPlacementA(hdc: CValuesRef<*>?, lpString: CValuesRef<*>?, nCount: Int, nMexExtent: Int, lpResults: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { GetCharacterPlacementA(hdc?.getPointer(this), lpString?.getPointer(this), nCount, nMexExtent, lpResults?.getPointer(this), dwFlags) }

fun GetCharacterPlacementW(hdc: CPointer<*>?, lpString: CPointer<*>?, nCount: Int, nMexExtent: Int, lpResults: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 126, "GDI32.dll", "GetCharacterPlacementW").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(hdc), address(lpString), nCount, nMexExtent, address(lpResults), dwFlags.toInt()).toUInt()

fun GetCharacterPlacementW(hdc: CValuesRef<*>?, lpString: CValuesRef<*>?, nCount: Int, nMexExtent: Int, lpResults: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { GetCharacterPlacementW(hdc?.getPointer(this), lpString?.getPointer(this), nCount, nMexExtent, lpResults?.getPointer(this), dwFlags) }

fun GetFontUnicodeRanges(hdc: CPointer<*>?, lpgs: CPointer<*>?): UInt = proc(procs, 127, "GDI32.dll", "GetFontUnicodeRanges").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lpgs)).toUInt()

fun GetFontUnicodeRanges(hdc: CValuesRef<*>?, lpgs: CValuesRef<*>?): UInt = memScoped { GetFontUnicodeRanges(hdc?.getPointer(this), lpgs?.getPointer(this)) }

fun GetGlyphIndicesA(hdc: CPointer<*>?, lpstr: CPointer<*>?, c: Int, pgi: CPointer<*>?, fl: UInt): UInt = proc(procs, 128, "GDI32.dll", "GetGlyphIndicesA").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(hdc), address(lpstr), c, address(pgi), fl.toInt()).toUInt()

fun GetGlyphIndicesA(hdc: CValuesRef<*>?, lpstr: CValuesRef<*>?, c: Int, pgi: CValuesRef<*>?, fl: UInt): UInt = memScoped { GetGlyphIndicesA(hdc?.getPointer(this), lpstr?.getPointer(this), c, pgi?.getPointer(this), fl) }

fun GetGlyphIndicesW(hdc: CPointer<*>?, lpstr: CPointer<*>?, c: Int, pgi: CPointer<*>?, fl: UInt): UInt = proc(procs, 129, "GDI32.dll", "GetGlyphIndicesW").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(hdc), address(lpstr), c, address(pgi), fl.toInt()).toUInt()

fun GetGlyphIndicesW(hdc: CValuesRef<*>?, lpstr: CValuesRef<*>?, c: Int, pgi: CValuesRef<*>?, fl: UInt): UInt = memScoped { GetGlyphIndicesW(hdc?.getPointer(this), lpstr?.getPointer(this), c, pgi?.getPointer(this), fl) }

fun GetTextExtentPointI(hdc: CPointer<*>?, pgiIn: CPointer<*>?, cgi: Int, psize: CPointer<*>?): Int = proc(procs, 130, "GDI32.dll", "GetTextExtentPointI").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hdc), address(pgiIn), cgi, address(psize))

fun GetTextExtentPointI(hdc: CValuesRef<*>?, pgiIn: CValuesRef<*>?, cgi: Int, psize: CValuesRef<*>?): Int = memScoped { GetTextExtentPointI(hdc?.getPointer(this), pgiIn?.getPointer(this), cgi, psize?.getPointer(this)) }

fun GetTextExtentExPointI(hdc: CPointer<*>?, lpwszString: CPointer<*>?, cwchString: Int, nMaxExtent: Int, lpnFit: CPointer<*>?, lpnDx: CPointer<*>?, lpSize: CPointer<*>?): Int = proc(procs, 131, "GDI32.dll", "GetTextExtentExPointI").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(hdc), address(lpwszString), cwchString, nMaxExtent, address(lpnFit), address(lpnDx), address(lpSize))

fun GetTextExtentExPointI(hdc: CValuesRef<*>?, lpwszString: CValuesRef<*>?, cwchString: Int, nMaxExtent: Int, lpnFit: CValuesRef<*>?, lpnDx: CValuesRef<*>?, lpSize: CValuesRef<*>?): Int = memScoped { GetTextExtentExPointI(hdc?.getPointer(this), lpwszString?.getPointer(this), cwchString, nMaxExtent, lpnFit?.getPointer(this), lpnDx?.getPointer(this), lpSize?.getPointer(this)) }

fun GetCharWidthI(hdc: CPointer<*>?, giFirst: UInt, cgi: UInt, pgi: CPointer<*>?, piWidths: CPointer<*>?): Int = proc(procs, 132, "GDI32.dll", "GetCharWidthI").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hdc), giFirst.toInt(), cgi.toInt(), address(pgi), address(piWidths))

fun GetCharWidthI(hdc: CValuesRef<*>?, giFirst: UInt, cgi: UInt, pgi: CValuesRef<*>?, piWidths: CValuesRef<*>?): Int = memScoped { GetCharWidthI(hdc?.getPointer(this), giFirst, cgi, pgi?.getPointer(this), piWidths?.getPointer(this)) }

fun GetCharABCWidthsI(hdc: CPointer<*>?, giFirst: UInt, cgi: UInt, pgi: CPointer<*>?, pabc: CPointer<*>?): Int = proc(procs, 133, "GDI32.dll", "GetCharABCWidthsI").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hdc), giFirst.toInt(), cgi.toInt(), address(pgi), address(pabc))

fun GetCharABCWidthsI(hdc: CValuesRef<*>?, giFirst: UInt, cgi: UInt, pgi: CValuesRef<*>?, pabc: CValuesRef<*>?): Int = memScoped { GetCharABCWidthsI(hdc?.getPointer(this), giFirst, cgi, pgi?.getPointer(this), pabc?.getPointer(this)) }

fun AddFontResourceExA(name: CPointer<*>?, fl: UInt, res: CPointer<*>?): Int = proc(procs, 134, "GDI32.dll", "AddFontResourceExA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(name), fl.toInt(), address(res))

fun AddFontResourceExA(name: CValuesRef<*>?, fl: UInt, res: CValuesRef<*>?): Int = memScoped { AddFontResourceExA(name?.getPointer(this), fl, res?.getPointer(this)) }

fun AddFontResourceExW(name: CPointer<*>?, fl: UInt, res: CPointer<*>?): Int = proc(procs, 135, "GDI32.dll", "AddFontResourceExW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(name), fl.toInt(), address(res))

fun AddFontResourceExW(name: CValuesRef<*>?, fl: UInt, res: CValuesRef<*>?): Int = memScoped { AddFontResourceExW(name?.getPointer(this), fl, res?.getPointer(this)) }

fun RemoveFontResourceExA(name: CPointer<*>?, fl: UInt, pdv: CPointer<*>?): Int = proc(procs, 136, "GDI32.dll", "RemoveFontResourceExA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(name), fl.toInt(), address(pdv))

fun RemoveFontResourceExA(name: CValuesRef<*>?, fl: UInt, pdv: CValuesRef<*>?): Int = memScoped { RemoveFontResourceExA(name?.getPointer(this), fl, pdv?.getPointer(this)) }

fun RemoveFontResourceExW(name: CPointer<*>?, fl: UInt, pdv: CPointer<*>?): Int = proc(procs, 137, "GDI32.dll", "RemoveFontResourceExW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(name), fl.toInt(), address(pdv))

fun RemoveFontResourceExW(name: CValuesRef<*>?, fl: UInt, pdv: CValuesRef<*>?): Int = memScoped { RemoveFontResourceExW(name?.getPointer(this), fl, pdv?.getPointer(this)) }

fun AddFontMemResourceEx(pFileView: CPointer<*>?, cjSize: UInt, pvResrved: CPointer<*>?, pNumFonts: CPointer<*>?): COpaquePointer? = proc(procs, 138, "GDI32.dll", "AddFontMemResourceEx").toCPointer<CFunction<(Long, Int, Long, Long) -> Long>>()!!(address(pFileView), cjSize.toInt(), address(pvResrved), address(pNumFonts)).toCPointer<COpaque>()

fun AddFontMemResourceEx(pFileView: CValuesRef<*>?, cjSize: UInt, pvResrved: CValuesRef<*>?, pNumFonts: CValuesRef<*>?): COpaquePointer? = memScoped { AddFontMemResourceEx(pFileView?.getPointer(this), cjSize, pvResrved?.getPointer(this), pNumFonts?.getPointer(this)) }

fun RemoveFontMemResourceEx(h: CPointer<*>?): Int = proc(procs, 139, "GDI32.dll", "RemoveFontMemResourceEx").toCPointer<CFunction<(Long) -> Int>>()!!(address(h))

fun RemoveFontMemResourceEx(h: CValuesRef<*>?): Int = memScoped { RemoveFontMemResourceEx(h?.getPointer(this)) }

fun CreateFontIndirectExA(param0: CPointer<*>?): COpaquePointer? = proc(procs, 140, "GDI32.dll", "CreateFontIndirectExA").toCPointer<CFunction<(Long) -> Long>>()!!(address(param0)).toCPointer<COpaque>()

fun CreateFontIndirectExA(param0: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFontIndirectExA(param0?.getPointer(this)) }

fun CreateFontIndirectExW(param0: CPointer<*>?): COpaquePointer? = proc(procs, 141, "GDI32.dll", "CreateFontIndirectExW").toCPointer<CFunction<(Long) -> Long>>()!!(address(param0)).toCPointer<COpaque>()

fun CreateFontIndirectExW(param0: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFontIndirectExW(param0?.getPointer(this)) }

fun GetViewportExtEx(hdc: CPointer<*>?, lpsize: CPointer<*>?): Int = proc(procs, 142, "GDI32.dll", "GetViewportExtEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lpsize))

fun GetViewportExtEx(hdc: CValuesRef<*>?, lpsize: CValuesRef<*>?): Int = memScoped { GetViewportExtEx(hdc?.getPointer(this), lpsize?.getPointer(this)) }

fun GetViewportOrgEx(hdc: CPointer<*>?, lppoint: CPointer<*>?): Int = proc(procs, 143, "GDI32.dll", "GetViewportOrgEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lppoint))

fun GetViewportOrgEx(hdc: CValuesRef<*>?, lppoint: CValuesRef<*>?): Int = memScoped { GetViewportOrgEx(hdc?.getPointer(this), lppoint?.getPointer(this)) }

fun GetWindowExtEx(hdc: CPointer<*>?, lpsize: CPointer<*>?): Int = proc(procs, 144, "GDI32.dll", "GetWindowExtEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lpsize))

fun GetWindowExtEx(hdc: CValuesRef<*>?, lpsize: CValuesRef<*>?): Int = memScoped { GetWindowExtEx(hdc?.getPointer(this), lpsize?.getPointer(this)) }

fun GetWindowOrgEx(hdc: CPointer<*>?, lppoint: CPointer<*>?): Int = proc(procs, 145, "GDI32.dll", "GetWindowOrgEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lppoint))

fun GetWindowOrgEx(hdc: CValuesRef<*>?, lppoint: CValuesRef<*>?): Int = memScoped { GetWindowOrgEx(hdc?.getPointer(this), lppoint?.getPointer(this)) }

fun IntersectClipRect(hdc: CPointer<*>?, left: Int, top: Int, right: Int, bottom: Int): Int = proc(procs, 146, "GDI32.dll", "IntersectClipRect").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(hdc), left, top, right, bottom)

fun IntersectClipRect(hdc: CValuesRef<*>?, left: Int, top: Int, right: Int, bottom: Int): Int = memScoped { IntersectClipRect(hdc?.getPointer(this), left, top, right, bottom) }

fun InvertRgn(hdc: CPointer<*>?, hrgn: CPointer<*>?): Int = proc(procs, 147, "GDI32.dll", "InvertRgn").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(hrgn))

fun InvertRgn(hdc: CValuesRef<*>?, hrgn: CValuesRef<*>?): Int = memScoped { InvertRgn(hdc?.getPointer(this), hrgn?.getPointer(this)) }

fun LineDDA(xStart: Int, yStart: Int, xEnd: Int, yEnd: Int, lpProc: CPointer<*>?, data: Long): Int = proc(procs, 148, "GDI32.dll", "LineDDA").toCPointer<CFunction<(Int, Int, Int, Int, Long, Long) -> Int>>()!!(xStart, yStart, xEnd, yEnd, address(lpProc), data)

fun LineDDA(xStart: Int, yStart: Int, xEnd: Int, yEnd: Int, lpProc: CValuesRef<*>?, data: Long): Int = memScoped { LineDDA(xStart, yStart, xEnd, yEnd, lpProc?.getPointer(this), data) }

fun LineTo(hdc: CPointer<*>?, x: Int, y: Int): Int = proc(procs, 149, "GDI32.dll", "LineTo").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hdc), x, y)

fun LineTo(hdc: CValuesRef<*>?, x: Int, y: Int): Int = memScoped { LineTo(hdc?.getPointer(this), x, y) }

fun MaskBlt(hdcDest: CPointer<*>?, xDest: Int, yDest: Int, width: Int, height: Int, hdcSrc: CPointer<*>?, xSrc: Int, ySrc: Int, hbmMask: CPointer<*>?, xMask: Int, yMask: Int, rop: UInt): Int = proc(procs, 150, "GDI32.dll", "MaskBlt").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Int, Int, Long, Int, Int, Int) -> Int>>()!!(address(hdcDest), xDest, yDest, width, height, address(hdcSrc), xSrc, ySrc, address(hbmMask), xMask, yMask, rop.toInt())

fun MaskBlt(hdcDest: CValuesRef<*>?, xDest: Int, yDest: Int, width: Int, height: Int, hdcSrc: CValuesRef<*>?, xSrc: Int, ySrc: Int, hbmMask: CValuesRef<*>?, xMask: Int, yMask: Int, rop: UInt): Int = memScoped { MaskBlt(hdcDest?.getPointer(this), xDest, yDest, width, height, hdcSrc?.getPointer(this), xSrc, ySrc, hbmMask?.getPointer(this), xMask, yMask, rop) }

fun PlgBlt(hdcDest: CPointer<*>?, lpPoint: CPointer<*>?, hdcSrc: CPointer<*>?, xSrc: Int, ySrc: Int, width: Int, height: Int, hbmMask: CPointer<*>?, xMask: Int, yMask: Int): Int = proc(procs, 151, "GDI32.dll", "PlgBlt").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int, Long, Int, Int) -> Int>>()!!(address(hdcDest), address(lpPoint), address(hdcSrc), xSrc, ySrc, width, height, address(hbmMask), xMask, yMask)

fun PlgBlt(hdcDest: CValuesRef<*>?, lpPoint: CValuesRef<*>?, hdcSrc: CValuesRef<*>?, xSrc: Int, ySrc: Int, width: Int, height: Int, hbmMask: CValuesRef<*>?, xMask: Int, yMask: Int): Int = memScoped { PlgBlt(hdcDest?.getPointer(this), lpPoint?.getPointer(this), hdcSrc?.getPointer(this), xSrc, ySrc, width, height, hbmMask?.getPointer(this), xMask, yMask) }

fun OffsetClipRgn(hdc: CPointer<*>?, x: Int, y: Int): Int = proc(procs, 152, "GDI32.dll", "OffsetClipRgn").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hdc), x, y)

fun OffsetClipRgn(hdc: CValuesRef<*>?, x: Int, y: Int): Int = memScoped { OffsetClipRgn(hdc?.getPointer(this), x, y) }

fun OffsetRgn(hrgn: CPointer<*>?, x: Int, y: Int): Int = proc(procs, 153, "GDI32.dll", "OffsetRgn").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hrgn), x, y)

fun OffsetRgn(hrgn: CValuesRef<*>?, x: Int, y: Int): Int = memScoped { OffsetRgn(hrgn?.getPointer(this), x, y) }

fun PatBlt(hdc: CPointer<*>?, x: Int, y: Int, w: Int, h: Int, rop: UInt): Int = proc(procs, 154, "GDI32.dll", "PatBlt").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(hdc), x, y, w, h, rop.toInt())

fun PatBlt(hdc: CValuesRef<*>?, x: Int, y: Int, w: Int, h: Int, rop: UInt): Int = memScoped { PatBlt(hdc?.getPointer(this), x, y, w, h, rop) }

fun Pie(hdc: CPointer<*>?, left: Int, top: Int, right: Int, bottom: Int, xr1: Int, yr1: Int, xr2: Int, yr2: Int): Int = proc(procs, 155, "GDI32.dll", "Pie").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Int, Int) -> Int>>()!!(address(hdc), left, top, right, bottom, xr1, yr1, xr2, yr2)

fun Pie(hdc: CValuesRef<*>?, left: Int, top: Int, right: Int, bottom: Int, xr1: Int, yr1: Int, xr2: Int, yr2: Int): Int = memScoped { Pie(hdc?.getPointer(this), left, top, right, bottom, xr1, yr1, xr2, yr2) }

fun PlayMetaFile(hdc: CPointer<*>?, hmf: CPointer<*>?): Int = proc(procs, 156, "GDI32.dll", "PlayMetaFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(hmf))

fun PlayMetaFile(hdc: CValuesRef<*>?, hmf: CValuesRef<*>?): Int = memScoped { PlayMetaFile(hdc?.getPointer(this), hmf?.getPointer(this)) }

fun PaintRgn(hdc: CPointer<*>?, hrgn: CPointer<*>?): Int = proc(procs, 157, "GDI32.dll", "PaintRgn").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(hrgn))

fun PaintRgn(hdc: CValuesRef<*>?, hrgn: CValuesRef<*>?): Int = memScoped { PaintRgn(hdc?.getPointer(this), hrgn?.getPointer(this)) }

fun PolyPolygon(hdc: CPointer<*>?, apt: CPointer<*>?, asz: CPointer<*>?, csz: Int): Int = proc(procs, 158, "GDI32.dll", "PolyPolygon").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hdc), address(apt), address(asz), csz)

fun PolyPolygon(hdc: CValuesRef<*>?, apt: CValuesRef<*>?, asz: CValuesRef<*>?, csz: Int): Int = memScoped { PolyPolygon(hdc?.getPointer(this), apt?.getPointer(this), asz?.getPointer(this), csz) }

fun PtInRegion(hrgn: CPointer<*>?, x: Int, y: Int): Int = proc(procs, 159, "GDI32.dll", "PtInRegion").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hrgn), x, y)

fun PtInRegion(hrgn: CValuesRef<*>?, x: Int, y: Int): Int = memScoped { PtInRegion(hrgn?.getPointer(this), x, y) }

fun PtVisible(hdc: CPointer<*>?, x: Int, y: Int): Int = proc(procs, 160, "GDI32.dll", "PtVisible").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hdc), x, y)

fun PtVisible(hdc: CValuesRef<*>?, x: Int, y: Int): Int = memScoped { PtVisible(hdc?.getPointer(this), x, y) }

fun RectInRegion(hrgn: CPointer<*>?, lprect: CPointer<*>?): Int = proc(procs, 161, "GDI32.dll", "RectInRegion").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hrgn), address(lprect))

fun RectInRegion(hrgn: CValuesRef<*>?, lprect: CValuesRef<*>?): Int = memScoped { RectInRegion(hrgn?.getPointer(this), lprect?.getPointer(this)) }

fun RectVisible(hdc: CPointer<*>?, lprect: CPointer<*>?): Int = proc(procs, 162, "GDI32.dll", "RectVisible").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lprect))

fun RectVisible(hdc: CValuesRef<*>?, lprect: CValuesRef<*>?): Int = memScoped { RectVisible(hdc?.getPointer(this), lprect?.getPointer(this)) }

fun Rectangle(hdc: CPointer<*>?, left: Int, top: Int, right: Int, bottom: Int): Int = proc(procs, 163, "GDI32.dll", "Rectangle").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(hdc), left, top, right, bottom)

fun Rectangle(hdc: CValuesRef<*>?, left: Int, top: Int, right: Int, bottom: Int): Int = memScoped { Rectangle(hdc?.getPointer(this), left, top, right, bottom) }

fun RestoreDC(hdc: CPointer<*>?, nSavedDC: Int): Int = proc(procs, 164, "GDI32.dll", "RestoreDC").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), nSavedDC)

fun RestoreDC(hdc: CValuesRef<*>?, nSavedDC: Int): Int = memScoped { RestoreDC(hdc?.getPointer(this), nSavedDC) }

fun ResetDCA(hdc: CPointer<*>?, lpdm: CPointer<*>?): COpaquePointer? = proc(procs, 165, "GDI32.dll", "ResetDCA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hdc), address(lpdm)).toCPointer<COpaque>()

fun ResetDCA(hdc: CValuesRef<*>?, lpdm: CValuesRef<*>?): COpaquePointer? = memScoped { ResetDCA(hdc?.getPointer(this), lpdm?.getPointer(this)) }

fun ResetDCW(hdc: CPointer<*>?, lpdm: CPointer<*>?): COpaquePointer? = proc(procs, 166, "GDI32.dll", "ResetDCW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hdc), address(lpdm)).toCPointer<COpaque>()

fun ResetDCW(hdc: CValuesRef<*>?, lpdm: CValuesRef<*>?): COpaquePointer? = memScoped { ResetDCW(hdc?.getPointer(this), lpdm?.getPointer(this)) }

fun RealizePalette(hdc: CPointer<*>?): UInt = proc(procs, 167, "GDI32.dll", "RealizePalette").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc)).toUInt()

fun RealizePalette(hdc: CValuesRef<*>?): UInt = memScoped { RealizePalette(hdc?.getPointer(this)) }

fun RemoveFontResourceA(lpFileName: CPointer<*>?): Int = proc(procs, 168, "GDI32.dll", "RemoveFontResourceA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpFileName))

fun RemoveFontResourceA(lpFileName: CValuesRef<*>?): Int = memScoped { RemoveFontResourceA(lpFileName?.getPointer(this)) }

fun RemoveFontResourceW(lpFileName: CPointer<*>?): Int = proc(procs, 169, "GDI32.dll", "RemoveFontResourceW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpFileName))

fun RemoveFontResourceW(lpFileName: CValuesRef<*>?): Int = memScoped { RemoveFontResourceW(lpFileName?.getPointer(this)) }

fun RoundRect(hdc: CPointer<*>?, left: Int, top: Int, right: Int, bottom: Int, width: Int, height: Int): Int = proc(procs, 170, "GDI32.dll", "RoundRect").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int) -> Int>>()!!(address(hdc), left, top, right, bottom, width, height)

fun RoundRect(hdc: CValuesRef<*>?, left: Int, top: Int, right: Int, bottom: Int, width: Int, height: Int): Int = memScoped { RoundRect(hdc?.getPointer(this), left, top, right, bottom, width, height) }

fun ResizePalette(hpal: CPointer<*>?, n: UInt): Int = proc(procs, 171, "GDI32.dll", "ResizePalette").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hpal), n.toInt())

fun ResizePalette(hpal: CValuesRef<*>?, n: UInt): Int = memScoped { ResizePalette(hpal?.getPointer(this), n) }

fun SaveDC(hdc: CPointer<*>?): Int = proc(procs, 172, "GDI32.dll", "SaveDC").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun SaveDC(hdc: CValuesRef<*>?): Int = memScoped { SaveDC(hdc?.getPointer(this)) }

fun SelectClipRgn(hdc: CPointer<*>?, hrgn: CPointer<*>?): Int = proc(procs, 173, "GDI32.dll", "SelectClipRgn").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(hrgn))

fun SelectClipRgn(hdc: CValuesRef<*>?, hrgn: CValuesRef<*>?): Int = memScoped { SelectClipRgn(hdc?.getPointer(this), hrgn?.getPointer(this)) }

fun ExtSelectClipRgn(hdc: CPointer<*>?, hrgn: CPointer<*>?, mode: Int): Int = proc(procs, 174, "GDI32.dll", "ExtSelectClipRgn").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hdc), address(hrgn), mode)

fun ExtSelectClipRgn(hdc: CValuesRef<*>?, hrgn: CValuesRef<*>?, mode: Int): Int = memScoped { ExtSelectClipRgn(hdc?.getPointer(this), hrgn?.getPointer(this), mode) }

fun SetMetaRgn(hdc: CPointer<*>?): Int = proc(procs, 175, "GDI32.dll", "SetMetaRgn").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun SetMetaRgn(hdc: CValuesRef<*>?): Int = memScoped { SetMetaRgn(hdc?.getPointer(this)) }

fun SelectObject(hdc: CPointer<*>?, h: CPointer<*>?): COpaquePointer? = proc(procs, 176, "GDI32.dll", "SelectObject").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hdc), address(h)).toCPointer<COpaque>()

fun SelectObject(hdc: CValuesRef<*>?, h: CValuesRef<*>?): COpaquePointer? = memScoped { SelectObject(hdc?.getPointer(this), h?.getPointer(this)) }

fun SelectPalette(hdc: CPointer<*>?, hPal: CPointer<*>?, bForceBkgd: Int): COpaquePointer? = proc(procs, 177, "GDI32.dll", "SelectPalette").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(hdc), address(hPal), bForceBkgd).toCPointer<COpaque>()

fun SelectPalette(hdc: CValuesRef<*>?, hPal: CValuesRef<*>?, bForceBkgd: Int): COpaquePointer? = memScoped { SelectPalette(hdc?.getPointer(this), hPal?.getPointer(this), bForceBkgd) }

fun SetBkColor(hdc: CPointer<*>?, color: UInt): UInt = proc(procs, 178, "GDI32.dll", "SetBkColor").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), color.toInt()).toUInt()

fun SetBkColor(hdc: CValuesRef<*>?, color: UInt): UInt = memScoped { SetBkColor(hdc?.getPointer(this), color) }

fun SetDCBrushColor(hdc: CPointer<*>?, color: UInt): UInt = proc(procs, 179, "GDI32.dll", "SetDCBrushColor").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), color.toInt()).toUInt()

fun SetDCBrushColor(hdc: CValuesRef<*>?, color: UInt): UInt = memScoped { SetDCBrushColor(hdc?.getPointer(this), color) }

fun SetDCPenColor(hdc: CPointer<*>?, color: UInt): UInt = proc(procs, 180, "GDI32.dll", "SetDCPenColor").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), color.toInt()).toUInt()

fun SetDCPenColor(hdc: CValuesRef<*>?, color: UInt): UInt = memScoped { SetDCPenColor(hdc?.getPointer(this), color) }

fun SetBkMode(hdc: CPointer<*>?, mode: Int): Int = proc(procs, 181, "GDI32.dll", "SetBkMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), mode)

fun SetBkMode(hdc: CValuesRef<*>?, mode: Int): Int = memScoped { SetBkMode(hdc?.getPointer(this), mode) }

fun SetBitmapBits(hbm: CPointer<*>?, cb: UInt, pvBits: CPointer<*>?): Int = proc(procs, 182, "GDI32.dll", "SetBitmapBits").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hbm), cb.toInt(), address(pvBits))

fun SetBitmapBits(hbm: CValuesRef<*>?, cb: UInt, pvBits: CValuesRef<*>?): Int = memScoped { SetBitmapBits(hbm?.getPointer(this), cb, pvBits?.getPointer(this)) }

fun SetBoundsRect(hdc: CPointer<*>?, lprect: CPointer<*>?, flags: UInt): UInt = proc(procs, 183, "GDI32.dll", "SetBoundsRect").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hdc), address(lprect), flags.toInt()).toUInt()

fun SetBoundsRect(hdc: CValuesRef<*>?, lprect: CValuesRef<*>?, flags: UInt): UInt = memScoped { SetBoundsRect(hdc?.getPointer(this), lprect?.getPointer(this), flags) }

fun SetDIBits(hdc: CPointer<*>?, hbm: CPointer<*>?, start: UInt, cLines: UInt, lpBits: CPointer<*>?, lpbmi: CPointer<*>?, ColorUse: UInt): Int = proc(procs, 184, "GDI32.dll", "SetDIBits").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Int) -> Int>>()!!(address(hdc), address(hbm), start.toInt(), cLines.toInt(), address(lpBits), address(lpbmi), ColorUse.toInt())

fun SetDIBits(hdc: CValuesRef<*>?, hbm: CValuesRef<*>?, start: UInt, cLines: UInt, lpBits: CValuesRef<*>?, lpbmi: CValuesRef<*>?, ColorUse: UInt): Int = memScoped { SetDIBits(hdc?.getPointer(this), hbm?.getPointer(this), start, cLines, lpBits?.getPointer(this), lpbmi?.getPointer(this), ColorUse) }

fun SetDIBitsToDevice(hdc: CPointer<*>?, xDest: Int, yDest: Int, w: UInt, h: UInt, xSrc: Int, ySrc: Int, StartScan: UInt, cLines: UInt, lpvBits: CPointer<*>?, lpbmi: CPointer<*>?, ColorUse: UInt): Int = proc(procs, 185, "GDI32.dll", "SetDIBitsToDevice").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Int, Int, Long, Long, Int) -> Int>>()!!(address(hdc), xDest, yDest, w.toInt(), h.toInt(), xSrc, ySrc, StartScan.toInt(), cLines.toInt(), address(lpvBits), address(lpbmi), ColorUse.toInt())

fun SetDIBitsToDevice(hdc: CValuesRef<*>?, xDest: Int, yDest: Int, w: UInt, h: UInt, xSrc: Int, ySrc: Int, StartScan: UInt, cLines: UInt, lpvBits: CValuesRef<*>?, lpbmi: CValuesRef<*>?, ColorUse: UInt): Int = memScoped { SetDIBitsToDevice(hdc?.getPointer(this), xDest, yDest, w, h, xSrc, ySrc, StartScan, cLines, lpvBits?.getPointer(this), lpbmi?.getPointer(this), ColorUse) }

fun SetMapperFlags(hdc: CPointer<*>?, flags: UInt): UInt = proc(procs, 186, "GDI32.dll", "SetMapperFlags").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), flags.toInt()).toUInt()

fun SetMapperFlags(hdc: CValuesRef<*>?, flags: UInt): UInt = memScoped { SetMapperFlags(hdc?.getPointer(this), flags) }

fun SetGraphicsMode(hdc: CPointer<*>?, iMode: Int): Int = proc(procs, 187, "GDI32.dll", "SetGraphicsMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), iMode)

fun SetGraphicsMode(hdc: CValuesRef<*>?, iMode: Int): Int = memScoped { SetGraphicsMode(hdc?.getPointer(this), iMode) }

fun SetMapMode(hdc: CPointer<*>?, iMode: Int): Int = proc(procs, 188, "GDI32.dll", "SetMapMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), iMode)

fun SetMapMode(hdc: CValuesRef<*>?, iMode: Int): Int = memScoped { SetMapMode(hdc?.getPointer(this), iMode) }

fun SetLayout(hdc: CPointer<*>?, l: UInt): UInt = proc(procs, 189, "GDI32.dll", "SetLayout").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), l.toInt()).toUInt()

fun SetLayout(hdc: CValuesRef<*>?, l: UInt): UInt = memScoped { SetLayout(hdc?.getPointer(this), l) }

fun GetLayout(hdc: CPointer<*>?): UInt = proc(procs, 190, "GDI32.dll", "GetLayout").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc)).toUInt()

fun GetLayout(hdc: CValuesRef<*>?): UInt = memScoped { GetLayout(hdc?.getPointer(this)) }

fun SetMetaFileBitsEx(cbBuffer: UInt, lpData: CPointer<*>?): COpaquePointer? = proc(procs, 191, "GDI32.dll", "SetMetaFileBitsEx").toCPointer<CFunction<(Int, Long) -> Long>>()!!(cbBuffer.toInt(), address(lpData)).toCPointer<COpaque>()

fun SetMetaFileBitsEx(cbBuffer: UInt, lpData: CValuesRef<*>?): COpaquePointer? = memScoped { SetMetaFileBitsEx(cbBuffer, lpData?.getPointer(this)) }

fun SetPaletteEntries(hpal: CPointer<*>?, iStart: UInt, cEntries: UInt, pPalEntries: CPointer<*>?): UInt = proc(procs, 192, "GDI32.dll", "SetPaletteEntries").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hpal), iStart.toInt(), cEntries.toInt(), address(pPalEntries)).toUInt()

fun SetPaletteEntries(hpal: CValuesRef<*>?, iStart: UInt, cEntries: UInt, pPalEntries: CValuesRef<*>?): UInt = memScoped { SetPaletteEntries(hpal?.getPointer(this), iStart, cEntries, pPalEntries?.getPointer(this)) }

fun SetPixel(hdc: CPointer<*>?, x: Int, y: Int, color: UInt): UInt = proc(procs, 193, "GDI32.dll", "SetPixel").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(hdc), x, y, color.toInt()).toUInt()

fun SetPixel(hdc: CValuesRef<*>?, x: Int, y: Int, color: UInt): UInt = memScoped { SetPixel(hdc?.getPointer(this), x, y, color) }

fun SetPixelV(hdc: CPointer<*>?, x: Int, y: Int, color: UInt): Int = proc(procs, 194, "GDI32.dll", "SetPixelV").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(hdc), x, y, color.toInt())

fun SetPixelV(hdc: CValuesRef<*>?, x: Int, y: Int, color: UInt): Int = memScoped { SetPixelV(hdc?.getPointer(this), x, y, color) }

fun SetPolyFillMode(hdc: CPointer<*>?, mode: Int): Int = proc(procs, 195, "GDI32.dll", "SetPolyFillMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), mode)

fun SetPolyFillMode(hdc: CValuesRef<*>?, mode: Int): Int = memScoped { SetPolyFillMode(hdc?.getPointer(this), mode) }

fun StretchBlt(hdcDest: CPointer<*>?, xDest: Int, yDest: Int, wDest: Int, hDest: Int, hdcSrc: CPointer<*>?, xSrc: Int, ySrc: Int, wSrc: Int, hSrc: Int, rop: UInt): Int = proc(procs, 196, "GDI32.dll", "StretchBlt").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(hdcDest), xDest, yDest, wDest, hDest, address(hdcSrc), xSrc, ySrc, wSrc, hSrc, rop.toInt())

fun StretchBlt(hdcDest: CValuesRef<*>?, xDest: Int, yDest: Int, wDest: Int, hDest: Int, hdcSrc: CValuesRef<*>?, xSrc: Int, ySrc: Int, wSrc: Int, hSrc: Int, rop: UInt): Int = memScoped { StretchBlt(hdcDest?.getPointer(this), xDest, yDest, wDest, hDest, hdcSrc?.getPointer(this), xSrc, ySrc, wSrc, hSrc, rop) }

fun SetRectRgn(hrgn: CPointer<*>?, left: Int, top: Int, right: Int, bottom: Int): Int = proc(procs, 197, "GDI32.dll", "SetRectRgn").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(hrgn), left, top, right, bottom)

fun SetRectRgn(hrgn: CValuesRef<*>?, left: Int, top: Int, right: Int, bottom: Int): Int = memScoped { SetRectRgn(hrgn?.getPointer(this), left, top, right, bottom) }

fun StretchDIBits(hdc: CPointer<*>?, xDest: Int, yDest: Int, DestWidth: Int, DestHeight: Int, xSrc: Int, ySrc: Int, SrcWidth: Int, SrcHeight: Int, lpBits: CPointer<*>?, lpbmi: CPointer<*>?, iUsage: UInt, rop: UInt): Int = proc(procs, 198, "GDI32.dll", "StretchDIBits").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Int, Int, Long, Long, Int, Int) -> Int>>()!!(address(hdc), xDest, yDest, DestWidth, DestHeight, xSrc, ySrc, SrcWidth, SrcHeight, address(lpBits), address(lpbmi), iUsage.toInt(), rop.toInt())

fun StretchDIBits(hdc: CValuesRef<*>?, xDest: Int, yDest: Int, DestWidth: Int, DestHeight: Int, xSrc: Int, ySrc: Int, SrcWidth: Int, SrcHeight: Int, lpBits: CValuesRef<*>?, lpbmi: CValuesRef<*>?, iUsage: UInt, rop: UInt): Int = memScoped { StretchDIBits(hdc?.getPointer(this), xDest, yDest, DestWidth, DestHeight, xSrc, ySrc, SrcWidth, SrcHeight, lpBits?.getPointer(this), lpbmi?.getPointer(this), iUsage, rop) }

fun SetROP2(hdc: CPointer<*>?, rop2: Int): Int = proc(procs, 199, "GDI32.dll", "SetROP2").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), rop2)

fun SetROP2(hdc: CValuesRef<*>?, rop2: Int): Int = memScoped { SetROP2(hdc?.getPointer(this), rop2) }

fun SetStretchBltMode(hdc: CPointer<*>?, mode: Int): Int = proc(procs, 200, "GDI32.dll", "SetStretchBltMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), mode)

fun SetStretchBltMode(hdc: CValuesRef<*>?, mode: Int): Int = memScoped { SetStretchBltMode(hdc?.getPointer(this), mode) }

fun SetSystemPaletteUse(hdc: CPointer<*>?, use: UInt): UInt = proc(procs, 201, "GDI32.dll", "SetSystemPaletteUse").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), use.toInt()).toUInt()

fun SetSystemPaletteUse(hdc: CValuesRef<*>?, use: UInt): UInt = memScoped { SetSystemPaletteUse(hdc?.getPointer(this), use) }

fun SetTextCharacterExtra(hdc: CPointer<*>?, extra: Int): Int = proc(procs, 202, "GDI32.dll", "SetTextCharacterExtra").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), extra)

fun SetTextCharacterExtra(hdc: CValuesRef<*>?, extra: Int): Int = memScoped { SetTextCharacterExtra(hdc?.getPointer(this), extra) }

fun SetTextColor(hdc: CPointer<*>?, color: UInt): UInt = proc(procs, 203, "GDI32.dll", "SetTextColor").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), color.toInt()).toUInt()

fun SetTextColor(hdc: CValuesRef<*>?, color: UInt): UInt = memScoped { SetTextColor(hdc?.getPointer(this), color) }

fun SetTextAlign(hdc: CPointer<*>?, align: UInt): UInt = proc(procs, 204, "GDI32.dll", "SetTextAlign").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), align.toInt()).toUInt()

fun SetTextAlign(hdc: CValuesRef<*>?, align: UInt): UInt = memScoped { SetTextAlign(hdc?.getPointer(this), align) }

fun SetTextJustification(hdc: CPointer<*>?, extra: Int, count: Int): Int = proc(procs, 205, "GDI32.dll", "SetTextJustification").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hdc), extra, count)

fun SetTextJustification(hdc: CValuesRef<*>?, extra: Int, count: Int): Int = memScoped { SetTextJustification(hdc?.getPointer(this), extra, count) }

fun UpdateColors(hdc: CPointer<*>?): Int = proc(procs, 206, "GDI32.dll", "UpdateColors").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun UpdateColors(hdc: CValuesRef<*>?): Int = memScoped { UpdateColors(hdc?.getPointer(this)) }

fun AlphaBlend(hdcDest: CPointer<*>?, xoriginDest: Int, yoriginDest: Int, wDest: Int, hDest: Int, hdcSrc: CPointer<*>?, xoriginSrc: Int, yoriginSrc: Int, wSrc: Int, hSrc: Int, ftn: CValue<BLENDFUNCTION>): Int = memScoped { proc(procs, 207, "MSIMG32.dll", "AlphaBlend").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(hdcDest), xoriginDest, yoriginDest, wDest, hDest, address(hdcSrc), xoriginSrc, yoriginSrc, wSrc, hSrc, byValue(ftn.getPointer(this), sizeOf<BLENDFUNCTION>())) }

fun AlphaBlend(hdcDest: CValuesRef<*>?, xoriginDest: Int, yoriginDest: Int, wDest: Int, hDest: Int, hdcSrc: CValuesRef<*>?, xoriginSrc: Int, yoriginSrc: Int, wSrc: Int, hSrc: Int, ftn: CValue<BLENDFUNCTION>): Int = memScoped { AlphaBlend(hdcDest?.getPointer(this), xoriginDest, yoriginDest, wDest, hDest, hdcSrc?.getPointer(this), xoriginSrc, yoriginSrc, wSrc, hSrc, ftn) }

fun TransparentBlt(hdcDest: CPointer<*>?, xoriginDest: Int, yoriginDest: Int, wDest: Int, hDest: Int, hdcSrc: CPointer<*>?, xoriginSrc: Int, yoriginSrc: Int, wSrc: Int, hSrc: Int, crTransparent: UInt): Int = proc(procs, 208, "MSIMG32.dll", "TransparentBlt").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(hdcDest), xoriginDest, yoriginDest, wDest, hDest, address(hdcSrc), xoriginSrc, yoriginSrc, wSrc, hSrc, crTransparent.toInt())

fun TransparentBlt(hdcDest: CValuesRef<*>?, xoriginDest: Int, yoriginDest: Int, wDest: Int, hDest: Int, hdcSrc: CValuesRef<*>?, xoriginSrc: Int, yoriginSrc: Int, wSrc: Int, hSrc: Int, crTransparent: UInt): Int = memScoped { TransparentBlt(hdcDest?.getPointer(this), xoriginDest, yoriginDest, wDest, hDest, hdcSrc?.getPointer(this), xoriginSrc, yoriginSrc, wSrc, hSrc, crTransparent) }

fun GradientFill(hdc: CPointer<*>?, pVertex: CPointer<*>?, nVertex: UInt, pMesh: CPointer<*>?, nMesh: UInt, ulMode: UInt): Int = proc(procs, 209, "MSIMG32.dll", "GradientFill").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(hdc), address(pVertex), nVertex.toInt(), address(pMesh), nMesh.toInt(), ulMode.toInt())

fun GradientFill(hdc: CValuesRef<*>?, pVertex: CValuesRef<*>?, nVertex: UInt, pMesh: CValuesRef<*>?, nMesh: UInt, ulMode: UInt): Int = memScoped { GradientFill(hdc?.getPointer(this), pVertex?.getPointer(this), nVertex, pMesh?.getPointer(this), nMesh, ulMode) }

fun GdiAlphaBlend(hdcDest: CPointer<*>?, xoriginDest: Int, yoriginDest: Int, wDest: Int, hDest: Int, hdcSrc: CPointer<*>?, xoriginSrc: Int, yoriginSrc: Int, wSrc: Int, hSrc: Int, ftn: CValue<BLENDFUNCTION>): Int = memScoped { proc(procs, 210, "GDI32.dll", "GdiAlphaBlend").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(hdcDest), xoriginDest, yoriginDest, wDest, hDest, address(hdcSrc), xoriginSrc, yoriginSrc, wSrc, hSrc, byValue(ftn.getPointer(this), sizeOf<BLENDFUNCTION>())) }

fun GdiAlphaBlend(hdcDest: CValuesRef<*>?, xoriginDest: Int, yoriginDest: Int, wDest: Int, hDest: Int, hdcSrc: CValuesRef<*>?, xoriginSrc: Int, yoriginSrc: Int, wSrc: Int, hSrc: Int, ftn: CValue<BLENDFUNCTION>): Int = memScoped { GdiAlphaBlend(hdcDest?.getPointer(this), xoriginDest, yoriginDest, wDest, hDest, hdcSrc?.getPointer(this), xoriginSrc, yoriginSrc, wSrc, hSrc, ftn) }

fun GdiTransparentBlt(hdcDest: CPointer<*>?, xoriginDest: Int, yoriginDest: Int, wDest: Int, hDest: Int, hdcSrc: CPointer<*>?, xoriginSrc: Int, yoriginSrc: Int, wSrc: Int, hSrc: Int, crTransparent: UInt): Int = proc(procs, 211, "GDI32.dll", "GdiTransparentBlt").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(hdcDest), xoriginDest, yoriginDest, wDest, hDest, address(hdcSrc), xoriginSrc, yoriginSrc, wSrc, hSrc, crTransparent.toInt())

fun GdiTransparentBlt(hdcDest: CValuesRef<*>?, xoriginDest: Int, yoriginDest: Int, wDest: Int, hDest: Int, hdcSrc: CValuesRef<*>?, xoriginSrc: Int, yoriginSrc: Int, wSrc: Int, hSrc: Int, crTransparent: UInt): Int = memScoped { GdiTransparentBlt(hdcDest?.getPointer(this), xoriginDest, yoriginDest, wDest, hDest, hdcSrc?.getPointer(this), xoriginSrc, yoriginSrc, wSrc, hSrc, crTransparent) }

fun GdiGradientFill(hdc: CPointer<*>?, pVertex: CPointer<*>?, nVertex: UInt, pMesh: CPointer<*>?, nCount: UInt, ulMode: UInt): Int = proc(procs, 212, "GDI32.dll", "GdiGradientFill").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(hdc), address(pVertex), nVertex.toInt(), address(pMesh), nCount.toInt(), ulMode.toInt())

fun GdiGradientFill(hdc: CValuesRef<*>?, pVertex: CValuesRef<*>?, nVertex: UInt, pMesh: CValuesRef<*>?, nCount: UInt, ulMode: UInt): Int = memScoped { GdiGradientFill(hdc?.getPointer(this), pVertex?.getPointer(this), nVertex, pMesh?.getPointer(this), nCount, ulMode) }

fun PlayMetaFileRecord(hdc: CPointer<*>?, lpHandleTable: CPointer<*>?, lpMR: CPointer<*>?, noObjs: UInt): Int = proc(procs, 213, "GDI32.dll", "PlayMetaFileRecord").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hdc), address(lpHandleTable), address(lpMR), noObjs.toInt())

fun PlayMetaFileRecord(hdc: CValuesRef<*>?, lpHandleTable: CValuesRef<*>?, lpMR: CValuesRef<*>?, noObjs: UInt): Int = memScoped { PlayMetaFileRecord(hdc?.getPointer(this), lpHandleTable?.getPointer(this), lpMR?.getPointer(this), noObjs) }

fun EnumMetaFile(hdc: CPointer<*>?, hmf: CPointer<*>?, proc0: CPointer<*>?, param3: Long): Int = proc(procs, 214, "GDI32.dll", "EnumMetaFile").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hdc), address(hmf), address(proc0), param3)

fun EnumMetaFile(hdc: CValuesRef<*>?, hmf: CValuesRef<*>?, proc0: CValuesRef<*>?, param3: Long): Int = memScoped { EnumMetaFile(hdc?.getPointer(this), hmf?.getPointer(this), proc0?.getPointer(this), param3) }

fun CloseEnhMetaFile(hdc: CPointer<*>?): COpaquePointer? = proc(procs, 215, "GDI32.dll", "CloseEnhMetaFile").toCPointer<CFunction<(Long) -> Long>>()!!(address(hdc)).toCPointer<COpaque>()

fun CloseEnhMetaFile(hdc: CValuesRef<*>?): COpaquePointer? = memScoped { CloseEnhMetaFile(hdc?.getPointer(this)) }

fun CopyEnhMetaFileA(hEnh: CPointer<*>?, lpFileName: CPointer<*>?): COpaquePointer? = proc(procs, 216, "GDI32.dll", "CopyEnhMetaFileA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hEnh), address(lpFileName)).toCPointer<COpaque>()

fun CopyEnhMetaFileA(hEnh: CValuesRef<*>?, lpFileName: CValuesRef<*>?): COpaquePointer? = memScoped { CopyEnhMetaFileA(hEnh?.getPointer(this), lpFileName?.getPointer(this)) }

fun CopyEnhMetaFileW(hEnh: CPointer<*>?, lpFileName: CPointer<*>?): COpaquePointer? = proc(procs, 217, "GDI32.dll", "CopyEnhMetaFileW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hEnh), address(lpFileName)).toCPointer<COpaque>()

fun CopyEnhMetaFileW(hEnh: CValuesRef<*>?, lpFileName: CValuesRef<*>?): COpaquePointer? = memScoped { CopyEnhMetaFileW(hEnh?.getPointer(this), lpFileName?.getPointer(this)) }

fun CreateEnhMetaFileA(hdc: CPointer<*>?, lpFilename: CPointer<*>?, lprc: CPointer<*>?, lpDesc: CPointer<*>?): COpaquePointer? = proc(procs, 218, "GDI32.dll", "CreateEnhMetaFileA").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(hdc), address(lpFilename), address(lprc), address(lpDesc)).toCPointer<COpaque>()

fun CreateEnhMetaFileA(hdc: CValuesRef<*>?, lpFilename: CValuesRef<*>?, lprc: CValuesRef<*>?, lpDesc: CValuesRef<*>?): COpaquePointer? = memScoped { CreateEnhMetaFileA(hdc?.getPointer(this), lpFilename?.getPointer(this), lprc?.getPointer(this), lpDesc?.getPointer(this)) }

fun CreateEnhMetaFileW(hdc: CPointer<*>?, lpFilename: CPointer<*>?, lprc: CPointer<*>?, lpDesc: CPointer<*>?): COpaquePointer? = proc(procs, 219, "GDI32.dll", "CreateEnhMetaFileW").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(hdc), address(lpFilename), address(lprc), address(lpDesc)).toCPointer<COpaque>()

fun CreateEnhMetaFileW(hdc: CValuesRef<*>?, lpFilename: CValuesRef<*>?, lprc: CValuesRef<*>?, lpDesc: CValuesRef<*>?): COpaquePointer? = memScoped { CreateEnhMetaFileW(hdc?.getPointer(this), lpFilename?.getPointer(this), lprc?.getPointer(this), lpDesc?.getPointer(this)) }

fun DeleteEnhMetaFile(hmf: CPointer<*>?): Int = proc(procs, 220, "GDI32.dll", "DeleteEnhMetaFile").toCPointer<CFunction<(Long) -> Int>>()!!(address(hmf))

fun DeleteEnhMetaFile(hmf: CValuesRef<*>?): Int = memScoped { DeleteEnhMetaFile(hmf?.getPointer(this)) }

fun EnumEnhMetaFile(hdc: CPointer<*>?, hmf: CPointer<*>?, proc0: CPointer<*>?, param3: CPointer<*>?, lpRect: CPointer<*>?): Int = proc(procs, 221, "GDI32.dll", "EnumEnhMetaFile").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hdc), address(hmf), address(proc0), address(param3), address(lpRect))

fun EnumEnhMetaFile(hdc: CValuesRef<*>?, hmf: CValuesRef<*>?, proc0: CValuesRef<*>?, param3: CValuesRef<*>?, lpRect: CValuesRef<*>?): Int = memScoped { EnumEnhMetaFile(hdc?.getPointer(this), hmf?.getPointer(this), proc0?.getPointer(this), param3?.getPointer(this), lpRect?.getPointer(this)) }

fun GetEnhMetaFileA(lpName: CPointer<*>?): COpaquePointer? = proc(procs, 222, "GDI32.dll", "GetEnhMetaFileA").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpName)).toCPointer<COpaque>()

fun GetEnhMetaFileA(lpName: CValuesRef<*>?): COpaquePointer? = memScoped { GetEnhMetaFileA(lpName?.getPointer(this)) }

fun GetEnhMetaFileW(lpName: CPointer<*>?): COpaquePointer? = proc(procs, 223, "GDI32.dll", "GetEnhMetaFileW").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpName)).toCPointer<COpaque>()

fun GetEnhMetaFileW(lpName: CValuesRef<*>?): COpaquePointer? = memScoped { GetEnhMetaFileW(lpName?.getPointer(this)) }

fun GetEnhMetaFileBits(hEMF: CPointer<*>?, nSize: UInt, lpData: CPointer<*>?): UInt = proc(procs, 224, "GDI32.dll", "GetEnhMetaFileBits").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hEMF), nSize.toInt(), address(lpData)).toUInt()

fun GetEnhMetaFileBits(hEMF: CValuesRef<*>?, nSize: UInt, lpData: CValuesRef<*>?): UInt = memScoped { GetEnhMetaFileBits(hEMF?.getPointer(this), nSize, lpData?.getPointer(this)) }

fun GetEnhMetaFileDescriptionA(hemf: CPointer<*>?, cchBuffer: UInt, lpDescription: CPointer<*>?): UInt = proc(procs, 225, "GDI32.dll", "GetEnhMetaFileDescriptionA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hemf), cchBuffer.toInt(), address(lpDescription)).toUInt()

fun GetEnhMetaFileDescriptionA(hemf: CValuesRef<*>?, cchBuffer: UInt, lpDescription: CValuesRef<*>?): UInt = memScoped { GetEnhMetaFileDescriptionA(hemf?.getPointer(this), cchBuffer, lpDescription?.getPointer(this)) }

fun GetEnhMetaFileDescriptionW(hemf: CPointer<*>?, cchBuffer: UInt, lpDescription: CPointer<*>?): UInt = proc(procs, 226, "GDI32.dll", "GetEnhMetaFileDescriptionW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hemf), cchBuffer.toInt(), address(lpDescription)).toUInt()

fun GetEnhMetaFileDescriptionW(hemf: CValuesRef<*>?, cchBuffer: UInt, lpDescription: CValuesRef<*>?): UInt = memScoped { GetEnhMetaFileDescriptionW(hemf?.getPointer(this), cchBuffer, lpDescription?.getPointer(this)) }

fun GetEnhMetaFileHeader(hemf: CPointer<*>?, nSize: UInt, lpEnhMetaHeader: CPointer<*>?): UInt = proc(procs, 227, "GDI32.dll", "GetEnhMetaFileHeader").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hemf), nSize.toInt(), address(lpEnhMetaHeader)).toUInt()

fun GetEnhMetaFileHeader(hemf: CValuesRef<*>?, nSize: UInt, lpEnhMetaHeader: CValuesRef<*>?): UInt = memScoped { GetEnhMetaFileHeader(hemf?.getPointer(this), nSize, lpEnhMetaHeader?.getPointer(this)) }

fun GetEnhMetaFilePaletteEntries(hemf: CPointer<*>?, nNumEntries: UInt, lpPaletteEntries: CPointer<*>?): UInt = proc(procs, 228, "GDI32.dll", "GetEnhMetaFilePaletteEntries").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hemf), nNumEntries.toInt(), address(lpPaletteEntries)).toUInt()

fun GetEnhMetaFilePaletteEntries(hemf: CValuesRef<*>?, nNumEntries: UInt, lpPaletteEntries: CValuesRef<*>?): UInt = memScoped { GetEnhMetaFilePaletteEntries(hemf?.getPointer(this), nNumEntries, lpPaletteEntries?.getPointer(this)) }

fun GetWinMetaFileBits(hemf: CPointer<*>?, cbData16: UInt, pData16: CPointer<*>?, iMapMode: Int, hdcRef: CPointer<*>?): UInt = proc(procs, 229, "GDI32.dll", "GetWinMetaFileBits").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hemf), cbData16.toInt(), address(pData16), iMapMode, address(hdcRef)).toUInt()

fun GetWinMetaFileBits(hemf: CValuesRef<*>?, cbData16: UInt, pData16: CValuesRef<*>?, iMapMode: Int, hdcRef: CValuesRef<*>?): UInt = memScoped { GetWinMetaFileBits(hemf?.getPointer(this), cbData16, pData16?.getPointer(this), iMapMode, hdcRef?.getPointer(this)) }

fun PlayEnhMetaFile(hdc: CPointer<*>?, hmf: CPointer<*>?, lprect: CPointer<*>?): Int = proc(procs, 230, "GDI32.dll", "PlayEnhMetaFile").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hdc), address(hmf), address(lprect))

fun PlayEnhMetaFile(hdc: CValuesRef<*>?, hmf: CValuesRef<*>?, lprect: CValuesRef<*>?): Int = memScoped { PlayEnhMetaFile(hdc?.getPointer(this), hmf?.getPointer(this), lprect?.getPointer(this)) }

fun PlayEnhMetaFileRecord(hdc: CPointer<*>?, pht: CPointer<*>?, pmr: CPointer<*>?, cht: UInt): Int = proc(procs, 231, "GDI32.dll", "PlayEnhMetaFileRecord").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hdc), address(pht), address(pmr), cht.toInt())

fun PlayEnhMetaFileRecord(hdc: CValuesRef<*>?, pht: CValuesRef<*>?, pmr: CValuesRef<*>?, cht: UInt): Int = memScoped { PlayEnhMetaFileRecord(hdc?.getPointer(this), pht?.getPointer(this), pmr?.getPointer(this), cht) }

fun SetEnhMetaFileBits(nSize: UInt, pb: CPointer<*>?): COpaquePointer? = proc(procs, 232, "GDI32.dll", "SetEnhMetaFileBits").toCPointer<CFunction<(Int, Long) -> Long>>()!!(nSize.toInt(), address(pb)).toCPointer<COpaque>()

fun SetEnhMetaFileBits(nSize: UInt, pb: CValuesRef<*>?): COpaquePointer? = memScoped { SetEnhMetaFileBits(nSize, pb?.getPointer(this)) }

fun GdiComment(hdc: CPointer<*>?, nSize: UInt, lpData: CPointer<*>?): Int = proc(procs, 233, "GDI32.dll", "GdiComment").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hdc), nSize.toInt(), address(lpData))

fun GdiComment(hdc: CValuesRef<*>?, nSize: UInt, lpData: CValuesRef<*>?): Int = memScoped { GdiComment(hdc?.getPointer(this), nSize, lpData?.getPointer(this)) }

fun GetTextMetricsA(hdc: CPointer<*>?, lptm: CPointer<*>?): Int = proc(procs, 234, "GDI32.dll", "GetTextMetricsA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lptm))

fun GetTextMetricsA(hdc: CValuesRef<*>?, lptm: CValuesRef<*>?): Int = memScoped { GetTextMetricsA(hdc?.getPointer(this), lptm?.getPointer(this)) }

fun GetTextMetricsW(hdc: CPointer<*>?, lptm: CPointer<*>?): Int = proc(procs, 235, "GDI32.dll", "GetTextMetricsW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lptm))

fun GetTextMetricsW(hdc: CValuesRef<*>?, lptm: CValuesRef<*>?): Int = memScoped { GetTextMetricsW(hdc?.getPointer(this), lptm?.getPointer(this)) }

fun AngleArc(hdc: CPointer<*>?, x: Int, y: Int, r: UInt, StartAngle: Float, SweepAngle: Float): Int = proc(procs, 236, "GDI32.dll", "AngleArc").toCPointer<CFunction<(Long, Int, Int, Int, Float, Float) -> Int>>()!!(address(hdc), x, y, r.toInt(), StartAngle, SweepAngle)

fun AngleArc(hdc: CValuesRef<*>?, x: Int, y: Int, r: UInt, StartAngle: Float, SweepAngle: Float): Int = memScoped { AngleArc(hdc?.getPointer(this), x, y, r, StartAngle, SweepAngle) }

fun PolyPolyline(hdc: CPointer<*>?, apt: CPointer<*>?, asz: CPointer<*>?, csz: UInt): Int = proc(procs, 237, "GDI32.dll", "PolyPolyline").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hdc), address(apt), address(asz), csz.toInt())

fun PolyPolyline(hdc: CValuesRef<*>?, apt: CValuesRef<*>?, asz: CValuesRef<*>?, csz: UInt): Int = memScoped { PolyPolyline(hdc?.getPointer(this), apt?.getPointer(this), asz?.getPointer(this), csz) }

fun GetWorldTransform(hdc: CPointer<*>?, lpxf: CPointer<*>?): Int = proc(procs, 238, "GDI32.dll", "GetWorldTransform").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lpxf))

fun GetWorldTransform(hdc: CValuesRef<*>?, lpxf: CValuesRef<*>?): Int = memScoped { GetWorldTransform(hdc?.getPointer(this), lpxf?.getPointer(this)) }

fun SetWorldTransform(hdc: CPointer<*>?, lpxf: CPointer<*>?): Int = proc(procs, 239, "GDI32.dll", "SetWorldTransform").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lpxf))

fun SetWorldTransform(hdc: CValuesRef<*>?, lpxf: CValuesRef<*>?): Int = memScoped { SetWorldTransform(hdc?.getPointer(this), lpxf?.getPointer(this)) }

fun ModifyWorldTransform(hdc: CPointer<*>?, lpxf: CPointer<*>?, mode: UInt): Int = proc(procs, 240, "GDI32.dll", "ModifyWorldTransform").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hdc), address(lpxf), mode.toInt())

fun ModifyWorldTransform(hdc: CValuesRef<*>?, lpxf: CValuesRef<*>?, mode: UInt): Int = memScoped { ModifyWorldTransform(hdc?.getPointer(this), lpxf?.getPointer(this), mode) }

fun CombineTransform(lpxfOut: CPointer<*>?, lpxf1: CPointer<*>?, lpxf2: CPointer<*>?): Int = proc(procs, 241, "GDI32.dll", "CombineTransform").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpxfOut), address(lpxf1), address(lpxf2))

fun CombineTransform(lpxfOut: CValuesRef<*>?, lpxf1: CValuesRef<*>?, lpxf2: CValuesRef<*>?): Int = memScoped { CombineTransform(lpxfOut?.getPointer(this), lpxf1?.getPointer(this), lpxf2?.getPointer(this)) }

fun CreateDIBSection(hdc: CPointer<*>?, pbmi: CPointer<*>?, usage: UInt, ppvBits: CPointer<*>?, hSection: CPointer<*>?, offset: UInt): COpaquePointer? = proc(procs, 242, "GDI32.dll", "CreateDIBSection").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Long>>()!!(address(hdc), address(pbmi), usage.toInt(), address(ppvBits), address(hSection), offset.toInt()).toCPointer<COpaque>()

fun CreateDIBSection(hdc: CValuesRef<*>?, pbmi: CValuesRef<*>?, usage: UInt, ppvBits: CValuesRef<*>?, hSection: CValuesRef<*>?, offset: UInt): COpaquePointer? = memScoped { CreateDIBSection(hdc?.getPointer(this), pbmi?.getPointer(this), usage, ppvBits?.getPointer(this), hSection?.getPointer(this), offset) }

fun GetDIBColorTable(hdc: CPointer<*>?, iStart: UInt, cEntries: UInt, prgbq: CPointer<*>?): UInt = proc(procs, 243, "GDI32.dll", "GetDIBColorTable").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), iStart.toInt(), cEntries.toInt(), address(prgbq)).toUInt()

fun GetDIBColorTable(hdc: CValuesRef<*>?, iStart: UInt, cEntries: UInt, prgbq: CValuesRef<*>?): UInt = memScoped { GetDIBColorTable(hdc?.getPointer(this), iStart, cEntries, prgbq?.getPointer(this)) }

fun SetDIBColorTable(hdc: CPointer<*>?, iStart: UInt, cEntries: UInt, prgbq: CPointer<*>?): UInt = proc(procs, 244, "GDI32.dll", "SetDIBColorTable").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), iStart.toInt(), cEntries.toInt(), address(prgbq)).toUInt()

fun SetDIBColorTable(hdc: CValuesRef<*>?, iStart: UInt, cEntries: UInt, prgbq: CValuesRef<*>?): UInt = memScoped { SetDIBColorTable(hdc?.getPointer(this), iStart, cEntries, prgbq?.getPointer(this)) }

fun SetColorAdjustment(hdc: CPointer<*>?, lpca: CPointer<*>?): Int = proc(procs, 245, "GDI32.dll", "SetColorAdjustment").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lpca))

fun SetColorAdjustment(hdc: CValuesRef<*>?, lpca: CValuesRef<*>?): Int = memScoped { SetColorAdjustment(hdc?.getPointer(this), lpca?.getPointer(this)) }

fun GetColorAdjustment(hdc: CPointer<*>?, lpca: CPointer<*>?): Int = proc(procs, 246, "GDI32.dll", "GetColorAdjustment").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lpca))

fun GetColorAdjustment(hdc: CValuesRef<*>?, lpca: CValuesRef<*>?): Int = memScoped { GetColorAdjustment(hdc?.getPointer(this), lpca?.getPointer(this)) }

fun CreateHalftonePalette(hdc: CPointer<*>?): COpaquePointer? = proc(procs, 247, "GDI32.dll", "CreateHalftonePalette").toCPointer<CFunction<(Long) -> Long>>()!!(address(hdc)).toCPointer<COpaque>()

fun CreateHalftonePalette(hdc: CValuesRef<*>?): COpaquePointer? = memScoped { CreateHalftonePalette(hdc?.getPointer(this)) }

fun AbortPath(hdc: CPointer<*>?): Int = proc(procs, 248, "GDI32.dll", "AbortPath").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun AbortPath(hdc: CValuesRef<*>?): Int = memScoped { AbortPath(hdc?.getPointer(this)) }

fun ArcTo(hdc: CPointer<*>?, left: Int, top: Int, right: Int, bottom: Int, xr1: Int, yr1: Int, xr2: Int, yr2: Int): Int = proc(procs, 249, "GDI32.dll", "ArcTo").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Int, Int) -> Int>>()!!(address(hdc), left, top, right, bottom, xr1, yr1, xr2, yr2)

fun ArcTo(hdc: CValuesRef<*>?, left: Int, top: Int, right: Int, bottom: Int, xr1: Int, yr1: Int, xr2: Int, yr2: Int): Int = memScoped { ArcTo(hdc?.getPointer(this), left, top, right, bottom, xr1, yr1, xr2, yr2) }

fun BeginPath(hdc: CPointer<*>?): Int = proc(procs, 250, "GDI32.dll", "BeginPath").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun BeginPath(hdc: CValuesRef<*>?): Int = memScoped { BeginPath(hdc?.getPointer(this)) }

fun CloseFigure(hdc: CPointer<*>?): Int = proc(procs, 251, "GDI32.dll", "CloseFigure").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun CloseFigure(hdc: CValuesRef<*>?): Int = memScoped { CloseFigure(hdc?.getPointer(this)) }

fun EndPath(hdc: CPointer<*>?): Int = proc(procs, 252, "GDI32.dll", "EndPath").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun EndPath(hdc: CValuesRef<*>?): Int = memScoped { EndPath(hdc?.getPointer(this)) }

fun FillPath(hdc: CPointer<*>?): Int = proc(procs, 253, "GDI32.dll", "FillPath").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun FillPath(hdc: CValuesRef<*>?): Int = memScoped { FillPath(hdc?.getPointer(this)) }

fun FlattenPath(hdc: CPointer<*>?): Int = proc(procs, 254, "GDI32.dll", "FlattenPath").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun FlattenPath(hdc: CValuesRef<*>?): Int = memScoped { FlattenPath(hdc?.getPointer(this)) }

fun GetPath(hdc: CPointer<*>?, apt: CPointer<*>?, aj: CPointer<*>?, cpt: Int): Int = proc(procs, 255, "GDI32.dll", "GetPath").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hdc), address(apt), address(aj), cpt)

fun GetPath(hdc: CValuesRef<*>?, apt: CValuesRef<*>?, aj: CValuesRef<*>?, cpt: Int): Int = memScoped { GetPath(hdc?.getPointer(this), apt?.getPointer(this), aj?.getPointer(this), cpt) }

fun PathToRegion(hdc: CPointer<*>?): COpaquePointer? = proc(procs, 256, "GDI32.dll", "PathToRegion").toCPointer<CFunction<(Long) -> Long>>()!!(address(hdc)).toCPointer<COpaque>()

fun PathToRegion(hdc: CValuesRef<*>?): COpaquePointer? = memScoped { PathToRegion(hdc?.getPointer(this)) }

fun PolyDraw(hdc: CPointer<*>?, apt: CPointer<*>?, aj: CPointer<*>?, cpt: Int): Int = proc(procs, 257, "GDI32.dll", "PolyDraw").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hdc), address(apt), address(aj), cpt)

fun PolyDraw(hdc: CValuesRef<*>?, apt: CValuesRef<*>?, aj: CValuesRef<*>?, cpt: Int): Int = memScoped { PolyDraw(hdc?.getPointer(this), apt?.getPointer(this), aj?.getPointer(this), cpt) }

fun SelectClipPath(hdc: CPointer<*>?, mode: Int): Int = proc(procs, 258, "GDI32.dll", "SelectClipPath").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), mode)

fun SelectClipPath(hdc: CValuesRef<*>?, mode: Int): Int = memScoped { SelectClipPath(hdc?.getPointer(this), mode) }

fun SetArcDirection(hdc: CPointer<*>?, dir: Int): Int = proc(procs, 259, "GDI32.dll", "SetArcDirection").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hdc), dir)

fun SetArcDirection(hdc: CValuesRef<*>?, dir: Int): Int = memScoped { SetArcDirection(hdc?.getPointer(this), dir) }

fun SetMiterLimit(hdc: CPointer<*>?, limit: Float, old: CPointer<*>?): Int = proc(procs, 260, "GDI32.dll", "SetMiterLimit").toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(hdc), limit, address(old))

fun SetMiterLimit(hdc: CValuesRef<*>?, limit: Float, old: CValuesRef<*>?): Int = memScoped { SetMiterLimit(hdc?.getPointer(this), limit, old?.getPointer(this)) }

fun StrokeAndFillPath(hdc: CPointer<*>?): Int = proc(procs, 261, "GDI32.dll", "StrokeAndFillPath").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun StrokeAndFillPath(hdc: CValuesRef<*>?): Int = memScoped { StrokeAndFillPath(hdc?.getPointer(this)) }

fun StrokePath(hdc: CPointer<*>?): Int = proc(procs, 262, "GDI32.dll", "StrokePath").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun StrokePath(hdc: CValuesRef<*>?): Int = memScoped { StrokePath(hdc?.getPointer(this)) }

fun WidenPath(hdc: CPointer<*>?): Int = proc(procs, 263, "GDI32.dll", "WidenPath").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun WidenPath(hdc: CValuesRef<*>?): Int = memScoped { WidenPath(hdc?.getPointer(this)) }

fun ExtCreatePen(iPenStyle: UInt, cWidth: UInt, plbrush: CPointer<*>?, cStyle: UInt, pstyle: CPointer<*>?): COpaquePointer? = proc(procs, 264, "GDI32.dll", "ExtCreatePen").toCPointer<CFunction<(Int, Int, Long, Int, Long) -> Long>>()!!(iPenStyle.toInt(), cWidth.toInt(), address(plbrush), cStyle.toInt(), address(pstyle)).toCPointer<COpaque>()

fun ExtCreatePen(iPenStyle: UInt, cWidth: UInt, plbrush: CValuesRef<*>?, cStyle: UInt, pstyle: CValuesRef<*>?): COpaquePointer? = memScoped { ExtCreatePen(iPenStyle, cWidth, plbrush?.getPointer(this), cStyle, pstyle?.getPointer(this)) }

fun GetMiterLimit(hdc: CPointer<*>?, plimit: CPointer<*>?): Int = proc(procs, 265, "GDI32.dll", "GetMiterLimit").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(plimit))

fun GetMiterLimit(hdc: CValuesRef<*>?, plimit: CValuesRef<*>?): Int = memScoped { GetMiterLimit(hdc?.getPointer(this), plimit?.getPointer(this)) }

fun GetArcDirection(hdc: CPointer<*>?): Int = proc(procs, 266, "GDI32.dll", "GetArcDirection").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun GetArcDirection(hdc: CValuesRef<*>?): Int = memScoped { GetArcDirection(hdc?.getPointer(this)) }

fun GetObjectW(h: CPointer<*>?, c: Int, pv: CPointer<*>?): Int = proc(procs, 267, "GDI32.dll", "GetObjectW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(h), c, address(pv))

fun GetObjectW(h: CValuesRef<*>?, c: Int, pv: CValuesRef<*>?): Int = memScoped { GetObjectW(h?.getPointer(this), c, pv?.getPointer(this)) }

fun MoveToEx(hdc: CPointer<*>?, x: Int, y: Int, lppt: CPointer<*>?): Int = proc(procs, 268, "GDI32.dll", "MoveToEx").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), x, y, address(lppt))

fun MoveToEx(hdc: CValuesRef<*>?, x: Int, y: Int, lppt: CValuesRef<*>?): Int = memScoped { MoveToEx(hdc?.getPointer(this), x, y, lppt?.getPointer(this)) }

fun TextOutA(hdc: CPointer<*>?, x: Int, y: Int, lpString: CPointer<*>?, c: Int): Int = proc(procs, 269, "GDI32.dll", "TextOutA").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(hdc), x, y, address(lpString), c)

fun TextOutA(hdc: CValuesRef<*>?, x: Int, y: Int, lpString: CValuesRef<*>?, c: Int): Int = memScoped { TextOutA(hdc?.getPointer(this), x, y, lpString?.getPointer(this), c) }

fun TextOutW(hdc: CPointer<*>?, x: Int, y: Int, lpString: CPointer<*>?, c: Int): Int = proc(procs, 270, "GDI32.dll", "TextOutW").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(hdc), x, y, address(lpString), c)

fun TextOutW(hdc: CValuesRef<*>?, x: Int, y: Int, lpString: CValuesRef<*>?, c: Int): Int = memScoped { TextOutW(hdc?.getPointer(this), x, y, lpString?.getPointer(this), c) }

fun ExtTextOutA(hdc: CPointer<*>?, x: Int, y: Int, options: UInt, lprect: CPointer<*>?, lpString: CPointer<*>?, c: UInt, lpDx: CPointer<*>?): Int = proc(procs, 271, "GDI32.dll", "ExtTextOutA").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Int, Long) -> Int>>()!!(address(hdc), x, y, options.toInt(), address(lprect), address(lpString), c.toInt(), address(lpDx))

fun ExtTextOutA(hdc: CValuesRef<*>?, x: Int, y: Int, options: UInt, lprect: CValuesRef<*>?, lpString: CValuesRef<*>?, c: UInt, lpDx: CValuesRef<*>?): Int = memScoped { ExtTextOutA(hdc?.getPointer(this), x, y, options, lprect?.getPointer(this), lpString?.getPointer(this), c, lpDx?.getPointer(this)) }

fun ExtTextOutW(hdc: CPointer<*>?, x: Int, y: Int, options: UInt, lprect: CPointer<*>?, lpString: CPointer<*>?, c: UInt, lpDx: CPointer<*>?): Int = proc(procs, 272, "GDI32.dll", "ExtTextOutW").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Int, Long) -> Int>>()!!(address(hdc), x, y, options.toInt(), address(lprect), address(lpString), c.toInt(), address(lpDx))

fun ExtTextOutW(hdc: CValuesRef<*>?, x: Int, y: Int, options: UInt, lprect: CValuesRef<*>?, lpString: CValuesRef<*>?, c: UInt, lpDx: CValuesRef<*>?): Int = memScoped { ExtTextOutW(hdc?.getPointer(this), x, y, options, lprect?.getPointer(this), lpString?.getPointer(this), c, lpDx?.getPointer(this)) }

fun PolyTextOutA(hdc: CPointer<*>?, ppt: CPointer<*>?, nstrings: Int): Int = proc(procs, 273, "GDI32.dll", "PolyTextOutA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hdc), address(ppt), nstrings)

fun PolyTextOutA(hdc: CValuesRef<*>?, ppt: CValuesRef<*>?, nstrings: Int): Int = memScoped { PolyTextOutA(hdc?.getPointer(this), ppt?.getPointer(this), nstrings) }

fun PolyTextOutW(hdc: CPointer<*>?, ppt: CPointer<*>?, nstrings: Int): Int = proc(procs, 274, "GDI32.dll", "PolyTextOutW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hdc), address(ppt), nstrings)

fun PolyTextOutW(hdc: CValuesRef<*>?, ppt: CValuesRef<*>?, nstrings: Int): Int = memScoped { PolyTextOutW(hdc?.getPointer(this), ppt?.getPointer(this), nstrings) }

fun CreatePolygonRgn(pptl: CPointer<*>?, cPoint: Int, iMode: Int): COpaquePointer? = proc(procs, 275, "GDI32.dll", "CreatePolygonRgn").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(pptl), cPoint, iMode).toCPointer<COpaque>()

fun CreatePolygonRgn(pptl: CValuesRef<*>?, cPoint: Int, iMode: Int): COpaquePointer? = memScoped { CreatePolygonRgn(pptl?.getPointer(this), cPoint, iMode) }

fun DPtoLP(hdc: CPointer<*>?, lppt: CPointer<*>?, c: Int): Int = proc(procs, 276, "GDI32.dll", "DPtoLP").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hdc), address(lppt), c)

fun DPtoLP(hdc: CValuesRef<*>?, lppt: CValuesRef<*>?, c: Int): Int = memScoped { DPtoLP(hdc?.getPointer(this), lppt?.getPointer(this), c) }

fun LPtoDP(hdc: CPointer<*>?, lppt: CPointer<*>?, c: Int): Int = proc(procs, 277, "GDI32.dll", "LPtoDP").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hdc), address(lppt), c)

fun LPtoDP(hdc: CValuesRef<*>?, lppt: CValuesRef<*>?, c: Int): Int = memScoped { LPtoDP(hdc?.getPointer(this), lppt?.getPointer(this), c) }

fun Polygon(hdc: CPointer<*>?, apt: CPointer<*>?, cpt: Int): Int = proc(procs, 278, "GDI32.dll", "Polygon").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hdc), address(apt), cpt)

fun Polygon(hdc: CValuesRef<*>?, apt: CValuesRef<*>?, cpt: Int): Int = memScoped { Polygon(hdc?.getPointer(this), apt?.getPointer(this), cpt) }

fun Polyline(hdc: CPointer<*>?, apt: CPointer<*>?, cpt: Int): Int = proc(procs, 279, "GDI32.dll", "Polyline").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hdc), address(apt), cpt)

fun Polyline(hdc: CValuesRef<*>?, apt: CValuesRef<*>?, cpt: Int): Int = memScoped { Polyline(hdc?.getPointer(this), apt?.getPointer(this), cpt) }

fun PolyBezier(hdc: CPointer<*>?, apt: CPointer<*>?, cpt: UInt): Int = proc(procs, 280, "GDI32.dll", "PolyBezier").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hdc), address(apt), cpt.toInt())

fun PolyBezier(hdc: CValuesRef<*>?, apt: CValuesRef<*>?, cpt: UInt): Int = memScoped { PolyBezier(hdc?.getPointer(this), apt?.getPointer(this), cpt) }

fun PolyBezierTo(hdc: CPointer<*>?, apt: CPointer<*>?, cpt: UInt): Int = proc(procs, 281, "GDI32.dll", "PolyBezierTo").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hdc), address(apt), cpt.toInt())

fun PolyBezierTo(hdc: CValuesRef<*>?, apt: CValuesRef<*>?, cpt: UInt): Int = memScoped { PolyBezierTo(hdc?.getPointer(this), apt?.getPointer(this), cpt) }

fun PolylineTo(hdc: CPointer<*>?, apt: CPointer<*>?, cpt: UInt): Int = proc(procs, 282, "GDI32.dll", "PolylineTo").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hdc), address(apt), cpt.toInt())

fun PolylineTo(hdc: CValuesRef<*>?, apt: CValuesRef<*>?, cpt: UInt): Int = memScoped { PolylineTo(hdc?.getPointer(this), apt?.getPointer(this), cpt) }

fun SetViewportExtEx(hdc: CPointer<*>?, x: Int, y: Int, lpsz: CPointer<*>?): Int = proc(procs, 283, "GDI32.dll", "SetViewportExtEx").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), x, y, address(lpsz))

fun SetViewportExtEx(hdc: CValuesRef<*>?, x: Int, y: Int, lpsz: CValuesRef<*>?): Int = memScoped { SetViewportExtEx(hdc?.getPointer(this), x, y, lpsz?.getPointer(this)) }

fun SetViewportOrgEx(hdc: CPointer<*>?, x: Int, y: Int, lppt: CPointer<*>?): Int = proc(procs, 284, "GDI32.dll", "SetViewportOrgEx").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), x, y, address(lppt))

fun SetViewportOrgEx(hdc: CValuesRef<*>?, x: Int, y: Int, lppt: CValuesRef<*>?): Int = memScoped { SetViewportOrgEx(hdc?.getPointer(this), x, y, lppt?.getPointer(this)) }

fun SetWindowExtEx(hdc: CPointer<*>?, x: Int, y: Int, lpsz: CPointer<*>?): Int = proc(procs, 285, "GDI32.dll", "SetWindowExtEx").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), x, y, address(lpsz))

fun SetWindowExtEx(hdc: CValuesRef<*>?, x: Int, y: Int, lpsz: CValuesRef<*>?): Int = memScoped { SetWindowExtEx(hdc?.getPointer(this), x, y, lpsz?.getPointer(this)) }

fun SetWindowOrgEx(hdc: CPointer<*>?, x: Int, y: Int, lppt: CPointer<*>?): Int = proc(procs, 286, "GDI32.dll", "SetWindowOrgEx").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), x, y, address(lppt))

fun SetWindowOrgEx(hdc: CValuesRef<*>?, x: Int, y: Int, lppt: CValuesRef<*>?): Int = memScoped { SetWindowOrgEx(hdc?.getPointer(this), x, y, lppt?.getPointer(this)) }

fun OffsetViewportOrgEx(hdc: CPointer<*>?, x: Int, y: Int, lppt: CPointer<*>?): Int = proc(procs, 287, "GDI32.dll", "OffsetViewportOrgEx").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), x, y, address(lppt))

fun OffsetViewportOrgEx(hdc: CValuesRef<*>?, x: Int, y: Int, lppt: CValuesRef<*>?): Int = memScoped { OffsetViewportOrgEx(hdc?.getPointer(this), x, y, lppt?.getPointer(this)) }

fun OffsetWindowOrgEx(hdc: CPointer<*>?, x: Int, y: Int, lppt: CPointer<*>?): Int = proc(procs, 288, "GDI32.dll", "OffsetWindowOrgEx").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), x, y, address(lppt))

fun OffsetWindowOrgEx(hdc: CValuesRef<*>?, x: Int, y: Int, lppt: CValuesRef<*>?): Int = memScoped { OffsetWindowOrgEx(hdc?.getPointer(this), x, y, lppt?.getPointer(this)) }

fun ScaleViewportExtEx(hdc: CPointer<*>?, xn: Int, dx: Int, yn: Int, yd: Int, lpsz: CPointer<*>?): Int = proc(procs, 289, "GDI32.dll", "ScaleViewportExtEx").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(hdc), xn, dx, yn, yd, address(lpsz))

fun ScaleViewportExtEx(hdc: CValuesRef<*>?, xn: Int, dx: Int, yn: Int, yd: Int, lpsz: CValuesRef<*>?): Int = memScoped { ScaleViewportExtEx(hdc?.getPointer(this), xn, dx, yn, yd, lpsz?.getPointer(this)) }

fun ScaleWindowExtEx(hdc: CPointer<*>?, xn: Int, xd: Int, yn: Int, yd: Int, lpsz: CPointer<*>?): Int = proc(procs, 290, "GDI32.dll", "ScaleWindowExtEx").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(hdc), xn, xd, yn, yd, address(lpsz))

fun ScaleWindowExtEx(hdc: CValuesRef<*>?, xn: Int, xd: Int, yn: Int, yd: Int, lpsz: CValuesRef<*>?): Int = memScoped { ScaleWindowExtEx(hdc?.getPointer(this), xn, xd, yn, yd, lpsz?.getPointer(this)) }

fun SetBitmapDimensionEx(hbm: CPointer<*>?, w: Int, h: Int, lpsz: CPointer<*>?): Int = proc(procs, 291, "GDI32.dll", "SetBitmapDimensionEx").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hbm), w, h, address(lpsz))

fun SetBitmapDimensionEx(hbm: CValuesRef<*>?, w: Int, h: Int, lpsz: CValuesRef<*>?): Int = memScoped { SetBitmapDimensionEx(hbm?.getPointer(this), w, h, lpsz?.getPointer(this)) }

fun SetBrushOrgEx(hdc: CPointer<*>?, x: Int, y: Int, lppt: CPointer<*>?): Int = proc(procs, 292, "GDI32.dll", "SetBrushOrgEx").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), x, y, address(lppt))

fun SetBrushOrgEx(hdc: CValuesRef<*>?, x: Int, y: Int, lppt: CValuesRef<*>?): Int = memScoped { SetBrushOrgEx(hdc?.getPointer(this), x, y, lppt?.getPointer(this)) }

fun GetTextFaceA(hdc: CPointer<*>?, c: Int, lpName: CPointer<*>?): Int = proc(procs, 293, "GDI32.dll", "GetTextFaceA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hdc), c, address(lpName))

fun GetTextFaceA(hdc: CValuesRef<*>?, c: Int, lpName: CValuesRef<*>?): Int = memScoped { GetTextFaceA(hdc?.getPointer(this), c, lpName?.getPointer(this)) }

fun GetTextFaceW(hdc: CPointer<*>?, c: Int, lpName: CPointer<*>?): Int = proc(procs, 294, "GDI32.dll", "GetTextFaceW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hdc), c, address(lpName))

fun GetTextFaceW(hdc: CValuesRef<*>?, c: Int, lpName: CValuesRef<*>?): Int = memScoped { GetTextFaceW(hdc?.getPointer(this), c, lpName?.getPointer(this)) }

fun GetKerningPairsA(hdc: CPointer<*>?, nPairs: UInt, lpKernPair: CPointer<*>?): UInt = proc(procs, 295, "GDI32.dll", "GetKerningPairsA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hdc), nPairs.toInt(), address(lpKernPair)).toUInt()

fun GetKerningPairsA(hdc: CValuesRef<*>?, nPairs: UInt, lpKernPair: CValuesRef<*>?): UInt = memScoped { GetKerningPairsA(hdc?.getPointer(this), nPairs, lpKernPair?.getPointer(this)) }

fun GetKerningPairsW(hdc: CPointer<*>?, nPairs: UInt, lpKernPair: CPointer<*>?): UInt = proc(procs, 296, "GDI32.dll", "GetKerningPairsW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hdc), nPairs.toInt(), address(lpKernPair)).toUInt()

fun GetKerningPairsW(hdc: CValuesRef<*>?, nPairs: UInt, lpKernPair: CValuesRef<*>?): UInt = memScoped { GetKerningPairsW(hdc?.getPointer(this), nPairs, lpKernPair?.getPointer(this)) }

fun GetDCOrgEx(hdc: CPointer<*>?, lppt: CPointer<*>?): Int = proc(procs, 297, "GDI32.dll", "GetDCOrgEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lppt))

fun GetDCOrgEx(hdc: CValuesRef<*>?, lppt: CValuesRef<*>?): Int = memScoped { GetDCOrgEx(hdc?.getPointer(this), lppt?.getPointer(this)) }

fun FixBrushOrgEx(hdc: CPointer<*>?, x: Int, y: Int, ptl: CPointer<*>?): Int = proc(procs, 298, "GDI32.dll", "FixBrushOrgEx").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hdc), x, y, address(ptl))

fun FixBrushOrgEx(hdc: CValuesRef<*>?, x: Int, y: Int, ptl: CValuesRef<*>?): Int = memScoped { FixBrushOrgEx(hdc?.getPointer(this), x, y, ptl?.getPointer(this)) }

fun UnrealizeObject(h: CPointer<*>?): Int = proc(procs, 299, "GDI32.dll", "UnrealizeObject").toCPointer<CFunction<(Long) -> Int>>()!!(address(h))

fun UnrealizeObject(h: CValuesRef<*>?): Int = memScoped { UnrealizeObject(h?.getPointer(this)) }

fun GdiFlush(): Int = proc(procs, 300, "GDI32.dll", "GdiFlush").toCPointer<CFunction<() -> Int>>()!!()

fun GdiSetBatchLimit(dw: UInt): UInt = proc(procs, 301, "GDI32.dll", "GdiSetBatchLimit").toCPointer<CFunction<(Int) -> Int>>()!!(dw.toInt()).toUInt()

fun GdiGetBatchLimit(): UInt = proc(procs, 302, "GDI32.dll", "GdiGetBatchLimit").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun wglSwapMultipleBuffers(param0: UInt, param1: CPointer<*>?): UInt = proc(procs, 303, "OPENGL32.dll", "wglSwapMultipleBuffers").toCPointer<CFunction<(Int, Long) -> Int>>()!!(param0.toInt(), address(param1)).toUInt()

fun wglSwapMultipleBuffers(param0: UInt, param1: CValuesRef<*>?): UInt = memScoped { wglSwapMultipleBuffers(param0, param1?.getPointer(this)) }

fun CreateFontPackage(puchSrcBuffer: CPointer<*>?, ulSrcBufferSize: UInt, ppuchFontPackageBuffer: CPointer<*>?, pulFontPackageBufferSize: CPointer<*>?, pulBytesWritten: CPointer<*>?, usFlag: UShort, usTTCIndex: UShort, usSubsetFormat: UShort, usSubsetLanguage: UShort, usSubsetPlatform: Short, usSubsetEncoding: Short, pusSubsetKeepList: CPointer<*>?, usSubsetListCount: UShort, lpfnAllocate: CPointer<*>?, lpfnReAllocate: CPointer<*>?, lpfnFree: CPointer<*>?, lpvReserved: CPointer<*>?): UInt = proc(procs, 304, "FONTSUB.dll", "CreateFontPackage").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Int, Int, Int, Int, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(puchSrcBuffer), ulSrcBufferSize.toInt(), address(ppuchFontPackageBuffer), address(pulFontPackageBufferSize), address(pulBytesWritten), usFlag.toInt(), usTTCIndex.toInt(), usSubsetFormat.toInt(), usSubsetLanguage.toInt(), usSubsetPlatform.toInt(), usSubsetEncoding.toInt(), address(pusSubsetKeepList), usSubsetListCount.toInt(), address(lpfnAllocate), address(lpfnReAllocate), address(lpfnFree), address(lpvReserved)).toUInt()

fun CreateFontPackage(puchSrcBuffer: CValuesRef<*>?, ulSrcBufferSize: UInt, ppuchFontPackageBuffer: CValuesRef<*>?, pulFontPackageBufferSize: CValuesRef<*>?, pulBytesWritten: CValuesRef<*>?, usFlag: UShort, usTTCIndex: UShort, usSubsetFormat: UShort, usSubsetLanguage: UShort, usSubsetPlatform: Short, usSubsetEncoding: Short, pusSubsetKeepList: CValuesRef<*>?, usSubsetListCount: UShort, lpfnAllocate: CValuesRef<*>?, lpfnReAllocate: CValuesRef<*>?, lpfnFree: CValuesRef<*>?, lpvReserved: CValuesRef<*>?): UInt = memScoped { CreateFontPackage(puchSrcBuffer?.getPointer(this), ulSrcBufferSize, ppuchFontPackageBuffer?.getPointer(this), pulFontPackageBufferSize?.getPointer(this), pulBytesWritten?.getPointer(this), usFlag, usTTCIndex, usSubsetFormat, usSubsetLanguage, usSubsetPlatform, usSubsetEncoding, pusSubsetKeepList?.getPointer(this), usSubsetListCount, lpfnAllocate?.getPointer(this), lpfnReAllocate?.getPointer(this), lpfnFree?.getPointer(this), lpvReserved?.getPointer(this)) }

fun MergeFontPackage(puchMergeFontBuffer: CPointer<*>?, ulMergeFontBufferSize: UInt, puchFontPackageBuffer: CPointer<*>?, ulFontPackageBufferSize: UInt, ppuchDestBuffer: CPointer<*>?, pulDestBufferSize: CPointer<*>?, pulBytesWritten: CPointer<*>?, usMode: UShort, lpfnAllocate: CPointer<*>?, lpfnReAllocate: CPointer<*>?, lpfnFree: CPointer<*>?, lpvReserved: CPointer<*>?): UInt = proc(procs, 305, "FONTSUB.dll", "MergeFontPackage").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(puchMergeFontBuffer), ulMergeFontBufferSize.toInt(), address(puchFontPackageBuffer), ulFontPackageBufferSize.toInt(), address(ppuchDestBuffer), address(pulDestBufferSize), address(pulBytesWritten), usMode.toInt(), address(lpfnAllocate), address(lpfnReAllocate), address(lpfnFree), address(lpvReserved)).toUInt()

fun MergeFontPackage(puchMergeFontBuffer: CValuesRef<*>?, ulMergeFontBufferSize: UInt, puchFontPackageBuffer: CValuesRef<*>?, ulFontPackageBufferSize: UInt, ppuchDestBuffer: CValuesRef<*>?, pulDestBufferSize: CValuesRef<*>?, pulBytesWritten: CValuesRef<*>?, usMode: UShort, lpfnAllocate: CValuesRef<*>?, lpfnReAllocate: CValuesRef<*>?, lpfnFree: CValuesRef<*>?, lpvReserved: CValuesRef<*>?): UInt = memScoped { MergeFontPackage(puchMergeFontBuffer?.getPointer(this), ulMergeFontBufferSize, puchFontPackageBuffer?.getPointer(this), ulFontPackageBufferSize, ppuchDestBuffer?.getPointer(this), pulDestBufferSize?.getPointer(this), pulBytesWritten?.getPointer(this), usMode, lpfnAllocate?.getPointer(this), lpfnReAllocate?.getPointer(this), lpfnFree?.getPointer(this), lpvReserved?.getPointer(this)) }

fun TTEmbedFont(hDC: CPointer<*>?, ulFlags: UInt, ulCharSet: UInt, pulPrivStatus: CPointer<*>?, pulStatus: CPointer<*>?, lpfnWriteToStream: CPointer<*>?, lpvWriteStream: CPointer<*>?, pusCharCodeSet: CPointer<*>?, usCharCodeCount: UShort, usLanguage: UShort, pTTEmbedInfo: CPointer<*>?): Int = proc(procs, 306, "t2embed.dll", "TTEmbedFont").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(hDC), ulFlags.toInt(), ulCharSet.toInt(), address(pulPrivStatus), address(pulStatus), address(lpfnWriteToStream), address(lpvWriteStream), address(pusCharCodeSet), usCharCodeCount.toInt(), usLanguage.toInt(), address(pTTEmbedInfo))

fun TTEmbedFont(hDC: CValuesRef<*>?, ulFlags: UInt, ulCharSet: UInt, pulPrivStatus: CValuesRef<*>?, pulStatus: CValuesRef<*>?, lpfnWriteToStream: CValuesRef<*>?, lpvWriteStream: CValuesRef<*>?, pusCharCodeSet: CValuesRef<*>?, usCharCodeCount: UShort, usLanguage: UShort, pTTEmbedInfo: CValuesRef<*>?): Int = memScoped { TTEmbedFont(hDC?.getPointer(this), ulFlags, ulCharSet, pulPrivStatus?.getPointer(this), pulStatus?.getPointer(this), lpfnWriteToStream?.getPointer(this), lpvWriteStream?.getPointer(this), pusCharCodeSet?.getPointer(this), usCharCodeCount, usLanguage, pTTEmbedInfo?.getPointer(this)) }

fun TTEmbedFontFromFileA(hDC: CPointer<*>?, szFontFileName: CPointer<*>?, usTTCIndex: UShort, ulFlags: UInt, ulCharSet: UInt, pulPrivStatus: CPointer<*>?, pulStatus: CPointer<*>?, lpfnWriteToStream: CPointer<*>?, lpvWriteStream: CPointer<*>?, pusCharCodeSet: CPointer<*>?, usCharCodeCount: UShort, usLanguage: UShort, pTTEmbedInfo: CPointer<*>?): Int = proc(procs, 307, "t2embed.dll", "TTEmbedFontFromFileA").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(hDC), address(szFontFileName), usTTCIndex.toInt(), ulFlags.toInt(), ulCharSet.toInt(), address(pulPrivStatus), address(pulStatus), address(lpfnWriteToStream), address(lpvWriteStream), address(pusCharCodeSet), usCharCodeCount.toInt(), usLanguage.toInt(), address(pTTEmbedInfo))

fun TTEmbedFontFromFileA(hDC: CValuesRef<*>?, szFontFileName: CValuesRef<*>?, usTTCIndex: UShort, ulFlags: UInt, ulCharSet: UInt, pulPrivStatus: CValuesRef<*>?, pulStatus: CValuesRef<*>?, lpfnWriteToStream: CValuesRef<*>?, lpvWriteStream: CValuesRef<*>?, pusCharCodeSet: CValuesRef<*>?, usCharCodeCount: UShort, usLanguage: UShort, pTTEmbedInfo: CValuesRef<*>?): Int = memScoped { TTEmbedFontFromFileA(hDC?.getPointer(this), szFontFileName?.getPointer(this), usTTCIndex, ulFlags, ulCharSet, pulPrivStatus?.getPointer(this), pulStatus?.getPointer(this), lpfnWriteToStream?.getPointer(this), lpvWriteStream?.getPointer(this), pusCharCodeSet?.getPointer(this), usCharCodeCount, usLanguage, pTTEmbedInfo?.getPointer(this)) }

fun TTLoadEmbeddedFont(phFontReference: CPointer<*>?, ulFlags: UInt, pulPrivStatus: CPointer<*>?, ulPrivs: UInt, pulStatus: CPointer<*>?, lpfnReadFromStream: CPointer<*>?, lpvReadStream: CPointer<*>?, szWinFamilyName: CPointer<*>?, szMacFamilyName: CPointer<*>?, pTTLoadInfo: CPointer<*>?): Int = proc(procs, 308, "t2embed.dll", "TTLoadEmbeddedFont").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(phFontReference), ulFlags.toInt(), address(pulPrivStatus), ulPrivs.toInt(), address(pulStatus), address(lpfnReadFromStream), address(lpvReadStream), address(szWinFamilyName), address(szMacFamilyName), address(pTTLoadInfo))

fun TTLoadEmbeddedFont(phFontReference: CValuesRef<*>?, ulFlags: UInt, pulPrivStatus: CValuesRef<*>?, ulPrivs: UInt, pulStatus: CValuesRef<*>?, lpfnReadFromStream: CValuesRef<*>?, lpvReadStream: CValuesRef<*>?, szWinFamilyName: CValuesRef<*>?, szMacFamilyName: CValuesRef<*>?, pTTLoadInfo: CValuesRef<*>?): Int = memScoped { TTLoadEmbeddedFont(phFontReference?.getPointer(this), ulFlags, pulPrivStatus?.getPointer(this), ulPrivs, pulStatus?.getPointer(this), lpfnReadFromStream?.getPointer(this), lpvReadStream?.getPointer(this), szWinFamilyName?.getPointer(this), szMacFamilyName?.getPointer(this), pTTLoadInfo?.getPointer(this)) }

fun TTGetEmbeddedFontInfo(ulFlags: UInt, pulPrivStatus: CPointer<*>?, ulPrivs: UInt, pulStatus: CPointer<*>?, lpfnReadFromStream: CPointer<*>?, lpvReadStream: CPointer<*>?, pTTLoadInfo: CPointer<*>?): Int = proc(procs, 309, "t2embed.dll", "TTGetEmbeddedFontInfo").toCPointer<CFunction<(Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(ulFlags.toInt(), address(pulPrivStatus), ulPrivs.toInt(), address(pulStatus), address(lpfnReadFromStream), address(lpvReadStream), address(pTTLoadInfo))

fun TTGetEmbeddedFontInfo(ulFlags: UInt, pulPrivStatus: CValuesRef<*>?, ulPrivs: UInt, pulStatus: CValuesRef<*>?, lpfnReadFromStream: CValuesRef<*>?, lpvReadStream: CValuesRef<*>?, pTTLoadInfo: CValuesRef<*>?): Int = memScoped { TTGetEmbeddedFontInfo(ulFlags, pulPrivStatus?.getPointer(this), ulPrivs, pulStatus?.getPointer(this), lpfnReadFromStream?.getPointer(this), lpvReadStream?.getPointer(this), pTTLoadInfo?.getPointer(this)) }

fun TTDeleteEmbeddedFont(hFontReference: CPointer<*>?, ulFlags: UInt, pulStatus: CPointer<*>?): Int = proc(procs, 310, "t2embed.dll", "TTDeleteEmbeddedFont").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hFontReference), ulFlags.toInt(), address(pulStatus))

fun TTDeleteEmbeddedFont(hFontReference: CValuesRef<*>?, ulFlags: UInt, pulStatus: CValuesRef<*>?): Int = memScoped { TTDeleteEmbeddedFont(hFontReference?.getPointer(this), ulFlags, pulStatus?.getPointer(this)) }

fun TTGetEmbeddingType(hDC: CPointer<*>?, pulEmbedType: CPointer<*>?): Int = proc(procs, 311, "t2embed.dll", "TTGetEmbeddingType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDC), address(pulEmbedType))

fun TTGetEmbeddingType(hDC: CValuesRef<*>?, pulEmbedType: CValuesRef<*>?): Int = memScoped { TTGetEmbeddingType(hDC?.getPointer(this), pulEmbedType?.getPointer(this)) }

fun TTCharToUnicode(hDC: CPointer<*>?, pucCharCodes: CPointer<*>?, ulCharCodeSize: UInt, pusShortCodes: CPointer<*>?, ulShortCodeSize: UInt, ulFlags: UInt): Int = proc(procs, 312, "t2embed.dll", "TTCharToUnicode").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(hDC), address(pucCharCodes), ulCharCodeSize.toInt(), address(pusShortCodes), ulShortCodeSize.toInt(), ulFlags.toInt())

fun TTCharToUnicode(hDC: CValuesRef<*>?, pucCharCodes: CValuesRef<*>?, ulCharCodeSize: UInt, pusShortCodes: CValuesRef<*>?, ulShortCodeSize: UInt, ulFlags: UInt): Int = memScoped { TTCharToUnicode(hDC?.getPointer(this), pucCharCodes?.getPointer(this), ulCharCodeSize, pusShortCodes?.getPointer(this), ulShortCodeSize, ulFlags) }

fun TTRunValidationTests(hDC: CPointer<*>?, pTestParam: CPointer<*>?): Int = proc(procs, 313, "t2embed.dll", "TTRunValidationTests").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDC), address(pTestParam))

fun TTRunValidationTests(hDC: CValuesRef<*>?, pTestParam: CValuesRef<*>?): Int = memScoped { TTRunValidationTests(hDC?.getPointer(this), pTestParam?.getPointer(this)) }

fun TTIsEmbeddingEnabled(hDC: CPointer<*>?, pbEnabled: CPointer<*>?): Int = proc(procs, 314, "t2embed.dll", "TTIsEmbeddingEnabled").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDC), address(pbEnabled))

fun TTIsEmbeddingEnabled(hDC: CValuesRef<*>?, pbEnabled: CValuesRef<*>?): Int = memScoped { TTIsEmbeddingEnabled(hDC?.getPointer(this), pbEnabled?.getPointer(this)) }

fun TTIsEmbeddingEnabledForFacename(lpszFacename: CPointer<*>?, pbEnabled: CPointer<*>?): Int = proc(procs, 315, "t2embed.dll", "TTIsEmbeddingEnabledForFacename").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpszFacename), address(pbEnabled))

fun TTIsEmbeddingEnabledForFacename(lpszFacename: CValuesRef<*>?, pbEnabled: CValuesRef<*>?): Int = memScoped { TTIsEmbeddingEnabledForFacename(lpszFacename?.getPointer(this), pbEnabled?.getPointer(this)) }

fun TTEnableEmbeddingForFacename(lpszFacename: CPointer<*>?, bEnable: Int): Int = proc(procs, 316, "t2embed.dll", "TTEnableEmbeddingForFacename").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpszFacename), bEnable)

fun TTEnableEmbeddingForFacename(lpszFacename: CValuesRef<*>?, bEnable: Int): Int = memScoped { TTEnableEmbeddingForFacename(lpszFacename?.getPointer(this), bEnable) }

fun TTEmbedFontEx(hDC: CPointer<*>?, ulFlags: UInt, ulCharSet: UInt, pulPrivStatus: CPointer<*>?, pulStatus: CPointer<*>?, lpfnWriteToStream: CPointer<*>?, lpvWriteStream: CPointer<*>?, pulCharCodeSet: CPointer<*>?, usCharCodeCount: UShort, usLanguage: UShort, pTTEmbedInfo: CPointer<*>?): Int = proc(procs, 317, "t2embed.dll", "TTEmbedFontEx").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(hDC), ulFlags.toInt(), ulCharSet.toInt(), address(pulPrivStatus), address(pulStatus), address(lpfnWriteToStream), address(lpvWriteStream), address(pulCharCodeSet), usCharCodeCount.toInt(), usLanguage.toInt(), address(pTTEmbedInfo))

fun TTEmbedFontEx(hDC: CValuesRef<*>?, ulFlags: UInt, ulCharSet: UInt, pulPrivStatus: CValuesRef<*>?, pulStatus: CValuesRef<*>?, lpfnWriteToStream: CValuesRef<*>?, lpvWriteStream: CValuesRef<*>?, pulCharCodeSet: CValuesRef<*>?, usCharCodeCount: UShort, usLanguage: UShort, pTTEmbedInfo: CValuesRef<*>?): Int = memScoped { TTEmbedFontEx(hDC?.getPointer(this), ulFlags, ulCharSet, pulPrivStatus?.getPointer(this), pulStatus?.getPointer(this), lpfnWriteToStream?.getPointer(this), lpvWriteStream?.getPointer(this), pulCharCodeSet?.getPointer(this), usCharCodeCount, usLanguage, pTTEmbedInfo?.getPointer(this)) }

fun TTRunValidationTestsEx(hDC: CPointer<*>?, pTestParam: CPointer<*>?): Int = proc(procs, 318, "t2embed.dll", "TTRunValidationTestsEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDC), address(pTestParam))

fun TTRunValidationTestsEx(hDC: CValuesRef<*>?, pTestParam: CValuesRef<*>?): Int = memScoped { TTRunValidationTestsEx(hDC?.getPointer(this), pTestParam?.getPointer(this)) }

fun TTGetNewFontName(phFontReference: CPointer<*>?, wzWinFamilyName: CPointer<*>?, cchMaxWinName: Int, szMacFamilyName: CPointer<*>?, cchMaxMacName: Int): Int = proc(procs, 319, "t2embed.dll", "TTGetNewFontName").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(phFontReference), address(wzWinFamilyName), cchMaxWinName, address(szMacFamilyName), cchMaxMacName)

fun TTGetNewFontName(phFontReference: CValuesRef<*>?, wzWinFamilyName: CValuesRef<*>?, cchMaxWinName: Int, szMacFamilyName: CValuesRef<*>?, cchMaxMacName: Int): Int = memScoped { TTGetNewFontName(phFontReference?.getPointer(this), wzWinFamilyName?.getPointer(this), cchMaxWinName, szMacFamilyName?.getPointer(this), cchMaxMacName) }

fun DrawEdge(hdc: CPointer<*>?, qrc: CPointer<*>?, edge: UInt, grfFlags: UInt): Int = proc(procs, 320, "USER32.dll", "DrawEdge").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hdc), address(qrc), edge.toInt(), grfFlags.toInt())

fun DrawEdge(hdc: CValuesRef<*>?, qrc: CValuesRef<*>?, edge: UInt, grfFlags: UInt): Int = memScoped { DrawEdge(hdc?.getPointer(this), qrc?.getPointer(this), edge, grfFlags) }

fun DrawFrameControl(hdc: CPointer<*>?, lprc: CPointer<*>?, uType: UInt, uState: UInt): Int = proc(procs, 321, "USER32.dll", "DrawFrameControl").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hdc), address(lprc), uType.toInt(), uState.toInt())

fun DrawFrameControl(hdc: CValuesRef<*>?, lprc: CValuesRef<*>?, uType: UInt, uState: UInt): Int = memScoped { DrawFrameControl(hdc?.getPointer(this), lprc?.getPointer(this), uType, uState) }

fun DrawCaption(hwnd: CPointer<*>?, hdc: CPointer<*>?, lprect: CPointer<*>?, flags: UInt): Int = proc(procs, 322, "USER32.dll", "DrawCaption").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hwnd), address(hdc), address(lprect), flags.toInt())

fun DrawCaption(hwnd: CValuesRef<*>?, hdc: CValuesRef<*>?, lprect: CValuesRef<*>?, flags: UInt): Int = memScoped { DrawCaption(hwnd?.getPointer(this), hdc?.getPointer(this), lprect?.getPointer(this), flags) }

fun DrawAnimatedRects(hwnd: CPointer<*>?, idAni: Int, lprcFrom: CPointer<*>?, lprcTo: CPointer<*>?): Int = proc(procs, 323, "USER32.dll", "DrawAnimatedRects").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hwnd), idAni, address(lprcFrom), address(lprcTo))

fun DrawAnimatedRects(hwnd: CValuesRef<*>?, idAni: Int, lprcFrom: CValuesRef<*>?, lprcTo: CValuesRef<*>?): Int = memScoped { DrawAnimatedRects(hwnd?.getPointer(this), idAni, lprcFrom?.getPointer(this), lprcTo?.getPointer(this)) }

fun DrawTextA(hdc: CPointer<*>?, lpchText: CPointer<*>?, cchText: Int, lprc: CPointer<*>?, format: UInt): Int = proc(procs, 324, "USER32.dll", "DrawTextA").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(hdc), address(lpchText), cchText, address(lprc), format.toInt())

fun DrawTextA(hdc: CValuesRef<*>?, lpchText: CValuesRef<*>?, cchText: Int, lprc: CValuesRef<*>?, format: UInt): Int = memScoped { DrawTextA(hdc?.getPointer(this), lpchText?.getPointer(this), cchText, lprc?.getPointer(this), format) }

fun DrawTextW(hdc: CPointer<*>?, lpchText: CPointer<*>?, cchText: Int, lprc: CPointer<*>?, format: UInt): Int = proc(procs, 325, "USER32.dll", "DrawTextW").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(hdc), address(lpchText), cchText, address(lprc), format.toInt())

fun DrawTextW(hdc: CValuesRef<*>?, lpchText: CValuesRef<*>?, cchText: Int, lprc: CValuesRef<*>?, format: UInt): Int = memScoped { DrawTextW(hdc?.getPointer(this), lpchText?.getPointer(this), cchText, lprc?.getPointer(this), format) }

fun DrawTextExA(hdc: CPointer<*>?, lpchText: CPointer<*>?, cchText: Int, lprc: CPointer<*>?, format: UInt, lpdtp: CPointer<*>?): Int = proc(procs, 326, "USER32.dll", "DrawTextExA").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(hdc), address(lpchText), cchText, address(lprc), format.toInt(), address(lpdtp))

fun DrawTextExA(hdc: CValuesRef<*>?, lpchText: CValuesRef<*>?, cchText: Int, lprc: CValuesRef<*>?, format: UInt, lpdtp: CValuesRef<*>?): Int = memScoped { DrawTextExA(hdc?.getPointer(this), lpchText?.getPointer(this), cchText, lprc?.getPointer(this), format, lpdtp?.getPointer(this)) }

fun DrawTextExW(hdc: CPointer<*>?, lpchText: CPointer<*>?, cchText: Int, lprc: CPointer<*>?, format: UInt, lpdtp: CPointer<*>?): Int = proc(procs, 327, "USER32.dll", "DrawTextExW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(hdc), address(lpchText), cchText, address(lprc), format.toInt(), address(lpdtp))

fun DrawTextExW(hdc: CValuesRef<*>?, lpchText: CValuesRef<*>?, cchText: Int, lprc: CValuesRef<*>?, format: UInt, lpdtp: CValuesRef<*>?): Int = memScoped { DrawTextExW(hdc?.getPointer(this), lpchText?.getPointer(this), cchText, lprc?.getPointer(this), format, lpdtp?.getPointer(this)) }

fun GrayStringA(hDC: CPointer<*>?, hBrush: CPointer<*>?, lpOutputFunc: CPointer<*>?, lpData: Long, nCount: Int, X: Int, Y: Int, nWidth: Int, nHeight: Int): Int = proc(procs, 328, "USER32.dll", "GrayStringA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(hDC), address(hBrush), address(lpOutputFunc), lpData, nCount, X, Y, nWidth, nHeight)

fun GrayStringA(hDC: CValuesRef<*>?, hBrush: CValuesRef<*>?, lpOutputFunc: CValuesRef<*>?, lpData: Long, nCount: Int, X: Int, Y: Int, nWidth: Int, nHeight: Int): Int = memScoped { GrayStringA(hDC?.getPointer(this), hBrush?.getPointer(this), lpOutputFunc?.getPointer(this), lpData, nCount, X, Y, nWidth, nHeight) }

fun GrayStringW(hDC: CPointer<*>?, hBrush: CPointer<*>?, lpOutputFunc: CPointer<*>?, lpData: Long, nCount: Int, X: Int, Y: Int, nWidth: Int, nHeight: Int): Int = proc(procs, 329, "USER32.dll", "GrayStringW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(hDC), address(hBrush), address(lpOutputFunc), lpData, nCount, X, Y, nWidth, nHeight)

fun GrayStringW(hDC: CValuesRef<*>?, hBrush: CValuesRef<*>?, lpOutputFunc: CValuesRef<*>?, lpData: Long, nCount: Int, X: Int, Y: Int, nWidth: Int, nHeight: Int): Int = memScoped { GrayStringW(hDC?.getPointer(this), hBrush?.getPointer(this), lpOutputFunc?.getPointer(this), lpData, nCount, X, Y, nWidth, nHeight) }

fun DrawStateA(hdc: CPointer<*>?, hbrFore: CPointer<*>?, qfnCallBack: CPointer<*>?, lData: Long, wData: ULong, x: Int, y: Int, cx: Int, cy: Int, uFlags: UInt): Int = proc(procs, 330, "USER32.dll", "DrawStateA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(hdc), address(hbrFore), address(qfnCallBack), lData, wData.toLong(), x, y, cx, cy, uFlags.toInt())

fun DrawStateA(hdc: CValuesRef<*>?, hbrFore: CValuesRef<*>?, qfnCallBack: CValuesRef<*>?, lData: Long, wData: ULong, x: Int, y: Int, cx: Int, cy: Int, uFlags: UInt): Int = memScoped { DrawStateA(hdc?.getPointer(this), hbrFore?.getPointer(this), qfnCallBack?.getPointer(this), lData, wData, x, y, cx, cy, uFlags) }

fun DrawStateW(hdc: CPointer<*>?, hbrFore: CPointer<*>?, qfnCallBack: CPointer<*>?, lData: Long, wData: ULong, x: Int, y: Int, cx: Int, cy: Int, uFlags: UInt): Int = proc(procs, 331, "USER32.dll", "DrawStateW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(hdc), address(hbrFore), address(qfnCallBack), lData, wData.toLong(), x, y, cx, cy, uFlags.toInt())

fun DrawStateW(hdc: CValuesRef<*>?, hbrFore: CValuesRef<*>?, qfnCallBack: CValuesRef<*>?, lData: Long, wData: ULong, x: Int, y: Int, cx: Int, cy: Int, uFlags: UInt): Int = memScoped { DrawStateW(hdc?.getPointer(this), hbrFore?.getPointer(this), qfnCallBack?.getPointer(this), lData, wData, x, y, cx, cy, uFlags) }

fun TabbedTextOutA(hdc: CPointer<*>?, x: Int, y: Int, lpString: CPointer<*>?, chCount: Int, nTabPositions: Int, lpnTabStopPositions: CPointer<*>?, nTabOrigin: Int): Int = proc(procs, 332, "USER32.dll", "TabbedTextOutA").toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long, Int) -> Int>>()!!(address(hdc), x, y, address(lpString), chCount, nTabPositions, address(lpnTabStopPositions), nTabOrigin)

fun TabbedTextOutA(hdc: CValuesRef<*>?, x: Int, y: Int, lpString: CValuesRef<*>?, chCount: Int, nTabPositions: Int, lpnTabStopPositions: CValuesRef<*>?, nTabOrigin: Int): Int = memScoped { TabbedTextOutA(hdc?.getPointer(this), x, y, lpString?.getPointer(this), chCount, nTabPositions, lpnTabStopPositions?.getPointer(this), nTabOrigin) }

fun TabbedTextOutW(hdc: CPointer<*>?, x: Int, y: Int, lpString: CPointer<*>?, chCount: Int, nTabPositions: Int, lpnTabStopPositions: CPointer<*>?, nTabOrigin: Int): Int = proc(procs, 333, "USER32.dll", "TabbedTextOutW").toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long, Int) -> Int>>()!!(address(hdc), x, y, address(lpString), chCount, nTabPositions, address(lpnTabStopPositions), nTabOrigin)

fun TabbedTextOutW(hdc: CValuesRef<*>?, x: Int, y: Int, lpString: CValuesRef<*>?, chCount: Int, nTabPositions: Int, lpnTabStopPositions: CValuesRef<*>?, nTabOrigin: Int): Int = memScoped { TabbedTextOutW(hdc?.getPointer(this), x, y, lpString?.getPointer(this), chCount, nTabPositions, lpnTabStopPositions?.getPointer(this), nTabOrigin) }

fun GetTabbedTextExtentA(hdc: CPointer<*>?, lpString: CPointer<*>?, chCount: Int, nTabPositions: Int, lpnTabStopPositions: CPointer<*>?): UInt = proc(procs, 334, "USER32.dll", "GetTabbedTextExtentA").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(hdc), address(lpString), chCount, nTabPositions, address(lpnTabStopPositions)).toUInt()

fun GetTabbedTextExtentA(hdc: CValuesRef<*>?, lpString: CValuesRef<*>?, chCount: Int, nTabPositions: Int, lpnTabStopPositions: CValuesRef<*>?): UInt = memScoped { GetTabbedTextExtentA(hdc?.getPointer(this), lpString?.getPointer(this), chCount, nTabPositions, lpnTabStopPositions?.getPointer(this)) }

fun GetTabbedTextExtentW(hdc: CPointer<*>?, lpString: CPointer<*>?, chCount: Int, nTabPositions: Int, lpnTabStopPositions: CPointer<*>?): UInt = proc(procs, 335, "USER32.dll", "GetTabbedTextExtentW").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(hdc), address(lpString), chCount, nTabPositions, address(lpnTabStopPositions)).toUInt()

fun GetTabbedTextExtentW(hdc: CValuesRef<*>?, lpString: CValuesRef<*>?, chCount: Int, nTabPositions: Int, lpnTabStopPositions: CValuesRef<*>?): UInt = memScoped { GetTabbedTextExtentW(hdc?.getPointer(this), lpString?.getPointer(this), chCount, nTabPositions, lpnTabStopPositions?.getPointer(this)) }

fun UpdateWindow(hWnd: CPointer<*>?): Int = proc(procs, 336, "USER32.dll", "UpdateWindow").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWnd))

fun UpdateWindow(hWnd: CValuesRef<*>?): Int = memScoped { UpdateWindow(hWnd?.getPointer(this)) }

fun PaintDesktop(hdc: CPointer<*>?): Int = proc(procs, 337, "USER32.dll", "PaintDesktop").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun PaintDesktop(hdc: CValuesRef<*>?): Int = memScoped { PaintDesktop(hdc?.getPointer(this)) }

fun WindowFromDC(hDC: CPointer<*>?): COpaquePointer? = proc(procs, 338, "USER32.dll", "WindowFromDC").toCPointer<CFunction<(Long) -> Long>>()!!(address(hDC)).toCPointer<COpaque>()

fun WindowFromDC(hDC: CValuesRef<*>?): COpaquePointer? = memScoped { WindowFromDC(hDC?.getPointer(this)) }

fun GetDC(hWnd: CPointer<*>?): COpaquePointer? = proc(procs, 339, "USER32.dll", "GetDC").toCPointer<CFunction<(Long) -> Long>>()!!(address(hWnd)).toCPointer<COpaque>()

fun GetDC(hWnd: CValuesRef<*>?): COpaquePointer? = memScoped { GetDC(hWnd?.getPointer(this)) }

fun GetDCEx(hWnd: CPointer<*>?, hrgnClip: CPointer<*>?, flags: UInt): COpaquePointer? = proc(procs, 340, "USER32.dll", "GetDCEx").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(hWnd), address(hrgnClip), flags.toInt()).toCPointer<COpaque>()

fun GetDCEx(hWnd: CValuesRef<*>?, hrgnClip: CValuesRef<*>?, flags: UInt): COpaquePointer? = memScoped { GetDCEx(hWnd?.getPointer(this), hrgnClip?.getPointer(this), flags) }

fun GetWindowDC(hWnd: CPointer<*>?): COpaquePointer? = proc(procs, 341, "USER32.dll", "GetWindowDC").toCPointer<CFunction<(Long) -> Long>>()!!(address(hWnd)).toCPointer<COpaque>()

fun GetWindowDC(hWnd: CValuesRef<*>?): COpaquePointer? = memScoped { GetWindowDC(hWnd?.getPointer(this)) }

fun ReleaseDC(hWnd: CPointer<*>?, hDC: CPointer<*>?): Int = proc(procs, 342, "USER32.dll", "ReleaseDC").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(hDC))

fun ReleaseDC(hWnd: CValuesRef<*>?, hDC: CValuesRef<*>?): Int = memScoped { ReleaseDC(hWnd?.getPointer(this), hDC?.getPointer(this)) }

fun BeginPaint(hWnd: CPointer<*>?, lpPaint: CPointer<*>?): COpaquePointer? = proc(procs, 343, "USER32.dll", "BeginPaint").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hWnd), address(lpPaint)).toCPointer<COpaque>()

fun BeginPaint(hWnd: CValuesRef<*>?, lpPaint: CValuesRef<*>?): COpaquePointer? = memScoped { BeginPaint(hWnd?.getPointer(this), lpPaint?.getPointer(this)) }

fun EndPaint(hWnd: CPointer<*>?, lpPaint: CPointer<*>?): Int = proc(procs, 344, "USER32.dll", "EndPaint").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(lpPaint))

fun EndPaint(hWnd: CValuesRef<*>?, lpPaint: CValuesRef<*>?): Int = memScoped { EndPaint(hWnd?.getPointer(this), lpPaint?.getPointer(this)) }

fun GetUpdateRect(hWnd: CPointer<*>?, lpRect: CPointer<*>?, bErase: Int): Int = proc(procs, 345, "USER32.dll", "GetUpdateRect").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hWnd), address(lpRect), bErase)

fun GetUpdateRect(hWnd: CValuesRef<*>?, lpRect: CValuesRef<*>?, bErase: Int): Int = memScoped { GetUpdateRect(hWnd?.getPointer(this), lpRect?.getPointer(this), bErase) }

fun GetUpdateRgn(hWnd: CPointer<*>?, hRgn: CPointer<*>?, bErase: Int): Int = proc(procs, 346, "USER32.dll", "GetUpdateRgn").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hWnd), address(hRgn), bErase)

fun GetUpdateRgn(hWnd: CValuesRef<*>?, hRgn: CValuesRef<*>?, bErase: Int): Int = memScoped { GetUpdateRgn(hWnd?.getPointer(this), hRgn?.getPointer(this), bErase) }

fun SetWindowRgn(hWnd: CPointer<*>?, hRgn: CPointer<*>?, bRedraw: Int): Int = proc(procs, 347, "USER32.dll", "SetWindowRgn").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hWnd), address(hRgn), bRedraw)

fun SetWindowRgn(hWnd: CValuesRef<*>?, hRgn: CValuesRef<*>?, bRedraw: Int): Int = memScoped { SetWindowRgn(hWnd?.getPointer(this), hRgn?.getPointer(this), bRedraw) }

fun GetWindowRgn(hWnd: CPointer<*>?, hRgn: CPointer<*>?): Int = proc(procs, 348, "USER32.dll", "GetWindowRgn").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(hRgn))

fun GetWindowRgn(hWnd: CValuesRef<*>?, hRgn: CValuesRef<*>?): Int = memScoped { GetWindowRgn(hWnd?.getPointer(this), hRgn?.getPointer(this)) }

fun GetWindowRgnBox(hWnd: CPointer<*>?, lprc: CPointer<*>?): Int = proc(procs, 349, "USER32.dll", "GetWindowRgnBox").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(lprc))

fun GetWindowRgnBox(hWnd: CValuesRef<*>?, lprc: CValuesRef<*>?): Int = memScoped { GetWindowRgnBox(hWnd?.getPointer(this), lprc?.getPointer(this)) }

fun ExcludeUpdateRgn(hDC: CPointer<*>?, hWnd: CPointer<*>?): Int = proc(procs, 350, "USER32.dll", "ExcludeUpdateRgn").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDC), address(hWnd))

fun ExcludeUpdateRgn(hDC: CValuesRef<*>?, hWnd: CValuesRef<*>?): Int = memScoped { ExcludeUpdateRgn(hDC?.getPointer(this), hWnd?.getPointer(this)) }

fun InvalidateRect(hWnd: CPointer<*>?, lpRect: CPointer<*>?, bErase: Int): Int = proc(procs, 351, "USER32.dll", "InvalidateRect").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hWnd), address(lpRect), bErase)

fun InvalidateRect(hWnd: CValuesRef<*>?, lpRect: CValuesRef<*>?, bErase: Int): Int = memScoped { InvalidateRect(hWnd?.getPointer(this), lpRect?.getPointer(this), bErase) }

fun ValidateRect(hWnd: CPointer<*>?, lpRect: CPointer<*>?): Int = proc(procs, 352, "USER32.dll", "ValidateRect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(lpRect))

fun ValidateRect(hWnd: CValuesRef<*>?, lpRect: CValuesRef<*>?): Int = memScoped { ValidateRect(hWnd?.getPointer(this), lpRect?.getPointer(this)) }

fun InvalidateRgn(hWnd: CPointer<*>?, hRgn: CPointer<*>?, bErase: Int): Int = proc(procs, 353, "USER32.dll", "InvalidateRgn").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hWnd), address(hRgn), bErase)

fun InvalidateRgn(hWnd: CValuesRef<*>?, hRgn: CValuesRef<*>?, bErase: Int): Int = memScoped { InvalidateRgn(hWnd?.getPointer(this), hRgn?.getPointer(this), bErase) }

fun ValidateRgn(hWnd: CPointer<*>?, hRgn: CPointer<*>?): Int = proc(procs, 354, "USER32.dll", "ValidateRgn").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(hRgn))

fun ValidateRgn(hWnd: CValuesRef<*>?, hRgn: CValuesRef<*>?): Int = memScoped { ValidateRgn(hWnd?.getPointer(this), hRgn?.getPointer(this)) }

fun RedrawWindow(hWnd: CPointer<*>?, lprcUpdate: CPointer<*>?, hrgnUpdate: CPointer<*>?, flags: UInt): Int = proc(procs, 355, "USER32.dll", "RedrawWindow").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hWnd), address(lprcUpdate), address(hrgnUpdate), flags.toInt())

fun RedrawWindow(hWnd: CValuesRef<*>?, lprcUpdate: CValuesRef<*>?, hrgnUpdate: CValuesRef<*>?, flags: UInt): Int = memScoped { RedrawWindow(hWnd?.getPointer(this), lprcUpdate?.getPointer(this), hrgnUpdate?.getPointer(this), flags) }

fun LockWindowUpdate(hWndLock: CPointer<*>?): Int = proc(procs, 356, "USER32.dll", "LockWindowUpdate").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWndLock))

fun LockWindowUpdate(hWndLock: CValuesRef<*>?): Int = memScoped { LockWindowUpdate(hWndLock?.getPointer(this)) }

fun ClientToScreen(hWnd: CPointer<*>?, lpPoint: CPointer<*>?): Int = proc(procs, 357, "USER32.dll", "ClientToScreen").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(lpPoint))

fun ClientToScreen(hWnd: CValuesRef<*>?, lpPoint: CValuesRef<*>?): Int = memScoped { ClientToScreen(hWnd?.getPointer(this), lpPoint?.getPointer(this)) }

fun ScreenToClient(hWnd: CPointer<*>?, lpPoint: CPointer<*>?): Int = proc(procs, 358, "USER32.dll", "ScreenToClient").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), address(lpPoint))

fun ScreenToClient(hWnd: CValuesRef<*>?, lpPoint: CValuesRef<*>?): Int = memScoped { ScreenToClient(hWnd?.getPointer(this), lpPoint?.getPointer(this)) }

fun MapWindowPoints(hWndFrom: CPointer<*>?, hWndTo: CPointer<*>?, lpPoints: CPointer<*>?, cPoints: UInt): Int = proc(procs, 359, "USER32.dll", "MapWindowPoints").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hWndFrom), address(hWndTo), address(lpPoints), cPoints.toInt())

fun MapWindowPoints(hWndFrom: CValuesRef<*>?, hWndTo: CValuesRef<*>?, lpPoints: CValuesRef<*>?, cPoints: UInt): Int = memScoped { MapWindowPoints(hWndFrom?.getPointer(this), hWndTo?.getPointer(this), lpPoints?.getPointer(this), cPoints) }

fun GetSysColor(nIndex: Int): UInt = proc(procs, 360, "USER32.dll", "GetSysColor").toCPointer<CFunction<(Int) -> Int>>()!!(nIndex).toUInt()

fun GetSysColorBrush(nIndex: Int): COpaquePointer? = proc(procs, 361, "USER32.dll", "GetSysColorBrush").toCPointer<CFunction<(Int) -> Long>>()!!(nIndex).toCPointer<COpaque>()

fun SetSysColors(cElements: Int, lpaElements: CPointer<*>?, lpaRgbValues: CPointer<*>?): Int = proc(procs, 362, "USER32.dll", "SetSysColors").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(cElements, address(lpaElements), address(lpaRgbValues))

fun SetSysColors(cElements: Int, lpaElements: CValuesRef<*>?, lpaRgbValues: CValuesRef<*>?): Int = memScoped { SetSysColors(cElements, lpaElements?.getPointer(this), lpaRgbValues?.getPointer(this)) }

fun DrawFocusRect(hDC: CPointer<*>?, lprc: CPointer<*>?): Int = proc(procs, 363, "USER32.dll", "DrawFocusRect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDC), address(lprc))

fun DrawFocusRect(hDC: CValuesRef<*>?, lprc: CValuesRef<*>?): Int = memScoped { DrawFocusRect(hDC?.getPointer(this), lprc?.getPointer(this)) }

fun FillRect(hDC: CPointer<*>?, lprc: CPointer<*>?, hbr: CPointer<*>?): Int = proc(procs, 364, "USER32.dll", "FillRect").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hDC), address(lprc), address(hbr))

fun FillRect(hDC: CValuesRef<*>?, lprc: CValuesRef<*>?, hbr: CValuesRef<*>?): Int = memScoped { FillRect(hDC?.getPointer(this), lprc?.getPointer(this), hbr?.getPointer(this)) }

fun FrameRect(hDC: CPointer<*>?, lprc: CPointer<*>?, hbr: CPointer<*>?): Int = proc(procs, 365, "USER32.dll", "FrameRect").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hDC), address(lprc), address(hbr))

fun FrameRect(hDC: CValuesRef<*>?, lprc: CValuesRef<*>?, hbr: CValuesRef<*>?): Int = memScoped { FrameRect(hDC?.getPointer(this), lprc?.getPointer(this), hbr?.getPointer(this)) }

fun InvertRect(hDC: CPointer<*>?, lprc: CPointer<*>?): Int = proc(procs, 366, "USER32.dll", "InvertRect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDC), address(lprc))

fun InvertRect(hDC: CValuesRef<*>?, lprc: CValuesRef<*>?): Int = memScoped { InvertRect(hDC?.getPointer(this), lprc?.getPointer(this)) }

fun SetRect(lprc: CPointer<*>?, xLeft: Int, yTop: Int, xRight: Int, yBottom: Int): Int = proc(procs, 367, "USER32.dll", "SetRect").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(lprc), xLeft, yTop, xRight, yBottom)

fun SetRect(lprc: CValuesRef<*>?, xLeft: Int, yTop: Int, xRight: Int, yBottom: Int): Int = memScoped { SetRect(lprc?.getPointer(this), xLeft, yTop, xRight, yBottom) }

fun SetRectEmpty(lprc: CPointer<*>?): Int = proc(procs, 368, "USER32.dll", "SetRectEmpty").toCPointer<CFunction<(Long) -> Int>>()!!(address(lprc))

fun SetRectEmpty(lprc: CValuesRef<*>?): Int = memScoped { SetRectEmpty(lprc?.getPointer(this)) }

fun CopyRect(lprcDst: CPointer<*>?, lprcSrc: CPointer<*>?): Int = proc(procs, 369, "USER32.dll", "CopyRect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lprcDst), address(lprcSrc))

fun CopyRect(lprcDst: CValuesRef<*>?, lprcSrc: CValuesRef<*>?): Int = memScoped { CopyRect(lprcDst?.getPointer(this), lprcSrc?.getPointer(this)) }

fun InflateRect(lprc: CPointer<*>?, dx: Int, dy: Int): Int = proc(procs, 370, "USER32.dll", "InflateRect").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lprc), dx, dy)

fun InflateRect(lprc: CValuesRef<*>?, dx: Int, dy: Int): Int = memScoped { InflateRect(lprc?.getPointer(this), dx, dy) }

fun IntersectRect(lprcDst: CPointer<*>?, lprcSrc1: CPointer<*>?, lprcSrc2: CPointer<*>?): Int = proc(procs, 371, "USER32.dll", "IntersectRect").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lprcDst), address(lprcSrc1), address(lprcSrc2))

fun IntersectRect(lprcDst: CValuesRef<*>?, lprcSrc1: CValuesRef<*>?, lprcSrc2: CValuesRef<*>?): Int = memScoped { IntersectRect(lprcDst?.getPointer(this), lprcSrc1?.getPointer(this), lprcSrc2?.getPointer(this)) }

fun UnionRect(lprcDst: CPointer<*>?, lprcSrc1: CPointer<*>?, lprcSrc2: CPointer<*>?): Int = proc(procs, 372, "USER32.dll", "UnionRect").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lprcDst), address(lprcSrc1), address(lprcSrc2))

fun UnionRect(lprcDst: CValuesRef<*>?, lprcSrc1: CValuesRef<*>?, lprcSrc2: CValuesRef<*>?): Int = memScoped { UnionRect(lprcDst?.getPointer(this), lprcSrc1?.getPointer(this), lprcSrc2?.getPointer(this)) }

fun SubtractRect(lprcDst: CPointer<*>?, lprcSrc1: CPointer<*>?, lprcSrc2: CPointer<*>?): Int = proc(procs, 373, "USER32.dll", "SubtractRect").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lprcDst), address(lprcSrc1), address(lprcSrc2))

fun SubtractRect(lprcDst: CValuesRef<*>?, lprcSrc1: CValuesRef<*>?, lprcSrc2: CValuesRef<*>?): Int = memScoped { SubtractRect(lprcDst?.getPointer(this), lprcSrc1?.getPointer(this), lprcSrc2?.getPointer(this)) }

fun OffsetRect(lprc: CPointer<*>?, dx: Int, dy: Int): Int = proc(procs, 374, "USER32.dll", "OffsetRect").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lprc), dx, dy)

fun OffsetRect(lprc: CValuesRef<*>?, dx: Int, dy: Int): Int = memScoped { OffsetRect(lprc?.getPointer(this), dx, dy) }

fun IsRectEmpty(lprc: CPointer<*>?): Int = proc(procs, 375, "USER32.dll", "IsRectEmpty").toCPointer<CFunction<(Long) -> Int>>()!!(address(lprc))

fun IsRectEmpty(lprc: CValuesRef<*>?): Int = memScoped { IsRectEmpty(lprc?.getPointer(this)) }

fun EqualRect(lprc1: CPointer<*>?, lprc2: CPointer<*>?): Int = proc(procs, 376, "USER32.dll", "EqualRect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lprc1), address(lprc2))

fun EqualRect(lprc1: CValuesRef<*>?, lprc2: CValuesRef<*>?): Int = memScoped { EqualRect(lprc1?.getPointer(this), lprc2?.getPointer(this)) }

fun PtInRect(lprc: CPointer<*>?, pt: CValue<platform.windows.POINT>): Int = memScoped { proc(procs, 377, "USER32.dll", "PtInRect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lprc), byValue(pt.getPointer(this), sizeOf<platform.windows.POINT>())) }

fun PtInRect(lprc: CValuesRef<*>?, pt: CValue<platform.windows.POINT>): Int = memScoped { PtInRect(lprc?.getPointer(this), pt) }

fun LoadBitmapA(hInstance: CPointer<*>?, lpBitmapName: CPointer<*>?): COpaquePointer? = proc(procs, 378, "USER32.dll", "LoadBitmapA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hInstance), address(lpBitmapName)).toCPointer<COpaque>()

fun LoadBitmapA(hInstance: CValuesRef<*>?, lpBitmapName: CValuesRef<*>?): COpaquePointer? = memScoped { LoadBitmapA(hInstance?.getPointer(this), lpBitmapName?.getPointer(this)) }

fun LoadBitmapW(hInstance: CPointer<*>?, lpBitmapName: CPointer<*>?): COpaquePointer? = proc(procs, 379, "USER32.dll", "LoadBitmapW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hInstance), address(lpBitmapName)).toCPointer<COpaque>()

fun LoadBitmapW(hInstance: CValuesRef<*>?, lpBitmapName: CValuesRef<*>?): COpaquePointer? = memScoped { LoadBitmapW(hInstance?.getPointer(this), lpBitmapName?.getPointer(this)) }

fun ChangeDisplaySettingsA(lpDevMode: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 380, "USER32.dll", "ChangeDisplaySettingsA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpDevMode), dwFlags.toInt())

fun ChangeDisplaySettingsA(lpDevMode: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { ChangeDisplaySettingsA(lpDevMode?.getPointer(this), dwFlags) }

fun ChangeDisplaySettingsW(lpDevMode: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 381, "USER32.dll", "ChangeDisplaySettingsW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpDevMode), dwFlags.toInt())

fun ChangeDisplaySettingsW(lpDevMode: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { ChangeDisplaySettingsW(lpDevMode?.getPointer(this), dwFlags) }

fun ChangeDisplaySettingsExA(lpszDeviceName: CPointer<*>?, lpDevMode: CPointer<*>?, hwnd: CPointer<*>?, dwflags: UInt, lParam: CPointer<*>?): Int = proc(procs, 382, "USER32.dll", "ChangeDisplaySettingsExA").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(lpszDeviceName), address(lpDevMode), address(hwnd), dwflags.toInt(), address(lParam))

fun ChangeDisplaySettingsExA(lpszDeviceName: CValuesRef<*>?, lpDevMode: CValuesRef<*>?, hwnd: CValuesRef<*>?, dwflags: UInt, lParam: CValuesRef<*>?): Int = memScoped { ChangeDisplaySettingsExA(lpszDeviceName?.getPointer(this), lpDevMode?.getPointer(this), hwnd?.getPointer(this), dwflags, lParam?.getPointer(this)) }

fun ChangeDisplaySettingsExW(lpszDeviceName: CPointer<*>?, lpDevMode: CPointer<*>?, hwnd: CPointer<*>?, dwflags: UInt, lParam: CPointer<*>?): Int = proc(procs, 383, "USER32.dll", "ChangeDisplaySettingsExW").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(lpszDeviceName), address(lpDevMode), address(hwnd), dwflags.toInt(), address(lParam))

fun ChangeDisplaySettingsExW(lpszDeviceName: CValuesRef<*>?, lpDevMode: CValuesRef<*>?, hwnd: CValuesRef<*>?, dwflags: UInt, lParam: CValuesRef<*>?): Int = memScoped { ChangeDisplaySettingsExW(lpszDeviceName?.getPointer(this), lpDevMode?.getPointer(this), hwnd?.getPointer(this), dwflags, lParam?.getPointer(this)) }

fun EnumDisplaySettingsA(lpszDeviceName: CPointer<*>?, iModeNum: UInt, lpDevMode: CPointer<*>?): Int = proc(procs, 384, "USER32.dll", "EnumDisplaySettingsA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpszDeviceName), iModeNum.toInt(), address(lpDevMode))

fun EnumDisplaySettingsA(lpszDeviceName: CValuesRef<*>?, iModeNum: UInt, lpDevMode: CValuesRef<*>?): Int = memScoped { EnumDisplaySettingsA(lpszDeviceName?.getPointer(this), iModeNum, lpDevMode?.getPointer(this)) }

fun EnumDisplaySettingsW(lpszDeviceName: CPointer<*>?, iModeNum: UInt, lpDevMode: CPointer<*>?): Int = proc(procs, 385, "USER32.dll", "EnumDisplaySettingsW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpszDeviceName), iModeNum.toInt(), address(lpDevMode))

fun EnumDisplaySettingsW(lpszDeviceName: CValuesRef<*>?, iModeNum: UInt, lpDevMode: CValuesRef<*>?): Int = memScoped { EnumDisplaySettingsW(lpszDeviceName?.getPointer(this), iModeNum, lpDevMode?.getPointer(this)) }

fun EnumDisplaySettingsExA(lpszDeviceName: CPointer<*>?, iModeNum: UInt, lpDevMode: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 386, "USER32.dll", "EnumDisplaySettingsExA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(lpszDeviceName), iModeNum.toInt(), address(lpDevMode), dwFlags.toInt())

fun EnumDisplaySettingsExA(lpszDeviceName: CValuesRef<*>?, iModeNum: UInt, lpDevMode: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { EnumDisplaySettingsExA(lpszDeviceName?.getPointer(this), iModeNum, lpDevMode?.getPointer(this), dwFlags) }

fun EnumDisplaySettingsExW(lpszDeviceName: CPointer<*>?, iModeNum: UInt, lpDevMode: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 387, "USER32.dll", "EnumDisplaySettingsExW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(lpszDeviceName), iModeNum.toInt(), address(lpDevMode), dwFlags.toInt())

fun EnumDisplaySettingsExW(lpszDeviceName: CValuesRef<*>?, iModeNum: UInt, lpDevMode: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { EnumDisplaySettingsExW(lpszDeviceName?.getPointer(this), iModeNum, lpDevMode?.getPointer(this), dwFlags) }

fun EnumDisplayDevicesA(lpDevice: CPointer<*>?, iDevNum: UInt, lpDisplayDevice: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 388, "USER32.dll", "EnumDisplayDevicesA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(lpDevice), iDevNum.toInt(), address(lpDisplayDevice), dwFlags.toInt())

fun EnumDisplayDevicesA(lpDevice: CValuesRef<*>?, iDevNum: UInt, lpDisplayDevice: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { EnumDisplayDevicesA(lpDevice?.getPointer(this), iDevNum, lpDisplayDevice?.getPointer(this), dwFlags) }

fun EnumDisplayDevicesW(lpDevice: CPointer<*>?, iDevNum: UInt, lpDisplayDevice: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 389, "USER32.dll", "EnumDisplayDevicesW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(lpDevice), iDevNum.toInt(), address(lpDisplayDevice), dwFlags.toInt())

fun EnumDisplayDevicesW(lpDevice: CValuesRef<*>?, iDevNum: UInt, lpDisplayDevice: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { EnumDisplayDevicesW(lpDevice?.getPointer(this), iDevNum, lpDisplayDevice?.getPointer(this), dwFlags) }

fun MonitorFromPoint(pt: CValue<platform.windows.POINT>, dwFlags: UInt): COpaquePointer? = memScoped { proc(procs, 390, "USER32.dll", "MonitorFromPoint").toCPointer<CFunction<(Long, Int) -> Long>>()!!(byValue(pt.getPointer(this), sizeOf<platform.windows.POINT>()), dwFlags.toInt()).toCPointer<COpaque>() }

fun MonitorFromRect(lprc: CPointer<*>?, dwFlags: UInt): COpaquePointer? = proc(procs, 391, "USER32.dll", "MonitorFromRect").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(lprc), dwFlags.toInt()).toCPointer<COpaque>()

fun MonitorFromRect(lprc: CValuesRef<*>?, dwFlags: UInt): COpaquePointer? = memScoped { MonitorFromRect(lprc?.getPointer(this), dwFlags) }

fun MonitorFromWindow(hwnd: CPointer<*>?, dwFlags: UInt): COpaquePointer? = proc(procs, 392, "USER32.dll", "MonitorFromWindow").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hwnd), dwFlags.toInt()).toCPointer<COpaque>()

fun MonitorFromWindow(hwnd: CValuesRef<*>?, dwFlags: UInt): COpaquePointer? = memScoped { MonitorFromWindow(hwnd?.getPointer(this), dwFlags) }

fun GetMonitorInfoA(hMonitor: CPointer<*>?, lpmi: CPointer<*>?): Int = proc(procs, 393, "USER32.dll", "GetMonitorInfoA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hMonitor), address(lpmi))

fun GetMonitorInfoA(hMonitor: CValuesRef<*>?, lpmi: CValuesRef<*>?): Int = memScoped { GetMonitorInfoA(hMonitor?.getPointer(this), lpmi?.getPointer(this)) }

fun GetMonitorInfoW(hMonitor: CPointer<*>?, lpmi: CPointer<*>?): Int = proc(procs, 394, "USER32.dll", "GetMonitorInfoW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hMonitor), address(lpmi))

fun GetMonitorInfoW(hMonitor: CValuesRef<*>?, lpmi: CValuesRef<*>?): Int = memScoped { GetMonitorInfoW(hMonitor?.getPointer(this), lpmi?.getPointer(this)) }

fun EnumDisplayMonitors(hdc: CPointer<*>?, lprcClip: CPointer<*>?, lpfnEnum: CPointer<*>?, dwData: Long): Int = proc(procs, 395, "USER32.dll", "EnumDisplayMonitors").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hdc), address(lprcClip), address(lpfnEnum), dwData)

fun EnumDisplayMonitors(hdc: CValuesRef<*>?, lprcClip: CValuesRef<*>?, lpfnEnum: CValuesRef<*>?, dwData: Long): Int = memScoped { EnumDisplayMonitors(hdc?.getPointer(this), lprcClip?.getPointer(this), lpfnEnum?.getPointer(this), dwData) }

typealias BACKGROUND_MODE = UInt

const val OPAQUE: UInt = 0x2u

const val TRANSPARENT: UInt = 0x1u

class BITMAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var bmType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var bmWidth: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var bmHeight: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var bmWidthBytes: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var bmPlanes: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var bmBitsPixel: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var bmBits: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class BITMAPCOREHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var bcSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bcWidth: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var bcHeight: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var bcPlanes: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var bcBitCount: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
}

class BITMAPCOREINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val bmciHeader: BITMAPCOREHEADER get() = memberAt(0L)
    val bmciColors: CPointer<RGBTRIPLE> get() = arrayMemberAt(12L)
}

class BITMAPFILEHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(14, 2)

    var bfType: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var bfSize: UInt
        get() = memberAt<UIntVar>(2L).value
        set(value) {
            memberAt<UIntVar>(2L).value = value
        }
    var bfReserved1: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var bfReserved2: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var bfOffBits: UInt
        get() = memberAt<UIntVar>(10L).value
        set(value) {
            memberAt<UIntVar>(10L).value = value
        }
}

class BITMAPINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    val bmiHeader: BITMAPINFOHEADER get() = memberAt(0L)
    val bmiColors: CPointer<RGBQUAD> get() = arrayMemberAt(40L)
}

class BITMAPINFOHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var biSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var biWidth: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var biHeight: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var biPlanes: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var biBitCount: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var biCompression: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var biSizeImage: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var biXPelsPerMeter: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var biYPelsPerMeter: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var biClrUsed: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var biClrImportant: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class BITMAPV4HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(108, 4)

    var bV4Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bV4Width: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var bV4Height: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var bV4Planes: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var bV4BitCount: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var bV4V4Compression: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var bV4SizeImage: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var bV4XPelsPerMeter: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var bV4YPelsPerMeter: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var bV4ClrUsed: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var bV4ClrImportant: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var bV4RedMask: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var bV4GreenMask: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var bV4BlueMask: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var bV4AlphaMask: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var bV4CSType: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val bV4Endpoints: CIEXYZTRIPLE get() = memberAt(60L)
    var bV4GammaRed: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var bV4GammaGreen: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var bV4GammaBlue: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
}

class BITMAPV5HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(124, 4)

    var bV5Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bV5Width: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var bV5Height: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var bV5Planes: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var bV5BitCount: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var bV5Compression: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var bV5SizeImage: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var bV5XPelsPerMeter: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var bV5YPelsPerMeter: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var bV5ClrUsed: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var bV5ClrImportant: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var bV5RedMask: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var bV5GreenMask: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var bV5BlueMask: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var bV5AlphaMask: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var bV5CSType: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    val bV5Endpoints: CIEXYZTRIPLE get() = memberAt(60L)
    var bV5GammaRed: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var bV5GammaGreen: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var bV5GammaBlue: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var bV5Intent: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var bV5ProfileData: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var bV5ProfileSize: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var bV5Reserved: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
}

typealias BI_COMPRESSION = UInt

const val BI_RGB: UInt = 0x0u

const val BI_RLE8: UInt = 0x1u

const val BI_RLE4: UInt = 0x2u

const val BI_BITFIELDS: UInt = 0x3u

const val BI_JPEG: UInt = 0x4u

const val BI_PNG: UInt = 0x5u

class BLENDFUNCTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var BlendOp: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var BlendFlags: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var SourceConstantAlpha: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var AlphaFormat: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

typealias BRUSH_STYLE = UInt

const val BS_SOLID: UInt = 0x0u

const val BS_NULL: UInt = 0x1u

const val BS_HOLLOW: UInt = 0x1u

const val BS_HATCHED: UInt = 0x2u

const val BS_PATTERN: UInt = 0x3u

const val BS_INDEXED: UInt = 0x4u

const val BS_DIBPATTERN: UInt = 0x5u

const val BS_DIBPATTERNPT: UInt = 0x6u

const val BS_PATTERN8X8: UInt = 0x7u

const val BS_DIBPATTERN8X8: UInt = 0x8u

const val BS_MONOPATTERN: UInt = 0x9u

typealias CDS_TYPE = UInt

const val CDS_FULLSCREEN: UInt = 0x4u

const val CDS_GLOBAL: UInt = 0x8u

const val CDS_NORESET: UInt = 0x10000000u

const val CDS_RESET: UInt = 0x40000000u

const val CDS_SET_PRIMARY: UInt = 0x10u

const val CDS_TEST: UInt = 0x2u

const val CDS_UPDATEREGISTRY: UInt = 0x1u

const val CDS_VIDEOPARAMETERS: UInt = 0x20u

const val CDS_ENABLE_UNSAFE_MODES: UInt = 0x100u

const val CDS_DISABLE_UNSAFE_MODES: UInt = 0x200u

const val CDS_RESET_EX: UInt = 0x20000000u

class CIEXYZ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ciexyzX: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ciexyzY: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ciexyzZ: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class CIEXYZTRIPLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val ciexyzRed: CIEXYZ get() = memberAt(0L)
    val ciexyzGreen: CIEXYZ get() = memberAt(12L)
    val ciexyzBlue: CIEXYZ get() = memberAt(24L)
}

class COLORADJUSTMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 2)

    var caSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var caFlags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var caIlluminantIndex: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var caRedGamma: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var caGreenGamma: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var caBlueGamma: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var caReferenceBlack: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var caReferenceWhite: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var caContrast: Short
        get() = memberAt<ShortVar>(16L).value
        set(value) {
            memberAt<ShortVar>(16L).value = value
        }
    var caBrightness: Short
        get() = memberAt<ShortVar>(18L).value
        set(value) {
            memberAt<ShortVar>(18L).value = value
        }
    var caColorfulness: Short
        get() = memberAt<ShortVar>(20L).value
        set(value) {
            memberAt<ShortVar>(20L).value = value
        }
    var caRedGreenTint: Short
        get() = memberAt<ShortVar>(22L).value
        set(value) {
            memberAt<ShortVar>(22L).value = value
        }
}

typealias CREATE_FONT_PACKAGE_SUBSET_ENCODING = Short

const val TTFCFP_STD_MAC_CHAR_SET: Short = 0

const val TTFCFP_SYMBOL_CHAR_SET: Short = 0

const val TTFCFP_UNICODE_CHAR_SET: Short = 1

typealias CREATE_FONT_PACKAGE_SUBSET_PLATFORM = Short

const val TTFCFP_UNICODE_PLATFORMID: Short = 0

const val TTFCFP_ISO_PLATFORMID: Short = 2

typealias CREATE_POLYGON_RGN_MODE = Int

const val ALTERNATE: Int = 1

const val WINDING: Int = 2

typealias DC_LAYOUT = UInt

const val LAYOUT_BITMAPORIENTATIONPRESERVED: UInt = 0x8u

const val LAYOUT_RTL: UInt = 0x1u

class DESIGNVECTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 4)

    var dvReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dvNumAxes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dvValues: CPointer<IntVar> get() = arrayMemberAt(8L)
}

class DEVMODEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(156, 4)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 2)

            var dmOrientation: Short
                get() = memberAt<ShortVar>(0L).value
                set(value) {
                    memberAt<ShortVar>(0L).value = value
                }
            var dmPaperSize: Short
                get() = memberAt<ShortVar>(2L).value
                set(value) {
                    memberAt<ShortVar>(2L).value = value
                }
            var dmPaperLength: Short
                get() = memberAt<ShortVar>(4L).value
                set(value) {
                    memberAt<ShortVar>(4L).value = value
                }
            var dmPaperWidth: Short
                get() = memberAt<ShortVar>(6L).value
                set(value) {
                    memberAt<ShortVar>(6L).value = value
                }
            var dmScale: Short
                get() = memberAt<ShortVar>(8L).value
                set(value) {
                    memberAt<ShortVar>(8L).value = value
                }
            var dmCopies: Short
                get() = memberAt<ShortVar>(10L).value
                set(value) {
                    memberAt<ShortVar>(10L).value = value
                }
            var dmDefaultSource: Short
                get() = memberAt<ShortVar>(12L).value
                set(value) {
                    memberAt<ShortVar>(12L).value = value
                }
            var dmPrintQuality: Short
                get() = memberAt<ShortVar>(14L).value
                set(value) {
                    memberAt<ShortVar>(14L).value = value
                }
        }

        class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 4)

            val dmPosition: platform.windows.POINTL get() = memberAt(0L)
            var dmDisplayOrientation: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var dmDisplayFixedOutput: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
        }

        val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
        val Anonymous2: _Anonymous2_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var dmDisplayFlags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var dmNup: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val dmDeviceName: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var dmSpecVersion: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var dmDriverVersion: UShort
        get() = memberAt<UShortVar>(34L).value
        set(value) {
            memberAt<UShortVar>(34L).value = value
        }
    var dmSize: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
    var dmDriverExtra: UShort
        get() = memberAt<UShortVar>(38L).value
        set(value) {
            memberAt<UShortVar>(38L).value = value
        }
    var dmFields: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(44L)
    var dmColor: Short
        get() = memberAt<ShortVar>(60L).value
        set(value) {
            memberAt<ShortVar>(60L).value = value
        }
    var dmDuplex: Short
        get() = memberAt<ShortVar>(62L).value
        set(value) {
            memberAt<ShortVar>(62L).value = value
        }
    var dmYResolution: Short
        get() = memberAt<ShortVar>(64L).value
        set(value) {
            memberAt<ShortVar>(64L).value = value
        }
    var dmTTOption: Short
        get() = memberAt<ShortVar>(66L).value
        set(value) {
            memberAt<ShortVar>(66L).value = value
        }
    var dmCollate: Short
        get() = memberAt<ShortVar>(68L).value
        set(value) {
            memberAt<ShortVar>(68L).value = value
        }
    val dmFormName: CPointer<UByteVar> get() = arrayMemberAt(70L)
    var dmLogPixels: UShort
        get() = memberAt<UShortVar>(102L).value
        set(value) {
            memberAt<UShortVar>(102L).value = value
        }
    var dmBitsPerPel: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var dmPelsWidth: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var dmPelsHeight: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(116L)
    var dmDisplayFrequency: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var dmICMMethod: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var dmICMIntent: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var dmMediaType: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var dmDitherType: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var dmReserved1: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var dmReserved2: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var dmPanningWidth: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var dmPanningHeight: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
}

class DEVMODEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(220, 4)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 2)

            var dmOrientation: Short
                get() = memberAt<ShortVar>(0L).value
                set(value) {
                    memberAt<ShortVar>(0L).value = value
                }
            var dmPaperSize: Short
                get() = memberAt<ShortVar>(2L).value
                set(value) {
                    memberAt<ShortVar>(2L).value = value
                }
            var dmPaperLength: Short
                get() = memberAt<ShortVar>(4L).value
                set(value) {
                    memberAt<ShortVar>(4L).value = value
                }
            var dmPaperWidth: Short
                get() = memberAt<ShortVar>(6L).value
                set(value) {
                    memberAt<ShortVar>(6L).value = value
                }
            var dmScale: Short
                get() = memberAt<ShortVar>(8L).value
                set(value) {
                    memberAt<ShortVar>(8L).value = value
                }
            var dmCopies: Short
                get() = memberAt<ShortVar>(10L).value
                set(value) {
                    memberAt<ShortVar>(10L).value = value
                }
            var dmDefaultSource: Short
                get() = memberAt<ShortVar>(12L).value
                set(value) {
                    memberAt<ShortVar>(12L).value = value
                }
            var dmPrintQuality: Short
                get() = memberAt<ShortVar>(14L).value
                set(value) {
                    memberAt<ShortVar>(14L).value = value
                }
        }

        class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 4)

            val dmPosition: platform.windows.POINTL get() = memberAt(0L)
            var dmDisplayOrientation: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var dmDisplayFixedOutput: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
        }

        val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
        val Anonymous2: _Anonymous2_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var dmDisplayFlags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var dmNup: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val dmDeviceName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var dmSpecVersion: UShort
        get() = memberAt<UShortVar>(64L).value
        set(value) {
            memberAt<UShortVar>(64L).value = value
        }
    var dmDriverVersion: UShort
        get() = memberAt<UShortVar>(66L).value
        set(value) {
            memberAt<UShortVar>(66L).value = value
        }
    var dmSize: UShort
        get() = memberAt<UShortVar>(68L).value
        set(value) {
            memberAt<UShortVar>(68L).value = value
        }
    var dmDriverExtra: UShort
        get() = memberAt<UShortVar>(70L).value
        set(value) {
            memberAt<UShortVar>(70L).value = value
        }
    var dmFields: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(76L)
    var dmColor: Short
        get() = memberAt<ShortVar>(92L).value
        set(value) {
            memberAt<ShortVar>(92L).value = value
        }
    var dmDuplex: Short
        get() = memberAt<ShortVar>(94L).value
        set(value) {
            memberAt<ShortVar>(94L).value = value
        }
    var dmYResolution: Short
        get() = memberAt<ShortVar>(96L).value
        set(value) {
            memberAt<ShortVar>(96L).value = value
        }
    var dmTTOption: Short
        get() = memberAt<ShortVar>(98L).value
        set(value) {
            memberAt<ShortVar>(98L).value = value
        }
    var dmCollate: Short
        get() = memberAt<ShortVar>(100L).value
        set(value) {
            memberAt<ShortVar>(100L).value = value
        }
    val dmFormName: CPointer<UShortVar> get() = arrayMemberAt(102L)
    var dmLogPixels: UShort
        get() = memberAt<UShortVar>(166L).value
        set(value) {
            memberAt<UShortVar>(166L).value = value
        }
    var dmBitsPerPel: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
    var dmPelsWidth: UInt
        get() = memberAt<UIntVar>(172L).value
        set(value) {
            memberAt<UIntVar>(172L).value = value
        }
    var dmPelsHeight: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(180L)
    var dmDisplayFrequency: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var dmICMMethod: UInt
        get() = memberAt<UIntVar>(188L).value
        set(value) {
            memberAt<UIntVar>(188L).value = value
        }
    var dmICMIntent: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
    var dmMediaType: UInt
        get() = memberAt<UIntVar>(196L).value
        set(value) {
            memberAt<UIntVar>(196L).value = value
        }
    var dmDitherType: UInt
        get() = memberAt<UIntVar>(200L).value
        set(value) {
            memberAt<UIntVar>(200L).value = value
        }
    var dmReserved1: UInt
        get() = memberAt<UIntVar>(204L).value
        set(value) {
            memberAt<UIntVar>(204L).value = value
        }
    var dmReserved2: UInt
        get() = memberAt<UIntVar>(208L).value
        set(value) {
            memberAt<UIntVar>(208L).value = value
        }
    var dmPanningWidth: UInt
        get() = memberAt<UIntVar>(212L).value
        set(value) {
            memberAt<UIntVar>(212L).value = value
        }
    var dmPanningHeight: UInt
        get() = memberAt<UIntVar>(216L).value
        set(value) {
            memberAt<UIntVar>(216L).value = value
        }
}

typealias DEVMODE_COLLATE = Short

const val DMCOLLATE_FALSE: Short = 0

const val DMCOLLATE_TRUE: Short = 1

typealias DEVMODE_COLOR = Short

const val DMCOLOR_MONOCHROME: Short = 1

const val DMCOLOR_COLOR: Short = 2

typealias DEVMODE_DISPLAY_FIXED_OUTPUT = UInt

const val DMDFO_DEFAULT: UInt = 0x0u

const val DMDFO_STRETCH: UInt = 0x1u

const val DMDFO_CENTER: UInt = 0x2u

typealias DEVMODE_DISPLAY_ORIENTATION = UInt

const val DMDO_DEFAULT: UInt = 0x0u

const val DMDO_90: UInt = 0x1u

const val DMDO_180: UInt = 0x2u

const val DMDO_270: UInt = 0x3u

typealias DEVMODE_DUPLEX = Short

const val DMDUP_SIMPLEX: Short = 1

const val DMDUP_VERTICAL: Short = 2

const val DMDUP_HORIZONTAL: Short = 3

typealias DEVMODE_FIELD_FLAGS = UInt

const val DM_SPECVERSION: UInt = 0x401u

const val DM_ORIENTATION: UInt = 0x1u

const val DM_PAPERSIZE: UInt = 0x2u

const val DM_PAPERLENGTH: UInt = 0x4u

const val DM_PAPERWIDTH: UInt = 0x8u

const val DM_SCALE: UInt = 0x10u

const val DM_POSITION: UInt = 0x20u

const val DM_NUP: UInt = 0x40u

const val DM_DISPLAYORIENTATION: UInt = 0x80u

const val DM_COPIES: UInt = 0x100u

const val DM_DEFAULTSOURCE: UInt = 0x200u

const val DM_PRINTQUALITY: UInt = 0x400u

const val DM_COLOR: UInt = 0x800u

const val DM_DUPLEX: UInt = 0x1000u

const val DM_YRESOLUTION: UInt = 0x2000u

const val DM_TTOPTION: UInt = 0x4000u

const val DM_COLLATE: UInt = 0x8000u

const val DM_FORMNAME: UInt = 0x10000u

const val DM_LOGPIXELS: UInt = 0x20000u

const val DM_BITSPERPEL: UInt = 0x40000u

const val DM_PELSWIDTH: UInt = 0x80000u

const val DM_PELSHEIGHT: UInt = 0x100000u

const val DM_DISPLAYFLAGS: UInt = 0x200000u

const val DM_DISPLAYFREQUENCY: UInt = 0x400000u

const val DM_ICMMETHOD: UInt = 0x800000u

const val DM_ICMINTENT: UInt = 0x1000000u

const val DM_MEDIATYPE: UInt = 0x2000000u

const val DM_DITHERTYPE: UInt = 0x4000000u

const val DM_PANNINGWIDTH: UInt = 0x8000000u

const val DM_PANNINGHEIGHT: UInt = 0x10000000u

const val DM_DISPLAYFIXEDOUTPUT: UInt = 0x20000000u

const val DM_INTERLACED: UInt = 0x2u

const val DM_UPDATE: UInt = 0x1u

const val DM_COPY: UInt = 0x2u

const val DM_PROMPT: UInt = 0x4u

const val DM_MODIFY: UInt = 0x8u

const val DM_IN_BUFFER: UInt = 0x8u

const val DM_IN_PROMPT: UInt = 0x4u

const val DM_OUT_BUFFER: UInt = 0x2u

const val DM_OUT_DEFAULT: UInt = 0x1u

typealias DEVMODE_TRUETYPE_OPTION = Short

const val DMTT_BITMAP: Short = 1

const val DMTT_DOWNLOAD: Short = 2

const val DMTT_SUBDEV: Short = 3

const val DMTT_DOWNLOAD_OUTLINE: Short = 4

typealias DFCS_STATE = UInt

const val DFCS_CAPTIONCLOSE: UInt = 0x0u

const val DFCS_CAPTIONMIN: UInt = 0x1u

const val DFCS_CAPTIONMAX: UInt = 0x2u

const val DFCS_CAPTIONRESTORE: UInt = 0x3u

const val DFCS_CAPTIONHELP: UInt = 0x4u

const val DFCS_MENUARROW: UInt = 0x0u

const val DFCS_MENUCHECK: UInt = 0x1u

const val DFCS_MENUBULLET: UInt = 0x2u

const val DFCS_MENUARROWRIGHT: UInt = 0x4u

const val DFCS_SCROLLUP: UInt = 0x0u

const val DFCS_SCROLLDOWN: UInt = 0x1u

const val DFCS_SCROLLLEFT: UInt = 0x2u

const val DFCS_SCROLLRIGHT: UInt = 0x3u

const val DFCS_SCROLLCOMBOBOX: UInt = 0x5u

const val DFCS_SCROLLSIZEGRIP: UInt = 0x8u

const val DFCS_SCROLLSIZEGRIPRIGHT: UInt = 0x10u

const val DFCS_BUTTONCHECK: UInt = 0x0u

const val DFCS_BUTTONRADIOIMAGE: UInt = 0x1u

const val DFCS_BUTTONRADIOMASK: UInt = 0x2u

const val DFCS_BUTTONRADIO: UInt = 0x4u

const val DFCS_BUTTON3STATE: UInt = 0x8u

const val DFCS_BUTTONPUSH: UInt = 0x10u

const val DFCS_INACTIVE: UInt = 0x100u

const val DFCS_PUSHED: UInt = 0x200u

const val DFCS_CHECKED: UInt = 0x400u

const val DFCS_TRANSPARENT: UInt = 0x800u

const val DFCS_HOT: UInt = 0x1000u

const val DFCS_ADJUSTRECT: UInt = 0x2000u

const val DFCS_FLAT: UInt = 0x4000u

const val DFCS_MONO: UInt = 0x8000u

typealias DFC_TYPE = UInt

const val DFC_CAPTION: UInt = 0x1u

const val DFC_MENU: UInt = 0x2u

const val DFC_SCROLL: UInt = 0x3u

const val DFC_BUTTON: UInt = 0x4u

const val DFC_POPUPMENU: UInt = 0x5u

class DIBSECTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    val dsBm: BITMAP get() = memberAt(0L)
    val dsBmih: BITMAPINFOHEADER get() = memberAt(32L)
    val dsBitfields: CPointer<UIntVar> get() = arrayMemberAt(72L)
    var dshSection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var dsOffset: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
}

typealias DIB_USAGE = UInt

const val DIB_RGB_COLORS: UInt = 0x0u

const val DIB_PAL_COLORS: UInt = 0x1u

typealias DISPLAYCONFIG_ADVANCED_COLOR_MODE = Int

const val DISPLAYCONFIG_ADVANCED_COLOR_MODE_SDR: Int = 0

const val DISPLAYCONFIG_ADVANCED_COLOR_MODE_WCG: Int = 1

const val DISPLAYCONFIG_ADVANCED_COLOR_MODE_HDR: Int = 2

typealias DISPLAYCONFIG_COLOR_ENCODING = Int

const val DISPLAYCONFIG_COLOR_ENCODING_RGB: Int = 0

const val DISPLAYCONFIG_COLOR_ENCODING_YCBCR444: Int = 1

const val DISPLAYCONFIG_COLOR_ENCODING_YCBCR422: Int = 2

const val DISPLAYCONFIG_COLOR_ENCODING_YCBCR420: Int = 3

const val DISPLAYCONFIG_COLOR_ENCODING_INTENSITY: Int = 4

class DISPLAY_DEVICEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(424, 4)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val DeviceName: CPointer<ByteVar> get() = arrayMemberAt(4L)
    val DeviceString: CPointer<ByteVar> get() = arrayMemberAt(36L)
    var StateFlags: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
    val DeviceID: CPointer<ByteVar> get() = arrayMemberAt(168L)
    val DeviceKey: CPointer<ByteVar> get() = arrayMemberAt(296L)
}

class DISPLAY_DEVICEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(840, 4)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val DeviceName: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val DeviceString: CPointer<UShortVar> get() = arrayMemberAt(68L)
    var StateFlags: UInt
        get() = memberAt<UIntVar>(324L).value
        set(value) {
            memberAt<UIntVar>(324L).value = value
        }
    val DeviceID: CPointer<UShortVar> get() = arrayMemberAt(328L)
    val DeviceKey: CPointer<UShortVar> get() = arrayMemberAt(584L)
}

typealias DISPLAY_DEVICE_STATE_FLAGS = UInt

const val DISPLAY_DEVICE_ATTACHED_TO_DESKTOP: UInt = 0x1u

const val DISPLAY_DEVICE_MULTI_DRIVER: UInt = 0x2u

const val DISPLAY_DEVICE_PRIMARY_DEVICE: UInt = 0x4u

const val DISPLAY_DEVICE_MIRRORING_DRIVER: UInt = 0x8u

const val DISPLAY_DEVICE_VGA_COMPATIBLE: UInt = 0x10u

const val DISPLAY_DEVICE_REMOVABLE: UInt = 0x20u

const val DISPLAY_DEVICE_ACC_DRIVER: UInt = 0x40u

const val DISPLAY_DEVICE_MODESPRUNED: UInt = 0x8000000u

const val DISPLAY_DEVICE_RDPUDD: UInt = 0x1000000u

const val DISPLAY_DEVICE_REMOTE: UInt = 0x4000000u

const val DISPLAY_DEVICE_DISCONNECT: UInt = 0x2000000u

const val DISPLAY_DEVICE_TS_COMPATIBLE: UInt = 0x200000u

const val DISPLAY_DEVICE_UNSAFE_MODES_ON: UInt = 0x80000u

const val DISPLAY_DEVICE_ACTIVE: UInt = 0x1u

const val DISPLAY_DEVICE_ATTACHED: UInt = 0x2u

typealias DISP_CHANGE = Int

const val DISP_CHANGE_SUCCESSFUL: Int = 0

const val DISP_CHANGE_RESTART: Int = 1

const val DISP_CHANGE_FAILED: Int = -1

const val DISP_CHANGE_BADMODE: Int = -2

const val DISP_CHANGE_NOTUPDATED: Int = -3

const val DISP_CHANGE_BADFLAGS: Int = -4

const val DISP_CHANGE_BADPARAM: Int = -5

const val DISP_CHANGE_BADDUALVIEW: Int = -6

typealias DRAWEDGE_FLAGS = UInt

const val BDR_RAISEDOUTER: UInt = 0x1u

const val BDR_SUNKENOUTER: UInt = 0x2u

const val BDR_RAISEDINNER: UInt = 0x4u

const val BDR_SUNKENINNER: UInt = 0x8u

const val BDR_OUTER: UInt = 0x3u

const val BDR_INNER: UInt = 0xcu

const val BDR_RAISED: UInt = 0x5u

const val BDR_SUNKEN: UInt = 0xau

const val EDGE_RAISED: UInt = 0x5u

const val EDGE_SUNKEN: UInt = 0xau

const val EDGE_ETCHED: UInt = 0x6u

const val EDGE_BUMP: UInt = 0x9u

typealias DRAWSTATE_FLAGS = UInt

const val DST_COMPLEX: UInt = 0x0u

const val DST_TEXT: UInt = 0x1u

const val DST_PREFIXTEXT: UInt = 0x2u

const val DST_ICON: UInt = 0x3u

const val DST_BITMAP: UInt = 0x4u

const val DSS_NORMAL: UInt = 0x0u

const val DSS_UNION: UInt = 0x10u

const val DSS_DISABLED: UInt = 0x20u

const val DSS_MONO: UInt = 0x80u

const val DSS_HIDEPREFIX: UInt = 0x200u

const val DSS_PREFIXONLY: UInt = 0x400u

const val DSS_RIGHT: UInt = 0x8000u

class DRAWTEXTPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iTabLength: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var iLeftMargin: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var iRightMargin: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var uiLengthDrawn: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias DRAW_CAPTION_FLAGS = UInt

const val DC_ACTIVE: UInt = 0x1u

const val DC_BUTTONS: UInt = 0x1000u

const val DC_GRADIENT: UInt = 0x20u

const val DC_ICON: UInt = 0x4u

const val DC_INBUTTON: UInt = 0x10u

const val DC_SMALLCAP: UInt = 0x2u

const val DC_TEXT: UInt = 0x8u

typealias DRAW_EDGE_FLAGS = UInt

const val BF_ADJUST: UInt = 0x2000u

const val BF_BOTTOM: UInt = 0x8u

const val BF_BOTTOMLEFT: UInt = 0x9u

const val BF_BOTTOMRIGHT: UInt = 0xcu

const val BF_DIAGONAL: UInt = 0x10u

const val BF_DIAGONAL_ENDBOTTOMLEFT: UInt = 0x19u

const val BF_DIAGONAL_ENDBOTTOMRIGHT: UInt = 0x1cu

const val BF_DIAGONAL_ENDTOPLEFT: UInt = 0x13u

const val BF_DIAGONAL_ENDTOPRIGHT: UInt = 0x16u

const val BF_FLAT: UInt = 0x4000u

const val BF_LEFT: UInt = 0x1u

const val BF_MIDDLE: UInt = 0x800u

const val BF_MONO: UInt = 0x8000u

const val BF_RECT: UInt = 0xfu

const val BF_RIGHT: UInt = 0x4u

const val BF_SOFT: UInt = 0x1000u

const val BF_TOP: UInt = 0x2u

const val BF_TOPLEFT: UInt = 0x3u

const val BF_TOPRIGHT: UInt = 0x6u

typealias DRAW_TEXT_FORMAT = UInt

const val DT_BOTTOM: UInt = 0x8u

const val DT_CALCRECT: UInt = 0x400u

const val DT_CENTER: UInt = 0x1u

const val DT_EDITCONTROL: UInt = 0x2000u

const val DT_END_ELLIPSIS: UInt = 0x8000u

const val DT_EXPANDTABS: UInt = 0x40u

const val DT_EXTERNALLEADING: UInt = 0x200u

const val DT_HIDEPREFIX: UInt = 0x100000u

const val DT_INTERNAL: UInt = 0x1000u

const val DT_LEFT: UInt = 0x0u

const val DT_MODIFYSTRING: UInt = 0x10000u

const val DT_NOCLIP: UInt = 0x100u

const val DT_NOFULLWIDTHCHARBREAK: UInt = 0x80000u

const val DT_NOPREFIX: UInt = 0x800u

const val DT_PATH_ELLIPSIS: UInt = 0x4000u

const val DT_PREFIXONLY: UInt = 0x200000u

const val DT_RIGHT: UInt = 0x2u

const val DT_RTLREADING: UInt = 0x20000u

const val DT_SINGLELINE: UInt = 0x20u

const val DT_TABSTOP: UInt = 0x80u

const val DT_TOP: UInt = 0x0u

const val DT_VCENTER: UInt = 0x4u

const val DT_WORDBREAK: UInt = 0x10u

const val DT_WORD_ELLIPSIS: UInt = 0x40000u

typealias EMBEDDED_FONT_PRIV_STATUS = UInt

const val EMBED_PREVIEWPRINT: UInt = 0x1u

const val EMBED_EDITABLE: UInt = 0x2u

const val EMBED_INSTALLABLE: UInt = 0x3u

const val EMBED_NOEMBEDDING: UInt = 0x4u

typealias EMBED_FONT_CHARSET = UInt

const val CHARSET_UNICODE: UInt = 0x1u

const val CHARSET_SYMBOL: UInt = 0x2u

class EMR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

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
}

class EMRALPHABLEND(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(108, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var xDest: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var yDest: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var cxDest: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var cyDest: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var dwRop: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var xSrc: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var ySrc: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    val xformSrc: XFORM get() = memberAt(52L)
    var crBkColorSrc: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var iUsageSrc: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var offBmiSrc: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var cbBmiSrc: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var offBitsSrc: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var cbBitsSrc: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var cxSrc: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
    var cySrc: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
}

class EMRANGLEARC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val emr: EMR get() = memberAt(0L)
    val ptlCenter: platform.windows.POINTL get() = memberAt(8L)
    var nRadius: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var eStartAngle: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var eSweepAngle: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
}

class EMRARC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBox: platform.windows.RECTL get() = memberAt(8L)
    val ptlStart: platform.windows.POINTL get() = memberAt(24L)
    val ptlEnd: platform.windows.POINTL get() = memberAt(32L)
}

class EMRBITBLT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(100, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var xDest: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var yDest: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var cxDest: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var cyDest: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var dwRop: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var xSrc: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var ySrc: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    val xformSrc: XFORM get() = memberAt(52L)
    var crBkColorSrc: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var iUsageSrc: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var offBmiSrc: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var cbBmiSrc: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var offBitsSrc: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var cbBitsSrc: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
}

class EMRCOLORCORRECTPALETTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val emr: EMR get() = memberAt(0L)
    var ihPalette: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var nFirstEntry: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var nPalEntries: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var nReserved: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class EMRCOLORMATCHTOTARGET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val emr: EMR get() = memberAt(0L)
    var dwAction: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbName: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(24L)
}

class EMRCREATEBRUSHINDIRECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val emr: EMR get() = memberAt(0L)
    var ihBrush: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val lb: LOGBRUSH32 get() = memberAt(12L)
}

class EMRCREATEDIBPATTERNBRUSHPT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val emr: EMR get() = memberAt(0L)
    var ihBrush: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var iUsage: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var offBmi: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbBmi: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var offBits: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cbBits: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class EMRCREATEMONOBRUSH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val emr: EMR get() = memberAt(0L)
    var ihBrush: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var iUsage: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var offBmi: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cbBmi: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var offBits: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cbBits: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class EMRCREATEPALETTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val emr: EMR get() = memberAt(0L)
    var ihPal: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val lgpl: LOGPALETTE get() = memberAt(12L)
}

class EMRCREATEPEN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val emr: EMR get() = memberAt(0L)
    var ihPen: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val lopn: LOGPEN get() = memberAt(12L)
}

class EMRELLIPSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBox: platform.windows.RECTL get() = memberAt(8L)
}

class EMREOF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val emr: EMR get() = memberAt(0L)
    var nPalEntries: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var offPalEntries: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var nSizeLast: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class EMREXCLUDECLIPRECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val emr: EMR get() = memberAt(0L)
    val rclClip: platform.windows.RECTL get() = memberAt(8L)
}

class EMREXTCREATEFONTINDIRECTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(332, 4)

    val emr: EMR get() = memberAt(0L)
    var ihFont: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val elfw: EXTLOGFONTW get() = memberAt(12L)
}

class EMREXTCREATEPEN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    val emr: EMR get() = memberAt(0L)
    var ihPen: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var offBmi: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbBmi: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var offBits: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cbBits: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val elp: EXTLOGPEN32 get() = memberAt(28L)
}

class EMREXTESCAPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val emr: EMR get() = memberAt(0L)
    var iEscape: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var cbEscData: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    val EscData: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class EMREXTFLOODFILL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val emr: EMR get() = memberAt(0L)
    val ptlStart: platform.windows.POINTL get() = memberAt(8L)
    var crColor: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var iMode: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class EMREXTSELECTCLIPRGN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val emr: EMR get() = memberAt(0L)
    var cbRgnData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var iMode: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val RgnData: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class EMREXTTEXTOUTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var iGraphicsMode: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var exScale: Float
        get() = memberAt<FloatVar>(28L).value
        set(value) {
            memberAt<FloatVar>(28L).value = value
        }
    var eyScale: Float
        get() = memberAt<FloatVar>(32L).value
        set(value) {
            memberAt<FloatVar>(32L).value = value
        }
    val emrtext: EMRTEXT get() = memberAt(36L)
}

class EMRFILLPATH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
}

class EMRFILLRGN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var cbRgnData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ihBrush: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val RgnData: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class EMRFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dSignature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var nVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var offData: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class EMRFRAMERGN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var cbRgnData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ihBrush: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val szlStroke: platform.windows.SIZE get() = memberAt(32L)
    val RgnData: CPointer<UByteVar> get() = arrayMemberAt(40L)
}

class EMRGDICOMMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val emr: EMR get() = memberAt(0L)
    var cbData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class EMRGLSBOUNDEDRECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var cbData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(28L)
}

class EMRGLSRECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val emr: EMR get() = memberAt(0L)
    var cbData: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class EMRGRADIENTFILL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var nVer: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var nTri: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ulMode: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val Ver: CPointer<TRIVERTEX> get() = arrayMemberAt(36L)
}

class EMRINVERTRGN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var cbRgnData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val RgnData: CPointer<UByteVar> get() = arrayMemberAt(28L)
}

class EMRLINETO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val emr: EMR get() = memberAt(0L)
    val ptl: platform.windows.POINTL get() = memberAt(8L)
}

class EMRMASKBLT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var xDest: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var yDest: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var cxDest: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var cyDest: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var dwRop: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var xSrc: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var ySrc: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    val xformSrc: XFORM get() = memberAt(52L)
    var crBkColorSrc: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var iUsageSrc: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var offBmiSrc: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var cbBmiSrc: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var offBitsSrc: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var cbBitsSrc: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var xMask: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
    var yMask: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
    var iUsageMask: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var offBmiMask: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var cbBmiMask: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var offBitsMask: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var cbBitsMask: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
}

class EMRMODIFYWORLDTRANSFORM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val emr: EMR get() = memberAt(0L)
    val xform: XFORM get() = memberAt(8L)
    var iMode: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class EMRNAMEDESCAPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val emr: EMR get() = memberAt(0L)
    var iEscape: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var cbDriver: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var cbEscData: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val EscData: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

class EMROFFSETCLIPRGN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val emr: EMR get() = memberAt(0L)
    val ptlOffset: platform.windows.POINTL get() = memberAt(8L)
}

class EMRPLGBLT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(140, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    val aptlDest: CPointer<platform.windows.POINTL> get() = arrayMemberAt(24L)
    var xSrc: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var ySrc: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var cxSrc: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var cySrc: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    val xformSrc: XFORM get() = memberAt(64L)
    var crBkColorSrc: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var iUsageSrc: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var offBmiSrc: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var cbBmiSrc: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var offBitsSrc: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var cbBitsSrc: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var xMask: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
    var yMask: Int
        get() = memberAt<IntVar>(116L).value
        set(value) {
            memberAt<IntVar>(116L).value = value
        }
    var iUsageMask: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var offBmiMask: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var cbBmiMask: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var offBitsMask: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var cbBitsMask: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
}

class EMRPOLYDRAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var cptl: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val aptl: CPointer<platform.windows.POINTL> get() = arrayMemberAt(28L)
    val abTypes: CPointer<UByteVar> get() = arrayMemberAt(36L)
}

class EMRPOLYDRAW16(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var cpts: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val apts: CPointer<platform.windows.POINTS> get() = arrayMemberAt(28L)
    val abTypes: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class EMRPOLYLINE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var cptl: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val aptl: CPointer<platform.windows.POINTL> get() = arrayMemberAt(28L)
}

class EMRPOLYLINE16(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var cpts: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val apts: CPointer<platform.windows.POINTS> get() = arrayMemberAt(28L)
}

class EMRPOLYPOLYLINE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var nPolys: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cptl: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val aPolyCounts: CPointer<UIntVar> get() = arrayMemberAt(32L)
    val aptl: CPointer<platform.windows.POINTL> get() = arrayMemberAt(36L)
}

class EMRPOLYPOLYLINE16(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var nPolys: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cpts: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val aPolyCounts: CPointer<UIntVar> get() = arrayMemberAt(32L)
    val apts: CPointer<platform.windows.POINTS> get() = arrayMemberAt(36L)
}

class EMRPOLYTEXTOUTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var iGraphicsMode: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var exScale: Float
        get() = memberAt<FloatVar>(28L).value
        set(value) {
            memberAt<FloatVar>(28L).value = value
        }
    var eyScale: Float
        get() = memberAt<FloatVar>(32L).value
        set(value) {
            memberAt<FloatVar>(32L).value = value
        }
    var cStrings: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    val aemrtext: CPointer<EMRTEXT> get() = arrayMemberAt(40L)
}

class EMRRESIZEPALETTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val emr: EMR get() = memberAt(0L)
    var ihPal: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cEntries: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class EMRRESTOREDC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val emr: EMR get() = memberAt(0L)
    var iRelative: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class EMRROUNDRECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBox: platform.windows.RECTL get() = memberAt(8L)
    val szlCorner: platform.windows.SIZE get() = memberAt(24L)
}

class EMRSCALEVIEWPORTEXTEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val emr: EMR get() = memberAt(0L)
    var xNum: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var xDenom: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var yNum: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var yDenom: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class EMRSELECTCLIPPATH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val emr: EMR get() = memberAt(0L)
    var iMode: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class EMRSELECTOBJECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val emr: EMR get() = memberAt(0L)
    var ihObject: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class EMRSELECTPALETTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val emr: EMR get() = memberAt(0L)
    var ihPal: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class EMRSETARCDIRECTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val emr: EMR get() = memberAt(0L)
    var iArcDirection: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class EMRSETCOLORADJUSTMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val emr: EMR get() = memberAt(0L)
    val ColorAdjustment: COLORADJUSTMENT get() = memberAt(8L)
}

class EMRSETCOLORSPACE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val emr: EMR get() = memberAt(0L)
    var ihCS: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class EMRSETDIBITSTODEVICE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var xDest: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var yDest: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var xSrc: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var ySrc: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var cxSrc: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var cySrc: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var offBmiSrc: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var cbBmiSrc: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var offBitsSrc: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var cbBitsSrc: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var iUsageSrc: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var iStartScan: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var cScans: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

class EMRSETICMPROFILE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val emr: EMR get() = memberAt(0L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cbName: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

class EMRSETMAPPERFLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val emr: EMR get() = memberAt(0L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class EMRSETMITERLIMIT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val emr: EMR get() = memberAt(0L)
    var eMiterLimit: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

class EMRSETPALETTEENTRIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val emr: EMR get() = memberAt(0L)
    var ihPal: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var iStart: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cEntries: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val aPalEntries: CPointer<PALETTEENTRY> get() = arrayMemberAt(20L)
}

class EMRSETPIXELV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val emr: EMR get() = memberAt(0L)
    val ptlPixel: platform.windows.POINTL get() = memberAt(8L)
    var crColor: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class EMRSETTEXTCOLOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val emr: EMR get() = memberAt(0L)
    var crColor: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class EMRSETVIEWPORTEXTEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val emr: EMR get() = memberAt(0L)
    val szlExtent: platform.windows.SIZE get() = memberAt(8L)
}

class EMRSETVIEWPORTORGEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val emr: EMR get() = memberAt(0L)
    val ptlOrigin: platform.windows.POINTL get() = memberAt(8L)
}

class EMRSETWORLDTRANSFORM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val emr: EMR get() = memberAt(0L)
    val xform: XFORM get() = memberAt(8L)
}

class EMRSTRETCHBLT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(108, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var xDest: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var yDest: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var cxDest: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var cyDest: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var dwRop: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var xSrc: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var ySrc: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    val xformSrc: XFORM get() = memberAt(52L)
    var crBkColorSrc: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var iUsageSrc: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var offBmiSrc: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var cbBmiSrc: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var offBitsSrc: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var cbBitsSrc: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var cxSrc: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
    var cySrc: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
}

class EMRSTRETCHDIBITS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var xDest: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var yDest: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var xSrc: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var ySrc: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var cxSrc: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var cySrc: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var offBmiSrc: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var cbBmiSrc: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var offBitsSrc: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var cbBitsSrc: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var iUsageSrc: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwRop: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var cxDest: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var cyDest: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
}

class EMRTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val ptlReference: platform.windows.POINTL get() = memberAt(0L)
    var nChars: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var offString: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var fOptions: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val rcl: platform.windows.RECTL get() = memberAt(20L)
    var offDx: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class EMRTRANSPARENTBLT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(108, 4)

    val emr: EMR get() = memberAt(0L)
    val rclBounds: platform.windows.RECTL get() = memberAt(8L)
    var xDest: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var yDest: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var cxDest: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var cyDest: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var dwRop: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var xSrc: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var ySrc: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    val xformSrc: XFORM get() = memberAt(52L)
    var crBkColorSrc: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var iUsageSrc: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var offBmiSrc: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var cbBmiSrc: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var offBitsSrc: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var cbBitsSrc: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var cxSrc: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
    var cySrc: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
}

typealias ENHANCED_METAFILE_RECORD_TYPE = UInt

const val EMR_HEADER: UInt = 0x1u

const val EMR_POLYBEZIER: UInt = 0x2u

const val EMR_POLYGON: UInt = 0x3u

const val EMR_POLYLINE: UInt = 0x4u

const val EMR_POLYBEZIERTO: UInt = 0x5u

const val EMR_POLYLINETO: UInt = 0x6u

const val EMR_POLYPOLYLINE: UInt = 0x7u

const val EMR_POLYPOLYGON: UInt = 0x8u

const val EMR_SETWINDOWEXTEX: UInt = 0x9u

const val EMR_SETWINDOWORGEX: UInt = 0xau

const val EMR_SETVIEWPORTEXTEX: UInt = 0xbu

const val EMR_SETVIEWPORTORGEX: UInt = 0xcu

const val EMR_SETBRUSHORGEX: UInt = 0xdu

const val EMR_EOF: UInt = 0xeu

const val EMR_SETPIXELV: UInt = 0xfu

const val EMR_SETMAPPERFLAGS: UInt = 0x10u

const val EMR_SETMAPMODE: UInt = 0x11u

const val EMR_SETBKMODE: UInt = 0x12u

const val EMR_SETPOLYFILLMODE: UInt = 0x13u

const val EMR_SETROP2: UInt = 0x14u

const val EMR_SETSTRETCHBLTMODE: UInt = 0x15u

const val EMR_SETTEXTALIGN: UInt = 0x16u

const val EMR_SETCOLORADJUSTMENT: UInt = 0x17u

const val EMR_SETTEXTCOLOR: UInt = 0x18u

const val EMR_SETBKCOLOR: UInt = 0x19u

const val EMR_OFFSETCLIPRGN: UInt = 0x1au

const val EMR_MOVETOEX: UInt = 0x1bu

const val EMR_SETMETARGN: UInt = 0x1cu

const val EMR_EXCLUDECLIPRECT: UInt = 0x1du

const val EMR_INTERSECTCLIPRECT: UInt = 0x1eu

const val EMR_SCALEVIEWPORTEXTEX: UInt = 0x1fu

const val EMR_SCALEWINDOWEXTEX: UInt = 0x20u

const val EMR_SAVEDC: UInt = 0x21u

const val EMR_RESTOREDC: UInt = 0x22u

const val EMR_SETWORLDTRANSFORM: UInt = 0x23u

const val EMR_MODIFYWORLDTRANSFORM: UInt = 0x24u

const val EMR_SELECTOBJECT: UInt = 0x25u

const val EMR_CREATEPEN: UInt = 0x26u

const val EMR_CREATEBRUSHINDIRECT: UInt = 0x27u

const val EMR_DELETEOBJECT: UInt = 0x28u

const val EMR_ANGLEARC: UInt = 0x29u

const val EMR_ELLIPSE: UInt = 0x2au

const val EMR_RECTANGLE: UInt = 0x2bu

const val EMR_ROUNDRECT: UInt = 0x2cu

const val EMR_ARC: UInt = 0x2du

const val EMR_CHORD: UInt = 0x2eu

const val EMR_PIE: UInt = 0x2fu

const val EMR_SELECTPALETTE: UInt = 0x30u

const val EMR_CREATEPALETTE: UInt = 0x31u

const val EMR_SETPALETTEENTRIES: UInt = 0x32u

const val EMR_RESIZEPALETTE: UInt = 0x33u

const val EMR_REALIZEPALETTE: UInt = 0x34u

const val EMR_EXTFLOODFILL: UInt = 0x35u

const val EMR_LINETO: UInt = 0x36u

const val EMR_ARCTO: UInt = 0x37u

const val EMR_POLYDRAW: UInt = 0x38u

const val EMR_SETARCDIRECTION: UInt = 0x39u

const val EMR_SETMITERLIMIT: UInt = 0x3au

const val EMR_BEGINPATH: UInt = 0x3bu

const val EMR_ENDPATH: UInt = 0x3cu

const val EMR_CLOSEFIGURE: UInt = 0x3du

const val EMR_FILLPATH: UInt = 0x3eu

const val EMR_STROKEANDFILLPATH: UInt = 0x3fu

const val EMR_STROKEPATH: UInt = 0x40u

const val EMR_FLATTENPATH: UInt = 0x41u

const val EMR_WIDENPATH: UInt = 0x42u

const val EMR_SELECTCLIPPATH: UInt = 0x43u

const val EMR_ABORTPATH: UInt = 0x44u

const val EMR_GDICOMMENT: UInt = 0x46u

const val EMR_FILLRGN: UInt = 0x47u

const val EMR_FRAMERGN: UInt = 0x48u

const val EMR_INVERTRGN: UInt = 0x49u

const val EMR_PAINTRGN: UInt = 0x4au

const val EMR_EXTSELECTCLIPRGN: UInt = 0x4bu

const val EMR_BITBLT: UInt = 0x4cu

const val EMR_STRETCHBLT: UInt = 0x4du

const val EMR_MASKBLT: UInt = 0x4eu

const val EMR_PLGBLT: UInt = 0x4fu

const val EMR_SETDIBITSTODEVICE: UInt = 0x50u

const val EMR_STRETCHDIBITS: UInt = 0x51u

const val EMR_EXTCREATEFONTINDIRECTW: UInt = 0x52u

const val EMR_EXTTEXTOUTA: UInt = 0x53u

const val EMR_EXTTEXTOUTW: UInt = 0x54u

const val EMR_POLYBEZIER16: UInt = 0x55u

const val EMR_POLYGON16: UInt = 0x56u

const val EMR_POLYLINE16: UInt = 0x57u

const val EMR_POLYBEZIERTO16: UInt = 0x58u

const val EMR_POLYLINETO16: UInt = 0x59u

const val EMR_POLYPOLYLINE16: UInt = 0x5au

const val EMR_POLYPOLYGON16: UInt = 0x5bu

const val EMR_POLYDRAW16: UInt = 0x5cu

const val EMR_CREATEMONOBRUSH: UInt = 0x5du

const val EMR_CREATEDIBPATTERNBRUSHPT: UInt = 0x5eu

const val EMR_EXTCREATEPEN: UInt = 0x5fu

const val EMR_POLYTEXTOUTA: UInt = 0x60u

const val EMR_POLYTEXTOUTW: UInt = 0x61u

const val EMR_SETICMMODE: UInt = 0x62u

const val EMR_CREATECOLORSPACE: UInt = 0x63u

const val EMR_SETCOLORSPACE: UInt = 0x64u

const val EMR_DELETECOLORSPACE: UInt = 0x65u

const val EMR_GLSRECORD: UInt = 0x66u

const val EMR_GLSBOUNDEDRECORD: UInt = 0x67u

const val EMR_PIXELFORMAT: UInt = 0x68u

const val EMR_RESERVED_105: UInt = 0x69u

const val EMR_RESERVED_106: UInt = 0x6au

const val EMR_RESERVED_107: UInt = 0x6bu

const val EMR_RESERVED_108: UInt = 0x6cu

const val EMR_RESERVED_109: UInt = 0x6du

const val EMR_RESERVED_110: UInt = 0x6eu

const val EMR_COLORCORRECTPALETTE: UInt = 0x6fu

const val EMR_SETICMPROFILEA: UInt = 0x70u

const val EMR_SETICMPROFILEW: UInt = 0x71u

const val EMR_ALPHABLEND: UInt = 0x72u

const val EMR_SETLAYOUT: UInt = 0x73u

const val EMR_TRANSPARENTBLT: UInt = 0x74u

const val EMR_RESERVED_117: UInt = 0x75u

const val EMR_GRADIENTFILL: UInt = 0x76u

const val EMR_RESERVED_119: UInt = 0x77u

const val EMR_RESERVED_120: UInt = 0x78u

const val EMR_COLORMATCHTOTARGETW: UInt = 0x79u

const val EMR_CREATECOLORSPACEW: UInt = 0x7au

const val EMR_MIN: UInt = 0x1u

const val EMR_MAX: UInt = 0x7au

class ENHMETAHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(108, 4)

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
    var cbPixelFormat: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var offPixelFormat: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var bOpenGL: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    val szlMicrometers: platform.windows.SIZE get() = memberAt(100L)
}

class ENHMETARECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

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
    val dParm: CPointer<UIntVar> get() = arrayMemberAt(8L)
}

class ENUMLOGFONTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(156, 4)

    val elfLogFont: LOGFONTA get() = memberAt(0L)
    val elfFullName: CPointer<UByteVar> get() = arrayMemberAt(60L)
    val elfStyle: CPointer<UByteVar> get() = arrayMemberAt(124L)
}

class ENUMLOGFONTEXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(188, 4)

    val elfLogFont: LOGFONTA get() = memberAt(0L)
    val elfFullName: CPointer<UByteVar> get() = arrayMemberAt(60L)
    val elfStyle: CPointer<UByteVar> get() = arrayMemberAt(124L)
    val elfScript: CPointer<UByteVar> get() = arrayMemberAt(156L)
}

class ENUMLOGFONTEXDVA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(260, 4)

    val elfEnumLogfontEx: ENUMLOGFONTEXA get() = memberAt(0L)
    val elfDesignVector: DESIGNVECTOR get() = memberAt(188L)
}

class ENUMLOGFONTEXDVW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(420, 4)

    val elfEnumLogfontEx: ENUMLOGFONTEXW get() = memberAt(0L)
    val elfDesignVector: DESIGNVECTOR get() = memberAt(348L)
}

class ENUMLOGFONTEXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(348, 4)

    val elfLogFont: LOGFONTW get() = memberAt(0L)
    val elfFullName: CPointer<UShortVar> get() = arrayMemberAt(92L)
    val elfStyle: CPointer<UShortVar> get() = arrayMemberAt(220L)
    val elfScript: CPointer<UShortVar> get() = arrayMemberAt(284L)
}

class ENUMLOGFONTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(284, 4)

    val elfLogFont: LOGFONTW get() = memberAt(0L)
    val elfFullName: CPointer<UShortVar> get() = arrayMemberAt(92L)
    val elfStyle: CPointer<UShortVar> get() = arrayMemberAt(220L)
}

typealias ENUM_DISPLAY_SETTINGS_FLAGS = UInt

const val EDS_RAWMODE: UInt = 0x2u

const val EDS_ROTATEDMODE: UInt = 0x4u

typealias ENUM_DISPLAY_SETTINGS_MODE = UInt

const val ENUM_CURRENT_SETTINGS: UInt = 0xffffffffu

const val ENUM_REGISTRY_SETTINGS: UInt = 0xfffffffeu

typealias ETO_OPTIONS = UInt

const val ETO_OPAQUE: UInt = 0x2u

const val ETO_CLIPPED: UInt = 0x4u

const val ETO_GLYPH_INDEX: UInt = 0x10u

const val ETO_RTLREADING: UInt = 0x80u

const val ETO_NUMERICSLOCAL: UInt = 0x400u

const val ETO_NUMERICSLATIN: UInt = 0x800u

const val ETO_IGNORELANGUAGE: UInt = 0x1000u

const val ETO_PDY: UInt = 0x2000u

const val ETO_REVERSE_INDEX_MAP: UInt = 0x10000u

class EXTLOGFONTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 4)

    val elfLogFont: LOGFONTA get() = memberAt(0L)
    val elfFullName: CPointer<UByteVar> get() = arrayMemberAt(60L)
    val elfStyle: CPointer<UByteVar> get() = arrayMemberAt(124L)
    var elfVersion: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
    var elfStyleSize: UInt
        get() = memberAt<UIntVar>(160L).value
        set(value) {
            memberAt<UIntVar>(160L).value = value
        }
    var elfMatch: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
    var elfReserved: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
    val elfVendorId: CPointer<UByteVar> get() = arrayMemberAt(172L)
    var elfCulture: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    val elfPanose: PANOSE get() = memberAt(180L)
}

class EXTLOGFONTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(320, 4)

    val elfLogFont: LOGFONTW get() = memberAt(0L)
    val elfFullName: CPointer<UShortVar> get() = arrayMemberAt(92L)
    val elfStyle: CPointer<UShortVar> get() = arrayMemberAt(220L)
    var elfVersion: UInt
        get() = memberAt<UIntVar>(284L).value
        set(value) {
            memberAt<UIntVar>(284L).value = value
        }
    var elfStyleSize: UInt
        get() = memberAt<UIntVar>(288L).value
        set(value) {
            memberAt<UIntVar>(288L).value = value
        }
    var elfMatch: UInt
        get() = memberAt<UIntVar>(292L).value
        set(value) {
            memberAt<UIntVar>(292L).value = value
        }
    var elfReserved: UInt
        get() = memberAt<UIntVar>(296L).value
        set(value) {
            memberAt<UIntVar>(296L).value = value
        }
    val elfVendorId: CPointer<UByteVar> get() = arrayMemberAt(300L)
    var elfCulture: UInt
        get() = memberAt<UIntVar>(304L).value
        set(value) {
            memberAt<UIntVar>(304L).value = value
        }
    val elfPanose: PANOSE get() = memberAt(308L)
}

class EXTLOGPEN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var elpPenStyle: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var elpWidth: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var elpBrushStyle: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var elpColor: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var elpHatch: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var elpNumEntries: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val elpStyleEntry: CPointer<UIntVar> get() = arrayMemberAt(28L)
}

class EXTLOGPEN32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var elpPenStyle: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var elpWidth: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var elpBrushStyle: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var elpColor: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var elpHatch: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var elpNumEntries: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val elpStyleEntry: CPointer<UIntVar> get() = arrayMemberAt(24L)
}

typealias EXT_FLOOD_FILL_TYPE = UInt

const val FLOODFILLBORDER: UInt = 0x0u

const val FLOODFILLSURFACE: UInt = 0x1u

class FIXED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var fract: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var value: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
}

typealias FONT_CHARSET = UByte

const val ANSI_CHARSET: UByte = 0u

const val DEFAULT_CHARSET: UByte = 1u

const val SYMBOL_CHARSET: UByte = 2u

const val SHIFTJIS_CHARSET: UByte = 128u

const val HANGEUL_CHARSET: UByte = 129u

const val HANGUL_CHARSET: UByte = 129u

const val GB2312_CHARSET: UByte = 134u

const val CHINESEBIG5_CHARSET: UByte = 136u

const val OEM_CHARSET: UByte = 255u

const val JOHAB_CHARSET: UByte = 130u

const val HEBREW_CHARSET: UByte = 177u

const val ARABIC_CHARSET: UByte = 178u

const val GREEK_CHARSET: UByte = 161u

const val TURKISH_CHARSET: UByte = 162u

const val VIETNAMESE_CHARSET: UByte = 163u

const val THAI_CHARSET: UByte = 222u

const val EASTEUROPE_CHARSET: UByte = 238u

const val RUSSIAN_CHARSET: UByte = 204u

const val MAC_CHARSET: UByte = 77u

const val BALTIC_CHARSET: UByte = 186u

typealias FONT_CLIP_PRECISION = UByte

const val CLIP_DEFAULT_PRECIS: UByte = 0u

const val CLIP_CHARACTER_PRECIS: UByte = 1u

const val CLIP_STROKE_PRECIS: UByte = 2u

const val CLIP_MASK: UByte = 15u

const val CLIP_LH_ANGLES: UByte = 16u

const val CLIP_TT_ALWAYS: UByte = 32u

const val CLIP_DFA_DISABLE: UByte = 64u

const val CLIP_EMBEDDED: UByte = 128u

const val CLIP_DFA_OVERRIDE: UByte = 64u

typealias FONT_FAMILY = UByte

const val FF_DECORATIVE: UByte = 80u

const val FF_DONTCARE: UByte = 0u

const val FF_MODERN: UByte = 48u

const val FF_ROMAN: UByte = 16u

const val FF_SCRIPT: UByte = 64u

const val FF_SWISS: UByte = 32u

typealias FONT_LICENSE_PRIVS = UInt

const val LICENSE_PREVIEWPRINT: UInt = 0x4u

const val LICENSE_EDITABLE: UInt = 0x8u

const val LICENSE_INSTALLABLE: UInt = 0x0u

const val LICENSE_NOEMBEDDING: UInt = 0x2u

const val LICENSE_DEFAULT: UInt = 0x0u

typealias FONT_OUTPUT_PRECISION = UByte

const val OUT_DEFAULT_PRECIS: UByte = 0u

const val OUT_STRING_PRECIS: UByte = 1u

const val OUT_CHARACTER_PRECIS: UByte = 2u

const val OUT_STROKE_PRECIS: UByte = 3u

const val OUT_TT_PRECIS: UByte = 4u

const val OUT_DEVICE_PRECIS: UByte = 5u

const val OUT_RASTER_PRECIS: UByte = 6u

const val OUT_TT_ONLY_PRECIS: UByte = 7u

const val OUT_OUTLINE_PRECIS: UByte = 8u

const val OUT_SCREEN_OUTLINE_PRECIS: UByte = 9u

const val OUT_PS_ONLY_PRECIS: UByte = 10u

typealias FONT_PITCH = UByte

const val DEFAULT_PITCH: UByte = 0u

const val FIXED_PITCH: UByte = 1u

const val VARIABLE_PITCH: UByte = 2u

typealias FONT_QUALITY = UByte

const val DEFAULT_QUALITY: UByte = 0u

const val DRAFT_QUALITY: UByte = 1u

const val PROOF_QUALITY: UByte = 2u

const val NONANTIALIASED_QUALITY: UByte = 3u

const val ANTIALIASED_QUALITY: UByte = 4u

const val CLEARTYPE_QUALITY: UByte = 5u

typealias FONT_RESOURCE_CHARACTERISTICS = UInt

const val FR_PRIVATE: UInt = 0x10u

const val FR_NOT_ENUM: UInt = 0x20u

typealias FONT_WEIGHT = UInt

const val FW_DONTCARE: UInt = 0x0u

const val FW_THIN: UInt = 0x64u

const val FW_EXTRALIGHT: UInt = 0xc8u

const val FW_LIGHT: UInt = 0x12cu

const val FW_NORMAL: UInt = 0x190u

const val FW_MEDIUM: UInt = 0x1f4u

const val FW_SEMIBOLD: UInt = 0x258u

const val FW_BOLD: UInt = 0x2bcu

const val FW_EXTRABOLD: UInt = 0x320u

const val FW_HEAVY: UInt = 0x384u

const val FW_ULTRALIGHT: UInt = 0xc8u

const val FW_REGULAR: UInt = 0x190u

const val FW_DEMIBOLD: UInt = 0x258u

const val FW_ULTRABOLD: UInt = 0x320u

const val FW_BLACK: UInt = 0x384u

class GCP_RESULTSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var lStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpOutString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpOrder: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpDx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpCaretPos: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpGlyphs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var nGlyphs: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var nMaxFit: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
}

class GCP_RESULTSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var lStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpOutString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpOrder: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpDx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpCaretPos: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpGlyphs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var nGlyphs: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var nMaxFit: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
}

typealias GDI_REGION_TYPE = Int

const val RGN_ERROR: Int = 0

const val NULLREGION: Int = 1

const val SIMPLEREGION: Int = 2

const val COMPLEXREGION: Int = 3

typealias GET_CHARACTER_PLACEMENT_FLAGS = UInt

const val GCP_CLASSIN: UInt = 0x80000u

const val GCP_DIACRITIC: UInt = 0x100u

const val GCP_DISPLAYZWG: UInt = 0x400000u

const val GCP_GLYPHSHAPE: UInt = 0x10u

const val GCP_JUSTIFY: UInt = 0x10000u

const val GCP_KASHIDA: UInt = 0x400u

const val GCP_LIGATE: UInt = 0x20u

const val GCP_MAXEXTENT: UInt = 0x100000u

const val GCP_NEUTRALOVERRIDE: UInt = 0x2000000u

const val GCP_NUMERICOVERRIDE: UInt = 0x1000000u

const val GCP_NUMERICSLATIN: UInt = 0x4000000u

const val GCP_NUMERICSLOCAL: UInt = 0x8000000u

const val GCP_REORDER: UInt = 0x2u

const val GCP_SYMSWAPOFF: UInt = 0x800000u

const val GCP_USEKERNING: UInt = 0x8u

typealias GET_DCX_FLAGS = UInt

const val DCX_WINDOW: UInt = 0x1u

const val DCX_CACHE: UInt = 0x2u

const val DCX_PARENTCLIP: UInt = 0x20u

const val DCX_CLIPSIBLINGS: UInt = 0x10u

const val DCX_CLIPCHILDREN: UInt = 0x8u

const val DCX_NORESETATTRS: UInt = 0x4u

const val DCX_LOCKWINDOWUPDATE: UInt = 0x400u

const val DCX_EXCLUDERGN: UInt = 0x40u

const val DCX_INTERSECTRGN: UInt = 0x80u

const val DCX_INTERSECTUPDATE: UInt = 0x200u

const val DCX_VALIDATE: UInt = 0x200000u

typealias GET_DEVICE_CAPS_INDEX = UInt

const val DRIVERVERSION: UInt = 0x0u

const val TECHNOLOGY: UInt = 0x2u

const val HORZSIZE: UInt = 0x4u

const val VERTSIZE: UInt = 0x6u

const val HORZRES: UInt = 0x8u

const val VERTRES: UInt = 0xau

const val BITSPIXEL: UInt = 0xcu

const val PLANES: UInt = 0xeu

const val NUMBRUSHES: UInt = 0x10u

const val NUMPENS: UInt = 0x12u

const val NUMMARKERS: UInt = 0x14u

const val NUMFONTS: UInt = 0x16u

const val NUMCOLORS: UInt = 0x18u

const val PDEVICESIZE: UInt = 0x1au

const val CURVECAPS: UInt = 0x1cu

const val LINECAPS: UInt = 0x1eu

const val POLYGONALCAPS: UInt = 0x20u

const val TEXTCAPS: UInt = 0x22u

const val CLIPCAPS: UInt = 0x24u

const val RASTERCAPS: UInt = 0x26u

const val ASPECTX: UInt = 0x28u

const val ASPECTY: UInt = 0x2au

const val ASPECTXY: UInt = 0x2cu

const val LOGPIXELSX: UInt = 0x58u

const val LOGPIXELSY: UInt = 0x5au

const val SIZEPALETTE: UInt = 0x68u

const val NUMRESERVED: UInt = 0x6au

const val COLORRES: UInt = 0x6cu

const val PHYSICALWIDTH: UInt = 0x6eu

const val PHYSICALHEIGHT: UInt = 0x6fu

const val PHYSICALOFFSETX: UInt = 0x70u

const val PHYSICALOFFSETY: UInt = 0x71u

const val SCALINGFACTORX: UInt = 0x72u

const val SCALINGFACTORY: UInt = 0x73u

const val VREFRESH: UInt = 0x74u

const val DESKTOPVERTRES: UInt = 0x75u

const val DESKTOPHORZRES: UInt = 0x76u

const val BLTALIGNMENT: UInt = 0x77u

const val SHADEBLENDCAPS: UInt = 0x78u

const val COLORMGMTCAPS: UInt = 0x79u

typealias GET_GLYPH_OUTLINE_FORMAT = UInt

const val GGO_BEZIER: UInt = 0x3u

const val GGO_BITMAP: UInt = 0x1u

const val GGO_GLYPH_INDEX: UInt = 0x80u

const val GGO_GRAY2_BITMAP: UInt = 0x4u

const val GGO_GRAY4_BITMAP: UInt = 0x5u

const val GGO_GRAY8_BITMAP: UInt = 0x6u

const val GGO_METRICS: UInt = 0x0u

const val GGO_NATIVE: UInt = 0x2u

const val GGO_UNHINTED: UInt = 0x100u

typealias GET_STOCK_OBJECT_FLAGS = Int

const val BLACK_BRUSH: Int = 4

const val DKGRAY_BRUSH: Int = 3

const val DC_BRUSH: Int = 18

const val GRAY_BRUSH: Int = 2

const val HOLLOW_BRUSH: Int = 5

const val LTGRAY_BRUSH: Int = 1

const val NULL_BRUSH: Int = 5

const val WHITE_BRUSH: Int = 0

const val BLACK_PEN: Int = 7

const val DC_PEN: Int = 19

const val NULL_PEN: Int = 8

const val WHITE_PEN: Int = 6

const val ANSI_FIXED_FONT: Int = 11

const val ANSI_VAR_FONT: Int = 12

const val DEVICE_DEFAULT_FONT: Int = 14

const val DEFAULT_GUI_FONT: Int = 17

const val OEM_FIXED_FONT: Int = 10

const val SYSTEM_FONT: Int = 13

const val SYSTEM_FIXED_FONT: Int = 16

const val DEFAULT_PALETTE: Int = 15

class GLYPHMETRICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var gmBlackBoxX: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var gmBlackBoxY: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val gmptGlyphOrigin: platform.windows.POINT get() = memberAt(8L)
    var gmCellIncX: Short
        get() = memberAt<ShortVar>(16L).value
        set(value) {
            memberAt<ShortVar>(16L).value = value
        }
    var gmCellIncY: Short
        get() = memberAt<ShortVar>(18L).value
        set(value) {
            memberAt<ShortVar>(18L).value = value
        }
}

class GLYPHSET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var cbThis: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flAccel: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cGlyphsSupported: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cRanges: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val ranges: CPointer<WCRANGE> get() = arrayMemberAt(16L)
}

typealias GRADIENT_FILL = UInt

const val GRADIENT_FILL_RECT_H: UInt = 0x0u

const val GRADIENT_FILL_RECT_V: UInt = 0x1u

const val GRADIENT_FILL_TRIANGLE: UInt = 0x2u

class GRADIENT_RECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var UpperLeft: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var LowerRight: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class GRADIENT_TRIANGLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Vertex1: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Vertex2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Vertex3: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias GRAPHICS_MODE = Int

const val GM_COMPATIBLE: Int = 1

const val GM_ADVANCED: Int = 2

class HANDLETABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    val objectHandle: CPointer<COpaquePointerVar> get() = arrayMemberAt(0L)
}

typealias HATCH_BRUSH_STYLE = Int

const val HS_BDIAGONAL: Int = 3

const val HS_CROSS: Int = 4

const val HS_DIAGCROSS: Int = 5

const val HS_FDIAGONAL: Int = 2

const val HS_HORIZONTAL: Int = 0

const val HS_VERTICAL: Int = 1

typealias HBITMAP = COpaquePointer?

typealias HBRUSH = COpaquePointer?

typealias HDC = COpaquePointer?

typealias HDC_MAP_MODE = Int

const val MM_ANISOTROPIC: Int = 8

const val MM_HIENGLISH: Int = 5

const val MM_HIMETRIC: Int = 3

const val MM_ISOTROPIC: Int = 7

const val MM_LOENGLISH: Int = 4

const val MM_LOMETRIC: Int = 2

const val MM_TEXT: Int = 1

const val MM_TWIPS: Int = 6

typealias HENHMETAFILE = COpaquePointer?

typealias HFONT = COpaquePointer?

typealias HGDIOBJ = COpaquePointer?

typealias HMETAFILE = COpaquePointer?

typealias HMONITOR = COpaquePointer?

typealias HPALETTE = COpaquePointer?

typealias HPEN = COpaquePointer?

typealias HRGN = COpaquePointer?

class KERNINGPAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var wFirst: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wSecond: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var iKernAmount: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class LOGBRUSH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var lbStyle: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lbColor: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lbHatch: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class LOGBRUSH32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var lbStyle: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lbColor: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lbHatch: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class LOGFONTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var lfHeight: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var lfWidth: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var lfEscapement: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var lfOrientation: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var lfWeight: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var lfItalic: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var lfUnderline: UByte
        get() = memberAt<UByteVar>(21L).value
        set(value) {
            memberAt<UByteVar>(21L).value = value
        }
    var lfStrikeOut: UByte
        get() = memberAt<UByteVar>(22L).value
        set(value) {
            memberAt<UByteVar>(22L).value = value
        }
    var lfCharSet: UByte
        get() = memberAt<UByteVar>(23L).value
        set(value) {
            memberAt<UByteVar>(23L).value = value
        }
    var lfOutPrecision: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    var lfClipPrecision: UByte
        get() = memberAt<UByteVar>(25L).value
        set(value) {
            memberAt<UByteVar>(25L).value = value
        }
    var lfQuality: UByte
        get() = memberAt<UByteVar>(26L).value
        set(value) {
            memberAt<UByteVar>(26L).value = value
        }
    var lfPitchAndFamily: UByte
        get() = memberAt<UByteVar>(27L).value
        set(value) {
            memberAt<UByteVar>(27L).value = value
        }
    val lfFaceName: CPointer<ByteVar> get() = arrayMemberAt(28L)
}

class LOGFONTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(92, 4)

    var lfHeight: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var lfWidth: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var lfEscapement: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var lfOrientation: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var lfWeight: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var lfItalic: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var lfUnderline: UByte
        get() = memberAt<UByteVar>(21L).value
        set(value) {
            memberAt<UByteVar>(21L).value = value
        }
    var lfStrikeOut: UByte
        get() = memberAt<UByteVar>(22L).value
        set(value) {
            memberAt<UByteVar>(22L).value = value
        }
    var lfCharSet: UByte
        get() = memberAt<UByteVar>(23L).value
        set(value) {
            memberAt<UByteVar>(23L).value = value
        }
    var lfOutPrecision: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    var lfClipPrecision: UByte
        get() = memberAt<UByteVar>(25L).value
        set(value) {
            memberAt<UByteVar>(25L).value = value
        }
    var lfQuality: UByte
        get() = memberAt<UByteVar>(26L).value
        set(value) {
            memberAt<UByteVar>(26L).value = value
        }
    var lfPitchAndFamily: UByte
        get() = memberAt<UByteVar>(27L).value
        set(value) {
            memberAt<UByteVar>(27L).value = value
        }
    val lfFaceName: CPointer<UShortVar> get() = arrayMemberAt(28L)
}

class LOGPALETTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var palVersion: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var palNumEntries: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val palPalEntry: CPointer<PALETTEENTRY> get() = arrayMemberAt(4L)
}

class LOGPEN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var lopnStyle: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val lopnWidth: platform.windows.POINT get() = memberAt(4L)
    var lopnColor: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class MAT2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 2)

    val eM11: FIXED get() = memberAt(0L)
    val eM12: FIXED get() = memberAt(4L)
    val eM21: FIXED get() = memberAt(8L)
    val eM22: FIXED get() = memberAt(12L)
}

class METAHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 2)

    var mtType: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var mtHeaderSize: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var mtVersion: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var mtSize: UInt
        get() = memberAt<UIntVar>(6L).value
        set(value) {
            memberAt<UIntVar>(6L).value = value
        }
    var mtNoObjects: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var mtMaxRecord: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var mtNoParameters: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
}

class METARECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var rdSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rdFunction: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    val rdParm: CPointer<UShortVar> get() = arrayMemberAt(6L)
}

typealias MODIFY_WORLD_TRANSFORM_MODE = UInt

const val MWT_IDENTITY: UInt = 0x1u

const val MWT_LEFTMULTIPLY: UInt = 0x2u

const val MWT_RIGHTMULTIPLY: UInt = 0x3u

class MONITORINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val rcMonitor: platform.windows.RECT get() = memberAt(4L)
    val rcWork: platform.windows.RECT get() = memberAt(20L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class MONITORINFOEXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 4)

    val monitorInfo: MONITORINFO get() = memberAt(0L)
    val szDevice: CPointer<ByteVar> get() = arrayMemberAt(40L)
}

class MONITORINFOEXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 4)

    val monitorInfo: MONITORINFO get() = memberAt(0L)
    val szDevice: CPointer<UShortVar> get() = arrayMemberAt(40L)
}

typealias MONITOR_FROM_FLAGS = UInt

const val MONITOR_DEFAULTTONEAREST: UInt = 0x2u

const val MONITOR_DEFAULTTONULL: UInt = 0x0u

const val MONITOR_DEFAULTTOPRIMARY: UInt = 0x1u

class NEWTEXTMETRICA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 4)

    var tmHeight: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var tmAscent: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var tmDescent: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var tmInternalLeading: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var tmExternalLeading: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var tmAveCharWidth: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var tmMaxCharWidth: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var tmWeight: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var tmOverhang: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var tmDigitizedAspectX: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var tmDigitizedAspectY: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var tmFirstChar: UByte
        get() = memberAt<UByteVar>(44L).value
        set(value) {
            memberAt<UByteVar>(44L).value = value
        }
    var tmLastChar: UByte
        get() = memberAt<UByteVar>(45L).value
        set(value) {
            memberAt<UByteVar>(45L).value = value
        }
    var tmDefaultChar: UByte
        get() = memberAt<UByteVar>(46L).value
        set(value) {
            memberAt<UByteVar>(46L).value = value
        }
    var tmBreakChar: UByte
        get() = memberAt<UByteVar>(47L).value
        set(value) {
            memberAt<UByteVar>(47L).value = value
        }
    var tmItalic: UByte
        get() = memberAt<UByteVar>(48L).value
        set(value) {
            memberAt<UByteVar>(48L).value = value
        }
    var tmUnderlined: UByte
        get() = memberAt<UByteVar>(49L).value
        set(value) {
            memberAt<UByteVar>(49L).value = value
        }
    var tmStruckOut: UByte
        get() = memberAt<UByteVar>(50L).value
        set(value) {
            memberAt<UByteVar>(50L).value = value
        }
    var tmPitchAndFamily: UByte
        get() = memberAt<UByteVar>(51L).value
        set(value) {
            memberAt<UByteVar>(51L).value = value
        }
    var tmCharSet: UByte
        get() = memberAt<UByteVar>(52L).value
        set(value) {
            memberAt<UByteVar>(52L).value = value
        }
    var ntmFlags: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ntmSizeEM: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var ntmCellHeight: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var ntmAvgWidth: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
}

class NEWTEXTMETRICW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    var tmHeight: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var tmAscent: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var tmDescent: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var tmInternalLeading: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var tmExternalLeading: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var tmAveCharWidth: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var tmMaxCharWidth: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var tmWeight: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var tmOverhang: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var tmDigitizedAspectX: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var tmDigitizedAspectY: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var tmFirstChar: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var tmLastChar: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    var tmDefaultChar: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var tmBreakChar: UShort
        get() = memberAt<UShortVar>(50L).value
        set(value) {
            memberAt<UShortVar>(50L).value = value
        }
    var tmItalic: UByte
        get() = memberAt<UByteVar>(52L).value
        set(value) {
            memberAt<UByteVar>(52L).value = value
        }
    var tmUnderlined: UByte
        get() = memberAt<UByteVar>(53L).value
        set(value) {
            memberAt<UByteVar>(53L).value = value
        }
    var tmStruckOut: UByte
        get() = memberAt<UByteVar>(54L).value
        set(value) {
            memberAt<UByteVar>(54L).value = value
        }
    var tmPitchAndFamily: UByte
        get() = memberAt<UByteVar>(55L).value
        set(value) {
            memberAt<UByteVar>(55L).value = value
        }
    var tmCharSet: UByte
        get() = memberAt<UByteVar>(56L).value
        set(value) {
            memberAt<UByteVar>(56L).value = value
        }
    var ntmFlags: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var ntmSizeEM: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var ntmCellHeight: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var ntmAvgWidth: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
}

typealias OBJ_TYPE = Int

const val OBJ_PEN: Int = 1

const val OBJ_BRUSH: Int = 2

const val OBJ_DC: Int = 3

const val OBJ_METADC: Int = 4

const val OBJ_PAL: Int = 5

const val OBJ_FONT: Int = 6

const val OBJ_BITMAP: Int = 7

const val OBJ_REGION: Int = 8

const val OBJ_METAFILE: Int = 9

const val OBJ_MEMDC: Int = 10

const val OBJ_EXTPEN: Int = 11

const val OBJ_ENHMETADC: Int = 12

const val OBJ_ENHMETAFILE: Int = 13

const val OBJ_COLORSPACE: Int = 14

class OUTLINETEXTMETRICA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(232, 8)

    var otmSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val otmTextMetrics: TEXTMETRICA get() = memberAt(4L)
    var otmFiller: UByte
        get() = memberAt<UByteVar>(60L).value
        set(value) {
            memberAt<UByteVar>(60L).value = value
        }
    val otmPanoseNumber: PANOSE get() = memberAt(61L)
    var otmfsSelection: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var otmfsType: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var otmsCharSlopeRise: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
    var otmsCharSlopeRun: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
    var otmItalicAngle: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var otmEMSquare: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var otmAscent: Int
        get() = memberAt<IntVar>(96L).value
        set(value) {
            memberAt<IntVar>(96L).value = value
        }
    var otmDescent: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
    var otmLineGap: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var otmsCapEmHeight: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var otmsXHeight: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    val otmrcFontBox: platform.windows.RECT get() = memberAt(116L)
    var otmMacAscent: Int
        get() = memberAt<IntVar>(132L).value
        set(value) {
            memberAt<IntVar>(132L).value = value
        }
    var otmMacDescent: Int
        get() = memberAt<IntVar>(136L).value
        set(value) {
            memberAt<IntVar>(136L).value = value
        }
    var otmMacLineGap: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var otmusMinimumPPEM: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    val otmptSubscriptSize: platform.windows.POINT get() = memberAt(148L)
    val otmptSubscriptOffset: platform.windows.POINT get() = memberAt(156L)
    val otmptSuperscriptSize: platform.windows.POINT get() = memberAt(164L)
    val otmptSuperscriptOffset: platform.windows.POINT get() = memberAt(172L)
    var otmsStrikeoutSize: UInt
        get() = memberAt<UIntVar>(180L).value
        set(value) {
            memberAt<UIntVar>(180L).value = value
        }
    var otmsStrikeoutPosition: Int
        get() = memberAt<IntVar>(184L).value
        set(value) {
            memberAt<IntVar>(184L).value = value
        }
    var otmsUnderscoreSize: Int
        get() = memberAt<IntVar>(188L).value
        set(value) {
            memberAt<IntVar>(188L).value = value
        }
    var otmsUnderscorePosition: Int
        get() = memberAt<IntVar>(192L).value
        set(value) {
            memberAt<IntVar>(192L).value = value
        }
    var otmpFamilyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var otmpFaceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var otmpStyleName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(216L).value
        set(value) {
            memberAt<COpaquePointerVar>(216L).value = value
        }
    var otmpFullName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(224L).value
        set(value) {
            memberAt<COpaquePointerVar>(224L).value = value
        }
}

class OUTLINETEXTMETRICW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(232, 8)

    var otmSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val otmTextMetrics: TEXTMETRICW get() = memberAt(4L)
    var otmFiller: UByte
        get() = memberAt<UByteVar>(64L).value
        set(value) {
            memberAt<UByteVar>(64L).value = value
        }
    val otmPanoseNumber: PANOSE get() = memberAt(65L)
    var otmfsSelection: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var otmfsType: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var otmsCharSlopeRise: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
    var otmsCharSlopeRun: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var otmItalicAngle: Int
        get() = memberAt<IntVar>(92L).value
        set(value) {
            memberAt<IntVar>(92L).value = value
        }
    var otmEMSquare: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var otmAscent: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
    var otmDescent: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
    var otmLineGap: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var otmsCapEmHeight: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var otmsXHeight: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    val otmrcFontBox: platform.windows.RECT get() = memberAt(120L)
    var otmMacAscent: Int
        get() = memberAt<IntVar>(136L).value
        set(value) {
            memberAt<IntVar>(136L).value = value
        }
    var otmMacDescent: Int
        get() = memberAt<IntVar>(140L).value
        set(value) {
            memberAt<IntVar>(140L).value = value
        }
    var otmMacLineGap: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var otmusMinimumPPEM: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    val otmptSubscriptSize: platform.windows.POINT get() = memberAt(152L)
    val otmptSubscriptOffset: platform.windows.POINT get() = memberAt(160L)
    val otmptSuperscriptSize: platform.windows.POINT get() = memberAt(168L)
    val otmptSuperscriptOffset: platform.windows.POINT get() = memberAt(176L)
    var otmsStrikeoutSize: UInt
        get() = memberAt<UIntVar>(184L).value
        set(value) {
            memberAt<UIntVar>(184L).value = value
        }
    var otmsStrikeoutPosition: Int
        get() = memberAt<IntVar>(188L).value
        set(value) {
            memberAt<IntVar>(188L).value = value
        }
    var otmsUnderscoreSize: Int
        get() = memberAt<IntVar>(192L).value
        set(value) {
            memberAt<IntVar>(192L).value = value
        }
    var otmsUnderscorePosition: Int
        get() = memberAt<IntVar>(196L).value
        set(value) {
            memberAt<IntVar>(196L).value = value
        }
    var otmpFamilyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var otmpFaceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var otmpStyleName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(216L).value
        set(value) {
            memberAt<COpaquePointerVar>(216L).value = value
        }
    var otmpFullName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(224L).value
        set(value) {
            memberAt<COpaquePointerVar>(224L).value = value
        }
}

class PAINTSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var hdc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var fErase: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val rcPaint: platform.windows.RECT get() = memberAt(12L)
    var fRestore: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var fIncUpdate: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    val rgbReserved: CPointer<UByteVar> get() = arrayMemberAt(36L)
}

class PALETTEENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var peRed: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var peGreen: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var peBlue: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var peFlags: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class PANOSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 1)

    var bFamilyType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var bSerifStyle: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var bWeight: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var bProportion: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var bContrast: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var bStrokeVariation: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var bArmStyle: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var bLetterform: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var bMidline: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var bXHeight: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

typealias PAN_ARM_STYLE = UByte

const val PAN_ARM_ANY: UByte = 0u

const val PAN_ARM_NO_FIT: UByte = 1u

const val PAN_STRAIGHT_ARMS_HORZ: UByte = 2u

const val PAN_STRAIGHT_ARMS_WEDGE: UByte = 3u

const val PAN_STRAIGHT_ARMS_VERT: UByte = 4u

const val PAN_STRAIGHT_ARMS_SINGLE_SERIF: UByte = 5u

const val PAN_STRAIGHT_ARMS_DOUBLE_SERIF: UByte = 6u

const val PAN_BENT_ARMS_HORZ: UByte = 7u

const val PAN_BENT_ARMS_WEDGE: UByte = 8u

const val PAN_BENT_ARMS_VERT: UByte = 9u

const val PAN_BENT_ARMS_SINGLE_SERIF: UByte = 10u

const val PAN_BENT_ARMS_DOUBLE_SERIF: UByte = 11u

typealias PAN_CONTRAST = UByte

const val PAN_CONTRAST_ANY: UByte = 0u

const val PAN_CONTRAST_NO_FIT: UByte = 1u

const val PAN_CONTRAST_INDEX: UByte = 4u

const val PAN_CONTRAST_NONE: UByte = 2u

const val PAN_CONTRAST_VERY_LOW: UByte = 3u

const val PAN_CONTRAST_LOW: UByte = 4u

const val PAN_CONTRAST_MEDIUM_LOW: UByte = 5u

const val PAN_CONTRAST_MEDIUM: UByte = 6u

const val PAN_CONTRAST_MEDIUM_HIGH: UByte = 7u

const val PAN_CONTRAST_HIGH: UByte = 8u

const val PAN_CONTRAST_VERY_HIGH: UByte = 9u

typealias PAN_FAMILY_TYPE = UByte

const val PAN_FAMILY_ANY: UByte = 0u

const val PAN_FAMILY_NO_FIT: UByte = 1u

const val PAN_FAMILY_TEXT_DISPLAY: UByte = 2u

const val PAN_FAMILY_SCRIPT: UByte = 3u

const val PAN_FAMILY_DECORATIVE: UByte = 4u

const val PAN_FAMILY_PICTORIAL: UByte = 5u

typealias PAN_LETT_FORM = UByte

const val PAN_LETT_FORM_ANY: UByte = 0u

const val PAN_LETT_FORM_NO_FIT: UByte = 1u

const val PAN_LETT_NORMAL_CONTACT: UByte = 2u

const val PAN_LETT_NORMAL_WEIGHTED: UByte = 3u

const val PAN_LETT_NORMAL_BOXED: UByte = 4u

const val PAN_LETT_NORMAL_FLATTENED: UByte = 5u

const val PAN_LETT_NORMAL_ROUNDED: UByte = 6u

const val PAN_LETT_NORMAL_OFF_CENTER: UByte = 7u

const val PAN_LETT_NORMAL_SQUARE: UByte = 8u

const val PAN_LETT_OBLIQUE_CONTACT: UByte = 9u

const val PAN_LETT_OBLIQUE_WEIGHTED: UByte = 10u

const val PAN_LETT_OBLIQUE_BOXED: UByte = 11u

const val PAN_LETT_OBLIQUE_FLATTENED: UByte = 12u

const val PAN_LETT_OBLIQUE_ROUNDED: UByte = 13u

const val PAN_LETT_OBLIQUE_OFF_CENTER: UByte = 14u

const val PAN_LETT_OBLIQUE_SQUARE: UByte = 15u

typealias PAN_MIDLINE = UByte

const val PAN_MIDLINE_ANY: UByte = 0u

const val PAN_MIDLINE_NO_FIT: UByte = 1u

const val PAN_MIDLINE_INDEX: UByte = 8u

const val PAN_MIDLINE_STANDARD_TRIMMED: UByte = 2u

const val PAN_MIDLINE_STANDARD_POINTED: UByte = 3u

const val PAN_MIDLINE_STANDARD_SERIFED: UByte = 4u

const val PAN_MIDLINE_HIGH_TRIMMED: UByte = 5u

const val PAN_MIDLINE_HIGH_POINTED: UByte = 6u

const val PAN_MIDLINE_HIGH_SERIFED: UByte = 7u

const val PAN_MIDLINE_CONSTANT_TRIMMED: UByte = 8u

const val PAN_MIDLINE_CONSTANT_POINTED: UByte = 9u

const val PAN_MIDLINE_CONSTANT_SERIFED: UByte = 10u

const val PAN_MIDLINE_LOW_TRIMMED: UByte = 11u

const val PAN_MIDLINE_LOW_POINTED: UByte = 12u

const val PAN_MIDLINE_LOW_SERIFED: UByte = 13u

typealias PAN_PROPORTION = UByte

const val PAN_PROP_ANY: UByte = 0u

const val PAN_PROP_NO_FIT: UByte = 1u

const val PAN_PROP_OLD_STYLE: UByte = 2u

const val PAN_PROP_MODERN: UByte = 3u

const val PAN_PROP_EVEN_WIDTH: UByte = 4u

const val PAN_PROP_EXPANDED: UByte = 5u

const val PAN_PROP_CONDENSED: UByte = 6u

const val PAN_PROP_VERY_EXPANDED: UByte = 7u

const val PAN_PROP_VERY_CONDENSED: UByte = 8u

const val PAN_PROP_MONOSPACED: UByte = 9u

typealias PAN_SERIF_STYLE = UByte

const val PAN_SERIF_ANY: UByte = 0u

const val PAN_SERIF_NO_FIT: UByte = 1u

const val PAN_SERIF_COVE: UByte = 2u

const val PAN_SERIF_OBTUSE_COVE: UByte = 3u

const val PAN_SERIF_SQUARE_COVE: UByte = 4u

const val PAN_SERIF_OBTUSE_SQUARE_COVE: UByte = 5u

const val PAN_SERIF_SQUARE: UByte = 6u

const val PAN_SERIF_THIN: UByte = 7u

const val PAN_SERIF_BONE: UByte = 8u

const val PAN_SERIF_EXAGGERATED: UByte = 9u

const val PAN_SERIF_TRIANGLE: UByte = 10u

const val PAN_SERIF_NORMAL_SANS: UByte = 11u

const val PAN_SERIF_OBTUSE_SANS: UByte = 12u

const val PAN_SERIF_PERP_SANS: UByte = 13u

const val PAN_SERIF_FLARED: UByte = 14u

const val PAN_SERIF_ROUNDED: UByte = 15u

typealias PAN_STROKE_VARIATION = UByte

const val PAN_STROKE_ANY: UByte = 0u

const val PAN_STROKE_NO_FIT: UByte = 1u

const val PAN_STROKE_GRADUAL_DIAG: UByte = 2u

const val PAN_STROKE_GRADUAL_TRAN: UByte = 3u

const val PAN_STROKE_GRADUAL_VERT: UByte = 4u

const val PAN_STROKE_GRADUAL_HORZ: UByte = 5u

const val PAN_STROKE_RAPID_VERT: UByte = 6u

const val PAN_STROKE_RAPID_HORZ: UByte = 7u

const val PAN_STROKE_INSTANT_VERT: UByte = 8u

typealias PAN_WEIGHT = UByte

const val PAN_WEIGHT_ANY: UByte = 0u

const val PAN_WEIGHT_NO_FIT: UByte = 1u

const val PAN_WEIGHT_INDEX: UByte = 2u

const val PAN_WEIGHT_VERY_LIGHT: UByte = 2u

const val PAN_WEIGHT_LIGHT: UByte = 3u

const val PAN_WEIGHT_THIN: UByte = 4u

const val PAN_WEIGHT_BOOK: UByte = 5u

const val PAN_WEIGHT_MEDIUM: UByte = 6u

const val PAN_WEIGHT_DEMI: UByte = 7u

const val PAN_WEIGHT_BOLD: UByte = 8u

const val PAN_WEIGHT_HEAVY: UByte = 9u

const val PAN_WEIGHT_BLACK: UByte = 10u

const val PAN_WEIGHT_NORD: UByte = 11u

typealias PAN_XHEIGHT = UByte

const val PAN_XHEIGHT_ANY: UByte = 0u

const val PAN_XHEIGHT_NO_FIT: UByte = 1u

const val PAN_XHEIGHT_INDEX: UByte = 9u

const val PAN_XHEIGHT_CONSTANT_SMALL: UByte = 2u

const val PAN_XHEIGHT_CONSTANT_STD: UByte = 3u

const val PAN_XHEIGHT_CONSTANT_LARGE: UByte = 4u

const val PAN_XHEIGHT_DUCKING_SMALL: UByte = 5u

const val PAN_XHEIGHT_DUCKING_STD: UByte = 6u

const val PAN_XHEIGHT_DUCKING_LARGE: UByte = 7u

class PELARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var paXCount: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var paYCount: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var paXExt: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var paYExt: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var paRGBs: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

typealias PEN_STYLE = Int

const val PS_GEOMETRIC: Int = 65536

const val PS_COSMETIC: Int = 0

const val PS_SOLID: Int = 0

const val PS_DASH: Int = 1

const val PS_DOT: Int = 2

const val PS_DASHDOT: Int = 3

const val PS_DASHDOTDOT: Int = 4

const val PS_NULL: Int = 5

const val PS_INSIDEFRAME: Int = 6

const val PS_USERSTYLE: Int = 7

const val PS_ALTERNATE: Int = 8

const val PS_STYLE_MASK: Int = 15

const val PS_ENDCAP_ROUND: Int = 0

const val PS_ENDCAP_SQUARE: Int = 256

const val PS_ENDCAP_FLAT: Int = 512

const val PS_ENDCAP_MASK: Int = 3840

const val PS_JOIN_ROUND: Int = 0

const val PS_JOIN_BEVEL: Int = 4096

const val PS_JOIN_MITER: Int = 8192

const val PS_JOIN_MASK: Int = 61440

const val PS_TYPE_MASK: Int = 983040

class POINTFX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    val x: FIXED get() = memberAt(0L)
    val y: FIXED get() = memberAt(4L)
}

class POLYTEXTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var x: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var y: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var n: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpstr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var uiFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val rcl: platform.windows.RECT get() = memberAt(28L)
    var pdx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class POLYTEXTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var x: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var y: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var n: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpstr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var uiFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val rcl: platform.windows.RECT get() = memberAt(28L)
    var pdx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

typealias R2_MODE = Int

const val R2_BLACK: Int = 1

const val R2_NOTMERGEPEN: Int = 2

const val R2_MASKNOTPEN: Int = 3

const val R2_NOTCOPYPEN: Int = 4

const val R2_MASKPENNOT: Int = 5

const val R2_NOT: Int = 6

const val R2_XORPEN: Int = 7

const val R2_NOTMASKPEN: Int = 8

const val R2_MASKPEN: Int = 9

const val R2_NOTXORPEN: Int = 10

const val R2_NOP: Int = 11

const val R2_MERGENOTPEN: Int = 12

const val R2_COPYPEN: Int = 13

const val R2_MERGEPENNOT: Int = 14

const val R2_MERGEPEN: Int = 15

const val R2_WHITE: Int = 16

const val R2_LAST: Int = 16

class RASTERIZER_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var nSize: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var wFlags: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
    var nLanguageID: Short
        get() = memberAt<ShortVar>(4L).value
        set(value) {
            memberAt<ShortVar>(4L).value = value
        }
}

typealias REDRAW_WINDOW_FLAGS = UInt

const val RDW_INVALIDATE: UInt = 0x1u

const val RDW_INTERNALPAINT: UInt = 0x2u

const val RDW_ERASE: UInt = 0x4u

const val RDW_VALIDATE: UInt = 0x8u

const val RDW_NOINTERNALPAINT: UInt = 0x10u

const val RDW_NOERASE: UInt = 0x20u

const val RDW_NOCHILDREN: UInt = 0x40u

const val RDW_ALLCHILDREN: UInt = 0x80u

const val RDW_UPDATENOW: UInt = 0x100u

const val RDW_ERASENOW: UInt = 0x200u

const val RDW_FRAME: UInt = 0x400u

const val RDW_NOFRAME: UInt = 0x800u

class RGBQUAD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var rgbBlue: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var rgbGreen: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var rgbRed: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var rgbReserved: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class RGBTRIPLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var rgbtBlue: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var rgbtGreen: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var rgbtRed: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

class RGNDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val rdh: RGNDATAHEADER get() = memberAt(0L)
    val Buffer: CPointer<ByteVar> get() = arrayMemberAt(32L)
}

class RGNDATAHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var nCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var nRgnSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val rcBound: platform.windows.RECT get() = memberAt(16L)
}

typealias RGN_COMBINE_MODE = Int

const val RGN_AND: Int = 1

const val RGN_OR: Int = 2

const val RGN_XOR: Int = 3

const val RGN_DIFF: Int = 4

const val RGN_COPY: Int = 5

const val RGN_MIN: Int = 1

const val RGN_MAX: Int = 5

typealias ROP_CODE = UInt

const val BLACKNESS: UInt = 0x42u

const val NOTSRCERASE: UInt = 0x1100a6u

const val NOTSRCCOPY: UInt = 0x330008u

const val SRCERASE: UInt = 0x440328u

const val DSTINVERT: UInt = 0x550009u

const val PATINVERT: UInt = 0x5a0049u

const val SRCINVERT: UInt = 0x660046u

const val SRCAND: UInt = 0x8800c6u

const val MERGEPAINT: UInt = 0xbb0226u

const val MERGECOPY: UInt = 0xc000cau

const val SRCCOPY: UInt = 0xcc0020u

const val SRCPAINT: UInt = 0xee0086u

const val PATCOPY: UInt = 0xf00021u

const val PATPAINT: UInt = 0xfb0a09u

const val WHITENESS: UInt = 0xff0062u

const val CAPTUREBLT: UInt = 0x40000000u

const val NOMIRRORBITMAP: UInt = 0x80000000u

typealias SET_BOUNDS_RECT_FLAGS = UInt

const val DCB_ACCUMULATE: UInt = 0x2u

const val DCB_DISABLE: UInt = 0x8u

const val DCB_ENABLE: UInt = 0x4u

const val DCB_RESET: UInt = 0x1u

typealias STRETCH_BLT_MODE = Int

const val BLACKONWHITE: Int = 1

const val COLORONCOLOR: Int = 3

const val HALFTONE: Int = 4

const val STRETCH_ANDSCANS: Int = 1

const val STRETCH_DELETESCANS: Int = 3

const val STRETCH_HALFTONE: Int = 4

const val STRETCH_ORSCANS: Int = 2

const val WHITEONBLACK: Int = 2

typealias SYSTEM_PALETTE_USE = UInt

const val SYSPAL_NOSTATIC: UInt = 0x2u

const val SYSPAL_NOSTATIC256: UInt = 0x3u

const val SYSPAL_STATIC: UInt = 0x1u

typealias SYS_COLOR_INDEX = Int

const val COLOR_SCROLLBAR: Int = 0

const val COLOR_BACKGROUND: Int = 1

const val COLOR_ACTIVECAPTION: Int = 2

const val COLOR_INACTIVECAPTION: Int = 3

const val COLOR_MENU: Int = 4

const val COLOR_WINDOW: Int = 5

const val COLOR_WINDOWFRAME: Int = 6

const val COLOR_MENUTEXT: Int = 7

const val COLOR_WINDOWTEXT: Int = 8

const val COLOR_CAPTIONTEXT: Int = 9

const val COLOR_ACTIVEBORDER: Int = 10

const val COLOR_INACTIVEBORDER: Int = 11

const val COLOR_APPWORKSPACE: Int = 12

const val COLOR_HIGHLIGHT: Int = 13

const val COLOR_HIGHLIGHTTEXT: Int = 14

const val COLOR_BTNFACE: Int = 15

const val COLOR_BTNSHADOW: Int = 16

const val COLOR_GRAYTEXT: Int = 17

const val COLOR_BTNTEXT: Int = 18

const val COLOR_INACTIVECAPTIONTEXT: Int = 19

const val COLOR_BTNHIGHLIGHT: Int = 20

const val COLOR_3DDKSHADOW: Int = 21

const val COLOR_3DLIGHT: Int = 22

const val COLOR_INFOTEXT: Int = 23

const val COLOR_INFOBK: Int = 24

const val COLOR_HOTLIGHT: Int = 26

const val COLOR_GRADIENTACTIVECAPTION: Int = 27

const val COLOR_GRADIENTINACTIVECAPTION: Int = 28

const val COLOR_MENUHILIGHT: Int = 29

const val COLOR_MENUBAR: Int = 30

const val COLOR_DESKTOP: Int = 1

const val COLOR_3DFACE: Int = 15

const val COLOR_3DSHADOW: Int = 16

const val COLOR_3DHIGHLIGHT: Int = 20

const val COLOR_3DHILIGHT: Int = 20

const val COLOR_BTNHILIGHT: Int = 20

class TEXTMETRICA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    var tmHeight: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var tmAscent: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var tmDescent: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var tmInternalLeading: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var tmExternalLeading: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var tmAveCharWidth: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var tmMaxCharWidth: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var tmWeight: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var tmOverhang: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var tmDigitizedAspectX: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var tmDigitizedAspectY: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var tmFirstChar: UByte
        get() = memberAt<UByteVar>(44L).value
        set(value) {
            memberAt<UByteVar>(44L).value = value
        }
    var tmLastChar: UByte
        get() = memberAt<UByteVar>(45L).value
        set(value) {
            memberAt<UByteVar>(45L).value = value
        }
    var tmDefaultChar: UByte
        get() = memberAt<UByteVar>(46L).value
        set(value) {
            memberAt<UByteVar>(46L).value = value
        }
    var tmBreakChar: UByte
        get() = memberAt<UByteVar>(47L).value
        set(value) {
            memberAt<UByteVar>(47L).value = value
        }
    var tmItalic: UByte
        get() = memberAt<UByteVar>(48L).value
        set(value) {
            memberAt<UByteVar>(48L).value = value
        }
    var tmUnderlined: UByte
        get() = memberAt<UByteVar>(49L).value
        set(value) {
            memberAt<UByteVar>(49L).value = value
        }
    var tmStruckOut: UByte
        get() = memberAt<UByteVar>(50L).value
        set(value) {
            memberAt<UByteVar>(50L).value = value
        }
    var tmPitchAndFamily: UByte
        get() = memberAt<UByteVar>(51L).value
        set(value) {
            memberAt<UByteVar>(51L).value = value
        }
    var tmCharSet: UByte
        get() = memberAt<UByteVar>(52L).value
        set(value) {
            memberAt<UByteVar>(52L).value = value
        }
}

class TEXTMETRICW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var tmHeight: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var tmAscent: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var tmDescent: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var tmInternalLeading: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var tmExternalLeading: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var tmAveCharWidth: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var tmMaxCharWidth: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var tmWeight: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var tmOverhang: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var tmDigitizedAspectX: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var tmDigitizedAspectY: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var tmFirstChar: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var tmLastChar: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    var tmDefaultChar: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var tmBreakChar: UShort
        get() = memberAt<UShortVar>(50L).value
        set(value) {
            memberAt<UShortVar>(50L).value = value
        }
    var tmItalic: UByte
        get() = memberAt<UByteVar>(52L).value
        set(value) {
            memberAt<UByteVar>(52L).value = value
        }
    var tmUnderlined: UByte
        get() = memberAt<UByteVar>(53L).value
        set(value) {
            memberAt<UByteVar>(53L).value = value
        }
    var tmStruckOut: UByte
        get() = memberAt<UByteVar>(54L).value
        set(value) {
            memberAt<UByteVar>(54L).value = value
        }
    var tmPitchAndFamily: UByte
        get() = memberAt<UByteVar>(55L).value
        set(value) {
            memberAt<UByteVar>(55L).value = value
        }
    var tmCharSet: UByte
        get() = memberAt<UByteVar>(56L).value
        set(value) {
            memberAt<UByteVar>(56L).value = value
        }
}

typealias TEXT_ALIGN_OPTIONS = UInt

const val TA_NOUPDATECP: UInt = 0x0u

const val TA_UPDATECP: UInt = 0x1u

const val TA_LEFT: UInt = 0x0u

const val TA_RIGHT: UInt = 0x2u

const val TA_CENTER: UInt = 0x6u

const val TA_TOP: UInt = 0x0u

const val TA_BOTTOM: UInt = 0x8u

const val TA_BASELINE: UInt = 0x18u

const val TA_RTLREADING: UInt = 0x100u

const val TA_MASK: UInt = 0x11fu

const val VTA_BASELINE: UInt = 0x18u

const val VTA_LEFT: UInt = 0x8u

const val VTA_RIGHT: UInt = 0x0u

const val VTA_CENTER: UInt = 0x6u

const val VTA_BOTTOM: UInt = 0x2u

const val VTA_TOP: UInt = 0x0u

typealias TMPF_FLAGS = UByte

const val TMPF_FIXED_PITCH: UByte = 1u

const val TMPF_VECTOR: UByte = 2u

const val TMPF_DEVICE: UByte = 8u

const val TMPF_TRUETYPE: UByte = 4u

class TRIVERTEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var x: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var y: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Red: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var Green: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var Blue: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var Alpha: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

class TTEMBEDINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var usStructSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var usRootStrSize: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var pusRootStr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias TTEMBED_FLAGS = UInt

const val TTEMBED_EMBEDEUDC: UInt = 0x20u

const val TTEMBED_RAW: UInt = 0x0u

const val TTEMBED_SUBSET: UInt = 0x1u

const val TTEMBED_TTCOMPRESSED: UInt = 0x4u

class TTLOADINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var usStructSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var usRefStrSize: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var pusRefStr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias TTLOAD_EMBEDDED_FONT_STATUS = UInt

const val TTLOAD_FONT_SUBSETTED: UInt = 0x1u

const val TTLOAD_FONT_IN_SYSSTARTUP: UInt = 0x2u

class TTPOLYCURVE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 2)

    var wType: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var cpfx: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val apfx: CPointer<POINTFX> get() = arrayMemberAt(4L)
}

class TTPOLYGONHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val pfxStart: POINTFX get() = memberAt(8L)
}

class TTVALIDATIONTESTSPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ulStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lTestFromSize: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var lTestToSize: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ulCharSet: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var usReserved1: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var usCharCodeCount: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var pusCharCodeSet: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class TTVALIDATIONTESTSPARAMSEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var ulStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lTestFromSize: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var lTestToSize: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ulCharSet: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var usReserved1: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var usCharCodeCount: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var pulCharCodeSet: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WCRANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var wcLow: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var cGlyphs: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class WGLSWAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hdc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var uiFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class XFORM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var eM11: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var eM12: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var eM21: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var eM22: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var eDx: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var eDy: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

