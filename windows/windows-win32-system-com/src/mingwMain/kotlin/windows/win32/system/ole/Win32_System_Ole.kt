@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.ole

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(448)

typealias ACTIVATEFLAGS = Int

const val ACTIVATE_WINDOWLESS: Int = 1

typealias ACTIVEOBJECT_FLAGS = UInt

const val ACTIVEOBJECT_STRONG: UInt = 0x0u

const val ACTIVEOBJECT_WEAK: UInt = 0x1u

class ARRAYDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val tdescElem: windows.win32.system.com.TYPEDESC get() = memberAt(0L)
    var cDims: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    val rgbounds: CPointer<windows.win32.system.com.SAFEARRAYBOUND> get() = arrayMemberAt(20L)
}

const val CTL_E_ILLEGALFUNCTIONCALL: Int = -2146828283

const val CONNECT_E_FIRST: Int = -2147220992

const val SELFREG_E_FIRST: Int = -2147220992

const val PERPROP_E_FIRST: Int = -2147220992

const val OLECMDERR_E_FIRST: Int = -2147221248

const val OLECMDERR_E_DISABLED: Int = -2147221247

const val OLECMDERR_E_NOHELP: Int = -2147221246

const val OLECMDERR_E_CANCELED: Int = -2147221245

const val OLECMDERR_E_UNKNOWNGROUP: Int = -2147221244

const val CONNECT_E_NOCONNECTION: Int = -2147220992

const val CONNECT_E_ADVISELIMIT: Int = -2147220991

const val CONNECT_E_CANNOTCONNECT: Int = -2147220990

const val CONNECT_E_OVERRIDDEN: Int = -2147220989

const val SELFREG_E_TYPELIB: Int = -2147220992

const val SELFREG_E_CLASS: Int = -2147220991

const val PERPROP_E_NOPAGEAVAILABLE: Int = -2147220992

val CLSID_CFontPropPage: CValue<GUID> get() = guidOf(0xbe35200u, 0x8f91u, 0x11ceu, 0x9de300aa004bb851uL)

val CLSID_CColorPropPage: CValue<GUID> get() = guidOf(0xbe35201u, 0x8f91u, 0x11ceu, 0x9de300aa004bb851uL)

val CLSID_CPicturePropPage: CValue<GUID> get() = guidOf(0xbe35202u, 0x8f91u, 0x11ceu, 0x9de300aa004bb851uL)

val CLSID_PersistPropset: CValue<GUID> get() = guidOf(0xfb8f0821u, 0x164u, 0x101bu, 0x84ed08002b2ec713uL)

val CLSID_ConvertVBX: CValue<GUID> get() = guidOf(0xfb8f0822u, 0x164u, 0x101bu, 0x84ed08002b2ec713uL)

val CLSID_StdFont: CValue<GUID> get() = guidOf(0xbe35203u, 0x8f91u, 0x11ceu, 0x9de300aa004bb851uL)

val CLSID_StdPicture: CValue<GUID> get() = guidOf(0xbe35204u, 0x8f91u, 0x11ceu, 0x9de300aa004bb851uL)

val GUID_HIMETRIC: CValue<GUID> get() = guidOf(0x66504300u, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_COLOR: CValue<GUID> get() = guidOf(0x66504301u, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_XPOSPIXEL: CValue<GUID> get() = guidOf(0x66504302u, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_YPOSPIXEL: CValue<GUID> get() = guidOf(0x66504303u, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_XSIZEPIXEL: CValue<GUID> get() = guidOf(0x66504304u, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_YSIZEPIXEL: CValue<GUID> get() = guidOf(0x66504305u, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_XPOS: CValue<GUID> get() = guidOf(0x66504306u, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_YPOS: CValue<GUID> get() = guidOf(0x66504307u, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_XSIZE: CValue<GUID> get() = guidOf(0x66504308u, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_YSIZE: CValue<GUID> get() = guidOf(0x66504309u, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_TRISTATE: CValue<GUID> get() = guidOf(0x6650430au, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_OPTIONVALUEEXCLUSIVE: CValue<GUID> get() = guidOf(0x6650430bu, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_CHECKVALUEEXCLUSIVE: CValue<GUID> get() = guidOf(0x6650430cu, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_FONTNAME: CValue<GUID> get() = guidOf(0x6650430du, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_FONTSIZE: CValue<GUID> get() = guidOf(0x6650430eu, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_FONTBOLD: CValue<GUID> get() = guidOf(0x6650430fu, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_FONTITALIC: CValue<GUID> get() = guidOf(0x66504310u, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_FONTUNDERSCORE: CValue<GUID> get() = guidOf(0x66504311u, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_FONTSTRIKETHROUGH: CValue<GUID> get() = guidOf(0x66504312u, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

val GUID_HANDLE: CValue<GUID> get() = guidOf(0x66504313u, 0xbe0fu, 0x101au, 0x8bbb00aa00300cabuL)

const val CONNECT_E_LAST: Int = -2147220977

const val CONNECT_S_FIRST: Int = 262656

const val CONNECT_S_LAST: Int = 262671

const val SELFREG_E_LAST: Int = -2147220977

const val SELFREG_S_FIRST: Int = 262656

const val SELFREG_S_LAST: Int = 262671

const val PERPROP_E_LAST: Int = -2147220977

const val PERPROP_S_FIRST: Int = 262656

const val PERPROP_S_LAST: Int = 262671

const val OLEIVERB_PROPERTIES: Int = -7

const val VT_STREAMED_PROPSET: UInt = 0x49u

const val VT_STORED_PROPSET: UInt = 0x4au

const val VT_BLOB_PROPSET: UInt = 0x4bu

const val VT_VERBOSE_ENUM: UInt = 0x4cu

const val OCM__BASE: UInt = 0x2000u

const val DISPID_AUTOSIZE: Int = -500

const val DISPID_BACKCOLOR: Int = -501

const val DISPID_BACKSTYLE: Int = -502

const val DISPID_BORDERCOLOR: Int = -503

const val DISPID_BORDERSTYLE: Int = -504

const val DISPID_BORDERWIDTH: Int = -505

const val DISPID_DRAWMODE: Int = -507

const val DISPID_DRAWSTYLE: Int = -508

const val DISPID_DRAWWIDTH: Int = -509

const val DISPID_FILLCOLOR: Int = -510

const val DISPID_FILLSTYLE: Int = -511

const val DISPID_FONT: Int = -512

const val DISPID_FORECOLOR: Int = -513

const val DISPID_ENABLED: Int = -514

const val DISPID_HWND: Int = -515

const val DISPID_TABSTOP: Int = -516

const val DISPID_TEXT: Int = -517

const val DISPID_CAPTION: Int = -518

const val DISPID_BORDERVISIBLE: Int = -519

const val DISPID_APPEARANCE: Int = -520

const val DISPID_MOUSEPOINTER: Int = -521

const val DISPID_MOUSEICON: Int = -522

const val DISPID_PICTURE: Int = -523

const val DISPID_VALID: Int = -524

const val DISPID_READYSTATE: Int = -525

const val DISPID_LISTINDEX: Int = -526

const val DISPID_SELECTED: Int = -527

const val DISPID_LIST: Int = -528

const val DISPID_COLUMN: Int = -529

const val DISPID_LISTCOUNT: Int = -531

const val DISPID_MULTISELECT: Int = -532

const val DISPID_MAXLENGTH: Int = -533

const val DISPID_PASSWORDCHAR: Int = -534

const val DISPID_SCROLLBARS: Int = -535

const val DISPID_WORDWRAP: Int = -536

const val DISPID_MULTILINE: Int = -537

const val DISPID_NUMBEROFROWS: Int = -538

const val DISPID_NUMBEROFCOLUMNS: Int = -539

const val DISPID_DISPLAYSTYLE: Int = -540

const val DISPID_GROUPNAME: Int = -541

const val DISPID_IMEMODE: Int = -542

const val DISPID_ACCELERATOR: Int = -543

const val DISPID_ENTERKEYBEHAVIOR: Int = -544

const val DISPID_TABKEYBEHAVIOR: Int = -545

const val DISPID_SELTEXT: Int = -546

const val DISPID_SELSTART: Int = -547

const val DISPID_SELLENGTH: Int = -548

const val DISPID_REFRESH: Int = -550

const val DISPID_DOCLICK: Int = -551

const val DISPID_ABOUTBOX: Int = -552

const val DISPID_ADDITEM: Int = -553

const val DISPID_CLEAR: Int = -554

const val DISPID_REMOVEITEM: Int = -555

const val DISPID_CLICK: Int = -600

const val DISPID_DBLCLICK: Int = -601

const val DISPID_KEYDOWN: Int = -602

const val DISPID_KEYPRESS: Int = -603

const val DISPID_KEYUP: Int = -604

const val DISPID_MOUSEDOWN: Int = -605

const val DISPID_MOUSEMOVE: Int = -606

const val DISPID_MOUSEUP: Int = -607

const val DISPID_ERROREVENT: Int = -608

const val DISPID_READYSTATECHANGE: Int = -609

const val DISPID_CLICK_VALUE: Int = -610

const val DISPID_RIGHTTOLEFT: Int = -611

const val DISPID_TOPTOBOTTOM: Int = -612

const val DISPID_THIS: Int = -613

const val DISPID_AMBIENT_BACKCOLOR: Int = -701

const val DISPID_AMBIENT_DISPLAYNAME: Int = -702

const val DISPID_AMBIENT_FONT: Int = -703

const val DISPID_AMBIENT_FORECOLOR: Int = -704

const val DISPID_AMBIENT_LOCALEID: Int = -705

const val DISPID_AMBIENT_MESSAGEREFLECT: Int = -706

const val DISPID_AMBIENT_SCALEUNITS: Int = -707

const val DISPID_AMBIENT_TEXTALIGN: Int = -708

const val DISPID_AMBIENT_USERMODE: Int = -709

const val DISPID_AMBIENT_UIDEAD: Int = -710

const val DISPID_AMBIENT_SHOWGRABHANDLES: Int = -711

const val DISPID_AMBIENT_SHOWHATCHING: Int = -712

const val DISPID_AMBIENT_DISPLAYASDEFAULT: Int = -713

const val DISPID_AMBIENT_SUPPORTSMNEMONICS: Int = -714

const val DISPID_AMBIENT_AUTOCLIP: Int = -715

const val DISPID_AMBIENT_APPEARANCE: Int = -716

const val DISPID_AMBIENT_CODEPAGE: Int = -725

const val DISPID_AMBIENT_PALETTE: Int = -726

const val DISPID_AMBIENT_CHARSET: Int = -727

const val DISPID_AMBIENT_TRANSFERPRIORITY: Int = -728

const val DISPID_AMBIENT_RIGHTTOLEFT: Int = -732

const val DISPID_AMBIENT_TOPTOBOTTOM: Int = -733

const val DISPID_Name: Int = -800

const val DISPID_Delete: Int = -801

const val DISPID_Object: Int = -802

const val DISPID_Parent: Int = -803

const val DISPID_FONT_NAME: UInt = 0x0u

const val DISPID_FONT_SIZE: UInt = 0x2u

const val DISPID_FONT_BOLD: UInt = 0x3u

const val DISPID_FONT_ITALIC: UInt = 0x4u

const val DISPID_FONT_UNDER: UInt = 0x5u

const val DISPID_FONT_STRIKE: UInt = 0x6u

const val DISPID_FONT_WEIGHT: UInt = 0x7u

const val DISPID_FONT_CHARSET: UInt = 0x8u

const val DISPID_FONT_CHANGED: UInt = 0x9u

const val DISPID_PICT_HANDLE: UInt = 0x0u

const val DISPID_PICT_HPAL: UInt = 0x2u

const val DISPID_PICT_TYPE: UInt = 0x3u

const val DISPID_PICT_WIDTH: UInt = 0x4u

const val DISPID_PICT_HEIGHT: UInt = 0x5u

const val DISPID_PICT_RENDER: UInt = 0x6u

const val STDOLE_TLB: String = "stdole2.tlb"

const val STDTYPE_TLB: String = "stdole2.tlb"

const val GC_WCH_SIBLING: Int = 1

const val TIFLAGS_EXTENDDISPATCHONLY: UInt = 0x1u

const val OLECMDERR_E_NOTSUPPORTED: Int = -2147221248

const val MSOCMDERR_E_FIRST: Int = -2147221248

const val MSOCMDERR_E_NOTSUPPORTED: Int = -2147221248

const val MSOCMDERR_E_DISABLED: Int = -2147221247

const val MSOCMDERR_E_NOHELP: Int = -2147221246

const val MSOCMDERR_E_CANCELED: Int = -2147221245

const val MSOCMDERR_E_UNKNOWNGROUP: Int = -2147221244

const val OLECMD_TASKDLGID_ONBEFOREUNLOAD: UInt = 0x1u

const val OLECMDARGINDEX_SHOWPAGEACTIONMENU_HWND: UInt = 0x0u

const val OLECMDARGINDEX_SHOWPAGEACTIONMENU_X: UInt = 0x1u

const val OLECMDARGINDEX_SHOWPAGEACTIONMENU_Y: UInt = 0x2u

const val OLECMDARGINDEX_ACTIVEXINSTALL_PUBLISHER: UInt = 0x0u

const val OLECMDARGINDEX_ACTIVEXINSTALL_DISPLAYNAME: UInt = 0x1u

const val OLECMDARGINDEX_ACTIVEXINSTALL_CLSID: UInt = 0x2u

const val OLECMDARGINDEX_ACTIVEXINSTALL_INSTALLSCOPE: UInt = 0x3u

const val OLECMDARGINDEX_ACTIVEXINSTALL_SOURCEURL: UInt = 0x4u

const val INSTALL_SCOPE_INVALID: UInt = 0x0u

const val INSTALL_SCOPE_MACHINE: UInt = 0x1u

const val INSTALL_SCOPE_USER: UInt = 0x2u

const val MK_ALT: UInt = 0x20u

const val DROPEFFECT_NEWTARGET: UInt = 0x40000000u

const val DROPEFFECT_BACKGROUNDTARGET: UInt = 0x20000000u

const val DD_DEFSCROLLINSET: UInt = 0xbu

const val DD_DEFSCROLLDELAY: UInt = 0x32u

const val DD_DEFSCROLLINTERVAL: UInt = 0x32u

const val DD_DEFDRAGDELAY: UInt = 0xc8u

const val DD_DEFDRAGMINDIST: UInt = 0x2u

const val OT_LINK: Int = 1

const val OT_EMBEDDED: Int = 2

const val OT_STATIC: Int = 3

const val OLEVERB_PRIMARY: UInt = 0x0u

const val OF_SET: UInt = 0x1u

const val OF_GET: UInt = 0x2u

const val OF_HANDLER: UInt = 0x4u

const val WIN32: UInt = 0x64u

const val OLESTREAM_CONVERSION_DEFAULT: Int = 0

const val OLESTREAM_CONVERSION_DISABLEOLELINK: Int = 1

const val IDC_OLEUIHELP: UInt = 0x63u

const val IDC_IO_CREATENEW: UInt = 0x834u

const val IDC_IO_CREATEFROMFILE: UInt = 0x835u

const val IDC_IO_LINKFILE: UInt = 0x836u

const val IDC_IO_OBJECTTYPELIST: UInt = 0x837u

const val IDC_IO_DISPLAYASICON: UInt = 0x838u

const val IDC_IO_CHANGEICON: UInt = 0x839u

const val IDC_IO_FILE: UInt = 0x83au

const val IDC_IO_FILEDISPLAY: UInt = 0x83bu

const val IDC_IO_RESULTIMAGE: UInt = 0x83cu

const val IDC_IO_RESULTTEXT: UInt = 0x83du

const val IDC_IO_ICONDISPLAY: UInt = 0x83eu

const val IDC_IO_OBJECTTYPETEXT: UInt = 0x83fu

const val IDC_IO_FILETEXT: UInt = 0x840u

const val IDC_IO_FILETYPE: UInt = 0x841u

const val IDC_IO_INSERTCONTROL: UInt = 0x842u

const val IDC_IO_ADDCONTROL: UInt = 0x843u

const val IDC_IO_CONTROLTYPELIST: UInt = 0x844u

const val IDC_PS_PASTE: UInt = 0x1f4u

const val IDC_PS_PASTELINK: UInt = 0x1f5u

const val IDC_PS_SOURCETEXT: UInt = 0x1f6u

const val IDC_PS_PASTELIST: UInt = 0x1f7u

const val IDC_PS_PASTELINKLIST: UInt = 0x1f8u

const val IDC_PS_DISPLAYLIST: UInt = 0x1f9u

const val IDC_PS_DISPLAYASICON: UInt = 0x1fau

const val IDC_PS_ICONDISPLAY: UInt = 0x1fbu

const val IDC_PS_CHANGEICON: UInt = 0x1fcu

const val IDC_PS_RESULTIMAGE: UInt = 0x1fdu

const val IDC_PS_RESULTTEXT: UInt = 0x1feu

const val IDC_CI_GROUP: UInt = 0x78u

const val IDC_CI_CURRENT: UInt = 0x79u

const val IDC_CI_CURRENTICON: UInt = 0x7au

const val IDC_CI_DEFAULT: UInt = 0x7bu

const val IDC_CI_DEFAULTICON: UInt = 0x7cu

const val IDC_CI_FROMFILE: UInt = 0x7du

const val IDC_CI_FROMFILEEDIT: UInt = 0x7eu

const val IDC_CI_ICONLIST: UInt = 0x7fu

const val IDC_CI_LABEL: UInt = 0x80u

const val IDC_CI_LABELEDIT: UInt = 0x81u

const val IDC_CI_BROWSE: UInt = 0x82u

const val IDC_CI_ICONDISPLAY: UInt = 0x83u

const val IDC_CV_OBJECTTYPE: UInt = 0x96u

const val IDC_CV_DISPLAYASICON: UInt = 0x98u

const val IDC_CV_CHANGEICON: UInt = 0x99u

const val IDC_CV_ACTIVATELIST: UInt = 0x9au

const val IDC_CV_CONVERTTO: UInt = 0x9bu

const val IDC_CV_ACTIVATEAS: UInt = 0x9cu

const val IDC_CV_RESULTTEXT: UInt = 0x9du

const val IDC_CV_CONVERTLIST: UInt = 0x9eu

const val IDC_CV_ICONDISPLAY: UInt = 0xa5u

const val IDC_EL_CHANGESOURCE: UInt = 0xc9u

const val IDC_EL_AUTOMATIC: UInt = 0xcau

const val IDC_EL_CANCELLINK: UInt = 0xd1u

const val IDC_EL_UPDATENOW: UInt = 0xd2u

const val IDC_EL_OPENSOURCE: UInt = 0xd3u

const val IDC_EL_MANUAL: UInt = 0xd4u

const val IDC_EL_LINKSOURCE: UInt = 0xd8u

const val IDC_EL_LINKTYPE: UInt = 0xd9u

const val IDC_EL_LINKSLISTBOX: UInt = 0xceu

const val IDC_EL_COL1: UInt = 0xdcu

const val IDC_EL_COL2: UInt = 0xddu

const val IDC_EL_COL3: UInt = 0xdeu

const val IDC_BZ_RETRY: UInt = 0x258u

const val IDC_BZ_ICON: UInt = 0x259u

const val IDC_BZ_MESSAGE1: UInt = 0x25au

const val IDC_BZ_SWITCHTO: UInt = 0x25cu

const val IDC_UL_METER: UInt = 0x405u

const val IDC_UL_STOP: UInt = 0x406u

const val IDC_UL_PERCENT: UInt = 0x407u

const val IDC_UL_PROGRESS: UInt = 0x408u

const val IDC_PU_LINKS: UInt = 0x384u

const val IDC_PU_TEXT: UInt = 0x385u

const val IDC_PU_CONVERT: UInt = 0x386u

const val IDC_PU_ICON: UInt = 0x38cu

const val IDC_GP_OBJECTNAME: UInt = 0x3f1u

const val IDC_GP_OBJECTTYPE: UInt = 0x3f2u

const val IDC_GP_OBJECTSIZE: UInt = 0x3f3u

const val IDC_GP_CONVERT: UInt = 0x3f5u

const val IDC_GP_OBJECTICON: UInt = 0x3f6u

const val IDC_GP_OBJECTLOCATION: UInt = 0x3feu

const val IDC_VP_PERCENT: UInt = 0x3e8u

const val IDC_VP_CHANGEICON: UInt = 0x3e9u

const val IDC_VP_EDITABLE: UInt = 0x3eau

const val IDC_VP_ASICON: UInt = 0x3ebu

const val IDC_VP_RELATIVE: UInt = 0x3edu

const val IDC_VP_SPIN: UInt = 0x3eeu

const val IDC_VP_SCALETXT: UInt = 0x40au

const val IDC_VP_ICONDISPLAY: UInt = 0x3fdu

const val IDC_VP_RESULTIMAGE: UInt = 0x409u

const val IDC_LP_OPENSOURCE: UInt = 0x3eeu

const val IDC_LP_UPDATENOW: UInt = 0x3efu

const val IDC_LP_BREAKLINK: UInt = 0x3f0u

const val IDC_LP_LINKSOURCE: UInt = 0x3f4u

const val IDC_LP_CHANGESOURCE: UInt = 0x3f7u

const val IDC_LP_AUTOMATIC: UInt = 0x3f8u

const val IDC_LP_MANUAL: UInt = 0x3f9u

const val IDC_LP_DATE: UInt = 0x3fau

const val IDC_LP_TIME: UInt = 0x3fbu

const val IDD_INSERTOBJECT: UInt = 0x3e8u

const val IDD_CHANGEICON: UInt = 0x3e9u

const val IDD_CONVERT: UInt = 0x3eau

const val IDD_PASTESPECIAL: UInt = 0x3ebu

const val IDD_EDITLINKS: UInt = 0x3ecu

const val IDD_BUSY: UInt = 0x3eeu

const val IDD_UPDATELINKS: UInt = 0x3efu

const val IDD_CHANGESOURCE: UInt = 0x3f1u

const val IDD_INSERTFILEBROWSE: UInt = 0x3f2u

const val IDD_CHANGEICONBROWSE: UInt = 0x3f3u

const val IDD_CONVERTONLY: UInt = 0x3f4u

const val IDD_CHANGESOURCE4: UInt = 0x3f5u

const val IDD_GNRLPROPS: UInt = 0x44cu

const val IDD_VIEWPROPS: UInt = 0x44du

const val IDD_LINKPROPS: UInt = 0x44eu

const val IDD_CONVERT4: UInt = 0x44fu

const val IDD_CONVERTONLY4: UInt = 0x450u

const val IDD_EDITLINKS4: UInt = 0x451u

const val IDD_GNRLPROPS4: UInt = 0x452u

const val IDD_LINKPROPS4: UInt = 0x453u

const val IDD_PASTESPECIAL4: UInt = 0x454u

const val IDD_CANNOTUPDATELINK: UInt = 0x3f0u

const val IDD_LINKSOURCEUNAVAILABLE: UInt = 0x3fcu

const val IDD_SERVERNOTFOUND: UInt = 0x3ffu

const val IDD_OUTOFMEMORY: UInt = 0x400u

const val IDD_SERVERNOTREGW: UInt = 0x3fdu

const val IDD_LINKTYPECHANGEDW: UInt = 0x3feu

const val IDD_SERVERNOTREGA: UInt = 0x401u

const val IDD_LINKTYPECHANGEDA: UInt = 0x402u

const val IDD_SERVERNOTREG: UInt = 0x3fdu

const val IDD_LINKTYPECHANGED: UInt = 0x3feu

const val OLESTDDELIM: String = "\\"

const val SZOLEUI_MSG_HELP: String = "OLEUI_MSG_HELP"

const val SZOLEUI_MSG_ENDDIALOG: String = "OLEUI_MSG_ENDDIALOG"

const val SZOLEUI_MSG_BROWSE: String = "OLEUI_MSG_BROWSE"

const val SZOLEUI_MSG_CHANGEICON: String = "OLEUI_MSG_CHANGEICON"

const val SZOLEUI_MSG_CLOSEBUSYDIALOG: String = "OLEUI_MSG_CLOSEBUSYDIALOG"

const val SZOLEUI_MSG_CONVERT: String = "OLEUI_MSG_CONVERT"

const val SZOLEUI_MSG_CHANGESOURCE: String = "OLEUI_MSG_CHANGESOURCE"

const val SZOLEUI_MSG_ADDCONTROL: String = "OLEUI_MSG_ADDCONTROL"

const val SZOLEUI_MSG_BROWSE_OFN: String = "OLEUI_MSG_BROWSE_OFN"

const val ID_BROWSE_CHANGEICON: UInt = 0x1u

const val ID_BROWSE_INSERTFILE: UInt = 0x2u

const val ID_BROWSE_ADDCONTROL: UInt = 0x3u

const val ID_BROWSE_CHANGESOURCE: UInt = 0x4u

const val OLEUI_FALSE: UInt = 0x0u

const val OLEUI_SUCCESS: UInt = 0x1u

const val OLEUI_OK: UInt = 0x1u

const val OLEUI_CANCEL: UInt = 0x2u

const val OLEUI_ERR_STANDARDMIN: UInt = 0x64u

const val OLEUI_ERR_OLEMEMALLOC: UInt = 0x64u

const val OLEUI_ERR_STRUCTURENULL: UInt = 0x65u

const val OLEUI_ERR_STRUCTUREINVALID: UInt = 0x66u

const val OLEUI_ERR_CBSTRUCTINCORRECT: UInt = 0x67u

const val OLEUI_ERR_HWNDOWNERINVALID: UInt = 0x68u

const val OLEUI_ERR_LPSZCAPTIONINVALID: UInt = 0x69u

const val OLEUI_ERR_LPFNHOOKINVALID: UInt = 0x6au

const val OLEUI_ERR_HINSTANCEINVALID: UInt = 0x6bu

const val OLEUI_ERR_LPSZTEMPLATEINVALID: UInt = 0x6cu

const val OLEUI_ERR_HRESOURCEINVALID: UInt = 0x6du

const val OLEUI_ERR_FINDTEMPLATEFAILURE: UInt = 0x6eu

const val OLEUI_ERR_LOADTEMPLATEFAILURE: UInt = 0x6fu

const val OLEUI_ERR_DIALOGFAILURE: UInt = 0x70u

const val OLEUI_ERR_LOCALMEMALLOC: UInt = 0x71u

const val OLEUI_ERR_GLOBALMEMALLOC: UInt = 0x72u

const val OLEUI_ERR_LOADSTRING: UInt = 0x73u

const val OLEUI_ERR_STANDARDMAX: UInt = 0x74u

const val OLEUI_IOERR_LPSZFILEINVALID: UInt = 0x74u

const val OLEUI_IOERR_LPSZLABELINVALID: UInt = 0x75u

const val OLEUI_IOERR_HICONINVALID: UInt = 0x76u

const val OLEUI_IOERR_LPFORMATETCINVALID: UInt = 0x77u

const val OLEUI_IOERR_PPVOBJINVALID: UInt = 0x78u

const val OLEUI_IOERR_LPIOLECLIENTSITEINVALID: UInt = 0x79u

const val OLEUI_IOERR_LPISTORAGEINVALID: UInt = 0x7au

const val OLEUI_IOERR_SCODEHASERROR: UInt = 0x7bu

const val OLEUI_IOERR_LPCLSIDEXCLUDEINVALID: UInt = 0x7cu

const val OLEUI_IOERR_CCHFILEINVALID: UInt = 0x7du

const val PS_MAXLINKTYPES: UInt = 0x8u

const val OLEUI_IOERR_SRCDATAOBJECTINVALID: UInt = 0x74u

const val OLEUI_IOERR_ARRPASTEENTRIESINVALID: UInt = 0x75u

const val OLEUI_IOERR_ARRLINKTYPESINVALID: UInt = 0x76u

const val OLEUI_PSERR_CLIPBOARDCHANGED: UInt = 0x77u

const val OLEUI_PSERR_GETCLIPBOARDFAILED: UInt = 0x78u

const val OLEUI_ELERR_LINKCNTRNULL: UInt = 0x74u

const val OLEUI_ELERR_LINKCNTRINVALID: UInt = 0x75u

const val OLEUI_CIERR_MUSTHAVECLSID: UInt = 0x74u

const val OLEUI_CIERR_MUSTHAVECURRENTMETAFILE: UInt = 0x75u

const val OLEUI_CIERR_SZICONEXEINVALID: UInt = 0x76u

const val PROP_HWND_CHGICONDLG: String = "HWND_CIDLG"

const val OLEUI_CTERR_CLASSIDINVALID: UInt = 0x75u

const val OLEUI_CTERR_DVASPECTINVALID: UInt = 0x76u

const val OLEUI_CTERR_CBFORMATINVALID: UInt = 0x77u

const val OLEUI_CTERR_HMETAPICTINVALID: UInt = 0x78u

const val OLEUI_CTERR_STRINGINVALID: UInt = 0x79u

const val OLEUI_BZERR_HTASKINVALID: UInt = 0x74u

const val OLEUI_BZ_SWITCHTOSELECTED: UInt = 0x75u

const val OLEUI_BZ_RETRYSELECTED: UInt = 0x76u

const val OLEUI_BZ_CALLUNBLOCKED: UInt = 0x77u

const val OLEUI_CSERR_LINKCNTRNULL: UInt = 0x74u

const val OLEUI_CSERR_LINKCNTRINVALID: UInt = 0x75u

const val OLEUI_CSERR_FROMNOTNULL: UInt = 0x76u

const val OLEUI_CSERR_TONOTNULL: UInt = 0x77u

const val OLEUI_CSERR_SOURCENULL: UInt = 0x78u

const val OLEUI_CSERR_SOURCEINVALID: UInt = 0x79u

const val OLEUI_CSERR_SOURCEPARSERROR: UInt = 0x7au

const val OLEUI_CSERR_SOURCEPARSEERROR: UInt = 0x7au

const val OLEUI_OPERR_SUBPROPNULL: UInt = 0x74u

const val OLEUI_OPERR_SUBPROPINVALID: UInt = 0x75u

const val OLEUI_OPERR_PROPSHEETNULL: UInt = 0x76u

const val OLEUI_OPERR_PROPSHEETINVALID: UInt = 0x77u

const val OLEUI_OPERR_SUPPROP: UInt = 0x78u

const val OLEUI_OPERR_PROPSINVALID: UInt = 0x79u

const val OLEUI_OPERR_PAGESINCORRECT: UInt = 0x7au

const val OLEUI_OPERR_INVALIDPAGES: UInt = 0x7bu

const val OLEUI_OPERR_NOTSUPPORTED: UInt = 0x7cu

const val OLEUI_OPERR_DLGPROCNOTNULL: UInt = 0x7du

const val OLEUI_OPERR_LPARAMNOTZERO: UInt = 0x7eu

const val OLEUI_GPERR_STRINGINVALID: UInt = 0x7fu

const val OLEUI_GPERR_CLASSIDINVALID: UInt = 0x80u

const val OLEUI_GPERR_LPCLSIDEXCLUDEINVALID: UInt = 0x81u

const val OLEUI_GPERR_CBFORMATINVALID: UInt = 0x82u

const val OLEUI_VPERR_METAPICTINVALID: UInt = 0x83u

const val OLEUI_VPERR_DVASPECTINVALID: UInt = 0x84u

const val OLEUI_LPERR_LINKCNTRNULL: UInt = 0x85u

const val OLEUI_LPERR_LINKCNTRINVALID: UInt = 0x86u

const val OLEUI_OPERR_PROPERTYSHEET: UInt = 0x87u

const val OLEUI_OPERR_OBJINFOINVALID: UInt = 0x88u

const val OLEUI_OPERR_LINKINFOINVALID: UInt = 0x89u

const val OLEUI_QUERY_GETCLASSID: UInt = 0xff00u

const val OLEUI_QUERY_LINKBROKEN: UInt = 0xff01u

const val DISPID_UNKNOWN: Int = -1

const val DISPID_VALUE: UInt = 0x0u

const val DISPID_PROPERTYPUT: Int = -3

const val DISPID_NEWENUM: Int = -4

const val DISPID_EVALUATE: Int = -5

const val DISPID_CONSTRUCTOR: Int = -6

const val DISPID_DESTRUCTOR: Int = -7

const val DISPID_COLLECT: Int = -8

const val STDOLE_MAJORVERNUM: UInt = 0x1u

const val STDOLE_MINORVERNUM: UInt = 0x0u

const val STDOLE_LCID: UInt = 0x0u

const val STDOLE2_MAJORVERNUM: UInt = 0x2u

const val STDOLE2_MINORVERNUM: UInt = 0x0u

const val STDOLE2_LCID: UInt = 0x0u

const val VAR_TIMEVALUEONLY: UInt = 0x1u

const val VAR_DATEVALUEONLY: UInt = 0x2u

const val VAR_VALIDDATE: UInt = 0x4u

const val VAR_CALENDAR_HIJRI: UInt = 0x8u

const val VAR_LOCALBOOL: UInt = 0x10u

const val VAR_FORMAT_NOSUBSTITUTE: UInt = 0x20u

const val VAR_FOURDIGITYEARS: UInt = 0x40u

const val LOCALE_USE_NLS: UInt = 0x10000000u

const val VAR_CALENDAR_THAI: UInt = 0x80u

const val VAR_CALENDAR_GREGORIAN: UInt = 0x100u

const val VTDATEGRE_MAX: UInt = 0x2d2481u

const val VTDATEGRE_MIN: Int = -657434

const val MEMBERID_NIL: Int = -1

const val ID_DEFAULTINST: Int = -2

const val LOAD_TLB_AS_32BIT: UInt = 0x20u

const val LOAD_TLB_AS_64BIT: UInt = 0x40u

const val fdexNameCaseSensitive: Int = 1

const val fdexNameEnsure: Int = 2

const val fdexNameImplicit: Int = 4

const val fdexNameCaseInsensitive: Int = 8

const val fdexNameInternal: Int = 16

const val fdexNameNoDynamicProperties: Int = 32

const val fdexEnumDefault: Int = 1

const val fdexEnumAll: Int = 2

const val DISPATCH_CONSTRUCT: UInt = 0x4000u

const val DISPID_STARTENUM: Int = -1

val SID_VariantConversion: CValue<GUID> get() = guidOf(0x1f101481u, 0xbccdu, 0x11d0u, 0x933600a0c90dcaa9uL)

val SID_GetCaller: CValue<GUID> get() = guidOf(0x4717cc40u, 0xbcb9u, 0x11d0u, 0x933600a0c90dcaa9uL)

val SID_ProvideRuntimeContext: CValue<GUID> get() = guidOf(0x74a5040cu, 0xdd0cu, 0x48f0u, 0xac85194c3259180auL)

fun SafeArrayAllocDescriptor(cDims: UInt, ppsaOut: CPointer<*>?): Int = proc(procs, 0, "OLEAUT32.dll", "SafeArrayAllocDescriptor").toCPointer<CFunction<(Int, Long) -> Int>>()!!(cDims.toInt(), address(ppsaOut))

fun SafeArrayAllocDescriptor(cDims: UInt, ppsaOut: CValuesRef<*>?): Int = memScoped { SafeArrayAllocDescriptor(cDims, ppsaOut?.getPointer(this)) }

fun SafeArrayAllocDescriptorEx(vt: UShort, cDims: UInt, ppsaOut: CPointer<*>?): Int = proc(procs, 1, "OLEAUT32.dll", "SafeArrayAllocDescriptorEx").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(vt.toInt(), cDims.toInt(), address(ppsaOut))

fun SafeArrayAllocDescriptorEx(vt: UShort, cDims: UInt, ppsaOut: CValuesRef<*>?): Int = memScoped { SafeArrayAllocDescriptorEx(vt, cDims, ppsaOut?.getPointer(this)) }

fun SafeArrayAllocData(psa: CPointer<*>?): Int = proc(procs, 2, "OLEAUT32.dll", "SafeArrayAllocData").toCPointer<CFunction<(Long) -> Int>>()!!(address(psa))

fun SafeArrayAllocData(psa: CValuesRef<*>?): Int = memScoped { SafeArrayAllocData(psa?.getPointer(this)) }

fun SafeArrayCreate(vt: UShort, cDims: UInt, rgsabound: CPointer<*>?): COpaquePointer? = proc(procs, 3, "OLEAUT32.dll", "SafeArrayCreate").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(vt.toInt(), cDims.toInt(), address(rgsabound)).toCPointer<COpaque>()

fun SafeArrayCreate(vt: UShort, cDims: UInt, rgsabound: CValuesRef<*>?): COpaquePointer? = memScoped { SafeArrayCreate(vt, cDims, rgsabound?.getPointer(this)) }

fun SafeArrayCreateEx(vt: UShort, cDims: UInt, rgsabound: CPointer<*>?, pvExtra: CPointer<*>?): COpaquePointer? = proc(procs, 4, "OLEAUT32.dll", "SafeArrayCreateEx").toCPointer<CFunction<(Int, Int, Long, Long) -> Long>>()!!(vt.toInt(), cDims.toInt(), address(rgsabound), address(pvExtra)).toCPointer<COpaque>()

fun SafeArrayCreateEx(vt: UShort, cDims: UInt, rgsabound: CValuesRef<*>?, pvExtra: CValuesRef<*>?): COpaquePointer? = memScoped { SafeArrayCreateEx(vt, cDims, rgsabound?.getPointer(this), pvExtra?.getPointer(this)) }

fun SafeArrayCopyData(psaSource: CPointer<*>?, psaTarget: CPointer<*>?): Int = proc(procs, 5, "OLEAUT32.dll", "SafeArrayCopyData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(psaSource), address(psaTarget))

fun SafeArrayCopyData(psaSource: CValuesRef<*>?, psaTarget: CValuesRef<*>?): Int = memScoped { SafeArrayCopyData(psaSource?.getPointer(this), psaTarget?.getPointer(this)) }

fun SafeArrayReleaseDescriptor(psa: CPointer<*>?): Unit = proc(procs, 6, "OLEAUT32.dll", "SafeArrayReleaseDescriptor").toCPointer<CFunction<(Long) -> Unit>>()!!(address(psa))

fun SafeArrayReleaseDescriptor(psa: CValuesRef<*>?): Unit = memScoped { SafeArrayReleaseDescriptor(psa?.getPointer(this)) }

fun SafeArrayDestroyDescriptor(psa: CPointer<*>?): Int = proc(procs, 7, "OLEAUT32.dll", "SafeArrayDestroyDescriptor").toCPointer<CFunction<(Long) -> Int>>()!!(address(psa))

fun SafeArrayDestroyDescriptor(psa: CValuesRef<*>?): Int = memScoped { SafeArrayDestroyDescriptor(psa?.getPointer(this)) }

fun SafeArrayReleaseData(pData: CPointer<*>?): Unit = proc(procs, 8, "OLEAUT32.dll", "SafeArrayReleaseData").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pData))

fun SafeArrayReleaseData(pData: CValuesRef<*>?): Unit = memScoped { SafeArrayReleaseData(pData?.getPointer(this)) }

fun SafeArrayDestroyData(psa: CPointer<*>?): Int = proc(procs, 9, "OLEAUT32.dll", "SafeArrayDestroyData").toCPointer<CFunction<(Long) -> Int>>()!!(address(psa))

fun SafeArrayDestroyData(psa: CValuesRef<*>?): Int = memScoped { SafeArrayDestroyData(psa?.getPointer(this)) }

fun SafeArrayAddRef(psa: CPointer<*>?, ppDataToRelease: CPointer<*>?): Int = proc(procs, 10, "OLEAUT32.dll", "SafeArrayAddRef").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(psa), address(ppDataToRelease))

fun SafeArrayAddRef(psa: CValuesRef<*>?, ppDataToRelease: CValuesRef<*>?): Int = memScoped { SafeArrayAddRef(psa?.getPointer(this), ppDataToRelease?.getPointer(this)) }

fun SafeArrayDestroy(psa: CPointer<*>?): Int = proc(procs, 11, "OLEAUT32.dll", "SafeArrayDestroy").toCPointer<CFunction<(Long) -> Int>>()!!(address(psa))

fun SafeArrayDestroy(psa: CValuesRef<*>?): Int = memScoped { SafeArrayDestroy(psa?.getPointer(this)) }

fun SafeArrayRedim(psa: CPointer<*>?, psaboundNew: CPointer<*>?): Int = proc(procs, 12, "OLEAUT32.dll", "SafeArrayRedim").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(psa), address(psaboundNew))

fun SafeArrayRedim(psa: CValuesRef<*>?, psaboundNew: CValuesRef<*>?): Int = memScoped { SafeArrayRedim(psa?.getPointer(this), psaboundNew?.getPointer(this)) }

fun SafeArrayGetDim(psa: CPointer<*>?): UInt = proc(procs, 13, "OLEAUT32.dll", "SafeArrayGetDim").toCPointer<CFunction<(Long) -> Int>>()!!(address(psa)).toUInt()

fun SafeArrayGetDim(psa: CValuesRef<*>?): UInt = memScoped { SafeArrayGetDim(psa?.getPointer(this)) }

fun SafeArrayGetElemsize(psa: CPointer<*>?): UInt = proc(procs, 14, "OLEAUT32.dll", "SafeArrayGetElemsize").toCPointer<CFunction<(Long) -> Int>>()!!(address(psa)).toUInt()

fun SafeArrayGetElemsize(psa: CValuesRef<*>?): UInt = memScoped { SafeArrayGetElemsize(psa?.getPointer(this)) }

fun SafeArrayGetUBound(psa: CPointer<*>?, nDim: UInt, plUbound: CPointer<*>?): Int = proc(procs, 15, "OLEAUT32.dll", "SafeArrayGetUBound").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(psa), nDim.toInt(), address(plUbound))

fun SafeArrayGetUBound(psa: CValuesRef<*>?, nDim: UInt, plUbound: CValuesRef<*>?): Int = memScoped { SafeArrayGetUBound(psa?.getPointer(this), nDim, plUbound?.getPointer(this)) }

fun SafeArrayGetLBound(psa: CPointer<*>?, nDim: UInt, plLbound: CPointer<*>?): Int = proc(procs, 16, "OLEAUT32.dll", "SafeArrayGetLBound").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(psa), nDim.toInt(), address(plLbound))

fun SafeArrayGetLBound(psa: CValuesRef<*>?, nDim: UInt, plLbound: CValuesRef<*>?): Int = memScoped { SafeArrayGetLBound(psa?.getPointer(this), nDim, plLbound?.getPointer(this)) }

fun SafeArrayLock(psa: CPointer<*>?): Int = proc(procs, 17, "OLEAUT32.dll", "SafeArrayLock").toCPointer<CFunction<(Long) -> Int>>()!!(address(psa))

fun SafeArrayLock(psa: CValuesRef<*>?): Int = memScoped { SafeArrayLock(psa?.getPointer(this)) }

fun SafeArrayUnlock(psa: CPointer<*>?): Int = proc(procs, 18, "OLEAUT32.dll", "SafeArrayUnlock").toCPointer<CFunction<(Long) -> Int>>()!!(address(psa))

fun SafeArrayUnlock(psa: CValuesRef<*>?): Int = memScoped { SafeArrayUnlock(psa?.getPointer(this)) }

fun SafeArrayAccessData(psa: CPointer<*>?, ppvData: CPointer<*>?): Int = proc(procs, 19, "OLEAUT32.dll", "SafeArrayAccessData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(psa), address(ppvData))

fun SafeArrayAccessData(psa: CValuesRef<*>?, ppvData: CValuesRef<*>?): Int = memScoped { SafeArrayAccessData(psa?.getPointer(this), ppvData?.getPointer(this)) }

fun SafeArrayUnaccessData(psa: CPointer<*>?): Int = proc(procs, 20, "OLEAUT32.dll", "SafeArrayUnaccessData").toCPointer<CFunction<(Long) -> Int>>()!!(address(psa))

fun SafeArrayUnaccessData(psa: CValuesRef<*>?): Int = memScoped { SafeArrayUnaccessData(psa?.getPointer(this)) }

fun SafeArrayGetElement(psa: CPointer<*>?, rgIndices: CPointer<*>?, pv: CPointer<*>?): Int = proc(procs, 21, "OLEAUT32.dll", "SafeArrayGetElement").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(psa), address(rgIndices), address(pv))

fun SafeArrayGetElement(psa: CValuesRef<*>?, rgIndices: CValuesRef<*>?, pv: CValuesRef<*>?): Int = memScoped { SafeArrayGetElement(psa?.getPointer(this), rgIndices?.getPointer(this), pv?.getPointer(this)) }

fun SafeArrayPutElement(psa: CPointer<*>?, rgIndices: CPointer<*>?, pv: CPointer<*>?): Int = proc(procs, 22, "OLEAUT32.dll", "SafeArrayPutElement").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(psa), address(rgIndices), address(pv))

fun SafeArrayPutElement(psa: CValuesRef<*>?, rgIndices: CValuesRef<*>?, pv: CValuesRef<*>?): Int = memScoped { SafeArrayPutElement(psa?.getPointer(this), rgIndices?.getPointer(this), pv?.getPointer(this)) }

fun SafeArrayCopy(psa: CPointer<*>?, ppsaOut: CPointer<*>?): Int = proc(procs, 23, "OLEAUT32.dll", "SafeArrayCopy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(psa), address(ppsaOut))

fun SafeArrayCopy(psa: CValuesRef<*>?, ppsaOut: CValuesRef<*>?): Int = memScoped { SafeArrayCopy(psa?.getPointer(this), ppsaOut?.getPointer(this)) }

fun SafeArrayPtrOfIndex(psa: CPointer<*>?, rgIndices: CPointer<*>?, ppvData: CPointer<*>?): Int = proc(procs, 24, "OLEAUT32.dll", "SafeArrayPtrOfIndex").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(psa), address(rgIndices), address(ppvData))

fun SafeArrayPtrOfIndex(psa: CValuesRef<*>?, rgIndices: CValuesRef<*>?, ppvData: CValuesRef<*>?): Int = memScoped { SafeArrayPtrOfIndex(psa?.getPointer(this), rgIndices?.getPointer(this), ppvData?.getPointer(this)) }

fun SafeArraySetRecordInfo(psa: CPointer<*>?, prinfo: CPointer<*>?): Int = proc(procs, 25, "OLEAUT32.dll", "SafeArraySetRecordInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(psa), address(prinfo))

fun SafeArraySetRecordInfo(psa: CValuesRef<*>?, prinfo: CValuesRef<*>?): Int = memScoped { SafeArraySetRecordInfo(psa?.getPointer(this), prinfo?.getPointer(this)) }

fun SafeArrayGetRecordInfo(psa: CPointer<*>?, prinfo: CPointer<*>?): Int = proc(procs, 26, "OLEAUT32.dll", "SafeArrayGetRecordInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(psa), address(prinfo))

fun SafeArrayGetRecordInfo(psa: CValuesRef<*>?, prinfo: CValuesRef<*>?): Int = memScoped { SafeArrayGetRecordInfo(psa?.getPointer(this), prinfo?.getPointer(this)) }

fun SafeArraySetIID(psa: CPointer<*>?, guid: CPointer<*>?): Int = proc(procs, 27, "OLEAUT32.dll", "SafeArraySetIID").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(psa), address(guid))

fun SafeArraySetIID(psa: CValuesRef<*>?, guid: CValuesRef<*>?): Int = memScoped { SafeArraySetIID(psa?.getPointer(this), guid?.getPointer(this)) }

fun SafeArrayGetIID(psa: CPointer<*>?, pguid: CPointer<*>?): Int = proc(procs, 28, "OLEAUT32.dll", "SafeArrayGetIID").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(psa), address(pguid))

fun SafeArrayGetIID(psa: CValuesRef<*>?, pguid: CValuesRef<*>?): Int = memScoped { SafeArrayGetIID(psa?.getPointer(this), pguid?.getPointer(this)) }

fun SafeArrayGetVartype(psa: CPointer<*>?, pvt: CPointer<*>?): Int = proc(procs, 29, "OLEAUT32.dll", "SafeArrayGetVartype").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(psa), address(pvt))

fun SafeArrayGetVartype(psa: CValuesRef<*>?, pvt: CValuesRef<*>?): Int = memScoped { SafeArrayGetVartype(psa?.getPointer(this), pvt?.getPointer(this)) }

fun SafeArrayCreateVector(vt: UShort, lLbound: Int, cElements: UInt): COpaquePointer? = proc(procs, 30, "OLEAUT32.dll", "SafeArrayCreateVector").toCPointer<CFunction<(Int, Int, Int) -> Long>>()!!(vt.toInt(), lLbound, cElements.toInt()).toCPointer<COpaque>()

fun SafeArrayCreateVectorEx(vt: UShort, lLbound: Int, cElements: UInt, pvExtra: CPointer<*>?): COpaquePointer? = proc(procs, 31, "OLEAUT32.dll", "SafeArrayCreateVectorEx").toCPointer<CFunction<(Int, Int, Int, Long) -> Long>>()!!(vt.toInt(), lLbound, cElements.toInt(), address(pvExtra)).toCPointer<COpaque>()

fun SafeArrayCreateVectorEx(vt: UShort, lLbound: Int, cElements: UInt, pvExtra: CValuesRef<*>?): COpaquePointer? = memScoped { SafeArrayCreateVectorEx(vt, lLbound, cElements, pvExtra?.getPointer(this)) }

fun VectorFromBstr(bstr: CPointer<*>?, ppsa: CPointer<*>?): Int = proc(procs, 32, "OLEAUT32.dll", "VectorFromBstr").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(bstr), address(ppsa))

fun VectorFromBstr(bstr: CValuesRef<*>?, ppsa: CValuesRef<*>?): Int = memScoped { VectorFromBstr(bstr?.getPointer(this), ppsa?.getPointer(this)) }

fun BstrFromVector(psa: CPointer<*>?, pbstr: CPointer<*>?): Int = proc(procs, 33, "OLEAUT32.dll", "BstrFromVector").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(psa), address(pbstr))

fun BstrFromVector(psa: CValuesRef<*>?, pbstr: CValuesRef<*>?): Int = memScoped { BstrFromVector(psa?.getPointer(this), pbstr?.getPointer(this)) }

fun VarUI1FromI2(sIn: Short, pbOut: CPointer<*>?): Int = proc(procs, 34, "OLEAUT32.dll", "VarUI1FromI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(sIn.toInt(), address(pbOut))

fun VarUI1FromI2(sIn: Short, pbOut: CValuesRef<*>?): Int = memScoped { VarUI1FromI2(sIn, pbOut?.getPointer(this)) }

fun VarUI1FromI4(lIn: Int, pbOut: CPointer<*>?): Int = proc(procs, 35, "OLEAUT32.dll", "VarUI1FromI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(lIn, address(pbOut))

fun VarUI1FromI4(lIn: Int, pbOut: CValuesRef<*>?): Int = memScoped { VarUI1FromI4(lIn, pbOut?.getPointer(this)) }

fun VarUI1FromI8(i64In: Long, pbOut: CPointer<*>?): Int = proc(procs, 36, "OLEAUT32.dll", "VarUI1FromI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(i64In, address(pbOut))

fun VarUI1FromI8(i64In: Long, pbOut: CValuesRef<*>?): Int = memScoped { VarUI1FromI8(i64In, pbOut?.getPointer(this)) }

fun VarUI1FromR4(fltIn: Float, pbOut: CPointer<*>?): Int = proc(procs, 37, "OLEAUT32.dll", "VarUI1FromR4").toCPointer<CFunction<(Float, Long) -> Int>>()!!(fltIn, address(pbOut))

fun VarUI1FromR4(fltIn: Float, pbOut: CValuesRef<*>?): Int = memScoped { VarUI1FromR4(fltIn, pbOut?.getPointer(this)) }

fun VarUI1FromR8(dblIn: Double, pbOut: CPointer<*>?): Int = proc(procs, 38, "OLEAUT32.dll", "VarUI1FromR8").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dblIn, address(pbOut))

fun VarUI1FromR8(dblIn: Double, pbOut: CValuesRef<*>?): Int = memScoped { VarUI1FromR8(dblIn, pbOut?.getPointer(this)) }

fun VarUI1FromCy(cyIn: CValue<windows.win32.system.com.CY>, pbOut: CPointer<*>?): Int = memScoped { proc(procs, 39, "OLEAUT32.dll", "VarUI1FromCy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(pbOut)) }

fun VarUI1FromCy(cyIn: CValue<windows.win32.system.com.CY>, pbOut: CValuesRef<*>?): Int = memScoped { VarUI1FromCy(cyIn, pbOut?.getPointer(this)) }

fun VarUI1FromDate(dateIn: Double, pbOut: CPointer<*>?): Int = proc(procs, 40, "OLEAUT32.dll", "VarUI1FromDate").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dateIn, address(pbOut))

fun VarUI1FromDate(dateIn: Double, pbOut: CValuesRef<*>?): Int = memScoped { VarUI1FromDate(dateIn, pbOut?.getPointer(this)) }

fun VarUI1FromStr(strIn: CPointer<*>?, lcid: UInt, dwFlags: UInt, pbOut: CPointer<*>?): Int = proc(procs, 41, "OLEAUT32.dll", "VarUI1FromStr").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(strIn), lcid.toInt(), dwFlags.toInt(), address(pbOut))

fun VarUI1FromStr(strIn: CValuesRef<*>?, lcid: UInt, dwFlags: UInt, pbOut: CValuesRef<*>?): Int = memScoped { VarUI1FromStr(strIn?.getPointer(this), lcid, dwFlags, pbOut?.getPointer(this)) }

fun VarUI1FromDisp(pdispIn: CPointer<*>?, lcid: UInt, pbOut: CPointer<*>?): Int = proc(procs, 42, "OLEAUT32.dll", "VarUI1FromDisp").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pdispIn), lcid.toInt(), address(pbOut))

fun VarUI1FromDisp(pdispIn: CValuesRef<*>?, lcid: UInt, pbOut: CValuesRef<*>?): Int = memScoped { VarUI1FromDisp(pdispIn?.getPointer(this), lcid, pbOut?.getPointer(this)) }

fun VarUI1FromBool(boolIn: Short, pbOut: CPointer<*>?): Int = proc(procs, 43, "OLEAUT32.dll", "VarUI1FromBool").toCPointer<CFunction<(Int, Long) -> Int>>()!!(boolIn.toInt(), address(pbOut))

fun VarUI1FromBool(boolIn: Short, pbOut: CValuesRef<*>?): Int = memScoped { VarUI1FromBool(boolIn, pbOut?.getPointer(this)) }

fun VarUI1FromI1(cIn: Byte, pbOut: CPointer<*>?): Int = proc(procs, 44, "OLEAUT32.dll", "VarUI1FromI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(cIn.toInt(), address(pbOut))

fun VarUI1FromI1(cIn: Byte, pbOut: CValuesRef<*>?): Int = memScoped { VarUI1FromI1(cIn, pbOut?.getPointer(this)) }

fun VarUI1FromUI2(uiIn: UShort, pbOut: CPointer<*>?): Int = proc(procs, 45, "OLEAUT32.dll", "VarUI1FromUI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiIn.toInt(), address(pbOut))

fun VarUI1FromUI2(uiIn: UShort, pbOut: CValuesRef<*>?): Int = memScoped { VarUI1FromUI2(uiIn, pbOut?.getPointer(this)) }

fun VarUI1FromUI4(ulIn: UInt, pbOut: CPointer<*>?): Int = proc(procs, 46, "OLEAUT32.dll", "VarUI1FromUI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ulIn.toInt(), address(pbOut))

fun VarUI1FromUI4(ulIn: UInt, pbOut: CValuesRef<*>?): Int = memScoped { VarUI1FromUI4(ulIn, pbOut?.getPointer(this)) }

fun VarUI1FromUI8(ui64In: ULong, pbOut: CPointer<*>?): Int = proc(procs, 47, "OLEAUT32.dll", "VarUI1FromUI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(ui64In.toLong(), address(pbOut))

fun VarUI1FromUI8(ui64In: ULong, pbOut: CValuesRef<*>?): Int = memScoped { VarUI1FromUI8(ui64In, pbOut?.getPointer(this)) }

fun VarUI1FromDec(pdecIn: CPointer<*>?, pbOut: CPointer<*>?): Int = proc(procs, 48, "OLEAUT32.dll", "VarUI1FromDec").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdecIn), address(pbOut))

fun VarUI1FromDec(pdecIn: CValuesRef<*>?, pbOut: CValuesRef<*>?): Int = memScoped { VarUI1FromDec(pdecIn?.getPointer(this), pbOut?.getPointer(this)) }

fun VarI2FromUI1(bIn: UByte, psOut: CPointer<*>?): Int = proc(procs, 49, "OLEAUT32.dll", "VarI2FromUI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(bIn.toInt(), address(psOut))

fun VarI2FromUI1(bIn: UByte, psOut: CValuesRef<*>?): Int = memScoped { VarI2FromUI1(bIn, psOut?.getPointer(this)) }

fun VarI2FromI4(lIn: Int, psOut: CPointer<*>?): Int = proc(procs, 50, "OLEAUT32.dll", "VarI2FromI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(lIn, address(psOut))

fun VarI2FromI4(lIn: Int, psOut: CValuesRef<*>?): Int = memScoped { VarI2FromI4(lIn, psOut?.getPointer(this)) }

fun VarI2FromI8(i64In: Long, psOut: CPointer<*>?): Int = proc(procs, 51, "OLEAUT32.dll", "VarI2FromI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(i64In, address(psOut))

fun VarI2FromI8(i64In: Long, psOut: CValuesRef<*>?): Int = memScoped { VarI2FromI8(i64In, psOut?.getPointer(this)) }

fun VarI2FromR4(fltIn: Float, psOut: CPointer<*>?): Int = proc(procs, 52, "OLEAUT32.dll", "VarI2FromR4").toCPointer<CFunction<(Float, Long) -> Int>>()!!(fltIn, address(psOut))

fun VarI2FromR4(fltIn: Float, psOut: CValuesRef<*>?): Int = memScoped { VarI2FromR4(fltIn, psOut?.getPointer(this)) }

fun VarI2FromR8(dblIn: Double, psOut: CPointer<*>?): Int = proc(procs, 53, "OLEAUT32.dll", "VarI2FromR8").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dblIn, address(psOut))

fun VarI2FromR8(dblIn: Double, psOut: CValuesRef<*>?): Int = memScoped { VarI2FromR8(dblIn, psOut?.getPointer(this)) }

fun VarI2FromCy(cyIn: CValue<windows.win32.system.com.CY>, psOut: CPointer<*>?): Int = memScoped { proc(procs, 54, "OLEAUT32.dll", "VarI2FromCy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(psOut)) }

fun VarI2FromCy(cyIn: CValue<windows.win32.system.com.CY>, psOut: CValuesRef<*>?): Int = memScoped { VarI2FromCy(cyIn, psOut?.getPointer(this)) }

fun VarI2FromDate(dateIn: Double, psOut: CPointer<*>?): Int = proc(procs, 55, "OLEAUT32.dll", "VarI2FromDate").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dateIn, address(psOut))

fun VarI2FromDate(dateIn: Double, psOut: CValuesRef<*>?): Int = memScoped { VarI2FromDate(dateIn, psOut?.getPointer(this)) }

fun VarI2FromStr(strIn: CPointer<*>?, lcid: UInt, dwFlags: UInt, psOut: CPointer<*>?): Int = proc(procs, 56, "OLEAUT32.dll", "VarI2FromStr").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(strIn), lcid.toInt(), dwFlags.toInt(), address(psOut))

fun VarI2FromStr(strIn: CValuesRef<*>?, lcid: UInt, dwFlags: UInt, psOut: CValuesRef<*>?): Int = memScoped { VarI2FromStr(strIn?.getPointer(this), lcid, dwFlags, psOut?.getPointer(this)) }

fun VarI2FromDisp(pdispIn: CPointer<*>?, lcid: UInt, psOut: CPointer<*>?): Int = proc(procs, 57, "OLEAUT32.dll", "VarI2FromDisp").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pdispIn), lcid.toInt(), address(psOut))

fun VarI2FromDisp(pdispIn: CValuesRef<*>?, lcid: UInt, psOut: CValuesRef<*>?): Int = memScoped { VarI2FromDisp(pdispIn?.getPointer(this), lcid, psOut?.getPointer(this)) }

fun VarI2FromBool(boolIn: Short, psOut: CPointer<*>?): Int = proc(procs, 58, "OLEAUT32.dll", "VarI2FromBool").toCPointer<CFunction<(Int, Long) -> Int>>()!!(boolIn.toInt(), address(psOut))

fun VarI2FromBool(boolIn: Short, psOut: CValuesRef<*>?): Int = memScoped { VarI2FromBool(boolIn, psOut?.getPointer(this)) }

fun VarI2FromI1(cIn: Byte, psOut: CPointer<*>?): Int = proc(procs, 59, "OLEAUT32.dll", "VarI2FromI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(cIn.toInt(), address(psOut))

fun VarI2FromI1(cIn: Byte, psOut: CValuesRef<*>?): Int = memScoped { VarI2FromI1(cIn, psOut?.getPointer(this)) }

fun VarI2FromUI2(uiIn: UShort, psOut: CPointer<*>?): Int = proc(procs, 60, "OLEAUT32.dll", "VarI2FromUI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiIn.toInt(), address(psOut))

fun VarI2FromUI2(uiIn: UShort, psOut: CValuesRef<*>?): Int = memScoped { VarI2FromUI2(uiIn, psOut?.getPointer(this)) }

fun VarI2FromUI4(ulIn: UInt, psOut: CPointer<*>?): Int = proc(procs, 61, "OLEAUT32.dll", "VarI2FromUI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ulIn.toInt(), address(psOut))

fun VarI2FromUI4(ulIn: UInt, psOut: CValuesRef<*>?): Int = memScoped { VarI2FromUI4(ulIn, psOut?.getPointer(this)) }

fun VarI2FromUI8(ui64In: ULong, psOut: CPointer<*>?): Int = proc(procs, 62, "OLEAUT32.dll", "VarI2FromUI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(ui64In.toLong(), address(psOut))

fun VarI2FromUI8(ui64In: ULong, psOut: CValuesRef<*>?): Int = memScoped { VarI2FromUI8(ui64In, psOut?.getPointer(this)) }

fun VarI2FromDec(pdecIn: CPointer<*>?, psOut: CPointer<*>?): Int = proc(procs, 63, "OLEAUT32.dll", "VarI2FromDec").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdecIn), address(psOut))

fun VarI2FromDec(pdecIn: CValuesRef<*>?, psOut: CValuesRef<*>?): Int = memScoped { VarI2FromDec(pdecIn?.getPointer(this), psOut?.getPointer(this)) }

fun VarI4FromUI1(bIn: UByte, plOut: CPointer<*>?): Int = proc(procs, 64, "OLEAUT32.dll", "VarI4FromUI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(bIn.toInt(), address(plOut))

fun VarI4FromUI1(bIn: UByte, plOut: CValuesRef<*>?): Int = memScoped { VarI4FromUI1(bIn, plOut?.getPointer(this)) }

fun VarI4FromI2(sIn: Short, plOut: CPointer<*>?): Int = proc(procs, 65, "OLEAUT32.dll", "VarI4FromI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(sIn.toInt(), address(plOut))

fun VarI4FromI2(sIn: Short, plOut: CValuesRef<*>?): Int = memScoped { VarI4FromI2(sIn, plOut?.getPointer(this)) }

fun VarI4FromI8(i64In: Long, plOut: CPointer<*>?): Int = proc(procs, 66, "OLEAUT32.dll", "VarI4FromI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(i64In, address(plOut))

fun VarI4FromI8(i64In: Long, plOut: CValuesRef<*>?): Int = memScoped { VarI4FromI8(i64In, plOut?.getPointer(this)) }

fun VarI4FromR4(fltIn: Float, plOut: CPointer<*>?): Int = proc(procs, 67, "OLEAUT32.dll", "VarI4FromR4").toCPointer<CFunction<(Float, Long) -> Int>>()!!(fltIn, address(plOut))

fun VarI4FromR4(fltIn: Float, plOut: CValuesRef<*>?): Int = memScoped { VarI4FromR4(fltIn, plOut?.getPointer(this)) }

fun VarI4FromR8(dblIn: Double, plOut: CPointer<*>?): Int = proc(procs, 68, "OLEAUT32.dll", "VarI4FromR8").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dblIn, address(plOut))

fun VarI4FromR8(dblIn: Double, plOut: CValuesRef<*>?): Int = memScoped { VarI4FromR8(dblIn, plOut?.getPointer(this)) }

fun VarI4FromCy(cyIn: CValue<windows.win32.system.com.CY>, plOut: CPointer<*>?): Int = memScoped { proc(procs, 69, "OLEAUT32.dll", "VarI4FromCy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(plOut)) }

fun VarI4FromCy(cyIn: CValue<windows.win32.system.com.CY>, plOut: CValuesRef<*>?): Int = memScoped { VarI4FromCy(cyIn, plOut?.getPointer(this)) }

fun VarI4FromDate(dateIn: Double, plOut: CPointer<*>?): Int = proc(procs, 70, "OLEAUT32.dll", "VarI4FromDate").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dateIn, address(plOut))

fun VarI4FromDate(dateIn: Double, plOut: CValuesRef<*>?): Int = memScoped { VarI4FromDate(dateIn, plOut?.getPointer(this)) }

fun VarI4FromStr(strIn: CPointer<*>?, lcid: UInt, dwFlags: UInt, plOut: CPointer<*>?): Int = proc(procs, 71, "OLEAUT32.dll", "VarI4FromStr").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(strIn), lcid.toInt(), dwFlags.toInt(), address(plOut))

fun VarI4FromStr(strIn: CValuesRef<*>?, lcid: UInt, dwFlags: UInt, plOut: CValuesRef<*>?): Int = memScoped { VarI4FromStr(strIn?.getPointer(this), lcid, dwFlags, plOut?.getPointer(this)) }

fun VarI4FromDisp(pdispIn: CPointer<*>?, lcid: UInt, plOut: CPointer<*>?): Int = proc(procs, 72, "OLEAUT32.dll", "VarI4FromDisp").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pdispIn), lcid.toInt(), address(plOut))

fun VarI4FromDisp(pdispIn: CValuesRef<*>?, lcid: UInt, plOut: CValuesRef<*>?): Int = memScoped { VarI4FromDisp(pdispIn?.getPointer(this), lcid, plOut?.getPointer(this)) }

fun VarI4FromBool(boolIn: Short, plOut: CPointer<*>?): Int = proc(procs, 73, "OLEAUT32.dll", "VarI4FromBool").toCPointer<CFunction<(Int, Long) -> Int>>()!!(boolIn.toInt(), address(plOut))

fun VarI4FromBool(boolIn: Short, plOut: CValuesRef<*>?): Int = memScoped { VarI4FromBool(boolIn, plOut?.getPointer(this)) }

fun VarI4FromI1(cIn: Byte, plOut: CPointer<*>?): Int = proc(procs, 74, "OLEAUT32.dll", "VarI4FromI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(cIn.toInt(), address(plOut))

fun VarI4FromI1(cIn: Byte, plOut: CValuesRef<*>?): Int = memScoped { VarI4FromI1(cIn, plOut?.getPointer(this)) }

fun VarI4FromUI2(uiIn: UShort, plOut: CPointer<*>?): Int = proc(procs, 75, "OLEAUT32.dll", "VarI4FromUI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiIn.toInt(), address(plOut))

fun VarI4FromUI2(uiIn: UShort, plOut: CValuesRef<*>?): Int = memScoped { VarI4FromUI2(uiIn, plOut?.getPointer(this)) }

fun VarI4FromUI4(ulIn: UInt, plOut: CPointer<*>?): Int = proc(procs, 76, "OLEAUT32.dll", "VarI4FromUI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ulIn.toInt(), address(plOut))

fun VarI4FromUI4(ulIn: UInt, plOut: CValuesRef<*>?): Int = memScoped { VarI4FromUI4(ulIn, plOut?.getPointer(this)) }

fun VarI4FromUI8(ui64In: ULong, plOut: CPointer<*>?): Int = proc(procs, 77, "OLEAUT32.dll", "VarI4FromUI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(ui64In.toLong(), address(plOut))

fun VarI4FromUI8(ui64In: ULong, plOut: CValuesRef<*>?): Int = memScoped { VarI4FromUI8(ui64In, plOut?.getPointer(this)) }

fun VarI4FromDec(pdecIn: CPointer<*>?, plOut: CPointer<*>?): Int = proc(procs, 78, "OLEAUT32.dll", "VarI4FromDec").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdecIn), address(plOut))

fun VarI4FromDec(pdecIn: CValuesRef<*>?, plOut: CValuesRef<*>?): Int = memScoped { VarI4FromDec(pdecIn?.getPointer(this), plOut?.getPointer(this)) }

fun VarI8FromUI1(bIn: UByte, pi64Out: CPointer<*>?): Int = proc(procs, 79, "OLEAUT32.dll", "VarI8FromUI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(bIn.toInt(), address(pi64Out))

fun VarI8FromUI1(bIn: UByte, pi64Out: CValuesRef<*>?): Int = memScoped { VarI8FromUI1(bIn, pi64Out?.getPointer(this)) }

fun VarI8FromI2(sIn: Short, pi64Out: CPointer<*>?): Int = proc(procs, 80, "OLEAUT32.dll", "VarI8FromI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(sIn.toInt(), address(pi64Out))

fun VarI8FromI2(sIn: Short, pi64Out: CValuesRef<*>?): Int = memScoped { VarI8FromI2(sIn, pi64Out?.getPointer(this)) }

fun VarI8FromR4(fltIn: Float, pi64Out: CPointer<*>?): Int = proc(procs, 81, "OLEAUT32.dll", "VarI8FromR4").toCPointer<CFunction<(Float, Long) -> Int>>()!!(fltIn, address(pi64Out))

fun VarI8FromR4(fltIn: Float, pi64Out: CValuesRef<*>?): Int = memScoped { VarI8FromR4(fltIn, pi64Out?.getPointer(this)) }

fun VarI8FromR8(dblIn: Double, pi64Out: CPointer<*>?): Int = proc(procs, 82, "OLEAUT32.dll", "VarI8FromR8").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dblIn, address(pi64Out))

fun VarI8FromR8(dblIn: Double, pi64Out: CValuesRef<*>?): Int = memScoped { VarI8FromR8(dblIn, pi64Out?.getPointer(this)) }

fun VarI8FromCy(cyIn: CValue<windows.win32.system.com.CY>, pi64Out: CPointer<*>?): Int = memScoped { proc(procs, 83, "OLEAUT32.dll", "VarI8FromCy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(pi64Out)) }

fun VarI8FromCy(cyIn: CValue<windows.win32.system.com.CY>, pi64Out: CValuesRef<*>?): Int = memScoped { VarI8FromCy(cyIn, pi64Out?.getPointer(this)) }

fun VarI8FromDate(dateIn: Double, pi64Out: CPointer<*>?): Int = proc(procs, 84, "OLEAUT32.dll", "VarI8FromDate").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dateIn, address(pi64Out))

fun VarI8FromDate(dateIn: Double, pi64Out: CValuesRef<*>?): Int = memScoped { VarI8FromDate(dateIn, pi64Out?.getPointer(this)) }

fun VarI8FromStr(strIn: CPointer<*>?, lcid: UInt, dwFlags: UInt, pi64Out: CPointer<*>?): Int = proc(procs, 85, "OLEAUT32.dll", "VarI8FromStr").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(strIn), lcid.toInt(), dwFlags.toInt(), address(pi64Out))

fun VarI8FromStr(strIn: CValuesRef<*>?, lcid: UInt, dwFlags: UInt, pi64Out: CValuesRef<*>?): Int = memScoped { VarI8FromStr(strIn?.getPointer(this), lcid, dwFlags, pi64Out?.getPointer(this)) }

fun VarI8FromDisp(pdispIn: CPointer<*>?, lcid: UInt, pi64Out: CPointer<*>?): Int = proc(procs, 86, "OLEAUT32.dll", "VarI8FromDisp").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pdispIn), lcid.toInt(), address(pi64Out))

fun VarI8FromDisp(pdispIn: CValuesRef<*>?, lcid: UInt, pi64Out: CValuesRef<*>?): Int = memScoped { VarI8FromDisp(pdispIn?.getPointer(this), lcid, pi64Out?.getPointer(this)) }

fun VarI8FromBool(boolIn: Short, pi64Out: CPointer<*>?): Int = proc(procs, 87, "OLEAUT32.dll", "VarI8FromBool").toCPointer<CFunction<(Int, Long) -> Int>>()!!(boolIn.toInt(), address(pi64Out))

fun VarI8FromBool(boolIn: Short, pi64Out: CValuesRef<*>?): Int = memScoped { VarI8FromBool(boolIn, pi64Out?.getPointer(this)) }

fun VarI8FromI1(cIn: Byte, pi64Out: CPointer<*>?): Int = proc(procs, 88, "OLEAUT32.dll", "VarI8FromI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(cIn.toInt(), address(pi64Out))

fun VarI8FromI1(cIn: Byte, pi64Out: CValuesRef<*>?): Int = memScoped { VarI8FromI1(cIn, pi64Out?.getPointer(this)) }

fun VarI8FromUI2(uiIn: UShort, pi64Out: CPointer<*>?): Int = proc(procs, 89, "OLEAUT32.dll", "VarI8FromUI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiIn.toInt(), address(pi64Out))

fun VarI8FromUI2(uiIn: UShort, pi64Out: CValuesRef<*>?): Int = memScoped { VarI8FromUI2(uiIn, pi64Out?.getPointer(this)) }

fun VarI8FromUI4(ulIn: UInt, pi64Out: CPointer<*>?): Int = proc(procs, 90, "OLEAUT32.dll", "VarI8FromUI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ulIn.toInt(), address(pi64Out))

fun VarI8FromUI4(ulIn: UInt, pi64Out: CValuesRef<*>?): Int = memScoped { VarI8FromUI4(ulIn, pi64Out?.getPointer(this)) }

fun VarI8FromUI8(ui64In: ULong, pi64Out: CPointer<*>?): Int = proc(procs, 91, "OLEAUT32.dll", "VarI8FromUI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(ui64In.toLong(), address(pi64Out))

fun VarI8FromUI8(ui64In: ULong, pi64Out: CValuesRef<*>?): Int = memScoped { VarI8FromUI8(ui64In, pi64Out?.getPointer(this)) }

fun VarI8FromDec(pdecIn: CPointer<*>?, pi64Out: CPointer<*>?): Int = proc(procs, 92, "OLEAUT32.dll", "VarI8FromDec").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdecIn), address(pi64Out))

fun VarI8FromDec(pdecIn: CValuesRef<*>?, pi64Out: CValuesRef<*>?): Int = memScoped { VarI8FromDec(pdecIn?.getPointer(this), pi64Out?.getPointer(this)) }

fun VarR4FromUI1(bIn: UByte, pfltOut: CPointer<*>?): Int = proc(procs, 93, "OLEAUT32.dll", "VarR4FromUI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(bIn.toInt(), address(pfltOut))

fun VarR4FromUI1(bIn: UByte, pfltOut: CValuesRef<*>?): Int = memScoped { VarR4FromUI1(bIn, pfltOut?.getPointer(this)) }

fun VarR4FromI2(sIn: Short, pfltOut: CPointer<*>?): Int = proc(procs, 94, "OLEAUT32.dll", "VarR4FromI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(sIn.toInt(), address(pfltOut))

fun VarR4FromI2(sIn: Short, pfltOut: CValuesRef<*>?): Int = memScoped { VarR4FromI2(sIn, pfltOut?.getPointer(this)) }

fun VarR4FromI4(lIn: Int, pfltOut: CPointer<*>?): Int = proc(procs, 95, "OLEAUT32.dll", "VarR4FromI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(lIn, address(pfltOut))

fun VarR4FromI4(lIn: Int, pfltOut: CValuesRef<*>?): Int = memScoped { VarR4FromI4(lIn, pfltOut?.getPointer(this)) }

fun VarR4FromI8(i64In: Long, pfltOut: CPointer<*>?): Int = proc(procs, 96, "OLEAUT32.dll", "VarR4FromI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(i64In, address(pfltOut))

fun VarR4FromI8(i64In: Long, pfltOut: CValuesRef<*>?): Int = memScoped { VarR4FromI8(i64In, pfltOut?.getPointer(this)) }

fun VarR4FromR8(dblIn: Double, pfltOut: CPointer<*>?): Int = proc(procs, 97, "OLEAUT32.dll", "VarR4FromR8").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dblIn, address(pfltOut))

fun VarR4FromR8(dblIn: Double, pfltOut: CValuesRef<*>?): Int = memScoped { VarR4FromR8(dblIn, pfltOut?.getPointer(this)) }

fun VarR4FromCy(cyIn: CValue<windows.win32.system.com.CY>, pfltOut: CPointer<*>?): Int = memScoped { proc(procs, 98, "OLEAUT32.dll", "VarR4FromCy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(pfltOut)) }

fun VarR4FromCy(cyIn: CValue<windows.win32.system.com.CY>, pfltOut: CValuesRef<*>?): Int = memScoped { VarR4FromCy(cyIn, pfltOut?.getPointer(this)) }

fun VarR4FromDate(dateIn: Double, pfltOut: CPointer<*>?): Int = proc(procs, 99, "OLEAUT32.dll", "VarR4FromDate").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dateIn, address(pfltOut))

fun VarR4FromDate(dateIn: Double, pfltOut: CValuesRef<*>?): Int = memScoped { VarR4FromDate(dateIn, pfltOut?.getPointer(this)) }

fun VarR4FromStr(strIn: CPointer<*>?, lcid: UInt, dwFlags: UInt, pfltOut: CPointer<*>?): Int = proc(procs, 100, "OLEAUT32.dll", "VarR4FromStr").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(strIn), lcid.toInt(), dwFlags.toInt(), address(pfltOut))

fun VarR4FromStr(strIn: CValuesRef<*>?, lcid: UInt, dwFlags: UInt, pfltOut: CValuesRef<*>?): Int = memScoped { VarR4FromStr(strIn?.getPointer(this), lcid, dwFlags, pfltOut?.getPointer(this)) }

fun VarR4FromDisp(pdispIn: CPointer<*>?, lcid: UInt, pfltOut: CPointer<*>?): Int = proc(procs, 101, "OLEAUT32.dll", "VarR4FromDisp").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pdispIn), lcid.toInt(), address(pfltOut))

fun VarR4FromDisp(pdispIn: CValuesRef<*>?, lcid: UInt, pfltOut: CValuesRef<*>?): Int = memScoped { VarR4FromDisp(pdispIn?.getPointer(this), lcid, pfltOut?.getPointer(this)) }

fun VarR4FromBool(boolIn: Short, pfltOut: CPointer<*>?): Int = proc(procs, 102, "OLEAUT32.dll", "VarR4FromBool").toCPointer<CFunction<(Int, Long) -> Int>>()!!(boolIn.toInt(), address(pfltOut))

fun VarR4FromBool(boolIn: Short, pfltOut: CValuesRef<*>?): Int = memScoped { VarR4FromBool(boolIn, pfltOut?.getPointer(this)) }

fun VarR4FromI1(cIn: Byte, pfltOut: CPointer<*>?): Int = proc(procs, 103, "OLEAUT32.dll", "VarR4FromI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(cIn.toInt(), address(pfltOut))

fun VarR4FromI1(cIn: Byte, pfltOut: CValuesRef<*>?): Int = memScoped { VarR4FromI1(cIn, pfltOut?.getPointer(this)) }

fun VarR4FromUI2(uiIn: UShort, pfltOut: CPointer<*>?): Int = proc(procs, 104, "OLEAUT32.dll", "VarR4FromUI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiIn.toInt(), address(pfltOut))

fun VarR4FromUI2(uiIn: UShort, pfltOut: CValuesRef<*>?): Int = memScoped { VarR4FromUI2(uiIn, pfltOut?.getPointer(this)) }

fun VarR4FromUI4(ulIn: UInt, pfltOut: CPointer<*>?): Int = proc(procs, 105, "OLEAUT32.dll", "VarR4FromUI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ulIn.toInt(), address(pfltOut))

fun VarR4FromUI4(ulIn: UInt, pfltOut: CValuesRef<*>?): Int = memScoped { VarR4FromUI4(ulIn, pfltOut?.getPointer(this)) }

fun VarR4FromUI8(ui64In: ULong, pfltOut: CPointer<*>?): Int = proc(procs, 106, "OLEAUT32.dll", "VarR4FromUI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(ui64In.toLong(), address(pfltOut))

fun VarR4FromUI8(ui64In: ULong, pfltOut: CValuesRef<*>?): Int = memScoped { VarR4FromUI8(ui64In, pfltOut?.getPointer(this)) }

fun VarR4FromDec(pdecIn: CPointer<*>?, pfltOut: CPointer<*>?): Int = proc(procs, 107, "OLEAUT32.dll", "VarR4FromDec").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdecIn), address(pfltOut))

fun VarR4FromDec(pdecIn: CValuesRef<*>?, pfltOut: CValuesRef<*>?): Int = memScoped { VarR4FromDec(pdecIn?.getPointer(this), pfltOut?.getPointer(this)) }

fun VarR8FromUI1(bIn: UByte, pdblOut: CPointer<*>?): Int = proc(procs, 108, "OLEAUT32.dll", "VarR8FromUI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(bIn.toInt(), address(pdblOut))

fun VarR8FromUI1(bIn: UByte, pdblOut: CValuesRef<*>?): Int = memScoped { VarR8FromUI1(bIn, pdblOut?.getPointer(this)) }

fun VarR8FromI2(sIn: Short, pdblOut: CPointer<*>?): Int = proc(procs, 109, "OLEAUT32.dll", "VarR8FromI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(sIn.toInt(), address(pdblOut))

fun VarR8FromI2(sIn: Short, pdblOut: CValuesRef<*>?): Int = memScoped { VarR8FromI2(sIn, pdblOut?.getPointer(this)) }

fun VarR8FromI4(lIn: Int, pdblOut: CPointer<*>?): Int = proc(procs, 110, "OLEAUT32.dll", "VarR8FromI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(lIn, address(pdblOut))

fun VarR8FromI4(lIn: Int, pdblOut: CValuesRef<*>?): Int = memScoped { VarR8FromI4(lIn, pdblOut?.getPointer(this)) }

fun VarR8FromI8(i64In: Long, pdblOut: CPointer<*>?): Int = proc(procs, 111, "OLEAUT32.dll", "VarR8FromI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(i64In, address(pdblOut))

fun VarR8FromI8(i64In: Long, pdblOut: CValuesRef<*>?): Int = memScoped { VarR8FromI8(i64In, pdblOut?.getPointer(this)) }

fun VarR8FromR4(fltIn: Float, pdblOut: CPointer<*>?): Int = proc(procs, 112, "OLEAUT32.dll", "VarR8FromR4").toCPointer<CFunction<(Float, Long) -> Int>>()!!(fltIn, address(pdblOut))

fun VarR8FromR4(fltIn: Float, pdblOut: CValuesRef<*>?): Int = memScoped { VarR8FromR4(fltIn, pdblOut?.getPointer(this)) }

fun VarR8FromCy(cyIn: CValue<windows.win32.system.com.CY>, pdblOut: CPointer<*>?): Int = memScoped { proc(procs, 113, "OLEAUT32.dll", "VarR8FromCy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(pdblOut)) }

fun VarR8FromCy(cyIn: CValue<windows.win32.system.com.CY>, pdblOut: CValuesRef<*>?): Int = memScoped { VarR8FromCy(cyIn, pdblOut?.getPointer(this)) }

fun VarR8FromDate(dateIn: Double, pdblOut: CPointer<*>?): Int = proc(procs, 114, "OLEAUT32.dll", "VarR8FromDate").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dateIn, address(pdblOut))

fun VarR8FromDate(dateIn: Double, pdblOut: CValuesRef<*>?): Int = memScoped { VarR8FromDate(dateIn, pdblOut?.getPointer(this)) }

fun VarR8FromStr(strIn: CPointer<*>?, lcid: UInt, dwFlags: UInt, pdblOut: CPointer<*>?): Int = proc(procs, 115, "OLEAUT32.dll", "VarR8FromStr").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(strIn), lcid.toInt(), dwFlags.toInt(), address(pdblOut))

fun VarR8FromStr(strIn: CValuesRef<*>?, lcid: UInt, dwFlags: UInt, pdblOut: CValuesRef<*>?): Int = memScoped { VarR8FromStr(strIn?.getPointer(this), lcid, dwFlags, pdblOut?.getPointer(this)) }

fun VarR8FromDisp(pdispIn: CPointer<*>?, lcid: UInt, pdblOut: CPointer<*>?): Int = proc(procs, 116, "OLEAUT32.dll", "VarR8FromDisp").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pdispIn), lcid.toInt(), address(pdblOut))

fun VarR8FromDisp(pdispIn: CValuesRef<*>?, lcid: UInt, pdblOut: CValuesRef<*>?): Int = memScoped { VarR8FromDisp(pdispIn?.getPointer(this), lcid, pdblOut?.getPointer(this)) }

fun VarR8FromBool(boolIn: Short, pdblOut: CPointer<*>?): Int = proc(procs, 117, "OLEAUT32.dll", "VarR8FromBool").toCPointer<CFunction<(Int, Long) -> Int>>()!!(boolIn.toInt(), address(pdblOut))

fun VarR8FromBool(boolIn: Short, pdblOut: CValuesRef<*>?): Int = memScoped { VarR8FromBool(boolIn, pdblOut?.getPointer(this)) }

fun VarR8FromI1(cIn: Byte, pdblOut: CPointer<*>?): Int = proc(procs, 118, "OLEAUT32.dll", "VarR8FromI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(cIn.toInt(), address(pdblOut))

fun VarR8FromI1(cIn: Byte, pdblOut: CValuesRef<*>?): Int = memScoped { VarR8FromI1(cIn, pdblOut?.getPointer(this)) }

fun VarR8FromUI2(uiIn: UShort, pdblOut: CPointer<*>?): Int = proc(procs, 119, "OLEAUT32.dll", "VarR8FromUI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiIn.toInt(), address(pdblOut))

fun VarR8FromUI2(uiIn: UShort, pdblOut: CValuesRef<*>?): Int = memScoped { VarR8FromUI2(uiIn, pdblOut?.getPointer(this)) }

fun VarR8FromUI4(ulIn: UInt, pdblOut: CPointer<*>?): Int = proc(procs, 120, "OLEAUT32.dll", "VarR8FromUI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ulIn.toInt(), address(pdblOut))

fun VarR8FromUI4(ulIn: UInt, pdblOut: CValuesRef<*>?): Int = memScoped { VarR8FromUI4(ulIn, pdblOut?.getPointer(this)) }

fun VarR8FromUI8(ui64In: ULong, pdblOut: CPointer<*>?): Int = proc(procs, 121, "OLEAUT32.dll", "VarR8FromUI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(ui64In.toLong(), address(pdblOut))

fun VarR8FromUI8(ui64In: ULong, pdblOut: CValuesRef<*>?): Int = memScoped { VarR8FromUI8(ui64In, pdblOut?.getPointer(this)) }

fun VarR8FromDec(pdecIn: CPointer<*>?, pdblOut: CPointer<*>?): Int = proc(procs, 122, "OLEAUT32.dll", "VarR8FromDec").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdecIn), address(pdblOut))

fun VarR8FromDec(pdecIn: CValuesRef<*>?, pdblOut: CValuesRef<*>?): Int = memScoped { VarR8FromDec(pdecIn?.getPointer(this), pdblOut?.getPointer(this)) }

fun VarDateFromUI1(bIn: UByte, pdateOut: CPointer<*>?): Int = proc(procs, 123, "OLEAUT32.dll", "VarDateFromUI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(bIn.toInt(), address(pdateOut))

fun VarDateFromUI1(bIn: UByte, pdateOut: CValuesRef<*>?): Int = memScoped { VarDateFromUI1(bIn, pdateOut?.getPointer(this)) }

fun VarDateFromI2(sIn: Short, pdateOut: CPointer<*>?): Int = proc(procs, 124, "OLEAUT32.dll", "VarDateFromI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(sIn.toInt(), address(pdateOut))

fun VarDateFromI2(sIn: Short, pdateOut: CValuesRef<*>?): Int = memScoped { VarDateFromI2(sIn, pdateOut?.getPointer(this)) }

fun VarDateFromI4(lIn: Int, pdateOut: CPointer<*>?): Int = proc(procs, 125, "OLEAUT32.dll", "VarDateFromI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(lIn, address(pdateOut))

fun VarDateFromI4(lIn: Int, pdateOut: CValuesRef<*>?): Int = memScoped { VarDateFromI4(lIn, pdateOut?.getPointer(this)) }

fun VarDateFromI8(i64In: Long, pdateOut: CPointer<*>?): Int = proc(procs, 126, "OLEAUT32.dll", "VarDateFromI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(i64In, address(pdateOut))

fun VarDateFromI8(i64In: Long, pdateOut: CValuesRef<*>?): Int = memScoped { VarDateFromI8(i64In, pdateOut?.getPointer(this)) }

fun VarDateFromR4(fltIn: Float, pdateOut: CPointer<*>?): Int = proc(procs, 127, "OLEAUT32.dll", "VarDateFromR4").toCPointer<CFunction<(Float, Long) -> Int>>()!!(fltIn, address(pdateOut))

fun VarDateFromR4(fltIn: Float, pdateOut: CValuesRef<*>?): Int = memScoped { VarDateFromR4(fltIn, pdateOut?.getPointer(this)) }

fun VarDateFromR8(dblIn: Double, pdateOut: CPointer<*>?): Int = proc(procs, 128, "OLEAUT32.dll", "VarDateFromR8").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dblIn, address(pdateOut))

fun VarDateFromR8(dblIn: Double, pdateOut: CValuesRef<*>?): Int = memScoped { VarDateFromR8(dblIn, pdateOut?.getPointer(this)) }

fun VarDateFromCy(cyIn: CValue<windows.win32.system.com.CY>, pdateOut: CPointer<*>?): Int = memScoped { proc(procs, 129, "OLEAUT32.dll", "VarDateFromCy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(pdateOut)) }

fun VarDateFromCy(cyIn: CValue<windows.win32.system.com.CY>, pdateOut: CValuesRef<*>?): Int = memScoped { VarDateFromCy(cyIn, pdateOut?.getPointer(this)) }

fun VarDateFromStr(strIn: CPointer<*>?, lcid: UInt, dwFlags: UInt, pdateOut: CPointer<*>?): Int = proc(procs, 130, "OLEAUT32.dll", "VarDateFromStr").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(strIn), lcid.toInt(), dwFlags.toInt(), address(pdateOut))

fun VarDateFromStr(strIn: CValuesRef<*>?, lcid: UInt, dwFlags: UInt, pdateOut: CValuesRef<*>?): Int = memScoped { VarDateFromStr(strIn?.getPointer(this), lcid, dwFlags, pdateOut?.getPointer(this)) }

fun VarDateFromDisp(pdispIn: CPointer<*>?, lcid: UInt, pdateOut: CPointer<*>?): Int = proc(procs, 131, "OLEAUT32.dll", "VarDateFromDisp").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pdispIn), lcid.toInt(), address(pdateOut))

fun VarDateFromDisp(pdispIn: CValuesRef<*>?, lcid: UInt, pdateOut: CValuesRef<*>?): Int = memScoped { VarDateFromDisp(pdispIn?.getPointer(this), lcid, pdateOut?.getPointer(this)) }

fun VarDateFromBool(boolIn: Short, pdateOut: CPointer<*>?): Int = proc(procs, 132, "OLEAUT32.dll", "VarDateFromBool").toCPointer<CFunction<(Int, Long) -> Int>>()!!(boolIn.toInt(), address(pdateOut))

fun VarDateFromBool(boolIn: Short, pdateOut: CValuesRef<*>?): Int = memScoped { VarDateFromBool(boolIn, pdateOut?.getPointer(this)) }

fun VarDateFromI1(cIn: Byte, pdateOut: CPointer<*>?): Int = proc(procs, 133, "OLEAUT32.dll", "VarDateFromI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(cIn.toInt(), address(pdateOut))

fun VarDateFromI1(cIn: Byte, pdateOut: CValuesRef<*>?): Int = memScoped { VarDateFromI1(cIn, pdateOut?.getPointer(this)) }

fun VarDateFromUI2(uiIn: UShort, pdateOut: CPointer<*>?): Int = proc(procs, 134, "OLEAUT32.dll", "VarDateFromUI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiIn.toInt(), address(pdateOut))

fun VarDateFromUI2(uiIn: UShort, pdateOut: CValuesRef<*>?): Int = memScoped { VarDateFromUI2(uiIn, pdateOut?.getPointer(this)) }

fun VarDateFromUI4(ulIn: UInt, pdateOut: CPointer<*>?): Int = proc(procs, 135, "OLEAUT32.dll", "VarDateFromUI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ulIn.toInt(), address(pdateOut))

fun VarDateFromUI4(ulIn: UInt, pdateOut: CValuesRef<*>?): Int = memScoped { VarDateFromUI4(ulIn, pdateOut?.getPointer(this)) }

fun VarDateFromUI8(ui64In: ULong, pdateOut: CPointer<*>?): Int = proc(procs, 136, "OLEAUT32.dll", "VarDateFromUI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(ui64In.toLong(), address(pdateOut))

fun VarDateFromUI8(ui64In: ULong, pdateOut: CValuesRef<*>?): Int = memScoped { VarDateFromUI8(ui64In, pdateOut?.getPointer(this)) }

fun VarDateFromDec(pdecIn: CPointer<*>?, pdateOut: CPointer<*>?): Int = proc(procs, 137, "OLEAUT32.dll", "VarDateFromDec").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdecIn), address(pdateOut))

fun VarDateFromDec(pdecIn: CValuesRef<*>?, pdateOut: CValuesRef<*>?): Int = memScoped { VarDateFromDec(pdecIn?.getPointer(this), pdateOut?.getPointer(this)) }

fun VarCyFromUI1(bIn: UByte, pcyOut: CPointer<*>?): Int = proc(procs, 138, "OLEAUT32.dll", "VarCyFromUI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(bIn.toInt(), address(pcyOut))

fun VarCyFromUI1(bIn: UByte, pcyOut: CValuesRef<*>?): Int = memScoped { VarCyFromUI1(bIn, pcyOut?.getPointer(this)) }

fun VarCyFromI2(sIn: Short, pcyOut: CPointer<*>?): Int = proc(procs, 139, "OLEAUT32.dll", "VarCyFromI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(sIn.toInt(), address(pcyOut))

fun VarCyFromI2(sIn: Short, pcyOut: CValuesRef<*>?): Int = memScoped { VarCyFromI2(sIn, pcyOut?.getPointer(this)) }

fun VarCyFromI4(lIn: Int, pcyOut: CPointer<*>?): Int = proc(procs, 140, "OLEAUT32.dll", "VarCyFromI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(lIn, address(pcyOut))

fun VarCyFromI4(lIn: Int, pcyOut: CValuesRef<*>?): Int = memScoped { VarCyFromI4(lIn, pcyOut?.getPointer(this)) }

fun VarCyFromI8(i64In: Long, pcyOut: CPointer<*>?): Int = proc(procs, 141, "OLEAUT32.dll", "VarCyFromI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(i64In, address(pcyOut))

fun VarCyFromI8(i64In: Long, pcyOut: CValuesRef<*>?): Int = memScoped { VarCyFromI8(i64In, pcyOut?.getPointer(this)) }

fun VarCyFromR4(fltIn: Float, pcyOut: CPointer<*>?): Int = proc(procs, 142, "OLEAUT32.dll", "VarCyFromR4").toCPointer<CFunction<(Float, Long) -> Int>>()!!(fltIn, address(pcyOut))

fun VarCyFromR4(fltIn: Float, pcyOut: CValuesRef<*>?): Int = memScoped { VarCyFromR4(fltIn, pcyOut?.getPointer(this)) }

fun VarCyFromR8(dblIn: Double, pcyOut: CPointer<*>?): Int = proc(procs, 143, "OLEAUT32.dll", "VarCyFromR8").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dblIn, address(pcyOut))

fun VarCyFromR8(dblIn: Double, pcyOut: CValuesRef<*>?): Int = memScoped { VarCyFromR8(dblIn, pcyOut?.getPointer(this)) }

fun VarCyFromDate(dateIn: Double, pcyOut: CPointer<*>?): Int = proc(procs, 144, "OLEAUT32.dll", "VarCyFromDate").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dateIn, address(pcyOut))

fun VarCyFromDate(dateIn: Double, pcyOut: CValuesRef<*>?): Int = memScoped { VarCyFromDate(dateIn, pcyOut?.getPointer(this)) }

fun VarCyFromStr(strIn: CPointer<*>?, lcid: UInt, dwFlags: UInt, pcyOut: CPointer<*>?): Int = proc(procs, 145, "OLEAUT32.dll", "VarCyFromStr").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(strIn), lcid.toInt(), dwFlags.toInt(), address(pcyOut))

fun VarCyFromStr(strIn: CValuesRef<*>?, lcid: UInt, dwFlags: UInt, pcyOut: CValuesRef<*>?): Int = memScoped { VarCyFromStr(strIn?.getPointer(this), lcid, dwFlags, pcyOut?.getPointer(this)) }

fun VarCyFromDisp(pdispIn: CPointer<*>?, lcid: UInt, pcyOut: CPointer<*>?): Int = proc(procs, 146, "OLEAUT32.dll", "VarCyFromDisp").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pdispIn), lcid.toInt(), address(pcyOut))

fun VarCyFromDisp(pdispIn: CValuesRef<*>?, lcid: UInt, pcyOut: CValuesRef<*>?): Int = memScoped { VarCyFromDisp(pdispIn?.getPointer(this), lcid, pcyOut?.getPointer(this)) }

fun VarCyFromBool(boolIn: Short, pcyOut: CPointer<*>?): Int = proc(procs, 147, "OLEAUT32.dll", "VarCyFromBool").toCPointer<CFunction<(Int, Long) -> Int>>()!!(boolIn.toInt(), address(pcyOut))

fun VarCyFromBool(boolIn: Short, pcyOut: CValuesRef<*>?): Int = memScoped { VarCyFromBool(boolIn, pcyOut?.getPointer(this)) }

fun VarCyFromI1(cIn: Byte, pcyOut: CPointer<*>?): Int = proc(procs, 148, "OLEAUT32.dll", "VarCyFromI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(cIn.toInt(), address(pcyOut))

fun VarCyFromI1(cIn: Byte, pcyOut: CValuesRef<*>?): Int = memScoped { VarCyFromI1(cIn, pcyOut?.getPointer(this)) }

fun VarCyFromUI2(uiIn: UShort, pcyOut: CPointer<*>?): Int = proc(procs, 149, "OLEAUT32.dll", "VarCyFromUI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiIn.toInt(), address(pcyOut))

fun VarCyFromUI2(uiIn: UShort, pcyOut: CValuesRef<*>?): Int = memScoped { VarCyFromUI2(uiIn, pcyOut?.getPointer(this)) }

fun VarCyFromUI4(ulIn: UInt, pcyOut: CPointer<*>?): Int = proc(procs, 150, "OLEAUT32.dll", "VarCyFromUI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ulIn.toInt(), address(pcyOut))

fun VarCyFromUI4(ulIn: UInt, pcyOut: CValuesRef<*>?): Int = memScoped { VarCyFromUI4(ulIn, pcyOut?.getPointer(this)) }

fun VarCyFromUI8(ui64In: ULong, pcyOut: CPointer<*>?): Int = proc(procs, 151, "OLEAUT32.dll", "VarCyFromUI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(ui64In.toLong(), address(pcyOut))

fun VarCyFromUI8(ui64In: ULong, pcyOut: CValuesRef<*>?): Int = memScoped { VarCyFromUI8(ui64In, pcyOut?.getPointer(this)) }

fun VarCyFromDec(pdecIn: CPointer<*>?, pcyOut: CPointer<*>?): Int = proc(procs, 152, "OLEAUT32.dll", "VarCyFromDec").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdecIn), address(pcyOut))

fun VarCyFromDec(pdecIn: CValuesRef<*>?, pcyOut: CValuesRef<*>?): Int = memScoped { VarCyFromDec(pdecIn?.getPointer(this), pcyOut?.getPointer(this)) }

fun VarBstrFromUI1(bVal: UByte, lcid: UInt, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 153, "OLEAUT32.dll", "VarBstrFromUI1").toCPointer<CFunction<(Int, Int, Int, Long) -> Int>>()!!(bVal.toInt(), lcid.toInt(), dwFlags.toInt(), address(pbstrOut))

fun VarBstrFromUI1(bVal: UByte, lcid: UInt, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarBstrFromUI1(bVal, lcid, dwFlags, pbstrOut?.getPointer(this)) }

fun VarBstrFromI2(iVal: Short, lcid: UInt, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 154, "OLEAUT32.dll", "VarBstrFromI2").toCPointer<CFunction<(Int, Int, Int, Long) -> Int>>()!!(iVal.toInt(), lcid.toInt(), dwFlags.toInt(), address(pbstrOut))

fun VarBstrFromI2(iVal: Short, lcid: UInt, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarBstrFromI2(iVal, lcid, dwFlags, pbstrOut?.getPointer(this)) }

fun VarBstrFromI4(lIn: Int, lcid: UInt, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 155, "OLEAUT32.dll", "VarBstrFromI4").toCPointer<CFunction<(Int, Int, Int, Long) -> Int>>()!!(lIn, lcid.toInt(), dwFlags.toInt(), address(pbstrOut))

fun VarBstrFromI4(lIn: Int, lcid: UInt, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarBstrFromI4(lIn, lcid, dwFlags, pbstrOut?.getPointer(this)) }

fun VarBstrFromI8(i64In: Long, lcid: UInt, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 156, "OLEAUT32.dll", "VarBstrFromI8").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(i64In, lcid.toInt(), dwFlags.toInt(), address(pbstrOut))

fun VarBstrFromI8(i64In: Long, lcid: UInt, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarBstrFromI8(i64In, lcid, dwFlags, pbstrOut?.getPointer(this)) }

fun VarBstrFromR4(fltIn: Float, lcid: UInt, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 157, "OLEAUT32.dll", "VarBstrFromR4").toCPointer<CFunction<(Float, Int, Int, Long) -> Int>>()!!(fltIn, lcid.toInt(), dwFlags.toInt(), address(pbstrOut))

fun VarBstrFromR4(fltIn: Float, lcid: UInt, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarBstrFromR4(fltIn, lcid, dwFlags, pbstrOut?.getPointer(this)) }

fun VarBstrFromR8(dblIn: Double, lcid: UInt, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 158, "OLEAUT32.dll", "VarBstrFromR8").toCPointer<CFunction<(Double, Int, Int, Long) -> Int>>()!!(dblIn, lcid.toInt(), dwFlags.toInt(), address(pbstrOut))

fun VarBstrFromR8(dblIn: Double, lcid: UInt, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarBstrFromR8(dblIn, lcid, dwFlags, pbstrOut?.getPointer(this)) }

fun VarBstrFromCy(cyIn: CValue<windows.win32.system.com.CY>, lcid: UInt, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = memScoped { proc(procs, 159, "OLEAUT32.dll", "VarBstrFromCy").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), lcid.toInt(), dwFlags.toInt(), address(pbstrOut)) }

fun VarBstrFromCy(cyIn: CValue<windows.win32.system.com.CY>, lcid: UInt, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarBstrFromCy(cyIn, lcid, dwFlags, pbstrOut?.getPointer(this)) }

fun VarBstrFromDate(dateIn: Double, lcid: UInt, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 160, "OLEAUT32.dll", "VarBstrFromDate").toCPointer<CFunction<(Double, Int, Int, Long) -> Int>>()!!(dateIn, lcid.toInt(), dwFlags.toInt(), address(pbstrOut))

fun VarBstrFromDate(dateIn: Double, lcid: UInt, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarBstrFromDate(dateIn, lcid, dwFlags, pbstrOut?.getPointer(this)) }

fun VarBstrFromDisp(pdispIn: CPointer<*>?, lcid: UInt, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 161, "OLEAUT32.dll", "VarBstrFromDisp").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pdispIn), lcid.toInt(), dwFlags.toInt(), address(pbstrOut))

fun VarBstrFromDisp(pdispIn: CValuesRef<*>?, lcid: UInt, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarBstrFromDisp(pdispIn?.getPointer(this), lcid, dwFlags, pbstrOut?.getPointer(this)) }

fun VarBstrFromBool(boolIn: Short, lcid: UInt, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 162, "OLEAUT32.dll", "VarBstrFromBool").toCPointer<CFunction<(Int, Int, Int, Long) -> Int>>()!!(boolIn.toInt(), lcid.toInt(), dwFlags.toInt(), address(pbstrOut))

fun VarBstrFromBool(boolIn: Short, lcid: UInt, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarBstrFromBool(boolIn, lcid, dwFlags, pbstrOut?.getPointer(this)) }

fun VarBstrFromI1(cIn: Byte, lcid: UInt, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 163, "OLEAUT32.dll", "VarBstrFromI1").toCPointer<CFunction<(Int, Int, Int, Long) -> Int>>()!!(cIn.toInt(), lcid.toInt(), dwFlags.toInt(), address(pbstrOut))

fun VarBstrFromI1(cIn: Byte, lcid: UInt, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarBstrFromI1(cIn, lcid, dwFlags, pbstrOut?.getPointer(this)) }

fun VarBstrFromUI2(uiIn: UShort, lcid: UInt, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 164, "OLEAUT32.dll", "VarBstrFromUI2").toCPointer<CFunction<(Int, Int, Int, Long) -> Int>>()!!(uiIn.toInt(), lcid.toInt(), dwFlags.toInt(), address(pbstrOut))

fun VarBstrFromUI2(uiIn: UShort, lcid: UInt, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarBstrFromUI2(uiIn, lcid, dwFlags, pbstrOut?.getPointer(this)) }

fun VarBstrFromUI4(ulIn: UInt, lcid: UInt, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 165, "OLEAUT32.dll", "VarBstrFromUI4").toCPointer<CFunction<(Int, Int, Int, Long) -> Int>>()!!(ulIn.toInt(), lcid.toInt(), dwFlags.toInt(), address(pbstrOut))

fun VarBstrFromUI4(ulIn: UInt, lcid: UInt, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarBstrFromUI4(ulIn, lcid, dwFlags, pbstrOut?.getPointer(this)) }

fun VarBstrFromUI8(ui64In: ULong, lcid: UInt, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 166, "OLEAUT32.dll", "VarBstrFromUI8").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(ui64In.toLong(), lcid.toInt(), dwFlags.toInt(), address(pbstrOut))

fun VarBstrFromUI8(ui64In: ULong, lcid: UInt, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarBstrFromUI8(ui64In, lcid, dwFlags, pbstrOut?.getPointer(this)) }

fun VarBstrFromDec(pdecIn: CPointer<*>?, lcid: UInt, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 167, "OLEAUT32.dll", "VarBstrFromDec").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pdecIn), lcid.toInt(), dwFlags.toInt(), address(pbstrOut))

fun VarBstrFromDec(pdecIn: CValuesRef<*>?, lcid: UInt, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarBstrFromDec(pdecIn?.getPointer(this), lcid, dwFlags, pbstrOut?.getPointer(this)) }

fun VarBoolFromUI1(bIn: UByte, pboolOut: CPointer<*>?): Int = proc(procs, 168, "OLEAUT32.dll", "VarBoolFromUI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(bIn.toInt(), address(pboolOut))

fun VarBoolFromUI1(bIn: UByte, pboolOut: CValuesRef<*>?): Int = memScoped { VarBoolFromUI1(bIn, pboolOut?.getPointer(this)) }

fun VarBoolFromI2(sIn: Short, pboolOut: CPointer<*>?): Int = proc(procs, 169, "OLEAUT32.dll", "VarBoolFromI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(sIn.toInt(), address(pboolOut))

fun VarBoolFromI2(sIn: Short, pboolOut: CValuesRef<*>?): Int = memScoped { VarBoolFromI2(sIn, pboolOut?.getPointer(this)) }

fun VarBoolFromI4(lIn: Int, pboolOut: CPointer<*>?): Int = proc(procs, 170, "OLEAUT32.dll", "VarBoolFromI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(lIn, address(pboolOut))

fun VarBoolFromI4(lIn: Int, pboolOut: CValuesRef<*>?): Int = memScoped { VarBoolFromI4(lIn, pboolOut?.getPointer(this)) }

fun VarBoolFromI8(i64In: Long, pboolOut: CPointer<*>?): Int = proc(procs, 171, "OLEAUT32.dll", "VarBoolFromI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(i64In, address(pboolOut))

fun VarBoolFromI8(i64In: Long, pboolOut: CValuesRef<*>?): Int = memScoped { VarBoolFromI8(i64In, pboolOut?.getPointer(this)) }

fun VarBoolFromR4(fltIn: Float, pboolOut: CPointer<*>?): Int = proc(procs, 172, "OLEAUT32.dll", "VarBoolFromR4").toCPointer<CFunction<(Float, Long) -> Int>>()!!(fltIn, address(pboolOut))

fun VarBoolFromR4(fltIn: Float, pboolOut: CValuesRef<*>?): Int = memScoped { VarBoolFromR4(fltIn, pboolOut?.getPointer(this)) }

fun VarBoolFromR8(dblIn: Double, pboolOut: CPointer<*>?): Int = proc(procs, 173, "OLEAUT32.dll", "VarBoolFromR8").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dblIn, address(pboolOut))

fun VarBoolFromR8(dblIn: Double, pboolOut: CValuesRef<*>?): Int = memScoped { VarBoolFromR8(dblIn, pboolOut?.getPointer(this)) }

fun VarBoolFromDate(dateIn: Double, pboolOut: CPointer<*>?): Int = proc(procs, 174, "OLEAUT32.dll", "VarBoolFromDate").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dateIn, address(pboolOut))

fun VarBoolFromDate(dateIn: Double, pboolOut: CValuesRef<*>?): Int = memScoped { VarBoolFromDate(dateIn, pboolOut?.getPointer(this)) }

fun VarBoolFromCy(cyIn: CValue<windows.win32.system.com.CY>, pboolOut: CPointer<*>?): Int = memScoped { proc(procs, 175, "OLEAUT32.dll", "VarBoolFromCy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(pboolOut)) }

fun VarBoolFromCy(cyIn: CValue<windows.win32.system.com.CY>, pboolOut: CValuesRef<*>?): Int = memScoped { VarBoolFromCy(cyIn, pboolOut?.getPointer(this)) }

fun VarBoolFromStr(strIn: CPointer<*>?, lcid: UInt, dwFlags: UInt, pboolOut: CPointer<*>?): Int = proc(procs, 176, "OLEAUT32.dll", "VarBoolFromStr").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(strIn), lcid.toInt(), dwFlags.toInt(), address(pboolOut))

fun VarBoolFromStr(strIn: CValuesRef<*>?, lcid: UInt, dwFlags: UInt, pboolOut: CValuesRef<*>?): Int = memScoped { VarBoolFromStr(strIn?.getPointer(this), lcid, dwFlags, pboolOut?.getPointer(this)) }

fun VarBoolFromDisp(pdispIn: CPointer<*>?, lcid: UInt, pboolOut: CPointer<*>?): Int = proc(procs, 177, "OLEAUT32.dll", "VarBoolFromDisp").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pdispIn), lcid.toInt(), address(pboolOut))

fun VarBoolFromDisp(pdispIn: CValuesRef<*>?, lcid: UInt, pboolOut: CValuesRef<*>?): Int = memScoped { VarBoolFromDisp(pdispIn?.getPointer(this), lcid, pboolOut?.getPointer(this)) }

fun VarBoolFromI1(cIn: Byte, pboolOut: CPointer<*>?): Int = proc(procs, 178, "OLEAUT32.dll", "VarBoolFromI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(cIn.toInt(), address(pboolOut))

fun VarBoolFromI1(cIn: Byte, pboolOut: CValuesRef<*>?): Int = memScoped { VarBoolFromI1(cIn, pboolOut?.getPointer(this)) }

fun VarBoolFromUI2(uiIn: UShort, pboolOut: CPointer<*>?): Int = proc(procs, 179, "OLEAUT32.dll", "VarBoolFromUI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiIn.toInt(), address(pboolOut))

fun VarBoolFromUI2(uiIn: UShort, pboolOut: CValuesRef<*>?): Int = memScoped { VarBoolFromUI2(uiIn, pboolOut?.getPointer(this)) }

fun VarBoolFromUI4(ulIn: UInt, pboolOut: CPointer<*>?): Int = proc(procs, 180, "OLEAUT32.dll", "VarBoolFromUI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ulIn.toInt(), address(pboolOut))

fun VarBoolFromUI4(ulIn: UInt, pboolOut: CValuesRef<*>?): Int = memScoped { VarBoolFromUI4(ulIn, pboolOut?.getPointer(this)) }

fun VarBoolFromUI8(i64In: ULong, pboolOut: CPointer<*>?): Int = proc(procs, 181, "OLEAUT32.dll", "VarBoolFromUI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(i64In.toLong(), address(pboolOut))

fun VarBoolFromUI8(i64In: ULong, pboolOut: CValuesRef<*>?): Int = memScoped { VarBoolFromUI8(i64In, pboolOut?.getPointer(this)) }

fun VarBoolFromDec(pdecIn: CPointer<*>?, pboolOut: CPointer<*>?): Int = proc(procs, 182, "OLEAUT32.dll", "VarBoolFromDec").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdecIn), address(pboolOut))

fun VarBoolFromDec(pdecIn: CValuesRef<*>?, pboolOut: CValuesRef<*>?): Int = memScoped { VarBoolFromDec(pdecIn?.getPointer(this), pboolOut?.getPointer(this)) }

fun VarI1FromUI1(bIn: UByte, pcOut: CPointer<*>?): Int = proc(procs, 183, "OLEAUT32.dll", "VarI1FromUI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(bIn.toInt(), address(pcOut))

fun VarI1FromUI1(bIn: UByte, pcOut: CValuesRef<*>?): Int = memScoped { VarI1FromUI1(bIn, pcOut?.getPointer(this)) }

fun VarI1FromI2(uiIn: Short, pcOut: CPointer<*>?): Int = proc(procs, 184, "OLEAUT32.dll", "VarI1FromI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiIn.toInt(), address(pcOut))

fun VarI1FromI2(uiIn: Short, pcOut: CValuesRef<*>?): Int = memScoped { VarI1FromI2(uiIn, pcOut?.getPointer(this)) }

fun VarI1FromI4(lIn: Int, pcOut: CPointer<*>?): Int = proc(procs, 185, "OLEAUT32.dll", "VarI1FromI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(lIn, address(pcOut))

fun VarI1FromI4(lIn: Int, pcOut: CValuesRef<*>?): Int = memScoped { VarI1FromI4(lIn, pcOut?.getPointer(this)) }

fun VarI1FromI8(i64In: Long, pcOut: CPointer<*>?): Int = proc(procs, 186, "OLEAUT32.dll", "VarI1FromI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(i64In, address(pcOut))

fun VarI1FromI8(i64In: Long, pcOut: CValuesRef<*>?): Int = memScoped { VarI1FromI8(i64In, pcOut?.getPointer(this)) }

fun VarI1FromR4(fltIn: Float, pcOut: CPointer<*>?): Int = proc(procs, 187, "OLEAUT32.dll", "VarI1FromR4").toCPointer<CFunction<(Float, Long) -> Int>>()!!(fltIn, address(pcOut))

fun VarI1FromR4(fltIn: Float, pcOut: CValuesRef<*>?): Int = memScoped { VarI1FromR4(fltIn, pcOut?.getPointer(this)) }

fun VarI1FromR8(dblIn: Double, pcOut: CPointer<*>?): Int = proc(procs, 188, "OLEAUT32.dll", "VarI1FromR8").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dblIn, address(pcOut))

fun VarI1FromR8(dblIn: Double, pcOut: CValuesRef<*>?): Int = memScoped { VarI1FromR8(dblIn, pcOut?.getPointer(this)) }

fun VarI1FromDate(dateIn: Double, pcOut: CPointer<*>?): Int = proc(procs, 189, "OLEAUT32.dll", "VarI1FromDate").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dateIn, address(pcOut))

fun VarI1FromDate(dateIn: Double, pcOut: CValuesRef<*>?): Int = memScoped { VarI1FromDate(dateIn, pcOut?.getPointer(this)) }

fun VarI1FromCy(cyIn: CValue<windows.win32.system.com.CY>, pcOut: CPointer<*>?): Int = memScoped { proc(procs, 190, "OLEAUT32.dll", "VarI1FromCy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(pcOut)) }

fun VarI1FromCy(cyIn: CValue<windows.win32.system.com.CY>, pcOut: CValuesRef<*>?): Int = memScoped { VarI1FromCy(cyIn, pcOut?.getPointer(this)) }

fun VarI1FromStr(strIn: CPointer<*>?, lcid: UInt, dwFlags: UInt, pcOut: CPointer<*>?): Int = proc(procs, 191, "OLEAUT32.dll", "VarI1FromStr").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(strIn), lcid.toInt(), dwFlags.toInt(), address(pcOut))

fun VarI1FromStr(strIn: CValuesRef<*>?, lcid: UInt, dwFlags: UInt, pcOut: CValuesRef<*>?): Int = memScoped { VarI1FromStr(strIn?.getPointer(this), lcid, dwFlags, pcOut?.getPointer(this)) }

fun VarI1FromDisp(pdispIn: CPointer<*>?, lcid: UInt, pcOut: CPointer<*>?): Int = proc(procs, 192, "OLEAUT32.dll", "VarI1FromDisp").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pdispIn), lcid.toInt(), address(pcOut))

fun VarI1FromDisp(pdispIn: CValuesRef<*>?, lcid: UInt, pcOut: CValuesRef<*>?): Int = memScoped { VarI1FromDisp(pdispIn?.getPointer(this), lcid, pcOut?.getPointer(this)) }

fun VarI1FromBool(boolIn: Short, pcOut: CPointer<*>?): Int = proc(procs, 193, "OLEAUT32.dll", "VarI1FromBool").toCPointer<CFunction<(Int, Long) -> Int>>()!!(boolIn.toInt(), address(pcOut))

fun VarI1FromBool(boolIn: Short, pcOut: CValuesRef<*>?): Int = memScoped { VarI1FromBool(boolIn, pcOut?.getPointer(this)) }

fun VarI1FromUI2(uiIn: UShort, pcOut: CPointer<*>?): Int = proc(procs, 194, "OLEAUT32.dll", "VarI1FromUI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiIn.toInt(), address(pcOut))

fun VarI1FromUI2(uiIn: UShort, pcOut: CValuesRef<*>?): Int = memScoped { VarI1FromUI2(uiIn, pcOut?.getPointer(this)) }

fun VarI1FromUI4(ulIn: UInt, pcOut: CPointer<*>?): Int = proc(procs, 195, "OLEAUT32.dll", "VarI1FromUI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ulIn.toInt(), address(pcOut))

fun VarI1FromUI4(ulIn: UInt, pcOut: CValuesRef<*>?): Int = memScoped { VarI1FromUI4(ulIn, pcOut?.getPointer(this)) }

fun VarI1FromUI8(i64In: ULong, pcOut: CPointer<*>?): Int = proc(procs, 196, "OLEAUT32.dll", "VarI1FromUI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(i64In.toLong(), address(pcOut))

fun VarI1FromUI8(i64In: ULong, pcOut: CValuesRef<*>?): Int = memScoped { VarI1FromUI8(i64In, pcOut?.getPointer(this)) }

fun VarI1FromDec(pdecIn: CPointer<*>?, pcOut: CPointer<*>?): Int = proc(procs, 197, "OLEAUT32.dll", "VarI1FromDec").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdecIn), address(pcOut))

fun VarI1FromDec(pdecIn: CValuesRef<*>?, pcOut: CValuesRef<*>?): Int = memScoped { VarI1FromDec(pdecIn?.getPointer(this), pcOut?.getPointer(this)) }

fun VarUI2FromUI1(bIn: UByte, puiOut: CPointer<*>?): Int = proc(procs, 198, "OLEAUT32.dll", "VarUI2FromUI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(bIn.toInt(), address(puiOut))

fun VarUI2FromUI1(bIn: UByte, puiOut: CValuesRef<*>?): Int = memScoped { VarUI2FromUI1(bIn, puiOut?.getPointer(this)) }

fun VarUI2FromI2(uiIn: Short, puiOut: CPointer<*>?): Int = proc(procs, 199, "OLEAUT32.dll", "VarUI2FromI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiIn.toInt(), address(puiOut))

fun VarUI2FromI2(uiIn: Short, puiOut: CValuesRef<*>?): Int = memScoped { VarUI2FromI2(uiIn, puiOut?.getPointer(this)) }

fun VarUI2FromI4(lIn: Int, puiOut: CPointer<*>?): Int = proc(procs, 200, "OLEAUT32.dll", "VarUI2FromI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(lIn, address(puiOut))

fun VarUI2FromI4(lIn: Int, puiOut: CValuesRef<*>?): Int = memScoped { VarUI2FromI4(lIn, puiOut?.getPointer(this)) }

fun VarUI2FromI8(i64In: Long, puiOut: CPointer<*>?): Int = proc(procs, 201, "OLEAUT32.dll", "VarUI2FromI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(i64In, address(puiOut))

fun VarUI2FromI8(i64In: Long, puiOut: CValuesRef<*>?): Int = memScoped { VarUI2FromI8(i64In, puiOut?.getPointer(this)) }

fun VarUI2FromR4(fltIn: Float, puiOut: CPointer<*>?): Int = proc(procs, 202, "OLEAUT32.dll", "VarUI2FromR4").toCPointer<CFunction<(Float, Long) -> Int>>()!!(fltIn, address(puiOut))

fun VarUI2FromR4(fltIn: Float, puiOut: CValuesRef<*>?): Int = memScoped { VarUI2FromR4(fltIn, puiOut?.getPointer(this)) }

fun VarUI2FromR8(dblIn: Double, puiOut: CPointer<*>?): Int = proc(procs, 203, "OLEAUT32.dll", "VarUI2FromR8").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dblIn, address(puiOut))

fun VarUI2FromR8(dblIn: Double, puiOut: CValuesRef<*>?): Int = memScoped { VarUI2FromR8(dblIn, puiOut?.getPointer(this)) }

fun VarUI2FromDate(dateIn: Double, puiOut: CPointer<*>?): Int = proc(procs, 204, "OLEAUT32.dll", "VarUI2FromDate").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dateIn, address(puiOut))

fun VarUI2FromDate(dateIn: Double, puiOut: CValuesRef<*>?): Int = memScoped { VarUI2FromDate(dateIn, puiOut?.getPointer(this)) }

fun VarUI2FromCy(cyIn: CValue<windows.win32.system.com.CY>, puiOut: CPointer<*>?): Int = memScoped { proc(procs, 205, "OLEAUT32.dll", "VarUI2FromCy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(puiOut)) }

fun VarUI2FromCy(cyIn: CValue<windows.win32.system.com.CY>, puiOut: CValuesRef<*>?): Int = memScoped { VarUI2FromCy(cyIn, puiOut?.getPointer(this)) }

fun VarUI2FromStr(strIn: CPointer<*>?, lcid: UInt, dwFlags: UInt, puiOut: CPointer<*>?): Int = proc(procs, 206, "OLEAUT32.dll", "VarUI2FromStr").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(strIn), lcid.toInt(), dwFlags.toInt(), address(puiOut))

fun VarUI2FromStr(strIn: CValuesRef<*>?, lcid: UInt, dwFlags: UInt, puiOut: CValuesRef<*>?): Int = memScoped { VarUI2FromStr(strIn?.getPointer(this), lcid, dwFlags, puiOut?.getPointer(this)) }

fun VarUI2FromDisp(pdispIn: CPointer<*>?, lcid: UInt, puiOut: CPointer<*>?): Int = proc(procs, 207, "OLEAUT32.dll", "VarUI2FromDisp").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pdispIn), lcid.toInt(), address(puiOut))

fun VarUI2FromDisp(pdispIn: CValuesRef<*>?, lcid: UInt, puiOut: CValuesRef<*>?): Int = memScoped { VarUI2FromDisp(pdispIn?.getPointer(this), lcid, puiOut?.getPointer(this)) }

fun VarUI2FromBool(boolIn: Short, puiOut: CPointer<*>?): Int = proc(procs, 208, "OLEAUT32.dll", "VarUI2FromBool").toCPointer<CFunction<(Int, Long) -> Int>>()!!(boolIn.toInt(), address(puiOut))

fun VarUI2FromBool(boolIn: Short, puiOut: CValuesRef<*>?): Int = memScoped { VarUI2FromBool(boolIn, puiOut?.getPointer(this)) }

fun VarUI2FromI1(cIn: Byte, puiOut: CPointer<*>?): Int = proc(procs, 209, "OLEAUT32.dll", "VarUI2FromI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(cIn.toInt(), address(puiOut))

fun VarUI2FromI1(cIn: Byte, puiOut: CValuesRef<*>?): Int = memScoped { VarUI2FromI1(cIn, puiOut?.getPointer(this)) }

fun VarUI2FromUI4(ulIn: UInt, puiOut: CPointer<*>?): Int = proc(procs, 210, "OLEAUT32.dll", "VarUI2FromUI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ulIn.toInt(), address(puiOut))

fun VarUI2FromUI4(ulIn: UInt, puiOut: CValuesRef<*>?): Int = memScoped { VarUI2FromUI4(ulIn, puiOut?.getPointer(this)) }

fun VarUI2FromUI8(i64In: ULong, puiOut: CPointer<*>?): Int = proc(procs, 211, "OLEAUT32.dll", "VarUI2FromUI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(i64In.toLong(), address(puiOut))

fun VarUI2FromUI8(i64In: ULong, puiOut: CValuesRef<*>?): Int = memScoped { VarUI2FromUI8(i64In, puiOut?.getPointer(this)) }

fun VarUI2FromDec(pdecIn: CPointer<*>?, puiOut: CPointer<*>?): Int = proc(procs, 212, "OLEAUT32.dll", "VarUI2FromDec").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdecIn), address(puiOut))

fun VarUI2FromDec(pdecIn: CValuesRef<*>?, puiOut: CValuesRef<*>?): Int = memScoped { VarUI2FromDec(pdecIn?.getPointer(this), puiOut?.getPointer(this)) }

fun VarUI4FromUI1(bIn: UByte, pulOut: CPointer<*>?): Int = proc(procs, 213, "OLEAUT32.dll", "VarUI4FromUI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(bIn.toInt(), address(pulOut))

fun VarUI4FromUI1(bIn: UByte, pulOut: CValuesRef<*>?): Int = memScoped { VarUI4FromUI1(bIn, pulOut?.getPointer(this)) }

fun VarUI4FromI2(uiIn: Short, pulOut: CPointer<*>?): Int = proc(procs, 214, "OLEAUT32.dll", "VarUI4FromI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiIn.toInt(), address(pulOut))

fun VarUI4FromI2(uiIn: Short, pulOut: CValuesRef<*>?): Int = memScoped { VarUI4FromI2(uiIn, pulOut?.getPointer(this)) }

fun VarUI4FromI4(lIn: Int, pulOut: CPointer<*>?): Int = proc(procs, 215, "OLEAUT32.dll", "VarUI4FromI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(lIn, address(pulOut))

fun VarUI4FromI4(lIn: Int, pulOut: CValuesRef<*>?): Int = memScoped { VarUI4FromI4(lIn, pulOut?.getPointer(this)) }

fun VarUI4FromI8(i64In: Long, plOut: CPointer<*>?): Int = proc(procs, 216, "OLEAUT32.dll", "VarUI4FromI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(i64In, address(plOut))

fun VarUI4FromI8(i64In: Long, plOut: CValuesRef<*>?): Int = memScoped { VarUI4FromI8(i64In, plOut?.getPointer(this)) }

fun VarUI4FromR4(fltIn: Float, pulOut: CPointer<*>?): Int = proc(procs, 217, "OLEAUT32.dll", "VarUI4FromR4").toCPointer<CFunction<(Float, Long) -> Int>>()!!(fltIn, address(pulOut))

fun VarUI4FromR4(fltIn: Float, pulOut: CValuesRef<*>?): Int = memScoped { VarUI4FromR4(fltIn, pulOut?.getPointer(this)) }

fun VarUI4FromR8(dblIn: Double, pulOut: CPointer<*>?): Int = proc(procs, 218, "OLEAUT32.dll", "VarUI4FromR8").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dblIn, address(pulOut))

fun VarUI4FromR8(dblIn: Double, pulOut: CValuesRef<*>?): Int = memScoped { VarUI4FromR8(dblIn, pulOut?.getPointer(this)) }

fun VarUI4FromDate(dateIn: Double, pulOut: CPointer<*>?): Int = proc(procs, 219, "OLEAUT32.dll", "VarUI4FromDate").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dateIn, address(pulOut))

fun VarUI4FromDate(dateIn: Double, pulOut: CValuesRef<*>?): Int = memScoped { VarUI4FromDate(dateIn, pulOut?.getPointer(this)) }

fun VarUI4FromCy(cyIn: CValue<windows.win32.system.com.CY>, pulOut: CPointer<*>?): Int = memScoped { proc(procs, 220, "OLEAUT32.dll", "VarUI4FromCy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(pulOut)) }

fun VarUI4FromCy(cyIn: CValue<windows.win32.system.com.CY>, pulOut: CValuesRef<*>?): Int = memScoped { VarUI4FromCy(cyIn, pulOut?.getPointer(this)) }

fun VarUI4FromStr(strIn: CPointer<*>?, lcid: UInt, dwFlags: UInt, pulOut: CPointer<*>?): Int = proc(procs, 221, "OLEAUT32.dll", "VarUI4FromStr").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(strIn), lcid.toInt(), dwFlags.toInt(), address(pulOut))

fun VarUI4FromStr(strIn: CValuesRef<*>?, lcid: UInt, dwFlags: UInt, pulOut: CValuesRef<*>?): Int = memScoped { VarUI4FromStr(strIn?.getPointer(this), lcid, dwFlags, pulOut?.getPointer(this)) }

fun VarUI4FromDisp(pdispIn: CPointer<*>?, lcid: UInt, pulOut: CPointer<*>?): Int = proc(procs, 222, "OLEAUT32.dll", "VarUI4FromDisp").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pdispIn), lcid.toInt(), address(pulOut))

fun VarUI4FromDisp(pdispIn: CValuesRef<*>?, lcid: UInt, pulOut: CValuesRef<*>?): Int = memScoped { VarUI4FromDisp(pdispIn?.getPointer(this), lcid, pulOut?.getPointer(this)) }

fun VarUI4FromBool(boolIn: Short, pulOut: CPointer<*>?): Int = proc(procs, 223, "OLEAUT32.dll", "VarUI4FromBool").toCPointer<CFunction<(Int, Long) -> Int>>()!!(boolIn.toInt(), address(pulOut))

fun VarUI4FromBool(boolIn: Short, pulOut: CValuesRef<*>?): Int = memScoped { VarUI4FromBool(boolIn, pulOut?.getPointer(this)) }

fun VarUI4FromI1(cIn: Byte, pulOut: CPointer<*>?): Int = proc(procs, 224, "OLEAUT32.dll", "VarUI4FromI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(cIn.toInt(), address(pulOut))

fun VarUI4FromI1(cIn: Byte, pulOut: CValuesRef<*>?): Int = memScoped { VarUI4FromI1(cIn, pulOut?.getPointer(this)) }

fun VarUI4FromUI2(uiIn: UShort, pulOut: CPointer<*>?): Int = proc(procs, 225, "OLEAUT32.dll", "VarUI4FromUI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiIn.toInt(), address(pulOut))

fun VarUI4FromUI2(uiIn: UShort, pulOut: CValuesRef<*>?): Int = memScoped { VarUI4FromUI2(uiIn, pulOut?.getPointer(this)) }

fun VarUI4FromUI8(ui64In: ULong, plOut: CPointer<*>?): Int = proc(procs, 226, "OLEAUT32.dll", "VarUI4FromUI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(ui64In.toLong(), address(plOut))

fun VarUI4FromUI8(ui64In: ULong, plOut: CValuesRef<*>?): Int = memScoped { VarUI4FromUI8(ui64In, plOut?.getPointer(this)) }

fun VarUI4FromDec(pdecIn: CPointer<*>?, pulOut: CPointer<*>?): Int = proc(procs, 227, "OLEAUT32.dll", "VarUI4FromDec").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdecIn), address(pulOut))

fun VarUI4FromDec(pdecIn: CValuesRef<*>?, pulOut: CValuesRef<*>?): Int = memScoped { VarUI4FromDec(pdecIn?.getPointer(this), pulOut?.getPointer(this)) }

fun VarUI8FromUI1(bIn: UByte, pi64Out: CPointer<*>?): Int = proc(procs, 228, "OLEAUT32.dll", "VarUI8FromUI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(bIn.toInt(), address(pi64Out))

fun VarUI8FromUI1(bIn: UByte, pi64Out: CValuesRef<*>?): Int = memScoped { VarUI8FromUI1(bIn, pi64Out?.getPointer(this)) }

fun VarUI8FromI2(sIn: Short, pi64Out: CPointer<*>?): Int = proc(procs, 229, "OLEAUT32.dll", "VarUI8FromI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(sIn.toInt(), address(pi64Out))

fun VarUI8FromI2(sIn: Short, pi64Out: CValuesRef<*>?): Int = memScoped { VarUI8FromI2(sIn, pi64Out?.getPointer(this)) }

fun VarUI8FromI8(ui64In: Long, pi64Out: CPointer<*>?): Int = proc(procs, 230, "OLEAUT32.dll", "VarUI8FromI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(ui64In, address(pi64Out))

fun VarUI8FromI8(ui64In: Long, pi64Out: CValuesRef<*>?): Int = memScoped { VarUI8FromI8(ui64In, pi64Out?.getPointer(this)) }

fun VarUI8FromR4(fltIn: Float, pi64Out: CPointer<*>?): Int = proc(procs, 231, "OLEAUT32.dll", "VarUI8FromR4").toCPointer<CFunction<(Float, Long) -> Int>>()!!(fltIn, address(pi64Out))

fun VarUI8FromR4(fltIn: Float, pi64Out: CValuesRef<*>?): Int = memScoped { VarUI8FromR4(fltIn, pi64Out?.getPointer(this)) }

fun VarUI8FromR8(dblIn: Double, pi64Out: CPointer<*>?): Int = proc(procs, 232, "OLEAUT32.dll", "VarUI8FromR8").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dblIn, address(pi64Out))

fun VarUI8FromR8(dblIn: Double, pi64Out: CValuesRef<*>?): Int = memScoped { VarUI8FromR8(dblIn, pi64Out?.getPointer(this)) }

fun VarUI8FromCy(cyIn: CValue<windows.win32.system.com.CY>, pi64Out: CPointer<*>?): Int = memScoped { proc(procs, 233, "OLEAUT32.dll", "VarUI8FromCy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(pi64Out)) }

fun VarUI8FromCy(cyIn: CValue<windows.win32.system.com.CY>, pi64Out: CValuesRef<*>?): Int = memScoped { VarUI8FromCy(cyIn, pi64Out?.getPointer(this)) }

fun VarUI8FromDate(dateIn: Double, pi64Out: CPointer<*>?): Int = proc(procs, 234, "OLEAUT32.dll", "VarUI8FromDate").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dateIn, address(pi64Out))

fun VarUI8FromDate(dateIn: Double, pi64Out: CValuesRef<*>?): Int = memScoped { VarUI8FromDate(dateIn, pi64Out?.getPointer(this)) }

fun VarUI8FromStr(strIn: CPointer<*>?, lcid: UInt, dwFlags: UInt, pi64Out: CPointer<*>?): Int = proc(procs, 235, "OLEAUT32.dll", "VarUI8FromStr").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(strIn), lcid.toInt(), dwFlags.toInt(), address(pi64Out))

fun VarUI8FromStr(strIn: CValuesRef<*>?, lcid: UInt, dwFlags: UInt, pi64Out: CValuesRef<*>?): Int = memScoped { VarUI8FromStr(strIn?.getPointer(this), lcid, dwFlags, pi64Out?.getPointer(this)) }

fun VarUI8FromDisp(pdispIn: CPointer<*>?, lcid: UInt, pi64Out: CPointer<*>?): Int = proc(procs, 236, "OLEAUT32.dll", "VarUI8FromDisp").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pdispIn), lcid.toInt(), address(pi64Out))

fun VarUI8FromDisp(pdispIn: CValuesRef<*>?, lcid: UInt, pi64Out: CValuesRef<*>?): Int = memScoped { VarUI8FromDisp(pdispIn?.getPointer(this), lcid, pi64Out?.getPointer(this)) }

fun VarUI8FromBool(boolIn: Short, pi64Out: CPointer<*>?): Int = proc(procs, 237, "OLEAUT32.dll", "VarUI8FromBool").toCPointer<CFunction<(Int, Long) -> Int>>()!!(boolIn.toInt(), address(pi64Out))

fun VarUI8FromBool(boolIn: Short, pi64Out: CValuesRef<*>?): Int = memScoped { VarUI8FromBool(boolIn, pi64Out?.getPointer(this)) }

fun VarUI8FromI1(cIn: Byte, pi64Out: CPointer<*>?): Int = proc(procs, 238, "OLEAUT32.dll", "VarUI8FromI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(cIn.toInt(), address(pi64Out))

fun VarUI8FromI1(cIn: Byte, pi64Out: CValuesRef<*>?): Int = memScoped { VarUI8FromI1(cIn, pi64Out?.getPointer(this)) }

fun VarUI8FromUI2(uiIn: UShort, pi64Out: CPointer<*>?): Int = proc(procs, 239, "OLEAUT32.dll", "VarUI8FromUI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiIn.toInt(), address(pi64Out))

fun VarUI8FromUI2(uiIn: UShort, pi64Out: CValuesRef<*>?): Int = memScoped { VarUI8FromUI2(uiIn, pi64Out?.getPointer(this)) }

fun VarUI8FromUI4(ulIn: UInt, pi64Out: CPointer<*>?): Int = proc(procs, 240, "OLEAUT32.dll", "VarUI8FromUI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ulIn.toInt(), address(pi64Out))

fun VarUI8FromUI4(ulIn: UInt, pi64Out: CValuesRef<*>?): Int = memScoped { VarUI8FromUI4(ulIn, pi64Out?.getPointer(this)) }

fun VarUI8FromDec(pdecIn: CPointer<*>?, pi64Out: CPointer<*>?): Int = proc(procs, 241, "OLEAUT32.dll", "VarUI8FromDec").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdecIn), address(pi64Out))

fun VarUI8FromDec(pdecIn: CValuesRef<*>?, pi64Out: CValuesRef<*>?): Int = memScoped { VarUI8FromDec(pdecIn?.getPointer(this), pi64Out?.getPointer(this)) }

fun VarDecFromUI1(bIn: UByte, pdecOut: CPointer<*>?): Int = proc(procs, 242, "OLEAUT32.dll", "VarDecFromUI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(bIn.toInt(), address(pdecOut))

fun VarDecFromUI1(bIn: UByte, pdecOut: CValuesRef<*>?): Int = memScoped { VarDecFromUI1(bIn, pdecOut?.getPointer(this)) }

fun VarDecFromI2(uiIn: Short, pdecOut: CPointer<*>?): Int = proc(procs, 243, "OLEAUT32.dll", "VarDecFromI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiIn.toInt(), address(pdecOut))

fun VarDecFromI2(uiIn: Short, pdecOut: CValuesRef<*>?): Int = memScoped { VarDecFromI2(uiIn, pdecOut?.getPointer(this)) }

fun VarDecFromI4(lIn: Int, pdecOut: CPointer<*>?): Int = proc(procs, 244, "OLEAUT32.dll", "VarDecFromI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(lIn, address(pdecOut))

fun VarDecFromI4(lIn: Int, pdecOut: CValuesRef<*>?): Int = memScoped { VarDecFromI4(lIn, pdecOut?.getPointer(this)) }

fun VarDecFromI8(i64In: Long, pdecOut: CPointer<*>?): Int = proc(procs, 245, "OLEAUT32.dll", "VarDecFromI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(i64In, address(pdecOut))

fun VarDecFromI8(i64In: Long, pdecOut: CValuesRef<*>?): Int = memScoped { VarDecFromI8(i64In, pdecOut?.getPointer(this)) }

fun VarDecFromR4(fltIn: Float, pdecOut: CPointer<*>?): Int = proc(procs, 246, "OLEAUT32.dll", "VarDecFromR4").toCPointer<CFunction<(Float, Long) -> Int>>()!!(fltIn, address(pdecOut))

fun VarDecFromR4(fltIn: Float, pdecOut: CValuesRef<*>?): Int = memScoped { VarDecFromR4(fltIn, pdecOut?.getPointer(this)) }

fun VarDecFromR8(dblIn: Double, pdecOut: CPointer<*>?): Int = proc(procs, 247, "OLEAUT32.dll", "VarDecFromR8").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dblIn, address(pdecOut))

fun VarDecFromR8(dblIn: Double, pdecOut: CValuesRef<*>?): Int = memScoped { VarDecFromR8(dblIn, pdecOut?.getPointer(this)) }

fun VarDecFromDate(dateIn: Double, pdecOut: CPointer<*>?): Int = proc(procs, 248, "OLEAUT32.dll", "VarDecFromDate").toCPointer<CFunction<(Double, Long) -> Int>>()!!(dateIn, address(pdecOut))

fun VarDecFromDate(dateIn: Double, pdecOut: CValuesRef<*>?): Int = memScoped { VarDecFromDate(dateIn, pdecOut?.getPointer(this)) }

fun VarDecFromCy(cyIn: CValue<windows.win32.system.com.CY>, pdecOut: CPointer<*>?): Int = memScoped { proc(procs, 249, "OLEAUT32.dll", "VarDecFromCy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(pdecOut)) }

fun VarDecFromCy(cyIn: CValue<windows.win32.system.com.CY>, pdecOut: CValuesRef<*>?): Int = memScoped { VarDecFromCy(cyIn, pdecOut?.getPointer(this)) }

fun VarDecFromStr(strIn: CPointer<*>?, lcid: UInt, dwFlags: UInt, pdecOut: CPointer<*>?): Int = proc(procs, 250, "OLEAUT32.dll", "VarDecFromStr").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(strIn), lcid.toInt(), dwFlags.toInt(), address(pdecOut))

fun VarDecFromStr(strIn: CValuesRef<*>?, lcid: UInt, dwFlags: UInt, pdecOut: CValuesRef<*>?): Int = memScoped { VarDecFromStr(strIn?.getPointer(this), lcid, dwFlags, pdecOut?.getPointer(this)) }

fun VarDecFromDisp(pdispIn: CPointer<*>?, lcid: UInt, pdecOut: CPointer<*>?): Int = proc(procs, 251, "OLEAUT32.dll", "VarDecFromDisp").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pdispIn), lcid.toInt(), address(pdecOut))

fun VarDecFromDisp(pdispIn: CValuesRef<*>?, lcid: UInt, pdecOut: CValuesRef<*>?): Int = memScoped { VarDecFromDisp(pdispIn?.getPointer(this), lcid, pdecOut?.getPointer(this)) }

fun VarDecFromBool(boolIn: Short, pdecOut: CPointer<*>?): Int = proc(procs, 252, "OLEAUT32.dll", "VarDecFromBool").toCPointer<CFunction<(Int, Long) -> Int>>()!!(boolIn.toInt(), address(pdecOut))

fun VarDecFromBool(boolIn: Short, pdecOut: CValuesRef<*>?): Int = memScoped { VarDecFromBool(boolIn, pdecOut?.getPointer(this)) }

fun VarDecFromI1(cIn: Byte, pdecOut: CPointer<*>?): Int = proc(procs, 253, "OLEAUT32.dll", "VarDecFromI1").toCPointer<CFunction<(Int, Long) -> Int>>()!!(cIn.toInt(), address(pdecOut))

fun VarDecFromI1(cIn: Byte, pdecOut: CValuesRef<*>?): Int = memScoped { VarDecFromI1(cIn, pdecOut?.getPointer(this)) }

fun VarDecFromUI2(uiIn: UShort, pdecOut: CPointer<*>?): Int = proc(procs, 254, "OLEAUT32.dll", "VarDecFromUI2").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiIn.toInt(), address(pdecOut))

fun VarDecFromUI2(uiIn: UShort, pdecOut: CValuesRef<*>?): Int = memScoped { VarDecFromUI2(uiIn, pdecOut?.getPointer(this)) }

fun VarDecFromUI4(ulIn: UInt, pdecOut: CPointer<*>?): Int = proc(procs, 255, "OLEAUT32.dll", "VarDecFromUI4").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ulIn.toInt(), address(pdecOut))

fun VarDecFromUI4(ulIn: UInt, pdecOut: CValuesRef<*>?): Int = memScoped { VarDecFromUI4(ulIn, pdecOut?.getPointer(this)) }

fun VarDecFromUI8(ui64In: ULong, pdecOut: CPointer<*>?): Int = proc(procs, 256, "OLEAUT32.dll", "VarDecFromUI8").toCPointer<CFunction<(Long, Long) -> Int>>()!!(ui64In.toLong(), address(pdecOut))

fun VarDecFromUI8(ui64In: ULong, pdecOut: CValuesRef<*>?): Int = memScoped { VarDecFromUI8(ui64In, pdecOut?.getPointer(this)) }

fun VarParseNumFromStr(strIn: CPointer<*>?, lcid: UInt, dwFlags: UInt, pnumprs: CPointer<*>?, rgbDig: CPointer<*>?): Int = proc(procs, 257, "OLEAUT32.dll", "VarParseNumFromStr").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(strIn), lcid.toInt(), dwFlags.toInt(), address(pnumprs), address(rgbDig))

fun VarParseNumFromStr(strIn: CValuesRef<*>?, lcid: UInt, dwFlags: UInt, pnumprs: CValuesRef<*>?, rgbDig: CValuesRef<*>?): Int = memScoped { VarParseNumFromStr(strIn?.getPointer(this), lcid, dwFlags, pnumprs?.getPointer(this), rgbDig?.getPointer(this)) }

fun VarNumFromParseNum(pnumprs: CPointer<*>?, rgbDig: CPointer<*>?, dwVtBits: UInt, pvar: CPointer<*>?): Int = proc(procs, 258, "OLEAUT32.dll", "VarNumFromParseNum").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pnumprs), address(rgbDig), dwVtBits.toInt(), address(pvar))

fun VarNumFromParseNum(pnumprs: CValuesRef<*>?, rgbDig: CValuesRef<*>?, dwVtBits: UInt, pvar: CValuesRef<*>?): Int = memScoped { VarNumFromParseNum(pnumprs?.getPointer(this), rgbDig?.getPointer(this), dwVtBits, pvar?.getPointer(this)) }

fun VarAdd(pvarLeft: CPointer<*>?, pvarRight: CPointer<*>?, pvarResult: CPointer<*>?): Int = proc(procs, 259, "OLEAUT32.dll", "VarAdd").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pvarLeft), address(pvarRight), address(pvarResult))

fun VarAdd(pvarLeft: CValuesRef<*>?, pvarRight: CValuesRef<*>?, pvarResult: CValuesRef<*>?): Int = memScoped { VarAdd(pvarLeft?.getPointer(this), pvarRight?.getPointer(this), pvarResult?.getPointer(this)) }

fun VarAnd(pvarLeft: CPointer<*>?, pvarRight: CPointer<*>?, pvarResult: CPointer<*>?): Int = proc(procs, 260, "OLEAUT32.dll", "VarAnd").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pvarLeft), address(pvarRight), address(pvarResult))

fun VarAnd(pvarLeft: CValuesRef<*>?, pvarRight: CValuesRef<*>?, pvarResult: CValuesRef<*>?): Int = memScoped { VarAnd(pvarLeft?.getPointer(this), pvarRight?.getPointer(this), pvarResult?.getPointer(this)) }

fun VarCat(pvarLeft: CPointer<*>?, pvarRight: CPointer<*>?, pvarResult: CPointer<*>?): Int = proc(procs, 261, "OLEAUT32.dll", "VarCat").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pvarLeft), address(pvarRight), address(pvarResult))

fun VarCat(pvarLeft: CValuesRef<*>?, pvarRight: CValuesRef<*>?, pvarResult: CValuesRef<*>?): Int = memScoped { VarCat(pvarLeft?.getPointer(this), pvarRight?.getPointer(this), pvarResult?.getPointer(this)) }

fun VarDiv(pvarLeft: CPointer<*>?, pvarRight: CPointer<*>?, pvarResult: CPointer<*>?): Int = proc(procs, 262, "OLEAUT32.dll", "VarDiv").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pvarLeft), address(pvarRight), address(pvarResult))

fun VarDiv(pvarLeft: CValuesRef<*>?, pvarRight: CValuesRef<*>?, pvarResult: CValuesRef<*>?): Int = memScoped { VarDiv(pvarLeft?.getPointer(this), pvarRight?.getPointer(this), pvarResult?.getPointer(this)) }

fun VarEqv(pvarLeft: CPointer<*>?, pvarRight: CPointer<*>?, pvarResult: CPointer<*>?): Int = proc(procs, 263, "OLEAUT32.dll", "VarEqv").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pvarLeft), address(pvarRight), address(pvarResult))

fun VarEqv(pvarLeft: CValuesRef<*>?, pvarRight: CValuesRef<*>?, pvarResult: CValuesRef<*>?): Int = memScoped { VarEqv(pvarLeft?.getPointer(this), pvarRight?.getPointer(this), pvarResult?.getPointer(this)) }

fun VarIdiv(pvarLeft: CPointer<*>?, pvarRight: CPointer<*>?, pvarResult: CPointer<*>?): Int = proc(procs, 264, "OLEAUT32.dll", "VarIdiv").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pvarLeft), address(pvarRight), address(pvarResult))

fun VarIdiv(pvarLeft: CValuesRef<*>?, pvarRight: CValuesRef<*>?, pvarResult: CValuesRef<*>?): Int = memScoped { VarIdiv(pvarLeft?.getPointer(this), pvarRight?.getPointer(this), pvarResult?.getPointer(this)) }

fun VarImp(pvarLeft: CPointer<*>?, pvarRight: CPointer<*>?, pvarResult: CPointer<*>?): Int = proc(procs, 265, "OLEAUT32.dll", "VarImp").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pvarLeft), address(pvarRight), address(pvarResult))

fun VarImp(pvarLeft: CValuesRef<*>?, pvarRight: CValuesRef<*>?, pvarResult: CValuesRef<*>?): Int = memScoped { VarImp(pvarLeft?.getPointer(this), pvarRight?.getPointer(this), pvarResult?.getPointer(this)) }

fun VarMod(pvarLeft: CPointer<*>?, pvarRight: CPointer<*>?, pvarResult: CPointer<*>?): Int = proc(procs, 266, "OLEAUT32.dll", "VarMod").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pvarLeft), address(pvarRight), address(pvarResult))

fun VarMod(pvarLeft: CValuesRef<*>?, pvarRight: CValuesRef<*>?, pvarResult: CValuesRef<*>?): Int = memScoped { VarMod(pvarLeft?.getPointer(this), pvarRight?.getPointer(this), pvarResult?.getPointer(this)) }

fun VarMul(pvarLeft: CPointer<*>?, pvarRight: CPointer<*>?, pvarResult: CPointer<*>?): Int = proc(procs, 267, "OLEAUT32.dll", "VarMul").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pvarLeft), address(pvarRight), address(pvarResult))

fun VarMul(pvarLeft: CValuesRef<*>?, pvarRight: CValuesRef<*>?, pvarResult: CValuesRef<*>?): Int = memScoped { VarMul(pvarLeft?.getPointer(this), pvarRight?.getPointer(this), pvarResult?.getPointer(this)) }

fun VarOr(pvarLeft: CPointer<*>?, pvarRight: CPointer<*>?, pvarResult: CPointer<*>?): Int = proc(procs, 268, "OLEAUT32.dll", "VarOr").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pvarLeft), address(pvarRight), address(pvarResult))

fun VarOr(pvarLeft: CValuesRef<*>?, pvarRight: CValuesRef<*>?, pvarResult: CValuesRef<*>?): Int = memScoped { VarOr(pvarLeft?.getPointer(this), pvarRight?.getPointer(this), pvarResult?.getPointer(this)) }

fun VarPow(pvarLeft: CPointer<*>?, pvarRight: CPointer<*>?, pvarResult: CPointer<*>?): Int = proc(procs, 269, "OLEAUT32.dll", "VarPow").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pvarLeft), address(pvarRight), address(pvarResult))

fun VarPow(pvarLeft: CValuesRef<*>?, pvarRight: CValuesRef<*>?, pvarResult: CValuesRef<*>?): Int = memScoped { VarPow(pvarLeft?.getPointer(this), pvarRight?.getPointer(this), pvarResult?.getPointer(this)) }

fun VarSub(pvarLeft: CPointer<*>?, pvarRight: CPointer<*>?, pvarResult: CPointer<*>?): Int = proc(procs, 270, "OLEAUT32.dll", "VarSub").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pvarLeft), address(pvarRight), address(pvarResult))

fun VarSub(pvarLeft: CValuesRef<*>?, pvarRight: CValuesRef<*>?, pvarResult: CValuesRef<*>?): Int = memScoped { VarSub(pvarLeft?.getPointer(this), pvarRight?.getPointer(this), pvarResult?.getPointer(this)) }

fun VarXor(pvarLeft: CPointer<*>?, pvarRight: CPointer<*>?, pvarResult: CPointer<*>?): Int = proc(procs, 271, "OLEAUT32.dll", "VarXor").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pvarLeft), address(pvarRight), address(pvarResult))

fun VarXor(pvarLeft: CValuesRef<*>?, pvarRight: CValuesRef<*>?, pvarResult: CValuesRef<*>?): Int = memScoped { VarXor(pvarLeft?.getPointer(this), pvarRight?.getPointer(this), pvarResult?.getPointer(this)) }

fun VarAbs(pvarIn: CPointer<*>?, pvarResult: CPointer<*>?): Int = proc(procs, 272, "OLEAUT32.dll", "VarAbs").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pvarIn), address(pvarResult))

fun VarAbs(pvarIn: CValuesRef<*>?, pvarResult: CValuesRef<*>?): Int = memScoped { VarAbs(pvarIn?.getPointer(this), pvarResult?.getPointer(this)) }

fun VarFix(pvarIn: CPointer<*>?, pvarResult: CPointer<*>?): Int = proc(procs, 273, "OLEAUT32.dll", "VarFix").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pvarIn), address(pvarResult))

fun VarFix(pvarIn: CValuesRef<*>?, pvarResult: CValuesRef<*>?): Int = memScoped { VarFix(pvarIn?.getPointer(this), pvarResult?.getPointer(this)) }

fun VarInt(pvarIn: CPointer<*>?, pvarResult: CPointer<*>?): Int = proc(procs, 274, "OLEAUT32.dll", "VarInt").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pvarIn), address(pvarResult))

fun VarInt(pvarIn: CValuesRef<*>?, pvarResult: CValuesRef<*>?): Int = memScoped { VarInt(pvarIn?.getPointer(this), pvarResult?.getPointer(this)) }

fun VarNeg(pvarIn: CPointer<*>?, pvarResult: CPointer<*>?): Int = proc(procs, 275, "OLEAUT32.dll", "VarNeg").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pvarIn), address(pvarResult))

fun VarNeg(pvarIn: CValuesRef<*>?, pvarResult: CValuesRef<*>?): Int = memScoped { VarNeg(pvarIn?.getPointer(this), pvarResult?.getPointer(this)) }

fun VarNot(pvarIn: CPointer<*>?, pvarResult: CPointer<*>?): Int = proc(procs, 276, "OLEAUT32.dll", "VarNot").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pvarIn), address(pvarResult))

fun VarNot(pvarIn: CValuesRef<*>?, pvarResult: CValuesRef<*>?): Int = memScoped { VarNot(pvarIn?.getPointer(this), pvarResult?.getPointer(this)) }

fun VarRound(pvarIn: CPointer<*>?, cDecimals: Int, pvarResult: CPointer<*>?): Int = proc(procs, 277, "OLEAUT32.dll", "VarRound").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pvarIn), cDecimals, address(pvarResult))

fun VarRound(pvarIn: CValuesRef<*>?, cDecimals: Int, pvarResult: CValuesRef<*>?): Int = memScoped { VarRound(pvarIn?.getPointer(this), cDecimals, pvarResult?.getPointer(this)) }

fun VarCmp(pvarLeft: CPointer<*>?, pvarRight: CPointer<*>?, lcid: UInt, dwFlags: UInt): UInt = proc(procs, 278, "OLEAUT32.dll", "VarCmp").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(pvarLeft), address(pvarRight), lcid.toInt(), dwFlags.toInt()).toUInt()

fun VarCmp(pvarLeft: CValuesRef<*>?, pvarRight: CValuesRef<*>?, lcid: UInt, dwFlags: UInt): UInt = memScoped { VarCmp(pvarLeft?.getPointer(this), pvarRight?.getPointer(this), lcid, dwFlags) }

fun VarDecAdd(pdecLeft: CPointer<*>?, pdecRight: CPointer<*>?, pdecResult: CPointer<*>?): Int = proc(procs, 279, "OLEAUT32.dll", "VarDecAdd").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pdecLeft), address(pdecRight), address(pdecResult))

fun VarDecAdd(pdecLeft: CValuesRef<*>?, pdecRight: CValuesRef<*>?, pdecResult: CValuesRef<*>?): Int = memScoped { VarDecAdd(pdecLeft?.getPointer(this), pdecRight?.getPointer(this), pdecResult?.getPointer(this)) }

fun VarDecDiv(pdecLeft: CPointer<*>?, pdecRight: CPointer<*>?, pdecResult: CPointer<*>?): Int = proc(procs, 280, "OLEAUT32.dll", "VarDecDiv").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pdecLeft), address(pdecRight), address(pdecResult))

fun VarDecDiv(pdecLeft: CValuesRef<*>?, pdecRight: CValuesRef<*>?, pdecResult: CValuesRef<*>?): Int = memScoped { VarDecDiv(pdecLeft?.getPointer(this), pdecRight?.getPointer(this), pdecResult?.getPointer(this)) }

fun VarDecMul(pdecLeft: CPointer<*>?, pdecRight: CPointer<*>?, pdecResult: CPointer<*>?): Int = proc(procs, 281, "OLEAUT32.dll", "VarDecMul").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pdecLeft), address(pdecRight), address(pdecResult))

fun VarDecMul(pdecLeft: CValuesRef<*>?, pdecRight: CValuesRef<*>?, pdecResult: CValuesRef<*>?): Int = memScoped { VarDecMul(pdecLeft?.getPointer(this), pdecRight?.getPointer(this), pdecResult?.getPointer(this)) }

fun VarDecSub(pdecLeft: CPointer<*>?, pdecRight: CPointer<*>?, pdecResult: CPointer<*>?): Int = proc(procs, 282, "OLEAUT32.dll", "VarDecSub").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pdecLeft), address(pdecRight), address(pdecResult))

fun VarDecSub(pdecLeft: CValuesRef<*>?, pdecRight: CValuesRef<*>?, pdecResult: CValuesRef<*>?): Int = memScoped { VarDecSub(pdecLeft?.getPointer(this), pdecRight?.getPointer(this), pdecResult?.getPointer(this)) }

fun VarDecAbs(pdecIn: CPointer<*>?, pdecResult: CPointer<*>?): Int = proc(procs, 283, "OLEAUT32.dll", "VarDecAbs").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdecIn), address(pdecResult))

fun VarDecAbs(pdecIn: CValuesRef<*>?, pdecResult: CValuesRef<*>?): Int = memScoped { VarDecAbs(pdecIn?.getPointer(this), pdecResult?.getPointer(this)) }

fun VarDecFix(pdecIn: CPointer<*>?, pdecResult: CPointer<*>?): Int = proc(procs, 284, "OLEAUT32.dll", "VarDecFix").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdecIn), address(pdecResult))

fun VarDecFix(pdecIn: CValuesRef<*>?, pdecResult: CValuesRef<*>?): Int = memScoped { VarDecFix(pdecIn?.getPointer(this), pdecResult?.getPointer(this)) }

fun VarDecInt(pdecIn: CPointer<*>?, pdecResult: CPointer<*>?): Int = proc(procs, 285, "OLEAUT32.dll", "VarDecInt").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdecIn), address(pdecResult))

fun VarDecInt(pdecIn: CValuesRef<*>?, pdecResult: CValuesRef<*>?): Int = memScoped { VarDecInt(pdecIn?.getPointer(this), pdecResult?.getPointer(this)) }

fun VarDecNeg(pdecIn: CPointer<*>?, pdecResult: CPointer<*>?): Int = proc(procs, 286, "OLEAUT32.dll", "VarDecNeg").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdecIn), address(pdecResult))

fun VarDecNeg(pdecIn: CValuesRef<*>?, pdecResult: CValuesRef<*>?): Int = memScoped { VarDecNeg(pdecIn?.getPointer(this), pdecResult?.getPointer(this)) }

fun VarDecRound(pdecIn: CPointer<*>?, cDecimals: Int, pdecResult: CPointer<*>?): Int = proc(procs, 287, "OLEAUT32.dll", "VarDecRound").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pdecIn), cDecimals, address(pdecResult))

fun VarDecRound(pdecIn: CValuesRef<*>?, cDecimals: Int, pdecResult: CValuesRef<*>?): Int = memScoped { VarDecRound(pdecIn?.getPointer(this), cDecimals, pdecResult?.getPointer(this)) }

fun VarDecCmp(pdecLeft: CPointer<*>?, pdecRight: CPointer<*>?): UInt = proc(procs, 288, "OLEAUT32.dll", "VarDecCmp").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pdecLeft), address(pdecRight)).toUInt()

fun VarDecCmp(pdecLeft: CValuesRef<*>?, pdecRight: CValuesRef<*>?): UInt = memScoped { VarDecCmp(pdecLeft?.getPointer(this), pdecRight?.getPointer(this)) }

fun VarDecCmpR8(pdecLeft: CPointer<*>?, dblRight: Double): UInt = proc(procs, 289, "OLEAUT32.dll", "VarDecCmpR8").toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(pdecLeft), dblRight).toUInt()

fun VarDecCmpR8(pdecLeft: CValuesRef<*>?, dblRight: Double): UInt = memScoped { VarDecCmpR8(pdecLeft?.getPointer(this), dblRight) }

fun VarCyAdd(cyLeft: CValue<windows.win32.system.com.CY>, cyRight: CValue<windows.win32.system.com.CY>, pcyResult: CPointer<*>?): Int = memScoped { proc(procs, 290, "OLEAUT32.dll", "VarCyAdd").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(byValue(cyLeft.getPointer(this), sizeOf<windows.win32.system.com.CY>()), byValue(cyRight.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(pcyResult)) }

fun VarCyAdd(cyLeft: CValue<windows.win32.system.com.CY>, cyRight: CValue<windows.win32.system.com.CY>, pcyResult: CValuesRef<*>?): Int = memScoped { VarCyAdd(cyLeft, cyRight, pcyResult?.getPointer(this)) }

fun VarCyMul(cyLeft: CValue<windows.win32.system.com.CY>, cyRight: CValue<windows.win32.system.com.CY>, pcyResult: CPointer<*>?): Int = memScoped { proc(procs, 291, "OLEAUT32.dll", "VarCyMul").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(byValue(cyLeft.getPointer(this), sizeOf<windows.win32.system.com.CY>()), byValue(cyRight.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(pcyResult)) }

fun VarCyMul(cyLeft: CValue<windows.win32.system.com.CY>, cyRight: CValue<windows.win32.system.com.CY>, pcyResult: CValuesRef<*>?): Int = memScoped { VarCyMul(cyLeft, cyRight, pcyResult?.getPointer(this)) }

fun VarCyMulI4(cyLeft: CValue<windows.win32.system.com.CY>, lRight: Int, pcyResult: CPointer<*>?): Int = memScoped { proc(procs, 292, "OLEAUT32.dll", "VarCyMulI4").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(byValue(cyLeft.getPointer(this), sizeOf<windows.win32.system.com.CY>()), lRight, address(pcyResult)) }

fun VarCyMulI4(cyLeft: CValue<windows.win32.system.com.CY>, lRight: Int, pcyResult: CValuesRef<*>?): Int = memScoped { VarCyMulI4(cyLeft, lRight, pcyResult?.getPointer(this)) }

fun VarCyMulI8(cyLeft: CValue<windows.win32.system.com.CY>, lRight: Long, pcyResult: CPointer<*>?): Int = memScoped { proc(procs, 293, "OLEAUT32.dll", "VarCyMulI8").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(byValue(cyLeft.getPointer(this), sizeOf<windows.win32.system.com.CY>()), lRight, address(pcyResult)) }

fun VarCyMulI8(cyLeft: CValue<windows.win32.system.com.CY>, lRight: Long, pcyResult: CValuesRef<*>?): Int = memScoped { VarCyMulI8(cyLeft, lRight, pcyResult?.getPointer(this)) }

fun VarCySub(cyLeft: CValue<windows.win32.system.com.CY>, cyRight: CValue<windows.win32.system.com.CY>, pcyResult: CPointer<*>?): Int = memScoped { proc(procs, 294, "OLEAUT32.dll", "VarCySub").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(byValue(cyLeft.getPointer(this), sizeOf<windows.win32.system.com.CY>()), byValue(cyRight.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(pcyResult)) }

fun VarCySub(cyLeft: CValue<windows.win32.system.com.CY>, cyRight: CValue<windows.win32.system.com.CY>, pcyResult: CValuesRef<*>?): Int = memScoped { VarCySub(cyLeft, cyRight, pcyResult?.getPointer(this)) }

fun VarCyAbs(cyIn: CValue<windows.win32.system.com.CY>, pcyResult: CPointer<*>?): Int = memScoped { proc(procs, 295, "OLEAUT32.dll", "VarCyAbs").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(pcyResult)) }

fun VarCyAbs(cyIn: CValue<windows.win32.system.com.CY>, pcyResult: CValuesRef<*>?): Int = memScoped { VarCyAbs(cyIn, pcyResult?.getPointer(this)) }

fun VarCyFix(cyIn: CValue<windows.win32.system.com.CY>, pcyResult: CPointer<*>?): Int = memScoped { proc(procs, 296, "OLEAUT32.dll", "VarCyFix").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(pcyResult)) }

fun VarCyFix(cyIn: CValue<windows.win32.system.com.CY>, pcyResult: CValuesRef<*>?): Int = memScoped { VarCyFix(cyIn, pcyResult?.getPointer(this)) }

fun VarCyInt(cyIn: CValue<windows.win32.system.com.CY>, pcyResult: CPointer<*>?): Int = memScoped { proc(procs, 297, "OLEAUT32.dll", "VarCyInt").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(pcyResult)) }

fun VarCyInt(cyIn: CValue<windows.win32.system.com.CY>, pcyResult: CValuesRef<*>?): Int = memScoped { VarCyInt(cyIn, pcyResult?.getPointer(this)) }

fun VarCyNeg(cyIn: CValue<windows.win32.system.com.CY>, pcyResult: CPointer<*>?): Int = memScoped { proc(procs, 298, "OLEAUT32.dll", "VarCyNeg").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), address(pcyResult)) }

fun VarCyNeg(cyIn: CValue<windows.win32.system.com.CY>, pcyResult: CValuesRef<*>?): Int = memScoped { VarCyNeg(cyIn, pcyResult?.getPointer(this)) }

fun VarCyRound(cyIn: CValue<windows.win32.system.com.CY>, cDecimals: Int, pcyResult: CPointer<*>?): Int = memScoped { proc(procs, 299, "OLEAUT32.dll", "VarCyRound").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(byValue(cyIn.getPointer(this), sizeOf<windows.win32.system.com.CY>()), cDecimals, address(pcyResult)) }

fun VarCyRound(cyIn: CValue<windows.win32.system.com.CY>, cDecimals: Int, pcyResult: CValuesRef<*>?): Int = memScoped { VarCyRound(cyIn, cDecimals, pcyResult?.getPointer(this)) }

fun VarCyCmp(cyLeft: CValue<windows.win32.system.com.CY>, cyRight: CValue<windows.win32.system.com.CY>): UInt = memScoped { proc(procs, 300, "OLEAUT32.dll", "VarCyCmp").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(cyLeft.getPointer(this), sizeOf<windows.win32.system.com.CY>()), byValue(cyRight.getPointer(this), sizeOf<windows.win32.system.com.CY>())).toUInt() }

fun VarCyCmpR8(cyLeft: CValue<windows.win32.system.com.CY>, dblRight: Double): UInt = memScoped { proc(procs, 301, "OLEAUT32.dll", "VarCyCmpR8").toCPointer<CFunction<(Long, Double) -> Int>>()!!(byValue(cyLeft.getPointer(this), sizeOf<windows.win32.system.com.CY>()), dblRight).toUInt() }

fun VarBstrCat(bstrLeft: CPointer<*>?, bstrRight: CPointer<*>?, pbstrResult: CPointer<*>?): Int = proc(procs, 302, "OLEAUT32.dll", "VarBstrCat").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(bstrLeft), address(bstrRight), address(pbstrResult))

fun VarBstrCat(bstrLeft: CValuesRef<*>?, bstrRight: CValuesRef<*>?, pbstrResult: CValuesRef<*>?): Int = memScoped { VarBstrCat(bstrLeft?.getPointer(this), bstrRight?.getPointer(this), pbstrResult?.getPointer(this)) }

fun VarBstrCmp(bstrLeft: CPointer<*>?, bstrRight: CPointer<*>?, lcid: UInt, dwFlags: UInt): Int = proc(procs, 303, "OLEAUT32.dll", "VarBstrCmp").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(bstrLeft), address(bstrRight), lcid.toInt(), dwFlags.toInt())

fun VarBstrCmp(bstrLeft: CValuesRef<*>?, bstrRight: CValuesRef<*>?, lcid: UInt, dwFlags: UInt): Int = memScoped { VarBstrCmp(bstrLeft?.getPointer(this), bstrRight?.getPointer(this), lcid, dwFlags) }

fun VarR8Pow(dblLeft: Double, dblRight: Double, pdblResult: CPointer<*>?): Int = proc(procs, 304, "OLEAUT32.dll", "VarR8Pow").toCPointer<CFunction<(Double, Double, Long) -> Int>>()!!(dblLeft, dblRight, address(pdblResult))

fun VarR8Pow(dblLeft: Double, dblRight: Double, pdblResult: CValuesRef<*>?): Int = memScoped { VarR8Pow(dblLeft, dblRight, pdblResult?.getPointer(this)) }

fun VarR4CmpR8(fltLeft: Float, dblRight: Double): UInt = proc(procs, 305, "OLEAUT32.dll", "VarR4CmpR8").toCPointer<CFunction<(Float, Double) -> Int>>()!!(fltLeft, dblRight).toUInt()

fun VarR8Round(dblIn: Double, cDecimals: Int, pdblResult: CPointer<*>?): Int = proc(procs, 306, "OLEAUT32.dll", "VarR8Round").toCPointer<CFunction<(Double, Int, Long) -> Int>>()!!(dblIn, cDecimals, address(pdblResult))

fun VarR8Round(dblIn: Double, cDecimals: Int, pdblResult: CValuesRef<*>?): Int = memScoped { VarR8Round(dblIn, cDecimals, pdblResult?.getPointer(this)) }

fun VarDateFromUdate(pudateIn: CPointer<*>?, dwFlags: UInt, pdateOut: CPointer<*>?): Int = proc(procs, 307, "OLEAUT32.dll", "VarDateFromUdate").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pudateIn), dwFlags.toInt(), address(pdateOut))

fun VarDateFromUdate(pudateIn: CValuesRef<*>?, dwFlags: UInt, pdateOut: CValuesRef<*>?): Int = memScoped { VarDateFromUdate(pudateIn?.getPointer(this), dwFlags, pdateOut?.getPointer(this)) }

fun VarDateFromUdateEx(pudateIn: CPointer<*>?, lcid: UInt, dwFlags: UInt, pdateOut: CPointer<*>?): Int = proc(procs, 308, "OLEAUT32.dll", "VarDateFromUdateEx").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pudateIn), lcid.toInt(), dwFlags.toInt(), address(pdateOut))

fun VarDateFromUdateEx(pudateIn: CValuesRef<*>?, lcid: UInt, dwFlags: UInt, pdateOut: CValuesRef<*>?): Int = memScoped { VarDateFromUdateEx(pudateIn?.getPointer(this), lcid, dwFlags, pdateOut?.getPointer(this)) }

fun VarUdateFromDate(dateIn: Double, dwFlags: UInt, pudateOut: CPointer<*>?): Int = proc(procs, 309, "OLEAUT32.dll", "VarUdateFromDate").toCPointer<CFunction<(Double, Int, Long) -> Int>>()!!(dateIn, dwFlags.toInt(), address(pudateOut))

fun VarUdateFromDate(dateIn: Double, dwFlags: UInt, pudateOut: CValuesRef<*>?): Int = memScoped { VarUdateFromDate(dateIn, dwFlags, pudateOut?.getPointer(this)) }

fun GetAltMonthNames(lcid: UInt, prgp: CPointer<*>?): Int = proc(procs, 310, "OLEAUT32.dll", "GetAltMonthNames").toCPointer<CFunction<(Int, Long) -> Int>>()!!(lcid.toInt(), address(prgp))

fun GetAltMonthNames(lcid: UInt, prgp: CValuesRef<*>?): Int = memScoped { GetAltMonthNames(lcid, prgp?.getPointer(this)) }

fun VarFormat(pvarIn: CPointer<*>?, pstrFormat: CPointer<*>?, iFirstDay: Int, iFirstWeek: Int, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 311, "OLEAUT32.dll", "VarFormat").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(pvarIn), address(pstrFormat), iFirstDay, iFirstWeek, dwFlags.toInt(), address(pbstrOut))

fun VarFormat(pvarIn: CValuesRef<*>?, pstrFormat: CValuesRef<*>?, iFirstDay: Int, iFirstWeek: Int, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarFormat(pvarIn?.getPointer(this), pstrFormat?.getPointer(this), iFirstDay, iFirstWeek, dwFlags, pbstrOut?.getPointer(this)) }

fun VarFormatDateTime(pvarIn: CPointer<*>?, iNamedFormat: Int, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 312, "OLEAUT32.dll", "VarFormatDateTime").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pvarIn), iNamedFormat, dwFlags.toInt(), address(pbstrOut))

fun VarFormatDateTime(pvarIn: CValuesRef<*>?, iNamedFormat: Int, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarFormatDateTime(pvarIn?.getPointer(this), iNamedFormat, dwFlags, pbstrOut?.getPointer(this)) }

fun VarFormatNumber(pvarIn: CPointer<*>?, iNumDig: Int, iIncLead: Int, iUseParens: Int, iGroup: Int, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 313, "OLEAUT32.dll", "VarFormatNumber").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(pvarIn), iNumDig, iIncLead, iUseParens, iGroup, dwFlags.toInt(), address(pbstrOut))

fun VarFormatNumber(pvarIn: CValuesRef<*>?, iNumDig: Int, iIncLead: Int, iUseParens: Int, iGroup: Int, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarFormatNumber(pvarIn?.getPointer(this), iNumDig, iIncLead, iUseParens, iGroup, dwFlags, pbstrOut?.getPointer(this)) }

fun VarFormatPercent(pvarIn: CPointer<*>?, iNumDig: Int, iIncLead: Int, iUseParens: Int, iGroup: Int, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 314, "OLEAUT32.dll", "VarFormatPercent").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(pvarIn), iNumDig, iIncLead, iUseParens, iGroup, dwFlags.toInt(), address(pbstrOut))

fun VarFormatPercent(pvarIn: CValuesRef<*>?, iNumDig: Int, iIncLead: Int, iUseParens: Int, iGroup: Int, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarFormatPercent(pvarIn?.getPointer(this), iNumDig, iIncLead, iUseParens, iGroup, dwFlags, pbstrOut?.getPointer(this)) }

fun VarFormatCurrency(pvarIn: CPointer<*>?, iNumDig: Int, iIncLead: Int, iUseParens: Int, iGroup: Int, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 315, "OLEAUT32.dll", "VarFormatCurrency").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(pvarIn), iNumDig, iIncLead, iUseParens, iGroup, dwFlags.toInt(), address(pbstrOut))

fun VarFormatCurrency(pvarIn: CValuesRef<*>?, iNumDig: Int, iIncLead: Int, iUseParens: Int, iGroup: Int, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarFormatCurrency(pvarIn?.getPointer(this), iNumDig, iIncLead, iUseParens, iGroup, dwFlags, pbstrOut?.getPointer(this)) }

fun VarWeekdayName(iWeekday: Int, fAbbrev: Int, iFirstDay: Int, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 316, "OLEAUT32.dll", "VarWeekdayName").toCPointer<CFunction<(Int, Int, Int, Int, Long) -> Int>>()!!(iWeekday, fAbbrev, iFirstDay, dwFlags.toInt(), address(pbstrOut))

fun VarWeekdayName(iWeekday: Int, fAbbrev: Int, iFirstDay: Int, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarWeekdayName(iWeekday, fAbbrev, iFirstDay, dwFlags, pbstrOut?.getPointer(this)) }

fun VarMonthName(iMonth: Int, fAbbrev: Int, dwFlags: UInt, pbstrOut: CPointer<*>?): Int = proc(procs, 317, "OLEAUT32.dll", "VarMonthName").toCPointer<CFunction<(Int, Int, Int, Long) -> Int>>()!!(iMonth, fAbbrev, dwFlags.toInt(), address(pbstrOut))

fun VarMonthName(iMonth: Int, fAbbrev: Int, dwFlags: UInt, pbstrOut: CValuesRef<*>?): Int = memScoped { VarMonthName(iMonth, fAbbrev, dwFlags, pbstrOut?.getPointer(this)) }

fun VarFormatFromTokens(pvarIn: CPointer<*>?, pstrFormat: CPointer<*>?, pbTokCur: CPointer<*>?, dwFlags: UInt, pbstrOut: CPointer<*>?, lcid: UInt): Int = proc(procs, 318, "OLEAUT32.dll", "VarFormatFromTokens").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(pvarIn), address(pstrFormat), address(pbTokCur), dwFlags.toInt(), address(pbstrOut), lcid.toInt())

fun VarFormatFromTokens(pvarIn: CValuesRef<*>?, pstrFormat: CValuesRef<*>?, pbTokCur: CValuesRef<*>?, dwFlags: UInt, pbstrOut: CValuesRef<*>?, lcid: UInt): Int = memScoped { VarFormatFromTokens(pvarIn?.getPointer(this), pstrFormat?.getPointer(this), pbTokCur?.getPointer(this), dwFlags, pbstrOut?.getPointer(this), lcid) }

fun VarTokenizeFormatString(pstrFormat: CPointer<*>?, rgbTok: CPointer<*>?, cbTok: Int, iFirstDay: Int, iFirstWeek: Int, lcid: UInt, pcbActual: CPointer<*>?): Int = proc(procs, 319, "OLEAUT32.dll", "VarTokenizeFormatString").toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(pstrFormat), address(rgbTok), cbTok, iFirstDay, iFirstWeek, lcid.toInt(), address(pcbActual))

fun VarTokenizeFormatString(pstrFormat: CValuesRef<*>?, rgbTok: CValuesRef<*>?, cbTok: Int, iFirstDay: Int, iFirstWeek: Int, lcid: UInt, pcbActual: CValuesRef<*>?): Int = memScoped { VarTokenizeFormatString(pstrFormat?.getPointer(this), rgbTok?.getPointer(this), cbTok, iFirstDay, iFirstWeek, lcid, pcbActual?.getPointer(this)) }

fun LHashValOfNameSysA(syskind: Int, lcid: UInt, szName: CPointer<*>?): UInt = proc(procs, 320, "OLEAUT32.dll", "LHashValOfNameSysA").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(syskind, lcid.toInt(), address(szName)).toUInt()

fun LHashValOfNameSysA(syskind: Int, lcid: UInt, szName: CValuesRef<*>?): UInt = memScoped { LHashValOfNameSysA(syskind, lcid, szName?.getPointer(this)) }

fun LHashValOfNameSys(syskind: Int, lcid: UInt, szName: CPointer<*>?): UInt = proc(procs, 321, "OLEAUT32.dll", "LHashValOfNameSys").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(syskind, lcid.toInt(), address(szName)).toUInt()

fun LHashValOfNameSys(syskind: Int, lcid: UInt, szName: CValuesRef<*>?): UInt = memScoped { LHashValOfNameSys(syskind, lcid, szName?.getPointer(this)) }

fun LoadTypeLib(szFile: CPointer<*>?, pptlib: CPointer<*>?): Int = proc(procs, 322, "OLEAUT32.dll", "LoadTypeLib").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(szFile), address(pptlib))

fun LoadTypeLib(szFile: CValuesRef<*>?, pptlib: CValuesRef<*>?): Int = memScoped { LoadTypeLib(szFile?.getPointer(this), pptlib?.getPointer(this)) }

fun LoadTypeLibEx(szFile: CPointer<*>?, regkind: Int, pptlib: CPointer<*>?): Int = proc(procs, 323, "OLEAUT32.dll", "LoadTypeLibEx").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(szFile), regkind, address(pptlib))

fun LoadTypeLibEx(szFile: CValuesRef<*>?, regkind: Int, pptlib: CValuesRef<*>?): Int = memScoped { LoadTypeLibEx(szFile?.getPointer(this), regkind, pptlib?.getPointer(this)) }

fun LoadRegTypeLib(rguid: CPointer<*>?, wVerMajor: UShort, wVerMinor: UShort, lcid: UInt, pptlib: CPointer<*>?): Int = proc(procs, 324, "OLEAUT32.dll", "LoadRegTypeLib").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(rguid), wVerMajor.toInt(), wVerMinor.toInt(), lcid.toInt(), address(pptlib))

fun LoadRegTypeLib(rguid: CValuesRef<*>?, wVerMajor: UShort, wVerMinor: UShort, lcid: UInt, pptlib: CValuesRef<*>?): Int = memScoped { LoadRegTypeLib(rguid?.getPointer(this), wVerMajor, wVerMinor, lcid, pptlib?.getPointer(this)) }

fun QueryPathOfRegTypeLib(guid: CPointer<*>?, wMaj: UShort, wMin: UShort, lcid: UInt, lpbstrPathName: CPointer<*>?): Int = proc(procs, 325, "OLEAUT32.dll", "QueryPathOfRegTypeLib").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(guid), wMaj.toInt(), wMin.toInt(), lcid.toInt(), address(lpbstrPathName))

fun QueryPathOfRegTypeLib(guid: CValuesRef<*>?, wMaj: UShort, wMin: UShort, lcid: UInt, lpbstrPathName: CValuesRef<*>?): Int = memScoped { QueryPathOfRegTypeLib(guid?.getPointer(this), wMaj, wMin, lcid, lpbstrPathName?.getPointer(this)) }

fun RegisterTypeLib(ptlib: CPointer<*>?, szFullPath: CPointer<*>?, szHelpDir: CPointer<*>?): Int = proc(procs, 326, "OLEAUT32.dll", "RegisterTypeLib").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ptlib), address(szFullPath), address(szHelpDir))

fun RegisterTypeLib(ptlib: CValuesRef<*>?, szFullPath: CValuesRef<*>?, szHelpDir: CValuesRef<*>?): Int = memScoped { RegisterTypeLib(ptlib?.getPointer(this), szFullPath?.getPointer(this), szHelpDir?.getPointer(this)) }

fun UnRegisterTypeLib(libID: CPointer<*>?, wVerMajor: UShort, wVerMinor: UShort, lcid: UInt, syskind: Int): Int = proc(procs, 327, "OLEAUT32.dll", "UnRegisterTypeLib").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(libID), wVerMajor.toInt(), wVerMinor.toInt(), lcid.toInt(), syskind)

fun UnRegisterTypeLib(libID: CValuesRef<*>?, wVerMajor: UShort, wVerMinor: UShort, lcid: UInt, syskind: Int): Int = memScoped { UnRegisterTypeLib(libID?.getPointer(this), wVerMajor, wVerMinor, lcid, syskind) }

fun RegisterTypeLibForUser(ptlib: CPointer<*>?, szFullPath: CPointer<*>?, szHelpDir: CPointer<*>?): Int = proc(procs, 328, "OLEAUT32.dll", "RegisterTypeLibForUser").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(ptlib), address(szFullPath), address(szHelpDir))

fun RegisterTypeLibForUser(ptlib: CValuesRef<*>?, szFullPath: CValuesRef<*>?, szHelpDir: CValuesRef<*>?): Int = memScoped { RegisterTypeLibForUser(ptlib?.getPointer(this), szFullPath?.getPointer(this), szHelpDir?.getPointer(this)) }

fun UnRegisterTypeLibForUser(libID: CPointer<*>?, wMajorVerNum: UShort, wMinorVerNum: UShort, lcid: UInt, syskind: Int): Int = proc(procs, 329, "OLEAUT32.dll", "UnRegisterTypeLibForUser").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(libID), wMajorVerNum.toInt(), wMinorVerNum.toInt(), lcid.toInt(), syskind)

fun UnRegisterTypeLibForUser(libID: CValuesRef<*>?, wMajorVerNum: UShort, wMinorVerNum: UShort, lcid: UInt, syskind: Int): Int = memScoped { UnRegisterTypeLibForUser(libID?.getPointer(this), wMajorVerNum, wMinorVerNum, lcid, syskind) }

fun CreateTypeLib(syskind: Int, szFile: CPointer<*>?, ppctlib: CPointer<*>?): Int = proc(procs, 330, "OLEAUT32.dll", "CreateTypeLib").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(syskind, address(szFile), address(ppctlib))

fun CreateTypeLib(syskind: Int, szFile: CValuesRef<*>?, ppctlib: CValuesRef<*>?): Int = memScoped { CreateTypeLib(syskind, szFile?.getPointer(this), ppctlib?.getPointer(this)) }

fun CreateTypeLib2(syskind: Int, szFile: CPointer<*>?, ppctlib: CPointer<*>?): Int = proc(procs, 331, "OLEAUT32.dll", "CreateTypeLib2").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(syskind, address(szFile), address(ppctlib))

fun CreateTypeLib2(syskind: Int, szFile: CValuesRef<*>?, ppctlib: CValuesRef<*>?): Int = memScoped { CreateTypeLib2(syskind, szFile?.getPointer(this), ppctlib?.getPointer(this)) }

fun DispGetParam(pdispparams: CPointer<*>?, position: UInt, vtTarg: UShort, pvarResult: CPointer<*>?, puArgErr: CPointer<*>?): Int = proc(procs, 332, "OLEAUT32.dll", "DispGetParam").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(pdispparams), position.toInt(), vtTarg.toInt(), address(pvarResult), address(puArgErr))

fun DispGetParam(pdispparams: CValuesRef<*>?, position: UInt, vtTarg: UShort, pvarResult: CValuesRef<*>?, puArgErr: CValuesRef<*>?): Int = memScoped { DispGetParam(pdispparams?.getPointer(this), position, vtTarg, pvarResult?.getPointer(this), puArgErr?.getPointer(this)) }

fun DispGetIDsOfNames(ptinfo: CPointer<*>?, rgszNames: CPointer<*>?, cNames: UInt, rgdispid: CPointer<*>?): Int = proc(procs, 333, "OLEAUT32.dll", "DispGetIDsOfNames").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(ptinfo), address(rgszNames), cNames.toInt(), address(rgdispid))

fun DispGetIDsOfNames(ptinfo: CValuesRef<*>?, rgszNames: CValuesRef<*>?, cNames: UInt, rgdispid: CValuesRef<*>?): Int = memScoped { DispGetIDsOfNames(ptinfo?.getPointer(this), rgszNames?.getPointer(this), cNames, rgdispid?.getPointer(this)) }

fun DispInvoke(_this: CPointer<*>?, ptinfo: CPointer<*>?, dispidMember: Int, wFlags: UShort, pparams: CPointer<*>?, pvarResult: CPointer<*>?, pexcepinfo: CPointer<*>?, puArgErr: CPointer<*>?): Int = proc(procs, 334, "OLEAUT32.dll", "DispInvoke").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(_this), address(ptinfo), dispidMember, wFlags.toInt(), address(pparams), address(pvarResult), address(pexcepinfo), address(puArgErr))

fun DispInvoke(_this: CValuesRef<*>?, ptinfo: CValuesRef<*>?, dispidMember: Int, wFlags: UShort, pparams: CValuesRef<*>?, pvarResult: CValuesRef<*>?, pexcepinfo: CValuesRef<*>?, puArgErr: CValuesRef<*>?): Int = memScoped { DispInvoke(_this?.getPointer(this), ptinfo?.getPointer(this), dispidMember, wFlags, pparams?.getPointer(this), pvarResult?.getPointer(this), pexcepinfo?.getPointer(this), puArgErr?.getPointer(this)) }

fun CreateDispTypeInfo(pidata: CPointer<*>?, lcid: UInt, pptinfo: CPointer<*>?): Int = proc(procs, 335, "OLEAUT32.dll", "CreateDispTypeInfo").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pidata), lcid.toInt(), address(pptinfo))

fun CreateDispTypeInfo(pidata: CValuesRef<*>?, lcid: UInt, pptinfo: CValuesRef<*>?): Int = memScoped { CreateDispTypeInfo(pidata?.getPointer(this), lcid, pptinfo?.getPointer(this)) }

fun CreateStdDispatch(punkOuter: CPointer<*>?, pvThis: CPointer<*>?, ptinfo: CPointer<*>?, ppunkStdDisp: CPointer<*>?): Int = proc(procs, 336, "OLEAUT32.dll", "CreateStdDispatch").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(punkOuter), address(pvThis), address(ptinfo), address(ppunkStdDisp))

fun CreateStdDispatch(punkOuter: CValuesRef<*>?, pvThis: CValuesRef<*>?, ptinfo: CValuesRef<*>?, ppunkStdDisp: CValuesRef<*>?): Int = memScoped { CreateStdDispatch(punkOuter?.getPointer(this), pvThis?.getPointer(this), ptinfo?.getPointer(this), ppunkStdDisp?.getPointer(this)) }

fun DispCallFunc(pvInstance: CPointer<*>?, oVft: ULong, cc: Int, vtReturn: UShort, cActuals: UInt, prgvt: CPointer<*>?, prgpvarg: CPointer<*>?, pvargResult: CPointer<*>?): Int = proc(procs, 337, "OLEAUT32.dll", "DispCallFunc").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(pvInstance), oVft.toLong(), cc, vtReturn.toInt(), cActuals.toInt(), address(prgvt), address(prgpvarg), address(pvargResult))

fun DispCallFunc(pvInstance: CValuesRef<*>?, oVft: ULong, cc: Int, vtReturn: UShort, cActuals: UInt, prgvt: CValuesRef<*>?, prgpvarg: CValuesRef<*>?, pvargResult: CValuesRef<*>?): Int = memScoped { DispCallFunc(pvInstance?.getPointer(this), oVft, cc, vtReturn, cActuals, prgvt?.getPointer(this), prgpvarg?.getPointer(this), pvargResult?.getPointer(this)) }

fun RegisterActiveObject(punk: CPointer<*>?, rclsid: CPointer<*>?, dwFlags: UInt, pdwRegister: CPointer<*>?): Int = proc(procs, 338, "OLEAUT32.dll", "RegisterActiveObject").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(punk), address(rclsid), dwFlags.toInt(), address(pdwRegister))

fun RegisterActiveObject(punk: CValuesRef<*>?, rclsid: CValuesRef<*>?, dwFlags: UInt, pdwRegister: CValuesRef<*>?): Int = memScoped { RegisterActiveObject(punk?.getPointer(this), rclsid?.getPointer(this), dwFlags, pdwRegister?.getPointer(this)) }

fun RevokeActiveObject(dwRegister: UInt, pvReserved: CPointer<*>?): Int = proc(procs, 339, "OLEAUT32.dll", "RevokeActiveObject").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwRegister.toInt(), address(pvReserved))

fun RevokeActiveObject(dwRegister: UInt, pvReserved: CValuesRef<*>?): Int = memScoped { RevokeActiveObject(dwRegister, pvReserved?.getPointer(this)) }

fun GetActiveObject(rclsid: CPointer<*>?, pvReserved: CPointer<*>?, ppunk: CPointer<*>?): Int = proc(procs, 340, "OLEAUT32.dll", "GetActiveObject").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(rclsid), address(pvReserved), address(ppunk))

fun GetActiveObject(rclsid: CValuesRef<*>?, pvReserved: CValuesRef<*>?, ppunk: CValuesRef<*>?): Int = memScoped { GetActiveObject(rclsid?.getPointer(this), pvReserved?.getPointer(this), ppunk?.getPointer(this)) }

fun CreateErrorInfo(pperrinfo: CPointer<*>?): Int = proc(procs, 341, "OLEAUT32.dll", "CreateErrorInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(pperrinfo))

fun CreateErrorInfo(pperrinfo: CValuesRef<*>?): Int = memScoped { CreateErrorInfo(pperrinfo?.getPointer(this)) }

fun GetRecordInfoFromTypeInfo(pTypeInfo: CPointer<*>?, ppRecInfo: CPointer<*>?): Int = proc(procs, 342, "OLEAUT32.dll", "GetRecordInfoFromTypeInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pTypeInfo), address(ppRecInfo))

fun GetRecordInfoFromTypeInfo(pTypeInfo: CValuesRef<*>?, ppRecInfo: CValuesRef<*>?): Int = memScoped { GetRecordInfoFromTypeInfo(pTypeInfo?.getPointer(this), ppRecInfo?.getPointer(this)) }

fun GetRecordInfoFromGuids(rGuidTypeLib: CPointer<*>?, uVerMajor: UInt, uVerMinor: UInt, lcid: UInt, rGuidTypeInfo: CPointer<*>?, ppRecInfo: CPointer<*>?): Int = proc(procs, 343, "OLEAUT32.dll", "GetRecordInfoFromGuids").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(rGuidTypeLib), uVerMajor.toInt(), uVerMinor.toInt(), lcid.toInt(), address(rGuidTypeInfo), address(ppRecInfo))

fun GetRecordInfoFromGuids(rGuidTypeLib: CValuesRef<*>?, uVerMajor: UInt, uVerMinor: UInt, lcid: UInt, rGuidTypeInfo: CValuesRef<*>?, ppRecInfo: CValuesRef<*>?): Int = memScoped { GetRecordInfoFromGuids(rGuidTypeLib?.getPointer(this), uVerMajor, uVerMinor, lcid, rGuidTypeInfo?.getPointer(this), ppRecInfo?.getPointer(this)) }

fun OaBuildVersion(): UInt = proc(procs, 344, "OLEAUT32.dll", "OaBuildVersion").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun ClearCustData(pCustData: CPointer<*>?): Unit = proc(procs, 345, "OLEAUT32.dll", "ClearCustData").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pCustData))

fun ClearCustData(pCustData: CValuesRef<*>?): Unit = memScoped { ClearCustData(pCustData?.getPointer(this)) }

fun OaEnablePerUserTLibRegistration(): Unit = proc(procs, 346, "OLEAUT32.dll", "OaEnablePerUserTLibRegistration").toCPointer<CFunction<() -> Unit>>()!!()

fun OleBuildVersion(): UInt = proc(procs, 347, "ole32.dll", "OleBuildVersion").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun OleInitialize(pvReserved: CPointer<*>?): Int = proc(procs, 348, "OLE32.dll", "OleInitialize").toCPointer<CFunction<(Long) -> Int>>()!!(address(pvReserved))

fun OleInitialize(pvReserved: CValuesRef<*>?): Int = memScoped { OleInitialize(pvReserved?.getPointer(this)) }

fun OleUninitialize(): Unit = proc(procs, 349, "OLE32.dll", "OleUninitialize").toCPointer<CFunction<() -> Unit>>()!!()

fun OleQueryLinkFromData(pSrcDataObject: CPointer<*>?): Int = proc(procs, 350, "OLE32.dll", "OleQueryLinkFromData").toCPointer<CFunction<(Long) -> Int>>()!!(address(pSrcDataObject))

fun OleQueryLinkFromData(pSrcDataObject: CValuesRef<*>?): Int = memScoped { OleQueryLinkFromData(pSrcDataObject?.getPointer(this)) }

fun OleQueryCreateFromData(pSrcDataObject: CPointer<*>?): Int = proc(procs, 351, "OLE32.dll", "OleQueryCreateFromData").toCPointer<CFunction<(Long) -> Int>>()!!(address(pSrcDataObject))

fun OleQueryCreateFromData(pSrcDataObject: CValuesRef<*>?): Int = memScoped { OleQueryCreateFromData(pSrcDataObject?.getPointer(this)) }

fun OleCreate(rclsid: CPointer<*>?, riid: CPointer<*>?, renderopt: UInt, pFormatEtc: CPointer<*>?, pClientSite: CPointer<*>?, pStg: CPointer<*>?, ppvObj: CPointer<*>?): Int = proc(procs, 352, "OLE32.dll", "OleCreate").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(rclsid), address(riid), renderopt.toInt(), address(pFormatEtc), address(pClientSite), address(pStg), address(ppvObj))

fun OleCreate(rclsid: CValuesRef<*>?, riid: CValuesRef<*>?, renderopt: UInt, pFormatEtc: CValuesRef<*>?, pClientSite: CValuesRef<*>?, pStg: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { OleCreate(rclsid?.getPointer(this), riid?.getPointer(this), renderopt, pFormatEtc?.getPointer(this), pClientSite?.getPointer(this), pStg?.getPointer(this), ppvObj?.getPointer(this)) }

fun OleCreateEx(rclsid: CPointer<*>?, riid: CPointer<*>?, dwFlags: UInt, renderopt: UInt, cFormats: UInt, rgAdvf: CPointer<*>?, rgFormatEtc: CPointer<*>?, lpAdviseSink: CPointer<*>?, rgdwConnection: CPointer<*>?, pClientSite: CPointer<*>?, pStg: CPointer<*>?, ppvObj: CPointer<*>?): Int = proc(procs, 353, "ole32.dll", "OleCreateEx").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(rclsid), address(riid), dwFlags.toInt(), renderopt.toInt(), cFormats.toInt(), address(rgAdvf), address(rgFormatEtc), address(lpAdviseSink), address(rgdwConnection), address(pClientSite), address(pStg), address(ppvObj))

fun OleCreateEx(rclsid: CValuesRef<*>?, riid: CValuesRef<*>?, dwFlags: UInt, renderopt: UInt, cFormats: UInt, rgAdvf: CValuesRef<*>?, rgFormatEtc: CValuesRef<*>?, lpAdviseSink: CValuesRef<*>?, rgdwConnection: CValuesRef<*>?, pClientSite: CValuesRef<*>?, pStg: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { OleCreateEx(rclsid?.getPointer(this), riid?.getPointer(this), dwFlags, renderopt, cFormats, rgAdvf?.getPointer(this), rgFormatEtc?.getPointer(this), lpAdviseSink?.getPointer(this), rgdwConnection?.getPointer(this), pClientSite?.getPointer(this), pStg?.getPointer(this), ppvObj?.getPointer(this)) }

fun OleCreateFromData(pSrcDataObj: CPointer<*>?, riid: CPointer<*>?, renderopt: UInt, pFormatEtc: CPointer<*>?, pClientSite: CPointer<*>?, pStg: CPointer<*>?, ppvObj: CPointer<*>?): Int = proc(procs, 354, "OLE32.dll", "OleCreateFromData").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pSrcDataObj), address(riid), renderopt.toInt(), address(pFormatEtc), address(pClientSite), address(pStg), address(ppvObj))

fun OleCreateFromData(pSrcDataObj: CValuesRef<*>?, riid: CValuesRef<*>?, renderopt: UInt, pFormatEtc: CValuesRef<*>?, pClientSite: CValuesRef<*>?, pStg: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { OleCreateFromData(pSrcDataObj?.getPointer(this), riid?.getPointer(this), renderopt, pFormatEtc?.getPointer(this), pClientSite?.getPointer(this), pStg?.getPointer(this), ppvObj?.getPointer(this)) }

fun OleCreateFromDataEx(pSrcDataObj: CPointer<*>?, riid: CPointer<*>?, dwFlags: UInt, renderopt: UInt, cFormats: UInt, rgAdvf: CPointer<*>?, rgFormatEtc: CPointer<*>?, lpAdviseSink: CPointer<*>?, rgdwConnection: CPointer<*>?, pClientSite: CPointer<*>?, pStg: CPointer<*>?, ppvObj: CPointer<*>?): Int = proc(procs, 355, "ole32.dll", "OleCreateFromDataEx").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pSrcDataObj), address(riid), dwFlags.toInt(), renderopt.toInt(), cFormats.toInt(), address(rgAdvf), address(rgFormatEtc), address(lpAdviseSink), address(rgdwConnection), address(pClientSite), address(pStg), address(ppvObj))

fun OleCreateFromDataEx(pSrcDataObj: CValuesRef<*>?, riid: CValuesRef<*>?, dwFlags: UInt, renderopt: UInt, cFormats: UInt, rgAdvf: CValuesRef<*>?, rgFormatEtc: CValuesRef<*>?, lpAdviseSink: CValuesRef<*>?, rgdwConnection: CValuesRef<*>?, pClientSite: CValuesRef<*>?, pStg: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { OleCreateFromDataEx(pSrcDataObj?.getPointer(this), riid?.getPointer(this), dwFlags, renderopt, cFormats, rgAdvf?.getPointer(this), rgFormatEtc?.getPointer(this), lpAdviseSink?.getPointer(this), rgdwConnection?.getPointer(this), pClientSite?.getPointer(this), pStg?.getPointer(this), ppvObj?.getPointer(this)) }

fun OleCreateLinkFromData(pSrcDataObj: CPointer<*>?, riid: CPointer<*>?, renderopt: UInt, pFormatEtc: CPointer<*>?, pClientSite: CPointer<*>?, pStg: CPointer<*>?, ppvObj: CPointer<*>?): Int = proc(procs, 356, "OLE32.dll", "OleCreateLinkFromData").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pSrcDataObj), address(riid), renderopt.toInt(), address(pFormatEtc), address(pClientSite), address(pStg), address(ppvObj))

fun OleCreateLinkFromData(pSrcDataObj: CValuesRef<*>?, riid: CValuesRef<*>?, renderopt: UInt, pFormatEtc: CValuesRef<*>?, pClientSite: CValuesRef<*>?, pStg: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { OleCreateLinkFromData(pSrcDataObj?.getPointer(this), riid?.getPointer(this), renderopt, pFormatEtc?.getPointer(this), pClientSite?.getPointer(this), pStg?.getPointer(this), ppvObj?.getPointer(this)) }

fun OleCreateLinkFromDataEx(pSrcDataObj: CPointer<*>?, riid: CPointer<*>?, dwFlags: UInt, renderopt: UInt, cFormats: UInt, rgAdvf: CPointer<*>?, rgFormatEtc: CPointer<*>?, lpAdviseSink: CPointer<*>?, rgdwConnection: CPointer<*>?, pClientSite: CPointer<*>?, pStg: CPointer<*>?, ppvObj: CPointer<*>?): Int = proc(procs, 357, "ole32.dll", "OleCreateLinkFromDataEx").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pSrcDataObj), address(riid), dwFlags.toInt(), renderopt.toInt(), cFormats.toInt(), address(rgAdvf), address(rgFormatEtc), address(lpAdviseSink), address(rgdwConnection), address(pClientSite), address(pStg), address(ppvObj))

fun OleCreateLinkFromDataEx(pSrcDataObj: CValuesRef<*>?, riid: CValuesRef<*>?, dwFlags: UInt, renderopt: UInt, cFormats: UInt, rgAdvf: CValuesRef<*>?, rgFormatEtc: CValuesRef<*>?, lpAdviseSink: CValuesRef<*>?, rgdwConnection: CValuesRef<*>?, pClientSite: CValuesRef<*>?, pStg: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { OleCreateLinkFromDataEx(pSrcDataObj?.getPointer(this), riid?.getPointer(this), dwFlags, renderopt, cFormats, rgAdvf?.getPointer(this), rgFormatEtc?.getPointer(this), lpAdviseSink?.getPointer(this), rgdwConnection?.getPointer(this), pClientSite?.getPointer(this), pStg?.getPointer(this), ppvObj?.getPointer(this)) }

fun OleCreateStaticFromData(pSrcDataObj: CPointer<*>?, iid: CPointer<*>?, renderopt: UInt, pFormatEtc: CPointer<*>?, pClientSite: CPointer<*>?, pStg: CPointer<*>?, ppvObj: CPointer<*>?): Int = proc(procs, 358, "OLE32.dll", "OleCreateStaticFromData").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pSrcDataObj), address(iid), renderopt.toInt(), address(pFormatEtc), address(pClientSite), address(pStg), address(ppvObj))

fun OleCreateStaticFromData(pSrcDataObj: CValuesRef<*>?, iid: CValuesRef<*>?, renderopt: UInt, pFormatEtc: CValuesRef<*>?, pClientSite: CValuesRef<*>?, pStg: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { OleCreateStaticFromData(pSrcDataObj?.getPointer(this), iid?.getPointer(this), renderopt, pFormatEtc?.getPointer(this), pClientSite?.getPointer(this), pStg?.getPointer(this), ppvObj?.getPointer(this)) }

fun OleCreateLink(pmkLinkSrc: CPointer<*>?, riid: CPointer<*>?, renderopt: UInt, lpFormatEtc: CPointer<*>?, pClientSite: CPointer<*>?, pStg: CPointer<*>?, ppvObj: CPointer<*>?): Int = proc(procs, 359, "ole32.dll", "OleCreateLink").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pmkLinkSrc), address(riid), renderopt.toInt(), address(lpFormatEtc), address(pClientSite), address(pStg), address(ppvObj))

fun OleCreateLink(pmkLinkSrc: CValuesRef<*>?, riid: CValuesRef<*>?, renderopt: UInt, lpFormatEtc: CValuesRef<*>?, pClientSite: CValuesRef<*>?, pStg: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { OleCreateLink(pmkLinkSrc?.getPointer(this), riid?.getPointer(this), renderopt, lpFormatEtc?.getPointer(this), pClientSite?.getPointer(this), pStg?.getPointer(this), ppvObj?.getPointer(this)) }

fun OleCreateLinkEx(pmkLinkSrc: CPointer<*>?, riid: CPointer<*>?, dwFlags: UInt, renderopt: UInt, cFormats: UInt, rgAdvf: CPointer<*>?, rgFormatEtc: CPointer<*>?, lpAdviseSink: CPointer<*>?, rgdwConnection: CPointer<*>?, pClientSite: CPointer<*>?, pStg: CPointer<*>?, ppvObj: CPointer<*>?): Int = proc(procs, 360, "ole32.dll", "OleCreateLinkEx").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pmkLinkSrc), address(riid), dwFlags.toInt(), renderopt.toInt(), cFormats.toInt(), address(rgAdvf), address(rgFormatEtc), address(lpAdviseSink), address(rgdwConnection), address(pClientSite), address(pStg), address(ppvObj))

fun OleCreateLinkEx(pmkLinkSrc: CValuesRef<*>?, riid: CValuesRef<*>?, dwFlags: UInt, renderopt: UInt, cFormats: UInt, rgAdvf: CValuesRef<*>?, rgFormatEtc: CValuesRef<*>?, lpAdviseSink: CValuesRef<*>?, rgdwConnection: CValuesRef<*>?, pClientSite: CValuesRef<*>?, pStg: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { OleCreateLinkEx(pmkLinkSrc?.getPointer(this), riid?.getPointer(this), dwFlags, renderopt, cFormats, rgAdvf?.getPointer(this), rgFormatEtc?.getPointer(this), lpAdviseSink?.getPointer(this), rgdwConnection?.getPointer(this), pClientSite?.getPointer(this), pStg?.getPointer(this), ppvObj?.getPointer(this)) }

fun OleCreateLinkToFile(lpszFileName: CPointer<*>?, riid: CPointer<*>?, renderopt: UInt, lpFormatEtc: CPointer<*>?, pClientSite: CPointer<*>?, pStg: CPointer<*>?, ppvObj: CPointer<*>?): Int = proc(procs, 361, "OLE32.dll", "OleCreateLinkToFile").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(lpszFileName), address(riid), renderopt.toInt(), address(lpFormatEtc), address(pClientSite), address(pStg), address(ppvObj))

fun OleCreateLinkToFile(lpszFileName: CValuesRef<*>?, riid: CValuesRef<*>?, renderopt: UInt, lpFormatEtc: CValuesRef<*>?, pClientSite: CValuesRef<*>?, pStg: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { OleCreateLinkToFile(lpszFileName?.getPointer(this), riid?.getPointer(this), renderopt, lpFormatEtc?.getPointer(this), pClientSite?.getPointer(this), pStg?.getPointer(this), ppvObj?.getPointer(this)) }

fun OleCreateLinkToFileEx(lpszFileName: CPointer<*>?, riid: CPointer<*>?, dwFlags: UInt, renderopt: UInt, cFormats: UInt, rgAdvf: CPointer<*>?, rgFormatEtc: CPointer<*>?, lpAdviseSink: CPointer<*>?, rgdwConnection: CPointer<*>?, pClientSite: CPointer<*>?, pStg: CPointer<*>?, ppvObj: CPointer<*>?): Int = proc(procs, 362, "ole32.dll", "OleCreateLinkToFileEx").toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(lpszFileName), address(riid), dwFlags.toInt(), renderopt.toInt(), cFormats.toInt(), address(rgAdvf), address(rgFormatEtc), address(lpAdviseSink), address(rgdwConnection), address(pClientSite), address(pStg), address(ppvObj))

fun OleCreateLinkToFileEx(lpszFileName: CValuesRef<*>?, riid: CValuesRef<*>?, dwFlags: UInt, renderopt: UInt, cFormats: UInt, rgAdvf: CValuesRef<*>?, rgFormatEtc: CValuesRef<*>?, lpAdviseSink: CValuesRef<*>?, rgdwConnection: CValuesRef<*>?, pClientSite: CValuesRef<*>?, pStg: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { OleCreateLinkToFileEx(lpszFileName?.getPointer(this), riid?.getPointer(this), dwFlags, renderopt, cFormats, rgAdvf?.getPointer(this), rgFormatEtc?.getPointer(this), lpAdviseSink?.getPointer(this), rgdwConnection?.getPointer(this), pClientSite?.getPointer(this), pStg?.getPointer(this), ppvObj?.getPointer(this)) }

fun OleCreateFromFile(rclsid: CPointer<*>?, lpszFileName: CPointer<*>?, riid: CPointer<*>?, renderopt: UInt, lpFormatEtc: CPointer<*>?, pClientSite: CPointer<*>?, pStg: CPointer<*>?, ppvObj: CPointer<*>?): Int = proc(procs, 363, "OLE32.dll", "OleCreateFromFile").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(rclsid), address(lpszFileName), address(riid), renderopt.toInt(), address(lpFormatEtc), address(pClientSite), address(pStg), address(ppvObj))

fun OleCreateFromFile(rclsid: CValuesRef<*>?, lpszFileName: CValuesRef<*>?, riid: CValuesRef<*>?, renderopt: UInt, lpFormatEtc: CValuesRef<*>?, pClientSite: CValuesRef<*>?, pStg: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { OleCreateFromFile(rclsid?.getPointer(this), lpszFileName?.getPointer(this), riid?.getPointer(this), renderopt, lpFormatEtc?.getPointer(this), pClientSite?.getPointer(this), pStg?.getPointer(this), ppvObj?.getPointer(this)) }

fun OleCreateFromFileEx(rclsid: CPointer<*>?, lpszFileName: CPointer<*>?, riid: CPointer<*>?, dwFlags: UInt, renderopt: UInt, cFormats: UInt, rgAdvf: CPointer<*>?, rgFormatEtc: CPointer<*>?, lpAdviseSink: CPointer<*>?, rgdwConnection: CPointer<*>?, pClientSite: CPointer<*>?, pStg: CPointer<*>?, ppvObj: CPointer<*>?): Int = proc(procs, 364, "ole32.dll", "OleCreateFromFileEx").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(rclsid), address(lpszFileName), address(riid), dwFlags.toInt(), renderopt.toInt(), cFormats.toInt(), address(rgAdvf), address(rgFormatEtc), address(lpAdviseSink), address(rgdwConnection), address(pClientSite), address(pStg), address(ppvObj))

fun OleCreateFromFileEx(rclsid: CValuesRef<*>?, lpszFileName: CValuesRef<*>?, riid: CValuesRef<*>?, dwFlags: UInt, renderopt: UInt, cFormats: UInt, rgAdvf: CValuesRef<*>?, rgFormatEtc: CValuesRef<*>?, lpAdviseSink: CValuesRef<*>?, rgdwConnection: CValuesRef<*>?, pClientSite: CValuesRef<*>?, pStg: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { OleCreateFromFileEx(rclsid?.getPointer(this), lpszFileName?.getPointer(this), riid?.getPointer(this), dwFlags, renderopt, cFormats, rgAdvf?.getPointer(this), rgFormatEtc?.getPointer(this), lpAdviseSink?.getPointer(this), rgdwConnection?.getPointer(this), pClientSite?.getPointer(this), pStg?.getPointer(this), ppvObj?.getPointer(this)) }

fun OleLoad(pStg: CPointer<*>?, riid: CPointer<*>?, pClientSite: CPointer<*>?, ppvObj: CPointer<*>?): Int = proc(procs, 365, "OLE32.dll", "OleLoad").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pStg), address(riid), address(pClientSite), address(ppvObj))

fun OleLoad(pStg: CValuesRef<*>?, riid: CValuesRef<*>?, pClientSite: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { OleLoad(pStg?.getPointer(this), riid?.getPointer(this), pClientSite?.getPointer(this), ppvObj?.getPointer(this)) }

fun OleSave(pPS: CPointer<*>?, pStg: CPointer<*>?, fSameAsLoad: Int): Int = proc(procs, 366, "OLE32.dll", "OleSave").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pPS), address(pStg), fSameAsLoad)

fun OleSave(pPS: CValuesRef<*>?, pStg: CValuesRef<*>?, fSameAsLoad: Int): Int = memScoped { OleSave(pPS?.getPointer(this), pStg?.getPointer(this), fSameAsLoad) }

fun OleLoadFromStream(pStm: CPointer<*>?, iidInterface: CPointer<*>?, ppvObj: CPointer<*>?): Int = proc(procs, 367, "OLE32.dll", "OleLoadFromStream").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pStm), address(iidInterface), address(ppvObj))

fun OleLoadFromStream(pStm: CValuesRef<*>?, iidInterface: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { OleLoadFromStream(pStm?.getPointer(this), iidInterface?.getPointer(this), ppvObj?.getPointer(this)) }

fun OleSaveToStream(pPStm: CPointer<*>?, pStm: CPointer<*>?): Int = proc(procs, 368, "OLE32.dll", "OleSaveToStream").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pPStm), address(pStm))

fun OleSaveToStream(pPStm: CValuesRef<*>?, pStm: CValuesRef<*>?): Int = memScoped { OleSaveToStream(pPStm?.getPointer(this), pStm?.getPointer(this)) }

fun OleSetContainedObject(pUnknown: CPointer<*>?, fContained: Int): Int = proc(procs, 369, "OLE32.dll", "OleSetContainedObject").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pUnknown), fContained)

fun OleSetContainedObject(pUnknown: CValuesRef<*>?, fContained: Int): Int = memScoped { OleSetContainedObject(pUnknown?.getPointer(this), fContained) }

fun OleNoteObjectVisible(pUnknown: CPointer<*>?, fVisible: Int): Int = proc(procs, 370, "ole32.dll", "OleNoteObjectVisible").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pUnknown), fVisible)

fun OleNoteObjectVisible(pUnknown: CValuesRef<*>?, fVisible: Int): Int = memScoped { OleNoteObjectVisible(pUnknown?.getPointer(this), fVisible) }

fun RegisterDragDrop(hwnd: CPointer<*>?, pDropTarget: CPointer<*>?): Int = proc(procs, 371, "OLE32.dll", "RegisterDragDrop").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(pDropTarget))

fun RegisterDragDrop(hwnd: CValuesRef<*>?, pDropTarget: CValuesRef<*>?): Int = memScoped { RegisterDragDrop(hwnd?.getPointer(this), pDropTarget?.getPointer(this)) }

fun RevokeDragDrop(hwnd: CPointer<*>?): Int = proc(procs, 372, "OLE32.dll", "RevokeDragDrop").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd))

fun RevokeDragDrop(hwnd: CValuesRef<*>?): Int = memScoped { RevokeDragDrop(hwnd?.getPointer(this)) }

fun DoDragDrop(pDataObj: CPointer<*>?, pDropSource: CPointer<*>?, dwOKEffects: UInt, pdwEffect: CPointer<*>?): Int = proc(procs, 373, "OLE32.dll", "DoDragDrop").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pDataObj), address(pDropSource), dwOKEffects.toInt(), address(pdwEffect))

fun DoDragDrop(pDataObj: CValuesRef<*>?, pDropSource: CValuesRef<*>?, dwOKEffects: UInt, pdwEffect: CValuesRef<*>?): Int = memScoped { DoDragDrop(pDataObj?.getPointer(this), pDropSource?.getPointer(this), dwOKEffects, pdwEffect?.getPointer(this)) }

fun OleSetClipboard(pDataObj: CPointer<*>?): Int = proc(procs, 374, "OLE32.dll", "OleSetClipboard").toCPointer<CFunction<(Long) -> Int>>()!!(address(pDataObj))

fun OleSetClipboard(pDataObj: CValuesRef<*>?): Int = memScoped { OleSetClipboard(pDataObj?.getPointer(this)) }

fun OleGetClipboard(ppDataObj: CPointer<*>?): Int = proc(procs, 375, "OLE32.dll", "OleGetClipboard").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppDataObj))

fun OleGetClipboard(ppDataObj: CValuesRef<*>?): Int = memScoped { OleGetClipboard(ppDataObj?.getPointer(this)) }

fun OleGetClipboardWithEnterpriseInfo(dataObject: CPointer<*>?, dataEnterpriseId: CPointer<*>?, sourceDescription: CPointer<*>?, targetDescription: CPointer<*>?, dataDescription: CPointer<*>?): Int = proc(procs, 376, "ole32.dll", "OleGetClipboardWithEnterpriseInfo").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(dataObject), address(dataEnterpriseId), address(sourceDescription), address(targetDescription), address(dataDescription))

fun OleGetClipboardWithEnterpriseInfo(dataObject: CValuesRef<*>?, dataEnterpriseId: CValuesRef<*>?, sourceDescription: CValuesRef<*>?, targetDescription: CValuesRef<*>?, dataDescription: CValuesRef<*>?): Int = memScoped { OleGetClipboardWithEnterpriseInfo(dataObject?.getPointer(this), dataEnterpriseId?.getPointer(this), sourceDescription?.getPointer(this), targetDescription?.getPointer(this), dataDescription?.getPointer(this)) }

fun OleFlushClipboard(): Int = proc(procs, 377, "OLE32.dll", "OleFlushClipboard").toCPointer<CFunction<() -> Int>>()!!()

fun OleIsCurrentClipboard(pDataObj: CPointer<*>?): Int = proc(procs, 378, "OLE32.dll", "OleIsCurrentClipboard").toCPointer<CFunction<(Long) -> Int>>()!!(address(pDataObj))

fun OleIsCurrentClipboard(pDataObj: CValuesRef<*>?): Int = memScoped { OleIsCurrentClipboard(pDataObj?.getPointer(this)) }

fun OleCreateMenuDescriptor(hmenuCombined: CPointer<*>?, lpMenuWidths: CPointer<*>?): Long = proc(procs, 379, "OLE32.dll", "OleCreateMenuDescriptor").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hmenuCombined), address(lpMenuWidths))

fun OleCreateMenuDescriptor(hmenuCombined: CValuesRef<*>?, lpMenuWidths: CValuesRef<*>?): Long = memScoped { OleCreateMenuDescriptor(hmenuCombined?.getPointer(this), lpMenuWidths?.getPointer(this)) }

fun OleSetMenuDescriptor(holemenu: Long, hwndFrame: CPointer<*>?, hwndActiveObject: CPointer<*>?, lpFrame: CPointer<*>?, lpActiveObj: CPointer<*>?): Int = proc(procs, 380, "OLE32.dll", "OleSetMenuDescriptor").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(holemenu, address(hwndFrame), address(hwndActiveObject), address(lpFrame), address(lpActiveObj))

fun OleSetMenuDescriptor(holemenu: Long, hwndFrame: CValuesRef<*>?, hwndActiveObject: CValuesRef<*>?, lpFrame: CValuesRef<*>?, lpActiveObj: CValuesRef<*>?): Int = memScoped { OleSetMenuDescriptor(holemenu, hwndFrame?.getPointer(this), hwndActiveObject?.getPointer(this), lpFrame?.getPointer(this), lpActiveObj?.getPointer(this)) }

fun OleDestroyMenuDescriptor(holemenu: Long): Int = proc(procs, 381, "OLE32.dll", "OleDestroyMenuDescriptor").toCPointer<CFunction<(Long) -> Int>>()!!(holemenu)

fun OleTranslateAccelerator(lpFrame: CPointer<*>?, lpFrameInfo: CPointer<*>?, lpmsg: CPointer<*>?): Int = proc(procs, 382, "OLE32.dll", "OleTranslateAccelerator").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpFrame), address(lpFrameInfo), address(lpmsg))

fun OleTranslateAccelerator(lpFrame: CValuesRef<*>?, lpFrameInfo: CValuesRef<*>?, lpmsg: CValuesRef<*>?): Int = memScoped { OleTranslateAccelerator(lpFrame?.getPointer(this), lpFrameInfo?.getPointer(this), lpmsg?.getPointer(this)) }

fun OleDuplicateData(hSrc: CPointer<*>?, cfFormat: UShort, uiFlags: UInt): COpaquePointer? = proc(procs, 383, "OLE32.dll", "OleDuplicateData").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(hSrc), cfFormat.toInt(), uiFlags.toInt()).toCPointer<COpaque>()

fun OleDuplicateData(hSrc: CValuesRef<*>?, cfFormat: UShort, uiFlags: UInt): COpaquePointer? = memScoped { OleDuplicateData(hSrc?.getPointer(this), cfFormat, uiFlags) }

fun OleDraw(pUnknown: CPointer<*>?, dwAspect: UInt, hdcDraw: CPointer<*>?, lprcBounds: CPointer<*>?): Int = proc(procs, 384, "OLE32.dll", "OleDraw").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pUnknown), dwAspect.toInt(), address(hdcDraw), address(lprcBounds))

fun OleDraw(pUnknown: CValuesRef<*>?, dwAspect: UInt, hdcDraw: CValuesRef<*>?, lprcBounds: CValuesRef<*>?): Int = memScoped { OleDraw(pUnknown?.getPointer(this), dwAspect, hdcDraw?.getPointer(this), lprcBounds?.getPointer(this)) }

fun OleRun(pUnknown: CPointer<*>?): Int = proc(procs, 385, "OLE32.dll", "OleRun").toCPointer<CFunction<(Long) -> Int>>()!!(address(pUnknown))

fun OleRun(pUnknown: CValuesRef<*>?): Int = memScoped { OleRun(pUnknown?.getPointer(this)) }

fun OleIsRunning(pObject: CPointer<*>?): Int = proc(procs, 386, "OLE32.dll", "OleIsRunning").toCPointer<CFunction<(Long) -> Int>>()!!(address(pObject))

fun OleIsRunning(pObject: CValuesRef<*>?): Int = memScoped { OleIsRunning(pObject?.getPointer(this)) }

fun OleLockRunning(pUnknown: CPointer<*>?, fLock: Int, fLastUnlockCloses: Int): Int = proc(procs, 387, "OLE32.dll", "OleLockRunning").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(pUnknown), fLock, fLastUnlockCloses)

fun OleLockRunning(pUnknown: CValuesRef<*>?, fLock: Int, fLastUnlockCloses: Int): Int = memScoped { OleLockRunning(pUnknown?.getPointer(this), fLock, fLastUnlockCloses) }

fun ReleaseStgMedium(param0: CPointer<*>?): Unit = proc(procs, 388, "OLE32.dll", "ReleaseStgMedium").toCPointer<CFunction<(Long) -> Unit>>()!!(address(param0))

fun ReleaseStgMedium(param0: CValuesRef<*>?): Unit = memScoped { ReleaseStgMedium(param0?.getPointer(this)) }

fun CreateOleAdviseHolder(ppOAHolder: CPointer<*>?): Int = proc(procs, 389, "OLE32.dll", "CreateOleAdviseHolder").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppOAHolder))

fun CreateOleAdviseHolder(ppOAHolder: CValuesRef<*>?): Int = memScoped { CreateOleAdviseHolder(ppOAHolder?.getPointer(this)) }

fun OleCreateDefaultHandler(clsid: CPointer<*>?, pUnkOuter: CPointer<*>?, riid: CPointer<*>?, lplpObj: CPointer<*>?): Int = proc(procs, 390, "ole32.dll", "OleCreateDefaultHandler").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(clsid), address(pUnkOuter), address(riid), address(lplpObj))

fun OleCreateDefaultHandler(clsid: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?, riid: CValuesRef<*>?, lplpObj: CValuesRef<*>?): Int = memScoped { OleCreateDefaultHandler(clsid?.getPointer(this), pUnkOuter?.getPointer(this), riid?.getPointer(this), lplpObj?.getPointer(this)) }

fun OleCreateEmbeddingHelper(clsid: CPointer<*>?, pUnkOuter: CPointer<*>?, flags: UInt, pCF: CPointer<*>?, riid: CPointer<*>?, lplpObj: CPointer<*>?): Int = proc(procs, 391, "OLE32.dll", "OleCreateEmbeddingHelper").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(clsid), address(pUnkOuter), flags.toInt(), address(pCF), address(riid), address(lplpObj))

fun OleCreateEmbeddingHelper(clsid: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?, flags: UInt, pCF: CValuesRef<*>?, riid: CValuesRef<*>?, lplpObj: CValuesRef<*>?): Int = memScoped { OleCreateEmbeddingHelper(clsid?.getPointer(this), pUnkOuter?.getPointer(this), flags, pCF?.getPointer(this), riid?.getPointer(this), lplpObj?.getPointer(this)) }

fun IsAccelerator(hAccel: CPointer<*>?, cAccelEntries: Int, lpMsg: CPointer<*>?, lpwCmd: CPointer<*>?): Int = proc(procs, 392, "OLE32.dll", "IsAccelerator").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hAccel), cAccelEntries, address(lpMsg), address(lpwCmd))

fun IsAccelerator(hAccel: CValuesRef<*>?, cAccelEntries: Int, lpMsg: CValuesRef<*>?, lpwCmd: CValuesRef<*>?): Int = memScoped { IsAccelerator(hAccel?.getPointer(this), cAccelEntries, lpMsg?.getPointer(this), lpwCmd?.getPointer(this)) }

fun OleGetIconOfFile(lpszPath: CPointer<*>?, fUseFileAsLabel: Int): COpaquePointer? = proc(procs, 393, "ole32.dll", "OleGetIconOfFile").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(lpszPath), fUseFileAsLabel).toCPointer<COpaque>()

fun OleGetIconOfFile(lpszPath: CValuesRef<*>?, fUseFileAsLabel: Int): COpaquePointer? = memScoped { OleGetIconOfFile(lpszPath?.getPointer(this), fUseFileAsLabel) }

fun OleGetIconOfClass(rclsid: CPointer<*>?, lpszLabel: CPointer<*>?, fUseTypeAsLabel: Int): COpaquePointer? = proc(procs, 394, "OLE32.dll", "OleGetIconOfClass").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(rclsid), address(lpszLabel), fUseTypeAsLabel).toCPointer<COpaque>()

fun OleGetIconOfClass(rclsid: CValuesRef<*>?, lpszLabel: CValuesRef<*>?, fUseTypeAsLabel: Int): COpaquePointer? = memScoped { OleGetIconOfClass(rclsid?.getPointer(this), lpszLabel?.getPointer(this), fUseTypeAsLabel) }

fun OleMetafilePictFromIconAndLabel(hIcon: CPointer<*>?, lpszLabel: CPointer<*>?, lpszSourceFile: CPointer<*>?, iIconIndex: UInt): COpaquePointer? = proc(procs, 395, "ole32.dll", "OleMetafilePictFromIconAndLabel").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(hIcon), address(lpszLabel), address(lpszSourceFile), iIconIndex.toInt()).toCPointer<COpaque>()

fun OleMetafilePictFromIconAndLabel(hIcon: CValuesRef<*>?, lpszLabel: CValuesRef<*>?, lpszSourceFile: CValuesRef<*>?, iIconIndex: UInt): COpaquePointer? = memScoped { OleMetafilePictFromIconAndLabel(hIcon?.getPointer(this), lpszLabel?.getPointer(this), lpszSourceFile?.getPointer(this), iIconIndex) }

fun OleRegGetUserType(clsid: CPointer<*>?, dwFormOfType: UInt, pszUserType: CPointer<*>?): Int = proc(procs, 396, "OLE32.dll", "OleRegGetUserType").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(clsid), dwFormOfType.toInt(), address(pszUserType))

fun OleRegGetUserType(clsid: CValuesRef<*>?, dwFormOfType: UInt, pszUserType: CValuesRef<*>?): Int = memScoped { OleRegGetUserType(clsid?.getPointer(this), dwFormOfType, pszUserType?.getPointer(this)) }

fun OleRegGetMiscStatus(clsid: CPointer<*>?, dwAspect: UInt, pdwStatus: CPointer<*>?): Int = proc(procs, 397, "OLE32.dll", "OleRegGetMiscStatus").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(clsid), dwAspect.toInt(), address(pdwStatus))

fun OleRegGetMiscStatus(clsid: CValuesRef<*>?, dwAspect: UInt, pdwStatus: CValuesRef<*>?): Int = memScoped { OleRegGetMiscStatus(clsid?.getPointer(this), dwAspect, pdwStatus?.getPointer(this)) }

fun OleRegEnumFormatEtc(clsid: CPointer<*>?, dwDirection: UInt, ppenum: CPointer<*>?): Int = proc(procs, 398, "ole32.dll", "OleRegEnumFormatEtc").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(clsid), dwDirection.toInt(), address(ppenum))

fun OleRegEnumFormatEtc(clsid: CValuesRef<*>?, dwDirection: UInt, ppenum: CValuesRef<*>?): Int = memScoped { OleRegEnumFormatEtc(clsid?.getPointer(this), dwDirection, ppenum?.getPointer(this)) }

fun OleRegEnumVerbs(clsid: CPointer<*>?, ppenum: CPointer<*>?): Int = proc(procs, 399, "OLE32.dll", "OleRegEnumVerbs").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(clsid), address(ppenum))

fun OleRegEnumVerbs(clsid: CValuesRef<*>?, ppenum: CValuesRef<*>?): Int = memScoped { OleRegEnumVerbs(clsid?.getPointer(this), ppenum?.getPointer(this)) }

fun OleConvertOLESTREAMToIStorage2(lpolestream: CPointer<*>?, pstg: CPointer<*>?, ptd: CPointer<*>?, opt: UInt, pvCallbackContext: CPointer<*>?, pQueryConvertOLELinkCallback: CPointer<*>?): Int = proc(procs, 400, "ole32.dll", "OleConvertOLESTREAMToIStorage2").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(lpolestream), address(pstg), address(ptd), opt.toInt(), address(pvCallbackContext), address(pQueryConvertOLELinkCallback))

fun OleConvertOLESTREAMToIStorage2(lpolestream: CValuesRef<*>?, pstg: CValuesRef<*>?, ptd: CValuesRef<*>?, opt: UInt, pvCallbackContext: CValuesRef<*>?, pQueryConvertOLELinkCallback: CValuesRef<*>?): Int = memScoped { OleConvertOLESTREAMToIStorage2(lpolestream?.getPointer(this), pstg?.getPointer(this), ptd?.getPointer(this), opt, pvCallbackContext?.getPointer(this), pQueryConvertOLELinkCallback?.getPointer(this)) }

fun OleDoAutoConvert(pStg: CPointer<*>?, pClsidNew: CPointer<*>?): Int = proc(procs, 401, "ole32.dll", "OleDoAutoConvert").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pStg), address(pClsidNew))

fun OleDoAutoConvert(pStg: CValuesRef<*>?, pClsidNew: CValuesRef<*>?): Int = memScoped { OleDoAutoConvert(pStg?.getPointer(this), pClsidNew?.getPointer(this)) }

fun OleGetAutoConvert(clsidOld: CPointer<*>?, pClsidNew: CPointer<*>?): Int = proc(procs, 402, "OLE32.dll", "OleGetAutoConvert").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(clsidOld), address(pClsidNew))

fun OleGetAutoConvert(clsidOld: CValuesRef<*>?, pClsidNew: CValuesRef<*>?): Int = memScoped { OleGetAutoConvert(clsidOld?.getPointer(this), pClsidNew?.getPointer(this)) }

fun OleSetAutoConvert(clsidOld: CPointer<*>?, clsidNew: CPointer<*>?): Int = proc(procs, 403, "ole32.dll", "OleSetAutoConvert").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(clsidOld), address(clsidNew))

fun OleSetAutoConvert(clsidOld: CValuesRef<*>?, clsidNew: CValuesRef<*>?): Int = memScoped { OleSetAutoConvert(clsidOld?.getPointer(this), clsidNew?.getPointer(this)) }

fun OleConvertOLESTREAMToIStorageEx2(polestm: CPointer<*>?, pstg: CPointer<*>?, pcfFormat: CPointer<*>?, plwWidth: CPointer<*>?, plHeight: CPointer<*>?, pdwSize: CPointer<*>?, pmedium: CPointer<*>?, opt: UInt, pvCallbackContext: CPointer<*>?, pQueryConvertOLELinkCallback: CPointer<*>?): Int = proc(procs, 404, "ole32.dll", "OleConvertOLESTREAMToIStorageEx2").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(polestm), address(pstg), address(pcfFormat), address(plwWidth), address(plHeight), address(pdwSize), address(pmedium), opt.toInt(), address(pvCallbackContext), address(pQueryConvertOLELinkCallback))

fun OleConvertOLESTREAMToIStorageEx2(polestm: CValuesRef<*>?, pstg: CValuesRef<*>?, pcfFormat: CValuesRef<*>?, plwWidth: CValuesRef<*>?, plHeight: CValuesRef<*>?, pdwSize: CValuesRef<*>?, pmedium: CValuesRef<*>?, opt: UInt, pvCallbackContext: CValuesRef<*>?, pQueryConvertOLELinkCallback: CValuesRef<*>?): Int = memScoped { OleConvertOLESTREAMToIStorageEx2(polestm?.getPointer(this), pstg?.getPointer(this), pcfFormat?.getPointer(this), plwWidth?.getPointer(this), plHeight?.getPointer(this), pdwSize?.getPointer(this), pmedium?.getPointer(this), opt, pvCallbackContext?.getPointer(this), pQueryConvertOLELinkCallback?.getPointer(this)) }

fun HRGN_UserSize(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 405, "OLE32.dll", "HRGN_UserSize").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HRGN_UserSize(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HRGN_UserSize(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HRGN_UserMarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 406, "OLE32.dll", "HRGN_UserMarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HRGN_UserMarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HRGN_UserMarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HRGN_UserUnmarshal(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 407, "OLE32.dll", "HRGN_UserUnmarshal").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HRGN_UserUnmarshal(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HRGN_UserUnmarshal(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HRGN_UserFree(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 408, "OLE32.dll", "HRGN_UserFree").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HRGN_UserFree(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HRGN_UserFree(param0?.getPointer(this), param1?.getPointer(this)) }

fun HRGN_UserSize64(param0: CPointer<*>?, param1: UInt, param2: CPointer<*>?): UInt = proc(procs, 409, "api-ms-win-core-marshal-l1-1-0.dll", "HRGN_UserSize64").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(param0), param1.toInt(), address(param2)).toUInt()

fun HRGN_UserSize64(param0: CValuesRef<*>?, param1: UInt, param2: CValuesRef<*>?): UInt = memScoped { HRGN_UserSize64(param0?.getPointer(this), param1, param2?.getPointer(this)) }

fun HRGN_UserMarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 410, "api-ms-win-core-marshal-l1-1-0.dll", "HRGN_UserMarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HRGN_UserMarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HRGN_UserMarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HRGN_UserUnmarshal64(param0: CPointer<*>?, param1: CPointer<*>?, param2: CPointer<*>?): COpaquePointer? = proc(procs, 411, "api-ms-win-core-marshal-l1-1-0.dll", "HRGN_UserUnmarshal64").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(param0), address(param1), address(param2)).toCPointer<COpaque>()

fun HRGN_UserUnmarshal64(param0: CValuesRef<*>?, param1: CValuesRef<*>?, param2: CValuesRef<*>?): COpaquePointer? = memScoped { HRGN_UserUnmarshal64(param0?.getPointer(this), param1?.getPointer(this), param2?.getPointer(this)) }

fun HRGN_UserFree64(param0: CPointer<*>?, param1: CPointer<*>?): Unit = proc(procs, 412, "api-ms-win-core-marshal-l1-1-0.dll", "HRGN_UserFree64").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(param0), address(param1))

fun HRGN_UserFree64(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Unit = memScoped { HRGN_UserFree64(param0?.getPointer(this), param1?.getPointer(this)) }

fun OleCreatePropertyFrame(hwndOwner: CPointer<*>?, x: UInt, y: UInt, lpszCaption: CPointer<*>?, cObjects: UInt, ppUnk: CPointer<*>?, cPages: UInt, pPageClsID: CPointer<*>?, lcid: UInt, dwReserved: UInt, pvReserved: CPointer<*>?): Int = proc(procs, 413, "OLEAUT32.dll", "OleCreatePropertyFrame").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(hwndOwner), x.toInt(), y.toInt(), address(lpszCaption), cObjects.toInt(), address(ppUnk), cPages.toInt(), address(pPageClsID), lcid.toInt(), dwReserved.toInt(), address(pvReserved))

fun OleCreatePropertyFrame(hwndOwner: CValuesRef<*>?, x: UInt, y: UInt, lpszCaption: CValuesRef<*>?, cObjects: UInt, ppUnk: CValuesRef<*>?, cPages: UInt, pPageClsID: CValuesRef<*>?, lcid: UInt, dwReserved: UInt, pvReserved: CValuesRef<*>?): Int = memScoped { OleCreatePropertyFrame(hwndOwner?.getPointer(this), x, y, lpszCaption?.getPointer(this), cObjects, ppUnk?.getPointer(this), cPages, pPageClsID?.getPointer(this), lcid, dwReserved, pvReserved?.getPointer(this)) }

fun OleCreatePropertyFrameIndirect(lpParams: CPointer<*>?): Int = proc(procs, 414, "OLEAUT32.dll", "OleCreatePropertyFrameIndirect").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpParams))

fun OleCreatePropertyFrameIndirect(lpParams: CValuesRef<*>?): Int = memScoped { OleCreatePropertyFrameIndirect(lpParams?.getPointer(this)) }

fun OleTranslateColor(clr: UInt, hpal: CPointer<*>?, lpcolorref: CPointer<*>?): Int = proc(procs, 415, "OLEAUT32.dll", "OleTranslateColor").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(clr.toInt(), address(hpal), address(lpcolorref))

fun OleTranslateColor(clr: UInt, hpal: CValuesRef<*>?, lpcolorref: CValuesRef<*>?): Int = memScoped { OleTranslateColor(clr, hpal?.getPointer(this), lpcolorref?.getPointer(this)) }

fun OleCreateFontIndirect(lpFontDesc: CPointer<*>?, riid: CPointer<*>?, lplpvObj: CPointer<*>?): Int = proc(procs, 416, "OLEAUT32.dll", "OleCreateFontIndirect").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpFontDesc), address(riid), address(lplpvObj))

fun OleCreateFontIndirect(lpFontDesc: CValuesRef<*>?, riid: CValuesRef<*>?, lplpvObj: CValuesRef<*>?): Int = memScoped { OleCreateFontIndirect(lpFontDesc?.getPointer(this), riid?.getPointer(this), lplpvObj?.getPointer(this)) }

fun OleCreatePictureIndirect(lpPictDesc: CPointer<*>?, riid: CPointer<*>?, fOwn: Int, lplpvObj: CPointer<*>?): Int = proc(procs, 417, "OLEAUT32.dll", "OleCreatePictureIndirect").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(lpPictDesc), address(riid), fOwn, address(lplpvObj))

fun OleCreatePictureIndirect(lpPictDesc: CValuesRef<*>?, riid: CValuesRef<*>?, fOwn: Int, lplpvObj: CValuesRef<*>?): Int = memScoped { OleCreatePictureIndirect(lpPictDesc?.getPointer(this), riid?.getPointer(this), fOwn, lplpvObj?.getPointer(this)) }

fun OleLoadPicture(lpstream: CPointer<*>?, lSize: Int, fRunmode: Int, riid: CPointer<*>?, lplpvObj: CPointer<*>?): Int = proc(procs, 418, "OLEAUT32.dll", "OleLoadPicture").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(lpstream), lSize, fRunmode, address(riid), address(lplpvObj))

fun OleLoadPicture(lpstream: CValuesRef<*>?, lSize: Int, fRunmode: Int, riid: CValuesRef<*>?, lplpvObj: CValuesRef<*>?): Int = memScoped { OleLoadPicture(lpstream?.getPointer(this), lSize, fRunmode, riid?.getPointer(this), lplpvObj?.getPointer(this)) }

fun OleLoadPictureEx(lpstream: CPointer<*>?, lSize: Int, fRunmode: Int, riid: CPointer<*>?, xSizeDesired: UInt, ySizeDesired: UInt, dwFlags: UInt, lplpvObj: CPointer<*>?): Int = proc(procs, 419, "OLEAUT32.dll", "OleLoadPictureEx").toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Int, Long) -> Int>>()!!(address(lpstream), lSize, fRunmode, address(riid), xSizeDesired.toInt(), ySizeDesired.toInt(), dwFlags.toInt(), address(lplpvObj))

fun OleLoadPictureEx(lpstream: CValuesRef<*>?, lSize: Int, fRunmode: Int, riid: CValuesRef<*>?, xSizeDesired: UInt, ySizeDesired: UInt, dwFlags: UInt, lplpvObj: CValuesRef<*>?): Int = memScoped { OleLoadPictureEx(lpstream?.getPointer(this), lSize, fRunmode, riid?.getPointer(this), xSizeDesired, ySizeDesired, dwFlags, lplpvObj?.getPointer(this)) }

fun OleLoadPicturePath(szURLorPath: CPointer<*>?, punkCaller: CPointer<*>?, dwReserved: UInt, clrReserved: UInt, riid: CPointer<*>?, ppvRet: CPointer<*>?): Int = proc(procs, 420, "OLEAUT32.dll", "OleLoadPicturePath").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(szURLorPath), address(punkCaller), dwReserved.toInt(), clrReserved.toInt(), address(riid), address(ppvRet))

fun OleLoadPicturePath(szURLorPath: CValuesRef<*>?, punkCaller: CValuesRef<*>?, dwReserved: UInt, clrReserved: UInt, riid: CValuesRef<*>?, ppvRet: CValuesRef<*>?): Int = memScoped { OleLoadPicturePath(szURLorPath?.getPointer(this), punkCaller?.getPointer(this), dwReserved, clrReserved, riid?.getPointer(this), ppvRet?.getPointer(this)) }

fun OleLoadPictureFile(varFileName: CValue<windows.win32.system.variant.VARIANT>, lplpdispPicture: CPointer<*>?): Int = memScoped { proc(procs, 421, "OLEAUT32.dll", "OleLoadPictureFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(varFileName.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(lplpdispPicture)) }

fun OleLoadPictureFile(varFileName: CValue<windows.win32.system.variant.VARIANT>, lplpdispPicture: CValuesRef<*>?): Int = memScoped { OleLoadPictureFile(varFileName, lplpdispPicture?.getPointer(this)) }

fun OleLoadPictureFileEx(varFileName: CValue<windows.win32.system.variant.VARIANT>, xSizeDesired: UInt, ySizeDesired: UInt, dwFlags: UInt, lplpdispPicture: CPointer<*>?): Int = memScoped { proc(procs, 422, "OLEAUT32.dll", "OleLoadPictureFileEx").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(byValue(varFileName.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), xSizeDesired.toInt(), ySizeDesired.toInt(), dwFlags.toInt(), address(lplpdispPicture)) }

fun OleLoadPictureFileEx(varFileName: CValue<windows.win32.system.variant.VARIANT>, xSizeDesired: UInt, ySizeDesired: UInt, dwFlags: UInt, lplpdispPicture: CValuesRef<*>?): Int = memScoped { OleLoadPictureFileEx(varFileName, xSizeDesired, ySizeDesired, dwFlags, lplpdispPicture?.getPointer(this)) }

fun OleSavePictureFile(lpdispPicture: CPointer<*>?, bstrFileName: CPointer<*>?): Int = proc(procs, 423, "OLEAUT32.dll", "OleSavePictureFile").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpdispPicture), address(bstrFileName))

fun OleSavePictureFile(lpdispPicture: CValuesRef<*>?, bstrFileName: CValuesRef<*>?): Int = memScoped { OleSavePictureFile(lpdispPicture?.getPointer(this), bstrFileName?.getPointer(this)) }

fun OleIconToCursor(hinstExe: CPointer<*>?, hIcon: CPointer<*>?): COpaquePointer? = proc(procs, 424, "OLEAUT32.dll", "OleIconToCursor").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hinstExe), address(hIcon)).toCPointer<COpaque>()

fun OleIconToCursor(hinstExe: CValuesRef<*>?, hIcon: CValuesRef<*>?): COpaquePointer? = memScoped { OleIconToCursor(hinstExe?.getPointer(this), hIcon?.getPointer(this)) }

fun OleUIAddVerbMenuW(lpOleObj: CPointer<*>?, lpszShortType: CPointer<*>?, hMenu: CPointer<*>?, uPos: UInt, uIDVerbMin: UInt, uIDVerbMax: UInt, bAddConvert: Int, idConvert: UInt, lphMenu: CPointer<*>?): Int = proc(procs, 425, "oledlg.dll", "OleUIAddVerbMenuW").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(lpOleObj), address(lpszShortType), address(hMenu), uPos.toInt(), uIDVerbMin.toInt(), uIDVerbMax.toInt(), bAddConvert, idConvert.toInt(), address(lphMenu))

fun OleUIAddVerbMenuW(lpOleObj: CValuesRef<*>?, lpszShortType: CValuesRef<*>?, hMenu: CValuesRef<*>?, uPos: UInt, uIDVerbMin: UInt, uIDVerbMax: UInt, bAddConvert: Int, idConvert: UInt, lphMenu: CValuesRef<*>?): Int = memScoped { OleUIAddVerbMenuW(lpOleObj?.getPointer(this), lpszShortType?.getPointer(this), hMenu?.getPointer(this), uPos, uIDVerbMin, uIDVerbMax, bAddConvert, idConvert, lphMenu?.getPointer(this)) }

fun OleUIAddVerbMenuA(lpOleObj: CPointer<*>?, lpszShortType: CPointer<*>?, hMenu: CPointer<*>?, uPos: UInt, uIDVerbMin: UInt, uIDVerbMax: UInt, bAddConvert: Int, idConvert: UInt, lphMenu: CPointer<*>?): Int = proc(procs, 426, "oledlg.dll", "OleUIAddVerbMenuA").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(lpOleObj), address(lpszShortType), address(hMenu), uPos.toInt(), uIDVerbMin.toInt(), uIDVerbMax.toInt(), bAddConvert, idConvert.toInt(), address(lphMenu))

fun OleUIAddVerbMenuA(lpOleObj: CValuesRef<*>?, lpszShortType: CValuesRef<*>?, hMenu: CValuesRef<*>?, uPos: UInt, uIDVerbMin: UInt, uIDVerbMax: UInt, bAddConvert: Int, idConvert: UInt, lphMenu: CValuesRef<*>?): Int = memScoped { OleUIAddVerbMenuA(lpOleObj?.getPointer(this), lpszShortType?.getPointer(this), hMenu?.getPointer(this), uPos, uIDVerbMin, uIDVerbMax, bAddConvert, idConvert, lphMenu?.getPointer(this)) }

fun OleUIInsertObjectW(param0: CPointer<*>?): UInt = proc(procs, 427, "oledlg.dll", "OleUIInsertObjectW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun OleUIInsertObjectW(param0: CValuesRef<*>?): UInt = memScoped { OleUIInsertObjectW(param0?.getPointer(this)) }

fun OleUIInsertObjectA(param0: CPointer<*>?): UInt = proc(procs, 428, "oledlg.dll", "OleUIInsertObjectA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun OleUIInsertObjectA(param0: CValuesRef<*>?): UInt = memScoped { OleUIInsertObjectA(param0?.getPointer(this)) }

fun OleUIPasteSpecialW(param0: CPointer<*>?): UInt = proc(procs, 429, "oledlg.dll", "OleUIPasteSpecialW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun OleUIPasteSpecialW(param0: CValuesRef<*>?): UInt = memScoped { OleUIPasteSpecialW(param0?.getPointer(this)) }

fun OleUIPasteSpecialA(param0: CPointer<*>?): UInt = proc(procs, 430, "oledlg.dll", "OleUIPasteSpecialA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun OleUIPasteSpecialA(param0: CValuesRef<*>?): UInt = memScoped { OleUIPasteSpecialA(param0?.getPointer(this)) }

fun OleUIEditLinksW(param0: CPointer<*>?): UInt = proc(procs, 431, "oledlg.dll", "OleUIEditLinksW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun OleUIEditLinksW(param0: CValuesRef<*>?): UInt = memScoped { OleUIEditLinksW(param0?.getPointer(this)) }

fun OleUIEditLinksA(param0: CPointer<*>?): UInt = proc(procs, 432, "oledlg.dll", "OleUIEditLinksA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun OleUIEditLinksA(param0: CValuesRef<*>?): UInt = memScoped { OleUIEditLinksA(param0?.getPointer(this)) }

fun OleUIChangeIconW(param0: CPointer<*>?): UInt = proc(procs, 433, "oledlg.dll", "OleUIChangeIconW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun OleUIChangeIconW(param0: CValuesRef<*>?): UInt = memScoped { OleUIChangeIconW(param0?.getPointer(this)) }

fun OleUIChangeIconA(param0: CPointer<*>?): UInt = proc(procs, 434, "oledlg.dll", "OleUIChangeIconA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun OleUIChangeIconA(param0: CValuesRef<*>?): UInt = memScoped { OleUIChangeIconA(param0?.getPointer(this)) }

fun OleUIConvertW(param0: CPointer<*>?): UInt = proc(procs, 435, "oledlg.dll", "OleUIConvertW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun OleUIConvertW(param0: CValuesRef<*>?): UInt = memScoped { OleUIConvertW(param0?.getPointer(this)) }

fun OleUIConvertA(param0: CPointer<*>?): UInt = proc(procs, 436, "oledlg.dll", "OleUIConvertA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun OleUIConvertA(param0: CValuesRef<*>?): UInt = memScoped { OleUIConvertA(param0?.getPointer(this)) }

fun OleUICanConvertOrActivateAs(rClsid: CPointer<*>?, fIsLinkedObject: Int, wFormat: UShort): Int = proc(procs, 437, "oledlg.dll", "OleUICanConvertOrActivateAs").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(rClsid), fIsLinkedObject, wFormat.toInt())

fun OleUICanConvertOrActivateAs(rClsid: CValuesRef<*>?, fIsLinkedObject: Int, wFormat: UShort): Int = memScoped { OleUICanConvertOrActivateAs(rClsid?.getPointer(this), fIsLinkedObject, wFormat) }

fun OleUIBusyW(param0: CPointer<*>?): UInt = proc(procs, 438, "oledlg.dll", "OleUIBusyW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun OleUIBusyW(param0: CValuesRef<*>?): UInt = memScoped { OleUIBusyW(param0?.getPointer(this)) }

fun OleUIBusyA(param0: CPointer<*>?): UInt = proc(procs, 439, "oledlg.dll", "OleUIBusyA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun OleUIBusyA(param0: CValuesRef<*>?): UInt = memScoped { OleUIBusyA(param0?.getPointer(this)) }

fun OleUIChangeSourceW(param0: CPointer<*>?): UInt = proc(procs, 440, "oledlg.dll", "OleUIChangeSourceW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun OleUIChangeSourceW(param0: CValuesRef<*>?): UInt = memScoped { OleUIChangeSourceW(param0?.getPointer(this)) }

fun OleUIChangeSourceA(param0: CPointer<*>?): UInt = proc(procs, 441, "oledlg.dll", "OleUIChangeSourceA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun OleUIChangeSourceA(param0: CValuesRef<*>?): UInt = memScoped { OleUIChangeSourceA(param0?.getPointer(this)) }

fun OleUIObjectPropertiesW(param0: CPointer<*>?): UInt = proc(procs, 442, "oledlg.dll", "OleUIObjectPropertiesW").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun OleUIObjectPropertiesW(param0: CValuesRef<*>?): UInt = memScoped { OleUIObjectPropertiesW(param0?.getPointer(this)) }

fun OleUIObjectPropertiesA(param0: CPointer<*>?): UInt = proc(procs, 443, "oledlg.dll", "OleUIObjectPropertiesA").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0)).toUInt()

fun OleUIObjectPropertiesA(param0: CValuesRef<*>?): UInt = memScoped { OleUIObjectPropertiesA(param0?.getPointer(this)) }

fun OleUIPromptUserW(nTemplate: Int, hwndParent: CPointer<*>?): Int = proc(procs, 444, "oledlg.dll", "OleUIPromptUserW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(nTemplate, address(hwndParent))

fun OleUIPromptUserW(nTemplate: Int, hwndParent: CValuesRef<*>?): Int = memScoped { OleUIPromptUserW(nTemplate, hwndParent?.getPointer(this)) }

fun OleUIPromptUserA(nTemplate: Int, hwndParent: CPointer<*>?): Int = proc(procs, 445, "oledlg.dll", "OleUIPromptUserA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(nTemplate, address(hwndParent))

fun OleUIPromptUserA(nTemplate: Int, hwndParent: CValuesRef<*>?): Int = memScoped { OleUIPromptUserA(nTemplate, hwndParent?.getPointer(this)) }

fun OleUIUpdateLinksW(lpOleUILinkCntr: CPointer<*>?, hwndParent: CPointer<*>?, lpszTitle: CPointer<*>?, cLinks: Int): Int = proc(procs, 446, "oledlg.dll", "OleUIUpdateLinksW").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(lpOleUILinkCntr), address(hwndParent), address(lpszTitle), cLinks)

fun OleUIUpdateLinksW(lpOleUILinkCntr: CValuesRef<*>?, hwndParent: CValuesRef<*>?, lpszTitle: CValuesRef<*>?, cLinks: Int): Int = memScoped { OleUIUpdateLinksW(lpOleUILinkCntr?.getPointer(this), hwndParent?.getPointer(this), lpszTitle?.getPointer(this), cLinks) }

fun OleUIUpdateLinksA(lpOleUILinkCntr: CPointer<*>?, hwndParent: CPointer<*>?, lpszTitle: CPointer<*>?, cLinks: Int): Int = proc(procs, 447, "oledlg.dll", "OleUIUpdateLinksA").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(lpOleUILinkCntr), address(hwndParent), address(lpszTitle), cLinks)

fun OleUIUpdateLinksA(lpOleUILinkCntr: CValuesRef<*>?, hwndParent: CValuesRef<*>?, lpszTitle: CValuesRef<*>?, cLinks: Int): Int = memScoped { OleUIUpdateLinksA(lpOleUILinkCntr?.getPointer(this), hwndParent?.getPointer(this), lpszTitle?.getPointer(this), cLinks) }

typealias BINDSPEED = Int

const val BINDSPEED_INDEFINITE: Int = 1

const val BINDSPEED_MODERATE: Int = 2

const val BINDSPEED_IMMEDIATE: Int = 3

typealias BUSY_DIALOG_FLAGS = UInt

const val BZ_DISABLECANCELBUTTON: UInt = 0x1u

const val BZ_DISABLESWITCHTOBUTTON: UInt = 0x2u

const val BZ_DISABLERETRYBUTTON: UInt = 0x4u

const val BZ_NOTRESPONDINGDIALOG: UInt = 0x8u

class CADWORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CALPOLESTR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CAUUID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cElems: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pElems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias CHANGEKIND = Int

const val CHANGEKIND_ADDMEMBER: Int = 0

const val CHANGEKIND_DELETEMEMBER: Int = 1

const val CHANGEKIND_SETNAMES: Int = 2

const val CHANGEKIND_SETDOCUMENTATION: Int = 3

const val CHANGEKIND_GENERAL: Int = 4

const val CHANGEKIND_INVALIDATE: Int = 5

const val CHANGEKIND_CHANGEFAILED: Int = 6

const val CHANGEKIND_MAX: Int = 7

typealias CHANGE_ICON_FLAGS = UInt

const val CIF_SHOWHELP: UInt = 0x1u

const val CIF_SELECTCURRENT: UInt = 0x2u

const val CIF_SELECTDEFAULT: UInt = 0x4u

const val CIF_SELECTFROMFILE: UInt = 0x8u

const val CIF_USEICONEXE: UInt = 0x10u

typealias CHANGE_SOURCE_FLAGS = UInt

const val CSF_SHOWHELP: UInt = 0x1u

const val CSF_VALIDSOURCE: UInt = 0x2u

const val CSF_ONLYGETSOURCE: UInt = 0x4u

const val CSF_EXPLORER: UInt = 0x8u

class CLEANLOCALSTORAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pInterface: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pStorage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias CLIPBOARD_FORMAT = UShort

const val CF_TEXT: UShort = 1u

const val CF_BITMAP: UShort = 2u

const val CF_METAFILEPICT: UShort = 3u

const val CF_SYLK: UShort = 4u

const val CF_DIF: UShort = 5u

const val CF_TIFF: UShort = 6u

const val CF_OEMTEXT: UShort = 7u

const val CF_DIB: UShort = 8u

const val CF_PALETTE: UShort = 9u

const val CF_PENDATA: UShort = 10u

const val CF_RIFF: UShort = 11u

const val CF_WAVE: UShort = 12u

const val CF_UNICODETEXT: UShort = 13u

const val CF_ENHMETAFILE: UShort = 14u

const val CF_HDROP: UShort = 15u

const val CF_LOCALE: UShort = 16u

const val CF_DIBV5: UShort = 17u

const val CF_MAX: UShort = 18u

const val CF_OWNERDISPLAY: UShort = 128u

const val CF_DSPTEXT: UShort = 129u

const val CF_DSPBITMAP: UShort = 130u

const val CF_DSPMETAFILEPICT: UShort = 131u

const val CF_DSPENHMETAFILE: UShort = 142u

const val CF_PRIVATEFIRST: UShort = 512u

const val CF_PRIVATELAST: UShort = 767u

const val CF_GDIOBJFIRST: UShort = 768u

const val CF_GDIOBJLAST: UShort = 1023u

class CONTROLINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hAccel: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cAccel: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias CTRLINFO = Int

const val CTRLINFO_EATS_RETURN: Int = 1

const val CTRLINFO_EATS_ESCAPE: Int = 2

typealias DISCARDCACHE = Int

const val DISCARDCACHE_SAVEIFDIRTY: Int = 0

const val DISCARDCACHE_NOSAVE: Int = 1

typealias DOCMISC = Int

const val DOCMISC_CANCREATEMULTIPLEVIEWS: Int = 1

const val DOCMISC_SUPPORTCOMPLEXRECTANGLES: Int = 2

const val DOCMISC_CANTOPENEDIT: Int = 4

const val DOCMISC_NOFILESUPPORT: Int = 8

typealias DROPEFFECT = UInt

const val DROPEFFECT_NONE: UInt = 0x0u

const val DROPEFFECT_COPY: UInt = 0x1u

const val DROPEFFECT_MOVE: UInt = 0x2u

const val DROPEFFECT_LINK: UInt = 0x4u

const val DROPEFFECT_SCROLL: UInt = 0x80000000u

class DVASPECTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias DVASPECTINFOFLAG = Int

const val DVASPECTINFOFLAG_CANOPTIMIZE: Int = 1

class DVEXTENTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwExtentMode: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val sizelProposed: platform.windows.SIZE get() = memberAt(8L)
}

typealias DVEXTENTMODE = Int

const val DVEXTENT_CONTENT: Int = 0

const val DVEXTENT_INTEGRAL: Int = 1

typealias EDIT_LINKS_FLAGS = UInt

const val ELF_SHOWHELP: UInt = 0x1u

const val ELF_DISABLEUPDATENOW: UInt = 0x2u

const val ELF_DISABLEOPENSOURCE: UInt = 0x4u

const val ELF_DISABLECHANGESOURCE: UInt = 0x8u

const val ELF_DISABLECANCELLINK: UInt = 0x10u

typealias EMBDHLP_FLAGS = UInt

const val EMBDHLP_INPROC_HANDLER: UInt = 0x0u

const val EMBDHLP_INPROC_SERVER: UInt = 0x1u

const val EMBDHLP_CREATENOW: UInt = 0x0u

const val EMBDHLP_DELAYCREATE: UInt = 0x10000u

typealias ENUM_CONTROLS_WHICH_FLAGS = UInt

const val GCW_WCH_SIBLING: UInt = 0x1u

const val GC_WCH_CONTAINER: UInt = 0x2u

const val GC_WCH_CONTAINED: UInt = 0x3u

const val GC_WCH_ALL: UInt = 0x4u

const val GC_WCH_FREVERSEDIR: UInt = 0x8000000u

const val GC_WCH_FONLYAFTER: UInt = 0x10000000u

const val GC_WCH_FONLYBEFORE: UInt = 0x20000000u

const val GC_WCH_FSELECTED: UInt = 0x40000000u

typealias FDEX_PROP_FLAGS = UInt

const val fdexPropCanGet: UInt = 0x1u

const val fdexPropCannotGet: UInt = 0x2u

const val fdexPropCanPut: UInt = 0x4u

const val fdexPropCannotPut: UInt = 0x8u

const val fdexPropCanPutRef: UInt = 0x10u

const val fdexPropCannotPutRef: UInt = 0x20u

const val fdexPropNoSideEffects: UInt = 0x40u

const val fdexPropDynamicType: UInt = 0x80u

const val fdexPropCanCall: UInt = 0x100u

const val fdexPropCannotCall: UInt = 0x200u

const val fdexPropCanConstruct: UInt = 0x400u

const val fdexPropCannotConstruct: UInt = 0x800u

const val fdexPropCanSourceEvents: UInt = 0x1000u

const val fdexPropCannotSourceEvents: UInt = 0x2000u

class FONTDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSizeofstruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpstrName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val cySize: windows.win32.system.com.CY get() = memberAt(16L)
    var sWeight: Short
        get() = memberAt<ShortVar>(24L).value
        set(value) {
            memberAt<ShortVar>(24L).value = value
        }
    var sCharset: Short
        get() = memberAt<ShortVar>(26L).value
        set(value) {
            memberAt<ShortVar>(26L).value = value
        }
    var fItalic: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var fUnderline: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var fStrikethrough: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
}

typealias GUIDKIND = Int

const val GUIDKIND_DEFAULT_SOURCE_DISP_IID: Int = 1

typealias HITRESULT = Int

const val HITRESULT_OUTSIDE: Int = 0

const val HITRESULT_TRANSPARENT: Int = 1

const val HITRESULT_CLOSE: Int = 2

const val HITRESULT_HIT: Int = 3

private fun abiIAdviseSinkEx_8(self: COpaquePointer?, a0: UInt): Unit = method(self, 8).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0.toInt())

open class IAdviseSinkEx(ptr: COpaquePointer) : windows.win32.system.com.IAdviseSink(ptr) {
    fun OnViewStatusChange(dwViewStatus: UInt): Unit = abiIAdviseSinkEx_8(ptr, dwViewStatus)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3af24290u, 0xc96u, 0x11ceu, 0xa0cf00aa00600ab8uL)
    }
}

interface IAdviseSinkExImpl : windows.win32.system.com.IAdviseSinkImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3af24290u, 0xc96u, 0x11ceu, 0xa0cf00aa00600ab8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3af24290u, 0xc96u, 0x11ceu, 0xa0cf00aa00600ab8uL), guidOf(0x10fu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                null,
                null,
                null,
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiICanHandleException_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ICanHandleException(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CanHandleException(pExcepInfo: CPointer<*>?, pvar: CPointer<*>?): Int = checkHresult(abiICanHandleException_3(ptr, pExcepInfo, pvar))
    fun CanHandleException(pExcepInfo: CValuesRef<*>?, pvar: CValuesRef<*>?): Int = memScoped { CanHandleException(pExcepInfo?.getPointer(this), pvar?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5598e60u, 0xb307u, 0x11d1u, 0xb27d006008c3fbfbuL)
    }
}

interface ICanHandleExceptionImpl {
    fun CanHandleException(pExcepInfo: COpaquePointer?, pvar: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5598e60u, 0xb307u, 0x11d1u, 0xb27d006008c3fbfbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc5598e60u, 0xb307u, 0x11d1u, 0xb27d006008c3fbfbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICanHandleExceptionImpl).CanHandleException(a0, a1) } },
            ))
        }
    }
}

private fun abiIClassFactory2_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClassFactory2_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIClassFactory2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

open class IClassFactory2(ptr: COpaquePointer) : windows.win32.system.com.IClassFactory(ptr) {
    fun GetLicInfo(pLicInfo: CPointer<*>?): Int = checkHresult(abiIClassFactory2_5(ptr, pLicInfo))
    fun GetLicInfo(pLicInfo: CValuesRef<*>?): Int = memScoped { GetLicInfo(pLicInfo?.getPointer(this)) }
    fun RequestLicKey(dwReserved: UInt, pBstrKey: CPointer<*>?): Int = checkHresult(abiIClassFactory2_6(ptr, dwReserved, pBstrKey))
    fun RequestLicKey(dwReserved: UInt, pBstrKey: CValuesRef<*>?): Int = memScoped { RequestLicKey(dwReserved, pBstrKey?.getPointer(this)) }
    fun CreateInstanceLic(pUnkOuter: CPointer<*>?, pUnkReserved: CPointer<*>?, riid: CPointer<*>?, bstrKey: CPointer<*>?, ppvObj: CPointer<*>?): Int = checkHresult(abiIClassFactory2_7(ptr, pUnkOuter, pUnkReserved, riid, bstrKey, ppvObj))
    fun CreateInstanceLic(pUnkOuter: CValuesRef<*>?, pUnkReserved: CValuesRef<*>?, riid: CValuesRef<*>?, bstrKey: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { CreateInstanceLic(pUnkOuter?.getPointer(this), pUnkReserved?.getPointer(this), riid?.getPointer(this), bstrKey?.getPointer(this), ppvObj?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b28fu, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)
    }
}

interface IClassFactory2Impl : windows.win32.system.com.IClassFactoryImpl {
    fun GetLicInfo(pLicInfo: COpaquePointer?): Int
    fun RequestLicKey(dwReserved: UInt, pBstrKey: COpaquePointer?): Int
    fun CreateInstanceLic(pUnkOuter: COpaquePointer?, pUnkReserved: COpaquePointer?, riid: COpaquePointer?, bstrKey: COpaquePointer?, ppvObj: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b28fu, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb196b28fu, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL), guidOf(0x1u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IClassFactory2Impl).CreateInstance(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IClassFactory2Impl).LockServer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IClassFactory2Impl).GetLicInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IClassFactory2Impl).RequestLicKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IClassFactory2Impl).CreateInstanceLic(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIContinue_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IContinue(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FContinue(): Int = checkHresult(abiIContinue_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12au, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IContinueImpl {
    fun FContinue(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12au, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x12au, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IContinueImpl).FContinue() } },
            ))
        }
    }
}

private fun abiIContinueCallback_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContinueCallback_4(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class IContinueCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FContinue(): Int = checkHresult(abiIContinueCallback_3(ptr))
    fun FContinuePrinting(nCntPrinted: Int, nCurPage: Int, pwszPrintStatus: CPointer<*>?): Int = checkHresult(abiIContinueCallback_4(ptr, nCntPrinted, nCurPage, pwszPrintStatus))
    fun FContinuePrinting(nCntPrinted: Int, nCurPage: Int, pwszPrintStatus: CValuesRef<*>?): Int = memScoped { FContinuePrinting(nCntPrinted, nCurPage, pwszPrintStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb722bccau, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)
    }
}

interface IContinueCallbackImpl {
    fun FContinue(): Int
    fun FContinuePrinting(nCntPrinted: Int, nCurPage: Int, pwszPrintStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb722bccau, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb722bccau, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IContinueCallbackImpl).FContinue() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IContinueCallbackImpl).FContinuePrinting(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiICreateErrorInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateErrorInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateErrorInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateErrorInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateErrorInfo_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ICreateErrorInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetGUID(rguid: CPointer<*>?): Int = checkHresult(abiICreateErrorInfo_3(ptr, rguid))
    fun SetGUID(rguid: CValuesRef<*>?): Int = memScoped { SetGUID(rguid?.getPointer(this)) }
    fun SetSource(szSource: CPointer<*>?): Int = checkHresult(abiICreateErrorInfo_4(ptr, szSource))
    fun SetSource(szSource: CValuesRef<*>?): Int = memScoped { SetSource(szSource?.getPointer(this)) }
    fun SetDescription(szDescription: CPointer<*>?): Int = checkHresult(abiICreateErrorInfo_5(ptr, szDescription))
    fun SetDescription(szDescription: CValuesRef<*>?): Int = memScoped { SetDescription(szDescription?.getPointer(this)) }
    fun SetHelpFile(szHelpFile: CPointer<*>?): Int = checkHresult(abiICreateErrorInfo_6(ptr, szHelpFile))
    fun SetHelpFile(szHelpFile: CValuesRef<*>?): Int = memScoped { SetHelpFile(szHelpFile?.getPointer(this)) }
    fun SetHelpContext(dwHelpContext: UInt): Int = checkHresult(abiICreateErrorInfo_7(ptr, dwHelpContext))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22f03340u, 0x547du, 0x101bu, 0x8e6508002b2bd119uL)
    }
}

interface ICreateErrorInfoImpl {
    fun SetGUID(rguid: COpaquePointer?): Int
    fun SetSource(szSource: COpaquePointer?): Int
    fun SetDescription(szDescription: COpaquePointer?): Int
    fun SetHelpFile(szHelpFile: COpaquePointer?): Int
    fun SetHelpContext(dwHelpContext: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22f03340u, 0x547du, 0x101bu, 0x8e6508002b2bd119uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x22f03340u, 0x547du, 0x101bu, 0x8e6508002b2bd119uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateErrorInfoImpl).SetGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateErrorInfoImpl).SetSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateErrorInfoImpl).SetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateErrorInfoImpl).SetHelpFile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICreateErrorInfoImpl).SetHelpContext(a0) } },
            ))
        }
    }
}

private fun abiICreateTypeInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateTypeInfo_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICreateTypeInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateTypeInfo_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICreateTypeInfo_7(self: COpaquePointer?, a0: UShort, a1: UShort): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiICreateTypeInfo_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICreateTypeInfo_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICreateTypeInfo_10(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiICreateTypeInfo_11(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiICreateTypeInfo_12(self: COpaquePointer?, a0: UShort): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICreateTypeInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateTypeInfo_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICreateTypeInfo_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiICreateTypeInfo_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICreateTypeInfo_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateTypeInfo_18(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiICreateTypeInfo_19(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICreateTypeInfo_20(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICreateTypeInfo_21(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiICreateTypeInfo_22(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiICreateTypeInfo_23(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICreateTypeInfo_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateTypeInfo_25(self: COpaquePointer?): Int = method(self, 25).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ICreateTypeInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetGuid(guid: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo_3(ptr, guid))
    fun SetGuid(guid: CValuesRef<*>?): Int = memScoped { SetGuid(guid?.getPointer(this)) }
    fun SetTypeFlags(uTypeFlags: UInt): Int = checkHresult(abiICreateTypeInfo_4(ptr, uTypeFlags))
    fun SetDocString(pStrDoc: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo_5(ptr, pStrDoc))
    fun SetDocString(pStrDoc: CValuesRef<*>?): Int = memScoped { SetDocString(pStrDoc?.getPointer(this)) }
    fun SetHelpContext(dwHelpContext: UInt): Int = checkHresult(abiICreateTypeInfo_6(ptr, dwHelpContext))
    fun SetVersion(wMajorVerNum: UShort, wMinorVerNum: UShort): Int = checkHresult(abiICreateTypeInfo_7(ptr, wMajorVerNum, wMinorVerNum))
    fun AddRefTypeInfo(pTInfo: CPointer<*>?, phRefType: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo_8(ptr, pTInfo, phRefType))
    fun AddRefTypeInfo(pTInfo: CValuesRef<*>?, phRefType: CValuesRef<*>?): Int = memScoped { AddRefTypeInfo(pTInfo?.getPointer(this), phRefType?.getPointer(this)) }
    fun AddFuncDesc(index: UInt, pFuncDesc: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo_9(ptr, index, pFuncDesc))
    fun AddFuncDesc(index: UInt, pFuncDesc: CValuesRef<*>?): Int = memScoped { AddFuncDesc(index, pFuncDesc?.getPointer(this)) }
    fun AddImplType(index: UInt, hRefType: UInt): Int = checkHresult(abiICreateTypeInfo_10(ptr, index, hRefType))
    fun SetImplTypeFlags(index: UInt, implTypeFlags: Int): Int = checkHresult(abiICreateTypeInfo_11(ptr, index, implTypeFlags))
    fun SetAlignment(cbAlignment: UShort): Int = checkHresult(abiICreateTypeInfo_12(ptr, cbAlignment))
    fun SetSchema(pStrSchema: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo_13(ptr, pStrSchema))
    fun SetSchema(pStrSchema: CValuesRef<*>?): Int = memScoped { SetSchema(pStrSchema?.getPointer(this)) }
    fun AddVarDesc(index: UInt, pVarDesc: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo_14(ptr, index, pVarDesc))
    fun AddVarDesc(index: UInt, pVarDesc: CValuesRef<*>?): Int = memScoped { AddVarDesc(index, pVarDesc?.getPointer(this)) }
    fun SetFuncAndParamNames(index: UInt, rgszNames: CPointer<*>?, cNames: UInt): Int = checkHresult(abiICreateTypeInfo_15(ptr, index, rgszNames, cNames))
    fun SetFuncAndParamNames(index: UInt, rgszNames: CValuesRef<*>?, cNames: UInt): Int = memScoped { SetFuncAndParamNames(index, rgszNames?.getPointer(this), cNames) }
    fun SetVarName(index: UInt, szName: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo_16(ptr, index, szName))
    fun SetVarName(index: UInt, szName: CValuesRef<*>?): Int = memScoped { SetVarName(index, szName?.getPointer(this)) }
    fun SetTypeDescAlias(pTDescAlias: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo_17(ptr, pTDescAlias))
    fun SetTypeDescAlias(pTDescAlias: CValuesRef<*>?): Int = memScoped { SetTypeDescAlias(pTDescAlias?.getPointer(this)) }
    fun DefineFuncAsDllEntry(index: UInt, szDllName: CPointer<*>?, szProcName: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo_18(ptr, index, szDllName, szProcName))
    fun DefineFuncAsDllEntry(index: UInt, szDllName: CValuesRef<*>?, szProcName: CValuesRef<*>?): Int = memScoped { DefineFuncAsDllEntry(index, szDllName?.getPointer(this), szProcName?.getPointer(this)) }
    fun SetFuncDocString(index: UInt, szDocString: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo_19(ptr, index, szDocString))
    fun SetFuncDocString(index: UInt, szDocString: CValuesRef<*>?): Int = memScoped { SetFuncDocString(index, szDocString?.getPointer(this)) }
    fun SetVarDocString(index: UInt, szDocString: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo_20(ptr, index, szDocString))
    fun SetVarDocString(index: UInt, szDocString: CValuesRef<*>?): Int = memScoped { SetVarDocString(index, szDocString?.getPointer(this)) }
    fun SetFuncHelpContext(index: UInt, dwHelpContext: UInt): Int = checkHresult(abiICreateTypeInfo_21(ptr, index, dwHelpContext))
    fun SetVarHelpContext(index: UInt, dwHelpContext: UInt): Int = checkHresult(abiICreateTypeInfo_22(ptr, index, dwHelpContext))
    fun SetMops(index: UInt, bstrMops: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo_23(ptr, index, bstrMops))
    fun SetMops(index: UInt, bstrMops: CValuesRef<*>?): Int = memScoped { SetMops(index, bstrMops?.getPointer(this)) }
    fun SetTypeIdldesc(pIdlDesc: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo_24(ptr, pIdlDesc))
    fun SetTypeIdldesc(pIdlDesc: CValuesRef<*>?): Int = memScoped { SetTypeIdldesc(pIdlDesc?.getPointer(this)) }
    fun LayOut(): Int = checkHresult(abiICreateTypeInfo_25(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20405u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ICreateTypeInfoImpl {
    fun SetGuid(guid: COpaquePointer?): Int
    fun SetTypeFlags(uTypeFlags: UInt): Int
    fun SetDocString(pStrDoc: COpaquePointer?): Int
    fun SetHelpContext(dwHelpContext: UInt): Int
    fun SetVersion(wMajorVerNum: UShort, wMinorVerNum: UShort): Int
    fun AddRefTypeInfo(pTInfo: COpaquePointer?, phRefType: COpaquePointer?): Int
    fun AddFuncDesc(index: UInt, pFuncDesc: COpaquePointer?): Int
    fun AddImplType(index: UInt, hRefType: UInt): Int
    fun SetImplTypeFlags(index: UInt, implTypeFlags: Int): Int
    fun SetAlignment(cbAlignment: UShort): Int
    fun SetSchema(pStrSchema: COpaquePointer?): Int
    fun AddVarDesc(index: UInt, pVarDesc: COpaquePointer?): Int
    fun SetFuncAndParamNames(index: UInt, rgszNames: COpaquePointer?, cNames: UInt): Int
    fun SetVarName(index: UInt, szName: COpaquePointer?): Int
    fun SetTypeDescAlias(pTDescAlias: COpaquePointer?): Int
    fun DefineFuncAsDllEntry(index: UInt, szDllName: COpaquePointer?, szProcName: COpaquePointer?): Int
    fun SetFuncDocString(index: UInt, szDocString: COpaquePointer?): Int
    fun SetVarDocString(index: UInt, szDocString: COpaquePointer?): Int
    fun SetFuncHelpContext(index: UInt, dwHelpContext: UInt): Int
    fun SetVarHelpContext(index: UInt, dwHelpContext: UInt): Int
    fun SetMops(index: UInt, bstrMops: COpaquePointer?): Int
    fun SetTypeIdldesc(pIdlDesc: COpaquePointer?): Int
    fun LayOut(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20405u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20405u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfoImpl).SetGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICreateTypeInfoImpl).SetTypeFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfoImpl).SetDocString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICreateTypeInfoImpl).SetHelpContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UShort -> implemented(self) { (it as ICreateTypeInfoImpl).SetVersion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfoImpl).AddRefTypeInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfoImpl).AddFuncDesc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICreateTypeInfoImpl).AddImplType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as ICreateTypeInfoImpl).SetImplTypeFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as ICreateTypeInfoImpl).SetAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfoImpl).SetSchema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfoImpl).AddVarDesc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ICreateTypeInfoImpl).SetFuncAndParamNames(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfoImpl).SetVarName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfoImpl).SetTypeDescAlias(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfoImpl).DefineFuncAsDllEntry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfoImpl).SetFuncDocString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfoImpl).SetVarDocString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICreateTypeInfoImpl).SetFuncHelpContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICreateTypeInfoImpl).SetVarHelpContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfoImpl).SetMops(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfoImpl).SetTypeIdldesc(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfoImpl).LayOut() } },
            ))
        }
    }
}

private fun abiICreateTypeInfo2_26(self: COpaquePointer?, a0: UInt): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICreateTypeInfo2_27(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiICreateTypeInfo2_28(self: COpaquePointer?, a0: UInt): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICreateTypeInfo2_29(self: COpaquePointer?, a0: Int): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICreateTypeInfo2_30(self: COpaquePointer?, a0: UInt): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICreateTypeInfo2_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICreateTypeInfo2_32(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiICreateTypeInfo2_33(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiICreateTypeInfo2_34(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiICreateTypeInfo2_35(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiICreateTypeInfo2_36(self: COpaquePointer?, a0: UInt): Int = method(self, 36).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICreateTypeInfo2_37(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 37).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiICreateTypeInfo2_38(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 38).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiICreateTypeInfo2_39(self: COpaquePointer?): Int = method(self, 39).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICreateTypeInfo2_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICreateTypeInfo2(ptr: COpaquePointer) : ICreateTypeInfo(ptr) {
    fun DeleteFuncDesc(index: UInt): Int = checkHresult(abiICreateTypeInfo2_26(ptr, index))
    fun DeleteFuncDescByMemId(memid: Int, invKind: Int): Int = checkHresult(abiICreateTypeInfo2_27(ptr, memid, invKind))
    fun DeleteVarDesc(index: UInt): Int = checkHresult(abiICreateTypeInfo2_28(ptr, index))
    fun DeleteVarDescByMemId(memid: Int): Int = checkHresult(abiICreateTypeInfo2_29(ptr, memid))
    fun DeleteImplType(index: UInt): Int = checkHresult(abiICreateTypeInfo2_30(ptr, index))
    fun SetCustData(guid: CPointer<*>?, pVarVal: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo2_31(ptr, guid, pVarVal))
    fun SetCustData(guid: CValuesRef<*>?, pVarVal: CValuesRef<*>?): Int = memScoped { SetCustData(guid?.getPointer(this), pVarVal?.getPointer(this)) }
    fun SetFuncCustData(index: UInt, guid: CPointer<*>?, pVarVal: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo2_32(ptr, index, guid, pVarVal))
    fun SetFuncCustData(index: UInt, guid: CValuesRef<*>?, pVarVal: CValuesRef<*>?): Int = memScoped { SetFuncCustData(index, guid?.getPointer(this), pVarVal?.getPointer(this)) }
    fun SetParamCustData(indexFunc: UInt, indexParam: UInt, guid: CPointer<*>?, pVarVal: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo2_33(ptr, indexFunc, indexParam, guid, pVarVal))
    fun SetParamCustData(indexFunc: UInt, indexParam: UInt, guid: CValuesRef<*>?, pVarVal: CValuesRef<*>?): Int = memScoped { SetParamCustData(indexFunc, indexParam, guid?.getPointer(this), pVarVal?.getPointer(this)) }
    fun SetVarCustData(index: UInt, guid: CPointer<*>?, pVarVal: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo2_34(ptr, index, guid, pVarVal))
    fun SetVarCustData(index: UInt, guid: CValuesRef<*>?, pVarVal: CValuesRef<*>?): Int = memScoped { SetVarCustData(index, guid?.getPointer(this), pVarVal?.getPointer(this)) }
    fun SetImplTypeCustData(index: UInt, guid: CPointer<*>?, pVarVal: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo2_35(ptr, index, guid, pVarVal))
    fun SetImplTypeCustData(index: UInt, guid: CValuesRef<*>?, pVarVal: CValuesRef<*>?): Int = memScoped { SetImplTypeCustData(index, guid?.getPointer(this), pVarVal?.getPointer(this)) }
    fun SetHelpStringContext(dwHelpStringContext: UInt): Int = checkHresult(abiICreateTypeInfo2_36(ptr, dwHelpStringContext))
    fun SetFuncHelpStringContext(index: UInt, dwHelpStringContext: UInt): Int = checkHresult(abiICreateTypeInfo2_37(ptr, index, dwHelpStringContext))
    fun SetVarHelpStringContext(index: UInt, dwHelpStringContext: UInt): Int = checkHresult(abiICreateTypeInfo2_38(ptr, index, dwHelpStringContext))
    fun Invalidate(): Int = checkHresult(abiICreateTypeInfo2_39(ptr))
    fun SetName(szName: CPointer<*>?): Int = checkHresult(abiICreateTypeInfo2_40(ptr, szName))
    fun SetName(szName: CValuesRef<*>?): Int = memScoped { SetName(szName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2040eu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ICreateTypeInfo2Impl : ICreateTypeInfoImpl {
    fun DeleteFuncDesc(index: UInt): Int
    fun DeleteFuncDescByMemId(memid: Int, invKind: Int): Int
    fun DeleteVarDesc(index: UInt): Int
    fun DeleteVarDescByMemId(memid: Int): Int
    fun DeleteImplType(index: UInt): Int
    fun SetCustData(guid: COpaquePointer?, pVarVal: COpaquePointer?): Int
    fun SetFuncCustData(index: UInt, guid: COpaquePointer?, pVarVal: COpaquePointer?): Int
    fun SetParamCustData(indexFunc: UInt, indexParam: UInt, guid: COpaquePointer?, pVarVal: COpaquePointer?): Int
    fun SetVarCustData(index: UInt, guid: COpaquePointer?, pVarVal: COpaquePointer?): Int
    fun SetImplTypeCustData(index: UInt, guid: COpaquePointer?, pVarVal: COpaquePointer?): Int
    fun SetHelpStringContext(dwHelpStringContext: UInt): Int
    fun SetFuncHelpStringContext(index: UInt, dwHelpStringContext: UInt): Int
    fun SetVarHelpStringContext(index: UInt, dwHelpStringContext: UInt): Int
    fun Invalidate(): Int
    fun SetName(szName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2040eu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2040eu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x20405u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).SetGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICreateTypeInfo2Impl).SetTypeFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).SetDocString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICreateTypeInfo2Impl).SetHelpContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UShort -> implemented(self) { (it as ICreateTypeInfo2Impl).SetVersion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).AddRefTypeInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).AddFuncDesc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICreateTypeInfo2Impl).AddImplType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int -> implemented(self) { (it as ICreateTypeInfo2Impl).SetImplTypeFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as ICreateTypeInfo2Impl).SetAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).SetSchema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).AddVarDesc(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ICreateTypeInfo2Impl).SetFuncAndParamNames(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).SetVarName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).SetTypeDescAlias(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).DefineFuncAsDllEntry(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).SetFuncDocString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).SetVarDocString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICreateTypeInfo2Impl).SetFuncHelpContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICreateTypeInfo2Impl).SetVarHelpContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).SetMops(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).SetTypeIdldesc(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).LayOut() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICreateTypeInfo2Impl).DeleteFuncDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as ICreateTypeInfo2Impl).DeleteFuncDescByMemId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICreateTypeInfo2Impl).DeleteVarDesc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICreateTypeInfo2Impl).DeleteVarDescByMemId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICreateTypeInfo2Impl).DeleteImplType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).SetCustData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).SetFuncCustData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).SetParamCustData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).SetVarCustData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).SetImplTypeCustData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICreateTypeInfo2Impl).SetHelpStringContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICreateTypeInfo2Impl).SetFuncHelpStringContext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as ICreateTypeInfo2Impl).SetVarHelpStringContext(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).Invalidate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeInfo2Impl).SetName(a0) } },
            ))
        }
    }
}

private fun abiICreateTypeLib_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiICreateTypeLib_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateTypeLib_5(self: COpaquePointer?, a0: UShort, a1: UShort): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiICreateTypeLib_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateTypeLib_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateTypeLib_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateTypeLib_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICreateTypeLib_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICreateTypeLib_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICreateTypeLib_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ICreateTypeLib(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateTypeInfo(szName: CPointer<*>?, tkind: Int, ppCTInfo: CPointer<*>?): Int = checkHresult(abiICreateTypeLib_3(ptr, szName, tkind, ppCTInfo))
    fun CreateTypeInfo(szName: CValuesRef<*>?, tkind: Int, ppCTInfo: CValuesRef<*>?): Int = memScoped { CreateTypeInfo(szName?.getPointer(this), tkind, ppCTInfo?.getPointer(this)) }
    fun SetName(szName: CPointer<*>?): Int = checkHresult(abiICreateTypeLib_4(ptr, szName))
    fun SetName(szName: CValuesRef<*>?): Int = memScoped { SetName(szName?.getPointer(this)) }
    fun SetVersion(wMajorVerNum: UShort, wMinorVerNum: UShort): Int = checkHresult(abiICreateTypeLib_5(ptr, wMajorVerNum, wMinorVerNum))
    fun SetGuid(guid: CPointer<*>?): Int = checkHresult(abiICreateTypeLib_6(ptr, guid))
    fun SetGuid(guid: CValuesRef<*>?): Int = memScoped { SetGuid(guid?.getPointer(this)) }
    fun SetDocString(szDoc: CPointer<*>?): Int = checkHresult(abiICreateTypeLib_7(ptr, szDoc))
    fun SetDocString(szDoc: CValuesRef<*>?): Int = memScoped { SetDocString(szDoc?.getPointer(this)) }
    fun SetHelpFileName(szHelpFileName: CPointer<*>?): Int = checkHresult(abiICreateTypeLib_8(ptr, szHelpFileName))
    fun SetHelpFileName(szHelpFileName: CValuesRef<*>?): Int = memScoped { SetHelpFileName(szHelpFileName?.getPointer(this)) }
    fun SetHelpContext(dwHelpContext: UInt): Int = checkHresult(abiICreateTypeLib_9(ptr, dwHelpContext))
    fun SetLcid(lcid: UInt): Int = checkHresult(abiICreateTypeLib_10(ptr, lcid))
    fun SetLibFlags(uLibFlags: UInt): Int = checkHresult(abiICreateTypeLib_11(ptr, uLibFlags))
    fun SaveAllChanges(): Int = checkHresult(abiICreateTypeLib_12(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20406u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ICreateTypeLibImpl {
    fun CreateTypeInfo(szName: COpaquePointer?, tkind: Int, ppCTInfo: COpaquePointer?): Int
    fun SetName(szName: COpaquePointer?): Int
    fun SetVersion(wMajorVerNum: UShort, wMinorVerNum: UShort): Int
    fun SetGuid(guid: COpaquePointer?): Int
    fun SetDocString(szDoc: COpaquePointer?): Int
    fun SetHelpFileName(szHelpFileName: COpaquePointer?): Int
    fun SetHelpContext(dwHelpContext: UInt): Int
    fun SetLcid(lcid: UInt): Int
    fun SetLibFlags(uLibFlags: UInt): Int
    fun SaveAllChanges(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20406u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20406u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ICreateTypeLibImpl).CreateTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeLibImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UShort -> implemented(self) { (it as ICreateTypeLibImpl).SetVersion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeLibImpl).SetGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeLibImpl).SetDocString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeLibImpl).SetHelpFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICreateTypeLibImpl).SetHelpContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICreateTypeLibImpl).SetLcid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICreateTypeLibImpl).SetLibFlags(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICreateTypeLibImpl).SaveAllChanges() } },
            ))
        }
    }
}

private fun abiICreateTypeLib2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateTypeLib2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICreateTypeLib2_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICreateTypeLib2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICreateTypeLib2(ptr: COpaquePointer) : ICreateTypeLib(ptr) {
    fun DeleteTypeInfo(szName: CPointer<*>?): Int = checkHresult(abiICreateTypeLib2_13(ptr, szName))
    fun DeleteTypeInfo(szName: CValuesRef<*>?): Int = memScoped { DeleteTypeInfo(szName?.getPointer(this)) }
    fun SetCustData(guid: CPointer<*>?, pVarVal: CPointer<*>?): Int = checkHresult(abiICreateTypeLib2_14(ptr, guid, pVarVal))
    fun SetCustData(guid: CValuesRef<*>?, pVarVal: CValuesRef<*>?): Int = memScoped { SetCustData(guid?.getPointer(this), pVarVal?.getPointer(this)) }
    fun SetHelpStringContext(dwHelpStringContext: UInt): Int = checkHresult(abiICreateTypeLib2_15(ptr, dwHelpStringContext))
    fun SetHelpStringDll(szFileName: CPointer<*>?): Int = checkHresult(abiICreateTypeLib2_16(ptr, szFileName))
    fun SetHelpStringDll(szFileName: CValuesRef<*>?): Int = memScoped { SetHelpStringDll(szFileName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2040fu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ICreateTypeLib2Impl : ICreateTypeLibImpl {
    fun DeleteTypeInfo(szName: COpaquePointer?): Int
    fun SetCustData(guid: COpaquePointer?, pVarVal: COpaquePointer?): Int
    fun SetHelpStringContext(dwHelpStringContext: UInt): Int
    fun SetHelpStringDll(szFileName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2040fu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2040fu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x20406u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ICreateTypeLib2Impl).CreateTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeLib2Impl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UShort, a1: UShort -> implemented(self) { (it as ICreateTypeLib2Impl).SetVersion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeLib2Impl).SetGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeLib2Impl).SetDocString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeLib2Impl).SetHelpFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICreateTypeLib2Impl).SetHelpContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICreateTypeLib2Impl).SetLcid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICreateTypeLib2Impl).SetLibFlags(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICreateTypeLib2Impl).SaveAllChanges() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeLib2Impl).DeleteTypeInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICreateTypeLib2Impl).SetCustData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICreateTypeLib2Impl).SetHelpStringContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICreateTypeLib2Impl).SetHelpStringDll(a0) } },
            ))
        }
    }
}

private fun abiIDispError_3(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIDispError_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispError_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispError_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispError_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDispError_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDispError(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryErrorInfo(guidErrorType: CValue<GUID>, ppde: CPointer<*>?): Int = checkHresult(abiIDispError_3(ptr, guidErrorType, ppde))
    fun QueryErrorInfo(guidErrorType: CValue<GUID>, ppde: CValuesRef<*>?): Int = memScoped { QueryErrorInfo(guidErrorType, ppde?.getPointer(this)) }
    fun GetNext(ppde: CPointer<*>?): Int = checkHresult(abiIDispError_4(ptr, ppde))
    fun GetNext(ppde: CValuesRef<*>?): Int = memScoped { GetNext(ppde?.getPointer(this)) }
    fun GetHresult(phr: CPointer<*>?): Int = checkHresult(abiIDispError_5(ptr, phr))
    fun GetHresult(phr: CValuesRef<*>?): Int = memScoped { GetHresult(phr?.getPointer(this)) }
    fun GetSource(pbstrSource: CPointer<*>?): Int = checkHresult(abiIDispError_6(ptr, pbstrSource))
    fun GetSource(pbstrSource: CValuesRef<*>?): Int = memScoped { GetSource(pbstrSource?.getPointer(this)) }
    fun GetHelpInfo(pbstrFileName: CPointer<*>?, pdwContext: CPointer<*>?): Int = checkHresult(abiIDispError_7(ptr, pbstrFileName, pdwContext))
    fun GetHelpInfo(pbstrFileName: CValuesRef<*>?, pdwContext: CValuesRef<*>?): Int = memScoped { GetHelpInfo(pbstrFileName?.getPointer(this), pdwContext?.getPointer(this)) }
    fun GetDescription(pbstrDescription: CPointer<*>?): Int = checkHresult(abiIDispError_8(ptr, pbstrDescription))
    fun GetDescription(pbstrDescription: CValuesRef<*>?): Int = memScoped { GetDescription(pbstrDescription?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6ef9861u, 0xc720u, 0x11d0u, 0x933700a0c90dcaa9uL)
    }
}

interface IDispErrorImpl {
    fun GetNext(ppde: COpaquePointer?): Int
    fun GetHresult(phr: COpaquePointer?): Int
    fun GetSource(pbstrSource: COpaquePointer?): Int
    fun GetHelpInfo(pbstrFileName: COpaquePointer?, pdwContext: COpaquePointer?): Int
    fun GetDescription(pbstrDescription: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6ef9861u, 0xc720u, 0x11d0u, 0x933700a0c90dcaa9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa6ef9861u, 0xc720u, 0x11d0u, 0x933700a0c90dcaa9uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispErrorImpl).GetNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispErrorImpl).GetHresult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispErrorImpl).GetSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDispErrorImpl).GetHelpInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispErrorImpl).GetDescription(a0) } },
            ))
        }
    }
}

private fun abiIDispatchEx_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIDispatchEx_8(self: COpaquePointer?, a0: Int, a1: UInt, a2: UShort, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt(), address(a3), address(a4), address(a5), address(a6))

private fun abiIDispatchEx_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDispatchEx_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDispatchEx_11(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIDispatchEx_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIDispatchEx_13(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiIDispatchEx_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDispatchEx(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetDispID(bstrName: CPointer<*>?, grfdex: UInt, pid: CPointer<*>?): Int = checkHresult(abiIDispatchEx_7(ptr, bstrName, grfdex, pid))
    fun GetDispID(bstrName: CValuesRef<*>?, grfdex: UInt, pid: CValuesRef<*>?): Int = memScoped { GetDispID(bstrName?.getPointer(this), grfdex, pid?.getPointer(this)) }
    fun InvokeEx(id: Int, lcid: UInt, wFlags: UShort, pdp: CPointer<*>?, pvarRes: CPointer<*>?, pei: CPointer<*>?, pspCaller: CPointer<*>?): Int = checkHresult(abiIDispatchEx_8(ptr, id, lcid, wFlags, pdp, pvarRes, pei, pspCaller))
    fun InvokeEx(id: Int, lcid: UInt, wFlags: UShort, pdp: CValuesRef<*>?, pvarRes: CValuesRef<*>?, pei: CValuesRef<*>?, pspCaller: CValuesRef<*>?): Int = memScoped { InvokeEx(id, lcid, wFlags, pdp?.getPointer(this), pvarRes?.getPointer(this), pei?.getPointer(this), pspCaller?.getPointer(this)) }
    fun DeleteMemberByName(bstrName: CPointer<*>?, grfdex: UInt): Int = checkHresult(abiIDispatchEx_9(ptr, bstrName, grfdex))
    fun DeleteMemberByName(bstrName: CValuesRef<*>?, grfdex: UInt): Int = memScoped { DeleteMemberByName(bstrName?.getPointer(this), grfdex) }
    fun DeleteMemberByDispID(id: Int): Int = checkHresult(abiIDispatchEx_10(ptr, id))
    fun GetMemberProperties(id: Int, grfdexFetch: UInt, pgrfdex: CPointer<*>?): Int = checkHresult(abiIDispatchEx_11(ptr, id, grfdexFetch, pgrfdex))
    fun GetMemberProperties(id: Int, grfdexFetch: UInt, pgrfdex: CValuesRef<*>?): Int = memScoped { GetMemberProperties(id, grfdexFetch, pgrfdex?.getPointer(this)) }
    fun GetMemberName(id: Int, pbstrName: CPointer<*>?): Int = checkHresult(abiIDispatchEx_12(ptr, id, pbstrName))
    fun GetMemberName(id: Int, pbstrName: CValuesRef<*>?): Int = memScoped { GetMemberName(id, pbstrName?.getPointer(this)) }
    fun GetNextDispID(grfdex: UInt, id: Int, pid: CPointer<*>?): Int = checkHresult(abiIDispatchEx_13(ptr, grfdex, id, pid))
    fun GetNextDispID(grfdex: UInt, id: Int, pid: CValuesRef<*>?): Int = memScoped { GetNextDispID(grfdex, id, pid?.getPointer(this)) }
    fun GetNameSpaceParent(ppunk: CPointer<*>?): Int = checkHresult(abiIDispatchEx_14(ptr, ppunk))
    fun GetNameSpaceParent(ppunk: CValuesRef<*>?): Int = memScoped { GetNameSpaceParent(ppunk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6ef9860u, 0xc720u, 0x11d0u, 0x933700a0c90dcaa9uL)
    }
}

interface IDispatchExImpl : windows.win32.system.com.IDispatchImpl {
    fun GetDispID(bstrName: COpaquePointer?, grfdex: UInt, pid: COpaquePointer?): Int
    fun InvokeEx(id: Int, lcid: UInt, wFlags: UShort, pdp: COpaquePointer?, pvarRes: COpaquePointer?, pei: COpaquePointer?, pspCaller: COpaquePointer?): Int
    fun DeleteMemberByName(bstrName: COpaquePointer?, grfdex: UInt): Int
    fun DeleteMemberByDispID(id: Int): Int
    fun GetMemberProperties(id: Int, grfdexFetch: UInt, pgrfdex: COpaquePointer?): Int
    fun GetMemberName(id: Int, pbstrName: COpaquePointer?): Int
    fun GetNextDispID(grfdex: UInt, id: Int, pid: COpaquePointer?): Int
    fun GetNameSpaceParent(ppunk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6ef9860u, 0xc720u, 0x11d0u, 0x933700a0c90dcaa9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa6ef9860u, 0xc720u, 0x11d0u, 0x933700a0c90dcaa9uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispatchExImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDispatchExImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDispatchExImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDispatchExImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDispatchExImpl).GetDispID(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: UShort, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IDispatchExImpl).InvokeEx(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDispatchExImpl).DeleteMemberByName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDispatchExImpl).DeleteMemberByDispID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDispatchExImpl).GetMemberProperties(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IDispatchExImpl).GetMemberName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IDispatchExImpl).GetNextDispID(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispatchExImpl).GetNameSpaceParent(a0) } },
            ))
        }
    }
}

private fun abiIDropSource_3(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIDropSource_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IDropSource(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryContinueDrag(fEscapePressed: Int, grfKeyState: UInt): Int = checkHresult(abiIDropSource_3(ptr, fEscapePressed, grfKeyState))
    fun GiveFeedback(dwEffect: UInt): Int = checkHresult(abiIDropSource_4(ptr, dwEffect))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x121u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IDropSourceImpl {
    fun QueryContinueDrag(fEscapePressed: Int, grfKeyState: UInt): Int
    fun GiveFeedback(dwEffect: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x121u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x121u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IDropSourceImpl).QueryContinueDrag(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDropSourceImpl).GiveFeedback(a0) } },
            ))
        }
    }
}

private fun abiIDropSourceNotify_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDropSourceNotify_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDropSourceNotify(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DragEnterTarget(hwndTarget: CPointer<*>?): Int = checkHresult(abiIDropSourceNotify_3(ptr, hwndTarget))
    fun DragEnterTarget(hwndTarget: CValuesRef<*>?): Int = memScoped { DragEnterTarget(hwndTarget?.getPointer(this)) }
    fun DragLeaveTarget(): Int = checkHresult(abiIDropSourceNotify_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12bu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IDropSourceNotifyImpl {
    fun DragEnterTarget(hwndTarget: COpaquePointer?): Int
    fun DragLeaveTarget(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12bu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x12bu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDropSourceNotifyImpl).DragEnterTarget(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDropSourceNotifyImpl).DragLeaveTarget() } },
            ))
        }
    }
}

private fun abiIDropTarget_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CValue<platform.windows.POINTL>, a3: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), byValue(a2.getPointer(this), sizeOf<platform.windows.POINTL>()), address(a3)) }

private fun abiIDropTarget_4(self: COpaquePointer?, a0: UInt, a1: CValue<platform.windows.POINTL>, a2: CPointer<*>?): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), byValue(a1.getPointer(this), sizeOf<platform.windows.POINTL>()), address(a2)) }

private fun abiIDropTarget_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDropTarget_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CValue<platform.windows.POINTL>, a3: CPointer<*>?): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), byValue(a2.getPointer(this), sizeOf<platform.windows.POINTL>()), address(a3)) }

open class IDropTarget(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DragEnter(pDataObj: CPointer<*>?, grfKeyState: UInt, pt: CValue<platform.windows.POINTL>, pdwEffect: CPointer<*>?): Int = checkHresult(abiIDropTarget_3(ptr, pDataObj, grfKeyState, pt, pdwEffect))
    fun DragEnter(pDataObj: CValuesRef<*>?, grfKeyState: UInt, pt: CValue<platform.windows.POINTL>, pdwEffect: CValuesRef<*>?): Int = memScoped { DragEnter(pDataObj?.getPointer(this), grfKeyState, pt, pdwEffect?.getPointer(this)) }
    fun DragOver(grfKeyState: UInt, pt: CValue<platform.windows.POINTL>, pdwEffect: CPointer<*>?): Int = checkHresult(abiIDropTarget_4(ptr, grfKeyState, pt, pdwEffect))
    fun DragOver(grfKeyState: UInt, pt: CValue<platform.windows.POINTL>, pdwEffect: CValuesRef<*>?): Int = memScoped { DragOver(grfKeyState, pt, pdwEffect?.getPointer(this)) }
    fun DragLeave(): Int = checkHresult(abiIDropTarget_5(ptr))
    fun Drop(pDataObj: CPointer<*>?, grfKeyState: UInt, pt: CValue<platform.windows.POINTL>, pdwEffect: CPointer<*>?): Int = checkHresult(abiIDropTarget_6(ptr, pDataObj, grfKeyState, pt, pdwEffect))
    fun Drop(pDataObj: CValuesRef<*>?, grfKeyState: UInt, pt: CValue<platform.windows.POINTL>, pdwEffect: CValuesRef<*>?): Int = memScoped { Drop(pDataObj?.getPointer(this), grfKeyState, pt, pdwEffect?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x122u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IDropTargetImpl {
    fun DragLeave(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x122u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x122u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDropTargetImpl).DragLeave() } },
                null,
            ))
        }
    }
}

private fun abiIEnterpriseDropTarget_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnterpriseDropTarget_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnterpriseDropTarget(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetDropSourceEnterpriseId(identity: CPointer<*>?): Int = checkHresult(abiIEnterpriseDropTarget_3(ptr, identity))
    fun SetDropSourceEnterpriseId(identity: CValuesRef<*>?): Int = memScoped { SetDropSourceEnterpriseId(identity?.getPointer(this)) }
    fun IsEvaluatingEdpPolicy(value0: CPointer<*>?): Int = checkHresult(abiIEnterpriseDropTarget_4(ptr, value0))
    fun IsEvaluatingEdpPolicy(value0: CValuesRef<*>?): Int = memScoped { IsEvaluatingEdpPolicy(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390e3878u, 0xfd55u, 0x4e18u, 0x819d4682081c0cfduL)
    }
}

interface IEnterpriseDropTargetImpl {
    fun SetDropSourceEnterpriseId(identity: COpaquePointer?): Int
    fun IsEvaluatingEdpPolicy(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x390e3878u, 0xfd55u, 0x4e18u, 0x819d4682081c0cfduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x390e3878u, 0xfd55u, 0x4e18u, 0x819d4682081c0cfduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnterpriseDropTargetImpl).SetDropSourceEnterpriseId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnterpriseDropTargetImpl).IsEvaluatingEdpPolicy(a0) } },
            ))
        }
    }
}

private fun abiIEnumOLEVERB_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumOLEVERB_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumOLEVERB_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumOLEVERB_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumOLEVERB(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumOLEVERB_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumOLEVERB_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumOLEVERB_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumOLEVERB_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x104u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IEnumOLEVERBImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x104u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x104u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumOLEVERBImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumOLEVERBImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumOLEVERBImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumOLEVERBImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumOleDocumentViews_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumOleDocumentViews_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumOleDocumentViews_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumOleDocumentViews_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumOleDocumentViews(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cViews: UInt, rgpView: CPointer<*>?, pcFetched: CPointer<*>?): Int = checkHresult(abiIEnumOleDocumentViews_3(ptr, cViews, rgpView, pcFetched))
    fun Next(cViews: UInt, rgpView: CValuesRef<*>?, pcFetched: CValuesRef<*>?): Int = memScoped { Next(cViews, rgpView?.getPointer(this), pcFetched?.getPointer(this)) }
    fun Skip(cViews: UInt): Int = checkHresult(abiIEnumOleDocumentViews_4(ptr, cViews))
    fun Reset(): Int = checkHresult(abiIEnumOleDocumentViews_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumOleDocumentViews_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb722bcc8u, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)
    }
}

interface IEnumOleDocumentViewsImpl {
    fun Next(cViews: UInt, rgpView: COpaquePointer?, pcFetched: COpaquePointer?): Int
    fun Skip(cViews: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb722bcc8u, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb722bcc8u, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumOleDocumentViewsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumOleDocumentViewsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumOleDocumentViewsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumOleDocumentViewsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumOleUndoUnits_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumOleUndoUnits_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumOleUndoUnits_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumOleUndoUnits_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumOleUndoUnits(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cElt: UInt, rgElt: CPointer<*>?, pcEltFetched: CPointer<*>?): Int = checkHresult(abiIEnumOleUndoUnits_3(ptr, cElt, rgElt, pcEltFetched))
    fun Next(cElt: UInt, rgElt: CValuesRef<*>?, pcEltFetched: CValuesRef<*>?): Int = memScoped { Next(cElt, rgElt?.getPointer(this), pcEltFetched?.getPointer(this)) }
    fun Skip(cElt: UInt): Int = checkHresult(abiIEnumOleUndoUnits_4(ptr, cElt))
    fun Reset(): Int = checkHresult(abiIEnumOleUndoUnits_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumOleUndoUnits_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3e7c340u, 0xef97u, 0x11ceu, 0x9bc900aa00608e01uL)
    }
}

interface IEnumOleUndoUnitsImpl {
    fun Next(cElt: UInt, rgElt: COpaquePointer?, pcEltFetched: COpaquePointer?): Int
    fun Skip(cElt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3e7c340u, 0xef97u, 0x11ceu, 0x9bc900aa00608e01uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb3e7c340u, 0xef97u, 0x11ceu, 0x9bc900aa00608e01uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumOleUndoUnitsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumOleUndoUnitsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumOleUndoUnitsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumOleUndoUnitsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumVARIANT_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumVARIANT_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumVARIANT_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumVARIANT_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumVARIANT(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgVar: CPointer<*>?, pCeltFetched: CPointer<*>?): Int = checkHresult(abiIEnumVARIANT_3(ptr, celt, rgVar, pCeltFetched))
    fun Next(celt: UInt, rgVar: CValuesRef<*>?, pCeltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgVar?.getPointer(this), pCeltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumVARIANT_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumVARIANT_5(ptr))
    fun Clone(ppEnum: CPointer<*>?): Int = checkHresult(abiIEnumVARIANT_6(ptr, ppEnum))
    fun Clone(ppEnum: CValuesRef<*>?): Int = memScoped { Clone(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20404u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IEnumVARIANTImpl {
    fun Next(celt: UInt, rgVar: COpaquePointer?, pCeltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20404u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20404u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumVARIANTImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumVARIANTImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumVARIANTImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumVARIANTImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIFont_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFont_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFont_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFont_6(self: COpaquePointer?, a0: CValue<windows.win32.system.com.CY>): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.com.CY>())) }

private fun abiIFont_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFont_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFont_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFont_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFont_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFont_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFont_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFont_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIFont_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFont_16(self: COpaquePointer?, a0: Short): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFont_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFont_18(self: COpaquePointer?, a0: Short): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFont_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFont_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFont_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFont_22(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIFont_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFont_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFont_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFont_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFont(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Name(pName: CPointer<*>?): Int = checkHresult(abiIFont_3(ptr, pName))
    fun get_Name(pName: CValuesRef<*>?): Int = memScoped { get_Name(pName?.getPointer(this)) }
    fun put_Name(name: CPointer<*>?): Int = checkHresult(abiIFont_4(ptr, name))
    fun put_Name(name: CValuesRef<*>?): Int = memScoped { put_Name(name?.getPointer(this)) }
    fun get_Size(pSize: CPointer<*>?): Int = checkHresult(abiIFont_5(ptr, pSize))
    fun get_Size(pSize: CValuesRef<*>?): Int = memScoped { get_Size(pSize?.getPointer(this)) }
    fun put_Size(size: CValue<windows.win32.system.com.CY>): Int = checkHresult(abiIFont_6(ptr, size))
    fun get_Bold(pBold: CPointer<*>?): Int = checkHresult(abiIFont_7(ptr, pBold))
    fun get_Bold(pBold: CValuesRef<*>?): Int = memScoped { get_Bold(pBold?.getPointer(this)) }
    fun put_Bold(bold: Int): Int = checkHresult(abiIFont_8(ptr, bold))
    fun get_Italic(pItalic: CPointer<*>?): Int = checkHresult(abiIFont_9(ptr, pItalic))
    fun get_Italic(pItalic: CValuesRef<*>?): Int = memScoped { get_Italic(pItalic?.getPointer(this)) }
    fun put_Italic(italic: Int): Int = checkHresult(abiIFont_10(ptr, italic))
    fun get_Underline(pUnderline: CPointer<*>?): Int = checkHresult(abiIFont_11(ptr, pUnderline))
    fun get_Underline(pUnderline: CValuesRef<*>?): Int = memScoped { get_Underline(pUnderline?.getPointer(this)) }
    fun put_Underline(underline: Int): Int = checkHresult(abiIFont_12(ptr, underline))
    fun get_Strikethrough(pStrikethrough: CPointer<*>?): Int = checkHresult(abiIFont_13(ptr, pStrikethrough))
    fun get_Strikethrough(pStrikethrough: CValuesRef<*>?): Int = memScoped { get_Strikethrough(pStrikethrough?.getPointer(this)) }
    fun put_Strikethrough(strikethrough: Int): Int = checkHresult(abiIFont_14(ptr, strikethrough))
    fun get_Weight(pWeight: CPointer<*>?): Int = checkHresult(abiIFont_15(ptr, pWeight))
    fun get_Weight(pWeight: CValuesRef<*>?): Int = memScoped { get_Weight(pWeight?.getPointer(this)) }
    fun put_Weight(weight: Short): Int = checkHresult(abiIFont_16(ptr, weight))
    fun get_Charset(pCharset: CPointer<*>?): Int = checkHresult(abiIFont_17(ptr, pCharset))
    fun get_Charset(pCharset: CValuesRef<*>?): Int = memScoped { get_Charset(pCharset?.getPointer(this)) }
    fun put_Charset(charset: Short): Int = checkHresult(abiIFont_18(ptr, charset))
    fun get_hFont(phFont: CPointer<*>?): Int = checkHresult(abiIFont_19(ptr, phFont))
    fun get_hFont(phFont: CValuesRef<*>?): Int = memScoped { get_hFont(phFont?.getPointer(this)) }
    fun Clone(ppFont: CPointer<*>?): Int = checkHresult(abiIFont_20(ptr, ppFont))
    fun Clone(ppFont: CValuesRef<*>?): Int = memScoped { Clone(ppFont?.getPointer(this)) }
    fun IsEqual(pFontOther: CPointer<*>?): Int = checkHresult(abiIFont_21(ptr, pFontOther))
    fun IsEqual(pFontOther: CValuesRef<*>?): Int = memScoped { IsEqual(pFontOther?.getPointer(this)) }
    fun SetRatio(cyLogical: Int, cyHimetric: Int): Int = checkHresult(abiIFont_22(ptr, cyLogical, cyHimetric))
    fun QueryTextMetrics(pTM: CPointer<*>?): Int = checkHresult(abiIFont_23(ptr, pTM))
    fun QueryTextMetrics(pTM: CValuesRef<*>?): Int = memScoped { QueryTextMetrics(pTM?.getPointer(this)) }
    fun AddRefHfont(hFont: CPointer<*>?): Int = checkHresult(abiIFont_24(ptr, hFont))
    fun AddRefHfont(hFont: CValuesRef<*>?): Int = memScoped { AddRefHfont(hFont?.getPointer(this)) }
    fun ReleaseHfont(hFont: CPointer<*>?): Int = checkHresult(abiIFont_25(ptr, hFont))
    fun ReleaseHfont(hFont: CValuesRef<*>?): Int = memScoped { ReleaseHfont(hFont?.getPointer(this)) }
    fun SetHdc(hDC: CPointer<*>?): Int = checkHresult(abiIFont_26(ptr, hDC))
    fun SetHdc(hDC: CValuesRef<*>?): Int = memScoped { SetHdc(hDC?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbef6e002u, 0xa874u, 0x101au, 0x8bba00aa00300cabuL)
    }
}

interface IFontImpl {
    fun get_Name(pName: COpaquePointer?): Int
    fun put_Name(name: COpaquePointer?): Int
    fun get_Size(pSize: COpaquePointer?): Int
    fun get_Bold(pBold: COpaquePointer?): Int
    fun put_Bold(bold: Int): Int
    fun get_Italic(pItalic: COpaquePointer?): Int
    fun put_Italic(italic: Int): Int
    fun get_Underline(pUnderline: COpaquePointer?): Int
    fun put_Underline(underline: Int): Int
    fun get_Strikethrough(pStrikethrough: COpaquePointer?): Int
    fun put_Strikethrough(strikethrough: Int): Int
    fun get_Weight(pWeight: COpaquePointer?): Int
    fun put_Weight(weight: Short): Int
    fun get_Charset(pCharset: COpaquePointer?): Int
    fun put_Charset(charset: Short): Int
    fun get_hFont(phFont: COpaquePointer?): Int
    fun Clone(ppFont: COpaquePointer?): Int
    fun IsEqual(pFontOther: COpaquePointer?): Int
    fun SetRatio(cyLogical: Int, cyHimetric: Int): Int
    fun QueryTextMetrics(pTM: COpaquePointer?): Int
    fun AddRefHfont(hFont: COpaquePointer?): Int
    fun ReleaseHfont(hFont: COpaquePointer?): Int
    fun SetHdc(hDC: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbef6e002u, 0xa874u, 0x101au, 0x8bba00aa00300cabuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbef6e002u, 0xa874u, 0x101au, 0x8bba00aa00300cabuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFontImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFontImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFontImpl).get_Size(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFontImpl).get_Bold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFontImpl).put_Bold(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFontImpl).get_Italic(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFontImpl).put_Italic(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFontImpl).get_Underline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFontImpl).put_Underline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFontImpl).get_Strikethrough(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFontImpl).put_Strikethrough(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFontImpl).get_Weight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFontImpl).put_Weight(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFontImpl).get_Charset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IFontImpl).put_Charset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFontImpl).get_hFont(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFontImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFontImpl).IsEqual(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IFontImpl).SetRatio(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFontImpl).QueryTextMetrics(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFontImpl).AddRefHfont(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFontImpl).ReleaseHfont(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFontImpl).SetHdc(a0) } },
            ))
        }
    }
}

open class IFontDisp(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbef6e003u, 0xa874u, 0x101au, 0x8bba00aa00300cabuL)
    }
}

interface IFontDispImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbef6e003u, 0xa874u, 0x101au, 0x8bba00aa00300cabuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbef6e003u, 0xa874u, 0x101au, 0x8bba00aa00300cabuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFontDispImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFontDispImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFontDispImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFontDispImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

open class IFontEventsDisp(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ef6100au, 0xaf88u, 0x11d0u, 0x984600c04fc29993uL)
    }
}

interface IFontEventsDispImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ef6100au, 0xaf88u, 0x11d0u, 0x984600c04fc29993uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4ef6100au, 0xaf88u, 0x11d0u, 0x984600c04fc29993uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFontEventsDispImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IFontEventsDispImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IFontEventsDispImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IFontEventsDispImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

typealias IGNOREMIME = Int

const val IGNOREMIME_PROMPT: Int = 1

const val IGNOREMIME_TEXT: Int = 2

private fun abiIGetOleObject_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IGetOleObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOleObject(riid: CPointer<*>?, ppvObj: CPointer<*>?): Int = checkHresult(abiIGetOleObject_3(ptr, riid, ppvObj))
    fun GetOleObject(riid: CValuesRef<*>?, ppvObj: CValuesRef<*>?): Int = memScoped { GetOleObject(riid?.getPointer(this), ppvObj?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a701da0u, 0x4febu, 0x101bu, 0xa82e08002b2b2337uL)
    }
}

interface IGetOleObjectImpl {
    fun GetOleObject(riid: COpaquePointer?, ppvObj: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a701da0u, 0x4febu, 0x101bu, 0xa82e08002b2b2337uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8a701da0u, 0x4febu, 0x101bu, 0xa82e08002b2b2337uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IGetOleObjectImpl).GetOleObject(a0, a1) } },
            ))
        }
    }
}

private fun abiIGetVBAObject_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

open class IGetVBAObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetObject(riid: CPointer<*>?, ppvObj: CPointer<*>?, dwReserved: UInt): Int = checkHresult(abiIGetVBAObject_3(ptr, riid, ppvObj, dwReserved))
    fun GetObject(riid: CValuesRef<*>?, ppvObj: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { GetObject(riid?.getPointer(this), ppvObj?.getPointer(this), dwReserved) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91733a60u, 0x3f4cu, 0x101bu, 0xa3f600aa0034e4e9uL)
    }
}

interface IGetVBAObjectImpl {
    fun GetObject(riid: COpaquePointer?, ppvObj: COpaquePointer?, dwReserved: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91733a60u, 0x3f4cu, 0x101bu, 0xa3f600aa0034e4e9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x91733a60u, 0x3f4cu, 0x101bu, 0xa3f600aa0034e4e9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IGetVBAObjectImpl).GetObject(a0, a1, a2) } },
            ))
        }
    }
}

typealias INSERT_OBJECT_FLAGS = UInt

const val IOF_SHOWHELP: UInt = 0x1u

const val IOF_SELECTCREATENEW: UInt = 0x2u

const val IOF_SELECTCREATEFROMFILE: UInt = 0x4u

const val IOF_CHECKLINK: UInt = 0x8u

const val IOF_CHECKDISPLAYASICON: UInt = 0x10u

const val IOF_CREATENEWOBJECT: UInt = 0x20u

const val IOF_CREATEFILEOBJECT: UInt = 0x40u

const val IOF_CREATELINKOBJECT: UInt = 0x80u

const val IOF_DISABLELINK: UInt = 0x100u

const val IOF_VERIFYSERVERSEXIST: UInt = 0x200u

const val IOF_DISABLEDISPLAYASICON: UInt = 0x400u

const val IOF_HIDECHANGEICON: UInt = 0x800u

const val IOF_SHOWINSERTCONTROL: UInt = 0x1000u

const val IOF_SELECTCREATECONTROL: UInt = 0x2000u

class INTERFACEDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pmethdata: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cMembers: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

private fun abiIObjectIdentity_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IObjectIdentity(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsEqualObject(punk: CPointer<*>?): Int = checkHresult(abiIObjectIdentity_3(ptr, punk))
    fun IsEqualObject(punk: CValuesRef<*>?): Int = memScoped { IsEqualObject(punk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca04b7e6u, 0xd21u, 0x11d1u, 0x8cc500c04fc2b085uL)
    }
}

interface IObjectIdentityImpl {
    fun IsEqualObject(punk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca04b7e6u, 0xd21u, 0x11d1u, 0x8cc500c04fc2b085uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xca04b7e6u, 0xd21u, 0x11d1u, 0x8cc500c04fc2b085uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectIdentityImpl).IsEqualObject(a0) } },
            ))
        }
    }
}

private fun abiIObjectWithSite_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIObjectWithSite_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IObjectWithSite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetSite(pUnkSite: CPointer<*>?): Int = checkHresult(abiIObjectWithSite_3(ptr, pUnkSite))
    fun SetSite(pUnkSite: CValuesRef<*>?): Int = memScoped { SetSite(pUnkSite?.getPointer(this)) }
    fun GetSite(riid: CPointer<*>?, ppvSite: CPointer<*>?): Int = checkHresult(abiIObjectWithSite_4(ptr, riid, ppvSite))
    fun GetSite(riid: CValuesRef<*>?, ppvSite: CValuesRef<*>?): Int = memScoped { GetSite(riid?.getPointer(this), ppvSite?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc4801a3u, 0x2ba9u, 0x11cfu, 0xa22900aa003d7352uL)
    }
}

interface IObjectWithSiteImpl {
    fun SetSite(pUnkSite: COpaquePointer?): Int
    fun GetSite(riid: COpaquePointer?, ppvSite: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc4801a3u, 0x2ba9u, 0x11cfu, 0xa22900aa003d7352uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfc4801a3u, 0x2ba9u, 0x11cfu, 0xa22900aa003d7352uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectWithSiteImpl).SetSite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IObjectWithSiteImpl).GetSite(a0, a1) } },
            ))
        }
    }
}

private fun abiIOleAdviseHolder_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOleAdviseHolder_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIOleAdviseHolder_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleAdviseHolder_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleAdviseHolder_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleAdviseHolder_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IOleAdviseHolder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Advise(pAdvise: CPointer<*>?, pdwConnection: CPointer<*>?): Int = checkHresult(abiIOleAdviseHolder_3(ptr, pAdvise, pdwConnection))
    fun Advise(pAdvise: CValuesRef<*>?, pdwConnection: CValuesRef<*>?): Int = memScoped { Advise(pAdvise?.getPointer(this), pdwConnection?.getPointer(this)) }
    fun Unadvise(dwConnection: UInt): Int = checkHresult(abiIOleAdviseHolder_4(ptr, dwConnection))
    fun EnumAdvise(ppenumAdvise: CPointer<*>?): Int = checkHresult(abiIOleAdviseHolder_5(ptr, ppenumAdvise))
    fun EnumAdvise(ppenumAdvise: CValuesRef<*>?): Int = memScoped { EnumAdvise(ppenumAdvise?.getPointer(this)) }
    fun SendOnRename(pmk: CPointer<*>?): Int = checkHresult(abiIOleAdviseHolder_6(ptr, pmk))
    fun SendOnRename(pmk: CValuesRef<*>?): Int = memScoped { SendOnRename(pmk?.getPointer(this)) }
    fun SendOnSave(): Int = checkHresult(abiIOleAdviseHolder_7(ptr))
    fun SendOnClose(): Int = checkHresult(abiIOleAdviseHolder_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x111u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IOleAdviseHolderImpl {
    fun Advise(pAdvise: COpaquePointer?, pdwConnection: COpaquePointer?): Int
    fun Unadvise(dwConnection: UInt): Int
    fun EnumAdvise(ppenumAdvise: COpaquePointer?): Int
    fun SendOnRename(pmk: COpaquePointer?): Int
    fun SendOnSave(): Int
    fun SendOnClose(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x111u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x111u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOleAdviseHolderImpl).Advise(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOleAdviseHolderImpl).Unadvise(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleAdviseHolderImpl).EnumAdvise(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleAdviseHolderImpl).SendOnRename(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleAdviseHolderImpl).SendOnSave() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleAdviseHolderImpl).SendOnClose() } },
            ))
        }
    }
}

private fun abiIOleCache_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIOleCache_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIOleCache_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleCache_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleCache_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class IOleCache(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Cache(pformatetc: CPointer<*>?, advf: UInt, pdwConnection: CPointer<*>?): Int = checkHresult(abiIOleCache_3(ptr, pformatetc, advf, pdwConnection))
    fun Cache(pformatetc: CValuesRef<*>?, advf: UInt, pdwConnection: CValuesRef<*>?): Int = memScoped { Cache(pformatetc?.getPointer(this), advf, pdwConnection?.getPointer(this)) }
    fun Uncache(dwConnection: UInt): Int = checkHresult(abiIOleCache_4(ptr, dwConnection))
    fun EnumCache(ppenumSTATDATA: CPointer<*>?): Int = checkHresult(abiIOleCache_5(ptr, ppenumSTATDATA))
    fun EnumCache(ppenumSTATDATA: CValuesRef<*>?): Int = memScoped { EnumCache(ppenumSTATDATA?.getPointer(this)) }
    fun InitCache(pDataObject: CPointer<*>?): Int = checkHresult(abiIOleCache_6(ptr, pDataObject))
    fun InitCache(pDataObject: CValuesRef<*>?): Int = memScoped { InitCache(pDataObject?.getPointer(this)) }
    fun SetData(pformatetc: CPointer<*>?, pmedium: CPointer<*>?, fRelease: Int): Int = checkHresult(abiIOleCache_7(ptr, pformatetc, pmedium, fRelease))
    fun SetData(pformatetc: CValuesRef<*>?, pmedium: CValuesRef<*>?, fRelease: Int): Int = memScoped { SetData(pformatetc?.getPointer(this), pmedium?.getPointer(this), fRelease) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11eu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IOleCacheImpl {
    fun Cache(pformatetc: COpaquePointer?, advf: UInt, pdwConnection: COpaquePointer?): Int
    fun Uncache(dwConnection: UInt): Int
    fun EnumCache(ppenumSTATDATA: COpaquePointer?): Int
    fun InitCache(pDataObject: COpaquePointer?): Int
    fun SetData(pformatetc: COpaquePointer?, pmedium: COpaquePointer?, fRelease: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11eu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11eu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IOleCacheImpl).Cache(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOleCacheImpl).Uncache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleCacheImpl).EnumCache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleCacheImpl).InitCache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOleCacheImpl).SetData(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIOleCache2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIOleCache2_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IOleCache2(ptr: COpaquePointer) : IOleCache(ptr) {
    fun UpdateCache(pDataObject: CPointer<*>?, grfUpdf: UInt, pReserved: CPointer<*>?): Int = checkHresult(abiIOleCache2_8(ptr, pDataObject, grfUpdf, pReserved))
    fun UpdateCache(pDataObject: CValuesRef<*>?, grfUpdf: UInt, pReserved: CValuesRef<*>?): Int = memScoped { UpdateCache(pDataObject?.getPointer(this), grfUpdf, pReserved?.getPointer(this)) }
    fun DiscardCache(dwDiscardOptions: UInt): Int = checkHresult(abiIOleCache2_9(ptr, dwDiscardOptions))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x128u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IOleCache2Impl : IOleCacheImpl {
    fun UpdateCache(pDataObject: COpaquePointer?, grfUpdf: UInt, pReserved: COpaquePointer?): Int
    fun DiscardCache(dwDiscardOptions: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x128u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x128u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x11eu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IOleCache2Impl).Cache(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOleCache2Impl).Uncache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleCache2Impl).EnumCache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleCache2Impl).InitCache(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOleCache2Impl).SetData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IOleCache2Impl).UpdateCache(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOleCache2Impl).DiscardCache(a0) } },
            ))
        }
    }
}

private fun abiIOleCacheControl_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleCacheControl_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IOleCacheControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnRun(pDataObject: CPointer<*>?): Int = checkHresult(abiIOleCacheControl_3(ptr, pDataObject))
    fun OnRun(pDataObject: CValuesRef<*>?): Int = memScoped { OnRun(pDataObject?.getPointer(this)) }
    fun OnStop(): Int = checkHresult(abiIOleCacheControl_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x129u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IOleCacheControlImpl {
    fun OnRun(pDataObject: COpaquePointer?): Int
    fun OnStop(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x129u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x129u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleCacheControlImpl).OnRun(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleCacheControlImpl).OnStop() } },
            ))
        }
    }
}

private fun abiIOleClientSite_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleClientSite_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIOleClientSite_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleClientSite_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleClientSite_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIOleClientSite_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IOleClientSite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SaveObject(): Int = checkHresult(abiIOleClientSite_3(ptr))
    fun GetMoniker(dwAssign: UInt, dwWhichMoniker: UInt, ppmk: CPointer<*>?): Int = checkHresult(abiIOleClientSite_4(ptr, dwAssign, dwWhichMoniker, ppmk))
    fun GetMoniker(dwAssign: UInt, dwWhichMoniker: UInt, ppmk: CValuesRef<*>?): Int = memScoped { GetMoniker(dwAssign, dwWhichMoniker, ppmk?.getPointer(this)) }
    fun GetContainer(ppContainer: CPointer<*>?): Int = checkHresult(abiIOleClientSite_5(ptr, ppContainer))
    fun GetContainer(ppContainer: CValuesRef<*>?): Int = memScoped { GetContainer(ppContainer?.getPointer(this)) }
    fun ShowObject(): Int = checkHresult(abiIOleClientSite_6(ptr))
    fun OnShowWindow(fShow: Int): Int = checkHresult(abiIOleClientSite_7(ptr, fShow))
    fun RequestNewObjectLayout(): Int = checkHresult(abiIOleClientSite_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x118u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IOleClientSiteImpl {
    fun SaveObject(): Int
    fun GetMoniker(dwAssign: UInt, dwWhichMoniker: UInt, ppmk: COpaquePointer?): Int
    fun GetContainer(ppContainer: COpaquePointer?): Int
    fun ShowObject(): Int
    fun OnShowWindow(fShow: Int): Int
    fun RequestNewObjectLayout(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x118u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x118u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleClientSiteImpl).SaveObject() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IOleClientSiteImpl).GetMoniker(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleClientSiteImpl).GetContainer(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleClientSiteImpl).ShowObject() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleClientSiteImpl).OnShowWindow(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleClientSiteImpl).RequestNewObjectLayout() } },
            ))
        }
    }
}

private fun abiIOleCommandTarget_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIOleCommandTarget_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

open class IOleCommandTarget(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QueryStatus(pguidCmdGroup: CPointer<*>?, cCmds: UInt, prgCmds: CPointer<*>?, pCmdText: CPointer<*>?): Int = checkHresult(abiIOleCommandTarget_3(ptr, pguidCmdGroup, cCmds, prgCmds, pCmdText))
    fun QueryStatus(pguidCmdGroup: CValuesRef<*>?, cCmds: UInt, prgCmds: CValuesRef<*>?, pCmdText: CValuesRef<*>?): Int = memScoped { QueryStatus(pguidCmdGroup?.getPointer(this), cCmds, prgCmds?.getPointer(this), pCmdText?.getPointer(this)) }
    fun Exec(pguidCmdGroup: CPointer<*>?, nCmdID: UInt, nCmdexecopt: UInt, pvaIn: CPointer<*>?, pvaOut: CPointer<*>?): Int = checkHresult(abiIOleCommandTarget_4(ptr, pguidCmdGroup, nCmdID, nCmdexecopt, pvaIn, pvaOut))
    fun Exec(pguidCmdGroup: CValuesRef<*>?, nCmdID: UInt, nCmdexecopt: UInt, pvaIn: CValuesRef<*>?, pvaOut: CValuesRef<*>?): Int = memScoped { Exec(pguidCmdGroup?.getPointer(this), nCmdID, nCmdexecopt, pvaIn?.getPointer(this), pvaOut?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb722bccbu, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)
    }
}

interface IOleCommandTargetImpl {
    fun QueryStatus(pguidCmdGroup: COpaquePointer?, cCmds: UInt, prgCmds: COpaquePointer?, pCmdText: COpaquePointer?): Int
    fun Exec(pguidCmdGroup: COpaquePointer?, nCmdID: UInt, nCmdexecopt: UInt, pvaIn: COpaquePointer?, pvaOut: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb722bccbu, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb722bccbu, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IOleCommandTargetImpl).QueryStatus(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IOleCommandTargetImpl).Exec(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIOleContainer_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIOleContainer_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IOleContainer(ptr: COpaquePointer) : IParseDisplayName(ptr) {
    fun EnumObjects(grfFlags: UInt, ppenum: CPointer<*>?): Int = checkHresult(abiIOleContainer_4(ptr, grfFlags, ppenum))
    fun EnumObjects(grfFlags: UInt, ppenum: CValuesRef<*>?): Int = memScoped { EnumObjects(grfFlags, ppenum?.getPointer(this)) }
    fun LockContainer(fLock: Int): Int = checkHresult(abiIOleContainer_5(ptr, fLock))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11bu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IOleContainerImpl : IParseDisplayNameImpl {
    fun EnumObjects(grfFlags: UInt, ppenum: COpaquePointer?): Int
    fun LockContainer(fLock: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11bu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11bu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x11au, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IOleContainerImpl).ParseDisplayName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IOleContainerImpl).EnumObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleContainerImpl).LockContainer(a0) } },
            ))
        }
    }
}

private fun abiIOleControl_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleControl_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleControl_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIOleControl_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IOleControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetControlInfo(pCI: CPointer<*>?): Int = checkHresult(abiIOleControl_3(ptr, pCI))
    fun GetControlInfo(pCI: CValuesRef<*>?): Int = memScoped { GetControlInfo(pCI?.getPointer(this)) }
    fun OnMnemonic(pMsg: CPointer<*>?): Int = checkHresult(abiIOleControl_4(ptr, pMsg))
    fun OnMnemonic(pMsg: CValuesRef<*>?): Int = memScoped { OnMnemonic(pMsg?.getPointer(this)) }
    fun OnAmbientPropertyChange(dispID: Int): Int = checkHresult(abiIOleControl_5(ptr, dispID))
    fun FreezeEvents(bFreeze: Int): Int = checkHresult(abiIOleControl_6(ptr, bFreeze))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b288u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)
    }
}

interface IOleControlImpl {
    fun GetControlInfo(pCI: COpaquePointer?): Int
    fun OnMnemonic(pMsg: COpaquePointer?): Int
    fun OnAmbientPropertyChange(dispID: Int): Int
    fun FreezeEvents(bFreeze: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b288u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb196b288u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleControlImpl).GetControlInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleControlImpl).OnMnemonic(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleControlImpl).OnAmbientPropertyChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleControlImpl).FreezeEvents(a0) } },
            ))
        }
    }
}

private fun abiIOleControlSite_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleControlSite_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIOleControlSite_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleControlSite_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIOleControlSite_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIOleControlSite_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIOleControlSite_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IOleControlSite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnControlInfoChanged(): Int = checkHresult(abiIOleControlSite_3(ptr))
    fun LockInPlaceActive(fLock: Int): Int = checkHresult(abiIOleControlSite_4(ptr, fLock))
    fun GetExtendedControl(ppDisp: CPointer<*>?): Int = checkHresult(abiIOleControlSite_5(ptr, ppDisp))
    fun GetExtendedControl(ppDisp: CValuesRef<*>?): Int = memScoped { GetExtendedControl(ppDisp?.getPointer(this)) }
    fun TransformCoords(pPtlHimetric: CPointer<*>?, pPtfContainer: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIOleControlSite_6(ptr, pPtlHimetric, pPtfContainer, dwFlags))
    fun TransformCoords(pPtlHimetric: CValuesRef<*>?, pPtfContainer: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { TransformCoords(pPtlHimetric?.getPointer(this), pPtfContainer?.getPointer(this), dwFlags) }
    fun TranslateAccelerator(pMsg: CPointer<*>?, grfModifiers: UInt): Int = checkHresult(abiIOleControlSite_7(ptr, pMsg, grfModifiers))
    fun TranslateAccelerator(pMsg: CValuesRef<*>?, grfModifiers: UInt): Int = memScoped { TranslateAccelerator(pMsg?.getPointer(this), grfModifiers) }
    fun OnFocus(fGotFocus: Int): Int = checkHresult(abiIOleControlSite_8(ptr, fGotFocus))
    fun ShowPropertyFrame(): Int = checkHresult(abiIOleControlSite_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b289u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)
    }
}

interface IOleControlSiteImpl {
    fun OnControlInfoChanged(): Int
    fun LockInPlaceActive(fLock: Int): Int
    fun GetExtendedControl(ppDisp: COpaquePointer?): Int
    fun TransformCoords(pPtlHimetric: COpaquePointer?, pPtfContainer: COpaquePointer?, dwFlags: UInt): Int
    fun TranslateAccelerator(pMsg: COpaquePointer?, grfModifiers: UInt): Int
    fun OnFocus(fGotFocus: Int): Int
    fun ShowPropertyFrame(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b289u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb196b289u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleControlSiteImpl).OnControlInfoChanged() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleControlSiteImpl).LockInPlaceActive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleControlSiteImpl).GetExtendedControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IOleControlSiteImpl).TransformCoords(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IOleControlSiteImpl).TranslateAccelerator(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleControlSiteImpl).OnFocus(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleControlSiteImpl).ShowPropertyFrame() } },
            ))
        }
    }
}

private fun abiIOleDocument_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIOleDocument_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleDocument_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IOleDocument(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateView(pIPSite: CPointer<*>?, pstm: CPointer<*>?, dwReserved: UInt, ppView: CPointer<*>?): Int = checkHresult(abiIOleDocument_3(ptr, pIPSite, pstm, dwReserved, ppView))
    fun CreateView(pIPSite: CValuesRef<*>?, pstm: CValuesRef<*>?, dwReserved: UInt, ppView: CValuesRef<*>?): Int = memScoped { CreateView(pIPSite?.getPointer(this), pstm?.getPointer(this), dwReserved, ppView?.getPointer(this)) }
    fun GetDocMiscStatus(pdwStatus: CPointer<*>?): Int = checkHresult(abiIOleDocument_4(ptr, pdwStatus))
    fun GetDocMiscStatus(pdwStatus: CValuesRef<*>?): Int = memScoped { GetDocMiscStatus(pdwStatus?.getPointer(this)) }
    fun EnumViews(ppEnum: CPointer<*>?, ppView: CPointer<*>?): Int = checkHresult(abiIOleDocument_5(ptr, ppEnum, ppView))
    fun EnumViews(ppEnum: CValuesRef<*>?, ppView: CValuesRef<*>?): Int = memScoped { EnumViews(ppEnum?.getPointer(this), ppView?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb722bcc5u, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)
    }
}

interface IOleDocumentImpl {
    fun CreateView(pIPSite: COpaquePointer?, pstm: COpaquePointer?, dwReserved: UInt, ppView: COpaquePointer?): Int
    fun GetDocMiscStatus(pdwStatus: COpaquePointer?): Int
    fun EnumViews(ppEnum: COpaquePointer?, ppView: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb722bcc5u, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb722bcc5u, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IOleDocumentImpl).CreateView(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleDocumentImpl).GetDocMiscStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOleDocumentImpl).EnumViews(a0, a1) } },
            ))
        }
    }
}

private fun abiIOleDocumentSite_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOleDocumentSite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ActivateMe(pViewToActivate: CPointer<*>?): Int = checkHresult(abiIOleDocumentSite_3(ptr, pViewToActivate))
    fun ActivateMe(pViewToActivate: CValuesRef<*>?): Int = memScoped { ActivateMe(pViewToActivate?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb722bcc7u, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)
    }
}

interface IOleDocumentSiteImpl {
    fun ActivateMe(pViewToActivate: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb722bcc7u, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb722bcc7u, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleDocumentSiteImpl).ActivateMe(a0) } },
            ))
        }
    }
}

private fun abiIOleDocumentView_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleDocumentView_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleDocumentView_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleDocumentView_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleDocumentView_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleDocumentView_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIOleDocumentView_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIOleDocumentView_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIOleDocumentView_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleDocumentView_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIOleDocumentView_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleDocumentView_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleDocumentView_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IOleDocumentView(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetInPlaceSite(pIPSite: CPointer<*>?): Int = checkHresult(abiIOleDocumentView_3(ptr, pIPSite))
    fun SetInPlaceSite(pIPSite: CValuesRef<*>?): Int = memScoped { SetInPlaceSite(pIPSite?.getPointer(this)) }
    fun GetInPlaceSite(ppIPSite: CPointer<*>?): Int = checkHresult(abiIOleDocumentView_4(ptr, ppIPSite))
    fun GetInPlaceSite(ppIPSite: CValuesRef<*>?): Int = memScoped { GetInPlaceSite(ppIPSite?.getPointer(this)) }
    fun GetDocument(ppunk: CPointer<*>?): Int = checkHresult(abiIOleDocumentView_5(ptr, ppunk))
    fun GetDocument(ppunk: CValuesRef<*>?): Int = memScoped { GetDocument(ppunk?.getPointer(this)) }
    fun SetRect(prcView: CPointer<*>?): Int = checkHresult(abiIOleDocumentView_6(ptr, prcView))
    fun SetRect(prcView: CValuesRef<*>?): Int = memScoped { SetRect(prcView?.getPointer(this)) }
    fun GetRect(prcView: CPointer<*>?): Int = checkHresult(abiIOleDocumentView_7(ptr, prcView))
    fun GetRect(prcView: CValuesRef<*>?): Int = memScoped { GetRect(prcView?.getPointer(this)) }
    fun SetRectComplex(prcView: CPointer<*>?, prcHScroll: CPointer<*>?, prcVScroll: CPointer<*>?, prcSizeBox: CPointer<*>?): Int = checkHresult(abiIOleDocumentView_8(ptr, prcView, prcHScroll, prcVScroll, prcSizeBox))
    fun SetRectComplex(prcView: CValuesRef<*>?, prcHScroll: CValuesRef<*>?, prcVScroll: CValuesRef<*>?, prcSizeBox: CValuesRef<*>?): Int = memScoped { SetRectComplex(prcView?.getPointer(this), prcHScroll?.getPointer(this), prcVScroll?.getPointer(this), prcSizeBox?.getPointer(this)) }
    fun Show(fShow: Int): Int = checkHresult(abiIOleDocumentView_9(ptr, fShow))
    fun UIActivate(fUIActivate: Int): Int = checkHresult(abiIOleDocumentView_10(ptr, fUIActivate))
    fun Open(): Int = checkHresult(abiIOleDocumentView_11(ptr))
    fun CloseView(dwReserved: UInt): Int = checkHresult(abiIOleDocumentView_12(ptr, dwReserved))
    fun SaveViewState(pstm: CPointer<*>?): Int = checkHresult(abiIOleDocumentView_13(ptr, pstm))
    fun SaveViewState(pstm: CValuesRef<*>?): Int = memScoped { SaveViewState(pstm?.getPointer(this)) }
    fun ApplyViewState(pstm: CPointer<*>?): Int = checkHresult(abiIOleDocumentView_14(ptr, pstm))
    fun ApplyViewState(pstm: CValuesRef<*>?): Int = memScoped { ApplyViewState(pstm?.getPointer(this)) }
    fun Clone(pIPSiteNew: CPointer<*>?, ppViewNew: CPointer<*>?): Int = checkHresult(abiIOleDocumentView_15(ptr, pIPSiteNew, ppViewNew))
    fun Clone(pIPSiteNew: CValuesRef<*>?, ppViewNew: CValuesRef<*>?): Int = memScoped { Clone(pIPSiteNew?.getPointer(this), ppViewNew?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb722bcc6u, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)
    }
}

interface IOleDocumentViewImpl {
    fun SetInPlaceSite(pIPSite: COpaquePointer?): Int
    fun GetInPlaceSite(ppIPSite: COpaquePointer?): Int
    fun GetDocument(ppunk: COpaquePointer?): Int
    fun SetRect(prcView: COpaquePointer?): Int
    fun GetRect(prcView: COpaquePointer?): Int
    fun SetRectComplex(prcView: COpaquePointer?, prcHScroll: COpaquePointer?, prcVScroll: COpaquePointer?, prcSizeBox: COpaquePointer?): Int
    fun Show(fShow: Int): Int
    fun UIActivate(fUIActivate: Int): Int
    fun Open(): Int
    fun CloseView(dwReserved: UInt): Int
    fun SaveViewState(pstm: COpaquePointer?): Int
    fun ApplyViewState(pstm: COpaquePointer?): Int
    fun Clone(pIPSiteNew: COpaquePointer?, ppViewNew: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb722bcc6u, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb722bcc6u, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleDocumentViewImpl).SetInPlaceSite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleDocumentViewImpl).GetInPlaceSite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleDocumentViewImpl).GetDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleDocumentViewImpl).SetRect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleDocumentViewImpl).GetRect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IOleDocumentViewImpl).SetRectComplex(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleDocumentViewImpl).Show(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleDocumentViewImpl).UIActivate(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleDocumentViewImpl).Open() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOleDocumentViewImpl).CloseView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleDocumentViewImpl).SaveViewState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleDocumentViewImpl).ApplyViewState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOleDocumentViewImpl).Clone(a0, a1) } },
            ))
        }
    }
}

private fun abiIOleInPlaceActiveObject_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleInPlaceActiveObject_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIOleInPlaceActiveObject_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIOleInPlaceActiveObject_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIOleInPlaceActiveObject_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IOleInPlaceActiveObject(ptr: COpaquePointer) : IOleWindow(ptr) {
    fun TranslateAccelerator(lpmsg: CPointer<*>?): Int = checkHresult(abiIOleInPlaceActiveObject_5(ptr, lpmsg))
    fun TranslateAccelerator(lpmsg: CValuesRef<*>?): Int = memScoped { TranslateAccelerator(lpmsg?.getPointer(this)) }
    fun OnFrameWindowActivate(fActivate: Int): Int = checkHresult(abiIOleInPlaceActiveObject_6(ptr, fActivate))
    fun OnDocWindowActivate(fActivate: Int): Int = checkHresult(abiIOleInPlaceActiveObject_7(ptr, fActivate))
    fun ResizeBorder(prcBorder: CPointer<*>?, pUIWindow: CPointer<*>?, fFrameWindow: Int): Int = checkHresult(abiIOleInPlaceActiveObject_8(ptr, prcBorder, pUIWindow, fFrameWindow))
    fun ResizeBorder(prcBorder: CValuesRef<*>?, pUIWindow: CValuesRef<*>?, fFrameWindow: Int): Int = memScoped { ResizeBorder(prcBorder?.getPointer(this), pUIWindow?.getPointer(this), fFrameWindow) }
    fun EnableModeless(fEnable: Int): Int = checkHresult(abiIOleInPlaceActiveObject_9(ptr, fEnable))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x117u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IOleInPlaceActiveObjectImpl : IOleWindowImpl {
    fun TranslateAccelerator(lpmsg: COpaquePointer?): Int
    fun OnFrameWindowActivate(fActivate: Int): Int
    fun OnDocWindowActivate(fActivate: Int): Int
    fun ResizeBorder(prcBorder: COpaquePointer?, pUIWindow: COpaquePointer?, fFrameWindow: Int): Int
    fun EnableModeless(fEnable: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x117u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x117u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x114u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceActiveObjectImpl).GetWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceActiveObjectImpl).ContextSensitiveHelp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceActiveObjectImpl).TranslateAccelerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceActiveObjectImpl).OnFrameWindowActivate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceActiveObjectImpl).OnDocWindowActivate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOleInPlaceActiveObjectImpl).ResizeBorder(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceActiveObjectImpl).EnableModeless(a0) } },
            ))
        }
    }
}

private fun abiIOleInPlaceFrame_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOleInPlaceFrame_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIOleInPlaceFrame_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleInPlaceFrame_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleInPlaceFrame_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIOleInPlaceFrame_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IOleInPlaceFrame(ptr: COpaquePointer) : IOleInPlaceUIWindow(ptr) {
    fun InsertMenus(hmenuShared: CPointer<*>?, lpMenuWidths: CPointer<*>?): Int = checkHresult(abiIOleInPlaceFrame_9(ptr, hmenuShared, lpMenuWidths))
    fun InsertMenus(hmenuShared: CValuesRef<*>?, lpMenuWidths: CValuesRef<*>?): Int = memScoped { InsertMenus(hmenuShared?.getPointer(this), lpMenuWidths?.getPointer(this)) }
    fun SetMenu(hmenuShared: CPointer<*>?, holemenu: Long, hwndActiveObject: CPointer<*>?): Int = checkHresult(abiIOleInPlaceFrame_10(ptr, hmenuShared, holemenu, hwndActiveObject))
    fun SetMenu(hmenuShared: CValuesRef<*>?, holemenu: Long, hwndActiveObject: CValuesRef<*>?): Int = memScoped { SetMenu(hmenuShared?.getPointer(this), holemenu, hwndActiveObject?.getPointer(this)) }
    fun RemoveMenus(hmenuShared: CPointer<*>?): Int = checkHresult(abiIOleInPlaceFrame_11(ptr, hmenuShared))
    fun RemoveMenus(hmenuShared: CValuesRef<*>?): Int = memScoped { RemoveMenus(hmenuShared?.getPointer(this)) }
    fun SetStatusText(pszStatusText: CPointer<*>?): Int = checkHresult(abiIOleInPlaceFrame_12(ptr, pszStatusText))
    fun SetStatusText(pszStatusText: CValuesRef<*>?): Int = memScoped { SetStatusText(pszStatusText?.getPointer(this)) }
    fun EnableModeless(fEnable: Int): Int = checkHresult(abiIOleInPlaceFrame_13(ptr, fEnable))
    fun TranslateAccelerator(lpmsg: CPointer<*>?, wID: UShort): Int = checkHresult(abiIOleInPlaceFrame_14(ptr, lpmsg, wID))
    fun TranslateAccelerator(lpmsg: CValuesRef<*>?, wID: UShort): Int = memScoped { TranslateAccelerator(lpmsg?.getPointer(this), wID) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x116u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IOleInPlaceFrameImpl : IOleInPlaceUIWindowImpl {
    fun InsertMenus(hmenuShared: COpaquePointer?, lpMenuWidths: COpaquePointer?): Int
    fun SetMenu(hmenuShared: COpaquePointer?, holemenu: Long, hwndActiveObject: COpaquePointer?): Int
    fun RemoveMenus(hmenuShared: COpaquePointer?): Int
    fun SetStatusText(pszStatusText: COpaquePointer?): Int
    fun EnableModeless(fEnable: Int): Int
    fun TranslateAccelerator(lpmsg: COpaquePointer?, wID: UShort): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x116u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x116u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x115u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x114u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceFrameImpl).GetWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceFrameImpl).ContextSensitiveHelp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceFrameImpl).GetBorder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceFrameImpl).RequestBorderSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceFrameImpl).SetBorderSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOleInPlaceFrameImpl).SetActiveObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOleInPlaceFrameImpl).InsertMenus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: COpaquePointer? -> implemented(self) { (it as IOleInPlaceFrameImpl).SetMenu(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceFrameImpl).RemoveMenus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceFrameImpl).SetStatusText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceFrameImpl).EnableModeless(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort -> implemented(self) { (it as IOleInPlaceFrameImpl).TranslateAccelerator(a0, a1) } },
            ))
        }
    }
}

private fun abiIOleInPlaceObject_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleInPlaceObject_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleInPlaceObject_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOleInPlaceObject_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IOleInPlaceObject(ptr: COpaquePointer) : IOleWindow(ptr) {
    fun InPlaceDeactivate(): Int = checkHresult(abiIOleInPlaceObject_5(ptr))
    fun UIDeactivate(): Int = checkHresult(abiIOleInPlaceObject_6(ptr))
    fun SetObjectRects(lprcPosRect: CPointer<*>?, lprcClipRect: CPointer<*>?): Int = checkHresult(abiIOleInPlaceObject_7(ptr, lprcPosRect, lprcClipRect))
    fun SetObjectRects(lprcPosRect: CValuesRef<*>?, lprcClipRect: CValuesRef<*>?): Int = memScoped { SetObjectRects(lprcPosRect?.getPointer(this), lprcClipRect?.getPointer(this)) }
    fun ReactivateAndUndo(): Int = checkHresult(abiIOleInPlaceObject_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x113u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IOleInPlaceObjectImpl : IOleWindowImpl {
    fun InPlaceDeactivate(): Int
    fun UIDeactivate(): Int
    fun SetObjectRects(lprcPosRect: COpaquePointer?, lprcClipRect: COpaquePointer?): Int
    fun ReactivateAndUndo(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x113u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x113u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x114u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceObjectImpl).GetWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceObjectImpl).ContextSensitiveHelp(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceObjectImpl).InPlaceDeactivate() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceObjectImpl).UIDeactivate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOleInPlaceObjectImpl).SetObjectRects(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceObjectImpl).ReactivateAndUndo() } },
            ))
        }
    }
}

private fun abiIOleInPlaceObjectWindowless_9(self: COpaquePointer?, a0: UInt, a1: ULong, a2: Long, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), a2, address(a3))

private fun abiIOleInPlaceObjectWindowless_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOleInPlaceObjectWindowless(ptr: COpaquePointer) : IOleInPlaceObject(ptr) {
    fun OnWindowMessage(msg: UInt, wParam: ULong, lParam: Long, plResult: CPointer<*>?): Int = checkHresult(abiIOleInPlaceObjectWindowless_9(ptr, msg, wParam, lParam, plResult))
    fun OnWindowMessage(msg: UInt, wParam: ULong, lParam: Long, plResult: CValuesRef<*>?): Int = memScoped { OnWindowMessage(msg, wParam, lParam, plResult?.getPointer(this)) }
    fun GetDropTarget(ppDropTarget: CPointer<*>?): Int = checkHresult(abiIOleInPlaceObjectWindowless_10(ptr, ppDropTarget))
    fun GetDropTarget(ppDropTarget: CValuesRef<*>?): Int = memScoped { GetDropTarget(ppDropTarget?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c2056ccu, 0x5ef4u, 0x101bu, 0x8bc800aa003e3b29uL)
    }
}

interface IOleInPlaceObjectWindowlessImpl : IOleInPlaceObjectImpl {
    fun OnWindowMessage(msg: UInt, wParam: ULong, lParam: Long, plResult: COpaquePointer?): Int
    fun GetDropTarget(ppDropTarget: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c2056ccu, 0x5ef4u, 0x101bu, 0x8bc800aa003e3b29uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1c2056ccu, 0x5ef4u, 0x101bu, 0x8bc800aa003e3b29uL), guidOf(0x113u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x114u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceObjectWindowlessImpl).GetWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceObjectWindowlessImpl).ContextSensitiveHelp(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceObjectWindowlessImpl).InPlaceDeactivate() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceObjectWindowlessImpl).UIDeactivate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOleInPlaceObjectWindowlessImpl).SetObjectRects(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceObjectWindowlessImpl).ReactivateAndUndo() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: Long, a3: COpaquePointer? -> implemented(self) { (it as IOleInPlaceObjectWindowlessImpl).OnWindowMessage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceObjectWindowlessImpl).GetDropTarget(a0) } },
            ))
        }
    }
}

private fun abiIOleInPlaceSite_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleInPlaceSite_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleInPlaceSite_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleInPlaceSite_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIOleInPlaceSite_9(self: COpaquePointer?, a0: CValue<platform.windows.SIZE>): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.SIZE>())) }

private fun abiIOleInPlaceSite_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIOleInPlaceSite_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleInPlaceSite_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleInPlaceSite_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleInPlaceSite_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOleInPlaceSite(ptr: COpaquePointer) : IOleWindow(ptr) {
    fun CanInPlaceActivate(): Int = checkHresult(abiIOleInPlaceSite_5(ptr))
    fun OnInPlaceActivate(): Int = checkHresult(abiIOleInPlaceSite_6(ptr))
    fun OnUIActivate(): Int = checkHresult(abiIOleInPlaceSite_7(ptr))
    fun GetWindowContext(ppFrame: CPointer<*>?, ppDoc: CPointer<*>?, lprcPosRect: CPointer<*>?, lprcClipRect: CPointer<*>?, lpFrameInfo: CPointer<*>?): Int = checkHresult(abiIOleInPlaceSite_8(ptr, ppFrame, ppDoc, lprcPosRect, lprcClipRect, lpFrameInfo))
    fun GetWindowContext(ppFrame: CValuesRef<*>?, ppDoc: CValuesRef<*>?, lprcPosRect: CValuesRef<*>?, lprcClipRect: CValuesRef<*>?, lpFrameInfo: CValuesRef<*>?): Int = memScoped { GetWindowContext(ppFrame?.getPointer(this), ppDoc?.getPointer(this), lprcPosRect?.getPointer(this), lprcClipRect?.getPointer(this), lpFrameInfo?.getPointer(this)) }
    fun Scroll(scrollExtant: CValue<platform.windows.SIZE>): Int = checkHresult(abiIOleInPlaceSite_9(ptr, scrollExtant))
    fun OnUIDeactivate(fUndoable: Int): Int = checkHresult(abiIOleInPlaceSite_10(ptr, fUndoable))
    fun OnInPlaceDeactivate(): Int = checkHresult(abiIOleInPlaceSite_11(ptr))
    fun DiscardUndoState(): Int = checkHresult(abiIOleInPlaceSite_12(ptr))
    fun DeactivateAndUndo(): Int = checkHresult(abiIOleInPlaceSite_13(ptr))
    fun OnPosRectChange(lprcPosRect: CPointer<*>?): Int = checkHresult(abiIOleInPlaceSite_14(ptr, lprcPosRect))
    fun OnPosRectChange(lprcPosRect: CValuesRef<*>?): Int = memScoped { OnPosRectChange(lprcPosRect?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x119u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IOleInPlaceSiteImpl : IOleWindowImpl {
    fun CanInPlaceActivate(): Int
    fun OnInPlaceActivate(): Int
    fun OnUIActivate(): Int
    fun GetWindowContext(ppFrame: COpaquePointer?, ppDoc: COpaquePointer?, lprcPosRect: COpaquePointer?, lprcClipRect: COpaquePointer?, lpFrameInfo: COpaquePointer?): Int
    fun OnUIDeactivate(fUndoable: Int): Int
    fun OnInPlaceDeactivate(): Int
    fun DiscardUndoState(): Int
    fun DeactivateAndUndo(): Int
    fun OnPosRectChange(lprcPosRect: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x119u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x119u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x114u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteImpl).GetWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceSiteImpl).ContextSensitiveHelp(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteImpl).CanInPlaceActivate() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteImpl).OnInPlaceActivate() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteImpl).OnUIActivate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteImpl).GetWindowContext(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceSiteImpl).OnUIDeactivate(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteImpl).OnInPlaceDeactivate() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteImpl).DiscardUndoState() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteImpl).DeactivateAndUndo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteImpl).OnPosRectChange(a0) } },
            ))
        }
    }
}

private fun abiIOleInPlaceSiteEx_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIOleInPlaceSiteEx_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIOleInPlaceSiteEx_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IOleInPlaceSiteEx(ptr: COpaquePointer) : IOleInPlaceSite(ptr) {
    fun OnInPlaceActivateEx(pfNoRedraw: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIOleInPlaceSiteEx_15(ptr, pfNoRedraw, dwFlags))
    fun OnInPlaceActivateEx(pfNoRedraw: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { OnInPlaceActivateEx(pfNoRedraw?.getPointer(this), dwFlags) }
    fun OnInPlaceDeactivateEx(fNoRedraw: Int): Int = checkHresult(abiIOleInPlaceSiteEx_16(ptr, fNoRedraw))
    fun RequestUIActivate(): Int = checkHresult(abiIOleInPlaceSiteEx_17(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c2cad80u, 0x3424u, 0x11cfu, 0xb67000aa004cd6d8uL)
    }
}

interface IOleInPlaceSiteExImpl : IOleInPlaceSiteImpl {
    fun OnInPlaceActivateEx(pfNoRedraw: COpaquePointer?, dwFlags: UInt): Int
    fun OnInPlaceDeactivateEx(fNoRedraw: Int): Int
    fun RequestUIActivate(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c2cad80u, 0x3424u, 0x11cfu, 0xb67000aa004cd6d8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9c2cad80u, 0x3424u, 0x11cfu, 0xb67000aa004cd6d8uL), guidOf(0x119u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x114u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteExImpl).GetWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceSiteExImpl).ContextSensitiveHelp(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteExImpl).CanInPlaceActivate() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteExImpl).OnInPlaceActivate() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteExImpl).OnUIActivate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteExImpl).GetWindowContext(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceSiteExImpl).OnUIDeactivate(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteExImpl).OnInPlaceDeactivate() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteExImpl).DiscardUndoState() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteExImpl).DeactivateAndUndo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteExImpl).OnPosRectChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IOleInPlaceSiteExImpl).OnInPlaceActivateEx(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceSiteExImpl).OnInPlaceDeactivateEx(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteExImpl).RequestUIActivate() } },
            ))
        }
    }
}

private fun abiIOleInPlaceSiteWindowless_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleInPlaceSiteWindowless_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleInPlaceSiteWindowless_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIOleInPlaceSiteWindowless_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleInPlaceSiteWindowless_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIOleInPlaceSiteWindowless_23(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIOleInPlaceSiteWindowless_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleInPlaceSiteWindowless_25(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIOleInPlaceSiteWindowless_26(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIOleInPlaceSiteWindowless_27(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIOleInPlaceSiteWindowless_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleInPlaceSiteWindowless_29(self: COpaquePointer?, a0: UInt, a1: ULong, a2: Long, a3: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toLong(), a2, address(a3))

open class IOleInPlaceSiteWindowless(ptr: COpaquePointer) : IOleInPlaceSiteEx(ptr) {
    fun CanWindowlessActivate(): Int = checkHresult(abiIOleInPlaceSiteWindowless_18(ptr))
    fun GetCapture(): Int = checkHresult(abiIOleInPlaceSiteWindowless_19(ptr))
    fun SetCapture(fCapture: Int): Int = checkHresult(abiIOleInPlaceSiteWindowless_20(ptr, fCapture))
    fun GetFocus(): Int = checkHresult(abiIOleInPlaceSiteWindowless_21(ptr))
    fun SetFocus(fFocus: Int): Int = checkHresult(abiIOleInPlaceSiteWindowless_22(ptr, fFocus))
    fun GetDC(pRect: CPointer<*>?, grfFlags: UInt, phDC: CPointer<*>?): Int = checkHresult(abiIOleInPlaceSiteWindowless_23(ptr, pRect, grfFlags, phDC))
    fun GetDC(pRect: CValuesRef<*>?, grfFlags: UInt, phDC: CValuesRef<*>?): Int = memScoped { GetDC(pRect?.getPointer(this), grfFlags, phDC?.getPointer(this)) }
    fun ReleaseDC(hDC: CPointer<*>?): Int = checkHresult(abiIOleInPlaceSiteWindowless_24(ptr, hDC))
    fun ReleaseDC(hDC: CValuesRef<*>?): Int = memScoped { ReleaseDC(hDC?.getPointer(this)) }
    fun InvalidateRect(pRect: CPointer<*>?, fErase: Int): Int = checkHresult(abiIOleInPlaceSiteWindowless_25(ptr, pRect, fErase))
    fun InvalidateRect(pRect: CValuesRef<*>?, fErase: Int): Int = memScoped { InvalidateRect(pRect?.getPointer(this), fErase) }
    fun InvalidateRgn(hRGN: CPointer<*>?, fErase: Int): Int = checkHresult(abiIOleInPlaceSiteWindowless_26(ptr, hRGN, fErase))
    fun InvalidateRgn(hRGN: CValuesRef<*>?, fErase: Int): Int = memScoped { InvalidateRgn(hRGN?.getPointer(this), fErase) }
    fun ScrollRect(dx: Int, dy: Int, pRectScroll: CPointer<*>?, pRectClip: CPointer<*>?): Int = checkHresult(abiIOleInPlaceSiteWindowless_27(ptr, dx, dy, pRectScroll, pRectClip))
    fun ScrollRect(dx: Int, dy: Int, pRectScroll: CValuesRef<*>?, pRectClip: CValuesRef<*>?): Int = memScoped { ScrollRect(dx, dy, pRectScroll?.getPointer(this), pRectClip?.getPointer(this)) }
    fun AdjustRect(prc: CPointer<*>?): Int = checkHresult(abiIOleInPlaceSiteWindowless_28(ptr, prc))
    fun AdjustRect(prc: CValuesRef<*>?): Int = memScoped { AdjustRect(prc?.getPointer(this)) }
    fun OnDefWindowMessage(msg: UInt, wParam: ULong, lParam: Long, plResult: CPointer<*>?): Int = checkHresult(abiIOleInPlaceSiteWindowless_29(ptr, msg, wParam, lParam, plResult))
    fun OnDefWindowMessage(msg: UInt, wParam: ULong, lParam: Long, plResult: CValuesRef<*>?): Int = memScoped { OnDefWindowMessage(msg, wParam, lParam, plResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x922eada0u, 0x3424u, 0x11cfu, 0xb67000aa004cd6d8uL)
    }
}

interface IOleInPlaceSiteWindowlessImpl : IOleInPlaceSiteExImpl {
    fun CanWindowlessActivate(): Int
    fun GetCapture(): Int
    fun SetCapture(fCapture: Int): Int
    fun GetFocus(): Int
    fun SetFocus(fFocus: Int): Int
    fun GetDC(pRect: COpaquePointer?, grfFlags: UInt, phDC: COpaquePointer?): Int
    fun ReleaseDC(hDC: COpaquePointer?): Int
    fun InvalidateRect(pRect: COpaquePointer?, fErase: Int): Int
    fun InvalidateRgn(hRGN: COpaquePointer?, fErase: Int): Int
    fun ScrollRect(dx: Int, dy: Int, pRectScroll: COpaquePointer?, pRectClip: COpaquePointer?): Int
    fun AdjustRect(prc: COpaquePointer?): Int
    fun OnDefWindowMessage(msg: UInt, wParam: ULong, lParam: Long, plResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x922eada0u, 0x3424u, 0x11cfu, 0xb67000aa004cd6d8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x922eada0u, 0x3424u, 0x11cfu, 0xb67000aa004cd6d8uL), guidOf(0x9c2cad80u, 0x3424u, 0x11cfu, 0xb67000aa004cd6d8uL), guidOf(0x119u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x114u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).GetWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).ContextSensitiveHelp(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).CanInPlaceActivate() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).OnInPlaceActivate() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).OnUIActivate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).GetWindowContext(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).OnUIDeactivate(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).OnInPlaceDeactivate() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).DiscardUndoState() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).DeactivateAndUndo() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).OnPosRectChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).OnInPlaceActivateEx(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).OnInPlaceDeactivateEx(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).RequestUIActivate() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).CanWindowlessActivate() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).GetCapture() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).SetCapture(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).GetFocus() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).SetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).GetDC(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).ReleaseDC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).InvalidateRect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).InvalidateRgn(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).ScrollRect(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).AdjustRect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: ULong, a2: Long, a3: COpaquePointer? -> implemented(self) { (it as IOleInPlaceSiteWindowlessImpl).OnDefWindowMessage(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIOleInPlaceUIWindow_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleInPlaceUIWindow_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleInPlaceUIWindow_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleInPlaceUIWindow_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IOleInPlaceUIWindow(ptr: COpaquePointer) : IOleWindow(ptr) {
    fun GetBorder(lprectBorder: CPointer<*>?): Int = checkHresult(abiIOleInPlaceUIWindow_5(ptr, lprectBorder))
    fun GetBorder(lprectBorder: CValuesRef<*>?): Int = memScoped { GetBorder(lprectBorder?.getPointer(this)) }
    fun RequestBorderSpace(pborderwidths: CPointer<*>?): Int = checkHresult(abiIOleInPlaceUIWindow_6(ptr, pborderwidths))
    fun RequestBorderSpace(pborderwidths: CValuesRef<*>?): Int = memScoped { RequestBorderSpace(pborderwidths?.getPointer(this)) }
    fun SetBorderSpace(pborderwidths: CPointer<*>?): Int = checkHresult(abiIOleInPlaceUIWindow_7(ptr, pborderwidths))
    fun SetBorderSpace(pborderwidths: CValuesRef<*>?): Int = memScoped { SetBorderSpace(pborderwidths?.getPointer(this)) }
    fun SetActiveObject(pActiveObject: CPointer<*>?, pszObjName: CPointer<*>?): Int = checkHresult(abiIOleInPlaceUIWindow_8(ptr, pActiveObject, pszObjName))
    fun SetActiveObject(pActiveObject: CValuesRef<*>?, pszObjName: CValuesRef<*>?): Int = memScoped { SetActiveObject(pActiveObject?.getPointer(this), pszObjName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x115u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IOleInPlaceUIWindowImpl : IOleWindowImpl {
    fun GetBorder(lprectBorder: COpaquePointer?): Int
    fun RequestBorderSpace(pborderwidths: COpaquePointer?): Int
    fun SetBorderSpace(pborderwidths: COpaquePointer?): Int
    fun SetActiveObject(pActiveObject: COpaquePointer?, pszObjName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x115u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x115u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x114u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceUIWindowImpl).GetWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleInPlaceUIWindowImpl).ContextSensitiveHelp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceUIWindowImpl).GetBorder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceUIWindowImpl).RequestBorderSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleInPlaceUIWindowImpl).SetBorderSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOleInPlaceUIWindowImpl).SetActiveObject(a0, a1) } },
            ))
        }
    }
}

private fun abiIOleItemContainer_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIOleItemContainer_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIOleItemContainer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOleItemContainer(ptr: COpaquePointer) : IOleContainer(ptr) {
    fun GetObject(pszItem: CPointer<*>?, dwSpeedNeeded: UInt, pbc: CPointer<*>?, riid: CPointer<*>?, ppvObject: CPointer<*>?): Int = checkHresult(abiIOleItemContainer_6(ptr, pszItem, dwSpeedNeeded, pbc, riid, ppvObject))
    fun GetObject(pszItem: CValuesRef<*>?, dwSpeedNeeded: UInt, pbc: CValuesRef<*>?, riid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { GetObject(pszItem?.getPointer(this), dwSpeedNeeded, pbc?.getPointer(this), riid?.getPointer(this), ppvObject?.getPointer(this)) }
    fun GetObjectStorage(pszItem: CPointer<*>?, pbc: CPointer<*>?, riid: CPointer<*>?, ppvStorage: CPointer<*>?): Int = checkHresult(abiIOleItemContainer_7(ptr, pszItem, pbc, riid, ppvStorage))
    fun GetObjectStorage(pszItem: CValuesRef<*>?, pbc: CValuesRef<*>?, riid: CValuesRef<*>?, ppvStorage: CValuesRef<*>?): Int = memScoped { GetObjectStorage(pszItem?.getPointer(this), pbc?.getPointer(this), riid?.getPointer(this), ppvStorage?.getPointer(this)) }
    fun IsRunning(pszItem: CPointer<*>?): Int = checkHresult(abiIOleItemContainer_8(ptr, pszItem))
    fun IsRunning(pszItem: CValuesRef<*>?): Int = memScoped { IsRunning(pszItem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11cu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IOleItemContainerImpl : IOleContainerImpl {
    fun GetObject(pszItem: COpaquePointer?, dwSpeedNeeded: UInt, pbc: COpaquePointer?, riid: COpaquePointer?, ppvObject: COpaquePointer?): Int
    fun GetObjectStorage(pszItem: COpaquePointer?, pbc: COpaquePointer?, riid: COpaquePointer?, ppvStorage: COpaquePointer?): Int
    fun IsRunning(pszItem: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11cu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11cu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x11bu, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x11au, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IOleItemContainerImpl).ParseDisplayName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IOleItemContainerImpl).EnumObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleItemContainerImpl).LockContainer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IOleItemContainerImpl).GetObject(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IOleItemContainerImpl).GetObjectStorage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleItemContainerImpl).IsRunning(a0) } },
            ))
        }
    }
}

private fun abiIOleLink_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIOleLink_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleLink_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOleLink_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleLink_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleLink_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleLink_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIOleLink_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleLink_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleLink_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleLink_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOleLink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetUpdateOptions(dwUpdateOpt: UInt): Int = checkHresult(abiIOleLink_3(ptr, dwUpdateOpt))
    fun GetUpdateOptions(pdwUpdateOpt: CPointer<*>?): Int = checkHresult(abiIOleLink_4(ptr, pdwUpdateOpt))
    fun GetUpdateOptions(pdwUpdateOpt: CValuesRef<*>?): Int = memScoped { GetUpdateOptions(pdwUpdateOpt?.getPointer(this)) }
    fun SetSourceMoniker(pmk: CPointer<*>?, rclsid: CPointer<*>?): Int = checkHresult(abiIOleLink_5(ptr, pmk, rclsid))
    fun SetSourceMoniker(pmk: CValuesRef<*>?, rclsid: CValuesRef<*>?): Int = memScoped { SetSourceMoniker(pmk?.getPointer(this), rclsid?.getPointer(this)) }
    fun GetSourceMoniker(ppmk: CPointer<*>?): Int = checkHresult(abiIOleLink_6(ptr, ppmk))
    fun GetSourceMoniker(ppmk: CValuesRef<*>?): Int = memScoped { GetSourceMoniker(ppmk?.getPointer(this)) }
    fun SetSourceDisplayName(pszStatusText: CPointer<*>?): Int = checkHresult(abiIOleLink_7(ptr, pszStatusText))
    fun SetSourceDisplayName(pszStatusText: CValuesRef<*>?): Int = memScoped { SetSourceDisplayName(pszStatusText?.getPointer(this)) }
    fun GetSourceDisplayName(ppszDisplayName: CPointer<*>?): Int = checkHresult(abiIOleLink_8(ptr, ppszDisplayName))
    fun GetSourceDisplayName(ppszDisplayName: CValuesRef<*>?): Int = memScoped { GetSourceDisplayName(ppszDisplayName?.getPointer(this)) }
    fun BindToSource(bindflags: UInt, pbc: CPointer<*>?): Int = checkHresult(abiIOleLink_9(ptr, bindflags, pbc))
    fun BindToSource(bindflags: UInt, pbc: CValuesRef<*>?): Int = memScoped { BindToSource(bindflags, pbc?.getPointer(this)) }
    fun BindIfRunning(): Int = checkHresult(abiIOleLink_10(ptr))
    fun GetBoundSource(ppunk: CPointer<*>?): Int = checkHresult(abiIOleLink_11(ptr, ppunk))
    fun GetBoundSource(ppunk: CValuesRef<*>?): Int = memScoped { GetBoundSource(ppunk?.getPointer(this)) }
    fun UnbindSource(): Int = checkHresult(abiIOleLink_12(ptr))
    fun Update(pbc: CPointer<*>?): Int = checkHresult(abiIOleLink_13(ptr, pbc))
    fun Update(pbc: CValuesRef<*>?): Int = memScoped { Update(pbc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11du, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IOleLinkImpl {
    fun SetUpdateOptions(dwUpdateOpt: UInt): Int
    fun GetUpdateOptions(pdwUpdateOpt: COpaquePointer?): Int
    fun SetSourceMoniker(pmk: COpaquePointer?, rclsid: COpaquePointer?): Int
    fun GetSourceMoniker(ppmk: COpaquePointer?): Int
    fun SetSourceDisplayName(pszStatusText: COpaquePointer?): Int
    fun GetSourceDisplayName(ppszDisplayName: COpaquePointer?): Int
    fun BindToSource(bindflags: UInt, pbc: COpaquePointer?): Int
    fun BindIfRunning(): Int
    fun GetBoundSource(ppunk: COpaquePointer?): Int
    fun UnbindSource(): Int
    fun Update(pbc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11du, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11du, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOleLinkImpl).SetUpdateOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleLinkImpl).GetUpdateOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOleLinkImpl).SetSourceMoniker(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleLinkImpl).GetSourceMoniker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleLinkImpl).SetSourceDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleLinkImpl).GetSourceDisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IOleLinkImpl).BindToSource(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleLinkImpl).BindIfRunning() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleLinkImpl).GetBoundSource(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleLinkImpl).UnbindSource() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleLinkImpl).Update(a0) } },
            ))
        }
    }
}

private fun abiIOleObject_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleObject_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleObject_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOleObject_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIOleObject_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIOleObject_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIOleObject_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt())

private fun abiIOleObject_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIOleObject_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3, address(a4), address(a5))

private fun abiIOleObject_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleObject_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleObject_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOleObject_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleObject_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIOleObject_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIOleObject_18(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIOleObject_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOleObject_20(self: COpaquePointer?, a0: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIOleObject_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleObject_22(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIOleObject_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOleObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetClientSite(pClientSite: CPointer<*>?): Int = checkHresult(abiIOleObject_3(ptr, pClientSite))
    fun SetClientSite(pClientSite: CValuesRef<*>?): Int = memScoped { SetClientSite(pClientSite?.getPointer(this)) }
    fun GetClientSite(ppClientSite: CPointer<*>?): Int = checkHresult(abiIOleObject_4(ptr, ppClientSite))
    fun GetClientSite(ppClientSite: CValuesRef<*>?): Int = memScoped { GetClientSite(ppClientSite?.getPointer(this)) }
    fun SetHostNames(szContainerApp: CPointer<*>?, szContainerObj: CPointer<*>?): Int = checkHresult(abiIOleObject_5(ptr, szContainerApp, szContainerObj))
    fun SetHostNames(szContainerApp: CValuesRef<*>?, szContainerObj: CValuesRef<*>?): Int = memScoped { SetHostNames(szContainerApp?.getPointer(this), szContainerObj?.getPointer(this)) }
    fun Close(dwSaveOption: UInt): Int = checkHresult(abiIOleObject_6(ptr, dwSaveOption))
    fun SetMoniker(dwWhichMoniker: UInt, pmk: CPointer<*>?): Int = checkHresult(abiIOleObject_7(ptr, dwWhichMoniker, pmk))
    fun SetMoniker(dwWhichMoniker: UInt, pmk: CValuesRef<*>?): Int = memScoped { SetMoniker(dwWhichMoniker, pmk?.getPointer(this)) }
    fun GetMoniker(dwAssign: UInt, dwWhichMoniker: UInt, ppmk: CPointer<*>?): Int = checkHresult(abiIOleObject_8(ptr, dwAssign, dwWhichMoniker, ppmk))
    fun GetMoniker(dwAssign: UInt, dwWhichMoniker: UInt, ppmk: CValuesRef<*>?): Int = memScoped { GetMoniker(dwAssign, dwWhichMoniker, ppmk?.getPointer(this)) }
    fun InitFromData(pDataObject: CPointer<*>?, fCreation: Int, dwReserved: UInt): Int = checkHresult(abiIOleObject_9(ptr, pDataObject, fCreation, dwReserved))
    fun InitFromData(pDataObject: CValuesRef<*>?, fCreation: Int, dwReserved: UInt): Int = memScoped { InitFromData(pDataObject?.getPointer(this), fCreation, dwReserved) }
    fun GetClipboardData(dwReserved: UInt, ppDataObject: CPointer<*>?): Int = checkHresult(abiIOleObject_10(ptr, dwReserved, ppDataObject))
    fun GetClipboardData(dwReserved: UInt, ppDataObject: CValuesRef<*>?): Int = memScoped { GetClipboardData(dwReserved, ppDataObject?.getPointer(this)) }
    fun DoVerb(iVerb: Int, lpmsg: CPointer<*>?, pActiveSite: CPointer<*>?, lindex: Int, hwndParent: CPointer<*>?, lprcPosRect: CPointer<*>?): Int = checkHresult(abiIOleObject_11(ptr, iVerb, lpmsg, pActiveSite, lindex, hwndParent, lprcPosRect))
    fun DoVerb(iVerb: Int, lpmsg: CValuesRef<*>?, pActiveSite: CValuesRef<*>?, lindex: Int, hwndParent: CValuesRef<*>?, lprcPosRect: CValuesRef<*>?): Int = memScoped { DoVerb(iVerb, lpmsg?.getPointer(this), pActiveSite?.getPointer(this), lindex, hwndParent?.getPointer(this), lprcPosRect?.getPointer(this)) }
    fun EnumVerbs(ppEnumOleVerb: CPointer<*>?): Int = checkHresult(abiIOleObject_12(ptr, ppEnumOleVerb))
    fun EnumVerbs(ppEnumOleVerb: CValuesRef<*>?): Int = memScoped { EnumVerbs(ppEnumOleVerb?.getPointer(this)) }
    fun Update(): Int = checkHresult(abiIOleObject_13(ptr))
    fun IsUpToDate(): Int = checkHresult(abiIOleObject_14(ptr))
    fun GetUserClassID(pClsid: CPointer<*>?): Int = checkHresult(abiIOleObject_15(ptr, pClsid))
    fun GetUserClassID(pClsid: CValuesRef<*>?): Int = memScoped { GetUserClassID(pClsid?.getPointer(this)) }
    fun GetUserType(dwFormOfType: UInt, pszUserType: CPointer<*>?): Int = checkHresult(abiIOleObject_16(ptr, dwFormOfType, pszUserType))
    fun GetUserType(dwFormOfType: UInt, pszUserType: CValuesRef<*>?): Int = memScoped { GetUserType(dwFormOfType, pszUserType?.getPointer(this)) }
    fun SetExtent(dwDrawAspect: UInt, psizel: CPointer<*>?): Int = checkHresult(abiIOleObject_17(ptr, dwDrawAspect, psizel))
    fun SetExtent(dwDrawAspect: UInt, psizel: CValuesRef<*>?): Int = memScoped { SetExtent(dwDrawAspect, psizel?.getPointer(this)) }
    fun GetExtent(dwDrawAspect: UInt, psizel: CPointer<*>?): Int = checkHresult(abiIOleObject_18(ptr, dwDrawAspect, psizel))
    fun GetExtent(dwDrawAspect: UInt, psizel: CValuesRef<*>?): Int = memScoped { GetExtent(dwDrawAspect, psizel?.getPointer(this)) }
    fun Advise(pAdvSink: CPointer<*>?, pdwConnection: CPointer<*>?): Int = checkHresult(abiIOleObject_19(ptr, pAdvSink, pdwConnection))
    fun Advise(pAdvSink: CValuesRef<*>?, pdwConnection: CValuesRef<*>?): Int = memScoped { Advise(pAdvSink?.getPointer(this), pdwConnection?.getPointer(this)) }
    fun Unadvise(dwConnection: UInt): Int = checkHresult(abiIOleObject_20(ptr, dwConnection))
    fun EnumAdvise(ppenumAdvise: CPointer<*>?): Int = checkHresult(abiIOleObject_21(ptr, ppenumAdvise))
    fun EnumAdvise(ppenumAdvise: CValuesRef<*>?): Int = memScoped { EnumAdvise(ppenumAdvise?.getPointer(this)) }
    fun GetMiscStatus(dwAspect: UInt, pdwStatus: CPointer<*>?): Int = checkHresult(abiIOleObject_22(ptr, dwAspect, pdwStatus))
    fun GetMiscStatus(dwAspect: UInt, pdwStatus: CValuesRef<*>?): Int = memScoped { GetMiscStatus(dwAspect, pdwStatus?.getPointer(this)) }
    fun SetColorScheme(pLogpal: CPointer<*>?): Int = checkHresult(abiIOleObject_23(ptr, pLogpal))
    fun SetColorScheme(pLogpal: CValuesRef<*>?): Int = memScoped { SetColorScheme(pLogpal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x112u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IOleObjectImpl {
    fun SetClientSite(pClientSite: COpaquePointer?): Int
    fun GetClientSite(ppClientSite: COpaquePointer?): Int
    fun SetHostNames(szContainerApp: COpaquePointer?, szContainerObj: COpaquePointer?): Int
    fun Close(dwSaveOption: UInt): Int
    fun SetMoniker(dwWhichMoniker: UInt, pmk: COpaquePointer?): Int
    fun GetMoniker(dwAssign: UInt, dwWhichMoniker: UInt, ppmk: COpaquePointer?): Int
    fun InitFromData(pDataObject: COpaquePointer?, fCreation: Int, dwReserved: UInt): Int
    fun GetClipboardData(dwReserved: UInt, ppDataObject: COpaquePointer?): Int
    fun DoVerb(iVerb: Int, lpmsg: COpaquePointer?, pActiveSite: COpaquePointer?, lindex: Int, hwndParent: COpaquePointer?, lprcPosRect: COpaquePointer?): Int
    fun EnumVerbs(ppEnumOleVerb: COpaquePointer?): Int
    fun Update(): Int
    fun IsUpToDate(): Int
    fun GetUserClassID(pClsid: COpaquePointer?): Int
    fun GetUserType(dwFormOfType: UInt, pszUserType: COpaquePointer?): Int
    fun SetExtent(dwDrawAspect: UInt, psizel: COpaquePointer?): Int
    fun GetExtent(dwDrawAspect: UInt, psizel: COpaquePointer?): Int
    fun Advise(pAdvSink: COpaquePointer?, pdwConnection: COpaquePointer?): Int
    fun Unadvise(dwConnection: UInt): Int
    fun EnumAdvise(ppenumAdvise: COpaquePointer?): Int
    fun GetMiscStatus(dwAspect: UInt, pdwStatus: COpaquePointer?): Int
    fun SetColorScheme(pLogpal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x112u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x112u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleObjectImpl).SetClientSite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleObjectImpl).GetClientSite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOleObjectImpl).SetHostNames(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOleObjectImpl).Close(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IOleObjectImpl).SetMoniker(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IOleObjectImpl).GetMoniker(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt -> implemented(self) { (it as IOleObjectImpl).InitFromData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IOleObjectImpl).GetClipboardData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IOleObjectImpl).DoVerb(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleObjectImpl).EnumVerbs(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleObjectImpl).Update() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleObjectImpl).IsUpToDate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleObjectImpl).GetUserClassID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IOleObjectImpl).GetUserType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IOleObjectImpl).SetExtent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IOleObjectImpl).GetExtent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOleObjectImpl).Advise(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOleObjectImpl).Unadvise(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleObjectImpl).EnumAdvise(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IOleObjectImpl).GetMiscStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleObjectImpl).SetColorScheme(a0) } },
            ))
        }
    }
}

private fun abiIOleParentUndoUnit_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleParentUndoUnit_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIOleParentUndoUnit_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleParentUndoUnit_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleParentUndoUnit_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOleParentUndoUnit(ptr: COpaquePointer) : IOleUndoUnit(ptr) {
    fun Open(pPUU: CPointer<*>?): Int = checkHresult(abiIOleParentUndoUnit_7(ptr, pPUU))
    fun Open(pPUU: CValuesRef<*>?): Int = memScoped { Open(pPUU?.getPointer(this)) }
    fun Close(pPUU: CPointer<*>?, fCommit: Int): Int = checkHresult(abiIOleParentUndoUnit_8(ptr, pPUU, fCommit))
    fun Close(pPUU: CValuesRef<*>?, fCommit: Int): Int = memScoped { Close(pPUU?.getPointer(this), fCommit) }
    fun Add(pUU: CPointer<*>?): Int = checkHresult(abiIOleParentUndoUnit_9(ptr, pUU))
    fun Add(pUU: CValuesRef<*>?): Int = memScoped { Add(pUU?.getPointer(this)) }
    fun FindUnit(pUU: CPointer<*>?): Int = checkHresult(abiIOleParentUndoUnit_10(ptr, pUU))
    fun FindUnit(pUU: CValuesRef<*>?): Int = memScoped { FindUnit(pUU?.getPointer(this)) }
    fun GetParentState(pdwState: CPointer<*>?): Int = checkHresult(abiIOleParentUndoUnit_11(ptr, pdwState))
    fun GetParentState(pdwState: CValuesRef<*>?): Int = memScoped { GetParentState(pdwState?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1faf330u, 0xef97u, 0x11ceu, 0x9bc900aa00608e01uL)
    }
}

interface IOleParentUndoUnitImpl : IOleUndoUnitImpl {
    fun Open(pPUU: COpaquePointer?): Int
    fun Close(pPUU: COpaquePointer?, fCommit: Int): Int
    fun Add(pUU: COpaquePointer?): Int
    fun FindUnit(pUU: COpaquePointer?): Int
    fun GetParentState(pdwState: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1faf330u, 0xef97u, 0x11ceu, 0x9bc900aa00608e01uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa1faf330u, 0xef97u, 0x11ceu, 0x9bc900aa00608e01uL), guidOf(0x894ad3b0u, 0xef97u, 0x11ceu, 0x9bc900aa00608e01uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleParentUndoUnitImpl).Do(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleParentUndoUnitImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOleParentUndoUnitImpl).GetUnitType(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleParentUndoUnitImpl).OnNextAdd() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleParentUndoUnitImpl).Open(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOleParentUndoUnitImpl).Close(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleParentUndoUnitImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleParentUndoUnitImpl).FindUnit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleParentUndoUnitImpl).GetParentState(a0) } },
            ))
        }
    }
}

private fun abiIOleUILinkContainerA_3(self: COpaquePointer?, a0: UInt): UInt = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUInt()

private fun abiIOleUILinkContainerA_4(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIOleUILinkContainerA_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIOleUILinkContainerA_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4)

private fun abiIOleUILinkContainerA_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIOleUILinkContainerA_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIOleUILinkContainerA_9(self: COpaquePointer?, a0: UInt, a1: Int, a2: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1, a2)

private fun abiIOleUILinkContainerA_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IOleUILinkContainerA(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNextLink(dwLink: UInt): UInt = abiIOleUILinkContainerA_3(ptr, dwLink)
    fun SetLinkUpdateOptions(dwLink: UInt, dwUpdateOpt: UInt): Int = checkHresult(abiIOleUILinkContainerA_4(ptr, dwLink, dwUpdateOpt))
    fun GetLinkUpdateOptions(dwLink: UInt, lpdwUpdateOpt: CPointer<*>?): Int = checkHresult(abiIOleUILinkContainerA_5(ptr, dwLink, lpdwUpdateOpt))
    fun GetLinkUpdateOptions(dwLink: UInt, lpdwUpdateOpt: CValuesRef<*>?): Int = memScoped { GetLinkUpdateOptions(dwLink, lpdwUpdateOpt?.getPointer(this)) }
    fun SetLinkSource(dwLink: UInt, lpszDisplayName: CPointer<*>?, lenFileName: UInt, pchEaten: CPointer<*>?, fValidateSource: Int): Int = checkHresult(abiIOleUILinkContainerA_6(ptr, dwLink, lpszDisplayName, lenFileName, pchEaten, fValidateSource))
    fun SetLinkSource(dwLink: UInt, lpszDisplayName: CValuesRef<*>?, lenFileName: UInt, pchEaten: CValuesRef<*>?, fValidateSource: Int): Int = memScoped { SetLinkSource(dwLink, lpszDisplayName?.getPointer(this), lenFileName, pchEaten?.getPointer(this), fValidateSource) }
    fun GetLinkSource(dwLink: UInt, lplpszDisplayName: CPointer<*>?, lplenFileName: CPointer<*>?, lplpszFullLinkType: CPointer<*>?, lplpszShortLinkType: CPointer<*>?, lpfSourceAvailable: CPointer<*>?, lpfIsSelected: CPointer<*>?): Int = checkHresult(abiIOleUILinkContainerA_7(ptr, dwLink, lplpszDisplayName, lplenFileName, lplpszFullLinkType, lplpszShortLinkType, lpfSourceAvailable, lpfIsSelected))
    fun GetLinkSource(dwLink: UInt, lplpszDisplayName: CValuesRef<*>?, lplenFileName: CValuesRef<*>?, lplpszFullLinkType: CValuesRef<*>?, lplpszShortLinkType: CValuesRef<*>?, lpfSourceAvailable: CValuesRef<*>?, lpfIsSelected: CValuesRef<*>?): Int = memScoped { GetLinkSource(dwLink, lplpszDisplayName?.getPointer(this), lplenFileName?.getPointer(this), lplpszFullLinkType?.getPointer(this), lplpszShortLinkType?.getPointer(this), lpfSourceAvailable?.getPointer(this), lpfIsSelected?.getPointer(this)) }
    fun OpenLinkSource(dwLink: UInt): Int = checkHresult(abiIOleUILinkContainerA_8(ptr, dwLink))
    fun UpdateLink(dwLink: UInt, fErrorMessage: Int, fReserved: Int): Int = checkHresult(abiIOleUILinkContainerA_9(ptr, dwLink, fErrorMessage, fReserved))
    fun CancelLink(dwLink: UInt): Int = checkHresult(abiIOleUILinkContainerA_10(ptr, dwLink))
}

private fun abiIOleUILinkContainerW_3(self: COpaquePointer?, a0: UInt): UInt = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt()).toUInt()

private fun abiIOleUILinkContainerW_4(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIOleUILinkContainerW_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIOleUILinkContainerW_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4)

private fun abiIOleUILinkContainerW_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIOleUILinkContainerW_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIOleUILinkContainerW_9(self: COpaquePointer?, a0: UInt, a1: Int, a2: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1, a2)

private fun abiIOleUILinkContainerW_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IOleUILinkContainerW(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNextLink(dwLink: UInt): UInt = abiIOleUILinkContainerW_3(ptr, dwLink)
    fun SetLinkUpdateOptions(dwLink: UInt, dwUpdateOpt: UInt): Int = checkHresult(abiIOleUILinkContainerW_4(ptr, dwLink, dwUpdateOpt))
    fun GetLinkUpdateOptions(dwLink: UInt, lpdwUpdateOpt: CPointer<*>?): Int = checkHresult(abiIOleUILinkContainerW_5(ptr, dwLink, lpdwUpdateOpt))
    fun GetLinkUpdateOptions(dwLink: UInt, lpdwUpdateOpt: CValuesRef<*>?): Int = memScoped { GetLinkUpdateOptions(dwLink, lpdwUpdateOpt?.getPointer(this)) }
    fun SetLinkSource(dwLink: UInt, lpszDisplayName: CPointer<*>?, lenFileName: UInt, pchEaten: CPointer<*>?, fValidateSource: Int): Int = checkHresult(abiIOleUILinkContainerW_6(ptr, dwLink, lpszDisplayName, lenFileName, pchEaten, fValidateSource))
    fun SetLinkSource(dwLink: UInt, lpszDisplayName: CValuesRef<*>?, lenFileName: UInt, pchEaten: CValuesRef<*>?, fValidateSource: Int): Int = memScoped { SetLinkSource(dwLink, lpszDisplayName?.getPointer(this), lenFileName, pchEaten?.getPointer(this), fValidateSource) }
    fun GetLinkSource(dwLink: UInt, lplpszDisplayName: CPointer<*>?, lplenFileName: CPointer<*>?, lplpszFullLinkType: CPointer<*>?, lplpszShortLinkType: CPointer<*>?, lpfSourceAvailable: CPointer<*>?, lpfIsSelected: CPointer<*>?): Int = checkHresult(abiIOleUILinkContainerW_7(ptr, dwLink, lplpszDisplayName, lplenFileName, lplpszFullLinkType, lplpszShortLinkType, lpfSourceAvailable, lpfIsSelected))
    fun GetLinkSource(dwLink: UInt, lplpszDisplayName: CValuesRef<*>?, lplenFileName: CValuesRef<*>?, lplpszFullLinkType: CValuesRef<*>?, lplpszShortLinkType: CValuesRef<*>?, lpfSourceAvailable: CValuesRef<*>?, lpfIsSelected: CValuesRef<*>?): Int = memScoped { GetLinkSource(dwLink, lplpszDisplayName?.getPointer(this), lplenFileName?.getPointer(this), lplpszFullLinkType?.getPointer(this), lplpszShortLinkType?.getPointer(this), lpfSourceAvailable?.getPointer(this), lpfIsSelected?.getPointer(this)) }
    fun OpenLinkSource(dwLink: UInt): Int = checkHresult(abiIOleUILinkContainerW_8(ptr, dwLink))
    fun UpdateLink(dwLink: UInt, fErrorMessage: Int, fReserved: Int): Int = checkHresult(abiIOleUILinkContainerW_9(ptr, dwLink, fErrorMessage, fReserved))
    fun CancelLink(dwLink: UInt): Int = checkHresult(abiIOleUILinkContainerW_10(ptr, dwLink))
}

private fun abiIOleUILinkInfoA_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IOleUILinkInfoA(ptr: COpaquePointer) : IOleUILinkContainerA(ptr) {
    fun GetLastUpdate(dwLink: UInt, lpLastUpdate: CPointer<*>?): Int = checkHresult(abiIOleUILinkInfoA_11(ptr, dwLink, lpLastUpdate))
    fun GetLastUpdate(dwLink: UInt, lpLastUpdate: CValuesRef<*>?): Int = memScoped { GetLastUpdate(dwLink, lpLastUpdate?.getPointer(this)) }
}

private fun abiIOleUILinkInfoW_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IOleUILinkInfoW(ptr: COpaquePointer) : IOleUILinkContainerW(ptr) {
    fun GetLastUpdate(dwLink: UInt, lpLastUpdate: CPointer<*>?): Int = checkHresult(abiIOleUILinkInfoW_11(ptr, dwLink, lpLastUpdate))
    fun GetLastUpdate(dwLink: UInt, lpLastUpdate: CValuesRef<*>?): Int = memScoped { GetLastUpdate(dwLink, lpLastUpdate?.getPointer(this)) }
}

private fun abiIOleUIObjInfoA_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIOleUIObjInfoA_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIOleUIObjInfoA_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIOleUIObjInfoA_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIOleUIObjInfoA_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: Int, a4: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3, a4)

open class IOleUIObjInfoA(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetObjectInfo(dwObject: UInt, lpdwObjSize: CPointer<*>?, lplpszLabel: CPointer<*>?, lplpszType: CPointer<*>?, lplpszShortType: CPointer<*>?, lplpszLocation: CPointer<*>?): Int = checkHresult(abiIOleUIObjInfoA_3(ptr, dwObject, lpdwObjSize, lplpszLabel, lplpszType, lplpszShortType, lplpszLocation))
    fun GetObjectInfo(dwObject: UInt, lpdwObjSize: CValuesRef<*>?, lplpszLabel: CValuesRef<*>?, lplpszType: CValuesRef<*>?, lplpszShortType: CValuesRef<*>?, lplpszLocation: CValuesRef<*>?): Int = memScoped { GetObjectInfo(dwObject, lpdwObjSize?.getPointer(this), lplpszLabel?.getPointer(this), lplpszType?.getPointer(this), lplpszShortType?.getPointer(this), lplpszLocation?.getPointer(this)) }
    fun GetConvertInfo(dwObject: UInt, lpClassID: CPointer<*>?, lpwFormat: CPointer<*>?, lpConvertDefaultClassID: CPointer<*>?, lplpClsidExclude: CPointer<*>?, lpcClsidExclude: CPointer<*>?): Int = checkHresult(abiIOleUIObjInfoA_4(ptr, dwObject, lpClassID, lpwFormat, lpConvertDefaultClassID, lplpClsidExclude, lpcClsidExclude))
    fun GetConvertInfo(dwObject: UInt, lpClassID: CValuesRef<*>?, lpwFormat: CValuesRef<*>?, lpConvertDefaultClassID: CValuesRef<*>?, lplpClsidExclude: CValuesRef<*>?, lpcClsidExclude: CValuesRef<*>?): Int = memScoped { GetConvertInfo(dwObject, lpClassID?.getPointer(this), lpwFormat?.getPointer(this), lpConvertDefaultClassID?.getPointer(this), lplpClsidExclude?.getPointer(this), lpcClsidExclude?.getPointer(this)) }
    fun ConvertObject(dwObject: UInt, clsidNew: CPointer<*>?): Int = checkHresult(abiIOleUIObjInfoA_5(ptr, dwObject, clsidNew))
    fun ConvertObject(dwObject: UInt, clsidNew: CValuesRef<*>?): Int = memScoped { ConvertObject(dwObject, clsidNew?.getPointer(this)) }
    fun GetViewInfo(dwObject: UInt, phMetaPict: CPointer<*>?, pdvAspect: CPointer<*>?, pnCurrentScale: CPointer<*>?): Int = checkHresult(abiIOleUIObjInfoA_6(ptr, dwObject, phMetaPict, pdvAspect, pnCurrentScale))
    fun GetViewInfo(dwObject: UInt, phMetaPict: CValuesRef<*>?, pdvAspect: CValuesRef<*>?, pnCurrentScale: CValuesRef<*>?): Int = memScoped { GetViewInfo(dwObject, phMetaPict?.getPointer(this), pdvAspect?.getPointer(this), pnCurrentScale?.getPointer(this)) }
    fun SetViewInfo(dwObject: UInt, hMetaPict: CPointer<*>?, dvAspect: UInt, nCurrentScale: Int, bRelativeToOrig: Int): Int = checkHresult(abiIOleUIObjInfoA_7(ptr, dwObject, hMetaPict, dvAspect, nCurrentScale, bRelativeToOrig))
    fun SetViewInfo(dwObject: UInt, hMetaPict: CValuesRef<*>?, dvAspect: UInt, nCurrentScale: Int, bRelativeToOrig: Int): Int = memScoped { SetViewInfo(dwObject, hMetaPict?.getPointer(this), dvAspect, nCurrentScale, bRelativeToOrig) }
}

private fun abiIOleUIObjInfoW_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIOleUIObjInfoW_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIOleUIObjInfoW_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIOleUIObjInfoW_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIOleUIObjInfoW_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: Int, a4: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3, a4)

open class IOleUIObjInfoW(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetObjectInfo(dwObject: UInt, lpdwObjSize: CPointer<*>?, lplpszLabel: CPointer<*>?, lplpszType: CPointer<*>?, lplpszShortType: CPointer<*>?, lplpszLocation: CPointer<*>?): Int = checkHresult(abiIOleUIObjInfoW_3(ptr, dwObject, lpdwObjSize, lplpszLabel, lplpszType, lplpszShortType, lplpszLocation))
    fun GetObjectInfo(dwObject: UInt, lpdwObjSize: CValuesRef<*>?, lplpszLabel: CValuesRef<*>?, lplpszType: CValuesRef<*>?, lplpszShortType: CValuesRef<*>?, lplpszLocation: CValuesRef<*>?): Int = memScoped { GetObjectInfo(dwObject, lpdwObjSize?.getPointer(this), lplpszLabel?.getPointer(this), lplpszType?.getPointer(this), lplpszShortType?.getPointer(this), lplpszLocation?.getPointer(this)) }
    fun GetConvertInfo(dwObject: UInt, lpClassID: CPointer<*>?, lpwFormat: CPointer<*>?, lpConvertDefaultClassID: CPointer<*>?, lplpClsidExclude: CPointer<*>?, lpcClsidExclude: CPointer<*>?): Int = checkHresult(abiIOleUIObjInfoW_4(ptr, dwObject, lpClassID, lpwFormat, lpConvertDefaultClassID, lplpClsidExclude, lpcClsidExclude))
    fun GetConvertInfo(dwObject: UInt, lpClassID: CValuesRef<*>?, lpwFormat: CValuesRef<*>?, lpConvertDefaultClassID: CValuesRef<*>?, lplpClsidExclude: CValuesRef<*>?, lpcClsidExclude: CValuesRef<*>?): Int = memScoped { GetConvertInfo(dwObject, lpClassID?.getPointer(this), lpwFormat?.getPointer(this), lpConvertDefaultClassID?.getPointer(this), lplpClsidExclude?.getPointer(this), lpcClsidExclude?.getPointer(this)) }
    fun ConvertObject(dwObject: UInt, clsidNew: CPointer<*>?): Int = checkHresult(abiIOleUIObjInfoW_5(ptr, dwObject, clsidNew))
    fun ConvertObject(dwObject: UInt, clsidNew: CValuesRef<*>?): Int = memScoped { ConvertObject(dwObject, clsidNew?.getPointer(this)) }
    fun GetViewInfo(dwObject: UInt, phMetaPict: CPointer<*>?, pdvAspect: CPointer<*>?, pnCurrentScale: CPointer<*>?): Int = checkHresult(abiIOleUIObjInfoW_6(ptr, dwObject, phMetaPict, pdvAspect, pnCurrentScale))
    fun GetViewInfo(dwObject: UInt, phMetaPict: CValuesRef<*>?, pdvAspect: CValuesRef<*>?, pnCurrentScale: CValuesRef<*>?): Int = memScoped { GetViewInfo(dwObject, phMetaPict?.getPointer(this), pdvAspect?.getPointer(this), pnCurrentScale?.getPointer(this)) }
    fun SetViewInfo(dwObject: UInt, hMetaPict: CPointer<*>?, dvAspect: UInt, nCurrentScale: Int, bRelativeToOrig: Int): Int = checkHresult(abiIOleUIObjInfoW_7(ptr, dwObject, hMetaPict, dvAspect, nCurrentScale, bRelativeToOrig))
    fun SetViewInfo(dwObject: UInt, hMetaPict: CValuesRef<*>?, dvAspect: UInt, nCurrentScale: Int, bRelativeToOrig: Int): Int = memScoped { SetViewInfo(dwObject, hMetaPict?.getPointer(this), dvAspect, nCurrentScale, bRelativeToOrig) }
}

private fun abiIOleUndoManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleUndoManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIOleUndoManager_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleUndoManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleUndoManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleUndoManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleUndoManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleUndoManager_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleUndoManager_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleUndoManager_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleUndoManager_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleUndoManager_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IOleUndoManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Open(pPUU: CPointer<*>?): Int = checkHresult(abiIOleUndoManager_3(ptr, pPUU))
    fun Open(pPUU: CValuesRef<*>?): Int = memScoped { Open(pPUU?.getPointer(this)) }
    fun Close(pPUU: CPointer<*>?, fCommit: Int): Int = checkHresult(abiIOleUndoManager_4(ptr, pPUU, fCommit))
    fun Close(pPUU: CValuesRef<*>?, fCommit: Int): Int = memScoped { Close(pPUU?.getPointer(this), fCommit) }
    fun Add(pUU: CPointer<*>?): Int = checkHresult(abiIOleUndoManager_5(ptr, pUU))
    fun Add(pUU: CValuesRef<*>?): Int = memScoped { Add(pUU?.getPointer(this)) }
    fun GetOpenParentState(pdwState: CPointer<*>?): Int = checkHresult(abiIOleUndoManager_6(ptr, pdwState))
    fun GetOpenParentState(pdwState: CValuesRef<*>?): Int = memScoped { GetOpenParentState(pdwState?.getPointer(this)) }
    fun DiscardFrom(pUU: CPointer<*>?): Int = checkHresult(abiIOleUndoManager_7(ptr, pUU))
    fun DiscardFrom(pUU: CValuesRef<*>?): Int = memScoped { DiscardFrom(pUU?.getPointer(this)) }
    fun UndoTo(pUU: CPointer<*>?): Int = checkHresult(abiIOleUndoManager_8(ptr, pUU))
    fun UndoTo(pUU: CValuesRef<*>?): Int = memScoped { UndoTo(pUU?.getPointer(this)) }
    fun RedoTo(pUU: CPointer<*>?): Int = checkHresult(abiIOleUndoManager_9(ptr, pUU))
    fun RedoTo(pUU: CValuesRef<*>?): Int = memScoped { RedoTo(pUU?.getPointer(this)) }
    fun EnumUndoable(ppEnum: CPointer<*>?): Int = checkHresult(abiIOleUndoManager_10(ptr, ppEnum))
    fun EnumUndoable(ppEnum: CValuesRef<*>?): Int = memScoped { EnumUndoable(ppEnum?.getPointer(this)) }
    fun EnumRedoable(ppEnum: CPointer<*>?): Int = checkHresult(abiIOleUndoManager_11(ptr, ppEnum))
    fun EnumRedoable(ppEnum: CValuesRef<*>?): Int = memScoped { EnumRedoable(ppEnum?.getPointer(this)) }
    fun GetLastUndoDescription(pBstr: CPointer<*>?): Int = checkHresult(abiIOleUndoManager_12(ptr, pBstr))
    fun GetLastUndoDescription(pBstr: CValuesRef<*>?): Int = memScoped { GetLastUndoDescription(pBstr?.getPointer(this)) }
    fun GetLastRedoDescription(pBstr: CPointer<*>?): Int = checkHresult(abiIOleUndoManager_13(ptr, pBstr))
    fun GetLastRedoDescription(pBstr: CValuesRef<*>?): Int = memScoped { GetLastRedoDescription(pBstr?.getPointer(this)) }
    fun Enable(fEnable: Int): Int = checkHresult(abiIOleUndoManager_14(ptr, fEnable))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd001f200u, 0xef97u, 0x11ceu, 0x9bc900aa00608e01uL)
    }
}

interface IOleUndoManagerImpl {
    fun Open(pPUU: COpaquePointer?): Int
    fun Close(pPUU: COpaquePointer?, fCommit: Int): Int
    fun Add(pUU: COpaquePointer?): Int
    fun GetOpenParentState(pdwState: COpaquePointer?): Int
    fun DiscardFrom(pUU: COpaquePointer?): Int
    fun UndoTo(pUU: COpaquePointer?): Int
    fun RedoTo(pUU: COpaquePointer?): Int
    fun EnumUndoable(ppEnum: COpaquePointer?): Int
    fun EnumRedoable(ppEnum: COpaquePointer?): Int
    fun GetLastUndoDescription(pBstr: COpaquePointer?): Int
    fun GetLastRedoDescription(pBstr: COpaquePointer?): Int
    fun Enable(fEnable: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd001f200u, 0xef97u, 0x11ceu, 0x9bc900aa00608e01uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd001f200u, 0xef97u, 0x11ceu, 0x9bc900aa00608e01uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleUndoManagerImpl).Open(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOleUndoManagerImpl).Close(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleUndoManagerImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleUndoManagerImpl).GetOpenParentState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleUndoManagerImpl).DiscardFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleUndoManagerImpl).UndoTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleUndoManagerImpl).RedoTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleUndoManagerImpl).EnumUndoable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleUndoManagerImpl).EnumRedoable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleUndoManagerImpl).GetLastUndoDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleUndoManagerImpl).GetLastRedoDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleUndoManagerImpl).Enable(a0) } },
            ))
        }
    }
}

private fun abiIOleUndoUnit_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleUndoUnit_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleUndoUnit_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOleUndoUnit_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IOleUndoUnit(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Do(pUndoManager: CPointer<*>?): Int = checkHresult(abiIOleUndoUnit_3(ptr, pUndoManager))
    fun Do(pUndoManager: CValuesRef<*>?): Int = memScoped { Do(pUndoManager?.getPointer(this)) }
    fun GetDescription(pBstr: CPointer<*>?): Int = checkHresult(abiIOleUndoUnit_4(ptr, pBstr))
    fun GetDescription(pBstr: CValuesRef<*>?): Int = memScoped { GetDescription(pBstr?.getPointer(this)) }
    fun GetUnitType(pClsid: CPointer<*>?, plID: CPointer<*>?): Int = checkHresult(abiIOleUndoUnit_5(ptr, pClsid, plID))
    fun GetUnitType(pClsid: CValuesRef<*>?, plID: CValuesRef<*>?): Int = memScoped { GetUnitType(pClsid?.getPointer(this), plID?.getPointer(this)) }
    fun OnNextAdd(): Int = checkHresult(abiIOleUndoUnit_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x894ad3b0u, 0xef97u, 0x11ceu, 0x9bc900aa00608e01uL)
    }
}

interface IOleUndoUnitImpl {
    fun Do(pUndoManager: COpaquePointer?): Int
    fun GetDescription(pBstr: COpaquePointer?): Int
    fun GetUnitType(pClsid: COpaquePointer?, plID: COpaquePointer?): Int
    fun OnNextAdd(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x894ad3b0u, 0xef97u, 0x11ceu, 0x9bc900aa00608e01uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x894ad3b0u, 0xef97u, 0x11ceu, 0x9bc900aa00608e01uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleUndoUnitImpl).Do(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleUndoUnitImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOleUndoUnitImpl).GetUnitType(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOleUndoUnitImpl).OnNextAdd() } },
            ))
        }
    }
}

private fun abiIOleWindow_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOleWindow_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IOleWindow(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetWindow(phwnd: CPointer<*>?): Int = checkHresult(abiIOleWindow_3(ptr, phwnd))
    fun GetWindow(phwnd: CValuesRef<*>?): Int = memScoped { GetWindow(phwnd?.getPointer(this)) }
    fun ContextSensitiveHelp(fEnterMode: Int): Int = checkHresult(abiIOleWindow_4(ptr, fEnterMode))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x114u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IOleWindowImpl {
    fun GetWindow(phwnd: COpaquePointer?): Int
    fun ContextSensitiveHelp(fEnterMode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x114u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x114u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOleWindowImpl).GetWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOleWindowImpl).ContextSensitiveHelp(a0) } },
            ))
        }
    }
}

private fun abiIParseDisplayName_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IParseDisplayName(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ParseDisplayName(pbc: CPointer<*>?, pszDisplayName: CPointer<*>?, pchEaten: CPointer<*>?, ppmkOut: CPointer<*>?): Int = checkHresult(abiIParseDisplayName_3(ptr, pbc, pszDisplayName, pchEaten, ppmkOut))
    fun ParseDisplayName(pbc: CValuesRef<*>?, pszDisplayName: CValuesRef<*>?, pchEaten: CValuesRef<*>?, ppmkOut: CValuesRef<*>?): Int = memScoped { ParseDisplayName(pbc?.getPointer(this), pszDisplayName?.getPointer(this), pchEaten?.getPointer(this), ppmkOut?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11au, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IParseDisplayNameImpl {
    fun ParseDisplayName(pbc: COpaquePointer?, pszDisplayName: COpaquePointer?, pchEaten: COpaquePointer?, ppmkOut: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11au, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x11au, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IParseDisplayNameImpl).ParseDisplayName(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIPerPropertyBrowsing_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPerPropertyBrowsing_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPerPropertyBrowsing_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIPerPropertyBrowsing_6(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

open class IPerPropertyBrowsing(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDisplayString(dispID: Int, pBstr: CPointer<*>?): Int = checkHresult(abiIPerPropertyBrowsing_3(ptr, dispID, pBstr))
    fun GetDisplayString(dispID: Int, pBstr: CValuesRef<*>?): Int = memScoped { GetDisplayString(dispID, pBstr?.getPointer(this)) }
    fun MapPropertyToPage(dispID: Int, pClsid: CPointer<*>?): Int = checkHresult(abiIPerPropertyBrowsing_4(ptr, dispID, pClsid))
    fun MapPropertyToPage(dispID: Int, pClsid: CValuesRef<*>?): Int = memScoped { MapPropertyToPage(dispID, pClsid?.getPointer(this)) }
    fun GetPredefinedStrings(dispID: Int, pCaStringsOut: CPointer<*>?, pCaCookiesOut: CPointer<*>?): Int = checkHresult(abiIPerPropertyBrowsing_5(ptr, dispID, pCaStringsOut, pCaCookiesOut))
    fun GetPredefinedStrings(dispID: Int, pCaStringsOut: CValuesRef<*>?, pCaCookiesOut: CValuesRef<*>?): Int = memScoped { GetPredefinedStrings(dispID, pCaStringsOut?.getPointer(this), pCaCookiesOut?.getPointer(this)) }
    fun GetPredefinedValue(dispID: Int, dwCookie: UInt, pVarOut: CPointer<*>?): Int = checkHresult(abiIPerPropertyBrowsing_6(ptr, dispID, dwCookie, pVarOut))
    fun GetPredefinedValue(dispID: Int, dwCookie: UInt, pVarOut: CValuesRef<*>?): Int = memScoped { GetPredefinedValue(dispID, dwCookie, pVarOut?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x376bd3aau, 0x3845u, 0x101bu, 0x84ed08002b2ec713uL)
    }
}

interface IPerPropertyBrowsingImpl {
    fun GetDisplayString(dispID: Int, pBstr: COpaquePointer?): Int
    fun MapPropertyToPage(dispID: Int, pClsid: COpaquePointer?): Int
    fun GetPredefinedStrings(dispID: Int, pCaStringsOut: COpaquePointer?, pCaCookiesOut: COpaquePointer?): Int
    fun GetPredefinedValue(dispID: Int, dwCookie: UInt, pVarOut: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x376bd3aau, 0x3845u, 0x101bu, 0x84ed08002b2ec713uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x376bd3aau, 0x3845u, 0x101bu, 0x84ed08002b2ec713uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPerPropertyBrowsingImpl).GetDisplayString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPerPropertyBrowsingImpl).MapPropertyToPage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPerPropertyBrowsingImpl).GetPredefinedStrings(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPerPropertyBrowsingImpl).GetPredefinedValue(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPersistPropertyBag_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPersistPropertyBag_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPersistPropertyBag_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

open class IPersistPropertyBag(ptr: COpaquePointer) : windows.win32.system.com.IPersist(ptr) {
    fun InitNew(): Int = checkHresult(abiIPersistPropertyBag_4(ptr))
    fun Load(pPropBag: CPointer<*>?, pErrorLog: CPointer<*>?): Int = checkHresult(abiIPersistPropertyBag_5(ptr, pPropBag, pErrorLog))
    fun Load(pPropBag: CValuesRef<*>?, pErrorLog: CValuesRef<*>?): Int = memScoped { Load(pPropBag?.getPointer(this), pErrorLog?.getPointer(this)) }
    fun Save(pPropBag: CPointer<*>?, fClearDirty: Int, fSaveAllProperties: Int): Int = checkHresult(abiIPersistPropertyBag_6(ptr, pPropBag, fClearDirty, fSaveAllProperties))
    fun Save(pPropBag: CValuesRef<*>?, fClearDirty: Int, fSaveAllProperties: Int): Int = memScoped { Save(pPropBag?.getPointer(this), fClearDirty, fSaveAllProperties) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x37d84f60u, 0x42cbu, 0x11ceu, 0x813500aa004bb851uL)
    }
}

interface IPersistPropertyBagImpl : windows.win32.system.com.IPersistImpl {
    fun InitNew(): Int
    fun Load(pPropBag: COpaquePointer?, pErrorLog: COpaquePointer?): Int
    fun Save(pPropBag: COpaquePointer?, fClearDirty: Int, fSaveAllProperties: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x37d84f60u, 0x42cbu, 0x11ceu, 0x813500aa004bb851uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x37d84f60u, 0x42cbu, 0x11ceu, 0x813500aa004bb851uL), guidOf(0x10cu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistPropertyBagImpl).GetClassID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPersistPropertyBagImpl).InitNew() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPersistPropertyBagImpl).Load(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IPersistPropertyBagImpl).Save(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPersistPropertyBag2_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPersistPropertyBag2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPersistPropertyBag2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIPersistPropertyBag2_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPersistPropertyBag2(ptr: COpaquePointer) : windows.win32.system.com.IPersist(ptr) {
    fun InitNew(): Int = checkHresult(abiIPersistPropertyBag2_4(ptr))
    fun Load(pPropBag: CPointer<*>?, pErrLog: CPointer<*>?): Int = checkHresult(abiIPersistPropertyBag2_5(ptr, pPropBag, pErrLog))
    fun Load(pPropBag: CValuesRef<*>?, pErrLog: CValuesRef<*>?): Int = memScoped { Load(pPropBag?.getPointer(this), pErrLog?.getPointer(this)) }
    fun Save(pPropBag: CPointer<*>?, fClearDirty: Int, fSaveAllProperties: Int): Int = checkHresult(abiIPersistPropertyBag2_6(ptr, pPropBag, fClearDirty, fSaveAllProperties))
    fun Save(pPropBag: CValuesRef<*>?, fClearDirty: Int, fSaveAllProperties: Int): Int = memScoped { Save(pPropBag?.getPointer(this), fClearDirty, fSaveAllProperties) }
    fun IsDirty(): Int = checkHresult(abiIPersistPropertyBag2_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22f55881u, 0x280bu, 0x11d0u, 0xa8a900a0c90c2004uL)
    }
}

interface IPersistPropertyBag2Impl : windows.win32.system.com.IPersistImpl {
    fun InitNew(): Int
    fun Load(pPropBag: COpaquePointer?, pErrLog: COpaquePointer?): Int
    fun Save(pPropBag: COpaquePointer?, fClearDirty: Int, fSaveAllProperties: Int): Int
    fun IsDirty(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22f55881u, 0x280bu, 0x11d0u, 0xa8a900a0c90c2004uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x22f55881u, 0x280bu, 0x11d0u, 0xa8a900a0c90c2004uL), guidOf(0x10cu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPersistPropertyBag2Impl).GetClassID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPersistPropertyBag2Impl).InitNew() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPersistPropertyBag2Impl).Load(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IPersistPropertyBag2Impl).Save(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPersistPropertyBag2Impl).IsDirty() } },
            ))
        }
    }
}

private fun abiIPicture_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPicture_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPicture_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPicture_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPicture_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPicture_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: Int, a8: Int, a9: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, a4, a5, a6, a7, a8, address(a9))

private fun abiIPicture_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPicture_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPicture_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPicture_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPicture_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPicture_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPicture_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIPicture_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPicture(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Handle(pHandle: CPointer<*>?): Int = checkHresult(abiIPicture_3(ptr, pHandle))
    fun get_Handle(pHandle: CValuesRef<*>?): Int = memScoped { get_Handle(pHandle?.getPointer(this)) }
    fun get_hPal(phPal: CPointer<*>?): Int = checkHresult(abiIPicture_4(ptr, phPal))
    fun get_hPal(phPal: CValuesRef<*>?): Int = memScoped { get_hPal(phPal?.getPointer(this)) }
    fun get_Type(pType: CPointer<*>?): Int = checkHresult(abiIPicture_5(ptr, pType))
    fun get_Type(pType: CValuesRef<*>?): Int = memScoped { get_Type(pType?.getPointer(this)) }
    fun get_Width(pWidth: CPointer<*>?): Int = checkHresult(abiIPicture_6(ptr, pWidth))
    fun get_Width(pWidth: CValuesRef<*>?): Int = memScoped { get_Width(pWidth?.getPointer(this)) }
    fun get_Height(pHeight: CPointer<*>?): Int = checkHresult(abiIPicture_7(ptr, pHeight))
    fun get_Height(pHeight: CValuesRef<*>?): Int = memScoped { get_Height(pHeight?.getPointer(this)) }
    fun Render(hDC: CPointer<*>?, x: Int, y: Int, cx: Int, cy: Int, xSrc: Int, ySrc: Int, cxSrc: Int, cySrc: Int, pRcWBounds: CPointer<*>?): Int = checkHresult(abiIPicture_8(ptr, hDC, x, y, cx, cy, xSrc, ySrc, cxSrc, cySrc, pRcWBounds))
    fun Render(hDC: CValuesRef<*>?, x: Int, y: Int, cx: Int, cy: Int, xSrc: Int, ySrc: Int, cxSrc: Int, cySrc: Int, pRcWBounds: CValuesRef<*>?): Int = memScoped { Render(hDC?.getPointer(this), x, y, cx, cy, xSrc, ySrc, cxSrc, cySrc, pRcWBounds?.getPointer(this)) }
    fun set_hPal(hPal: UInt): Int = checkHresult(abiIPicture_9(ptr, hPal))
    fun get_CurDC(phDC: CPointer<*>?): Int = checkHresult(abiIPicture_10(ptr, phDC))
    fun get_CurDC(phDC: CValuesRef<*>?): Int = memScoped { get_CurDC(phDC?.getPointer(this)) }
    fun SelectPicture(hDCIn: CPointer<*>?, phDCOut: CPointer<*>?, phBmpOut: CPointer<*>?): Int = checkHresult(abiIPicture_11(ptr, hDCIn, phDCOut, phBmpOut))
    fun SelectPicture(hDCIn: CValuesRef<*>?, phDCOut: CValuesRef<*>?, phBmpOut: CValuesRef<*>?): Int = memScoped { SelectPicture(hDCIn?.getPointer(this), phDCOut?.getPointer(this), phBmpOut?.getPointer(this)) }
    fun get_KeepOriginalFormat(pKeep: CPointer<*>?): Int = checkHresult(abiIPicture_12(ptr, pKeep))
    fun get_KeepOriginalFormat(pKeep: CValuesRef<*>?): Int = memScoped { get_KeepOriginalFormat(pKeep?.getPointer(this)) }
    fun put_KeepOriginalFormat(keep: Int): Int = checkHresult(abiIPicture_13(ptr, keep))
    fun PictureChanged(): Int = checkHresult(abiIPicture_14(ptr))
    fun SaveAsFile(pStream: CPointer<*>?, fSaveMemCopy: Int, pCbSize: CPointer<*>?): Int = checkHresult(abiIPicture_15(ptr, pStream, fSaveMemCopy, pCbSize))
    fun SaveAsFile(pStream: CValuesRef<*>?, fSaveMemCopy: Int, pCbSize: CValuesRef<*>?): Int = memScoped { SaveAsFile(pStream?.getPointer(this), fSaveMemCopy, pCbSize?.getPointer(this)) }
    fun get_Attributes(pDwAttr: CPointer<*>?): Int = checkHresult(abiIPicture_16(ptr, pDwAttr))
    fun get_Attributes(pDwAttr: CValuesRef<*>?): Int = memScoped { get_Attributes(pDwAttr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bf80980u, 0xbf32u, 0x101au, 0x8bbb00aa00300cabuL)
    }
}

interface IPictureImpl {
    fun get_Handle(pHandle: COpaquePointer?): Int
    fun get_hPal(phPal: COpaquePointer?): Int
    fun get_Type(pType: COpaquePointer?): Int
    fun get_Width(pWidth: COpaquePointer?): Int
    fun get_Height(pHeight: COpaquePointer?): Int
    fun Render(hDC: COpaquePointer?, x: Int, y: Int, cx: Int, cy: Int, xSrc: Int, ySrc: Int, cxSrc: Int, cySrc: Int, pRcWBounds: COpaquePointer?): Int
    fun set_hPal(hPal: UInt): Int
    fun get_CurDC(phDC: COpaquePointer?): Int
    fun SelectPicture(hDCIn: COpaquePointer?, phDCOut: COpaquePointer?, phBmpOut: COpaquePointer?): Int
    fun get_KeepOriginalFormat(pKeep: COpaquePointer?): Int
    fun put_KeepOriginalFormat(keep: Int): Int
    fun PictureChanged(): Int
    fun SaveAsFile(pStream: COpaquePointer?, fSaveMemCopy: Int, pCbSize: COpaquePointer?): Int
    fun get_Attributes(pDwAttr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bf80980u, 0xbf32u, 0x101au, 0x8bbb00aa00300cabuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7bf80980u, 0xbf32u, 0x101au, 0x8bbb00aa00300cabuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPictureImpl).get_Handle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPictureImpl).get_hPal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPictureImpl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPictureImpl).get_Width(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPictureImpl).get_Height(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: Int, a8: Int, a9: COpaquePointer? -> implemented(self) { (it as IPictureImpl).Render(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPictureImpl).set_hPal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPictureImpl).get_CurDC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPictureImpl).SelectPicture(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPictureImpl).get_KeepOriginalFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPictureImpl).put_KeepOriginalFormat(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPictureImpl).PictureChanged() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IPictureImpl).SaveAsFile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPictureImpl).get_Attributes(a0) } },
            ))
        }
    }
}

private fun abiIPicture2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPicture2_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPicture2_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPicture2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPicture2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPicture2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: Int, a8: Int, a9: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, a4, a5, a6, a7, a8, address(a9))

private fun abiIPicture2_9(self: COpaquePointer?, a0: ULong): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIPicture2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPicture2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPicture2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPicture2_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPicture2_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPicture2_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIPicture2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPicture2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Handle(pHandle: CPointer<*>?): Int = checkHresult(abiIPicture2_3(ptr, pHandle))
    fun get_Handle(pHandle: CValuesRef<*>?): Int = memScoped { get_Handle(pHandle?.getPointer(this)) }
    fun get_hPal(phPal: CPointer<*>?): Int = checkHresult(abiIPicture2_4(ptr, phPal))
    fun get_hPal(phPal: CValuesRef<*>?): Int = memScoped { get_hPal(phPal?.getPointer(this)) }
    fun get_Type(pType: CPointer<*>?): Int = checkHresult(abiIPicture2_5(ptr, pType))
    fun get_Type(pType: CValuesRef<*>?): Int = memScoped { get_Type(pType?.getPointer(this)) }
    fun get_Width(pWidth: CPointer<*>?): Int = checkHresult(abiIPicture2_6(ptr, pWidth))
    fun get_Width(pWidth: CValuesRef<*>?): Int = memScoped { get_Width(pWidth?.getPointer(this)) }
    fun get_Height(pHeight: CPointer<*>?): Int = checkHresult(abiIPicture2_7(ptr, pHeight))
    fun get_Height(pHeight: CValuesRef<*>?): Int = memScoped { get_Height(pHeight?.getPointer(this)) }
    fun Render(hDC: CPointer<*>?, x: Int, y: Int, cx: Int, cy: Int, xSrc: Int, ySrc: Int, cxSrc: Int, cySrc: Int, pRcWBounds: CPointer<*>?): Int = checkHresult(abiIPicture2_8(ptr, hDC, x, y, cx, cy, xSrc, ySrc, cxSrc, cySrc, pRcWBounds))
    fun Render(hDC: CValuesRef<*>?, x: Int, y: Int, cx: Int, cy: Int, xSrc: Int, ySrc: Int, cxSrc: Int, cySrc: Int, pRcWBounds: CValuesRef<*>?): Int = memScoped { Render(hDC?.getPointer(this), x, y, cx, cy, xSrc, ySrc, cxSrc, cySrc, pRcWBounds?.getPointer(this)) }
    fun set_hPal(hPal: ULong): Int = checkHresult(abiIPicture2_9(ptr, hPal))
    fun get_CurDC(phDC: CPointer<*>?): Int = checkHresult(abiIPicture2_10(ptr, phDC))
    fun get_CurDC(phDC: CValuesRef<*>?): Int = memScoped { get_CurDC(phDC?.getPointer(this)) }
    fun SelectPicture(hDCIn: CPointer<*>?, phDCOut: CPointer<*>?, phBmpOut: CPointer<*>?): Int = checkHresult(abiIPicture2_11(ptr, hDCIn, phDCOut, phBmpOut))
    fun SelectPicture(hDCIn: CValuesRef<*>?, phDCOut: CValuesRef<*>?, phBmpOut: CValuesRef<*>?): Int = memScoped { SelectPicture(hDCIn?.getPointer(this), phDCOut?.getPointer(this), phBmpOut?.getPointer(this)) }
    fun get_KeepOriginalFormat(pKeep: CPointer<*>?): Int = checkHresult(abiIPicture2_12(ptr, pKeep))
    fun get_KeepOriginalFormat(pKeep: CValuesRef<*>?): Int = memScoped { get_KeepOriginalFormat(pKeep?.getPointer(this)) }
    fun put_KeepOriginalFormat(keep: Int): Int = checkHresult(abiIPicture2_13(ptr, keep))
    fun PictureChanged(): Int = checkHresult(abiIPicture2_14(ptr))
    fun SaveAsFile(pStream: CPointer<*>?, fSaveMemCopy: Int, pCbSize: CPointer<*>?): Int = checkHresult(abiIPicture2_15(ptr, pStream, fSaveMemCopy, pCbSize))
    fun SaveAsFile(pStream: CValuesRef<*>?, fSaveMemCopy: Int, pCbSize: CValuesRef<*>?): Int = memScoped { SaveAsFile(pStream?.getPointer(this), fSaveMemCopy, pCbSize?.getPointer(this)) }
    fun get_Attributes(pDwAttr: CPointer<*>?): Int = checkHresult(abiIPicture2_16(ptr, pDwAttr))
    fun get_Attributes(pDwAttr: CValuesRef<*>?): Int = memScoped { get_Attributes(pDwAttr?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5185dd8u, 0x2012u, 0x4b0bu, 0xaad9f052c6bd482buL)
    }
}

interface IPicture2Impl {
    fun get_Handle(pHandle: COpaquePointer?): Int
    fun get_hPal(phPal: COpaquePointer?): Int
    fun get_Type(pType: COpaquePointer?): Int
    fun get_Width(pWidth: COpaquePointer?): Int
    fun get_Height(pHeight: COpaquePointer?): Int
    fun Render(hDC: COpaquePointer?, x: Int, y: Int, cx: Int, cy: Int, xSrc: Int, ySrc: Int, cxSrc: Int, cySrc: Int, pRcWBounds: COpaquePointer?): Int
    fun set_hPal(hPal: ULong): Int
    fun get_CurDC(phDC: COpaquePointer?): Int
    fun SelectPicture(hDCIn: COpaquePointer?, phDCOut: COpaquePointer?, phBmpOut: COpaquePointer?): Int
    fun get_KeepOriginalFormat(pKeep: COpaquePointer?): Int
    fun put_KeepOriginalFormat(keep: Int): Int
    fun PictureChanged(): Int
    fun SaveAsFile(pStream: COpaquePointer?, fSaveMemCopy: Int, pCbSize: COpaquePointer?): Int
    fun get_Attributes(pDwAttr: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5185dd8u, 0x2012u, 0x4b0bu, 0xaad9f052c6bd482buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf5185dd8u, 0x2012u, 0x4b0bu, 0xaad9f052c6bd482buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPicture2Impl).get_Handle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPicture2Impl).get_hPal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPicture2Impl).get_Type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPicture2Impl).get_Width(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPicture2Impl).get_Height(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: Int, a8: Int, a9: COpaquePointer? -> implemented(self) { (it as IPicture2Impl).Render(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IPicture2Impl).set_hPal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPicture2Impl).get_CurDC(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPicture2Impl).SelectPicture(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPicture2Impl).get_KeepOriginalFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPicture2Impl).put_KeepOriginalFormat(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPicture2Impl).PictureChanged() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IPicture2Impl).SaveAsFile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPicture2Impl).get_Attributes(a0) } },
            ))
        }
    }
}

open class IPictureDisp(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bf80981u, 0xbf32u, 0x101au, 0x8bbb00aa00300cabuL)
    }
}

interface IPictureDispImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bf80981u, 0xbf32u, 0x101au, 0x8bbb00aa00300cabuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7bf80981u, 0xbf32u, 0x101au, 0x8bbb00aa00300cabuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPictureDispImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPictureDispImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPictureDispImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPictureDispImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIPointerInactive_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPointerInactive_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2, a3.toInt())

private fun abiIPointerInactive_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: UInt, a4: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2, a3.toInt(), a4)

open class IPointerInactive(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetActivationPolicy(pdwPolicy: CPointer<*>?): Int = checkHresult(abiIPointerInactive_3(ptr, pdwPolicy))
    fun GetActivationPolicy(pdwPolicy: CValuesRef<*>?): Int = memScoped { GetActivationPolicy(pdwPolicy?.getPointer(this)) }
    fun OnInactiveMouseMove(pRectBounds: CPointer<*>?, x: Int, y: Int, grfKeyState: UInt): Int = checkHresult(abiIPointerInactive_4(ptr, pRectBounds, x, y, grfKeyState))
    fun OnInactiveMouseMove(pRectBounds: CValuesRef<*>?, x: Int, y: Int, grfKeyState: UInt): Int = memScoped { OnInactiveMouseMove(pRectBounds?.getPointer(this), x, y, grfKeyState) }
    fun OnInactiveSetCursor(pRectBounds: CPointer<*>?, x: Int, y: Int, dwMouseMsg: UInt, fSetAlways: Int): Int = checkHresult(abiIPointerInactive_5(ptr, pRectBounds, x, y, dwMouseMsg, fSetAlways))
    fun OnInactiveSetCursor(pRectBounds: CValuesRef<*>?, x: Int, y: Int, dwMouseMsg: UInt, fSetAlways: Int): Int = memScoped { OnInactiveSetCursor(pRectBounds?.getPointer(this), x, y, dwMouseMsg, fSetAlways) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55980ba0u, 0x35aau, 0x11cfu, 0xb67100aa004cd6d8uL)
    }
}

interface IPointerInactiveImpl {
    fun GetActivationPolicy(pdwPolicy: COpaquePointer?): Int
    fun OnInactiveMouseMove(pRectBounds: COpaquePointer?, x: Int, y: Int, grfKeyState: UInt): Int
    fun OnInactiveSetCursor(pRectBounds: COpaquePointer?, x: Int, y: Int, dwMouseMsg: UInt, fSetAlways: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55980ba0u, 0x35aau, 0x11cfu, 0xb67100aa004cd6d8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x55980ba0u, 0x35aau, 0x11cfu, 0xb67100aa004cd6d8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPointerInactiveImpl).GetActivationPolicy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: UInt -> implemented(self) { (it as IPointerInactiveImpl).OnInactiveMouseMove(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: UInt, a4: Int -> implemented(self) { (it as IPointerInactiveImpl).OnInactiveSetCursor(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIPrint_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrint_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrint_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: Int, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), a5, address(a6), address(a7))

open class IPrint(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetInitialPageNum(nFirstPage: Int): Int = checkHresult(abiIPrint_3(ptr, nFirstPage))
    fun GetPageInfo(pnFirstPage: CPointer<*>?, pcPages: CPointer<*>?): Int = checkHresult(abiIPrint_4(ptr, pnFirstPage, pcPages))
    fun GetPageInfo(pnFirstPage: CValuesRef<*>?, pcPages: CValuesRef<*>?): Int = memScoped { GetPageInfo(pnFirstPage?.getPointer(this), pcPages?.getPointer(this)) }
    fun Print(grfFlags: UInt, pptd: CPointer<*>?, ppPageSet: CPointer<*>?, pstgmOptions: CPointer<*>?, pcallback: CPointer<*>?, nFirstPage: Int, pcPagesPrinted: CPointer<*>?, pnLastPage: CPointer<*>?): Int = checkHresult(abiIPrint_5(ptr, grfFlags, pptd, ppPageSet, pstgmOptions, pcallback, nFirstPage, pcPagesPrinted, pnLastPage))
    fun Print(grfFlags: UInt, pptd: CValuesRef<*>?, ppPageSet: CValuesRef<*>?, pstgmOptions: CValuesRef<*>?, pcallback: CValuesRef<*>?, nFirstPage: Int, pcPagesPrinted: CValuesRef<*>?, pnLastPage: CValuesRef<*>?): Int = memScoped { Print(grfFlags, pptd?.getPointer(this), ppPageSet?.getPointer(this), pstgmOptions?.getPointer(this), pcallback?.getPointer(this), nFirstPage, pcPagesPrinted?.getPointer(this), pnLastPage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb722bcc9u, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)
    }
}

interface IPrintImpl {
    fun SetInitialPageNum(nFirstPage: Int): Int
    fun GetPageInfo(pnFirstPage: COpaquePointer?, pcPages: COpaquePointer?): Int
    fun Print(grfFlags: UInt, pptd: COpaquePointer?, ppPageSet: COpaquePointer?, pstgmOptions: COpaquePointer?, pcallback: COpaquePointer?, nFirstPage: Int, pcPagesPrinted: COpaquePointer?, pnLastPage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb722bcc9u, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb722bcc9u, 0x4e68u, 0x101bu, 0xa2bc00aa00404770uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPrintImpl).SetInitialPageNum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintImpl).GetPageInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintImpl).Print(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIPropertyNotifySink_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPropertyNotifySink_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IPropertyNotifySink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnChanged(dispID: Int): Int = checkHresult(abiIPropertyNotifySink_3(ptr, dispID))
    fun OnRequestEdit(dispID: Int): Int = checkHresult(abiIPropertyNotifySink_4(ptr, dispID))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9bfbbc02u, 0xeff1u, 0x101au, 0x84ed00aa00341d07uL)
    }
}

interface IPropertyNotifySinkImpl {
    fun OnChanged(dispID: Int): Int
    fun OnRequestEdit(dispID: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9bfbbc02u, 0xeff1u, 0x101au, 0x84ed00aa00341d07uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9bfbbc02u, 0xeff1u, 0x101au, 0x84ed00aa00341d07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPropertyNotifySinkImpl).OnChanged(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPropertyNotifySinkImpl).OnRequestEdit(a0) } },
            ))
        }
    }
}

private fun abiIPropertyPage_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyPage_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIPropertyPage_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPropertyPage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyPage_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPropertyPage_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPropertyPage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyPage_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPropertyPage_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPropertyPage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyPage_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPropertyPage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetPageSite(pPageSite: CPointer<*>?): Int = checkHresult(abiIPropertyPage_3(ptr, pPageSite))
    fun SetPageSite(pPageSite: CValuesRef<*>?): Int = memScoped { SetPageSite(pPageSite?.getPointer(this)) }
    fun Activate(hWndParent: CPointer<*>?, pRect: CPointer<*>?, bModal: Int): Int = checkHresult(abiIPropertyPage_4(ptr, hWndParent, pRect, bModal))
    fun Activate(hWndParent: CValuesRef<*>?, pRect: CValuesRef<*>?, bModal: Int): Int = memScoped { Activate(hWndParent?.getPointer(this), pRect?.getPointer(this), bModal) }
    fun Deactivate(): Int = checkHresult(abiIPropertyPage_5(ptr))
    fun GetPageInfo(pPageInfo: CPointer<*>?): Int = checkHresult(abiIPropertyPage_6(ptr, pPageInfo))
    fun GetPageInfo(pPageInfo: CValuesRef<*>?): Int = memScoped { GetPageInfo(pPageInfo?.getPointer(this)) }
    fun SetObjects(cObjects: UInt, ppUnk: CPointer<*>?): Int = checkHresult(abiIPropertyPage_7(ptr, cObjects, ppUnk))
    fun SetObjects(cObjects: UInt, ppUnk: CValuesRef<*>?): Int = memScoped { SetObjects(cObjects, ppUnk?.getPointer(this)) }
    fun Show(nCmdShow: UInt): Int = checkHresult(abiIPropertyPage_8(ptr, nCmdShow))
    fun Move(pRect: CPointer<*>?): Int = checkHresult(abiIPropertyPage_9(ptr, pRect))
    fun Move(pRect: CValuesRef<*>?): Int = memScoped { Move(pRect?.getPointer(this)) }
    fun IsPageDirty(): Int = checkHresult(abiIPropertyPage_10(ptr))
    fun Apply(): Int = checkHresult(abiIPropertyPage_11(ptr))
    fun Help(pszHelpDir: CPointer<*>?): Int = checkHresult(abiIPropertyPage_12(ptr, pszHelpDir))
    fun Help(pszHelpDir: CValuesRef<*>?): Int = memScoped { Help(pszHelpDir?.getPointer(this)) }
    fun TranslateAccelerator(pMsg: CPointer<*>?): Int = checkHresult(abiIPropertyPage_13(ptr, pMsg))
    fun TranslateAccelerator(pMsg: CValuesRef<*>?): Int = memScoped { TranslateAccelerator(pMsg?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b28du, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)
    }
}

interface IPropertyPageImpl {
    fun SetPageSite(pPageSite: COpaquePointer?): Int
    fun Activate(hWndParent: COpaquePointer?, pRect: COpaquePointer?, bModal: Int): Int
    fun Deactivate(): Int
    fun GetPageInfo(pPageInfo: COpaquePointer?): Int
    fun SetObjects(cObjects: UInt, ppUnk: COpaquePointer?): Int
    fun Show(nCmdShow: UInt): Int
    fun Move(pRect: COpaquePointer?): Int
    fun IsPageDirty(): Int
    fun Apply(): Int
    fun Help(pszHelpDir: COpaquePointer?): Int
    fun TranslateAccelerator(pMsg: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b28du, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb196b28du, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyPageImpl).SetPageSite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IPropertyPageImpl).Activate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPropertyPageImpl).Deactivate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyPageImpl).GetPageInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPropertyPageImpl).SetObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPropertyPageImpl).Show(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyPageImpl).Move(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPropertyPageImpl).IsPageDirty() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPropertyPageImpl).Apply() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyPageImpl).Help(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyPageImpl).TranslateAccelerator(a0) } },
            ))
        }
    }
}

private fun abiIPropertyPage2_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IPropertyPage2(ptr: COpaquePointer) : IPropertyPage(ptr) {
    fun EditProperty(dispID: Int): Int = checkHresult(abiIPropertyPage2_14(ptr, dispID))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e44665u, 0x24acu, 0x101bu, 0x84ed08002b2ec713uL)
    }
}

interface IPropertyPage2Impl : IPropertyPageImpl {
    fun EditProperty(dispID: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e44665u, 0x24acu, 0x101bu, 0x84ed08002b2ec713uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1e44665u, 0x24acu, 0x101bu, 0x84ed08002b2ec713uL), guidOf(0xb196b28du, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyPage2Impl).SetPageSite(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IPropertyPage2Impl).Activate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPropertyPage2Impl).Deactivate() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyPage2Impl).GetPageInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPropertyPage2Impl).SetObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPropertyPage2Impl).Show(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyPage2Impl).Move(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPropertyPage2Impl).IsPageDirty() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPropertyPage2Impl).Apply() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyPage2Impl).Help(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyPage2Impl).TranslateAccelerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPropertyPage2Impl).EditProperty(a0) } },
            ))
        }
    }
}

private fun abiIPropertyPageSite_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPropertyPageSite_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyPageSite_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertyPageSite_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPropertyPageSite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnStatusChange(dwFlags: UInt): Int = checkHresult(abiIPropertyPageSite_3(ptr, dwFlags))
    fun GetLocaleID(pLocaleID: CPointer<*>?): Int = checkHresult(abiIPropertyPageSite_4(ptr, pLocaleID))
    fun GetLocaleID(pLocaleID: CValuesRef<*>?): Int = memScoped { GetLocaleID(pLocaleID?.getPointer(this)) }
    fun GetPageContainer(ppUnk: CPointer<*>?): Int = checkHresult(abiIPropertyPageSite_5(ptr, ppUnk))
    fun GetPageContainer(ppUnk: CValuesRef<*>?): Int = memScoped { GetPageContainer(ppUnk?.getPointer(this)) }
    fun TranslateAccelerator(pMsg: CPointer<*>?): Int = checkHresult(abiIPropertyPageSite_6(ptr, pMsg))
    fun TranslateAccelerator(pMsg: CValuesRef<*>?): Int = memScoped { TranslateAccelerator(pMsg?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b28cu, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)
    }
}

interface IPropertyPageSiteImpl {
    fun OnStatusChange(dwFlags: UInt): Int
    fun GetLocaleID(pLocaleID: COpaquePointer?): Int
    fun GetPageContainer(ppUnk: COpaquePointer?): Int
    fun TranslateAccelerator(pMsg: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b28cu, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb196b28cu, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPropertyPageSiteImpl).OnStatusChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyPageSiteImpl).GetLocaleID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyPageSiteImpl).GetPageContainer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertyPageSiteImpl).TranslateAccelerator(a0) } },
            ))
        }
    }
}

private fun abiIProtectFocus_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IProtectFocus(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AllowFocusChange(pfAllow: CPointer<*>?): Int = checkHresult(abiIProtectFocus_3(ptr, pfAllow))
    fun AllowFocusChange(pfAllow: CValuesRef<*>?): Int = memScoped { AllowFocusChange(pfAllow?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd81f90a3u, 0x8156u, 0x44f7u, 0xad285abb87003274uL)
    }
}

interface IProtectFocusImpl {
    fun AllowFocusChange(pfAllow: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd81f90a3u, 0x8156u, 0x44f7u, 0xad285abb87003274uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd81f90a3u, 0x8156u, 0x44f7u, 0xad285abb87003274uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProtectFocusImpl).AllowFocusChange(a0) } },
            ))
        }
    }
}

private fun abiIProtectedModeMenuServices_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectedModeMenuServices_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIProtectedModeMenuServices_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IProtectedModeMenuServices(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateMenu(phMenu: CPointer<*>?): Int = checkHresult(abiIProtectedModeMenuServices_3(ptr, phMenu))
    fun CreateMenu(phMenu: CValuesRef<*>?): Int = memScoped { CreateMenu(phMenu?.getPointer(this)) }
    fun LoadMenu(pszModuleName: CPointer<*>?, pszMenuName: CPointer<*>?, phMenu: CPointer<*>?): Int = checkHresult(abiIProtectedModeMenuServices_4(ptr, pszModuleName, pszMenuName, phMenu))
    fun LoadMenu(pszModuleName: CValuesRef<*>?, pszMenuName: CValuesRef<*>?, phMenu: CValuesRef<*>?): Int = memScoped { LoadMenu(pszModuleName?.getPointer(this), pszMenuName?.getPointer(this), phMenu?.getPointer(this)) }
    fun LoadMenuID(pszModuleName: CPointer<*>?, wResourceID: UShort, phMenu: CPointer<*>?): Int = checkHresult(abiIProtectedModeMenuServices_5(ptr, pszModuleName, wResourceID, phMenu))
    fun LoadMenuID(pszModuleName: CValuesRef<*>?, wResourceID: UShort, phMenu: CValuesRef<*>?): Int = memScoped { LoadMenuID(pszModuleName?.getPointer(this), wResourceID, phMenu?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73c105eeu, 0x9dffu, 0x4a07u, 0xb83c7eff290c266euL)
    }
}

interface IProtectedModeMenuServicesImpl {
    fun CreateMenu(phMenu: COpaquePointer?): Int
    fun LoadMenu(pszModuleName: COpaquePointer?, pszMenuName: COpaquePointer?, phMenu: COpaquePointer?): Int
    fun LoadMenuID(pszModuleName: COpaquePointer?, wResourceID: UShort, phMenu: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73c105eeu, 0x9dffu, 0x4a07u, 0xb83c7eff290c266euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x73c105eeu, 0x9dffu, 0x4a07u, 0xb83c7eff290c266euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProtectedModeMenuServicesImpl).CreateMenu(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IProtectedModeMenuServicesImpl).LoadMenu(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer? -> implemented(self) { (it as IProtectedModeMenuServicesImpl).LoadMenuID(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIProvideClassInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IProvideClassInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetClassInfo(ppTI: CPointer<*>?): Int = checkHresult(abiIProvideClassInfo_3(ptr, ppTI))
    fun GetClassInfo(ppTI: CValuesRef<*>?): Int = memScoped { GetClassInfo(ppTI?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b283u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)
    }
}

interface IProvideClassInfoImpl {
    fun GetClassInfo(ppTI: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b283u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb196b283u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProvideClassInfoImpl).GetClassInfo(a0) } },
            ))
        }
    }
}

private fun abiIProvideClassInfo2_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IProvideClassInfo2(ptr: COpaquePointer) : IProvideClassInfo(ptr) {
    fun GetGUID(dwGuidKind: UInt, pGUID: CPointer<*>?): Int = checkHresult(abiIProvideClassInfo2_4(ptr, dwGuidKind, pGUID))
    fun GetGUID(dwGuidKind: UInt, pGUID: CValuesRef<*>?): Int = memScoped { GetGUID(dwGuidKind, pGUID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6bc3ac0u, 0xdbaau, 0x11ceu, 0x9de300aa004bb851uL)
    }
}

interface IProvideClassInfo2Impl : IProvideClassInfoImpl {
    fun GetGUID(dwGuidKind: UInt, pGUID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6bc3ac0u, 0xdbaau, 0x11ceu, 0x9de300aa004bb851uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa6bc3ac0u, 0xdbaau, 0x11ceu, 0x9de300aa004bb851uL), guidOf(0xb196b283u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProvideClassInfo2Impl).GetClassInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IProvideClassInfo2Impl).GetGUID(a0, a1) } },
            ))
        }
    }
}

private fun abiIProvideMultipleClassInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProvideMultipleClassInfo_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4), address(a5), address(a6))

open class IProvideMultipleClassInfo(ptr: COpaquePointer) : IProvideClassInfo2(ptr) {
    fun GetMultiTypeInfoCount(pcti: CPointer<*>?): Int = checkHresult(abiIProvideMultipleClassInfo_5(ptr, pcti))
    fun GetMultiTypeInfoCount(pcti: CValuesRef<*>?): Int = memScoped { GetMultiTypeInfoCount(pcti?.getPointer(this)) }
    fun GetInfoOfIndex(iti: UInt, dwFlags: UInt, pptiCoClass: CPointer<*>?, pdwTIFlags: CPointer<*>?, pcdispidReserved: CPointer<*>?, piidPrimary: CPointer<*>?, piidSource: CPointer<*>?): Int = checkHresult(abiIProvideMultipleClassInfo_6(ptr, iti, dwFlags, pptiCoClass, pdwTIFlags, pcdispidReserved, piidPrimary, piidSource))
    fun GetInfoOfIndex(iti: UInt, dwFlags: UInt, pptiCoClass: CValuesRef<*>?, pdwTIFlags: CValuesRef<*>?, pcdispidReserved: CValuesRef<*>?, piidPrimary: CValuesRef<*>?, piidSource: CValuesRef<*>?): Int = memScoped { GetInfoOfIndex(iti, dwFlags, pptiCoClass?.getPointer(this), pdwTIFlags?.getPointer(this), pcdispidReserved?.getPointer(this), piidPrimary?.getPointer(this), piidSource?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7aba9c1u, 0x8983u, 0x11cfu, 0x8f2000805f2cd064uL)
    }
}

interface IProvideMultipleClassInfoImpl : IProvideClassInfo2Impl {
    fun GetMultiTypeInfoCount(pcti: COpaquePointer?): Int
    fun GetInfoOfIndex(iti: UInt, dwFlags: UInt, pptiCoClass: COpaquePointer?, pdwTIFlags: COpaquePointer?, pcdispidReserved: COpaquePointer?, piidPrimary: COpaquePointer?, piidSource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7aba9c1u, 0x8983u, 0x11cfu, 0x8f2000805f2cd064uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa7aba9c1u, 0x8983u, 0x11cfu, 0x8f2000805f2cd064uL), guidOf(0xa6bc3ac0u, 0xdbaau, 0x11ceu, 0x9de300aa004bb851uL), guidOf(0xb196b283u, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProvideMultipleClassInfoImpl).GetClassInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IProvideMultipleClassInfoImpl).GetGUID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProvideMultipleClassInfoImpl).GetMultiTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IProvideMultipleClassInfoImpl).GetInfoOfIndex(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIProvideRuntimeContext_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IProvideRuntimeContext(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrentSourceContext(pdwContext: CPointer<*>?, pfExecutingGlobalCode: CPointer<*>?): Int = checkHresult(abiIProvideRuntimeContext_3(ptr, pdwContext, pfExecutingGlobalCode))
    fun GetCurrentSourceContext(pdwContext: CValuesRef<*>?, pfExecutingGlobalCode: CValuesRef<*>?): Int = memScoped { GetCurrentSourceContext(pdwContext?.getPointer(this), pfExecutingGlobalCode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10e2414au, 0xec59u, 0x49d2u, 0xbc515add2c36febcuL)
    }
}

interface IProvideRuntimeContextImpl {
    fun GetCurrentSourceContext(pdwContext: COpaquePointer?, pfExecutingGlobalCode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10e2414au, 0xec59u, 0x49d2u, 0xbc515add2c36febcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x10e2414au, 0xec59u, 0x49d2u, 0xbc515add2c36febcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IProvideRuntimeContextImpl).GetCurrentSourceContext(a0, a1) } },
            ))
        }
    }
}

private fun abiIQuickActivate_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIQuickActivate_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQuickActivate_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IQuickActivate(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun QuickActivate(pQaContainer: CPointer<*>?, pQaControl: CPointer<*>?): Int = checkHresult(abiIQuickActivate_3(ptr, pQaContainer, pQaControl))
    fun QuickActivate(pQaContainer: CValuesRef<*>?, pQaControl: CValuesRef<*>?): Int = memScoped { QuickActivate(pQaContainer?.getPointer(this), pQaControl?.getPointer(this)) }
    fun SetContentExtent(pSizel: CPointer<*>?): Int = checkHresult(abiIQuickActivate_4(ptr, pSizel))
    fun SetContentExtent(pSizel: CValuesRef<*>?): Int = memScoped { SetContentExtent(pSizel?.getPointer(this)) }
    fun GetContentExtent(pSizel: CPointer<*>?): Int = checkHresult(abiIQuickActivate_5(ptr, pSizel))
    fun GetContentExtent(pSizel: CValuesRef<*>?): Int = memScoped { GetContentExtent(pSizel?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf51ed10u, 0x62feu, 0x11cfu, 0xbf8600a0c9034836uL)
    }
}

interface IQuickActivateImpl {
    fun QuickActivate(pQaContainer: COpaquePointer?, pQaControl: COpaquePointer?): Int
    fun SetContentExtent(pSizel: COpaquePointer?): Int
    fun GetContentExtent(pSizel: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf51ed10u, 0x62feu, 0x11cfu, 0xbf8600a0c9034836uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcf51ed10u, 0x62feu, 0x11cfu, 0xbf8600a0c9034836uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IQuickActivateImpl).QuickActivate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IQuickActivateImpl).SetContentExtent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IQuickActivateImpl).GetContentExtent(a0) } },
            ))
        }
    }
}

private fun abiIRecordInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRecordInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRecordInfo_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRecordInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRecordInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRecordInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRecordInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRecordInfo_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRecordInfo_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIRecordInfo_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIRecordInfo_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIRecordInfo_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRecordInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRecordInfo_16(self: COpaquePointer?): COpaquePointer? = method(self, 16).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiIRecordInfo_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRecordInfo_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRecordInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RecordInit(pvNew: CPointer<*>?): Int = checkHresult(abiIRecordInfo_3(ptr, pvNew))
    fun RecordInit(pvNew: CValuesRef<*>?): Int = memScoped { RecordInit(pvNew?.getPointer(this)) }
    fun RecordClear(pvExisting: CPointer<*>?): Int = checkHresult(abiIRecordInfo_4(ptr, pvExisting))
    fun RecordClear(pvExisting: CValuesRef<*>?): Int = memScoped { RecordClear(pvExisting?.getPointer(this)) }
    fun RecordCopy(pvExisting: CPointer<*>?, pvNew: CPointer<*>?): Int = checkHresult(abiIRecordInfo_5(ptr, pvExisting, pvNew))
    fun RecordCopy(pvExisting: CValuesRef<*>?, pvNew: CValuesRef<*>?): Int = memScoped { RecordCopy(pvExisting?.getPointer(this), pvNew?.getPointer(this)) }
    fun GetGuid(pguid: CPointer<*>?): Int = checkHresult(abiIRecordInfo_6(ptr, pguid))
    fun GetGuid(pguid: CValuesRef<*>?): Int = memScoped { GetGuid(pguid?.getPointer(this)) }
    fun GetName(pbstrName: CPointer<*>?): Int = checkHresult(abiIRecordInfo_7(ptr, pbstrName))
    fun GetName(pbstrName: CValuesRef<*>?): Int = memScoped { GetName(pbstrName?.getPointer(this)) }
    fun GetSize(pcbSize: CPointer<*>?): Int = checkHresult(abiIRecordInfo_8(ptr, pcbSize))
    fun GetSize(pcbSize: CValuesRef<*>?): Int = memScoped { GetSize(pcbSize?.getPointer(this)) }
    fun GetTypeInfo(ppTypeInfo: CPointer<*>?): Int = checkHresult(abiIRecordInfo_9(ptr, ppTypeInfo))
    fun GetTypeInfo(ppTypeInfo: CValuesRef<*>?): Int = memScoped { GetTypeInfo(ppTypeInfo?.getPointer(this)) }
    fun GetField(pvData: CPointer<*>?, szFieldName: CPointer<*>?, pvarField: CPointer<*>?): Int = checkHresult(abiIRecordInfo_10(ptr, pvData, szFieldName, pvarField))
    fun GetField(pvData: CValuesRef<*>?, szFieldName: CValuesRef<*>?, pvarField: CValuesRef<*>?): Int = memScoped { GetField(pvData?.getPointer(this), szFieldName?.getPointer(this), pvarField?.getPointer(this)) }
    fun GetFieldNoCopy(pvData: CPointer<*>?, szFieldName: CPointer<*>?, pvarField: CPointer<*>?, ppvDataCArray: CPointer<*>?): Int = checkHresult(abiIRecordInfo_11(ptr, pvData, szFieldName, pvarField, ppvDataCArray))
    fun GetFieldNoCopy(pvData: CValuesRef<*>?, szFieldName: CValuesRef<*>?, pvarField: CValuesRef<*>?, ppvDataCArray: CValuesRef<*>?): Int = memScoped { GetFieldNoCopy(pvData?.getPointer(this), szFieldName?.getPointer(this), pvarField?.getPointer(this), ppvDataCArray?.getPointer(this)) }
    fun PutField(wFlags: UInt, pvData: CPointer<*>?, szFieldName: CPointer<*>?, pvarField: CPointer<*>?): Int = checkHresult(abiIRecordInfo_12(ptr, wFlags, pvData, szFieldName, pvarField))
    fun PutField(wFlags: UInt, pvData: CValuesRef<*>?, szFieldName: CValuesRef<*>?, pvarField: CValuesRef<*>?): Int = memScoped { PutField(wFlags, pvData?.getPointer(this), szFieldName?.getPointer(this), pvarField?.getPointer(this)) }
    fun PutFieldNoCopy(wFlags: UInt, pvData: CPointer<*>?, szFieldName: CPointer<*>?, pvarField: CPointer<*>?): Int = checkHresult(abiIRecordInfo_13(ptr, wFlags, pvData, szFieldName, pvarField))
    fun PutFieldNoCopy(wFlags: UInt, pvData: CValuesRef<*>?, szFieldName: CValuesRef<*>?, pvarField: CValuesRef<*>?): Int = memScoped { PutFieldNoCopy(wFlags, pvData?.getPointer(this), szFieldName?.getPointer(this), pvarField?.getPointer(this)) }
    fun GetFieldNames(pcNames: CPointer<*>?, rgBstrNames: CPointer<*>?): Int = checkHresult(abiIRecordInfo_14(ptr, pcNames, rgBstrNames))
    fun GetFieldNames(pcNames: CValuesRef<*>?, rgBstrNames: CValuesRef<*>?): Int = memScoped { GetFieldNames(pcNames?.getPointer(this), rgBstrNames?.getPointer(this)) }
    fun IsMatchingType(pRecordInfo: CPointer<*>?): Int = abiIRecordInfo_15(ptr, pRecordInfo)
    fun IsMatchingType(pRecordInfo: CValuesRef<*>?): Int = memScoped { IsMatchingType(pRecordInfo?.getPointer(this)) }
    fun RecordCreate(): COpaquePointer? = abiIRecordInfo_16(ptr)
    fun RecordCreateCopy(pvSource: CPointer<*>?, ppvDest: CPointer<*>?): Int = checkHresult(abiIRecordInfo_17(ptr, pvSource, ppvDest))
    fun RecordCreateCopy(pvSource: CValuesRef<*>?, ppvDest: CValuesRef<*>?): Int = memScoped { RecordCreateCopy(pvSource?.getPointer(this), ppvDest?.getPointer(this)) }
    fun RecordDestroy(pvRecord: CPointer<*>?): Int = checkHresult(abiIRecordInfo_18(ptr, pvRecord))
    fun RecordDestroy(pvRecord: CValuesRef<*>?): Int = memScoped { RecordDestroy(pvRecord?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2fu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IRecordInfoImpl {
    fun RecordInit(pvNew: COpaquePointer?): Int
    fun RecordClear(pvExisting: COpaquePointer?): Int
    fun RecordCopy(pvExisting: COpaquePointer?, pvNew: COpaquePointer?): Int
    fun GetGuid(pguid: COpaquePointer?): Int
    fun GetName(pbstrName: COpaquePointer?): Int
    fun GetSize(pcbSize: COpaquePointer?): Int
    fun GetTypeInfo(ppTypeInfo: COpaquePointer?): Int
    fun GetField(pvData: COpaquePointer?, szFieldName: COpaquePointer?, pvarField: COpaquePointer?): Int
    fun GetFieldNoCopy(pvData: COpaquePointer?, szFieldName: COpaquePointer?, pvarField: COpaquePointer?, ppvDataCArray: COpaquePointer?): Int
    fun PutField(wFlags: UInt, pvData: COpaquePointer?, szFieldName: COpaquePointer?, pvarField: COpaquePointer?): Int
    fun PutFieldNoCopy(wFlags: UInt, pvData: COpaquePointer?, szFieldName: COpaquePointer?, pvarField: COpaquePointer?): Int
    fun GetFieldNames(pcNames: COpaquePointer?, rgBstrNames: COpaquePointer?): Int
    fun IsMatchingType(pRecordInfo: COpaquePointer?): Int
    fun RecordCreateCopy(pvSource: COpaquePointer?, ppvDest: COpaquePointer?): Int
    fun RecordDestroy(pvRecord: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2fu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2fu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRecordInfoImpl).RecordInit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRecordInfoImpl).RecordClear(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRecordInfoImpl).RecordCopy(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRecordInfoImpl).GetGuid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRecordInfoImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRecordInfoImpl).GetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRecordInfoImpl).GetTypeInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRecordInfoImpl).GetField(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IRecordInfoImpl).GetFieldNoCopy(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IRecordInfoImpl).PutField(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IRecordInfoImpl).PutFieldNoCopy(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRecordInfoImpl).GetFieldNames(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRecordInfoImpl).IsMatchingType(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRecordInfoImpl).RecordCreateCopy(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRecordInfoImpl).RecordDestroy(a0) } },
            ))
        }
    }
}

private fun abiISimpleFrameSite_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: ULong, a3: Long, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toLong(), a3, address(a4), address(a5))

private fun abiISimpleFrameSite_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: ULong, a3: Long, a4: CPointer<*>?, a5: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toLong(), a3, address(a4), a5.toInt())

open class ISimpleFrameSite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun PreMessageFilter(hWnd: CPointer<*>?, msg: UInt, wp: ULong, lp: Long, plResult: CPointer<*>?, pdwCookie: CPointer<*>?): Int = checkHresult(abiISimpleFrameSite_3(ptr, hWnd, msg, wp, lp, plResult, pdwCookie))
    fun PreMessageFilter(hWnd: CValuesRef<*>?, msg: UInt, wp: ULong, lp: Long, plResult: CValuesRef<*>?, pdwCookie: CValuesRef<*>?): Int = memScoped { PreMessageFilter(hWnd?.getPointer(this), msg, wp, lp, plResult?.getPointer(this), pdwCookie?.getPointer(this)) }
    fun PostMessageFilter(hWnd: CPointer<*>?, msg: UInt, wp: ULong, lp: Long, plResult: CPointer<*>?, dwCookie: UInt): Int = checkHresult(abiISimpleFrameSite_4(ptr, hWnd, msg, wp, lp, plResult, dwCookie))
    fun PostMessageFilter(hWnd: CValuesRef<*>?, msg: UInt, wp: ULong, lp: Long, plResult: CValuesRef<*>?, dwCookie: UInt): Int = memScoped { PostMessageFilter(hWnd?.getPointer(this), msg, wp, lp, plResult?.getPointer(this), dwCookie) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x742b0e01u, 0x14e6u, 0x101bu, 0x914e00aa00300cabuL)
    }
}

interface ISimpleFrameSiteImpl {
    fun PreMessageFilter(hWnd: COpaquePointer?, msg: UInt, wp: ULong, lp: Long, plResult: COpaquePointer?, pdwCookie: COpaquePointer?): Int
    fun PostMessageFilter(hWnd: COpaquePointer?, msg: UInt, wp: ULong, lp: Long, plResult: COpaquePointer?, dwCookie: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x742b0e01u, 0x14e6u, 0x101bu, 0x914e00aa00300cabuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x742b0e01u, 0x14e6u, 0x101bu, 0x914e00aa00300cabuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: Long, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ISimpleFrameSiteImpl).PreMessageFilter(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: Long, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as ISimpleFrameSiteImpl).PostMessageFilter(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiISpecifyPropertyPages_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpecifyPropertyPages(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPages(pPages: CPointer<*>?): Int = checkHresult(abiISpecifyPropertyPages_3(ptr, pPages))
    fun GetPages(pPages: CValuesRef<*>?): Int = memScoped { GetPages(pPages?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b28bu, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)
    }
}

interface ISpecifyPropertyPagesImpl {
    fun GetPages(pPages: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb196b28bu, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb196b28bu, 0xbab4u, 0x101au, 0xb69c00aa00341d07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpecifyPropertyPagesImpl).GetPages(a0) } },
            ))
        }
    }
}

private fun abiITypeChangeEvents_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiITypeChangeEvents_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class ITypeChangeEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RequestTypeChange(changeKind: Int, pTInfoBefore: CPointer<*>?, pStrName: CPointer<*>?, pfCancel: CPointer<*>?): Int = checkHresult(abiITypeChangeEvents_3(ptr, changeKind, pTInfoBefore, pStrName, pfCancel))
    fun RequestTypeChange(changeKind: Int, pTInfoBefore: CValuesRef<*>?, pStrName: CValuesRef<*>?, pfCancel: CValuesRef<*>?): Int = memScoped { RequestTypeChange(changeKind, pTInfoBefore?.getPointer(this), pStrName?.getPointer(this), pfCancel?.getPointer(this)) }
    fun AfterTypeChange(changeKind: Int, pTInfoAfter: CPointer<*>?, pStrName: CPointer<*>?): Int = checkHresult(abiITypeChangeEvents_4(ptr, changeKind, pTInfoAfter, pStrName))
    fun AfterTypeChange(changeKind: Int, pTInfoAfter: CValuesRef<*>?, pStrName: CValuesRef<*>?): Int = memScoped { AfterTypeChange(changeKind, pTInfoAfter?.getPointer(this), pStrName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20410u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ITypeChangeEventsImpl {
    fun RequestTypeChange(changeKind: Int, pTInfoBefore: COpaquePointer?, pStrName: COpaquePointer?, pfCancel: COpaquePointer?): Int
    fun AfterTypeChange(changeKind: Int, pTInfoAfter: COpaquePointer?, pStrName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20410u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20410u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITypeChangeEventsImpl).RequestTypeChange(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITypeChangeEventsImpl).AfterTypeChange(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITypeFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ITypeFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateFromTypeInfo(pTypeInfo: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiITypeFactory_3(ptr, pTypeInfo, riid, ppv))
    fun CreateFromTypeInfo(pTypeInfo: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateFromTypeInfo(pTypeInfo?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2eu, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ITypeFactoryImpl {
    fun CreateFromTypeInfo(pTypeInfo: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2eu, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2eu, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITypeFactoryImpl).CreateFromTypeInfo(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITypeMarshal_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiITypeMarshal_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), address(a5))

private fun abiITypeMarshal_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiITypeMarshal_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITypeMarshal(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Size(pvType: CPointer<*>?, dwDestContext: UInt, pvDestContext: CPointer<*>?, pSize: CPointer<*>?): Int = checkHresult(abiITypeMarshal_3(ptr, pvType, dwDestContext, pvDestContext, pSize))
    fun Size(pvType: CValuesRef<*>?, dwDestContext: UInt, pvDestContext: CValuesRef<*>?, pSize: CValuesRef<*>?): Int = memScoped { Size(pvType?.getPointer(this), dwDestContext, pvDestContext?.getPointer(this), pSize?.getPointer(this)) }
    fun Marshal(pvType: CPointer<*>?, dwDestContext: UInt, pvDestContext: CPointer<*>?, cbBufferLength: UInt, pBuffer: CPointer<*>?, pcbWritten: CPointer<*>?): Int = checkHresult(abiITypeMarshal_4(ptr, pvType, dwDestContext, pvDestContext, cbBufferLength, pBuffer, pcbWritten))
    fun Marshal(pvType: CValuesRef<*>?, dwDestContext: UInt, pvDestContext: CValuesRef<*>?, cbBufferLength: UInt, pBuffer: CValuesRef<*>?, pcbWritten: CValuesRef<*>?): Int = memScoped { Marshal(pvType?.getPointer(this), dwDestContext, pvDestContext?.getPointer(this), cbBufferLength, pBuffer?.getPointer(this), pcbWritten?.getPointer(this)) }
    fun Unmarshal(pvType: CPointer<*>?, dwFlags: UInt, cbBufferLength: UInt, pBuffer: CPointer<*>?, pcbRead: CPointer<*>?): Int = checkHresult(abiITypeMarshal_5(ptr, pvType, dwFlags, cbBufferLength, pBuffer, pcbRead))
    fun Unmarshal(pvType: CValuesRef<*>?, dwFlags: UInt, cbBufferLength: UInt, pBuffer: CValuesRef<*>?, pcbRead: CValuesRef<*>?): Int = memScoped { Unmarshal(pvType?.getPointer(this), dwFlags, cbBufferLength, pBuffer?.getPointer(this), pcbRead?.getPointer(this)) }
    fun Free(pvType: CPointer<*>?): Int = checkHresult(abiITypeMarshal_6(ptr, pvType))
    fun Free(pvType: CValuesRef<*>?): Int = memScoped { Free(pvType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2du, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface ITypeMarshalImpl {
    fun Size(pvType: COpaquePointer?, dwDestContext: UInt, pvDestContext: COpaquePointer?, pSize: COpaquePointer?): Int
    fun Marshal(pvType: COpaquePointer?, dwDestContext: UInt, pvDestContext: COpaquePointer?, cbBufferLength: UInt, pBuffer: COpaquePointer?, pcbWritten: COpaquePointer?): Int
    fun Unmarshal(pvType: COpaquePointer?, dwFlags: UInt, cbBufferLength: UInt, pBuffer: COpaquePointer?, pcbRead: COpaquePointer?): Int
    fun Free(pvType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2du, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2du, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ITypeMarshalImpl).Size(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ITypeMarshalImpl).Marshal(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as ITypeMarshalImpl).Unmarshal(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITypeMarshalImpl).Free(a0) } },
            ))
        }
    }
}

private fun abiIVBFormat_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UShort, a4: Int, a5: Short, a6: UShort, a7: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), a4, a5.toInt(), a6.toInt(), address(a7))

open class IVBFormat(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Format(vData: CPointer<*>?, bstrFormat: CPointer<*>?, lpBuffer: CPointer<*>?, cb: UShort, lcid: Int, sFirstDayOfWeek: Short, sFirstWeekOfYear: UShort, rcb: CPointer<*>?): Int = checkHresult(abiIVBFormat_3(ptr, vData, bstrFormat, lpBuffer, cb, lcid, sFirstDayOfWeek, sFirstWeekOfYear, rcb))
    fun Format(vData: CValuesRef<*>?, bstrFormat: CValuesRef<*>?, lpBuffer: CValuesRef<*>?, cb: UShort, lcid: Int, sFirstDayOfWeek: Short, sFirstWeekOfYear: UShort, rcb: CValuesRef<*>?): Int = memScoped { Format(vData?.getPointer(this), bstrFormat?.getPointer(this), lpBuffer?.getPointer(this), cb, lcid, sFirstDayOfWeek, sFirstWeekOfYear, rcb?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9849fd60u, 0x3768u, 0x101bu, 0x8d72ae6164ffe3cfuL)
    }
}

interface IVBFormatImpl {
    fun Format(vData: COpaquePointer?, bstrFormat: COpaquePointer?, lpBuffer: COpaquePointer?, cb: UShort, lcid: Int, sFirstDayOfWeek: Short, sFirstWeekOfYear: UShort, rcb: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9849fd60u, 0x3768u, 0x101bu, 0x8d72ae6164ffe3cfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9849fd60u, 0x3768u, 0x101bu, 0x8d72ae6164ffe3cfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UShort, a4: Int, a5: Short, a6: UShort, a7: COpaquePointer? -> implemented(self) { (it as IVBFormatImpl).Format(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIVBGetControl_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

open class IVBGetControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnumControls(dwOleContF: UInt, dwWhich: UInt, ppenumUnk: CPointer<*>?): Int = checkHresult(abiIVBGetControl_3(ptr, dwOleContF, dwWhich, ppenumUnk))
    fun EnumControls(dwOleContF: UInt, dwWhich: UInt, ppenumUnk: CValuesRef<*>?): Int = memScoped { EnumControls(dwOleContF, dwWhich, ppenumUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40a050a0u, 0x3c31u, 0x101bu, 0xa82e08002b2b2337uL)
    }
}

interface IVBGetControlImpl {
    fun EnumControls(dwOleContF: UInt, dwWhich: UInt, ppenumUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40a050a0u, 0x3c31u, 0x101bu, 0xa82e08002b2b2337uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x40a050a0u, 0x3c31u, 0x101bu, 0xa82e08002b2b2337uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IVBGetControlImpl).EnumControls(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIVariantChangeType_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UShort): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt())

open class IVariantChangeType(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ChangeType(pvarDst: CPointer<*>?, pvarSrc: CPointer<*>?, lcid: UInt, vtNew: UShort): Int = checkHresult(abiIVariantChangeType_3(ptr, pvarDst, pvarSrc, lcid, vtNew))
    fun ChangeType(pvarDst: CValuesRef<*>?, pvarSrc: CValuesRef<*>?, lcid: UInt, vtNew: UShort): Int = memScoped { ChangeType(pvarDst?.getPointer(this), pvarSrc?.getPointer(this), lcid, vtNew) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6ef9862u, 0xc720u, 0x11d0u, 0x933700a0c90dcaa9uL)
    }
}

interface IVariantChangeTypeImpl {
    fun ChangeType(pvarDst: COpaquePointer?, pvarSrc: COpaquePointer?, lcid: UInt, vtNew: UShort): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6ef9862u, 0xc720u, 0x11d0u, 0x933700a0c90dcaa9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa6ef9862u, 0xc720u, 0x11d0u, 0x933700a0c90dcaa9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UShort -> implemented(self) { (it as IVariantChangeTypeImpl).ChangeType(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIViewObject_3(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: Long, a9: ULong): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), a8, a9.toLong())

private fun abiIViewObject_4(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3), address(a4), address(a5))

private fun abiIViewObject_5(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3))

private fun abiIViewObject_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIViewObject_7(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIViewObject_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IViewObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Draw(dwDrawAspect: UInt, lindex: Int, pvAspect: CPointer<*>?, ptd: CPointer<*>?, hdcTargetDev: CPointer<*>?, hdcDraw: CPointer<*>?, lprcBounds: CPointer<*>?, lprcWBounds: CPointer<*>?, pfnContinue: Long, dwContinue: ULong): Int = checkHresult(abiIViewObject_3(ptr, dwDrawAspect, lindex, pvAspect, ptd, hdcTargetDev, hdcDraw, lprcBounds, lprcWBounds, pfnContinue, dwContinue))
    fun Draw(dwDrawAspect: UInt, lindex: Int, pvAspect: CValuesRef<*>?, ptd: CValuesRef<*>?, hdcTargetDev: CValuesRef<*>?, hdcDraw: CValuesRef<*>?, lprcBounds: CValuesRef<*>?, lprcWBounds: CValuesRef<*>?, pfnContinue: Long, dwContinue: ULong): Int = memScoped { Draw(dwDrawAspect, lindex, pvAspect?.getPointer(this), ptd?.getPointer(this), hdcTargetDev?.getPointer(this), hdcDraw?.getPointer(this), lprcBounds?.getPointer(this), lprcWBounds?.getPointer(this), pfnContinue, dwContinue) }
    fun GetColorSet(dwDrawAspect: UInt, lindex: Int, pvAspect: CPointer<*>?, ptd: CPointer<*>?, hicTargetDev: CPointer<*>?, ppColorSet: CPointer<*>?): Int = checkHresult(abiIViewObject_4(ptr, dwDrawAspect, lindex, pvAspect, ptd, hicTargetDev, ppColorSet))
    fun GetColorSet(dwDrawAspect: UInt, lindex: Int, pvAspect: CValuesRef<*>?, ptd: CValuesRef<*>?, hicTargetDev: CValuesRef<*>?, ppColorSet: CValuesRef<*>?): Int = memScoped { GetColorSet(dwDrawAspect, lindex, pvAspect?.getPointer(this), ptd?.getPointer(this), hicTargetDev?.getPointer(this), ppColorSet?.getPointer(this)) }
    fun Freeze(dwDrawAspect: UInt, lindex: Int, pvAspect: CPointer<*>?, pdwFreeze: CPointer<*>?): Int = checkHresult(abiIViewObject_5(ptr, dwDrawAspect, lindex, pvAspect, pdwFreeze))
    fun Freeze(dwDrawAspect: UInt, lindex: Int, pvAspect: CValuesRef<*>?, pdwFreeze: CValuesRef<*>?): Int = memScoped { Freeze(dwDrawAspect, lindex, pvAspect?.getPointer(this), pdwFreeze?.getPointer(this)) }
    fun Unfreeze(dwFreeze: UInt): Int = checkHresult(abiIViewObject_6(ptr, dwFreeze))
    fun SetAdvise(aspects: UInt, advf: UInt, pAdvSink: CPointer<*>?): Int = checkHresult(abiIViewObject_7(ptr, aspects, advf, pAdvSink))
    fun SetAdvise(aspects: UInt, advf: UInt, pAdvSink: CValuesRef<*>?): Int = memScoped { SetAdvise(aspects, advf, pAdvSink?.getPointer(this)) }
    fun GetAdvise(pAspects: CPointer<*>?, pAdvf: CPointer<*>?, ppAdvSink: CPointer<*>?): Int = checkHresult(abiIViewObject_8(ptr, pAspects, pAdvf, ppAdvSink))
    fun GetAdvise(pAspects: CValuesRef<*>?, pAdvf: CValuesRef<*>?, ppAdvSink: CValuesRef<*>?): Int = memScoped { GetAdvise(pAspects?.getPointer(this), pAdvf?.getPointer(this), ppAdvSink?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10du, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IViewObjectImpl {
    fun Draw(dwDrawAspect: UInt, lindex: Int, pvAspect: COpaquePointer?, ptd: COpaquePointer?, hdcTargetDev: COpaquePointer?, hdcDraw: COpaquePointer?, lprcBounds: COpaquePointer?, lprcWBounds: COpaquePointer?, pfnContinue: Long, dwContinue: ULong): Int
    fun GetColorSet(dwDrawAspect: UInt, lindex: Int, pvAspect: COpaquePointer?, ptd: COpaquePointer?, hicTargetDev: COpaquePointer?, ppColorSet: COpaquePointer?): Int
    fun Freeze(dwDrawAspect: UInt, lindex: Int, pvAspect: COpaquePointer?, pdwFreeze: COpaquePointer?): Int
    fun Unfreeze(dwFreeze: UInt): Int
    fun SetAdvise(aspects: UInt, advf: UInt, pAdvSink: COpaquePointer?): Int
    fun GetAdvise(pAspects: COpaquePointer?, pAdvf: COpaquePointer?, ppAdvSink: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10du, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x10du, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: Long, a9: ULong -> implemented(self) { (it as IViewObjectImpl).Draw(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IViewObjectImpl).GetColorSet(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IViewObjectImpl).Freeze(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IViewObjectImpl).Unfreeze(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IViewObjectImpl).SetAdvise(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IViewObjectImpl).GetAdvise(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIViewObject2_9(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3))

open class IViewObject2(ptr: COpaquePointer) : IViewObject(ptr) {
    fun GetExtent(dwDrawAspect: UInt, lindex: Int, ptd: CPointer<*>?, lpsizel: CPointer<*>?): Int = checkHresult(abiIViewObject2_9(ptr, dwDrawAspect, lindex, ptd, lpsizel))
    fun GetExtent(dwDrawAspect: UInt, lindex: Int, ptd: CValuesRef<*>?, lpsizel: CValuesRef<*>?): Int = memScoped { GetExtent(dwDrawAspect, lindex, ptd?.getPointer(this), lpsizel?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x127u, 0x0u, 0x0u, 0xc000000000000046uL)
    }
}

interface IViewObject2Impl : IViewObjectImpl {
    fun GetExtent(dwDrawAspect: UInt, lindex: Int, ptd: COpaquePointer?, lpsizel: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x127u, 0x0u, 0x0u, 0xc000000000000046uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x127u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x10du, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: Long, a9: ULong -> implemented(self) { (it as IViewObject2Impl).Draw(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IViewObject2Impl).GetColorSet(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IViewObject2Impl).Freeze(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IViewObject2Impl).Unfreeze(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IViewObject2Impl).SetAdvise(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IViewObject2Impl).GetAdvise(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IViewObject2Impl).GetExtent(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIViewObjectEx_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIViewObjectEx_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIViewObjectEx_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CValue<platform.windows.POINT>, a3: Int, a4: CPointer<*>?): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), byValue(a2.getPointer(this), sizeOf<platform.windows.POINT>()), a3, address(a4)) }

private fun abiIViewObjectEx_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3, address(a4))

private fun abiIViewObjectEx_14(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2), address(a3), address(a4), address(a5))

open class IViewObjectEx(ptr: COpaquePointer) : IViewObject2(ptr) {
    fun GetRect(dwAspect: UInt, pRect: CPointer<*>?): Int = checkHresult(abiIViewObjectEx_10(ptr, dwAspect, pRect))
    fun GetRect(dwAspect: UInt, pRect: CValuesRef<*>?): Int = memScoped { GetRect(dwAspect, pRect?.getPointer(this)) }
    fun GetViewStatus(pdwStatus: CPointer<*>?): Int = checkHresult(abiIViewObjectEx_11(ptr, pdwStatus))
    fun GetViewStatus(pdwStatus: CValuesRef<*>?): Int = memScoped { GetViewStatus(pdwStatus?.getPointer(this)) }
    fun QueryHitPoint(dwAspect: UInt, pRectBounds: CPointer<*>?, ptlLoc: CValue<platform.windows.POINT>, lCloseHint: Int, pHitResult: CPointer<*>?): Int = checkHresult(abiIViewObjectEx_12(ptr, dwAspect, pRectBounds, ptlLoc, lCloseHint, pHitResult))
    fun QueryHitPoint(dwAspect: UInt, pRectBounds: CValuesRef<*>?, ptlLoc: CValue<platform.windows.POINT>, lCloseHint: Int, pHitResult: CValuesRef<*>?): Int = memScoped { QueryHitPoint(dwAspect, pRectBounds?.getPointer(this), ptlLoc, lCloseHint, pHitResult?.getPointer(this)) }
    fun QueryHitRect(dwAspect: UInt, pRectBounds: CPointer<*>?, pRectLoc: CPointer<*>?, lCloseHint: Int, pHitResult: CPointer<*>?): Int = checkHresult(abiIViewObjectEx_13(ptr, dwAspect, pRectBounds, pRectLoc, lCloseHint, pHitResult))
    fun QueryHitRect(dwAspect: UInt, pRectBounds: CValuesRef<*>?, pRectLoc: CValuesRef<*>?, lCloseHint: Int, pHitResult: CValuesRef<*>?): Int = memScoped { QueryHitRect(dwAspect, pRectBounds?.getPointer(this), pRectLoc?.getPointer(this), lCloseHint, pHitResult?.getPointer(this)) }
    fun GetNaturalExtent(dwAspect: UInt, lindex: Int, ptd: CPointer<*>?, hicTargetDev: CPointer<*>?, pExtentInfo: CPointer<*>?, pSizel: CPointer<*>?): Int = checkHresult(abiIViewObjectEx_14(ptr, dwAspect, lindex, ptd, hicTargetDev, pExtentInfo, pSizel))
    fun GetNaturalExtent(dwAspect: UInt, lindex: Int, ptd: CValuesRef<*>?, hicTargetDev: CValuesRef<*>?, pExtentInfo: CValuesRef<*>?, pSizel: CValuesRef<*>?): Int = memScoped { GetNaturalExtent(dwAspect, lindex, ptd?.getPointer(this), hicTargetDev?.getPointer(this), pExtentInfo?.getPointer(this), pSizel?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3af24292u, 0xc96u, 0x11ceu, 0xa0cf00aa00600ab8uL)
    }
}

interface IViewObjectExImpl : IViewObject2Impl {
    fun GetRect(dwAspect: UInt, pRect: COpaquePointer?): Int
    fun GetViewStatus(pdwStatus: COpaquePointer?): Int
    fun QueryHitRect(dwAspect: UInt, pRectBounds: COpaquePointer?, pRectLoc: COpaquePointer?, lCloseHint: Int, pHitResult: COpaquePointer?): Int
    fun GetNaturalExtent(dwAspect: UInt, lindex: Int, ptd: COpaquePointer?, hicTargetDev: COpaquePointer?, pExtentInfo: COpaquePointer?, pSizel: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3af24292u, 0xc96u, 0x11ceu, 0xa0cf00aa00600ab8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3af24292u, 0xc96u, 0x11ceu, 0xa0cf00aa00600ab8uL), guidOf(0x127u, 0x0u, 0x0u, 0xc000000000000046uL), guidOf(0x10du, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: Long, a9: ULong -> implemented(self) { (it as IViewObjectExImpl).Draw(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IViewObjectExImpl).GetColorSet(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IViewObjectExImpl).Freeze(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IViewObjectExImpl).Unfreeze(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IViewObjectExImpl).SetAdvise(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IViewObjectExImpl).GetAdvise(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IViewObjectExImpl).GetExtent(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IViewObjectExImpl).GetRect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IViewObjectExImpl).GetViewStatus(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IViewObjectExImpl).QueryHitRect(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IViewObjectExImpl).GetNaturalExtent(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIZoomEvents_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IZoomEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnZoomPercentChanged(ulZoomPercent: UInt): Int = checkHresult(abiIZoomEvents_3(ptr, ulZoomPercent))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41b68150u, 0x904cu, 0x4e17u, 0xa0baa438182e359duL)
    }
}

interface IZoomEventsImpl {
    fun OnZoomPercentChanged(ulZoomPercent: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41b68150u, 0x904cu, 0x4e17u, 0xa0baa438182e359duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x41b68150u, 0x904cu, 0x4e17u, 0xa0baa438182e359duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IZoomEventsImpl).OnZoomPercentChanged(a0) } },
            ))
        }
    }
}

typealias KEYMODIFIERS = UInt

const val KEYMOD_SHIFT: UInt = 0x1u

const val KEYMOD_CONTROL: UInt = 0x2u

const val KEYMOD_ALT: UInt = 0x4u

typealias LIBFLAGS = Int

const val LIBFLAG_FRESTRICTED: Int = 1

const val LIBFLAG_FCONTROL: Int = 2

const val LIBFLAG_FHIDDEN: Int = 4

const val LIBFLAG_FHASDISKIMAGE: Int = 8

class LICINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var cbLicInfo: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var fRuntimeKeyAvail: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var fLicVerified: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias LOAD_PICTURE_FLAGS = UInt

const val LP_DEFAULT: UInt = 0x0u

const val LP_MONOCHROME: UInt = 0x1u

const val LP_VGACOLOR: UInt = 0x2u

const val LP_COLOR: UInt = 0x4u

typealias MEDIAPLAYBACK_STATE = Int

const val MEDIAPLAYBACK_RESUME: Int = 0

const val MEDIAPLAYBACK_PAUSE: Int = 1

const val MEDIAPLAYBACK_PAUSE_AND_SUSPEND: Int = 2

const val MEDIAPLAYBACK_RESUME_FROM_SUSPEND: Int = 3

class METHODDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var szName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ppdata: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dispid: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var iMeth: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cc: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var cArgs: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var wFlags: UShort
        get() = memberAt<UShortVar>(32L).value
        set(value) {
            memberAt<UShortVar>(32L).value = value
        }
    var vtReturn: UShort
        get() = memberAt<UShortVar>(34L).value
        set(value) {
            memberAt<UShortVar>(34L).value = value
        }
}

typealias MULTICLASSINFO_FLAGS = UInt

const val MULTICLASSINFO_GETTYPEINFO: UInt = 0x1u

const val MULTICLASSINFO_GETNUMRESERVEDDISPIDS: UInt = 0x2u

const val MULTICLASSINFO_GETIIDPRIMARY: UInt = 0x4u

const val MULTICLASSINFO_GETIIDSOURCE: UInt = 0x8u

class NUMPARSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var cDig: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwInFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwOutFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cchUsed: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var nBaseShift: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var nPwr10: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

typealias NUMPARSE_FLAGS = UInt

const val NUMPRS_LEADING_WHITE: UInt = 0x1u

const val NUMPRS_TRAILING_WHITE: UInt = 0x2u

const val NUMPRS_LEADING_PLUS: UInt = 0x4u

const val NUMPRS_TRAILING_PLUS: UInt = 0x8u

const val NUMPRS_LEADING_MINUS: UInt = 0x10u

const val NUMPRS_TRAILING_MINUS: UInt = 0x20u

const val NUMPRS_HEX_OCT: UInt = 0x40u

const val NUMPRS_PARENS: UInt = 0x80u

const val NUMPRS_DECIMAL: UInt = 0x100u

const val NUMPRS_THOUSANDS: UInt = 0x200u

const val NUMPRS_CURRENCY: UInt = 0x400u

const val NUMPRS_EXPONENT: UInt = 0x800u

const val NUMPRS_USE_ALL: UInt = 0x1000u

const val NUMPRS_STD: UInt = 0x1fffu

const val NUMPRS_NEG: UInt = 0x10000u

const val NUMPRS_INEXACT: UInt = 0x20000u

class OBJECTDESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val clsid: GUID get() = memberAt(4L)
    var dwDrawAspect: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val sizel: platform.windows.SIZE get() = memberAt(24L)
    val pointl: platform.windows.POINTL get() = memberAt(32L)
    var dwStatus: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwFullUserTypeName: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwSrcOfCopy: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

typealias OBJECT_PROPERTIES_FLAGS = UInt

const val OPF_OBJECTISLINK: UInt = 0x1u

const val OPF_NOFILLDEFAULT: UInt = 0x2u

const val OPF_SHOWHELP: UInt = 0x4u

const val OPF_DISABLECONVERT: UInt = 0x8u

class OCPFIPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbStructSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var x: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var y: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var lpszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cObjects: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lplpUnk: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var cPages: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var lpPages: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lcid: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dispidInitialProperty: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
}

typealias OLECLOSE = Int

const val OLECLOSE_SAVEIFDIRTY: Int = 0

const val OLECLOSE_NOSAVE: Int = 1

const val OLECLOSE_PROMPTSAVE: Int = 2

class OLECMD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cmdID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cmdf: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias OLECMDEXECOPT = Int

const val OLECMDEXECOPT_DODEFAULT: Int = 0

const val OLECMDEXECOPT_PROMPTUSER: Int = 1

const val OLECMDEXECOPT_DONTPROMPTUSER: Int = 2

const val OLECMDEXECOPT_SHOWHELP: Int = 3

typealias OLECMDF = Int

const val OLECMDF_SUPPORTED: Int = 1

const val OLECMDF_ENABLED: Int = 2

const val OLECMDF_LATCHED: Int = 4

const val OLECMDF_NINCHED: Int = 8

const val OLECMDF_INVISIBLE: Int = 16

const val OLECMDF_DEFHIDEONCTXTMENU: Int = 32

typealias OLECMDID = Int

const val OLECMDID_OPEN: Int = 1

const val OLECMDID_NEW: Int = 2

const val OLECMDID_SAVE: Int = 3

const val OLECMDID_SAVEAS: Int = 4

const val OLECMDID_SAVECOPYAS: Int = 5

const val OLECMDID_PRINT: Int = 6

const val OLECMDID_PRINTPREVIEW: Int = 7

const val OLECMDID_PAGESETUP: Int = 8

const val OLECMDID_SPELL: Int = 9

const val OLECMDID_PROPERTIES: Int = 10

const val OLECMDID_CUT: Int = 11

const val OLECMDID_COPY: Int = 12

const val OLECMDID_PASTE: Int = 13

const val OLECMDID_PASTESPECIAL: Int = 14

const val OLECMDID_UNDO: Int = 15

const val OLECMDID_REDO: Int = 16

const val OLECMDID_SELECTALL: Int = 17

const val OLECMDID_CLEARSELECTION: Int = 18

const val OLECMDID_ZOOM: Int = 19

const val OLECMDID_GETZOOMRANGE: Int = 20

const val OLECMDID_UPDATECOMMANDS: Int = 21

const val OLECMDID_REFRESH: Int = 22

const val OLECMDID_STOP: Int = 23

const val OLECMDID_HIDETOOLBARS: Int = 24

const val OLECMDID_SETPROGRESSMAX: Int = 25

const val OLECMDID_SETPROGRESSPOS: Int = 26

const val OLECMDID_SETPROGRESSTEXT: Int = 27

const val OLECMDID_SETTITLE: Int = 28

const val OLECMDID_SETDOWNLOADSTATE: Int = 29

const val OLECMDID_STOPDOWNLOAD: Int = 30

const val OLECMDID_ONTOOLBARACTIVATED: Int = 31

const val OLECMDID_FIND: Int = 32

const val OLECMDID_DELETE: Int = 33

const val OLECMDID_HTTPEQUIV: Int = 34

const val OLECMDID_HTTPEQUIV_DONE: Int = 35

const val OLECMDID_ENABLE_INTERACTION: Int = 36

const val OLECMDID_ONUNLOAD: Int = 37

const val OLECMDID_PROPERTYBAG2: Int = 38

const val OLECMDID_PREREFRESH: Int = 39

const val OLECMDID_SHOWSCRIPTERROR: Int = 40

const val OLECMDID_SHOWMESSAGE: Int = 41

const val OLECMDID_SHOWFIND: Int = 42

const val OLECMDID_SHOWPAGESETUP: Int = 43

const val OLECMDID_SHOWPRINT: Int = 44

const val OLECMDID_CLOSE: Int = 45

const val OLECMDID_ALLOWUILESSSAVEAS: Int = 46

const val OLECMDID_DONTDOWNLOADCSS: Int = 47

const val OLECMDID_UPDATEPAGESTATUS: Int = 48

const val OLECMDID_PRINT2: Int = 49

const val OLECMDID_PRINTPREVIEW2: Int = 50

const val OLECMDID_SETPRINTTEMPLATE: Int = 51

const val OLECMDID_GETPRINTTEMPLATE: Int = 52

const val OLECMDID_PAGEACTIONBLOCKED: Int = 55

const val OLECMDID_PAGEACTIONUIQUERY: Int = 56

const val OLECMDID_FOCUSVIEWCONTROLS: Int = 57

const val OLECMDID_FOCUSVIEWCONTROLSQUERY: Int = 58

const val OLECMDID_SHOWPAGEACTIONMENU: Int = 59

const val OLECMDID_ADDTRAVELENTRY: Int = 60

const val OLECMDID_UPDATETRAVELENTRY: Int = 61

const val OLECMDID_UPDATEBACKFORWARDSTATE: Int = 62

const val OLECMDID_OPTICAL_ZOOM: Int = 63

const val OLECMDID_OPTICAL_GETZOOMRANGE: Int = 64

const val OLECMDID_WINDOWSTATECHANGED: Int = 65

const val OLECMDID_ACTIVEXINSTALLSCOPE: Int = 66

const val OLECMDID_UPDATETRAVELENTRY_DATARECOVERY: Int = 67

const val OLECMDID_SHOWTASKDLG: Int = 68

const val OLECMDID_POPSTATEEVENT: Int = 69

const val OLECMDID_VIEWPORT_MODE: Int = 70

const val OLECMDID_LAYOUT_VIEWPORT_WIDTH: Int = 71

const val OLECMDID_VISUAL_VIEWPORT_EXCLUDE_BOTTOM: Int = 72

const val OLECMDID_USER_OPTICAL_ZOOM: Int = 73

const val OLECMDID_PAGEAVAILABLE: Int = 74

const val OLECMDID_GETUSERSCALABLE: Int = 75

const val OLECMDID_UPDATE_CARET: Int = 76

const val OLECMDID_ENABLE_VISIBILITY: Int = 77

const val OLECMDID_MEDIA_PLAYBACK: Int = 78

const val OLECMDID_SETFAVICON: Int = 79

const val OLECMDID_SET_HOST_FULLSCREENMODE: Int = 80

const val OLECMDID_EXITFULLSCREEN: Int = 81

const val OLECMDID_SCROLLCOMPLETE: Int = 82

const val OLECMDID_ONBEFOREUNLOAD: Int = 83

const val OLECMDID_SHOWMESSAGE_BLOCKABLE: Int = 84

const val OLECMDID_SHOWTASKDLG_BLOCKABLE: Int = 85

typealias OLECMDID_BROWSERSTATEFLAG = Int

const val OLECMDIDF_BROWSERSTATE_EXTENSIONSOFF: Int = 1

const val OLECMDIDF_BROWSERSTATE_IESECURITY: Int = 2

const val OLECMDIDF_BROWSERSTATE_PROTECTEDMODE_OFF: Int = 4

const val OLECMDIDF_BROWSERSTATE_RESET: Int = 8

const val OLECMDIDF_BROWSERSTATE_REQUIRESACTIVEX: Int = 16

const val OLECMDIDF_BROWSERSTATE_DESKTOPHTMLDIALOG: Int = 32

const val OLECMDIDF_BROWSERSTATE_BLOCKEDVERSION: Int = 64

typealias OLECMDID_OPTICAL_ZOOMFLAG = Int

const val OLECMDIDF_OPTICAL_ZOOM_NOPERSIST: Int = 1

const val OLECMDIDF_OPTICAL_ZOOM_NOLAYOUT: Int = 16

const val OLECMDIDF_OPTICAL_ZOOM_NOTRANSIENT: Int = 32

const val OLECMDIDF_OPTICAL_ZOOM_RELOADFORNEWTAB: Int = 64

typealias OLECMDID_PAGEACTIONFLAG = Int

const val OLECMDIDF_PAGEACTION_FILEDOWNLOAD: Int = 1

const val OLECMDIDF_PAGEACTION_ACTIVEXINSTALL: Int = 2

const val OLECMDIDF_PAGEACTION_ACTIVEXTRUSTFAIL: Int = 4

const val OLECMDIDF_PAGEACTION_ACTIVEXUSERDISABLE: Int = 8

const val OLECMDIDF_PAGEACTION_ACTIVEXDISALLOW: Int = 16

const val OLECMDIDF_PAGEACTION_ACTIVEXUNSAFE: Int = 32

const val OLECMDIDF_PAGEACTION_POPUPWINDOW: Int = 64

const val OLECMDIDF_PAGEACTION_LOCALMACHINE: Int = 128

const val OLECMDIDF_PAGEACTION_MIMETEXTPLAIN: Int = 256

const val OLECMDIDF_PAGEACTION_SCRIPTNAVIGATE: Int = 512

const val OLECMDIDF_PAGEACTION_SCRIPTNAVIGATE_ACTIVEXINSTALL: Int = 512

const val OLECMDIDF_PAGEACTION_PROTLOCKDOWNLOCALMACHINE: Int = 1024

const val OLECMDIDF_PAGEACTION_PROTLOCKDOWNTRUSTED: Int = 2048

const val OLECMDIDF_PAGEACTION_PROTLOCKDOWNINTRANET: Int = 4096

const val OLECMDIDF_PAGEACTION_PROTLOCKDOWNINTERNET: Int = 8192

const val OLECMDIDF_PAGEACTION_PROTLOCKDOWNRESTRICTED: Int = 16384

const val OLECMDIDF_PAGEACTION_PROTLOCKDOWNDENY: Int = 32768

const val OLECMDIDF_PAGEACTION_POPUPALLOWED: Int = 65536

const val OLECMDIDF_PAGEACTION_SCRIPTPROMPT: Int = 131072

const val OLECMDIDF_PAGEACTION_ACTIVEXUSERAPPROVAL: Int = 262144

const val OLECMDIDF_PAGEACTION_MIXEDCONTENT: Int = 524288

const val OLECMDIDF_PAGEACTION_INVALID_CERT: Int = 1048576

const val OLECMDIDF_PAGEACTION_INTRANETZONEREQUEST: Int = 2097152

const val OLECMDIDF_PAGEACTION_XSSFILTERED: Int = 4194304

const val OLECMDIDF_PAGEACTION_SPOOFABLEIDNHOST: Int = 8388608

const val OLECMDIDF_PAGEACTION_ACTIVEX_EPM_INCOMPATIBLE: Int = 16777216

const val OLECMDIDF_PAGEACTION_SCRIPTNAVIGATE_ACTIVEXUSERAPPROVAL: Int = 33554432

const val OLECMDIDF_PAGEACTION_WPCBLOCKED: Int = 67108864

const val OLECMDIDF_PAGEACTION_WPCBLOCKED_ACTIVEX: Int = 134217728

const val OLECMDIDF_PAGEACTION_EXTENSION_COMPAT_BLOCKED: Int = 268435456

const val OLECMDIDF_PAGEACTION_NORESETACTIVEX: Int = 536870912

const val OLECMDIDF_PAGEACTION_GENERIC_STATE: Int = 1073741824

const val OLECMDIDF_PAGEACTION_RESET: Int = -2147483648

typealias OLECMDID_REFRESHFLAG = Int

const val OLECMDIDF_REFRESH_NORMAL: Int = 0

const val OLECMDIDF_REFRESH_IFEXPIRED: Int = 1

const val OLECMDIDF_REFRESH_CONTINUE: Int = 2

const val OLECMDIDF_REFRESH_COMPLETELY: Int = 3

const val OLECMDIDF_REFRESH_NO_CACHE: Int = 4

const val OLECMDIDF_REFRESH_RELOAD: Int = 5

const val OLECMDIDF_REFRESH_LEVELMASK: Int = 255

const val OLECMDIDF_REFRESH_CLEARUSERINPUT: Int = 4096

const val OLECMDIDF_REFRESH_PROMPTIFOFFLINE: Int = 8192

const val OLECMDIDF_REFRESH_THROUGHSCRIPT: Int = 16384

const val OLECMDIDF_REFRESH_SKIPBEFOREUNLOADEVENT: Int = 32768

const val OLECMDIDF_REFRESH_PAGEACTION_ACTIVEXINSTALL: Int = 65536

const val OLECMDIDF_REFRESH_PAGEACTION_FILEDOWNLOAD: Int = 131072

const val OLECMDIDF_REFRESH_PAGEACTION_LOCALMACHINE: Int = 262144

const val OLECMDIDF_REFRESH_PAGEACTION_POPUPWINDOW: Int = 524288

const val OLECMDIDF_REFRESH_PAGEACTION_PROTLOCKDOWNLOCALMACHINE: Int = 1048576

const val OLECMDIDF_REFRESH_PAGEACTION_PROTLOCKDOWNTRUSTED: Int = 2097152

const val OLECMDIDF_REFRESH_PAGEACTION_PROTLOCKDOWNINTRANET: Int = 4194304

const val OLECMDIDF_REFRESH_PAGEACTION_PROTLOCKDOWNINTERNET: Int = 8388608

const val OLECMDIDF_REFRESH_PAGEACTION_PROTLOCKDOWNRESTRICTED: Int = 16777216

const val OLECMDIDF_REFRESH_PAGEACTION_MIXEDCONTENT: Int = 33554432

const val OLECMDIDF_REFRESH_PAGEACTION_INVALID_CERT: Int = 67108864

const val OLECMDIDF_REFRESH_PAGEACTION_ALLOW_VERSION: Int = 134217728

typealias OLECMDID_VIEWPORT_MODE_FLAG = Int

const val OLECMDIDF_VIEWPORTMODE_FIXED_LAYOUT_WIDTH: Int = 1

const val OLECMDIDF_VIEWPORTMODE_EXCLUDE_VISUAL_BOTTOM: Int = 2

const val OLECMDIDF_VIEWPORTMODE_FIXED_LAYOUT_WIDTH_VALID: Int = 65536

const val OLECMDIDF_VIEWPORTMODE_EXCLUDE_VISUAL_BOTTOM_VALID: Int = 131072

typealias OLECMDID_WINDOWSTATE_FLAG = Int

const val OLECMDIDF_WINDOWSTATE_USERVISIBLE: Int = 1

const val OLECMDIDF_WINDOWSTATE_ENABLED: Int = 2

const val OLECMDIDF_WINDOWSTATE_USERVISIBLE_VALID: Int = 65536

const val OLECMDIDF_WINDOWSTATE_ENABLED_VALID: Int = 131072

class OLECMDTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cmdtextf: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cwActual: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cwBuf: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val rgwz: CPointer<UShortVar> get() = arrayMemberAt(12L)
}

typealias OLECMDTEXTF = Int

const val OLECMDTEXTF_NONE: Int = 0

const val OLECMDTEXTF_NAME: Int = 1

const val OLECMDTEXTF_STATUS: Int = 2

typealias OLECONTF = Int

const val OLECONTF_EMBEDDINGS: Int = 1

const val OLECONTF_LINKS: Int = 2

const val OLECONTF_OTHERS: Int = 4

const val OLECONTF_ONLYUSER: Int = 8

const val OLECONTF_ONLYIFRUNNING: Int = 16

typealias OLECREATE = UInt

const val OLECREATE_ZERO: UInt = 0x0u

const val OLECREATE_LEAVERUNNING: UInt = 0x1u

typealias OLEDCFLAGS = Int

const val OLEDC_NODRAW: Int = 1

const val OLEDC_PAINTBKGND: Int = 2

const val OLEDC_OFFSCREEN: Int = 4

typealias OLEGETMONIKER = Int

const val OLEGETMONIKER_ONLYIFTHERE: Int = 1

const val OLEGETMONIKER_FORCEASSIGN: Int = 2

const val OLEGETMONIKER_UNASSIGN: Int = 3

const val OLEGETMONIKER_TEMPFORUSER: Int = 4

class OLEINPLACEFRAMEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fMDIApp: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var hwndFrame: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var haccel: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cAccelEntries: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

typealias OLEIVERB = Int

const val OLEIVERB_PRIMARY: Int = 0

const val OLEIVERB_SHOW: Int = -1

const val OLEIVERB_OPEN: Int = -2

const val OLEIVERB_HIDE: Int = -3

const val OLEIVERB_UIACTIVATE: Int = -4

const val OLEIVERB_INPLACEACTIVATE: Int = -5

const val OLEIVERB_DISCARDUNDOSTATE: Int = -6

typealias OLELINKBIND = Int

const val OLELINKBIND_EVENIFCLASSDIFF: Int = 1

class OLEMENUGROUPWIDTHS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val width: CPointer<IntVar> get() = arrayMemberAt(0L)
}

typealias OLEMISC = Int

const val OLEMISC_RECOMPOSEONRESIZE: Int = 1

const val OLEMISC_ONLYICONIC: Int = 2

const val OLEMISC_INSERTNOTREPLACE: Int = 4

const val OLEMISC_STATIC: Int = 8

const val OLEMISC_CANTLINKINSIDE: Int = 16

const val OLEMISC_CANLINKBYOLE1: Int = 32

const val OLEMISC_ISLINKOBJECT: Int = 64

const val OLEMISC_INSIDEOUT: Int = 128

const val OLEMISC_ACTIVATEWHENVISIBLE: Int = 256

const val OLEMISC_RENDERINGISDEVICEINDEPENDENT: Int = 512

const val OLEMISC_INVISIBLEATRUNTIME: Int = 1024

const val OLEMISC_ALWAYSRUN: Int = 2048

const val OLEMISC_ACTSLIKEBUTTON: Int = 4096

const val OLEMISC_ACTSLIKELABEL: Int = 8192

const val OLEMISC_NOUIACTIVATE: Int = 16384

const val OLEMISC_ALIGNABLE: Int = 32768

const val OLEMISC_SIMPLEFRAME: Int = 65536

const val OLEMISC_SETCLIENTSITEFIRST: Int = 131072

const val OLEMISC_IMEMODE: Int = 262144

const val OLEMISC_IGNOREACTIVATEWHENVISIBLE: Int = 524288

const val OLEMISC_WANTSTOMENUMERGE: Int = 1048576

const val OLEMISC_SUPPORTSMULTILEVELUNDO: Int = 2097152

typealias OLERENDER = Int

const val OLERENDER_NONE: Int = 0

const val OLERENDER_DRAW: Int = 1

const val OLERENDER_FORMAT: Int = 2

const val OLERENDER_ASIS: Int = 3

class OLEUIBUSYA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpszTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hResource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var hTask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var lphWndDialog: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class OLEUIBUSYW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpszTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hResource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var hTask: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var lphWndDialog: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class OLEUICHANGEICONA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(352, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpszTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hResource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var hMetaPict: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    val clsid: GUID get() = memberAt(72L)
    val szIconExe: CPointer<ByteVar> get() = arrayMemberAt(88L)
    var cchIconExe: Int
        get() = memberAt<IntVar>(348L).value
        set(value) {
            memberAt<IntVar>(348L).value = value
        }
}

class OLEUICHANGEICONW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(616, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpszTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hResource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var hMetaPict: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    val clsid: GUID get() = memberAt(72L)
    val szIconExe: CPointer<UShortVar> get() = arrayMemberAt(88L)
    var cchIconExe: Int
        get() = memberAt<IntVar>(608L).value
        set(value) {
            memberAt<IntVar>(608L).value = value
        }
}

class OLEUICHANGESOURCEA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpszTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hResource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpOFN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    val dwReserved1: CPointer<UIntVar> get() = arrayMemberAt(72L)
    var lpOleUILinkContainer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var dwLink: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var lpszDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var nFileLength: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var lpszFrom: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var lpszTo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
}

class OLEUICHANGESOURCEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpszTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hResource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpOFN: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    val dwReserved1: CPointer<UIntVar> get() = arrayMemberAt(72L)
    var lpOleUILinkContainer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var dwLink: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var lpszDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var nFileLength: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var lpszFrom: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var lpszTo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
}

class OLEUICONVERTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpszTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hResource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val clsid: GUID get() = memberAt(64L)
    val clsidConvertDefault: GUID get() = memberAt(80L)
    val clsidActivateDefault: GUID get() = memberAt(96L)
    val clsidNew: GUID get() = memberAt(112L)
    var dvAspect: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var wFormat: UShort
        get() = memberAt<UShortVar>(132L).value
        set(value) {
            memberAt<UShortVar>(132L).value = value
        }
    var fIsLinkedObject: Int
        get() = memberAt<IntVar>(136L).value
        set(value) {
            memberAt<IntVar>(136L).value = value
        }
    var hMetaPict: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var lpszUserType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var fObjectsIconChanged: Int
        get() = memberAt<IntVar>(160L).value
        set(value) {
            memberAt<IntVar>(160L).value = value
        }
    var lpszDefLabel: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var cClsidExclude: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    var lpClsidExclude: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
}

class OLEUICONVERTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpszTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hResource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val clsid: GUID get() = memberAt(64L)
    val clsidConvertDefault: GUID get() = memberAt(80L)
    val clsidActivateDefault: GUID get() = memberAt(96L)
    val clsidNew: GUID get() = memberAt(112L)
    var dvAspect: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var wFormat: UShort
        get() = memberAt<UShortVar>(132L).value
        set(value) {
            memberAt<UShortVar>(132L).value = value
        }
    var fIsLinkedObject: Int
        get() = memberAt<IntVar>(136L).value
        set(value) {
            memberAt<IntVar>(136L).value = value
        }
    var hMetaPict: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var lpszUserType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var fObjectsIconChanged: Int
        get() = memberAt<IntVar>(160L).value
        set(value) {
            memberAt<IntVar>(160L).value = value
        }
    var lpszDefLabel: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var cClsidExclude: UInt
        get() = memberAt<UIntVar>(176L).value
        set(value) {
            memberAt<UIntVar>(176L).value = value
        }
    var lpClsidExclude: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
}

class OLEUIEDITLINKSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpszTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hResource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpOleUILinkContainer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class OLEUIEDITLINKSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpszTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hResource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpOleUILinkContainer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class OLEUIGNRLPROPSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dwReserved1: CPointer<UIntVar> get() = arrayMemberAt(8L)
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    val dwReserved2: CPointer<UIntVar> get() = arrayMemberAt(32L)
    var lpOP: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class OLEUIGNRLPROPSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dwReserved1: CPointer<UIntVar> get() = arrayMemberAt(8L)
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    val dwReserved2: CPointer<UIntVar> get() = arrayMemberAt(32L)
    var lpOP: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class OLEUIINSERTOBJECTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpszTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hResource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val clsid: GUID get() = memberAt(64L)
    var lpszFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var cchFile: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var cClsidExclude: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var lpClsidExclude: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    val iid: GUID get() = memberAt(104L)
    var oleRender: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var lpFormatEtc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var lpIOleClientSite: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var lpIStorage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var ppvObj: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var sc: Int
        get() = memberAt<IntVar>(160L).value
        set(value) {
            memberAt<IntVar>(160L).value = value
        }
    var hMetaPict: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
}

class OLEUIINSERTOBJECTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpszTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hResource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val clsid: GUID get() = memberAt(64L)
    var lpszFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var cchFile: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var cClsidExclude: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var lpClsidExclude: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    val iid: GUID get() = memberAt(104L)
    var oleRender: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var lpFormatEtc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var lpIOleClientSite: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var lpIStorage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var ppvObj: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var sc: Int
        get() = memberAt<IntVar>(160L).value
        set(value) {
            memberAt<IntVar>(160L).value = value
        }
    var hMetaPict: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
}

class OLEUILINKPROPSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dwReserved1: CPointer<UIntVar> get() = arrayMemberAt(8L)
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    val dwReserved2: CPointer<UIntVar> get() = arrayMemberAt(32L)
    var lpOP: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class OLEUILINKPROPSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dwReserved1: CPointer<UIntVar> get() = arrayMemberAt(8L)
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    val dwReserved2: CPointer<UIntVar> get() = arrayMemberAt(32L)
    var lpOP: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class OLEUIOBJECTPROPSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpPS: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwObject: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpObjInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwLink: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lpLinkInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpGP: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpVP: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpLP: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class OLEUIOBJECTPROPSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpPS: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwObject: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpObjInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwLink: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lpLinkInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpGP: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpVP: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpLP: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class OLEUIPASTEENTRYA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val fmtetc: windows.win32.system.com.FORMATETC get() = memberAt(0L)
    var lpstrFormatName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpstrResultText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwScratchSpace: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
}

class OLEUIPASTEENTRYW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val fmtetc: windows.win32.system.com.FORMATETC get() = memberAt(0L)
    var lpstrFormatName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpstrResultText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwScratchSpace: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
}

typealias OLEUIPASTEFLAG = Int

const val OLEUIPASTE_ENABLEICON: Int = 2048

const val OLEUIPASTE_PASTEONLY: Int = 0

const val OLEUIPASTE_PASTE: Int = 512

const val OLEUIPASTE_LINKANYTYPE: Int = 1024

const val OLEUIPASTE_LINKTYPE1: Int = 1

const val OLEUIPASTE_LINKTYPE2: Int = 2

const val OLEUIPASTE_LINKTYPE3: Int = 4

const val OLEUIPASTE_LINKTYPE4: Int = 8

const val OLEUIPASTE_LINKTYPE5: Int = 16

const val OLEUIPASTE_LINKTYPE6: Int = 32

const val OLEUIPASTE_LINKTYPE7: Int = 64

const val OLEUIPASTE_LINKTYPE8: Int = 128

class OLEUIPASTESPECIALA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpszTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hResource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpSrcDataObj: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var arrPasteEntries: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var cPasteEntries: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
    var arrLinkTypes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var cLinkTypes: Int
        get() = memberAt<IntVar>(96L).value
        set(value) {
            memberAt<IntVar>(96L).value = value
        }
    var cClsidExclude: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var lpClsidExclude: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var nSelectedIndex: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
    var fLink: Int
        get() = memberAt<IntVar>(116L).value
        set(value) {
            memberAt<IntVar>(116L).value = value
        }
    var hMetaPict: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    val sizel: platform.windows.SIZE get() = memberAt(128L)
}

class OLEUIPASTESPECIALW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var hWndOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszCaption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var hInstance: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpszTemplate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var hResource: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpSrcDataObj: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var arrPasteEntries: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var cPasteEntries: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
    var arrLinkTypes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var cLinkTypes: Int
        get() = memberAt<IntVar>(96L).value
        set(value) {
            memberAt<IntVar>(96L).value = value
        }
    var cClsidExclude: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var lpClsidExclude: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var nSelectedIndex: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
    var fLink: Int
        get() = memberAt<IntVar>(116L).value
        set(value) {
            memberAt<IntVar>(116L).value = value
        }
    var hMetaPict: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    val sizel: platform.windows.SIZE get() = memberAt(128L)
}

class OLEUIVIEWPROPSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dwReserved1: CPointer<UIntVar> get() = arrayMemberAt(8L)
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    val dwReserved2: CPointer<UIntVar> get() = arrayMemberAt(32L)
    var lpOP: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var nScaleMin: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var nScaleMax: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
}

class OLEUIVIEWPROPSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val dwReserved1: CPointer<UIntVar> get() = arrayMemberAt(8L)
    var lpfnHook: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lCustData: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    val dwReserved2: CPointer<UIntVar> get() = arrayMemberAt(32L)
    var lpOP: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var nScaleMin: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var nScaleMax: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
}

typealias OLEUPDATE = Int

const val OLEUPDATE_ALWAYS: Int = 1

const val OLEUPDATE_ONCALL: Int = 3

class OLEVERB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var lVerb: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var lpszVerbName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var fuFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var grfAttribs: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias OLEVERBATTRIB = Int

const val OLEVERBATTRIB_NEVERDIRTIES: Int = 1

const val OLEVERBATTRIB_ONCONTAINERMENU: Int = 2

typealias OLEWHICHMK = Int

const val OLEWHICHMK_CONTAINER: Int = 1

const val OLEWHICHMK_OBJREL: Int = 2

const val OLEWHICHMK_OBJFULL: Int = 3

typealias OLE_HANDLE = UInt

typealias OLE_TRISTATE = Int

const val triUnchecked: Int = 0

const val triChecked: Int = 1

const val triGray: Int = 2

typealias PAGEACTION_UI = Int

const val PAGEACTION_UI_DEFAULT: Int = 0

const val PAGEACTION_UI_MODAL: Int = 1

const val PAGEACTION_UI_MODELESS: Int = 2

const val PAGEACTION_UI_SILENT: Int = 3

class PAGERANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var nFromPage: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var nToPage: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class PAGESET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fOddPages: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var fEvenPages: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var cPageRange: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val rgPages: CPointer<PAGERANGE> get() = arrayMemberAt(16L)
}

class PARAMDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var szName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var vt: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
}

class PARAMDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pparamdescex: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var wParamFlags: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
}

class PARAMDESCEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cBytes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val varDefaultValue: windows.win32.system.variant.VARIANT get() = memberAt(8L)
}

typealias PARAMFLAGS = UShort

const val PARAMFLAG_NONE: UShort = 0u

const val PARAMFLAG_FIN: UShort = 1u

const val PARAMFLAG_FOUT: UShort = 2u

const val PARAMFLAG_FLCID: UShort = 4u

const val PARAMFLAG_FRETVAL: UShort = 8u

const val PARAMFLAG_FOPT: UShort = 16u

const val PARAMFLAG_FHASDEFAULT: UShort = 32u

const val PARAMFLAG_FHASCUSTDATA: UShort = 64u

typealias PASTE_SPECIAL_FLAGS = UInt

const val PSF_SHOWHELP: UInt = 0x1u

const val PSF_SELECTPASTE: UInt = 0x2u

const val PSF_SELECTPASTELINK: UInt = 0x4u

const val PSF_CHECKDISPLAYASICON: UInt = 0x8u

const val PSF_DISABLEDISPLAYASICON: UInt = 0x10u

const val PSF_HIDECHANGEICON: UInt = 0x20u

const val PSF_STAYONCLIPBOARDCHANGE: UInt = 0x40u

const val PSF_NOREFRESHDATAOBJECT: UInt = 0x80u

class PICTDESC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        class _bmp_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var hbitmap: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var hpal: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        class _wmf_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var hmeta: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var xExt: Int
                get() = memberAt<IntVar>(8L).value
                set(value) {
                    memberAt<IntVar>(8L).value = value
                }
            var yExt: Int
                get() = memberAt<IntVar>(12L).value
                set(value) {
                    memberAt<IntVar>(12L).value = value
                }
        }

        class _icon_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var hicon: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
        }

        class _emf_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var hemf: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
        }

        val bmp: _bmp_e__Struct get() = memberAt(0L)
        val wmf: _wmf_e__Struct get() = memberAt(0L)
        val icon: _icon_e__Struct get() = memberAt(0L)
        val emf: _emf_e__Struct get() = memberAt(0L)
    }

    var cbSizeofstruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var picType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias PICTUREATTRIBUTES = Int

const val PICTURE_SCALABLE: Int = 1

const val PICTURE_TRANSPARENT: Int = 2

typealias PICTYPE = Short

const val PICTYPE_UNINITIALIZED: Short = -1

const val PICTYPE_NONE: Short = 0

const val PICTYPE_BITMAP: Short = 1

const val PICTYPE_METAFILE: Short = 2

const val PICTYPE_ICON: Short = 3

const val PICTYPE_ENHMETAFILE: Short = 4

typealias POINTERINACTIVE = Int

const val POINTERINACTIVE_ACTIVATEONENTRY: Int = 1

const val POINTERINACTIVE_DEACTIVATEONLEAVE: Int = 2

const val POINTERINACTIVE_ACTIVATEONDRAG: Int = 4

class POINTF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var x: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var y: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

typealias PRINTFLAG = Int

const val PRINTFLAG_MAYBOTHERUSER: Int = 1

const val PRINTFLAG_PROMPTUSER: Int = 2

const val PRINTFLAG_USERMAYCHANGEPRINTER: Int = 4

const val PRINTFLAG_RECOMPOSETODEVICE: Int = 8

const val PRINTFLAG_DONTACTUALLYPRINT: Int = 16

const val PRINTFLAG_FORCEPROPERTIES: Int = 32

const val PRINTFLAG_PRINTTOFILE: Int = 64

typealias PROPBAG2_TYPE = Int

const val PROPBAG2_TYPE_UNDEFINED: Int = 0

const val PROPBAG2_TYPE_DATA: Int = 1

const val PROPBAG2_TYPE_URL: Int = 2

const val PROPBAG2_TYPE_OBJECT: Int = 3

const val PROPBAG2_TYPE_STREAM: Int = 4

const val PROPBAG2_TYPE_STORAGE: Int = 5

const val PROPBAG2_TYPE_MONIKER: Int = 6

class PROPPAGEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val size: platform.windows.SIZE get() = memberAt(16L)
    var pszDocString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszHelpFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwHelpContext: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

typealias PROPPAGESTATUS = Int

const val PROPPAGESTATUS_DIRTY: Int = 1

const val PROPPAGESTATUS_VALIDATE: Int = 2

const val PROPPAGESTATUS_CLEAN: Int = 4

class QACONTAINER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pClientSite: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pAdviseSink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pPropertyNotifySink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pUnkEventSink: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwAmbientFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var colorFore: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var colorBack: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pFont: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pUndoMgr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var dwAppearance: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var lcid: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var hpal: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pBindHost: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pOleControlSite: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var pServiceProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

typealias QACONTAINERFLAGS = Int

const val QACONTAINER_SHOWHATCHING: Int = 1

const val QACONTAINER_SHOWGRABHANDLES: Int = 2

const val QACONTAINER_USERMODE: Int = 4

const val QACONTAINER_DISPLAYASDEFAULT: Int = 8

const val QACONTAINER_UIDEAD: Int = 16

const val QACONTAINER_AUTOCLIP: Int = 32

const val QACONTAINER_MESSAGEREFLECT: Int = 64

const val QACONTAINER_SUPPORTSMNEMONICS: Int = 128

class QACONTROL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMiscStatus: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwViewStatus: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwEventCookie: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwPropNotifyCookie: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwPointerActivationPolicy: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias READYSTATE = Int

const val READYSTATE_UNINITIALIZED: Int = 0

const val READYSTATE_LOADING: Int = 1

const val READYSTATE_LOADED: Int = 2

const val READYSTATE_INTERACTIVE: Int = 3

const val READYSTATE_COMPLETE: Int = 4

typealias REGKIND = Int

const val REGKIND_DEFAULT: Int = 0

const val REGKIND_REGISTER: Int = 1

const val REGKIND_NONE: Int = 2

class SAFEARRAYUNION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _u_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 8)

        val BstrStr: SAFEARR_BSTR get() = memberAt(0L)
        val UnknownStr: SAFEARR_UNKNOWN get() = memberAt(0L)
        val DispatchStr: SAFEARR_DISPATCH get() = memberAt(0L)
        val VariantStr: SAFEARR_VARIANT get() = memberAt(0L)
        val RecordStr: SAFEARR_BRECORD get() = memberAt(0L)
        val HaveIidStr: SAFEARR_HAVEIID get() = memberAt(0L)
        val ByteStr: windows.win32.system.com.BYTE_SIZEDARR get() = memberAt(0L)
        val WordStr: windows.win32.system.com.WORD_SIZEDARR get() = memberAt(0L)
        val LongStr: windows.win32.system.com.DWORD_SIZEDARR get() = memberAt(0L)
        val HyperStr: windows.win32.system.com.HYPER_SIZEDARR get() = memberAt(0L)
    }

    var sfType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val u: _u_e__Struct get() = memberAt(8L)
}

class SAFEARR_BRECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var aRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SAFEARR_BSTR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var aBstr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SAFEARR_DISPATCH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var apDispatch: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SAFEARR_HAVEIID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var apUnknown: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val iid: GUID get() = memberAt(16L)
}

class SAFEARR_UNKNOWN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var apUnknown: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SAFEARR_VARIANT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var aVariant: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias SF_TYPE = Int

const val SF_ERROR: Int = 10

const val SF_I1: Int = 16

const val SF_I2: Int = 2

const val SF_I4: Int = 3

const val SF_I8: Int = 20

const val SF_BSTR: Int = 8

const val SF_UNKNOWN: Int = 13

const val SF_DISPATCH: Int = 9

const val SF_VARIANT: Int = 12

const val SF_RECORD: Int = 36

const val SF_HAVEIID: Int = 32781

typealias TYPEFLAGS = Int

const val TYPEFLAG_FAPPOBJECT: Int = 1

const val TYPEFLAG_FCANCREATE: Int = 2

const val TYPEFLAG_FLICENSED: Int = 4

const val TYPEFLAG_FPREDECLID: Int = 8

const val TYPEFLAG_FHIDDEN: Int = 16

const val TYPEFLAG_FCONTROL: Int = 32

const val TYPEFLAG_FDUAL: Int = 64

const val TYPEFLAG_FNONEXTENSIBLE: Int = 128

const val TYPEFLAG_FOLEAUTOMATION: Int = 256

const val TYPEFLAG_FRESTRICTED: Int = 512

const val TYPEFLAG_FAGGREGATABLE: Int = 1024

const val TYPEFLAG_FREPLACEABLE: Int = 2048

const val TYPEFLAG_FDISPATCHABLE: Int = 4096

const val TYPEFLAG_FREVERSEBIND: Int = 8192

const val TYPEFLAG_FPROXY: Int = 16384

typealias UASFLAGS = Int

const val UAS_NORMAL: Int = 0

const val UAS_BLOCKED: Int = 1

const val UAS_NOPARENTENABLE: Int = 2

const val UAS_MASK: Int = 3

class UDATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 2)

    val st: platform.windows.SYSTEMTIME get() = memberAt(0L)
    var wDayOfYear: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
}

typealias UI_CONVERT_FLAGS = UInt

const val CF_SHOWHELPBUTTON: UInt = 0x1u

const val CF_SETCONVERTDEFAULT: UInt = 0x2u

const val CF_SETACTIVATEDEFAULT: UInt = 0x4u

const val CF_SELECTCONVERTTO: UInt = 0x8u

const val CF_SELECTACTIVATEAS: UInt = 0x10u

const val CF_DISABLEDISPLAYASICON: UInt = 0x20u

const val CF_DISABLEACTIVATEAS: UInt = 0x40u

const val CF_HIDECHANGEICON: UInt = 0x80u

const val CF_CONVERTONLY: UInt = 0x100u

typealias UPDFCACHE_FLAGS = UInt

const val UPDFCACHE_ALL: UInt = 0x7fffffffu

const val UPDFCACHE_ALLBUTNODATACACHE: UInt = 0x7ffffffeu

const val UPDFCACHE_NORMALCACHE: UInt = 0x8u

const val UPDFCACHE_IFBLANK: UInt = 0x10u

const val UPDFCACHE_ONLYIFBLANK: UInt = 0x80000000u

const val UPDFCACHE_NODATACACHE: UInt = 0x1u

const val UPDFCACHE_ONSAVECACHE: UInt = 0x2u

const val UPDFCACHE_ONSTOPCACHE: UInt = 0x4u

const val UPDFCACHE_IFBLANKORONSAVECACHE: UInt = 0x12u

typealias USERCLASSTYPE = Int

const val USERCLASSTYPE_FULL: Int = 1

const val USERCLASSTYPE_SHORT: Int = 2

const val USERCLASSTYPE_APPNAME: Int = 3

typealias VARCMP = UInt

const val VARCMP_LT: UInt = 0x0u

const val VARCMP_EQ: UInt = 0x1u

const val VARCMP_GT: UInt = 0x2u

const val VARCMP_NULL: UInt = 0x3u

typealias VARFORMAT_FIRST_DAY = Int

const val VARFORMAT_FIRST_DAY_SYSTEMDEFAULT: Int = 0

const val VARFORMAT_FIRST_DAY_MONDAY: Int = 1

const val VARFORMAT_FIRST_DAY_TUESDAY: Int = 2

const val VARFORMAT_FIRST_DAY_WEDNESDAY: Int = 3

const val VARFORMAT_FIRST_DAY_THURSDAY: Int = 4

const val VARFORMAT_FIRST_DAY_FRIDAY: Int = 5

const val VARFORMAT_FIRST_DAY_SATURDAY: Int = 6

const val VARFORMAT_FIRST_DAY_SUNDAY: Int = 7

typealias VARFORMAT_FIRST_WEEK = Int

const val VARFORMAT_FIRST_WEEK_SYSTEMDEFAULT: Int = 0

const val VARFORMAT_FIRST_WEEK_CONTAINS_JANUARY_FIRST: Int = 1

const val VARFORMAT_FIRST_WEEK_LARGER_HALF_IN_CURRENT_YEAR: Int = 2

const val VARFORMAT_FIRST_WEEK_HAS_SEVEN_DAYS: Int = 3

typealias VARFORMAT_GROUP = Int

const val VARFORMAT_GROUP_SYSTEMDEFAULT: Int = -2

const val VARFORMAT_GROUP_THOUSANDS: Int = -1

const val VARFORMAT_GROUP_NOTTHOUSANDS: Int = 0

typealias VARFORMAT_LEADING_DIGIT = Int

const val VARFORMAT_LEADING_DIGIT_SYSTEMDEFAULT: Int = -2

const val VARFORMAT_LEADING_DIGIT_INCLUDED: Int = -1

const val VARFORMAT_LEADING_DIGIT_NOTINCLUDED: Int = 0

typealias VARFORMAT_NAMED_FORMAT = Int

const val VARFORMAT_NAMED_FORMAT_GENERALDATE: Int = 0

const val VARFORMAT_NAMED_FORMAT_LONGDATE: Int = 1

const val VARFORMAT_NAMED_FORMAT_SHORTDATE: Int = 2

const val VARFORMAT_NAMED_FORMAT_LONGTIME: Int = 3

const val VARFORMAT_NAMED_FORMAT_SHORTTIME: Int = 4

typealias VARFORMAT_PARENTHESES = Int

const val VARFORMAT_PARENTHESES_SYSTEMDEFAULT: Int = -2

const val VARFORMAT_PARENTHESES_USED: Int = -1

const val VARFORMAT_PARENTHESES_NOTUSED: Int = 0

typealias VIEWSTATUS = Int

const val VIEWSTATUS_OPAQUE: Int = 1

const val VIEWSTATUS_SOLIDBKGND: Int = 2

const val VIEWSTATUS_DVASPECTOPAQUE: Int = 4

const val VIEWSTATUS_DVASPECTTRANSPARENT: Int = 8

const val VIEWSTATUS_SURFACE: Int = 16

const val VIEWSTATUS_3DSURFACE: Int = 32

typealias VIEW_OBJECT_PROPERTIES_FLAGS = UInt

const val VPF_SELECTRELATIVE: UInt = 0x1u

const val VPF_DISABLERELATIVE: UInt = 0x2u

const val VPF_DISABLESCALE: UInt = 0x4u

typealias WPCSETTING = Int

const val WPCSETTING_LOGGING_ENABLED: Int = 1

const val WPCSETTING_FILEDOWNLOAD_BLOCKED: Int = 2

typealias XFORMCOORDS = Int

const val XFORMCOORDS_POSITION: Int = 1

const val XFORMCOORDS_SIZE: Int = 2

const val XFORMCOORDS_HIMETRICTOCONTAINER: Int = 4

const val XFORMCOORDS_CONTAINERTOHIMETRIC: Int = 8

const val XFORMCOORDS_EVENTCOMPAT: Int = 16

class _wireBRECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var fFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var clSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pRecInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class _wireSAFEARRAY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cDims: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var fFeatures: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var cbElements: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cLocks: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val uArrayStructs: SAFEARRAYUNION get() = memberAt(16L)
    val rgsabound: CPointer<windows.win32.system.com.SAFEARRAYBOUND> get() = arrayMemberAt(56L)
}

class _wireVARIANT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var llVal: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
        var lVal: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var bVal: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var iVal: Short
            get() = memberAt<ShortVar>(0L).value
            set(value) {
                memberAt<ShortVar>(0L).value = value
            }
        var fltVal: Float
            get() = memberAt<FloatVar>(0L).value
            set(value) {
                memberAt<FloatVar>(0L).value = value
            }
        var dblVal: Double
            get() = memberAt<DoubleVar>(0L).value
            set(value) {
                memberAt<DoubleVar>(0L).value = value
            }
        var boolVal: Short
            get() = memberAt<ShortVar>(0L).value
            set(value) {
                memberAt<ShortVar>(0L).value = value
            }
        var scode: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        val cyVal: windows.win32.system.com.CY get() = memberAt(0L)
        var date: Double
            get() = memberAt<DoubleVar>(0L).value
            set(value) {
                memberAt<DoubleVar>(0L).value = value
            }
        var bstrVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var punkVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pdispVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var parray: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var brecVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pbVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var piVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var plVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pllVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pfltVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pdblVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pboolVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pscode: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pcyVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pdate: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pbstrVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ppunkVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ppdispVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pparray: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pvarVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var cVal: Byte
            get() = memberAt<ByteVar>(0L).value
            set(value) {
                memberAt<ByteVar>(0L).value = value
            }
        var uiVal: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var ulVal: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var ullVal: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
        var intVal: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var uintVal: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val decVal: platform.windows.DECIMAL get() = memberAt(0L)
        var pdecVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pcVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var puiVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pulVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pullVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pintVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var puintVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var clSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var rpcReserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var vt: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var wReserved1: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var wReserved2: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var wReserved3: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

