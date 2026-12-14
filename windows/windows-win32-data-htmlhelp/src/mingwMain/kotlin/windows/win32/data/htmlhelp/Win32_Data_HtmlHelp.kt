@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.data.htmlhelp

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(2)

const val HHWIN_PROP_TAB_AUTOHIDESHOW: UInt = 0x1u

const val HHWIN_PROP_ONTOP: UInt = 0x2u

const val HHWIN_PROP_NOTITLEBAR: UInt = 0x4u

const val HHWIN_PROP_NODEF_STYLES: UInt = 0x8u

const val HHWIN_PROP_NODEF_EXSTYLES: UInt = 0x10u

const val HHWIN_PROP_TRI_PANE: UInt = 0x20u

const val HHWIN_PROP_NOTB_TEXT: UInt = 0x40u

const val HHWIN_PROP_POST_QUIT: UInt = 0x80u

const val HHWIN_PROP_AUTO_SYNC: UInt = 0x100u

const val HHWIN_PROP_TRACKING: UInt = 0x200u

const val HHWIN_PROP_TAB_SEARCH: UInt = 0x400u

const val HHWIN_PROP_TAB_HISTORY: UInt = 0x800u

const val HHWIN_PROP_TAB_FAVORITES: UInt = 0x1000u

const val HHWIN_PROP_CHANGE_TITLE: UInt = 0x2000u

const val HHWIN_PROP_NAV_ONLY_WIN: UInt = 0x4000u

const val HHWIN_PROP_NO_TOOLBAR: UInt = 0x8000u

const val HHWIN_PROP_MENU: UInt = 0x10000u

const val HHWIN_PROP_TAB_ADVSEARCH: UInt = 0x20000u

const val HHWIN_PROP_USER_POS: UInt = 0x40000u

const val HHWIN_PROP_TAB_CUSTOM1: UInt = 0x80000u

const val HHWIN_PROP_TAB_CUSTOM2: UInt = 0x100000u

const val HHWIN_PROP_TAB_CUSTOM3: UInt = 0x200000u

const val HHWIN_PROP_TAB_CUSTOM4: UInt = 0x400000u

const val HHWIN_PROP_TAB_CUSTOM5: UInt = 0x800000u

const val HHWIN_PROP_TAB_CUSTOM6: UInt = 0x1000000u

const val HHWIN_PROP_TAB_CUSTOM7: UInt = 0x2000000u

const val HHWIN_PROP_TAB_CUSTOM8: UInt = 0x4000000u

const val HHWIN_PROP_TAB_CUSTOM9: UInt = 0x8000000u

const val HHWIN_TB_MARGIN: UInt = 0x10000000u

const val HHWIN_PARAM_PROPERTIES: UInt = 0x2u

const val HHWIN_PARAM_STYLES: UInt = 0x4u

const val HHWIN_PARAM_EXSTYLES: UInt = 0x8u

const val HHWIN_PARAM_RECT: UInt = 0x10u

const val HHWIN_PARAM_NAV_WIDTH: UInt = 0x20u

const val HHWIN_PARAM_SHOWSTATE: UInt = 0x40u

const val HHWIN_PARAM_INFOTYPES: UInt = 0x80u

const val HHWIN_PARAM_TB_FLAGS: UInt = 0x100u

const val HHWIN_PARAM_EXPANSION: UInt = 0x200u

const val HHWIN_PARAM_TABPOS: UInt = 0x400u

const val HHWIN_PARAM_TABORDER: UInt = 0x800u

const val HHWIN_PARAM_HISTORY_COUNT: UInt = 0x1000u

const val HHWIN_PARAM_CUR_TAB: UInt = 0x2000u

const val HHWIN_BUTTON_EXPAND: UInt = 0x2u

const val HHWIN_BUTTON_BACK: UInt = 0x4u

const val HHWIN_BUTTON_FORWARD: UInt = 0x8u

const val HHWIN_BUTTON_STOP: UInt = 0x10u

const val HHWIN_BUTTON_REFRESH: UInt = 0x20u

const val HHWIN_BUTTON_HOME: UInt = 0x40u

const val HHWIN_BUTTON_BROWSE_FWD: UInt = 0x80u

const val HHWIN_BUTTON_BROWSE_BCK: UInt = 0x100u

const val HHWIN_BUTTON_NOTES: UInt = 0x200u

const val HHWIN_BUTTON_CONTENTS: UInt = 0x400u

const val HHWIN_BUTTON_SYNC: UInt = 0x800u

const val HHWIN_BUTTON_OPTIONS: UInt = 0x1000u

const val HHWIN_BUTTON_PRINT: UInt = 0x2000u

const val HHWIN_BUTTON_INDEX: UInt = 0x4000u

const val HHWIN_BUTTON_SEARCH: UInt = 0x8000u

const val HHWIN_BUTTON_HISTORY: UInt = 0x10000u

const val HHWIN_BUTTON_FAVORITES: UInt = 0x20000u

const val HHWIN_BUTTON_JUMP1: UInt = 0x40000u

const val HHWIN_BUTTON_JUMP2: UInt = 0x80000u

const val HHWIN_BUTTON_ZOOM: UInt = 0x100000u

const val HHWIN_BUTTON_TOC_NEXT: UInt = 0x200000u

const val HHWIN_BUTTON_TOC_PREV: UInt = 0x400000u

const val IDTB_EXPAND: UInt = 0xc8u

const val IDTB_CONTRACT: UInt = 0xc9u

const val IDTB_STOP: UInt = 0xcau

const val IDTB_REFRESH: UInt = 0xcbu

const val IDTB_BACK: UInt = 0xccu

const val IDTB_HOME: UInt = 0xcdu

const val IDTB_SYNC: UInt = 0xceu

const val IDTB_PRINT: UInt = 0xcfu

const val IDTB_OPTIONS: UInt = 0xd0u

const val IDTB_FORWARD: UInt = 0xd1u

const val IDTB_NOTES: UInt = 0xd2u

const val IDTB_BROWSE_FWD: UInt = 0xd3u

const val IDTB_BROWSE_BACK: UInt = 0xd4u

const val IDTB_CONTENTS: UInt = 0xd5u

const val IDTB_INDEX: UInt = 0xd6u

const val IDTB_SEARCH: UInt = 0xd7u

const val IDTB_HISTORY: UInt = 0xd8u

const val IDTB_FAVORITES: UInt = 0xd9u

const val IDTB_JUMP1: UInt = 0xdau

const val IDTB_JUMP2: UInt = 0xdbu

const val IDTB_CUSTOMIZE: UInt = 0xddu

const val IDTB_ZOOM: UInt = 0xdeu

const val IDTB_TOC_NEXT: UInt = 0xdfu

const val IDTB_TOC_PREV: UInt = 0xe0u

const val HHN_FIRST: UInt = 0xfffffca4u

const val HHN_LAST: UInt = 0xfffffc91u

const val HHN_NAVCOMPLETE: UInt = 0xfffffca4u

const val HHN_TRACK: UInt = 0xfffffca3u

const val HHN_WINDOW_CREATE: UInt = 0xfffffca2u

val CLSID_IITPropList: CValue<GUID> get() = guidOf(0x4662daaeu, 0xd393u, 0x11d0u, 0x9a5600c04fb68bf7uL)

const val PROP_ADD: UInt = 0x0u

const val PROP_DELETE: UInt = 0x1u

const val PROP_UPDATE: UInt = 0x2u

const val TYPE_VALUE: UInt = 0x0u

const val TYPE_POINTER: UInt = 0x1u

const val TYPE_STRING: UInt = 0x2u

val CLSID_IITDatabase: CValue<GUID> get() = guidOf(0x66673452u, 0x8c23u, 0x11d0u, 0xa84e00aa006c7d01uL)

val CLSID_IITDatabaseLocal: CValue<GUID> get() = guidOf(0x4662daa9u, 0xd393u, 0x11d0u, 0x9a5600c04fb68bf7uL)

const val STDPROP_UID: UInt = 0x1u

const val STDPROP_TITLE: UInt = 0x2u

const val STDPROP_USERDATA: UInt = 0x3u

const val STDPROP_KEY: UInt = 0x4u

const val STDPROP_SORTKEY: UInt = 0x64u

const val STDPROP_DISPLAYKEY: UInt = 0x65u

const val STDPROP_SORTORDINAL: UInt = 0x66u

const val STDPROP_INDEX_TEXT: UInt = 0xc8u

const val STDPROP_INDEX_VFLD: UInt = 0xc9u

const val STDPROP_INDEX_DTYPE: UInt = 0xcau

const val STDPROP_INDEX_LENGTH: UInt = 0xcbu

const val STDPROP_INDEX_BREAK: UInt = 0xccu

const val STDPROP_INDEX_TERM: UInt = 0xd2u

const val STDPROP_INDEX_TERM_RAW_LENGTH: UInt = 0xd3u

const val STDPROP_USERPROP_BASE: UInt = 0x10000u

const val STDPROP_USERPROP_MAX: UInt = 0x7fffffffu

const val SZ_WWDEST_GLOBAL: String = "GLOBAL"

const val SZ_WWDEST_KEY: String = "KEY"

const val SZ_WWDEST_OCC: String = "OCC"

val CLSID_IITCmdInt: CValue<GUID> get() = guidOf(0x4662daa2u, 0xd393u, 0x11d0u, 0x9a5600c04fb68bf7uL)

val CLSID_IITSvMgr: CValue<GUID> get() = guidOf(0x4662daa3u, 0xd393u, 0x11d0u, 0x9a5600c04fb68bf7uL)

val CLSID_IITWordWheelUpdate: CValue<GUID> get() = guidOf(0x4662daa5u, 0xd393u, 0x11d0u, 0x9a5600c04fb68bf7uL)

val CLSID_IITGroupUpdate: CValue<GUID> get() = guidOf(0x4662daa4u, 0xd393u, 0x11d0u, 0x9a5600c04fb68bf7uL)

val CLSID_IITIndexBuild: CValue<GUID> get() = guidOf(0x8fa0d5aau, 0xdedfu, 0x11d0u, 0x9a6100c04fb68bf7uL)

val CLSID_IITWWFilterBuild: CValue<GUID> get() = guidOf(0x8fa0d5abu, 0xdedfu, 0x11d0u, 0x9a6100c04fb68bf7uL)

val CLSID_IITWordWheel: CValue<GUID> get() = guidOf(0xd73725c2u, 0x8c12u, 0x11d0u, 0xa84e00aa006c7d01uL)

val CLSID_IITWordWheelLocal: CValue<GUID> get() = guidOf(0x4662daa8u, 0xd393u, 0x11d0u, 0x9a5600c04fb68bf7uL)

const val ITWW_OPEN_NOCONNECT: UInt = 0x1u

const val ITWW_CBKEY_MAX: UInt = 0x400u

const val IITWBC_BREAK_ACCEPT_WILDCARDS: UInt = 0x1u

const val IITWBC_BREAK_AND_STEM: UInt = 0x2u

const val E_NOTEXIST: Int = -2147479552

const val E_DUPLICATE: Int = -2147479551

const val E_BADVERSION: Int = -2147479550

const val E_BADFILE: Int = -2147479549

const val E_BADFORMAT: Int = -2147479548

const val E_NOPERMISSION: Int = -2147479547

const val E_ASSERT: Int = -2147479546

const val E_INTERRUPT: Int = -2147479545

const val E_NOTSUPPORTED: Int = -2147479544

const val E_OUTOFRANGE: Int = -2147479543

const val E_GROUPIDTOOBIG: Int = -2147479542

const val E_TOOMANYTITLES: Int = -2147479541

const val E_NOMERGEDDATA: Int = -2147479540

const val E_NOTFOUND: Int = -2147479539

const val E_CANTFINDDLL: Int = -2147479538

const val E_NOHANDLE: Int = -2147479537

const val E_GETLASTERROR: Int = -2147479536

const val E_BADPARAM: Int = -2147479535

const val E_INVALIDSTATE: Int = -2147479534

const val E_NOTOPEN: Int = -2147479533

const val E_ALREADYOPEN: Int = -2147479533

const val E_UNKNOWN_TRANSPORT: Int = -2147479530

const val E_UNSUPPORTED_TRANSPORT: Int = -2147479529

const val E_BADFILTERSIZE: Int = -2147479528

const val E_TOOMANYOBJECTS: Int = -2147479527

const val E_NAMETOOLONG: Int = -2147479520

const val E_FILECREATE: Int = -2147479504

const val E_FILECLOSE: Int = -2147479503

const val E_FILEREAD: Int = -2147479502

const val E_FILESEEK: Int = -2147479501

const val E_FILEWRITE: Int = -2147479500

const val E_FILEDELETE: Int = -2147479499

const val E_FILEINVALID: Int = -2147479498

const val E_FILENOTFOUND: Int = -2147479497

const val E_DISKFULL: Int = -2147479496

const val E_TOOMANYTOPICS: Int = -2147479472

const val E_TOOMANYDUPS: Int = -2147479471

const val E_TREETOOBIG: Int = -2147479470

const val E_BADBREAKER: Int = -2147479469

const val E_BADVALUE: Int = -2147479468

const val E_ALL_WILD: Int = -2147479467

const val E_TOODEEP: Int = -2147479466

const val E_EXPECTEDTERM: Int = -2147479465

const val E_MISSLPAREN: Int = -2147479464

const val E_MISSRPAREN: Int = -2147479463

const val E_MISSQUOTE: Int = -2147479462

const val E_NULLQUERY: Int = -2147479461

const val E_STOPWORD: Int = -2147479460

const val E_BADRANGEOP: Int = -2147479459

const val E_UNMATCHEDTYPE: Int = -2147479458

const val E_WORDTOOLONG: Int = -2147479457

const val E_BADINDEXFLAGS: Int = -2147479456

const val E_WILD_IN_DTYPE: Int = -2147479455

const val E_NOSTEMMER: Int = -2147479454

const val E_MISSINGPROP: Int = -2147479424

const val E_PROPLISTNOTEMPTY: Int = -2147479423

const val E_PROPLISTEMPTY: Int = -2147479422

const val E_ALREADYINIT: Int = -2147479421

const val E_NOTINIT: Int = -2147479420

const val E_RESULTSETEMPTY: Int = -2147479419

const val E_TOOMANYCOLUMNS: Int = -2147479418

const val E_NOKEYPROP: Int = -2147479417

val CLSID_IITResultSet: CValue<GUID> get() = guidOf(0x4662daa7u, 0xd393u, 0x11d0u, 0x9a5600c04fb68bf7uL)

const val MAX_COLUMNS: UInt = 0x100u

val CLSID_ITStdBreaker: CValue<GUID> get() = guidOf(0x4662daafu, 0xd393u, 0x11d0u, 0x9a5600c04fb68bf7uL)

val CLSID_ITEngStemmer: CValue<GUID> get() = guidOf(0x8fa0d5a8u, 0xdedfu, 0x11d0u, 0x9a6100c04fb68bf7uL)

const val HHWIN_NAVTYPE_TOC: Int = 0

const val HHWIN_NAVTYPE_INDEX: Int = 1

const val HHWIN_NAVTYPE_SEARCH: Int = 2

const val HHWIN_NAVTYPE_FAVORITES: Int = 3

const val HHWIN_NAVTYPE_HISTORY: Int = 4

const val HHWIN_NAVTYPE_AUTHOR: Int = 5

const val HHWIN_NAVTYPE_CUSTOM_FIRST: Int = 11

const val IT_INCLUSIVE: Int = 0

const val IT_EXCLUSIVE: Int = 1

const val IT_HIDDEN: Int = 2

const val HHWIN_NAVTAB_TOP: Int = 0

const val HHWIN_NAVTAB_LEFT: Int = 1

const val HHWIN_NAVTAB_BOTTOM: Int = 2

const val HH_TAB_CONTENTS: Int = 0

const val HH_TAB_INDEX: Int = 1

const val HH_TAB_SEARCH: Int = 2

const val HH_TAB_FAVORITES: Int = 3

const val HH_TAB_HISTORY: Int = 4

const val HH_TAB_AUTHOR: Int = 5

const val HH_TAB_CUSTOM_FIRST: Int = 11

const val HH_TAB_CUSTOM_LAST: Int = 19

const val HHACT_TAB_CONTENTS: Int = 0

const val HHACT_TAB_INDEX: Int = 1

const val HHACT_TAB_SEARCH: Int = 2

const val HHACT_TAB_HISTORY: Int = 3

const val HHACT_TAB_FAVORITES: Int = 4

const val HHACT_EXPAND: Int = 5

const val HHACT_CONTRACT: Int = 6

const val HHACT_BACK: Int = 7

const val HHACT_FORWARD: Int = 8

const val HHACT_STOP: Int = 9

const val HHACT_REFRESH: Int = 10

const val HHACT_HOME: Int = 11

const val HHACT_SYNC: Int = 12

const val HHACT_OPTIONS: Int = 13

const val HHACT_PRINT: Int = 14

const val HHACT_HIGHLIGHT: Int = 15

const val HHACT_CUSTOMIZE: Int = 16

const val HHACT_JUMP1: Int = 17

const val HHACT_JUMP2: Int = 18

const val HHACT_ZOOM: Int = 19

const val HHACT_TOC_NEXT: Int = 20

const val HHACT_TOC_PREV: Int = 21

const val HHACT_NOTES: Int = 22

const val HHACT_LAST_ENUM: Int = 23

fun HtmlHelpA(hwndCaller: CPointer<*>?, pszFile: CPointer<*>?, uCommand: UInt, dwData: ULong): COpaquePointer? = proc(procs, 0, "hhctrl.ocx", "HtmlHelpA").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(hwndCaller), address(pszFile), uCommand.toInt(), dwData.toLong()).toCPointer<COpaque>()

fun HtmlHelpA(hwndCaller: CValuesRef<*>?, pszFile: CValuesRef<*>?, uCommand: UInt, dwData: ULong): COpaquePointer? = memScoped { HtmlHelpA(hwndCaller?.getPointer(this), pszFile?.getPointer(this), uCommand, dwData) }

fun HtmlHelpW(hwndCaller: CPointer<*>?, pszFile: CPointer<*>?, uCommand: UInt, dwData: ULong): COpaquePointer? = proc(procs, 1, "hhctrl.ocx", "HtmlHelpW").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(hwndCaller), address(pszFile), uCommand.toInt(), dwData.toLong()).toCPointer<COpaque>()

fun HtmlHelpW(hwndCaller: CValuesRef<*>?, pszFile: CValuesRef<*>?, uCommand: UInt, dwData: ULong): COpaquePointer? = memScoped { HtmlHelpW(hwndCaller?.getPointer(this), pszFile?.getPointer(this), uCommand, dwData) }

class COLUMNSTATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cPropCount: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var cPropsLoaded: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class CProperty(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var lpszwData: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var lpvData: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var dwValue: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var dwPropID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
    var fPersist: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class HHNTRACK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val hdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var pszCurUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var idAction: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var phhWinType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class HHN_NOTIFY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val hdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var pszUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class HH_AKLINK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbStruct: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var fReserved: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pszKeywords: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszMsgText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszMsgTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pszWindow: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var fIndexOnFail: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
}

class HH_ENUM_CAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbStruct: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pszCatName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszCatDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class HH_ENUM_IT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbStruct: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var iType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pszCatName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszITName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszITDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class HH_FTS_QUERY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbStruct: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var fUniCodeStrings: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pszSearchQuery: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var iProximity: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var fStemmedSearch: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var fTitleOnly: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var fExecute: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var pszWindow: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class HH_GLOBAL_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val `var`: windows.win32.system.variant.VARIANT get() = memberAt(8L)
}

typealias HH_GPROPID = Int

const val HH_GPROPID_SINGLETHREAD: Int = 1

const val HH_GPROPID_TOOLBAR_MARGIN: Int = 2

const val HH_GPROPID_UI_LANGUAGE: Int = 3

const val HH_GPROPID_CURRENT_SUBSET: Int = 4

const val HH_GPROPID_CONTENT_LANGUAGE: Int = 5

class HH_POPUP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbStruct: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var hinst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var idString: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val pt: platform.windows.POINT get() = memberAt(32L)
    var clrForeground: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var clrBackground: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val rcMargins: platform.windows.RECT get() = memberAt(48L)
    var pszFont: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class HH_SET_INFOTYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbStruct: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pszCatName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszInfoTypeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class HH_WINTYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(280, 8)

    var cbStruct: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var fUniCodeStrings: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pszType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var fsValidMembers: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var fsWinProperties: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwStyles: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwExStyles: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val rcWindowPos: platform.windows.RECT get() = memberAt(40L)
    var nShowState: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var hwndHelp: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var hwndCaller: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var paInfoTypes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var hwndToolBar: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var hwndNavigation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var hwndHTML: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var iNavWidth: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
    val rcHTML: platform.windows.RECT get() = memberAt(116L)
    var pszToc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var pszIndex: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var pszFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var pszHome: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var fsToolBarFlags: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
    var fNotExpanded: Int
        get() = memberAt<IntVar>(172L).value
        set(value) {
            memberAt<IntVar>(172L).value = value
        }
    var curNavType: Int
        get() = memberAt<IntVar>(176L).value
        set(value) {
            memberAt<IntVar>(176L).value = value
        }
    var tabpos: Int
        get() = memberAt<IntVar>(180L).value
        set(value) {
            memberAt<IntVar>(180L).value = value
        }
    var idNotify: Int
        get() = memberAt<IntVar>(184L).value
        set(value) {
            memberAt<IntVar>(184L).value = value
        }
    val tabOrder: CPointer<UByteVar> get() = arrayMemberAt(188L)
    var cHistory: Int
        get() = memberAt<IntVar>(208L).value
        set(value) {
            memberAt<IntVar>(208L).value = value
        }
    var pszJump1: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(216L).value
        set(value) {
            memberAt<COpaquePointerVar>(216L).value = value
        }
    var pszJump2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(224L).value
        set(value) {
            memberAt<COpaquePointerVar>(224L).value = value
        }
    var pszUrlJump1: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(232L).value
        set(value) {
            memberAt<COpaquePointerVar>(232L).value = value
        }
    var pszUrlJump2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(240L).value
        set(value) {
            memberAt<COpaquePointerVar>(240L).value = value
        }
    val rcMinSize: platform.windows.RECT get() = memberAt(248L)
    var cbInfoTypes: Int
        get() = memberAt<IntVar>(264L).value
        set(value) {
            memberAt<IntVar>(264L).value = value
        }
    var pszCustomTabs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(272L).value
        set(value) {
            memberAt<COpaquePointerVar>(272L).value = value
        }
}

typealias HTML_HELP_COMMAND = Int

const val HH_DISPLAY_TOPIC: Int = 0

const val HH_HELP_FINDER: Int = 0

const val HH_DISPLAY_TOC: Int = 1

const val HH_DISPLAY_INDEX: Int = 2

const val HH_DISPLAY_SEARCH: Int = 3

const val HH_SET_WIN_TYPE: Int = 4

const val HH_GET_WIN_TYPE: Int = 5

const val HH_GET_WIN_HANDLE: Int = 6

const val HH_ENUM_INFO_TYPE: Int = 7

const val HH_SET_INFO_TYPE: Int = 8

const val HH_SYNC: Int = 9

const val HH_RESERVED1: Int = 10

const val HH_RESERVED2: Int = 11

const val HH_RESERVED3: Int = 12

const val HH_KEYWORD_LOOKUP: Int = 13

const val HH_DISPLAY_TEXT_POPUP: Int = 14

const val HH_HELP_CONTEXT: Int = 15

const val HH_TP_HELP_CONTEXTMENU: Int = 16

const val HH_TP_HELP_WM_HELP: Int = 17

const val HH_CLOSE_ALL: Int = 18

const val HH_ALINK_LOOKUP: Int = 19

const val HH_GET_LAST_ERROR: Int = 20

const val HH_ENUM_CATEGORY: Int = 21

const val HH_ENUM_CATEGORY_IT: Int = 22

const val HH_RESET_IT_FILTER: Int = 23

const val HH_SET_INCLUSIVE_FILTER: Int = 24

const val HH_SET_EXCLUSIVE_FILTER: Int = 25

const val HH_INITIALIZE: Int = 28

const val HH_UNINITIALIZE: Int = 29

const val HH_SET_QUERYSERVICE: Int = 30

const val HH_PRETRANSLATEMESSAGE: Int = 253

const val HH_SET_GLOBAL_PROPERTY: Int = 252

const val HH_SAFE_DISPLAY_TOPIC: Int = 32

const val HH_MAX_TABS: Int = 19

const val HH_MAX_TABS_CUSTOM: Int = 9

const val HH_FTS_DEFAULT_PROXIMITY: Int = -1

private fun abiIITDatabase_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIITDatabase_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIITDatabase_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIITDatabase_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIITDatabase_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3)

open class IITDatabase(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Open(lpszHost: CPointer<*>?, lpszMoniker: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIITDatabase_3(ptr, lpszHost, lpszMoniker, dwFlags))
    fun Open(lpszHost: CValuesRef<*>?, lpszMoniker: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { Open(lpszHost?.getPointer(this), lpszMoniker?.getPointer(this), dwFlags) }
    fun Close(): Int = checkHresult(abiIITDatabase_4(ptr))
    fun CreateObject(rclsid: CPointer<*>?, pdwObjInstance: CPointer<*>?): Int = checkHresult(abiIITDatabase_5(ptr, rclsid, pdwObjInstance))
    fun CreateObject(rclsid: CValuesRef<*>?, pdwObjInstance: CValuesRef<*>?): Int = memScoped { CreateObject(rclsid?.getPointer(this), pdwObjInstance?.getPointer(this)) }
    fun GetObject(dwObjInstance: UInt, riid: CPointer<*>?, ppvObj: CPointer<*>?): Int = checkHresult(abiIITDatabase_6(ptr, dwObjInstance, riid, ppvObj))
    fun GetObject(dwObjInstance: UInt, riid: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { GetObject(dwObjInstance, riid?.getPointer(this), ppvObj?.getPointer(this)) }
    fun GetObjectPersistence(lpwszObject: CPointer<*>?, dwObjInstance: UInt, ppvPersistence: CPointer<*>?, fStream: Int): Int = checkHresult(abiIITDatabase_7(ptr, lpwszObject, dwObjInstance, ppvPersistence, fStream))
    fun GetObjectPersistence(lpwszObject: CValuesRef<*>?, dwObjInstance: UInt, ppvPersistence: CValuesRef<*>?, fStream: Int): Int = memScoped { GetObjectPersistence(lpwszObject?.getPointer(this), dwObjInstance, ppvPersistence?.getPointer(this), fStream) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fa0d5a2u, 0xdedfu, 0x11d0u, 0x9a6100c04fb68bf7uL)
    }
}

interface IITDatabaseImpl {
    fun Open(lpszHost: COpaquePointer?, lpszMoniker: COpaquePointer?, dwFlags: UInt): Int
    fun Close(): Int
    fun CreateObject(rclsid: COpaquePointer?, pdwObjInstance: COpaquePointer?): Int
    fun GetObject(dwObjInstance: UInt, riid: COpaquePointer?, ppvObj: COpaquePointer?): Int
    fun GetObjectPersistence(lpwszObject: COpaquePointer?, dwObjInstance: UInt, ppvPersistence: COpaquePointer?, fStream: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fa0d5a2u, 0xdedfu, 0x11d0u, 0x9a6100c04fb68bf7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8fa0d5a2u, 0xdedfu, 0x11d0u, 0x9a6100c04fb68bf7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IITDatabaseImpl).Open(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IITDatabaseImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IITDatabaseImpl).CreateObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IITDatabaseImpl).GetObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IITDatabaseImpl).GetObjectPersistence(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIITPropList_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiIITPropList_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt())

private fun abiIITPropList_11(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt())

private fun abiIITPropList_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIITPropList_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIITPropList_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIITPropList_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIITPropList_16(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIITPropList_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIITPropList_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIITPropList_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIITPropList_20(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIITPropList_21(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt())

private fun abiIITPropList_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIITPropList_23(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIITPropList_24(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIITPropList_25(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIITPropList_26(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IITPropList(ptr: COpaquePointer) : windows.win32.system.com.IPersistStreamInit(ptr) {
    fun Set(PropID: UInt, lpszwString: CPointer<*>?, dwOperation: UInt): Int = checkHresult(abiIITPropList_9(ptr, PropID, lpszwString, dwOperation))
    fun Set(PropID: UInt, lpszwString: CValuesRef<*>?, dwOperation: UInt): Int = memScoped { Set(PropID, lpszwString?.getPointer(this), dwOperation) }
    fun Set_10(PropID: UInt, lpvData: CPointer<*>?, cbData: UInt, dwOperation: UInt): Int = checkHresult(abiIITPropList_10(ptr, PropID, lpvData, cbData, dwOperation))
    fun Set_10(PropID: UInt, lpvData: CValuesRef<*>?, cbData: UInt, dwOperation: UInt): Int = memScoped { Set_10(PropID, lpvData?.getPointer(this), cbData, dwOperation) }
    fun Set_11(PropID: UInt, dwData: UInt, dwOperation: UInt): Int = checkHresult(abiIITPropList_11(ptr, PropID, dwData, dwOperation))
    fun Add(Prop: CPointer<*>?): Int = checkHresult(abiIITPropList_12(ptr, Prop))
    fun Add(Prop: CValuesRef<*>?): Int = memScoped { Add(Prop?.getPointer(this)) }
    fun Get(PropID: UInt, Property: CPointer<*>?): Int = checkHresult(abiIITPropList_13(ptr, PropID, Property))
    fun Get(PropID: UInt, Property: CValuesRef<*>?): Int = memScoped { Get(PropID, Property?.getPointer(this)) }
    fun Clear(): Int = checkHresult(abiIITPropList_14(ptr))
    fun SetPersist(fPersist: Int): Int = checkHresult(abiIITPropList_15(ptr, fPersist))
    fun SetPersist_16(PropID: UInt, fPersist: Int): Int = checkHresult(abiIITPropList_16(ptr, PropID, fPersist))
    fun GetFirst(Property: CPointer<*>?): Int = checkHresult(abiIITPropList_17(ptr, Property))
    fun GetFirst(Property: CValuesRef<*>?): Int = memScoped { GetFirst(Property?.getPointer(this)) }
    fun GetNext(Property: CPointer<*>?): Int = checkHresult(abiIITPropList_18(ptr, Property))
    fun GetNext(Property: CValuesRef<*>?): Int = memScoped { GetNext(Property?.getPointer(this)) }
    fun GetPropCount(cProp: CPointer<*>?): Int = checkHresult(abiIITPropList_19(ptr, cProp))
    fun GetPropCount(cProp: CValuesRef<*>?): Int = memScoped { GetPropCount(cProp?.getPointer(this)) }
    fun SaveHeader(lpvData: CPointer<*>?, dwHdrSize: UInt): Int = checkHresult(abiIITPropList_20(ptr, lpvData, dwHdrSize))
    fun SaveHeader(lpvData: CValuesRef<*>?, dwHdrSize: UInt): Int = memScoped { SaveHeader(lpvData?.getPointer(this), dwHdrSize) }
    fun SaveData(lpvHeader: CPointer<*>?, dwHdrSize: UInt, lpvData: CPointer<*>?, dwBufSize: UInt): Int = checkHresult(abiIITPropList_21(ptr, lpvHeader, dwHdrSize, lpvData, dwBufSize))
    fun SaveData(lpvHeader: CValuesRef<*>?, dwHdrSize: UInt, lpvData: CValuesRef<*>?, dwBufSize: UInt): Int = memScoped { SaveData(lpvHeader?.getPointer(this), dwHdrSize, lpvData?.getPointer(this), dwBufSize) }
    fun GetHeaderSize(dwHdrSize: CPointer<*>?): Int = checkHresult(abiIITPropList_22(ptr, dwHdrSize))
    fun GetHeaderSize(dwHdrSize: CValuesRef<*>?): Int = memScoped { GetHeaderSize(dwHdrSize?.getPointer(this)) }
    fun GetDataSize(lpvHeader: CPointer<*>?, dwHdrSize: UInt, dwDataSize: CPointer<*>?): Int = checkHresult(abiIITPropList_23(ptr, lpvHeader, dwHdrSize, dwDataSize))
    fun GetDataSize(lpvHeader: CValuesRef<*>?, dwHdrSize: UInt, dwDataSize: CValuesRef<*>?): Int = memScoped { GetDataSize(lpvHeader?.getPointer(this), dwHdrSize, dwDataSize?.getPointer(this)) }
    fun SaveDataToStream(lpvHeader: CPointer<*>?, dwHdrSize: UInt, pStream: CPointer<*>?): Int = checkHresult(abiIITPropList_24(ptr, lpvHeader, dwHdrSize, pStream))
    fun SaveDataToStream(lpvHeader: CValuesRef<*>?, dwHdrSize: UInt, pStream: CValuesRef<*>?): Int = memScoped { SaveDataToStream(lpvHeader?.getPointer(this), dwHdrSize, pStream?.getPointer(this)) }
    fun LoadFromMem(lpvData: CPointer<*>?, dwBufSize: UInt): Int = checkHresult(abiIITPropList_25(ptr, lpvData, dwBufSize))
    fun LoadFromMem(lpvData: CValuesRef<*>?, dwBufSize: UInt): Int = memScoped { LoadFromMem(lpvData?.getPointer(this), dwBufSize) }
    fun SaveToMem(lpvData: CPointer<*>?, dwBufSize: UInt): Int = checkHresult(abiIITPropList_26(ptr, lpvData, dwBufSize))
    fun SaveToMem(lpvData: CValuesRef<*>?, dwBufSize: UInt): Int = memScoped { SaveToMem(lpvData?.getPointer(this), dwBufSize) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f403bb1u, 0x9997u, 0x11d0u, 0xa85000aa006c7d01uL)
    }
}

interface IITPropListImpl : windows.win32.system.com.IPersistStreamInitImpl {
    fun Set(PropID: UInt, lpszwString: COpaquePointer?, dwOperation: UInt): Int
    fun Set_10(PropID: UInt, lpvData: COpaquePointer?, cbData: UInt, dwOperation: UInt): Int
    fun Set_11(PropID: UInt, dwData: UInt, dwOperation: UInt): Int
    fun Add(Prop: COpaquePointer?): Int
    fun Get(PropID: UInt, Property: COpaquePointer?): Int
    fun Clear(): Int
    fun SetPersist(fPersist: Int): Int
    fun SetPersist_16(PropID: UInt, fPersist: Int): Int
    fun GetFirst(Property: COpaquePointer?): Int
    fun GetNext(Property: COpaquePointer?): Int
    fun GetPropCount(cProp: COpaquePointer?): Int
    fun SaveHeader(lpvData: COpaquePointer?, dwHdrSize: UInt): Int
    fun SaveData(lpvHeader: COpaquePointer?, dwHdrSize: UInt, lpvData: COpaquePointer?, dwBufSize: UInt): Int
    fun GetHeaderSize(dwHdrSize: COpaquePointer?): Int
    fun GetDataSize(lpvHeader: COpaquePointer?, dwHdrSize: UInt, dwDataSize: COpaquePointer?): Int
    fun SaveDataToStream(lpvHeader: COpaquePointer?, dwHdrSize: UInt, pStream: COpaquePointer?): Int
    fun LoadFromMem(lpvData: COpaquePointer?, dwBufSize: UInt): Int
    fun SaveToMem(lpvData: COpaquePointer?, dwBufSize: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f403bb1u, 0x9997u, 0x11d0u, 0xa85000aa006c7d01uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1f403bb1u, 0x9997u, 0x11d0u, 0xa85000aa006c7d01uL), guidOf(0x7fd52380u, 0x4e07u, 0x101bu, 0xae2d08002b2ec713uL), guidOf(0x10cu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IITPropListImpl).GetClassID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IITPropListImpl).IsDirty() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IITPropListImpl).Load(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IITPropListImpl).Save(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IITPropListImpl).GetSizeMax(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IITPropListImpl).InitNew() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IITPropListImpl).Set(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt -> implemented(self) { (it as IITPropListImpl).Set_10(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IITPropListImpl).Set_11(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IITPropListImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IITPropListImpl).Get(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IITPropListImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IITPropListImpl).SetPersist(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as IITPropListImpl).SetPersist_16(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IITPropListImpl).GetFirst(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IITPropListImpl).GetNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IITPropListImpl).GetPropCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IITPropListImpl).SaveHeader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IITPropListImpl).SaveData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IITPropListImpl).GetHeaderSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IITPropListImpl).GetDataSize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IITPropListImpl).SaveDataToStream(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IITPropListImpl).LoadFromMem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IITPropListImpl).SaveToMem(a0, a1) } },
            ))
        }
    }
}

private fun abiIITResultSet_3(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIITResultSet_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIITResultSet_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIITResultSet_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2)

private fun abiIITResultSet_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiIITResultSet_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3)

private fun abiIITResultSet_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIITResultSet_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIITResultSet_11(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0, a1, address(a2), a3.toInt())

private fun abiIITResultSet_12(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIITResultSet_13(self: COpaquePointer?, a0: Int, a1: Int, a2: ULong): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toLong())

private fun abiIITResultSet_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIITResultSet_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIITResultSet_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIITResultSet_17(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIITResultSet_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIITResultSet_19(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIITResultSet_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIITResultSet_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIITResultSet_22(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIITResultSet_23(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIITResultSet_24(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIITResultSet_25(self: COpaquePointer?): Int = method(self, 25).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIITResultSet_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIITResultSet_27(self: COpaquePointer?): Int = method(self, 27).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIITResultSet_28(self: COpaquePointer?): Int = method(self, 28).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIITResultSet_29(self: COpaquePointer?): Int = method(self, 29).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIITResultSet_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIITResultSet_31(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIITResultSet_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IITResultSet(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetColumnPriority(lColumnIndex: Int, ColumnPriority: Int): Int = checkHresult(abiIITResultSet_3(ptr, lColumnIndex, ColumnPriority))
    fun SetColumnHeap(lColumnIndex: Int, lpvHeap: CPointer<*>?, pfnColHeapFree: CPointer<*>?): Int = checkHresult(abiIITResultSet_4(ptr, lColumnIndex, lpvHeap, pfnColHeapFree))
    fun SetColumnHeap(lColumnIndex: Int, lpvHeap: CValuesRef<*>?, pfnColHeapFree: CValuesRef<*>?): Int = memScoped { SetColumnHeap(lColumnIndex, lpvHeap?.getPointer(this), pfnColHeapFree?.getPointer(this)) }
    fun SetKeyProp(PropID: UInt): Int = checkHresult(abiIITResultSet_5(ptr, PropID))
    fun Add(PropID: UInt, dwDefaultData: UInt, Priority: Int): Int = checkHresult(abiIITResultSet_6(ptr, PropID, dwDefaultData, Priority))
    fun Add_7(PropID: UInt, lpszwDefault: CPointer<*>?, Priority: Int): Int = checkHresult(abiIITResultSet_7(ptr, PropID, lpszwDefault, Priority))
    fun Add_7(PropID: UInt, lpszwDefault: CValuesRef<*>?, Priority: Int): Int = memScoped { Add_7(PropID, lpszwDefault?.getPointer(this), Priority) }
    fun Add_8(PropID: UInt, lpvDefaultData: CPointer<*>?, cbData: UInt, Priority: Int): Int = checkHresult(abiIITResultSet_8(ptr, PropID, lpvDefaultData, cbData, Priority))
    fun Add_8(PropID: UInt, lpvDefaultData: CValuesRef<*>?, cbData: UInt, Priority: Int): Int = memScoped { Add_8(PropID, lpvDefaultData?.getPointer(this), cbData, Priority) }
    fun Add_9(lpvHdr: CPointer<*>?): Int = checkHresult(abiIITResultSet_9(ptr, lpvHdr))
    fun Add_9(lpvHdr: CValuesRef<*>?): Int = memScoped { Add_9(lpvHdr?.getPointer(this)) }
    fun Append(lpvHdr: CPointer<*>?, lpvData: CPointer<*>?): Int = checkHresult(abiIITResultSet_10(ptr, lpvHdr, lpvData))
    fun Append(lpvHdr: CValuesRef<*>?, lpvData: CValuesRef<*>?): Int = memScoped { Append(lpvHdr?.getPointer(this), lpvData?.getPointer(this)) }
    fun Set(lRowIndex: Int, lColumnIndex: Int, lpvData: CPointer<*>?, cbData: UInt): Int = checkHresult(abiIITResultSet_11(ptr, lRowIndex, lColumnIndex, lpvData, cbData))
    fun Set(lRowIndex: Int, lColumnIndex: Int, lpvData: CValuesRef<*>?, cbData: UInt): Int = memScoped { Set(lRowIndex, lColumnIndex, lpvData?.getPointer(this), cbData) }
    fun Set_12(lRowIndex: Int, lColumnIndex: Int, lpwStr: CPointer<*>?): Int = checkHresult(abiIITResultSet_12(ptr, lRowIndex, lColumnIndex, lpwStr))
    fun Set_12(lRowIndex: Int, lColumnIndex: Int, lpwStr: CValuesRef<*>?): Int = memScoped { Set_12(lRowIndex, lColumnIndex, lpwStr?.getPointer(this)) }
    fun Set_13(lRowIndex: Int, lColumnIndex: Int, dwData: ULong): Int = checkHresult(abiIITResultSet_13(ptr, lRowIndex, lColumnIndex, dwData))
    fun Set_14(lRowIndex: Int, lpvHdr: CPointer<*>?, lpvData: CPointer<*>?): Int = checkHresult(abiIITResultSet_14(ptr, lRowIndex, lpvHdr, lpvData))
    fun Set_14(lRowIndex: Int, lpvHdr: CValuesRef<*>?, lpvData: CValuesRef<*>?): Int = memScoped { Set_14(lRowIndex, lpvHdr?.getPointer(this), lpvData?.getPointer(this)) }
    fun Copy(pRSCopy: CPointer<*>?): Int = checkHresult(abiIITResultSet_15(ptr, pRSCopy))
    fun Copy(pRSCopy: CValuesRef<*>?): Int = memScoped { Copy(pRSCopy?.getPointer(this)) }
    fun AppendRows(pResSrc: CPointer<*>?, lRowSrcFirst: Int, cSrcRows: Int, lRowFirstDest: CPointer<*>?): Int = checkHresult(abiIITResultSet_16(ptr, pResSrc, lRowSrcFirst, cSrcRows, lRowFirstDest))
    fun AppendRows(pResSrc: CValuesRef<*>?, lRowSrcFirst: Int, cSrcRows: Int, lRowFirstDest: CValuesRef<*>?): Int = memScoped { AppendRows(pResSrc?.getPointer(this), lRowSrcFirst, cSrcRows, lRowFirstDest?.getPointer(this)) }
    fun Get(lRowIndex: Int, lColumnIndex: Int, Prop: CPointer<*>?): Int = checkHresult(abiIITResultSet_17(ptr, lRowIndex, lColumnIndex, Prop))
    fun Get(lRowIndex: Int, lColumnIndex: Int, Prop: CValuesRef<*>?): Int = memScoped { Get(lRowIndex, lColumnIndex, Prop?.getPointer(this)) }
    fun GetKeyProp(KeyPropID: CPointer<*>?): Int = checkHresult(abiIITResultSet_18(ptr, KeyPropID))
    fun GetKeyProp(KeyPropID: CValuesRef<*>?): Int = memScoped { GetKeyProp(KeyPropID?.getPointer(this)) }
    fun GetColumnPriority(lColumnIndex: Int, ColumnPriority: CPointer<*>?): Int = checkHresult(abiIITResultSet_19(ptr, lColumnIndex, ColumnPriority))
    fun GetColumnPriority(lColumnIndex: Int, ColumnPriority: CValuesRef<*>?): Int = memScoped { GetColumnPriority(lColumnIndex, ColumnPriority?.getPointer(this)) }
    fun GetRowCount(lNumberOfRows: CPointer<*>?): Int = checkHresult(abiIITResultSet_20(ptr, lNumberOfRows))
    fun GetRowCount(lNumberOfRows: CValuesRef<*>?): Int = memScoped { GetRowCount(lNumberOfRows?.getPointer(this)) }
    fun GetColumnCount(lNumberOfColumns: CPointer<*>?): Int = checkHresult(abiIITResultSet_21(ptr, lNumberOfColumns))
    fun GetColumnCount(lNumberOfColumns: CValuesRef<*>?): Int = memScoped { GetColumnCount(lNumberOfColumns?.getPointer(this)) }
    fun GetColumn(lColumnIndex: Int, PropID: CPointer<*>?, dwType: CPointer<*>?, lpvDefaultValue: CPointer<*>?, cbSize: CPointer<*>?, ColumnPriority: CPointer<*>?): Int = checkHresult(abiIITResultSet_22(ptr, lColumnIndex, PropID, dwType, lpvDefaultValue, cbSize, ColumnPriority))
    fun GetColumn(lColumnIndex: Int, PropID: CValuesRef<*>?, dwType: CValuesRef<*>?, lpvDefaultValue: CValuesRef<*>?, cbSize: CValuesRef<*>?, ColumnPriority: CValuesRef<*>?): Int = memScoped { GetColumn(lColumnIndex, PropID?.getPointer(this), dwType?.getPointer(this), lpvDefaultValue?.getPointer(this), cbSize?.getPointer(this), ColumnPriority?.getPointer(this)) }
    fun GetColumn_23(lColumnIndex: Int, PropID: CPointer<*>?): Int = checkHresult(abiIITResultSet_23(ptr, lColumnIndex, PropID))
    fun GetColumn_23(lColumnIndex: Int, PropID: CValuesRef<*>?): Int = memScoped { GetColumn_23(lColumnIndex, PropID?.getPointer(this)) }
    fun GetColumnFromPropID(PropID: UInt, lColumnIndex: CPointer<*>?): Int = checkHresult(abiIITResultSet_24(ptr, PropID, lColumnIndex))
    fun GetColumnFromPropID(PropID: UInt, lColumnIndex: CValuesRef<*>?): Int = memScoped { GetColumnFromPropID(PropID, lColumnIndex?.getPointer(this)) }
    fun Clear(): Int = checkHresult(abiIITResultSet_25(ptr))
    fun ClearRows(): Int = checkHresult(abiIITResultSet_26(ptr))
    fun Free(): Int = checkHresult(abiIITResultSet_27(ptr))
    fun IsCompleted(): Int = checkHresult(abiIITResultSet_28(ptr))
    fun Cancel(): Int = checkHresult(abiIITResultSet_29(ptr))
    fun Pause(fPause: Int): Int = checkHresult(abiIITResultSet_30(ptr, fPause))
    fun GetRowStatus(lRowFirst: Int, cRows: Int, lpRowStatus: CPointer<*>?): Int = checkHresult(abiIITResultSet_31(ptr, lRowFirst, cRows, lpRowStatus))
    fun GetRowStatus(lRowFirst: Int, cRows: Int, lpRowStatus: CValuesRef<*>?): Int = memScoped { GetRowStatus(lRowFirst, cRows, lpRowStatus?.getPointer(this)) }
    fun GetColumnStatus(lpColStatus: CPointer<*>?): Int = checkHresult(abiIITResultSet_32(ptr, lpColStatus))
    fun GetColumnStatus(lpColStatus: CValuesRef<*>?): Int = memScoped { GetColumnStatus(lpColStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bb91d41u, 0x998bu, 0x11d0u, 0xa85000aa006c7d01uL)
    }
}

interface IITResultSetImpl {
    fun SetColumnPriority(lColumnIndex: Int, ColumnPriority: Int): Int
    fun SetColumnHeap(lColumnIndex: Int, lpvHeap: COpaquePointer?, pfnColHeapFree: COpaquePointer?): Int
    fun SetKeyProp(PropID: UInt): Int
    fun Add(PropID: UInt, dwDefaultData: UInt, Priority: Int): Int
    fun Add_7(PropID: UInt, lpszwDefault: COpaquePointer?, Priority: Int): Int
    fun Add_8(PropID: UInt, lpvDefaultData: COpaquePointer?, cbData: UInt, Priority: Int): Int
    fun Add_9(lpvHdr: COpaquePointer?): Int
    fun Append(lpvHdr: COpaquePointer?, lpvData: COpaquePointer?): Int
    fun Set(lRowIndex: Int, lColumnIndex: Int, lpvData: COpaquePointer?, cbData: UInt): Int
    fun Set_12(lRowIndex: Int, lColumnIndex: Int, lpwStr: COpaquePointer?): Int
    fun Set_13(lRowIndex: Int, lColumnIndex: Int, dwData: ULong): Int
    fun Set_14(lRowIndex: Int, lpvHdr: COpaquePointer?, lpvData: COpaquePointer?): Int
    fun Copy(pRSCopy: COpaquePointer?): Int
    fun AppendRows(pResSrc: COpaquePointer?, lRowSrcFirst: Int, cSrcRows: Int, lRowFirstDest: COpaquePointer?): Int
    fun Get(lRowIndex: Int, lColumnIndex: Int, Prop: COpaquePointer?): Int
    fun GetKeyProp(KeyPropID: COpaquePointer?): Int
    fun GetColumnPriority(lColumnIndex: Int, ColumnPriority: COpaquePointer?): Int
    fun GetRowCount(lNumberOfRows: COpaquePointer?): Int
    fun GetColumnCount(lNumberOfColumns: COpaquePointer?): Int
    fun GetColumn(lColumnIndex: Int, PropID: COpaquePointer?, dwType: COpaquePointer?, lpvDefaultValue: COpaquePointer?, cbSize: COpaquePointer?, ColumnPriority: COpaquePointer?): Int
    fun GetColumn_23(lColumnIndex: Int, PropID: COpaquePointer?): Int
    fun GetColumnFromPropID(PropID: UInt, lColumnIndex: COpaquePointer?): Int
    fun Clear(): Int
    fun ClearRows(): Int
    fun Free(): Int
    fun IsCompleted(): Int
    fun Cancel(): Int
    fun Pause(fPause: Int): Int
    fun GetRowStatus(lRowFirst: Int, cRows: Int, lpRowStatus: COpaquePointer?): Int
    fun GetColumnStatus(lpColStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bb91d41u, 0x998bu, 0x11d0u, 0xa85000aa006c7d01uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3bb91d41u, 0x998bu, 0x11d0u, 0xa85000aa006c7d01uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IITResultSetImpl).SetColumnPriority(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).SetColumnHeap(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IITResultSetImpl).SetKeyProp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int -> implemented(self) { (it as IITResultSetImpl).Add(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IITResultSetImpl).Add_7(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: Int -> implemented(self) { (it as IITResultSetImpl).Add_8(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).Add_9(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).Append(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IITResultSetImpl).Set(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).Set_12(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: ULong -> implemented(self) { (it as IITResultSetImpl).Set_13(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).Set_14(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).Copy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).AppendRows(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).Get(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).GetKeyProp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).GetColumnPriority(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).GetRowCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).GetColumnCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).GetColumn(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).GetColumn_23(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).GetColumnFromPropID(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).Clear() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).ClearRows() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).Free() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).IsCompleted() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).Cancel() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IITResultSetImpl).Pause(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).GetRowStatus(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IITResultSetImpl).GetColumnStatus(a0) } },
            ))
        }
    }
}

private fun abiIStemSink_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIStemSink_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IStemSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun PutAltWord(pwcInBuf: CPointer<*>?, cwc: UInt): Int = checkHresult(abiIStemSink_3(ptr, pwcInBuf, cwc))
    fun PutAltWord(pwcInBuf: CValuesRef<*>?, cwc: UInt): Int = memScoped { PutAltWord(pwcInBuf?.getPointer(this), cwc) }
    fun PutWord(pwcInBuf: CPointer<*>?, cwc: UInt): Int = checkHresult(abiIStemSink_4(ptr, pwcInBuf, cwc))
    fun PutWord(pwcInBuf: CValuesRef<*>?, cwc: UInt): Int = memScoped { PutWord(pwcInBuf?.getPointer(this), cwc) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe77c330u, 0x7f42u, 0x11ceu, 0xbe5700aa0051fe20uL)
    }
}

interface IStemSinkImpl {
    fun PutAltWord(pwcInBuf: COpaquePointer?, cwc: UInt): Int
    fun PutWord(pwcInBuf: COpaquePointer?, cwc: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfe77c330u, 0x7f42u, 0x11ceu, 0xbe5700aa0051fe20uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfe77c330u, 0x7f42u, 0x11ceu, 0xbe5700aa0051fe20uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IStemSinkImpl).PutAltWord(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IStemSinkImpl).PutWord(a0, a1) } },
            ))
        }
    }
}

private fun abiIStemmerConfig_3(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIStemmerConfig_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStemmerConfig_5(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIStemmerConfig_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStemmerConfig_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IStemmerConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetLocaleInfo(dwCodePageID: UInt, lcid: UInt): Int = checkHresult(abiIStemmerConfig_3(ptr, dwCodePageID, lcid))
    fun GetLocaleInfo(pdwCodePageID: CPointer<*>?, plcid: CPointer<*>?): Int = checkHresult(abiIStemmerConfig_4(ptr, pdwCodePageID, plcid))
    fun GetLocaleInfo(pdwCodePageID: CValuesRef<*>?, plcid: CValuesRef<*>?): Int = memScoped { GetLocaleInfo(pdwCodePageID?.getPointer(this), plcid?.getPointer(this)) }
    fun SetControlInfo(grfStemFlags: UInt, dwReserved: UInt): Int = checkHresult(abiIStemmerConfig_5(ptr, grfStemFlags, dwReserved))
    fun GetControlInfo(pgrfStemFlags: CPointer<*>?, pdwReserved: CPointer<*>?): Int = checkHresult(abiIStemmerConfig_6(ptr, pgrfStemFlags, pdwReserved))
    fun GetControlInfo(pgrfStemFlags: CValuesRef<*>?, pdwReserved: CValuesRef<*>?): Int = memScoped { GetControlInfo(pgrfStemFlags?.getPointer(this), pdwReserved?.getPointer(this)) }
    fun LoadExternalStemmerData(pStream: CPointer<*>?, dwExtDataType: UInt): Int = checkHresult(abiIStemmerConfig_7(ptr, pStream, dwExtDataType))
    fun LoadExternalStemmerData(pStream: CValuesRef<*>?, dwExtDataType: UInt): Int = memScoped { LoadExternalStemmerData(pStream?.getPointer(this), dwExtDataType) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fa0d5a7u, 0xdedfu, 0x11d0u, 0x9a6100c04fb68bf7uL)
    }
}

interface IStemmerConfigImpl {
    fun SetLocaleInfo(dwCodePageID: UInt, lcid: UInt): Int
    fun GetLocaleInfo(pdwCodePageID: COpaquePointer?, plcid: COpaquePointer?): Int
    fun SetControlInfo(grfStemFlags: UInt, dwReserved: UInt): Int
    fun GetControlInfo(pgrfStemFlags: COpaquePointer?, pdwReserved: COpaquePointer?): Int
    fun LoadExternalStemmerData(pStream: COpaquePointer?, dwExtDataType: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fa0d5a7u, 0xdedfu, 0x11d0u, 0x9a6100c04fb68bf7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8fa0d5a7u, 0xdedfu, 0x11d0u, 0x9a6100c04fb68bf7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IStemmerConfigImpl).SetLocaleInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IStemmerConfigImpl).GetLocaleInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IStemmerConfigImpl).SetControlInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IStemmerConfigImpl).GetControlInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IStemmerConfigImpl).LoadExternalStemmerData(a0, a1) } },
            ))
        }
    }
}

private fun abiIWordBreakerConfig_3(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIWordBreakerConfig_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWordBreakerConfig_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWordBreakerConfig_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWordBreakerConfig_7(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIWordBreakerConfig_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWordBreakerConfig_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIWordBreakerConfig_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWordBreakerConfig_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWordBreakerConfig(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetLocaleInfo(dwCodePageID: UInt, lcid: UInt): Int = checkHresult(abiIWordBreakerConfig_3(ptr, dwCodePageID, lcid))
    fun GetLocaleInfo(pdwCodePageID: CPointer<*>?, plcid: CPointer<*>?): Int = checkHresult(abiIWordBreakerConfig_4(ptr, pdwCodePageID, plcid))
    fun GetLocaleInfo(pdwCodePageID: CValuesRef<*>?, plcid: CValuesRef<*>?): Int = memScoped { GetLocaleInfo(pdwCodePageID?.getPointer(this), plcid?.getPointer(this)) }
    fun SetBreakWordType(dwBreakWordType: UInt): Int = checkHresult(abiIWordBreakerConfig_5(ptr, dwBreakWordType))
    fun GetBreakWordType(pdwBreakWordType: CPointer<*>?): Int = checkHresult(abiIWordBreakerConfig_6(ptr, pdwBreakWordType))
    fun GetBreakWordType(pdwBreakWordType: CValuesRef<*>?): Int = memScoped { GetBreakWordType(pdwBreakWordType?.getPointer(this)) }
    fun SetControlInfo(grfBreakFlags: UInt, dwReserved: UInt): Int = checkHresult(abiIWordBreakerConfig_7(ptr, grfBreakFlags, dwReserved))
    fun GetControlInfo(pgrfBreakFlags: CPointer<*>?, pdwReserved: CPointer<*>?): Int = checkHresult(abiIWordBreakerConfig_8(ptr, pgrfBreakFlags, pdwReserved))
    fun GetControlInfo(pgrfBreakFlags: CValuesRef<*>?, pdwReserved: CValuesRef<*>?): Int = memScoped { GetControlInfo(pgrfBreakFlags?.getPointer(this), pdwReserved?.getPointer(this)) }
    fun LoadExternalBreakerData(pStream: CPointer<*>?, dwExtDataType: UInt): Int = checkHresult(abiIWordBreakerConfig_9(ptr, pStream, dwExtDataType))
    fun LoadExternalBreakerData(pStream: CValuesRef<*>?, dwExtDataType: UInt): Int = memScoped { LoadExternalBreakerData(pStream?.getPointer(this), dwExtDataType) }
    fun SetWordStemmer(rclsid: CPointer<*>?, pStemmer: CPointer<*>?): Int = checkHresult(abiIWordBreakerConfig_10(ptr, rclsid, pStemmer))
    fun SetWordStemmer(rclsid: CValuesRef<*>?, pStemmer: CValuesRef<*>?): Int = memScoped { SetWordStemmer(rclsid?.getPointer(this), pStemmer?.getPointer(this)) }
    fun GetWordStemmer(ppStemmer: CPointer<*>?): Int = checkHresult(abiIWordBreakerConfig_11(ptr, ppStemmer))
    fun GetWordStemmer(ppStemmer: CValuesRef<*>?): Int = memScoped { GetWordStemmer(ppStemmer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fa0d5a6u, 0xdedfu, 0x11d0u, 0x9a6100c04fb68bf7uL)
    }
}

interface IWordBreakerConfigImpl {
    fun SetLocaleInfo(dwCodePageID: UInt, lcid: UInt): Int
    fun GetLocaleInfo(pdwCodePageID: COpaquePointer?, plcid: COpaquePointer?): Int
    fun SetBreakWordType(dwBreakWordType: UInt): Int
    fun GetBreakWordType(pdwBreakWordType: COpaquePointer?): Int
    fun SetControlInfo(grfBreakFlags: UInt, dwReserved: UInt): Int
    fun GetControlInfo(pgrfBreakFlags: COpaquePointer?, pdwReserved: COpaquePointer?): Int
    fun LoadExternalBreakerData(pStream: COpaquePointer?, dwExtDataType: UInt): Int
    fun SetWordStemmer(rclsid: COpaquePointer?, pStemmer: COpaquePointer?): Int
    fun GetWordStemmer(ppStemmer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fa0d5a6u, 0xdedfu, 0x11d0u, 0x9a6100c04fb68bf7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8fa0d5a6u, 0xdedfu, 0x11d0u, 0x9a6100c04fb68bf7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IWordBreakerConfigImpl).SetLocaleInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWordBreakerConfigImpl).GetLocaleInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWordBreakerConfigImpl).SetBreakWordType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWordBreakerConfigImpl).GetBreakWordType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IWordBreakerConfigImpl).SetControlInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWordBreakerConfigImpl).GetControlInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IWordBreakerConfigImpl).LoadExternalBreakerData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWordBreakerConfigImpl).SetWordStemmer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWordBreakerConfigImpl).GetWordStemmer(a0) } },
            ))
        }
    }
}

typealias PRIORITY = Int

const val PRIORITY_LOW: Int = 0

const val PRIORITY_NORMAL: Int = 1

const val PRIORITY_HIGH: Int = 2

class ROWSTATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var lRowFirst: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var cRows: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var cProperties: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var cRowsTotal: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

