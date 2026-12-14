@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.controls.richedit

import kotlinx.cinterop.*
import windows.runtime.*

const val cchTextLimitDefault: UInt = 0x7fffu

const val MSFTEDIT_CLASS: String = "RICHEDIT50W"

const val CERICHEDIT_CLASSA: String = "RichEditCEA"

const val CERICHEDIT_CLASSW: String = "RichEditCEW"

const val RICHEDIT_CLASSA: String = "RichEdit20A"

const val RICHEDIT_CLASS10A: String = "RICHEDIT"

const val RICHEDIT_CLASSW: String = "RichEdit20W"

const val RICHEDIT_CLASS: String = "RichEdit20W"

const val EM_CANPASTE: UInt = 0x432u

const val EM_DISPLAYBAND: UInt = 0x433u

const val EM_EXGETSEL: UInt = 0x434u

const val EM_EXLIMITTEXT: UInt = 0x435u

const val EM_EXLINEFROMCHAR: UInt = 0x436u

const val EM_EXSETSEL: UInt = 0x437u

const val EM_FINDTEXT: UInt = 0x438u

const val EM_FORMATRANGE: UInt = 0x439u

const val EM_GETCHARFORMAT: UInt = 0x43au

const val EM_GETEVENTMASK: UInt = 0x43bu

const val EM_GETOLEINTERFACE: UInt = 0x43cu

const val EM_GETPARAFORMAT: UInt = 0x43du

const val EM_GETSELTEXT: UInt = 0x43eu

const val EM_HIDESELECTION: UInt = 0x43fu

const val EM_PASTESPECIAL: UInt = 0x440u

const val EM_REQUESTRESIZE: UInt = 0x441u

const val EM_SELECTIONTYPE: UInt = 0x442u

const val EM_SETBKGNDCOLOR: UInt = 0x443u

const val EM_SETCHARFORMAT: UInt = 0x444u

const val EM_SETEVENTMASK: UInt = 0x445u

const val EM_SETOLECALLBACK: UInt = 0x446u

const val EM_SETPARAFORMAT: UInt = 0x447u

const val EM_SETTARGETDEVICE: UInt = 0x448u

const val EM_STREAMIN: UInt = 0x449u

const val EM_STREAMOUT: UInt = 0x44au

const val EM_GETTEXTRANGE: UInt = 0x44bu

const val EM_FINDWORDBREAK: UInt = 0x44cu

const val EM_SETOPTIONS: UInt = 0x44du

const val EM_GETOPTIONS: UInt = 0x44eu

const val EM_FINDTEXTEX: UInt = 0x44fu

const val EM_GETWORDBREAKPROCEX: UInt = 0x450u

const val EM_SETWORDBREAKPROCEX: UInt = 0x451u

const val EM_SETUNDOLIMIT: UInt = 0x452u

const val EM_REDO: UInt = 0x454u

const val EM_CANREDO: UInt = 0x455u

const val EM_GETUNDONAME: UInt = 0x456u

const val EM_GETREDONAME: UInt = 0x457u

const val EM_STOPGROUPTYPING: UInt = 0x458u

const val EM_SETTEXTMODE: UInt = 0x459u

const val EM_GETTEXTMODE: UInt = 0x45au

const val EM_AUTOURLDETECT: UInt = 0x45bu

const val AURL_ENABLEURL: UInt = 0x1u

const val AURL_ENABLEEMAILADDR: UInt = 0x2u

const val AURL_ENABLETELNO: UInt = 0x4u

const val AURL_ENABLEEAURLS: UInt = 0x8u

const val AURL_ENABLEDRIVELETTERS: UInt = 0x10u

const val AURL_DISABLEMIXEDLGC: UInt = 0x20u

const val EM_GETAUTOURLDETECT: UInt = 0x45cu

const val EM_SETPALETTE: UInt = 0x45du

const val EM_GETTEXTEX: UInt = 0x45eu

const val EM_GETTEXTLENGTHEX: UInt = 0x45fu

const val EM_SHOWSCROLLBAR: UInt = 0x460u

const val EM_SETTEXTEX: UInt = 0x461u

const val EM_SETPUNCTUATION: UInt = 0x464u

const val EM_GETPUNCTUATION: UInt = 0x465u

const val EM_SETWORDWRAPMODE: UInt = 0x466u

const val EM_GETWORDWRAPMODE: UInt = 0x467u

const val EM_SETIMECOLOR: UInt = 0x468u

const val EM_GETIMECOLOR: UInt = 0x469u

const val EM_SETIMEOPTIONS: UInt = 0x46au

const val EM_GETIMEOPTIONS: UInt = 0x46bu

const val EM_CONVPOSITION: UInt = 0x46cu

const val EM_SETLANGOPTIONS: UInt = 0x478u

const val EM_GETLANGOPTIONS: UInt = 0x479u

const val EM_GETIMECOMPMODE: UInt = 0x47au

const val EM_FINDTEXTW: UInt = 0x47bu

const val EM_FINDTEXTEXW: UInt = 0x47cu

const val EM_RECONVERSION: UInt = 0x47du

const val EM_SETIMEMODEBIAS: UInt = 0x47eu

const val EM_GETIMEMODEBIAS: UInt = 0x47fu

const val EM_SETBIDIOPTIONS: UInt = 0x4c8u

const val EM_GETBIDIOPTIONS: UInt = 0x4c9u

const val EM_SETTYPOGRAPHYOPTIONS: UInt = 0x4cau

const val EM_GETTYPOGRAPHYOPTIONS: UInt = 0x4cbu

const val EM_SETEDITSTYLE: UInt = 0x4ccu

const val EM_GETEDITSTYLE: UInt = 0x4cdu

const val SES_EMULATESYSEDIT: UInt = 0x1u

const val SES_BEEPONMAXTEXT: UInt = 0x2u

const val SES_EXTENDBACKCOLOR: UInt = 0x4u

const val SES_MAPCPS: UInt = 0x8u

const val SES_HYPERLINKTOOLTIPS: UInt = 0x8u

const val SES_EMULATE10: UInt = 0x10u

const val SES_DEFAULTLATINLIGA: UInt = 0x10u

const val SES_USECRLF: UInt = 0x20u

const val SES_NOFOCUSLINKNOTIFY: UInt = 0x20u

const val SES_USEAIMM: UInt = 0x40u

const val SES_NOIME: UInt = 0x80u

const val SES_ALLOWBEEPS: UInt = 0x100u

const val SES_UPPERCASE: UInt = 0x200u

const val SES_LOWERCASE: UInt = 0x400u

const val SES_NOINPUTSEQUENCECHK: UInt = 0x800u

const val SES_BIDI: UInt = 0x1000u

const val SES_SCROLLONKILLFOCUS: UInt = 0x2000u

const val SES_XLTCRCRLFTOCR: UInt = 0x4000u

const val SES_DRAFTMODE: UInt = 0x8000u

const val SES_USECTF: UInt = 0x10000u

const val SES_HIDEGRIDLINES: UInt = 0x20000u

const val SES_USEATFONT: UInt = 0x40000u

const val SES_CUSTOMLOOK: UInt = 0x80000u

const val SES_LBSCROLLNOTIFY: UInt = 0x100000u

const val SES_CTFALLOWEMBED: UInt = 0x200000u

const val SES_CTFALLOWSMARTTAG: UInt = 0x400000u

const val SES_CTFALLOWPROOFING: UInt = 0x800000u

const val SES_LOGICALCARET: UInt = 0x1000000u

const val SES_WORDDRAGDROP: UInt = 0x2000000u

const val SES_SMARTDRAGDROP: UInt = 0x4000000u

const val SES_MULTISELECT: UInt = 0x8000000u

const val SES_CTFNOLOCK: UInt = 0x10000000u

const val SES_NOEALINEHEIGHTADJUST: UInt = 0x20000000u

const val SES_MAX: UInt = 0x20000000u

const val IMF_AUTOKEYBOARD: UInt = 0x1u

const val IMF_AUTOFONT: UInt = 0x2u

const val IMF_IMECANCELCOMPLETE: UInt = 0x4u

const val IMF_IMEALWAYSSENDNOTIFY: UInt = 0x8u

const val IMF_AUTOFONTSIZEADJUST: UInt = 0x10u

const val IMF_UIFONTS: UInt = 0x20u

const val IMF_NOIMPLICITLANG: UInt = 0x40u

const val IMF_DUALFONT: UInt = 0x80u

const val IMF_NOKBDLIDFIXUP: UInt = 0x200u

const val IMF_NORTFFONTSUBSTITUTE: UInt = 0x400u

const val IMF_SPELLCHECKING: UInt = 0x800u

const val IMF_TKBPREDICTION: UInt = 0x1000u

const val IMF_IMEUIINTEGRATION: UInt = 0x2000u

const val ICM_NOTOPEN: UInt = 0x0u

const val ICM_LEVEL3: UInt = 0x1u

const val ICM_LEVEL2: UInt = 0x2u

const val ICM_LEVEL2_5: UInt = 0x3u

const val ICM_LEVEL2_SUI: UInt = 0x4u

const val ICM_CTF: UInt = 0x5u

const val TO_ADVANCEDTYPOGRAPHY: UInt = 0x1u

const val TO_SIMPLELINEBREAK: UInt = 0x2u

const val TO_DISABLECUSTOMTEXTOUT: UInt = 0x4u

const val TO_ADVANCEDLAYOUT: UInt = 0x8u

const val EM_OUTLINE: UInt = 0x4dcu

const val EM_GETSCROLLPOS: UInt = 0x4ddu

const val EM_SETSCROLLPOS: UInt = 0x4deu

const val EM_SETFONTSIZE: UInt = 0x4dfu

const val EM_GETZOOM: UInt = 0x4e0u

const val EM_SETZOOM: UInt = 0x4e1u

const val EM_GETVIEWKIND: UInt = 0x4e2u

const val EM_SETVIEWKIND: UInt = 0x4e3u

const val EM_GETPAGE: UInt = 0x4e4u

const val EM_SETPAGE: UInt = 0x4e5u

const val EM_GETHYPHENATEINFO: UInt = 0x4e6u

const val EM_SETHYPHENATEINFO: UInt = 0x4e7u

const val EM_GETPAGEROTATE: UInt = 0x4ebu

const val EM_SETPAGEROTATE: UInt = 0x4ecu

const val EM_GETCTFMODEBIAS: UInt = 0x4edu

const val EM_SETCTFMODEBIAS: UInt = 0x4eeu

const val EM_GETCTFOPENSTATUS: UInt = 0x4f0u

const val EM_SETCTFOPENSTATUS: UInt = 0x4f1u

const val EM_GETIMECOMPTEXT: UInt = 0x4f2u

const val EM_ISIME: UInt = 0x4f3u

const val EM_GETIMEPROPERTY: UInt = 0x4f4u

const val EM_GETQUERYRTFOBJ: UInt = 0x50du

const val EM_SETQUERYRTFOBJ: UInt = 0x50eu

const val EM_SETQUERYCONVERTOLELINKCALLBACK: UInt = 0x593u

const val EM_SETDISABLEOLELINKCONVERSION: UInt = 0x594u

const val EPR_0: UInt = 0x0u

const val EPR_270: UInt = 0x1u

const val EPR_180: UInt = 0x2u

const val EPR_90: UInt = 0x3u

const val EPR_SE: UInt = 0x5u

const val CTFMODEBIAS_DEFAULT: UInt = 0x0u

const val CTFMODEBIAS_FILENAME: UInt = 0x1u

const val CTFMODEBIAS_NAME: UInt = 0x2u

const val CTFMODEBIAS_READING: UInt = 0x3u

const val CTFMODEBIAS_DATETIME: UInt = 0x4u

const val CTFMODEBIAS_CONVERSATION: UInt = 0x5u

const val CTFMODEBIAS_NUMERIC: UInt = 0x6u

const val CTFMODEBIAS_HIRAGANA: UInt = 0x7u

const val CTFMODEBIAS_KATAKANA: UInt = 0x8u

const val CTFMODEBIAS_HANGUL: UInt = 0x9u

const val CTFMODEBIAS_HALFWIDTHKATAKANA: UInt = 0xau

const val CTFMODEBIAS_FULLWIDTHALPHANUMERIC: UInt = 0xbu

const val CTFMODEBIAS_HALFWIDTHALPHANUMERIC: UInt = 0xcu

const val IMF_SMODE_PLAURALCLAUSE: UInt = 0x1u

const val IMF_SMODE_NONE: UInt = 0x2u

const val EMO_EXIT: UInt = 0x0u

const val EMO_ENTER: UInt = 0x1u

const val EMO_PROMOTE: UInt = 0x2u

const val EMO_EXPAND: UInt = 0x3u

const val EMO_MOVESELECTION: UInt = 0x4u

const val EMO_GETVIEWMODE: UInt = 0x5u

const val EMO_EXPANDSELECTION: UInt = 0x0u

const val EMO_EXPANDDOCUMENT: UInt = 0x1u

const val VM_NORMAL: UInt = 0x4u

const val VM_OUTLINE: UInt = 0x2u

const val VM_PAGE: UInt = 0x9u

const val EM_INSERTTABLE: UInt = 0x4e8u

const val EM_GETAUTOCORRECTPROC: UInt = 0x4e9u

const val EM_SETAUTOCORRECTPROC: UInt = 0x4eau

const val EM_CALLAUTOCORRECTPROC: UInt = 0x4ffu

const val ATP_NOCHANGE: UInt = 0x0u

const val ATP_CHANGE: UInt = 0x1u

const val ATP_NODELIMITER: UInt = 0x2u

const val ATP_REPLACEALLTEXT: UInt = 0x4u

const val EM_GETTABLEPARMS: UInt = 0x509u

const val EM_SETEDITSTYLEEX: UInt = 0x513u

const val EM_GETEDITSTYLEEX: UInt = 0x514u

const val SES_EX_NOTABLE: UInt = 0x4u

const val SES_EX_NOMATH: UInt = 0x40u

const val SES_EX_HANDLEFRIENDLYURL: UInt = 0x100u

const val SES_EX_NOTHEMING: UInt = 0x80000u

const val SES_EX_NOACETATESELECTION: UInt = 0x100000u

const val SES_EX_USESINGLELINE: UInt = 0x200000u

const val SES_EX_MULTITOUCH: UInt = 0x8000000u

const val SES_EX_HIDETEMPFORMAT: UInt = 0x10000000u

const val SES_EX_USEMOUSEWPARAM: UInt = 0x20000000u

const val EM_GETSTORYTYPE: UInt = 0x522u

const val EM_SETSTORYTYPE: UInt = 0x523u

const val EM_GETELLIPSISMODE: UInt = 0x531u

const val EM_SETELLIPSISMODE: UInt = 0x532u

const val ELLIPSIS_MASK: UInt = 0x3u

const val ELLIPSIS_NONE: UInt = 0x0u

const val ELLIPSIS_END: UInt = 0x1u

const val ELLIPSIS_WORD: UInt = 0x3u

const val EM_SETTABLEPARMS: UInt = 0x533u

const val EM_GETTOUCHOPTIONS: UInt = 0x536u

const val EM_SETTOUCHOPTIONS: UInt = 0x537u

const val EM_INSERTIMAGE: UInt = 0x53au

const val EM_SETUIANAME: UInt = 0x540u

const val EM_GETELLIPSISSTATE: UInt = 0x542u

const val RTO_SHOWHANDLES: UInt = 0x1u

const val RTO_DISABLEHANDLES: UInt = 0x2u

const val RTO_READINGMODE: UInt = 0x3u

const val EN_MSGFILTER: UInt = 0x700u

const val EN_REQUESTRESIZE: UInt = 0x701u

const val EN_SELCHANGE: UInt = 0x702u

const val EN_DROPFILES: UInt = 0x703u

const val EN_PROTECTED: UInt = 0x704u

const val EN_CORRECTTEXT: UInt = 0x705u

const val EN_STOPNOUNDO: UInt = 0x706u

const val EN_IMECHANGE: UInt = 0x707u

const val EN_SAVECLIPBOARD: UInt = 0x708u

const val EN_OLEOPFAILED: UInt = 0x709u

const val EN_OBJECTPOSITIONS: UInt = 0x70au

const val EN_LINK: UInt = 0x70bu

const val EN_DRAGDROPDONE: UInt = 0x70cu

const val EN_PARAGRAPHEXPANDED: UInt = 0x70du

const val EN_PAGECHANGE: UInt = 0x70eu

const val EN_LOWFIRTF: UInt = 0x70fu

const val EN_ALIGNLTR: UInt = 0x710u

const val EN_ALIGNRTL: UInt = 0x711u

const val EN_CLIPFORMAT: UInt = 0x712u

const val EN_STARTCOMPOSITION: UInt = 0x713u

const val EN_ENDCOMPOSITION: UInt = 0x714u

const val ENM_NONE: UInt = 0x0u

const val ENM_CHANGE: UInt = 0x1u

const val ENM_UPDATE: UInt = 0x2u

const val ENM_SCROLL: UInt = 0x4u

const val ENM_SCROLLEVENTS: UInt = 0x8u

const val ENM_DRAGDROPDONE: UInt = 0x10u

const val ENM_PARAGRAPHEXPANDED: UInt = 0x20u

const val ENM_PAGECHANGE: UInt = 0x40u

const val ENM_CLIPFORMAT: UInt = 0x80u

const val ENM_KEYEVENTS: UInt = 0x10000u

const val ENM_MOUSEEVENTS: UInt = 0x20000u

const val ENM_REQUESTRESIZE: UInt = 0x40000u

const val ENM_SELCHANGE: UInt = 0x80000u

const val ENM_DROPFILES: UInt = 0x100000u

const val ENM_PROTECTED: UInt = 0x200000u

const val ENM_CORRECTTEXT: UInt = 0x400000u

const val ENM_IMECHANGE: UInt = 0x800000u

const val ENM_LANGCHANGE: UInt = 0x1000000u

const val ENM_OBJECTPOSITIONS: UInt = 0x2000000u

const val ENM_LINK: UInt = 0x4000000u

const val ENM_LOWFIRTF: UInt = 0x8000000u

const val ENM_STARTCOMPOSITION: UInt = 0x10000000u

const val ENM_ENDCOMPOSITION: UInt = 0x20000000u

const val ENM_GROUPTYPINGCHANGE: UInt = 0x40000000u

const val ENM_HIDELINKTOOLTIP: UInt = 0x80000000u

const val ES_SAVESEL: UInt = 0x8000u

const val ES_SUNKEN: UInt = 0x4000u

const val ES_DISABLENOSCROLL: UInt = 0x2000u

const val ES_SELECTIONBAR: UInt = 0x1000000u

const val ES_NOOLEDRAGDROP: UInt = 0x8u

const val ES_EX_NOCALLOLEINIT: UInt = 0x0u

const val ES_VERTICAL: UInt = 0x400000u

const val ES_NOIME: UInt = 0x80000u

const val ES_SELFIME: UInt = 0x40000u

const val ECO_AUTOWORDSELECTION: UInt = 0x1u

const val ECO_AUTOVSCROLL: UInt = 0x40u

const val ECO_AUTOHSCROLL: UInt = 0x80u

const val ECO_NOHIDESEL: UInt = 0x100u

const val ECO_READONLY: UInt = 0x800u

const val ECO_WANTRETURN: UInt = 0x1000u

const val ECO_SAVESEL: UInt = 0x8000u

const val ECO_SELECTIONBAR: UInt = 0x1000000u

const val ECO_VERTICAL: UInt = 0x400000u

const val ECOOP_SET: UInt = 0x1u

const val ECOOP_OR: UInt = 0x2u

const val ECOOP_AND: UInt = 0x3u

const val ECOOP_XOR: UInt = 0x4u

const val WB_MOVEWORDPREV: UInt = 0x4u

const val WB_MOVEWORDNEXT: UInt = 0x5u

const val WB_PREVBREAK: UInt = 0x6u

const val WB_NEXTBREAK: UInt = 0x7u

const val PC_FOLLOWING: UInt = 0x1u

const val PC_LEADING: UInt = 0x2u

const val PC_OVERFLOW: UInt = 0x3u

const val PC_DELIMITER: UInt = 0x4u

const val WBF_WORDWRAP: UInt = 0x10u

const val WBF_WORDBREAK: UInt = 0x20u

const val WBF_OVERFLOW: UInt = 0x40u

const val WBF_LEVEL1: UInt = 0x80u

const val WBF_LEVEL2: UInt = 0x100u

const val WBF_CUSTOM: UInt = 0x200u

const val IMF_FORCENONE: UInt = 0x1u

const val IMF_FORCEENABLE: UInt = 0x2u

const val IMF_FORCEDISABLE: UInt = 0x4u

const val IMF_CLOSESTATUSWINDOW: UInt = 0x8u

const val IMF_VERTICAL: UInt = 0x20u

const val IMF_FORCEACTIVE: UInt = 0x40u

const val IMF_FORCEINACTIVE: UInt = 0x80u

const val IMF_FORCEREMEMBER: UInt = 0x100u

const val IMF_MULTIPLEEDIT: UInt = 0x400u

const val yHeightCharPtsMost: UInt = 0x666u

const val SCF_SELECTION: UInt = 0x1u

const val SCF_WORD: UInt = 0x2u

const val SCF_DEFAULT: UInt = 0x0u

const val SCF_ALL: UInt = 0x4u

const val SCF_USEUIRULES: UInt = 0x8u

const val SCF_ASSOCIATEFONT: UInt = 0x10u

const val SCF_NOKBUPDATE: UInt = 0x20u

const val SCF_ASSOCIATEFONT2: UInt = 0x40u

const val SCF_SMARTFONT: UInt = 0x80u

const val SCF_CHARREPFROMLCID: UInt = 0x100u

const val SPF_DONTSETDEFAULT: UInt = 0x2u

const val SPF_SETDEFAULT: UInt = 0x4u

const val SF_TEXT: UInt = 0x1u

const val SF_RTF: UInt = 0x2u

const val SF_RTFNOOBJS: UInt = 0x3u

const val SF_TEXTIZED: UInt = 0x4u

const val SF_UNICODE: UInt = 0x10u

const val SF_USECODEPAGE: UInt = 0x20u

const val SF_NCRFORNONASCII: UInt = 0x40u

const val SFF_WRITEXTRAPAR: UInt = 0x80u

const val SFF_SELECTION: UInt = 0x8000u

const val SFF_PLAINRTF: UInt = 0x4000u

const val SFF_PERSISTVIEWSCALE: UInt = 0x2000u

const val SFF_KEEPDOCINFO: UInt = 0x1000u

const val SFF_PWD: UInt = 0x800u

const val SF_RTFVAL: UInt = 0x700u

const val MAX_TAB_STOPS: UInt = 0x20u

const val lDefaultTab: UInt = 0x2d0u

const val MAX_TABLE_CELLS: UInt = 0x3fu

const val GCMF_GRIPPER: UInt = 0x1u

const val GCMF_SPELLING: UInt = 0x2u

const val GCMF_TOUCHMENU: UInt = 0x4000u

const val GCMF_MOUSEMENU: UInt = 0x2000u

const val OLEOP_DOVERB: UInt = 0x1u

const val CF_RTF: String = "Rich Text Format"

const val CF_RTFNOOBJS: String = "Rich Text Format Without Objects"

const val CF_RETEXTOBJ: String = "RichEdit Text and Objects"

const val ST_DEFAULT: UInt = 0x0u

const val ST_KEEPUNDO: UInt = 0x1u

const val ST_SELECTION: UInt = 0x2u

const val ST_NEWCHARS: UInt = 0x4u

const val ST_UNICODE: UInt = 0x8u

const val BOM_DEFPARADIR: UInt = 0x1u

const val BOM_PLAINTEXT: UInt = 0x2u

const val BOM_NEUTRALOVERRIDE: UInt = 0x4u

const val BOM_CONTEXTREADING: UInt = 0x8u

const val BOM_CONTEXTALIGNMENT: UInt = 0x10u

const val BOM_LEGACYBIDICLASS: UInt = 0x40u

const val BOM_UNICODEBIDI: UInt = 0x80u

const val BOE_RTLDIR: UInt = 0x1u

const val BOE_PLAINTEXT: UInt = 0x2u

const val BOE_NEUTRALOVERRIDE: UInt = 0x4u

const val BOE_CONTEXTREADING: UInt = 0x8u

const val BOE_CONTEXTALIGNMENT: UInt = 0x10u

const val BOE_FORCERECALC: UInt = 0x20u

const val BOE_LEGACYBIDICLASS: UInt = 0x40u

const val BOE_UNICODEBIDI: UInt = 0x80u

const val RICHEDIT60_CLASS: String = "RICHEDIT60W"

const val AURL_ENABLEEA: UInt = 0x1u

const val GCM_TOUCHMENU: UInt = 0x4000u

const val GCM_MOUSEMENU: UInt = 0x2000u

const val S_MSG_KEY_IGNORED: Int = 262657

const val TXTBIT_RICHTEXT: UInt = 0x1u

const val TXTBIT_MULTILINE: UInt = 0x2u

const val TXTBIT_READONLY: UInt = 0x4u

const val TXTBIT_SHOWACCELERATOR: UInt = 0x8u

const val TXTBIT_USEPASSWORD: UInt = 0x10u

const val TXTBIT_HIDESELECTION: UInt = 0x20u

const val TXTBIT_SAVESELECTION: UInt = 0x40u

const val TXTBIT_AUTOWORDSEL: UInt = 0x80u

const val TXTBIT_VERTICAL: UInt = 0x100u

const val TXTBIT_SELBARCHANGE: UInt = 0x200u

const val TXTBIT_WORDWRAP: UInt = 0x400u

const val TXTBIT_ALLOWBEEP: UInt = 0x800u

const val TXTBIT_DISABLEDRAG: UInt = 0x1000u

const val TXTBIT_VIEWINSETCHANGE: UInt = 0x2000u

const val TXTBIT_BACKSTYLECHANGE: UInt = 0x4000u

const val TXTBIT_MAXLENGTHCHANGE: UInt = 0x8000u

const val TXTBIT_SCROLLBARCHANGE: UInt = 0x10000u

const val TXTBIT_CHARFORMATCHANGE: UInt = 0x20000u

const val TXTBIT_PARAFORMATCHANGE: UInt = 0x40000u

const val TXTBIT_EXTENTCHANGE: UInt = 0x80000u

const val TXTBIT_CLIENTRECTCHANGE: UInt = 0x100000u

const val TXTBIT_USECURRENTBKG: UInt = 0x200000u

const val TXTBIT_NOTHREADREFCOUNT: UInt = 0x400000u

const val TXTBIT_SHOWPASSWORD: UInt = 0x800000u

const val TXTBIT_D2DDWRITE: UInt = 0x1000000u

const val TXTBIT_D2DSIMPLETYPOGRAPHY: UInt = 0x2000000u

const val TXTBIT_D2DPIXELSNAPPED: UInt = 0x4000000u

const val TXTBIT_D2DSUBPIXELLINES: UInt = 0x8000000u

const val TXTBIT_FLASHLASTPASSWORDCHAR: UInt = 0x10000000u

const val TXTBIT_ADVANCEDINPUT: UInt = 0x20000000u

const val TXES_ISDIALOG: UInt = 0x1u

const val REO_NULL: Int = 0

const val REO_READWRITEMASK: Int = 2047

class BIDIOPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wMask: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wEffects: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

typealias CARET_FLAGS = Int

const val CARET_NONE: Int = 0

const val CARET_CUSTOM: Int = 1

const val CARET_RTL: Int = 2

const val CARET_ITALIC: Int = 32

const val CARET_NULL: Int = 64

const val CARET_ROTATE90: Int = 128

class CARET_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var hbitmap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var caretFlags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias CFE_EFFECTS = UInt

const val CFE_ALLCAPS: UInt = 0x80u

const val CFE_AUTOBACKCOLOR: UInt = 0x4000000u

const val CFE_DISABLED: UInt = 0x2000u

const val CFE_EMBOSS: UInt = 0x800u

const val CFE_HIDDEN: UInt = 0x100u

const val CFE_IMPRINT: UInt = 0x1000u

const val CFE_OUTLINE: UInt = 0x200u

const val CFE_REVISED: UInt = 0x4000u

const val CFE_SHADOW: UInt = 0x400u

const val CFE_SMALLCAPS: UInt = 0x40u

const val CFE_AUTOCOLOR: UInt = 0x40000000u

const val CFE_BOLD: UInt = 0x1u

const val CFE_ITALIC: UInt = 0x2u

const val CFE_STRIKEOUT: UInt = 0x8u

const val CFE_UNDERLINE: UInt = 0x4u

const val CFE_PROTECTED: UInt = 0x10u

const val CFE_LINK: UInt = 0x20u

const val CFE_SUBSCRIPT: UInt = 0x10000u

const val CFE_SUPERSCRIPT: UInt = 0x20000u

const val CFE_FONTBOUND: UInt = 0x100000u

const val CFE_LINKPROTECTED: UInt = 0x800000u

const val CFE_EXTENDED: UInt = 0x2000000u

const val CFE_MATHNOBUILDUP: UInt = 0x8000000u

const val CFE_MATH: UInt = 0x10000000u

const val CFE_MATHORDINARY: UInt = 0x20000000u

typealias CFM_MASK = UInt

const val CFM_SUBSCRIPT: UInt = 0x30000u

const val CFM_SUPERSCRIPT: UInt = 0x30000u

const val CFM_EFFECTS: UInt = 0x4000003fu

const val CFM_ALL: UInt = 0xf800003fu

const val CFM_BOLD: UInt = 0x1u

const val CFM_CHARSET: UInt = 0x8000000u

const val CFM_COLOR: UInt = 0x40000000u

const val CFM_FACE: UInt = 0x20000000u

const val CFM_ITALIC: UInt = 0x2u

const val CFM_OFFSET: UInt = 0x10000000u

const val CFM_PROTECTED: UInt = 0x10u

const val CFM_SIZE: UInt = 0x80000000u

const val CFM_STRIKEOUT: UInt = 0x8u

const val CFM_UNDERLINE: UInt = 0x4u

const val CFM_LINK: UInt = 0x20u

const val CFM_SMALLCAPS: UInt = 0x40u

const val CFM_ALLCAPS: UInt = 0x80u

const val CFM_HIDDEN: UInt = 0x100u

const val CFM_OUTLINE: UInt = 0x200u

const val CFM_SHADOW: UInt = 0x400u

const val CFM_EMBOSS: UInt = 0x800u

const val CFM_IMPRINT: UInt = 0x1000u

const val CFM_DISABLED: UInt = 0x2000u

const val CFM_REVISED: UInt = 0x4000u

const val CFM_REVAUTHOR: UInt = 0x8000u

const val CFM_ANIMATION: UInt = 0x40000u

const val CFM_STYLE: UInt = 0x80000u

const val CFM_KERNING: UInt = 0x100000u

const val CFM_SPACING: UInt = 0x200000u

const val CFM_WEIGHT: UInt = 0x400000u

const val CFM_UNDERLINETYPE: UInt = 0x800000u

const val CFM_COOKIE: UInt = 0x1000000u

const val CFM_LCID: UInt = 0x2000000u

const val CFM_BACKCOLOR: UInt = 0x4000000u

const val CFM_EFFECTS2: UInt = 0x44037fffu

const val CFM_ALL2: UInt = 0xffffffffu

const val CFM_FONTBOUND: UInt = 0x100000u

const val CFM_LINKPROTECTED: UInt = 0x800000u

const val CFM_EXTENDED: UInt = 0x2000000u

const val CFM_MATHNOBUILDUP: UInt = 0x8000000u

const val CFM_MATH: UInt = 0x10000000u

const val CFM_MATHORDINARY: UInt = 0x20000000u

const val CFM_ALLEFFECTS: UInt = 0x7e137fffu

class CHANGENOTIFY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwChangeType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pvCookieData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias CHANGETYPE = Int

const val CN_GENERIC: Int = 0

const val CN_TEXTCHANGED: Int = 1

const val CN_NEWUNDO: Int = 2

const val CN_NEWREDO: Int = 4

class CHARFORMAT2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(84, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var dwReserved: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var dwCookie: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Base: CHARFORMATA get() = memberAt(0L)
    var wWeight: UShort
        get() = memberAt<UShortVar>(60L).value
        set(value) {
            memberAt<UShortVar>(60L).value = value
        }
    var sSpacing: Short
        get() = memberAt<ShortVar>(62L).value
        set(value) {
            memberAt<ShortVar>(62L).value = value
        }
    var crBackColor: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var lcid: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(72L)
    var sStyle: Short
        get() = memberAt<ShortVar>(76L).value
        set(value) {
            memberAt<ShortVar>(76L).value = value
        }
    var wKerning: UShort
        get() = memberAt<UShortVar>(78L).value
        set(value) {
            memberAt<UShortVar>(78L).value = value
        }
    var bUnderlineType: UByte
        get() = memberAt<UByteVar>(80L).value
        set(value) {
            memberAt<UByteVar>(80L).value = value
        }
    var bAnimation: UByte
        get() = memberAt<UByteVar>(81L).value
        set(value) {
            memberAt<UByteVar>(81L).value = value
        }
    var bRevAuthor: UByte
        get() = memberAt<UByteVar>(82L).value
        set(value) {
            memberAt<UByteVar>(82L).value = value
        }
    var bUnderlineColor: UByte
        get() = memberAt<UByteVar>(83L).value
        set(value) {
            memberAt<UByteVar>(83L).value = value
        }
}

class CHARFORMAT2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(116, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var dwReserved: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var dwCookie: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Base: CHARFORMATW get() = memberAt(0L)
    var wWeight: UShort
        get() = memberAt<UShortVar>(92L).value
        set(value) {
            memberAt<UShortVar>(92L).value = value
        }
    var sSpacing: Short
        get() = memberAt<ShortVar>(94L).value
        set(value) {
            memberAt<ShortVar>(94L).value = value
        }
    var crBackColor: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var lcid: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(104L)
    var sStyle: Short
        get() = memberAt<ShortVar>(108L).value
        set(value) {
            memberAt<ShortVar>(108L).value = value
        }
    var wKerning: UShort
        get() = memberAt<UShortVar>(110L).value
        set(value) {
            memberAt<UShortVar>(110L).value = value
        }
    var bUnderlineType: UByte
        get() = memberAt<UByteVar>(112L).value
        set(value) {
            memberAt<UByteVar>(112L).value = value
        }
    var bAnimation: UByte
        get() = memberAt<UByteVar>(113L).value
        set(value) {
            memberAt<UByteVar>(113L).value = value
        }
    var bRevAuthor: UByte
        get() = memberAt<UByteVar>(114L).value
        set(value) {
            memberAt<UByteVar>(114L).value = value
        }
    var bUnderlineColor: UByte
        get() = memberAt<UByteVar>(115L).value
        set(value) {
            memberAt<UByteVar>(115L).value = value
        }
}

class CHARFORMATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwEffects: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var yHeight: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var yOffset: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var crTextColor: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var bCharSet: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    var bPitchAndFamily: UByte
        get() = memberAt<UByteVar>(25L).value
        set(value) {
            memberAt<UByteVar>(25L).value = value
        }
    val szFaceName: CPointer<ByteVar> get() = arrayMemberAt(26L)
}

class CHARFORMATW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(92, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwEffects: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var yHeight: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var yOffset: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var crTextColor: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var bCharSet: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    var bPitchAndFamily: UByte
        get() = memberAt<UByteVar>(25L).value
        set(value) {
            memberAt<UByteVar>(25L).value = value
        }
    val szFaceName: CPointer<UShortVar> get() = arrayMemberAt(26L)
}

class CHARRANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cpMin: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var cpMax: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class CLIPBOARDFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val nmhdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var cf: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
}

class COMPCOLOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var crText: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var crBackground: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwEffects: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class EDITSTREAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwCookie: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var dwError: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pfnCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
}

class ENCORRECTTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val nmhdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    val chrg: CHARRANGE get() = memberAt(24L)
    var seltyp: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
}

class ENDCOMPOSITIONNOTIFY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val nmhdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var dwCode: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias ENDCOMPOSITIONNOTIFY_CODE = UInt

const val ECN_ENDCOMPOSITION: UInt = 0x1u

const val ECN_NEWTEXT: UInt = 0x2u

class ENDROPFILES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val nmhdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var hDrop: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cp: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var fProtected: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
}

class ENLINK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    val nmhdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var msg: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var wParam: ULong
        get() = memberAt<ULongVar>(28L).value
        set(value) {
            memberAt<ULongVar>(28L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(36L).value
        set(value) {
            memberAt<LongVar>(36L).value = value
        }
    val chrg: CHARRANGE get() = memberAt(44L)
}

class ENLOWFIRTF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val nmhdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var szControl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class ENOLEOPFAILED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val nmhdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var iob: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var lOper: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var hr: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class ENPROTECTED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    val nmhdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var msg: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var wParam: ULong
        get() = memberAt<ULongVar>(28L).value
        set(value) {
            memberAt<ULongVar>(28L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(36L).value
        set(value) {
            memberAt<LongVar>(36L).value = value
        }
    val chrg: CHARRANGE get() = memberAt(44L)
}

class ENSAVECLIPBOARD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val nmhdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var cObjectCount: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var cch: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

class FINDTEXTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val chrg: CHARRANGE get() = memberAt(0L)
    var lpstrText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class FINDTEXTEXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val chrg: CHARRANGE get() = memberAt(0L)
    var lpstrText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val chrgText: CHARRANGE get() = memberAt(16L)
}

class FINDTEXTEXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val chrg: CHARRANGE get() = memberAt(0L)
    var lpstrText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val chrgText: CHARRANGE get() = memberAt(16L)
}

class FINDTEXTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val chrg: CHARRANGE get() = memberAt(0L)
    var lpstrText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class FORMATRANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    var hdc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hdcTarget: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(16L)
    val rcPage: platform.windows.RECT get() = memberAt(32L)
    val chrg: CHARRANGE get() = memberAt(48L)
}

class GETCONTEXTMENUEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val chrg: CHARRANGE get() = memberAt(0L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val pt: platform.windows.POINT get() = memberAt(12L)
    var pvReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
}

class GETTEXTEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var codepage: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpDefaultChar: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var lpUsedDefChar: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(20L).value
        set(value) {
            memberAt<COpaquePointerVar>(20L).value = value
        }
}

typealias GETTEXTEX_FLAGS = UInt

const val GT_DEFAULT: UInt = 0x0u

const val GT_NOHIDDENTEXT: UInt = 0x8u

const val GT_RAWTEXT: UInt = 0x4u

const val GT_SELECTION: UInt = 0x2u

const val GT_USECRLF: UInt = 0x1u

class GETTEXTLENGTHEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var codepage: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias GETTEXTLENGTHEX_FLAGS = UInt

const val GTL_DEFAULT: UInt = 0x0u

const val GTL_USECRLF: UInt = 0x1u

const val GTL_PRECISE: UInt = 0x2u

const val GTL_CLOSE: UInt = 0x4u

const val GTL_NUMCHARS: UInt = 0x8u

const val GTL_NUMBYTES: UInt = 0x10u

class GROUPTYPINGCHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val nmhdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var fGroupTyping: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class HYPHENATEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var cbSize: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var dxHyphenateZone: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
    var pfnHyphenate: Long
        get() = memberAt<LongVar>(4L).value
        set(value) {
            memberAt<LongVar>(4L).value = value
        }
}

class HYPHRESULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var khyph: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ichHyph: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var chHyph: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
}

class IMECOMPTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cb: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias IMECOMPTEXT_FLAGS = UInt

const val ICT_RESULTREADSTR: UInt = 0x1u

private fun abiIRichEditOle_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRichEditOle_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRichEditOle_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRichEditOle_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

private fun abiIRichEditOle_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRichEditOle_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIRichEditOle_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRichEditOle_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRichEditOle_11(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIRichEditOle_12(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIRichEditOle_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRichEditOle_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRichEditOle_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRichEditOle_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRichEditOle_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIRichEditOle_18(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IRichEditOle(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetClientSite(lplpolesite: CPointer<*>?): Int = checkHresult(abiIRichEditOle_3(ptr, lplpolesite))
    fun GetClientSite(lplpolesite: CValuesRef<*>?): Int = memScoped { GetClientSite(lplpolesite?.getPointer(this)) }
    fun GetObjectCount(): Int = abiIRichEditOle_4(ptr)
    fun GetLinkCount(): Int = abiIRichEditOle_5(ptr)
    fun GetObject(iob: Int, lpreobject: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIRichEditOle_6(ptr, iob, lpreobject, dwFlags))
    fun GetObject(iob: Int, lpreobject: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetObject(iob, lpreobject?.getPointer(this), dwFlags) }
    fun InsertObject(lpreobject: CPointer<*>?): Int = checkHresult(abiIRichEditOle_7(ptr, lpreobject))
    fun InsertObject(lpreobject: CValuesRef<*>?): Int = memScoped { InsertObject(lpreobject?.getPointer(this)) }
    fun ConvertObject(iob: Int, rclsidNew: CPointer<*>?, lpstrUserTypeNew: CPointer<*>?): Int = checkHresult(abiIRichEditOle_8(ptr, iob, rclsidNew, lpstrUserTypeNew))
    fun ConvertObject(iob: Int, rclsidNew: CValuesRef<*>?, lpstrUserTypeNew: CValuesRef<*>?): Int = memScoped { ConvertObject(iob, rclsidNew?.getPointer(this), lpstrUserTypeNew?.getPointer(this)) }
    fun ActivateAs(rclsid: CPointer<*>?, rclsidAs: CPointer<*>?): Int = checkHresult(abiIRichEditOle_9(ptr, rclsid, rclsidAs))
    fun ActivateAs(rclsid: CValuesRef<*>?, rclsidAs: CValuesRef<*>?): Int = memScoped { ActivateAs(rclsid?.getPointer(this), rclsidAs?.getPointer(this)) }
    fun SetHostNames(lpstrContainerApp: CPointer<*>?, lpstrContainerObj: CPointer<*>?): Int = checkHresult(abiIRichEditOle_10(ptr, lpstrContainerApp, lpstrContainerObj))
    fun SetHostNames(lpstrContainerApp: CValuesRef<*>?, lpstrContainerObj: CValuesRef<*>?): Int = memScoped { SetHostNames(lpstrContainerApp?.getPointer(this), lpstrContainerObj?.getPointer(this)) }
    fun SetLinkAvailable(iob: Int, fAvailable: Int): Int = checkHresult(abiIRichEditOle_11(ptr, iob, fAvailable))
    fun SetDvaspect(iob: Int, dvaspect: UInt): Int = checkHresult(abiIRichEditOle_12(ptr, iob, dvaspect))
    fun HandsOffStorage(iob: Int): Int = checkHresult(abiIRichEditOle_13(ptr, iob))
    fun SaveCompleted(iob: Int, lpstg: CPointer<*>?): Int = checkHresult(abiIRichEditOle_14(ptr, iob, lpstg))
    fun SaveCompleted(iob: Int, lpstg: CValuesRef<*>?): Int = memScoped { SaveCompleted(iob, lpstg?.getPointer(this)) }
    fun InPlaceDeactivate(): Int = checkHresult(abiIRichEditOle_15(ptr))
    fun ContextSensitiveHelp(fEnterMode: Int): Int = checkHresult(abiIRichEditOle_16(ptr, fEnterMode))
    fun GetClipboardData(lpchrg: CPointer<*>?, reco: UInt, lplpdataobj: CPointer<*>?): Int = checkHresult(abiIRichEditOle_17(ptr, lpchrg, reco, lplpdataobj))
    fun GetClipboardData(lpchrg: CValuesRef<*>?, reco: UInt, lplpdataobj: CValuesRef<*>?): Int = memScoped { GetClipboardData(lpchrg?.getPointer(this), reco, lplpdataobj?.getPointer(this)) }
    fun ImportDataObject(lpdataobj: CPointer<*>?, cf: UShort, hMetaPict: CPointer<*>?): Int = checkHresult(abiIRichEditOle_18(ptr, lpdataobj, cf, hMetaPict))
    fun ImportDataObject(lpdataobj: CValuesRef<*>?, cf: UShort, hMetaPict: CValuesRef<*>?): Int = memScoped { ImportDataObject(lpdataobj?.getPointer(this), cf, hMetaPict?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20d00u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IRichEditOleImpl {
    fun GetClientSite(lplpolesite: COpaquePointer?): Int
    fun GetObjectCount(): Int
    fun GetLinkCount(): Int
    fun GetObject(iob: Int, lpreobject: COpaquePointer?, dwFlags: UInt): Int
    fun InsertObject(lpreobject: COpaquePointer?): Int
    fun ConvertObject(iob: Int, rclsidNew: COpaquePointer?, lpstrUserTypeNew: COpaquePointer?): Int
    fun ActivateAs(rclsid: COpaquePointer?, rclsidAs: COpaquePointer?): Int
    fun SetHostNames(lpstrContainerApp: COpaquePointer?, lpstrContainerObj: COpaquePointer?): Int
    fun SetLinkAvailable(iob: Int, fAvailable: Int): Int
    fun SetDvaspect(iob: Int, dvaspect: UInt): Int
    fun HandsOffStorage(iob: Int): Int
    fun SaveCompleted(iob: Int, lpstg: COpaquePointer?): Int
    fun InPlaceDeactivate(): Int
    fun ContextSensitiveHelp(fEnterMode: Int): Int
    fun GetClipboardData(lpchrg: COpaquePointer?, reco: UInt, lplpdataobj: COpaquePointer?): Int
    fun ImportDataObject(lpdataobj: COpaquePointer?, cf: UShort, hMetaPict: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20d00u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20d00u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRichEditOleImpl).GetClientSite(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRichEditOleImpl).GetObjectCount() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRichEditOleImpl).GetLinkCount() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IRichEditOleImpl).GetObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRichEditOleImpl).InsertObject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRichEditOleImpl).ConvertObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRichEditOleImpl).ActivateAs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRichEditOleImpl).SetHostNames(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IRichEditOleImpl).SetLinkAvailable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IRichEditOleImpl).SetDvaspect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRichEditOleImpl).HandsOffStorage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRichEditOleImpl).SaveCompleted(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRichEditOleImpl).InPlaceDeactivate() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRichEditOleImpl).ContextSensitiveHelp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRichEditOleImpl).GetClipboardData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer? -> implemented(self) { (it as IRichEditOleImpl).ImportDataObject(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRichEditOleCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRichEditOleCallback_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRichEditOleCallback_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRichEditOleCallback_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIRichEditOleCallback_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRichEditOleCallback_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3, address(a4))

private fun abiIRichEditOleCallback_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRichEditOleCallback_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIRichEditOleCallback_11(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIRichEditOleCallback_12(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

open class IRichEditOleCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNewStorage(lplpstg: CPointer<*>?): Int = checkHresult(abiIRichEditOleCallback_3(ptr, lplpstg))
    fun GetNewStorage(lplpstg: CValuesRef<*>?): Int = memScoped { GetNewStorage(lplpstg?.getPointer(this)) }
    fun GetInPlaceContext(lplpFrame: CPointer<*>?, lplpDoc: CPointer<*>?, lpFrameInfo: CPointer<*>?): Int = checkHresult(abiIRichEditOleCallback_4(ptr, lplpFrame, lplpDoc, lpFrameInfo))
    fun GetInPlaceContext(lplpFrame: CValuesRef<*>?, lplpDoc: CValuesRef<*>?, lpFrameInfo: CValuesRef<*>?): Int = memScoped { GetInPlaceContext(lplpFrame?.getPointer(this), lplpDoc?.getPointer(this), lpFrameInfo?.getPointer(this)) }
    fun ShowContainerUI(fShow: Int): Int = checkHresult(abiIRichEditOleCallback_5(ptr, fShow))
    fun QueryInsertObject(lpclsid: CPointer<*>?, lpstg: CPointer<*>?, cp: Int): Int = checkHresult(abiIRichEditOleCallback_6(ptr, lpclsid, lpstg, cp))
    fun QueryInsertObject(lpclsid: CValuesRef<*>?, lpstg: CValuesRef<*>?, cp: Int): Int = memScoped { QueryInsertObject(lpclsid?.getPointer(this), lpstg?.getPointer(this), cp) }
    fun DeleteObject(lpoleobj: CPointer<*>?): Int = checkHresult(abiIRichEditOleCallback_7(ptr, lpoleobj))
    fun DeleteObject(lpoleobj: CValuesRef<*>?): Int = memScoped { DeleteObject(lpoleobj?.getPointer(this)) }
    fun QueryAcceptData(lpdataobj: CPointer<*>?, lpcfFormat: CPointer<*>?, reco: UInt, fReally: Int, hMetaPict: CPointer<*>?): Int = checkHresult(abiIRichEditOleCallback_8(ptr, lpdataobj, lpcfFormat, reco, fReally, hMetaPict))
    fun QueryAcceptData(lpdataobj: CValuesRef<*>?, lpcfFormat: CValuesRef<*>?, reco: UInt, fReally: Int, hMetaPict: CValuesRef<*>?): Int = memScoped { QueryAcceptData(lpdataobj?.getPointer(this), lpcfFormat?.getPointer(this), reco, fReally, hMetaPict?.getPointer(this)) }
    fun ContextSensitiveHelp(fEnterMode: Int): Int = checkHresult(abiIRichEditOleCallback_9(ptr, fEnterMode))
    fun GetClipboardData(lpchrg: CPointer<*>?, reco: UInt, lplpdataobj: CPointer<*>?): Int = checkHresult(abiIRichEditOleCallback_10(ptr, lpchrg, reco, lplpdataobj))
    fun GetClipboardData(lpchrg: CValuesRef<*>?, reco: UInt, lplpdataobj: CValuesRef<*>?): Int = memScoped { GetClipboardData(lpchrg?.getPointer(this), reco, lplpdataobj?.getPointer(this)) }
    fun GetDragDropEffect(fDrag: Int, grfKeyState: UInt, pdwEffect: CPointer<*>?): Int = checkHresult(abiIRichEditOleCallback_11(ptr, fDrag, grfKeyState, pdwEffect))
    fun GetDragDropEffect(fDrag: Int, grfKeyState: UInt, pdwEffect: CValuesRef<*>?): Int = memScoped { GetDragDropEffect(fDrag, grfKeyState, pdwEffect?.getPointer(this)) }
    fun GetContextMenu(seltype: UShort, lpoleobj: CPointer<*>?, lpchrg: CPointer<*>?, lphmenu: CPointer<*>?): Int = checkHresult(abiIRichEditOleCallback_12(ptr, seltype, lpoleobj, lpchrg, lphmenu))
    fun GetContextMenu(seltype: UShort, lpoleobj: CValuesRef<*>?, lpchrg: CValuesRef<*>?, lphmenu: CValuesRef<*>?): Int = memScoped { GetContextMenu(seltype, lpoleobj?.getPointer(this), lpchrg?.getPointer(this), lphmenu?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20d03u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IRichEditOleCallbackImpl {
    fun GetNewStorage(lplpstg: COpaquePointer?): Int
    fun GetInPlaceContext(lplpFrame: COpaquePointer?, lplpDoc: COpaquePointer?, lpFrameInfo: COpaquePointer?): Int
    fun ShowContainerUI(fShow: Int): Int
    fun QueryInsertObject(lpclsid: COpaquePointer?, lpstg: COpaquePointer?, cp: Int): Int
    fun DeleteObject(lpoleobj: COpaquePointer?): Int
    fun QueryAcceptData(lpdataobj: COpaquePointer?, lpcfFormat: COpaquePointer?, reco: UInt, fReally: Int, hMetaPict: COpaquePointer?): Int
    fun ContextSensitiveHelp(fEnterMode: Int): Int
    fun GetClipboardData(lpchrg: COpaquePointer?, reco: UInt, lplpdataobj: COpaquePointer?): Int
    fun GetDragDropEffect(fDrag: Int, grfKeyState: UInt, pdwEffect: COpaquePointer?): Int
    fun GetContextMenu(seltype: UShort, lpoleobj: COpaquePointer?, lpchrg: COpaquePointer?, lphmenu: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20d03u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20d03u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRichEditOleCallbackImpl).GetNewStorage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRichEditOleCallbackImpl).GetInPlaceContext(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRichEditOleCallbackImpl).ShowContainerUI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IRichEditOleCallbackImpl).QueryInsertObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRichEditOleCallbackImpl).DeleteObject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IRichEditOleCallbackImpl).QueryAcceptData(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRichEditOleCallbackImpl).ContextSensitiveHelp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRichEditOleCallbackImpl).GetClipboardData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRichEditOleCallbackImpl).GetDragDropEffect(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IRichEditOleCallbackImpl).GetContextMenu(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIRicheditUiaOverrides_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IRicheditUiaOverrides(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPropertyOverrideValue(propertyId: Int, pRetValue: CPointer<*>?): Int = checkHresult(abiIRicheditUiaOverrides_3(ptr, propertyId, pRetValue))
    fun GetPropertyOverrideValue(propertyId: Int, pRetValue: CValuesRef<*>?): Int = memScoped { GetPropertyOverrideValue(propertyId, pRetValue?.getPointer(this)) }
}

open class ITextDisplays(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5f2u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)
    }
}

interface ITextDisplaysImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5f2u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc241f5f2u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDisplaysImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextDisplaysImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITextDisplaysImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextDisplaysImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiITextDocument_7_68256(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_8_68257(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_9_68258(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_10_68259(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_11_68260(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_12_68261(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextDocument_13_68262(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_14_68263(self: COpaquePointer?, a0: Float): Int = method(self, 14).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextDocument_15_68264(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextDocument_16_68265(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiITextDocument_17_68266(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiITextDocument_18_68267(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_19_68268(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument_20_68269(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextDocument_21_68270(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextDocument_22_68271(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextDocument_23_68272(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextDocument_24_68273(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextDocument_25(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class ITextDocument(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetName(pName: CPointer<*>?): Int = checkHresult(abiITextDocument_7_68256(ptr, pName))
    fun GetName(pName: CValuesRef<*>?): Int = memScoped { GetName(pName?.getPointer(this)) }
    fun GetSelection(ppSel: CPointer<*>?): Int = checkHresult(abiITextDocument_8_68257(ptr, ppSel))
    fun GetSelection(ppSel: CValuesRef<*>?): Int = memScoped { GetSelection(ppSel?.getPointer(this)) }
    fun GetStoryCount(pCount: CPointer<*>?): Int = checkHresult(abiITextDocument_9_68258(ptr, pCount))
    fun GetStoryCount(pCount: CValuesRef<*>?): Int = memScoped { GetStoryCount(pCount?.getPointer(this)) }
    fun GetStoryRanges(ppStories: CPointer<*>?): Int = checkHresult(abiITextDocument_10_68259(ptr, ppStories))
    fun GetStoryRanges(ppStories: CValuesRef<*>?): Int = memScoped { GetStoryRanges(ppStories?.getPointer(this)) }
    fun GetSaved(pValue: CPointer<*>?): Int = checkHresult(abiITextDocument_11_68260(ptr, pValue))
    fun GetSaved(pValue: CValuesRef<*>?): Int = memScoped { GetSaved(pValue?.getPointer(this)) }
    fun SetSaved(Value: Int): Int = checkHresult(abiITextDocument_12_68261(ptr, Value))
    fun GetDefaultTabStop(pValue: CPointer<*>?): Int = checkHresult(abiITextDocument_13_68262(ptr, pValue))
    fun GetDefaultTabStop(pValue: CValuesRef<*>?): Int = memScoped { GetDefaultTabStop(pValue?.getPointer(this)) }
    fun SetDefaultTabStop(Value: Float): Int = checkHresult(abiITextDocument_14_68263(ptr, Value))
    fun New(): Int = checkHresult(abiITextDocument_15_68264(ptr))
    fun Open(pVar: CPointer<*>?, Flags: Int, CodePage: Int): Int = checkHresult(abiITextDocument_16_68265(ptr, pVar, Flags, CodePage))
    fun Open(pVar: CValuesRef<*>?, Flags: Int, CodePage: Int): Int = memScoped { Open(pVar?.getPointer(this), Flags, CodePage) }
    fun Save(pVar: CPointer<*>?, Flags: Int, CodePage: Int): Int = checkHresult(abiITextDocument_17_68266(ptr, pVar, Flags, CodePage))
    fun Save(pVar: CValuesRef<*>?, Flags: Int, CodePage: Int): Int = memScoped { Save(pVar?.getPointer(this), Flags, CodePage) }
    fun Freeze(pCount: CPointer<*>?): Int = checkHresult(abiITextDocument_18_68267(ptr, pCount))
    fun Freeze(pCount: CValuesRef<*>?): Int = memScoped { Freeze(pCount?.getPointer(this)) }
    fun Unfreeze(pCount: CPointer<*>?): Int = checkHresult(abiITextDocument_19_68268(ptr, pCount))
    fun Unfreeze(pCount: CValuesRef<*>?): Int = memScoped { Unfreeze(pCount?.getPointer(this)) }
    fun BeginEditCollection(): Int = checkHresult(abiITextDocument_20_68269(ptr))
    fun EndEditCollection(): Int = checkHresult(abiITextDocument_21_68270(ptr))
    fun Undo(Count: Int, pCount: CPointer<*>?): Int = checkHresult(abiITextDocument_22_68271(ptr, Count, pCount))
    fun Undo(Count: Int, pCount: CValuesRef<*>?): Int = memScoped { Undo(Count, pCount?.getPointer(this)) }
    fun Redo(Count: Int, pCount: CPointer<*>?): Int = checkHresult(abiITextDocument_23_68272(ptr, Count, pCount))
    fun Redo(Count: Int, pCount: CValuesRef<*>?): Int = memScoped { Redo(Count, pCount?.getPointer(this)) }
    fun Range(cpActive: Int, cpAnchor: Int, ppRange: CPointer<*>?): Int = checkHresult(abiITextDocument_24_68273(ptr, cpActive, cpAnchor, ppRange))
    fun Range(cpActive: Int, cpAnchor: Int, ppRange: CValuesRef<*>?): Int = memScoped { Range(cpActive, cpAnchor, ppRange?.getPointer(this)) }
    fun RangeFromPoint(x: Int, y: Int, ppRange: CPointer<*>?): Int = checkHresult(abiITextDocument_25(ptr, x, y, ppRange))
    fun RangeFromPoint(x: Int, y: Int, ppRange: CValuesRef<*>?): Int = memScoped { RangeFromPoint(x, y, ppRange?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cc497c0u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL)
    }
}

interface ITextDocumentImpl : windows.win32.system.com.IDispatchImpl {
    fun GetName(pName: COpaquePointer?): Int
    fun GetSelection(ppSel: COpaquePointer?): Int
    fun GetStoryCount(pCount: COpaquePointer?): Int
    fun GetStoryRanges(ppStories: COpaquePointer?): Int
    fun GetSaved(pValue: COpaquePointer?): Int
    fun SetSaved(Value: Int): Int
    fun GetDefaultTabStop(pValue: COpaquePointer?): Int
    fun SetDefaultTabStop(Value: Float): Int
    fun New(): Int
    fun Open(pVar: COpaquePointer?, Flags: Int, CodePage: Int): Int
    fun Save(pVar: COpaquePointer?, Flags: Int, CodePage: Int): Int
    fun Freeze(pCount: COpaquePointer?): Int
    fun Unfreeze(pCount: COpaquePointer?): Int
    fun BeginEditCollection(): Int
    fun EndEditCollection(): Int
    fun Undo(Count: Int, pCount: COpaquePointer?): Int
    fun Redo(Count: Int, pCount: COpaquePointer?): Int
    fun Range(cpActive: Int, cpAnchor: Int, ppRange: COpaquePointer?): Int
    fun RangeFromPoint(x: Int, y: Int, ppRange: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cc497c0u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8cc497c0u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).GetSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).GetStoryCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).GetStoryRanges(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).GetSaved(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextDocumentImpl).SetSaved(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).GetDefaultTabStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextDocumentImpl).SetDefaultTabStop(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).New() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as ITextDocumentImpl).Open(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as ITextDocumentImpl).Save(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).Freeze(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).Unfreeze(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).BeginEditCollection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).EndEditCollection() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).Undo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).Redo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).Range(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextDocumentImpl).RangeFromPoint(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITextDocument2_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_27(self: COpaquePointer?, a0: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextDocument2_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextDocument2_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_37(self: COpaquePointer?, a0: Int): Int = method(self, 37).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextDocument2_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_44(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextDocument2_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_46(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

private fun abiITextDocument2_47(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextDocument2_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_49(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, address(a5), address(a6), address(a7))

private fun abiITextDocument2_50(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextDocument2_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_52(self: COpaquePointer?, a0: Int): Int = method(self, 52).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextDocument2_53(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextDocument2_54(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiITextDocument2_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_56(self: COpaquePointer?, a0: Long): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITextDocument2_57(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 57).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextDocument2_58(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 58).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextDocument2_59(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 59).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextDocument2_60(self: COpaquePointer?): Int = method(self, 60).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextDocument2_61(self: COpaquePointer?, a0: Int): Int = method(self, 61).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextDocument2_62(self: COpaquePointer?): Int = method(self, 62).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextDocument2_63(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_64(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 64).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextDocument2_65(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_66(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_67(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_68(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2_69(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ITextDocument2(ptr: COpaquePointer) : ITextDocument(ptr) {
    fun GetCaretType(pValue: CPointer<*>?): Int = checkHresult(abiITextDocument2_26(ptr, pValue))
    fun GetCaretType(pValue: CValuesRef<*>?): Int = memScoped { GetCaretType(pValue?.getPointer(this)) }
    fun SetCaretType(Value: Int): Int = checkHresult(abiITextDocument2_27(ptr, Value))
    fun GetDisplays(ppDisplays: CPointer<*>?): Int = checkHresult(abiITextDocument2_28(ptr, ppDisplays))
    fun GetDisplays(ppDisplays: CValuesRef<*>?): Int = memScoped { GetDisplays(ppDisplays?.getPointer(this)) }
    fun GetDocumentFont(ppFont: CPointer<*>?): Int = checkHresult(abiITextDocument2_29(ptr, ppFont))
    fun GetDocumentFont(ppFont: CValuesRef<*>?): Int = memScoped { GetDocumentFont(ppFont?.getPointer(this)) }
    fun SetDocumentFont(pFont: CPointer<*>?): Int = checkHresult(abiITextDocument2_30(ptr, pFont))
    fun SetDocumentFont(pFont: CValuesRef<*>?): Int = memScoped { SetDocumentFont(pFont?.getPointer(this)) }
    fun GetDocumentPara(ppPara: CPointer<*>?): Int = checkHresult(abiITextDocument2_31(ptr, ppPara))
    fun GetDocumentPara(ppPara: CValuesRef<*>?): Int = memScoped { GetDocumentPara(ppPara?.getPointer(this)) }
    fun SetDocumentPara(pPara: CPointer<*>?): Int = checkHresult(abiITextDocument2_32(ptr, pPara))
    fun SetDocumentPara(pPara: CValuesRef<*>?): Int = memScoped { SetDocumentPara(pPara?.getPointer(this)) }
    fun GetEastAsianFlags(pFlags: CPointer<*>?): Int = checkHresult(abiITextDocument2_33(ptr, pFlags))
    fun GetEastAsianFlags(pFlags: CValuesRef<*>?): Int = memScoped { GetEastAsianFlags(pFlags?.getPointer(this)) }
    fun GetGenerator(pbstr: CPointer<*>?): Int = checkHresult(abiITextDocument2_34(ptr, pbstr))
    fun GetGenerator(pbstr: CValuesRef<*>?): Int = memScoped { GetGenerator(pbstr?.getPointer(this)) }
    fun SetIMEInProgress(Value: Int): Int = checkHresult(abiITextDocument2_35(ptr, Value))
    fun GetNotificationMode(pValue: CPointer<*>?): Int = checkHresult(abiITextDocument2_36(ptr, pValue))
    fun GetNotificationMode(pValue: CValuesRef<*>?): Int = memScoped { GetNotificationMode(pValue?.getPointer(this)) }
    fun SetNotificationMode(Value: Int): Int = checkHresult(abiITextDocument2_37(ptr, Value))
    fun GetSelection2(ppSel: CPointer<*>?): Int = checkHresult(abiITextDocument2_38(ptr, ppSel))
    fun GetSelection2(ppSel: CValuesRef<*>?): Int = memScoped { GetSelection2(ppSel?.getPointer(this)) }
    fun GetStoryRanges2(ppStories: CPointer<*>?): Int = checkHresult(abiITextDocument2_39(ptr, ppStories))
    fun GetStoryRanges2(ppStories: CValuesRef<*>?): Int = memScoped { GetStoryRanges2(ppStories?.getPointer(this)) }
    fun GetTypographyOptions(pOptions: CPointer<*>?): Int = checkHresult(abiITextDocument2_40(ptr, pOptions))
    fun GetTypographyOptions(pOptions: CValuesRef<*>?): Int = memScoped { GetTypographyOptions(pOptions?.getPointer(this)) }
    fun GetVersion(pValue: CPointer<*>?): Int = checkHresult(abiITextDocument2_41(ptr, pValue))
    fun GetVersion(pValue: CValuesRef<*>?): Int = memScoped { GetVersion(pValue?.getPointer(this)) }
    fun GetWindow(pHwnd: CPointer<*>?): Int = checkHresult(abiITextDocument2_42(ptr, pHwnd))
    fun GetWindow(pHwnd: CValuesRef<*>?): Int = memScoped { GetWindow(pHwnd?.getPointer(this)) }
    fun AttachMsgFilter(pFilter: CPointer<*>?): Int = checkHresult(abiITextDocument2_43(ptr, pFilter))
    fun AttachMsgFilter(pFilter: CValuesRef<*>?): Int = memScoped { AttachMsgFilter(pFilter?.getPointer(this)) }
    fun CheckTextLimit(cch: Int, pcch: CPointer<*>?): Int = checkHresult(abiITextDocument2_44(ptr, cch, pcch))
    fun CheckTextLimit(cch: Int, pcch: CValuesRef<*>?): Int = memScoped { CheckTextLimit(cch, pcch?.getPointer(this)) }
    fun GetCallManager(ppVoid: CPointer<*>?): Int = checkHresult(abiITextDocument2_45(ptr, ppVoid))
    fun GetCallManager(ppVoid: CValuesRef<*>?): Int = memScoped { GetCallManager(ppVoid?.getPointer(this)) }
    fun GetClientRect(Type: Int, pLeft: CPointer<*>?, pTop: CPointer<*>?, pRight: CPointer<*>?, pBottom: CPointer<*>?): Int = checkHresult(abiITextDocument2_46(ptr, Type, pLeft, pTop, pRight, pBottom))
    fun GetClientRect(Type: Int, pLeft: CValuesRef<*>?, pTop: CValuesRef<*>?, pRight: CValuesRef<*>?, pBottom: CValuesRef<*>?): Int = memScoped { GetClientRect(Type, pLeft?.getPointer(this), pTop?.getPointer(this), pRight?.getPointer(this), pBottom?.getPointer(this)) }
    fun GetEffectColor(Index: Int, pValue: CPointer<*>?): Int = checkHresult(abiITextDocument2_47(ptr, Index, pValue))
    fun GetEffectColor(Index: Int, pValue: CValuesRef<*>?): Int = memScoped { GetEffectColor(Index, pValue?.getPointer(this)) }
    fun GetImmContext(pContext: CPointer<*>?): Int = checkHresult(abiITextDocument2_48(ptr, pContext))
    fun GetImmContext(pContext: CValuesRef<*>?): Int = memScoped { GetImmContext(pContext?.getPointer(this)) }
    fun GetPreferredFont(cp: Int, CharRep: Int, Options: Int, curCharRep: Int, curFontSize: Int, pbstr: CPointer<*>?, pPitchAndFamily: CPointer<*>?, pNewFontSize: CPointer<*>?): Int = checkHresult(abiITextDocument2_49(ptr, cp, CharRep, Options, curCharRep, curFontSize, pbstr, pPitchAndFamily, pNewFontSize))
    fun GetPreferredFont(cp: Int, CharRep: Int, Options: Int, curCharRep: Int, curFontSize: Int, pbstr: CValuesRef<*>?, pPitchAndFamily: CValuesRef<*>?, pNewFontSize: CValuesRef<*>?): Int = memScoped { GetPreferredFont(cp, CharRep, Options, curCharRep, curFontSize, pbstr?.getPointer(this), pPitchAndFamily?.getPointer(this), pNewFontSize?.getPointer(this)) }
    fun GetProperty(Type: Int, pValue: CPointer<*>?): Int = checkHresult(abiITextDocument2_50(ptr, Type, pValue))
    fun GetProperty(Type: Int, pValue: CValuesRef<*>?): Int = memScoped { GetProperty(Type, pValue?.getPointer(this)) }
    fun GetStrings(ppStrs: CPointer<*>?): Int = checkHresult(abiITextDocument2_51(ptr, ppStrs))
    fun GetStrings(ppStrs: CValuesRef<*>?): Int = memScoped { GetStrings(ppStrs?.getPointer(this)) }
    fun Notify(Notify: Int): Int = checkHresult(abiITextDocument2_52(ptr, Notify))
    fun Range2(cpActive: Int, cpAnchor: Int, ppRange: CPointer<*>?): Int = checkHresult(abiITextDocument2_53(ptr, cpActive, cpAnchor, ppRange))
    fun Range2(cpActive: Int, cpAnchor: Int, ppRange: CValuesRef<*>?): Int = memScoped { Range2(cpActive, cpAnchor, ppRange?.getPointer(this)) }
    fun RangeFromPoint2(x: Int, y: Int, Type: Int, ppRange: CPointer<*>?): Int = checkHresult(abiITextDocument2_54(ptr, x, y, Type, ppRange))
    fun RangeFromPoint2(x: Int, y: Int, Type: Int, ppRange: CValuesRef<*>?): Int = memScoped { RangeFromPoint2(x, y, Type, ppRange?.getPointer(this)) }
    fun ReleaseCallManager(pVoid: CPointer<*>?): Int = checkHresult(abiITextDocument2_55(ptr, pVoid))
    fun ReleaseCallManager(pVoid: CValuesRef<*>?): Int = memScoped { ReleaseCallManager(pVoid?.getPointer(this)) }
    fun ReleaseImmContext(Context: Long): Int = checkHresult(abiITextDocument2_56(ptr, Context))
    fun SetEffectColor(Index: Int, Value: Int): Int = checkHresult(abiITextDocument2_57(ptr, Index, Value))
    fun SetProperty(Type: Int, Value: Int): Int = checkHresult(abiITextDocument2_58(ptr, Type, Value))
    fun SetTypographyOptions(Options: Int, Mask: Int): Int = checkHresult(abiITextDocument2_59(ptr, Options, Mask))
    fun SysBeep(): Int = checkHresult(abiITextDocument2_60(ptr))
    fun Update(Value: Int): Int = checkHresult(abiITextDocument2_61(ptr, Value))
    fun UpdateWindow(): Int = checkHresult(abiITextDocument2_62(ptr))
    fun GetMathProperties(pOptions: CPointer<*>?): Int = checkHresult(abiITextDocument2_63(ptr, pOptions))
    fun GetMathProperties(pOptions: CValuesRef<*>?): Int = memScoped { GetMathProperties(pOptions?.getPointer(this)) }
    fun SetMathProperties(Options: Int, Mask: Int): Int = checkHresult(abiITextDocument2_64(ptr, Options, Mask))
    fun GetActiveStory(ppStory: CPointer<*>?): Int = checkHresult(abiITextDocument2_65(ptr, ppStory))
    fun GetActiveStory(ppStory: CValuesRef<*>?): Int = memScoped { GetActiveStory(ppStory?.getPointer(this)) }
    fun SetActiveStory(pStory: CPointer<*>?): Int = checkHresult(abiITextDocument2_66(ptr, pStory))
    fun SetActiveStory(pStory: CValuesRef<*>?): Int = memScoped { SetActiveStory(pStory?.getPointer(this)) }
    fun GetMainStory(ppStory: CPointer<*>?): Int = checkHresult(abiITextDocument2_67(ptr, ppStory))
    fun GetMainStory(ppStory: CValuesRef<*>?): Int = memScoped { GetMainStory(ppStory?.getPointer(this)) }
    fun GetNewStory(ppStory: CPointer<*>?): Int = checkHresult(abiITextDocument2_68(ptr, ppStory))
    fun GetNewStory(ppStory: CValuesRef<*>?): Int = memScoped { GetNewStory(ppStory?.getPointer(this)) }
    fun GetStory(Index: Int, ppStory: CPointer<*>?): Int = checkHresult(abiITextDocument2_69(ptr, Index, ppStory))
    fun GetStory(Index: Int, ppStory: CValuesRef<*>?): Int = memScoped { GetStory(Index, ppStory?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5e0u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)
    }
}

interface ITextDocument2Impl : ITextDocumentImpl {
    fun GetCaretType(pValue: COpaquePointer?): Int
    fun SetCaretType(Value: Int): Int
    fun GetDisplays(ppDisplays: COpaquePointer?): Int
    fun GetDocumentFont(ppFont: COpaquePointer?): Int
    fun SetDocumentFont(pFont: COpaquePointer?): Int
    fun GetDocumentPara(ppPara: COpaquePointer?): Int
    fun SetDocumentPara(pPara: COpaquePointer?): Int
    fun GetEastAsianFlags(pFlags: COpaquePointer?): Int
    fun GetGenerator(pbstr: COpaquePointer?): Int
    fun SetIMEInProgress(Value: Int): Int
    fun GetNotificationMode(pValue: COpaquePointer?): Int
    fun SetNotificationMode(Value: Int): Int
    fun GetSelection2(ppSel: COpaquePointer?): Int
    fun GetStoryRanges2(ppStories: COpaquePointer?): Int
    fun GetTypographyOptions(pOptions: COpaquePointer?): Int
    fun GetVersion(pValue: COpaquePointer?): Int
    fun GetWindow(pHwnd: COpaquePointer?): Int
    fun AttachMsgFilter(pFilter: COpaquePointer?): Int
    fun CheckTextLimit(cch: Int, pcch: COpaquePointer?): Int
    fun GetCallManager(ppVoid: COpaquePointer?): Int
    fun GetClientRect(Type: Int, pLeft: COpaquePointer?, pTop: COpaquePointer?, pRight: COpaquePointer?, pBottom: COpaquePointer?): Int
    fun GetEffectColor(Index: Int, pValue: COpaquePointer?): Int
    fun GetImmContext(pContext: COpaquePointer?): Int
    fun GetPreferredFont(cp: Int, CharRep: Int, Options: Int, curCharRep: Int, curFontSize: Int, pbstr: COpaquePointer?, pPitchAndFamily: COpaquePointer?, pNewFontSize: COpaquePointer?): Int
    fun GetProperty(Type: Int, pValue: COpaquePointer?): Int
    fun GetStrings(ppStrs: COpaquePointer?): Int
    fun Notify(Notify: Int): Int
    fun Range2(cpActive: Int, cpAnchor: Int, ppRange: COpaquePointer?): Int
    fun RangeFromPoint2(x: Int, y: Int, Type: Int, ppRange: COpaquePointer?): Int
    fun ReleaseCallManager(pVoid: COpaquePointer?): Int
    fun ReleaseImmContext(Context: Long): Int
    fun SetEffectColor(Index: Int, Value: Int): Int
    fun SetProperty(Type: Int, Value: Int): Int
    fun SetTypographyOptions(Options: Int, Mask: Int): Int
    fun SysBeep(): Int
    fun Update(Value: Int): Int
    fun UpdateWindow(): Int
    fun GetMathProperties(pOptions: COpaquePointer?): Int
    fun SetMathProperties(Options: Int, Mask: Int): Int
    fun GetActiveStory(ppStory: COpaquePointer?): Int
    fun SetActiveStory(pStory: COpaquePointer?): Int
    fun GetMainStory(ppStory: COpaquePointer?): Int
    fun GetNewStory(ppStory: COpaquePointer?): Int
    fun GetStory(Index: Int, ppStory: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5e0u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc241f5e0u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL), guidOf(0x8cc497c0u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetStoryCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetStoryRanges(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetSaved(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextDocument2Impl).SetSaved(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetDefaultTabStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextDocument2Impl).SetDefaultTabStop(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).New() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as ITextDocument2Impl).Open(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as ITextDocument2Impl).Save(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).Freeze(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).Unfreeze(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).BeginEditCollection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).EndEditCollection() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).Undo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).Redo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).Range(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).RangeFromPoint(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetCaretType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextDocument2Impl).SetCaretType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetDisplays(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetDocumentFont(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).SetDocumentFont(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetDocumentPara(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).SetDocumentPara(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetEastAsianFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetGenerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextDocument2Impl).SetIMEInProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetNotificationMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextDocument2Impl).SetNotificationMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetSelection2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetStoryRanges2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetTypographyOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).AttachMsgFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).CheckTextLimit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetCallManager(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetClientRect(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetEffectColor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetImmContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetPreferredFont(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetStrings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextDocument2Impl).Notify(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).Range2(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).RangeFromPoint2(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).ReleaseCallManager(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as ITextDocument2Impl).ReleaseImmContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextDocument2Impl).SetEffectColor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextDocument2Impl).SetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextDocument2Impl).SetTypographyOptions(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).SysBeep() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextDocument2Impl).Update(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).UpdateWindow() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetMathProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextDocument2Impl).SetMathProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetActiveStory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).SetActiveStory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetMainStory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetNewStory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextDocument2Impl).GetStory(a0, a1) } },
            ))
        }
    }
}

private fun abiITextDocument2Old_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2Old_27(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 27).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiITextDocument2Old_28(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextDocument2Old_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2Old_30(self: COpaquePointer?, a0: Int): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextDocument2Old_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2Old_32(self: COpaquePointer?, a0: Long): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiITextDocument2Old_33(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, address(a5), address(a6), address(a7))

private fun abiITextDocument2Old_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2Old_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextDocument2Old_36(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

private fun abiITextDocument2Old_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2Old_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2Old_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2Old_40(self: COpaquePointer?): Int = method(self, 40).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextDocument2Old_41(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextDocument2Old_42(self: COpaquePointer?, a0: Int): Int = method(self, 42).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextDocument2Old_43(self: COpaquePointer?): Int = method(self, 43).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextDocument2Old_44(self: COpaquePointer?, a0: Int): Int = method(self, 44).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextDocument2Old_45(self: COpaquePointer?, a0: Int): Int = method(self, 45).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextDocument2Old_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2Old_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2Old_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextDocument2Old_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITextDocument2Old(ptr: COpaquePointer) : ITextDocument(ptr) {
    fun AttachMsgFilter(pFilter: CPointer<*>?): Int = checkHresult(abiITextDocument2Old_26(ptr, pFilter))
    fun AttachMsgFilter(pFilter: CValuesRef<*>?): Int = memScoped { AttachMsgFilter(pFilter?.getPointer(this)) }
    fun SetEffectColor(Index: Int, cr: UInt): Int = checkHresult(abiITextDocument2Old_27(ptr, Index, cr))
    fun GetEffectColor(Index: Int, pcr: CPointer<*>?): Int = checkHresult(abiITextDocument2Old_28(ptr, Index, pcr))
    fun GetEffectColor(Index: Int, pcr: CValuesRef<*>?): Int = memScoped { GetEffectColor(Index, pcr?.getPointer(this)) }
    fun GetCaretType(pCaretType: CPointer<*>?): Int = checkHresult(abiITextDocument2Old_29(ptr, pCaretType))
    fun GetCaretType(pCaretType: CValuesRef<*>?): Int = memScoped { GetCaretType(pCaretType?.getPointer(this)) }
    fun SetCaretType(CaretType: Int): Int = checkHresult(abiITextDocument2Old_30(ptr, CaretType))
    fun GetImmContext(pContext: CPointer<*>?): Int = checkHresult(abiITextDocument2Old_31(ptr, pContext))
    fun GetImmContext(pContext: CValuesRef<*>?): Int = memScoped { GetImmContext(pContext?.getPointer(this)) }
    fun ReleaseImmContext(Context: Long): Int = checkHresult(abiITextDocument2Old_32(ptr, Context))
    fun GetPreferredFont(cp: Int, CharRep: Int, Option: Int, CharRepCur: Int, curFontSize: Int, pbstr: CPointer<*>?, pPitchAndFamily: CPointer<*>?, pNewFontSize: CPointer<*>?): Int = checkHresult(abiITextDocument2Old_33(ptr, cp, CharRep, Option, CharRepCur, curFontSize, pbstr, pPitchAndFamily, pNewFontSize))
    fun GetPreferredFont(cp: Int, CharRep: Int, Option: Int, CharRepCur: Int, curFontSize: Int, pbstr: CValuesRef<*>?, pPitchAndFamily: CValuesRef<*>?, pNewFontSize: CValuesRef<*>?): Int = memScoped { GetPreferredFont(cp, CharRep, Option, CharRepCur, curFontSize, pbstr?.getPointer(this), pPitchAndFamily?.getPointer(this), pNewFontSize?.getPointer(this)) }
    fun GetNotificationMode(pMode: CPointer<*>?): Int = checkHresult(abiITextDocument2Old_34(ptr, pMode))
    fun GetNotificationMode(pMode: CValuesRef<*>?): Int = memScoped { GetNotificationMode(pMode?.getPointer(this)) }
    fun SetNotificationMode(Mode: Int): Int = checkHresult(abiITextDocument2Old_35(ptr, Mode))
    fun GetClientRect(Type: Int, pLeft: CPointer<*>?, pTop: CPointer<*>?, pRight: CPointer<*>?, pBottom: CPointer<*>?): Int = checkHresult(abiITextDocument2Old_36(ptr, Type, pLeft, pTop, pRight, pBottom))
    fun GetClientRect(Type: Int, pLeft: CValuesRef<*>?, pTop: CValuesRef<*>?, pRight: CValuesRef<*>?, pBottom: CValuesRef<*>?): Int = memScoped { GetClientRect(Type, pLeft?.getPointer(this), pTop?.getPointer(this), pRight?.getPointer(this), pBottom?.getPointer(this)) }
    fun GetSelection2(ppSel: CPointer<*>?): Int = checkHresult(abiITextDocument2Old_37(ptr, ppSel))
    fun GetSelection2(ppSel: CValuesRef<*>?): Int = memScoped { GetSelection2(ppSel?.getPointer(this)) }
    fun GetWindow(phWnd: CPointer<*>?): Int = checkHresult(abiITextDocument2Old_38(ptr, phWnd))
    fun GetWindow(phWnd: CValuesRef<*>?): Int = memScoped { GetWindow(phWnd?.getPointer(this)) }
    fun GetFEFlags(pFlags: CPointer<*>?): Int = checkHresult(abiITextDocument2Old_39(ptr, pFlags))
    fun GetFEFlags(pFlags: CValuesRef<*>?): Int = memScoped { GetFEFlags(pFlags?.getPointer(this)) }
    fun UpdateWindow(): Int = checkHresult(abiITextDocument2Old_40(ptr))
    fun CheckTextLimit(cch: Int, pcch: CPointer<*>?): Int = checkHresult(abiITextDocument2Old_41(ptr, cch, pcch))
    fun CheckTextLimit(cch: Int, pcch: CValuesRef<*>?): Int = memScoped { CheckTextLimit(cch, pcch?.getPointer(this)) }
    fun IMEInProgress(Value: Int): Int = checkHresult(abiITextDocument2Old_42(ptr, Value))
    fun SysBeep(): Int = checkHresult(abiITextDocument2Old_43(ptr))
    fun Update(Mode: Int): Int = checkHresult(abiITextDocument2Old_44(ptr, Mode))
    fun Notify(Notify: Int): Int = checkHresult(abiITextDocument2Old_45(ptr, Notify))
    fun GetDocumentFont(ppITextFont: CPointer<*>?): Int = checkHresult(abiITextDocument2Old_46(ptr, ppITextFont))
    fun GetDocumentFont(ppITextFont: CValuesRef<*>?): Int = memScoped { GetDocumentFont(ppITextFont?.getPointer(this)) }
    fun GetDocumentPara(ppITextPara: CPointer<*>?): Int = checkHresult(abiITextDocument2Old_47(ptr, ppITextPara))
    fun GetDocumentPara(ppITextPara: CValuesRef<*>?): Int = memScoped { GetDocumentPara(ppITextPara?.getPointer(this)) }
    fun GetCallManager(ppVoid: CPointer<*>?): Int = checkHresult(abiITextDocument2Old_48(ptr, ppVoid))
    fun GetCallManager(ppVoid: CValuesRef<*>?): Int = memScoped { GetCallManager(ppVoid?.getPointer(this)) }
    fun ReleaseCallManager(pVoid: CPointer<*>?): Int = checkHresult(abiITextDocument2Old_49(ptr, pVoid))
    fun ReleaseCallManager(pVoid: CValuesRef<*>?): Int = memScoped { ReleaseCallManager(pVoid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c25500u, 0x4268u, 0x11d1u, 0x883a3c8b00c10000uL)
    }
}

interface ITextDocument2OldImpl : ITextDocumentImpl {
    fun AttachMsgFilter(pFilter: COpaquePointer?): Int
    fun SetEffectColor(Index: Int, cr: UInt): Int
    fun GetEffectColor(Index: Int, pcr: COpaquePointer?): Int
    fun GetCaretType(pCaretType: COpaquePointer?): Int
    fun SetCaretType(CaretType: Int): Int
    fun GetImmContext(pContext: COpaquePointer?): Int
    fun ReleaseImmContext(Context: Long): Int
    fun GetPreferredFont(cp: Int, CharRep: Int, Option: Int, CharRepCur: Int, curFontSize: Int, pbstr: COpaquePointer?, pPitchAndFamily: COpaquePointer?, pNewFontSize: COpaquePointer?): Int
    fun GetNotificationMode(pMode: COpaquePointer?): Int
    fun SetNotificationMode(Mode: Int): Int
    fun GetClientRect(Type: Int, pLeft: COpaquePointer?, pTop: COpaquePointer?, pRight: COpaquePointer?, pBottom: COpaquePointer?): Int
    fun GetSelection2(ppSel: COpaquePointer?): Int
    fun GetWindow(phWnd: COpaquePointer?): Int
    fun GetFEFlags(pFlags: COpaquePointer?): Int
    fun UpdateWindow(): Int
    fun CheckTextLimit(cch: Int, pcch: COpaquePointer?): Int
    fun IMEInProgress(Value: Int): Int
    fun SysBeep(): Int
    fun Update(Mode: Int): Int
    fun Notify(Notify: Int): Int
    fun GetDocumentFont(ppITextFont: COpaquePointer?): Int
    fun GetDocumentPara(ppITextPara: COpaquePointer?): Int
    fun GetCallManager(ppVoid: COpaquePointer?): Int
    fun ReleaseCallManager(pVoid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c25500u, 0x4268u, 0x11d1u, 0x883a3c8b00c10000uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1c25500u, 0x4268u, 0x11d1u, 0x883a3c8b00c10000uL), guidOf(0x8cc497c0u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetStoryCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetStoryRanges(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetSaved(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextDocument2OldImpl).SetSaved(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetDefaultTabStop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextDocument2OldImpl).SetDefaultTabStop(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).New() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as ITextDocument2OldImpl).Open(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as ITextDocument2OldImpl).Save(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).Freeze(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).Unfreeze(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).BeginEditCollection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).EndEditCollection() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).Undo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).Redo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).Range(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).RangeFromPoint(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).AttachMsgFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as ITextDocument2OldImpl).SetEffectColor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetEffectColor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetCaretType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextDocument2OldImpl).SetCaretType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetImmContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as ITextDocument2OldImpl).ReleaseImmContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetPreferredFont(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetNotificationMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextDocument2OldImpl).SetNotificationMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetClientRect(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetSelection2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetFEFlags(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).UpdateWindow() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).CheckTextLimit(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextDocument2OldImpl).IMEInProgress(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).SysBeep() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextDocument2OldImpl).Update(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextDocument2OldImpl).Notify(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetDocumentFont(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetDocumentPara(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).GetCallManager(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextDocument2OldImpl).ReleaseCallManager(a0) } },
            ))
        }
    }
}

private fun abiITextFont_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextFont_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_27(self: COpaquePointer?, a0: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_29(self: COpaquePointer?, a0: Int): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_31(self: COpaquePointer?, a0: Int): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_33(self: COpaquePointer?, a0: Float): Int = method(self, 33).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextFont_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_39(self: COpaquePointer?, a0: Int): Int = method(self, 39).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_41(self: COpaquePointer?, a0: Float): Int = method(self, 41).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextFont_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_43(self: COpaquePointer?, a0: Int): Int = method(self, 43).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_45(self: COpaquePointer?, a0: Int): Int = method(self, 45).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_47(self: COpaquePointer?, a0: Float): Int = method(self, 47).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextFont_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_49(self: COpaquePointer?, a0: Int): Int = method(self, 49).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_51(self: COpaquePointer?, a0: Float): Int = method(self, 51).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextFont_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_53(self: COpaquePointer?, a0: Int): Int = method(self, 53).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_55(self: COpaquePointer?, a0: Int): Int = method(self, 55).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_57(self: COpaquePointer?, a0: Int): Int = method(self, 57).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_59(self: COpaquePointer?, a0: Int): Int = method(self, 59).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont_61(self: COpaquePointer?, a0: Int): Int = method(self, 61).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ITextFont(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetDuplicate(ppFont: CPointer<*>?): Int = checkHresult(abiITextFont_7(ptr, ppFont))
    fun GetDuplicate(ppFont: CValuesRef<*>?): Int = memScoped { GetDuplicate(ppFont?.getPointer(this)) }
    fun SetDuplicate(pFont: CPointer<*>?): Int = checkHresult(abiITextFont_8(ptr, pFont))
    fun SetDuplicate(pFont: CValuesRef<*>?): Int = memScoped { SetDuplicate(pFont?.getPointer(this)) }
    fun CanChange(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_9(ptr, pValue))
    fun CanChange(pValue: CValuesRef<*>?): Int = memScoped { CanChange(pValue?.getPointer(this)) }
    fun IsEqual(pFont: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiITextFont_10(ptr, pFont, pValue))
    fun IsEqual(pFont: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { IsEqual(pFont?.getPointer(this), pValue?.getPointer(this)) }
    fun Reset(Value: Int): Int = checkHresult(abiITextFont_11(ptr, Value))
    fun GetStyle(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_12(ptr, pValue))
    fun GetStyle(pValue: CValuesRef<*>?): Int = memScoped { GetStyle(pValue?.getPointer(this)) }
    fun SetStyle(Value: Int): Int = checkHresult(abiITextFont_13(ptr, Value))
    fun GetAllCaps(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_14(ptr, pValue))
    fun GetAllCaps(pValue: CValuesRef<*>?): Int = memScoped { GetAllCaps(pValue?.getPointer(this)) }
    fun SetAllCaps(Value: Int): Int = checkHresult(abiITextFont_15(ptr, Value))
    fun GetAnimation(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_16(ptr, pValue))
    fun GetAnimation(pValue: CValuesRef<*>?): Int = memScoped { GetAnimation(pValue?.getPointer(this)) }
    fun SetAnimation(Value: Int): Int = checkHresult(abiITextFont_17(ptr, Value))
    fun GetBackColor(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_18(ptr, pValue))
    fun GetBackColor(pValue: CValuesRef<*>?): Int = memScoped { GetBackColor(pValue?.getPointer(this)) }
    fun SetBackColor(Value: Int): Int = checkHresult(abiITextFont_19(ptr, Value))
    fun GetBold(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_20(ptr, pValue))
    fun GetBold(pValue: CValuesRef<*>?): Int = memScoped { GetBold(pValue?.getPointer(this)) }
    fun SetBold(Value: Int): Int = checkHresult(abiITextFont_21(ptr, Value))
    fun GetEmboss(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_22(ptr, pValue))
    fun GetEmboss(pValue: CValuesRef<*>?): Int = memScoped { GetEmboss(pValue?.getPointer(this)) }
    fun SetEmboss(Value: Int): Int = checkHresult(abiITextFont_23(ptr, Value))
    fun GetForeColor(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_24(ptr, pValue))
    fun GetForeColor(pValue: CValuesRef<*>?): Int = memScoped { GetForeColor(pValue?.getPointer(this)) }
    fun SetForeColor(Value: Int): Int = checkHresult(abiITextFont_25(ptr, Value))
    fun GetHidden(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_26(ptr, pValue))
    fun GetHidden(pValue: CValuesRef<*>?): Int = memScoped { GetHidden(pValue?.getPointer(this)) }
    fun SetHidden(Value: Int): Int = checkHresult(abiITextFont_27(ptr, Value))
    fun GetEngrave(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_28(ptr, pValue))
    fun GetEngrave(pValue: CValuesRef<*>?): Int = memScoped { GetEngrave(pValue?.getPointer(this)) }
    fun SetEngrave(Value: Int): Int = checkHresult(abiITextFont_29(ptr, Value))
    fun GetItalic(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_30(ptr, pValue))
    fun GetItalic(pValue: CValuesRef<*>?): Int = memScoped { GetItalic(pValue?.getPointer(this)) }
    fun SetItalic(Value: Int): Int = checkHresult(abiITextFont_31(ptr, Value))
    fun GetKerning(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_32(ptr, pValue))
    fun GetKerning(pValue: CValuesRef<*>?): Int = memScoped { GetKerning(pValue?.getPointer(this)) }
    fun SetKerning(Value: Float): Int = checkHresult(abiITextFont_33(ptr, Value))
    fun GetLanguageID(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_34(ptr, pValue))
    fun GetLanguageID(pValue: CValuesRef<*>?): Int = memScoped { GetLanguageID(pValue?.getPointer(this)) }
    fun SetLanguageID(Value: Int): Int = checkHresult(abiITextFont_35(ptr, Value))
    fun GetName(pbstr: CPointer<*>?): Int = checkHresult(abiITextFont_36(ptr, pbstr))
    fun GetName(pbstr: CValuesRef<*>?): Int = memScoped { GetName(pbstr?.getPointer(this)) }
    fun SetName(bstr: CPointer<*>?): Int = checkHresult(abiITextFont_37(ptr, bstr))
    fun SetName(bstr: CValuesRef<*>?): Int = memScoped { SetName(bstr?.getPointer(this)) }
    fun GetOutline(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_38(ptr, pValue))
    fun GetOutline(pValue: CValuesRef<*>?): Int = memScoped { GetOutline(pValue?.getPointer(this)) }
    fun SetOutline(Value: Int): Int = checkHresult(abiITextFont_39(ptr, Value))
    fun GetPosition(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_40(ptr, pValue))
    fun GetPosition(pValue: CValuesRef<*>?): Int = memScoped { GetPosition(pValue?.getPointer(this)) }
    fun SetPosition(Value: Float): Int = checkHresult(abiITextFont_41(ptr, Value))
    fun GetProtected(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_42(ptr, pValue))
    fun GetProtected(pValue: CValuesRef<*>?): Int = memScoped { GetProtected(pValue?.getPointer(this)) }
    fun SetProtected(Value: Int): Int = checkHresult(abiITextFont_43(ptr, Value))
    fun GetShadow(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_44(ptr, pValue))
    fun GetShadow(pValue: CValuesRef<*>?): Int = memScoped { GetShadow(pValue?.getPointer(this)) }
    fun SetShadow(Value: Int): Int = checkHresult(abiITextFont_45(ptr, Value))
    fun GetSize(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_46(ptr, pValue))
    fun GetSize(pValue: CValuesRef<*>?): Int = memScoped { GetSize(pValue?.getPointer(this)) }
    fun SetSize(Value: Float): Int = checkHresult(abiITextFont_47(ptr, Value))
    fun GetSmallCaps(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_48(ptr, pValue))
    fun GetSmallCaps(pValue: CValuesRef<*>?): Int = memScoped { GetSmallCaps(pValue?.getPointer(this)) }
    fun SetSmallCaps(Value: Int): Int = checkHresult(abiITextFont_49(ptr, Value))
    fun GetSpacing(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_50(ptr, pValue))
    fun GetSpacing(pValue: CValuesRef<*>?): Int = memScoped { GetSpacing(pValue?.getPointer(this)) }
    fun SetSpacing(Value: Float): Int = checkHresult(abiITextFont_51(ptr, Value))
    fun GetStrikeThrough(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_52(ptr, pValue))
    fun GetStrikeThrough(pValue: CValuesRef<*>?): Int = memScoped { GetStrikeThrough(pValue?.getPointer(this)) }
    fun SetStrikeThrough(Value: Int): Int = checkHresult(abiITextFont_53(ptr, Value))
    fun GetSubscript(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_54(ptr, pValue))
    fun GetSubscript(pValue: CValuesRef<*>?): Int = memScoped { GetSubscript(pValue?.getPointer(this)) }
    fun SetSubscript(Value: Int): Int = checkHresult(abiITextFont_55(ptr, Value))
    fun GetSuperscript(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_56(ptr, pValue))
    fun GetSuperscript(pValue: CValuesRef<*>?): Int = memScoped { GetSuperscript(pValue?.getPointer(this)) }
    fun SetSuperscript(Value: Int): Int = checkHresult(abiITextFont_57(ptr, Value))
    fun GetUnderline(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_58(ptr, pValue))
    fun GetUnderline(pValue: CValuesRef<*>?): Int = memScoped { GetUnderline(pValue?.getPointer(this)) }
    fun SetUnderline(Value: Int): Int = checkHresult(abiITextFont_59(ptr, Value))
    fun GetWeight(pValue: CPointer<*>?): Int = checkHresult(abiITextFont_60(ptr, pValue))
    fun GetWeight(pValue: CValuesRef<*>?): Int = memScoped { GetWeight(pValue?.getPointer(this)) }
    fun SetWeight(Value: Int): Int = checkHresult(abiITextFont_61(ptr, Value))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cc497c3u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL)
    }
}

interface ITextFontImpl : windows.win32.system.com.IDispatchImpl {
    fun GetDuplicate(ppFont: COpaquePointer?): Int
    fun SetDuplicate(pFont: COpaquePointer?): Int
    fun CanChange(pValue: COpaquePointer?): Int
    fun IsEqual(pFont: COpaquePointer?, pValue: COpaquePointer?): Int
    fun Reset(Value: Int): Int
    fun GetStyle(pValue: COpaquePointer?): Int
    fun SetStyle(Value: Int): Int
    fun GetAllCaps(pValue: COpaquePointer?): Int
    fun SetAllCaps(Value: Int): Int
    fun GetAnimation(pValue: COpaquePointer?): Int
    fun SetAnimation(Value: Int): Int
    fun GetBackColor(pValue: COpaquePointer?): Int
    fun SetBackColor(Value: Int): Int
    fun GetBold(pValue: COpaquePointer?): Int
    fun SetBold(Value: Int): Int
    fun GetEmboss(pValue: COpaquePointer?): Int
    fun SetEmboss(Value: Int): Int
    fun GetForeColor(pValue: COpaquePointer?): Int
    fun SetForeColor(Value: Int): Int
    fun GetHidden(pValue: COpaquePointer?): Int
    fun SetHidden(Value: Int): Int
    fun GetEngrave(pValue: COpaquePointer?): Int
    fun SetEngrave(Value: Int): Int
    fun GetItalic(pValue: COpaquePointer?): Int
    fun SetItalic(Value: Int): Int
    fun GetKerning(pValue: COpaquePointer?): Int
    fun SetKerning(Value: Float): Int
    fun GetLanguageID(pValue: COpaquePointer?): Int
    fun SetLanguageID(Value: Int): Int
    fun GetName(pbstr: COpaquePointer?): Int
    fun SetName(bstr: COpaquePointer?): Int
    fun GetOutline(pValue: COpaquePointer?): Int
    fun SetOutline(Value: Int): Int
    fun GetPosition(pValue: COpaquePointer?): Int
    fun SetPosition(Value: Float): Int
    fun GetProtected(pValue: COpaquePointer?): Int
    fun SetProtected(Value: Int): Int
    fun GetShadow(pValue: COpaquePointer?): Int
    fun SetShadow(Value: Int): Int
    fun GetSize(pValue: COpaquePointer?): Int
    fun SetSize(Value: Float): Int
    fun GetSmallCaps(pValue: COpaquePointer?): Int
    fun SetSmallCaps(Value: Int): Int
    fun GetSpacing(pValue: COpaquePointer?): Int
    fun SetSpacing(Value: Float): Int
    fun GetStrikeThrough(pValue: COpaquePointer?): Int
    fun SetStrikeThrough(Value: Int): Int
    fun GetSubscript(pValue: COpaquePointer?): Int
    fun SetSubscript(Value: Int): Int
    fun GetSuperscript(pValue: COpaquePointer?): Int
    fun SetSuperscript(Value: Int): Int
    fun GetUnderline(pValue: COpaquePointer?): Int
    fun SetUnderline(Value: Int): Int
    fun GetWeight(pValue: COpaquePointer?): Int
    fun SetWeight(Value: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cc497c3u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8cc497c3u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetDuplicate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).SetDuplicate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).CanChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).IsEqual(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).Reset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetAllCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetAllCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetAnimation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetAnimation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetBackColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetBackColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetBold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetBold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetEmboss(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetEmboss(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetForeColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetForeColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetEngrave(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetEngrave(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetItalic(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetItalic(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetKerning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextFontImpl).SetKerning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetLanguageID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetLanguageID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetOutline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetOutline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextFontImpl).SetPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetProtected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetProtected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetShadow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetShadow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextFontImpl).SetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetSmallCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetSmallCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetSpacing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextFontImpl).SetSpacing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetStrikeThrough(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetStrikeThrough(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetSubscript(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetSubscript(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetSuperscript(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetSuperscript(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetUnderline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetUnderline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFontImpl).GetWeight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFontImpl).SetWeight(a0) } },
            ))
        }
    }
}

private fun abiITextFont2_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_63(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_64(self: COpaquePointer?, a0: Int): Int = method(self, 64).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont2_65(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_66(self: COpaquePointer?, a0: Int): Int = method(self, 66).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont2_67(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_68(self: COpaquePointer?, a0: Int): Int = method(self, 68).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont2_69(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_70(self: COpaquePointer?, a0: Int): Int = method(self, 70).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont2_71(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_72(self: COpaquePointer?, a0: Int): Int = method(self, 72).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont2_73(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 73).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_74(self: COpaquePointer?, a0: Int): Int = method(self, 74).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont2_75(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 75).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_76(self: COpaquePointer?, a0: Int): Int = method(self, 76).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont2_77(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_78(self: COpaquePointer?, a0: Int): Int = method(self, 78).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont2_79(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 79).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_80(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 80).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_81(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 81).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_82(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 82).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_83(self: COpaquePointer?, a0: Int): Int = method(self, 83).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont2_84(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 84).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_85(self: COpaquePointer?, a0: Int): Int = method(self, 85).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont2_86(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 86).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_87(self: COpaquePointer?, a0: Int): Int = method(self, 87).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont2_88(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 88).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_89(self: COpaquePointer?, a0: Int): Int = method(self, 89).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont2_90(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 90).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_91(self: COpaquePointer?, a0: Int): Int = method(self, 91).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont2_92(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 92).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_93(self: COpaquePointer?, a0: Int): Int = method(self, 93).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont2_94(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 94).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_95(self: COpaquePointer?, a0: Int): Int = method(self, 95).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont2_96(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 96).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_97(self: COpaquePointer?, a0: Float): Int = method(self, 97).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextFont2_98(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 98).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextFont2_99(self: COpaquePointer?, a0: Int): Int = method(self, 99).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextFont2_100(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 100).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextFont2_101(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 101).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextFont2_102(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 102).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextFont2_103(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 103).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiITextFont2_104(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 104).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextFont2_105(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 105).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextFont2_106(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 106).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextFont2_107(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 107).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class ITextFont2(ptr: COpaquePointer) : ITextFont(ptr) {
    fun GetCount(pCount: CPointer<*>?): Int = checkHresult(abiITextFont2_62(ptr, pCount))
    fun GetCount(pCount: CValuesRef<*>?): Int = memScoped { GetCount(pCount?.getPointer(this)) }
    fun GetAutoLigatures(pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_63(ptr, pValue))
    fun GetAutoLigatures(pValue: CValuesRef<*>?): Int = memScoped { GetAutoLigatures(pValue?.getPointer(this)) }
    fun SetAutoLigatures(Value: Int): Int = checkHresult(abiITextFont2_64(ptr, Value))
    fun GetAutospaceAlpha(pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_65(ptr, pValue))
    fun GetAutospaceAlpha(pValue: CValuesRef<*>?): Int = memScoped { GetAutospaceAlpha(pValue?.getPointer(this)) }
    fun SetAutospaceAlpha(Value: Int): Int = checkHresult(abiITextFont2_66(ptr, Value))
    fun GetAutospaceNumeric(pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_67(ptr, pValue))
    fun GetAutospaceNumeric(pValue: CValuesRef<*>?): Int = memScoped { GetAutospaceNumeric(pValue?.getPointer(this)) }
    fun SetAutospaceNumeric(Value: Int): Int = checkHresult(abiITextFont2_68(ptr, Value))
    fun GetAutospaceParens(pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_69(ptr, pValue))
    fun GetAutospaceParens(pValue: CValuesRef<*>?): Int = memScoped { GetAutospaceParens(pValue?.getPointer(this)) }
    fun SetAutospaceParens(Value: Int): Int = checkHresult(abiITextFont2_70(ptr, Value))
    fun GetCharRep(pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_71(ptr, pValue))
    fun GetCharRep(pValue: CValuesRef<*>?): Int = memScoped { GetCharRep(pValue?.getPointer(this)) }
    fun SetCharRep(Value: Int): Int = checkHresult(abiITextFont2_72(ptr, Value))
    fun GetCompressionMode(pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_73(ptr, pValue))
    fun GetCompressionMode(pValue: CValuesRef<*>?): Int = memScoped { GetCompressionMode(pValue?.getPointer(this)) }
    fun SetCompressionMode(Value: Int): Int = checkHresult(abiITextFont2_74(ptr, Value))
    fun GetCookie(pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_75(ptr, pValue))
    fun GetCookie(pValue: CValuesRef<*>?): Int = memScoped { GetCookie(pValue?.getPointer(this)) }
    fun SetCookie(Value: Int): Int = checkHresult(abiITextFont2_76(ptr, Value))
    fun GetDoubleStrike(pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_77(ptr, pValue))
    fun GetDoubleStrike(pValue: CValuesRef<*>?): Int = memScoped { GetDoubleStrike(pValue?.getPointer(this)) }
    fun SetDoubleStrike(Value: Int): Int = checkHresult(abiITextFont2_78(ptr, Value))
    fun GetDuplicate2(ppFont: CPointer<*>?): Int = checkHresult(abiITextFont2_79(ptr, ppFont))
    fun GetDuplicate2(ppFont: CValuesRef<*>?): Int = memScoped { GetDuplicate2(ppFont?.getPointer(this)) }
    fun SetDuplicate2(pFont: CPointer<*>?): Int = checkHresult(abiITextFont2_80(ptr, pFont))
    fun SetDuplicate2(pFont: CValuesRef<*>?): Int = memScoped { SetDuplicate2(pFont?.getPointer(this)) }
    fun GetLinkType(pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_81(ptr, pValue))
    fun GetLinkType(pValue: CValuesRef<*>?): Int = memScoped { GetLinkType(pValue?.getPointer(this)) }
    fun GetMathZone(pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_82(ptr, pValue))
    fun GetMathZone(pValue: CValuesRef<*>?): Int = memScoped { GetMathZone(pValue?.getPointer(this)) }
    fun SetMathZone(Value: Int): Int = checkHresult(abiITextFont2_83(ptr, Value))
    fun GetModWidthPairs(pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_84(ptr, pValue))
    fun GetModWidthPairs(pValue: CValuesRef<*>?): Int = memScoped { GetModWidthPairs(pValue?.getPointer(this)) }
    fun SetModWidthPairs(Value: Int): Int = checkHresult(abiITextFont2_85(ptr, Value))
    fun GetModWidthSpace(pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_86(ptr, pValue))
    fun GetModWidthSpace(pValue: CValuesRef<*>?): Int = memScoped { GetModWidthSpace(pValue?.getPointer(this)) }
    fun SetModWidthSpace(Value: Int): Int = checkHresult(abiITextFont2_87(ptr, Value))
    fun GetOldNumbers(pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_88(ptr, pValue))
    fun GetOldNumbers(pValue: CValuesRef<*>?): Int = memScoped { GetOldNumbers(pValue?.getPointer(this)) }
    fun SetOldNumbers(Value: Int): Int = checkHresult(abiITextFont2_89(ptr, Value))
    fun GetOverlapping(pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_90(ptr, pValue))
    fun GetOverlapping(pValue: CValuesRef<*>?): Int = memScoped { GetOverlapping(pValue?.getPointer(this)) }
    fun SetOverlapping(Value: Int): Int = checkHresult(abiITextFont2_91(ptr, Value))
    fun GetPositionSubSuper(pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_92(ptr, pValue))
    fun GetPositionSubSuper(pValue: CValuesRef<*>?): Int = memScoped { GetPositionSubSuper(pValue?.getPointer(this)) }
    fun SetPositionSubSuper(Value: Int): Int = checkHresult(abiITextFont2_93(ptr, Value))
    fun GetScaling(pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_94(ptr, pValue))
    fun GetScaling(pValue: CValuesRef<*>?): Int = memScoped { GetScaling(pValue?.getPointer(this)) }
    fun SetScaling(Value: Int): Int = checkHresult(abiITextFont2_95(ptr, Value))
    fun GetSpaceExtension(pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_96(ptr, pValue))
    fun GetSpaceExtension(pValue: CValuesRef<*>?): Int = memScoped { GetSpaceExtension(pValue?.getPointer(this)) }
    fun SetSpaceExtension(Value: Float): Int = checkHresult(abiITextFont2_97(ptr, Value))
    fun GetUnderlinePositionMode(pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_98(ptr, pValue))
    fun GetUnderlinePositionMode(pValue: CValuesRef<*>?): Int = memScoped { GetUnderlinePositionMode(pValue?.getPointer(this)) }
    fun SetUnderlinePositionMode(Value: Int): Int = checkHresult(abiITextFont2_99(ptr, Value))
    fun GetEffects(pValue: CPointer<*>?, pMask: CPointer<*>?): Int = checkHresult(abiITextFont2_100(ptr, pValue, pMask))
    fun GetEffects(pValue: CValuesRef<*>?, pMask: CValuesRef<*>?): Int = memScoped { GetEffects(pValue?.getPointer(this), pMask?.getPointer(this)) }
    fun GetEffects2(pValue: CPointer<*>?, pMask: CPointer<*>?): Int = checkHresult(abiITextFont2_101(ptr, pValue, pMask))
    fun GetEffects2(pValue: CValuesRef<*>?, pMask: CValuesRef<*>?): Int = memScoped { GetEffects2(pValue?.getPointer(this), pMask?.getPointer(this)) }
    fun GetProperty(Type: Int, pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_102(ptr, Type, pValue))
    fun GetProperty(Type: Int, pValue: CValuesRef<*>?): Int = memScoped { GetProperty(Type, pValue?.getPointer(this)) }
    fun GetPropertyInfo(Index: Int, pType: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiITextFont2_103(ptr, Index, pType, pValue))
    fun GetPropertyInfo(Index: Int, pType: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetPropertyInfo(Index, pType?.getPointer(this), pValue?.getPointer(this)) }
    fun IsEqual2(pFont: CPointer<*>?, pB: CPointer<*>?): Int = checkHresult(abiITextFont2_104(ptr, pFont, pB))
    fun IsEqual2(pFont: CValuesRef<*>?, pB: CValuesRef<*>?): Int = memScoped { IsEqual2(pFont?.getPointer(this), pB?.getPointer(this)) }
    fun SetEffects(Value: Int, Mask: Int): Int = checkHresult(abiITextFont2_105(ptr, Value, Mask))
    fun SetEffects2(Value: Int, Mask: Int): Int = checkHresult(abiITextFont2_106(ptr, Value, Mask))
    fun SetProperty(Type: Int, Value: Int): Int = checkHresult(abiITextFont2_107(ptr, Type, Value))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5e3u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)
    }
}

interface ITextFont2Impl : ITextFontImpl {
    fun GetCount(pCount: COpaquePointer?): Int
    fun GetAutoLigatures(pValue: COpaquePointer?): Int
    fun SetAutoLigatures(Value: Int): Int
    fun GetAutospaceAlpha(pValue: COpaquePointer?): Int
    fun SetAutospaceAlpha(Value: Int): Int
    fun GetAutospaceNumeric(pValue: COpaquePointer?): Int
    fun SetAutospaceNumeric(Value: Int): Int
    fun GetAutospaceParens(pValue: COpaquePointer?): Int
    fun SetAutospaceParens(Value: Int): Int
    fun GetCharRep(pValue: COpaquePointer?): Int
    fun SetCharRep(Value: Int): Int
    fun GetCompressionMode(pValue: COpaquePointer?): Int
    fun SetCompressionMode(Value: Int): Int
    fun GetCookie(pValue: COpaquePointer?): Int
    fun SetCookie(Value: Int): Int
    fun GetDoubleStrike(pValue: COpaquePointer?): Int
    fun SetDoubleStrike(Value: Int): Int
    fun GetDuplicate2(ppFont: COpaquePointer?): Int
    fun SetDuplicate2(pFont: COpaquePointer?): Int
    fun GetLinkType(pValue: COpaquePointer?): Int
    fun GetMathZone(pValue: COpaquePointer?): Int
    fun SetMathZone(Value: Int): Int
    fun GetModWidthPairs(pValue: COpaquePointer?): Int
    fun SetModWidthPairs(Value: Int): Int
    fun GetModWidthSpace(pValue: COpaquePointer?): Int
    fun SetModWidthSpace(Value: Int): Int
    fun GetOldNumbers(pValue: COpaquePointer?): Int
    fun SetOldNumbers(Value: Int): Int
    fun GetOverlapping(pValue: COpaquePointer?): Int
    fun SetOverlapping(Value: Int): Int
    fun GetPositionSubSuper(pValue: COpaquePointer?): Int
    fun SetPositionSubSuper(Value: Int): Int
    fun GetScaling(pValue: COpaquePointer?): Int
    fun SetScaling(Value: Int): Int
    fun GetSpaceExtension(pValue: COpaquePointer?): Int
    fun SetSpaceExtension(Value: Float): Int
    fun GetUnderlinePositionMode(pValue: COpaquePointer?): Int
    fun SetUnderlinePositionMode(Value: Int): Int
    fun GetEffects(pValue: COpaquePointer?, pMask: COpaquePointer?): Int
    fun GetEffects2(pValue: COpaquePointer?, pMask: COpaquePointer?): Int
    fun GetProperty(Type: Int, pValue: COpaquePointer?): Int
    fun GetPropertyInfo(Index: Int, pType: COpaquePointer?, pValue: COpaquePointer?): Int
    fun IsEqual2(pFont: COpaquePointer?, pB: COpaquePointer?): Int
    fun SetEffects(Value: Int, Mask: Int): Int
    fun SetEffects2(Value: Int, Mask: Int): Int
    fun SetProperty(Type: Int, Value: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5e3u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc241f5e3u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL), guidOf(0x8cc497c3u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetDuplicate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).SetDuplicate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).CanChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).IsEqual(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).Reset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetAllCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetAllCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetAnimation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetAnimation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetBackColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetBackColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetBold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetBold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetEmboss(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetEmboss(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetForeColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetForeColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetHidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetEngrave(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetEngrave(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetItalic(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetItalic(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetKerning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextFont2Impl).SetKerning(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetLanguageID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetLanguageID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetOutline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetOutline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextFont2Impl).SetPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetProtected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetProtected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetShadow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetShadow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextFont2Impl).SetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetSmallCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetSmallCaps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetSpacing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextFont2Impl).SetSpacing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetStrikeThrough(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetStrikeThrough(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetSubscript(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetSubscript(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetSuperscript(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetSuperscript(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetUnderline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetUnderline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetWeight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetWeight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetAutoLigatures(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetAutoLigatures(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetAutospaceAlpha(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetAutospaceAlpha(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetAutospaceNumeric(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetAutospaceNumeric(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetAutospaceParens(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetAutospaceParens(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetCharRep(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetCharRep(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetCompressionMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetCompressionMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetCookie(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetCookie(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetDoubleStrike(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetDoubleStrike(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetDuplicate2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).SetDuplicate2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetLinkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetMathZone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetMathZone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetModWidthPairs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetModWidthPairs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetModWidthSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetModWidthSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetOldNumbers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetOldNumbers(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetOverlapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetOverlapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetPositionSubSuper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetPositionSubSuper(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetScaling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetScaling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetSpaceExtension(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextFont2Impl).SetSpaceExtension(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetUnderlinePositionMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextFont2Impl).SetUnderlinePositionMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetEffects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetEffects2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).GetPropertyInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextFont2Impl).IsEqual2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextFont2Impl).SetEffects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextFont2Impl).SetEffects2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextFont2Impl).SetProperty(a0, a1) } },
            ))
        }
    }
}

private fun abiITextHost_3(self: COpaquePointer?): COpaquePointer? = method(self, 3).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiITextHost_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHost_5(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextHost_6(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextHost_7(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2, a3)

private fun abiITextHost_8(self: COpaquePointer?, a0: Int, a1: Int, a2: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiITextHost_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Unit = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1)

private fun abiITextHost_10(self: COpaquePointer?, a0: Int): Unit = method(self, 10).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiITextHost_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiITextHost_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextHost_13(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextHost_14(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiITextHost_15(self: COpaquePointer?, a0: UInt): Unit = method(self, 15).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0.toInt())

private fun abiITextHost_16(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt): Unit = method(self, 16).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Int) -> Unit>>()!!(address(self), a0, a1, address(a2), address(a3), address(a4), address(a5), a6.toInt())

private fun abiITextHost_17(self: COpaquePointer?, a0: Int): Unit = method(self, 17).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

private fun abiITextHost_18(self: COpaquePointer?): Unit = method(self, 18).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiITextHost_19(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Unit = method(self, 19).toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(self), address(a0), a1)

private fun abiITextHost_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHost_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHost_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHost_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextHost_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHost_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHost_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHost_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHost_28(self: COpaquePointer?, a0: Int): UInt = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0).toUInt()

private fun abiITextHost_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHost_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHost_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHost_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHost_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHost_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHost_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHost_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHost_37(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextHost_38(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextHost_39(self: COpaquePointer?): COpaquePointer? = method(self, 39).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiITextHost_40(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 40).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiITextHost_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITextHost(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun TxGetDC(): COpaquePointer? = abiITextHost_3(ptr)
    fun TxReleaseDC(hdc: CPointer<*>?): Int = abiITextHost_4(ptr, hdc)
    fun TxReleaseDC(hdc: CValuesRef<*>?): Int = memScoped { TxReleaseDC(hdc?.getPointer(this)) }
    fun TxShowScrollBar(fnBar: Int, fShow: Int): Int = abiITextHost_5(ptr, fnBar, fShow)
    fun TxEnableScrollBar(fuSBFlags: Int, fuArrowflags: Int): Int = abiITextHost_6(ptr, fuSBFlags, fuArrowflags)
    fun TxSetScrollRange(fnBar: Int, nMinPos: Int, nMaxPos: Int, fRedraw: Int): Int = abiITextHost_7(ptr, fnBar, nMinPos, nMaxPos, fRedraw)
    fun TxSetScrollPos(fnBar: Int, nPos: Int, fRedraw: Int): Int = abiITextHost_8(ptr, fnBar, nPos, fRedraw)
    fun TxInvalidateRect(prc: CPointer<*>?, fMode: Int): Unit = abiITextHost_9(ptr, prc, fMode)
    fun TxInvalidateRect(prc: CValuesRef<*>?, fMode: Int): Unit = memScoped { TxInvalidateRect(prc?.getPointer(this), fMode) }
    fun TxViewChange(fUpdate: Int): Unit = abiITextHost_10(ptr, fUpdate)
    fun TxCreateCaret(hbmp: CPointer<*>?, xWidth: Int, yHeight: Int): Int = abiITextHost_11(ptr, hbmp, xWidth, yHeight)
    fun TxCreateCaret(hbmp: CValuesRef<*>?, xWidth: Int, yHeight: Int): Int = memScoped { TxCreateCaret(hbmp?.getPointer(this), xWidth, yHeight) }
    fun TxShowCaret(fShow: Int): Int = abiITextHost_12(ptr, fShow)
    fun TxSetCaretPos(x: Int, y: Int): Int = abiITextHost_13(ptr, x, y)
    fun TxSetTimer(idTimer: UInt, uTimeout: UInt): Int = abiITextHost_14(ptr, idTimer, uTimeout)
    fun TxKillTimer(idTimer: UInt): Unit = abiITextHost_15(ptr, idTimer)
    fun TxScrollWindowEx(dx: Int, dy: Int, lprcScroll: CPointer<*>?, lprcClip: CPointer<*>?, hrgnUpdate: CPointer<*>?, lprcUpdate: CPointer<*>?, fuScroll: UInt): Unit = abiITextHost_16(ptr, dx, dy, lprcScroll, lprcClip, hrgnUpdate, lprcUpdate, fuScroll)
    fun TxScrollWindowEx(dx: Int, dy: Int, lprcScroll: CValuesRef<*>?, lprcClip: CValuesRef<*>?, hrgnUpdate: CValuesRef<*>?, lprcUpdate: CValuesRef<*>?, fuScroll: UInt): Unit = memScoped { TxScrollWindowEx(dx, dy, lprcScroll?.getPointer(this), lprcClip?.getPointer(this), hrgnUpdate?.getPointer(this), lprcUpdate?.getPointer(this), fuScroll) }
    fun TxSetCapture(fCapture: Int): Unit = abiITextHost_17(ptr, fCapture)
    fun TxSetFocus(): Unit = abiITextHost_18(ptr)
    fun TxSetCursor(hcur: CPointer<*>?, fText: Int): Unit = abiITextHost_19(ptr, hcur, fText)
    fun TxSetCursor(hcur: CValuesRef<*>?, fText: Int): Unit = memScoped { TxSetCursor(hcur?.getPointer(this), fText) }
    fun TxScreenToClient(lppt: CPointer<*>?): Int = abiITextHost_20(ptr, lppt)
    fun TxScreenToClient(lppt: CValuesRef<*>?): Int = memScoped { TxScreenToClient(lppt?.getPointer(this)) }
    fun TxClientToScreen(lppt: CPointer<*>?): Int = abiITextHost_21(ptr, lppt)
    fun TxClientToScreen(lppt: CValuesRef<*>?): Int = memScoped { TxClientToScreen(lppt?.getPointer(this)) }
    fun TxActivate(plOldState: CPointer<*>?): Int = checkHresult(abiITextHost_22(ptr, plOldState))
    fun TxActivate(plOldState: CValuesRef<*>?): Int = memScoped { TxActivate(plOldState?.getPointer(this)) }
    fun TxDeactivate(lNewState: Int): Int = checkHresult(abiITextHost_23(ptr, lNewState))
    fun TxGetClientRect(prc: CPointer<*>?): Int = checkHresult(abiITextHost_24(ptr, prc))
    fun TxGetClientRect(prc: CValuesRef<*>?): Int = memScoped { TxGetClientRect(prc?.getPointer(this)) }
    fun TxGetViewInset(prc: CPointer<*>?): Int = checkHresult(abiITextHost_25(ptr, prc))
    fun TxGetViewInset(prc: CValuesRef<*>?): Int = memScoped { TxGetViewInset(prc?.getPointer(this)) }
    fun TxGetCharFormat(ppCF: CPointer<*>?): Int = checkHresult(abiITextHost_26(ptr, ppCF))
    fun TxGetCharFormat(ppCF: CValuesRef<*>?): Int = memScoped { TxGetCharFormat(ppCF?.getPointer(this)) }
    fun TxGetParaFormat(ppPF: CPointer<*>?): Int = checkHresult(abiITextHost_27(ptr, ppPF))
    fun TxGetParaFormat(ppPF: CValuesRef<*>?): Int = memScoped { TxGetParaFormat(ppPF?.getPointer(this)) }
    fun TxGetSysColor(nIndex: Int): UInt = abiITextHost_28(ptr, nIndex)
    fun TxGetBackStyle(pstyle: CPointer<*>?): Int = checkHresult(abiITextHost_29(ptr, pstyle))
    fun TxGetBackStyle(pstyle: CValuesRef<*>?): Int = memScoped { TxGetBackStyle(pstyle?.getPointer(this)) }
    fun TxGetMaxLength(plength: CPointer<*>?): Int = checkHresult(abiITextHost_30(ptr, plength))
    fun TxGetMaxLength(plength: CValuesRef<*>?): Int = memScoped { TxGetMaxLength(plength?.getPointer(this)) }
    fun TxGetScrollBars(pdwScrollBar: CPointer<*>?): Int = checkHresult(abiITextHost_31(ptr, pdwScrollBar))
    fun TxGetScrollBars(pdwScrollBar: CValuesRef<*>?): Int = memScoped { TxGetScrollBars(pdwScrollBar?.getPointer(this)) }
    fun TxGetPasswordChar(pch: CPointer<*>?): Int = checkHresult(abiITextHost_32(ptr, pch))
    fun TxGetPasswordChar(pch: CValuesRef<*>?): Int = memScoped { TxGetPasswordChar(pch?.getPointer(this)) }
    fun TxGetAcceleratorPos(pcp: CPointer<*>?): Int = checkHresult(abiITextHost_33(ptr, pcp))
    fun TxGetAcceleratorPos(pcp: CValuesRef<*>?): Int = memScoped { TxGetAcceleratorPos(pcp?.getPointer(this)) }
    fun TxGetExtent(lpExtent: CPointer<*>?): Int = checkHresult(abiITextHost_34(ptr, lpExtent))
    fun TxGetExtent(lpExtent: CValuesRef<*>?): Int = memScoped { TxGetExtent(lpExtent?.getPointer(this)) }
    fun OnTxCharFormatChange(pCF: CPointer<*>?): Int = checkHresult(abiITextHost_35(ptr, pCF))
    fun OnTxCharFormatChange(pCF: CValuesRef<*>?): Int = memScoped { OnTxCharFormatChange(pCF?.getPointer(this)) }
    fun OnTxParaFormatChange(pPF: CPointer<*>?): Int = checkHresult(abiITextHost_36(ptr, pPF))
    fun OnTxParaFormatChange(pPF: CValuesRef<*>?): Int = memScoped { OnTxParaFormatChange(pPF?.getPointer(this)) }
    fun TxGetPropertyBits(dwMask: UInt, pdwBits: CPointer<*>?): Int = checkHresult(abiITextHost_37(ptr, dwMask, pdwBits))
    fun TxGetPropertyBits(dwMask: UInt, pdwBits: CValuesRef<*>?): Int = memScoped { TxGetPropertyBits(dwMask, pdwBits?.getPointer(this)) }
    fun TxNotify(iNotify: UInt, pv: CPointer<*>?): Int = checkHresult(abiITextHost_38(ptr, iNotify, pv))
    fun TxNotify(iNotify: UInt, pv: CValuesRef<*>?): Int = memScoped { TxNotify(iNotify, pv?.getPointer(this)) }
    fun TxImmGetContext(): COpaquePointer? = abiITextHost_39(ptr)
    fun TxImmReleaseContext(himc: CPointer<*>?): Unit = abiITextHost_40(ptr, himc)
    fun TxImmReleaseContext(himc: CValuesRef<*>?): Unit = memScoped { TxImmReleaseContext(himc?.getPointer(this)) }
    fun TxGetSelectionBarWidth(lSelBarWidth: CPointer<*>?): Int = checkHresult(abiITextHost_41(ptr, lSelBarWidth))
    fun TxGetSelectionBarWidth(lSelBarWidth: CValuesRef<*>?): Int = memScoped { TxGetSelectionBarWidth(lSelBarWidth?.getPointer(this)) }
}

private fun abiITextHost2_42(self: COpaquePointer?): Int = method(self, 42).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextHost2_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHost2_44(self: COpaquePointer?): Int = method(self, 44).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextHost2_45(self: COpaquePointer?): COpaquePointer? = method(self, 45).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiITextHost2_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextHost2_47(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): COpaquePointer? = method(self, 47).toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(self), address(a0), a1).toCPointer<COpaque>()

private fun abiITextHost2_48(self: COpaquePointer?): Unit = method(self, 48).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiITextHost2_49(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiITextHost2_50(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextHost2_51(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiITextHost2_52(self: COpaquePointer?): Int = method(self, 52).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextHost2_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITextHost2(ptr: COpaquePointer) : ITextHost(ptr) {
    fun TxIsDoubleClickPending(): Int = abiITextHost2_42(ptr)
    fun TxGetWindow(phwnd: CPointer<*>?): Int = checkHresult(abiITextHost2_43(ptr, phwnd))
    fun TxGetWindow(phwnd: CValuesRef<*>?): Int = memScoped { TxGetWindow(phwnd?.getPointer(this)) }
    fun TxSetForegroundWindow(): Int = checkHresult(abiITextHost2_44(ptr))
    fun TxGetPalette(): COpaquePointer? = abiITextHost2_45(ptr)
    fun TxGetEastAsianFlags(pFlags: CPointer<*>?): Int = checkHresult(abiITextHost2_46(ptr, pFlags))
    fun TxGetEastAsianFlags(pFlags: CValuesRef<*>?): Int = memScoped { TxGetEastAsianFlags(pFlags?.getPointer(this)) }
    fun TxSetCursor2(hcur: CPointer<*>?, bText: Int): COpaquePointer? = abiITextHost2_47(ptr, hcur, bText)
    fun TxSetCursor2(hcur: CValuesRef<*>?, bText: Int): COpaquePointer? = memScoped { TxSetCursor2(hcur?.getPointer(this), bText) }
    fun TxFreeTextServicesNotification(): Unit = abiITextHost2_48(ptr)
    fun TxGetEditStyle(dwItem: UInt, pdwData: CPointer<*>?): Int = checkHresult(abiITextHost2_49(ptr, dwItem, pdwData))
    fun TxGetEditStyle(dwItem: UInt, pdwData: CValuesRef<*>?): Int = memScoped { TxGetEditStyle(dwItem, pdwData?.getPointer(this)) }
    fun TxGetWindowStyles(pdwStyle: CPointer<*>?, pdwExStyle: CPointer<*>?): Int = checkHresult(abiITextHost2_50(ptr, pdwStyle, pdwExStyle))
    fun TxGetWindowStyles(pdwStyle: CValuesRef<*>?, pdwExStyle: CValuesRef<*>?): Int = memScoped { TxGetWindowStyles(pdwStyle?.getPointer(this), pdwExStyle?.getPointer(this)) }
    fun TxShowDropCaret(fShow: Int, hdc: CPointer<*>?, prc: CPointer<*>?): Int = checkHresult(abiITextHost2_51(ptr, fShow, hdc, prc))
    fun TxShowDropCaret(fShow: Int, hdc: CValuesRef<*>?, prc: CValuesRef<*>?): Int = memScoped { TxShowDropCaret(fShow, hdc?.getPointer(this), prc?.getPointer(this)) }
    fun TxDestroyCaret(): Int = checkHresult(abiITextHost2_52(ptr))
    fun TxGetHorzExtent(plHorzExtent: CPointer<*>?): Int = checkHresult(abiITextHost2_53(ptr, plHorzExtent))
    fun TxGetHorzExtent(plHorzExtent: CValuesRef<*>?): Int = memScoped { TxGetHorzExtent(plHorzExtent?.getPointer(this)) }
}

private fun abiITextPara_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextPara_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextPara_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextPara_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextPara_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextPara_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextPara_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextPara_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_27(self: COpaquePointer?, a0: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextPara_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_29(self: COpaquePointer?, a0: Int): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextPara_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_31(self: COpaquePointer?, a0: Int): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextPara_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_33(self: COpaquePointer?, a0: Float): Int = method(self, 33).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextPara_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextPara_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_37(self: COpaquePointer?, a0: Int): Int = method(self, 37).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextPara_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_39(self: COpaquePointer?, a0: Int): Int = method(self, 39).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextPara_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_41(self: COpaquePointer?, a0: Float): Int = method(self, 41).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextPara_42(self: COpaquePointer?, a0: Float, a1: Float, a2: Float): Int = method(self, 42).toCPointer<CFunction<(Long, Float, Float, Float) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiITextPara_43(self: COpaquePointer?, a0: Int, a1: Float): Int = method(self, 43).toCPointer<CFunction<(Long, Int, Float) -> Int>>()!!(address(self), a0, a1)

private fun abiITextPara_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_45(self: COpaquePointer?, a0: Float): Int = method(self, 45).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextPara_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_47(self: COpaquePointer?, a0: Float): Int = method(self, 47).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextPara_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_49(self: COpaquePointer?, a0: Int): Int = method(self, 49).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextPara_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara_51(self: COpaquePointer?, a0: Float, a1: Int, a2: Int): Int = method(self, 51).toCPointer<CFunction<(Long, Float, Int, Int) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiITextPara_52(self: COpaquePointer?): Int = method(self, 52).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextPara_53(self: COpaquePointer?, a0: Float): Int = method(self, 53).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiITextPara_54(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

open class ITextPara(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetDuplicate(ppPara: CPointer<*>?): Int = checkHresult(abiITextPara_7(ptr, ppPara))
    fun GetDuplicate(ppPara: CValuesRef<*>?): Int = memScoped { GetDuplicate(ppPara?.getPointer(this)) }
    fun SetDuplicate(pPara: CPointer<*>?): Int = checkHresult(abiITextPara_8(ptr, pPara))
    fun SetDuplicate(pPara: CValuesRef<*>?): Int = memScoped { SetDuplicate(pPara?.getPointer(this)) }
    fun CanChange(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_9(ptr, pValue))
    fun CanChange(pValue: CValuesRef<*>?): Int = memScoped { CanChange(pValue?.getPointer(this)) }
    fun IsEqual(pPara: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiITextPara_10(ptr, pPara, pValue))
    fun IsEqual(pPara: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { IsEqual(pPara?.getPointer(this), pValue?.getPointer(this)) }
    fun Reset(Value: Int): Int = checkHresult(abiITextPara_11(ptr, Value))
    fun GetStyle(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_12(ptr, pValue))
    fun GetStyle(pValue: CValuesRef<*>?): Int = memScoped { GetStyle(pValue?.getPointer(this)) }
    fun SetStyle(Value: Int): Int = checkHresult(abiITextPara_13(ptr, Value))
    fun GetAlignment(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_14(ptr, pValue))
    fun GetAlignment(pValue: CValuesRef<*>?): Int = memScoped { GetAlignment(pValue?.getPointer(this)) }
    fun SetAlignment(Value: Int): Int = checkHresult(abiITextPara_15(ptr, Value))
    fun GetHyphenation(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_16(ptr, pValue))
    fun GetHyphenation(pValue: CValuesRef<*>?): Int = memScoped { GetHyphenation(pValue?.getPointer(this)) }
    fun SetHyphenation(Value: Int): Int = checkHresult(abiITextPara_17(ptr, Value))
    fun GetFirstLineIndent(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_18(ptr, pValue))
    fun GetFirstLineIndent(pValue: CValuesRef<*>?): Int = memScoped { GetFirstLineIndent(pValue?.getPointer(this)) }
    fun GetKeepTogether(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_19(ptr, pValue))
    fun GetKeepTogether(pValue: CValuesRef<*>?): Int = memScoped { GetKeepTogether(pValue?.getPointer(this)) }
    fun SetKeepTogether(Value: Int): Int = checkHresult(abiITextPara_20(ptr, Value))
    fun GetKeepWithNext(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_21(ptr, pValue))
    fun GetKeepWithNext(pValue: CValuesRef<*>?): Int = memScoped { GetKeepWithNext(pValue?.getPointer(this)) }
    fun SetKeepWithNext(Value: Int): Int = checkHresult(abiITextPara_22(ptr, Value))
    fun GetLeftIndent(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_23(ptr, pValue))
    fun GetLeftIndent(pValue: CValuesRef<*>?): Int = memScoped { GetLeftIndent(pValue?.getPointer(this)) }
    fun GetLineSpacing(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_24(ptr, pValue))
    fun GetLineSpacing(pValue: CValuesRef<*>?): Int = memScoped { GetLineSpacing(pValue?.getPointer(this)) }
    fun GetLineSpacingRule(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_25(ptr, pValue))
    fun GetLineSpacingRule(pValue: CValuesRef<*>?): Int = memScoped { GetLineSpacingRule(pValue?.getPointer(this)) }
    fun GetListAlignment(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_26(ptr, pValue))
    fun GetListAlignment(pValue: CValuesRef<*>?): Int = memScoped { GetListAlignment(pValue?.getPointer(this)) }
    fun SetListAlignment(Value: Int): Int = checkHresult(abiITextPara_27(ptr, Value))
    fun GetListLevelIndex(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_28(ptr, pValue))
    fun GetListLevelIndex(pValue: CValuesRef<*>?): Int = memScoped { GetListLevelIndex(pValue?.getPointer(this)) }
    fun SetListLevelIndex(Value: Int): Int = checkHresult(abiITextPara_29(ptr, Value))
    fun GetListStart(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_30(ptr, pValue))
    fun GetListStart(pValue: CValuesRef<*>?): Int = memScoped { GetListStart(pValue?.getPointer(this)) }
    fun SetListStart(Value: Int): Int = checkHresult(abiITextPara_31(ptr, Value))
    fun GetListTab(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_32(ptr, pValue))
    fun GetListTab(pValue: CValuesRef<*>?): Int = memScoped { GetListTab(pValue?.getPointer(this)) }
    fun SetListTab(Value: Float): Int = checkHresult(abiITextPara_33(ptr, Value))
    fun GetListType(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_34(ptr, pValue))
    fun GetListType(pValue: CValuesRef<*>?): Int = memScoped { GetListType(pValue?.getPointer(this)) }
    fun SetListType(Value: Int): Int = checkHresult(abiITextPara_35(ptr, Value))
    fun GetNoLineNumber(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_36(ptr, pValue))
    fun GetNoLineNumber(pValue: CValuesRef<*>?): Int = memScoped { GetNoLineNumber(pValue?.getPointer(this)) }
    fun SetNoLineNumber(Value: Int): Int = checkHresult(abiITextPara_37(ptr, Value))
    fun GetPageBreakBefore(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_38(ptr, pValue))
    fun GetPageBreakBefore(pValue: CValuesRef<*>?): Int = memScoped { GetPageBreakBefore(pValue?.getPointer(this)) }
    fun SetPageBreakBefore(Value: Int): Int = checkHresult(abiITextPara_39(ptr, Value))
    fun GetRightIndent(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_40(ptr, pValue))
    fun GetRightIndent(pValue: CValuesRef<*>?): Int = memScoped { GetRightIndent(pValue?.getPointer(this)) }
    fun SetRightIndent(Value: Float): Int = checkHresult(abiITextPara_41(ptr, Value))
    fun SetIndents(First: Float, Left: Float, Right: Float): Int = checkHresult(abiITextPara_42(ptr, First, Left, Right))
    fun SetLineSpacing(Rule: Int, Spacing: Float): Int = checkHresult(abiITextPara_43(ptr, Rule, Spacing))
    fun GetSpaceAfter(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_44(ptr, pValue))
    fun GetSpaceAfter(pValue: CValuesRef<*>?): Int = memScoped { GetSpaceAfter(pValue?.getPointer(this)) }
    fun SetSpaceAfter(Value: Float): Int = checkHresult(abiITextPara_45(ptr, Value))
    fun GetSpaceBefore(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_46(ptr, pValue))
    fun GetSpaceBefore(pValue: CValuesRef<*>?): Int = memScoped { GetSpaceBefore(pValue?.getPointer(this)) }
    fun SetSpaceBefore(Value: Float): Int = checkHresult(abiITextPara_47(ptr, Value))
    fun GetWidowControl(pValue: CPointer<*>?): Int = checkHresult(abiITextPara_48(ptr, pValue))
    fun GetWidowControl(pValue: CValuesRef<*>?): Int = memScoped { GetWidowControl(pValue?.getPointer(this)) }
    fun SetWidowControl(Value: Int): Int = checkHresult(abiITextPara_49(ptr, Value))
    fun GetTabCount(pCount: CPointer<*>?): Int = checkHresult(abiITextPara_50(ptr, pCount))
    fun GetTabCount(pCount: CValuesRef<*>?): Int = memScoped { GetTabCount(pCount?.getPointer(this)) }
    fun AddTab(tbPos: Float, tbAlign: Int, tbLeader: Int): Int = checkHresult(abiITextPara_51(ptr, tbPos, tbAlign, tbLeader))
    fun ClearAllTabs(): Int = checkHresult(abiITextPara_52(ptr))
    fun DeleteTab(tbPos: Float): Int = checkHresult(abiITextPara_53(ptr, tbPos))
    fun GetTab(iTab: Int, ptbPos: CPointer<*>?, ptbAlign: CPointer<*>?, ptbLeader: CPointer<*>?): Int = checkHresult(abiITextPara_54(ptr, iTab, ptbPos, ptbAlign, ptbLeader))
    fun GetTab(iTab: Int, ptbPos: CValuesRef<*>?, ptbAlign: CValuesRef<*>?, ptbLeader: CValuesRef<*>?): Int = memScoped { GetTab(iTab, ptbPos?.getPointer(this), ptbAlign?.getPointer(this), ptbLeader?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cc497c4u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL)
    }
}

interface ITextParaImpl : windows.win32.system.com.IDispatchImpl {
    fun GetDuplicate(ppPara: COpaquePointer?): Int
    fun SetDuplicate(pPara: COpaquePointer?): Int
    fun CanChange(pValue: COpaquePointer?): Int
    fun IsEqual(pPara: COpaquePointer?, pValue: COpaquePointer?): Int
    fun Reset(Value: Int): Int
    fun GetStyle(pValue: COpaquePointer?): Int
    fun SetStyle(Value: Int): Int
    fun GetAlignment(pValue: COpaquePointer?): Int
    fun SetAlignment(Value: Int): Int
    fun GetHyphenation(pValue: COpaquePointer?): Int
    fun SetHyphenation(Value: Int): Int
    fun GetFirstLineIndent(pValue: COpaquePointer?): Int
    fun GetKeepTogether(pValue: COpaquePointer?): Int
    fun SetKeepTogether(Value: Int): Int
    fun GetKeepWithNext(pValue: COpaquePointer?): Int
    fun SetKeepWithNext(Value: Int): Int
    fun GetLeftIndent(pValue: COpaquePointer?): Int
    fun GetLineSpacing(pValue: COpaquePointer?): Int
    fun GetLineSpacingRule(pValue: COpaquePointer?): Int
    fun GetListAlignment(pValue: COpaquePointer?): Int
    fun SetListAlignment(Value: Int): Int
    fun GetListLevelIndex(pValue: COpaquePointer?): Int
    fun SetListLevelIndex(Value: Int): Int
    fun GetListStart(pValue: COpaquePointer?): Int
    fun SetListStart(Value: Int): Int
    fun GetListTab(pValue: COpaquePointer?): Int
    fun SetListTab(Value: Float): Int
    fun GetListType(pValue: COpaquePointer?): Int
    fun SetListType(Value: Int): Int
    fun GetNoLineNumber(pValue: COpaquePointer?): Int
    fun SetNoLineNumber(Value: Int): Int
    fun GetPageBreakBefore(pValue: COpaquePointer?): Int
    fun SetPageBreakBefore(Value: Int): Int
    fun GetRightIndent(pValue: COpaquePointer?): Int
    fun SetRightIndent(Value: Float): Int
    fun SetIndents(First: Float, Left: Float, Right: Float): Int
    fun SetLineSpacing(Rule: Int, Spacing: Float): Int
    fun GetSpaceAfter(pValue: COpaquePointer?): Int
    fun SetSpaceAfter(Value: Float): Int
    fun GetSpaceBefore(pValue: COpaquePointer?): Int
    fun SetSpaceBefore(Value: Float): Int
    fun GetWidowControl(pValue: COpaquePointer?): Int
    fun SetWidowControl(Value: Int): Int
    fun GetTabCount(pCount: COpaquePointer?): Int
    fun AddTab(tbPos: Float, tbAlign: Int, tbLeader: Int): Int
    fun ClearAllTabs(): Int
    fun DeleteTab(tbPos: Float): Int
    fun GetTab(iTab: Int, ptbPos: COpaquePointer?, ptbAlign: COpaquePointer?, ptbLeader: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cc497c4u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8cc497c4u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetDuplicate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).SetDuplicate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).CanChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).IsEqual(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextParaImpl).Reset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextParaImpl).SetStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextParaImpl).SetAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetHyphenation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextParaImpl).SetHyphenation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetFirstLineIndent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetKeepTogether(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextParaImpl).SetKeepTogether(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetKeepWithNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextParaImpl).SetKeepWithNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetLeftIndent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetLineSpacing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetLineSpacingRule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetListAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextParaImpl).SetListAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetListLevelIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextParaImpl).SetListLevelIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetListStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextParaImpl).SetListStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetListTab(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextParaImpl).SetListTab(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetListType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextParaImpl).SetListType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetNoLineNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextParaImpl).SetNoLineNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetPageBreakBefore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextParaImpl).SetPageBreakBefore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetRightIndent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextParaImpl).SetRightIndent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float -> implemented(self) { (it as ITextParaImpl).SetIndents(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Float -> implemented(self) { (it as ITextParaImpl).SetLineSpacing(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetSpaceAfter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextParaImpl).SetSpaceAfter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetSpaceBefore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextParaImpl).SetSpaceBefore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetWidowControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextParaImpl).SetWidowControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetTabCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Int, a2: Int -> implemented(self) { (it as ITextParaImpl).AddTab(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).ClearAllTabs() } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextParaImpl).DeleteTab(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITextParaImpl).GetTab(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiITextPara2_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara2_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara2_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara2_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara2_59(self: COpaquePointer?, a0: Int): Int = method(self, 59).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextPara2_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara2_61(self: COpaquePointer?, a0: Int): Int = method(self, 61).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextPara2_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara2_63(self: COpaquePointer?, a0: Int): Int = method(self, 63).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextPara2_64(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextPara2_65(self: COpaquePointer?, a0: Int): Int = method(self, 65).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextPara2_66(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextPara2_67(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextPara2_68(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextPara2_69(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 69).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextPara2_70(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 70).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class ITextPara2(ptr: COpaquePointer) : ITextPara(ptr) {
    fun GetBorders(ppBorders: CPointer<*>?): Int = checkHresult(abiITextPara2_55(ptr, ppBorders))
    fun GetBorders(ppBorders: CValuesRef<*>?): Int = memScoped { GetBorders(ppBorders?.getPointer(this)) }
    fun GetDuplicate2(ppPara: CPointer<*>?): Int = checkHresult(abiITextPara2_56(ptr, ppPara))
    fun GetDuplicate2(ppPara: CValuesRef<*>?): Int = memScoped { GetDuplicate2(ppPara?.getPointer(this)) }
    fun SetDuplicate2(pPara: CPointer<*>?): Int = checkHresult(abiITextPara2_57(ptr, pPara))
    fun SetDuplicate2(pPara: CValuesRef<*>?): Int = memScoped { SetDuplicate2(pPara?.getPointer(this)) }
    fun GetFontAlignment(pValue: CPointer<*>?): Int = checkHresult(abiITextPara2_58(ptr, pValue))
    fun GetFontAlignment(pValue: CValuesRef<*>?): Int = memScoped { GetFontAlignment(pValue?.getPointer(this)) }
    fun SetFontAlignment(Value: Int): Int = checkHresult(abiITextPara2_59(ptr, Value))
    fun GetHangingPunctuation(pValue: CPointer<*>?): Int = checkHresult(abiITextPara2_60(ptr, pValue))
    fun GetHangingPunctuation(pValue: CValuesRef<*>?): Int = memScoped { GetHangingPunctuation(pValue?.getPointer(this)) }
    fun SetHangingPunctuation(Value: Int): Int = checkHresult(abiITextPara2_61(ptr, Value))
    fun GetSnapToGrid(pValue: CPointer<*>?): Int = checkHresult(abiITextPara2_62(ptr, pValue))
    fun GetSnapToGrid(pValue: CValuesRef<*>?): Int = memScoped { GetSnapToGrid(pValue?.getPointer(this)) }
    fun SetSnapToGrid(Value: Int): Int = checkHresult(abiITextPara2_63(ptr, Value))
    fun GetTrimPunctuationAtStart(pValue: CPointer<*>?): Int = checkHresult(abiITextPara2_64(ptr, pValue))
    fun GetTrimPunctuationAtStart(pValue: CValuesRef<*>?): Int = memScoped { GetTrimPunctuationAtStart(pValue?.getPointer(this)) }
    fun SetTrimPunctuationAtStart(Value: Int): Int = checkHresult(abiITextPara2_65(ptr, Value))
    fun GetEffects(pValue: CPointer<*>?, pMask: CPointer<*>?): Int = checkHresult(abiITextPara2_66(ptr, pValue, pMask))
    fun GetEffects(pValue: CValuesRef<*>?, pMask: CValuesRef<*>?): Int = memScoped { GetEffects(pValue?.getPointer(this), pMask?.getPointer(this)) }
    fun GetProperty(Type: Int, pValue: CPointer<*>?): Int = checkHresult(abiITextPara2_67(ptr, Type, pValue))
    fun GetProperty(Type: Int, pValue: CValuesRef<*>?): Int = memScoped { GetProperty(Type, pValue?.getPointer(this)) }
    fun IsEqual2(pPara: CPointer<*>?, pB: CPointer<*>?): Int = checkHresult(abiITextPara2_68(ptr, pPara, pB))
    fun IsEqual2(pPara: CValuesRef<*>?, pB: CValuesRef<*>?): Int = memScoped { IsEqual2(pPara?.getPointer(this), pB?.getPointer(this)) }
    fun SetEffects(Value: Int, Mask: Int): Int = checkHresult(abiITextPara2_69(ptr, Value, Mask))
    fun SetProperty(Type: Int, Value: Int): Int = checkHresult(abiITextPara2_70(ptr, Type, Value))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5e4u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)
    }
}

interface ITextPara2Impl : ITextParaImpl {
    fun GetBorders(ppBorders: COpaquePointer?): Int
    fun GetDuplicate2(ppPara: COpaquePointer?): Int
    fun SetDuplicate2(pPara: COpaquePointer?): Int
    fun GetFontAlignment(pValue: COpaquePointer?): Int
    fun SetFontAlignment(Value: Int): Int
    fun GetHangingPunctuation(pValue: COpaquePointer?): Int
    fun SetHangingPunctuation(Value: Int): Int
    fun GetSnapToGrid(pValue: COpaquePointer?): Int
    fun SetSnapToGrid(Value: Int): Int
    fun GetTrimPunctuationAtStart(pValue: COpaquePointer?): Int
    fun SetTrimPunctuationAtStart(Value: Int): Int
    fun GetEffects(pValue: COpaquePointer?, pMask: COpaquePointer?): Int
    fun GetProperty(Type: Int, pValue: COpaquePointer?): Int
    fun IsEqual2(pPara: COpaquePointer?, pB: COpaquePointer?): Int
    fun SetEffects(Value: Int, Mask: Int): Int
    fun SetProperty(Type: Int, Value: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5e4u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc241f5e4u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL), guidOf(0x8cc497c4u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetDuplicate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).SetDuplicate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).CanChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).IsEqual(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextPara2Impl).Reset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextPara2Impl).SetStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextPara2Impl).SetAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetHyphenation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextPara2Impl).SetHyphenation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetFirstLineIndent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetKeepTogether(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextPara2Impl).SetKeepTogether(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetKeepWithNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextPara2Impl).SetKeepWithNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetLeftIndent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetLineSpacing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetLineSpacingRule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetListAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextPara2Impl).SetListAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetListLevelIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextPara2Impl).SetListLevelIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetListStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextPara2Impl).SetListStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetListTab(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextPara2Impl).SetListTab(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetListType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextPara2Impl).SetListType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetNoLineNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextPara2Impl).SetNoLineNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetPageBreakBefore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextPara2Impl).SetPageBreakBefore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetRightIndent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextPara2Impl).SetRightIndent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float -> implemented(self) { (it as ITextPara2Impl).SetIndents(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Float -> implemented(self) { (it as ITextPara2Impl).SetLineSpacing(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetSpaceAfter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextPara2Impl).SetSpaceAfter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetSpaceBefore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextPara2Impl).SetSpaceBefore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetWidowControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextPara2Impl).SetWidowControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetTabCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Int, a2: Int -> implemented(self) { (it as ITextPara2Impl).AddTab(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).ClearAllTabs() } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as ITextPara2Impl).DeleteTab(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetTab(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetBorders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetDuplicate2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).SetDuplicate2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetFontAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextPara2Impl).SetFontAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetHangingPunctuation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextPara2Impl).SetHangingPunctuation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetSnapToGrid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextPara2Impl).SetSnapToGrid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetTrimPunctuationAtStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextPara2Impl).SetTrimPunctuationAtStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetEffects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextPara2Impl).IsEqual2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextPara2Impl).SetEffects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextPara2Impl).SetProperty(a0, a1) } },
            ))
        }
    }
}

private fun abiITextRange_7_68559(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_8_68560(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_9_68561(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_10_68562(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRange_11_68563(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_12_68564(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_13_68565(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_14_68566(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_15_68567(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRange_16_68568(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_17_68569(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRange_18_68570(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_19_68571(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_20_68572(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_21_68573(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_22_68574(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_23_68575(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_24_68576(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRange_25_68577(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextRange_26_68578(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextRange_27_68579(self: COpaquePointer?, a0: Int, a1: Int, a2: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiITextRange_28_68580(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextRange_29_68581(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextRange_30_68582(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextRange_31_68583(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextRange_32_68584(self: COpaquePointer?): Int = method(self, 32).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextRange_33_68585(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextRange_34_68586(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextRange_35(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextRange_36_68588(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextRange_37_68589(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextRange_38(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiITextRange_39(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiITextRange_40(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiITextRange_41_68593(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiITextRange_42_68594(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiITextRange_43_68595(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiITextRange_44_68596(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiITextRange_45_68597(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiITextRange_46_68598(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiITextRange_47_68599(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextRange_48_68600(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_49_68601(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_50_68602(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITextRange_51_68603(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiITextRange_52_68604(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange_53_68605(self: COpaquePointer?, a0: Int): Int = method(self, 53).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRange_54_68606(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiITextRange_55_68607(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int): Int = method(self, 55).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2, a3)

private fun abiITextRange_56_68608(self: COpaquePointer?, a0: Int): Int = method(self, 56).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRange_57_68609(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITextRange(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetText(pbstr: CPointer<*>?): Int = checkHresult(abiITextRange_7_68559(ptr, pbstr))
    fun GetText(pbstr: CValuesRef<*>?): Int = memScoped { GetText(pbstr?.getPointer(this)) }
    fun SetText(bstr: CPointer<*>?): Int = checkHresult(abiITextRange_8_68560(ptr, bstr))
    fun SetText(bstr: CValuesRef<*>?): Int = memScoped { SetText(bstr?.getPointer(this)) }
    fun GetChar(pChar: CPointer<*>?): Int = checkHresult(abiITextRange_9_68561(ptr, pChar))
    fun GetChar(pChar: CValuesRef<*>?): Int = memScoped { GetChar(pChar?.getPointer(this)) }
    fun SetChar(Char: Int): Int = checkHresult(abiITextRange_10_68562(ptr, Char))
    fun GetDuplicate(ppRange: CPointer<*>?): Int = checkHresult(abiITextRange_11_68563(ptr, ppRange))
    fun GetDuplicate(ppRange: CValuesRef<*>?): Int = memScoped { GetDuplicate(ppRange?.getPointer(this)) }
    fun GetFormattedText(ppRange: CPointer<*>?): Int = checkHresult(abiITextRange_12_68564(ptr, ppRange))
    fun GetFormattedText(ppRange: CValuesRef<*>?): Int = memScoped { GetFormattedText(ppRange?.getPointer(this)) }
    fun SetFormattedText(pRange: CPointer<*>?): Int = checkHresult(abiITextRange_13_68565(ptr, pRange))
    fun SetFormattedText(pRange: CValuesRef<*>?): Int = memScoped { SetFormattedText(pRange?.getPointer(this)) }
    fun GetStart(pcpFirst: CPointer<*>?): Int = checkHresult(abiITextRange_14_68566(ptr, pcpFirst))
    fun GetStart(pcpFirst: CValuesRef<*>?): Int = memScoped { GetStart(pcpFirst?.getPointer(this)) }
    fun SetStart(cpFirst: Int): Int = checkHresult(abiITextRange_15_68567(ptr, cpFirst))
    fun GetEnd(pcpLim: CPointer<*>?): Int = checkHresult(abiITextRange_16_68568(ptr, pcpLim))
    fun GetEnd(pcpLim: CValuesRef<*>?): Int = memScoped { GetEnd(pcpLim?.getPointer(this)) }
    fun SetEnd(cpLim: Int): Int = checkHresult(abiITextRange_17_68569(ptr, cpLim))
    fun GetFont(ppFont: CPointer<*>?): Int = checkHresult(abiITextRange_18_68570(ptr, ppFont))
    fun GetFont(ppFont: CValuesRef<*>?): Int = memScoped { GetFont(ppFont?.getPointer(this)) }
    fun SetFont(pFont: CPointer<*>?): Int = checkHresult(abiITextRange_19_68571(ptr, pFont))
    fun SetFont(pFont: CValuesRef<*>?): Int = memScoped { SetFont(pFont?.getPointer(this)) }
    fun GetPara(ppPara: CPointer<*>?): Int = checkHresult(abiITextRange_20_68572(ptr, ppPara))
    fun GetPara(ppPara: CValuesRef<*>?): Int = memScoped { GetPara(ppPara?.getPointer(this)) }
    fun SetPara(pPara: CPointer<*>?): Int = checkHresult(abiITextRange_21_68573(ptr, pPara))
    fun SetPara(pPara: CValuesRef<*>?): Int = memScoped { SetPara(pPara?.getPointer(this)) }
    fun GetStoryLength(pCount: CPointer<*>?): Int = checkHresult(abiITextRange_22_68574(ptr, pCount))
    fun GetStoryLength(pCount: CValuesRef<*>?): Int = memScoped { GetStoryLength(pCount?.getPointer(this)) }
    fun GetStoryType(pValue: CPointer<*>?): Int = checkHresult(abiITextRange_23_68575(ptr, pValue))
    fun GetStoryType(pValue: CValuesRef<*>?): Int = memScoped { GetStoryType(pValue?.getPointer(this)) }
    fun Collapse(bStart: Int): Int = checkHresult(abiITextRange_24_68576(ptr, bStart))
    fun Expand(Unit: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextRange_25_68577(ptr, Unit, pDelta))
    fun Expand(Unit: Int, pDelta: CValuesRef<*>?): Int = memScoped { Expand(Unit, pDelta?.getPointer(this)) }
    fun GetIndex(Unit: Int, pIndex: CPointer<*>?): Int = checkHresult(abiITextRange_26_68578(ptr, Unit, pIndex))
    fun GetIndex(Unit: Int, pIndex: CValuesRef<*>?): Int = memScoped { GetIndex(Unit, pIndex?.getPointer(this)) }
    fun SetIndex(Unit: Int, Index: Int, Extend: Int): Int = checkHresult(abiITextRange_27_68579(ptr, Unit, Index, Extend))
    fun SetRange(cpAnchor: Int, cpActive: Int): Int = checkHresult(abiITextRange_28_68580(ptr, cpAnchor, cpActive))
    fun InRange(pRange: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiITextRange_29_68581(ptr, pRange, pValue))
    fun InRange(pRange: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { InRange(pRange?.getPointer(this), pValue?.getPointer(this)) }
    fun InStory(pRange: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiITextRange_30_68582(ptr, pRange, pValue))
    fun InStory(pRange: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { InStory(pRange?.getPointer(this), pValue?.getPointer(this)) }
    fun IsEqual(pRange: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiITextRange_31_68583(ptr, pRange, pValue))
    fun IsEqual(pRange: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { IsEqual(pRange?.getPointer(this), pValue?.getPointer(this)) }
    fun Select(): Int = checkHresult(abiITextRange_32_68584(ptr))
    fun StartOf(Unit: Int, Extend: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextRange_33_68585(ptr, Unit, Extend, pDelta))
    fun StartOf(Unit: Int, Extend: Int, pDelta: CValuesRef<*>?): Int = memScoped { StartOf(Unit, Extend, pDelta?.getPointer(this)) }
    fun EndOf(Unit: Int, Extend: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextRange_34_68586(ptr, Unit, Extend, pDelta))
    fun EndOf(Unit: Int, Extend: Int, pDelta: CValuesRef<*>?): Int = memScoped { EndOf(Unit, Extend, pDelta?.getPointer(this)) }
    fun Move(Unit: Int, Count: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextRange_35(ptr, Unit, Count, pDelta))
    fun Move(Unit: Int, Count: Int, pDelta: CValuesRef<*>?): Int = memScoped { Move(Unit, Count, pDelta?.getPointer(this)) }
    fun MoveStart(Unit: Int, Count: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextRange_36_68588(ptr, Unit, Count, pDelta))
    fun MoveStart(Unit: Int, Count: Int, pDelta: CValuesRef<*>?): Int = memScoped { MoveStart(Unit, Count, pDelta?.getPointer(this)) }
    fun MoveEnd(Unit: Int, Count: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextRange_37_68589(ptr, Unit, Count, pDelta))
    fun MoveEnd(Unit: Int, Count: Int, pDelta: CValuesRef<*>?): Int = memScoped { MoveEnd(Unit, Count, pDelta?.getPointer(this)) }
    fun MoveWhile(Cset: CPointer<*>?, Count: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextRange_38(ptr, Cset, Count, pDelta))
    fun MoveWhile(Cset: CValuesRef<*>?, Count: Int, pDelta: CValuesRef<*>?): Int = memScoped { MoveWhile(Cset?.getPointer(this), Count, pDelta?.getPointer(this)) }
    fun MoveStartWhile(Cset: CPointer<*>?, Count: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextRange_39(ptr, Cset, Count, pDelta))
    fun MoveStartWhile(Cset: CValuesRef<*>?, Count: Int, pDelta: CValuesRef<*>?): Int = memScoped { MoveStartWhile(Cset?.getPointer(this), Count, pDelta?.getPointer(this)) }
    fun MoveEndWhile(Cset: CPointer<*>?, Count: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextRange_40(ptr, Cset, Count, pDelta))
    fun MoveEndWhile(Cset: CValuesRef<*>?, Count: Int, pDelta: CValuesRef<*>?): Int = memScoped { MoveEndWhile(Cset?.getPointer(this), Count, pDelta?.getPointer(this)) }
    fun MoveUntil(Cset: CPointer<*>?, Count: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextRange_41_68593(ptr, Cset, Count, pDelta))
    fun MoveUntil(Cset: CValuesRef<*>?, Count: Int, pDelta: CValuesRef<*>?): Int = memScoped { MoveUntil(Cset?.getPointer(this), Count, pDelta?.getPointer(this)) }
    fun MoveStartUntil(Cset: CPointer<*>?, Count: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextRange_42_68594(ptr, Cset, Count, pDelta))
    fun MoveStartUntil(Cset: CValuesRef<*>?, Count: Int, pDelta: CValuesRef<*>?): Int = memScoped { MoveStartUntil(Cset?.getPointer(this), Count, pDelta?.getPointer(this)) }
    fun MoveEndUntil(Cset: CPointer<*>?, Count: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextRange_43_68595(ptr, Cset, Count, pDelta))
    fun MoveEndUntil(Cset: CValuesRef<*>?, Count: Int, pDelta: CValuesRef<*>?): Int = memScoped { MoveEndUntil(Cset?.getPointer(this), Count, pDelta?.getPointer(this)) }
    fun FindText(bstr: CPointer<*>?, Count: Int, Flags: Int, pLength: CPointer<*>?): Int = checkHresult(abiITextRange_44_68596(ptr, bstr, Count, Flags, pLength))
    fun FindText(bstr: CValuesRef<*>?, Count: Int, Flags: Int, pLength: CValuesRef<*>?): Int = memScoped { FindText(bstr?.getPointer(this), Count, Flags, pLength?.getPointer(this)) }
    fun FindTextStart(bstr: CPointer<*>?, Count: Int, Flags: Int, pLength: CPointer<*>?): Int = checkHresult(abiITextRange_45_68597(ptr, bstr, Count, Flags, pLength))
    fun FindTextStart(bstr: CValuesRef<*>?, Count: Int, Flags: Int, pLength: CValuesRef<*>?): Int = memScoped { FindTextStart(bstr?.getPointer(this), Count, Flags, pLength?.getPointer(this)) }
    fun FindTextEnd(bstr: CPointer<*>?, Count: Int, Flags: Int, pLength: CPointer<*>?): Int = checkHresult(abiITextRange_46_68598(ptr, bstr, Count, Flags, pLength))
    fun FindTextEnd(bstr: CValuesRef<*>?, Count: Int, Flags: Int, pLength: CValuesRef<*>?): Int = memScoped { FindTextEnd(bstr?.getPointer(this), Count, Flags, pLength?.getPointer(this)) }
    fun Delete(Unit: Int, Count: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextRange_47_68599(ptr, Unit, Count, pDelta))
    fun Delete(Unit: Int, Count: Int, pDelta: CValuesRef<*>?): Int = memScoped { Delete(Unit, Count, pDelta?.getPointer(this)) }
    fun Cut(pVar: CPointer<*>?): Int = checkHresult(abiITextRange_48_68600(ptr, pVar))
    fun Cut(pVar: CValuesRef<*>?): Int = memScoped { Cut(pVar?.getPointer(this)) }
    fun Copy(pVar: CPointer<*>?): Int = checkHresult(abiITextRange_49_68601(ptr, pVar))
    fun Copy(pVar: CValuesRef<*>?): Int = memScoped { Copy(pVar?.getPointer(this)) }
    fun Paste(pVar: CPointer<*>?, Format: Int): Int = checkHresult(abiITextRange_50_68602(ptr, pVar, Format))
    fun Paste(pVar: CValuesRef<*>?, Format: Int): Int = memScoped { Paste(pVar?.getPointer(this), Format) }
    fun CanPaste(pVar: CPointer<*>?, Format: Int, pValue: CPointer<*>?): Int = checkHresult(abiITextRange_51_68603(ptr, pVar, Format, pValue))
    fun CanPaste(pVar: CValuesRef<*>?, Format: Int, pValue: CValuesRef<*>?): Int = memScoped { CanPaste(pVar?.getPointer(this), Format, pValue?.getPointer(this)) }
    fun CanEdit(pValue: CPointer<*>?): Int = checkHresult(abiITextRange_52_68604(ptr, pValue))
    fun CanEdit(pValue: CValuesRef<*>?): Int = memScoped { CanEdit(pValue?.getPointer(this)) }
    fun ChangeCase(Type: Int): Int = checkHresult(abiITextRange_53_68605(ptr, Type))
    fun GetPoint(Type: Int, px: CPointer<*>?, py: CPointer<*>?): Int = checkHresult(abiITextRange_54_68606(ptr, Type, px, py))
    fun GetPoint(Type: Int, px: CValuesRef<*>?, py: CValuesRef<*>?): Int = memScoped { GetPoint(Type, px?.getPointer(this), py?.getPointer(this)) }
    fun SetPoint(x: Int, y: Int, Type: Int, Extend: Int): Int = checkHresult(abiITextRange_55_68607(ptr, x, y, Type, Extend))
    fun ScrollIntoView(Value: Int): Int = checkHresult(abiITextRange_56_68608(ptr, Value))
    fun GetEmbeddedObject(ppObject: CPointer<*>?): Int = checkHresult(abiITextRange_57_68609(ptr, ppObject))
    fun GetEmbeddedObject(ppObject: CValuesRef<*>?): Int = memScoped { GetEmbeddedObject(ppObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cc497c2u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL)
    }
}

interface ITextRangeImpl : windows.win32.system.com.IDispatchImpl {
    fun GetText(pbstr: COpaquePointer?): Int
    fun SetText(bstr: COpaquePointer?): Int
    fun GetChar(pChar: COpaquePointer?): Int
    fun SetChar(Char: Int): Int
    fun GetDuplicate(ppRange: COpaquePointer?): Int
    fun GetFormattedText(ppRange: COpaquePointer?): Int
    fun SetFormattedText(pRange: COpaquePointer?): Int
    fun GetStart(pcpFirst: COpaquePointer?): Int
    fun SetStart(cpFirst: Int): Int
    fun GetEnd(pcpLim: COpaquePointer?): Int
    fun SetEnd(cpLim: Int): Int
    fun GetFont(ppFont: COpaquePointer?): Int
    fun SetFont(pFont: COpaquePointer?): Int
    fun GetPara(ppPara: COpaquePointer?): Int
    fun SetPara(pPara: COpaquePointer?): Int
    fun GetStoryLength(pCount: COpaquePointer?): Int
    fun GetStoryType(pValue: COpaquePointer?): Int
    fun Collapse(bStart: Int): Int
    fun Expand(Unit: Int, pDelta: COpaquePointer?): Int
    fun GetIndex(Unit: Int, pIndex: COpaquePointer?): Int
    fun SetIndex(Unit: Int, Index: Int, Extend: Int): Int
    fun SetRange(cpAnchor: Int, cpActive: Int): Int
    fun InRange(pRange: COpaquePointer?, pValue: COpaquePointer?): Int
    fun InStory(pRange: COpaquePointer?, pValue: COpaquePointer?): Int
    fun IsEqual(pRange: COpaquePointer?, pValue: COpaquePointer?): Int
    fun Select(): Int
    fun StartOf(Unit: Int, Extend: Int, pDelta: COpaquePointer?): Int
    fun EndOf(Unit: Int, Extend: Int, pDelta: COpaquePointer?): Int
    fun Move(Unit: Int, Count: Int, pDelta: COpaquePointer?): Int
    fun MoveStart(Unit: Int, Count: Int, pDelta: COpaquePointer?): Int
    fun MoveEnd(Unit: Int, Count: Int, pDelta: COpaquePointer?): Int
    fun MoveWhile(Cset: COpaquePointer?, Count: Int, pDelta: COpaquePointer?): Int
    fun MoveStartWhile(Cset: COpaquePointer?, Count: Int, pDelta: COpaquePointer?): Int
    fun MoveEndWhile(Cset: COpaquePointer?, Count: Int, pDelta: COpaquePointer?): Int
    fun MoveUntil(Cset: COpaquePointer?, Count: Int, pDelta: COpaquePointer?): Int
    fun MoveStartUntil(Cset: COpaquePointer?, Count: Int, pDelta: COpaquePointer?): Int
    fun MoveEndUntil(Cset: COpaquePointer?, Count: Int, pDelta: COpaquePointer?): Int
    fun FindText(bstr: COpaquePointer?, Count: Int, Flags: Int, pLength: COpaquePointer?): Int
    fun FindTextStart(bstr: COpaquePointer?, Count: Int, Flags: Int, pLength: COpaquePointer?): Int
    fun FindTextEnd(bstr: COpaquePointer?, Count: Int, Flags: Int, pLength: COpaquePointer?): Int
    fun Delete(Unit: Int, Count: Int, pDelta: COpaquePointer?): Int
    fun Cut(pVar: COpaquePointer?): Int
    fun Copy(pVar: COpaquePointer?): Int
    fun Paste(pVar: COpaquePointer?, Format: Int): Int
    fun CanPaste(pVar: COpaquePointer?, Format: Int, pValue: COpaquePointer?): Int
    fun CanEdit(pValue: COpaquePointer?): Int
    fun ChangeCase(Type: Int): Int
    fun GetPoint(Type: Int, px: COpaquePointer?, py: COpaquePointer?): Int
    fun SetPoint(x: Int, y: Int, Type: Int, Extend: Int): Int
    fun ScrollIntoView(Value: Int): Int
    fun GetEmbeddedObject(ppObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cc497c2u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8cc497c2u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).GetText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).SetText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).GetChar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRangeImpl).SetChar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).GetDuplicate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).GetFormattedText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).SetFormattedText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).GetStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRangeImpl).SetStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).GetEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRangeImpl).SetEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).GetFont(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).SetFont(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).GetPara(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).SetPara(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).GetStoryLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).GetStoryType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRangeImpl).Collapse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).Expand(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).GetIndex(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int -> implemented(self) { (it as ITextRangeImpl).SetIndex(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextRangeImpl).SetRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).InRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).InStory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).IsEqual(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).Select() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).StartOf(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).EndOf(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).Move(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).MoveStart(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).MoveEnd(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).MoveWhile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).MoveStartWhile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).MoveEndWhile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).MoveUntil(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).MoveStartUntil(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).MoveEndUntil(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).FindText(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).FindTextStart(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).FindTextEnd(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).Delete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).Cut(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).Copy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ITextRangeImpl).Paste(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).CanPaste(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).CanEdit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRangeImpl).ChangeCase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).GetPoint(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as ITextRangeImpl).SetPoint(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRangeImpl).ScrollIntoView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeImpl).GetEmbeddedObject(a0) } },
            ))
        }
    }
}

private fun abiITextRange2_68(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange2_69(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange2_70(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 70).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange2_71(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange2_72(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 72).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange2_73(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 73).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange2_74(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 74).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange2_75(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 75).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange2_76(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange2_77(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange2_78(self: COpaquePointer?, a0: Int): Int = method(self, 78).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRange2_79(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 79).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange2_80(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 80).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange2_81(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 81).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange2_82(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 82).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange2_83(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 83).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange2_84(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 84).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange2_85(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 85).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRange2_86(self: COpaquePointer?, a0: Int, a1: Int, a2: Int): Int = method(self, 86).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiITextRange2_87(self: COpaquePointer?, a0: Int): Int = method(self, 87).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRange2_88(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 88).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextRange2_89(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 89).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiITextRange2_90(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 90).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITextRange2_91(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 91).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextRange2_92(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 92).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8))

private fun abiITextRange2_93(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 93).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextRange2_94(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 94).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiITextRange2_95(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 95).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiITextRange2_96(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 96).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextRange2_97(self: COpaquePointer?): Int = method(self, 97).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextRange2_98(self: COpaquePointer?, a0: Int, a1: Int, a2: Int): Int = method(self, 98).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiITextRange2_99(self: COpaquePointer?, a0: Int): Int = method(self, 99).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRange2_100(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 100).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextRange2_101(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 101).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextRange2_102(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 102).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextRange2_103(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 103).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextRange2_104(self: COpaquePointer?): Int = method(self, 104).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextRange2_105(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: Int): Int = method(self, 105).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5, a6, a7)

private fun abiITextRange2_106(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 106).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextRange2_107(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 107).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4), address(a5))

open class ITextRange2(ptr: COpaquePointer) : ITextSelection(ptr) {
    fun GetCch(pcch: CPointer<*>?): Int = checkHresult(abiITextRange2_68(ptr, pcch))
    fun GetCch(pcch: CValuesRef<*>?): Int = memScoped { GetCch(pcch?.getPointer(this)) }
    fun GetCells(ppCells: CPointer<*>?): Int = checkHresult(abiITextRange2_69(ptr, ppCells))
    fun GetCells(ppCells: CValuesRef<*>?): Int = memScoped { GetCells(ppCells?.getPointer(this)) }
    fun GetColumn(ppColumn: CPointer<*>?): Int = checkHresult(abiITextRange2_70(ptr, ppColumn))
    fun GetColumn(ppColumn: CValuesRef<*>?): Int = memScoped { GetColumn(ppColumn?.getPointer(this)) }
    fun GetCount(pCount: CPointer<*>?): Int = checkHresult(abiITextRange2_71(ptr, pCount))
    fun GetCount(pCount: CValuesRef<*>?): Int = memScoped { GetCount(pCount?.getPointer(this)) }
    fun GetDuplicate2(ppRange: CPointer<*>?): Int = checkHresult(abiITextRange2_72(ptr, ppRange))
    fun GetDuplicate2(ppRange: CValuesRef<*>?): Int = memScoped { GetDuplicate2(ppRange?.getPointer(this)) }
    fun GetFont2(ppFont: CPointer<*>?): Int = checkHresult(abiITextRange2_73(ptr, ppFont))
    fun GetFont2(ppFont: CValuesRef<*>?): Int = memScoped { GetFont2(ppFont?.getPointer(this)) }
    fun SetFont2(pFont: CPointer<*>?): Int = checkHresult(abiITextRange2_74(ptr, pFont))
    fun SetFont2(pFont: CValuesRef<*>?): Int = memScoped { SetFont2(pFont?.getPointer(this)) }
    fun GetFormattedText2(ppRange: CPointer<*>?): Int = checkHresult(abiITextRange2_75(ptr, ppRange))
    fun GetFormattedText2(ppRange: CValuesRef<*>?): Int = memScoped { GetFormattedText2(ppRange?.getPointer(this)) }
    fun SetFormattedText2(pRange: CPointer<*>?): Int = checkHresult(abiITextRange2_76(ptr, pRange))
    fun SetFormattedText2(pRange: CValuesRef<*>?): Int = memScoped { SetFormattedText2(pRange?.getPointer(this)) }
    fun GetGravity(pValue: CPointer<*>?): Int = checkHresult(abiITextRange2_77(ptr, pValue))
    fun GetGravity(pValue: CValuesRef<*>?): Int = memScoped { GetGravity(pValue?.getPointer(this)) }
    fun SetGravity(Value: Int): Int = checkHresult(abiITextRange2_78(ptr, Value))
    fun GetPara2(ppPara: CPointer<*>?): Int = checkHresult(abiITextRange2_79(ptr, ppPara))
    fun GetPara2(ppPara: CValuesRef<*>?): Int = memScoped { GetPara2(ppPara?.getPointer(this)) }
    fun SetPara2(pPara: CPointer<*>?): Int = checkHresult(abiITextRange2_80(ptr, pPara))
    fun SetPara2(pPara: CValuesRef<*>?): Int = memScoped { SetPara2(pPara?.getPointer(this)) }
    fun GetRow(ppRow: CPointer<*>?): Int = checkHresult(abiITextRange2_81(ptr, ppRow))
    fun GetRow(ppRow: CValuesRef<*>?): Int = memScoped { GetRow(ppRow?.getPointer(this)) }
    fun GetStartPara(pValue: CPointer<*>?): Int = checkHresult(abiITextRange2_82(ptr, pValue))
    fun GetStartPara(pValue: CValuesRef<*>?): Int = memScoped { GetStartPara(pValue?.getPointer(this)) }
    fun GetTable(ppTable: CPointer<*>?): Int = checkHresult(abiITextRange2_83(ptr, ppTable))
    fun GetTable(ppTable: CValuesRef<*>?): Int = memScoped { GetTable(ppTable?.getPointer(this)) }
    fun GetURL(pbstr: CPointer<*>?): Int = checkHresult(abiITextRange2_84(ptr, pbstr))
    fun GetURL(pbstr: CValuesRef<*>?): Int = memScoped { GetURL(pbstr?.getPointer(this)) }
    fun SetURL(bstr: CPointer<*>?): Int = checkHresult(abiITextRange2_85(ptr, bstr))
    fun SetURL(bstr: CValuesRef<*>?): Int = memScoped { SetURL(bstr?.getPointer(this)) }
    fun AddSubrange(cp1: Int, cp2: Int, Activate: Int): Int = checkHresult(abiITextRange2_86(ptr, cp1, cp2, Activate))
    fun BuildUpMath(Flags: Int): Int = checkHresult(abiITextRange2_87(ptr, Flags))
    fun DeleteSubrange(cpFirst: Int, cpLim: Int): Int = checkHresult(abiITextRange2_88(ptr, cpFirst, cpLim))
    fun Find(pRange: CPointer<*>?, Count: Int, Flags: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextRange2_89(ptr, pRange, Count, Flags, pDelta))
    fun Find(pRange: CValuesRef<*>?, Count: Int, Flags: Int, pDelta: CValuesRef<*>?): Int = memScoped { Find(pRange?.getPointer(this), Count, Flags, pDelta?.getPointer(this)) }
    fun GetChar2(pChar: CPointer<*>?, Offset: Int): Int = checkHresult(abiITextRange2_90(ptr, pChar, Offset))
    fun GetChar2(pChar: CValuesRef<*>?, Offset: Int): Int = memScoped { GetChar2(pChar?.getPointer(this), Offset) }
    fun GetDropCap(pcLine: CPointer<*>?, pPosition: CPointer<*>?): Int = checkHresult(abiITextRange2_91(ptr, pcLine, pPosition))
    fun GetDropCap(pcLine: CValuesRef<*>?, pPosition: CValuesRef<*>?): Int = memScoped { GetDropCap(pcLine?.getPointer(this), pPosition?.getPointer(this)) }
    fun GetInlineObject(pType: CPointer<*>?, pAlign: CPointer<*>?, pChar: CPointer<*>?, pChar1: CPointer<*>?, pChar2: CPointer<*>?, pCount: CPointer<*>?, pTeXStyle: CPointer<*>?, pcCol: CPointer<*>?, pLevel: CPointer<*>?): Int = checkHresult(abiITextRange2_92(ptr, pType, pAlign, pChar, pChar1, pChar2, pCount, pTeXStyle, pcCol, pLevel))
    fun GetInlineObject(pType: CValuesRef<*>?, pAlign: CValuesRef<*>?, pChar: CValuesRef<*>?, pChar1: CValuesRef<*>?, pChar2: CValuesRef<*>?, pCount: CValuesRef<*>?, pTeXStyle: CValuesRef<*>?, pcCol: CValuesRef<*>?, pLevel: CValuesRef<*>?): Int = memScoped { GetInlineObject(pType?.getPointer(this), pAlign?.getPointer(this), pChar?.getPointer(this), pChar1?.getPointer(this), pChar2?.getPointer(this), pCount?.getPointer(this), pTeXStyle?.getPointer(this), pcCol?.getPointer(this), pLevel?.getPointer(this)) }
    fun GetProperty(Type: Int, pValue: CPointer<*>?): Int = checkHresult(abiITextRange2_93(ptr, Type, pValue))
    fun GetProperty(Type: Int, pValue: CValuesRef<*>?): Int = memScoped { GetProperty(Type, pValue?.getPointer(this)) }
    fun GetRect(Type: Int, pLeft: CPointer<*>?, pTop: CPointer<*>?, pRight: CPointer<*>?, pBottom: CPointer<*>?, pHit: CPointer<*>?): Int = checkHresult(abiITextRange2_94(ptr, Type, pLeft, pTop, pRight, pBottom, pHit))
    fun GetRect(Type: Int, pLeft: CValuesRef<*>?, pTop: CValuesRef<*>?, pRight: CValuesRef<*>?, pBottom: CValuesRef<*>?, pHit: CValuesRef<*>?): Int = memScoped { GetRect(Type, pLeft?.getPointer(this), pTop?.getPointer(this), pRight?.getPointer(this), pBottom?.getPointer(this), pHit?.getPointer(this)) }
    fun GetSubrange(iSubrange: Int, pcpFirst: CPointer<*>?, pcpLim: CPointer<*>?): Int = checkHresult(abiITextRange2_95(ptr, iSubrange, pcpFirst, pcpLim))
    fun GetSubrange(iSubrange: Int, pcpFirst: CValuesRef<*>?, pcpLim: CValuesRef<*>?): Int = memScoped { GetSubrange(iSubrange, pcpFirst?.getPointer(this), pcpLim?.getPointer(this)) }
    fun GetText2(Flags: Int, pbstr: CPointer<*>?): Int = checkHresult(abiITextRange2_96(ptr, Flags, pbstr))
    fun GetText2(Flags: Int, pbstr: CValuesRef<*>?): Int = memScoped { GetText2(Flags, pbstr?.getPointer(this)) }
    fun HexToUnicode(): Int = checkHresult(abiITextRange2_97(ptr))
    fun InsertTable(cCol: Int, cRow: Int, AutoFit: Int): Int = checkHresult(abiITextRange2_98(ptr, cCol, cRow, AutoFit))
    fun Linearize(Flags: Int): Int = checkHresult(abiITextRange2_99(ptr, Flags))
    fun SetActiveSubrange(cpAnchor: Int, cpActive: Int): Int = checkHresult(abiITextRange2_100(ptr, cpAnchor, cpActive))
    fun SetDropCap(cLine: Int, Position: Int): Int = checkHresult(abiITextRange2_101(ptr, cLine, Position))
    fun SetProperty(Type: Int, Value: Int): Int = checkHresult(abiITextRange2_102(ptr, Type, Value))
    fun SetText2(Flags: Int, bstr: CPointer<*>?): Int = checkHresult(abiITextRange2_103(ptr, Flags, bstr))
    fun SetText2(Flags: Int, bstr: CValuesRef<*>?): Int = memScoped { SetText2(Flags, bstr?.getPointer(this)) }
    fun UnicodeToHex(): Int = checkHresult(abiITextRange2_104(ptr))
    fun SetInlineObject(Type: Int, Align: Int, Char: Int, Char1: Int, Char2: Int, Count: Int, TeXStyle: Int, cCol: Int): Int = checkHresult(abiITextRange2_105(ptr, Type, Align, Char, Char1, Char2, Count, TeXStyle, cCol))
    fun GetMathFunctionType(bstr: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiITextRange2_106(ptr, bstr, pValue))
    fun GetMathFunctionType(bstr: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetMathFunctionType(bstr?.getPointer(this), pValue?.getPointer(this)) }
    fun InsertImage(width: Int, height: Int, ascent: Int, Type: Int, bstrAltText: CPointer<*>?, pStream: CPointer<*>?): Int = checkHresult(abiITextRange2_107(ptr, width, height, ascent, Type, bstrAltText, pStream))
    fun InsertImage(width: Int, height: Int, ascent: Int, Type: Int, bstrAltText: CValuesRef<*>?, pStream: CValuesRef<*>?): Int = memScoped { InsertImage(width, height, ascent, Type, bstrAltText?.getPointer(this), pStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5e2u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)
    }
}

interface ITextRange2Impl : ITextSelectionImpl {
    fun GetCch(pcch: COpaquePointer?): Int
    fun GetCells(ppCells: COpaquePointer?): Int
    fun GetColumn(ppColumn: COpaquePointer?): Int
    fun GetCount(pCount: COpaquePointer?): Int
    fun GetDuplicate2(ppRange: COpaquePointer?): Int
    fun GetFont2(ppFont: COpaquePointer?): Int
    fun SetFont2(pFont: COpaquePointer?): Int
    fun GetFormattedText2(ppRange: COpaquePointer?): Int
    fun SetFormattedText2(pRange: COpaquePointer?): Int
    fun GetGravity(pValue: COpaquePointer?): Int
    fun SetGravity(Value: Int): Int
    fun GetPara2(ppPara: COpaquePointer?): Int
    fun SetPara2(pPara: COpaquePointer?): Int
    fun GetRow(ppRow: COpaquePointer?): Int
    fun GetStartPara(pValue: COpaquePointer?): Int
    fun GetTable(ppTable: COpaquePointer?): Int
    fun GetURL(pbstr: COpaquePointer?): Int
    fun SetURL(bstr: COpaquePointer?): Int
    fun AddSubrange(cp1: Int, cp2: Int, Activate: Int): Int
    fun BuildUpMath(Flags: Int): Int
    fun DeleteSubrange(cpFirst: Int, cpLim: Int): Int
    fun Find(pRange: COpaquePointer?, Count: Int, Flags: Int, pDelta: COpaquePointer?): Int
    fun GetChar2(pChar: COpaquePointer?, Offset: Int): Int
    fun GetDropCap(pcLine: COpaquePointer?, pPosition: COpaquePointer?): Int
    fun GetInlineObject(pType: COpaquePointer?, pAlign: COpaquePointer?, pChar: COpaquePointer?, pChar1: COpaquePointer?, pChar2: COpaquePointer?, pCount: COpaquePointer?, pTeXStyle: COpaquePointer?, pcCol: COpaquePointer?, pLevel: COpaquePointer?): Int
    fun GetProperty(Type: Int, pValue: COpaquePointer?): Int
    fun GetRect(Type: Int, pLeft: COpaquePointer?, pTop: COpaquePointer?, pRight: COpaquePointer?, pBottom: COpaquePointer?, pHit: COpaquePointer?): Int
    fun GetSubrange(iSubrange: Int, pcpFirst: COpaquePointer?, pcpLim: COpaquePointer?): Int
    fun GetText2(Flags: Int, pbstr: COpaquePointer?): Int
    fun HexToUnicode(): Int
    fun InsertTable(cCol: Int, cRow: Int, AutoFit: Int): Int
    fun Linearize(Flags: Int): Int
    fun SetActiveSubrange(cpAnchor: Int, cpActive: Int): Int
    fun SetDropCap(cLine: Int, Position: Int): Int
    fun SetProperty(Type: Int, Value: Int): Int
    fun SetText2(Flags: Int, bstr: COpaquePointer?): Int
    fun UnicodeToHex(): Int
    fun SetInlineObject(Type: Int, Align: Int, Char: Int, Char1: Int, Char2: Int, Count: Int, TeXStyle: Int, cCol: Int): Int
    fun GetMathFunctionType(bstr: COpaquePointer?, pValue: COpaquePointer?): Int
    fun InsertImage(width: Int, height: Int, ascent: Int, Type: Int, bstrAltText: COpaquePointer?, pStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5e2u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc241f5e2u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL), guidOf(0x8cc497c1u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL), guidOf(0x8cc497c2u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).SetText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetChar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRange2Impl).SetChar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetDuplicate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetFormattedText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).SetFormattedText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRange2Impl).SetStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRange2Impl).SetEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetFont(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).SetFont(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetPara(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).SetPara(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetStoryLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetStoryType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRange2Impl).Collapse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).Expand(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetIndex(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int -> implemented(self) { (it as ITextRange2Impl).SetIndex(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextRange2Impl).SetRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).InRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).InStory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).IsEqual(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).Select() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).StartOf(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).EndOf(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).Move(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).MoveStart(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).MoveEnd(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).MoveWhile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).MoveStartWhile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).MoveEndWhile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).MoveUntil(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).MoveStartUntil(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).MoveEndUntil(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).FindText(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).FindTextStart(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).FindTextEnd(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).Delete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).Cut(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).Copy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ITextRange2Impl).Paste(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).CanPaste(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).CanEdit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRange2Impl).ChangeCase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetPoint(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as ITextRange2Impl).SetPoint(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRange2Impl).ScrollIntoView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetEmbeddedObject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRange2Impl).SetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).MoveLeft(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).MoveRight(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).MoveUp(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).MoveDown(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).HomeKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).EndKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).TypeText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetCch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetCells(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetColumn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetDuplicate2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetFont2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).SetFont2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetFormattedText2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).SetFormattedText2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetGravity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRange2Impl).SetGravity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetPara2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).SetPara2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetRow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetStartPara(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetTable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).SetURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int -> implemented(self) { (it as ITextRange2Impl).AddSubrange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRange2Impl).BuildUpMath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextRange2Impl).DeleteSubrange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).Find(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ITextRange2Impl).GetChar2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetDropCap(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetInlineObject(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetRect(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetSubrange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetText2(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).HexToUnicode() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int -> implemented(self) { (it as ITextRange2Impl).InsertTable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRange2Impl).Linearize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextRange2Impl).SetActiveSubrange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextRange2Impl).SetDropCap(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextRange2Impl).SetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).SetText2(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).UnicodeToHex() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: Int -> implemented(self) { (it as ITextRange2Impl).SetInlineObject(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).GetMathFunctionType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ITextRange2Impl).InsertImage(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiITextRow_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_27(self: COpaquePointer?, a0: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_29(self: COpaquePointer?, a0: Int): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_31(self: COpaquePointer?, a0: Int): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_33(self: COpaquePointer?, a0: Int): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_35(self: COpaquePointer?, a0: Int): Int = method(self, 35).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_37(self: COpaquePointer?, a0: Int): Int = method(self, 37).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_39(self: COpaquePointer?, a0: Int): Int = method(self, 39).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_41(self: COpaquePointer?, a0: Int): Int = method(self, 41).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_42(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiITextRow_43(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiITextRow_44(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int): Int = method(self, 44).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2, a3)

private fun abiITextRow_45(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int): Int = method(self, 45).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2, a3)

private fun abiITextRow_46(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 46).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextRow_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRow_48(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextRow_49(self: COpaquePointer?, a0: Int): Int = method(self, 49).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_50(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextRow_51(self: COpaquePointer?, a0: Int): Int = method(self, 51).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRow_52(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 52).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class ITextRow(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetAlignment(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_7(ptr, pValue))
    fun GetAlignment(pValue: CValuesRef<*>?): Int = memScoped { GetAlignment(pValue?.getPointer(this)) }
    fun SetAlignment(Value: Int): Int = checkHresult(abiITextRow_8(ptr, Value))
    fun GetCellCount(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_9(ptr, pValue))
    fun GetCellCount(pValue: CValuesRef<*>?): Int = memScoped { GetCellCount(pValue?.getPointer(this)) }
    fun SetCellCount(Value: Int): Int = checkHresult(abiITextRow_10(ptr, Value))
    fun GetCellCountCache(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_11(ptr, pValue))
    fun GetCellCountCache(pValue: CValuesRef<*>?): Int = memScoped { GetCellCountCache(pValue?.getPointer(this)) }
    fun SetCellCountCache(Value: Int): Int = checkHresult(abiITextRow_12(ptr, Value))
    fun GetCellIndex(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_13(ptr, pValue))
    fun GetCellIndex(pValue: CValuesRef<*>?): Int = memScoped { GetCellIndex(pValue?.getPointer(this)) }
    fun SetCellIndex(Value: Int): Int = checkHresult(abiITextRow_14(ptr, Value))
    fun GetCellMargin(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_15(ptr, pValue))
    fun GetCellMargin(pValue: CValuesRef<*>?): Int = memScoped { GetCellMargin(pValue?.getPointer(this)) }
    fun SetCellMargin(Value: Int): Int = checkHresult(abiITextRow_16(ptr, Value))
    fun GetHeight(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_17(ptr, pValue))
    fun GetHeight(pValue: CValuesRef<*>?): Int = memScoped { GetHeight(pValue?.getPointer(this)) }
    fun SetHeight(Value: Int): Int = checkHresult(abiITextRow_18(ptr, Value))
    fun GetIndent(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_19(ptr, pValue))
    fun GetIndent(pValue: CValuesRef<*>?): Int = memScoped { GetIndent(pValue?.getPointer(this)) }
    fun SetIndent(Value: Int): Int = checkHresult(abiITextRow_20(ptr, Value))
    fun GetKeepTogether(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_21(ptr, pValue))
    fun GetKeepTogether(pValue: CValuesRef<*>?): Int = memScoped { GetKeepTogether(pValue?.getPointer(this)) }
    fun SetKeepTogether(Value: Int): Int = checkHresult(abiITextRow_22(ptr, Value))
    fun GetKeepWithNext(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_23(ptr, pValue))
    fun GetKeepWithNext(pValue: CValuesRef<*>?): Int = memScoped { GetKeepWithNext(pValue?.getPointer(this)) }
    fun SetKeepWithNext(Value: Int): Int = checkHresult(abiITextRow_24(ptr, Value))
    fun GetNestLevel(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_25(ptr, pValue))
    fun GetNestLevel(pValue: CValuesRef<*>?): Int = memScoped { GetNestLevel(pValue?.getPointer(this)) }
    fun GetRTL(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_26(ptr, pValue))
    fun GetRTL(pValue: CValuesRef<*>?): Int = memScoped { GetRTL(pValue?.getPointer(this)) }
    fun SetRTL(Value: Int): Int = checkHresult(abiITextRow_27(ptr, Value))
    fun GetCellAlignment(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_28(ptr, pValue))
    fun GetCellAlignment(pValue: CValuesRef<*>?): Int = memScoped { GetCellAlignment(pValue?.getPointer(this)) }
    fun SetCellAlignment(Value: Int): Int = checkHresult(abiITextRow_29(ptr, Value))
    fun GetCellColorBack(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_30(ptr, pValue))
    fun GetCellColorBack(pValue: CValuesRef<*>?): Int = memScoped { GetCellColorBack(pValue?.getPointer(this)) }
    fun SetCellColorBack(Value: Int): Int = checkHresult(abiITextRow_31(ptr, Value))
    fun GetCellColorFore(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_32(ptr, pValue))
    fun GetCellColorFore(pValue: CValuesRef<*>?): Int = memScoped { GetCellColorFore(pValue?.getPointer(this)) }
    fun SetCellColorFore(Value: Int): Int = checkHresult(abiITextRow_33(ptr, Value))
    fun GetCellMergeFlags(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_34(ptr, pValue))
    fun GetCellMergeFlags(pValue: CValuesRef<*>?): Int = memScoped { GetCellMergeFlags(pValue?.getPointer(this)) }
    fun SetCellMergeFlags(Value: Int): Int = checkHresult(abiITextRow_35(ptr, Value))
    fun GetCellShading(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_36(ptr, pValue))
    fun GetCellShading(pValue: CValuesRef<*>?): Int = memScoped { GetCellShading(pValue?.getPointer(this)) }
    fun SetCellShading(Value: Int): Int = checkHresult(abiITextRow_37(ptr, Value))
    fun GetCellVerticalText(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_38(ptr, pValue))
    fun GetCellVerticalText(pValue: CValuesRef<*>?): Int = memScoped { GetCellVerticalText(pValue?.getPointer(this)) }
    fun SetCellVerticalText(Value: Int): Int = checkHresult(abiITextRow_39(ptr, Value))
    fun GetCellWidth(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_40(ptr, pValue))
    fun GetCellWidth(pValue: CValuesRef<*>?): Int = memScoped { GetCellWidth(pValue?.getPointer(this)) }
    fun SetCellWidth(Value: Int): Int = checkHresult(abiITextRow_41(ptr, Value))
    fun GetCellBorderColors(pcrLeft: CPointer<*>?, pcrTop: CPointer<*>?, pcrRight: CPointer<*>?, pcrBottom: CPointer<*>?): Int = checkHresult(abiITextRow_42(ptr, pcrLeft, pcrTop, pcrRight, pcrBottom))
    fun GetCellBorderColors(pcrLeft: CValuesRef<*>?, pcrTop: CValuesRef<*>?, pcrRight: CValuesRef<*>?, pcrBottom: CValuesRef<*>?): Int = memScoped { GetCellBorderColors(pcrLeft?.getPointer(this), pcrTop?.getPointer(this), pcrRight?.getPointer(this), pcrBottom?.getPointer(this)) }
    fun GetCellBorderWidths(pduLeft: CPointer<*>?, pduTop: CPointer<*>?, pduRight: CPointer<*>?, pduBottom: CPointer<*>?): Int = checkHresult(abiITextRow_43(ptr, pduLeft, pduTop, pduRight, pduBottom))
    fun GetCellBorderWidths(pduLeft: CValuesRef<*>?, pduTop: CValuesRef<*>?, pduRight: CValuesRef<*>?, pduBottom: CValuesRef<*>?): Int = memScoped { GetCellBorderWidths(pduLeft?.getPointer(this), pduTop?.getPointer(this), pduRight?.getPointer(this), pduBottom?.getPointer(this)) }
    fun SetCellBorderColors(crLeft: Int, crTop: Int, crRight: Int, crBottom: Int): Int = checkHresult(abiITextRow_44(ptr, crLeft, crTop, crRight, crBottom))
    fun SetCellBorderWidths(duLeft: Int, duTop: Int, duRight: Int, duBottom: Int): Int = checkHresult(abiITextRow_45(ptr, duLeft, duTop, duRight, duBottom))
    fun Apply(cRow: Int, Flags: Int): Int = checkHresult(abiITextRow_46(ptr, cRow, Flags))
    fun CanChange(pValue: CPointer<*>?): Int = checkHresult(abiITextRow_47(ptr, pValue))
    fun CanChange(pValue: CValuesRef<*>?): Int = memScoped { CanChange(pValue?.getPointer(this)) }
    fun GetProperty(Type: Int, pValue: CPointer<*>?): Int = checkHresult(abiITextRow_48(ptr, Type, pValue))
    fun GetProperty(Type: Int, pValue: CValuesRef<*>?): Int = memScoped { GetProperty(Type, pValue?.getPointer(this)) }
    fun Insert(cRow: Int): Int = checkHresult(abiITextRow_49(ptr, cRow))
    fun IsEqual(pRow: CPointer<*>?, pB: CPointer<*>?): Int = checkHresult(abiITextRow_50(ptr, pRow, pB))
    fun IsEqual(pRow: CValuesRef<*>?, pB: CValuesRef<*>?): Int = memScoped { IsEqual(pRow?.getPointer(this), pB?.getPointer(this)) }
    fun Reset(Value: Int): Int = checkHresult(abiITextRow_51(ptr, Value))
    fun SetProperty(Type: Int, Value: Int): Int = checkHresult(abiITextRow_52(ptr, Type, Value))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5efu, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)
    }
}

interface ITextRowImpl : windows.win32.system.com.IDispatchImpl {
    fun GetAlignment(pValue: COpaquePointer?): Int
    fun SetAlignment(Value: Int): Int
    fun GetCellCount(pValue: COpaquePointer?): Int
    fun SetCellCount(Value: Int): Int
    fun GetCellCountCache(pValue: COpaquePointer?): Int
    fun SetCellCountCache(Value: Int): Int
    fun GetCellIndex(pValue: COpaquePointer?): Int
    fun SetCellIndex(Value: Int): Int
    fun GetCellMargin(pValue: COpaquePointer?): Int
    fun SetCellMargin(Value: Int): Int
    fun GetHeight(pValue: COpaquePointer?): Int
    fun SetHeight(Value: Int): Int
    fun GetIndent(pValue: COpaquePointer?): Int
    fun SetIndent(Value: Int): Int
    fun GetKeepTogether(pValue: COpaquePointer?): Int
    fun SetKeepTogether(Value: Int): Int
    fun GetKeepWithNext(pValue: COpaquePointer?): Int
    fun SetKeepWithNext(Value: Int): Int
    fun GetNestLevel(pValue: COpaquePointer?): Int
    fun GetRTL(pValue: COpaquePointer?): Int
    fun SetRTL(Value: Int): Int
    fun GetCellAlignment(pValue: COpaquePointer?): Int
    fun SetCellAlignment(Value: Int): Int
    fun GetCellColorBack(pValue: COpaquePointer?): Int
    fun SetCellColorBack(Value: Int): Int
    fun GetCellColorFore(pValue: COpaquePointer?): Int
    fun SetCellColorFore(Value: Int): Int
    fun GetCellMergeFlags(pValue: COpaquePointer?): Int
    fun SetCellMergeFlags(Value: Int): Int
    fun GetCellShading(pValue: COpaquePointer?): Int
    fun SetCellShading(Value: Int): Int
    fun GetCellVerticalText(pValue: COpaquePointer?): Int
    fun SetCellVerticalText(Value: Int): Int
    fun GetCellWidth(pValue: COpaquePointer?): Int
    fun SetCellWidth(Value: Int): Int
    fun GetCellBorderColors(pcrLeft: COpaquePointer?, pcrTop: COpaquePointer?, pcrRight: COpaquePointer?, pcrBottom: COpaquePointer?): Int
    fun GetCellBorderWidths(pduLeft: COpaquePointer?, pduTop: COpaquePointer?, pduRight: COpaquePointer?, pduBottom: COpaquePointer?): Int
    fun SetCellBorderColors(crLeft: Int, crTop: Int, crRight: Int, crBottom: Int): Int
    fun SetCellBorderWidths(duLeft: Int, duTop: Int, duRight: Int, duBottom: Int): Int
    fun Apply(cRow: Int, Flags: Int): Int
    fun CanChange(pValue: COpaquePointer?): Int
    fun GetProperty(Type: Int, pValue: COpaquePointer?): Int
    fun Insert(cRow: Int): Int
    fun IsEqual(pRow: COpaquePointer?, pB: COpaquePointer?): Int
    fun Reset(Value: Int): Int
    fun SetProperty(Type: Int, Value: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5efu, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc241f5efu, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).SetAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetCellCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).SetCellCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetCellCountCache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).SetCellCountCache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetCellIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).SetCellIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetCellMargin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).SetCellMargin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetHeight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).SetHeight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetIndent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).SetIndent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetKeepTogether(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).SetKeepTogether(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetKeepWithNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).SetKeepWithNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetNestLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetRTL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).SetRTL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetCellAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).SetCellAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetCellColorBack(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).SetCellColorBack(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetCellColorFore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).SetCellColorFore(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetCellMergeFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).SetCellMergeFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetCellShading(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).SetCellShading(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetCellVerticalText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).SetCellVerticalText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetCellWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).SetCellWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetCellBorderColors(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetCellBorderWidths(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as ITextRowImpl).SetCellBorderColors(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as ITextRowImpl).SetCellBorderWidths(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextRowImpl).Apply(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).CanChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).Insert(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextRowImpl).IsEqual(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRowImpl).Reset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextRowImpl).SetProperty(a0, a1) } },
            ))
        }
    }
}

private fun abiITextSelection_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextSelection_59(self: COpaquePointer?, a0: Int): Int = method(self, 59).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextSelection_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextSelection_61(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiITextSelection_62(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiITextSelection_63(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiITextSelection_64(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiITextSelection_65(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextSelection_66(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextSelection_67(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITextSelection(ptr: COpaquePointer) : ITextRange(ptr) {
    fun GetFlags(pFlags: CPointer<*>?): Int = checkHresult(abiITextSelection_58(ptr, pFlags))
    fun GetFlags(pFlags: CValuesRef<*>?): Int = memScoped { GetFlags(pFlags?.getPointer(this)) }
    fun SetFlags(Flags: Int): Int = checkHresult(abiITextSelection_59(ptr, Flags))
    fun GetType(pType: CPointer<*>?): Int = checkHresult(abiITextSelection_60(ptr, pType))
    fun GetType(pType: CValuesRef<*>?): Int = memScoped { GetType(pType?.getPointer(this)) }
    fun MoveLeft(Unit: Int, Count: Int, Extend: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextSelection_61(ptr, Unit, Count, Extend, pDelta))
    fun MoveLeft(Unit: Int, Count: Int, Extend: Int, pDelta: CValuesRef<*>?): Int = memScoped { MoveLeft(Unit, Count, Extend, pDelta?.getPointer(this)) }
    fun MoveRight(Unit: Int, Count: Int, Extend: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextSelection_62(ptr, Unit, Count, Extend, pDelta))
    fun MoveRight(Unit: Int, Count: Int, Extend: Int, pDelta: CValuesRef<*>?): Int = memScoped { MoveRight(Unit, Count, Extend, pDelta?.getPointer(this)) }
    fun MoveUp(Unit: Int, Count: Int, Extend: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextSelection_63(ptr, Unit, Count, Extend, pDelta))
    fun MoveUp(Unit: Int, Count: Int, Extend: Int, pDelta: CValuesRef<*>?): Int = memScoped { MoveUp(Unit, Count, Extend, pDelta?.getPointer(this)) }
    fun MoveDown(Unit: Int, Count: Int, Extend: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextSelection_64(ptr, Unit, Count, Extend, pDelta))
    fun MoveDown(Unit: Int, Count: Int, Extend: Int, pDelta: CValuesRef<*>?): Int = memScoped { MoveDown(Unit, Count, Extend, pDelta?.getPointer(this)) }
    fun HomeKey(Unit: Int, Extend: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextSelection_65(ptr, Unit, Extend, pDelta))
    fun HomeKey(Unit: Int, Extend: Int, pDelta: CValuesRef<*>?): Int = memScoped { HomeKey(Unit, Extend, pDelta?.getPointer(this)) }
    fun EndKey(Unit: Int, Extend: Int, pDelta: CPointer<*>?): Int = checkHresult(abiITextSelection_66(ptr, Unit, Extend, pDelta))
    fun EndKey(Unit: Int, Extend: Int, pDelta: CValuesRef<*>?): Int = memScoped { EndKey(Unit, Extend, pDelta?.getPointer(this)) }
    fun TypeText(bstr: CPointer<*>?): Int = checkHresult(abiITextSelection_67(ptr, bstr))
    fun TypeText(bstr: CValuesRef<*>?): Int = memScoped { TypeText(bstr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cc497c1u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL)
    }
}

interface ITextSelectionImpl : ITextRangeImpl {
    fun GetFlags(pFlags: COpaquePointer?): Int
    fun SetFlags(Flags: Int): Int
    fun GetType(pType: COpaquePointer?): Int
    fun MoveLeft(Unit: Int, Count: Int, Extend: Int, pDelta: COpaquePointer?): Int
    fun MoveRight(Unit: Int, Count: Int, Extend: Int, pDelta: COpaquePointer?): Int
    fun MoveUp(Unit: Int, Count: Int, Extend: Int, pDelta: COpaquePointer?): Int
    fun MoveDown(Unit: Int, Count: Int, Extend: Int, pDelta: COpaquePointer?): Int
    fun HomeKey(Unit: Int, Extend: Int, pDelta: COpaquePointer?): Int
    fun EndKey(Unit: Int, Extend: Int, pDelta: COpaquePointer?): Int
    fun TypeText(bstr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cc497c1u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8cc497c1u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL), guidOf(0x8cc497c2u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).GetText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).SetText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).GetChar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextSelectionImpl).SetChar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).GetDuplicate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).GetFormattedText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).SetFormattedText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).GetStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextSelectionImpl).SetStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).GetEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextSelectionImpl).SetEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).GetFont(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).SetFont(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).GetPara(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).SetPara(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).GetStoryLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).GetStoryType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextSelectionImpl).Collapse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).Expand(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).GetIndex(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int -> implemented(self) { (it as ITextSelectionImpl).SetIndex(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextSelectionImpl).SetRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).InRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).InStory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).IsEqual(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).Select() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).StartOf(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).EndOf(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).Move(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).MoveStart(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).MoveEnd(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).MoveWhile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).MoveStartWhile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).MoveEndWhile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).MoveUntil(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).MoveStartUntil(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).MoveEndUntil(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).FindText(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).FindTextStart(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).FindTextEnd(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).Delete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).Cut(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).Copy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ITextSelectionImpl).Paste(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).CanPaste(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).CanEdit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextSelectionImpl).ChangeCase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).GetPoint(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as ITextSelectionImpl).SetPoint(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextSelectionImpl).ScrollIntoView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).GetEmbeddedObject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).GetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextSelectionImpl).SetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).MoveLeft(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).MoveRight(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).MoveUp(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).MoveDown(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).HomeKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).EndKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelectionImpl).TypeText(a0) } },
            ))
        }
    }
}

open class ITextSelection2(ptr: COpaquePointer) : ITextRange2(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5e1u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)
    }
}

interface ITextSelection2Impl : ITextRange2Impl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5e1u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc241f5e1u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL), guidOf(0xc241f5e2u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL), guidOf(0x8cc497c1u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL), guidOf(0x8cc497c2u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).SetText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetChar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextSelection2Impl).SetChar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetDuplicate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetFormattedText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).SetFormattedText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextSelection2Impl).SetStart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextSelection2Impl).SetEnd(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetFont(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).SetFont(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetPara(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).SetPara(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetStoryLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetStoryType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextSelection2Impl).Collapse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).Expand(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetIndex(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int -> implemented(self) { (it as ITextSelection2Impl).SetIndex(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextSelection2Impl).SetRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).InRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).InStory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).IsEqual(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).Select() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).StartOf(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).EndOf(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).Move(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).MoveStart(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).MoveEnd(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).MoveWhile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).MoveStartWhile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).MoveEndWhile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).MoveUntil(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).MoveStartUntil(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).MoveEndUntil(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).FindText(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).FindTextStart(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).FindTextEnd(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).Delete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).Cut(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).Copy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ITextSelection2Impl).Paste(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).CanPaste(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).CanEdit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextSelection2Impl).ChangeCase(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetPoint(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as ITextSelection2Impl).SetPoint(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextSelection2Impl).ScrollIntoView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetEmbeddedObject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextSelection2Impl).SetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).MoveLeft(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).MoveRight(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).MoveUp(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).MoveDown(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).HomeKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).EndKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).TypeText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetCch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetCells(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetColumn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetDuplicate2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetFont2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).SetFont2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetFormattedText2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).SetFormattedText2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetGravity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextSelection2Impl).SetGravity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetPara2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).SetPara2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetRow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetStartPara(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetTable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).SetURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int -> implemented(self) { (it as ITextSelection2Impl).AddSubrange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextSelection2Impl).BuildUpMath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextSelection2Impl).DeleteSubrange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).Find(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ITextSelection2Impl).GetChar2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetDropCap(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetInlineObject(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetRect(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetSubrange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetText2(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).HexToUnicode() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int -> implemented(self) { (it as ITextSelection2Impl).InsertTable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextSelection2Impl).Linearize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextSelection2Impl).SetActiveSubrange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextSelection2Impl).SetDropCap(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextSelection2Impl).SetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).SetText2(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).UnicodeToHex() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: Int -> implemented(self) { (it as ITextSelection2Impl).SetInlineObject(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).GetMathFunctionType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ITextSelection2Impl).InsertImage(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiITextServices_3(self: COpaquePointer?, a0: UInt, a1: ULong, a2: Long, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), a2, address(a3))

private fun abiITextServices_4(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: Long, a10: UInt, a11: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8), a9, a10.toInt(), a11)

private fun abiITextServices_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiITextServices_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiITextServices_7(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: Int, a8: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3), address(a4), address(a5), address(a6), a7, a8)

private fun abiITextServices_8(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: Int, a8: Int, a9: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3), address(a4), address(a5), address(a6), a7, a8, address(a9))

private fun abiITextServices_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextServices_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextServices_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextServices_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextServices_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextServices_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextServices_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextServices_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextServices_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), a4.toInt(), address(a5), address(a6), address(a7))

private fun abiITextServices_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextServices_19(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiITextServices_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITextServices(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun TxSendMessage(msg: UInt, wparam: ULong, lparam: Long, plresult: CPointer<*>?): Int = checkHresult(abiITextServices_3(ptr, msg, wparam, lparam, plresult))
    fun TxSendMessage(msg: UInt, wparam: ULong, lparam: Long, plresult: CValuesRef<*>?): Int = memScoped { TxSendMessage(msg, wparam, lparam, plresult?.getPointer(this)) }
    fun TxDraw(dwDrawAspect: UInt, lindex: Int, pvAspect: CPointer<*>?, ptd: CPointer<*>?, hdcDraw: CPointer<*>?, hicTargetDev: CPointer<*>?, lprcBounds: CPointer<*>?, lprcWBounds: CPointer<*>?, lprcUpdate: CPointer<*>?, pfnContinue: Long, dwContinue: UInt, lViewId: Int): Int = checkHresult(abiITextServices_4(ptr, dwDrawAspect, lindex, pvAspect, ptd, hdcDraw, hicTargetDev, lprcBounds, lprcWBounds, lprcUpdate, pfnContinue, dwContinue, lViewId))
    fun TxDraw(dwDrawAspect: UInt, lindex: Int, pvAspect: CValuesRef<*>?, ptd: CValuesRef<*>?, hdcDraw: CValuesRef<*>?, hicTargetDev: CValuesRef<*>?, lprcBounds: CValuesRef<*>?, lprcWBounds: CValuesRef<*>?, lprcUpdate: CValuesRef<*>?, pfnContinue: Long, dwContinue: UInt, lViewId: Int): Int = memScoped { TxDraw(dwDrawAspect, lindex, pvAspect?.getPointer(this), ptd?.getPointer(this), hdcDraw?.getPointer(this), hicTargetDev?.getPointer(this), lprcBounds?.getPointer(this), lprcWBounds?.getPointer(this), lprcUpdate?.getPointer(this), pfnContinue, dwContinue, lViewId) }
    fun TxGetHScroll(plMin: CPointer<*>?, plMax: CPointer<*>?, plPos: CPointer<*>?, plPage: CPointer<*>?, pfEnabled: CPointer<*>?): Int = checkHresult(abiITextServices_5(ptr, plMin, plMax, plPos, plPage, pfEnabled))
    fun TxGetHScroll(plMin: CValuesRef<*>?, plMax: CValuesRef<*>?, plPos: CValuesRef<*>?, plPage: CValuesRef<*>?, pfEnabled: CValuesRef<*>?): Int = memScoped { TxGetHScroll(plMin?.getPointer(this), plMax?.getPointer(this), plPos?.getPointer(this), plPage?.getPointer(this), pfEnabled?.getPointer(this)) }
    fun TxGetVScroll(plMin: CPointer<*>?, plMax: CPointer<*>?, plPos: CPointer<*>?, plPage: CPointer<*>?, pfEnabled: CPointer<*>?): Int = checkHresult(abiITextServices_6(ptr, plMin, plMax, plPos, plPage, pfEnabled))
    fun TxGetVScroll(plMin: CValuesRef<*>?, plMax: CValuesRef<*>?, plPos: CValuesRef<*>?, plPage: CValuesRef<*>?, pfEnabled: CValuesRef<*>?): Int = memScoped { TxGetVScroll(plMin?.getPointer(this), plMax?.getPointer(this), plPos?.getPointer(this), plPage?.getPointer(this), pfEnabled?.getPointer(this)) }
    fun OnTxSetCursor(dwDrawAspect: UInt, lindex: Int, pvAspect: CPointer<*>?, ptd: CPointer<*>?, hdcDraw: CPointer<*>?, hicTargetDev: CPointer<*>?, lprcClient: CPointer<*>?, x: Int, y: Int): Int = checkHresult(abiITextServices_7(ptr, dwDrawAspect, lindex, pvAspect, ptd, hdcDraw, hicTargetDev, lprcClient, x, y))
    fun OnTxSetCursor(dwDrawAspect: UInt, lindex: Int, pvAspect: CValuesRef<*>?, ptd: CValuesRef<*>?, hdcDraw: CValuesRef<*>?, hicTargetDev: CValuesRef<*>?, lprcClient: CValuesRef<*>?, x: Int, y: Int): Int = memScoped { OnTxSetCursor(dwDrawAspect, lindex, pvAspect?.getPointer(this), ptd?.getPointer(this), hdcDraw?.getPointer(this), hicTargetDev?.getPointer(this), lprcClient?.getPointer(this), x, y) }
    fun TxQueryHitPoint(dwDrawAspect: UInt, lindex: Int, pvAspect: CPointer<*>?, ptd: CPointer<*>?, hdcDraw: CPointer<*>?, hicTargetDev: CPointer<*>?, lprcClient: CPointer<*>?, x: Int, y: Int, pHitResult: CPointer<*>?): Int = checkHresult(abiITextServices_8(ptr, dwDrawAspect, lindex, pvAspect, ptd, hdcDraw, hicTargetDev, lprcClient, x, y, pHitResult))
    fun TxQueryHitPoint(dwDrawAspect: UInt, lindex: Int, pvAspect: CValuesRef<*>?, ptd: CValuesRef<*>?, hdcDraw: CValuesRef<*>?, hicTargetDev: CValuesRef<*>?, lprcClient: CValuesRef<*>?, x: Int, y: Int, pHitResult: CValuesRef<*>?): Int = memScoped { TxQueryHitPoint(dwDrawAspect, lindex, pvAspect?.getPointer(this), ptd?.getPointer(this), hdcDraw?.getPointer(this), hicTargetDev?.getPointer(this), lprcClient?.getPointer(this), x, y, pHitResult?.getPointer(this)) }
    fun OnTxInPlaceActivate(prcClient: CPointer<*>?): Int = checkHresult(abiITextServices_9(ptr, prcClient))
    fun OnTxInPlaceActivate(prcClient: CValuesRef<*>?): Int = memScoped { OnTxInPlaceActivate(prcClient?.getPointer(this)) }
    fun OnTxInPlaceDeactivate(): Int = checkHresult(abiITextServices_10(ptr))
    fun OnTxUIActivate(): Int = checkHresult(abiITextServices_11(ptr))
    fun OnTxUIDeactivate(): Int = checkHresult(abiITextServices_12(ptr))
    fun TxGetText(pbstrText: CPointer<*>?): Int = checkHresult(abiITextServices_13(ptr, pbstrText))
    fun TxGetText(pbstrText: CValuesRef<*>?): Int = memScoped { TxGetText(pbstrText?.getPointer(this)) }
    fun TxSetText(pszText: CPointer<*>?): Int = checkHresult(abiITextServices_14(ptr, pszText))
    fun TxSetText(pszText: CValuesRef<*>?): Int = memScoped { TxSetText(pszText?.getPointer(this)) }
    fun TxGetCurTargetX(param0: CPointer<*>?): Int = checkHresult(abiITextServices_15(ptr, param0))
    fun TxGetCurTargetX(param0: CValuesRef<*>?): Int = memScoped { TxGetCurTargetX(param0?.getPointer(this)) }
    fun TxGetBaseLinePos(param0: CPointer<*>?): Int = checkHresult(abiITextServices_16(ptr, param0))
    fun TxGetBaseLinePos(param0: CValuesRef<*>?): Int = memScoped { TxGetBaseLinePos(param0?.getPointer(this)) }
    fun TxGetNaturalSize(dwAspect: UInt, hdcDraw: CPointer<*>?, hicTargetDev: CPointer<*>?, ptd: CPointer<*>?, dwMode: UInt, psizelExtent: CPointer<*>?, pwidth: CPointer<*>?, pheight: CPointer<*>?): Int = checkHresult(abiITextServices_17(ptr, dwAspect, hdcDraw, hicTargetDev, ptd, dwMode, psizelExtent, pwidth, pheight))
    fun TxGetNaturalSize(dwAspect: UInt, hdcDraw: CValuesRef<*>?, hicTargetDev: CValuesRef<*>?, ptd: CValuesRef<*>?, dwMode: UInt, psizelExtent: CValuesRef<*>?, pwidth: CValuesRef<*>?, pheight: CValuesRef<*>?): Int = memScoped { TxGetNaturalSize(dwAspect, hdcDraw?.getPointer(this), hicTargetDev?.getPointer(this), ptd?.getPointer(this), dwMode, psizelExtent?.getPointer(this), pwidth?.getPointer(this), pheight?.getPointer(this)) }
    fun TxGetDropTarget(ppDropTarget: CPointer<*>?): Int = checkHresult(abiITextServices_18(ptr, ppDropTarget))
    fun TxGetDropTarget(ppDropTarget: CValuesRef<*>?): Int = memScoped { TxGetDropTarget(ppDropTarget?.getPointer(this)) }
    fun OnTxPropertyBitsChange(dwMask: UInt, dwBits: UInt): Int = checkHresult(abiITextServices_19(ptr, dwMask, dwBits))
    fun TxGetCachedSize(pdwWidth: CPointer<*>?, pdwHeight: CPointer<*>?): Int = checkHresult(abiITextServices_20(ptr, pdwWidth, pdwHeight))
    fun TxGetCachedSize(pdwWidth: CValuesRef<*>?, pdwHeight: CValuesRef<*>?): Int = memScoped { TxGetCachedSize(pdwWidth?.getPointer(this), pdwHeight?.getPointer(this)) }
}

private fun abiITextServices2_21(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), a4.toInt(), address(a5), address(a6), address(a7), address(a8))

private fun abiITextServices2_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3)

open class ITextServices2(ptr: COpaquePointer) : ITextServices(ptr) {
    fun TxGetNaturalSize2(dwAspect: UInt, hdcDraw: CPointer<*>?, hicTargetDev: CPointer<*>?, ptd: CPointer<*>?, dwMode: UInt, psizelExtent: CPointer<*>?, pwidth: CPointer<*>?, pheight: CPointer<*>?, pascent: CPointer<*>?): Int = checkHresult(abiITextServices2_21(ptr, dwAspect, hdcDraw, hicTargetDev, ptd, dwMode, psizelExtent, pwidth, pheight, pascent))
    fun TxGetNaturalSize2(dwAspect: UInt, hdcDraw: CValuesRef<*>?, hicTargetDev: CValuesRef<*>?, ptd: CValuesRef<*>?, dwMode: UInt, psizelExtent: CValuesRef<*>?, pwidth: CValuesRef<*>?, pheight: CValuesRef<*>?, pascent: CValuesRef<*>?): Int = memScoped { TxGetNaturalSize2(dwAspect, hdcDraw?.getPointer(this), hicTargetDev?.getPointer(this), ptd?.getPointer(this), dwMode, psizelExtent?.getPointer(this), pwidth?.getPointer(this), pheight?.getPointer(this), pascent?.getPointer(this)) }
    fun TxDrawD2D(pRenderTarget: CPointer<*>?, lprcBounds: CPointer<*>?, lprcUpdate: CPointer<*>?, lViewId: Int): Int = checkHresult(abiITextServices2_22(ptr, pRenderTarget, lprcBounds, lprcUpdate, lViewId))
    fun TxDrawD2D(pRenderTarget: CValuesRef<*>?, lprcBounds: CValuesRef<*>?, lprcUpdate: CValuesRef<*>?, lViewId: Int): Int = memScoped { TxDrawD2D(pRenderTarget?.getPointer(this), lprcBounds?.getPointer(this), lprcUpdate?.getPointer(this), lViewId) }
}

private fun abiITextStory_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStory_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextStory_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStory_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStory_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStory_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextStory_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextStory_10(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextStory_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextStory_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStory_13(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextStory_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ITextStory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetActive(pValue: CPointer<*>?): Int = checkHresult(abiITextStory_3(ptr, pValue))
    fun GetActive(pValue: CValuesRef<*>?): Int = memScoped { GetActive(pValue?.getPointer(this)) }
    fun SetActive(Value: Int): Int = checkHresult(abiITextStory_4(ptr, Value))
    fun GetDisplay(ppDisplay: CPointer<*>?): Int = checkHresult(abiITextStory_5(ptr, ppDisplay))
    fun GetDisplay(ppDisplay: CValuesRef<*>?): Int = memScoped { GetDisplay(ppDisplay?.getPointer(this)) }
    fun GetIndex(pValue: CPointer<*>?): Int = checkHresult(abiITextStory_6(ptr, pValue))
    fun GetIndex(pValue: CValuesRef<*>?): Int = memScoped { GetIndex(pValue?.getPointer(this)) }
    fun GetType(pValue: CPointer<*>?): Int = checkHresult(abiITextStory_7(ptr, pValue))
    fun GetType(pValue: CValuesRef<*>?): Int = memScoped { GetType(pValue?.getPointer(this)) }
    fun SetType(Value: Int): Int = checkHresult(abiITextStory_8(ptr, Value))
    fun GetProperty(Type: Int, pValue: CPointer<*>?): Int = checkHresult(abiITextStory_9(ptr, Type, pValue))
    fun GetProperty(Type: Int, pValue: CValuesRef<*>?): Int = memScoped { GetProperty(Type, pValue?.getPointer(this)) }
    fun GetRange(cpActive: Int, cpAnchor: Int, ppRange: CPointer<*>?): Int = checkHresult(abiITextStory_10(ptr, cpActive, cpAnchor, ppRange))
    fun GetRange(cpActive: Int, cpAnchor: Int, ppRange: CValuesRef<*>?): Int = memScoped { GetRange(cpActive, cpAnchor, ppRange?.getPointer(this)) }
    fun GetText(Flags: Int, pbstr: CPointer<*>?): Int = checkHresult(abiITextStory_11(ptr, Flags, pbstr))
    fun GetText(Flags: Int, pbstr: CValuesRef<*>?): Int = memScoped { GetText(Flags, pbstr?.getPointer(this)) }
    fun SetFormattedText(pUnk: CPointer<*>?): Int = checkHresult(abiITextStory_12(ptr, pUnk))
    fun SetFormattedText(pUnk: CValuesRef<*>?): Int = memScoped { SetFormattedText(pUnk?.getPointer(this)) }
    fun SetProperty(Type: Int, Value: Int): Int = checkHresult(abiITextStory_13(ptr, Type, Value))
    fun SetText(Flags: Int, bstr: CPointer<*>?): Int = checkHresult(abiITextStory_14(ptr, Flags, bstr))
    fun SetText(Flags: Int, bstr: CValuesRef<*>?): Int = memScoped { SetText(Flags, bstr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5f3u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)
    }
}

interface ITextStoryImpl {
    fun GetActive(pValue: COpaquePointer?): Int
    fun SetActive(Value: Int): Int
    fun GetDisplay(ppDisplay: COpaquePointer?): Int
    fun GetIndex(pValue: COpaquePointer?): Int
    fun GetType(pValue: COpaquePointer?): Int
    fun SetType(Value: Int): Int
    fun GetProperty(Type: Int, pValue: COpaquePointer?): Int
    fun GetRange(cpActive: Int, cpAnchor: Int, ppRange: COpaquePointer?): Int
    fun GetText(Flags: Int, pbstr: COpaquePointer?): Int
    fun SetFormattedText(pUnk: COpaquePointer?): Int
    fun SetProperty(Type: Int, Value: Int): Int
    fun SetText(Flags: Int, bstr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5f3u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc241f5f3u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoryImpl).GetActive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextStoryImpl).SetActive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoryImpl).GetDisplay(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoryImpl).GetIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoryImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextStoryImpl).SetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextStoryImpl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextStoryImpl).GetRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextStoryImpl).GetText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoryImpl).SetFormattedText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextStoryImpl).SetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextStoryImpl).SetText(a0, a1) } },
            ))
        }
    }
}

private fun abiITextStoryRanges_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStoryRanges_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextStoryRanges_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITextStoryRanges(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun _NewEnum(ppunkEnum: CPointer<*>?): Int = checkHresult(abiITextStoryRanges_7(ptr, ppunkEnum))
    fun _NewEnum(ppunkEnum: CValuesRef<*>?): Int = memScoped { _NewEnum(ppunkEnum?.getPointer(this)) }
    fun Item(Index: Int, ppRange: CPointer<*>?): Int = checkHresult(abiITextStoryRanges_8(ptr, Index, ppRange))
    fun Item(Index: Int, ppRange: CValuesRef<*>?): Int = memScoped { Item(Index, ppRange?.getPointer(this)) }
    fun GetCount(pCount: CPointer<*>?): Int = checkHresult(abiITextStoryRanges_9(ptr, pCount))
    fun GetCount(pCount: CValuesRef<*>?): Int = memScoped { GetCount(pCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cc497c5u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL)
    }
}

interface ITextStoryRangesImpl : windows.win32.system.com.IDispatchImpl {
    fun _NewEnum(ppunkEnum: COpaquePointer?): Int
    fun Item(Index: Int, ppRange: COpaquePointer?): Int
    fun GetCount(pCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cc497c5u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8cc497c5u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoryRangesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextStoryRangesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITextStoryRangesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextStoryRangesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoryRangesImpl)._NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextStoryRangesImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoryRangesImpl).GetCount(a0) } },
            ))
        }
    }
}

private fun abiITextStoryRanges2_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ITextStoryRanges2(ptr: COpaquePointer) : ITextStoryRanges(ptr) {
    fun Item2(Index: Int, ppRange: CPointer<*>?): Int = checkHresult(abiITextStoryRanges2_10(ptr, Index, ppRange))
    fun Item2(Index: Int, ppRange: CValuesRef<*>?): Int = memScoped { Item2(Index, ppRange?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5e5u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)
    }
}

interface ITextStoryRanges2Impl : ITextStoryRangesImpl {
    fun Item2(Index: Int, ppRange: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5e5u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc241f5e5u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL), guidOf(0x8cc497c5u, 0xa1dfu, 0x11ceu, 0x809800aa0047be5duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoryRanges2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextStoryRanges2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITextStoryRanges2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextStoryRanges2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoryRanges2Impl)._NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextStoryRanges2Impl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStoryRanges2Impl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextStoryRanges2Impl).Item2(a0, a1) } },
            ))
        }
    }
}

private fun abiITextStrings_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextStrings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStrings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStrings_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITextStrings_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextStrings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStrings_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStrings_14(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: Int, a8: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5, a6, a7, address(a8))

private fun abiITextStrings_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextStrings_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextStrings_17(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextStrings_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextStrings_19(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextStrings_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextStrings_21(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiITextStrings_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextStrings_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITextStrings(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Item(Index: Int, ppRange: CPointer<*>?): Int = checkHresult(abiITextStrings_7(ptr, Index, ppRange))
    fun Item(Index: Int, ppRange: CValuesRef<*>?): Int = memScoped { Item(Index, ppRange?.getPointer(this)) }
    fun GetCount(pCount: CPointer<*>?): Int = checkHresult(abiITextStrings_8(ptr, pCount))
    fun GetCount(pCount: CValuesRef<*>?): Int = memScoped { GetCount(pCount?.getPointer(this)) }
    fun Add(bstr: CPointer<*>?): Int = checkHresult(abiITextStrings_9(ptr, bstr))
    fun Add(bstr: CValuesRef<*>?): Int = memScoped { Add(bstr?.getPointer(this)) }
    fun Append(pRange: CPointer<*>?, iString: Int): Int = checkHresult(abiITextStrings_10(ptr, pRange, iString))
    fun Append(pRange: CValuesRef<*>?, iString: Int): Int = memScoped { Append(pRange?.getPointer(this), iString) }
    fun Cat2(iString: Int): Int = checkHresult(abiITextStrings_11(ptr, iString))
    fun CatTop2(bstr: CPointer<*>?): Int = checkHresult(abiITextStrings_12(ptr, bstr))
    fun CatTop2(bstr: CValuesRef<*>?): Int = memScoped { CatTop2(bstr?.getPointer(this)) }
    fun DeleteRange(pRange: CPointer<*>?): Int = checkHresult(abiITextStrings_13(ptr, pRange))
    fun DeleteRange(pRange: CValuesRef<*>?): Int = memScoped { DeleteRange(pRange?.getPointer(this)) }
    fun EncodeFunction(Type: Int, Align: Int, Char: Int, Char1: Int, Char2: Int, Count: Int, TeXStyle: Int, cCol: Int, pRange: CPointer<*>?): Int = checkHresult(abiITextStrings_14(ptr, Type, Align, Char, Char1, Char2, Count, TeXStyle, cCol, pRange))
    fun EncodeFunction(Type: Int, Align: Int, Char: Int, Char1: Int, Char2: Int, Count: Int, TeXStyle: Int, cCol: Int, pRange: CValuesRef<*>?): Int = memScoped { EncodeFunction(Type, Align, Char, Char1, Char2, Count, TeXStyle, cCol, pRange?.getPointer(this)) }
    fun GetCch(iString: Int, pcch: CPointer<*>?): Int = checkHresult(abiITextStrings_15(ptr, iString, pcch))
    fun GetCch(iString: Int, pcch: CValuesRef<*>?): Int = memScoped { GetCch(iString, pcch?.getPointer(this)) }
    fun InsertNullStr(iString: Int): Int = checkHresult(abiITextStrings_16(ptr, iString))
    fun MoveBoundary(iString: Int, cch: Int): Int = checkHresult(abiITextStrings_17(ptr, iString, cch))
    fun PrefixTop(bstr: CPointer<*>?): Int = checkHresult(abiITextStrings_18(ptr, bstr))
    fun PrefixTop(bstr: CValuesRef<*>?): Int = memScoped { PrefixTop(bstr?.getPointer(this)) }
    fun Remove(iString: Int, cString: Int): Int = checkHresult(abiITextStrings_19(ptr, iString, cString))
    fun SetFormattedText(pRangeD: CPointer<*>?, pRangeS: CPointer<*>?): Int = checkHresult(abiITextStrings_20(ptr, pRangeD, pRangeS))
    fun SetFormattedText(pRangeD: CValuesRef<*>?, pRangeS: CValuesRef<*>?): Int = memScoped { SetFormattedText(pRangeD?.getPointer(this), pRangeS?.getPointer(this)) }
    fun SetOpCp(iString: Int, cp: Int): Int = checkHresult(abiITextStrings_21(ptr, iString, cp))
    fun SuffixTop(bstr: CPointer<*>?, pRange: CPointer<*>?): Int = checkHresult(abiITextStrings_22(ptr, bstr, pRange))
    fun SuffixTop(bstr: CValuesRef<*>?, pRange: CValuesRef<*>?): Int = memScoped { SuffixTop(bstr?.getPointer(this), pRange?.getPointer(this)) }
    fun Swap(): Int = checkHresult(abiITextStrings_23(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5e7u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)
    }
}

interface ITextStringsImpl : windows.win32.system.com.IDispatchImpl {
    fun Item(Index: Int, ppRange: COpaquePointer?): Int
    fun GetCount(pCount: COpaquePointer?): Int
    fun Add(bstr: COpaquePointer?): Int
    fun Append(pRange: COpaquePointer?, iString: Int): Int
    fun Cat2(iString: Int): Int
    fun CatTop2(bstr: COpaquePointer?): Int
    fun DeleteRange(pRange: COpaquePointer?): Int
    fun EncodeFunction(Type: Int, Align: Int, Char: Int, Char1: Int, Char2: Int, Count: Int, TeXStyle: Int, cCol: Int, pRange: COpaquePointer?): Int
    fun GetCch(iString: Int, pcch: COpaquePointer?): Int
    fun InsertNullStr(iString: Int): Int
    fun MoveBoundary(iString: Int, cch: Int): Int
    fun PrefixTop(bstr: COpaquePointer?): Int
    fun Remove(iString: Int, cString: Int): Int
    fun SetFormattedText(pRangeD: COpaquePointer?, pRangeS: COpaquePointer?): Int
    fun SetOpCp(iString: Int, cp: Int): Int
    fun SuffixTop(bstr: COpaquePointer?, pRange: COpaquePointer?): Int
    fun Swap(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc241f5e7u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc241f5e7u, 0x7206u, 0x11d8u, 0xa2c700a0d1d6c6b3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStringsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ITextStringsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ITextStringsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ITextStringsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextStringsImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStringsImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStringsImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ITextStringsImpl).Append(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextStringsImpl).Cat2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStringsImpl).CatTop2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStringsImpl).DeleteRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: Int, a8: COpaquePointer? -> implemented(self) { (it as ITextStringsImpl).EncodeFunction(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextStringsImpl).GetCch(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextStringsImpl).InsertNullStr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextStringsImpl).MoveBoundary(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextStringsImpl).PrefixTop(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextStringsImpl).Remove(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextStringsImpl).SetFormattedText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ITextStringsImpl).SetOpCp(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextStringsImpl).SuffixTop(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextStringsImpl).Swap() } },
            ))
        }
    }
}

typealias KHYPH = Int

const val khyphNil: Int = 0

const val khyphNormal: Int = 1

const val khyphAddBefore: Int = 2

const val khyphChangeBefore: Int = 3

const val khyphDeleteBefore: Int = 4

const val khyphChangeAfter: Int = 5

const val khyphDelAndChange: Int = 6

typealias MANCODE = Int

const val MBOLD: Int = 16

const val MITAL: Int = 32

const val MGREEK: Int = 64

const val MROMN: Int = 0

const val MSCRP: Int = 1

const val MFRAK: Int = 2

const val MOPEN: Int = 3

const val MSANS: Int = 4

const val MMONO: Int = 5

const val MMATH: Int = 6

const val MISOL: Int = 7

const val MINIT: Int = 8

const val MTAIL: Int = 9

const val MSTRCH: Int = 10

const val MLOOP: Int = 11

const val MOPENA: Int = 12

class MSGFILTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    val nmhdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var msg: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var wParam: ULong
        get() = memberAt<ULongVar>(28L).value
        set(value) {
            memberAt<ULongVar>(28L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(36L).value
        set(value) {
            memberAt<LongVar>(36L).value = value
        }
}

class OBJECTPOSITIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val nmhdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    var cObjectCount: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var pcpPositions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
}

typealias OBJECTTYPE = Int

const val tomSimpleText: Int = 0

const val tomRuby: Int = 1

const val tomHorzVert: Int = 2

const val tomWarichu: Int = 3

const val tomEq: Int = 9

const val tomMath: Int = 10

const val tomAccent: Int = 10

const val tomBox: Int = 11

const val tomBoxedFormula: Int = 12

const val tomBrackets: Int = 13

const val tomBracketsWithSeps: Int = 14

const val tomEquationArray: Int = 15

const val tomFraction: Int = 16

const val tomFunctionApply: Int = 17

const val tomLeftSubSup: Int = 18

const val tomLowerLimit: Int = 19

const val tomMatrix: Int = 20

const val tomNary: Int = 21

const val tomOpChar: Int = 22

const val tomOverbar: Int = 23

const val tomPhantom: Int = 24

const val tomRadical: Int = 25

const val tomSlashedFraction: Int = 26

const val tomStack: Int = 27

const val tomStretchStack: Int = 28

const val tomSubscript: Int = 29

const val tomSubSup: Int = 30

const val tomSuperscript: Int = 31

const val tomUnderbar: Int = 32

const val tomUpperLimit: Int = 33

const val tomObjectMax: Int = 33

class PARAFORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(156, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var wReserved: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var wEffects: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var wNumbering: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(10L)
    var dxStartIndent: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var dxRightIndent: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var dxOffset: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var wAlignment: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var cTabCount: Short
        get() = memberAt<ShortVar>(26L).value
        set(value) {
            memberAt<ShortVar>(26L).value = value
        }
    val rgxTabs: CPointer<UIntVar> get() = arrayMemberAt(28L)
}

class PARAFORMAT2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(188, 4)

    val Base: PARAFORMAT get() = memberAt(0L)
    var dySpaceBefore: Int
        get() = memberAt<IntVar>(156L).value
        set(value) {
            memberAt<IntVar>(156L).value = value
        }
    var dySpaceAfter: Int
        get() = memberAt<IntVar>(160L).value
        set(value) {
            memberAt<IntVar>(160L).value = value
        }
    var dyLineSpacing: Int
        get() = memberAt<IntVar>(164L).value
        set(value) {
            memberAt<IntVar>(164L).value = value
        }
    var sStyle: Short
        get() = memberAt<ShortVar>(168L).value
        set(value) {
            memberAt<ShortVar>(168L).value = value
        }
    var bLineSpacingRule: UByte
        get() = memberAt<UByteVar>(170L).value
        set(value) {
            memberAt<UByteVar>(170L).value = value
        }
    var bOutlineLevel: UByte
        get() = memberAt<UByteVar>(171L).value
        set(value) {
            memberAt<UByteVar>(171L).value = value
        }
    var wShadingWeight: UShort
        get() = memberAt<UShortVar>(172L).value
        set(value) {
            memberAt<UShortVar>(172L).value = value
        }
    var wShadingStyle: UShort
        get() = memberAt<UShortVar>(174L).value
        set(value) {
            memberAt<UShortVar>(174L).value = value
        }
    var wNumberingStart: UShort
        get() = memberAt<UShortVar>(176L).value
        set(value) {
            memberAt<UShortVar>(176L).value = value
        }
    var wNumberingStyle: UShort
        get() = memberAt<UShortVar>(178L).value
        set(value) {
            memberAt<UShortVar>(178L).value = value
        }
    var wNumberingTab: UShort
        get() = memberAt<UShortVar>(180L).value
        set(value) {
            memberAt<UShortVar>(180L).value = value
        }
    var wBorderSpace: UShort
        get() = memberAt<UShortVar>(182L).value
        set(value) {
            memberAt<UShortVar>(182L).value = value
        }
    var wBorderWidth: UShort
        get() = memberAt<UShortVar>(184L).value
        set(value) {
            memberAt<UShortVar>(184L).value = value
        }
    var wBorders: UShort
        get() = memberAt<UShortVar>(186L).value
        set(value) {
            memberAt<UShortVar>(186L).value = value
        }
}

typealias PARAFORMAT_ALIGNMENT = UShort

const val PFA_LEFT: UShort = 1u

const val PFA_RIGHT: UShort = 2u

const val PFA_CENTER: UShort = 3u

const val PFA_JUSTIFY: UShort = 4u

const val PFA_FULL_INTERWORD: UShort = 4u

const val PFA_FULL_NEWSPAPER: UShort = 5u

const val PFA_FULL_INTERLETTER: UShort = 6u

const val PFA_FULL_SCALED: UShort = 7u

const val PFA_FULL_GLYPHS: UShort = 8u

typealias PARAFORMAT_BORDERS = UShort

const val PARAFORMAT_BORDERS_LEFT: UShort = 1u

const val PARAFORMAT_BORDERS_RIGHT: UShort = 2u

const val PARAFORMAT_BORDERS_TOP: UShort = 4u

const val PARAFORMAT_BORDERS_BOTTOM: UShort = 8u

const val PARAFORMAT_BORDERS_INSIDE: UShort = 16u

const val PARAFORMAT_BORDERS_OUTSIDE: UShort = 32u

const val PARAFORMAT_BORDERS_AUTOCOLOR: UShort = 64u

typealias PARAFORMAT_MASK = UInt

const val PFM_STARTINDENT: UInt = 0x1u

const val PFM_RIGHTINDENT: UInt = 0x2u

const val PFM_OFFSET: UInt = 0x4u

const val PFM_ALIGNMENT: UInt = 0x8u

const val PFM_TABSTOPS: UInt = 0x10u

const val PFM_NUMBERING: UInt = 0x20u

const val PFM_OFFSETINDENT: UInt = 0x80000000u

const val PFM_SPACEBEFORE: UInt = 0x40u

const val PFM_SPACEAFTER: UInt = 0x80u

const val PFM_LINESPACING: UInt = 0x100u

const val PFM_STYLE: UInt = 0x400u

const val PFM_BORDER: UInt = 0x800u

const val PFM_SHADING: UInt = 0x1000u

const val PFM_NUMBERINGSTYLE: UInt = 0x2000u

const val PFM_NUMBERINGTAB: UInt = 0x4000u

const val PFM_NUMBERINGSTART: UInt = 0x8000u

const val PFM_RTLPARA: UInt = 0x10000u

const val PFM_KEEP: UInt = 0x20000u

const val PFM_KEEPNEXT: UInt = 0x40000u

const val PFM_PAGEBREAKBEFORE: UInt = 0x80000u

const val PFM_NOLINENUMBER: UInt = 0x100000u

const val PFM_NOWIDOWCONTROL: UInt = 0x200000u

const val PFM_DONOTHYPHEN: UInt = 0x400000u

const val PFM_SIDEBYSIDE: UInt = 0x800000u

const val PFM_COLLAPSED: UInt = 0x1000000u

const val PFM_OUTLINELEVEL: UInt = 0x2000000u

const val PFM_BOX: UInt = 0x4000000u

const val PFM_RESERVED2: UInt = 0x8000000u

const val PFM_TABLEROWDELIMITER: UInt = 0x10000000u

const val PFM_TEXTWRAPPINGBREAK: UInt = 0x20000000u

const val PFM_TABLE: UInt = 0x40000000u

const val PFM_ALL: UInt = 0x8001003fu

const val PFM_EFFECTS: UInt = 0x50ff0000u

const val PFM_ALL2: UInt = 0xd0fffdffu

typealias PARAFORMAT_NUMBERING = UShort

const val PFN_BULLET: UShort = 1u

const val PFN_ARABIC: UShort = 2u

const val PFN_LCLETTER: UShort = 3u

const val PFN_UCLETTER: UShort = 4u

const val PFN_LCROMAN: UShort = 5u

const val PFN_UCROMAN: UShort = 6u

typealias PARAFORMAT_NUMBERING_STYLE = UShort

const val PFNS_PAREN: UShort = 0u

const val PFNS_PARENS: UShort = 256u

const val PFNS_PERIOD: UShort = 512u

const val PFNS_PLAIN: UShort = 768u

const val PFNS_NONUMBER: UShort = 1024u

const val PFNS_NEWNUMBER: UShort = 32768u

typealias PARAFORMAT_SHADING_STYLE = UShort

const val PARAFORMAT_SHADING_STYLE_NONE: UShort = 0u

const val PARAFORMAT_SHADING_STYLE_DARK_HORIZ: UShort = 1u

const val PARAFORMAT_SHADING_STYLE_DARK_VERT: UShort = 2u

const val PARAFORMAT_SHADING_STYLE_DARK_DOWN_DIAG: UShort = 3u

const val PARAFORMAT_SHADING_STYLE_DARK_UP_DIAG: UShort = 4u

const val PARAFORMAT_SHADING_STYLE_DARK_GRID: UShort = 5u

const val PARAFORMAT_SHADING_STYLE_DARK_TRELLIS: UShort = 6u

const val PARAFORMAT_SHADING_STYLE_LIGHT_HORZ: UShort = 7u

const val PARAFORMAT_SHADING_STYLE_LIGHT_VERT: UShort = 8u

const val PARAFORMAT_SHADING_STYLE_LIGHT_DOWN_DIAG: UShort = 9u

const val PARAFORMAT_SHADING_STYLE_LIGHT_UP_DIAG: UShort = 10u

const val PARAFORMAT_SHADING_STYLE_LIGHT_GRID: UShort = 11u

const val PARAFORMAT_SHADING_STYLE_LIGHT_TRELLIS: UShort = 12u

class PUNCTUATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var iSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var szPunctuation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
}

class REOBJECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cp: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val clsid: GUID get() = memberAt(8L)
    var poleobj: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pstg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var polesite: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    val sizel: platform.windows.SIZE get() = memberAt(48L)
    var dvaspect: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwUser: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

typealias REOBJECT_FLAGS = UInt

const val REO_ALIGNTORIGHT: UInt = 0x100u

const val REO_BELOWBASELINE: UInt = 0x2u

const val REO_BLANK: UInt = 0x10u

const val REO_CANROTATE: UInt = 0x80u

const val REO_DONTNEEDPALETTE: UInt = 0x20u

const val REO_DYNAMICSIZE: UInt = 0x8u

const val REO_GETMETAFILE: UInt = 0x400000u

const val REO_HILITED: UInt = 0x1000000u

const val REO_INPLACEACTIVE: UInt = 0x2000000u

const val REO_INVERTEDSELECT: UInt = 0x4u

const val REO_LINK: UInt = 0x80000000u

const val REO_LINKAVAILABLE: UInt = 0x800000u

const val REO_OPEN: UInt = 0x4000000u

const val REO_OWNERDRAWSELECT: UInt = 0x40u

const val REO_RESIZABLE: UInt = 0x1u

const val REO_SELECTED: UInt = 0x8000000u

const val REO_STATIC: UInt = 0x40000000u

const val REO_USEASBACKGROUND: UInt = 0x400u

const val REO_WRAPTEXTAROUND: UInt = 0x200u

class REPASTESPECIAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwAspect: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwParam: ULong
        get() = memberAt<ULongVar>(4L).value
        set(value) {
            memberAt<ULongVar>(4L).value = value
        }
}

class REQRESIZE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val nmhdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    val rc: platform.windows.RECT get() = memberAt(24L)
}

class RICHEDIT_IMAGE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var xWidth: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var yHeight: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Ascent: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var pwszAlternateText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pIStream: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias RICH_EDIT_GET_CONTEXT_MENU_SEL_TYPE = UShort

const val SEL_EMPTY: UShort = 0u

const val SEL_TEXT: UShort = 1u

const val SEL_OBJECT: UShort = 2u

const val SEL_MULTICHAR: UShort = 4u

const val SEL_MULTIOBJECT: UShort = 8u

const val GCM_RIGHTMOUSEDROP: UShort = 32768u

typealias RICH_EDIT_GET_OBJECT_FLAGS = UInt

const val REO_GETOBJ_POLEOBJ: UInt = 0x1u

const val REO_GETOBJ_PSTG: UInt = 0x2u

const val REO_GETOBJ_POLESITE: UInt = 0x4u

const val REO_GETOBJ_NO_INTERFACES: UInt = 0x0u

const val REO_GETOBJ_ALL_INTERFACES: UInt = 0x7u

class SELCHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val nmhdr: windows.win32.ui.controls.NMHDR get() = memberAt(0L)
    val chrg: CHARRANGE get() = memberAt(24L)
    var seltyp: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
}

class SETTEXTEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var codepage: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class TABLECELLPARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    var dxWidth: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var _bitfield: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wShading: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var dxBrdrLeft: Short
        get() = memberAt<ShortVar>(8L).value
        set(value) {
            memberAt<ShortVar>(8L).value = value
        }
    var dyBrdrTop: Short
        get() = memberAt<ShortVar>(10L).value
        set(value) {
            memberAt<ShortVar>(10L).value = value
        }
    var dxBrdrRight: Short
        get() = memberAt<ShortVar>(12L).value
        set(value) {
            memberAt<ShortVar>(12L).value = value
        }
    var dyBrdrBottom: Short
        get() = memberAt<ShortVar>(14L).value
        set(value) {
            memberAt<ShortVar>(14L).value = value
        }
    var crBrdrLeft: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var crBrdrTop: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var crBrdrRight: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var crBrdrBottom: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var crBackPat: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var crForePat: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class TABLEROWPARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var cbRow: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var cbCell: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var cCell: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var cRow: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var dxCellMargin: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dxIndent: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dyHeight: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var _bitfield: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cpStartRow: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var bTableLevel: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    var iCell: UByte
        get() = memberAt<UByteVar>(25L).value
        set(value) {
            memberAt<UByteVar>(25L).value = value
        }
}

typealias TEXTMODE = Int

const val TM_PLAINTEXT: Int = 1

const val TM_RICHTEXT: Int = 2

const val TM_SINGLELEVELUNDO: Int = 4

const val TM_MULTILEVELUNDO: Int = 8

const val TM_SINGLECODEPAGE: Int = 16

const val TM_MULTICODEPAGE: Int = 32

class TEXTRANGEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val chrg: CHARRANGE get() = memberAt(0L)
    var lpstrText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class TEXTRANGEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val chrg: CHARRANGE get() = memberAt(0L)
    var lpstrText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias TXTBACKSTYLE = Int

const val TXTBACK_TRANSPARENT: Int = 0

const val TXTBACK_OPAQUE: Int = 1

typealias TXTHITRESULT = Int

const val TXTHITRESULT_NOHIT: Int = 0

const val TXTHITRESULT_TRANSPARENT: Int = 1

const val TXTHITRESULT_CLOSE: Int = 2

const val TXTHITRESULT_HIT: Int = 3

typealias TXTNATURALSIZE = Int

const val TXTNS_FITTOCONTENT2: Int = 0

const val TXTNS_FITTOCONTENT: Int = 1

const val TXTNS_ROUNDTOLINE: Int = 2

const val TXTNS_FITTOCONTENT3: Int = 3

const val TXTNS_FITTOCONTENTWSP: Int = 4

const val TXTNS_INCLUDELASTLINE: Int = 1073741824

const val TXTNS_EMU: Int = -2147483648

typealias TXTVIEW = Int

const val TXTVIEW_ACTIVE: Int = 0

const val TXTVIEW_INACTIVE: Int = -1

typealias UNDONAMEID = Int

const val UID_UNKNOWN: Int = 0

const val UID_TYPING: Int = 1

const val UID_DELETE: Int = 2

const val UID_DRAGDROP: Int = 3

const val UID_CUT: Int = 4

const val UID_PASTE: Int = 5

const val UID_AUTOTABLE: Int = 6

typealias tomConstants = Int

const val tomFalse: Int = 0

const val tomTrue: Int = -1

const val tomUndefined: Int = -9999999

const val tomToggle: Int = -9999998

const val tomAutoColor: Int = -9999997

const val tomDefault: Int = -9999996

const val tomSuspend: Int = -9999995

const val tomResume: Int = -9999994

const val tomApplyNow: Int = 0

const val tomApplyLater: Int = 1

const val tomTrackParms: Int = 2

const val tomCacheParms: Int = 3

const val tomApplyTmp: Int = 4

const val tomDisableSmartFont: Int = 8

const val tomEnableSmartFont: Int = 9

const val tomUsePoints: Int = 10

const val tomUseTwips: Int = 11

const val tomBackward: Int = -1073741823

const val tomForward: Int = 1073741823

const val tomMove: Int = 0

const val tomExtend: Int = 1

const val tomNoSelection: Int = 0

const val tomSelectionIP: Int = 1

const val tomSelectionNormal: Int = 2

const val tomSelectionFrame: Int = 3

const val tomSelectionColumn: Int = 4

const val tomSelectionRow: Int = 5

const val tomSelectionBlock: Int = 6

const val tomSelectionInlineShape: Int = 7

const val tomSelectionShape: Int = 8

const val tomSelStartActive: Int = 1

const val tomSelAtEOL: Int = 2

const val tomSelOvertype: Int = 4

const val tomSelActive: Int = 8

const val tomSelReplace: Int = 16

const val tomEnd: Int = 0

const val tomStart: Int = 32

const val tomCollapseEnd: Int = 0

const val tomCollapseStart: Int = 1

const val tomClientCoord: Int = 256

const val tomAllowOffClient: Int = 512

const val tomTransform: Int = 1024

const val tomObjectArg: Int = 2048

const val tomAtEnd: Int = 4096

const val tomNone: Int = 0

const val tomSingle: Int = 1

const val tomWords: Int = 2

const val tomDouble: Int = 3

const val tomDotted: Int = 4

const val tomDash: Int = 5

const val tomDashDot: Int = 6

const val tomDashDotDot: Int = 7

const val tomWave: Int = 8

const val tomThick: Int = 9

const val tomHair: Int = 10

const val tomDoubleWave: Int = 11

const val tomHeavyWave: Int = 12

const val tomLongDash: Int = 13

const val tomThickDash: Int = 14

const val tomThickDashDot: Int = 15

const val tomThickDashDotDot: Int = 16

const val tomThickDotted: Int = 17

const val tomThickLongDash: Int = 18

const val tomLineSpaceSingle: Int = 0

const val tomLineSpace1pt5: Int = 1

const val tomLineSpaceDouble: Int = 2

const val tomLineSpaceAtLeast: Int = 3

const val tomLineSpaceExactly: Int = 4

const val tomLineSpaceMultiple: Int = 5

const val tomLineSpacePercent: Int = 6

const val tomAlignLeft: Int = 0

const val tomAlignCenter: Int = 1

const val tomAlignRight: Int = 2

const val tomAlignJustify: Int = 3

const val tomAlignDecimal: Int = 3

const val tomAlignBar: Int = 4

const val tomDefaultTab: Int = 5

const val tomAlignInterWord: Int = 3

const val tomAlignNewspaper: Int = 4

const val tomAlignInterLetter: Int = 5

const val tomAlignScaled: Int = 6

const val tomSpaces: Int = 0

const val tomDots: Int = 1

const val tomDashes: Int = 2

const val tomLines: Int = 3

const val tomThickLines: Int = 4

const val tomEquals: Int = 5

const val tomTabBack: Int = -3

const val tomTabNext: Int = -2

const val tomTabHere: Int = -1

const val tomListNone: Int = 0

const val tomListBullet: Int = 1

const val tomListNumberAsArabic: Int = 2

const val tomListNumberAsLCLetter: Int = 3

const val tomListNumberAsUCLetter: Int = 4

const val tomListNumberAsLCRoman: Int = 5

const val tomListNumberAsUCRoman: Int = 6

const val tomListNumberAsSequence: Int = 7

const val tomListNumberedCircle: Int = 8

const val tomListNumberedBlackCircleWingding: Int = 9

const val tomListNumberedWhiteCircleWingding: Int = 10

const val tomListNumberedArabicWide: Int = 11

const val tomListNumberedChS: Int = 12

const val tomListNumberedChT: Int = 13

const val tomListNumberedJpnChS: Int = 14

const val tomListNumberedJpnKor: Int = 15

const val tomListNumberedArabic1: Int = 16

const val tomListNumberedArabic2: Int = 17

const val tomListNumberedHebrew: Int = 18

const val tomListNumberedThaiAlpha: Int = 19

const val tomListNumberedThaiNum: Int = 20

const val tomListNumberedHindiAlpha: Int = 21

const val tomListNumberedHindiAlpha1: Int = 22

const val tomListNumberedHindiNum: Int = 23

const val tomListParentheses: Int = 65536

const val tomListPeriod: Int = 131072

const val tomListPlain: Int = 196608

const val tomListNoNumber: Int = 262144

const val tomListMinus: Int = 524288

const val tomIgnoreNumberStyle: Int = 16777216

const val tomParaStyleNormal: Int = -1

const val tomParaStyleHeading1: Int = -2

const val tomParaStyleHeading2: Int = -3

const val tomParaStyleHeading3: Int = -4

const val tomParaStyleHeading4: Int = -5

const val tomParaStyleHeading5: Int = -6

const val tomParaStyleHeading6: Int = -7

const val tomParaStyleHeading7: Int = -8

const val tomParaStyleHeading8: Int = -9

const val tomParaStyleHeading9: Int = -10

const val tomCharacter: Int = 1

const val tomWord: Int = 2

const val tomSentence: Int = 3

const val tomParagraph: Int = 4

const val tomLine: Int = 5

const val tomStory: Int = 6

const val tomScreen: Int = 7

const val tomSection: Int = 8

const val tomTableColumn: Int = 9

const val tomColumn: Int = 9

const val tomRow: Int = 10

const val tomWindow: Int = 11

const val tomCell: Int = 12

const val tomCharFormat: Int = 13

const val tomParaFormat: Int = 14

const val tomTable: Int = 15

const val tomObject: Int = 16

const val tomPage: Int = 17

const val tomHardParagraph: Int = 18

const val tomCluster: Int = 19

const val tomInlineObject: Int = 20

const val tomInlineObjectArg: Int = 21

const val tomLeafLine: Int = 22

const val tomLayoutColumn: Int = 23

const val tomProcessId: Int = 1073741825

const val tomMatchWord: Int = 2

const val tomMatchCase: Int = 4

const val tomMatchPattern: Int = 8

const val tomUnknownStory: Int = 0

const val tomMainTextStory: Int = 1

const val tomFootnotesStory: Int = 2

const val tomEndnotesStory: Int = 3

const val tomCommentsStory: Int = 4

const val tomTextFrameStory: Int = 5

const val tomEvenPagesHeaderStory: Int = 6

const val tomPrimaryHeaderStory: Int = 7

const val tomEvenPagesFooterStory: Int = 8

const val tomPrimaryFooterStory: Int = 9

const val tomFirstPageHeaderStory: Int = 10

const val tomFirstPageFooterStory: Int = 11

const val tomScratchStory: Int = 127

const val tomFindStory: Int = 128

const val tomReplaceStory: Int = 129

const val tomStoryInactive: Int = 0

const val tomStoryActiveDisplay: Int = 1

const val tomStoryActiveUI: Int = 2

const val tomStoryActiveDisplayUI: Int = 3

const val tomNoAnimation: Int = 0

const val tomLasVegasLights: Int = 1

const val tomBlinkingBackground: Int = 2

const val tomSparkleText: Int = 3

const val tomMarchingBlackAnts: Int = 4

const val tomMarchingRedAnts: Int = 5

const val tomShimmer: Int = 6

const val tomWipeDown: Int = 7

const val tomWipeRight: Int = 8

const val tomAnimationMax: Int = 8

const val tomLowerCase: Int = 0

const val tomUpperCase: Int = 1

const val tomTitleCase: Int = 2

const val tomSentenceCase: Int = 4

const val tomToggleCase: Int = 5

const val tomReadOnly: Int = 256

const val tomShareDenyRead: Int = 512

const val tomShareDenyWrite: Int = 1024

const val tomPasteFile: Int = 4096

const val tomCreateNew: Int = 16

const val tomCreateAlways: Int = 32

const val tomOpenExisting: Int = 48

const val tomOpenAlways: Int = 64

const val tomTruncateExisting: Int = 80

const val tomRTF: Int = 1

const val tomText: Int = 2

const val tomHTML: Int = 3

const val tomWordDocument: Int = 4

const val tomBold: Int = -2147483647

const val tomItalic: Int = -2147483646

const val tomUnderline: Int = -2147483644

const val tomStrikeout: Int = -2147483640

const val tomProtected: Int = -2147483632

const val tomLink: Int = -2147483616

const val tomSmallCaps: Int = -2147483584

const val tomAllCaps: Int = -2147483520

const val tomHidden: Int = -2147483392

const val tomOutline: Int = -2147483136

const val tomShadow: Int = -2147482624

const val tomEmboss: Int = -2147481600

const val tomImprint: Int = -2147479552

const val tomDisabled: Int = -2147475456

const val tomRevised: Int = -2147467264

const val tomSubscriptCF: Int = -2147418112

const val tomSuperscriptCF: Int = -2147352576

const val tomFontBound: Int = -2146435072

const val tomLinkProtected: Int = -2139095040

const val tomInlineObjectStart: Int = -2130706432

const val tomExtendedChar: Int = -2113929216

const val tomAutoBackColor: Int = -2080374784

const val tomMathZoneNoBuildUp: Int = -2013265920

const val tomMathZone: Int = -1879048192

const val tomMathZoneOrdinary: Int = -1610612736

const val tomAutoTextColor: Int = -1073741824

const val tomMathZoneDisplay: Int = 262144

const val tomParaEffectRTL: Int = 1

const val tomParaEffectKeep: Int = 2

const val tomParaEffectKeepNext: Int = 4

const val tomParaEffectPageBreakBefore: Int = 8

const val tomParaEffectNoLineNumber: Int = 16

const val tomParaEffectNoWidowControl: Int = 32

const val tomParaEffectDoNotHyphen: Int = 64

const val tomParaEffectSideBySide: Int = 128

const val tomParaEffectCollapsed: Int = 256

const val tomParaEffectOutlineLevel: Int = 512

const val tomParaEffectBox: Int = 1024

const val tomParaEffectTableRowDelimiter: Int = 4096

const val tomParaEffectTable: Int = 16384

const val tomModWidthPairs: Int = 1

const val tomModWidthSpace: Int = 2

const val tomAutoSpaceAlpha: Int = 4

const val tomAutoSpaceNumeric: Int = 8

const val tomAutoSpaceParens: Int = 16

const val tomEmbeddedFont: Int = 32

const val tomDoublestrike: Int = 64

const val tomOverlapping: Int = 128

const val tomNormalCaret: Int = 0

const val tomKoreanBlockCaret: Int = 1

const val tomNullCaret: Int = 2

const val tomIncludeInset: Int = 1

const val tomUnicodeBiDi: Int = 1

const val tomMathCFCheck: Int = 4

const val tomUnlink: Int = 8

const val tomUnhide: Int = 16

const val tomCheckTextLimit: Int = 32

const val tomIgnoreCurrentFont: Int = 0

const val tomMatchCharRep: Int = 1

const val tomMatchFontSignature: Int = 2

const val tomMatchAscii: Int = 4

const val tomGetHeightOnly: Int = 8

const val tomMatchMathFont: Int = 16

const val tomCharset: Int = -2147483648

const val tomCharRepFromLcid: Int = 1073741824

const val tomAnsi: Int = 0

const val tomEastEurope: Int = 1

const val tomCyrillic: Int = 2

const val tomGreek: Int = 3

const val tomTurkish: Int = 4

const val tomHebrew: Int = 5

const val tomArabic: Int = 6

const val tomBaltic: Int = 7

const val tomVietnamese: Int = 8

const val tomDefaultCharRep: Int = 9

const val tomSymbol: Int = 10

const val tomThai: Int = 11

const val tomShiftJIS: Int = 12

const val tomGB2312: Int = 13

const val tomHangul: Int = 14

const val tomBIG5: Int = 15

const val tomPC437: Int = 16

const val tomOEM: Int = 17

const val tomMac: Int = 18

const val tomArmenian: Int = 19

const val tomSyriac: Int = 20

const val tomThaana: Int = 21

const val tomDevanagari: Int = 22

const val tomBengali: Int = 23

const val tomGurmukhi: Int = 24

const val tomGujarati: Int = 25

const val tomOriya: Int = 26

const val tomTamil: Int = 27

const val tomTelugu: Int = 28

const val tomKannada: Int = 29

const val tomMalayalam: Int = 30

const val tomSinhala: Int = 31

const val tomLao: Int = 32

const val tomTibetan: Int = 33

const val tomMyanmar: Int = 34

const val tomGeorgian: Int = 35

const val tomJamo: Int = 36

const val tomEthiopic: Int = 37

const val tomCherokee: Int = 38

const val tomAboriginal: Int = 39

const val tomOgham: Int = 40

const val tomRunic: Int = 41

const val tomKhmer: Int = 42

const val tomMongolian: Int = 43

const val tomBraille: Int = 44

const val tomYi: Int = 45

const val tomLimbu: Int = 46

const val tomTaiLe: Int = 47

const val tomNewTaiLue: Int = 48

const val tomSylotiNagri: Int = 49

const val tomKharoshthi: Int = 50

const val tomKayahli: Int = 51

const val tomUsymbol: Int = 52

const val tomEmoji: Int = 53

const val tomGlagolitic: Int = 54

const val tomLisu: Int = 55

const val tomVai: Int = 56

const val tomNKo: Int = 57

const val tomOsmanya: Int = 58

const val tomPhagsPa: Int = 59

const val tomGothic: Int = 60

const val tomDeseret: Int = 61

const val tomTifinagh: Int = 62

const val tomCharRepMax: Int = 63

const val tomRE10Mode: Int = 1

const val tomUseAtFont: Int = 2

const val tomTextFlowMask: Int = 12

const val tomTextFlowES: Int = 0

const val tomTextFlowSW: Int = 4

const val tomTextFlowWN: Int = 8

const val tomTextFlowNE: Int = 12

const val tomNoIME: Int = 524288

const val tomSelfIME: Int = 262144

const val tomNoUpScroll: Int = 65536

const val tomNoVpScroll: Int = 262144

const val tomNoLink: Int = 0

const val tomClientLink: Int = 1

const val tomFriendlyLinkName: Int = 2

const val tomFriendlyLinkAddress: Int = 3

const val tomAutoLinkURL: Int = 4

const val tomAutoLinkEmail: Int = 5

const val tomAutoLinkPhone: Int = 6

const val tomAutoLinkPath: Int = 7

const val tomCompressNone: Int = 0

const val tomCompressPunctuation: Int = 1

const val tomCompressPunctuationAndKana: Int = 2

const val tomCompressMax: Int = 2

const val tomUnderlinePositionAuto: Int = 0

const val tomUnderlinePositionBelow: Int = 1

const val tomUnderlinePositionAbove: Int = 2

const val tomUnderlinePositionMax: Int = 2

const val tomFontAlignmentAuto: Int = 0

const val tomFontAlignmentTop: Int = 1

const val tomFontAlignmentBaseline: Int = 2

const val tomFontAlignmentBottom: Int = 3

const val tomFontAlignmentCenter: Int = 4

const val tomFontAlignmentMax: Int = 4

const val tomRubyBelow: Int = 128

const val tomRubyAlignCenter: Int = 0

const val tomRubyAlign010: Int = 1

const val tomRubyAlign121: Int = 2

const val tomRubyAlignLeft: Int = 3

const val tomRubyAlignRight: Int = 4

const val tomLimitsDefault: Int = 0

const val tomLimitsUnderOver: Int = 1

const val tomLimitsSubSup: Int = 2

const val tomUpperLimitAsSuperScript: Int = 3

const val tomLimitsOpposite: Int = 4

const val tomShowLLimPlaceHldr: Int = 8

const val tomShowULimPlaceHldr: Int = 16

const val tomDontGrowWithContent: Int = 64

const val tomGrowWithContent: Int = 128

const val tomSubSupAlign: Int = 1

const val tomLimitAlignMask: Int = 3

const val tomLimitAlignCenter: Int = 0

const val tomLimitAlignLeft: Int = 1

const val tomLimitAlignRight: Int = 2

const val tomShowDegPlaceHldr: Int = 8

const val tomAlignDefault: Int = 0

const val tomAlignMatchAscentDescent: Int = 2

const val tomMathVariant: Int = 32

const val tomStyleDefault: Int = 0

const val tomStyleScriptScriptCramped: Int = 1

const val tomStyleScriptScript: Int = 2

const val tomStyleScriptCramped: Int = 3

const val tomStyleScript: Int = 4

const val tomStyleTextCramped: Int = 5

const val tomStyleText: Int = 6

const val tomStyleDisplayCramped: Int = 7

const val tomStyleDisplay: Int = 8

const val tomMathRelSize: Int = 64

const val tomDecDecSize: Int = 254

const val tomDecSize: Int = 255

const val tomIncSize: Int = 65

const val tomIncIncSize: Int = 66

const val tomGravityUI: Int = 0

const val tomGravityBack: Int = 1

const val tomGravityFore: Int = 2

const val tomGravityIn: Int = 3

const val tomGravityOut: Int = 4

const val tomGravityBackward: Int = 536870912

const val tomGravityForward: Int = 1073741824

const val tomAdjustCRLF: Int = 1

const val tomUseCRLF: Int = 2

const val tomTextize: Int = 4

const val tomAllowFinalEOP: Int = 8

const val tomFoldMathAlpha: Int = 16

const val tomNoHidden: Int = 32

const val tomIncludeNumbering: Int = 64

const val tomTranslateTableCell: Int = 128

const val tomNoMathZoneBrackets: Int = 256

const val tomConvertMathChar: Int = 512

const val tomNoUCGreekItalic: Int = 1024

const val tomAllowMathBold: Int = 2048

const val tomLanguageTag: Int = 4096

const val tomConvertRTF: Int = 8192

const val tomApplyRtfDocProps: Int = 16384

const val tomPhantomShow: Int = 1

const val tomPhantomZeroWidth: Int = 2

const val tomPhantomZeroAscent: Int = 4

const val tomPhantomZeroDescent: Int = 8

const val tomPhantomTransparent: Int = 16

const val tomPhantomASmash: Int = 5

const val tomPhantomDSmash: Int = 9

const val tomPhantomHSmash: Int = 3

const val tomPhantomSmash: Int = 13

const val tomPhantomHorz: Int = 12

const val tomPhantomVert: Int = 2

const val tomBoxHideTop: Int = 1

const val tomBoxHideBottom: Int = 2

const val tomBoxHideLeft: Int = 4

const val tomBoxHideRight: Int = 8

const val tomBoxStrikeH: Int = 16

const val tomBoxStrikeV: Int = 32

const val tomBoxStrikeTLBR: Int = 64

const val tomBoxStrikeBLTR: Int = 128

const val tomBoxAlignCenter: Int = 1

const val tomSpaceMask: Int = 28

const val tomSpaceDefault: Int = 0

const val tomSpaceUnary: Int = 4

const val tomSpaceBinary: Int = 8

const val tomSpaceRelational: Int = 12

const val tomSpaceSkip: Int = 16

const val tomSpaceOrd: Int = 20

const val tomSpaceDifferential: Int = 24

const val tomSizeText: Int = 32

const val tomSizeScript: Int = 64

const val tomSizeScriptScript: Int = 96

const val tomNoBreak: Int = 128

const val tomTransparentForPositioning: Int = 256

const val tomTransparentForSpacing: Int = 512

const val tomStretchCharBelow: Int = 0

const val tomStretchCharAbove: Int = 1

const val tomStretchBaseBelow: Int = 2

const val tomStretchBaseAbove: Int = 3

const val tomMatrixAlignMask: Int = 3

const val tomMatrixAlignCenter: Int = 0

const val tomMatrixAlignTopRow: Int = 1

const val tomMatrixAlignBottomRow: Int = 3

const val tomShowMatPlaceHldr: Int = 8

const val tomEqArrayLayoutWidth: Int = 1

const val tomEqArrayAlignMask: Int = 12

const val tomEqArrayAlignCenter: Int = 0

const val tomEqArrayAlignTopRow: Int = 4

const val tomEqArrayAlignBottomRow: Int = 12

const val tomMathManualBreakMask: Int = 127

const val tomMathBreakLeft: Int = 125

const val tomMathBreakCenter: Int = 126

const val tomMathBreakRight: Int = 127

const val tomMathEqAlign: Int = 128

const val tomMathArgShadingStart: Int = 593

const val tomMathArgShadingEnd: Int = 594

const val tomMathObjShadingStart: Int = 595

const val tomMathObjShadingEnd: Int = 596

const val tomFunctionTypeNone: Int = 0

const val tomFunctionTypeTakesArg: Int = 1

const val tomFunctionTypeTakesLim: Int = 2

const val tomFunctionTypeTakesLim2: Int = 3

const val tomFunctionTypeIsLim: Int = 4

const val tomMathParaAlignDefault: Int = 0

const val tomMathParaAlignCenterGroup: Int = 1

const val tomMathParaAlignCenter: Int = 2

const val tomMathParaAlignLeft: Int = 3

const val tomMathParaAlignRight: Int = 4

const val tomMathDispAlignMask: Int = 3

const val tomMathDispAlignCenterGroup: Int = 0

const val tomMathDispAlignCenter: Int = 1

const val tomMathDispAlignLeft: Int = 2

const val tomMathDispAlignRight: Int = 3

const val tomMathDispIntUnderOver: Int = 4

const val tomMathDispFracTeX: Int = 8

const val tomMathDispNaryGrow: Int = 16

const val tomMathDocEmptyArgMask: Int = 96

const val tomMathDocEmptyArgAuto: Int = 0

const val tomMathDocEmptyArgAlways: Int = 32

const val tomMathDocEmptyArgNever: Int = 64

const val tomMathDocSbSpOpUnchanged: Int = 128

const val tomMathDocDiffMask: Int = 768

const val tomMathDocDiffDefault: Int = 0

const val tomMathDocDiffUpright: Int = 256

const val tomMathDocDiffItalic: Int = 512

const val tomMathDocDiffOpenItalic: Int = 768

const val tomMathDispNarySubSup: Int = 1024

const val tomMathDispDef: Int = 2048

const val tomMathEnableRtl: Int = 4096

const val tomMathBrkBinMask: Int = 196608

const val tomMathBrkBinBefore: Int = 0

const val tomMathBrkBinAfter: Int = 65536

const val tomMathBrkBinDup: Int = 131072

const val tomMathBrkBinSubMask: Int = 786432

const val tomMathBrkBinSubMM: Int = 0

const val tomMathBrkBinSubPM: Int = 262144

const val tomMathBrkBinSubMP: Int = 524288

const val tomSelRange: Int = 597

const val tomHstring: Int = 596

const val tomFontPropTeXStyle: Int = 828

const val tomFontPropAlign: Int = 829

const val tomFontStretch: Int = 830

const val tomFontStyle: Int = 831

const val tomFontStyleUpright: Int = 0

const val tomFontStyleOblique: Int = 1

const val tomFontStyleItalic: Int = 2

const val tomFontStretchDefault: Int = 0

const val tomFontStretchUltraCondensed: Int = 1

const val tomFontStretchExtraCondensed: Int = 2

const val tomFontStretchCondensed: Int = 3

const val tomFontStretchSemiCondensed: Int = 4

const val tomFontStretchNormal: Int = 5

const val tomFontStretchSemiExpanded: Int = 6

const val tomFontStretchExpanded: Int = 7

const val tomFontStretchExtraExpanded: Int = 8

const val tomFontStretchUltraExpanded: Int = 9

const val tomFontWeightDefault: Int = 0

const val tomFontWeightThin: Int = 100

const val tomFontWeightExtraLight: Int = 200

const val tomFontWeightLight: Int = 300

const val tomFontWeightNormal: Int = 400

const val tomFontWeightRegular: Int = 400

const val tomFontWeightMedium: Int = 500

const val tomFontWeightSemiBold: Int = 600

const val tomFontWeightBold: Int = 700

const val tomFontWeightExtraBold: Int = 800

const val tomFontWeightBlack: Int = 900

const val tomFontWeightHeavy: Int = 900

const val tomFontWeightExtraBlack: Int = 950

const val tomParaPropMathAlign: Int = 1079

const val tomDocMathBuild: Int = 128

const val tomMathLMargin: Int = 129

const val tomMathRMargin: Int = 130

const val tomMathWrapIndent: Int = 131

const val tomMathWrapRight: Int = 132

const val tomMathPostSpace: Int = 134

const val tomMathPreSpace: Int = 133

const val tomMathInterSpace: Int = 135

const val tomMathIntraSpace: Int = 136

const val tomCanCopy: Int = 137

const val tomCanRedo: Int = 138

const val tomCanUndo: Int = 139

const val tomUndoLimit: Int = 140

const val tomDocAutoLink: Int = 141

const val tomEllipsisMode: Int = 142

const val tomEllipsisState: Int = 143

const val tomEllipsisNone: Int = 0

const val tomEllipsisEnd: Int = 1

const val tomEllipsisWord: Int = 3

const val tomEllipsisPresent: Int = 1

const val tomVTopCell: Int = 1

const val tomVLowCell: Int = 2

const val tomHStartCell: Int = 4

const val tomHContCell: Int = 8

const val tomRowUpdate: Int = 1

const val tomRowApplyDefault: Int = 0

const val tomCellStructureChangeOnly: Int = 1

const val tomRowHeightActual: Int = 2059

