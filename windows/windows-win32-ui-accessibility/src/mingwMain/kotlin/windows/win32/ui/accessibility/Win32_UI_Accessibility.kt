@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.accessibility

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(123)

class ACCESSTIMEOUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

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
    var iTimeOutMSec: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias ACC_UTILITY_STATE_FLAGS = UInt

const val ANRUS_ON_SCREEN_KEYBOARD_ACTIVE: UInt = 0x1u

const val ANRUS_TOUCH_MODIFICATION_ACTIVE: UInt = 0x2u

const val ANRUS_PRIORITY_AUDIO_ACTIVE: UInt = 0x4u

const val ANRUS_PRIORITY_AUDIO_ACTIVE_NODUCK: UInt = 0x8u

typealias ActiveEnd = Int

const val ActiveEnd_None: Int = 0

const val ActiveEnd_Start: Int = 1

const val ActiveEnd_End: Int = 2

typealias AnimationStyle = Int

const val AnimationStyle_None: Int = 0

const val AnimationStyle_LasVegasLights: Int = 1

const val AnimationStyle_BlinkingBackground: Int = 2

const val AnimationStyle_SparkleText: Int = 3

const val AnimationStyle_MarchingBlackAnts: Int = 4

const val AnimationStyle_MarchingRedAnts: Int = 5

const val AnimationStyle_Shimmer: Int = 6

const val AnimationStyle_Other: Int = -1

typealias AnnoScope = Int

const val ANNO_THIS: Int = 0

const val ANNO_CONTAINER: Int = 1

val LIBID_Accessibility: CValue<GUID> get() = guidOf(0x1ea4dbf0u, 0x3c3bu, 0x11cfu, 0x810c00aa00389b71uL)

val CLSID_AccPropServices: CValue<GUID> get() = guidOf(0xb5f8350bu, 0x548u, 0x48b1u, 0xa6ee88bd00b4a5e7uL)

val IIS_IsOleaccProxy: CValue<GUID> get() = guidOf(0x902697fau, 0x80e4u, 0x4560u, 0x802aa13f22a64709uL)

val IIS_ControlAccessible: CValue<GUID> get() = guidOf(0x38c682a6u, 0x9731u, 0x43f2u, 0x9faee901e641b101uL)

const val ANRUS_PRIORITY_AUDIO_DYNAMIC_DUCK: UInt = 0x10u

const val MSAA_MENU_SIG: Int = -1441927155

val PROPID_ACC_NAME: CValue<GUID> get() = guidOf(0x608d3df8u, 0x8128u, 0x4aa7u, 0xa428f55e49267291uL)

val PROPID_ACC_VALUE: CValue<GUID> get() = guidOf(0x123fe443u, 0x211au, 0x4615u, 0x9527c45a7e93717auL)

val PROPID_ACC_DESCRIPTION: CValue<GUID> get() = guidOf(0x4d48dfe4u, 0xbd3fu, 0x491fu, 0xa648492d6f20c588uL)

val PROPID_ACC_ROLE: CValue<GUID> get() = guidOf(0xcb905ff2u, 0x7bd1u, 0x4c05u, 0xb3c8e6c241364d70uL)

val PROPID_ACC_STATE: CValue<GUID> get() = guidOf(0xa8d4d5b0u, 0xa21u, 0x42d0u, 0xa5c0514e984f457buL)

val PROPID_ACC_HELP: CValue<GUID> get() = guidOf(0xc831e11fu, 0x44dbu, 0x4a99u, 0x9768cb8f978b7231uL)

val PROPID_ACC_KEYBOARDSHORTCUT: CValue<GUID> get() = guidOf(0x7d9bceeeu, 0x7d1eu, 0x4979u, 0x93825180f4172c34uL)

val PROPID_ACC_DEFAULTACTION: CValue<GUID> get() = guidOf(0x180c072bu, 0xc27fu, 0x43c7u, 0x9922f63562a4632buL)

val PROPID_ACC_HELPTOPIC: CValue<GUID> get() = guidOf(0x787d1379u, 0x8edeu, 0x440bu, 0x8aec11f7bf9030b3uL)

val PROPID_ACC_FOCUS: CValue<GUID> get() = guidOf(0x6eb335dfu, 0x1c29u, 0x4127u, 0xb12cdee9fd157f2buL)

val PROPID_ACC_SELECTION: CValue<GUID> get() = guidOf(0xb99d073cu, 0xd731u, 0x405bu, 0x9061d95e8f842984uL)

val PROPID_ACC_PARENT: CValue<GUID> get() = guidOf(0x474c22b6u, 0xffc2u, 0x467au, 0xb1b5e958b4657330uL)

val PROPID_ACC_NAV_UP: CValue<GUID> get() = guidOf(0x16e1a2bu, 0x1a4eu, 0x4767u, 0x86123386f66935ecuL)

val PROPID_ACC_NAV_DOWN: CValue<GUID> get() = guidOf(0x31670edu, 0x3cdfu, 0x48d2u, 0x9613138f2dd8a668uL)

val PROPID_ACC_NAV_LEFT: CValue<GUID> get() = guidOf(0x228086cbu, 0x82f1u, 0x4a39u, 0x8705dcdc0fff92f5uL)

val PROPID_ACC_NAV_RIGHT: CValue<GUID> get() = guidOf(0xcd211d9fu, 0xe1cbu, 0x4fe5u, 0xa77c920b884d095buL)

val PROPID_ACC_NAV_PREV: CValue<GUID> get() = guidOf(0x776d3891u, 0xc73bu, 0x4480u, 0xb3f6076a16a15af6uL)

val PROPID_ACC_NAV_NEXT: CValue<GUID> get() = guidOf(0x1cdc5455u, 0x8cd9u, 0x4c92u, 0xa3713939a2fe3eeeuL)

val PROPID_ACC_NAV_FIRSTCHILD: CValue<GUID> get() = guidOf(0xcfd02558u, 0x557bu, 0x4c67u, 0x84f92a09fce40749uL)

val PROPID_ACC_NAV_LASTCHILD: CValue<GUID> get() = guidOf(0x302ecaa5u, 0x48d5u, 0x4f8du, 0xb6711a8d20a77832uL)

val PROPID_ACC_ROLEMAP: CValue<GUID> get() = guidOf(0xf79acda2u, 0x140du, 0x4fe6u, 0x8914208476328269uL)

val PROPID_ACC_VALUEMAP: CValue<GUID> get() = guidOf(0xda1c3d79u, 0xfc5cu, 0x420eu, 0xb3999d1533549e75uL)

val PROPID_ACC_STATEMAP: CValue<GUID> get() = guidOf(0x43946c5eu, 0xac0u, 0x4042u, 0xb52507bbdbe17fa7uL)

val PROPID_ACC_DESCRIPTIONMAP: CValue<GUID> get() = guidOf(0x1ff1435fu, 0x8a14u, 0x477bu, 0xb226a0abe279975duL)

val PROPID_ACC_DODEFAULTACTION: CValue<GUID> get() = guidOf(0x1ba09523u, 0x2e3bu, 0x49a6u, 0xa05959682a3c48fduL)

const val DISPID_ACC_PARENT: Int = -5000

const val DISPID_ACC_CHILDCOUNT: Int = -5001

const val DISPID_ACC_CHILD: Int = -5002

const val DISPID_ACC_NAME: Int = -5003

const val DISPID_ACC_VALUE: Int = -5004

const val DISPID_ACC_DESCRIPTION: Int = -5005

const val DISPID_ACC_ROLE: Int = -5006

const val DISPID_ACC_STATE: Int = -5007

const val DISPID_ACC_HELP: Int = -5008

const val DISPID_ACC_HELPTOPIC: Int = -5009

const val DISPID_ACC_KEYBOARDSHORTCUT: Int = -5010

const val DISPID_ACC_FOCUS: Int = -5011

const val DISPID_ACC_SELECTION: Int = -5012

const val DISPID_ACC_DEFAULTACTION: Int = -5013

const val DISPID_ACC_SELECT: Int = -5014

const val DISPID_ACC_LOCATION: Int = -5015

const val DISPID_ACC_NAVIGATE: Int = -5016

const val DISPID_ACC_HITTEST: Int = -5017

const val DISPID_ACC_DODEFAULTACTION: Int = -5018

const val NAVDIR_MIN: UInt = 0x0u

const val NAVDIR_UP: UInt = 0x1u

const val NAVDIR_DOWN: UInt = 0x2u

const val NAVDIR_LEFT: UInt = 0x3u

const val NAVDIR_RIGHT: UInt = 0x4u

const val NAVDIR_NEXT: UInt = 0x5u

const val NAVDIR_PREVIOUS: UInt = 0x6u

const val NAVDIR_FIRSTCHILD: UInt = 0x7u

const val NAVDIR_LASTCHILD: UInt = 0x8u

const val NAVDIR_MAX: UInt = 0x9u

const val SELFLAG_NONE: UInt = 0x0u

const val SELFLAG_TAKEFOCUS: UInt = 0x1u

const val SELFLAG_TAKESELECTION: UInt = 0x2u

const val SELFLAG_EXTENDSELECTION: UInt = 0x4u

const val SELFLAG_ADDSELECTION: UInt = 0x8u

const val SELFLAG_REMOVESELECTION: UInt = 0x10u

const val SELFLAG_VALID: UInt = 0x1fu

const val STATE_SYSTEM_NORMAL: UInt = 0x0u

const val STATE_SYSTEM_HASPOPUP: UInt = 0x40000000u

const val ROLE_SYSTEM_TITLEBAR: UInt = 0x1u

const val ROLE_SYSTEM_MENUBAR: UInt = 0x2u

const val ROLE_SYSTEM_SCROLLBAR: UInt = 0x3u

const val ROLE_SYSTEM_GRIP: UInt = 0x4u

const val ROLE_SYSTEM_SOUND: UInt = 0x5u

const val ROLE_SYSTEM_CURSOR: UInt = 0x6u

const val ROLE_SYSTEM_CARET: UInt = 0x7u

const val ROLE_SYSTEM_ALERT: UInt = 0x8u

const val ROLE_SYSTEM_WINDOW: UInt = 0x9u

const val ROLE_SYSTEM_CLIENT: UInt = 0xau

const val ROLE_SYSTEM_MENUPOPUP: UInt = 0xbu

const val ROLE_SYSTEM_MENUITEM: UInt = 0xcu

const val ROLE_SYSTEM_TOOLTIP: UInt = 0xdu

const val ROLE_SYSTEM_APPLICATION: UInt = 0xeu

const val ROLE_SYSTEM_DOCUMENT: UInt = 0xfu

const val ROLE_SYSTEM_PANE: UInt = 0x10u

const val ROLE_SYSTEM_CHART: UInt = 0x11u

const val ROLE_SYSTEM_DIALOG: UInt = 0x12u

const val ROLE_SYSTEM_BORDER: UInt = 0x13u

const val ROLE_SYSTEM_GROUPING: UInt = 0x14u

const val ROLE_SYSTEM_SEPARATOR: UInt = 0x15u

const val ROLE_SYSTEM_TOOLBAR: UInt = 0x16u

const val ROLE_SYSTEM_STATUSBAR: UInt = 0x17u

const val ROLE_SYSTEM_TABLE: UInt = 0x18u

const val ROLE_SYSTEM_COLUMNHEADER: UInt = 0x19u

const val ROLE_SYSTEM_ROWHEADER: UInt = 0x1au

const val ROLE_SYSTEM_COLUMN: UInt = 0x1bu

const val ROLE_SYSTEM_ROW: UInt = 0x1cu

const val ROLE_SYSTEM_CELL: UInt = 0x1du

const val ROLE_SYSTEM_LINK: UInt = 0x1eu

const val ROLE_SYSTEM_HELPBALLOON: UInt = 0x1fu

const val ROLE_SYSTEM_CHARACTER: UInt = 0x20u

const val ROLE_SYSTEM_LIST: UInt = 0x21u

const val ROLE_SYSTEM_LISTITEM: UInt = 0x22u

const val ROLE_SYSTEM_OUTLINE: UInt = 0x23u

const val ROLE_SYSTEM_OUTLINEITEM: UInt = 0x24u

const val ROLE_SYSTEM_PAGETAB: UInt = 0x25u

const val ROLE_SYSTEM_PROPERTYPAGE: UInt = 0x26u

const val ROLE_SYSTEM_INDICATOR: UInt = 0x27u

const val ROLE_SYSTEM_GRAPHIC: UInt = 0x28u

const val ROLE_SYSTEM_STATICTEXT: UInt = 0x29u

const val ROLE_SYSTEM_TEXT: UInt = 0x2au

const val ROLE_SYSTEM_PUSHBUTTON: UInt = 0x2bu

const val ROLE_SYSTEM_CHECKBUTTON: UInt = 0x2cu

const val ROLE_SYSTEM_RADIOBUTTON: UInt = 0x2du

const val ROLE_SYSTEM_COMBOBOX: UInt = 0x2eu

const val ROLE_SYSTEM_DROPLIST: UInt = 0x2fu

const val ROLE_SYSTEM_PROGRESSBAR: UInt = 0x30u

const val ROLE_SYSTEM_DIAL: UInt = 0x31u

const val ROLE_SYSTEM_HOTKEYFIELD: UInt = 0x32u

const val ROLE_SYSTEM_SLIDER: UInt = 0x33u

const val ROLE_SYSTEM_SPINBUTTON: UInt = 0x34u

const val ROLE_SYSTEM_DIAGRAM: UInt = 0x35u

const val ROLE_SYSTEM_ANIMATION: UInt = 0x36u

const val ROLE_SYSTEM_EQUATION: UInt = 0x37u

const val ROLE_SYSTEM_BUTTONDROPDOWN: UInt = 0x38u

const val ROLE_SYSTEM_BUTTONMENU: UInt = 0x39u

const val ROLE_SYSTEM_BUTTONDROPDOWNGRID: UInt = 0x3au

const val ROLE_SYSTEM_WHITESPACE: UInt = 0x3bu

const val ROLE_SYSTEM_PAGETABLIST: UInt = 0x3cu

const val ROLE_SYSTEM_CLOCK: UInt = 0x3du

const val ROLE_SYSTEM_SPLITBUTTON: UInt = 0x3eu

const val ROLE_SYSTEM_IPADDRESS: UInt = 0x3fu

const val ROLE_SYSTEM_OUTLINEBUTTON: UInt = 0x40u

const val UIA_E_ELEMENTNOTENABLED: UInt = 0x80040200u

const val UIA_E_ELEMENTNOTAVAILABLE: UInt = 0x80040201u

const val UIA_E_NOCLICKABLEPOINT: UInt = 0x80040202u

const val UIA_E_PROXYASSEMBLYNOTLOADED: UInt = 0x80040203u

const val UIA_E_NOTSUPPORTED: UInt = 0x80040204u

const val UIA_E_INVALIDOPERATION: UInt = 0x80131509u

const val UIA_E_TIMEOUT: UInt = 0x80131505u

const val UiaAppendRuntimeId: UInt = 0x3u

const val UiaRootObjectId: Int = -25

val RuntimeId_Property_GUID: CValue<GUID> get() = guidOf(0xa39eebfau, 0x7fbau, 0x4c89u, 0xb4d4b99e2de7d160uL)

val BoundingRectangle_Property_GUID: CValue<GUID> get() = guidOf(0x7bbfe8b2u, 0x3bfcu, 0x48ddu, 0xb729c794b846e9a1uL)

val ProcessId_Property_GUID: CValue<GUID> get() = guidOf(0x40499998u, 0x9c31u, 0x4245u, 0xa40387320e59eaf6uL)

val ControlType_Property_GUID: CValue<GUID> get() = guidOf(0xca774feau, 0x28acu, 0x4bc2u, 0x94caacec6d6c10a3uL)

val LocalizedControlType_Property_GUID: CValue<GUID> get() = guidOf(0x8763404fu, 0xa1bdu, 0x452au, 0x89c43f01d3833806uL)

val Name_Property_GUID: CValue<GUID> get() = guidOf(0xc3a6921bu, 0x4a99u, 0x44f1u, 0xbca661187052c431uL)

val AcceleratorKey_Property_GUID: CValue<GUID> get() = guidOf(0x514865dfu, 0x2557u, 0x4cb9u, 0xaeed6ced084ce52cuL)

val AccessKey_Property_GUID: CValue<GUID> get() = guidOf(0x6827b12u, 0xa7f9u, 0x4a15u, 0x917cffa5ad3eb0a7uL)

val HasKeyboardFocus_Property_GUID: CValue<GUID> get() = guidOf(0xcf8afd39u, 0x3f46u, 0x4800u, 0x9656b2bf12529905uL)

val IsKeyboardFocusable_Property_GUID: CValue<GUID> get() = guidOf(0xf7b8552au, 0x859u, 0x4b37u, 0xb9cb51e72092f29fuL)

val IsEnabled_Property_GUID: CValue<GUID> get() = guidOf(0x2109427fu, 0xda60u, 0x4fedu, 0xbf1b264bdce6eb3auL)

val AutomationId_Property_GUID: CValue<GUID> get() = guidOf(0xc82c0500u, 0xb60eu, 0x4310u, 0xa267303c531f8ee5uL)

val ClassName_Property_GUID: CValue<GUID> get() = guidOf(0x157b7215u, 0x894fu, 0x4b65u, 0x84e2aac0da08b16buL)

val HelpText_Property_GUID: CValue<GUID> get() = guidOf(0x8555685u, 0x977u, 0x45c7u, 0xa7a6abaf5684121auL)

val ClickablePoint_Property_GUID: CValue<GUID> get() = guidOf(0x196903bu, 0xb203u, 0x4818u, 0xa9f3f08e675f2341uL)

val Culture_Property_GUID: CValue<GUID> get() = guidOf(0xe2d74f27u, 0x3d79u, 0x4dc2u, 0xb88b3044963a8afbuL)

val IsControlElement_Property_GUID: CValue<GUID> get() = guidOf(0x95f35085u, 0xabccu, 0x4afdu, 0xa5f4dbb46c230fdbuL)

val IsContentElement_Property_GUID: CValue<GUID> get() = guidOf(0x4bda64a8u, 0xf5d8u, 0x480bu, 0x8155ef2e89adb672uL)

val LabeledBy_Property_GUID: CValue<GUID> get() = guidOf(0xe5b8924bu, 0xfc8au, 0x4a35u, 0x8031cf78ac43e55euL)

val IsPassword_Property_GUID: CValue<GUID> get() = guidOf(0xe8482eb1u, 0x687cu, 0x497bu, 0xbebc03be53ec1454uL)

val NewNativeWindowHandle_Property_GUID: CValue<GUID> get() = guidOf(0x5196b33bu, 0x380au, 0x4982u, 0x95e191f3ef60e024uL)

val ItemType_Property_GUID: CValue<GUID> get() = guidOf(0xcdda434du, 0x6222u, 0x413bu, 0xa68a325dd1d40f39uL)

val IsOffscreen_Property_GUID: CValue<GUID> get() = guidOf(0x3c3d160u, 0xdb79u, 0x42dbu, 0xa2ef1c231eede507uL)

val Orientation_Property_GUID: CValue<GUID> get() = guidOf(0xa01eee62u, 0x3884u, 0x4415u, 0x887e678ec21e39bauL)

val FrameworkId_Property_GUID: CValue<GUID> get() = guidOf(0xdbfd9900u, 0x7e1au, 0x4f58u, 0xb61b7063120f773buL)

val IsRequiredForForm_Property_GUID: CValue<GUID> get() = guidOf(0x4f5f43cfu, 0x59fbu, 0x4bdeu, 0xa270602e5e1141e9uL)

val ItemStatus_Property_GUID: CValue<GUID> get() = guidOf(0x51de0321u, 0x3973u, 0x43e7u, 0x89130b08e813c37fuL)

val AriaRole_Property_GUID: CValue<GUID> get() = guidOf(0xdd207b95u, 0xbe4au, 0x4e0du, 0xb72763ace94b6916uL)

val AriaProperties_Property_GUID: CValue<GUID> get() = guidOf(0x4213678cu, 0xe025u, 0x4922u, 0xbeb5e43ba08e6221uL)

val IsDataValidForForm_Property_GUID: CValue<GUID> get() = guidOf(0x445ac684u, 0xc3fcu, 0x4dd9u, 0xacf8845a579296bauL)

val ControllerFor_Property_GUID: CValue<GUID> get() = guidOf(0x51124c8au, 0xa5d2u, 0x4f13u, 0x9be67fa8ba9d3a90uL)

val DescribedBy_Property_GUID: CValue<GUID> get() = guidOf(0x7c5865b8u, 0x9992u, 0x40fdu, 0x8db06bf1d317f998uL)

val FlowsTo_Property_GUID: CValue<GUID> get() = guidOf(0xe4f33d20u, 0x559au, 0x47fbu, 0xa830f9cb4ff1a70auL)

val ProviderDescription_Property_GUID: CValue<GUID> get() = guidOf(0xdca5708au, 0xc16bu, 0x4cd9u, 0xb889beb16a804904uL)

val OptimizeForVisualContent_Property_GUID: CValue<GUID> get() = guidOf(0x6a852250u, 0xc75au, 0x4e5du, 0xb858e381b0f78861uL)

val IsDockPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x2600a4c4u, 0x2ff8u, 0x4c96u, 0xae318fe619a13c6cuL)

val IsExpandCollapsePatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x929d3806u, 0x5287u, 0x4725u, 0xaa16222afc63d595uL)

val IsGridItemPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x5a43e524u, 0xf9a2u, 0x4b12u, 0x84c8b48a3efedd34uL)

val IsGridPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x5622c26cu, 0xf0efu, 0x4f3bu, 0x97cb714c0868588buL)

val IsInvokePatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x4e725738u, 0x8364u, 0x4679u, 0xaa6cf3f41931f750uL)

val IsMultipleViewPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0xff0a31ebu, 0x8e25u, 0x469du, 0x8d6ee771a27c1b90uL)

val IsRangeValuePatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0xfda4244au, 0xeb4du, 0x43ffu, 0xb5aded36d373ec4cuL)

val IsScrollPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x3ebb7b4au, 0x828au, 0x4b57u, 0x9d222fea1632ed0duL)

val IsScrollItemPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x1cad1a05u, 0x927u, 0x4b76u, 0x97e10fcdb209b98auL)

val IsSelectionItemPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x8becd62du, 0xbc3u, 0x4109u, 0xbee28e6715290e68uL)

val IsSelectionPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0xf588acbeu, 0xc769u, 0x4838u, 0x9a602686dc1188c4uL)

val IsTablePatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0xcb83575fu, 0x45c2u, 0x4048u, 0x9c76159715a139dfuL)

val IsTableItemPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0xeb36b40du, 0x8ea4u, 0x489bu, 0xa013e60d5951fe34uL)

val IsTextPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0xfbe2d69du, 0xaff6u, 0x4a45u, 0x82e2fc92a82f5917uL)

val IsTogglePatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x78686d53u, 0xfcd0u, 0x4b83u, 0x9b785832ce63bb5buL)

val IsTransformPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0xa7f78804u, 0xd68bu, 0x4077u, 0xa5c67a5ea1ac31c5uL)

val IsValuePatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0xb5020a7u, 0x2119u, 0x473bu, 0xbe375ceb98bbfb22uL)

val IsWindowPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0xe7a57bb1u, 0x5888u, 0x4155u, 0x98dcb422fd57f2bcuL)

val IsLegacyIAccessiblePatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0xd8ebd0c7u, 0x929au, 0x4ee7u, 0x8d3ad3d94413027buL)

val IsItemContainerPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x624b5ca7u, 0xfe40u, 0x4957u, 0xa01920c4cf11920fuL)

val IsVirtualizedItemPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x302cb151u, 0x2ac8u, 0x45d6u, 0x977bd2b3a5a53f20uL)

val IsSynchronizedInputPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x75d69cc5u, 0xd2bfu, 0x4943u, 0x876eb45b62a6cc66uL)

val IsObjectModelPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x6b21d89bu, 0x2841u, 0x412fu, 0x8ef215ca952318bauL)

val IsAnnotationPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0xb5b3238u, 0x6d5cu, 0x41b6u, 0xbcc45e807f6551c4uL)

val IsTextPattern2Available_Property_GUID: CValue<GUID> get() = guidOf(0x41cf921du, 0xe3f1u, 0x4b22u, 0x9c81e1c3ed331c22uL)

val IsTextEditPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x7843425cu, 0x8b32u, 0x484cu, 0x9ab5e3200571ffdauL)

val IsCustomNavigationPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x8f8e80d4u, 0x2351u, 0x48e0u, 0x874a54aa7313889auL)

val IsStylesPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x27f353d3u, 0x459cu, 0x4b59u, 0xa49050611dacafb5uL)

val IsSpreadsheetPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x6ff43732u, 0xe4b4u, 0x4555u, 0x97bcecdbbc4d1888uL)

val IsSpreadsheetItemPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x9fe79b2au, 0x2f94u, 0x43fdu, 0x996b549e316f4acduL)

val IsTransformPattern2Available_Property_GUID: CValue<GUID> get() = guidOf(0x25980b4bu, 0xbe04u, 0x4710u, 0xab4afda31dbd2895uL)

val IsTextChildPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x559e65dfu, 0x30ffu, 0x43b5u, 0xb5ed5b283b80c7e9uL)

val IsDragPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0xe997a7b7u, 0x1d39u, 0x4ca7u, 0xbe0f277fcf5605ccuL)

val IsDropTargetPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0x686b62eu, 0x8e19u, 0x4aafu, 0x873d384f6d3b92beuL)

val IsStructuredMarkupPatternAvailable_Property_GUID: CValue<GUID> get() = guidOf(0xb0d4c196u, 0x2c0bu, 0x489cu, 0xb165a405928c6f3duL)

val IsPeripheral_Property_GUID: CValue<GUID> get() = guidOf(0xda758276u, 0x7ed5u, 0x49d4u, 0x8e68ecc9a2d300dduL)

val PositionInSet_Property_GUID: CValue<GUID> get() = guidOf(0x33d1dc54u, 0x641eu, 0x4d76u, 0xa6b113f341c1f896uL)

val SizeOfSet_Property_GUID: CValue<GUID> get() = guidOf(0x1600d33cu, 0x3b9fu, 0x4369u, 0x9431aa293f344cf1uL)

val Level_Property_GUID: CValue<GUID> get() = guidOf(0x242ac529u, 0xcd36u, 0x400fu, 0xaad97876ef3af627uL)

val AnnotationTypes_Property_GUID: CValue<GUID> get() = guidOf(0x64b71f76u, 0x53c4u, 0x4696u, 0xa21920e940c9a176uL)

val AnnotationObjects_Property_GUID: CValue<GUID> get() = guidOf(0x310910c8u, 0x7c6eu, 0x4f20u, 0xbecd4aaf6d191156uL)

val LandmarkType_Property_GUID: CValue<GUID> get() = guidOf(0x454045f2u, 0x6f61u, 0x49f7u, 0xa4f8b5f0cf82da1euL)

val LocalizedLandmarkType_Property_GUID: CValue<GUID> get() = guidOf(0x7ac81980u, 0xeafbu, 0x4fb2u, 0xbf91f485bef5e8e1uL)

val FullDescription_Property_GUID: CValue<GUID> get() = guidOf(0xd4450ffu, 0x6aefu, 0x4f33u, 0x95dd7befa72a4391uL)

val Value_Value_Property_GUID: CValue<GUID> get() = guidOf(0xe95f5e64u, 0x269fu, 0x4a85u, 0xba994092c3ea2986uL)

val Value_IsReadOnly_Property_GUID: CValue<GUID> get() = guidOf(0xeb090f30u, 0xe24cu, 0x4799u, 0xa7050d247bc037f8uL)

val RangeValue_Value_Property_GUID: CValue<GUID> get() = guidOf(0x131f5d98u, 0xc50cu, 0x489du, 0xabe5ae220898c5f7uL)

val RangeValue_IsReadOnly_Property_GUID: CValue<GUID> get() = guidOf(0x25fa1055u, 0xdebfu, 0x4373u, 0xa79e1f1a1908d3c4uL)

val RangeValue_Minimum_Property_GUID: CValue<GUID> get() = guidOf(0x78cbd3b2u, 0x684du, 0x4860u, 0xaf93d1f95cb022fduL)

val RangeValue_Maximum_Property_GUID: CValue<GUID> get() = guidOf(0x19319914u, 0xf979u, 0x4b35u, 0xa1a6d37e05433473uL)

val RangeValue_LargeChange_Property_GUID: CValue<GUID> get() = guidOf(0xa1f96325u, 0x3a3du, 0x4b44u, 0x8e1f4a46d9844019uL)

val RangeValue_SmallChange_Property_GUID: CValue<GUID> get() = guidOf(0x81c2c457u, 0x3941u, 0x4107u, 0x9975139760f7c072uL)

val Scroll_HorizontalScrollPercent_Property_GUID: CValue<GUID> get() = guidOf(0xc7c13c0eu, 0xeb21u, 0x47ffu, 0xacc4b5a3350f5191uL)

val Scroll_HorizontalViewSize_Property_GUID: CValue<GUID> get() = guidOf(0x70c2e5d4u, 0xfcb0u, 0x4713u, 0xa9aaaf92ff79e4cduL)

val Scroll_VerticalScrollPercent_Property_GUID: CValue<GUID> get() = guidOf(0x6c8d7099u, 0xb2a8u, 0x4948u, 0xbff73cf9058bfefbuL)

val Scroll_VerticalViewSize_Property_GUID: CValue<GUID> get() = guidOf(0xde6a2e22u, 0xd8c7u, 0x40c5u, 0x83bae5f681d53108uL)

val Scroll_HorizontallyScrollable_Property_GUID: CValue<GUID> get() = guidOf(0x8b925147u, 0x28cdu, 0x49aeu, 0xbd63f44118d2e719uL)

val Scroll_VerticallyScrollable_Property_GUID: CValue<GUID> get() = guidOf(0x89164798u, 0x68u, 0x4315u, 0xb89a1e7cfbbc3dfcuL)

val Selection_Selection_Property_GUID: CValue<GUID> get() = guidOf(0xaa6dc2a2u, 0xe2bu, 0x4d38u, 0x96d534e470b81853uL)

val Selection_CanSelectMultiple_Property_GUID: CValue<GUID> get() = guidOf(0x49d73da5u, 0xc883u, 0x4500u, 0x883d8fcf8daf6cbeuL)

val Selection_IsSelectionRequired_Property_GUID: CValue<GUID> get() = guidOf(0xb1ae4422u, 0x63feu, 0x44e7u, 0xa5a5a738c829b19auL)

val Grid_RowCount_Property_GUID: CValue<GUID> get() = guidOf(0x2a9505bfu, 0xc2ebu, 0x4fb6u, 0xb3568245ae53703euL)

val Grid_ColumnCount_Property_GUID: CValue<GUID> get() = guidOf(0xfe96f375u, 0x44aau, 0x4536u, 0xac7a2a75d71a3efcuL)

val GridItem_Row_Property_GUID: CValue<GUID> get() = guidOf(0x6223972au, 0xc945u, 0x4563u, 0x9329fdc974af2553uL)

val GridItem_Column_Property_GUID: CValue<GUID> get() = guidOf(0xc774c15cu, 0x62c0u, 0x4519u, 0x8bdc47be573c8ad5uL)

val GridItem_RowSpan_Property_GUID: CValue<GUID> get() = guidOf(0x4582291cu, 0x466bu, 0x4e93u, 0x8e833d1715ec0c5euL)

val GridItem_ColumnSpan_Property_GUID: CValue<GUID> get() = guidOf(0x583ea3f5u, 0x86d0u, 0x4b08u, 0xa6ec2c5463ffc109uL)

val GridItem_Parent_Property_GUID: CValue<GUID> get() = guidOf(0x9d912252u, 0xb97fu, 0x4eccu, 0x8510ea0e33427c72uL)

val Dock_DockPosition_Property_GUID: CValue<GUID> get() = guidOf(0x6d67f02eu, 0xc0b0u, 0x4b10u, 0xb5b918d6ecf98760uL)

val ExpandCollapse_ExpandCollapseState_Property_GUID: CValue<GUID> get() = guidOf(0x275a4c48u, 0x85a7u, 0x4f69u, 0xaba0af157610002buL)

val MultipleView_CurrentView_Property_GUID: CValue<GUID> get() = guidOf(0x7a81a67au, 0xb94fu, 0x4875u, 0x918b65c8d2f998e5uL)

val MultipleView_SupportedViews_Property_GUID: CValue<GUID> get() = guidOf(0x8d5db9fdu, 0xce3cu, 0x4ae7u, 0xb788400a3c645547uL)

val Window_CanMaximize_Property_GUID: CValue<GUID> get() = guidOf(0x64fff53fu, 0x635du, 0x41c1u, 0x950ccb5adfbe28e3uL)

val Window_CanMinimize_Property_GUID: CValue<GUID> get() = guidOf(0xb73b4625u, 0x5988u, 0x4b97u, 0xb4c2a6fe6e78c8c6uL)

val Window_WindowVisualState_Property_GUID: CValue<GUID> get() = guidOf(0x4ab7905fu, 0xe860u, 0x453eu, 0xa30af6431e5daad5uL)

val Window_WindowInteractionState_Property_GUID: CValue<GUID> get() = guidOf(0x4fed26a4u, 0x455u, 0x4fa2u, 0xb21cc4da2db1ff9cuL)

val Window_IsModal_Property_GUID: CValue<GUID> get() = guidOf(0xff4e6892u, 0x37b9u, 0x4fcau, 0x8532ffe674ecfeeduL)

val Window_IsTopmost_Property_GUID: CValue<GUID> get() = guidOf(0xef7d85d3u, 0x937u, 0x4962u, 0x9241b62345f24041uL)

val SelectionItem_IsSelected_Property_GUID: CValue<GUID> get() = guidOf(0xf122835fu, 0xcd5fu, 0x43dfu, 0xb79d4b849e9e6020uL)

val SelectionItem_SelectionContainer_Property_GUID: CValue<GUID> get() = guidOf(0xa4365b6eu, 0x9c1eu, 0x4b63u, 0x8b53c2421dd1e8fbuL)

val Table_RowHeaders_Property_GUID: CValue<GUID> get() = guidOf(0xd9e35b87u, 0x6eb8u, 0x4562u, 0xaac6a8a9075236a8uL)

val Table_ColumnHeaders_Property_GUID: CValue<GUID> get() = guidOf(0xaff1d72bu, 0x968du, 0x42b1u, 0xb459150b299da664uL)

val Table_RowOrColumnMajor_Property_GUID: CValue<GUID> get() = guidOf(0x83be75c3u, 0x29feu, 0x4a30u, 0x85e12a6277fd106euL)

val TableItem_RowHeaderItems_Property_GUID: CValue<GUID> get() = guidOf(0xb3f853a0u, 0x574u, 0x4cd8u, 0xbcd7ed5923572d97uL)

val TableItem_ColumnHeaderItems_Property_GUID: CValue<GUID> get() = guidOf(0x967a56a3u, 0x74b6u, 0x431eu, 0x8de699c411031c58uL)

val Toggle_ToggleState_Property_GUID: CValue<GUID> get() = guidOf(0xb23cdc52u, 0x22c2u, 0x4c6cu, 0x9dedf5c422479edeuL)

val Transform_CanMove_Property_GUID: CValue<GUID> get() = guidOf(0x1b75824du, 0x208bu, 0x4fdfu, 0xbccdf1f4e5741f4fuL)

val Transform_CanResize_Property_GUID: CValue<GUID> get() = guidOf(0xbb98dca5u, 0x4c1au, 0x41d4u, 0xa4f6ebc128644180uL)

val Transform_CanRotate_Property_GUID: CValue<GUID> get() = guidOf(0x10079b48u, 0x3849u, 0x476fu, 0xac9644a95c8440d9uL)

val LegacyIAccessible_ChildId_Property_GUID: CValue<GUID> get() = guidOf(0x9a191b5du, 0x9ef2u, 0x4787u, 0xa459dcde885dd4e8uL)

val LegacyIAccessible_Name_Property_GUID: CValue<GUID> get() = guidOf(0xcaeb063du, 0x40aeu, 0x4869u, 0xaa5a1b8e5d666739uL)

val LegacyIAccessible_Value_Property_GUID: CValue<GUID> get() = guidOf(0xb5c5b0b6u, 0x8217u, 0x4a77u, 0x97a5190a85ed0156uL)

val LegacyIAccessible_Description_Property_GUID: CValue<GUID> get() = guidOf(0x46448418u, 0x7d70u, 0x4ea9u, 0x9d27b7e775cf2ad7uL)

val LegacyIAccessible_Role_Property_GUID: CValue<GUID> get() = guidOf(0x6856e59fu, 0xcbafu, 0x4e31u, 0x93e8bcbf6f7e491cuL)

val LegacyIAccessible_State_Property_GUID: CValue<GUID> get() = guidOf(0xdf985854u, 0x2281u, 0x4340u, 0xab9cc60e2c5803f6uL)

val LegacyIAccessible_Help_Property_GUID: CValue<GUID> get() = guidOf(0x94402352u, 0x161cu, 0x4b77u, 0xa98da872cc33947auL)

val LegacyIAccessible_KeyboardShortcut_Property_GUID: CValue<GUID> get() = guidOf(0x8f6909acu, 0xb8u, 0x4259u, 0xa41c966266d43a8auL)

val LegacyIAccessible_Selection_Property_GUID: CValue<GUID> get() = guidOf(0x8aa8b1e0u, 0x891u, 0x40ccu, 0x8b0690d7d4166219uL)

val LegacyIAccessible_DefaultAction_Property_GUID: CValue<GUID> get() = guidOf(0x3b331729u, 0xeaadu, 0x4502u, 0xb85f92615622913cuL)

val Annotation_AnnotationTypeId_Property_GUID: CValue<GUID> get() = guidOf(0x20ae484fu, 0x69efu, 0x4c48u, 0x8f5bc4938b206ac7uL)

val Annotation_AnnotationTypeName_Property_GUID: CValue<GUID> get() = guidOf(0x9b818892u, 0x5ac9u, 0x4af9u, 0xaa96f58a77b058e3uL)

val Annotation_Author_Property_GUID: CValue<GUID> get() = guidOf(0x7a528462u, 0x9c5cu, 0x4a03u, 0xa9748b307a9937f2uL)

val Annotation_DateTime_Property_GUID: CValue<GUID> get() = guidOf(0x99b5ca5du, 0x1acfu, 0x414bu, 0xa4d06b350b047578uL)

val Annotation_Target_Property_GUID: CValue<GUID> get() = guidOf(0xb71b302du, 0x2104u, 0x44adu, 0x9c5c092b4907d70fuL)

val Styles_StyleId_Property_GUID: CValue<GUID> get() = guidOf(0xda82852fu, 0x3817u, 0x4233u, 0x82af02279e72cc77uL)

val Styles_StyleName_Property_GUID: CValue<GUID> get() = guidOf(0x1c12b035u, 0x5d1u, 0x4f55u, 0x9e8e1489f3ff550duL)

val Styles_FillColor_Property_GUID: CValue<GUID> get() = guidOf(0x63eff97au, 0xa1c5u, 0x4b1du, 0x84ebb765f2edd632uL)

val Styles_FillPatternStyle_Property_GUID: CValue<GUID> get() = guidOf(0x81cf651fu, 0x482bu, 0x4451u, 0xa30ae1545e554fb8uL)

val Styles_Shape_Property_GUID: CValue<GUID> get() = guidOf(0xc71a23f8u, 0x778cu, 0x400du, 0x84583b543e526984uL)

val Styles_FillPatternColor_Property_GUID: CValue<GUID> get() = guidOf(0x939a59feu, 0x8fbdu, 0x4e75u, 0xa271ac4595195163uL)

val Styles_ExtendedProperties_Property_GUID: CValue<GUID> get() = guidOf(0xf451cda0u, 0xba0au, 0x4681u, 0xb0b00dbdb53e58f3uL)

val SpreadsheetItem_Formula_Property_GUID: CValue<GUID> get() = guidOf(0xe602e47du, 0x1b47u, 0x4beau, 0x87cf3b0b0b5c15b6uL)

val SpreadsheetItem_AnnotationObjects_Property_GUID: CValue<GUID> get() = guidOf(0xa3194c38u, 0xc9bcu, 0x4604u, 0x9396ae3f9f457f7buL)

val SpreadsheetItem_AnnotationTypes_Property_GUID: CValue<GUID> get() = guidOf(0xc70c51d0u, 0xd602u, 0x4b45u, 0xafbcb4712b96d72buL)

val Transform2_CanZoom_Property_GUID: CValue<GUID> get() = guidOf(0xf357e890u, 0xa756u, 0x4359u, 0x9ca686702bf8f381uL)

val LiveSetting_Property_GUID: CValue<GUID> get() = guidOf(0xc12bcd8eu, 0x2a8eu, 0x4950u, 0x8ae73625111d58ebuL)

val Drag_IsGrabbed_Property_GUID: CValue<GUID> get() = guidOf(0x45f206f3u, 0x75ccu, 0x4ccau, 0xa9b9fcdfb982d8a2uL)

val Drag_GrabbedItems_Property_GUID: CValue<GUID> get() = guidOf(0x77c1562cu, 0x7b86u, 0x4b21u, 0x9ed73cefda6f4c43uL)

val Drag_DropEffect_Property_GUID: CValue<GUID> get() = guidOf(0x646f2779u, 0x48d3u, 0x4b23u, 0x89024bf100005df3uL)

val Drag_DropEffects_Property_GUID: CValue<GUID> get() = guidOf(0xf5d61156u, 0x7ce6u, 0x49beu, 0xa8369269dcec920fuL)

val DropTarget_DropTargetEffect_Property_GUID: CValue<GUID> get() = guidOf(0x8bb75975u, 0xa0cau, 0x4981u, 0xb81887fc66e9509duL)

val DropTarget_DropTargetEffects_Property_GUID: CValue<GUID> get() = guidOf(0xbc1dd4edu, 0xcb89u, 0x45f1u, 0xa592e03b08ae790fuL)

val Transform2_ZoomLevel_Property_GUID: CValue<GUID> get() = guidOf(0xeee29f1au, 0xf4a2u, 0x4b5bu, 0xac6595cf93283387uL)

val Transform2_ZoomMinimum_Property_GUID: CValue<GUID> get() = guidOf(0x742ccc16u, 0x4ad1u, 0x4e07u, 0x96feb122c6e6b22buL)

val Transform2_ZoomMaximum_Property_GUID: CValue<GUID> get() = guidOf(0x42ab6b77u, 0xceb0u, 0x4ecau, 0xb82a6cfa5fa1fc08uL)

val FlowsFrom_Property_GUID: CValue<GUID> get() = guidOf(0x5c6844fu, 0x19deu, 0x48f8u, 0x95fa880d5b0fd615uL)

val FillColor_Property_GUID: CValue<GUID> get() = guidOf(0x6e0ec4d0u, 0xe2a8u, 0x4a56u, 0x9de7953389933b39uL)

val OutlineColor_Property_GUID: CValue<GUID> get() = guidOf(0xc395d6c0u, 0x4b55u, 0x4762u, 0xa073fd303a634f52uL)

val FillType_Property_GUID: CValue<GUID> get() = guidOf(0xc6fc74e4u, 0x8cb9u, 0x429cu, 0xa9e19bc4ac372b62uL)

val VisualEffects_Property_GUID: CValue<GUID> get() = guidOf(0xe61a8565u, 0xaad9u, 0x46d7u, 0x9e704e8a8420d420uL)

val OutlineThickness_Property_GUID: CValue<GUID> get() = guidOf(0x13e67cc7u, 0xdac2u, 0x4888u, 0xbdd3375c62fa9618uL)

val CenterPoint_Property_GUID: CValue<GUID> get() = guidOf(0xcb00c08u, 0x540cu, 0x4edbu, 0x944526359ea69785uL)

val Rotation_Property_GUID: CValue<GUID> get() = guidOf(0x767cdc7du, 0xaec0u, 0x4110u, 0xad3230edd403492euL)

val Size_Property_GUID: CValue<GUID> get() = guidOf(0x2b5f761du, 0xf885u, 0x4404u, 0x973f9b1d98e36d8fuL)

val ToolTipOpened_Event_GUID: CValue<GUID> get() = guidOf(0x3f4b97ffu, 0x2edcu, 0x451du, 0xbca495a3188d5b03uL)

val ToolTipClosed_Event_GUID: CValue<GUID> get() = guidOf(0x276d71efu, 0x24a9u, 0x49b6u, 0x8e97da98b401bbcduL)

val StructureChanged_Event_GUID: CValue<GUID> get() = guidOf(0x59977961u, 0x3eddu, 0x4b11u, 0xb13b676b2a2a6ca9uL)

val MenuOpened_Event_GUID: CValue<GUID> get() = guidOf(0xebe2e945u, 0x66cau, 0x4ed1u, 0x9ff82ad7df0a1b08uL)

val AutomationPropertyChanged_Event_GUID: CValue<GUID> get() = guidOf(0x2527fba1u, 0x8d7au, 0x4630u, 0xa4cce66315942f52uL)

val AutomationFocusChanged_Event_GUID: CValue<GUID> get() = guidOf(0xb68a1f17u, 0xf60du, 0x41a7u, 0xa3ccb05292155fe0uL)

val ActiveTextPositionChanged_Event_GUID: CValue<GUID> get() = guidOf(0xa5c09e9cu, 0xc77du, 0x4f25u, 0xb491e5bb7017cbd4uL)

val AsyncContentLoaded_Event_GUID: CValue<GUID> get() = guidOf(0x5fdee11cu, 0xd2fau, 0x4fb9u, 0x904e5cbee894d5efuL)

val MenuClosed_Event_GUID: CValue<GUID> get() = guidOf(0x3cf1266eu, 0x1582u, 0x4041u, 0xacd788a35a965297uL)

val LayoutInvalidated_Event_GUID: CValue<GUID> get() = guidOf(0xed7d6544u, 0xa6bdu, 0x4595u, 0x9bae3d28946cc715uL)

val Invoke_Invoked_Event_GUID: CValue<GUID> get() = guidOf(0xdfd699f0u, 0xc915u, 0x49ddu, 0xb422dde785c3d24buL)

val SelectionItem_ElementAddedToSelectionEvent_Event_GUID: CValue<GUID> get() = guidOf(0x3c822dd1u, 0xc407u, 0x4dbau, 0x91dd79d4aed0aec6uL)

val SelectionItem_ElementRemovedFromSelectionEvent_Event_GUID: CValue<GUID> get() = guidOf(0x97fa8a9u, 0x7079u, 0x41afu, 0x8b9c0934d8305e5cuL)

val SelectionItem_ElementSelectedEvent_Event_GUID: CValue<GUID> get() = guidOf(0xb9c7dbfbu, 0x4ebeu, 0x4532u, 0xaaf4008cf647233cuL)

val Selection_InvalidatedEvent_Event_GUID: CValue<GUID> get() = guidOf(0xcac14904u, 0x16b4u, 0x4b53u, 0x8e474cb1df267bb7uL)

val Text_TextSelectionChangedEvent_Event_GUID: CValue<GUID> get() = guidOf(0x918edaa1u, 0x71b3u, 0x49aeu, 0x974179beb8d358f3uL)

val Text_TextChangedEvent_Event_GUID: CValue<GUID> get() = guidOf(0x4a342082u, 0xf483u, 0x48c4u, 0xac11a84b435e2a84uL)

val Window_WindowOpened_Event_GUID: CValue<GUID> get() = guidOf(0xd3e81d06u, 0xde45u, 0x4f2fu, 0x9633de9e02fb65afuL)

val Window_WindowClosed_Event_GUID: CValue<GUID> get() = guidOf(0xedf141f8u, 0xfa67u, 0x4e22u, 0xbbf7944e05735ee2uL)

val MenuModeStart_Event_GUID: CValue<GUID> get() = guidOf(0x18d7c631u, 0x166au, 0x4ac9u, 0xae3bef4b5420e681uL)

val MenuModeEnd_Event_GUID: CValue<GUID> get() = guidOf(0x9ecd4c9fu, 0x80ddu, 0x47b8u, 0x82675aec06bb2cffuL)

val InputReachedTarget_Event_GUID: CValue<GUID> get() = guidOf(0x93ed549au, 0x549u, 0x40f0u, 0xbedb28e44f7de2a3uL)

val InputReachedOtherElement_Event_GUID: CValue<GUID> get() = guidOf(0xed201d8au, 0x4e6cu, 0x415eu, 0xa8742460c9b66ba8uL)

val InputDiscarded_Event_GUID: CValue<GUID> get() = guidOf(0x7f36c367u, 0x7b18u, 0x417cu, 0x97e39d58ddc944abuL)

val SystemAlert_Event_GUID: CValue<GUID> get() = guidOf(0xd271545du, 0x7a3au, 0x47a7u, 0x847481d29a2451c9uL)

val LiveRegionChanged_Event_GUID: CValue<GUID> get() = guidOf(0x102d5e90u, 0xe6a9u, 0x41b6u, 0xb1c5a9b1929d9510uL)

val HostedFragmentRootsInvalidated_Event_GUID: CValue<GUID> get() = guidOf(0xe6bdb03eu, 0x921u, 0x4ec5u, 0x8dcfeae877b0426buL)

val Drag_DragStart_Event_GUID: CValue<GUID> get() = guidOf(0x883a480bu, 0x3aa9u, 0x429du, 0x95e4d9c8d011f0dduL)

val Drag_DragCancel_Event_GUID: CValue<GUID> get() = guidOf(0xc3ede6fau, 0x3451u, 0x4e0fu, 0x9e71df9c280a4657uL)

val Drag_DragComplete_Event_GUID: CValue<GUID> get() = guidOf(0x38e96188u, 0xef1fu, 0x463eu, 0x91ca3a7792c29cafuL)

val DropTarget_DragEnter_Event_GUID: CValue<GUID> get() = guidOf(0xaad9319bu, 0x32cu, 0x4a88u, 0x961d1cf579581e34uL)

val DropTarget_DragLeave_Event_GUID: CValue<GUID> get() = guidOf(0xf82eb15u, 0x24a2u, 0x4988u, 0x9217de162aee272buL)

val DropTarget_Dropped_Event_GUID: CValue<GUID> get() = guidOf(0x622cead8u, 0x1edbu, 0x4a3du, 0xabbcbe2211ff68b5uL)

val StructuredMarkup_CompositionComplete_Event_GUID: CValue<GUID> get() = guidOf(0xc48a3c17u, 0x677au, 0x4047u, 0xa68dfc1257528aefuL)

val StructuredMarkup_Deleted_Event_GUID: CValue<GUID> get() = guidOf(0xf9d0a020u, 0xe1c1u, 0x4ecfu, 0xb9aa52efde7e41e1uL)

val StructuredMarkup_SelectionChanged_Event_GUID: CValue<GUID> get() = guidOf(0xa7c815f7u, 0xff9fu, 0x41c7u, 0xa3a7ab6cbfdb4903uL)

val Invoke_Pattern_GUID: CValue<GUID> get() = guidOf(0xd976c2fcu, 0x66eau, 0x4a6eu, 0xb28fc24c7546ad37uL)

val Selection_Pattern_GUID: CValue<GUID> get() = guidOf(0x66e3b7e8u, 0xd821u, 0x4d25u, 0x8761435d2c8b253fuL)

val Value_Pattern_GUID: CValue<GUID> get() = guidOf(0x17faad9eu, 0xc877u, 0x475bu, 0xb93377332779b637uL)

val RangeValue_Pattern_GUID: CValue<GUID> get() = guidOf(0x18b00d87u, 0xb1c9u, 0x476au, 0xbfbd5f0bdb926f63uL)

val Scroll_Pattern_GUID: CValue<GUID> get() = guidOf(0x895fa4b4u, 0x759du, 0x4c50u, 0x8e1503460672003cuL)

val ExpandCollapse_Pattern_GUID: CValue<GUID> get() = guidOf(0xae05efa2u, 0xf9d1u, 0x428au, 0x834c53a5c52f9b8buL)

val Grid_Pattern_GUID: CValue<GUID> get() = guidOf(0x260a2ccbu, 0x93a8u, 0x4e44u, 0xa4c13df397f2b02buL)

val GridItem_Pattern_GUID: CValue<GUID> get() = guidOf(0xf2d5c877u, 0xa462u, 0x4957u, 0xa2a52c96b303bc63uL)

val MultipleView_Pattern_GUID: CValue<GUID> get() = guidOf(0x547a6ae4u, 0x113fu, 0x47c4u, 0x850fdb4dfa466b1duL)

val Window_Pattern_GUID: CValue<GUID> get() = guidOf(0x27901735u, 0xc760u, 0x4994u, 0xad115919e606b110uL)

val SelectionItem_Pattern_GUID: CValue<GUID> get() = guidOf(0x9bc64eebu, 0x87c7u, 0x4b28u, 0x94bb4d9fa437b6efuL)

val Dock_Pattern_GUID: CValue<GUID> get() = guidOf(0x9cbaa846u, 0x83c8u, 0x428du, 0x827f7e6063fe0620uL)

val Table_Pattern_GUID: CValue<GUID> get() = guidOf(0xc415218eu, 0xa028u, 0x461eu, 0xaa928f925cf79351uL)

val TableItem_Pattern_GUID: CValue<GUID> get() = guidOf(0xdf1343bdu, 0x1888u, 0x4a29u, 0xa50cb92e6de37f6fuL)

val Text_Pattern_GUID: CValue<GUID> get() = guidOf(0x8615f05du, 0x7de5u, 0x44fdu, 0xa6792ca4b46033a8uL)

val Toggle_Pattern_GUID: CValue<GUID> get() = guidOf(0xb419760u, 0xe2f4u, 0x43ffu, 0x8c5f9457c82b56e9uL)

val Transform_Pattern_GUID: CValue<GUID> get() = guidOf(0x24b46fdbu, 0x587eu, 0x49f1u, 0x9c4ad8e98b664b7buL)

val ScrollItem_Pattern_GUID: CValue<GUID> get() = guidOf(0x4591d005u, 0xa803u, 0x4d5cu, 0xb4d58d2800f906a7uL)

val LegacyIAccessible_Pattern_GUID: CValue<GUID> get() = guidOf(0x54cc0a9fu, 0x3395u, 0x48afu, 0xba8d73f85690f3e0uL)

val ItemContainer_Pattern_GUID: CValue<GUID> get() = guidOf(0x3d13da0fu, 0x8b9au, 0x4a99u, 0x85fac5c9a69f1ed4uL)

val VirtualizedItem_Pattern_GUID: CValue<GUID> get() = guidOf(0xf510173eu, 0x2e71u, 0x45e9u, 0xa6e562f6ed8289d5uL)

val SynchronizedInput_Pattern_GUID: CValue<GUID> get() = guidOf(0x5c288a6u, 0xc47bu, 0x488bu, 0xb65333977a551b8buL)

val ObjectModel_Pattern_GUID: CValue<GUID> get() = guidOf(0x3e04acfeu, 0x8fcu, 0x47ecu, 0x96bc353fa3b34aa7uL)

val Annotation_Pattern_GUID: CValue<GUID> get() = guidOf(0xf6c72ad7u, 0x356cu, 0x4850u, 0x9291316f608a8c84uL)

val Text_Pattern2_GUID: CValue<GUID> get() = guidOf(0x498479a2u, 0x5b22u, 0x448du, 0xb6e4647490860698uL)

val TextEdit_Pattern_GUID: CValue<GUID> get() = guidOf(0x69f3ff89u, 0x5af9u, 0x4c75u, 0x9340f2de292e4591uL)

val CustomNavigation_Pattern_GUID: CValue<GUID> get() = guidOf(0xafea938au, 0x621eu, 0x4054u, 0xbb2c2f46114dac3fuL)

val Styles_Pattern_GUID: CValue<GUID> get() = guidOf(0x1ae62655u, 0xda72u, 0x4d60u, 0xa153e5aa6988e3bfuL)

val Spreadsheet_Pattern_GUID: CValue<GUID> get() = guidOf(0x6a5b24c9u, 0x9d1eu, 0x4b85u, 0x9e44c02e3169b10buL)

val SpreadsheetItem_Pattern_GUID: CValue<GUID> get() = guidOf(0x32cf83ffu, 0xf1a8u, 0x4a8cu, 0x8658d47ba74e20bauL)

val Tranform_Pattern2_GUID: CValue<GUID> get() = guidOf(0x8afcfd07u, 0xa369u, 0x44deu, 0x988b2f7ff49fb8a8uL)

val TextChild_Pattern_GUID: CValue<GUID> get() = guidOf(0x7533cab7u, 0x3bfeu, 0x41efu, 0x9e85e2638cbe169euL)

val Drag_Pattern_GUID: CValue<GUID> get() = guidOf(0xc0bee21fu, 0xccb3u, 0x4fedu, 0x995b114f6e3d2728uL)

val DropTarget_Pattern_GUID: CValue<GUID> get() = guidOf(0xbcbec56u, 0xbd34u, 0x4b7bu, 0x9fd52659905ea3dcuL)

val StructuredMarkup_Pattern_GUID: CValue<GUID> get() = guidOf(0xabbd0878u, 0x8665u, 0x4f5cu, 0x94fc36e7d8bb706buL)

val Button_Control_GUID: CValue<GUID> get() = guidOf(0x5a78e369u, 0xc6a1u, 0x4f33u, 0xa9d779f20d0c788euL)

val Calendar_Control_GUID: CValue<GUID> get() = guidOf(0x8913eb88u, 0xe5u, 0x46bcu, 0x8e4e14a786e165a1uL)

val CheckBox_Control_GUID: CValue<GUID> get() = guidOf(0xfb50f922u, 0xa3dbu, 0x49c0u, 0x8bc306dad55778e2uL)

val ComboBox_Control_GUID: CValue<GUID> get() = guidOf(0x54cb426cu, 0x2f33u, 0x4fffu, 0xaaa1aef60dac5debuL)

val Edit_Control_GUID: CValue<GUID> get() = guidOf(0x6504a5c8u, 0x2c86u, 0x4f87u, 0xae7b1abddc810cf9uL)

val Hyperlink_Control_GUID: CValue<GUID> get() = guidOf(0x8a56022cu, 0xb00du, 0x4d15u, 0x8ff05b6b266e5e02uL)

val Image_Control_GUID: CValue<GUID> get() = guidOf(0x2d3736e4u, 0x6b16u, 0x4c57u, 0xa962f93260a75243uL)

val ListItem_Control_GUID: CValue<GUID> get() = guidOf(0x7b3717f2u, 0x44d1u, 0x4a58u, 0x98a8f12a9b8f78e2uL)

val List_Control_GUID: CValue<GUID> get() = guidOf(0x9b149ee1u, 0x7ccau, 0x4cfcu, 0x9af1cac7bddd3031uL)

val Menu_Control_GUID: CValue<GUID> get() = guidOf(0x2e9b1440u, 0xea8u, 0x41fdu, 0xb374c1ea6f503cd1uL)

val MenuBar_Control_GUID: CValue<GUID> get() = guidOf(0xcc384250u, 0xe7bu, 0x4ae8u, 0x95aea08f261b52eeuL)

val MenuItem_Control_GUID: CValue<GUID> get() = guidOf(0xf45225d3u, 0xd0a0u, 0x49d8u, 0x98349a000d2aeddcuL)

val ProgressBar_Control_GUID: CValue<GUID> get() = guidOf(0x228c9f86u, 0xc36cu, 0x47bbu, 0x9fb6a5834bfc53a4uL)

val RadioButton_Control_GUID: CValue<GUID> get() = guidOf(0x3bdb49dbu, 0xfe2cu, 0x4483u, 0xb3e1e57f219440c6uL)

val ScrollBar_Control_GUID: CValue<GUID> get() = guidOf(0xdaf34b36u, 0x5065u, 0x4946u, 0xb22f92595fc0751auL)

val Slider_Control_GUID: CValue<GUID> get() = guidOf(0xb033c24bu, 0x3b35u, 0x4ceau, 0xb609763682fa660buL)

val Spinner_Control_GUID: CValue<GUID> get() = guidOf(0x60cc4b38u, 0x3cb1u, 0x4161u, 0xb442c6b726c17825uL)

val StatusBar_Control_GUID: CValue<GUID> get() = guidOf(0xd45e7d1bu, 0x5873u, 0x475fu, 0x95a40433e1f1b00auL)

val Tab_Control_GUID: CValue<GUID> get() = guidOf(0x38cd1f2du, 0x337au, 0x4bd2u, 0xa5e3adb469e30bd3uL)

val TabItem_Control_GUID: CValue<GUID> get() = guidOf(0x2c6a634fu, 0x921bu, 0x4e6eu, 0xb26e08fcb0798f4cuL)

val Text_Control_GUID: CValue<GUID> get() = guidOf(0xae9772dcu, 0xd331u, 0x4f09u, 0xbe207e6dfaf07b0auL)

val ToolBar_Control_GUID: CValue<GUID> get() = guidOf(0x8f06b751u, 0xe182u, 0x4e98u, 0x88932284543a7dceuL)

val ToolTip_Control_GUID: CValue<GUID> get() = guidOf(0x5ddc6d1u, 0x2137u, 0x4768u, 0x98ea73f52f7134f3uL)

val Tree_Control_GUID: CValue<GUID> get() = guidOf(0x7561349cu, 0xd241u, 0x43f4u, 0x9908b5f091bee611uL)

val TreeItem_Control_GUID: CValue<GUID> get() = guidOf(0x62c9feb9u, 0x8ffcu, 0x4878u, 0xa3a496b030315c18uL)

val Custom_Control_GUID: CValue<GUID> get() = guidOf(0xf29ea0c3u, 0xadb7u, 0x430au, 0xba90e52c7313e6eduL)

val Group_Control_GUID: CValue<GUID> get() = guidOf(0xad50aa1cu, 0xe8c8u, 0x4774u, 0xae1bdd86df0b3bdcuL)

val Thumb_Control_GUID: CValue<GUID> get() = guidOf(0x701ca877u, 0xe310u, 0x4dd6u, 0xb644797e4faea213uL)

val DataGrid_Control_GUID: CValue<GUID> get() = guidOf(0x84b783afu, 0xd103u, 0x4b0au, 0x8415e73942410f4buL)

val DataItem_Control_GUID: CValue<GUID> get() = guidOf(0xa0177842u, 0xd94fu, 0x42a5u, 0x814b6068addc8da5uL)

val Document_Control_GUID: CValue<GUID> get() = guidOf(0x3cd6bb6fu, 0x6f08u, 0x4562u, 0xb229e4e2fc7a9eb4uL)

val SplitButton_Control_GUID: CValue<GUID> get() = guidOf(0x7011f01fu, 0x4aceu, 0x4901u, 0xb461920a6f1ca650uL)

val Window_Control_GUID: CValue<GUID> get() = guidOf(0xe13a7242u, 0xf462u, 0x4f4du, 0xaec153b28d6c3290uL)

val Pane_Control_GUID: CValue<GUID> get() = guidOf(0x5c2b3f5bu, 0x9182u, 0x42a3u, 0x8dec8c04c1ee634duL)

val Header_Control_GUID: CValue<GUID> get() = guidOf(0x5b90cbceu, 0x78fbu, 0x4614u, 0x82b6554d74718e67uL)

val HeaderItem_Control_GUID: CValue<GUID> get() = guidOf(0xe6bc12cbu, 0x7c8eu, 0x49cfu, 0xb1684a93a32bebb0uL)

val Table_Control_GUID: CValue<GUID> get() = guidOf(0x773bfa0eu, 0x5bc4u, 0x4debu, 0x921bde7b3206229euL)

val TitleBar_Control_GUID: CValue<GUID> get() = guidOf(0x98aa55bfu, 0x3bb0u, 0x4b65u, 0x836e2ea30dbc171fuL)

val Separator_Control_GUID: CValue<GUID> get() = guidOf(0x8767eba3u, 0x2a63u, 0x4ab0u, 0xac8daa50e23de978uL)

val SemanticZoom_Control_GUID: CValue<GUID> get() = guidOf(0x5fd34a43u, 0x61eu, 0x42c8u, 0xb5899dccf74bc43auL)

val AppBar_Control_GUID: CValue<GUID> get() = guidOf(0x6114908du, 0xcc02u, 0x4d37u, 0x875bb530c7139554uL)

val Text_AnimationStyle_Attribute_GUID: CValue<GUID> get() = guidOf(0x628209f0u, 0x7c9au, 0x4d57u, 0xbe641f1836571ff5uL)

val Text_BackgroundColor_Attribute_GUID: CValue<GUID> get() = guidOf(0xfdc49a07u, 0x583du, 0x4f17u, 0xad2777fc832a3c0buL)

val Text_BulletStyle_Attribute_GUID: CValue<GUID> get() = guidOf(0xc1097c90u, 0xd5c4u, 0x4237u, 0x97813bec8ba54e48uL)

val Text_CapStyle_Attribute_GUID: CValue<GUID> get() = guidOf(0xfb059c50u, 0x92ccu, 0x49a5u, 0xba8f0aa872bba2f3uL)

val Text_Culture_Attribute_GUID: CValue<GUID> get() = guidOf(0xc2025af9u, 0xa42du, 0x4cedu, 0xa1fbc6746315222euL)

val Text_FontName_Attribute_GUID: CValue<GUID> get() = guidOf(0x64e63ba8u, 0xf2e5u, 0x476eu, 0xa4771734feaaf726uL)

val Text_FontSize_Attribute_GUID: CValue<GUID> get() = guidOf(0xdc5eeeffu, 0x506u, 0x4673u, 0x93f2377e4a8e01f1uL)

val Text_FontWeight_Attribute_GUID: CValue<GUID> get() = guidOf(0x6fc02359u, 0xb316u, 0x4f5fu, 0xb401f1ce55741853uL)

val Text_ForegroundColor_Attribute_GUID: CValue<GUID> get() = guidOf(0x72d1c95du, 0x5e60u, 0x471au, 0x96b16c1b3b77a436uL)

val Text_HorizontalTextAlignment_Attribute_GUID: CValue<GUID> get() = guidOf(0x4ea6161u, 0xfba3u, 0x477au, 0x952abb326d026a5buL)

val Text_IndentationFirstLine_Attribute_GUID: CValue<GUID> get() = guidOf(0x206f9ad5u, 0xc1d3u, 0x424au, 0x81826da9a7f3d632uL)

val Text_IndentationLeading_Attribute_GUID: CValue<GUID> get() = guidOf(0x5cf66bacu, 0x2d45u, 0x4a4bu, 0xb6c9f7221d2815b0uL)

val Text_IndentationTrailing_Attribute_GUID: CValue<GUID> get() = guidOf(0x97ff6c0fu, 0x1ce4u, 0x408au, 0xb67b94d83eb69bf2uL)

val Text_IsHidden_Attribute_GUID: CValue<GUID> get() = guidOf(0x360182fbu, 0xbdd7u, 0x47f6u, 0xab6919e33f8a3344uL)

val Text_IsItalic_Attribute_GUID: CValue<GUID> get() = guidOf(0xfce12a56u, 0x1336u, 0x4a34u, 0x96631bab47239320uL)

val Text_IsReadOnly_Attribute_GUID: CValue<GUID> get() = guidOf(0xa738156bu, 0xca3eu, 0x495eu, 0x9514833c440feb11uL)

val Text_IsSubscript_Attribute_GUID: CValue<GUID> get() = guidOf(0xf0ead858u, 0x8f53u, 0x413cu, 0x873f1a7d7f5e0de4uL)

val Text_IsSuperscript_Attribute_GUID: CValue<GUID> get() = guidOf(0xda706ee4u, 0xb3aau, 0x4645u, 0xa41fcd25157dea76uL)

val Text_MarginBottom_Attribute_GUID: CValue<GUID> get() = guidOf(0x7ee593c4u, 0x72b4u, 0x4cacu, 0x92713ed24b0e4d42uL)

val Text_MarginLeading_Attribute_GUID: CValue<GUID> get() = guidOf(0x9e9242d0u, 0x5ed0u, 0x4900u, 0x8e8aeecc03835afcuL)

val Text_MarginTop_Attribute_GUID: CValue<GUID> get() = guidOf(0x683d936fu, 0xc9b9u, 0x4a9au, 0xb3d9d20d33311e2auL)

val Text_MarginTrailing_Attribute_GUID: CValue<GUID> get() = guidOf(0xaf522f98u, 0x999du, 0x40afu, 0xa5b20169d0342002uL)

val Text_OutlineStyles_Attribute_GUID: CValue<GUID> get() = guidOf(0x5b675b27u, 0xdb89u, 0x46feu, 0x970c614d523bb97duL)

val Text_OverlineColor_Attribute_GUID: CValue<GUID> get() = guidOf(0x83ab383au, 0xfd43u, 0x40dau, 0xab3eecf8165cbb6duL)

val Text_OverlineStyle_Attribute_GUID: CValue<GUID> get() = guidOf(0xa234d66u, 0x617eu, 0x427fu, 0x871de1ff1e0c213fuL)

val Text_StrikethroughColor_Attribute_GUID: CValue<GUID> get() = guidOf(0xbfe15a18u, 0x8c41u, 0x4c5au, 0x9a0b04af0e07f487uL)

val Text_StrikethroughStyle_Attribute_GUID: CValue<GUID> get() = guidOf(0x72913ef1u, 0xda00u, 0x4f01u, 0x899cac5a8577a307uL)

val Text_Tabs_Attribute_GUID: CValue<GUID> get() = guidOf(0x2e68d00bu, 0x92feu, 0x42d8u, 0x899aa784aa4454a1uL)

val Text_TextFlowDirections_Attribute_GUID: CValue<GUID> get() = guidOf(0x8bdf8739u, 0xf420u, 0x423eu, 0xaf7720a5d973a907uL)

val Text_UnderlineColor_Attribute_GUID: CValue<GUID> get() = guidOf(0xbfa12c73u, 0xfde2u, 0x4473u, 0xbf641036d6aa0f45uL)

val Text_UnderlineStyle_Attribute_GUID: CValue<GUID> get() = guidOf(0x5f3b21c0u, 0xede4u, 0x44bdu, 0x9c363853038cbfebuL)

val Text_AnnotationTypes_Attribute_GUID: CValue<GUID> get() = guidOf(0xad2eb431u, 0xee4eu, 0x4be1u, 0xa7ba5559155a73efuL)

val Text_AnnotationObjects_Attribute_GUID: CValue<GUID> get() = guidOf(0xff41cf68u, 0xe7abu, 0x40b9u, 0x8c7272a8ed94017duL)

val Text_StyleName_Attribute_GUID: CValue<GUID> get() = guidOf(0x22c9e091u, 0x4d66u, 0x45d8u, 0xa828737bab4c98a7uL)

val Text_StyleId_Attribute_GUID: CValue<GUID> get() = guidOf(0x14c300deu, 0xc32bu, 0x449bu, 0xab7cb0e0789aea5duL)

val Text_Link_Attribute_GUID: CValue<GUID> get() = guidOf(0xb38ef51du, 0x9e8du, 0x4e46u, 0x914456ebe177329buL)

val Text_IsActive_Attribute_GUID: CValue<GUID> get() = guidOf(0xf5a4e533u, 0xe1b8u, 0x436bu, 0x935db57aa3f558c4uL)

val Text_SelectionActiveEnd_Attribute_GUID: CValue<GUID> get() = guidOf(0x1f668cc3u, 0x9bbfu, 0x416bu, 0xb0a2f89f86f6612cuL)

val Text_CaretPosition_Attribute_GUID: CValue<GUID> get() = guidOf(0xb227b131u, 0x9889u, 0x4752u, 0xa91b733efdc5c5a0uL)

val Text_CaretBidiMode_Attribute_GUID: CValue<GUID> get() = guidOf(0x929ee7a6u, 0x51d3u, 0x4715u, 0x96dcb694fa24a168uL)

val Text_BeforeParagraphSpacing_Attribute_GUID: CValue<GUID> get() = guidOf(0xbe7b0ab1u, 0xc822u, 0x4a24u, 0x85e9c8f2650fc79cuL)

val Text_AfterParagraphSpacing_Attribute_GUID: CValue<GUID> get() = guidOf(0x588cbb38u, 0xe62fu, 0x497cu, 0xb5d1ccdf0ee823d8uL)

val Text_LineSpacing_Attribute_GUID: CValue<GUID> get() = guidOf(0x63ff70aeu, 0xd943u, 0x4b47u, 0x8ab7a7a033d3214buL)

val Text_BeforeSpacing_Attribute_GUID: CValue<GUID> get() = guidOf(0xbe7b0ab1u, 0xc822u, 0x4a24u, 0x85e9c8f2650fc79cuL)

val Text_AfterSpacing_Attribute_GUID: CValue<GUID> get() = guidOf(0x588cbb38u, 0xe62fu, 0x497cu, 0xb5d1ccdf0ee823d8uL)

val Text_SayAsInterpretAs_Attribute_GUID: CValue<GUID> get() = guidOf(0xb38ad6acu, 0xeee1u, 0x4b6eu, 0x88cc014cefa93fcbuL)

val TextEdit_TextChanged_Event_GUID: CValue<GUID> get() = guidOf(0x120b0308u, 0xec22u, 0x4eb8u, 0x9c989867cda1b165uL)

val TextEdit_ConversionTargetChanged_Event_GUID: CValue<GUID> get() = guidOf(0x3388c183u, 0xed4fu, 0x4c8bu, 0x9baa364d51d8847fuL)

val Changes_Event_GUID: CValue<GUID> get() = guidOf(0x7df26714u, 0x614fu, 0x4e05u, 0x9488716c5ba19436uL)

val Annotation_Custom_GUID: CValue<GUID> get() = guidOf(0x9ec82750u, 0x3931u, 0x4952u, 0x85bc1dbff78a43e3uL)

val Annotation_SpellingError_GUID: CValue<GUID> get() = guidOf(0xae85567eu, 0x9eceu, 0x423fu, 0x81b796c43d53e50euL)

val Annotation_GrammarError_GUID: CValue<GUID> get() = guidOf(0x757a048du, 0x4518u, 0x41c6u, 0x854cdc009b7cfb53uL)

val Annotation_Comment_GUID: CValue<GUID> get() = guidOf(0xfd2fda30u, 0x26b3u, 0x4c06u, 0x8bc798f1532e46fduL)

val Annotation_FormulaError_GUID: CValue<GUID> get() = guidOf(0x95611982u, 0xcabu, 0x46d5u, 0xa2f0e30d1905f8bfuL)

val Annotation_TrackChanges_GUID: CValue<GUID> get() = guidOf(0x21e6e888u, 0xdc14u, 0x4016u, 0xac27190553c8c470uL)

val Annotation_Header_GUID: CValue<GUID> get() = guidOf(0x867b409bu, 0xb216u, 0x4472u, 0xa219525e310681f8uL)

val Annotation_Footer_GUID: CValue<GUID> get() = guidOf(0xcceab046u, 0x1833u, 0x47aau, 0x8080701ed0b0c832uL)

val Annotation_Highlighted_GUID: CValue<GUID> get() = guidOf(0x757c884eu, 0x8083u, 0x4081u, 0x8b9ce87f5072f0e4uL)

val Annotation_Endnote_GUID: CValue<GUID> get() = guidOf(0x7565725cu, 0x2d99u, 0x4839u, 0x960d33d3b866aba5uL)

val Annotation_Footnote_GUID: CValue<GUID> get() = guidOf(0x3de10e21u, 0x4125u, 0x42dbu, 0x8620be8083080624uL)

val Annotation_InsertionChange_GUID: CValue<GUID> get() = guidOf(0xdbeb3a6u, 0xdf15u, 0x4164u, 0xa3c0e21a8ce931c4uL)

val Annotation_DeletionChange_GUID: CValue<GUID> get() = guidOf(0xbe3d5b05u, 0x951du, 0x42e7u, 0x901dadc8c2cf34d0uL)

val Annotation_MoveChange_GUID: CValue<GUID> get() = guidOf(0x9da587ebu, 0x23e5u, 0x4490u, 0xb3851a22ddc8b187uL)

val Annotation_FormatChange_GUID: CValue<GUID> get() = guidOf(0xeb247345u, 0xd4f1u, 0x41ceu, 0x8e52f79b69635e48uL)

val Annotation_UnsyncedChange_GUID: CValue<GUID> get() = guidOf(0x1851116au, 0xe47u, 0x4b30u, 0x8cb5d7dae4fbcd1buL)

val Annotation_EditingLockedChange_GUID: CValue<GUID> get() = guidOf(0xc31f3e1cu, 0x7423u, 0x4dacu, 0x834841f099ff6f64uL)

val Annotation_ExternalChange_GUID: CValue<GUID> get() = guidOf(0x75a05b31u, 0x5f11u, 0x42fdu, 0x887ddfa010db2392uL)

val Annotation_ConflictingChange_GUID: CValue<GUID> get() = guidOf(0x98af8802u, 0x517cu, 0x459fu, 0xaf13016d3fab877euL)

val Annotation_Author_GUID: CValue<GUID> get() = guidOf(0xf161d3a7u, 0xf81bu, 0x4128u, 0xb17f71f690914520uL)

val Annotation_AdvancedProofingIssue_GUID: CValue<GUID> get() = guidOf(0xdac7b72cu, 0xc0f2u, 0x4b84u, 0xb90d5fafc0f0ef1cuL)

val Annotation_DataValidationError_GUID: CValue<GUID> get() = guidOf(0xc8649fa8u, 0x9775u, 0x437eu, 0xad46e709d93c2343uL)

val Annotation_CircularReferenceError_GUID: CValue<GUID> get() = guidOf(0x25bd9cf4u, 0x1745u, 0x4659u, 0xba67727f0318c616uL)

val Annotation_Mathematics_GUID: CValue<GUID> get() = guidOf(0xeaab634bu, 0x26d0u, 0x40c1u, 0x807357ca1c633c9buL)

val Annotation_Sensitive_GUID: CValue<GUID> get() = guidOf(0x37f4c04fu, 0xf12u, 0x4464u, 0x929c828fd15292e3uL)

val Changes_Summary_GUID: CValue<GUID> get() = guidOf(0x313d65a6u, 0xe60fu, 0x4d62u, 0x986155afd728d207uL)

val StyleId_Custom_GUID: CValue<GUID> get() = guidOf(0xef2edd3eu, 0xa999u, 0x4b7cu, 0xa37809bbd52a3516uL)

val StyleId_Heading1_GUID: CValue<GUID> get() = guidOf(0x7f7e8f69u, 0x6866u, 0x4621u, 0x930c9a5d0ca5961cuL)

val StyleId_Heading2_GUID: CValue<GUID> get() = guidOf(0xbaa9b241u, 0x5c69u, 0x469du, 0x85ad474737b52b14uL)

val StyleId_Heading3_GUID: CValue<GUID> get() = guidOf(0xbf8be9d2u, 0xd8b8u, 0x4ec5u, 0x8c529cfb0d035970uL)

val StyleId_Heading4_GUID: CValue<GUID> get() = guidOf(0x8436ffc0u, 0x9578u, 0x45fcu, 0x83a4ff40053315dduL)

val StyleId_Heading5_GUID: CValue<GUID> get() = guidOf(0x909f424du, 0xdbfu, 0x406eu, 0x97bb4e773d9798f7uL)

val StyleId_Heading6_GUID: CValue<GUID> get() = guidOf(0x89d23459u, 0x5d5bu, 0x4824u, 0xa42011d3ed82e40fuL)

val StyleId_Heading7_GUID: CValue<GUID> get() = guidOf(0xa3790473u, 0xe9aeu, 0x422du, 0xb8e33b675c6181a4uL)

val StyleId_Heading8_GUID: CValue<GUID> get() = guidOf(0x2bc14145u, 0xa40cu, 0x4881u, 0x84aef2235685380cuL)

val StyleId_Heading9_GUID: CValue<GUID> get() = guidOf(0xc70d9133u, 0xbb2au, 0x43d3u, 0x8ac633657884b0f0uL)

val StyleId_Title_GUID: CValue<GUID> get() = guidOf(0x15d8201au, 0xffcfu, 0x481fu, 0xb0a130b63be98f07uL)

val StyleId_Subtitle_GUID: CValue<GUID> get() = guidOf(0xb5d9fc17u, 0x5d6fu, 0x4420u, 0xb4397cb19ad434e2uL)

val StyleId_Normal_GUID: CValue<GUID> get() = guidOf(0xcd14d429u, 0xe45eu, 0x4475u, 0xa1c57f9e6be96ebauL)

val StyleId_Emphasis_GUID: CValue<GUID> get() = guidOf(0xca6e7dbeu, 0x355eu, 0x4820u, 0x95a0925f041d3470uL)

val StyleId_Quote_GUID: CValue<GUID> get() = guidOf(0x5d1c21eau, 0x8195u, 0x4f6cu, 0x87ea5dabece64c1duL)

val StyleId_BulletedList_GUID: CValue<GUID> get() = guidOf(0x5963ed64u, 0x6426u, 0x4632u, 0x8cafa32ad402d91auL)

val StyleId_NumberedList_GUID: CValue<GUID> get() = guidOf(0x1e96dbd5u, 0x64c3u, 0x43d0u, 0xb1eeb53b06e3eddfuL)

val Notification_Event_GUID: CValue<GUID> get() = guidOf(0x72c5a2f7u, 0x9788u, 0x480fu, 0xb8eb4dee00f6186fuL)

val SID_IsUIAutomationObject: CValue<GUID> get() = guidOf(0xb96fdb85u, 0x7204u, 0x4724u, 0x842bc7059dedb9d0uL)

val SID_ControlElementProvider: CValue<GUID> get() = guidOf(0xf4791d68u, 0xe254u, 0x4ba3u, 0x9a5326a5c5497946uL)

val IsSelectionPattern2Available_Property_GUID: CValue<GUID> get() = guidOf(0x490806fbu, 0x6e89u, 0x4a47u, 0x8319d266e511f021uL)

val Selection2_FirstSelectedItem_Property_GUID: CValue<GUID> get() = guidOf(0xcc24ea67u, 0x369cu, 0x4e55u, 0x9ff738da69540c29uL)

val Selection2_LastSelectedItem_Property_GUID: CValue<GUID> get() = guidOf(0xcf7bda90u, 0x2d83u, 0x49f8u, 0x860c9ce394cf89b4uL)

val Selection2_CurrentSelectedItem_Property_GUID: CValue<GUID> get() = guidOf(0x34257c26u, 0x83b5u, 0x41a6u, 0x939cae841c136236uL)

val Selection2_ItemCount_Property_GUID: CValue<GUID> get() = guidOf(0xbb49eb9fu, 0x456du, 0x4048u, 0xb5919c2026b84636uL)

val Selection_Pattern2_GUID: CValue<GUID> get() = guidOf(0xfba25cabu, 0xab98u, 0x49f7u, 0xa7dcfe539dc15be7uL)

val HeadingLevel_Property_GUID: CValue<GUID> get() = guidOf(0x29084272u, 0xaaafu, 0x4a30u, 0x87963c12f62b6bbbuL)

val IsDialog_Property_GUID: CValue<GUID> get() = guidOf(0x9d0dfb9bu, 0x8436u, 0x4501u, 0xbbbbe534a4fb3b3fuL)

const val UIA_IAFP_DEFAULT: UInt = 0x0u

const val UIA_IAFP_UNWRAP_BRIDGE: UInt = 0x1u

const val UIA_PFIA_DEFAULT: UInt = 0x0u

const val UIA_PFIA_UNWRAP_BRIDGE: UInt = 0x1u

const val UIA_ScrollPatternNoScroll: Double = -1.0

fun LresultFromObject(riid: CPointer<*>?, wParam: ULong, punk: CPointer<*>?): Long = proc(procs, 0, "OLEACC.dll", "LresultFromObject").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(riid), wParam.toLong(), address(punk))

fun LresultFromObject(riid: CValuesRef<*>?, wParam: ULong, punk: CValuesRef<*>?): Long = memScoped { LresultFromObject(riid?.getPointer(this), wParam, punk?.getPointer(this)) }

fun ObjectFromLresult(lResult: Long, riid: CPointer<*>?, wParam: ULong, ppvObject: CPointer<*>?): Int = proc(procs, 1, "OLEACC.dll", "ObjectFromLresult").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(lResult, address(riid), wParam.toLong(), address(ppvObject))

fun ObjectFromLresult(lResult: Long, riid: CValuesRef<*>?, wParam: ULong, ppvObject: CValuesRef<*>?): Int = memScoped { ObjectFromLresult(lResult, riid?.getPointer(this), wParam, ppvObject?.getPointer(this)) }

fun WindowFromAccessibleObject(param0: CPointer<*>?, phwnd: CPointer<*>?): Int = proc(procs, 2, "OLEACC.dll", "WindowFromAccessibleObject").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(param0), address(phwnd))

fun WindowFromAccessibleObject(param0: CValuesRef<*>?, phwnd: CValuesRef<*>?): Int = memScoped { WindowFromAccessibleObject(param0?.getPointer(this), phwnd?.getPointer(this)) }

fun AccessibleObjectFromWindow(hwnd: CPointer<*>?, dwId: UInt, riid: CPointer<*>?, ppvObject: CPointer<*>?): Int = proc(procs, 3, "OLEACC.dll", "AccessibleObjectFromWindow").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hwnd), dwId.toInt(), address(riid), address(ppvObject))

fun AccessibleObjectFromWindow(hwnd: CValuesRef<*>?, dwId: UInt, riid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { AccessibleObjectFromWindow(hwnd?.getPointer(this), dwId, riid?.getPointer(this), ppvObject?.getPointer(this)) }

fun AccessibleObjectFromEvent(hwnd: CPointer<*>?, dwId: UInt, dwChildId: UInt, ppacc: CPointer<*>?, pvarChild: CPointer<*>?): Int = proc(procs, 4, "OLEACC.dll", "AccessibleObjectFromEvent").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hwnd), dwId.toInt(), dwChildId.toInt(), address(ppacc), address(pvarChild))

fun AccessibleObjectFromEvent(hwnd: CValuesRef<*>?, dwId: UInt, dwChildId: UInt, ppacc: CValuesRef<*>?, pvarChild: CValuesRef<*>?): Int = memScoped { AccessibleObjectFromEvent(hwnd?.getPointer(this), dwId, dwChildId, ppacc?.getPointer(this), pvarChild?.getPointer(this)) }

fun AccessibleObjectFromPoint(ptScreen: CValue<platform.windows.POINT>, ppacc: CPointer<*>?, pvarChild: CPointer<*>?): Int = memScoped { proc(procs, 5, "OLEACC.dll", "AccessibleObjectFromPoint").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(byValue(ptScreen.getPointer(this), sizeOf<platform.windows.POINT>()), address(ppacc), address(pvarChild)) }

fun AccessibleObjectFromPoint(ptScreen: CValue<platform.windows.POINT>, ppacc: CValuesRef<*>?, pvarChild: CValuesRef<*>?): Int = memScoped { AccessibleObjectFromPoint(ptScreen, ppacc?.getPointer(this), pvarChild?.getPointer(this)) }

fun AccessibleChildren(paccContainer: CPointer<*>?, iChildStart: Int, cChildren: Int, rgvarChildren: CPointer<*>?, pcObtained: CPointer<*>?): Int = proc(procs, 6, "OLEACC.dll", "AccessibleChildren").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(paccContainer), iChildStart, cChildren, address(rgvarChildren), address(pcObtained))

fun AccessibleChildren(paccContainer: CValuesRef<*>?, iChildStart: Int, cChildren: Int, rgvarChildren: CValuesRef<*>?, pcObtained: CValuesRef<*>?): Int = memScoped { AccessibleChildren(paccContainer?.getPointer(this), iChildStart, cChildren, rgvarChildren?.getPointer(this), pcObtained?.getPointer(this)) }

fun GetRoleTextA(lRole: UInt, lpszRole: CPointer<*>?, cchRoleMax: UInt): UInt = proc(procs, 7, "OLEACC.dll", "GetRoleTextA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(lRole.toInt(), address(lpszRole), cchRoleMax.toInt()).toUInt()

fun GetRoleTextA(lRole: UInt, lpszRole: CValuesRef<*>?, cchRoleMax: UInt): UInt = memScoped { GetRoleTextA(lRole, lpszRole?.getPointer(this), cchRoleMax) }

fun GetRoleTextW(lRole: UInt, lpszRole: CPointer<*>?, cchRoleMax: UInt): UInt = proc(procs, 8, "OLEACC.dll", "GetRoleTextW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(lRole.toInt(), address(lpszRole), cchRoleMax.toInt()).toUInt()

fun GetRoleTextW(lRole: UInt, lpszRole: CValuesRef<*>?, cchRoleMax: UInt): UInt = memScoped { GetRoleTextW(lRole, lpszRole?.getPointer(this), cchRoleMax) }

fun GetStateTextA(lStateBit: UInt, lpszState: CPointer<*>?, cchState: UInt): UInt = proc(procs, 9, "OLEACC.dll", "GetStateTextA").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(lStateBit.toInt(), address(lpszState), cchState.toInt()).toUInt()

fun GetStateTextA(lStateBit: UInt, lpszState: CValuesRef<*>?, cchState: UInt): UInt = memScoped { GetStateTextA(lStateBit, lpszState?.getPointer(this), cchState) }

fun GetStateTextW(lStateBit: UInt, lpszState: CPointer<*>?, cchState: UInt): UInt = proc(procs, 10, "OLEACC.dll", "GetStateTextW").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(lStateBit.toInt(), address(lpszState), cchState.toInt()).toUInt()

fun GetStateTextW(lStateBit: UInt, lpszState: CValuesRef<*>?, cchState: UInt): UInt = memScoped { GetStateTextW(lStateBit, lpszState?.getPointer(this), cchState) }

fun GetOleaccVersionInfo(pVer: CPointer<*>?, pBuild: CPointer<*>?): Unit = proc(procs, 11, "OLEACC.dll", "GetOleaccVersionInfo").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(pVer), address(pBuild))

fun GetOleaccVersionInfo(pVer: CValuesRef<*>?, pBuild: CValuesRef<*>?): Unit = memScoped { GetOleaccVersionInfo(pVer?.getPointer(this), pBuild?.getPointer(this)) }

fun CreateStdAccessibleObject(hwnd: CPointer<*>?, idObject: Int, riid: CPointer<*>?, ppvObject: CPointer<*>?): Int = proc(procs, 12, "OLEACC.dll", "CreateStdAccessibleObject").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hwnd), idObject, address(riid), address(ppvObject))

fun CreateStdAccessibleObject(hwnd: CValuesRef<*>?, idObject: Int, riid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { CreateStdAccessibleObject(hwnd?.getPointer(this), idObject, riid?.getPointer(this), ppvObject?.getPointer(this)) }

fun CreateStdAccessibleProxyA(hwnd: CPointer<*>?, pClassName: CPointer<*>?, idObject: Int, riid: CPointer<*>?, ppvObject: CPointer<*>?): Int = proc(procs, 13, "OLEACC.dll", "CreateStdAccessibleProxyA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hwnd), address(pClassName), idObject, address(riid), address(ppvObject))

fun CreateStdAccessibleProxyA(hwnd: CValuesRef<*>?, pClassName: CValuesRef<*>?, idObject: Int, riid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { CreateStdAccessibleProxyA(hwnd?.getPointer(this), pClassName?.getPointer(this), idObject, riid?.getPointer(this), ppvObject?.getPointer(this)) }

fun CreateStdAccessibleProxyW(hwnd: CPointer<*>?, pClassName: CPointer<*>?, idObject: Int, riid: CPointer<*>?, ppvObject: CPointer<*>?): Int = proc(procs, 14, "OLEACC.dll", "CreateStdAccessibleProxyW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hwnd), address(pClassName), idObject, address(riid), address(ppvObject))

fun CreateStdAccessibleProxyW(hwnd: CValuesRef<*>?, pClassName: CValuesRef<*>?, idObject: Int, riid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { CreateStdAccessibleProxyW(hwnd?.getPointer(this), pClassName?.getPointer(this), idObject, riid?.getPointer(this), ppvObject?.getPointer(this)) }

fun AccSetRunningUtilityState(hwndApp: CPointer<*>?, dwUtilityStateMask: UInt, dwUtilityState: UInt): Int = proc(procs, 15, "OLEACC.dll", "AccSetRunningUtilityState").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hwndApp), dwUtilityStateMask.toInt(), dwUtilityState.toInt())

fun AccSetRunningUtilityState(hwndApp: CValuesRef<*>?, dwUtilityStateMask: UInt, dwUtilityState: UInt): Int = memScoped { AccSetRunningUtilityState(hwndApp?.getPointer(this), dwUtilityStateMask, dwUtilityState) }

fun AccNotifyTouchInteraction(hwndApp: CPointer<*>?, hwndTarget: CPointer<*>?, ptTarget: CValue<platform.windows.POINT>): Int = memScoped { proc(procs, 16, "OLEACC.dll", "AccNotifyTouchInteraction").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hwndApp), address(hwndTarget), byValue(ptTarget.getPointer(this), sizeOf<platform.windows.POINT>())) }

fun AccNotifyTouchInteraction(hwndApp: CValuesRef<*>?, hwndTarget: CValuesRef<*>?, ptTarget: CValue<platform.windows.POINT>): Int = memScoped { AccNotifyTouchInteraction(hwndApp?.getPointer(this), hwndTarget?.getPointer(this), ptTarget) }

fun UiaGetErrorDescription(pDescription: CPointer<*>?): Int = proc(procs, 17, "UIAutomationCore.dll", "UiaGetErrorDescription").toCPointer<CFunction<(Long) -> Int>>()!!(address(pDescription))

fun UiaGetErrorDescription(pDescription: CValuesRef<*>?): Int = memScoped { UiaGetErrorDescription(pDescription?.getPointer(this)) }

fun UiaHUiaNodeFromVariant(pvar: CPointer<*>?, phnode: CPointer<*>?): Int = proc(procs, 18, "UIAutomationCore.dll", "UiaHUiaNodeFromVariant").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pvar), address(phnode))

fun UiaHUiaNodeFromVariant(pvar: CValuesRef<*>?, phnode: CValuesRef<*>?): Int = memScoped { UiaHUiaNodeFromVariant(pvar?.getPointer(this), phnode?.getPointer(this)) }

fun UiaHPatternObjectFromVariant(pvar: CPointer<*>?, phobj: CPointer<*>?): Int = proc(procs, 19, "UIAutomationCore.dll", "UiaHPatternObjectFromVariant").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pvar), address(phobj))

fun UiaHPatternObjectFromVariant(pvar: CValuesRef<*>?, phobj: CValuesRef<*>?): Int = memScoped { UiaHPatternObjectFromVariant(pvar?.getPointer(this), phobj?.getPointer(this)) }

fun UiaHTextRangeFromVariant(pvar: CPointer<*>?, phtextrange: CPointer<*>?): Int = proc(procs, 20, "UIAutomationCore.dll", "UiaHTextRangeFromVariant").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pvar), address(phtextrange))

fun UiaHTextRangeFromVariant(pvar: CValuesRef<*>?, phtextrange: CValuesRef<*>?): Int = memScoped { UiaHTextRangeFromVariant(pvar?.getPointer(this), phtextrange?.getPointer(this)) }

fun UiaNodeRelease(hnode: CPointer<*>?): Int = proc(procs, 21, "UIAutomationCore.dll", "UiaNodeRelease").toCPointer<CFunction<(Long) -> Int>>()!!(address(hnode))

fun UiaNodeRelease(hnode: CValuesRef<*>?): Int = memScoped { UiaNodeRelease(hnode?.getPointer(this)) }

fun UiaGetPropertyValue(hnode: CPointer<*>?, propertyId: Int, pValue: CPointer<*>?): Int = proc(procs, 22, "UIAutomationCore.dll", "UiaGetPropertyValue").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hnode), propertyId, address(pValue))

fun UiaGetPropertyValue(hnode: CValuesRef<*>?, propertyId: Int, pValue: CValuesRef<*>?): Int = memScoped { UiaGetPropertyValue(hnode?.getPointer(this), propertyId, pValue?.getPointer(this)) }

fun UiaGetPatternProvider(hnode: CPointer<*>?, patternId: Int, phobj: CPointer<*>?): Int = proc(procs, 23, "UIAutomationCore.dll", "UiaGetPatternProvider").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hnode), patternId, address(phobj))

fun UiaGetPatternProvider(hnode: CValuesRef<*>?, patternId: Int, phobj: CValuesRef<*>?): Int = memScoped { UiaGetPatternProvider(hnode?.getPointer(this), patternId, phobj?.getPointer(this)) }

fun UiaGetRuntimeId(hnode: CPointer<*>?, pruntimeId: CPointer<*>?): Int = proc(procs, 24, "UIAutomationCore.dll", "UiaGetRuntimeId").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hnode), address(pruntimeId))

fun UiaGetRuntimeId(hnode: CValuesRef<*>?, pruntimeId: CValuesRef<*>?): Int = memScoped { UiaGetRuntimeId(hnode?.getPointer(this), pruntimeId?.getPointer(this)) }

fun UiaSetFocus(hnode: CPointer<*>?): Int = proc(procs, 25, "UIAutomationCore.dll", "UiaSetFocus").toCPointer<CFunction<(Long) -> Int>>()!!(address(hnode))

fun UiaSetFocus(hnode: CValuesRef<*>?): Int = memScoped { UiaSetFocus(hnode?.getPointer(this)) }

fun UiaNavigate(hnode: CPointer<*>?, direction: Int, pCondition: CPointer<*>?, pRequest: CPointer<*>?, ppRequestedData: CPointer<*>?, ppTreeStructure: CPointer<*>?): Int = proc(procs, 26, "UIAutomationCore.dll", "UiaNavigate").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hnode), direction, address(pCondition), address(pRequest), address(ppRequestedData), address(ppTreeStructure))

fun UiaNavigate(hnode: CValuesRef<*>?, direction: Int, pCondition: CValuesRef<*>?, pRequest: CValuesRef<*>?, ppRequestedData: CValuesRef<*>?, ppTreeStructure: CValuesRef<*>?): Int = memScoped { UiaNavigate(hnode?.getPointer(this), direction, pCondition?.getPointer(this), pRequest?.getPointer(this), ppRequestedData?.getPointer(this), ppTreeStructure?.getPointer(this)) }

fun UiaGetUpdatedCache(hnode: CPointer<*>?, pRequest: CPointer<*>?, normalizeState: Int, pNormalizeCondition: CPointer<*>?, ppRequestedData: CPointer<*>?, ppTreeStructure: CPointer<*>?): Int = proc(procs, 27, "UIAutomationCore.dll", "UiaGetUpdatedCache").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(hnode), address(pRequest), normalizeState, address(pNormalizeCondition), address(ppRequestedData), address(ppTreeStructure))

fun UiaGetUpdatedCache(hnode: CValuesRef<*>?, pRequest: CValuesRef<*>?, normalizeState: Int, pNormalizeCondition: CValuesRef<*>?, ppRequestedData: CValuesRef<*>?, ppTreeStructure: CValuesRef<*>?): Int = memScoped { UiaGetUpdatedCache(hnode?.getPointer(this), pRequest?.getPointer(this), normalizeState, pNormalizeCondition?.getPointer(this), ppRequestedData?.getPointer(this), ppTreeStructure?.getPointer(this)) }

fun UiaFind(hnode: CPointer<*>?, pParams: CPointer<*>?, pRequest: CPointer<*>?, ppRequestedData: CPointer<*>?, ppOffsets: CPointer<*>?, ppTreeStructures: CPointer<*>?): Int = proc(procs, 28, "UIAutomationCore.dll", "UiaFind").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hnode), address(pParams), address(pRequest), address(ppRequestedData), address(ppOffsets), address(ppTreeStructures))

fun UiaFind(hnode: CValuesRef<*>?, pParams: CValuesRef<*>?, pRequest: CValuesRef<*>?, ppRequestedData: CValuesRef<*>?, ppOffsets: CValuesRef<*>?, ppTreeStructures: CValuesRef<*>?): Int = memScoped { UiaFind(hnode?.getPointer(this), pParams?.getPointer(this), pRequest?.getPointer(this), ppRequestedData?.getPointer(this), ppOffsets?.getPointer(this), ppTreeStructures?.getPointer(this)) }

fun UiaNodeFromPoint(x: Double, y: Double, pRequest: CPointer<*>?, ppRequestedData: CPointer<*>?, ppTreeStructure: CPointer<*>?): Int = proc(procs, 29, "UIAutomationCore.dll", "UiaNodeFromPoint").toCPointer<CFunction<(Double, Double, Long, Long, Long) -> Int>>()!!(x, y, address(pRequest), address(ppRequestedData), address(ppTreeStructure))

fun UiaNodeFromPoint(x: Double, y: Double, pRequest: CValuesRef<*>?, ppRequestedData: CValuesRef<*>?, ppTreeStructure: CValuesRef<*>?): Int = memScoped { UiaNodeFromPoint(x, y, pRequest?.getPointer(this), ppRequestedData?.getPointer(this), ppTreeStructure?.getPointer(this)) }

fun UiaNodeFromFocus(pRequest: CPointer<*>?, ppRequestedData: CPointer<*>?, ppTreeStructure: CPointer<*>?): Int = proc(procs, 30, "UIAutomationCore.dll", "UiaNodeFromFocus").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pRequest), address(ppRequestedData), address(ppTreeStructure))

fun UiaNodeFromFocus(pRequest: CValuesRef<*>?, ppRequestedData: CValuesRef<*>?, ppTreeStructure: CValuesRef<*>?): Int = memScoped { UiaNodeFromFocus(pRequest?.getPointer(this), ppRequestedData?.getPointer(this), ppTreeStructure?.getPointer(this)) }

fun UiaNodeFromHandle(hwnd: CPointer<*>?, phnode: CPointer<*>?): Int = proc(procs, 31, "UIAutomationCore.dll", "UiaNodeFromHandle").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(phnode))

fun UiaNodeFromHandle(hwnd: CValuesRef<*>?, phnode: CValuesRef<*>?): Int = memScoped { UiaNodeFromHandle(hwnd?.getPointer(this), phnode?.getPointer(this)) }

fun UiaNodeFromProvider(pProvider: CPointer<*>?, phnode: CPointer<*>?): Int = proc(procs, 32, "UIAutomationCore.dll", "UiaNodeFromProvider").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pProvider), address(phnode))

fun UiaNodeFromProvider(pProvider: CValuesRef<*>?, phnode: CValuesRef<*>?): Int = memScoped { UiaNodeFromProvider(pProvider?.getPointer(this), phnode?.getPointer(this)) }

fun UiaGetRootNode(phnode: CPointer<*>?): Int = proc(procs, 33, "UIAutomationCore.dll", "UiaGetRootNode").toCPointer<CFunction<(Long) -> Int>>()!!(address(phnode))

fun UiaGetRootNode(phnode: CValuesRef<*>?): Int = memScoped { UiaGetRootNode(phnode?.getPointer(this)) }

fun UiaRegisterProviderCallback(pCallback: CPointer<*>?): Unit = proc(procs, 34, "UIAutomationCore.dll", "UiaRegisterProviderCallback").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pCallback))

fun UiaRegisterProviderCallback(pCallback: CValuesRef<*>?): Unit = memScoped { UiaRegisterProviderCallback(pCallback?.getPointer(this)) }

fun UiaLookupId(type: Int, pGuid: CPointer<*>?): Int = proc(procs, 35, "UIAutomationCore.dll", "UiaLookupId").toCPointer<CFunction<(Int, Long) -> Int>>()!!(type, address(pGuid))

fun UiaLookupId(type: Int, pGuid: CValuesRef<*>?): Int = memScoped { UiaLookupId(type, pGuid?.getPointer(this)) }

fun UiaGetReservedNotSupportedValue(punkNotSupportedValue: CPointer<*>?): Int = proc(procs, 36, "UIAutomationCore.dll", "UiaGetReservedNotSupportedValue").toCPointer<CFunction<(Long) -> Int>>()!!(address(punkNotSupportedValue))

fun UiaGetReservedNotSupportedValue(punkNotSupportedValue: CValuesRef<*>?): Int = memScoped { UiaGetReservedNotSupportedValue(punkNotSupportedValue?.getPointer(this)) }

fun UiaGetReservedMixedAttributeValue(punkMixedAttributeValue: CPointer<*>?): Int = proc(procs, 37, "UIAutomationCore.dll", "UiaGetReservedMixedAttributeValue").toCPointer<CFunction<(Long) -> Int>>()!!(address(punkMixedAttributeValue))

fun UiaGetReservedMixedAttributeValue(punkMixedAttributeValue: CValuesRef<*>?): Int = memScoped { UiaGetReservedMixedAttributeValue(punkMixedAttributeValue?.getPointer(this)) }

fun UiaClientsAreListening(): Int = proc(procs, 38, "UIAutomationCore.dll", "UiaClientsAreListening").toCPointer<CFunction<() -> Int>>()!!()

fun UiaRaiseAutomationPropertyChangedEvent(pProvider: CPointer<*>?, id: Int, oldValue: CValue<windows.win32.system.variant.VARIANT>, newValue: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { proc(procs, 39, "UIAutomationCore.dll", "UiaRaiseAutomationPropertyChangedEvent").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pProvider), id, byValue(oldValue.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(newValue.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

fun UiaRaiseAutomationPropertyChangedEvent(pProvider: CValuesRef<*>?, id: Int, oldValue: CValue<windows.win32.system.variant.VARIANT>, newValue: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { UiaRaiseAutomationPropertyChangedEvent(pProvider?.getPointer(this), id, oldValue, newValue) }

fun UiaRaiseAutomationEvent(pProvider: CPointer<*>?, id: Int): Int = proc(procs, 40, "UIAutomationCore.dll", "UiaRaiseAutomationEvent").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pProvider), id)

fun UiaRaiseAutomationEvent(pProvider: CValuesRef<*>?, id: Int): Int = memScoped { UiaRaiseAutomationEvent(pProvider?.getPointer(this), id) }

fun UiaRaiseStructureChangedEvent(pProvider: CPointer<*>?, structureChangeType: Int, pRuntimeId: CPointer<*>?, cRuntimeIdLen: Int): Int = proc(procs, 41, "UIAutomationCore.dll", "UiaRaiseStructureChangedEvent").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(pProvider), structureChangeType, address(pRuntimeId), cRuntimeIdLen)

fun UiaRaiseStructureChangedEvent(pProvider: CValuesRef<*>?, structureChangeType: Int, pRuntimeId: CValuesRef<*>?, cRuntimeIdLen: Int): Int = memScoped { UiaRaiseStructureChangedEvent(pProvider?.getPointer(this), structureChangeType, pRuntimeId?.getPointer(this), cRuntimeIdLen) }

fun UiaRaiseAsyncContentLoadedEvent(pProvider: CPointer<*>?, asyncContentLoadedState: Int, percentComplete: Double): Int = proc(procs, 42, "UIAutomationCore.dll", "UiaRaiseAsyncContentLoadedEvent").toCPointer<CFunction<(Long, Int, Double) -> Int>>()!!(address(pProvider), asyncContentLoadedState, percentComplete)

fun UiaRaiseAsyncContentLoadedEvent(pProvider: CValuesRef<*>?, asyncContentLoadedState: Int, percentComplete: Double): Int = memScoped { UiaRaiseAsyncContentLoadedEvent(pProvider?.getPointer(this), asyncContentLoadedState, percentComplete) }

fun UiaRaiseTextEditTextChangedEvent(pProvider: CPointer<*>?, textEditChangeType: Int, pChangedData: CPointer<*>?): Int = proc(procs, 43, "UIAutomationCore.dll", "UiaRaiseTextEditTextChangedEvent").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pProvider), textEditChangeType, address(pChangedData))

fun UiaRaiseTextEditTextChangedEvent(pProvider: CValuesRef<*>?, textEditChangeType: Int, pChangedData: CValuesRef<*>?): Int = memScoped { UiaRaiseTextEditTextChangedEvent(pProvider?.getPointer(this), textEditChangeType, pChangedData?.getPointer(this)) }

fun UiaRaiseChangesEvent(pProvider: CPointer<*>?, eventIdCount: Int, pUiaChanges: CPointer<*>?): Int = proc(procs, 44, "UIAutomationCore.dll", "UiaRaiseChangesEvent").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pProvider), eventIdCount, address(pUiaChanges))

fun UiaRaiseChangesEvent(pProvider: CValuesRef<*>?, eventIdCount: Int, pUiaChanges: CValuesRef<*>?): Int = memScoped { UiaRaiseChangesEvent(pProvider?.getPointer(this), eventIdCount, pUiaChanges?.getPointer(this)) }

fun UiaRaiseNotificationEvent(provider: CPointer<*>?, notificationKind: Int, notificationProcessing: Int, displayString: CPointer<*>?, activityId: CPointer<*>?): Int = proc(procs, 45, "UIAutomationCore.dll", "UiaRaiseNotificationEvent").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(provider), notificationKind, notificationProcessing, address(displayString), address(activityId))

fun UiaRaiseNotificationEvent(provider: CValuesRef<*>?, notificationKind: Int, notificationProcessing: Int, displayString: CValuesRef<*>?, activityId: CValuesRef<*>?): Int = memScoped { UiaRaiseNotificationEvent(provider?.getPointer(this), notificationKind, notificationProcessing, displayString?.getPointer(this), activityId?.getPointer(this)) }

fun UiaRaiseActiveTextPositionChangedEvent(provider: CPointer<*>?, textRange: CPointer<*>?): Int = proc(procs, 46, "UIAutomationCore.dll", "UiaRaiseActiveTextPositionChangedEvent").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(provider), address(textRange))

fun UiaRaiseActiveTextPositionChangedEvent(provider: CValuesRef<*>?, textRange: CValuesRef<*>?): Int = memScoped { UiaRaiseActiveTextPositionChangedEvent(provider?.getPointer(this), textRange?.getPointer(this)) }

fun UiaAddEvent(hnode: CPointer<*>?, eventId: Int, pCallback: CPointer<*>?, scope: Int, pProperties: CPointer<*>?, cProperties: Int, pRequest: CPointer<*>?, phEvent: CPointer<*>?): Int = proc(procs, 47, "UIAutomationCore.dll", "UiaAddEvent").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(hnode), eventId, address(pCallback), scope, address(pProperties), cProperties, address(pRequest), address(phEvent))

fun UiaAddEvent(hnode: CValuesRef<*>?, eventId: Int, pCallback: CValuesRef<*>?, scope: Int, pProperties: CValuesRef<*>?, cProperties: Int, pRequest: CValuesRef<*>?, phEvent: CValuesRef<*>?): Int = memScoped { UiaAddEvent(hnode?.getPointer(this), eventId, pCallback?.getPointer(this), scope, pProperties?.getPointer(this), cProperties, pRequest?.getPointer(this), phEvent?.getPointer(this)) }

fun UiaRemoveEvent(hEvent: CPointer<*>?): Int = proc(procs, 48, "UIAutomationCore.dll", "UiaRemoveEvent").toCPointer<CFunction<(Long) -> Int>>()!!(address(hEvent))

fun UiaRemoveEvent(hEvent: CValuesRef<*>?): Int = memScoped { UiaRemoveEvent(hEvent?.getPointer(this)) }

fun UiaEventAddWindow(hEvent: CPointer<*>?, hwnd: CPointer<*>?): Int = proc(procs, 49, "UIAutomationCore.dll", "UiaEventAddWindow").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hEvent), address(hwnd))

fun UiaEventAddWindow(hEvent: CValuesRef<*>?, hwnd: CValuesRef<*>?): Int = memScoped { UiaEventAddWindow(hEvent?.getPointer(this), hwnd?.getPointer(this)) }

fun UiaEventRemoveWindow(hEvent: CPointer<*>?, hwnd: CPointer<*>?): Int = proc(procs, 50, "UIAutomationCore.dll", "UiaEventRemoveWindow").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hEvent), address(hwnd))

fun UiaEventRemoveWindow(hEvent: CValuesRef<*>?, hwnd: CValuesRef<*>?): Int = memScoped { UiaEventRemoveWindow(hEvent?.getPointer(this), hwnd?.getPointer(this)) }

fun DockPattern_SetDockPosition(hobj: CPointer<*>?, dockPosition: Int): Int = proc(procs, 51, "UIAutomationCore.dll", "DockPattern_SetDockPosition").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hobj), dockPosition)

fun DockPattern_SetDockPosition(hobj: CValuesRef<*>?, dockPosition: Int): Int = memScoped { DockPattern_SetDockPosition(hobj?.getPointer(this), dockPosition) }

fun ExpandCollapsePattern_Collapse(hobj: CPointer<*>?): Int = proc(procs, 52, "UIAutomationCore.dll", "ExpandCollapsePattern_Collapse").toCPointer<CFunction<(Long) -> Int>>()!!(address(hobj))

fun ExpandCollapsePattern_Collapse(hobj: CValuesRef<*>?): Int = memScoped { ExpandCollapsePattern_Collapse(hobj?.getPointer(this)) }

fun ExpandCollapsePattern_Expand(hobj: CPointer<*>?): Int = proc(procs, 53, "UIAutomationCore.dll", "ExpandCollapsePattern_Expand").toCPointer<CFunction<(Long) -> Int>>()!!(address(hobj))

fun ExpandCollapsePattern_Expand(hobj: CValuesRef<*>?): Int = memScoped { ExpandCollapsePattern_Expand(hobj?.getPointer(this)) }

fun GridPattern_GetItem(hobj: CPointer<*>?, row: Int, column: Int, pResult: CPointer<*>?): Int = proc(procs, 54, "UIAutomationCore.dll", "GridPattern_GetItem").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hobj), row, column, address(pResult))

fun GridPattern_GetItem(hobj: CValuesRef<*>?, row: Int, column: Int, pResult: CValuesRef<*>?): Int = memScoped { GridPattern_GetItem(hobj?.getPointer(this), row, column, pResult?.getPointer(this)) }

fun InvokePattern_Invoke(hobj: CPointer<*>?): Int = proc(procs, 55, "UIAutomationCore.dll", "InvokePattern_Invoke").toCPointer<CFunction<(Long) -> Int>>()!!(address(hobj))

fun InvokePattern_Invoke(hobj: CValuesRef<*>?): Int = memScoped { InvokePattern_Invoke(hobj?.getPointer(this)) }

fun MultipleViewPattern_GetViewName(hobj: CPointer<*>?, viewId: Int, ppStr: CPointer<*>?): Int = proc(procs, 56, "UIAutomationCore.dll", "MultipleViewPattern_GetViewName").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hobj), viewId, address(ppStr))

fun MultipleViewPattern_GetViewName(hobj: CValuesRef<*>?, viewId: Int, ppStr: CValuesRef<*>?): Int = memScoped { MultipleViewPattern_GetViewName(hobj?.getPointer(this), viewId, ppStr?.getPointer(this)) }

fun MultipleViewPattern_SetCurrentView(hobj: CPointer<*>?, viewId: Int): Int = proc(procs, 57, "UIAutomationCore.dll", "MultipleViewPattern_SetCurrentView").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hobj), viewId)

fun MultipleViewPattern_SetCurrentView(hobj: CValuesRef<*>?, viewId: Int): Int = memScoped { MultipleViewPattern_SetCurrentView(hobj?.getPointer(this), viewId) }

fun RangeValuePattern_SetValue(hobj: CPointer<*>?, `val`: Double): Int = proc(procs, 58, "UIAutomationCore.dll", "RangeValuePattern_SetValue").toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(hobj), `val`)

fun RangeValuePattern_SetValue(hobj: CValuesRef<*>?, `val`: Double): Int = memScoped { RangeValuePattern_SetValue(hobj?.getPointer(this), `val`) }

fun ScrollItemPattern_ScrollIntoView(hobj: CPointer<*>?): Int = proc(procs, 59, "UIAutomationCore.dll", "ScrollItemPattern_ScrollIntoView").toCPointer<CFunction<(Long) -> Int>>()!!(address(hobj))

fun ScrollItemPattern_ScrollIntoView(hobj: CValuesRef<*>?): Int = memScoped { ScrollItemPattern_ScrollIntoView(hobj?.getPointer(this)) }

fun ScrollPattern_Scroll(hobj: CPointer<*>?, horizontalAmount: Int, verticalAmount: Int): Int = proc(procs, 60, "UIAutomationCore.dll", "ScrollPattern_Scroll").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hobj), horizontalAmount, verticalAmount)

fun ScrollPattern_Scroll(hobj: CValuesRef<*>?, horizontalAmount: Int, verticalAmount: Int): Int = memScoped { ScrollPattern_Scroll(hobj?.getPointer(this), horizontalAmount, verticalAmount) }

fun ScrollPattern_SetScrollPercent(hobj: CPointer<*>?, horizontalPercent: Double, verticalPercent: Double): Int = proc(procs, 61, "UIAutomationCore.dll", "ScrollPattern_SetScrollPercent").toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(hobj), horizontalPercent, verticalPercent)

fun ScrollPattern_SetScrollPercent(hobj: CValuesRef<*>?, horizontalPercent: Double, verticalPercent: Double): Int = memScoped { ScrollPattern_SetScrollPercent(hobj?.getPointer(this), horizontalPercent, verticalPercent) }

fun SelectionItemPattern_AddToSelection(hobj: CPointer<*>?): Int = proc(procs, 62, "UIAutomationCore.dll", "SelectionItemPattern_AddToSelection").toCPointer<CFunction<(Long) -> Int>>()!!(address(hobj))

fun SelectionItemPattern_AddToSelection(hobj: CValuesRef<*>?): Int = memScoped { SelectionItemPattern_AddToSelection(hobj?.getPointer(this)) }

fun SelectionItemPattern_RemoveFromSelection(hobj: CPointer<*>?): Int = proc(procs, 63, "UIAutomationCore.dll", "SelectionItemPattern_RemoveFromSelection").toCPointer<CFunction<(Long) -> Int>>()!!(address(hobj))

fun SelectionItemPattern_RemoveFromSelection(hobj: CValuesRef<*>?): Int = memScoped { SelectionItemPattern_RemoveFromSelection(hobj?.getPointer(this)) }

fun SelectionItemPattern_Select(hobj: CPointer<*>?): Int = proc(procs, 64, "UIAutomationCore.dll", "SelectionItemPattern_Select").toCPointer<CFunction<(Long) -> Int>>()!!(address(hobj))

fun SelectionItemPattern_Select(hobj: CValuesRef<*>?): Int = memScoped { SelectionItemPattern_Select(hobj?.getPointer(this)) }

fun TogglePattern_Toggle(hobj: CPointer<*>?): Int = proc(procs, 65, "UIAutomationCore.dll", "TogglePattern_Toggle").toCPointer<CFunction<(Long) -> Int>>()!!(address(hobj))

fun TogglePattern_Toggle(hobj: CValuesRef<*>?): Int = memScoped { TogglePattern_Toggle(hobj?.getPointer(this)) }

fun TransformPattern_Move(hobj: CPointer<*>?, x: Double, y: Double): Int = proc(procs, 66, "UIAutomationCore.dll", "TransformPattern_Move").toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(hobj), x, y)

fun TransformPattern_Move(hobj: CValuesRef<*>?, x: Double, y: Double): Int = memScoped { TransformPattern_Move(hobj?.getPointer(this), x, y) }

fun TransformPattern_Resize(hobj: CPointer<*>?, width: Double, height: Double): Int = proc(procs, 67, "UIAutomationCore.dll", "TransformPattern_Resize").toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(hobj), width, height)

fun TransformPattern_Resize(hobj: CValuesRef<*>?, width: Double, height: Double): Int = memScoped { TransformPattern_Resize(hobj?.getPointer(this), width, height) }

fun TransformPattern_Rotate(hobj: CPointer<*>?, degrees: Double): Int = proc(procs, 68, "UIAutomationCore.dll", "TransformPattern_Rotate").toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(hobj), degrees)

fun TransformPattern_Rotate(hobj: CValuesRef<*>?, degrees: Double): Int = memScoped { TransformPattern_Rotate(hobj?.getPointer(this), degrees) }

fun ValuePattern_SetValue(hobj: CPointer<*>?, pVal: CPointer<*>?): Int = proc(procs, 69, "UIAutomationCore.dll", "ValuePattern_SetValue").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hobj), address(pVal))

fun ValuePattern_SetValue(hobj: CValuesRef<*>?, pVal: CValuesRef<*>?): Int = memScoped { ValuePattern_SetValue(hobj?.getPointer(this), pVal?.getPointer(this)) }

fun WindowPattern_Close(hobj: CPointer<*>?): Int = proc(procs, 70, "UIAutomationCore.dll", "WindowPattern_Close").toCPointer<CFunction<(Long) -> Int>>()!!(address(hobj))

fun WindowPattern_Close(hobj: CValuesRef<*>?): Int = memScoped { WindowPattern_Close(hobj?.getPointer(this)) }

fun WindowPattern_SetWindowVisualState(hobj: CPointer<*>?, state: Int): Int = proc(procs, 71, "UIAutomationCore.dll", "WindowPattern_SetWindowVisualState").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hobj), state)

fun WindowPattern_SetWindowVisualState(hobj: CValuesRef<*>?, state: Int): Int = memScoped { WindowPattern_SetWindowVisualState(hobj?.getPointer(this), state) }

fun WindowPattern_WaitForInputIdle(hobj: CPointer<*>?, milliseconds: Int, pResult: CPointer<*>?): Int = proc(procs, 72, "UIAutomationCore.dll", "WindowPattern_WaitForInputIdle").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hobj), milliseconds, address(pResult))

fun WindowPattern_WaitForInputIdle(hobj: CValuesRef<*>?, milliseconds: Int, pResult: CValuesRef<*>?): Int = memScoped { WindowPattern_WaitForInputIdle(hobj?.getPointer(this), milliseconds, pResult?.getPointer(this)) }

fun TextPattern_GetSelection(hobj: CPointer<*>?, pRetVal: CPointer<*>?): Int = proc(procs, 73, "UIAutomationCore.dll", "TextPattern_GetSelection").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hobj), address(pRetVal))

fun TextPattern_GetSelection(hobj: CValuesRef<*>?, pRetVal: CValuesRef<*>?): Int = memScoped { TextPattern_GetSelection(hobj?.getPointer(this), pRetVal?.getPointer(this)) }

fun TextPattern_GetVisibleRanges(hobj: CPointer<*>?, pRetVal: CPointer<*>?): Int = proc(procs, 74, "UIAutomationCore.dll", "TextPattern_GetVisibleRanges").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hobj), address(pRetVal))

fun TextPattern_GetVisibleRanges(hobj: CValuesRef<*>?, pRetVal: CValuesRef<*>?): Int = memScoped { TextPattern_GetVisibleRanges(hobj?.getPointer(this), pRetVal?.getPointer(this)) }

fun TextPattern_RangeFromChild(hobj: CPointer<*>?, hnodeChild: CPointer<*>?, pRetVal: CPointer<*>?): Int = proc(procs, 75, "UIAutomationCore.dll", "TextPattern_RangeFromChild").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hobj), address(hnodeChild), address(pRetVal))

fun TextPattern_RangeFromChild(hobj: CValuesRef<*>?, hnodeChild: CValuesRef<*>?, pRetVal: CValuesRef<*>?): Int = memScoped { TextPattern_RangeFromChild(hobj?.getPointer(this), hnodeChild?.getPointer(this), pRetVal?.getPointer(this)) }

fun TextPattern_RangeFromPoint(hobj: CPointer<*>?, point: CValue<UiaPoint>, pRetVal: CPointer<*>?): Int = memScoped { proc(procs, 76, "UIAutomationCore.dll", "TextPattern_RangeFromPoint").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hobj), byValue(point.getPointer(this), sizeOf<UiaPoint>()), address(pRetVal)) }

fun TextPattern_RangeFromPoint(hobj: CValuesRef<*>?, point: CValue<UiaPoint>, pRetVal: CValuesRef<*>?): Int = memScoped { TextPattern_RangeFromPoint(hobj?.getPointer(this), point, pRetVal?.getPointer(this)) }

fun TextPattern_get_DocumentRange(hobj: CPointer<*>?, pRetVal: CPointer<*>?): Int = proc(procs, 77, "UIAutomationCore.dll", "TextPattern_get_DocumentRange").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hobj), address(pRetVal))

fun TextPattern_get_DocumentRange(hobj: CValuesRef<*>?, pRetVal: CValuesRef<*>?): Int = memScoped { TextPattern_get_DocumentRange(hobj?.getPointer(this), pRetVal?.getPointer(this)) }

fun TextPattern_get_SupportedTextSelection(hobj: CPointer<*>?, pRetVal: CPointer<*>?): Int = proc(procs, 78, "UIAutomationCore.dll", "TextPattern_get_SupportedTextSelection").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hobj), address(pRetVal))

fun TextPattern_get_SupportedTextSelection(hobj: CValuesRef<*>?, pRetVal: CValuesRef<*>?): Int = memScoped { TextPattern_get_SupportedTextSelection(hobj?.getPointer(this), pRetVal?.getPointer(this)) }

fun TextRange_Clone(hobj: CPointer<*>?, pRetVal: CPointer<*>?): Int = proc(procs, 79, "UIAutomationCore.dll", "TextRange_Clone").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hobj), address(pRetVal))

fun TextRange_Clone(hobj: CValuesRef<*>?, pRetVal: CValuesRef<*>?): Int = memScoped { TextRange_Clone(hobj?.getPointer(this), pRetVal?.getPointer(this)) }

fun TextRange_Compare(hobj: CPointer<*>?, range: CPointer<*>?, pRetVal: CPointer<*>?): Int = proc(procs, 80, "UIAutomationCore.dll", "TextRange_Compare").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hobj), address(range), address(pRetVal))

fun TextRange_Compare(hobj: CValuesRef<*>?, range: CValuesRef<*>?, pRetVal: CValuesRef<*>?): Int = memScoped { TextRange_Compare(hobj?.getPointer(this), range?.getPointer(this), pRetVal?.getPointer(this)) }

fun TextRange_CompareEndpoints(hobj: CPointer<*>?, endpoint: Int, targetRange: CPointer<*>?, targetEndpoint: Int, pRetVal: CPointer<*>?): Int = proc(procs, 81, "UIAutomationCore.dll", "TextRange_CompareEndpoints").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hobj), endpoint, address(targetRange), targetEndpoint, address(pRetVal))

fun TextRange_CompareEndpoints(hobj: CValuesRef<*>?, endpoint: Int, targetRange: CValuesRef<*>?, targetEndpoint: Int, pRetVal: CValuesRef<*>?): Int = memScoped { TextRange_CompareEndpoints(hobj?.getPointer(this), endpoint, targetRange?.getPointer(this), targetEndpoint, pRetVal?.getPointer(this)) }

fun TextRange_ExpandToEnclosingUnit(hobj: CPointer<*>?, unit: Int): Int = proc(procs, 82, "UIAutomationCore.dll", "TextRange_ExpandToEnclosingUnit").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hobj), unit)

fun TextRange_ExpandToEnclosingUnit(hobj: CValuesRef<*>?, unit: Int): Int = memScoped { TextRange_ExpandToEnclosingUnit(hobj?.getPointer(this), unit) }

fun TextRange_GetAttributeValue(hobj: CPointer<*>?, attributeId: Int, pRetVal: CPointer<*>?): Int = proc(procs, 83, "UIAutomationCore.dll", "TextRange_GetAttributeValue").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hobj), attributeId, address(pRetVal))

fun TextRange_GetAttributeValue(hobj: CValuesRef<*>?, attributeId: Int, pRetVal: CValuesRef<*>?): Int = memScoped { TextRange_GetAttributeValue(hobj?.getPointer(this), attributeId, pRetVal?.getPointer(this)) }

fun TextRange_FindAttribute(hobj: CPointer<*>?, attributeId: Int, `val`: CValue<windows.win32.system.variant.VARIANT>, backward: Int, pRetVal: CPointer<*>?): Int = memScoped { proc(procs, 84, "UIAutomationCore.dll", "TextRange_FindAttribute").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(hobj), attributeId, byValue(`val`.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), backward, address(pRetVal)) }

fun TextRange_FindAttribute(hobj: CValuesRef<*>?, attributeId: Int, `val`: CValue<windows.win32.system.variant.VARIANT>, backward: Int, pRetVal: CValuesRef<*>?): Int = memScoped { TextRange_FindAttribute(hobj?.getPointer(this), attributeId, `val`, backward, pRetVal?.getPointer(this)) }

fun TextRange_FindText(hobj: CPointer<*>?, text: CPointer<*>?, backward: Int, ignoreCase: Int, pRetVal: CPointer<*>?): Int = proc(procs, 85, "UIAutomationCore.dll", "TextRange_FindText").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(hobj), address(text), backward, ignoreCase, address(pRetVal))

fun TextRange_FindText(hobj: CValuesRef<*>?, text: CValuesRef<*>?, backward: Int, ignoreCase: Int, pRetVal: CValuesRef<*>?): Int = memScoped { TextRange_FindText(hobj?.getPointer(this), text?.getPointer(this), backward, ignoreCase, pRetVal?.getPointer(this)) }

fun TextRange_GetBoundingRectangles(hobj: CPointer<*>?, pRetVal: CPointer<*>?): Int = proc(procs, 86, "UIAutomationCore.dll", "TextRange_GetBoundingRectangles").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hobj), address(pRetVal))

fun TextRange_GetBoundingRectangles(hobj: CValuesRef<*>?, pRetVal: CValuesRef<*>?): Int = memScoped { TextRange_GetBoundingRectangles(hobj?.getPointer(this), pRetVal?.getPointer(this)) }

fun TextRange_GetEnclosingElement(hobj: CPointer<*>?, pRetVal: CPointer<*>?): Int = proc(procs, 87, "UIAutomationCore.dll", "TextRange_GetEnclosingElement").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hobj), address(pRetVal))

fun TextRange_GetEnclosingElement(hobj: CValuesRef<*>?, pRetVal: CValuesRef<*>?): Int = memScoped { TextRange_GetEnclosingElement(hobj?.getPointer(this), pRetVal?.getPointer(this)) }

fun TextRange_GetText(hobj: CPointer<*>?, maxLength: Int, pRetVal: CPointer<*>?): Int = proc(procs, 88, "UIAutomationCore.dll", "TextRange_GetText").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hobj), maxLength, address(pRetVal))

fun TextRange_GetText(hobj: CValuesRef<*>?, maxLength: Int, pRetVal: CValuesRef<*>?): Int = memScoped { TextRange_GetText(hobj?.getPointer(this), maxLength, pRetVal?.getPointer(this)) }

fun TextRange_Move(hobj: CPointer<*>?, unit: Int, count: Int, pRetVal: CPointer<*>?): Int = proc(procs, 89, "UIAutomationCore.dll", "TextRange_Move").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hobj), unit, count, address(pRetVal))

fun TextRange_Move(hobj: CValuesRef<*>?, unit: Int, count: Int, pRetVal: CValuesRef<*>?): Int = memScoped { TextRange_Move(hobj?.getPointer(this), unit, count, pRetVal?.getPointer(this)) }

fun TextRange_MoveEndpointByUnit(hobj: CPointer<*>?, endpoint: Int, unit: Int, count: Int, pRetVal: CPointer<*>?): Int = proc(procs, 90, "UIAutomationCore.dll", "TextRange_MoveEndpointByUnit").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(hobj), endpoint, unit, count, address(pRetVal))

fun TextRange_MoveEndpointByUnit(hobj: CValuesRef<*>?, endpoint: Int, unit: Int, count: Int, pRetVal: CValuesRef<*>?): Int = memScoped { TextRange_MoveEndpointByUnit(hobj?.getPointer(this), endpoint, unit, count, pRetVal?.getPointer(this)) }

fun TextRange_MoveEndpointByRange(hobj: CPointer<*>?, endpoint: Int, targetRange: CPointer<*>?, targetEndpoint: Int): Int = proc(procs, 91, "UIAutomationCore.dll", "TextRange_MoveEndpointByRange").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hobj), endpoint, address(targetRange), targetEndpoint)

fun TextRange_MoveEndpointByRange(hobj: CValuesRef<*>?, endpoint: Int, targetRange: CValuesRef<*>?, targetEndpoint: Int): Int = memScoped { TextRange_MoveEndpointByRange(hobj?.getPointer(this), endpoint, targetRange?.getPointer(this), targetEndpoint) }

fun TextRange_Select(hobj: CPointer<*>?): Int = proc(procs, 92, "UIAutomationCore.dll", "TextRange_Select").toCPointer<CFunction<(Long) -> Int>>()!!(address(hobj))

fun TextRange_Select(hobj: CValuesRef<*>?): Int = memScoped { TextRange_Select(hobj?.getPointer(this)) }

fun TextRange_AddToSelection(hobj: CPointer<*>?): Int = proc(procs, 93, "UIAutomationCore.dll", "TextRange_AddToSelection").toCPointer<CFunction<(Long) -> Int>>()!!(address(hobj))

fun TextRange_AddToSelection(hobj: CValuesRef<*>?): Int = memScoped { TextRange_AddToSelection(hobj?.getPointer(this)) }

fun TextRange_RemoveFromSelection(hobj: CPointer<*>?): Int = proc(procs, 94, "UIAutomationCore.dll", "TextRange_RemoveFromSelection").toCPointer<CFunction<(Long) -> Int>>()!!(address(hobj))

fun TextRange_RemoveFromSelection(hobj: CValuesRef<*>?): Int = memScoped { TextRange_RemoveFromSelection(hobj?.getPointer(this)) }

fun TextRange_ScrollIntoView(hobj: CPointer<*>?, alignToTop: Int): Int = proc(procs, 95, "UIAutomationCore.dll", "TextRange_ScrollIntoView").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hobj), alignToTop)

fun TextRange_ScrollIntoView(hobj: CValuesRef<*>?, alignToTop: Int): Int = memScoped { TextRange_ScrollIntoView(hobj?.getPointer(this), alignToTop) }

fun TextRange_GetChildren(hobj: CPointer<*>?, pRetVal: CPointer<*>?): Int = proc(procs, 96, "UIAutomationCore.dll", "TextRange_GetChildren").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hobj), address(pRetVal))

fun TextRange_GetChildren(hobj: CValuesRef<*>?, pRetVal: CValuesRef<*>?): Int = memScoped { TextRange_GetChildren(hobj?.getPointer(this), pRetVal?.getPointer(this)) }

fun ItemContainerPattern_FindItemByProperty(hobj: CPointer<*>?, hnodeStartAfter: CPointer<*>?, propertyId: Int, value0: CValue<windows.win32.system.variant.VARIANT>, pFound: CPointer<*>?): Int = memScoped { proc(procs, 97, "UIAutomationCore.dll", "ItemContainerPattern_FindItemByProperty").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hobj), address(hnodeStartAfter), propertyId, byValue(value0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(pFound)) }

fun ItemContainerPattern_FindItemByProperty(hobj: CValuesRef<*>?, hnodeStartAfter: CValuesRef<*>?, propertyId: Int, value0: CValue<windows.win32.system.variant.VARIANT>, pFound: CValuesRef<*>?): Int = memScoped { ItemContainerPattern_FindItemByProperty(hobj?.getPointer(this), hnodeStartAfter?.getPointer(this), propertyId, value0, pFound?.getPointer(this)) }

fun LegacyIAccessiblePattern_Select(hobj: CPointer<*>?, flagsSelect: Int): Int = proc(procs, 98, "UIAutomationCore.dll", "LegacyIAccessiblePattern_Select").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hobj), flagsSelect)

fun LegacyIAccessiblePattern_Select(hobj: CValuesRef<*>?, flagsSelect: Int): Int = memScoped { LegacyIAccessiblePattern_Select(hobj?.getPointer(this), flagsSelect) }

fun LegacyIAccessiblePattern_DoDefaultAction(hobj: CPointer<*>?): Int = proc(procs, 99, "UIAutomationCore.dll", "LegacyIAccessiblePattern_DoDefaultAction").toCPointer<CFunction<(Long) -> Int>>()!!(address(hobj))

fun LegacyIAccessiblePattern_DoDefaultAction(hobj: CValuesRef<*>?): Int = memScoped { LegacyIAccessiblePattern_DoDefaultAction(hobj?.getPointer(this)) }

fun LegacyIAccessiblePattern_SetValue(hobj: CPointer<*>?, szValue: CPointer<*>?): Int = proc(procs, 100, "UIAutomationCore.dll", "LegacyIAccessiblePattern_SetValue").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hobj), address(szValue))

fun LegacyIAccessiblePattern_SetValue(hobj: CValuesRef<*>?, szValue: CValuesRef<*>?): Int = memScoped { LegacyIAccessiblePattern_SetValue(hobj?.getPointer(this), szValue?.getPointer(this)) }

fun LegacyIAccessiblePattern_GetIAccessible(hobj: CPointer<*>?, pAccessible: CPointer<*>?): Int = proc(procs, 101, "UIAutomationCore.dll", "LegacyIAccessiblePattern_GetIAccessible").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hobj), address(pAccessible))

fun LegacyIAccessiblePattern_GetIAccessible(hobj: CValuesRef<*>?, pAccessible: CValuesRef<*>?): Int = memScoped { LegacyIAccessiblePattern_GetIAccessible(hobj?.getPointer(this), pAccessible?.getPointer(this)) }

fun SynchronizedInputPattern_StartListening(hobj: CPointer<*>?, inputType: Int): Int = proc(procs, 102, "UIAutomationCore.dll", "SynchronizedInputPattern_StartListening").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hobj), inputType)

fun SynchronizedInputPattern_StartListening(hobj: CValuesRef<*>?, inputType: Int): Int = memScoped { SynchronizedInputPattern_StartListening(hobj?.getPointer(this), inputType) }

fun SynchronizedInputPattern_Cancel(hobj: CPointer<*>?): Int = proc(procs, 103, "UIAutomationCore.dll", "SynchronizedInputPattern_Cancel").toCPointer<CFunction<(Long) -> Int>>()!!(address(hobj))

fun SynchronizedInputPattern_Cancel(hobj: CValuesRef<*>?): Int = memScoped { SynchronizedInputPattern_Cancel(hobj?.getPointer(this)) }

fun VirtualizedItemPattern_Realize(hobj: CPointer<*>?): Int = proc(procs, 104, "UIAutomationCore.dll", "VirtualizedItemPattern_Realize").toCPointer<CFunction<(Long) -> Int>>()!!(address(hobj))

fun VirtualizedItemPattern_Realize(hobj: CValuesRef<*>?): Int = memScoped { VirtualizedItemPattern_Realize(hobj?.getPointer(this)) }

fun UiaPatternRelease(hobj: CPointer<*>?): Int = proc(procs, 105, "UIAutomationCore.dll", "UiaPatternRelease").toCPointer<CFunction<(Long) -> Int>>()!!(address(hobj))

fun UiaPatternRelease(hobj: CValuesRef<*>?): Int = memScoped { UiaPatternRelease(hobj?.getPointer(this)) }

fun UiaTextRangeRelease(hobj: CPointer<*>?): Int = proc(procs, 106, "UIAutomationCore.dll", "UiaTextRangeRelease").toCPointer<CFunction<(Long) -> Int>>()!!(address(hobj))

fun UiaTextRangeRelease(hobj: CValuesRef<*>?): Int = memScoped { UiaTextRangeRelease(hobj?.getPointer(this)) }

fun UiaReturnRawElementProvider(hwnd: CPointer<*>?, wParam: ULong, lParam: Long, el: CPointer<*>?): Long = proc(procs, 107, "UIAutomationCore.dll", "UiaReturnRawElementProvider").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(hwnd), wParam.toLong(), lParam, address(el))

fun UiaReturnRawElementProvider(hwnd: CValuesRef<*>?, wParam: ULong, lParam: Long, el: CValuesRef<*>?): Long = memScoped { UiaReturnRawElementProvider(hwnd?.getPointer(this), wParam, lParam, el?.getPointer(this)) }

fun UiaHostProviderFromHwnd(hwnd: CPointer<*>?, ppProvider: CPointer<*>?): Int = proc(procs, 108, "UIAutomationCore.dll", "UiaHostProviderFromHwnd").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hwnd), address(ppProvider))

fun UiaHostProviderFromHwnd(hwnd: CValuesRef<*>?, ppProvider: CValuesRef<*>?): Int = memScoped { UiaHostProviderFromHwnd(hwnd?.getPointer(this), ppProvider?.getPointer(this)) }

fun UiaProviderForNonClient(hwnd: CPointer<*>?, idObject: Int, idChild: Int, ppProvider: CPointer<*>?): Int = proc(procs, 109, "UIAutomationCore.dll", "UiaProviderForNonClient").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(hwnd), idObject, idChild, address(ppProvider))

fun UiaProviderForNonClient(hwnd: CValuesRef<*>?, idObject: Int, idChild: Int, ppProvider: CValuesRef<*>?): Int = memScoped { UiaProviderForNonClient(hwnd?.getPointer(this), idObject, idChild, ppProvider?.getPointer(this)) }

fun UiaIAccessibleFromProvider(pProvider: CPointer<*>?, dwFlags: UInt, ppAccessible: CPointer<*>?, pvarChild: CPointer<*>?): Int = proc(procs, 110, "UIAutomationCore.dll", "UiaIAccessibleFromProvider").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pProvider), dwFlags.toInt(), address(ppAccessible), address(pvarChild))

fun UiaIAccessibleFromProvider(pProvider: CValuesRef<*>?, dwFlags: UInt, ppAccessible: CValuesRef<*>?, pvarChild: CValuesRef<*>?): Int = memScoped { UiaIAccessibleFromProvider(pProvider?.getPointer(this), dwFlags, ppAccessible?.getPointer(this), pvarChild?.getPointer(this)) }

fun UiaProviderFromIAccessible(pAccessible: CPointer<*>?, idChild: Int, dwFlags: UInt, ppProvider: CPointer<*>?): Int = proc(procs, 111, "UIAutomationCore.dll", "UiaProviderFromIAccessible").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pAccessible), idChild, dwFlags.toInt(), address(ppProvider))

fun UiaProviderFromIAccessible(pAccessible: CValuesRef<*>?, idChild: Int, dwFlags: UInt, ppProvider: CValuesRef<*>?): Int = memScoped { UiaProviderFromIAccessible(pAccessible?.getPointer(this), idChild, dwFlags, ppProvider?.getPointer(this)) }

fun UiaDisconnectAllProviders(): Int = proc(procs, 112, "UIAutomationCore.dll", "UiaDisconnectAllProviders").toCPointer<CFunction<() -> Int>>()!!()

fun UiaDisconnectProvider(pProvider: CPointer<*>?): Int = proc(procs, 113, "UIAutomationCore.dll", "UiaDisconnectProvider").toCPointer<CFunction<(Long) -> Int>>()!!(address(pProvider))

fun UiaDisconnectProvider(pProvider: CValuesRef<*>?): Int = memScoped { UiaDisconnectProvider(pProvider?.getPointer(this)) }

fun UiaHasServerSideProvider(hwnd: CPointer<*>?): Int = proc(procs, 114, "UIAutomationCore.dll", "UiaHasServerSideProvider").toCPointer<CFunction<(Long) -> Int>>()!!(address(hwnd))

fun UiaHasServerSideProvider(hwnd: CValuesRef<*>?): Int = memScoped { UiaHasServerSideProvider(hwnd?.getPointer(this)) }

fun RegisterPointerInputTarget(hwnd: CPointer<*>?, pointerType: Int): Int = proc(procs, 115, "USER32.dll", "RegisterPointerInputTarget").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hwnd), pointerType)

fun RegisterPointerInputTarget(hwnd: CValuesRef<*>?, pointerType: Int): Int = memScoped { RegisterPointerInputTarget(hwnd?.getPointer(this), pointerType) }

fun UnregisterPointerInputTarget(hwnd: CPointer<*>?, pointerType: Int): Int = proc(procs, 116, "USER32.dll", "UnregisterPointerInputTarget").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hwnd), pointerType)

fun UnregisterPointerInputTarget(hwnd: CValuesRef<*>?, pointerType: Int): Int = memScoped { UnregisterPointerInputTarget(hwnd?.getPointer(this), pointerType) }

fun RegisterPointerInputTargetEx(hwnd: CPointer<*>?, pointerType: Int, fObserve: Int): Int = proc(procs, 117, "USER32.dll", "RegisterPointerInputTargetEx").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hwnd), pointerType, fObserve)

fun RegisterPointerInputTargetEx(hwnd: CValuesRef<*>?, pointerType: Int, fObserve: Int): Int = memScoped { RegisterPointerInputTargetEx(hwnd?.getPointer(this), pointerType, fObserve) }

fun UnregisterPointerInputTargetEx(hwnd: CPointer<*>?, pointerType: Int): Int = proc(procs, 118, "USER32.dll", "UnregisterPointerInputTargetEx").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hwnd), pointerType)

fun UnregisterPointerInputTargetEx(hwnd: CValuesRef<*>?, pointerType: Int): Int = memScoped { UnregisterPointerInputTargetEx(hwnd?.getPointer(this), pointerType) }

fun NotifyWinEvent(event: UInt, hwnd: CPointer<*>?, idObject: Int, idChild: Int): Unit = proc(procs, 119, "USER32.dll", "NotifyWinEvent").toCPointer<CFunction<(Int, Long, Int, Int) -> Unit>>()!!(event.toInt(), address(hwnd), idObject, idChild)

fun NotifyWinEvent(event: UInt, hwnd: CValuesRef<*>?, idObject: Int, idChild: Int): Unit = memScoped { NotifyWinEvent(event, hwnd?.getPointer(this), idObject, idChild) }

fun SetWinEventHook(eventMin: UInt, eventMax: UInt, hmodWinEventProc: CPointer<*>?, pfnWinEventProc: CPointer<*>?, idProcess: UInt, idThread: UInt, dwFlags: UInt): COpaquePointer? = proc(procs, 120, "USER32.dll", "SetWinEventHook").toCPointer<CFunction<(Int, Int, Long, Long, Int, Int, Int) -> Long>>()!!(eventMin.toInt(), eventMax.toInt(), address(hmodWinEventProc), address(pfnWinEventProc), idProcess.toInt(), idThread.toInt(), dwFlags.toInt()).toCPointer<COpaque>()

fun SetWinEventHook(eventMin: UInt, eventMax: UInt, hmodWinEventProc: CValuesRef<*>?, pfnWinEventProc: CValuesRef<*>?, idProcess: UInt, idThread: UInt, dwFlags: UInt): COpaquePointer? = memScoped { SetWinEventHook(eventMin, eventMax, hmodWinEventProc?.getPointer(this), pfnWinEventProc?.getPointer(this), idProcess, idThread, dwFlags) }

fun IsWinEventHookInstalled(event: UInt): Int = proc(procs, 121, "USER32.dll", "IsWinEventHookInstalled").toCPointer<CFunction<(Int) -> Int>>()!!(event.toInt())

fun UnhookWinEvent(hWinEventHook: CPointer<*>?): Int = proc(procs, 122, "USER32.dll", "UnhookWinEvent").toCPointer<CFunction<(Long) -> Int>>()!!(address(hWinEventHook))

fun UnhookWinEvent(hWinEventHook: CValuesRef<*>?): Int = memScoped { UnhookWinEvent(hWinEventHook?.getPointer(this)) }

typealias AsyncContentLoadedState = Int

const val AsyncContentLoadedState_Beginning: Int = 0

const val AsyncContentLoadedState_Progress: Int = 1

const val AsyncContentLoadedState_Completed: Int = 2

typealias AutomationElementMode = Int

const val AutomationElementMode_None: Int = 0

const val AutomationElementMode_Full: Int = 1

typealias AutomationIdentifierType = Int

const val AutomationIdentifierType_Property: Int = 0

const val AutomationIdentifierType_Pattern: Int = 1

const val AutomationIdentifierType_Event: Int = 2

const val AutomationIdentifierType_ControlType: Int = 3

const val AutomationIdentifierType_TextAttribute: Int = 4

const val AutomationIdentifierType_LandmarkType: Int = 5

const val AutomationIdentifierType_Annotation: Int = 6

const val AutomationIdentifierType_Changes: Int = 7

const val AutomationIdentifierType_Style: Int = 8

typealias BulletStyle = Int

const val BulletStyle_None: Int = 0

const val BulletStyle_HollowRoundBullet: Int = 1

const val BulletStyle_FilledRoundBullet: Int = 2

const val BulletStyle_HollowSquareBullet: Int = 3

const val BulletStyle_FilledSquareBullet: Int = 4

const val BulletStyle_DashBullet: Int = 5

const val BulletStyle_Other: Int = -1

val CAccPropServices: CValue<GUID> get() = guidOf(0xb5f8350bu, 0x548u, 0x48b1u, 0xa6ee88bd00b4a5e7uL)

val CUIAutomation: CValue<GUID> get() = guidOf(0xff48dba4u, 0x60efu, 0x4201u, 0xaa8754103eef594euL)

val CUIAutomation8: CValue<GUID> get() = guidOf(0xe22ad333u, 0xb25fu, 0x460cu, 0x83d00581107395c9uL)

val CUIAutomationClientInfo: CValue<GUID> get() = guidOf(0xc2d4f567u, 0x8a9bu, 0x4c3eu, 0x9f1a2b5c7d8e0f3auL)

val CUIAutomationClientInfoSource: CValue<GUID> get() = guidOf(0xa8d4f123u, 0x7b2cu, 0x4e5fu, 0x9a1b3c8d6e9f0a2buL)

val CUIAutomationRegistrar: CValue<GUID> get() = guidOf(0x6e29fabfu, 0x9977u, 0x42d1u, 0x8d0eca7e61ad87e6uL)

typealias CapStyle = Int

const val CapStyle_None: Int = 0

const val CapStyle_SmallCap: Int = 1

const val CapStyle_AllCap: Int = 2

const val CapStyle_AllPetiteCaps: Int = 3

const val CapStyle_PetiteCaps: Int = 4

const val CapStyle_Unicase: Int = 5

const val CapStyle_Titling: Int = 6

const val CapStyle_Other: Int = -1

typealias CaretBidiMode = Int

const val CaretBidiMode_LTR: Int = 0

const val CaretBidiMode_RTL: Int = 1

typealias CaretPosition = Int

const val CaretPosition_Unknown: Int = 0

const val CaretPosition_EndOfLine: Int = 1

const val CaretPosition_BeginningOfLine: Int = 2

typealias CoalesceEventsOptions = Int

const val CoalesceEventsOptions_Disabled: Int = 0

const val CoalesceEventsOptions_Enabled: Int = 1

typealias ConditionType = Int

const val ConditionType_True: Int = 0

const val ConditionType_False: Int = 1

const val ConditionType_Property: Int = 2

const val ConditionType_And: Int = 3

const val ConditionType_Or: Int = 4

const val ConditionType_Not: Int = 5

typealias ConnectionRecoveryBehaviorOptions = Int

const val ConnectionRecoveryBehaviorOptions_Disabled: Int = 0

const val ConnectionRecoveryBehaviorOptions_Enabled: Int = 1

typealias DockPosition = Int

const val DockPosition_Top: Int = 0

const val DockPosition_Left: Int = 1

const val DockPosition_Bottom: Int = 2

const val DockPosition_Right: Int = 3

const val DockPosition_Fill: Int = 4

const val DockPosition_None: Int = 5

typealias EventArgsType = Int

const val EventArgsType_Simple: Int = 0

const val EventArgsType_PropertyChanged: Int = 1

const val EventArgsType_StructureChanged: Int = 2

const val EventArgsType_AsyncContentLoaded: Int = 3

const val EventArgsType_WindowClosed: Int = 4

const val EventArgsType_TextEditTextChanged: Int = 5

const val EventArgsType_Changes: Int = 6

const val EventArgsType_Notification: Int = 7

const val EventArgsType_ActiveTextPositionChanged: Int = 8

const val EventArgsType_StructuredMarkup: Int = 9

typealias ExpandCollapseState = Int

const val ExpandCollapseState_Collapsed: Int = 0

const val ExpandCollapseState_Expanded: Int = 1

const val ExpandCollapseState_PartiallyExpanded: Int = 2

const val ExpandCollapseState_LeafNode: Int = 3

class ExtendedProperty(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var PropertyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var PropertyValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class FILTERKEYS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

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
    var iWaitMSec: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var iDelayMSec: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var iRepeatMSec: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var iBounceMSec: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias FillType = Int

const val FillType_None: Int = 0

const val FillType_Color: Int = 1

const val FillType_Gradient: Int = 2

const val FillType_Picture: Int = 3

const val FillType_Pattern: Int = 4

typealias FlowDirections = Int

const val FlowDirections_Default: Int = 0

const val FlowDirections_RightToLeft: Int = 1

const val FlowDirections_BottomToTop: Int = 2

const val FlowDirections_Vertical: Int = 4

class HIGHCONTRASTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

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
    var lpszDefaultScheme: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class HIGHCONTRASTW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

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
    var lpszDefaultScheme: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias HIGHCONTRASTW_FLAGS = UInt

const val HCF_HIGHCONTRASTON: UInt = 0x1u

const val HCF_AVAILABLE: UInt = 0x2u

const val HCF_HOTKEYACTIVE: UInt = 0x4u

const val HCF_CONFIRMHOTKEY: UInt = 0x8u

const val HCF_HOTKEYSOUND: UInt = 0x10u

const val HCF_INDICATOR: UInt = 0x20u

const val HCF_HOTKEYAVAILABLE: UInt = 0x40u

const val HCF_OPTION_NOTHEMECHANGE: UInt = 0x1000u

typealias HUIAEVENT = COpaquePointer?

typealias HUIANODE = COpaquePointer?

typealias HUIAPATTERNOBJECT = COpaquePointer?

typealias HUIATEXTRANGE = COpaquePointer?

typealias HWINEVENTHOOK = COpaquePointer?

typealias HorizontalTextAlignment = Int

const val HorizontalTextAlignment_Left: Int = 0

const val HorizontalTextAlignment_Centered: Int = 1

const val HorizontalTextAlignment_Right: Int = 2

const val HorizontalTextAlignment_Justified: Int = 3

private fun abiIAccIdentity_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IAccIdentity(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIdentityString(dwIDChild: UInt, ppIDString: CPointer<*>?, pdwIDStringLen: CPointer<*>?): Int = checkHresult(abiIAccIdentity_3(ptr, dwIDChild, ppIDString, pdwIDStringLen))
    fun GetIdentityString(dwIDChild: UInt, ppIDString: CValuesRef<*>?, pdwIDStringLen: CValuesRef<*>?): Int = memScoped { GetIdentityString(dwIDChild, ppIDString?.getPointer(this), pdwIDStringLen?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7852b78du, 0x1cfdu, 0x41c1u, 0xa6159c0c85960b5fuL)
    }
}

interface IAccIdentityImpl {
    fun GetIdentityString(dwIDChild: UInt, ppIDString: COpaquePointer?, pdwIDStringLen: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7852b78du, 0x1cfdu, 0x41c1u, 0xa6159c0c85960b5fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7852b78du, 0x1cfdu, 0x41c1u, 0xa6159c0c85960b5fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAccIdentityImpl).GetIdentityString(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAccPropServer_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CValue<GUID>, a3: CPointer<*>?, a4: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), byValue(a2.getPointer(this), sizeOf<GUID>()), address(a3), address(a4)) }

open class IAccPropServer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPropValue(pIDString: CPointer<*>?, dwIDStringLen: UInt, idProp: CValue<GUID>, pvarValue: CPointer<*>?, pfHasProp: CPointer<*>?): Int = checkHresult(abiIAccPropServer_3(ptr, pIDString, dwIDStringLen, idProp, pvarValue, pfHasProp))
    fun GetPropValue(pIDString: CValuesRef<*>?, dwIDStringLen: UInt, idProp: CValue<GUID>, pvarValue: CValuesRef<*>?, pfHasProp: CValuesRef<*>?): Int = memScoped { GetPropValue(pIDString?.getPointer(this), dwIDStringLen, idProp, pvarValue?.getPointer(this), pfHasProp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76c0dbbbu, 0x15e0u, 0x4e7bu, 0xb61b20eeea2001e0uL)
    }
}

interface IAccPropServerImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76c0dbbbu, 0x15e0u, 0x4e7bu, 0xb61b20eeea2001e0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x76c0dbbbu, 0x15e0u, 0x4e7bu, 0xb61b20eeea2001e0uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIAccPropServices_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CValue<GUID>, a3: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), byValue(a2.getPointer(this), sizeOf<GUID>()), byValue(a3.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAccPropServices_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3, address(a4), a5)

private fun abiIAccPropServices_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3)

private fun abiIAccPropServices_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CValue<GUID>, a4: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), byValue(a3.getPointer(this), sizeOf<GUID>()), byValue(a4.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAccPropServices_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CValue<GUID>, a4: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), byValue(a3.getPointer(this), sizeOf<GUID>()), address(a4)) }

private fun abiIAccPropServices_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?, a6: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), a4, address(a5), a6)

private fun abiIAccPropServices_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), a4)

private fun abiIAccPropServices_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiIAccPropServices_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIAccPropServices_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CValue<GUID>, a3: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), byValue(a2.getPointer(this), sizeOf<GUID>()), byValue(a3.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAccPropServices_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CValue<GUID>, a3: CPointer<*>?): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), byValue(a2.getPointer(this), sizeOf<GUID>()), address(a3)) }

private fun abiIAccPropServices_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3, address(a4), a5)

private fun abiIAccPropServices_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3)

private fun abiIAccPropServices_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIAccPropServices_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class IAccPropServices(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetPropValue(pIDString: CPointer<*>?, dwIDStringLen: UInt, idProp: CValue<GUID>, `var`: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAccPropServices_3(ptr, pIDString, dwIDStringLen, idProp, `var`))
    fun SetPropValue(pIDString: CValuesRef<*>?, dwIDStringLen: UInt, idProp: CValue<GUID>, `var`: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { SetPropValue(pIDString?.getPointer(this), dwIDStringLen, idProp, `var`) }
    fun SetPropServer(pIDString: CPointer<*>?, dwIDStringLen: UInt, paProps: CPointer<*>?, cProps: Int, pServer: CPointer<*>?, annoScope: Int): Int = checkHresult(abiIAccPropServices_4(ptr, pIDString, dwIDStringLen, paProps, cProps, pServer, annoScope))
    fun SetPropServer(pIDString: CValuesRef<*>?, dwIDStringLen: UInt, paProps: CValuesRef<*>?, cProps: Int, pServer: CValuesRef<*>?, annoScope: Int): Int = memScoped { SetPropServer(pIDString?.getPointer(this), dwIDStringLen, paProps?.getPointer(this), cProps, pServer?.getPointer(this), annoScope) }
    fun ClearProps(pIDString: CPointer<*>?, dwIDStringLen: UInt, paProps: CPointer<*>?, cProps: Int): Int = checkHresult(abiIAccPropServices_5(ptr, pIDString, dwIDStringLen, paProps, cProps))
    fun ClearProps(pIDString: CValuesRef<*>?, dwIDStringLen: UInt, paProps: CValuesRef<*>?, cProps: Int): Int = memScoped { ClearProps(pIDString?.getPointer(this), dwIDStringLen, paProps?.getPointer(this), cProps) }
    fun SetHwndProp(hwnd: CPointer<*>?, idObject: UInt, idChild: UInt, idProp: CValue<GUID>, `var`: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAccPropServices_6(ptr, hwnd, idObject, idChild, idProp, `var`))
    fun SetHwndProp(hwnd: CValuesRef<*>?, idObject: UInt, idChild: UInt, idProp: CValue<GUID>, `var`: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { SetHwndProp(hwnd?.getPointer(this), idObject, idChild, idProp, `var`) }
    fun SetHwndPropStr(hwnd: CPointer<*>?, idObject: UInt, idChild: UInt, idProp: CValue<GUID>, str: CPointer<*>?): Int = checkHresult(abiIAccPropServices_7(ptr, hwnd, idObject, idChild, idProp, str))
    fun SetHwndPropStr(hwnd: CValuesRef<*>?, idObject: UInt, idChild: UInt, idProp: CValue<GUID>, str: CValuesRef<*>?): Int = memScoped { SetHwndPropStr(hwnd?.getPointer(this), idObject, idChild, idProp, str?.getPointer(this)) }
    fun SetHwndPropServer(hwnd: CPointer<*>?, idObject: UInt, idChild: UInt, paProps: CPointer<*>?, cProps: Int, pServer: CPointer<*>?, annoScope: Int): Int = checkHresult(abiIAccPropServices_8(ptr, hwnd, idObject, idChild, paProps, cProps, pServer, annoScope))
    fun SetHwndPropServer(hwnd: CValuesRef<*>?, idObject: UInt, idChild: UInt, paProps: CValuesRef<*>?, cProps: Int, pServer: CValuesRef<*>?, annoScope: Int): Int = memScoped { SetHwndPropServer(hwnd?.getPointer(this), idObject, idChild, paProps?.getPointer(this), cProps, pServer?.getPointer(this), annoScope) }
    fun ClearHwndProps(hwnd: CPointer<*>?, idObject: UInt, idChild: UInt, paProps: CPointer<*>?, cProps: Int): Int = checkHresult(abiIAccPropServices_9(ptr, hwnd, idObject, idChild, paProps, cProps))
    fun ClearHwndProps(hwnd: CValuesRef<*>?, idObject: UInt, idChild: UInt, paProps: CValuesRef<*>?, cProps: Int): Int = memScoped { ClearHwndProps(hwnd?.getPointer(this), idObject, idChild, paProps?.getPointer(this), cProps) }
    fun ComposeHwndIdentityString(hwnd: CPointer<*>?, idObject: UInt, idChild: UInt, ppIDString: CPointer<*>?, pdwIDStringLen: CPointer<*>?): Int = checkHresult(abiIAccPropServices_10(ptr, hwnd, idObject, idChild, ppIDString, pdwIDStringLen))
    fun ComposeHwndIdentityString(hwnd: CValuesRef<*>?, idObject: UInt, idChild: UInt, ppIDString: CValuesRef<*>?, pdwIDStringLen: CValuesRef<*>?): Int = memScoped { ComposeHwndIdentityString(hwnd?.getPointer(this), idObject, idChild, ppIDString?.getPointer(this), pdwIDStringLen?.getPointer(this)) }
    fun DecomposeHwndIdentityString(pIDString: CPointer<*>?, dwIDStringLen: UInt, phwnd: CPointer<*>?, pidObject: CPointer<*>?, pidChild: CPointer<*>?): Int = checkHresult(abiIAccPropServices_11(ptr, pIDString, dwIDStringLen, phwnd, pidObject, pidChild))
    fun DecomposeHwndIdentityString(pIDString: CValuesRef<*>?, dwIDStringLen: UInt, phwnd: CValuesRef<*>?, pidObject: CValuesRef<*>?, pidChild: CValuesRef<*>?): Int = memScoped { DecomposeHwndIdentityString(pIDString?.getPointer(this), dwIDStringLen, phwnd?.getPointer(this), pidObject?.getPointer(this), pidChild?.getPointer(this)) }
    fun SetHmenuProp(hmenu: CPointer<*>?, idChild: UInt, idProp: CValue<GUID>, `var`: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAccPropServices_12(ptr, hmenu, idChild, idProp, `var`))
    fun SetHmenuProp(hmenu: CValuesRef<*>?, idChild: UInt, idProp: CValue<GUID>, `var`: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { SetHmenuProp(hmenu?.getPointer(this), idChild, idProp, `var`) }
    fun SetHmenuPropStr(hmenu: CPointer<*>?, idChild: UInt, idProp: CValue<GUID>, str: CPointer<*>?): Int = checkHresult(abiIAccPropServices_13(ptr, hmenu, idChild, idProp, str))
    fun SetHmenuPropStr(hmenu: CValuesRef<*>?, idChild: UInt, idProp: CValue<GUID>, str: CValuesRef<*>?): Int = memScoped { SetHmenuPropStr(hmenu?.getPointer(this), idChild, idProp, str?.getPointer(this)) }
    fun SetHmenuPropServer(hmenu: CPointer<*>?, idChild: UInt, paProps: CPointer<*>?, cProps: Int, pServer: CPointer<*>?, annoScope: Int): Int = checkHresult(abiIAccPropServices_14(ptr, hmenu, idChild, paProps, cProps, pServer, annoScope))
    fun SetHmenuPropServer(hmenu: CValuesRef<*>?, idChild: UInt, paProps: CValuesRef<*>?, cProps: Int, pServer: CValuesRef<*>?, annoScope: Int): Int = memScoped { SetHmenuPropServer(hmenu?.getPointer(this), idChild, paProps?.getPointer(this), cProps, pServer?.getPointer(this), annoScope) }
    fun ClearHmenuProps(hmenu: CPointer<*>?, idChild: UInt, paProps: CPointer<*>?, cProps: Int): Int = checkHresult(abiIAccPropServices_15(ptr, hmenu, idChild, paProps, cProps))
    fun ClearHmenuProps(hmenu: CValuesRef<*>?, idChild: UInt, paProps: CValuesRef<*>?, cProps: Int): Int = memScoped { ClearHmenuProps(hmenu?.getPointer(this), idChild, paProps?.getPointer(this), cProps) }
    fun ComposeHmenuIdentityString(hmenu: CPointer<*>?, idChild: UInt, ppIDString: CPointer<*>?, pdwIDStringLen: CPointer<*>?): Int = checkHresult(abiIAccPropServices_16(ptr, hmenu, idChild, ppIDString, pdwIDStringLen))
    fun ComposeHmenuIdentityString(hmenu: CValuesRef<*>?, idChild: UInt, ppIDString: CValuesRef<*>?, pdwIDStringLen: CValuesRef<*>?): Int = memScoped { ComposeHmenuIdentityString(hmenu?.getPointer(this), idChild, ppIDString?.getPointer(this), pdwIDStringLen?.getPointer(this)) }
    fun DecomposeHmenuIdentityString(pIDString: CPointer<*>?, dwIDStringLen: UInt, phmenu: CPointer<*>?, pidChild: CPointer<*>?): Int = checkHresult(abiIAccPropServices_17(ptr, pIDString, dwIDStringLen, phmenu, pidChild))
    fun DecomposeHmenuIdentityString(pIDString: CValuesRef<*>?, dwIDStringLen: UInt, phmenu: CValuesRef<*>?, pidChild: CValuesRef<*>?): Int = memScoped { DecomposeHmenuIdentityString(pIDString?.getPointer(this), dwIDStringLen, phmenu?.getPointer(this), pidChild?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e26e776u, 0x4f0u, 0x495du, 0x80e43330352e3169uL)
    }
}

interface IAccPropServicesImpl {
    fun SetPropServer(pIDString: COpaquePointer?, dwIDStringLen: UInt, paProps: COpaquePointer?, cProps: Int, pServer: COpaquePointer?, annoScope: Int): Int
    fun ClearProps(pIDString: COpaquePointer?, dwIDStringLen: UInt, paProps: COpaquePointer?, cProps: Int): Int
    fun SetHwndPropServer(hwnd: COpaquePointer?, idObject: UInt, idChild: UInt, paProps: COpaquePointer?, cProps: Int, pServer: COpaquePointer?, annoScope: Int): Int
    fun ClearHwndProps(hwnd: COpaquePointer?, idObject: UInt, idChild: UInt, paProps: COpaquePointer?, cProps: Int): Int
    fun ComposeHwndIdentityString(hwnd: COpaquePointer?, idObject: UInt, idChild: UInt, ppIDString: COpaquePointer?, pdwIDStringLen: COpaquePointer?): Int
    fun DecomposeHwndIdentityString(pIDString: COpaquePointer?, dwIDStringLen: UInt, phwnd: COpaquePointer?, pidObject: COpaquePointer?, pidChild: COpaquePointer?): Int
    fun SetHmenuPropServer(hmenu: COpaquePointer?, idChild: UInt, paProps: COpaquePointer?, cProps: Int, pServer: COpaquePointer?, annoScope: Int): Int
    fun ClearHmenuProps(hmenu: COpaquePointer?, idChild: UInt, paProps: COpaquePointer?, cProps: Int): Int
    fun ComposeHmenuIdentityString(hmenu: COpaquePointer?, idChild: UInt, ppIDString: COpaquePointer?, pdwIDStringLen: COpaquePointer?): Int
    fun DecomposeHmenuIdentityString(pIDString: COpaquePointer?, dwIDStringLen: UInt, phmenu: COpaquePointer?, pidChild: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e26e776u, 0x4f0u, 0x495du, 0x80e43330352e3169uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6e26e776u, 0x4f0u, 0x495du, 0x80e43330352e3169uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: Int -> implemented(self) { (it as IAccPropServicesImpl).SetPropServer(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IAccPropServicesImpl).ClearProps(a0, a1, a2, a3) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: Int, a5: COpaquePointer?, a6: Int -> implemented(self) { (it as IAccPropServicesImpl).SetHwndPropServer(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: Int -> implemented(self) { (it as IAccPropServicesImpl).ClearHwndProps(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IAccPropServicesImpl).ComposeHwndIdentityString(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IAccPropServicesImpl).DecomposeHwndIdentityString(a0, a1, a2, a3, a4) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: Int -> implemented(self) { (it as IAccPropServicesImpl).SetHmenuPropServer(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IAccPropServicesImpl).ClearHmenuProps(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAccPropServicesImpl).ComposeHmenuIdentityString(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAccPropServicesImpl).DecomposeHmenuIdentityString(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIAccessible_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccessible_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccessible_9(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIAccessible_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIAccessible_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIAccessible_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIAccessible_13(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIAccessible_14(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIAccessible_15(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIAccessible_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAccessible_17(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIAccessible_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccessible_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccessible_20(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIAccessible_21(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAccessible_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 22).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), byValue(a4.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAccessible_23(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 23).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIAccessible_24(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIAccessible_25(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIAccessible_26(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIAccessible_27(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

open class IAccessible(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_accParent(ppdispParent: CPointer<*>?): Int = checkHresult(abiIAccessible_7(ptr, ppdispParent))
    fun get_accParent(ppdispParent: CValuesRef<*>?): Int = memScoped { get_accParent(ppdispParent?.getPointer(this)) }
    fun get_accChildCount(pcountChildren: CPointer<*>?): Int = checkHresult(abiIAccessible_8(ptr, pcountChildren))
    fun get_accChildCount(pcountChildren: CValuesRef<*>?): Int = memScoped { get_accChildCount(pcountChildren?.getPointer(this)) }
    fun get_accChild(varChild: CValue<windows.win32.system.variant.VARIANT>, ppdispChild: CPointer<*>?): Int = checkHresult(abiIAccessible_9(ptr, varChild, ppdispChild))
    fun get_accChild(varChild: CValue<windows.win32.system.variant.VARIANT>, ppdispChild: CValuesRef<*>?): Int = memScoped { get_accChild(varChild, ppdispChild?.getPointer(this)) }
    fun get_accName(varChild: CValue<windows.win32.system.variant.VARIANT>, pszName: CPointer<*>?): Int = checkHresult(abiIAccessible_10(ptr, varChild, pszName))
    fun get_accName(varChild: CValue<windows.win32.system.variant.VARIANT>, pszName: CValuesRef<*>?): Int = memScoped { get_accName(varChild, pszName?.getPointer(this)) }
    fun get_accValue(varChild: CValue<windows.win32.system.variant.VARIANT>, pszValue: CPointer<*>?): Int = checkHresult(abiIAccessible_11(ptr, varChild, pszValue))
    fun get_accValue(varChild: CValue<windows.win32.system.variant.VARIANT>, pszValue: CValuesRef<*>?): Int = memScoped { get_accValue(varChild, pszValue?.getPointer(this)) }
    fun get_accDescription(varChild: CValue<windows.win32.system.variant.VARIANT>, pszDescription: CPointer<*>?): Int = checkHresult(abiIAccessible_12(ptr, varChild, pszDescription))
    fun get_accDescription(varChild: CValue<windows.win32.system.variant.VARIANT>, pszDescription: CValuesRef<*>?): Int = memScoped { get_accDescription(varChild, pszDescription?.getPointer(this)) }
    fun get_accRole(varChild: CValue<windows.win32.system.variant.VARIANT>, pvarRole: CPointer<*>?): Int = checkHresult(abiIAccessible_13(ptr, varChild, pvarRole))
    fun get_accRole(varChild: CValue<windows.win32.system.variant.VARIANT>, pvarRole: CValuesRef<*>?): Int = memScoped { get_accRole(varChild, pvarRole?.getPointer(this)) }
    fun get_accState(varChild: CValue<windows.win32.system.variant.VARIANT>, pvarState: CPointer<*>?): Int = checkHresult(abiIAccessible_14(ptr, varChild, pvarState))
    fun get_accState(varChild: CValue<windows.win32.system.variant.VARIANT>, pvarState: CValuesRef<*>?): Int = memScoped { get_accState(varChild, pvarState?.getPointer(this)) }
    fun get_accHelp(varChild: CValue<windows.win32.system.variant.VARIANT>, pszHelp: CPointer<*>?): Int = checkHresult(abiIAccessible_15(ptr, varChild, pszHelp))
    fun get_accHelp(varChild: CValue<windows.win32.system.variant.VARIANT>, pszHelp: CValuesRef<*>?): Int = memScoped { get_accHelp(varChild, pszHelp?.getPointer(this)) }
    fun get_accHelpTopic(pszHelpFile: CPointer<*>?, varChild: CValue<windows.win32.system.variant.VARIANT>, pidTopic: CPointer<*>?): Int = checkHresult(abiIAccessible_16(ptr, pszHelpFile, varChild, pidTopic))
    fun get_accHelpTopic(pszHelpFile: CValuesRef<*>?, varChild: CValue<windows.win32.system.variant.VARIANT>, pidTopic: CValuesRef<*>?): Int = memScoped { get_accHelpTopic(pszHelpFile?.getPointer(this), varChild, pidTopic?.getPointer(this)) }
    fun get_accKeyboardShortcut(varChild: CValue<windows.win32.system.variant.VARIANT>, pszKeyboardShortcut: CPointer<*>?): Int = checkHresult(abiIAccessible_17(ptr, varChild, pszKeyboardShortcut))
    fun get_accKeyboardShortcut(varChild: CValue<windows.win32.system.variant.VARIANT>, pszKeyboardShortcut: CValuesRef<*>?): Int = memScoped { get_accKeyboardShortcut(varChild, pszKeyboardShortcut?.getPointer(this)) }
    fun get_accFocus(pvarChild: CPointer<*>?): Int = checkHresult(abiIAccessible_18(ptr, pvarChild))
    fun get_accFocus(pvarChild: CValuesRef<*>?): Int = memScoped { get_accFocus(pvarChild?.getPointer(this)) }
    fun get_accSelection(pvarChildren: CPointer<*>?): Int = checkHresult(abiIAccessible_19(ptr, pvarChildren))
    fun get_accSelection(pvarChildren: CValuesRef<*>?): Int = memScoped { get_accSelection(pvarChildren?.getPointer(this)) }
    fun get_accDefaultAction(varChild: CValue<windows.win32.system.variant.VARIANT>, pszDefaultAction: CPointer<*>?): Int = checkHresult(abiIAccessible_20(ptr, varChild, pszDefaultAction))
    fun get_accDefaultAction(varChild: CValue<windows.win32.system.variant.VARIANT>, pszDefaultAction: CValuesRef<*>?): Int = memScoped { get_accDefaultAction(varChild, pszDefaultAction?.getPointer(this)) }
    fun accSelect(flagsSelect: Int, varChild: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAccessible_21(ptr, flagsSelect, varChild))
    fun accLocation(pxLeft: CPointer<*>?, pyTop: CPointer<*>?, pcxWidth: CPointer<*>?, pcyHeight: CPointer<*>?, varChild: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAccessible_22(ptr, pxLeft, pyTop, pcxWidth, pcyHeight, varChild))
    fun accLocation(pxLeft: CValuesRef<*>?, pyTop: CValuesRef<*>?, pcxWidth: CValuesRef<*>?, pcyHeight: CValuesRef<*>?, varChild: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { accLocation(pxLeft?.getPointer(this), pyTop?.getPointer(this), pcxWidth?.getPointer(this), pcyHeight?.getPointer(this), varChild) }
    fun accNavigate(navDir: Int, varStart: CValue<windows.win32.system.variant.VARIANT>, pvarEndUpAt: CPointer<*>?): Int = checkHresult(abiIAccessible_23(ptr, navDir, varStart, pvarEndUpAt))
    fun accNavigate(navDir: Int, varStart: CValue<windows.win32.system.variant.VARIANT>, pvarEndUpAt: CValuesRef<*>?): Int = memScoped { accNavigate(navDir, varStart, pvarEndUpAt?.getPointer(this)) }
    fun accHitTest(xLeft: Int, yTop: Int, pvarChild: CPointer<*>?): Int = checkHresult(abiIAccessible_24(ptr, xLeft, yTop, pvarChild))
    fun accHitTest(xLeft: Int, yTop: Int, pvarChild: CValuesRef<*>?): Int = memScoped { accHitTest(xLeft, yTop, pvarChild?.getPointer(this)) }
    fun accDoDefaultAction(varChild: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIAccessible_25(ptr, varChild))
    fun put_accName(varChild: CValue<windows.win32.system.variant.VARIANT>, szName: CPointer<*>?): Int = checkHresult(abiIAccessible_26(ptr, varChild, szName))
    fun put_accName(varChild: CValue<windows.win32.system.variant.VARIANT>, szName: CValuesRef<*>?): Int = memScoped { put_accName(varChild, szName?.getPointer(this)) }
    fun put_accValue(varChild: CValue<windows.win32.system.variant.VARIANT>, szValue: CPointer<*>?): Int = checkHresult(abiIAccessible_27(ptr, varChild, szValue))
    fun put_accValue(varChild: CValue<windows.win32.system.variant.VARIANT>, szValue: CValuesRef<*>?): Int = memScoped { put_accValue(varChild, szValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x618736e0u, 0x3c3du, 0x11cfu, 0x810c00aa00389b71uL)
    }
}

interface IAccessibleImpl : windows.win32.system.com.IDispatchImpl {
    fun get_accParent(ppdispParent: COpaquePointer?): Int
    fun get_accChildCount(pcountChildren: COpaquePointer?): Int
    fun get_accFocus(pvarChild: COpaquePointer?): Int
    fun get_accSelection(pvarChildren: COpaquePointer?): Int
    fun accHitTest(xLeft: Int, yTop: Int, pvarChild: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x618736e0u, 0x3c3du, 0x11cfu, 0x810c00aa00389b71uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x618736e0u, 0x3c3du, 0x11cfu, 0x810c00aa00389b71uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccessibleImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAccessibleImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAccessibleImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAccessibleImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccessibleImpl).get_accParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccessibleImpl).get_accChildCount(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccessibleImpl).get_accFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccessibleImpl).get_accSelection(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IAccessibleImpl).accHitTest(a0, a1, a2) } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIAccessibleEx_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAccessibleEx_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAccessibleEx_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccessibleEx_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAccessibleEx(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetObjectForChild(idChild: Int, pRetVal: CPointer<*>?): Int = checkHresult(abiIAccessibleEx_3(ptr, idChild, pRetVal))
    fun GetObjectForChild(idChild: Int, pRetVal: CValuesRef<*>?): Int = memScoped { GetObjectForChild(idChild, pRetVal?.getPointer(this)) }
    fun GetIAccessiblePair(ppAcc: CPointer<*>?, pidChild: CPointer<*>?): Int = checkHresult(abiIAccessibleEx_4(ptr, ppAcc, pidChild))
    fun GetIAccessiblePair(ppAcc: CValuesRef<*>?, pidChild: CValuesRef<*>?): Int = memScoped { GetIAccessiblePair(ppAcc?.getPointer(this), pidChild?.getPointer(this)) }
    fun GetRuntimeId(pRetVal: CPointer<*>?): Int = checkHresult(abiIAccessibleEx_5(ptr, pRetVal))
    fun GetRuntimeId(pRetVal: CValuesRef<*>?): Int = memScoped { GetRuntimeId(pRetVal?.getPointer(this)) }
    fun ConvertReturnedElement(pIn: CPointer<*>?, ppRetValOut: CPointer<*>?): Int = checkHresult(abiIAccessibleEx_6(ptr, pIn, ppRetValOut))
    fun ConvertReturnedElement(pIn: CValuesRef<*>?, ppRetValOut: CValuesRef<*>?): Int = memScoped { ConvertReturnedElement(pIn?.getPointer(this), ppRetValOut?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8b80adau, 0x2c44u, 0x48d0u, 0x89be5ff23c9cd875uL)
    }
}

interface IAccessibleExImpl {
    fun GetObjectForChild(idChild: Int, pRetVal: COpaquePointer?): Int
    fun GetIAccessiblePair(ppAcc: COpaquePointer?, pidChild: COpaquePointer?): Int
    fun GetRuntimeId(pRetVal: COpaquePointer?): Int
    fun ConvertReturnedElement(pIn: COpaquePointer?, ppRetValOut: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8b80adau, 0x2c44u, 0x48d0u, 0x89be5ff23c9cd875uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf8b80adau, 0x2c44u, 0x48d0u, 0x89be5ff23c9cd875uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAccessibleExImpl).GetObjectForChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAccessibleExImpl).GetIAccessiblePair(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccessibleExImpl).GetRuntimeId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAccessibleExImpl).ConvertReturnedElement(a0, a1) } },
            ))
        }
    }
}

private fun abiIAccessibleHandler_3(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class IAccessibleHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AccessibleObjectFromID(hwnd: Int, lObjectID: Int, pIAccessible: CPointer<*>?): Int = checkHresult(abiIAccessibleHandler_3(ptr, hwnd, lObjectID, pIAccessible))
    fun AccessibleObjectFromID(hwnd: Int, lObjectID: Int, pIAccessible: CValuesRef<*>?): Int = memScoped { AccessibleObjectFromID(hwnd, lObjectID, pIAccessible?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3022430u, 0xabc4u, 0x11d0u, 0xbde200aa001a1953uL)
    }
}

interface IAccessibleHandlerImpl {
    fun AccessibleObjectFromID(hwnd: Int, lObjectID: Int, pIAccessible: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3022430u, 0xabc4u, 0x11d0u, 0xbde200aa001a1953uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3022430u, 0xabc4u, 0x11d0u, 0xbde200aa001a1953uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IAccessibleHandlerImpl).AccessibleObjectFromID(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAccessibleHostingElementProviders_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAccessibleHostingElementProviders_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAccessibleHostingElementProviders(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetEmbeddedFragmentRoots(pRetVal: CPointer<*>?): Int = checkHresult(abiIAccessibleHostingElementProviders_3(ptr, pRetVal))
    fun GetEmbeddedFragmentRoots(pRetVal: CValuesRef<*>?): Int = memScoped { GetEmbeddedFragmentRoots(pRetVal?.getPointer(this)) }
    fun GetObjectIdForProvider(pProvider: CPointer<*>?, pidObject: CPointer<*>?): Int = checkHresult(abiIAccessibleHostingElementProviders_4(ptr, pProvider, pidObject))
    fun GetObjectIdForProvider(pProvider: CValuesRef<*>?, pidObject: CValuesRef<*>?): Int = memScoped { GetObjectIdForProvider(pProvider?.getPointer(this), pidObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33ac331bu, 0x943eu, 0x4020u, 0xb295db37784974a3uL)
    }
}

interface IAccessibleHostingElementProvidersImpl {
    fun GetEmbeddedFragmentRoots(pRetVal: COpaquePointer?): Int
    fun GetObjectIdForProvider(pProvider: COpaquePointer?, pidObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33ac331bu, 0x943eu, 0x4020u, 0xb295db37784974a3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x33ac331bu, 0x943eu, 0x4020u, 0xb295db37784974a3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccessibleHostingElementProvidersImpl).GetEmbeddedFragmentRoots(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAccessibleHostingElementProvidersImpl).GetObjectIdForProvider(a0, a1) } },
            ))
        }
    }
}

private fun abiIAccessibleWindowlessSite_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIAccessibleWindowlessSite_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAccessibleWindowlessSite_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAccessibleWindowlessSite_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAccessibleWindowlessSite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AcquireObjectIdRange(rangeSize: Int, pRangeOwner: CPointer<*>?, pRangeBase: CPointer<*>?): Int = checkHresult(abiIAccessibleWindowlessSite_3(ptr, rangeSize, pRangeOwner, pRangeBase))
    fun AcquireObjectIdRange(rangeSize: Int, pRangeOwner: CValuesRef<*>?, pRangeBase: CValuesRef<*>?): Int = memScoped { AcquireObjectIdRange(rangeSize, pRangeOwner?.getPointer(this), pRangeBase?.getPointer(this)) }
    fun ReleaseObjectIdRange(rangeBase: Int, pRangeOwner: CPointer<*>?): Int = checkHresult(abiIAccessibleWindowlessSite_4(ptr, rangeBase, pRangeOwner))
    fun ReleaseObjectIdRange(rangeBase: Int, pRangeOwner: CValuesRef<*>?): Int = memScoped { ReleaseObjectIdRange(rangeBase, pRangeOwner?.getPointer(this)) }
    fun QueryObjectIdRanges(pRangesOwner: CPointer<*>?, psaRanges: CPointer<*>?): Int = checkHresult(abiIAccessibleWindowlessSite_5(ptr, pRangesOwner, psaRanges))
    fun QueryObjectIdRanges(pRangesOwner: CValuesRef<*>?, psaRanges: CValuesRef<*>?): Int = memScoped { QueryObjectIdRanges(pRangesOwner?.getPointer(this), psaRanges?.getPointer(this)) }
    fun GetParentAccessible(ppParent: CPointer<*>?): Int = checkHresult(abiIAccessibleWindowlessSite_6(ptr, ppParent))
    fun GetParentAccessible(ppParent: CValuesRef<*>?): Int = memScoped { GetParentAccessible(ppParent?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf3abd9cu, 0x76dau, 0x4389u, 0x9eb61427d25abab7uL)
    }
}

interface IAccessibleWindowlessSiteImpl {
    fun AcquireObjectIdRange(rangeSize: Int, pRangeOwner: COpaquePointer?, pRangeBase: COpaquePointer?): Int
    fun ReleaseObjectIdRange(rangeBase: Int, pRangeOwner: COpaquePointer?): Int
    fun QueryObjectIdRanges(pRangesOwner: COpaquePointer?, psaRanges: COpaquePointer?): Int
    fun GetParentAccessible(ppParent: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf3abd9cu, 0x76dau, 0x4389u, 0x9eb61427d25abab7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbf3abd9cu, 0x76dau, 0x4389u, 0x9eb61427d25abab7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAccessibleWindowlessSiteImpl).AcquireObjectIdRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAccessibleWindowlessSiteImpl).ReleaseObjectIdRange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAccessibleWindowlessSiteImpl).QueryObjectIdRanges(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccessibleWindowlessSiteImpl).GetParentAccessible(a0) } },
            ))
        }
    }
}

private fun abiIAnnotationProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnnotationProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnnotationProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnnotationProvider_6_67269(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnnotationProvider_7_67270(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAnnotationProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_AnnotationTypeId(retVal: CPointer<*>?): Int = checkHresult(abiIAnnotationProvider_3(ptr, retVal))
    fun get_AnnotationTypeId(retVal: CValuesRef<*>?): Int = memScoped { get_AnnotationTypeId(retVal?.getPointer(this)) }
    fun get_AnnotationTypeName(retVal: CPointer<*>?): Int = checkHresult(abiIAnnotationProvider_4(ptr, retVal))
    fun get_AnnotationTypeName(retVal: CValuesRef<*>?): Int = memScoped { get_AnnotationTypeName(retVal?.getPointer(this)) }
    fun get_Author(retVal: CPointer<*>?): Int = checkHresult(abiIAnnotationProvider_5(ptr, retVal))
    fun get_Author(retVal: CValuesRef<*>?): Int = memScoped { get_Author(retVal?.getPointer(this)) }
    fun get_DateTime(retVal: CPointer<*>?): Int = checkHresult(abiIAnnotationProvider_6_67269(ptr, retVal))
    fun get_DateTime(retVal: CValuesRef<*>?): Int = memScoped { get_DateTime(retVal?.getPointer(this)) }
    fun get_Target(retVal: CPointer<*>?): Int = checkHresult(abiIAnnotationProvider_7_67270(ptr, retVal))
    fun get_Target(retVal: CValuesRef<*>?): Int = memScoped { get_Target(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf95c7e80u, 0xbd63u, 0x4601u, 0x9782445ebff011fcuL)
    }
}

interface IAnnotationProviderImpl {
    fun get_AnnotationTypeId(retVal: COpaquePointer?): Int
    fun get_AnnotationTypeName(retVal: COpaquePointer?): Int
    fun get_Author(retVal: COpaquePointer?): Int
    fun get_DateTime(retVal: COpaquePointer?): Int
    fun get_Target(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf95c7e80u, 0xbd63u, 0x4601u, 0x9782445ebff011fcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf95c7e80u, 0xbd63u, 0x4601u, 0x9782445ebff011fcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAnnotationProviderImpl).get_AnnotationTypeId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAnnotationProviderImpl).get_AnnotationTypeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAnnotationProviderImpl).get_Author(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAnnotationProviderImpl).get_DateTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAnnotationProviderImpl).get_Target(a0) } },
            ))
        }
    }
}

private fun abiICustomNavigationProvider_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ICustomNavigationProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Navigate(direction: Int, pRetVal: CPointer<*>?): Int = checkHresult(abiICustomNavigationProvider_3(ptr, direction, pRetVal))
    fun Navigate(direction: Int, pRetVal: CValuesRef<*>?): Int = memScoped { Navigate(direction, pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2062a28au, 0x8c07u, 0x4b94u, 0x8e127037c622aeb8uL)
    }
}

interface ICustomNavigationProviderImpl {
    fun Navigate(direction: Int, pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2062a28au, 0x8c07u, 0x4b94u, 0x8e127037c622aeb8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2062a28au, 0x8c07u, 0x4b94u, 0x8e127037c622aeb8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ICustomNavigationProviderImpl).Navigate(a0, a1) } },
            ))
        }
    }
}

private fun abiIDockProvider_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDockProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDockProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetDockPosition(dockPosition: Int): Int = checkHresult(abiIDockProvider_3(ptr, dockPosition))
    fun get_DockPosition(pRetVal: CPointer<*>?): Int = checkHresult(abiIDockProvider_4(ptr, pRetVal))
    fun get_DockPosition(pRetVal: CValuesRef<*>?): Int = memScoped { get_DockPosition(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x159bc72cu, 0x4ad3u, 0x485eu, 0x9637d7052edf0146uL)
    }
}

interface IDockProviderImpl {
    fun SetDockPosition(dockPosition: Int): Int
    fun get_DockPosition(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x159bc72cu, 0x4ad3u, 0x485eu, 0x9637d7052edf0146uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x159bc72cu, 0x4ad3u, 0x485eu, 0x9637d7052edf0146uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDockProviderImpl).SetDockPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDockProviderImpl).get_DockPosition(a0) } },
            ))
        }
    }
}

private fun abiIDragProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDragProvider_6_67277(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDragProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_IsGrabbed(pRetVal: CPointer<*>?): Int = checkHresult(abiIDragProvider_3(ptr, pRetVal))
    fun get_IsGrabbed(pRetVal: CValuesRef<*>?): Int = memScoped { get_IsGrabbed(pRetVal?.getPointer(this)) }
    fun get_DropEffect(pRetVal: CPointer<*>?): Int = checkHresult(abiIDragProvider_4(ptr, pRetVal))
    fun get_DropEffect(pRetVal: CValuesRef<*>?): Int = memScoped { get_DropEffect(pRetVal?.getPointer(this)) }
    fun get_DropEffects(pRetVal: CPointer<*>?): Int = checkHresult(abiIDragProvider_5(ptr, pRetVal))
    fun get_DropEffects(pRetVal: CValuesRef<*>?): Int = memScoped { get_DropEffects(pRetVal?.getPointer(this)) }
    fun GetGrabbedItems(pRetVal: CPointer<*>?): Int = checkHresult(abiIDragProvider_6_67277(ptr, pRetVal))
    fun GetGrabbedItems(pRetVal: CValuesRef<*>?): Int = memScoped { GetGrabbedItems(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6aa7bbbbu, 0x7ff9u, 0x497du, 0x904fd20b897929d8uL)
    }
}

interface IDragProviderImpl {
    fun get_IsGrabbed(pRetVal: COpaquePointer?): Int
    fun get_DropEffect(pRetVal: COpaquePointer?): Int
    fun get_DropEffects(pRetVal: COpaquePointer?): Int
    fun GetGrabbedItems(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6aa7bbbbu, 0x7ff9u, 0x497du, 0x904fd20b897929d8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6aa7bbbbu, 0x7ff9u, 0x497du, 0x904fd20b897929d8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDragProviderImpl).get_IsGrabbed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDragProviderImpl).get_DropEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDragProviderImpl).get_DropEffects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDragProviderImpl).GetGrabbedItems(a0) } },
            ))
        }
    }
}

private fun abiIDropTargetProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDropTargetProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDropTargetProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_DropTargetEffect(pRetVal: CPointer<*>?): Int = checkHresult(abiIDropTargetProvider_3(ptr, pRetVal))
    fun get_DropTargetEffect(pRetVal: CValuesRef<*>?): Int = memScoped { get_DropTargetEffect(pRetVal?.getPointer(this)) }
    fun get_DropTargetEffects(pRetVal: CPointer<*>?): Int = checkHresult(abiIDropTargetProvider_4(ptr, pRetVal))
    fun get_DropTargetEffects(pRetVal: CValuesRef<*>?): Int = memScoped { get_DropTargetEffects(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbae82bfdu, 0x358au, 0x481cu, 0x85a0d8b4d90a5d61uL)
    }
}

interface IDropTargetProviderImpl {
    fun get_DropTargetEffect(pRetVal: COpaquePointer?): Int
    fun get_DropTargetEffects(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbae82bfdu, 0x358au, 0x481cu, 0x85a0d8b4d90a5d61uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbae82bfdu, 0x358au, 0x481cu, 0x85a0d8b4d90a5d61uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDropTargetProviderImpl).get_DropTargetEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDropTargetProviderImpl).get_DropTargetEffects(a0) } },
            ))
        }
    }
}

private fun abiIExpandCollapseProvider_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIExpandCollapseProvider_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIExpandCollapseProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IExpandCollapseProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Expand(): Int = checkHresult(abiIExpandCollapseProvider_3(ptr))
    fun Collapse(): Int = checkHresult(abiIExpandCollapseProvider_4(ptr))
    fun get_ExpandCollapseState(pRetVal: CPointer<*>?): Int = checkHresult(abiIExpandCollapseProvider_5(ptr, pRetVal))
    fun get_ExpandCollapseState(pRetVal: CValuesRef<*>?): Int = memScoped { get_ExpandCollapseState(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd847d3a5u, 0xcab0u, 0x4a98u, 0x8c32ecb45c59ad24uL)
    }
}

interface IExpandCollapseProviderImpl {
    fun Expand(): Int
    fun Collapse(): Int
    fun get_ExpandCollapseState(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd847d3a5u, 0xcab0u, 0x4a98u, 0x8c32ecb45c59ad24uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd847d3a5u, 0xcab0u, 0x4a98u, 0x8c32ecb45c59ad24uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IExpandCollapseProviderImpl).Expand() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IExpandCollapseProviderImpl).Collapse() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExpandCollapseProviderImpl).get_ExpandCollapseState(a0) } },
            ))
        }
    }
}

private fun abiIGridItemProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridItemProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridItemProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridItemProvider_6_67286(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridItemProvider_7_67287(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGridItemProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Row(pRetVal: CPointer<*>?): Int = checkHresult(abiIGridItemProvider_3(ptr, pRetVal))
    fun get_Row(pRetVal: CValuesRef<*>?): Int = memScoped { get_Row(pRetVal?.getPointer(this)) }
    fun get_Column(pRetVal: CPointer<*>?): Int = checkHresult(abiIGridItemProvider_4(ptr, pRetVal))
    fun get_Column(pRetVal: CValuesRef<*>?): Int = memScoped { get_Column(pRetVal?.getPointer(this)) }
    fun get_RowSpan(pRetVal: CPointer<*>?): Int = checkHresult(abiIGridItemProvider_5(ptr, pRetVal))
    fun get_RowSpan(pRetVal: CValuesRef<*>?): Int = memScoped { get_RowSpan(pRetVal?.getPointer(this)) }
    fun get_ColumnSpan(pRetVal: CPointer<*>?): Int = checkHresult(abiIGridItemProvider_6_67286(ptr, pRetVal))
    fun get_ColumnSpan(pRetVal: CValuesRef<*>?): Int = memScoped { get_ColumnSpan(pRetVal?.getPointer(this)) }
    fun get_ContainingGrid(pRetVal: CPointer<*>?): Int = checkHresult(abiIGridItemProvider_7_67287(ptr, pRetVal))
    fun get_ContainingGrid(pRetVal: CValuesRef<*>?): Int = memScoped { get_ContainingGrid(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd02541f1u, 0xfb81u, 0x4d64u, 0xae32f520f8a6dbd1uL)
    }
}

interface IGridItemProviderImpl {
    fun get_Row(pRetVal: COpaquePointer?): Int
    fun get_Column(pRetVal: COpaquePointer?): Int
    fun get_RowSpan(pRetVal: COpaquePointer?): Int
    fun get_ColumnSpan(pRetVal: COpaquePointer?): Int
    fun get_ContainingGrid(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd02541f1u, 0xfb81u, 0x4d64u, 0xae32f520f8a6dbd1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd02541f1u, 0xfb81u, 0x4d64u, 0xae32f520f8a6dbd1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGridItemProviderImpl).get_Row(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGridItemProviderImpl).get_Column(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGridItemProviderImpl).get_RowSpan(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGridItemProviderImpl).get_ColumnSpan(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGridItemProviderImpl).get_ContainingGrid(a0) } },
            ))
        }
    }
}

private fun abiIGridProvider_3(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIGridProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGridProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IGridProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetItem(row: Int, column: Int, pRetVal: CPointer<*>?): Int = checkHresult(abiIGridProvider_3(ptr, row, column, pRetVal))
    fun GetItem(row: Int, column: Int, pRetVal: CValuesRef<*>?): Int = memScoped { GetItem(row, column, pRetVal?.getPointer(this)) }
    fun get_RowCount(pRetVal: CPointer<*>?): Int = checkHresult(abiIGridProvider_4(ptr, pRetVal))
    fun get_RowCount(pRetVal: CValuesRef<*>?): Int = memScoped { get_RowCount(pRetVal?.getPointer(this)) }
    fun get_ColumnCount(pRetVal: CPointer<*>?): Int = checkHresult(abiIGridProvider_5(ptr, pRetVal))
    fun get_ColumnCount(pRetVal: CValuesRef<*>?): Int = memScoped { get_ColumnCount(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb17d6187u, 0x907u, 0x464bu, 0xa1680ef17a1572b1uL)
    }
}

interface IGridProviderImpl {
    fun GetItem(row: Int, column: Int, pRetVal: COpaquePointer?): Int
    fun get_RowCount(pRetVal: COpaquePointer?): Int
    fun get_ColumnCount(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb17d6187u, 0x907u, 0x464bu, 0xa1680ef17a1572b1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb17d6187u, 0x907u, 0x464bu, 0xa1680ef17a1572b1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IGridProviderImpl).GetItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGridProviderImpl).get_RowCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IGridProviderImpl).get_ColumnCount(a0) } },
            ))
        }
    }
}

private fun abiIInvokeProvider_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IInvokeProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Invoke(): Int = checkHresult(abiIInvokeProvider_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54fcb24bu, 0xe18eu, 0x47a2u, 0xb4d3eccbe77599a2uL)
    }
}

interface IInvokeProviderImpl {
    fun Invoke(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x54fcb24bu, 0xe18eu, 0x47a2u, 0xb4d3eccbe77599a2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x54fcb24bu, 0xe18eu, 0x47a2u, 0xb4d3eccbe77599a2uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInvokeProviderImpl).Invoke() } },
            ))
        }
    }
}

private fun abiIItemContainerProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CValue<windows.win32.system.variant.VARIANT>, a3: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a3)) }

open class IItemContainerProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FindItemByProperty(pStartAfter: CPointer<*>?, propertyId: Int, value0: CValue<windows.win32.system.variant.VARIANT>, pFound: CPointer<*>?): Int = checkHresult(abiIItemContainerProvider_3(ptr, pStartAfter, propertyId, value0, pFound))
    fun FindItemByProperty(pStartAfter: CValuesRef<*>?, propertyId: Int, value0: CValue<windows.win32.system.variant.VARIANT>, pFound: CValuesRef<*>?): Int = memScoped { FindItemByProperty(pStartAfter?.getPointer(this), propertyId, value0, pFound?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe747770bu, 0x39ceu, 0x4382u, 0xab30d8fb3f336f24uL)
    }
}

interface IItemContainerProviderImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe747770bu, 0x39ceu, 0x4382u, 0xab30d8fb3f336f24uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe747770bu, 0x39ceu, 0x4382u, 0xab30d8fb3f336f24uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiILegacyIAccessibleProvider_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiILegacyIAccessibleProvider_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiILegacyIAccessibleProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILegacyIAccessibleProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILegacyIAccessibleProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILegacyIAccessibleProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILegacyIAccessibleProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILegacyIAccessibleProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILegacyIAccessibleProvider_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILegacyIAccessibleProvider_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILegacyIAccessibleProvider_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILegacyIAccessibleProvider_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILegacyIAccessibleProvider_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILegacyIAccessibleProvider_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ILegacyIAccessibleProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Select(flagsSelect: Int): Int = checkHresult(abiILegacyIAccessibleProvider_3(ptr, flagsSelect))
    fun DoDefaultAction(): Int = checkHresult(abiILegacyIAccessibleProvider_4(ptr))
    fun SetValue(szValue: CPointer<*>?): Int = checkHresult(abiILegacyIAccessibleProvider_5(ptr, szValue))
    fun SetValue(szValue: CValuesRef<*>?): Int = memScoped { SetValue(szValue?.getPointer(this)) }
    fun GetIAccessible(ppAccessible: CPointer<*>?): Int = checkHresult(abiILegacyIAccessibleProvider_6(ptr, ppAccessible))
    fun GetIAccessible(ppAccessible: CValuesRef<*>?): Int = memScoped { GetIAccessible(ppAccessible?.getPointer(this)) }
    fun get_ChildId(pRetVal: CPointer<*>?): Int = checkHresult(abiILegacyIAccessibleProvider_7(ptr, pRetVal))
    fun get_ChildId(pRetVal: CValuesRef<*>?): Int = memScoped { get_ChildId(pRetVal?.getPointer(this)) }
    fun get_Name(pszName: CPointer<*>?): Int = checkHresult(abiILegacyIAccessibleProvider_8(ptr, pszName))
    fun get_Name(pszName: CValuesRef<*>?): Int = memScoped { get_Name(pszName?.getPointer(this)) }
    fun get_Value(pszValue: CPointer<*>?): Int = checkHresult(abiILegacyIAccessibleProvider_9(ptr, pszValue))
    fun get_Value(pszValue: CValuesRef<*>?): Int = memScoped { get_Value(pszValue?.getPointer(this)) }
    fun get_Description(pszDescription: CPointer<*>?): Int = checkHresult(abiILegacyIAccessibleProvider_10(ptr, pszDescription))
    fun get_Description(pszDescription: CValuesRef<*>?): Int = memScoped { get_Description(pszDescription?.getPointer(this)) }
    fun get_Role(pdwRole: CPointer<*>?): Int = checkHresult(abiILegacyIAccessibleProvider_11(ptr, pdwRole))
    fun get_Role(pdwRole: CValuesRef<*>?): Int = memScoped { get_Role(pdwRole?.getPointer(this)) }
    fun get_State(pdwState: CPointer<*>?): Int = checkHresult(abiILegacyIAccessibleProvider_12(ptr, pdwState))
    fun get_State(pdwState: CValuesRef<*>?): Int = memScoped { get_State(pdwState?.getPointer(this)) }
    fun get_Help(pszHelp: CPointer<*>?): Int = checkHresult(abiILegacyIAccessibleProvider_13(ptr, pszHelp))
    fun get_Help(pszHelp: CValuesRef<*>?): Int = memScoped { get_Help(pszHelp?.getPointer(this)) }
    fun get_KeyboardShortcut(pszKeyboardShortcut: CPointer<*>?): Int = checkHresult(abiILegacyIAccessibleProvider_14(ptr, pszKeyboardShortcut))
    fun get_KeyboardShortcut(pszKeyboardShortcut: CValuesRef<*>?): Int = memScoped { get_KeyboardShortcut(pszKeyboardShortcut?.getPointer(this)) }
    fun GetSelection(pvarSelectedChildren: CPointer<*>?): Int = checkHresult(abiILegacyIAccessibleProvider_15(ptr, pvarSelectedChildren))
    fun GetSelection(pvarSelectedChildren: CValuesRef<*>?): Int = memScoped { GetSelection(pvarSelectedChildren?.getPointer(this)) }
    fun get_DefaultAction(pszDefaultAction: CPointer<*>?): Int = checkHresult(abiILegacyIAccessibleProvider_16(ptr, pszDefaultAction))
    fun get_DefaultAction(pszDefaultAction: CValuesRef<*>?): Int = memScoped { get_DefaultAction(pszDefaultAction?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe44c3566u, 0x915du, 0x4070u, 0x99c6047bff5a08f5uL)
    }
}

interface ILegacyIAccessibleProviderImpl {
    fun Select(flagsSelect: Int): Int
    fun DoDefaultAction(): Int
    fun SetValue(szValue: COpaquePointer?): Int
    fun GetIAccessible(ppAccessible: COpaquePointer?): Int
    fun get_ChildId(pRetVal: COpaquePointer?): Int
    fun get_Name(pszName: COpaquePointer?): Int
    fun get_Value(pszValue: COpaquePointer?): Int
    fun get_Description(pszDescription: COpaquePointer?): Int
    fun get_Role(pdwRole: COpaquePointer?): Int
    fun get_State(pdwState: COpaquePointer?): Int
    fun get_Help(pszHelp: COpaquePointer?): Int
    fun get_KeyboardShortcut(pszKeyboardShortcut: COpaquePointer?): Int
    fun GetSelection(pvarSelectedChildren: COpaquePointer?): Int
    fun get_DefaultAction(pszDefaultAction: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe44c3566u, 0x915du, 0x4070u, 0x99c6047bff5a08f5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe44c3566u, 0x915du, 0x4070u, 0x99c6047bff5a08f5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ILegacyIAccessibleProviderImpl).Select(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ILegacyIAccessibleProviderImpl).DoDefaultAction() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILegacyIAccessibleProviderImpl).SetValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILegacyIAccessibleProviderImpl).GetIAccessible(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILegacyIAccessibleProviderImpl).get_ChildId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILegacyIAccessibleProviderImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILegacyIAccessibleProviderImpl).get_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILegacyIAccessibleProviderImpl).get_Description(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILegacyIAccessibleProviderImpl).get_Role(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILegacyIAccessibleProviderImpl).get_State(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILegacyIAccessibleProviderImpl).get_Help(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILegacyIAccessibleProviderImpl).get_KeyboardShortcut(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILegacyIAccessibleProviderImpl).GetSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILegacyIAccessibleProviderImpl).get_DefaultAction(a0) } },
            ))
        }
    }
}

private fun abiIMultipleViewProvider_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMultipleViewProvider_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMultipleViewProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMultipleViewProvider_6_67310(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMultipleViewProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetViewName(viewId: Int, pRetVal: CPointer<*>?): Int = checkHresult(abiIMultipleViewProvider_3(ptr, viewId, pRetVal))
    fun GetViewName(viewId: Int, pRetVal: CValuesRef<*>?): Int = memScoped { GetViewName(viewId, pRetVal?.getPointer(this)) }
    fun SetCurrentView(viewId: Int): Int = checkHresult(abiIMultipleViewProvider_4(ptr, viewId))
    fun get_CurrentView(pRetVal: CPointer<*>?): Int = checkHresult(abiIMultipleViewProvider_5(ptr, pRetVal))
    fun get_CurrentView(pRetVal: CValuesRef<*>?): Int = memScoped { get_CurrentView(pRetVal?.getPointer(this)) }
    fun GetSupportedViews(pRetVal: CPointer<*>?): Int = checkHresult(abiIMultipleViewProvider_6_67310(ptr, pRetVal))
    fun GetSupportedViews(pRetVal: CValuesRef<*>?): Int = memScoped { GetSupportedViews(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6278cab1u, 0xb556u, 0x4a1au, 0xb4e0418acc523201uL)
    }
}

interface IMultipleViewProviderImpl {
    fun GetViewName(viewId: Int, pRetVal: COpaquePointer?): Int
    fun SetCurrentView(viewId: Int): Int
    fun get_CurrentView(pRetVal: COpaquePointer?): Int
    fun GetSupportedViews(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6278cab1u, 0xb556u, 0x4a1au, 0xb4e0418acc523201uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6278cab1u, 0xb556u, 0x4a1au, 0xb4e0418acc523201uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMultipleViewProviderImpl).GetViewName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMultipleViewProviderImpl).SetCurrentView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultipleViewProviderImpl).get_CurrentView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMultipleViewProviderImpl).GetSupportedViews(a0) } },
            ))
        }
    }
}

private fun abiIObjectModelProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IObjectModelProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetUnderlyingObjectModel(ppUnknown: CPointer<*>?): Int = checkHresult(abiIObjectModelProvider_3(ptr, ppUnknown))
    fun GetUnderlyingObjectModel(ppUnknown: CValuesRef<*>?): Int = memScoped { GetUnderlyingObjectModel(ppUnknown?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ad86ebdu, 0xf5efu, 0x483du, 0xbb18b1042a475d64uL)
    }
}

interface IObjectModelProviderImpl {
    fun GetUnderlyingObjectModel(ppUnknown: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ad86ebdu, 0xf5efu, 0x483du, 0xbb18b1042a475d64uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3ad86ebdu, 0xf5efu, 0x483du, 0xbb18b1042a475d64uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IObjectModelProviderImpl).GetUnderlyingObjectModel(a0) } },
            ))
        }
    }
}

private fun abiIProxyProviderWinEventHandler_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, a3, address(a4))

open class IProxyProviderWinEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RespondToWinEvent(idWinEvent: UInt, hwnd: CPointer<*>?, idObject: Int, idChild: Int, pSink: CPointer<*>?): Int = checkHresult(abiIProxyProviderWinEventHandler_3(ptr, idWinEvent, hwnd, idObject, idChild, pSink))
    fun RespondToWinEvent(idWinEvent: UInt, hwnd: CValuesRef<*>?, idObject: Int, idChild: Int, pSink: CValuesRef<*>?): Int = memScoped { RespondToWinEvent(idWinEvent, hwnd?.getPointer(this), idObject, idChild, pSink?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89592ad4u, 0xf4e0u, 0x43d5u, 0xa3b6bad7e111b435uL)
    }
}

interface IProxyProviderWinEventHandlerImpl {
    fun RespondToWinEvent(idWinEvent: UInt, hwnd: COpaquePointer?, idObject: Int, idChild: Int, pSink: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89592ad4u, 0xf4e0u, 0x43d5u, 0xa3b6bad7e111b435uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x89592ad4u, 0xf4e0u, 0x43d5u, 0xa3b6bad7e111b435uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IProxyProviderWinEventHandlerImpl).RespondToWinEvent(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIProxyProviderWinEventSink_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIProxyProviderWinEventSink_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIProxyProviderWinEventSink_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

open class IProxyProviderWinEventSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddAutomationPropertyChangedEvent(pProvider: CPointer<*>?, id: Int, newValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIProxyProviderWinEventSink_3(ptr, pProvider, id, newValue))
    fun AddAutomationPropertyChangedEvent(pProvider: CValuesRef<*>?, id: Int, newValue: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { AddAutomationPropertyChangedEvent(pProvider?.getPointer(this), id, newValue) }
    fun AddAutomationEvent(pProvider: CPointer<*>?, id: Int): Int = checkHresult(abiIProxyProviderWinEventSink_4(ptr, pProvider, id))
    fun AddAutomationEvent(pProvider: CValuesRef<*>?, id: Int): Int = memScoped { AddAutomationEvent(pProvider?.getPointer(this), id) }
    fun AddStructureChangedEvent(pProvider: CPointer<*>?, structureChangeType: Int, runtimeId: CPointer<*>?): Int = checkHresult(abiIProxyProviderWinEventSink_5(ptr, pProvider, structureChangeType, runtimeId))
    fun AddStructureChangedEvent(pProvider: CValuesRef<*>?, structureChangeType: Int, runtimeId: CValuesRef<*>?): Int = memScoped { AddStructureChangedEvent(pProvider?.getPointer(this), structureChangeType, runtimeId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4fd82b78u, 0xa43eu, 0x46acu, 0x98030a6969c7c183uL)
    }
}

interface IProxyProviderWinEventSinkImpl {
    fun AddAutomationEvent(pProvider: COpaquePointer?, id: Int): Int
    fun AddStructureChangedEvent(pProvider: COpaquePointer?, structureChangeType: Int, runtimeId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4fd82b78u, 0xa43eu, 0x46acu, 0x98030a6969c7c183uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4fd82b78u, 0xa43eu, 0x46acu, 0x98030a6969c7c183uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IProxyProviderWinEventSinkImpl).AddAutomationEvent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IProxyProviderWinEventSinkImpl).AddStructureChangedEvent(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRangeValueProvider_3(self: COpaquePointer?, a0: Double): Int = method(self, 3).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIRangeValueProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValueProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValueProvider_6_67319(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValueProvider_7_67320(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValueProvider_8_67321(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRangeValueProvider_9_67322(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRangeValueProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetValue(`val`: Double): Int = checkHresult(abiIRangeValueProvider_3(ptr, `val`))
    fun get_Value(pRetVal: CPointer<*>?): Int = checkHresult(abiIRangeValueProvider_4(ptr, pRetVal))
    fun get_Value(pRetVal: CValuesRef<*>?): Int = memScoped { get_Value(pRetVal?.getPointer(this)) }
    fun get_IsReadOnly(pRetVal: CPointer<*>?): Int = checkHresult(abiIRangeValueProvider_5(ptr, pRetVal))
    fun get_IsReadOnly(pRetVal: CValuesRef<*>?): Int = memScoped { get_IsReadOnly(pRetVal?.getPointer(this)) }
    fun get_Maximum(pRetVal: CPointer<*>?): Int = checkHresult(abiIRangeValueProvider_6_67319(ptr, pRetVal))
    fun get_Maximum(pRetVal: CValuesRef<*>?): Int = memScoped { get_Maximum(pRetVal?.getPointer(this)) }
    fun get_Minimum(pRetVal: CPointer<*>?): Int = checkHresult(abiIRangeValueProvider_7_67320(ptr, pRetVal))
    fun get_Minimum(pRetVal: CValuesRef<*>?): Int = memScoped { get_Minimum(pRetVal?.getPointer(this)) }
    fun get_LargeChange(pRetVal: CPointer<*>?): Int = checkHresult(abiIRangeValueProvider_8_67321(ptr, pRetVal))
    fun get_LargeChange(pRetVal: CValuesRef<*>?): Int = memScoped { get_LargeChange(pRetVal?.getPointer(this)) }
    fun get_SmallChange(pRetVal: CPointer<*>?): Int = checkHresult(abiIRangeValueProvider_9_67322(ptr, pRetVal))
    fun get_SmallChange(pRetVal: CValuesRef<*>?): Int = memScoped { get_SmallChange(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36dc7aefu, 0x33e6u, 0x4691u, 0xafe12be7274b3d33uL)
    }
}

interface IRangeValueProviderImpl {
    fun SetValue(`val`: Double): Int
    fun get_Value(pRetVal: COpaquePointer?): Int
    fun get_IsReadOnly(pRetVal: COpaquePointer?): Int
    fun get_Maximum(pRetVal: COpaquePointer?): Int
    fun get_Minimum(pRetVal: COpaquePointer?): Int
    fun get_LargeChange(pRetVal: COpaquePointer?): Int
    fun get_SmallChange(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36dc7aefu, 0x33e6u, 0x4691u, 0xafe12be7274b3d33uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x36dc7aefu, 0x33e6u, 0x4691u, 0xafe12be7274b3d33uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IRangeValueProviderImpl).SetValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRangeValueProviderImpl).get_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRangeValueProviderImpl).get_IsReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRangeValueProviderImpl).get_Maximum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRangeValueProviderImpl).get_Minimum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRangeValueProviderImpl).get_LargeChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRangeValueProviderImpl).get_SmallChange(a0) } },
            ))
        }
    }
}

private fun abiIRawElementProviderAdviseEvents_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRawElementProviderAdviseEvents_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IRawElementProviderAdviseEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AdviseEventAdded(eventId: Int, propertyIDs: CPointer<*>?): Int = checkHresult(abiIRawElementProviderAdviseEvents_3(ptr, eventId, propertyIDs))
    fun AdviseEventAdded(eventId: Int, propertyIDs: CValuesRef<*>?): Int = memScoped { AdviseEventAdded(eventId, propertyIDs?.getPointer(this)) }
    fun AdviseEventRemoved(eventId: Int, propertyIDs: CPointer<*>?): Int = checkHresult(abiIRawElementProviderAdviseEvents_4(ptr, eventId, propertyIDs))
    fun AdviseEventRemoved(eventId: Int, propertyIDs: CValuesRef<*>?): Int = memScoped { AdviseEventRemoved(eventId, propertyIDs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa407b27bu, 0xf6du, 0x4427u, 0x9292473c7bf93258uL)
    }
}

interface IRawElementProviderAdviseEventsImpl {
    fun AdviseEventAdded(eventId: Int, propertyIDs: COpaquePointer?): Int
    fun AdviseEventRemoved(eventId: Int, propertyIDs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa407b27bu, 0xf6du, 0x4427u, 0x9292473c7bf93258uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa407b27bu, 0xf6du, 0x4427u, 0x9292473c7bf93258uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRawElementProviderAdviseEventsImpl).AdviseEventAdded(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRawElementProviderAdviseEventsImpl).AdviseEventRemoved(a0, a1) } },
            ))
        }
    }
}

private fun abiIRawElementProviderFragment_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRawElementProviderFragment_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawElementProviderFragment_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawElementProviderFragment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawElementProviderFragment_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRawElementProviderFragment_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRawElementProviderFragment(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Navigate(direction: Int, pRetVal: CPointer<*>?): Int = checkHresult(abiIRawElementProviderFragment_3(ptr, direction, pRetVal))
    fun Navigate(direction: Int, pRetVal: CValuesRef<*>?): Int = memScoped { Navigate(direction, pRetVal?.getPointer(this)) }
    fun GetRuntimeId(pRetVal: CPointer<*>?): Int = checkHresult(abiIRawElementProviderFragment_4(ptr, pRetVal))
    fun GetRuntimeId(pRetVal: CValuesRef<*>?): Int = memScoped { GetRuntimeId(pRetVal?.getPointer(this)) }
    fun get_BoundingRectangle(pRetVal: CPointer<*>?): Int = checkHresult(abiIRawElementProviderFragment_5(ptr, pRetVal))
    fun get_BoundingRectangle(pRetVal: CValuesRef<*>?): Int = memScoped { get_BoundingRectangle(pRetVal?.getPointer(this)) }
    fun GetEmbeddedFragmentRoots(pRetVal: CPointer<*>?): Int = checkHresult(abiIRawElementProviderFragment_6(ptr, pRetVal))
    fun GetEmbeddedFragmentRoots(pRetVal: CValuesRef<*>?): Int = memScoped { GetEmbeddedFragmentRoots(pRetVal?.getPointer(this)) }
    fun SetFocus(): Int = checkHresult(abiIRawElementProviderFragment_7(ptr))
    fun get_FragmentRoot(pRetVal: CPointer<*>?): Int = checkHresult(abiIRawElementProviderFragment_8(ptr, pRetVal))
    fun get_FragmentRoot(pRetVal: CValuesRef<*>?): Int = memScoped { get_FragmentRoot(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7063da8u, 0x8359u, 0x439cu, 0x9297bbc5299a7d87uL)
    }
}

interface IRawElementProviderFragmentImpl {
    fun Navigate(direction: Int, pRetVal: COpaquePointer?): Int
    fun GetRuntimeId(pRetVal: COpaquePointer?): Int
    fun get_BoundingRectangle(pRetVal: COpaquePointer?): Int
    fun GetEmbeddedFragmentRoots(pRetVal: COpaquePointer?): Int
    fun SetFocus(): Int
    fun get_FragmentRoot(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7063da8u, 0x8359u, 0x439cu, 0x9297bbc5299a7d87uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf7063da8u, 0x8359u, 0x439cu, 0x9297bbc5299a7d87uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRawElementProviderFragmentImpl).Navigate(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawElementProviderFragmentImpl).GetRuntimeId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawElementProviderFragmentImpl).get_BoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawElementProviderFragmentImpl).GetEmbeddedFragmentRoots(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRawElementProviderFragmentImpl).SetFocus() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawElementProviderFragmentImpl).get_FragmentRoot(a0) } },
            ))
        }
    }
}

private fun abiIRawElementProviderFragmentRoot_3(self: COpaquePointer?, a0: Double, a1: Double, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIRawElementProviderFragmentRoot_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRawElementProviderFragmentRoot(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ElementProviderFromPoint(x: Double, y: Double, pRetVal: CPointer<*>?): Int = checkHresult(abiIRawElementProviderFragmentRoot_3(ptr, x, y, pRetVal))
    fun ElementProviderFromPoint(x: Double, y: Double, pRetVal: CValuesRef<*>?): Int = memScoped { ElementProviderFromPoint(x, y, pRetVal?.getPointer(this)) }
    fun GetFocus(pRetVal: CPointer<*>?): Int = checkHresult(abiIRawElementProviderFragmentRoot_4(ptr, pRetVal))
    fun GetFocus(pRetVal: CValuesRef<*>?): Int = memScoped { GetFocus(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x620ce2a5u, 0xab8fu, 0x40a9u, 0x86cbde3c75599b58uL)
    }
}

interface IRawElementProviderFragmentRootImpl {
    fun ElementProviderFromPoint(x: Double, y: Double, pRetVal: COpaquePointer?): Int
    fun GetFocus(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x620ce2a5u, 0xab8fu, 0x40a9u, 0x86cbde3c75599b58uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x620ce2a5u, 0xab8fu, 0x40a9u, 0x86cbde3c75599b58uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double, a2: COpaquePointer? -> implemented(self) { (it as IRawElementProviderFragmentRootImpl).ElementProviderFromPoint(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawElementProviderFragmentRootImpl).GetFocus(a0) } },
            ))
        }
    }
}

private fun abiIRawElementProviderHostingAccessibles_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRawElementProviderHostingAccessibles(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetEmbeddedAccessibles(pRetVal: CPointer<*>?): Int = checkHresult(abiIRawElementProviderHostingAccessibles_3(ptr, pRetVal))
    fun GetEmbeddedAccessibles(pRetVal: CValuesRef<*>?): Int = memScoped { GetEmbeddedAccessibles(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24be0b07u, 0xd37du, 0x487au, 0x98cfa13ed465e9b3uL)
    }
}

interface IRawElementProviderHostingAccessiblesImpl {
    fun GetEmbeddedAccessibles(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24be0b07u, 0xd37du, 0x487au, 0x98cfa13ed465e9b3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x24be0b07u, 0xd37du, 0x487au, 0x98cfa13ed465e9b3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawElementProviderHostingAccessiblesImpl).GetEmbeddedAccessibles(a0) } },
            ))
        }
    }
}

private fun abiIRawElementProviderHwndOverride_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IRawElementProviderHwndOverride(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOverrideProviderForHwnd(hwnd: CPointer<*>?, pRetVal: CPointer<*>?): Int = checkHresult(abiIRawElementProviderHwndOverride_3(ptr, hwnd, pRetVal))
    fun GetOverrideProviderForHwnd(hwnd: CValuesRef<*>?, pRetVal: CValuesRef<*>?): Int = memScoped { GetOverrideProviderForHwnd(hwnd?.getPointer(this), pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d5df27cu, 0x8947u, 0x4425u, 0xb8d979787bb460b8uL)
    }
}

interface IRawElementProviderHwndOverrideImpl {
    fun GetOverrideProviderForHwnd(hwnd: COpaquePointer?, pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d5df27cu, 0x8947u, 0x4425u, 0xb8d979787bb460b8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1d5df27cu, 0x8947u, 0x4425u, 0xb8d979787bb460b8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRawElementProviderHwndOverrideImpl).GetOverrideProviderForHwnd(a0, a1) } },
            ))
        }
    }
}

private fun abiIRawElementProviderSimple_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawElementProviderSimple_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRawElementProviderSimple_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRawElementProviderSimple_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRawElementProviderSimple(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_ProviderOptions(pRetVal: CPointer<*>?): Int = checkHresult(abiIRawElementProviderSimple_3(ptr, pRetVal))
    fun get_ProviderOptions(pRetVal: CValuesRef<*>?): Int = memScoped { get_ProviderOptions(pRetVal?.getPointer(this)) }
    fun GetPatternProvider(patternId: Int, pRetVal: CPointer<*>?): Int = checkHresult(abiIRawElementProviderSimple_4(ptr, patternId, pRetVal))
    fun GetPatternProvider(patternId: Int, pRetVal: CValuesRef<*>?): Int = memScoped { GetPatternProvider(patternId, pRetVal?.getPointer(this)) }
    fun GetPropertyValue(propertyId: Int, pRetVal: CPointer<*>?): Int = checkHresult(abiIRawElementProviderSimple_5(ptr, propertyId, pRetVal))
    fun GetPropertyValue(propertyId: Int, pRetVal: CValuesRef<*>?): Int = memScoped { GetPropertyValue(propertyId, pRetVal?.getPointer(this)) }
    fun get_HostRawElementProvider(pRetVal: CPointer<*>?): Int = checkHresult(abiIRawElementProviderSimple_6(ptr, pRetVal))
    fun get_HostRawElementProvider(pRetVal: CValuesRef<*>?): Int = memScoped { get_HostRawElementProvider(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6dd68d1u, 0x86fdu, 0x4332u, 0x86669abedea2d24cuL)
    }
}

interface IRawElementProviderSimpleImpl {
    fun get_ProviderOptions(pRetVal: COpaquePointer?): Int
    fun GetPatternProvider(patternId: Int, pRetVal: COpaquePointer?): Int
    fun GetPropertyValue(propertyId: Int, pRetVal: COpaquePointer?): Int
    fun get_HostRawElementProvider(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6dd68d1u, 0x86fdu, 0x4332u, 0x86669abedea2d24cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd6dd68d1u, 0x86fdu, 0x4332u, 0x86669abedea2d24cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawElementProviderSimpleImpl).get_ProviderOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRawElementProviderSimpleImpl).GetPatternProvider(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRawElementProviderSimpleImpl).GetPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawElementProviderSimpleImpl).get_HostRawElementProvider(a0) } },
            ))
        }
    }
}

private fun abiIRawElementProviderSimple2_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IRawElementProviderSimple2(ptr: COpaquePointer) : IRawElementProviderSimple(ptr) {
    fun ShowContextMenu(): Int = checkHresult(abiIRawElementProviderSimple2_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0a839a9u, 0x8da1u, 0x4a82u, 0x806a8e0d44e79f56uL)
    }
}

interface IRawElementProviderSimple2Impl : IRawElementProviderSimpleImpl {
    fun ShowContextMenu(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0a839a9u, 0x8da1u, 0x4a82u, 0x806a8e0d44e79f56uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa0a839a9u, 0x8da1u, 0x4a82u, 0x806a8e0d44e79f56uL), guidOf(0xd6dd68d1u, 0x86fdu, 0x4332u, 0x86669abedea2d24cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawElementProviderSimple2Impl).get_ProviderOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRawElementProviderSimple2Impl).GetPatternProvider(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRawElementProviderSimple2Impl).GetPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawElementProviderSimple2Impl).get_HostRawElementProvider(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRawElementProviderSimple2Impl).ShowContextMenu() } },
            ))
        }
    }
}

private fun abiIRawElementProviderSimple3_8(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class IRawElementProviderSimple3(ptr: COpaquePointer) : IRawElementProviderSimple2(ptr) {
    fun GetMetadataValue(targetId: Int, metadataId: Int, returnVal: CPointer<*>?): Int = checkHresult(abiIRawElementProviderSimple3_8(ptr, targetId, metadataId, returnVal))
    fun GetMetadataValue(targetId: Int, metadataId: Int, returnVal: CValuesRef<*>?): Int = memScoped { GetMetadataValue(targetId, metadataId, returnVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcf5d820u, 0xd7ecu, 0x4613u, 0xbdf642a84ce7daafuL)
    }
}

interface IRawElementProviderSimple3Impl : IRawElementProviderSimple2Impl {
    fun GetMetadataValue(targetId: Int, metadataId: Int, returnVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcf5d820u, 0xd7ecu, 0x4613u, 0xbdf642a84ce7daafuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfcf5d820u, 0xd7ecu, 0x4613u, 0xbdf642a84ce7daafuL), guidOf(0xa0a839a9u, 0x8da1u, 0x4a82u, 0x806a8e0d44e79f56uL), guidOf(0xd6dd68d1u, 0x86fdu, 0x4332u, 0x86669abedea2d24cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawElementProviderSimple3Impl).get_ProviderOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRawElementProviderSimple3Impl).GetPatternProvider(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRawElementProviderSimple3Impl).GetPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawElementProviderSimple3Impl).get_HostRawElementProvider(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRawElementProviderSimple3Impl).ShowContextMenu() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IRawElementProviderSimple3Impl).GetMetadataValue(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRawElementProviderWindowlessSite_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRawElementProviderWindowlessSite_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRawElementProviderWindowlessSite(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAdjacentFragment(direction: Int, ppParent: CPointer<*>?): Int = checkHresult(abiIRawElementProviderWindowlessSite_3(ptr, direction, ppParent))
    fun GetAdjacentFragment(direction: Int, ppParent: CValuesRef<*>?): Int = memScoped { GetAdjacentFragment(direction, ppParent?.getPointer(this)) }
    fun GetRuntimeIdPrefix(pRetVal: CPointer<*>?): Int = checkHresult(abiIRawElementProviderWindowlessSite_4(ptr, pRetVal))
    fun GetRuntimeIdPrefix(pRetVal: CValuesRef<*>?): Int = memScoped { GetRuntimeIdPrefix(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2a93ccu, 0xbfadu, 0x42acu, 0x9b2e0991fb0d3ea0uL)
    }
}

interface IRawElementProviderWindowlessSiteImpl {
    fun GetAdjacentFragment(direction: Int, ppParent: COpaquePointer?): Int
    fun GetRuntimeIdPrefix(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2a93ccu, 0xbfadu, 0x42acu, 0x9b2e0991fb0d3ea0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa2a93ccu, 0xbfadu, 0x42acu, 0x9b2e0991fb0d3ea0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRawElementProviderWindowlessSiteImpl).GetAdjacentFragment(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRawElementProviderWindowlessSiteImpl).GetRuntimeIdPrefix(a0) } },
            ))
        }
    }
}

private fun abiIRichEditUiaInformation_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRichEditUiaInformation_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IRichEditUiaInformation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetBoundaryRectangle(pUiaRect: CPointer<*>?): Int = checkHresult(abiIRichEditUiaInformation_3(ptr, pUiaRect))
    fun GetBoundaryRectangle(pUiaRect: CValuesRef<*>?): Int = memScoped { GetBoundaryRectangle(pUiaRect?.getPointer(this)) }
    fun IsVisible(): Int = checkHresult(abiIRichEditUiaInformation_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23969a9du, 0x8546u, 0x4032u, 0xa1bb73750cbf3333uL)
    }
}

interface IRichEditUiaInformationImpl {
    fun GetBoundaryRectangle(pUiaRect: COpaquePointer?): Int
    fun IsVisible(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23969a9du, 0x8546u, 0x4032u, 0xa1bb73750cbf3333uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x23969a9du, 0x8546u, 0x4032u, 0xa1bb73750cbf3333uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRichEditUiaInformationImpl).GetBoundaryRectangle(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRichEditUiaInformationImpl).IsVisible() } },
            ))
        }
    }
}

private fun abiIRicheditWindowlessAccessibility_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IRicheditWindowlessAccessibility(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateProvider(pSite: CPointer<*>?, ppProvider: CPointer<*>?): Int = checkHresult(abiIRicheditWindowlessAccessibility_3(ptr, pSite, ppProvider))
    fun CreateProvider(pSite: CValuesRef<*>?, ppProvider: CValuesRef<*>?): Int = memScoped { CreateProvider(pSite?.getPointer(this), ppProvider?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x983e572du, 0x20cdu, 0x460bu, 0x910483111592dd10uL)
    }
}

interface IRicheditWindowlessAccessibilityImpl {
    fun CreateProvider(pSite: COpaquePointer?, ppProvider: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x983e572du, 0x20cdu, 0x460bu, 0x910483111592dd10uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x983e572du, 0x20cdu, 0x460bu, 0x910483111592dd10uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRicheditWindowlessAccessibilityImpl).CreateProvider(a0, a1) } },
            ))
        }
    }
}

private fun abiIScrollItemProvider_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IScrollItemProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ScrollIntoView(): Int = checkHresult(abiIScrollItemProvider_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2360c714u, 0x4bf1u, 0x4b26u, 0xba659b21316127ebuL)
    }
}

interface IScrollItemProviderImpl {
    fun ScrollIntoView(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2360c714u, 0x4bf1u, 0x4b26u, 0xba659b21316127ebuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2360c714u, 0x4bf1u, 0x4b26u, 0xba659b21316127ebuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IScrollItemProviderImpl).ScrollIntoView() } },
            ))
        }
    }
}

private fun abiIScrollProvider_3(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIScrollProvider_4(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 4).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiIScrollProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollProvider_6_67350(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollProvider_7_67351(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollProvider_8_67352(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollProvider_9_67353(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScrollProvider_10_67354(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IScrollProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Scroll(horizontalAmount: Int, verticalAmount: Int): Int = checkHresult(abiIScrollProvider_3(ptr, horizontalAmount, verticalAmount))
    fun SetScrollPercent(horizontalPercent: Double, verticalPercent: Double): Int = checkHresult(abiIScrollProvider_4(ptr, horizontalPercent, verticalPercent))
    fun get_HorizontalScrollPercent(pRetVal: CPointer<*>?): Int = checkHresult(abiIScrollProvider_5(ptr, pRetVal))
    fun get_HorizontalScrollPercent(pRetVal: CValuesRef<*>?): Int = memScoped { get_HorizontalScrollPercent(pRetVal?.getPointer(this)) }
    fun get_VerticalScrollPercent(pRetVal: CPointer<*>?): Int = checkHresult(abiIScrollProvider_6_67350(ptr, pRetVal))
    fun get_VerticalScrollPercent(pRetVal: CValuesRef<*>?): Int = memScoped { get_VerticalScrollPercent(pRetVal?.getPointer(this)) }
    fun get_HorizontalViewSize(pRetVal: CPointer<*>?): Int = checkHresult(abiIScrollProvider_7_67351(ptr, pRetVal))
    fun get_HorizontalViewSize(pRetVal: CValuesRef<*>?): Int = memScoped { get_HorizontalViewSize(pRetVal?.getPointer(this)) }
    fun get_VerticalViewSize(pRetVal: CPointer<*>?): Int = checkHresult(abiIScrollProvider_8_67352(ptr, pRetVal))
    fun get_VerticalViewSize(pRetVal: CValuesRef<*>?): Int = memScoped { get_VerticalViewSize(pRetVal?.getPointer(this)) }
    fun get_HorizontallyScrollable(pRetVal: CPointer<*>?): Int = checkHresult(abiIScrollProvider_9_67353(ptr, pRetVal))
    fun get_HorizontallyScrollable(pRetVal: CValuesRef<*>?): Int = memScoped { get_HorizontallyScrollable(pRetVal?.getPointer(this)) }
    fun get_VerticallyScrollable(pRetVal: CPointer<*>?): Int = checkHresult(abiIScrollProvider_10_67354(ptr, pRetVal))
    fun get_VerticallyScrollable(pRetVal: CValuesRef<*>?): Int = memScoped { get_VerticallyScrollable(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb38b8077u, 0x1fc3u, 0x42a5u, 0x8caed40c2215055auL)
    }
}

interface IScrollProviderImpl {
    fun Scroll(horizontalAmount: Int, verticalAmount: Int): Int
    fun SetScrollPercent(horizontalPercent: Double, verticalPercent: Double): Int
    fun get_HorizontalScrollPercent(pRetVal: COpaquePointer?): Int
    fun get_VerticalScrollPercent(pRetVal: COpaquePointer?): Int
    fun get_HorizontalViewSize(pRetVal: COpaquePointer?): Int
    fun get_VerticalViewSize(pRetVal: COpaquePointer?): Int
    fun get_HorizontallyScrollable(pRetVal: COpaquePointer?): Int
    fun get_VerticallyScrollable(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb38b8077u, 0x1fc3u, 0x42a5u, 0x8caed40c2215055auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb38b8077u, 0x1fc3u, 0x42a5u, 0x8caed40c2215055auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IScrollProviderImpl).Scroll(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double -> implemented(self) { (it as IScrollProviderImpl).SetScrollPercent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScrollProviderImpl).get_HorizontalScrollPercent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScrollProviderImpl).get_VerticalScrollPercent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScrollProviderImpl).get_HorizontalViewSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScrollProviderImpl).get_VerticalViewSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScrollProviderImpl).get_HorizontallyScrollable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IScrollProviderImpl).get_VerticallyScrollable(a0) } },
            ))
        }
    }
}

private fun abiISelectionItemProvider_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISelectionItemProvider_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISelectionItemProvider_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISelectionItemProvider_6_67358(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectionItemProvider_7_67359(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISelectionItemProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Select(): Int = checkHresult(abiISelectionItemProvider_3(ptr))
    fun AddToSelection(): Int = checkHresult(abiISelectionItemProvider_4(ptr))
    fun RemoveFromSelection(): Int = checkHresult(abiISelectionItemProvider_5(ptr))
    fun get_IsSelected(pRetVal: CPointer<*>?): Int = checkHresult(abiISelectionItemProvider_6_67358(ptr, pRetVal))
    fun get_IsSelected(pRetVal: CValuesRef<*>?): Int = memScoped { get_IsSelected(pRetVal?.getPointer(this)) }
    fun get_SelectionContainer(pRetVal: CPointer<*>?): Int = checkHresult(abiISelectionItemProvider_7_67359(ptr, pRetVal))
    fun get_SelectionContainer(pRetVal: CValuesRef<*>?): Int = memScoped { get_SelectionContainer(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2acad808u, 0xb2d4u, 0x452du, 0xa40791ff1ad167b2uL)
    }
}

interface ISelectionItemProviderImpl {
    fun Select(): Int
    fun AddToSelection(): Int
    fun RemoveFromSelection(): Int
    fun get_IsSelected(pRetVal: COpaquePointer?): Int
    fun get_SelectionContainer(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2acad808u, 0xb2d4u, 0x452du, 0xa40791ff1ad167b2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2acad808u, 0xb2d4u, 0x452du, 0xa40791ff1ad167b2uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISelectionItemProviderImpl).Select() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISelectionItemProviderImpl).AddToSelection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISelectionItemProviderImpl).RemoveFromSelection() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISelectionItemProviderImpl).get_IsSelected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISelectionItemProviderImpl).get_SelectionContainer(a0) } },
            ))
        }
    }
}

private fun abiISelectionProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectionProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectionProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISelectionProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSelection(pRetVal: CPointer<*>?): Int = checkHresult(abiISelectionProvider_3(ptr, pRetVal))
    fun GetSelection(pRetVal: CValuesRef<*>?): Int = memScoped { GetSelection(pRetVal?.getPointer(this)) }
    fun get_CanSelectMultiple(pRetVal: CPointer<*>?): Int = checkHresult(abiISelectionProvider_4(ptr, pRetVal))
    fun get_CanSelectMultiple(pRetVal: CValuesRef<*>?): Int = memScoped { get_CanSelectMultiple(pRetVal?.getPointer(this)) }
    fun get_IsSelectionRequired(pRetVal: CPointer<*>?): Int = checkHresult(abiISelectionProvider_5(ptr, pRetVal))
    fun get_IsSelectionRequired(pRetVal: CValuesRef<*>?): Int = memScoped { get_IsSelectionRequired(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb8b03afu, 0x3bdfu, 0x48d4u, 0xbd361a65793be168uL)
    }
}

interface ISelectionProviderImpl {
    fun GetSelection(pRetVal: COpaquePointer?): Int
    fun get_CanSelectMultiple(pRetVal: COpaquePointer?): Int
    fun get_IsSelectionRequired(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb8b03afu, 0x3bdfu, 0x48d4u, 0xbd361a65793be168uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfb8b03afu, 0x3bdfu, 0x48d4u, 0xbd361a65793be168uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISelectionProviderImpl).GetSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISelectionProviderImpl).get_CanSelectMultiple(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISelectionProviderImpl).get_IsSelectionRequired(a0) } },
            ))
        }
    }
}

private fun abiISelectionProvider2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectionProvider2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectionProvider2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISelectionProvider2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISelectionProvider2(ptr: COpaquePointer) : ISelectionProvider(ptr) {
    fun get_FirstSelectedItem(retVal: CPointer<*>?): Int = checkHresult(abiISelectionProvider2_6(ptr, retVal))
    fun get_FirstSelectedItem(retVal: CValuesRef<*>?): Int = memScoped { get_FirstSelectedItem(retVal?.getPointer(this)) }
    fun get_LastSelectedItem(retVal: CPointer<*>?): Int = checkHresult(abiISelectionProvider2_7(ptr, retVal))
    fun get_LastSelectedItem(retVal: CValuesRef<*>?): Int = memScoped { get_LastSelectedItem(retVal?.getPointer(this)) }
    fun get_CurrentSelectedItem(retVal: CPointer<*>?): Int = checkHresult(abiISelectionProvider2_8(ptr, retVal))
    fun get_CurrentSelectedItem(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentSelectedItem(retVal?.getPointer(this)) }
    fun get_ItemCount(retVal: CPointer<*>?): Int = checkHresult(abiISelectionProvider2_9(ptr, retVal))
    fun get_ItemCount(retVal: CValuesRef<*>?): Int = memScoped { get_ItemCount(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14f68475u, 0xee1cu, 0x44f6u, 0xa869d239381f0fe7uL)
    }
}

interface ISelectionProvider2Impl : ISelectionProviderImpl {
    fun get_FirstSelectedItem(retVal: COpaquePointer?): Int
    fun get_LastSelectedItem(retVal: COpaquePointer?): Int
    fun get_CurrentSelectedItem(retVal: COpaquePointer?): Int
    fun get_ItemCount(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14f68475u, 0xee1cu, 0x44f6u, 0xa869d239381f0fe7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x14f68475u, 0xee1cu, 0x44f6u, 0xa869d239381f0fe7uL), guidOf(0xfb8b03afu, 0x3bdfu, 0x48d4u, 0xbd361a65793be168uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISelectionProvider2Impl).GetSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISelectionProvider2Impl).get_CanSelectMultiple(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISelectionProvider2Impl).get_IsSelectionRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISelectionProvider2Impl).get_FirstSelectedItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISelectionProvider2Impl).get_LastSelectedItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISelectionProvider2Impl).get_CurrentSelectedItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISelectionProvider2Impl).get_ItemCount(a0) } },
            ))
        }
    }
}

private fun abiISpreadsheetItemProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpreadsheetItemProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpreadsheetItemProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISpreadsheetItemProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Formula(pRetVal: CPointer<*>?): Int = checkHresult(abiISpreadsheetItemProvider_3(ptr, pRetVal))
    fun get_Formula(pRetVal: CValuesRef<*>?): Int = memScoped { get_Formula(pRetVal?.getPointer(this)) }
    fun GetAnnotationObjects(pRetVal: CPointer<*>?): Int = checkHresult(abiISpreadsheetItemProvider_4(ptr, pRetVal))
    fun GetAnnotationObjects(pRetVal: CValuesRef<*>?): Int = memScoped { GetAnnotationObjects(pRetVal?.getPointer(this)) }
    fun GetAnnotationTypes(pRetVal: CPointer<*>?): Int = checkHresult(abiISpreadsheetItemProvider_5(ptr, pRetVal))
    fun GetAnnotationTypes(pRetVal: CValuesRef<*>?): Int = memScoped { GetAnnotationTypes(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeaed4660u, 0x7b3du, 0x4879u, 0xa2e6365ce603f3d0uL)
    }
}

interface ISpreadsheetItemProviderImpl {
    fun get_Formula(pRetVal: COpaquePointer?): Int
    fun GetAnnotationObjects(pRetVal: COpaquePointer?): Int
    fun GetAnnotationTypes(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeaed4660u, 0x7b3du, 0x4879u, 0xa2e6365ce603f3d0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeaed4660u, 0x7b3du, 0x4879u, 0xa2e6365ce603f3d0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpreadsheetItemProviderImpl).get_Formula(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpreadsheetItemProviderImpl).GetAnnotationObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISpreadsheetItemProviderImpl).GetAnnotationTypes(a0) } },
            ))
        }
    }
}

private fun abiISpreadsheetProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISpreadsheetProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetItemByName(name: CPointer<*>?, pRetVal: CPointer<*>?): Int = checkHresult(abiISpreadsheetProvider_3(ptr, name, pRetVal))
    fun GetItemByName(name: CValuesRef<*>?, pRetVal: CValuesRef<*>?): Int = memScoped { GetItemByName(name?.getPointer(this), pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f6b5d35u, 0x5525u, 0x4f80u, 0xb75885473832ffc7uL)
    }
}

interface ISpreadsheetProviderImpl {
    fun GetItemByName(name: COpaquePointer?, pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f6b5d35u, 0x5525u, 0x4f80u, 0xb75885473832ffc7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6f6b5d35u, 0x5525u, 0x4f80u, 0xb75885473832ffc7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISpreadsheetProviderImpl).GetItemByName(a0, a1) } },
            ))
        }
    }
}

private fun abiIStylesProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylesProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylesProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylesProvider_6_67374(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylesProvider_7_67375(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylesProvider_8_67376(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStylesProvider_9_67377(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IStylesProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_StyleId(retVal: CPointer<*>?): Int = checkHresult(abiIStylesProvider_3(ptr, retVal))
    fun get_StyleId(retVal: CValuesRef<*>?): Int = memScoped { get_StyleId(retVal?.getPointer(this)) }
    fun get_StyleName(retVal: CPointer<*>?): Int = checkHresult(abiIStylesProvider_4(ptr, retVal))
    fun get_StyleName(retVal: CValuesRef<*>?): Int = memScoped { get_StyleName(retVal?.getPointer(this)) }
    fun get_FillColor(retVal: CPointer<*>?): Int = checkHresult(abiIStylesProvider_5(ptr, retVal))
    fun get_FillColor(retVal: CValuesRef<*>?): Int = memScoped { get_FillColor(retVal?.getPointer(this)) }
    fun get_FillPatternStyle(retVal: CPointer<*>?): Int = checkHresult(abiIStylesProvider_6_67374(ptr, retVal))
    fun get_FillPatternStyle(retVal: CValuesRef<*>?): Int = memScoped { get_FillPatternStyle(retVal?.getPointer(this)) }
    fun get_Shape(retVal: CPointer<*>?): Int = checkHresult(abiIStylesProvider_7_67375(ptr, retVal))
    fun get_Shape(retVal: CValuesRef<*>?): Int = memScoped { get_Shape(retVal?.getPointer(this)) }
    fun get_FillPatternColor(retVal: CPointer<*>?): Int = checkHresult(abiIStylesProvider_8_67376(ptr, retVal))
    fun get_FillPatternColor(retVal: CValuesRef<*>?): Int = memScoped { get_FillPatternColor(retVal?.getPointer(this)) }
    fun get_ExtendedProperties(retVal: CPointer<*>?): Int = checkHresult(abiIStylesProvider_9_67377(ptr, retVal))
    fun get_ExtendedProperties(retVal: CValuesRef<*>?): Int = memScoped { get_ExtendedProperties(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19b6b649u, 0xf5d7u, 0x4a6du, 0xbdcb129252be588auL)
    }
}

interface IStylesProviderImpl {
    fun get_StyleId(retVal: COpaquePointer?): Int
    fun get_StyleName(retVal: COpaquePointer?): Int
    fun get_FillColor(retVal: COpaquePointer?): Int
    fun get_FillPatternStyle(retVal: COpaquePointer?): Int
    fun get_Shape(retVal: COpaquePointer?): Int
    fun get_FillPatternColor(retVal: COpaquePointer?): Int
    fun get_ExtendedProperties(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19b6b649u, 0xf5d7u, 0x4a6du, 0xbdcb129252be588auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x19b6b649u, 0xf5d7u, 0x4a6du, 0xbdcb129252be588auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStylesProviderImpl).get_StyleId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStylesProviderImpl).get_StyleName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStylesProviderImpl).get_FillColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStylesProviderImpl).get_FillPatternStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStylesProviderImpl).get_Shape(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStylesProviderImpl).get_FillPatternColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStylesProviderImpl).get_ExtendedProperties(a0) } },
            ))
        }
    }
}

private fun abiISynchronizedInputProvider_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISynchronizedInputProvider_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISynchronizedInputProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StartListening(inputType: Int): Int = checkHresult(abiISynchronizedInputProvider_3(ptr, inputType))
    fun Cancel(): Int = checkHresult(abiISynchronizedInputProvider_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29db1a06u, 0x2ceu, 0x4cf7u, 0x9b42565d4fab20eeuL)
    }
}

interface ISynchronizedInputProviderImpl {
    fun StartListening(inputType: Int): Int
    fun Cancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29db1a06u, 0x2ceu, 0x4cf7u, 0x9b42565d4fab20eeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x29db1a06u, 0x2ceu, 0x4cf7u, 0x9b42565d4fab20eeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISynchronizedInputProviderImpl).StartListening(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISynchronizedInputProviderImpl).Cancel() } },
            ))
        }
    }
}

private fun abiITableItemProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITableItemProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITableItemProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRowHeaderItems(pRetVal: CPointer<*>?): Int = checkHresult(abiITableItemProvider_3(ptr, pRetVal))
    fun GetRowHeaderItems(pRetVal: CValuesRef<*>?): Int = memScoped { GetRowHeaderItems(pRetVal?.getPointer(this)) }
    fun GetColumnHeaderItems(pRetVal: CPointer<*>?): Int = checkHresult(abiITableItemProvider_4(ptr, pRetVal))
    fun GetColumnHeaderItems(pRetVal: CValuesRef<*>?): Int = memScoped { GetColumnHeaderItems(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9734fa6u, 0x771fu, 0x4d78u, 0x9c902517999349cduL)
    }
}

interface ITableItemProviderImpl {
    fun GetRowHeaderItems(pRetVal: COpaquePointer?): Int
    fun GetColumnHeaderItems(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9734fa6u, 0x771fu, 0x4d78u, 0x9c902517999349cduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb9734fa6u, 0x771fu, 0x4d78u, 0x9c902517999349cduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITableItemProviderImpl).GetRowHeaderItems(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITableItemProviderImpl).GetColumnHeaderItems(a0) } },
            ))
        }
    }
}

private fun abiITableProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITableProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITableProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITableProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRowHeaders(pRetVal: CPointer<*>?): Int = checkHresult(abiITableProvider_3(ptr, pRetVal))
    fun GetRowHeaders(pRetVal: CValuesRef<*>?): Int = memScoped { GetRowHeaders(pRetVal?.getPointer(this)) }
    fun GetColumnHeaders(pRetVal: CPointer<*>?): Int = checkHresult(abiITableProvider_4(ptr, pRetVal))
    fun GetColumnHeaders(pRetVal: CValuesRef<*>?): Int = memScoped { GetColumnHeaders(pRetVal?.getPointer(this)) }
    fun get_RowOrColumnMajor(pRetVal: CPointer<*>?): Int = checkHresult(abiITableProvider_5(ptr, pRetVal))
    fun get_RowOrColumnMajor(pRetVal: CValuesRef<*>?): Int = memScoped { get_RowOrColumnMajor(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c860395u, 0x97b3u, 0x490au, 0xb52a858cc22af166uL)
    }
}

interface ITableProviderImpl {
    fun GetRowHeaders(pRetVal: COpaquePointer?): Int
    fun GetColumnHeaders(pRetVal: COpaquePointer?): Int
    fun get_RowOrColumnMajor(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c860395u, 0x97b3u, 0x490au, 0xb52a858cc22af166uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9c860395u, 0x97b3u, 0x490au, 0xb52a858cc22af166uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITableProviderImpl).GetRowHeaders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITableProviderImpl).GetColumnHeaders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITableProviderImpl).get_RowOrColumnMajor(a0) } },
            ))
        }
    }
}

private fun abiITextChildProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextChildProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITextChildProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_TextContainer(pRetVal: CPointer<*>?): Int = checkHresult(abiITextChildProvider_3(ptr, pRetVal))
    fun get_TextContainer(pRetVal: CValuesRef<*>?): Int = memScoped { get_TextContainer(pRetVal?.getPointer(this)) }
    fun get_TextRange(pRetVal: CPointer<*>?): Int = checkHresult(abiITextChildProvider_4(ptr, pRetVal))
    fun get_TextRange(pRetVal: CValuesRef<*>?): Int = memScoped { get_TextRange(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c2de2b9u, 0xc88fu, 0x4f88u, 0xa111f1d336b7d1a9uL)
    }
}

interface ITextChildProviderImpl {
    fun get_TextContainer(pRetVal: COpaquePointer?): Int
    fun get_TextRange(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c2de2b9u, 0xc88fu, 0x4f88u, 0xa111f1d336b7d1a9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4c2de2b9u, 0xc88fu, 0x4f88u, 0xa111f1d336b7d1a9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextChildProviderImpl).get_TextContainer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextChildProviderImpl).get_TextRange(a0) } },
            ))
        }
    }
}

private fun abiITextEditProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextEditProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITextEditProvider(ptr: COpaquePointer) : ITextProvider(ptr) {
    fun GetActiveComposition(pRetVal: CPointer<*>?): Int = checkHresult(abiITextEditProvider_9(ptr, pRetVal))
    fun GetActiveComposition(pRetVal: CValuesRef<*>?): Int = memScoped { GetActiveComposition(pRetVal?.getPointer(this)) }
    fun GetConversionTarget(pRetVal: CPointer<*>?): Int = checkHresult(abiITextEditProvider_10(ptr, pRetVal))
    fun GetConversionTarget(pRetVal: CValuesRef<*>?): Int = memScoped { GetConversionTarget(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea3605b4u, 0x3a05u, 0x400eu, 0xb5f94e91b40f6176uL)
    }
}

interface ITextEditProviderImpl : ITextProviderImpl {
    fun GetActiveComposition(pRetVal: COpaquePointer?): Int
    fun GetConversionTarget(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea3605b4u, 0x3a05u, 0x400eu, 0xb5f94e91b40f6176uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xea3605b4u, 0x3a05u, 0x400eu, 0xb5f94e91b40f6176uL), guidOf(0x3589c92cu, 0x63f3u, 0x4367u, 0x99bbada653b77cf2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextEditProviderImpl).GetSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextEditProviderImpl).GetVisibleRanges(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextEditProviderImpl).RangeFromChild(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextEditProviderImpl).get_DocumentRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextEditProviderImpl).get_SupportedTextSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextEditProviderImpl).GetActiveComposition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextEditProviderImpl).GetConversionTarget(a0) } },
            ))
        }
    }
}

private fun abiITextProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextProvider_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextProvider_6_67392(self: COpaquePointer?, a0: CValue<UiaPoint>, a1: CPointer<*>?): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<UiaPoint>()), address(a1)) }

private fun abiITextProvider_7_67393(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITextProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSelection(pRetVal: CPointer<*>?): Int = checkHresult(abiITextProvider_3(ptr, pRetVal))
    fun GetSelection(pRetVal: CValuesRef<*>?): Int = memScoped { GetSelection(pRetVal?.getPointer(this)) }
    fun GetVisibleRanges(pRetVal: CPointer<*>?): Int = checkHresult(abiITextProvider_4(ptr, pRetVal))
    fun GetVisibleRanges(pRetVal: CValuesRef<*>?): Int = memScoped { GetVisibleRanges(pRetVal?.getPointer(this)) }
    fun RangeFromChild(childElement: CPointer<*>?, pRetVal: CPointer<*>?): Int = checkHresult(abiITextProvider_5(ptr, childElement, pRetVal))
    fun RangeFromChild(childElement: CValuesRef<*>?, pRetVal: CValuesRef<*>?): Int = memScoped { RangeFromChild(childElement?.getPointer(this), pRetVal?.getPointer(this)) }
    fun RangeFromPoint(point: CValue<UiaPoint>, pRetVal: CPointer<*>?): Int = checkHresult(abiITextProvider_6_67392(ptr, point, pRetVal))
    fun RangeFromPoint(point: CValue<UiaPoint>, pRetVal: CValuesRef<*>?): Int = memScoped { RangeFromPoint(point, pRetVal?.getPointer(this)) }
    fun get_DocumentRange(pRetVal: CPointer<*>?): Int = checkHresult(abiITextProvider_7_67393(ptr, pRetVal))
    fun get_DocumentRange(pRetVal: CValuesRef<*>?): Int = memScoped { get_DocumentRange(pRetVal?.getPointer(this)) }
    fun get_SupportedTextSelection(pRetVal: CPointer<*>?): Int = checkHresult(abiITextProvider_8(ptr, pRetVal))
    fun get_SupportedTextSelection(pRetVal: CValuesRef<*>?): Int = memScoped { get_SupportedTextSelection(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3589c92cu, 0x63f3u, 0x4367u, 0x99bbada653b77cf2uL)
    }
}

interface ITextProviderImpl {
    fun GetSelection(pRetVal: COpaquePointer?): Int
    fun GetVisibleRanges(pRetVal: COpaquePointer?): Int
    fun RangeFromChild(childElement: COpaquePointer?, pRetVal: COpaquePointer?): Int
    fun get_DocumentRange(pRetVal: COpaquePointer?): Int
    fun get_SupportedTextSelection(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3589c92cu, 0x63f3u, 0x4367u, 0x99bbada653b77cf2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3589c92cu, 0x63f3u, 0x4367u, 0x99bbada653b77cf2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextProviderImpl).GetSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextProviderImpl).GetVisibleRanges(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextProviderImpl).RangeFromChild(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextProviderImpl).get_DocumentRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextProviderImpl).get_SupportedTextSelection(a0) } },
            ))
        }
    }
}

private fun abiITextProvider2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextProvider2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ITextProvider2(ptr: COpaquePointer) : ITextProvider(ptr) {
    fun RangeFromAnnotation(annotationElement: CPointer<*>?, pRetVal: CPointer<*>?): Int = checkHresult(abiITextProvider2_9(ptr, annotationElement, pRetVal))
    fun RangeFromAnnotation(annotationElement: CValuesRef<*>?, pRetVal: CValuesRef<*>?): Int = memScoped { RangeFromAnnotation(annotationElement?.getPointer(this), pRetVal?.getPointer(this)) }
    fun GetCaretRange(isActive: CPointer<*>?, pRetVal: CPointer<*>?): Int = checkHresult(abiITextProvider2_10(ptr, isActive, pRetVal))
    fun GetCaretRange(isActive: CValuesRef<*>?, pRetVal: CValuesRef<*>?): Int = memScoped { GetCaretRange(isActive?.getPointer(this), pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc5e6edu, 0x3e16u, 0x4bf1u, 0x8f9aa979878bc195uL)
    }
}

interface ITextProvider2Impl : ITextProviderImpl {
    fun RangeFromAnnotation(annotationElement: COpaquePointer?, pRetVal: COpaquePointer?): Int
    fun GetCaretRange(isActive: COpaquePointer?, pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc5e6edu, 0x3e16u, 0x4bf1u, 0x8f9aa979878bc195uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdc5e6edu, 0x3e16u, 0x4bf1u, 0x8f9aa979878bc195uL), guidOf(0x3589c92cu, 0x63f3u, 0x4367u, 0x99bbada653b77cf2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextProvider2Impl).GetSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextProvider2Impl).GetVisibleRanges(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextProvider2Impl).RangeFromChild(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextProvider2Impl).get_DocumentRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextProvider2Impl).get_SupportedTextSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextProvider2Impl).RangeFromAnnotation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextProvider2Impl).GetCaretRange(a0, a1) } },
            ))
        }
    }
}

private fun abiITextRangeProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRangeProvider_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITextRangeProvider_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3))

private fun abiITextRangeProvider_6_67400(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRangeProvider_7_67401(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: Int, a3: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a2, address(a3)) }

private fun abiITextRangeProvider_8_67402(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiITextRangeProvider_9_67403(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextRangeProvider_10_67404(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRangeProvider_11_67405(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITextRangeProvider_12_67406(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITextRangeProvider_13(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiITextRangeProvider_14_67408(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiITextRangeProvider_15_67409(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2)

private fun abiITextRangeProvider_16_67410(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextRangeProvider_17_67411(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextRangeProvider_18_67412(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITextRangeProvider_19_67413(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITextRangeProvider_20_67414(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITextRangeProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(pRetVal: CPointer<*>?): Int = checkHresult(abiITextRangeProvider_3(ptr, pRetVal))
    fun Clone(pRetVal: CValuesRef<*>?): Int = memScoped { Clone(pRetVal?.getPointer(this)) }
    fun Compare(range: CPointer<*>?, pRetVal: CPointer<*>?): Int = checkHresult(abiITextRangeProvider_4(ptr, range, pRetVal))
    fun Compare(range: CValuesRef<*>?, pRetVal: CValuesRef<*>?): Int = memScoped { Compare(range?.getPointer(this), pRetVal?.getPointer(this)) }
    fun CompareEndpoints(endpoint: Int, targetRange: CPointer<*>?, targetEndpoint: Int, pRetVal: CPointer<*>?): Int = checkHresult(abiITextRangeProvider_5(ptr, endpoint, targetRange, targetEndpoint, pRetVal))
    fun CompareEndpoints(endpoint: Int, targetRange: CValuesRef<*>?, targetEndpoint: Int, pRetVal: CValuesRef<*>?): Int = memScoped { CompareEndpoints(endpoint, targetRange?.getPointer(this), targetEndpoint, pRetVal?.getPointer(this)) }
    fun ExpandToEnclosingUnit(unit: Int): Int = checkHresult(abiITextRangeProvider_6_67400(ptr, unit))
    fun FindAttribute(attributeId: Int, `val`: CValue<windows.win32.system.variant.VARIANT>, backward: Int, pRetVal: CPointer<*>?): Int = checkHresult(abiITextRangeProvider_7_67401(ptr, attributeId, `val`, backward, pRetVal))
    fun FindAttribute(attributeId: Int, `val`: CValue<windows.win32.system.variant.VARIANT>, backward: Int, pRetVal: CValuesRef<*>?): Int = memScoped { FindAttribute(attributeId, `val`, backward, pRetVal?.getPointer(this)) }
    fun FindText(text: CPointer<*>?, backward: Int, ignoreCase: Int, pRetVal: CPointer<*>?): Int = checkHresult(abiITextRangeProvider_8_67402(ptr, text, backward, ignoreCase, pRetVal))
    fun FindText(text: CValuesRef<*>?, backward: Int, ignoreCase: Int, pRetVal: CValuesRef<*>?): Int = memScoped { FindText(text?.getPointer(this), backward, ignoreCase, pRetVal?.getPointer(this)) }
    fun GetAttributeValue(attributeId: Int, pRetVal: CPointer<*>?): Int = checkHresult(abiITextRangeProvider_9_67403(ptr, attributeId, pRetVal))
    fun GetAttributeValue(attributeId: Int, pRetVal: CValuesRef<*>?): Int = memScoped { GetAttributeValue(attributeId, pRetVal?.getPointer(this)) }
    fun GetBoundingRectangles(pRetVal: CPointer<*>?): Int = checkHresult(abiITextRangeProvider_10_67404(ptr, pRetVal))
    fun GetBoundingRectangles(pRetVal: CValuesRef<*>?): Int = memScoped { GetBoundingRectangles(pRetVal?.getPointer(this)) }
    fun GetEnclosingElement(pRetVal: CPointer<*>?): Int = checkHresult(abiITextRangeProvider_11_67405(ptr, pRetVal))
    fun GetEnclosingElement(pRetVal: CValuesRef<*>?): Int = memScoped { GetEnclosingElement(pRetVal?.getPointer(this)) }
    fun GetText(maxLength: Int, pRetVal: CPointer<*>?): Int = checkHresult(abiITextRangeProvider_12_67406(ptr, maxLength, pRetVal))
    fun GetText(maxLength: Int, pRetVal: CValuesRef<*>?): Int = memScoped { GetText(maxLength, pRetVal?.getPointer(this)) }
    fun Move(unit: Int, count: Int, pRetVal: CPointer<*>?): Int = checkHresult(abiITextRangeProvider_13(ptr, unit, count, pRetVal))
    fun Move(unit: Int, count: Int, pRetVal: CValuesRef<*>?): Int = memScoped { Move(unit, count, pRetVal?.getPointer(this)) }
    fun MoveEndpointByUnit(endpoint: Int, unit: Int, count: Int, pRetVal: CPointer<*>?): Int = checkHresult(abiITextRangeProvider_14_67408(ptr, endpoint, unit, count, pRetVal))
    fun MoveEndpointByUnit(endpoint: Int, unit: Int, count: Int, pRetVal: CValuesRef<*>?): Int = memScoped { MoveEndpointByUnit(endpoint, unit, count, pRetVal?.getPointer(this)) }
    fun MoveEndpointByRange(endpoint: Int, targetRange: CPointer<*>?, targetEndpoint: Int): Int = checkHresult(abiITextRangeProvider_15_67409(ptr, endpoint, targetRange, targetEndpoint))
    fun MoveEndpointByRange(endpoint: Int, targetRange: CValuesRef<*>?, targetEndpoint: Int): Int = memScoped { MoveEndpointByRange(endpoint, targetRange?.getPointer(this), targetEndpoint) }
    fun Select(): Int = checkHresult(abiITextRangeProvider_16_67410(ptr))
    fun AddToSelection(): Int = checkHresult(abiITextRangeProvider_17_67411(ptr))
    fun RemoveFromSelection(): Int = checkHresult(abiITextRangeProvider_18_67412(ptr))
    fun ScrollIntoView(alignToTop: Int): Int = checkHresult(abiITextRangeProvider_19_67413(ptr, alignToTop))
    fun GetChildren(pRetVal: CPointer<*>?): Int = checkHresult(abiITextRangeProvider_20_67414(ptr, pRetVal))
    fun GetChildren(pRetVal: CValuesRef<*>?): Int = memScoped { GetChildren(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5347ad7bu, 0xc355u, 0x46f8u, 0xaff5909033582f63uL)
    }
}

interface ITextRangeProviderImpl {
    fun Clone(pRetVal: COpaquePointer?): Int
    fun Compare(range: COpaquePointer?, pRetVal: COpaquePointer?): Int
    fun CompareEndpoints(endpoint: Int, targetRange: COpaquePointer?, targetEndpoint: Int, pRetVal: COpaquePointer?): Int
    fun ExpandToEnclosingUnit(unit: Int): Int
    fun FindText(text: COpaquePointer?, backward: Int, ignoreCase: Int, pRetVal: COpaquePointer?): Int
    fun GetAttributeValue(attributeId: Int, pRetVal: COpaquePointer?): Int
    fun GetBoundingRectangles(pRetVal: COpaquePointer?): Int
    fun GetEnclosingElement(pRetVal: COpaquePointer?): Int
    fun GetText(maxLength: Int, pRetVal: COpaquePointer?): Int
    fun Move(unit: Int, count: Int, pRetVal: COpaquePointer?): Int
    fun MoveEndpointByUnit(endpoint: Int, unit: Int, count: Int, pRetVal: COpaquePointer?): Int
    fun MoveEndpointByRange(endpoint: Int, targetRange: COpaquePointer?, targetEndpoint: Int): Int
    fun Select(): Int
    fun AddToSelection(): Int
    fun RemoveFromSelection(): Int
    fun ScrollIntoView(alignToTop: Int): Int
    fun GetChildren(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5347ad7bu, 0xc355u, 0x46f8u, 0xaff5909033582f63uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5347ad7bu, 0xc355u, 0x46f8u, 0xaff5909033582f63uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeProviderImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextRangeProviderImpl).Compare(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextRangeProviderImpl).CompareEndpoints(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRangeProviderImpl).ExpandToEnclosingUnit(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextRangeProviderImpl).FindText(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextRangeProviderImpl).GetAttributeValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeProviderImpl).GetBoundingRectangles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeProviderImpl).GetEnclosingElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextRangeProviderImpl).GetText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRangeProviderImpl).Move(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextRangeProviderImpl).MoveEndpointByUnit(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ITextRangeProviderImpl).MoveEndpointByRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextRangeProviderImpl).Select() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextRangeProviderImpl).AddToSelection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextRangeProviderImpl).RemoveFromSelection() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRangeProviderImpl).ScrollIntoView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeProviderImpl).GetChildren(a0) } },
            ))
        }
    }
}

private fun abiITextRangeProvider2_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ITextRangeProvider2(ptr: COpaquePointer) : ITextRangeProvider(ptr) {
    fun ShowContextMenu(): Int = checkHresult(abiITextRangeProvider2_21(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9bbce42cu, 0x1921u, 0x4f18u, 0x89cadba1910a0386uL)
    }
}

interface ITextRangeProvider2Impl : ITextRangeProviderImpl {
    fun ShowContextMenu(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9bbce42cu, 0x1921u, 0x4f18u, 0x89cadba1910a0386uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9bbce42cu, 0x1921u, 0x4f18u, 0x89cadba1910a0386uL), guidOf(0x5347ad7bu, 0xc355u, 0x46f8u, 0xaff5909033582f63uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeProvider2Impl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ITextRangeProvider2Impl).Compare(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextRangeProvider2Impl).CompareEndpoints(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRangeProvider2Impl).ExpandToEnclosingUnit(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextRangeProvider2Impl).FindText(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextRangeProvider2Impl).GetAttributeValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeProvider2Impl).GetBoundingRectangles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeProvider2Impl).GetEnclosingElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ITextRangeProvider2Impl).GetText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ITextRangeProvider2Impl).Move(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as ITextRangeProvider2Impl).MoveEndpointByUnit(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ITextRangeProvider2Impl).MoveEndpointByRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextRangeProvider2Impl).Select() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextRangeProvider2Impl).AddToSelection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextRangeProvider2Impl).RemoveFromSelection() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITextRangeProvider2Impl).ScrollIntoView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITextRangeProvider2Impl).GetChildren(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ITextRangeProvider2Impl).ShowContextMenu() } },
            ))
        }
    }
}

private fun abiIToggleProvider_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIToggleProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IToggleProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Toggle(): Int = checkHresult(abiIToggleProvider_3(ptr))
    fun get_ToggleState(pRetVal: CPointer<*>?): Int = checkHresult(abiIToggleProvider_4(ptr, pRetVal))
    fun get_ToggleState(pRetVal: CValuesRef<*>?): Int = memScoped { get_ToggleState(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56d00bd0u, 0xc4f4u, 0x433cu, 0xa8361a52a57e0892uL)
    }
}

interface IToggleProviderImpl {
    fun Toggle(): Int
    fun get_ToggleState(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56d00bd0u, 0xc4f4u, 0x433cu, 0xa8361a52a57e0892uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x56d00bd0u, 0xc4f4u, 0x433cu, 0xa8361a52a57e0892uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IToggleProviderImpl).Toggle() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IToggleProviderImpl).get_ToggleState(a0) } },
            ))
        }
    }
}

private fun abiITransformProvider_3(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 3).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiITransformProvider_4(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 4).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiITransformProvider_5(self: COpaquePointer?, a0: Double): Int = method(self, 5).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiITransformProvider_6_67421(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider_7_67422(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider_8_67423(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ITransformProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Move(x: Double, y: Double): Int = checkHresult(abiITransformProvider_3(ptr, x, y))
    fun Resize(width: Double, height: Double): Int = checkHresult(abiITransformProvider_4(ptr, width, height))
    fun Rotate(degrees: Double): Int = checkHresult(abiITransformProvider_5(ptr, degrees))
    fun get_CanMove(pRetVal: CPointer<*>?): Int = checkHresult(abiITransformProvider_6_67421(ptr, pRetVal))
    fun get_CanMove(pRetVal: CValuesRef<*>?): Int = memScoped { get_CanMove(pRetVal?.getPointer(this)) }
    fun get_CanResize(pRetVal: CPointer<*>?): Int = checkHresult(abiITransformProvider_7_67422(ptr, pRetVal))
    fun get_CanResize(pRetVal: CValuesRef<*>?): Int = memScoped { get_CanResize(pRetVal?.getPointer(this)) }
    fun get_CanRotate(pRetVal: CPointer<*>?): Int = checkHresult(abiITransformProvider_8_67423(ptr, pRetVal))
    fun get_CanRotate(pRetVal: CValuesRef<*>?): Int = memScoped { get_CanRotate(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6829ddc4u, 0x4f91u, 0x4ffau, 0xb86fbd3e2987cb4cuL)
    }
}

interface ITransformProviderImpl {
    fun Move(x: Double, y: Double): Int
    fun Resize(width: Double, height: Double): Int
    fun Rotate(degrees: Double): Int
    fun get_CanMove(pRetVal: COpaquePointer?): Int
    fun get_CanResize(pRetVal: COpaquePointer?): Int
    fun get_CanRotate(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6829ddc4u, 0x4f91u, 0x4ffau, 0xb86fbd3e2987cb4cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6829ddc4u, 0x4f91u, 0x4ffau, 0xb86fbd3e2987cb4cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double -> implemented(self) { (it as ITransformProviderImpl).Move(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double -> implemented(self) { (it as ITransformProviderImpl).Resize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as ITransformProviderImpl).Rotate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransformProviderImpl).get_CanMove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransformProviderImpl).get_CanResize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransformProviderImpl).get_CanRotate(a0) } },
            ))
        }
    }
}

private fun abiITransformProvider2_9_67424(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiITransformProvider2_10_67425(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider2_11_67426(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITransformProvider2_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ITransformProvider2(ptr: COpaquePointer) : ITransformProvider(ptr) {
    fun Zoom(zoom: Double): Int = checkHresult(abiITransformProvider2_9_67424(ptr, zoom))
    fun get_CanZoom(pRetVal: CPointer<*>?): Int = checkHresult(abiITransformProvider2_10_67425(ptr, pRetVal))
    fun get_CanZoom(pRetVal: CValuesRef<*>?): Int = memScoped { get_CanZoom(pRetVal?.getPointer(this)) }
    fun get_ZoomLevel(pRetVal: CPointer<*>?): Int = checkHresult(abiITransformProvider2_11_67426(ptr, pRetVal))
    fun get_ZoomLevel(pRetVal: CValuesRef<*>?): Int = memScoped { get_ZoomLevel(pRetVal?.getPointer(this)) }
    fun get_ZoomMinimum(pRetVal: CPointer<*>?): Int = checkHresult(abiITransformProvider2_12(ptr, pRetVal))
    fun get_ZoomMinimum(pRetVal: CValuesRef<*>?): Int = memScoped { get_ZoomMinimum(pRetVal?.getPointer(this)) }
    fun get_ZoomMaximum(pRetVal: CPointer<*>?): Int = checkHresult(abiITransformProvider2_13(ptr, pRetVal))
    fun get_ZoomMaximum(pRetVal: CValuesRef<*>?): Int = memScoped { get_ZoomMaximum(pRetVal?.getPointer(this)) }
    fun ZoomByUnit(zoomUnit: Int): Int = checkHresult(abiITransformProvider2_14(ptr, zoomUnit))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4758742fu, 0x7ac2u, 0x460cu, 0xbc4809fc09308a93uL)
    }
}

interface ITransformProvider2Impl : ITransformProviderImpl {
    fun Zoom(zoom: Double): Int
    fun get_CanZoom(pRetVal: COpaquePointer?): Int
    fun get_ZoomLevel(pRetVal: COpaquePointer?): Int
    fun get_ZoomMinimum(pRetVal: COpaquePointer?): Int
    fun get_ZoomMaximum(pRetVal: COpaquePointer?): Int
    fun ZoomByUnit(zoomUnit: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4758742fu, 0x7ac2u, 0x460cu, 0xbc4809fc09308a93uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4758742fu, 0x7ac2u, 0x460cu, 0xbc4809fc09308a93uL), guidOf(0x6829ddc4u, 0x4f91u, 0x4ffau, 0xb86fbd3e2987cb4cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double -> implemented(self) { (it as ITransformProvider2Impl).Move(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double -> implemented(self) { (it as ITransformProvider2Impl).Resize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as ITransformProvider2Impl).Rotate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransformProvider2Impl).get_CanMove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransformProvider2Impl).get_CanResize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransformProvider2Impl).get_CanRotate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as ITransformProvider2Impl).Zoom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransformProvider2Impl).get_CanZoom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransformProvider2Impl).get_ZoomLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransformProvider2Impl).get_ZoomMinimum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ITransformProvider2Impl).get_ZoomMaximum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITransformProvider2Impl).ZoomByUnit(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomation_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUIAutomation_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUIAutomation_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomation_7(self: COpaquePointer?, a0: CValue<platform.windows.POINT>, a1: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.POINT>()), address(a1)) }

private fun abiIUIAutomation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomation_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUIAutomation_11(self: COpaquePointer?, a0: CValue<platform.windows.POINT>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.POINT>()), address(a1), address(a2)) }

private fun abiIUIAutomation_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomation_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomation_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation_23(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 23).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIUIAutomation_24(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: Int, a3: CPointer<*>?): Int = memScoped { method(self, 24).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a2, address(a3)) }

private fun abiIUIAutomation_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUIAutomation_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomation_27(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIUIAutomation_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUIAutomation_29(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomation_30(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIUIAutomation_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomation_32(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3), address(a4))

private fun abiIUIAutomation_33(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIUIAutomation_34(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: Int): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4), a5)

private fun abiIUIAutomation_35(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4))

private fun abiIUIAutomation_36(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomation_37(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIUIAutomation_38(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomation_39(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomation_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation_41(self: COpaquePointer?): Int = method(self, 41).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAutomation_42(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIUIAutomation_43(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUIAutomation_44(self: COpaquePointer?, a0: CValue<platform.windows.RECT>, a1: CPointer<*>?): Int = memScoped { method(self, 44).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.RECT>()), address(a1)) }

private fun abiIUIAutomation_45(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 45).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIUIAutomation_46(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUIAutomation_47(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomation_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation_49(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAutomation_50(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAutomation_51(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUIAutomation_52(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUIAutomation_53(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 53).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIUIAutomation_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation_56(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIUIAutomation_57(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

open class IUIAutomation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CompareElements(el1: CPointer<*>?, el2: CPointer<*>?, areSame: CPointer<*>?): Int = checkHresult(abiIUIAutomation_3(ptr, el1, el2, areSame))
    fun CompareElements(el1: CValuesRef<*>?, el2: CValuesRef<*>?, areSame: CValuesRef<*>?): Int = memScoped { CompareElements(el1?.getPointer(this), el2?.getPointer(this), areSame?.getPointer(this)) }
    fun CompareRuntimeIds(runtimeId1: CPointer<*>?, runtimeId2: CPointer<*>?, areSame: CPointer<*>?): Int = checkHresult(abiIUIAutomation_4(ptr, runtimeId1, runtimeId2, areSame))
    fun CompareRuntimeIds(runtimeId1: CValuesRef<*>?, runtimeId2: CValuesRef<*>?, areSame: CValuesRef<*>?): Int = memScoped { CompareRuntimeIds(runtimeId1?.getPointer(this), runtimeId2?.getPointer(this), areSame?.getPointer(this)) }
    fun GetRootElement(root: CPointer<*>?): Int = checkHresult(abiIUIAutomation_5(ptr, root))
    fun GetRootElement(root: CValuesRef<*>?): Int = memScoped { GetRootElement(root?.getPointer(this)) }
    fun ElementFromHandle(hwnd: CPointer<*>?, element: CPointer<*>?): Int = checkHresult(abiIUIAutomation_6(ptr, hwnd, element))
    fun ElementFromHandle(hwnd: CValuesRef<*>?, element: CValuesRef<*>?): Int = memScoped { ElementFromHandle(hwnd?.getPointer(this), element?.getPointer(this)) }
    fun ElementFromPoint(pt: CValue<platform.windows.POINT>, element: CPointer<*>?): Int = checkHresult(abiIUIAutomation_7(ptr, pt, element))
    fun ElementFromPoint(pt: CValue<platform.windows.POINT>, element: CValuesRef<*>?): Int = memScoped { ElementFromPoint(pt, element?.getPointer(this)) }
    fun GetFocusedElement(element: CPointer<*>?): Int = checkHresult(abiIUIAutomation_8(ptr, element))
    fun GetFocusedElement(element: CValuesRef<*>?): Int = memScoped { GetFocusedElement(element?.getPointer(this)) }
    fun GetRootElementBuildCache(cacheRequest: CPointer<*>?, root: CPointer<*>?): Int = checkHresult(abiIUIAutomation_9(ptr, cacheRequest, root))
    fun GetRootElementBuildCache(cacheRequest: CValuesRef<*>?, root: CValuesRef<*>?): Int = memScoped { GetRootElementBuildCache(cacheRequest?.getPointer(this), root?.getPointer(this)) }
    fun ElementFromHandleBuildCache(hwnd: CPointer<*>?, cacheRequest: CPointer<*>?, element: CPointer<*>?): Int = checkHresult(abiIUIAutomation_10(ptr, hwnd, cacheRequest, element))
    fun ElementFromHandleBuildCache(hwnd: CValuesRef<*>?, cacheRequest: CValuesRef<*>?, element: CValuesRef<*>?): Int = memScoped { ElementFromHandleBuildCache(hwnd?.getPointer(this), cacheRequest?.getPointer(this), element?.getPointer(this)) }
    fun ElementFromPointBuildCache(pt: CValue<platform.windows.POINT>, cacheRequest: CPointer<*>?, element: CPointer<*>?): Int = checkHresult(abiIUIAutomation_11(ptr, pt, cacheRequest, element))
    fun ElementFromPointBuildCache(pt: CValue<platform.windows.POINT>, cacheRequest: CValuesRef<*>?, element: CValuesRef<*>?): Int = memScoped { ElementFromPointBuildCache(pt, cacheRequest?.getPointer(this), element?.getPointer(this)) }
    fun GetFocusedElementBuildCache(cacheRequest: CPointer<*>?, element: CPointer<*>?): Int = checkHresult(abiIUIAutomation_12(ptr, cacheRequest, element))
    fun GetFocusedElementBuildCache(cacheRequest: CValuesRef<*>?, element: CValuesRef<*>?): Int = memScoped { GetFocusedElementBuildCache(cacheRequest?.getPointer(this), element?.getPointer(this)) }
    fun CreateTreeWalker(pCondition: CPointer<*>?, walker: CPointer<*>?): Int = checkHresult(abiIUIAutomation_13(ptr, pCondition, walker))
    fun CreateTreeWalker(pCondition: CValuesRef<*>?, walker: CValuesRef<*>?): Int = memScoped { CreateTreeWalker(pCondition?.getPointer(this), walker?.getPointer(this)) }
    fun get_ControlViewWalker(walker: CPointer<*>?): Int = checkHresult(abiIUIAutomation_14(ptr, walker))
    fun get_ControlViewWalker(walker: CValuesRef<*>?): Int = memScoped { get_ControlViewWalker(walker?.getPointer(this)) }
    fun get_ContentViewWalker(walker: CPointer<*>?): Int = checkHresult(abiIUIAutomation_15(ptr, walker))
    fun get_ContentViewWalker(walker: CValuesRef<*>?): Int = memScoped { get_ContentViewWalker(walker?.getPointer(this)) }
    fun get_RawViewWalker(walker: CPointer<*>?): Int = checkHresult(abiIUIAutomation_16(ptr, walker))
    fun get_RawViewWalker(walker: CValuesRef<*>?): Int = memScoped { get_RawViewWalker(walker?.getPointer(this)) }
    fun get_RawViewCondition(condition: CPointer<*>?): Int = checkHresult(abiIUIAutomation_17(ptr, condition))
    fun get_RawViewCondition(condition: CValuesRef<*>?): Int = memScoped { get_RawViewCondition(condition?.getPointer(this)) }
    fun get_ControlViewCondition(condition: CPointer<*>?): Int = checkHresult(abiIUIAutomation_18(ptr, condition))
    fun get_ControlViewCondition(condition: CValuesRef<*>?): Int = memScoped { get_ControlViewCondition(condition?.getPointer(this)) }
    fun get_ContentViewCondition(condition: CPointer<*>?): Int = checkHresult(abiIUIAutomation_19(ptr, condition))
    fun get_ContentViewCondition(condition: CValuesRef<*>?): Int = memScoped { get_ContentViewCondition(condition?.getPointer(this)) }
    fun CreateCacheRequest(cacheRequest: CPointer<*>?): Int = checkHresult(abiIUIAutomation_20(ptr, cacheRequest))
    fun CreateCacheRequest(cacheRequest: CValuesRef<*>?): Int = memScoped { CreateCacheRequest(cacheRequest?.getPointer(this)) }
    fun CreateTrueCondition(newCondition: CPointer<*>?): Int = checkHresult(abiIUIAutomation_21(ptr, newCondition))
    fun CreateTrueCondition(newCondition: CValuesRef<*>?): Int = memScoped { CreateTrueCondition(newCondition?.getPointer(this)) }
    fun CreateFalseCondition(newCondition: CPointer<*>?): Int = checkHresult(abiIUIAutomation_22(ptr, newCondition))
    fun CreateFalseCondition(newCondition: CValuesRef<*>?): Int = memScoped { CreateFalseCondition(newCondition?.getPointer(this)) }
    fun CreatePropertyCondition(propertyId: Int, value0: CValue<windows.win32.system.variant.VARIANT>, newCondition: CPointer<*>?): Int = checkHresult(abiIUIAutomation_23(ptr, propertyId, value0, newCondition))
    fun CreatePropertyCondition(propertyId: Int, value0: CValue<windows.win32.system.variant.VARIANT>, newCondition: CValuesRef<*>?): Int = memScoped { CreatePropertyCondition(propertyId, value0, newCondition?.getPointer(this)) }
    fun CreatePropertyConditionEx(propertyId: Int, value0: CValue<windows.win32.system.variant.VARIANT>, flags: Int, newCondition: CPointer<*>?): Int = checkHresult(abiIUIAutomation_24(ptr, propertyId, value0, flags, newCondition))
    fun CreatePropertyConditionEx(propertyId: Int, value0: CValue<windows.win32.system.variant.VARIANT>, flags: Int, newCondition: CValuesRef<*>?): Int = memScoped { CreatePropertyConditionEx(propertyId, value0, flags, newCondition?.getPointer(this)) }
    fun CreateAndCondition(condition1: CPointer<*>?, condition2: CPointer<*>?, newCondition: CPointer<*>?): Int = checkHresult(abiIUIAutomation_25(ptr, condition1, condition2, newCondition))
    fun CreateAndCondition(condition1: CValuesRef<*>?, condition2: CValuesRef<*>?, newCondition: CValuesRef<*>?): Int = memScoped { CreateAndCondition(condition1?.getPointer(this), condition2?.getPointer(this), newCondition?.getPointer(this)) }
    fun CreateAndConditionFromArray(conditions: CPointer<*>?, newCondition: CPointer<*>?): Int = checkHresult(abiIUIAutomation_26(ptr, conditions, newCondition))
    fun CreateAndConditionFromArray(conditions: CValuesRef<*>?, newCondition: CValuesRef<*>?): Int = memScoped { CreateAndConditionFromArray(conditions?.getPointer(this), newCondition?.getPointer(this)) }
    fun CreateAndConditionFromNativeArray(conditions: CPointer<*>?, conditionCount: Int, newCondition: CPointer<*>?): Int = checkHresult(abiIUIAutomation_27(ptr, conditions, conditionCount, newCondition))
    fun CreateAndConditionFromNativeArray(conditions: CValuesRef<*>?, conditionCount: Int, newCondition: CValuesRef<*>?): Int = memScoped { CreateAndConditionFromNativeArray(conditions?.getPointer(this), conditionCount, newCondition?.getPointer(this)) }
    fun CreateOrCondition(condition1: CPointer<*>?, condition2: CPointer<*>?, newCondition: CPointer<*>?): Int = checkHresult(abiIUIAutomation_28(ptr, condition1, condition2, newCondition))
    fun CreateOrCondition(condition1: CValuesRef<*>?, condition2: CValuesRef<*>?, newCondition: CValuesRef<*>?): Int = memScoped { CreateOrCondition(condition1?.getPointer(this), condition2?.getPointer(this), newCondition?.getPointer(this)) }
    fun CreateOrConditionFromArray(conditions: CPointer<*>?, newCondition: CPointer<*>?): Int = checkHresult(abiIUIAutomation_29(ptr, conditions, newCondition))
    fun CreateOrConditionFromArray(conditions: CValuesRef<*>?, newCondition: CValuesRef<*>?): Int = memScoped { CreateOrConditionFromArray(conditions?.getPointer(this), newCondition?.getPointer(this)) }
    fun CreateOrConditionFromNativeArray(conditions: CPointer<*>?, conditionCount: Int, newCondition: CPointer<*>?): Int = checkHresult(abiIUIAutomation_30(ptr, conditions, conditionCount, newCondition))
    fun CreateOrConditionFromNativeArray(conditions: CValuesRef<*>?, conditionCount: Int, newCondition: CValuesRef<*>?): Int = memScoped { CreateOrConditionFromNativeArray(conditions?.getPointer(this), conditionCount, newCondition?.getPointer(this)) }
    fun CreateNotCondition(condition: CPointer<*>?, newCondition: CPointer<*>?): Int = checkHresult(abiIUIAutomation_31(ptr, condition, newCondition))
    fun CreateNotCondition(condition: CValuesRef<*>?, newCondition: CValuesRef<*>?): Int = memScoped { CreateNotCondition(condition?.getPointer(this), newCondition?.getPointer(this)) }
    fun AddAutomationEventHandler(eventId: Int, element: CPointer<*>?, scope: Int, cacheRequest: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomation_32(ptr, eventId, element, scope, cacheRequest, handler0))
    fun AddAutomationEventHandler(eventId: Int, element: CValuesRef<*>?, scope: Int, cacheRequest: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { AddAutomationEventHandler(eventId, element?.getPointer(this), scope, cacheRequest?.getPointer(this), handler0?.getPointer(this)) }
    fun RemoveAutomationEventHandler(eventId: Int, element: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomation_33(ptr, eventId, element, handler0))
    fun RemoveAutomationEventHandler(eventId: Int, element: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { RemoveAutomationEventHandler(eventId, element?.getPointer(this), handler0?.getPointer(this)) }
    fun AddPropertyChangedEventHandlerNativeArray(element: CPointer<*>?, scope: Int, cacheRequest: CPointer<*>?, handler0: CPointer<*>?, propertyArray: CPointer<*>?, propertyCount: Int): Int = checkHresult(abiIUIAutomation_34(ptr, element, scope, cacheRequest, handler0, propertyArray, propertyCount))
    fun AddPropertyChangedEventHandlerNativeArray(element: CValuesRef<*>?, scope: Int, cacheRequest: CValuesRef<*>?, handler0: CValuesRef<*>?, propertyArray: CValuesRef<*>?, propertyCount: Int): Int = memScoped { AddPropertyChangedEventHandlerNativeArray(element?.getPointer(this), scope, cacheRequest?.getPointer(this), handler0?.getPointer(this), propertyArray?.getPointer(this), propertyCount) }
    fun AddPropertyChangedEventHandler(element: CPointer<*>?, scope: Int, cacheRequest: CPointer<*>?, handler0: CPointer<*>?, propertyArray: CPointer<*>?): Int = checkHresult(abiIUIAutomation_35(ptr, element, scope, cacheRequest, handler0, propertyArray))
    fun AddPropertyChangedEventHandler(element: CValuesRef<*>?, scope: Int, cacheRequest: CValuesRef<*>?, handler0: CValuesRef<*>?, propertyArray: CValuesRef<*>?): Int = memScoped { AddPropertyChangedEventHandler(element?.getPointer(this), scope, cacheRequest?.getPointer(this), handler0?.getPointer(this), propertyArray?.getPointer(this)) }
    fun RemovePropertyChangedEventHandler(element: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomation_36(ptr, element, handler0))
    fun RemovePropertyChangedEventHandler(element: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { RemovePropertyChangedEventHandler(element?.getPointer(this), handler0?.getPointer(this)) }
    fun AddStructureChangedEventHandler(element: CPointer<*>?, scope: Int, cacheRequest: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomation_37(ptr, element, scope, cacheRequest, handler0))
    fun AddStructureChangedEventHandler(element: CValuesRef<*>?, scope: Int, cacheRequest: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { AddStructureChangedEventHandler(element?.getPointer(this), scope, cacheRequest?.getPointer(this), handler0?.getPointer(this)) }
    fun RemoveStructureChangedEventHandler(element: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomation_38(ptr, element, handler0))
    fun RemoveStructureChangedEventHandler(element: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { RemoveStructureChangedEventHandler(element?.getPointer(this), handler0?.getPointer(this)) }
    fun AddFocusChangedEventHandler(cacheRequest: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomation_39(ptr, cacheRequest, handler0))
    fun AddFocusChangedEventHandler(cacheRequest: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { AddFocusChangedEventHandler(cacheRequest?.getPointer(this), handler0?.getPointer(this)) }
    fun RemoveFocusChangedEventHandler(handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomation_40(ptr, handler0))
    fun RemoveFocusChangedEventHandler(handler0: CValuesRef<*>?): Int = memScoped { RemoveFocusChangedEventHandler(handler0?.getPointer(this)) }
    fun RemoveAllEventHandlers(): Int = checkHresult(abiIUIAutomation_41(ptr))
    fun IntNativeArrayToSafeArray(array: CPointer<*>?, arrayCount: Int, safeArray: CPointer<*>?): Int = checkHresult(abiIUIAutomation_42(ptr, array, arrayCount, safeArray))
    fun IntNativeArrayToSafeArray(array: CValuesRef<*>?, arrayCount: Int, safeArray: CValuesRef<*>?): Int = memScoped { IntNativeArrayToSafeArray(array?.getPointer(this), arrayCount, safeArray?.getPointer(this)) }
    fun IntSafeArrayToNativeArray(intArray: CPointer<*>?, array: CPointer<*>?, arrayCount: CPointer<*>?): Int = checkHresult(abiIUIAutomation_43(ptr, intArray, array, arrayCount))
    fun IntSafeArrayToNativeArray(intArray: CValuesRef<*>?, array: CValuesRef<*>?, arrayCount: CValuesRef<*>?): Int = memScoped { IntSafeArrayToNativeArray(intArray?.getPointer(this), array?.getPointer(this), arrayCount?.getPointer(this)) }
    fun RectToVariant(rc: CValue<platform.windows.RECT>, `var`: CPointer<*>?): Int = checkHresult(abiIUIAutomation_44(ptr, rc, `var`))
    fun RectToVariant(rc: CValue<platform.windows.RECT>, `var`: CValuesRef<*>?): Int = memScoped { RectToVariant(rc, `var`?.getPointer(this)) }
    fun VariantToRect(`var`: CValue<windows.win32.system.variant.VARIANT>, rc: CPointer<*>?): Int = checkHresult(abiIUIAutomation_45(ptr, `var`, rc))
    fun VariantToRect(`var`: CValue<windows.win32.system.variant.VARIANT>, rc: CValuesRef<*>?): Int = memScoped { VariantToRect(`var`, rc?.getPointer(this)) }
    fun SafeArrayToRectNativeArray(rects: CPointer<*>?, rectArray: CPointer<*>?, rectArrayCount: CPointer<*>?): Int = checkHresult(abiIUIAutomation_46(ptr, rects, rectArray, rectArrayCount))
    fun SafeArrayToRectNativeArray(rects: CValuesRef<*>?, rectArray: CValuesRef<*>?, rectArrayCount: CValuesRef<*>?): Int = memScoped { SafeArrayToRectNativeArray(rects?.getPointer(this), rectArray?.getPointer(this), rectArrayCount?.getPointer(this)) }
    fun CreateProxyFactoryEntry(factory: CPointer<*>?, factoryEntry: CPointer<*>?): Int = checkHresult(abiIUIAutomation_47(ptr, factory, factoryEntry))
    fun CreateProxyFactoryEntry(factory: CValuesRef<*>?, factoryEntry: CValuesRef<*>?): Int = memScoped { CreateProxyFactoryEntry(factory?.getPointer(this), factoryEntry?.getPointer(this)) }
    fun get_ProxyFactoryMapping(factoryMapping: CPointer<*>?): Int = checkHresult(abiIUIAutomation_48(ptr, factoryMapping))
    fun get_ProxyFactoryMapping(factoryMapping: CValuesRef<*>?): Int = memScoped { get_ProxyFactoryMapping(factoryMapping?.getPointer(this)) }
    fun GetPropertyProgrammaticName(property: Int, name: CPointer<*>?): Int = checkHresult(abiIUIAutomation_49(ptr, property, name))
    fun GetPropertyProgrammaticName(property: Int, name: CValuesRef<*>?): Int = memScoped { GetPropertyProgrammaticName(property, name?.getPointer(this)) }
    fun GetPatternProgrammaticName(pattern: Int, name: CPointer<*>?): Int = checkHresult(abiIUIAutomation_50(ptr, pattern, name))
    fun GetPatternProgrammaticName(pattern: Int, name: CValuesRef<*>?): Int = memScoped { GetPatternProgrammaticName(pattern, name?.getPointer(this)) }
    fun PollForPotentialSupportedPatterns(pElement: CPointer<*>?, patternIds: CPointer<*>?, patternNames: CPointer<*>?): Int = checkHresult(abiIUIAutomation_51(ptr, pElement, patternIds, patternNames))
    fun PollForPotentialSupportedPatterns(pElement: CValuesRef<*>?, patternIds: CValuesRef<*>?, patternNames: CValuesRef<*>?): Int = memScoped { PollForPotentialSupportedPatterns(pElement?.getPointer(this), patternIds?.getPointer(this), patternNames?.getPointer(this)) }
    fun PollForPotentialSupportedProperties(pElement: CPointer<*>?, propertyIds: CPointer<*>?, propertyNames: CPointer<*>?): Int = checkHresult(abiIUIAutomation_52(ptr, pElement, propertyIds, propertyNames))
    fun PollForPotentialSupportedProperties(pElement: CValuesRef<*>?, propertyIds: CValuesRef<*>?, propertyNames: CValuesRef<*>?): Int = memScoped { PollForPotentialSupportedProperties(pElement?.getPointer(this), propertyIds?.getPointer(this), propertyNames?.getPointer(this)) }
    fun CheckNotSupported(value0: CValue<windows.win32.system.variant.VARIANT>, isNotSupported: CPointer<*>?): Int = checkHresult(abiIUIAutomation_53(ptr, value0, isNotSupported))
    fun CheckNotSupported(value0: CValue<windows.win32.system.variant.VARIANT>, isNotSupported: CValuesRef<*>?): Int = memScoped { CheckNotSupported(value0, isNotSupported?.getPointer(this)) }
    fun get_ReservedNotSupportedValue(notSupportedValue: CPointer<*>?): Int = checkHresult(abiIUIAutomation_54(ptr, notSupportedValue))
    fun get_ReservedNotSupportedValue(notSupportedValue: CValuesRef<*>?): Int = memScoped { get_ReservedNotSupportedValue(notSupportedValue?.getPointer(this)) }
    fun get_ReservedMixedAttributeValue(mixedAttributeValue: CPointer<*>?): Int = checkHresult(abiIUIAutomation_55(ptr, mixedAttributeValue))
    fun get_ReservedMixedAttributeValue(mixedAttributeValue: CValuesRef<*>?): Int = memScoped { get_ReservedMixedAttributeValue(mixedAttributeValue?.getPointer(this)) }
    fun ElementFromIAccessible(accessible: CPointer<*>?, childId: Int, element: CPointer<*>?): Int = checkHresult(abiIUIAutomation_56(ptr, accessible, childId, element))
    fun ElementFromIAccessible(accessible: CValuesRef<*>?, childId: Int, element: CValuesRef<*>?): Int = memScoped { ElementFromIAccessible(accessible?.getPointer(this), childId, element?.getPointer(this)) }
    fun ElementFromIAccessibleBuildCache(accessible: CPointer<*>?, childId: Int, cacheRequest: CPointer<*>?, element: CPointer<*>?): Int = checkHresult(abiIUIAutomation_57(ptr, accessible, childId, cacheRequest, element))
    fun ElementFromIAccessibleBuildCache(accessible: CValuesRef<*>?, childId: Int, cacheRequest: CValuesRef<*>?, element: CValuesRef<*>?): Int = memScoped { ElementFromIAccessibleBuildCache(accessible?.getPointer(this), childId, cacheRequest?.getPointer(this), element?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30cbe57du, 0xd9d0u, 0x452au, 0xab137ac5ac4825eeuL)
    }
}

interface IUIAutomationImpl {
    fun CompareElements(el1: COpaquePointer?, el2: COpaquePointer?, areSame: COpaquePointer?): Int
    fun CompareRuntimeIds(runtimeId1: COpaquePointer?, runtimeId2: COpaquePointer?, areSame: COpaquePointer?): Int
    fun GetRootElement(root: COpaquePointer?): Int
    fun ElementFromHandle(hwnd: COpaquePointer?, element: COpaquePointer?): Int
    fun GetFocusedElement(element: COpaquePointer?): Int
    fun GetRootElementBuildCache(cacheRequest: COpaquePointer?, root: COpaquePointer?): Int
    fun ElementFromHandleBuildCache(hwnd: COpaquePointer?, cacheRequest: COpaquePointer?, element: COpaquePointer?): Int
    fun GetFocusedElementBuildCache(cacheRequest: COpaquePointer?, element: COpaquePointer?): Int
    fun CreateTreeWalker(pCondition: COpaquePointer?, walker: COpaquePointer?): Int
    fun get_ControlViewWalker(walker: COpaquePointer?): Int
    fun get_ContentViewWalker(walker: COpaquePointer?): Int
    fun get_RawViewWalker(walker: COpaquePointer?): Int
    fun get_RawViewCondition(condition: COpaquePointer?): Int
    fun get_ControlViewCondition(condition: COpaquePointer?): Int
    fun get_ContentViewCondition(condition: COpaquePointer?): Int
    fun CreateCacheRequest(cacheRequest: COpaquePointer?): Int
    fun CreateTrueCondition(newCondition: COpaquePointer?): Int
    fun CreateFalseCondition(newCondition: COpaquePointer?): Int
    fun CreateAndCondition(condition1: COpaquePointer?, condition2: COpaquePointer?, newCondition: COpaquePointer?): Int
    fun CreateAndConditionFromArray(conditions: COpaquePointer?, newCondition: COpaquePointer?): Int
    fun CreateAndConditionFromNativeArray(conditions: COpaquePointer?, conditionCount: Int, newCondition: COpaquePointer?): Int
    fun CreateOrCondition(condition1: COpaquePointer?, condition2: COpaquePointer?, newCondition: COpaquePointer?): Int
    fun CreateOrConditionFromArray(conditions: COpaquePointer?, newCondition: COpaquePointer?): Int
    fun CreateOrConditionFromNativeArray(conditions: COpaquePointer?, conditionCount: Int, newCondition: COpaquePointer?): Int
    fun CreateNotCondition(condition: COpaquePointer?, newCondition: COpaquePointer?): Int
    fun AddAutomationEventHandler(eventId: Int, element: COpaquePointer?, scope: Int, cacheRequest: COpaquePointer?, handler0: COpaquePointer?): Int
    fun RemoveAutomationEventHandler(eventId: Int, element: COpaquePointer?, handler0: COpaquePointer?): Int
    fun AddPropertyChangedEventHandlerNativeArray(element: COpaquePointer?, scope: Int, cacheRequest: COpaquePointer?, handler0: COpaquePointer?, propertyArray: COpaquePointer?, propertyCount: Int): Int
    fun AddPropertyChangedEventHandler(element: COpaquePointer?, scope: Int, cacheRequest: COpaquePointer?, handler0: COpaquePointer?, propertyArray: COpaquePointer?): Int
    fun RemovePropertyChangedEventHandler(element: COpaquePointer?, handler0: COpaquePointer?): Int
    fun AddStructureChangedEventHandler(element: COpaquePointer?, scope: Int, cacheRequest: COpaquePointer?, handler0: COpaquePointer?): Int
    fun RemoveStructureChangedEventHandler(element: COpaquePointer?, handler0: COpaquePointer?): Int
    fun AddFocusChangedEventHandler(cacheRequest: COpaquePointer?, handler0: COpaquePointer?): Int
    fun RemoveFocusChangedEventHandler(handler0: COpaquePointer?): Int
    fun RemoveAllEventHandlers(): Int
    fun IntNativeArrayToSafeArray(array: COpaquePointer?, arrayCount: Int, safeArray: COpaquePointer?): Int
    fun IntSafeArrayToNativeArray(intArray: COpaquePointer?, array: COpaquePointer?, arrayCount: COpaquePointer?): Int
    fun SafeArrayToRectNativeArray(rects: COpaquePointer?, rectArray: COpaquePointer?, rectArrayCount: COpaquePointer?): Int
    fun CreateProxyFactoryEntry(factory: COpaquePointer?, factoryEntry: COpaquePointer?): Int
    fun get_ProxyFactoryMapping(factoryMapping: COpaquePointer?): Int
    fun GetPropertyProgrammaticName(property: Int, name: COpaquePointer?): Int
    fun GetPatternProgrammaticName(pattern: Int, name: COpaquePointer?): Int
    fun PollForPotentialSupportedPatterns(pElement: COpaquePointer?, patternIds: COpaquePointer?, patternNames: COpaquePointer?): Int
    fun PollForPotentialSupportedProperties(pElement: COpaquePointer?, propertyIds: COpaquePointer?, propertyNames: COpaquePointer?): Int
    fun get_ReservedNotSupportedValue(notSupportedValue: COpaquePointer?): Int
    fun get_ReservedMixedAttributeValue(mixedAttributeValue: COpaquePointer?): Int
    fun ElementFromIAccessible(accessible: COpaquePointer?, childId: Int, element: COpaquePointer?): Int
    fun ElementFromIAccessibleBuildCache(accessible: COpaquePointer?, childId: Int, cacheRequest: COpaquePointer?, element: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30cbe57du, 0xd9d0u, 0x452au, 0xab137ac5ac4825eeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30cbe57du, 0xd9d0u, 0x452au, 0xab137ac5ac4825eeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).CompareElements(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).CompareRuntimeIds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).GetRootElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).ElementFromHandle(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).GetFocusedElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).GetRootElementBuildCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).ElementFromHandleBuildCache(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).GetFocusedElementBuildCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).CreateTreeWalker(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).get_ControlViewWalker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).get_ContentViewWalker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).get_RawViewWalker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).get_RawViewCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).get_ControlViewCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).get_ContentViewCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).CreateCacheRequest(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).CreateTrueCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).CreateFalseCondition(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).CreateAndCondition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).CreateAndConditionFromArray(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).CreateAndConditionFromNativeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).CreateOrCondition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).CreateOrConditionFromArray(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).CreateOrConditionFromNativeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).CreateNotCondition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).AddAutomationEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).RemoveAutomationEventHandler(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int -> implemented(self) { (it as IUIAutomationImpl).AddPropertyChangedEventHandlerNativeArray(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).AddPropertyChangedEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).RemovePropertyChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).AddStructureChangedEventHandler(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).RemoveStructureChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).AddFocusChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).RemoveFocusChangedEventHandler(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).RemoveAllEventHandlers() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).IntNativeArrayToSafeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).IntSafeArrayToNativeArray(a0, a1, a2) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).SafeArrayToRectNativeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).CreateProxyFactoryEntry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).get_ProxyFactoryMapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).GetPropertyProgrammaticName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).GetPatternProgrammaticName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).PollForPotentialSupportedPatterns(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).PollForPotentialSupportedProperties(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).get_ReservedNotSupportedValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).get_ReservedMixedAttributeValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).ElementFromIAccessible(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationImpl).ElementFromIAccessibleBuildCache(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIUIAutomation2_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation2_59(self: COpaquePointer?, a0: Int): Int = method(self, 59).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomation2_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation2_61(self: COpaquePointer?, a0: UInt): Int = method(self, 61).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUIAutomation2_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation2_63(self: COpaquePointer?, a0: UInt): Int = method(self, 63).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IUIAutomation2(ptr: COpaquePointer) : IUIAutomation(ptr) {
    fun get_AutoSetFocus(autoSetFocus: CPointer<*>?): Int = checkHresult(abiIUIAutomation2_58(ptr, autoSetFocus))
    fun get_AutoSetFocus(autoSetFocus: CValuesRef<*>?): Int = memScoped { get_AutoSetFocus(autoSetFocus?.getPointer(this)) }
    fun put_AutoSetFocus(autoSetFocus: Int): Int = checkHresult(abiIUIAutomation2_59(ptr, autoSetFocus))
    fun get_ConnectionTimeout(timeout: CPointer<*>?): Int = checkHresult(abiIUIAutomation2_60(ptr, timeout))
    fun get_ConnectionTimeout(timeout: CValuesRef<*>?): Int = memScoped { get_ConnectionTimeout(timeout?.getPointer(this)) }
    fun put_ConnectionTimeout(timeout: UInt): Int = checkHresult(abiIUIAutomation2_61(ptr, timeout))
    fun get_TransactionTimeout(timeout: CPointer<*>?): Int = checkHresult(abiIUIAutomation2_62(ptr, timeout))
    fun get_TransactionTimeout(timeout: CValuesRef<*>?): Int = memScoped { get_TransactionTimeout(timeout?.getPointer(this)) }
    fun put_TransactionTimeout(timeout: UInt): Int = checkHresult(abiIUIAutomation2_63(ptr, timeout))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34723affu, 0xc9du, 0x49d0u, 0x98967ab52df8cd8auL)
    }
}

interface IUIAutomation2Impl : IUIAutomationImpl {
    fun get_AutoSetFocus(autoSetFocus: COpaquePointer?): Int
    fun put_AutoSetFocus(autoSetFocus: Int): Int
    fun get_ConnectionTimeout(timeout: COpaquePointer?): Int
    fun put_ConnectionTimeout(timeout: UInt): Int
    fun get_TransactionTimeout(timeout: COpaquePointer?): Int
    fun put_TransactionTimeout(timeout: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34723affu, 0xc9du, 0x49d0u, 0x98967ab52df8cd8auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x34723affu, 0xc9du, 0x49d0u, 0x98967ab52df8cd8auL), guidOf(0x30cbe57du, 0xd9d0u, 0x452au, 0xab137ac5ac4825eeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).CompareElements(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).CompareRuntimeIds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).GetRootElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).ElementFromHandle(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).GetFocusedElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).GetRootElementBuildCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).ElementFromHandleBuildCache(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).GetFocusedElementBuildCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).CreateTreeWalker(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).get_ControlViewWalker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).get_ContentViewWalker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).get_RawViewWalker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).get_RawViewCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).get_ControlViewCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).get_ContentViewCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).CreateCacheRequest(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).CreateTrueCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).CreateFalseCondition(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).CreateAndCondition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).CreateAndConditionFromArray(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).CreateAndConditionFromNativeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).CreateOrCondition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).CreateOrConditionFromArray(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).CreateOrConditionFromNativeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).CreateNotCondition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).AddAutomationEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).RemoveAutomationEventHandler(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int -> implemented(self) { (it as IUIAutomation2Impl).AddPropertyChangedEventHandlerNativeArray(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).AddPropertyChangedEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).RemovePropertyChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).AddStructureChangedEventHandler(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).RemoveStructureChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).AddFocusChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).RemoveFocusChangedEventHandler(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).RemoveAllEventHandlers() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).IntNativeArrayToSafeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).IntSafeArrayToNativeArray(a0, a1, a2) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).SafeArrayToRectNativeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).CreateProxyFactoryEntry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).get_ProxyFactoryMapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).GetPropertyProgrammaticName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).GetPatternProgrammaticName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).PollForPotentialSupportedPatterns(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).PollForPotentialSupportedProperties(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).get_ReservedNotSupportedValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).get_ReservedMixedAttributeValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).ElementFromIAccessible(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).ElementFromIAccessibleBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).get_AutoSetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomation2Impl).put_AutoSetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).get_ConnectionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUIAutomation2Impl).put_ConnectionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation2Impl).get_TransactionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUIAutomation2Impl).put_TransactionTimeout(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomation3_64(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), address(a4))

private fun abiIUIAutomation3_65(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUIAutomation3(ptr: COpaquePointer) : IUIAutomation2(ptr) {
    fun AddTextEditTextChangedEventHandler(element: CPointer<*>?, scope: Int, textEditChangeType: Int, cacheRequest: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomation3_64(ptr, element, scope, textEditChangeType, cacheRequest, handler0))
    fun AddTextEditTextChangedEventHandler(element: CValuesRef<*>?, scope: Int, textEditChangeType: Int, cacheRequest: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { AddTextEditTextChangedEventHandler(element?.getPointer(this), scope, textEditChangeType, cacheRequest?.getPointer(this), handler0?.getPointer(this)) }
    fun RemoveTextEditTextChangedEventHandler(element: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomation3_65(ptr, element, handler0))
    fun RemoveTextEditTextChangedEventHandler(element: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { RemoveTextEditTextChangedEventHandler(element?.getPointer(this), handler0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73d768dau, 0x9b51u, 0x4b89u, 0x936ec209290973e7uL)
    }
}

interface IUIAutomation3Impl : IUIAutomation2Impl {
    fun AddTextEditTextChangedEventHandler(element: COpaquePointer?, scope: Int, textEditChangeType: Int, cacheRequest: COpaquePointer?, handler0: COpaquePointer?): Int
    fun RemoveTextEditTextChangedEventHandler(element: COpaquePointer?, handler0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73d768dau, 0x9b51u, 0x4b89u, 0x936ec209290973e7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x73d768dau, 0x9b51u, 0x4b89u, 0x936ec209290973e7uL), guidOf(0x34723affu, 0xc9du, 0x49d0u, 0x98967ab52df8cd8auL), guidOf(0x30cbe57du, 0xd9d0u, 0x452au, 0xab137ac5ac4825eeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).CompareElements(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).CompareRuntimeIds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).GetRootElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).ElementFromHandle(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).GetFocusedElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).GetRootElementBuildCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).ElementFromHandleBuildCache(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).GetFocusedElementBuildCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).CreateTreeWalker(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).get_ControlViewWalker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).get_ContentViewWalker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).get_RawViewWalker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).get_RawViewCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).get_ControlViewCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).get_ContentViewCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).CreateCacheRequest(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).CreateTrueCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).CreateFalseCondition(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).CreateAndCondition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).CreateAndConditionFromArray(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).CreateAndConditionFromNativeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).CreateOrCondition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).CreateOrConditionFromArray(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).CreateOrConditionFromNativeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).CreateNotCondition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).AddAutomationEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).RemoveAutomationEventHandler(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int -> implemented(self) { (it as IUIAutomation3Impl).AddPropertyChangedEventHandlerNativeArray(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).AddPropertyChangedEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).RemovePropertyChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).AddStructureChangedEventHandler(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).RemoveStructureChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).AddFocusChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).RemoveFocusChangedEventHandler(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).RemoveAllEventHandlers() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).IntNativeArrayToSafeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).IntSafeArrayToNativeArray(a0, a1, a2) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).SafeArrayToRectNativeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).CreateProxyFactoryEntry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).get_ProxyFactoryMapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).GetPropertyProgrammaticName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).GetPatternProgrammaticName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).PollForPotentialSupportedPatterns(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).PollForPotentialSupportedProperties(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).get_ReservedNotSupportedValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).get_ReservedMixedAttributeValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).ElementFromIAccessible(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).ElementFromIAccessibleBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).get_AutoSetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomation3Impl).put_AutoSetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).get_ConnectionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUIAutomation3Impl).put_ConnectionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).get_TransactionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUIAutomation3Impl).put_TransactionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).AddTextEditTextChangedEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation3Impl).RemoveTextEditTextChangedEventHandler(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIAutomation4_66(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, address(a4), address(a5))

private fun abiIUIAutomation4_67(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUIAutomation4(ptr: COpaquePointer) : IUIAutomation3(ptr) {
    fun AddChangesEventHandler(element: CPointer<*>?, scope: Int, changeTypes: CPointer<*>?, changesCount: Int, pCacheRequest: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomation4_66(ptr, element, scope, changeTypes, changesCount, pCacheRequest, handler0))
    fun AddChangesEventHandler(element: CValuesRef<*>?, scope: Int, changeTypes: CValuesRef<*>?, changesCount: Int, pCacheRequest: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { AddChangesEventHandler(element?.getPointer(this), scope, changeTypes?.getPointer(this), changesCount, pCacheRequest?.getPointer(this), handler0?.getPointer(this)) }
    fun RemoveChangesEventHandler(element: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomation4_67(ptr, element, handler0))
    fun RemoveChangesEventHandler(element: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { RemoveChangesEventHandler(element?.getPointer(this), handler0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1189c02au, 0x5f8u, 0x4319u, 0x8e21e817e3db2860uL)
    }
}

interface IUIAutomation4Impl : IUIAutomation3Impl {
    fun AddChangesEventHandler(element: COpaquePointer?, scope: Int, changeTypes: COpaquePointer?, changesCount: Int, pCacheRequest: COpaquePointer?, handler0: COpaquePointer?): Int
    fun RemoveChangesEventHandler(element: COpaquePointer?, handler0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1189c02au, 0x5f8u, 0x4319u, 0x8e21e817e3db2860uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1189c02au, 0x5f8u, 0x4319u, 0x8e21e817e3db2860uL), guidOf(0x73d768dau, 0x9b51u, 0x4b89u, 0x936ec209290973e7uL), guidOf(0x34723affu, 0xc9du, 0x49d0u, 0x98967ab52df8cd8auL), guidOf(0x30cbe57du, 0xd9d0u, 0x452au, 0xab137ac5ac4825eeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).CompareElements(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).CompareRuntimeIds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).GetRootElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).ElementFromHandle(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).GetFocusedElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).GetRootElementBuildCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).ElementFromHandleBuildCache(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).GetFocusedElementBuildCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).CreateTreeWalker(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).get_ControlViewWalker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).get_ContentViewWalker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).get_RawViewWalker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).get_RawViewCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).get_ControlViewCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).get_ContentViewCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).CreateCacheRequest(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).CreateTrueCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).CreateFalseCondition(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).CreateAndCondition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).CreateAndConditionFromArray(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).CreateAndConditionFromNativeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).CreateOrCondition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).CreateOrConditionFromArray(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).CreateOrConditionFromNativeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).CreateNotCondition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).AddAutomationEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).RemoveAutomationEventHandler(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int -> implemented(self) { (it as IUIAutomation4Impl).AddPropertyChangedEventHandlerNativeArray(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).AddPropertyChangedEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).RemovePropertyChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).AddStructureChangedEventHandler(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).RemoveStructureChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).AddFocusChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).RemoveFocusChangedEventHandler(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).RemoveAllEventHandlers() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).IntNativeArrayToSafeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).IntSafeArrayToNativeArray(a0, a1, a2) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).SafeArrayToRectNativeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).CreateProxyFactoryEntry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).get_ProxyFactoryMapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).GetPropertyProgrammaticName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).GetPatternProgrammaticName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).PollForPotentialSupportedPatterns(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).PollForPotentialSupportedProperties(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).get_ReservedNotSupportedValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).get_ReservedMixedAttributeValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).ElementFromIAccessible(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).ElementFromIAccessibleBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).get_AutoSetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomation4Impl).put_AutoSetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).get_ConnectionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUIAutomation4Impl).put_ConnectionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).get_TransactionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUIAutomation4Impl).put_TransactionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).AddTextEditTextChangedEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).RemoveTextEditTextChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).AddChangesEventHandler(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation4Impl).RemoveChangesEventHandler(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIAutomation5_68(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIUIAutomation5_69(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUIAutomation5(ptr: COpaquePointer) : IUIAutomation4(ptr) {
    fun AddNotificationEventHandler(element: CPointer<*>?, scope: Int, cacheRequest: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomation5_68(ptr, element, scope, cacheRequest, handler0))
    fun AddNotificationEventHandler(element: CValuesRef<*>?, scope: Int, cacheRequest: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { AddNotificationEventHandler(element?.getPointer(this), scope, cacheRequest?.getPointer(this), handler0?.getPointer(this)) }
    fun RemoveNotificationEventHandler(element: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomation5_69(ptr, element, handler0))
    fun RemoveNotificationEventHandler(element: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { RemoveNotificationEventHandler(element?.getPointer(this), handler0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25f700c8u, 0xd816u, 0x4057u, 0xa9dc3cbdee77e256uL)
    }
}

interface IUIAutomation5Impl : IUIAutomation4Impl {
    fun AddNotificationEventHandler(element: COpaquePointer?, scope: Int, cacheRequest: COpaquePointer?, handler0: COpaquePointer?): Int
    fun RemoveNotificationEventHandler(element: COpaquePointer?, handler0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25f700c8u, 0xd816u, 0x4057u, 0xa9dc3cbdee77e256uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x25f700c8u, 0xd816u, 0x4057u, 0xa9dc3cbdee77e256uL), guidOf(0x1189c02au, 0x5f8u, 0x4319u, 0x8e21e817e3db2860uL), guidOf(0x73d768dau, 0x9b51u, 0x4b89u, 0x936ec209290973e7uL), guidOf(0x34723affu, 0xc9du, 0x49d0u, 0x98967ab52df8cd8auL), guidOf(0x30cbe57du, 0xd9d0u, 0x452au, 0xab137ac5ac4825eeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).CompareElements(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).CompareRuntimeIds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).GetRootElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).ElementFromHandle(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).GetFocusedElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).GetRootElementBuildCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).ElementFromHandleBuildCache(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).GetFocusedElementBuildCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).CreateTreeWalker(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).get_ControlViewWalker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).get_ContentViewWalker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).get_RawViewWalker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).get_RawViewCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).get_ControlViewCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).get_ContentViewCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).CreateCacheRequest(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).CreateTrueCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).CreateFalseCondition(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).CreateAndCondition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).CreateAndConditionFromArray(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).CreateAndConditionFromNativeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).CreateOrCondition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).CreateOrConditionFromArray(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).CreateOrConditionFromNativeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).CreateNotCondition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).AddAutomationEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).RemoveAutomationEventHandler(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int -> implemented(self) { (it as IUIAutomation5Impl).AddPropertyChangedEventHandlerNativeArray(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).AddPropertyChangedEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).RemovePropertyChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).AddStructureChangedEventHandler(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).RemoveStructureChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).AddFocusChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).RemoveFocusChangedEventHandler(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).RemoveAllEventHandlers() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).IntNativeArrayToSafeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).IntSafeArrayToNativeArray(a0, a1, a2) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).SafeArrayToRectNativeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).CreateProxyFactoryEntry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).get_ProxyFactoryMapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).GetPropertyProgrammaticName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).GetPatternProgrammaticName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).PollForPotentialSupportedPatterns(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).PollForPotentialSupportedProperties(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).get_ReservedNotSupportedValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).get_ReservedMixedAttributeValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).ElementFromIAccessible(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).ElementFromIAccessibleBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).get_AutoSetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomation5Impl).put_AutoSetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).get_ConnectionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUIAutomation5Impl).put_ConnectionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).get_TransactionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUIAutomation5Impl).put_TransactionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).AddTextEditTextChangedEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).RemoveTextEditTextChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).AddChangesEventHandler(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).RemoveChangesEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).AddNotificationEventHandler(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation5Impl).RemoveNotificationEventHandler(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIAutomation6_70(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 70).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation6_71(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomation6_72(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 72).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomation6_73(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 73).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation6_74(self: COpaquePointer?, a0: Int): Int = method(self, 74).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomation6_75(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 75).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomation6_76(self: COpaquePointer?, a0: Int): Int = method(self, 76).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomation6_77(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIUIAutomation6_78(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 78).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUIAutomation6(ptr: COpaquePointer) : IUIAutomation5(ptr) {
    fun CreateEventHandlerGroup(handlerGroup: CPointer<*>?): Int = checkHresult(abiIUIAutomation6_70(ptr, handlerGroup))
    fun CreateEventHandlerGroup(handlerGroup: CValuesRef<*>?): Int = memScoped { CreateEventHandlerGroup(handlerGroup?.getPointer(this)) }
    fun AddEventHandlerGroup(element: CPointer<*>?, handlerGroup: CPointer<*>?): Int = checkHresult(abiIUIAutomation6_71(ptr, element, handlerGroup))
    fun AddEventHandlerGroup(element: CValuesRef<*>?, handlerGroup: CValuesRef<*>?): Int = memScoped { AddEventHandlerGroup(element?.getPointer(this), handlerGroup?.getPointer(this)) }
    fun RemoveEventHandlerGroup(element: CPointer<*>?, handlerGroup: CPointer<*>?): Int = checkHresult(abiIUIAutomation6_72(ptr, element, handlerGroup))
    fun RemoveEventHandlerGroup(element: CValuesRef<*>?, handlerGroup: CValuesRef<*>?): Int = memScoped { RemoveEventHandlerGroup(element?.getPointer(this), handlerGroup?.getPointer(this)) }
    fun get_ConnectionRecoveryBehavior(connectionRecoveryBehaviorOptions: CPointer<*>?): Int = checkHresult(abiIUIAutomation6_73(ptr, connectionRecoveryBehaviorOptions))
    fun get_ConnectionRecoveryBehavior(connectionRecoveryBehaviorOptions: CValuesRef<*>?): Int = memScoped { get_ConnectionRecoveryBehavior(connectionRecoveryBehaviorOptions?.getPointer(this)) }
    fun put_ConnectionRecoveryBehavior(connectionRecoveryBehaviorOptions: Int): Int = checkHresult(abiIUIAutomation6_74(ptr, connectionRecoveryBehaviorOptions))
    fun get_CoalesceEvents(coalesceEventsOptions: CPointer<*>?): Int = checkHresult(abiIUIAutomation6_75(ptr, coalesceEventsOptions))
    fun get_CoalesceEvents(coalesceEventsOptions: CValuesRef<*>?): Int = memScoped { get_CoalesceEvents(coalesceEventsOptions?.getPointer(this)) }
    fun put_CoalesceEvents(coalesceEventsOptions: Int): Int = checkHresult(abiIUIAutomation6_76(ptr, coalesceEventsOptions))
    fun AddActiveTextPositionChangedEventHandler(element: CPointer<*>?, scope: Int, cacheRequest: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomation6_77(ptr, element, scope, cacheRequest, handler0))
    fun AddActiveTextPositionChangedEventHandler(element: CValuesRef<*>?, scope: Int, cacheRequest: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { AddActiveTextPositionChangedEventHandler(element?.getPointer(this), scope, cacheRequest?.getPointer(this), handler0?.getPointer(this)) }
    fun RemoveActiveTextPositionChangedEventHandler(element: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomation6_78(ptr, element, handler0))
    fun RemoveActiveTextPositionChangedEventHandler(element: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { RemoveActiveTextPositionChangedEventHandler(element?.getPointer(this), handler0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaae072dau, 0x29e3u, 0x413du, 0x87a7192dbf81ed10uL)
    }
}

interface IUIAutomation6Impl : IUIAutomation5Impl {
    fun CreateEventHandlerGroup(handlerGroup: COpaquePointer?): Int
    fun AddEventHandlerGroup(element: COpaquePointer?, handlerGroup: COpaquePointer?): Int
    fun RemoveEventHandlerGroup(element: COpaquePointer?, handlerGroup: COpaquePointer?): Int
    fun get_ConnectionRecoveryBehavior(connectionRecoveryBehaviorOptions: COpaquePointer?): Int
    fun put_ConnectionRecoveryBehavior(connectionRecoveryBehaviorOptions: Int): Int
    fun get_CoalesceEvents(coalesceEventsOptions: COpaquePointer?): Int
    fun put_CoalesceEvents(coalesceEventsOptions: Int): Int
    fun AddActiveTextPositionChangedEventHandler(element: COpaquePointer?, scope: Int, cacheRequest: COpaquePointer?, handler0: COpaquePointer?): Int
    fun RemoveActiveTextPositionChangedEventHandler(element: COpaquePointer?, handler0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaae072dau, 0x29e3u, 0x413du, 0x87a7192dbf81ed10uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaae072dau, 0x29e3u, 0x413du, 0x87a7192dbf81ed10uL), guidOf(0x25f700c8u, 0xd816u, 0x4057u, 0xa9dc3cbdee77e256uL), guidOf(0x1189c02au, 0x5f8u, 0x4319u, 0x8e21e817e3db2860uL), guidOf(0x73d768dau, 0x9b51u, 0x4b89u, 0x936ec209290973e7uL), guidOf(0x34723affu, 0xc9du, 0x49d0u, 0x98967ab52df8cd8auL), guidOf(0x30cbe57du, 0xd9d0u, 0x452au, 0xab137ac5ac4825eeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).CompareElements(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).CompareRuntimeIds(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).GetRootElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).ElementFromHandle(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).GetFocusedElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).GetRootElementBuildCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).ElementFromHandleBuildCache(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).GetFocusedElementBuildCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).CreateTreeWalker(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).get_ControlViewWalker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).get_ContentViewWalker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).get_RawViewWalker(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).get_RawViewCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).get_ControlViewCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).get_ContentViewCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).CreateCacheRequest(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).CreateTrueCondition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).CreateFalseCondition(a0) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).CreateAndCondition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).CreateAndConditionFromArray(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).CreateAndConditionFromNativeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).CreateOrCondition(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).CreateOrConditionFromArray(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).CreateOrConditionFromNativeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).CreateNotCondition(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).AddAutomationEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).RemoveAutomationEventHandler(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: Int -> implemented(self) { (it as IUIAutomation6Impl).AddPropertyChangedEventHandlerNativeArray(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).AddPropertyChangedEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).RemovePropertyChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).AddStructureChangedEventHandler(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).RemoveStructureChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).AddFocusChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).RemoveFocusChangedEventHandler(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).RemoveAllEventHandlers() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).IntNativeArrayToSafeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).IntSafeArrayToNativeArray(a0, a1, a2) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).SafeArrayToRectNativeArray(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).CreateProxyFactoryEntry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).get_ProxyFactoryMapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).GetPropertyProgrammaticName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).GetPatternProgrammaticName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).PollForPotentialSupportedPatterns(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).PollForPotentialSupportedProperties(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).get_ReservedNotSupportedValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).get_ReservedMixedAttributeValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).ElementFromIAccessible(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).ElementFromIAccessibleBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).get_AutoSetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomation6Impl).put_AutoSetFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).get_ConnectionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUIAutomation6Impl).put_ConnectionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).get_TransactionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUIAutomation6Impl).put_TransactionTimeout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).AddTextEditTextChangedEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).RemoveTextEditTextChangedEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).AddChangesEventHandler(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).RemoveChangesEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).AddNotificationEventHandler(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).RemoveNotificationEventHandler(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).CreateEventHandlerGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).AddEventHandlerGroup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).RemoveEventHandlerGroup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).get_ConnectionRecoveryBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomation6Impl).put_ConnectionRecoveryBehavior(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).get_CoalesceEvents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomation6Impl).put_CoalesceEvents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).AddActiveTextPositionChangedEventHandler(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomation6Impl).RemoveActiveTextPositionChangedEventHandler(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIAutomationActiveTextPositionChangedEventHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUIAutomationActiveTextPositionChangedEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HandleActiveTextPositionChangedEvent(sender: CPointer<*>?, range: CPointer<*>?): Int = checkHresult(abiIUIAutomationActiveTextPositionChangedEventHandler_3(ptr, sender, range))
    fun HandleActiveTextPositionChangedEvent(sender: CValuesRef<*>?, range: CValuesRef<*>?): Int = memScoped { HandleActiveTextPositionChangedEvent(sender?.getPointer(this), range?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf97933b0u, 0x8daeu, 0x4496u, 0x89975ba015fe0d82uL)
    }
}

interface IUIAutomationActiveTextPositionChangedEventHandlerImpl {
    fun HandleActiveTextPositionChangedEvent(sender: COpaquePointer?, range: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf97933b0u, 0x8daeu, 0x4496u, 0x89975ba015fe0d82uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf97933b0u, 0x8daeu, 0x4496u, 0x89975ba015fe0d82uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationActiveTextPositionChangedEventHandlerImpl).HandleActiveTextPositionChangedEvent(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIAutomationAndCondition_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationAndCondition_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationAndCondition_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationAndCondition(ptr: COpaquePointer) : IUIAutomationCondition(ptr) {
    fun get_ChildCount(childCount: CPointer<*>?): Int = checkHresult(abiIUIAutomationAndCondition_3(ptr, childCount))
    fun get_ChildCount(childCount: CValuesRef<*>?): Int = memScoped { get_ChildCount(childCount?.getPointer(this)) }
    fun GetChildrenAsNativeArray(childArray: CPointer<*>?, childArrayCount: CPointer<*>?): Int = checkHresult(abiIUIAutomationAndCondition_4(ptr, childArray, childArrayCount))
    fun GetChildrenAsNativeArray(childArray: CValuesRef<*>?, childArrayCount: CValuesRef<*>?): Int = memScoped { GetChildrenAsNativeArray(childArray?.getPointer(this), childArrayCount?.getPointer(this)) }
    fun GetChildren(childArray: CPointer<*>?): Int = checkHresult(abiIUIAutomationAndCondition_5(ptr, childArray))
    fun GetChildren(childArray: CValuesRef<*>?): Int = memScoped { GetChildren(childArray?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7d0af36u, 0xb912u, 0x45feu, 0x9855091ddc174aecuL)
    }
}

interface IUIAutomationAndConditionImpl : IUIAutomationConditionImpl {
    fun get_ChildCount(childCount: COpaquePointer?): Int
    fun GetChildrenAsNativeArray(childArray: COpaquePointer?, childArrayCount: COpaquePointer?): Int
    fun GetChildren(childArray: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7d0af36u, 0xb912u, 0x45feu, 0x9855091ddc174aecuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa7d0af36u, 0xb912u, 0x45feu, 0x9855091ddc174aecuL), guidOf(0x352ffba8u, 0x973u, 0x437cu, 0xa61ff64cafd81df9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationAndConditionImpl).get_ChildCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationAndConditionImpl).GetChildrenAsNativeArray(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationAndConditionImpl).GetChildren(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationAnnotationPattern_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationAnnotationPattern_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationAnnotationPattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationAnnotationPattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationAnnotationPattern_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationAnnotationPattern_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationAnnotationPattern_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationAnnotationPattern_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationAnnotationPattern_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationAnnotationPattern_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationAnnotationPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_CurrentAnnotationTypeId(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationAnnotationPattern_3(ptr, retVal))
    fun get_CurrentAnnotationTypeId(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentAnnotationTypeId(retVal?.getPointer(this)) }
    fun get_CurrentAnnotationTypeName(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationAnnotationPattern_4(ptr, retVal))
    fun get_CurrentAnnotationTypeName(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentAnnotationTypeName(retVal?.getPointer(this)) }
    fun get_CurrentAuthor(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationAnnotationPattern_5(ptr, retVal))
    fun get_CurrentAuthor(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentAuthor(retVal?.getPointer(this)) }
    fun get_CurrentDateTime(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationAnnotationPattern_6(ptr, retVal))
    fun get_CurrentDateTime(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentDateTime(retVal?.getPointer(this)) }
    fun get_CurrentTarget(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationAnnotationPattern_7(ptr, retVal))
    fun get_CurrentTarget(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentTarget(retVal?.getPointer(this)) }
    fun get_CachedAnnotationTypeId(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationAnnotationPattern_8(ptr, retVal))
    fun get_CachedAnnotationTypeId(retVal: CValuesRef<*>?): Int = memScoped { get_CachedAnnotationTypeId(retVal?.getPointer(this)) }
    fun get_CachedAnnotationTypeName(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationAnnotationPattern_9(ptr, retVal))
    fun get_CachedAnnotationTypeName(retVal: CValuesRef<*>?): Int = memScoped { get_CachedAnnotationTypeName(retVal?.getPointer(this)) }
    fun get_CachedAuthor(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationAnnotationPattern_10(ptr, retVal))
    fun get_CachedAuthor(retVal: CValuesRef<*>?): Int = memScoped { get_CachedAuthor(retVal?.getPointer(this)) }
    fun get_CachedDateTime(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationAnnotationPattern_11(ptr, retVal))
    fun get_CachedDateTime(retVal: CValuesRef<*>?): Int = memScoped { get_CachedDateTime(retVal?.getPointer(this)) }
    fun get_CachedTarget(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationAnnotationPattern_12(ptr, retVal))
    fun get_CachedTarget(retVal: CValuesRef<*>?): Int = memScoped { get_CachedTarget(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a175b21u, 0x339eu, 0x41b1u, 0x8e8b623f6b681098uL)
    }
}

interface IUIAutomationAnnotationPatternImpl {
    fun get_CurrentAnnotationTypeId(retVal: COpaquePointer?): Int
    fun get_CurrentAnnotationTypeName(retVal: COpaquePointer?): Int
    fun get_CurrentAuthor(retVal: COpaquePointer?): Int
    fun get_CurrentDateTime(retVal: COpaquePointer?): Int
    fun get_CurrentTarget(retVal: COpaquePointer?): Int
    fun get_CachedAnnotationTypeId(retVal: COpaquePointer?): Int
    fun get_CachedAnnotationTypeName(retVal: COpaquePointer?): Int
    fun get_CachedAuthor(retVal: COpaquePointer?): Int
    fun get_CachedDateTime(retVal: COpaquePointer?): Int
    fun get_CachedTarget(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a175b21u, 0x339eu, 0x41b1u, 0x8e8b623f6b681098uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9a175b21u, 0x339eu, 0x41b1u, 0x8e8b623f6b681098uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationAnnotationPatternImpl).get_CurrentAnnotationTypeId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationAnnotationPatternImpl).get_CurrentAnnotationTypeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationAnnotationPatternImpl).get_CurrentAuthor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationAnnotationPatternImpl).get_CurrentDateTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationAnnotationPatternImpl).get_CurrentTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationAnnotationPatternImpl).get_CachedAnnotationTypeId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationAnnotationPatternImpl).get_CachedAnnotationTypeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationAnnotationPatternImpl).get_CachedAuthor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationAnnotationPatternImpl).get_CachedDateTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationAnnotationPatternImpl).get_CachedTarget(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationBoolCondition_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationBoolCondition(ptr: COpaquePointer) : IUIAutomationCondition(ptr) {
    fun get_BooleanValue(boolVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationBoolCondition_3(ptr, boolVal))
    fun get_BooleanValue(boolVal: CValuesRef<*>?): Int = memScoped { get_BooleanValue(boolVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b4e1f2eu, 0x75ebu, 0x4d0bu, 0x89525a69988e2307uL)
    }
}

interface IUIAutomationBoolConditionImpl : IUIAutomationConditionImpl {
    fun get_BooleanValue(boolVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b4e1f2eu, 0x75ebu, 0x4d0bu, 0x89525a69988e2307uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1b4e1f2eu, 0x75ebu, 0x4d0bu, 0x89525a69988e2307uL), guidOf(0x352ffba8u, 0x973u, 0x437cu, 0xa61ff64cafd81df9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationBoolConditionImpl).get_BooleanValue(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationCacheRequest_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomationCacheRequest_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomationCacheRequest_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationCacheRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationCacheRequest_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomationCacheRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationCacheRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationCacheRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationCacheRequest_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IUIAutomationCacheRequest(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddProperty(propertyId: Int): Int = checkHresult(abiIUIAutomationCacheRequest_3(ptr, propertyId))
    fun AddPattern(patternId: Int): Int = checkHresult(abiIUIAutomationCacheRequest_4(ptr, patternId))
    fun Clone(clonedRequest: CPointer<*>?): Int = checkHresult(abiIUIAutomationCacheRequest_5(ptr, clonedRequest))
    fun Clone(clonedRequest: CValuesRef<*>?): Int = memScoped { Clone(clonedRequest?.getPointer(this)) }
    fun get_TreeScope(scope: CPointer<*>?): Int = checkHresult(abiIUIAutomationCacheRequest_6(ptr, scope))
    fun get_TreeScope(scope: CValuesRef<*>?): Int = memScoped { get_TreeScope(scope?.getPointer(this)) }
    fun put_TreeScope(scope: Int): Int = checkHresult(abiIUIAutomationCacheRequest_7(ptr, scope))
    fun get_TreeFilter(filter: CPointer<*>?): Int = checkHresult(abiIUIAutomationCacheRequest_8(ptr, filter))
    fun get_TreeFilter(filter: CValuesRef<*>?): Int = memScoped { get_TreeFilter(filter?.getPointer(this)) }
    fun put_TreeFilter(filter: CPointer<*>?): Int = checkHresult(abiIUIAutomationCacheRequest_9(ptr, filter))
    fun put_TreeFilter(filter: CValuesRef<*>?): Int = memScoped { put_TreeFilter(filter?.getPointer(this)) }
    fun get_AutomationElementMode(mode: CPointer<*>?): Int = checkHresult(abiIUIAutomationCacheRequest_10(ptr, mode))
    fun get_AutomationElementMode(mode: CValuesRef<*>?): Int = memScoped { get_AutomationElementMode(mode?.getPointer(this)) }
    fun put_AutomationElementMode(mode: Int): Int = checkHresult(abiIUIAutomationCacheRequest_11(ptr, mode))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb32a92b5u, 0xbc25u, 0x4078u, 0x9c08d7ee95c48e03uL)
    }
}

interface IUIAutomationCacheRequestImpl {
    fun AddProperty(propertyId: Int): Int
    fun AddPattern(patternId: Int): Int
    fun Clone(clonedRequest: COpaquePointer?): Int
    fun get_TreeScope(scope: COpaquePointer?): Int
    fun put_TreeScope(scope: Int): Int
    fun get_TreeFilter(filter: COpaquePointer?): Int
    fun put_TreeFilter(filter: COpaquePointer?): Int
    fun get_AutomationElementMode(mode: COpaquePointer?): Int
    fun put_AutomationElementMode(mode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb32a92b5u, 0xbc25u, 0x4078u, 0x9c08d7ee95c48e03uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb32a92b5u, 0xbc25u, 0x4078u, 0x9c08d7ee95c48e03uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationCacheRequestImpl).AddProperty(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationCacheRequestImpl).AddPattern(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationCacheRequestImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationCacheRequestImpl).get_TreeScope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationCacheRequestImpl).put_TreeScope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationCacheRequestImpl).get_TreeFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationCacheRequestImpl).put_TreeFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationCacheRequestImpl).get_AutomationElementMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationCacheRequestImpl).put_AutomationElementMode(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationChangesEventHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class IUIAutomationChangesEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HandleChangesEvent(sender: CPointer<*>?, uiaChanges: CPointer<*>?, changesCount: Int): Int = checkHresult(abiIUIAutomationChangesEventHandler_3(ptr, sender, uiaChanges, changesCount))
    fun HandleChangesEvent(sender: CValuesRef<*>?, uiaChanges: CValuesRef<*>?, changesCount: Int): Int = memScoped { HandleChangesEvent(sender?.getPointer(this), uiaChanges?.getPointer(this), changesCount) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x58edca55u, 0x2c3eu, 0x4980u, 0xb1b956c17f27a2a0uL)
    }
}

interface IUIAutomationChangesEventHandlerImpl {
    fun HandleChangesEvent(sender: COpaquePointer?, uiaChanges: COpaquePointer?, changesCount: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x58edca55u, 0x2c3eu, 0x4980u, 0xb1b956c17f27a2a0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x58edca55u, 0x2c3eu, 0x4980u, 0xb1b956c17f27a2a0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IUIAutomationChangesEventHandlerImpl).HandleChangesEvent(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUIAutomationClientConnectionCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationClientConnectionCallback_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationClientConnectionCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnConnected(clientInfo: CPointer<*>?): Int = checkHresult(abiIUIAutomationClientConnectionCallback_3(ptr, clientInfo))
    fun OnConnected(clientInfo: CValuesRef<*>?): Int = memScoped { OnConnected(clientInfo?.getPointer(this)) }
    fun OnDisconnected(clientInfo: CPointer<*>?): Int = checkHresult(abiIUIAutomationClientConnectionCallback_4(ptr, clientInfo))
    fun OnDisconnected(clientInfo: CValuesRef<*>?): Int = memScoped { OnDisconnected(clientInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b8e8f2au, 0x9c7du, 0x4f3eu, 0xa1b28d6e9f4c0a1buL)
    }
}

interface IUIAutomationClientConnectionCallbackImpl {
    fun OnConnected(clientInfo: COpaquePointer?): Int
    fun OnDisconnected(clientInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b8e8f2au, 0x9c7du, 0x4f3eu, 0xa1b28d6e9f4c0a1buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5b8e8f2au, 0x9c7du, 0x4f3eu, 0xa1b28d6e9f4c0a1buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationClientConnectionCallbackImpl).OnConnected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationClientConnectionCallbackImpl).OnDisconnected(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationClientInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationClientInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationClientInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_ProcessId(processId: CPointer<*>?): Int = checkHresult(abiIUIAutomationClientInfo_3(ptr, processId))
    fun get_ProcessId(processId: CValuesRef<*>?): Int = memScoped { get_ProcessId(processId?.getPointer(this)) }
    fun get_ProcessName(processName: CPointer<*>?): Int = checkHresult(abiIUIAutomationClientInfo_4(ptr, processName))
    fun get_ProcessName(processName: CValuesRef<*>?): Int = memScoped { get_ProcessName(processName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2e8a3f1u, 0x4c5du, 0x4e7au, 0x8f6b3d2e1c9a0b8fuL)
    }
}

interface IUIAutomationClientInfoImpl {
    fun get_ProcessId(processId: COpaquePointer?): Int
    fun get_ProcessName(processName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2e8a3f1u, 0x4c5du, 0x4e7au, 0x8f6b3d2e1c9a0b8fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb2e8a3f1u, 0x4c5du, 0x4e7au, 0x8f6b3d2e1c9a0b8fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationClientInfoImpl).get_ProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationClientInfoImpl).get_ProcessName(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationClientInfoSource_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationClientInfoSource_4(self: COpaquePointer?, a0: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIUIAutomationClientInfoSource_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationClientInfoSource(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterClientConnectionCallback(callback: CPointer<*>?, handle: CPointer<*>?): Int = checkHresult(abiIUIAutomationClientInfoSource_3(ptr, callback, handle))
    fun RegisterClientConnectionCallback(callback: CValuesRef<*>?, handle: CValuesRef<*>?): Int = memScoped { RegisterClientConnectionCallback(callback?.getPointer(this), handle?.getPointer(this)) }
    fun UnregisterClientConnectionCallback(handle: ULong): Int = checkHresult(abiIUIAutomationClientInfoSource_4(ptr, handle))
    fun GetConnectedClients(clients: CPointer<*>?): Int = checkHresult(abiIUIAutomationClientInfoSource_5(ptr, clients))
    fun GetConnectedClients(clients: CValuesRef<*>?): Int = memScoped { GetConnectedClients(clients?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4b8a2e1u, 0x9c3du, 0x4a7eu, 0x8f6b2d5e4c1a9b8fuL)
    }
}

interface IUIAutomationClientInfoSourceImpl {
    fun RegisterClientConnectionCallback(callback: COpaquePointer?, handle: COpaquePointer?): Int
    fun UnregisterClientConnectionCallback(handle: ULong): Int
    fun GetConnectedClients(clients: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4b8a2e1u, 0x9c3du, 0x4a7eu, 0x8f6b2d5e4c1a9b8fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf4b8a2e1u, 0x9c3du, 0x4a7eu, 0x8f6b2d5e4c1a9b8fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationClientInfoSourceImpl).RegisterClientConnectionCallback(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as IUIAutomationClientInfoSourceImpl).UnregisterClientConnectionCallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationClientInfoSourceImpl).GetConnectedClients(a0) } },
            ))
        }
    }
}

open class IUIAutomationCondition(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x352ffba8u, 0x973u, 0x437cu, 0xa61ff64cafd81df9uL)
    }
}

interface IUIAutomationConditionImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x352ffba8u, 0x973u, 0x437cu, 0xa61ff64cafd81df9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x352ffba8u, 0x973u, 0x437cu, 0xa61ff64cafd81df9uL)), listOf(
            ))
        }
    }
}

private fun abiIUIAutomationCustomNavigationPattern_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IUIAutomationCustomNavigationPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Navigate(direction: Int, pRetVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationCustomNavigationPattern_3(ptr, direction, pRetVal))
    fun Navigate(direction: Int, pRetVal: CValuesRef<*>?): Int = memScoped { Navigate(direction, pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ea217au, 0x1766u, 0x47edu, 0xa6ccacf492854b1fuL)
    }
}

interface IUIAutomationCustomNavigationPatternImpl {
    fun Navigate(direction: Int, pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ea217au, 0x1766u, 0x47edu, 0xa6ccacf492854b1fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1ea217au, 0x1766u, 0x47edu, 0xa6ccacf492854b1fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationCustomNavigationPatternImpl).Navigate(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIAutomationDockPattern_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomationDockPattern_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationDockPattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationDockPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetDockPosition(dockPos: Int): Int = checkHresult(abiIUIAutomationDockPattern_3(ptr, dockPos))
    fun get_CurrentDockPosition(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationDockPattern_4(ptr, retVal))
    fun get_CurrentDockPosition(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentDockPosition(retVal?.getPointer(this)) }
    fun get_CachedDockPosition(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationDockPattern_5(ptr, retVal))
    fun get_CachedDockPosition(retVal: CValuesRef<*>?): Int = memScoped { get_CachedDockPosition(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfde5ef97u, 0x1464u, 0x48f6u, 0x90bf43d0948e86ecuL)
    }
}

interface IUIAutomationDockPatternImpl {
    fun SetDockPosition(dockPos: Int): Int
    fun get_CurrentDockPosition(retVal: COpaquePointer?): Int
    fun get_CachedDockPosition(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfde5ef97u, 0x1464u, 0x48f6u, 0x90bf43d0948e86ecuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfde5ef97u, 0x1464u, 0x48f6u, 0x90bf43d0948e86ecuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationDockPatternImpl).SetDockPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationDockPatternImpl).get_CurrentDockPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationDockPatternImpl).get_CachedDockPosition(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationDragPattern_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationDragPattern_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationDragPattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationDragPattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationDragPattern_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationDragPattern_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationDragPattern_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationDragPattern_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationDragPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_CurrentIsGrabbed(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationDragPattern_3(ptr, retVal))
    fun get_CurrentIsGrabbed(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentIsGrabbed(retVal?.getPointer(this)) }
    fun get_CachedIsGrabbed(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationDragPattern_4(ptr, retVal))
    fun get_CachedIsGrabbed(retVal: CValuesRef<*>?): Int = memScoped { get_CachedIsGrabbed(retVal?.getPointer(this)) }
    fun get_CurrentDropEffect(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationDragPattern_5(ptr, retVal))
    fun get_CurrentDropEffect(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentDropEffect(retVal?.getPointer(this)) }
    fun get_CachedDropEffect(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationDragPattern_6(ptr, retVal))
    fun get_CachedDropEffect(retVal: CValuesRef<*>?): Int = memScoped { get_CachedDropEffect(retVal?.getPointer(this)) }
    fun get_CurrentDropEffects(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationDragPattern_7(ptr, retVal))
    fun get_CurrentDropEffects(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentDropEffects(retVal?.getPointer(this)) }
    fun get_CachedDropEffects(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationDragPattern_8(ptr, retVal))
    fun get_CachedDropEffects(retVal: CValuesRef<*>?): Int = memScoped { get_CachedDropEffects(retVal?.getPointer(this)) }
    fun GetCurrentGrabbedItems(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationDragPattern_9(ptr, retVal))
    fun GetCurrentGrabbedItems(retVal: CValuesRef<*>?): Int = memScoped { GetCurrentGrabbedItems(retVal?.getPointer(this)) }
    fun GetCachedGrabbedItems(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationDragPattern_10(ptr, retVal))
    fun GetCachedGrabbedItems(retVal: CValuesRef<*>?): Int = memScoped { GetCachedGrabbedItems(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dc7b570u, 0x1f54u, 0x4badu, 0xbcdad36a722fb7bduL)
    }
}

interface IUIAutomationDragPatternImpl {
    fun get_CurrentIsGrabbed(retVal: COpaquePointer?): Int
    fun get_CachedIsGrabbed(retVal: COpaquePointer?): Int
    fun get_CurrentDropEffect(retVal: COpaquePointer?): Int
    fun get_CachedDropEffect(retVal: COpaquePointer?): Int
    fun get_CurrentDropEffects(retVal: COpaquePointer?): Int
    fun get_CachedDropEffects(retVal: COpaquePointer?): Int
    fun GetCurrentGrabbedItems(retVal: COpaquePointer?): Int
    fun GetCachedGrabbedItems(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dc7b570u, 0x1f54u, 0x4badu, 0xbcdad36a722fb7bduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1dc7b570u, 0x1f54u, 0x4badu, 0xbcdad36a722fb7bduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationDragPatternImpl).get_CurrentIsGrabbed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationDragPatternImpl).get_CachedIsGrabbed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationDragPatternImpl).get_CurrentDropEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationDragPatternImpl).get_CachedDropEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationDragPatternImpl).get_CurrentDropEffects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationDragPatternImpl).get_CachedDropEffects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationDragPatternImpl).GetCurrentGrabbedItems(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationDragPatternImpl).GetCachedGrabbedItems(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationDropTargetPattern_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationDropTargetPattern_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationDropTargetPattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationDropTargetPattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationDropTargetPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_CurrentDropTargetEffect(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationDropTargetPattern_3(ptr, retVal))
    fun get_CurrentDropTargetEffect(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentDropTargetEffect(retVal?.getPointer(this)) }
    fun get_CachedDropTargetEffect(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationDropTargetPattern_4(ptr, retVal))
    fun get_CachedDropTargetEffect(retVal: CValuesRef<*>?): Int = memScoped { get_CachedDropTargetEffect(retVal?.getPointer(this)) }
    fun get_CurrentDropTargetEffects(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationDropTargetPattern_5(ptr, retVal))
    fun get_CurrentDropTargetEffects(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentDropTargetEffects(retVal?.getPointer(this)) }
    fun get_CachedDropTargetEffects(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationDropTargetPattern_6(ptr, retVal))
    fun get_CachedDropTargetEffects(retVal: CValuesRef<*>?): Int = memScoped { get_CachedDropTargetEffects(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69a095f7u, 0xeee4u, 0x430eu, 0xa46bfb73b1ae39a5uL)
    }
}

interface IUIAutomationDropTargetPatternImpl {
    fun get_CurrentDropTargetEffect(retVal: COpaquePointer?): Int
    fun get_CachedDropTargetEffect(retVal: COpaquePointer?): Int
    fun get_CurrentDropTargetEffects(retVal: COpaquePointer?): Int
    fun get_CachedDropTargetEffects(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69a095f7u, 0xeee4u, 0x430eu, 0xa46bfb73b1ae39a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x69a095f7u, 0xeee4u, 0x430eu, 0xa46bfb73b1ae39a5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationDropTargetPatternImpl).get_CurrentDropTargetEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationDropTargetPatternImpl).get_CachedDropTargetEffect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationDropTargetPatternImpl).get_CurrentDropTargetEffects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationDropTargetPatternImpl).get_CachedDropTargetEffects(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationElement_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAutomationElement_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIUIAutomationElement_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIUIAutomationElement_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIUIAutomationElement_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIUIAutomationElement_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationElement_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAutomationElement_11(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIUIAutomationElement_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAutomationElement_13(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIUIAutomationElement_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIUIAutomationElement_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIUIAutomationElement_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAutomationElement_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAutomationElement_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_61(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_63(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_64(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_65(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_66(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_67(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_68(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_69(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_70(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 70).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_71(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_72(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 72).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_73(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 73).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_74(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 74).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_75(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 75).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_76(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_77(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_78(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 78).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_79(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 79).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_80(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 80).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_81(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 81).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_82(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 82).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_83(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 83).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement_84(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 84).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUIAutomationElement(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetFocus(): Int = checkHresult(abiIUIAutomationElement_3(ptr))
    fun GetRuntimeId(runtimeId: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_4(ptr, runtimeId))
    fun GetRuntimeId(runtimeId: CValuesRef<*>?): Int = memScoped { GetRuntimeId(runtimeId?.getPointer(this)) }
    fun FindFirst(scope: Int, condition: CPointer<*>?, found: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_5(ptr, scope, condition, found))
    fun FindFirst(scope: Int, condition: CValuesRef<*>?, found: CValuesRef<*>?): Int = memScoped { FindFirst(scope, condition?.getPointer(this), found?.getPointer(this)) }
    fun FindAll(scope: Int, condition: CPointer<*>?, found: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_6(ptr, scope, condition, found))
    fun FindAll(scope: Int, condition: CValuesRef<*>?, found: CValuesRef<*>?): Int = memScoped { FindAll(scope, condition?.getPointer(this), found?.getPointer(this)) }
    fun FindFirstBuildCache(scope: Int, condition: CPointer<*>?, cacheRequest: CPointer<*>?, found: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_7(ptr, scope, condition, cacheRequest, found))
    fun FindFirstBuildCache(scope: Int, condition: CValuesRef<*>?, cacheRequest: CValuesRef<*>?, found: CValuesRef<*>?): Int = memScoped { FindFirstBuildCache(scope, condition?.getPointer(this), cacheRequest?.getPointer(this), found?.getPointer(this)) }
    fun FindAllBuildCache(scope: Int, condition: CPointer<*>?, cacheRequest: CPointer<*>?, found: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_8(ptr, scope, condition, cacheRequest, found))
    fun FindAllBuildCache(scope: Int, condition: CValuesRef<*>?, cacheRequest: CValuesRef<*>?, found: CValuesRef<*>?): Int = memScoped { FindAllBuildCache(scope, condition?.getPointer(this), cacheRequest?.getPointer(this), found?.getPointer(this)) }
    fun BuildUpdatedCache(cacheRequest: CPointer<*>?, updatedElement: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_9(ptr, cacheRequest, updatedElement))
    fun BuildUpdatedCache(cacheRequest: CValuesRef<*>?, updatedElement: CValuesRef<*>?): Int = memScoped { BuildUpdatedCache(cacheRequest?.getPointer(this), updatedElement?.getPointer(this)) }
    fun GetCurrentPropertyValue(propertyId: Int, retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_10(ptr, propertyId, retVal))
    fun GetCurrentPropertyValue(propertyId: Int, retVal: CValuesRef<*>?): Int = memScoped { GetCurrentPropertyValue(propertyId, retVal?.getPointer(this)) }
    fun GetCurrentPropertyValueEx(propertyId: Int, ignoreDefaultValue: Int, retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_11(ptr, propertyId, ignoreDefaultValue, retVal))
    fun GetCurrentPropertyValueEx(propertyId: Int, ignoreDefaultValue: Int, retVal: CValuesRef<*>?): Int = memScoped { GetCurrentPropertyValueEx(propertyId, ignoreDefaultValue, retVal?.getPointer(this)) }
    fun GetCachedPropertyValue(propertyId: Int, retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_12(ptr, propertyId, retVal))
    fun GetCachedPropertyValue(propertyId: Int, retVal: CValuesRef<*>?): Int = memScoped { GetCachedPropertyValue(propertyId, retVal?.getPointer(this)) }
    fun GetCachedPropertyValueEx(propertyId: Int, ignoreDefaultValue: Int, retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_13(ptr, propertyId, ignoreDefaultValue, retVal))
    fun GetCachedPropertyValueEx(propertyId: Int, ignoreDefaultValue: Int, retVal: CValuesRef<*>?): Int = memScoped { GetCachedPropertyValueEx(propertyId, ignoreDefaultValue, retVal?.getPointer(this)) }
    fun GetCurrentPatternAs(patternId: Int, riid: CPointer<*>?, patternObject: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_14(ptr, patternId, riid, patternObject))
    fun GetCurrentPatternAs(patternId: Int, riid: CValuesRef<*>?, patternObject: CValuesRef<*>?): Int = memScoped { GetCurrentPatternAs(patternId, riid?.getPointer(this), patternObject?.getPointer(this)) }
    fun GetCachedPatternAs(patternId: Int, riid: CPointer<*>?, patternObject: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_15(ptr, patternId, riid, patternObject))
    fun GetCachedPatternAs(patternId: Int, riid: CValuesRef<*>?, patternObject: CValuesRef<*>?): Int = memScoped { GetCachedPatternAs(patternId, riid?.getPointer(this), patternObject?.getPointer(this)) }
    fun GetCurrentPattern(patternId: Int, patternObject: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_16(ptr, patternId, patternObject))
    fun GetCurrentPattern(patternId: Int, patternObject: CValuesRef<*>?): Int = memScoped { GetCurrentPattern(patternId, patternObject?.getPointer(this)) }
    fun GetCachedPattern(patternId: Int, patternObject: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_17(ptr, patternId, patternObject))
    fun GetCachedPattern(patternId: Int, patternObject: CValuesRef<*>?): Int = memScoped { GetCachedPattern(patternId, patternObject?.getPointer(this)) }
    fun GetCachedParent(parent: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_18(ptr, parent))
    fun GetCachedParent(parent: CValuesRef<*>?): Int = memScoped { GetCachedParent(parent?.getPointer(this)) }
    fun GetCachedChildren(children: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_19(ptr, children))
    fun GetCachedChildren(children: CValuesRef<*>?): Int = memScoped { GetCachedChildren(children?.getPointer(this)) }
    fun get_CurrentProcessId(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_20(ptr, retVal))
    fun get_CurrentProcessId(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentProcessId(retVal?.getPointer(this)) }
    fun get_CurrentControlType(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_21(ptr, retVal))
    fun get_CurrentControlType(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentControlType(retVal?.getPointer(this)) }
    fun get_CurrentLocalizedControlType(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_22(ptr, retVal))
    fun get_CurrentLocalizedControlType(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentLocalizedControlType(retVal?.getPointer(this)) }
    fun get_CurrentName(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_23(ptr, retVal))
    fun get_CurrentName(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentName(retVal?.getPointer(this)) }
    fun get_CurrentAcceleratorKey(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_24(ptr, retVal))
    fun get_CurrentAcceleratorKey(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentAcceleratorKey(retVal?.getPointer(this)) }
    fun get_CurrentAccessKey(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_25(ptr, retVal))
    fun get_CurrentAccessKey(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentAccessKey(retVal?.getPointer(this)) }
    fun get_CurrentHasKeyboardFocus(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_26(ptr, retVal))
    fun get_CurrentHasKeyboardFocus(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentHasKeyboardFocus(retVal?.getPointer(this)) }
    fun get_CurrentIsKeyboardFocusable(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_27(ptr, retVal))
    fun get_CurrentIsKeyboardFocusable(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentIsKeyboardFocusable(retVal?.getPointer(this)) }
    fun get_CurrentIsEnabled(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_28(ptr, retVal))
    fun get_CurrentIsEnabled(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentIsEnabled(retVal?.getPointer(this)) }
    fun get_CurrentAutomationId(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_29(ptr, retVal))
    fun get_CurrentAutomationId(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentAutomationId(retVal?.getPointer(this)) }
    fun get_CurrentClassName(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_30(ptr, retVal))
    fun get_CurrentClassName(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentClassName(retVal?.getPointer(this)) }
    fun get_CurrentHelpText(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_31(ptr, retVal))
    fun get_CurrentHelpText(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentHelpText(retVal?.getPointer(this)) }
    fun get_CurrentCulture(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_32(ptr, retVal))
    fun get_CurrentCulture(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentCulture(retVal?.getPointer(this)) }
    fun get_CurrentIsControlElement(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_33(ptr, retVal))
    fun get_CurrentIsControlElement(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentIsControlElement(retVal?.getPointer(this)) }
    fun get_CurrentIsContentElement(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_34(ptr, retVal))
    fun get_CurrentIsContentElement(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentIsContentElement(retVal?.getPointer(this)) }
    fun get_CurrentIsPassword(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_35(ptr, retVal))
    fun get_CurrentIsPassword(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentIsPassword(retVal?.getPointer(this)) }
    fun get_CurrentNativeWindowHandle(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_36(ptr, retVal))
    fun get_CurrentNativeWindowHandle(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentNativeWindowHandle(retVal?.getPointer(this)) }
    fun get_CurrentItemType(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_37(ptr, retVal))
    fun get_CurrentItemType(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentItemType(retVal?.getPointer(this)) }
    fun get_CurrentIsOffscreen(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_38(ptr, retVal))
    fun get_CurrentIsOffscreen(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentIsOffscreen(retVal?.getPointer(this)) }
    fun get_CurrentOrientation(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_39(ptr, retVal))
    fun get_CurrentOrientation(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentOrientation(retVal?.getPointer(this)) }
    fun get_CurrentFrameworkId(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_40(ptr, retVal))
    fun get_CurrentFrameworkId(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentFrameworkId(retVal?.getPointer(this)) }
    fun get_CurrentIsRequiredForForm(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_41(ptr, retVal))
    fun get_CurrentIsRequiredForForm(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentIsRequiredForForm(retVal?.getPointer(this)) }
    fun get_CurrentItemStatus(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_42(ptr, retVal))
    fun get_CurrentItemStatus(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentItemStatus(retVal?.getPointer(this)) }
    fun get_CurrentBoundingRectangle(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_43(ptr, retVal))
    fun get_CurrentBoundingRectangle(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentBoundingRectangle(retVal?.getPointer(this)) }
    fun get_CurrentLabeledBy(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_44(ptr, retVal))
    fun get_CurrentLabeledBy(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentLabeledBy(retVal?.getPointer(this)) }
    fun get_CurrentAriaRole(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_45(ptr, retVal))
    fun get_CurrentAriaRole(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentAriaRole(retVal?.getPointer(this)) }
    fun get_CurrentAriaProperties(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_46(ptr, retVal))
    fun get_CurrentAriaProperties(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentAriaProperties(retVal?.getPointer(this)) }
    fun get_CurrentIsDataValidForForm(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_47(ptr, retVal))
    fun get_CurrentIsDataValidForForm(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentIsDataValidForForm(retVal?.getPointer(this)) }
    fun get_CurrentControllerFor(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_48(ptr, retVal))
    fun get_CurrentControllerFor(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentControllerFor(retVal?.getPointer(this)) }
    fun get_CurrentDescribedBy(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_49(ptr, retVal))
    fun get_CurrentDescribedBy(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentDescribedBy(retVal?.getPointer(this)) }
    fun get_CurrentFlowsTo(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_50(ptr, retVal))
    fun get_CurrentFlowsTo(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentFlowsTo(retVal?.getPointer(this)) }
    fun get_CurrentProviderDescription(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_51(ptr, retVal))
    fun get_CurrentProviderDescription(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentProviderDescription(retVal?.getPointer(this)) }
    fun get_CachedProcessId(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_52(ptr, retVal))
    fun get_CachedProcessId(retVal: CValuesRef<*>?): Int = memScoped { get_CachedProcessId(retVal?.getPointer(this)) }
    fun get_CachedControlType(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_53(ptr, retVal))
    fun get_CachedControlType(retVal: CValuesRef<*>?): Int = memScoped { get_CachedControlType(retVal?.getPointer(this)) }
    fun get_CachedLocalizedControlType(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_54(ptr, retVal))
    fun get_CachedLocalizedControlType(retVal: CValuesRef<*>?): Int = memScoped { get_CachedLocalizedControlType(retVal?.getPointer(this)) }
    fun get_CachedName(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_55(ptr, retVal))
    fun get_CachedName(retVal: CValuesRef<*>?): Int = memScoped { get_CachedName(retVal?.getPointer(this)) }
    fun get_CachedAcceleratorKey(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_56(ptr, retVal))
    fun get_CachedAcceleratorKey(retVal: CValuesRef<*>?): Int = memScoped { get_CachedAcceleratorKey(retVal?.getPointer(this)) }
    fun get_CachedAccessKey(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_57(ptr, retVal))
    fun get_CachedAccessKey(retVal: CValuesRef<*>?): Int = memScoped { get_CachedAccessKey(retVal?.getPointer(this)) }
    fun get_CachedHasKeyboardFocus(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_58(ptr, retVal))
    fun get_CachedHasKeyboardFocus(retVal: CValuesRef<*>?): Int = memScoped { get_CachedHasKeyboardFocus(retVal?.getPointer(this)) }
    fun get_CachedIsKeyboardFocusable(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_59(ptr, retVal))
    fun get_CachedIsKeyboardFocusable(retVal: CValuesRef<*>?): Int = memScoped { get_CachedIsKeyboardFocusable(retVal?.getPointer(this)) }
    fun get_CachedIsEnabled(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_60(ptr, retVal))
    fun get_CachedIsEnabled(retVal: CValuesRef<*>?): Int = memScoped { get_CachedIsEnabled(retVal?.getPointer(this)) }
    fun get_CachedAutomationId(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_61(ptr, retVal))
    fun get_CachedAutomationId(retVal: CValuesRef<*>?): Int = memScoped { get_CachedAutomationId(retVal?.getPointer(this)) }
    fun get_CachedClassName(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_62(ptr, retVal))
    fun get_CachedClassName(retVal: CValuesRef<*>?): Int = memScoped { get_CachedClassName(retVal?.getPointer(this)) }
    fun get_CachedHelpText(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_63(ptr, retVal))
    fun get_CachedHelpText(retVal: CValuesRef<*>?): Int = memScoped { get_CachedHelpText(retVal?.getPointer(this)) }
    fun get_CachedCulture(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_64(ptr, retVal))
    fun get_CachedCulture(retVal: CValuesRef<*>?): Int = memScoped { get_CachedCulture(retVal?.getPointer(this)) }
    fun get_CachedIsControlElement(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_65(ptr, retVal))
    fun get_CachedIsControlElement(retVal: CValuesRef<*>?): Int = memScoped { get_CachedIsControlElement(retVal?.getPointer(this)) }
    fun get_CachedIsContentElement(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_66(ptr, retVal))
    fun get_CachedIsContentElement(retVal: CValuesRef<*>?): Int = memScoped { get_CachedIsContentElement(retVal?.getPointer(this)) }
    fun get_CachedIsPassword(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_67(ptr, retVal))
    fun get_CachedIsPassword(retVal: CValuesRef<*>?): Int = memScoped { get_CachedIsPassword(retVal?.getPointer(this)) }
    fun get_CachedNativeWindowHandle(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_68(ptr, retVal))
    fun get_CachedNativeWindowHandle(retVal: CValuesRef<*>?): Int = memScoped { get_CachedNativeWindowHandle(retVal?.getPointer(this)) }
    fun get_CachedItemType(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_69(ptr, retVal))
    fun get_CachedItemType(retVal: CValuesRef<*>?): Int = memScoped { get_CachedItemType(retVal?.getPointer(this)) }
    fun get_CachedIsOffscreen(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_70(ptr, retVal))
    fun get_CachedIsOffscreen(retVal: CValuesRef<*>?): Int = memScoped { get_CachedIsOffscreen(retVal?.getPointer(this)) }
    fun get_CachedOrientation(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_71(ptr, retVal))
    fun get_CachedOrientation(retVal: CValuesRef<*>?): Int = memScoped { get_CachedOrientation(retVal?.getPointer(this)) }
    fun get_CachedFrameworkId(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_72(ptr, retVal))
    fun get_CachedFrameworkId(retVal: CValuesRef<*>?): Int = memScoped { get_CachedFrameworkId(retVal?.getPointer(this)) }
    fun get_CachedIsRequiredForForm(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_73(ptr, retVal))
    fun get_CachedIsRequiredForForm(retVal: CValuesRef<*>?): Int = memScoped { get_CachedIsRequiredForForm(retVal?.getPointer(this)) }
    fun get_CachedItemStatus(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_74(ptr, retVal))
    fun get_CachedItemStatus(retVal: CValuesRef<*>?): Int = memScoped { get_CachedItemStatus(retVal?.getPointer(this)) }
    fun get_CachedBoundingRectangle(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_75(ptr, retVal))
    fun get_CachedBoundingRectangle(retVal: CValuesRef<*>?): Int = memScoped { get_CachedBoundingRectangle(retVal?.getPointer(this)) }
    fun get_CachedLabeledBy(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_76(ptr, retVal))
    fun get_CachedLabeledBy(retVal: CValuesRef<*>?): Int = memScoped { get_CachedLabeledBy(retVal?.getPointer(this)) }
    fun get_CachedAriaRole(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_77(ptr, retVal))
    fun get_CachedAriaRole(retVal: CValuesRef<*>?): Int = memScoped { get_CachedAriaRole(retVal?.getPointer(this)) }
    fun get_CachedAriaProperties(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_78(ptr, retVal))
    fun get_CachedAriaProperties(retVal: CValuesRef<*>?): Int = memScoped { get_CachedAriaProperties(retVal?.getPointer(this)) }
    fun get_CachedIsDataValidForForm(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_79(ptr, retVal))
    fun get_CachedIsDataValidForForm(retVal: CValuesRef<*>?): Int = memScoped { get_CachedIsDataValidForForm(retVal?.getPointer(this)) }
    fun get_CachedControllerFor(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_80(ptr, retVal))
    fun get_CachedControllerFor(retVal: CValuesRef<*>?): Int = memScoped { get_CachedControllerFor(retVal?.getPointer(this)) }
    fun get_CachedDescribedBy(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_81(ptr, retVal))
    fun get_CachedDescribedBy(retVal: CValuesRef<*>?): Int = memScoped { get_CachedDescribedBy(retVal?.getPointer(this)) }
    fun get_CachedFlowsTo(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_82(ptr, retVal))
    fun get_CachedFlowsTo(retVal: CValuesRef<*>?): Int = memScoped { get_CachedFlowsTo(retVal?.getPointer(this)) }
    fun get_CachedProviderDescription(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_83(ptr, retVal))
    fun get_CachedProviderDescription(retVal: CValuesRef<*>?): Int = memScoped { get_CachedProviderDescription(retVal?.getPointer(this)) }
    fun GetClickablePoint(clickable: CPointer<*>?, gotClickable: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement_84(ptr, clickable, gotClickable))
    fun GetClickablePoint(clickable: CValuesRef<*>?, gotClickable: CValuesRef<*>?): Int = memScoped { GetClickablePoint(clickable?.getPointer(this), gotClickable?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd22108aau, 0x8ac5u, 0x49a5u, 0x837b37bbb3d7591euL)
    }
}

interface IUIAutomationElementImpl {
    fun SetFocus(): Int
    fun GetRuntimeId(runtimeId: COpaquePointer?): Int
    fun FindFirst(scope: Int, condition: COpaquePointer?, found: COpaquePointer?): Int
    fun FindAll(scope: Int, condition: COpaquePointer?, found: COpaquePointer?): Int
    fun FindFirstBuildCache(scope: Int, condition: COpaquePointer?, cacheRequest: COpaquePointer?, found: COpaquePointer?): Int
    fun FindAllBuildCache(scope: Int, condition: COpaquePointer?, cacheRequest: COpaquePointer?, found: COpaquePointer?): Int
    fun BuildUpdatedCache(cacheRequest: COpaquePointer?, updatedElement: COpaquePointer?): Int
    fun GetCurrentPropertyValue(propertyId: Int, retVal: COpaquePointer?): Int
    fun GetCurrentPropertyValueEx(propertyId: Int, ignoreDefaultValue: Int, retVal: COpaquePointer?): Int
    fun GetCachedPropertyValue(propertyId: Int, retVal: COpaquePointer?): Int
    fun GetCachedPropertyValueEx(propertyId: Int, ignoreDefaultValue: Int, retVal: COpaquePointer?): Int
    fun GetCurrentPatternAs(patternId: Int, riid: COpaquePointer?, patternObject: COpaquePointer?): Int
    fun GetCachedPatternAs(patternId: Int, riid: COpaquePointer?, patternObject: COpaquePointer?): Int
    fun GetCurrentPattern(patternId: Int, patternObject: COpaquePointer?): Int
    fun GetCachedPattern(patternId: Int, patternObject: COpaquePointer?): Int
    fun GetCachedParent(parent: COpaquePointer?): Int
    fun GetCachedChildren(children: COpaquePointer?): Int
    fun get_CurrentProcessId(retVal: COpaquePointer?): Int
    fun get_CurrentControlType(retVal: COpaquePointer?): Int
    fun get_CurrentLocalizedControlType(retVal: COpaquePointer?): Int
    fun get_CurrentName(retVal: COpaquePointer?): Int
    fun get_CurrentAcceleratorKey(retVal: COpaquePointer?): Int
    fun get_CurrentAccessKey(retVal: COpaquePointer?): Int
    fun get_CurrentHasKeyboardFocus(retVal: COpaquePointer?): Int
    fun get_CurrentIsKeyboardFocusable(retVal: COpaquePointer?): Int
    fun get_CurrentIsEnabled(retVal: COpaquePointer?): Int
    fun get_CurrentAutomationId(retVal: COpaquePointer?): Int
    fun get_CurrentClassName(retVal: COpaquePointer?): Int
    fun get_CurrentHelpText(retVal: COpaquePointer?): Int
    fun get_CurrentCulture(retVal: COpaquePointer?): Int
    fun get_CurrentIsControlElement(retVal: COpaquePointer?): Int
    fun get_CurrentIsContentElement(retVal: COpaquePointer?): Int
    fun get_CurrentIsPassword(retVal: COpaquePointer?): Int
    fun get_CurrentNativeWindowHandle(retVal: COpaquePointer?): Int
    fun get_CurrentItemType(retVal: COpaquePointer?): Int
    fun get_CurrentIsOffscreen(retVal: COpaquePointer?): Int
    fun get_CurrentOrientation(retVal: COpaquePointer?): Int
    fun get_CurrentFrameworkId(retVal: COpaquePointer?): Int
    fun get_CurrentIsRequiredForForm(retVal: COpaquePointer?): Int
    fun get_CurrentItemStatus(retVal: COpaquePointer?): Int
    fun get_CurrentBoundingRectangle(retVal: COpaquePointer?): Int
    fun get_CurrentLabeledBy(retVal: COpaquePointer?): Int
    fun get_CurrentAriaRole(retVal: COpaquePointer?): Int
    fun get_CurrentAriaProperties(retVal: COpaquePointer?): Int
    fun get_CurrentIsDataValidForForm(retVal: COpaquePointer?): Int
    fun get_CurrentControllerFor(retVal: COpaquePointer?): Int
    fun get_CurrentDescribedBy(retVal: COpaquePointer?): Int
    fun get_CurrentFlowsTo(retVal: COpaquePointer?): Int
    fun get_CurrentProviderDescription(retVal: COpaquePointer?): Int
    fun get_CachedProcessId(retVal: COpaquePointer?): Int
    fun get_CachedControlType(retVal: COpaquePointer?): Int
    fun get_CachedLocalizedControlType(retVal: COpaquePointer?): Int
    fun get_CachedName(retVal: COpaquePointer?): Int
    fun get_CachedAcceleratorKey(retVal: COpaquePointer?): Int
    fun get_CachedAccessKey(retVal: COpaquePointer?): Int
    fun get_CachedHasKeyboardFocus(retVal: COpaquePointer?): Int
    fun get_CachedIsKeyboardFocusable(retVal: COpaquePointer?): Int
    fun get_CachedIsEnabled(retVal: COpaquePointer?): Int
    fun get_CachedAutomationId(retVal: COpaquePointer?): Int
    fun get_CachedClassName(retVal: COpaquePointer?): Int
    fun get_CachedHelpText(retVal: COpaquePointer?): Int
    fun get_CachedCulture(retVal: COpaquePointer?): Int
    fun get_CachedIsControlElement(retVal: COpaquePointer?): Int
    fun get_CachedIsContentElement(retVal: COpaquePointer?): Int
    fun get_CachedIsPassword(retVal: COpaquePointer?): Int
    fun get_CachedNativeWindowHandle(retVal: COpaquePointer?): Int
    fun get_CachedItemType(retVal: COpaquePointer?): Int
    fun get_CachedIsOffscreen(retVal: COpaquePointer?): Int
    fun get_CachedOrientation(retVal: COpaquePointer?): Int
    fun get_CachedFrameworkId(retVal: COpaquePointer?): Int
    fun get_CachedIsRequiredForForm(retVal: COpaquePointer?): Int
    fun get_CachedItemStatus(retVal: COpaquePointer?): Int
    fun get_CachedBoundingRectangle(retVal: COpaquePointer?): Int
    fun get_CachedLabeledBy(retVal: COpaquePointer?): Int
    fun get_CachedAriaRole(retVal: COpaquePointer?): Int
    fun get_CachedAriaProperties(retVal: COpaquePointer?): Int
    fun get_CachedIsDataValidForForm(retVal: COpaquePointer?): Int
    fun get_CachedControllerFor(retVal: COpaquePointer?): Int
    fun get_CachedDescribedBy(retVal: COpaquePointer?): Int
    fun get_CachedFlowsTo(retVal: COpaquePointer?): Int
    fun get_CachedProviderDescription(retVal: COpaquePointer?): Int
    fun GetClickablePoint(clickable: COpaquePointer?, gotClickable: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd22108aau, 0x8ac5u, 0x49a5u, 0x837b37bbb3d7591euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd22108aau, 0x8ac5u, 0x49a5u, 0x837b37bbb3d7591euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).SetFocus() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).GetRuntimeId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).FindFirst(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).FindAll(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).FindFirstBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).FindAllBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).BuildUpdatedCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).GetCurrentPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).GetCurrentPropertyValueEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).GetCachedPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).GetCachedPropertyValueEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).GetCurrentPatternAs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).GetCachedPatternAs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).GetCurrentPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).GetCachedPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).GetCachedParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).GetCachedChildren(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentLocalizedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentAcceleratorKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentAccessKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentHasKeyboardFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentIsKeyboardFocusable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentIsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentAutomationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentCulture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentIsControlElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentIsContentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentIsPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentNativeWindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentIsOffscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentFrameworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentIsRequiredForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentItemStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentLabeledBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentAriaRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentAriaProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentIsDataValidForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentControllerFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentDescribedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentFlowsTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CurrentProviderDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedLocalizedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedAcceleratorKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedAccessKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedHasKeyboardFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedIsKeyboardFocusable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedIsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedAutomationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedCulture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedIsControlElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedIsContentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedIsPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedNativeWindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedIsOffscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedFrameworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedIsRequiredForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedItemStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedLabeledBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedAriaRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedAriaProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedIsDataValidForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedControllerFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedDescribedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedFlowsTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).get_CachedProviderDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementImpl).GetClickablePoint(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIAutomationElement2_85(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 85).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement2_86(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 86).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement2_87(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 87).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement2_88(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 88).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement2_89(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 89).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement2_90(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 90).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationElement2(ptr: COpaquePointer) : IUIAutomationElement(ptr) {
    fun get_CurrentOptimizeForVisualContent(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement2_85(ptr, retVal))
    fun get_CurrentOptimizeForVisualContent(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentOptimizeForVisualContent(retVal?.getPointer(this)) }
    fun get_CachedOptimizeForVisualContent(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement2_86(ptr, retVal))
    fun get_CachedOptimizeForVisualContent(retVal: CValuesRef<*>?): Int = memScoped { get_CachedOptimizeForVisualContent(retVal?.getPointer(this)) }
    fun get_CurrentLiveSetting(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement2_87(ptr, retVal))
    fun get_CurrentLiveSetting(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentLiveSetting(retVal?.getPointer(this)) }
    fun get_CachedLiveSetting(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement2_88(ptr, retVal))
    fun get_CachedLiveSetting(retVal: CValuesRef<*>?): Int = memScoped { get_CachedLiveSetting(retVal?.getPointer(this)) }
    fun get_CurrentFlowsFrom(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement2_89(ptr, retVal))
    fun get_CurrentFlowsFrom(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentFlowsFrom(retVal?.getPointer(this)) }
    fun get_CachedFlowsFrom(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement2_90(ptr, retVal))
    fun get_CachedFlowsFrom(retVal: CValuesRef<*>?): Int = memScoped { get_CachedFlowsFrom(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6749c683u, 0xf70du, 0x4487u, 0xa6985f79d55290d6uL)
    }
}

interface IUIAutomationElement2Impl : IUIAutomationElementImpl {
    fun get_CurrentOptimizeForVisualContent(retVal: COpaquePointer?): Int
    fun get_CachedOptimizeForVisualContent(retVal: COpaquePointer?): Int
    fun get_CurrentLiveSetting(retVal: COpaquePointer?): Int
    fun get_CachedLiveSetting(retVal: COpaquePointer?): Int
    fun get_CurrentFlowsFrom(retVal: COpaquePointer?): Int
    fun get_CachedFlowsFrom(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6749c683u, 0xf70du, 0x4487u, 0xa6985f79d55290d6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6749c683u, 0xf70du, 0x4487u, 0xa6985f79d55290d6uL), guidOf(0xd22108aau, 0x8ac5u, 0x49a5u, 0x837b37bbb3d7591euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).SetFocus() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).GetRuntimeId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).FindFirst(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).FindAll(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).FindFirstBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).FindAllBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).BuildUpdatedCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).GetCurrentPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).GetCurrentPropertyValueEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).GetCachedPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).GetCachedPropertyValueEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).GetCurrentPatternAs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).GetCachedPatternAs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).GetCurrentPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).GetCachedPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).GetCachedParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).GetCachedChildren(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentLocalizedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentAcceleratorKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentAccessKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentHasKeyboardFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentIsKeyboardFocusable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentIsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentAutomationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentCulture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentIsControlElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentIsContentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentIsPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentNativeWindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentIsOffscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentFrameworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentIsRequiredForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentItemStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentLabeledBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentAriaRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentAriaProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentIsDataValidForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentControllerFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentDescribedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentFlowsTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentProviderDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedLocalizedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedAcceleratorKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedAccessKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedHasKeyboardFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedIsKeyboardFocusable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedIsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedAutomationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedCulture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedIsControlElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedIsContentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedIsPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedNativeWindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedIsOffscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedFrameworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedIsRequiredForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedItemStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedLabeledBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedAriaRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedAriaProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedIsDataValidForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedControllerFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedDescribedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedFlowsTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedProviderDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).GetClickablePoint(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentOptimizeForVisualContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedOptimizeForVisualContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentLiveSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedLiveSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CurrentFlowsFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement2Impl).get_CachedFlowsFrom(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationElement3_91(self: COpaquePointer?): Int = method(self, 91).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAutomationElement3_92(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 92).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement3_93(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 93).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationElement3(ptr: COpaquePointer) : IUIAutomationElement2(ptr) {
    fun ShowContextMenu(): Int = checkHresult(abiIUIAutomationElement3_91(ptr))
    fun get_CurrentIsPeripheral(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement3_92(ptr, retVal))
    fun get_CurrentIsPeripheral(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentIsPeripheral(retVal?.getPointer(this)) }
    fun get_CachedIsPeripheral(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement3_93(ptr, retVal))
    fun get_CachedIsPeripheral(retVal: CValuesRef<*>?): Int = memScoped { get_CachedIsPeripheral(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8471df34u, 0xaee0u, 0x4a01u, 0xa7de7db9af12c296uL)
    }
}

interface IUIAutomationElement3Impl : IUIAutomationElement2Impl {
    fun ShowContextMenu(): Int
    fun get_CurrentIsPeripheral(retVal: COpaquePointer?): Int
    fun get_CachedIsPeripheral(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8471df34u, 0xaee0u, 0x4a01u, 0xa7de7db9af12c296uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8471df34u, 0xaee0u, 0x4a01u, 0xa7de7db9af12c296uL), guidOf(0x6749c683u, 0xf70du, 0x4487u, 0xa6985f79d55290d6uL), guidOf(0xd22108aau, 0x8ac5u, 0x49a5u, 0x837b37bbb3d7591euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).SetFocus() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).GetRuntimeId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).FindFirst(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).FindAll(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).FindFirstBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).FindAllBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).BuildUpdatedCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).GetCurrentPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).GetCurrentPropertyValueEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).GetCachedPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).GetCachedPropertyValueEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).GetCurrentPatternAs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).GetCachedPatternAs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).GetCurrentPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).GetCachedPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).GetCachedParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).GetCachedChildren(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentLocalizedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentAcceleratorKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentAccessKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentHasKeyboardFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentIsKeyboardFocusable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentIsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentAutomationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentCulture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentIsControlElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentIsContentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentIsPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentNativeWindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentIsOffscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentFrameworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentIsRequiredForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentItemStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentLabeledBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentAriaRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentAriaProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentIsDataValidForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentControllerFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentDescribedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentFlowsTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentProviderDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedLocalizedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedAcceleratorKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedAccessKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedHasKeyboardFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedIsKeyboardFocusable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedIsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedAutomationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedCulture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedIsControlElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedIsContentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedIsPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedNativeWindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedIsOffscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedFrameworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedIsRequiredForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedItemStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedLabeledBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedAriaRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedAriaProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedIsDataValidForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedControllerFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedDescribedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedFlowsTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedProviderDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).GetClickablePoint(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentOptimizeForVisualContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedOptimizeForVisualContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentLiveSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedLiveSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentFlowsFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedFlowsFrom(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).ShowContextMenu() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CurrentIsPeripheral(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement3Impl).get_CachedIsPeripheral(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationElement4_94(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 94).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement4_95(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 95).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement4_96(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 96).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement4_97(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 97).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement4_98(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 98).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement4_99(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 99).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement4_100(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 100).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement4_101(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 101).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement4_102(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 102).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement4_103(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 103).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationElement4(ptr: COpaquePointer) : IUIAutomationElement3(ptr) {
    fun get_CurrentPositionInSet(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement4_94(ptr, retVal))
    fun get_CurrentPositionInSet(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentPositionInSet(retVal?.getPointer(this)) }
    fun get_CurrentSizeOfSet(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement4_95(ptr, retVal))
    fun get_CurrentSizeOfSet(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentSizeOfSet(retVal?.getPointer(this)) }
    fun get_CurrentLevel(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement4_96(ptr, retVal))
    fun get_CurrentLevel(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentLevel(retVal?.getPointer(this)) }
    fun get_CurrentAnnotationTypes(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement4_97(ptr, retVal))
    fun get_CurrentAnnotationTypes(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentAnnotationTypes(retVal?.getPointer(this)) }
    fun get_CurrentAnnotationObjects(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement4_98(ptr, retVal))
    fun get_CurrentAnnotationObjects(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentAnnotationObjects(retVal?.getPointer(this)) }
    fun get_CachedPositionInSet(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement4_99(ptr, retVal))
    fun get_CachedPositionInSet(retVal: CValuesRef<*>?): Int = memScoped { get_CachedPositionInSet(retVal?.getPointer(this)) }
    fun get_CachedSizeOfSet(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement4_100(ptr, retVal))
    fun get_CachedSizeOfSet(retVal: CValuesRef<*>?): Int = memScoped { get_CachedSizeOfSet(retVal?.getPointer(this)) }
    fun get_CachedLevel(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement4_101(ptr, retVal))
    fun get_CachedLevel(retVal: CValuesRef<*>?): Int = memScoped { get_CachedLevel(retVal?.getPointer(this)) }
    fun get_CachedAnnotationTypes(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement4_102(ptr, retVal))
    fun get_CachedAnnotationTypes(retVal: CValuesRef<*>?): Int = memScoped { get_CachedAnnotationTypes(retVal?.getPointer(this)) }
    fun get_CachedAnnotationObjects(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement4_103(ptr, retVal))
    fun get_CachedAnnotationObjects(retVal: CValuesRef<*>?): Int = memScoped { get_CachedAnnotationObjects(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b6e233cu, 0x52fbu, 0x4063u, 0xa4c977c075c2a06buL)
    }
}

interface IUIAutomationElement4Impl : IUIAutomationElement3Impl {
    fun get_CurrentPositionInSet(retVal: COpaquePointer?): Int
    fun get_CurrentSizeOfSet(retVal: COpaquePointer?): Int
    fun get_CurrentLevel(retVal: COpaquePointer?): Int
    fun get_CurrentAnnotationTypes(retVal: COpaquePointer?): Int
    fun get_CurrentAnnotationObjects(retVal: COpaquePointer?): Int
    fun get_CachedPositionInSet(retVal: COpaquePointer?): Int
    fun get_CachedSizeOfSet(retVal: COpaquePointer?): Int
    fun get_CachedLevel(retVal: COpaquePointer?): Int
    fun get_CachedAnnotationTypes(retVal: COpaquePointer?): Int
    fun get_CachedAnnotationObjects(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b6e233cu, 0x52fbu, 0x4063u, 0xa4c977c075c2a06buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3b6e233cu, 0x52fbu, 0x4063u, 0xa4c977c075c2a06buL), guidOf(0x8471df34u, 0xaee0u, 0x4a01u, 0xa7de7db9af12c296uL), guidOf(0x6749c683u, 0xf70du, 0x4487u, 0xa6985f79d55290d6uL), guidOf(0xd22108aau, 0x8ac5u, 0x49a5u, 0x837b37bbb3d7591euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).SetFocus() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).GetRuntimeId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).FindFirst(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).FindAll(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).FindFirstBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).FindAllBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).BuildUpdatedCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).GetCurrentPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).GetCurrentPropertyValueEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).GetCachedPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).GetCachedPropertyValueEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).GetCurrentPatternAs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).GetCachedPatternAs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).GetCurrentPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).GetCachedPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).GetCachedParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).GetCachedChildren(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentLocalizedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentAcceleratorKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentAccessKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentHasKeyboardFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentIsKeyboardFocusable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentIsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentAutomationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentCulture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentIsControlElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentIsContentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentIsPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentNativeWindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentIsOffscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentFrameworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentIsRequiredForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentItemStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentLabeledBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentAriaRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentAriaProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentIsDataValidForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentControllerFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentDescribedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentFlowsTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentProviderDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedLocalizedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedAcceleratorKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedAccessKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedHasKeyboardFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedIsKeyboardFocusable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedIsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedAutomationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedCulture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedIsControlElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedIsContentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedIsPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedNativeWindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedIsOffscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedFrameworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedIsRequiredForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedItemStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedLabeledBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedAriaRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedAriaProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedIsDataValidForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedControllerFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedDescribedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedFlowsTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedProviderDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).GetClickablePoint(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentOptimizeForVisualContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedOptimizeForVisualContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentLiveSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedLiveSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentFlowsFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedFlowsFrom(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).ShowContextMenu() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentIsPeripheral(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedIsPeripheral(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentPositionInSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentSizeOfSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentAnnotationTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CurrentAnnotationObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedPositionInSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedSizeOfSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedAnnotationTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement4Impl).get_CachedAnnotationObjects(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationElement5_104(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 104).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement5_105(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 105).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement5_106(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 106).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement5_107(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 107).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationElement5(ptr: COpaquePointer) : IUIAutomationElement4(ptr) {
    fun get_CurrentLandmarkType(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement5_104(ptr, retVal))
    fun get_CurrentLandmarkType(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentLandmarkType(retVal?.getPointer(this)) }
    fun get_CurrentLocalizedLandmarkType(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement5_105(ptr, retVal))
    fun get_CurrentLocalizedLandmarkType(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentLocalizedLandmarkType(retVal?.getPointer(this)) }
    fun get_CachedLandmarkType(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement5_106(ptr, retVal))
    fun get_CachedLandmarkType(retVal: CValuesRef<*>?): Int = memScoped { get_CachedLandmarkType(retVal?.getPointer(this)) }
    fun get_CachedLocalizedLandmarkType(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement5_107(ptr, retVal))
    fun get_CachedLocalizedLandmarkType(retVal: CValuesRef<*>?): Int = memScoped { get_CachedLocalizedLandmarkType(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98141c1du, 0xd0eu, 0x4175u, 0xbbe26bff455842a7uL)
    }
}

interface IUIAutomationElement5Impl : IUIAutomationElement4Impl {
    fun get_CurrentLandmarkType(retVal: COpaquePointer?): Int
    fun get_CurrentLocalizedLandmarkType(retVal: COpaquePointer?): Int
    fun get_CachedLandmarkType(retVal: COpaquePointer?): Int
    fun get_CachedLocalizedLandmarkType(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98141c1du, 0xd0eu, 0x4175u, 0xbbe26bff455842a7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x98141c1du, 0xd0eu, 0x4175u, 0xbbe26bff455842a7uL), guidOf(0x3b6e233cu, 0x52fbu, 0x4063u, 0xa4c977c075c2a06buL), guidOf(0x8471df34u, 0xaee0u, 0x4a01u, 0xa7de7db9af12c296uL), guidOf(0x6749c683u, 0xf70du, 0x4487u, 0xa6985f79d55290d6uL), guidOf(0xd22108aau, 0x8ac5u, 0x49a5u, 0x837b37bbb3d7591euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).SetFocus() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).GetRuntimeId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).FindFirst(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).FindAll(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).FindFirstBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).FindAllBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).BuildUpdatedCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).GetCurrentPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).GetCurrentPropertyValueEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).GetCachedPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).GetCachedPropertyValueEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).GetCurrentPatternAs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).GetCachedPatternAs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).GetCurrentPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).GetCachedPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).GetCachedParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).GetCachedChildren(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentLocalizedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentAcceleratorKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentAccessKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentHasKeyboardFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentIsKeyboardFocusable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentIsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentAutomationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentCulture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentIsControlElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentIsContentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentIsPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentNativeWindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentIsOffscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentFrameworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentIsRequiredForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentItemStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentLabeledBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentAriaRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentAriaProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentIsDataValidForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentControllerFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentDescribedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentFlowsTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentProviderDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedLocalizedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedAcceleratorKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedAccessKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedHasKeyboardFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedIsKeyboardFocusable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedIsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedAutomationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedCulture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedIsControlElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedIsContentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedIsPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedNativeWindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedIsOffscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedFrameworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedIsRequiredForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedItemStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedLabeledBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedAriaRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedAriaProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedIsDataValidForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedControllerFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedDescribedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedFlowsTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedProviderDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).GetClickablePoint(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentOptimizeForVisualContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedOptimizeForVisualContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentLiveSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedLiveSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentFlowsFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedFlowsFrom(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).ShowContextMenu() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentIsPeripheral(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedIsPeripheral(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentPositionInSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentSizeOfSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentAnnotationTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentAnnotationObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedPositionInSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedSizeOfSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedAnnotationTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedAnnotationObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CurrentLocalizedLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement5Impl).get_CachedLocalizedLandmarkType(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationElement6_108(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 108).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement6_109(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 109).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationElement6(ptr: COpaquePointer) : IUIAutomationElement5(ptr) {
    fun get_CurrentFullDescription(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement6_108(ptr, retVal))
    fun get_CurrentFullDescription(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentFullDescription(retVal?.getPointer(this)) }
    fun get_CachedFullDescription(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement6_109(ptr, retVal))
    fun get_CachedFullDescription(retVal: CValuesRef<*>?): Int = memScoped { get_CachedFullDescription(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4780d450u, 0x8bcau, 0x4977u, 0xafa5a4a517f555e3uL)
    }
}

interface IUIAutomationElement6Impl : IUIAutomationElement5Impl {
    fun get_CurrentFullDescription(retVal: COpaquePointer?): Int
    fun get_CachedFullDescription(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4780d450u, 0x8bcau, 0x4977u, 0xafa5a4a517f555e3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4780d450u, 0x8bcau, 0x4977u, 0xafa5a4a517f555e3uL), guidOf(0x98141c1du, 0xd0eu, 0x4175u, 0xbbe26bff455842a7uL), guidOf(0x3b6e233cu, 0x52fbu, 0x4063u, 0xa4c977c075c2a06buL), guidOf(0x8471df34u, 0xaee0u, 0x4a01u, 0xa7de7db9af12c296uL), guidOf(0x6749c683u, 0xf70du, 0x4487u, 0xa6985f79d55290d6uL), guidOf(0xd22108aau, 0x8ac5u, 0x49a5u, 0x837b37bbb3d7591euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).SetFocus() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).GetRuntimeId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).FindFirst(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).FindAll(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).FindFirstBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).FindAllBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).BuildUpdatedCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).GetCurrentPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).GetCurrentPropertyValueEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).GetCachedPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).GetCachedPropertyValueEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).GetCurrentPatternAs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).GetCachedPatternAs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).GetCurrentPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).GetCachedPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).GetCachedParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).GetCachedChildren(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentLocalizedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentAcceleratorKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentAccessKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentHasKeyboardFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentIsKeyboardFocusable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentIsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentAutomationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentCulture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentIsControlElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentIsContentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentIsPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentNativeWindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentIsOffscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentFrameworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentIsRequiredForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentItemStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentLabeledBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentAriaRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentAriaProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentIsDataValidForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentControllerFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentDescribedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentFlowsTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentProviderDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedLocalizedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedAcceleratorKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedAccessKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedHasKeyboardFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedIsKeyboardFocusable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedIsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedAutomationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedCulture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedIsControlElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedIsContentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedIsPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedNativeWindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedIsOffscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedFrameworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedIsRequiredForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedItemStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedLabeledBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedAriaRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedAriaProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedIsDataValidForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedControllerFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedDescribedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedFlowsTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedProviderDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).GetClickablePoint(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentOptimizeForVisualContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedOptimizeForVisualContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentLiveSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedLiveSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentFlowsFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedFlowsFrom(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).ShowContextMenu() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentIsPeripheral(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedIsPeripheral(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentPositionInSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentSizeOfSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentAnnotationTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentAnnotationObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedPositionInSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedSizeOfSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedAnnotationTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedAnnotationObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentLocalizedLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedLocalizedLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CurrentFullDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement6Impl).get_CachedFullDescription(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationElement7_110(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 110).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3), address(a4))

private fun abiIUIAutomationElement7_111(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 111).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3), address(a4))

private fun abiIUIAutomationElement7_112(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 112).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3, address(a4), address(a5))

private fun abiIUIAutomationElement7_113(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 113).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3, address(a4), address(a5))

private fun abiIUIAutomationElement7_114(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 114).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class IUIAutomationElement7(ptr: COpaquePointer) : IUIAutomationElement6(ptr) {
    fun FindFirstWithOptions(scope: Int, condition: CPointer<*>?, traversalOptions: Int, root: CPointer<*>?, found: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement7_110(ptr, scope, condition, traversalOptions, root, found))
    fun FindFirstWithOptions(scope: Int, condition: CValuesRef<*>?, traversalOptions: Int, root: CValuesRef<*>?, found: CValuesRef<*>?): Int = memScoped { FindFirstWithOptions(scope, condition?.getPointer(this), traversalOptions, root?.getPointer(this), found?.getPointer(this)) }
    fun FindAllWithOptions(scope: Int, condition: CPointer<*>?, traversalOptions: Int, root: CPointer<*>?, found: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement7_111(ptr, scope, condition, traversalOptions, root, found))
    fun FindAllWithOptions(scope: Int, condition: CValuesRef<*>?, traversalOptions: Int, root: CValuesRef<*>?, found: CValuesRef<*>?): Int = memScoped { FindAllWithOptions(scope, condition?.getPointer(this), traversalOptions, root?.getPointer(this), found?.getPointer(this)) }
    fun FindFirstWithOptionsBuildCache(scope: Int, condition: CPointer<*>?, cacheRequest: CPointer<*>?, traversalOptions: Int, root: CPointer<*>?, found: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement7_112(ptr, scope, condition, cacheRequest, traversalOptions, root, found))
    fun FindFirstWithOptionsBuildCache(scope: Int, condition: CValuesRef<*>?, cacheRequest: CValuesRef<*>?, traversalOptions: Int, root: CValuesRef<*>?, found: CValuesRef<*>?): Int = memScoped { FindFirstWithOptionsBuildCache(scope, condition?.getPointer(this), cacheRequest?.getPointer(this), traversalOptions, root?.getPointer(this), found?.getPointer(this)) }
    fun FindAllWithOptionsBuildCache(scope: Int, condition: CPointer<*>?, cacheRequest: CPointer<*>?, traversalOptions: Int, root: CPointer<*>?, found: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement7_113(ptr, scope, condition, cacheRequest, traversalOptions, root, found))
    fun FindAllWithOptionsBuildCache(scope: Int, condition: CValuesRef<*>?, cacheRequest: CValuesRef<*>?, traversalOptions: Int, root: CValuesRef<*>?, found: CValuesRef<*>?): Int = memScoped { FindAllWithOptionsBuildCache(scope, condition?.getPointer(this), cacheRequest?.getPointer(this), traversalOptions, root?.getPointer(this), found?.getPointer(this)) }
    fun GetCurrentMetadataValue(targetId: Int, metadataId: Int, returnVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement7_114(ptr, targetId, metadataId, returnVal))
    fun GetCurrentMetadataValue(targetId: Int, metadataId: Int, returnVal: CValuesRef<*>?): Int = memScoped { GetCurrentMetadataValue(targetId, metadataId, returnVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x204e8572u, 0xcfc3u, 0x4c11u, 0xb0c87da7420750b7uL)
    }
}

interface IUIAutomationElement7Impl : IUIAutomationElement6Impl {
    fun FindFirstWithOptions(scope: Int, condition: COpaquePointer?, traversalOptions: Int, root: COpaquePointer?, found: COpaquePointer?): Int
    fun FindAllWithOptions(scope: Int, condition: COpaquePointer?, traversalOptions: Int, root: COpaquePointer?, found: COpaquePointer?): Int
    fun FindFirstWithOptionsBuildCache(scope: Int, condition: COpaquePointer?, cacheRequest: COpaquePointer?, traversalOptions: Int, root: COpaquePointer?, found: COpaquePointer?): Int
    fun FindAllWithOptionsBuildCache(scope: Int, condition: COpaquePointer?, cacheRequest: COpaquePointer?, traversalOptions: Int, root: COpaquePointer?, found: COpaquePointer?): Int
    fun GetCurrentMetadataValue(targetId: Int, metadataId: Int, returnVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x204e8572u, 0xcfc3u, 0x4c11u, 0xb0c87da7420750b7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x204e8572u, 0xcfc3u, 0x4c11u, 0xb0c87da7420750b7uL), guidOf(0x4780d450u, 0x8bcau, 0x4977u, 0xafa5a4a517f555e3uL), guidOf(0x98141c1du, 0xd0eu, 0x4175u, 0xbbe26bff455842a7uL), guidOf(0x3b6e233cu, 0x52fbu, 0x4063u, 0xa4c977c075c2a06buL), guidOf(0x8471df34u, 0xaee0u, 0x4a01u, 0xa7de7db9af12c296uL), guidOf(0x6749c683u, 0xf70du, 0x4487u, 0xa6985f79d55290d6uL), guidOf(0xd22108aau, 0x8ac5u, 0x49a5u, 0x837b37bbb3d7591euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).SetFocus() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).GetRuntimeId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).FindFirst(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).FindAll(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).FindFirstBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).FindAllBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).BuildUpdatedCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).GetCurrentPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).GetCurrentPropertyValueEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).GetCachedPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).GetCachedPropertyValueEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).GetCurrentPatternAs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).GetCachedPatternAs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).GetCurrentPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).GetCachedPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).GetCachedParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).GetCachedChildren(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentLocalizedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentAcceleratorKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentAccessKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentHasKeyboardFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentIsKeyboardFocusable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentIsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentAutomationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentCulture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentIsControlElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentIsContentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentIsPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentNativeWindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentIsOffscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentFrameworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentIsRequiredForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentItemStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentLabeledBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentAriaRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentAriaProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentIsDataValidForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentControllerFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentDescribedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentFlowsTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentProviderDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedLocalizedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedAcceleratorKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedAccessKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedHasKeyboardFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedIsKeyboardFocusable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedIsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedAutomationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedCulture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedIsControlElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedIsContentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedIsPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedNativeWindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedIsOffscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedFrameworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedIsRequiredForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedItemStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedLabeledBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedAriaRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedAriaProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedIsDataValidForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedControllerFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedDescribedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedFlowsTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedProviderDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).GetClickablePoint(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentOptimizeForVisualContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedOptimizeForVisualContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentLiveSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedLiveSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentFlowsFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedFlowsFrom(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).ShowContextMenu() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentIsPeripheral(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedIsPeripheral(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentPositionInSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentSizeOfSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentAnnotationTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentAnnotationObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedPositionInSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedSizeOfSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedAnnotationTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedAnnotationObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentLocalizedLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedLocalizedLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CurrentFullDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).get_CachedFullDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).FindFirstWithOptions(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).FindAllWithOptions(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).FindFirstWithOptionsBuildCache(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).FindAllWithOptionsBuildCache(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement7Impl).GetCurrentMetadataValue(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUIAutomationElement8_115(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 115).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement8_116(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 116).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationElement8(ptr: COpaquePointer) : IUIAutomationElement7(ptr) {
    fun get_CurrentHeadingLevel(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement8_115(ptr, retVal))
    fun get_CurrentHeadingLevel(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentHeadingLevel(retVal?.getPointer(this)) }
    fun get_CachedHeadingLevel(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement8_116(ptr, retVal))
    fun get_CachedHeadingLevel(retVal: CValuesRef<*>?): Int = memScoped { get_CachedHeadingLevel(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c60217du, 0x5411u, 0x4cdeu, 0xbcc01ceda223830cuL)
    }
}

interface IUIAutomationElement8Impl : IUIAutomationElement7Impl {
    fun get_CurrentHeadingLevel(retVal: COpaquePointer?): Int
    fun get_CachedHeadingLevel(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c60217du, 0x5411u, 0x4cdeu, 0xbcc01ceda223830cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8c60217du, 0x5411u, 0x4cdeu, 0xbcc01ceda223830cuL), guidOf(0x204e8572u, 0xcfc3u, 0x4c11u, 0xb0c87da7420750b7uL), guidOf(0x4780d450u, 0x8bcau, 0x4977u, 0xafa5a4a517f555e3uL), guidOf(0x98141c1du, 0xd0eu, 0x4175u, 0xbbe26bff455842a7uL), guidOf(0x3b6e233cu, 0x52fbu, 0x4063u, 0xa4c977c075c2a06buL), guidOf(0x8471df34u, 0xaee0u, 0x4a01u, 0xa7de7db9af12c296uL), guidOf(0x6749c683u, 0xf70du, 0x4487u, 0xa6985f79d55290d6uL), guidOf(0xd22108aau, 0x8ac5u, 0x49a5u, 0x837b37bbb3d7591euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).SetFocus() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).GetRuntimeId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).FindFirst(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).FindAll(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).FindFirstBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).FindAllBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).BuildUpdatedCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).GetCurrentPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).GetCurrentPropertyValueEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).GetCachedPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).GetCachedPropertyValueEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).GetCurrentPatternAs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).GetCachedPatternAs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).GetCurrentPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).GetCachedPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).GetCachedParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).GetCachedChildren(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentLocalizedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentAcceleratorKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentAccessKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentHasKeyboardFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentIsKeyboardFocusable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentIsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentAutomationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentCulture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentIsControlElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentIsContentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentIsPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentNativeWindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentIsOffscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentFrameworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentIsRequiredForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentItemStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentLabeledBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentAriaRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentAriaProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentIsDataValidForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentControllerFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentDescribedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentFlowsTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentProviderDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedLocalizedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedAcceleratorKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedAccessKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedHasKeyboardFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedIsKeyboardFocusable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedIsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedAutomationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedCulture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedIsControlElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedIsContentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedIsPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedNativeWindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedIsOffscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedFrameworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedIsRequiredForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedItemStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedLabeledBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedAriaRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedAriaProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedIsDataValidForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedControllerFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedDescribedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedFlowsTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedProviderDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).GetClickablePoint(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentOptimizeForVisualContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedOptimizeForVisualContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentLiveSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedLiveSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentFlowsFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedFlowsFrom(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).ShowContextMenu() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentIsPeripheral(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedIsPeripheral(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentPositionInSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentSizeOfSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentAnnotationTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentAnnotationObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedPositionInSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedSizeOfSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedAnnotationTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedAnnotationObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentLocalizedLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedLocalizedLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentFullDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedFullDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).FindFirstWithOptions(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).FindAllWithOptions(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).FindFirstWithOptionsBuildCache(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).FindAllWithOptionsBuildCache(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).GetCurrentMetadataValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CurrentHeadingLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement8Impl).get_CachedHeadingLevel(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationElement9_117(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 117).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElement9_118(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 118).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationElement9(ptr: COpaquePointer) : IUIAutomationElement8(ptr) {
    fun get_CurrentIsDialog(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement9_117(ptr, retVal))
    fun get_CurrentIsDialog(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentIsDialog(retVal?.getPointer(this)) }
    fun get_CachedIsDialog(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationElement9_118(ptr, retVal))
    fun get_CachedIsDialog(retVal: CValuesRef<*>?): Int = memScoped { get_CachedIsDialog(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39325facu, 0x39du, 0x440eu, 0xa3a35eb81a5cecc3uL)
    }
}

interface IUIAutomationElement9Impl : IUIAutomationElement8Impl {
    fun get_CurrentIsDialog(retVal: COpaquePointer?): Int
    fun get_CachedIsDialog(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39325facu, 0x39du, 0x440eu, 0xa3a35eb81a5cecc3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x39325facu, 0x39du, 0x440eu, 0xa3a35eb81a5cecc3uL), guidOf(0x8c60217du, 0x5411u, 0x4cdeu, 0xbcc01ceda223830cuL), guidOf(0x204e8572u, 0xcfc3u, 0x4c11u, 0xb0c87da7420750b7uL), guidOf(0x4780d450u, 0x8bcau, 0x4977u, 0xafa5a4a517f555e3uL), guidOf(0x98141c1du, 0xd0eu, 0x4175u, 0xbbe26bff455842a7uL), guidOf(0x3b6e233cu, 0x52fbu, 0x4063u, 0xa4c977c075c2a06buL), guidOf(0x8471df34u, 0xaee0u, 0x4a01u, 0xa7de7db9af12c296uL), guidOf(0x6749c683u, 0xf70du, 0x4487u, 0xa6985f79d55290d6uL), guidOf(0xd22108aau, 0x8ac5u, 0x49a5u, 0x837b37bbb3d7591euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).SetFocus() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).GetRuntimeId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).FindFirst(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).FindAll(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).FindFirstBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).FindAllBuildCache(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).BuildUpdatedCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).GetCurrentPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).GetCurrentPropertyValueEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).GetCachedPropertyValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).GetCachedPropertyValueEx(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).GetCurrentPatternAs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).GetCachedPatternAs(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).GetCurrentPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).GetCachedPattern(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).GetCachedParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).GetCachedChildren(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentLocalizedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentAcceleratorKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentAccessKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentHasKeyboardFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentIsKeyboardFocusable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentIsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentAutomationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentCulture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentIsControlElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentIsContentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentIsPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentNativeWindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentIsOffscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentFrameworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentIsRequiredForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentItemStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentLabeledBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentAriaRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentAriaProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentIsDataValidForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentControllerFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentDescribedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentFlowsTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentProviderDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedProcessId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedLocalizedControlType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedAcceleratorKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedAccessKey(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedHasKeyboardFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedIsKeyboardFocusable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedIsEnabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedAutomationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedHelpText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedCulture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedIsControlElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedIsContentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedIsPassword(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedNativeWindowHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedIsOffscreen(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedOrientation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedFrameworkId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedIsRequiredForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedItemStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedBoundingRectangle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedLabeledBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedAriaRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedAriaProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedIsDataValidForForm(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedControllerFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedDescribedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedFlowsTo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedProviderDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).GetClickablePoint(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentOptimizeForVisualContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedOptimizeForVisualContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentLiveSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedLiveSetting(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentFlowsFrom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedFlowsFrom(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).ShowContextMenu() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentIsPeripheral(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedIsPeripheral(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentPositionInSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentSizeOfSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentAnnotationTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentAnnotationObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedPositionInSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedSizeOfSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedAnnotationTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedAnnotationObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentLocalizedLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedLocalizedLandmarkType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentFullDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedFullDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).FindFirstWithOptions(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).FindAllWithOptions(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).FindFirstWithOptionsBuildCache(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).FindAllWithOptionsBuildCache(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).GetCurrentMetadataValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentHeadingLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedHeadingLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CurrentIsDialog(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElement9Impl).get_CachedIsDialog(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationElementArray_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationElementArray_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IUIAutomationElementArray(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Length(length: CPointer<*>?): Int = checkHresult(abiIUIAutomationElementArray_3(ptr, length))
    fun get_Length(length: CValuesRef<*>?): Int = memScoped { get_Length(length?.getPointer(this)) }
    fun GetElement(index: Int, element: CPointer<*>?): Int = checkHresult(abiIUIAutomationElementArray_4(ptr, index, element))
    fun GetElement(index: Int, element: CValuesRef<*>?): Int = memScoped { GetElement(index, element?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14314595u, 0xb4bcu, 0x4055u, 0x95f258f2e42c9855uL)
    }
}

interface IUIAutomationElementArrayImpl {
    fun get_Length(length: COpaquePointer?): Int
    fun GetElement(index: Int, element: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14314595u, 0xb4bcu, 0x4055u, 0x95f258f2e42c9855uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x14314595u, 0xb4bcu, 0x4055u, 0x95f258f2e42c9855uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementArrayImpl).get_Length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationElementArrayImpl).GetElement(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIAutomationEventHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IUIAutomationEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HandleAutomationEvent(sender: CPointer<*>?, eventId: Int): Int = checkHresult(abiIUIAutomationEventHandler_3(ptr, sender, eventId))
    fun HandleAutomationEvent(sender: CValuesRef<*>?, eventId: Int): Int = memScoped { HandleAutomationEvent(sender?.getPointer(this), eventId) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x146c3c17u, 0xf12eu, 0x4e22u, 0x8c27f894b9b79c69uL)
    }
}

interface IUIAutomationEventHandlerImpl {
    fun HandleAutomationEvent(sender: COpaquePointer?, eventId: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x146c3c17u, 0xf12eu, 0x4e22u, 0x8c27f894b9b79c69uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x146c3c17u, 0xf12eu, 0x4e22u, 0x8c27f894b9b79c69uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IUIAutomationEventHandlerImpl).HandleAutomationEvent(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIAutomationEventHandlerGroup_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIUIAutomationEventHandlerGroup_4(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIUIAutomationEventHandlerGroup_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3), address(a4))

private fun abiIUIAutomationEventHandlerGroup_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIUIAutomationEventHandlerGroup_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), a4)

private fun abiIUIAutomationEventHandlerGroup_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIUIAutomationEventHandlerGroup_9(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

open class IUIAutomationEventHandlerGroup(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddActiveTextPositionChangedEventHandler(scope: Int, cacheRequest: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomationEventHandlerGroup_3(ptr, scope, cacheRequest, handler0))
    fun AddActiveTextPositionChangedEventHandler(scope: Int, cacheRequest: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { AddActiveTextPositionChangedEventHandler(scope, cacheRequest?.getPointer(this), handler0?.getPointer(this)) }
    fun AddAutomationEventHandler(eventId: Int, scope: Int, cacheRequest: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomationEventHandlerGroup_4(ptr, eventId, scope, cacheRequest, handler0))
    fun AddAutomationEventHandler(eventId: Int, scope: Int, cacheRequest: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { AddAutomationEventHandler(eventId, scope, cacheRequest?.getPointer(this), handler0?.getPointer(this)) }
    fun AddChangesEventHandler(scope: Int, changeTypes: CPointer<*>?, changesCount: Int, cacheRequest: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomationEventHandlerGroup_5(ptr, scope, changeTypes, changesCount, cacheRequest, handler0))
    fun AddChangesEventHandler(scope: Int, changeTypes: CValuesRef<*>?, changesCount: Int, cacheRequest: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { AddChangesEventHandler(scope, changeTypes?.getPointer(this), changesCount, cacheRequest?.getPointer(this), handler0?.getPointer(this)) }
    fun AddNotificationEventHandler(scope: Int, cacheRequest: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomationEventHandlerGroup_6(ptr, scope, cacheRequest, handler0))
    fun AddNotificationEventHandler(scope: Int, cacheRequest: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { AddNotificationEventHandler(scope, cacheRequest?.getPointer(this), handler0?.getPointer(this)) }
    fun AddPropertyChangedEventHandler(scope: Int, cacheRequest: CPointer<*>?, handler0: CPointer<*>?, propertyArray: CPointer<*>?, propertyCount: Int): Int = checkHresult(abiIUIAutomationEventHandlerGroup_7(ptr, scope, cacheRequest, handler0, propertyArray, propertyCount))
    fun AddPropertyChangedEventHandler(scope: Int, cacheRequest: CValuesRef<*>?, handler0: CValuesRef<*>?, propertyArray: CValuesRef<*>?, propertyCount: Int): Int = memScoped { AddPropertyChangedEventHandler(scope, cacheRequest?.getPointer(this), handler0?.getPointer(this), propertyArray?.getPointer(this), propertyCount) }
    fun AddStructureChangedEventHandler(scope: Int, cacheRequest: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomationEventHandlerGroup_8(ptr, scope, cacheRequest, handler0))
    fun AddStructureChangedEventHandler(scope: Int, cacheRequest: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { AddStructureChangedEventHandler(scope, cacheRequest?.getPointer(this), handler0?.getPointer(this)) }
    fun AddTextEditTextChangedEventHandler(scope: Int, textEditChangeType: Int, cacheRequest: CPointer<*>?, handler0: CPointer<*>?): Int = checkHresult(abiIUIAutomationEventHandlerGroup_9(ptr, scope, textEditChangeType, cacheRequest, handler0))
    fun AddTextEditTextChangedEventHandler(scope: Int, textEditChangeType: Int, cacheRequest: CValuesRef<*>?, handler0: CValuesRef<*>?): Int = memScoped { AddTextEditTextChangedEventHandler(scope, textEditChangeType, cacheRequest?.getPointer(this), handler0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9ee12f2u, 0xc13bu, 0x4408u, 0x997c639914377f4euL)
    }
}

interface IUIAutomationEventHandlerGroupImpl {
    fun AddActiveTextPositionChangedEventHandler(scope: Int, cacheRequest: COpaquePointer?, handler0: COpaquePointer?): Int
    fun AddAutomationEventHandler(eventId: Int, scope: Int, cacheRequest: COpaquePointer?, handler0: COpaquePointer?): Int
    fun AddChangesEventHandler(scope: Int, changeTypes: COpaquePointer?, changesCount: Int, cacheRequest: COpaquePointer?, handler0: COpaquePointer?): Int
    fun AddNotificationEventHandler(scope: Int, cacheRequest: COpaquePointer?, handler0: COpaquePointer?): Int
    fun AddPropertyChangedEventHandler(scope: Int, cacheRequest: COpaquePointer?, handler0: COpaquePointer?, propertyArray: COpaquePointer?, propertyCount: Int): Int
    fun AddStructureChangedEventHandler(scope: Int, cacheRequest: COpaquePointer?, handler0: COpaquePointer?): Int
    fun AddTextEditTextChangedEventHandler(scope: Int, textEditChangeType: Int, cacheRequest: COpaquePointer?, handler0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9ee12f2u, 0xc13bu, 0x4408u, 0x997c639914377f4euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc9ee12f2u, 0xc13bu, 0x4408u, 0x997c639914377f4euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationEventHandlerGroupImpl).AddActiveTextPositionChangedEventHandler(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationEventHandlerGroupImpl).AddAutomationEventHandler(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomationEventHandlerGroupImpl).AddChangesEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationEventHandlerGroupImpl).AddNotificationEventHandler(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: Int -> implemented(self) { (it as IUIAutomationEventHandlerGroupImpl).AddPropertyChangedEventHandler(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationEventHandlerGroupImpl).AddStructureChangedEventHandler(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationEventHandlerGroupImpl).AddTextEditTextChangedEventHandler(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIUIAutomationExpandCollapsePattern_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAutomationExpandCollapsePattern_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAutomationExpandCollapsePattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationExpandCollapsePattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationExpandCollapsePattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Expand(): Int = checkHresult(abiIUIAutomationExpandCollapsePattern_3(ptr))
    fun Collapse(): Int = checkHresult(abiIUIAutomationExpandCollapsePattern_4(ptr))
    fun get_CurrentExpandCollapseState(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationExpandCollapsePattern_5(ptr, retVal))
    fun get_CurrentExpandCollapseState(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentExpandCollapseState(retVal?.getPointer(this)) }
    fun get_CachedExpandCollapseState(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationExpandCollapsePattern_6(ptr, retVal))
    fun get_CachedExpandCollapseState(retVal: CValuesRef<*>?): Int = memScoped { get_CachedExpandCollapseState(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x619be086u, 0x1f4eu, 0x4ee4u, 0xbafa210128738730uL)
    }
}

interface IUIAutomationExpandCollapsePatternImpl {
    fun Expand(): Int
    fun Collapse(): Int
    fun get_CurrentExpandCollapseState(retVal: COpaquePointer?): Int
    fun get_CachedExpandCollapseState(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x619be086u, 0x1f4eu, 0x4ee4u, 0xbafa210128738730uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x619be086u, 0x1f4eu, 0x4ee4u, 0xbafa210128738730uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationExpandCollapsePatternImpl).Expand() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationExpandCollapsePatternImpl).Collapse() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationExpandCollapsePatternImpl).get_CurrentExpandCollapseState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationExpandCollapsePatternImpl).get_CachedExpandCollapseState(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationFocusChangedEventHandler_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationFocusChangedEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HandleFocusChangedEvent(sender: CPointer<*>?): Int = checkHresult(abiIUIAutomationFocusChangedEventHandler_3(ptr, sender))
    fun HandleFocusChangedEvent(sender: CValuesRef<*>?): Int = memScoped { HandleFocusChangedEvent(sender?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc270f6b5u, 0x5c69u, 0x4290u, 0x97457a7f97169468uL)
    }
}

interface IUIAutomationFocusChangedEventHandlerImpl {
    fun HandleFocusChangedEvent(sender: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc270f6b5u, 0x5c69u, 0x4290u, 0x97457a7f97169468uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc270f6b5u, 0x5c69u, 0x4290u, 0x97457a7f97169468uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationFocusChangedEventHandlerImpl).HandleFocusChangedEvent(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationGridItemPattern_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationGridItemPattern_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationGridItemPattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationGridItemPattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationGridItemPattern_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationGridItemPattern_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationGridItemPattern_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationGridItemPattern_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationGridItemPattern_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationGridItemPattern_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationGridItemPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_CurrentContainingGrid(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationGridItemPattern_3(ptr, retVal))
    fun get_CurrentContainingGrid(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentContainingGrid(retVal?.getPointer(this)) }
    fun get_CurrentRow(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationGridItemPattern_4(ptr, retVal))
    fun get_CurrentRow(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentRow(retVal?.getPointer(this)) }
    fun get_CurrentColumn(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationGridItemPattern_5(ptr, retVal))
    fun get_CurrentColumn(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentColumn(retVal?.getPointer(this)) }
    fun get_CurrentRowSpan(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationGridItemPattern_6(ptr, retVal))
    fun get_CurrentRowSpan(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentRowSpan(retVal?.getPointer(this)) }
    fun get_CurrentColumnSpan(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationGridItemPattern_7(ptr, retVal))
    fun get_CurrentColumnSpan(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentColumnSpan(retVal?.getPointer(this)) }
    fun get_CachedContainingGrid(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationGridItemPattern_8(ptr, retVal))
    fun get_CachedContainingGrid(retVal: CValuesRef<*>?): Int = memScoped { get_CachedContainingGrid(retVal?.getPointer(this)) }
    fun get_CachedRow(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationGridItemPattern_9(ptr, retVal))
    fun get_CachedRow(retVal: CValuesRef<*>?): Int = memScoped { get_CachedRow(retVal?.getPointer(this)) }
    fun get_CachedColumn(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationGridItemPattern_10(ptr, retVal))
    fun get_CachedColumn(retVal: CValuesRef<*>?): Int = memScoped { get_CachedColumn(retVal?.getPointer(this)) }
    fun get_CachedRowSpan(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationGridItemPattern_11(ptr, retVal))
    fun get_CachedRowSpan(retVal: CValuesRef<*>?): Int = memScoped { get_CachedRowSpan(retVal?.getPointer(this)) }
    fun get_CachedColumnSpan(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationGridItemPattern_12(ptr, retVal))
    fun get_CachedColumnSpan(retVal: CValuesRef<*>?): Int = memScoped { get_CachedColumnSpan(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78f8ef57u, 0x66c3u, 0x4e09u, 0xbd7ce79b2004894duL)
    }
}

interface IUIAutomationGridItemPatternImpl {
    fun get_CurrentContainingGrid(retVal: COpaquePointer?): Int
    fun get_CurrentRow(retVal: COpaquePointer?): Int
    fun get_CurrentColumn(retVal: COpaquePointer?): Int
    fun get_CurrentRowSpan(retVal: COpaquePointer?): Int
    fun get_CurrentColumnSpan(retVal: COpaquePointer?): Int
    fun get_CachedContainingGrid(retVal: COpaquePointer?): Int
    fun get_CachedRow(retVal: COpaquePointer?): Int
    fun get_CachedColumn(retVal: COpaquePointer?): Int
    fun get_CachedRowSpan(retVal: COpaquePointer?): Int
    fun get_CachedColumnSpan(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78f8ef57u, 0x66c3u, 0x4e09u, 0xbd7ce79b2004894duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x78f8ef57u, 0x66c3u, 0x4e09u, 0xbd7ce79b2004894duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationGridItemPatternImpl).get_CurrentContainingGrid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationGridItemPatternImpl).get_CurrentRow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationGridItemPatternImpl).get_CurrentColumn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationGridItemPatternImpl).get_CurrentRowSpan(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationGridItemPatternImpl).get_CurrentColumnSpan(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationGridItemPatternImpl).get_CachedContainingGrid(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationGridItemPatternImpl).get_CachedRow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationGridItemPatternImpl).get_CachedColumn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationGridItemPatternImpl).get_CachedRowSpan(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationGridItemPatternImpl).get_CachedColumnSpan(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationGridPattern_3(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIUIAutomationGridPattern_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationGridPattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationGridPattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationGridPattern_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationGridPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetItem(row: Int, column: Int, element: CPointer<*>?): Int = checkHresult(abiIUIAutomationGridPattern_3(ptr, row, column, element))
    fun GetItem(row: Int, column: Int, element: CValuesRef<*>?): Int = memScoped { GetItem(row, column, element?.getPointer(this)) }
    fun get_CurrentRowCount(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationGridPattern_4(ptr, retVal))
    fun get_CurrentRowCount(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentRowCount(retVal?.getPointer(this)) }
    fun get_CurrentColumnCount(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationGridPattern_5(ptr, retVal))
    fun get_CurrentColumnCount(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentColumnCount(retVal?.getPointer(this)) }
    fun get_CachedRowCount(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationGridPattern_6(ptr, retVal))
    fun get_CachedRowCount(retVal: CValuesRef<*>?): Int = memScoped { get_CachedRowCount(retVal?.getPointer(this)) }
    fun get_CachedColumnCount(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationGridPattern_7(ptr, retVal))
    fun get_CachedColumnCount(retVal: CValuesRef<*>?): Int = memScoped { get_CachedColumnCount(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x414c3cdcu, 0x856bu, 0x4f5bu, 0x85383131c6302550uL)
    }
}

interface IUIAutomationGridPatternImpl {
    fun GetItem(row: Int, column: Int, element: COpaquePointer?): Int
    fun get_CurrentRowCount(retVal: COpaquePointer?): Int
    fun get_CurrentColumnCount(retVal: COpaquePointer?): Int
    fun get_CachedRowCount(retVal: COpaquePointer?): Int
    fun get_CachedColumnCount(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x414c3cdcu, 0x856bu, 0x4f5bu, 0x85383131c6302550uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x414c3cdcu, 0x856bu, 0x4f5bu, 0x85383131c6302550uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationGridPatternImpl).GetItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationGridPatternImpl).get_CurrentRowCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationGridPatternImpl).get_CurrentColumnCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationGridPatternImpl).get_CachedRowCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationGridPatternImpl).get_CachedColumnCount(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationInvokePattern_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IUIAutomationInvokePattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Invoke(): Int = checkHresult(abiIUIAutomationInvokePattern_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb377fbeu, 0x8ea6u, 0x46d5u, 0x9c736499642d3059uL)
    }
}

interface IUIAutomationInvokePatternImpl {
    fun Invoke(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb377fbeu, 0x8ea6u, 0x46d5u, 0x9c736499642d3059uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfb377fbeu, 0x8ea6u, 0x46d5u, 0x9c736499642d3059uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationInvokePatternImpl).Invoke() } },
            ))
        }
    }
}

private fun abiIUIAutomationItemContainerPattern_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CValue<windows.win32.system.variant.VARIANT>, a3: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a3)) }

open class IUIAutomationItemContainerPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FindItemByProperty(pStartAfter: CPointer<*>?, propertyId: Int, value0: CValue<windows.win32.system.variant.VARIANT>, pFound: CPointer<*>?): Int = checkHresult(abiIUIAutomationItemContainerPattern_3(ptr, pStartAfter, propertyId, value0, pFound))
    fun FindItemByProperty(pStartAfter: CValuesRef<*>?, propertyId: Int, value0: CValue<windows.win32.system.variant.VARIANT>, pFound: CValuesRef<*>?): Int = memScoped { FindItemByProperty(pStartAfter?.getPointer(this), propertyId, value0, pFound?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc690fdb2u, 0x27a8u, 0x423cu, 0x812d429773c9084euL)
    }
}

interface IUIAutomationItemContainerPatternImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc690fdb2u, 0x27a8u, 0x423cu, 0x812d429773c9084euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc690fdb2u, 0x27a8u, 0x423cu, 0x812d429773c9084euL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIUIAutomationLegacyIAccessiblePattern_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomationLegacyIAccessiblePattern_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAutomationLegacyIAccessiblePattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationLegacyIAccessiblePattern_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationLegacyIAccessiblePattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Select(flagsSelect: Int): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_3(ptr, flagsSelect))
    fun DoDefaultAction(): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_4(ptr))
    fun SetValue(szValue: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_5(ptr, szValue))
    fun SetValue(szValue: CValuesRef<*>?): Int = memScoped { SetValue(szValue?.getPointer(this)) }
    fun get_CurrentChildId(pRetVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_6(ptr, pRetVal))
    fun get_CurrentChildId(pRetVal: CValuesRef<*>?): Int = memScoped { get_CurrentChildId(pRetVal?.getPointer(this)) }
    fun get_CurrentName(pszName: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_7(ptr, pszName))
    fun get_CurrentName(pszName: CValuesRef<*>?): Int = memScoped { get_CurrentName(pszName?.getPointer(this)) }
    fun get_CurrentValue(pszValue: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_8(ptr, pszValue))
    fun get_CurrentValue(pszValue: CValuesRef<*>?): Int = memScoped { get_CurrentValue(pszValue?.getPointer(this)) }
    fun get_CurrentDescription(pszDescription: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_9(ptr, pszDescription))
    fun get_CurrentDescription(pszDescription: CValuesRef<*>?): Int = memScoped { get_CurrentDescription(pszDescription?.getPointer(this)) }
    fun get_CurrentRole(pdwRole: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_10(ptr, pdwRole))
    fun get_CurrentRole(pdwRole: CValuesRef<*>?): Int = memScoped { get_CurrentRole(pdwRole?.getPointer(this)) }
    fun get_CurrentState(pdwState: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_11(ptr, pdwState))
    fun get_CurrentState(pdwState: CValuesRef<*>?): Int = memScoped { get_CurrentState(pdwState?.getPointer(this)) }
    fun get_CurrentHelp(pszHelp: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_12(ptr, pszHelp))
    fun get_CurrentHelp(pszHelp: CValuesRef<*>?): Int = memScoped { get_CurrentHelp(pszHelp?.getPointer(this)) }
    fun get_CurrentKeyboardShortcut(pszKeyboardShortcut: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_13(ptr, pszKeyboardShortcut))
    fun get_CurrentKeyboardShortcut(pszKeyboardShortcut: CValuesRef<*>?): Int = memScoped { get_CurrentKeyboardShortcut(pszKeyboardShortcut?.getPointer(this)) }
    fun GetCurrentSelection(pvarSelectedChildren: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_14(ptr, pvarSelectedChildren))
    fun GetCurrentSelection(pvarSelectedChildren: CValuesRef<*>?): Int = memScoped { GetCurrentSelection(pvarSelectedChildren?.getPointer(this)) }
    fun get_CurrentDefaultAction(pszDefaultAction: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_15(ptr, pszDefaultAction))
    fun get_CurrentDefaultAction(pszDefaultAction: CValuesRef<*>?): Int = memScoped { get_CurrentDefaultAction(pszDefaultAction?.getPointer(this)) }
    fun get_CachedChildId(pRetVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_16(ptr, pRetVal))
    fun get_CachedChildId(pRetVal: CValuesRef<*>?): Int = memScoped { get_CachedChildId(pRetVal?.getPointer(this)) }
    fun get_CachedName(pszName: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_17(ptr, pszName))
    fun get_CachedName(pszName: CValuesRef<*>?): Int = memScoped { get_CachedName(pszName?.getPointer(this)) }
    fun get_CachedValue(pszValue: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_18(ptr, pszValue))
    fun get_CachedValue(pszValue: CValuesRef<*>?): Int = memScoped { get_CachedValue(pszValue?.getPointer(this)) }
    fun get_CachedDescription(pszDescription: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_19(ptr, pszDescription))
    fun get_CachedDescription(pszDescription: CValuesRef<*>?): Int = memScoped { get_CachedDescription(pszDescription?.getPointer(this)) }
    fun get_CachedRole(pdwRole: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_20(ptr, pdwRole))
    fun get_CachedRole(pdwRole: CValuesRef<*>?): Int = memScoped { get_CachedRole(pdwRole?.getPointer(this)) }
    fun get_CachedState(pdwState: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_21(ptr, pdwState))
    fun get_CachedState(pdwState: CValuesRef<*>?): Int = memScoped { get_CachedState(pdwState?.getPointer(this)) }
    fun get_CachedHelp(pszHelp: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_22(ptr, pszHelp))
    fun get_CachedHelp(pszHelp: CValuesRef<*>?): Int = memScoped { get_CachedHelp(pszHelp?.getPointer(this)) }
    fun get_CachedKeyboardShortcut(pszKeyboardShortcut: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_23(ptr, pszKeyboardShortcut))
    fun get_CachedKeyboardShortcut(pszKeyboardShortcut: CValuesRef<*>?): Int = memScoped { get_CachedKeyboardShortcut(pszKeyboardShortcut?.getPointer(this)) }
    fun GetCachedSelection(pvarSelectedChildren: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_24(ptr, pvarSelectedChildren))
    fun GetCachedSelection(pvarSelectedChildren: CValuesRef<*>?): Int = memScoped { GetCachedSelection(pvarSelectedChildren?.getPointer(this)) }
    fun get_CachedDefaultAction(pszDefaultAction: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_25(ptr, pszDefaultAction))
    fun get_CachedDefaultAction(pszDefaultAction: CValuesRef<*>?): Int = memScoped { get_CachedDefaultAction(pszDefaultAction?.getPointer(this)) }
    fun GetIAccessible(ppAccessible: CPointer<*>?): Int = checkHresult(abiIUIAutomationLegacyIAccessiblePattern_26(ptr, ppAccessible))
    fun GetIAccessible(ppAccessible: CValuesRef<*>?): Int = memScoped { GetIAccessible(ppAccessible?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x828055adu, 0x355bu, 0x4435u, 0x86d53b51c14a9b1buL)
    }
}

interface IUIAutomationLegacyIAccessiblePatternImpl {
    fun Select(flagsSelect: Int): Int
    fun DoDefaultAction(): Int
    fun SetValue(szValue: COpaquePointer?): Int
    fun get_CurrentChildId(pRetVal: COpaquePointer?): Int
    fun get_CurrentName(pszName: COpaquePointer?): Int
    fun get_CurrentValue(pszValue: COpaquePointer?): Int
    fun get_CurrentDescription(pszDescription: COpaquePointer?): Int
    fun get_CurrentRole(pdwRole: COpaquePointer?): Int
    fun get_CurrentState(pdwState: COpaquePointer?): Int
    fun get_CurrentHelp(pszHelp: COpaquePointer?): Int
    fun get_CurrentKeyboardShortcut(pszKeyboardShortcut: COpaquePointer?): Int
    fun GetCurrentSelection(pvarSelectedChildren: COpaquePointer?): Int
    fun get_CurrentDefaultAction(pszDefaultAction: COpaquePointer?): Int
    fun get_CachedChildId(pRetVal: COpaquePointer?): Int
    fun get_CachedName(pszName: COpaquePointer?): Int
    fun get_CachedValue(pszValue: COpaquePointer?): Int
    fun get_CachedDescription(pszDescription: COpaquePointer?): Int
    fun get_CachedRole(pdwRole: COpaquePointer?): Int
    fun get_CachedState(pdwState: COpaquePointer?): Int
    fun get_CachedHelp(pszHelp: COpaquePointer?): Int
    fun get_CachedKeyboardShortcut(pszKeyboardShortcut: COpaquePointer?): Int
    fun GetCachedSelection(pvarSelectedChildren: COpaquePointer?): Int
    fun get_CachedDefaultAction(pszDefaultAction: COpaquePointer?): Int
    fun GetIAccessible(ppAccessible: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x828055adu, 0x355bu, 0x4435u, 0x86d53b51c14a9b1buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x828055adu, 0x355bu, 0x4435u, 0x86d53b51c14a9b1buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).Select(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).DoDefaultAction() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).SetValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).get_CurrentChildId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).get_CurrentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).get_CurrentValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).get_CurrentDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).get_CurrentRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).get_CurrentState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).get_CurrentHelp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).get_CurrentKeyboardShortcut(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).GetCurrentSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).get_CurrentDefaultAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).get_CachedChildId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).get_CachedName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).get_CachedValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).get_CachedDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).get_CachedRole(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).get_CachedState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).get_CachedHelp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).get_CachedKeyboardShortcut(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).GetCachedSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).get_CachedDefaultAction(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationLegacyIAccessiblePatternImpl).GetIAccessible(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationMultipleViewPattern_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAutomationMultipleViewPattern_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomationMultipleViewPattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationMultipleViewPattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationMultipleViewPattern_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationMultipleViewPattern_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationMultipleViewPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetViewName(view: Int, name: CPointer<*>?): Int = checkHresult(abiIUIAutomationMultipleViewPattern_3(ptr, view, name))
    fun GetViewName(view: Int, name: CValuesRef<*>?): Int = memScoped { GetViewName(view, name?.getPointer(this)) }
    fun SetCurrentView(view: Int): Int = checkHresult(abiIUIAutomationMultipleViewPattern_4(ptr, view))
    fun get_CurrentCurrentView(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationMultipleViewPattern_5(ptr, retVal))
    fun get_CurrentCurrentView(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentCurrentView(retVal?.getPointer(this)) }
    fun GetCurrentSupportedViews(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationMultipleViewPattern_6(ptr, retVal))
    fun GetCurrentSupportedViews(retVal: CValuesRef<*>?): Int = memScoped { GetCurrentSupportedViews(retVal?.getPointer(this)) }
    fun get_CachedCurrentView(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationMultipleViewPattern_7(ptr, retVal))
    fun get_CachedCurrentView(retVal: CValuesRef<*>?): Int = memScoped { get_CachedCurrentView(retVal?.getPointer(this)) }
    fun GetCachedSupportedViews(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationMultipleViewPattern_8(ptr, retVal))
    fun GetCachedSupportedViews(retVal: CValuesRef<*>?): Int = memScoped { GetCachedSupportedViews(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d253c91u, 0x1dc5u, 0x4bb5u, 0xb18fade16fa495e8uL)
    }
}

interface IUIAutomationMultipleViewPatternImpl {
    fun GetViewName(view: Int, name: COpaquePointer?): Int
    fun SetCurrentView(view: Int): Int
    fun get_CurrentCurrentView(retVal: COpaquePointer?): Int
    fun GetCurrentSupportedViews(retVal: COpaquePointer?): Int
    fun get_CachedCurrentView(retVal: COpaquePointer?): Int
    fun GetCachedSupportedViews(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d253c91u, 0x1dc5u, 0x4bb5u, 0xb18fade16fa495e8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8d253c91u, 0x1dc5u, 0x4bb5u, 0xb18fade16fa495e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationMultipleViewPatternImpl).GetViewName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationMultipleViewPatternImpl).SetCurrentView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationMultipleViewPatternImpl).get_CurrentCurrentView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationMultipleViewPatternImpl).GetCurrentSupportedViews(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationMultipleViewPatternImpl).get_CachedCurrentView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationMultipleViewPatternImpl).GetCachedSupportedViews(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationNotCondition_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationNotCondition(ptr: COpaquePointer) : IUIAutomationCondition(ptr) {
    fun GetChild(condition: CPointer<*>?): Int = checkHresult(abiIUIAutomationNotCondition_3(ptr, condition))
    fun GetChild(condition: CValuesRef<*>?): Int = memScoped { GetChild(condition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf528b657u, 0x847bu, 0x498cu, 0x8896d52b565407a1uL)
    }
}

interface IUIAutomationNotConditionImpl : IUIAutomationConditionImpl {
    fun GetChild(condition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf528b657u, 0x847bu, 0x498cu, 0x8896d52b565407a1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf528b657u, 0x847bu, 0x498cu, 0x8896d52b565407a1uL), guidOf(0x352ffba8u, 0x973u, 0x437cu, 0xa61ff64cafd81df9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationNotConditionImpl).GetChild(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationNotificationEventHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), address(a4))

open class IUIAutomationNotificationEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HandleNotificationEvent(sender: CPointer<*>?, notificationKind: Int, notificationProcessing: Int, displayString: CPointer<*>?, activityId: CPointer<*>?): Int = checkHresult(abiIUIAutomationNotificationEventHandler_3(ptr, sender, notificationKind, notificationProcessing, displayString, activityId))
    fun HandleNotificationEvent(sender: CValuesRef<*>?, notificationKind: Int, notificationProcessing: Int, displayString: CValuesRef<*>?, activityId: CValuesRef<*>?): Int = memScoped { HandleNotificationEvent(sender?.getPointer(this), notificationKind, notificationProcessing, displayString?.getPointer(this), activityId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7cb2637u, 0xe6c2u, 0x4d0cu, 0x85de4948c02175c7uL)
    }
}

interface IUIAutomationNotificationEventHandlerImpl {
    fun HandleNotificationEvent(sender: COpaquePointer?, notificationKind: Int, notificationProcessing: Int, displayString: COpaquePointer?, activityId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7cb2637u, 0xe6c2u, 0x4d0cu, 0x85de4948c02175c7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc7cb2637u, 0xe6c2u, 0x4d0cu, 0x85de4948c02175c7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IUIAutomationNotificationEventHandlerImpl).HandleNotificationEvent(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIUIAutomationObjectModelPattern_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationObjectModelPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetUnderlyingObjectModel(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationObjectModelPattern_3(ptr, retVal))
    fun GetUnderlyingObjectModel(retVal: CValuesRef<*>?): Int = memScoped { GetUnderlyingObjectModel(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71c284b3u, 0xc14du, 0x4d14u, 0x981e19751b0d756duL)
    }
}

interface IUIAutomationObjectModelPatternImpl {
    fun GetUnderlyingObjectModel(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71c284b3u, 0xc14du, 0x4d14u, 0x981e19751b0d756duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x71c284b3u, 0xc14du, 0x4d14u, 0x981e19751b0d756duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationObjectModelPatternImpl).GetUnderlyingObjectModel(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationOrCondition_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationOrCondition_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationOrCondition_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationOrCondition(ptr: COpaquePointer) : IUIAutomationCondition(ptr) {
    fun get_ChildCount(childCount: CPointer<*>?): Int = checkHresult(abiIUIAutomationOrCondition_3(ptr, childCount))
    fun get_ChildCount(childCount: CValuesRef<*>?): Int = memScoped { get_ChildCount(childCount?.getPointer(this)) }
    fun GetChildrenAsNativeArray(childArray: CPointer<*>?, childArrayCount: CPointer<*>?): Int = checkHresult(abiIUIAutomationOrCondition_4(ptr, childArray, childArrayCount))
    fun GetChildrenAsNativeArray(childArray: CValuesRef<*>?, childArrayCount: CValuesRef<*>?): Int = memScoped { GetChildrenAsNativeArray(childArray?.getPointer(this), childArrayCount?.getPointer(this)) }
    fun GetChildren(childArray: CPointer<*>?): Int = checkHresult(abiIUIAutomationOrCondition_5(ptr, childArray))
    fun GetChildren(childArray: CValuesRef<*>?): Int = memScoped { GetChildren(childArray?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8753f032u, 0x3db1u, 0x47b5u, 0xa1fc6e34a266c712uL)
    }
}

interface IUIAutomationOrConditionImpl : IUIAutomationConditionImpl {
    fun get_ChildCount(childCount: COpaquePointer?): Int
    fun GetChildrenAsNativeArray(childArray: COpaquePointer?, childArrayCount: COpaquePointer?): Int
    fun GetChildren(childArray: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8753f032u, 0x3db1u, 0x47b5u, 0xa1fc6e34a266c712uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8753f032u, 0x3db1u, 0x47b5u, 0xa1fc6e34a266c712uL), guidOf(0x352ffba8u, 0x973u, 0x437cu, 0xa61ff64cafd81df9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationOrConditionImpl).get_ChildCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationOrConditionImpl).GetChildrenAsNativeArray(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationOrConditionImpl).GetChildren(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationPatternHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationPatternHandler_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt())

open class IUIAutomationPatternHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateClientWrapper(pPatternInstance: CPointer<*>?, pClientWrapper: CPointer<*>?): Int = checkHresult(abiIUIAutomationPatternHandler_3(ptr, pPatternInstance, pClientWrapper))
    fun CreateClientWrapper(pPatternInstance: CValuesRef<*>?, pClientWrapper: CValuesRef<*>?): Int = memScoped { CreateClientWrapper(pPatternInstance?.getPointer(this), pClientWrapper?.getPointer(this)) }
    fun Dispatch(pTarget: CPointer<*>?, index: UInt, pParams: CPointer<*>?, cParams: UInt): Int = checkHresult(abiIUIAutomationPatternHandler_4(ptr, pTarget, index, pParams, cParams))
    fun Dispatch(pTarget: CValuesRef<*>?, index: UInt, pParams: CValuesRef<*>?, cParams: UInt): Int = memScoped { Dispatch(pTarget?.getPointer(this), index, pParams?.getPointer(this), cParams) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd97022f3u, 0xa947u, 0x465eu, 0x8b2aac4315fa54e8uL)
    }
}

interface IUIAutomationPatternHandlerImpl {
    fun CreateClientWrapper(pPatternInstance: COpaquePointer?, pClientWrapper: COpaquePointer?): Int
    fun Dispatch(pTarget: COpaquePointer?, index: UInt, pParams: COpaquePointer?, cParams: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd97022f3u, 0xa947u, 0x465eu, 0x8b2aac4315fa54e8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd97022f3u, 0xa947u, 0x465eu, 0x8b2aac4315fa54e8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationPatternHandlerImpl).CreateClientWrapper(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IUIAutomationPatternHandlerImpl).Dispatch(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIUIAutomationPatternInstance_3(self: COpaquePointer?, a0: UInt, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, a2, address(a3))

private fun abiIUIAutomationPatternInstance_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

open class IUIAutomationPatternInstance(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperty(index: UInt, cached: Int, type: Int, pPtr: CPointer<*>?): Int = checkHresult(abiIUIAutomationPatternInstance_3(ptr, index, cached, type, pPtr))
    fun GetProperty(index: UInt, cached: Int, type: Int, pPtr: CValuesRef<*>?): Int = memScoped { GetProperty(index, cached, type, pPtr?.getPointer(this)) }
    fun CallMethod(index: UInt, pParams: CPointer<*>?, cParams: UInt): Int = checkHresult(abiIUIAutomationPatternInstance_4(ptr, index, pParams, cParams))
    fun CallMethod(index: UInt, pParams: CValuesRef<*>?, cParams: UInt): Int = memScoped { CallMethod(index, pParams?.getPointer(this), cParams) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc03a7fe4u, 0x9431u, 0x409fu, 0xbed8ae7c2299bc8duL)
    }
}

interface IUIAutomationPatternInstanceImpl {
    fun GetProperty(index: UInt, cached: Int, type: Int, pPtr: COpaquePointer?): Int
    fun CallMethod(index: UInt, pParams: COpaquePointer?, cParams: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc03a7fe4u, 0x9431u, 0x409fu, 0xbed8ae7c2299bc8duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc03a7fe4u, 0x9431u, 0x409fu, 0xbed8ae7c2299bc8duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationPatternInstanceImpl).GetProperty(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IUIAutomationPatternInstanceImpl).CallMethod(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUIAutomationPropertyChangedEventHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IUIAutomationPropertyChangedEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HandlePropertyChangedEvent(sender: CPointer<*>?, propertyId: Int, newValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIUIAutomationPropertyChangedEventHandler_3(ptr, sender, propertyId, newValue))
    fun HandlePropertyChangedEvent(sender: CValuesRef<*>?, propertyId: Int, newValue: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { HandlePropertyChangedEvent(sender?.getPointer(this), propertyId, newValue) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40cd37d4u, 0xc756u, 0x4b0cu, 0x8c6fbddfeeb13b50uL)
    }
}

interface IUIAutomationPropertyChangedEventHandlerImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40cd37d4u, 0xc756u, 0x4b0cu, 0x8c6fbddfeeb13b50uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x40cd37d4u, 0xc756u, 0x4b0cu, 0x8c6fbddfeeb13b50uL)), listOf(
                null,
            ))
        }
    }
}

private fun abiIUIAutomationPropertyCondition_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationPropertyCondition_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationPropertyCondition_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationPropertyCondition(ptr: COpaquePointer) : IUIAutomationCondition(ptr) {
    fun get_PropertyId(propertyId: CPointer<*>?): Int = checkHresult(abiIUIAutomationPropertyCondition_3(ptr, propertyId))
    fun get_PropertyId(propertyId: CValuesRef<*>?): Int = memScoped { get_PropertyId(propertyId?.getPointer(this)) }
    fun get_PropertyValue(propertyValue: CPointer<*>?): Int = checkHresult(abiIUIAutomationPropertyCondition_4(ptr, propertyValue))
    fun get_PropertyValue(propertyValue: CValuesRef<*>?): Int = memScoped { get_PropertyValue(propertyValue?.getPointer(this)) }
    fun get_PropertyConditionFlags(flags: CPointer<*>?): Int = checkHresult(abiIUIAutomationPropertyCondition_5(ptr, flags))
    fun get_PropertyConditionFlags(flags: CValuesRef<*>?): Int = memScoped { get_PropertyConditionFlags(flags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99ebf2cbu, 0x5578u, 0x4267u, 0x9ad4afd6ea77e94buL)
    }
}

interface IUIAutomationPropertyConditionImpl : IUIAutomationConditionImpl {
    fun get_PropertyId(propertyId: COpaquePointer?): Int
    fun get_PropertyValue(propertyValue: COpaquePointer?): Int
    fun get_PropertyConditionFlags(flags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99ebf2cbu, 0x5578u, 0x4267u, 0x9ad4afd6ea77e94buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x99ebf2cbu, 0x5578u, 0x4267u, 0x9ad4afd6ea77e94buL), guidOf(0x352ffba8u, 0x973u, 0x437cu, 0xa61ff64cafd81df9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationPropertyConditionImpl).get_PropertyId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationPropertyConditionImpl).get_PropertyValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationPropertyConditionImpl).get_PropertyConditionFlags(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationProxyFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIUIAutomationProxyFactory_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationProxyFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateProvider(hwnd: CPointer<*>?, idObject: Int, idChild: Int, provider: CPointer<*>?): Int = checkHresult(abiIUIAutomationProxyFactory_3(ptr, hwnd, idObject, idChild, provider))
    fun CreateProvider(hwnd: CValuesRef<*>?, idObject: Int, idChild: Int, provider: CValuesRef<*>?): Int = memScoped { CreateProvider(hwnd?.getPointer(this), idObject, idChild, provider?.getPointer(this)) }
    fun get_ProxyFactoryId(factoryId: CPointer<*>?): Int = checkHresult(abiIUIAutomationProxyFactory_4(ptr, factoryId))
    fun get_ProxyFactoryId(factoryId: CValuesRef<*>?): Int = memScoped { get_ProxyFactoryId(factoryId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85b94ecdu, 0x849du, 0x42b6u, 0xb94dd6db23fdf5a4uL)
    }
}

interface IUIAutomationProxyFactoryImpl {
    fun CreateProvider(hwnd: COpaquePointer?, idObject: Int, idChild: Int, provider: COpaquePointer?): Int
    fun get_ProxyFactoryId(factoryId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85b94ecdu, 0x849du, 0x42b6u, 0xb94dd6db23fdf5a4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85b94ecdu, 0x849du, 0x42b6u, 0xb94dd6db23fdf5a4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryImpl).CreateProvider(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryImpl).get_ProxyFactoryId(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationProxyFactoryEntry_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationProxyFactoryEntry_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationProxyFactoryEntry_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationProxyFactoryEntry_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationProxyFactoryEntry_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationProxyFactoryEntry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationProxyFactoryEntry_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationProxyFactoryEntry_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationProxyFactoryEntry_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomationProxyFactoryEntry_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomationProxyFactoryEntry_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomationProxyFactoryEntry_14(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIUIAutomationProxyFactoryEntry_15(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class IUIAutomationProxyFactoryEntry(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_ProxyFactory(factory: CPointer<*>?): Int = checkHresult(abiIUIAutomationProxyFactoryEntry_3(ptr, factory))
    fun get_ProxyFactory(factory: CValuesRef<*>?): Int = memScoped { get_ProxyFactory(factory?.getPointer(this)) }
    fun get_ClassName(className: CPointer<*>?): Int = checkHresult(abiIUIAutomationProxyFactoryEntry_4(ptr, className))
    fun get_ClassName(className: CValuesRef<*>?): Int = memScoped { get_ClassName(className?.getPointer(this)) }
    fun get_ImageName(imageName: CPointer<*>?): Int = checkHresult(abiIUIAutomationProxyFactoryEntry_5(ptr, imageName))
    fun get_ImageName(imageName: CValuesRef<*>?): Int = memScoped { get_ImageName(imageName?.getPointer(this)) }
    fun get_AllowSubstringMatch(allowSubstringMatch: CPointer<*>?): Int = checkHresult(abiIUIAutomationProxyFactoryEntry_6(ptr, allowSubstringMatch))
    fun get_AllowSubstringMatch(allowSubstringMatch: CValuesRef<*>?): Int = memScoped { get_AllowSubstringMatch(allowSubstringMatch?.getPointer(this)) }
    fun get_CanCheckBaseClass(canCheckBaseClass: CPointer<*>?): Int = checkHresult(abiIUIAutomationProxyFactoryEntry_7(ptr, canCheckBaseClass))
    fun get_CanCheckBaseClass(canCheckBaseClass: CValuesRef<*>?): Int = memScoped { get_CanCheckBaseClass(canCheckBaseClass?.getPointer(this)) }
    fun get_NeedsAdviseEvents(adviseEvents: CPointer<*>?): Int = checkHresult(abiIUIAutomationProxyFactoryEntry_8(ptr, adviseEvents))
    fun get_NeedsAdviseEvents(adviseEvents: CValuesRef<*>?): Int = memScoped { get_NeedsAdviseEvents(adviseEvents?.getPointer(this)) }
    fun put_ClassName(className: CPointer<*>?): Int = checkHresult(abiIUIAutomationProxyFactoryEntry_9(ptr, className))
    fun put_ClassName(className: CValuesRef<*>?): Int = memScoped { put_ClassName(className?.getPointer(this)) }
    fun put_ImageName(imageName: CPointer<*>?): Int = checkHresult(abiIUIAutomationProxyFactoryEntry_10(ptr, imageName))
    fun put_ImageName(imageName: CValuesRef<*>?): Int = memScoped { put_ImageName(imageName?.getPointer(this)) }
    fun put_AllowSubstringMatch(allowSubstringMatch: Int): Int = checkHresult(abiIUIAutomationProxyFactoryEntry_11(ptr, allowSubstringMatch))
    fun put_CanCheckBaseClass(canCheckBaseClass: Int): Int = checkHresult(abiIUIAutomationProxyFactoryEntry_12(ptr, canCheckBaseClass))
    fun put_NeedsAdviseEvents(adviseEvents: Int): Int = checkHresult(abiIUIAutomationProxyFactoryEntry_13(ptr, adviseEvents))
    fun SetWinEventsForAutomationEvent(eventId: Int, propertyId: Int, winEvents: CPointer<*>?): Int = checkHresult(abiIUIAutomationProxyFactoryEntry_14(ptr, eventId, propertyId, winEvents))
    fun SetWinEventsForAutomationEvent(eventId: Int, propertyId: Int, winEvents: CValuesRef<*>?): Int = memScoped { SetWinEventsForAutomationEvent(eventId, propertyId, winEvents?.getPointer(this)) }
    fun GetWinEventsForAutomationEvent(eventId: Int, propertyId: Int, winEvents: CPointer<*>?): Int = checkHresult(abiIUIAutomationProxyFactoryEntry_15(ptr, eventId, propertyId, winEvents))
    fun GetWinEventsForAutomationEvent(eventId: Int, propertyId: Int, winEvents: CValuesRef<*>?): Int = memScoped { GetWinEventsForAutomationEvent(eventId, propertyId, winEvents?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd50e472eu, 0xb64bu, 0x490cu, 0xbca1d30696f9f289uL)
    }
}

interface IUIAutomationProxyFactoryEntryImpl {
    fun get_ProxyFactory(factory: COpaquePointer?): Int
    fun get_ClassName(className: COpaquePointer?): Int
    fun get_ImageName(imageName: COpaquePointer?): Int
    fun get_AllowSubstringMatch(allowSubstringMatch: COpaquePointer?): Int
    fun get_CanCheckBaseClass(canCheckBaseClass: COpaquePointer?): Int
    fun get_NeedsAdviseEvents(adviseEvents: COpaquePointer?): Int
    fun put_ClassName(className: COpaquePointer?): Int
    fun put_ImageName(imageName: COpaquePointer?): Int
    fun put_AllowSubstringMatch(allowSubstringMatch: Int): Int
    fun put_CanCheckBaseClass(canCheckBaseClass: Int): Int
    fun put_NeedsAdviseEvents(adviseEvents: Int): Int
    fun SetWinEventsForAutomationEvent(eventId: Int, propertyId: Int, winEvents: COpaquePointer?): Int
    fun GetWinEventsForAutomationEvent(eventId: Int, propertyId: Int, winEvents: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd50e472eu, 0xb64bu, 0x490cu, 0xbca1d30696f9f289uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd50e472eu, 0xb64bu, 0x490cu, 0xbca1d30696f9f289uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryEntryImpl).get_ProxyFactory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryEntryImpl).get_ClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryEntryImpl).get_ImageName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryEntryImpl).get_AllowSubstringMatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryEntryImpl).get_CanCheckBaseClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryEntryImpl).get_NeedsAdviseEvents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryEntryImpl).put_ClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryEntryImpl).put_ImageName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationProxyFactoryEntryImpl).put_AllowSubstringMatch(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationProxyFactoryEntryImpl).put_CanCheckBaseClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationProxyFactoryEntryImpl).put_NeedsAdviseEvents(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryEntryImpl).SetWinEventsForAutomationEvent(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryEntryImpl).GetWinEventsForAutomationEvent(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUIAutomationProxyFactoryMapping_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationProxyFactoryMapping_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationProxyFactoryMapping_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUIAutomationProxyFactoryMapping_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationProxyFactoryMapping_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUIAutomationProxyFactoryMapping_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUIAutomationProxyFactoryMapping_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUIAutomationProxyFactoryMapping_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAutomationProxyFactoryMapping_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IUIAutomationProxyFactoryMapping(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Count(count: CPointer<*>?): Int = checkHresult(abiIUIAutomationProxyFactoryMapping_3(ptr, count))
    fun get_Count(count: CValuesRef<*>?): Int = memScoped { get_Count(count?.getPointer(this)) }
    fun GetTable(table: CPointer<*>?): Int = checkHresult(abiIUIAutomationProxyFactoryMapping_4(ptr, table))
    fun GetTable(table: CValuesRef<*>?): Int = memScoped { GetTable(table?.getPointer(this)) }
    fun GetEntry(index: UInt, entry: CPointer<*>?): Int = checkHresult(abiIUIAutomationProxyFactoryMapping_5(ptr, index, entry))
    fun GetEntry(index: UInt, entry: CValuesRef<*>?): Int = memScoped { GetEntry(index, entry?.getPointer(this)) }
    fun SetTable(factoryList: CPointer<*>?): Int = checkHresult(abiIUIAutomationProxyFactoryMapping_6(ptr, factoryList))
    fun SetTable(factoryList: CValuesRef<*>?): Int = memScoped { SetTable(factoryList?.getPointer(this)) }
    fun InsertEntries(before: UInt, factoryList: CPointer<*>?): Int = checkHresult(abiIUIAutomationProxyFactoryMapping_7(ptr, before, factoryList))
    fun InsertEntries(before: UInt, factoryList: CValuesRef<*>?): Int = memScoped { InsertEntries(before, factoryList?.getPointer(this)) }
    fun InsertEntry(before: UInt, factory: CPointer<*>?): Int = checkHresult(abiIUIAutomationProxyFactoryMapping_8(ptr, before, factory))
    fun InsertEntry(before: UInt, factory: CValuesRef<*>?): Int = memScoped { InsertEntry(before, factory?.getPointer(this)) }
    fun RemoveEntry(index: UInt): Int = checkHresult(abiIUIAutomationProxyFactoryMapping_9(ptr, index))
    fun ClearTable(): Int = checkHresult(abiIUIAutomationProxyFactoryMapping_10(ptr))
    fun RestoreDefaultTable(): Int = checkHresult(abiIUIAutomationProxyFactoryMapping_11(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e31e18u, 0x872du, 0x4873u, 0x93d11e541ec133fduL)
    }
}

interface IUIAutomationProxyFactoryMappingImpl {
    fun get_Count(count: COpaquePointer?): Int
    fun GetTable(table: COpaquePointer?): Int
    fun GetEntry(index: UInt, entry: COpaquePointer?): Int
    fun SetTable(factoryList: COpaquePointer?): Int
    fun InsertEntries(before: UInt, factoryList: COpaquePointer?): Int
    fun InsertEntry(before: UInt, factory: COpaquePointer?): Int
    fun RemoveEntry(index: UInt): Int
    fun ClearTable(): Int
    fun RestoreDefaultTable(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e31e18u, 0x872du, 0x4873u, 0x93d11e541ec133fduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9e31e18u, 0x872du, 0x4873u, 0x93d11e541ec133fduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryMappingImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryMappingImpl).GetTable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryMappingImpl).GetEntry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryMappingImpl).SetTable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryMappingImpl).InsertEntries(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryMappingImpl).InsertEntry(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IUIAutomationProxyFactoryMappingImpl).RemoveEntry(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryMappingImpl).ClearTable() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationProxyFactoryMappingImpl).RestoreDefaultTable() } },
            ))
        }
    }
}

private fun abiIUIAutomationRangeValuePattern_3(self: COpaquePointer?, a0: Double): Int = method(self, 3).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomationRangeValuePattern_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationRangeValuePattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationRangeValuePattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationRangeValuePattern_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationRangeValuePattern_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationRangeValuePattern_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationRangeValuePattern_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationRangeValuePattern_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationRangeValuePattern_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationRangeValuePattern_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationRangeValuePattern_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationRangeValuePattern_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationRangeValuePattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetValue(`val`: Double): Int = checkHresult(abiIUIAutomationRangeValuePattern_3(ptr, `val`))
    fun get_CurrentValue(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationRangeValuePattern_4(ptr, retVal))
    fun get_CurrentValue(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentValue(retVal?.getPointer(this)) }
    fun get_CurrentIsReadOnly(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationRangeValuePattern_5(ptr, retVal))
    fun get_CurrentIsReadOnly(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentIsReadOnly(retVal?.getPointer(this)) }
    fun get_CurrentMaximum(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationRangeValuePattern_6(ptr, retVal))
    fun get_CurrentMaximum(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentMaximum(retVal?.getPointer(this)) }
    fun get_CurrentMinimum(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationRangeValuePattern_7(ptr, retVal))
    fun get_CurrentMinimum(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentMinimum(retVal?.getPointer(this)) }
    fun get_CurrentLargeChange(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationRangeValuePattern_8(ptr, retVal))
    fun get_CurrentLargeChange(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentLargeChange(retVal?.getPointer(this)) }
    fun get_CurrentSmallChange(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationRangeValuePattern_9(ptr, retVal))
    fun get_CurrentSmallChange(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentSmallChange(retVal?.getPointer(this)) }
    fun get_CachedValue(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationRangeValuePattern_10(ptr, retVal))
    fun get_CachedValue(retVal: CValuesRef<*>?): Int = memScoped { get_CachedValue(retVal?.getPointer(this)) }
    fun get_CachedIsReadOnly(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationRangeValuePattern_11(ptr, retVal))
    fun get_CachedIsReadOnly(retVal: CValuesRef<*>?): Int = memScoped { get_CachedIsReadOnly(retVal?.getPointer(this)) }
    fun get_CachedMaximum(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationRangeValuePattern_12(ptr, retVal))
    fun get_CachedMaximum(retVal: CValuesRef<*>?): Int = memScoped { get_CachedMaximum(retVal?.getPointer(this)) }
    fun get_CachedMinimum(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationRangeValuePattern_13(ptr, retVal))
    fun get_CachedMinimum(retVal: CValuesRef<*>?): Int = memScoped { get_CachedMinimum(retVal?.getPointer(this)) }
    fun get_CachedLargeChange(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationRangeValuePattern_14(ptr, retVal))
    fun get_CachedLargeChange(retVal: CValuesRef<*>?): Int = memScoped { get_CachedLargeChange(retVal?.getPointer(this)) }
    fun get_CachedSmallChange(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationRangeValuePattern_15(ptr, retVal))
    fun get_CachedSmallChange(retVal: CValuesRef<*>?): Int = memScoped { get_CachedSmallChange(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59213f4fu, 0x7346u, 0x49e5u, 0xb12080555987a148uL)
    }
}

interface IUIAutomationRangeValuePatternImpl {
    fun SetValue(`val`: Double): Int
    fun get_CurrentValue(retVal: COpaquePointer?): Int
    fun get_CurrentIsReadOnly(retVal: COpaquePointer?): Int
    fun get_CurrentMaximum(retVal: COpaquePointer?): Int
    fun get_CurrentMinimum(retVal: COpaquePointer?): Int
    fun get_CurrentLargeChange(retVal: COpaquePointer?): Int
    fun get_CurrentSmallChange(retVal: COpaquePointer?): Int
    fun get_CachedValue(retVal: COpaquePointer?): Int
    fun get_CachedIsReadOnly(retVal: COpaquePointer?): Int
    fun get_CachedMaximum(retVal: COpaquePointer?): Int
    fun get_CachedMinimum(retVal: COpaquePointer?): Int
    fun get_CachedLargeChange(retVal: COpaquePointer?): Int
    fun get_CachedSmallChange(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59213f4fu, 0x7346u, 0x49e5u, 0xb12080555987a148uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x59213f4fu, 0x7346u, 0x49e5u, 0xb12080555987a148uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAutomationRangeValuePatternImpl).SetValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationRangeValuePatternImpl).get_CurrentValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationRangeValuePatternImpl).get_CurrentIsReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationRangeValuePatternImpl).get_CurrentMaximum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationRangeValuePatternImpl).get_CurrentMinimum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationRangeValuePatternImpl).get_CurrentLargeChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationRangeValuePatternImpl).get_CurrentSmallChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationRangeValuePatternImpl).get_CachedValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationRangeValuePatternImpl).get_CachedIsReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationRangeValuePatternImpl).get_CachedMaximum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationRangeValuePatternImpl).get_CachedMinimum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationRangeValuePatternImpl).get_CachedLargeChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationRangeValuePatternImpl).get_CachedSmallChange(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationRegistrar_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationRegistrar_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationRegistrar_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), a5.toInt(), address(a6))

open class IUIAutomationRegistrar(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterProperty(property: CPointer<*>?, propertyId: CPointer<*>?): Int = checkHresult(abiIUIAutomationRegistrar_3(ptr, property, propertyId))
    fun RegisterProperty(property: CValuesRef<*>?, propertyId: CValuesRef<*>?): Int = memScoped { RegisterProperty(property?.getPointer(this), propertyId?.getPointer(this)) }
    fun RegisterEvent(event: CPointer<*>?, eventId: CPointer<*>?): Int = checkHresult(abiIUIAutomationRegistrar_4(ptr, event, eventId))
    fun RegisterEvent(event: CValuesRef<*>?, eventId: CValuesRef<*>?): Int = memScoped { RegisterEvent(event?.getPointer(this), eventId?.getPointer(this)) }
    fun RegisterPattern(pattern: CPointer<*>?, pPatternId: CPointer<*>?, pPatternAvailablePropertyId: CPointer<*>?, propertyIdCount: UInt, pPropertyIds: CPointer<*>?, eventIdCount: UInt, pEventIds: CPointer<*>?): Int = checkHresult(abiIUIAutomationRegistrar_5(ptr, pattern, pPatternId, pPatternAvailablePropertyId, propertyIdCount, pPropertyIds, eventIdCount, pEventIds))
    fun RegisterPattern(pattern: CValuesRef<*>?, pPatternId: CValuesRef<*>?, pPatternAvailablePropertyId: CValuesRef<*>?, propertyIdCount: UInt, pPropertyIds: CValuesRef<*>?, eventIdCount: UInt, pEventIds: CValuesRef<*>?): Int = memScoped { RegisterPattern(pattern?.getPointer(this), pPatternId?.getPointer(this), pPatternAvailablePropertyId?.getPointer(this), propertyIdCount, pPropertyIds?.getPointer(this), eventIdCount, pEventIds?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8609c4ecu, 0x4a1au, 0x4d88u, 0xa3575a66e060e1cfuL)
    }
}

interface IUIAutomationRegistrarImpl {
    fun RegisterProperty(property: COpaquePointer?, propertyId: COpaquePointer?): Int
    fun RegisterEvent(event: COpaquePointer?, eventId: COpaquePointer?): Int
    fun RegisterPattern(pattern: COpaquePointer?, pPatternId: COpaquePointer?, pPatternAvailablePropertyId: COpaquePointer?, propertyIdCount: UInt, pPropertyIds: COpaquePointer?, eventIdCount: UInt, pEventIds: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8609c4ecu, 0x4a1au, 0x4d88u, 0xa3575a66e060e1cfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8609c4ecu, 0x4a1au, 0x4d88u, 0xa3575a66e060e1cfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationRegistrarImpl).RegisterProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationRegistrarImpl).RegisterEvent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IUIAutomationRegistrarImpl).RegisterPattern(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIUIAutomationScrollItemPattern_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IUIAutomationScrollItemPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ScrollIntoView(): Int = checkHresult(abiIUIAutomationScrollItemPattern_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb488300fu, 0xd015u, 0x4f19u, 0x9c29bb595e3645efuL)
    }
}

interface IUIAutomationScrollItemPatternImpl {
    fun ScrollIntoView(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb488300fu, 0xd015u, 0x4f19u, 0x9c29bb595e3645efuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb488300fu, 0xd015u, 0x4f19u, 0x9c29bb595e3645efuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationScrollItemPatternImpl).ScrollIntoView() } },
            ))
        }
    }
}

private fun abiIUIAutomationScrollPattern_3(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIUIAutomationScrollPattern_4(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 4).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiIUIAutomationScrollPattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationScrollPattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationScrollPattern_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationScrollPattern_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationScrollPattern_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationScrollPattern_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationScrollPattern_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationScrollPattern_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationScrollPattern_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationScrollPattern_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationScrollPattern_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationScrollPattern_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationScrollPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Scroll(horizontalAmount: Int, verticalAmount: Int): Int = checkHresult(abiIUIAutomationScrollPattern_3(ptr, horizontalAmount, verticalAmount))
    fun SetScrollPercent(horizontalPercent: Double, verticalPercent: Double): Int = checkHresult(abiIUIAutomationScrollPattern_4(ptr, horizontalPercent, verticalPercent))
    fun get_CurrentHorizontalScrollPercent(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationScrollPattern_5(ptr, retVal))
    fun get_CurrentHorizontalScrollPercent(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentHorizontalScrollPercent(retVal?.getPointer(this)) }
    fun get_CurrentVerticalScrollPercent(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationScrollPattern_6(ptr, retVal))
    fun get_CurrentVerticalScrollPercent(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentVerticalScrollPercent(retVal?.getPointer(this)) }
    fun get_CurrentHorizontalViewSize(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationScrollPattern_7(ptr, retVal))
    fun get_CurrentHorizontalViewSize(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentHorizontalViewSize(retVal?.getPointer(this)) }
    fun get_CurrentVerticalViewSize(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationScrollPattern_8(ptr, retVal))
    fun get_CurrentVerticalViewSize(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentVerticalViewSize(retVal?.getPointer(this)) }
    fun get_CurrentHorizontallyScrollable(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationScrollPattern_9(ptr, retVal))
    fun get_CurrentHorizontallyScrollable(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentHorizontallyScrollable(retVal?.getPointer(this)) }
    fun get_CurrentVerticallyScrollable(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationScrollPattern_10(ptr, retVal))
    fun get_CurrentVerticallyScrollable(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentVerticallyScrollable(retVal?.getPointer(this)) }
    fun get_CachedHorizontalScrollPercent(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationScrollPattern_11(ptr, retVal))
    fun get_CachedHorizontalScrollPercent(retVal: CValuesRef<*>?): Int = memScoped { get_CachedHorizontalScrollPercent(retVal?.getPointer(this)) }
    fun get_CachedVerticalScrollPercent(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationScrollPattern_12(ptr, retVal))
    fun get_CachedVerticalScrollPercent(retVal: CValuesRef<*>?): Int = memScoped { get_CachedVerticalScrollPercent(retVal?.getPointer(this)) }
    fun get_CachedHorizontalViewSize(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationScrollPattern_13(ptr, retVal))
    fun get_CachedHorizontalViewSize(retVal: CValuesRef<*>?): Int = memScoped { get_CachedHorizontalViewSize(retVal?.getPointer(this)) }
    fun get_CachedVerticalViewSize(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationScrollPattern_14(ptr, retVal))
    fun get_CachedVerticalViewSize(retVal: CValuesRef<*>?): Int = memScoped { get_CachedVerticalViewSize(retVal?.getPointer(this)) }
    fun get_CachedHorizontallyScrollable(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationScrollPattern_15(ptr, retVal))
    fun get_CachedHorizontallyScrollable(retVal: CValuesRef<*>?): Int = memScoped { get_CachedHorizontallyScrollable(retVal?.getPointer(this)) }
    fun get_CachedVerticallyScrollable(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationScrollPattern_16(ptr, retVal))
    fun get_CachedVerticallyScrollable(retVal: CValuesRef<*>?): Int = memScoped { get_CachedVerticallyScrollable(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88f4d42au, 0xe881u, 0x459du, 0xa77c73bbbb7e02dcuL)
    }
}

interface IUIAutomationScrollPatternImpl {
    fun Scroll(horizontalAmount: Int, verticalAmount: Int): Int
    fun SetScrollPercent(horizontalPercent: Double, verticalPercent: Double): Int
    fun get_CurrentHorizontalScrollPercent(retVal: COpaquePointer?): Int
    fun get_CurrentVerticalScrollPercent(retVal: COpaquePointer?): Int
    fun get_CurrentHorizontalViewSize(retVal: COpaquePointer?): Int
    fun get_CurrentVerticalViewSize(retVal: COpaquePointer?): Int
    fun get_CurrentHorizontallyScrollable(retVal: COpaquePointer?): Int
    fun get_CurrentVerticallyScrollable(retVal: COpaquePointer?): Int
    fun get_CachedHorizontalScrollPercent(retVal: COpaquePointer?): Int
    fun get_CachedVerticalScrollPercent(retVal: COpaquePointer?): Int
    fun get_CachedHorizontalViewSize(retVal: COpaquePointer?): Int
    fun get_CachedVerticalViewSize(retVal: COpaquePointer?): Int
    fun get_CachedHorizontallyScrollable(retVal: COpaquePointer?): Int
    fun get_CachedVerticallyScrollable(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88f4d42au, 0xe881u, 0x459du, 0xa77c73bbbb7e02dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x88f4d42au, 0xe881u, 0x459du, 0xa77c73bbbb7e02dcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IUIAutomationScrollPatternImpl).Scroll(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double -> implemented(self) { (it as IUIAutomationScrollPatternImpl).SetScrollPercent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationScrollPatternImpl).get_CurrentHorizontalScrollPercent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationScrollPatternImpl).get_CurrentVerticalScrollPercent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationScrollPatternImpl).get_CurrentHorizontalViewSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationScrollPatternImpl).get_CurrentVerticalViewSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationScrollPatternImpl).get_CurrentHorizontallyScrollable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationScrollPatternImpl).get_CurrentVerticallyScrollable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationScrollPatternImpl).get_CachedHorizontalScrollPercent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationScrollPatternImpl).get_CachedVerticalScrollPercent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationScrollPatternImpl).get_CachedHorizontalViewSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationScrollPatternImpl).get_CachedVerticalViewSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationScrollPatternImpl).get_CachedHorizontallyScrollable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationScrollPatternImpl).get_CachedVerticallyScrollable(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationSelectionItemPattern_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAutomationSelectionItemPattern_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAutomationSelectionItemPattern_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAutomationSelectionItemPattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSelectionItemPattern_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSelectionItemPattern_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSelectionItemPattern_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationSelectionItemPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Select(): Int = checkHresult(abiIUIAutomationSelectionItemPattern_3(ptr))
    fun AddToSelection(): Int = checkHresult(abiIUIAutomationSelectionItemPattern_4(ptr))
    fun RemoveFromSelection(): Int = checkHresult(abiIUIAutomationSelectionItemPattern_5(ptr))
    fun get_CurrentIsSelected(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSelectionItemPattern_6(ptr, retVal))
    fun get_CurrentIsSelected(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentIsSelected(retVal?.getPointer(this)) }
    fun get_CurrentSelectionContainer(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSelectionItemPattern_7(ptr, retVal))
    fun get_CurrentSelectionContainer(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentSelectionContainer(retVal?.getPointer(this)) }
    fun get_CachedIsSelected(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSelectionItemPattern_8(ptr, retVal))
    fun get_CachedIsSelected(retVal: CValuesRef<*>?): Int = memScoped { get_CachedIsSelected(retVal?.getPointer(this)) }
    fun get_CachedSelectionContainer(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSelectionItemPattern_9(ptr, retVal))
    fun get_CachedSelectionContainer(retVal: CValuesRef<*>?): Int = memScoped { get_CachedSelectionContainer(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8efa66au, 0xfdau, 0x421au, 0x919438021f3578eauL)
    }
}

interface IUIAutomationSelectionItemPatternImpl {
    fun Select(): Int
    fun AddToSelection(): Int
    fun RemoveFromSelection(): Int
    fun get_CurrentIsSelected(retVal: COpaquePointer?): Int
    fun get_CurrentSelectionContainer(retVal: COpaquePointer?): Int
    fun get_CachedIsSelected(retVal: COpaquePointer?): Int
    fun get_CachedSelectionContainer(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8efa66au, 0xfdau, 0x421au, 0x919438021f3578eauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa8efa66au, 0xfdau, 0x421au, 0x919438021f3578eauL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionItemPatternImpl).Select() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionItemPatternImpl).AddToSelection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionItemPatternImpl).RemoveFromSelection() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionItemPatternImpl).get_CurrentIsSelected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionItemPatternImpl).get_CurrentSelectionContainer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionItemPatternImpl).get_CachedIsSelected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionItemPatternImpl).get_CachedSelectionContainer(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationSelectionPattern_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSelectionPattern_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSelectionPattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSelectionPattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSelectionPattern_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSelectionPattern_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationSelectionPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrentSelection(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSelectionPattern_3(ptr, retVal))
    fun GetCurrentSelection(retVal: CValuesRef<*>?): Int = memScoped { GetCurrentSelection(retVal?.getPointer(this)) }
    fun get_CurrentCanSelectMultiple(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSelectionPattern_4(ptr, retVal))
    fun get_CurrentCanSelectMultiple(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentCanSelectMultiple(retVal?.getPointer(this)) }
    fun get_CurrentIsSelectionRequired(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSelectionPattern_5(ptr, retVal))
    fun get_CurrentIsSelectionRequired(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentIsSelectionRequired(retVal?.getPointer(this)) }
    fun GetCachedSelection(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSelectionPattern_6(ptr, retVal))
    fun GetCachedSelection(retVal: CValuesRef<*>?): Int = memScoped { GetCachedSelection(retVal?.getPointer(this)) }
    fun get_CachedCanSelectMultiple(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSelectionPattern_7(ptr, retVal))
    fun get_CachedCanSelectMultiple(retVal: CValuesRef<*>?): Int = memScoped { get_CachedCanSelectMultiple(retVal?.getPointer(this)) }
    fun get_CachedIsSelectionRequired(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSelectionPattern_8(ptr, retVal))
    fun get_CachedIsSelectionRequired(retVal: CValuesRef<*>?): Int = memScoped { get_CachedIsSelectionRequired(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ed5202eu, 0xb2acu, 0x47a6u, 0xb6384b0bf140d78euL)
    }
}

interface IUIAutomationSelectionPatternImpl {
    fun GetCurrentSelection(retVal: COpaquePointer?): Int
    fun get_CurrentCanSelectMultiple(retVal: COpaquePointer?): Int
    fun get_CurrentIsSelectionRequired(retVal: COpaquePointer?): Int
    fun GetCachedSelection(retVal: COpaquePointer?): Int
    fun get_CachedCanSelectMultiple(retVal: COpaquePointer?): Int
    fun get_CachedIsSelectionRequired(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ed5202eu, 0xb2acu, 0x47a6u, 0xb6384b0bf140d78euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5ed5202eu, 0xb2acu, 0x47a6u, 0xb6384b0bf140d78euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPatternImpl).GetCurrentSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPatternImpl).get_CurrentCanSelectMultiple(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPatternImpl).get_CurrentIsSelectionRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPatternImpl).GetCachedSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPatternImpl).get_CachedCanSelectMultiple(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPatternImpl).get_CachedIsSelectionRequired(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationSelectionPattern2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSelectionPattern2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSelectionPattern2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSelectionPattern2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSelectionPattern2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSelectionPattern2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSelectionPattern2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSelectionPattern2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationSelectionPattern2(ptr: COpaquePointer) : IUIAutomationSelectionPattern(ptr) {
    fun get_CurrentFirstSelectedItem(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSelectionPattern2_9(ptr, retVal))
    fun get_CurrentFirstSelectedItem(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentFirstSelectedItem(retVal?.getPointer(this)) }
    fun get_CurrentLastSelectedItem(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSelectionPattern2_10(ptr, retVal))
    fun get_CurrentLastSelectedItem(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentLastSelectedItem(retVal?.getPointer(this)) }
    fun get_CurrentCurrentSelectedItem(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSelectionPattern2_11(ptr, retVal))
    fun get_CurrentCurrentSelectedItem(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentCurrentSelectedItem(retVal?.getPointer(this)) }
    fun get_CurrentItemCount(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSelectionPattern2_12(ptr, retVal))
    fun get_CurrentItemCount(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentItemCount(retVal?.getPointer(this)) }
    fun get_CachedFirstSelectedItem(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSelectionPattern2_13(ptr, retVal))
    fun get_CachedFirstSelectedItem(retVal: CValuesRef<*>?): Int = memScoped { get_CachedFirstSelectedItem(retVal?.getPointer(this)) }
    fun get_CachedLastSelectedItem(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSelectionPattern2_14(ptr, retVal))
    fun get_CachedLastSelectedItem(retVal: CValuesRef<*>?): Int = memScoped { get_CachedLastSelectedItem(retVal?.getPointer(this)) }
    fun get_CachedCurrentSelectedItem(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSelectionPattern2_15(ptr, retVal))
    fun get_CachedCurrentSelectedItem(retVal: CValuesRef<*>?): Int = memScoped { get_CachedCurrentSelectedItem(retVal?.getPointer(this)) }
    fun get_CachedItemCount(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSelectionPattern2_16(ptr, retVal))
    fun get_CachedItemCount(retVal: CValuesRef<*>?): Int = memScoped { get_CachedItemCount(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x532bfaeu, 0xc011u, 0x4e32u, 0xa3436d642d798555uL)
    }
}

interface IUIAutomationSelectionPattern2Impl : IUIAutomationSelectionPatternImpl {
    fun get_CurrentFirstSelectedItem(retVal: COpaquePointer?): Int
    fun get_CurrentLastSelectedItem(retVal: COpaquePointer?): Int
    fun get_CurrentCurrentSelectedItem(retVal: COpaquePointer?): Int
    fun get_CurrentItemCount(retVal: COpaquePointer?): Int
    fun get_CachedFirstSelectedItem(retVal: COpaquePointer?): Int
    fun get_CachedLastSelectedItem(retVal: COpaquePointer?): Int
    fun get_CachedCurrentSelectedItem(retVal: COpaquePointer?): Int
    fun get_CachedItemCount(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x532bfaeu, 0xc011u, 0x4e32u, 0xa3436d642d798555uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x532bfaeu, 0xc011u, 0x4e32u, 0xa3436d642d798555uL), guidOf(0x5ed5202eu, 0xb2acu, 0x47a6u, 0xb6384b0bf140d78euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPattern2Impl).GetCurrentSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPattern2Impl).get_CurrentCanSelectMultiple(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPattern2Impl).get_CurrentIsSelectionRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPattern2Impl).GetCachedSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPattern2Impl).get_CachedCanSelectMultiple(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPattern2Impl).get_CachedIsSelectionRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPattern2Impl).get_CurrentFirstSelectedItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPattern2Impl).get_CurrentLastSelectedItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPattern2Impl).get_CurrentCurrentSelectedItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPattern2Impl).get_CurrentItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPattern2Impl).get_CachedFirstSelectedItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPattern2Impl).get_CachedLastSelectedItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPattern2Impl).get_CachedCurrentSelectedItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSelectionPattern2Impl).get_CachedItemCount(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationSpreadsheetItemPattern_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSpreadsheetItemPattern_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSpreadsheetItemPattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSpreadsheetItemPattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSpreadsheetItemPattern_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationSpreadsheetItemPattern_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationSpreadsheetItemPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_CurrentFormula(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSpreadsheetItemPattern_3(ptr, retVal))
    fun get_CurrentFormula(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentFormula(retVal?.getPointer(this)) }
    fun GetCurrentAnnotationObjects(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSpreadsheetItemPattern_4(ptr, retVal))
    fun GetCurrentAnnotationObjects(retVal: CValuesRef<*>?): Int = memScoped { GetCurrentAnnotationObjects(retVal?.getPointer(this)) }
    fun GetCurrentAnnotationTypes(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSpreadsheetItemPattern_5(ptr, retVal))
    fun GetCurrentAnnotationTypes(retVal: CValuesRef<*>?): Int = memScoped { GetCurrentAnnotationTypes(retVal?.getPointer(this)) }
    fun get_CachedFormula(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSpreadsheetItemPattern_6(ptr, retVal))
    fun get_CachedFormula(retVal: CValuesRef<*>?): Int = memScoped { get_CachedFormula(retVal?.getPointer(this)) }
    fun GetCachedAnnotationObjects(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSpreadsheetItemPattern_7(ptr, retVal))
    fun GetCachedAnnotationObjects(retVal: CValuesRef<*>?): Int = memScoped { GetCachedAnnotationObjects(retVal?.getPointer(this)) }
    fun GetCachedAnnotationTypes(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationSpreadsheetItemPattern_8(ptr, retVal))
    fun GetCachedAnnotationTypes(retVal: CValuesRef<*>?): Int = memScoped { GetCachedAnnotationTypes(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d4fb86cu, 0x8d34u, 0x40e1u, 0x8e8362c15204e335uL)
    }
}

interface IUIAutomationSpreadsheetItemPatternImpl {
    fun get_CurrentFormula(retVal: COpaquePointer?): Int
    fun GetCurrentAnnotationObjects(retVal: COpaquePointer?): Int
    fun GetCurrentAnnotationTypes(retVal: COpaquePointer?): Int
    fun get_CachedFormula(retVal: COpaquePointer?): Int
    fun GetCachedAnnotationObjects(retVal: COpaquePointer?): Int
    fun GetCachedAnnotationTypes(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d4fb86cu, 0x8d34u, 0x40e1u, 0x8e8362c15204e335uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7d4fb86cu, 0x8d34u, 0x40e1u, 0x8e8362c15204e335uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSpreadsheetItemPatternImpl).get_CurrentFormula(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSpreadsheetItemPatternImpl).GetCurrentAnnotationObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSpreadsheetItemPatternImpl).GetCurrentAnnotationTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSpreadsheetItemPatternImpl).get_CachedFormula(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSpreadsheetItemPatternImpl).GetCachedAnnotationObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationSpreadsheetItemPatternImpl).GetCachedAnnotationTypes(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationSpreadsheetPattern_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUIAutomationSpreadsheetPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetItemByName(name: CPointer<*>?, element: CPointer<*>?): Int = checkHresult(abiIUIAutomationSpreadsheetPattern_3(ptr, name, element))
    fun GetItemByName(name: CValuesRef<*>?, element: CValuesRef<*>?): Int = memScoped { GetItemByName(name?.getPointer(this), element?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7517a7c8u, 0xfaaeu, 0x4de9u, 0x9f0829b91e8595c1uL)
    }
}

interface IUIAutomationSpreadsheetPatternImpl {
    fun GetItemByName(name: COpaquePointer?, element: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7517a7c8u, 0xfaaeu, 0x4de9u, 0x9f0829b91e8595c1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7517a7c8u, 0xfaaeu, 0x4de9u, 0x9f0829b91e8595c1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationSpreadsheetPatternImpl).GetItemByName(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIAutomationStructureChangedEventHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

open class IUIAutomationStructureChangedEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HandleStructureChangedEvent(sender: CPointer<*>?, changeType: Int, runtimeId: CPointer<*>?): Int = checkHresult(abiIUIAutomationStructureChangedEventHandler_3(ptr, sender, changeType, runtimeId))
    fun HandleStructureChangedEvent(sender: CValuesRef<*>?, changeType: Int, runtimeId: CValuesRef<*>?): Int = memScoped { HandleStructureChangedEvent(sender?.getPointer(this), changeType, runtimeId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe81d1b4eu, 0x11c5u, 0x42f8u, 0x9754e7036c79f054uL)
    }
}

interface IUIAutomationStructureChangedEventHandlerImpl {
    fun HandleStructureChangedEvent(sender: COpaquePointer?, changeType: Int, runtimeId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe81d1b4eu, 0x11c5u, 0x42f8u, 0x9754e7036c79f054uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe81d1b4eu, 0x11c5u, 0x42f8u, 0x9754e7036c79f054uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationStructureChangedEventHandlerImpl).HandleStructureChangedEvent(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUIAutomationStylesPattern_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationStylesPattern_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationStylesPattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationStylesPattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationStylesPattern_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationStylesPattern_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationStylesPattern_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationStylesPattern_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationStylesPattern_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationStylesPattern_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationStylesPattern_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationStylesPattern_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationStylesPattern_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationStylesPattern_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationStylesPattern_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationStylesPattern_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUIAutomationStylesPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_CurrentStyleId(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationStylesPattern_3(ptr, retVal))
    fun get_CurrentStyleId(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentStyleId(retVal?.getPointer(this)) }
    fun get_CurrentStyleName(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationStylesPattern_4(ptr, retVal))
    fun get_CurrentStyleName(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentStyleName(retVal?.getPointer(this)) }
    fun get_CurrentFillColor(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationStylesPattern_5(ptr, retVal))
    fun get_CurrentFillColor(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentFillColor(retVal?.getPointer(this)) }
    fun get_CurrentFillPatternStyle(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationStylesPattern_6(ptr, retVal))
    fun get_CurrentFillPatternStyle(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentFillPatternStyle(retVal?.getPointer(this)) }
    fun get_CurrentShape(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationStylesPattern_7(ptr, retVal))
    fun get_CurrentShape(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentShape(retVal?.getPointer(this)) }
    fun get_CurrentFillPatternColor(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationStylesPattern_8(ptr, retVal))
    fun get_CurrentFillPatternColor(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentFillPatternColor(retVal?.getPointer(this)) }
    fun get_CurrentExtendedProperties(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationStylesPattern_9(ptr, retVal))
    fun get_CurrentExtendedProperties(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentExtendedProperties(retVal?.getPointer(this)) }
    fun GetCurrentExtendedPropertiesAsArray(propertyArray: CPointer<*>?, propertyCount: CPointer<*>?): Int = checkHresult(abiIUIAutomationStylesPattern_10(ptr, propertyArray, propertyCount))
    fun GetCurrentExtendedPropertiesAsArray(propertyArray: CValuesRef<*>?, propertyCount: CValuesRef<*>?): Int = memScoped { GetCurrentExtendedPropertiesAsArray(propertyArray?.getPointer(this), propertyCount?.getPointer(this)) }
    fun get_CachedStyleId(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationStylesPattern_11(ptr, retVal))
    fun get_CachedStyleId(retVal: CValuesRef<*>?): Int = memScoped { get_CachedStyleId(retVal?.getPointer(this)) }
    fun get_CachedStyleName(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationStylesPattern_12(ptr, retVal))
    fun get_CachedStyleName(retVal: CValuesRef<*>?): Int = memScoped { get_CachedStyleName(retVal?.getPointer(this)) }
    fun get_CachedFillColor(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationStylesPattern_13(ptr, retVal))
    fun get_CachedFillColor(retVal: CValuesRef<*>?): Int = memScoped { get_CachedFillColor(retVal?.getPointer(this)) }
    fun get_CachedFillPatternStyle(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationStylesPattern_14(ptr, retVal))
    fun get_CachedFillPatternStyle(retVal: CValuesRef<*>?): Int = memScoped { get_CachedFillPatternStyle(retVal?.getPointer(this)) }
    fun get_CachedShape(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationStylesPattern_15(ptr, retVal))
    fun get_CachedShape(retVal: CValuesRef<*>?): Int = memScoped { get_CachedShape(retVal?.getPointer(this)) }
    fun get_CachedFillPatternColor(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationStylesPattern_16(ptr, retVal))
    fun get_CachedFillPatternColor(retVal: CValuesRef<*>?): Int = memScoped { get_CachedFillPatternColor(retVal?.getPointer(this)) }
    fun get_CachedExtendedProperties(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationStylesPattern_17(ptr, retVal))
    fun get_CachedExtendedProperties(retVal: CValuesRef<*>?): Int = memScoped { get_CachedExtendedProperties(retVal?.getPointer(this)) }
    fun GetCachedExtendedPropertiesAsArray(propertyArray: CPointer<*>?, propertyCount: CPointer<*>?): Int = checkHresult(abiIUIAutomationStylesPattern_18(ptr, propertyArray, propertyCount))
    fun GetCachedExtendedPropertiesAsArray(propertyArray: CValuesRef<*>?, propertyCount: CValuesRef<*>?): Int = memScoped { GetCachedExtendedPropertiesAsArray(propertyArray?.getPointer(this), propertyCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85b5f0a2u, 0xbd79u, 0x484au, 0xad2b388c9838d5fbuL)
    }
}

interface IUIAutomationStylesPatternImpl {
    fun get_CurrentStyleId(retVal: COpaquePointer?): Int
    fun get_CurrentStyleName(retVal: COpaquePointer?): Int
    fun get_CurrentFillColor(retVal: COpaquePointer?): Int
    fun get_CurrentFillPatternStyle(retVal: COpaquePointer?): Int
    fun get_CurrentShape(retVal: COpaquePointer?): Int
    fun get_CurrentFillPatternColor(retVal: COpaquePointer?): Int
    fun get_CurrentExtendedProperties(retVal: COpaquePointer?): Int
    fun GetCurrentExtendedPropertiesAsArray(propertyArray: COpaquePointer?, propertyCount: COpaquePointer?): Int
    fun get_CachedStyleId(retVal: COpaquePointer?): Int
    fun get_CachedStyleName(retVal: COpaquePointer?): Int
    fun get_CachedFillColor(retVal: COpaquePointer?): Int
    fun get_CachedFillPatternStyle(retVal: COpaquePointer?): Int
    fun get_CachedShape(retVal: COpaquePointer?): Int
    fun get_CachedFillPatternColor(retVal: COpaquePointer?): Int
    fun get_CachedExtendedProperties(retVal: COpaquePointer?): Int
    fun GetCachedExtendedPropertiesAsArray(propertyArray: COpaquePointer?, propertyCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85b5f0a2u, 0xbd79u, 0x484au, 0xad2b388c9838d5fbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85b5f0a2u, 0xbd79u, 0x484au, 0xad2b388c9838d5fbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationStylesPatternImpl).get_CurrentStyleId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationStylesPatternImpl).get_CurrentStyleName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationStylesPatternImpl).get_CurrentFillColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationStylesPatternImpl).get_CurrentFillPatternStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationStylesPatternImpl).get_CurrentShape(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationStylesPatternImpl).get_CurrentFillPatternColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationStylesPatternImpl).get_CurrentExtendedProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationStylesPatternImpl).GetCurrentExtendedPropertiesAsArray(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationStylesPatternImpl).get_CachedStyleId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationStylesPatternImpl).get_CachedStyleName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationStylesPatternImpl).get_CachedFillColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationStylesPatternImpl).get_CachedFillPatternStyle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationStylesPatternImpl).get_CachedShape(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationStylesPatternImpl).get_CachedFillPatternColor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationStylesPatternImpl).get_CachedExtendedProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationStylesPatternImpl).GetCachedExtendedPropertiesAsArray(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIAutomationSynchronizedInputPattern_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomationSynchronizedInputPattern_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IUIAutomationSynchronizedInputPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StartListening(inputType: Int): Int = checkHresult(abiIUIAutomationSynchronizedInputPattern_3(ptr, inputType))
    fun Cancel(): Int = checkHresult(abiIUIAutomationSynchronizedInputPattern_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2233be0bu, 0xafb7u, 0x448bu, 0x9fda3b378aa5eae1uL)
    }
}

interface IUIAutomationSynchronizedInputPatternImpl {
    fun StartListening(inputType: Int): Int
    fun Cancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2233be0bu, 0xafb7u, 0x448bu, 0x9fda3b378aa5eae1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2233be0bu, 0xafb7u, 0x448bu, 0x9fda3b378aa5eae1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationSynchronizedInputPatternImpl).StartListening(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationSynchronizedInputPatternImpl).Cancel() } },
            ))
        }
    }
}

private fun abiIUIAutomationTableItemPattern_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTableItemPattern_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTableItemPattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTableItemPattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationTableItemPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrentRowHeaderItems(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTableItemPattern_3(ptr, retVal))
    fun GetCurrentRowHeaderItems(retVal: CValuesRef<*>?): Int = memScoped { GetCurrentRowHeaderItems(retVal?.getPointer(this)) }
    fun GetCurrentColumnHeaderItems(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTableItemPattern_4(ptr, retVal))
    fun GetCurrentColumnHeaderItems(retVal: CValuesRef<*>?): Int = memScoped { GetCurrentColumnHeaderItems(retVal?.getPointer(this)) }
    fun GetCachedRowHeaderItems(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTableItemPattern_5(ptr, retVal))
    fun GetCachedRowHeaderItems(retVal: CValuesRef<*>?): Int = memScoped { GetCachedRowHeaderItems(retVal?.getPointer(this)) }
    fun GetCachedColumnHeaderItems(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTableItemPattern_6(ptr, retVal))
    fun GetCachedColumnHeaderItems(retVal: CValuesRef<*>?): Int = memScoped { GetCachedColumnHeaderItems(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb964eb3u, 0xef2eu, 0x4464u, 0x9c7961d61737a27euL)
    }
}

interface IUIAutomationTableItemPatternImpl {
    fun GetCurrentRowHeaderItems(retVal: COpaquePointer?): Int
    fun GetCurrentColumnHeaderItems(retVal: COpaquePointer?): Int
    fun GetCachedRowHeaderItems(retVal: COpaquePointer?): Int
    fun GetCachedColumnHeaderItems(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb964eb3u, 0xef2eu, 0x4464u, 0x9c7961d61737a27euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb964eb3u, 0xef2eu, 0x4464u, 0x9c7961d61737a27euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTableItemPatternImpl).GetCurrentRowHeaderItems(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTableItemPatternImpl).GetCurrentColumnHeaderItems(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTableItemPatternImpl).GetCachedRowHeaderItems(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTableItemPatternImpl).GetCachedColumnHeaderItems(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationTablePattern_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTablePattern_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTablePattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTablePattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTablePattern_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTablePattern_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationTablePattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCurrentRowHeaders(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTablePattern_3(ptr, retVal))
    fun GetCurrentRowHeaders(retVal: CValuesRef<*>?): Int = memScoped { GetCurrentRowHeaders(retVal?.getPointer(this)) }
    fun GetCurrentColumnHeaders(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTablePattern_4(ptr, retVal))
    fun GetCurrentColumnHeaders(retVal: CValuesRef<*>?): Int = memScoped { GetCurrentColumnHeaders(retVal?.getPointer(this)) }
    fun get_CurrentRowOrColumnMajor(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTablePattern_5(ptr, retVal))
    fun get_CurrentRowOrColumnMajor(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentRowOrColumnMajor(retVal?.getPointer(this)) }
    fun GetCachedRowHeaders(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTablePattern_6(ptr, retVal))
    fun GetCachedRowHeaders(retVal: CValuesRef<*>?): Int = memScoped { GetCachedRowHeaders(retVal?.getPointer(this)) }
    fun GetCachedColumnHeaders(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTablePattern_7(ptr, retVal))
    fun GetCachedColumnHeaders(retVal: CValuesRef<*>?): Int = memScoped { GetCachedColumnHeaders(retVal?.getPointer(this)) }
    fun get_CachedRowOrColumnMajor(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTablePattern_8(ptr, retVal))
    fun get_CachedRowOrColumnMajor(retVal: CValuesRef<*>?): Int = memScoped { get_CachedRowOrColumnMajor(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x620e691cu, 0xea96u, 0x4710u, 0xa850754b24ce2417uL)
    }
}

interface IUIAutomationTablePatternImpl {
    fun GetCurrentRowHeaders(retVal: COpaquePointer?): Int
    fun GetCurrentColumnHeaders(retVal: COpaquePointer?): Int
    fun get_CurrentRowOrColumnMajor(retVal: COpaquePointer?): Int
    fun GetCachedRowHeaders(retVal: COpaquePointer?): Int
    fun GetCachedColumnHeaders(retVal: COpaquePointer?): Int
    fun get_CachedRowOrColumnMajor(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x620e691cu, 0xea96u, 0x4710u, 0xa850754b24ce2417uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x620e691cu, 0xea96u, 0x4710u, 0xa850754b24ce2417uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTablePatternImpl).GetCurrentRowHeaders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTablePatternImpl).GetCurrentColumnHeaders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTablePatternImpl).get_CurrentRowOrColumnMajor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTablePatternImpl).GetCachedRowHeaders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTablePatternImpl).GetCachedColumnHeaders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTablePatternImpl).get_CachedRowOrColumnMajor(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationTextChildPattern_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTextChildPattern_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationTextChildPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_TextContainer(container: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextChildPattern_3(ptr, container))
    fun get_TextContainer(container: CValuesRef<*>?): Int = memScoped { get_TextContainer(container?.getPointer(this)) }
    fun get_TextRange(range: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextChildPattern_4(ptr, range))
    fun get_TextRange(range: CValuesRef<*>?): Int = memScoped { get_TextRange(range?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6552b038u, 0xae05u, 0x40c8u, 0xabfdaa08352aab86uL)
    }
}

interface IUIAutomationTextChildPatternImpl {
    fun get_TextContainer(container: COpaquePointer?): Int
    fun get_TextRange(range: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6552b038u, 0xae05u, 0x40c8u, 0xabfdaa08352aab86uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6552b038u, 0xae05u, 0x40c8u, 0xabfdaa08352aab86uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextChildPatternImpl).get_TextContainer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextChildPatternImpl).get_TextRange(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationTextEditPattern_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTextEditPattern_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationTextEditPattern(ptr: COpaquePointer) : IUIAutomationTextPattern(ptr) {
    fun GetActiveComposition(range: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextEditPattern_9(ptr, range))
    fun GetActiveComposition(range: CValuesRef<*>?): Int = memScoped { GetActiveComposition(range?.getPointer(this)) }
    fun GetConversionTarget(range: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextEditPattern_10(ptr, range))
    fun GetConversionTarget(range: CValuesRef<*>?): Int = memScoped { GetConversionTarget(range?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17e21576u, 0x996cu, 0x4870u, 0x99d9bff323380c06uL)
    }
}

interface IUIAutomationTextEditPatternImpl : IUIAutomationTextPatternImpl {
    fun GetActiveComposition(range: COpaquePointer?): Int
    fun GetConversionTarget(range: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17e21576u, 0x996cu, 0x4870u, 0x99d9bff323380c06uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x17e21576u, 0x996cu, 0x4870u, 0x99d9bff323380c06uL), guidOf(0x32eba289u, 0x3583u, 0x42c9u, 0x9c593b6d9a1e9b6auL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextEditPatternImpl).RangeFromChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextEditPatternImpl).GetSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextEditPatternImpl).GetVisibleRanges(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextEditPatternImpl).get_DocumentRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextEditPatternImpl).get_SupportedTextSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextEditPatternImpl).GetActiveComposition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextEditPatternImpl).GetConversionTarget(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationTextEditTextChangedEventHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

open class IUIAutomationTextEditTextChangedEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun HandleTextEditTextChangedEvent(sender: CPointer<*>?, textEditChangeType: Int, eventStrings: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextEditTextChangedEventHandler_3(ptr, sender, textEditChangeType, eventStrings))
    fun HandleTextEditTextChangedEvent(sender: CValuesRef<*>?, textEditChangeType: Int, eventStrings: CValuesRef<*>?): Int = memScoped { HandleTextEditTextChangedEvent(sender?.getPointer(this), textEditChangeType, eventStrings?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92faa680u, 0xe704u, 0x4156u, 0x931ae32d5bb38f3fuL)
    }
}

interface IUIAutomationTextEditTextChangedEventHandlerImpl {
    fun HandleTextEditTextChangedEvent(sender: COpaquePointer?, textEditChangeType: Int, eventStrings: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92faa680u, 0xe704u, 0x4156u, 0x931ae32d5bb38f3fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x92faa680u, 0xe704u, 0x4156u, 0x931ae32d5bb38f3fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextEditTextChangedEventHandlerImpl).HandleTextEditTextChangedEvent(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUIAutomationTextPattern_3(self: COpaquePointer?, a0: CValue<platform.windows.POINT>, a1: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.POINT>()), address(a1)) }

private fun abiIUIAutomationTextPattern_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationTextPattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTextPattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTextPattern_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTextPattern_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationTextPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RangeFromPoint(pt: CValue<platform.windows.POINT>, range: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextPattern_3(ptr, pt, range))
    fun RangeFromPoint(pt: CValue<platform.windows.POINT>, range: CValuesRef<*>?): Int = memScoped { RangeFromPoint(pt, range?.getPointer(this)) }
    fun RangeFromChild(child: CPointer<*>?, range: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextPattern_4(ptr, child, range))
    fun RangeFromChild(child: CValuesRef<*>?, range: CValuesRef<*>?): Int = memScoped { RangeFromChild(child?.getPointer(this), range?.getPointer(this)) }
    fun GetSelection(ranges: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextPattern_5(ptr, ranges))
    fun GetSelection(ranges: CValuesRef<*>?): Int = memScoped { GetSelection(ranges?.getPointer(this)) }
    fun GetVisibleRanges(ranges: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextPattern_6(ptr, ranges))
    fun GetVisibleRanges(ranges: CValuesRef<*>?): Int = memScoped { GetVisibleRanges(ranges?.getPointer(this)) }
    fun get_DocumentRange(range: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextPattern_7(ptr, range))
    fun get_DocumentRange(range: CValuesRef<*>?): Int = memScoped { get_DocumentRange(range?.getPointer(this)) }
    fun get_SupportedTextSelection(supportedTextSelection: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextPattern_8(ptr, supportedTextSelection))
    fun get_SupportedTextSelection(supportedTextSelection: CValuesRef<*>?): Int = memScoped { get_SupportedTextSelection(supportedTextSelection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32eba289u, 0x3583u, 0x42c9u, 0x9c593b6d9a1e9b6auL)
    }
}

interface IUIAutomationTextPatternImpl {
    fun RangeFromChild(child: COpaquePointer?, range: COpaquePointer?): Int
    fun GetSelection(ranges: COpaquePointer?): Int
    fun GetVisibleRanges(ranges: COpaquePointer?): Int
    fun get_DocumentRange(range: COpaquePointer?): Int
    fun get_SupportedTextSelection(supportedTextSelection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32eba289u, 0x3583u, 0x42c9u, 0x9c593b6d9a1e9b6auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x32eba289u, 0x3583u, 0x42c9u, 0x9c593b6d9a1e9b6auL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextPatternImpl).RangeFromChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextPatternImpl).GetSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextPatternImpl).GetVisibleRanges(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextPatternImpl).get_DocumentRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextPatternImpl).get_SupportedTextSelection(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationTextPattern2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationTextPattern2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IUIAutomationTextPattern2(ptr: COpaquePointer) : IUIAutomationTextPattern(ptr) {
    fun RangeFromAnnotation(annotation: CPointer<*>?, range: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextPattern2_9(ptr, annotation, range))
    fun RangeFromAnnotation(annotation: CValuesRef<*>?, range: CValuesRef<*>?): Int = memScoped { RangeFromAnnotation(annotation?.getPointer(this), range?.getPointer(this)) }
    fun GetCaretRange(isActive: CPointer<*>?, range: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextPattern2_10(ptr, isActive, range))
    fun GetCaretRange(isActive: CValuesRef<*>?, range: CValuesRef<*>?): Int = memScoped { GetCaretRange(isActive?.getPointer(this), range?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x506a921au, 0xfcc9u, 0x409fu, 0xb23b37eb74106872uL)
    }
}

interface IUIAutomationTextPattern2Impl : IUIAutomationTextPatternImpl {
    fun RangeFromAnnotation(annotation: COpaquePointer?, range: COpaquePointer?): Int
    fun GetCaretRange(isActive: COpaquePointer?, range: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x506a921au, 0xfcc9u, 0x409fu, 0xb23b37eb74106872uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x506a921au, 0xfcc9u, 0x409fu, 0xb23b37eb74106872uL), guidOf(0x32eba289u, 0x3583u, 0x42c9u, 0x9c593b6d9a1e9b6auL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextPattern2Impl).RangeFromChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextPattern2Impl).GetSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextPattern2Impl).GetVisibleRanges(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextPattern2Impl).get_DocumentRange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextPattern2Impl).get_SupportedTextSelection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextPattern2Impl).RangeFromAnnotation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextPattern2Impl).GetCaretRange(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIAutomationTextRange_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTextRange_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationTextRange_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3))

private fun abiIUIAutomationTextRange_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomationTextRange_7(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: Int, a3: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a2, address(a3)) }

private fun abiIUIAutomationTextRange_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIUIAutomationTextRange_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAutomationTextRange_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTextRange_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTextRange_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAutomationTextRange_13(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIUIAutomationTextRange_14(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIUIAutomationTextRange_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2)

private fun abiIUIAutomationTextRange_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAutomationTextRange_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAutomationTextRange_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAutomationTextRange_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomationTextRange_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationTextRange(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Clone(clonedRange: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextRange_3(ptr, clonedRange))
    fun Clone(clonedRange: CValuesRef<*>?): Int = memScoped { Clone(clonedRange?.getPointer(this)) }
    fun Compare(range: CPointer<*>?, areSame: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextRange_4(ptr, range, areSame))
    fun Compare(range: CValuesRef<*>?, areSame: CValuesRef<*>?): Int = memScoped { Compare(range?.getPointer(this), areSame?.getPointer(this)) }
    fun CompareEndpoints(srcEndPoint: Int, range: CPointer<*>?, targetEndPoint: Int, compValue: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextRange_5(ptr, srcEndPoint, range, targetEndPoint, compValue))
    fun CompareEndpoints(srcEndPoint: Int, range: CValuesRef<*>?, targetEndPoint: Int, compValue: CValuesRef<*>?): Int = memScoped { CompareEndpoints(srcEndPoint, range?.getPointer(this), targetEndPoint, compValue?.getPointer(this)) }
    fun ExpandToEnclosingUnit(textUnit: Int): Int = checkHresult(abiIUIAutomationTextRange_6(ptr, textUnit))
    fun FindAttribute(attr: Int, `val`: CValue<windows.win32.system.variant.VARIANT>, backward: Int, found: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextRange_7(ptr, attr, `val`, backward, found))
    fun FindAttribute(attr: Int, `val`: CValue<windows.win32.system.variant.VARIANT>, backward: Int, found: CValuesRef<*>?): Int = memScoped { FindAttribute(attr, `val`, backward, found?.getPointer(this)) }
    fun FindText(text: CPointer<*>?, backward: Int, ignoreCase: Int, found: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextRange_8(ptr, text, backward, ignoreCase, found))
    fun FindText(text: CValuesRef<*>?, backward: Int, ignoreCase: Int, found: CValuesRef<*>?): Int = memScoped { FindText(text?.getPointer(this), backward, ignoreCase, found?.getPointer(this)) }
    fun GetAttributeValue(attr: Int, value0: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextRange_9(ptr, attr, value0))
    fun GetAttributeValue(attr: Int, value0: CValuesRef<*>?): Int = memScoped { GetAttributeValue(attr, value0?.getPointer(this)) }
    fun GetBoundingRectangles(boundingRects: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextRange_10(ptr, boundingRects))
    fun GetBoundingRectangles(boundingRects: CValuesRef<*>?): Int = memScoped { GetBoundingRectangles(boundingRects?.getPointer(this)) }
    fun GetEnclosingElement(enclosingElement: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextRange_11(ptr, enclosingElement))
    fun GetEnclosingElement(enclosingElement: CValuesRef<*>?): Int = memScoped { GetEnclosingElement(enclosingElement?.getPointer(this)) }
    fun GetText(maxLength: Int, text: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextRange_12(ptr, maxLength, text))
    fun GetText(maxLength: Int, text: CValuesRef<*>?): Int = memScoped { GetText(maxLength, text?.getPointer(this)) }
    fun Move(unit: Int, count: Int, moved: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextRange_13(ptr, unit, count, moved))
    fun Move(unit: Int, count: Int, moved: CValuesRef<*>?): Int = memScoped { Move(unit, count, moved?.getPointer(this)) }
    fun MoveEndpointByUnit(endpoint: Int, unit: Int, count: Int, moved: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextRange_14(ptr, endpoint, unit, count, moved))
    fun MoveEndpointByUnit(endpoint: Int, unit: Int, count: Int, moved: CValuesRef<*>?): Int = memScoped { MoveEndpointByUnit(endpoint, unit, count, moved?.getPointer(this)) }
    fun MoveEndpointByRange(srcEndPoint: Int, range: CPointer<*>?, targetEndPoint: Int): Int = checkHresult(abiIUIAutomationTextRange_15(ptr, srcEndPoint, range, targetEndPoint))
    fun MoveEndpointByRange(srcEndPoint: Int, range: CValuesRef<*>?, targetEndPoint: Int): Int = memScoped { MoveEndpointByRange(srcEndPoint, range?.getPointer(this), targetEndPoint) }
    fun Select(): Int = checkHresult(abiIUIAutomationTextRange_16(ptr))
    fun AddToSelection(): Int = checkHresult(abiIUIAutomationTextRange_17(ptr))
    fun RemoveFromSelection(): Int = checkHresult(abiIUIAutomationTextRange_18(ptr))
    fun ScrollIntoView(alignToTop: Int): Int = checkHresult(abiIUIAutomationTextRange_19(ptr, alignToTop))
    fun GetChildren(children: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextRange_20(ptr, children))
    fun GetChildren(children: CValuesRef<*>?): Int = memScoped { GetChildren(children?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa543cc6au, 0xf4aeu, 0x494bu, 0x8239c814481187a8uL)
    }
}

interface IUIAutomationTextRangeImpl {
    fun Clone(clonedRange: COpaquePointer?): Int
    fun Compare(range: COpaquePointer?, areSame: COpaquePointer?): Int
    fun CompareEndpoints(srcEndPoint: Int, range: COpaquePointer?, targetEndPoint: Int, compValue: COpaquePointer?): Int
    fun ExpandToEnclosingUnit(textUnit: Int): Int
    fun FindText(text: COpaquePointer?, backward: Int, ignoreCase: Int, found: COpaquePointer?): Int
    fun GetAttributeValue(attr: Int, value0: COpaquePointer?): Int
    fun GetBoundingRectangles(boundingRects: COpaquePointer?): Int
    fun GetEnclosingElement(enclosingElement: COpaquePointer?): Int
    fun GetText(maxLength: Int, text: COpaquePointer?): Int
    fun Move(unit: Int, count: Int, moved: COpaquePointer?): Int
    fun MoveEndpointByUnit(endpoint: Int, unit: Int, count: Int, moved: COpaquePointer?): Int
    fun MoveEndpointByRange(srcEndPoint: Int, range: COpaquePointer?, targetEndPoint: Int): Int
    fun Select(): Int
    fun AddToSelection(): Int
    fun RemoveFromSelection(): Int
    fun ScrollIntoView(alignToTop: Int): Int
    fun GetChildren(children: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa543cc6au, 0xf4aeu, 0x494bu, 0x8239c814481187a8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa543cc6au, 0xf4aeu, 0x494bu, 0x8239c814481187a8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRangeImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRangeImpl).Compare(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRangeImpl).CompareEndpoints(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationTextRangeImpl).ExpandToEnclosingUnit(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRangeImpl).FindText(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRangeImpl).GetAttributeValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRangeImpl).GetBoundingRectangles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRangeImpl).GetEnclosingElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRangeImpl).GetText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRangeImpl).Move(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRangeImpl).MoveEndpointByUnit(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IUIAutomationTextRangeImpl).MoveEndpointByRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRangeImpl).Select() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRangeImpl).AddToSelection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRangeImpl).RemoveFromSelection() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationTextRangeImpl).ScrollIntoView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRangeImpl).GetChildren(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationTextRange2_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IUIAutomationTextRange2(ptr: COpaquePointer) : IUIAutomationTextRange(ptr) {
    fun ShowContextMenu(): Int = checkHresult(abiIUIAutomationTextRange2_21(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb9b40e0u, 0x5e04u, 0x46bdu, 0x9be04b601b9afad4uL)
    }
}

interface IUIAutomationTextRange2Impl : IUIAutomationTextRangeImpl {
    fun ShowContextMenu(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb9b40e0u, 0x5e04u, 0x46bdu, 0x9be04b601b9afad4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb9b40e0u, 0x5e04u, 0x46bdu, 0x9be04b601b9afad4uL), guidOf(0xa543cc6au, 0xf4aeu, 0x494bu, 0x8239c814481187a8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange2Impl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange2Impl).Compare(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange2Impl).CompareEndpoints(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationTextRange2Impl).ExpandToEnclosingUnit(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange2Impl).FindText(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange2Impl).GetAttributeValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange2Impl).GetBoundingRectangles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange2Impl).GetEnclosingElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange2Impl).GetText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange2Impl).Move(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange2Impl).MoveEndpointByUnit(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IUIAutomationTextRange2Impl).MoveEndpointByRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange2Impl).Select() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange2Impl).AddToSelection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange2Impl).RemoveFromSelection() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationTextRange2Impl).ScrollIntoView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange2Impl).GetChildren(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange2Impl).ShowContextMenu() } },
            ))
        }
    }
}

private fun abiIUIAutomationTextRange3_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationTextRange3_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationTextRange3_24(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

open class IUIAutomationTextRange3(ptr: COpaquePointer) : IUIAutomationTextRange2(ptr) {
    fun GetEnclosingElementBuildCache(cacheRequest: CPointer<*>?, enclosingElement: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextRange3_22(ptr, cacheRequest, enclosingElement))
    fun GetEnclosingElementBuildCache(cacheRequest: CValuesRef<*>?, enclosingElement: CValuesRef<*>?): Int = memScoped { GetEnclosingElementBuildCache(cacheRequest?.getPointer(this), enclosingElement?.getPointer(this)) }
    fun GetChildrenBuildCache(cacheRequest: CPointer<*>?, children: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextRange3_23(ptr, cacheRequest, children))
    fun GetChildrenBuildCache(cacheRequest: CValuesRef<*>?, children: CValuesRef<*>?): Int = memScoped { GetChildrenBuildCache(cacheRequest?.getPointer(this), children?.getPointer(this)) }
    fun GetAttributeValues(attributeIds: CPointer<*>?, attributeIdCount: Int, attributeValues: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextRange3_24(ptr, attributeIds, attributeIdCount, attributeValues))
    fun GetAttributeValues(attributeIds: CValuesRef<*>?, attributeIdCount: Int, attributeValues: CValuesRef<*>?): Int = memScoped { GetAttributeValues(attributeIds?.getPointer(this), attributeIdCount, attributeValues?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a315d69u, 0x5512u, 0x4c2eu, 0x85f053fce6dd4bc2uL)
    }
}

interface IUIAutomationTextRange3Impl : IUIAutomationTextRange2Impl {
    fun GetEnclosingElementBuildCache(cacheRequest: COpaquePointer?, enclosingElement: COpaquePointer?): Int
    fun GetChildrenBuildCache(cacheRequest: COpaquePointer?, children: COpaquePointer?): Int
    fun GetAttributeValues(attributeIds: COpaquePointer?, attributeIdCount: Int, attributeValues: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a315d69u, 0x5512u, 0x4c2eu, 0x85f053fce6dd4bc2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6a315d69u, 0x5512u, 0x4c2eu, 0x85f053fce6dd4bc2uL), guidOf(0xbb9b40e0u, 0x5e04u, 0x46bdu, 0x9be04b601b9afad4uL), guidOf(0xa543cc6au, 0xf4aeu, 0x494bu, 0x8239c814481187a8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange3Impl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange3Impl).Compare(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange3Impl).CompareEndpoints(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationTextRange3Impl).ExpandToEnclosingUnit(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange3Impl).FindText(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange3Impl).GetAttributeValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange3Impl).GetBoundingRectangles(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange3Impl).GetEnclosingElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange3Impl).GetText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange3Impl).Move(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange3Impl).MoveEndpointByUnit(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IUIAutomationTextRange3Impl).MoveEndpointByRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange3Impl).Select() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange3Impl).AddToSelection() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange3Impl).RemoveFromSelection() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationTextRange3Impl).ScrollIntoView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange3Impl).GetChildren(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange3Impl).ShowContextMenu() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange3Impl).GetEnclosingElementBuildCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange3Impl).GetChildrenBuildCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRange3Impl).GetAttributeValues(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIUIAutomationTextRangeArray_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTextRangeArray_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IUIAutomationTextRangeArray(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Length(length: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextRangeArray_3(ptr, length))
    fun get_Length(length: CValuesRef<*>?): Int = memScoped { get_Length(length?.getPointer(this)) }
    fun GetElement(index: Int, element: CPointer<*>?): Int = checkHresult(abiIUIAutomationTextRangeArray_4(ptr, index, element))
    fun GetElement(index: Int, element: CValuesRef<*>?): Int = memScoped { GetElement(index, element?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce4ae76au, 0xe717u, 0x4c98u, 0x81ea47371d028eb6uL)
    }
}

interface IUIAutomationTextRangeArrayImpl {
    fun get_Length(length: COpaquePointer?): Int
    fun GetElement(index: Int, element: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce4ae76au, 0xe717u, 0x4c98u, 0x81ea47371d028eb6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xce4ae76au, 0xe717u, 0x4c98u, 0x81ea47371d028eb6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRangeArrayImpl).get_Length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTextRangeArrayImpl).GetElement(a0, a1) } },
            ))
        }
    }
}

private fun abiIUIAutomationTogglePattern_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAutomationTogglePattern_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTogglePattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationTogglePattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Toggle(): Int = checkHresult(abiIUIAutomationTogglePattern_3(ptr))
    fun get_CurrentToggleState(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTogglePattern_4(ptr, retVal))
    fun get_CurrentToggleState(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentToggleState(retVal?.getPointer(this)) }
    fun get_CachedToggleState(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTogglePattern_5(ptr, retVal))
    fun get_CachedToggleState(retVal: CValuesRef<*>?): Int = memScoped { get_CachedToggleState(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94cf8058u, 0x9b8du, 0x4ab9u, 0x8bfd4cd0a33c8c70uL)
    }
}

interface IUIAutomationTogglePatternImpl {
    fun Toggle(): Int
    fun get_CurrentToggleState(retVal: COpaquePointer?): Int
    fun get_CachedToggleState(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94cf8058u, 0x9b8du, 0x4ab9u, 0x8bfd4cd0a33c8c70uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x94cf8058u, 0x9b8du, 0x4ab9u, 0x8bfd4cd0a33c8c70uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationTogglePatternImpl).Toggle() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTogglePatternImpl).get_CurrentToggleState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTogglePatternImpl).get_CachedToggleState(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationTransformPattern_3(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 3).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiIUIAutomationTransformPattern_4(self: COpaquePointer?, a0: Double, a1: Double): Int = method(self, 4).toCPointer<CFunction<(Long, Double, Double) -> Int>>()!!(address(self), a0, a1)

private fun abiIUIAutomationTransformPattern_5(self: COpaquePointer?, a0: Double): Int = method(self, 5).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomationTransformPattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTransformPattern_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTransformPattern_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTransformPattern_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTransformPattern_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTransformPattern_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationTransformPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Move(x: Double, y: Double): Int = checkHresult(abiIUIAutomationTransformPattern_3(ptr, x, y))
    fun Resize(width: Double, height: Double): Int = checkHresult(abiIUIAutomationTransformPattern_4(ptr, width, height))
    fun Rotate(degrees: Double): Int = checkHresult(abiIUIAutomationTransformPattern_5(ptr, degrees))
    fun get_CurrentCanMove(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTransformPattern_6(ptr, retVal))
    fun get_CurrentCanMove(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentCanMove(retVal?.getPointer(this)) }
    fun get_CurrentCanResize(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTransformPattern_7(ptr, retVal))
    fun get_CurrentCanResize(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentCanResize(retVal?.getPointer(this)) }
    fun get_CurrentCanRotate(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTransformPattern_8(ptr, retVal))
    fun get_CurrentCanRotate(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentCanRotate(retVal?.getPointer(this)) }
    fun get_CachedCanMove(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTransformPattern_9(ptr, retVal))
    fun get_CachedCanMove(retVal: CValuesRef<*>?): Int = memScoped { get_CachedCanMove(retVal?.getPointer(this)) }
    fun get_CachedCanResize(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTransformPattern_10(ptr, retVal))
    fun get_CachedCanResize(retVal: CValuesRef<*>?): Int = memScoped { get_CachedCanResize(retVal?.getPointer(this)) }
    fun get_CachedCanRotate(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTransformPattern_11(ptr, retVal))
    fun get_CachedCanRotate(retVal: CValuesRef<*>?): Int = memScoped { get_CachedCanRotate(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9b55844u, 0xa55du, 0x4ef0u, 0x926d569c16ff89bbuL)
    }
}

interface IUIAutomationTransformPatternImpl {
    fun Move(x: Double, y: Double): Int
    fun Resize(width: Double, height: Double): Int
    fun Rotate(degrees: Double): Int
    fun get_CurrentCanMove(retVal: COpaquePointer?): Int
    fun get_CurrentCanResize(retVal: COpaquePointer?): Int
    fun get_CurrentCanRotate(retVal: COpaquePointer?): Int
    fun get_CachedCanMove(retVal: COpaquePointer?): Int
    fun get_CachedCanResize(retVal: COpaquePointer?): Int
    fun get_CachedCanRotate(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9b55844u, 0xa55du, 0x4ef0u, 0x926d569c16ff89bbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa9b55844u, 0xa55du, 0x4ef0u, 0x926d569c16ff89bbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double -> implemented(self) { (it as IUIAutomationTransformPatternImpl).Move(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double -> implemented(self) { (it as IUIAutomationTransformPatternImpl).Resize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAutomationTransformPatternImpl).Rotate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPatternImpl).get_CurrentCanMove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPatternImpl).get_CurrentCanResize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPatternImpl).get_CurrentCanRotate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPatternImpl).get_CachedCanMove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPatternImpl).get_CachedCanResize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPatternImpl).get_CachedCanRotate(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationTransformPattern2_12(self: COpaquePointer?, a0: Double): Int = method(self, 12).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomationTransformPattern2_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomationTransformPattern2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTransformPattern2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTransformPattern2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTransformPattern2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTransformPattern2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTransformPattern2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTransformPattern2_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationTransformPattern2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationTransformPattern2(ptr: COpaquePointer) : IUIAutomationTransformPattern(ptr) {
    fun Zoom(zoomValue: Double): Int = checkHresult(abiIUIAutomationTransformPattern2_12(ptr, zoomValue))
    fun ZoomByUnit(zoomUnit: Int): Int = checkHresult(abiIUIAutomationTransformPattern2_13(ptr, zoomUnit))
    fun get_CurrentCanZoom(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTransformPattern2_14(ptr, retVal))
    fun get_CurrentCanZoom(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentCanZoom(retVal?.getPointer(this)) }
    fun get_CachedCanZoom(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTransformPattern2_15(ptr, retVal))
    fun get_CachedCanZoom(retVal: CValuesRef<*>?): Int = memScoped { get_CachedCanZoom(retVal?.getPointer(this)) }
    fun get_CurrentZoomLevel(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTransformPattern2_16(ptr, retVal))
    fun get_CurrentZoomLevel(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentZoomLevel(retVal?.getPointer(this)) }
    fun get_CachedZoomLevel(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTransformPattern2_17(ptr, retVal))
    fun get_CachedZoomLevel(retVal: CValuesRef<*>?): Int = memScoped { get_CachedZoomLevel(retVal?.getPointer(this)) }
    fun get_CurrentZoomMinimum(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTransformPattern2_18(ptr, retVal))
    fun get_CurrentZoomMinimum(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentZoomMinimum(retVal?.getPointer(this)) }
    fun get_CachedZoomMinimum(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTransformPattern2_19(ptr, retVal))
    fun get_CachedZoomMinimum(retVal: CValuesRef<*>?): Int = memScoped { get_CachedZoomMinimum(retVal?.getPointer(this)) }
    fun get_CurrentZoomMaximum(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTransformPattern2_20(ptr, retVal))
    fun get_CurrentZoomMaximum(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentZoomMaximum(retVal?.getPointer(this)) }
    fun get_CachedZoomMaximum(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationTransformPattern2_21(ptr, retVal))
    fun get_CachedZoomMaximum(retVal: CValuesRef<*>?): Int = memScoped { get_CachedZoomMaximum(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d74d017u, 0x6ecbu, 0x4381u, 0xb38b3c17a48ff1c2uL)
    }
}

interface IUIAutomationTransformPattern2Impl : IUIAutomationTransformPatternImpl {
    fun Zoom(zoomValue: Double): Int
    fun ZoomByUnit(zoomUnit: Int): Int
    fun get_CurrentCanZoom(retVal: COpaquePointer?): Int
    fun get_CachedCanZoom(retVal: COpaquePointer?): Int
    fun get_CurrentZoomLevel(retVal: COpaquePointer?): Int
    fun get_CachedZoomLevel(retVal: COpaquePointer?): Int
    fun get_CurrentZoomMinimum(retVal: COpaquePointer?): Int
    fun get_CachedZoomMinimum(retVal: COpaquePointer?): Int
    fun get_CurrentZoomMaximum(retVal: COpaquePointer?): Int
    fun get_CachedZoomMaximum(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d74d017u, 0x6ecbu, 0x4381u, 0xb38b3c17a48ff1c2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6d74d017u, 0x6ecbu, 0x4381u, 0xb38b3c17a48ff1c2uL), guidOf(0xa9b55844u, 0xa55du, 0x4ef0u, 0x926d569c16ff89bbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).Move(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: Double -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).Resize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).Rotate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).get_CurrentCanMove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).get_CurrentCanResize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).get_CurrentCanRotate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).get_CachedCanMove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).get_CachedCanResize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).get_CachedCanRotate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Double -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).Zoom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).ZoomByUnit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).get_CurrentCanZoom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).get_CachedCanZoom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).get_CurrentZoomLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).get_CachedZoomLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).get_CurrentZoomMinimum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).get_CachedZoomMinimum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).get_CurrentZoomMaximum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTransformPattern2Impl).get_CachedZoomMaximum(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationTreeWalker_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationTreeWalker_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationTreeWalker_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationTreeWalker_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationTreeWalker_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationTreeWalker_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUIAutomationTreeWalker_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUIAutomationTreeWalker_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUIAutomationTreeWalker_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUIAutomationTreeWalker_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUIAutomationTreeWalker_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUIAutomationTreeWalker_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIUIAutomationTreeWalker_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationTreeWalker(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetParentElement(element: CPointer<*>?, parent: CPointer<*>?): Int = checkHresult(abiIUIAutomationTreeWalker_3(ptr, element, parent))
    fun GetParentElement(element: CValuesRef<*>?, parent: CValuesRef<*>?): Int = memScoped { GetParentElement(element?.getPointer(this), parent?.getPointer(this)) }
    fun GetFirstChildElement(element: CPointer<*>?, first: CPointer<*>?): Int = checkHresult(abiIUIAutomationTreeWalker_4(ptr, element, first))
    fun GetFirstChildElement(element: CValuesRef<*>?, first: CValuesRef<*>?): Int = memScoped { GetFirstChildElement(element?.getPointer(this), first?.getPointer(this)) }
    fun GetLastChildElement(element: CPointer<*>?, last: CPointer<*>?): Int = checkHresult(abiIUIAutomationTreeWalker_5(ptr, element, last))
    fun GetLastChildElement(element: CValuesRef<*>?, last: CValuesRef<*>?): Int = memScoped { GetLastChildElement(element?.getPointer(this), last?.getPointer(this)) }
    fun GetNextSiblingElement(element: CPointer<*>?, next: CPointer<*>?): Int = checkHresult(abiIUIAutomationTreeWalker_6(ptr, element, next))
    fun GetNextSiblingElement(element: CValuesRef<*>?, next: CValuesRef<*>?): Int = memScoped { GetNextSiblingElement(element?.getPointer(this), next?.getPointer(this)) }
    fun GetPreviousSiblingElement(element: CPointer<*>?, previous: CPointer<*>?): Int = checkHresult(abiIUIAutomationTreeWalker_7(ptr, element, previous))
    fun GetPreviousSiblingElement(element: CValuesRef<*>?, previous: CValuesRef<*>?): Int = memScoped { GetPreviousSiblingElement(element?.getPointer(this), previous?.getPointer(this)) }
    fun NormalizeElement(element: CPointer<*>?, normalized: CPointer<*>?): Int = checkHresult(abiIUIAutomationTreeWalker_8(ptr, element, normalized))
    fun NormalizeElement(element: CValuesRef<*>?, normalized: CValuesRef<*>?): Int = memScoped { NormalizeElement(element?.getPointer(this), normalized?.getPointer(this)) }
    fun GetParentElementBuildCache(element: CPointer<*>?, cacheRequest: CPointer<*>?, parent: CPointer<*>?): Int = checkHresult(abiIUIAutomationTreeWalker_9(ptr, element, cacheRequest, parent))
    fun GetParentElementBuildCache(element: CValuesRef<*>?, cacheRequest: CValuesRef<*>?, parent: CValuesRef<*>?): Int = memScoped { GetParentElementBuildCache(element?.getPointer(this), cacheRequest?.getPointer(this), parent?.getPointer(this)) }
    fun GetFirstChildElementBuildCache(element: CPointer<*>?, cacheRequest: CPointer<*>?, first: CPointer<*>?): Int = checkHresult(abiIUIAutomationTreeWalker_10(ptr, element, cacheRequest, first))
    fun GetFirstChildElementBuildCache(element: CValuesRef<*>?, cacheRequest: CValuesRef<*>?, first: CValuesRef<*>?): Int = memScoped { GetFirstChildElementBuildCache(element?.getPointer(this), cacheRequest?.getPointer(this), first?.getPointer(this)) }
    fun GetLastChildElementBuildCache(element: CPointer<*>?, cacheRequest: CPointer<*>?, last: CPointer<*>?): Int = checkHresult(abiIUIAutomationTreeWalker_11(ptr, element, cacheRequest, last))
    fun GetLastChildElementBuildCache(element: CValuesRef<*>?, cacheRequest: CValuesRef<*>?, last: CValuesRef<*>?): Int = memScoped { GetLastChildElementBuildCache(element?.getPointer(this), cacheRequest?.getPointer(this), last?.getPointer(this)) }
    fun GetNextSiblingElementBuildCache(element: CPointer<*>?, cacheRequest: CPointer<*>?, next: CPointer<*>?): Int = checkHresult(abiIUIAutomationTreeWalker_12(ptr, element, cacheRequest, next))
    fun GetNextSiblingElementBuildCache(element: CValuesRef<*>?, cacheRequest: CValuesRef<*>?, next: CValuesRef<*>?): Int = memScoped { GetNextSiblingElementBuildCache(element?.getPointer(this), cacheRequest?.getPointer(this), next?.getPointer(this)) }
    fun GetPreviousSiblingElementBuildCache(element: CPointer<*>?, cacheRequest: CPointer<*>?, previous: CPointer<*>?): Int = checkHresult(abiIUIAutomationTreeWalker_13(ptr, element, cacheRequest, previous))
    fun GetPreviousSiblingElementBuildCache(element: CValuesRef<*>?, cacheRequest: CValuesRef<*>?, previous: CValuesRef<*>?): Int = memScoped { GetPreviousSiblingElementBuildCache(element?.getPointer(this), cacheRequest?.getPointer(this), previous?.getPointer(this)) }
    fun NormalizeElementBuildCache(element: CPointer<*>?, cacheRequest: CPointer<*>?, normalized: CPointer<*>?): Int = checkHresult(abiIUIAutomationTreeWalker_14(ptr, element, cacheRequest, normalized))
    fun NormalizeElementBuildCache(element: CValuesRef<*>?, cacheRequest: CValuesRef<*>?, normalized: CValuesRef<*>?): Int = memScoped { NormalizeElementBuildCache(element?.getPointer(this), cacheRequest?.getPointer(this), normalized?.getPointer(this)) }
    fun get_Condition(condition: CPointer<*>?): Int = checkHresult(abiIUIAutomationTreeWalker_15(ptr, condition))
    fun get_Condition(condition: CValuesRef<*>?): Int = memScoped { get_Condition(condition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4042c624u, 0x389cu, 0x4afcu, 0xa6309df854a541fcuL)
    }
}

interface IUIAutomationTreeWalkerImpl {
    fun GetParentElement(element: COpaquePointer?, parent: COpaquePointer?): Int
    fun GetFirstChildElement(element: COpaquePointer?, first: COpaquePointer?): Int
    fun GetLastChildElement(element: COpaquePointer?, last: COpaquePointer?): Int
    fun GetNextSiblingElement(element: COpaquePointer?, next: COpaquePointer?): Int
    fun GetPreviousSiblingElement(element: COpaquePointer?, previous: COpaquePointer?): Int
    fun NormalizeElement(element: COpaquePointer?, normalized: COpaquePointer?): Int
    fun GetParentElementBuildCache(element: COpaquePointer?, cacheRequest: COpaquePointer?, parent: COpaquePointer?): Int
    fun GetFirstChildElementBuildCache(element: COpaquePointer?, cacheRequest: COpaquePointer?, first: COpaquePointer?): Int
    fun GetLastChildElementBuildCache(element: COpaquePointer?, cacheRequest: COpaquePointer?, last: COpaquePointer?): Int
    fun GetNextSiblingElementBuildCache(element: COpaquePointer?, cacheRequest: COpaquePointer?, next: COpaquePointer?): Int
    fun GetPreviousSiblingElementBuildCache(element: COpaquePointer?, cacheRequest: COpaquePointer?, previous: COpaquePointer?): Int
    fun NormalizeElementBuildCache(element: COpaquePointer?, cacheRequest: COpaquePointer?, normalized: COpaquePointer?): Int
    fun get_Condition(condition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4042c624u, 0x389cu, 0x4afcu, 0xa6309df854a541fcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4042c624u, 0x389cu, 0x4afcu, 0xa6309df854a541fcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTreeWalkerImpl).GetParentElement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTreeWalkerImpl).GetFirstChildElement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTreeWalkerImpl).GetLastChildElement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTreeWalkerImpl).GetNextSiblingElement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTreeWalkerImpl).GetPreviousSiblingElement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationTreeWalkerImpl).NormalizeElement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationTreeWalkerImpl).GetParentElementBuildCache(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationTreeWalkerImpl).GetFirstChildElementBuildCache(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationTreeWalkerImpl).GetLastChildElementBuildCache(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationTreeWalkerImpl).GetNextSiblingElementBuildCache(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationTreeWalkerImpl).GetPreviousSiblingElementBuildCache(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUIAutomationTreeWalkerImpl).NormalizeElementBuildCache(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationTreeWalkerImpl).get_Condition(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationValuePattern_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationValuePattern_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationValuePattern_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationValuePattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationValuePattern_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationValuePattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetValue(`val`: CPointer<*>?): Int = checkHresult(abiIUIAutomationValuePattern_3(ptr, `val`))
    fun SetValue(`val`: CValuesRef<*>?): Int = memScoped { SetValue(`val`?.getPointer(this)) }
    fun get_CurrentValue(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationValuePattern_4(ptr, retVal))
    fun get_CurrentValue(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentValue(retVal?.getPointer(this)) }
    fun get_CurrentIsReadOnly(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationValuePattern_5(ptr, retVal))
    fun get_CurrentIsReadOnly(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentIsReadOnly(retVal?.getPointer(this)) }
    fun get_CachedValue(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationValuePattern_6(ptr, retVal))
    fun get_CachedValue(retVal: CValuesRef<*>?): Int = memScoped { get_CachedValue(retVal?.getPointer(this)) }
    fun get_CachedIsReadOnly(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationValuePattern_7(ptr, retVal))
    fun get_CachedIsReadOnly(retVal: CValuesRef<*>?): Int = memScoped { get_CachedIsReadOnly(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa94cd8b1u, 0x844u, 0x4cd6u, 0x9d2d640537ab39e9uL)
    }
}

interface IUIAutomationValuePatternImpl {
    fun SetValue(`val`: COpaquePointer?): Int
    fun get_CurrentValue(retVal: COpaquePointer?): Int
    fun get_CurrentIsReadOnly(retVal: COpaquePointer?): Int
    fun get_CachedValue(retVal: COpaquePointer?): Int
    fun get_CachedIsReadOnly(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa94cd8b1u, 0x844u, 0x4cd6u, 0x9d2d640537ab39e9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa94cd8b1u, 0x844u, 0x4cd6u, 0x9d2d640537ab39e9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationValuePatternImpl).SetValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationValuePatternImpl).get_CurrentValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationValuePatternImpl).get_CurrentIsReadOnly(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationValuePatternImpl).get_CachedValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationValuePatternImpl).get_CachedIsReadOnly(a0) } },
            ))
        }
    }
}

private fun abiIUIAutomationVirtualizedItemPattern_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IUIAutomationVirtualizedItemPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Realize(): Int = checkHresult(abiIUIAutomationVirtualizedItemPattern_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ba3d7a6u, 0x4cfu, 0x4f11u, 0x8793a8d1cde9969fuL)
    }
}

interface IUIAutomationVirtualizedItemPatternImpl {
    fun Realize(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ba3d7a6u, 0x4cfu, 0x4f11u, 0x8793a8d1cde9969fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6ba3d7a6u, 0x4cfu, 0x4f11u, 0x8793a8d1cde9969fuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationVirtualizedItemPatternImpl).Realize() } },
            ))
        }
    }
}

private fun abiIUIAutomationWindowPattern_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUIAutomationWindowPattern_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUIAutomationWindowPattern_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIUIAutomationWindowPattern_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationWindowPattern_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationWindowPattern_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationWindowPattern_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationWindowPattern_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationWindowPattern_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationWindowPattern_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationWindowPattern_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationWindowPattern_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationWindowPattern_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationWindowPattern_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUIAutomationWindowPattern_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IUIAutomationWindowPattern(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Close(): Int = checkHresult(abiIUIAutomationWindowPattern_3(ptr))
    fun WaitForInputIdle(milliseconds: Int, success: CPointer<*>?): Int = checkHresult(abiIUIAutomationWindowPattern_4(ptr, milliseconds, success))
    fun WaitForInputIdle(milliseconds: Int, success: CValuesRef<*>?): Int = memScoped { WaitForInputIdle(milliseconds, success?.getPointer(this)) }
    fun SetWindowVisualState(state: Int): Int = checkHresult(abiIUIAutomationWindowPattern_5(ptr, state))
    fun get_CurrentCanMaximize(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationWindowPattern_6(ptr, retVal))
    fun get_CurrentCanMaximize(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentCanMaximize(retVal?.getPointer(this)) }
    fun get_CurrentCanMinimize(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationWindowPattern_7(ptr, retVal))
    fun get_CurrentCanMinimize(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentCanMinimize(retVal?.getPointer(this)) }
    fun get_CurrentIsModal(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationWindowPattern_8(ptr, retVal))
    fun get_CurrentIsModal(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentIsModal(retVal?.getPointer(this)) }
    fun get_CurrentIsTopmost(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationWindowPattern_9(ptr, retVal))
    fun get_CurrentIsTopmost(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentIsTopmost(retVal?.getPointer(this)) }
    fun get_CurrentWindowVisualState(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationWindowPattern_10(ptr, retVal))
    fun get_CurrentWindowVisualState(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentWindowVisualState(retVal?.getPointer(this)) }
    fun get_CurrentWindowInteractionState(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationWindowPattern_11(ptr, retVal))
    fun get_CurrentWindowInteractionState(retVal: CValuesRef<*>?): Int = memScoped { get_CurrentWindowInteractionState(retVal?.getPointer(this)) }
    fun get_CachedCanMaximize(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationWindowPattern_12(ptr, retVal))
    fun get_CachedCanMaximize(retVal: CValuesRef<*>?): Int = memScoped { get_CachedCanMaximize(retVal?.getPointer(this)) }
    fun get_CachedCanMinimize(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationWindowPattern_13(ptr, retVal))
    fun get_CachedCanMinimize(retVal: CValuesRef<*>?): Int = memScoped { get_CachedCanMinimize(retVal?.getPointer(this)) }
    fun get_CachedIsModal(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationWindowPattern_14(ptr, retVal))
    fun get_CachedIsModal(retVal: CValuesRef<*>?): Int = memScoped { get_CachedIsModal(retVal?.getPointer(this)) }
    fun get_CachedIsTopmost(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationWindowPattern_15(ptr, retVal))
    fun get_CachedIsTopmost(retVal: CValuesRef<*>?): Int = memScoped { get_CachedIsTopmost(retVal?.getPointer(this)) }
    fun get_CachedWindowVisualState(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationWindowPattern_16(ptr, retVal))
    fun get_CachedWindowVisualState(retVal: CValuesRef<*>?): Int = memScoped { get_CachedWindowVisualState(retVal?.getPointer(this)) }
    fun get_CachedWindowInteractionState(retVal: CPointer<*>?): Int = checkHresult(abiIUIAutomationWindowPattern_17(ptr, retVal))
    fun get_CachedWindowInteractionState(retVal: CValuesRef<*>?): Int = memScoped { get_CachedWindowInteractionState(retVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfaef453u, 0x9208u, 0x43efu, 0xbbb23b485177864fuL)
    }
}

interface IUIAutomationWindowPatternImpl {
    fun Close(): Int
    fun WaitForInputIdle(milliseconds: Int, success: COpaquePointer?): Int
    fun SetWindowVisualState(state: Int): Int
    fun get_CurrentCanMaximize(retVal: COpaquePointer?): Int
    fun get_CurrentCanMinimize(retVal: COpaquePointer?): Int
    fun get_CurrentIsModal(retVal: COpaquePointer?): Int
    fun get_CurrentIsTopmost(retVal: COpaquePointer?): Int
    fun get_CurrentWindowVisualState(retVal: COpaquePointer?): Int
    fun get_CurrentWindowInteractionState(retVal: COpaquePointer?): Int
    fun get_CachedCanMaximize(retVal: COpaquePointer?): Int
    fun get_CachedCanMinimize(retVal: COpaquePointer?): Int
    fun get_CachedIsModal(retVal: COpaquePointer?): Int
    fun get_CachedIsTopmost(retVal: COpaquePointer?): Int
    fun get_CachedWindowVisualState(retVal: COpaquePointer?): Int
    fun get_CachedWindowInteractionState(retVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfaef453u, 0x9208u, 0x43efu, 0xbbb23b485177864fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfaef453u, 0x9208u, 0x43efu, 0xbbb23b485177864fuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUIAutomationWindowPatternImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IUIAutomationWindowPatternImpl).WaitForInputIdle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IUIAutomationWindowPatternImpl).SetWindowVisualState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationWindowPatternImpl).get_CurrentCanMaximize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationWindowPatternImpl).get_CurrentCanMinimize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationWindowPatternImpl).get_CurrentIsModal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationWindowPatternImpl).get_CurrentIsTopmost(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationWindowPatternImpl).get_CurrentWindowVisualState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationWindowPatternImpl).get_CurrentWindowInteractionState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationWindowPatternImpl).get_CachedCanMaximize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationWindowPatternImpl).get_CachedCanMinimize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationWindowPatternImpl).get_CachedIsModal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationWindowPatternImpl).get_CachedIsTopmost(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationWindowPatternImpl).get_CachedWindowVisualState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUIAutomationWindowPatternImpl).get_CachedWindowInteractionState(a0) } },
            ))
        }
    }
}

private fun abiIValueProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueProvider_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IValueProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetValue(`val`: CPointer<*>?): Int = checkHresult(abiIValueProvider_3(ptr, `val`))
    fun SetValue(`val`: CValuesRef<*>?): Int = memScoped { SetValue(`val`?.getPointer(this)) }
    fun get_Value(pRetVal: CPointer<*>?): Int = checkHresult(abiIValueProvider_4(ptr, pRetVal))
    fun get_Value(pRetVal: CValuesRef<*>?): Int = memScoped { get_Value(pRetVal?.getPointer(this)) }
    fun get_IsReadOnly(pRetVal: CPointer<*>?): Int = checkHresult(abiIValueProvider_5(ptr, pRetVal))
    fun get_IsReadOnly(pRetVal: CValuesRef<*>?): Int = memScoped { get_IsReadOnly(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7935180u, 0x6fb3u, 0x4201u, 0xb1747df73adbf64auL)
    }
}

interface IValueProviderImpl {
    fun SetValue(`val`: COpaquePointer?): Int
    fun get_Value(pRetVal: COpaquePointer?): Int
    fun get_IsReadOnly(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7935180u, 0x6fb3u, 0x4201u, 0xb1747df73adbf64auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc7935180u, 0x6fb3u, 0x4201u, 0xb1747df73adbf64auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueProviderImpl).SetValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueProviderImpl).get_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IValueProviderImpl).get_IsReadOnly(a0) } },
            ))
        }
    }
}

private fun abiIVirtualizedItemProvider_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IVirtualizedItemProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Realize(): Int = checkHresult(abiIVirtualizedItemProvider_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb98b665u, 0x2d35u, 0x4facu, 0xad35f3c60d0c0b8buL)
    }
}

interface IVirtualizedItemProviderImpl {
    fun Realize(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb98b665u, 0x2d35u, 0x4facu, 0xad35f3c60d0c0b8buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcb98b665u, 0x2d35u, 0x4facu, 0xad35f3c60d0c0b8buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVirtualizedItemProviderImpl).Realize() } },
            ))
        }
    }
}

private fun abiIWindowProvider_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWindowProvider_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWindowProvider_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWindowProvider_6_67958(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowProvider_7_67959(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowProvider_8_67960(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowProvider_9_67961(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowProvider_10_67962(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowProvider_11_67963(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWindowProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetVisualState(state: Int): Int = checkHresult(abiIWindowProvider_3(ptr, state))
    fun Close(): Int = checkHresult(abiIWindowProvider_4(ptr))
    fun WaitForInputIdle(milliseconds: Int, pRetVal: CPointer<*>?): Int = checkHresult(abiIWindowProvider_5(ptr, milliseconds, pRetVal))
    fun WaitForInputIdle(milliseconds: Int, pRetVal: CValuesRef<*>?): Int = memScoped { WaitForInputIdle(milliseconds, pRetVal?.getPointer(this)) }
    fun get_CanMaximize(pRetVal: CPointer<*>?): Int = checkHresult(abiIWindowProvider_6_67958(ptr, pRetVal))
    fun get_CanMaximize(pRetVal: CValuesRef<*>?): Int = memScoped { get_CanMaximize(pRetVal?.getPointer(this)) }
    fun get_CanMinimize(pRetVal: CPointer<*>?): Int = checkHresult(abiIWindowProvider_7_67959(ptr, pRetVal))
    fun get_CanMinimize(pRetVal: CValuesRef<*>?): Int = memScoped { get_CanMinimize(pRetVal?.getPointer(this)) }
    fun get_IsModal(pRetVal: CPointer<*>?): Int = checkHresult(abiIWindowProvider_8_67960(ptr, pRetVal))
    fun get_IsModal(pRetVal: CValuesRef<*>?): Int = memScoped { get_IsModal(pRetVal?.getPointer(this)) }
    fun get_WindowVisualState(pRetVal: CPointer<*>?): Int = checkHresult(abiIWindowProvider_9_67961(ptr, pRetVal))
    fun get_WindowVisualState(pRetVal: CValuesRef<*>?): Int = memScoped { get_WindowVisualState(pRetVal?.getPointer(this)) }
    fun get_WindowInteractionState(pRetVal: CPointer<*>?): Int = checkHresult(abiIWindowProvider_10_67962(ptr, pRetVal))
    fun get_WindowInteractionState(pRetVal: CValuesRef<*>?): Int = memScoped { get_WindowInteractionState(pRetVal?.getPointer(this)) }
    fun get_IsTopmost(pRetVal: CPointer<*>?): Int = checkHresult(abiIWindowProvider_11_67963(ptr, pRetVal))
    fun get_IsTopmost(pRetVal: CValuesRef<*>?): Int = memScoped { get_IsTopmost(pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x987df77bu, 0xdb06u, 0x4d77u, 0x8f8a86a9c3bb90b9uL)
    }
}

interface IWindowProviderImpl {
    fun SetVisualState(state: Int): Int
    fun Close(): Int
    fun WaitForInputIdle(milliseconds: Int, pRetVal: COpaquePointer?): Int
    fun get_CanMaximize(pRetVal: COpaquePointer?): Int
    fun get_CanMinimize(pRetVal: COpaquePointer?): Int
    fun get_IsModal(pRetVal: COpaquePointer?): Int
    fun get_WindowVisualState(pRetVal: COpaquePointer?): Int
    fun get_WindowInteractionState(pRetVal: COpaquePointer?): Int
    fun get_IsTopmost(pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x987df77bu, 0xdb06u, 0x4d77u, 0x8f8a86a9c3bb90b9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x987df77bu, 0xdb06u, 0x4d77u, 0x8f8a86a9c3bb90b9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWindowProviderImpl).SetVisualState(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWindowProviderImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWindowProviderImpl).WaitForInputIdle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowProviderImpl).get_CanMaximize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowProviderImpl).get_CanMinimize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowProviderImpl).get_IsModal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowProviderImpl).get_WindowVisualState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowProviderImpl).get_WindowInteractionState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowProviderImpl).get_IsTopmost(a0) } },
            ))
        }
    }
}

typealias LiveSetting = Int

const val Off: Int = 0

const val Polite: Int = 1

const val Assertive: Int = 2

class MOUSEKEYS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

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
    var iMaxSpeed: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var iTimeToMaxSpeed: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var iCtrlSpeed: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwReserved1: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwReserved2: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class MSAAMENUINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwMSAASignature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cchWText: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pszWText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias NavigateDirection = Int

const val NavigateDirection_Parent: Int = 0

const val NavigateDirection_NextSibling: Int = 1

const val NavigateDirection_PreviousSibling: Int = 2

const val NavigateDirection_FirstChild: Int = 3

const val NavigateDirection_LastChild: Int = 4

typealias NormalizeState = Int

const val NormalizeState_None: Int = 0

const val NormalizeState_View: Int = 1

const val NormalizeState_Custom: Int = 2

typealias NotificationKind = Int

const val NotificationKind_ItemAdded: Int = 0

const val NotificationKind_ItemRemoved: Int = 1

const val NotificationKind_ActionCompleted: Int = 2

const val NotificationKind_ActionAborted: Int = 3

const val NotificationKind_Other: Int = 4

typealias NotificationProcessing = Int

const val NotificationProcessing_ImportantAll: Int = 0

const val NotificationProcessing_ImportantMostRecent: Int = 1

const val NotificationProcessing_All: Int = 2

const val NotificationProcessing_MostRecent: Int = 3

const val NotificationProcessing_CurrentThenMostRecent: Int = 4

const val NotificationProcessing_ImportantCurrentThenMostRecent: Int = 5

typealias OrientationType = Int

const val OrientationType_None: Int = 0

const val OrientationType_Horizontal: Int = 1

const val OrientationType_Vertical: Int = 2

typealias OutlineStyles = Int

const val OutlineStyles_None: Int = 0

const val OutlineStyles_Outline: Int = 1

const val OutlineStyles_Shadow: Int = 2

const val OutlineStyles_Engraved: Int = 4

const val OutlineStyles_Embossed: Int = 8

typealias PropertyConditionFlags = Int

const val PropertyConditionFlags_None: Int = 0

const val PropertyConditionFlags_IgnoreCase: Int = 1

const val PropertyConditionFlags_MatchSubstring: Int = 2

typealias ProviderOptions = Int

const val ProviderOptions_ClientSideProvider: Int = 1

const val ProviderOptions_ServerSideProvider: Int = 2

const val ProviderOptions_NonClientAreaProvider: Int = 4

const val ProviderOptions_OverrideProvider: Int = 8

const val ProviderOptions_ProviderOwnsSetFocus: Int = 16

const val ProviderOptions_UseComThreading: Int = 32

const val ProviderOptions_RefuseNonClientSupport: Int = 64

const val ProviderOptions_HasNativeIAccessible: Int = 128

const val ProviderOptions_UseClientCoordinates: Int = 256

typealias ProviderType = Int

const val ProviderType_BaseHwnd: Int = 0

const val ProviderType_Proxy: Int = 1

const val ProviderType_NonClientArea: Int = 2

typealias RowOrColumnMajor = Int

const val RowOrColumnMajor_RowMajor: Int = 0

const val RowOrColumnMajor_ColumnMajor: Int = 1

const val RowOrColumnMajor_Indeterminate: Int = 2

class SERIALKEYSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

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
    var lpszActivePort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var iBaudRate: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var iPortState: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var iActive: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class SERIALKEYSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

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
    var lpszActivePort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var iBaudRate: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var iPortState: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var iActive: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias SERIALKEYS_FLAGS = UInt

const val SERKF_AVAILABLE: UInt = 0x2u

const val SERKF_INDICATOR: UInt = 0x4u

const val SERKF_SERIALKEYSON: UInt = 0x1u

class SOUNDSENTRYA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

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
    var iFSTextEffect: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var iFSTextEffectMSec: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var iFSTextEffectColorBits: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var iFSGrafEffect: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var iFSGrafEffectMSec: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var iFSGrafEffectColor: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var iWindowsEffect: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var iWindowsEffectMSec: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var lpszWindowsEffectDLL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var iWindowsEffectOrdinal: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class SOUNDSENTRYW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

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
    var iFSTextEffect: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var iFSTextEffectMSec: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var iFSTextEffectColorBits: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var iFSGrafEffect: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var iFSGrafEffectMSec: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var iFSGrafEffectColor: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var iWindowsEffect: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var iWindowsEffectMSec: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var lpszWindowsEffectDLL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var iWindowsEffectOrdinal: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

typealias SOUNDSENTRY_FLAGS = UInt

const val SSF_SOUNDSENTRYON: UInt = 0x1u

const val SSF_AVAILABLE: UInt = 0x2u

const val SSF_INDICATOR: UInt = 0x4u

typealias SOUNDSENTRY_TEXT_EFFECT = UInt

const val SSTF_BORDER: UInt = 0x2u

const val SSTF_CHARS: UInt = 0x1u

const val SSTF_DISPLAY: UInt = 0x3u

const val SSTF_NONE: UInt = 0x0u

typealias SOUNDSENTRY_WINDOWS_EFFECT = UInt

const val SSWF_CUSTOM: UInt = 0x4u

const val SSWF_DISPLAY: UInt = 0x3u

const val SSWF_NONE: UInt = 0x0u

const val SSWF_TITLE: UInt = 0x1u

const val SSWF_WINDOW: UInt = 0x2u

typealias SOUND_SENTRY_GRAPHICS_EFFECT = UInt

const val SSGF_DISPLAY: UInt = 0x3u

const val SSGF_NONE: UInt = 0x0u

class STICKYKEYS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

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
}

typealias STICKYKEYS_FLAGS = UInt

const val SKF_STICKYKEYSON: UInt = 0x1u

const val SKF_AVAILABLE: UInt = 0x2u

const val SKF_HOTKEYACTIVE: UInt = 0x4u

const val SKF_CONFIRMHOTKEY: UInt = 0x8u

const val SKF_HOTKEYSOUND: UInt = 0x10u

const val SKF_INDICATOR: UInt = 0x20u

const val SKF_AUDIBLEFEEDBACK: UInt = 0x40u

const val SKF_TRISTATE: UInt = 0x80u

const val SKF_TWOKEYSOFF: UInt = 0x100u

const val SKF_LALTLATCHED: UInt = 0x10000000u

const val SKF_LCTLLATCHED: UInt = 0x4000000u

const val SKF_LSHIFTLATCHED: UInt = 0x1000000u

const val SKF_RALTLATCHED: UInt = 0x20000000u

const val SKF_RCTLLATCHED: UInt = 0x8000000u

const val SKF_RSHIFTLATCHED: UInt = 0x2000000u

const val SKF_LWINLATCHED: UInt = 0x40000000u

const val SKF_RWINLATCHED: UInt = 0x80000000u

const val SKF_LALTLOCKED: UInt = 0x100000u

const val SKF_LCTLLOCKED: UInt = 0x40000u

const val SKF_LSHIFTLOCKED: UInt = 0x10000u

const val SKF_RALTLOCKED: UInt = 0x200000u

const val SKF_RCTLLOCKED: UInt = 0x80000u

const val SKF_RSHIFTLOCKED: UInt = 0x20000u

const val SKF_LWINLOCKED: UInt = 0x400000u

const val SKF_RWINLOCKED: UInt = 0x800000u

typealias SayAsInterpretAs = Int

const val SayAsInterpretAs_None: Int = 0

const val SayAsInterpretAs_Spell: Int = 1

const val SayAsInterpretAs_Cardinal: Int = 2

const val SayAsInterpretAs_Ordinal: Int = 3

const val SayAsInterpretAs_Number: Int = 4

const val SayAsInterpretAs_Date: Int = 5

const val SayAsInterpretAs_Time: Int = 6

const val SayAsInterpretAs_Telephone: Int = 7

const val SayAsInterpretAs_Currency: Int = 8

const val SayAsInterpretAs_Net: Int = 9

const val SayAsInterpretAs_Url: Int = 10

const val SayAsInterpretAs_Address: Int = 11

const val SayAsInterpretAs_Alphanumeric: Int = 12

const val SayAsInterpretAs_Name: Int = 13

const val SayAsInterpretAs_Media: Int = 14

const val SayAsInterpretAs_Date_MonthDayYear: Int = 15

const val SayAsInterpretAs_Date_DayMonthYear: Int = 16

const val SayAsInterpretAs_Date_YearMonthDay: Int = 17

const val SayAsInterpretAs_Date_YearMonth: Int = 18

const val SayAsInterpretAs_Date_MonthYear: Int = 19

const val SayAsInterpretAs_Date_DayMonth: Int = 20

const val SayAsInterpretAs_Date_MonthDay: Int = 21

const val SayAsInterpretAs_Date_Year: Int = 22

const val SayAsInterpretAs_Time_HoursMinutesSeconds12: Int = 23

const val SayAsInterpretAs_Time_HoursMinutes12: Int = 24

const val SayAsInterpretAs_Time_HoursMinutesSeconds24: Int = 25

const val SayAsInterpretAs_Time_HoursMinutes24: Int = 26

typealias ScrollAmount = Int

const val ScrollAmount_LargeDecrement: Int = 0

const val ScrollAmount_SmallDecrement: Int = 1

const val ScrollAmount_NoAmount: Int = 2

const val ScrollAmount_LargeIncrement: Int = 3

const val ScrollAmount_SmallIncrement: Int = 4

typealias StructureChangeType = Int

const val StructureChangeType_ChildAdded: Int = 0

const val StructureChangeType_ChildRemoved: Int = 1

const val StructureChangeType_ChildrenInvalidated: Int = 2

const val StructureChangeType_ChildrenBulkAdded: Int = 3

const val StructureChangeType_ChildrenBulkRemoved: Int = 4

const val StructureChangeType_ChildrenReordered: Int = 5

typealias SupportedTextSelection = Int

const val SupportedTextSelection_None: Int = 0

const val SupportedTextSelection_Single: Int = 1

const val SupportedTextSelection_Multiple: Int = 2

typealias SynchronizedInputType = Int

const val SynchronizedInputType_KeyUp: Int = 1

const val SynchronizedInputType_KeyDown: Int = 2

const val SynchronizedInputType_LeftMouseUp: Int = 4

const val SynchronizedInputType_LeftMouseDown: Int = 8

const val SynchronizedInputType_RightMouseUp: Int = 16

const val SynchronizedInputType_RightMouseDown: Int = 32

class TOGGLEKEYS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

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
}

typealias TextDecorationLineStyle = Int

const val TextDecorationLineStyle_None: Int = 0

const val TextDecorationLineStyle_Single: Int = 1

const val TextDecorationLineStyle_WordsOnly: Int = 2

const val TextDecorationLineStyle_Double: Int = 3

const val TextDecorationLineStyle_Dot: Int = 4

const val TextDecorationLineStyle_Dash: Int = 5

const val TextDecorationLineStyle_DashDot: Int = 6

const val TextDecorationLineStyle_DashDotDot: Int = 7

const val TextDecorationLineStyle_Wavy: Int = 8

const val TextDecorationLineStyle_ThickSingle: Int = 9

const val TextDecorationLineStyle_DoubleWavy: Int = 11

const val TextDecorationLineStyle_ThickWavy: Int = 12

const val TextDecorationLineStyle_LongDash: Int = 13

const val TextDecorationLineStyle_ThickDash: Int = 14

const val TextDecorationLineStyle_ThickDashDot: Int = 15

const val TextDecorationLineStyle_ThickDashDotDot: Int = 16

const val TextDecorationLineStyle_ThickDot: Int = 17

const val TextDecorationLineStyle_ThickLongDash: Int = 18

const val TextDecorationLineStyle_Other: Int = -1

typealias TextEditChangeType = Int

const val TextEditChangeType_None: Int = 0

const val TextEditChangeType_AutoCorrect: Int = 1

const val TextEditChangeType_Composition: Int = 2

const val TextEditChangeType_CompositionFinalized: Int = 3

const val TextEditChangeType_AutoComplete: Int = 4

typealias TextPatternRangeEndpoint = Int

const val TextPatternRangeEndpoint_Start: Int = 0

const val TextPatternRangeEndpoint_End: Int = 1

typealias TextUnit = Int

const val TextUnit_Character: Int = 0

const val TextUnit_Format: Int = 1

const val TextUnit_Word: Int = 2

const val TextUnit_Line: Int = 3

const val TextUnit_Paragraph: Int = 4

const val TextUnit_Page: Int = 5

const val TextUnit_Document: Int = 6

typealias ToggleState = Int

const val ToggleState_Off: Int = 0

const val ToggleState_On: Int = 1

const val ToggleState_Indeterminate: Int = 2

typealias TreeScope = Int

const val TreeScope_None: Int = 0

const val TreeScope_Element: Int = 1

const val TreeScope_Children: Int = 2

const val TreeScope_Descendants: Int = 4

const val TreeScope_Parent: Int = 8

const val TreeScope_Ancestors: Int = 16

const val TreeScope_Subtree: Int = 7

typealias TreeTraversalOptions = Int

const val TreeTraversalOptions_Default: Int = 0

const val TreeTraversalOptions_PostOrder: Int = 1

const val TreeTraversalOptions_LastToFirstOrder: Int = 2

typealias UIA_ANNOTATIONTYPE = Int

const val AnnotationType_Unknown: Int = 60000

const val AnnotationType_SpellingError: Int = 60001

const val AnnotationType_GrammarError: Int = 60002

const val AnnotationType_Comment: Int = 60003

const val AnnotationType_FormulaError: Int = 60004

const val AnnotationType_TrackChanges: Int = 60005

const val AnnotationType_Header: Int = 60006

const val AnnotationType_Footer: Int = 60007

const val AnnotationType_Highlighted: Int = 60008

const val AnnotationType_Endnote: Int = 60009

const val AnnotationType_Footnote: Int = 60010

const val AnnotationType_InsertionChange: Int = 60011

const val AnnotationType_DeletionChange: Int = 60012

const val AnnotationType_MoveChange: Int = 60013

const val AnnotationType_FormatChange: Int = 60014

const val AnnotationType_UnsyncedChange: Int = 60015

const val AnnotationType_EditingLockedChange: Int = 60016

const val AnnotationType_ExternalChange: Int = 60017

const val AnnotationType_ConflictingChange: Int = 60018

const val AnnotationType_Author: Int = 60019

const val AnnotationType_AdvancedProofingIssue: Int = 60020

const val AnnotationType_DataValidationError: Int = 60021

const val AnnotationType_CircularReferenceError: Int = 60022

const val AnnotationType_Mathematics: Int = 60023

const val AnnotationType_Sensitive: Int = 60024

typealias UIA_CHANGE_ID = Int

const val UIA_SummaryChangeId: Int = 90000

typealias UIA_CONTROLTYPE_ID = Int

const val UIA_ButtonControlTypeId: Int = 50000

const val UIA_CalendarControlTypeId: Int = 50001

const val UIA_CheckBoxControlTypeId: Int = 50002

const val UIA_ComboBoxControlTypeId: Int = 50003

const val UIA_EditControlTypeId: Int = 50004

const val UIA_HyperlinkControlTypeId: Int = 50005

const val UIA_ImageControlTypeId: Int = 50006

const val UIA_ListItemControlTypeId: Int = 50007

const val UIA_ListControlTypeId: Int = 50008

const val UIA_MenuControlTypeId: Int = 50009

const val UIA_MenuBarControlTypeId: Int = 50010

const val UIA_MenuItemControlTypeId: Int = 50011

const val UIA_ProgressBarControlTypeId: Int = 50012

const val UIA_RadioButtonControlTypeId: Int = 50013

const val UIA_ScrollBarControlTypeId: Int = 50014

const val UIA_SliderControlTypeId: Int = 50015

const val UIA_SpinnerControlTypeId: Int = 50016

const val UIA_StatusBarControlTypeId: Int = 50017

const val UIA_TabControlTypeId: Int = 50018

const val UIA_TabItemControlTypeId: Int = 50019

const val UIA_TextControlTypeId: Int = 50020

const val UIA_ToolBarControlTypeId: Int = 50021

const val UIA_ToolTipControlTypeId: Int = 50022

const val UIA_TreeControlTypeId: Int = 50023

const val UIA_TreeItemControlTypeId: Int = 50024

const val UIA_CustomControlTypeId: Int = 50025

const val UIA_GroupControlTypeId: Int = 50026

const val UIA_ThumbControlTypeId: Int = 50027

const val UIA_DataGridControlTypeId: Int = 50028

const val UIA_DataItemControlTypeId: Int = 50029

const val UIA_DocumentControlTypeId: Int = 50030

const val UIA_SplitButtonControlTypeId: Int = 50031

const val UIA_WindowControlTypeId: Int = 50032

const val UIA_PaneControlTypeId: Int = 50033

const val UIA_HeaderControlTypeId: Int = 50034

const val UIA_HeaderItemControlTypeId: Int = 50035

const val UIA_TableControlTypeId: Int = 50036

const val UIA_TitleBarControlTypeId: Int = 50037

const val UIA_SeparatorControlTypeId: Int = 50038

const val UIA_SemanticZoomControlTypeId: Int = 50039

const val UIA_AppBarControlTypeId: Int = 50040

typealias UIA_EVENT_ID = Int

const val UIA_ToolTipOpenedEventId: Int = 20000

const val UIA_ToolTipClosedEventId: Int = 20001

const val UIA_StructureChangedEventId: Int = 20002

const val UIA_MenuOpenedEventId: Int = 20003

const val UIA_AutomationPropertyChangedEventId: Int = 20004

const val UIA_AutomationFocusChangedEventId: Int = 20005

const val UIA_AsyncContentLoadedEventId: Int = 20006

const val UIA_MenuClosedEventId: Int = 20007

const val UIA_LayoutInvalidatedEventId: Int = 20008

const val UIA_Invoke_InvokedEventId: Int = 20009

const val UIA_SelectionItem_ElementAddedToSelectionEventId: Int = 20010

const val UIA_SelectionItem_ElementRemovedFromSelectionEventId: Int = 20011

const val UIA_SelectionItem_ElementSelectedEventId: Int = 20012

const val UIA_Selection_InvalidatedEventId: Int = 20013

const val UIA_Text_TextSelectionChangedEventId: Int = 20014

const val UIA_Text_TextChangedEventId: Int = 20015

const val UIA_Window_WindowOpenedEventId: Int = 20016

const val UIA_Window_WindowClosedEventId: Int = 20017

const val UIA_MenuModeStartEventId: Int = 20018

const val UIA_MenuModeEndEventId: Int = 20019

const val UIA_InputReachedTargetEventId: Int = 20020

const val UIA_InputReachedOtherElementEventId: Int = 20021

const val UIA_InputDiscardedEventId: Int = 20022

const val UIA_SystemAlertEventId: Int = 20023

const val UIA_LiveRegionChangedEventId: Int = 20024

const val UIA_HostedFragmentRootsInvalidatedEventId: Int = 20025

const val UIA_Drag_DragStartEventId: Int = 20026

const val UIA_Drag_DragCancelEventId: Int = 20027

const val UIA_Drag_DragCompleteEventId: Int = 20028

const val UIA_DropTarget_DragEnterEventId: Int = 20029

const val UIA_DropTarget_DragLeaveEventId: Int = 20030

const val UIA_DropTarget_DroppedEventId: Int = 20031

const val UIA_TextEdit_TextChangedEventId: Int = 20032

const val UIA_TextEdit_ConversionTargetChangedEventId: Int = 20033

const val UIA_ChangesEventId: Int = 20034

const val UIA_NotificationEventId: Int = 20035

const val UIA_ActiveTextPositionChangedEventId: Int = 20036

typealias UIA_HEADINGLEVEL_ID = Int

const val HeadingLevel_None: Int = 80050

const val HeadingLevel1: Int = 80051

const val HeadingLevel2: Int = 80052

const val HeadingLevel3: Int = 80053

const val HeadingLevel4: Int = 80054

const val HeadingLevel5: Int = 80055

const val HeadingLevel6: Int = 80056

const val HeadingLevel7: Int = 80057

const val HeadingLevel8: Int = 80058

const val HeadingLevel9: Int = 80059

typealias UIA_LANDMARKTYPE_ID = Int

const val UIA_CustomLandmarkTypeId: Int = 80000

const val UIA_FormLandmarkTypeId: Int = 80001

const val UIA_MainLandmarkTypeId: Int = 80002

const val UIA_NavigationLandmarkTypeId: Int = 80003

const val UIA_SearchLandmarkTypeId: Int = 80004

typealias UIA_METADATA_ID = Int

const val UIA_SayAsInterpretAsMetadataId: Int = 100000

typealias UIA_PATTERN_ID = Int

const val UIA_InvokePatternId: Int = 10000

const val UIA_SelectionPatternId: Int = 10001

const val UIA_ValuePatternId: Int = 10002

const val UIA_RangeValuePatternId: Int = 10003

const val UIA_ScrollPatternId: Int = 10004

const val UIA_ExpandCollapsePatternId: Int = 10005

const val UIA_GridPatternId: Int = 10006

const val UIA_GridItemPatternId: Int = 10007

const val UIA_MultipleViewPatternId: Int = 10008

const val UIA_WindowPatternId: Int = 10009

const val UIA_SelectionItemPatternId: Int = 10010

const val UIA_DockPatternId: Int = 10011

const val UIA_TablePatternId: Int = 10012

const val UIA_TableItemPatternId: Int = 10013

const val UIA_TextPatternId: Int = 10014

const val UIA_TogglePatternId: Int = 10015

const val UIA_TransformPatternId: Int = 10016

const val UIA_ScrollItemPatternId: Int = 10017

const val UIA_LegacyIAccessiblePatternId: Int = 10018

const val UIA_ItemContainerPatternId: Int = 10019

const val UIA_VirtualizedItemPatternId: Int = 10020

const val UIA_SynchronizedInputPatternId: Int = 10021

const val UIA_ObjectModelPatternId: Int = 10022

const val UIA_AnnotationPatternId: Int = 10023

const val UIA_TextPattern2Id: Int = 10024

const val UIA_StylesPatternId: Int = 10025

const val UIA_SpreadsheetPatternId: Int = 10026

const val UIA_SpreadsheetItemPatternId: Int = 10027

const val UIA_TransformPattern2Id: Int = 10028

const val UIA_TextChildPatternId: Int = 10029

const val UIA_DragPatternId: Int = 10030

const val UIA_DropTargetPatternId: Int = 10031

const val UIA_TextEditPatternId: Int = 10032

const val UIA_CustomNavigationPatternId: Int = 10033

const val UIA_SelectionPattern2Id: Int = 10034

typealias UIA_PROPERTY_ID = Int

const val UIA_RuntimeIdPropertyId: Int = 30000

const val UIA_BoundingRectanglePropertyId: Int = 30001

const val UIA_ProcessIdPropertyId: Int = 30002

const val UIA_ControlTypePropertyId: Int = 30003

const val UIA_LocalizedControlTypePropertyId: Int = 30004

const val UIA_NamePropertyId: Int = 30005

const val UIA_AcceleratorKeyPropertyId: Int = 30006

const val UIA_AccessKeyPropertyId: Int = 30007

const val UIA_HasKeyboardFocusPropertyId: Int = 30008

const val UIA_IsKeyboardFocusablePropertyId: Int = 30009

const val UIA_IsEnabledPropertyId: Int = 30010

const val UIA_AutomationIdPropertyId: Int = 30011

const val UIA_ClassNamePropertyId: Int = 30012

const val UIA_HelpTextPropertyId: Int = 30013

const val UIA_ClickablePointPropertyId: Int = 30014

const val UIA_CulturePropertyId: Int = 30015

const val UIA_IsControlElementPropertyId: Int = 30016

const val UIA_IsContentElementPropertyId: Int = 30017

const val UIA_LabeledByPropertyId: Int = 30018

const val UIA_IsPasswordPropertyId: Int = 30019

const val UIA_NativeWindowHandlePropertyId: Int = 30020

const val UIA_ItemTypePropertyId: Int = 30021

const val UIA_IsOffscreenPropertyId: Int = 30022

const val UIA_OrientationPropertyId: Int = 30023

const val UIA_FrameworkIdPropertyId: Int = 30024

const val UIA_IsRequiredForFormPropertyId: Int = 30025

const val UIA_ItemStatusPropertyId: Int = 30026

const val UIA_IsDockPatternAvailablePropertyId: Int = 30027

const val UIA_IsExpandCollapsePatternAvailablePropertyId: Int = 30028

const val UIA_IsGridItemPatternAvailablePropertyId: Int = 30029

const val UIA_IsGridPatternAvailablePropertyId: Int = 30030

const val UIA_IsInvokePatternAvailablePropertyId: Int = 30031

const val UIA_IsMultipleViewPatternAvailablePropertyId: Int = 30032

const val UIA_IsRangeValuePatternAvailablePropertyId: Int = 30033

const val UIA_IsScrollPatternAvailablePropertyId: Int = 30034

const val UIA_IsScrollItemPatternAvailablePropertyId: Int = 30035

const val UIA_IsSelectionItemPatternAvailablePropertyId: Int = 30036

const val UIA_IsSelectionPatternAvailablePropertyId: Int = 30037

const val UIA_IsTablePatternAvailablePropertyId: Int = 30038

const val UIA_IsTableItemPatternAvailablePropertyId: Int = 30039

const val UIA_IsTextPatternAvailablePropertyId: Int = 30040

const val UIA_IsTogglePatternAvailablePropertyId: Int = 30041

const val UIA_IsTransformPatternAvailablePropertyId: Int = 30042

const val UIA_IsValuePatternAvailablePropertyId: Int = 30043

const val UIA_IsWindowPatternAvailablePropertyId: Int = 30044

const val UIA_ValueValuePropertyId: Int = 30045

const val UIA_ValueIsReadOnlyPropertyId: Int = 30046

const val UIA_RangeValueValuePropertyId: Int = 30047

const val UIA_RangeValueIsReadOnlyPropertyId: Int = 30048

const val UIA_RangeValueMinimumPropertyId: Int = 30049

const val UIA_RangeValueMaximumPropertyId: Int = 30050

const val UIA_RangeValueLargeChangePropertyId: Int = 30051

const val UIA_RangeValueSmallChangePropertyId: Int = 30052

const val UIA_ScrollHorizontalScrollPercentPropertyId: Int = 30053

const val UIA_ScrollHorizontalViewSizePropertyId: Int = 30054

const val UIA_ScrollVerticalScrollPercentPropertyId: Int = 30055

const val UIA_ScrollVerticalViewSizePropertyId: Int = 30056

const val UIA_ScrollHorizontallyScrollablePropertyId: Int = 30057

const val UIA_ScrollVerticallyScrollablePropertyId: Int = 30058

const val UIA_SelectionSelectionPropertyId: Int = 30059

const val UIA_SelectionCanSelectMultiplePropertyId: Int = 30060

const val UIA_SelectionIsSelectionRequiredPropertyId: Int = 30061

const val UIA_GridRowCountPropertyId: Int = 30062

const val UIA_GridColumnCountPropertyId: Int = 30063

const val UIA_GridItemRowPropertyId: Int = 30064

const val UIA_GridItemColumnPropertyId: Int = 30065

const val UIA_GridItemRowSpanPropertyId: Int = 30066

const val UIA_GridItemColumnSpanPropertyId: Int = 30067

const val UIA_GridItemContainingGridPropertyId: Int = 30068

const val UIA_DockDockPositionPropertyId: Int = 30069

const val UIA_ExpandCollapseExpandCollapseStatePropertyId: Int = 30070

const val UIA_MultipleViewCurrentViewPropertyId: Int = 30071

const val UIA_MultipleViewSupportedViewsPropertyId: Int = 30072

const val UIA_WindowCanMaximizePropertyId: Int = 30073

const val UIA_WindowCanMinimizePropertyId: Int = 30074

const val UIA_WindowWindowVisualStatePropertyId: Int = 30075

const val UIA_WindowWindowInteractionStatePropertyId: Int = 30076

const val UIA_WindowIsModalPropertyId: Int = 30077

const val UIA_WindowIsTopmostPropertyId: Int = 30078

const val UIA_SelectionItemIsSelectedPropertyId: Int = 30079

const val UIA_SelectionItemSelectionContainerPropertyId: Int = 30080

const val UIA_TableRowHeadersPropertyId: Int = 30081

const val UIA_TableColumnHeadersPropertyId: Int = 30082

const val UIA_TableRowOrColumnMajorPropertyId: Int = 30083

const val UIA_TableItemRowHeaderItemsPropertyId: Int = 30084

const val UIA_TableItemColumnHeaderItemsPropertyId: Int = 30085

const val UIA_ToggleToggleStatePropertyId: Int = 30086

const val UIA_TransformCanMovePropertyId: Int = 30087

const val UIA_TransformCanResizePropertyId: Int = 30088

const val UIA_TransformCanRotatePropertyId: Int = 30089

const val UIA_IsLegacyIAccessiblePatternAvailablePropertyId: Int = 30090

const val UIA_LegacyIAccessibleChildIdPropertyId: Int = 30091

const val UIA_LegacyIAccessibleNamePropertyId: Int = 30092

const val UIA_LegacyIAccessibleValuePropertyId: Int = 30093

const val UIA_LegacyIAccessibleDescriptionPropertyId: Int = 30094

const val UIA_LegacyIAccessibleRolePropertyId: Int = 30095

const val UIA_LegacyIAccessibleStatePropertyId: Int = 30096

const val UIA_LegacyIAccessibleHelpPropertyId: Int = 30097

const val UIA_LegacyIAccessibleKeyboardShortcutPropertyId: Int = 30098

const val UIA_LegacyIAccessibleSelectionPropertyId: Int = 30099

const val UIA_LegacyIAccessibleDefaultActionPropertyId: Int = 30100

const val UIA_AriaRolePropertyId: Int = 30101

const val UIA_AriaPropertiesPropertyId: Int = 30102

const val UIA_IsDataValidForFormPropertyId: Int = 30103

const val UIA_ControllerForPropertyId: Int = 30104

const val UIA_DescribedByPropertyId: Int = 30105

const val UIA_FlowsToPropertyId: Int = 30106

const val UIA_ProviderDescriptionPropertyId: Int = 30107

const val UIA_IsItemContainerPatternAvailablePropertyId: Int = 30108

const val UIA_IsVirtualizedItemPatternAvailablePropertyId: Int = 30109

const val UIA_IsSynchronizedInputPatternAvailablePropertyId: Int = 30110

const val UIA_OptimizeForVisualContentPropertyId: Int = 30111

const val UIA_IsObjectModelPatternAvailablePropertyId: Int = 30112

const val UIA_AnnotationAnnotationTypeIdPropertyId: Int = 30113

const val UIA_AnnotationAnnotationTypeNamePropertyId: Int = 30114

const val UIA_AnnotationAuthorPropertyId: Int = 30115

const val UIA_AnnotationDateTimePropertyId: Int = 30116

const val UIA_AnnotationTargetPropertyId: Int = 30117

const val UIA_IsAnnotationPatternAvailablePropertyId: Int = 30118

const val UIA_IsTextPattern2AvailablePropertyId: Int = 30119

const val UIA_StylesStyleIdPropertyId: Int = 30120

const val UIA_StylesStyleNamePropertyId: Int = 30121

const val UIA_StylesFillColorPropertyId: Int = 30122

const val UIA_StylesFillPatternStylePropertyId: Int = 30123

const val UIA_StylesShapePropertyId: Int = 30124

const val UIA_StylesFillPatternColorPropertyId: Int = 30125

const val UIA_StylesExtendedPropertiesPropertyId: Int = 30126

const val UIA_IsStylesPatternAvailablePropertyId: Int = 30127

const val UIA_IsSpreadsheetPatternAvailablePropertyId: Int = 30128

const val UIA_SpreadsheetItemFormulaPropertyId: Int = 30129

const val UIA_SpreadsheetItemAnnotationObjectsPropertyId: Int = 30130

const val UIA_SpreadsheetItemAnnotationTypesPropertyId: Int = 30131

const val UIA_IsSpreadsheetItemPatternAvailablePropertyId: Int = 30132

const val UIA_Transform2CanZoomPropertyId: Int = 30133

const val UIA_IsTransformPattern2AvailablePropertyId: Int = 30134

const val UIA_LiveSettingPropertyId: Int = 30135

const val UIA_IsTextChildPatternAvailablePropertyId: Int = 30136

const val UIA_IsDragPatternAvailablePropertyId: Int = 30137

const val UIA_DragIsGrabbedPropertyId: Int = 30138

const val UIA_DragDropEffectPropertyId: Int = 30139

const val UIA_DragDropEffectsPropertyId: Int = 30140

const val UIA_IsDropTargetPatternAvailablePropertyId: Int = 30141

const val UIA_DropTargetDropTargetEffectPropertyId: Int = 30142

const val UIA_DropTargetDropTargetEffectsPropertyId: Int = 30143

const val UIA_DragGrabbedItemsPropertyId: Int = 30144

const val UIA_Transform2ZoomLevelPropertyId: Int = 30145

const val UIA_Transform2ZoomMinimumPropertyId: Int = 30146

const val UIA_Transform2ZoomMaximumPropertyId: Int = 30147

const val UIA_FlowsFromPropertyId: Int = 30148

const val UIA_IsTextEditPatternAvailablePropertyId: Int = 30149

const val UIA_IsPeripheralPropertyId: Int = 30150

const val UIA_IsCustomNavigationPatternAvailablePropertyId: Int = 30151

const val UIA_PositionInSetPropertyId: Int = 30152

const val UIA_SizeOfSetPropertyId: Int = 30153

const val UIA_LevelPropertyId: Int = 30154

const val UIA_AnnotationTypesPropertyId: Int = 30155

const val UIA_AnnotationObjectsPropertyId: Int = 30156

const val UIA_LandmarkTypePropertyId: Int = 30157

const val UIA_LocalizedLandmarkTypePropertyId: Int = 30158

const val UIA_FullDescriptionPropertyId: Int = 30159

const val UIA_FillColorPropertyId: Int = 30160

const val UIA_OutlineColorPropertyId: Int = 30161

const val UIA_FillTypePropertyId: Int = 30162

const val UIA_VisualEffectsPropertyId: Int = 30163

const val UIA_OutlineThicknessPropertyId: Int = 30164

const val UIA_CenterPointPropertyId: Int = 30165

const val UIA_RotationPropertyId: Int = 30166

const val UIA_SizePropertyId: Int = 30167

const val UIA_IsSelectionPattern2AvailablePropertyId: Int = 30168

const val UIA_Selection2FirstSelectedItemPropertyId: Int = 30169

const val UIA_Selection2LastSelectedItemPropertyId: Int = 30170

const val UIA_Selection2CurrentSelectedItemPropertyId: Int = 30171

const val UIA_Selection2ItemCountPropertyId: Int = 30172

const val UIA_HeadingLevelPropertyId: Int = 30173

const val UIA_IsDialogPropertyId: Int = 30174

typealias UIA_STYLE_ID = Int

const val StyleId_Custom: Int = 70000

const val StyleId_Heading1: Int = 70001

const val StyleId_Heading2: Int = 70002

const val StyleId_Heading3: Int = 70003

const val StyleId_Heading4: Int = 70004

const val StyleId_Heading5: Int = 70005

const val StyleId_Heading6: Int = 70006

const val StyleId_Heading7: Int = 70007

const val StyleId_Heading8: Int = 70008

const val StyleId_Heading9: Int = 70009

const val StyleId_Title: Int = 70010

const val StyleId_Subtitle: Int = 70011

const val StyleId_Normal: Int = 70012

const val StyleId_Emphasis: Int = 70013

const val StyleId_Quote: Int = 70014

const val StyleId_BulletedList: Int = 70015

const val StyleId_NumberedList: Int = 70016

typealias UIA_TEXTATTRIBUTE_ID = Int

const val UIA_AnimationStyleAttributeId: Int = 40000

const val UIA_BackgroundColorAttributeId: Int = 40001

const val UIA_BulletStyleAttributeId: Int = 40002

const val UIA_CapStyleAttributeId: Int = 40003

const val UIA_CultureAttributeId: Int = 40004

const val UIA_FontNameAttributeId: Int = 40005

const val UIA_FontSizeAttributeId: Int = 40006

const val UIA_FontWeightAttributeId: Int = 40007

const val UIA_ForegroundColorAttributeId: Int = 40008

const val UIA_HorizontalTextAlignmentAttributeId: Int = 40009

const val UIA_IndentationFirstLineAttributeId: Int = 40010

const val UIA_IndentationLeadingAttributeId: Int = 40011

const val UIA_IndentationTrailingAttributeId: Int = 40012

const val UIA_IsHiddenAttributeId: Int = 40013

const val UIA_IsItalicAttributeId: Int = 40014

const val UIA_IsReadOnlyAttributeId: Int = 40015

const val UIA_IsSubscriptAttributeId: Int = 40016

const val UIA_IsSuperscriptAttributeId: Int = 40017

const val UIA_MarginBottomAttributeId: Int = 40018

const val UIA_MarginLeadingAttributeId: Int = 40019

const val UIA_MarginTopAttributeId: Int = 40020

const val UIA_MarginTrailingAttributeId: Int = 40021

const val UIA_OutlineStylesAttributeId: Int = 40022

const val UIA_OverlineColorAttributeId: Int = 40023

const val UIA_OverlineStyleAttributeId: Int = 40024

const val UIA_StrikethroughColorAttributeId: Int = 40025

const val UIA_StrikethroughStyleAttributeId: Int = 40026

const val UIA_TabsAttributeId: Int = 40027

const val UIA_TextFlowDirectionsAttributeId: Int = 40028

const val UIA_UnderlineColorAttributeId: Int = 40029

const val UIA_UnderlineStyleAttributeId: Int = 40030

const val UIA_AnnotationTypesAttributeId: Int = 40031

const val UIA_AnnotationObjectsAttributeId: Int = 40032

const val UIA_StyleNameAttributeId: Int = 40033

const val UIA_StyleIdAttributeId: Int = 40034

const val UIA_LinkAttributeId: Int = 40035

const val UIA_IsActiveAttributeId: Int = 40036

const val UIA_SelectionActiveEndAttributeId: Int = 40037

const val UIA_CaretPositionAttributeId: Int = 40038

const val UIA_CaretBidiModeAttributeId: Int = 40039

const val UIA_LineSpacingAttributeId: Int = 40040

const val UIA_BeforeParagraphSpacingAttributeId: Int = 40041

const val UIA_AfterParagraphSpacingAttributeId: Int = 40042

const val UIA_SayAsInterpretAsAttributeId: Int = 40043

class UIAutomationEventInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val guid: GUID get() = memberAt(0L)
    var pProgrammaticName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class UIAutomationMethodInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pProgrammaticName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var doSetFocus: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var cInParameters: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cOutParameters: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pParameterTypes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pParameterNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class UIAutomationParameter(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class UIAutomationPatternInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val guid: GUID get() = memberAt(0L)
    var pProgrammaticName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val providerInterfaceId: GUID get() = memberAt(24L)
    val clientInterfaceId: GUID get() = memberAt(40L)
    var cProperties: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var pProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var cMethods: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var pMethods: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var cEvents: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var pEvents: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var pPatternHandler: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

class UIAutomationPropertyInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val guid: GUID get() = memberAt(0L)
    var pProgrammaticName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var type: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

typealias UIAutomationType = Int

const val UIAutomationType_Int: Int = 1

const val UIAutomationType_Bool: Int = 2

const val UIAutomationType_String: Int = 3

const val UIAutomationType_Double: Int = 4

const val UIAutomationType_Point: Int = 5

const val UIAutomationType_Rect: Int = 6

const val UIAutomationType_Element: Int = 7

const val UIAutomationType_Array: Int = 65536

const val UIAutomationType_Out: Int = 131072

const val UIAutomationType_IntArray: Int = 65537

const val UIAutomationType_BoolArray: Int = 65538

const val UIAutomationType_StringArray: Int = 65539

const val UIAutomationType_DoubleArray: Int = 65540

const val UIAutomationType_PointArray: Int = 65541

const val UIAutomationType_RectArray: Int = 65542

const val UIAutomationType_ElementArray: Int = 65543

const val UIAutomationType_OutInt: Int = 131073

const val UIAutomationType_OutBool: Int = 131074

const val UIAutomationType_OutString: Int = 131075

const val UIAutomationType_OutDouble: Int = 131076

const val UIAutomationType_OutPoint: Int = 131077

const val UIAutomationType_OutRect: Int = 131078

const val UIAutomationType_OutElement: Int = 131079

const val UIAutomationType_OutIntArray: Int = 196609

const val UIAutomationType_OutBoolArray: Int = 196610

const val UIAutomationType_OutStringArray: Int = 196611

const val UIAutomationType_OutDoubleArray: Int = 196612

const val UIAutomationType_OutPointArray: Int = 196613

const val UIAutomationType_OutRectArray: Int = 196614

const val UIAutomationType_OutElementArray: Int = 196615

class UiaAndOrCondition(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ConditionType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ppConditions: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cConditions: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class UiaAsyncContentLoadedEventArgs(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var EventId: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var AsyncContentLoadedState: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var PercentComplete: Double
        get() = memberAt<DoubleVar>(16L).value
        set(value) {
            memberAt<DoubleVar>(16L).value = value
        }
}

class UiaCacheRequest(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pViewCondition: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Scope: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var pProperties: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cProperties: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var pPatterns: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cPatterns: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var automationElementMode: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
}

class UiaChangeInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var uiaId: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val payload: windows.win32.system.variant.VARIANT get() = memberAt(8L)
    val extraInfo: windows.win32.system.variant.VARIANT get() = memberAt(32L)
}

class UiaChangesEventArgs(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var EventId: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var EventIdCount: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var pUiaChanges: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class UiaCondition(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var ConditionType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class UiaEventArgs(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var EventId: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class UiaFindParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var MaxDepth: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var FindFirst: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ExcludeRoot: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var pFindCondition: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class UiaNotCondition(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ConditionType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var pCondition: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class UiaPoint(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var x: Double
        get() = memberAt<DoubleVar>(0L).value
        set(value) {
            memberAt<DoubleVar>(0L).value = value
        }
    var y: Double
        get() = memberAt<DoubleVar>(8L).value
        set(value) {
            memberAt<DoubleVar>(8L).value = value
        }
}

class UiaPropertyChangedEventArgs(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var EventId: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var PropertyId: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val OldValue: windows.win32.system.variant.VARIANT get() = memberAt(16L)
    val NewValue: windows.win32.system.variant.VARIANT get() = memberAt(40L)
}

class UiaPropertyCondition(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var ConditionType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var PropertyId: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Value: windows.win32.system.variant.VARIANT get() = memberAt(8L)
    var Flags: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class UiaRect(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var left: Double
        get() = memberAt<DoubleVar>(0L).value
        set(value) {
            memberAt<DoubleVar>(0L).value = value
        }
    var top: Double
        get() = memberAt<DoubleVar>(8L).value
        set(value) {
            memberAt<DoubleVar>(8L).value = value
        }
    var width: Double
        get() = memberAt<DoubleVar>(16L).value
        set(value) {
            memberAt<DoubleVar>(16L).value = value
        }
    var height: Double
        get() = memberAt<DoubleVar>(24L).value
        set(value) {
            memberAt<DoubleVar>(24L).value = value
        }
}

class UiaStructureChangedEventArgs(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var EventId: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var StructureChangeType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var pRuntimeId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cRuntimeIdLen: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class UiaTextEditTextChangedEventArgs(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var EventId: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var TextEditChangeType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var pTextChange: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class UiaWindowClosedEventArgs(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var EventId: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pRuntimeId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cRuntimeIdLen: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

typealias VisualEffects = Int

const val VisualEffects_None: Int = 0

const val VisualEffects_Shadow: Int = 1

const val VisualEffects_Reflection: Int = 2

const val VisualEffects_Glow: Int = 4

const val VisualEffects_SoftEdges: Int = 8

const val VisualEffects_Bevel: Int = 16

typealias WindowInteractionState = Int

const val WindowInteractionState_Running: Int = 0

const val WindowInteractionState_Closing: Int = 1

const val WindowInteractionState_ReadyForUserInteraction: Int = 2

const val WindowInteractionState_BlockedByModalWindow: Int = 3

const val WindowInteractionState_NotResponding: Int = 4

typealias WindowVisualState = Int

const val WindowVisualState_Normal: Int = 0

const val WindowVisualState_Maximized: Int = 1

const val WindowVisualState_Minimized: Int = 2

typealias ZoomUnit = Int

const val ZoomUnit_NoAmount: Int = 0

const val ZoomUnit_LargeDecrement: Int = 1

const val ZoomUnit_SmallDecrement: Int = 2

const val ZoomUnit_LargeIncrement: Int = 3

const val ZoomUnit_SmallIncrement: Int = 4

