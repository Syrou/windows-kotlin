@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.controls

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(213)

typealias AEROWIZARDPARTS = Int

const val AW_TITLEBAR: Int = 1

const val AW_HEADERAREA: Int = 2

const val AW_CONTENTAREA: Int = 3

const val AW_COMMANDAREA: Int = 4

const val AW_BUTTON: Int = 5

typealias ARROWBTNSTATES = Int

const val ABS_UPNORMAL: Int = 1

const val ABS_UPHOT: Int = 2

const val ABS_UPPRESSED: Int = 3

const val ABS_UPDISABLED: Int = 4

const val ABS_DOWNNORMAL: Int = 5

const val ABS_DOWNHOT: Int = 6

const val ABS_DOWNPRESSED: Int = 7

const val ABS_DOWNDISABLED: Int = 8

const val ABS_LEFTNORMAL: Int = 9

const val ABS_LEFTHOT: Int = 10

const val ABS_LEFTPRESSED: Int = 11

const val ABS_LEFTDISABLED: Int = 12

const val ABS_RIGHTNORMAL: Int = 13

const val ABS_RIGHTHOT: Int = 14

const val ABS_RIGHTPRESSED: Int = 15

const val ABS_RIGHTDISABLED: Int = 16

const val ABS_UPHOVER: Int = 17

const val ABS_DOWNHOVER: Int = 18

const val ABS_LEFTHOVER: Int = 19

const val ABS_RIGHTHOVER: Int = 20

const val TVI_ROOT: Long = -65536L

const val TVI_FIRST: Long = -65535L

const val TVI_LAST: Long = -65534L

const val TVI_SORT: Long = -65533L

const val NM_FIRST: UInt = 0x0u

const val NM_OUTOFMEMORY: UInt = 0xffffffffu

const val NM_CLICK: UInt = 0xfffffffeu

const val NM_DBLCLK: UInt = 0xfffffffdu

const val NM_RETURN: UInt = 0xfffffffcu

const val NM_RCLICK: UInt = 0xfffffffbu

const val NM_RDBLCLK: UInt = 0xfffffffau

const val NM_SETFOCUS: UInt = 0xfffffff9u

const val NM_KILLFOCUS: UInt = 0xfffffff8u

const val NM_CUSTOMDRAW: UInt = 0xfffffff4u

const val NM_HOVER: UInt = 0xfffffff3u

const val NM_NCHITTEST: UInt = 0xfffffff2u

const val NM_KEYDOWN: UInt = 0xfffffff1u

const val NM_RELEASEDCAPTURE: UInt = 0xfffffff0u

const val NM_SETCURSOR: UInt = 0xffffffefu

const val NM_CHAR: UInt = 0xffffffeeu

const val NM_TOOLTIPSCREATED: UInt = 0xffffffedu

const val NM_LDOWN: UInt = 0xffffffecu

const val NM_RDOWN: UInt = 0xffffffebu

const val NM_THEMECHANGED: UInt = 0xffffffeau

const val NM_FONTCHANGED: UInt = 0xffffffe9u

const val NM_CUSTOMTEXT: UInt = 0xffffffe8u

const val NM_TVSTATEIMAGECHANGING: UInt = 0xffffffe8u

const val EM_SCROLLCARET: UInt = 0xb7u

const val EM_SETLIMITTEXT: UInt = 0xc5u

const val EM_GETLIMITTEXT: UInt = 0xd5u

const val EM_POSFROMCHAR: UInt = 0xd6u

const val EM_CHARFROMPOS: UInt = 0xd7u

const val HOTKEYF_EXT: UInt = 0x8u

const val WM_CTLCOLOR: UInt = 0x19u

const val ODT_HEADER: UInt = 0x64u

const val LVM_FIRST: UInt = 0x1000u

const val TV_FIRST: UInt = 0x1100u

const val HDM_FIRST: UInt = 0x1200u

const val TCM_FIRST: UInt = 0x1300u

const val PGM_FIRST: UInt = 0x1400u

const val ECM_FIRST: UInt = 0x1500u

const val BCM_FIRST: UInt = 0x1600u

const val CBM_FIRST: UInt = 0x1700u

const val CCM_FIRST: UInt = 0x2000u

const val CCM_LAST: UInt = 0x2200u

const val CCM_SETBKCOLOR: UInt = 0x2001u

const val CCM_SETCOLORSCHEME: UInt = 0x2002u

const val CCM_GETCOLORSCHEME: UInt = 0x2003u

const val CCM_GETDROPTARGET: UInt = 0x2004u

const val CCM_SETUNICODEFORMAT: UInt = 0x2005u

const val CCM_GETUNICODEFORMAT: UInt = 0x2006u

const val COMCTL32_VERSION: UInt = 0x6u

const val CCM_SETVERSION: UInt = 0x2007u

const val CCM_GETVERSION: UInt = 0x2008u

const val CCM_SETNOTIFYWINDOW: UInt = 0x2009u

const val CCM_SETWINDOWTHEME: UInt = 0x200bu

const val CCM_DPISCALE: UInt = 0x200cu

const val INFOTIPSIZE: UInt = 0x400u

const val NM_LAST: UInt = 0xffffff9du

const val LVN_FIRST: UInt = 0xffffff9cu

const val LVN_LAST: UInt = 0xffffff39u

const val HDN_FIRST: UInt = 0xfffffed4u

const val HDN_LAST: UInt = 0xfffffe71u

const val TVN_FIRST: UInt = 0xfffffe70u

const val TVN_LAST: UInt = 0xfffffe0du

const val TTN_FIRST: UInt = 0xfffffdf8u

const val TTN_LAST: UInt = 0xfffffddbu

const val TCN_FIRST: UInt = 0xfffffddau

const val TCN_LAST: UInt = 0xfffffdbcu

const val CDN_FIRST: UInt = 0xfffffda7u

const val CDN_LAST: UInt = 0xfffffd45u

const val TBN_FIRST: UInt = 0xfffffd44u

const val TBN_LAST: UInt = 0xfffffd30u

const val UDN_FIRST: UInt = 0xfffffd2fu

const val UDN_LAST: UInt = 0xfffffd27u

const val DTN_FIRST: UInt = 0xfffffd1cu

const val DTN_LAST: UInt = 0xfffffd17u

const val MCN_FIRST: UInt = 0xfffffd16u

const val MCN_LAST: UInt = 0xfffffd10u

const val DTN_FIRST2: UInt = 0xfffffd0fu

const val DTN_LAST2: UInt = 0xfffffce1u

const val CBEN_FIRST: UInt = 0xfffffce0u

const val CBEN_LAST: UInt = 0xfffffcc2u

const val RBN_FIRST: UInt = 0xfffffcc1u

const val RBN_LAST: UInt = 0xfffffca5u

const val IPN_FIRST: UInt = 0xfffffca4u

const val IPN_LAST: UInt = 0xfffffc91u

const val SBN_FIRST: UInt = 0xfffffc90u

const val SBN_LAST: UInt = 0xfffffc7du

const val PGN_FIRST: UInt = 0xfffffc7cu

const val PGN_LAST: UInt = 0xfffffc4au

const val WMN_FIRST: UInt = 0xfffffc18u

const val WMN_LAST: UInt = 0xfffffb50u

const val BCN_FIRST: UInt = 0xfffffb1eu

const val BCN_LAST: UInt = 0xfffffabau

const val TRBN_FIRST: UInt = 0xfffffa23u

const val TRBN_LAST: UInt = 0xfffffa11u

const val EN_FIRST: UInt = 0xfffffa10u

const val EN_LAST: UInt = 0xfffff9fcu

const val MSGF_COMMCTRL_BEGINDRAG: UInt = 0x4200u

const val MSGF_COMMCTRL_SIZEHEADER: UInt = 0x4201u

const val MSGF_COMMCTRL_DRAGSELECT: UInt = 0x4202u

const val MSGF_COMMCTRL_TOOLBARCUST: UInt = 0x4203u

const val CDRF_DODEFAULT: UInt = 0x0u

const val CDRF_NEWFONT: UInt = 0x2u

const val CDRF_SKIPDEFAULT: UInt = 0x4u

const val CDRF_DOERASE: UInt = 0x8u

const val CDRF_SKIPPOSTPAINT: UInt = 0x100u

const val CDRF_NOTIFYPOSTPAINT: UInt = 0x10u

const val CDRF_NOTIFYITEMDRAW: UInt = 0x20u

const val CDRF_NOTIFYSUBITEMDRAW: UInt = 0x20u

const val CDRF_NOTIFYPOSTERASE: UInt = 0x40u

const val CDDS_POSTERASE: UInt = 0x4u

const val CDDS_ITEM: UInt = 0x10000u

const val NM_GETCUSTOMSPLITRECT: UInt = 0xfffffb21u

const val CLR_NONE: Int = -1

const val CLR_DEFAULT: Int = -16777216

const val CLR_HILIGHT: Int = -16777216

const val ILS_NORMAL: UInt = 0x0u

const val ILS_GLOW: UInt = 0x1u

const val ILS_SHADOW: UInt = 0x2u

const val ILS_SATURATE: UInt = 0x4u

const val ILS_ALPHA: UInt = 0x8u

const val ILGT_NORMAL: UInt = 0x0u

const val ILGT_ASYNC: UInt = 0x1u

const val WC_HEADERA: String = "SysHeader32"

const val WC_HEADERW: String = "SysHeader32"

const val WC_HEADER: String = "SysHeader32"

const val HDS_HORZ: UInt = 0x0u

const val HDS_BUTTONS: UInt = 0x2u

const val HDS_HOTTRACK: UInt = 0x4u

const val HDS_HIDDEN: UInt = 0x8u

const val HDS_DRAGDROP: UInt = 0x40u

const val HDS_FULLDRAG: UInt = 0x80u

const val HDS_FILTERBAR: UInt = 0x100u

const val HDS_FLAT: UInt = 0x200u

const val HDS_CHECKBOXES: UInt = 0x400u

const val HDS_NOSIZING: UInt = 0x800u

const val HDS_OVERFLOW: UInt = 0x1000u

const val HDM_GETITEMCOUNT: UInt = 0x1200u

const val HDM_INSERTITEMA: UInt = 0x1201u

const val HDM_INSERTITEMW: UInt = 0x120au

const val HDM_INSERTITEM: UInt = 0x120au

const val HDM_DELETEITEM: UInt = 0x1202u

const val HDM_GETITEMA: UInt = 0x1203u

const val HDM_GETITEMW: UInt = 0x120bu

const val HDM_GETITEM: UInt = 0x120bu

const val HDM_SETITEMA: UInt = 0x1204u

const val HDM_SETITEMW: UInt = 0x120cu

const val HDM_SETITEM: UInt = 0x120cu

const val HDM_LAYOUT: UInt = 0x1205u

const val HDSIL_NORMAL: UInt = 0x0u

const val HDSIL_STATE: UInt = 0x1u

const val HDM_HITTEST: UInt = 0x1206u

const val HDM_GETITEMRECT: UInt = 0x1207u

const val HDM_SETIMAGELIST: UInt = 0x1208u

const val HDM_GETIMAGELIST: UInt = 0x1209u

const val HDM_ORDERTOINDEX: UInt = 0x120fu

const val HDM_CREATEDRAGIMAGE: UInt = 0x1210u

const val HDM_GETORDERARRAY: UInt = 0x1211u

const val HDM_SETORDERARRAY: UInt = 0x1212u

const val HDM_SETHOTDIVIDER: UInt = 0x1213u

const val HDM_SETBITMAPMARGIN: UInt = 0x1214u

const val HDM_GETBITMAPMARGIN: UInt = 0x1215u

const val HDM_SETUNICODEFORMAT: UInt = 0x2005u

const val HDM_GETUNICODEFORMAT: UInt = 0x2006u

const val HDM_SETFILTERCHANGETIMEOUT: UInt = 0x1216u

const val HDM_EDITFILTER: UInt = 0x1217u

const val HDM_CLEARFILTER: UInt = 0x1218u

const val HDM_GETITEMDROPDOWNRECT: UInt = 0x1219u

const val HDM_GETOVERFLOWRECT: UInt = 0x121au

const val HDM_GETFOCUSEDITEM: UInt = 0x121bu

const val HDM_SETFOCUSEDITEM: UInt = 0x121cu

const val HDN_ITEMCHANGINGA: UInt = 0xfffffed4u

const val HDN_ITEMCHANGINGW: UInt = 0xfffffec0u

const val HDN_ITEMCHANGEDA: UInt = 0xfffffed3u

const val HDN_ITEMCHANGEDW: UInt = 0xfffffebfu

const val HDN_ITEMCLICKA: UInt = 0xfffffed2u

const val HDN_ITEMCLICKW: UInt = 0xfffffebeu

const val HDN_ITEMDBLCLICKA: UInt = 0xfffffed1u

const val HDN_ITEMDBLCLICKW: UInt = 0xfffffebdu

const val HDN_DIVIDERDBLCLICKA: UInt = 0xfffffecfu

const val HDN_DIVIDERDBLCLICKW: UInt = 0xfffffebbu

const val HDN_BEGINTRACKA: UInt = 0xfffffeceu

const val HDN_BEGINTRACKW: UInt = 0xfffffebau

const val HDN_ENDTRACKA: UInt = 0xfffffecdu

const val HDN_ENDTRACKW: UInt = 0xfffffeb9u

const val HDN_TRACKA: UInt = 0xfffffeccu

const val HDN_TRACKW: UInt = 0xfffffeb8u

const val HDN_GETDISPINFOA: UInt = 0xfffffecbu

const val HDN_GETDISPINFOW: UInt = 0xfffffeb7u

const val HDN_BEGINDRAG: UInt = 0xfffffecau

const val HDN_ENDDRAG: UInt = 0xfffffec9u

const val HDN_FILTERCHANGE: UInt = 0xfffffec8u

const val HDN_FILTERBTNCLICK: UInt = 0xfffffec7u

const val HDN_BEGINFILTEREDIT: UInt = 0xfffffec6u

const val HDN_ENDFILTEREDIT: UInt = 0xfffffec5u

const val HDN_ITEMSTATEICONCLICK: UInt = 0xfffffec4u

const val HDN_ITEMKEYDOWN: UInt = 0xfffffec3u

const val HDN_DROPDOWN: UInt = 0xfffffec2u

const val HDN_OVERFLOWCLICK: UInt = 0xfffffec1u

const val HDN_ITEMCHANGING: UInt = 0xfffffec0u

const val HDN_ITEMCHANGED: UInt = 0xfffffebfu

const val HDN_ITEMCLICK: UInt = 0xfffffebeu

const val HDN_ITEMDBLCLICK: UInt = 0xfffffebdu

const val HDN_DIVIDERDBLCLICK: UInt = 0xfffffebbu

const val HDN_BEGINTRACK: UInt = 0xfffffebau

const val HDN_ENDTRACK: UInt = 0xfffffeb9u

const val HDN_TRACK: UInt = 0xfffffeb8u

const val HDN_GETDISPINFO: UInt = 0xfffffeb7u

const val TOOLBARCLASSNAMEW: String = "ToolbarWindow32"

const val TOOLBARCLASSNAMEA: String = "ToolbarWindow32"

const val TOOLBARCLASSNAME: String = "ToolbarWindow32"

const val CMB_MASKED: UInt = 0x2u

const val TBSTATE_CHECKED: UInt = 0x1u

const val TBSTATE_PRESSED: UInt = 0x2u

const val TBSTATE_ENABLED: UInt = 0x4u

const val TBSTATE_HIDDEN: UInt = 0x8u

const val TBSTATE_INDETERMINATE: UInt = 0x10u

const val TBSTATE_WRAP: UInt = 0x20u

const val TBSTATE_ELLIPSES: UInt = 0x40u

const val TBSTATE_MARKED: UInt = 0x80u

const val TBSTYLE_BUTTON: UInt = 0x0u

const val TBSTYLE_SEP: UInt = 0x1u

const val TBSTYLE_CHECK: UInt = 0x2u

const val TBSTYLE_GROUP: UInt = 0x4u

const val TBSTYLE_DROPDOWN: UInt = 0x8u

const val TBSTYLE_AUTOSIZE: UInt = 0x10u

const val TBSTYLE_NOPREFIX: UInt = 0x20u

const val TBSTYLE_TOOLTIPS: UInt = 0x100u

const val TBSTYLE_WRAPABLE: UInt = 0x200u

const val TBSTYLE_ALTDRAG: UInt = 0x400u

const val TBSTYLE_FLAT: UInt = 0x800u

const val TBSTYLE_LIST: UInt = 0x1000u

const val TBSTYLE_CUSTOMERASE: UInt = 0x2000u

const val TBSTYLE_REGISTERDROP: UInt = 0x4000u

const val TBSTYLE_TRANSPARENT: UInt = 0x8000u

const val TBSTYLE_EX_DRAWDDARROWS: UInt = 0x1u

const val BTNS_BUTTON: UInt = 0x0u

const val BTNS_SEP: UInt = 0x1u

const val BTNS_CHECK: UInt = 0x2u

const val BTNS_GROUP: UInt = 0x4u

const val BTNS_DROPDOWN: UInt = 0x8u

const val BTNS_AUTOSIZE: UInt = 0x10u

const val BTNS_NOPREFIX: UInt = 0x20u

const val BTNS_SHOWTEXT: UInt = 0x40u

const val BTNS_WHOLEDROPDOWN: UInt = 0x80u

const val TBSTYLE_EX_MIXEDBUTTONS: UInt = 0x8u

const val TBSTYLE_EX_HIDECLIPPEDBUTTONS: UInt = 0x10u

const val TBSTYLE_EX_MULTICOLUMN: UInt = 0x2u

const val TBSTYLE_EX_VERTICAL: UInt = 0x4u

const val TBSTYLE_EX_DOUBLEBUFFER: UInt = 0x80u

const val TBCDRF_NOEDGES: UInt = 0x10000u

const val TBCDRF_HILITEHOTTRACK: UInt = 0x20000u

const val TBCDRF_NOOFFSET: UInt = 0x40000u

const val TBCDRF_NOMARK: UInt = 0x80000u

const val TBCDRF_NOETCHEDEFFECT: UInt = 0x100000u

const val TBCDRF_BLENDICON: UInt = 0x200000u

const val TBCDRF_NOBACKGROUND: UInt = 0x400000u

const val TBCDRF_USECDCOLORS: UInt = 0x800000u

const val TB_ENABLEBUTTON: UInt = 0x401u

const val TB_CHECKBUTTON: UInt = 0x402u

const val TB_PRESSBUTTON: UInt = 0x403u

const val TB_HIDEBUTTON: UInt = 0x404u

const val TB_INDETERMINATE: UInt = 0x405u

const val TB_MARKBUTTON: UInt = 0x406u

const val TB_ISBUTTONENABLED: UInt = 0x409u

const val TB_ISBUTTONCHECKED: UInt = 0x40au

const val TB_ISBUTTONPRESSED: UInt = 0x40bu

const val TB_ISBUTTONHIDDEN: UInt = 0x40cu

const val TB_ISBUTTONINDETERMINATE: UInt = 0x40du

const val TB_ISBUTTONHIGHLIGHTED: UInt = 0x40eu

const val TB_SETSTATE: UInt = 0x411u

const val TB_GETSTATE: UInt = 0x412u

const val TB_ADDBITMAP: UInt = 0x413u

const val IDB_STD_SMALL_COLOR: UInt = 0x0u

const val IDB_STD_LARGE_COLOR: UInt = 0x1u

const val IDB_VIEW_SMALL_COLOR: UInt = 0x4u

const val IDB_VIEW_LARGE_COLOR: UInt = 0x5u

const val IDB_HIST_SMALL_COLOR: UInt = 0x8u

const val IDB_HIST_LARGE_COLOR: UInt = 0x9u

const val IDB_HIST_NORMAL: UInt = 0xcu

const val IDB_HIST_HOT: UInt = 0xdu

const val IDB_HIST_DISABLED: UInt = 0xeu

const val IDB_HIST_PRESSED: UInt = 0xfu

const val STD_CUT: UInt = 0x0u

const val STD_COPY: UInt = 0x1u

const val STD_PASTE: UInt = 0x2u

const val STD_UNDO: UInt = 0x3u

const val STD_REDOW: UInt = 0x4u

const val STD_DELETE: UInt = 0x5u

const val STD_FILENEW: UInt = 0x6u

const val STD_FILEOPEN: UInt = 0x7u

const val STD_FILESAVE: UInt = 0x8u

const val STD_PRINTPRE: UInt = 0x9u

const val STD_PROPERTIES: UInt = 0xau

const val STD_HELP: UInt = 0xbu

const val STD_FIND: UInt = 0xcu

const val STD_REPLACE: UInt = 0xdu

const val STD_PRINT: UInt = 0xeu

const val VIEW_LARGEICONS: UInt = 0x0u

const val VIEW_SMALLICONS: UInt = 0x1u

const val VIEW_LIST: UInt = 0x2u

const val VIEW_DETAILS: UInt = 0x3u

const val VIEW_SORTNAME: UInt = 0x4u

const val VIEW_SORTSIZE: UInt = 0x5u

const val VIEW_SORTDATE: UInt = 0x6u

const val VIEW_SORTTYPE: UInt = 0x7u

const val VIEW_PARENTFOLDER: UInt = 0x8u

const val VIEW_NETCONNECT: UInt = 0x9u

const val VIEW_NETDISCONNECT: UInt = 0xau

const val VIEW_NEWFOLDER: UInt = 0xbu

const val VIEW_VIEWMENU: UInt = 0xcu

const val HIST_BACK: UInt = 0x0u

const val HIST_FORWARD: UInt = 0x1u

const val HIST_FAVORITES: UInt = 0x2u

const val HIST_ADDTOFAVORITES: UInt = 0x3u

const val HIST_VIEWTREE: UInt = 0x4u

const val TB_ADDBUTTONSA: UInt = 0x414u

const val TB_INSERTBUTTONA: UInt = 0x415u

const val TB_DELETEBUTTON: UInt = 0x416u

const val TB_GETBUTTON: UInt = 0x417u

const val TB_BUTTONCOUNT: UInt = 0x418u

const val TB_COMMANDTOINDEX: UInt = 0x419u

const val TB_SAVERESTOREA: UInt = 0x41au

const val TB_SAVERESTOREW: UInt = 0x44cu

const val TB_CUSTOMIZE: UInt = 0x41bu

const val TB_ADDSTRINGA: UInt = 0x41cu

const val TB_ADDSTRINGW: UInt = 0x44du

const val TB_GETITEMRECT: UInt = 0x41du

const val TB_BUTTONSTRUCTSIZE: UInt = 0x41eu

const val TB_SETBUTTONSIZE: UInt = 0x41fu

const val TB_SETBITMAPSIZE: UInt = 0x420u

const val TB_AUTOSIZE: UInt = 0x421u

const val TB_GETTOOLTIPS: UInt = 0x423u

const val TB_SETTOOLTIPS: UInt = 0x424u

const val TB_SETPARENT: UInt = 0x425u

const val TB_SETROWS: UInt = 0x427u

const val TB_GETROWS: UInt = 0x428u

const val TB_SETCMDID: UInt = 0x42au

const val TB_CHANGEBITMAP: UInt = 0x42bu

const val TB_GETBITMAP: UInt = 0x42cu

const val TB_GETBUTTONTEXTA: UInt = 0x42du

const val TB_GETBUTTONTEXTW: UInt = 0x44bu

const val TB_REPLACEBITMAP: UInt = 0x42eu

const val TB_SETINDENT: UInt = 0x42fu

const val TB_SETIMAGELIST: UInt = 0x430u

const val TB_GETIMAGELIST: UInt = 0x431u

const val TB_LOADIMAGES: UInt = 0x432u

const val TB_GETRECT: UInt = 0x433u

const val TB_SETHOTIMAGELIST: UInt = 0x434u

const val TB_GETHOTIMAGELIST: UInt = 0x435u

const val TB_SETDISABLEDIMAGELIST: UInt = 0x436u

const val TB_GETDISABLEDIMAGELIST: UInt = 0x437u

const val TB_SETSTYLE: UInt = 0x438u

const val TB_GETSTYLE: UInt = 0x439u

const val TB_GETBUTTONSIZE: UInt = 0x43au

const val TB_SETBUTTONWIDTH: UInt = 0x43bu

const val TB_SETMAXTEXTROWS: UInt = 0x43cu

const val TB_GETTEXTROWS: UInt = 0x43du

const val TB_GETBUTTONTEXT: UInt = 0x44bu

const val TB_SAVERESTORE: UInt = 0x44cu

const val TB_ADDSTRING: UInt = 0x44du

const val TB_GETOBJECT: UInt = 0x43eu

const val TB_GETHOTITEM: UInt = 0x447u

const val TB_SETHOTITEM: UInt = 0x448u

const val TB_SETANCHORHIGHLIGHT: UInt = 0x449u

const val TB_GETANCHORHIGHLIGHT: UInt = 0x44au

const val TB_MAPACCELERATORA: UInt = 0x44eu

const val TB_GETINSERTMARK: UInt = 0x44fu

const val TB_SETINSERTMARK: UInt = 0x450u

const val TB_INSERTMARKHITTEST: UInt = 0x451u

const val TB_MOVEBUTTON: UInt = 0x452u

const val TB_GETMAXSIZE: UInt = 0x453u

const val TB_SETEXTENDEDSTYLE: UInt = 0x454u

const val TB_GETEXTENDEDSTYLE: UInt = 0x455u

const val TB_GETPADDING: UInt = 0x456u

const val TB_SETPADDING: UInt = 0x457u

const val TB_SETINSERTMARKCOLOR: UInt = 0x458u

const val TB_GETINSERTMARKCOLOR: UInt = 0x459u

const val TB_SETCOLORSCHEME: UInt = 0x2002u

const val TB_GETCOLORSCHEME: UInt = 0x2003u

const val TB_SETUNICODEFORMAT: UInt = 0x2005u

const val TB_GETUNICODEFORMAT: UInt = 0x2006u

const val TB_MAPACCELERATORW: UInt = 0x45au

const val TB_MAPACCELERATOR: UInt = 0x45au

const val TBBF_LARGE: UInt = 0x1u

const val TB_GETBITMAPFLAGS: UInt = 0x429u

const val TB_GETBUTTONINFOW: UInt = 0x43fu

const val TB_SETBUTTONINFOW: UInt = 0x440u

const val TB_GETBUTTONINFOA: UInt = 0x441u

const val TB_SETBUTTONINFOA: UInt = 0x442u

const val TB_GETBUTTONINFO: UInt = 0x43fu

const val TB_SETBUTTONINFO: UInt = 0x440u

const val TB_INSERTBUTTONW: UInt = 0x443u

const val TB_ADDBUTTONSW: UInt = 0x444u

const val TB_HITTEST: UInt = 0x445u

const val TB_INSERTBUTTON: UInt = 0x443u

const val TB_ADDBUTTONS: UInt = 0x444u

const val TB_SETDRAWTEXTFLAGS: UInt = 0x446u

const val TB_GETSTRINGW: UInt = 0x45bu

const val TB_GETSTRINGA: UInt = 0x45cu

const val TB_GETSTRING: UInt = 0x45bu

const val TB_SETBOUNDINGSIZE: UInt = 0x45du

const val TB_SETHOTITEM2: UInt = 0x45eu

const val TB_HASACCELERATOR: UInt = 0x45fu

const val TB_SETLISTGAP: UInt = 0x460u

const val TB_GETIMAGELISTCOUNT: UInt = 0x462u

const val TB_GETIDEALSIZE: UInt = 0x463u

const val TBMF_PAD: UInt = 0x1u

const val TBMF_BARPAD: UInt = 0x2u

const val TBMF_BUTTONSPACING: UInt = 0x4u

const val TB_GETMETRICS: UInt = 0x465u

const val TB_SETMETRICS: UInt = 0x466u

const val TB_GETITEMDROPDOWNRECT: UInt = 0x467u

const val TB_SETPRESSEDIMAGELIST: UInt = 0x468u

const val TB_GETPRESSEDIMAGELIST: UInt = 0x469u

const val TB_SETWINDOWTHEME: UInt = 0x200bu

const val TBN_GETBUTTONINFOA: UInt = 0xfffffd44u

const val TBN_BEGINDRAG: UInt = 0xfffffd43u

const val TBN_ENDDRAG: UInt = 0xfffffd42u

const val TBN_BEGINADJUST: UInt = 0xfffffd41u

const val TBN_ENDADJUST: UInt = 0xfffffd40u

const val TBN_RESET: UInt = 0xfffffd3fu

const val TBN_QUERYINSERT: UInt = 0xfffffd3eu

const val TBN_QUERYDELETE: UInt = 0xfffffd3du

const val TBN_TOOLBARCHANGE: UInt = 0xfffffd3cu

const val TBN_CUSTHELP: UInt = 0xfffffd3bu

const val TBN_DROPDOWN: UInt = 0xfffffd3au

const val TBN_GETOBJECT: UInt = 0xfffffd38u

const val TBN_HOTITEMCHANGE: UInt = 0xfffffd37u

const val TBN_DRAGOUT: UInt = 0xfffffd36u

const val TBN_DELETINGBUTTON: UInt = 0xfffffd35u

const val TBN_GETDISPINFOA: UInt = 0xfffffd34u

const val TBN_GETDISPINFOW: UInt = 0xfffffd33u

const val TBN_GETINFOTIPA: UInt = 0xfffffd32u

const val TBN_GETINFOTIPW: UInt = 0xfffffd31u

const val TBN_GETBUTTONINFOW: UInt = 0xfffffd30u

const val TBN_RESTORE: UInt = 0xfffffd2fu

const val TBN_SAVE: UInt = 0xfffffd2eu

const val TBN_INITCUSTOMIZE: UInt = 0xfffffd2du

const val TBNRF_HIDEHELP: UInt = 0x1u

const val TBNRF_ENDCUSTOMIZE: UInt = 0x2u

const val TBN_WRAPHOTITEM: UInt = 0xfffffd2cu

const val TBN_DUPACCELERATOR: UInt = 0xfffffd2bu

const val TBN_WRAPACCELERATOR: UInt = 0xfffffd2au

const val TBN_DRAGOVER: UInt = 0xfffffd29u

const val TBN_MAPACCELERATOR: UInt = 0xfffffd28u

const val TBN_GETINFOTIP: UInt = 0xfffffd31u

const val TBN_GETDISPINFO: UInt = 0xfffffd33u

const val TBDDRET_DEFAULT: UInt = 0x0u

const val TBDDRET_NODEFAULT: UInt = 0x1u

const val TBDDRET_TREATPRESSED: UInt = 0x2u

const val TBN_GETBUTTONINFO: UInt = 0xfffffd30u

const val REBARCLASSNAMEW: String = "ReBarWindow32"

const val REBARCLASSNAMEA: String = "ReBarWindow32"

const val REBARCLASSNAME: String = "ReBarWindow32"

const val RBIM_IMAGELIST: UInt = 0x1u

const val RBS_TOOLTIPS: UInt = 0x100u

const val RBS_VARHEIGHT: UInt = 0x200u

const val RBS_BANDBORDERS: UInt = 0x400u

const val RBS_FIXEDORDER: UInt = 0x800u

const val RBS_REGISTERDROP: UInt = 0x1000u

const val RBS_AUTOSIZE: UInt = 0x2000u

const val RBS_VERTICALGRIPPER: UInt = 0x4000u

const val RBS_DBLCLKTOGGLE: UInt = 0x8000u

const val RBBS_BREAK: UInt = 0x1u

const val RBBS_FIXEDSIZE: UInt = 0x2u

const val RBBS_CHILDEDGE: UInt = 0x4u

const val RBBS_HIDDEN: UInt = 0x8u

const val RBBS_NOVERT: UInt = 0x10u

const val RBBS_FIXEDBMP: UInt = 0x20u

const val RBBS_VARIABLEHEIGHT: UInt = 0x40u

const val RBBS_GRIPPERALWAYS: UInt = 0x80u

const val RBBS_NOGRIPPER: UInt = 0x100u

const val RBBS_USECHEVRON: UInt = 0x200u

const val RBBS_HIDETITLE: UInt = 0x400u

const val RBBS_TOPALIGN: UInt = 0x800u

const val RBBIM_STYLE: UInt = 0x1u

const val RBBIM_COLORS: UInt = 0x2u

const val RBBIM_TEXT: UInt = 0x4u

const val RBBIM_IMAGE: UInt = 0x8u

const val RBBIM_CHILD: UInt = 0x10u

const val RBBIM_CHILDSIZE: UInt = 0x20u

const val RBBIM_SIZE: UInt = 0x40u

const val RBBIM_BACKGROUND: UInt = 0x80u

const val RBBIM_ID: UInt = 0x100u

const val RBBIM_IDEALSIZE: UInt = 0x200u

const val RBBIM_LPARAM: UInt = 0x400u

const val RBBIM_HEADERSIZE: UInt = 0x800u

const val RBBIM_CHEVRONLOCATION: UInt = 0x1000u

const val RBBIM_CHEVRONSTATE: UInt = 0x2000u

const val RB_INSERTBANDA: UInt = 0x401u

const val RB_DELETEBAND: UInt = 0x402u

const val RB_GETBARINFO: UInt = 0x403u

const val RB_SETBARINFO: UInt = 0x404u

const val RB_SETBANDINFOA: UInt = 0x406u

const val RB_SETPARENT: UInt = 0x407u

const val RB_HITTEST: UInt = 0x408u

const val RB_GETRECT: UInt = 0x409u

const val RB_INSERTBANDW: UInt = 0x40au

const val RB_SETBANDINFOW: UInt = 0x40bu

const val RB_GETBANDCOUNT: UInt = 0x40cu

const val RB_GETROWCOUNT: UInt = 0x40du

const val RB_GETROWHEIGHT: UInt = 0x40eu

const val RB_IDTOINDEX: UInt = 0x410u

const val RB_GETTOOLTIPS: UInt = 0x411u

const val RB_SETTOOLTIPS: UInt = 0x412u

const val RB_SETBKCOLOR: UInt = 0x413u

const val RB_GETBKCOLOR: UInt = 0x414u

const val RB_SETTEXTCOLOR: UInt = 0x415u

const val RB_GETTEXTCOLOR: UInt = 0x416u

const val RBSTR_CHANGERECT: UInt = 0x1u

const val RB_SIZETORECT: UInt = 0x417u

const val RB_SETCOLORSCHEME: UInt = 0x2002u

const val RB_GETCOLORSCHEME: UInt = 0x2003u

const val RB_INSERTBAND: UInt = 0x40au

const val RB_SETBANDINFO: UInt = 0x40bu

const val RB_BEGINDRAG: UInt = 0x418u

const val RB_ENDDRAG: UInt = 0x419u

const val RB_DRAGMOVE: UInt = 0x41au

const val RB_GETBARHEIGHT: UInt = 0x41bu

const val RB_GETBANDINFOW: UInt = 0x41cu

const val RB_GETBANDINFOA: UInt = 0x41du

const val RB_GETBANDINFO: UInt = 0x41cu

const val RB_MINIMIZEBAND: UInt = 0x41eu

const val RB_MAXIMIZEBAND: UInt = 0x41fu

const val RB_GETDROPTARGET: UInt = 0x2004u

const val RB_GETBANDBORDERS: UInt = 0x422u

const val RB_SHOWBAND: UInt = 0x423u

const val RB_SETPALETTE: UInt = 0x425u

const val RB_GETPALETTE: UInt = 0x426u

const val RB_MOVEBAND: UInt = 0x427u

const val RB_SETUNICODEFORMAT: UInt = 0x2005u

const val RB_GETUNICODEFORMAT: UInt = 0x2006u

const val RB_GETBANDMARGINS: UInt = 0x428u

const val RB_SETWINDOWTHEME: UInt = 0x200bu

const val RB_SETEXTENDEDSTYLE: UInt = 0x429u

const val RB_GETEXTENDEDSTYLE: UInt = 0x42au

const val RB_PUSHCHEVRON: UInt = 0x42bu

const val RB_SETBANDWIDTH: UInt = 0x42cu

const val RBN_HEIGHTCHANGE: UInt = 0xfffffcc1u

const val RBN_GETOBJECT: UInt = 0xfffffcc0u

const val RBN_LAYOUTCHANGED: UInt = 0xfffffcbfu

const val RBN_AUTOSIZE: UInt = 0xfffffcbeu

const val RBN_BEGINDRAG: UInt = 0xfffffcbdu

const val RBN_ENDDRAG: UInt = 0xfffffcbcu

const val RBN_DELETINGBAND: UInt = 0xfffffcbbu

const val RBN_DELETEDBAND: UInt = 0xfffffcbau

const val RBN_CHILDSIZE: UInt = 0xfffffcb9u

const val RBN_CHEVRONPUSHED: UInt = 0xfffffcb7u

const val RBN_SPLITTERDRAG: UInt = 0xfffffcb6u

const val RBN_MINMAX: UInt = 0xfffffcacu

const val RBN_AUTOBREAK: UInt = 0xfffffcabu

const val RBAB_AUTOSIZE: UInt = 0x1u

const val RBAB_ADDBAND: UInt = 0x2u

const val RBHT_NOWHERE: UInt = 0x1u

const val RBHT_CAPTION: UInt = 0x2u

const val RBHT_CLIENT: UInt = 0x3u

const val RBHT_GRABBER: UInt = 0x4u

const val RBHT_CHEVRON: UInt = 0x8u

const val RBHT_SPLITTER: UInt = 0x10u

const val TOOLTIPS_CLASSW: String = "tooltips_class32"

const val TOOLTIPS_CLASSA: String = "tooltips_class32"

const val TOOLTIPS_CLASS: String = "tooltips_class32"

const val TTS_ALWAYSTIP: UInt = 0x1u

const val TTS_NOPREFIX: UInt = 0x2u

const val TTS_NOANIMATE: UInt = 0x10u

const val TTS_NOFADE: UInt = 0x20u

const val TTS_BALLOON: UInt = 0x40u

const val TTS_CLOSE: UInt = 0x80u

const val TTS_USEVISUALSTYLE: UInt = 0x100u

const val TTDT_AUTOMATIC: UInt = 0x0u

const val TTDT_RESHOW: UInt = 0x1u

const val TTDT_AUTOPOP: UInt = 0x2u

const val TTDT_INITIAL: UInt = 0x3u

const val TTM_ACTIVATE: UInt = 0x401u

const val TTM_SETDELAYTIME: UInt = 0x403u

const val TTM_ADDTOOLA: UInt = 0x404u

const val TTM_ADDTOOLW: UInt = 0x432u

const val TTM_DELTOOLA: UInt = 0x405u

const val TTM_DELTOOLW: UInt = 0x433u

const val TTM_NEWTOOLRECTA: UInt = 0x406u

const val TTM_NEWTOOLRECTW: UInt = 0x434u

const val TTM_RELAYEVENT: UInt = 0x407u

const val TTM_GETTOOLINFOA: UInt = 0x408u

const val TTM_GETTOOLINFOW: UInt = 0x435u

const val TTM_SETTOOLINFOA: UInt = 0x409u

const val TTM_SETTOOLINFOW: UInt = 0x436u

const val TTM_HITTESTA: UInt = 0x40au

const val TTM_HITTESTW: UInt = 0x437u

const val TTM_GETTEXTA: UInt = 0x40bu

const val TTM_GETTEXTW: UInt = 0x438u

const val TTM_UPDATETIPTEXTA: UInt = 0x40cu

const val TTM_UPDATETIPTEXTW: UInt = 0x439u

const val TTM_GETTOOLCOUNT: UInt = 0x40du

const val TTM_ENUMTOOLSA: UInt = 0x40eu

const val TTM_ENUMTOOLSW: UInt = 0x43au

const val TTM_GETCURRENTTOOLA: UInt = 0x40fu

const val TTM_GETCURRENTTOOLW: UInt = 0x43bu

const val TTM_WINDOWFROMPOINT: UInt = 0x410u

const val TTM_TRACKACTIVATE: UInt = 0x411u

const val TTM_TRACKPOSITION: UInt = 0x412u

const val TTM_SETTIPBKCOLOR: UInt = 0x413u

const val TTM_SETTIPTEXTCOLOR: UInt = 0x414u

const val TTM_GETDELAYTIME: UInt = 0x415u

const val TTM_GETTIPBKCOLOR: UInt = 0x416u

const val TTM_GETTIPTEXTCOLOR: UInt = 0x417u

const val TTM_SETMAXTIPWIDTH: UInt = 0x418u

const val TTM_GETMAXTIPWIDTH: UInt = 0x419u

const val TTM_SETMARGIN: UInt = 0x41au

const val TTM_GETMARGIN: UInt = 0x41bu

const val TTM_POP: UInt = 0x41cu

const val TTM_UPDATE: UInt = 0x41du

const val TTM_GETBUBBLESIZE: UInt = 0x41eu

const val TTM_ADJUSTRECT: UInt = 0x41fu

const val TTM_SETTITLEA: UInt = 0x420u

const val TTM_SETTITLEW: UInt = 0x421u

const val TTM_POPUP: UInt = 0x422u

const val TTM_GETTITLE: UInt = 0x423u

const val TTM_ADDTOOL: UInt = 0x432u

const val TTM_DELTOOL: UInt = 0x433u

const val TTM_NEWTOOLRECT: UInt = 0x434u

const val TTM_GETTOOLINFO: UInt = 0x435u

const val TTM_SETTOOLINFO: UInt = 0x436u

const val TTM_HITTEST: UInt = 0x437u

const val TTM_GETTEXT: UInt = 0x438u

const val TTM_UPDATETIPTEXT: UInt = 0x439u

const val TTM_ENUMTOOLS: UInt = 0x43au

const val TTM_GETCURRENTTOOL: UInt = 0x43bu

const val TTM_SETTITLE: UInt = 0x421u

const val TTM_SETWINDOWTHEME: UInt = 0x200bu

const val TTN_GETDISPINFOA: UInt = 0xfffffdf8u

const val TTN_GETDISPINFOW: UInt = 0xfffffdeeu

const val TTN_SHOW: UInt = 0xfffffdf7u

const val TTN_POP: UInt = 0xfffffdf6u

const val TTN_LINKCLICK: UInt = 0xfffffdf5u

const val TTN_GETDISPINFO: UInt = 0xfffffdeeu

const val TTN_NEEDTEXT: UInt = 0xfffffdeeu

const val TTN_NEEDTEXTA: UInt = 0xfffffdf8u

const val TTN_NEEDTEXTW: UInt = 0xfffffdeeu

const val SBARS_SIZEGRIP: UInt = 0x100u

const val SBARS_TOOLTIPS: UInt = 0x800u

const val SBT_TOOLTIPS: UInt = 0x800u

const val STATUSCLASSNAMEW: String = "msctls_statusbar32"

const val STATUSCLASSNAMEA: String = "msctls_statusbar32"

const val STATUSCLASSNAME: String = "msctls_statusbar32"

const val SB_SETTEXTA: UInt = 0x401u

const val SB_SETTEXTW: UInt = 0x40bu

const val SB_GETTEXTA: UInt = 0x402u

const val SB_GETTEXTW: UInt = 0x40du

const val SB_GETTEXTLENGTHA: UInt = 0x403u

const val SB_GETTEXTLENGTHW: UInt = 0x40cu

const val SB_GETTEXT: UInt = 0x40du

const val SB_SETTEXT: UInt = 0x40bu

const val SB_GETTEXTLENGTH: UInt = 0x40cu

const val SB_SETPARTS: UInt = 0x404u

const val SB_GETPARTS: UInt = 0x406u

const val SB_GETBORDERS: UInt = 0x407u

const val SB_SETMINHEIGHT: UInt = 0x408u

const val SB_SIMPLE: UInt = 0x409u

const val SB_GETRECT: UInt = 0x40au

const val SB_ISSIMPLE: UInt = 0x40eu

const val SB_SETICON: UInt = 0x40fu

const val SB_SETTIPTEXTA: UInt = 0x410u

const val SB_SETTIPTEXTW: UInt = 0x411u

const val SB_GETTIPTEXTA: UInt = 0x412u

const val SB_GETTIPTEXTW: UInt = 0x413u

const val SB_GETICON: UInt = 0x414u

const val SB_SETUNICODEFORMAT: UInt = 0x2005u

const val SB_GETUNICODEFORMAT: UInt = 0x2006u

const val SBT_OWNERDRAW: UInt = 0x1000u

const val SBT_NOBORDERS: UInt = 0x100u

const val SBT_POPOUT: UInt = 0x200u

const val SBT_RTLREADING: UInt = 0x400u

const val SBT_NOTABPARSING: UInt = 0x800u

const val SB_SETBKCOLOR: UInt = 0x2001u

const val SBN_SIMPLEMODECHANGE: UInt = 0xfffffc90u

const val SB_SIMPLEID: UInt = 0xffu

const val TRACKBAR_CLASSA: String = "msctls_trackbar32"

const val TRACKBAR_CLASSW: String = "msctls_trackbar32"

const val TRACKBAR_CLASS: String = "msctls_trackbar32"

const val TBS_AUTOTICKS: UInt = 0x1u

const val TBS_VERT: UInt = 0x2u

const val TBS_HORZ: UInt = 0x0u

const val TBS_TOP: UInt = 0x4u

const val TBS_BOTTOM: UInt = 0x0u

const val TBS_LEFT: UInt = 0x4u

const val TBS_RIGHT: UInt = 0x0u

const val TBS_BOTH: UInt = 0x8u

const val TBS_NOTICKS: UInt = 0x10u

const val TBS_ENABLESELRANGE: UInt = 0x20u

const val TBS_FIXEDLENGTH: UInt = 0x40u

const val TBS_NOTHUMB: UInt = 0x80u

const val TBS_TOOLTIPS: UInt = 0x100u

const val TBS_REVERSED: UInt = 0x200u

const val TBS_DOWNISLEFT: UInt = 0x400u

const val TBS_NOTIFYBEFOREMOVE: UInt = 0x800u

const val TBS_TRANSPARENTBKGND: UInt = 0x1000u

const val TBM_GETRANGEMIN: UInt = 0x401u

const val TBM_GETRANGEMAX: UInt = 0x402u

const val TBM_GETTIC: UInt = 0x403u

const val TBM_SETTIC: UInt = 0x404u

const val TBM_SETPOS: UInt = 0x405u

const val TBM_SETRANGE: UInt = 0x406u

const val TBM_SETRANGEMIN: UInt = 0x407u

const val TBM_SETRANGEMAX: UInt = 0x408u

const val TBM_CLEARTICS: UInt = 0x409u

const val TBM_SETSEL: UInt = 0x40au

const val TBM_SETSELSTART: UInt = 0x40bu

const val TBM_SETSELEND: UInt = 0x40cu

const val TBM_GETPTICS: UInt = 0x40eu

const val TBM_GETTICPOS: UInt = 0x40fu

const val TBM_GETNUMTICS: UInt = 0x410u

const val TBM_GETSELSTART: UInt = 0x411u

const val TBM_GETSELEND: UInt = 0x412u

const val TBM_CLEARSEL: UInt = 0x413u

const val TBM_SETTICFREQ: UInt = 0x414u

const val TBM_SETPAGESIZE: UInt = 0x415u

const val TBM_GETPAGESIZE: UInt = 0x416u

const val TBM_SETLINESIZE: UInt = 0x417u

const val TBM_GETLINESIZE: UInt = 0x418u

const val TBM_GETTHUMBRECT: UInt = 0x419u

const val TBM_GETCHANNELRECT: UInt = 0x41au

const val TBM_SETTHUMBLENGTH: UInt = 0x41bu

const val TBM_GETTHUMBLENGTH: UInt = 0x41cu

const val TBM_SETTOOLTIPS: UInt = 0x41du

const val TBM_GETTOOLTIPS: UInt = 0x41eu

const val TBM_SETTIPSIDE: UInt = 0x41fu

const val TBTS_TOP: UInt = 0x0u

const val TBTS_LEFT: UInt = 0x1u

const val TBTS_BOTTOM: UInt = 0x2u

const val TBTS_RIGHT: UInt = 0x3u

const val TBM_SETBUDDY: UInt = 0x420u

const val TBM_GETBUDDY: UInt = 0x421u

const val TBM_SETPOSNOTIFY: UInt = 0x422u

const val TBM_SETUNICODEFORMAT: UInt = 0x2005u

const val TBM_GETUNICODEFORMAT: UInt = 0x2006u

const val TB_LINEUP: UInt = 0x0u

const val TB_LINEDOWN: UInt = 0x1u

const val TB_PAGEUP: UInt = 0x2u

const val TB_PAGEDOWN: UInt = 0x3u

const val TB_THUMBPOSITION: UInt = 0x4u

const val TB_THUMBTRACK: UInt = 0x5u

const val TB_TOP: UInt = 0x6u

const val TB_BOTTOM: UInt = 0x7u

const val TB_ENDTRACK: UInt = 0x8u

const val TBCD_TICS: UInt = 0x1u

const val TBCD_THUMB: UInt = 0x2u

const val TBCD_CHANNEL: UInt = 0x3u

const val TRBN_THUMBPOSCHANGING: UInt = 0xfffffa22u

const val DL_CURSORSET: UInt = 0x0u

const val DL_STOPCURSOR: UInt = 0x1u

const val DL_COPYCURSOR: UInt = 0x2u

const val DL_MOVECURSOR: UInt = 0x3u

const val DRAGLISTMSGSTRING: String = "commctrl_DragListMsg"

const val UPDOWN_CLASSA: String = "msctls_updown32"

const val UPDOWN_CLASSW: String = "msctls_updown32"

const val UPDOWN_CLASS: String = "msctls_updown32"

const val UD_MAXVAL: UInt = 0x7fffu

const val UDS_WRAP: UInt = 0x1u

const val UDS_SETBUDDYINT: UInt = 0x2u

const val UDS_ALIGNRIGHT: UInt = 0x4u

const val UDS_ALIGNLEFT: UInt = 0x8u

const val UDS_AUTOBUDDY: UInt = 0x10u

const val UDS_ARROWKEYS: UInt = 0x20u

const val UDS_HORZ: UInt = 0x40u

const val UDS_NOTHOUSANDS: UInt = 0x80u

const val UDS_HOTTRACK: UInt = 0x100u

const val UDM_SETRANGE: UInt = 0x465u

const val UDM_GETRANGE: UInt = 0x466u

const val UDM_SETPOS: UInt = 0x467u

const val UDM_GETPOS: UInt = 0x468u

const val UDM_SETBUDDY: UInt = 0x469u

const val UDM_GETBUDDY: UInt = 0x46au

const val UDM_SETACCEL: UInt = 0x46bu

const val UDM_GETACCEL: UInt = 0x46cu

const val UDM_SETBASE: UInt = 0x46du

const val UDM_GETBASE: UInt = 0x46eu

const val UDM_SETRANGE32: UInt = 0x46fu

const val UDM_GETRANGE32: UInt = 0x470u

const val UDM_SETUNICODEFORMAT: UInt = 0x2005u

const val UDM_GETUNICODEFORMAT: UInt = 0x2006u

const val UDM_SETPOS32: UInt = 0x471u

const val UDM_GETPOS32: UInt = 0x472u

const val UDN_DELTAPOS: UInt = 0xfffffd2eu

const val PROGRESS_CLASSA: String = "msctls_progress32"

const val PROGRESS_CLASSW: String = "msctls_progress32"

const val PROGRESS_CLASS: String = "msctls_progress32"

const val PBS_SMOOTH: UInt = 0x1u

const val PBS_VERTICAL: UInt = 0x4u

const val PBM_SETRANGE: UInt = 0x401u

const val PBM_SETPOS: UInt = 0x402u

const val PBM_DELTAPOS: UInt = 0x403u

const val PBM_SETSTEP: UInt = 0x404u

const val PBM_STEPIT: UInt = 0x405u

const val PBM_SETRANGE32: UInt = 0x406u

const val PBM_GETRANGE: UInt = 0x407u

const val PBM_GETPOS: UInt = 0x408u

const val PBM_SETBARCOLOR: UInt = 0x409u

const val PBM_SETBKCOLOR: UInt = 0x2001u

const val PBS_MARQUEE: UInt = 0x8u

const val PBM_SETMARQUEE: UInt = 0x40au

const val PBS_SMOOTHREVERSE: UInt = 0x10u

const val PBM_GETSTEP: UInt = 0x40du

const val PBM_GETBKCOLOR: UInt = 0x40eu

const val PBM_GETBARCOLOR: UInt = 0x40fu

const val PBM_SETSTATE: UInt = 0x410u

const val PBM_GETSTATE: UInt = 0x411u

const val PBST_NORMAL: UInt = 0x1u

const val PBST_ERROR: UInt = 0x2u

const val PBST_PAUSED: UInt = 0x3u

const val HOTKEYF_SHIFT: UInt = 0x1u

const val HOTKEYF_CONTROL: UInt = 0x2u

const val HOTKEYF_ALT: UInt = 0x4u

const val HKCOMB_NONE: UInt = 0x1u

const val HKCOMB_S: UInt = 0x2u

const val HKCOMB_C: UInt = 0x4u

const val HKCOMB_A: UInt = 0x8u

const val HKCOMB_SC: UInt = 0x10u

const val HKCOMB_SA: UInt = 0x20u

const val HKCOMB_CA: UInt = 0x40u

const val HKCOMB_SCA: UInt = 0x80u

const val HKM_SETHOTKEY: UInt = 0x401u

const val HKM_GETHOTKEY: UInt = 0x402u

const val HKM_SETRULES: UInt = 0x403u

const val HOTKEY_CLASSA: String = "msctls_hotkey32"

const val HOTKEY_CLASSW: String = "msctls_hotkey32"

const val HOTKEY_CLASS: String = "msctls_hotkey32"

const val CCS_TOP: Int = 1

const val CCS_NOMOVEY: Int = 2

const val CCS_BOTTOM: Int = 3

const val CCS_NORESIZE: Int = 4

const val CCS_NOPARENTALIGN: Int = 8

const val CCS_ADJUSTABLE: Int = 32

const val CCS_NODIVIDER: Int = 64

const val CCS_VERT: Int = 128

const val INVALID_LINK_INDEX: Int = -1

const val MAX_LINKID_TEXT: UInt = 0x30u

const val WC_LINK: String = "SysLink"

const val LWS_TRANSPARENT: UInt = 0x1u

const val LWS_IGNORERETURN: UInt = 0x2u

const val LWS_NOPREFIX: UInt = 0x4u

const val LWS_USEVISUALSTYLE: UInt = 0x8u

const val LWS_USECUSTOMTEXT: UInt = 0x10u

const val LWS_RIGHT: UInt = 0x20u

const val LM_HITTEST: UInt = 0x700u

const val LM_GETIDEALHEIGHT: UInt = 0x701u

const val LM_SETITEM: UInt = 0x702u

const val LM_GETITEM: UInt = 0x703u

const val LM_GETIDEALSIZE: UInt = 0x701u

const val WC_LISTVIEWA: String = "SysListView32"

const val WC_LISTVIEWW: String = "SysListView32"

const val WC_LISTVIEW: String = "SysListView32"

const val LVS_ICON: UInt = 0x0u

const val LVS_REPORT: UInt = 0x1u

const val LVS_SMALLICON: UInt = 0x2u

const val LVS_LIST: UInt = 0x3u

const val LVS_TYPEMASK: UInt = 0x3u

const val LVS_SINGLESEL: UInt = 0x4u

const val LVS_SHOWSELALWAYS: UInt = 0x8u

const val LVS_SORTASCENDING: UInt = 0x10u

const val LVS_SORTDESCENDING: UInt = 0x20u

const val LVS_SHAREIMAGELISTS: UInt = 0x40u

const val LVS_NOLABELWRAP: UInt = 0x80u

const val LVS_AUTOARRANGE: UInt = 0x100u

const val LVS_EDITLABELS: UInt = 0x200u

const val LVS_OWNERDATA: UInt = 0x1000u

const val LVS_NOSCROLL: UInt = 0x2000u

const val LVS_TYPESTYLEMASK: UInt = 0xfc00u

const val LVS_ALIGNTOP: UInt = 0x0u

const val LVS_ALIGNLEFT: UInt = 0x800u

const val LVS_ALIGNMASK: UInt = 0xc00u

const val LVS_OWNERDRAWFIXED: UInt = 0x400u

const val LVS_NOCOLUMNHEADER: UInt = 0x4000u

const val LVS_NOSORTHEADER: UInt = 0x8000u

const val LVM_SETUNICODEFORMAT: UInt = 0x2005u

const val LVM_GETUNICODEFORMAT: UInt = 0x2006u

const val LVM_GETBKCOLOR: UInt = 0x1000u

const val LVM_SETBKCOLOR: UInt = 0x1001u

const val LVM_GETIMAGELIST: UInt = 0x1002u

const val LVSIL_NORMAL: UInt = 0x0u

const val LVSIL_SMALL: UInt = 0x1u

const val LVSIL_STATE: UInt = 0x2u

const val LVSIL_GROUPHEADER: UInt = 0x3u

const val LVM_SETIMAGELIST: UInt = 0x1003u

const val LVM_GETITEMCOUNT: UInt = 0x1004u

const val I_INDENTCALLBACK: Int = -1

const val I_IMAGECALLBACK: Int = -1

const val I_IMAGENONE: Int = -2

const val LVM_GETITEMA: UInt = 0x1005u

const val LVM_GETITEMW: UInt = 0x104bu

const val LVM_GETITEM: UInt = 0x104bu

const val LVM_SETITEMA: UInt = 0x1006u

const val LVM_SETITEMW: UInt = 0x104cu

const val LVM_SETITEM: UInt = 0x104cu

const val LVM_INSERTITEMA: UInt = 0x1007u

const val LVM_INSERTITEMW: UInt = 0x104du

const val LVM_INSERTITEM: UInt = 0x104du

const val LVM_DELETEITEM: UInt = 0x1008u

const val LVM_DELETEALLITEMS: UInt = 0x1009u

const val LVM_GETCALLBACKMASK: UInt = 0x100au

const val LVM_SETCALLBACKMASK: UInt = 0x100bu

const val LVNI_ALL: UInt = 0x0u

const val LVNI_FOCUSED: UInt = 0x1u

const val LVNI_SELECTED: UInt = 0x2u

const val LVNI_CUT: UInt = 0x4u

const val LVNI_DROPHILITED: UInt = 0x8u

const val LVNI_VISIBLEORDER: UInt = 0x10u

const val LVNI_PREVIOUS: UInt = 0x20u

const val LVNI_VISIBLEONLY: UInt = 0x40u

const val LVNI_SAMEGROUPONLY: UInt = 0x80u

const val LVNI_ABOVE: UInt = 0x100u

const val LVNI_BELOW: UInt = 0x200u

const val LVNI_TOLEFT: UInt = 0x400u

const val LVNI_TORIGHT: UInt = 0x800u

const val LVM_GETNEXTITEM: UInt = 0x100cu

const val LVM_FINDITEMA: UInt = 0x100du

const val LVM_FINDITEMW: UInt = 0x1053u

const val LVM_FINDITEM: UInt = 0x1053u

const val LVIR_BOUNDS: UInt = 0x0u

const val LVIR_ICON: UInt = 0x1u

const val LVIR_LABEL: UInt = 0x2u

const val LVIR_SELECTBOUNDS: UInt = 0x3u

const val LVM_GETITEMRECT: UInt = 0x100eu

const val LVM_SETITEMPOSITION: UInt = 0x100fu

const val LVM_GETITEMPOSITION: UInt = 0x1010u

const val LVM_GETSTRINGWIDTHA: UInt = 0x1011u

const val LVM_GETSTRINGWIDTHW: UInt = 0x1057u

const val LVM_GETSTRINGWIDTH: UInt = 0x1057u

const val LVM_HITTEST: UInt = 0x1012u

const val LVM_ENSUREVISIBLE: UInt = 0x1013u

const val LVM_SCROLL: UInt = 0x1014u

const val LVM_REDRAWITEMS: UInt = 0x1015u

const val LVA_DEFAULT: UInt = 0x0u

const val LVA_ALIGNLEFT: UInt = 0x1u

const val LVA_ALIGNTOP: UInt = 0x2u

const val LVA_SNAPTOGRID: UInt = 0x5u

const val LVM_ARRANGE: UInt = 0x1016u

const val LVM_EDITLABELA: UInt = 0x1017u

const val LVM_EDITLABELW: UInt = 0x1076u

const val LVM_EDITLABEL: UInt = 0x1076u

const val LVM_GETEDITCONTROL: UInt = 0x1018u

const val LVM_GETCOLUMNA: UInt = 0x1019u

const val LVM_GETCOLUMNW: UInt = 0x105fu

const val LVM_GETCOLUMN: UInt = 0x105fu

const val LVM_SETCOLUMNA: UInt = 0x101au

const val LVM_SETCOLUMNW: UInt = 0x1060u

const val LVM_SETCOLUMN: UInt = 0x1060u

const val LVM_INSERTCOLUMNA: UInt = 0x101bu

const val LVM_INSERTCOLUMNW: UInt = 0x1061u

const val LVM_INSERTCOLUMN: UInt = 0x1061u

const val LVM_DELETECOLUMN: UInt = 0x101cu

const val LVM_GETCOLUMNWIDTH: UInt = 0x101du

const val LVSCW_AUTOSIZE: Int = -1

const val LVSCW_AUTOSIZE_USEHEADER: Int = -2

const val LVM_SETCOLUMNWIDTH: UInt = 0x101eu

const val LVM_GETHEADER: UInt = 0x101fu

const val LVM_CREATEDRAGIMAGE: UInt = 0x1021u

const val LVM_GETVIEWRECT: UInt = 0x1022u

const val LVM_GETTEXTCOLOR: UInt = 0x1023u

const val LVM_SETTEXTCOLOR: UInt = 0x1024u

const val LVM_GETTEXTBKCOLOR: UInt = 0x1025u

const val LVM_SETTEXTBKCOLOR: UInt = 0x1026u

const val LVM_GETTOPINDEX: UInt = 0x1027u

const val LVM_GETCOUNTPERPAGE: UInt = 0x1028u

const val LVM_GETORIGIN: UInt = 0x1029u

const val LVM_UPDATE: UInt = 0x102au

const val LVM_SETITEMSTATE: UInt = 0x102bu

const val LVM_GETITEMSTATE: UInt = 0x102cu

const val LVM_GETITEMTEXTA: UInt = 0x102du

const val LVM_GETITEMTEXTW: UInt = 0x1073u

const val LVM_GETITEMTEXT: UInt = 0x1073u

const val LVM_SETITEMTEXTA: UInt = 0x102eu

const val LVM_SETITEMTEXTW: UInt = 0x1074u

const val LVM_SETITEMTEXT: UInt = 0x1074u

const val LVSICF_NOINVALIDATEALL: UInt = 0x1u

const val LVSICF_NOSCROLL: UInt = 0x2u

const val LVM_SETITEMCOUNT: UInt = 0x102fu

const val LVM_SORTITEMS: UInt = 0x1030u

const val LVM_SETITEMPOSITION32: UInt = 0x1031u

const val LVM_GETSELECTEDCOUNT: UInt = 0x1032u

const val LVM_GETITEMSPACING: UInt = 0x1033u

const val LVM_GETISEARCHSTRINGA: UInt = 0x1034u

const val LVM_GETISEARCHSTRINGW: UInt = 0x1075u

const val LVM_GETISEARCHSTRING: UInt = 0x1075u

const val LVM_SETICONSPACING: UInt = 0x1035u

const val LVM_SETEXTENDEDLISTVIEWSTYLE: UInt = 0x1036u

const val LVM_GETEXTENDEDLISTVIEWSTYLE: UInt = 0x1037u

const val LVS_EX_GRIDLINES: UInt = 0x1u

const val LVS_EX_SUBITEMIMAGES: UInt = 0x2u

const val LVS_EX_CHECKBOXES: UInt = 0x4u

const val LVS_EX_TRACKSELECT: UInt = 0x8u

const val LVS_EX_HEADERDRAGDROP: UInt = 0x10u

const val LVS_EX_FULLROWSELECT: UInt = 0x20u

const val LVS_EX_ONECLICKACTIVATE: UInt = 0x40u

const val LVS_EX_TWOCLICKACTIVATE: UInt = 0x80u

const val LVS_EX_FLATSB: UInt = 0x100u

const val LVS_EX_REGIONAL: UInt = 0x200u

const val LVS_EX_INFOTIP: UInt = 0x400u

const val LVS_EX_UNDERLINEHOT: UInt = 0x800u

const val LVS_EX_UNDERLINECOLD: UInt = 0x1000u

const val LVS_EX_MULTIWORKAREAS: UInt = 0x2000u

const val LVS_EX_LABELTIP: UInt = 0x4000u

const val LVS_EX_BORDERSELECT: UInt = 0x8000u

const val LVS_EX_DOUBLEBUFFER: UInt = 0x10000u

const val LVS_EX_HIDELABELS: UInt = 0x20000u

const val LVS_EX_SINGLEROW: UInt = 0x40000u

const val LVS_EX_SNAPTOGRID: UInt = 0x80000u

const val LVS_EX_SIMPLESELECT: UInt = 0x100000u

const val LVS_EX_JUSTIFYCOLUMNS: UInt = 0x200000u

const val LVS_EX_TRANSPARENTBKGND: UInt = 0x400000u

const val LVS_EX_TRANSPARENTSHADOWTEXT: UInt = 0x800000u

const val LVS_EX_AUTOAUTOARRANGE: UInt = 0x1000000u

const val LVS_EX_HEADERINALLVIEWS: UInt = 0x2000000u

const val LVS_EX_AUTOCHECKSELECT: UInt = 0x8000000u

const val LVS_EX_AUTOSIZECOLUMNS: UInt = 0x10000000u

const val LVS_EX_COLUMNSNAPPOINTS: UInt = 0x40000000u

const val LVS_EX_COLUMNOVERFLOW: UInt = 0x80000000u

const val LVM_GETSUBITEMRECT: UInt = 0x1038u

const val LVM_SUBITEMHITTEST: UInt = 0x1039u

const val LVM_SETCOLUMNORDERARRAY: UInt = 0x103au

const val LVM_GETCOLUMNORDERARRAY: UInt = 0x103bu

const val LVM_SETHOTITEM: UInt = 0x103cu

const val LVM_GETHOTITEM: UInt = 0x103du

const val LVM_SETHOTCURSOR: UInt = 0x103eu

const val LVM_GETHOTCURSOR: UInt = 0x103fu

const val LVM_APPROXIMATEVIEWRECT: UInt = 0x1040u

const val LV_MAX_WORKAREAS: UInt = 0x10u

const val LVM_SETWORKAREAS: UInt = 0x1041u

const val LVM_GETWORKAREAS: UInt = 0x1046u

const val LVM_GETNUMBEROFWORKAREAS: UInt = 0x1049u

const val LVM_GETSELECTIONMARK: UInt = 0x1042u

const val LVM_SETSELECTIONMARK: UInt = 0x1043u

const val LVM_SETHOVERTIME: UInt = 0x1047u

const val LVM_GETHOVERTIME: UInt = 0x1048u

const val LVM_SETTOOLTIPS: UInt = 0x104au

const val LVM_GETTOOLTIPS: UInt = 0x104eu

const val LVM_SORTITEMSEX: UInt = 0x1051u

const val LVM_SETBKIMAGEA: UInt = 0x1044u

const val LVM_SETBKIMAGEW: UInt = 0x108au

const val LVM_GETBKIMAGEA: UInt = 0x1045u

const val LVM_GETBKIMAGEW: UInt = 0x108bu

const val LVM_SETSELECTEDCOLUMN: UInt = 0x108cu

const val LV_VIEW_ICON: UInt = 0x0u

const val LV_VIEW_DETAILS: UInt = 0x1u

const val LV_VIEW_SMALLICON: UInt = 0x2u

const val LV_VIEW_LIST: UInt = 0x3u

const val LV_VIEW_TILE: UInt = 0x4u

const val LV_VIEW_MAX: UInt = 0x4u

const val LVM_SETVIEW: UInt = 0x108eu

const val LVM_GETVIEW: UInt = 0x108fu

const val LVM_INSERTGROUP: UInt = 0x1091u

const val LVM_SETGROUPINFO: UInt = 0x1093u

const val LVM_GETGROUPINFO: UInt = 0x1095u

const val LVM_REMOVEGROUP: UInt = 0x1096u

const val LVM_MOVEGROUP: UInt = 0x1097u

const val LVM_GETGROUPCOUNT: UInt = 0x1098u

const val LVM_GETGROUPINFOBYINDEX: UInt = 0x1099u

const val LVM_MOVEITEMTOGROUP: UInt = 0x109au

const val LVGGR_GROUP: UInt = 0x0u

const val LVGGR_HEADER: UInt = 0x1u

const val LVGGR_LABEL: UInt = 0x2u

const val LVGGR_SUBSETLINK: UInt = 0x3u

const val LVM_GETGROUPRECT: UInt = 0x1062u

const val LVGMF_NONE: UInt = 0x0u

const val LVGMF_BORDERSIZE: UInt = 0x1u

const val LVGMF_BORDERCOLOR: UInt = 0x2u

const val LVGMF_TEXTCOLOR: UInt = 0x4u

const val LVM_SETGROUPMETRICS: UInt = 0x109bu

const val LVM_GETGROUPMETRICS: UInt = 0x109cu

const val LVM_ENABLEGROUPVIEW: UInt = 0x109du

const val LVM_SORTGROUPS: UInt = 0x109eu

const val LVM_INSERTGROUPSORTED: UInt = 0x109fu

const val LVM_REMOVEALLGROUPS: UInt = 0x10a0u

const val LVM_HASGROUP: UInt = 0x10a1u

const val LVM_GETGROUPSTATE: UInt = 0x105cu

const val LVM_GETFOCUSEDGROUP: UInt = 0x105du

const val LVTVIF_EXTENDED: UInt = 0x4u

const val LVM_SETTILEVIEWINFO: UInt = 0x10a2u

const val LVM_GETTILEVIEWINFO: UInt = 0x10a3u

const val LVM_SETTILEINFO: UInt = 0x10a4u

const val LVM_GETTILEINFO: UInt = 0x10a5u

const val LVIM_AFTER: UInt = 0x1u

const val LVM_SETINSERTMARK: UInt = 0x10a6u

const val LVM_GETINSERTMARK: UInt = 0x10a7u

const val LVM_INSERTMARKHITTEST: UInt = 0x10a8u

const val LVM_GETINSERTMARKRECT: UInt = 0x10a9u

const val LVM_SETINSERTMARKCOLOR: UInt = 0x10aau

const val LVM_GETINSERTMARKCOLOR: UInt = 0x10abu

const val LVM_SETINFOTIP: UInt = 0x10adu

const val LVM_GETSELECTEDCOLUMN: UInt = 0x10aeu

const val LVM_ISGROUPVIEWENABLED: UInt = 0x10afu

const val LVM_GETOUTLINECOLOR: UInt = 0x10b0u

const val LVM_SETOUTLINECOLOR: UInt = 0x10b1u

const val LVM_CANCELEDITLABEL: UInt = 0x10b3u

const val LVM_MAPINDEXTOID: UInt = 0x10b4u

const val LVM_MAPIDTOINDEX: UInt = 0x10b5u

const val LVM_ISITEMVISIBLE: UInt = 0x10b6u

const val LVM_GETEMPTYTEXT: UInt = 0x10ccu

const val LVM_GETFOOTERRECT: UInt = 0x10cdu

const val LVFF_ITEMCOUNT: UInt = 0x1u

const val LVM_GETFOOTERINFO: UInt = 0x10ceu

const val LVM_GETFOOTERITEMRECT: UInt = 0x10cfu

const val LVFIS_FOCUSED: UInt = 0x1u

const val LVM_GETFOOTERITEM: UInt = 0x10d0u

const val LVM_GETITEMINDEXRECT: UInt = 0x10d1u

const val LVM_SETITEMINDEXSTATE: UInt = 0x10d2u

const val LVM_GETNEXTITEMINDEX: UInt = 0x10d3u

const val LVM_SETBKIMAGE: UInt = 0x108au

const val LVM_GETBKIMAGE: UInt = 0x108bu

const val LVKF_ALT: UInt = 0x1u

const val LVKF_CONTROL: UInt = 0x2u

const val LVKF_SHIFT: UInt = 0x4u

const val LVCDRF_NOSELECT: UInt = 0x10000u

const val LVCDRF_NOGROUPFRAME: UInt = 0x20000u

const val LVN_ITEMCHANGING: UInt = 0xffffff9cu

const val LVN_ITEMCHANGED: UInt = 0xffffff9bu

const val LVN_INSERTITEM: UInt = 0xffffff9au

const val LVN_DELETEITEM: UInt = 0xffffff99u

const val LVN_DELETEALLITEMS: UInt = 0xffffff98u

const val LVN_BEGINLABELEDITA: UInt = 0xffffff97u

const val LVN_BEGINLABELEDITW: UInt = 0xffffff51u

const val LVN_ENDLABELEDITA: UInt = 0xffffff96u

const val LVN_ENDLABELEDITW: UInt = 0xffffff50u

const val LVN_COLUMNCLICK: UInt = 0xffffff94u

const val LVN_BEGINDRAG: UInt = 0xffffff93u

const val LVN_BEGINRDRAG: UInt = 0xffffff91u

const val LVN_ODCACHEHINT: UInt = 0xffffff8fu

const val LVN_ODFINDITEMA: UInt = 0xffffff68u

const val LVN_ODFINDITEMW: UInt = 0xffffff4du

const val LVN_ITEMACTIVATE: UInt = 0xffffff8eu

const val LVN_ODSTATECHANGED: UInt = 0xffffff8du

const val LVN_ODFINDITEM: UInt = 0xffffff4du

const val LVN_HOTTRACK: UInt = 0xffffff87u

const val LVN_GETDISPINFOA: UInt = 0xffffff6au

const val LVN_GETDISPINFOW: UInt = 0xffffff4fu

const val LVN_SETDISPINFOA: UInt = 0xffffff69u

const val LVN_SETDISPINFOW: UInt = 0xffffff4eu

const val LVN_BEGINLABELEDIT: UInt = 0xffffff51u

const val LVN_ENDLABELEDIT: UInt = 0xffffff50u

const val LVN_GETDISPINFO: UInt = 0xffffff4fu

const val LVN_SETDISPINFO: UInt = 0xffffff4eu

const val LVN_KEYDOWN: UInt = 0xffffff65u

const val LVN_MARQUEEBEGIN: UInt = 0xffffff64u

const val LVN_GETINFOTIPA: UInt = 0xffffff63u

const val LVN_GETINFOTIPW: UInt = 0xffffff62u

const val LVN_GETINFOTIP: UInt = 0xffffff62u

const val LVNSCH_DEFAULT: Int = -1

const val LVNSCH_ERROR: Int = -2

const val LVNSCH_IGNORE: Int = -3

const val LVN_INCREMENTALSEARCHA: UInt = 0xffffff5eu

const val LVN_INCREMENTALSEARCHW: UInt = 0xffffff5du

const val LVN_INCREMENTALSEARCH: UInt = 0xffffff5du

const val LVN_COLUMNDROPDOWN: UInt = 0xffffff5cu

const val LVN_COLUMNOVERFLOWCLICK: UInt = 0xffffff5au

const val LVN_BEGINSCROLL: UInt = 0xffffff4cu

const val LVN_ENDSCROLL: UInt = 0xffffff4bu

const val LVN_LINKCLICK: UInt = 0xffffff48u

const val LVN_GETEMPTYMARKUP: UInt = 0xffffff45u

const val WC_TREEVIEWA: String = "SysTreeView32"

const val WC_TREEVIEWW: String = "SysTreeView32"

const val WC_TREEVIEW: String = "SysTreeView32"

const val TVS_HASBUTTONS: UInt = 0x1u

const val TVS_HASLINES: UInt = 0x2u

const val TVS_LINESATROOT: UInt = 0x4u

const val TVS_EDITLABELS: UInt = 0x8u

const val TVS_DISABLEDRAGDROP: UInt = 0x10u

const val TVS_SHOWSELALWAYS: UInt = 0x20u

const val TVS_RTLREADING: UInt = 0x40u

const val TVS_NOTOOLTIPS: UInt = 0x80u

const val TVS_CHECKBOXES: UInt = 0x100u

const val TVS_TRACKSELECT: UInt = 0x200u

const val TVS_SINGLEEXPAND: UInt = 0x400u

const val TVS_INFOTIP: UInt = 0x800u

const val TVS_FULLROWSELECT: UInt = 0x1000u

const val TVS_NOSCROLL: UInt = 0x2000u

const val TVS_NONEVENHEIGHT: UInt = 0x4000u

const val TVS_NOHSCROLL: UInt = 0x8000u

const val TVS_EX_NOSINGLECOLLAPSE: UInt = 0x1u

const val TVS_EX_MULTISELECT: UInt = 0x2u

const val TVS_EX_DOUBLEBUFFER: UInt = 0x4u

const val TVS_EX_NOINDENTSTATE: UInt = 0x8u

const val TVS_EX_RICHTOOLTIP: UInt = 0x10u

const val TVS_EX_AUTOHSCROLL: UInt = 0x20u

const val TVS_EX_FADEINOUTEXPANDOS: UInt = 0x40u

const val TVS_EX_PARTIALCHECKBOXES: UInt = 0x80u

const val TVS_EX_EXCLUSIONCHECKBOXES: UInt = 0x100u

const val TVS_EX_DIMMEDCHECKBOXES: UInt = 0x200u

const val TVS_EX_DRAWIMAGEASYNC: UInt = 0x400u

const val TVM_INSERTITEMA: UInt = 0x1100u

const val TVM_INSERTITEMW: UInt = 0x1132u

const val TVM_INSERTITEM: UInt = 0x1132u

const val TVM_DELETEITEM: UInt = 0x1101u

const val TVM_EXPAND: UInt = 0x1102u

const val TVM_GETITEMRECT: UInt = 0x1104u

const val TVM_GETCOUNT: UInt = 0x1105u

const val TVM_GETINDENT: UInt = 0x1106u

const val TVM_SETINDENT: UInt = 0x1107u

const val TVM_GETIMAGELIST: UInt = 0x1108u

const val TVSIL_NORMAL: UInt = 0x0u

const val TVSIL_STATE: UInt = 0x2u

const val TVM_SETIMAGELIST: UInt = 0x1109u

const val TVM_GETNEXTITEM: UInt = 0x110au

const val TVGN_ROOT: UInt = 0x0u

const val TVGN_NEXT: UInt = 0x1u

const val TVGN_PREVIOUS: UInt = 0x2u

const val TVGN_PARENT: UInt = 0x3u

const val TVGN_CHILD: UInt = 0x4u

const val TVGN_FIRSTVISIBLE: UInt = 0x5u

const val TVGN_NEXTVISIBLE: UInt = 0x6u

const val TVGN_PREVIOUSVISIBLE: UInt = 0x7u

const val TVGN_DROPHILITE: UInt = 0x8u

const val TVGN_CARET: UInt = 0x9u

const val TVGN_LASTVISIBLE: UInt = 0xau

const val TVGN_NEXTSELECTED: UInt = 0xbu

const val TVSI_NOSINGLEEXPAND: UInt = 0x8000u

const val TVM_SELECTITEM: UInt = 0x110bu

const val TVM_GETITEMA: UInt = 0x110cu

const val TVM_GETITEMW: UInt = 0x113eu

const val TVM_GETITEM: UInt = 0x113eu

const val TVM_SETITEMA: UInt = 0x110du

const val TVM_SETITEMW: UInt = 0x113fu

const val TVM_SETITEM: UInt = 0x113fu

const val TVM_EDITLABELA: UInt = 0x110eu

const val TVM_EDITLABELW: UInt = 0x1141u

const val TVM_EDITLABEL: UInt = 0x1141u

const val TVM_GETEDITCONTROL: UInt = 0x110fu

const val TVM_GETVISIBLECOUNT: UInt = 0x1110u

const val TVM_HITTEST: UInt = 0x1111u

const val TVM_CREATEDRAGIMAGE: UInt = 0x1112u

const val TVM_SORTCHILDREN: UInt = 0x1113u

const val TVM_ENSUREVISIBLE: UInt = 0x1114u

const val TVM_SORTCHILDRENCB: UInt = 0x1115u

const val TVM_ENDEDITLABELNOW: UInt = 0x1116u

const val TVM_GETISEARCHSTRINGA: UInt = 0x1117u

const val TVM_GETISEARCHSTRINGW: UInt = 0x1140u

const val TVM_GETISEARCHSTRING: UInt = 0x1140u

const val TVM_SETTOOLTIPS: UInt = 0x1118u

const val TVM_GETTOOLTIPS: UInt = 0x1119u

const val TVM_SETINSERTMARK: UInt = 0x111au

const val TVM_SETUNICODEFORMAT: UInt = 0x2005u

const val TVM_GETUNICODEFORMAT: UInt = 0x2006u

const val TVM_SETITEMHEIGHT: UInt = 0x111bu

const val TVM_GETITEMHEIGHT: UInt = 0x111cu

const val TVM_SETBKCOLOR: UInt = 0x111du

const val TVM_SETTEXTCOLOR: UInt = 0x111eu

const val TVM_GETBKCOLOR: UInt = 0x111fu

const val TVM_GETTEXTCOLOR: UInt = 0x1120u

const val TVM_SETSCROLLTIME: UInt = 0x1121u

const val TVM_GETSCROLLTIME: UInt = 0x1122u

const val TVM_SETINSERTMARKCOLOR: UInt = 0x1125u

const val TVM_GETINSERTMARKCOLOR: UInt = 0x1126u

const val TVM_SETBORDER: UInt = 0x1123u

const val TVSBF_XBORDER: UInt = 0x1u

const val TVSBF_YBORDER: UInt = 0x2u

const val TVM_GETITEMSTATE: UInt = 0x1127u

const val TVM_SETLINECOLOR: UInt = 0x1128u

const val TVM_GETLINECOLOR: UInt = 0x1129u

const val TVM_MAPACCIDTOHTREEITEM: UInt = 0x112au

const val TVM_MAPHTREEITEMTOACCID: UInt = 0x112bu

const val TVM_SETEXTENDEDSTYLE: UInt = 0x112cu

const val TVM_GETEXTENDEDSTYLE: UInt = 0x112du

const val TVM_SETAUTOSCROLLINFO: UInt = 0x113bu

const val TVM_SETHOT: UInt = 0x113au

const val TVM_GETSELECTEDCOUNT: UInt = 0x1146u

const val TVM_SHOWINFOTIP: UInt = 0x1147u

const val TVM_GETITEMPARTRECT: UInt = 0x1148u

const val TVN_SELCHANGINGA: UInt = 0xfffffe6fu

const val TVN_SELCHANGINGW: UInt = 0xfffffe3eu

const val TVN_SELCHANGEDA: UInt = 0xfffffe6eu

const val TVN_SELCHANGEDW: UInt = 0xfffffe3du

const val TVN_GETDISPINFOA: UInt = 0xfffffe6du

const val TVN_GETDISPINFOW: UInt = 0xfffffe3cu

const val TVN_SETDISPINFOA: UInt = 0xfffffe6cu

const val TVN_SETDISPINFOW: UInt = 0xfffffe3bu

const val TVN_ITEMEXPANDINGA: UInt = 0xfffffe6bu

const val TVN_ITEMEXPANDINGW: UInt = 0xfffffe3au

const val TVN_ITEMEXPANDEDA: UInt = 0xfffffe6au

const val TVN_ITEMEXPANDEDW: UInt = 0xfffffe39u

const val TVN_BEGINDRAGA: UInt = 0xfffffe69u

const val TVN_BEGINDRAGW: UInt = 0xfffffe38u

const val TVN_BEGINRDRAGA: UInt = 0xfffffe68u

const val TVN_BEGINRDRAGW: UInt = 0xfffffe37u

const val TVN_DELETEITEMA: UInt = 0xfffffe67u

const val TVN_DELETEITEMW: UInt = 0xfffffe36u

const val TVN_BEGINLABELEDITA: UInt = 0xfffffe66u

const val TVN_BEGINLABELEDITW: UInt = 0xfffffe35u

const val TVN_ENDLABELEDITA: UInt = 0xfffffe65u

const val TVN_ENDLABELEDITW: UInt = 0xfffffe34u

const val TVN_KEYDOWN: UInt = 0xfffffe64u

const val TVN_GETINFOTIPA: UInt = 0xfffffe63u

const val TVN_GETINFOTIPW: UInt = 0xfffffe62u

const val TVN_SINGLEEXPAND: UInt = 0xfffffe61u

const val TVNRET_DEFAULT: UInt = 0x0u

const val TVNRET_SKIPOLD: UInt = 0x1u

const val TVNRET_SKIPNEW: UInt = 0x2u

const val TVN_ITEMCHANGINGA: UInt = 0xfffffe60u

const val TVN_ITEMCHANGINGW: UInt = 0xfffffe5fu

const val TVN_ITEMCHANGEDA: UInt = 0xfffffe5eu

const val TVN_ITEMCHANGEDW: UInt = 0xfffffe5du

const val TVN_ASYNCDRAW: UInt = 0xfffffe5cu

const val TVN_SELCHANGING: UInt = 0xfffffe3eu

const val TVN_SELCHANGED: UInt = 0xfffffe3du

const val TVN_GETDISPINFO: UInt = 0xfffffe3cu

const val TVN_SETDISPINFO: UInt = 0xfffffe3bu

const val TVN_ITEMEXPANDING: UInt = 0xfffffe3au

const val TVN_ITEMEXPANDED: UInt = 0xfffffe39u

const val TVN_BEGINDRAG: UInt = 0xfffffe38u

const val TVN_BEGINRDRAG: UInt = 0xfffffe37u

const val TVN_DELETEITEM: UInt = 0xfffffe36u

const val TVN_BEGINLABELEDIT: UInt = 0xfffffe35u

const val TVN_ENDLABELEDIT: UInt = 0xfffffe34u

const val TVN_GETINFOTIP: UInt = 0xfffffe62u

const val TVCDRF_NOIMAGES: UInt = 0x10000u

const val TVN_ITEMCHANGING: UInt = 0xfffffe5fu

const val TVN_ITEMCHANGED: UInt = 0xfffffe5du

const val WC_COMBOBOXEXW: String = "ComboBoxEx32"

const val WC_COMBOBOXEXA: String = "ComboBoxEx32"

const val WC_COMBOBOXEX: String = "ComboBoxEx32"

const val CBEM_INSERTITEMA: UInt = 0x401u

const val CBEM_SETIMAGELIST: UInt = 0x402u

const val CBEM_GETIMAGELIST: UInt = 0x403u

const val CBEM_GETITEMA: UInt = 0x404u

const val CBEM_SETITEMA: UInt = 0x405u

const val CBEM_GETCOMBOCONTROL: UInt = 0x406u

const val CBEM_GETEDITCONTROL: UInt = 0x407u

const val CBEM_SETEXSTYLE: UInt = 0x408u

const val CBEM_SETEXTENDEDSTYLE: UInt = 0x40eu

const val CBEM_GETEXSTYLE: UInt = 0x409u

const val CBEM_GETEXTENDEDSTYLE: UInt = 0x409u

const val CBEM_SETUNICODEFORMAT: UInt = 0x2005u

const val CBEM_GETUNICODEFORMAT: UInt = 0x2006u

const val CBEM_HASEDITCHANGED: UInt = 0x40au

const val CBEM_INSERTITEMW: UInt = 0x40bu

const val CBEM_SETITEMW: UInt = 0x40cu

const val CBEM_GETITEMW: UInt = 0x40du

const val CBEM_INSERTITEM: UInt = 0x40bu

const val CBEM_SETITEM: UInt = 0x40cu

const val CBEM_GETITEM: UInt = 0x40du

const val CBEM_SETWINDOWTHEME: UInt = 0x200bu

const val CBES_EX_NOEDITIMAGE: UInt = 0x1u

const val CBES_EX_NOEDITIMAGEINDENT: UInt = 0x2u

const val CBES_EX_PATHWORDBREAKPROC: UInt = 0x4u

const val CBES_EX_NOSIZELIMIT: UInt = 0x8u

const val CBES_EX_CASESENSITIVE: UInt = 0x10u

const val CBES_EX_TEXTENDELLIPSIS: UInt = 0x20u

const val CBEN_GETDISPINFOA: UInt = 0xfffffce0u

const val CBEN_INSERTITEM: UInt = 0xfffffcdfu

const val CBEN_DELETEITEM: UInt = 0xfffffcdeu

const val CBEN_BEGINEDIT: UInt = 0xfffffcdcu

const val CBEN_ENDEDITA: UInt = 0xfffffcdbu

const val CBEN_ENDEDITW: UInt = 0xfffffcdau

const val CBEN_GETDISPINFOW: UInt = 0xfffffcd9u

const val CBEN_DRAGBEGINA: UInt = 0xfffffcd8u

const val CBEN_DRAGBEGINW: UInt = 0xfffffcd7u

const val CBEN_DRAGBEGIN: UInt = 0xfffffcd7u

const val CBEN_ENDEDIT: UInt = 0xfffffcdau

const val CBENF_KILLFOCUS: UInt = 0x1u

const val CBENF_RETURN: UInt = 0x2u

const val CBENF_ESCAPE: UInt = 0x3u

const val CBENF_DROPDOWN: UInt = 0x4u

const val CBEMAXSTRLEN: UInt = 0x104u

const val WC_TABCONTROLA: String = "SysTabControl32"

const val WC_TABCONTROLW: String = "SysTabControl32"

const val WC_TABCONTROL: String = "SysTabControl32"

const val TCS_SCROLLOPPOSITE: UInt = 0x1u

const val TCS_BOTTOM: UInt = 0x2u

const val TCS_RIGHT: UInt = 0x2u

const val TCS_MULTISELECT: UInt = 0x4u

const val TCS_FLATBUTTONS: UInt = 0x8u

const val TCS_FORCEICONLEFT: UInt = 0x10u

const val TCS_FORCELABELLEFT: UInt = 0x20u

const val TCS_HOTTRACK: UInt = 0x40u

const val TCS_VERTICAL: UInt = 0x80u

const val TCS_TABS: UInt = 0x0u

const val TCS_BUTTONS: UInt = 0x100u

const val TCS_SINGLELINE: UInt = 0x0u

const val TCS_MULTILINE: UInt = 0x200u

const val TCS_RIGHTJUSTIFY: UInt = 0x0u

const val TCS_FIXEDWIDTH: UInt = 0x400u

const val TCS_RAGGEDRIGHT: UInt = 0x800u

const val TCS_FOCUSONBUTTONDOWN: UInt = 0x1000u

const val TCS_OWNERDRAWFIXED: UInt = 0x2000u

const val TCS_TOOLTIPS: UInt = 0x4000u

const val TCS_FOCUSNEVER: UInt = 0x8000u

const val TCS_EX_FLATSEPARATORS: UInt = 0x1u

const val TCS_EX_REGISTERDROP: UInt = 0x2u

const val TCM_GETIMAGELIST: UInt = 0x1302u

const val TCM_SETIMAGELIST: UInt = 0x1303u

const val TCM_GETITEMCOUNT: UInt = 0x1304u

const val TCM_GETITEMA: UInt = 0x1305u

const val TCM_GETITEMW: UInt = 0x133cu

const val TCM_GETITEM: UInt = 0x133cu

const val TCM_SETITEMA: UInt = 0x1306u

const val TCM_SETITEMW: UInt = 0x133du

const val TCM_SETITEM: UInt = 0x133du

const val TCM_INSERTITEMA: UInt = 0x1307u

const val TCM_INSERTITEMW: UInt = 0x133eu

const val TCM_INSERTITEM: UInt = 0x133eu

const val TCM_DELETEITEM: UInt = 0x1308u

const val TCM_DELETEALLITEMS: UInt = 0x1309u

const val TCM_GETITEMRECT: UInt = 0x130au

const val TCM_GETCURSEL: UInt = 0x130bu

const val TCM_SETCURSEL: UInt = 0x130cu

const val TCM_HITTEST: UInt = 0x130du

const val TCM_SETITEMEXTRA: UInt = 0x130eu

const val TCM_ADJUSTRECT: UInt = 0x1328u

const val TCM_SETITEMSIZE: UInt = 0x1329u

const val TCM_REMOVEIMAGE: UInt = 0x132au

const val TCM_SETPADDING: UInt = 0x132bu

const val TCM_GETROWCOUNT: UInt = 0x132cu

const val TCM_GETTOOLTIPS: UInt = 0x132du

const val TCM_SETTOOLTIPS: UInt = 0x132eu

const val TCM_GETCURFOCUS: UInt = 0x132fu

const val TCM_SETCURFOCUS: UInt = 0x1330u

const val TCM_SETMINTABWIDTH: UInt = 0x1331u

const val TCM_DESELECTALL: UInt = 0x1332u

const val TCM_HIGHLIGHTITEM: UInt = 0x1333u

const val TCM_SETEXTENDEDSTYLE: UInt = 0x1334u

const val TCM_GETEXTENDEDSTYLE: UInt = 0x1335u

const val TCM_SETUNICODEFORMAT: UInt = 0x2005u

const val TCM_GETUNICODEFORMAT: UInt = 0x2006u

const val TCN_KEYDOWN: UInt = 0xfffffddau

const val TCN_SELCHANGE: UInt = 0xfffffdd9u

const val TCN_SELCHANGING: UInt = 0xfffffdd8u

const val TCN_GETOBJECT: UInt = 0xfffffdd7u

const val TCN_FOCUSCHANGE: UInt = 0xfffffdd6u

const val ANIMATE_CLASSW: String = "SysAnimate32"

const val ANIMATE_CLASSA: String = "SysAnimate32"

const val ANIMATE_CLASS: String = "SysAnimate32"

const val ACS_CENTER: UInt = 0x1u

const val ACS_TRANSPARENT: UInt = 0x2u

const val ACS_AUTOPLAY: UInt = 0x4u

const val ACS_TIMER: UInt = 0x8u

const val ACM_OPENA: UInt = 0x464u

const val ACM_OPENW: UInt = 0x467u

const val ACM_OPEN: UInt = 0x467u

const val ACM_PLAY: UInt = 0x465u

const val ACM_STOP: UInt = 0x466u

const val ACM_ISPLAYING: UInt = 0x468u

const val ACN_START: UInt = 0x1u

const val ACN_STOP: UInt = 0x2u

const val MONTHCAL_CLASSW: String = "SysMonthCal32"

const val MONTHCAL_CLASSA: String = "SysMonthCal32"

const val MONTHCAL_CLASS: String = "SysMonthCal32"

const val MCM_FIRST: UInt = 0x1000u

const val MCM_GETCURSEL: UInt = 0x1001u

const val MCM_SETCURSEL: UInt = 0x1002u

const val MCM_GETMAXSELCOUNT: UInt = 0x1003u

const val MCM_SETMAXSELCOUNT: UInt = 0x1004u

const val MCM_GETSELRANGE: UInt = 0x1005u

const val MCM_SETSELRANGE: UInt = 0x1006u

const val MCM_GETMONTHRANGE: UInt = 0x1007u

const val MCM_SETDAYSTATE: UInt = 0x1008u

const val MCM_GETMINREQRECT: UInt = 0x1009u

const val MCM_SETCOLOR: UInt = 0x100au

const val MCM_GETCOLOR: UInt = 0x100bu

const val MCSC_BACKGROUND: UInt = 0x0u

const val MCSC_TEXT: UInt = 0x1u

const val MCSC_TITLEBK: UInt = 0x2u

const val MCSC_TITLETEXT: UInt = 0x3u

const val MCSC_MONTHBK: UInt = 0x4u

const val MCSC_TRAILINGTEXT: UInt = 0x5u

const val MCM_SETTODAY: UInt = 0x100cu

const val MCM_GETTODAY: UInt = 0x100du

const val MCM_HITTEST: UInt = 0x100eu

const val MCM_SETFIRSTDAYOFWEEK: UInt = 0x100fu

const val MCM_GETFIRSTDAYOFWEEK: UInt = 0x1010u

const val MCM_GETRANGE: UInt = 0x1011u

const val MCM_SETRANGE: UInt = 0x1012u

const val MCM_GETMONTHDELTA: UInt = 0x1013u

const val MCM_SETMONTHDELTA: UInt = 0x1014u

const val MCM_GETMAXTODAYWIDTH: UInt = 0x1015u

const val MCM_SETUNICODEFORMAT: UInt = 0x2005u

const val MCM_GETUNICODEFORMAT: UInt = 0x2006u

const val MCM_GETCURRENTVIEW: UInt = 0x1016u

const val MCM_GETCALENDARCOUNT: UInt = 0x1017u

const val MCM_GETCALENDARGRIDINFO: UInt = 0x1018u

const val MCM_GETCALID: UInt = 0x101bu

const val MCM_SETCALID: UInt = 0x101cu

const val MCM_SIZERECTTOMIN: UInt = 0x101du

const val MCM_SETCALENDARBORDER: UInt = 0x101eu

const val MCM_GETCALENDARBORDER: UInt = 0x101fu

const val MCM_SETCURRENTVIEW: UInt = 0x1020u

const val MCN_SELCHANGE: UInt = 0xfffffd13u

const val MCN_GETDAYSTATE: UInt = 0xfffffd15u

const val MCN_SELECT: UInt = 0xfffffd16u

const val MCN_VIEWCHANGE: UInt = 0xfffffd12u

const val MCS_DAYSTATE: UInt = 0x1u

const val MCS_MULTISELECT: UInt = 0x2u

const val MCS_WEEKNUMBERS: UInt = 0x4u

const val MCS_NOTODAYCIRCLE: UInt = 0x8u

const val MCS_NOTODAY: UInt = 0x10u

const val MCS_NOTRAILINGDATES: UInt = 0x40u

const val MCS_SHORTDAYSOFWEEK: UInt = 0x80u

const val MCS_NOSELCHANGEONNAV: UInt = 0x100u

const val GMR_VISIBLE: UInt = 0x0u

const val GMR_DAYSTATE: UInt = 0x1u

const val DATETIMEPICK_CLASSW: String = "SysDateTimePick32"

const val DATETIMEPICK_CLASSA: String = "SysDateTimePick32"

const val DATETIMEPICK_CLASS: String = "SysDateTimePick32"

const val DTM_FIRST: UInt = 0x1000u

const val DTM_GETSYSTEMTIME: UInt = 0x1001u

const val DTM_SETSYSTEMTIME: UInt = 0x1002u

const val DTM_GETRANGE: UInt = 0x1003u

const val DTM_SETRANGE: UInt = 0x1004u

const val DTM_SETFORMATA: UInt = 0x1005u

const val DTM_SETFORMATW: UInt = 0x1032u

const val DTM_SETFORMAT: UInt = 0x1032u

const val DTM_SETMCCOLOR: UInt = 0x1006u

const val DTM_GETMCCOLOR: UInt = 0x1007u

const val DTM_GETMONTHCAL: UInt = 0x1008u

const val DTM_SETMCFONT: UInt = 0x1009u

const val DTM_GETMCFONT: UInt = 0x100au

const val DTM_SETMCSTYLE: UInt = 0x100bu

const val DTM_GETMCSTYLE: UInt = 0x100cu

const val DTM_CLOSEMONTHCAL: UInt = 0x100du

const val DTM_GETDATETIMEPICKERINFO: UInt = 0x100eu

const val DTM_GETIDEALSIZE: UInt = 0x100fu

const val DTS_UPDOWN: UInt = 0x1u

const val DTS_SHOWNONE: UInt = 0x2u

const val DTS_SHORTDATEFORMAT: UInt = 0x0u

const val DTS_LONGDATEFORMAT: UInt = 0x4u

const val DTS_SHORTDATECENTURYFORMAT: UInt = 0xcu

const val DTS_TIMEFORMAT: UInt = 0x9u

const val DTS_APPCANPARSE: UInt = 0x10u

const val DTS_RIGHTALIGN: UInt = 0x20u

const val DTN_DATETIMECHANGE: UInt = 0xfffffd09u

const val DTN_USERSTRINGA: UInt = 0xfffffd0au

const val DTN_USERSTRINGW: UInt = 0xfffffd17u

const val DTN_USERSTRING: UInt = 0xfffffd17u

const val DTN_WMKEYDOWNA: UInt = 0xfffffd0bu

const val DTN_WMKEYDOWNW: UInt = 0xfffffd18u

const val DTN_WMKEYDOWN: UInt = 0xfffffd18u

const val DTN_FORMATA: UInt = 0xfffffd0cu

const val DTN_FORMATW: UInt = 0xfffffd19u

const val DTN_FORMAT: UInt = 0xfffffd19u

const val DTN_FORMATQUERYA: UInt = 0xfffffd0du

const val DTN_FORMATQUERYW: UInt = 0xfffffd1au

const val DTN_FORMATQUERY: UInt = 0xfffffd1au

const val DTN_DROPDOWN: UInt = 0xfffffd0eu

const val DTN_CLOSEUP: UInt = 0xfffffd0fu

const val GDTR_MIN: UInt = 0x1u

const val GDTR_MAX: UInt = 0x2u

const val GDT_ERROR: Int = -1

const val IPM_CLEARADDRESS: UInt = 0x464u

const val IPM_SETADDRESS: UInt = 0x465u

const val IPM_GETADDRESS: UInt = 0x466u

const val IPM_SETRANGE: UInt = 0x467u

const val IPM_SETFOCUS: UInt = 0x468u

const val IPM_ISBLANK: UInt = 0x469u

const val WC_IPADDRESSW: String = "SysIPAddress32"

const val WC_IPADDRESSA: String = "SysIPAddress32"

const val WC_IPADDRESS: String = "SysIPAddress32"

const val IPN_FIELDCHANGED: UInt = 0xfffffca4u

const val WC_PAGESCROLLERW: String = "SysPager"

const val WC_PAGESCROLLERA: String = "SysPager"

const val WC_PAGESCROLLER: String = "SysPager"

const val PGS_VERT: UInt = 0x0u

const val PGS_HORZ: UInt = 0x1u

const val PGS_AUTOSCROLL: UInt = 0x2u

const val PGS_DRAGNDROP: UInt = 0x4u

const val PGF_INVISIBLE: UInt = 0x0u

const val PGF_NORMAL: UInt = 0x1u

const val PGF_GRAYED: UInt = 0x2u

const val PGF_DEPRESSED: UInt = 0x4u

const val PGF_HOT: UInt = 0x8u

const val PGB_TOPORLEFT: UInt = 0x0u

const val PGB_BOTTOMORRIGHT: UInt = 0x1u

const val PGM_SETCHILD: UInt = 0x1401u

const val PGM_RECALCSIZE: UInt = 0x1402u

const val PGM_FORWARDMOUSE: UInt = 0x1403u

const val PGM_SETBKCOLOR: UInt = 0x1404u

const val PGM_GETBKCOLOR: UInt = 0x1405u

const val PGM_SETBORDER: UInt = 0x1406u

const val PGM_GETBORDER: UInt = 0x1407u

const val PGM_SETPOS: UInt = 0x1408u

const val PGM_GETPOS: UInt = 0x1409u

const val PGM_SETBUTTONSIZE: UInt = 0x140au

const val PGM_GETBUTTONSIZE: UInt = 0x140bu

const val PGM_GETBUTTONSTATE: UInt = 0x140cu

const val PGM_GETDROPTARGET: UInt = 0x2004u

const val PGM_SETSCROLLINFO: UInt = 0x140du

const val PGN_SCROLL: UInt = 0xfffffc7bu

const val PGN_CALCSIZE: UInt = 0xfffffc7au

const val PGN_HOTITEMCHANGE: UInt = 0xfffffc79u

const val WC_NATIVEFONTCTLW: String = "NativeFontCtl"

const val WC_NATIVEFONTCTLA: String = "NativeFontCtl"

const val WC_NATIVEFONTCTL: String = "NativeFontCtl"

const val NFS_EDIT: UInt = 0x1u

const val NFS_STATIC: UInt = 0x2u

const val NFS_LISTCOMBO: UInt = 0x4u

const val NFS_BUTTON: UInt = 0x8u

const val NFS_ALL: UInt = 0x10u

const val NFS_USEFONTASSOC: UInt = 0x20u

const val WC_BUTTONA: String = "Button"

const val WC_BUTTONW: String = "Button"

const val WC_BUTTON: String = "Button"

const val BCM_GETIDEALSIZE: UInt = 0x1601u

const val BCM_SETIMAGELIST: UInt = 0x1602u

const val BCM_GETIMAGELIST: UInt = 0x1603u

const val BCM_SETTEXTMARGIN: UInt = 0x1604u

const val BCM_GETTEXTMARGIN: UInt = 0x1605u

const val BCN_HOTITEMCHANGE: UInt = 0xfffffb1fu

const val BST_HOT: UInt = 0x200u

const val BST_DROPDOWNPUSHED: UInt = 0x400u

const val BS_SPLITBUTTON: Int = 12

const val BS_DEFSPLITBUTTON: Int = 13

const val BS_COMMANDLINK: Int = 14

const val BS_DEFCOMMANDLINK: Int = 15

const val BCSIF_GLYPH: UInt = 0x1u

const val BCSIF_IMAGE: UInt = 0x2u

const val BCSIF_STYLE: UInt = 0x4u

const val BCSIF_SIZE: UInt = 0x8u

const val BCSS_NOSPLIT: UInt = 0x1u

const val BCSS_STRETCH: UInt = 0x2u

const val BCSS_ALIGNLEFT: UInt = 0x4u

const val BCSS_IMAGE: UInt = 0x8u

const val BCM_SETDROPDOWNSTATE: UInt = 0x1606u

const val BCM_SETSPLITINFO: UInt = 0x1607u

const val BCM_GETSPLITINFO: UInt = 0x1608u

const val BCM_SETNOTE: UInt = 0x1609u

const val BCM_GETNOTE: UInt = 0x160au

const val BCM_GETNOTELENGTH: UInt = 0x160bu

const val BCM_SETSHIELD: UInt = 0x160cu

const val BCN_DROPDOWN: UInt = 0xfffffb20u

const val WC_STATICA: String = "Static"

const val WC_STATICW: String = "Static"

const val WC_STATIC: String = "Static"

const val WC_EDITA: String = "Edit"

const val WC_EDITW: String = "Edit"

const val WC_EDIT: String = "Edit"

const val ES_EX_ALLOWEOL_CR: Int = 1

const val ES_EX_ALLOWEOL_LF: Int = 2

const val ES_EX_CONVERT_EOL_ON_PASTE: Int = 4

const val ES_EX_ZOOMABLE: Int = 16

const val EM_SETCUEBANNER: UInt = 0x1501u

const val EM_GETCUEBANNER: UInt = 0x1502u

const val EM_SHOWBALLOONTIP: UInt = 0x1503u

const val EM_HIDEBALLOONTIP: UInt = 0x1504u

const val EM_SETHILITE: UInt = 0x1505u

const val EM_GETHILITE: UInt = 0x1506u

const val EM_NOSETFOCUS: UInt = 0x1507u

const val EM_TAKEFOCUS: UInt = 0x1508u

const val EM_SETEXTENDEDSTYLE: UInt = 0x150au

const val EM_GETEXTENDEDSTYLE: UInt = 0x150bu

const val EM_SETENDOFLINE: UInt = 0x150cu

const val EM_GETENDOFLINE: UInt = 0x150du

const val EM_ENABLESEARCHWEB: UInt = 0x150eu

const val EM_SEARCHWEB: UInt = 0x150fu

const val EM_SETCARETINDEX: UInt = 0x1511u

const val EM_GETCARETINDEX: UInt = 0x1512u

const val EM_FILELINEFROMCHAR: UInt = 0x1513u

const val EM_FILELINEINDEX: UInt = 0x1514u

const val EM_FILELINELENGTH: UInt = 0x1515u

const val EM_GETFILELINE: UInt = 0x1516u

const val EM_GETFILELINECOUNT: UInt = 0x1517u

const val EN_SEARCHWEB: UInt = 0xfffffa10u

const val WC_LISTBOXA: String = "ListBox"

const val WC_LISTBOXW: String = "ListBox"

const val WC_LISTBOX: String = "ListBox"

const val WC_COMBOBOXA: String = "ComboBox"

const val WC_COMBOBOXW: String = "ComboBox"

const val WC_COMBOBOX: String = "ComboBox"

const val CB_SETMINVISIBLE: UInt = 0x1701u

const val CB_GETMINVISIBLE: UInt = 0x1702u

const val CB_SETCUEBANNER: UInt = 0x1703u

const val CB_GETCUEBANNER: UInt = 0x1704u

const val WC_SCROLLBARA: String = "ScrollBar"

const val WC_SCROLLBARW: String = "ScrollBar"

const val WC_SCROLLBAR: String = "ScrollBar"

val TD_WARNING_ICON: COpaquePointer? get() = (65535L).toCPointer()

val TD_ERROR_ICON: COpaquePointer? get() = (65534L).toCPointer()

val TD_INFORMATION_ICON: COpaquePointer? get() = (65533L).toCPointer()

val TD_SHIELD_ICON: COpaquePointer? get() = (65532L).toCPointer()

const val WM_MOUSEHOVER: UInt = 0x2a1u

const val WM_MOUSELEAVE: UInt = 0x2a3u

const val HOVER_DEFAULT: UInt = 0xffffffffu

const val WSB_PROP_MASK: Int = 4095

const val FSB_FLAT_MODE: UInt = 0x2u

const val FSB_ENCARTA_MODE: UInt = 0x1u

const val FSB_REGULAR_MODE: UInt = 0x0u

const val ILDRF_IMAGELOWQUALITY: UInt = 0x1u

const val ILDRF_OVERLAYLOWQUALITY: UInt = 0x10u

const val ILR_DEFAULT: UInt = 0x0u

const val ILR_HORIZONTAL_LEFT: UInt = 0x0u

const val ILR_HORIZONTAL_CENTER: UInt = 0x1u

const val ILR_HORIZONTAL_RIGHT: UInt = 0x2u

const val ILR_VERTICAL_TOP: UInt = 0x0u

const val ILR_VERTICAL_CENTER: UInt = 0x10u

const val ILR_VERTICAL_BOTTOM: UInt = 0x20u

const val ILR_SCALE_CLIP: UInt = 0x0u

const val ILR_SCALE_ASPECTRATIO: UInt = 0x100u

const val ILGOS_ALWAYS: UInt = 0x0u

const val ILGOS_FROMSTANDBY: UInt = 0x1u

const val ILFIP_ALWAYS: UInt = 0x0u

const val ILFIP_FROMSTANDBY: UInt = 0x1u

const val ILDI_PURGE: UInt = 0x1u

const val ILDI_STANDBY: UInt = 0x2u

const val ILDI_RESETACCESS: UInt = 0x4u

const val ILDI_QUERYACCESS: UInt = 0x8u

const val CCHCCCLASS: UInt = 0x20u

const val CCHCCDESC: UInt = 0x20u

const val CCHCCTEXT: UInt = 0x100u

const val CCF_NOTEXT: UInt = 0x1u

const val ctlFirst: UInt = 0x400u

const val ctlLast: UInt = 0x4ffu

const val psh1: UInt = 0x400u

const val psh2: UInt = 0x401u

const val psh3: UInt = 0x402u

const val psh4: UInt = 0x403u

const val psh5: UInt = 0x404u

const val psh6: UInt = 0x405u

const val psh7: UInt = 0x406u

const val psh8: UInt = 0x407u

const val psh9: UInt = 0x408u

const val psh10: UInt = 0x409u

const val psh11: UInt = 0x40au

const val psh12: UInt = 0x40bu

const val psh13: UInt = 0x40cu

const val psh14: UInt = 0x40du

const val psh15: UInt = 0x40eu

const val pshHelp: UInt = 0x40eu

const val psh16: UInt = 0x40fu

const val chx1: UInt = 0x410u

const val chx2: UInt = 0x411u

const val chx3: UInt = 0x412u

const val chx4: UInt = 0x413u

const val chx5: UInt = 0x414u

const val chx6: UInt = 0x415u

const val chx7: UInt = 0x416u

const val chx8: UInt = 0x417u

const val chx9: UInt = 0x418u

const val chx10: UInt = 0x419u

const val chx11: UInt = 0x41au

const val chx12: UInt = 0x41bu

const val chx13: UInt = 0x41cu

const val chx14: UInt = 0x41du

const val chx15: UInt = 0x41eu

const val chx16: UInt = 0x41fu

const val rad1: UInt = 0x420u

const val rad2: UInt = 0x421u

const val rad3: UInt = 0x422u

const val rad4: UInt = 0x423u

const val rad5: UInt = 0x424u

const val rad6: UInt = 0x425u

const val rad7: UInt = 0x426u

const val rad8: UInt = 0x427u

const val rad9: UInt = 0x428u

const val rad10: UInt = 0x429u

const val rad11: UInt = 0x42au

const val rad12: UInt = 0x42bu

const val rad13: UInt = 0x42cu

const val rad14: UInt = 0x42du

const val rad15: UInt = 0x42eu

const val rad16: UInt = 0x42fu

const val grp1: UInt = 0x430u

const val grp2: UInt = 0x431u

const val grp3: UInt = 0x432u

const val grp4: UInt = 0x433u

const val frm1: UInt = 0x434u

const val frm2: UInt = 0x435u

const val frm3: UInt = 0x436u

const val frm4: UInt = 0x437u

const val rct1: UInt = 0x438u

const val rct2: UInt = 0x439u

const val rct3: UInt = 0x43au

const val rct4: UInt = 0x43bu

const val ico1: UInt = 0x43cu

const val ico2: UInt = 0x43du

const val ico3: UInt = 0x43eu

const val ico4: UInt = 0x43fu

const val stc1: UInt = 0x440u

const val stc2: UInt = 0x441u

const val stc3: UInt = 0x442u

const val stc4: UInt = 0x443u

const val stc5: UInt = 0x444u

const val stc6: UInt = 0x445u

const val stc7: UInt = 0x446u

const val stc8: UInt = 0x447u

const val stc9: UInt = 0x448u

const val stc10: UInt = 0x449u

const val stc11: UInt = 0x44au

const val stc12: UInt = 0x44bu

const val stc13: UInt = 0x44cu

const val stc14: UInt = 0x44du

const val stc15: UInt = 0x44eu

const val stc16: UInt = 0x44fu

const val stc17: UInt = 0x450u

const val stc18: UInt = 0x451u

const val stc19: UInt = 0x452u

const val stc20: UInt = 0x453u

const val stc21: UInt = 0x454u

const val stc22: UInt = 0x455u

const val stc23: UInt = 0x456u

const val stc24: UInt = 0x457u

const val stc25: UInt = 0x458u

const val stc26: UInt = 0x459u

const val stc27: UInt = 0x45au

const val stc28: UInt = 0x45bu

const val stc29: UInt = 0x45cu

const val stc30: UInt = 0x45du

const val stc31: UInt = 0x45eu

const val stc32: UInt = 0x45fu

const val lst1: UInt = 0x460u

const val lst2: UInt = 0x461u

const val lst3: UInt = 0x462u

const val lst4: UInt = 0x463u

const val lst5: UInt = 0x464u

const val lst6: UInt = 0x465u

const val lst7: UInt = 0x466u

const val lst8: UInt = 0x467u

const val lst9: UInt = 0x468u

const val lst10: UInt = 0x469u

const val lst11: UInt = 0x46au

const val lst12: UInt = 0x46bu

const val lst13: UInt = 0x46cu

const val lst14: UInt = 0x46du

const val lst15: UInt = 0x46eu

const val lst16: UInt = 0x46fu

const val cmb1: UInt = 0x470u

const val cmb2: UInt = 0x471u

const val cmb3: UInt = 0x472u

const val cmb4: UInt = 0x473u

const val cmb5: UInt = 0x474u

const val cmb6: UInt = 0x475u

const val cmb7: UInt = 0x476u

const val cmb8: UInt = 0x477u

const val cmb9: UInt = 0x478u

const val cmb10: UInt = 0x479u

const val cmb11: UInt = 0x47au

const val cmb12: UInt = 0x47bu

const val cmb13: UInt = 0x47cu

const val cmb14: UInt = 0x47du

const val cmb15: UInt = 0x47eu

const val cmb16: UInt = 0x47fu

const val edt1: UInt = 0x480u

const val edt2: UInt = 0x481u

const val edt3: UInt = 0x482u

const val edt4: UInt = 0x483u

const val edt5: UInt = 0x484u

const val edt6: UInt = 0x485u

const val edt7: UInt = 0x486u

const val edt8: UInt = 0x487u

const val edt9: UInt = 0x488u

const val edt10: UInt = 0x489u

const val edt11: UInt = 0x48au

const val edt12: UInt = 0x48bu

const val edt13: UInt = 0x48cu

const val edt14: UInt = 0x48du

const val edt15: UInt = 0x48eu

const val edt16: UInt = 0x48fu

const val scr1: UInt = 0x490u

const val scr2: UInt = 0x491u

const val scr3: UInt = 0x492u

const val scr4: UInt = 0x493u

const val scr5: UInt = 0x494u

const val scr6: UInt = 0x495u

const val scr7: UInt = 0x496u

const val scr8: UInt = 0x497u

const val ctl1: UInt = 0x4a0u

const val FILEOPENORD: UInt = 0x600u

const val MULTIFILEOPENORD: UInt = 0x601u

const val PRINTDLGORD: UInt = 0x602u

const val PRNSETUPDLGORD: UInt = 0x603u

const val FINDDLGORD: UInt = 0x604u

const val REPLACEDLGORD: UInt = 0x605u

const val FONTDLGORD: UInt = 0x606u

const val FORMATDLGORD31: UInt = 0x607u

const val FORMATDLGORD30: UInt = 0x608u

const val RUNDLGORD: UInt = 0x609u

const val PAGESETUPDLGORD: UInt = 0x60au

const val NEWFILEOPENORD: UInt = 0x60bu

const val PRINTDLGEXORD: UInt = 0x60du

const val PAGESETUPDLGORDMOTIF: UInt = 0x60eu

const val COLORMGMTDLGORD: UInt = 0x60fu

const val NEWFILEOPENV2ORD: UInt = 0x610u

const val NEWFILEOPENV3ORD: UInt = 0x611u

const val NEWFORMATDLGWITHLINK: UInt = 0x637u

const val IDC_MANAGE_LINK: UInt = 0x638u

const val DA_LAST: UInt = 0x7fffffffu

const val DA_ERR: Int = -1

const val DSA_APPEND: UInt = 0x7fffffffu

const val DSA_ERR: Int = -1

const val DPAM_SORTED: UInt = 0x1u

const val DPAM_NORMAL: UInt = 0x2u

const val DPAM_UNION: UInt = 0x4u

const val DPAM_INTERSECT: UInt = 0x8u

const val DPAS_SORTED: UInt = 0x1u

const val DPAS_INSERTBEFORE: UInt = 0x2u

const val DPAS_INSERTAFTER: UInt = 0x4u

const val DPA_APPEND: UInt = 0x7fffffffu

const val DPA_ERR: Int = -1

const val MAXPROPPAGES: UInt = 0x64u

const val PSP_DEFAULT: UInt = 0x0u

const val PSP_DLGINDIRECT: UInt = 0x1u

const val PSP_USEHICON: UInt = 0x2u

const val PSP_USEICONID: UInt = 0x4u

const val PSP_USETITLE: UInt = 0x8u

const val PSP_RTLREADING: UInt = 0x10u

const val PSP_HASHELP: UInt = 0x20u

const val PSP_USEREFPARENT: UInt = 0x40u

const val PSP_USECALLBACK: UInt = 0x80u

const val PSP_PREMATURE: UInt = 0x400u

const val PSP_HIDEHEADER: UInt = 0x800u

const val PSP_USEHEADERTITLE: UInt = 0x1000u

const val PSP_USEHEADERSUBTITLE: UInt = 0x2000u

const val PSP_USEFUSIONCONTEXT: UInt = 0x4000u

const val PSH_DEFAULT: UInt = 0x0u

const val PSH_PROPTITLE: UInt = 0x1u

const val PSH_USEHICON: UInt = 0x2u

const val PSH_USEICONID: UInt = 0x4u

const val PSH_PROPSHEETPAGE: UInt = 0x8u

const val PSH_WIZARDHASFINISH: UInt = 0x10u

const val PSH_WIZARD: UInt = 0x20u

const val PSH_USEPSTARTPAGE: UInt = 0x40u

const val PSH_NOAPPLYNOW: UInt = 0x80u

const val PSH_USECALLBACK: UInt = 0x100u

const val PSH_HASHELP: UInt = 0x200u

const val PSH_MODELESS: UInt = 0x400u

const val PSH_RTLREADING: UInt = 0x800u

const val PSH_WIZARDCONTEXTHELP: UInt = 0x1000u

const val PSH_WIZARD97: UInt = 0x2000u

const val PSH_WATERMARK: UInt = 0x8000u

const val PSH_USEHBMWATERMARK: UInt = 0x10000u

const val PSH_USEHPLWATERMARK: UInt = 0x20000u

const val PSH_STRETCHWATERMARK: UInt = 0x40000u

const val PSH_HEADER: UInt = 0x80000u

const val PSH_USEHBMHEADER: UInt = 0x100000u

const val PSH_USEPAGELANG: UInt = 0x200000u

const val PSH_WIZARD_LITE: UInt = 0x400000u

const val PSH_NOCONTEXTHELP: UInt = 0x2000000u

const val PSH_AEROWIZARD: UInt = 0x4000u

const val PSH_RESIZABLE: UInt = 0x4000000u

const val PSH_HEADERBITMAP: UInt = 0x8000000u

const val PSH_NOMARGIN: UInt = 0x10000000u

const val PSCB_INITIALIZED: UInt = 0x1u

const val PSCB_PRECREATE: UInt = 0x2u

const val PSCB_BUTTONPRESSED: UInt = 0x3u

const val PSN_FIRST: UInt = 0xffffff38u

const val PSN_LAST: UInt = 0xfffffed5u

const val PSN_SETACTIVE: UInt = 0xffffff38u

const val PSN_KILLACTIVE: UInt = 0xffffff37u

const val PSN_APPLY: UInt = 0xffffff36u

const val PSN_RESET: UInt = 0xffffff35u

const val PSN_HELP: UInt = 0xffffff33u

const val PSN_WIZBACK: UInt = 0xffffff32u

const val PSN_WIZNEXT: UInt = 0xffffff31u

const val PSN_WIZFINISH: UInt = 0xffffff30u

const val PSN_QUERYCANCEL: UInt = 0xffffff2fu

const val PSN_GETOBJECT: UInt = 0xffffff2eu

const val PSN_TRANSLATEACCELERATOR: UInt = 0xffffff2cu

const val PSN_QUERYINITIALFOCUS: UInt = 0xffffff2bu

const val PSNRET_NOERROR: UInt = 0x0u

const val PSNRET_INVALID: UInt = 0x1u

const val PSNRET_INVALID_NOCHANGEPAGE: UInt = 0x2u

const val PSNRET_MESSAGEHANDLED: UInt = 0x3u

const val PSM_SETCURSEL: UInt = 0x465u

const val PSM_REMOVEPAGE: UInt = 0x466u

const val PSM_ADDPAGE: UInt = 0x467u

const val PSM_CHANGED: UInt = 0x468u

const val PSM_RESTARTWINDOWS: UInt = 0x469u

const val PSM_REBOOTSYSTEM: UInt = 0x46au

const val PSM_CANCELTOCLOSE: UInt = 0x46bu

const val PSM_QUERYSIBLINGS: UInt = 0x46cu

const val PSM_UNCHANGED: UInt = 0x46du

const val PSM_APPLY: UInt = 0x46eu

const val PSM_SETTITLEA: UInt = 0x46fu

const val PSM_SETTITLEW: UInt = 0x478u

const val PSM_SETTITLE: UInt = 0x478u

const val PSM_SETWIZBUTTONS: UInt = 0x470u

const val PSWIZB_BACK: UInt = 0x1u

const val PSWIZB_NEXT: UInt = 0x2u

const val PSWIZB_FINISH: UInt = 0x4u

const val PSWIZB_DISABLEDFINISH: UInt = 0x8u

const val PSWIZBF_ELEVATIONREQUIRED: UInt = 0x1u

const val PSWIZB_CANCEL: UInt = 0x10u

const val PSM_PRESSBUTTON: UInt = 0x471u

const val PSBTN_BACK: UInt = 0x0u

const val PSBTN_NEXT: UInt = 0x1u

const val PSBTN_FINISH: UInt = 0x2u

const val PSBTN_OK: UInt = 0x3u

const val PSBTN_APPLYNOW: UInt = 0x4u

const val PSBTN_CANCEL: UInt = 0x5u

const val PSBTN_HELP: UInt = 0x6u

const val PSBTN_MAX: UInt = 0x6u

const val PSM_SETCURSELID: UInt = 0x472u

const val PSM_SETFINISHTEXTA: UInt = 0x473u

const val PSM_SETFINISHTEXTW: UInt = 0x479u

const val PSM_SETFINISHTEXT: UInt = 0x479u

const val PSM_GETTABCONTROL: UInt = 0x474u

const val PSM_ISDIALOGMESSAGE: UInt = 0x475u

const val PSM_GETCURRENTPAGEHWND: UInt = 0x476u

const val PSM_INSERTPAGE: UInt = 0x477u

const val PSM_SETHEADERTITLEA: UInt = 0x47du

const val PSM_SETHEADERTITLEW: UInt = 0x47eu

const val PSM_SETHEADERTITLE: UInt = 0x47eu

const val PSM_SETHEADERSUBTITLEA: UInt = 0x47fu

const val PSM_SETHEADERSUBTITLEW: UInt = 0x480u

const val PSM_SETHEADERSUBTITLE: UInt = 0x480u

const val PSM_HWNDTOINDEX: UInt = 0x481u

const val PSM_INDEXTOHWND: UInt = 0x482u

const val PSM_PAGETOINDEX: UInt = 0x483u

const val PSM_INDEXTOPAGE: UInt = 0x484u

const val PSM_IDTOINDEX: UInt = 0x485u

const val PSM_INDEXTOID: UInt = 0x486u

const val PSM_GETRESULT: UInt = 0x487u

const val PSM_RECALCPAGESIZES: UInt = 0x488u

const val PSM_SETNEXTTEXTW: UInt = 0x489u

const val PSM_SETNEXTTEXT: UInt = 0x489u

const val PSWIZB_SHOW: UInt = 0x0u

const val PSWIZB_RESTORE: UInt = 0x1u

const val PSM_SHOWWIZBUTTONS: UInt = 0x48au

const val PSM_ENABLEWIZBUTTONS: UInt = 0x48bu

const val PSM_SETBUTTONTEXTW: UInt = 0x48cu

const val PSM_SETBUTTONTEXT: UInt = 0x48cu

const val ID_PSRESTARTWINDOWS: UInt = 0x2u

const val WIZ_CXDLG: UInt = 0x114u

const val WIZ_CYDLG: UInt = 0x8cu

const val WIZ_CXBMP: UInt = 0x50u

const val WIZ_BODYX: UInt = 0x5cu

const val WIZ_BODYCX: UInt = 0xb8u

const val PROP_SM_CXDLG: UInt = 0xd4u

const val PROP_SM_CYDLG: UInt = 0xbcu

const val PROP_MED_CXDLG: UInt = 0xe3u

const val PROP_MED_CYDLG: UInt = 0xd7u

const val PROP_LG_CXDLG: UInt = 0xfcu

const val PROP_LG_CYDLG: UInt = 0xdau

const val MAX_THEMECOLOR: UInt = 0x40u

const val MAX_THEMESIZE: UInt = 0x40u

const val DTBG_CLIPRECT: UInt = 0x1u

const val DTBG_DRAWSOLID: UInt = 0x2u

const val DTBG_OMITBORDER: UInt = 0x4u

const val DTBG_OMITCONTENT: UInt = 0x8u

const val DTBG_COMPUTINGREGION: UInt = 0x10u

const val DTBG_MIRRORDC: UInt = 0x20u

const val DTBG_NOMIRROR: UInt = 0x40u

const val DTT_GRAYED: UInt = 0x1u

const val DTT_FLAGS2VALIDBITS: UInt = 0x1u

const val MAX_INTLIST_COUNT: UInt = 0x192u

const val ETDT_DISABLE: UInt = 0x1u

const val ETDT_ENABLE: UInt = 0x2u

const val ETDT_USETABTEXTURE: UInt = 0x4u

const val ETDT_USEAEROWIZARDTABTEXTURE: UInt = 0x8u

const val SZ_THDOCPROP_DISPLAYNAME: String = "DisplayName"

const val SZ_THDOCPROP_CANONICALNAME: String = "ThemeName"

const val SZ_THDOCPROP_TOOLTIP: String = "ToolTip"

const val SZ_THDOCPROP_AUTHOR: String = "author"

const val WTNCA_NODRAWCAPTION: UInt = 0x1u

const val WTNCA_NODRAWICON: UInt = 0x2u

const val WTNCA_NOSYSMENU: UInt = 0x4u

const val WTNCA_NOMIRRORHELP: UInt = 0x8u

const val TMTVS_RESERVEDLOW: UInt = 0x186a0u

const val TMTVS_RESERVEDHIGH: UInt = 0x4e1fu

const val VSCLASS_AEROWIZARDSTYLE: String = "AEROWIZARDSTYLE"

const val VSCLASS_AEROWIZARD: String = "AEROWIZARD"

const val VSCLASS_BUTTONSTYLE: String = "BUTTONSTYLE"

const val VSCLASS_BUTTON: String = "BUTTON"

const val VSCLASS_COMBOBOXSTYLE: String = "COMBOBOXSTYLE"

const val VSCLASS_COMBOBOX: String = "COMBOBOX"

const val VSCLASS_COMMUNICATIONSSTYLE: String = "COMMUNICATIONSSTYLE"

const val VSCLASS_COMMUNICATIONS: String = "COMMUNICATIONS"

const val VSCLASS_CONTROLPANELSTYLE: String = "CONTROLPANELSTYLE"

const val VSCLASS_CONTROLPANEL: String = "CONTROLPANEL"

const val VSCLASS_DATEPICKERSTYLE: String = "DATEPICKERSTYLE"

const val VSCLASS_DATEPICKER: String = "DATEPICKER"

const val VSCLASS_DRAGDROPSTYLE: String = "DRAGDROPSTYLE"

const val VSCLASS_DRAGDROP: String = "DRAGDROP"

const val VSCLASS_EDITSTYLE: String = "EDITSTYLE"

const val VSCLASS_EDIT: String = "EDIT"

const val VSCLASS_EXPLORERBARSTYLE: String = "EXPLORERBARSTYLE"

const val VSCLASS_EXPLORERBAR: String = "EXPLORERBAR"

const val VSCLASS_FLYOUTSTYLE: String = "FLYOUTSTYLE"

const val VSCLASS_FLYOUT: String = "FLYOUT"

const val VSCLASS_HEADERSTYLE: String = "HEADERSTYLE"

const val VSCLASS_HEADER: String = "HEADER"

const val VSCLASS_LISTBOXSTYLE: String = "LISTBOXSTYLE"

const val VSCLASS_LISTBOX: String = "LISTBOX"

const val VSCLASS_LISTVIEWSTYLE: String = "LISTVIEWSTYLE"

const val VSCLASS_LISTVIEW: String = "LISTVIEW"

const val VSCLASS_MENUSTYLE: String = "MENUSTYLE"

const val VSCLASS_MENU: String = "MENU"

const val VSCLASS_NAVIGATION: String = "NAVIGATION"

const val VSCLASS_PROGRESSSTYLE: String = "PROGRESSSTYLE"

const val VSCLASS_PROGRESS: String = "PROGRESS"

const val VSCLASS_REBARSTYLE: String = "REBARSTYLE"

const val VSCLASS_REBAR: String = "REBAR"

const val VSCLASS_SCROLLBARSTYLE: String = "SCROLLBARSTYLE"

const val VSCLASS_SCROLLBAR: String = "SCROLLBAR"

const val VSCLASS_SPINSTYLE: String = "SPINSTYLE"

const val VSCLASS_SPIN: String = "SPIN"

const val VSCLASS_STATUSSTYLE: String = "STATUSSTYLE"

const val VSCLASS_STATUS: String = "STATUS"

const val VSCLASS_TABSTYLE: String = "TABSTYLE"

const val VSCLASS_TAB: String = "TAB"

const val VSCLASS_TASKDIALOGSTYLE: String = "TASKDIALOGSTYLE"

const val VSCLASS_TASKDIALOG: String = "TASKDIALOG"

const val VSCLASS_TEXTSTYLE: String = "TEXTSTYLE"

const val VSCLASS_TOOLBARSTYLE: String = "TOOLBARSTYLE"

const val VSCLASS_TOOLBAR: String = "TOOLBAR"

const val VSCLASS_TOOLTIPSTYLE: String = "TOOLTIPSTYLE"

const val VSCLASS_TOOLTIP: String = "TOOLTIP"

const val VSCLASS_TRACKBARSTYLE: String = "TRACKBARSTYLE"

const val VSCLASS_TRACKBAR: String = "TRACKBAR"

const val VSCLASS_TREEVIEWSTYLE: String = "TREEVIEWSTYLE"

const val VSCLASS_TREEVIEW: String = "TREEVIEW"

const val VSCLASS_USERTILE: String = "USERTILE"

const val VSCLASS_TEXTSELECTIONGRIPPER: String = "TEXTSELECTIONGRIPPER"

const val VSCLASS_WINDOWSTYLE: String = "WINDOWSTYLE"

const val VSCLASS_WINDOW: String = "WINDOW"

const val VSCLASS_LINK: String = "LINK"

const val VSCLASS_EMPTYMARKUP: String = "EMPTYMARKUP"

const val VSCLASS_STATIC: String = "STATIC"

const val VSCLASS_PAGE: String = "PAGE"

const val VSCLASS_MONTHCAL: String = "MONTHCAL"

const val VSCLASS_CLOCK: String = "CLOCK"

const val VSCLASS_TRAYNOTIFY: String = "TRAYNOTIFY"

const val VSCLASS_TASKBAR: String = "TASKBAR"

const val VSCLASS_TASKBAND: String = "TASKBAND"

const val VSCLASS_STARTPANEL: String = "STARTPANEL"

const val VSCLASS_MENUBAND: String = "MENUBAND"

const val EM_GETSEL: UInt = 0xb0u

const val EM_SETSEL: UInt = 0xb1u

const val EM_GETRECT: UInt = 0xb2u

const val EM_SETRECT: UInt = 0xb3u

const val EM_SETRECTNP: UInt = 0xb4u

const val EM_SCROLL: UInt = 0xb5u

const val EM_LINESCROLL: UInt = 0xb6u

const val EM_GETMODIFY: UInt = 0xb8u

const val EM_SETMODIFY: UInt = 0xb9u

const val EM_GETLINECOUNT: UInt = 0xbau

const val EM_LINEINDEX: UInt = 0xbbu

const val EM_SETHANDLE: UInt = 0xbcu

const val EM_GETHANDLE: UInt = 0xbdu

const val EM_GETTHUMB: UInt = 0xbeu

const val EM_LINELENGTH: UInt = 0xc1u

const val EM_REPLACESEL: UInt = 0xc2u

const val EM_GETLINE: UInt = 0xc4u

const val EM_LIMITTEXT: UInt = 0xc5u

const val EM_CANUNDO: UInt = 0xc6u

const val EM_UNDO: UInt = 0xc7u

const val EM_FMTLINES: UInt = 0xc8u

const val EM_LINEFROMCHAR: UInt = 0xc9u

const val EM_SETTABSTOPS: UInt = 0xcbu

const val EM_SETPASSWORDCHAR: UInt = 0xccu

const val EM_EMPTYUNDOBUFFER: UInt = 0xcdu

const val EM_GETFIRSTVISIBLELINE: UInt = 0xceu

const val EM_SETREADONLY: UInt = 0xcfu

const val EM_SETWORDBREAKPROC: UInt = 0xd0u

const val EM_GETWORDBREAKPROC: UInt = 0xd1u

const val EM_GETPASSWORDCHAR: UInt = 0xd2u

const val EM_SETMARGINS: UInt = 0xd3u

const val EM_GETMARGINS: UInt = 0xd4u

const val EM_SETIMESTATUS: UInt = 0xd8u

const val EM_GETIMESTATUS: UInt = 0xd9u

const val EM_ENABLEFEATURE: UInt = 0xdau

fun CreatePropertySheetPageA(constPropSheetPagePointer: CPointer<*>?): COpaquePointer? = proc(procs, 0, "COMCTL32.dll", "CreatePropertySheetPageA").toCPointer<CFunction<(Long) -> Long>>()!!(address(constPropSheetPagePointer)).toCPointer<COpaque>()

fun CreatePropertySheetPageA(constPropSheetPagePointer: CValuesRef<*>?): COpaquePointer? = memScoped { CreatePropertySheetPageA(constPropSheetPagePointer?.getPointer(this)) }

fun CreatePropertySheetPageW(constPropSheetPagePointer: CPointer<*>?): COpaquePointer? = proc(procs, 1, "COMCTL32.dll", "CreatePropertySheetPageW").toCPointer<CFunction<(Long) -> Long>>()!!(address(constPropSheetPagePointer)).toCPointer<COpaque>()

fun CreatePropertySheetPageW(constPropSheetPagePointer: CValuesRef<*>?): COpaquePointer? = memScoped { CreatePropertySheetPageW(constPropSheetPagePointer?.getPointer(this)) }

fun DestroyPropertySheetPage(param0: CPointer<*>?): Int = proc(procs, 2, "COMCTL32.dll", "DestroyPropertySheetPage").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun DestroyPropertySheetPage(param0: CValuesRef<*>?): Int = memScoped { DestroyPropertySheetPage(param0?.getPointer(this)) }

fun PropertySheetA(param0: CPointer<*>?): Long = proc(procs, 3, "COMCTL32.dll", "PropertySheetA").toCPointer<CFunction<(Long) -> Long>>()!!(address(param0))

fun PropertySheetA(param0: CValuesRef<*>?): Long = memScoped { PropertySheetA(param0?.getPointer(this)) }

fun PropertySheetW(param0: CPointer<*>?): Long = proc(procs, 4, "COMCTL32.dll", "PropertySheetW").toCPointer<CFunction<(Long) -> Long>>()!!(address(param0))

fun PropertySheetW(param0: CValuesRef<*>?): Long = memScoped { PropertySheetW(param0?.getPointer(this)) }

fun InitCommonControls(): Unit = proc(procs, 5, "COMCTL32.dll", "InitCommonControls").toCPointer<CFunction<() -> Unit>>()!!()

fun InitCommonControlsEx(picce: CPointer<*>?): Int = proc(procs, 6, "COMCTL32.dll", "InitCommonControlsEx").toCPointer<CFunction<(Long) -> Int>>()!!(address(picce))

fun InitCommonControlsEx(picce: CValuesRef<*>?): Int = memScoped { InitCommonControlsEx(picce?.getPointer(this)) }

fun ImageList_Create(cx: Int, cy: Int, flags: UInt, cInitial: Int, cGrow: Int): Long = proc(procs, 7, "COMCTL32.dll", "ImageList_Create").toCPointer<CFunction<(Int, Int, Int, Int, Int) -> Long>>()!!(cx, cy, flags.toInt(), cInitial, cGrow)

fun ImageList_Destroy(himl: Long): Int = proc(procs, 8, "COMCTL32.dll", "ImageList_Destroy").toCPointer<CFunction<(Long) -> Int>>()!!(himl)

fun ImageList_GetImageCount(himl: Long): Int = proc(procs, 9, "COMCTL32.dll", "ImageList_GetImageCount").toCPointer<CFunction<(Long) -> Int>>()!!(himl)

fun ImageList_SetImageCount(himl: Long, uNewCount: UInt): Int = proc(procs, 10, "COMCTL32.dll", "ImageList_SetImageCount").toCPointer<CFunction<(Long, Int) -> Int>>()!!(himl, uNewCount.toInt())

fun ImageList_Add(himl: Long, hbmImage: CPointer<*>?, hbmMask: CPointer<*>?): Int = proc(procs, 11, "COMCTL32.dll", "ImageList_Add").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(himl, address(hbmImage), address(hbmMask))

fun ImageList_Add(himl: Long, hbmImage: CValuesRef<*>?, hbmMask: CValuesRef<*>?): Int = memScoped { ImageList_Add(himl, hbmImage?.getPointer(this), hbmMask?.getPointer(this)) }

fun ImageList_ReplaceIcon(himl: Long, i: Int, hicon: CPointer<*>?): Int = proc(procs, 12, "COMCTL32.dll", "ImageList_ReplaceIcon").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(himl, i, address(hicon))

fun ImageList_ReplaceIcon(himl: Long, i: Int, hicon: CValuesRef<*>?): Int = memScoped { ImageList_ReplaceIcon(himl, i, hicon?.getPointer(this)) }

fun ImageList_SetBkColor(himl: Long, clrBk: UInt): UInt = proc(procs, 13, "COMCTL32.dll", "ImageList_SetBkColor").toCPointer<CFunction<(Long, Int) -> Int>>()!!(himl, clrBk.toInt()).toUInt()

fun ImageList_GetBkColor(himl: Long): UInt = proc(procs, 14, "COMCTL32.dll", "ImageList_GetBkColor").toCPointer<CFunction<(Long) -> Int>>()!!(himl).toUInt()

fun ImageList_SetOverlayImage(himl: Long, iImage: Int, iOverlay: Int): Int = proc(procs, 15, "COMCTL32.dll", "ImageList_SetOverlayImage").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(himl, iImage, iOverlay)

fun ImageList_Draw(himl: Long, i: Int, hdcDst: CPointer<*>?, x: Int, y: Int, fStyle: UInt): Int = proc(procs, 16, "COMCTL32.dll", "ImageList_Draw").toCPointer<CFunction<(Long, Int, Long, Int, Int, Int) -> Int>>()!!(himl, i, address(hdcDst), x, y, fStyle.toInt())

fun ImageList_Draw(himl: Long, i: Int, hdcDst: CValuesRef<*>?, x: Int, y: Int, fStyle: UInt): Int = memScoped { ImageList_Draw(himl, i, hdcDst?.getPointer(this), x, y, fStyle) }

fun ImageList_Replace(himl: Long, i: Int, hbmImage: CPointer<*>?, hbmMask: CPointer<*>?): Int = proc(procs, 17, "COMCTL32.dll", "ImageList_Replace").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(himl, i, address(hbmImage), address(hbmMask))

fun ImageList_Replace(himl: Long, i: Int, hbmImage: CValuesRef<*>?, hbmMask: CValuesRef<*>?): Int = memScoped { ImageList_Replace(himl, i, hbmImage?.getPointer(this), hbmMask?.getPointer(this)) }

fun ImageList_AddMasked(himl: Long, hbmImage: CPointer<*>?, crMask: UInt): Int = proc(procs, 18, "COMCTL32.dll", "ImageList_AddMasked").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(himl, address(hbmImage), crMask.toInt())

fun ImageList_AddMasked(himl: Long, hbmImage: CValuesRef<*>?, crMask: UInt): Int = memScoped { ImageList_AddMasked(himl, hbmImage?.getPointer(this), crMask) }

fun ImageList_DrawEx(himl: Long, i: Int, hdcDst: CPointer<*>?, x: Int, y: Int, dx: Int, dy: Int, rgbBk: UInt, rgbFg: UInt, fStyle: UInt): Int = proc(procs, 19, "COMCTL32.dll", "ImageList_DrawEx").toCPointer<CFunction<(Long, Int, Long, Int, Int, Int, Int, Int, Int, Int) -> Int>>()!!(himl, i, address(hdcDst), x, y, dx, dy, rgbBk.toInt(), rgbFg.toInt(), fStyle.toInt())

fun ImageList_DrawEx(himl: Long, i: Int, hdcDst: CValuesRef<*>?, x: Int, y: Int, dx: Int, dy: Int, rgbBk: UInt, rgbFg: UInt, fStyle: UInt): Int = memScoped { ImageList_DrawEx(himl, i, hdcDst?.getPointer(this), x, y, dx, dy, rgbBk, rgbFg, fStyle) }

fun ImageList_DrawIndirect(pimldp: CPointer<*>?): Int = proc(procs, 20, "COMCTL32.dll", "ImageList_DrawIndirect").toCPointer<CFunction<(Long) -> Int>>()!!(address(pimldp))

fun ImageList_DrawIndirect(pimldp: CValuesRef<*>?): Int = memScoped { ImageList_DrawIndirect(pimldp?.getPointer(this)) }

fun ImageList_Remove(himl: Long, i: Int): Int = proc(procs, 21, "COMCTL32.dll", "ImageList_Remove").toCPointer<CFunction<(Long, Int) -> Int>>()!!(himl, i)

fun ImageList_GetIcon(himl: Long, i: Int, flags: UInt): COpaquePointer? = proc(procs, 22, "COMCTL32.dll", "ImageList_GetIcon").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(himl, i, flags.toInt()).toCPointer<COpaque>()

fun ImageList_LoadImageA(hi: CPointer<*>?, lpbmp: CPointer<*>?, cx: Int, cGrow: Int, crMask: UInt, uType: UInt, uFlags: UInt): Long = proc(procs, 23, "COMCTL32.dll", "ImageList_LoadImageA").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int) -> Long>>()!!(address(hi), address(lpbmp), cx, cGrow, crMask.toInt(), uType.toInt(), uFlags.toInt())

fun ImageList_LoadImageA(hi: CValuesRef<*>?, lpbmp: CValuesRef<*>?, cx: Int, cGrow: Int, crMask: UInt, uType: UInt, uFlags: UInt): Long = memScoped { ImageList_LoadImageA(hi?.getPointer(this), lpbmp?.getPointer(this), cx, cGrow, crMask, uType, uFlags) }

fun ImageList_LoadImageW(hi: CPointer<*>?, lpbmp: CPointer<*>?, cx: Int, cGrow: Int, crMask: UInt, uType: UInt, uFlags: UInt): Long = proc(procs, 24, "COMCTL32.dll", "ImageList_LoadImageW").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int) -> Long>>()!!(address(hi), address(lpbmp), cx, cGrow, crMask.toInt(), uType.toInt(), uFlags.toInt())

fun ImageList_LoadImageW(hi: CValuesRef<*>?, lpbmp: CValuesRef<*>?, cx: Int, cGrow: Int, crMask: UInt, uType: UInt, uFlags: UInt): Long = memScoped { ImageList_LoadImageW(hi?.getPointer(this), lpbmp?.getPointer(this), cx, cGrow, crMask, uType, uFlags) }

fun ImageList_Copy(himlDst: Long, iDst: Int, himlSrc: Long, iSrc: Int, uFlags: UInt): Int = proc(procs, 25, "COMCTL32.dll", "ImageList_Copy").toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(himlDst, iDst, himlSrc, iSrc, uFlags.toInt())

fun ImageList_BeginDrag(himlTrack: Long, iTrack: Int, dxHotspot: Int, dyHotspot: Int): Int = proc(procs, 26, "COMCTL32.dll", "ImageList_BeginDrag").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(himlTrack, iTrack, dxHotspot, dyHotspot)

fun ImageList_EndDrag(): Unit = proc(procs, 27, "COMCTL32.dll", "ImageList_EndDrag").toCPointer<CFunction<() -> Unit>>()!!()

fun ImageList_DragEnter(hwndLock: CPointer<*>?, x: Int, y: Int): Int = proc(procs, 28, "COMCTL32.dll", "ImageList_DragEnter").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hwndLock), x, y)

fun ImageList_DragEnter(hwndLock: CValuesRef<*>?, x: Int, y: Int): Int = memScoped { ImageList_DragEnter(hwndLock?.getPointer(this), x, y) }

fun ImageList_DragLeave(hwndLock: CPointer<*>?): Int = proc(procs, 29, "COMCTL32.dll", "ImageList_DragLeave").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwndLock))

fun ImageList_DragLeave(hwndLock: CValuesRef<*>?): Int = memScoped { ImageList_DragLeave(hwndLock?.getPointer(this)) }

fun ImageList_DragMove(x: Int, y: Int): Int = proc(procs, 30, "COMCTL32.dll", "ImageList_DragMove").toCPointer<CFunction<(Int, Int) -> Int>>()!!(x, y)

fun ImageList_SetDragCursorImage(himlDrag: Long, iDrag: Int, dxHotspot: Int, dyHotspot: Int): Int = proc(procs, 31, "COMCTL32.dll", "ImageList_SetDragCursorImage").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(himlDrag, iDrag, dxHotspot, dyHotspot)

fun ImageList_DragShowNolock(fShow: Int): Int = proc(procs, 32, "COMCTL32.dll", "ImageList_DragShowNolock").toCPointer<CFunction<(Int) -> Int>>()!!(fShow)

fun ImageList_GetDragImage(ppt: CPointer<*>?, pptHotspot: CPointer<*>?): Long = proc(procs, 33, "COMCTL32.dll", "ImageList_GetDragImage").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(ppt), address(pptHotspot))

fun ImageList_GetDragImage(ppt: CValuesRef<*>?, pptHotspot: CValuesRef<*>?): Long = memScoped { ImageList_GetDragImage(ppt?.getPointer(this), pptHotspot?.getPointer(this)) }

fun ImageList_Read(pstm: CPointer<*>?): Long = proc(procs, 34, "COMCTL32.dll", "ImageList_Read").toCPointer<CFunction<(Long) -> Long>>()!!(address(pstm))

fun ImageList_Read(pstm: CValuesRef<*>?): Long = memScoped { ImageList_Read(pstm?.getPointer(this)) }

fun ImageList_Write(himl: Long, pstm: CPointer<*>?): Int = proc(procs, 35, "COMCTL32.dll", "ImageList_Write").toCPointer<CFunction<(Long, Long) -> Int>>()!!(himl, address(pstm))

fun ImageList_Write(himl: Long, pstm: CValuesRef<*>?): Int = memScoped { ImageList_Write(himl, pstm?.getPointer(this)) }

fun ImageList_ReadEx(dwFlags: UInt, pstm: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 36, "COMCTL32.dll", "ImageList_ReadEx").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(pstm), address(riid), address(ppv))

fun ImageList_ReadEx(dwFlags: UInt, pstm: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { ImageList_ReadEx(dwFlags, pstm?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun ImageList_WriteEx(himl: Long, dwFlags: UInt, pstm: CPointer<*>?): Int = proc(procs, 37, "COMCTL32.dll", "ImageList_WriteEx").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(himl, dwFlags.toInt(), address(pstm))

fun ImageList_WriteEx(himl: Long, dwFlags: UInt, pstm: CValuesRef<*>?): Int = memScoped { ImageList_WriteEx(himl, dwFlags, pstm?.getPointer(this)) }

fun ImageList_GetIconSize(himl: Long, cx: CPointer<*>?, cy: CPointer<*>?): Int = proc(procs, 38, "COMCTL32.dll", "ImageList_GetIconSize").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(himl, address(cx), address(cy))

fun ImageList_GetIconSize(himl: Long, cx: CValuesRef<*>?, cy: CValuesRef<*>?): Int = memScoped { ImageList_GetIconSize(himl, cx?.getPointer(this), cy?.getPointer(this)) }

fun ImageList_SetIconSize(himl: Long, cx: Int, cy: Int): Int = proc(procs, 39, "COMCTL32.dll", "ImageList_SetIconSize").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(himl, cx, cy)

fun ImageList_GetImageInfo(himl: Long, i: Int, pImageInfo: CPointer<*>?): Int = proc(procs, 40, "COMCTL32.dll", "ImageList_GetImageInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(himl, i, address(pImageInfo))

fun ImageList_GetImageInfo(himl: Long, i: Int, pImageInfo: CValuesRef<*>?): Int = memScoped { ImageList_GetImageInfo(himl, i, pImageInfo?.getPointer(this)) }

fun ImageList_Merge(himl1: Long, i1: Int, himl2: Long, i2: Int, dx: Int, dy: Int): Long = proc(procs, 41, "COMCTL32.dll", "ImageList_Merge").toCPointer<CFunction<(Long, Int, Long, Int, Int, Int) -> Long>>()!!(himl1, i1, himl2, i2, dx, dy)

fun ImageList_Duplicate(himl: Long): Long = proc(procs, 42, "COMCTL32.dll", "ImageList_Duplicate").toCPointer<CFunction<(Long) -> Long>>()!!(himl)

fun HIMAGELIST_QueryInterface(himl: Long, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 43, "COMCTL32.dll", "HIMAGELIST_QueryInterface").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(himl, address(riid), address(ppv))

fun HIMAGELIST_QueryInterface(himl: Long, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { HIMAGELIST_QueryInterface(himl, riid?.getPointer(this), ppv?.getPointer(this)) }

fun CreateToolbarEx(hwnd: CPointer<*>?, ws: UInt, wID: UInt, nBitmaps: Int, hBMInst: CPointer<*>?, wBMID: ULong, lpButtons: CPointer<*>?, iNumButtons: Int, dxButton: Int, dyButton: Int, dxBitmap: Int, dyBitmap: Int, uStructSize: UInt): COpaquePointer? = proc(procs, 44, "COMCTL32.dll", "CreateToolbarEx").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long, Int, Int, Int, Int, Int, Int) -> Long>>()!!(address(hwnd), ws.toInt(), wID.toInt(), nBitmaps, address(hBMInst), wBMID.toLong(), address(lpButtons), iNumButtons, dxButton, dyButton, dxBitmap, dyBitmap, uStructSize.toInt()).toCPointer<COpaque>()

fun CreateToolbarEx(hwnd: CValuesRef<*>?, ws: UInt, wID: UInt, nBitmaps: Int, hBMInst: CValuesRef<*>?, wBMID: ULong, lpButtons: CValuesRef<*>?, iNumButtons: Int, dxButton: Int, dyButton: Int, dxBitmap: Int, dyBitmap: Int, uStructSize: UInt): COpaquePointer? = memScoped { CreateToolbarEx(hwnd?.getPointer(this), ws, wID, nBitmaps, hBMInst?.getPointer(this), wBMID, lpButtons?.getPointer(this), iNumButtons, dxButton, dyButton, dxBitmap, dyBitmap, uStructSize) }

fun CreateMappedBitmap(hInstance: CPointer<*>?, idBitmap: Long, wFlags: UInt, lpColorMap: CPointer<*>?, iNumMaps: Int): COpaquePointer? = proc(procs, 45, "COMCTL32.dll", "CreateMappedBitmap").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Long>>()!!(address(hInstance), idBitmap, wFlags.toInt(), address(lpColorMap), iNumMaps).toCPointer<COpaque>()

fun CreateMappedBitmap(hInstance: CValuesRef<*>?, idBitmap: Long, wFlags: UInt, lpColorMap: CValuesRef<*>?, iNumMaps: Int): COpaquePointer? = memScoped { CreateMappedBitmap(hInstance?.getPointer(this), idBitmap, wFlags, lpColorMap?.getPointer(this), iNumMaps) }

fun DrawStatusTextA(hDC: CPointer<*>?, lprc: CPointer<*>?, pszText: CPointer<*>?, uFlags: UInt): Unit = proc(procs, 46, "COMCTL32.dll", "DrawStatusTextA").toCPointer<CFunction<(Long, Long, Long, Int) -> Unit>>()!!(address(hDC), address(lprc), address(pszText), uFlags.toInt())

fun DrawStatusTextA(hDC: CValuesRef<*>?, lprc: CValuesRef<*>?, pszText: CValuesRef<*>?, uFlags: UInt): Unit = memScoped { DrawStatusTextA(hDC?.getPointer(this), lprc?.getPointer(this), pszText?.getPointer(this), uFlags) }

fun DrawStatusTextW(hDC: CPointer<*>?, lprc: CPointer<*>?, pszText: CPointer<*>?, uFlags: UInt): Unit = proc(procs, 47, "COMCTL32.dll", "DrawStatusTextW").toCPointer<CFunction<(Long, Long, Long, Int) -> Unit>>()!!(address(hDC), address(lprc), address(pszText), uFlags.toInt())

fun DrawStatusTextW(hDC: CValuesRef<*>?, lprc: CValuesRef<*>?, pszText: CValuesRef<*>?, uFlags: UInt): Unit = memScoped { DrawStatusTextW(hDC?.getPointer(this), lprc?.getPointer(this), pszText?.getPointer(this), uFlags) }

fun CreateStatusWindowA(style: Int, lpszText: CPointer<*>?, hwndParent: CPointer<*>?, wID: UInt): COpaquePointer? = proc(procs, 48, "COMCTL32.dll", "CreateStatusWindowA").toCPointer<CFunction<(Int, Long, Long, Int) -> Long>>()!!(style, address(lpszText), address(hwndParent), wID.toInt()).toCPointer<COpaque>()

fun CreateStatusWindowA(style: Int, lpszText: CValuesRef<*>?, hwndParent: CValuesRef<*>?, wID: UInt): COpaquePointer? = memScoped { CreateStatusWindowA(style, lpszText?.getPointer(this), hwndParent?.getPointer(this), wID) }

fun CreateStatusWindowW(style: Int, lpszText: CPointer<*>?, hwndParent: CPointer<*>?, wID: UInt): COpaquePointer? = proc(procs, 49, "COMCTL32.dll", "CreateStatusWindowW").toCPointer<CFunction<(Int, Long, Long, Int) -> Long>>()!!(style, address(lpszText), address(hwndParent), wID.toInt()).toCPointer<COpaque>()

fun CreateStatusWindowW(style: Int, lpszText: CValuesRef<*>?, hwndParent: CValuesRef<*>?, wID: UInt): COpaquePointer? = memScoped { CreateStatusWindowW(style, lpszText?.getPointer(this), hwndParent?.getPointer(this), wID) }

fun MenuHelp(uMsg: UInt, wParam: ULong, lParam: Long, hMainMenu: CPointer<*>?, hInst: CPointer<*>?, hwndStatus: CPointer<*>?, lpwIDs: CPointer<*>?): Unit = proc(procs, 50, "COMCTL32.dll", "MenuHelp").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long, Long) -> Unit>>()!!(uMsg.toInt(), wParam.toLong(), lParam, address(hMainMenu), address(hInst), address(hwndStatus), address(lpwIDs))

fun MenuHelp(uMsg: UInt, wParam: ULong, lParam: Long, hMainMenu: CValuesRef<*>?, hInst: CValuesRef<*>?, hwndStatus: CValuesRef<*>?, lpwIDs: CValuesRef<*>?): Unit = memScoped { MenuHelp(uMsg, wParam, lParam, hMainMenu?.getPointer(this), hInst?.getPointer(this), hwndStatus?.getPointer(this), lpwIDs?.getPointer(this)) }

fun ShowHideMenuCtl(hWnd: CPointer<*>?, uFlags: ULong, lpInfo: CPointer<*>?): Int = proc(procs, 51, "COMCTL32.dll", "ShowHideMenuCtl").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hWnd), uFlags.toLong(), address(lpInfo))

fun ShowHideMenuCtl(hWnd: CValuesRef<*>?, uFlags: ULong, lpInfo: CValuesRef<*>?): Int = memScoped { ShowHideMenuCtl(hWnd?.getPointer(this), uFlags, lpInfo?.getPointer(this)) }

fun GetEffectiveClientRect(hWnd: CPointer<*>?, lprc: CPointer<*>?, lpInfo: CPointer<*>?): Unit = proc(procs, 52, "COMCTL32.dll", "GetEffectiveClientRect").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(hWnd), address(lprc), address(lpInfo))

fun GetEffectiveClientRect(hWnd: CValuesRef<*>?, lprc: CValuesRef<*>?, lpInfo: CValuesRef<*>?): Unit = memScoped { GetEffectiveClientRect(hWnd?.getPointer(this), lprc?.getPointer(this), lpInfo?.getPointer(this)) }

fun MakeDragList(hLB: CPointer<*>?): Int = proc(procs, 53, "COMCTL32.dll", "MakeDragList").toCPointer<CFunction<(Long) -> Int>>()!!(address(hLB))

fun MakeDragList(hLB: CValuesRef<*>?): Int = memScoped { MakeDragList(hLB?.getPointer(this)) }

fun DrawInsert(handParent: CPointer<*>?, hLB: CPointer<*>?, nItem: Int): Unit = proc(procs, 54, "COMCTL32.dll", "DrawInsert").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(address(handParent), address(hLB), nItem)

fun DrawInsert(handParent: CValuesRef<*>?, hLB: CValuesRef<*>?, nItem: Int): Unit = memScoped { DrawInsert(handParent?.getPointer(this), hLB?.getPointer(this), nItem) }

fun LBItemFromPt(hLB: CPointer<*>?, pt: CValue<platform.windows.POINT>, bAutoScroll: Int): Int = memScoped { proc(procs, 55, "COMCTL32.dll", "LBItemFromPt").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hLB), byValue(pt.getPointer(this), sizeOf<platform.windows.POINT>()), bAutoScroll) }

fun LBItemFromPt(hLB: CValuesRef<*>?, pt: CValue<platform.windows.POINT>, bAutoScroll: Int): Int = memScoped { LBItemFromPt(hLB?.getPointer(this), pt, bAutoScroll) }

fun CreateUpDownControl(dwStyle: UInt, x: Int, y: Int, cx: Int, cy: Int, hParent: CPointer<*>?, nID: Int, hInst: CPointer<*>?, hBuddy: CPointer<*>?, nUpper: Int, nLower: Int, nPos: Int): COpaquePointer? = proc(procs, 56, "COMCTL32.dll", "CreateUpDownControl").toCPointer<CFunction<(Int, Int, Int, Int, Int, Long, Int, Long, Long, Int, Int, Int) -> Long>>()!!(dwStyle.toInt(), x, y, cx, cy, address(hParent), nID, address(hInst), address(hBuddy), nUpper, nLower, nPos).toCPointer<COpaque>()

fun CreateUpDownControl(dwStyle: UInt, x: Int, y: Int, cx: Int, cy: Int, hParent: CValuesRef<*>?, nID: Int, hInst: CValuesRef<*>?, hBuddy: CValuesRef<*>?, nUpper: Int, nLower: Int, nPos: Int): COpaquePointer? = memScoped { CreateUpDownControl(dwStyle, x, y, cx, cy, hParent?.getPointer(this), nID, hInst?.getPointer(this), hBuddy?.getPointer(this), nUpper, nLower, nPos) }

fun TaskDialogIndirect(pTaskConfig: CPointer<*>?, pnButton: CPointer<*>?, pnRadioButton: CPointer<*>?, pfVerificationFlagChecked: CPointer<*>?): Int = proc(procs, 57, "COMCTL32.dll", "TaskDialogIndirect").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pTaskConfig), address(pnButton), address(pnRadioButton), address(pfVerificationFlagChecked))

fun TaskDialogIndirect(pTaskConfig: CValuesRef<*>?, pnButton: CValuesRef<*>?, pnRadioButton: CValuesRef<*>?, pfVerificationFlagChecked: CValuesRef<*>?): Int = memScoped { TaskDialogIndirect(pTaskConfig?.getPointer(this), pnButton?.getPointer(this), pnRadioButton?.getPointer(this), pfVerificationFlagChecked?.getPointer(this)) }

fun TaskDialog(hwndOwner: CPointer<*>?, hInstance: CPointer<*>?, pszWindowTitle: CPointer<*>?, pszMainInstruction: CPointer<*>?, pszContent: CPointer<*>?, dwCommonButtons: Int, pszIcon: CPointer<*>?, pnButton: CPointer<*>?): Int = proc(procs, 58, "COMCTL32.dll", "TaskDialog").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(hwndOwner), address(hInstance), address(pszWindowTitle), address(pszMainInstruction), address(pszContent), dwCommonButtons, address(pszIcon), address(pnButton))

fun TaskDialog(hwndOwner: CValuesRef<*>?, hInstance: CValuesRef<*>?, pszWindowTitle: CValuesRef<*>?, pszMainInstruction: CValuesRef<*>?, pszContent: CValuesRef<*>?, dwCommonButtons: Int, pszIcon: CValuesRef<*>?, pnButton: CValuesRef<*>?): Int = memScoped { TaskDialog(hwndOwner?.getPointer(this), hInstance?.getPointer(this), pszWindowTitle?.getPointer(this), pszMainInstruction?.getPointer(this), pszContent?.getPointer(this), dwCommonButtons, pszIcon?.getPointer(this), pnButton?.getPointer(this)) }

fun InitMUILanguage(uiLang: UShort): Unit = proc(procs, 59, "COMCTL32.dll", "InitMUILanguage").toCPointer<CFunction<(Int) -> Unit>>()!!(uiLang.toInt())

fun GetMUILanguage(): UShort = proc(procs, 60, "COMCTL32.dll", "GetMUILanguage").toCPointer<CFunction<() -> Int>>()!!().toUShort()

fun DSA_Create(cbItem: Int, cItemGrow: Int): Long = proc(procs, 61, "COMCTL32.dll", "DSA_Create").toCPointer<CFunction<(Int, Int) -> Long>>()!!(cbItem, cItemGrow)

fun DSA_Destroy(hdsa: Long): Int = proc(procs, 62, "COMCTL32.dll", "DSA_Destroy").toCPointer<CFunction<(Long) -> Int>>()!!(hdsa)

fun DSA_DestroyCallback(hdsa: Long, pfnCB: CPointer<*>?, pData: CPointer<*>?): Unit = proc(procs, 63, "COMCTL32.dll", "DSA_DestroyCallback").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(hdsa, address(pfnCB), address(pData))

fun DSA_DestroyCallback(hdsa: Long, pfnCB: CValuesRef<*>?, pData: CValuesRef<*>?): Unit = memScoped { DSA_DestroyCallback(hdsa, pfnCB?.getPointer(this), pData?.getPointer(this)) }

fun DSA_DeleteItem(hdsa: Long, i: Int): Int = proc(procs, 64, "COMCTL32.dll", "DSA_DeleteItem").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hdsa, i)

fun DSA_DeleteAllItems(hdsa: Long): Int = proc(procs, 65, "COMCTL32.dll", "DSA_DeleteAllItems").toCPointer<CFunction<(Long) -> Int>>()!!(hdsa)

fun DSA_EnumCallback(hdsa: Long, pfnCB: CPointer<*>?, pData: CPointer<*>?): Unit = proc(procs, 66, "COMCTL32.dll", "DSA_EnumCallback").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(hdsa, address(pfnCB), address(pData))

fun DSA_EnumCallback(hdsa: Long, pfnCB: CValuesRef<*>?, pData: CValuesRef<*>?): Unit = memScoped { DSA_EnumCallback(hdsa, pfnCB?.getPointer(this), pData?.getPointer(this)) }

fun DSA_InsertItem(hdsa: Long, i: Int, pitem: CPointer<*>?): Int = proc(procs, 67, "COMCTL32.dll", "DSA_InsertItem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hdsa, i, address(pitem))

fun DSA_InsertItem(hdsa: Long, i: Int, pitem: CValuesRef<*>?): Int = memScoped { DSA_InsertItem(hdsa, i, pitem?.getPointer(this)) }

fun DSA_GetItemPtr(hdsa: Long, i: Int): COpaquePointer? = proc(procs, 68, "COMCTL32.dll", "DSA_GetItemPtr").toCPointer<CFunction<(Long, Int) -> Long>>()!!(hdsa, i).toCPointer<COpaque>()

fun DSA_GetItem(hdsa: Long, i: Int, pitem: CPointer<*>?): Int = proc(procs, 69, "COMCTL32.dll", "DSA_GetItem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hdsa, i, address(pitem))

fun DSA_GetItem(hdsa: Long, i: Int, pitem: CValuesRef<*>?): Int = memScoped { DSA_GetItem(hdsa, i, pitem?.getPointer(this)) }

fun DSA_SetItem(hdsa: Long, i: Int, pitem: CPointer<*>?): Int = proc(procs, 70, "COMCTL32.dll", "DSA_SetItem").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hdsa, i, address(pitem))

fun DSA_SetItem(hdsa: Long, i: Int, pitem: CValuesRef<*>?): Int = memScoped { DSA_SetItem(hdsa, i, pitem?.getPointer(this)) }

fun DSA_Clone(hdsa: Long): Long = proc(procs, 71, "COMCTL32.dll", "DSA_Clone").toCPointer<CFunction<(Long) -> Long>>()!!(hdsa)

fun DSA_GetSize(hdsa: Long): ULong = proc(procs, 72, "COMCTL32.dll", "DSA_GetSize").toCPointer<CFunction<(Long) -> Long>>()!!(hdsa).toULong()

fun DSA_Sort(pdsa: Long, pfnCompare: CPointer<*>?, lParam: Long): Int = proc(procs, 73, "COMCTL32.dll", "DSA_Sort").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(pdsa, address(pfnCompare), lParam)

fun DSA_Sort(pdsa: Long, pfnCompare: CValuesRef<*>?, lParam: Long): Int = memScoped { DSA_Sort(pdsa, pfnCompare?.getPointer(this), lParam) }

fun DPA_Create(cItemGrow: Int): Long = proc(procs, 74, "COMCTL32.dll", "DPA_Create").toCPointer<CFunction<(Int) -> Long>>()!!(cItemGrow)

fun DPA_CreateEx(cpGrow: Int, hheap: CPointer<*>?): Long = proc(procs, 75, "COMCTL32.dll", "DPA_CreateEx").toCPointer<CFunction<(Int, Long) -> Long>>()!!(cpGrow, address(hheap))

fun DPA_CreateEx(cpGrow: Int, hheap: CValuesRef<*>?): Long = memScoped { DPA_CreateEx(cpGrow, hheap?.getPointer(this)) }

fun DPA_Clone(hdpa: Long, hdpaNew: Long): Long = proc(procs, 76, "COMCTL32.dll", "DPA_Clone").toCPointer<CFunction<(Long, Long) -> Long>>()!!(hdpa, hdpaNew)

fun DPA_Destroy(hdpa: Long): Int = proc(procs, 77, "COMCTL32.dll", "DPA_Destroy").toCPointer<CFunction<(Long) -> Int>>()!!(hdpa)

fun DPA_DestroyCallback(hdpa: Long, pfnCB: CPointer<*>?, pData: CPointer<*>?): Unit = proc(procs, 78, "COMCTL32.dll", "DPA_DestroyCallback").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(hdpa, address(pfnCB), address(pData))

fun DPA_DestroyCallback(hdpa: Long, pfnCB: CValuesRef<*>?, pData: CValuesRef<*>?): Unit = memScoped { DPA_DestroyCallback(hdpa, pfnCB?.getPointer(this), pData?.getPointer(this)) }

fun DPA_DeletePtr(hdpa: Long, i: Int): COpaquePointer? = proc(procs, 79, "COMCTL32.dll", "DPA_DeletePtr").toCPointer<CFunction<(Long, Int) -> Long>>()!!(hdpa, i).toCPointer<COpaque>()

fun DPA_DeleteAllPtrs(hdpa: Long): Int = proc(procs, 80, "COMCTL32.dll", "DPA_DeleteAllPtrs").toCPointer<CFunction<(Long) -> Int>>()!!(hdpa)

fun DPA_EnumCallback(hdpa: Long, pfnCB: CPointer<*>?, pData: CPointer<*>?): Unit = proc(procs, 81, "COMCTL32.dll", "DPA_EnumCallback").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(hdpa, address(pfnCB), address(pData))

fun DPA_EnumCallback(hdpa: Long, pfnCB: CValuesRef<*>?, pData: CValuesRef<*>?): Unit = memScoped { DPA_EnumCallback(hdpa, pfnCB?.getPointer(this), pData?.getPointer(this)) }

fun DPA_Grow(pdpa: Long, cp: Int): Int = proc(procs, 82, "COMCTL32.dll", "DPA_Grow").toCPointer<CFunction<(Long, Int) -> Int>>()!!(pdpa, cp)

fun DPA_InsertPtr(hdpa: Long, i: Int, p: CPointer<*>?): Int = proc(procs, 83, "COMCTL32.dll", "DPA_InsertPtr").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hdpa, i, address(p))

fun DPA_InsertPtr(hdpa: Long, i: Int, p: CValuesRef<*>?): Int = memScoped { DPA_InsertPtr(hdpa, i, p?.getPointer(this)) }

fun DPA_SetPtr(hdpa: Long, i: Int, p: CPointer<*>?): Int = proc(procs, 84, "COMCTL32.dll", "DPA_SetPtr").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hdpa, i, address(p))

fun DPA_SetPtr(hdpa: Long, i: Int, p: CValuesRef<*>?): Int = memScoped { DPA_SetPtr(hdpa, i, p?.getPointer(this)) }

fun DPA_GetPtr(hdpa: Long, i: Long): COpaquePointer? = proc(procs, 85, "COMCTL32.dll", "DPA_GetPtr").toCPointer<CFunction<(Long, Long) -> Long>>()!!(hdpa, i).toCPointer<COpaque>()

fun DPA_GetPtrIndex(hdpa: Long, p: CPointer<*>?): Int = proc(procs, 86, "COMCTL32.dll", "DPA_GetPtrIndex").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hdpa, address(p))

fun DPA_GetPtrIndex(hdpa: Long, p: CValuesRef<*>?): Int = memScoped { DPA_GetPtrIndex(hdpa, p?.getPointer(this)) }

fun DPA_GetSize(hdpa: Long): ULong = proc(procs, 87, "COMCTL32.dll", "DPA_GetSize").toCPointer<CFunction<(Long) -> Long>>()!!(hdpa).toULong()

fun DPA_Sort(hdpa: Long, pfnCompare: CPointer<*>?, lParam: Long): Int = proc(procs, 88, "COMCTL32.dll", "DPA_Sort").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hdpa, address(pfnCompare), lParam)

fun DPA_Sort(hdpa: Long, pfnCompare: CValuesRef<*>?, lParam: Long): Int = memScoped { DPA_Sort(hdpa, pfnCompare?.getPointer(this), lParam) }

fun DPA_LoadStream(phdpa: CPointer<*>?, pfn: CPointer<*>?, pstream: CPointer<*>?, pvInstData: CPointer<*>?): Int = proc(procs, 89, "COMCTL32.dll", "DPA_LoadStream").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(phdpa), address(pfn), address(pstream), address(pvInstData))

fun DPA_LoadStream(phdpa: CValuesRef<*>?, pfn: CValuesRef<*>?, pstream: CValuesRef<*>?, pvInstData: CValuesRef<*>?): Int = memScoped { DPA_LoadStream(phdpa?.getPointer(this), pfn?.getPointer(this), pstream?.getPointer(this), pvInstData?.getPointer(this)) }

fun DPA_SaveStream(hdpa: Long, pfn: CPointer<*>?, pstream: CPointer<*>?, pvInstData: CPointer<*>?): Int = proc(procs, 90, "COMCTL32.dll", "DPA_SaveStream").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(hdpa, address(pfn), address(pstream), address(pvInstData))

fun DPA_SaveStream(hdpa: Long, pfn: CValuesRef<*>?, pstream: CValuesRef<*>?, pvInstData: CValuesRef<*>?): Int = memScoped { DPA_SaveStream(hdpa, pfn?.getPointer(this), pstream?.getPointer(this), pvInstData?.getPointer(this)) }

fun DPA_Merge(hdpaDest: Long, hdpaSrc: Long, dwFlags: UInt, pfnCompare: CPointer<*>?, pfnMerge: CPointer<*>?, lParam: Long): Int = proc(procs, 91, "COMCTL32.dll", "DPA_Merge").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(hdpaDest, hdpaSrc, dwFlags.toInt(), address(pfnCompare), address(pfnMerge), lParam)

fun DPA_Merge(hdpaDest: Long, hdpaSrc: Long, dwFlags: UInt, pfnCompare: CValuesRef<*>?, pfnMerge: CValuesRef<*>?, lParam: Long): Int = memScoped { DPA_Merge(hdpaDest, hdpaSrc, dwFlags, pfnCompare?.getPointer(this), pfnMerge?.getPointer(this), lParam) }

fun DPA_Search(hdpa: Long, pFind: CPointer<*>?, iStart: Int, pfnCompare: CPointer<*>?, lParam: Long, options: UInt): Int = proc(procs, 92, "COMCTL32.dll", "DPA_Search").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(hdpa, address(pFind), iStart, address(pfnCompare), lParam, options.toInt())

fun DPA_Search(hdpa: Long, pFind: CValuesRef<*>?, iStart: Int, pfnCompare: CValuesRef<*>?, lParam: Long, options: UInt): Int = memScoped { DPA_Search(hdpa, pFind?.getPointer(this), iStart, pfnCompare?.getPointer(this), lParam, options) }

fun Str_SetPtrW(ppsz: CPointer<*>?, psz: CPointer<*>?): Int = proc(procs, 93, "COMCTL32.dll", "Str_SetPtrW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ppsz), address(psz))

fun Str_SetPtrW(ppsz: CValuesRef<*>?, psz: CValuesRef<*>?): Int = memScoped { Str_SetPtrW(ppsz?.getPointer(this), psz?.getPointer(this)) }

fun FlatSB_EnableScrollBar(param0: CPointer<*>?, param1: Int, param2: UInt): Int = proc(procs, 94, "COMCTL32.dll", "FlatSB_EnableScrollBar").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(param0), param1, param2.toInt())

fun FlatSB_EnableScrollBar(param0: CValuesRef<*>?, param1: Int, param2: UInt): Int = memScoped { FlatSB_EnableScrollBar(param0?.getPointer(this), param1, param2) }

fun FlatSB_ShowScrollBar(param0: CPointer<*>?, code: Int, param2: Int): Int = proc(procs, 95, "COMCTL32.dll", "FlatSB_ShowScrollBar").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(param0), code, param2)

fun FlatSB_ShowScrollBar(param0: CValuesRef<*>?, code: Int, param2: Int): Int = memScoped { FlatSB_ShowScrollBar(param0?.getPointer(this), code, param2) }

fun FlatSB_GetScrollRange(param0: CPointer<*>?, code: Int, param2: CPointer<*>?, param3: CPointer<*>?): Int = proc(procs, 96, "COMCTL32.dll", "FlatSB_GetScrollRange").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(param0), code, address(param2), address(param3))

fun FlatSB_GetScrollRange(param0: CValuesRef<*>?, code: Int, param2: CValuesRef<*>?, param3: CValuesRef<*>?): Int = memScoped { FlatSB_GetScrollRange(param0?.getPointer(this), code, param2?.getPointer(this), param3?.getPointer(this)) }

fun FlatSB_GetScrollInfo(param0: CPointer<*>?, code: Int, param2: CPointer<*>?): Int = proc(procs, 97, "COMCTL32.dll", "FlatSB_GetScrollInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), code, address(param2))

fun FlatSB_GetScrollInfo(param0: CValuesRef<*>?, code: Int, param2: CValuesRef<*>?): Int = memScoped { FlatSB_GetScrollInfo(param0?.getPointer(this), code, param2?.getPointer(this)) }

fun FlatSB_GetScrollPos(param0: CPointer<*>?, code: Int): Int = proc(procs, 98, "COMCTL32.dll", "FlatSB_GetScrollPos").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(param0), code)

fun FlatSB_GetScrollPos(param0: CValuesRef<*>?, code: Int): Int = memScoped { FlatSB_GetScrollPos(param0?.getPointer(this), code) }

fun FlatSB_GetScrollProp(param0: CPointer<*>?, propIndex: Int, param2: CPointer<*>?): Int = proc(procs, 99, "COMCTL32.dll", "FlatSB_GetScrollProp").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), propIndex, address(param2))

fun FlatSB_GetScrollProp(param0: CValuesRef<*>?, propIndex: Int, param2: CValuesRef<*>?): Int = memScoped { FlatSB_GetScrollProp(param0?.getPointer(this), propIndex, param2?.getPointer(this)) }

fun FlatSB_SetScrollPos(param0: CPointer<*>?, code: Int, pos: Int, fRedraw: Int): Int = proc(procs, 100, "COMCTL32.dll", "FlatSB_SetScrollPos").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(param0), code, pos, fRedraw)

fun FlatSB_SetScrollPos(param0: CValuesRef<*>?, code: Int, pos: Int, fRedraw: Int): Int = memScoped { FlatSB_SetScrollPos(param0?.getPointer(this), code, pos, fRedraw) }

fun FlatSB_SetScrollInfo(param0: CPointer<*>?, code: Int, psi: CPointer<*>?, fRedraw: Int): Int = proc(procs, 101, "COMCTL32.dll", "FlatSB_SetScrollInfo").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(param0), code, address(psi), fRedraw)

fun FlatSB_SetScrollInfo(param0: CValuesRef<*>?, code: Int, psi: CValuesRef<*>?, fRedraw: Int): Int = memScoped { FlatSB_SetScrollInfo(param0?.getPointer(this), code, psi?.getPointer(this), fRedraw) }

fun FlatSB_SetScrollRange(param0: CPointer<*>?, code: Int, min: Int, max: Int, fRedraw: Int): Int = proc(procs, 102, "COMCTL32.dll", "FlatSB_SetScrollRange").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(param0), code, min, max, fRedraw)

fun FlatSB_SetScrollRange(param0: CValuesRef<*>?, code: Int, min: Int, max: Int, fRedraw: Int): Int = memScoped { FlatSB_SetScrollRange(param0?.getPointer(this), code, min, max, fRedraw) }

fun FlatSB_SetScrollProp(param0: CPointer<*>?, index: UInt, newValue: Long, param3: Int): Int = proc(procs, 103, "COMCTL32.dll", "FlatSB_SetScrollProp").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(param0), index.toInt(), newValue, param3)

fun FlatSB_SetScrollProp(param0: CValuesRef<*>?, index: UInt, newValue: Long, param3: Int): Int = memScoped { FlatSB_SetScrollProp(param0?.getPointer(this), index, newValue, param3) }

fun InitializeFlatSB(param0: CPointer<*>?): Int = proc(procs, 104, "COMCTL32.dll", "InitializeFlatSB").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun InitializeFlatSB(param0: CValuesRef<*>?): Int = memScoped { InitializeFlatSB(param0?.getPointer(this)) }

fun UninitializeFlatSB(param0: CPointer<*>?): Int = proc(procs, 105, "COMCTL32.dll", "UninitializeFlatSB").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun UninitializeFlatSB(param0: CValuesRef<*>?): Int = memScoped { UninitializeFlatSB(param0?.getPointer(this)) }

fun LoadIconMetric(hinst: CPointer<*>?, pszName: CPointer<*>?, lims: Int, phico: CPointer<*>?): Int = proc(procs, 106, "COMCTL32.dll", "LoadIconMetric").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hinst), address(pszName), lims, address(phico))

fun LoadIconMetric(hinst: CValuesRef<*>?, pszName: CValuesRef<*>?, lims: Int, phico: CValuesRef<*>?): Int = memScoped { LoadIconMetric(hinst?.getPointer(this), pszName?.getPointer(this), lims, phico?.getPointer(this)) }

fun LoadIconWithScaleDown(hinst: CPointer<*>?, pszName: CPointer<*>?, cx: Int, cy: Int, phico: CPointer<*>?): Int = proc(procs, 107, "COMCTL32.dll", "LoadIconWithScaleDown").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(hinst), address(pszName), cx, cy, address(phico))

fun LoadIconWithScaleDown(hinst: CValuesRef<*>?, pszName: CValuesRef<*>?, cx: Int, cy: Int, phico: CValuesRef<*>?): Int = memScoped { LoadIconWithScaleDown(hinst?.getPointer(this), pszName?.getPointer(this), cx, cy, phico?.getPointer(this)) }

fun DrawShadowText(hdc: CPointer<*>?, pszText: CPointer<*>?, cch: UInt, prc: CPointer<*>?, dwFlags: UInt, crText: UInt, crShadow: UInt, ixOffset: Int, iyOffset: Int): Int = proc(procs, 108, "COMCTL32.dll", "DrawShadowText").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(hdc), address(pszText), cch.toInt(), address(prc), dwFlags.toInt(), crText.toInt(), crShadow.toInt(), ixOffset, iyOffset)

fun DrawShadowText(hdc: CValuesRef<*>?, pszText: CValuesRef<*>?, cch: UInt, prc: CValuesRef<*>?, dwFlags: UInt, crText: UInt, crShadow: UInt, ixOffset: Int, iyOffset: Int): Int = memScoped { DrawShadowText(hdc?.getPointer(this), pszText?.getPointer(this), cch, prc?.getPointer(this), dwFlags, crText, crShadow, ixOffset, iyOffset) }

fun ImageList_CoCreateInstance(rclsid: CPointer<*>?, punkOuter: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 109, "COMCTL32.dll", "ImageList_CoCreateInstance").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(rclsid), address(punkOuter), address(riid), address(ppv))

fun ImageList_CoCreateInstance(rclsid: CValuesRef<*>?, punkOuter: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { ImageList_CoCreateInstance(rclsid?.getPointer(this), punkOuter?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun BeginPanningFeedback(hwnd: CPointer<*>?): Int = proc(procs, 110, "UxTheme.dll", "BeginPanningFeedback").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd))

fun BeginPanningFeedback(hwnd: CValuesRef<*>?): Int = memScoped { BeginPanningFeedback(hwnd?.getPointer(this)) }

fun UpdatePanningFeedback(hwnd: CPointer<*>?, lTotalOverpanOffsetX: Int, lTotalOverpanOffsetY: Int, fInInertia: Int): Int = proc(procs, 111, "UxTheme.dll", "UpdatePanningFeedback").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(hwnd), lTotalOverpanOffsetX, lTotalOverpanOffsetY, fInInertia)

fun UpdatePanningFeedback(hwnd: CValuesRef<*>?, lTotalOverpanOffsetX: Int, lTotalOverpanOffsetY: Int, fInInertia: Int): Int = memScoped { UpdatePanningFeedback(hwnd?.getPointer(this), lTotalOverpanOffsetX, lTotalOverpanOffsetY, fInInertia) }

fun EndPanningFeedback(hwnd: CPointer<*>?, fAnimateBack: Int): Int = proc(procs, 112, "UxTheme.dll", "EndPanningFeedback").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hwnd), fAnimateBack)

fun EndPanningFeedback(hwnd: CValuesRef<*>?, fAnimateBack: Int): Int = memScoped { EndPanningFeedback(hwnd?.getPointer(this), fAnimateBack) }

fun GetThemeAnimationProperty(hTheme: Long, iStoryboardId: Int, iTargetId: Int, eProperty: Int, pvProperty: CPointer<*>?, cbSize: UInt, pcbSizeOut: CPointer<*>?): Int = proc(procs, 113, "UXTHEME.dll", "GetThemeAnimationProperty").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long) -> Int>>()!!(hTheme, iStoryboardId, iTargetId, eProperty, address(pvProperty), cbSize.toInt(), address(pcbSizeOut))

fun GetThemeAnimationProperty(hTheme: Long, iStoryboardId: Int, iTargetId: Int, eProperty: Int, pvProperty: CValuesRef<*>?, cbSize: UInt, pcbSizeOut: CValuesRef<*>?): Int = memScoped { GetThemeAnimationProperty(hTheme, iStoryboardId, iTargetId, eProperty, pvProperty?.getPointer(this), cbSize, pcbSizeOut?.getPointer(this)) }

fun GetThemeAnimationTransform(hTheme: Long, iStoryboardId: Int, iTargetId: Int, dwTransformIndex: UInt, pTransform: CPointer<*>?, cbSize: UInt, pcbSizeOut: CPointer<*>?): Int = proc(procs, 114, "UXTHEME.dll", "GetThemeAnimationTransform").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long) -> Int>>()!!(hTheme, iStoryboardId, iTargetId, dwTransformIndex.toInt(), address(pTransform), cbSize.toInt(), address(pcbSizeOut))

fun GetThemeAnimationTransform(hTheme: Long, iStoryboardId: Int, iTargetId: Int, dwTransformIndex: UInt, pTransform: CValuesRef<*>?, cbSize: UInt, pcbSizeOut: CValuesRef<*>?): Int = memScoped { GetThemeAnimationTransform(hTheme, iStoryboardId, iTargetId, dwTransformIndex, pTransform?.getPointer(this), cbSize, pcbSizeOut?.getPointer(this)) }

fun GetThemeTimingFunction(hTheme: Long, iTimingFunctionId: Int, pTimingFunction: CPointer<*>?, cbSize: UInt, pcbSizeOut: CPointer<*>?): Int = proc(procs, 115, "UXTHEME.dll", "GetThemeTimingFunction").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(hTheme, iTimingFunctionId, address(pTimingFunction), cbSize.toInt(), address(pcbSizeOut))

fun GetThemeTimingFunction(hTheme: Long, iTimingFunctionId: Int, pTimingFunction: CValuesRef<*>?, cbSize: UInt, pcbSizeOut: CValuesRef<*>?): Int = memScoped { GetThemeTimingFunction(hTheme, iTimingFunctionId, pTimingFunction?.getPointer(this), cbSize, pcbSizeOut?.getPointer(this)) }

fun OpenThemeData(hwnd: CPointer<*>?, pszClassList: CPointer<*>?): Long = proc(procs, 116, "UXTHEME.dll", "OpenThemeData").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hwnd), address(pszClassList))

fun OpenThemeData(hwnd: CValuesRef<*>?, pszClassList: CValuesRef<*>?): Long = memScoped { OpenThemeData(hwnd?.getPointer(this), pszClassList?.getPointer(this)) }

fun OpenThemeDataEx(hwnd: CPointer<*>?, pszClassList: CPointer<*>?, dwFlags: UInt): Long = proc(procs, 117, "UXTHEME.dll", "OpenThemeDataEx").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(hwnd), address(pszClassList), dwFlags.toInt())

fun OpenThemeDataEx(hwnd: CValuesRef<*>?, pszClassList: CValuesRef<*>?, dwFlags: UInt): Long = memScoped { OpenThemeDataEx(hwnd?.getPointer(this), pszClassList?.getPointer(this), dwFlags) }

fun CloseThemeData(hTheme: Long): Int = proc(procs, 118, "UXTHEME.dll", "CloseThemeData").toCPointer<CFunction<(Long) -> Int>>()!!(hTheme)

fun DrawThemeBackground(hTheme: Long, hdc: CPointer<*>?, iPartId: Int, iStateId: Int, pRect: CPointer<*>?, pClipRect: CPointer<*>?): Int = proc(procs, 119, "UXTHEME.dll", "DrawThemeBackground").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(hTheme, address(hdc), iPartId, iStateId, address(pRect), address(pClipRect))

fun DrawThemeBackground(hTheme: Long, hdc: CValuesRef<*>?, iPartId: Int, iStateId: Int, pRect: CValuesRef<*>?, pClipRect: CValuesRef<*>?): Int = memScoped { DrawThemeBackground(hTheme, hdc?.getPointer(this), iPartId, iStateId, pRect?.getPointer(this), pClipRect?.getPointer(this)) }

fun DrawThemeBackgroundEx(hTheme: Long, hdc: CPointer<*>?, iPartId: Int, iStateId: Int, pRect: CPointer<*>?, pOptions: CPointer<*>?): Int = proc(procs, 120, "UXTHEME.dll", "DrawThemeBackgroundEx").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(hTheme, address(hdc), iPartId, iStateId, address(pRect), address(pOptions))

fun DrawThemeBackgroundEx(hTheme: Long, hdc: CValuesRef<*>?, iPartId: Int, iStateId: Int, pRect: CValuesRef<*>?, pOptions: CValuesRef<*>?): Int = memScoped { DrawThemeBackgroundEx(hTheme, hdc?.getPointer(this), iPartId, iStateId, pRect?.getPointer(this), pOptions?.getPointer(this)) }

fun DrawThemeText(hTheme: Long, hdc: CPointer<*>?, iPartId: Int, iStateId: Int, pszText: CPointer<*>?, cchText: Int, dwTextFlags: UInt, dwTextFlags2: UInt, pRect: CPointer<*>?): Int = proc(procs, 121, "UxTheme.dll", "DrawThemeText").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Int, Int, Long) -> Int>>()!!(hTheme, address(hdc), iPartId, iStateId, address(pszText), cchText, dwTextFlags.toInt(), dwTextFlags2.toInt(), address(pRect))

fun DrawThemeText(hTheme: Long, hdc: CValuesRef<*>?, iPartId: Int, iStateId: Int, pszText: CValuesRef<*>?, cchText: Int, dwTextFlags: UInt, dwTextFlags2: UInt, pRect: CValuesRef<*>?): Int = memScoped { DrawThemeText(hTheme, hdc?.getPointer(this), iPartId, iStateId, pszText?.getPointer(this), cchText, dwTextFlags, dwTextFlags2, pRect?.getPointer(this)) }

fun GetThemeBackgroundContentRect(hTheme: Long, hdc: CPointer<*>?, iPartId: Int, iStateId: Int, pBoundingRect: CPointer<*>?, pContentRect: CPointer<*>?): Int = proc(procs, 122, "UXTHEME.dll", "GetThemeBackgroundContentRect").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(hTheme, address(hdc), iPartId, iStateId, address(pBoundingRect), address(pContentRect))

fun GetThemeBackgroundContentRect(hTheme: Long, hdc: CValuesRef<*>?, iPartId: Int, iStateId: Int, pBoundingRect: CValuesRef<*>?, pContentRect: CValuesRef<*>?): Int = memScoped { GetThemeBackgroundContentRect(hTheme, hdc?.getPointer(this), iPartId, iStateId, pBoundingRect?.getPointer(this), pContentRect?.getPointer(this)) }

fun GetThemeBackgroundExtent(hTheme: Long, hdc: CPointer<*>?, iPartId: Int, iStateId: Int, pContentRect: CPointer<*>?, pExtentRect: CPointer<*>?): Int = proc(procs, 123, "UXTHEME.dll", "GetThemeBackgroundExtent").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(hTheme, address(hdc), iPartId, iStateId, address(pContentRect), address(pExtentRect))

fun GetThemeBackgroundExtent(hTheme: Long, hdc: CValuesRef<*>?, iPartId: Int, iStateId: Int, pContentRect: CValuesRef<*>?, pExtentRect: CValuesRef<*>?): Int = memScoped { GetThemeBackgroundExtent(hTheme, hdc?.getPointer(this), iPartId, iStateId, pContentRect?.getPointer(this), pExtentRect?.getPointer(this)) }

fun GetThemeBackgroundRegion(hTheme: Long, hdc: CPointer<*>?, iPartId: Int, iStateId: Int, pRect: CPointer<*>?, pRegion: CPointer<*>?): Int = proc(procs, 124, "UxTheme.dll", "GetThemeBackgroundRegion").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(hTheme, address(hdc), iPartId, iStateId, address(pRect), address(pRegion))

fun GetThemeBackgroundRegion(hTheme: Long, hdc: CValuesRef<*>?, iPartId: Int, iStateId: Int, pRect: CValuesRef<*>?, pRegion: CValuesRef<*>?): Int = memScoped { GetThemeBackgroundRegion(hTheme, hdc?.getPointer(this), iPartId, iStateId, pRect?.getPointer(this), pRegion?.getPointer(this)) }

fun GetThemePartSize(hTheme: Long, hdc: CPointer<*>?, iPartId: Int, iStateId: Int, prc: CPointer<*>?, eSize: Int, psz: CPointer<*>?): Int = proc(procs, 125, "UXTHEME.dll", "GetThemePartSize").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(hTheme, address(hdc), iPartId, iStateId, address(prc), eSize, address(psz))

fun GetThemePartSize(hTheme: Long, hdc: CValuesRef<*>?, iPartId: Int, iStateId: Int, prc: CValuesRef<*>?, eSize: Int, psz: CValuesRef<*>?): Int = memScoped { GetThemePartSize(hTheme, hdc?.getPointer(this), iPartId, iStateId, prc?.getPointer(this), eSize, psz?.getPointer(this)) }

fun GetThemeTextExtent(hTheme: Long, hdc: CPointer<*>?, iPartId: Int, iStateId: Int, pszText: CPointer<*>?, cchCharCount: Int, dwTextFlags: UInt, pBoundingRect: CPointer<*>?, pExtentRect: CPointer<*>?): Int = proc(procs, 126, "UxTheme.dll", "GetThemeTextExtent").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Int, Long, Long) -> Int>>()!!(hTheme, address(hdc), iPartId, iStateId, address(pszText), cchCharCount, dwTextFlags.toInt(), address(pBoundingRect), address(pExtentRect))

fun GetThemeTextExtent(hTheme: Long, hdc: CValuesRef<*>?, iPartId: Int, iStateId: Int, pszText: CValuesRef<*>?, cchCharCount: Int, dwTextFlags: UInt, pBoundingRect: CValuesRef<*>?, pExtentRect: CValuesRef<*>?): Int = memScoped { GetThemeTextExtent(hTheme, hdc?.getPointer(this), iPartId, iStateId, pszText?.getPointer(this), cchCharCount, dwTextFlags, pBoundingRect?.getPointer(this), pExtentRect?.getPointer(this)) }

fun GetThemeTextMetrics(hTheme: Long, hdc: CPointer<*>?, iPartId: Int, iStateId: Int, ptm: CPointer<*>?): Int = proc(procs, 127, "UxTheme.dll", "GetThemeTextMetrics").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(hTheme, address(hdc), iPartId, iStateId, address(ptm))

fun GetThemeTextMetrics(hTheme: Long, hdc: CValuesRef<*>?, iPartId: Int, iStateId: Int, ptm: CValuesRef<*>?): Int = memScoped { GetThemeTextMetrics(hTheme, hdc?.getPointer(this), iPartId, iStateId, ptm?.getPointer(this)) }

fun HitTestThemeBackground(hTheme: Long, hdc: CPointer<*>?, iPartId: Int, iStateId: Int, dwOptions: UInt, pRect: CPointer<*>?, hrgn: CPointer<*>?, ptTest: CValue<platform.windows.POINT>, pwHitTestCode: CPointer<*>?): Int = memScoped { proc(procs, 128, "UxTheme.dll", "HitTestThemeBackground").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long, Long) -> Int>>()!!(hTheme, address(hdc), iPartId, iStateId, dwOptions.toInt(), address(pRect), address(hrgn), byValue(ptTest.getPointer(this), sizeOf<platform.windows.POINT>()), address(pwHitTestCode)) }

fun HitTestThemeBackground(hTheme: Long, hdc: CValuesRef<*>?, iPartId: Int, iStateId: Int, dwOptions: UInt, pRect: CValuesRef<*>?, hrgn: CValuesRef<*>?, ptTest: CValue<platform.windows.POINT>, pwHitTestCode: CValuesRef<*>?): Int = memScoped { HitTestThemeBackground(hTheme, hdc?.getPointer(this), iPartId, iStateId, dwOptions, pRect?.getPointer(this), hrgn?.getPointer(this), ptTest, pwHitTestCode?.getPointer(this)) }

fun DrawThemeEdge(hTheme: Long, hdc: CPointer<*>?, iPartId: Int, iStateId: Int, pDestRect: CPointer<*>?, uEdge: UInt, uFlags: UInt, pContentRect: CPointer<*>?): Int = proc(procs, 129, "UxTheme.dll", "DrawThemeEdge").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Int, Long) -> Int>>()!!(hTheme, address(hdc), iPartId, iStateId, address(pDestRect), uEdge.toInt(), uFlags.toInt(), address(pContentRect))

fun DrawThemeEdge(hTheme: Long, hdc: CValuesRef<*>?, iPartId: Int, iStateId: Int, pDestRect: CValuesRef<*>?, uEdge: UInt, uFlags: UInt, pContentRect: CValuesRef<*>?): Int = memScoped { DrawThemeEdge(hTheme, hdc?.getPointer(this), iPartId, iStateId, pDestRect?.getPointer(this), uEdge, uFlags, pContentRect?.getPointer(this)) }

fun DrawThemeIcon(hTheme: Long, hdc: CPointer<*>?, iPartId: Int, iStateId: Int, pRect: CPointer<*>?, himl: Long, iImageIndex: Int): Int = proc(procs, 130, "UxTheme.dll", "DrawThemeIcon").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Int) -> Int>>()!!(hTheme, address(hdc), iPartId, iStateId, address(pRect), himl, iImageIndex)

fun DrawThemeIcon(hTheme: Long, hdc: CValuesRef<*>?, iPartId: Int, iStateId: Int, pRect: CValuesRef<*>?, himl: Long, iImageIndex: Int): Int = memScoped { DrawThemeIcon(hTheme, hdc?.getPointer(this), iPartId, iStateId, pRect?.getPointer(this), himl, iImageIndex) }

fun IsThemePartDefined(hTheme: Long, iPartId: Int, iStateId: Int): Int = proc(procs, 131, "UXTHEME.dll", "IsThemePartDefined").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(hTheme, iPartId, iStateId)

fun IsThemeBackgroundPartiallyTransparent(hTheme: Long, iPartId: Int, iStateId: Int): Int = proc(procs, 132, "UxTheme.dll", "IsThemeBackgroundPartiallyTransparent").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(hTheme, iPartId, iStateId)

fun GetThemeColor(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, pColor: CPointer<*>?): Int = proc(procs, 133, "UXTHEME.dll", "GetThemeColor").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(hTheme, iPartId, iStateId, iPropId, address(pColor))

fun GetThemeColor(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, pColor: CValuesRef<*>?): Int = memScoped { GetThemeColor(hTheme, iPartId, iStateId, iPropId, pColor?.getPointer(this)) }

fun GetThemeMetric(hTheme: Long, hdc: CPointer<*>?, iPartId: Int, iStateId: Int, iPropId: Int, piVal: CPointer<*>?): Int = proc(procs, 134, "UXTHEME.dll", "GetThemeMetric").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(hTheme, address(hdc), iPartId, iStateId, iPropId, address(piVal))

fun GetThemeMetric(hTheme: Long, hdc: CValuesRef<*>?, iPartId: Int, iStateId: Int, iPropId: Int, piVal: CValuesRef<*>?): Int = memScoped { GetThemeMetric(hTheme, hdc?.getPointer(this), iPartId, iStateId, iPropId, piVal?.getPointer(this)) }

fun GetThemeString(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, pszBuff: CPointer<*>?, cchMaxBuffChars: Int): Int = proc(procs, 135, "UxTheme.dll", "GetThemeString").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int) -> Int>>()!!(hTheme, iPartId, iStateId, iPropId, address(pszBuff), cchMaxBuffChars)

fun GetThemeString(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, pszBuff: CValuesRef<*>?, cchMaxBuffChars: Int): Int = memScoped { GetThemeString(hTheme, iPartId, iStateId, iPropId, pszBuff?.getPointer(this), cchMaxBuffChars) }

fun GetThemeBool(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, pfVal: CPointer<*>?): Int = proc(procs, 136, "UxTheme.dll", "GetThemeBool").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(hTheme, iPartId, iStateId, iPropId, address(pfVal))

fun GetThemeBool(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, pfVal: CValuesRef<*>?): Int = memScoped { GetThemeBool(hTheme, iPartId, iStateId, iPropId, pfVal?.getPointer(this)) }

fun GetThemeInt(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, piVal: CPointer<*>?): Int = proc(procs, 137, "UXTHEME.dll", "GetThemeInt").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(hTheme, iPartId, iStateId, iPropId, address(piVal))

fun GetThemeInt(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, piVal: CValuesRef<*>?): Int = memScoped { GetThemeInt(hTheme, iPartId, iStateId, iPropId, piVal?.getPointer(this)) }

fun GetThemeEnumValue(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, piVal: CPointer<*>?): Int = proc(procs, 138, "UXTHEME.dll", "GetThemeEnumValue").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(hTheme, iPartId, iStateId, iPropId, address(piVal))

fun GetThemeEnumValue(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, piVal: CValuesRef<*>?): Int = memScoped { GetThemeEnumValue(hTheme, iPartId, iStateId, iPropId, piVal?.getPointer(this)) }

fun GetThemePosition(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, pPoint: CPointer<*>?): Int = proc(procs, 139, "UXTHEME.dll", "GetThemePosition").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(hTheme, iPartId, iStateId, iPropId, address(pPoint))

fun GetThemePosition(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, pPoint: CValuesRef<*>?): Int = memScoped { GetThemePosition(hTheme, iPartId, iStateId, iPropId, pPoint?.getPointer(this)) }

fun GetThemeFont(hTheme: Long, hdc: CPointer<*>?, iPartId: Int, iStateId: Int, iPropId: Int, pFont: CPointer<*>?): Int = proc(procs, 140, "UXTHEME.dll", "GetThemeFont").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(hTheme, address(hdc), iPartId, iStateId, iPropId, address(pFont))

fun GetThemeFont(hTheme: Long, hdc: CValuesRef<*>?, iPartId: Int, iStateId: Int, iPropId: Int, pFont: CValuesRef<*>?): Int = memScoped { GetThemeFont(hTheme, hdc?.getPointer(this), iPartId, iStateId, iPropId, pFont?.getPointer(this)) }

fun GetThemeRect(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, pRect: CPointer<*>?): Int = proc(procs, 141, "UXTHEME.dll", "GetThemeRect").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(hTheme, iPartId, iStateId, iPropId, address(pRect))

fun GetThemeRect(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, pRect: CValuesRef<*>?): Int = memScoped { GetThemeRect(hTheme, iPartId, iStateId, iPropId, pRect?.getPointer(this)) }

fun GetThemeMargins(hTheme: Long, hdc: CPointer<*>?, iPartId: Int, iStateId: Int, iPropId: Int, prc: CPointer<*>?, pMargins: CPointer<*>?): Int = proc(procs, 142, "UXTHEME.dll", "GetThemeMargins").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(hTheme, address(hdc), iPartId, iStateId, iPropId, address(prc), address(pMargins))

fun GetThemeMargins(hTheme: Long, hdc: CValuesRef<*>?, iPartId: Int, iStateId: Int, iPropId: Int, prc: CValuesRef<*>?, pMargins: CValuesRef<*>?): Int = memScoped { GetThemeMargins(hTheme, hdc?.getPointer(this), iPartId, iStateId, iPropId, prc?.getPointer(this), pMargins?.getPointer(this)) }

fun GetThemeIntList(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, pIntList: CPointer<*>?): Int = proc(procs, 143, "UxTheme.dll", "GetThemeIntList").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(hTheme, iPartId, iStateId, iPropId, address(pIntList))

fun GetThemeIntList(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, pIntList: CValuesRef<*>?): Int = memScoped { GetThemeIntList(hTheme, iPartId, iStateId, iPropId, pIntList?.getPointer(this)) }

fun GetThemePropertyOrigin(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, pOrigin: CPointer<*>?): Int = proc(procs, 144, "UxTheme.dll", "GetThemePropertyOrigin").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(hTheme, iPartId, iStateId, iPropId, address(pOrigin))

fun GetThemePropertyOrigin(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, pOrigin: CValuesRef<*>?): Int = memScoped { GetThemePropertyOrigin(hTheme, iPartId, iStateId, iPropId, pOrigin?.getPointer(this)) }

fun SetWindowTheme(hwnd: CPointer<*>?, pszSubAppName: CPointer<*>?, pszSubIdList: CPointer<*>?): Int = proc(procs, 145, "UXTHEME.dll", "SetWindowTheme").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hwnd), address(pszSubAppName), address(pszSubIdList))

fun SetWindowTheme(hwnd: CValuesRef<*>?, pszSubAppName: CValuesRef<*>?, pszSubIdList: CValuesRef<*>?): Int = memScoped { SetWindowTheme(hwnd?.getPointer(this), pszSubAppName?.getPointer(this), pszSubIdList?.getPointer(this)) }

fun GetThemeFilename(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, pszThemeFileName: CPointer<*>?, cchMaxBuffChars: Int): Int = proc(procs, 146, "UxTheme.dll", "GetThemeFilename").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int) -> Int>>()!!(hTheme, iPartId, iStateId, iPropId, address(pszThemeFileName), cchMaxBuffChars)

fun GetThemeFilename(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, pszThemeFileName: CValuesRef<*>?, cchMaxBuffChars: Int): Int = memScoped { GetThemeFilename(hTheme, iPartId, iStateId, iPropId, pszThemeFileName?.getPointer(this), cchMaxBuffChars) }

fun GetThemeSysColor(hTheme: Long, iColorId: Int): UInt = proc(procs, 147, "UxTheme.dll", "GetThemeSysColor").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hTheme, iColorId).toUInt()

fun GetThemeSysColorBrush(hTheme: Long, iColorId: Int): COpaquePointer? = proc(procs, 148, "UxTheme.dll", "GetThemeSysColorBrush").toCPointer<CFunction<(Long, Int) -> Long>>()!!(hTheme, iColorId).toCPointer<COpaque>()

fun GetThemeSysBool(hTheme: Long, iBoolId: Int): Int = proc(procs, 149, "UxTheme.dll", "GetThemeSysBool").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hTheme, iBoolId)

fun GetThemeSysSize(hTheme: Long, iSizeId: Int): Int = proc(procs, 150, "UxTheme.dll", "GetThemeSysSize").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hTheme, iSizeId)

fun GetThemeSysFont(hTheme: Long, iFontId: Int, plf: CPointer<*>?): Int = proc(procs, 151, "UxTheme.dll", "GetThemeSysFont").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hTheme, iFontId, address(plf))

fun GetThemeSysFont(hTheme: Long, iFontId: Int, plf: CValuesRef<*>?): Int = memScoped { GetThemeSysFont(hTheme, iFontId, plf?.getPointer(this)) }

fun GetThemeSysString(hTheme: Long, iStringId: Int, pszStringBuff: CPointer<*>?, cchMaxStringChars: Int): Int = proc(procs, 152, "UxTheme.dll", "GetThemeSysString").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(hTheme, iStringId, address(pszStringBuff), cchMaxStringChars)

fun GetThemeSysString(hTheme: Long, iStringId: Int, pszStringBuff: CValuesRef<*>?, cchMaxStringChars: Int): Int = memScoped { GetThemeSysString(hTheme, iStringId, pszStringBuff?.getPointer(this), cchMaxStringChars) }

fun GetThemeSysInt(hTheme: Long, iIntId: Int, piValue: CPointer<*>?): Int = proc(procs, 153, "UxTheme.dll", "GetThemeSysInt").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(hTheme, iIntId, address(piValue))

fun GetThemeSysInt(hTheme: Long, iIntId: Int, piValue: CValuesRef<*>?): Int = memScoped { GetThemeSysInt(hTheme, iIntId, piValue?.getPointer(this)) }

fun IsThemeActive(): Int = proc(procs, 154, "UXTHEME.dll", "IsThemeActive").toCPointer<CFunction<() -> Int>>()!!()

fun IsAppThemed(): Int = proc(procs, 155, "UXTHEME.dll", "IsAppThemed").toCPointer<CFunction<() -> Int>>()!!()

fun GetWindowTheme(hwnd: CPointer<*>?): Long = proc(procs, 156, "UXTHEME.dll", "GetWindowTheme").toCPointer<CFunction<(Long) -> Long>>()!!(address(hwnd))

fun GetWindowTheme(hwnd: CValuesRef<*>?): Long = memScoped { GetWindowTheme(hwnd?.getPointer(this)) }

fun EnableThemeDialogTexture(hwnd: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 157, "UxTheme.dll", "EnableThemeDialogTexture").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hwnd), dwFlags.toInt())

fun EnableThemeDialogTexture(hwnd: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { EnableThemeDialogTexture(hwnd?.getPointer(this), dwFlags) }

fun IsThemeDialogTextureEnabled(hwnd: CPointer<*>?): Int = proc(procs, 158, "UxTheme.dll", "IsThemeDialogTextureEnabled").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd))

fun IsThemeDialogTextureEnabled(hwnd: CValuesRef<*>?): Int = memScoped { IsThemeDialogTextureEnabled(hwnd?.getPointer(this)) }

fun GetThemeAppProperties(): UInt = proc(procs, 159, "UXTHEME.dll", "GetThemeAppProperties").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SetThemeAppProperties(dwFlags: UInt): Unit = proc(procs, 160, "UxTheme.dll", "SetThemeAppProperties").toCPointer<CFunction<(Int) -> Unit>>()!!(dwFlags.toInt())

fun GetCurrentThemeName(pszThemeFileName: CPointer<*>?, cchMaxNameChars: Int, pszColorBuff: CPointer<*>?, cchMaxColorChars: Int, pszSizeBuff: CPointer<*>?, cchMaxSizeChars: Int): Int = proc(procs, 161, "UXTHEME.dll", "GetCurrentThemeName").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(pszThemeFileName), cchMaxNameChars, address(pszColorBuff), cchMaxColorChars, address(pszSizeBuff), cchMaxSizeChars)

fun GetCurrentThemeName(pszThemeFileName: CValuesRef<*>?, cchMaxNameChars: Int, pszColorBuff: CValuesRef<*>?, cchMaxColorChars: Int, pszSizeBuff: CValuesRef<*>?, cchMaxSizeChars: Int): Int = memScoped { GetCurrentThemeName(pszThemeFileName?.getPointer(this), cchMaxNameChars, pszColorBuff?.getPointer(this), cchMaxColorChars, pszSizeBuff?.getPointer(this), cchMaxSizeChars) }

fun GetThemeDocumentationProperty(pszThemeName: CPointer<*>?, pszPropertyName: CPointer<*>?, pszValueBuff: CPointer<*>?, cchMaxValChars: Int): Int = proc(procs, 162, "UxTheme.dll", "GetThemeDocumentationProperty").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(pszThemeName), address(pszPropertyName), address(pszValueBuff), cchMaxValChars)

fun GetThemeDocumentationProperty(pszThemeName: CValuesRef<*>?, pszPropertyName: CValuesRef<*>?, pszValueBuff: CValuesRef<*>?, cchMaxValChars: Int): Int = memScoped { GetThemeDocumentationProperty(pszThemeName?.getPointer(this), pszPropertyName?.getPointer(this), pszValueBuff?.getPointer(this), cchMaxValChars) }

fun DrawThemeParentBackground(hwnd: CPointer<*>?, hdc: CPointer<*>?, prc: CPointer<*>?): Int = proc(procs, 163, "UXTHEME.dll", "DrawThemeParentBackground").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hwnd), address(hdc), address(prc))

fun DrawThemeParentBackground(hwnd: CValuesRef<*>?, hdc: CValuesRef<*>?, prc: CValuesRef<*>?): Int = memScoped { DrawThemeParentBackground(hwnd?.getPointer(this), hdc?.getPointer(this), prc?.getPointer(this)) }

fun EnableTheming(fEnable: Int): Int = proc(procs, 164, "UxTheme.dll", "EnableTheming").toCPointer<CFunction<(Int) -> Int>>()!!(fEnable)

fun DrawThemeParentBackgroundEx(hwnd: CPointer<*>?, hdc: CPointer<*>?, dwFlags: UInt, prc: CPointer<*>?): Int = proc(procs, 165, "UxTheme.dll", "DrawThemeParentBackgroundEx").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hwnd), address(hdc), dwFlags.toInt(), address(prc))

fun DrawThemeParentBackgroundEx(hwnd: CValuesRef<*>?, hdc: CValuesRef<*>?, dwFlags: UInt, prc: CValuesRef<*>?): Int = memScoped { DrawThemeParentBackgroundEx(hwnd?.getPointer(this), hdc?.getPointer(this), dwFlags, prc?.getPointer(this)) }

fun SetWindowThemeAttribute(hwnd: CPointer<*>?, eAttribute: Int, pvAttribute: CPointer<*>?, cbAttribute: UInt): Int = proc(procs, 166, "UXTHEME.dll", "SetWindowThemeAttribute").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hwnd), eAttribute, address(pvAttribute), cbAttribute.toInt())

fun SetWindowThemeAttribute(hwnd: CValuesRef<*>?, eAttribute: Int, pvAttribute: CValuesRef<*>?, cbAttribute: UInt): Int = memScoped { SetWindowThemeAttribute(hwnd?.getPointer(this), eAttribute, pvAttribute?.getPointer(this), cbAttribute) }

fun DrawThemeTextEx(hTheme: Long, hdc: CPointer<*>?, iPartId: Int, iStateId: Int, pszText: CPointer<*>?, cchText: Int, dwTextFlags: UInt, pRect: CPointer<*>?, pOptions: CPointer<*>?): Int = proc(procs, 167, "UXTHEME.dll", "DrawThemeTextEx").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Int, Long, Long) -> Int>>()!!(hTheme, address(hdc), iPartId, iStateId, address(pszText), cchText, dwTextFlags.toInt(), address(pRect), address(pOptions))

fun DrawThemeTextEx(hTheme: Long, hdc: CValuesRef<*>?, iPartId: Int, iStateId: Int, pszText: CValuesRef<*>?, cchText: Int, dwTextFlags: UInt, pRect: CValuesRef<*>?, pOptions: CValuesRef<*>?): Int = memScoped { DrawThemeTextEx(hTheme, hdc?.getPointer(this), iPartId, iStateId, pszText?.getPointer(this), cchText, dwTextFlags, pRect?.getPointer(this), pOptions?.getPointer(this)) }

fun GetThemeBitmap(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, dwFlags: UInt, phBitmap: CPointer<*>?): Int = proc(procs, 168, "UXTHEME.dll", "GetThemeBitmap").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(hTheme, iPartId, iStateId, iPropId, dwFlags.toInt(), address(phBitmap))

fun GetThemeBitmap(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, dwFlags: UInt, phBitmap: CValuesRef<*>?): Int = memScoped { GetThemeBitmap(hTheme, iPartId, iStateId, iPropId, dwFlags, phBitmap?.getPointer(this)) }

fun GetThemeStream(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, ppvStream: CPointer<*>?, pcbStream: CPointer<*>?, hInst: CPointer<*>?): Int = proc(procs, 169, "UXTHEME.dll", "GetThemeStream").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(hTheme, iPartId, iStateId, iPropId, address(ppvStream), address(pcbStream), address(hInst))

fun GetThemeStream(hTheme: Long, iPartId: Int, iStateId: Int, iPropId: Int, ppvStream: CValuesRef<*>?, pcbStream: CValuesRef<*>?, hInst: CValuesRef<*>?): Int = memScoped { GetThemeStream(hTheme, iPartId, iStateId, iPropId, ppvStream?.getPointer(this), pcbStream?.getPointer(this), hInst?.getPointer(this)) }

fun BufferedPaintInit(): Int = proc(procs, 170, "UXTHEME.dll", "BufferedPaintInit").toCPointer<CFunction<() -> Int>>()!!()

fun BufferedPaintUnInit(): Int = proc(procs, 171, "UXTHEME.dll", "BufferedPaintUnInit").toCPointer<CFunction<() -> Int>>()!!()

fun BeginBufferedPaint(hdcTarget: CPointer<*>?, prcTarget: CPointer<*>?, dwFormat: Int, pPaintParams: CPointer<*>?, phdc: CPointer<*>?): Long = proc(procs, 172, "UXTHEME.dll", "BeginBufferedPaint").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Long>>()!!(address(hdcTarget), address(prcTarget), dwFormat, address(pPaintParams), address(phdc))

fun BeginBufferedPaint(hdcTarget: CValuesRef<*>?, prcTarget: CValuesRef<*>?, dwFormat: Int, pPaintParams: CValuesRef<*>?, phdc: CValuesRef<*>?): Long = memScoped { BeginBufferedPaint(hdcTarget?.getPointer(this), prcTarget?.getPointer(this), dwFormat, pPaintParams?.getPointer(this), phdc?.getPointer(this)) }

fun EndBufferedPaint(hBufferedPaint: Long, fUpdateTarget: Int): Int = proc(procs, 173, "UXTHEME.dll", "EndBufferedPaint").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hBufferedPaint, fUpdateTarget)

fun GetBufferedPaintTargetRect(hBufferedPaint: Long, prc: CPointer<*>?): Int = proc(procs, 174, "UxTheme.dll", "GetBufferedPaintTargetRect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hBufferedPaint, address(prc))

fun GetBufferedPaintTargetRect(hBufferedPaint: Long, prc: CValuesRef<*>?): Int = memScoped { GetBufferedPaintTargetRect(hBufferedPaint, prc?.getPointer(this)) }

fun GetBufferedPaintTargetDC(hBufferedPaint: Long): COpaquePointer? = proc(procs, 175, "UxTheme.dll", "GetBufferedPaintTargetDC").toCPointer<CFunction<(Long) -> Long>>()!!(hBufferedPaint).toCPointer<COpaque>()

fun GetBufferedPaintDC(hBufferedPaint: Long): COpaquePointer? = proc(procs, 176, "UxTheme.dll", "GetBufferedPaintDC").toCPointer<CFunction<(Long) -> Long>>()!!(hBufferedPaint).toCPointer<COpaque>()

fun GetBufferedPaintBits(hBufferedPaint: Long, ppbBuffer: CPointer<*>?, pcxRow: CPointer<*>?): Int = proc(procs, 177, "UXTHEME.dll", "GetBufferedPaintBits").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(hBufferedPaint, address(ppbBuffer), address(pcxRow))

fun GetBufferedPaintBits(hBufferedPaint: Long, ppbBuffer: CValuesRef<*>?, pcxRow: CValuesRef<*>?): Int = memScoped { GetBufferedPaintBits(hBufferedPaint, ppbBuffer?.getPointer(this), pcxRow?.getPointer(this)) }

fun BufferedPaintClear(hBufferedPaint: Long, prc: CPointer<*>?): Int = proc(procs, 178, "UXTHEME.dll", "BufferedPaintClear").toCPointer<CFunction<(Long, Long) -> Int>>()!!(hBufferedPaint, address(prc))

fun BufferedPaintClear(hBufferedPaint: Long, prc: CValuesRef<*>?): Int = memScoped { BufferedPaintClear(hBufferedPaint, prc?.getPointer(this)) }

fun BufferedPaintSetAlpha(hBufferedPaint: Long, prc: CPointer<*>?, alpha: UByte): Int = proc(procs, 179, "UxTheme.dll", "BufferedPaintSetAlpha").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(hBufferedPaint, address(prc), alpha.toInt())

fun BufferedPaintSetAlpha(hBufferedPaint: Long, prc: CValuesRef<*>?, alpha: UByte): Int = memScoped { BufferedPaintSetAlpha(hBufferedPaint, prc?.getPointer(this), alpha) }

fun BufferedPaintStopAllAnimations(hwnd: CPointer<*>?): Int = proc(procs, 180, "UXTHEME.dll", "BufferedPaintStopAllAnimations").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd))

fun BufferedPaintStopAllAnimations(hwnd: CValuesRef<*>?): Int = memScoped { BufferedPaintStopAllAnimations(hwnd?.getPointer(this)) }

fun BeginBufferedAnimation(hwnd: CPointer<*>?, hdcTarget: CPointer<*>?, prcTarget: CPointer<*>?, dwFormat: Int, pPaintParams: CPointer<*>?, pAnimationParams: CPointer<*>?, phdcFrom: CPointer<*>?, phdcTo: CPointer<*>?): Long = proc(procs, 181, "UxTheme.dll", "BeginBufferedAnimation").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Long>>()!!(address(hwnd), address(hdcTarget), address(prcTarget), dwFormat, address(pPaintParams), address(pAnimationParams), address(phdcFrom), address(phdcTo))

fun BeginBufferedAnimation(hwnd: CValuesRef<*>?, hdcTarget: CValuesRef<*>?, prcTarget: CValuesRef<*>?, dwFormat: Int, pPaintParams: CValuesRef<*>?, pAnimationParams: CValuesRef<*>?, phdcFrom: CValuesRef<*>?, phdcTo: CValuesRef<*>?): Long = memScoped { BeginBufferedAnimation(hwnd?.getPointer(this), hdcTarget?.getPointer(this), prcTarget?.getPointer(this), dwFormat, pPaintParams?.getPointer(this), pAnimationParams?.getPointer(this), phdcFrom?.getPointer(this), phdcTo?.getPointer(this)) }

fun EndBufferedAnimation(hbpAnimation: Long, fUpdateTarget: Int): Int = proc(procs, 182, "UxTheme.dll", "EndBufferedAnimation").toCPointer<CFunction<(Long, Int) -> Int>>()!!(hbpAnimation, fUpdateTarget)

fun BufferedPaintRenderAnimation(hwnd: CPointer<*>?, hdcTarget: CPointer<*>?): Int = proc(procs, 183, "UxTheme.dll", "BufferedPaintRenderAnimation").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(hdcTarget))

fun BufferedPaintRenderAnimation(hwnd: CValuesRef<*>?, hdcTarget: CValuesRef<*>?): Int = memScoped { BufferedPaintRenderAnimation(hwnd?.getPointer(this), hdcTarget?.getPointer(this)) }

fun IsCompositionActive(): Int = proc(procs, 184, "UXTHEME.dll", "IsCompositionActive").toCPointer<CFunction<() -> Int>>()!!()

fun GetThemeTransitionDuration(hTheme: Long, iPartId: Int, iStateIdFrom: Int, iStateIdTo: Int, iPropId: Int, pdwDuration: CPointer<*>?): Int = proc(procs, 185, "UxTheme.dll", "GetThemeTransitionDuration").toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(hTheme, iPartId, iStateIdFrom, iStateIdTo, iPropId, address(pdwDuration))

fun GetThemeTransitionDuration(hTheme: Long, iPartId: Int, iStateIdFrom: Int, iStateIdTo: Int, iPropId: Int, pdwDuration: CValuesRef<*>?): Int = memScoped { GetThemeTransitionDuration(hTheme, iPartId, iStateIdFrom, iStateIdTo, iPropId, pdwDuration?.getPointer(this)) }

fun CheckDlgButton(hDlg: CPointer<*>?, nIDButton: Int, uCheck: UInt): Int = proc(procs, 186, "USER32.dll", "CheckDlgButton").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hDlg), nIDButton, uCheck.toInt())

fun CheckDlgButton(hDlg: CValuesRef<*>?, nIDButton: Int, uCheck: UInt): Int = memScoped { CheckDlgButton(hDlg?.getPointer(this), nIDButton, uCheck) }

fun CheckRadioButton(hDlg: CPointer<*>?, nIDFirstButton: Int, nIDLastButton: Int, nIDCheckButton: Int): Int = proc(procs, 187, "USER32.dll", "CheckRadioButton").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(hDlg), nIDFirstButton, nIDLastButton, nIDCheckButton)

fun CheckRadioButton(hDlg: CValuesRef<*>?, nIDFirstButton: Int, nIDLastButton: Int, nIDCheckButton: Int): Int = memScoped { CheckRadioButton(hDlg?.getPointer(this), nIDFirstButton, nIDLastButton, nIDCheckButton) }

fun IsDlgButtonChecked(hDlg: CPointer<*>?, nIDButton: Int): UInt = proc(procs, 188, "USER32.dll", "IsDlgButtonChecked").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hDlg), nIDButton).toUInt()

fun IsDlgButtonChecked(hDlg: CValuesRef<*>?, nIDButton: Int): UInt = memScoped { IsDlgButtonChecked(hDlg?.getPointer(this), nIDButton) }

fun CreateSyntheticPointerDevice(pointerType: Int, maxCount: UInt, mode: Int): COpaquePointer? = proc(procs, 189, "USER32.dll", "CreateSyntheticPointerDevice").toCPointer<CFunction<(Int, Int, Int) -> Long>>()!!(pointerType, maxCount.toInt(), mode).toCPointer<COpaque>()

fun CreateSyntheticPointerDevice2(pParams: CPointer<*>?): COpaquePointer? = proc(procs, 190, "USER32.dll", "CreateSyntheticPointerDevice2").toCPointer<CFunction<(Long) -> Long>>()!!(address(pParams)).toCPointer<COpaque>()

fun CreateSyntheticPointerDevice2(pParams: CValuesRef<*>?): COpaquePointer? = memScoped { CreateSyntheticPointerDevice2(pParams?.getPointer(this)) }

fun RegisterTouchHitTestingWindow(hwnd: CPointer<*>?, value0: UInt): Int = proc(procs, 191, "USER32.dll", "RegisterTouchHitTestingWindow").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hwnd), value0.toInt())

fun RegisterTouchHitTestingWindow(hwnd: CValuesRef<*>?, value0: UInt): Int = memScoped { RegisterTouchHitTestingWindow(hwnd?.getPointer(this), value0) }

fun EvaluateProximityToRect(controlBoundingBox: CPointer<*>?, pHitTestingInput: CPointer<*>?, pProximityEval: CPointer<*>?): Int = proc(procs, 192, "USER32.dll", "EvaluateProximityToRect").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(controlBoundingBox), address(pHitTestingInput), address(pProximityEval))

fun EvaluateProximityToRect(controlBoundingBox: CValuesRef<*>?, pHitTestingInput: CValuesRef<*>?, pProximityEval: CValuesRef<*>?): Int = memScoped { EvaluateProximityToRect(controlBoundingBox?.getPointer(this), pHitTestingInput?.getPointer(this), pProximityEval?.getPointer(this)) }

fun EvaluateProximityToPolygon(numVertices: UInt, controlPolygon: CPointer<*>?, pHitTestingInput: CPointer<*>?, pProximityEval: CPointer<*>?): Int = proc(procs, 193, "USER32.dll", "EvaluateProximityToPolygon").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(numVertices.toInt(), address(controlPolygon), address(pHitTestingInput), address(pProximityEval))

fun EvaluateProximityToPolygon(numVertices: UInt, controlPolygon: CValuesRef<*>?, pHitTestingInput: CValuesRef<*>?, pProximityEval: CValuesRef<*>?): Int = memScoped { EvaluateProximityToPolygon(numVertices, controlPolygon?.getPointer(this), pHitTestingInput?.getPointer(this), pProximityEval?.getPointer(this)) }

fun PackTouchHitTestingProximityEvaluation(pHitTestingInput: CPointer<*>?, pProximityEval: CPointer<*>?): Long = proc(procs, 194, "USER32.dll", "PackTouchHitTestingProximityEvaluation").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(pHitTestingInput), address(pProximityEval))

fun PackTouchHitTestingProximityEvaluation(pHitTestingInput: CValuesRef<*>?, pProximityEval: CValuesRef<*>?): Long = memScoped { PackTouchHitTestingProximityEvaluation(pHitTestingInput?.getPointer(this), pProximityEval?.getPointer(this)) }

fun GetWindowFeedbackSetting(hwnd: CPointer<*>?, feedback: Int, dwFlags: UInt, pSize: CPointer<*>?, config: CPointer<*>?): Int = proc(procs, 195, "USER32.dll", "GetWindowFeedbackSetting").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hwnd), feedback, dwFlags.toInt(), address(pSize), address(config))

fun GetWindowFeedbackSetting(hwnd: CValuesRef<*>?, feedback: Int, dwFlags: UInt, pSize: CValuesRef<*>?, config: CValuesRef<*>?): Int = memScoped { GetWindowFeedbackSetting(hwnd?.getPointer(this), feedback, dwFlags, pSize?.getPointer(this), config?.getPointer(this)) }

fun SetWindowFeedbackSetting(hwnd: CPointer<*>?, feedback: Int, dwFlags: UInt, size: UInt, configuration: CPointer<*>?): Int = proc(procs, 196, "USER32.dll", "SetWindowFeedbackSetting").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(hwnd), feedback, dwFlags.toInt(), size.toInt(), address(configuration))

fun SetWindowFeedbackSetting(hwnd: CValuesRef<*>?, feedback: Int, dwFlags: UInt, size: UInt, configuration: CValuesRef<*>?): Int = memScoped { SetWindowFeedbackSetting(hwnd?.getPointer(this), feedback, dwFlags, size, configuration?.getPointer(this)) }

fun SetScrollPos(hWnd: CPointer<*>?, nBar: Int, nPos: Int, bRedraw: Int): Int = proc(procs, 197, "USER32.dll", "SetScrollPos").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(hWnd), nBar, nPos, bRedraw)

fun SetScrollPos(hWnd: CValuesRef<*>?, nBar: Int, nPos: Int, bRedraw: Int): Int = memScoped { SetScrollPos(hWnd?.getPointer(this), nBar, nPos, bRedraw) }

fun SetScrollRange(hWnd: CPointer<*>?, nBar: Int, nMinPos: Int, nMaxPos: Int, bRedraw: Int): Int = proc(procs, 198, "USER32.dll", "SetScrollRange").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(hWnd), nBar, nMinPos, nMaxPos, bRedraw)

fun SetScrollRange(hWnd: CValuesRef<*>?, nBar: Int, nMinPos: Int, nMaxPos: Int, bRedraw: Int): Int = memScoped { SetScrollRange(hWnd?.getPointer(this), nBar, nMinPos, nMaxPos, bRedraw) }

fun ShowScrollBar(hWnd: CPointer<*>?, wBar: Int, bShow: Int): Int = proc(procs, 199, "USER32.dll", "ShowScrollBar").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hWnd), wBar, bShow)

fun ShowScrollBar(hWnd: CValuesRef<*>?, wBar: Int, bShow: Int): Int = memScoped { ShowScrollBar(hWnd?.getPointer(this), wBar, bShow) }

fun EnableScrollBar(hWnd: CPointer<*>?, wSBflags: UInt, wArrows: UInt): Int = proc(procs, 200, "USER32.dll", "EnableScrollBar").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hWnd), wSBflags.toInt(), wArrows.toInt())

fun EnableScrollBar(hWnd: CValuesRef<*>?, wSBflags: UInt, wArrows: UInt): Int = memScoped { EnableScrollBar(hWnd?.getPointer(this), wSBflags, wArrows) }

fun DlgDirListA(hDlg: CPointer<*>?, lpPathSpec: CPointer<*>?, nIDListBox: Int, nIDStaticPath: Int, uFileType: UInt): Int = proc(procs, 201, "USER32.dll", "DlgDirListA").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(hDlg), address(lpPathSpec), nIDListBox, nIDStaticPath, uFileType.toInt())

fun DlgDirListA(hDlg: CValuesRef<*>?, lpPathSpec: CValuesRef<*>?, nIDListBox: Int, nIDStaticPath: Int, uFileType: UInt): Int = memScoped { DlgDirListA(hDlg?.getPointer(this), lpPathSpec?.getPointer(this), nIDListBox, nIDStaticPath, uFileType) }

fun DlgDirListW(hDlg: CPointer<*>?, lpPathSpec: CPointer<*>?, nIDListBox: Int, nIDStaticPath: Int, uFileType: UInt): Int = proc(procs, 202, "USER32.dll", "DlgDirListW").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(hDlg), address(lpPathSpec), nIDListBox, nIDStaticPath, uFileType.toInt())

fun DlgDirListW(hDlg: CValuesRef<*>?, lpPathSpec: CValuesRef<*>?, nIDListBox: Int, nIDStaticPath: Int, uFileType: UInt): Int = memScoped { DlgDirListW(hDlg?.getPointer(this), lpPathSpec?.getPointer(this), nIDListBox, nIDStaticPath, uFileType) }

fun DlgDirSelectExA(hwndDlg: CPointer<*>?, lpString: CPointer<*>?, chCount: Int, idListBox: Int): Int = proc(procs, 203, "USER32.dll", "DlgDirSelectExA").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hwndDlg), address(lpString), chCount, idListBox)

fun DlgDirSelectExA(hwndDlg: CValuesRef<*>?, lpString: CValuesRef<*>?, chCount: Int, idListBox: Int): Int = memScoped { DlgDirSelectExA(hwndDlg?.getPointer(this), lpString?.getPointer(this), chCount, idListBox) }

fun DlgDirSelectExW(hwndDlg: CPointer<*>?, lpString: CPointer<*>?, chCount: Int, idListBox: Int): Int = proc(procs, 204, "USER32.dll", "DlgDirSelectExW").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hwndDlg), address(lpString), chCount, idListBox)

fun DlgDirSelectExW(hwndDlg: CValuesRef<*>?, lpString: CValuesRef<*>?, chCount: Int, idListBox: Int): Int = memScoped { DlgDirSelectExW(hwndDlg?.getPointer(this), lpString?.getPointer(this), chCount, idListBox) }

fun DlgDirListComboBoxA(hDlg: CPointer<*>?, lpPathSpec: CPointer<*>?, nIDComboBox: Int, nIDStaticPath: Int, uFiletype: UInt): Int = proc(procs, 205, "USER32.dll", "DlgDirListComboBoxA").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(hDlg), address(lpPathSpec), nIDComboBox, nIDStaticPath, uFiletype.toInt())

fun DlgDirListComboBoxA(hDlg: CValuesRef<*>?, lpPathSpec: CValuesRef<*>?, nIDComboBox: Int, nIDStaticPath: Int, uFiletype: UInt): Int = memScoped { DlgDirListComboBoxA(hDlg?.getPointer(this), lpPathSpec?.getPointer(this), nIDComboBox, nIDStaticPath, uFiletype) }

fun DlgDirListComboBoxW(hDlg: CPointer<*>?, lpPathSpec: CPointer<*>?, nIDComboBox: Int, nIDStaticPath: Int, uFiletype: UInt): Int = proc(procs, 206, "USER32.dll", "DlgDirListComboBoxW").toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(hDlg), address(lpPathSpec), nIDComboBox, nIDStaticPath, uFiletype.toInt())

fun DlgDirListComboBoxW(hDlg: CValuesRef<*>?, lpPathSpec: CValuesRef<*>?, nIDComboBox: Int, nIDStaticPath: Int, uFiletype: UInt): Int = memScoped { DlgDirListComboBoxW(hDlg?.getPointer(this), lpPathSpec?.getPointer(this), nIDComboBox, nIDStaticPath, uFiletype) }

fun DlgDirSelectComboBoxExA(hwndDlg: CPointer<*>?, lpString: CPointer<*>?, cchOut: Int, idComboBox: Int): Int = proc(procs, 207, "USER32.dll", "DlgDirSelectComboBoxExA").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hwndDlg), address(lpString), cchOut, idComboBox)

fun DlgDirSelectComboBoxExA(hwndDlg: CValuesRef<*>?, lpString: CValuesRef<*>?, cchOut: Int, idComboBox: Int): Int = memScoped { DlgDirSelectComboBoxExA(hwndDlg?.getPointer(this), lpString?.getPointer(this), cchOut, idComboBox) }

fun DlgDirSelectComboBoxExW(hwndDlg: CPointer<*>?, lpString: CPointer<*>?, cchOut: Int, idComboBox: Int): Int = proc(procs, 208, "USER32.dll", "DlgDirSelectComboBoxExW").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hwndDlg), address(lpString), cchOut, idComboBox)

fun DlgDirSelectComboBoxExW(hwndDlg: CValuesRef<*>?, lpString: CValuesRef<*>?, cchOut: Int, idComboBox: Int): Int = memScoped { DlgDirSelectComboBoxExW(hwndDlg?.getPointer(this), lpString?.getPointer(this), cchOut, idComboBox) }

fun SetScrollInfo(hwnd: CPointer<*>?, nBar: Int, lpsi: CPointer<*>?, redraw: Int): Int = proc(procs, 209, "USER32.dll", "SetScrollInfo").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hwnd), nBar, address(lpsi), redraw)

fun SetScrollInfo(hwnd: CValuesRef<*>?, nBar: Int, lpsi: CValuesRef<*>?, redraw: Int): Int = memScoped { SetScrollInfo(hwnd?.getPointer(this), nBar, lpsi?.getPointer(this), redraw) }

fun GetComboBoxInfo(hwndCombo: CPointer<*>?, pcbi: CPointer<*>?): Int = proc(procs, 210, "USER32.dll", "GetComboBoxInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwndCombo), address(pcbi))

fun GetComboBoxInfo(hwndCombo: CValuesRef<*>?, pcbi: CValuesRef<*>?): Int = memScoped { GetComboBoxInfo(hwndCombo?.getPointer(this), pcbi?.getPointer(this)) }

fun GetListBoxInfo(hwnd: CPointer<*>?): UInt = proc(procs, 211, "USER32.dll", "GetListBoxInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd)).toUInt()

fun GetListBoxInfo(hwnd: CValuesRef<*>?): UInt = memScoped { GetListBoxInfo(hwnd?.getPointer(this)) }

fun RegisterPointerDeviceNotifications(window: CPointer<*>?, notifyRange: Int): Int = proc(procs, 212, "USER32.dll", "RegisterPointerDeviceNotifications").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(window), notifyRange)

fun RegisterPointerDeviceNotifications(window: CValuesRef<*>?, notifyRange: Int): Int = memScoped { RegisterPointerDeviceNotifications(window?.getPointer(this), notifyRange) }

typealias BACKGROUNDSTATES = Int

const val EBS_NORMAL: Int = 1

const val EBS_HOT: Int = 2

const val EBS_DISABLED: Int = 3

const val EBS_FOCUSED: Int = 4

const val EBS_READONLY: Int = 5

const val EBS_ASSIST: Int = 6

typealias BACKGROUNDWITHBORDERSTATES = Int

const val EBWBS_NORMAL: Int = 1

const val EBWBS_HOT: Int = 2

const val EBWBS_DISABLED: Int = 3

const val EBWBS_FOCUSED: Int = 4

typealias BALLOONSTATES = Int

const val TTBS_NORMAL: Int = 1

const val TTBS_LINK: Int = 2

typealias BALLOONSTEMSTATES = Int

const val TTBSS_POINTINGUPLEFTWALL: Int = 1

const val TTBSS_POINTINGUPCENTERED: Int = 2

const val TTBSS_POINTINGUPRIGHTWALL: Int = 3

const val TTBSS_POINTINGDOWNRIGHTWALL: Int = 4

const val TTBSS_POINTINGDOWNCENTERED: Int = 5

const val TTBSS_POINTINGDOWNLEFTWALL: Int = 6

typealias BARBACKGROUNDSTATES = Int

const val MB_ACTIVE: Int = 1

const val MB_INACTIVE: Int = 2

typealias BARITEMSTATES = Int

const val MBI_NORMAL: Int = 1

const val MBI_HOT: Int = 2

const val MBI_PUSHED: Int = 3

const val MBI_DISABLED: Int = 4

const val MBI_DISABLEDHOT: Int = 5

const val MBI_DISABLEDPUSHED: Int = 6

typealias BGTYPE = Int

const val BT_IMAGEFILE: Int = 0

const val BT_BORDERFILL: Int = 1

const val BT_NONE: Int = 2

typealias BODYSTATES = Int

const val FBS_NORMAL: Int = 1

const val FBS_EMPHASIZED: Int = 2

typealias BORDERSTATES = Int

const val CBB_NORMAL: Int = 1

const val CBB_HOT: Int = 2

const val CBB_FOCUSED: Int = 3

const val CBB_DISABLED: Int = 4

typealias BORDERTYPE = Int

const val BT_RECT: Int = 0

const val BT_ROUNDRECT: Int = 1

const val BT_ELLIPSE: Int = 2

typealias BORDER_HSCROLLSTATES = Int

const val LBPSH_NORMAL: Int = 1

const val LBPSH_FOCUSED: Int = 2

const val LBPSH_HOT: Int = 3

const val LBPSH_DISABLED: Int = 4

typealias BORDER_HVSCROLLSTATES = Int

const val LBPSHV_NORMAL: Int = 1

const val LBPSHV_FOCUSED: Int = 2

const val LBPSHV_HOT: Int = 3

const val LBPSHV_DISABLED: Int = 4

typealias BORDER_NOSCROLLSTATES = Int

const val LBPSN_NORMAL: Int = 1

const val LBPSN_FOCUSED: Int = 2

const val LBPSN_HOT: Int = 3

const val LBPSN_DISABLED: Int = 4

typealias BORDER_VSCROLLSTATES = Int

const val LBPSV_NORMAL: Int = 1

const val LBPSV_FOCUSED: Int = 2

const val LBPSV_HOT: Int = 3

const val LBPSV_DISABLED: Int = 4

class BP_ANIMATIONPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var style: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwDuration: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias BP_ANIMATIONSTYLE = Int

const val BPAS_NONE: Int = 0

const val BPAS_LINEAR: Int = 1

const val BPAS_CUBIC: Int = 2

const val BPAS_SINE: Int = 3

typealias BP_BUFFERFORMAT = Int

const val BPBF_COMPATIBLEBITMAP: Int = 0

const val BPBF_DIB: Int = 1

const val BPBF_TOPDOWNDIB: Int = 2

const val BPBF_TOPDOWNMONODIB: Int = 3

class BP_PAINTPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var prcExclude: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pBlendFunction: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias BP_PAINTPARAMS_FLAGS = UInt

const val BPPF_ERASE: UInt = 0x1u

const val BPPF_NOCLIP: UInt = 0x2u

const val BPPF_NONCLIENT: UInt = 0x4u

typealias BUTTONPARTS = Int

const val BP_PUSHBUTTON: Int = 1

const val BP_RADIOBUTTON: Int = 2

const val BP_CHECKBOX: Int = 3

const val BP_GROUPBOX: Int = 4

const val BP_USERBUTTON: Int = 5

const val BP_COMMANDLINK: Int = 6

const val BP_COMMANDLINKGLYPH: Int = 7

const val BP_RADIOBUTTON_HCDISABLED: Int = 8

const val BP_CHECKBOX_HCDISABLED: Int = 9

const val BP_GROUPBOX_HCDISABLED: Int = 10

const val BP_PUSHBUTTONDROPDOWN: Int = 11

class BUTTON_IMAGELIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var himl: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    val margin: platform.windows.RECT get() = memberAt(8L)
    var uAlign: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias BUTTON_IMAGELIST_ALIGN = UInt

const val BUTTON_IMAGELIST_ALIGN_LEFT: UInt = 0x0u

const val BUTTON_IMAGELIST_ALIGN_RIGHT: UInt = 0x1u

const val BUTTON_IMAGELIST_ALIGN_TOP: UInt = 0x2u

const val BUTTON_IMAGELIST_ALIGN_BOTTOM: UInt = 0x3u

const val BUTTON_IMAGELIST_ALIGN_CENTER: UInt = 0x4u

class BUTTON_SPLITINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var himlGlyph: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var uSplitStyle: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val size: platform.windows.SIZE get() = memberAt(20L)
}

typealias CAPTIONSTATES = Int

const val CS_ACTIVE: Int = 1

const val CS_INACTIVE: Int = 2

const val CS_DISABLED: Int = 3

class CCINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(384, 8)

    val szClass: CPointer<ByteVar> get() = arrayMemberAt(0L)
    var flOptions: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val szDesc: CPointer<ByteVar> get() = arrayMemberAt(36L)
    var cxDefault: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var cyDefault: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var flStyleDefault: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var flExtStyleDefault: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var flCtrlTypeMask: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    val szTextDefault: CPointer<ByteVar> get() = arrayMemberAt(88L)
    var cStyleFlags: Int
        get() = memberAt<IntVar>(344L).value
        set(value) {
            memberAt<IntVar>(344L).value = value
        }
    var aStyleFlags: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(352L).value
        set(value) {
            memberAt<COpaquePointerVar>(352L).value = value
        }
    var lpfnStyle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(360L).value
        set(value) {
            memberAt<COpaquePointerVar>(360L).value = value
        }
    var lpfnSizeToText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(368L).value
        set(value) {
            memberAt<COpaquePointerVar>(368L).value = value
        }
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(376L).value
        set(value) {
            memberAt<UIntVar>(376L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(380L).value
        set(value) {
            memberAt<UIntVar>(380L).value = value
        }
}

class CCINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(704, 8)

    val szClass: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var flOptions: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    val szDesc: CPointer<UShortVar> get() = arrayMemberAt(68L)
    var cxDefault: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var cyDefault: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var flStyleDefault: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var flExtStyleDefault: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var flCtrlTypeMask: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var cStyleFlags: Int
        get() = memberAt<IntVar>(152L).value
        set(value) {
            memberAt<IntVar>(152L).value = value
        }
    var aStyleFlags: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    val szTextDefault: CPointer<UShortVar> get() = arrayMemberAt(168L)
    var lpfnStyle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(680L).value
        set(value) {
            memberAt<COpaquePointerVar>(680L).value = value
        }
    var lpfnSizeToText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(688L).value
        set(value) {
            memberAt<COpaquePointerVar>(688L).value = value
        }
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(696L).value
        set(value) {
            memberAt<UIntVar>(696L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(700L).value
        set(value) {
            memberAt<UIntVar>(700L).value = value
        }
}

class CCSTYLEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(268, 4)

    var flStyle: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flExtStyle: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szText: CPointer<ByteVar> get() = arrayMemberAt(8L)
    var lgid: UShort
        get() = memberAt<UShortVar>(264L).value
        set(value) {
            memberAt<UShortVar>(264L).value = value
        }
    var wReserved1: UShort
        get() = memberAt<UShortVar>(266L).value
        set(value) {
            memberAt<UShortVar>(266L).value = value
        }
}

class CCSTYLEFLAGA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var flStyle: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flStyleMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pszStyle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CCSTYLEFLAGW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var flStyle: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flStyleMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pszStyle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CCSTYLEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(524, 4)

    var flStyle: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flExtStyle: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szText: CPointer<UShortVar> get() = arrayMemberAt(8L)
    var lgid: UShort
        get() = memberAt<UShortVar>(520L).value
        set(value) {
            memberAt<UShortVar>(520L).value = value
        }
    var wReserved1: UShort
        get() = memberAt<UShortVar>(522L).value
        set(value) {
            memberAt<UShortVar>(522L).value = value
        }
}

typealias CHECKBOXSTATES = Int

const val CBS_UNCHECKEDNORMAL: Int = 1

const val CBS_UNCHECKEDHOT: Int = 2

const val CBS_UNCHECKEDPRESSED: Int = 3

const val CBS_UNCHECKEDDISABLED: Int = 4

const val CBS_CHECKEDNORMAL: Int = 5

const val CBS_CHECKEDHOT: Int = 6

const val CBS_CHECKEDPRESSED: Int = 7

const val CBS_CHECKEDDISABLED: Int = 8

const val CBS_MIXEDNORMAL: Int = 9

const val CBS_MIXEDHOT: Int = 10

const val CBS_MIXEDPRESSED: Int = 11

const val CBS_MIXEDDISABLED: Int = 12

const val CBS_IMPLICITNORMAL: Int = 13

const val CBS_IMPLICITHOT: Int = 14

const val CBS_IMPLICITPRESSED: Int = 15

const val CBS_IMPLICITDISABLED: Int = 16

const val CBS_EXCLUDEDNORMAL: Int = 17

const val CBS_EXCLUDEDHOT: Int = 18

const val CBS_EXCLUDEDPRESSED: Int = 19

const val CBS_EXCLUDEDDISABLED: Int = 20

typealias CHEVRONSTATES = Int

const val CHEVS_NORMAL: Int = 1

const val CHEVS_HOT: Int = 2

const val CHEVS_PRESSED: Int = 3

typealias CHEVRONVERTSTATES = Int

const val CHEVSV_NORMAL: Int = 1

const val CHEVSV_HOT: Int = 2

const val CHEVSV_PRESSED: Int = 3

typealias CLOCKPARTS = Int

const val CLP_TIME: Int = 1

typealias CLOCKSTATES = Int

const val CLS_NORMAL: Int = 1

const val CLS_HOT: Int = 2

const val CLS_PRESSED: Int = 3

typealias CLOSEBUTTONSTATES = Int

const val CBS_NORMAL: Int = 1

const val CBS_HOT: Int = 2

const val CBS_PUSHED: Int = 3

const val CBS_DISABLED: Int = 4

typealias CLOSESTATES = Int

const val TTCS_NORMAL: Int = 1

const val TTCS_HOT: Int = 2

const val TTCS_PRESSED: Int = 3

typealias COLLAPSEBUTTONSTATES = Int

const val LVCB_NORMAL: Int = 1

const val LVCB_HOVER: Int = 2

const val LVCB_PUSHED: Int = 3

class COLORMAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var from: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var to: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class COLORSCHEME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var clrBtnHighlight: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var clrBtnShadow: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class COMBOBOXEXITEMA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iItem: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var iSelectedImage: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var iOverlay: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var iIndent: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
}

class COMBOBOXEXITEMW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iItem: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var iSelectedImage: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var iOverlay: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var iIndent: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
}

class COMBOBOXINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val rcItem: platform.windows.RECT get() = memberAt(4L)
    val rcButton: platform.windows.RECT get() = memberAt(20L)
    var stateButton: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var hwndCombo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hwndItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hwndList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

typealias COMBOBOXINFO_BUTTON_STATE = UInt

const val STATE_SYSTEM_INVISIBLE: UInt = 0x8000u

const val STATE_SYSTEM_PRESSED: UInt = 0x8u

const val STATE_SYSTEM_FOCUSABLE: UInt = 0x100000u

const val STATE_SYSTEM_OFFSCREEN: UInt = 0x10000u

const val STATE_SYSTEM_UNAVAILABLE: UInt = 0x1u

typealias COMBOBOXPARTS = Int

const val CP_DROPDOWNBUTTON: Int = 1

const val CP_BACKGROUND: Int = 2

const val CP_TRANSPARENTBACKGROUND: Int = 3

const val CP_BORDER: Int = 4

const val CP_READONLY: Int = 5

const val CP_DROPDOWNBUTTONRIGHT: Int = 6

const val CP_DROPDOWNBUTTONLEFT: Int = 7

const val CP_CUEBANNER: Int = 8

const val CP_DROPDOWNITEM: Int = 9

typealias COMBOBOXSTYLESTATES = Int

const val CBXS_NORMAL: Int = 1

const val CBXS_HOT: Int = 2

const val CBXS_PRESSED: Int = 3

const val CBXS_DISABLED: Int = 4

typealias COMBOBOX_EX_ITEM_FLAGS = UInt

const val CBEIF_DI_SETITEM: UInt = 0x10000000u

const val CBEIF_IMAGE: UInt = 0x2u

const val CBEIF_INDENT: UInt = 0x10u

const val CBEIF_LPARAM: UInt = 0x20u

const val CBEIF_OVERLAY: UInt = 0x8u

const val CBEIF_SELECTEDIMAGE: UInt = 0x4u

const val CBEIF_TEXT: UInt = 0x1u

typealias COMMANDLINKGLYPHSTATES = Int

const val CMDLGS_NORMAL: Int = 1

const val CMDLGS_HOT: Int = 2

const val CMDLGS_PRESSED: Int = 3

const val CMDLGS_DISABLED: Int = 4

const val CMDLGS_DEFAULTED: Int = 5

typealias COMMANDLINKSTATES = Int

const val CMDLS_NORMAL: Int = 1

const val CMDLS_HOT: Int = 2

const val CMDLS_PRESSED: Int = 3

const val CMDLS_DISABLED: Int = 4

const val CMDLS_DEFAULTED: Int = 5

const val CMDLS_DEFAULTED_ANIMATING: Int = 6

typealias COMMUNICATIONSPARTS = Int

const val CSST_TAB: Int = 1

class COMPAREITEMSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var CtlType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CtlID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hwndItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var itemID1: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var itemData1: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var itemID2: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var itemData2: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var dwLocaleId: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

typealias CONTENTALIGNMENT = Int

const val CA_LEFT: Int = 0

const val CA_CENTER: Int = 1

const val CA_RIGHT: Int = 2

typealias CONTENTAREASTATES = Int

const val AW_S_CONTENTAREA_NOMARGIN: Int = 1

typealias CONTENTLINKSTATES = Int

const val CPCL_NORMAL: Int = 1

const val CPCL_HOT: Int = 2

const val CPCL_PRESSED: Int = 3

const val CPCL_DISABLED: Int = 4

typealias CONTENTPANESTATES = Int

const val TDLGCPS_STANDALONE: Int = 1

typealias CONTROLLABELSTATES = Int

const val TS_CONTROLLABEL_NORMAL: Int = 1

const val TS_CONTROLLABEL_DISABLED: Int = 2

typealias CONTROLPANELPARTS = Int

const val CPANEL_NAVIGATIONPANE: Int = 1

const val CPANEL_CONTENTPANE: Int = 2

const val CPANEL_NAVIGATIONPANELABEL: Int = 3

const val CPANEL_CONTENTPANELABEL: Int = 4

const val CPANEL_TITLE: Int = 5

const val CPANEL_BODYTEXT: Int = 6

const val CPANEL_HELPLINK: Int = 7

const val CPANEL_TASKLINK: Int = 8

const val CPANEL_GROUPTEXT: Int = 9

const val CPANEL_CONTENTLINK: Int = 10

const val CPANEL_SECTIONTITLELINK: Int = 11

const val CPANEL_LARGECOMMANDAREA: Int = 12

const val CPANEL_SMALLCOMMANDAREA: Int = 13

const val CPANEL_BUTTON: Int = 14

const val CPANEL_MESSAGETEXT: Int = 15

const val CPANEL_NAVIGATIONPANELINE: Int = 16

const val CPANEL_CONTENTPANELINE: Int = 17

const val CPANEL_BANNERAREA: Int = 18

const val CPANEL_BODYTITLE: Int = 19

typealias COPYSTATES = Int

const val DDCOPY_HIGHLIGHT: Int = 1

const val DDCOPY_NOHIGHLIGHT: Int = 2

typealias CREATELINKSTATES = Int

const val DDCREATELINK_HIGHLIGHT: Int = 1

const val DDCREATELINK_NOHIGHLIGHT: Int = 2

typealias CUEBANNERSTATES = Int

const val CBCB_NORMAL: Int = 1

const val CBCB_HOT: Int = 2

const val CBCB_PRESSED: Int = 3

const val CBCB_DISABLED: Int = 4

typealias DATEBORDERSTATES = Int

const val DPDB_NORMAL: Int = 1

const val DPDB_HOT: Int = 2

const val DPDB_FOCUSED: Int = 3

const val DPDB_DISABLED: Int = 4

typealias DATEPICKERPARTS = Int

const val DP_DATETEXT: Int = 1

const val DP_DATEBORDER: Int = 2

const val DP_SHOWCALENDARBUTTONRIGHT: Int = 3

typealias DATETEXTSTATES = Int

const val DPDT_NORMAL: Int = 1

const val DPDT_DISABLED: Int = 2

const val DPDT_SELECTED: Int = 3

class DATETIMEPICKERINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val rcCheck: platform.windows.RECT get() = memberAt(4L)
    var stateCheck: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val rcButton: platform.windows.RECT get() = memberAt(24L)
    var stateButton: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var hwndEdit: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hwndUD: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var hwndDropDown: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class DELETEITEMSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var CtlType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CtlID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var itemID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hwndItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var itemData: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

typealias DLG_BUTTON_CHECK_STATE = UInt

const val BST_CHECKED: UInt = 0x1u

const val BST_INDETERMINATE: UInt = 0x2u

const val BST_UNCHECKED: UInt = 0x0u

typealias DLG_DIR_LIST_FILE_TYPE = UInt

const val DDL_ARCHIVE: UInt = 0x20u

const val DDL_DIRECTORY: UInt = 0x10u

const val DDL_DRIVES: UInt = 0x4000u

const val DDL_EXCLUSIVE: UInt = 0x8000u

const val DDL_HIDDEN: UInt = 0x2u

const val DDL_READONLY: UInt = 0x1u

const val DDL_READWRITE: UInt = 0x0u

const val DDL_SYSTEM: UInt = 0x4u

const val DDL_POSTMSGS: UInt = 0x2000u

typealias DOWNHORZSTATES = Int

const val DNHZS_NORMAL: Int = 1

const val DNHZS_HOT: Int = 2

const val DNHZS_PRESSED: Int = 3

const val DNHZS_DISABLED: Int = 4

typealias DOWNSTATES = Int

const val DNS_NORMAL: Int = 1

const val DNS_HOT: Int = 2

const val DNS_PRESSED: Int = 3

const val DNS_DISABLED: Int = 4

typealias DPAMM_MESSAGE = UInt

const val DPAMM_MERGE: UInt = 0x1u

const val DPAMM_DELETE: UInt = 0x2u

const val DPAMM_INSERT: UInt = 0x3u

class DPASTREAMINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var iPos: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pvItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DRAGDROPPARTS = Int

const val DD_COPY: Int = 1

const val DD_MOVE: Int = 2

const val DD_UPDATEMETADATA: Int = 3

const val DD_CREATELINK: Int = 4

const val DD_WARNING: Int = 5

const val DD_NONE: Int = 6

const val DD_IMAGEBG: Int = 7

const val DD_TEXTBG: Int = 8

class DRAGLISTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var uNotification: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hWnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val ptCursor: platform.windows.POINT get() = memberAt(16L)
}

typealias DRAGLISTINFO_NOTIFICATION_FLAGS = UInt

const val DL_BEGINDRAG: UInt = 0x485u

const val DL_CANCELDRAG: UInt = 0x488u

const val DL_DRAGGING: UInt = 0x486u

const val DL_DROPPED: UInt = 0x487u

class DRAWITEMSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var CtlType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CtlID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var itemID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var itemAction: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var itemState: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var hwndItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hDC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val rcItem: platform.windows.RECT get() = memberAt(40L)
    var itemData: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
}

typealias DRAWITEMSTRUCT_CTL_TYPE = UInt

const val ODT_BUTTON: UInt = 0x4u

const val ODT_COMBOBOX: UInt = 0x3u

const val ODT_LISTBOX: UInt = 0x2u

const val ODT_LISTVIEW: UInt = 0x66u

const val ODT_MENU: UInt = 0x1u

const val ODT_STATIC: UInt = 0x5u

const val ODT_TAB: UInt = 0x65u

typealias DRAW_THEME_PARENT_BACKGROUND_FLAGS = UInt

const val DTPB_WINDOWDC: UInt = 0x1u

const val DTPB_USECTLCOLORSTATIC: UInt = 0x2u

const val DTPB_USEERASEBKGND: UInt = 0x4u

typealias DROPDOWNBUTTONLEFTSTATES = Int

const val CBXSL_NORMAL: Int = 1

const val CBXSL_HOT: Int = 2

const val CBXSL_PRESSED: Int = 3

const val CBXSL_DISABLED: Int = 4

typealias DROPDOWNBUTTONRIGHTSTATES = Int

const val CBXSR_NORMAL: Int = 1

const val CBXSR_HOT: Int = 2

const val CBXSR_PRESSED: Int = 3

const val CBXSR_DISABLED: Int = 4

typealias DROPDOWNITEMSTATES = Int

const val CBDI_NORMAL: Int = 1

const val CBDI_HIGHLIGHTED: Int = 2

class DTBGOPTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val rcClip: platform.windows.RECT get() = memberAt(8L)
}

class DTTOPTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var crText: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var crBorder: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var crShadow: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var iTextShadowType: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val ptShadowOffset: platform.windows.POINT get() = memberAt(24L)
    var iBorderSize: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var iFontPropId: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var iColorPropId: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var iStateId: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var fApplyOverlay: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var iGlowSize: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var pfnDrawTextCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
}

typealias DTTOPTS_FLAGS = UInt

const val DTT_TEXTCOLOR: UInt = 0x1u

const val DTT_BORDERCOLOR: UInt = 0x2u

const val DTT_SHADOWCOLOR: UInt = 0x4u

const val DTT_SHADOWTYPE: UInt = 0x8u

const val DTT_SHADOWOFFSET: UInt = 0x10u

const val DTT_BORDERSIZE: UInt = 0x20u

const val DTT_FONTPROP: UInt = 0x40u

const val DTT_COLORPROP: UInt = 0x80u

const val DTT_STATEID: UInt = 0x100u

const val DTT_CALCRECT: UInt = 0x200u

const val DTT_APPLYOVERLAY: UInt = 0x400u

const val DTT_GLOWSIZE: UInt = 0x800u

const val DTT_CALLBACK: UInt = 0x1000u

const val DTT_COMPOSITED: UInt = 0x2000u

const val DTT_VALIDBITS: UInt = 0x2fffu

typealias EC_ENDOFLINE = Int

const val EC_ENDOFLINE_DETECTFROMCONTENT: Int = 0

const val EC_ENDOFLINE_CRLF: Int = 1

const val EC_ENDOFLINE_CR: Int = 2

const val EC_ENDOFLINE_LF: Int = 3

typealias EC_SEARCHWEB_ENTRYPOINT = Int

const val EC_SEARCHWEB_ENTRYPOINT_EXTERNAL: Int = 0

const val EC_SEARCHWEB_ENTRYPOINT_CONTEXTMENU: Int = 1

class EDITBALLOONTIP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var ttiIcon: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

typealias EDITBALLOONTIP_ICON = Int

const val TTI_ERROR: Int = 3

const val TTI_INFO: Int = 1

const val TTI_NONE: Int = 0

const val TTI_WARNING: Int = 2

const val TTI_INFO_LARGE: Int = 4

const val TTI_WARNING_LARGE: Int = 5

const val TTI_ERROR_LARGE: Int = 6

typealias EDITBORDER_HSCROLLSTATES = Int

const val EPSH_NORMAL: Int = 1

const val EPSH_HOT: Int = 2

const val EPSH_FOCUSED: Int = 3

const val EPSH_DISABLED: Int = 4

typealias EDITBORDER_HVSCROLLSTATES = Int

const val EPSHV_NORMAL: Int = 1

const val EPSHV_HOT: Int = 2

const val EPSHV_FOCUSED: Int = 3

const val EPSHV_DISABLED: Int = 4

typealias EDITBORDER_NOSCROLLSTATES = Int

const val EPSN_NORMAL: Int = 1

const val EPSN_HOT: Int = 2

const val EPSN_FOCUSED: Int = 3

const val EPSN_DISABLED: Int = 4

typealias EDITBORDER_VSCROLLSTATES = Int

const val EPSV_NORMAL: Int = 1

const val EPSV_HOT: Int = 2

const val EPSV_FOCUSED: Int = 3

const val EPSV_DISABLED: Int = 4

typealias EDITPARTS = Int

const val EP_EDITTEXT: Int = 1

const val EP_CARET: Int = 2

const val EP_BACKGROUND: Int = 3

const val EP_PASSWORD: Int = 4

const val EP_BACKGROUNDWITHBORDER: Int = 5

const val EP_EDITBORDER_NOSCROLL: Int = 6

const val EP_EDITBORDER_HSCROLL: Int = 7

const val EP_EDITBORDER_VSCROLL: Int = 8

const val EP_EDITBORDER_HVSCROLL: Int = 9

typealias EDITTEXTSTATES = Int

const val ETS_NORMAL: Int = 1

const val ETS_HOT: Int = 2

const val ETS_SELECTED: Int = 3

const val ETS_DISABLED: Int = 4

const val ETS_FOCUSED: Int = 5

const val ETS_READONLY: Int = 6

const val ETS_ASSIST: Int = 7

const val ETS_CUEBANNER: Int = 8

typealias EMPTYMARKUPPARTS = Int

const val EMP_MARKUPTEXT: Int = 1

typealias ENABLE_SCROLL_BAR_ARROWS = UInt

const val ESB_DISABLE_BOTH: UInt = 0x3u

const val ESB_DISABLE_DOWN: UInt = 0x2u

const val ESB_DISABLE_LEFT: UInt = 0x1u

const val ESB_DISABLE_LTUP: UInt = 0x1u

const val ESB_DISABLE_RIGHT: UInt = 0x2u

const val ESB_DISABLE_RTDN: UInt = 0x2u

const val ESB_DISABLE_UP: UInt = 0x1u

const val ESB_ENABLE_BOTH: UInt = 0x0u

typealias EXPANDBUTTONSTATES = Int

const val LVEB_NORMAL: Int = 1

const val LVEB_HOVER: Int = 2

const val LVEB_PUSHED: Int = 3

typealias EXPANDOBUTTONSTATES = Int

const val TDLGEBS_NORMAL: Int = 1

const val TDLGEBS_HOVER: Int = 2

const val TDLGEBS_PRESSED: Int = 3

const val TDLGEBS_EXPANDEDNORMAL: Int = 4

const val TDLGEBS_EXPANDEDHOVER: Int = 5

const val TDLGEBS_EXPANDEDPRESSED: Int = 6

const val TDLGEBS_NORMALDISABLED: Int = 7

const val TDLGEBS_EXPANDEDDISABLED: Int = 8

typealias EXPLORERBARPARTS = Int

const val EBP_HEADERBACKGROUND: Int = 1

const val EBP_HEADERCLOSE: Int = 2

const val EBP_HEADERPIN: Int = 3

const val EBP_IEBARMENU: Int = 4

const val EBP_NORMALGROUPBACKGROUND: Int = 5

const val EBP_NORMALGROUPCOLLAPSE: Int = 6

const val EBP_NORMALGROUPEXPAND: Int = 7

const val EBP_NORMALGROUPHEAD: Int = 8

const val EBP_SPECIALGROUPBACKGROUND: Int = 9

const val EBP_SPECIALGROUPCOLLAPSE: Int = 10

const val EBP_SPECIALGROUPEXPAND: Int = 11

const val EBP_SPECIALGROUPHEAD: Int = 12

typealias FEEDBACK_TYPE = Int

const val FEEDBACK_TOUCH_CONTACTVISUALIZATION: Int = 1

const val FEEDBACK_PEN_BARRELVISUALIZATION: Int = 2

const val FEEDBACK_PEN_TAP: Int = 3

const val FEEDBACK_PEN_DOUBLETAP: Int = 4

const val FEEDBACK_PEN_PRESSANDHOLD: Int = 5

const val FEEDBACK_PEN_RIGHTTAP: Int = 6

const val FEEDBACK_TOUCH_TAP: Int = 7

const val FEEDBACK_TOUCH_DOUBLETAP: Int = 8

const val FEEDBACK_TOUCH_PRESSANDHOLD: Int = 9

const val FEEDBACK_TOUCH_RIGHTTAP: Int = 10

const val FEEDBACK_GESTURE_PRESSANDTAP: Int = 11

const val FEEDBACK_MAX: Int = -1

typealias FILLSTATES = Int

const val PBFS_NORMAL: Int = 1

const val PBFS_ERROR: Int = 2

const val PBFS_PAUSED: Int = 3

const val PBFS_PARTIAL: Int = 4

typealias FILLTYPE = Int

const val FT_SOLID: Int = 0

const val FT_VERTGRADIENT: Int = 1

const val FT_HORZGRADIENT: Int = 2

const val FT_RADIALGRADIENT: Int = 3

const val FT_TILEIMAGE: Int = 4

typealias FILLVERTSTATES = Int

const val PBFVS_NORMAL: Int = 1

const val PBFVS_ERROR: Int = 2

const val PBFVS_PAUSED: Int = 3

const val PBFVS_PARTIAL: Int = 4

typealias FLYOUTPARTS = Int

const val FLYOUT_HEADER: Int = 1

const val FLYOUT_BODY: Int = 2

const val FLYOUT_LABEL: Int = 3

const val FLYOUT_LINK: Int = 4

const val FLYOUT_DIVIDER: Int = 5

const val FLYOUT_WINDOW: Int = 6

const val FLYOUT_LINKAREA: Int = 7

const val FLYOUT_LINKHEADER: Int = 8

typealias FRAMEBOTTOMSTATES = Int

const val FRB_ACTIVE: Int = 1

const val FRB_INACTIVE: Int = 2

typealias FRAMELEFTSTATES = Int

const val FRL_ACTIVE: Int = 1

const val FRL_INACTIVE: Int = 2

typealias FRAMERIGHTSTATES = Int

const val FRR_ACTIVE: Int = 1

const val FRR_INACTIVE: Int = 2

typealias FRAMESTATES = Int

const val FS_ACTIVE: Int = 1

const val FS_INACTIVE: Int = 2

typealias GET_THEME_BITMAP_FLAGS = UInt

const val GBF_DIRECT: UInt = 0x1u

const val GBF_COPY: UInt = 0x2u

const val GBF_VALIDBITS: UInt = 0x3u

typealias GLYPHFONTSIZINGTYPE = Int

const val GFST_NONE: Int = 0

const val GFST_SIZE: Int = 1

const val GFST_DPI: Int = 2

typealias GLYPHSTATES = Int

const val GLPS_CLOSED: Int = 1

const val GLPS_OPENED: Int = 2

typealias GLYPHTYPE = Int

const val GT_NONE: Int = 0

const val GT_IMAGEGLYPH: Int = 1

const val GT_FONTGLYPH: Int = 2

typealias GRIDCELLBACKGROUNDSTATES = Int

const val MCGCB_SELECTED: Int = 1

const val MCGCB_HOT: Int = 2

const val MCGCB_SELECTEDHOT: Int = 3

const val MCGCB_SELECTEDNOTFOCUSED: Int = 4

const val MCGCB_TODAY: Int = 5

const val MCGCB_TODAYSELECTED: Int = 6

typealias GRIDCELLSTATES = Int

const val MCGC_HOT: Int = 1

const val MCGC_HASSTATE: Int = 2

const val MCGC_HASSTATEHOT: Int = 3

const val MCGC_TODAY: Int = 4

const val MCGC_TODAYSELECTED: Int = 5

const val MCGC_SELECTED: Int = 6

const val MCGC_SELECTEDHOT: Int = 7

typealias GRIDCELLUPPERSTATES = Int

const val MCGCU_HOT: Int = 1

const val MCGCU_HASSTATE: Int = 2

const val MCGCU_HASSTATEHOT: Int = 3

const val MCGCU_SELECTED: Int = 4

const val MCGCU_SELECTEDHOT: Int = 5

typealias GRIPPERSTATES = Int

const val TSGS_NORMAL: Int = 1

const val TSGS_CENTERED: Int = 2

typealias GROUPBOXSTATES = Int

const val GBS_NORMAL: Int = 1

const val GBS_DISABLED: Int = 2

typealias GROUPHEADERLINESTATES = Int

const val LVGHL_OPEN: Int = 1

const val LVGHL_OPENHOT: Int = 2

const val LVGHL_OPENSELECTED: Int = 3

const val LVGHL_OPENSELECTEDHOT: Int = 4

const val LVGHL_OPENSELECTEDNOTFOCUSED: Int = 5

const val LVGHL_OPENSELECTEDNOTFOCUSEDHOT: Int = 6

const val LVGHL_OPENMIXEDSELECTION: Int = 7

const val LVGHL_OPENMIXEDSELECTIONHOT: Int = 8

const val LVGHL_CLOSE: Int = 9

const val LVGHL_CLOSEHOT: Int = 10

const val LVGHL_CLOSESELECTED: Int = 11

const val LVGHL_CLOSESELECTEDHOT: Int = 12

const val LVGHL_CLOSESELECTEDNOTFOCUSED: Int = 13

const val LVGHL_CLOSESELECTEDNOTFOCUSEDHOT: Int = 14

const val LVGHL_CLOSEMIXEDSELECTION: Int = 15

const val LVGHL_CLOSEMIXEDSELECTIONHOT: Int = 16

typealias GROUPHEADERSTATES = Int

const val LVGH_OPEN: Int = 1

const val LVGH_OPENHOT: Int = 2

const val LVGH_OPENSELECTED: Int = 3

const val LVGH_OPENSELECTEDHOT: Int = 4

const val LVGH_OPENSELECTEDNOTFOCUSED: Int = 5

const val LVGH_OPENSELECTEDNOTFOCUSEDHOT: Int = 6

const val LVGH_OPENMIXEDSELECTION: Int = 7

const val LVGH_OPENMIXEDSELECTIONHOT: Int = 8

const val LVGH_CLOSE: Int = 9

const val LVGH_CLOSEHOT: Int = 10

const val LVGH_CLOSESELECTED: Int = 11

const val LVGH_CLOSESELECTEDHOT: Int = 12

const val LVGH_CLOSESELECTEDNOTFOCUSED: Int = 13

const val LVGH_CLOSESELECTEDNOTFOCUSEDHOT: Int = 14

const val LVGH_CLOSEMIXEDSELECTION: Int = 15

const val LVGH_CLOSEMIXEDSELECTIONHOT: Int = 16

typealias HALIGN = Int

const val HA_LEFT: Int = 0

const val HA_CENTER: Int = 1

const val HA_RIGHT: Int = 2

class HDHITTESTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val pt: platform.windows.POINT get() = memberAt(0L)
    var flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var iItem: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class HDITEMA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cxy: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hbm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var fmt: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var iOrder: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var type: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pvFilter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var state: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

class HDITEMW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cxy: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hbm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var fmt: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var iOrder: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var type: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pvFilter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var state: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

typealias HDI_MASK = UInt

const val HDI_WIDTH: UInt = 0x1u

const val HDI_HEIGHT: UInt = 0x1u

const val HDI_TEXT: UInt = 0x2u

const val HDI_FORMAT: UInt = 0x4u

const val HDI_LPARAM: UInt = 0x8u

const val HDI_BITMAP: UInt = 0x10u

const val HDI_IMAGE: UInt = 0x20u

const val HDI_DI_SETITEM: UInt = 0x40u

const val HDI_ORDER: UInt = 0x80u

const val HDI_FILTER: UInt = 0x100u

const val HDI_STATE: UInt = 0x200u

class HDLAYOUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var prc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwpos: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias HDPA = Long

typealias HDSA = Long

class HD_TEXTFILTERA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class HD_TEXTFILTERW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias HEADERAREASTATES = Int

const val AW_S_HEADERAREA_NOMARGIN: Int = 1

typealias HEADERCLOSESTATES = Int

const val EBHC_NORMAL: Int = 1

const val EBHC_HOT: Int = 2

const val EBHC_PRESSED: Int = 3

typealias HEADERDROPDOWNFILTERSTATES = Int

const val HDDFS_NORMAL: Int = 1

const val HDDFS_SOFTHOT: Int = 2

const val HDDFS_HOT: Int = 3

typealias HEADERDROPDOWNSTATES = Int

const val HDDS_NORMAL: Int = 1

const val HDDS_SOFTHOT: Int = 2

const val HDDS_HOT: Int = 3

typealias HEADERITEMLEFTSTATES = Int

const val HILS_NORMAL: Int = 1

const val HILS_HOT: Int = 2

const val HILS_PRESSED: Int = 3

typealias HEADERITEMRIGHTSTATES = Int

const val HIRS_NORMAL: Int = 1

const val HIRS_HOT: Int = 2

const val HIRS_PRESSED: Int = 3

typealias HEADERITEMSTATES = Int

const val HIS_NORMAL: Int = 1

const val HIS_HOT: Int = 2

const val HIS_PRESSED: Int = 3

const val HIS_SORTEDNORMAL: Int = 4

const val HIS_SORTEDHOT: Int = 5

const val HIS_SORTEDPRESSED: Int = 6

const val HIS_ICONNORMAL: Int = 7

const val HIS_ICONHOT: Int = 8

const val HIS_ICONPRESSED: Int = 9

const val HIS_ICONSORTEDNORMAL: Int = 10

const val HIS_ICONSORTEDHOT: Int = 11

const val HIS_ICONSORTEDPRESSED: Int = 12

typealias HEADEROVERFLOWSTATES = Int

const val HOFS_NORMAL: Int = 1

const val HOFS_HOT: Int = 2

typealias HEADERPARTS = Int

const val HP_HEADERITEM: Int = 1

const val HP_HEADERITEMLEFT: Int = 2

const val HP_HEADERITEMRIGHT: Int = 3

const val HP_HEADERSORTARROW: Int = 4

const val HP_HEADERDROPDOWN: Int = 5

const val HP_HEADERDROPDOWNFILTER: Int = 6

const val HP_HEADEROVERFLOW: Int = 7

typealias HEADERPINSTATES = Int

const val EBHP_NORMAL: Int = 1

const val EBHP_HOT: Int = 2

const val EBHP_PRESSED: Int = 3

const val EBHP_SELECTEDNORMAL: Int = 4

const val EBHP_SELECTEDHOT: Int = 5

const val EBHP_SELECTEDPRESSED: Int = 6

typealias HEADERSORTARROWSTATES = Int

const val HSAS_SORTEDUP: Int = 1

const val HSAS_SORTEDDOWN: Int = 2

typealias HEADERSTYLESTATES = Int

const val HBG_DETAILS: Int = 1

const val HBG_ICON: Int = 2

typealias HEADER_CONTROL_FORMAT_FLAGS = Int

const val HDF_LEFT: Int = 0

const val HDF_RIGHT: Int = 1

const val HDF_CENTER: Int = 2

const val HDF_JUSTIFYMASK: Int = 3

const val HDF_RTLREADING: Int = 4

const val HDF_BITMAP: Int = 8192

const val HDF_STRING: Int = 16384

const val HDF_OWNERDRAW: Int = 32768

const val HDF_IMAGE: Int = 2048

const val HDF_BITMAP_ON_RIGHT: Int = 4096

const val HDF_SORTUP: Int = 1024

const val HDF_SORTDOWN: Int = 512

const val HDF_CHECKBOX: Int = 64

const val HDF_CHECKED: Int = 128

const val HDF_FIXEDWIDTH: Int = 256

const val HDF_SPLITBUTTON: Int = 16777216

typealias HEADER_CONTROL_FORMAT_STATE = UInt

const val HDIS_FOCUSED: UInt = 0x1u

typealias HEADER_CONTROL_FORMAT_TYPE = UInt

const val HDFT_ISSTRING: UInt = 0x0u

const val HDFT_ISNUMBER: UInt = 0x1u

const val HDFT_ISDATE: UInt = 0x2u

const val HDFT_HASNOVALUE: UInt = 0x8000u

typealias HEADER_CONTROL_NOTIFICATION_BUTTON = Int

const val HEADER_CONTROL_NOTIFICATION_BUTTON_LEFT: Int = 0

const val HEADER_CONTROL_NOTIFICATION_BUTTON_RIGHT: Int = 1

const val HEADER_CONTROL_NOTIFICATION_BUTTON_MIDDLE: Int = 2

typealias HEADER_HITTEST_INFO_FLAGS = UInt

const val HHT_NOWHERE: UInt = 0x1u

const val HHT_ONHEADER: UInt = 0x2u

const val HHT_ONDIVIDER: UInt = 0x4u

const val HHT_ONDIVOPEN: UInt = 0x8u

const val HHT_ONFILTER: UInt = 0x10u

const val HHT_ONFILTERBUTTON: UInt = 0x20u

const val HHT_ABOVE: UInt = 0x100u

const val HHT_BELOW: UInt = 0x200u

const val HHT_TORIGHT: UInt = 0x400u

const val HHT_TOLEFT: UInt = 0x800u

const val HHT_ONITEMSTATEICON: UInt = 0x1000u

const val HHT_ONDROPDOWN: UInt = 0x2000u

const val HHT_ONOVERFLOW: UInt = 0x4000u

typealias HELPBUTTONSTATES = Int

const val HBS_NORMAL: Int = 1

const val HBS_HOT: Int = 2

const val HBS_PUSHED: Int = 3

const val HBS_DISABLED: Int = 4

typealias HELPLINKSTATES = Int

const val CPHL_NORMAL: Int = 1

const val CPHL_HOT: Int = 2

const val CPHL_PRESSED: Int = 3

const val CPHL_DISABLED: Int = 4

typealias HIMAGELIST = Long

typealias HIT_TEST_BACKGROUND_OPTIONS = UInt

const val HTTB_BACKGROUNDSEG: UInt = 0x0u

const val HTTB_FIXEDBORDER: UInt = 0x2u

const val HTTB_CAPTION: UInt = 0x4u

const val HTTB_RESIZINGBORDER_LEFT: UInt = 0x10u

const val HTTB_RESIZINGBORDER_TOP: UInt = 0x20u

const val HTTB_RESIZINGBORDER_RIGHT: UInt = 0x40u

const val HTTB_RESIZINGBORDER_BOTTOM: UInt = 0x80u

const val HTTB_RESIZINGBORDER: UInt = 0xf0u

const val HTTB_SIZINGTEMPLATE: UInt = 0x100u

const val HTTB_SYSTEMSIZINGMARGINS: UInt = 0x200u

typealias HORZSCROLLSTATES = Int

const val HSS_NORMAL: Int = 1

const val HSS_HOT: Int = 2

const val HSS_PUSHED: Int = 3

const val HSS_DISABLED: Int = 4

typealias HORZTHUMBSTATES = Int

const val HTS_NORMAL: Int = 1

const val HTS_HOT: Int = 2

const val HTS_PUSHED: Int = 3

const val HTS_DISABLED: Int = 4

typealias HOTGLYPHSTATES = Int

const val HGLPS_CLOSED: Int = 1

const val HGLPS_OPENED: Int = 2

typealias HOVERBACKGROUNDSTATES = Int

const val UTS_NORMAL: Int = 1

const val UTS_HOT: Int = 2

const val UTS_PRESSED: Int = 3

typealias HPROPSHEETPAGE = COpaquePointer?

typealias HTHEME = Long

typealias HTREEITEM = Long

typealias HYPERLINKSTATES = Int

const val HLS_NORMALTEXT: Int = 1

const val HLS_LINKTEXT: Int = 2

typealias HYPERLINKTEXTSTATES = Int

const val TS_HYPERLINK_NORMAL: Int = 1

const val TS_HYPERLINK_HOT: Int = 2

const val TS_HYPERLINK_PRESSED: Int = 3

const val TS_HYPERLINK_DISABLED: Int = 4

typealias ICONEFFECT = Int

const val ICE_NONE: Int = 0

const val ICE_GLOW: Int = 1

const val ICE_SHADOW: Int = 2

const val ICE_PULSE: Int = 3

const val ICE_ALPHA: Int = 4

typealias IEBARMENUSTATES = Int

const val EBM_NORMAL: Int = 1

const val EBM_HOT: Int = 2

const val EBM_PRESSED: Int = 3

private fun abiIImageList_3_68182(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIImageList_4_68183(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIImageList_5(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIImageList_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIImageList_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIImageList_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageList_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIImageList_10(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIImageList_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIImageList_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(self), a0, address(a1), a2, a3.toInt())

private fun abiIImageList_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: Int, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), a2, a3, a4, address(a5), address(a6))

private fun abiIImageList_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIImageList_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIImageList_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIImageList_17(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIImageList_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageList_19(self: COpaquePointer?, a0: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIImageList_20(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIImageList_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageList_22(self: COpaquePointer?, a0: Int, a1: Int, a2: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiIImageList_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIImageList_24(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIImageList_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageList_26(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIImageList_27(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2, a3)

private fun abiIImageList_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIImageList_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIImageList_30(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIImageList_31(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IImageList(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Add(hbmImage: CPointer<*>?, hbmMask: CPointer<*>?, pi: CPointer<*>?): Int = checkHresult(abiIImageList_3_68182(ptr, hbmImage, hbmMask, pi))
    fun Add(hbmImage: CValuesRef<*>?, hbmMask: CValuesRef<*>?, pi: CValuesRef<*>?): Int = memScoped { Add(hbmImage?.getPointer(this), hbmMask?.getPointer(this), pi?.getPointer(this)) }
    fun ReplaceIcon(i: Int, hicon: CPointer<*>?, pi: CPointer<*>?): Int = checkHresult(abiIImageList_4_68183(ptr, i, hicon, pi))
    fun ReplaceIcon(i: Int, hicon: CValuesRef<*>?, pi: CValuesRef<*>?): Int = memScoped { ReplaceIcon(i, hicon?.getPointer(this), pi?.getPointer(this)) }
    fun SetOverlayImage(iImage: Int, iOverlay: Int): Int = checkHresult(abiIImageList_5(ptr, iImage, iOverlay))
    fun Replace(i: Int, hbmImage: CPointer<*>?, hbmMask: CPointer<*>?): Int = checkHresult(abiIImageList_6(ptr, i, hbmImage, hbmMask))
    fun Replace(i: Int, hbmImage: CValuesRef<*>?, hbmMask: CValuesRef<*>?): Int = memScoped { Replace(i, hbmImage?.getPointer(this), hbmMask?.getPointer(this)) }
    fun AddMasked(hbmImage: CPointer<*>?, crMask: UInt, pi: CPointer<*>?): Int = checkHresult(abiIImageList_7(ptr, hbmImage, crMask, pi))
    fun AddMasked(hbmImage: CValuesRef<*>?, crMask: UInt, pi: CValuesRef<*>?): Int = memScoped { AddMasked(hbmImage?.getPointer(this), crMask, pi?.getPointer(this)) }
    fun Draw(pimldp: CPointer<*>?): Int = checkHresult(abiIImageList_8(ptr, pimldp))
    fun Draw(pimldp: CValuesRef<*>?): Int = memScoped { Draw(pimldp?.getPointer(this)) }
    fun Remove(i: Int): Int = checkHresult(abiIImageList_9(ptr, i))
    fun GetIcon(i: Int, flags: UInt, picon: CPointer<*>?): Int = checkHresult(abiIImageList_10(ptr, i, flags, picon))
    fun GetIcon(i: Int, flags: UInt, picon: CValuesRef<*>?): Int = memScoped { GetIcon(i, flags, picon?.getPointer(this)) }
    fun GetImageInfo(i: Int, pImageInfo: CPointer<*>?): Int = checkHresult(abiIImageList_11(ptr, i, pImageInfo))
    fun GetImageInfo(i: Int, pImageInfo: CValuesRef<*>?): Int = memScoped { GetImageInfo(i, pImageInfo?.getPointer(this)) }
    fun Copy(iDst: Int, punkSrc: CPointer<*>?, iSrc: Int, uFlags: UInt): Int = checkHresult(abiIImageList_12(ptr, iDst, punkSrc, iSrc, uFlags))
    fun Copy(iDst: Int, punkSrc: CValuesRef<*>?, iSrc: Int, uFlags: UInt): Int = memScoped { Copy(iDst, punkSrc?.getPointer(this), iSrc, uFlags) }
    fun Merge(i1: Int, punk2: CPointer<*>?, i2: Int, dx: Int, dy: Int, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIImageList_13(ptr, i1, punk2, i2, dx, dy, riid, ppv))
    fun Merge(i1: Int, punk2: CValuesRef<*>?, i2: Int, dx: Int, dy: Int, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { Merge(i1, punk2?.getPointer(this), i2, dx, dy, riid?.getPointer(this), ppv?.getPointer(this)) }
    fun Clone(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIImageList_14(ptr, riid, ppv))
    fun Clone(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { Clone(riid?.getPointer(this), ppv?.getPointer(this)) }
    fun GetImageRect(i: Int, prc: CPointer<*>?): Int = checkHresult(abiIImageList_15(ptr, i, prc))
    fun GetImageRect(i: Int, prc: CValuesRef<*>?): Int = memScoped { GetImageRect(i, prc?.getPointer(this)) }
    fun GetIconSize(cx: CPointer<*>?, cy: CPointer<*>?): Int = checkHresult(abiIImageList_16(ptr, cx, cy))
    fun GetIconSize(cx: CValuesRef<*>?, cy: CValuesRef<*>?): Int = memScoped { GetIconSize(cx?.getPointer(this), cy?.getPointer(this)) }
    fun SetIconSize(cx: Int, cy: Int): Int = checkHresult(abiIImageList_17(ptr, cx, cy))
    fun GetImageCount(pi: CPointer<*>?): Int = checkHresult(abiIImageList_18(ptr, pi))
    fun GetImageCount(pi: CValuesRef<*>?): Int = memScoped { GetImageCount(pi?.getPointer(this)) }
    fun SetImageCount(uNewCount: UInt): Int = checkHresult(abiIImageList_19(ptr, uNewCount))
    fun SetBkColor(clrBk: UInt, pclr: CPointer<*>?): Int = checkHresult(abiIImageList_20(ptr, clrBk, pclr))
    fun SetBkColor(clrBk: UInt, pclr: CValuesRef<*>?): Int = memScoped { SetBkColor(clrBk, pclr?.getPointer(this)) }
    fun GetBkColor(pclr: CPointer<*>?): Int = checkHresult(abiIImageList_21(ptr, pclr))
    fun GetBkColor(pclr: CValuesRef<*>?): Int = memScoped { GetBkColor(pclr?.getPointer(this)) }
    fun BeginDrag(iTrack: Int, dxHotspot: Int, dyHotspot: Int): Int = checkHresult(abiIImageList_22(ptr, iTrack, dxHotspot, dyHotspot))
    fun EndDrag(): Int = checkHresult(abiIImageList_23(ptr))
    fun DragEnter(hwndLock: CPointer<*>?, x: Int, y: Int): Int = checkHresult(abiIImageList_24(ptr, hwndLock, x, y))
    fun DragEnter(hwndLock: CValuesRef<*>?, x: Int, y: Int): Int = memScoped { DragEnter(hwndLock?.getPointer(this), x, y) }
    fun DragLeave(hwndLock: CPointer<*>?): Int = checkHresult(abiIImageList_25(ptr, hwndLock))
    fun DragLeave(hwndLock: CValuesRef<*>?): Int = memScoped { DragLeave(hwndLock?.getPointer(this)) }
    fun DragMove(x: Int, y: Int): Int = checkHresult(abiIImageList_26(ptr, x, y))
    fun SetDragCursorImage(punk: CPointer<*>?, iDrag: Int, dxHotspot: Int, dyHotspot: Int): Int = checkHresult(abiIImageList_27(ptr, punk, iDrag, dxHotspot, dyHotspot))
    fun SetDragCursorImage(punk: CValuesRef<*>?, iDrag: Int, dxHotspot: Int, dyHotspot: Int): Int = memScoped { SetDragCursorImage(punk?.getPointer(this), iDrag, dxHotspot, dyHotspot) }
    fun DragShowNolock(fShow: Int): Int = checkHresult(abiIImageList_28(ptr, fShow))
    fun GetDragImage(ppt: CPointer<*>?, pptHotspot: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIImageList_29(ptr, ppt, pptHotspot, riid, ppv))
    fun GetDragImage(ppt: CValuesRef<*>?, pptHotspot: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetDragImage(ppt?.getPointer(this), pptHotspot?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }
    fun GetItemFlags(i: Int, dwFlags: CPointer<*>?): Int = checkHresult(abiIImageList_30(ptr, i, dwFlags))
    fun GetItemFlags(i: Int, dwFlags: CValuesRef<*>?): Int = memScoped { GetItemFlags(i, dwFlags?.getPointer(this)) }
    fun GetOverlayImage(iOverlay: Int, piIndex: CPointer<*>?): Int = checkHresult(abiIImageList_31(ptr, iOverlay, piIndex))
    fun GetOverlayImage(iOverlay: Int, piIndex: CValuesRef<*>?): Int = memScoped { GetOverlayImage(iOverlay, piIndex?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46eb5926u, 0x582eu, 0x4017u, 0x9fdfe8998daa0950uL)
    }
}

interface IImageListImpl {
    fun Add(hbmImage: COpaquePointer?, hbmMask: COpaquePointer?, pi: COpaquePointer?): Int
    fun ReplaceIcon(i: Int, hicon: COpaquePointer?, pi: COpaquePointer?): Int
    fun SetOverlayImage(iImage: Int, iOverlay: Int): Int
    fun Replace(i: Int, hbmImage: COpaquePointer?, hbmMask: COpaquePointer?): Int
    fun AddMasked(hbmImage: COpaquePointer?, crMask: UInt, pi: COpaquePointer?): Int
    fun Draw(pimldp: COpaquePointer?): Int
    fun Remove(i: Int): Int
    fun GetIcon(i: Int, flags: UInt, picon: COpaquePointer?): Int
    fun GetImageInfo(i: Int, pImageInfo: COpaquePointer?): Int
    fun Copy(iDst: Int, punkSrc: COpaquePointer?, iSrc: Int, uFlags: UInt): Int
    fun Merge(i1: Int, punk2: COpaquePointer?, i2: Int, dx: Int, dy: Int, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun Clone(riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun GetImageRect(i: Int, prc: COpaquePointer?): Int
    fun GetIconSize(cx: COpaquePointer?, cy: COpaquePointer?): Int
    fun SetIconSize(cx: Int, cy: Int): Int
    fun GetImageCount(pi: COpaquePointer?): Int
    fun SetImageCount(uNewCount: UInt): Int
    fun SetBkColor(clrBk: UInt, pclr: COpaquePointer?): Int
    fun GetBkColor(pclr: COpaquePointer?): Int
    fun BeginDrag(iTrack: Int, dxHotspot: Int, dyHotspot: Int): Int
    fun EndDrag(): Int
    fun DragEnter(hwndLock: COpaquePointer?, x: Int, y: Int): Int
    fun DragLeave(hwndLock: COpaquePointer?): Int
    fun DragMove(x: Int, y: Int): Int
    fun SetDragCursorImage(punk: COpaquePointer?, iDrag: Int, dxHotspot: Int, dyHotspot: Int): Int
    fun DragShowNolock(fShow: Int): Int
    fun GetDragImage(ppt: COpaquePointer?, pptHotspot: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun GetItemFlags(i: Int, dwFlags: COpaquePointer?): Int
    fun GetOverlayImage(iOverlay: Int, piIndex: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46eb5926u, 0x582eu, 0x4017u, 0x9fdfe8998daa0950uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x46eb5926u, 0x582eu, 0x4017u, 0x9fdfe8998daa0950uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IImageListImpl).Add(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IImageListImpl).ReplaceIcon(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IImageListImpl).SetOverlayImage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IImageListImpl).Replace(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IImageListImpl).AddMasked(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageListImpl).Draw(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IImageListImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IImageListImpl).GetIcon(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IImageListImpl).GetImageInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: UInt -> implemented(self) { (it as IImageListImpl).Copy(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IImageListImpl).Merge(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IImageListImpl).Clone(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IImageListImpl).GetImageRect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IImageListImpl).GetIconSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IImageListImpl).SetIconSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageListImpl).GetImageCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IImageListImpl).SetImageCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IImageListImpl).SetBkColor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageListImpl).GetBkColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int -> implemented(self) { (it as IImageListImpl).BeginDrag(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IImageListImpl).EndDrag() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IImageListImpl).DragEnter(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageListImpl).DragLeave(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IImageListImpl).DragMove(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as IImageListImpl).SetDragCursorImage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IImageListImpl).DragShowNolock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IImageListImpl).GetDragImage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IImageListImpl).GetItemFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IImageListImpl).GetOverlayImage(a0, a1) } },
            ))
        }
    }
}

private fun abiIImageList2_32(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 32).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIImageList2_33(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), address(a3))

private fun abiIImageList2_34(self: COpaquePointer?, a0: Int, a1: Int, a2: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiIImageList2_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageList2_36(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIImageList2_37(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 37).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIImageList2_38(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt): Int = method(self, 38).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2.toInt())

private fun abiIImageList2_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageList2_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImageList2_41(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: Int, a4: Int): Int = method(self, 41).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2.toInt(), a3, a4)

private fun abiIImageList2_42(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt): Int = method(self, 42).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), a4.toInt())

private fun abiIImageList2_43(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: UInt): Int = method(self, 43).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3), a4.toInt())

open class IImageList2(ptr: COpaquePointer) : IImageList(ptr) {
    fun Resize(cxNewIconSize: Int, cyNewIconSize: Int): Int = checkHresult(abiIImageList2_32(ptr, cxNewIconSize, cyNewIconSize))
    fun GetOriginalSize(iImage: Int, dwFlags: UInt, pcx: CPointer<*>?, pcy: CPointer<*>?): Int = checkHresult(abiIImageList2_33(ptr, iImage, dwFlags, pcx, pcy))
    fun GetOriginalSize(iImage: Int, dwFlags: UInt, pcx: CValuesRef<*>?, pcy: CValuesRef<*>?): Int = memScoped { GetOriginalSize(iImage, dwFlags, pcx?.getPointer(this), pcy?.getPointer(this)) }
    fun SetOriginalSize(iImage: Int, cx: Int, cy: Int): Int = checkHresult(abiIImageList2_34(ptr, iImage, cx, cy))
    fun SetCallback(punk: CPointer<*>?): Int = checkHresult(abiIImageList2_35(ptr, punk))
    fun SetCallback(punk: CValuesRef<*>?): Int = memScoped { SetCallback(punk?.getPointer(this)) }
    fun GetCallback(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIImageList2_36(ptr, riid, ppv))
    fun GetCallback(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetCallback(riid?.getPointer(this), ppv?.getPointer(this)) }
    fun ForceImagePresent(iImage: Int, dwFlags: UInt): Int = checkHresult(abiIImageList2_37(ptr, iImage, dwFlags))
    fun DiscardImages(iFirstImage: Int, iLastImage: Int, dwFlags: UInt): Int = checkHresult(abiIImageList2_38(ptr, iFirstImage, iLastImage, dwFlags))
    fun PreloadImages(pimldp: CPointer<*>?): Int = checkHresult(abiIImageList2_39(ptr, pimldp))
    fun PreloadImages(pimldp: CValuesRef<*>?): Int = memScoped { PreloadImages(pimldp?.getPointer(this)) }
    fun GetStatistics(pils: CPointer<*>?): Int = checkHresult(abiIImageList2_40(ptr, pils))
    fun GetStatistics(pils: CValuesRef<*>?): Int = memScoped { GetStatistics(pils?.getPointer(this)) }
    fun Initialize(cx: Int, cy: Int, flags: UInt, cInitial: Int, cGrow: Int): Int = checkHresult(abiIImageList2_41(ptr, cx, cy, flags, cInitial, cGrow))
    fun Replace2(i: Int, hbmImage: CPointer<*>?, hbmMask: CPointer<*>?, punk: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIImageList2_42(ptr, i, hbmImage, hbmMask, punk, dwFlags))
    fun Replace2(i: Int, hbmImage: CValuesRef<*>?, hbmMask: CValuesRef<*>?, punk: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { Replace2(i, hbmImage?.getPointer(this), hbmMask?.getPointer(this), punk?.getPointer(this), dwFlags) }
    fun ReplaceFromImageList(i: Int, pil: CPointer<*>?, iSrc: Int, punk: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIImageList2_43(ptr, i, pil, iSrc, punk, dwFlags))
    fun ReplaceFromImageList(i: Int, pil: CValuesRef<*>?, iSrc: Int, punk: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { ReplaceFromImageList(i, pil?.getPointer(this), iSrc, punk?.getPointer(this), dwFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x192b9d83u, 0x50fcu, 0x457bu, 0x90a02b82a8b5dae1uL)
    }
}

interface IImageList2Impl : IImageListImpl {
    fun Resize(cxNewIconSize: Int, cyNewIconSize: Int): Int
    fun GetOriginalSize(iImage: Int, dwFlags: UInt, pcx: COpaquePointer?, pcy: COpaquePointer?): Int
    fun SetOriginalSize(iImage: Int, cx: Int, cy: Int): Int
    fun SetCallback(punk: COpaquePointer?): Int
    fun GetCallback(riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun ForceImagePresent(iImage: Int, dwFlags: UInt): Int
    fun DiscardImages(iFirstImage: Int, iLastImage: Int, dwFlags: UInt): Int
    fun PreloadImages(pimldp: COpaquePointer?): Int
    fun GetStatistics(pils: COpaquePointer?): Int
    fun Initialize(cx: Int, cy: Int, flags: UInt, cInitial: Int, cGrow: Int): Int
    fun Replace2(i: Int, hbmImage: COpaquePointer?, hbmMask: COpaquePointer?, punk: COpaquePointer?, dwFlags: UInt): Int
    fun ReplaceFromImageList(i: Int, pil: COpaquePointer?, iSrc: Int, punk: COpaquePointer?, dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x192b9d83u, 0x50fcu, 0x457bu, 0x90a02b82a8b5dae1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x192b9d83u, 0x50fcu, 0x457bu, 0x90a02b82a8b5dae1uL), guidOf(0x46eb5926u, 0x582eu, 0x4017u, 0x9fdfe8998daa0950uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).Add(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).ReplaceIcon(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IImageList2Impl).SetOverlayImage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).Replace(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).AddMasked(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).Draw(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IImageList2Impl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).GetIcon(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).GetImageInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: UInt -> implemented(self) { (it as IImageList2Impl).Copy(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: Int, a4: Int, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).Merge(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).Clone(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).GetImageRect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).GetIconSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IImageList2Impl).SetIconSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).GetImageCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IImageList2Impl).SetImageCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).SetBkColor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).GetBkColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int -> implemented(self) { (it as IImageList2Impl).BeginDrag(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).EndDrag() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IImageList2Impl).DragEnter(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).DragLeave(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IImageList2Impl).DragMove(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as IImageList2Impl).SetDragCursorImage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IImageList2Impl).DragShowNolock(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).GetDragImage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).GetItemFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).GetOverlayImage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IImageList2Impl).Resize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).GetOriginalSize(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int -> implemented(self) { (it as IImageList2Impl).SetOriginalSize(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).SetCallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).GetCallback(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IImageList2Impl).ForceImagePresent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt -> implemented(self) { (it as IImageList2Impl).DiscardImages(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).PreloadImages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImageList2Impl).GetStatistics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: Int, a4: Int -> implemented(self) { (it as IImageList2Impl).Initialize(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IImageList2Impl).Replace2(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IImageList2Impl).ReplaceFromImageList(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

class IMAGEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var hbmImage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hbmMask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Unused1: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var Unused2: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val rcImage: platform.windows.RECT get() = memberAt(24L)
}

typealias IMAGELAYOUT = Int

const val IL_VERTICAL: Int = 0

const val IL_HORIZONTAL: Int = 1

class IMAGELISTDRAWPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var himl: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var i: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var hdcDst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var x: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var y: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var cx: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var cy: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var xBitmap: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var yBitmap: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var rgbBk: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var rgbFg: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var fStyle: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwRop: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var fState: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var Frame: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var crEffect: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
}

class IMAGELISTSTATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cAlloc: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var cUsed: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var cStandby: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

typealias IMAGELIST_CREATION_FLAGS = UInt

const val ILC_MASK: UInt = 0x1u

const val ILC_COLOR: UInt = 0x0u

const val ILC_COLORDDB: UInt = 0xfeu

const val ILC_COLOR4: UInt = 0x4u

const val ILC_COLOR8: UInt = 0x8u

const val ILC_COLOR16: UInt = 0x10u

const val ILC_COLOR24: UInt = 0x18u

const val ILC_COLOR32: UInt = 0x20u

const val ILC_PALETTE: UInt = 0x800u

const val ILC_MIRROR: UInt = 0x2000u

const val ILC_PERITEMMIRROR: UInt = 0x8000u

const val ILC_ORIGINALSIZE: UInt = 0x10000u

const val ILC_HIGHQUALITYSCALE: UInt = 0x20000u

typealias IMAGESELECTTYPE = Int

const val IST_NONE: Int = 0

const val IST_SIZE: Int = 1

const val IST_DPI: Int = 2

typealias IMAGE_LIST_COPY_FLAGS = UInt

const val ILCF_MOVE: UInt = 0x0u

const val ILCF_SWAP: UInt = 0x1u

typealias IMAGE_LIST_DRAW_STYLE = UInt

const val ILD_NORMAL: UInt = 0x0u

const val ILD_TRANSPARENT: UInt = 0x1u

const val ILD_BLEND25: UInt = 0x2u

const val ILD_FOCUS: UInt = 0x2u

const val ILD_BLEND50: UInt = 0x4u

const val ILD_SELECTED: UInt = 0x4u

const val ILD_BLEND: UInt = 0x4u

const val ILD_MASK: UInt = 0x10u

const val ILD_IMAGE: UInt = 0x20u

const val ILD_ROP: UInt = 0x40u

const val ILD_OVERLAYMASK: UInt = 0xf00u

const val ILD_PRESERVEALPHA: UInt = 0x1000u

const val ILD_SCALE: UInt = 0x2000u

const val ILD_DPISCALE: UInt = 0x4000u

const val ILD_ASYNC: UInt = 0x8000u

typealias IMAGE_LIST_ITEM_FLAGS = UInt

const val ILIF_ALPHA: UInt = 0x1u

const val ILIF_LOWQUALITY: UInt = 0x2u

typealias IMAGE_LIST_WRITE_STREAM_FLAGS = UInt

const val ILP_NORMAL: UInt = 0x0u

const val ILP_DOWNLEVEL: UInt = 0x1u

class INITCOMMONCONTROLSEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwICC: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias INITCOMMONCONTROLSEX_ICC = UInt

const val ICC_ANIMATE_CLASS: UInt = 0x80u

const val ICC_BAR_CLASSES: UInt = 0x4u

const val ICC_COOL_CLASSES: UInt = 0x400u

const val ICC_DATE_CLASSES: UInt = 0x100u

const val ICC_HOTKEY_CLASS: UInt = 0x40u

const val ICC_INTERNET_CLASSES: UInt = 0x800u

const val ICC_LINK_CLASS: UInt = 0x8000u

const val ICC_LISTVIEW_CLASSES: UInt = 0x1u

const val ICC_NATIVEFNTCTL_CLASS: UInt = 0x2000u

const val ICC_PAGESCROLLER_CLASS: UInt = 0x1000u

const val ICC_PROGRESS_CLASS: UInt = 0x20u

const val ICC_STANDARD_CLASSES: UInt = 0x4000u

const val ICC_TAB_CLASSES: UInt = 0x8u

const val ICC_TREEVIEW_CLASSES: UInt = 0x2u

const val ICC_UPDOWN_CLASS: UInt = 0x10u

const val ICC_USEREX_CLASSES: UInt = 0x200u

const val ICC_WIN95_CLASSES: UInt = 0xffu

class INTLIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1612, 4)

    var iValueCount: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val iValues: CPointer<IntVar> get() = arrayMemberAt(4L)
}

typealias ITEMSTATES = Int

const val LBPSI_HOT: Int = 1

const val LBPSI_HOTSELECTED: Int = 2

const val LBPSI_SELECTED: Int = 3

const val LBPSI_SELECTEDNOTFOCUS: Int = 4

val ImageList: CValue<GUID> get() = guidOf(0x7c476ba2u, 0x2b1u, 0x48f4u, 0x8048b24619ddc058uL)

typealias LABELSTATES = Int

const val FLS_NORMAL: Int = 1

const val FLS_SELECTED: Int = 2

const val FLS_EMPHASIZED: Int = 3

const val FLS_DISABLED: Int = 4

class LHITTESTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4288, 4)

    val pt: platform.windows.POINT get() = memberAt(0L)
    val item: LITEM get() = memberAt(8L)
}

typealias LINKHEADERSTATES = Int

const val FLH_NORMAL: Int = 1

const val FLH_HOVER: Int = 2

typealias LINKPARTS = Int

const val LP_HYPERLINK: Int = 1

typealias LINKSTATES = Int

const val FLYOUTLINK_NORMAL: Int = 1

const val FLYOUTLINK_HOVER: Int = 2

typealias LISTBOXPARTS = Int

const val LBCP_BORDER_HSCROLL: Int = 1

const val LBCP_BORDER_HVSCROLL: Int = 2

const val LBCP_BORDER_NOSCROLL: Int = 3

const val LBCP_BORDER_VSCROLL: Int = 4

const val LBCP_ITEM: Int = 5

typealias LISTITEMSTATES = Int

const val LISS_NORMAL: Int = 1

const val LISS_HOT: Int = 2

const val LISS_SELECTED: Int = 3

const val LISS_DISABLED: Int = 4

const val LISS_SELECTEDNOTFOCUS: Int = 5

const val LISS_HOTSELECTED: Int = 6

typealias LISTVIEWPARTS = Int

const val LVP_LISTITEM: Int = 1

const val LVP_LISTGROUP: Int = 2

const val LVP_LISTDETAIL: Int = 3

const val LVP_LISTSORTEDDETAIL: Int = 4

const val LVP_EMPTYTEXT: Int = 5

const val LVP_GROUPHEADER: Int = 6

const val LVP_GROUPHEADERLINE: Int = 7

const val LVP_EXPANDBUTTON: Int = 8

const val LVP_COLLAPSEBUTTON: Int = 9

const val LVP_COLUMNDETAIL: Int = 10

typealias LIST_ITEM_FLAGS = UInt

const val LIF_ITEMINDEX: UInt = 0x1u

const val LIF_STATE: UInt = 0x2u

const val LIF_ITEMID: UInt = 0x4u

const val LIF_URL: UInt = 0x8u

typealias LIST_ITEM_STATE_FLAGS = UInt

const val LIS_FOCUSED: UInt = 0x1u

const val LIS_ENABLED: UInt = 0x2u

const val LIS_VISITED: UInt = 0x4u

const val LIS_HOTTRACK: UInt = 0x8u

const val LIS_DEFAULTCOLORS: UInt = 0x10u

typealias LIST_VIEW_BACKGROUND_IMAGE_FLAGS = UInt

const val LVBKIF_SOURCE_NONE: UInt = 0x0u

const val LVBKIF_SOURCE_HBITMAP: UInt = 0x1u

const val LVBKIF_SOURCE_URL: UInt = 0x2u

const val LVBKIF_SOURCE_MASK: UInt = 0x3u

const val LVBKIF_STYLE_NORMAL: UInt = 0x0u

const val LVBKIF_STYLE_TILE: UInt = 0x10u

const val LVBKIF_STYLE_MASK: UInt = 0x10u

const val LVBKIF_FLAG_TILEOFFSET: UInt = 0x100u

const val LVBKIF_TYPE_WATERMARK: UInt = 0x10000000u

const val LVBKIF_FLAG_ALPHABLEND: UInt = 0x20000000u

typealias LIST_VIEW_GROUP_ALIGN_FLAGS = UInt

const val LVGA_HEADER_LEFT: UInt = 0x1u

const val LVGA_HEADER_CENTER: UInt = 0x2u

const val LVGA_HEADER_RIGHT: UInt = 0x4u

const val LVGA_FOOTER_LEFT: UInt = 0x8u

const val LVGA_FOOTER_CENTER: UInt = 0x10u

const val LVGA_FOOTER_RIGHT: UInt = 0x20u

typealias LIST_VIEW_GROUP_STATE_FLAGS = UInt

const val LVGS_NORMAL: UInt = 0x0u

const val LVGS_COLLAPSED: UInt = 0x1u

const val LVGS_HIDDEN: UInt = 0x2u

const val LVGS_NOHEADER: UInt = 0x4u

const val LVGS_COLLAPSIBLE: UInt = 0x8u

const val LVGS_FOCUSED: UInt = 0x10u

const val LVGS_SELECTED: UInt = 0x20u

const val LVGS_SUBSETED: UInt = 0x40u

const val LVGS_SUBSETLINKFOCUSED: UInt = 0x80u

typealias LIST_VIEW_ITEM_COLUMN_FORMAT_FLAGS = Int

const val LVCFMT_LINE_BREAK: Int = 1048576

const val LVCFMT_FILL: Int = 2097152

const val LVCFMT_WRAP: Int = 4194304

const val LVCFMT_NO_TITLE: Int = 8388608

const val LVCFMT_TILE_PLACEMENTMASK: Int = 3145728

typealias LIST_VIEW_ITEM_FLAGS = UInt

const val LVIF_TEXT: UInt = 0x1u

const val LVIF_IMAGE: UInt = 0x2u

const val LVIF_PARAM: UInt = 0x4u

const val LVIF_STATE: UInt = 0x8u

const val LVIF_INDENT: UInt = 0x10u

const val LVIF_NORECOMPUTE: UInt = 0x800u

const val LVIF_GROUPID: UInt = 0x100u

const val LVIF_COLUMNS: UInt = 0x200u

const val LVIF_COLFMT: UInt = 0x10000u

const val LVIF_DI_SETITEM: UInt = 0x1000u

typealias LIST_VIEW_ITEM_STATE_FLAGS = UInt

const val LVIS_FOCUSED: UInt = 0x1u

const val LVIS_SELECTED: UInt = 0x2u

const val LVIS_CUT: UInt = 0x4u

const val LVIS_DROPHILITED: UInt = 0x8u

const val LVIS_GLOW: UInt = 0x10u

const val LVIS_ACTIVATING: UInt = 0x20u

const val LVIS_OVERLAYMASK: UInt = 0xf00u

const val LVIS_STATEIMAGEMASK: UInt = 0xf000u

class LITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4280, 4)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iLink: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var state: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var stateMask: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val szID: CPointer<UShortVar> get() = arrayMemberAt(16L)
    val szUrl: CPointer<UShortVar> get() = arrayMemberAt(112L)
}

typealias LOGOFFBUTTONSSTATES = Int

const val SPLS_NORMAL: Int = 1

const val SPLS_HOT: Int = 2

const val SPLS_PRESSED: Int = 3

class LVBKIMAGEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ulFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hbm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszImage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cchImageMax: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var xOffsetPercent: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var yOffsetPercent: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class LVBKIMAGEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ulFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hbm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszImage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cchImageMax: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var xOffsetPercent: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var yOffsetPercent: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class LVCOLUMNA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fmt: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var cx: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var iSubItem: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var iOrder: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var cxMin: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var cxDefault: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var cxIdeal: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
}

class LVCOLUMNW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fmt: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var cx: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var iSubItem: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var iOrder: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var cxMin: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var cxDefault: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var cxIdeal: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
}

typealias LVCOLUMNW_FORMAT = Int

const val LVCFMT_LEFT: Int = 0

const val LVCFMT_RIGHT: Int = 1

const val LVCFMT_CENTER: Int = 2

const val LVCFMT_JUSTIFYMASK: Int = 3

const val LVCFMT_IMAGE: Int = 2048

const val LVCFMT_BITMAP_ON_RIGHT: Int = 4096

const val LVCFMT_COL_HAS_IMAGES: Int = 32768

const val LVCFMT_FIXED_WIDTH: Int = 256

const val LVCFMT_NO_DPI_SCALE: Int = 262144

const val LVCFMT_FIXED_RATIO: Int = 524288

const val LVCFMT_SPLITBUTTON: Int = 16777216

typealias LVCOLUMNW_MASK = UInt

const val LVCF_FMT: UInt = 0x1u

const val LVCF_WIDTH: UInt = 0x2u

const val LVCF_TEXT: UInt = 0x4u

const val LVCF_SUBITEM: UInt = 0x8u

const val LVCF_IMAGE: UInt = 0x10u

const val LVCF_ORDER: UInt = 0x20u

const val LVCF_MINWIDTH: UInt = 0x40u

const val LVCF_DEFAULTWIDTH: UInt = 0x80u

const val LVCF_IDEALWIDTH: UInt = 0x100u

class LVFINDINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var psz: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    val pt: platform.windows.POINT get() = memberAt(24L)
    var vkDirection: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class LVFINDINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var psz: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    val pt: platform.windows.POINT get() = memberAt(24L)
    var vkDirection: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias LVFINDINFOW_FLAGS = UInt

const val LVFI_PARAM: UInt = 0x1u

const val LVFI_PARTIAL: UInt = 0x8u

const val LVFI_STRING: UInt = 0x2u

const val LVFI_SUBSTRING: UInt = 0x4u

const val LVFI_WRAP: UInt = 0x20u

const val LVFI_NEARESTXY: UInt = 0x40u

class LVFOOTERINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var cItems: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class LVFOOTERITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iItem: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var state: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var stateMask: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias LVFOOTERITEM_MASK = UInt

const val LVFIF_TEXT: UInt = 0x1u

const val LVFIF_STATE: UInt = 0x2u

class LVGROUP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pszHeader: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cchHeader: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var pszFooter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cchFooter: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var iGroupId: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var stateMask: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var state: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var uAlign: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pszSubtitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cchSubtitle: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var pszTask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var cchTask: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var pszDescriptionTop: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var cchDescriptionTop: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var pszDescriptionBottom: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var cchDescriptionBottom: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var iTitleImage: Int
        get() = memberAt<IntVar>(116L).value
        set(value) {
            memberAt<IntVar>(116L).value = value
        }
    var iExtendedImage: Int
        get() = memberAt<IntVar>(120L).value
        set(value) {
            memberAt<IntVar>(120L).value = value
        }
    var iFirstItem: Int
        get() = memberAt<IntVar>(124L).value
        set(value) {
            memberAt<IntVar>(124L).value = value
        }
    var cItems: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var pszSubsetTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var cchSubsetTitle: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
}

class LVGROUPMETRICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var mask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Left: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Top: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Right: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Bottom: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var crLeft: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var crTop: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var crRight: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var crBottom: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var crHeader: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var crFooter: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

typealias LVGROUP_MASK = UInt

const val LVGF_NONE: UInt = 0x0u

const val LVGF_HEADER: UInt = 0x1u

const val LVGF_FOOTER: UInt = 0x2u

const val LVGF_STATE: UInt = 0x4u

const val LVGF_ALIGN: UInt = 0x8u

const val LVGF_GROUPID: UInt = 0x10u

const val LVGF_SUBTITLE: UInt = 0x100u

const val LVGF_TASK: UInt = 0x200u

const val LVGF_DESCRIPTIONTOP: UInt = 0x400u

const val LVGF_DESCRIPTIONBOTTOM: UInt = 0x800u

const val LVGF_TITLEIMAGE: UInt = 0x1000u

const val LVGF_EXTENDEDIMAGE: UInt = 0x2000u

const val LVGF_ITEMS: UInt = 0x4000u

const val LVGF_SUBSET: UInt = 0x8000u

const val LVGF_SUBSETITEMS: UInt = 0x10000u

class LVHITTESTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val pt: platform.windows.POINT get() = memberAt(0L)
    var flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var iItem: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var iSubItem: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var iGroup: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

typealias LVHITTESTINFO_FLAGS = UInt

const val LVHT_ABOVE: UInt = 0x8u

const val LVHT_BELOW: UInt = 0x10u

const val LVHT_NOWHERE: UInt = 0x1u

const val LVHT_ONITEMICON: UInt = 0x2u

const val LVHT_ONITEMLABEL: UInt = 0x4u

const val LVHT_ONITEMSTATEICON: UInt = 0x8u

const val LVHT_TOLEFT: UInt = 0x40u

const val LVHT_TORIGHT: UInt = 0x20u

const val LVHT_EX_GROUP_HEADER: UInt = 0x10000000u

const val LVHT_EX_GROUP_FOOTER: UInt = 0x20000000u

const val LVHT_EX_GROUP_COLLAPSE: UInt = 0x40000000u

const val LVHT_EX_GROUP_BACKGROUND: UInt = 0x80000000u

const val LVHT_EX_GROUP_STATEICON: UInt = 0x1000000u

const val LVHT_EX_GROUP_SUBSETLINK: UInt = 0x2000000u

const val LVHT_EX_GROUP: UInt = 0xf3000000u

const val LVHT_EX_ONCONTENTS: UInt = 0x4000000u

const val LVHT_EX_FOOTER: UInt = 0x8000000u

class LVINSERTGROUPSORTED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(168, 8)

    var pfnGroupCompare: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pvData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val lvGroup: LVGROUP get() = memberAt(16L)
}

class LVINSERTMARK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var iItem: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class LVITEMA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iItem: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var iSubItem: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var state: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var stateMask: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var iIndent: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var iGroupId: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var cColumns: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var puColumns: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var piColFmt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var iGroup: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
}

typealias LVITEMA_GROUP_ID = Int

const val I_GROUPIDCALLBACK: Int = -1

const val I_GROUPIDNONE: Int = -2

class LVITEMINDEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var iItem: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var iGroup: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class LVITEMW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iItem: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var iSubItem: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var state: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var stateMask: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var iIndent: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var iGroupId: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var cColumns: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var puColumns: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var piColFmt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var iGroup: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
}

class LVSETINFOTIP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var iItem: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var iSubItem: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class LVTILEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iItem: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var cColumns: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var puColumns: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var piColFmt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class LVTILEVIEWINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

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
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val sizeTile: platform.windows.SIZE get() = memberAt(12L)
    var cLines: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val rcLabelMargin: platform.windows.RECT get() = memberAt(24L)
}

typealias LVTILEVIEWINFO_FLAGS = UInt

const val LVTVIF_AUTOSIZE: UInt = 0x0u

const val LVTVIF_FIXEDWIDTH: UInt = 0x1u

const val LVTVIF_FIXEDHEIGHT: UInt = 0x2u

const val LVTVIF_FIXEDSIZE: UInt = 0x3u

typealias LVTILEVIEWINFO_MASK = UInt

const val LVTVIM_TILESIZE: UInt = 0x1u

const val LVTVIM_COLUMNS: UInt = 0x2u

const val LVTVIM_LABELMARGIN: UInt = 0x4u

class MARGINS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cxLeftWidth: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var cxRightWidth: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var cyTopHeight: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var cyBottomHeight: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

typealias MARKUPTEXTSTATES = Int

const val EMT_NORMALTEXT: Int = 1

const val EMT_LINKTEXT: Int = 2

typealias MAXBUTTONSTATES = Int

const val MAXBS_NORMAL: Int = 1

const val MAXBS_HOT: Int = 2

const val MAXBS_PUSHED: Int = 3

const val MAXBS_DISABLED: Int = 4

typealias MAXCAPTIONSTATES = Int

const val MXCS_ACTIVE: Int = 1

const val MXCS_INACTIVE: Int = 2

const val MXCS_DISABLED: Int = 3

class MCGRIDINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPart: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var iCalendar: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var iRow: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var iCol: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var bSelected: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val stStart: platform.windows.SYSTEMTIME get() = memberAt(28L)
    val stEnd: platform.windows.SYSTEMTIME get() = memberAt(44L)
    val rc: platform.windows.RECT get() = memberAt(60L)
    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var cchName: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
}

typealias MCGRIDINFO_FLAGS = UInt

const val MCGIF_DATE: UInt = 0x1u

const val MCGIF_RECT: UInt = 0x2u

const val MCGIF_NAME: UInt = 0x4u

typealias MCGRIDINFO_PART = UInt

const val MCGIP_CALENDARCONTROL: UInt = 0x0u

const val MCGIP_NEXT: UInt = 0x1u

const val MCGIP_PREV: UInt = 0x2u

const val MCGIP_FOOTER: UInt = 0x3u

const val MCGIP_CALENDAR: UInt = 0x4u

const val MCGIP_CALENDARHEADER: UInt = 0x5u

const val MCGIP_CALENDARBODY: UInt = 0x6u

const val MCGIP_CALENDARROW: UInt = 0x7u

const val MCGIP_CALENDARCELL: UInt = 0x8u

class MCHITTESTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val pt: platform.windows.POINT get() = memberAt(4L)
    var uHit: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val st: platform.windows.SYSTEMTIME get() = memberAt(16L)
    val rc: platform.windows.RECT get() = memberAt(32L)
    var iOffset: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var iRow: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var iCol: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
}

typealias MCHITTESTINFO_HIT_FLAGS = UInt

const val MCHT_TITLE: UInt = 0x10000u

const val MCHT_CALENDAR: UInt = 0x20000u

const val MCHT_TODAYLINK: UInt = 0x30000u

const val MCHT_CALENDARCONTROL: UInt = 0x100000u

const val MCHT_NEXT: UInt = 0x1000000u

const val MCHT_PREV: UInt = 0x2000000u

const val MCHT_NOWHERE: UInt = 0x0u

const val MCHT_TITLEBK: UInt = 0x10000u

const val MCHT_TITLEMONTH: UInt = 0x10001u

const val MCHT_TITLEYEAR: UInt = 0x10002u

const val MCHT_TITLEBTNNEXT: UInt = 0x1010003u

const val MCHT_TITLEBTNPREV: UInt = 0x2010003u

const val MCHT_CALENDARBK: UInt = 0x20000u

const val MCHT_CALENDARDATE: UInt = 0x20001u

const val MCHT_CALENDARDATENEXT: UInt = 0x1020001u

const val MCHT_CALENDARDATEPREV: UInt = 0x2020001u

const val MCHT_CALENDARDAY: UInt = 0x20002u

const val MCHT_CALENDARWEEKNUM: UInt = 0x20003u

const val MCHT_CALENDARDATEMIN: UInt = 0x20004u

const val MCHT_CALENDARDATEMAX: UInt = 0x20005u

typealias MDICLOSEBUTTONSTATES = Int

const val MDCL_NORMAL: Int = 1

const val MDCL_HOT: Int = 2

const val MDCL_PUSHED: Int = 3

const val MDCL_DISABLED: Int = 4

typealias MDIMINBUTTONSTATES = Int

const val MDMI_NORMAL: Int = 1

const val MDMI_HOT: Int = 2

const val MDMI_PUSHED: Int = 3

const val MDMI_DISABLED: Int = 4

typealias MDIRESTOREBUTTONSTATES = Int

const val MDRE_NORMAL: Int = 1

const val MDRE_HOT: Int = 2

const val MDRE_PUSHED: Int = 3

const val MDRE_DISABLED: Int = 4

class MEASUREITEMSTRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var CtlType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CtlID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var itemID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var itemWidth: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var itemHeight: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var itemData: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

typealias MENUBANDPARTS = Int

const val MDP_NEWAPPBUTTON: Int = 1

const val MDP_SEPERATOR: Int = 2

typealias MENUBANDSTATES = Int

const val MDS_NORMAL: Int = 1

const val MDS_HOT: Int = 2

const val MDS_PRESSED: Int = 3

const val MDS_DISABLED: Int = 4

const val MDS_CHECKED: Int = 5

const val MDS_HOTCHECKED: Int = 6

typealias MENUPARTS = Int

const val MENU_MENUITEM_TMSCHEMA: Int = 1

const val MENU_MENUDROPDOWN_TMSCHEMA: Int = 2

const val MENU_MENUBARITEM_TMSCHEMA: Int = 3

const val MENU_MENUBARDROPDOWN_TMSCHEMA: Int = 4

const val MENU_CHEVRON_TMSCHEMA: Int = 5

const val MENU_SEPARATOR_TMSCHEMA: Int = 6

const val MENU_BARBACKGROUND: Int = 7

const val MENU_BARITEM: Int = 8

const val MENU_POPUPBACKGROUND: Int = 9

const val MENU_POPUPBORDERS: Int = 10

const val MENU_POPUPCHECK: Int = 11

const val MENU_POPUPCHECKBACKGROUND: Int = 12

const val MENU_POPUPGUTTER: Int = 13

const val MENU_POPUPITEM: Int = 14

const val MENU_POPUPSEPARATOR: Int = 15

const val MENU_POPUPSUBMENU: Int = 16

const val MENU_SYSTEMCLOSE: Int = 17

const val MENU_SYSTEMMAXIMIZE: Int = 18

const val MENU_SYSTEMMINIMIZE: Int = 19

const val MENU_SYSTEMRESTORE: Int = 20

const val MENU_POPUPSUBMENUHCHOT: Int = 21

const val MENU_SYSTEMCLOSEHCHOT: Int = 22

const val MENU_SYSTEMMAXIMIZEHCHOT: Int = 23

const val MENU_SYSTEMMINIMIZEHCHOT: Int = 24

const val MENU_SYSTEMRESTOREHCHOT: Int = 25

const val MENU_POPUPITEMKBFOCUS: Int = 26

const val MENU_POPUPITEMFOCUSABLE: Int = 27

const val MENU_POPUPSUBMENU_HCHOT: Int = 21

typealias MINBUTTONSTATES = Int

const val MINBS_NORMAL: Int = 1

const val MINBS_HOT: Int = 2

const val MINBS_PUSHED: Int = 3

const val MINBS_DISABLED: Int = 4

typealias MINCAPTIONSTATES = Int

const val MNCS_ACTIVE: Int = 1

const val MNCS_INACTIVE: Int = 2

const val MNCS_DISABLED: Int = 3

typealias MONTHCALPARTS = Int

const val MC_BACKGROUND: Int = 1

const val MC_BORDERS: Int = 2

const val MC_GRIDBACKGROUND: Int = 3

const val MC_COLHEADERSPLITTER: Int = 4

const val MC_GRIDCELLBACKGROUND: Int = 5

const val MC_GRIDCELL: Int = 6

const val MC_GRIDCELLUPPER: Int = 7

const val MC_TRAILINGGRIDCELL: Int = 8

const val MC_TRAILINGGRIDCELLUPPER: Int = 9

const val MC_NAVNEXT: Int = 10

const val MC_NAVPREV: Int = 11

typealias MONTH_CALDENDAR_MESSAGES_VIEW = UInt

const val MCMV_MONTH: UInt = 0x0u

const val MCMV_YEAR: UInt = 0x1u

const val MCMV_DECADE: UInt = 0x2u

const val MCMV_CENTURY: UInt = 0x3u

const val MCMV_MAX: UInt = 0x3u

typealias MOREPROGRAMSARROWBACKSTATES = Int

const val SPSB_NORMAL: Int = 1

const val SPSB_HOT: Int = 2

const val SPSB_PRESSED: Int = 3

typealias MOREPROGRAMSARROWSTATES = Int

const val SPS_NORMAL: Int = 1

const val SPS_HOT: Int = 2

const val SPS_PRESSED: Int = 3

typealias MOREPROGRAMSTABSTATES = Int

const val SPMPT_NORMAL: Int = 1

const val SPMPT_HOT: Int = 2

const val SPMPT_SELECTED: Int = 3

const val SPMPT_DISABLED: Int = 4

const val SPMPT_FOCUSED: Int = 5

typealias MOVESTATES = Int

const val DDMOVE_HIGHLIGHT: Int = 1

const val DDMOVE_NOHIGHLIGHT: Int = 2

typealias NAVIGATIONPARTS = Int

const val NAV_BACKBUTTON: Int = 1

const val NAV_FORWARDBUTTON: Int = 2

const val NAV_MENUBUTTON: Int = 3

typealias NAVNEXTSTATES = Int

const val MCNN_NORMAL: Int = 1

const val MCNN_HOT: Int = 2

const val MCNN_PRESSED: Int = 3

const val MCNN_DISABLED: Int = 4

typealias NAVPREVSTATES = Int

const val MCNP_NORMAL: Int = 1

const val MCNP_HOT: Int = 2

const val MCNP_PRESSED: Int = 3

const val MCNP_DISABLED: Int = 4

typealias NAV_BACKBUTTONSTATES = Int

const val NAV_BB_NORMAL: Int = 1

const val NAV_BB_HOT: Int = 2

const val NAV_BB_PRESSED: Int = 3

const val NAV_BB_DISABLED: Int = 4

typealias NAV_FORWARDBUTTONSTATES = Int

const val NAV_FB_NORMAL: Int = 1

const val NAV_FB_HOT: Int = 2

const val NAV_FB_PRESSED: Int = 3

const val NAV_FB_DISABLED: Int = 4

typealias NAV_MENUBUTTONSTATES = Int

const val NAV_MB_NORMAL: Int = 1

const val NAV_MB_HOT: Int = 2

const val NAV_MB_PRESSED: Int = 3

const val NAV_MB_DISABLED: Int = 4

class NMBCDROPDOWN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val hdr: NMHDR get() = memberAt(0L)
    val rcButton: platform.windows.RECT get() = memberAt(24L)
}

class NMBCHOTITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class NMCBEDRAGBEGINA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(288, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var iItemid: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val szText: CPointer<ByteVar> get() = arrayMemberAt(28L)
}

class NMCBEDRAGBEGINW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(552, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var iItemid: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val szText: CPointer<UShortVar> get() = arrayMemberAt(28L)
}

class NMCBEENDEDITA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(296, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var fChanged: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var iNewSelection: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    val szText: CPointer<ByteVar> get() = arrayMemberAt(32L)
    var iWhy: Int
        get() = memberAt<IntVar>(292L).value
        set(value) {
            memberAt<IntVar>(292L).value = value
        }
}

class NMCBEENDEDITW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(560, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var fChanged: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var iNewSelection: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    val szText: CPointer<UShortVar> get() = arrayMemberAt(32L)
    var iWhy: Int
        get() = memberAt<IntVar>(552L).value
        set(value) {
            memberAt<IntVar>(552L).value = value
        }
}

class NMCHAR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var ch: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwItemPrev: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwItemNext: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class NMCOMBOBOXEXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val hdr: NMHDR get() = memberAt(0L)
    val ceItem: COMBOBOXEXITEMA get() = memberAt(24L)
}

class NMCOMBOBOXEXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val hdr: NMHDR get() = memberAt(0L)
    val ceItem: COMBOBOXEXITEMW get() = memberAt(24L)
}

class NMCUSTOMDRAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var dwDrawStage: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var hdc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(40L)
    var dwItemSpec: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var uItemState: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var lItemlParam: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
}

typealias NMCUSTOMDRAW_DRAW_STAGE = UInt

const val CDDS_POSTPAINT: UInt = 0x2u

const val CDDS_PREERASE: UInt = 0x3u

const val CDDS_PREPAINT: UInt = 0x1u

const val CDDS_ITEMPOSTERASE: UInt = 0x10004u

const val CDDS_ITEMPOSTPAINT: UInt = 0x10002u

const val CDDS_ITEMPREERASE: UInt = 0x10003u

const val CDDS_ITEMPREPAINT: UInt = 0x10001u

const val CDDS_SUBITEM: UInt = 0x20000u

typealias NMCUSTOMDRAW_DRAW_STATE_FLAGS = UInt

const val CDIS_SELECTED: UInt = 0x1u

const val CDIS_GRAYED: UInt = 0x2u

const val CDIS_DISABLED: UInt = 0x4u

const val CDIS_CHECKED: UInt = 0x8u

const val CDIS_FOCUS: UInt = 0x10u

const val CDIS_DEFAULT: UInt = 0x20u

const val CDIS_HOT: UInt = 0x40u

const val CDIS_MARKED: UInt = 0x80u

const val CDIS_INDETERMINATE: UInt = 0x100u

const val CDIS_SHOWKEYBOARDCUES: UInt = 0x200u

const val CDIS_NEARHOT: UInt = 0x400u

const val CDIS_OTHERSIDEHOT: UInt = 0x800u

const val CDIS_DROPHILITED: UInt = 0x1000u

class NMCUSTOMSPLITRECTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val hdr: NMHDR get() = memberAt(0L)
    val rcClient: platform.windows.RECT get() = memberAt(24L)
    val rcButton: platform.windows.RECT get() = memberAt(40L)
    val rcSplit: platform.windows.RECT get() = memberAt(56L)
}

class NMCUSTOMTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var hDC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var nCount: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var lpRect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var uFormat: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var fLink: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
}

class NMDATETIMECHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val nmhdr: NMHDR get() = memberAt(0L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val st: platform.windows.SYSTEMTIME get() = memberAt(28L)
}

typealias NMDATETIMECHANGE_FLAGS = UInt

const val GDT_NONE: UInt = 0x1u

const val GDT_VALID: UInt = 0x0u

class NMDATETIMEFORMATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    val nmhdr: NMHDR get() = memberAt(0L)
    var pszFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val st: platform.windows.SYSTEMTIME get() = memberAt(32L)
    var pszDisplay: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    val szDisplay: CPointer<ByteVar> get() = arrayMemberAt(56L)
}

class NMDATETIMEFORMATQUERYA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val nmhdr: NMHDR get() = memberAt(0L)
    var pszFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val szMax: platform.windows.SIZE get() = memberAt(32L)
}

class NMDATETIMEFORMATQUERYW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val nmhdr: NMHDR get() = memberAt(0L)
    var pszFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val szMax: platform.windows.SIZE get() = memberAt(32L)
}

class NMDATETIMEFORMATW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(184, 8)

    val nmhdr: NMHDR get() = memberAt(0L)
    var pszFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val st: platform.windows.SYSTEMTIME get() = memberAt(32L)
    var pszDisplay: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    val szDisplay: CPointer<UShortVar> get() = arrayMemberAt(56L)
}

class NMDATETIMESTRINGA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val nmhdr: NMHDR get() = memberAt(0L)
    var pszUserString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val st: platform.windows.SYSTEMTIME get() = memberAt(32L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class NMDATETIMESTRINGW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val nmhdr: NMHDR get() = memberAt(0L)
    var pszUserString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val st: platform.windows.SYSTEMTIME get() = memberAt(32L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class NMDATETIMEWMKEYDOWNA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val nmhdr: NMHDR get() = memberAt(0L)
    var nVirtKey: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var pszFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val st: platform.windows.SYSTEMTIME get() = memberAt(40L)
}

class NMDATETIMEWMKEYDOWNW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val nmhdr: NMHDR get() = memberAt(0L)
    var nVirtKey: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var pszFormat: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val st: platform.windows.SYSTEMTIME get() = memberAt(40L)
}

class NMDAYSTATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val nmhdr: NMHDR get() = memberAt(0L)
    val stStart: platform.windows.SYSTEMTIME get() = memberAt(24L)
    var cDayState: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var prgDayState: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class NMHDDISPINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var iItem: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var mask: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
}

class NMHDDISPINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var iItem: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var mask: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
}

class NMHDFILTERBTNCLICK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var iItem: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(28L)
}

class NMHDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hwndFrom: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var idFrom: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var code: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class NMHEADERA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var iItem: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var iButton: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var pitem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class NMHEADERW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var iItem: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var iButton: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var pitem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class NMIPADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var iField: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var iValue: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

class NMITEMACTIVATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var iItem: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var iSubItem: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var uNewState: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var uOldState: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var uChanged: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val ptAction: platform.windows.POINT get() = memberAt(44L)
    var lParam: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var uKeyFlags: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

class NMKEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var nVKey: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var uFlags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class NMLINK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4304, 8)

    val hdr: NMHDR get() = memberAt(0L)
    val item: LITEM get() = memberAt(24L)
}

class NMLISTVIEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var iItem: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var iSubItem: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var uNewState: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var uOldState: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var uChanged: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val ptAction: platform.windows.POINT get() = memberAt(44L)
    var lParam: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
}

class NMLVCACHEHINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var iFrom: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var iTo: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

class NMLVCUSTOMDRAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    val nmcd: NMCUSTOMDRAW get() = memberAt(0L)
    var clrText: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var clrTextBk: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var iSubItem: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var dwItemType: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var clrFace: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var iIconEffect: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
    var iIconPhase: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
    var iPartId: Int
        get() = memberAt<IntVar>(108L).value
        set(value) {
            memberAt<IntVar>(108L).value = value
        }
    var iStateId: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
    val rcText: platform.windows.RECT get() = memberAt(116L)
    var uAlign: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
}

typealias NMLVCUSTOMDRAW_ITEM_TYPE = UInt

const val LVCDI_ITEM: UInt = 0x0u

const val LVCDI_GROUP: UInt = 0x1u

const val LVCDI_ITEMSLIST: UInt = 0x2u

class NMLVDISPINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val hdr: NMHDR get() = memberAt(0L)
    val item: LVITEMA get() = memberAt(24L)
}

class NMLVDISPINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val hdr: NMHDR get() = memberAt(0L)
    val item: LVITEMW get() = memberAt(24L)
}

class NMLVEMPTYMARKUP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4200, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val szMarkup: CPointer<UShortVar> get() = arrayMemberAt(28L)
}

typealias NMLVEMPTYMARKUP_FLAGS = UInt

const val EMF_CENTERED: UInt = 0x1u

class NMLVFINDITEMA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var iStart: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val lvfi: LVFINDINFOA get() = memberAt(32L)
}

class NMLVFINDITEMW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var iStart: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val lvfi: LVFINDINFOW get() = memberAt(32L)
}

class NMLVGETINFOTIPA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var iItem: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var iSubItem: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
}

class NMLVGETINFOTIPW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var iItem: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var iSubItem: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
}

typealias NMLVGETINFOTIP_FLAGS = UInt

const val LVGIT_UNFOLDED: UInt = 0x1u

const val LVGIT_ZERO: UInt = 0x0u

class NMLVKEYDOWN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(30, 1)

    val hdr: NMHDR get() = memberAt(0L)
    var wVKey: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(26L).value
        set(value) {
            memberAt<UIntVar>(26L).value = value
        }
}

class NMLVLINK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4312, 8)

    val hdr: NMHDR get() = memberAt(0L)
    val link: LITEM get() = memberAt(24L)
    var iItem: Int
        get() = memberAt<IntVar>(4304L).value
        set(value) {
            memberAt<IntVar>(4304L).value = value
        }
    var iSubItem: Int
        get() = memberAt<IntVar>(4308L).value
        set(value) {
            memberAt<IntVar>(4308L).value = value
        }
}

class NMLVODSTATECHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var iFrom: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var iTo: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var uNewState: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var uOldState: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class NMLVSCROLL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var dx: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var dy: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

class NMMOUSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var dwItemSpec: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var dwItemData: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    val pt: platform.windows.POINT get() = memberAt(40L)
    var dwHitInfo: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
}

class NMOBJECTNOTIFY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var iItem: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var piid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var hResult: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
}

class NMPGCALCSIZE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var dwFlag: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var iWidth: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var iHeight: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

typealias NMPGCALCSIZE_FLAGS = UInt

const val PGF_CALCHEIGHT: UInt = 0x2u

const val PGF_CALCWIDTH: UInt = 0x1u

class NMPGHOTITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var idOld: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var idNew: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class NMPGSCROLL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(58, 1)

    val hdr: NMHDR get() = memberAt(0L)
    var fwKeys: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    val rcParent: platform.windows.RECT get() = memberAt(26L)
    var iDir: Int
        get() = memberAt<IntVar>(42L).value
        set(value) {
            memberAt<IntVar>(42L).value = value
        }
    var iXpos: Int
        get() = memberAt<IntVar>(46L).value
        set(value) {
            memberAt<IntVar>(46L).value = value
        }
    var iYpos: Int
        get() = memberAt<IntVar>(50L).value
        set(value) {
            memberAt<IntVar>(50L).value = value
        }
    var iScroll: Int
        get() = memberAt<IntVar>(54L).value
        set(value) {
            memberAt<IntVar>(54L).value = value
        }
}

typealias NMPGSCROLL_DIR = Int

const val PGF_SCROLLDOWN: Int = 2

const val PGF_SCROLLLEFT: Int = 4

const val PGF_SCROLLRIGHT: Int = 8

const val PGF_SCROLLUP: Int = 1

typealias NMPGSCROLL_KEYS = UShort

const val PGK_NONE: UShort = 0u

const val PGK_SHIFT: UShort = 1u

const val PGK_CONTROL: UShort = 2u

const val PGK_MENU: UShort = 4u

class NMRBAUTOSIZE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var fChanged: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val rcTarget: platform.windows.RECT get() = memberAt(28L)
    val rcActual: platform.windows.RECT get() = memberAt(44L)
}

class NMREBAR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var dwMask: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var uBand: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var fStyle: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var wID: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
}

class NMREBARAUTOBREAK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var uBand: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var wID: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var uMsg: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var fStyleCurrent: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var fAutoBreak: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
}

class NMREBARCHEVRON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var uBand: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var wID: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    val rc: platform.windows.RECT get() = memberAt(40L)
    var lParamNM: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
}

class NMREBARCHILDSIZE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var uBand: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var wID: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val rcChild: platform.windows.RECT get() = memberAt(32L)
    val rcBand: platform.windows.RECT get() = memberAt(48L)
}

class NMREBARSPLITTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val hdr: NMHDR get() = memberAt(0L)
    val rcSizing: platform.windows.RECT get() = memberAt(24L)
}

typealias NMREBAR_MASK_FLAGS = UInt

const val RBNM_ID: UInt = 0x1u

const val RBNM_LPARAM: UInt = 0x4u

const val RBNM_STYLE: UInt = 0x2u

class NMSEARCHWEB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var entrypoint: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var hasQueryText: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var invokeSucceeded: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class NMSELCHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val nmhdr: NMHDR get() = memberAt(0L)
    val stSelStart: platform.windows.SYSTEMTIME get() = memberAt(24L)
    val stSelEnd: platform.windows.SYSTEMTIME get() = memberAt(40L)
}

class NMTBCUSTOMDRAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    val nmcd: NMCUSTOMDRAW get() = memberAt(0L)
    var hbrMonoDither: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var hbrLines: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var hpenLines: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var clrText: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var clrMark: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var clrTextHighlight: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var clrBtnFace: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var clrBtnHighlight: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var clrHighlightHotTrack: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    val rcText: platform.windows.RECT get() = memberAt(128L)
    var nStringBkMode: Int
        get() = memberAt<IntVar>(144L).value
        set(value) {
            memberAt<IntVar>(144L).value = value
        }
    var nHLStringBkMode: Int
        get() = memberAt<IntVar>(148L).value
        set(value) {
            memberAt<IntVar>(148L).value = value
        }
    var iListGap: Int
        get() = memberAt<IntVar>(152L).value
        set(value) {
            memberAt<IntVar>(152L).value = value
        }
}

class NMTBDISPINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var dwMask: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var idCommand: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var lParam: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cchText: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
}

class NMTBDISPINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var dwMask: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var idCommand: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var lParam: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var cchText: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
}

typealias NMTBDISPINFOW_MASK = UInt

const val TBNF_IMAGE: UInt = 0x1u

const val TBNF_TEXT: UInt = 0x2u

const val TBNF_DI_SETITEM: UInt = 0x10000000u

class NMTBGETINFOTIPA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var iItem: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
}

class NMTBGETINFOTIPW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var iItem: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
}

class NMTBHOTITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var idOld: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var idNew: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias NMTBHOTITEM_FLAGS = UInt

const val HICF_ACCELERATOR: UInt = 0x4u

const val HICF_ARROWKEYS: UInt = 0x2u

const val HICF_DUPACCEL: UInt = 0x8u

const val HICF_ENTERING: UInt = 0x10u

const val HICF_LEAVING: UInt = 0x20u

const val HICF_LMOUSE: UInt = 0x80u

const val HICF_MOUSE: UInt = 0x1u

const val HICF_OTHER: UInt = 0x0u

const val HICF_RESELECT: UInt = 0x40u

const val HICF_TOGGLEDROPDOWN: UInt = 0x100u

class NMTBRESTORE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pCurrent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var iItem: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var cButtons: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var cbBytesPerRecord: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    val tbButton: TBBUTTON get() = memberAt(56L)
}

class NMTBSAVE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pCurrent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var iItem: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var cButtons: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    val tbButton: TBBUTTON get() = memberAt(56L)
}

class NMTCKEYDOWN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(30, 1)

    val hdr: NMHDR get() = memberAt(0L)
    var wVKey: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(26L).value
        set(value) {
            memberAt<UIntVar>(26L).value = value
        }
}

class NMTOOLBARA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var iItem: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val tbButton: TBBUTTON get() = memberAt(32L)
    var cchText: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    val rcButton: platform.windows.RECT get() = memberAt(80L)
}

class NMTOOLBARW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var iItem: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val tbButton: TBBUTTON get() = memberAt(32L)
    var cchText: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    val rcButton: platform.windows.RECT get() = memberAt(80L)
}

class NMTOOLTIPSCREATED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var hwndToolTips: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class NMTRBTHUMBPOSCHANGING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var dwPos: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var nReason: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

class NMTREEVIEWA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var action: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val itemOld: TVITEMA get() = memberAt(32L)
    val itemNew: TVITEMA get() = memberAt(88L)
    val ptDrag: platform.windows.POINT get() = memberAt(144L)
}

class NMTREEVIEWW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var action: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val itemOld: TVITEMW get() = memberAt(32L)
    val itemNew: TVITEMW get() = memberAt(88L)
    val ptDrag: platform.windows.POINT get() = memberAt(144L)
}

class NMTTCUSTOMDRAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    val nmcd: NMCUSTOMDRAW get() = memberAt(0L)
    var uDrawFlags: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
}

class NMTTDISPINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var lpszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val szText: CPointer<ByteVar> get() = arrayMemberAt(32L)
    var hinst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var uFlags: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(128L).value
        set(value) {
            memberAt<LongVar>(128L).value = value
        }
}

class NMTTDISPINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(216, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var lpszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val szText: CPointer<UShortVar> get() = arrayMemberAt(32L)
    var hinst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var uFlags: UInt
        get() = memberAt<UIntVar>(200L).value
        set(value) {
            memberAt<UIntVar>(200L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(208L).value
        set(value) {
            memberAt<LongVar>(208L).value = value
        }
}

class NMTVASYNCDRAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var pimldp: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hr: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var hItem: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var dwRetFlags: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var iRetImageIndex: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
}

class NMTVCUSTOMDRAW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    val nmcd: NMCUSTOMDRAW get() = memberAt(0L)
    var clrText: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var clrTextBk: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var iLevel: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
}

class NMTVDISPINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val hdr: NMHDR get() = memberAt(0L)
    val item: TVITEMA get() = memberAt(24L)
}

class NMTVDISPINFOEXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    val hdr: NMHDR get() = memberAt(0L)
    val item: TVITEMEXA get() = memberAt(24L)
}

class NMTVDISPINFOEXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    val hdr: NMHDR get() = memberAt(0L)
    val item: TVITEMEXW get() = memberAt(24L)
}

class NMTVDISPINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val hdr: NMHDR get() = memberAt(0L)
    val item: TVITEMW get() = memberAt(24L)
}

class NMTVGETINFOTIPA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var hItem: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
}

class NMTVGETINFOTIPW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var hItem: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
}

class NMTVITEMCHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var uChanged: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var hItem: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var uStateNew: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var uStateOld: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
}

class NMTVKEYDOWN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(30, 1)

    val hdr: NMHDR get() = memberAt(0L)
    var wVKey: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(26L).value
        set(value) {
            memberAt<UIntVar>(26L).value = value
        }
}

class NMTVSTATEIMAGECHANGING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var hti: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var iOldStateImageIndex: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var iNewStateImageIndex: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
}

class NMUPDOWN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var iPos: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var iDelta: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

class NMVIEWCHANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val nmhdr: NMHDR get() = memberAt(0L)
    var dwOldView: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwNewView: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

typealias NM_TREEVIEW_ACTION = UInt

const val TVE_COLLAPSE: UInt = 0x1u

const val TVE_EXPAND: UInt = 0x2u

const val TVE_TOGGLE: UInt = 0x3u

const val TVE_EXPANDPARTIAL: UInt = 0x4000u

const val TVE_COLLAPSERESET: UInt = 0x8000u

const val TVC_UNKNOWN: UInt = 0x0u

const val TVC_BYMOUSE: UInt = 0x1u

const val TVC_BYKEYBOARD: UInt = 0x2u

typealias NONESTATES = Int

const val DDNONE_HIGHLIGHT: Int = 1

const val DDNONE_NOHIGHLIGHT: Int = 2

typealias NORMALGROUPCOLLAPSESTATES = Int

const val EBNGC_NORMAL: Int = 1

const val EBNGC_HOT: Int = 2

const val EBNGC_PRESSED: Int = 3

typealias NORMALGROUPEXPANDSTATES = Int

const val EBNGE_NORMAL: Int = 1

const val EBNGE_HOT: Int = 2

const val EBNGE_PRESSED: Int = 3

typealias ODA_FLAGS = UInt

const val ODA_DRAWENTIRE: UInt = 0x1u

const val ODA_SELECT: UInt = 0x2u

const val ODA_FOCUS: UInt = 0x4u

typealias ODS_FLAGS = UInt

const val ODS_SELECTED: UInt = 0x1u

const val ODS_GRAYED: UInt = 0x2u

const val ODS_DISABLED: UInt = 0x4u

const val ODS_CHECKED: UInt = 0x8u

const val ODS_FOCUS: UInt = 0x10u

const val ODS_DEFAULT: UInt = 0x20u

const val ODS_COMBOBOXEDIT: UInt = 0x1000u

const val ODS_HOTLIGHT: UInt = 0x40u

const val ODS_INACTIVE: UInt = 0x80u

const val ODS_NOACCEL: UInt = 0x100u

const val ODS_NOFOCUSRECT: UInt = 0x200u

typealias OFFSETTYPE = Int

const val OT_TOPLEFT: Int = 0

const val OT_TOPRIGHT: Int = 1

const val OT_TOPMIDDLE: Int = 2

const val OT_BOTTOMLEFT: Int = 3

const val OT_BOTTOMRIGHT: Int = 4

const val OT_BOTTOMMIDDLE: Int = 5

const val OT_MIDDLELEFT: Int = 6

const val OT_MIDDLERIGHT: Int = 7

const val OT_LEFTOFCAPTION: Int = 8

const val OT_RIGHTOFCAPTION: Int = 9

const val OT_LEFTOFLASTBUTTON: Int = 10

const val OT_RIGHTOFLASTBUTTON: Int = 11

const val OT_ABOVELASTBUTTON: Int = 12

const val OT_BELOWLASTBUTTON: Int = 13

typealias OPENBOXSTATES = Int

const val SPOB_NORMAL: Int = 1

const val SPOB_HOT: Int = 2

const val SPOB_SELECTED: Int = 3

const val SPOB_DISABLED: Int = 4

const val SPOB_FOCUSED: Int = 5

typealias OPEN_THEME_DATA_FLAGS = UInt

const val OTD_FORCE_RECT_SIZING: UInt = 0x1u

const val OTD_NONCLIENT: UInt = 0x2u

typealias PAGEPARTS = Int

const val PGRP_UP: Int = 1

const val PGRP_DOWN: Int = 2

const val PGRP_UPHORZ: Int = 3

const val PGRP_DOWNHORZ: Int = 4

class PBRANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var iLow: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var iHigh: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias POPUPCHECKBACKGROUNDSTATES = Int

const val MCB_DISABLED: Int = 1

const val MCB_NORMAL: Int = 2

const val MCB_BITMAP: Int = 3

typealias POPUPCHECKSTATES = Int

const val MC_CHECKMARKNORMAL: Int = 1

const val MC_CHECKMARKDISABLED: Int = 2

const val MC_BULLETNORMAL: Int = 3

const val MC_BULLETDISABLED: Int = 4

typealias POPUPITEMFOCUSABLESTATES = Int

const val MPIF_NORMAL: Int = 1

const val MPIF_HOT: Int = 2

const val MPIF_DISABLED: Int = 3

const val MPIF_DISABLEDHOT: Int = 4

typealias POPUPITEMKBFOCUSSTATES = Int

const val MPIKBFOCUS_NORMAL: Int = 1

typealias POPUPITEMSTATES = Int

const val MPI_NORMAL: Int = 1

const val MPI_HOT: Int = 2

const val MPI_DISABLED: Int = 3

const val MPI_DISABLEDHOT: Int = 4

typealias POPUPSUBMENUHCHOTSTATES = Int

const val MSMHC_HOT: Int = 1

typealias POPUPSUBMENUSTATES = Int

const val MSM_NORMAL: Int = 1

const val MSM_DISABLED: Int = 2

typealias PROGRESSPARTS = Int

const val PP_BAR: Int = 1

const val PP_BARVERT: Int = 2

const val PP_CHUNK: Int = 3

const val PP_CHUNKVERT: Int = 4

const val PP_FILL: Int = 5

const val PP_FILLVERT: Int = 6

const val PP_PULSEOVERLAY: Int = 7

const val PP_MOVEOVERLAY: Int = 8

const val PP_PULSEOVERLAYVERT: Int = 9

const val PP_MOVEOVERLAYVERT: Int = 10

const val PP_TRANSPARENTBAR: Int = 11

const val PP_TRANSPARENTBARVERT: Int = 12

typealias PROPERTYORIGIN = Int

const val PO_STATE: Int = 0

const val PO_PART: Int = 1

const val PO_CLASS: Int = 2

const val PO_GLOBAL: Int = 3

const val PO_NOTFOUND: Int = 4

class PROPSHEETHEADERA_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var nStartPage: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var pStartPage: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous3_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var ppsp: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var phpage: COpaquePointer?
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
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(24L)
    var pszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var nPages: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(48L)
    val Anonymous3: _Anonymous3_e__Union get() = memberAt(56L)
    var pfnCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class PROPSHEETHEADERA_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var nStartPage: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var pStartPage: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous3_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var ppsp: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var phpage: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous4_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hbmWatermark: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszbmWatermark: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous5_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hbmHeader: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszbmHeader: COpaquePointer?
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
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(24L)
    var pszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var nPages: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(48L)
    val Anonymous3: _Anonymous3_e__Union get() = memberAt(56L)
    var pfnCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    val Anonymous4: _Anonymous4_e__Union get() = memberAt(72L)
    var hplWatermark: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    val Anonymous5: _Anonymous5_e__Union get() = memberAt(88L)
}

class PROPSHEETHEADERW_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var nStartPage: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var pStartPage: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous3_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var ppsp: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var phpage: COpaquePointer?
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
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(24L)
    var pszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var nPages: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(48L)
    val Anonymous3: _Anonymous3_e__Union get() = memberAt(56L)
    var pfnCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class PROPSHEETHEADERW_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var nStartPage: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var pStartPage: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous3_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var ppsp: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var phpage: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous4_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hbmWatermark: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszbmWatermark: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous5_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hbmHeader: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszbmHeader: COpaquePointer?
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
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(24L)
    var pszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var nPages: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(48L)
    val Anonymous3: _Anonymous3_e__Union get() = memberAt(56L)
    var pfnCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    val Anonymous4: _Anonymous4_e__Union get() = memberAt(72L)
    var hplWatermark: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    val Anonymous5: _Anonymous5_e__Union get() = memberAt(88L)
}

class PROPSHEETPAGEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pszTemplate: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pResource: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous3_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hbmHeader: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszbmHeader: COpaquePointer?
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
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(16L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(24L)
    var pszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnDlgProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var pfnCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pcRefParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pszHeaderTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pszHeaderSubTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var hActCtx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    val Anonymous3: _Anonymous3_e__Union get() = memberAt(96L)
}

class PROPSHEETPAGEA_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pszTemplate: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pResource: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszIcon: COpaquePointer?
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
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(16L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(24L)
    var pszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnDlgProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var pfnCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pcRefParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class PROPSHEETPAGEA_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pszTemplate: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pResource: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszIcon: COpaquePointer?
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
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(16L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(24L)
    var pszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnDlgProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var pfnCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pcRefParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pszHeaderTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pszHeaderSubTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class PROPSHEETPAGEA_V3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pszTemplate: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pResource: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszIcon: COpaquePointer?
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
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(16L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(24L)
    var pszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnDlgProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var pfnCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pcRefParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pszHeaderTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pszHeaderSubTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var hActCtx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

class PROPSHEETPAGEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pszTemplate: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pResource: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous3_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hbmHeader: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszbmHeader: COpaquePointer?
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
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(16L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(24L)
    var pszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnDlgProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var pfnCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pcRefParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pszHeaderTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pszHeaderSubTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var hActCtx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    val Anonymous3: _Anonymous3_e__Union get() = memberAt(96L)
}

class PROPSHEETPAGEW_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pszTemplate: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pResource: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszIcon: COpaquePointer?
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
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(16L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(24L)
    var pszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnDlgProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var pfnCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pcRefParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class PROPSHEETPAGEW_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pszTemplate: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pResource: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszIcon: COpaquePointer?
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
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(16L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(24L)
    var pszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnDlgProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var pfnCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pcRefParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pszHeaderTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pszHeaderSubTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class PROPSHEETPAGEW_V3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pszTemplate: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pResource: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszIcon: COpaquePointer?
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
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(16L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(24L)
    var pszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnDlgProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var pfnCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pcRefParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pszHeaderTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pszHeaderSubTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var hActCtx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
}

class PSHNOTIFY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val hdr: NMHDR get() = memberAt(0L)
    var lParam: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
}

typealias PSPCB_MESSAGE = UInt

const val PSPCB_ADDREF: UInt = 0x0u

const val PSPCB_CREATE: UInt = 0x2u

const val PSPCB_RELEASE: UInt = 0x1u

const val PSPCB_SI_INITDIALOG: UInt = 0x401u

typealias PUSHBUTTONDROPDOWNSTATES = Int

const val PBDDS_NORMAL: Int = 1

const val PBDDS_DISABLED: Int = 2

typealias PUSHBUTTONSTATES = Int

const val PBS_NORMAL: Int = 1

const val PBS_HOT: Int = 2

const val PBS_PRESSED: Int = 3

const val PBS_DISABLED: Int = 4

const val PBS_DEFAULTED: Int = 5

const val PBS_DEFAULTED_ANIMATING: Int = 6

typealias RADIOBUTTONSTATES = Int

const val RBS_UNCHECKEDNORMAL: Int = 1

const val RBS_UNCHECKEDHOT: Int = 2

const val RBS_UNCHECKEDPRESSED: Int = 3

const val RBS_UNCHECKEDDISABLED: Int = 4

const val RBS_CHECKEDNORMAL: Int = 5

const val RBS_CHECKEDHOT: Int = 6

const val RBS_CHECKEDPRESSED: Int = 7

const val RBS_CHECKEDDISABLED: Int = 8

class RBHITTESTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val pt: platform.windows.POINT get() = memberAt(0L)
    var flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var iBand: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

typealias READONLYSTATES = Int

const val CBRO_NORMAL: Int = 1

const val CBRO_HOT: Int = 2

const val CBRO_PRESSED: Int = 3

const val CBRO_DISABLED: Int = 4

class REBARBANDINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fStyle: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var clrFore: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var clrBack: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cch: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var hwndChild: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cxMinChild: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var cyMinChild: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var cx: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var hbmBack: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var wID: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var cyChild: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var cyMaxChild: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var cyIntegral: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var cxIdeal: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var cxHeader: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    val rcChevronLocation: platform.windows.RECT get() = memberAt(108L)
    var uChevronState: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
}

class REBARBANDINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fStyle: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var clrFore: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var clrBack: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cch: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var hwndChild: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cxMinChild: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var cyMinChild: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var cx: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var hbmBack: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var wID: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var cyChild: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var cyMaxChild: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var cyIntegral: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var cxIdeal: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var cxHeader: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    val rcChevronLocation: platform.windows.RECT get() = memberAt(108L)
    var uChevronState: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
}

class REBARINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var himl: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

typealias REBARPARTS = Int

const val RP_GRIPPER: Int = 1

const val RP_GRIPPERVERT: Int = 2

const val RP_BAND: Int = 3

const val RP_CHEVRON: Int = 4

const val RP_CHEVRONVERT: Int = 5

const val RP_BACKGROUND: Int = 6

const val RP_SPLITTER: Int = 7

const val RP_SPLITTERVERT: Int = 8

typealias RESTOREBUTTONSTATES = Int

const val RBS_NORMAL: Int = 1

const val RBS_HOT: Int = 2

const val RBS_PUSHED: Int = 3

const val RBS_DISABLED: Int = 4

typealias SCROLLBARPARTS = Int

const val SBP_ARROWBTN: Int = 1

const val SBP_THUMBBTNHORZ: Int = 2

const val SBP_THUMBBTNVERT: Int = 3

const val SBP_LOWERTRACKHORZ: Int = 4

const val SBP_UPPERTRACKHORZ: Int = 5

const val SBP_LOWERTRACKVERT: Int = 6

const val SBP_UPPERTRACKVERT: Int = 7

const val SBP_GRIPPERHORZ: Int = 8

const val SBP_GRIPPERVERT: Int = 9

const val SBP_SIZEBOX: Int = 10

const val SBP_SIZEBOXBKGND: Int = 11

typealias SCROLLBARSTYLESTATES = Int

const val SCRBS_NORMAL: Int = 1

const val SCRBS_HOT: Int = 2

const val SCRBS_PRESSED: Int = 3

const val SCRBS_DISABLED: Int = 4

const val SCRBS_HOVER: Int = 5

typealias SECTIONTITLELINKSTATES = Int

const val CPSTL_NORMAL: Int = 1

const val CPSTL_HOT: Int = 2

typealias SET_THEME_APP_PROPERTIES_FLAGS = UInt

const val ALLOW_NONCLIENT: UInt = 0x1u

const val ALLOW_CONTROLS: UInt = 0x2u

const val ALLOW_WEBCONTENT: UInt = 0x4u

const val VALIDBITS: UInt = 0x7u

typealias SHOWCALENDARBUTTONRIGHTSTATES = Int

const val DPSCBR_NORMAL: Int = 1

const val DPSCBR_HOT: Int = 2

const val DPSCBR_PRESSED: Int = 3

const val DPSCBR_DISABLED: Int = 4

typealias SIZEBOXSTATES = Int

const val SZB_RIGHTALIGN: Int = 1

const val SZB_LEFTALIGN: Int = 2

const val SZB_TOPRIGHTALIGN: Int = 3

const val SZB_TOPLEFTALIGN: Int = 4

const val SZB_HALFBOTTOMRIGHTALIGN: Int = 5

const val SZB_HALFBOTTOMLEFTALIGN: Int = 6

const val SZB_HALFTOPRIGHTALIGN: Int = 7

const val SZB_HALFTOPLEFTALIGN: Int = 8

typealias SIZINGTYPE = Int

const val ST_TRUESIZE: Int = 0

const val ST_STRETCH: Int = 1

const val ST_TILE: Int = 2

typealias SMALLCAPTIONSTATES = Int

const val SCS_ACTIVE: Int = 1

const val SCS_INACTIVE: Int = 2

const val SCS_DISABLED: Int = 3

typealias SMALLCLOSEBUTTONSTATES = Int

const val SCBS_NORMAL: Int = 1

const val SCBS_HOT: Int = 2

const val SCBS_PUSHED: Int = 3

const val SCBS_DISABLED: Int = 4

typealias SMALLFRAMEBOTTOMSTATES = Int

const val SFRB_ACTIVE: Int = 1

const val SFRB_INACTIVE: Int = 2

typealias SMALLFRAMELEFTSTATES = Int

const val SFRL_ACTIVE: Int = 1

const val SFRL_INACTIVE: Int = 2

typealias SMALLFRAMERIGHTSTATES = Int

const val SFRR_ACTIVE: Int = 1

const val SFRR_INACTIVE: Int = 2

typealias SOFTWAREEXPLORERSTATES = Int

const val SPSE_NORMAL: Int = 1

const val SPSE_HOT: Int = 2

const val SPSE_SELECTED: Int = 3

const val SPSE_DISABLED: Int = 4

const val SPSE_FOCUSED: Int = 5

typealias SPECIALGROUPCOLLAPSESTATES = Int

const val EBSGC_NORMAL: Int = 1

const val EBSGC_HOT: Int = 2

const val EBSGC_PRESSED: Int = 3

typealias SPECIALGROUPEXPANDSTATES = Int

const val EBSGE_NORMAL: Int = 1

const val EBSGE_HOT: Int = 2

const val EBSGE_PRESSED: Int = 3

typealias SPINPARTS = Int

const val SPNP_UP: Int = 1

const val SPNP_DOWN: Int = 2

const val SPNP_UPHORZ: Int = 3

const val SPNP_DOWNHORZ: Int = 4

typealias SPLITTERSTATES = Int

const val SPLITS_NORMAL: Int = 1

const val SPLITS_HOT: Int = 2

const val SPLITS_PRESSED: Int = 3

typealias SPLITTERVERTSTATES = Int

const val SPLITSV_NORMAL: Int = 1

const val SPLITSV_HOT: Int = 2

const val SPLITSV_PRESSED: Int = 3

typealias STANDARDSTATES = Int

const val TTSS_NORMAL: Int = 1

const val TTSS_LINK: Int = 2

typealias STARTPANELPARTS = Int

const val SPP_USERPANE: Int = 1

const val SPP_MOREPROGRAMS: Int = 2

const val SPP_MOREPROGRAMSARROW: Int = 3

const val SPP_PROGLIST: Int = 4

const val SPP_PROGLISTSEPARATOR: Int = 5

const val SPP_PLACESLIST: Int = 6

const val SPP_PLACESLISTSEPARATOR: Int = 7

const val SPP_LOGOFF: Int = 8

const val SPP_LOGOFFBUTTONS: Int = 9

const val SPP_USERPICTURE: Int = 10

const val SPP_PREVIEW: Int = 11

const val SPP_MOREPROGRAMSTAB: Int = 12

const val SPP_NSCHOST: Int = 13

const val SPP_SOFTWAREEXPLORER: Int = 14

const val SPP_OPENBOX: Int = 15

const val SPP_SEARCHVIEW: Int = 16

const val SPP_MOREPROGRAMSARROWBACK: Int = 17

const val SPP_TOPMATCH: Int = 18

const val SPP_LOGOFFSPLITBUTTONDROPDOWN: Int = 19

typealias STATICPARTS = Int

const val STAT_TEXT: Int = 1

typealias STATUSPARTS = Int

const val SP_PANE: Int = 1

const val SP_GRIPPERPANE: Int = 2

const val SP_GRIPPER: Int = 3

typealias SYNTHETIC_DEVICE_CREATION_OPTIONS = Int

const val SDCO_NONE: Int = 0

const val SDCO_PHYSICAL_SIZE: Int = 1

const val SDCO_TOUCHPAD_GESTURE_ONLY: Int = 2

class SYNTHETIC_DEVICE_CREATION_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pointerType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var maxCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var feedbackMode: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var hMonitor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var deviceWidth: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var deviceHeight: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var options: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

typealias SYSBUTTONSTATES = Int

const val SBS_NORMAL: Int = 1

const val SBS_HOT: Int = 2

const val SBS_PUSHED: Int = 3

const val SBS_DISABLED: Int = 4

typealias SYSTEMCLOSEHCHOTSTATES = Int

const val MSYSCHC_HOT: Int = 1

typealias SYSTEMCLOSESTATES = Int

const val MSYSC_NORMAL: Int = 1

const val MSYSC_DISABLED: Int = 2

typealias SYSTEMMAXIMIZEHCHOTSTATES = Int

const val MSYSMXHC_HOT: Int = 1

typealias SYSTEMMAXIMIZESTATES = Int

const val MSYSMX_NORMAL: Int = 1

const val MSYSMX_DISABLED: Int = 2

typealias SYSTEMMINIMIZEHCHOTSTATES = Int

const val MSYSMNHC_HOT: Int = 1

typealias SYSTEMMINIMIZESTATES = Int

const val MSYSMN_NORMAL: Int = 1

const val MSYSMN_DISABLED: Int = 2

typealias SYSTEMRESTOREHCHOTSTATES = Int

const val MSYSRHC_HOT: Int = 1

typealias SYSTEMRESTORESTATES = Int

const val MSYSR_NORMAL: Int = 1

const val MSYSR_DISABLED: Int = 2

typealias TABITEMBOTHEDGESTATES = Int

const val TIBES_NORMAL: Int = 1

const val TIBES_HOT: Int = 2

const val TIBES_SELECTED: Int = 3

const val TIBES_DISABLED: Int = 4

const val TIBES_FOCUSED: Int = 5

typealias TABITEMLEFTEDGESTATES = Int

const val TILES_NORMAL: Int = 1

const val TILES_HOT: Int = 2

const val TILES_SELECTED: Int = 3

const val TILES_DISABLED: Int = 4

const val TILES_FOCUSED: Int = 5

typealias TABITEMRIGHTEDGESTATES = Int

const val TIRES_NORMAL: Int = 1

const val TIRES_HOT: Int = 2

const val TIRES_SELECTED: Int = 3

const val TIRES_DISABLED: Int = 4

const val TIRES_FOCUSED: Int = 5

typealias TABITEMSTATES = Int

const val TIS_NORMAL: Int = 1

const val TIS_HOT: Int = 2

const val TIS_SELECTED: Int = 3

const val TIS_DISABLED: Int = 4

const val TIS_FOCUSED: Int = 5

typealias TABPARTS = Int

const val TABP_TABITEM: Int = 1

const val TABP_TABITEMLEFTEDGE: Int = 2

const val TABP_TABITEMRIGHTEDGE: Int = 3

const val TABP_TABITEMBOTHEDGE: Int = 4

const val TABP_TOPTABITEM: Int = 5

const val TABP_TOPTABITEMLEFTEDGE: Int = 6

const val TABP_TOPTABITEMRIGHTEDGE: Int = 7

const val TABP_TOPTABITEMBOTHEDGE: Int = 8

const val TABP_PANE: Int = 9

const val TABP_BODY: Int = 10

const val TABP_AEROWIZARDBODY: Int = 11

typealias TABSTATES = Int

const val CSTB_NORMAL: Int = 1

const val CSTB_HOT: Int = 2

const val CSTB_SELECTED: Int = 3

typealias TAB_CONTROL_ITEM_STATE = UInt

const val TCIS_BUTTONPRESSED: UInt = 0x1u

const val TCIS_HIGHLIGHTED: UInt = 0x2u

typealias TASKBANDPARTS = Int

const val TDP_GROUPCOUNT: Int = 1

const val TDP_FLASHBUTTON: Int = 2

const val TDP_FLASHBUTTONGROUPMENU: Int = 3

typealias TASKBARPARTS = Int

const val TBP_BACKGROUNDBOTTOM: Int = 1

const val TBP_BACKGROUNDRIGHT: Int = 2

const val TBP_BACKGROUNDTOP: Int = 3

const val TBP_BACKGROUNDLEFT: Int = 4

const val TBP_SIZINGBARBOTTOM: Int = 5

const val TBP_SIZINGBARRIGHT: Int = 6

const val TBP_SIZINGBARTOP: Int = 7

const val TBP_SIZINGBARLEFT: Int = 8

class TASKDIALOGCONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 1)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        var hMainIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszMainIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        var hFooterIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pszFooterIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(12L).value
        set(value) {
            memberAt<COpaquePointerVar>(12L).value = value
        }
    var dwFlags: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dwCommonButtons: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var pszWindowTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(28L).value
        set(value) {
            memberAt<COpaquePointerVar>(28L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(36L)
    var pszMainInstruction: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(44L).value
        set(value) {
            memberAt<COpaquePointerVar>(44L).value = value
        }
    var pszContent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(52L).value
        set(value) {
            memberAt<COpaquePointerVar>(52L).value = value
        }
    var cButtons: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var pButtons: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var nDefaultButton: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var cRadioButtons: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var pRadioButtons: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var nDefaultRadioButton: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var pszVerificationText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(92L).value
        set(value) {
            memberAt<COpaquePointerVar>(92L).value = value
        }
    var pszExpandedInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(100L).value
        set(value) {
            memberAt<COpaquePointerVar>(100L).value = value
        }
    var pszExpandedControlText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(108L).value
        set(value) {
            memberAt<COpaquePointerVar>(108L).value = value
        }
    var pszCollapsedControlText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(116L).value
        set(value) {
            memberAt<COpaquePointerVar>(116L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(124L)
    var pszFooter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(132L).value
        set(value) {
            memberAt<COpaquePointerVar>(132L).value = value
        }
    var pfCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(140L).value
        set(value) {
            memberAt<COpaquePointerVar>(140L).value = value
        }
    var lpCallbackData: Long
        get() = memberAt<LongVar>(148L).value
        set(value) {
            memberAt<LongVar>(148L).value = value
        }
    var cxWidth: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
}

typealias TASKDIALOGPARTS = Int

const val TDLG_PRIMARYPANEL: Int = 1

const val TDLG_MAININSTRUCTIONPANE: Int = 2

const val TDLG_MAINICON: Int = 3

const val TDLG_CONTENTPANE: Int = 4

const val TDLG_CONTENTICON: Int = 5

const val TDLG_EXPANDEDCONTENT: Int = 6

const val TDLG_COMMANDLINKPANE: Int = 7

const val TDLG_SECONDARYPANEL: Int = 8

const val TDLG_CONTROLPANE: Int = 9

const val TDLG_BUTTONSECTION: Int = 10

const val TDLG_BUTTONWRAPPER: Int = 11

const val TDLG_EXPANDOTEXT: Int = 12

const val TDLG_EXPANDOBUTTON: Int = 13

const val TDLG_VERIFICATIONTEXT: Int = 14

const val TDLG_FOOTNOTEPANE: Int = 15

const val TDLG_FOOTNOTEAREA: Int = 16

const val TDLG_FOOTNOTESEPARATOR: Int = 17

const val TDLG_EXPANDEDFOOTERAREA: Int = 18

const val TDLG_PROGRESSBAR: Int = 19

const val TDLG_IMAGEALIGNMENT: Int = 20

const val TDLG_RADIOBUTTONPANE: Int = 21

class TASKDIALOG_BUTTON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var nButtonID: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pszButtonText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(4L).value
        set(value) {
            memberAt<COpaquePointerVar>(4L).value = value
        }
}

typealias TASKDIALOG_COMMON_BUTTON_FLAGS = Int

const val TDCBF_OK_BUTTON: Int = 1

const val TDCBF_YES_BUTTON: Int = 2

const val TDCBF_NO_BUTTON: Int = 4

const val TDCBF_CANCEL_BUTTON: Int = 8

const val TDCBF_RETRY_BUTTON: Int = 16

const val TDCBF_CLOSE_BUTTON: Int = 32

const val TDCBF_ABORT_BUTTON: Int = 65536

const val TDCBF_IGNORE_BUTTON: Int = 131072

const val TDCBF_TRYAGAIN_BUTTON: Int = 262144

const val TDCBF_CONTINUE_BUTTON: Int = 524288

const val TDCBF_HELP_BUTTON: Int = 1048576

typealias TASKDIALOG_ELEMENTS = Int

const val TDE_CONTENT: Int = 0

const val TDE_EXPANDED_INFORMATION: Int = 1

const val TDE_FOOTER: Int = 2

const val TDE_MAIN_INSTRUCTION: Int = 3

typealias TASKDIALOG_FLAGS = Int

const val TDF_ENABLE_HYPERLINKS: Int = 1

const val TDF_USE_HICON_MAIN: Int = 2

const val TDF_USE_HICON_FOOTER: Int = 4

const val TDF_ALLOW_DIALOG_CANCELLATION: Int = 8

const val TDF_USE_COMMAND_LINKS: Int = 16

const val TDF_USE_COMMAND_LINKS_NO_ICON: Int = 32

const val TDF_EXPAND_FOOTER_AREA: Int = 64

const val TDF_EXPANDED_BY_DEFAULT: Int = 128

const val TDF_VERIFICATION_FLAG_CHECKED: Int = 256

const val TDF_SHOW_PROGRESS_BAR: Int = 512

const val TDF_SHOW_MARQUEE_PROGRESS_BAR: Int = 1024

const val TDF_CALLBACK_TIMER: Int = 2048

const val TDF_POSITION_RELATIVE_TO_WINDOW: Int = 4096

const val TDF_RTL_LAYOUT: Int = 8192

const val TDF_NO_DEFAULT_RADIO_BUTTON: Int = 16384

const val TDF_CAN_BE_MINIMIZED: Int = 32768

const val TDF_NO_SET_FOREGROUND: Int = 65536

const val TDF_SIZE_TO_CONTENT: Int = 16777216

typealias TASKDIALOG_ICON_ELEMENTS = Int

const val TDIE_ICON_MAIN: Int = 0

const val TDIE_ICON_FOOTER: Int = 1

typealias TASKDIALOG_MESSAGES = Int

const val TDM_NAVIGATE_PAGE: Int = 1125

const val TDM_CLICK_BUTTON: Int = 1126

const val TDM_SET_MARQUEE_PROGRESS_BAR: Int = 1127

const val TDM_SET_PROGRESS_BAR_STATE: Int = 1128

const val TDM_SET_PROGRESS_BAR_RANGE: Int = 1129

const val TDM_SET_PROGRESS_BAR_POS: Int = 1130

const val TDM_SET_PROGRESS_BAR_MARQUEE: Int = 1131

const val TDM_SET_ELEMENT_TEXT: Int = 1132

const val TDM_CLICK_RADIO_BUTTON: Int = 1134

const val TDM_ENABLE_BUTTON: Int = 1135

const val TDM_ENABLE_RADIO_BUTTON: Int = 1136

const val TDM_CLICK_VERIFICATION: Int = 1137

const val TDM_UPDATE_ELEMENT_TEXT: Int = 1138

const val TDM_SET_BUTTON_ELEVATION_REQUIRED_STATE: Int = 1139

const val TDM_UPDATE_ICON: Int = 1140

typealias TASKDIALOG_NOTIFICATIONS = Int

const val TDN_CREATED: Int = 0

const val TDN_NAVIGATED: Int = 1

const val TDN_BUTTON_CLICKED: Int = 2

const val TDN_HYPERLINK_CLICKED: Int = 3

const val TDN_TIMER: Int = 4

const val TDN_DESTROYED: Int = 5

const val TDN_RADIO_BUTTON_CLICKED: Int = 6

const val TDN_DIALOG_CONSTRUCTED: Int = 7

const val TDN_VERIFICATION_CLICKED: Int = 8

const val TDN_HELP: Int = 9

const val TDN_EXPANDO_BUTTON_CLICKED: Int = 10

typealias TASKLINKSTATES = Int

const val CPTL_NORMAL: Int = 1

const val CPTL_HOT: Int = 2

const val CPTL_PRESSED: Int = 3

const val CPTL_DISABLED: Int = 4

const val CPTL_PAGE: Int = 5

class TA_CUBIC_BEZIER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val header: TA_TIMINGFUNCTION get() = memberAt(0L)
    var rX0: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var rY0: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var rX1: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var rY1: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
}

typealias TA_PROPERTY = Int

const val TAP_FLAGS: Int = 0

const val TAP_TRANSFORMCOUNT: Int = 1

const val TAP_STAGGERDELAY: Int = 2

const val TAP_STAGGERDELAYCAP: Int = 3

const val TAP_STAGGERDELAYFACTOR: Int = 4

const val TAP_ZORDER: Int = 5

typealias TA_PROPERTY_FLAG = Int

const val TAPF_NONE: Int = 0

const val TAPF_HASSTAGGER: Int = 1

const val TAPF_ISRTLAWARE: Int = 2

const val TAPF_ALLOWCOLLECTION: Int = 4

const val TAPF_HASBACKGROUND: Int = 8

const val TAPF_HASPERSPECTIVE: Int = 16

class TA_TIMINGFUNCTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var eTimingFunctionType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias TA_TIMINGFUNCTION_TYPE = Int

const val TTFT_UNDEFINED: Int = 0

const val TTFT_CUBIC_BEZIER: Int = 1

class TA_TRANSFORM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var eTransformType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwTimingFunctionId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwStartTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwDurationTime: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var eFlags: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class TA_TRANSFORM_2D(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    val header: TA_TRANSFORM get() = memberAt(0L)
    var rX: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var rY: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
    var rInitialX: Float
        get() = memberAt<FloatVar>(28L).value
        set(value) {
            memberAt<FloatVar>(28L).value = value
        }
    var rInitialY: Float
        get() = memberAt<FloatVar>(32L).value
        set(value) {
            memberAt<FloatVar>(32L).value = value
        }
    var rOriginX: Float
        get() = memberAt<FloatVar>(36L).value
        set(value) {
            memberAt<FloatVar>(36L).value = value
        }
    var rOriginY: Float
        get() = memberAt<FloatVar>(40L).value
        set(value) {
            memberAt<FloatVar>(40L).value = value
        }
}

class TA_TRANSFORM_CLIP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    val header: TA_TRANSFORM get() = memberAt(0L)
    var rLeft: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var rTop: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
    var rRight: Float
        get() = memberAt<FloatVar>(28L).value
        set(value) {
            memberAt<FloatVar>(28L).value = value
        }
    var rBottom: Float
        get() = memberAt<FloatVar>(32L).value
        set(value) {
            memberAt<FloatVar>(32L).value = value
        }
    var rInitialLeft: Float
        get() = memberAt<FloatVar>(36L).value
        set(value) {
            memberAt<FloatVar>(36L).value = value
        }
    var rInitialTop: Float
        get() = memberAt<FloatVar>(40L).value
        set(value) {
            memberAt<FloatVar>(40L).value = value
        }
    var rInitialRight: Float
        get() = memberAt<FloatVar>(44L).value
        set(value) {
            memberAt<FloatVar>(44L).value = value
        }
    var rInitialBottom: Float
        get() = memberAt<FloatVar>(48L).value
        set(value) {
            memberAt<FloatVar>(48L).value = value
        }
}

typealias TA_TRANSFORM_FLAG = Int

const val TATF_NONE: Int = 0

const val TATF_TARGETVALUES_USER: Int = 1

const val TATF_HASINITIALVALUES: Int = 2

const val TATF_HASORIGINVALUES: Int = 4

class TA_TRANSFORM_OPACITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val header: TA_TRANSFORM get() = memberAt(0L)
    var rOpacity: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
    var rInitialOpacity: Float
        get() = memberAt<FloatVar>(24L).value
        set(value) {
            memberAt<FloatVar>(24L).value = value
        }
}

typealias TA_TRANSFORM_TYPE = Int

const val TATT_TRANSLATE_2D: Int = 0

const val TATT_SCALE_2D: Int = 1

const val TATT_OPACITY: Int = 2

const val TATT_CLIP: Int = 3

class TBADDBITMAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hInst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var nID: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class TBBUTTON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var iBitmap: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var idCommand: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var fsState: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var fsStyle: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    val bReserved: CPointer<UByteVar> get() = arrayMemberAt(10L)
    var dwData: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var iString: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
}

class TBBUTTONINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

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
    var idCommand: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var fsState: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var fsStyle: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var cx: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var lParam: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cchText: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
}

class TBBUTTONINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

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
    var idCommand: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var fsState: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var fsStyle: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var cx: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var lParam: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cchText: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
}

typealias TBBUTTONINFOW_MASK = UInt

const val TBIF_BYINDEX: UInt = 0x80000000u

const val TBIF_COMMAND: UInt = 0x20u

const val TBIF_IMAGE: UInt = 0x1u

const val TBIF_LPARAM: UInt = 0x10u

const val TBIF_SIZE: UInt = 0x40u

const val TBIF_STATE: UInt = 0x4u

const val TBIF_STYLE: UInt = 0x8u

const val TBIF_TEXT: UInt = 0x2u

class TBINSERTMARK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var iButton: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias TBINSERTMARK_FLAGS = UInt

const val TBIMHT_NONE: UInt = 0x0u

const val TBIMHT_AFTER: UInt = 0x1u

const val TBIMHT_BACKGROUND: UInt = 0x2u

class TBMETRICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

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
    var cxPad: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var cyPad: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var cxBarPad: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var cyBarPad: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var cxButtonSpacing: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var cyButtonSpacing: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

class TBREPLACEBITMAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var hInstOld: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var nIDOld: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var hInstNew: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var nIDNew: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var nButtons: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class TBSAVEPARAMSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hkr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszSubKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszValueName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class TBSAVEPARAMSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hkr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszSubKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszValueName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class TCHITTESTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val pt: platform.windows.POINT get() = memberAt(0L)
    var flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias TCHITTESTINFO_FLAGS = UInt

const val TCHT_NOWHERE: UInt = 0x1u

const val TCHT_ONITEM: UInt = 0x6u

const val TCHT_ONITEMICON: UInt = 0x2u

const val TCHT_ONITEMLABEL: UInt = 0x4u

class TCITEMA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwState: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwStateMask: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
}

class TCITEMHEADERA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpReserved1: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpReserved2: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

typealias TCITEMHEADERA_MASK = UInt

const val TCIF_IMAGE: UInt = 0x2u

const val TCIF_RTLREADING: UInt = 0x4u

const val TCIF_TEXT: UInt = 0x1u

const val TCIF_PARAM: UInt = 0x8u

const val TCIF_STATE: UInt = 0x10u

class TCITEMHEADERW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpReserved1: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpReserved2: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

class TCITEMW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwState: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwStateMask: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
}

typealias TEXTSELECTIONGRIPPERPARTS = Int

const val TSGP_GRIPPER: Int = 1

typealias TEXTSHADOWTYPE = Int

const val TST_NONE: Int = 0

const val TST_SINGLE: Int = 1

const val TST_CONTINUOUS: Int = 2

typealias TEXTSTYLEPARTS = Int

const val TEXT_MAININSTRUCTION: Int = 1

const val TEXT_INSTRUCTION: Int = 2

const val TEXT_BODYTITLE: Int = 3

const val TEXT_BODYTEXT: Int = 4

const val TEXT_SECONDARYTEXT: Int = 5

const val TEXT_HYPERLINKTEXT: Int = 6

const val TEXT_EXPANDED: Int = 7

const val TEXT_LABEL: Int = 8

const val TEXT_CONTROLLABEL: Int = 9

typealias THEMESIZE = Int

const val TS_MIN: Int = 0

const val TS_TRUE: Int = 1

const val TS_DRAW: Int = 2

typealias THEME_PROPERTY_SYMBOL_ID = UInt

const val TMT_RESERVEDLOW: UInt = 0x0u

const val TMT_RESERVEDHIGH: UInt = 0x1f3fu

const val TMT_DIBDATA: UInt = 0x2u

const val TMT_GLYPHDIBDATA: UInt = 0x8u

const val TMT_ENUM: UInt = 0xc8u

const val TMT_STRING: UInt = 0xc9u

const val TMT_INT: UInt = 0xcau

const val TMT_BOOL: UInt = 0xcbu

const val TMT_COLOR: UInt = 0xccu

const val TMT_MARGINS: UInt = 0xcdu

const val TMT_FILENAME: UInt = 0xceu

const val TMT_SIZE: UInt = 0xcfu

const val TMT_POSITION: UInt = 0xd0u

const val TMT_RECT: UInt = 0xd1u

const val TMT_FONT: UInt = 0xd2u

const val TMT_INTLIST: UInt = 0xd3u

const val TMT_HBITMAP: UInt = 0xd4u

const val TMT_DISKSTREAM: UInt = 0xd5u

const val TMT_STREAM: UInt = 0xd6u

const val TMT_BITMAPREF: UInt = 0xd7u

const val TMT_FLOAT: UInt = 0xd8u

const val TMT_FLOATLIST: UInt = 0xd9u

const val TMT_COLORSCHEMES: UInt = 0x191u

const val TMT_SIZES: UInt = 0x192u

const val TMT_CHARSET: UInt = 0x193u

const val TMT_NAME: UInt = 0x258u

const val TMT_DISPLAYNAME: UInt = 0x259u

const val TMT_TOOLTIP: UInt = 0x25au

const val TMT_COMPANY: UInt = 0x25bu

const val TMT_AUTHOR: UInt = 0x25cu

const val TMT_COPYRIGHT: UInt = 0x25du

const val TMT_URL: UInt = 0x25eu

const val TMT_VERSION: UInt = 0x25fu

const val TMT_DESCRIPTION: UInt = 0x260u

const val TMT_FIRST_RCSTRING_NAME: UInt = 0x259u

const val TMT_LAST_RCSTRING_NAME: UInt = 0x260u

const val TMT_CAPTIONFONT: UInt = 0x321u

const val TMT_SMALLCAPTIONFONT: UInt = 0x322u

const val TMT_MENUFONT: UInt = 0x323u

const val TMT_STATUSFONT: UInt = 0x324u

const val TMT_MSGBOXFONT: UInt = 0x325u

const val TMT_ICONTITLEFONT: UInt = 0x326u

const val TMT_HEADING1FONT: UInt = 0x327u

const val TMT_HEADING2FONT: UInt = 0x328u

const val TMT_BODYFONT: UInt = 0x329u

const val TMT_FIRSTFONT: UInt = 0x321u

const val TMT_LASTFONT: UInt = 0x329u

const val TMT_FLATMENUS: UInt = 0x3e9u

const val TMT_FIRSTBOOL: UInt = 0x3e9u

const val TMT_LASTBOOL: UInt = 0x3e9u

const val TMT_SIZINGBORDERWIDTH: UInt = 0x4b1u

const val TMT_SCROLLBARWIDTH: UInt = 0x4b2u

const val TMT_SCROLLBARHEIGHT: UInt = 0x4b3u

const val TMT_CAPTIONBARWIDTH: UInt = 0x4b4u

const val TMT_CAPTIONBARHEIGHT: UInt = 0x4b5u

const val TMT_SMCAPTIONBARWIDTH: UInt = 0x4b6u

const val TMT_SMCAPTIONBARHEIGHT: UInt = 0x4b7u

const val TMT_MENUBARWIDTH: UInt = 0x4b8u

const val TMT_MENUBARHEIGHT: UInt = 0x4b9u

const val TMT_PADDEDBORDERWIDTH: UInt = 0x4bau

const val TMT_FIRSTSIZE: UInt = 0x4b1u

const val TMT_LASTSIZE: UInt = 0x4bau

const val TMT_MINCOLORDEPTH: UInt = 0x515u

const val TMT_FIRSTINT: UInt = 0x515u

const val TMT_LASTINT: UInt = 0x515u

const val TMT_CSSNAME: UInt = 0x579u

const val TMT_XMLNAME: UInt = 0x57au

const val TMT_LASTUPDATED: UInt = 0x57bu

const val TMT_ALIAS: UInt = 0x57cu

const val TMT_FIRSTSTRING: UInt = 0x579u

const val TMT_LASTSTRING: UInt = 0x57cu

const val TMT_SCROLLBAR: UInt = 0x641u

const val TMT_BACKGROUND: UInt = 0x642u

const val TMT_ACTIVECAPTION: UInt = 0x643u

const val TMT_INACTIVECAPTION: UInt = 0x644u

const val TMT_MENU: UInt = 0x645u

const val TMT_WINDOW: UInt = 0x646u

const val TMT_WINDOWFRAME: UInt = 0x647u

const val TMT_MENUTEXT: UInt = 0x648u

const val TMT_WINDOWTEXT: UInt = 0x649u

const val TMT_CAPTIONTEXT: UInt = 0x64au

const val TMT_ACTIVEBORDER: UInt = 0x64bu

const val TMT_INACTIVEBORDER: UInt = 0x64cu

const val TMT_APPWORKSPACE: UInt = 0x64du

const val TMT_HIGHLIGHT: UInt = 0x64eu

const val TMT_HIGHLIGHTTEXT: UInt = 0x64fu

const val TMT_BTNFACE: UInt = 0x650u

const val TMT_BTNSHADOW: UInt = 0x651u

const val TMT_GRAYTEXT: UInt = 0x652u

const val TMT_BTNTEXT: UInt = 0x653u

const val TMT_INACTIVECAPTIONTEXT: UInt = 0x654u

const val TMT_BTNHIGHLIGHT: UInt = 0x655u

const val TMT_DKSHADOW3D: UInt = 0x656u

const val TMT_LIGHT3D: UInt = 0x657u

const val TMT_INFOTEXT: UInt = 0x658u

const val TMT_INFOBK: UInt = 0x659u

const val TMT_BUTTONALTERNATEFACE: UInt = 0x65au

const val TMT_HOTTRACKING: UInt = 0x65bu

const val TMT_GRADIENTACTIVECAPTION: UInt = 0x65cu

const val TMT_GRADIENTINACTIVECAPTION: UInt = 0x65du

const val TMT_MENUHILIGHT: UInt = 0x65eu

const val TMT_MENUBAR: UInt = 0x65fu

const val TMT_FIRSTCOLOR: UInt = 0x641u

const val TMT_LASTCOLOR: UInt = 0x65fu

const val TMT_FROMHUE1: UInt = 0x709u

const val TMT_FROMHUE2: UInt = 0x70au

const val TMT_FROMHUE3: UInt = 0x70bu

const val TMT_FROMHUE4: UInt = 0x70cu

const val TMT_FROMHUE5: UInt = 0x70du

const val TMT_TOHUE1: UInt = 0x70eu

const val TMT_TOHUE2: UInt = 0x70fu

const val TMT_TOHUE3: UInt = 0x710u

const val TMT_TOHUE4: UInt = 0x711u

const val TMT_TOHUE5: UInt = 0x712u

const val TMT_FROMCOLOR1: UInt = 0x7d1u

const val TMT_FROMCOLOR2: UInt = 0x7d2u

const val TMT_FROMCOLOR3: UInt = 0x7d3u

const val TMT_FROMCOLOR4: UInt = 0x7d4u

const val TMT_FROMCOLOR5: UInt = 0x7d5u

const val TMT_TOCOLOR1: UInt = 0x7d6u

const val TMT_TOCOLOR2: UInt = 0x7d7u

const val TMT_TOCOLOR3: UInt = 0x7d8u

const val TMT_TOCOLOR4: UInt = 0x7d9u

const val TMT_TOCOLOR5: UInt = 0x7dau

const val TMT_TRANSPARENT: UInt = 0x899u

const val TMT_AUTOSIZE: UInt = 0x89au

const val TMT_BORDERONLY: UInt = 0x89bu

const val TMT_COMPOSITED: UInt = 0x89cu

const val TMT_BGFILL: UInt = 0x89du

const val TMT_GLYPHTRANSPARENT: UInt = 0x89eu

const val TMT_GLYPHONLY: UInt = 0x89fu

const val TMT_ALWAYSSHOWSIZINGBAR: UInt = 0x8a0u

const val TMT_MIRRORIMAGE: UInt = 0x8a1u

const val TMT_UNIFORMSIZING: UInt = 0x8a2u

const val TMT_INTEGRALSIZING: UInt = 0x8a3u

const val TMT_SOURCEGROW: UInt = 0x8a4u

const val TMT_SOURCESHRINK: UInt = 0x8a5u

const val TMT_DRAWBORDERS: UInt = 0x8a6u

const val TMT_NOETCHEDEFFECT: UInt = 0x8a7u

const val TMT_TEXTAPPLYOVERLAY: UInt = 0x8a8u

const val TMT_TEXTGLOW: UInt = 0x8a9u

const val TMT_TEXTITALIC: UInt = 0x8aau

const val TMT_COMPOSITEDOPAQUE: UInt = 0x8abu

const val TMT_LOCALIZEDMIRRORIMAGE: UInt = 0x8acu

const val TMT_IMAGECOUNT: UInt = 0x961u

const val TMT_ALPHALEVEL: UInt = 0x962u

const val TMT_BORDERSIZE: UInt = 0x963u

const val TMT_ROUNDCORNERWIDTH: UInt = 0x964u

const val TMT_ROUNDCORNERHEIGHT: UInt = 0x965u

const val TMT_GRADIENTRATIO1: UInt = 0x966u

const val TMT_GRADIENTRATIO2: UInt = 0x967u

const val TMT_GRADIENTRATIO3: UInt = 0x968u

const val TMT_GRADIENTRATIO4: UInt = 0x969u

const val TMT_GRADIENTRATIO5: UInt = 0x96au

const val TMT_PROGRESSCHUNKSIZE: UInt = 0x96bu

const val TMT_PROGRESSSPACESIZE: UInt = 0x96cu

const val TMT_SATURATION: UInt = 0x96du

const val TMT_TEXTBORDERSIZE: UInt = 0x96eu

const val TMT_ALPHATHRESHOLD: UInt = 0x96fu

const val TMT_WIDTH: UInt = 0x970u

const val TMT_HEIGHT: UInt = 0x971u

const val TMT_GLYPHINDEX: UInt = 0x972u

const val TMT_TRUESIZESTRETCHMARK: UInt = 0x973u

const val TMT_MINDPI1: UInt = 0x974u

const val TMT_MINDPI2: UInt = 0x975u

const val TMT_MINDPI3: UInt = 0x976u

const val TMT_MINDPI4: UInt = 0x977u

const val TMT_MINDPI5: UInt = 0x978u

const val TMT_TEXTGLOWSIZE: UInt = 0x979u

const val TMT_FRAMESPERSECOND: UInt = 0x97au

const val TMT_PIXELSPERFRAME: UInt = 0x97bu

const val TMT_ANIMATIONDELAY: UInt = 0x97cu

const val TMT_GLOWINTENSITY: UInt = 0x97du

const val TMT_OPACITY: UInt = 0x97eu

const val TMT_COLORIZATIONCOLOR: UInt = 0x97fu

const val TMT_COLORIZATIONOPACITY: UInt = 0x980u

const val TMT_MINDPI6: UInt = 0x981u

const val TMT_MINDPI7: UInt = 0x982u

const val TMT_GLYPHFONT: UInt = 0xa29u

const val TMT_IMAGEFILE: UInt = 0xbb9u

const val TMT_IMAGEFILE1: UInt = 0xbbau

const val TMT_IMAGEFILE2: UInt = 0xbbbu

const val TMT_IMAGEFILE3: UInt = 0xbbcu

const val TMT_IMAGEFILE4: UInt = 0xbbdu

const val TMT_IMAGEFILE5: UInt = 0xbbeu

const val TMT_GLYPHIMAGEFILE: UInt = 0xbc0u

const val TMT_IMAGEFILE6: UInt = 0xbc1u

const val TMT_IMAGEFILE7: UInt = 0xbc2u

const val TMT_TEXT: UInt = 0xc81u

const val TMT_CLASSICVALUE: UInt = 0xc82u

const val TMT_OFFSET: UInt = 0xd49u

const val TMT_TEXTSHADOWOFFSET: UInt = 0xd4au

const val TMT_MINSIZE: UInt = 0xd4bu

const val TMT_MINSIZE1: UInt = 0xd4cu

const val TMT_MINSIZE2: UInt = 0xd4du

const val TMT_MINSIZE3: UInt = 0xd4eu

const val TMT_MINSIZE4: UInt = 0xd4fu

const val TMT_MINSIZE5: UInt = 0xd50u

const val TMT_NORMALSIZE: UInt = 0xd51u

const val TMT_MINSIZE6: UInt = 0xd52u

const val TMT_MINSIZE7: UInt = 0xd53u

const val TMT_SIZINGMARGINS: UInt = 0xe11u

const val TMT_CONTENTMARGINS: UInt = 0xe12u

const val TMT_CAPTIONMARGINS: UInt = 0xe13u

const val TMT_BORDERCOLOR: UInt = 0xed9u

const val TMT_FILLCOLOR: UInt = 0xedau

const val TMT_TEXTCOLOR: UInt = 0xedbu

const val TMT_EDGELIGHTCOLOR: UInt = 0xedcu

const val TMT_EDGEHIGHLIGHTCOLOR: UInt = 0xeddu

const val TMT_EDGESHADOWCOLOR: UInt = 0xedeu

const val TMT_EDGEDKSHADOWCOLOR: UInt = 0xedfu

const val TMT_EDGEFILLCOLOR: UInt = 0xee0u

const val TMT_TRANSPARENTCOLOR: UInt = 0xee1u

const val TMT_GRADIENTCOLOR1: UInt = 0xee2u

const val TMT_GRADIENTCOLOR2: UInt = 0xee3u

const val TMT_GRADIENTCOLOR3: UInt = 0xee4u

const val TMT_GRADIENTCOLOR4: UInt = 0xee5u

const val TMT_GRADIENTCOLOR5: UInt = 0xee6u

const val TMT_SHADOWCOLOR: UInt = 0xee7u

const val TMT_GLOWCOLOR: UInt = 0xee8u

const val TMT_TEXTBORDERCOLOR: UInt = 0xee9u

const val TMT_TEXTSHADOWCOLOR: UInt = 0xeeau

const val TMT_GLYPHTEXTCOLOR: UInt = 0xeebu

const val TMT_GLYPHTRANSPARENTCOLOR: UInt = 0xeecu

const val TMT_FILLCOLORHINT: UInt = 0xeedu

const val TMT_BORDERCOLORHINT: UInt = 0xeeeu

const val TMT_ACCENTCOLORHINT: UInt = 0xeefu

const val TMT_TEXTCOLORHINT: UInt = 0xef0u

const val TMT_HEADING1TEXTCOLOR: UInt = 0xef1u

const val TMT_HEADING2TEXTCOLOR: UInt = 0xef2u

const val TMT_BODYTEXTCOLOR: UInt = 0xef3u

const val TMT_BGTYPE: UInt = 0xfa1u

const val TMT_BORDERTYPE: UInt = 0xfa2u

const val TMT_FILLTYPE: UInt = 0xfa3u

const val TMT_SIZINGTYPE: UInt = 0xfa4u

const val TMT_HALIGN: UInt = 0xfa5u

const val TMT_CONTENTALIGNMENT: UInt = 0xfa6u

const val TMT_VALIGN: UInt = 0xfa7u

const val TMT_OFFSETTYPE: UInt = 0xfa8u

const val TMT_ICONEFFECT: UInt = 0xfa9u

const val TMT_TEXTSHADOWTYPE: UInt = 0xfaau

const val TMT_IMAGELAYOUT: UInt = 0xfabu

const val TMT_GLYPHTYPE: UInt = 0xfacu

const val TMT_IMAGESELECTTYPE: UInt = 0xfadu

const val TMT_GLYPHFONTSIZINGTYPE: UInt = 0xfaeu

const val TMT_TRUESIZESCALINGTYPE: UInt = 0xfafu

const val TMT_USERPICTURE: UInt = 0x1389u

const val TMT_DEFAULTPANESIZE: UInt = 0x138au

const val TMT_BLENDCOLOR: UInt = 0x138bu

const val TMT_CUSTOMSPLITRECT: UInt = 0x138cu

const val TMT_ANIMATIONBUTTONRECT: UInt = 0x138du

const val TMT_ANIMATIONDURATION: UInt = 0x138eu

const val TMT_TRANSITIONDURATIONS: UInt = 0x1770u

const val TMT_SCALEDBACKGROUND: UInt = 0x1b59u

const val TMT_ATLASIMAGE: UInt = 0x1f40u

const val TMT_ATLASINPUTIMAGE: UInt = 0x1f41u

const val TMT_ATLASRECT: UInt = 0x1f42u

typealias THUMBBOTTOMSTATES = Int

const val TUBS_NORMAL: Int = 1

const val TUBS_HOT: Int = 2

const val TUBS_PRESSED: Int = 3

const val TUBS_FOCUSED: Int = 4

const val TUBS_DISABLED: Int = 5

typealias THUMBLEFTSTATES = Int

const val TUVLS_NORMAL: Int = 1

const val TUVLS_HOT: Int = 2

const val TUVLS_PRESSED: Int = 3

const val TUVLS_FOCUSED: Int = 4

const val TUVLS_DISABLED: Int = 5

typealias THUMBRIGHTSTATES = Int

const val TUVRS_NORMAL: Int = 1

const val TUVRS_HOT: Int = 2

const val TUVRS_PRESSED: Int = 3

const val TUVRS_FOCUSED: Int = 4

const val TUVRS_DISABLED: Int = 5

typealias THUMBSTATES = Int

const val TUS_NORMAL: Int = 1

const val TUS_HOT: Int = 2

const val TUS_PRESSED: Int = 3

const val TUS_FOCUSED: Int = 4

const val TUS_DISABLED: Int = 5

typealias THUMBTOPSTATES = Int

const val TUTS_NORMAL: Int = 1

const val TUTS_HOT: Int = 2

const val TUTS_PRESSED: Int = 3

const val TUTS_FOCUSED: Int = 4

const val TUTS_DISABLED: Int = 5

typealias THUMBVERTSTATES = Int

const val TUVS_NORMAL: Int = 1

const val TUVS_HOT: Int = 2

const val TUVS_PRESSED: Int = 3

const val TUVS_FOCUSED: Int = 4

const val TUVS_DISABLED: Int = 5

typealias TICSSTATES = Int

const val TSS_NORMAL: Int = 1

typealias TICSVERTSTATES = Int

const val TSVS_NORMAL: Int = 1

typealias TITLEBARSTATES = Int

const val AW_S_TITLEBAR_ACTIVE: Int = 1

const val AW_S_TITLEBAR_INACTIVE: Int = 2

typealias TOOLBARPARTS = Int

const val TP_BUTTON: Int = 1

const val TP_DROPDOWNBUTTON: Int = 2

const val TP_SPLITBUTTON: Int = 3

const val TP_SPLITBUTTONDROPDOWN: Int = 4

const val TP_SEPARATOR: Int = 5

const val TP_SEPARATORVERT: Int = 6

const val TP_DROPDOWNBUTTONGLYPH: Int = 7

typealias TOOLBARSTYLESTATES = Int

const val TS_NORMAL: Int = 1

const val TS_HOT: Int = 2

const val TS_PRESSED: Int = 3

const val TS_DISABLED: Int = 4

const val TS_CHECKED: Int = 5

const val TS_HOTCHECKED: Int = 6

const val TS_NEARHOT: Int = 7

const val TS_OTHERSIDEHOT: Int = 8

typealias TOOLTIPPARTS = Int

const val TTP_STANDARD: Int = 1

const val TTP_STANDARDTITLE: Int = 2

const val TTP_BALLOON: Int = 3

const val TTP_BALLOONTITLE: Int = 4

const val TTP_CLOSE: Int = 5

const val TTP_BALLOONSTEM: Int = 6

const val TTP_WRENCH: Int = 7

typealias TOOLTIP_FLAGS = UInt

const val TTF_IDISHWND: UInt = 0x1u

const val TTF_CENTERTIP: UInt = 0x2u

const val TTF_RTLREADING: UInt = 0x4u

const val TTF_SUBCLASS: UInt = 0x10u

const val TTF_TRACK: UInt = 0x20u

const val TTF_ABSOLUTE: UInt = 0x80u

const val TTF_TRANSPARENT: UInt = 0x100u

const val TTF_PARSELINKS: UInt = 0x1000u

const val TTF_DI_SETITEM: UInt = 0x8000u

typealias TOPTABITEMBOTHEDGESTATES = Int

const val TTIBES_NORMAL: Int = 1

const val TTIBES_HOT: Int = 2

const val TTIBES_SELECTED: Int = 3

const val TTIBES_DISABLED: Int = 4

const val TTIBES_FOCUSED: Int = 5

typealias TOPTABITEMLEFTEDGESTATES = Int

const val TTILES_NORMAL: Int = 1

const val TTILES_HOT: Int = 2

const val TTILES_SELECTED: Int = 3

const val TTILES_DISABLED: Int = 4

const val TTILES_FOCUSED: Int = 5

typealias TOPTABITEMRIGHTEDGESTATES = Int

const val TTIRES_NORMAL: Int = 1

const val TTIRES_HOT: Int = 2

const val TTIRES_SELECTED: Int = 3

const val TTIRES_DISABLED: Int = 4

const val TTIRES_FOCUSED: Int = 5

typealias TOPTABITEMSTATES = Int

const val TTIS_NORMAL: Int = 1

const val TTIS_HOT: Int = 2

const val TTIS_SELECTED: Int = 3

const val TTIS_DISABLED: Int = 4

const val TTIS_FOCUSED: Int = 5

class TOUCH_HIT_TESTING_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var pointerId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val point: platform.windows.POINT get() = memberAt(4L)
    val boundingBox: platform.windows.RECT get() = memberAt(12L)
    val nonOccludedBoundingBox: platform.windows.RECT get() = memberAt(28L)
    var orientation: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class TOUCH_HIT_TESTING_PROXIMITY_EVALUATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var score: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val adjustedPoint: platform.windows.POINT get() = memberAt(4L)
}

typealias TRACKBARPARTS = Int

const val TKP_TRACK: Int = 1

const val TKP_TRACKVERT: Int = 2

const val TKP_THUMB: Int = 3

const val TKP_THUMBBOTTOM: Int = 4

const val TKP_THUMBTOP: Int = 5

const val TKP_THUMBVERT: Int = 6

const val TKP_THUMBLEFT: Int = 7

const val TKP_THUMBRIGHT: Int = 8

const val TKP_TICS: Int = 9

const val TKP_TICSVERT: Int = 10

typealias TRACKBARSTYLESTATES = Int

const val TKS_NORMAL: Int = 1

typealias TRACKSTATES = Int

const val TRS_NORMAL: Int = 1

typealias TRACKVERTSTATES = Int

const val TRVS_NORMAL: Int = 1

typealias TRAILINGGRIDCELLSTATES = Int

const val MCTGC_HOT: Int = 1

const val MCTGC_HASSTATE: Int = 2

const val MCTGC_HASSTATEHOT: Int = 3

const val MCTGC_TODAY: Int = 4

const val MCTGC_TODAYSELECTED: Int = 5

const val MCTGC_SELECTED: Int = 6

const val MCTGC_SELECTEDHOT: Int = 7

typealias TRAILINGGRIDCELLUPPERSTATES = Int

const val MCTGCU_HOT: Int = 1

const val MCTGCU_HASSTATE: Int = 2

const val MCTGCU_HASSTATEHOT: Int = 3

const val MCTGCU_SELECTED: Int = 4

const val MCTGCU_SELECTEDHOT: Int = 5

typealias TRANSPARENTBACKGROUNDSTATES = Int

const val CBTBS_NORMAL: Int = 1

const val CBTBS_HOT: Int = 2

const val CBTBS_DISABLED: Int = 3

const val CBTBS_FOCUSED: Int = 4

typealias TRANSPARENTBARSTATES = Int

const val PBBS_NORMAL: Int = 1

const val PBBS_PARTIAL: Int = 2

typealias TRANSPARENTBARVERTSTATES = Int

const val PBBVS_NORMAL: Int = 1

const val PBBVS_PARTIAL: Int = 2

typealias TRAYNOTIFYPARTS = Int

const val TNP_BACKGROUND: Int = 1

const val TNP_ANIMBACKGROUND: Int = 2

typealias TREEITEMSTATES = Int

const val TREIS_NORMAL: Int = 1

const val TREIS_HOT: Int = 2

const val TREIS_SELECTED: Int = 3

const val TREIS_DISABLED: Int = 4

const val TREIS_SELECTEDNOTFOCUS: Int = 5

const val TREIS_HOTSELECTED: Int = 6

typealias TREEVIEWPARTS = Int

const val TVP_TREEITEM: Int = 1

const val TVP_GLYPH: Int = 2

const val TVP_BRANCH: Int = 3

const val TVP_HOTGLYPH: Int = 4

typealias TREE_VIEW_ITEM_STATE_FLAGS = UInt

const val TVIS_SELECTED: UInt = 0x2u

const val TVIS_CUT: UInt = 0x4u

const val TVIS_DROPHILITED: UInt = 0x8u

const val TVIS_BOLD: UInt = 0x10u

const val TVIS_EXPANDED: UInt = 0x20u

const val TVIS_EXPANDEDONCE: UInt = 0x40u

const val TVIS_EXPANDPARTIAL: UInt = 0x80u

const val TVIS_OVERLAYMASK: UInt = 0xf00u

const val TVIS_STATEIMAGEMASK: UInt = 0xf000u

const val TVIS_USERMASK: UInt = 0xf000u

const val TVIS_EX_FLAT: UInt = 0x1u

const val TVIS_EX_DISABLED: UInt = 0x2u

const val TVIS_EX_ALL: UInt = 0x2u

typealias TRUESIZESCALINGTYPE = Int

const val TSST_NONE: Int = 0

const val TSST_SIZE: Int = 1

const val TSST_DPI: Int = 2

class TTGETTITLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uTitleBitmap: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cch: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class TTHITTESTINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val pt: platform.windows.POINT get() = memberAt(8L)
    val ti: TTTOOLINFOA get() = memberAt(16L)
}

class TTHITTESTINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val pt: platform.windows.POINT get() = memberAt(8L)
    val ti: TTTOOLINFOW get() = memberAt(16L)
}

class TTTOOLINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var uId: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val rect: platform.windows.RECT get() = memberAt(24L)
    var hinst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var lpReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class TTTOOLINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var uFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var uId: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val rect: platform.windows.RECT get() = memberAt(24L)
    var hinst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var lpReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class TVGETITEMPARTRECTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hti: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var prc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var partID: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class TVHITTESTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val pt: platform.windows.POINT get() = memberAt(0L)
    var flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var hItem: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

typealias TVHITTESTINFO_FLAGS = UInt

const val TVHT_ABOVE: UInt = 0x100u

const val TVHT_BELOW: UInt = 0x200u

const val TVHT_NOWHERE: UInt = 0x1u

const val TVHT_ONITEM: UInt = 0x46u

const val TVHT_ONITEMBUTTON: UInt = 0x10u

const val TVHT_ONITEMICON: UInt = 0x2u

const val TVHT_ONITEMINDENT: UInt = 0x8u

const val TVHT_ONITEMLABEL: UInt = 0x4u

const val TVHT_ONITEMRIGHT: UInt = 0x20u

const val TVHT_ONITEMSTATEICON: UInt = 0x40u

const val TVHT_TOLEFT: UInt = 0x800u

const val TVHT_TORIGHT: UInt = 0x400u

class TVINSERTSTRUCTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(80, 8)

        val itemex: TVITEMEXA get() = memberAt(0L)
        val item: TVITEMA get() = memberAt(0L)
    }

    var hParent: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var hInsertAfter: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

class TVINSERTSTRUCTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(80, 8)

        val itemex: TVITEMEXW get() = memberAt(0L)
        val item: TVITEMW get() = memberAt(0L)
    }

    var hParent: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var hInsertAfter: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

class TVITEMA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hItem: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var state: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var stateMask: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var iSelectedImage: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var cChildren: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
}

class TVITEMEXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hItem: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var state: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var stateMask: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var iSelectedImage: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var cChildren: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var iIntegral: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var uStateEx: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var iExpandedImage: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var iReserved: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
}

class TVITEMEXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hItem: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var state: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var stateMask: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var iSelectedImage: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var cChildren: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var iIntegral: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var uStateEx: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var hwnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var iExpandedImage: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var iReserved: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
}

typealias TVITEMEXW_CHILDREN = Int

const val I_ZERO: Int = 0

const val I_ONE_OR_MORE: Int = 1

const val I_CHILDRENCALLBACK: Int = -1

const val I_CHILDRENAUTO: Int = -2

typealias TVITEMPART = Int

const val TVGIPR_BUTTON: Int = 1

class TVITEMW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hItem: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var state: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var stateMask: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var iImage: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var iSelectedImage: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var cChildren: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
}

typealias TVITEM_MASK = UInt

const val TVIF_CHILDREN: UInt = 0x40u

const val TVIF_DI_SETITEM: UInt = 0x1000u

const val TVIF_HANDLE: UInt = 0x10u

const val TVIF_IMAGE: UInt = 0x2u

const val TVIF_PARAM: UInt = 0x4u

const val TVIF_SELECTEDIMAGE: UInt = 0x20u

const val TVIF_STATE: UInt = 0x8u

const val TVIF_TEXT: UInt = 0x1u

const val TVIF_EXPANDEDIMAGE: UInt = 0x200u

const val TVIF_INTEGRAL: UInt = 0x80u

const val TVIF_STATEEX: UInt = 0x100u

class TVSORTCB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hParent: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var lpfnCompare: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

class UDACCEL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var nSec: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var nInc: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias UPDATEMETADATASTATES = Int

const val DDUPDATEMETADATA_HIGHLIGHT: Int = 1

const val DDUPDATEMETADATA_NOHIGHLIGHT: Int = 2

typealias UPHORZSTATES = Int

const val UPHZS_NORMAL: Int = 1

const val UPHZS_HOT: Int = 2

const val UPHZS_PRESSED: Int = 3

const val UPHZS_DISABLED: Int = 4

typealias UPSTATES = Int

const val UPS_NORMAL: Int = 1

const val UPS_HOT: Int = 2

const val UPS_PRESSED: Int = 3

const val UPS_DISABLED: Int = 4

class USAGE_PROPERTIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var level: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var page: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var usage: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var logicalMinimum: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var logicalMaximum: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var unit: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var exponent: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
    var count: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var physicalMinimum: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var physicalMaximum: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

typealias USERTILEPARTS = Int

const val UTP_STROKEBACKGROUND: Int = 1

const val UTP_HOVERBACKGROUND: Int = 2

typealias VALIGN = Int

const val VA_TOP: Int = 0

const val VA_CENTER: Int = 1

const val VA_BOTTOM: Int = 2

typealias VERTSCROLLSTATES = Int

const val VSS_NORMAL: Int = 1

const val VSS_HOT: Int = 2

const val VSS_PUSHED: Int = 3

const val VSS_DISABLED: Int = 4

typealias VERTTHUMBSTATES = Int

const val VTS_NORMAL: Int = 1

const val VTS_HOT: Int = 2

const val VTS_PUSHED: Int = 3

const val VTS_DISABLED: Int = 4

typealias WARNINGSTATES = Int

const val DDWARNING_HIGHLIGHT: Int = 1

const val DDWARNING_NOHIGHLIGHT: Int = 2

typealias WINDOWPARTS = Int

const val WP_CAPTION: Int = 1

const val WP_SMALLCAPTION: Int = 2

const val WP_MINCAPTION: Int = 3

const val WP_SMALLMINCAPTION: Int = 4

const val WP_MAXCAPTION: Int = 5

const val WP_SMALLMAXCAPTION: Int = 6

const val WP_FRAMELEFT: Int = 7

const val WP_FRAMERIGHT: Int = 8

const val WP_FRAMEBOTTOM: Int = 9

const val WP_SMALLFRAMELEFT: Int = 10

const val WP_SMALLFRAMERIGHT: Int = 11

const val WP_SMALLFRAMEBOTTOM: Int = 12

const val WP_SYSBUTTON: Int = 13

const val WP_MDISYSBUTTON: Int = 14

const val WP_MINBUTTON: Int = 15

const val WP_MDIMINBUTTON: Int = 16

const val WP_MAXBUTTON: Int = 17

const val WP_CLOSEBUTTON: Int = 18

const val WP_SMALLCLOSEBUTTON: Int = 19

const val WP_MDICLOSEBUTTON: Int = 20

const val WP_RESTOREBUTTON: Int = 21

const val WP_MDIRESTOREBUTTON: Int = 22

const val WP_HELPBUTTON: Int = 23

const val WP_MDIHELPBUTTON: Int = 24

const val WP_HORZSCROLL: Int = 25

const val WP_HORZTHUMB: Int = 26

const val WP_VERTSCROLL: Int = 27

const val WP_VERTTHUMB: Int = 28

const val WP_DIALOG: Int = 29

const val WP_CAPTIONSIZINGTEMPLATE: Int = 30

const val WP_SMALLCAPTIONSIZINGTEMPLATE: Int = 31

const val WP_FRAMELEFTSIZINGTEMPLATE: Int = 32

const val WP_SMALLFRAMELEFTSIZINGTEMPLATE: Int = 33

const val WP_FRAMERIGHTSIZINGTEMPLATE: Int = 34

const val WP_SMALLFRAMERIGHTSIZINGTEMPLATE: Int = 35

const val WP_FRAMEBOTTOMSIZINGTEMPLATE: Int = 36

const val WP_SMALLFRAMEBOTTOMSIZINGTEMPLATE: Int = 37

const val WP_FRAME: Int = 38

const val WP_BORDER: Int = 39

typealias WINDOWTHEMEATTRIBUTETYPE = Int

const val WTA_NONCLIENT: Int = 1

typealias WORD_BREAK_ACTION = Int

const val WB_CLASSIFY: Int = 3

const val WB_ISDELIMITER: Int = 2

const val WB_LEFT: Int = 0

const val WB_LEFTBREAK: Int = 6

const val WB_MOVEWORDLEFT: Int = 4

const val WB_MOVEWORDRIGHT: Int = 5

const val WB_RIGHT: Int = 1

const val WB_RIGHTBREAK: Int = 7

typealias WRENCHSTATES = Int

const val TTWS_NORMAL: Int = 1

const val TTWS_HOT: Int = 2

const val TTWS_PRESSED: Int = 3

typealias WSB_PROP = Int

const val WSB_PROP_CXHSCROLL: Int = 2

const val WSB_PROP_CXHTHUMB: Int = 16

const val WSB_PROP_CXVSCROLL: Int = 8

const val WSB_PROP_CYHSCROLL: Int = 4

const val WSB_PROP_CYVSCROLL: Int = 1

const val WSB_PROP_CYVTHUMB: Int = 32

const val WSB_PROP_HBKGCOLOR: Int = 128

const val WSB_PROP_HSTYLE: Int = 512

const val WSB_PROP_PALETTE: Int = 2048

const val WSB_PROP_VBKGCOLOR: Int = 64

const val WSB_PROP_VSTYLE: Int = 256

const val WSB_PROP_WINSTYLE: Int = 1024

class WTA_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias _LI_METRIC = Int

const val LIM_SMALL: Int = 0

const val LIM_LARGE: Int = 1

