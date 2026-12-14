@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.input.ime

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(82)

class APPLETIDLIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var count: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pIIDList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class APPLYCANDEXPARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpwstrDisplay: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpwstrReading: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

val CATID_MSIME_IImePadApplet_VER7: CValue<GUID> get() = guidOf(0x4a0f8e31u, 0xc3eeu, 0x11d1u, 0xafef00805f0c8b6duL)

val CATID_MSIME_IImePadApplet_VER80: CValue<GUID> get() = guidOf(0x56f7a792u, 0xfef1u, 0x11d3u, 0x846300c04f7a06e5uL)

val CATID_MSIME_IImePadApplet_VER81: CValue<GUID> get() = guidOf(0x656520b0u, 0xbb88u, 0x11d4u, 0x84c000c04f7a06e5uL)

val CATID_MSIME_IImePadApplet900: CValue<GUID> get() = guidOf(0xfaae51bfu, 0x5e5bu, 0x4a1du, 0x8de117c1d9e1728duL)

val CATID_MSIME_IImePadApplet1000: CValue<GUID> get() = guidOf(0xe081e1d6u, 0x2389u, 0x43cbu, 0xb66f609f823d9f9cuL)

val CATID_MSIME_IImePadApplet1200: CValue<GUID> get() = guidOf(0xa47fb5fcu, 0x7d15u, 0x4223u, 0xa789b781bf9ae667uL)

val CATID_MSIME_IImePadApplet: CValue<GUID> get() = guidOf(0x7566cad1u, 0x4ec9u, 0x4478u, 0x9fe98ed766619edfuL)

const val FEID_NONE: UInt = 0x0u

const val FEID_CHINESE_TRADITIONAL: UInt = 0x1u

const val FEID_CHINESE_SIMPLIFIED: UInt = 0x2u

const val FEID_CHINESE_HONGKONG: UInt = 0x3u

const val FEID_CHINESE_SINGAPORE: UInt = 0x4u

const val FEID_JAPANESE: UInt = 0x5u

const val FEID_KOREAN: UInt = 0x6u

const val FEID_KOREAN_JOHAB: UInt = 0x7u

const val INFOMASK_NONE: UInt = 0x0u

const val INFOMASK_QUERY_CAND: UInt = 0x1u

const val INFOMASK_APPLY_CAND: UInt = 0x2u

const val INFOMASK_APPLY_CAND_EX: UInt = 0x4u

const val INFOMASK_STRING_FIX: UInt = 0x10000u

const val INFOMASK_HIDE_CAND: UInt = 0x20000u

const val INFOMASK_BLOCK_CAND: UInt = 0x40000u

const val IMEFAREASTINFO_TYPE_DEFAULT: UInt = 0x0u

const val IMEFAREASTINFO_TYPE_READING: UInt = 0x1u

const val IMEFAREASTINFO_TYPE_COMMENT: UInt = 0x2u

const val IMEFAREASTINFO_TYPE_COSTTIME: UInt = 0x3u

const val CHARINFO_APPLETID_MASK: UInt = 0xff000000u

const val CHARINFO_FEID_MASK: UInt = 0xf00000u

const val CHARINFO_CHARID_MASK: UInt = 0xffffu

const val MAX_APPLETTITLE: UInt = 0x40u

const val MAX_FONTFACE: UInt = 0x20u

const val IPACFG_NONE: Int = 0

const val IPACFG_PROPERTY: Int = 1

const val IPACFG_HELP: Int = 2

const val IPACFG_TITLE: Int = 65536

const val IPACFG_TITLEFONTFACE: Int = 131072

const val IPACFG_CATEGORY: Int = 262144

const val IPACFG_LANG: Int = 16

const val IPACID_NONE: UInt = 0x0u

const val IPACID_SOFTKEY: UInt = 0x1u

const val IPACID_HANDWRITING: UInt = 0x2u

const val IPACID_STROKESEARCH: UInt = 0x3u

const val IPACID_RADICALSEARCH: UInt = 0x4u

const val IPACID_SYMBOLSEARCH: UInt = 0x5u

const val IPACID_VOICE: UInt = 0x6u

const val IPACID_EPWING: UInt = 0x7u

const val IPACID_OCR: UInt = 0x8u

const val IPACID_CHARLIST: UInt = 0x9u

const val IPACID_USER: UInt = 0x100u

const val IMEPADREQ_FIRST: UInt = 0x1000u

const val IMEPADREQ_INSERTSTRINGCANDIDATE: UInt = 0x1002u

const val IMEPADREQ_INSERTITEMCANDIDATE: UInt = 0x1003u

const val IMEPADREQ_SENDKEYCONTROL: UInt = 0x1005u

const val IMEPADREQ_GETSELECTEDSTRING: UInt = 0x1007u

const val IMEPADREQ_SETAPPLETDATA: UInt = 0x1009u

const val IMEPADREQ_GETAPPLETDATA: UInt = 0x100au

const val IMEPADREQ_SETTITLEFONT: UInt = 0x100bu

const val IMEPADREQ_GETCOMPOSITIONSTRINGID: UInt = 0x100du

const val IMEPADREQ_INSERTSTRINGCANDIDATEINFO: UInt = 0x100eu

const val IMEPADREQ_CHANGESTRINGCANDIDATEINFO: UInt = 0x100fu

const val IMEPADREQ_INSERTSTRINGINFO: UInt = 0x1012u

const val IMEPADREQ_CHANGESTRINGINFO: UInt = 0x1013u

const val IMEPADREQ_GETCURRENTUILANGID: UInt = 0x1018u

const val IMEPADCTRL_CONVERTALL: UInt = 0x1u

const val IMEPADCTRL_DETERMINALL: UInt = 0x2u

const val IMEPADCTRL_DETERMINCHAR: UInt = 0x3u

const val IMEPADCTRL_CLEARALL: UInt = 0x4u

const val IMEPADCTRL_CARETSET: UInt = 0x5u

const val IMEPADCTRL_CARETLEFT: UInt = 0x6u

const val IMEPADCTRL_CARETRIGHT: UInt = 0x7u

const val IMEPADCTRL_CARETTOP: UInt = 0x8u

const val IMEPADCTRL_CARETBOTTOM: UInt = 0x9u

const val IMEPADCTRL_CARETBACKSPACE: UInt = 0xau

const val IMEPADCTRL_CARETDELETE: UInt = 0xbu

const val IMEPADCTRL_PHRASEDELETE: UInt = 0xcu

const val IMEPADCTRL_INSERTSPACE: UInt = 0xdu

const val IMEPADCTRL_INSERTFULLSPACE: UInt = 0xeu

const val IMEPADCTRL_INSERTHALFSPACE: UInt = 0xfu

const val IMEPADCTRL_ONIME: UInt = 0x10u

const val IMEPADCTRL_OFFIME: UInt = 0x11u

const val IMEPADCTRL_ONPRECONVERSION: UInt = 0x12u

const val IMEPADCTRL_OFFPRECONVERSION: UInt = 0x13u

const val IMEPADCTRL_PHONETICCANDIDATE: UInt = 0x14u

const val IMEKEYCTRLMASK_ALT: UInt = 0x1u

const val IMEKEYCTRLMASK_CTRL: UInt = 0x2u

const val IMEKEYCTRLMASK_SHIFT: UInt = 0x4u

const val IMEKEYCTRL_UP: UInt = 0x1u

const val IMEKEYCTRL_DOWN: UInt = 0x0u

const val IMEPN_FIRST: UInt = 0x100u

const val IMEPN_ACTIVATE: UInt = 0x101u

const val IMEPN_INACTIVATE: UInt = 0x102u

const val IMEPN_SHOW: UInt = 0x104u

const val IMEPN_HIDE: UInt = 0x105u

const val IMEPN_SIZECHANGING: UInt = 0x106u

const val IMEPN_SIZECHANGED: UInt = 0x107u

const val IMEPN_CONFIG: UInt = 0x108u

const val IMEPN_HELP: UInt = 0x109u

const val IMEPN_QUERYCAND: UInt = 0x10au

const val IMEPN_APPLYCAND: UInt = 0x10bu

const val IMEPN_APPLYCANDEX: UInt = 0x10cu

const val IMEPN_SETTINGCHANGED: UInt = 0x10du

const val IMEPN_USER: UInt = 0x164u

const val IPAWS_ENABLED: Int = 1

const val IPAWS_SIZINGNOTIFY: Int = 4

const val IPAWS_VERTICALFIXED: Int = 256

const val IPAWS_HORIZONTALFIXED: Int = 512

const val IPAWS_SIZEFIXED: Int = 768

const val IPAWS_MAXWIDTHFIXED: Int = 4096

const val IPAWS_MAXHEIGHTFIXED: Int = 8192

const val IPAWS_MAXSIZEFIXED: Int = 12288

const val IPAWS_MINWIDTHFIXED: Int = 65536

const val IPAWS_MINHEIGHTFIXED: Int = 131072

const val IPAWS_MINSIZEFIXED: Int = 196608

const val STYLE_DESCRIPTION_SIZE: UInt = 0x20u

const val IMEMENUITEM_STRING_SIZE: UInt = 0x50u

const val IMC_GETCANDIDATEPOS: UInt = 0x7u

const val IMC_SETCANDIDATEPOS: UInt = 0x8u

const val IMC_GETCOMPOSITIONFONT: UInt = 0x9u

const val IMC_SETCOMPOSITIONFONT: UInt = 0xau

const val IMC_GETCOMPOSITIONWINDOW: UInt = 0xbu

const val IMC_SETCOMPOSITIONWINDOW: UInt = 0xcu

const val IMC_GETSTATUSWINDOWPOS: UInt = 0xfu

const val IMC_SETSTATUSWINDOWPOS: UInt = 0x10u

const val IMC_CLOSESTATUSWINDOW: UInt = 0x21u

const val IMC_OPENSTATUSWINDOW: UInt = 0x22u

const val NI_FINALIZECONVERSIONRESULT: UInt = 0x14u

const val ISC_SHOWUICANDIDATEWINDOW: UInt = 0x1u

const val ISC_SHOWUICOMPOSITIONWINDOW: UInt = 0x80000000u

const val ISC_SHOWUIGUIDELINE: UInt = 0x40000000u

const val ISC_SHOWUIALLCANDIDATEWINDOW: UInt = 0xfu

const val ISC_SHOWUIALL: UInt = 0xc000000fu

const val MOD_LEFT: UInt = 0x8000u

const val MOD_RIGHT: UInt = 0x4000u

const val MOD_ON_KEYUP: UInt = 0x800u

const val MOD_IGNORE_ALL_MODIFIER: UInt = 0x400u

const val IME_HOTKEY_DSWITCH_FIRST: UInt = 0x100u

const val IME_HOTKEY_DSWITCH_LAST: UInt = 0x11fu

const val IME_HOTKEY_PRIVATE_FIRST: UInt = 0x200u

const val IME_HOTKEY_PRIVATE_LAST: UInt = 0x21fu

const val CS_INSERTCHAR: UInt = 0x2000u

const val CS_NOMOVECARET: UInt = 0x4000u

const val IMEVER_0310: UInt = 0x3000au

const val IMEVER_0400: UInt = 0x40000u

const val IME_PROP_AT_CARET: UInt = 0x10000u

const val IME_PROP_SPECIAL_UI: UInt = 0x20000u

const val IME_PROP_CANDLIST_START_FROM_1: UInt = 0x40000u

const val IME_PROP_UNICODE: UInt = 0x80000u

const val IME_PROP_COMPLETE_ON_UNSELECT: UInt = 0x100000u

const val UI_CAP_2700: UInt = 0x1u

const val UI_CAP_ROT90: UInt = 0x2u

const val UI_CAP_ROTANY: UInt = 0x4u

const val SCS_CAP_COMPSTR: UInt = 0x1u

const val SCS_CAP_MAKEREAD: UInt = 0x2u

const val SCS_CAP_SETRECONVERTSTRING: UInt = 0x4u

const val SELECT_CAP_CONVERSION: UInt = 0x1u

const val SELECT_CAP_SENTENCE: UInt = 0x2u

const val GL_LEVEL_NOGUIDELINE: UInt = 0x0u

const val GL_LEVEL_FATAL: UInt = 0x1u

const val GL_LEVEL_ERROR: UInt = 0x2u

const val GL_LEVEL_WARNING: UInt = 0x3u

const val GL_LEVEL_INFORMATION: UInt = 0x4u

const val GL_ID_UNKNOWN: UInt = 0x0u

const val GL_ID_NOMODULE: UInt = 0x1u

const val GL_ID_NODICTIONARY: UInt = 0x10u

const val GL_ID_CANNOTSAVE: UInt = 0x11u

const val GL_ID_NOCONVERT: UInt = 0x20u

const val GL_ID_TYPINGERROR: UInt = 0x21u

const val GL_ID_TOOMANYSTROKE: UInt = 0x22u

const val GL_ID_READINGCONFLICT: UInt = 0x23u

const val GL_ID_INPUTREADING: UInt = 0x24u

const val GL_ID_INPUTRADICAL: UInt = 0x25u

const val GL_ID_INPUTCODE: UInt = 0x26u

const val GL_ID_INPUTSYMBOL: UInt = 0x27u

const val GL_ID_CHOOSECANDIDATE: UInt = 0x28u

const val GL_ID_REVERSECONVERSION: UInt = 0x29u

const val GL_ID_PRIVATE_FIRST: UInt = 0x8000u

const val GL_ID_PRIVATE_LAST: UInt = 0xffffu

const val ATTR_INPUT: UInt = 0x0u

const val ATTR_TARGET_CONVERTED: UInt = 0x1u

const val ATTR_CONVERTED: UInt = 0x2u

const val ATTR_TARGET_NOTCONVERTED: UInt = 0x3u

const val ATTR_INPUT_ERROR: UInt = 0x4u

const val ATTR_FIXEDCONVERTED: UInt = 0x5u

const val CFS_DEFAULT: UInt = 0x0u

const val CFS_RECT: UInt = 0x1u

const val CFS_POINT: UInt = 0x2u

const val CFS_FORCE_POSITION: UInt = 0x20u

const val CFS_CANDIDATEPOS: UInt = 0x40u

const val CFS_EXCLUDE: UInt = 0x80u

const val IME_CAND_UNKNOWN: UInt = 0x0u

const val IME_CAND_READ: UInt = 0x1u

const val IME_CAND_CODE: UInt = 0x2u

const val IME_CAND_MEANING: UInt = 0x3u

const val IME_CAND_RADICAL: UInt = 0x4u

const val IME_CAND_STROKE: UInt = 0x5u

const val IMN_CLOSESTATUSWINDOW: UInt = 0x1u

const val IMN_OPENSTATUSWINDOW: UInt = 0x2u

const val IMN_CHANGECANDIDATE: UInt = 0x3u

const val IMN_CLOSECANDIDATE: UInt = 0x4u

const val IMN_OPENCANDIDATE: UInt = 0x5u

const val IMN_SETCONVERSIONMODE: UInt = 0x6u

const val IMN_SETSENTENCEMODE: UInt = 0x7u

const val IMN_SETOPENSTATUS: UInt = 0x8u

const val IMN_SETCANDIDATEPOS: UInt = 0x9u

const val IMN_SETCOMPOSITIONFONT: UInt = 0xau

const val IMN_SETCOMPOSITIONWINDOW: UInt = 0xbu

const val IMN_SETSTATUSWINDOWPOS: UInt = 0xcu

const val IMN_GUIDELINE: UInt = 0xdu

const val IMN_PRIVATE: UInt = 0xeu

const val IMR_COMPOSITIONWINDOW: UInt = 0x1u

const val IMR_CANDIDATEWINDOW: UInt = 0x2u

const val IMR_COMPOSITIONFONT: UInt = 0x3u

const val IMR_RECONVERTSTRING: UInt = 0x4u

const val IMR_CONFIRMRECONVERTSTRING: UInt = 0x5u

const val IMR_QUERYCHARPOSITION: UInt = 0x6u

const val IMR_DOCUMENTFEED: UInt = 0x7u

const val IMM_ERROR_NODATA: Int = -1

const val IMM_ERROR_GENERAL: Int = -2

const val IME_CONFIG_GENERAL: UInt = 0x1u

const val IME_CONFIG_REGISTERWORD: UInt = 0x2u

const val IME_CONFIG_SELECTDICTIONARY: UInt = 0x3u

const val IME_REGWORD_STYLE_EUDC: UInt = 0x1u

const val IME_REGWORD_STYLE_USER_FIRST: UInt = 0x80000000u

const val IME_REGWORD_STYLE_USER_LAST: UInt = 0xffffffffu

const val IACE_CHILDREN: UInt = 0x1u

const val IACE_DEFAULT: UInt = 0x10u

const val IACE_IGNORENOCONTEXT: UInt = 0x20u

const val IGIMIF_RIGHTMENU: UInt = 0x1u

const val IGIMII_CMODE: UInt = 0x1u

const val IGIMII_SMODE: UInt = 0x2u

const val IGIMII_CONFIGURE: UInt = 0x4u

const val IGIMII_TOOLS: UInt = 0x8u

const val IGIMII_HELP: UInt = 0x10u

const val IGIMII_OTHER: UInt = 0x20u

const val IGIMII_INPUTTOOLS: UInt = 0x40u

const val IMFT_RADIOCHECK: UInt = 0x1u

const val IMFT_SEPARATOR: UInt = 0x2u

const val IMFT_SUBMENU: UInt = 0x4u

const val SOFTKEYBOARD_TYPE_T1: UInt = 0x1u

const val SOFTKEYBOARD_TYPE_C1: UInt = 0x2u

const val IMMGWL_IMC: UInt = 0x0u

const val IMMGWLP_IMC: UInt = 0x0u

const val IMC_SETCONVERSIONMODE: UInt = 0x2u

const val IMC_SETSENTENCEMODE: UInt = 0x4u

const val IMC_SETOPENSTATUS: UInt = 0x6u

const val IMC_GETSOFTKBDFONT: UInt = 0x11u

const val IMC_SETSOFTKBDFONT: UInt = 0x12u

const val IMC_GETSOFTKBDPOS: UInt = 0x13u

const val IMC_SETSOFTKBDPOS: UInt = 0x14u

const val IMC_GETSOFTKBDSUBTYPE: UInt = 0x15u

const val IMC_SETSOFTKBDSUBTYPE: UInt = 0x16u

const val IMC_SETSOFTKBDDATA: UInt = 0x18u

const val NI_CONTEXTUPDATED: UInt = 0x3u

const val IME_SYSINFO_WINLOGON: UInt = 0x1u

const val INIT_STATUSWNDPOS: UInt = 0x1u

const val INIT_CONVERSION: UInt = 0x2u

const val INIT_SENTENCE: UInt = 0x4u

const val INIT_LOGFONT: UInt = 0x8u

const val INIT_COMPFORM: UInt = 0x10u

const val INIT_SOFTKBDPOS: UInt = 0x20u

const val IME_PROP_END_UNLOAD: UInt = 0x1u

const val IME_PROP_KBD_CHAR_FIRST: UInt = 0x2u

const val IME_PROP_IGNORE_UPKEYS: UInt = 0x4u

const val IME_PROP_NEED_ALTKEY: UInt = 0x8u

const val IME_PROP_NO_KEYS_ON_CLOSE: UInt = 0x10u

const val IME_PROP_ACCEPT_WIDE_VKEY: UInt = 0x20u

const val UI_CAP_SOFTKBD: UInt = 0x10000u

const val IMN_SOFTKBDDESTROYED: UInt = 0x11u

const val IME_UI_CLASS_NAME_SIZE: UInt = 0x10u

const val IME_ESC_STRING_BUFFER_SIZE: UInt = 0x50u

const val szImeJapan: String = "MSIME.Japan"

const val szImeKorea: String = "MSIME.Korea"

const val szImeChina: String = "MSIME.China"

const val szImeTaiwan: String = "MSIME.Taiwan"

val CLSID_VERSION_DEPENDENT_MSIME_JAPANESE: CValue<GUID> get() = guidOf(0x6a91029eu, 0xaa49u, 0x471bu, 0xaee77d332785660duL)

const val IFEC_S_ALREADY_DEFAULT: Int = 291840

const val FELANG_REQ_CONV: UInt = 0x10000u

const val FELANG_REQ_RECONV: UInt = 0x20000u

const val FELANG_REQ_REV: UInt = 0x30000u

const val FELANG_CMODE_MONORUBY: UInt = 0x2u

const val FELANG_CMODE_NOPRUNING: UInt = 0x4u

const val FELANG_CMODE_KATAKANAOUT: UInt = 0x8u

const val FELANG_CMODE_HIRAGANAOUT: UInt = 0x0u

const val FELANG_CMODE_HALFWIDTHOUT: UInt = 0x10u

const val FELANG_CMODE_FULLWIDTHOUT: UInt = 0x20u

const val FELANG_CMODE_BOPOMOFO: UInt = 0x40u

const val FELANG_CMODE_HANGUL: UInt = 0x80u

const val FELANG_CMODE_PINYIN: UInt = 0x100u

const val FELANG_CMODE_PRECONV: UInt = 0x200u

const val FELANG_CMODE_RADICAL: UInt = 0x400u

const val FELANG_CMODE_UNKNOWNREADING: UInt = 0x800u

const val FELANG_CMODE_MERGECAND: UInt = 0x1000u

const val FELANG_CMODE_ROMAN: UInt = 0x2000u

const val FELANG_CMODE_BESTFIRST: UInt = 0x4000u

const val FELANG_CMODE_USENOREVWORDS: UInt = 0x8000u

const val FELANG_CMODE_NONE: UInt = 0x1000000u

const val FELANG_CMODE_PLAURALCLAUSE: UInt = 0x2000000u

const val FELANG_CMODE_SINGLECONVERT: UInt = 0x4000000u

const val FELANG_CMODE_AUTOMATIC: UInt = 0x8000000u

const val FELANG_CMODE_PHRASEPREDICT: UInt = 0x10000000u

const val FELANG_CMODE_CONVERSATION: UInt = 0x20000000u

const val FELANG_CMODE_NAME: UInt = 0x10000000u

const val FELANG_CMODE_NOINVISIBLECHAR: UInt = 0x40000000u

const val E_NOCAND: UInt = 0x30u

const val E_NOTENOUGH_BUFFER: UInt = 0x31u

const val E_NOTENOUGH_WDD: UInt = 0x32u

const val E_LARGEINPUT: UInt = 0x33u

const val FELANG_CLMN_WBREAK: UInt = 0x1u

const val FELANG_CLMN_NOWBREAK: UInt = 0x2u

const val FELANG_CLMN_PBREAK: UInt = 0x4u

const val FELANG_CLMN_NOPBREAK: UInt = 0x8u

const val FELANG_CLMN_FIXR: UInt = 0x10u

const val FELANG_CLMN_FIXD: UInt = 0x20u

const val FELANG_INVALD_PO: UInt = 0xffffu

const val IFED_POS_NONE: UInt = 0x0u

const val IFED_POS_NOUN: UInt = 0x1u

const val IFED_POS_VERB: UInt = 0x2u

const val IFED_POS_ADJECTIVE: UInt = 0x4u

const val IFED_POS_ADJECTIVE_VERB: UInt = 0x8u

const val IFED_POS_ADVERB: UInt = 0x10u

const val IFED_POS_ADNOUN: UInt = 0x20u

const val IFED_POS_CONJUNCTION: UInt = 0x40u

const val IFED_POS_INTERJECTION: UInt = 0x80u

const val IFED_POS_INDEPENDENT: UInt = 0xffu

const val IFED_POS_INFLECTIONALSUFFIX: UInt = 0x100u

const val IFED_POS_PREFIX: UInt = 0x200u

const val IFED_POS_SUFFIX: UInt = 0x400u

const val IFED_POS_AFFIX: UInt = 0x600u

const val IFED_POS_TANKANJI: UInt = 0x800u

const val IFED_POS_IDIOMS: UInt = 0x1000u

const val IFED_POS_SYMBOLS: UInt = 0x2000u

const val IFED_POS_PARTICLE: UInt = 0x4000u

const val IFED_POS_AUXILIARY_VERB: UInt = 0x8000u

const val IFED_POS_SUB_VERB: UInt = 0x10000u

const val IFED_POS_DEPENDENT: UInt = 0x1c000u

const val IFED_POS_ALL: UInt = 0x1ffffu

const val IFED_SELECT_NONE: UInt = 0x0u

const val IFED_SELECT_READING: UInt = 0x1u

const val IFED_SELECT_DISPLAY: UInt = 0x2u

const val IFED_SELECT_POS: UInt = 0x4u

const val IFED_SELECT_COMMENT: UInt = 0x8u

const val IFED_SELECT_ALL: UInt = 0xfu

const val IFED_REG_NONE: UInt = 0x0u

const val IFED_REG_USER: UInt = 0x1u

const val IFED_REG_AUTO: UInt = 0x2u

const val IFED_REG_GRAMMAR: UInt = 0x4u

const val IFED_REG_ALL: UInt = 0x7u

const val IFED_TYPE_NONE: UInt = 0x0u

const val IFED_TYPE_GENERAL: UInt = 0x1u

const val IFED_TYPE_NAMEPLACE: UInt = 0x2u

const val IFED_TYPE_SPEECH: UInt = 0x4u

const val IFED_TYPE_REVERSE: UInt = 0x8u

const val IFED_TYPE_ENGLISH: UInt = 0x10u

const val IFED_TYPE_ALL: UInt = 0x1fu

const val IFED_S_MORE_ENTRIES: Int = 291328

const val IFED_S_EMPTY_DICTIONARY: Int = 291329

const val IFED_S_WORD_EXISTS: Int = 291330

const val IFED_S_COMMENT_CHANGED: Int = 291331

const val IFED_E_NOT_FOUND: Int = -2147192064

const val IFED_E_INVALID_FORMAT: Int = -2147192063

const val IFED_E_OPEN_FAILED: Int = -2147192062

const val IFED_E_WRITE_FAILED: Int = -2147192061

const val IFED_E_NO_ENTRY: Int = -2147192060

const val IFED_E_REGISTER_FAILED: Int = -2147192059

const val IFED_E_NOT_USER_DIC: Int = -2147192058

const val IFED_E_NOT_SUPPORTED: Int = -2147192057

const val IFED_E_USER_COMMENT: Int = -2147192056

const val IFED_E_REGISTER_ILLEGAL_POS: Int = -2147192055

const val IFED_E_REGISTER_IMPROPER_WORD: Int = -2147192054

const val IFED_E_REGISTER_DISCONNECTED: Int = -2147192053

const val cbCommentMax: UInt = 0x100u

const val wchPrivate1: UInt = 0xe000u

const val POS_UNDEFINED: UInt = 0x0u

const val JPOS_UNDEFINED: UInt = 0x0u

const val JPOS_MEISHI_FUTSU: UInt = 0x64u

const val JPOS_MEISHI_SAHEN: UInt = 0x65u

const val JPOS_MEISHI_ZAHEN: UInt = 0x66u

const val JPOS_MEISHI_KEIYOUDOUSHI: UInt = 0x67u

const val JPOS_HUKUSIMEISHI: UInt = 0x68u

const val JPOS_MEISA_KEIDOU: UInt = 0x69u

const val JPOS_JINMEI: UInt = 0x6au

const val JPOS_JINMEI_SEI: UInt = 0x6bu

const val JPOS_JINMEI_MEI: UInt = 0x6cu

const val JPOS_CHIMEI: UInt = 0x6du

const val JPOS_CHIMEI_KUNI: UInt = 0x6eu

const val JPOS_CHIMEI_KEN: UInt = 0x6fu

const val JPOS_CHIMEI_GUN: UInt = 0x70u

const val JPOS_CHIMEI_KU: UInt = 0x71u

const val JPOS_CHIMEI_SHI: UInt = 0x72u

const val JPOS_CHIMEI_MACHI: UInt = 0x73u

const val JPOS_CHIMEI_MURA: UInt = 0x74u

const val JPOS_CHIMEI_EKI: UInt = 0x75u

const val JPOS_SONOTA: UInt = 0x76u

const val JPOS_SHAMEI: UInt = 0x77u

const val JPOS_SOSHIKI: UInt = 0x78u

const val JPOS_KENCHIKU: UInt = 0x79u

const val JPOS_BUPPIN: UInt = 0x7au

const val JPOS_DAIMEISHI: UInt = 0x7bu

const val JPOS_DAIMEISHI_NINSHOU: UInt = 0x7cu

const val JPOS_DAIMEISHI_SHIJI: UInt = 0x7du

const val JPOS_KAZU: UInt = 0x7eu

const val JPOS_KAZU_SURYOU: UInt = 0x7fu

const val JPOS_KAZU_SUSHI: UInt = 0x80u

const val JPOS_5DAN_AWA: UInt = 0xc8u

const val JPOS_5DAN_KA: UInt = 0xc9u

const val JPOS_5DAN_GA: UInt = 0xcau

const val JPOS_5DAN_SA: UInt = 0xcbu

const val JPOS_5DAN_TA: UInt = 0xccu

const val JPOS_5DAN_NA: UInt = 0xcdu

const val JPOS_5DAN_BA: UInt = 0xceu

const val JPOS_5DAN_MA: UInt = 0xcfu

const val JPOS_5DAN_RA: UInt = 0xd0u

const val JPOS_5DAN_AWAUON: UInt = 0xd1u

const val JPOS_5DAN_KASOKUON: UInt = 0xd2u

const val JPOS_5DAN_RAHEN: UInt = 0xd3u

const val JPOS_4DAN_HA: UInt = 0xd4u

const val JPOS_1DAN: UInt = 0xd5u

const val JPOS_TOKUSHU_KAHEN: UInt = 0xd6u

const val JPOS_TOKUSHU_SAHENSURU: UInt = 0xd7u

const val JPOS_TOKUSHU_SAHEN: UInt = 0xd8u

const val JPOS_TOKUSHU_ZAHEN: UInt = 0xd9u

const val JPOS_TOKUSHU_NAHEN: UInt = 0xdau

const val JPOS_KURU_KI: UInt = 0xdbu

const val JPOS_KURU_KITA: UInt = 0xdcu

const val JPOS_KURU_KITARA: UInt = 0xddu

const val JPOS_KURU_KITARI: UInt = 0xdeu

const val JPOS_KURU_KITAROU: UInt = 0xdfu

const val JPOS_KURU_KITE: UInt = 0xe0u

const val JPOS_KURU_KUREBA: UInt = 0xe1u

const val JPOS_KURU_KO: UInt = 0xe2u

const val JPOS_KURU_KOI: UInt = 0xe3u

const val JPOS_KURU_KOYOU: UInt = 0xe4u

const val JPOS_SURU_SA: UInt = 0xe5u

const val JPOS_SURU_SI: UInt = 0xe6u

const val JPOS_SURU_SITA: UInt = 0xe7u

const val JPOS_SURU_SITARA: UInt = 0xe8u

const val JPOS_SURU_SIATRI: UInt = 0xe9u

const val JPOS_SURU_SITAROU: UInt = 0xeau

const val JPOS_SURU_SITE: UInt = 0xebu

const val JPOS_SURU_SIYOU: UInt = 0xecu

const val JPOS_SURU_SUREBA: UInt = 0xedu

const val JPOS_SURU_SE: UInt = 0xeeu

const val JPOS_SURU_SEYO: UInt = 0xefu

const val JPOS_KEIYOU: UInt = 0x12cu

const val JPOS_KEIYOU_GARU: UInt = 0x12du

const val JPOS_KEIYOU_GE: UInt = 0x12eu

const val JPOS_KEIYOU_ME: UInt = 0x12fu

const val JPOS_KEIYOU_YUU: UInt = 0x130u

const val JPOS_KEIYOU_U: UInt = 0x131u

const val JPOS_KEIDOU: UInt = 0x190u

const val JPOS_KEIDOU_NO: UInt = 0x191u

const val JPOS_KEIDOU_TARU: UInt = 0x192u

const val JPOS_KEIDOU_GARU: UInt = 0x193u

const val JPOS_FUKUSHI: UInt = 0x1f4u

const val JPOS_FUKUSHI_SAHEN: UInt = 0x1f5u

const val JPOS_FUKUSHI_NI: UInt = 0x1f6u

const val JPOS_FUKUSHI_NANO: UInt = 0x1f7u

const val JPOS_FUKUSHI_DA: UInt = 0x1f8u

const val JPOS_FUKUSHI_TO: UInt = 0x1f9u

const val JPOS_FUKUSHI_TOSURU: UInt = 0x1fau

const val JPOS_RENTAISHI: UInt = 0x258u

const val JPOS_RENTAISHI_SHIJI: UInt = 0x259u

const val JPOS_SETSUZOKUSHI: UInt = 0x28au

const val JPOS_KANDOUSHI: UInt = 0x29eu

const val JPOS_SETTOU: UInt = 0x2bcu

const val JPOS_SETTOU_KAKU: UInt = 0x2bdu

const val JPOS_SETTOU_SAI: UInt = 0x2beu

const val JPOS_SETTOU_FUKU: UInt = 0x2bfu

const val JPOS_SETTOU_MI: UInt = 0x2c0u

const val JPOS_SETTOU_DAISHOU: UInt = 0x2c1u

const val JPOS_SETTOU_KOUTEI: UInt = 0x2c2u

const val JPOS_SETTOU_CHOUTAN: UInt = 0x2c3u

const val JPOS_SETTOU_SHINKYU: UInt = 0x2c4u

const val JPOS_SETTOU_JINMEI: UInt = 0x2c5u

const val JPOS_SETTOU_CHIMEI: UInt = 0x2c6u

const val JPOS_SETTOU_SONOTA: UInt = 0x2c7u

const val JPOS_SETTOU_JOSUSHI: UInt = 0x2c8u

const val JPOS_SETTOU_TEINEI_O: UInt = 0x2c9u

const val JPOS_SETTOU_TEINEI_GO: UInt = 0x2cau

const val JPOS_SETTOU_TEINEI_ON: UInt = 0x2cbu

const val JPOS_SETSUBI: UInt = 0x320u

const val JPOS_SETSUBI_TEKI: UInt = 0x321u

const val JPOS_SETSUBI_SEI: UInt = 0x322u

const val JPOS_SETSUBI_KA: UInt = 0x323u

const val JPOS_SETSUBI_CHU: UInt = 0x324u

const val JPOS_SETSUBI_FU: UInt = 0x325u

const val JPOS_SETSUBI_RYU: UInt = 0x326u

const val JPOS_SETSUBI_YOU: UInt = 0x327u

const val JPOS_SETSUBI_KATA: UInt = 0x328u

const val JPOS_SETSUBI_MEISHIRENDAKU: UInt = 0x329u

const val JPOS_SETSUBI_JINMEI: UInt = 0x32au

const val JPOS_SETSUBI_CHIMEI: UInt = 0x32bu

const val JPOS_SETSUBI_KUNI: UInt = 0x32cu

const val JPOS_SETSUBI_KEN: UInt = 0x32du

const val JPOS_SETSUBI_GUN: UInt = 0x32eu

const val JPOS_SETSUBI_KU: UInt = 0x32fu

const val JPOS_SETSUBI_SHI: UInt = 0x330u

const val JPOS_SETSUBI_MACHI: UInt = 0x331u

const val JPOS_SETSUBI_CHOU: UInt = 0x332u

const val JPOS_SETSUBI_MURA: UInt = 0x333u

const val JPOS_SETSUBI_SON: UInt = 0x334u

const val JPOS_SETSUBI_EKI: UInt = 0x335u

const val JPOS_SETSUBI_SONOTA: UInt = 0x336u

const val JPOS_SETSUBI_SHAMEI: UInt = 0x337u

const val JPOS_SETSUBI_SOSHIKI: UInt = 0x338u

const val JPOS_SETSUBI_KENCHIKU: UInt = 0x339u

const val JPOS_RENYOU_SETSUBI: UInt = 0x33au

const val JPOS_SETSUBI_JOSUSHI: UInt = 0x33bu

const val JPOS_SETSUBI_JOSUSHIPLUS: UInt = 0x33cu

const val JPOS_SETSUBI_JIKAN: UInt = 0x33du

const val JPOS_SETSUBI_JIKANPLUS: UInt = 0x33eu

const val JPOS_SETSUBI_TEINEI: UInt = 0x33fu

const val JPOS_SETSUBI_SAN: UInt = 0x340u

const val JPOS_SETSUBI_KUN: UInt = 0x341u

const val JPOS_SETSUBI_SAMA: UInt = 0x342u

const val JPOS_SETSUBI_DONO: UInt = 0x343u

const val JPOS_SETSUBI_FUKUSU: UInt = 0x344u

const val JPOS_SETSUBI_TACHI: UInt = 0x345u

const val JPOS_SETSUBI_RA: UInt = 0x346u

const val JPOS_TANKANJI: UInt = 0x384u

const val JPOS_TANKANJI_KAO: UInt = 0x385u

const val JPOS_KANYOUKU: UInt = 0x386u

const val JPOS_DOKURITSUGO: UInt = 0x387u

const val JPOS_FUTEIGO: UInt = 0x388u

const val JPOS_KIGOU: UInt = 0x389u

const val JPOS_EIJI: UInt = 0x38au

const val JPOS_KUTEN: UInt = 0x38bu

const val JPOS_TOUTEN: UInt = 0x38cu

const val JPOS_KANJI: UInt = 0x38du

const val JPOS_OPENBRACE: UInt = 0x38eu

const val JPOS_CLOSEBRACE: UInt = 0x38fu

const val JPOS_YOKUSEI: UInt = 0x390u

const val JPOS_TANSHUKU: UInt = 0x391u

const val VERSION_ID_JAPANESE: UInt = 0x1000000u

const val VERSION_ID_KOREAN: UInt = 0x2000000u

const val VERSION_ID_CHINESE_TRADITIONAL: UInt = 0x4000000u

const val VERSION_ID_CHINESE_SIMPLIFIED: UInt = 0x8000000u

const val RWM_SERVICE: String = "MSIMEService"

const val FID_MSIME_VERSION: UInt = 0x0u

const val RWM_UIREADY: String = "MSIMEUIReady"

const val RWM_MOUSE: String = "MSIMEMouseOperation"

const val VERSION_MOUSE_OPERATION: UInt = 0x1u

const val IMEMOUSERET_NOTHANDLED: Int = -1

const val IMEMOUSE_VERSION: UInt = 0xffu

const val IMEMOUSE_NONE: UInt = 0x0u

const val IMEMOUSE_LDOWN: UInt = 0x1u

const val IMEMOUSE_RDOWN: UInt = 0x2u

const val IMEMOUSE_MDOWN: UInt = 0x4u

const val IMEMOUSE_WUP: UInt = 0x10u

const val IMEMOUSE_WDOWN: UInt = 0x20u

const val RWM_RECONVERT: String = "MSIMEReconvert"

const val FID_RECONVERT_VERSION: UInt = 0x10000000u

const val VERSION_RECONVERSION: UInt = 0x1u

const val RWM_RECONVERTREQUEST: String = "MSIMEReconvertRequest"

const val VERSION_DOCUMENTFEED: UInt = 0x1u

const val RWM_DOCUMENTFEED: String = "MSIMEDocumentFeed"

const val VERSION_QUERYPOSITION: UInt = 0x1u

const val RWM_QUERYPOSITION: String = "MSIMEQueryPosition"

const val RWM_MODEBIAS: String = "MSIMEModeBias"

const val VERSION_MODEBIAS: UInt = 0x1u

const val MODEBIAS_GETVERSION: UInt = 0x0u

const val MODEBIAS_SETVALUE: UInt = 0x1u

const val MODEBIAS_GETVALUE: UInt = 0x2u

const val MODEBIASMODE_DEFAULT: UInt = 0x0u

const val MODEBIASMODE_FILENAME: UInt = 0x1u

const val MODEBIASMODE_READING: UInt = 0x2u

const val MODEBIASMODE_DIGIT: UInt = 0x4u

const val RWM_SHOWIMEPAD: String = "MSIMEShowImePad"

const val SHOWIMEPAD_DEFAULT: UInt = 0x0u

const val SHOWIMEPAD_CATEGORY: UInt = 0x1u

const val SHOWIMEPAD_GUID: UInt = 0x2u

const val RWM_KEYMAP: String = "MSIMEKeyMap"

const val RWM_CHGKEYMAP: String = "MSIMEChangeKeyMap"

const val RWM_NTFYKEYMAP: String = "MSIMENotifyKeyMap"

const val FID_MSIME_KMS_VERSION: UInt = 0x1u

const val FID_MSIME_KMS_INIT: UInt = 0x2u

const val FID_MSIME_KMS_TERM: UInt = 0x3u

const val FID_MSIME_KMS_DEL_KEYLIST: UInt = 0x4u

const val FID_MSIME_KMS_NOTIFY: UInt = 0x5u

const val FID_MSIME_KMS_GETMAP: UInt = 0x6u

const val FID_MSIME_KMS_INVOKE: UInt = 0x7u

const val FID_MSIME_KMS_SETMAP: UInt = 0x8u

const val FID_MSIME_KMS_FUNCDESC: UInt = 0x9u

const val FID_MSIME_KMS_GETMAPSEAMLESS: UInt = 0xau

const val FID_MSIME_KMS_GETMAPFAST: UInt = 0xbu

const val IMEKMS_NOCOMPOSITION: UInt = 0x0u

const val IMEKMS_COMPOSITION: UInt = 0x1u

const val IMEKMS_SELECTION: UInt = 0x2u

const val IMEKMS_IMEOFF: UInt = 0x3u

const val IMEKMS_2NDLEVEL: UInt = 0x4u

const val IMEKMS_INPTGL: UInt = 0x5u

const val IMEKMS_CANDIDATE: UInt = 0x6u

const val IMEKMS_TYPECAND: UInt = 0x7u

const val RWM_RECONVERTOPTIONS: String = "MSIMEReconvertOptions"

const val RECONVOPT_NONE: UInt = 0x0u

const val RECONVOPT_USECANCELNOTIFY: UInt = 0x1u

const val GCSEX_CANCELRECONVERT: UInt = 0x10000000u

val CLSID_ImePlugInDictDictionaryList_CHS: CValue<GUID> get() = guidOf(0x7bf0129bu, 0x5befu, 0x4de4u, 0x9b0b5edb66ac2fa6uL)

val CLSID_ImePlugInDictDictionaryList_JPN: CValue<GUID> get() = guidOf(0x4fe2776bu, 0xb0f9u, 0x4396u, 0xb5fce9d4cf1ec195uL)

fun ImmInstallIMEA(lpszIMEFileName: CPointer<*>?, lpszLayoutText: CPointer<*>?): COpaquePointer? = proc(procs, 0, "IMM32.dll", "ImmInstallIMEA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpszIMEFileName), address(lpszLayoutText)).toCPointer<COpaque>()

fun ImmInstallIMEA(lpszIMEFileName: CValuesRef<*>?, lpszLayoutText: CValuesRef<*>?): COpaquePointer? = memScoped { ImmInstallIMEA(lpszIMEFileName?.getPointer(this), lpszLayoutText?.getPointer(this)) }

fun ImmInstallIMEW(lpszIMEFileName: CPointer<*>?, lpszLayoutText: CPointer<*>?): COpaquePointer? = proc(procs, 1, "IMM32.dll", "ImmInstallIMEW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpszIMEFileName), address(lpszLayoutText)).toCPointer<COpaque>()

fun ImmInstallIMEW(lpszIMEFileName: CValuesRef<*>?, lpszLayoutText: CValuesRef<*>?): COpaquePointer? = memScoped { ImmInstallIMEW(lpszIMEFileName?.getPointer(this), lpszLayoutText?.getPointer(this)) }

fun ImmGetDefaultIMEWnd(param0: CPointer<*>?): COpaquePointer? = proc(procs, 2, "IMM32.dll", "ImmGetDefaultIMEWnd").toCPointer<CFunction<(Long) -> Long>>()!!(address(param0)).toCPointer<COpaque>()

fun ImmGetDefaultIMEWnd(param0: CValuesRef<*>?): COpaquePointer? = memScoped { ImmGetDefaultIMEWnd(param0?.getPointer(this)) }

fun ImmGetDescriptionA(param0: CPointer<*>?, lpszDescription: CPointer<*>?, uBufLen: UInt): UInt = proc(procs, 3, "IMM32.dll", "ImmGetDescriptionA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(param0), address(lpszDescription), uBufLen.toInt()).toUInt()

fun ImmGetDescriptionA(param0: CValuesRef<*>?, lpszDescription: CValuesRef<*>?, uBufLen: UInt): UInt = memScoped { ImmGetDescriptionA(param0?.getPointer(this), lpszDescription?.getPointer(this), uBufLen) }

fun ImmGetDescriptionW(param0: CPointer<*>?, lpszDescription: CPointer<*>?, uBufLen: UInt): UInt = proc(procs, 4, "IMM32.dll", "ImmGetDescriptionW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(param0), address(lpszDescription), uBufLen.toInt()).toUInt()

fun ImmGetDescriptionW(param0: CValuesRef<*>?, lpszDescription: CValuesRef<*>?, uBufLen: UInt): UInt = memScoped { ImmGetDescriptionW(param0?.getPointer(this), lpszDescription?.getPointer(this), uBufLen) }

fun ImmGetIMEFileNameA(param0: CPointer<*>?, lpszFileName: CPointer<*>?, uBufLen: UInt): UInt = proc(procs, 5, "IMM32.dll", "ImmGetIMEFileNameA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(param0), address(lpszFileName), uBufLen.toInt()).toUInt()

fun ImmGetIMEFileNameA(param0: CValuesRef<*>?, lpszFileName: CValuesRef<*>?, uBufLen: UInt): UInt = memScoped { ImmGetIMEFileNameA(param0?.getPointer(this), lpszFileName?.getPointer(this), uBufLen) }

fun ImmGetIMEFileNameW(param0: CPointer<*>?, lpszFileName: CPointer<*>?, uBufLen: UInt): UInt = proc(procs, 6, "IMM32.dll", "ImmGetIMEFileNameW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(param0), address(lpszFileName), uBufLen.toInt()).toUInt()

fun ImmGetIMEFileNameW(param0: CValuesRef<*>?, lpszFileName: CValuesRef<*>?, uBufLen: UInt): UInt = memScoped { ImmGetIMEFileNameW(param0?.getPointer(this), lpszFileName?.getPointer(this), uBufLen) }

fun ImmGetProperty(param0: CPointer<*>?, param1: UInt): UInt = proc(procs, 7, "IMM32.dll", "ImmGetProperty").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(param0), param1.toInt()).toUInt()

fun ImmGetProperty(param0: CValuesRef<*>?, param1: UInt): UInt = memScoped { ImmGetProperty(param0?.getPointer(this), param1) }

fun ImmIsIME(param0: CPointer<*>?): Int = proc(procs, 8, "IMM32.dll", "ImmIsIME").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun ImmIsIME(param0: CValuesRef<*>?): Int = memScoped { ImmIsIME(param0?.getPointer(this)) }

fun ImmSimulateHotKey(param0: CPointer<*>?, param1: UInt): Int = proc(procs, 9, "IMM32.dll", "ImmSimulateHotKey").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(param0), param1.toInt())

fun ImmSimulateHotKey(param0: CValuesRef<*>?, param1: UInt): Int = memScoped { ImmSimulateHotKey(param0?.getPointer(this), param1) }

fun ImmCreateContext(): COpaquePointer? = proc(procs, 10, "IMM32.dll", "ImmCreateContext").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun ImmDestroyContext(param0: CPointer<*>?): Int = proc(procs, 11, "IMM32.dll", "ImmDestroyContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun ImmDestroyContext(param0: CValuesRef<*>?): Int = memScoped { ImmDestroyContext(param0?.getPointer(this)) }

fun ImmGetContext(param0: CPointer<*>?): COpaquePointer? = proc(procs, 12, "IMM32.dll", "ImmGetContext").toCPointer<CFunction<(Long) -> Long>>()!!(address(param0)).toCPointer<COpaque>()

fun ImmGetContext(param0: CValuesRef<*>?): COpaquePointer? = memScoped { ImmGetContext(param0?.getPointer(this)) }

fun ImmReleaseContext(param0: CPointer<*>?, param1: CPointer<*>?): Int = proc(procs, 13, "IMM32.dll", "ImmReleaseContext").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(param1))

fun ImmReleaseContext(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Int = memScoped { ImmReleaseContext(param0?.getPointer(this), param1?.getPointer(this)) }

fun ImmAssociateContext(param0: CPointer<*>?, param1: CPointer<*>?): COpaquePointer? = proc(procs, 14, "IMM32.dll", "ImmAssociateContext").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(param0), address(param1)).toCPointer<COpaque>()

fun ImmAssociateContext(param0: CValuesRef<*>?, param1: CValuesRef<*>?): COpaquePointer? = memScoped { ImmAssociateContext(param0?.getPointer(this), param1?.getPointer(this)) }

fun ImmAssociateContextEx(param0: CPointer<*>?, param1: CPointer<*>?, param2: UInt): Int = proc(procs, 15, "IMM32.dll", "ImmAssociateContextEx").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(param0), address(param1), param2.toInt())

fun ImmAssociateContextEx(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: UInt): Int = memScoped { ImmAssociateContextEx(param0?.getPointer(this), param1?.getPointer(this), param2) }

fun ImmGetCompositionStringA(param0: CPointer<*>?, param1: UInt, lpBuf: CPointer<*>?, dwBufLen: UInt): Int = proc(procs, 16, "IMM32.dll", "ImmGetCompositionStringA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(param0), param1.toInt(), address(lpBuf), dwBufLen.toInt())

fun ImmGetCompositionStringA(param0: CValuesRef<*>?, param1: UInt, lpBuf: CValuesRef<*>?, dwBufLen: UInt): Int = memScoped { ImmGetCompositionStringA(param0?.getPointer(this), param1, lpBuf?.getPointer(this), dwBufLen) }

fun ImmGetCompositionStringW(param0: CPointer<*>?, param1: UInt, lpBuf: CPointer<*>?, dwBufLen: UInt): Int = proc(procs, 17, "IMM32.dll", "ImmGetCompositionStringW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(param0), param1.toInt(), address(lpBuf), dwBufLen.toInt())

fun ImmGetCompositionStringW(param0: CValuesRef<*>?, param1: UInt, lpBuf: CValuesRef<*>?, dwBufLen: UInt): Int = memScoped { ImmGetCompositionStringW(param0?.getPointer(this), param1, lpBuf?.getPointer(this), dwBufLen) }

fun ImmSetCompositionStringA(param0: CPointer<*>?, dwIndex: UInt, lpComp: CPointer<*>?, dwCompLen: UInt, lpRead: CPointer<*>?, dwReadLen: UInt): Int = proc(procs, 18, "IMM32.dll", "ImmSetCompositionStringA").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(param0), dwIndex.toInt(), address(lpComp), dwCompLen.toInt(), address(lpRead), dwReadLen.toInt())

fun ImmSetCompositionStringA(param0: CValuesRef<*>?, dwIndex: UInt, lpComp: CValuesRef<*>?, dwCompLen: UInt, lpRead: CValuesRef<*>?, dwReadLen: UInt): Int = memScoped { ImmSetCompositionStringA(param0?.getPointer(this), dwIndex, lpComp?.getPointer(this), dwCompLen, lpRead?.getPointer(this), dwReadLen) }

fun ImmSetCompositionStringW(param0: CPointer<*>?, dwIndex: UInt, lpComp: CPointer<*>?, dwCompLen: UInt, lpRead: CPointer<*>?, dwReadLen: UInt): Int = proc(procs, 19, "IMM32.dll", "ImmSetCompositionStringW").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(param0), dwIndex.toInt(), address(lpComp), dwCompLen.toInt(), address(lpRead), dwReadLen.toInt())

fun ImmSetCompositionStringW(param0: CValuesRef<*>?, dwIndex: UInt, lpComp: CValuesRef<*>?, dwCompLen: UInt, lpRead: CValuesRef<*>?, dwReadLen: UInt): Int = memScoped { ImmSetCompositionStringW(param0?.getPointer(this), dwIndex, lpComp?.getPointer(this), dwCompLen, lpRead?.getPointer(this), dwReadLen) }

fun ImmGetCandidateListCountA(param0: CPointer<*>?, lpdwListCount: CPointer<*>?): UInt = proc(procs, 20, "IMM32.dll", "ImmGetCandidateListCountA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(lpdwListCount)).toUInt()

fun ImmGetCandidateListCountA(param0: CValuesRef<*>?, lpdwListCount: CValuesRef<*>?): UInt = memScoped { ImmGetCandidateListCountA(param0?.getPointer(this), lpdwListCount?.getPointer(this)) }

fun ImmGetCandidateListCountW(param0: CPointer<*>?, lpdwListCount: CPointer<*>?): UInt = proc(procs, 21, "IMM32.dll", "ImmGetCandidateListCountW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(lpdwListCount)).toUInt()

fun ImmGetCandidateListCountW(param0: CValuesRef<*>?, lpdwListCount: CValuesRef<*>?): UInt = memScoped { ImmGetCandidateListCountW(param0?.getPointer(this), lpdwListCount?.getPointer(this)) }

fun ImmGetCandidateListA(param0: CPointer<*>?, deIndex: UInt, lpCandList: CPointer<*>?, dwBufLen: UInt): UInt = proc(procs, 22, "IMM32.dll", "ImmGetCandidateListA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(param0), deIndex.toInt(), address(lpCandList), dwBufLen.toInt()).toUInt()

fun ImmGetCandidateListA(param0: CValuesRef<*>?, deIndex: UInt, lpCandList: CValuesRef<*>?, dwBufLen: UInt): UInt = memScoped { ImmGetCandidateListA(param0?.getPointer(this), deIndex, lpCandList?.getPointer(this), dwBufLen) }

fun ImmGetCandidateListW(param0: CPointer<*>?, deIndex: UInt, lpCandList: CPointer<*>?, dwBufLen: UInt): UInt = proc(procs, 23, "IMM32.dll", "ImmGetCandidateListW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(param0), deIndex.toInt(), address(lpCandList), dwBufLen.toInt()).toUInt()

fun ImmGetCandidateListW(param0: CValuesRef<*>?, deIndex: UInt, lpCandList: CValuesRef<*>?, dwBufLen: UInt): UInt = memScoped { ImmGetCandidateListW(param0?.getPointer(this), deIndex, lpCandList?.getPointer(this), dwBufLen) }

fun ImmGetGuideLineA(param0: CPointer<*>?, dwIndex: UInt, lpBuf: CPointer<*>?, dwBufLen: UInt): UInt = proc(procs, 24, "IMM32.dll", "ImmGetGuideLineA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(param0), dwIndex.toInt(), address(lpBuf), dwBufLen.toInt()).toUInt()

fun ImmGetGuideLineA(param0: CValuesRef<*>?, dwIndex: UInt, lpBuf: CValuesRef<*>?, dwBufLen: UInt): UInt = memScoped { ImmGetGuideLineA(param0?.getPointer(this), dwIndex, lpBuf?.getPointer(this), dwBufLen) }

fun ImmGetGuideLineW(param0: CPointer<*>?, dwIndex: UInt, lpBuf: CPointer<*>?, dwBufLen: UInt): UInt = proc(procs, 25, "IMM32.dll", "ImmGetGuideLineW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(param0), dwIndex.toInt(), address(lpBuf), dwBufLen.toInt()).toUInt()

fun ImmGetGuideLineW(param0: CValuesRef<*>?, dwIndex: UInt, lpBuf: CValuesRef<*>?, dwBufLen: UInt): UInt = memScoped { ImmGetGuideLineW(param0?.getPointer(this), dwIndex, lpBuf?.getPointer(this), dwBufLen) }

fun ImmGetConversionStatus(param0: CPointer<*>?, lpfdwConversion: CPointer<*>?, lpfdwSentence: CPointer<*>?): Int = proc(procs, 26, "IMM32.dll", "ImmGetConversionStatus").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(param0), address(lpfdwConversion), address(lpfdwSentence))

fun ImmGetConversionStatus(param0: CValuesRef<*>?, lpfdwConversion: CValuesRef<*>?, lpfdwSentence: CValuesRef<*>?): Int = memScoped { ImmGetConversionStatus(param0?.getPointer(this), lpfdwConversion?.getPointer(this), lpfdwSentence?.getPointer(this)) }

fun ImmSetConversionStatus(param0: CPointer<*>?, param1: UInt, param2: UInt): Int = proc(procs, 27, "IMM32.dll", "ImmSetConversionStatus").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(param0), param1.toInt(), param2.toInt())

fun ImmSetConversionStatus(param0: CValuesRef<*>?, param1: UInt, param2: UInt): Int = memScoped { ImmSetConversionStatus(param0?.getPointer(this), param1, param2) }

fun ImmGetOpenStatus(param0: CPointer<*>?): Int = proc(procs, 28, "IMM32.dll", "ImmGetOpenStatus").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun ImmGetOpenStatus(param0: CValuesRef<*>?): Int = memScoped { ImmGetOpenStatus(param0?.getPointer(this)) }

fun ImmSetOpenStatus(param0: CPointer<*>?, param1: Int): Int = proc(procs, 29, "IMM32.dll", "ImmSetOpenStatus").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(param0), param1)

fun ImmSetOpenStatus(param0: CValuesRef<*>?, param1: Int): Int = memScoped { ImmSetOpenStatus(param0?.getPointer(this), param1) }

fun ImmGetCompositionFontA(param0: CPointer<*>?, lplf: CPointer<*>?): Int = proc(procs, 30, "IMM32.dll", "ImmGetCompositionFontA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(lplf))

fun ImmGetCompositionFontA(param0: CValuesRef<*>?, lplf: CValuesRef<*>?): Int = memScoped { ImmGetCompositionFontA(param0?.getPointer(this), lplf?.getPointer(this)) }

fun ImmGetCompositionFontW(param0: CPointer<*>?, lplf: CPointer<*>?): Int = proc(procs, 31, "IMM32.dll", "ImmGetCompositionFontW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(lplf))

fun ImmGetCompositionFontW(param0: CValuesRef<*>?, lplf: CValuesRef<*>?): Int = memScoped { ImmGetCompositionFontW(param0?.getPointer(this), lplf?.getPointer(this)) }

fun ImmSetCompositionFontA(param0: CPointer<*>?, lplf: CPointer<*>?): Int = proc(procs, 32, "IMM32.dll", "ImmSetCompositionFontA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(lplf))

fun ImmSetCompositionFontA(param0: CValuesRef<*>?, lplf: CValuesRef<*>?): Int = memScoped { ImmSetCompositionFontA(param0?.getPointer(this), lplf?.getPointer(this)) }

fun ImmSetCompositionFontW(param0: CPointer<*>?, lplf: CPointer<*>?): Int = proc(procs, 33, "IMM32.dll", "ImmSetCompositionFontW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(lplf))

fun ImmSetCompositionFontW(param0: CValuesRef<*>?, lplf: CValuesRef<*>?): Int = memScoped { ImmSetCompositionFontW(param0?.getPointer(this), lplf?.getPointer(this)) }

fun ImmConfigureIMEA(param0: CPointer<*>?, param1: CPointer<*>?, param2: UInt, param3: CPointer<*>?): Int = proc(procs, 34, "IMM32.dll", "ImmConfigureIMEA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(param0), address(param1), param2.toInt(), address(param3))

fun ImmConfigureIMEA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: UInt, param3: CValuesRef<*>?): Int = memScoped { ImmConfigureIMEA(param0?.getPointer(this), param1?.getPointer(this), param2, param3?.getPointer(this)) }

fun ImmConfigureIMEW(param0: CPointer<*>?, param1: CPointer<*>?, param2: UInt, param3: CPointer<*>?): Int = proc(procs, 35, "IMM32.dll", "ImmConfigureIMEW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(param0), address(param1), param2.toInt(), address(param3))

fun ImmConfigureIMEW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: UInt, param3: CValuesRef<*>?): Int = memScoped { ImmConfigureIMEW(param0?.getPointer(this), param1?.getPointer(this), param2, param3?.getPointer(this)) }

fun ImmEscapeA(param0: CPointer<*>?, param1: CPointer<*>?, param2: UInt, param3: CPointer<*>?): Long = proc(procs, 36, "IMM32.dll", "ImmEscapeA").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(param0), address(param1), param2.toInt(), address(param3))

fun ImmEscapeA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: UInt, param3: CValuesRef<*>?): Long = memScoped { ImmEscapeA(param0?.getPointer(this), param1?.getPointer(this), param2, param3?.getPointer(this)) }

fun ImmEscapeW(param0: CPointer<*>?, param1: CPointer<*>?, param2: UInt, param3: CPointer<*>?): Long = proc(procs, 37, "IMM32.dll", "ImmEscapeW").toCPointer<CFunction<(Long, Long, Int, Long) -> Long>>()!!(address(param0), address(param1), param2.toInt(), address(param3))

fun ImmEscapeW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: UInt, param3: CValuesRef<*>?): Long = memScoped { ImmEscapeW(param0?.getPointer(this), param1?.getPointer(this), param2, param3?.getPointer(this)) }

fun ImmGetConversionListA(param0: CPointer<*>?, param1: CPointer<*>?, lpSrc: CPointer<*>?, lpDst: CPointer<*>?, dwBufLen: UInt, uFlag: UInt): UInt = proc(procs, 38, "IMM32.dll", "ImmGetConversionListA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(param0), address(param1), address(lpSrc), address(lpDst), dwBufLen.toInt(), uFlag.toInt()).toUInt()

fun ImmGetConversionListA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, lpSrc: CValuesRef<*>?, lpDst: CValuesRef<*>?, dwBufLen: UInt, uFlag: UInt): UInt = memScoped { ImmGetConversionListA(param0?.getPointer(this), param1?.getPointer(this), lpSrc?.getPointer(this), lpDst?.getPointer(this), dwBufLen, uFlag) }

fun ImmGetConversionListW(param0: CPointer<*>?, param1: CPointer<*>?, lpSrc: CPointer<*>?, lpDst: CPointer<*>?, dwBufLen: UInt, uFlag: UInt): UInt = proc(procs, 39, "IMM32.dll", "ImmGetConversionListW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(param0), address(param1), address(lpSrc), address(lpDst), dwBufLen.toInt(), uFlag.toInt()).toUInt()

fun ImmGetConversionListW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, lpSrc: CValuesRef<*>?, lpDst: CValuesRef<*>?, dwBufLen: UInt, uFlag: UInt): UInt = memScoped { ImmGetConversionListW(param0?.getPointer(this), param1?.getPointer(this), lpSrc?.getPointer(this), lpDst?.getPointer(this), dwBufLen, uFlag) }

fun ImmNotifyIME(param0: CPointer<*>?, dwAction: UInt, dwIndex: UInt, dwValue: UInt): Int = proc(procs, 40, "IMM32.dll", "ImmNotifyIME").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(param0), dwAction.toInt(), dwIndex.toInt(), dwValue.toInt())

fun ImmNotifyIME(param0: CValuesRef<*>?, dwAction: UInt, dwIndex: UInt, dwValue: UInt): Int = memScoped { ImmNotifyIME(param0?.getPointer(this), dwAction, dwIndex, dwValue) }

fun ImmGetStatusWindowPos(param0: CPointer<*>?, lpptPos: CPointer<*>?): Int = proc(procs, 41, "IMM32.dll", "ImmGetStatusWindowPos").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(lpptPos))

fun ImmGetStatusWindowPos(param0: CValuesRef<*>?, lpptPos: CValuesRef<*>?): Int = memScoped { ImmGetStatusWindowPos(param0?.getPointer(this), lpptPos?.getPointer(this)) }

fun ImmSetStatusWindowPos(param0: CPointer<*>?, lpptPos: CPointer<*>?): Int = proc(procs, 42, "IMM32.dll", "ImmSetStatusWindowPos").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(lpptPos))

fun ImmSetStatusWindowPos(param0: CValuesRef<*>?, lpptPos: CValuesRef<*>?): Int = memScoped { ImmSetStatusWindowPos(param0?.getPointer(this), lpptPos?.getPointer(this)) }

fun ImmGetCompositionWindow(param0: CPointer<*>?, lpCompForm: CPointer<*>?): Int = proc(procs, 43, "IMM32.dll", "ImmGetCompositionWindow").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(lpCompForm))

fun ImmGetCompositionWindow(param0: CValuesRef<*>?, lpCompForm: CValuesRef<*>?): Int = memScoped { ImmGetCompositionWindow(param0?.getPointer(this), lpCompForm?.getPointer(this)) }

fun ImmSetCompositionWindow(param0: CPointer<*>?, lpCompForm: CPointer<*>?): Int = proc(procs, 44, "IMM32.dll", "ImmSetCompositionWindow").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(lpCompForm))

fun ImmSetCompositionWindow(param0: CValuesRef<*>?, lpCompForm: CValuesRef<*>?): Int = memScoped { ImmSetCompositionWindow(param0?.getPointer(this), lpCompForm?.getPointer(this)) }

fun ImmGetCandidateWindow(param0: CPointer<*>?, param1: UInt, lpCandidate: CPointer<*>?): Int = proc(procs, 45, "IMM32.dll", "ImmGetCandidateWindow").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(lpCandidate))

fun ImmGetCandidateWindow(param0: CValuesRef<*>?, param1: UInt, lpCandidate: CValuesRef<*>?): Int = memScoped { ImmGetCandidateWindow(param0?.getPointer(this), param1, lpCandidate?.getPointer(this)) }

fun ImmSetCandidateWindow(param0: CPointer<*>?, lpCandidate: CPointer<*>?): Int = proc(procs, 46, "IMM32.dll", "ImmSetCandidateWindow").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(lpCandidate))

fun ImmSetCandidateWindow(param0: CValuesRef<*>?, lpCandidate: CValuesRef<*>?): Int = memScoped { ImmSetCandidateWindow(param0?.getPointer(this), lpCandidate?.getPointer(this)) }

fun ImmIsUIMessageA(param0: CPointer<*>?, param1: UInt, param2: ULong, param3: Long): Int = proc(procs, 47, "IMM32.dll", "ImmIsUIMessageA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(param0), param1.toInt(), param2.toLong(), param3)

fun ImmIsUIMessageA(param0: CValuesRef<*>?, param1: UInt, param2: ULong, param3: Long): Int = memScoped { ImmIsUIMessageA(param0?.getPointer(this), param1, param2, param3) }

fun ImmIsUIMessageW(param0: CPointer<*>?, param1: UInt, param2: ULong, param3: Long): Int = proc(procs, 48, "IMM32.dll", "ImmIsUIMessageW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(param0), param1.toInt(), param2.toLong(), param3)

fun ImmIsUIMessageW(param0: CValuesRef<*>?, param1: UInt, param2: ULong, param3: Long): Int = memScoped { ImmIsUIMessageW(param0?.getPointer(this), param1, param2, param3) }

fun ImmGetVirtualKey(param0: CPointer<*>?): UInt = proc(procs, 49, "IMM32.dll", "ImmGetVirtualKey").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun ImmGetVirtualKey(param0: CValuesRef<*>?): UInt = memScoped { ImmGetVirtualKey(param0?.getPointer(this)) }

fun ImmRegisterWordA(param0: CPointer<*>?, lpszReading: CPointer<*>?, param2: UInt, lpszRegister: CPointer<*>?): Int = proc(procs, 50, "IMM32.dll", "ImmRegisterWordA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(param0), address(lpszReading), param2.toInt(), address(lpszRegister))

fun ImmRegisterWordA(param0: CValuesRef<*>?, lpszReading: CValuesRef<*>?, param2: UInt, lpszRegister: CValuesRef<*>?): Int = memScoped { ImmRegisterWordA(param0?.getPointer(this), lpszReading?.getPointer(this), param2, lpszRegister?.getPointer(this)) }

fun ImmRegisterWordW(param0: CPointer<*>?, lpszReading: CPointer<*>?, param2: UInt, lpszRegister: CPointer<*>?): Int = proc(procs, 51, "IMM32.dll", "ImmRegisterWordW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(param0), address(lpszReading), param2.toInt(), address(lpszRegister))

fun ImmRegisterWordW(param0: CValuesRef<*>?, lpszReading: CValuesRef<*>?, param2: UInt, lpszRegister: CValuesRef<*>?): Int = memScoped { ImmRegisterWordW(param0?.getPointer(this), lpszReading?.getPointer(this), param2, lpszRegister?.getPointer(this)) }

fun ImmUnregisterWordA(param0: CPointer<*>?, lpszReading: CPointer<*>?, param2: UInt, lpszUnregister: CPointer<*>?): Int = proc(procs, 52, "IMM32.dll", "ImmUnregisterWordA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(param0), address(lpszReading), param2.toInt(), address(lpszUnregister))

fun ImmUnregisterWordA(param0: CValuesRef<*>?, lpszReading: CValuesRef<*>?, param2: UInt, lpszUnregister: CValuesRef<*>?): Int = memScoped { ImmUnregisterWordA(param0?.getPointer(this), lpszReading?.getPointer(this), param2, lpszUnregister?.getPointer(this)) }

fun ImmUnregisterWordW(param0: CPointer<*>?, lpszReading: CPointer<*>?, param2: UInt, lpszUnregister: CPointer<*>?): Int = proc(procs, 53, "IMM32.dll", "ImmUnregisterWordW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(param0), address(lpszReading), param2.toInt(), address(lpszUnregister))

fun ImmUnregisterWordW(param0: CValuesRef<*>?, lpszReading: CValuesRef<*>?, param2: UInt, lpszUnregister: CValuesRef<*>?): Int = memScoped { ImmUnregisterWordW(param0?.getPointer(this), lpszReading?.getPointer(this), param2, lpszUnregister?.getPointer(this)) }

fun ImmGetRegisterWordStyleA(param0: CPointer<*>?, nItem: UInt, lpStyleBuf: CPointer<*>?): UInt = proc(procs, 54, "IMM32.dll", "ImmGetRegisterWordStyleA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), nItem.toInt(), address(lpStyleBuf)).toUInt()

fun ImmGetRegisterWordStyleA(param0: CValuesRef<*>?, nItem: UInt, lpStyleBuf: CValuesRef<*>?): UInt = memScoped { ImmGetRegisterWordStyleA(param0?.getPointer(this), nItem, lpStyleBuf?.getPointer(this)) }

fun ImmGetRegisterWordStyleW(param0: CPointer<*>?, nItem: UInt, lpStyleBuf: CPointer<*>?): UInt = proc(procs, 55, "IMM32.dll", "ImmGetRegisterWordStyleW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), nItem.toInt(), address(lpStyleBuf)).toUInt()

fun ImmGetRegisterWordStyleW(param0: CValuesRef<*>?, nItem: UInt, lpStyleBuf: CValuesRef<*>?): UInt = memScoped { ImmGetRegisterWordStyleW(param0?.getPointer(this), nItem, lpStyleBuf?.getPointer(this)) }

fun ImmEnumRegisterWordA(param0: CPointer<*>?, param1: CPointer<*>?, lpszReading: CPointer<*>?, param3: UInt, lpszRegister: CPointer<*>?, param5: CPointer<*>?): UInt = proc(procs, 56, "IMM32.dll", "ImmEnumRegisterWordA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(param0), address(param1), address(lpszReading), param3.toInt(), address(lpszRegister), address(param5)).toUInt()

fun ImmEnumRegisterWordA(param0: CValuesRef<*>?, param1: CValuesRef<*>?, lpszReading: CValuesRef<*>?, param3: UInt, lpszRegister: CValuesRef<*>?, param5: CValuesRef<*>?): UInt = memScoped { ImmEnumRegisterWordA(param0?.getPointer(this), param1?.getPointer(this), lpszReading?.getPointer(this), param3, lpszRegister?.getPointer(this), param5?.getPointer(this)) }

fun ImmEnumRegisterWordW(param0: CPointer<*>?, param1: CPointer<*>?, lpszReading: CPointer<*>?, param3: UInt, lpszRegister: CPointer<*>?, param5: CPointer<*>?): UInt = proc(procs, 57, "IMM32.dll", "ImmEnumRegisterWordW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(param0), address(param1), address(lpszReading), param3.toInt(), address(lpszRegister), address(param5)).toUInt()

fun ImmEnumRegisterWordW(param0: CValuesRef<*>?, param1: CValuesRef<*>?, lpszReading: CValuesRef<*>?, param3: UInt, lpszRegister: CValuesRef<*>?, param5: CValuesRef<*>?): UInt = memScoped { ImmEnumRegisterWordW(param0?.getPointer(this), param1?.getPointer(this), lpszReading?.getPointer(this), param3, lpszRegister?.getPointer(this), param5?.getPointer(this)) }

fun ImmDisableIME(param0: UInt): Int = proc(procs, 58, "IMM32.dll", "ImmDisableIME").toCPointer<CFunction<(Int) -> Int>>()!!(param0.toInt())

fun ImmEnumInputContext(idThread: UInt, lpfn: CPointer<*>?, lParam: Long): Int = proc(procs, 59, "IMM32.dll", "ImmEnumInputContext").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(idThread.toInt(), address(lpfn), lParam)

fun ImmEnumInputContext(idThread: UInt, lpfn: CValuesRef<*>?, lParam: Long): Int = memScoped { ImmEnumInputContext(idThread, lpfn?.getPointer(this), lParam) }

fun ImmGetImeMenuItemsA(param0: CPointer<*>?, param1: UInt, param2: UInt, lpImeParentMenu: CPointer<*>?, lpImeMenu: CPointer<*>?, dwSize: UInt): UInt = proc(procs, 60, "IMM32.dll", "ImmGetImeMenuItemsA").toCPointer<CFunction<(Long, Int, Int, Long, Long, Int) -> Int>>()!!(address(param0), param1.toInt(), param2.toInt(), address(lpImeParentMenu), address(lpImeMenu), dwSize.toInt()).toUInt()

fun ImmGetImeMenuItemsA(param0: CValuesRef<*>?, param1: UInt, param2: UInt, lpImeParentMenu: CValuesRef<*>?, lpImeMenu: CValuesRef<*>?, dwSize: UInt): UInt = memScoped { ImmGetImeMenuItemsA(param0?.getPointer(this), param1, param2, lpImeParentMenu?.getPointer(this), lpImeMenu?.getPointer(this), dwSize) }

fun ImmGetImeMenuItemsW(param0: CPointer<*>?, param1: UInt, param2: UInt, lpImeParentMenu: CPointer<*>?, lpImeMenu: CPointer<*>?, dwSize: UInt): UInt = proc(procs, 61, "IMM32.dll", "ImmGetImeMenuItemsW").toCPointer<CFunction<(Long, Int, Int, Long, Long, Int) -> Int>>()!!(address(param0), param1.toInt(), param2.toInt(), address(lpImeParentMenu), address(lpImeMenu), dwSize.toInt()).toUInt()

fun ImmGetImeMenuItemsW(param0: CValuesRef<*>?, param1: UInt, param2: UInt, lpImeParentMenu: CValuesRef<*>?, lpImeMenu: CValuesRef<*>?, dwSize: UInt): UInt = memScoped { ImmGetImeMenuItemsW(param0?.getPointer(this), param1, param2, lpImeParentMenu?.getPointer(this), lpImeMenu?.getPointer(this), dwSize) }

fun ImmDisableTextFrameService(idThread: UInt): Int = proc(procs, 62, "IMM32.dll", "ImmDisableTextFrameService").toCPointer<CFunction<(Int) -> Int>>()!!(idThread.toInt())

fun ImmDisableLegacyIME(): Int = proc(procs, 63, "IMM32.dll", "ImmDisableLegacyIME").toCPointer<CFunction<() -> Int>>()!!()

fun ImmGetHotKey(param0: UInt, lpuModifiers: CPointer<*>?, lpuVKey: CPointer<*>?, phKL: CPointer<*>?): Int = proc(procs, 64, "IMM32.dll", "ImmGetHotKey").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(param0.toInt(), address(lpuModifiers), address(lpuVKey), address(phKL))

fun ImmGetHotKey(param0: UInt, lpuModifiers: CValuesRef<*>?, lpuVKey: CValuesRef<*>?, phKL: CValuesRef<*>?): Int = memScoped { ImmGetHotKey(param0, lpuModifiers?.getPointer(this), lpuVKey?.getPointer(this), phKL?.getPointer(this)) }

fun ImmSetHotKey(param0: UInt, param1: UInt, param2: UInt, param3: CPointer<*>?): Int = proc(procs, 65, "IMM32.dll", "ImmSetHotKey").toCPointer<CFunction<(Int, Int, Int, Long) -> Int>>()!!(param0.toInt(), param1.toInt(), param2.toInt(), address(param3))

fun ImmSetHotKey(param0: UInt, param1: UInt, param2: UInt, param3: CValuesRef<*>?): Int = memScoped { ImmSetHotKey(param0, param1, param2, param3?.getPointer(this)) }

fun ImmGenerateMessage(param0: CPointer<*>?): Int = proc(procs, 66, "IMM32.dll", "ImmGenerateMessage").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun ImmGenerateMessage(param0: CValuesRef<*>?): Int = memScoped { ImmGenerateMessage(param0?.getPointer(this)) }

fun ImmRequestMessageA(param0: CPointer<*>?, param1: ULong, param2: Long): Long = proc(procs, 67, "IMM32.dll", "ImmRequestMessageA").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), param1.toLong(), param2)

fun ImmRequestMessageA(param0: CValuesRef<*>?, param1: ULong, param2: Long): Long = memScoped { ImmRequestMessageA(param0?.getPointer(this), param1, param2) }

fun ImmRequestMessageW(param0: CPointer<*>?, param1: ULong, param2: Long): Long = proc(procs, 68, "IMM32.dll", "ImmRequestMessageW").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), param1.toLong(), param2)

fun ImmRequestMessageW(param0: CValuesRef<*>?, param1: ULong, param2: Long): Long = memScoped { ImmRequestMessageW(param0?.getPointer(this), param1, param2) }

fun ImmCreateSoftKeyboard(param0: UInt, param1: CPointer<*>?, param2: Int, param3: Int): COpaquePointer? = proc(procs, 69, "IMM32.dll", "ImmCreateSoftKeyboard").toCPointer<CFunction<(Int, Long, Int, Int) -> Long>>()!!(param0.toInt(), address(param1), param2, param3).toCPointer<COpaque>()

fun ImmCreateSoftKeyboard(param0: UInt, param1: CValuesRef<*>?, param2: Int, param3: Int): COpaquePointer? = memScoped { ImmCreateSoftKeyboard(param0, param1?.getPointer(this), param2, param3) }

fun ImmDestroySoftKeyboard(param0: CPointer<*>?): Int = proc(procs, 70, "IMM32.dll", "ImmDestroySoftKeyboard").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun ImmDestroySoftKeyboard(param0: CValuesRef<*>?): Int = memScoped { ImmDestroySoftKeyboard(param0?.getPointer(this)) }

fun ImmShowSoftKeyboard(param0: CPointer<*>?, param1: Int): Int = proc(procs, 71, "IMM32.dll", "ImmShowSoftKeyboard").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(param0), param1)

fun ImmShowSoftKeyboard(param0: CValuesRef<*>?, param1: Int): Int = memScoped { ImmShowSoftKeyboard(param0?.getPointer(this), param1) }

fun ImmLockIMC(param0: CPointer<*>?): COpaquePointer? = proc(procs, 72, "IMM32.dll", "ImmLockIMC").toCPointer<CFunction<(Long) -> Long>>()!!(address(param0)).toCPointer<COpaque>()

fun ImmLockIMC(param0: CValuesRef<*>?): COpaquePointer? = memScoped { ImmLockIMC(param0?.getPointer(this)) }

fun ImmUnlockIMC(param0: CPointer<*>?): Int = proc(procs, 73, "IMM32.dll", "ImmUnlockIMC").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun ImmUnlockIMC(param0: CValuesRef<*>?): Int = memScoped { ImmUnlockIMC(param0?.getPointer(this)) }

fun ImmGetIMCLockCount(param0: CPointer<*>?): UInt = proc(procs, 74, "IMM32.dll", "ImmGetIMCLockCount").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun ImmGetIMCLockCount(param0: CValuesRef<*>?): UInt = memScoped { ImmGetIMCLockCount(param0?.getPointer(this)) }

fun ImmCreateIMCC(param0: UInt): COpaquePointer? = proc(procs, 75, "IMM32.dll", "ImmCreateIMCC").toCPointer<CFunction<(Int) -> Long>>()!!(param0.toInt()).toCPointer<COpaque>()

fun ImmDestroyIMCC(param0: CPointer<*>?): COpaquePointer? = proc(procs, 76, "IMM32.dll", "ImmDestroyIMCC").toCPointer<CFunction<(Long) -> Long>>()!!(address(param0)).toCPointer<COpaque>()

fun ImmDestroyIMCC(param0: CValuesRef<*>?): COpaquePointer? = memScoped { ImmDestroyIMCC(param0?.getPointer(this)) }

fun ImmLockIMCC(param0: CPointer<*>?): COpaquePointer? = proc(procs, 77, "IMM32.dll", "ImmLockIMCC").toCPointer<CFunction<(Long) -> Long>>()!!(address(param0)).toCPointer<COpaque>()

fun ImmLockIMCC(param0: CValuesRef<*>?): COpaquePointer? = memScoped { ImmLockIMCC(param0?.getPointer(this)) }

fun ImmUnlockIMCC(param0: CPointer<*>?): Int = proc(procs, 78, "IMM32.dll", "ImmUnlockIMCC").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun ImmUnlockIMCC(param0: CValuesRef<*>?): Int = memScoped { ImmUnlockIMCC(param0?.getPointer(this)) }

fun ImmGetIMCCLockCount(param0: CPointer<*>?): UInt = proc(procs, 79, "IMM32.dll", "ImmGetIMCCLockCount").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun ImmGetIMCCLockCount(param0: CValuesRef<*>?): UInt = memScoped { ImmGetIMCCLockCount(param0?.getPointer(this)) }

fun ImmReSizeIMCC(param0: CPointer<*>?, param1: UInt): COpaquePointer? = proc(procs, 80, "IMM32.dll", "ImmReSizeIMCC").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(param0), param1.toInt()).toCPointer<COpaque>()

fun ImmReSizeIMCC(param0: CValuesRef<*>?, param1: UInt): COpaquePointer? = memScoped { ImmReSizeIMCC(param0?.getPointer(this), param1) }

fun ImmGetIMCCSize(param0: CPointer<*>?): UInt = proc(procs, 81, "IMM32.dll", "ImmGetIMCCSize").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun ImmGetIMCCSize(param0: CValuesRef<*>?): UInt = memScoped { ImmGetIMCCSize(param0?.getPointer(this)) }

class CANDIDATEFORM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dwIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwStyle: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ptCurrentPos: platform.windows.POINT get() = memberAt(8L)
    val rcArea: platform.windows.RECT get() = memberAt(16L)
}

class CANDIDATEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dwOffset: CPointer<UIntVar> get() = arrayMemberAt(8L)
    var dwPrivateSize: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var dwPrivateOffset: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
}

class CANDIDATELIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwStyle: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwSelection: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwPageStart: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwPageSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val dwOffset: CPointer<UIntVar> get() = arrayMemberAt(24L)
}

val CActiveIMM: CValue<GUID> get() = guidOf(0x4955dd33u, 0xb159u, 0x11d0u, 0x8fcf00aa006bcc59uL)

class COMPOSITIONFORM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwStyle: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ptCurrentPos: platform.windows.POINT get() = memberAt(4L)
    val rcArea: platform.windows.RECT get() = memberAt(12L)
}

class COMPOSITIONSTRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(100, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCompReadAttrLen: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwCompReadAttrOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwCompReadClauseLen: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwCompReadClauseOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwCompReadStrLen: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwCompReadStrOffset: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwCompAttrLen: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwCompAttrOffset: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwCompClauseLen: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwCompClauseOffset: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwCompStrLen: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwCompStrOffset: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwCursorPos: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwDeltaStart: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwResultReadClauseLen: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwResultReadClauseOffset: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwResultReadStrLen: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwResultReadStrOffset: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var dwResultClauseLen: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var dwResultClauseOffset: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var dwResultStrLen: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var dwResultStrOffset: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var dwPrivateSize: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var dwPrivateOffset: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
}

typealias GET_CONVERSION_LIST_FLAG = UInt

const val GCL_CONVERSION: UInt = 0x1u

const val GCL_REVERSECONVERSION: UInt = 0x2u

const val GCL_REVERSE_LENGTH: UInt = 0x3u

typealias GET_GUIDE_LINE_TYPE = UInt

const val GGL_LEVEL: UInt = 0x1u

const val GGL_INDEX: UInt = 0x2u

const val GGL_STRING: UInt = 0x3u

const val GGL_PRIVATE: UInt = 0x4u

class GUIDELINE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwLevel: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwStrLen: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwStrOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwPrivateSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwPrivateOffset: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias HIMC = COpaquePointer?

typealias HIMCC = COpaquePointer?

private fun abiIActiveIME_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIActiveIME_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4), address(a5))

private fun abiIActiveIME_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIActiveIME_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIActiveIME_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIActiveIME_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIActiveIME_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIActiveIME_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt())

private fun abiIActiveIME_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIActiveIME_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt())

private fun abiIActiveIME_13(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt(), address(a4), address(a5), address(a6))

private fun abiIActiveIME_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIActiveIME_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIActiveIME_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIActiveIME_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIActiveIME_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveIME_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IActiveIME(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Inquire(dwSystemInfoFlags: UInt, pIMEInfo: CPointer<*>?, szWndClass: CPointer<*>?, pdwPrivate: CPointer<*>?): Int = checkHresult(abiIActiveIME_3(ptr, dwSystemInfoFlags, pIMEInfo, szWndClass, pdwPrivate))
    fun Inquire(dwSystemInfoFlags: UInt, pIMEInfo: CValuesRef<*>?, szWndClass: CValuesRef<*>?, pdwPrivate: CValuesRef<*>?): Int = memScoped { Inquire(dwSystemInfoFlags, pIMEInfo?.getPointer(this), szWndClass?.getPointer(this), pdwPrivate?.getPointer(this)) }
    fun ConversionList(hIMC: CPointer<*>?, szSource: CPointer<*>?, uFlag: UInt, uBufLen: UInt, pDest: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIME_4(ptr, hIMC, szSource, uFlag, uBufLen, pDest, puCopied))
    fun ConversionList(hIMC: CValuesRef<*>?, szSource: CValuesRef<*>?, uFlag: UInt, uBufLen: UInt, pDest: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { ConversionList(hIMC?.getPointer(this), szSource?.getPointer(this), uFlag, uBufLen, pDest?.getPointer(this), puCopied?.getPointer(this)) }
    fun Configure(hKL: CPointer<*>?, hWnd: CPointer<*>?, dwMode: UInt, pRegisterWord: CPointer<*>?): Int = checkHresult(abiIActiveIME_5(ptr, hKL, hWnd, dwMode, pRegisterWord))
    fun Configure(hKL: CValuesRef<*>?, hWnd: CValuesRef<*>?, dwMode: UInt, pRegisterWord: CValuesRef<*>?): Int = memScoped { Configure(hKL?.getPointer(this), hWnd?.getPointer(this), dwMode, pRegisterWord?.getPointer(this)) }
    fun Destroy(uReserved: UInt): Int = checkHresult(abiIActiveIME_6(ptr, uReserved))
    fun Escape(hIMC: CPointer<*>?, uEscape: UInt, pData: CPointer<*>?, plResult: CPointer<*>?): Int = checkHresult(abiIActiveIME_7(ptr, hIMC, uEscape, pData, plResult))
    fun Escape(hIMC: CValuesRef<*>?, uEscape: UInt, pData: CValuesRef<*>?, plResult: CValuesRef<*>?): Int = memScoped { Escape(hIMC?.getPointer(this), uEscape, pData?.getPointer(this), plResult?.getPointer(this)) }
    fun SetActiveContext(hIMC: CPointer<*>?, fFlag: Int): Int = checkHresult(abiIActiveIME_8(ptr, hIMC, fFlag))
    fun SetActiveContext(hIMC: CValuesRef<*>?, fFlag: Int): Int = memScoped { SetActiveContext(hIMC?.getPointer(this), fFlag) }
    fun ProcessKey(hIMC: CPointer<*>?, uVirKey: UInt, lParam: UInt, pbKeyState: CPointer<*>?): Int = checkHresult(abiIActiveIME_9(ptr, hIMC, uVirKey, lParam, pbKeyState))
    fun ProcessKey(hIMC: CValuesRef<*>?, uVirKey: UInt, lParam: UInt, pbKeyState: CValuesRef<*>?): Int = memScoped { ProcessKey(hIMC?.getPointer(this), uVirKey, lParam, pbKeyState?.getPointer(this)) }
    fun Notify(hIMC: CPointer<*>?, dwAction: UInt, dwIndex: UInt, dwValue: UInt): Int = checkHresult(abiIActiveIME_10(ptr, hIMC, dwAction, dwIndex, dwValue))
    fun Notify(hIMC: CValuesRef<*>?, dwAction: UInt, dwIndex: UInt, dwValue: UInt): Int = memScoped { Notify(hIMC?.getPointer(this), dwAction, dwIndex, dwValue) }
    fun Select(hIMC: CPointer<*>?, fSelect: Int): Int = checkHresult(abiIActiveIME_11(ptr, hIMC, fSelect))
    fun Select(hIMC: CValuesRef<*>?, fSelect: Int): Int = memScoped { Select(hIMC?.getPointer(this), fSelect) }
    fun SetCompositionString(hIMC: CPointer<*>?, dwIndex: UInt, pComp: CPointer<*>?, dwCompLen: UInt, pRead: CPointer<*>?, dwReadLen: UInt): Int = checkHresult(abiIActiveIME_12(ptr, hIMC, dwIndex, pComp, dwCompLen, pRead, dwReadLen))
    fun SetCompositionString(hIMC: CValuesRef<*>?, dwIndex: UInt, pComp: CValuesRef<*>?, dwCompLen: UInt, pRead: CValuesRef<*>?, dwReadLen: UInt): Int = memScoped { SetCompositionString(hIMC?.getPointer(this), dwIndex, pComp?.getPointer(this), dwCompLen, pRead?.getPointer(this), dwReadLen) }
    fun ToAsciiEx(uVirKey: UInt, uScanCode: UInt, pbKeyState: CPointer<*>?, fuState: UInt, hIMC: CPointer<*>?, pdwTransBuf: CPointer<*>?, puSize: CPointer<*>?): Int = checkHresult(abiIActiveIME_13(ptr, uVirKey, uScanCode, pbKeyState, fuState, hIMC, pdwTransBuf, puSize))
    fun ToAsciiEx(uVirKey: UInt, uScanCode: UInt, pbKeyState: CValuesRef<*>?, fuState: UInt, hIMC: CValuesRef<*>?, pdwTransBuf: CValuesRef<*>?, puSize: CValuesRef<*>?): Int = memScoped { ToAsciiEx(uVirKey, uScanCode, pbKeyState?.getPointer(this), fuState, hIMC?.getPointer(this), pdwTransBuf?.getPointer(this), puSize?.getPointer(this)) }
    fun RegisterWord(szReading: CPointer<*>?, dwStyle: UInt, szString: CPointer<*>?): Int = checkHresult(abiIActiveIME_14(ptr, szReading, dwStyle, szString))
    fun RegisterWord(szReading: CValuesRef<*>?, dwStyle: UInt, szString: CValuesRef<*>?): Int = memScoped { RegisterWord(szReading?.getPointer(this), dwStyle, szString?.getPointer(this)) }
    fun UnregisterWord(szReading: CPointer<*>?, dwStyle: UInt, szString: CPointer<*>?): Int = checkHresult(abiIActiveIME_15(ptr, szReading, dwStyle, szString))
    fun UnregisterWord(szReading: CValuesRef<*>?, dwStyle: UInt, szString: CValuesRef<*>?): Int = memScoped { UnregisterWord(szReading?.getPointer(this), dwStyle, szString?.getPointer(this)) }
    fun GetRegisterWordStyle(nItem: UInt, pStyleBuf: CPointer<*>?, puBufSize: CPointer<*>?): Int = checkHresult(abiIActiveIME_16(ptr, nItem, pStyleBuf, puBufSize))
    fun GetRegisterWordStyle(nItem: UInt, pStyleBuf: CValuesRef<*>?, puBufSize: CValuesRef<*>?): Int = memScoped { GetRegisterWordStyle(nItem, pStyleBuf?.getPointer(this), puBufSize?.getPointer(this)) }
    fun EnumRegisterWord(szReading: CPointer<*>?, dwStyle: UInt, szRegister: CPointer<*>?, pData: CPointer<*>?, ppEnum: CPointer<*>?): Int = checkHresult(abiIActiveIME_17(ptr, szReading, dwStyle, szRegister, pData, ppEnum))
    fun EnumRegisterWord(szReading: CValuesRef<*>?, dwStyle: UInt, szRegister: CValuesRef<*>?, pData: CValuesRef<*>?, ppEnum: CValuesRef<*>?): Int = memScoped { EnumRegisterWord(szReading?.getPointer(this), dwStyle, szRegister?.getPointer(this), pData?.getPointer(this), ppEnum?.getPointer(this)) }
    fun GetCodePageA(uCodePage: CPointer<*>?): Int = checkHresult(abiIActiveIME_18(ptr, uCodePage))
    fun GetCodePageA(uCodePage: CValuesRef<*>?): Int = memScoped { GetCodePageA(uCodePage?.getPointer(this)) }
    fun GetLangId(plid: CPointer<*>?): Int = checkHresult(abiIActiveIME_19(ptr, plid))
    fun GetLangId(plid: CValuesRef<*>?): Int = memScoped { GetLangId(plid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6fe20962u, 0xd077u, 0x11d0u, 0x8fe700aa006bcc59uL)
    }
}

interface IActiveIMEImpl {
    fun Inquire(dwSystemInfoFlags: UInt, pIMEInfo: COpaquePointer?, szWndClass: COpaquePointer?, pdwPrivate: COpaquePointer?): Int
    fun ConversionList(hIMC: COpaquePointer?, szSource: COpaquePointer?, uFlag: UInt, uBufLen: UInt, pDest: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun Configure(hKL: COpaquePointer?, hWnd: COpaquePointer?, dwMode: UInt, pRegisterWord: COpaquePointer?): Int
    fun Destroy(uReserved: UInt): Int
    fun Escape(hIMC: COpaquePointer?, uEscape: UInt, pData: COpaquePointer?, plResult: COpaquePointer?): Int
    fun SetActiveContext(hIMC: COpaquePointer?, fFlag: Int): Int
    fun ProcessKey(hIMC: COpaquePointer?, uVirKey: UInt, lParam: UInt, pbKeyState: COpaquePointer?): Int
    fun Notify(hIMC: COpaquePointer?, dwAction: UInt, dwIndex: UInt, dwValue: UInt): Int
    fun Select(hIMC: COpaquePointer?, fSelect: Int): Int
    fun SetCompositionString(hIMC: COpaquePointer?, dwIndex: UInt, pComp: COpaquePointer?, dwCompLen: UInt, pRead: COpaquePointer?, dwReadLen: UInt): Int
    fun ToAsciiEx(uVirKey: UInt, uScanCode: UInt, pbKeyState: COpaquePointer?, fuState: UInt, hIMC: COpaquePointer?, pdwTransBuf: COpaquePointer?, puSize: COpaquePointer?): Int
    fun RegisterWord(szReading: COpaquePointer?, dwStyle: UInt, szString: COpaquePointer?): Int
    fun UnregisterWord(szReading: COpaquePointer?, dwStyle: UInt, szString: COpaquePointer?): Int
    fun GetRegisterWordStyle(nItem: UInt, pStyleBuf: COpaquePointer?, puBufSize: COpaquePointer?): Int
    fun EnumRegisterWord(szReading: COpaquePointer?, dwStyle: UInt, szRegister: COpaquePointer?, pData: COpaquePointer?, ppEnum: COpaquePointer?): Int
    fun GetCodePageA(uCodePage: COpaquePointer?): Int
    fun GetLangId(plid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6fe20962u, 0xd077u, 0x11d0u, 0x8fe700aa006bcc59uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6fe20962u, 0xd077u, 0x11d0u, 0x8fe700aa006bcc59uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMEImpl).Inquire(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IActiveIMEImpl).ConversionList(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMEImpl).Configure(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IActiveIMEImpl).Destroy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMEImpl).Escape(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IActiveIMEImpl).SetActiveContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMEImpl).ProcessKey(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt -> implemented(self) { (it as IActiveIMEImpl).Notify(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IActiveIMEImpl).Select(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IActiveIMEImpl).SetCompositionString(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IActiveIMEImpl).ToAsciiEx(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMEImpl).RegisterWord(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMEImpl).UnregisterWord(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMEImpl).GetRegisterWordStyle(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMEImpl).EnumRegisterWord(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIMEImpl).GetCodePageA(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIMEImpl).GetLangId(a0) } },
            ))
        }
    }
}

private fun abiIActiveIME2_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIActiveIME2_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IActiveIME2(ptr: COpaquePointer) : IActiveIME(ptr) {
    fun Sleep(): Int = checkHresult(abiIActiveIME2_20(ptr))
    fun Unsleep(fDead: Int): Int = checkHresult(abiIActiveIME2_21(ptr, fDead))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1c4bf0eu, 0x2d53u, 0x11d2u, 0x93e10060b067b86euL)
    }
}

interface IActiveIME2Impl : IActiveIMEImpl {
    fun Sleep(): Int
    fun Unsleep(fDead: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1c4bf0eu, 0x2d53u, 0x11d2u, 0x93e10060b067b86euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe1c4bf0eu, 0x2d53u, 0x11d2u, 0x93e10060b067b86euL), guidOf(0x6fe20962u, 0xd077u, 0x11d0u, 0x8fe700aa006bcc59uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveIME2Impl).Inquire(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IActiveIME2Impl).ConversionList(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveIME2Impl).Configure(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IActiveIME2Impl).Destroy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveIME2Impl).Escape(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IActiveIME2Impl).SetActiveContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveIME2Impl).ProcessKey(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt -> implemented(self) { (it as IActiveIME2Impl).Notify(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IActiveIME2Impl).Select(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IActiveIME2Impl).SetCompositionString(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IActiveIME2Impl).ToAsciiEx(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IActiveIME2Impl).RegisterWord(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IActiveIME2Impl).UnregisterWord(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveIME2Impl).GetRegisterWordStyle(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveIME2Impl).EnumRegisterWord(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIME2Impl).GetCodePageA(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIME2Impl).GetLangId(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveIME2Impl).Sleep() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IActiveIME2Impl).Unsleep(a0) } },
            ))
        }
    }
}

private fun abiIActiveIMMApp_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActiveIMMApp_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIActiveIMMApp_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIActiveIMMApp_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveIMMApp_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveIMMApp_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5))

private fun abiIActiveIMMApp_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5))

private fun abiIActiveIMMApp_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIActiveIMMApp_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIActiveIMMApp_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiIActiveIMMApp_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiIActiveIMMApp_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActiveIMMApp_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActiveIMMApp_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIActiveIMMApp_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMApp_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMApp_19(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiIActiveIMMApp_20(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiIActiveIMMApp_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMApp_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMApp_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4.toInt(), address(a5), address(a6))

private fun abiIActiveIMMApp_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4.toInt(), address(a5), address(a6))

private fun abiIActiveIMMApp_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActiveIMMApp_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMApp_27(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIActiveIMMApp_28(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIActiveIMMApp_29(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiIActiveIMMApp_30(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiIActiveIMMApp_31(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIActiveIMMApp_32(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIActiveIMMApp_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveIMMApp_34(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIActiveIMMApp_35(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIActiveIMMApp_36(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIActiveIMMApp_37(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMApp_38(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMApp_39(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActiveIMMApp_40(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActiveIMMApp_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveIMMApp_42(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: ULong, a3: Long): Int = method(self, 42).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toLong(), a3)

private fun abiIActiveIMMApp_43(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: ULong, a3: Long): Int = method(self, 43).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toLong(), a3)

private fun abiIActiveIMMApp_44(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt())

private fun abiIActiveIMMApp_45(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIActiveIMMApp_46(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIActiveIMMApp_47(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMApp_48(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMApp_49(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMApp_50(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMApp_51(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt): Int = method(self, 51).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt())

private fun abiIActiveIMMApp_52(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt): Int = method(self, 52).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt())

private fun abiIActiveIMMApp_53(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMApp_54(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 54).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiIActiveIMMApp_55(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 55).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIActiveIMMApp_56(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMApp_57(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 57).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIActiveIMMApp_58(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIActiveIMMApp_59(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIActiveIMMApp_60(self: COpaquePointer?, a0: Int): Int = method(self, 60).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIActiveIMMApp_61(self: COpaquePointer?): Int = method(self, 61).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIActiveIMMApp_62(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: ULong, a3: Long, a4: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toLong(), a3, address(a4))

private fun abiIActiveIMMApp_63(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 63).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIActiveIMMApp_64(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMApp_65(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMApp_66(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 66).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIActiveIMMApp_67(self: COpaquePointer?, a0: UInt): Int = method(self, 67).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIActiveIMMApp_68(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4), a5.toInt(), address(a6))

private fun abiIActiveIMMApp_69(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4), a5.toInt(), address(a6))

private fun abiIActiveIMMApp_70(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 70).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IActiveIMMApp(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AssociateContext(hWnd: CPointer<*>?, hIME: CPointer<*>?, phPrev: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_3(ptr, hWnd, hIME, phPrev))
    fun AssociateContext(hWnd: CValuesRef<*>?, hIME: CValuesRef<*>?, phPrev: CValuesRef<*>?): Int = memScoped { AssociateContext(hWnd?.getPointer(this), hIME?.getPointer(this), phPrev?.getPointer(this)) }
    fun ConfigureIMEA(hKL: CPointer<*>?, hWnd: CPointer<*>?, dwMode: UInt, pData: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_4(ptr, hKL, hWnd, dwMode, pData))
    fun ConfigureIMEA(hKL: CValuesRef<*>?, hWnd: CValuesRef<*>?, dwMode: UInt, pData: CValuesRef<*>?): Int = memScoped { ConfigureIMEA(hKL?.getPointer(this), hWnd?.getPointer(this), dwMode, pData?.getPointer(this)) }
    fun ConfigureIMEW(hKL: CPointer<*>?, hWnd: CPointer<*>?, dwMode: UInt, pData: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_5(ptr, hKL, hWnd, dwMode, pData))
    fun ConfigureIMEW(hKL: CValuesRef<*>?, hWnd: CValuesRef<*>?, dwMode: UInt, pData: CValuesRef<*>?): Int = memScoped { ConfigureIMEW(hKL?.getPointer(this), hWnd?.getPointer(this), dwMode, pData?.getPointer(this)) }
    fun CreateContext(phIMC: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_6(ptr, phIMC))
    fun CreateContext(phIMC: CValuesRef<*>?): Int = memScoped { CreateContext(phIMC?.getPointer(this)) }
    fun DestroyContext(hIME: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_7(ptr, hIME))
    fun DestroyContext(hIME: CValuesRef<*>?): Int = memScoped { DestroyContext(hIME?.getPointer(this)) }
    fun EnumRegisterWordA(hKL: CPointer<*>?, szReading: CPointer<*>?, dwStyle: UInt, szRegister: CPointer<*>?, pData: CPointer<*>?, pEnum: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_8(ptr, hKL, szReading, dwStyle, szRegister, pData, pEnum))
    fun EnumRegisterWordA(hKL: CValuesRef<*>?, szReading: CValuesRef<*>?, dwStyle: UInt, szRegister: CValuesRef<*>?, pData: CValuesRef<*>?, pEnum: CValuesRef<*>?): Int = memScoped { EnumRegisterWordA(hKL?.getPointer(this), szReading?.getPointer(this), dwStyle, szRegister?.getPointer(this), pData?.getPointer(this), pEnum?.getPointer(this)) }
    fun EnumRegisterWordW(hKL: CPointer<*>?, szReading: CPointer<*>?, dwStyle: UInt, szRegister: CPointer<*>?, pData: CPointer<*>?, pEnum: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_9(ptr, hKL, szReading, dwStyle, szRegister, pData, pEnum))
    fun EnumRegisterWordW(hKL: CValuesRef<*>?, szReading: CValuesRef<*>?, dwStyle: UInt, szRegister: CValuesRef<*>?, pData: CValuesRef<*>?, pEnum: CValuesRef<*>?): Int = memScoped { EnumRegisterWordW(hKL?.getPointer(this), szReading?.getPointer(this), dwStyle, szRegister?.getPointer(this), pData?.getPointer(this), pEnum?.getPointer(this)) }
    fun EscapeA(hKL: CPointer<*>?, hIMC: CPointer<*>?, uEscape: UInt, pData: CPointer<*>?, plResult: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_10(ptr, hKL, hIMC, uEscape, pData, plResult))
    fun EscapeA(hKL: CValuesRef<*>?, hIMC: CValuesRef<*>?, uEscape: UInt, pData: CValuesRef<*>?, plResult: CValuesRef<*>?): Int = memScoped { EscapeA(hKL?.getPointer(this), hIMC?.getPointer(this), uEscape, pData?.getPointer(this), plResult?.getPointer(this)) }
    fun EscapeW(hKL: CPointer<*>?, hIMC: CPointer<*>?, uEscape: UInt, pData: CPointer<*>?, plResult: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_11(ptr, hKL, hIMC, uEscape, pData, plResult))
    fun EscapeW(hKL: CValuesRef<*>?, hIMC: CValuesRef<*>?, uEscape: UInt, pData: CValuesRef<*>?, plResult: CValuesRef<*>?): Int = memScoped { EscapeW(hKL?.getPointer(this), hIMC?.getPointer(this), uEscape, pData?.getPointer(this), plResult?.getPointer(this)) }
    fun GetCandidateListA(hIMC: CPointer<*>?, dwIndex: UInt, uBufLen: UInt, pCandList: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_12(ptr, hIMC, dwIndex, uBufLen, pCandList, puCopied))
    fun GetCandidateListA(hIMC: CValuesRef<*>?, dwIndex: UInt, uBufLen: UInt, pCandList: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetCandidateListA(hIMC?.getPointer(this), dwIndex, uBufLen, pCandList?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetCandidateListW(hIMC: CPointer<*>?, dwIndex: UInt, uBufLen: UInt, pCandList: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_13(ptr, hIMC, dwIndex, uBufLen, pCandList, puCopied))
    fun GetCandidateListW(hIMC: CValuesRef<*>?, dwIndex: UInt, uBufLen: UInt, pCandList: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetCandidateListW(hIMC?.getPointer(this), dwIndex, uBufLen, pCandList?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetCandidateListCountA(hIMC: CPointer<*>?, pdwListSize: CPointer<*>?, pdwBufLen: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_14(ptr, hIMC, pdwListSize, pdwBufLen))
    fun GetCandidateListCountA(hIMC: CValuesRef<*>?, pdwListSize: CValuesRef<*>?, pdwBufLen: CValuesRef<*>?): Int = memScoped { GetCandidateListCountA(hIMC?.getPointer(this), pdwListSize?.getPointer(this), pdwBufLen?.getPointer(this)) }
    fun GetCandidateListCountW(hIMC: CPointer<*>?, pdwListSize: CPointer<*>?, pdwBufLen: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_15(ptr, hIMC, pdwListSize, pdwBufLen))
    fun GetCandidateListCountW(hIMC: CValuesRef<*>?, pdwListSize: CValuesRef<*>?, pdwBufLen: CValuesRef<*>?): Int = memScoped { GetCandidateListCountW(hIMC?.getPointer(this), pdwListSize?.getPointer(this), pdwBufLen?.getPointer(this)) }
    fun GetCandidateWindow(hIMC: CPointer<*>?, dwIndex: UInt, pCandidate: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_16(ptr, hIMC, dwIndex, pCandidate))
    fun GetCandidateWindow(hIMC: CValuesRef<*>?, dwIndex: UInt, pCandidate: CValuesRef<*>?): Int = memScoped { GetCandidateWindow(hIMC?.getPointer(this), dwIndex, pCandidate?.getPointer(this)) }
    fun GetCompositionFontA(hIMC: CPointer<*>?, plf: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_17(ptr, hIMC, plf))
    fun GetCompositionFontA(hIMC: CValuesRef<*>?, plf: CValuesRef<*>?): Int = memScoped { GetCompositionFontA(hIMC?.getPointer(this), plf?.getPointer(this)) }
    fun GetCompositionFontW(hIMC: CPointer<*>?, plf: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_18(ptr, hIMC, plf))
    fun GetCompositionFontW(hIMC: CValuesRef<*>?, plf: CValuesRef<*>?): Int = memScoped { GetCompositionFontW(hIMC?.getPointer(this), plf?.getPointer(this)) }
    fun GetCompositionStringA(hIMC: CPointer<*>?, dwIndex: UInt, dwBufLen: UInt, plCopied: CPointer<*>?, pBuf: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_19(ptr, hIMC, dwIndex, dwBufLen, plCopied, pBuf))
    fun GetCompositionStringA(hIMC: CValuesRef<*>?, dwIndex: UInt, dwBufLen: UInt, plCopied: CValuesRef<*>?, pBuf: CValuesRef<*>?): Int = memScoped { GetCompositionStringA(hIMC?.getPointer(this), dwIndex, dwBufLen, plCopied?.getPointer(this), pBuf?.getPointer(this)) }
    fun GetCompositionStringW(hIMC: CPointer<*>?, dwIndex: UInt, dwBufLen: UInt, plCopied: CPointer<*>?, pBuf: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_20(ptr, hIMC, dwIndex, dwBufLen, plCopied, pBuf))
    fun GetCompositionStringW(hIMC: CValuesRef<*>?, dwIndex: UInt, dwBufLen: UInt, plCopied: CValuesRef<*>?, pBuf: CValuesRef<*>?): Int = memScoped { GetCompositionStringW(hIMC?.getPointer(this), dwIndex, dwBufLen, plCopied?.getPointer(this), pBuf?.getPointer(this)) }
    fun GetCompositionWindow(hIMC: CPointer<*>?, pCompForm: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_21(ptr, hIMC, pCompForm))
    fun GetCompositionWindow(hIMC: CValuesRef<*>?, pCompForm: CValuesRef<*>?): Int = memScoped { GetCompositionWindow(hIMC?.getPointer(this), pCompForm?.getPointer(this)) }
    fun GetContext(hWnd: CPointer<*>?, phIMC: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_22(ptr, hWnd, phIMC))
    fun GetContext(hWnd: CValuesRef<*>?, phIMC: CValuesRef<*>?): Int = memScoped { GetContext(hWnd?.getPointer(this), phIMC?.getPointer(this)) }
    fun GetConversionListA(hKL: CPointer<*>?, hIMC: CPointer<*>?, pSrc: CPointer<*>?, uBufLen: UInt, uFlag: UInt, pDst: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_23(ptr, hKL, hIMC, pSrc, uBufLen, uFlag, pDst, puCopied))
    fun GetConversionListA(hKL: CValuesRef<*>?, hIMC: CValuesRef<*>?, pSrc: CValuesRef<*>?, uBufLen: UInt, uFlag: UInt, pDst: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetConversionListA(hKL?.getPointer(this), hIMC?.getPointer(this), pSrc?.getPointer(this), uBufLen, uFlag, pDst?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetConversionListW(hKL: CPointer<*>?, hIMC: CPointer<*>?, pSrc: CPointer<*>?, uBufLen: UInt, uFlag: UInt, pDst: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_24(ptr, hKL, hIMC, pSrc, uBufLen, uFlag, pDst, puCopied))
    fun GetConversionListW(hKL: CValuesRef<*>?, hIMC: CValuesRef<*>?, pSrc: CValuesRef<*>?, uBufLen: UInt, uFlag: UInt, pDst: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetConversionListW(hKL?.getPointer(this), hIMC?.getPointer(this), pSrc?.getPointer(this), uBufLen, uFlag, pDst?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetConversionStatus(hIMC: CPointer<*>?, pfdwConversion: CPointer<*>?, pfdwSentence: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_25(ptr, hIMC, pfdwConversion, pfdwSentence))
    fun GetConversionStatus(hIMC: CValuesRef<*>?, pfdwConversion: CValuesRef<*>?, pfdwSentence: CValuesRef<*>?): Int = memScoped { GetConversionStatus(hIMC?.getPointer(this), pfdwConversion?.getPointer(this), pfdwSentence?.getPointer(this)) }
    fun GetDefaultIMEWnd(hWnd: CPointer<*>?, phDefWnd: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_26(ptr, hWnd, phDefWnd))
    fun GetDefaultIMEWnd(hWnd: CValuesRef<*>?, phDefWnd: CValuesRef<*>?): Int = memScoped { GetDefaultIMEWnd(hWnd?.getPointer(this), phDefWnd?.getPointer(this)) }
    fun GetDescriptionA(hKL: CPointer<*>?, uBufLen: UInt, szDescription: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_27(ptr, hKL, uBufLen, szDescription, puCopied))
    fun GetDescriptionA(hKL: CValuesRef<*>?, uBufLen: UInt, szDescription: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetDescriptionA(hKL?.getPointer(this), uBufLen, szDescription?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetDescriptionW(hKL: CPointer<*>?, uBufLen: UInt, szDescription: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_28(ptr, hKL, uBufLen, szDescription, puCopied))
    fun GetDescriptionW(hKL: CValuesRef<*>?, uBufLen: UInt, szDescription: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetDescriptionW(hKL?.getPointer(this), uBufLen, szDescription?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetGuideLineA(hIMC: CPointer<*>?, dwIndex: UInt, dwBufLen: UInt, pBuf: CPointer<*>?, pdwResult: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_29(ptr, hIMC, dwIndex, dwBufLen, pBuf, pdwResult))
    fun GetGuideLineA(hIMC: CValuesRef<*>?, dwIndex: UInt, dwBufLen: UInt, pBuf: CValuesRef<*>?, pdwResult: CValuesRef<*>?): Int = memScoped { GetGuideLineA(hIMC?.getPointer(this), dwIndex, dwBufLen, pBuf?.getPointer(this), pdwResult?.getPointer(this)) }
    fun GetGuideLineW(hIMC: CPointer<*>?, dwIndex: UInt, dwBufLen: UInt, pBuf: CPointer<*>?, pdwResult: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_30(ptr, hIMC, dwIndex, dwBufLen, pBuf, pdwResult))
    fun GetGuideLineW(hIMC: CValuesRef<*>?, dwIndex: UInt, dwBufLen: UInt, pBuf: CValuesRef<*>?, pdwResult: CValuesRef<*>?): Int = memScoped { GetGuideLineW(hIMC?.getPointer(this), dwIndex, dwBufLen, pBuf?.getPointer(this), pdwResult?.getPointer(this)) }
    fun GetIMEFileNameA(hKL: CPointer<*>?, uBufLen: UInt, szFileName: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_31(ptr, hKL, uBufLen, szFileName, puCopied))
    fun GetIMEFileNameA(hKL: CValuesRef<*>?, uBufLen: UInt, szFileName: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetIMEFileNameA(hKL?.getPointer(this), uBufLen, szFileName?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetIMEFileNameW(hKL: CPointer<*>?, uBufLen: UInt, szFileName: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_32(ptr, hKL, uBufLen, szFileName, puCopied))
    fun GetIMEFileNameW(hKL: CValuesRef<*>?, uBufLen: UInt, szFileName: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetIMEFileNameW(hKL?.getPointer(this), uBufLen, szFileName?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetOpenStatus(hIMC: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_33(ptr, hIMC))
    fun GetOpenStatus(hIMC: CValuesRef<*>?): Int = memScoped { GetOpenStatus(hIMC?.getPointer(this)) }
    fun GetProperty(hKL: CPointer<*>?, fdwIndex: UInt, pdwProperty: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_34(ptr, hKL, fdwIndex, pdwProperty))
    fun GetProperty(hKL: CValuesRef<*>?, fdwIndex: UInt, pdwProperty: CValuesRef<*>?): Int = memScoped { GetProperty(hKL?.getPointer(this), fdwIndex, pdwProperty?.getPointer(this)) }
    fun GetRegisterWordStyleA(hKL: CPointer<*>?, nItem: UInt, pStyleBuf: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_35(ptr, hKL, nItem, pStyleBuf, puCopied))
    fun GetRegisterWordStyleA(hKL: CValuesRef<*>?, nItem: UInt, pStyleBuf: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetRegisterWordStyleA(hKL?.getPointer(this), nItem, pStyleBuf?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetRegisterWordStyleW(hKL: CPointer<*>?, nItem: UInt, pStyleBuf: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_36(ptr, hKL, nItem, pStyleBuf, puCopied))
    fun GetRegisterWordStyleW(hKL: CValuesRef<*>?, nItem: UInt, pStyleBuf: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetRegisterWordStyleW(hKL?.getPointer(this), nItem, pStyleBuf?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetStatusWindowPos(hIMC: CPointer<*>?, pptPos: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_37(ptr, hIMC, pptPos))
    fun GetStatusWindowPos(hIMC: CValuesRef<*>?, pptPos: CValuesRef<*>?): Int = memScoped { GetStatusWindowPos(hIMC?.getPointer(this), pptPos?.getPointer(this)) }
    fun GetVirtualKey(hWnd: CPointer<*>?, puVirtualKey: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_38(ptr, hWnd, puVirtualKey))
    fun GetVirtualKey(hWnd: CValuesRef<*>?, puVirtualKey: CValuesRef<*>?): Int = memScoped { GetVirtualKey(hWnd?.getPointer(this), puVirtualKey?.getPointer(this)) }
    fun InstallIMEA(szIMEFileName: CPointer<*>?, szLayoutText: CPointer<*>?, phKL: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_39(ptr, szIMEFileName, szLayoutText, phKL))
    fun InstallIMEA(szIMEFileName: CValuesRef<*>?, szLayoutText: CValuesRef<*>?, phKL: CValuesRef<*>?): Int = memScoped { InstallIMEA(szIMEFileName?.getPointer(this), szLayoutText?.getPointer(this), phKL?.getPointer(this)) }
    fun InstallIMEW(szIMEFileName: CPointer<*>?, szLayoutText: CPointer<*>?, phKL: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_40(ptr, szIMEFileName, szLayoutText, phKL))
    fun InstallIMEW(szIMEFileName: CValuesRef<*>?, szLayoutText: CValuesRef<*>?, phKL: CValuesRef<*>?): Int = memScoped { InstallIMEW(szIMEFileName?.getPointer(this), szLayoutText?.getPointer(this), phKL?.getPointer(this)) }
    fun IsIME(hKL: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_41(ptr, hKL))
    fun IsIME(hKL: CValuesRef<*>?): Int = memScoped { IsIME(hKL?.getPointer(this)) }
    fun IsUIMessageA(hWndIME: CPointer<*>?, msg: UInt, wParam: ULong, lParam: Long): Int = checkHresult(abiIActiveIMMApp_42(ptr, hWndIME, msg, wParam, lParam))
    fun IsUIMessageA(hWndIME: CValuesRef<*>?, msg: UInt, wParam: ULong, lParam: Long): Int = memScoped { IsUIMessageA(hWndIME?.getPointer(this), msg, wParam, lParam) }
    fun IsUIMessageW(hWndIME: CPointer<*>?, msg: UInt, wParam: ULong, lParam: Long): Int = checkHresult(abiIActiveIMMApp_43(ptr, hWndIME, msg, wParam, lParam))
    fun IsUIMessageW(hWndIME: CValuesRef<*>?, msg: UInt, wParam: ULong, lParam: Long): Int = memScoped { IsUIMessageW(hWndIME?.getPointer(this), msg, wParam, lParam) }
    fun NotifyIME(hIMC: CPointer<*>?, dwAction: UInt, dwIndex: UInt, dwValue: UInt): Int = checkHresult(abiIActiveIMMApp_44(ptr, hIMC, dwAction, dwIndex, dwValue))
    fun NotifyIME(hIMC: CValuesRef<*>?, dwAction: UInt, dwIndex: UInt, dwValue: UInt): Int = memScoped { NotifyIME(hIMC?.getPointer(this), dwAction, dwIndex, dwValue) }
    fun RegisterWordA(hKL: CPointer<*>?, szReading: CPointer<*>?, dwStyle: UInt, szRegister: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_45(ptr, hKL, szReading, dwStyle, szRegister))
    fun RegisterWordA(hKL: CValuesRef<*>?, szReading: CValuesRef<*>?, dwStyle: UInt, szRegister: CValuesRef<*>?): Int = memScoped { RegisterWordA(hKL?.getPointer(this), szReading?.getPointer(this), dwStyle, szRegister?.getPointer(this)) }
    fun RegisterWordW(hKL: CPointer<*>?, szReading: CPointer<*>?, dwStyle: UInt, szRegister: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_46(ptr, hKL, szReading, dwStyle, szRegister))
    fun RegisterWordW(hKL: CValuesRef<*>?, szReading: CValuesRef<*>?, dwStyle: UInt, szRegister: CValuesRef<*>?): Int = memScoped { RegisterWordW(hKL?.getPointer(this), szReading?.getPointer(this), dwStyle, szRegister?.getPointer(this)) }
    fun ReleaseContext(hWnd: CPointer<*>?, hIMC: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_47(ptr, hWnd, hIMC))
    fun ReleaseContext(hWnd: CValuesRef<*>?, hIMC: CValuesRef<*>?): Int = memScoped { ReleaseContext(hWnd?.getPointer(this), hIMC?.getPointer(this)) }
    fun SetCandidateWindow(hIMC: CPointer<*>?, pCandidate: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_48(ptr, hIMC, pCandidate))
    fun SetCandidateWindow(hIMC: CValuesRef<*>?, pCandidate: CValuesRef<*>?): Int = memScoped { SetCandidateWindow(hIMC?.getPointer(this), pCandidate?.getPointer(this)) }
    fun SetCompositionFontA(hIMC: CPointer<*>?, plf: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_49(ptr, hIMC, plf))
    fun SetCompositionFontA(hIMC: CValuesRef<*>?, plf: CValuesRef<*>?): Int = memScoped { SetCompositionFontA(hIMC?.getPointer(this), plf?.getPointer(this)) }
    fun SetCompositionFontW(hIMC: CPointer<*>?, plf: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_50(ptr, hIMC, plf))
    fun SetCompositionFontW(hIMC: CValuesRef<*>?, plf: CValuesRef<*>?): Int = memScoped { SetCompositionFontW(hIMC?.getPointer(this), plf?.getPointer(this)) }
    fun SetCompositionStringA(hIMC: CPointer<*>?, dwIndex: UInt, pComp: CPointer<*>?, dwCompLen: UInt, pRead: CPointer<*>?, dwReadLen: UInt): Int = checkHresult(abiIActiveIMMApp_51(ptr, hIMC, dwIndex, pComp, dwCompLen, pRead, dwReadLen))
    fun SetCompositionStringA(hIMC: CValuesRef<*>?, dwIndex: UInt, pComp: CValuesRef<*>?, dwCompLen: UInt, pRead: CValuesRef<*>?, dwReadLen: UInt): Int = memScoped { SetCompositionStringA(hIMC?.getPointer(this), dwIndex, pComp?.getPointer(this), dwCompLen, pRead?.getPointer(this), dwReadLen) }
    fun SetCompositionStringW(hIMC: CPointer<*>?, dwIndex: UInt, pComp: CPointer<*>?, dwCompLen: UInt, pRead: CPointer<*>?, dwReadLen: UInt): Int = checkHresult(abiIActiveIMMApp_52(ptr, hIMC, dwIndex, pComp, dwCompLen, pRead, dwReadLen))
    fun SetCompositionStringW(hIMC: CValuesRef<*>?, dwIndex: UInt, pComp: CValuesRef<*>?, dwCompLen: UInt, pRead: CValuesRef<*>?, dwReadLen: UInt): Int = memScoped { SetCompositionStringW(hIMC?.getPointer(this), dwIndex, pComp?.getPointer(this), dwCompLen, pRead?.getPointer(this), dwReadLen) }
    fun SetCompositionWindow(hIMC: CPointer<*>?, pCompForm: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_53(ptr, hIMC, pCompForm))
    fun SetCompositionWindow(hIMC: CValuesRef<*>?, pCompForm: CValuesRef<*>?): Int = memScoped { SetCompositionWindow(hIMC?.getPointer(this), pCompForm?.getPointer(this)) }
    fun SetConversionStatus(hIMC: CPointer<*>?, fdwConversion: UInt, fdwSentence: UInt): Int = checkHresult(abiIActiveIMMApp_54(ptr, hIMC, fdwConversion, fdwSentence))
    fun SetConversionStatus(hIMC: CValuesRef<*>?, fdwConversion: UInt, fdwSentence: UInt): Int = memScoped { SetConversionStatus(hIMC?.getPointer(this), fdwConversion, fdwSentence) }
    fun SetOpenStatus(hIMC: CPointer<*>?, fOpen: Int): Int = checkHresult(abiIActiveIMMApp_55(ptr, hIMC, fOpen))
    fun SetOpenStatus(hIMC: CValuesRef<*>?, fOpen: Int): Int = memScoped { SetOpenStatus(hIMC?.getPointer(this), fOpen) }
    fun SetStatusWindowPos(hIMC: CPointer<*>?, pptPos: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_56(ptr, hIMC, pptPos))
    fun SetStatusWindowPos(hIMC: CValuesRef<*>?, pptPos: CValuesRef<*>?): Int = memScoped { SetStatusWindowPos(hIMC?.getPointer(this), pptPos?.getPointer(this)) }
    fun SimulateHotKey(hWnd: CPointer<*>?, dwHotKeyID: UInt): Int = checkHresult(abiIActiveIMMApp_57(ptr, hWnd, dwHotKeyID))
    fun SimulateHotKey(hWnd: CValuesRef<*>?, dwHotKeyID: UInt): Int = memScoped { SimulateHotKey(hWnd?.getPointer(this), dwHotKeyID) }
    fun UnregisterWordA(hKL: CPointer<*>?, szReading: CPointer<*>?, dwStyle: UInt, szUnregister: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_58(ptr, hKL, szReading, dwStyle, szUnregister))
    fun UnregisterWordA(hKL: CValuesRef<*>?, szReading: CValuesRef<*>?, dwStyle: UInt, szUnregister: CValuesRef<*>?): Int = memScoped { UnregisterWordA(hKL?.getPointer(this), szReading?.getPointer(this), dwStyle, szUnregister?.getPointer(this)) }
    fun UnregisterWordW(hKL: CPointer<*>?, szReading: CPointer<*>?, dwStyle: UInt, szUnregister: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_59(ptr, hKL, szReading, dwStyle, szUnregister))
    fun UnregisterWordW(hKL: CValuesRef<*>?, szReading: CValuesRef<*>?, dwStyle: UInt, szUnregister: CValuesRef<*>?): Int = memScoped { UnregisterWordW(hKL?.getPointer(this), szReading?.getPointer(this), dwStyle, szUnregister?.getPointer(this)) }
    fun Activate(fRestoreLayout: Int): Int = checkHresult(abiIActiveIMMApp_60(ptr, fRestoreLayout))
    fun Deactivate(): Int = checkHresult(abiIActiveIMMApp_61(ptr))
    fun OnDefWindowProc(hWnd: CPointer<*>?, Msg: UInt, wParam: ULong, lParam: Long, plResult: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_62(ptr, hWnd, Msg, wParam, lParam, plResult))
    fun OnDefWindowProc(hWnd: CValuesRef<*>?, Msg: UInt, wParam: ULong, lParam: Long, plResult: CValuesRef<*>?): Int = memScoped { OnDefWindowProc(hWnd?.getPointer(this), Msg, wParam, lParam, plResult?.getPointer(this)) }
    fun FilterClientWindows(aaClassList: CPointer<*>?, uSize: UInt): Int = checkHresult(abiIActiveIMMApp_63(ptr, aaClassList, uSize))
    fun FilterClientWindows(aaClassList: CValuesRef<*>?, uSize: UInt): Int = memScoped { FilterClientWindows(aaClassList?.getPointer(this), uSize) }
    fun GetCodePageA(hKL: CPointer<*>?, uCodePage: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_64(ptr, hKL, uCodePage))
    fun GetCodePageA(hKL: CValuesRef<*>?, uCodePage: CValuesRef<*>?): Int = memScoped { GetCodePageA(hKL?.getPointer(this), uCodePage?.getPointer(this)) }
    fun GetLangId(hKL: CPointer<*>?, plid: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_65(ptr, hKL, plid))
    fun GetLangId(hKL: CValuesRef<*>?, plid: CValuesRef<*>?): Int = memScoped { GetLangId(hKL?.getPointer(this), plid?.getPointer(this)) }
    fun AssociateContextEx(hWnd: CPointer<*>?, hIMC: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIActiveIMMApp_66(ptr, hWnd, hIMC, dwFlags))
    fun AssociateContextEx(hWnd: CValuesRef<*>?, hIMC: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { AssociateContextEx(hWnd?.getPointer(this), hIMC?.getPointer(this), dwFlags) }
    fun DisableIME(idThread: UInt): Int = checkHresult(abiIActiveIMMApp_67(ptr, idThread))
    fun GetImeMenuItemsA(hIMC: CPointer<*>?, dwFlags: UInt, dwType: UInt, pImeParentMenu: CPointer<*>?, pImeMenu: CPointer<*>?, dwSize: UInt, pdwResult: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_68(ptr, hIMC, dwFlags, dwType, pImeParentMenu, pImeMenu, dwSize, pdwResult))
    fun GetImeMenuItemsA(hIMC: CValuesRef<*>?, dwFlags: UInt, dwType: UInt, pImeParentMenu: CValuesRef<*>?, pImeMenu: CValuesRef<*>?, dwSize: UInt, pdwResult: CValuesRef<*>?): Int = memScoped { GetImeMenuItemsA(hIMC?.getPointer(this), dwFlags, dwType, pImeParentMenu?.getPointer(this), pImeMenu?.getPointer(this), dwSize, pdwResult?.getPointer(this)) }
    fun GetImeMenuItemsW(hIMC: CPointer<*>?, dwFlags: UInt, dwType: UInt, pImeParentMenu: CPointer<*>?, pImeMenu: CPointer<*>?, dwSize: UInt, pdwResult: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_69(ptr, hIMC, dwFlags, dwType, pImeParentMenu, pImeMenu, dwSize, pdwResult))
    fun GetImeMenuItemsW(hIMC: CValuesRef<*>?, dwFlags: UInt, dwType: UInt, pImeParentMenu: CValuesRef<*>?, pImeMenu: CValuesRef<*>?, dwSize: UInt, pdwResult: CValuesRef<*>?): Int = memScoped { GetImeMenuItemsW(hIMC?.getPointer(this), dwFlags, dwType, pImeParentMenu?.getPointer(this), pImeMenu?.getPointer(this), dwSize, pdwResult?.getPointer(this)) }
    fun EnumInputContext(idThread: UInt, ppEnum: CPointer<*>?): Int = checkHresult(abiIActiveIMMApp_70(ptr, idThread, ppEnum))
    fun EnumInputContext(idThread: UInt, ppEnum: CValuesRef<*>?): Int = memScoped { EnumInputContext(idThread, ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c0e040u, 0x62d1u, 0x11d1u, 0x93260060b067b86euL)
    }
}

interface IActiveIMMAppImpl {
    fun AssociateContext(hWnd: COpaquePointer?, hIME: COpaquePointer?, phPrev: COpaquePointer?): Int
    fun ConfigureIMEA(hKL: COpaquePointer?, hWnd: COpaquePointer?, dwMode: UInt, pData: COpaquePointer?): Int
    fun ConfigureIMEW(hKL: COpaquePointer?, hWnd: COpaquePointer?, dwMode: UInt, pData: COpaquePointer?): Int
    fun CreateContext(phIMC: COpaquePointer?): Int
    fun DestroyContext(hIME: COpaquePointer?): Int
    fun EnumRegisterWordA(hKL: COpaquePointer?, szReading: COpaquePointer?, dwStyle: UInt, szRegister: COpaquePointer?, pData: COpaquePointer?, pEnum: COpaquePointer?): Int
    fun EnumRegisterWordW(hKL: COpaquePointer?, szReading: COpaquePointer?, dwStyle: UInt, szRegister: COpaquePointer?, pData: COpaquePointer?, pEnum: COpaquePointer?): Int
    fun EscapeA(hKL: COpaquePointer?, hIMC: COpaquePointer?, uEscape: UInt, pData: COpaquePointer?, plResult: COpaquePointer?): Int
    fun EscapeW(hKL: COpaquePointer?, hIMC: COpaquePointer?, uEscape: UInt, pData: COpaquePointer?, plResult: COpaquePointer?): Int
    fun GetCandidateListA(hIMC: COpaquePointer?, dwIndex: UInt, uBufLen: UInt, pCandList: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetCandidateListW(hIMC: COpaquePointer?, dwIndex: UInt, uBufLen: UInt, pCandList: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetCandidateListCountA(hIMC: COpaquePointer?, pdwListSize: COpaquePointer?, pdwBufLen: COpaquePointer?): Int
    fun GetCandidateListCountW(hIMC: COpaquePointer?, pdwListSize: COpaquePointer?, pdwBufLen: COpaquePointer?): Int
    fun GetCandidateWindow(hIMC: COpaquePointer?, dwIndex: UInt, pCandidate: COpaquePointer?): Int
    fun GetCompositionFontA(hIMC: COpaquePointer?, plf: COpaquePointer?): Int
    fun GetCompositionFontW(hIMC: COpaquePointer?, plf: COpaquePointer?): Int
    fun GetCompositionStringA(hIMC: COpaquePointer?, dwIndex: UInt, dwBufLen: UInt, plCopied: COpaquePointer?, pBuf: COpaquePointer?): Int
    fun GetCompositionStringW(hIMC: COpaquePointer?, dwIndex: UInt, dwBufLen: UInt, plCopied: COpaquePointer?, pBuf: COpaquePointer?): Int
    fun GetCompositionWindow(hIMC: COpaquePointer?, pCompForm: COpaquePointer?): Int
    fun GetContext(hWnd: COpaquePointer?, phIMC: COpaquePointer?): Int
    fun GetConversionListA(hKL: COpaquePointer?, hIMC: COpaquePointer?, pSrc: COpaquePointer?, uBufLen: UInt, uFlag: UInt, pDst: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetConversionListW(hKL: COpaquePointer?, hIMC: COpaquePointer?, pSrc: COpaquePointer?, uBufLen: UInt, uFlag: UInt, pDst: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetConversionStatus(hIMC: COpaquePointer?, pfdwConversion: COpaquePointer?, pfdwSentence: COpaquePointer?): Int
    fun GetDefaultIMEWnd(hWnd: COpaquePointer?, phDefWnd: COpaquePointer?): Int
    fun GetDescriptionA(hKL: COpaquePointer?, uBufLen: UInt, szDescription: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetDescriptionW(hKL: COpaquePointer?, uBufLen: UInt, szDescription: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetGuideLineA(hIMC: COpaquePointer?, dwIndex: UInt, dwBufLen: UInt, pBuf: COpaquePointer?, pdwResult: COpaquePointer?): Int
    fun GetGuideLineW(hIMC: COpaquePointer?, dwIndex: UInt, dwBufLen: UInt, pBuf: COpaquePointer?, pdwResult: COpaquePointer?): Int
    fun GetIMEFileNameA(hKL: COpaquePointer?, uBufLen: UInt, szFileName: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetIMEFileNameW(hKL: COpaquePointer?, uBufLen: UInt, szFileName: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetOpenStatus(hIMC: COpaquePointer?): Int
    fun GetProperty(hKL: COpaquePointer?, fdwIndex: UInt, pdwProperty: COpaquePointer?): Int
    fun GetRegisterWordStyleA(hKL: COpaquePointer?, nItem: UInt, pStyleBuf: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetRegisterWordStyleW(hKL: COpaquePointer?, nItem: UInt, pStyleBuf: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetStatusWindowPos(hIMC: COpaquePointer?, pptPos: COpaquePointer?): Int
    fun GetVirtualKey(hWnd: COpaquePointer?, puVirtualKey: COpaquePointer?): Int
    fun InstallIMEA(szIMEFileName: COpaquePointer?, szLayoutText: COpaquePointer?, phKL: COpaquePointer?): Int
    fun InstallIMEW(szIMEFileName: COpaquePointer?, szLayoutText: COpaquePointer?, phKL: COpaquePointer?): Int
    fun IsIME(hKL: COpaquePointer?): Int
    fun IsUIMessageA(hWndIME: COpaquePointer?, msg: UInt, wParam: ULong, lParam: Long): Int
    fun IsUIMessageW(hWndIME: COpaquePointer?, msg: UInt, wParam: ULong, lParam: Long): Int
    fun NotifyIME(hIMC: COpaquePointer?, dwAction: UInt, dwIndex: UInt, dwValue: UInt): Int
    fun RegisterWordA(hKL: COpaquePointer?, szReading: COpaquePointer?, dwStyle: UInt, szRegister: COpaquePointer?): Int
    fun RegisterWordW(hKL: COpaquePointer?, szReading: COpaquePointer?, dwStyle: UInt, szRegister: COpaquePointer?): Int
    fun ReleaseContext(hWnd: COpaquePointer?, hIMC: COpaquePointer?): Int
    fun SetCandidateWindow(hIMC: COpaquePointer?, pCandidate: COpaquePointer?): Int
    fun SetCompositionFontA(hIMC: COpaquePointer?, plf: COpaquePointer?): Int
    fun SetCompositionFontW(hIMC: COpaquePointer?, plf: COpaquePointer?): Int
    fun SetCompositionStringA(hIMC: COpaquePointer?, dwIndex: UInt, pComp: COpaquePointer?, dwCompLen: UInt, pRead: COpaquePointer?, dwReadLen: UInt): Int
    fun SetCompositionStringW(hIMC: COpaquePointer?, dwIndex: UInt, pComp: COpaquePointer?, dwCompLen: UInt, pRead: COpaquePointer?, dwReadLen: UInt): Int
    fun SetCompositionWindow(hIMC: COpaquePointer?, pCompForm: COpaquePointer?): Int
    fun SetConversionStatus(hIMC: COpaquePointer?, fdwConversion: UInt, fdwSentence: UInt): Int
    fun SetOpenStatus(hIMC: COpaquePointer?, fOpen: Int): Int
    fun SetStatusWindowPos(hIMC: COpaquePointer?, pptPos: COpaquePointer?): Int
    fun SimulateHotKey(hWnd: COpaquePointer?, dwHotKeyID: UInt): Int
    fun UnregisterWordA(hKL: COpaquePointer?, szReading: COpaquePointer?, dwStyle: UInt, szUnregister: COpaquePointer?): Int
    fun UnregisterWordW(hKL: COpaquePointer?, szReading: COpaquePointer?, dwStyle: UInt, szUnregister: COpaquePointer?): Int
    fun Activate(fRestoreLayout: Int): Int
    fun Deactivate(): Int
    fun OnDefWindowProc(hWnd: COpaquePointer?, Msg: UInt, wParam: ULong, lParam: Long, plResult: COpaquePointer?): Int
    fun FilterClientWindows(aaClassList: COpaquePointer?, uSize: UInt): Int
    fun GetCodePageA(hKL: COpaquePointer?, uCodePage: COpaquePointer?): Int
    fun GetLangId(hKL: COpaquePointer?, plid: COpaquePointer?): Int
    fun AssociateContextEx(hWnd: COpaquePointer?, hIMC: COpaquePointer?, dwFlags: UInt): Int
    fun DisableIME(idThread: UInt): Int
    fun GetImeMenuItemsA(hIMC: COpaquePointer?, dwFlags: UInt, dwType: UInt, pImeParentMenu: COpaquePointer?, pImeMenu: COpaquePointer?, dwSize: UInt, pdwResult: COpaquePointer?): Int
    fun GetImeMenuItemsW(hIMC: COpaquePointer?, dwFlags: UInt, dwType: UInt, pImeParentMenu: COpaquePointer?, pImeMenu: COpaquePointer?, dwSize: UInt, pdwResult: COpaquePointer?): Int
    fun EnumInputContext(idThread: UInt, ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c0e040u, 0x62d1u, 0x11d1u, 0x93260060b067b86euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8c0e040u, 0x62d1u, 0x11d1u, 0x93260060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).AssociateContext(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).ConfigureIMEA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).ConfigureIMEW(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).CreateContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).DestroyContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).EnumRegisterWordA(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).EnumRegisterWordW(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).EscapeA(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).EscapeW(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetCandidateListA(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetCandidateListW(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetCandidateListCountA(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetCandidateListCountW(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetCandidateWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetCompositionFontA(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetCompositionFontW(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetCompositionStringA(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetCompositionStringW(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetCompositionWindow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetConversionListA(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetConversionListW(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetConversionStatus(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetDefaultIMEWnd(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetDescriptionA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetDescriptionW(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetGuideLineA(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetGuideLineW(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetIMEFileNameA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetIMEFileNameW(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetOpenStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetRegisterWordStyleA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetRegisterWordStyleW(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetStatusWindowPos(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetVirtualKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).InstallIMEA(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).InstallIMEW(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).IsIME(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: Long -> implemented(self) { (it as IActiveIMMAppImpl).IsUIMessageA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: Long -> implemented(self) { (it as IActiveIMMAppImpl).IsUIMessageW(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt -> implemented(self) { (it as IActiveIMMAppImpl).NotifyIME(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).RegisterWordA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).RegisterWordW(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).ReleaseContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).SetCandidateWindow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).SetCompositionFontA(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).SetCompositionFontW(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IActiveIMMAppImpl).SetCompositionStringA(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IActiveIMMAppImpl).SetCompositionStringW(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).SetCompositionWindow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IActiveIMMAppImpl).SetConversionStatus(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IActiveIMMAppImpl).SetOpenStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).SetStatusWindowPos(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IActiveIMMAppImpl).SimulateHotKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).UnregisterWordA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).UnregisterWordW(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IActiveIMMAppImpl).Activate(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).Deactivate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: Long, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).OnDefWindowProc(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IActiveIMMAppImpl).FilterClientWindows(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetCodePageA(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetLangId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IActiveIMMAppImpl).AssociateContextEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IActiveIMMAppImpl).DisableIME(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetImeMenuItemsA(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).GetImeMenuItemsW(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMAppImpl).EnumInputContext(a0, a1) } },
            ))
        }
    }
}

private fun abiIActiveIMMIME_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActiveIMMIME_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIActiveIMMIME_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIActiveIMMIME_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveIMMIME_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveIMMIME_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5))

private fun abiIActiveIMMIME_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5))

private fun abiIActiveIMMIME_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIActiveIMMIME_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIActiveIMMIME_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiIActiveIMMIME_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiIActiveIMMIME_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActiveIMMIME_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActiveIMMIME_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIActiveIMMIME_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_19(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiIActiveIMMIME_20(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiIActiveIMMIME_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4.toInt(), address(a5), address(a6))

private fun abiIActiveIMMIME_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4.toInt(), address(a5), address(a6))

private fun abiIActiveIMMIME_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActiveIMMIME_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_27(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIActiveIMMIME_28(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIActiveIMMIME_29(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiIActiveIMMIME_30(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiIActiveIMMIME_31(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIActiveIMMIME_32(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIActiveIMMIME_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveIMMIME_34(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIActiveIMMIME_35(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIActiveIMMIME_36(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIActiveIMMIME_37(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_38(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_39(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActiveIMMIME_40(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIActiveIMMIME_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveIMMIME_42(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: ULong, a3: Long): Int = method(self, 42).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toLong(), a3)

private fun abiIActiveIMMIME_43(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: ULong, a3: Long): Int = method(self, 43).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toLong(), a3)

private fun abiIActiveIMMIME_44(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt())

private fun abiIActiveIMMIME_45(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIActiveIMMIME_46(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIActiveIMMIME_47(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_48(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_49(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_50(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_51(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt): Int = method(self, 51).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt())

private fun abiIActiveIMMIME_52(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt): Int = method(self, 52).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt())

private fun abiIActiveIMMIME_53(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_54(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 54).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiIActiveIMMIME_55(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 55).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIActiveIMMIME_56(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_57(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 57).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIActiveIMMIME_58(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIActiveIMMIME_59(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIActiveIMMIME_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveIMMIME_61(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveIMMIME_63(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_64(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIActiveIMMIME_65(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveIMMIME_66(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_67(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveIMMIME_68(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIActiveIMMIME_69(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_70(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 70).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_71(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIActiveIMMIME_72(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 72).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIActiveIMMIME_73(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 73).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, a3, address(a4))

private fun abiIActiveIMMIME_74(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 74).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveIMMIME_75(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 75).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIActiveIMMIME_76(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_77(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIActiveIMMIME_78(self: COpaquePointer?, a0: UShort, a1: UByte, a2: UByte, a3: UInt, a4: UInt): Int = method(self, 78).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3.toInt(), a4.toInt())

private fun abiIActiveIMMIME_79(self: COpaquePointer?): Int = method(self, 79).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIActiveIMMIME_80(self: COpaquePointer?): Int = method(self, 80).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIActiveIMMIME_81(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 81).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIActiveIMMIME_82(self: COpaquePointer?, a0: UInt): Int = method(self, 82).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIActiveIMMIME_83(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 83).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4), a5.toInt(), address(a6))

private fun abiIActiveIMMIME_84(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 84).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4), a5.toInt(), address(a6))

private fun abiIActiveIMMIME_85(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 85).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIActiveIMMIME_86(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: Long, a3: CPointer<*>?): Int = method(self, 86).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2, address(a3))

private fun abiIActiveIMMIME_87(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong, a2: Long, a3: CPointer<*>?): Int = method(self, 87).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong(), a2, address(a3))

private fun abiIActiveIMMIME_88(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: ULong, a3: Long, a4: CPointer<*>?): Int = method(self, 88).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toLong(), a3, address(a4))

private fun abiIActiveIMMIME_89(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: ULong, a3: Long, a4: CPointer<*>?): Int = method(self, 89).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toLong(), a3, address(a4))

private fun abiIActiveIMMIME_90(self: COpaquePointer?): Int = method(self, 90).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IActiveIMMIME(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AssociateContext(hWnd: CPointer<*>?, hIME: CPointer<*>?, phPrev: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_3(ptr, hWnd, hIME, phPrev))
    fun AssociateContext(hWnd: CValuesRef<*>?, hIME: CValuesRef<*>?, phPrev: CValuesRef<*>?): Int = memScoped { AssociateContext(hWnd?.getPointer(this), hIME?.getPointer(this), phPrev?.getPointer(this)) }
    fun ConfigureIMEA(hKL: CPointer<*>?, hWnd: CPointer<*>?, dwMode: UInt, pData: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_4(ptr, hKL, hWnd, dwMode, pData))
    fun ConfigureIMEA(hKL: CValuesRef<*>?, hWnd: CValuesRef<*>?, dwMode: UInt, pData: CValuesRef<*>?): Int = memScoped { ConfigureIMEA(hKL?.getPointer(this), hWnd?.getPointer(this), dwMode, pData?.getPointer(this)) }
    fun ConfigureIMEW(hKL: CPointer<*>?, hWnd: CPointer<*>?, dwMode: UInt, pData: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_5(ptr, hKL, hWnd, dwMode, pData))
    fun ConfigureIMEW(hKL: CValuesRef<*>?, hWnd: CValuesRef<*>?, dwMode: UInt, pData: CValuesRef<*>?): Int = memScoped { ConfigureIMEW(hKL?.getPointer(this), hWnd?.getPointer(this), dwMode, pData?.getPointer(this)) }
    fun CreateContext(phIMC: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_6(ptr, phIMC))
    fun CreateContext(phIMC: CValuesRef<*>?): Int = memScoped { CreateContext(phIMC?.getPointer(this)) }
    fun DestroyContext(hIME: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_7(ptr, hIME))
    fun DestroyContext(hIME: CValuesRef<*>?): Int = memScoped { DestroyContext(hIME?.getPointer(this)) }
    fun EnumRegisterWordA(hKL: CPointer<*>?, szReading: CPointer<*>?, dwStyle: UInt, szRegister: CPointer<*>?, pData: CPointer<*>?, pEnum: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_8(ptr, hKL, szReading, dwStyle, szRegister, pData, pEnum))
    fun EnumRegisterWordA(hKL: CValuesRef<*>?, szReading: CValuesRef<*>?, dwStyle: UInt, szRegister: CValuesRef<*>?, pData: CValuesRef<*>?, pEnum: CValuesRef<*>?): Int = memScoped { EnumRegisterWordA(hKL?.getPointer(this), szReading?.getPointer(this), dwStyle, szRegister?.getPointer(this), pData?.getPointer(this), pEnum?.getPointer(this)) }
    fun EnumRegisterWordW(hKL: CPointer<*>?, szReading: CPointer<*>?, dwStyle: UInt, szRegister: CPointer<*>?, pData: CPointer<*>?, pEnum: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_9(ptr, hKL, szReading, dwStyle, szRegister, pData, pEnum))
    fun EnumRegisterWordW(hKL: CValuesRef<*>?, szReading: CValuesRef<*>?, dwStyle: UInt, szRegister: CValuesRef<*>?, pData: CValuesRef<*>?, pEnum: CValuesRef<*>?): Int = memScoped { EnumRegisterWordW(hKL?.getPointer(this), szReading?.getPointer(this), dwStyle, szRegister?.getPointer(this), pData?.getPointer(this), pEnum?.getPointer(this)) }
    fun EscapeA(hKL: CPointer<*>?, hIMC: CPointer<*>?, uEscape: UInt, pData: CPointer<*>?, plResult: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_10(ptr, hKL, hIMC, uEscape, pData, plResult))
    fun EscapeA(hKL: CValuesRef<*>?, hIMC: CValuesRef<*>?, uEscape: UInt, pData: CValuesRef<*>?, plResult: CValuesRef<*>?): Int = memScoped { EscapeA(hKL?.getPointer(this), hIMC?.getPointer(this), uEscape, pData?.getPointer(this), plResult?.getPointer(this)) }
    fun EscapeW(hKL: CPointer<*>?, hIMC: CPointer<*>?, uEscape: UInt, pData: CPointer<*>?, plResult: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_11(ptr, hKL, hIMC, uEscape, pData, plResult))
    fun EscapeW(hKL: CValuesRef<*>?, hIMC: CValuesRef<*>?, uEscape: UInt, pData: CValuesRef<*>?, plResult: CValuesRef<*>?): Int = memScoped { EscapeW(hKL?.getPointer(this), hIMC?.getPointer(this), uEscape, pData?.getPointer(this), plResult?.getPointer(this)) }
    fun GetCandidateListA(hIMC: CPointer<*>?, dwIndex: UInt, uBufLen: UInt, pCandList: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_12(ptr, hIMC, dwIndex, uBufLen, pCandList, puCopied))
    fun GetCandidateListA(hIMC: CValuesRef<*>?, dwIndex: UInt, uBufLen: UInt, pCandList: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetCandidateListA(hIMC?.getPointer(this), dwIndex, uBufLen, pCandList?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetCandidateListW(hIMC: CPointer<*>?, dwIndex: UInt, uBufLen: UInt, pCandList: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_13(ptr, hIMC, dwIndex, uBufLen, pCandList, puCopied))
    fun GetCandidateListW(hIMC: CValuesRef<*>?, dwIndex: UInt, uBufLen: UInt, pCandList: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetCandidateListW(hIMC?.getPointer(this), dwIndex, uBufLen, pCandList?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetCandidateListCountA(hIMC: CPointer<*>?, pdwListSize: CPointer<*>?, pdwBufLen: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_14(ptr, hIMC, pdwListSize, pdwBufLen))
    fun GetCandidateListCountA(hIMC: CValuesRef<*>?, pdwListSize: CValuesRef<*>?, pdwBufLen: CValuesRef<*>?): Int = memScoped { GetCandidateListCountA(hIMC?.getPointer(this), pdwListSize?.getPointer(this), pdwBufLen?.getPointer(this)) }
    fun GetCandidateListCountW(hIMC: CPointer<*>?, pdwListSize: CPointer<*>?, pdwBufLen: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_15(ptr, hIMC, pdwListSize, pdwBufLen))
    fun GetCandidateListCountW(hIMC: CValuesRef<*>?, pdwListSize: CValuesRef<*>?, pdwBufLen: CValuesRef<*>?): Int = memScoped { GetCandidateListCountW(hIMC?.getPointer(this), pdwListSize?.getPointer(this), pdwBufLen?.getPointer(this)) }
    fun GetCandidateWindow(hIMC: CPointer<*>?, dwIndex: UInt, pCandidate: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_16(ptr, hIMC, dwIndex, pCandidate))
    fun GetCandidateWindow(hIMC: CValuesRef<*>?, dwIndex: UInt, pCandidate: CValuesRef<*>?): Int = memScoped { GetCandidateWindow(hIMC?.getPointer(this), dwIndex, pCandidate?.getPointer(this)) }
    fun GetCompositionFontA(hIMC: CPointer<*>?, plf: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_17(ptr, hIMC, plf))
    fun GetCompositionFontA(hIMC: CValuesRef<*>?, plf: CValuesRef<*>?): Int = memScoped { GetCompositionFontA(hIMC?.getPointer(this), plf?.getPointer(this)) }
    fun GetCompositionFontW(hIMC: CPointer<*>?, plf: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_18(ptr, hIMC, plf))
    fun GetCompositionFontW(hIMC: CValuesRef<*>?, plf: CValuesRef<*>?): Int = memScoped { GetCompositionFontW(hIMC?.getPointer(this), plf?.getPointer(this)) }
    fun GetCompositionStringA(hIMC: CPointer<*>?, dwIndex: UInt, dwBufLen: UInt, plCopied: CPointer<*>?, pBuf: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_19(ptr, hIMC, dwIndex, dwBufLen, plCopied, pBuf))
    fun GetCompositionStringA(hIMC: CValuesRef<*>?, dwIndex: UInt, dwBufLen: UInt, plCopied: CValuesRef<*>?, pBuf: CValuesRef<*>?): Int = memScoped { GetCompositionStringA(hIMC?.getPointer(this), dwIndex, dwBufLen, plCopied?.getPointer(this), pBuf?.getPointer(this)) }
    fun GetCompositionStringW(hIMC: CPointer<*>?, dwIndex: UInt, dwBufLen: UInt, plCopied: CPointer<*>?, pBuf: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_20(ptr, hIMC, dwIndex, dwBufLen, plCopied, pBuf))
    fun GetCompositionStringW(hIMC: CValuesRef<*>?, dwIndex: UInt, dwBufLen: UInt, plCopied: CValuesRef<*>?, pBuf: CValuesRef<*>?): Int = memScoped { GetCompositionStringW(hIMC?.getPointer(this), dwIndex, dwBufLen, plCopied?.getPointer(this), pBuf?.getPointer(this)) }
    fun GetCompositionWindow(hIMC: CPointer<*>?, pCompForm: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_21(ptr, hIMC, pCompForm))
    fun GetCompositionWindow(hIMC: CValuesRef<*>?, pCompForm: CValuesRef<*>?): Int = memScoped { GetCompositionWindow(hIMC?.getPointer(this), pCompForm?.getPointer(this)) }
    fun GetContext(hWnd: CPointer<*>?, phIMC: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_22(ptr, hWnd, phIMC))
    fun GetContext(hWnd: CValuesRef<*>?, phIMC: CValuesRef<*>?): Int = memScoped { GetContext(hWnd?.getPointer(this), phIMC?.getPointer(this)) }
    fun GetConversionListA(hKL: CPointer<*>?, hIMC: CPointer<*>?, pSrc: CPointer<*>?, uBufLen: UInt, uFlag: UInt, pDst: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_23(ptr, hKL, hIMC, pSrc, uBufLen, uFlag, pDst, puCopied))
    fun GetConversionListA(hKL: CValuesRef<*>?, hIMC: CValuesRef<*>?, pSrc: CValuesRef<*>?, uBufLen: UInt, uFlag: UInt, pDst: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetConversionListA(hKL?.getPointer(this), hIMC?.getPointer(this), pSrc?.getPointer(this), uBufLen, uFlag, pDst?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetConversionListW(hKL: CPointer<*>?, hIMC: CPointer<*>?, pSrc: CPointer<*>?, uBufLen: UInt, uFlag: UInt, pDst: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_24(ptr, hKL, hIMC, pSrc, uBufLen, uFlag, pDst, puCopied))
    fun GetConversionListW(hKL: CValuesRef<*>?, hIMC: CValuesRef<*>?, pSrc: CValuesRef<*>?, uBufLen: UInt, uFlag: UInt, pDst: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetConversionListW(hKL?.getPointer(this), hIMC?.getPointer(this), pSrc?.getPointer(this), uBufLen, uFlag, pDst?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetConversionStatus(hIMC: CPointer<*>?, pfdwConversion: CPointer<*>?, pfdwSentence: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_25(ptr, hIMC, pfdwConversion, pfdwSentence))
    fun GetConversionStatus(hIMC: CValuesRef<*>?, pfdwConversion: CValuesRef<*>?, pfdwSentence: CValuesRef<*>?): Int = memScoped { GetConversionStatus(hIMC?.getPointer(this), pfdwConversion?.getPointer(this), pfdwSentence?.getPointer(this)) }
    fun GetDefaultIMEWnd(hWnd: CPointer<*>?, phDefWnd: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_26(ptr, hWnd, phDefWnd))
    fun GetDefaultIMEWnd(hWnd: CValuesRef<*>?, phDefWnd: CValuesRef<*>?): Int = memScoped { GetDefaultIMEWnd(hWnd?.getPointer(this), phDefWnd?.getPointer(this)) }
    fun GetDescriptionA(hKL: CPointer<*>?, uBufLen: UInt, szDescription: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_27(ptr, hKL, uBufLen, szDescription, puCopied))
    fun GetDescriptionA(hKL: CValuesRef<*>?, uBufLen: UInt, szDescription: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetDescriptionA(hKL?.getPointer(this), uBufLen, szDescription?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetDescriptionW(hKL: CPointer<*>?, uBufLen: UInt, szDescription: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_28(ptr, hKL, uBufLen, szDescription, puCopied))
    fun GetDescriptionW(hKL: CValuesRef<*>?, uBufLen: UInt, szDescription: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetDescriptionW(hKL?.getPointer(this), uBufLen, szDescription?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetGuideLineA(hIMC: CPointer<*>?, dwIndex: UInt, dwBufLen: UInt, pBuf: CPointer<*>?, pdwResult: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_29(ptr, hIMC, dwIndex, dwBufLen, pBuf, pdwResult))
    fun GetGuideLineA(hIMC: CValuesRef<*>?, dwIndex: UInt, dwBufLen: UInt, pBuf: CValuesRef<*>?, pdwResult: CValuesRef<*>?): Int = memScoped { GetGuideLineA(hIMC?.getPointer(this), dwIndex, dwBufLen, pBuf?.getPointer(this), pdwResult?.getPointer(this)) }
    fun GetGuideLineW(hIMC: CPointer<*>?, dwIndex: UInt, dwBufLen: UInt, pBuf: CPointer<*>?, pdwResult: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_30(ptr, hIMC, dwIndex, dwBufLen, pBuf, pdwResult))
    fun GetGuideLineW(hIMC: CValuesRef<*>?, dwIndex: UInt, dwBufLen: UInt, pBuf: CValuesRef<*>?, pdwResult: CValuesRef<*>?): Int = memScoped { GetGuideLineW(hIMC?.getPointer(this), dwIndex, dwBufLen, pBuf?.getPointer(this), pdwResult?.getPointer(this)) }
    fun GetIMEFileNameA(hKL: CPointer<*>?, uBufLen: UInt, szFileName: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_31(ptr, hKL, uBufLen, szFileName, puCopied))
    fun GetIMEFileNameA(hKL: CValuesRef<*>?, uBufLen: UInt, szFileName: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetIMEFileNameA(hKL?.getPointer(this), uBufLen, szFileName?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetIMEFileNameW(hKL: CPointer<*>?, uBufLen: UInt, szFileName: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_32(ptr, hKL, uBufLen, szFileName, puCopied))
    fun GetIMEFileNameW(hKL: CValuesRef<*>?, uBufLen: UInt, szFileName: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetIMEFileNameW(hKL?.getPointer(this), uBufLen, szFileName?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetOpenStatus(hIMC: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_33(ptr, hIMC))
    fun GetOpenStatus(hIMC: CValuesRef<*>?): Int = memScoped { GetOpenStatus(hIMC?.getPointer(this)) }
    fun GetProperty(hKL: CPointer<*>?, fdwIndex: UInt, pdwProperty: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_34(ptr, hKL, fdwIndex, pdwProperty))
    fun GetProperty(hKL: CValuesRef<*>?, fdwIndex: UInt, pdwProperty: CValuesRef<*>?): Int = memScoped { GetProperty(hKL?.getPointer(this), fdwIndex, pdwProperty?.getPointer(this)) }
    fun GetRegisterWordStyleA(hKL: CPointer<*>?, nItem: UInt, pStyleBuf: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_35(ptr, hKL, nItem, pStyleBuf, puCopied))
    fun GetRegisterWordStyleA(hKL: CValuesRef<*>?, nItem: UInt, pStyleBuf: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetRegisterWordStyleA(hKL?.getPointer(this), nItem, pStyleBuf?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetRegisterWordStyleW(hKL: CPointer<*>?, nItem: UInt, pStyleBuf: CPointer<*>?, puCopied: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_36(ptr, hKL, nItem, pStyleBuf, puCopied))
    fun GetRegisterWordStyleW(hKL: CValuesRef<*>?, nItem: UInt, pStyleBuf: CValuesRef<*>?, puCopied: CValuesRef<*>?): Int = memScoped { GetRegisterWordStyleW(hKL?.getPointer(this), nItem, pStyleBuf?.getPointer(this), puCopied?.getPointer(this)) }
    fun GetStatusWindowPos(hIMC: CPointer<*>?, pptPos: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_37(ptr, hIMC, pptPos))
    fun GetStatusWindowPos(hIMC: CValuesRef<*>?, pptPos: CValuesRef<*>?): Int = memScoped { GetStatusWindowPos(hIMC?.getPointer(this), pptPos?.getPointer(this)) }
    fun GetVirtualKey(hWnd: CPointer<*>?, puVirtualKey: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_38(ptr, hWnd, puVirtualKey))
    fun GetVirtualKey(hWnd: CValuesRef<*>?, puVirtualKey: CValuesRef<*>?): Int = memScoped { GetVirtualKey(hWnd?.getPointer(this), puVirtualKey?.getPointer(this)) }
    fun InstallIMEA(szIMEFileName: CPointer<*>?, szLayoutText: CPointer<*>?, phKL: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_39(ptr, szIMEFileName, szLayoutText, phKL))
    fun InstallIMEA(szIMEFileName: CValuesRef<*>?, szLayoutText: CValuesRef<*>?, phKL: CValuesRef<*>?): Int = memScoped { InstallIMEA(szIMEFileName?.getPointer(this), szLayoutText?.getPointer(this), phKL?.getPointer(this)) }
    fun InstallIMEW(szIMEFileName: CPointer<*>?, szLayoutText: CPointer<*>?, phKL: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_40(ptr, szIMEFileName, szLayoutText, phKL))
    fun InstallIMEW(szIMEFileName: CValuesRef<*>?, szLayoutText: CValuesRef<*>?, phKL: CValuesRef<*>?): Int = memScoped { InstallIMEW(szIMEFileName?.getPointer(this), szLayoutText?.getPointer(this), phKL?.getPointer(this)) }
    fun IsIME(hKL: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_41(ptr, hKL))
    fun IsIME(hKL: CValuesRef<*>?): Int = memScoped { IsIME(hKL?.getPointer(this)) }
    fun IsUIMessageA(hWndIME: CPointer<*>?, msg: UInt, wParam: ULong, lParam: Long): Int = checkHresult(abiIActiveIMMIME_42(ptr, hWndIME, msg, wParam, lParam))
    fun IsUIMessageA(hWndIME: CValuesRef<*>?, msg: UInt, wParam: ULong, lParam: Long): Int = memScoped { IsUIMessageA(hWndIME?.getPointer(this), msg, wParam, lParam) }
    fun IsUIMessageW(hWndIME: CPointer<*>?, msg: UInt, wParam: ULong, lParam: Long): Int = checkHresult(abiIActiveIMMIME_43(ptr, hWndIME, msg, wParam, lParam))
    fun IsUIMessageW(hWndIME: CValuesRef<*>?, msg: UInt, wParam: ULong, lParam: Long): Int = memScoped { IsUIMessageW(hWndIME?.getPointer(this), msg, wParam, lParam) }
    fun NotifyIME(hIMC: CPointer<*>?, dwAction: UInt, dwIndex: UInt, dwValue: UInt): Int = checkHresult(abiIActiveIMMIME_44(ptr, hIMC, dwAction, dwIndex, dwValue))
    fun NotifyIME(hIMC: CValuesRef<*>?, dwAction: UInt, dwIndex: UInt, dwValue: UInt): Int = memScoped { NotifyIME(hIMC?.getPointer(this), dwAction, dwIndex, dwValue) }
    fun RegisterWordA(hKL: CPointer<*>?, szReading: CPointer<*>?, dwStyle: UInt, szRegister: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_45(ptr, hKL, szReading, dwStyle, szRegister))
    fun RegisterWordA(hKL: CValuesRef<*>?, szReading: CValuesRef<*>?, dwStyle: UInt, szRegister: CValuesRef<*>?): Int = memScoped { RegisterWordA(hKL?.getPointer(this), szReading?.getPointer(this), dwStyle, szRegister?.getPointer(this)) }
    fun RegisterWordW(hKL: CPointer<*>?, szReading: CPointer<*>?, dwStyle: UInt, szRegister: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_46(ptr, hKL, szReading, dwStyle, szRegister))
    fun RegisterWordW(hKL: CValuesRef<*>?, szReading: CValuesRef<*>?, dwStyle: UInt, szRegister: CValuesRef<*>?): Int = memScoped { RegisterWordW(hKL?.getPointer(this), szReading?.getPointer(this), dwStyle, szRegister?.getPointer(this)) }
    fun ReleaseContext(hWnd: CPointer<*>?, hIMC: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_47(ptr, hWnd, hIMC))
    fun ReleaseContext(hWnd: CValuesRef<*>?, hIMC: CValuesRef<*>?): Int = memScoped { ReleaseContext(hWnd?.getPointer(this), hIMC?.getPointer(this)) }
    fun SetCandidateWindow(hIMC: CPointer<*>?, pCandidate: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_48(ptr, hIMC, pCandidate))
    fun SetCandidateWindow(hIMC: CValuesRef<*>?, pCandidate: CValuesRef<*>?): Int = memScoped { SetCandidateWindow(hIMC?.getPointer(this), pCandidate?.getPointer(this)) }
    fun SetCompositionFontA(hIMC: CPointer<*>?, plf: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_49(ptr, hIMC, plf))
    fun SetCompositionFontA(hIMC: CValuesRef<*>?, plf: CValuesRef<*>?): Int = memScoped { SetCompositionFontA(hIMC?.getPointer(this), plf?.getPointer(this)) }
    fun SetCompositionFontW(hIMC: CPointer<*>?, plf: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_50(ptr, hIMC, plf))
    fun SetCompositionFontW(hIMC: CValuesRef<*>?, plf: CValuesRef<*>?): Int = memScoped { SetCompositionFontW(hIMC?.getPointer(this), plf?.getPointer(this)) }
    fun SetCompositionStringA(hIMC: CPointer<*>?, dwIndex: UInt, pComp: CPointer<*>?, dwCompLen: UInt, pRead: CPointer<*>?, dwReadLen: UInt): Int = checkHresult(abiIActiveIMMIME_51(ptr, hIMC, dwIndex, pComp, dwCompLen, pRead, dwReadLen))
    fun SetCompositionStringA(hIMC: CValuesRef<*>?, dwIndex: UInt, pComp: CValuesRef<*>?, dwCompLen: UInt, pRead: CValuesRef<*>?, dwReadLen: UInt): Int = memScoped { SetCompositionStringA(hIMC?.getPointer(this), dwIndex, pComp?.getPointer(this), dwCompLen, pRead?.getPointer(this), dwReadLen) }
    fun SetCompositionStringW(hIMC: CPointer<*>?, dwIndex: UInt, pComp: CPointer<*>?, dwCompLen: UInt, pRead: CPointer<*>?, dwReadLen: UInt): Int = checkHresult(abiIActiveIMMIME_52(ptr, hIMC, dwIndex, pComp, dwCompLen, pRead, dwReadLen))
    fun SetCompositionStringW(hIMC: CValuesRef<*>?, dwIndex: UInt, pComp: CValuesRef<*>?, dwCompLen: UInt, pRead: CValuesRef<*>?, dwReadLen: UInt): Int = memScoped { SetCompositionStringW(hIMC?.getPointer(this), dwIndex, pComp?.getPointer(this), dwCompLen, pRead?.getPointer(this), dwReadLen) }
    fun SetCompositionWindow(hIMC: CPointer<*>?, pCompForm: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_53(ptr, hIMC, pCompForm))
    fun SetCompositionWindow(hIMC: CValuesRef<*>?, pCompForm: CValuesRef<*>?): Int = memScoped { SetCompositionWindow(hIMC?.getPointer(this), pCompForm?.getPointer(this)) }
    fun SetConversionStatus(hIMC: CPointer<*>?, fdwConversion: UInt, fdwSentence: UInt): Int = checkHresult(abiIActiveIMMIME_54(ptr, hIMC, fdwConversion, fdwSentence))
    fun SetConversionStatus(hIMC: CValuesRef<*>?, fdwConversion: UInt, fdwSentence: UInt): Int = memScoped { SetConversionStatus(hIMC?.getPointer(this), fdwConversion, fdwSentence) }
    fun SetOpenStatus(hIMC: CPointer<*>?, fOpen: Int): Int = checkHresult(abiIActiveIMMIME_55(ptr, hIMC, fOpen))
    fun SetOpenStatus(hIMC: CValuesRef<*>?, fOpen: Int): Int = memScoped { SetOpenStatus(hIMC?.getPointer(this), fOpen) }
    fun SetStatusWindowPos(hIMC: CPointer<*>?, pptPos: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_56(ptr, hIMC, pptPos))
    fun SetStatusWindowPos(hIMC: CValuesRef<*>?, pptPos: CValuesRef<*>?): Int = memScoped { SetStatusWindowPos(hIMC?.getPointer(this), pptPos?.getPointer(this)) }
    fun SimulateHotKey(hWnd: CPointer<*>?, dwHotKeyID: UInt): Int = checkHresult(abiIActiveIMMIME_57(ptr, hWnd, dwHotKeyID))
    fun SimulateHotKey(hWnd: CValuesRef<*>?, dwHotKeyID: UInt): Int = memScoped { SimulateHotKey(hWnd?.getPointer(this), dwHotKeyID) }
    fun UnregisterWordA(hKL: CPointer<*>?, szReading: CPointer<*>?, dwStyle: UInt, szUnregister: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_58(ptr, hKL, szReading, dwStyle, szUnregister))
    fun UnregisterWordA(hKL: CValuesRef<*>?, szReading: CValuesRef<*>?, dwStyle: UInt, szUnregister: CValuesRef<*>?): Int = memScoped { UnregisterWordA(hKL?.getPointer(this), szReading?.getPointer(this), dwStyle, szUnregister?.getPointer(this)) }
    fun UnregisterWordW(hKL: CPointer<*>?, szReading: CPointer<*>?, dwStyle: UInt, szUnregister: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_59(ptr, hKL, szReading, dwStyle, szUnregister))
    fun UnregisterWordW(hKL: CValuesRef<*>?, szReading: CValuesRef<*>?, dwStyle: UInt, szUnregister: CValuesRef<*>?): Int = memScoped { UnregisterWordW(hKL?.getPointer(this), szReading?.getPointer(this), dwStyle, szUnregister?.getPointer(this)) }
    fun GenerateMessage(hIMC: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_60(ptr, hIMC))
    fun GenerateMessage(hIMC: CValuesRef<*>?): Int = memScoped { GenerateMessage(hIMC?.getPointer(this)) }
    fun LockIMC(hIMC: CPointer<*>?, ppIMC: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_61(ptr, hIMC, ppIMC))
    fun LockIMC(hIMC: CValuesRef<*>?, ppIMC: CValuesRef<*>?): Int = memScoped { LockIMC(hIMC?.getPointer(this), ppIMC?.getPointer(this)) }
    fun UnlockIMC(hIMC: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_62(ptr, hIMC))
    fun UnlockIMC(hIMC: CValuesRef<*>?): Int = memScoped { UnlockIMC(hIMC?.getPointer(this)) }
    fun GetIMCLockCount(hIMC: CPointer<*>?, pdwLockCount: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_63(ptr, hIMC, pdwLockCount))
    fun GetIMCLockCount(hIMC: CValuesRef<*>?, pdwLockCount: CValuesRef<*>?): Int = memScoped { GetIMCLockCount(hIMC?.getPointer(this), pdwLockCount?.getPointer(this)) }
    fun CreateIMCC(dwSize: UInt, phIMCC: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_64(ptr, dwSize, phIMCC))
    fun CreateIMCC(dwSize: UInt, phIMCC: CValuesRef<*>?): Int = memScoped { CreateIMCC(dwSize, phIMCC?.getPointer(this)) }
    fun DestroyIMCC(hIMCC: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_65(ptr, hIMCC))
    fun DestroyIMCC(hIMCC: CValuesRef<*>?): Int = memScoped { DestroyIMCC(hIMCC?.getPointer(this)) }
    fun LockIMCC(hIMCC: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_66(ptr, hIMCC, ppv))
    fun LockIMCC(hIMCC: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { LockIMCC(hIMCC?.getPointer(this), ppv?.getPointer(this)) }
    fun UnlockIMCC(hIMCC: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_67(ptr, hIMCC))
    fun UnlockIMCC(hIMCC: CValuesRef<*>?): Int = memScoped { UnlockIMCC(hIMCC?.getPointer(this)) }
    fun ReSizeIMCC(hIMCC: CPointer<*>?, dwSize: UInt, phIMCC: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_68(ptr, hIMCC, dwSize, phIMCC))
    fun ReSizeIMCC(hIMCC: CValuesRef<*>?, dwSize: UInt, phIMCC: CValuesRef<*>?): Int = memScoped { ReSizeIMCC(hIMCC?.getPointer(this), dwSize, phIMCC?.getPointer(this)) }
    fun GetIMCCSize(hIMCC: CPointer<*>?, pdwSize: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_69(ptr, hIMCC, pdwSize))
    fun GetIMCCSize(hIMCC: CValuesRef<*>?, pdwSize: CValuesRef<*>?): Int = memScoped { GetIMCCSize(hIMCC?.getPointer(this), pdwSize?.getPointer(this)) }
    fun GetIMCCLockCount(hIMCC: CPointer<*>?, pdwLockCount: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_70(ptr, hIMCC, pdwLockCount))
    fun GetIMCCLockCount(hIMCC: CValuesRef<*>?, pdwLockCount: CValuesRef<*>?): Int = memScoped { GetIMCCLockCount(hIMCC?.getPointer(this), pdwLockCount?.getPointer(this)) }
    fun GetHotKey(dwHotKeyID: UInt, puModifiers: CPointer<*>?, puVKey: CPointer<*>?, phKL: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_71(ptr, dwHotKeyID, puModifiers, puVKey, phKL))
    fun GetHotKey(dwHotKeyID: UInt, puModifiers: CValuesRef<*>?, puVKey: CValuesRef<*>?, phKL: CValuesRef<*>?): Int = memScoped { GetHotKey(dwHotKeyID, puModifiers?.getPointer(this), puVKey?.getPointer(this), phKL?.getPointer(this)) }
    fun SetHotKey(dwHotKeyID: UInt, uModifiers: UInt, uVKey: UInt, hKL: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_72(ptr, dwHotKeyID, uModifiers, uVKey, hKL))
    fun SetHotKey(dwHotKeyID: UInt, uModifiers: UInt, uVKey: UInt, hKL: CValuesRef<*>?): Int = memScoped { SetHotKey(dwHotKeyID, uModifiers, uVKey, hKL?.getPointer(this)) }
    fun CreateSoftKeyboard(uType: UInt, hOwner: CPointer<*>?, x: Int, y: Int, phSoftKbdWnd: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_73(ptr, uType, hOwner, x, y, phSoftKbdWnd))
    fun CreateSoftKeyboard(uType: UInt, hOwner: CValuesRef<*>?, x: Int, y: Int, phSoftKbdWnd: CValuesRef<*>?): Int = memScoped { CreateSoftKeyboard(uType, hOwner?.getPointer(this), x, y, phSoftKbdWnd?.getPointer(this)) }
    fun DestroySoftKeyboard(hSoftKbdWnd: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_74(ptr, hSoftKbdWnd))
    fun DestroySoftKeyboard(hSoftKbdWnd: CValuesRef<*>?): Int = memScoped { DestroySoftKeyboard(hSoftKbdWnd?.getPointer(this)) }
    fun ShowSoftKeyboard(hSoftKbdWnd: CPointer<*>?, nCmdShow: Int): Int = checkHresult(abiIActiveIMMIME_75(ptr, hSoftKbdWnd, nCmdShow))
    fun ShowSoftKeyboard(hSoftKbdWnd: CValuesRef<*>?, nCmdShow: Int): Int = memScoped { ShowSoftKeyboard(hSoftKbdWnd?.getPointer(this), nCmdShow) }
    fun GetCodePageA(hKL: CPointer<*>?, uCodePage: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_76(ptr, hKL, uCodePage))
    fun GetCodePageA(hKL: CValuesRef<*>?, uCodePage: CValuesRef<*>?): Int = memScoped { GetCodePageA(hKL?.getPointer(this), uCodePage?.getPointer(this)) }
    fun GetLangId(hKL: CPointer<*>?, plid: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_77(ptr, hKL, plid))
    fun GetLangId(hKL: CValuesRef<*>?, plid: CValuesRef<*>?): Int = memScoped { GetLangId(hKL?.getPointer(this), plid?.getPointer(this)) }
    fun KeybdEvent(lgidIME: UShort, bVk: UByte, bScan: UByte, dwFlags: UInt, dwExtraInfo: UInt): Int = checkHresult(abiIActiveIMMIME_78(ptr, lgidIME, bVk, bScan, dwFlags, dwExtraInfo))
    fun LockModal(): Int = checkHresult(abiIActiveIMMIME_79(ptr))
    fun UnlockModal(): Int = checkHresult(abiIActiveIMMIME_80(ptr))
    fun AssociateContextEx(hWnd: CPointer<*>?, hIMC: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIActiveIMMIME_81(ptr, hWnd, hIMC, dwFlags))
    fun AssociateContextEx(hWnd: CValuesRef<*>?, hIMC: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { AssociateContextEx(hWnd?.getPointer(this), hIMC?.getPointer(this), dwFlags) }
    fun DisableIME(idThread: UInt): Int = checkHresult(abiIActiveIMMIME_82(ptr, idThread))
    fun GetImeMenuItemsA(hIMC: CPointer<*>?, dwFlags: UInt, dwType: UInt, pImeParentMenu: CPointer<*>?, pImeMenu: CPointer<*>?, dwSize: UInt, pdwResult: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_83(ptr, hIMC, dwFlags, dwType, pImeParentMenu, pImeMenu, dwSize, pdwResult))
    fun GetImeMenuItemsA(hIMC: CValuesRef<*>?, dwFlags: UInt, dwType: UInt, pImeParentMenu: CValuesRef<*>?, pImeMenu: CValuesRef<*>?, dwSize: UInt, pdwResult: CValuesRef<*>?): Int = memScoped { GetImeMenuItemsA(hIMC?.getPointer(this), dwFlags, dwType, pImeParentMenu?.getPointer(this), pImeMenu?.getPointer(this), dwSize, pdwResult?.getPointer(this)) }
    fun GetImeMenuItemsW(hIMC: CPointer<*>?, dwFlags: UInt, dwType: UInt, pImeParentMenu: CPointer<*>?, pImeMenu: CPointer<*>?, dwSize: UInt, pdwResult: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_84(ptr, hIMC, dwFlags, dwType, pImeParentMenu, pImeMenu, dwSize, pdwResult))
    fun GetImeMenuItemsW(hIMC: CValuesRef<*>?, dwFlags: UInt, dwType: UInt, pImeParentMenu: CValuesRef<*>?, pImeMenu: CValuesRef<*>?, dwSize: UInt, pdwResult: CValuesRef<*>?): Int = memScoped { GetImeMenuItemsW(hIMC?.getPointer(this), dwFlags, dwType, pImeParentMenu?.getPointer(this), pImeMenu?.getPointer(this), dwSize, pdwResult?.getPointer(this)) }
    fun EnumInputContext(idThread: UInt, ppEnum: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_85(ptr, idThread, ppEnum))
    fun EnumInputContext(idThread: UInt, ppEnum: CValuesRef<*>?): Int = memScoped { EnumInputContext(idThread, ppEnum?.getPointer(this)) }
    fun RequestMessageA(hIMC: CPointer<*>?, wParam: ULong, lParam: Long, plResult: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_86(ptr, hIMC, wParam, lParam, plResult))
    fun RequestMessageA(hIMC: CValuesRef<*>?, wParam: ULong, lParam: Long, plResult: CValuesRef<*>?): Int = memScoped { RequestMessageA(hIMC?.getPointer(this), wParam, lParam, plResult?.getPointer(this)) }
    fun RequestMessageW(hIMC: CPointer<*>?, wParam: ULong, lParam: Long, plResult: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_87(ptr, hIMC, wParam, lParam, plResult))
    fun RequestMessageW(hIMC: CValuesRef<*>?, wParam: ULong, lParam: Long, plResult: CValuesRef<*>?): Int = memScoped { RequestMessageW(hIMC?.getPointer(this), wParam, lParam, plResult?.getPointer(this)) }
    fun SendIMCA(hWnd: CPointer<*>?, uMsg: UInt, wParam: ULong, lParam: Long, plResult: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_88(ptr, hWnd, uMsg, wParam, lParam, plResult))
    fun SendIMCA(hWnd: CValuesRef<*>?, uMsg: UInt, wParam: ULong, lParam: Long, plResult: CValuesRef<*>?): Int = memScoped { SendIMCA(hWnd?.getPointer(this), uMsg, wParam, lParam, plResult?.getPointer(this)) }
    fun SendIMCW(hWnd: CPointer<*>?, uMsg: UInt, wParam: ULong, lParam: Long, plResult: CPointer<*>?): Int = checkHresult(abiIActiveIMMIME_89(ptr, hWnd, uMsg, wParam, lParam, plResult))
    fun SendIMCW(hWnd: CValuesRef<*>?, uMsg: UInt, wParam: ULong, lParam: Long, plResult: CValuesRef<*>?): Int = memScoped { SendIMCW(hWnd?.getPointer(this), uMsg, wParam, lParam, plResult?.getPointer(this)) }
    fun IsSleeping(): Int = checkHresult(abiIActiveIMMIME_90(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c03411u, 0xf96bu, 0x11d0u, 0xa47500aa006bcc59uL)
    }
}

interface IActiveIMMIMEImpl {
    fun AssociateContext(hWnd: COpaquePointer?, hIME: COpaquePointer?, phPrev: COpaquePointer?): Int
    fun ConfigureIMEA(hKL: COpaquePointer?, hWnd: COpaquePointer?, dwMode: UInt, pData: COpaquePointer?): Int
    fun ConfigureIMEW(hKL: COpaquePointer?, hWnd: COpaquePointer?, dwMode: UInt, pData: COpaquePointer?): Int
    fun CreateContext(phIMC: COpaquePointer?): Int
    fun DestroyContext(hIME: COpaquePointer?): Int
    fun EnumRegisterWordA(hKL: COpaquePointer?, szReading: COpaquePointer?, dwStyle: UInt, szRegister: COpaquePointer?, pData: COpaquePointer?, pEnum: COpaquePointer?): Int
    fun EnumRegisterWordW(hKL: COpaquePointer?, szReading: COpaquePointer?, dwStyle: UInt, szRegister: COpaquePointer?, pData: COpaquePointer?, pEnum: COpaquePointer?): Int
    fun EscapeA(hKL: COpaquePointer?, hIMC: COpaquePointer?, uEscape: UInt, pData: COpaquePointer?, plResult: COpaquePointer?): Int
    fun EscapeW(hKL: COpaquePointer?, hIMC: COpaquePointer?, uEscape: UInt, pData: COpaquePointer?, plResult: COpaquePointer?): Int
    fun GetCandidateListA(hIMC: COpaquePointer?, dwIndex: UInt, uBufLen: UInt, pCandList: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetCandidateListW(hIMC: COpaquePointer?, dwIndex: UInt, uBufLen: UInt, pCandList: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetCandidateListCountA(hIMC: COpaquePointer?, pdwListSize: COpaquePointer?, pdwBufLen: COpaquePointer?): Int
    fun GetCandidateListCountW(hIMC: COpaquePointer?, pdwListSize: COpaquePointer?, pdwBufLen: COpaquePointer?): Int
    fun GetCandidateWindow(hIMC: COpaquePointer?, dwIndex: UInt, pCandidate: COpaquePointer?): Int
    fun GetCompositionFontA(hIMC: COpaquePointer?, plf: COpaquePointer?): Int
    fun GetCompositionFontW(hIMC: COpaquePointer?, plf: COpaquePointer?): Int
    fun GetCompositionStringA(hIMC: COpaquePointer?, dwIndex: UInt, dwBufLen: UInt, plCopied: COpaquePointer?, pBuf: COpaquePointer?): Int
    fun GetCompositionStringW(hIMC: COpaquePointer?, dwIndex: UInt, dwBufLen: UInt, plCopied: COpaquePointer?, pBuf: COpaquePointer?): Int
    fun GetCompositionWindow(hIMC: COpaquePointer?, pCompForm: COpaquePointer?): Int
    fun GetContext(hWnd: COpaquePointer?, phIMC: COpaquePointer?): Int
    fun GetConversionListA(hKL: COpaquePointer?, hIMC: COpaquePointer?, pSrc: COpaquePointer?, uBufLen: UInt, uFlag: UInt, pDst: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetConversionListW(hKL: COpaquePointer?, hIMC: COpaquePointer?, pSrc: COpaquePointer?, uBufLen: UInt, uFlag: UInt, pDst: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetConversionStatus(hIMC: COpaquePointer?, pfdwConversion: COpaquePointer?, pfdwSentence: COpaquePointer?): Int
    fun GetDefaultIMEWnd(hWnd: COpaquePointer?, phDefWnd: COpaquePointer?): Int
    fun GetDescriptionA(hKL: COpaquePointer?, uBufLen: UInt, szDescription: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetDescriptionW(hKL: COpaquePointer?, uBufLen: UInt, szDescription: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetGuideLineA(hIMC: COpaquePointer?, dwIndex: UInt, dwBufLen: UInt, pBuf: COpaquePointer?, pdwResult: COpaquePointer?): Int
    fun GetGuideLineW(hIMC: COpaquePointer?, dwIndex: UInt, dwBufLen: UInt, pBuf: COpaquePointer?, pdwResult: COpaquePointer?): Int
    fun GetIMEFileNameA(hKL: COpaquePointer?, uBufLen: UInt, szFileName: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetIMEFileNameW(hKL: COpaquePointer?, uBufLen: UInt, szFileName: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetOpenStatus(hIMC: COpaquePointer?): Int
    fun GetProperty(hKL: COpaquePointer?, fdwIndex: UInt, pdwProperty: COpaquePointer?): Int
    fun GetRegisterWordStyleA(hKL: COpaquePointer?, nItem: UInt, pStyleBuf: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetRegisterWordStyleW(hKL: COpaquePointer?, nItem: UInt, pStyleBuf: COpaquePointer?, puCopied: COpaquePointer?): Int
    fun GetStatusWindowPos(hIMC: COpaquePointer?, pptPos: COpaquePointer?): Int
    fun GetVirtualKey(hWnd: COpaquePointer?, puVirtualKey: COpaquePointer?): Int
    fun InstallIMEA(szIMEFileName: COpaquePointer?, szLayoutText: COpaquePointer?, phKL: COpaquePointer?): Int
    fun InstallIMEW(szIMEFileName: COpaquePointer?, szLayoutText: COpaquePointer?, phKL: COpaquePointer?): Int
    fun IsIME(hKL: COpaquePointer?): Int
    fun IsUIMessageA(hWndIME: COpaquePointer?, msg: UInt, wParam: ULong, lParam: Long): Int
    fun IsUIMessageW(hWndIME: COpaquePointer?, msg: UInt, wParam: ULong, lParam: Long): Int
    fun NotifyIME(hIMC: COpaquePointer?, dwAction: UInt, dwIndex: UInt, dwValue: UInt): Int
    fun RegisterWordA(hKL: COpaquePointer?, szReading: COpaquePointer?, dwStyle: UInt, szRegister: COpaquePointer?): Int
    fun RegisterWordW(hKL: COpaquePointer?, szReading: COpaquePointer?, dwStyle: UInt, szRegister: COpaquePointer?): Int
    fun ReleaseContext(hWnd: COpaquePointer?, hIMC: COpaquePointer?): Int
    fun SetCandidateWindow(hIMC: COpaquePointer?, pCandidate: COpaquePointer?): Int
    fun SetCompositionFontA(hIMC: COpaquePointer?, plf: COpaquePointer?): Int
    fun SetCompositionFontW(hIMC: COpaquePointer?, plf: COpaquePointer?): Int
    fun SetCompositionStringA(hIMC: COpaquePointer?, dwIndex: UInt, pComp: COpaquePointer?, dwCompLen: UInt, pRead: COpaquePointer?, dwReadLen: UInt): Int
    fun SetCompositionStringW(hIMC: COpaquePointer?, dwIndex: UInt, pComp: COpaquePointer?, dwCompLen: UInt, pRead: COpaquePointer?, dwReadLen: UInt): Int
    fun SetCompositionWindow(hIMC: COpaquePointer?, pCompForm: COpaquePointer?): Int
    fun SetConversionStatus(hIMC: COpaquePointer?, fdwConversion: UInt, fdwSentence: UInt): Int
    fun SetOpenStatus(hIMC: COpaquePointer?, fOpen: Int): Int
    fun SetStatusWindowPos(hIMC: COpaquePointer?, pptPos: COpaquePointer?): Int
    fun SimulateHotKey(hWnd: COpaquePointer?, dwHotKeyID: UInt): Int
    fun UnregisterWordA(hKL: COpaquePointer?, szReading: COpaquePointer?, dwStyle: UInt, szUnregister: COpaquePointer?): Int
    fun UnregisterWordW(hKL: COpaquePointer?, szReading: COpaquePointer?, dwStyle: UInt, szUnregister: COpaquePointer?): Int
    fun GenerateMessage(hIMC: COpaquePointer?): Int
    fun LockIMC(hIMC: COpaquePointer?, ppIMC: COpaquePointer?): Int
    fun UnlockIMC(hIMC: COpaquePointer?): Int
    fun GetIMCLockCount(hIMC: COpaquePointer?, pdwLockCount: COpaquePointer?): Int
    fun CreateIMCC(dwSize: UInt, phIMCC: COpaquePointer?): Int
    fun DestroyIMCC(hIMCC: COpaquePointer?): Int
    fun LockIMCC(hIMCC: COpaquePointer?, ppv: COpaquePointer?): Int
    fun UnlockIMCC(hIMCC: COpaquePointer?): Int
    fun ReSizeIMCC(hIMCC: COpaquePointer?, dwSize: UInt, phIMCC: COpaquePointer?): Int
    fun GetIMCCSize(hIMCC: COpaquePointer?, pdwSize: COpaquePointer?): Int
    fun GetIMCCLockCount(hIMCC: COpaquePointer?, pdwLockCount: COpaquePointer?): Int
    fun GetHotKey(dwHotKeyID: UInt, puModifiers: COpaquePointer?, puVKey: COpaquePointer?, phKL: COpaquePointer?): Int
    fun SetHotKey(dwHotKeyID: UInt, uModifiers: UInt, uVKey: UInt, hKL: COpaquePointer?): Int
    fun CreateSoftKeyboard(uType: UInt, hOwner: COpaquePointer?, x: Int, y: Int, phSoftKbdWnd: COpaquePointer?): Int
    fun DestroySoftKeyboard(hSoftKbdWnd: COpaquePointer?): Int
    fun ShowSoftKeyboard(hSoftKbdWnd: COpaquePointer?, nCmdShow: Int): Int
    fun GetCodePageA(hKL: COpaquePointer?, uCodePage: COpaquePointer?): Int
    fun GetLangId(hKL: COpaquePointer?, plid: COpaquePointer?): Int
    fun KeybdEvent(lgidIME: UShort, bVk: UByte, bScan: UByte, dwFlags: UInt, dwExtraInfo: UInt): Int
    fun LockModal(): Int
    fun UnlockModal(): Int
    fun AssociateContextEx(hWnd: COpaquePointer?, hIMC: COpaquePointer?, dwFlags: UInt): Int
    fun DisableIME(idThread: UInt): Int
    fun GetImeMenuItemsA(hIMC: COpaquePointer?, dwFlags: UInt, dwType: UInt, pImeParentMenu: COpaquePointer?, pImeMenu: COpaquePointer?, dwSize: UInt, pdwResult: COpaquePointer?): Int
    fun GetImeMenuItemsW(hIMC: COpaquePointer?, dwFlags: UInt, dwType: UInt, pImeParentMenu: COpaquePointer?, pImeMenu: COpaquePointer?, dwSize: UInt, pdwResult: COpaquePointer?): Int
    fun EnumInputContext(idThread: UInt, ppEnum: COpaquePointer?): Int
    fun RequestMessageA(hIMC: COpaquePointer?, wParam: ULong, lParam: Long, plResult: COpaquePointer?): Int
    fun RequestMessageW(hIMC: COpaquePointer?, wParam: ULong, lParam: Long, plResult: COpaquePointer?): Int
    fun SendIMCA(hWnd: COpaquePointer?, uMsg: UInt, wParam: ULong, lParam: Long, plResult: COpaquePointer?): Int
    fun SendIMCW(hWnd: COpaquePointer?, uMsg: UInt, wParam: ULong, lParam: Long, plResult: COpaquePointer?): Int
    fun IsSleeping(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c03411u, 0xf96bu, 0x11d0u, 0xa47500aa006bcc59uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8c03411u, 0xf96bu, 0x11d0u, 0xa47500aa006bcc59uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).AssociateContext(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).ConfigureIMEA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).ConfigureIMEW(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).CreateContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).DestroyContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).EnumRegisterWordA(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).EnumRegisterWordW(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).EscapeA(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).EscapeW(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetCandidateListA(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetCandidateListW(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetCandidateListCountA(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetCandidateListCountW(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetCandidateWindow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetCompositionFontA(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetCompositionFontW(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetCompositionStringA(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetCompositionStringW(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetCompositionWindow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetConversionListA(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetConversionListW(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetConversionStatus(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetDefaultIMEWnd(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetDescriptionA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetDescriptionW(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetGuideLineA(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetGuideLineW(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetIMEFileNameA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetIMEFileNameW(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetOpenStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetProperty(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetRegisterWordStyleA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetRegisterWordStyleW(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetStatusWindowPos(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetVirtualKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).InstallIMEA(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).InstallIMEW(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).IsIME(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: Long -> implemented(self) { (it as IActiveIMMIMEImpl).IsUIMessageA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: Long -> implemented(self) { (it as IActiveIMMIMEImpl).IsUIMessageW(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt -> implemented(self) { (it as IActiveIMMIMEImpl).NotifyIME(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).RegisterWordA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).RegisterWordW(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).ReleaseContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).SetCandidateWindow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).SetCompositionFontA(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).SetCompositionFontW(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IActiveIMMIMEImpl).SetCompositionStringA(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IActiveIMMIMEImpl).SetCompositionStringW(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).SetCompositionWindow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt -> implemented(self) { (it as IActiveIMMIMEImpl).SetConversionStatus(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IActiveIMMIMEImpl).SetOpenStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).SetStatusWindowPos(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IActiveIMMIMEImpl).SimulateHotKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).UnregisterWordA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).UnregisterWordW(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GenerateMessage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).LockIMC(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).UnlockIMC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetIMCLockCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).CreateIMCC(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).DestroyIMCC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).LockIMCC(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).UnlockIMCC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).ReSizeIMCC(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetIMCCSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetIMCCLockCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetHotKey(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).SetHotKey(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).CreateSoftKeyboard(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).DestroySoftKeyboard(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IActiveIMMIMEImpl).ShowSoftKeyboard(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetCodePageA(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetLangId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UByte, a2: UByte, a3: UInt, a4: UInt -> implemented(self) { (it as IActiveIMMIMEImpl).KeybdEvent(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).LockModal() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).UnlockModal() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IActiveIMMIMEImpl).AssociateContextEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IActiveIMMIMEImpl).DisableIME(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetImeMenuItemsA(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).GetImeMenuItemsW(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).EnumInputContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Long, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).RequestMessageA(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong, a2: Long, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).RequestMessageW(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: Long, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).SendIMCA(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: Long, a4: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).SendIMCW(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveIMMIMEImpl).IsSleeping() } },
            ))
        }
    }
}

private fun abiIActiveIMMMessagePumpOwner_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIActiveIMMMessagePumpOwner_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIActiveIMMMessagePumpOwner_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveIMMMessagePumpOwner_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActiveIMMMessagePumpOwner_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IActiveIMMMessagePumpOwner(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Start(): Int = checkHresult(abiIActiveIMMMessagePumpOwner_3(ptr))
    fun End(): Int = checkHresult(abiIActiveIMMMessagePumpOwner_4(ptr))
    fun OnTranslateMessage(pMsg: CPointer<*>?): Int = checkHresult(abiIActiveIMMMessagePumpOwner_5(ptr, pMsg))
    fun OnTranslateMessage(pMsg: CValuesRef<*>?): Int = memScoped { OnTranslateMessage(pMsg?.getPointer(this)) }
    fun Pause(pdwCookie: CPointer<*>?): Int = checkHresult(abiIActiveIMMMessagePumpOwner_6(ptr, pdwCookie))
    fun Pause(pdwCookie: CValuesRef<*>?): Int = memScoped { Pause(pdwCookie?.getPointer(this)) }
    fun Resume(dwCookie: UInt): Int = checkHresult(abiIActiveIMMMessagePumpOwner_7(ptr, dwCookie))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5cf2cfau, 0x8aebu, 0x11d1u, 0x93640060b067b86euL)
    }
}

interface IActiveIMMMessagePumpOwnerImpl {
    fun Start(): Int
    fun End(): Int
    fun OnTranslateMessage(pMsg: COpaquePointer?): Int
    fun Pause(pdwCookie: COpaquePointer?): Int
    fun Resume(dwCookie: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5cf2cfau, 0x8aebu, 0x11d1u, 0x93640060b067b86euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb5cf2cfau, 0x8aebu, 0x11d1u, 0x93640060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveIMMMessagePumpOwnerImpl).Start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveIMMMessagePumpOwnerImpl).End() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIMMMessagePumpOwnerImpl).OnTranslateMessage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIMMMessagePumpOwnerImpl).Pause(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IActiveIMMMessagePumpOwnerImpl).Resume(a0) } },
            ))
        }
    }
}

private fun abiIActiveIMMRegistrar_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIActiveIMMRegistrar_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IActiveIMMRegistrar(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterIME(rclsid: CPointer<*>?, lgid: UShort, pszIconFile: CPointer<*>?, pszDesc: CPointer<*>?): Int = checkHresult(abiIActiveIMMRegistrar_3(ptr, rclsid, lgid, pszIconFile, pszDesc))
    fun RegisterIME(rclsid: CValuesRef<*>?, lgid: UShort, pszIconFile: CValuesRef<*>?, pszDesc: CValuesRef<*>?): Int = memScoped { RegisterIME(rclsid?.getPointer(this), lgid, pszIconFile?.getPointer(this), pszDesc?.getPointer(this)) }
    fun UnregisterIME(rclsid: CPointer<*>?): Int = checkHresult(abiIActiveIMMRegistrar_4(ptr, rclsid))
    fun UnregisterIME(rclsid: CValuesRef<*>?): Int = memScoped { UnregisterIME(rclsid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3458082u, 0xbd00u, 0x11d1u, 0x939b0060b067b86euL)
    }
}

interface IActiveIMMRegistrarImpl {
    fun RegisterIME(rclsid: COpaquePointer?, lgid: UShort, pszIconFile: COpaquePointer?, pszDesc: COpaquePointer?): Int
    fun UnregisterIME(rclsid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3458082u, 0xbd00u, 0x11d1u, 0x939b0060b067b86euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb3458082u, 0xbd00u, 0x11d1u, 0x939b0060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IActiveIMMRegistrarImpl).RegisterIME(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IActiveIMMRegistrarImpl).UnregisterIME(a0) } },
            ))
        }
    }
}

private fun abiIEnumInputContext_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumInputContext_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumInputContext_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumInputContext_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumInputContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumInputContext_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, rgInputContext: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumInputContext_4(ptr, ulCount, rgInputContext, pcFetched))
    fun Next(ulCount: UInt, rgInputContext: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(ulCount, rgInputContext?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumInputContext_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumInputContext_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b5eab0u, 0xf997u, 0x11d1u, 0x93d40060b067b86euL)
    }
}

interface IEnumInputContextImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, rgInputContext: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b5eab0u, 0xf997u, 0x11d1u, 0x93d40060b067b86euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b5eab0u, 0xf997u, 0x11d1u, 0x93d40060b067b86euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumInputContextImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumInputContextImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumInputContextImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumInputContextImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumRegisterWordA_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumRegisterWordA_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumRegisterWordA_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumRegisterWordA_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumRegisterWordA(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumRegisterWordA_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, rgRegisterWord: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumRegisterWordA_4(ptr, ulCount, rgRegisterWord, pcFetched))
    fun Next(ulCount: UInt, rgRegisterWord: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(ulCount, rgRegisterWord?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumRegisterWordA_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumRegisterWordA_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c03412u, 0xf96bu, 0x11d0u, 0xa47500aa006bcc59uL)
    }
}

interface IEnumRegisterWordAImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, rgRegisterWord: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c03412u, 0xf96bu, 0x11d0u, 0xa47500aa006bcc59uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8c03412u, 0xf96bu, 0x11d0u, 0xa47500aa006bcc59uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumRegisterWordAImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumRegisterWordAImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumRegisterWordAImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumRegisterWordAImpl).Skip(a0) } },
            ))
        }
    }
}

private fun abiIEnumRegisterWordW_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumRegisterWordW_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumRegisterWordW_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumRegisterWordW_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IEnumRegisterWordW(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumRegisterWordW_3(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }
    fun Next(ulCount: UInt, rgRegisterWord: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumRegisterWordW_4(ptr, ulCount, rgRegisterWord, pcFetched))
    fun Next(ulCount: UInt, rgRegisterWord: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(ulCount, rgRegisterWord?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Reset(): Int = checkHresult(abiIEnumRegisterWordW_5(ptr))
    fun Skip(ulCount: UInt): Int = checkHresult(abiIEnumRegisterWordW_6(ptr, ulCount))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4955dd31u, 0xb159u, 0x11d0u, 0x8fcf00aa006bcc59uL)
    }
}

interface IEnumRegisterWordWImpl {
    fun Clone(ppEnum: COpaquePointer?): Int
    fun Next(ulCount: UInt, rgRegisterWord: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Reset(): Int
    fun Skip(ulCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4955dd31u, 0xb159u, 0x11d0u, 0x8fcf00aa006bcc59uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4955dd31u, 0xb159u, 0x11d0u, 0x8fcf00aa006bcc59uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumRegisterWordWImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumRegisterWordWImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumRegisterWordWImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumRegisterWordWImpl).Skip(a0) } },
            ))
        }
    }
}

open class IFEClassFactory(ptr: COpaquePointer) : windows.win32.system.com.IClassFactory(ptr) {
}

private fun abiIFECommon_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIFECommon_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFECommon_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFECommon_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFECommon(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsDefaultIME(szName: CPointer<*>?, cszName: Int): Int = checkHresult(abiIFECommon_3(ptr, szName, cszName))
    fun IsDefaultIME(szName: CValuesRef<*>?, cszName: Int): Int = memScoped { IsDefaultIME(szName?.getPointer(this), cszName) }
    fun SetDefaultIME(): Int = checkHresult(abiIFECommon_4(ptr))
    fun InvokeWordRegDialog(pimedlg: CPointer<*>?): Int = checkHresult(abiIFECommon_5(ptr, pimedlg))
    fun InvokeWordRegDialog(pimedlg: CValuesRef<*>?): Int = memScoped { InvokeWordRegDialog(pimedlg?.getPointer(this)) }
    fun InvokeDictToolDialog(pimedlg: CPointer<*>?): Int = checkHresult(abiIFECommon_6(ptr, pimedlg))
    fun InvokeDictToolDialog(pimedlg: CValuesRef<*>?): Int = memScoped { InvokeDictToolDialog(pimedlg?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19f7151u, 0xe6dbu, 0x11d0u, 0x83c300c04fddb82euL)
    }
}

interface IFECommonImpl {
    fun IsDefaultIME(szName: COpaquePointer?, cszName: Int): Int
    fun SetDefaultIME(): Int
    fun InvokeWordRegDialog(pimedlg: COpaquePointer?): Int
    fun InvokeDictToolDialog(pimedlg: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19f7151u, 0xe6dbu, 0x11d0u, 0x83c300c04fddb82euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x19f7151u, 0xe6dbu, 0x11d0u, 0x83c300c04fddb82euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IFECommonImpl).IsDefaultIME(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFECommonImpl).SetDefaultIME() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFECommonImpl).InvokeWordRegDialog(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFECommonImpl).InvokeDictToolDialog(a0) } },
            ))
        }
    }
}

private fun abiIFEDictionary_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFEDictionary_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFEDictionary_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIFEDictionary_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFEDictionary_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFEDictionary_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: UInt, a5: UInt, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4.toInt(), a5.toInt(), address(a6), a7.toInt(), address(a8))

private fun abiIFEDictionary_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIFEDictionary_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFEDictionary_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFEDictionary_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFEDictionary_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFEDictionary_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFEDictionary_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFEDictionary_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: Int, a7: UInt, a8: CPointer<*>?, a9: UInt, a10: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), a5.toInt(), a6, a7.toInt(), address(a8), a9.toInt(), address(a10))

private fun abiIFEDictionary_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIFEDictionary_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIFEDictionary_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IFEDictionary(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Open(pchDictPath: CPointer<*>?, pshf: CPointer<*>?): Int = checkHresult(abiIFEDictionary_3(ptr, pchDictPath, pshf))
    fun Open(pchDictPath: CValuesRef<*>?, pshf: CValuesRef<*>?): Int = memScoped { Open(pchDictPath?.getPointer(this), pshf?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIFEDictionary_4(ptr))
    fun GetHeader(pchDictPath: CPointer<*>?, pshf: CPointer<*>?, pjfmt: CPointer<*>?, pulType: CPointer<*>?): Int = checkHresult(abiIFEDictionary_5(ptr, pchDictPath, pshf, pjfmt, pulType))
    fun GetHeader(pchDictPath: CValuesRef<*>?, pshf: CValuesRef<*>?, pjfmt: CValuesRef<*>?, pulType: CValuesRef<*>?): Int = memScoped { GetHeader(pchDictPath?.getPointer(this), pshf?.getPointer(this), pjfmt?.getPointer(this), pulType?.getPointer(this)) }
    fun DisplayProperty(hwnd: CPointer<*>?): Int = checkHresult(abiIFEDictionary_6(ptr, hwnd))
    fun DisplayProperty(hwnd: CValuesRef<*>?): Int = memScoped { DisplayProperty(hwnd?.getPointer(this)) }
    fun GetPosTable(prgPosTbl: CPointer<*>?, pcPosTbl: CPointer<*>?): Int = checkHresult(abiIFEDictionary_7(ptr, prgPosTbl, pcPosTbl))
    fun GetPosTable(prgPosTbl: CValuesRef<*>?, pcPosTbl: CValuesRef<*>?): Int = memScoped { GetPosTable(prgPosTbl?.getPointer(this), pcPosTbl?.getPointer(this)) }
    fun GetWords(pwchFirst: CPointer<*>?, pwchLast: CPointer<*>?, pwchDisplay: CPointer<*>?, ulPos: UInt, ulSelect: UInt, ulWordSrc: UInt, pchBuffer: CPointer<*>?, cbBuffer: UInt, pcWrd: CPointer<*>?): Int = checkHresult(abiIFEDictionary_8(ptr, pwchFirst, pwchLast, pwchDisplay, ulPos, ulSelect, ulWordSrc, pchBuffer, cbBuffer, pcWrd))
    fun GetWords(pwchFirst: CValuesRef<*>?, pwchLast: CValuesRef<*>?, pwchDisplay: CValuesRef<*>?, ulPos: UInt, ulSelect: UInt, ulWordSrc: UInt, pchBuffer: CValuesRef<*>?, cbBuffer: UInt, pcWrd: CValuesRef<*>?): Int = memScoped { GetWords(pwchFirst?.getPointer(this), pwchLast?.getPointer(this), pwchDisplay?.getPointer(this), ulPos, ulSelect, ulWordSrc, pchBuffer?.getPointer(this), cbBuffer, pcWrd?.getPointer(this)) }
    fun NextWords(pchBuffer: CPointer<*>?, cbBuffer: UInt, pcWrd: CPointer<*>?): Int = checkHresult(abiIFEDictionary_9(ptr, pchBuffer, cbBuffer, pcWrd))
    fun NextWords(pchBuffer: CValuesRef<*>?, cbBuffer: UInt, pcWrd: CValuesRef<*>?): Int = memScoped { NextWords(pchBuffer?.getPointer(this), cbBuffer, pcWrd?.getPointer(this)) }
    fun Create(pchDictPath: CPointer<*>?, pshf: CPointer<*>?): Int = checkHresult(abiIFEDictionary_10(ptr, pchDictPath, pshf))
    fun Create(pchDictPath: CValuesRef<*>?, pshf: CValuesRef<*>?): Int = memScoped { Create(pchDictPath?.getPointer(this), pshf?.getPointer(this)) }
    fun SetHeader(pshf: CPointer<*>?): Int = checkHresult(abiIFEDictionary_11(ptr, pshf))
    fun SetHeader(pshf: CValuesRef<*>?): Int = memScoped { SetHeader(pshf?.getPointer(this)) }
    fun ExistWord(pwrd: CPointer<*>?): Int = checkHresult(abiIFEDictionary_12(ptr, pwrd))
    fun ExistWord(pwrd: CValuesRef<*>?): Int = memScoped { ExistWord(pwrd?.getPointer(this)) }
    fun ExistDependency(pdp: CPointer<*>?): Int = checkHresult(abiIFEDictionary_13(ptr, pdp))
    fun ExistDependency(pdp: CValuesRef<*>?): Int = memScoped { ExistDependency(pdp?.getPointer(this)) }
    fun RegisterWord(reg: Int, pwrd: CPointer<*>?): Int = checkHresult(abiIFEDictionary_14(ptr, reg, pwrd))
    fun RegisterWord(reg: Int, pwrd: CValuesRef<*>?): Int = memScoped { RegisterWord(reg, pwrd?.getPointer(this)) }
    fun RegisterDependency(reg: Int, pdp: CPointer<*>?): Int = checkHresult(abiIFEDictionary_15(ptr, reg, pdp))
    fun RegisterDependency(reg: Int, pdp: CValuesRef<*>?): Int = memScoped { RegisterDependency(reg, pdp?.getPointer(this)) }
    fun GetDependencies(pwchKakariReading: CPointer<*>?, pwchKakariDisplay: CPointer<*>?, ulKakariPos: UInt, pwchUkeReading: CPointer<*>?, pwchUkeDisplay: CPointer<*>?, ulUkePos: UInt, jrel: Int, ulWordSrc: UInt, pchBuffer: CPointer<*>?, cbBuffer: UInt, pcdp: CPointer<*>?): Int = checkHresult(abiIFEDictionary_16(ptr, pwchKakariReading, pwchKakariDisplay, ulKakariPos, pwchUkeReading, pwchUkeDisplay, ulUkePos, jrel, ulWordSrc, pchBuffer, cbBuffer, pcdp))
    fun GetDependencies(pwchKakariReading: CValuesRef<*>?, pwchKakariDisplay: CValuesRef<*>?, ulKakariPos: UInt, pwchUkeReading: CValuesRef<*>?, pwchUkeDisplay: CValuesRef<*>?, ulUkePos: UInt, jrel: Int, ulWordSrc: UInt, pchBuffer: CValuesRef<*>?, cbBuffer: UInt, pcdp: CValuesRef<*>?): Int = memScoped { GetDependencies(pwchKakariReading?.getPointer(this), pwchKakariDisplay?.getPointer(this), ulKakariPos, pwchUkeReading?.getPointer(this), pwchUkeDisplay?.getPointer(this), ulUkePos, jrel, ulWordSrc, pchBuffer?.getPointer(this), cbBuffer, pcdp?.getPointer(this)) }
    fun NextDependencies(pchBuffer: CPointer<*>?, cbBuffer: UInt, pcDp: CPointer<*>?): Int = checkHresult(abiIFEDictionary_17(ptr, pchBuffer, cbBuffer, pcDp))
    fun NextDependencies(pchBuffer: CValuesRef<*>?, cbBuffer: UInt, pcDp: CValuesRef<*>?): Int = memScoped { NextDependencies(pchBuffer?.getPointer(this), cbBuffer, pcDp?.getPointer(this)) }
    fun ConvertFromOldMSIME(pchDic: CPointer<*>?, pfnLog: CPointer<*>?, reg: Int): Int = checkHresult(abiIFEDictionary_18(ptr, pchDic, pfnLog, reg))
    fun ConvertFromOldMSIME(pchDic: CValuesRef<*>?, pfnLog: CValuesRef<*>?, reg: Int): Int = memScoped { ConvertFromOldMSIME(pchDic?.getPointer(this), pfnLog?.getPointer(this), reg) }
    fun ConvertFromUserToSys(): Int = checkHresult(abiIFEDictionary_19(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19f7153u, 0xe6dbu, 0x11d0u, 0x83c300c04fddb82euL)
    }
}

interface IFEDictionaryImpl {
    fun Open(pchDictPath: COpaquePointer?, pshf: COpaquePointer?): Int
    fun Close(): Int
    fun GetHeader(pchDictPath: COpaquePointer?, pshf: COpaquePointer?, pjfmt: COpaquePointer?, pulType: COpaquePointer?): Int
    fun DisplayProperty(hwnd: COpaquePointer?): Int
    fun GetPosTable(prgPosTbl: COpaquePointer?, pcPosTbl: COpaquePointer?): Int
    fun GetWords(pwchFirst: COpaquePointer?, pwchLast: COpaquePointer?, pwchDisplay: COpaquePointer?, ulPos: UInt, ulSelect: UInt, ulWordSrc: UInt, pchBuffer: COpaquePointer?, cbBuffer: UInt, pcWrd: COpaquePointer?): Int
    fun NextWords(pchBuffer: COpaquePointer?, cbBuffer: UInt, pcWrd: COpaquePointer?): Int
    fun Create(pchDictPath: COpaquePointer?, pshf: COpaquePointer?): Int
    fun SetHeader(pshf: COpaquePointer?): Int
    fun ExistWord(pwrd: COpaquePointer?): Int
    fun ExistDependency(pdp: COpaquePointer?): Int
    fun RegisterWord(reg: Int, pwrd: COpaquePointer?): Int
    fun RegisterDependency(reg: Int, pdp: COpaquePointer?): Int
    fun GetDependencies(pwchKakariReading: COpaquePointer?, pwchKakariDisplay: COpaquePointer?, ulKakariPos: UInt, pwchUkeReading: COpaquePointer?, pwchUkeDisplay: COpaquePointer?, ulUkePos: UInt, jrel: Int, ulWordSrc: UInt, pchBuffer: COpaquePointer?, cbBuffer: UInt, pcdp: COpaquePointer?): Int
    fun NextDependencies(pchBuffer: COpaquePointer?, cbBuffer: UInt, pcDp: COpaquePointer?): Int
    fun ConvertFromOldMSIME(pchDic: COpaquePointer?, pfnLog: COpaquePointer?, reg: Int): Int
    fun ConvertFromUserToSys(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19f7153u, 0xe6dbu, 0x11d0u, 0x83c300c04fddb82euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x19f7153u, 0xe6dbu, 0x11d0u, 0x83c300c04fddb82euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFEDictionaryImpl).Open(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFEDictionaryImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IFEDictionaryImpl).GetHeader(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFEDictionaryImpl).DisplayProperty(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFEDictionaryImpl).GetPosTable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer? -> implemented(self) { (it as IFEDictionaryImpl).GetWords(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFEDictionaryImpl).NextWords(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFEDictionaryImpl).Create(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFEDictionaryImpl).SetHeader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFEDictionaryImpl).ExistWord(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFEDictionaryImpl).ExistDependency(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFEDictionaryImpl).RegisterWord(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IFEDictionaryImpl).RegisterDependency(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: Int, a7: UInt, a8: COpaquePointer?, a9: UInt, a10: COpaquePointer? -> implemented(self) { (it as IFEDictionaryImpl).GetDependencies(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFEDictionaryImpl).NextDependencies(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IFEDictionaryImpl).ConvertFromOldMSIME(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFEDictionaryImpl).ConvertFromUserToSys() } },
            ))
        }
    }
}

private fun abiIFELanguage_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFELanguage_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFELanguage_5(self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, address(a3), address(a4), address(a5))

private fun abiIFELanguage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFELanguage_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIFELanguage_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

open class IFELanguage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Open(): Int = checkHresult(abiIFELanguage_3(ptr))
    fun Close(): Int = checkHresult(abiIFELanguage_4(ptr))
    fun GetJMorphResult(dwRequest: UInt, dwCMode: UInt, cwchInput: Int, pwchInput: CPointer<*>?, pfCInfo: CPointer<*>?, ppResult: CPointer<*>?): Int = checkHresult(abiIFELanguage_5(ptr, dwRequest, dwCMode, cwchInput, pwchInput, pfCInfo, ppResult))
    fun GetJMorphResult(dwRequest: UInt, dwCMode: UInt, cwchInput: Int, pwchInput: CValuesRef<*>?, pfCInfo: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { GetJMorphResult(dwRequest, dwCMode, cwchInput, pwchInput?.getPointer(this), pfCInfo?.getPointer(this), ppResult?.getPointer(this)) }
    fun GetConversionModeCaps(pdwCaps: CPointer<*>?): Int = checkHresult(abiIFELanguage_6(ptr, pdwCaps))
    fun GetConversionModeCaps(pdwCaps: CValuesRef<*>?): Int = memScoped { GetConversionModeCaps(pdwCaps?.getPointer(this)) }
    fun GetPhonetic(string: CPointer<*>?, start: Int, length: Int, phonetic: CPointer<*>?): Int = checkHresult(abiIFELanguage_7(ptr, string, start, length, phonetic))
    fun GetPhonetic(string: CValuesRef<*>?, start: Int, length: Int, phonetic: CValuesRef<*>?): Int = memScoped { GetPhonetic(string?.getPointer(this), start, length, phonetic?.getPointer(this)) }
    fun GetConversion(string: CPointer<*>?, start: Int, length: Int, result: CPointer<*>?): Int = checkHresult(abiIFELanguage_8(ptr, string, start, length, result))
    fun GetConversion(string: CValuesRef<*>?, start: Int, length: Int, result: CValuesRef<*>?): Int = memScoped { GetConversion(string?.getPointer(this), start, length, result?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19f7152u, 0xe6dbu, 0x11d0u, 0x83c300c04fddb82euL)
    }
}

interface IFELanguageImpl {
    fun Open(): Int
    fun Close(): Int
    fun GetJMorphResult(dwRequest: UInt, dwCMode: UInt, cwchInput: Int, pwchInput: COpaquePointer?, pfCInfo: COpaquePointer?, ppResult: COpaquePointer?): Int
    fun GetConversionModeCaps(pdwCaps: COpaquePointer?): Int
    fun GetPhonetic(string: COpaquePointer?, start: Int, length: Int, phonetic: COpaquePointer?): Int
    fun GetConversion(string: COpaquePointer?, start: Int, length: Int, result: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19f7152u, 0xe6dbu, 0x11d0u, 0x83c300c04fddb82euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x19f7152u, 0xe6dbu, 0x11d0u, 0x83c300c04fddb82euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFELanguageImpl).Open() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IFELanguageImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IFELanguageImpl).GetJMorphResult(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFELanguageImpl).GetConversionModeCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IFELanguageImpl).GetPhonetic(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IFELanguageImpl).GetConversion(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIImePad_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: ULong, a3: Long): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toLong(), a3)

open class IImePad(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Request(pIImePadApplet: CPointer<*>?, reqId: Int, wParam: ULong, lParam: Long): Int = checkHresult(abiIImePad_3(ptr, pIImePadApplet, reqId, wParam, lParam))
    fun Request(pIImePadApplet: CValuesRef<*>?, reqId: Int, wParam: ULong, lParam: Long): Int = memScoped { Request(pIImePadApplet?.getPointer(this), reqId, wParam, lParam) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d8e643au, 0xc3a9u, 0x11d1u, 0xafef00805f0c8b6duL)
    }
}

interface IImePadImpl {
    fun Request(pIImePadApplet: COpaquePointer?, reqId: Int, wParam: ULong, lParam: Long): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d8e643au, 0xc3a9u, 0x11d1u, 0xafef00805f0c8b6duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5d8e643au, 0xc3a9u, 0x11d1u, 0xafef00805f0c8b6duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: ULong, a3: Long -> implemented(self) { (it as IImePadImpl).Request(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIImePadApplet_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImePadApplet_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIImePadApplet_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImePadApplet_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIImePadApplet_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: ULong, a3: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toLong(), a3)

open class IImePadApplet(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(lpIImePad: CPointer<*>?): Int = checkHresult(abiIImePadApplet_3(ptr, lpIImePad))
    fun Initialize(lpIImePad: CValuesRef<*>?): Int = memScoped { Initialize(lpIImePad?.getPointer(this)) }
    fun Terminate(): Int = checkHresult(abiIImePadApplet_4(ptr))
    fun GetAppletConfig(lpAppletCfg: CPointer<*>?): Int = checkHresult(abiIImePadApplet_5(ptr, lpAppletCfg))
    fun GetAppletConfig(lpAppletCfg: CValuesRef<*>?): Int = memScoped { GetAppletConfig(lpAppletCfg?.getPointer(this)) }
    fun CreateUI(hwndParent: CPointer<*>?, lpImeAppletUI: CPointer<*>?): Int = checkHresult(abiIImePadApplet_6(ptr, hwndParent, lpImeAppletUI))
    fun CreateUI(hwndParent: CValuesRef<*>?, lpImeAppletUI: CValuesRef<*>?): Int = memScoped { CreateUI(hwndParent?.getPointer(this), lpImeAppletUI?.getPointer(this)) }
    fun Notify(lpImePad: CPointer<*>?, notify: Int, wParam: ULong, lParam: Long): Int = checkHresult(abiIImePadApplet_7(ptr, lpImePad, notify, wParam, lParam))
    fun Notify(lpImePad: CValuesRef<*>?, notify: Int, wParam: ULong, lParam: Long): Int = memScoped { Notify(lpImePad?.getPointer(this), notify, wParam, lParam) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d8e643bu, 0xc3a9u, 0x11d1u, 0xafef00805f0c8b6duL)
    }
}

interface IImePadAppletImpl {
    fun Initialize(lpIImePad: COpaquePointer?): Int
    fun Terminate(): Int
    fun GetAppletConfig(lpAppletCfg: COpaquePointer?): Int
    fun CreateUI(hwndParent: COpaquePointer?, lpImeAppletUI: COpaquePointer?): Int
    fun Notify(lpImePad: COpaquePointer?, notify: Int, wParam: ULong, lParam: Long): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d8e643bu, 0xc3a9u, 0x11d1u, 0xafef00805f0c8b6duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5d8e643bu, 0xc3a9u, 0x11d1u, 0xafef00805f0c8b6duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImePadAppletImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IImePadAppletImpl).Terminate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImePadAppletImpl).GetAppletConfig(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IImePadAppletImpl).CreateUI(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: ULong, a3: Long -> implemented(self) { (it as IImePadAppletImpl).Notify(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIImePlugInDictDictionaryList_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIImePlugInDictDictionaryList_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IImePlugInDictDictionaryList(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDictionariesInUse(prgDictionaryGUID: CPointer<*>?, prgDateCreated: CPointer<*>?, prgfEncrypted: CPointer<*>?): Int = checkHresult(abiIImePlugInDictDictionaryList_3(ptr, prgDictionaryGUID, prgDateCreated, prgfEncrypted))
    fun GetDictionariesInUse(prgDictionaryGUID: CValuesRef<*>?, prgDateCreated: CValuesRef<*>?, prgfEncrypted: CValuesRef<*>?): Int = memScoped { GetDictionariesInUse(prgDictionaryGUID?.getPointer(this), prgDateCreated?.getPointer(this), prgfEncrypted?.getPointer(this)) }
    fun DeleteDictionary(bstrDictionaryGUID: CPointer<*>?): Int = checkHresult(abiIImePlugInDictDictionaryList_4(ptr, bstrDictionaryGUID))
    fun DeleteDictionary(bstrDictionaryGUID: CValuesRef<*>?): Int = memScoped { DeleteDictionary(bstrDictionaryGUID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98752974u, 0xb0a6u, 0x489bu, 0x8f6fbff3769c8eebuL)
    }
}

interface IImePlugInDictDictionaryListImpl {
    fun GetDictionariesInUse(prgDictionaryGUID: COpaquePointer?, prgDateCreated: COpaquePointer?, prgfEncrypted: COpaquePointer?): Int
    fun DeleteDictionary(bstrDictionaryGUID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98752974u, 0xb0a6u, 0x489bu, 0x8f6fbff3769c8eebuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x98752974u, 0xb0a6u, 0x489bu, 0x8f6fbff3769c8eebuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IImePlugInDictDictionaryListImpl).GetDictionariesInUse(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImePlugInDictDictionaryListImpl).DeleteDictionary(a0) } },
            ))
        }
    }
}

private fun abiIImeSpecifyApplets_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IImeSpecifyApplets(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAppletIIDList(refiid: CPointer<*>?, lpIIDList: CPointer<*>?): Int = checkHresult(abiIImeSpecifyApplets_3(ptr, refiid, lpIIDList))
    fun GetAppletIIDList(refiid: CValuesRef<*>?, lpIIDList: CValuesRef<*>?): Int = memScoped { GetAppletIIDList(refiid?.getPointer(this), lpIIDList?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d8e643cu, 0xc3a9u, 0x11d1u, 0xafef00805f0c8b6duL)
    }
}

interface IImeSpecifyAppletsImpl {
    fun GetAppletIIDList(refiid: COpaquePointer?, lpIIDList: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d8e643cu, 0xc3a9u, 0x11d1u, 0xafef00805f0c8b6duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5d8e643cu, 0xc3a9u, 0x11d1u, 0xafef00805f0c8b6duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IImeSpecifyAppletsImpl).GetAppletIIDList(a0, a1) } },
            ))
        }
    }
}

class IMEAPPLETCFG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(232, 8)

    var dwConfig: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val wchTitle: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val wchTitleFontFace: CPointer<UShortVar> get() = arrayMemberAt(132L)
    var dwCharSet: UInt
        get() = memberAt<UIntVar>(196L).value
        set(value) {
            memberAt<UIntVar>(196L).value = value
        }
    var iCategory: Int
        get() = memberAt<IntVar>(200L).value
        set(value) {
            memberAt<IntVar>(200L).value = value
        }
    var hIcon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var langID: UShort
        get() = memberAt<UShortVar>(216L).value
        set(value) {
            memberAt<UShortVar>(216L).value = value
        }
    var dummy: UShort
        get() = memberAt<UShortVar>(218L).value
        set(value) {
            memberAt<UShortVar>(218L).value = value
        }
    var lReserved1: Long
        get() = memberAt<LongVar>(224L).value
        set(value) {
            memberAt<LongVar>(224L).value = value
        }
}

class IMEAPPLETUI(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwStyle: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var width: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var height: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var minWidth: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var minHeight: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var maxWidth: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var maxHeight: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var lReserved1: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var lReserved2: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
}

class IMECHARINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var wch: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var dwCharInfo: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class IMECHARPOSITION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCharPos: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val pt: platform.windows.POINT get() = memberAt(8L)
    var cLineHeight: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val rcDocument: platform.windows.RECT get() = memberAt(20L)
}

class IMECOMPOSITIONSTRINGINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var iCompStrLen: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var iCaretPos: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var iEditStart: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var iEditLen: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var iTargetStart: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var iTargetLen: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class IMEDLG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var cbIMEDLG: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var lpwstrWord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var nTabId: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class IMEDP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(92, 1)

    val wrdModifier: IMEWRD get() = memberAt(0L)
    val wrdModifiee: IMEWRD get() = memberAt(44L)
    var relID: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
}

class IMEFAREASTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dwData: CPointer<UIntVar> get() = arrayMemberAt(8L)
}

typealias IMEFMT = Int

const val IFED_UNKNOWN: Int = 0

const val IFED_MSIME2_BIN_SYSTEM: Int = 1

const val IFED_MSIME2_BIN_USER: Int = 2

const val IFED_MSIME2_TEXT_USER: Int = 3

const val IFED_MSIME95_BIN_SYSTEM: Int = 4

const val IFED_MSIME95_BIN_USER: Int = 5

const val IFED_MSIME95_TEXT_USER: Int = 6

const val IFED_MSIME97_BIN_SYSTEM: Int = 7

const val IFED_MSIME97_BIN_USER: Int = 8

const val IFED_MSIME97_TEXT_USER: Int = 9

const val IFED_MSIME98_BIN_SYSTEM: Int = 10

const val IFED_MSIME98_BIN_USER: Int = 11

const val IFED_MSIME98_TEXT_USER: Int = 12

const val IFED_ACTIVE_DICT: Int = 13

const val IFED_ATOK9: Int = 14

const val IFED_ATOK10: Int = 15

const val IFED_NEC_AI_: Int = 16

const val IFED_WX_II: Int = 17

const val IFED_WX_III: Int = 18

const val IFED_VJE_20: Int = 19

const val IFED_MSIME98_SYSTEM_CE: Int = 20

const val IFED_MSIME_BIN_SYSTEM: Int = 21

const val IFED_MSIME_BIN_USER: Int = 22

const val IFED_MSIME_TEXT_USER: Int = 23

const val IFED_PIME2_BIN_USER: Int = 24

const val IFED_PIME2_BIN_SYSTEM: Int = 25

const val IFED_PIME2_BIN_STANDARD_SYSTEM: Int = 26

class IMEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwPrivateDataSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fdwProperty: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fdwConversionCaps: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fdwSentenceCaps: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var fdwUICaps: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var fdwSCSCaps: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var fdwSelectCaps: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class IMEITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var iType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var lpItemData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class IMEITEMCANDIDATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var uCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val imeItem: CPointer<IMEITEM> get() = arrayMemberAt(8L)
}

class IMEKMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    var cbSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var hIMC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var cKeyList: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pKeyList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class IMEKMSFUNCDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(266, 1)

    var cbSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var idLang: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var dwControl: UInt
        get() = memberAt<UIntVar>(6L).value
        set(value) {
            memberAt<UIntVar>(6L).value = value
        }
    val pwszDescription: CPointer<UShortVar> get() = arrayMemberAt(10L)
}

class IMEKMSINIT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var cbSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var hWnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
}

class IMEKMSINVK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var cbSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var hIMC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var dwControl: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class IMEKMSKEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(78, 1)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        var dwControl: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var dwNotUsed: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(62, 1)

        val pwszDscr: CPointer<UShortVar> get() = arrayMemberAt(0L)
        val pwszNoUse: CPointer<UShortVar> get() = arrayMemberAt(0L)
    }

    var dwStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwCompStatus: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwVKEY: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(12L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(16L)
}

class IMEKMSKMP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(30, 1)

    var cbSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var hIMC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var idLang: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var wVKStart: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var wVKEnd: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var cKeyList: Int
        get() = memberAt<IntVar>(18L).value
        set(value) {
            memberAt<IntVar>(18L).value = value
        }
    var pKeyList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(22L).value
        set(value) {
            memberAt<COpaquePointerVar>(22L).value = value
        }
}

class IMEKMSNTFY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    var cbSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var hIMC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var fSelect: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class IMEMENUITEMINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fState: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var wID: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var hbmpChecked: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hbmpUnchecked: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwItemData: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val szString: CPointer<ByteVar> get() = arrayMemberAt(36L)
    var hbmpItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
}

class IMEMENUITEMINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(208, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fState: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var wID: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var hbmpChecked: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hbmpUnchecked: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwItemData: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val szString: CPointer<UShortVar> get() = arrayMemberAt(36L)
    var hbmpItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
}

typealias IMEREG = Int

const val IFED_REG_HEAD: Int = 0

const val IFED_REG_TAIL: Int = 1

const val IFED_REG_DEL: Int = 2

typealias IMEREL = Int

const val IFED_REL_NONE: Int = 0

const val IFED_REL_NO: Int = 1

const val IFED_REL_GA: Int = 2

const val IFED_REL_WO: Int = 3

const val IFED_REL_NI: Int = 4

const val IFED_REL_DE: Int = 5

const val IFED_REL_YORI: Int = 6

const val IFED_REL_KARA: Int = 7

const val IFED_REL_MADE: Int = 8

const val IFED_REL_HE: Int = 9

const val IFED_REL_TO: Int = 10

const val IFED_REL_IDEOM: Int = 11

const val IFED_REL_FUKU_YOUGEN: Int = 12

const val IFED_REL_KEIYOU_YOUGEN: Int = 13

const val IFED_REL_KEIDOU1_YOUGEN: Int = 14

const val IFED_REL_KEIDOU2_YOUGEN: Int = 15

const val IFED_REL_TAIGEN: Int = 16

const val IFED_REL_YOUGEN: Int = 17

const val IFED_REL_RENTAI_MEI: Int = 18

const val IFED_REL_RENSOU: Int = 19

const val IFED_REL_KEIYOU_TO_YOUGEN: Int = 20

const val IFED_REL_KEIYOU_TARU_YOUGEN: Int = 21

const val IFED_REL_UNKNOWN1: Int = 22

const val IFED_REL_UNKNOWN2: Int = 23

const val IFED_REL_ALL: Int = 24

class IMESHF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(436, 1)

    var cbShf: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var verDic: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val szTitle: CPointer<ByteVar> get() = arrayMemberAt(4L)
    val szDescription: CPointer<ByteVar> get() = arrayMemberAt(52L)
    val szCopyright: CPointer<ByteVar> get() = arrayMemberAt(308L)
}

class IMESTRINGCANDIDATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var uCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val lpwstr: CPointer<COpaquePointerVar> get() = arrayMemberAt(8L)
}

class IMESTRINGCANDIDATEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwFarEastId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpFarEastInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var fInfoMask: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var iSelIndex: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var uCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val lpwstr: CPointer<COpaquePointerVar> get() = arrayMemberAt(32L)
}

class IMESTRINGINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwFarEastId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpwstr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias IMEUCT = Int

const val IFED_UCT_NONE: Int = 0

const val IFED_UCT_STRING_SJIS: Int = 1

const val IFED_UCT_STRING_UNICODE: Int = 2

const val IFED_UCT_USER_DEFINED: Int = 3

const val IFED_UCT_MAX: Int = 4

class IMEWRD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 1)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            var nPos1: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var nPos2: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
        }

        var ulPos: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var pwchReading: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwchDisplay: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
    val rgulAttrs: CPointer<UIntVar> get() = arrayMemberAt(20L)
    var cbComment: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var uct: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var pvComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(36L).value
        set(value) {
            memberAt<COpaquePointerVar>(36L).value = value
        }
}

typealias IME_COMPOSITION_STRING = UInt

const val GCS_COMPREADSTR: UInt = 0x1u

const val GCS_COMPREADATTR: UInt = 0x2u

const val GCS_COMPREADCLAUSE: UInt = 0x4u

const val GCS_COMPSTR: UInt = 0x8u

const val GCS_COMPATTR: UInt = 0x10u

const val GCS_COMPCLAUSE: UInt = 0x20u

const val GCS_CURSORPOS: UInt = 0x80u

const val GCS_DELTASTART: UInt = 0x100u

const val GCS_RESULTREADSTR: UInt = 0x200u

const val GCS_RESULTREADCLAUSE: UInt = 0x400u

const val GCS_RESULTSTR: UInt = 0x800u

const val GCS_RESULTCLAUSE: UInt = 0x1000u

typealias IME_CONVERSION_MODE = UInt

const val IME_CMODE_ALPHANUMERIC: UInt = 0x0u

const val IME_CMODE_NATIVE: UInt = 0x1u

const val IME_CMODE_CHINESE: UInt = 0x1u

const val IME_CMODE_HANGUL: UInt = 0x1u

const val IME_CMODE_JAPANESE: UInt = 0x1u

const val IME_CMODE_KATAKANA: UInt = 0x2u

const val IME_CMODE_LANGUAGE: UInt = 0x3u

const val IME_CMODE_FULLSHAPE: UInt = 0x8u

const val IME_CMODE_ROMAN: UInt = 0x10u

const val IME_CMODE_CHARCODE: UInt = 0x20u

const val IME_CMODE_HANJACONVERT: UInt = 0x40u

const val IME_CMODE_NATIVESYMBOL: UInt = 0x80u

const val IME_CMODE_HANGEUL: UInt = 0x1u

const val IME_CMODE_SOFTKBD: UInt = 0x80u

const val IME_CMODE_NOCONVERSION: UInt = 0x100u

const val IME_CMODE_EUDC: UInt = 0x200u

const val IME_CMODE_SYMBOL: UInt = 0x400u

const val IME_CMODE_FIXED: UInt = 0x800u

const val IME_CMODE_RESERVED: UInt = 0xf0000000u

typealias IME_ESCAPE = UInt

const val IME_ESC_QUERY_SUPPORT: UInt = 0x3u

const val IME_ESC_RESERVED_FIRST: UInt = 0x4u

const val IME_ESC_RESERVED_LAST: UInt = 0x7ffu

const val IME_ESC_PRIVATE_FIRST: UInt = 0x800u

const val IME_ESC_PRIVATE_LAST: UInt = 0xfffu

const val IME_ESC_SEQUENCE_TO_INTERNAL: UInt = 0x1001u

const val IME_ESC_GET_EUDC_DICTIONARY: UInt = 0x1003u

const val IME_ESC_SET_EUDC_DICTIONARY: UInt = 0x1004u

const val IME_ESC_MAX_KEY: UInt = 0x1005u

const val IME_ESC_IME_NAME: UInt = 0x1006u

const val IME_ESC_SYNC_HOTKEY: UInt = 0x1007u

const val IME_ESC_HANJA_MODE: UInt = 0x1008u

const val IME_ESC_AUTOMATA: UInt = 0x1009u

const val IME_ESC_PRIVATE_HOTKEY: UInt = 0x100au

const val IME_ESC_GETHELPFILENAME: UInt = 0x100bu

typealias IME_HOTKEY_IDENTIFIER = UInt

const val IME_CHOTKEY_IME_NONIME_TOGGLE: UInt = 0x10u

const val IME_CHOTKEY_SHAPE_TOGGLE: UInt = 0x11u

const val IME_CHOTKEY_SYMBOL_TOGGLE: UInt = 0x12u

const val IME_JHOTKEY_CLOSE_OPEN: UInt = 0x30u

const val IME_KHOTKEY_SHAPE_TOGGLE: UInt = 0x50u

const val IME_KHOTKEY_HANJACONVERT: UInt = 0x51u

const val IME_KHOTKEY_ENGLISH: UInt = 0x52u

const val IME_THOTKEY_IME_NONIME_TOGGLE: UInt = 0x70u

const val IME_THOTKEY_SHAPE_TOGGLE: UInt = 0x71u

const val IME_THOTKEY_SYMBOL_TOGGLE: UInt = 0x72u

const val IME_ITHOTKEY_RESEND_RESULTSTR: UInt = 0x200u

const val IME_ITHOTKEY_PREVIOUS_COMPOSITION: UInt = 0x201u

const val IME_ITHOTKEY_UISTYLE_TOGGLE: UInt = 0x202u

const val IME_ITHOTKEY_RECONVERTSTRING: UInt = 0x203u

typealias IME_PAD_REQUEST_FLAGS = UInt

const val IMEPADREQ_INSERTSTRING: UInt = 0x1001u

const val IMEPADREQ_SENDCONTROL: UInt = 0x1004u

const val IMEPADREQ_SETAPPLETSIZE: UInt = 0x1008u

const val IMEPADREQ_GETCOMPOSITIONSTRING: UInt = 0x1006u

const val IMEPADREQ_GETCOMPOSITIONSTRINGINFO: UInt = 0x100cu

const val IMEPADREQ_DELETESTRING: UInt = 0x1010u

const val IMEPADREQ_CHANGESTRING: UInt = 0x1011u

const val IMEPADREQ_GETAPPLHWND: UInt = 0x1014u

const val IMEPADREQ_FORCEIMEPADWINDOWSHOW: UInt = 0x1015u

const val IMEPADREQ_POSTMODALNOTIFY: UInt = 0x1016u

const val IMEPADREQ_GETDEFAULTUILANGID: UInt = 0x1017u

const val IMEPADREQ_GETAPPLETUISTYLE: UInt = 0x1019u

const val IMEPADREQ_SETAPPLETUISTYLE: UInt = 0x101au

const val IMEPADREQ_ISAPPLETACTIVE: UInt = 0x101bu

const val IMEPADREQ_ISIMEPADWINDOWVISIBLE: UInt = 0x101cu

const val IMEPADREQ_SETAPPLETMINMAXSIZE: UInt = 0x101du

const val IMEPADREQ_GETCONVERSIONSTATUS: UInt = 0x101eu

const val IMEPADREQ_GETVERSION: UInt = 0x101fu

const val IMEPADREQ_GETCURRENTIMEINFO: UInt = 0x1020u

typealias IME_SENTENCE_MODE = UInt

const val IME_SMODE_NONE: UInt = 0x0u

const val IME_SMODE_PLAURALCLAUSE: UInt = 0x1u

const val IME_SMODE_SINGLECONVERT: UInt = 0x2u

const val IME_SMODE_AUTOMATIC: UInt = 0x4u

const val IME_SMODE_PHRASEPREDICT: UInt = 0x8u

const val IME_SMODE_CONVERSATION: UInt = 0x10u

const val IME_SMODE_RESERVED: UInt = 0xf000u

class INPUTCONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(352, 8)

    class _lfFont_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(92, 4)

        val A: windows.win32.graphics.gdi.LOGFONTA get() = memberAt(0L)
        val W: windows.win32.graphics.gdi.LOGFONTW get() = memberAt(0L)
    }

    var hWnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var fOpen: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val ptStatusWndPos: platform.windows.POINT get() = memberAt(12L)
    val ptSoftKbdPos: platform.windows.POINT get() = memberAt(20L)
    var fdwConversion: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var fdwSentence: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val lfFont: _lfFont_e__Union get() = memberAt(36L)
    val cfCompForm: COMPOSITIONFORM get() = memberAt(128L)
    val cfCandForm: CPointer<CANDIDATEFORM> get() = arrayMemberAt(156L)
    var hCompStr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(288L).value
        set(value) {
            memberAt<COpaquePointerVar>(288L).value = value
        }
    var hCandInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(296L).value
        set(value) {
            memberAt<COpaquePointerVar>(296L).value = value
        }
    var hGuideLine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(304L).value
        set(value) {
            memberAt<COpaquePointerVar>(304L).value = value
        }
    var hPrivate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(312L).value
        set(value) {
            memberAt<COpaquePointerVar>(312L).value = value
        }
    var dwNumMsgBuf: UInt
        get() = memberAt<UIntVar>(320L).value
        set(value) {
            memberAt<UIntVar>(320L).value = value
        }
    var hMsgBuf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(328L).value
        set(value) {
            memberAt<COpaquePointerVar>(328L).value = value
        }
    var fdwInit: UInt
        get() = memberAt<UIntVar>(336L).value
        set(value) {
            memberAt<UIntVar>(336L).value = value
        }
    val dwReserve: CPointer<UIntVar> get() = arrayMemberAt(340L)
}

class MORRSLT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(78, 1)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        var pwchRead: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pwchComp: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var cchRead: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var cchComp: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    class _Anonymous3_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        var pchReadIdxWDD: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pchCompIdxWDD: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwchOutput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var cchOutput: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(14L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(22L)
    var pchInputPos: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pchOutputIdxWDD: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val Anonymous3: _Anonymous3_e__Union get() = memberAt(40L)
    var paMonoRubyPos: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pWDD: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cWDD: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var pPrivate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(68L).value
        set(value) {
            memberAt<COpaquePointerVar>(68L).value = value
        }
    val BLKBuff: CPointer<UShortVar> get() = arrayMemberAt(76L)
}

typealias NOTIFY_IME_ACTION = UInt

const val NI_CHANGECANDIDATELIST: UInt = 0x13u

const val NI_CLOSECANDIDATE: UInt = 0x11u

const val NI_COMPOSITIONSTR: UInt = 0x15u

const val NI_IMEMENUSELECTED: UInt = 0x18u

const val NI_OPENCANDIDATE: UInt = 0x10u

const val NI_SELECTCANDIDATESTR: UInt = 0x12u

const val NI_SETCANDIDATE_PAGESIZE: UInt = 0x17u

const val NI_SETCANDIDATE_PAGESTART: UInt = 0x16u

typealias NOTIFY_IME_INDEX = UInt

const val CPS_CANCEL: UInt = 0x4u

const val CPS_COMPLETE: UInt = 0x1u

const val CPS_CONVERT: UInt = 0x2u

const val CPS_REVERT: UInt = 0x3u

class POSTBL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 1)

    var nPos: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var szName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(2L).value
        set(value) {
            memberAt<COpaquePointerVar>(2L).value = value
        }
}

class RECONVERTSTRING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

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
    var dwStrLen: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwStrOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwCompStrLen: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwCompStrOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwTargetStrLen: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwTargetStrOffset: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class REGISTERWORDA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var lpReading: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpWord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class REGISTERWORDW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var lpReading: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpWord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias SET_COMPOSITION_STRING_TYPE = UInt

const val SCS_SETSTR: UInt = 0x9u

const val SCS_CHANGEATTR: UInt = 0x12u

const val SCS_CHANGECLAUSE: UInt = 0x24u

const val SCS_SETRECONVERTSTRING: UInt = 0x10000u

const val SCS_QUERYRECONVERTSTRING: UInt = 0x20000u

class SOFTKBDDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(516, 4)

    var uCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val wCode: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class STYLEBUFA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var dwStyle: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val szDescription: CPointer<ByteVar> get() = arrayMemberAt(4L)
}

class STYLEBUFW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(68, 4)

    var dwStyle: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val szDescription: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class TRANSMSG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var message: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wParam: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

class TRANSMSGLIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var uMsgCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val TransMsg: CPointer<TRANSMSG> get() = arrayMemberAt(8L)
}

class WDD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 1)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var wReadPos: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var wCompPos: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var cchRead: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var cchComp: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var wDispPos: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(2L)
    var cchDisp: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(6L)
    var WDD_nReserve1: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var nPos: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var _bitfield: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var pReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

